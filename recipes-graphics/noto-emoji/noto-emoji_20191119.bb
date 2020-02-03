SUMMARY     = "Google noto emoji font pack"
HOMEPAGE    = "https://github.com/googlefonts/noto-emoji"
SECTION     = "fonts"

LICENSE     = "OFL-1.1"
LIC_FILES_CHKSUM = "file://fonts/LICENSE;md5=55719faa0112708e946b820b24b14097"

SRC_URI = "https://github.com/googlefonts/noto-emoji/archive/v${SRCREV}.tar.gz"
SRC_URI[md5sum] = "8e449a8d1bfbca27332aba7c68a4c55f"
SRC_URI[sha256sum] = "8907563f95c59cfdde796d17284b50bb6ba099a514927020793b0d4d526037e5"
SRCREV = "2019-11-19-unicode12"

RDEPENDS_${PN} = "fontconfig"

S = "${WORKDIR}/${PN}-${SRCREV}"

do_install() {
    install -m 0755 -d ${D}/${datadir}/fonts/ttf
    install -m 0644 -p ${S}/fonts/NotoColorEmoji.ttf ${D}/${datadir}/fonts/ttf
}

FILES_${PN} += "${datadir}/fonts/ttf/NotoColorEmoji.ttf"

inherit allarch fontcache

do_configure[noexec] = "1"
do_compile[noexec] = "1"
