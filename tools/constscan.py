#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 listing 里 mov/movk/add/sub 拼出来的常量还原出来。

dex2c 写常量常见两种形态：
  mov w8, #0x7f090000 ; movk w8, #0xc6 ; add w8, w25, #0x18b
伪代码生成器早先只看到 `add` 的偏移，于是 id 全错。这里按寄存器线性推一遍，
把「存进栈槽的常量」按地址打出来，再对着 callmap 的调用点人工/脚本配对。

用法：python3 constscan.py <listing.txt>
"""
import re
import sys


def main():
    regs = {}
    for line in open(sys.argv[1], encoding="utf-8"):
        s = line.strip()
        if not s or s.startswith("#"):
            continue
        parts = s.split()
        if len(parts) < 2:
            continue
        addr, mn = parts[0], parts[1]
        ops = " ".join(parts[2:]).replace(" ", "")
        args = [a for a in ops.split(",") if a]

        if mn in ("mov", "movz") and len(args) == 2:
            d, v = args
            if v.startswith("#"):
                regs[d] = int(v[1:], 0)
            elif v in ("wzr", "xzr"):
                regs[d] = 0
            elif v in regs:
                regs[d] = regs[v]
            else:
                regs.pop(d, None)
        elif mn == "movk" and len(args) >= 2:
            d = args[0]
            imm = int(args[1][1:], 0) if args[1].startswith("#") else 0
            shift = int(args[2][1:], 0) if len(args) > 2 else 0
            base = regs.get(d, 0) & 0xFFFFFFFF
            regs[d] = (base & ~(0xFFFF << shift)) | (imm << shift)
        elif mn in ("add", "sub") and len(args) == 3:
            d, a, b = args
            if b.startswith("#") and a in regs:
                imm = int(b[1:], 0)
                regs[d] = regs[a] + (imm if mn == "add" else -imm)
            else:
                regs.pop(d, None)
        elif mn in ("stur", "str") and "," in ops and args[0].startswith("w"):
            # stur w8, [x29, #-0x58]
            src = args[0]
            m = re.search(r"\[(x29|sp), ?#(-?0x[0-9a-f]+)\]", ops)
            if m and src in regs:
                print("%-9s %-10s %s = 0x%x" % (addr, m.group(1) + m.group(2), src, regs[src]))


if __name__ == "__main__":
    main()
