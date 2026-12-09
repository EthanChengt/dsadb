# CI（GitHub Actions）说明

## 流水线

```
push / PR
  └─ verify  静态校验（无构建，约 30s）
       ├─ check_repo   仓库不变量：必需文件、版本闸门、native 覆盖、基线
       └─ check_java   ecj：r3 真编译 0 error；ConnectActivity 无语法错 + 锚点
  └─ build   回编译 + 对齐 + 调试签名（约 2min）
       ├─ ci/build.sh           apktool 2.11.1（校验和固定）→ zipalign → apksigner
       └─ check_apk             badging / 条目 / so 符号 / 签名
       └─ artifact: build/*.apk + SHA256SUMS
  └─ noso    无 so 变体（约 4min）
       ├─ ci/fetch-tools.sh     apktool / ecj / r8 / android.jar / apksig / baksmali（sha256 固定）
       ├─ ci/build-noso.sh      java2smali → 注入 → 回编译 → 对齐 → 签名 → 自检 → linkcheck
       └─ check_apk --no-so     无 so 断言 / 条目 / badging / 签名
       └─ artifact: build-noso/out/*-noso-signed.apk
tag v*
  └─ release 校验 tag==versionName → release keystore 签名 → GitHub Release
```

## 校验项与它挡的是什么

| 检查 | 挡住的真实故障 |
| --- | --- |
| `check_repo` 必需文件 | 改工程时误删 `assets/{adb,fastboot,scrcpy_server}` 或某个 ABI 的 so（APK 能编过，装上功能失效） |
| `versionCode == 15` | 改版本号忘同步 `ConnectActivity.onCreate` 的 `app_version` 闸门 → 启动直接退出 |
| native 符号全覆盖 | smali 里加了 native 声明但 so 没有实现（`UnsatisfiedLinkError`）；或回编译把 so 丢了 |
| 孤儿符号白名单 | `b.s.m.J` 这种 dex 侧是 Java 桩、so 侧仍有导出的历史遗留，不让它一直报错 |
| 基线 diff | 有人静默删掉/新增 native 方法，基线必须显式改 |
| `res/menu/g.xml` 5 项 | 菜单资源被替换（这个页面用 `g.xml`，不是 `a.xml`） |
| 应用 ID 基线 + authority 引用 | 改了清单包名但没同步代码常量（FileProvider 会抛 IllegalArgumentException），或改回旧 ID 却没重新打 so 补丁 |
| ecj r3 真编译 | 还原代码改出类型错误 |
| ecj ConnectActivity 语法门禁 | 还原代码被截断/括号破坏；符号解析错不计（没有平台 jar） |
| 锚点 | `killProcess`、AOA 255/66/1、`android.R.id.home`、`"permission"`、`0x7f0d0006` 被大段删除 |
| `check_apk` badging | 包名/版本/SDK 漂移，或 aapt2 用了错的 framework |
| `check_apk` so 符号 | APK 里 `libadbhelper.so` 被 strip 或替换 |
| apksigner verify | 签名链坏了、v2/v3 没签上 |
| `linkcheck` 引用解析 | 还原代码调用了目标 APK 里不存在的成员（`make_noso` 只替换同名同签名方法体，新增私有方法会被静默丢弃 → 运行期 `NoSuchMethodError`） |
| `linkcheck` 丢弃成员对账 | 编译进 `java2smali` 但没进 dex 的方法/字段，若仍被引用 = 必然崩溃；无引用只记录 |
| `check_apk --no-so` | 无 so 变体里又混进 `lib/`；或 `native` 方法数对不上 |

## 需要的 secret（仅 release）

| 名称 | 内容 |
| --- | --- |
| `RELEASE_KEYSTORE_BASE64` | `base64 -w0 release.keystore` |
| `RELEASE_KEYSTORE_PASSWORD` | store 密码 |
| `RELEASE_KEY_ALIAS` | key alias |
| `RELEASE_KEY_PASSWORD` | key 密码 |

没有这四个 secret 时，`release` job 会在「还原签名密钥」这一步明确失败，不会静默产出未签名包。

## 本地等价复现

```bash
bash ci/verify.sh                              # 只跑静态校验
bash ci/verify.sh build-noso/out/xxx-noso-signed.apk   # 静态校验 + 产物 + 链接校验
bash ci/build.sh                               # 回编译 + 调试签名（需 JDK）
python3 ci/checks/check_apk.py build/adbhelper-1.2.9-signed.apk
bash ci/fetch-tools.sh && bash ci/build-noso.sh        # 无 so 变体（含 linkcheck 闸门）
SIGN=none bash ci/build.sh                     # 只回编译
```

本地没有 `apksigner` 时，`ci/build.sh` 退回 `jarsigner` 做 v1 签名；两者都没有则直接失败（不产出无法安装的包冒充成功）。

`check_apk.py` 需要 aapt2：优先 `$AAPT2` / PATH / `$ANDROID_HOME/build-tools/*/aapt2`，都没有时从 `tools/apktool.jar` 里抽自带的 `prebuilt/linux/aapt2_64`，因此在没有 Android SDK 的机器上也能跑。

## 版本号变更流程

1. 改 `project/apktool.yml` 的 `versionCode` / `versionName`；
2. 同步 `ConnectActivity.onCreate` 里的 `app_version` 闸门常量（`check_repo` 会拦）；
3. `git tag v<versionName>` 触发 release。

## 还没做到的（到 Gradle/纯 Java 构建的距离）

- `java-recovered/` 目前只有 2 个类（`r3`、`ConnectActivity`），so 内 90 个 native 方法只还原了 20 个；
- `java-source/` 是 jadx 产物，120 处方法反编译失败、R 常量硬编码，直接进 AGP 编译会失败；
- 因此现在 CI 构建的是 **apktool 工程（smali + so）**，不是 Gradle 源码工程。要走 Gradle 路线，前置条件是 native 覆盖率到 100% 且 `java-recovered/` 能整体编译。
