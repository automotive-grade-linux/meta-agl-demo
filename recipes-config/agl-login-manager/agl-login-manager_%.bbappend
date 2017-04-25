FILESEXTRAPATHS_prepend := "${THISDIR}/files:"

DEMO_USER_UID ?= "1000"
LOGIN_USER_UID ?="${DEMO_USER_UID}"

FILES_${PN} += "${libdir}/systemd/user/default.target.wants/*"
