FILESEXTRAPATHS:prepend := "${THISDIR}/agl-compositor-init-agl-container-guest:"

SRC_URI:append = " \
    file://agl-compositor-guest.env \
    file://agl-compositor-guest.conf \
    "
COMBINE_MULTIPLE_FILE_SOURCES:append = " agl-compositor-guest.env"
DRM_LEASE_DEVICE = "lease"

do_install:append() {
    install -m644 ${WORKDIR}/agl-compositor-guest.conf ${D}/${systemd_system_unitdir}/agl-compositor.service.d/agl-compositor-guest.conf
}
