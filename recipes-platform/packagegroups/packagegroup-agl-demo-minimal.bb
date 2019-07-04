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
    agl-service-unicens \
    "

RDEPENDS_${PN} += "\
    packagegroup-agl-ivi-identity \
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

RDEPENDS_${PN} += "\
    packagegroup-agl-audio \
    "

SMARTDEVICELINK = "${@bb.utils.contains('DISTRO_FEATURES', 'agl-sdl', \
    'packagegroup-agl-smartdevicelink', '', d)}"

# fonts
TTF_FONTS = " \
    ttf-bitstream-vera \
    ttf-dejavu-sans \
    ttf-dejavu-sans-mono \
    ttf-dejavu-serif \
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

AGL_APPS = " \
    hvac \
    low-can-demo \
    cluster-dashboard-sample \
    "

RDEPENDS_${PN}_append = " \
    qtquickcontrols2-agl \
    qtquickcontrols2-agl-style \
    qtaglextras \
    ${MOST_HVAC} \
    ${AGL_APPS} \
    ${SMARTDEVICELINK} \
    ${TTF_FONTS} \
    "
