DESCRIPTION = "AGL Demo Platform minimal image currently contains a simple HMI and \
demos."

require agl-demo-minimal.inc

LICENSE = "MIT"

IMAGE_FEATURES_append = " \
    "

# add packages for demo platform minimal (include demo apps) here
IMAGE_INSTALL_append = " \
    packagegroup-agl-demo-minimal \
    "

