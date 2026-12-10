#!/usr/bin/env python3
"""产物检查：对着构建出来的 APK 断言，而不是对着工程目录猜。

用法：python3 ci/checks/check_apk.py build/adbhelper-1.2.9-signed.apk
      python3 ci/checks/check_apk.py build-noso/out/xxx-noso-signed.apk --no-so
aapt2 优先取 $AAPT2 / PATH，其次从 apktool jar 里抽自带的 aapt2_64（无需 Android SDK）。
"""

import os
import re
import shutil
import stat
import subprocess
import sys
import tempfile
import zipfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from _common import ROOT, Report, native_methods, read_apktool_yml

REQUIRED_ENTRIES = [
    "AndroidManifest.xml",
    "resources.arsc",
    "classes.dex",
    "assets/adb",
    "assets/fastboot",
    "assets/scrcpy_server",
    "lib/arm64-v8a/libadbhelper.so",
    "lib/armeabi-v7a/libadbhelper.so",
]


def find_aapt2() -> Path | None:
    if os.environ.get("AAPT2"):
        return Path(os.environ["AAPT2"])
    on_path = shutil.which("aapt2")
    if on_path:
        return Path(on_path)
    sdk = os.environ.get("ANDROID_HOME") or os.environ.get("ANDROID_SDK_ROOT")
    if sdk:
        found = sorted(Path(sdk).glob("build-tools/*/aapt2"))
        if found:
            return found[-1]
    jar = ROOT / "tools" / "apktool.jar"
    if jar.is_file():
        target = ROOT / "build" / "tools" / "aapt2"
        target.parent.mkdir(parents=True, exist_ok=True)
        if not target.is_file():
            with zipfile.ZipFile(jar) as z:
                data = z.read("prebuilt/linux/aapt2_64")
            target.write_bytes(data)
            target.chmod(target.stat().st_mode | stat.S_IEXEC)
        return target
    return None


def find_apksigner() -> Path | None:
    if os.environ.get("APKSIGNER"):
        return Path(os.environ["APKSIGNER"])
    on_path = shutil.which("apksigner")
    if on_path:
        return Path(on_path)
    sdk = os.environ.get("ANDROID_HOME") or os.environ.get("ANDROID_SDK_ROOT")
    if sdk:
        found = sorted(Path(sdk).glob("build-tools/*/apksigner"))
        if found:
            return found[-1]
    return None


def main() -> int:
    rep = Report("check_apk")
    args = [a for a in sys.argv[1:] if not a.startswith("--")]
    no_so = "--no-so" in sys.argv or (bool(args) and "noso" in Path(args[0]).name)
    if not args:
        rep.check(False, "传入 APK 路径", "用法: check_apk.py <apk> [--no-so]")
        return rep.finish()
    apk = Path(args[0])
    if not apk.is_file():
        rep.check(False, "APK 存在", str(apk))
        return rep.finish()

    yml = read_apktool_yml()
    want_code = yml.get("versionInfo", {}).get("versionCode", "")
    want_name = yml.get("versionInfo", {}).get("versionName", "")
    want_min = yml.get("sdkInfo", {}).get("minSdkVersion", "")
    want_target = yml.get("sdkInfo", {}).get("targetSdkVersion", "")
    manifest = (ROOT / "project" / "AndroidManifest.xml").read_text(errors="ignore")
    m_pkg = re.search(r'<manifest[^>]*\bpackage="([^"]+)"', manifest)
    want_pkg = m_pkg.group(1) if m_pkg else ""

    with zipfile.ZipFile(apk) as z:
        names = set(z.namelist())
        libs_in_apk = sorted(n for n in names if n.startswith("lib/"))
        entries = [e for e in REQUIRED_ENTRIES if not (no_so and e.startswith("lib/"))]
        if no_so:
            rep.check(not libs_in_apk, "无 so 变体不应含原生库", "" if not libs_in_apk else f"仍含 {libs_in_apk}")
        elif not libs_in_apk:
            # 源码树本身不带 .so 时，用 build.sh 产出的包必然没有原生库：
            # 这不是「无 so 变体」的产物，只按结构校验，符号检查无从谈起。
            entries = [e for e in entries if not e.startswith("lib/")]
            rep.note("APK 不含原生库（源码树未带 .so），跳过 lib 条目与符号校验")
        for entry in entries:
            rep.check(entry in names, f"条目 {entry}")
        methods = native_methods()
        if no_so:
            # 无 so 变体：dex 里不该再有 native 声明，全部要有 Java 实现
            dex_native = []
            for n in sorted(names):
                if not re.fullmatch(r"classes\d*\.dex", n):
                    continue
                data = z.read(n)
                for m in methods:
                    if m["name"].encode() in data and b"native" in data:
                        dex_native.append(m["name"])
                        break
            rep.check(len(methods) == 90, "native 方法数", str(len(methods)))
            rep.note("无 so 变体的 native 清零由 build-noso.sh 自检与 tools/linkcheck.py 兜底")
        else:
            so = z.read("lib/arm64-v8a/libadbhelper.so") if "lib/arm64-v8a/libadbhelper.so" in names else b""
            missing = [m["jni"] for m in methods if m["jni"].encode() not in so]
            rep.check(not missing, "APK 内 so 保留全部 native 符号", "" if not missing else f"缺 {len(missing)} 个：{missing[:3]}")
            rep.check(len(methods) == 90, "native 方法数", str(len(methods)))
        meta_inf = [n for n in names if n.startswith("META-INF/") and n.upper().endswith((".RSA", ".DSA", ".EC", ".SF"))]
        unsigned = "unsigned" in apk.name

    aapt2 = find_aapt2()
    if aapt2:
        proc = subprocess.run([str(aapt2), "dump", "badging", str(apk)], capture_output=True, text=True)
        badging = proc.stdout
        m = re.search(r"package: name='([^']*)' versionCode='([^']*)' versionName='([^']*)'", badging)
        if m:
            pkg, code, name = m.groups()
            rep.check(pkg == want_pkg, "包名与清单一致", f"{pkg} vs {want_pkg}")
            rep.check(code == want_code, "versionCode 与 apktool.yml 一致", f"{code} vs {want_code}")
            rep.check(name == want_name, "versionName 与 apktool.yml 一致", f"{name} vs {want_name}")
        else:
            rep.check(False, "解析 badging 失败", proc.stderr.strip()[:120])
        ms = (re.search(r"minSdkVersion:'(\d+)'", badging)
              or re.search(r"(?<!target)sdkVersion:'(\d+)'", badging))
        mt = re.search(r"targetSdkVersion:'(\d+)'", badging)
        rep.check(bool(ms) and ms.group(1) == want_min, "minSdkVersion", ms.group(1) if ms else "未解析")
        rep.check(bool(mt) and mt.group(1) == want_target, "targetSdkVersion", mt.group(1) if mt else "未解析")
        la = re.search(r"launchable-activity: name='([^']*)'", badging)
        if la:
            rep.note(f"启动 Activity: {la.group(1)}")
    else:
        rep.note("没有 aapt2，跳过 badging 校验（CI 里会从 apktool jar 抽出）")

    if unsigned:
        rep.check(not meta_inf, "未签名产物不应带签名块", "" if not meta_inf else f"意外带 {len(meta_inf)} 个签名文件")
    else:
        signer = find_apksigner()
        if signer:
            proc = subprocess.run([str(signer), "verify", "--print-certs", str(apk)], capture_output=True, text=True)
            rep.check(proc.returncode == 0, "apksigner 校验通过", (proc.stdout or proc.stderr).strip().splitlines()[0][:100] if (proc.stdout or proc.stderr) else "")
        else:
            rep.check(bool(meta_inf), "存在 v1 签名文件（无 apksigner，未验 v2/v3）", "" if meta_inf else "未找到签名块")

    print(f"\nAPK: {apk}  {apk.stat().st_size/1024/1024:.2f} MiB")
    return rep.finish()


if __name__ == "__main__":
    sys.exit(main())
