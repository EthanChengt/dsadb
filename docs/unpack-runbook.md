> **⚠ 2026-11-19 更新：本手册对应的路线 C 已被实测证伪，仅作记录保留。**
> DexRipper 与 BlackDex64 两份内存 dump 的类是 2234/2233 个（原包 2234），一个不多，
> 而 90 个 native 方法在 dump 里仍然是 `native` 声明 —— 说明这不是加壳，是 dex2c（Java2C）。
> 内存里本来就没有这些方法的字节码，脱壳回填永远拿不到 100% 覆盖率。
> 真正可行的是路线 D，见 `docs/native-decompile.md`。

# 路线 C：真机脱壳 + 回填，做出无 so 工程

目标：让 `libadbhelper.so` 里那 90 个方法拿回 Java 字节码 → 删掉 `lib/` → 重新打包，得到一个纯 Java、功能不变的工程。

本文所有脚本都在 `tools/` 下，已在沙箱里做过端到端验证（见文末「已验证部分」），设备侧步骤需要你在自己的机器上跑。

---

## 1. 先花 5 分钟判型

| 检查 | 命令 | 结论 |
|---|---|---|
| 工程里还有多少 native | `grep -rhE '^[[:space:]]*\.method.* native ' project/smali \| wc -l` | 现在是 **90**，这就是要恢复的总数 |
| so 是否是「方法抽取」型 | `nm -D --defined-only lib/arm64-v8a/libadbhelper.so \| grep -c Java_` | 91 个 JNI 导出，与 dex 声明一一对应 → 典型的抽取/加固特征 |

判型要在 dump 之后做一次（见第 5 步的报告）：如果 dump 里的同名方法已经变成正常字节码，C 路线成立；如果仍是 `native`、或方法体被替换成 `throw new RuntimeException("Stub!")` / 全 `nop`，说明壳没解密，C 大概率不成立，直接转路线 B。

---

## 2. 环境准备

| 项 | 要求 |
|---|---|
| 设备 | ARM 真机（arm64），已 root（Magisk），`adb devices` 能看到 |
| PC | `adb`、Python 3、`pip install frida frida-tools frida-dexdump` |
| frida 版本 | PC 端 `frida --version` 必须和 `frida-server` **完全一致** |
| frida-server | 从 [frida releases](https://github.com/frida/frida/releases) 下 `frida-server-<版本>-android-arm64.xz` |

```bash
# 部署 frida-server（改名 + 换端口，降低被壳检测的概率）
adb push frida-server-16.*-android-arm64 /data/local/tmp/fs64
adb shell su -c 'chmod 755 /data/local/tmp/fs64'
adb shell su -c '/data/local/tmp/fs64 -l 127.0.0.1:1234 &'
adb forward tcp:1234 tcp:1234
frida-ps -H 127.0.0.1:1234     # 能列出进程就通了
```

> 壳如果检测 frida（进程名、27042 端口、maps 里的 frida-agent），先做上面两步改名换端口；仍不行就换 Zygisk-Frida 模块注入，或直接用脱壳机（第 3 步的阶段三）。

---

## 3. dump

脚本：`tools/dump_device.sh`

```bash
# 阶段一：冷启动 dump（会关掉 JIT/AOT，避免 dump 到编译产物）
PKG=com.didjdk.adbhelper HOST=127.0.0.1:1234 ./tools/dump_device.sh spawn

# 阶段二：手动遍历 App —— 连接页、主界面各 Tab、终端、文件管理、应用管理、
#         投屏、Fastboot、设置、解锁页，每页停 2~3 秒并点一下触发刷新，然后：
PKG=com.didjdk.adbhelper HOST=127.0.0.1:1234 ./tools/dump_device.sh attach
```

- 抽取壳通常在「类首次被使用」时才解密方法体，所以**遍历 UI 是最关键的一步**，比换工具更有效。
- `-d`（deep search）会慢，但找回的 dex 更全，脚本已默认开启。
- 阶段三（可选兜底）：上面两步覆盖率仍然低时，换 **Youpk / FART** 这类带「主动调用」的脱壳机。它们会把类里的方法逐个调用一遍，强制解密；代价是要刷对应机型/版本的镜像。

---

## 4. dex → smali

```bash
./tools/baksmali_all.sh dump/spawn dump/attach -o dump_smali
```

脚本做三件事：按内容去重（多次 dump 会产出大量重复 dex）、逐个 baksmali、同名类保留「有方法体」的那份。缺 baksmali 会自动下载 3.0.10。

---

## 5. 回填

```bash
# 只看覆盖率，不改文件
python3 tools/recover.py --project project --dump dump_smali --report report.md

# 确认没问题再写入（原文件自动备份到 project/.native-backup/）
python3 tools/recover.py --project project --dump dump_smali --apply --report report.md
```

匹配规则：类描述符 + 方法名 + 方法描述符完全一致，且 dump 里那份**不是 native、有方法体**，才整块替换。报告会把「已恢复 / dump 里没有这个类 / dump 里仍是 native」分开列，方便判断下一步补什么。

**门槛：覆盖率必须 100% 才能删 so。** 少一个都别删——那个方法被调用时就是 `UnsatisfiedLinkError`。

---

## 6. 去 so 打包

```bash
./tools/finalize.sh project
```

脚本会再数一遍 native，非 0 直接拒绝并列出文件；为 0 才 `rm -rf project/lib` 并回编译到 `tools/build/adbhelper-1.2.9-no-so.apk`。

签名（任选）：

```bash
apksigner sign --ks tools/debug.keystore --ks-pass pass:android --key-pass pass:android \
  --out build/adbhelper-1.2.9-no-so-signed.apk build/adbhelper-1.2.9-no-so.apk
# 或直接把 apk 丢给 MT 管理器 / uber-apk-signer
```

`MyApplication` 里的 `System.loadLibrary("adbhelper")` 被 try/catch 包着，lib 删了只会打印一行异常，不影响运行；想干净可以手动删掉那三行。

---

## 7. 验收清单

装上后逐项过，同时开 `adb logcat -s AndroidRuntime:E` 看崩溃：

- [ ] 启动进连接页，USB 插入能弹授权并连上；TCP `adb connect` 能连
- [ ] 主界面各 Tab 正常切换，不闪退
- [ ] 终端：能执行 `ls /`、连续命令、Ctrl+C 中断
- [ ] 文件管理：列目录、进入子目录、上传/下载、删除、长按菜单
- [ ] 应用管理：列出应用、查看详情、卸载/停用
- [ ] 投屏：能起 scrcpy 画面、点击控制
- [ ] Fastboot：识别设备、执行命令
- [ ] 设置、关于、反馈、解锁页都能打开

---

## 8. 失败怎么判断

| 现象 | 原因 | 处理 |
|---|---|---|
| 启动即 `UnsatisfiedLinkError` | 还有 native 没恢复 | 看 `recover.py` 报告，补齐 dump 后重跑 |
| `NoClassDefFoundError` / 类缺失 | dump 没抓到该类 | 再遍历一次对应页面后 attach dump |
| `VerifyError` / `Invalid register` | dump 的 dex 与 1.2.9 不是同一版本 | 换同版本设备的同版本 App 重 dump |
| 方法体是 `throw new RuntimeException("Stub!")` | 壳的兜底桩，未真正解密 | 需要主动调用（Youpk/FART），或转路线 B |
| 方法体全 `nop` | 抽取的 CodeItem 尚未回填 | 同上 |
| dump 出的 dex 打不开 | dex 头被破坏 | 用 MT 管理器修复，或换个 dump 时机重来 |

---

## 9. 已验证部分

- `recover.py`：把工程里一个真实方法改成 `native` 声明，再用本项目 dex 的 dump 回填，结果与改动前的文件**逐字节一致**（`diff` 无输出），说明匹配、替换、`.registers`/`.locals` 归一化都是对的。
- `finalize.sh`：在「90 个 native 全部有方法体」的仿真工程上跑通，`lib/` 被删除后 apktool 回编译成功，产出 4.0 MB 的无 so APK（原包 5.4 MB）。
- `recover.py` 也有反向验证：拿原始 dex 当 dump 去回填，覆盖率是 0%（因为原 dex 里这些方法本来就是 native），不会把「无变化」误报成「已恢复」。
