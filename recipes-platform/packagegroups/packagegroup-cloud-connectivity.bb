SUMMARY = "The software for the AGL cloud proxy services"
DESCRIPTION = "A set of packages for AGL cloud proxy service"

LICENSE = "Apache-2.0"

inherit packagegroup

PROVIDES = "${PACKAGES}"
PACKAGES = "\
    packagegroup-cloud-connectivity \
    "

RDEPENDS_${PN} = " \
  agl-service-cloudproxy \
"