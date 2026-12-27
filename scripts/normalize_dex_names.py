#!/usr/bin/env python3
"""Renumber APK DEX entries contiguously after class pruning and DEX injection."""
import copy
import os
import re
import sys
import tempfile
import zipfile

if len(sys.argv) != 2:
    raise SystemExit("usage: normalize_dex_names.py APK")

apk = os.path.abspath(sys.argv[1])
pattern = re.compile(r"^classes(\d*)\.dex$")
with zipfile.ZipFile(apk, "r") as source:
    dex_entries = []
    seen = set()
    for info in source.infolist():
        match = pattern.fullmatch(info.filename)
        if not match:
            continue
        index = int(match.group(1)) if match.group(1) else 1
        if index in seen:
            raise SystemExit(f"Duplicate DEX index {index}: {info.filename}")
        seen.add(index)
        dex_entries.append((index, info))
    if not dex_entries or 1 not in seen:
        raise SystemExit("APK must contain classes.dex")
    dex_entries.sort(key=lambda item: item[0])
    mapping = {
        info.filename: ("classes.dex" if new_index == 1 else f"classes{new_index}.dex")
        for new_index, (_, info) in enumerate(dex_entries, start=1)
    }
    changed = [(old, new) for old, new in mapping.items() if old != new]
    fd, temp_path = tempfile.mkstemp(prefix=".dex-normalized-", suffix=".apk", dir=os.path.dirname(apk))
    os.close(fd)
    try:
        with zipfile.ZipFile(temp_path, "w") as target:
            target.comment = source.comment
            for info in source.infolist():
                data = source.read(info.filename)
                new_info = copy.copy(info)
                if info.filename in mapping:
                    new_info.filename = mapping[info.filename]
                    new_info.orig_filename = mapping[info.filename]
                target.writestr(new_info, data)
        os.replace(temp_path, apk)
    except Exception:
        if os.path.exists(temp_path):
            os.unlink(temp_path)
        raise

with zipfile.ZipFile(apk, "r") as check:
    names = {info.filename for info in check.infolist()}
    expected = ["classes.dex"] + [f"classes{i}.dex" for i in range(2, len(dex_entries) + 1)]
    actual = [name for name in expected if name in names]
    if actual != expected:
        raise SystemExit("DEX renumber verification failed")
print(f"Normalized {len(dex_entries)} DEX files; renamed {len(changed)} entries.")
for old, new in changed:
    print(f"  {old} -> {new}")
