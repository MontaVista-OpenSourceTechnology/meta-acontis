FILESEXTRAPATHS:prepend := "${THISDIR}/linux-mvista:"

#Enable core isolation support for ethercat feature
SRC_URI:append = " \
 ${@bb.utils.contains('MV_ENABLE_ETHERCAT','1',' file://cfg/core-isolation.scc file://cfg/core-isolation.cfg','',d)} \
"

KERNEL_FEATURES:append = " \
 ${@bb.utils.contains('MV_ENABLE_ETHERCAT','1','core-isolation.scc','',d)} \
"
