# Base image
require recipes-ivi/images/agl-image-ivi.inc

DESCRIPTION = "AGL Demo Platform image currently contains a simple HMI and \
demos."

IMAGE_FEATURES_append = " \
    "

# add packages for demo platform (include demo apps) here
IMAGE_INSTALL_append = " \
    packagegroup-agl-core \
    packagegroup-agl-ivi \
    packagegroup-ivi-common-core \
    packagegroup-agl-demo-platform \
    "

# fonts
IMAGE_TTF_FONTS = " \
    ttf-bitstream-vera \
    ttf-dejavu-sans \
    ttf-dejavu-sans-mono \
    ttf-dejavu-serif \
    "

# add packages for CES2017 demo
MOST_DRIVERS = " \
    aim-cdev \
    aim-network \
    aim-sound \
    aim-v4l2 \
    hdm-dim2 \
    hdm-i2c \
    hdm-usb \
    mocca-usb \
    mostcore \
    "

IMAGE_MOST_HVAC = " \
    ${MOST_DRIVERS} \
    unicens \
    vod-server \
    "

# can-lin is a binary and only for porter :(
IMAGE_MOST_HVAC_porter += " can-lin "

IMAGE_AGL_APPS = " \
    hvac \
    mediaplayer \
    navigation \
    settings \
    "

IMAGE_INSTALL_append = " \
    ces2017-demo \
    linux-firmware-ath9k \
    linux-firmware-ralink \
    can-utils \
    iproute2 \
    python-curses \
    dhcp-client \
    climatecontrolplugin \
    navigation \
    poiapp \
    ${IMAGE_MOST_HVAC} \
    ${IMAGE_AGL_APPS} \
    ${IMAGE_TTF_FONTS} \
    "
