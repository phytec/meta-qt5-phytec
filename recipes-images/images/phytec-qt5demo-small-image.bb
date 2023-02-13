SUMMARY =  "This image contains the phytec qtdemo and works together with our \
            vm and quickistart tutorials. All other development tools have \
            been removed in comparison to the standard image, to fit into \
            128MB NAND"
LICENSE = "MIT"

inherit core-image populate_sdk_qt5

IMAGE_FEATURES += "\
    ssh-server-openssh \
    qtcreator-debug \
"

IMAGE_INSTALL += "\
    packagegroup-core-boot \
    packagegroup-machine-base \
    packagegroup-base \
    \
    phytec-qtdemo \
"
