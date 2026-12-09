#!/usr/bin/env bash
# 设备端脱壳脚本（两阶段 dump）
#
# 前提：ARM 真机已 root（Magisk），PC 已装 adb / frida / frida-dexdump，frida-server 已按同版本部署并运行
#
# 用法：
#   PKG=com.didjdk.adbhelper ./dump_device.sh spawn     # 阶段一：冷启动 dump
#   # 然后手动把 App 各页面点一遍，再执行：
#   PKG=com.didjdk.adbhelper ./dump_device.sh attach    # 阶段二：运行中 dump
#   HOST=127.0.0.1:1234 ./dump_device.sh spawn          # 走自定义端口（改过 frida-server 监听时）
set -euo pipefail

PKG="${PKG:-com.didjdk.adbhelper}"
OUT="${OUT:-dump}"
HOST="${HOST:-}"
MODE="${1:-spawn}"
DEXDUMP="${DEXDUMP:-frida-dexdump}"

FRIDA_ARGS=()
[[ -n "$HOST" ]] && FRIDA_ARGS=(-H "$HOST")

command -v adb >/dev/null || { echo "[x] 没有 adb"; exit 1; }
command -v "$DEXDUMP" >/dev/null || { echo "[x] 没有 frida-dexdump：pip install frida-dexdump"; exit 1; }

DEVICE=$(adb devices | awk 'NR>1 && $2=="device"{print $1; exit}')
[[ -n "$DEVICE" ]] || { echo "[x] 没有已授权的设备"; exit 1; }
echo "[*] 设备：$DEVICE"

echo "[*] 关闭 JIT / AOT，保证 dump 到的是字节码而不是编译产物"
adb -s "$DEVICE" shell su -c 'setprop dalvik.vm.usejit false' || true
adb -s "$DEVICE" shell su -c 'setprop dalvik.vm.dex2oat-filter verify' || true
adb -s "$DEVICE" shell su -c 'pm compile --reset '"$PKG" >/dev/null 2>&1 || true

echo "[*] 检查 frida 连通性"
if ! frida-ps "${FRIDA_ARGS[@]}" >/dev/null 2>&1; then
  echo "[x] 连不上 frida-server。检查："
  echo "    1) frida-server 版本与 PC 端 frida 是否一致（frida --version）"
  echo "    2) 是否已 su 启动：/data/local/tmp/fs64 -l 127.0.0.1:1234 &"
  echo "    3) 是否已转发端口：adb forward tcp:1234 tcp:1234"
  exit 1
fi

mkdir -p "$OUT"

case "$MODE" in
  spawn)
    echo "[*] 阶段一：冷启动 dump（会重启 App）"
    "$DEXDUMP" "${FRIDA_ARGS[@]}" -f "$PKG" -d -o "$OUT/spawn" --sleep 10
    echo ""
    echo "[+] 完成。接下来手动遍历 App：连接页 → 主界面各 Tab → 终端 → 文件管理 → 应用管理"
    echo "    → 投屏 → Fastboot → 设置 → 解锁页，每个页面停留 2~3 秒，尽量触发一次点击/刷新"
    echo "    然后执行：PKG=$PKG ./dump_device.sh attach"
    ;;
  attach)
    echo "[*] 阶段二：前台运行中 dump（请保持 App 在前台）"
    "$DEXDUMP" "${FRIDA_ARGS[@]}" -FU -d -o "$OUT/attach" --sleep 5
    echo ""
    echo "[+] 完成。两个阶段的 dex 合并去重后一起送 baksmali："
    echo "    ./baksmali_all.sh $OUT/spawn $OUT/attach"
    ;;
  *)
    echo "用法：$0 [spawn|attach]"; exit 1;;
esac
