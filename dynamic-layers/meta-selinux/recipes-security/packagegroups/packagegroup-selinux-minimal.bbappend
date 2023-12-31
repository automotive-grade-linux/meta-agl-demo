require ${@bb.utils.contains('AGL_FEATURES', 'agl-container-guest-demo', 'packagegroup-selinux-minimal-guest.inc', '', d)}
