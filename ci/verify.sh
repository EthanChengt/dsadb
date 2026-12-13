#!/usr/bin/env bash
# 统一校验入口：本地与 CI 跑同一套断言。
#   bash ci/verify.sh                      # 仓库 + Java 门禁
#   bash ci/verify.sh build/xxx-signed.apk # 再加产物校验
set -euo pipefail
cd "$(dirname "$0")/.."

python3 ci/checks/check_repo.py
echo
python3 ci/checks/check_java.py
echo
python3 ci/checks/check_decrypt.py
echo
python3 tools/audit_restored.py

if [[ $# -ge 1 && -n "${1:-}" ]]; then
  echo
  python3 ci/checks/check_apk.py "$1"
  echo
  LINK_ARGS=()
  [[ "$1" == *noso* && -d build/java2smali/smali ]] && LINK_ARGS+=(--expect-smali build/java2smali/smali)
  python3 tools/linkcheck.py "$1" "${LINK_ARGS[@]}"
fi
