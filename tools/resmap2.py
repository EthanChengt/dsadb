#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""把伪代码里的整数常量按 public.xml 翻成资源名，用于核对 id / layout / string。
用法：python3 resmap2.py <pseudo.java> [<pseudo.java> ...]
输出：出现顺序的 `0x........  type/name`，未命中的标 ???（说明常量算错或不是资源）。
"""
import re
import sys

PUB = 'project/res/values/public.xml'
TBL = {}
for line in open(PUB, encoding='utf-8'):
    m = re.search(r'type="(\w+)" name="([\w.]+)" id="(0x[0-9a-f]+)"', line)
    if m:
        TBL[int(m.group(3), 16)] = (m.group(1), m.group(2))


def main():
    seen = {}
    for path in sys.argv[1:]:
        print('==', path)
        for line in open(path, encoding='utf-8'):
            for m in re.finditer(r'\b(\d{9,10})\b', line):
                v = int(m.group(1))
                if v < 0x7f000000:
                    continue
                key = (v, line.strip()[:90])
                if key in seen:
                    continue
                seen[key] = 1
                t = TBL.get(v)
                print('  %s  %-18s %s' % (hex(v), ('%s/%s' % t) if t else '???', line.strip()[:110]))


if __name__ == '__main__':
    main()
