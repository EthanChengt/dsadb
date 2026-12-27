#!/usr/bin/env python3
"""还原 Java 的门禁。

两层：
1. 真编译：r3 类连同类桩一起用 ecj 编译，必须 0 error。
2. 语法级：ConnectActivity 依赖整个 AndroidX/App 类图，没有平台 jar 无法真编译，
   因此只用 ecj 解析并把「语法错」和「符号解析错」分开，前者必须为 0。
   外加结构断言（括号配平、关键语义锚点），防止文件被截断或大段删除还悄悄通过。
"""

import hashlib
import os
import re
import subprocess
import sys
import tempfile
import urllib.request
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from _common import ROOT, Report

ECJ_VERSION = "3.33.0"
ECJ_SHA256 = "f7686c4960cf70c2ebc5c500a73a8cfc04541b730c18f1c5c21329889b137f45"
ECJ_URL = f"https://repo1.maven.org/maven2/org/eclipse/jdt/ecj/{ECJ_VERSION}/ecj-{ECJ_VERSION}.jar"

RECOVERED = ROOT / "java-recovered"
STUBS = ROOT / "ci" / "java-stubs"
# 原发行包的应用 ID。密文（adb / scrcpy_server / server / c.apk 等）都是用它派生的
# AES 密钥加密的，改名后必须继续用它的前 16 字节解密。
ORIGINAL_APP_ID = "com.didjdk.adbhelper"
SYNTAX_ERRORS = ("Syntax error", "Unterminated", "Unexpected end", "Invalid escape")

ANCHORS = {
    "b/s/m.java": [
        ("raw 资源异或 88 解码", r"\^=\s*88"),
    ],
    "com/didjdk/adbhelper/ConnectActivity$d.java": [
        ("USB 授权结果", r'getBooleanExtra\("permission"'),
    ],
    "com/didjdk/adbhelper/ConnectImpl.java": [
        ("server 取自 R.raw.d", r'0x7f100003[^\n]*"pWWFjud4"'),
        ("c.apk 取自 R.raw.a", r'0x7f100000[^\n]*"tS6WiOk="'),
        ("onDestroy 自杀", r"killProcess\("),
        ("AOA 三元组", r"getInterfaceClass\(\)\s*==\s*255"),
        ("home 菜单分支", r"android\.R\.id\.home"),
        ("菜单资源 g", r"0x7f0d0006"),
    ],
}


def sha256(path: Path) -> str:
    h = hashlib.sha256()
    h.update(path.read_bytes())
    return h.hexdigest()


def resolve_ecj() -> Path | None:
    candidates = [
        os.environ.get("ECJ_JAR"),
        ROOT / "ci" / "tools" / "ecj.jar",
        Path(__file__).resolve().parents[3] / "dependencies" / "binaries" / "ecj.jar",
    ]
    for c in candidates:
        # 本地文件也必须对得上校验和：中断的下载会留下半截 jar，不校验就会一直用坏文件
        if c and Path(c).is_file() and sha256(Path(c)) == ECJ_SHA256:
            return Path(c)
        if c and Path(c).is_file():
            print(f"[!] {c} 校验和不匹配，重新下载")
    dest = ROOT / "ci" / "tools" / "ecj.jar"
    dest.parent.mkdir(parents=True, exist_ok=True)
    print(f"[..] 下载 ecj {ECJ_VERSION}")
    part = dest.with_suffix(".jar.part")
    try:
        urllib.request.urlretrieve(ECJ_URL, part)
        if sha256(part) != ECJ_SHA256:
            print("[FAIL] ecj 校验和不匹配（下载被篡改或版本漂移）")
            part.unlink(missing_ok=True)
            return None
        part.replace(dest)
    except Exception as exc:  # noqa: BLE001
        print(f"[FAIL] ecj 下载失败：{exc}")
        part.unlink(missing_ok=True)
        return None
    return dest


def run_ecj(jar: Path, targets: list[str], extra: list[str] | None = None) -> tuple[int, str]:
    cp = str(STUBS)
    cmd = [
        "java", "-jar", str(jar),
        "-source", "1.8", "-target", "1.8",
        "-warn:none", "-proceedOnError", "-nowarn",
        "-cp", cp, "-sourcepath", str(STUBS),
        "-d", tempfile.mkdtemp(prefix="ecj-"),
        *targets,
    ]
    proc = subprocess.run(cmd, capture_output=True, text=True, cwd=ROOT)
    return proc.returncode, proc.stdout + proc.stderr


def parse_errors(output: str) -> list[tuple[str, int, str]]:
    """返回 [(文件, 行号, 消息)]。"""
    errors = []
    for block in re.split(r"-{5,}", output):
        m = re.search(r"\d+\.\s+ERROR in (.*?) \(at line (\d+)\)", block)
        if not m:
            continue
        lines = block.splitlines()
        msg_lines = []
        caret_seen = False
        for line in lines:
            if line.strip().startswith("^"):
                caret_seen = True
                continue
            if caret_seen and not line.startswith("\t"):
                msg_lines.append(line.strip())
            elif caret_seen and line.startswith("\t"):
                msg_lines.append(line.strip())
        msg = " ".join(x for x in msg_lines if x)
        errors.append((m.group(1), int(m.group(2)), msg))
    return errors


def strip_literals(src: str) -> str:
    src = re.sub(r"/\*.*?\*/", "", src, flags=re.S)
    src = re.sub(r"//[^\n]*", "", src)
    src = re.sub(r'"(?:\\.|[^"\\])*"', '""', src)
    src = re.sub(r"'(?:\\.|[^'\\])*'", "''", src)
    return src


def balanced(src: str) -> tuple[bool, str]:
    pairs = {")": "(", "]": "[", "}": "{"}
    stack = []
    for ch in strip_literals(src):
        if ch in "([{":
            stack.append(ch)
        elif ch in ")]}":
            if not stack or stack[-1] != pairs[ch]:
                return False, f"多余的 {ch}"
            stack.pop()
    if stack:
        return False, f"未闭合 {''.join(stack[-3:])}"
    return True, ""


def main() -> int:
    rep = Report("check_java")
    jar = resolve_ecj()
    # 拿不到 ecj 时记为失败（不能假通过），但不依赖编译器的检查照常执行
    rep.check(jar is not None, "ecj 可用", "" if jar else "编译检查未执行")

    r3 = RECOVERED / "c" / "c" / "a" / "r3.java"
    if jar is None:
        pass
    elif r3.is_file():
        rc, out = run_ecj(jar, [str(r3.relative_to(ROOT))])
        errs = parse_errors(out)
        rep.check(rc == 0 and not errs, "r3 真编译（ecj + 类桩）0 error", "" if not errs else f"{len(errs)} 个错误，首个：{errs[0][2][:80]}")
    else:
        rep.check(False, "r3.java 存在", "缺失")

    ca = RECOVERED / "com" / "didjdk" / "adbhelper" / "ConnectActivity.java"
    if jar is None:
        pass
    elif ca.is_file():
        rc, out = run_ecj(jar, [str(ca.relative_to(ROOT))])
        errs = parse_errors(out)
        syntax = [e for e in errs if e[2].startswith(SYNTAX_ERRORS) or any(p in e[2] for p in SYNTAX_ERRORS)]
        rep.check(not syntax, "ConnectActivity 无语法错（符号解析错不计）", "" if not syntax else f"{len(syntax)} 处，首个 L{syntax[0][1]}: {syntax[0][2][:80]}")
        rep.note(f"ConnectActivity 符号解析错 {len(errs) - len(syntax)} 处（无平台 jar，属预期）")

        src = ca.read_text(errors="ignore")
        ok, why = balanced(src)
        rep.check(ok, "ConnectActivity 括号配平", "" if ok else why)
    else:
        rep.check(False, "ConnectActivity.java 存在", "缺失")

    # 语义锚点：按文件查。ConnectActivity 的 native 实现被拆到 ConnectImpl.java 之后，
    # 锚点也要跟着走，否则检查会一直对着空文件报 5 项缺失。
    for rel, anchors in ANCHORS.items():
        path = RECOVERED / rel
        if not path.is_file():
            rep.check(False, f"锚点文件存在 {rel}", "缺失")
            continue
        text = path.read_text(errors="ignore")
        for label, pattern in anchors:
            rep.check(bool(re.search(pattern, text)), f"锚点保留：{label}（{path.name}）")

    # 解密密钥回归：密文由原发行版生成，密钥只能是原应用 ID 的前 16 字节。
    # 曾经为了「包名短于 16 位不越界」改成按 getPackageName() 派生长度、补零，
    # 结果改名成 adb.tool 后所有密文全成乱码：adb 拷不出来、shell 里跑乱码命令，
    # 启动页永远停在「启动adb服务...」。这条断言盯住它别再回去。
    za = RECOVERED / "c" / "c" / "a" / "z3" / "a.java"
    if za.is_file():
        text = za.read_text(errors="ignore")
        expected = ORIGINAL_APP_ID[:16]
        rep.check(f'"{expected}"' in text, f"解密密钥固定为原应用 ID 前 16 字节（{expected}）")
        code = re.sub(r"/\*.*?\*/", "", text, flags=re.S)
        code = "\n".join(line.split("//")[0] for line in code.splitlines())
        rep.check("getPackageName()" not in code, "解密密钥不再从当前包名派生")
    else:
        rep.check(False, "z3/a.java 存在", "缺失")

    for f in sorted(RECOVERED.rglob("*.java")):
        ok, why = balanced(f.read_text(errors="ignore"))
        if not ok:
            rep.check(False, f"括号配平 {f.relative_to(ROOT)}", why)

    return rep.finish()


if __name__ == "__main__":
    sys.exit(main())
