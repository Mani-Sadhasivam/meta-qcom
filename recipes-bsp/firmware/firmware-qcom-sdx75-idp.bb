DESCRIPTION = "QCOM Firmware for SDX75 IDP board"
LICENSE = "CLOSED"

SRC_URI = "file://firmware/"

S = "${UNPACKDIR}"

require recipes-bsp/firmware/firmware-qcom.inc

do_install() {
    install -d ${D}${nonarch_base_libdir}/firmware/
    install -m 0644 ${S}/firmware/* ${D}${nonarch_base_libdir}/firmware/
}
