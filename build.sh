#!/usr/bin/env bash
# 一键回编译：project/  ->  build/adbhelper-1.2.9-signed.apk
#
# 依赖：JDK（必需）、apktool（缺失会自动下载）、zipalign/apksigner（可选，来自 Android SDK build-tools）
#
# 用法：
#   ./build.sh                  # 回编译 + 自动签名
#   ./build.sh -u               # 只回编译，不签名
#   APKTOOL_JAR=/path/apktool.jar ./build.sh
set -euo pipefail
cd "$(dirname "$0")"

OUT_DIR="build"
UNSIGNED="$OUT_DIR/adbhelper-1.2.9-unsigned.apk"
ALIGNED="$OUT_DIR/adbhelper-1.2.9-aligned.apk"
SIGNED="$OUT_DIR/adbhelper-1.2.9-signed.apk"

DO_SIGN=1
[[ "${1:-}" == "-u" ]] && DO_SIGN=0

mkdir -p "$OUT_DIR" tools

# ---------- 0. 定位 JDK 工具（JRE 环境里 jarsigner 可能不在 PATH） ----------
JDK_BIN=""
if [[ -n "${JAVA_HOME:-}" && -x "$JAVA_HOME/bin/java" ]]; then
  JDK_BIN="$JAVA_HOME/bin"
elif command -v java >/dev/null 2>&1; then
  JDK_BIN="$(dirname "$(readlink -f "$(command -v java)")")"
fi

find_tool() {  # $1 = 工具名，$2 = 额外搜索目录（可选）
  if command -v "$1" >/dev/null 2>&1; then command -v "$1"; return 0; fi
  if [[ -n "$JDK_BIN" && -x "$JDK_BIN/$1" ]]; then echo "$JDK_BIN/$1"; return 0; fi
  if [[ -n "${2:-}" && -n "$2" ]]; then
    local p
    p=$(ls -d "$2"/build-tools/*/"$1" 2>/dev/null | sort -V | tail -1)
    [[ -n "$p" ]] && { echo "$p"; return 0; }
  fi
  return 1
}

SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"

# ---------- 1. 找 apktool ----------
if [[ -n "${APKTOOL_JAR:-}" ]]; then
  APKTOOL=(java -Xmx2g -jar "$APKTOOL_JAR")
elif command -v apktool >/dev/null 2>&1; then
  APKTOOL=(apktool)
else
  if [[ ! -f tools/apktool.jar ]]; then
    echo "[*] 未找到 apktool，正在下载 2.11.1 ..."
    curl -sSL -o tools/apktool.jar \
      https://github.com/iBotPeaches/Apktool/releases/download/v2.11.1/apktool_2.11.1.jar
  fi
  APKTOOL=(java -Xmx2g -jar tools/apktool.jar)
fi

# ---------- 2. 回编译 ----------
echo "[*] 回编译 project/ ..."
"${APKTOOL[@]}" b project -o "$UNSIGNED"
echo "[+] 产出：$UNSIGNED"

[[ $DO_SIGN -eq 1 ]] || exit 0

# ---------- 3. 对齐（可选） ----------
APK_IN="$UNSIGNED"
if ZA=$(find_tool zipalign "$SDK"); then
  "$ZA" -p -f 4 "$UNSIGNED" "$ALIGNED" >/dev/null
  APK_IN="$ALIGNED"
  echo "[+] 4 字节对齐完成"
else
  echo "[!] 未找到 zipalign，跳过对齐（不影响安装，仅影响加载效率）"
fi

# ---------- 4. 签名 ----------
if AS=$(find_tool apksigner "$SDK"); then
  KS="tools/debug.keystore"
  if [[ ! -f "$KS" ]]; then
    KT=$(find_tool keytool "$SDK") || { echo "[x] 需要 keytool 生成密钥"; exit 1; }
    "$KT" -genkeypair -keystore "$KS" -storepass android -keypass android \
      -alias androiddebugkey -keyalg RSA -keysize 2048 -validity 10000 \
      -dname "CN=Android Debug,O=Android,C=US" >/dev/null 2>&1
  fi
  "$AS" sign --ks "$KS" --ks-pass pass:android --key-pass pass:android --out "$SIGNED" "$APK_IN"
  "$AS" verify "$SIGNED" >/dev/null && echo "[+] apksigner 签名并校验通过"
elif JS=$(find_tool jarsigner "$SDK"); then
  KS="tools/debug.keystore"
  if [[ ! -f "$KS" ]]; then
    KT=$(find_tool keytool "$SDK") || { echo "[x] 需要 keytool 生成密钥"; exit 1; }
    "$KT" -genkeypair -keystore "$KS" -storepass android -keypass android \
      -alias androiddebugkey -keyalg RSA -keysize 2048 -validity 10000 \
      -dname "CN=Android Debug,O=Android,C=US" >/dev/null 2>&1
  fi
  cp "$APK_IN" "$SIGNED"
  "$JS" -keystore "$KS" -storepass android -keypass android \
    -sigalg SHA1withRSA -digestalg SHA1 "$SIGNED" androiddebugkey >/dev/null
  echo "[+] jarsigner v1 签名完成（targetSdk 28 可正常安装）"
else
  echo ""
  echo "[!] 没找到 apksigner / jarsigner，跳过签名。"
  echo "    产物：$APK_IN（未签名，无法直接安装）"
  echo "    任选一种方式签名："
  echo "      1) 装 Android SDK build-tools，然后：apksigner sign --ks tools/debug.keystore \\"
  echo "         --ks-pass pass:android --key-pass pass:android --out $SIGNED $APK_IN"
  echo "      2) 装完整 JDK（含 jarsigner）后重跑 ./build.sh"
  echo "      3) 用 MT 管理器 / uber-apk-signer 直接签这个 apk"
  exit 0
fi

echo ""
echo "完成：$SIGNED"
echo "安装：adb install -r $SIGNED"
