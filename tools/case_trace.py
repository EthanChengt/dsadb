#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""从一个入口地址出发遍历基本块，按执行顺序打印语句。

用途：switch 分发的大函数（跳转表已经在 decompile2 里识别），
想单独看某个 case 到底做了什么，就从该 case 的目标地址走一遍。

用法：python3 case_trace.py <decrypted.so> <函数名关键字> <入口地址,逗号分隔>
"""
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM

from decompile2 import Func, State
from extract_refs import Image


def block_stmts(f, bi):
    s, e = f.blocks[bi]
    st = f.in_state[bi].copy()
    f.cur_bi = bi
    f.written = {}
    out = []
    i, callee = s, None
    while i < e:
        if i in f.fold:
            i = f.apply_fold(i, st)
            continue
        callee = f.step(i, st, callee, "emit", out)
        i += 1
    return out


def main():
    so, target, entries = sys.argv[1], sys.argv[2], sys.argv[3]
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True
    sym = [x for x in img.syms if target in x["name"] and x["size"]][0]
    f = Func(img, md, sym["name"], sym["value"], sym["size"])
    f.analyse()
    for ent in entries.split(","):
        a = int(ent, 16)
        bi = f.block_of.get(f.addr_idx[a])
        print("\n===== case @%x =====" % a)
        seen, stack = set(), [bi]
        order = []
        while stack:
            b = stack.pop(0)
            if b is None or b in seen:
                continue
            seen.add(b)
            order.append(b)
            stack.extend(f.succs(b))
        for b in order:
            s, e = f.blocks[b]
            print("-- %x..%x  preds=%d" % (f.insns[s].address, f.insns[e - 1].address,
                                           len(f.preds[b])))
            for a2, t in block_stmts(f, b):
                print("     %-6x %s" % (a2, t))


if __name__ == "__main__":
    main()
