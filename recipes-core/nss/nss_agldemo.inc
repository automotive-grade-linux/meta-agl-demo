DEPENDS:append = " agl-session"

do_install:append:class-target() {
    mkdir -p ${D}/home/agl-driver/.pki/nssdb
    certutil -N -d ${D}/home/agl-driver/.pki/nssdb --empty-password
}

pkg_postinst_ontarget:${PN} () {
    chown agl-driver:agl-driver -R /home/agl-driver/.pki/
}

FILES:${PN} += "/home/agl-driver/.pki/*"
