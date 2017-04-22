SUMMARY = "QtMultimedia RTL-SDR Radio Plugin"
DESCRIPTION = "QtMultimedia RTL-SDR Radio Plugin"
HOMEPAGE = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/staging/qtmultimedia-rtlfm-radio-plugin"
LICENSE = "MPL-2.0 & GPLv2+"
LIC_FILES_CHKSUM = "file://rtlfmradioplugin.cpp;endline=5;md5=747a800420eac5cb6ab2cb85514d88b2 \
                    file://COPYING;md5=751419260aa954499f7abaabaa882bbe"

DEPENDS = "qtmultimedia pulseaudio alsa-lib rtl-sdr"

PV = "0.1+git${SRCPV}"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/staging/qtmultimedia-rtlfm-radio-plugin;protocol=https"
SRCREV = "${AUTOREV}"

S = "${WORKDIR}/git"

inherit qmake5

# Hack to remove -isystem /usr/include, which breaks GCC 6 in combination with
# QMake. See the following for the gory details:
#
# https://gcc.gnu.org/bugzilla/show_bug.cgi?id=70129
# https://bugreports.qt.io/browse/QTBUG-53367
# https://bugreports.qt.io/browse/QTBUG-53375
# https://codereview.qt-project.org/#/c/159394
#
do_configure_append() {
  sed -ri "/^\s*INCPATH\s*=/ s#-isystem\s+${STAGING_INCDIR}\s+##g" "${B}/Makefile"
}

FILES_${PN} += "${OE_QMAKE_PATH_PLUGINS}/mediaservice/*.so"
FILES_${PN}-dbg += "${OE_QMAKE_PATH_PLUGINS}/mediaservice/.debug"

