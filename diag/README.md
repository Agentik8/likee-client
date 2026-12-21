# Likee Diagnostic Collector 1.0.0

Separate diagnostic APK.

- Read-only snapshots of process status, mapped library paths, socket descriptors and kernel TCP/UDP tables.
- Periodic Logcat snapshots; common authorization headers, cookies, tokens, passwords, PIN fields and salts are redacted before writing.
- ZIP export into the collector's own app-specific directory.
- Root is used for read commands only. The collector does not modify Likee files, memory, firewall, routing or system settings.
- No packet payload capture and no PCAP in this build. TLS application data remains encrypted.
- No process attachment or method hooks. This build inventories loaded libraries but does not trace individual LBS/PCS calls.
- Redaction is best-effort; review logs locally before sharing.
- Default package name is a guess; enter the actual installed Likee package name.

Use: install, grant root, set package name, start collection, perform OTP actions in Likee, stop, export ZIP.
