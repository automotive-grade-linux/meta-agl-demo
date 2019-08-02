SUMMARY     = "AGL HTML5 Launcher Application"
HOMEPAGE    = "https://github.com/jaragunde/agl-html5-launcher"
SECTION     = "apps"
LICENSE     = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57"

PV      = "1.0+git${SRCPV}"
S       = "${WORKDIR}/git/"

SRC_URI += "git://github.com/jaragunde/agl-html5-launcher.git;protocol=https"
SRCREV = "8afe37e29af5c80c196971a979a0b8322f2a4cf7"

DEPENDS += " nodejs-native"

inherit aglwgt

do_configure() {
  cd ${B}
  npm install
}

do_aglwgt_package()  {
  cd ${B}
  npm run build
}
