#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""压缩轨迹：只打印调用、分支、常量填充和解析结果，用来读大体量函数。

每条调用会带上：JNI 名称、最近一次解析到的方法/字段、jvalue 实参（槽位有值才打印）。

用法：python3 trace.py <decrypted.so> <函数名关键字> [起始地址 结束地址]
"""
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM
from capstone.arm64 import ARM64_OP_IMM, ARM64_OP_MEM, ARM64_OP_REG

from decompile2 import Func, nreg
from extract_refs import Image, jni_name

ALIAS = {"fp": "x29", "lr": "x30", "ip0": "x16", "ip1": "x17", "wsp": "sp"}


def main():
    so, target = sys.argv[1], sys.argv[2]
    lo = int(sys.argv[3], 16) if len(sys.argv) > 3 else 0
    hi = int(sys.argv[4], 16) if len(sys.argv) > 4 else 1 << 62
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True
    sym = [x for x in img.syms if target in x["name"] and x["size"]][0]
    f = Func(img, md, sym["name"], sym["value"], sym["size"])
    f.discover()

    res = []
    for slot, lst in f.sigs.items():
        for a, (c, n, sig) in lst:
            res.append((a, "%s.%s%s" % (c, n, sig)))
    for slot, lst in f.defs.items():
        for a, v in lst:
            if isinstance(v.data, str):
                res.append((a, "class " + v.data))
    res.sort()

    def near(a):
        best = None
        for aa, txt in res:
            if aa <= a:
                best = txt
            else:
                break
        return best

    regs = {}

    def put(r, v):
        regs[nreg(r)] = v

    def get(r):
        return regs.get(nreg(r))

    def jv(base, k):
        return regs.get("jv%d" % (base * 8 + k))

    for ins in f.insns:
        a, m, ops = ins.address, ins.mnemonic, ins.operands
        if not (lo <= a <= hi):
            continue
        if m == "adrp" and len(ops) == 2:
            put(ins.reg_name(ops[0].reg), ("page", ops[1].imm))
            continue
        if m in ("mov", "movz") and len(ops) == 2 and ops[1].type == ARM64_OP_IMM:
            put(ins.reg_name(ops[0].reg), ("int", ops[1].imm))
            continue
        if m == "movk" and len(ops) == 2 and ops[1].type == ARM64_OP_IMM:
            cur = get(ins.reg_name(ops[0].reg))
            hw = (ops[1].imm & 0xffff)
            sh = 0
            if len(ops) > 2 and ops[2].type == ARM64_OP_IMM:
                sh = ops[2].imm
            val = (cur[1] if cur and cur[0] == "int" else 0) & ~(0xffff << sh)
            put(ins.reg_name(ops[0].reg), ("int", val | (hw << sh)))
            continue
        if m == "add" and len(ops) == 3 and ops[1].type == ARM64_OP_REG \
                and ops[2].type == ARM64_OP_IMM:
            src = get(ins.reg_name(ops[1].reg))
            if src and src[0] == "page":
                va = src[1] + ops[2].imm
                txt = img.cstr(va)
                put(ins.reg_name(ops[0].reg), ("str", txt) if txt else ("int", va))
            elif src and src[0] == "int":
                put(ins.reg_name(ops[0].reg), ("int", src[1] + ops[2].imm))
            else:
                put(ins.reg_name(ops[0].reg), None)
            continue
        if m in ("str", "stur", "stp") and ops[-1].type == ARM64_OP_MEM:
            mem = ops[-1].mem
            base = nreg(ins.reg_name(mem.base)) if mem.base else ""
            if base in ("x29", "sp") and -0x80 <= mem.disp <= -0x58:
                for k, o in enumerate(ops[:-1]):
                    if o.type != ARM64_OP_REG:
                        continue
                    v = get(ins.reg_name(o.reg))
                    if v:
                        regs["jv%d" % (mem.disp + 8 * k)] = v
            continue
        if m == "ldr" and len(ops) == 2 and ops[1].type == ARM64_OP_MEM:
            mem = ops[1].mem
            put(ins.reg_name(ops[0].reg), None)
            continue
        if m in ("bl", "blr"):
            if m == "bl":
                nm = img.plt.get(ops[0].imm) or "sub_%x" % ops[0].imm
                tag = nm
                if "d2c_resolve" in nm or "d2c_check" in nm:
                    extra = []
                    for r in ("x4", "x5", "x6", "x2"):
                        v = get(r)
                        if v and v[0] == "str":
                            extra.append(v[1])
                    print("%-8x RESOLVE %s" % (a, " ".join(extra)))
                    regs.clear()
                    continue
            else:
                idx = f.vt.get(a)
                tag = jni_name(idx) if idx is not None else "indirect"
            args = []
            for r in ("x1", "x2", "x3"):
                v = get(r)
                if v:
                    args.append("%s=%s" % (r, v[1] if v[0] == "str" else v[1]))
            n = near(a)
            print("%-8x CALL %-24s %s | %s" % (a, tag, " ".join(args), n or ""))
            regs.clear()
            continue
        if m == "ret":
            print("%-8x RET" % a)
            continue
        if m in ("b", "cbz", "cbnz", "tbz", "tbnz") or m.startswith("b."):
            tgt = ops[-1].imm if ops[-1].type == ARM64_OP_IMM else None
            if m == "b" and tgt is not None and not (lo <= tgt <= hi):
                print("%-8x JMP  ->%x (区间外)" % (a, tgt))
            else:
                cond = ""
                if m in ("cbz", "cbnz"):
                    v = get(ins.reg_name(ops[0].reg))
                    cond = "%s%s" % (ins.reg_name(ops[0].reg),
                                     "" if v is None else "(%s)" % v[1])
                print("%-8x BR   %-8s %s ->%x" % (a, m, cond,
                                                  tgt if tgt is not None else 0))
            regs.clear()
            continue


if __name__ == "__main__":
    main()
