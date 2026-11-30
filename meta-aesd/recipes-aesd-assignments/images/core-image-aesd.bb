inherit core-image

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

# See https://docs.yoctoproject.org/singleindex.html#extrausers-bbclass
# We set a default password of root to match our busybox instance setup
# Don't do this in a production image
# PASSWD below is set to the output of
# printf "%q" $(mkpasswd -m sha256crypt root) to hash the "root" password
# string

inherit extrausers

PASSWD = "\$5\$2WoxjAdaC2\$l4aj6Is.EWkD72Vt.byhM5qRtF9HcCM/5YpbxpmvNB5"

# EXTRA_USERS_PARAMS = "usermod -p '${PASSWD}' root;"

EXTRA_USERS_PARAMS = " \
    usermod -p '${PASSWD}' root; \
    usermod -a -G dialout weston; \
"
