# NEUTRON OS MOBILE

Android controller for an existing Termux + Debian 13 + Termux:X11 Neutron XFCE setup.

Features: start, stop, restart, status, open Termux:X11, open Termux, launch Google in the Android browser, and open the Android file picker.

The desktop is displayed by the separate Termux:X11 app. This first APK does not embed the X11 screen and does not yet implement touch-to-mouse injection.

## Requirements
- Android 8 or newer.
- Termux and Termux:X11 installed from compatible sources.
- Debian installed with proot-distro, with XFCE and dbus-x11 installed.

## Setup in Termux
Copy the four scripts from termux-setup into Termux home, then run:

    mkdir -p ~/.neutron-control
    cp start.sh stop.sh restart.sh status.sh ~/.neutron-control/
    chmod 700 ~/.neutron-control/*.sh
    mkdir -p ~/.termux
    grep -q '^allow-external-apps=true' ~/.termux/termux.properties 2>/dev/null || echo 'allow-external-apps=true' >> ~/.termux/termux.properties

Restart Termux. Grant NEUTRON OS the Termux RUN_COMMAND permission if Android requests it.

Android may still stop background processes under memory pressure. Unrestricted battery usage can reduce interruptions but cannot guarantee permanent uptime.

## Build
GitHub Actions builds a debug APK on every push to main. Open Actions, select the latest successful Build NEUTRON OS APK run, and download the NEUTRON-OS-Mobile-debug-apk artifact.
