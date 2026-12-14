#!/usr/bin/env python3
"""仓库级不变量检查。

这些断言对应的是「改了会静默坏掉」的地方：
- native 方法集合与基线一致（新增/删除必须在基线里显式体现）；
- 版本号与 ConnectActivity 里的 app_version 闸门一致；
- 构建所需的 assets / 菜单资源都在；
- 无 so 构建的类清单与还原源码对得上。

仓库里不放任何二进制：.so / 预置 APK 都不入库。若目录里恰好有原始 .so
（个人对照分析用），额外做导出符号的正反向核对；没有就跳过，不影响门禁。
"""

import re
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from _common import ROOT, Report, native_methods, read_apktool_yml

BASELINE = ROOT / "ci" / "baseline" / "native-methods.txt"
DEC_SO = ROOT / "analysis" / "libadbhelper.dec.so"

REQUIRED = [
    "project/AndroidManifest.xml",
    "project/apktool.yml",
    "project/assets/adb",
    "project/assets/fastboot",
    "project/assets/scrcpy_server",
    "project/res/menu/g.xml",
    "build.sh",
]

# 二进制件一律不入库：仓库是纯源码树，`bash ci/build-noso.sh` 不依赖任何 .so 或预置 APK。
# 手上有原始包的人可以把它们放到这些位置做对照分析，缺了不影响任何 CI 门禁。
OPTIONAL_BINARIES = [
    "project/lib/arm64-v8a/libadbhelper.so",
    "project/lib/armeabi-v7a/libadbhelper.so",
    "analysis/libadbhelper.dec.so",
]


def key(m: dict) -> str:
    return f"{m['class']}#{m['name']}{m['desc']}"


def main() -> int:
    rep = Report("check_repo")

    for rel in REQUIRED:
        p = ROOT / rel
        ok = p.is_file() and p.stat().st_size > 0
        rep.check(ok, f"存在且非空 {rel}", "" if ok else "缺失或为空")

    have_bin = [rel for rel in OPTIONAL_BINARIES if (ROOT / rel).is_file()]
    rep.note(f"仓库不含二进制件（.so 全 0 个）" if not have_bin else f"检测到本地对照用的二进制：{', '.join(have_bin)}（不入库）")

    # 无 so 构建的输入：清单里每个类都得有还原源码，否则构建时才会炸
    list_file = ROOT / "ci" / "noso-classes.txt"
    if list_file.is_file():
        wanted = [l.split("#")[0].strip() for l in list_file.read_text().splitlines()]
        wanted = [w for w in wanted if w]
        missing_src = [w for w in wanted if not (ROOT / "java-recovered" / f"{w}.java").is_file()]
        rep.check(not missing_src, f"无 so 类清单的 {len(wanted)} 个类都有还原源码",
                  "" if not missing_src else "缺 " + ", ".join(missing_src[:3]))

    if not (ROOT / "project/apktool.yml").is_file():
        return rep.finish()

    yml = read_apktool_yml()
    version_code = yml.get("versionInfo", {}).get("versionCode", "")
    version_name = yml.get("versionInfo", {}).get("versionName", "")
    min_sdk = yml.get("sdkInfo", {}).get("minSdkVersion", "")
    target_sdk = yml.get("sdkInfo", {}).get("targetSdkVersion", "")

    rep.check(version_code == "15", "versionCode 与 app_version 闸门一致", f"当前 {version_code}，应为 15；改版本号必须同步 ConnectActivity.onCreate 的闸门")
    rep.check(bool(re.match(r"^\d+\.\d+\.\d+$", version_name)), "versionName 形如 x.y.z", version_name)
    rep.check(min_sdk == "19", "minSdkVersion", min_sdk)
    rep.check(target_sdk == "28", "targetSdkVersion", target_sdk)

    # 应用 ID：清单 package 是唯一真相，基线里显式记录，改动必须同步
    manifest_path = ROOT / "project" / "AndroidManifest.xml"
    manifest = manifest_path.read_text(errors="ignore") if manifest_path.is_file() else ""
    m_pkg = re.search(r'<manifest[^>]*\bpackage="([^"]+)"', manifest)
    app_id = m_pkg.group(1) if m_pkg else ""
    id_file = ROOT / "ci" / "baseline" / "app-id.txt"
    if id_file.is_file() and "--update-baseline" in sys.argv:
        id_file.write_text(app_id + "\n")
        rep.note(f"应用 ID 基线更新为 {app_id}")
    want_id = id_file.read_text().strip() if id_file.is_file() else ""
    rep.check(bool(app_id) and app_id == want_id, "应用 ID 与基线一致", f"{app_id} vs {want_id}")

    # FileProvider authority 必须与代码里的常量对上，否则分享/安装会抛 IllegalArgumentException
    m_auth = re.search(r'<provider[^>]*android:authorities="([^"]+)"', manifest)
    auth = m_auth.group(1) if m_auth else ""
    rep.check(bool(auth), "声明了 FileProvider authority", auth)
    if auth:
        refs = [f for f in (ROOT / "project" / "smali").rglob("*.smali")
                if f'"{auth}"' in f.read_text(errors="ignore")]
        rep.check(bool(refs), "authority 在 smali 中有引用", f"{len(refs)} 处" if refs else "0 处，代码里会用到旧值")

    # native 声明 vs so 导出符号
    methods = native_methods()
    rep.check(len(methods) > 0, "smali 中能解析到 native 声明", f"{len(methods)} 个")
    if not DEC_SO.is_file():
        rep.note("没有 analysis/libadbhelper.dec.so，跳过 so 导出符号正反向核对（native 基线比对仍然生效）")
    if DEC_SO.is_file():
        blob = DEC_SO.read_bytes()
        missing = [m for m in methods if m["jni"].encode() not in blob]
        rep.check(not missing, "每个 native 声明都有 so 导出符号", "" if not missing else "缺失: " + ", ".join(m["jni"] for m in missing[:5]))
        # 反向：so 里的 Java_* 符号都应能在 smali 里对上（允许 __ 重载后缀与 $ 内部类）
        symbols = set(re.findall(rb"Java_[\w$]{3,120}", blob))
        declared = {m["jni"].encode() for m in methods}
        allow_file = ROOT / "ci" / "baseline" / "orphan-symbols.txt"
        allowed = set()
        if allow_file.is_file():
            for line in allow_file.read_text().splitlines():
                line = line.split("#", 1)[0].strip()
                if line:
                    allowed.add(line.encode())
        orphan = [s.decode() for s in symbols
                  if s not in allowed and not any(s == d or s.startswith(d + b"__") for d in declared)]
        rep.check(not orphan, "so 导出符号没有新增孤儿", "" if not orphan else f"{len(orphan)} 个无声明: " + ", ".join(orphan[:3]))
        rep.note(f"白名单内的孤儿符号 {len(allowed)} 个（见 ci/baseline/orphan-symbols.txt）")

    # 基线比对：新增/删除 native 必须显式改基线
    current = sorted(key(m) for m in methods)
    if "--update-baseline" in sys.argv:
        BASELINE.parent.mkdir(parents=True, exist_ok=True)
        BASELINE.write_text("\n".join(current) + "\n")
        rep.note(f"基线已更新：{len(current)} 条 -> {BASELINE.relative_to(ROOT)}")
    elif BASELINE.is_file():
        base = [l for l in BASELINE.read_text().splitlines() if l.strip()]
        added = sorted(set(current) - set(base))
        removed = sorted(set(base) - set(current))
        rep.check(
            not added and not removed,
            "native 方法集合与基线一致",
            "" if not (added or removed) else f"新增 {len(added)} / 删除 {len(removed)}" + (f"：{added[:3] or removed[:3]}" if (added or removed) else ""),
        )
        rep.check(len(current) == len(base), "native 方法数量", f"{len(current)} vs 基线 {len(base)}")
    else:
        rep.note("基线缺失，本次跳过比对（可用 --update-baseline 生成）")

    # 菜单资源：这个页面的菜单是 res/menu/g.xml，五项且 id 连号（0x7f09003e + 0..4? 实为 az/b6..b9）
    menu = ROOT / "project/res/menu/g.xml"
    if menu.is_file():
        xml = menu.read_text(errors="ignore")
        items = re.findall(r'<item[^>]*android:id="@(0x[0-9a-fA-F]+|[\w/]+)"', xml)
        rep.check(len(items) == 5, "res/menu/g.xml 项数", f"{len(items)} 项")

    killer = list((ROOT / "project/lib").glob("*/libSignatureKiller.so")) if (ROOT / "project/lib").is_dir() else []
    if killer:
        rep.note(f"本地留着 {len(killer)} 个 libSignatureKiller.so（不入库，无引用）")

    # 语义锚点：这四处都是「按机器码一对一核过、但写错了不报错只在真机上表现成怪现象」的地方。
    # 每条对应一次真机反馈，改动时必须同步这里的判断。
    def src(rel: str) -> str:
        p = ROOT / "java-recovered" / rel
        return p.read_text(errors="ignore") if p.is_file() else ""

    connect_impl = src("com/didjdk/adbhelper/ConnectImpl.java")
    rep.check("s.substring(0, idx + 1)" in connect_impl,
              "扫描局域网：前缀带结尾的点",
              "C() 里必须是 substring(0, idx+1)；少了 +1 会扫 192.168.17 这种不存在的网段，永远扫不到")

    adapter = src("com/didjdk/adbhelper/ConnectActivity$b.java")
    rep.check('findViewById(0x7f090275)' in adapter and "setText(item.c)" in adapter
              and '"USB"' in adapter,
              "设备列表行：上行型号 / 下行地址",
              "0x7f090275=qb 写上 item.c（型号），0x7f090274=qa 写 item.a 或 \"USB\"；写反会显示成 TextView 占位符")

    chan = src("c/c/a/r3.java")
    rep.check("this.c.read(buf)" in chan and "for (int k = 0; k < n; k++)" in chan
              and "for (int k = 0; k < len; k++)" not in chan,
              "命令通道：按 read() 返回值取字节",
              "按 available() 拷贝会把缓冲区尾部的 0 塞进流里，文件页解析出的名称/大小/时间会随刷新乱跳")

    main_src = src("com/didjdk/adbhelper/MainActivity.java")
    rep.check("TabLayout.g tab = this.B.g(i)" in main_src,
              "主界面：所有页签都补图标",
              "只靠 z(z) 的话只有当前页签有图标，其余页签是空白")

    return rep.finish()


if __name__ == "__main__":
    sys.exit(main())
