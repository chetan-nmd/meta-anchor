# Factory/ Provisioning Mode (device closed) #CFG WITH APGER ADDED
# Factory / Provisioning bring-up (safe mode: RPMB enabled + REE fallback, no pager, logs ON)
#EXTRA_OEMAKE:append = " \
#  CFG_RPMB_FS=y \
#  CFG_RPMB_FS_DEV_ID=2 \
#  CFG_RPMB_TESTKEY=n \
#  CFG_RPMB_WRITE_KEY=n \
#  CFG_REE_FS=y \
#  CFG_WITH_PAGER=n \
#  CFG_TEE_CORE_LOG_LEVEL=3 \
#  CFG_TEE_TA_LOG_LEVEL=3 \
#"
#  CFG_RPMB_FS=y \
#  CFG_RPMB_FS_DEV_ID=2 \
#  CFG_RPMB_TESTKEY=n \
#  CFG_RPMB_WRITE_KEY=n \
#  CFG_REE_FS=n \
#  CFG_TEE_CORE_LOG_LEVEL=0 \
#  CFG_TEE_TA_LOG_LEVEL=0 \
#  CFG_WITH_PAGER=y \
#"
# Production (considering device closed)

#EXTRA_OEMAKE:append = " \
#  CFG_RPMB_FS=y \
#  CFG_RPMB_FS_DEV_ID=2 \
#  CFG_RPMB_TESTKEY=n \
#  CFG_RPMB_WRITE_KEY=n \
#  CFG_REE_FS=n \
#  CFG_TEE_CORE_LOG_LEVEL=0 \
#  CFG_TEE_TA_LOG_LEVEL=0 \
#"


# Factory /Provisioning (Open device)
#EXTRA_OEMAKE:append = " \
#  CFG_RPMB_FS=y \
#  CFG_RPMB_FS_DEV_ID=2 \
#  CFG_RPMB_TESTKEY=y \
#  CFG_RPMB_WRITE_KEY=y \
#  CFG_REE_FS=n \
#"

#  Open device but planning to close it
#EXTRA_OEMAKE:append = " \
#  CFG_RPMB_FS=y \
#  CFG_RPMB_FS_DEV_ID=2 \
#  CFG_RPMB_TESTKEY=n \
#  CFG_RPMB_WRITE_KEY=n \
#  CFG_REE_FS=y \
#"

