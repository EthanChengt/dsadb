#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
离线执行 libadbhelper.so 里 OLLVM(Datadiv) 的 .datadiv_decode 函数，
把 .data 段被加密的常量字符串原地还原。

关键点：必须按 PT_LOAD 段（p_offset / p_vaddr / p_filesz / p_memsz）加载镜像，
否则 .data 之类的段会因为 file offset != vaddr 而错位，解出来的全是垃圾。

输出：
  decrypted.bin      解密后的整个地址空间（index == vaddr）
  strings.txt        vaddr \\t string
  datadiv_stats.txt  每个解密函数的指令数 / 结果
"""
import os
import struct
import sys

from unicorn import Uc, UC_ARCH_ARM64, UC_MODE_ARM, UC_HOOK_CODE
from unicorn.arm64_const import UC_ARM64_REG_SP, UC_ARM64_REG_LR, UC_ARM64_REG_X0

STACK = 0x30000000
STACK_SIZE = 0x40000
RET_MAGIC = 0x2F000000
MAX_INSNS = 8_000_000


def parse_elf(data):
    e_phoff, = struct.unpack_from("<Q", data, 0x20)
    e_phentsize, e_phnum = struct.unpack_from("<HH", data, 0x36)
    loads = []
    for i in range(e_phnum):
        off = e_phoff + i * e_phentsize
        p_type, p_flags, p_offset, p_vaddr, p_paddr, p_filesz, p_memsz, _al = \
            struct.unpack_from("<IIQQQQQQ", data, off)
        if p_type == 1:  # PT_LOAD
            loads.append(dict(off=p_offset, vaddr=p_vaddr,
                              filesz=p_filesz, memsz=p_memsz, flags=p_flags))
    e_shoff, = struct.unpack_from("<Q", data, 0x28)
    e_shentsize, e_shnum, e_shstrndx = struct.unpack_from("<HHH", data, 0x3A)
    shstr = e_shoff + e_shstrndx * e_shentsize
    shstr_off, = struct.unpack_from("<Q", data, shstr + 0x18)
    sections = []
    for i in range(e_shnum):
        off = e_shoff + i * e_shentsize
        name_off, sh_type = struct.unpack_from("<II", data, off)
        sh_flags, sh_addr, sh_offset, sh_size = struct.unpack_from("<QQQQ", data, off + 0x08)
        end = data.index(b"\0", shstr_off + name_off)
        name = data[shstr_off + name_off:end].decode()
        sections.append(dict(name=name, addr=sh_addr, offset=sh_offset, size=sh_size))
    return loads, sections


def dynsyms(data, sections):
    sym = next(s for s in sections if s["name"] == ".dynsym")
    strtab = next(s for s in sections if s["name"] == ".dynstr")
    out = []
    for i in range(sym["size"] // 24):
        off = sym["offset"] + i * 24
        st_name, st_info, _o, _sh, st_value, st_size = struct.unpack_from("<IBBHQQ", data, off)
        if st_name == 0:
            continue
        end = data.index(b"\0", strtab["offset"] + st_name)
        name = data[strtab["offset"] + st_name:end].decode("utf-8", "replace")
        out.append(dict(name=name, value=st_value, size=st_size,
                        is_func=(st_info & 0xF) == 2))
    return out


def main():
    so_path, outdir = sys.argv[1], sys.argv[2]
    os.makedirs(outdir, exist_ok=True)
    data = open(so_path, "rb").read()
    loads, sections = parse_elf(data)
    syms = dynsyms(data, sections)
    decoders = sorted([s for s in syms if s["name"].startswith(".datadiv_decode")],
                      key=lambda s: s["value"])

    uc = Uc(UC_ARCH_ARM64, UC_MODE_ARM)
    lo = min(l["vaddr"] for l in loads) & ~0xFFF
    hi = max(l["vaddr"] + l["memsz"] for l in loads)
    hi = (hi + 0xFFF) & ~0xFFF
    flat = bytearray(hi - lo)
    for l in loads:
        base = l["vaddr"] - lo
        flat[base:base + l["filesz"]] = data[l["off"]:l["off"] + l["filesz"]]
    uc.mem_map(lo, hi - lo, 7)
    uc.mem_write(lo, bytes(flat))
    uc.mem_map(STACK, STACK_SIZE)
    uc.mem_map(RET_MAGIC, 0x1000)

    stats = []
    for dec in decoders:
        cnt = [0]
        budget = [MAX_INSNS]

        def hook(u, addr, size, user):
            cnt[0] += 1
            budget[0] -= 1
            if budget[0] <= 0:
                u.emu_stop()

        uc.hook_add(UC_HOOK_CODE, hook)
        uc.reg_write(UC_ARM64_REG_SP, STACK + STACK_SIZE - 0x100)
        uc.reg_write(UC_ARM64_REG_LR, RET_MAGIC)
        uc.reg_write(UC_ARM64_REG_X0, 0)
        res = "ok"
        try:
            uc.emu_start(dec["value"], RET_MAGIC, count=MAX_INSNS)
        except Exception as exc:
            res = type(exc).__name__
        stats.append((dec["name"], dec["size"], cnt[0], res))

    img = bytearray(hi - lo)
    for a in range(lo, hi, 0x1000):
        try:
            chunk = uc.mem_read(a, 0x1000)
        except Exception:
            continue
        img[a - lo:a - lo + 0x1000] = bytes(chunk)
    open(os.path.join(outdir, "decrypted.bin"), "wb").write(bytes(img))

    with open(os.path.join(outdir, "datadiv_stats.txt"), "w") as fh:
        fh.write("# name\tsize\tinsns\tresult\n")
        for r in stats:
            fh.write("%s\t%d\t%d\t%s\n" % r)
    print("[*] %d/%d 个解密函数正常返回" % (sum(1 for r in stats if r[3] == "ok"), len(stats)))

    # 字符串导出（ASCII）
    printable = set(range(0x20, 0x7F))
    out = []
    cur, start = bytearray(), None
    for i, b in enumerate(img):
        if b in printable:
            if start is None:
                start = i
            cur.append(b)
        else:
            if start is not None and len(cur) >= 4:
                out.append((start + lo, cur.decode("ascii")))
            cur, start = bytearray(), None
    with open(os.path.join(outdir, "strings.txt"), "w") as fh:
        for a, s in out:
            fh.write("%08x\t%s\n" % (a, s))
    print("[*] 导出 ASCII 字符串 %d 条" % len(out))

    # 中文（UTF-8）字符串
    zh = []
    i = 0
    while i < len(img):
        if img[i] >= 0xE0 and i + 3 <= len(img):
            try:
                s = img[i:i + 96].split(b"\x00")[0].decode("utf-8")
                if sum(1 for ch in s if "\u4e00" <= ch <= "\u9fff") >= 2:
                    zh.append((i + lo, s))
                    i += len(s.encode())
                    continue
            except Exception:
                pass
        i += 1
    with open(os.path.join(outdir, "strings_zh.txt"), "w") as fh:
        for a, s in zh:
            fh.write("%08x\t%s\n" % (a, s.replace("\n", " ")))
    print("[*] 导出中文串 %d 条" % len(zh))


if __name__ == "__main__":
    main()
