# SUMMARY missing               <--- fixme
# DESCRIPTION missing           <--- fixme
# HOMEPAGE missing              <--- fixme

LICENSE          = "GPLv2"
LIC_FILES_CHKSUM = "file://LICENSE;md5=3595e9c703a847d990664d2b396a9df0 \
                    file://COPYING;md5=947b2d60ca3872e172034438e9801200"

SRC_URI = "git://github.com/AGLExport/mapviwer.git"
SRCREV  = "348edb91ab6ea94e0d60c5a1789e1e9c2ae961c6"

PV = "1.0+git${SRCPV}"
S  = "${WORKDIR}/git"

DEPENDS = " \
          glib-2.0 freetype sqlite3 wayland zlib expat openssl virtual/libgles2 virtual/libgl virtual/egl \
          wayland \
          "

inherit autotools pkgconfig

# To avoid C++ library link failure
SECURITY_CFLAGS = ""

#RDEPENDS_${PN} = " navigation "                                      <--- fixme
# Fixme: This will not work as wgt files cannot have dependencies (or recipes depend on them!).
# Either these come as part of the packagegroups (aka 'platform')
# or they are shipped within the wgt. No mixed dependencies possible/allowed.

