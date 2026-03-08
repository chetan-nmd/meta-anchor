SUMMARY = "Anchor TA + anchorctl host tool (OP-TEE)"
LICENSE = "BSD-2-Clause"
LIC_FILES_CHKSUM = "file://LICENSE;md5=cd95ab417e23b94f381dafc453d70c30"

SRC_URI = "file://anchor/"
S = "${WORKDIR}/anchor"

DEPENDS += "optee-os-tadevkit optee-client gcc-runtime libgcc"

inherit pkgconfig

# We build both TA + host from the same source tree
do_compile() {
    # Locate TA dev kit (your working fallback)
    TA_DEV_KIT_MK="$(find ${RECIPE_SYSROOT} -path '*/export-ta_*/mk/ta_dev_kit.mk' 2>/dev/null | head -n 1)"
    if [ -z "$TA_DEV_KIT_MK" ]; then
        TA_DEV_KIT_MK="$(find ${TMPDIR}/work -path '*/optee-os-tadevkit/*/build/export-ta_*/mk/ta_dev_kit.mk' 2>/dev/null | head -n 1)"
    fi
    if [ -z "$TA_DEV_KIT_MK" ]; then
        TA_DEV_KIT_MK="$(find ${TMPDIR}/work -path '*/optee-os/*/build/export-ta_*/mk/ta_dev_kit.mk' 2>/dev/null | head -n 1)"
    fi
    [ -n "$TA_DEV_KIT_MK" ] || bbfatal "Could not locate ta_dev_kit.mk (searched RECIPE_SYSROOT and TMPDIR/work)"

    TA_DEV_KIT_DIR="$(dirname "$TA_DEV_KIT_MK")"
    TA_DEV_KIT_DIR="${TA_DEV_KIT_DIR%/mk}"

    bbnote "Using TA_DEV_KIT_DIR=$TA_DEV_KIT_DIR"
    bbnote "Using TARGET_PREFIX=${TARGET_PREFIX}"

    # Build TA with Yocto cross compiler (NOT host gcc)
    bbnote "TARGET_PREFIX=${TARGET_PREFIX}"
    bbnote "CC=${CC}"

    export CROSS_COMPILE="${TARGET_PREFIX}"
    export TA_CROSS_COMPILE="${TARGET_PREFIX}"

    # Build TA with Yocto cross compiler (NOT host gcc)
    LIBGCC_A="$(find ${TMPDIR}/sysroots-components/${TUNE_PKGARCH}/libgcc/usr/lib/${TARGET_SYS} -name libgcc.a | head -n 1)"
    [ -n "$LIBGCC_A" ] || bbfatal "Could not find libgcc.a under sysroots-components for ${TARGET_SYS}"
    bbnote "Using LIBGCC_A=${LIBGCC_A}"
    [ -f "$LIBGCC_A" ] || bbfatal "Resolved LIBGCC_A does not exist: $LIBGCC_A"

    # Make ld.bfd happy: OP-TEE link line uses 'libgcc.a' with no path
    install -m 0644 "$LIBGCC_A" "${S}/ta/libgcc.a"

    oe_runmake -C ${S}/ta V=1 \
        TA_DEV_KIT_DIR="$TA_DEV_KIT_DIR" \
        CROSS_COMPILE="${TARGET_PREFIX}" \
        TA_CROSS_COMPILE="${TARGET_PREFIX}" \
        CC="${TARGET_PREFIX}gcc"

    # Build host with Yocto toolchain/sysroot
    oe_runmake -C ${S}/host
}



do_install() {
    install -d ${D}${bindir}
    install -m 0755 ${S}/host/anchorctl ${D}${bindir}/anchorctl

    install -d ${D}${nonarch_base_libdir}/optee_armtz
    # Install any .ta produced by the build
    install -m 0444 ${S}/ta/*.ta ${D}${nonarch_base_libdir}/optee_armtz/
}

FILES:${PN} += "${nonarch_base_libdir}/optee_armtz/*.ta"
