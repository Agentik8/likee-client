#!/usr/bin/env python3
"""Append compiled Viewer DEX files after the original slimmed multidex set."""
import os, re, sys, zipfile

apk, dex_dir = sys.argv[1:3]
existing = []
with zipfile.ZipFile(apk, "r") as z:
    for name in z.namelist():
        base = name.rsplit("/", 1)[-1]
        if base == "classes.dex":
            existing.append(1)
        else:
            if base.startswith("classes") and base.endswith(".dex") and base[7:-4].isdigit():
                existing.append(int(base[7:-4]))
next_index = max(existing or [1]) + 1
dex_files = []
for name in os.listdir(dex_dir):
    if name == "classes.dex" or (name.startswith("classes") and name.endswith(".dex")):
        dex_files.append(name)
def order(name):
    if name == "classes.dex": return 1
    try: return int(name[len("classes"):-4])
    except Exception: return 9999
for name in sorted(dex_files, key=order):
    target = "classes%d.dex" % next_index
    with zipfile.ZipFile(apk, "a", compression=zipfile.ZIP_DEFLATED) as z:
        z.write(os.path.join(dex_dir, name), target, compress_type=zipfile.ZIP_DEFLATED)
    print("Added Viewer DEX:", target, os.path.getsize(os.path.join(dex_dir, name)), "bytes")
    next_index += 1
