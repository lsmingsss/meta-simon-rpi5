SUMMARY = "Simon RPI5 OpenBMC - Debug & Development Tools"
DESCRIPTION = "A curated set of debugging and diagnostic tools for \
OpenBMC development on Raspberry Pi 5."
LICENSE = "MIT"
PR = "r1"

inherit packagegroup

# ---------------------------------------------------------------------------
# Core debug packagegroup from meta-phosphor (strace, ethtool, tcpdump ...)
# ---------------------------------------------------------------------------
RDEPENDS:${PN} = " \
    packagegroup-obmc-phosphor-debugtools \
    \
    bash \
    \
    gdbserver \
    strace \
    ltrace \
    \
    python3 \
    python3-modules \
    \
    curl \
    wget \
    socat \
    nmap \
    iproute2 \
    iproute2-ss \
    iproute2-tc \
    bridge-utils \
    \
    i2c-tools \
    libgpiod-tools \
    \
    procps \
    htop \
    lsof \
    sysstat \
    \
    vim \
    less \
    \
    rsync \
    lrzsz \
    \
    file \
    pciutils \
    usbutils \
    \
    jq \
    "

# valgrind: AArch64 (Pi 5) 支持，ARM32 的部分旧架构不支持
RDEPENDS:${PN}:remove:armv5 = "valgrind"
RDEPENDS:${PN}:remove:armv6 = "valgrind"
