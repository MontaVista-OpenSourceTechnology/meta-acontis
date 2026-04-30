#
# Acontis EtherCAT Feature Control
#

MV_ENABLE_ETHERCAT ??= "0"
MV_ENABLE_PREEMPT  ??= "0"

#
# Dependency:
# EtherCAT requires PREEMPT
#
MV_ENABLE_PREEMPT = "${@bb.utils.contains('MV_ENABLE_ETHERCAT','1','1','0',d)}"

#
# Export features globally
#
DISTRO_FEATURES:append = " \
 ${@bb.utils.contains('MV_ENABLE_PREEMPT','1',' preempt-rt','',d)} \
 ${@bb.utils.contains('MV_ENABLE_ETHERCAT','1',' ethercat','',d)} \
 "
