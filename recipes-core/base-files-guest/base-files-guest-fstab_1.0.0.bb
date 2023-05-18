SUMMARY = "Container guest extention for fstab"
DESCRIPTION = "The base-files-guest-fstab package creates the fstab for container guest integration."
SECTION = "base"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://licenses/GPL-2;md5=94d55d512a9ba36caa9b7df079bae19f"

SRC_URI = " \
    file://fstab \
"
S = "${WORKDIR}"

#INHIBIT_DEFAULT_DEPS = "1"

do_install () {
	install -m 0755 -d ${D}${sysconfdir}

	install -m 0644 ${WORKDIR}/fstab ${D}${sysconfdir}/fstab-guest
}

PACKAGES = "${PN}"
FILES:${PN} = "${sysconfdir}/fstab-guest"

PACKAGE_ARCH = "${MACHINE_ARCH}"

CONFFILES:${PN} = "${sysconfdir}/fstab-guest"
