FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append = " \
    file://agl-compositor.service \
    file://agl-compositor.socket \
    "

do_install:append() {
    # Remove existing systemd system services
    rm -rf ${D}${systemd_system_unitdir}

    install -D -p -m0644 ${WORKDIR}/agl-compositor.service ${D}${systemd_user_unitdir}/agl-compositor.service
    install -D -p -m0644 ${WORKDIR}/agl-compositor.socket ${D}${systemd_user_unitdir}/agl-compositor.socket

    # Enable the compositor as part of the user session
    install -d ${D}${systemd_user_unitdir}/agl-session.target.wants
    ln -s ../agl-compositor.service ${D}${systemd_user_unitdir}/agl-session.target.wants/agl-compositor.service
}

FILES:${PN} += "\
    ${systemd_user_unitdir} \
"

# Reset systemd services list
SYSTEMD_SERVICE:${PN} = ""
