#
# Acontis EtherCAT Feature Control
#

MV_ENABLE_ETHERCAT ??= "0"

#
# Export features globally
#
DISTRO_FEATURES:append = " \
 ${@bb.utils.contains('MV_ENABLE_ETHERCAT','1',' core-isolation ethercat','',d)} \
 "
