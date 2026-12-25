#!/usr/bin/env python3
"""Best-effort Java-source dependency closure for the Likee PCS/profile RPC path.

JADX output is used to map references to original DEX classes. This is a static
candidate set, not proof that reflection/JNI/runtime-selected dependencies are complete.
"""
import collections, os, re, sys, zipfile

apk, srcroot = sys.argv[1:3]
roots = [
    "com.yy.sdk.service.YYService", "com.yy.sdk.service.z",
    "video.like.vbs", "video.like.cas", "video.like.guj",
    "video.like.t9j", "video.like.u9j", "video.like.b3j", "video.like.c3j",
    "video.like.VideoPost", "m.x.common.pdata.VideoPost", "sg.bigo.live.manager.video.x",
    "sg.bigo.protox", "sg.bigo.titan.lbslinkd",
]
# Include service lifecycle, PCS request/response, video profile RPC, auth,
# signing, transport, and native loading code. The graph expands from exact roots.
java_files = []
for base, _, files in os.walk(srcroot):
    for fn in files:
        if fn.endswith(".java"):
            java_files.append(os.path.join(base, fn))

def fqcn(path, text):
    pkg = re.search(r"(?m)^package\s+([\w.]+)\s*;", text)
    cls = re.search(r"(?m)^\s*(?:public\s+|protected\s+|private\s+|abstract\s+|final\s+|static\s+)*?(?:class|interface|enum|record)\s+(\w+)", text)
    if not pkg or not cls: return None
    return pkg.group(1) + "." + cls.group(1)

sources, text_by_class = {}, {}
for p in java_files:
    try: t = open(p, encoding="utf-8", errors="replace").read()
    except OSError: continue
    c = fqcn(p,t)
    if c:
        sources[c] = p
        text_by_class[c] = t

# Resolve fully-qualified names, including obfuscated identifiers, against the
# classes actually emitted by JADX. Dotted tokens inside each source form edges.
edges = {c:set() for c in sources}
qualified_token = re.compile(r"(?<![\w$])(?:[A-Za-z_$][\w$]*\.)+[A-Za-z_$][\w$]*(?![\w$])")
for c,t in text_by_class.items():
    # Tokenize references once; exact lookup avoids quadratic source-file scans.
    for target in qualified_token.findall(t):
        if target != c and target in sources:
            edges[c].add(target)

found_roots = []
package_roots = {"sg.bigo.protox", "sg.bigo.titan.lbslinkd"}
for root in roots:
    if root in package_roots:
        found_roots.extend(c for c in sources if c.startswith(root + "."))
    else:
        found_roots.extend(c for c in sources if c == root or c.startswith(root + "$"))

# A fallback: JADX sometimes emits nested/renamed source classes but exact root
# source is absent. Report that explicitly rather than silently pretending found.
seen, queue = set(found_roots), collections.deque(found_roots)
while queue:
    cur = queue.popleft()
    for nxt in edges.get(cur, ()):
        if nxt not in seen:
            seen.add(nxt); queue.append(nxt)

# Package and native payload sizes from APK. The reference APK is universal;
# separate ABI totals so arm64 can be evaluated independently.
dex = collections.Counter()
native = collections.Counter()
assets = 0
with zipfile.ZipFile(apk) as z:
    for i in z.infolist():
        n,s = i.filename,i.file_size
        if re.fullmatch(r"classes(?:[0-9]+)?\.dex", os.path.basename(n)):
            dex[n] += s
        if n.startswith("lib/") and n.endswith(".so"):
            parts=n.split("/")
            if len(parts)>=3: native[parts[1]] += s
        if n.startswith("assets/"): assets += s

libnames=set()
for c in seen:
    t=text_by_class.get(c,"")
    libnames.update(re.findall(r'loadLibrary\s*\(\s*"([^"]+)"',t))
# Find likely JNI declarations and unresolved classes referenced through reflection.
reflection=collections.Counter()
for c in seen:
    t=text_by_class.get(c,"")
    for s in re.findall(r'"([A-Za-z_$][\w$]*(?:\.[A-Za-z_$][\w$]*){2,})"',t):
        if s not in sources and not s.startswith(("http.","https.")):
            reflection[s]+=1

def mib(n): return "%.2f MiB"%(n/1048576)
out=[]
out.append("LIKEE SDK / PROFILE-PCS STATIC DEPENDENCY CANDIDATES")
out.append("Source files parsed: %d"%len(sources))
out.append("Roots resolved: %d / %d"%(len(found_roots),len(roots)))
out.append("Closure classes: %d"%len(seen))
out.append("")
out.append("ROOT RESOLUTION")
for r in roots:
    matches=[c for c in found_roots if c==r or c.startswith(r+".")]
    out.append(("FOUND " if matches else "MISSING ") + r + ((" -> "+", ".join(matches)) if matches else ""))
out.append("")
out.append("CLOSURE CLASS COUNTS BY PACKAGE")
counts=collections.Counter(c.rsplit(".",1)[0] for c in seen)
for p,n in counts.most_common(100): out.append("%5d %s"%(n,p))
out.append("")
out.append("ALL CLOSURE CLASSES")
out.extend(sorted(seen))
out.append("")
out.append("APK DEX PAYLOAD (all classes are multidex; cannot assign exact byte size by source)")
out.append("Total DEX: "+mib(sum(dex.values())))
for n,s in dex.most_common(): out.append("%s %s"%(n,mib(s)))
out.append("")
out.append("NATIVE LIBRARIES BY ABI (total size)")
for abi,s in native.most_common(): out.append("%s %s"%(abi,mib(s)))
out.append("")
out.append("System.loadLibrary names found in closure: "+(", ".join(sorted(libnames)) or "none detected"))
out.append("Matching APK libraries by ABI:")
for abi in sorted(native):
    with zipfile.ZipFile(apk) as z:
        libs=[i for i in z.infolist() if i.filename.startswith("lib/"+abi+"/") and i.filename.endswith(".so")]
    matched=[i for i in libs if os.path.basename(i.filename)[:-3] in libnames]
    out.extend("  "+i.filename+" "+mib(i.file_size) for i in matched)
out.append("")
out.append("ASSETS total: "+mib(assets))
out.append("REFLECTION / STRING CLASS CANDIDATES (top 100; review manually)")
out.extend("%4d %s"%(n,s) for s,n in reflection.most_common(100))
out.append("")
out.append("LIMITATIONS")
out.append("- JADX source-reference graph misses reflection, JNI registration, XML manifest components, service-loader metadata, resources and runtime-selected modules.")
out.append("- DEX size is reported as a hard upper bound, not falsely apportioned to the closure.")
out.append("- Roots must be supplemented with Application startup/auth/token flow and exercised on-device.")
out.append("- A <=30 MiB APK cannot be claimed from this report alone; a selectively rebuilt APK and runtime test are required.")
print("\n".join(out))
