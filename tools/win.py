#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""按地址窗口打印 listing 片段。

用法：python3 win.py <listing.txt> <start-hex> <end-hex>
"""
import sys

path, start, end = sys.argv[1], int(sys.argv[2], 16), int(sys.argv[3], 16)
for line in open(path, encoding="utf-8"):
    s = line.strip()
    if not s or s.startswith("#"):
        continue
    try:
        a = int(s.split()[0], 16)
    except ValueError:
        continue
    if start <= a < end:
        sys.stdout.write(line)
