FILESEXTRAPATHS:append := ":${THISDIR}/weston"

SRC_URI:append = " \
    file://weston-terminal.desktop \
    "

do_install:append() {
    install -d ${D}${datadir}/applications
    install -m 0644 ${WORKDIR}/weston-terminal.desktop ${D}${datadir}/applications
}
