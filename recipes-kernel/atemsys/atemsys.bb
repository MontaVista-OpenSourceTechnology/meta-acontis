SUMMARY = "acontis atemsys user mode driver"
LICENSE = "GPL-2.0-only"
LIC_FILES_CHKSUM = "file://COPYING;md5=f3033d8ddc2e0552a85bb08fe1cf24d9"

inherit module

# Make the *binary* package name unversioned
KERNEL_MODULE_PACKAGE_SUFFIX = ""

PV = "1.4.36"
SRC_URI = "git://github.com/acontis/atemsys.git;branch=main;protocol=https"
SRCREV = "c876dfeab57f9f5d477f48906bab9e2838f20f0c"

S = "${WORKDIR}/git"

export KERNELDIR="${KERNEL_SRC}"

KERNEL_MODULE_AUTOLOAD += "atemsys"

RPROVIDES:${PN} += "atemsys"

do_install:append() {
    # Move module to 'updates' dir if desired
    if [ -d ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra ]; then
        install -d ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/updates
        mv ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/extra/atemsys.ko \
           ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/updates/ 2>/dev/null || true
    fi

}

# Ensure package picks up the files
FILES:${PN} += "\
  ${nonarch_base_libdir}/modules/${KERNEL_VERSION}/updates/atemsys.ko \
"
do_install:append() {
    # Remove extra auto-generated module order files not needed in package
    rm -f ${D}${nonarch_base_libdir}/modules/${KERNEL_VERSION}/updates/modules.order*
}
