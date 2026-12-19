#!/data/data/com.termux/files/usr/bin/bash
set -u
LOG="$HOME/neutron-session.log"
if ! pgrep -f 'termux-x11.*:0' >/dev/null 2>&1; then
  nohup termux-x11 :0 -ac >>"$LOG" 2>&1 &
  sleep 2
fi
nohup proot-distro login debian --shared-tmp -- bash -lc 'export DISPLAY=:0; if pgrep -x xfce4-session >/dev/null 2>&1; then exit 0; fi; dbus-run-session -- startxfce4' >>"$LOG" 2>&1 &
echo "NEUTRON start requested. Log: $LOG"
