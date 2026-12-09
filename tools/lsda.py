#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
从 .eh_frame + .gcc_except_table 还原每个函数的 try/catch/finally 区间。

AArch64 Android 用 DWARF 异常（不是 ARM EHABI），所以：
  .eh_frame     每个函数一条 FDE，augmentation 'zPLR' 里带 LSDA 指针
  .gcc_except_table  LSDA 本体：lpstart / ttype / call-site 表 / action 表

输出：func_start -> [ (try_start, try_end, landing_pad, [catch 类型名...]) ]
空列表表示 catch 全部（即 finally / clean-up）。

用法：
    from lsda import ExceptionTables
    et = ExceptionTables(img)
    et.ranges(func_start)
"""
import struct

# DWARF 指针编码
DW_EH_PE_omit = 0xFF
DW_EH_PE_absptr = 0x00
DW_EH_PE_uleb = 0x01
DW_EH_PE_udata2 = 0x02
DW_EH_PE_udata4 = 0x03
DW_EH_PE_udata8 = 0x04
DW_EH_PE_sleb = 0x09
DW_EH_PE_sdata2 = 0x0A
DW_EH_PE_sdata4 = 0x0B
DW_EH_PE_sdata8 = 0x0C
DW_EH_PE_pcrel = 0x10
DW_EH_PE_datarel = 0x30
DW_EH_PE_indirect = 0x80


def _uleb(d, p):
    v = s = 0
    while True:
        b = d[p]
        p += 1
        v |= (b & 0x7F) << s
        if not b & 0x80:
            return v, p
        s += 7


def _sleb(d, p):
    v = s = 0
    while True:
        b = d[p]
        p += 1
        v |= (b & 0x7F) << s
        s += 7
        if not b & 0x80:
            if b & 0x40:
                v -= 1 << s
            return v, p


class _Reader:
    """在一段只读镜像上按 DWARF 编码取值；地址到偏移的换算交给 Image。"""

    def __init__(self, img):
        self.img = img

    def at(self, va, n=8):
        return self.img.read(va, n)

    def u8(self, va):
        return self.img.read(va, 1)[0]

    def u16(self, va):
        return struct.unpack("<H", self.img.read(va, 2))[0]

    def u32(self, va):
        return struct.unpack("<I", self.img.read(va, 4))[0]

    def s32(self, va):
        return struct.unpack("<i", self.img.read(va, 4))[0]

    def u64(self, va):
        return struct.unpack("<Q", self.img.read(va, 8))[0]

    def cstr(self, va):
        return self.img.cstr(va)


def read_encoded(r, va, enc, field_va):
    """按 enc 从 va 读取一个值；pcrel/datarel 的基准地址由 field_va 决定。"""
    if enc == DW_EH_PE_omit:
        return None, va
    fmt = enc & 0x0F
    if fmt == DW_EH_PE_absptr:
        v, n = r.u64(va), 8
    elif fmt == DW_EH_PE_uleb:
        return _uleb_at(r, va)
    elif fmt == DW_EH_PE_sleb:
        return _sleb_at(r, va)
    elif fmt == DW_EH_PE_udata2:
        v, n = r.u16(va), 2
    elif fmt == DW_EH_PE_udata4:
        v, n = r.u32(va), 4
    elif fmt == DW_EH_PE_udata8:
        v, n = r.u64(va), 8
    elif fmt == DW_EH_PE_sdata2:
        v, n = struct.unpack("<h", r.at(va, 2))[0], 2
    elif fmt == DW_EH_PE_sdata4:
        v, n = r.s32(va), 4
    elif fmt == DW_EH_PE_sdata8:
        v, n = struct.unpack("<q", r.at(va, 8))[0], 8
    else:
        raise ValueError("bad enc %02x" % enc)
    app = enc & 0x70
    if app == DW_EH_PE_pcrel:
        v += field_va
    elif app == DW_EH_PE_datarel:
        raise ValueError("datarel in LSDA")
    if enc & DW_EH_PE_indirect:
        v = r.u64(v)
    return v, va + n


class ExceptionTables:
    def __init__(self, img, eh_frame=None):
        self.img = img
        self.r = _Reader(img)
        self.cie = {}
        self.fde = {}          # func_start -> (func_end, lsda_va)
        self._cache = {}       # func_start -> [(s, e, lp, [types])]
        self._ti_cache = {}
        sec = img.secs.get(".eh_frame")
        if eh_frame is None and sec:
            eh_frame = (sec[1], sec[2])
        if eh_frame:
            self._parse_eh_frame(*eh_frame)

    # ------------------------------------------------ .eh_frame
    def _parse_eh_frame(self, base, size):
        d = self.img.read(base, size)
        p = 0
        while p + 4 <= size:
            length = struct.unpack_from("<I", d, p)[0]
            if length == 0:
                break
            if length == 0xFFFFFFFF:
                length = struct.unpack_from("<Q", d, p + 4)[0]
                rec_hdr = 12
            else:
                rec_hdr = 4
            rec_va = base + p
            body = rec_va + rec_hdr
            if p + rec_hdr + 4 > size:
                break
            cid = struct.unpack_from("<I", d, p + rec_hdr)[0]
            try:
                if cid == 0:
                    self._parse_cie(body + 4, rec_va + rec_hdr + length)
                else:
                    cie_va = body - cid
                    cie = self.cie.get(cie_va)
                    if cie:
                        self._parse_fde(body + 4, rec_va + rec_hdr + length, cie)
            except (struct.error, IndexError, ValueError):
                pass
            p += rec_hdr + length

    def _parse_cie(self, va, end):
        r = self.r
        ver = r.u8(va)
        p = va + 1
        # augmentation 字符串
        raw = self.img.read(p, 32)
        z = raw.index(b"\0")
        aug = raw[:z].decode("ascii", "replace")
        p += z + 1
        _, p = _uleb_at(r, p)
        _, p = _sleb_at(r, p)
        if ver == 1:
            p += 1
        else:
            _, p = _uleb_at(r, p)
        enc = {"R": DW_EH_PE_absptr, "L": DW_EH_PE_omit, "S": None, "P": None}
        if aug.startswith("z"):
            aug_len, p = _uleb_at(r, p)
            q = p
            for ch in aug[1:]:
                if ch == "L":
                    enc["L"] = r.u8(q)
                    q += 1
                elif ch == "R":
                    enc["R"] = r.u8(q)
                    q += 1
                elif ch == "P":
                    e = r.u8(q)
                    _, q = read_encoded(r, q + 1, e, q + 1)
                elif ch == "S":
                    pass
                else:
                    break
            p += aug_len
        self.cie[va - 8] = dict(ver=ver, aug=aug, enc=enc, fde_enc=enc["R"], lsda_enc=enc["L"])

    def _parse_fde(self, va, end, cie):
        r = self.r
        fde_enc, lsda_enc = cie["fde_enc"], cie["lsda_enc"]
        start, p = read_encoded(r, va, fde_enc, va)
        fmt = fde_enc & 0x0F
        n = {DW_EH_PE_absptr: 8, DW_EH_PE_udata4: 4, DW_EH_PE_sdata4: 4,
             DW_EH_PE_udata8: 8, DW_EH_PE_sdata8: 8}.get(fmt, 4)
        rng = r.u64(p) if n == 8 else r.u32(p)
        p += n
        lsda = None
        if cie["aug"].startswith("z"):
            alen, p = _uleb_at(r, p)
            if cie["aug"].find("L") > 0 and lsda_enc != DW_EH_PE_omit:
                lsda, _ = read_encoded(r, p, lsda_enc, p)
        if start and rng:
            self.fde[start] = (start + rng, lsda)

    # ------------------------------------------------ LSDA
    def ranges(self, func_start):
        if func_start in self._cache:
            return self._cache[func_start]
        out = []
        f = self.fde.get(func_start)
        if f and f[1]:
            try:
                out = self._parse_lsda(f[0], f[1])
            except (struct.error, IndexError, ValueError):
                out = []
        self._cache[func_start] = out
        return out

    def _type_name(self, va):
        if va in self._ti_cache:
            return self._ti_cache[va]
        nm = None
        try:
            p = self.r.u64(va + 8)        # struct type_info { vptr; const char* name; }
            s = self.r.cstr(p)
            if s:
                nm = s.split("::")[-1]
                if nm.startswith("N10__cxxabiv1") or len(nm) > 90:
                    nm = None
        except (struct.error, IndexError, TypeError):
            nm = None
        self._ti_cache[va] = nm
        return nm

    def _parse_lsda(self, func_end, lsda):
        r = self.r
        p = lsda
        lp_enc = r.u8(p); p += 1
        if lp_enc != DW_EH_PE_omit:
            lpstart, p = read_encoded(r, p, lp_enc, p)
        else:
            raise ValueError("lpstart omitted")
        tt_enc = r.u8(p); p += 1
        tt_base = None
        ttypes = []
        if tt_enc != DW_EH_PE_omit:
            tt_off, p = _uleb_at(r, p)
            align = {DW_EH_PE_udata4: 4, DW_EH_PE_sdata4: 4,
                     DW_EH_PE_udata8: 8, DW_EH_PE_sdata8: 8,
                     DW_EH_PE_absptr: 8}.get(tt_enc & 0x0F, 4)
            p = (p + align - 1) // align * align
            tt_base = p
        cs_enc = r.u8(p); p += 1
        cs_len, p = _uleb_at(r, p)
        cs_start = p
        cs_end = p + cs_len
        aggr = []
        while p < cs_end:
            s, p = read_encoded(r, p, cs_enc, p)
            l, p = read_encoded(r, p, cs_enc, p)
            lp, p = read_encoded(r, p, cs_enc, p)
            act, p = _uleb_at(r, p)
            types = []
            if act:
                q = cs_end + act - 1
                guard = 0
                while guard < 8:
                    guard += 1
                    filt, q = _sleb_at(r, q)
                    nxt, q = _sleb_at(r, q)
                    if filt > 0 and tt_base is not None:
                        tva, _ = read_encoded(r, tt_base + (filt - 1) * 4, tt_enc,
                                              tt_base + (filt - 1) * 4)
                        types.append(self._type_name(tva) or "ttype#%d" % filt)
                    elif filt == 0:
                        types.append(None)      # clean-up / finally
                    if nxt == 0:
                        break
                    q = cs_end + nxt - 1
            if s is not None and l:
                aggr.append((s, s + l, lp, types))
        return aggr


def _uleb_at(r, va):
    v, off = _uleb(r.at(va, 10), 0)
    return v, va + off


def _sleb_at(r, va):
    v, off = _sleb(r.at(va, 10), 0)
    return v, va + off
