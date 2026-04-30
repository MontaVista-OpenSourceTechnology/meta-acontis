FILESEXTRAPATHS:prepend := "${THISDIR}/linux-mvista:"


SRC_URI:append = " \
 ${@bb.utils.contains('MV_ENABLE_ETHERCAT','1',' file://cfg/preempt-rt.scc file://cfg/preempt-rt.cfg','',d)} \
"

KERNEL_FEATURES:append = " \
 ${@bb.utils.contains('DISTRO_FEATURES','preempt-rt','preempt-rt.scc','',d)} \
"
