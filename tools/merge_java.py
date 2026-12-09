#!/usr/bin/env python3
"""把 java2smali 的产物合并回工程：只替换 native 方法的方法体。

策略是「按方法合并」而不是整类替换 —— 保留原类的字段、构造器、注解和访问标志，
只用编译出来的方法体换掉 native 声明，这样跨类引用（字段名/方法签名）不会被改动。

  python3 tools/merge_java.py --smali build/java2smali/smali --target build-noso/project

合并后会做一次引用自检：方法体里引用本类的字段/方法必须在目标类里存在，
否则运行期会 NoSuchFieldError / NoSuchMethodError。
"""

from __future__ import annotations

import argparse
import re
import sys
from pathlib import Path

CLASS_RE = re.compile(r"^\.class\s+(?:.*\s)?L([\w/$]+);\s*$")
METHOD_RE = re.compile(r"^\s*\.method\s+(.+?)\s*$")
FIELD_RE = re.compile(r"^\s*\.field\s+(?:.*?\s)?([\w$]+):(\S+)\s*$")
SIG_RE = re.compile(r"^(?P<name>[\w$<>]+)\((?P<params>[^)]*)\)(?P<ret>\S+)$")


def read(p: Path) -> list[str]:
    return p.read_text(errors="ignore").splitlines()


def class_of(lines: list[str]) -> str | None:
    for ln in lines[:20]:
        m = CLASS_RE.match(ln)
        if m:
            return m.group(1)
    return None


def split_sig(decl: str) -> tuple[str, str, str] | None:
    """从 .method 行的「标志 + 签名」里取出 (name, params, ret)。签名永远是最后一个词。"""
    words = decl.split()
    if not words:
        return None
    m = SIG_RE.match(words[-1])
    return (m.group("name"), m.group("params"), m.group("ret")) if m else None


def parse_methods(lines: list[str]) -> list[dict]:
    out = []
    i = 0
    while i < len(lines):
        m = METHOD_RE.match(lines[i])
        if not m:
            i += 1
            continue
        j = i + 1
        while j < len(lines) and not lines[j].strip().startswith(".end method"):
            j += 1
        sig = split_sig(m.group(1))
        out.append({
            "start": i, "end": min(j, len(lines) - 1),
            "decl": m.group(1), "sig": sig,
            "native": "native" in m.group(1).split()[:-1],
            "body": lines[i + 1:j],
        })
        i = j + 1
    return out


def fields_of(lines: list[str]) -> set[tuple[str, str]]:
    fs = set()
    for ln in lines:
        m = FIELD_RE.match(ln)
        if m:
            fs.add((m.group(1), m.group(2)))
    return fs


def deep_annotations(body: list[str]) -> list[str]:
    """保留方法体里的注解块（例如 @JavascriptInterface）。"""
    keep, i = [], 0
    while i < len(body):
        if body[i].strip().startswith(".annotation"):
            j = i
            while j < len(body) and not body[j].strip().startswith(".end annotation"):
                keep.append(body[j])
                j += 1
            if j < len(body):
                keep.append(body[j])
            i = j + 1
            continue
        i += 1
    return keep


def clean_body(body: list[str]) -> list[str]:
    """去掉编译产物的 .param（参数名可能和原类不一致）与行号信息。"""
    out = []
    for ln in body:
        s = ln.strip()
        if s.startswith(".param"):
            continue
        if s.startswith(".line"):
            continue
        if s.startswith(".source"):
            continue
        out.append(ln)
    # 去掉多余空行，保证 .registers/.locals 紧跟声明
    res: list[str] = []
    for ln in out:
        if ln.strip() == "" and res and res[-1].strip() == "":
            continue
        res.append(ln)
    while res and res[-1].strip() == "":
        res.pop()
    return res


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--smali", type=Path, required=True, help="java2smali 产出的 smali 目录")
    ap.add_argument("--target", type=Path, required=True, help="要写入的工程目录")
    ap.add_argument("--only", nargs="*", default=None, help="只处理这些类（描述符形式 c/c/a/r3）")
    ap.add_argument("--dry-run", action="store_true")
    args = ap.parse_args()

    compiled: dict[str, Path] = {}
    for f in sorted(args.smali.rglob("*.smali")):
        c = class_of(read(f))
        if c:
            compiled[c] = f

    targets: dict[str, Path] = {}
    for f in sorted(args.target.rglob("*.smali")):
        c = class_of(read(f))
        if c:
            targets[c] = f

    only = {o.strip("/") for o in args.only} if args.only else None
    total_replaced = total_left = added = 0
    missing_refs: list[str] = []
    warnings: list[str] = []
    report: list[str] = []

    for desc, cpath in compiled.items():
        if only is not None and desc not in only:
            continue
        tpath = targets.get(desc)
        if tpath is None:
            # 新增类（中转类/桥接类）：目标工程里没有就整类拷过去
            dst = args.target / "smali" / (desc + ".smali")
            dst.parent.mkdir(parents=True, exist_ok=True)
            dst.write_text("\n".join(read(cpath)) + "\n")
            added = added + 1
            report.append(f"[+] 新增类 L{desc};")
            continue
        tlines = read(tpath)
        clines = read(cpath)
        tmethods = parse_methods(tlines)
        cmethods = {m["sig"]: m for m in parse_methods(clines) if m["sig"]}
        tfields = fields_of(tlines)

        native = [m for m in tmethods if m["native"]]
        repl = [m for m in native if m["sig"] in cmethods]
        if not repl:
            print(f"[!] L{desc}; 没有可替换的 native 方法（目标 native {len(native)} 个）")
            continue

        # 从后往前替换，保证下标不失效
        out = list(tlines)
        for m in sorted(repl, key=lambda x: x["start"], reverse=True):
            comp = cmethods[m["sig"]]
            flags = re.sub(r"\bnative\b", "", m["decl"]).strip()
            flags = re.sub(r"\s+", " ", flags)
            block = [f".method {flags}"]
            block += clean_body(comp["body"])
            block += deep_annotations(m["body"])
            block.append(".end method")
            out[m["start"]:m["end"] + 1] = block

        text = "\n".join(out) + "\n"

        # 引用自检：本类字段/方法引用是否存在
        known_methods = {(x["sig"][0], f"({x['sig'][1]}){x['sig'][2]}") for x in tmethods if x["sig"]}
        known_methods |= {(x["sig"][0], f"({x['sig'][1]}){x['sig'][2]}") for x in cmethods.values() if x["sig"]}
        for ln in out:
            s = ln.strip()
            if f"L{desc};->" not in s:
                continue
            for ref in re.findall(rf"L{re.escape(desc)};->([\w$<>]+):(\S+)", s):
                if (ref[0], ref[1]) not in tfields:
                    missing_refs.append(f"L{desc};->{ref[0]}:{ref[1]} (field)")
            for ref in re.findall(rf"L{re.escape(desc)};->([\w$<>]+)(\([^)]*\)\S+)", s):
                if (ref[0], ref[1]) not in known_methods:
                    # 方法可能是从父类继承来的（getContext / getItem 之类），只告警不失败；
                    # 字段没有这个可能，字段缺失一定是运行期 NoSuchFieldError，直接失败。
                    warnings.append(f"L{desc};->{ref[0]}{ref[1]} (可能是继承方法)")

        if not args.dry_run:
            tpath.write_text(text)

        left = sum(1 for m in parse_methods(out) if m["native"])
        total_replaced += len(repl)
        total_left += left
        report.append(f"  L{desc};  {len(repl)}/{len(native)} 个 native 换成真实实现，剩 {left} 个占位")
        print(f"[+] L{desc}; -> {tpath.relative_to(args.target)}")

    print(f"[+] 合计替换 {total_replaced} 个方法，仍为占位 {total_left} 个")
    for line in report:
        print(line)
    if missing_refs:
        print("[x] 引用自检失败：")
        for r in sorted(set(missing_refs)):
            print("   ", r)
        return 2
    print("[+] 引用自检通过")
    return 0


if __name__ == "__main__":
    sys.exit(main())
