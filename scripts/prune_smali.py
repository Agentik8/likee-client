#!/usr/bin/env python3
"""Prune a decoded Likee APK to the method-level DEX/native candidate set."""
import os, re, shutil, subprocess, sys

decoded, class_list, native_list = sys.argv[1:4]
keep_classes = {x.strip() for x in open(class_list, encoding="utf-8") if x.strip()}
keep_native = {x.strip() for x in open(native_list, encoding="utf-8") if x.strip()}
class_re = re.compile(r"(?m)^\.class\s+.*?\s+(L[^;]+;)")
if not class_re:
    raise SystemExit("class parser unavailable")

removed_classes = 0
for base, _, files in os.walk(decoded):
    parts = os.path.relpath(base, decoded).split(os.sep)
    if not any(p == "smali" or p.startswith("smali_classes") for p in parts):
        continue
    for fn in files:
        if not fn.endswith(".smali"): continue
        path = os.path.join(base, fn)
        try: text = open(path, encoding="utf-8", errors="replace").read()
        except OSError: continue
        m = class_re.search(text)
        if not m or m.group(1) not in keep_classes:
            os.remove(path)
            removed_classes += 1
for base, dirs, files in os.walk(decoded, topdown=False):
    rel = os.path.relpath(base, decoded).split(os.sep)
    if any(p == "smali" or p.startswith("smali_classes") for p in rel):
        for dirname in dirs:
            child = os.path.join(base, dirname)
            try: os.rmdir(child)
            except OSError: pass
for base, dirs, files in os.walk(decoded, topdown=False):
    if os.path.basename(base) == "smali" or os.path.basename(base).startswith("smali_classes"):
        if not os.listdir(base):
            os.rmdir(base)

# Retain the native libraries explicitly loaded by reachable methods and their
# ELF DT_NEEDED dependencies. Remove unrelated editor/effect/camera payloads.
libroot = os.path.join(decoded, "lib")
available = {}
for base, _, files in os.walk(libroot):
    for fn in files:
        if fn.endswith(".so"):
            available.setdefault(fn[:-3], []).append(os.path.join(base, fn))
queue = list(keep_native)
retained = set()
readelf = shutil.which("readelf")
while queue:
    name = queue.pop()
    if name in retained: continue
    retained.add(name)
    for path in available.get(name, []):
        if not readelf: continue
        try:
            out = subprocess.check_output([readelf, "-d", path], stderr=subprocess.DEVNULL, text=True)
        except Exception:
            continue
        for dep in re.findall(r"Shared library: \[([^]]+)\]", out):
            dep_name = dep[:-3] if dep.endswith(".so") else dep
            if dep_name in available and dep_name not in retained:
                queue.append(dep_name)

removed_libs = 0
for base, _, files in os.walk(libroot):
    for fn in files:
        if fn.endswith(".so") and fn[:-3] not in retained:
            os.remove(os.path.join(base, fn))
            removed_libs += 1

print("Kept DEX classes:", len(keep_classes))
print("Removed Smali classes:", removed_classes)
print("Kept native libraries:", ", ".join(sorted(retained)))
print("Removed native libraries:", removed_libs)
