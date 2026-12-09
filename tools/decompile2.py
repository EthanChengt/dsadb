#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
把 dex2c 生成的 Java_* 函数翻译成「带 goto 的伪 Java」，供人工结构化。

v1.1（decompile2.py）相对 v1.0 只做加法，v1.0 未改动：
  1. 结构化的虚表调用识别：`ldr x8,[env]` → `ldr x8,[x8,#off]` → `blr x8`
     三段式直接认成 JNI 虚表第 off/8 项，不再依赖数据流把 x19 认成 env。
     v1.0 在控制流汇合处把 x19 降级成寄存器名，导致整块调用被静默丢弃。
  2. blr 无法确定目标时按地址回查上面的表。
  3. 每个基本块末尾附一行覆盖率注释，未产出的指令条数可见。

v1.0 相对 v0.9 的三处改动：
  1. 懒解析折叠：d2c_resolve_field/method/class 的 cls*/id* 双槽整段折叠。
     输出里不再出现 [slot] 缓存守卫、resolve 调用和重载。
  2. 基本块数据流：每个块从「前驱交汇后的状态」开始模拟，块内做偏序定值传播，
     寄存器中途被复用也不会把 receiver 串味（msg.what 不再变成 this.what）。
  3. 异常表：ExceptionCheck 与 resolve 失败分支还原成 handler 边，
     按 handler 聚合成 try { } catch { goto L_h } 区间，并列出 catch 类型。

用法：python3 decompile.py <decrypted.so> <关键字|*> <输出目录>
"""
import os
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM
from capstone.arm64 import ARM64_OP_REG, ARM64_OP_IMM, ARM64_OP_MEM

from extract_refs import Image, jni_name

CALL_RET = {
    "CallObjectMethod": "Object", "CallBooleanMethod": "boolean",
    "CallByteMethod": "byte", "CallCharMethod": "char", "CallShortMethod": "short",
    "CallIntMethod": "int", "CallLongMethod": "long", "CallFloatMethod": "float",
    "CallDoubleMethod": "double", "CallVoidMethod": None,
    "CallStaticObjectMethod": "Object", "CallStaticBooleanMethod": "boolean",
    "CallStaticIntMethod": "int", "CallStaticLongMethod": "long",
    "CallStaticVoidMethod": None,
}
FIELD_GET = {
    "GetObjectField": "Object", "GetBooleanField": "boolean", "GetIntField": "int",
    "GetLongField": "long", "GetByteField": "byte", "GetShortField": "short",
    "GetCharField": "char", "GetFloatField": "float", "GetDoubleField": "double",
    "GetStaticObjectField": "Object", "GetStaticIntField": "int",
    "GetStaticBooleanField": "boolean", "GetStaticLongField": "long",
}
FIELD_SET = {"SetObjectField", "SetBooleanField", "SetIntField", "SetLongField",
             "SetByteField", "SetShortField", "SetCharField", "SetFloatField",
             "SetDoubleField", "SetStaticObjectField", "SetStaticIntField",
             "SetStaticBooleanField", "SetStaticLongField"}
NOISE = {"ExceptionCheck", "ExceptionClear", "DeleteLocalRef", "PushLocalFrame",
         "PopLocalFrame", "MonitorEnter", "MonitorExit", "ExceptionDescribe",
         "ReleaseStringUTFChars"}
CALLEE_SAVED = {"x%d" % i for i in range(19, 29)} | {"x29", "x30", "sp", "xzr", "wzr"}


ALIAS = {"fp": "x29", "lr": "x30", "ip0": "x16", "ip1": "x17",
         "wsp": "sp", "wzr": "xzr"}


def nreg(r):
    if not r:
        return r
    r = ALIAS.get(r, r)
    return "x" + r[1:] if r[0] in "wx" else r


def jcls(desc):
    """Ljava/lang/String; -> java.lang.String；java/io/IOException 也接受。"""
    if not desc:
        return "?"
    d = desc.strip('"')
    if d.startswith("L") and d.endswith(";"):
        d = d[1:-1]
    return d.replace("/", ".")


class Val:
    __slots__ = ("kind", "data")

    def __init__(self, kind, data=None):
        self.kind = kind
        self.data = data

    def key(self):
        return (self.kind, self.data)

    def __repr__(self):
        return "Val(%s,%r)" % (self.kind, self.data)


UNK = Val("unknown")


def meet(a, b, reg=None):
    if a is None:
        return b
    if b is None:
        return a
    if a.key() == b.key():
        return a
    return Val("reg", reg) if reg else UNK


class State:
    __slots__ = ("r", "slots")

    def __init__(self, r=None, slots=None):
        self.r = dict(r or {})
        self.slots = dict(slots or {})

    def copy(self):
        return State(self.r, self.slots)

    def get(self, reg):
        return self.r.get(nreg(reg), UNK)

    def put(self, reg, v):
        self.r[nreg(reg)] = v

    def merge(self, other):
        r = {k: meet(self.r.get(k), other.r.get(k), k) for k in set(self.r) | set(other.r)}
        s = {k: meet(self.slots.get(k), other.slots.get(k)) for k in set(self.slots) | set(other.slots)}
        self.r, self.slots = r, s


class Func:
    def __init__(self, img, md, name, start, size):
        self.img, self.md, self.name = img, md, name
        self.start = start
        self.insns = list(md.disasm(img.read(start, size), start))
        self.addr_idx = {ins.address: i for i, ins in enumerate(self.insns)}
        self.frame = 0
        self._find_frame()
        self.jt = {}
        self._scan_jt()
        self.labels = set()
        self._labels()
        self.ref_slots = {}       # slot -> Val（v1.0 的全局槽表，保留兼容）
        self.defs = {}            # slot -> [(addr, Val)]，按地址序，解决同槽复用
        self.sigs = {}            # slot -> [(addr, (cls,name,sig))]
        self.blk_ref = {}         # 块号 -> {slot: Val}
        self.cur_bi = -1
        self.method_sigs = {}     # slot -> (类, 方法, 签名)
        self.fold = {}            # insn idx -> end idx (exclusive)
        self.exc = {}             # insn idx -> handler addr
        self.blocks = []
        self._blocks()
        self.n_tmp = 0
        self.cmp = None
        self.canary = None
        self._scan_vt()

    def _scan_vt(self):
        """三段式识别 JNI 虚表调用：ldr d,[env] / ldr d,[d,#off] / blr d。"""
        env_regs = set()
        for ins in self.insns[:24]:
            if ins.mnemonic == "mov" and len(ins.operands) == 2 \
                    and ins.operands[1].type == ARM64_OP_REG:
                if nreg(ins.reg_name(ins.operands[1].reg)) == "x0":
                    env_regs.add(nreg(ins.reg_name(ins.operands[0].reg)))
        self.env_regs = env_regs
        self.vt = {}
        for k, ins in enumerate(self.insns):
            if ins.mnemonic != "ldr" or len(ins.operands) != 2:
                continue
            op1 = ins.operands[1]
            if op1.type != ARM64_OP_MEM:
                continue
            mem = op1.mem
            if not mem.base or mem.disp <= 8:
                continue
            d = nreg(ins.reg_name(ins.operands[0].reg))
            b = nreg(ins.reg_name(mem.base))
            if d != b or k + 1 >= len(self.insns):
                continue
            nx = self.insns[k + 1]
            if nx.mnemonic != "blr" or nreg(nx.reg_name(nx.operands[0].reg)) != d:
                continue
            for j in range(max(0, k - 5), k):
                p = self.insns[j]
                if p.mnemonic != "ldr" or len(p.operands) != 2:
                    continue
                op2 = p.operands[1]
                if op2.type != ARM64_OP_MEM:
                    continue
                m2 = op2.mem
                if not m2.base or m2.disp != 0:
                    continue
                if nreg(p.reg_name(p.operands[0].reg)) != d:
                    continue
                base = nreg(p.reg_name(m2.base))
                if base in env_regs or base == "x0":
                    self.vt[nx.address] = mem.disp // 8
                    break

    # ---------------------------------------------------------- 基础
    def _find_frame(self):
        for ins in self.insns[:16]:
            if ins.mnemonic == "add" and ins.op_str.startswith("x29, sp,"):
                self.frame = ins.operands[2].imm
                return
            if ins.mnemonic == "stp" and ins.op_str.startswith("x29, x30, [sp, #-"):
                self.frame = 0

    def slot_of(self, base, disp):
        if base == "sp":
            return disp - self.frame
        if base == "x29":
            return disp
        return None

    def _scan_jt(self):
        """识别 `cmp w,#n; b.hi L; adrp/add; ldrsw; add; br` 形式的 switch 跳转表。"""
        for i, ins in enumerate(self.insns):
            if ins.mnemonic != "br" or not ins.operands:
                continue
            reg = nreg(ins.reg_name(ins.operands[0].reg))
            base, cnt = None, None
            for j in range(i - 1, max(-1, i - 12), -1):
                p = self.insns[j]
                if p.mnemonic == "ldrsw" and len(p.operands) == 2 \
                        and p.operands[1].type == ARM64_OP_MEM \
                        and nreg(p.reg_name(p.operands[0].reg)) == reg:
                    m = p.operands[1].mem
                    b = nreg(p.reg_name(m.base)) if m.base else None
                    extra = 0
                    for k in range(j - 1, max(-1, j - 8), -1):
                        q = self.insns[k]
                        if not b or len(q.operands) < 2:
                            continue
                        if q.mnemonic == "add" and len(q.operands) == 3 \
                                and nreg(q.reg_name(q.operands[0].reg)) == b \
                                and q.operands[1].type == ARM64_OP_REG \
                                and nreg(q.reg_name(q.operands[1].reg)) == b \
                                and q.operands[2].type == ARM64_OP_IMM:
                            extra += q.operands[2].imm
                        elif q.mnemonic == "adrp" \
                                and nreg(q.reg_name(q.operands[0].reg)) == b:
                            base = q.operands[1].imm + extra
                            break
                    break
            if base is None:
                continue
            for k in range(i - 1, max(-1, i - 16), -1):
                q = self.insns[k]
                if q.mnemonic == "cmp" and len(q.operands) == 2 \
                        and q.operands[1].type == ARM64_OP_IMM:
                    cnt = q.operands[1].imm + 1
                    break
            if not cnt or not (0 < cnt <= 64):
                continue
            tgts = []
            for e in range(cnt):
                off = int.from_bytes(self.img.read(base + 4 * e, 4), "little", signed=True)
                t = base + off
                if t in self.addr_idx:
                    tgts.append(t)
            if tgts:
                self.jt[ins.address] = tgts

    def _labels(self):
        for tg in self.jt.values():
            for t in tg:
                self.labels.add(t)
        for ins in self.insns:
            if ins.mnemonic in ("b", "bl") or ins.mnemonic.startswith("b.") \
                    or ins.mnemonic in ("cbz", "cbnz", "tbz", "tbnz"):
                ops = ins.operands
                if ops and ops[-1].type == ARM64_OP_IMM:
                    self.labels.add(ops[-1].imm)

    def target(self, ins):
        ops = ins.operands
        if not ops or ops[-1].type != ARM64_OP_IMM:
            return None
        m = ins.mnemonic
        if m in ("b", "bl", "cbz", "cbnz", "tbz", "tbnz") or m.startswith("b."):
            return ops[-1].imm
        return None

    def _blocks(self):
        leaders = {0}
        for tg in getattr(self, "jt", {}).values():
            for t in tg:
                if t in self.addr_idx:
                    leaders.add(self.addr_idx[t])
        for i, ins in enumerate(self.insns):
            t = self.target(ins)
            if t is not None and t in self.addr_idx:
                leaders.add(self.addr_idx[t])
            m = ins.mnemonic
            if (t is not None or m in ("b", "ret", "br")) and i + 1 < len(self.insns):
                leaders.add(i + 1)
        starts = sorted(leaders)
        for k, s in enumerate(starts):
            e = starts[k + 1] if k + 1 < len(starts) else len(self.insns)
            if s < e:
                self.blocks.append((s, e))
        self.block_of = {}
        for bi, (s, e) in enumerate(self.blocks):
            for i in range(s, e):
                self.block_of[i] = bi

    def succs(self, bi):
        s, e = self.blocks[bi]
        last = self.insns[e - 1]
        out = []
        t = self.target(last)
        if t is not None and t in self.addr_idx:
            tb = self.block_of.get(self.addr_idx[t])
            if tb is not None and tb != bi:
                out.append(tb)
        m = last.mnemonic
        if m == "br" and last.address in self.jt:
            for t in self.jt[last.address]:
                tb = self.block_of.get(self.addr_idx[t])
                if tb is not None and tb != bi:
                    out.append(tb)
            return out
        if m != "b" and m != "br" and e < len(self.insns):
            nb = self.block_of.get(e)
            if nb is not None and nb != bi:
                out.append(nb)
        return out

    # ---------------------------------------------------------- 状态推进
    def _ldr_slot(self, ins, st):
        o = ins.operands
        if len(o) != 2 or o[1].type != ARM64_OP_MEM or not o[1].mem.base:
            return None, None
        base = nreg(ins.reg_name(o[1].mem.base))
        if base not in ("sp", "x29"):
            return None, None
        return self.slot_of(base, o[1].mem.disp), nreg(ins.reg_name(o[0].reg))

    def step(self, i, st, callee, mode, lines):
        """执行一条指令；返回新的 callee。lines 为 None 时不产出语句。"""
        ins = self.insns[i]
        m, ops = ins.mnemonic, ins.operands
        addr = ins.address
        emit = lines is not None

        def say(txt):
            if emit:
                lines.append((addr, txt))

        # ---- 栈槽读写
        if m in ("str", "stur", "stp"):
            if len(ops) >= 2 and ops[-1].type == ARM64_OP_MEM and ops[-1].mem.base:
                mem = ops[-1].mem
                base = nreg(ins.reg_name(mem.base))
                srcs = [nreg(ins.reg_name(o.reg)) for o in ops[:-1] if o.type == ARM64_OP_REG]
                # 序言里往 sp 负偏移保存 callee-saved，跳过
                if base == "sp" and mem.disp < 0:
                    return callee
                slot = None
                if base in ("sp", "x29"):
                    slot = self.slot_of(base, mem.disp)
                else:
                    bv = st.get(base)
                    if bv.kind == "slot":
                        slot = bv.data + mem.disp
                if slot is not None:
                    for k, r in enumerate(srcs):
                        if r in ("x29", "x30", "xzr", "wzr"):
                            continue
                        self.store(st, slot + 8 * k, st.get(r), addr)
                    return callee
        if m == "ldp" and ops[-1].type == ARM64_OP_MEM and ops[-1].mem.base:
            base = nreg(ins.reg_name(ops[-1].mem.base))
            if base in ("sp", "x29"):
                slot = self.slot_of(base, ops[-1].mem.disp)
                for k, o in enumerate(ops[:-1]):
                    if o.type != ARM64_OP_REG:
                        continue
                    dst = nreg(ins.reg_name(o.reg))
                    s2 = slot + 8 * k
                    st.put(dst, self.ref_slots.get(s2, st.slots.get(s2, Val("slot", s2))))
                return callee
        if m in ("ldr", "ldur"):
            dst = nreg(ins.reg_name(ops[0].reg))
            slot, _ = self._ldr_slot(ins, st)
            if slot is not None:
                v0 = self.lookup(slot, addr)
                if v0 is not None:
                    st.put(dst, v0)
                    st.slots[slot] = v0
                    return callee
                if slot in self.ref_slots:
                    st.put(dst, self.ref_slots[slot])
                elif slot in st.slots:
                    st.put(dst, st.slots[slot])
                else:
                    st.put(dst, Val("slot", slot))
                return callee
            if len(ops) == 2 and ops[1].type == ARM64_OP_MEM and ops[1].mem.base:
                base = nreg(ins.reg_name(ops[1].mem.base))
                bv = st.get(base)
                if bv.kind == "env":
                    st.put(dst, Val("vtable"))
                    return callee
                if bv.kind == "vtable" and 0 < ops[1].mem.disp // 8 < 260:
                    return ops[1].mem.disp // 8
                return callee

        if m == "and" and ins.op_str.startswith("w8, w0, #0xff"):
            self.exc_check = True
            return callee

        # ---- 栈保护
        if m == "mrs":
            self.canary = nreg(ins.reg_name(ops[0].reg))
            return callee
        if m == "ldr" and self.canary and nreg(ins.reg_name(ops[0].reg)) == self.canary \
                and len(ops) == 2 and ops[1].type == ARM64_OP_MEM \
                and nreg(ins.reg_name(ops[1].mem.base)) == self.canary:
            return callee
        if m == "ldur" and self.canary and nreg(ins.reg_name(ops[0].reg)) != self.canary \
                and "fp" in ins.op_str:
            return callee
        if m in ("cmp", "cmn") and self.canary and self.canary in ins.op_str:
            self.skip_next_cbnz = True
            return callee

        # ---- 立即数
        if m in ("mov", "movz") and len(ops) == 2 and ops[0].type == ARM64_OP_REG:
            dst = nreg(ins.reg_name(ops[0].reg))
            if ops[1].type == ARM64_OP_IMM:
                st.put(dst, Val("const", ops[1].imm))
            elif ops[1].type == ARM64_OP_REG:
                src = nreg(ins.reg_name(ops[1].reg))
                if src in ("wzr", "xzr"):
                    st.put(dst, Val("const", 0))
                elif src == "sp":
                    st.put(dst, Val("slot", -self.frame))
                else:
                    st.put(dst, st.get(src))
            return callee
        if m == "adrp" and len(ops) == 2:
            st.put(nreg(ins.reg_name(ops[0].reg)), Val("page", ops[1].imm))
            return callee
        if m in ("add", "sub") and len(ops) == 3 and ops[0].type == ARM64_OP_REG \
                and ops[1].type == ARM64_OP_REG and ops[2].type == ARM64_OP_IMM:
            dst, s0 = nreg(ins.reg_name(ops[0].reg)), nreg(ins.reg_name(ops[1].reg))
            imm = ops[2].imm if m == "add" else -ops[2].imm
            if nreg(ins.reg_name(ops[0].reg)) == "sp":
                return callee
            v = st.get(s0)
            if s0 == "sp":
                st.put(dst, Val("slot", imm - self.frame))
            elif s0 == "x29":
                st.put(dst, Val("slot", imm))
            elif v.kind == "page":
                va = v.data + imm
                txt = self.img.cstr(va)
                if txt is not None and 1 <= len(txt) < 100:
                    st.put(dst, Val("str", txt))
                else:
                    st.put(dst, Val("const", va))
            elif v.kind == "const":
                st.put(dst, Val("const", v.data + imm))
            elif v.kind == "slot":
                st.put(dst, Val("slot", v.data + imm))
            elif v.kind in ("env", "this"):
                st.put(dst, v)
            elif v.kind == "expr":
                st.put(dst, Val("expr", "%s%+d" % (v.data, imm)))
            else:
                st.put(dst, Val("expr", "%s%+d" % (fmt(st.get(s0)), imm)))
            return callee
        if m == "movk" and len(ops) >= 2 and ops[1].type == ARM64_OP_IMM:
            dst = nreg(ins.reg_name(ops[0].reg))
            shift = ops[2].imm if len(ops) > 2 else 0
            v = st.get(dst)
            base = v.data if v.kind == "const" else 0
            st.put(dst, Val("const", (base & ~(0xFFFF << shift)) | (ops[1].imm << shift)))
            return callee
        if m in ("cmp", "cmn", "tst") and len(ops) == 2:
            self.cmp = (fmt(st.get(nreg(ins.reg_name(ops[0].reg)))),
                        fmt(st.get(nreg(ins.reg_name(ops[1].reg)))
                            if ops[1].type == ARM64_OP_REG
                            else Val("const", ops[1].imm if ops[1].type == ARM64_OP_IMM else 0)),
                        m)
            if m == "tst":
                self.tst_reg = nreg(ins.reg_name(ops[0].reg))
            return callee
        if m in ("cset", "csetm") and len(ops) == 2 and isinstance(ops[1].imm, int):
            dst = nreg(ins.reg_name(ops[0].reg))
            cc = CC_NAMES.get(ops[1].imm)
            txt = self._cmp_txt(cc) if cc else "上次比较"
            say("boolean %s = (%s)" % (dst, txt))
            if cc == "ne":
                st.put(dst, Val("expr", "(not %s)" % txt))
            else:
                st.put(dst, Val("expr", txt))
            return callee

        # ---- 调用
        if m == "blr":
            if callee is None:
                callee = self.vt.get(addr)
            if callee is not None:
                self.jni(ins, st, callee, lines)
            return None
        if m == "bl":
            self.call(ins, st, mode, lines)
            return callee

        # ---- 分支
        if m in ("cbz", "cbnz"):
            if getattr(self, "exc_check", False):
                self.exc_check = False
                return callee
            dst = nreg(ins.reg_name(ops[0].reg))
            v = st.get(dst)
            if v.kind in ("unknown", "expr", "slot", "reg"):
                say("if (%s %s 0) goto L_%x" % (fmt(v), "==" if m == "cbz" else "!=", ops[-1].imm))
            return callee
        if m in ("b.ne", "b.eq") and getattr(self, "skip_next_cbnz", False):
            self.skip_next_cbnz = False
            return callee
        if m.startswith("b.") and ops and ops[-1].type == ARM64_OP_IMM:
            say("if (%s) goto L_%x" % (self._cmp_txt(m[2:]), ops[-1].imm))
            return callee
        if m == "b" and ops and ops[-1].type == ARM64_OP_IMM:
            say("goto L_%x" % ops[-1].imm)
            return callee
        if m in ("tbz", "tbnz"):
            test = getattr(self, "pending_test", None)
            self.pending_test = None
            if not test:
                j = i - 1
                while j > 0 and self.insns[j].mnemonic in ("mov", "movz"):
                    j -= 1
                if self.insns[j].mnemonic == "blr":
                    return callee
                if self.insns[j].mnemonic == "bl":
                    nm = self.img.plt.get(self.insns[j].operands[0].imm) or ""
                    if "d2c_" in nm:
                        return callee
            if test and nreg(ins.reg_name(ops[0].reg)) == "x0":
                say("if (%s%s) goto L_%x" % ("!" if m == "tbz" else "", test, ops[-1].imm))
            else:
                say("if (bit#%d(%s)) goto L_%x" % (ops[1].imm,
                                                  nreg(ins.reg_name(ops[0].reg)), ops[-1].imm))
            return callee
        if m == "ret":
            v = st.get("x0")
            if v.kind == "const":
                say("return %s" % fmt(v))
            elif v.kind == "expr":
                say("return %s" % fmt(v))
            else:
                say("return")
            return callee
        return callee

    def lookup(self, slot, addr):
        """取该地址处某个槽的解析结果：先看本块，再看此前最近的定值。"""
        v = self.blk_ref.get(self.cur_bi, {}).get(slot)
        if v is not None:
            return v
        best = None
        for a, val in self.defs.get(slot, ()):
            if a <= addr:
                best = val
            else:
                break
        return best

    def lookup_sig(self, slot, addr):
        best = None
        for a, sig in self.sigs.get(slot, ()):
            if a <= addr:
                best = sig
            else:
                break
        return best

    def apply_fold(self, i, st):
        """折叠段的守卫是 ldr reg,[slot]；直接把槽里的引用填回寄存器。"""
        ins = self.insns[i]
        if ins.mnemonic in ("ldr", "ldur"):
            slot, dst = self._ldr_slot(ins, st)
            if slot is not None:
                v = self.lookup(slot, ins.address)
                if v is None and slot in self.ref_slots:
                    v = self.ref_slots[slot]
                if v is not None:
                    st.put(dst, v)
                    st.slots[slot] = v
        # 被折叠的 resolve 段会写入别的槽，这里按地址序补记，保证跨块读到同一个值
        end = self.fold[i]
        eaddr = self.insns[end].address if end < len(self.insns) else 1 << 62
        for j in range(i, end):
            a = self.insns[j].address
            for slot, lst in self.defs.items():
                for daddr, val in lst:
                    if a < daddr < eaddr:
                        st.slots.setdefault(slot, val)
        return self.fold[i]

    def store(self, st, slot, val, addr):
        st.slots[slot] = val
        self.written[slot] = addr

    CC = {"eq": "==", "ne": "!=", "lt": "<", "le": "<=", "gt": ">", "ge": ">=",
          "hi": ">", "hs": ">=", "lo": "<", "ls": "<=", "mi": "< 0", "pl": ">= 0"}

    def _cmp_txt(self, cc):
        if not self.cmp:
            return "上次比较"
        a, b, _m = self.cmp
        if cc in ("mi", "pl"):
            return "%s %s" % (a, self.CC[cc])
        return "%s %s %s" % (a, self.CC.get(cc, "?" + cc), b)

    # ---------------------------------------------------------- 懒解析 / d2c 辅助
    def call(self, ins, st, mode, lines):
        nm = self.img.plt.get(ins.operands[0].imm) or ""
        addr = ins.address

        def say(t):
            if lines is not None:
                lines.append((addr, t))

        if "d2c_resolve_field" in nm or "d2c_resolve_method" in nm \
                or "d2c_resolve_class" in nm:
            if mode != "discover":
                return
            sort = "field" if "field" in nm else ("method" if "method" in nm else "class")
            idv = st.get("x2")
            slot = idv.data if idv.kind == "slot" else None
            if sort == "class":
                # d2c_resolve_class(env, jclass* out, const char* name, bool)：
                # 出参槽在 x1，类名字符串在 x2。v1.0 把两者都当 x2，导致 `new ?`。
                c = st.get("x2")
                idv = st.get("x1")
                cslot = idv.data if idv.kind == "slot" else None
                if c.kind == "str" and cslot is not None:
                    v = Val("ref", jcls(c.data))
                    self.ref_slots[cslot] = v
                    self.defs.setdefault(cslot, []).append((addr, v))
                    self.blk_ref.setdefault(self.cur_bi, {})[cslot] = v
                return
            cls, name = st.get("x4"), st.get("x5")
            tv = st.get("x6")          # 签名
            if cls.kind != "str" or name.kind != "str":
                return
            disp = name.data
            if slot is not None:
                sig = (jcls(cls.data), disp, jcls(tv.data) if tv.kind == "str" else "?")
                self.method_sigs[slot] = sig
                self.sigs.setdefault(slot, []).append((addr, sig))
                v = Val("ref", (disp, slot) if sort == "method" else disp)
                self.ref_slots[slot] = v
                self.defs.setdefault(slot, []).append((addr, v))
                self.blk_ref.setdefault(self.cur_bi, {})[slot] = v
            # 折叠：本条 bl 之后的重新加载，直到守卫目标
            return
        if "d2c_throw_exception" in nm:
            say("throw new %s()" % jcls(fmt(st.get("x2")).strip('"')))
            return
        if "d2c_is_instance_of" in nm:
            self.pending_test = "%s instanceof %s" % (
                fmt(st.get("x1")), jcls(fmt(st.get("x2")).strip('"')))
            return
        if "d2c_check_cast" in nm:
            say("%s = (%s) %s" % (fmt(st.get("x1")), jcls(fmt(st.get("x3")).strip('"')),
                                  fmt(st.get("x1"))))
            return
        if "d2c_filled_new_array" in nm:
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("Object[] %s = new Object[]{%s}" % (t, ", ".join(self.args(st))))
            return
        if "d2c_" in nm:
            return
        if nm in ("__stack_chk_fail", "__stack_chk_guard"):
            return

    def jni(self, ins, st, idx, lines):
        addr = ins.address

        def say(t):
            if lines is not None:
                lines.append((addr, t))

        jn = jni_name(idx)
        if jn in NOISE:
            if jn == "ExceptionCheck":
                pass
            return
        a1 = fmt(st.get("x1"))
        a2 = fmt(st.get("x2"))
        if jn == "NewLocalRef":
            st.put("x0", st.get("x1"))
            return
        if jn in FIELD_GET:
            expr = "%s.%s" % (a1, a2)
            st.put("x0", Val("expr", expr))
            return
        if jn in FIELD_SET:
            say("%s.%s = %s" % (a1, a2, fmt(st.get("x3"))))
            return
        msig = st.get("x2")
        mslot = msig.data[1] if (msig.kind == "ref" and isinstance(msig.data, tuple)) else None
        for k, r in CALL_RET.items():
            if jn.startswith(k):
                call = "%s.%s(%s)" % (a1, a2, ", ".join(self.args(st, self.np(mslot))))
                if r:
                    t = self.tmp(addr)
                    st.put("x0", Val("expr", t))
                    say("%s %s = %s" % (r, t, call))
                else:
                    st.put("x0", UNK)
                    say(call)
                return
        if jn == "NewStringUTF":
            v = st.get("x1")
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            if v.kind == "str":
                say('String %s = "%s"' % (t, v.data))
            else:
                say("String %s = <jstring>" % t)
            return
        if jn == "NewByteArray":
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("byte[] %s = new byte[%s]" % (t, a1))
            return
        if jn == "AllocObject":
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("%s %s = new %s" % ("Object", t, jcls(a1)))
            return
        if jn == "ExceptionOccurred":
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("Object %s = exception" % t)
            return
        if jn == "Throw":
            say("throw %s" % a1)
            return
        if jn == "GetObjectClass":
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("Class %s = %s.getClass()" % (t, a1))
            return
        if jn == "GetStringUTFChars":
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("String %s = %s.toString()" % (t, a1))
            return
        if jn in ("GetArrayLength",):
            t = self.tmp(addr)
            st.put("x0", Val("expr", t))
            say("int %s = %s.length" % (t, a1))
            return
        args = self.args(st)
        say("%s(%s)" % (jn, ", ".join([x for x in [a1, a2] + args if x not in ("?", "null")])))

    def args(self, st, want=None):
        """jvalue 数组：base 是最低地址，实参按 base, base+8, ... 排。"""
        v = st.get("x3")
        out = []
        if v.kind == "slot":
            base = v.data
            for k in range(0, 8):
                if want is not None and k >= want:
                    break
                slot = base + 8 * k
                if slot not in st.slots:
                    break
                if slot not in self.written:
                    break
                out.append(fmt(st.slots[slot]))
        return out

    def np(self, slot):
        """方法签名里的形参个数。"""
        sig = self.method_sigs.get(slot, (None, None, "?"))[2]
        if slot is not None and self.cur_bi >= 0:
            got = self.lookup_sig(slot, 1 << 62)
            if got:
                sig = got[2]
        if not sig or not sig.startswith("("):
            return None
        i, n = 1, 0
        while i < len(sig) and sig[i] != ")":
            c = sig[i]
            if c == "[":
                i += 1
                continue
            if c == "L":
                j = sig.find(";", i)
                i = j + 1 if j > 0 else len(sig)
            else:
                i += 1
            n += 1
        return n

    def tmp(self, addr=None):
        if addr is None:
            self.n_tmp += 1
            return "t%d" % self.n_tmp
        return "v%x" % (addr - self.start)

    # ---------------------------------------------------------- 三遍
    def discover(self):
        """找出 resolve 折叠区间与异常边（块内状态已足够：参数都是紧邻常量）。"""
        for bi, (s, e) in enumerate(self.blocks):
            self.cur_bi = bi
            st = State()
            self.written = {}
            callee = None
            i = s
            while i < e:
                if i in self.fold:
                    i = self.apply_fold(i, st)
                    continue
                callee = self.step(i, st, callee, "discover", None)
                i += 1
        self._fold_resolves()
        self._find_exc()

    def exc_target(self):
        return {}

    def _fold_resolves(self):
        """把 guard(ldr/cbnz) -> resolve -> 重载 的整段记录为折叠区间。"""
        for i, ins in enumerate(self.insns):
            if ins.mnemonic != "cbnz" or len(ins.operands) != 2:
                continue
            reg = nreg(ins.reg_name(ins.operands[0].reg))
            skip_to = ins.operands[-1].imm
            if i == 0:
                continue
            prev = self.insns[i - 1]
            if prev.mnemonic not in ("ldr", "ldur"):
                continue
            slot, dst = self._ldr_slot(prev, State())
            if slot is None or dst != reg:
                continue
            found = None
            for k in range(i + 1, min(i + 14, len(self.insns))):
                if self.insns[k].address >= skip_to:
                    break
                if self.insns[k].mnemonic == "bl":
                    nm = self.img.plt.get(self.insns[k].operands[0].imm) or ""
                    if "d2c_resolve_" in nm:
                        found = k
                        break
            if found is None:
                continue
            self.fold[i - 1] = self.addr_idx.get(skip_to, len(self.insns))

    def _find_exc(self):
        insns = self.insns
        for i, ins in enumerate(insns):
            if ins.mnemonic == "and" and ins.op_str.startswith("w8, w0, #0xff"):
                nx = insns[i + 1] if i + 1 < len(insns) else None
                if nx is not None and nx.mnemonic in ("cbnz", "cbz"):
                    j = i - 1
                    while j >= 0 and insns[j].mnemonic in ("mov", "movz", "orr"):
                        j -= 1
                    if j >= 0 and insns[j].mnemonic == "blr":
                        self.exc[j] = nx.operands[-1].imm
            elif ins.mnemonic == "tbnz" and i > 0 and insns[i - 1].mnemonic == "bl":
                nm = self.img.plt.get(insns[i - 1].operands[0].imm) or ""
                if "d2c_" in nm:
                    self.exc[i] = ins.operands[-1].imm

    def fallthrough_pred(self, bi):
        if bi <= 0:
            return None
        s, e = self.blocks[bi - 1]
        last = self.insns[e - 1]
        if last.mnemonic in ("b", "ret", "br"):
            return None
        return bi - 1

    def dataflow(self):
        n = len(self.blocks)
        ins = [None] * n
        outs = [None] * n
        ins[0] = State({"x0": Val("env"), "x1": Val("this")})
        for _ in range(8):
            changed = False
            for bi in range(n):
                self.cur_bi = bi
                if bi != 0:
                    merge = None
                    ft = self.fallthrough_pred(bi)
                    if ft is not None and outs[ft] is not None:
                        merge = outs[ft].copy()
                    for pb in self.preds[bi]:
                        if outs[pb] is None:
                            continue
                        if merge is None:
                            merge = outs[pb].copy()
                        else:
                            merge.merge(outs[pb])
                    if merge is None:
                        continue
                    if ins[bi] is None:
                        ins[bi] = merge
                        changed = True
                    elif (dict(ins[bi].r), dict(ins[bi].slots)) != (merge.r, merge.slots):
                        ins[bi] = merge
                        changed = True
                st = ins[bi].copy() if ins[bi] else State()
                self.cmp = None
                self.written = {}
                i, e = self.blocks[bi]
                callee = None
                while i < e:
                    if i in self.fold:
                        i = self.apply_fold(i, st)
                        continue
                    callee = self.step(i, st, callee, "dataflow", None)
                    i += 1
                if outs[bi] is None or (dict(outs[bi].r), dict(outs[bi].slots)) != (st.r, st.slots):
                    changed = True
                outs[bi] = st
            if not changed:
                break
        self.in_state = [s or State() for s in ins]

    def analyse(self):
        self.preds = [[] for _ in self.blocks]
        for bi in range(len(self.blocks)):
            for sb in self.succs(bi):
                self.preds[sb].append(bi)
        self.discover()
        self.dataflow()

    # ---------------------------------------------------------- 输出
    def emit(self, emit_cov=True):
        self.analyse()
        self.n_tmp = 0
        lines = []
        for bi, (s, e) in enumerate(self.blocks):
            self.cur_bi = bi
            st = self.in_state[bi].copy()
            self.cmp = None
            self.written = {}
            blk = []
            a0 = self.insns[s].address
            if a0 in self.labels:
                blk.append((a0, "L_%x:" % a0))
            i, callee = s, None
            while i < e:
                if i in self.fold:
                    i = self.apply_fold(i, st)
                    continue
                callee = self.step(i, st, callee, "emit", blk)
                i += 1
            if emit_cov:
                got = len([1 for a, _ in blk if not _.startswith("L_")])
                lines.append((a0, "// [cov] %x..%x insns=%d stmt=%d"
                              % (self.insns[s].address, self.insns[e - 1].address, e - s, got)))
            lines.extend(blk)
        lines.sort(key=lambda x: x[0])
        return lines

    def handler_types(self, addr):
        """读 handler 段里的 instanceof 判断链，按顺序给出 catch 类型。"""
        out = []
        i = self.addr_idx.get(addr)
        if i is None:
            return out
        for k in range(i, min(i + 60, len(self.insns))):
            ins = self.insns[k]
            if ins.mnemonic == "bl":
                nm = self.img.plt.get(ins.operands[0].imm) or ""
                if "d2c_is_instance_of" in nm:
                    st = State()
                    # 该调用前的 adrp/add 常量区
                    for j in range(max(k - 6, 0), k):
                        p = self.insns[j]
                        if p.mnemonic == "adrp":
                            st.put(nreg(p.reg_name(p.operands[0].reg)), Val("page", p.operands[1].imm))
                        elif p.mnemonic == "add" and len(p.operands) == 3 \
                                and p.operands[2].type == ARM64_OP_IMM:
                            s0 = nreg(p.reg_name(p.operands[1].reg))
                            v = st.get(s0)
                            if v.kind == "page":
                                va = v.data + p.operands[2].imm
                                st.put(nreg(p.reg_name(p.operands[0].reg)), Val("str", self.img.cstr(va)))
                    v = st.get("x2")
                    if v.kind == "str" and v.data:
                        out.append(jcls(v.data))
            if ins.mnemonic == "ret":
                break
        return out[:4]


def base_off(ins):
    o = ins.operands
    if o[1].type == ARM64_OP_MEM and o[1].mem.base:
        return nreg(ins.reg_name(o[1].mem.base))
    return ""


def fmt(v):
    if v.kind == "const":
        return str(v.data)
    if v.kind == "str":
        return '"%s"' % v.data
    if v.kind == "ref":
        return v.data[0] if isinstance(v.data, tuple) else v.data
    if v.kind == "slot":
        d = v.data or 0
        return "l%x" % (-d if d < 0 else d)
    if v.kind == "expr":
        return v.data
    if v.kind == "env":
        return "env"
    if v.kind == "this":
        return "this"
    if v.kind == "vtable":
        return "env->"
    if v.kind == "reg":
        return v.data
    return "?"


def is_dispatch(f, h):
    """handler 是否做 catch 分派（ExceptionOccurred / instanceof），否则只是向上传播。"""
    i = f.addr_idx.get(h)
    if i is None:
        return False
    for k in range(i, min(i + 24, len(f.insns))):
        ins = f.insns[k]
        if ins.mnemonic == "bl":
            nm = f.img.plt.get(ins.operands[0].imm) or ""
            if "d2c_is_instance_of" in nm:
                return True
        if ins.mnemonic == "ldr" and ins.op_str.rstrip().endswith("#0x78"):
            return True
    return False


def try_regions(f, lines):
    """按 handler 把受检调用聚成 try 区间。"""
    if not f.exc:
        return []
    by_h = {}
    for idx, h in f.exc.items():
        if not is_dispatch(f, h):
            continue
        by_h.setdefault(h, []).append(f.insns[idx].address)
    regions = []
    for h, sites in by_h.items():
        sites.sort()
        cur = [sites[0]]
        for a in sites[1:]:
            if a - cur[-1] <= 0x300:
                cur.append(a)
            else:
                regions.append((cur[0], cur[-1], h))
                cur = [a]
        regions.append((cur[0], cur[-1], h))
    regions.sort()
    keep = []
    for r in regions:
        if keep and r[0] <= keep[-1][1]:
            continue
        keep.append(r)
    return keep


def decompile(img, md, name, start, size):
    f = Func(img, md, name, start, size)
    lines = f.emit()
    regions = try_regions(f, lines)

    spans = []
    for rs, re_, h in regions:
        idxs = [k for k, (a, _) in enumerate(lines) if rs <= a <= re_]
        if not idxs:
            continue
        spans.append((idxs[0], idxs[-1], h, rs, re_))

    head = ["// %s  %d insns, %d blocks, %d 个异常处理块"
            % (name, len(f.insns), len(f.blocks), len(set(f.exc.values())))]
    for h in sorted(set(x[2] for x in spans)):
        tys = f.handler_types(h)
        head.append("//   异常 L_%x: catch %s" % (h, ", ".join(tys) if tys else "(finally / 重抛)"))

    opens, closes, inside = {}, {}, {}
    for k, (i0, i1, h, rs, re_) in enumerate(spans):
        tys = f.handler_types(h)
        tail = "    } catch (%s e) {   // %x" % (tys[0] if tys else "Throwable", rs)
        opens[i0] = "    try {   // 受检区间 %x..%x，handler L_%x" % (rs, re_ + 4, h)
        closes[i1] = tail + "\n        goto L_%x;\n    }" % h
        for i in range(i0, i1 + 1):
            inside[i] = k

    out = []
    for i, (a, t) in enumerate(lines):
        if i in opens:
            out.append(opens[i])
        out.append(("        " + t) if (i in inside and not t.startswith("L_")) else t)
        if i in closes:
            out.append(closes[i])
    return "\n".join(head + out) + "\n"


def main():
    so, target, outdir = sys.argv[1], sys.argv[2], sys.argv[3]
    os.makedirs(outdir, exist_ok=True)
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True
    for s in img.syms:
        if not (s["name"].startswith("Java_") and s["size"]):
            continue
        if target != "*" and target not in s["name"]:
            continue
        txt = decompile(img, md, s["name"], s["value"], s["size"])
        open(os.path.join(outdir, s["name"] + ".pseudo.java"), "w").write(txt)
        print("%s: %d lines" % (s["name"], txt.count("\n")))


if __name__ == "__main__":
    main()
