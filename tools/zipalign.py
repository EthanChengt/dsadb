#!/usr/bin/env python3
"""把 APK 里的 stored 条目按 4 字节对齐，替代 build-tools 的 zipalign。

apksigner 不负责对齐，而沙箱里没有 zipalign。对齐不影响安装，但影响
resources.arsc / .so 的 mmap 性能，且 targetSdk 30+ 要求 resources.arsc 未压缩且对齐。

  python3 tools/zipalign.py in.apk out.apk [--align 4]
"""

from __future__ import annotations

import argparse
import shutil
import struct
import sys
import zipfile
from pathlib import Path


def padded_extra(extra: bytes, need: int) -> bytes:
    """用 0xFFFF（未知但忽略）扩展字段补足 need 字节，最少补 4 字节。"""
    if need <= 0:
        return extra
    pad = need if need >= 4 else need + 4
    return extra + struct.pack("<HH", 0xFFFF, pad - 4) + b"\x00" * (pad - 4)


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("src", type=Path)
    ap.add_argument("dst", type=Path)
    ap.add_argument("--align", type=int, default=4)
    args = ap.parse_args()

    src, dst = args.src, args.dst
    tmp = dst.with_suffix(".align.tmp") if src.resolve() == dst.resolve() else dst

    with zipfile.ZipFile(src) as zin, zipfile.ZipFile(tmp, "w") as zout:
        for zi in zin.infolist():
            data = zin.read(zi.filename)
            extra = zi.extra
            if zi.compress_type == zipfile.ZIP_STORED:
                # 当前位置 + 本地头长度 = 数据起始偏移，按它补 extra
                base = zout.fp.tell() + 30 + len(zi.filename.encode("utf-8")) + len(extra)
                extra = padded_extra(extra, (-base) % args.align)
            nzi = zipfile.ZipInfo(zi.filename, date_time=zi.date_time)
            nzi.compress_type = zi.compress_type
            nzi.external_attr = zi.external_attr
            nzi.internal_attr = zi.internal_attr
            nzi.create_system = zi.create_system
            nzi.extra = extra
            zout.writestr(nzi, data)

    if tmp != dst:
        shutil.move(tmp, dst)

    bad = 0
    with zipfile.ZipFile(dst) as z:
        for zi in z.infolist():
            if zi.compress_type == zipfile.ZIP_STORED:
                off = zi.header_offset + 30 + len(zi.filename.encode("utf-8")) + len(zi.extra)
                bad += off % args.align != 0
    print(f"[+] 对齐 {args.align} 字节：{dst}（未对齐 {bad} 个）")
    return 0 if bad == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
