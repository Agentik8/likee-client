#!/usr/bin/env python3
import collections, os, sys, zipfile
apk=sys.argv[1]
totals=collections.Counter()
with zipfile.ZipFile(apk) as z:
    for i in z.infolist():
        n=i.filename
        if n.endswith(".dex"): k="DEX"
        elif n.startswith("lib/"): k="Native libraries"
        elif n.startswith("assets/"): k="Assets"
        elif n.startswith("res/"): k="Resources"
        elif n=="resources.arsc": k="Resource table"
        else: k="Other"
        totals[k]+=i.file_size
print("Slimmed original-package APK size: %d bytes (%.2f MiB)"%(os.path.getsize(apk),os.path.getsize(apk)/1048576))
for k,v in totals.most_common():
    print("%-20s %12d bytes (%.2f MiB)"%(k,v,v/1048576))
