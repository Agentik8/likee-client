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
class_re = re.compile(r"(?m)^\\.class\\s+(?:[^\\n]*?\\s+)?(L[^;]+;)")
# Preserve desugared JDK and Kotlin runtime packages as coherent runtime units.
# App startup reaches Kotlin stdlib from BaseApplication.attachBaseContext before
# the Viewer Activity; method-level closure alone can miss these indirect calls.
def is_runtime_package(path):
    normalized = "/" + os.path.relpath(path, decoded).replace(os.sep, "/")
    return any(segment in normalized for segment in ("/j$/", "/kotlin/", "/kotlinx/", "/sg/bigo/mobile/android/market/gp/", "/com/appsflyer/", "/com/tencent/mmkv/"))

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
        # Preserve runtime classes by declared DEX descriptor as well as
        # source path; apktool may emit non-canonical paths for obfuscated types.
        match = class_re.search(text)
        if match and (is_runtime_package(path) or match.group(1).startswith((
                "Lj$/", "Lkotlin/", "Lkotlinx/", "Lsg/bigo/mobile/android/market/gp/",
                "Lcom/appsflyer/", "Lcom/tencent/mmkv/"))):
            keep_classes.add(match.group(1))
# Promote startup-critical runtime classes by DEX descriptor, not source path.
# Keep desugared j$ helpers together in classes.dex: these synthetic/obfuscated
# classes can be referenced by Kotlin/SDK startup before secondary DEX loading.
# AppsFlyer is also primary-DEX critical because ApkChecker initializes it from
# Application.attachBaseContext.
primary_smali = os.path.join(decoded, "smali")
os.makedirs(primary_smali, exist_ok=True)
moved_appsflyer = 0
removed_duplicate_appsflyer = 0
appsflyer_sources = []
primary_appsflyer = set()
all_smali = []
for base, _, files in os.walk(decoded):
    parts = os.path.relpath(base, decoded).split(os.sep)
    if not any(p == "smali" or p.startswith("smali_classes") for p in parts):
        continue
    for fn in files:
        if fn.endswith(".smali"):
            path = os.path.join(base, fn)
            try:
                content = open(path, encoding="utf-8", errors="replace").read()
            except OSError:
                continue
            match = class_re.search(content)
            if not match:
                continue
            descriptor = match.group(1)
            all_smali.append((path, descriptor))
            if descriptor.startswith("Lcom/appsflyer/"):
                keep_classes.add(descriptor)
                if os.path.abspath(base) == os.path.abspath(primary_smali):
                    primary_appsflyer.add(descriptor)
                else:
                    appsflyer_sources.append((path, descriptor))

# A preserved runtime class is not loadable if one of its declared interfaces
# or superclasses was pruned. Keep this hierarchy recursively for every class
# in the retained dependency closure and for whole runtime namespaces.
descriptor_to_path = {}
for path, descriptor in all_smali:
    descriptor_to_path.setdefault(descriptor, path)
hierarchy_re = re.compile(r"(?m)^\.(?:super|implements)\s+(L[^;]+;)")
hierarchy_queue = list(keep_classes | {
    descriptor for _, descriptor in all_smali
    if descriptor.startswith(("Lcom/appsflyer/", "Lcom/tencent/mmkv/", "Lj$/", "Lkotlin/", "Lkotlinx/",
                              "Lsg/bigo/mobile/android/market/gp/"))
})
hierarchy_seen = set()
missing_hierarchy = set()
while hierarchy_queue:
    descriptor = hierarchy_queue.pop()
    if descriptor in hierarchy_seen:
        continue
    hierarchy_seen.add(descriptor)
    path = descriptor_to_path.get(descriptor)
    if not path:
        continue
    try:
        content = open(path, encoding="utf-8", errors="replace").read()
    except OSError:
        continue
    for dependency in hierarchy_re.findall(content):
        if dependency not in keep_classes:
            keep_classes.add(dependency)
        if dependency in descriptor_to_path and dependency not in hierarchy_seen:
            hierarchy_queue.append(dependency)
        elif dependency not in descriptor_to_path:
            missing_hierarchy.add(dependency)
print("Preserved superclass/interface hierarchy:", len(hierarchy_seen), "classes examined;",
      len(keep_classes), "classes in keep set")
if missing_hierarchy:
    print("Unresolved declared hierarchy descriptors:", ", ".join(sorted(missing_hierarchy)[:100]))

# Process after traversal so moving files cannot mutate os.walk.
for source, descriptor in appsflyer_sources:
    if descriptor in primary_appsflyer:
        os.remove(source)
        removed_duplicate_appsflyer += 1
        continue
    relative = descriptor[1:-1] + ".smali"
    target = os.path.join(primary_smali, *relative.split("/"))
    os.makedirs(os.path.dirname(target), exist_ok=True)
    if os.path.exists(target):
        # A non-canonical file may occupy the expected path. Smali permits the
        # source filename to differ from its declared descriptor.
        target = os.path.join(os.path.dirname(target), os.path.basename(target)[:-6] + "__promoted.smali")
    shutil.move(source, target)
    primary_appsflyer.add(descriptor)
    moved_appsflyer += 1
print("AppsFlyer DEX promotion: moved=%d duplicate_secondary_removed=%d primary_definitions=%d" %
      (moved_appsflyer, removed_duplicate_appsflyer, len(primary_appsflyer)))

# The same primary-DEX promotion is required for the desugared concurrent
# collection implementation. In particular j$.util.concurrent.l is an
# implementation helper referenced by the desugared ConcurrentHashMap.
j_sources = []
primary_j = set()
for path, descriptor in all_smali:
    if not descriptor.startswith("Lj$/"):
        continue
    if os.path.commonpath([os.path.abspath(path), os.path.abspath(primary_smali)]) == os.path.abspath(primary_smali):
        primary_j.add(descriptor)
    else:
        j_sources.append((path, descriptor))
moved_j = 0
removed_duplicate_j = 0
for source, descriptor in j_sources:
    if descriptor in primary_j:
        os.remove(source)
        removed_duplicate_j += 1
        continue
    target = os.path.join(primary_smali, *descriptor[1:-1].split("/")) + ".smali"
    os.makedirs(os.path.dirname(target), exist_ok=True)
    if os.path.exists(target):
        target = target[:-6] + "__promoted.smali"
    shutil.move(source, target)
    primary_j.add(descriptor)
    moved_j += 1
print("Desugared j$ DEX promotion: moved=%d duplicate_secondary_removed=%d primary_definitions=%d" %
      (moved_j, removed_duplicate_j, len(primary_j)))

# MMKV is initialized by MyApplication.attachBaseContext before normal app
# startup. Preserve the complete MMKV Java namespace and promote it to the
# primary DEX so it is available before any secondary-DEX installation.
mmkv_sources = []
primary_mmkv = set()
for path, descriptor in all_smali:
    if not descriptor.startswith("Lcom/tencent/mmkv/"):
        continue
    if os.path.commonpath([os.path.abspath(path), os.path.abspath(primary_smali)]) == os.path.abspath(primary_smali):
        primary_mmkv.add(descriptor)
    else:
        mmkv_sources.append((path, descriptor))
moved_mmkv = 0
removed_duplicate_mmkv = 0
for source, descriptor in mmkv_sources:
    if descriptor in primary_mmkv:
        os.remove(source)
        removed_duplicate_mmkv += 1
        continue
    target = os.path.join(primary_smali, *descriptor[1:-1].split("/")) + ".smali"
    os.makedirs(os.path.dirname(target), exist_ok=True)
    if os.path.exists(target):
        target = target[:-6] + "__promoted.smali"
    shutil.move(source, target)
    primary_mmkv.add(descriptor)
    moved_mmkv += 1
if "Lcom/tencent/mmkv/MMKV;" not in primary_mmkv:
    raise SystemExit("MMKV startup class missing from primary DEX after pruning")
print("MMKV DEX promotion: moved=%d duplicate_secondary_removed=%d primary_definitions=%d" %
      (moved_mmkv, removed_duplicate_mmkv, len(primary_mmkv)))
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
        descriptor = m.group(1) if m else ""
        in_runtime_namespace = (is_runtime_package(path) or descriptor.startswith(("Lj$/", "Lkotlin/", "Lkotlinx/", "Lsg/bigo/mobile/android/market/gp/", "Lcom/appsflyer/", "Lcom/tencent/mmkv/")))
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
    # ApkChecker's JNI-backed loaded-state gate is evaluated from
    # MyApplication.attachBaseContext; omitting this library forces the
    # abnormal-APK path and can terminate startup.
    "libapkcheck",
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
    "Lkotlin/collections/CollectionsKt;",
    "Lsg/bigo/mobile/android/market/gp/GpErrorCode;",
    "Lcom/appsflyer/internal/m;",
}
present_runtime = set()
primary_runtime = set()
for base, _, files in os.walk(decoded):
    parts = os.path.relpath(base, decoded).split(os.sep)
    if not any(p == "smali" or p.startswith("smali_classes") for p in parts):
        continue
    is_primary = parts[0] == "smali"
    for fn in files:
        if not fn.endswith(".smali"):
            continue
        try:
            content = open(os.path.join(base, fn), encoding="utf-8", errors="replace").read()
        except OSError:
            continue
        match = class_re.search(content)
        if not match:
            continue
        descriptor = match.group(1)
        if descriptor in required_runtime:
            present_runtime.add(descriptor)
            if is_primary:
                primary_runtime.add(descriptor)
missing_runtime = required_runtime - present_runtime
missing_primary = {"Lcom/appsflyer/internal/m;"} - primary_runtime
if missing_runtime or missing_primary:
    details = []
    if missing_runtime: details.append("missing: " + ", ".join(sorted(missing_runtime)))
    if missing_primary: details.append("not in classes.dex: " + ", ".join(sorted(missing_primary)))
    raise SystemExit("Runtime class verification failed after pruning: " + "; ".join(details))

print("Promoted AppsFlyer classes to primary DEX:", moved_appsflyer)
print("Promoted MMKV classes to primary DEX:", moved_mmkv)
print("Kept DEX classes:", len(keep_classes))
print("Verified runtime classes:", ", ".join(sorted(present_runtime)))
print("Verified primary DEX runtime classes:", ", ".join(sorted(primary_runtime)))
print("Removed Smali classes:", removed_classes)
print("Kept native libraries (playback/auth allowlist):", ", ".join(sorted(retained)))
print("Omitted detected native candidates:", ", ".join(sorted(keep_native - retained)))
print("Removed native libraries:", removed_libs)
print("Removed unrelated assets:", removed_assets)
print("Removed ServiceLoader entries:", removed_service_entries)
