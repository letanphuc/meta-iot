# meta-iot/recipes-kernel/usbio-drivers/usbio-drivers_git.bb
SUMMARY = "Intel USBIO external kernel drivers (usbio, gpio-usbio, i2c-usbio, spi-ljca)"
DESCRIPTION = "${SUMMARY}"
HOMEPAGE = "https://github.com/intel/usbio-drivers"
SECTION = "kernel/drivers"
LICENSE = "GPL-2.0-only"
# Replace with actual md5 from upstream LICENSE.txt
LIC_FILES_CHKSUM = "file://LICENSE.txt;md5=b234ee4d69f5fce4486a80fdaf4a4263"

SRC_URI = "git://github.com/intel/usbio-drivers.git;protocol=https;branch=main"
SRCREV = "${AUTOREV}"

S = "${WORKDIR}/git"

inherit module

RPROVIDES:${PN} += "kernel-module-usbio"

# Optional: autoload on target machines
# KERNEL_MODULE_AUTOLOAD:append:intel-corei7-64 = " usbio"
# KERNEL_MODULE_AUTOLOAD:append:intel-core2-32 = " usbio"
