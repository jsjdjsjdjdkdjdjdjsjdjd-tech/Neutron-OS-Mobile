#!/data/data/com.termux/files/usr/bin/bash
LOG="$HOME/neutron-session.log"
proot-distro login debian --shared-tmp -- bash -lc 'pkill -TERM -x xfce4-session 2>/dev/null || true; pkill -TERM -x xfwm4 2>/dev/null || true; pkill -TERM -x xfce4-panel 2>/dev/null || true; pkill -TERM -x xfdesktop 2>/dev/null || true' >>"$LOG" 2>&1
pkill -TERM -f 'termux-x11.*:0' 2>/dev/null || true
echo "NEUTRON stop requested."
