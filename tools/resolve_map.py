#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""导出函数内所有 d2c_resolve_* / FindClass / Get*MethodID 的解析结果。

用途：伪 Java 里出现 `new x1`、`l88.b`、`l370.g(...)` 这类退化名时，
按地址回到本表查出对应的类、方法、签名，作为人工校对的证据。

用法：python3 resolve_map.py <decrypted.so> <函数名关键字|*> <输出文件>
"""
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM
from capstone.arm64 import ARM64_OP_IMM, ARM64_OP_MEM, ARM64_OP_REG

sys.path.insert(0, __file__.rsplit("/", 1)[0])
from extract_refs import Image, jni_name  # noqa: E402

ALIAS = {"fp": "x29", "lr": "x30", "ip0": "x16", "ip1": "x17", "wsp": "sp"}


def nreg(r):
    r = ALIAS.get(r, r)
    return "x" + r[1:] if r and r[0] == "w" else r


def main():
    so, target, outpath = sys.argv[1], sys.argv[2], sys.argv[3]
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True

    def s(addr):
        b = img.read(addr, 256)
        return b.split(b"\0")[0].decode("utf-8", "replace")

    out = []
    for sym in img.syms:
        if not (sym["name"].startswith("Java_") and sym["size"]):
            continue
        if target != "*" and target not in sym["name"]:
            continue
        out.append("## %s  (%x, %d bytes)" % (sym["name"], sym["value"], sym["size"]))
        insns = list(md.disasm(img.read(sym["value"], sym["size"]), sym["value"]))
        for i, ins in enumerate(insns):
            if ins.mnemonic != "bl":
                continue
            tgt = ins.operands[0].imm
            nm = img.plt.get(tgt, "")
            keep = ("d2c_resolve" in nm or "FindClass" in nm or "GetMethodID" in nm
                    or "GetFieldID" in nm or "GetStaticMethodID" in nm
                    or "GetStaticFieldID" in nm or "NewObject" in nm
                    or "d2c_check_cast" in nm or "d2c_is_instance_of" in nm)
            if not keep:
                continue
            # 回溯收集 x0..x6 的立即数（adrp + add 成对）
            page = {}
            vals = {}
            for j in range(max(0, i - 16), i):
                p = insns[j]
                if p.mnemonic == "adrp":
                    dst = nreg(p.reg_name(p.operands[0].reg))
                    page[dst] = p.operands[1].imm
                elif p.mnemonic == "add" and p.operands[1].type == ARM64_OP_REG \
                        and p.operands[2].type == ARM64_OP_IMM:
                    src = nreg(p.reg_name(p.operands[1].reg))
                    if src in page:
                        vals[nreg(p.reg_name(p.operands[0].reg))] = page[src] + p.operands[2].imm
                elif p.mnemonic == "mov" and p.operands[1].type == ARM64_OP_IMM:
                    vals[nreg(p.reg_name(p.operands[0].reg))] = p.operands[1].imm
            parts = []
            for r in ("x4", "x5", "x6", "x2", "x1"):
                a = vals.get(r)
                if a and a > 0x1000:
                    try:
                        t = s(a)
                    except Exception:
                        continue
                    if t and all(32 <= ord(c) < 127 for c in t):
                        parts.append("%s=%s" % (r, t))
            out.append("  %-8x  %-22s %s" % (ins.address, nm.split("_")[-1] if nm else "?",
                                             "  ".join(parts)))
        out.append("")
    open(outpath, "w").write("\n".join(out) + "\n")
    print("\n".join(out[:40]))
    print("... -> %s" % outpath)


if __name__ == "__main__":
    main()
