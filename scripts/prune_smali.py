#!/usr/bin/env python3
"""Prune a decoded Likee APK to the method-level DEX/native candidate set."""
import os, re, shutil, subprocess, sys

decoded, class_list, native_list = sys.argv[1:4]
keep_classes = {x.strip() for x in open(class_list, encoding="utf-8") if x.strip()}
# Replace the original launcher class with the tiny Viewer redirect class in the added DEX.
keep_classes = {x for x in keep_classes if not x.startswith("Lcom/yy/iheima/startup/MainActivity")}
# Core-library desugaring is a runtime support library, not an ordinary app feature.
# Keep the complete j$ namespace so transformed JDK references (including
# j$.util.concurrent.ConcurrentHashMap) remain resolvable after DEX pruning.
# Keeping the namespace as a unit avoids cascading NoClassDefFoundError failures.
keep_native = {x.strip() for x in open(native_list, encoding="utf-8") if x.strip()}
class_re = re.compile(r"(?m)^\.class\s+.*?\s+(L[^;]+;)")
# Preserve desugared JDK and Kotlin runtime packages as coherent runtime units.
# App startup reaches Kotlin stdlib from BaseApplication.attachBaseContext before
# the Viewer Activity; method-level closure alone can miss these indirect calls.
def is_runtime_package(path):
    normalized = "/" + os.path.relpath(path, decoded).replace(os.sep, "/")
    return any(segment in normalized for segment in ("/j$/", "/kotlin/", "/kotlinx/", "/sg/bigo/mobile/android/market/gp/", "/com/appsflyer/"))

for base, _, files in os.walk(decoded):
    parts = os.path.relpath(base, decoded).split(os.sep)
    if not any(p == "smali" or p.startswith("smali_classes") for p in parts):
        continue
    for fn in files:
        if not fn.endswith(".smali"):
            continue
        path = os.path.join(base, fn)
        try:
            text = open(path, encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        # Package paths are authoritative even if class directive formatting
        # differs from the descriptor parser.
        if is_runtime_package(path):
            match = class_re.search(text)
            if match:
                keep_classes.add(match.group(1))
# Promote the complete AppsFlyer namespace into the primary DEX. MyApplication
# initializes ApkChecker from attachBaseContext, before any legacy secondary-DEX
# loader can be installed. Keeping these classes in classes.dex avoids that race.
primary_smali = os.path.join(decoded, "smali")
os.makedirs(primary_smali, exist_ok=True)
moved_appsflyer = 0
removed_duplicate_appsflyer = 0
appsflyer_sources = []
for base, _, files in os.walk(decoded):
    parts = os.path.relpath(base, decoded).split(os.sep)
    if not any(p == "smali" or p.startswith("smali_classes") for p in parts):
        continue
    if os.path.abspath(base) == os.path.abspath(primary_smali):
        continue
    dex_root = os.path.join(decoded, parts[0])
    for fn in files:
        if not fn.endswith(".smali"):
            continue
        source = os.path.join(base, fn)
        rel = os.path.relpath(source, dex_root)
        if rel.startswith("com" + os.sep + "appsflyer" + os.sep):
            appsflyer_sources.append((source, rel))
# Move only after os.walk has finished so traversal is not mutated mid-iteration.
for source, rel in appsflyer_sources:
    target = os.path.join(primary_smali, rel)
    os.makedirs(os.path.dirname(target), exist_ok=True)
    if os.path.exists(target):
        # The primary DEX copy is authoritative for startup. Discard a secondary
        # duplicate rather than aborting the entire APK build on differing SDK copies.
        os.remove(source)
        removed_duplicate_appsflyer += 1
    else:
        shutil.move(source, target)
        moved_appsflyer += 1
print("AppsFlyer DEX promotion: moved=%d duplicate_secondary_removed=%d" % (moved_appsflyer, removed_duplicate_appsflyer))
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
        in_runtime_namespace = is_runtime_package(path)
        if not in_runtime_namespace and (not m or m.group(1) not in keep_classes):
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
core_native = {
    "libbigo_mmkv", "libbigoxlog", "libc++_shared", "libencrypt",
    "libexchangekey", "libipv6kit_android", "libnerv_android",
    "libopenssl", "libreflection", "libsqlcipher", "libzstd-jni",
    "libgoosesdk", "libbigonnv2", "libyycommonlib", "libsdkLog",
    "libsharedcontext",
}
queue = [name for name in sorted(core_native) if name in available]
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
            if dep_name in available and dep_name in core_native and dep_name not in retained:
                queue.append(dep_name)

removed_libs = 0
for base, _, files in os.walk(libroot):
    for fn in files:
        if fn.endswith(".so") and fn[:-3] not in retained:
            os.remove(os.path.join(base, fn))
            removed_libs += 1

# Retain only data tables used by the SDK/signing path and small attribution
# payloads. Editor shaders, SVGA animations, media samples and dexopt profiles
# are not required for server MP4 playback.
asset_root = os.path.join(decoded, "assets")
keep_asset_basenames = {
    "appmetrica_vital.dat", "appuser.dat", "df.dat", "dfv2.dat",
    "network.dat", "uuid.dat", "yyuser.dat", "yyuser.dup.dat", "yyuser_v3.dat", "yyuser_last.dat",
}
removed_assets = 0
for base, dirs, files in os.walk(asset_root):
    for fn in files:
        rel = os.path.relpath(os.path.join(base, fn), asset_root).replace(os.sep, "/")
        keep = (fn in keep_asset_basenames or fn.startswith("libwbtable")
                or rel.startswith("com/appsflyer/internal/"))
        if not keep:
            os.remove(os.path.join(base, fn))
            removed_assets += 1
for base, dirs, files in os.walk(asset_root, topdown=False):
    for dirname in dirs:
        child = os.path.join(base, dirname)
        try: os.rmdir(child)
        except OSError: pass

# Remove ServiceLoader descriptors whose provider classes were pruned from DEX.
removed_service_entries = 0
for base, dirs, files in os.walk(decoded):
    if os.path.basename(base) != "services": continue
    for fn in files:
        path = os.path.join(base, fn)
        try: lines = open(path, encoding="utf-8", errors="replace").read().splitlines()
        except OSError: continue
        kept = []
        for line in lines:
            value = line.split("#", 1)[0].strip()
            if not value: kept.append(line); continue
            descriptor = "L" + value.replace(".", "/") + ";"
            if descriptor in keep_classes: kept.append(line)
            else: removed_service_entries += 1
        if kept: open(path, "w", encoding="utf-8").write("\n".join(kept) + "\n")
        else: os.remove(path)

# Fail the build rather than ship a DEX set with an incomplete desugared runtime.
required_runtime = {
    "Lj$/util/concurrent/ConcurrentHashMap;",
    "Lj$/util/concurrent/l;",
    "Lkotlin/collections/CollectionsKt;",
    "Lsg/bigo/mobile/android/market/gp/GpErrorCode;",
    "Lcom/appsflyer/internal/m;",
}
present_runtime = set()
for base, _, files in os.walk(decoded):
    if not any(p == "smali" or p.startswith("smali_classes") for p in os.path.relpath(base, decoded).split(os.sep)):
        continue
    for fn in files:
        if not fn.endswith(".smali"):
            continue
        try:
            content = open(os.path.join(base, fn), encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        rel_path = "/" + os.path.relpath(os.path.join(base, fn), decoded).replace(os.sep, "/")
        if rel_path.endswith("/j$/util/concurrent/ConcurrentHashMap.smali"):
            present_runtime.add("Lj$/util/concurrent/ConcurrentHashMap;")
        elif rel_path.endswith("/j$/util/concurrent/l.smali"):
            present_runtime.add("Lj$/util/concurrent/l;")
        elif rel_path.endswith("/kotlin/collections/CollectionsKt.smali"):
            present_runtime.add("Lkotlin/collections/CollectionsKt;")
        elif rel_path.endswith("/sg/bigo/mobile/android/market/gp/GpErrorCode.smali"):
            present_runtime.add("Lsg/bigo/mobile/android/market/gp/GpErrorCode;")
        elif rel_path.endswith("/com/appsflyer/internal/m.smali"):
            present_runtime.add("Lcom/appsflyer/internal/m;")
missing_runtime = required_runtime - present_runtime
if missing_runtime:
    raise SystemExit("Missing required runtime classes after pruning: " + ", ".join(sorted(missing_runtime)))

print("Promoted AppsFlyer classes to primary DEX:", moved_appsflyer)
print("Kept DEX classes:", len(keep_classes))
print("Verified runtime classes:", ", ".join(sorted(present_runtime)))
print("Removed Smali classes:", removed_classes)
print("Kept native libraries (playback/auth allowlist):", ", ".join(sorted(retained)))
print("Omitted detected native candidates:", ", ".join(sorted(keep_native - retained)))
print("Removed native libraries:", removed_libs)
print("Removed unrelated assets:", removed_assets)
print("Removed ServiceLoader entries:", removed_service_entries)
