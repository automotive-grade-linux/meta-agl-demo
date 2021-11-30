FILESEXTRAPATHS:append := ":${THISDIR}/weston"

SRC_URI:append = " \
    file://0001-Allow-weston-to-start-from-a-systemd-user-session.patch \
    file://0002-clients-window-Add-functions-to-set-retrieve-app_id.patch \
    file://weston-terminal.desktop \
    "

do_install:append() {
    mkdir -p ${D}${datadir}/applications
    install -m 0644 ${WORKDIR}/weston-terminal.desktop ${D}${datadir}/applications
}
