# c.c.a.r3 反推结果（第一个试点类，整类已无 native）

`libadbhelper.so` 里的 `Java_c_c_a_r3_*` 六个方法全部反推成 Java，产物 `java-recovered/c/c/a/r3.java`，
用 ECJ 编译通过（Android 类用桩类替代）。

## 状态

| 方法 | 指令数 | 状态 | 置信度 | 依据 |
|---|---|---|---|---|
| `<init>(Context)` | — | ✅ | 高 | smali 构造器 + so 里的 Runtime/Process 调用 |
| `<init>(Context, boolean)` | — | ✅ | 高 | 同上，`e()` 由 `p2` 决定 |
| `c(String)` | 483 | ✅ | 高 | `DataOutputStream.write` / `flush` / `getBytes("utf-8")` |
| `d()` | 386 | ✅ | 高 | `SetBooleanField(g,1)` → 三次 `close` (b→d→c) → `Process.destroy` |
| `e()` | 1107 | ✅ | 高 | 4 条 shell 命令，拼接用的寄存器逐个核过（见下表） |
| `run()` | 420 | ✅ | 高 | `sleep(100)` 在循环外、`sleep(10)` 在内、`available()>0 \|\| available()>0` 短路 |
| `a()` | 1876 | ✅ | 中高 | 读流→逐字节进 `ArrayList<Byte>`→末字节为 `'\n'` 时整行投递，`what=1/2` |
| `b()` | 1800 | ✅ | 中 | 读流→整块 `new String(buf,"utf-8")`→拼 `"TT: stdOut/stdErr: "` 前缀投递，`what=1/2` |

## 两处需要真机核对的点

1. **`a()` 的循环嵌套形式**：机器码里 `available()` 被调了三次（入口判断一次、循环里判断一次、取长度一次），
   对应源码可能是 `while (c.available() > 0) { byte[] b = new byte[c.available()]; ... }`，
   也可能外层还有一层 `if`。我用等价 while 写法，行为一致、次数一致。
2. **`b()` 里前缀与流的对应**：`what=1`（0x471a8）与 `what=2`（0x47150）已从机器码读出；
   `"TT: stdOut: "` 与 `"TT: stdErr: "` 两条串也确认存在，但按 stdout/stderr 语义配对是我推的，
   机器码里两次 `resolve_field` 都指向 `c`/`d`，没有交叉证据。

这两点都不影响编译，只影响极端场景（比如日志串对调）下的显示。

## 关键语句 ↔ 机器码

| Java 语句 | 机器码证据 |
|---|---|
| `Runtime.getRuntime().exec("/system/bin/sh")` | smali 构造器 `const-string "/system/bin/sh"`；so 里 `Runtime.exec` + 三个 `Process.getXxxStream` |
| `b.write((cmd+"\n").getBytes("utf-8")); b.flush();` | `0x4a954` StringBuilder → `0x4adb0` `getBytes("utf-8")` → `write` → `flush` |
| `g = true` | `0x4c750` resolve_field `r3->g : Z` + `SetBooleanField(1)` |
| `b.close(); d.close(); c.close();` | `0x4ca38` / `0x4cae0` / `0x4cbe0`，顺序 b→d→c |
| `e.destroy()` | `0x4c960` `java/lang/Process->destroy()V` |
| `getFilesDir().getParent()` | `0x4df40` `File->getParent()` → 存 x21 |
| `getFilesDir().getAbsolutePath()` | `0x4e0bc` `File->getAbsolutePath()` → 存 x22 |
| `"chmod 755 " + bin + "/adb 2>/dev/null"` | `0x4e1f0` 字面量 + `0x4e2cc` append(x22) + `0x4e350` append("/adb…") |
| `"export HOME=" + home` | `0x4e9a0` 字面量 + `0x4ea7c` append(x21 = getParent 结果) |
| `"export TMPDIR=" + home` | `0x4ecb8` + `0x4ed94` append(x21) |
| `Thread.sleep(100)` / `sleep(10)` | `0x50bb8` `mov w8,#0x64` / `0x50c18` `mov w25,#0xa` |
| `if (g) return;` | `0x50c68` `GetBooleanField(g)` → `cbnz` 跳 `0x51144`（函数尾声） |
| `c.available()>0 \|\| d.available()>0` | `0x50dac` / `0x50ea8` 两次 resolve `available()I`，`b.le` 落 d 分支、`b.lt` 回循环头 |
| `if (h) b(); else a();` | `0x50f18` resolve_field `h` → `0x50f88`(b) / `0x50fc4`(a) |
| `a()`: `c.read(buf)` + 逐字节 `f.add(Byte.valueOf(b))` | `0x42048` resolve `read([B)I`；`0x42198` `Byte.valueOf(B)` + `0x4222c` `ArrayList.add` |
| `a()`: 末字节判 `'\n'` | `0x422d0` `cmp w23,#0xa` / `0x422d8` `b.ne` 回循环头 |
| `a()`: `new String(line,"utf-8")` → `what` → `obj` → `sendMessage` | `0x42a50` `Message->what` + `0x42a68` `SetIntField(1)`；d 分支 `0x4300c` 设 2 |
| `b()`: `"TT: stdOut: "` / `"TT: stdErr: "` | 解密后的字符串常量；`what` 由 `0x47150`(2) / `0x471a8`(1) 设定 |

完整指令清单：`analysis/listings/Java_c_c_a_r3_*.txt`；基本块视图用 `tools/cfg.py` 生成。

## 复现与校验

```bash
# 1) 解密 so（unicorn 跑 93 个 OLLVM 解密函数）
python3 tools/decrypt_so.py project/lib/arm64-v8a/libadbhelper.so out/
# 2) 生成某个类的反汇编清单 / 基本块视图
python3 tools/listing.py out/libadbhelper.dec.so Java_c_c_a_r3 out/listings
python3 tools/cfg.py     out/libadbhelper.dec.so Java_c_c_a_r3 out/cfg
# 3) 编译还原出的 Java（Android 类用桩类）
java -jar ecj.jar -source 1.8 -target 1.8 \
     stub/android/content/Context.java stub/android/os/Handler.java \
     stub/android/os/Message.java java-recovered/c/c/a/r3.java
```

## 推进到「整个 App 无 so」的路线

91 个函数按实测成本分三档：

| 档位 | 特征 | 例子 | 单价 |
|---|---|---|---|
| A 胶水 | 构造器、`onClick`、`getView`、`setText`、`startActivity` | `MainActivity$b.onClick`（1164 字节） | ~15 分钟 |
| B 中等 | 带 1~2 层循环/条件，读流、拼串、发消息 | `r3.a()`（1876 字节） | ~1 小时 |
| C 重活 | 多分支交织 + 大量字段读写 | `ConnectActivity.onCreate`（25612 字节）、`c.c.a.m0.handleMessage`（19160 字节） | 数小时 |

建议顺序：先把 25 个核心协议函数（`c.c.a.*`）做完并接真机验证，再扫 66 个 UI 函数——
UI 部分有 layout/strings 可对照，A 档占多数，可批量推进。

`r3` 已经整类去 native，可以作为模板：一个类做完就能删掉对应的 `native` 声明，
全部做完后 `finalize.sh` 会把 `libadbhelper.so` 从包里拿掉。
