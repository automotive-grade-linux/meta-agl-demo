SUMMARY     = "Media Player for CES2017 AGL Demonstration"
DESCRIPTION = "AGL HMI Application for demonstrating Media Player on AGL Distribution"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/apps/mediaplayer"
SECTION     = "apps"

LICENSE     = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ae6497158920d9524cf208c09cc4c984"

DEV_AGL_BRANCH = "${@bb.utils.contains('DISTRO_FEATURES', 'agl-compositor', 'sandbox/mvlad/agl-compositor' , '${AGL_BRANCH}', d)}"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/apps/mediaplayer;protocol=https;branch=${DEV_AGL_BRANCH}"
SRCREV  = "${AGL_APP_REVISION}"

PV = "1.0+git${SRCPV}"
S  = "${WORKDIR}/git"

# build-time dependencies
DEPENDS += "qtquickcontrols2 \
            qtwebsockets \
            libqtappfw \
	    ${@bb.utils.contains('DISTRO_FEATURES', 'agl-compositor', '', 'qlibwindowmanager libhomescreen', d)} \
"

inherit qmake5 aglwgt

RDEPENDS_${PN} += "agl-service-mediaplayer"
