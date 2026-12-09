#!/usr/bin/env bash
# 把 dump 出来的多个 dex（可能重复、可能来自多次 dump）合并成一棵 smali 目录
#
# 用法：./baksmali_all.sh dump/spawn dump/attach -o dump_smali
set -euo pipefail
cd "$(dirname "$0")"

OUT="dump_smali"
DIRS=()
while [[ $# -gt 0 ]]; do
  case "$1" in
    -o) OUT="$2"; shift 2;;
    *) DIRS+=("$1"); shift;;
  esac
done
[[ ${#DIRS[@]} -gt 0 ]] || { echo "用法：$0 <dump目录...> [-o dump_smali]"; exit 1; }

JAR="${BAKSMALI_JAR:-baksmali.jar}"
if [[ ! -f "$JAR" ]]; then
  echo "[*] 下载 baksmali 3.0.10 ..."
  curl -sSL -o "$JAR" https://github.com/baksmali/smali/releases/download/3.0.10/baksmali-3.0.10-fat.jar
fi

TMP=$(mktemp -d)
trap 'rm -rf "$TMP"' EXIT
WORK="$TMP/work"; MERGED="$TMP/merged"
mkdir -p "$WORK" "$MERGED"

# 1. 收集并按内容去重（多次 dump 会产出大量重复 dex）
declare -A SEEN=()
count=0; uniq=0
for d in "${DIRS[@]}"; do
  [[ -d "$d" ]] || { echo "[!] 跳过不存在的目录 $d"; continue; }
  while IFS= read -r -d '' f; do
    count=$((count+1))
    h=$(md5sum "$f" | awk '{print $1}')
    [[ -n "${SEEN[$h]:-}" ]] && continue
    SEEN[$h]=1; uniq=$((uniq+1))
    cp "$f" "$WORK/$uniq.dex"
  done < <(find "$d" -type f -name "*.dex" -print0)
done
echo "[*] 共找到 $count 个 dex，去重后 $uniq 个"

# 2. 逐个反编译，按「已有文件保留、新文件补入」合并
i=0
for f in "$WORK"/*.dex; do
  i=$((i+1))
  one="$TMP/one$i"
  if ! java -jar "$JAR" d "$f" -o "$one" >/dev/null 2>&1; then
    echo "[!] 第 $i 个 dex 反编译失败（可能头部损坏，先用 MT 管理器/tools 修复）：$f"
    continue
  fi
  # 同名类只保留第一个有方法体的版本
  while IFS= read -r -d '' s; do
    rel="${s#$one/}"
    dst="$MERGED/$rel"
    if [[ ! -f "$dst" ]]; then
      mkdir -p "$(dirname "$dst")"; cp "$s" "$dst"
    elif ! grep -q " native " "$s" && grep -q " native " "$dst"; then
      cp "$s" "$dst"   # 用有方法体的版本覆盖只有 native 声明的版本
    fi
  done < <(find "$one" -name "*.smali" -print0)
done

rm -rf "$OUT"; mv "$MERGED" "$OUT"
echo "[+] smali 输出：$OUT（$(find "$OUT" -name '*.smali' | wc -l) 个类）"
echo "    下一步：python3 recover.py --project project --dump $OUT"
