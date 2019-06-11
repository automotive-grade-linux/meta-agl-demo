DESCRIPTION = "AGL Demo Platform Minimal image currently contains a simple HMI and \
demos."

require agl-demo-platform.inc

LICENSE = "MIT"

IMAGE_FEATURES_append = " \
    "

# add packages for demo minimal (include demo apps) here
IMAGE_INSTALL_append = " \
    packagegroup-agl-demo-minimal \
    "

