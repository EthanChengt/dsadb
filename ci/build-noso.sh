#!/usr/bin/env bash
# 无 so 变体：删掉所有 .so，把已还原的 Java 实现编译后注入，其余 native 补占位。
#
#   bash ci/build-noso.sh
#
# 流程：java2smali（ecj -> d8 -> baksmali）-> make_noso（注入真实实现 + 补占位 + 删 so）
#      -> apktool b -> zipalign -> apksig 签名 -> 校验 -> 自检
set -euo pipefail
cd "$(dirname "$0")/.."
ROOT="$PWD"

JAR="${APKTOOL_JAR:-ci/tools/apktool.jar}"
[[ -f "$JAR" ]] || JAR="tools/apktool.jar"
[[ -f "$JAR" ]] || { echo "[x] 缺少 apktool jar"; exit 1; }

VERSION=$(awk '/^versionInfo:/{f=1} f&&/^[[:space:]]+versionName:/{print $2; exit}' project/apktool.yml)
OUT="build-noso"

echo "[*] 还原代码 -> smali"
SRCS=()
while IFS= read -r line; do
  line="${line%%#*}"; line="$(echo "$line" | tr -d '[:space:]')"
  [[ -z "$line" ]] && continue
  [[ -f "java-recovered/$line.java" ]] || { echo "[x] 清单里的类不存在: $line"; exit 1; }
  SRCS+=("java-recovered/$line.java")
done < ci/noso-classes.txt
[[ ${#SRCS[@]} -gt 0 ]] || { echo "[x] ci/noso-classes.txt 为空"; exit 1; }
echo "    待注入 ${#SRCS[@]} 个类: ${SRCS[*]##*/}"

STUBS=ci/tools/app-stubs.jar
echo "[*] 生成桩 classpath（ecj 需要看到 App 自己的类与 androidx 才能解析继承链）"
python3 tools/gen_stub_jar.py --out "$STUBS"

python3 tools/java2smali.py --src "${SRCS[@]}" --out build/java2smali --cp-jar "$STUBS"

echo "[*] 生成无 so 工程（注入真实实现 + 其余补占位）"
python3 tools/make_noso.py --merge-smali build/java2smali/smali

echo "[*] 回编译"
mkdir -p "$OUT/out"
java -Xmx2g -jar "$JAR" b "$OUT/project" -o "$OUT/out/app-unsigned.apk"

echo "[*] 对齐"
python3 tools/zipalign.py "$OUT/out/app-unsigned.apk" "$OUT/out/app-aligned.apk" --align 4

echo "[*] 签名"
# SIGN=debug（默认，自动生成调试证书）| release（密钥来自环境变量 / CI secret）
SIGN="${SIGN:-debug}"
if [[ "$SIGN" == "release" ]]; then
  : "${KEYSTORE_FILE:?release 签名需要 KEYSTORE_FILE}"
  : "${KEYSTORE_PASSWORD:?release 签名需要 KEYSTORE_PASSWORD}"
  : "${KEY_ALIAS:?release 签名需要 KEY_ALIAS}"
  : "${KEY_PASSWORD:?release 签名需要 KEY_PASSWORD}"
  [[ -f "$KEYSTORE_FILE" ]] || { echo "[x] keystore 不存在: $KEYSTORE_FILE"; exit 1; }
  KS="$KEYSTORE_FILE"; KS_PASS="$KEYSTORE_PASSWORD"; ALIAS="$KEY_ALIAS"; KEY_PASS="$KEY_PASSWORD"
else
  KS="ci/tools/debug.keystore"; KS_PASS="android"; ALIAS="androiddebugkey"; KEY_PASS="android"
  if [[ ! -f "$KS" ]]; then
    keytool -genkeypair -keystore "$KS" -storepass "$KS_PASS" -keypass "$KEY_PASS" \
      -alias "$ALIAS" -keyalg RSA -keysize 2048 -validity 10000 \
      -dname "CN=Android Debug,O=Android,C=US" >/dev/null 2>&1
  fi
fi
SIGN_CLS="ci/tools/sign"
if [[ ! -f "$SIGN_CLS/Sign.class" ]]; then
  mkdir -p "$SIGN_CLS"
  java -jar ci/tools/ecj.jar -source 8 -target 8 -nowarn -cp ci/tools/apksig.jar \
    -d "$SIGN_CLS" tools/apksign/Sign.java tools/apksign/Verify.java
fi
SIGNED="$OUT/out/adb-tool-$VERSION-noso-signed.apk"
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp ci/tools/apksig.jar:"$SIGN_CLS" Sign \
  "$OUT/out/app-aligned.apk" "$SIGNED" "$KS" "$KS_PASS" "$ALIAS" "$KEY_PASS" 19
java -Dstdout.encoding=UTF-8 -Dstderr.encoding=UTF-8 -cp ci/tools/apksig.jar:"$SIGN_CLS" Verify "$SIGNED" 19

echo "[*] 自检"
python3 - "$SIGNED" <<'PY'
import sys, zipfile
from pathlib import Path

apk = sys.argv[1]
z = zipfile.ZipFile(apk)
names = z.namelist()
libs = [n for n in names if n.startswith("lib/")]
assert not libs, f"仍含原生库: {libs}"
assert "classes.dex" in names, "缺少 classes.dex"

# 注入的类：不能有 native 残留，且方法必须有实际指令
classes = [ln.split("#")[0].strip() for ln in Path("ci/noso-classes.txt").read_text().splitlines()]
classes = [c for c in classes if c]
total_instr = 0
for c in classes:
    p = Path("build-noso/project/smali") / (c + ".smali")
    assert p.is_file(), f"缺少 {p}"
    text = p.read_text(errors="ignore")
    assert " native " not in text, f"{c} 仍有 native 方法"
    body = [ln for ln in text.splitlines()
            if ln.startswith("    ") and not ln.strip().startswith((".", ":", "#"))]
    n = len(body)
    total_instr += n
    # 占位实现的特征：只有 return/const，不调用任何方法、不碰任何字段。
    # 委托类（方法体只有一句 invoke-static）会因为 invoke 计入而不被误判；
    # 原来的「> 50 条指令」对委托写法太严，改成两条更准的判据。
    calls = sum(1 for ln in body
                if "invoke-" in ln or "iget" in ln or "iput" in ln
                or "sget" in ln or "sput" in ln or "new-instance" in ln)
    assert calls >= 1, f"{c} 方法体没有任何调用/字段访问，像是占位实现"
print(f"[+] {apk}: {len(names)} 条目, 无 .so, 注入 {len(classes)} 个类 / {total_instr} 条指令, dex {len(z.read('classes.dex'))} 字节")
PY

echo "[*] 静态链接校验（运行期 NoSuchMethodError 兜底）"
LINK_ARGS=()
[[ -d build/java2smali/smali ]] && LINK_ARGS+=(--expect-smali build/java2smali/smali)
python3 tools/linkcheck.py "$SIGNED" "${LINK_ARGS[@]}"
( cd "$OUT/out" && sha256sum ./*-noso-signed.apk > SHA256SUMS )
echo "[+] 哈希：$OUT/out/SHA256SUMS"
cat "$OUT/out/SHA256SUMS"
ls -lh "$SIGNED"
