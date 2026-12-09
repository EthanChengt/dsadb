#!/usr/bin/env python3
"""把还原出来的 Java 编译成 smali。

链路：ecj（编译 .java 到 .class）-> d8（.class 到 classes.dex）-> baksmali（dex 到 .smali）。

  python3 tools/java2smali.py --src java-recovered --out build/java2smali

编译期 classpath 由 android.jar + 可选的 --stub-dir（App 自身类的桩）组成。
产物目录结构：<out>/classes、<out>/dex、<out>/smali。
"""

from __future__ import annotations

import argparse
import shutil
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
TOOLS = ROOT / "ci" / "tools"
ECJ = TOOLS / "ecj.jar"
R8 = TOOLS / "r8.jar"
ANDROID_JAR = TOOLS / "android.jar"
APKTOOL = Path(ROOT / "tools" / "apktool.jar")
BAK_SRC = ROOT / "tools" / "bak" / "Bak.java"


def run(cmd: list[str], what: str) -> subprocess.CompletedProcess:
    p = subprocess.run(cmd, capture_output=True, text=True)
    if p.returncode != 0:
        print(f"[x] {what} 失败（exit={p.returncode}）", file=sys.stderr)
        print((p.stdout or "")[-4000:], file=sys.stderr)
        print((p.stderr or "")[-4000:], file=sys.stderr)
        raise SystemExit(1)
    return p


def ensure_bak(out: Path) -> Path:
    """编译 baksmali 调用器（apktool.jar 里的 smali 是 R8 处理过的，没有可用 main）。"""
    cls = out / "_bak"
    bak_class = cls / "Bak.class"
    if bak_class.is_file() and bak_class.stat().st_mtime >= BAK_SRC.stat().st_mtime:
        return cls
    cls.mkdir(parents=True, exist_ok=True)
    run(
        ["java", "-jar", str(ECJ), "-source", "8", "-target", "8", "-nowarn",
         "-cp", str(APKTOOL), "-d", str(cls), str(BAK_SRC)],
        "编译 Bak",
    )
    return cls


def collect(srcs: list[Path]) -> list[Path]:
    files: list[Path] = []
    for s in srcs:
        if s.is_dir():
            files.extend(sorted(s.rglob("*.java")))
        elif s.is_file() and s.suffix == ".java":
            files.append(s)
    return files


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--src", nargs="+", required=True, type=Path, help="Java 文件或目录")
    ap.add_argument("--out", type=Path, default=ROOT / "build" / "java2smali")
    ap.add_argument("--stub-dir", type=Path, action="append", default=[], help="App 自身类的 Java 桩目录，可多次指定")
    ap.add_argument("--cp-jar", type=Path, action="append", default=[], help="额外 classpath（如 tools/gen_stub_jar.py 生成的桩 jar）")
    ap.add_argument("--api", type=int, default=19)
    ap.add_argument("--keep-going", action="store_true", help="编译错误时继续（仅排查用）")
    args = ap.parse_args()

    for jar, label in ((ECJ, "ecj.jar"), (R8, "r8.jar"), (ANDROID_JAR, "android.jar"), (APKTOOL, "apktool.jar")):
        if not jar.is_file():
            print(f"[x] 缺少 {label}：{jar}（见 ci/tools/fetch-tools.sh）", file=sys.stderr)
            return 1

    files = collect(args.src)
    if not files:
        print("[x] 没有找到 .java", file=sys.stderr)
        return 1

    out = args.out.resolve()
    for sub in ("classes", "dex", "smali"):
        p = out / sub
        if p.exists():
            shutil.rmtree(p)
        p.mkdir(parents=True, exist_ok=True)

    for jar in args.cp_jar:
        if not jar.is_file():
            print(f"[x] 缺少 classpath：{jar}", file=sys.stderr)
            return 1
    cp = [str(ANDROID_JAR)] + [str(j.resolve()) for j in args.cp_jar] + [str(p.resolve()) for p in args.stub_dir]
    cmd = ["java", "-jar", str(ECJ), "-source", "8", "-target", "8", "-nowarn",
           "-encoding", "UTF-8", "-cp", ":".join(cp), "-d", str(out / "classes")]
    if args.keep_going:
        cmd.append("-proceedOnError")
    cmd += [str(f) for f in files]
    p = subprocess.run(cmd, capture_output=True, text=True)
    err = (p.stdout or "") + (p.stderr or "")
    problems = [ln for ln in err.splitlines() if "ERROR in" in ln or ln.startswith("----------")]
    class_files = sorted((out / "classes").rglob("*.class"))
    print(f"[*] ecj：{len(files)} 个源文件 -> {len(class_files)} 个 class，问题行 {len(problems)}")
    if p.returncode != 0 or not class_files:
        print(err[-6000:], file=sys.stderr)
        return 1
    if problems:
        print("[!] 编译期有错误，产物可能不完整", file=sys.stderr)
        print("\n".join(problems[:20]), file=sys.stderr)

    run(["java", "-cp", str(R8), "com.android.tools.r8.D8",
         "--min-api", str(args.api), "--lib", str(ANDROID_JAR),
         "--output", str(out / "dex")] + [str(c) for c in class_files], "d8")

    bak = ensure_bak(out)
    run(["java", "-cp", f"{APKTOOL}:{bak}", "Bak",
         str(out / "dex" / "classes.dex"), str(out / "smali"), str(args.api)], "baksmali")

    n = len(list((out / "smali").rglob("*.smali")))
    print(f"[+] {n} 个 smali -> {out / 'smali'}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
