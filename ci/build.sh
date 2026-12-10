#!/usr/bin/env bash
# CI 构建入口（与根目录 build.sh 的区别：依赖固定校验和、签名密钥可来自 secret、产出可核对的哈希）
#
# 环境变量：
#   APKTOOL_JAR       复用已有 jar（不校验）
#   APKTOOL_VERSION   默认 2.11.1
#   APKTOOL_SHA256    默认见下，下载后强校验
#   SIGN              debug(默认) | release | none
#   KEYSTORE_FILE     release 时的 keystore 路径
#   KEYSTORE_PASSWORD / KEY_ALIAS / KEY_PASSWORD
#   ANDROID_HOME      build-tools 目录来源（apksigner/zipalign）
set -euo pipefail
cd "$(dirname "$0")/.."
ROOT="$PWD"

APKTOOL_VERSION="${APKTOOL_VERSION:-2.11.1}"
APKTOOL_SHA256="${APKTOOL_SHA256:-56d59c524fc764263ba8d345754d8daf55b1887818b15cd3b594f555d249e2db}"
SIGN="${SIGN:-debug}"

VERSION=$(awk '/^versionInfo:/{f=1} f&&/^[[:space:]]+versionName:/{print $2; exit}' project/apktool.yml)
VERSION_CODE=$(awk '/^versionInfo:/{f=1} f&&/^[[:space:]]+versionCode:/{print $2; exit}' project/apktool.yml)
[[ -n "$VERSION" ]] || { echo "[x] 读不到 apktool.yml 的 versionName"; exit 1; }

# 本脚本产出的是「带原生库」的对照包；仓库里不放 .so，所以纯源码树上它必然缺库。
# 这种包能编译、能安装，但一调到 native 就崩——直接拒绝，指向无 so 构建。
if [[ -z "$(ls project/lib/*/libadbhelper.so 2>/dev/null)" ]]; then
  echo "[x] project/lib 下没有 libadbhelper.so：本脚本产出的是带原生库的对照包"
  echo "    纯源码树请用：bash ci/build-noso.sh（不需要任何 .so 或预置 APK）"
  exit 1
fi

OUT="build"
UNSIGNED="$OUT/adbhelper-$VERSION-unsigned.apk"
ALIGNED="$OUT/adbhelper-$VERSION-aligned.apk"
SIGNED="$OUT/adbhelper-$VERSION-signed.apk"
mkdir -p "$OUT" ci/tools

command -v java >/dev/null || { echo "[x] 需要 JDK"; exit 1; }
java -version 2>&1 | head -1

# ---------- 1. apktool（固定版本 + 校验和） ----------
JAR="${APKTOOL_JAR:-ci/tools/apktool.jar}"
if [[ ! -f "$JAR" ]]; then
  echo "[*] 下载 apktool $APKTOOL_VERSION"
  curl -fsSL -o "$JAR" \
    "https://github.com/iBotPeaches/Apktool/releases/download/v$APKTOOL_VERSION/apktool_$APKTOOL_VERSION.jar"
fi
if [[ -z "${APKTOOL_JAR:-}" ]]; then
  echo "$APKTOOL_SHA256  $JAR" | sha256sum -c - >/dev/null || { echo "[x] apktool 校验和不匹配"; exit 1; }
  echo "[+] apktool 校验和通过"
fi

# ---------- 2. 回编译 ----------
echo "[*] apktool b project  (versionCode=$VERSION_CODE versionName=$VERSION)"
java -Xmx2g -jar "$JAR" b project -o "$UNSIGNED"
[[ -f "$UNSIGNED" ]] || { echo "[x] 构建失败：未产出 $UNSIGNED"; exit 1; }

# ---------- 3. 对齐 + 签名 ----------
SDK="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
find_bt() {  # $1=tool
  if command -v "$1" >/dev/null 2>&1; then command -v "$1"; return 0; fi
  if [[ -n "$SDK" ]]; then
    local p; p=$(ls -d "$SDK"/build-tools/*/"$1" 2>/dev/null | sort -V | tail -1)
    [[ -n "$p" ]] && { echo "$p"; return 0; }
  fi
  return 1
}

if [[ "$SIGN" == "none" ]]; then
  echo "[!] SIGN=none，跳过签名"
else
  APK_IN="$UNSIGNED"
  if ZA=$(find_bt zipalign); then
    "$ZA" -p -f 4 "$UNSIGNED" "$ALIGNED" >/dev/null
    APK_IN="$ALIGNED"
    echo "[+] zipalign 4 字节对齐"
  else
    echo "[!] 无 zipalign，跳过对齐"
  fi

  if [[ "$SIGN" == "release" ]]; then
    : "${KEYSTORE_FILE:?release 签名需要 KEYSTORE_FILE}"
    : "${KEYSTORE_PASSWORD:?release 签名需要 KEYSTORE_PASSWORD}"
    : "${KEY_ALIAS:?release 签名需要 KEY_ALIAS}"
    : "${KEY_PASSWORD:?release 签名需要 KEY_PASSWORD}"
    KS="$KEYSTORE_FILE"; KS_PASS="$KEYSTORE_PASSWORD"; ALIAS="$KEY_ALIAS"; KEY_PASS="$KEY_PASSWORD"
  else
    KS="ci/tools/debug.keystore"; KS_PASS="android"; ALIAS="androiddebugkey"; KEY_PASS="android"
    if [[ ! -f "$KS" ]]; then
      keytool -genkeypair -keystore "$KS" -storepass "$KS_PASS" -keypass "$KEY_PASS" \
        -alias "$ALIAS" -keyalg RSA -keysize 2048 -validity 10000 \
        -dname "CN=Android Debug,O=Android,C=US" >/dev/null 2>&1
      echo "[+] 生成调试密钥"
    fi
  fi

  if AS=$(find_bt apksigner); then
    "$AS" sign --ks "$KS" --ks-pass "pass:$KS_PASS" --key-pass "pass:$KEY_PASS" \
      --ks-key-alias "$ALIAS" --out "$SIGNED" "$APK_IN"
    "$AS" verify "$SIGNED" >/dev/null && echo "[+] apksigner 签名并通过校验"
  elif command -v jarsigner >/dev/null 2>&1; then
    cp "$APK_IN" "$SIGNED"
    jarsigner -keystore "$KS" -storepass "$KS_PASS" -keypass "$KEY_PASS" \
      -sigalg SHA1withRSA -digestalg SHA1 "$SIGNED" "$ALIAS" >/dev/null
    echo "[+] jarsigner v1 签名（无 apksigner）"
  else
    echo "[x] 找不到 apksigner / jarsigner"; exit 1
  fi
fi

# ---------- 4. 汇总 ----------
cd "$OUT"
sha256sum ./*.apk > SHA256SUMS
cd "$ROOT"
echo
echo "[+] 产物："
ls -lh "$OUT"/*.apk | awk '{print "    " $9 "  " $5}'
echo "[+] 哈希：$OUT/SHA256SUMS"
