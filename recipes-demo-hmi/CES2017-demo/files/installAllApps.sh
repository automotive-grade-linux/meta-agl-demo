#!/bin/sh
#
# AGL appication installer
#

installed=0
cd /usr/AGL/apps
for file in *.wgt; do
    name="${file%.wgt}"
    if ! afm-util list | grep -q "\"id\": \"$name@"; then
        # Application is not already installed, install it
        echo "Installing application $name"
        afm-util install "$file"
	installed=1

        # Do workarounds for navigation & POI apps if they are being installed
        if [ "$name" = "navigation" ]; then
            echo "Installing navigation app workaround!"
            cyad -s -k MANIFESTS -t allow -c User::App::navigation -u '*' -p 'http://tizen.org/privilege/internal/dbus'
        elif [ "$name" = "poi" ]; then
            echo "Installing POI app workaround!"
            cyad -s -k MANIFESTS -t allow -c User::App::poi -u '*' -p 'http://tizen.org/privilege/internal/dbus'
        fi
    fi
done
if [ $installed -ne 0 ]; then
    sync
fi
exit 0
