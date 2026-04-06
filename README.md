# meta-simon-rpi5

OpenBMC BSP layer for Raspberry Pi 5, based on the Phosphor OpenBMC stack.

## Layer Structure

```
meta-simon-rpi5/
├── conf/
│   ├── layer.conf                          # BitBake layer registration
│   ├── machine/
│   │   └── simon-rpi5.conf                 # Machine definition (RPi5 + OpenBMC fixes)
│   └── templates/default/
│       ├── bblayers.conf.sample            # Layer list template
│       ├── local.conf.sample               # Build config template
│       └── conf-notes.txt
├── recipes-kernel/linux/
│   └── linux-raspberrypi_%.bbappend        # COMPATIBLE_MACHINE for custom MACHINE name
├── recipes-bsp/rpi-eeprom/
│   └── rpi-eeprom_git.bbappend             # EEPROM tools: upstream only lists raspberrypi5
├── recipes-phosphor/                       # (your image / app bbappend files)
└── README.md
```

## Design Rationale

This layer follows the same pattern as `meta-evb/meta-evb-ast2600` in the OpenBMC
repository: hardware + OpenBMC compatibility settings are consolidated in
`conf/machine/simon-rpi5.conf`, keeping `local.conf` minimal.

Key issues solved in `simon-rpi5.conf`:
- `KERNEL_IMAGETYPE = "Image"` — overrides `zImage` default from `obmc-bsp-common.inc`
- `IMAGE_FSTYPES = "wic.bz2 wic.bmap"` — removes `mtd-static*` (SPI NOR flash) images
- `INITRAMFS_IMAGE = ""` — disables ASPEED/IBM eMMC initramfs
- `include obmc-evb-common.inc` — marks board as a Phosphor EVB
- `KBUILD_DEFCONFIG:simon-rpi5` — linux-yocto has no `simon-rpi5` BSP in yocto-kernel-cache; same as upstream `raspberrypi5` (`bcm2712_defconfig`)
- `CYFMAC43455_SDIO_FIRMWARE:simon-rpi5 = "standard"` — Pi 5 Wi‑Fi needs non-minimal 43455 firmware (upstream only sets this for `MACHINE=raspberrypi5`)

Recipes that list machines **by name** (not `^rpi$`) may need a `.bbappend` in this layer — e.g. `rpi-eeprom` only allowed `raspberrypi4|…|raspberrypi5`, so we append `simon-rpi5`.

## Dependencies

- `meta` (OE-core)
- `meta-openembedded`: meta-oe, meta-networking, meta-python
- `meta-phosphor`
- `meta-raspberrypi`

## Quick Start

```bash
cd /path/to/simon_openbmc

TEMPLATECONF=meta-simon-rpi5/conf/templates/default \
  . oe-init-build-env build/simon-rpi5

bitbake obmc-phosphor-image
```

## Adding Customizations

Place your customizations under `recipes-phosphor/` as `.bbappend` files, e.g.:

```
recipes-phosphor/
└── images/
    └── obmc-phosphor-image.bbappend   # Add/remove IMAGE_FEATURES
```

## Flashing the SD Card

```bash
sudo bmaptool copy \
  tmp/deploy/images/simon-rpi5/obmc-phosphor-image-simon-rpi5.wic.bz2 \
  /dev/sdX

# Or without bmaptool:
bzcat tmp/deploy/images/simon-rpi5/obmc-phosphor-image-simon-rpi5.wic.bz2 | \
  sudo dd of=/dev/sdX bs=4M status=progress conv=fsync
```

## Default Login

- Web: `https://<IP>/`
- Username: `root`
- Password: `0penBmc` (the digit 0, not the letter O)
- SSH: `ssh root@<IP>`
