FILESEXTRAPATHS:prepend := "${THISDIR}/agl-compositor-init-agl-ivi-demo-flutter-guest:"

SRC_URI:append = " \
    file://agl-compositor.conf.in \
    "

AGL_COMPOSITOR_ARGS ?= " --config ${sysconfdir}/xdg/weston/weston.ini --idle-time=0"
AGL_COMPOSITOR_USE_PIXMAN ??= "0"

AGL_COMPOSITOR_ARGS:append = " ${@bb.utils.contains("DISTRO_FEATURES", "agl-devel", " --debug", "",d)}"
AGL_COMPOSITOR_ARGS:append = " ${@bb.utils.contains("WESTON_USE_PIXMAN", "1", " --use-pixman", "",d)}"

do_install:append() {
    files=agl-compositor.conf.in
    for f in ${files}; do
        g=${f%.in}
        if [ "${f}" != "${g}" ]; then
            sed -e "s,@AGL_COMPOSITOR_ARGS@,${AGL_COMPOSITOR_ARGS},g" \
                ${WORKDIR}/${f} > ${WORKDIR}/${g}
        fi
    done

    install -d ${D}${systemd_system_unitdir}/agl-compositor.service.d
    install -m644 ${WORKDIR}/agl-compositor.conf.in ${D}/${systemd_system_unitdir}/agl-compositor.service.d/agl-compositor.conf
}

FILES:${PN} += "\
    ${sysconfdir}/default/agl-compositor \
    "
