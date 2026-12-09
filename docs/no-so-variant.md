# 无 so 变体（能编译的骨架）

```bash
bash ci/build-noso.sh
# -> build-noso/out/adb-tool-1.2.9-noso-signed.apk
```

脚本做三件事（原始 `project/` 不动，产物在 `build-noso/`）：

1. `tools/make_noso.py` 把 smali 里 **90 个 native 方法**全部改成有方法体的占位实现：按返回类型给默认值，Activity 的 `onCreate` 改成只调 `super`（否则会抛 `SuperNotCalledException`）；
2. 删掉 `lib/` 下 4 个 .so（`libadbhelper.so` 两个 ABI、`libSignatureKiller.so` 两个 ABI）；
3. 把 `MyApplication` 的 `System.loadLibrary("adbhelper")` 置为 `nop`。

自检：产物 885 个条目、无任何 `lib/` 条目、包名 `adb.tool`、单 dex、4.1 MiB。

## 这个包能做什么、不能做什么

| | 状态 |
| --- | --- |
| 编译 | ✅ apktool + aapt2 通过，apksigner 校验通过 |
| 安装 | ✅ 无原生库，装得上 |
| 启动 | 理论上能进到 Activity，但界面是空的（`setContentView` 在 native 的 `onCreate` 里，现在没了） |
| ADB 连接 / 终端 / USB / Fastboot | ❌ 全部是占位实现 |
| 稳定性 | 占位方法返回 null，Java 侧如果直接使用可能 NPE，需要看日志补 |

所以它是**编译基线**，不是可用版本。真正能用要等 native 逐个补回来。

## 90 个占位方法的分布（也是移植顺序）

| 优先级 | 类 | 方法数 | 说明 |
| --- | --- | --- | --- |
| P0 | `c.c.a.r3` | 6 | 命令通道，已有完整 Java 还原（`java-recovered/c/c/a/r3.java`，编译通过） |
| P0 | `com.didjdk.adbhelper.ConnectActivity` + 4 个内部类 | 18 | 已有完整 Java 还原（736 行），但依赖 entire AndroidX 类图，要转成 smali 或接 Java 编译管线 |
| P1 | 其余 9 个 Activity 的 `onCreate` | 9 | UI 装配，逐个按还原笔记重写 |
| P1 | `b.s.m`（工具类） | 5 | 资源释放、chmod、包名/版本闸门 |
| P2 | `c.c.a.z3.*`（加解密、支付、签名） | 7 | 付费解锁相关，可以先留空 |
| P2 | 其余 `c.c.a.*` | 45 | 适配器、对话框、USB 桥、终端等 |

把 native 换回 Java 有两条路：

- **A. 写 smali**：直接按 `analysis/pseudo/` 的伪代码和 `java-recovered/` 的成品，逐类补 smali。不用新增构建工具，但 736 行 Java 的 `ConnectActivity` 手写量很大。
- **B. 接 Java 编译管线**：ecj 编译 → d8 → baksmali → 落到 `project/smali`，然后删掉同名 native 声明。`d8` 已经在 `dependencies/caches/android-14/` 里，缺的是完整编译 classpath（`java-source/` 有 120 处反编译失败，需要先修）。

## 和「带 so 版本」的关系

带 so 的版本是当前唯一有完整功能的分支（`bash ci/build.sh`）。无 so 分支是为了把「不依赖原生库」这条链路先跑通：编译、打包、签名、自检都已经自动化，剩下的工作纯粹是把 90 个方法一个个填回来，不会再有构建层面的阻塞。
