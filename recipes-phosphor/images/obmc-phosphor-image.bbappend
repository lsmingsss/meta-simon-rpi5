# Simon RPI5: Add debug & development tools to the OpenBMC image.
#
# The packagegroup-simon-debug brings in:
#   - packagegroup-obmc-phosphor-debugtools (strace/ethtool/tcpdump/...)
#   - gdbserver, ltrace, python3, curl, wget, socat, nmap, iproute2
#   - i2c-tools, libgpiod-tools, procps, htop, lsof, sysstat
#   - vim, less, rsync, lrzsz, file, pciutils, usbutils, jq

IMAGE_INSTALL:append = " packagegroup-simon-debug"
