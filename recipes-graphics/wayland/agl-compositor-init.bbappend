require ${@bb.utils.contains('AGL_FEATURES', 'agl-container-guest-demo', 'agl-compositor-init_agl-container-guest-demo.inc', '', d)}
require ${@bb.utils.contains('AGL_FEATURES', 'agl-kvm', 'agl-compositor-init_agl-ivi-demo-flutter-guest.inc', '', d)}
