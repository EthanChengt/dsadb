#!/usr/bin/env python3
"""静态链接校验：在 APK 落地之前，把「运行期才会炸」的引用找出来。

做法：
  1. 取出 APK 里所有 classes*.dex，用 baksmali 反编译成 smali；
  2. 解析 smali 建索引：类 -> 父类/接口/方法(name+proto)/字段(name:type)；
  3. 把 android.jar、app-stubs.jar（androidx + App 自身）也索引进去，
     这样「继承自框架的方法」能真解析，而不是一律放过；
  4. 遍历每条 invoke-* 和字段访问指令，按继承链解析目标成员。

为什么需要它：make_noso.py 对目标 APK 里本来就存在的类只替换同名同签名的方法体，
还原文件里新增的私有方法会被静默丢弃。这种缺口编译、d8、apktool b、签名全部通过，
只有运行到那一条 invoke 时才 NoSuchMethodError。本脚本就是把这类缺口提前暴露。

用法：
  python3 tools/linkcheck.py build-noso/out/adb-tool-1.2.9-noso-signed.apk
  python3 tools/linkcheck.py <apk> --cp ci/tools/android.jar,ci/tools/app-stubs.jar --verbose
"""

from __future__ import annotations

import argparse
import os
import re
import shutil
import struct
import subprocess
import sys
import tempfile
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent

IN_APP_PREFIXES = ("Lc/c/a/", "Lcom/didjdk/", "Lb/s/")


def in_app(owner: str) -> bool:
    return owner.startswith(IN_APP_PREFIXES)


# 外部类库里没有、运行期由系统或其他途径提供的包，解析不到时只警告。
FRAMEWORK_HINTS = (
    "Landroid/", "Landroidx/", "Ljava/", "Ljavax/", "Lkotlin/", "Lkotlinx/",
    "Lorg/json/", "Lorg/xml/", "Lorg/apache/", "Lcom/google/", "Ldalvik/",
    "Lsun/", "Ljunit/", "Lorg/intellij/", "Lorg/jetbrains/",
)


# --------------------------------------------------------------------------- #
# class 文件解析（只为拿 类名/父类/接口/方法/字段，不碰 Code 属性）
# --------------------------------------------------------------------------- #
_CP_SIZES = {3: 4, 4: 4, 9: 4, 10: 4, 11: 4, 12: 4, 17: 4, 18: 4}


def parse_class(data: bytes):
    if data[:4] != b"\xca\xfe\xba\xbe":
        raise ValueError("not a class file")
    pos = 8
    (cp_count,) = struct.unpack_from(">H", data, pos)
    pos += 2
    cp: list = [None] * cp_count
    i = 1
    while i < cp_count:
        tag = data[pos]
        pos += 1
        if tag == 1:
            (ln,) = struct.unpack_from(">H", data, pos)
            pos += 2
            cp[i] = data[pos:pos + ln].decode("utf-8", "replace")
            pos += ln
        elif tag in (5, 6):
            cp[i] = None
            pos += 8
            i += 1
        elif tag == 7 or tag == 8 or tag == 16 or tag == 19 or tag == 20:
            cp[i] = struct.unpack_from(">H", data, pos)[0]
            pos += 2
        elif tag == 15:
            pos += 3
        else:
            pos += _CP_SIZES.get(tag, 4)
        i += 1

    def utf(idx: int) -> str:
        return cp[idx] if isinstance(cp[idx], str) else ""

    def cls(idx: int) -> str:
        return utf(cp[idx]) if idx else ""

    pos += 2  # access_flags
    (this_idx,) = struct.unpack_from(">H", data, pos); pos += 2
    (super_idx,) = struct.unpack_from(">H", data, pos); pos += 2
    (iface_count,) = struct.unpack_from(">H", data, pos); pos += 2
    ifaces = [cls(struct.unpack_from(">H", data, pos + 2 * k)[0]) for k in range(iface_count)]
    pos += 2 * iface_count

    def members(pos: int):
        (cnt,) = struct.unpack_from(">H", data, pos); pos += 2
        out = []
        for _ in range(cnt):
            pos += 2  # access
            (n_idx,) = struct.unpack_from(">H", data, pos); pos += 2
            (d_idx,) = struct.unpack_from(">H", data, pos); pos += 2
            (attr_cnt,) = struct.unpack_from(">H", data, pos); pos += 2
            for _ in range(attr_cnt):
                (alen,) = struct.unpack_from(">I", data, pos + 2)
                pos += 6 + alen
            out.append((utf(n_idx), utf(d_idx)))
        return out, pos

    fields, pos = members(pos)
    methods, pos = members(pos)
    return cls(this_idx), cls(super_idx), ifaces, methods, fields


# --------------------------------------------------------------------------- #
# 索引
# --------------------------------------------------------------------------- #
class Index:
    def __init__(self):
        self.classes: dict[str, dict] = {}
        self.dupes: list[str] = []

    def add(self, name, super_name, ifaces, methods, fields, origin="", opaque=False):
        if not name:
            return
        if name in self.classes:
            self.dupes.append(name)
            return
        self.classes[name] = {
            "super": super_name,
            "ifaces": [x for x in ifaces if x],
            "methods": set(methods),
            "fields": set(fields),
            "origin": origin,
            "opaque": opaque,
        }

    def load_jar(self, path: Path):
        with zipfile.ZipFile(path) as z:
            for n in z.namelist():
                if not n.endswith(".class") or n.startswith("META-INF/"):
                    continue
                try:
                    name, sup, ifs, ms, fs = parse_class(z.read(n))
                except Exception:
                    continue
                # 辅助类库只是为解析框架方法而引入的，成员可信、继承链不可信
                self.add(name, sup, ifs, ms, fs, origin=path.name, opaque=True)

    # 沿继承链找成员；返回 (状态, 命中类)
    #   状态: found / missing（链上全是内部类，确证没有）/ external（链走到外部类就断了）
    def _walk(self, owner: str, pred, seen=None):
        """沿继承链找成员。

        返回 found / missing / external：
          missing  —— 链上碰到的类全都在 dex 里，确证不存在（真错误）
          external —— 链断在不透明类库上，dex 里无法判定
        """
        seen = seen or set()
        if owner in seen:
            return "missing", ""
        seen.add(owner)
        info = self.classes.get(owner)
        if info is None:
            return "external", ""
        if pred(info):
            return "found", owner
        if info["opaque"]:
            return "external", ""
        parents = ([info["super"]] if info["super"] else []) + info["ifaces"]
        if not parents:
            return "external", ""      # 根类（Object）在系统里，属于外部边界
        saw_external = False
        for parent in parents:
            st, hit = self._walk(parent, pred, set(seen))
            if st == "found":
                return st, hit
            if st == "external":
                saw_external = True
        return ("external", "") if saw_external else ("missing", "")

    def method(self, owner: str, name: str, proto: str):
        return self._walk(owner, lambda i: (name, proto) in i["methods"])

    def method_direct(self, owner: str, name: str, proto: str):
        """私有/静态/构造器只能落在声明类本身，不许沿继承链漂移。"""
        info = self.classes.get(owner)
        if info is None:
            return "external", ""
        if (name, proto) in info["methods"]:
            return "found", owner
        return "missing", ""

    def field(self, owner: str, name: str, ftype: str):
        return self._walk(owner, lambda i: (name, ftype) in i["fields"])


# --------------------------------------------------------------------------- #
# smali 解析
# --------------------------------------------------------------------------- #
RE_CLASS = re.compile(r"^\.class\s+.*?(L[^;\s]+;)$")
RE_SUPER = re.compile(r"^\.super\s+(L[^;\s]+;)$")
RE_IMPL = re.compile(r"^\.implements\s+(L[^;\s]+;)$")
RE_METHOD = re.compile(r"^\.method\s+.*?([^\s(]+)\(([^)]*)\)(\S+)\s*$")
RE_FIELD = re.compile(r"^\.field\s+.*?([^\s:]+):(\S+?)(?:\s*=.*)?$")
RE_MREF = re.compile(r"([^\s,{}]+)->([^(\s{}]+)\(([^)]*)\)(\S+)")
RE_FREF = re.compile(r"([^\s,{}]+)->([^(\s{}]+):(\S+)")
# 不参与「类引用是否存在」判定的指令前缀
SKIP_MNEMONIC = (".", ":", "#")


def parse_smali(root: Path):
    idx = Index()
    refs: list[tuple] = []          # (owner, name, sig, is_method, mnemonic, file, line, instr)
    for path in sorted(root.rglob("*.smali")):
        rel = str(path.relative_to(root))
        cls = sup = ""
        ifaces: list[str] = []
        methods: list[tuple[str, str]] = []
        fields: list[tuple[str, str]] = []
        lines = path.read_text(errors="replace").splitlines()
        for no, raw in enumerate(lines, 1):
            s = raw.strip()
            if raw.startswith(".class"):
                m = RE_CLASS.match(s)
                if m:
                    cls = m.group(1)
                continue
            if raw.startswith(".super"):
                m = RE_SUPER.match(s)
                if m:
                    sup = m.group(1)
                continue
            if raw.startswith(".implements"):
                m = RE_IMPL.match(s)
                if m:
                    ifaces.append(m.group(1))
                continue
            if raw.startswith(".method"):
                m = RE_METHOD.match(s)
                if m:
                    methods.append((m.group(1), f"({m.group(2)}){m.group(3)}"))
                continue
            if raw.startswith(".field"):
                m = RE_FIELD.match(s)
                if m:
                    fields.append((m.group(1), m.group(2)))
                continue
            if not raw.startswith("    ") or s.startswith(SKIP_MNEMONIC):
                continue
            mnem = s.split(None, 1)[0]
            if s.startswith(("const-string", "const-class")) and "->" not in s.split(",", 1)[-1].strip('" '):
                # 字符串常量里可能带 ->，但不是引用
                if not s.startswith("const-class"):
                    continue
            m = RE_MREF.search(s)
            if m:
                owner, name, args, ret = m.groups()
                if "invoke-custom" in s or owner in ("L", "L;"):
                    continue
                if owner.startswith("["):
                    continue  # 数组上的 clone 等
                refs.append((owner, name, f"({args}){ret}", True, mnem, rel, no, s))
                continue
            m = RE_FREF.search(s)
            if m:
                owner, name, ftype = m.groups()
                if owner.startswith("["):
                    continue
                refs.append((owner, name, ftype, False, mnem, rel, no, s))
        idx.add(cls, sup, ifaces, methods, fields, origin=rel)
    return idx, refs


# --------------------------------------------------------------------------- #
# 主流程
# --------------------------------------------------------------------------- #
def parse_members(root: Path, wanted: set[str]) -> dict[str, dict]:
    """只取「类 -> 声明的方法/字段」，用于和最终 dex 比对。"""
    out: dict[str, dict] = {}
    for path in sorted(root.rglob("*.smali")):
        desc = None
        methods, fields = set(), set()
        for line in path.read_text(errors="replace").splitlines():
            s = line.strip()
            if line.startswith(".class"):
                m = RE_CLASS.match(s)
                if m:
                    desc = m.group(1)
            elif line.startswith(".method"):
                m = RE_METHOD.match(s)
                if m:
                    methods.add((m.group(1), f"({m.group(2)}){m.group(3)}"))
            elif line.startswith(".field"):
                m = RE_FIELD.match(s)
                if m:
                    fields.add((m.group(1), m.group(2)))
        if desc and (not wanted or desc in wanted):
            out[desc] = {"methods": methods, "fields": fields}
    return out


def find_baksmali() -> Path:
    env = os.environ.get("BAKSMALI_JAR")
    if env and Path(env).is_file():
        return Path(env)
    for cand in (ROOT / "ci/tools/baksmali.jar",
                 ROOT / "tools/baksmali.jar",
                 Path("/home/user/workspace/dependencies/binaries/baksmali.jar")):
        if cand.is_file():
            return cand
    dest = ROOT / "ci/tools/baksmali.jar"
    dest.parent.mkdir(parents=True, exist_ok=True)
    print("[*] 下载 baksmali 3.0.10 ...")
    subprocess.run(["curl", "-fsSL", "-o", str(dest),
                    "https://github.com/baksmali/smali/releases/download/3.0.10/baksmali-3.0.10-fat.jar"],
                   check=True)
    return dest


def disassemble(apk: Path, work: Path) -> Path:
    dexes = work / "dex"
    dexes.mkdir(parents=True, exist_ok=True)
    with zipfile.ZipFile(apk) as z:
        names = [n for n in z.namelist() if re.fullmatch(r"classes\d*\.dex", n)]
        if not names:
            raise SystemExit(f"[x] {apk} 里没有 classes.dex")
        for n in names:
            (dexes / n).write_bytes(z.read(n))

    jar = find_baksmali()

    out = work / "smali"
    for dex in sorted(dexes.iterdir()):
        subprocess.run(["java", "-jar", str(jar), "d", str(dex), "-o", str(out / dex.stem)],
                       check=True, stdout=subprocess.DEVNULL, stderr=subprocess.DEVNULL)
    return out


def main() -> int:
    ap = argparse.ArgumentParser()
    ap.add_argument("apk", help="APK 路径；配合 --smali-dir 时可传任意占位字符串")
    ap.add_argument("--cp", default="ci/tools/android.jar,ci/tools/app-stubs.jar",
                    help="辅助类库（逗号分隔的 jar），用于解析框架/桩方法")
    ap.add_argument("--verbose", action="store_true")
    ap.add_argument("--max-report", type=int, default=40)
    ap.add_argument("--smali-dir", help="已反编译好的 smali 目录，跳过 APK 反编译")
    ap.add_argument("--expect-smali", help="编译版 smali（java2smali 输出），用于比对被丢弃的成员")
    ap.add_argument("--classes", default="ci/noso-classes.txt", help="登记注入的类清单")
    ap.add_argument("--keep", help="保留中间 smali 的目录")
    args = ap.parse_args()

    apk = Path(args.apk).resolve()
    if args.smali_dir:
        smali_dir = Path(args.smali_dir).resolve()
        if not smali_dir.is_dir():
            raise SystemExit(f"[x] smali 目录不存在: {smali_dir}")
    elif not apk.is_file():
        raise SystemExit(f"[x] APK 不存在: {apk}")

    work = Path(tempfile.mkdtemp(prefix="linkcheck-"))
    try:
        if not args.smali_dir:
            smali_dir = disassemble(apk, work)
        print(f"[*] 反编译 {apk.name} -> {sum(1 for _ in smali_dir.rglob('*.smali'))} 个类")

        idx, refs = parse_smali(smali_dir)
        print(f"[*] 索引 {len(idx.classes)} 个类，{len(refs)} 条成员引用")

        cp_jars = [Path(p) for p in args.cp.split(",") if p.strip()]
        loaded = 0
        for jar in cp_jars:
            if not jar.is_absolute():
                jar = ROOT / jar
            if jar.is_file():
                before = len(idx.classes)
                idx.load_jar(jar)
                loaded += len(idx.classes) - before
        print(f"[*] 合并外部类库 {loaded} 个类（{', '.join(j.name for j in cp_jars if j.is_file())}）")

        STRICT = ("invoke-direct", "invoke-static", "invoke-super")
        errors, warnings = [], []
        checked = 0
        for owner, name, sig, is_meth, mnem, f, ln, instr in refs:
            strict = mnem in STRICT
            target = owner
            if mnem == "invoke-super":
                sup = idx.classes.get(owner, {}).get("super")
                if sup:
                    target = sup
                    strict = False      # 父类可能是外部类
            if is_meth:
                st, _ = (idx.method_direct(target, name, sig) if strict
                         else idx.method(target, name, sig))
            else:
                # 字段访问同样：本类声明不到才允许沿继承链找
                info = idx.classes.get(owner)
                if info and (name, sig) in info["fields"]:
                    st = "found"
                elif info is None:
                    # 类根本不在索引里：本包路径是错误，其余是外部库
                    st = "missing" if in_app(owner) else "external"
                else:
                    st, _ = idx.field(owner, name, sig)
            if st == "found":
                checked += 1
                continue
            kind = "方法" if is_meth else "字段"
            item = (owner, name, sig, f, ln, instr.strip(), kind, mnem)
            if st == "missing":
                errors.append(item + ("确证不存在（dex 内继承链已查尽）",))
            else:
                if owner.startswith(FRAMEWORK_HINTS):
                    warnings.append(item + ("外部类，dex 外不可判定",))
                else:
                    warnings.append(item + ("继承链断在不透明类库",))

        # 编译版里有、最终 dex 里没有的成员：make_noso 只替换已存在类的同名方法，
        # 还原文件新增的私有方法会被静默丢弃，这里把它们与「是否仍被引用」对上。
        if args.expect_smali:
            wanted = set()
            cls_file = Path(args.classes)
            if cls_file.is_file():
                for ln in cls_file.read_text().splitlines():
                    ln = ln.split("#")[0].strip()
                    if ln:
                        wanted.add(f"L{ln};")
            full = parse_members(Path(args.expect_smali), wanted)
            ref_map: dict[tuple, list] = {}
            for owner, name, sig, is_meth, mnem, f, ln, instr in refs:
                ref_map.setdefault((owner, name, sig, is_meth), []).append((f, ln, instr.strip()))

            missing_classes, dropped, dropped_live = [], [], []
            for desc, mem in sorted(full.items()):
                got = idx.classes.get(desc)
                if got is None:
                    missing_classes.append(desc)
                    continue
                for name, sig in sorted(mem["methods"]):
                    if (name, sig) not in got["methods"]:
                        hits = ref_map.get((desc, name, sig, True), [])
                        item = (desc, name, sig, "方法", hits)
                        (dropped_live if hits else dropped).append(item)
                for name, sig in sorted(mem["fields"]):
                    if (name, sig) not in got["fields"]:
                        hits = ref_map.get((desc, name, sig, False), [])
                        item = (desc, name, sig, "字段", hits)
                        (dropped_live if hits else dropped).append(item)

            print(f"[*] 编译版类 {len(full)} 个；整类缺失 {len(missing_classes)} 个；"
                  f"被丢弃的成员 {len(dropped) + len(dropped_live)} 个"
                  f"（其中仍被引用 {len(dropped_live)} 个）")
            for desc in missing_classes[:10]:
                errors.append((desc, "<整类缺失>", "", "<class>", 0, "编译版有该类，最终 dex 没有", "类", "", "流水线漏注入"))
            for desc, name, sig, kind, hits in dropped_live[:args.max_report]:
                body = f"{name}{sig}" if kind == "方法" else f"{name}:{sig}"
                f, ln, instr = hits[0]
                errors.append((desc, name, sig, f, ln, instr, kind, "", f"被丢弃但有 {len(hits)} 处引用，运行期必炸"))
            for desc, name, sig, kind, _ in dropped:
                if args.verbose:
                    body = f"{name}{sig}" if kind == "方法" else f"{name}:{sig}"
                    print(f"  [.] 丢弃（无引用，可接受） {desc}->{body}")

        # 重复类定义（dex 合并事故）
        if idx.dupes:
            print(f"\n[!] 重复类定义 {len(idx.dupes)} 个：{idx.dupes[:5]}")

        in_dex = sum(1 for w in warnings if w[0] in idx.classes)
        print(f"\n[=] 可解析引用 {checked} 条；错误 {len(errors)} 条；不可判定 {len(warnings)} 条"
              f"（类在 dex 内、父链断在外部件 {in_dex} 条；目标类本就不在 dex {len(warnings) - in_dex} 条）")
        for owner, name, sig, f, ln, instr, kind, mnem, why in errors[:args.max_report]:
            body = f"{name}{sig}" if kind == "方法" else f"{name}:{sig}"
            print(f"  [x] {kind} {owner}->{body}")
            print(f"      {f}:{ln}  {instr}")
            print(f"      原因：{why}")
        if len(errors) > args.max_report:
            print(f"  ... 还有 {len(errors) - args.max_report} 条")
        if args.verbose:
            for owner, name, sig, f, ln, instr, kind, mnem, why in warnings[:60]:
                body = f"{name}{sig}" if kind == "方法" else f"{name}:{sig}"
                print(f"  [?] {kind} {owner}->{body}  {f}:{ln}  {why}")

        if args.keep:
            dest = Path(args.keep)
            if dest.exists():
                shutil.rmtree(dest)
            shutil.copytree(smali_dir, dest)
            print(f"[*] 中间 smali 保留在 {dest}")

        return 1 if (errors or idx.dupes) else 0
    finally:
        shutil.rmtree(work, ignore_errors=True)


if __name__ == "__main__":
    sys.exit(main())
