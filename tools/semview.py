#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
semview.py —— 把 dex2c 生成的 Java_* 函数压成「一行一个语义操作」的线性视图。

和 cfg.py 的区别：
  * 保留分支助记符（cbz / cbnz / tbz / b.eq ...），条件极性不再丢失；
  * resolve_* 折叠成后继调用的名字（字段带类型、方法带签名），不再单独占行；
  * 丢掉 ExceptionCheck / DeleteLocalRef / resolve 失败守卫等纯胶水。

用法：python3 semview.py <decrypted.so> <关键字> [输出文件]
"""
import re
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM
from capstone.arm64 import ARM64_OP_REG, ARM64_OP_IMM, ARM64_OP_MEM

from extract_refs import Image, jni_name

GLUE = ("ExceptionCheck", "DeleteLocalRef", "NewLocalRef", "PopLocalFrame",
        "PushLocalFrame", "ExceptionClear", "Throw", "DeleteGlobalRef")

BRANCHES = ("b", "bl", "br", "blr", "cbz", "cbnz", "tbz", "tbnz",
            "b.eq", "b.ne", "b.lt", "b.le", "b.gt", "b.ge",
            "b.hi", "b.ls", "b.hs", "b.lo", "b.mi", "b.pl", "b.vs", "b.vc")


def main():
    so, target = sys.argv[1], sys.argv[2]
    out_path = sys.argv[3] if len(sys.argv) > 3 else None
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True

    for s in img.syms:
        if not (s["name"].startswith("Java_") and target in s["name"] and s["size"]):
            continue
        insns = list(md.disasm(img.read(s["value"], s["size"]), s["value"]))
        out = ["# %s  (%d insns)" % (s["name"], len(insns))]
        page = {}
        recent = []
        last = {}          # 最近一次 resolve 的结果
        prev_name = ""     # 上一条 JNI 名，用于判断胶水
        i = 0
        while i < len(insns):
            ins = insns[i]
            m, ops = ins.mnemonic, ins.operands

            # adrp/add 折叠成常量或字符串
            if m == "adrp" and len(ops) == 2 and ops[0].type == ARM64_OP_REG:
                page[ins.reg_name(ops[0].reg)] = ops[1].imm
                i += 1
                continue
            if m == "add" and len(ops) == 3 and ops[0].type == ARM64_OP_REG \
                    and ops[1].type == ARM64_OP_REG and ops[2].type == ARM64_OP_IMM:
                d, b, imm = ins.reg_name(ops[0].reg), ins.reg_name(ops[1].reg), ops[2].imm
                if b in page:
                    va = page[b] + imm
                    txt = img.cstr(va)
                    if txt is not None and 1 <= len(txt) < 80:
                        out.append("  %-8x %s" % (ins.address, 'str "%s"' % txt.replace("\n", "\\n")))
                        recent = (recent + [txt])[-3:]
                        page[d] = va
                        i += 1
                        continue
                    page[d] = va
                i += 1
                continue

            # bl 到 helper（d2c_resolve_* / 其它静态）
            if m == "bl":
                name = img.plt.get(ops[0].imm) or ""
                short = name.split("P7_")[0].split("P8_")[0]
                args = []
                for r in ("x2", "x3", "x4", "x5", "x6"):
                    if r in page:
                        t = img.cstr(page[r])
                        if t and 1 <= len(t) < 80:
                            args.append(t)
                if "d2c_resolve_field" in short:
                    last["field"] = tuple((list(recent) + ["?", "?", "?"])[:3])
                    i += 1
                    continue
                if "d2c_resolve_method" in short:
                    last["method"] = tuple((list(recent) + ["?", "?", "?"])[:3])
                    i += 1
                    continue
                if "d2c_resolve_class" in short:
                    last["class"] = args[0] if args else ""
                    i += 1
                    continue
                if "d2c_check_cast" in short:
                    out.append("  %-8x cast %s" % (ins.address, args[0] if args else "?"))
                    i += 1
                    continue
                out.append("  %-8x call %s %s" % (ins.address, short, " ".join(args)))
                i += 1
                continue

            # JNI 虚表调用
            if m == "ldr" and len(ops) == 2 and ops[1].type == ARM64_OP_MEM \
                    and ops[1].mem.base and ins.reg_name(ops[1].mem.base) in ("x8", "x9", "x10"):
                nxt = insns[i + 1] if i + 1 < len(insns) else None
                if nxt is not None and nxt.mnemonic == "blr":
                    jn = jni_name(ops[1].mem.disp // 8)
                    if any(g in jn for g in GLUE):
                        prev_name = jn
                        i += 2
                        continue
                    if jn in ("GetObjectField", "GetBooleanField", "GetIntField",
                              "GetLongField", "GetStaticObjectField"):
                        cls, nm, sig = last.get("field", ("?", "?", "?"))
                        out.append("  %-8x get %s : %s   [%s]" % (ins.address, nm, sig, cls))
                    elif jn in ("SetObjectField", "SetBooleanField", "SetIntField",
                                "SetLongField", "SetStaticObjectField"):
                        cls, nm, sig = last.get("field", ("?", "?", "?"))
                        out.append("  %-8x put %s : %s   [%s]" % (ins.address, nm, sig, cls))
                    elif jn.startswith("Call"):
                        cls, nm, sig = last.get("method", ("?", "?", "?"))
                        out.append("  %-8x %s.%s%s" % (ins.address, cls.split("/")[-1], nm, sig))
                    elif jn == "NewStringUTF":
                        out.append("  %-8x newstr" % ins.address)
                    elif jn in ("GetObjectArrayElement", "SetObjectArrayElement"):
                        out.append("  %-8x arr %s" % (ins.address, jn))
                    else:
                        out.append("  %-8x %s" % (ins.address, jn))
                    prev_name = jn
                    i += 2
                    continue

            # 常量
            if m in ("mov", "movz") and len(ops) == 2 and ops[0].type == ARM64_OP_REG \
                    and ops[1].type == ARM64_OP_IMM and ins.reg_name(ops[0].reg).startswith("w"):
                imm = ops[1].imm
                out.append("  %-8x const %s" % (ins.address, ("0x%x" % imm) if imm >= 0x1000 else str(imm)))
                i += 1
                continue
            if m == "movk" and len(ops) == 3 and ops[0].type == ARM64_OP_REG and ops[2].type == ARM64_OP_IMM:
                out.append("  %-8x movk %s,#0x%x" % (ins.address, ins.reg_name(ops[0].reg), ops[2].imm))
                i += 1
                continue

            # 分支
            if m in BRANCHES and ops and ops[-1].type == ARM64_OP_IMM and m != "bl":
                tgt = ops[-1].imm
                if tgt in (0x31814, 0x317fc):
                    i += 1
                    continue
                ops_txt = ins.op_str.rsplit(",", 1)[0]
                out.append("  %-8x %-8s %s -> L_%x" % (ins.address, m, ops_txt, tgt))
                i += 1
                continue

            i += 1

        txt = "\n".join(out) + "\n"
        if out_path:
            open(out_path, "w").write(txt)
            print("%s -> %s (%d lines)" % (s["name"], out_path, len(out)))
        else:
            sys.stdout.write(txt)


if __name__ == "__main__":
    main()
