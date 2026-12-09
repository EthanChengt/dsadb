#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
从 dex2c 生成的 libadbhelper.so 里，按函数还原出「Java 级」的调用清单。

dex2c 的代码有极强的规律：
  - 所有 Java 语义都退化成 JNIEnv 函数表间接调用：
        ldr x8, [env]; ldr x8, [x8, #off]; blr x8
    off/8 就是 JNI 函数序号（标准 jni.h 顺序），可以直接翻译成名字；
  - 类/方法/字段引用都通过字符串常量传入：
        d2c_resolve_class(env, &cls, "Landroid/widget/TextView;")
        d2c_resolve_method(env, &cls, &mid, isStatic, "cls", "name", "sig")
        d2c_resolve_field(...同参数顺序...)
    这些字符串刚才已经用 decrypt_so.py 解密出来了。

于是每个 native 方法都能还原成一串 Java 级操作（按地址顺序），
写 Java 的时候照着这个清单一条条搬即可。
"""
import json
import os
import struct
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM
from capstone.arm64 import ARM64_OP_REG, ARM64_OP_IMM, ARM64_OP_MEM

# ---------------------------------------------------------------- JNI 函数表
JNI_TABLE = """
GetVersion DefineClass FindClass FromReflectedMethod FromReflectedField
ToReflectedMethod GetSuperclass IsAssignableFrom ToReflectedField Throw
ThrowNew ExceptionOccurred ExceptionDescribe ExceptionClear FatalError
PushLocalFrame PopLocalFrame NewGlobalRef DeleteGlobalRef DeleteLocalRef
IsSameObject NewLocalRef EnsureLocalCapacity AllocObject NewObject NewObjectV
NewObjectA GetObjectClass IsInstanceOf GetMethodID""".split()

JNI_TABLE += """
CallObjectMethod CallObjectMethodV CallObjectMethodA
CallBooleanMethod CallBooleanMethodV CallBooleanMethodA
CallByteMethod CallByteMethodV CallByteMethodA
CallCharMethod CallCharMethodV CallCharMethodA
CallShortMethod CallShortMethodV CallShortMethodA
CallIntMethod CallIntMethodV CallIntMethodA
CallLongMethod CallLongMethodV CallLongMethodA
CallFloatMethod CallFloatMethodV CallFloatMethodA
CallDoubleMethod CallDoubleMethodV CallDoubleMethodA
CallVoidMethod CallVoidMethodV CallVoidMethodA
CallNonvirtualObjectMethod CallNonvirtualObjectMethodV CallNonvirtualObjectMethodA
CallNonvirtualBooleanMethod CallNonvirtualBooleanMethodV CallNonvirtualBooleanMethodA
CallNonvirtualByteMethod CallNonvirtualByteMethodV CallNonvirtualByteMethodA
CallNonvirtualCharMethod CallNonvirtualCharMethodV CallNonvirtualCharMethodA
CallNonvirtualShortMethod CallNonvirtualShortMethodV CallNonvirtualShortMethodA
CallNonvirtualIntMethod CallNonvirtualIntMethodV CallNonvirtualIntMethodA
CallNonvirtualLongMethod CallNonvirtualLongMethodV CallNonvirtualLongMethodA
CallNonvirtualFloatMethod CallNonvirtualFloatMethodV CallNonvirtualFloatMethodA
CallNonvirtualDoubleMethod CallNonvirtualDoubleMethodV CallNonvirtualDoubleMethodA
CallNonvirtualVoidMethod CallNonvirtualVoidMethodV CallNonvirtualVoidMethodA
GetFieldID GetObjectField GetBooleanField GetByteField GetCharField
GetShortField GetIntField GetLongField GetFloatField GetDoubleField
SetObjectField SetBooleanField SetByteField SetCharField SetShortField
SetIntField SetLongField SetFloatField SetDoubleField
GetStaticMethodID""".split()

JNI_TABLE += """
CallStaticObjectMethod CallStaticObjectMethodV CallStaticObjectMethodA
CallStaticBooleanMethod CallStaticBooleanMethodV CallStaticBooleanMethodA
CallStaticByteMethod CallStaticByteMethodV CallStaticByteMethodA
CallStaticCharMethod CallStaticCharMethodV CallStaticCharMethodA
CallStaticShortMethod CallStaticShortMethodV CallStaticShortMethodA
CallStaticIntMethod CallStaticIntMethodV CallStaticIntMethodA
CallStaticLongMethod CallStaticLongMethodV CallStaticLongMethodA
CallStaticFloatMethod CallStaticFloatMethodV CallStaticFloatMethodA
CallStaticDoubleMethod CallStaticDoubleMethodV CallStaticDoubleMethodA
CallStaticVoidMethod CallStaticVoidMethodV CallStaticVoidMethodA
GetStaticFieldID GetStaticObjectField GetStaticBooleanField GetStaticByteField
GetStaticCharField GetStaticShortField GetStaticIntField GetStaticLongField
GetStaticFloatField GetStaticDoubleField
SetStaticObjectField SetStaticBooleanField SetStaticByteField SetStaticCharField
SetStaticShortField SetStaticIntField SetStaticLongField SetStaticFloatField
SetStaticDoubleField NewString GetStringLength GetStringChars ReleaseStringChars
NewStringUTF GetStringUTFLength GetStringUTFChars ReleaseStringUTFChars
GetArrayLength NewObjectArray GetObjectArrayElement SetObjectArrayElement
NewBooleanArray NewByteArray NewCharArray NewShortArray NewIntArray NewLongArray
NewFloatArray NewDoubleArray GetBooleanArrayElements GetByteArrayElements
GetCharArrayElements GetShortArrayElements GetIntArrayElements GetLongArrayElements
GetFloatArrayElements GetDoubleArrayElements ReleaseBooleanArrayElements
ReleaseByteArrayElements ReleaseCharArrayElements ReleaseShortArrayElements
ReleaseIntArrayElements ReleaseLongArrayElements ReleaseFloatArrayElements
ReleaseDoubleArrayElements GetBooleanArrayRegion GetByteArrayRegion
GetCharArrayRegion GetShortArrayRegion GetIntArrayRegion GetLongArrayRegion
GetFloatArrayRegion GetDoubleArrayRegion SetBooleanArrayRegion SetByteArrayRegion
SetCharArrayRegion SetShortArrayRegion SetIntArrayRegion SetLongArrayRegion
SetFloatArrayRegion SetDoubleArrayRegion RegisterNatives UnregisterNatives
MonitorEnter MonitorExit GetJavaVM GetStringRegion GetStringUTFRegion
GetPrimitiveArrayCritical ReleasePrimitiveArrayCritical GetStringCritical
ReleaseStringCritical NewWeakGlobalRef DeleteWeakGlobalRef ExceptionCheck
NewDirectByteBuffer GetDirectBufferAddress GetDirectBufferCapacity
GetObjectRefType ModuleFromReflectedMethod ModuleFromReflectedField
""".split()


def jni_name(index):
    # 表里 0..3 是保留槽
    if 0 <= index - 4 < len(JNI_TABLE):
        return JNI_TABLE[index - 4]
    return "jni_table_%d" % index


# ---------------------------------------------------------------- ELF
def parse_elf(path):
    d = open(path, "rb").read()
    e_phoff, = struct.unpack_from("<Q", d, 0x20)
    e_phentsize, e_phnum = struct.unpack_from("<HH", d, 0x36)
    loads = []
    for i in range(e_phnum):
        off = e_phoff + i * e_phentsize
        p_type, _f, p_off, p_va, _pa, p_fsz, p_msz, _a = struct.unpack_from("<IIQQQQQQ", d, off)
        if p_type == 1:
            loads.append((p_off, p_va, p_fsz, p_msz))
    e_shoff, = struct.unpack_from("<Q", d, 0x28)
    e_shentsize, e_shnum, e_shstrndx = struct.unpack_from("<HHH", d, 0x3A)
    shstr = e_shoff + e_shstrndx * e_shentsize
    shstr_off, = struct.unpack_from("<Q", d, shstr + 0x18)
    secs = {}
    for i in range(e_shnum):
        off = e_shoff + i * e_shentsize
        n_off, _t = struct.unpack_from("<II", d, off)
        _fl, sh_addr, sh_off, sh_size = struct.unpack_from("<QQQQ", d, off + 0x08)
        end = d.index(b"\0", shstr_off + n_off)
        secs[d[shstr_off + n_off:end].decode()] = (sh_off, sh_addr, sh_size)
    return d, loads, secs


def dynsyms(d, secs):
    sym_off, _va, sym_size = secs[".dynsym"]
    str_off, _sa, _ss = secs[".dynstr"]
    out = []
    for i in range(sym_size // 24):
        o = sym_off + i * 24
        st_name, st_info, _x, _sh, st_val, st_size = struct.unpack_from("<IBBHQQ", d, o)
        if not st_name:
            continue
        end = d.index(b"\0", str_off + st_name)
        out.append(dict(name=d[str_off + st_name:end].decode("utf-8", "replace"),
                        value=st_val, size=st_size, is_func=(st_info & 0xF) == 2))
    return out


def rela_plt(d, secs):
    """plt stub 地址 -> 符号名"""
    off, _va, size = secs[".rela.plt"]
    sym_off = secs[".dynsym"][0]
    str_off = secs[".dynstr"][0]
    plt_va = secs[".plt"][1]
    out = {}
    for i in range(size // 24):
        _o, r_info, _add = struct.unpack_from("<QQq", d, off + i * 24)
        sym = r_info >> 32
        st_name, = struct.unpack_from("<I", d, sym_off + sym * 24)
        end = d.index(b"\0", str_off + st_name)
        out[plt_va + 0x20 + i * 0x10] = d[str_off + st_name:end].decode()
    return out


# ---------------------------------------------------------------- 反汇编工具
def vaddr_to_off(loads, va):
    for p_off, p_va, p_fsz, _m in loads:
        if p_va <= va < p_va + p_fsz:
            return p_off + (va - p_va)
    return None


class Image:
    def __init__(self, path):
        self.d, self.loads, self.secs = parse_elf(path)
        self.syms = dynsyms(self.d, self.secs)
        self.plt = rela_plt(self.d, self.secs)
        self.lo = min(l[1] for l in self.loads)
        self.hi = max(l[1] + l[3] for l in self.loads)

    def read(self, va, n):
        o = vaddr_to_off(self.loads, va)
        if o is None:
            return b""
        return self.d[o:o + n]

    def cstr(self, va):
        o = vaddr_to_off(self.loads, va)
        if o is None:
            return None
        end = self.d.find(b"\0", o)
        if end < 0 or end - o > 512:
            return None
        raw = self.d[o:end]
        try:
            return raw.decode("utf-8")
        except UnicodeDecodeError:
            return None


def decode_function(img, start, size, md):
    data = img.read(start, size)
    return list(md.disasm(data, start))


# ---------------------------------------------------------------- 主流程
def analyze(img, md, start, size):
    """返回 [(addr, kind, payload)]"""
    insns = decode_function(img, start, size, md)
    reg = {}          # reg -> 立即数（adrp 页 或 绝对地址）
    events = []
    for idx, ins in enumerate(insns):
        m, ops = ins.mnemonic, ins.operands
        if m == "adrp" and len(ops) == 2 and ops[0].type == ARM64_OP_REG:
            reg[ins.reg_name(ops[0].reg)] = ("page", ops[1].imm)
            continue
        if m == "add" and len(ops) == 3 and ops[0].type == ARM64_OP_REG \
                and ops[1].type == ARM64_OP_REG and ops[2].type == ARM64_OP_IMM:
            dst, src, imm = ins.reg_name(ops[0].reg), ins.reg_name(ops[1].reg), ops[2].imm
            if src in reg and reg[src][0] == "page":
                reg[dst] = ("abs", reg[src][1] + imm)
                continue
            reg[dst] = ("abs", imm)
            continue
        if m in ("mov",) and len(ops) == 2 and ops[0].type == ARM64_OP_REG \
                and ops[1].type == ARM64_OP_REG:
            dst, src = ins.reg_name(ops[0].reg), ins.reg_name(ops[1].reg)
            if src in reg:
                reg[dst] = reg[src]
            continue
        if m == "ldr" and len(ops) == 2 and ops[1].type == ARM64_OP_MEM:
            # ldr x8, [x8, #off] -> JNI 表调用（后面紧跟 blr x8）
            if ops[1].mem.base and ins.reg_name(ops[1].mem.base) in ("x8", "x9", "x10") \
                    and idx + 1 < len(insns) and insns[idx + 1].mnemonic == "blr":
                off = ops[1].mem.disp
                if off and off % 8 == 0 and 0 < off // 8 < 240:
                    extra = []
                    for r in ("x1", "x2", "x3"):
                        if r in reg and reg[r][0] == "abs":
                            txt = img.cstr(reg[r][1])
                            if txt and len(txt) >= 1 and all(32 <= ord(c) < 0x3000 for c in txt):
                                extra.append(txt)
                    events.append((ins.address, "jni",
                                   (jni_name(off // 8), extra)))
            continue
        if m == "bl":
            tgt = ops[0].imm
            name = img.plt.get(tgt)
            if not name:
                continue
            args = {}
            for r in ("x1", "x2", "x3", "x4", "x5", "x6"):
                if r in reg and reg[r][0] == "abs":
                    args[r] = reg[r][1]
            if "d2c_resolve_field" in name:
                cls = img.cstr(args.get("x4", 0)) if "x4" in args else None
                fld = img.cstr(args.get("x5", 0)) if "x5" in args else None
                sig = img.cstr(args.get("x6", 0)) if "x6" in args else None
                events.append((ins.address, "field", (cls, fld, sig)))
            elif "d2c_resolve_method" in name:
                cls = img.cstr(args.get("x4", 0)) if "x4" in args else None
                mth = img.cstr(args.get("x5", 0)) if "x5" in args else None
                sig = img.cstr(args.get("x6", 0)) if "x6" in args else None
                events.append((ins.address, "method", (cls, mth, sig)))
            elif "d2c_resolve_class" in name:
                cls = img.cstr(args.get("x2", 0)) if "x2" in args else None
                events.append((ins.address, "class", cls))
            elif "d2c_check_cast" in name:
                cls = img.cstr(args.get("x3", 0)) if "x3" in args else None
                events.append((ins.address, "cast", cls))
            elif "d2c_is_instance_of" in name:
                cls = img.cstr(args.get("x2", 0)) if "x2" in args else None
                events.append((ins.address, "instanceof", cls))
            elif "d2c_filled_new_array" in name:
                cls = img.cstr(args.get("x2", 0)) if "x2" in args else None
                events.append((ins.address, "newarray", cls))
            continue
        # 字符串常量：很多调用把 adrp/add 出来的地址直接当参数
        if m == "str" or m == "mov":
            pass
    return events


def main():
    so, outdir = sys.argv[1], sys.argv[2]
    os.makedirs(outdir, exist_ok=True)
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True

    funcs = [s for s in img.syms if s["is_func"] and s["name"].startswith("Java_") and s["size"]]
    funcs.sort(key=lambda s: s["value"])

    summary = []
    detail = {}
    for f in funcs:
        ev = analyze(img, md, f["value"], f["size"])
        detail[f["name"]] = [dict(addr=hex(a), kind=k, data=v) for a, k, v in ev]
        cls = sorted({d["data"][0] for d in detail[f["name"]] if d["kind"] in ("field", "method") and d["data"][0]})
        mths = [d["data"] for d in detail[f["name"]] if d["kind"] == "method"]
        flds = [d["data"] for d in detail[f["name"]] if d["kind"] == "field"]
        jni = [d["data"] for d in detail[f["name"]] if d["kind"] == "jni"]
        summary.append(dict(name=f["name"], size=f["size"],
                            classes=cls, methods=len(mths), fields=len(flds), jni=len(jni)))

    json.dump(detail, open(os.path.join(outdir, "calls.json"), "w"),
              ensure_ascii=False, indent=1)

    lines = ["# dex2c 还原清单（每行 = 该 native 方法用到的 Java 元素）\n"]
    for s in summary:
        lines.append("## `%s`  (%d 字节)\n" % (s["name"], s["size"]))
        if s["classes"]:
            lines.append("涉及类：" + "、".join("`%s`" % c for c in s["classes"][:12]))
        lines.append("\nJava 级调用：方法引用 %d 处、字段引用 %d 处、JNI 直调 %d 处\n"
                     % (s["methods"], s["fields"], s["jni"]))
        for d in detail[s["name"]]:
            if d["kind"] == "jni":
                nm, extra = d["data"]
                if extra:
                    lines.append("- JNI `%s` 参数常量 %s" % (nm, " ".join("`%s`" % e for e in extra)))
                continue
            if d["kind"] == "method":
                lines.append("- 调方法 `%s->%s%s`" % (d["data"][0], d["data"][1], d["data"][2]))
            elif d["kind"] == "field":
                lines.append("- 用字段 `%s->%s : %s`" % (d["data"][0], d["data"][1], d["data"][2]))
            elif d["kind"] == "class":
                lines.append("- 引用类 `%s`" % d["data"])
            elif d["kind"] == "cast":
                lines.append("- 强转 `%s`" % d["data"])
            elif d["kind"] == "instanceof":
                lines.append("- instanceof `%s`" % d["data"])
        lines.append("")
    open(os.path.join(outdir, "recovered-calls.md"), "w").write("\n".join(lines))

    tot_m = sum(s["methods"] for s in summary)
    tot_f = sum(s["fields"] for s in summary)
    print("[*] 处理 %d 个函数，方法引用 %d、字段引用 %d" % (len(summary), tot_m, tot_f))


if __name__ == "__main__":
    main()
