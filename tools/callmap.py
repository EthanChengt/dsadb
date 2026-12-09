#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""按地址列出函数内每个 JNI 调用点，并配对紧邻的解析目标（方法/字段）。

dex2c 的模板是「先 resolve 到栈槽，再 guard，再调用」，所以按地址取
「最近一次 resolve」即可把调用点还原成 Class.method(sig) 或 field。

用法：python3 callmap.py <decrypted.so> <函数名关键字>
"""
import sys

from capstone import Cs, CS_ARCH_ARM64, CS_MODE_ARM

from decompile2 import Func, nreg
from extract_refs import Image, jni_name


def main():
    so, target = sys.argv[1], sys.argv[2]
    img = Image(so)
    md = Cs(CS_ARCH_ARM64, CS_MODE_ARM)
    md.detail = True
    sym = [x for x in img.syms if target in x["name"] and x["size"]][0]
    f = Func(img, md, sym["name"], sym["value"], sym["size"])
    f.discover()
    sig_rows, fld_rows, cls_rows = [], [], []
    for slot, lst in f.sigs.items():
        for a, (c, n, sig) in lst:
            sig_rows.append((a, "%s.%s%s" % (c, n, sig)))
    for slot, lst in f.defs.items():
        for a, v in lst:
            if isinstance(v.data, str):
                cls_rows.append((a, "class " + v.data))
    sig_rows.sort()
    cls_rows.sort()

    def near(rows, a):
        best = None
        for aa, txt in rows:
            if aa <= a:
                best = (aa, txt)
            else:
                break
        return best

    for a in sorted(f.vt):
        jn = jni_name(f.vt[a])
        if jn in ("ExceptionCheck", "NewLocalRef", "DeleteLocalRef", "ExceptionClear",
                  "ExceptionOccurred", "Throw"):
            continue
        s = near(sig_rows, a)
        c = near(cls_rows, a)
        print("%-8x %-26s %s%s" % (a, jn,
                                   ("<%s> " % s[1]) if s else "",
                                   ("<%s>" % c[1]) if c else ""))


if __name__ == "__main__":
    main()
