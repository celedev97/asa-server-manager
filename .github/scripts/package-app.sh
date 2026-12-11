#!/usr/bin/env bash
# Builds the Windows app image: "ASA Server Manager.exe" with a trimmed Java runtime (jlink) next to it.
# The Inno Setup script (innosetup/script.iss) packs that folder in the installer.
#
# usage: package-app.sh <version, e.g. 1.2.3>   (needs target/asa_sm.jar and a JDK 17+ with jpackage)
set -euo pipefail

version="${1:?version required}"
version="${version#v}"

cd "$(dirname "$0")/../.."

jdk_bin="${JAVA_HOME:+$JAVA_HOME/bin/}"

# JDK modules used by the app and its libraries (jdeps), plus the ones loaded only at runtime:
# jdk.crypto.ec (HTTPS with GitHub/CurseForge/Steam), jdk.charsets, jdk.zipfs, jdk.accessibility, jdk.localedata (en/it only)
modules="java.base,java.compiler,java.desktop,java.instrument,java.logging,java.management,java.naming,java.net.http,java.prefs,java.rmi,java.scripting,java.security.jgss,java.sql,java.xml,jdk.jfr,jdk.unsupported,jdk.crypto.ec,jdk.charsets,jdk.zipfs,jdk.accessibility,jdk.localedata,jdk.management"

rm -rf target/jpackage-input target/app-image
mkdir -p target/jpackage-input
cp target/asa_sm.jar target/jpackage-input/

"${jdk_bin}jpackage" \
  --type app-image \
  --name "ASA Server Manager" \
  --app-version "$version" \
  --vendor "celedev97" \
  --description "ASA Server Manager" \
  --icon innosetup/icon.ico \
  --input target/jpackage-input \
  --main-jar asa_sm.jar \
  --add-modules "$modules" \
  --jlink-options "--strip-debug --no-header-files --no-man-pages --strip-native-commands --include-locales=en,it" \
  --dest target/app-image

echo "App image: target/app-image/ASA Server Manager"
du -sh "target/app-image/ASA Server Manager" 2>/dev/null || true
