FILESEXTRAPATHS:prepend := "${THISDIR}/agl-compositor-init:"

SRC_URI:append = " \
    file://agl-demo.conf \
    "

do_install:append() {
    install -d ${D}${systemd_system_unitdir}/agl-session@agl-driver.service.d
    install -m 0644 ${WORKDIR}/agl-demo.conf \
        ${D}${systemd_system_unitdir}/agl-session@agl-driver.service.d/agl-demo.conf
}
