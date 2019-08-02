SUMMARY     = "AGL HTML5 Launcher Application"
HOMEPAGE    = "https://git.automotivelinux.org/apps/html5-launcher/"
SECTION     = "apps"
LICENSE     = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=3b83ef96387f14655fc854ddc3c6bd57"

PV      = "1.0+git${SRCPV}"
S       = "${WORKDIR}/git/"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/apps/html5-launcher;protocol=https"
SRCREV = "a8d609d5602d4b5494248bdcf5435f26f0d5bd97"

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
