#!/usr/bin/env python3
"""Sanitize resource identifiers that legacy Apktool/AAPT cannot re-emit."""
import os, re, sys

root = sys.argv[1]
renamed = 0

def safe_component(value):
    value = value.replace("$", "_")
    if value in ("do", "if"):
        value = "_" + value
    return value

# Rename resource files and folders while preserving resource type and extensions.
for base, dirs, files in os.walk(root, topdown=False):
    for name in list(files):
        new = safe_component(name)
        if new != name:
            os.rename(os.path.join(base, name), os.path.join(base, new))
            renamed += 1
    for name in list(dirs):
        new = safe_component(name)
        if new != name:
            os.rename(os.path.join(base, name), os.path.join(base, new))
            renamed += 1

# Preserve all numeric resource IDs; only change symbolic names and XML references.
for base, _, files in os.walk(root):
    for fn in files:
        if not fn.endswith(".xml"): continue
        path = os.path.join(base, fn)
        try:
            text = open(path, encoding="utf-8").read()
        except (OSError, UnicodeDecodeError):
            continue
        text = re.sub(r'name="([^"]*)"', lambda m: 'name="' + safe_component(m.group(1)) + '"', text)
        text = re.sub(r'(@(?:\\+)?[A-Za-z0-9_]+)/\\$([A-Za-z0-9_$]+)', r'\\1/_\\2', text)
        text = re.sub(r'(@(?:\\+)?[A-Za-z0-9_]+/)(do|if)(?=[\s"\\)])', r'\\1_\\2', text)
        open(path, "w", encoding="utf-8").write(text)

print("Sanitized resource path/name entries:", renamed)
