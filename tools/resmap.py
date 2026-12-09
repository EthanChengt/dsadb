#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把 0x7f...... 形式的资源常量反查成 R.<type>.<name>。

用法：python3 resmap.py <public.xml> [常量 十进制/十六进制 ...]
不带常量时从 stdin 读取。
"""
import re
import sys


def load(xml):
    txt = open(xml, encoding="utf-8").read()
    m = {}
    for t, n, i in re.findall(r'<public type="(\w+)" name="([^"]+)" id="(0x[0-9a-f]+)"', txt):
        m[int(i, 16)] = (t, n)
    return m


def main():
    m = load(sys.argv[1])
    vals = sys.argv[2:] or sys.stdin.read().split()
    for v in vals:
        try:
            i = int(v, 0)
        except ValueError:
            continue
        t, n = m.get(i, ("?", "?"))
        print("%-12s 0x%08x  R.%s.%s" % (v, i, t, n))


if __name__ == "__main__":
    main()
