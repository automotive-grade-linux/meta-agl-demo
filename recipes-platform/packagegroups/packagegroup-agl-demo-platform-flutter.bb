SUMMARY = "The software for Flutter Demo platform of AGL IVI profile"
DESCRIPTION = "A set of packages for AGL Flutter Demo Platform"

LICENSE = "MIT"

inherit packagegroup

PROVIDES = "${PACKAGES}"
PACKAGES = "\
    packagegroup-agl-demo-platform-flutter \
    "

RDEPENDS:${PN} += "\
    packagegroup-agl-demo \
    "

RDEPENDS:${PN}:append = " \
    agl-compositor \
    flutter-auto \
    agl-flutter-env \
    applaunchd-template-agl-app-flutter \
    psplash-portrait-config \
    "

FLUTTER_APPSTORE_ENABLE ??= "0"
FLUTTER_APPSTORE_PACKAGES = "aglstore"

RDEPENDS:${PN}:append = " ${@bb.utils.contains('FLUTTER_APPSTORE_ENABLE', '1', '${FLUTTER_APPSTORE_PACKAGES}', '', d)} "
