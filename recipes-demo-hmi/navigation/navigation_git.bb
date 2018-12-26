SUMMARY     = "AGL Reference Navigation application."
DESCRIPTION = "This application provides the function of Navigation to AGL. "
HOMEPAGE    = "https://github.com/YoshitoMomiyama/aglqtnavigation.git"
SECTION     = "apps"

LICENSE="Apache-2.0"
LIC_FILES_CHKSUM="file://LICENSE;md5=ae6497158920d9524cf208c09cc4c984"

DEPENDS = " \
          libdbus-c++ af-main af-binder libwindowmanager libhomescreen \
          qlibwindowmanager qlibhomescreen \
          qtbase qtquickcontrols2 qtlocation qtaglextras \
          "

RDEPENDS_${PN} = " flite openjtalk libdbus-c++ af-main \
          qtlocation \
          "

SRCREV="a6930c2dff988e45e18f91a2368d829c08942b30"
SRC_URI="git://github.com/YoshitoMomiyama/aglqtnavigation.git;branch=master \
         file://org.agl.naviapi.conf \
         "

RPROVIDES_${PN} = "virtual/navigation"

# To avoid C++ library link failure
SECURITY_CFLAGS = ""

inherit qmake5 aglwgt pkgconfig

S = "${WORKDIR}/git"

do_install_append() {
# mapdata install scripts
   install -d ${D}/etc/dbus-1/session.d/
   install -m 0644 ${WORKDIR}/org.agl.naviapi.conf ${D}/etc/dbus-1/session.d/
}

PATH_prepend = "${STAGING_DIR_NATIVE}${OE_QMAKE_PATH_QT_BINS}:"
