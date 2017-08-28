WESTONCORE[shell] ??= "ivi-shell.so"

WESTONIVISHELL[ivi-module] ??= "ivi-controller.so"
WESTONIVISHELL[ivi-input-module] ??= "ivi-input-controller.so"

WESTONSECTION[WESTONIVISHELL] = "ivi-shell"

# IVI cluster and virtual display sample
python () {
    if bb.utils.contains('DISTRO_FEATURES', 'virtual-display', True, False, d):
        d.setVarFlag("WESTONOUTPUT2", "agl_screen", "SCREEN_VIRTUAL")
        d.setVarFlag("WESTONSECTION", "WESTONOUTPUT2", "output")
        d.setVarFlag("WESTONCORE", "virtual", "1")
        d.setVarFlag("SCREEN_VIRTUAL", "name", "virtual1")
        d.setVarFlag("SCREEN_VIRTUAL", "mode", "384x368@30")
}

# If gst-record is set, recorder flag is true
python () {
    if bb.utils.contains('DISTRO_FEATURES', 'gst-record', True, False, d):
        d.setVarFlag("SCREEN_VIRTUAL", "recorder", "true")
        d.setVarFlag("SCREEN_VIRTUAL", "ip", "192.168.20.99")
        d.setVarFlag("SCREEN_VIRTUAL", "port", "5005")
        d.setVarFlag("SCREEN_VIRTUAL", "bitrate", "300000")
        d.setVarFlag("SCREEN_VIRTUAL", "crop", "384x368@0x0")
}

