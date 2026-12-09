#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""对照 Java 源码与伪代码里的资源常量（0x7f......）。

用法：python3 cmpconst.py <java> <pseudo目录> [<pseudo目录> ...]
按「方法」分组，各列出常量出现顺序，并翻成 public.xml 的资源名。
"""
import os
import re
import sys

PUB = 'project/res/values/public.xml'
TBL = {}
for line in open(PUB, encoding='utf-8'):
    m = re.search(r'type="(\w+)" name="([\w.]+)" id="(0x[0-9a-f]+)"', line)
    if m:
        TBL[int(m.group(3), 16)] = '%s/%s' % (m.group(1), m.group(2))


def rname(v):
    return TBL.get(v, '???')


def java_methods(path):
    src = open(path, encoding='utf-8').read().split('\n')
    out = []
    cur = None
    buf = []
    for line in src:
        if re.match(r'^\s{0,8}(?:public|protected|private|static|final|abstract|\s)*[\w$.<>, \[\]]+\s+\w+\s*\([^;]*\)\s*\{', line) and 'new ' not in line:
            if cur:
                out.append((cur, buf))
            cur = line.strip()
            buf = []
        elif cur:
            buf.append(line)
    if cur:
        out.append((cur, buf))
    return out


def consts(lines):
    res = []
    for line in lines:
        for m in re.finditer(r'0x(7f[0-9a-f]{6})', line):
            v = int(m.group(1), 16)
            res.append(v)
    return res


def main():
    jpath = sys.argv[1]
    pmap = {}
    for d in sys.argv[2:]:
        for f in os.listdir(d):
            if not f.endswith('.pseudo.java'):
                continue
            name = f[:-len('.pseudo.java')]
            vals = []
            for line in open(os.path.join(d, f), encoding='utf-8'):
                for m in re.finditer(r'\b(21\d{8})\b', line):
                    v = int(m.group(1))
                    if v >= 0x7f000000:
                        vals.append(v)
            pmap[name] = vals
    for sig, body in java_methods(jpath):
        vals = consts(body)
        if not vals:
            continue
        print('###', sig[:120])
        for v in vals:
            print('   java  0x%08x  %-22s' % (v, rname(v)))
        base = re.search(r'(\w+)\s*\(', sig)
        key = None
        if base:
            key = base.group(1)
        cand = [k for k in pmap if key and ('_%s__' % key in k or k.endswith('_%s' % key) or ('_%s_' % key) in k)]
        for k in cand:
            pv = pmap[k]
            if not pv:
                continue
            print('   --', k)
            for v in pv:
                print('      asm  0x%08x  %-22s' % (v, rname(v)))


if __name__ == '__main__':
    main()
