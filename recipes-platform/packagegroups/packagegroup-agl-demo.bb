SUMMARY = "The software for AGL IVI DEMO profile"
DESCRIPTION = "A set of packages belong to AGL Demo"

LICENSE = "MIT"

inherit packagegroup

PACKAGES = "\
    packagegroup-agl-demo \
    "

# fonts
TTF_FONTS = " \
    ttf-bitstream-vera \
    ttf-dejavu-sans \
    ttf-dejavu-sans-mono \
    ttf-dejavu-serif \
    ttf-noto-emoji-color \
    source-han-sans-cn-fonts \
    source-han-sans-jp-fonts \
    source-han-sans-tw-fonts \
    source-han-sans-kr-fonts \
    "

RDEPENDS:${PN} += " \
    udisks2 \
    linux-firmware-ath9k \
    linux-firmware-ralink \
    iproute2 \
<<<<<<< HEAD   (f72f3b Add music data package for demo)
<<<<<<< HEAD   (0f13b0 Remove Kingfisher btwilink disabling)
=======
    pre-install-music-data \
    ${DEMO_PLATFORM_CONF} \
>>>>>>> CHANGE (06c570 Add music data package for demo)
=======
>>>>>>> CHANGE (db5447 Move music data inclusion into image instead of packagegroup)
    ${TTF_FONTS} \
    "
