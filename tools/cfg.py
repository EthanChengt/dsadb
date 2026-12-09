#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
把 dex2c 函数切成基本块，只保留"有语义"的行（JNI 调用 / 引用解析 / 字符串 / 分支 / 立即数），
用于 a()、b() 这类分支交织方法的逐块裁决。

输出形如：
L_41b74:                      ; 入口
  41c1c  resolve_field  c/c/a/r3->c : Ljava/io/DataInputStream;
  41c34  JNI GetObjectField        -> t(c)
  ...
  41d08  blt L_42bf8
"""
import os
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM
from capstone.arm64 import ARM64_OP_REG, ARM64_OP_IMM, ARM64_OP_MEM

from extract_refs import Image, jni_name

BRANCH = ("b", "bl", "br", "blr", "cbz", "cbnz", "tbz", "tbnz",
          "b.eq", "b.ne", "b.lt", "b.le", "b.gt", "b.ge", "b.hi", "b.ls", "b.hs", "b.lo")


def blocks_of(insns):
    leaders = {insns[0].address}
    for i, ins in enumerate(insns):
        if ins.mnemonic.startswith("b") or ins.mnemonic in ("cbz", "cbnz", "tbz", "tbnz"):
            ops = ins.operands
            if ops and ops[-1].type == ARM64_OP_IMM:
                leaders.add(ops[-1].imm)
            if i + 1 < len(insns):
                leaders.add(insns[i + 1].address)
        elif ins.mnemonic in ("ret",):
            if i + 1 < len(insns):
                leaders.add(insns[i + 1].address)
    out, cur = [], []
    for ins in insns:
        if ins.address in leaders and cur:
            out.append(cur)
            cur = []
        cur.append(ins)
    if cur:
        out.append(cur)
    return out


def render(img, block):
    reg = {}
    lines = []
    for ins in block:
        m, ops = ins.mnemonic, ins.operands
        note = None
        if m == "adrp" and len(ops) == 2 and ops[0].type == ARM64_OP_REG:
            reg[ins.reg_name(ops[0].reg)] = ("page", ops[1].imm)
        elif m in ("add",) and len(ops) == 3 and ops[0].type == ARM64_OP_REG \
                and ops[1].type == ARM64_OP_REG and ops[2].type == ARM64_OP_IMM:
            d, s, imm = ins.reg_name(ops[0].reg), ins.reg_name(ops[1].reg), ops[2].imm
            if s in reg and reg[s][0] == "page":
                va = reg[s][1] + imm
                reg[d] = ("abs", va)
                txt = img.cstr(va)
                if txt is not None and 1 <= len(txt) < 60:
                    note = 'str "%s"' % txt.replace("\n", "\\n")
        elif m == "ldr" and len(ops) == 2 and ops[1].type == ARM64_OP_MEM \
                and ops[1].mem.base and ins.reg_name(ops[1].mem.base) in ("x8", "x9", "x10"):
            nxt = block[block.index(ins) + 1] if block.index(ins) + 1 < len(block) else None
            if nxt and nxt.mnemonic == "blr":
                idx = ops[1].mem.disp // 8
                note = "JNI %s" % jni_name(idx)
        elif m == "bl":
            name = img.plt.get(ops[0].imm)
            if name:
                short = name.split("P7_")[0].split("P8_")[0]
                note = short
                args = []
                for r in ("x2", "x3", "x4", "x5", "x6"):
                    if r in reg and reg[r][0] == "abs":
                        t = img.cstr(reg[r][1])
                        if t and 1 <= len(t) < 60:
                            args.append(t)
                if args:
                    note += " " + str(args)
        elif (m.startswith("b") or m in ("cbz", "cbnz", "tbz", "tbnz")) and ops \
                and ops[-1].type == ARM64_OP_IMM:
            if m in ("b.eq","b.ne","b.lt","b.le","b.gt","b.ge","b.hi","b.ls","b.hs","b.lo"):
                cond = ins.op_str.split(",")[0].strip() + " " + m[2:]
            else:
                cond = " ".join(ins.op_str.split(",")[:-1]).strip()
            note = ("if (%s) goto L_%x" % (cond, ops[-1].imm)) if m != "b" \
                else "goto L_%x" % ops[-1].imm
        elif m in ("mov", "movk", "movz") and ops and ops[0].type == ARM64_OP_REG \
                and ins.reg_name(ops[0].reg).startswith("w") and len(ops) == 2 \
                and ops[1].type == ARM64_OP_IMM:
            note = "const %d" % ops[1].imm if ops[1].imm < 0x100000 else "const 0x%x" % ops[1].imm
        elif m == "mvn" or (m == "mov" and len(ops) == 2 and ops[1].type == ARM64_OP_REG):
            pass
        if note:
            lines.append("  %-8x %-22s %s" % (ins.address, note, ""))
    return lines


def main():
    so, target, outdir = sys.argv[1], sys.argv[2], sys.argv[3]
    os.makedirs(outdir, exist_ok=True)
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True
    for s in img.syms:
        if s["name"].startswith("Java_") and target in s["name"] and s["size"]:
            insns = list(md.disasm(img.read(s["value"], s["size"]), s["value"]))
            out = ["# %s  (%d insns)" % (s["name"], len(insns))]
            n = 0
            for blk in blocks_of(insns):
                body = render(img, blk)
                if not body:
                    continue
                n += 1
                out.append("")
                out.append("L_%x:" % blk[0].address)
                out.extend(body)
            path = os.path.join(outdir, s["name"] + ".cfg.txt")
            open(path, "w").write("\n".join(out) + "\n")
            print("%s -> %d blocks" % (s["name"], n))


if __name__ == "__main__":
    main()
