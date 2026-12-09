#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""按顺序列出 listing 里通过 mov/movk/add 算出来的整数常量（及其被存进的栈槽）。

用法：python3 consts.py <listing.txt> <start-hex> <end-hex>
"""
import re
import sys

path, start, end = sys.argv[1], int(sys.argv[2], 16), int(sys.argv[3], 16)
regs = {}
out = []
for line in open(path, encoding="utf-8"):
    s = line.strip()
    if not s or s.startswith("#"):
        continue
    parts = s.split(None, 2)
    try:
        a = int(parts[0], 16)
    except ValueError:
        continue
    if not (start <= a < end):
        continue
    mnem = parts[1]
    ops = (parts[2] if len(parts) > 2 else "").split(";")[0].strip()
    f = [x.strip() for x in ops.split(",")]
    if mnem in ("mov", "movz") and len(f) >= 2 and re.fullmatch(r"#0x[0-9a-f]+|#\d+", f[1]) and f[0].startswith("w"):
        regs[f[0]] = int(f[1][1:], 0)
    elif mnem == "movk" and len(f) >= 3 and f[0].startswith("w"):
        shift = 0
        if "lsl" in f[2]:
            shift = int(f[2].split("#")[1])
        else:
            shift = 16
        v = regs.get(f[0], 0)
        imm = int(f[1][1:], 0)
        mask = ~(0xFFFF << shift) & 0xFFFFFFFF
        regs[f[0]] = (v & mask) | (imm << shift)
    elif mnem == "add" and len(f) >= 3 and f[0].startswith("w") and f[1].startswith("w") and f[2].startswith("#"):
        regs[f[0]] = (regs.get(f[1], 0) + int(f[2][1:], 0)) & 0xFFFFFFFF
    elif mnem in ("stur", "str") and len(f) >= 2 and f[0].startswith("w") and f[0] in regs:
        out.append((a, regs[f[0]]))
for a, v in out:
    print("%x  0x%x" % (a, v))
