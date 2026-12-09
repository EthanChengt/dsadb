#!/usr/bin/env python3
"""生成「不依赖 so」的工程变体。

做三件事：
1. 把 smali 里每个 native 方法改成有方法体的占位实现（返回默认值；Activity 的 onCreate 调 super，
   避免 SuperNotCalledException）；
2. 删掉 project/lib 下的所有 .so；
3. 把 MyApplication 里的 System.loadLibrary 换成 nop。

产物在 build-noso/project，原始 project/ 不动。占位实现只保证能编译、能启动，功能是空的。
"""

import argparse
import re
import shutil
import subprocess
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
SRC = ROOT / "project"
DST = ROOT / "build-noso" / "project"

DECL = re.compile(r"^(?P<indent>\s*)\.method\s+(?P<flags>.+?)\s+native\s+(?P<name>[\w$<>]+)\((?P<params>[^)]*)\)(?P<ret>\S+)\s*$")
SUPER = re.compile(r"^\.super\s+L([\w/$]+);")


def stub_body(name: str, params: str, ret: str, superclass: str | None) -> list[str]:
    if name == "onCreate" and ret == "V" and superclass and params:
        # 生命周期入口必须回调 super，否则 Activity 直接抛 SuperNotCalledException
        return [
            "    .locals 0",
            "",
            f"    invoke-super {{p0, p1}}, L{superclass};->onCreate({params}){ret}",
            "",
            "    return-void",
        ]
    if ret == "V":
        return ["    .locals 0", "", "    return-void"]
    if ret in ("J", "D"):
        return ["    .locals 2", "", "    const-wide/16 v0, 0x0", "", "    return-wide v0"]
    if ret.startswith("L") or ret.startswith("["):
        return ["    .locals 1", "", "    const/4 v0, 0x0", "", "    return-object v0"]
    return ["    .locals 1", "", "    const/4 v0, 0x0", "", "    return v0"]


def stub_file(path: Path) -> int:
    lines = path.read_text(errors="ignore").splitlines()
    superclass = None
    for line in lines:
        m = SUPER.match(line)
        if m:
            superclass = m.group(1)
            break

    out, i, count = [], 0, 0
    while i < len(lines):
        m = DECL.match(lines[i])
        if not m:
            out.append(lines[i])
            i += 1
            continue
        # 找到本方法的 .end method
        j = i
        while j < len(lines) and not lines[j].strip().startswith(".end method"):
            j += 1
        if j >= len(lines):
            out.append(lines[i])
            i += 1
            continue
        flags = re.sub(r"\bnative\b", "", m.group("flags")).strip()
        decl = f"{m.group('indent')}.method {flags} {m.group('name')}({m.group('params')}){m.group('ret')}"
        out.append(decl)
        out.extend(stub_body(m.group("name"), m.group("params"), m.group("ret"), superclass))
        # 保留注解等原内容，去掉原声明行
        for k in range(i + 1, j):
            out.append(lines[k])
        out.append(lines[j])
        count += 1
        i = j + 1
    if count:
        path.write_text("\n".join(out) + "\n")
    return count


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--merge-smali", type=Path, default=None,
                        help="java2smali 产物目录；先把有真实实现的方法注入，再给剩下的补占位")
    ns = parser.parse_args()

    if DST.exists():
        shutil.rmtree(DST)
    DST.parent.mkdir(parents=True, exist_ok=True)
    shutil.copytree(SRC, DST)

    # 0. 先注入已还原的 Java 实现（此时还能按 native 声明定位方法）
    if ns.merge_smali:
        p = subprocess.run(
            [sys.executable, str(ROOT / "tools" / "merge_java.py"),
             "--smali", str(ns.merge_smali), "--target", str(DST)],
            text=True,
        )
        if p.returncode != 0:
            print("[x] 注入真实实现失败", file=sys.stderr)
            return p.returncode

    # 1. 剩余 native -> 占位
    total = 0
    files = 0
    for f in sorted(DST.rglob("*.smali")):
        n = stub_file(f)
        if n:
            files += 1
            total += n
    print(f"[+] 占位实现：{total} 个 native 方法，涉及 {files} 个类")

    # 2. 删 so
    removed = []
    lib = DST / "lib"
    if lib.exists():
        for so in sorted(lib.rglob("*.so")):
            removed.append(so.relative_to(DST).as_posix())
            so.unlink()
        shutil.rmtree(lib)
    print(f"[+] 删除原生库 {len(removed)} 个：{', '.join(removed) if removed else '无'}")

    # 3. 不加载 so
    app = DST / "smali" / "com" / "didjdk" / "adbhelper" / "MyApplication.smali"
    if app.is_file():
        text = app.read_text(errors="ignore")
        patched = text.replace(
            "invoke-static {v0}, Ljava/lang/System;->loadLibrary(Ljava/lang/String;)V",
            "nop",
        )
        app.write_text(patched)
        print("[+] MyApplication.loadLibrary 已置为 nop")

    # 4. 自检：不应再有 native 声明
    left = []
    for f in DST.rglob("*.smali"):
        for line in f.read_text(errors="ignore").splitlines():
            if line.lstrip().startswith(".method") and " native " in line:
                left.append(f.relative_to(DST).as_posix())
                break
    print(f"[+] 残留 native 声明：{len(left)} 处")
    return 1 if left else 0


if __name__ == "__main__":
    sys.exit(main())
