# Adding atemsys driver into the final image

IMAGE_INSTALL:append = " \
 ${@bb.utils.contains('DISTRO_FEATURES','ethercat', \
 'atemsys', '', d)} \
"

