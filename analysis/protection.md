# 加固与 native 分析

## 基本信息

| 项 | 值 |
|---|---|
| 包名 | `com.didjdk.adbhelper` |
| versionName / versionCode | 1.2.9 / 15 |
| minSdk / targetSdk | 19 / 28 |
| dex | 1 个（classes.dex，1.85 MB，2234 个类） |
| so | 4 个：`libadbhelper.so`、`libSignatureKiller.so`（arm64-v8a、armeabi-v7a 各一份） |
| assets | `adb`（2.5 MB，32 位 ARM 静态 ELF）、`fastboot`（同左）、`scrcpy_server`（APK） |

## 方法体被搬进 so 的证据

1. `com.didjdk.adbhelper.MyApplication.onCreate()` 里 `System.loadLibrary("adbhelper")`，异常仅被 catch 打印，不会阻止后续 native 调用。
2. dex 中有 **90 个方法**只有 `native` 声明、无字节码，分布在 **35 个类**（清单见 `native-methods.md`）。
3. `libadbhelper.so` 的动态符号表里正好有 **91 个** `Java_*` 导出（含内部类 `00024` 命名），与 dex 声明一一对应，例如：

```
Java_b_s_m_a__I_3B
Java_c_c_a_r3_run__
Java_com_didjdk_adbhelper_ConnectActivity_onCreate__Landroid_os_Bundle_2
Java_com_didjdk_adbhelper_MainActivity_onCreate__Landroid_os_Bundle_2
```

4. 覆盖范围不是边角料，而是主流程：

| 类 | native 方法 | 影响 |
|---|---|---|
| `MainActivity` | 15 | 主界面 `onCreate`/`onResume`/菜单/按键/内部点击监听全在 so |
| `ConnectActivity` | 18 | 连接页（USB + TCP 连接入口、USB 授权回调） |
| `FastbootActivity` | 19 | Fastboot 刷机页全部交互 |
| `UnlockActivity` | 8 | "解锁高级版" 校验与支付流程 |
| `c.c.a.r3` | 6 | 本地 `/system/bin/sh` 会话线程（终端 I/O） |
| `c.c.a.m0` / `d2` / `m2` / `s3` / `b2` / `g2` | 各 1~2 | Handler 分发、后台线程 `run()` |
| `b.s.m` | 5 | 工具方法：`a(int,byte[])` 疑似解密、`K(String,String)` 疑似校验、`h(Context,boolean,int,String)`、`s(String)`、`x(Context)` 设备指纹 |
| `c.c.a.z3.a / f / g` | 5 | 字符串转换 / 签名 / 加密工具 |
| 其余 Activity（Settings、Remote、FilePicker、AppPicker、About、Feedback） | 各 1 | `onCreate` 或单个回调 |

**结论：删掉 so 之后，App 在启动第一个界面时就会 `UnsatisfiedLinkError`，不存在"只删 so 不改代码也能跑"的情况。**

## libadbhelper.so 的构成

- `file`：ELF 64-bit ARM aarch64，Android 21，NDK r16b 编译，**stripped**。
- 依赖：`liblog.so`、`libc.so`、`libm.so`、`libstdc++.so`、`libdl.so`（C++ 实现，不是纯粹的 C 版 ADB）。
- 有 760 字节 `INIT_ARRAY`，导出大量 `.datadiv_decode<随机数>` 函数——这是 OLLVM（`-mllvm -sobf`）字符串加密的典型特征，`.rodata` 里的字符串在运行期才解密。
- 因此：静态反汇编（IDA / Ghidra / RetDec）能得到 ARM 汇编和伪 C，但函数边界、字符串、控制流都被打散，**无法自动还原成可编译、行为一致的 Java 代码**。90 个方法的语义等价重写，属于"重做 App"，不属于"反编译"。

## libSignatureKiller.so 是外来文件

- 导出符号 `Java_bin_mt_signature_KillerApplication_hookApkPath`、`xhook_register` 等，属于 **MT 管理器"签名杀手"** 注入的模块。
- 全工程 smali / 资源 / 清单里 **没有任何引用**（`grep -r SignatureKiller` 无结果），也没有 `loadLibrary("SignatureKiller")`。
- 可以安全删除：`project/lib/*/libSignatureKiller.so`，以及 `project/lib` 下对应目录。删除不影响回编译与运行。

## 不是 so、但同样不能删的东西

- `assets/adb`：32 位 ARM 静态可执行文件，真正的 adb 客户端，运行时被释放到私有目录执行。删了所有 adb 功能失效。
- `assets/fastboot`：同上，Fastboot 页依赖。
- `assets/scrcpy_server`：scrcpy 服务端 APK（投屏功能），运行时 push 到设备。

注意这两个 ELF 都是 **armeabi-v7a（32 位）**，纯 64 位设备（无 32 位兼容层）上本来就用不了，属于原 APK 的既有限制，不是逆向造成的。
