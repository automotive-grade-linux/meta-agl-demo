FILESEXTRAPATHS:append := ":${THISDIR}/weston"

SRC_URI:append = " \
    file://0001-Allow-weston-to-start-from-a-systemd-user-session.patch \
    "

