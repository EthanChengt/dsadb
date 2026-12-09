#!/usr/bin/env bash
# 下载无 so 构建需要的工具 jar，并校验 sha256。
#
#   bash ci/tools/fetch-tools.sh
#
# apktool.jar 落在 tools/（与其他脚本约定一致），其余落在 ci/tools/。
set -euo pipefail
cd "$(dirname "$0")/.."
ROOT="$PWD"

fetch() { # url path sha256
  local url="$1" path="$2" want="$3"
  mkdir -p "$(dirname "$path")"
  if [[ -f "$path" ]] && [[ "$(sha256sum "$path" | cut -d' ' -f1)" == "$want" ]]; then
    echo "[=] 已存在 $path"
    return 0
  fi
  echo "[*] 下载 $path"
  curl -fsSL --retry 3 -o "$path.part" "$url"
  local got
  got=$(sha256sum "$path.part" | cut -d' ' -f1)
  if [[ "$got" != "$want" ]]; then
    echo "[x] sha256 不匹配: $path（期望 $want，实际 $got）" >&2
    rm -f "$path.part"
    return 1
  fi
  mv "$path.part" "$path"
}

fetch "https://github.com/iBotPeaches/Apktool/releases/download/v2.11.1/apktool_2.11.1.jar" \
      "tools/apktool.jar" \
      "56d59c524fc764263ba8d345754d8daf55b1887818b15cd3b594f555d249e2db"

fetch "https://repo1.maven.org/maven2/org/eclipse/jdt/ecj/3.33.0/ecj-3.33.0.jar" \
      "ci/tools/ecj.jar" \
      "f7686c4960cf70c2ebc5c500a73a8cfc04541b730c18f1c5c21329889b137f45"

fetch "https://maven.google.com/com/android/tools/r8/8.5.35/r8-8.5.35.jar" \
      "ci/tools/r8.jar" \
      "4733945987ee0a840fafc34080b135259e01678412e07212b23f706334290294"

fetch "https://raw.githubusercontent.com/Sable/android-platforms/master/android-28/android.jar" \
      "ci/tools/android.jar" \
      "d20853d289a5161d9cf1c1268d7923076487d4fa68c970b0733e2d5a0ccfc3c5"

fetch "https://maven.google.com/com/android/tools/build/apksig/8.7.3/apksig-8.7.3.jar" \
      "ci/tools/apksig.jar" \
      "c070ed1394629d74641aa0906f60b2ffa1ee77e6366a1f93437f59717b1aeb89"

fetch "https://github.com/baksmali/smali/releases/download/3.0.10/baksmali-3.0.10-fat.jar" \
      "ci/tools/baksmali.jar" \
      "37ae4a41a8886e15c20b8362fa4250f96bbdb55e1a608199ad8b5dff068b588f"

echo "[+] 工具齐备"
