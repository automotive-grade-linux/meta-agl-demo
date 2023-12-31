# The packagegroup-agl-core-selinux is including auditd.
# But it shall run in host, shall not run in guest.
# This package group remove from host only package from packagegroup-agl-core-selinux

RDEPENDS:${PN} = " \
    packagegroup-selinux-minimal \
"
