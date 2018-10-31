DESCRIPTION = "slLIN driver module"
LICENSE = "GPLv2"
LIC_FILES_CHKSUM = "file://${COMMON_LICENSE_DIR}/GPL-2.0;md5=801f80980d171dd6425610833a22dbe6"

inherit module

PV = "0.1"

FILESEXTRAPATHS_prepend := "${THISDIR}/files:"
SRC_URI = "git://github.com/trainman419/linux-lin.git;protocol=https"
SRC_URI_append = " \
	file://0001_update_makefile.patch;pnum=2 \
	file://0002_fix_null_operation_check.patch;pnum=2 \
	file://0003-Update-to-more-recent-kernels.patch;pnum=2 \
"
S = "${WORKDIR}/git/sllin"
SRCREV = "155d885e8ccc907a56f6c86c4b159fac27ef6fec"

