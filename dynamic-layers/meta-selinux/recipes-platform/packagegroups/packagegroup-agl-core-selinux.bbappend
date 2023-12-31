require ${@bb.utils.contains('AGL_FEATURES', 'agl-container-guest-demo', 'packagegroup-agl-core-selinux-guest.inc', '', d)}
