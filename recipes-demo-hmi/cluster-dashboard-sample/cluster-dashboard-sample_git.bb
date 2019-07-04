SUMMARY     = "Instrument Cluster Dashboard AGL Demonstration As A Wayland Compositor"
DESCRIPTION = "AGL HMI Application for demonstrating instrument cluster dashboard as a wayland compositor"
HOMEPAGE    = "https://gerrit.automotivelinux.org/gerrit/#/admin/projects/apps/agl-cluster-demo-dashboard"
SECTION     = "apps"

LICENSE     = "Apache-2.0 & BSD"
LIC_FILES_CHKSUM = "file://LICENSE;md5=ae6497158920d9524cf208c09cc4c984 \
                    file://app/cluster-gauges.qml;beginline=9;endline=48;md5=54187d50b29429abee6095fe8b7c1a78"

SRC_URI = "gitsm://gerrit.automotivelinux.org/gerrit/apps/agl-cluster-demo-dashboard;protocol=https;branch=${AGL_BRANCH}"
SRCREV  = "${AGL_APP_REVISION}"

PV = "1.0+git${SRCPV}"
S  = "${WORKDIR}/git"

# build-time dependencies
DEPENDS += "qtquickcontrols2 qtwebsockets qlibwindowmanager"

inherit pkgconfig cmake_qt5 aglwgt

RDEPENDS_${PN} += " \
	qlibwindowmanager \
	qtquickcontrols \
	qtquickcontrols-qmlplugins \
	qtquickcontrols2 \
	qtquickcontrols2-qmlplugins \
	qtwebsockets \
	qtwebsockets-qmlplugins \
"

inherit systemd
SRC_URI_append = " \
    file://0001-Modify-cluster-dashboard-as-a-qtwayland-compositor.patch \
    file://0002-Add-kms-conf-file.patch \
    file://qtwaylandcompositor.service \
"

do_install_append() {
    install -d ${D}/usr/bin
    install -m 755 ${WORKDIR}/build/app/cluster-gauges ${D}/usr/bin
    install -d ${D}/etc
    install -m 644 ${S}/kms.conf ${D}/etc
    install -d ${D}${systemd_unitdir}/system
    install -m 644 ${WORKDIR}/qtwaylandcompositor.service ${D}${systemd_unitdir}/system/qtwaylandcompositor.service
}

SYSTEMD_SERVICE_${PN} = "qtwaylandcompositor.service"
