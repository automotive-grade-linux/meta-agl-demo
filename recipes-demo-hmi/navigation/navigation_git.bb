# SUMMARY missing     <--- fixme 
# DESCRIPTION missing <--- fixme
# HOMEPAGE missing    <--- fixme

LICENSE = "GPLv2"
LIC_FILES_CHKSUM = "file://LICENSE;md5=3595e9c703a847d990664d2b396a9df0 \
                    file://COPYING;md5=947b2d60ca3872e172034438e9801200"

SRC_URI = "git://github.com/AGLExport/gpsnavi.git \
           file://flite.in \
           file://jtalk.in \
           file://config.xml \
          "
SRCREV  = "1b7218335b5b7a5312e3611138c70c49a27a3b9f"

PV = "1.0+git${SRCPV}"
S  = "${WORKDIR}/git"

# build-time dependencies
DEPENDS = " \
          glib-2.0 freetype sqlite3 wayland zlib expat openssl virtual/libgles2 virtual/libgl virtual/egl \
          wayland libdbus-c++ \
          "

inherit autotools pkgconfig aglwgt

# To avoid C++ library link failure
SECURITY_CFLAGS = ""

do_compile_prepend() {
   cp ${WORKDIR}/flite.in ${S}/
   cp ${WORKDIR}/jtalk.in ${S}/
}

# ATTENTION: the append to do_install need to be fixed in the project
#            makefile do produce the proper navigation.wgt as per below.
do_install_append() {

    # NEEDS TO BE EMBEDDED IN 'make package' !                    <--- fixme
    mkdir -p ${B}/package
    install -m 0644 ${WORKDIR}/config.xml ${B}/package
    install -m 0755 ${B}/src/navi ${B}/package

    pushd ${B}/package
    wgtpkg-pack -f -o navigation.wgt ./

    install -d ${D}/var/mapdata
    popd
    # above needs to be done in the Makefile as 'make package'    <--- fixme

    # TODO fix the installation procedure. Navi is installed as widget !
    # we still have also a library in the yocto package - 
    # this setup is BROKEN. To be fixed.
    # Also the flite and openjtalk file are not part of the wgt.
    # To be clear: ONLY the .wgt will be used for installation
    rm ${D}${bindir}/navi
}

# We do not use += on purpose. Only the wgt and the /var/mapdata folder
# should be contained in the yocto build.
FILES_${PN} = " /usr/AGL/apps/navigation.wgt /var/mapdata "

# undetected run-time dependencies
# RDEPENDS_${PN} += " flite openjtalk "                           <--- fixme
# Fixme: This will not work as wgt files cannot have dependencies.
# Either these come as part of the packagegroups (aka in the 'platform')
# or they are shipped within the wgt. No mixed dependencies possible/allowed.
