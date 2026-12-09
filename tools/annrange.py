#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""打印一段地址区间的反汇编，并给每个调用点标注解析到的方法/字段与虚表项。

用法：python3 annrange.py <decrypted.so> <函数名关键字> <起始地址> <结束地址>
"""
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM

from decompile2 import Func
from extract_refs import Image, jni_name


def main():
    so, target, lo, hi = sys.argv[1], sys.argv[2], int(sys.argv[3], 16), int(sys.argv[4], 16)
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True
    sym = [x for x in img.syms if target in x["name"] and x["size"]][0]
    f = Func(img, md, sym["name"], sym["value"], sym["size"])
    f.discover()
    rows = []
    for slot, lst in f.sigs.items():
        for a, (c, n, sig) in lst:
            rows.append((a, "%s.%s%s" % (c, n, sig)))
    for slot, lst in f.defs.items():
        for a, v in lst:
            if isinstance(v.data, str):
                rows.append((a, "class " + v.data))
    rows.sort()

    def near(a):
        best = None
        for aa, txt in rows:
            if aa <= a:
                best = txt
            else:
                break
        return best

    for ins in f.insns:
        if not (lo <= ins.address <= hi):
            continue
        note = ""
        if ins.mnemonic == "blr" and ins.address in f.vt:
            note = "  ; %s" % jni_name(f.vt[ins.address])
        elif ins.mnemonic == "bl":
            nm = img.plt.get(ins.operands[0].imm) or ""
            note = "  ; %s" % nm if nm else ""
        elif ins.mnemonic in ("b", "cbz", "cbnz") or ins.mnemonic.startswith("b."):
            note = "  ; ->" 
        n = near(ins.address)
        if n and (ins.mnemonic in ("blr", "bl")):
            note += " [%s]" % n
        print("%-8x %-8s %-40s%s" % (ins.address, ins.mnemonic, ins.op_str, note))


if __name__ == "__main__":
    main()
