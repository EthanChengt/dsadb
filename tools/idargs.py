#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""从 listing 里按顺序抽出「findViewById 的实参 id + 随后的 checkcast 类型」。

dex2c 的形态：
    stur wReg, [x29, #-0x68]      ; 常量（可能是 mov/movk/add 折叠出来的）
    sub  x3, x29, #0x68
    blr  (findViewById)
    ...  d2c_resolve_class("android/widget/TextView") ; d2c_checkcast
所以按栈槽取常量、再往后找最近的 resolve_class 字符串，就能配对。

用法：python3 idargs.py <listing.txt>
"""
import re
import sys

from extract_refs import Image

IMG = None


def num(x):
    m = re.match(r"#?(-?0x[0-9a-fA-F]+|-?\d+)$", x)
    return int(m.group(1), 0) if m else None


def cstr_at(addr):
    try:
        s = IMG.cstr(addr)
    except Exception:
        return None
    return s


def load_cmap(path):
    m = {}
    if not path:
        return m
    import os
    if not os.path.exists(path):
        return m
    for line in open(path, encoding="utf-8"):
        p = line.split()
        if len(p) >= 3 and re.match(r"^[0-9a-f]+$", p[0]):
            m[int(p[0], 16)] = line.split("<", 1)[-1].rstrip("> \n")
    return m


def main():
    global IMG
    IMG = Image(sys.argv[3]) if len(sys.argv) > 3 else None
    cmap = load_cmap(sys.argv[4] if len(sys.argv) > 4 else None)
    path = sys.argv[1]
    regs, slots = {}, {}
    pending = None
    rows = []
    lines = [l.rstrip("\n") for l in open(path, encoding="utf-8") if l.strip() and not l.startswith("#")]
    for idx, line in enumerate(lines):
        p = line.split()
        if len(p) < 2:
            continue
        addr, mn = p[0], p[1]
        ops = "".join(p[2:]).replace(" ", "")
        args = [a for a in ops.split(",") if a]
        if mn in ("mov", "movz") and len(args) == 2:
            d, v = args
            n = num(v)
            if n is not None:
                regs[d] = n
            elif v in ("wzr", "xzr"):
                regs[d] = 0
            elif v in regs:
                regs[d] = regs[v]
            else:
                regs.pop(d, None)
        elif mn == "movk" and len(args) >= 2:
            d = args[0]
            imm = num(args[1])
            sh = num(args[2]) if len(args) > 2 else 0
            if imm is None:
                regs.pop(d, None)
                continue
            regs[d] = (regs.get(d, 0) & ~(0xFFFF << sh)) | (imm << sh)
        elif mn in ("add", "sub") and len(args) == 3:
            d, a, b = args
            n = num(b)
            if a == "x29" and n is not None and mn == "sub":
                pending = -n
                continue
            if n is not None and a in regs:
                regs[d] = regs[a] + (n if mn == "add" else -n)
            else:
                regs.pop(d, None)
        elif mn in ("stur", "str") and args and args[0].startswith("w"):
            m = re.search(r"\[(x29|sp), ?#(-?0x[0-9a-f]+)\]", ops)
            if m and args[0] in regs:
                slots[m.group(2)] = regs[args[0]]
        elif mn == "blr":
            if pending is not None:
                key = "-0x%x" % (-pending)
                rows.append([addr, slots.get(key), None, cmap.get(int(addr, 16))])
                pending = None
                # 往后找 checkcast 的类型
                for j in range(idx, min(idx + 40, len(lines))):
                    q = lines[j].split()
                    if len(q) > 2 and q[1] == "bl" and q[2].startswith("#0xd190"):
                        # 上一条 add x2, x2, #imm ；再上 adrp x2
                        for k in range(j - 1, max(j - 6, 0), -1):
                            r = lines[k].split()
                            if len(r) > 4 and r[1] == "add" and r[2] == "x2," and r[4].startswith("#0x"):
                                off = num(r[4])
                                page = 0
                                for kk in range(k - 1, max(k - 4, 0), -1):
                                    rr = lines[kk].split()
                                    if len(rr) > 3 and rr[1] == "adrp" and rr[2] == "x2,":
                                        page = num(rr[3]) or 0
                                        break
                                if IMG is not None:
                                    rows[-1][2] = cstr_at(page + (off or 0))
                                break
                        break
    for a, v, t, c in rows:
        if v is None:
            continue
        print("%-9s 0x%08x %-46s %-38s %s" % (a, v & 0xFFFFFFFF, (t or "")[:46], (c or "")[:38], hex(v)))


if __name__ == "__main__":
    main()
