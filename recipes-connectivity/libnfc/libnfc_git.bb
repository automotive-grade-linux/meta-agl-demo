SUMMARY     = "libnfc"
DESCRIPTION = "Platform independent Near Field Communication (NFC) library"
HOMEPAGE    = "https://github.com/nfc-tools/libnfc"
SECTION     = "apps"

DEPENDS     = "libusb"

LICENSE = "LGPLv3"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/LGPL-3.0;md5=bfccfe952269fff2b407dd11f2f3083b"

inherit cmake pkgconfig

SRC_URI = "git://github.com/nfc-tools/libnfc;protocol=https;branch=master"
SRCREV = "2d4543673e9b76c02679ca8b89259659f1afd932"

PV = "1.7.1+git${SRCPV}"
S  = "${WORKDIR}/git"

