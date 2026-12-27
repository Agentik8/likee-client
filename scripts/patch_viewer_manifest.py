#!/usr/bin/env python3
"""Replace the original Likee launcher UI with the compact Viewer activities."""
import sys
import re
import os
import xml.etree.ElementTree as ET

path = sys.argv[1]
ANDROID = "{http://schemas.android.com/apk/res/android}"
ET.register_namespace("android", "http://schemas.android.com/apk/res/android")
tree = ET.parse(path)
manifest = tree.getroot()
package = manifest.attrib.get("package", "")
def normalize_name(name):
    if name.startswith("."): return package + name
    if "." not in name: return package + "." + name
    return name
app = manifest.find("application")
if app is None:
    raise SystemExit("Manifest has no application element")

keep_login = {
    "com.yy.iheima.startup.MainActivity",
    "sg.bigo.live.login.LoginActivity",
    "sg.bigo.live.login.QuickLoginActivity",
    "sg.bigo.maillogin.pwdLogin.MailPasswordLoginActivity",
    "sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity",
    "com.yy.iheima.login.LoginByAllActivity",
    "com.yy.iheima.login.CountrySelectionActivity",
    "com.yy.iheima.login.PinCodeVerifyActivity",
    "com.yy.iheima.login.PinCodeVerifyActivityV2",
    "com.yy.iheima.login.phoneverifychannel.AutoFillPinCodeProxyActivity",
    "com.yy.iheima.login.nonormal.NonormalDeviceVerifyChannelActivity",
    "com.yy.iheima.login.nonormal.NonormalDeviceVerifyActivity",
    "sg.bigo.live.dynamicfeature.abnormal.AbnormalApkActivity",
}
for node in list(app):
    if node.tag in ("activity", "activity-alias"):
        name = normalize_name(node.attrib.get(ANDROID + "name", ""))
        if name not in keep_login:
            app.remove(node)
        elif name == "com.yy.iheima.startup.MainActivity":
            for child in list(node):
                if child.tag == "intent-filter":
                    node.remove(child)
            node.set(ANDROID + "exported", "false")

# Replace the original split-APK metadata with a standalone FileProvider paths resource.
for parent in manifest.iter():
    for child in list(parent):
        if child.tag != "meta-data": continue
        meta_name = child.attrib.get(ANDROID + "name", "")
        if meta_name == "android.support.FILE_PROVIDER_PATHS":
            child.set(ANDROID + "resource", "@xml/likee_viewer_file_paths")
        elif meta_name == "com.android.vending.splits":
            parent.remove(child)

decoded_root = os.path.dirname(path)
xml_dir = os.path.join(decoded_root, "res", "xml")
os.makedirs(xml_dir, exist_ok=True)
with open(os.path.join(xml_dir, "likee_viewer_file_paths.xml"), "w", encoding="utf-8") as f:
    f.write('<?xml version="1.0" encoding="utf-8"?>\n')
    f.write('<paths xmlns:android="http://schemas.android.com/apk/res/android">\n')
    f.write('    <files-path name="files" path="." />\n')
    f.write('    <cache-path name="cache" path="." />\n')
    f.write('    <external-files-path name="external_files" path="." />\n')
    f.write('</paths>\n')

app.set(ANDROID + "label", "Likee Viewer (неофиц.)")
manifest.set(ANDROID + "versionCode", "7348")
manifest.set(ANDROID + "versionName", "0.8.0")

def add_activity(name, exported="false", orientation="portrait", theme=None):
    attrs = {
        ANDROID + "name": name,
        ANDROID + "exported": exported,
        ANDROID + "screenOrientation": orientation,
    }
    if theme:
        attrs[ANDROID + "theme"] = theme
    return ET.SubElement(app, "activity", attrs)

main = add_activity("app.likeeviewer.MainActivity", "true", theme="@android:style/Theme.Material.Light.NoActionBar")
flt = ET.SubElement(main, "intent-filter")
ET.SubElement(flt, "action", {ANDROID + "name": "android.intent.action.MAIN"})
ET.SubElement(flt, "category", {ANDROID + "name": "android.intent.category.LAUNCHER"})

add_activity("app.likeeviewer.PlayerActivity", theme="@android:style/Theme.Material.NoActionBar.Fullscreen")
add_activity("app.likeeviewer.FeedActivity", theme="@android:style/Theme.Material.NoActionBar.Fullscreen")
add_activity("app.likeeviewer.DiagActivity", theme="@android:style/Theme.Material.Light.NoActionBar")
add_activity("app.likeeviewer.AccountActivity", theme="@android:style/Theme.Material.Light.NoActionBar")

tree.write(path, encoding="utf-8", xml_declaration=True)
for element in manifest.iter():
    for key, value in element.attrib.items():
        if re.fullmatch(r"@[0-9]+", value):
            print("NUMERIC_RESOURCE_REFERENCE", element.tag, element.attrib.get(ANDROID + "name", ""), key, value, ET.tostring(element, encoding="unicode"))
print("Manifest package retained:", manifest.attrib.get("package"))
print("Launcher set to app.likeeviewer.MainActivity")
print("Retained original login activities:", len(keep_login))
