SUMMARY     = "AGL Home Screen Library"
DESCRIPTION = "libhomescreen"
HOMEPAGE    = "http://docs.automotivelinux.org"
LICENSE     = "Apache-2.0"
SECTION     = "libs"
S           = "${WORKDIR}/git/"

BBCLASSEXTEND = " nativesdk"

inherit cmake

LIC_FILES_CHKSUM = "file://LICENSE;md5=ae6497158920d9524cf208c09cc4c984"
DEPENDS = "af-binder json-c"
RDEPENDS_${PN} = "agl-service-homescreen-2017"

SRC_URI = "git://gerrit.automotivelinux.org/gerrit/p/src/libhomescreen.git;protocol=http;branch=sandbox/zheng_wenlong/hmi-framework"
SRCREV = "390902a6b002c6af183c939749fdebfcc4b3e839"
S = "${WORKDIR}/git"

inherit cmake
