#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
用脱壳 dump 出的 dex（baksmali 成 smali 目录）回填 apktool 工程里的 native 方法。

用法：
  # 1) 只看覆盖率，不改文件
  python3 recover.py --project project --dump dump_smali

  # 2) 实际回填（自动备份原文件到 <project>/.native-backup/）
  python3 recover.py --project project --dump dump_smali --apply

原理：
  - 工程里的 native 方法只有声明没有方法体；
  - 脱壳拿到的同版本 dex 里，这些方法可能已经还原成正常字节码；
  - 按「类描述符 + 方法名 + 描述符」精确匹配，把 dump 里有方法体的实现整块替换进去；
  - 匹配不上的保持 native 原样，并在报告里列出来。
"""
import argparse
import os
import re
import shutil
import sys
from collections import defaultdict

METHOD_START = ".method"
METHOD_END = ".end method"


# ---------------------------------------------------------------- smali 解析
def read_text(path):
    with open(path, "r", encoding="utf-8", errors="surrogateescape") as fh:
        return fh.read()


def iter_smali(root):
    for dirpath, dirnames, filenames in os.walk(root):
        dirnames.sort()
        for name in sorted(filenames):
            if name.endswith(".smali"):
                yield os.path.join(dirpath, name)


def class_descriptor(text):
    m = re.search(r"^\.class\s+.*?(L[^;\s]+;)\s*$", text, re.MULTILINE)
    return m.group(1) if m else None


def parse_blocks(lines):
    """返回 (head 行列表, [(起始行号, 结束行号, 块行列表)])"""
    head, blocks, start, cur = [], [], None, None
    for idx, line in enumerate(lines):
        if line.startswith(METHOD_START):
            start, cur = idx, [line]
        elif line.startswith(METHOD_END) and cur is not None:
            cur.append(line)
            blocks.append((start, idx, cur))
            start, cur = None, None
        elif cur is not None:
            cur.append(line)
        else:
            head.append(line)
    return head, blocks


FLAGS = {"public", "private", "protected", "static", "final", "synchronized",
         "volatile", "transient", "bridge", "varargs", "native", "abstract",
         "strictfp", "synthetic", "constructor", "declared-synchronized"}


def method_signature(method_line):
    """'.method public static native K(Ljava/lang/String;)Z' -> ('K', '(Ljava/lang/String;)Z')"""
    body = method_line.strip()[len(METHOD_START):].strip()
    paren = body.find("(")
    if paren < 0:
        return None
    name = body[:paren].split()[-1]
    desc = body[paren:].split("#")[0].strip()
    return name, desc


def method_flags(method_line):
    body = method_line.strip()[len(METHOD_START):].strip()
    paren = body.find("(")
    head = body[:paren] if paren >= 0 else body
    return [t for t in head.split() if t in FLAGS]


def has_code(block):
    """有 .locals/.registers 或至少一条指令 => 有方法体"""
    for line in block:
        s = line.strip()
        if s.startswith(".locals") or s.startswith(".registers"):
            return True
    for line in block[1:-1]:
        s = line.strip()
        if not s or s.startswith(".") or s.startswith("#"):
            continue
        if re.match(r"^[a-z][a-z0-9/_-]*(\s|$)", s):
            return True
    return False


def registers_to_locals(block, desc, is_static, keep=False):
    """把 dump 出来的 .registers N 换成 apktool 风格的 .locals（参数寄存器数按描述符算）"""
    if keep:
        return block
    params = desc[desc.find("(") + 1:desc.rfind(")")]
    words = 0
    i = 0
    while i < len(params):
        c = params[i]
        if c == "[":
            words += 1
            while params[i] in "[L":
                i += 1
                if params[i - 1] == "L":
                    while params[i] != ";":
                        i += 1
                    i += 1
            continue
        if c == "L":
            while params[i] != ";":
                i += 1
            i += 1
            words += 1
            continue
        words += 2 if c in "JD" else 1
        i += 1
    if not is_static:
        words += 1
    out = []
    for line in block:
        m = re.match(r"^(\s*)\.registers\s+(\d+)\s*$", line)
        if m:
            n = int(m.group(2))
            if n >= words:
                out.append("%s.locals %d" % (m.group(1), n - words))
                continue
        out.append(line)
    return out


# ---------------------------------------------------------------- dump 索引
def index_dump(dump_root, verbose=False):
    """类描述符 -> [候选文件路径]（同一类可能在多个 dump dex 里重复出现）"""
    index = defaultdict(list)
    total = 0
    for path in iter_smali(dump_root):
        total += 1
        try:
            with open(path, "r", encoding="utf-8", errors="surrogateescape") as fh:
                head = fh.read(4096)
        except OSError:
            continue
        desc = class_descriptor(head)
        if desc:
            index[desc].append(path)
        elif verbose:
            print("  [跳过] 无 .class 头：%s" % path, file=sys.stderr)
    print("[*] dump 目录共 %d 个 smali，索引到 %d 个类" % (total, len(index)))
    return index


def candidate_blocks(paths, name, desc):
    """在候选文件里找同名同描述符、且带方法体的实现"""
    for path in paths:
        text = read_text(path)
        _, blocks = parse_blocks(text.split("\n"))
        for _, _, block in blocks:
            sig = method_signature(block[0])
            if sig != (name, desc):
                continue
            flags = method_flags(block[0])
            if "native" in flags or "abstract" in flags:
                continue
            if has_code(block):
                return path, block
    return None, None


# ---------------------------------------------------------------- 主流程
def main():
    ap = argparse.ArgumentParser(description="用脱壳 dump 回填 apktool 工程里的 native 方法")
    ap.add_argument("--project", required=True, help="apktool 工程根目录（含 smali/）")
    ap.add_argument("--dump", required=True, help="dump 出的 dex 经 baksmali 后的 smali 根目录")
    ap.add_argument("--apply", action="store_true", help="真正写入工程（默认只检查）")
    ap.add_argument("--report", default="", help="把详细报告写到这个 markdown 文件")
    ap.add_argument("--keep-registers", action="store_true",
                    help="保留 dump 里的 .registers 写法（默认转成 apktool 风格的 .locals）")
    ap.add_argument("--verbose", action="store_true")
    args = ap.parse_args()

    project_smali = os.path.join(args.project, "smali")
    if not os.path.isdir(project_smali):
        sys.exit("[x] 找不到 %s" % project_smali)
    if not os.path.isdir(args.dump):
        sys.exit("[x] 找不到 dump 目录 %s" % args.dump)

    dump_index = index_dump(args.dump, args.verbose)

    backup_root = os.path.join(args.project, ".native-backup")
    recovered, missing, still_native, written = [], [], [], 0
    total_native = 0

    for path in iter_smali(project_smali):
        text = read_text(path)
        if " native " not in text and "native" not in text:
            continue
        raw_lines = text.split("\n")
        head, blocks = parse_blocks(raw_lines)
        if not any("native" in method_flags(b[2][0]) for b in blocks):
            continue

        desc = class_descriptor(text)
        rel = os.path.relpath(path, project_smali)
        replacements = []
        for start, end, block in blocks:
            sig = method_signature(block[0])
            if sig is None or "native" not in method_flags(block[0]):
                continue
            total_native += 1
            name, mdesc = sig
            src, impl = candidate_blocks(dump_index.get(desc, []), name, mdesc)
            if impl is None:
                # 区分「类都没 dump 到」和「dump 到了但方法仍是 native / 没方法体」
                if desc not in dump_index:
                    missing.append((desc, name, mdesc, "dump 里没有这个类"))
                else:
                    still_native.append((desc, name, mdesc, "dump 里同名方法仍是 native 或无方法体"))
                continue
            if not args.keep_registers:
                impl = registers_to_locals(impl, mdesc, "static" in method_flags(block[0]))
            recovered.append((desc, name, mdesc, src))
            replacements.append((start, end, impl))

        if replacements:
            new_lines, cursor = [], 0
            for start, end, impl in replacements:
                new_lines.extend(raw_lines[cursor:start])
                new_lines.extend(impl)
                cursor = end + 1
            new_lines.extend(raw_lines[cursor:])
            new_text = "\n".join(new_lines)
            if args.apply:
                bak = os.path.join(backup_root, rel)
                os.makedirs(os.path.dirname(bak), exist_ok=True)
                if not os.path.exists(bak):
                    shutil.copy2(path, bak)
                with open(path, "w", encoding="utf-8", errors="surrogateescape") as fh:
                    fh.write(new_text)
                written += 1

    # ---------------- 报告 ----------------
    lines = []
    lines.append("# 脱壳回填报告\n")
    lines.append("| 指标 | 数量 |\n|---|---|")
    lines.append("| 工程里 native 方法总数 | %d |" % total_native)
    lines.append("| 已从 dump 恢复到方法体 | %d |" % len(recovered))
    lines.append("| 仍未恢复 | %d |" % (len(missing) + len(still_native)))
    lines.append("| 本次改写的类文件 | %d |\n" % written)
    if recovered:
        lines.append("## 已恢复\n\n| 类 | 方法 | 来源文件 |\n|---|---|---|")
        for desc, name, mdesc, src in recovered:
            lines.append("| `%s` | `%s%s` | `%s` |" % (desc, name, mdesc,
                                                       os.path.basename(src)))
    if missing:
        lines.append("\n## 未恢复：dump 里没有这个类（%d）\n" % len(missing))
        lines.append("| 类 | 方法 |\n|---|---|")
        for desc, name, mdesc, _ in missing:
            lines.append("| `%s` | `%s%s` |" % (desc, name, mdesc))
    if still_native:
        lines.append("\n## 未恢复：dump 里仍是 native / 无方法体（%d）\n" % len(still_native))
        lines.append("| 类 | 方法 |\n|---|---|")
        for desc, name, mdesc, _ in still_native:
            lines.append("| `%s` | `%s%s` |" % (desc, name, mdesc))

    report = "\n".join(lines) + "\n"
    print(report)
    if args.report:
        with open(args.report, "w", encoding="utf-8") as fh:
            fh.write(report)
        print("[+] 报告已写入 %s" % args.report)

    pct = (len(recovered) * 100.0 / total_native) if total_native else 100.0
    print("[*] 覆盖率：%.1f%%（%d/%d）" % (pct, len(recovered), total_native))
    if not args.apply and recovered:
        print("[!] 当前是检查模式，加 --apply 才会写入工程")
    if args.apply and written:
        print("[*] 原文件备份在 %s" % backup_root)
    print("[*] 判定：%s" % ("达到可去 so 的标准，继续 finalize.sh" if pct >= 100.0
                            else "覆盖率不足 100%，先补 dump（遍历 UI 触发解密 / 换 Youpk、FART），否则不能删 so"))


if __name__ == "__main__":
    main()
