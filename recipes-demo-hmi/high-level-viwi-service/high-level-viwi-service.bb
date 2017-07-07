SUMMARY     = "Low CAN demo HTTP5 UI"
DESCRIPTION = "AGL HTTP5 UI to display car metric (speed, rpm, ...) on AGL Distribution"
HOMEPAGE    = "https://github.com/iotbzh/low-can-demo"

LICENSE     = "Apache-2.0"
LIC_FILES_CHKSUM = "file://LICENSE;md5=5de84541278ea4e62cacfdc0f890c459"

SRC_URI = "gitsm://github.com/iotbzh/high-level-viwi-service.git;protocol=https"
SRCREV  = "${AUTOREV}"

PV = "1.0+git${SRCPV}"
S  = "${WORKDIR}/git"

# build-time dependencies
RDEPENDS_${PN} += " low-level-can-service"

inherit cmake aglwgt

do_install() {
}

AGLWGT_AUTOINSTALL_${PN} := "0"
