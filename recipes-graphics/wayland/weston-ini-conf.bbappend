FILESEXTRAPATHS:prepend := "${THISDIR}/${PN}:"

SRC_URI:append = " \
    file://shell-client.cfg \
    "

WESTON_FRAGMENTS:append = " shell-client"
