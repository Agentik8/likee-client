#!/usr/bin/env python3
"""Build a DEX-level dependency closure from apktool Smali output.

This is a static candidate graph for the original Likee SDK/profile PCS path.
It also records manifest components, JNI library names and class-level Smali
sizes. It is not a substitute for an on-device validation build.
"""
import collections, os, re, sys, zipfile, xml.etree.ElementTree as ET

apk, decoded = sys.argv[1:3]
roots = [
    "com.yy.sdk.service.YYService", "com.yy.sdk.service.z",
    "video.like.vbs", "video.like.cas", "video.like.guj",
    "video.like.t9j", "video.like.u9j", "video.like.b3j", "video.like.c3j",
    "video.like.mba", "video.like.enh", "video.like.h6a", "video.like.sp9",
    "video.like.t2i", "video.like.azc", "video.like.ue2", "video.like.o8a",
    "video.like.q4m", "video.like.a5m", "video.like.jm0", "video.like.e5b",
    "video.like.s23", "video.like.ktd",
    "m.x.common.pdata.VideoPost", "sg.bigo.live.manager.video.x",
    "sg.bigo.sdk.exchangekey.SignUtil",
    "sg.bigo.protox.y", "sg.bigo.titan.lbslinkd.protox.protoxwrapper.linkd.y",
    "sg.bigo.titan.lbslinkd.protox.ProtoXImpl", "sg.bigo.titan.lbslinkd.protox.protoxwrapper.linkd",
    "androidx.core.app.CoreComponentFactory",
    "com.yy.sdk.module.userinfo.SecurityPacketEncodeType",
    "com.yy.sdk.module.userinfo.IAppUserManager", "com.yy.sdk.client.IYYClient",
    "video.like.chb", "video.like.dhb", "video.like.yk3", "video.like.mnq",
    "video.like.b0d", "sg.bigo.live.uid.Uid",
    "sg.bigo.live.login.MailLoginViewManger", "sg.bigo.live.login.LoginHelperKt",
    "sg.bigo.live.login.LoginActivity", "sg.bigo.live.login.QuickLoginActivity",
    "sg.bigo.maillogin.pwdLogin.MailPasswordLoginActivity",
    "sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity",
    "com.yy.iheima.login.LoginByAllActivity",
    "com.yy.iheima.login.CountrySelectionActivity", "com.yy.iheima.login.PinCodeVerifyActivity",
    "com.yy.iheima.login.PinCodeVerifyActivityV2",
    "com.yy.iheima.login.phoneverifychannel.AutoFillPinCodeProxyActivity",
    "com.yy.iheima.login.nonormal.NonormalDeviceVerifyChannelActivity",
    "com.yy.iheima.login.nonormal.NonormalDeviceVerifyActivity",
    "sg.bigo.sdk.network.util.DFData", "sg.bigo.sdk.network.util.y",
    "sg.bigo.sdk.network.util.w", "sg.bigo.sdk.network.util.z",
    # MyApplication.attachBaseContext may launch this integrity diagnostic.
    "sg.bigo.live.dynamicfeature.abnormal.AbnormalApkActivity",
    # GpDelegate is called during MyApplication.attachBaseContext; include its
    # obfuscated video.like dependencies (for example video.like.lc9) in the
    # startup closure rather than preserving only the named SDK package.
    "sg.bigo.mobile.android.market.gp.GpDelegate",
]
package_roots = set()
smali_files = []
for base, _, files in os.walk(decoded):
    rel_parts = os.path.relpath(base, decoded).split(os.sep)
    if not any(part == "smali" or part.startswith("smali_classes") for part in rel_parts):
        continue
    for fn in files:
        if fn.endswith(".smali"):
            smali_files.append(os.path.join(base, fn))

def desc(name):
    return "L" + name.replace(".", "/") + ";"

sources, texts, byte_sizes, dex_dir = {}, {}, {}, {}
for path in smali_files:
    try:
        text = open(path, encoding="utf-8", errors="replace").read()
    except OSError:
        continue
    m = re.search(r"(?m)^\.class\s+.*?\s+(L[^;]+;)", text)
    if not m:
        m = re.search(r"(?m)^\.class\s+(L[^;]+;)", text)
    if not m:
        continue
    cls = m.group(1)
    sources[cls] = path
    texts[cls] = text
    byte_sizes[cls] = os.path.getsize(path)
    rel_parts = os.path.relpath(path, decoded).split(os.sep)
    dex_dir[cls] = next((part for part in rel_parts if part == "smali" or part.startswith("smali_classes")), "?")

# Manifest-defined app entry points and components are important roots for a
# slimmed original-package build. Relative component names are package-resolved.
manifest_roots, manifest_rows, startup_roots = [], [], []
manifest_path = os.path.join(decoded, "AndroidManifest.xml")
try:
    tree = ET.parse(manifest_path)
    root_el = tree.getroot()
    package = root_el.attrib.get("package", "")
    android_ns = "{http://schemas.android.com/apk/res/android}"
    app = root_el.find("application")
    if app is not None:
        for tag in ("application", "activity", "activity-alias", "service", "receiver", "provider"):
            nodes = [app] if tag == "application" else app.findall(tag)
            for node in nodes:
                name = node.attrib.get(android_ns + "name", "")
                if not name: continue
                full = name
                if full.startswith("."): full = package + full
                elif "." not in full: full = package + "." + full
                manifest_roots.append(desc(full))
                if tag in ("application", "service", "receiver", "provider"):
                    startup_roots.append(desc(full))
                manifest_rows.append((tag, full, node.attrib.get(android_ns + "process", "")))
except Exception as e:
    manifest_rows.append(("ERROR", str(e), ""))

edges = {c:set() for c in sources}
descriptor_re = re.compile(r"L[^;\s]+;")
for cls, text in texts.items():
    for target in descriptor_re.findall(text):
        if target != cls and target in sources:
            edges[cls].add(target)

seed = set()
root_resolution = []
for name in roots:
    base = desc(name)
    matches = [c for c in sources if c == base or c.startswith(base[:-1] + "$")]
    seed.update(matches)
    root_resolution.append((name, matches))
manifest_found = [c for c in startup_roots if c in sources]

seen, queue = set(seed), collections.deque(seed)
while queue:
    cur = queue.popleft()
    for nxt in edges.get(cur, ()):
        if nxt not in seen:
            seen.add(nxt)
            queue.append(nxt)

# More selective method-level call graph. Root classes contribute all methods;
# manifest startup components contribute only Android lifecycle entry points.
method_map, method_calls, method_types = {}, {}, {}
method_ref_re = re.compile(r"(L[^;]+;)->([^\s(]+)(\([^)]*\)[^\s,]+)")
lifecycle_names = {"attachBaseContext", "onCreate", "onBind", "onStartCommand",
                   "onReceive", "onTaskRemoved", "query", "insert", "update",
                   "delete", "call", "onTerminate"}
for cls, text in texts.items():
    current_signature, current_lines = None, []
    for line in text.splitlines():
        stripped = line.strip()
        if stripped.startswith(".method "):
            current_signature = stripped.split()[-1]
            current_lines = [line]
        elif current_signature is not None:
            current_lines.append(line)
            if stripped == ".end method":
                body = "\n".join(current_lines)
                key = (cls, current_signature)
                method_map[key] = body
                method_calls[key] = set((m.group(1), m.group(2) + m.group(3)) for m in method_ref_re.finditer(body))
                method_types[key] = set(t for t in descriptor_re.findall(body) if t in sources)
                current_signature, current_lines = None, []

method_seeds = set()
for cls in seed:
    method_seeds.update(key for key in method_map if key[0] == cls)
for cls in manifest_found:
    for key in method_map:
        if key[0] == cls and key[1].split("(", 1)[0] in lifecycle_names:
            method_seeds.add(key)

reachable_methods, method_queue = set(method_seeds), collections.deque(method_seeds)
method_classes = set(seed) | set(manifest_found)
while method_queue:
    key = method_queue.popleft()
    method_classes.add(key[0])
    method_classes.update(method_types.get(key, ()))
    for owner, signature in method_calls.get(key, ()):
        target = (owner, signature)
        if owner in sources: method_classes.add(owner)
        if target in method_map and target not in reachable_methods:
            reachable_methods.add(target)
            method_queue.append(target)
    # Class initialization is triggered by static calls, object creation and static field reads.
    block = method_map.get(key, "")
    init_owners = set(re.findall(r"(?m)^\s*sget(?:-wide|-object|-boolean|-byte|-char|-short)?\s+[^,]+,\s*(L[^;]+;)->", block))
    init_owners.update(re.findall(r"(?m)^\s*invoke-static(?:/range)?\s+\{[^}]*\},\s*(L[^;]+;)->", block))
    init_owners.update(re.findall(r"(?m)^\s*new-instance\s+[^,]+,\s*(L[^;]+;)", block))
    for owner in init_owners:
        init = (owner, "<clinit>()V")
        if init in method_map and init not in reachable_methods:
            reachable_methods.add(init)
            method_queue.append(init)

# APK payload inventory and native libraries by ABI.
dex_sizes, native_sizes, native_paths = collections.Counter(), collections.Counter(), collections.defaultdict(list)
assets = 0
with zipfile.ZipFile(apk) as z:
    for info in z.infolist():
        n, size = info.filename, info.file_size
        base = os.path.basename(n)
        if re.fullmatch(r"classes(?:[0-9]+)?\.dex", base):
            dex_sizes[base] += size
        if n.startswith("lib/") and n.endswith(".so"):
            parts = n.split("/")
            if len(parts) >= 3:
                native_sizes[parts[1]] += size
                native_paths[parts[1]].append((n, size))
        if n.startswith("assets/"):
            assets += size

available_libs = {os.path.basename(path)[:-3] for items in native_paths.values() for path, _ in items}
libnames = set()
asset_names = set()
reflection = collections.Counter()
for method_key in reachable_methods:
    text = method_map.get(method_key, "")
    string_values = re.findall(r'"([^"]+)"', text)
    for value in string_values:
        candidate = value if value in available_libs else "lib" + value
        if candidate in available_libs: libnames.add(candidate)
        for match in re.findall(r'(lib[^/\s"]+)\.so', value):
            if match in available_libs: libnames.add(match)
    asset_names.update(value for value in string_values if re.search(r"(?:libwbtable|\.so|\.dat)", value, re.I))
    for value in re.findall(r'"([A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*){2,})"', text):
        target = desc(value)
        if target not in sources and not value.startswith(("http.", "https.")):
            reflection[value] += 1

def mib(n): return "%.2f MiB" % (n / 1048576)
out = []
out.append("LIKEE SDK / PROFILE-PCS DEX DEPENDENCY CANDIDATES")
out.append("Smali classes parsed: %d" % len(sources))
out.append("Startup manifest classes resolved to DEX (reported separately, not seeded): %d / %d" % (len(manifest_found), len(startup_roots)))
out.append("Closure seed classes (explicit SDK roots only): %d" % len(seed))
out.append("Transitive class-reference closure (coarse upper bound): %d" % len(seen))
out.append("Coarse closure Smali text size: %s" % mib(sum(byte_sizes.get(c,0) for c in seen)))
out.append("Parsed Smali methods: %d" % len(method_map))
out.append("Seed methods: %d" % len(method_seeds))
out.append("Method-level reachable methods: %d" % len(reachable_methods))
out.append("Method-level reachable classes: %d" % len(method_classes))
out.append("Method-level Smali text size (rough indicator, not DEX bytes): %s" % mib(sum(byte_sizes.get(c,0) for c in method_classes)))
out.append("")
out.append("ROOT RESOLUTION")
for name, matches in root_resolution:
    out.append(("FOUND " if matches else "MISSING ") + name + ((" -> " + ", ".join(x[1:-1].replace("/",".") for x in matches[:12])) if matches else ""))
out.append("")
out.append("MANIFEST COMPONENTS")
for tag, name, process in manifest_rows:
    out.append("%-16s %-72s %s" % (tag, name, process))
out.append("")
out.append("METHOD-LEVEL CLASSES BY DEX")
counts = collections.Counter(dex_dir.get(c, "?") for c in method_classes)
for dex, count in counts.most_common():
    size = sum(byte_sizes.get(c,0) for c in method_classes if dex_dir.get(c) == dex)
    out.append("%-20s %6d classes  smali=%s" % (dex, count, mib(size)))
out.append("")
out.append("METHOD-LEVEL CLASSES BY PACKAGE")
pkg_counts = collections.Counter(c[1:-1].rsplit("/",1)[0].replace("/",".") for c in method_classes)
for pkg, count in pkg_counts.most_common(100):
    out.append("%5d %s" % (count, pkg))
out.append("")
out.append("ALL METHOD-LEVEL CLASS DESCRIPTORS")
out.extend(sorted(method_classes))
out.append("")
out.append("ORIGINAL APK DEX PAYLOAD")
out.append("Total DEX: " + mib(sum(dex_sizes.values())))
for name, size in dex_sizes.most_common():
    out.append("%s %s" % (name, mib(size)))
out.append("")
out.append("NATIVE LIBRARIES BY ABI")
for abi, size in native_sizes.most_common():
    out.append("%s %s" % (abi, mib(size)))
out.append("System.loadLibrary names in closure: " + (", ".join(sorted(libnames)) or "none detected"))
out.append("Matching libraries:")
for abi, items in sorted(native_paths.items()):
    for path, size in items:
        if os.path.basename(path)[:-3] in libnames:
            out.append("  %s %s" % (path, mib(size)))
out.append("")
out.append("ASSETS total: " + mib(assets))
out.append("Asset/native string references: " + (", ".join(sorted(asset_names)) or "none detected"))
out.append("REFLECTION CLASS-LIKE STRINGS (top 100)")
out.extend("%4d %s" % (count, value) for value, count in reflection.most_common(100))
out.append("")
out.append("LIMITATIONS")
out.append("- Method-level graph follows decoded invoke targets and types in reachable methods; reflection, JNI registration, native callbacks and server-selected modules remain possible hidden dependencies.")
out.append("- Manifest component inventory is reported separately; application/service/receiver/provider lifecycle methods seed the method graph. Dynamic service registration, XML metadata and SDK startup configuration still require manual review.")
out.append("- Smali text size is a rough relative measure, not an exact APK size prediction. DEX rebuild and compression change sizes.")
out.append("- The Viewer must retain original package identity if the SDK service-token request binds its device ID to packageName; this needs runtime confirmation.")
out.append("- <=30 MiB is only proven after a slim APK is rebuilt, signed, installed and tested for profile RPC + MP4 playback.")
open("closure-classes.txt", "w", encoding="utf-8").write("\n".join(sorted(method_classes)) + "\n")
open("native-libraries.txt", "w", encoding="utf-8").write("\n".join(sorted(libnames)) + "\n")
open("asset-references.txt", "w", encoding="utf-8").write("\n".join(sorted(asset_names)) + "\n")
print("\n".join(out))
