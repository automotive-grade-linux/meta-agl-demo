SUMMARY     = "libnfc"
DESCRIPTION = "Platform independent Near Field Communication (NFC) library"
HOMEPAGE    = "https://github.com/nfc-tools/libnfc"
SECTION     = "apps"

DEPENDS     = "libusb"

LICENSE = "GPLv3+"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-3.0;md5=c79ff39f19dfec6d293b95dea7b07891"

inherit cmake pkgconfig

SRC_URI = "git://github.com/nfc-tools/libnfc;protocol=https;branch=master"
SRCREV = "2d4543673e9b76c02679ca8b89259659f1afd932"

PV = "1.7.1+git${SRCPV}"
S  = "${WORKDIR}/git"

