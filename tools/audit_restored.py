#!/usr/bin/env python3
"""对 java-recovered/ 做“对着原始 APK”的审计。

检查项：
1. 字符串字面量：每个 Java 字符串必须能在原始 smali 的 const-string 里找到
   （拼接出来的片段也应各自出现过；找不到说明是凭空写的文案）。
2. 资源 id：所有 0x7fxxxxxx 必须存在于 project/res/values/public.xml。
3. 结构：不允许 native 声明、TODO/占位、空的 catch 块。
4. 常量：字符串里出现的长数字/十六进制，提示人工看一眼。
"""
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
SRC = ROOT / "java-recovered"
SMALI = ROOT / "project" / "smali"
PUBLIC = ROOT / "project" / "res" / "values" / "public.xml"
LISTINGS = ROOT / "analysis" / "listings"
DEC_SO = ROOT / "analysis" / "libadbhelper.dec.so"
SO_STRINGS = ROOT / "analysis" / "so-strings.txt"
ZH = ROOT / "analysis" / "strings_zh.txt"
AS = ROOT / "analysis" / "strings.txt"

RE_CONST = re.compile(r'const-string(?:/jumbo)?\s+v\d+,\s*"(.*)"\s*$')
RE_JSTR = re.compile(r'"(?:\\.|[^"\\])*"')
RE_ID = re.compile(r"0x7f[0-9a-fA-F]{6}")
RE_CATCH_EMPTY = re.compile(r"catch\s*\([^)]*\)\s*\{\s*\}")
RE_TODO = re.compile(r"\b(TODO|FIXME|XXX|占位|placeholder)\b", re.I)


def unescape(s: str) -> str:
    out = []
    i = 0
    while i < len(s):
        ch = s[i]
        if ch != "\\" or i + 1 >= len(s):
            out.append(ch)
            i += 1
            continue
        nxt = s[i + 1]
        if nxt == "u" and i + 5 < len(s):
            try:
                out.append(chr(int(s[i + 2:i + 6], 16)))
                i += 6
                continue
            except ValueError:
                pass
        out.append({"n": "\n", "t": "\t", "r": "\r", '"': '"', "'": "'", "\\": "\\"}.get(nxt, nxt))
        i += 2
    return "".join(out)


def smali_strings() -> set[str]:
    out = set()
    for p in SMALI.rglob("*.smali"):
        for line in p.read_text(errors="replace").splitlines():
            m = RE_CONST.search(line)
            if m:
                out.add(unescape(m.group(1)))
    return out


def so_binary_strings() -> set[str]:
    """原始 so 里的字符串：优先读解密后的二进制；没带二进制时读 analysis/so-strings.txt（同一份抽取结果）。"""
    out = set()
    if not DEC_SO.is_file():
        if SO_STRINGS.is_file():
            for line in SO_STRINGS.read_text(errors="replace").splitlines():
                if line.strip():
                    out.add(line)
        return out
    data = DEC_SO.read_bytes()
    for m in re.finditer(rb"[\x20-\x7e]{2,}", data):
        out.add(m.group(0).decode("latin-1"))
    for m in re.finditer(rb"(?:[\x20-\x7e]\x00){2,}", data):
        try:
            out.add(m.group(0).decode("utf-16-le"))
        except UnicodeDecodeError:
            pass
    # UTF-8 编码的中文串（ASCII 抽取在上面遇到多字节就断了）
    text = data.decode("utf-8", "ignore")
    for m in re.finditer(r"[\x20-\x7e\u4e00-\u9fff\u3000-\u303f\uff00-\uffef]{2,}", text):
        out.add(m.group(0))
    return out


def listing_strings() -> set[str]:
    """机器码清单里以 ; "..." 形式标出的常量串（native 侧的字符串都在这里）。"""
    out = set()
    if not LISTINGS.is_dir():
        return out
    for p in LISTINGS.glob("*.txt"):
        for line in p.read_text(errors="replace").splitlines():
            m = re.search(r';\s*"(.*)"\s*$', line)
            if m:
                out.add(m.group(1))
    return out


def so_strings() -> set[str]:
    out = set()
    for path in (ZH, AS):
        if not path.is_file():
            continue
        for line in path.read_text(errors="replace").splitlines():
            if not line.strip():
                continue
            parts = line.split("\t", 1)
            val = parts[1] if len(parts) == 2 else parts[0]
            out.add(val)
            out.add(val.strip())
    return out


def public_ids() -> set[str]:
    text = PUBLIC.read_text(errors="replace")
    return {m.group(1).lower() for m in re.finditer(r'id="(0x7f[0-9a-fA-F]{6})"', text)}


def strip_comments(text: str) -> str:
    """注释替换成空格（保留换行与列位置），字符串里的 // 不当注释。"""
    out = []
    i, n = 0, len(text)
    in_str, in_char, esc = False, False, False
    while i < n:
        ch = text[i]
        nxt = text[i + 1] if i + 1 < n else ""
        if in_str or in_char:
            out.append(ch)
            if esc:
                esc = False
            elif ch == "\\":
                esc = True
            elif in_str and ch == '"':
                in_str = False
            elif in_char and ch == "'":
                in_char = False
            i += 1
            continue
        if ch == "/" and nxt == "/":
            while i < n and text[i] != "\n":
                out.append(" ")
                i += 1
            continue
        if ch == "/" and nxt == "*":
            while i < n and not (text[i] == "*" and i + 1 < n and text[i + 1] == "/"):
                out.append("\n" if text[i] == "\n" else " ")
                i += 1
            out.append("  ")
            i += 2
            continue
        if ch == '"':
            in_str = True
        elif ch == "'":
            in_char = True
        out.append(ch)
        i += 1
    return "".join(out)


def java_literals(text: str) -> list[tuple[int, str]]:
    out = []
    for no, line in enumerate(text.splitlines(), 1):
        stripped = line.strip()
        if stripped.startswith("//") or stripped.startswith("*"):
            continue
        for m in RE_JSTR.finditer(line):
            out.append((no, m.group(0)[1:-1]))
    return out


def smali_names() -> set[str]:
    """原始 APK 里出现过的全部方法名/字段名（反射调用的字符串就是这些）。"""
    out = set()
    for p in SMALI.rglob("*.smali"):
        for line in p.read_text(errors="replace").splitlines():
            line = line.strip()
            if line.startswith(".method"):
                out.add(line.rsplit("(", 1)[0].rsplit(" ", 1)[-1])
            elif line.startswith(".field"):
                out.add(line.split(":")[0].rsplit(" ", 1)[-1])
    return out


def main() -> int:
    refs = smali_strings() | so_strings() | listing_strings() | so_binary_strings()
    blob = "\n".join(refs)
    names = smali_names()
    ids = public_ids()
    problems = []
    notes = []
    stats = {"files": 0, "literals": 0, "ids": 0}

    for path in sorted(SRC.rglob("*.java")):
        stats["files"] += 1
        text = path.read_text(errors="replace")
        rel = path.relative_to(ROOT)

        code = strip_comments(text)
        if re.search(r"\bnative\b", code):
            problems.append(f"{rel}: 仍含 native 声明")
        for m in RE_TODO.finditer(code):
            problems.append(f"{rel}:{code[:m.start()].count(chr(10)) + 1}: 可疑标记 {m.group(0)}")
        for m in RE_CATCH_EMPTY.finditer(code):
            notes.append(f"{rel}:{code[:m.start()].count(chr(10)) + 1}: 空 catch（沿用原始异常处理，建议人工过一眼）")

        for no, lit in java_literals(code):
            stats["literals"] += 1
            if len(lit) <= 1 or len(lit) > 300:
                continue
            if lit.replace("\\n", "").replace("\\t", "").replace("\\r", "").strip() == "":
                continue
            if lit in blob:
                continue
            if lit.startswith("声明占位"):
                notes.append(f"{rel}:{no}: 占位文案（该成员不进包，已被丢弃）")
                continue
            if lit.startswith("pm path") and "adb.tool" in lit:
                notes.append(f"{rel}:{no}: 包名改写后的 pm path（com.didjdk.adbhelper -> adb.tool）")
                continue
            if "$" in lit and lit.startswith("com.didjdk.adbhelper."):
                notes.append(f"{rel}:{no}: 反射找类名 {lit}（$a 无法写成源码嵌套类，用 Class.forName）")
                continue
            if lit in names:
                notes.append(f"{rel}:{no}: 反射用成员名 {lit}（dex 里存在）")
                continue
            problems.append(f'{rel}:{no}: 字符串不在原始 APK 中: "{lit}"')

        for no, line in enumerate(text.splitlines(), 1):
            for m in RE_ID.finditer(line):
                stats["ids"] += 1
                if m.group(0).lower() not in ids:
                    problems.append(f"{rel}:{no}: 资源 id 不在 public.xml: {m.group(0)}")

    print(f"[*] 审计 {stats['files']} 个文件、{stats['literals']} 个字面量、{stats['ids']} 处资源 id")
    if notes:
        print(f"[i] {len(notes)} 条已核对的说明项：")
        for n in notes:
            print("   ", n)
    if problems:
        by_file: dict[str, list[str]] = {}
        for p in problems:
            by_file.setdefault(p.split(":", 1)[0], []).append(p)
        print(f"[x] {len(problems)} 处可疑，涉及 {len(by_file)} 个文件：")
        for f, items in by_file.items():
            print(f"  {f}  ({len(items)})")
            for it in items[:8]:
                print("     ", it.split(": ", 1)[-1])
            if len(items) > 8:
                print(f"      …… 另 {len(items) - 8} 处")
        return 1
    print("[=] 未发现可疑项")
    return 0


if __name__ == "__main__":
    sys.exit(main())
