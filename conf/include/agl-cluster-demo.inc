IMAGE_FEATURES =+ "debug-tweaks"

#DISTRO_FEATURES_append = " "

#IMAGE_INSTALL_append = " "

#IMAGE_INSTALL_append = "${@bb.utils.contains_any('IMAGE_FSTYPES', 'wic.vmdk wic.vmdk.xz', ' open-vm-tools vboxguestdrivers', '', d)}"
