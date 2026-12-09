#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""按函数名导出逐指令清单，格式与 analysis/listings 下已有文件一致。

用法：python3 listing.py <decrypted.so> <函数名关键字|*> <输出目录>
"""
import os
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM

from extract_refs import Image


def main():
    so, target, outdir = sys.argv[1], sys.argv[2], sys.argv[3]
    os.makedirs(outdir, exist_ok=True)
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    for s in img.syms:
        if not (s["name"].startswith("Java_") and s["size"]):
            continue
        if target != "*" and target not in s["name"]:
            continue
        code = img.read(s["value"], s["size"])
        lines = ["# function %x size=%d insns=%d" % (s["value"], s["size"], 0)]
        n = 0
        for ins in md.disasm(code, s["value"]):
            n += 1
            lines.append("  %-8x  %-8s %-44s" % (ins.address, ins.mnemonic,
                                                  " ".join(ins.op_str.split())))
        lines[0] = "# function %x size=%d insns=%d" % (s["value"], s["size"], n)
        path = os.path.join(outdir, s["name"] + ".txt")
        open(path, "w").write("\n".join(lines) + "\n")
        print("%s: %d insns" % (s["name"], n))


if __name__ == "__main__":
    main()
