inherit core-image
#CORE_IMAGE_EXTRA_INSTALL += "aesd-assignments"
#CORE_IMAGE_EXTRA_INSTALL += "openssh"
# RUST_USE_LLVM = "1"
BB_NUMBER_THREADS = "4"
PARALLEL_MAKE = "-j 4"
CORE_IMAGE_EXTRA_INSTALL += " \
    openssh \
    wayland \
    weston \
    weston-init \
    qtbase \
    qtbase-plugins \
    qtwayland \
    picocom \
    linux-firmware-bcm43430 \
    wpa-supplicant \
    iw \
    qt5everywheredemo \
"
inherit extrausers
# See https://docs.yoctoproject.org/singleindex.html#extrausers-bbclass
# We set a default password of root to match our busybox instance setup
# Don't do this in a production image
# PASSWD below is set to the output of
# printf "%q" $(mkpasswd -m sha256crypt root) to hash the "root" password
# string
PASSWD = "\$5\$2WoxjAdaC2\$l4aj6Is.EWkD72Vt.byhM5qRtF9HcCM/5YpbxpmvNB5"
EXTRA_USERS_PARAMS = "usermod -p '${PASSWD}' root;"
