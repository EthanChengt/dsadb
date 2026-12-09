#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""按地址窗口打印 listing，并把 adrp/add 拼出的字符串标出来。

用法：python3 wins.py <so> <listing.txt> <start-hex> <end-hex>
"""
import re
import sys

sys.path.insert(0, __file__.rsplit("/", 1)[0])
from extract_refs import Image

so, path, start, end = sys.argv[1], sys.argv[2], int(sys.argv[3], 16), int(sys.argv[4], 16)
img = Image(so)

adrp = {}
lines = []
for line in open(path, encoding="utf-8"):
    s = line.strip()
    if not s or s.startswith("#"):
        continue
    parts = s.split(None, 2)
    try:
        a = int(parts[0], 16)
    except ValueError:
        continue
    if not (start <= a < end):
        continue
    mnem, ops = parts[1], (parts[2] if len(parts) > 2 else "")
    note = ""
    m = re.match(r"([xw]\d+), #(-?0x[0-9a-f]+)", ops)
    if mnem == "adrp" and m:
        adrp[m.group(1)] = int(m.group(2), 16)
    else:
        m2 = re.match(r"([xw]\d+), ([xw]\d+), #(-?0x[0-9a-f]+)", ops)
        if mnem == "add" and m2 and m2.group(2) in adrp:
            va = adrp[m2.group(2)] + int(m2.group(3), 16)
            try:
                txt = img.cstr(va)
            except Exception:
                txt = None
            if txt and len(txt) > 1 and all(31 < ord(c) < 0x10000 for c in txt):
                note = '   ; @%x "%s"' % (va, txt)
    lines.append("  %-8x  %-8s %-44s%s" % (a, mnem, ops, note))
sys.stdout.write("\n".join(lines) + "\n")
