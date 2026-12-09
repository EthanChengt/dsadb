#!/usr/bin/env bash
# 收尾：确认 native 已全部回填 -> 删除 lib/ -> 回编译
#
# 用法：./finalize.sh [project目录]     默认 ../project
set -euo pipefail
cd "$(dirname "$0")"

PROJECT="${1:-../project}"
[[ -d "$PROJECT/smali" ]] || { echo "[x] 找不到 $PROJECT/smali"; exit 1; }

echo "[*] 检查残留 native 方法 ..."
REMAIN=$(grep -rhE '^[[:space:]]*\.method.* native ' "$PROJECT/smali" | wc -l || true)
if [[ "$REMAIN" -ne 0 ]]; then
  echo "[x] 工程里还有 $REMAIN 个 native 方法没有方法体，现在删 so 会直接崩："
  grep -rlE '^[[:space:]]*\.method.* native ' "$PROJECT/smali" | sed 's|^|    |' | head -20
  echo ""
  echo "    先补齐 dump：遍历 App 各页面触发解密，或换 Youpk / FART 主动调用，然后重跑 recover.py。"
  echo "    覆盖率到 100% 再执行本脚本。"
  exit 1
fi
echo "[+] native 方法已全部回填"

if [[ -d "$PROJECT/lib" ]]; then
  echo "[*] 删除原生库目录 $PROJECT/lib"
  rm -rf "$PROJECT/lib"
fi

# 可选：清掉 MyApplication 里的 loadLibrary 调用（lib 已删，留着也只会打印一行 UnsatisfiedLinkError）
APP_SMALI="$PROJECT/smali/com/didjdk/adbhelper/MyApplication.smali"
if [[ -f "$APP_SMALI" ]] && grep -q 'loadLibrary' "$APP_SMALI"; then
  echo "[!] 提示：$APP_SMALI 里仍有 System.loadLibrary(\"adbhelper\")，已被 try/catch 包住，不影响运行；想干净可以手动删掉那几行。"
fi

# 回编译
APKTOOL=(apktool)
if [[ -n "${APKTOOL_JAR:-}" ]]; then
  APKTOOL=(java -Xmx2g -jar "$APKTOOL_JAR")
elif ! command -v apktool >/dev/null 2>&1; then
  if [[ ! -f apktool.jar ]]; then
    echo "[*] 下载 apktool ..."
    curl -sSL -o apktool.jar https://github.com/iBotPeaches/Apktool/releases/download/v2.11.1/apktool_2.11.1.jar
  fi
  APKTOOL=(java -Xmx2g -jar apktool.jar)
fi

mkdir -p build
OUT="build/adbhelper-1.2.9-no-so.apk"
echo "[*] 回编译 ..."
"${APKTOOL[@]}" b "$PROJECT" -o "$OUT"
echo "[+] 产物：$OUT"
echo "    签名：apksigner sign --ks tools/debug.keystore --ks-pass pass:android --key-pass pass:android --out build/adbhelper-1.2.9-no-so-signed.apk $OUT"
echo "    或用 MT 管理器 / uber-apk-signer 直接签。"
