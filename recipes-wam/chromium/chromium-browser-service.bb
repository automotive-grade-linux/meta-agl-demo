SUMMARY = "Chromium browser widget"
DESCRIPTION = "Wgt packaging for running chromium installed browser"
HOMEPAGE = "https://webosose.org"
SECTION = "apps"
LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/Apache-2.0;md5=89aea4e17d99a7cacdbeed46a0096b10"

#TODO change to AGL's repo
SRC_URI = "git://github.com/rogerzanoni/agl-chromium;branch=koi;protocol=https;branch=koi"
SRCREV  = "${AGL_APP_REVISION}"

PV = "1.0+git${SRCPV}"
S = "${WORKDIR}/git"

#build-time dependencies
DEPENDS += "af-binder af-main-native chromium84"

inherit cmake aglwgt

RDEPENDS_${PN} += "chromium84-browser"
