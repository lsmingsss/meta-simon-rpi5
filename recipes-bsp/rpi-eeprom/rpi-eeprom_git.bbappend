# Recipe whitelists raspberrypi4|raspberrypi4-64|raspberrypi5 only; MACHINEOVERRIDES
# "rpi" does not match that regex, so add our machine name (same EEPROM/bootloader use).
COMPATIBLE_MACHINE:append:simon-rpi5 = "|simon-rpi5"
