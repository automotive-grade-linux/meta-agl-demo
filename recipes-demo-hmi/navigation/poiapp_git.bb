# SUMMARY missing          <--- fixme
# DESCRIPTION missing      <--- fixme
# HOMEPAGE missing         <--- fixme
SECTION = "apps"

LICENSE          = "GPLv2"
LIC_FILES_CHKSUM = "file://LICENSE;md5=53633740548e7211116fc17bbe20aaf8"

SRC_URI = "git://github.com/AGLExport/genivi-navi-yelp-client.git;branch=new-layout \
           file://config.xml \
          "
SRCREV  = "4e09ab88d0d97c59896ba66bf08a8e006e2af81a"

PV = "1.0+git${SRCPV}"
S  = "${WORKDIR}/git"

DEPENDS += " qtbase libdbus-c++ json-c "

inherit cmake_qt5 pkgconfig aglwgt


# ATTENTION: the append to do_install need to be fixed in the project
#            makefile do produce the proper navigation.wgt as per below.
do_install_append() {

    # NEEDS TO BE EMBEDDED IN 'make package' !                    <--- fixme
    mkdir -p ${B}/package
    install -m 0644 ${WORKDIR}/config.xml ${B}/package
    install -m 0755 ${D}/usr/bin/yelp-client ${B}/package
    wgtpkg-pack -f -o poi.wgt ./package
    # above needs to be done in the Makefile as 'make package'    <--- fixme

    # /usr/share is not writable at runtime.
    # Better use 2 folders. A run-time writable folder like /var/mapdata
    # and an optional build-time populated fallback /usr/share/mapdata
    install -d ${D}/var/mapdata
}


#RDEPENDS_${PN} = " navigation "                                  <--- fixme
# Fixme: This will not work as wgt files cannot have dependencies.
# Either these come as part of the packagegroups (aka in the 'platform')
# or they are shipped within the wgt. No mixed dependencies possible/allowed.

