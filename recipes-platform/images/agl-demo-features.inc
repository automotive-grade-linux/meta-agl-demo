FEATURE_PACKAGES_agl-demo-preload = "packagegroup-agl-demo-preload"
FEATURE_PACKAGES_agl-demo-cluster-support = "packagegroup-agl-demo-cluster-support"

IMAGE_FEATURES += "${@bb.utils.filter("AGL_FEATURES", "agl-demo-preload agl-demo-cluster-support", d)}"

fixupfstab_for_container_guest_images() {
    rm -f  ${IMAGE_ROOTFS}/${sysconfdir}/fstab
    echo "# Reference fstab for container guest" >> ${IMAGE_ROOTFS}/${sysconfdir}/fstab
    echo "devpts	/dev/pts	devpts	mode=0620,ptmxmode=0666,gid=5	0	0" >> ${IMAGE_ROOTFS}/${sysconfdir}/fstab
    echo "tmpfs	/var/volatile	tmpfs	defaults	0	0" >> ${IMAGE_ROOTFS}/${sysconfdir}/fstab
}

ROOTFS_POSTPROCESS_COMMAND += " \
    ${@bb.utils.contains('AGL_FEATURES', 'agl-container-guest-demo', 'fixupfstab_for_container_guest_images', '', d)}; \
"
