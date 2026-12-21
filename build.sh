#!/bin/sh
# Нужны: aapt apksigner zipalign dalvik-exchange android-sdk-platform-23, JDK
set -e
cd "$(dirname "$0")"
SDK=/usr/lib/android-sdk/platforms/android-23/android.jar
rm -rf out && mkdir -p out/classes
javac -nowarn -source 8 -target 8 -encoding UTF-8 -bootclasspath $SDK -d out/classes src/app/likeeviewer/*.java
dalvik-exchange --dex --output=out/classes.dex out/classes
aapt package -f -M AndroidManifest.xml -S res -I $SDK --min-sdk-version 24 --target-sdk-version 34 -F out/unsigned.apk
(cd out && aapt add unsigned.apk classes.dex >/dev/null)
zipalign -f 4 out/unsigned.apk out/aligned.apk
[ -f key.jks ] || keytool -genkeypair -keystore key.jks -storepass android -keypass android -alias k -keyalg RSA -keysize 2048 -validity 10000 -dname CN=LikeeViewer
apksigner sign --ks key.jks --ks-pass pass:android --out out/LikeeViewer.apk out/aligned.apk
