DESCRIPTION = "Beginning from BGMer."
HOMEPAGE = "https://bgmer.net/"
LICENSE = "CC-BY-2.1-JP"
SECTION = "Multimedia"

SRC_URI = " \
    git://github.com/agl-ic-eg/demo-music-cache.git;branch=master;protocol=https \
"
SRCREV = "de8b47e8d96eea29b18890f5d9c7450ae99abbab"

inherit allarch

S = "${WORKDIR}"

INHIBIT_PACKAGE_DEBUG_SPLIT = "1"
ERROR_QA:remove = "empty-dirs"

do_populate_lic[noexec] = "1"
do_compile[noexec] = "1"
do_install() {
    install -d ${D}/media/pre-install/andotowa.quu.cc
    cp ${S}/git/andotowa.quu.cc/* ${D}/media/pre-install/andotowa.quu.cc/
}

PACKAGES = "\
    ${PN} \
"

FILES:${PN} = " \
    /media/pre-install/* \
"
