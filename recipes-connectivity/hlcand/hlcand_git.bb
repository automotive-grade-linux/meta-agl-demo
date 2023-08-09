DESCRIPTION = "hlcand userspace daemon for the usb-can adaptor"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://../LICENSE;md5=2b6d7b34d0f4ae478d6974881c1778ef"

SRC_URI = "git://github.com/alexmohr/usb-can.git;protocol=https;branch=master"
SRCREV = "962997cd74e40af00cff3d3e32f1d78159bc1410"
S = "${WORKDIR}/git/src"

PV = "0.1+git${SRCPV}"

do_configure[noexec] = "1"

do_install:append() {
    install -d ${D}/${bindir}
    install -m 755 ${S}/hlcand ${D}/${bindir}
}
