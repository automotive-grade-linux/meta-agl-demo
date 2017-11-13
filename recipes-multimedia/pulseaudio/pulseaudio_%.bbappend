# Add .include directive to default.pa so optional configuration can be added
do_install_append () {
    if [ "${@bb.utils.contains('DISTRO_FEATURES', 'agl-audio-4a-framework', 'agl-audio-4a-framework', '', d)}x" == "x" ]; then
        echo -e -n "\n.include ${sysconfdir}/pulse/default.d\n" >> ${D}${sysconfdir}/pulse/default.pa
    fi
}
