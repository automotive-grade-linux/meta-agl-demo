SUMMARY = "Log utils for settings"
DESCRIPTION = "Log utils for settings"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/apps/settings-log-utils"
SECTION     = "apps"

LICENSE = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ae6497158920d9524cf208c09cc4c984"

DEPENDS = "opencv glib-2.0 boost"

inherit cmake

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/apps/settings-log-utils;protocol=https;branch=${AGL_BRANCH}"
SRCREV = "${AUTOREV}"

PV = "0.0+gitr${SRCPV}"

S = "${WORKDIR}/git"

