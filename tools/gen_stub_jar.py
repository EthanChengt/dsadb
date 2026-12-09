#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 smali 里的每个类生成一个只有签名的 .class，打成 jar，给 ecj 当 classpath。

为什么不用「生成 Java 源码桩」：这个包被混淆过，包名和类名会互相遮蔽。比如包 b.s 里有
一个类叫 c，那么同一包里写 `c.c.a.d2` 会被解析成 `b.s.c` 的成员，javac/ecj 直接报
「c.c cannot be resolved to a type」。这类名字在 Java 源码里根本无法表达，所以只能绕过
编译器，直接按 class 文件格式写字节码 —— classpath 里的名字是原样的，不存在遮蔽问题。

桩的内容：
  * 每个类都有字段和方法签名（从 smali 抄），方法体一律返回默认值；
  * 额外塞一个 `<init>()V`，让「还原类调 super()」能通过编译；
  * 接口的方法标 abstract，不写方法体；
  * 不写 StackMapTable / LineNumberTable —— 它只用来编译期查签名，不进 dex。

用法：
  python3 tools/gen_stub_jar.py --out ci/tools/app-stubs.jar
"""

from __future__ import annotations

import argparse
import re
import struct
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]

CLASS_RE = re.compile(r"^\.class\s+(?P<flags>[^\sL]*\s*(?:[\w-]+\s+)*?)L(?P<name>[\w/$]+);\s*$")
SUPER_RE = re.compile(r"^\.super\s+L(?P<name>[\w/$]+);")
IMPL_RE = re.compile(r"^\.implements\s+L(?P<name>[\w/$]+);")
FIELD_RE = re.compile(r"^\.field\s+(?P<flags>(?:[\w-]+\s+)*?)(?P<name>[\w$]+):(?P<type>\S+)")
METHOD_RE = re.compile(r"^\.method\s+(?P<flags>(?:[\w-]+\s+)*?)(?P<name>[\w$<>]+)\((?P<params>[^)]*)\)(?P<ret>\S+)\s*$")

ACC_PUBLIC = 0x0001
ACC_PRIVATE = 0x0002
ACC_PROTECTED = 0x0004
ACC_STATIC = 0x0008
ACC_FINAL = 0x0010
ACC_SUPER = 0x0020
ACC_SYNCHRONIZED = 0x0020
ACC_VOLATILE = 0x0040
ACC_BRIDGE = 0x0040
ACC_TRANSIENT = 0x0080
ACC_VARARGS = 0x0080
ACC_NATIVE = 0x0100
ACC_INTERFACE = 0x0200
ACC_ABSTRACT = 0x0400
ACC_SYNTHETIC = 0x1000
ACC_ANNOTATION = 0x2000
ACC_ENUM = 0x4000

RET_OPS = {
    "V": (b"\xb1", 0),                      # return
    "Z": (b"\x03\xac", 1),                  # iconst_0 ireturn
    "B": (b"\x03\xac", 1),
    "S": (b"\x03\xac", 1),
    "C": (b"\x03\xac", 1),
    "I": (b"\x03\xac", 1),
    "J": (b"\x09\xad", 2),                  # lconst_0 lreturn
    "F": (b"\x0b\xae", 1),                  # fconst_0 freturn
    "D": (b"\x0e\xaf", 2),                  # dconst_0 dreturn
}


def desc_of_smali(t: str) -> str:
    return t.strip()


def slots(desc: str) -> int:
    if desc.startswith("["):
        return 1
    return 2 if desc in ("J", "D") else 1


class Pool:
    def __init__(self) -> None:
        self.items: list[bytes] = [b""]
        self.index: dict[bytes, int] = {}

    def utf8(self, s: str) -> int:
        b = b"\x01" + struct.pack(">H", len(s.encode())) + s.encode()
        return self._add(b, ("u", s))

    def cls(self, name: str) -> int:
        i = self.utf8(name)
        b = b"\x07" + struct.pack(">H", i)
        return self._add(b, ("c", name))

    def nat(self, name: str, desc: str) -> int:
        a, b = self.utf8(name), self.utf8(desc)
        raw = b"\x0c" + struct.pack(">HH", a, b)
        return self._add(raw, ("n", name, desc))

    def fieldref(self, owner: str, name: str, desc: str) -> int:
        c, n = self.cls(owner), self.nat(name, desc)
        return self._add(b"\x09" + struct.pack(">HH", c, n), ("f", owner, name, desc))

    def methodref(self, owner: str, name: str, desc: str) -> int:
        c, n = self.cls(owner), self.nat(name, desc)
        return self._add(b"\x0a" + struct.pack(">HH", c, n), ("m", owner, name, desc))

    def _add(self, raw: bytes, key) -> int:
        # key 化后去重（同一 key 生成的字节完全一致）
        if key in self.index:
            return self.index[key]
        # 两遍法太麻烦，这里用「先登记占位、最后统一排布」的做法：
        raise RuntimeError("pool 需要两遍构建")

    def build(self, requests: list) -> bytes:
        """requests: [(kind, key, argv...)]，按需登记后输出常量池字节。"""
        for kind, args in requests:
            if kind == "u":
                key = ("u", args[0])
                if key in self.index:
                    continue
                s = args[0].encode()
                self.index[key] = len(self.items)
                self.items.append(b"\x01" + struct.pack(">H", len(s)) + s)
            elif kind == "c":
                key = ("u", args[0])
                if key not in self.index:
                    raise RuntimeError("utf8 未先登记: " + args[0])
                self.index[("c", args[0])] = len(self.items)
                self.items.append(b"\x07" + struct.pack(">H", self.index[key]))
            elif kind in ("n", "f", "m"):
                if kind == "n":
                    a = self.index[("u", args[0])]
                    b = self.index[("u", args[1])]
                    self.index[("n", args[0], args[1])] = len(self.items)
                    self.items.append(b"\x0c" + struct.pack(">HH", a, b))
                else:
                    tag = b"\x09" if kind == "f" else b"\x0a"
                    c = self.index[("c", args[0])]
                    n = self.index[("n", args[1], args[2])]
                    self.index[(kind, args[0], args[1], args[2])] = len(self.items)
                    self.items.append(tag + struct.pack(">HH", c, n))
        return b"".join(self.items)


class ClassFile:
    """按 JVMS 顺序拼一个最小 class：常量池 -> 字段 -> 方法（带 Code）。"""

    def __init__(self, name: str, super_name: str, flags: int, ifaces: list[str],
                 inner_entries: list[tuple[str, str | None, str, int]] | None = None):
        self.inner_entries = inner_entries or []
        self.name = name
        self.super_name = super_name
        self.flags = flags
        self.ifaces = ifaces
        self.fields: list[tuple[int, str, str]] = []
        self.methods: list[tuple[int, str, str, bool, str, int, bool]] = []
        # (access, name, desc, is_static, ret_desc, arg_slots, has_body)

    def build(self) -> bytes:
        cp: list[bytes] = []
        idx: dict[tuple, int] = {}

        def utf8(s: str) -> int:
            key = ("u", s)
            if key in idx:
                return idx[key]
            b = s.encode()
            idx[key] = len(cp) + 1
            cp.append(b"\x01" + struct.pack(">H", len(b)) + b)
            return idx[key]

        def cls(n: str) -> int:
            key = ("c", n)
            if key in idx:
                return idx[key]
            i = utf8(n)
            idx[key] = len(cp) + 1
            cp.append(b"\x07" + struct.pack(">H", i))
            return idx[key]

        def nat(n: str, d: str) -> int:
            key = ("n", n, d)
            if key in idx:
                return idx[key]
            a, b = utf8(n), utf8(d)
            idx[key] = len(cp) + 1
            cp.append(b"\x0c" + struct.pack(">HH", a, b))
            return idx[key]

        def methodref(owner: str, n: str, d: str) -> int:
            key = ("m", owner, n, d)
            if key in idx:
                return idx[key]
            c, nn = cls(owner), nat(n, d)
            idx[key] = len(cp) + 1
            cp.append(b"\x0a" + struct.pack(">HH", c, nn))
            return idx[key]

        # ---- 先登记所有常量，再序列化，避免索引越过常量池 ----
        code_name = utf8("Code")
        inner_name = utf8("InnerClasses")
        this_i = cls(self.name)
        super_i = cls(self.super_name)
        iface_i = [cls(i) for i in self.ifaces]

        field_refs: list[tuple[int, int, int]] = []
        for (acc, n, d) in self.fields:
            field_refs.append((acc, utf8(n), utf8(d)))

        method_refs: list[tuple[int, int, int]] = []
        codes: list[bytes] = []
        for (acc, n, d, is_static, ret, argslots, has_body) in self.methods:
            ni, di = utf8(n), utf8(d)
            method_refs.append((acc, ni, di))
            if not has_body:
                codes.append(b"")
                continue
            if n == "<init>":
                mr = methodref(self.super_name, "<init>", "()V")
                codes.append(b"\x2a\xb7" + struct.pack(">H", mr) + b"\xb1")
            else:
                op, _ = RET_OPS.get(ret, (b"\x01\xb0", 1))
                codes.append(op)

        inner_refs: list[tuple[int, int, int, int]] = []
        for (inner, outer, simple, iflags) in self.inner_entries:
            inner_refs.append((cls(inner), cls(outer) if outer else 0,
                               utf8(simple) if simple else 0, iflags))

        out = bytearray()
        out += struct.pack(">IHH", 0xCAFEBABE, 0, 52)
        out += struct.pack(">H", len(cp) + 1)
        out += b"".join(cp)
        out += struct.pack(">HHH", self.flags, this_i, super_i)
        out += struct.pack(">H", len(iface_i))
        for i in iface_i:
            out += struct.pack(">H", i)
        out += struct.pack(">H", len(self.fields))
        for (acc, ni, di) in field_refs:
            out += struct.pack(">HHHH", acc, ni, di, 0)
        out += struct.pack(">H", len(self.methods))
        for k, (acc, ni, di) in enumerate(method_refs):
            out += struct.pack(">HHH", acc, ni, di)
            if not codes[k]:
                out += struct.pack(">H", 0)
                continue
            ret = self.methods[k][4]
            argslots = self.methods[k][5]
            is_static = self.methods[k][3]
            body = codes[k]
            max_stack = 2 if ret in ("J", "D") else 1
            max_locals = argslots + (0 if is_static else 1)
            attr = struct.pack(">HH", max_stack, max_locals) + struct.pack(">I", len(body)) + body
            attr += struct.pack(">HH", 0, 0)
            out += struct.pack(">H", 1) + struct.pack(">HI", code_name, len(attr)) + attr
        if inner_refs:
            attr = struct.pack(">H", len(inner_refs)) + b"".join(
                struct.pack(">HHHH", *e) for e in inner_refs)
            out += struct.pack(">H", 1) + struct.pack(">HI", inner_name, len(attr)) + attr
        else:
            out += struct.pack(">H", 0)
        return bytes(out)


def parse(path: Path):
    lines = path.read_text(errors="ignore").splitlines()
    head = None
    for ln in lines[:80]:
        m = CLASS_RE.match(ln)
        if m:
            head = m
            break
    if not head:
        return None
    name = head.group("name")
    flags = set(head.group("flags").split())
    sup, ifaces = "java/lang/Object", []
    fields, methods = [], []
    for ln in lines:
        s = ln.strip()
        if not s.startswith("."):
            continue
        m = SUPER_RE.match(s)
        if m:
            sup = m.group("name")
            continue
        m = IMPL_RE.match(s)
        if m:
            ifaces.append(m.group("name"))
            continue
        m = FIELD_RE.match(s)
        if m:
            fields.append((m.group("name"), m.group("type"), m.group("flags")))
            continue
        m = METHOD_RE.match(s)
        if m:
            methods.append((set(m.group("flags").split()), m.group("name"),
                            "(" + m.group("params") + ")" + m.group("ret")))
    return name, flags, sup, ifaces, fields, methods


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("--src", action="append", default=[])
    ap.add_argument("--out", type=Path, default=ROOT / "ci" / "tools" / "app-stubs.jar")
    ap.add_argument("--skip", nargs="*", default=[], help="额外跳过的类（smali 路径）")
    ap.add_argument("--no-inner", action="store_true",
                    help="不输出 InnerClasses 属性：混淆后的内部类名（a/b/c）会沿继承链遮蔽根包，"
                         "编译期用二进制名直接引用反而可行")
    args = ap.parse_args()

    dirs = [Path(d) for d in args.src] if args.src else sorted(ROOT.glob("project/smali*"))
    dirs = [d for d in dirs if d.is_dir()]
    if not dirs:
        print("[x] 没找到 smali 目录", file=sys.stderr)
        return 1

    parsed = {}
    for d in dirs:
        for p in d.rglob("*.smali"):
            r = parse(p)
            if r:
                parsed[r[0]] = r

    skip_path = ROOT / "ci" / "noso-classes.txt"
    skip: set[str] = set()
    if skip_path.is_file():
        for ln in skip_path.read_text().splitlines():
            ln = ln.split("#")[0].strip()
            if ln:
                skip.add(ln)
    for s_ in args.skip:
        skip.add(s_.strip().strip("/"))

    # 还原类的继承链：这条链上的类不输出 InnerClasses，否则它们混淆后的内部类名（a/b/c）
    # 会作为「继承来的嵌套类型」把根包 b./c./d. 遮蔽，导致源码里 b.s.m、c.c.a.* 全部写不出来。
    chain: set[str] = set()
    stack = [c for c in skip]
    while stack:
        cur = stack.pop()
        if cur in chain or cur not in parsed:
            continue
        chain.add(cur)
        _n, _f, sup, _i, _fl, _me = parsed[cur]
        stack.append(sup)
        stack.extend(_i)

    # 类名里带 $ 的类，给外层和自身都补 InnerClasses，否则 ecj 认不出 Outer.Inner 这种写法
    children: dict[str, list[str]] = {}
    for name in parsed:
        if "$" in name:
            outer = name.rsplit("$", 1)[0]
            if outer in parsed:
                children.setdefault(outer, []).append(name)

    out = args.out.resolve()
    out.parent.mkdir(parents=True, exist_ok=True)
    n = 0
    with zipfile.ZipFile(out, "w", zipfile.ZIP_DEFLATED) as z:
        for name, flags, sup, ifaces, fields, methods in parsed.values():
            if any(name == s_ or name.startswith(s_ + "$") for s_ in skip):
                continue
            inner_entries: list[tuple[str, str | None, str, int]] = []
            if args.no_inner or name.rsplit("$", 1)[0] in chain:
                inner_entries = []
            elif "$" in name:
                outer = name.rsplit("$", 1)[0]
                inner_entries.append((name, outer if outer in parsed else None,
                                      name.rsplit("$", 1)[1], ACC_PUBLIC | ACC_STATIC))
            if not args.no_inner and name not in chain:
                for child in children.get(name, []):
                    if child.rsplit("$", 1)[0] in chain:
                        continue
                    inner_entries.append((child, name, child.rsplit("$", 1)[1], ACC_PUBLIC | ACC_STATIC))
            is_iface = "interface" in flags
            acc = ACC_PUBLIC | ACC_SUPER
            if is_iface:
                acc = ACC_PUBLIC | ACC_INTERFACE | ACC_ABSTRACT
                if "annotation" in flags:
                    acc |= ACC_ANNOTATION
            if "enum" in flags:
                acc |= ACC_ENUM
            cf = ClassFile(name, sup, acc, ifaces, inner_entries)
            seen = set()
            for (fn, ft, fflags) in fields:
                if fn in seen:
                    continue
                seen.add(fn)
                facc = ACC_PUBLIC | (ACC_STATIC if "static" in fflags.split() else 0)
                cf.fields.append((facc, fn, ft))
            mseen = set()
            # 统一补一个无参构造器，方便还原类写 super()
            if not is_iface:
                cf.methods.append((ACC_PUBLIC, "<init>", "()V", False, "V", 0, True))
                mseen.add("<init>()V")
            for (mf, mn, md) in methods:
                key = mn + md
                if key in mseen:
                    continue
                mseen.add(key)
                if mn == "<clinit>":
                    continue
                desc_ret = md[md.rindex(")") + 1:]
                args_desc = md[1:md.rindex(")")]
                slots_n = 0
                i = 0
                while i < len(args_desc):
                    c = args_desc[i]
                    if c == "[":
                        while args_desc[i] == "[":
                            i += 1
                        if args_desc[i] == "L":
                            i = args_desc.index(";", i)
                        i += 1
                        slots_n += 1
                        continue
                    if c == "L":
                        i = args_desc.index(";", i) + 1
                        slots_n += 1
                        continue
                    slots_n += slots(c)
                    i += 1
                is_static = "static" in mf
                vis = ACC_PUBLIC
                if "protected" in mf:
                    vis = ACC_PROTECTED
                elif "private" in mf:
                    vis = ACC_PRIVATE
                if is_iface:
                    cf.methods.append((ACC_PUBLIC | ACC_ABSTRACT, mn, md, is_static, desc_ret, slots_n, False))
                else:
                    cf.methods.append((vis | (ACC_STATIC if is_static else 0), mn, md,
                                       is_static, desc_ret, slots_n, True))
            z.writestr(name + ".class", cf.build())
            n += 1

    size = out.stat().st_size
    print(f"[+] {n} 个桩 class -> {out} ({size} 字节)")
    return 0


if __name__ == "__main__":
    sys.exit(main())
