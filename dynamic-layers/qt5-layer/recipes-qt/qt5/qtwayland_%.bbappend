# etnaviv mesa does not have glx
PACKAGECONFIG:remove:mx6-generic-bsp = "xcomposite-glx"
PACKAGECONFIG:remove:mx8m-generic-bsp = "wayland-vulkan-server-buffer"
PACKAGECONFIG:remove:k3 = "xcomposite-glx"
PACKAGECONFIG:remove:am57xx = "xcomposite-glx"
PACKAGECONFIG:remove:ti33x = "xcomposite-glx"
