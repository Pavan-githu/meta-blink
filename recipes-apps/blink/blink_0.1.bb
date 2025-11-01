SUMMARY = "Simple LED blink app using GPIO"
LICENSE = "MIT"
SRC_URI = "file://blink.py"

S = "${WORKDIR}"

do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/blink.py ${D}${bindir}/blink
}
