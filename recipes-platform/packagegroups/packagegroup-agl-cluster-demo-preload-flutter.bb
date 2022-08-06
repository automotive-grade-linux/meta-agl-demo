SUMMARY = "Extra software and configuration for AGL Flutter Cluster profile demo platform"
LICENSE = "MIT"

inherit packagegroup

PROVIDES = "${PACKAGES}"
PACKAGES = " \
    packagegroup-agl-cluster-demo-preload-flutter \
"

# NOTES:
# - simple-can-simulator:
#     CAN message simulator for vehicle and engine speed message
#     generation, with some support for the cruise control events from
#     the steering wheel used in the demo setup.
#

RDEPENDS:${PN} = "\
    kuksa-val \
    kuksa-val-agl \
    kuksa-dbc-feeder \
    \
    kuksa-vss-init \
    simple-can-simulator \
"
