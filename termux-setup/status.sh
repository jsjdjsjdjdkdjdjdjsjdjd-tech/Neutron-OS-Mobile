#!/data/data/com.termux/files/usr/bin/bash
echo "=== NEUTRON STATUS ==="
pgrep -af 'termux-x11|xfce4-session|xfwm4|xfce4-panel|xfdesktop' || true
echo "=== MEMORY ==="
free -h 2>/dev/null || true
echo "=== LOG === $HOME/neutron-session.log"
