PACKAGECONFIG:append = " xkbcommon icu fontconfig sql-sqlite"
PACKAGECONFIG_X11 = ""
EXTRA_OECMAKE:append = " -DX11_SUPPORTED=FALSE \ "
