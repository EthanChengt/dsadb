# 应用 ID 改成 `adb.tool`

## 结论

安装后的包名（applicationId）是 **`adb.tool`**，Java 类包名仍然是 `com.didjdk.adbhelper`。

这不是偷懒 —— 类包名不能动，否则 90 个 native 方法会全部 `UnsatisfiedLinkError`：这个 App 用 dex2c 把方法体编译进 `libadbhelper.so`，so 里的符号是按类名生成的（`Java_com_didjdk_adbhelper_ConnectActivity_onCreate__...`）。JNI 查找符号时用的就是「类全名 + 方法名」，类改到 `adb.tool` 下，so 里没有对应符号，一个都调不到。

所以只改「应用身份」，即清单里的 `package`（显示在系统设置、决定 `/data/data/` 目录、决定能否与原版共存），不改「类命名空间」。

## 改了哪些地方

| 位置 | 改动 | 为什么 |
| --- | --- | --- |
| `project/AndroidManifest.xml` | `package="com.didjdk.adbhelper"` → `package="adb.tool"` | 应用 ID |
| `project/AndroidManifest.xml` | FileProvider `authorities` → `adb.tool.fileprovider` | authority 必须和代码里的常量一致 |
| `project/smali/c/c/a/x3/k0/t.smali`、`.../m0/k.smali` | 两处 `const-string` 同上 | 代码里硬编码的 authority |
| `project/lib/arm64-v8a/libadbhelper.so` | 见下 | 内置包名校验 + `pm path` 命令 |
| `project/lib/armeabi-v7a/libadbhelper.so` | 同上 | 32 位设备 |

清单里的组件名保持全限定 `com.didjdk.adbhelper.XxxActivity`，所以不需要跟着改。

## so 里的两处补丁

### 1. 包名校验（不改就闪退）

`ConnectActivity.onCreate` 里有一道硬校验：把常量池里的 20 字节 `com.didjdk.adbhelper` 复制进 `byte[20]`，转成 String 后与 `getPackageName()` 比较，不等就调用 `c.c.a.v2.a()` —— 而这个方法会 `finish()` 掉 `v2.a` 列表里所有 Activity。`ConnectActivity` 继承的 `y2.onCreate` 会先把自己加进这个列表，所以校验失败等于**自杀**，界面刚出来就关掉。

原样：

```
8152c  ldr  x8,[x19]
81530  mov  w1,#0x14      ; new byte[20]
81538  ldr  x8,[x8,#0x580]
8153c  blr  x8
...
81560  adrp x4,#0x15b000
81564  add  x4,x4,#0x3f0  ; "com.didjdk.adbhelper"
81568  mov  w3,#0x14      ; SetByteArrayRegion(..., 0, 20, ptr)
```

补丁（两个 ABI 同构）：

| ABI | 常量地址 | 数组长度 | 拷贝长度 |
| --- | --- | --- | --- |
| arm64 | `0x15b3f0` 写 `adb.tool` | `0x81530`: `mov w1,#0x14` → `#8` | `0x81568`: `mov w3,#0x14` → `#8` |
| armv7 | `0xfc1a0` 写 `adb.tool` | `0x61bb8`: `movs r1,#0x14` → `#8` | `0x61bd8`: `movs r3,#0x14` → `#8` |

常量在文件里是明文（这两处 XOR 密钥为 0），直接写前 8 字节即可；后面的旧字符不会被读到，因为长度已是 8。改完 equals 成立，校验自然通过，没有动任何分支逻辑。

### 2. `pm path` 命令

`onCreate` 会执行 `pm path com.didjdk.adbhelper 2>/dev/null;echo `，用输出定位自己 APK 的路径。包名变了这条命令会返回空。字符串是 XOR 加密的，要**保持长度不变**再重新加密：

| ABI | 文件偏移 | XOR 密钥 | 新明文 |
| --- | --- | --- | --- |
| arm64 | `0x16ee60` | `0x40` | `pm path adb.tool` + 12 个空格 + ` 2>/dev/null;echo ` |
| armv7 | `0x105970` | `0x4a` | 同上 |

补空格是为了凑满 46 字节（shell 会忽略多余空白），这样不会越界，也不用改任何长度常量。

## 改了之后会怎样

- 可以与原版共存：`/data/data/adb.tool` 是全新目录，历史记录、设置都会重置。
- 覆盖安装原版不行（签名和包名都不同），必须卸载原版或直接装新的。
- USB 授权、广播 action 名（`com.didjdk.adbhelper.usb.permission` 等）保持不变：这些是 App 内部收发，两边都在 so 里，改了反而要同步两处，风险更大。
- 签名：这次用调试密钥签（`CN=Android Debug`）。正式分发要换成自己的 keystore，见 `ci.md`。

## 再改包名怎么做

1. 清单 `package` 与 authority、两处 smali 常量，三处一起改；
2. `ci/baseline/app-id.txt` 改成新 ID（`check_repo` 会拦不一致）；
3. 按上面的方式改 so：常量地址、两处长度立即数、`pm path` 字符串（注意 XOR 密钥和长度）；
4. `bash ci/build.sh`，再 `python3 ci/checks/check_apk.py build/*-signed.apk` 验证 badging 里的包名。

包名长度不能超过 20 字节，否则会盖掉相邻常量；短于 20 时靠长度立即数截断，安全。

### 3. 解密密钥（最隐蔽的一处，卡死启动页）

`c.c.a.z3.a.b(Context)` 是这么派生的：

```
key = getPackageName().substring(0, 16)      // 0x58cb0 压栈的是 int[]{0, 16}
Cipher.getInstance("AES/CFB/NoPadding").init(DECRYPT_MODE, new SecretKeySpec(key, "AES"),
                                             new IvParameterSpec(new byte[16]))
```

App 里所有「看起来像 base64 的字符串」都是这把钥匙加密的：`adb`、`scrcpy_server`、`server`、`c.apk`、
`adb `、`kill-server;`、`start-server;echo `、`devices -l;echo `、`daemon started successfully`……

改成 `adb.tool` 之后 `getPackageName()` 返回的是 8 个字符，按原来的 `substring(0, 16)` 会直接抛
`StringIndexOutOfBoundsException`，`init` 失败，`Cipher` 停在未初始化状态。之前为了绕开越界做的
「不足补零」更糟：密钥变成了 `adb.tool\0\0…`，**不崩，但每条密文都解成乱码**。

后果链条（就是真机上「一直显示正在启动adb服务」的原因）：

1. `Smu.g(act, force, act.t.a("t2SV"), act.t.a("t2SV"))` 拿到的文件名是乱码 → assets 里的 `adb` 根本没被复制出来；
2. `w = act.t.a("t2SV2A==")` 是乱码 → shell 里执行的不是 `adb kill-server;adb start-server`，是一条垃圾命令；
3. `t.handleMessage` 里等的是 `daemon started successfully`（也是密文解出来的），永远等不到 → `K` 一直是 false，
   `L` 这个 TextView 始终停在布局里的初始文案 `@string/gz`「启动adb服务...」。

修法：密钥写死成**加密时那个包名**的前 16 字节 `com.didjdk.adbhe`，不再从当前包名派生。密文没变，
钥匙就不能变。`ci/checks/check_decrypt.py` 会真编译 `z3/a.java`、在本机 JVM 上解 6 条已知密文，
明文必须逐字对上；`check_java` 另外盯住「不许再出现 `getPackageName()`」。

> 再改包名时：**密钥这一处不能跟着改**。密文是原发行版生成的，只有 `com.didjdk.adbh(e)` 能解开。
