#!/usr/bin/env python3
import collections, os, sys, zipfile
apk=sys.argv[1]
compressed=collections.Counter()
uncompressed=collections.Counter()
with zipfile.ZipFile(apk) as z:
    for i in z.infolist():
        n=i.filename
        if n.endswith(".dex"): k="DEX"
        elif n.startswith("lib/"): k="Native libraries"
        elif n.startswith("assets/"): k="Assets"
        elif n.startswith("res/"): k="Resources"
        elif n=="resources.arsc": k="Resource table"
        else: k="Other"
        compressed[k]+=i.compress_size
        uncompressed[k]+=i.file_size
size=os.path.getsize(apk)
print("Slimmed original-package APK size: %d bytes (%.2f MiB)"%(size,size/1048576))
print("%-20s %14s %14s"%("Category","ZIP bytes","Raw bytes"))
for k,v in compressed.most_common():
    print("%-20s %14d %14d"%(k,v,uncompressed[k]))
print("ZIP payload total: %d bytes; ZIP/container overhead: %d bytes"%(sum(compressed.values()),size-sum(compressed.values())))
