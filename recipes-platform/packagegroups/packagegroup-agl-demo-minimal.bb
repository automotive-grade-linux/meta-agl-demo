SUMMARY = "The software for DEMO platform minimal of AGL IVI profile"
DESCRIPTION = "A set of packages belong to AGL Demo Platform minimal"

LICENSE = "MIT"

inherit packagegroup

PACKAGES = "\
    packagegroup-agl-demo-minimal \
    "

ALLOW_EMPTY_${PN} = "1"

RDEPENDS_${PN} += "\
    packagegroup-agl-core-boot \
    "

RDEPENDS_${PN} += "\
    packagegroup-agl-core-security \
    packagegroup-agl-core-connectivity \
    "

RDEPENDS_${PN} += "\
    agl-service-bluetooth \
    agl-service-bluetooth-pbap \
    agl-service-can-low-level \
    agl-service-data-persistence \
    agl-service-gps \
    agl-service-identity-agent \
    agl-service-network \
    agl-service-nfc \
    agl-service-unicens \
    agl-service-weather \
    agl-service-signal-composer \
    "

RDEPENDS_${PN} += "\
    packagegroup-agl-ivi-identity \
    "

RDEPENDS_${PN} += "\
    packagegroup-agl-graphical-weston \
    "

RDEPENDS_${PN} += "\
    qtbase \
    qtdeclarative \
    qtwayland \
    qtgraphicaleffects-qmlplugins \
    "

RDEPENDS_${PN} += "\
    packagegroup-agl-app-framework \
    "

SMARTDEVICELINK = "${@bb.utils.contains('DISTRO_FEATURES', 'agl-sdl', \
    'packagegroup-agl-smartdevicelink', '', d)}"

RDEPENDS_${PN} += "\
    packagegroup-hmi-framework \
    packagegroup-hmi-framework-dev \
    packagegroup-agl-audio \
    ${SMARTDEVICELINK} \
    "

# fonts
TTF_FONTS = " \
    ttf-bitstream-vera \
    ttf-dejavu-sans \
    ttf-dejavu-sans-mono \
    ttf-dejavu-serif \
    source-han-sans-cn-fonts \
    source-han-sans-jp-fonts \
    source-han-sans-tw-fonts \
    "

# add support for websocket in Qt and QML
EXTRA_APPS_append = " qtwebsockets qtwebsockets-qmlplugins"
PREFERRED_PROVIDER_virtual/webruntime = "web-runtime"

RDEPENDS_${PN} += " \
    can-utils \
    dhcp-client \
    ${EXTRA_APPS} \
    ${@bb.utils.contains('DISTRO_FEATURES', 'webruntime', 'virtual/webruntime', '', d)} \
    "

#    packagegroup-agl-demo

MOST_DRIVERS = " \
    most \
    "
MOST_DRIVERS_append_m3ulcb = " sllin"

# HVAC dependencies depend on drivers above
MOST_HVAC = " "
MOST_HVAC_append = " \
    ${MOST_DRIVERS} \
    unicens-config \
    agl-service-unicens \
    "
# @Chris: This needs to be checked!
MOST_HVAC_dragonboard-410c = ""

AGL_APPS = " \
    dashboard \
    hvac \
    settings \
    low-can-demo \
    "

RDEPENDS_${PN}_append = " \
    qtquickcontrols2-agl \
    qtquickcontrols2-agl-style \
    qtaglextras \
    ${MOST_HVAC} \
    ${AGL_APPS} \
    ${TTF_FONTS} \
    "
