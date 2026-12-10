# 甲壳虫 ADB 助手 1.2.9 · 逆向工程

## 结论先说

**这是一棵纯源码树：仓库里没有任何 `.so`、没有预置 APK，一条命令就能产出可安装的包。**

```bash
bash ci/fetch-tools.sh     # 取 apktool/ecj/r8/android.jar/apksig/baksmali（校验 sha256）
bash ci/build-noso.sh      # 产出 build-noso/out/adb-tool-1.2.9-noso-signed.apk
```

工具链按需联网下载，源码侧不需要任何二进制输入。资源、清单、smali、assets 全部可改。

**应用 ID 已改为 `adb.tool`**（Java 类包名仍是 `com.didjdk.adbhelper`，不能动，原因见 `docs/package-rename.md`）。`libadbhelper.so` 里的包名校验和 `pm path` 命令已按新 ID 原位修补，两个 ABI 都改过。

**"没有 so 文件"已经做到：`build-noso/out/adb-tool-1.2.9-noso-signed.apk` 里 `lib/` 是 0 个文件、
90/90 个 native 方法全部换成还原后的 Java、全工程残留 `native` 声明 0 处**（构建：885 条目、注入 41 个类 /
7734 条指令、v1/v2/v3 通过，细节见 `docs/noso-status.md`）。

它的来龙去脉：这个 APK 有 90 个方法的实现被**编译期**转成了 C 代码，编进 `libadbhelper.so`，dex 里只剩 `native` 声明。它用的是 **dex2c（Java2C）+ OLLVM 字符串加密**，不是加壳 —— 所以「真机脱壳捞回字节码」（路线 C）已被两份 dump 证伪（覆盖率 0/90），但反方向的「把 so 反编译回 Java」（路线 D）成立，且已经全部走完。

已完成的路线 D 前半程：
- `tools/decrypt_so.py` —— 用 unicorn 离线执行 93 个 OLLVM `.datadiv_decode`，把 so 里所有类名/方法名/签名/中文文案还原（`analysis/strings.txt`、`analysis/libadbhelper.dec.so`）
- `tools/extract_refs.py` —— 按 JNIEnv 表序号 + `d2c_resolve_*` 参数，把每个 `Java_*` 函数还原成 Java 级调用清单：1592 处方法引用、615 处字段引用、7080 处 JNI 直调（`analysis/recovered-calls.md`）

- `tools/decompile.py` v1.0 —— 语句级生成器：折叠 `d2c_resolve_*` 懒解析、按基本块做数据流修 receiver、从 ExceptionCheck 边还原 try/catch 区间。91 个函数已全部生成（`analysis/pseudo/`，10043 行），`r3.d()` 的输出与人工还原逐句一致
- `tools/linkcheck.py` —— 产物级静态链接校验：反编译最终 dex，逐条解析 `invoke-*`/字段引用，并把 `java2smali` 编译版与 dex 比对，抓出「还原代码调了不存在的成员」和「方法被静默丢弃但仍被引用」两类运行期崩溃（`NoSuchMethodError`）
- `tools/audit_restored.py` —— 还原源码审计：每个字符串字面量必须能在原始 so / dex / 机器码清单里找到，每个资源 id 必须在 public.xml 里；空 catch、占位文案、包名改写、反射类名逐条列出说明（`ci/verify.sh` 已接入）

- `java-recovered/com/didjdk/adbhelper/ConnectActivity.java` —— so 里最大的函数 `onCreate`（6403 条指令）已结构化还原：7 处控件绑定与 5 个监听器全部对上，另有包名硬校验、`app_version` 版本闸门、双 `r3` 命令通道、USB 两条入口分派。连同其余 17 个方法（生命周期、菜单分发、USB 广播接收、AOA 检测、连接线程、两个适配器）全部并入——这个类在 so 里已经没有未还原的方法。笔记见 `docs/connectactivity-oncreate.md` 与 `docs/connectactivity-methods.md`

剩下的是把伪 Java 变成可编译代码：合流点的 receiver 仍需人工校正（详见 `docs/decompile-tool.md` 的「准确性边界」）。

细节与证据：
- `analysis/protection.md` —— so 分析、为什么无法自动还原、哪些 so/文件能删
- `analysis/native-methods.md` —— 90 个 native 方法完整清单
- `analysis/structure.md` —— 包结构、功能与代码对应、改造注意事项

## 交付内容

```
project/                   apktool 工程（核心，可直接编译）
java-source/               jadx 反编译的 Java 源码（1135 个文件，阅读/移植用）
java-recovered/            从 so 反推回来的 Java（c/c/a/r3 整类无 native 且编译通过；com/didjdk/adbhelper/ConnectActivity.java 为 onCreate 单函数还原）
analysis/                  分析报告 + 路线 D 还原产物
  strings.txt              从 so 里还原的 11148 条常量（类名/方法名/签名）
  strings_zh.txt           还原出的 27 条中文 UI 文案
  recovered-calls.md       91 个 native 方法还原成的 Java 级调用清单
  calls.json               同上，机器可读，供后续代码生成
  （dec.so 不入库：解开原始包后用 tools/decrypt_so.py 现取，产物可直接丢进 IDA/Ghidra）
docs/native-decompile.md   路线 D：dex2c 反推 Java 的原理、证据、还差什么
docs/r3-recovered.md       试点类 r3 的还原报告：语句↔指令对照、状态、成本判断
analysis/pseudo/           91 个 Java_* 函数的伪 Java（v1.0 生成器产出，10043 行）
analysis/listings/         r3 六个方法 + ConnectActivity 全部方法的反汇编清单
analysis/pseudo2/          decompile2.py（v1.1）产出的伪代码，onOptionsItemSelected / $d.onReceive
analysis/resolve-map-all.txt   91 个函数内每条 JNI 解析的类/方法/签名（2916 行）
analysis/cfg/              r3 的基本块视图（分支裁决用）
docs/connectactivity-oncreate.md   onCreate 还原笔记：UI 绑定表、版本闸门、USB 分派
docs/connectactivity-methods.md    ConnectActivity 其余 17 个方法的还原与调用链
docs/unpack-runbook.md     路线 C（真机脱壳 → 回填 → 去 so）手册 —— 已被 dump 证伪，留作记录
tools/                     工具链
  decrypt_so.py            unicorn 离线跑 OLLVM 解密，导出明文常量
  extract_refs.py          机器码 → Java 级调用清单
  decompile.py             语句级伪 Java 生成器（v1.0，懒解析折叠 + 基本块数据流 + 异常边）
  listing.py               按函数导出逐指令清单（analysis/listings 的生成器）
  resolve_map.py           按地址反查每条 resolve 的类/方法/签名，补伪代码里的退化名
  lsda.py                  .eh_frame / .gcc_except_table 解析（本 so 的 Java 函数用不到，留给别的目标）
  cfg.py                   函数切成基本块，只看语义行
  recover.py / finalize.sh / dump_device.sh / baksmali_all.sh   路线 C 的脱壳回填与去 so 打包
build.sh                   一键回编译 + 签名脚本
```

## 怎么编译

```bash
./build.sh          # 回编译 + 自动签名（调试密钥）
./build.sh -u       # 只回编译
```

或手动：

```bash
apktool b project -o app-unsigned.apk
apksigner sign --ks debug.keystore --out app-signed.apk app-unsigned.apk
```

`build.sh` 会在缺 apktool 时自动下载到 `tools/`；`zipalign`/`apksigner` 从 `ANDROID_HOME/build-tools` 里找，找不到就退回 JDK 自带 `jarsigner` 做 v1 签名（targetSdk 28，安装不受影响）。

Android Studio 也能用：装 [apktool 插件] 或把 `project/` 当普通目录，用 Gradle 外挂任务调用 apktool；不建议把 smali 硬塞进 AGP 的 Java 编译流程。

## CI（GitHub Actions）

推到 GitHub 后自动跑三件事：静态校验 → 回编译签名 → 产物校验。详见 `docs/ci.md`。

```bash
bash ci/verify.sh                              # 本地跑同一套静态校验（约 30s）
bash ci/build.sh                               # 固定 apktool 版本 + 校验和，回编译并调试签名
python3 ci/checks/check_apk.py build/adbhelper-1.2.9-signed.apk
```

`ci/verify.sh` 拦的是「编得过但装上去会坏」的改动：native 声明与 so 符号不一致、版本号与 `app_version` 闸门不同步、菜单资源被换、还原的 Java 被截断。打 `v*` tag 会走 `release.yml`，用 secret 里的正式 keystore 签名并发布。

| 工作流 | 触发 | 产出 |
| --- | --- | --- |
| `.github/workflows/ci.yml` | push / PR | 校验报告 + `build/*.apk` artifact（14 天） |
| `.github/workflows/release.yml` | tag `v*` | 正式签名 APK + `SHA256SUMS` + Release |

## 怎么改

| 想改什么 | 改哪里 |
|---|---|
| 界面文字、颜色、图标、布局 | `project/res/`（values/strings.xml、layout、drawable） |
| 权限、组件、启动页、包名 | `project/AndroidManifest.xml`。当前应用 ID 是 `adb.tool`，**类包名必须保持 `com.didjdk.adbhelper`**（改了 JNI 符号对不上，90 个 native 方法全崩）；改包名的完整步骤见 `docs/package-rename.md` |
| Java 层逻辑（文件管理、页面交互、列表适配器等） | `project/smali/` 对应类；用 `java-source/` 里同名文件对照着看，改完写回 smali |
| 版本号、SDK 版本 | `project/apktool.yml` |
| 去掉原生库 | 已默认去掉：`ci/build-noso.sh` 产出的包里 `lib/` 为 0 文件，90 个 native 全部由 `java-recovered/` 的 Java 实现顶替 |

`java-source/` 只是阅读参照：它有 120 处方法没能完全反编译、R 常量是硬编码的旧 ID，直接拿去 Gradle 编译会失败，即使编译成功也会因为 native 调用缺失而崩溃。

## 可以立刻删的东西

`project/lib/arm64-v8a/libSignatureKiller.so`、`project/lib/armeabi-v7a/libSignatureKiller.so`：
MT 管理器"签名杀手"注入的残留（导出 `Java_bin_mt_signature_KillerApplication_hookApkPath`、`xhook_*`），全工程无任何引用，删除不影响编译与运行。

`assets/adb`、`assets/fastboot`、`assets/scrcpy_server` **不是 so 但同样必需**：分别是 32 位 ARM 静态编译的 adb 客户端、fastboot 客户端，以及 scrcpy 服务端 APK，运行时释放/推送到设备执行。删了对应功能直接失效。注意这两个 ELF 只有 32 位版本，纯 64 位设备上原本就用不了。

## 要做到"完全无 so"的三条路

**A. 保留 so（当前交付，功能 100% 一致）**
改 UI、改文案、加页面、改 Java 层逻辑都没问题；涉及 native 覆盖的功能（连接、终端、Fastboot、解锁）改不动。
代价：0；风险：低。

**B. 纯 Java 重写 native 部分**
Java 侧有约 10 万行可用代码（页面、适配器、工具类都在），但 90 个 native 方法要按行为重写：10 个 Activity 的 UI 装配与交互、USB AoA 连接、adb 协议、终端会话、付费解锁。
代价：以周计；风险：USB/协议细节只能靠真机调试对齐；"一个不差"需要逐功能回归。

**C. 真机脱壳，取回原始 dex（工具已备好，见 `docs/unpack-runbook.md`）**
如果这个 so 是"方法抽取"型加固（大概率是：native 恰好只覆盖部分方法、且包含 `Thread.run()` 这种纯 Java 逻辑），在 root 真机/模拟器上运行并 dump 内存中的 dex，可以把 90 个方法体原样取回，再合回工程——那才是真正的"源码级无 so"。
代价：需要一台 ARM root 设备；风险：取决于加固类型，若是 Java2C（编译成机器码）则取不回字节码。

**路线 C 的工具链已经放进包里**：

```bash
./tools/dump_device.sh spawn     # 阶段一：冷启动 dump（自动关 JIT/AOT）
# 手动把 App 各页面点一遍，触发抽取方法解密
./tools/dump_device.sh attach    # 阶段二：运行中再 dump 一次
./tools/baksmali_all.sh dump/spawn dump/attach -o dump_smali
python3 tools/recover.py --project project --dump dump_smali --apply --report report.md
./tools/finalize.sh project      # 覆盖率 100% 时才允许删 lib/ 并回编译
```

`recover.py` 按「类 + 方法名 + 签名」精确匹配，把 dump 里有方法体的实现整块替换回工程，并自动备份原文件；覆盖率不到 100% 会明确告诉你差哪些方法，`finalize.sh` 也会拒绝删 so。两份脚本都做过端到端验证（恢复结果与原文件逐字节一致、无 so 工程能回编译出 4.0 MB APK）。
