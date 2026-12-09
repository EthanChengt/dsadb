# 工程结构说明

## 目录

```
project/                     apktool 工程（可直接回编译）
├── AndroidManifest.xml      已解码的清单，可直接改
├── apktool.yml              回编译配置（minSdk 19 / targetSdk 28 / version 1.2.9）
├── res/                     148 个资源目录，全量解码（含 values、layout、drawable、xml）
├── smali/                   2234 个 smali 类，全部字节码，可读可改
├── assets/                  adb、fastboot、scrcpy_server
├── lib/arm64-v8a/           libadbhelper.so、libSignatureKiller.so
├── lib/armeabi-v7a/         同上
└── original/META-INF/       原始签名文件（回编译后需重新签名，仅留档）
java-source/                 jadx 反编译 Java（1135 个文件，120 处方法未完全反编译）
apk/rebuilt-unsigned.apk     本项目回编译产物（未签名，用于验证工程完整性）
```

## 清单与组件

- Application：`com.didjdk.adbhelper.MyApplication`（加载 `adbhelper` so、注册崩溃捕获）
- 启动页：`ConnectActivity`（`MAIN`/`LAUNCHER`）
- Activity：`MainActivity`（主界面，ViewPager + TabLayout + 悬浮按钮）、`ConnectActivity`（设备连接）、`FastbootActivity`、`FilePickerActivity`、`AppPickerActivity`、`SettingsActivity`、`RemoteActivity`、`UnlockActivity`（付费解锁）、`AboutActivity`、`FeedbackActivity`
- Provider：`androidx.core.content.FileProvider`，authorities = `com.didjdk.adbhelper.fileprovider`
- 权限：INTERNET、ACCESS_NETWORK_STATE、ACCESS_WIFI_STATE、READ/WRITE_EXTERNAL_STORAGE、MANAGE_EXTERNAL_STORAGE；`uses-feature android.hardware.usb.host`

## 代码分区（smali 包名 = java-source 包名，混淆后）

| 包 | 类数 | 说明 |
|---|---|---|
| `com.didjdk.adbhelper` | 15 | App 本体：10 个 Activity + Application + 2 个自定义 View + R |
| `c.c.a` | 563 | 主体框架：页面基类、各功能面板（`c.c.a.x3.*` 为页面/适配器）、终端会话 `r3`、加密工具 `z3.*` |
| `b.*` | 434 | 支撑库：`b.s.m` 通用工具、`b.b.c` Activity/Fragment 基类与配置管理、`b.m.b` ViewPager 组件、`b.w`/`b.h` UI 工具、`b.x`/`b.f`/`b.l` 图形与布局解析 |
| `c.b.a`、`c.d.a`、`c.a.a` | — | 第三方库混淆后的残留：Glide（`RequestBuilder`/`Glide` 可辨识）、Material 组件、矢量图/媒体支持 |
| `androidx.*`、`android.support.v4.*` | 88 | AndroidX 与旧 support 兼容层，被改名但逻辑完整 |

`c.c.a.x3.*` 下是功能页面，按面板拆分，例如 `c.c.a.x3.m0.z` 是文件管理面板（列表、上传/下载、删除、权限、时间格式化），`c.c.a.x3.i0.p`、`c.c.a.x3.k0.t` 等为其他面板。

## 功能与代码的对应关系（便于二次开发）

| 功能 | 入口/实现位置 |
|---|---|
| 设备连接（USB / TCP） | `ConnectActivity`（native，USB 权限、接口声明在 so）+ `c.c.a.x3.*` 面板 |
| 终端 / shell | `c.c.a.r3`（本地 sh 会话，native 线程体）+ 主界面 Tab |
| 文件管理 | `c.c.a.x3.m0.*`（Java，绝大部分逻辑可见） |
| 应用管理 | `AppPickerActivity` + `c.c.a.x3.i0.*` |
| 投屏 | `assets/scrcpy_server` + `c.c.a.*` 相关控制面板 |
| Fastboot | `FastbootActivity`（native 全流程） |
| 解锁高级版 | `UnlockActivity`（native 校验） |
| 设置 / 关于 / 反馈 | `SettingsActivity`、`AboutActivity`、`FeedbackActivity`（仅 onCreate 为 native） |

## 修改时要注意

1. **不要改包名就以为没事**：`FileProvider` 的 authorities、`assets` 释放路径、`/data/local/tmp` 相关路径都可能被 native 代码写死。改包名后至少同步改 `AndroidManifest.xml` 的 provider authorities 与 `res/xml/*` 里的路径配置。
2. **资源 ID**：`java-source/com/didjdk/adbhelper/R.java` 里是硬编码 ID，仅供阅读；正式改动请以 `project/res` + aapt2 生成的 R 为准，不要拿这份 R.java 去编译。
3. **签名**：原 APK 被注入过签名校验 killer，但工程里没有任何代码引用它，说明校验不在这层 Java 代码里；若发现改动后闪退，优先怀疑 native 里的校验，而不是 Java 层。
4. **ABI**：只提供 `arm64-v8a` 与 `armeabi-v7a`，x86 模拟器跑不起来；真机调试请用 ARM 设备。
