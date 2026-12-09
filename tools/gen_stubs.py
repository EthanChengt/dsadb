#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""从 smali 生成 Java 桩源码，供 ecj 编译「还原出来的 Java」时解析继承链与跨类调用。

为什么要有桩：还原的类里有 findViewById / setContentView / getString 这类从父类继承来的调用，
ecj 需要知道父类是谁、有哪些方法。android.jar 只覆盖系统类，App 自己的类和 androidx 都在
classes.dex 里，没有对应的 .class 可给 ecj 看。桩只保留签名，方法体是返回默认值。

关键设计（都是为了能编译，不追求能运行）：
  * 不生成任何构造器 —— 每层都靠隐式无参构造器调 super()，父类有没有带参构造器都不影响；
  * 字段一律去掉 final —— 类不生成构造器，实例 final 字段无法「确定赋值」；
  * 类不声明成 abstract，非接口方法一律给方法体 —— 避免子类被迫实现一堆抽象方法；
  * 内部类按 Java 嵌套语法生成（`ConnectActivity$a` -> `ConnectActivity` 里的 `static class a`），
    因为源码里不能写 `View$OnClickListener` 这种二进制名；
  * 继承 java.lang.Enum 的类按普通类生成（Enum 的构造器是 protected，桩继承不了）；
  * 泛型签名丢失，返回原始类型，调用处需要自己转型。

用法：
  python3 tools/gen_stubs.py --out build/stubs/src
  python3 tools/gen_stubs.py --out build/stubs/src --skip c/c/a/r3
"""

from __future__ import annotations

import argparse
import re
import shutil
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]

CLASS_RE = re.compile(r"^\.class\s+(?P<flags>[^\sL]*\s*(?:[\w-]+\s+)*?)L(?P<name>[\w/$]+);\s*$")
SUPER_RE = re.compile(r"^\.super\s+L(?P<name>[\w/$]+);")
IMPL_RE = re.compile(r"^\.implements\s+L(?P<name>[\w/$]+);")
FIELD_RE = re.compile(r"^\.field\s+(?P<flags>(?:[\w-]+\s+)*?)(?P<name>[\w$]+):(?P<type>\S+)")
METHOD_RE = re.compile(r"^\.method\s+(?P<flags>(?:[\w-]+\s+)*?)(?P<name>[\w$<>]+)\((?P<params>[^)]*)\)(?P<ret>\S+)\s*$")

PRIM = {"V": "void", "Z": "boolean", "B": "byte", "S": "short", "C": "char",
        "I": "int", "J": "long", "F": "float", "D": "double"}

JAVA_KEYWORDS = {
    "abstract", "assert", "boolean", "break", "byte", "case", "catch", "char", "class",
    "const", "continue", "default", "do", "double", "else", "enum", "extends", "final",
    "finally", "float", "for", "goto", "if", "implements", "import", "instanceof", "int",
    "interface", "long", "native", "new", "package", "private", "protected", "public",
    "return", "short", "static", "strictfp", "super", "switch", "synchronized", "this",
    "throw", "throws", "transient", "try", "void", "volatile", "while", "true", "false",
    "null",
}


def type_of(desc: str) -> str:
    """smali 类型描述 -> Java 源码里的类型名（内部类用点号，泛型丢失）。"""
    desc = desc.strip()
    if desc in PRIM:
        return PRIM[desc]
    dims = 0
    while desc.startswith("["):
        dims += 1
        desc = desc[1:]
    if desc.startswith("L") and desc.endswith(";"):
        base = desc[1:-1].replace("/", ".").replace("$", ".")
    elif desc in PRIM:
        base = PRIM[desc]
    else:
        base = desc.replace("/", ".").replace("$", ".")
    return base + "[]" * dims


def parse_params(params: str) -> list[str]:
    out, i = [], 0
    while i < len(params):
        dims = 0
        while params[i] == "[":
            dims += 1
            i += 1
        c = params[i]
        if c == "L":
            j = params.index(";", i)
            out.append(type_of(params[i:j + 1]) + "[]" * dims)
            i = j + 1
        else:
            out.append(PRIM[c] + "[]" * dims)
            i += 1
    return out


def default_value(jtype: str) -> str:
    if jtype == "void":
        return ""
    if jtype == "boolean":
        return "return false;"
    if jtype == "long":
        return "return 0L;"
    if jtype == "float":
        return "return 0f;"
    if jtype == "double":
        return "return 0d;"
    if jtype in ("byte", "short", "char", "int"):
        return "return 0;"
    return "return null;"


def safe(name: str) -> str:
    return name + "_" if name in JAVA_KEYWORDS else name


class Klass:
    __slots__ = ("name", "flags", "super", "ifaces", "fields", "methods", "nested")

    def __init__(self, name: str):
        self.name = name
        self.flags: set[str] = set()
        self.super: str | None = None
        self.ifaces: list[str] = []
        self.fields: list[tuple[str, str]] = []
        self.methods: dict[str, tuple[str, list[str], str, set[str]]] = {}
        self.nested: list[Klass] = []

    @property
    def is_interface(self) -> bool:
        return "interface" in self.flags

    @property
    def is_annotation(self) -> bool:
        return "annotation" in self.flags

    @property
    def package(self) -> str:
        return self.name.rsplit("/", 1)[0].replace("/", ".") if "/" in self.name else ""

    @property
    def simple(self) -> str:
        return safe(self.name.rsplit("/", 1)[-1].rsplit("$", 1)[-1])


def parse(path: Path) -> Klass | None:
    lines = path.read_text(errors="ignore").splitlines()
    head = None
    for ln in lines[:80]:
        m = CLASS_RE.match(ln)
        if m:
            head = m
            break
    if not head:
        return None
    k = Klass(head.group("name"))
    k.flags = set(head.group("flags").split())

    for ln in lines:
        s = ln.strip()
        if not s.startswith("."):
            continue
        ms = SUPER_RE.match(s)
        if ms:
            k.super = ms.group("name")
            continue
        mi = IMPL_RE.match(s)
        if mi:
            k.ifaces.append(mi.group("name"))
            continue
        mf = FIELD_RE.match(s)
        if mf:
            if mf.group("name") == "this$0":
                continue
            k.fields.append((safe(mf.group("name")), type_of(mf.group("type"))))
            continue
        mm = METHOD_RE.match(s)
        if mm:
            pname, pparams, pret = mm.group("name"), mm.group("params"), mm.group("ret")
            if pname in ("<init>", "<clinit>"):
                continue
            key = f"{pname}({pparams}){pret}"
            k.methods[key] = (pname, parse_params(pparams), type_of(pret), set(mm.group("flags").split()))
    return k


def iface_methods_of(classes: dict[str, Klass], name: str, cache: dict[str, list]) -> list[tuple[str, list[str], str]]:
    if name in cache:
        return cache[name]
    cache[name] = []
    k = classes.get(name)
    if not k:
        return []
    acc = [(n, p, r) for (n, p, r, _f) in k.methods.values()]
    for i in k.ifaces:
        acc.extend(iface_methods_of(classes, i, cache))
    cache[name] = acc
    return acc


def emit_class(k: Klass, classes: dict[str, Klass], cache: dict[str, list], indent: int, nested: bool) -> list[str]:
    pad = "    " * indent
    out: list[str] = []

    if k.is_annotation:
        out.append(f"{pad}public @interface {k.simple} {{")
        out.append(f"{pad}}}")
        return out

    mods = "public static " if nested else "public "
    if k.is_interface:
        head = f"{pad}{mods}interface {k.simple}"
    else:
        head = f"{pad}{mods}class {k.simple}"

    supers: list[str] = []
    if not k.is_interface and k.super and k.super not in ("java/lang/Object", "java/lang/Enum"):
        supers.append(type_of("L%s;" % k.super) if k.super else "Object")
    supers.extend(type_of("L%s;" % i) for i in k.ifaces)

    if supers:
        if k.is_interface:
            head += " extends " + ", ".join(supers)
        else:
            head += " extends " + supers[0]
            if len(supers) > 1:
                head += " implements " + ", ".join(supers[1:])

    out.append(head + " {")

    for fname, ftype in k.fields:
        if ftype == k.simple:      # 自引用枚举常量之类，声明成自身类型没问题，保持原样
            pass
        out.append(f"{pad}    public {ftype} {fname};")

    have = {(n, tuple(p), r) for (n, p, r, _f) in k.methods.values()}
    if not k.is_interface:
        for iname in k.ifaces:
            for (n, p, r) in iface_methods_of(classes, iname, cache):
                if (n, tuple(p), r) in have:
                    continue
                args = ", ".join(f"{t} p{i}" for i, t in enumerate(p))
                out.append(f"{pad}    public {r} {safe(n)}({args}) {{ {default_value(r)} }}")
                have.add((n, tuple(p), r))

    for (pname, pparams, pret, _pflags) in k.methods.values():
        args = ", ".join(f"{t} p{i}" for i, t in enumerate(pparams))
        sig = f"{pad}    public {pret} {safe(pname)}({args})"
        if k.is_interface:
            out.append(sig + ";")
        else:
            out.append(sig + " { " + default_value(pret) + " }")

    for child in k.nested:
        out.extend(emit_class(child, classes, cache, indent + 1, True))

    out.append(f"{pad}}}")
    return out


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--src", action="append", default=[], help="smali 目录，默认 project/smali*")
    ap.add_argument("--out", type=Path, required=True)
    ap.add_argument("--skip", nargs="*", default=[], help="不生成桩的类（smali 路径，不含 .smali）")
    args = ap.parse_args()

    dirs = [Path(d) for d in args.src] if args.src else sorted(ROOT.glob("project/smali*"))
    dirs = [d for d in dirs if d.is_dir()]
    if not dirs:
        print("[x] 没找到 smali 目录", file=sys.stderr)
        return 1

    classes: dict[str, Klass] = {}
    for d in dirs:
        for p in d.rglob("*.smali"):
            k = parse(p)
            if k:
                classes[k.name] = k
    if not classes:
        print("[x] 没解析到类", file=sys.stderr)
        return 1

    skip = {s.strip().strip("/") for s in args.skip if s.strip()}

    # 组装嵌套关系：名字形如 A$b 且 A 也在这个名单里
    roots: list[Klass] = []
    for name, k in classes.items():
        if "$" in name:
            outer = name.rsplit("$", 1)[0]
            if outer in classes:
                classes[outer].nested.append(k)
                continue
        roots.append(k)

    def skipped(k: Klass) -> bool:
        return k.name in skip or k.name.replace("$", "_") in skip

    cache: dict[str, list] = {}
    out = args.out.resolve()
    if out.exists():
        shutil.rmtree(out)
    out.mkdir(parents=True, exist_ok=True)

    written = 0
    for k in sorted(roots, key=lambda c: c.name):
        if skipped(k):
            continue
        lines: list[str] = []
        if k.package:
            lines.append(f"package {k.package};")
            lines.append("")
        lines.extend(emit_class(k, classes, cache, 0, False))
        pkg_dir = out / k.package.replace(".", "/")
        pkg_dir.mkdir(parents=True, exist_ok=True)
        (pkg_dir / f"{k.simple}.java").write_text("\n".join(lines) + "\n", encoding="utf-8")
        written += 1

    print(f"[+] 生成 {written} 个桩文件（{len(classes)} 个类，跳过 {len(skip)}）-> {out}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
