#!/usr/bin/env python3
"""解密链路的运行期自测（不是读源码猜，是真编译真跑）。

背景：应用 ID 从 com.didjdk.adbhelper 改成 adb.tool 之后，z3/a 里的
`getPackageName().substring(0, 16)` 派生出的 AES 密钥就换了，密文全解成乱码：
assets 里的 adb 拷不出来、shell 里跑的是乱码命令，启动页永远停在「启动adb服务...」。
这个脚本把 java-recovered 里的 z3/a.java 原样编译，配上 android.util.Base64 的最小桩，
在本机 JVM 上解几条已知密文，明文必须逐字对上。

跑法：python3 ci/checks/check_decrypt.py
"""

import re
import subprocess
import sys
import tempfile
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))
from _common import ROOT, Report  # noqa: E402

RECOVERED = ROOT / "java-recovered"
STUBS = ROOT / "ci" / "java-stubs"

# 密文 -> 明文。前两条是启动链路里最关键的：adb 路径与 start-server 成功标志。
CASES = [
    ("t2SV", "adb"),
    ("t2SV2A==", "adb "),
    ("vWmblK95ta6aeVpz", "kill-server;"),
    ("pXSWivYno7meak06w/iGHIc+", "start-server;echo "),
    ("smGSle1k8K+YfVo8nfnFBxmzfTu80w2Tq23Z", "daemon started successfully"),
    ("smWBkeFvo/zBcBMtm/WKVA==", "devices -l;echo "),
]

BASE64_STUB = """
package android.util;

public class Base64 {
    public static byte[] decode(String s, int flags) {
        return java.util.Base64.getDecoder().decode(s);
    }
}
"""

PROBE = """
public class DecryptProbe {
    public static void main(String[] args) throws Exception {
        c.c.a.z3.a dec = new c.c.a.z3.a(2);                    // 2 = Cipher.DECRYPT_MODE
        dec.a = javax.crypto.Cipher.getInstance("AES/CFB/NoPadding");
        dec.b(null);
        for (String s : args) {
            System.out.println(s + "\\t" + dec.a(s));
        }
    }
}
"""


def ecj(jar: Path, out: Path, sources: list[Path]) -> tuple[int, str]:
    cmd = [
        "java", "-jar", str(jar),
        "-source", "1.8", "-target", "1.8", "-nowarn", "-proceedOnError",
        "-cp", str(STUBS), "-sourcepath", str(STUBS),
        "-d", str(out), *[str(p) for p in sources],
    ]
    proc = subprocess.run(cmd, capture_output=True, text=True, cwd=ROOT)
    return proc.returncode, proc.stdout + proc.stderr


def main() -> int:
    rep = Report("check_decrypt")

    jar = ROOT / "ci" / "tools" / "ecj.jar"
    if not jar.is_file():
        rep.note("缺少 ci/tools/ecj.jar，跳过运行期解密自测（先跑 bash ci/fetch-tools.sh）")
        return rep.finish()

    target = RECOVERED / "c" / "c" / "a" / "z3" / "a.java"
    if not target.is_file():
        rep.check(False, "z3/a.java 存在", "缺失")
        return rep.finish()

    with tempfile.TemporaryDirectory(prefix="decrypt-") as tmp:
        tmpdir = Path(tmp)
        stub = tmpdir / "stub"
        (stub / "android" / "util").mkdir(parents=True)
        (stub / "android" / "util" / "Base64.java").write_text(BASE64_STUB)
        probe = tmpdir / "DecryptProbe.java"
        probe.write_text(PROBE)

        out = tmpdir / "classes"
        out.mkdir()
        rc, log = ecj(jar, out, [target, stub / "android" / "util" / "Base64.java", probe])
        if rc != 0 or not (out / "DecryptProbe.class").is_file():
            rep.check(False, "解密自测用例编译通过", (log.strip().splitlines() or ["未知错误"])[-1][:160])
            return rep.finish()
        rep.check(True, "解密自测用例编译通过")

        cmd = ["java", "-cp", f"{out}:{STUBS}", "DecryptProbe", *[c for c, _ in CASES]]
        proc = subprocess.run(cmd, capture_output=True, text=True, cwd=ROOT)
        if proc.returncode != 0:
            rep.check(False, "解密自测可执行", (proc.stderr.strip().splitlines() or ["崩溃"])[-1][:160])
            return rep.finish()

        got = {}
        for line in proc.stdout.splitlines():
            if "\t" in line:
                k, v = line.split("\t", 1)
                got[k] = v

        for cipher, expect in CASES:
            actual = got.get(cipher)
            ok = actual == expect
            rep.check(ok, f"解密 {cipher[:18]}… -> {expect!r}",
                      "" if ok else f"得到 {actual!r}")

    return rep.finish()


if __name__ == "__main__":
    sys.exit(main())
