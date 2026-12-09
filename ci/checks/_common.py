"""CI 检查共用工具：只依赖标准库，可在 GitHub runner 与本地沙箱同样运行。"""

import re
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]

_METHOD_RE = re.compile(r"^\.method\s+(.+?)\s+native\s+([\w$<>]+)\(([^)]*)\)(\S+)\s*$")


def jni_mangle(name: str) -> str:
    """JNI 名称改写：_ -> _1, / -> _, $ -> _00024。"""
    return name.replace("_", "_1").replace("/", "_").replace("$", "_00024")


def native_methods(smali_dir: Path | None = None) -> list[dict]:
    """扫描 smali，返回所有 native 方法声明。"""
    smali_dir = Path(smali_dir or ROOT / "project" / "smali")
    found = []
    for f in sorted(smali_dir.rglob("*.smali")):
        cls = None
        for raw in f.read_text(errors="ignore").splitlines():
            line = raw.strip()
            if line.startswith(".class"):
                m = re.search(r"L([\w/$]+);", line)
                cls = m.group(1) if m else None
                continue
            m = _METHOD_RE.match(line)
            if m and cls:
                name = m.group(2)
                found.append(
                    {
                        "class": cls,
                        "name": name,
                        "desc": f"({m.group(3)}){m.group(4)}",
                        "jni": f"Java_{jni_mangle(cls)}_{jni_mangle(name)}",
                        "file": str(f.relative_to(ROOT)),
                    }
                )
    return found


def read_apktool_yml(path: Path | None = None) -> dict:
    """够用的 apktool.yml 读取（只有一层嵌套，不引第三方 yaml）。"""
    p = Path(path or ROOT / "project" / "apktool.yml")
    data: dict = {}
    section = None
    for raw in p.read_text().splitlines():
        if not raw.strip() or raw.lstrip().startswith("#"):
            continue
        indent = len(raw) - len(raw.lstrip())
        if ":" not in raw:
            continue
        key, value = raw.strip().split(":", 1)
        key, value = key.strip(), value.strip().strip("'\"")
        if indent == 0:
            if value:
                data[key] = value
                section = None
            else:
                section = key
                data.setdefault(key, {})
        elif section and value:
            data[section][key] = value
    return data


class Report:
    """统一的结果收集与退出码。"""

    def __init__(self, title: str):
        self.title = title
        self.failures: list[str] = []
        self.notes: list[str] = []

    def check(self, ok: bool, name: str, detail: str = "") -> bool:
        mark = "PASS" if ok else "FAIL"
        print(f"[{mark}] {name}" + (f" — {detail}" if detail else ""))
        if not ok:
            self.failures.append(f"{name}: {detail}" if detail else name)
        return ok

    def note(self, text: str) -> None:
        print(f"[NOTE] {text}")
        self.notes.append(text)

    def finish(self) -> int:
        print()
        if self.failures:
            print(f"{self.title}: {len(self.failures)} 项不通过")
            for f in self.failures:
                print(f"  - {f}")
            return 1
        print(f"{self.title}: 全部通过")
        return 0
