# Likee Diagnostic Collector 1.1.0 — Video URL Trace

Separate diagnostic APK.

- Read-only snapshots of process status, mapped library paths, socket descriptors and kernel TCP/UDP tables.
- PID-filtered Logcat snapshots focused on video playback, feed, HTTP clients, CDN, media URL and network errors.
- Captures process UID/PID, socket file descriptors, kernel TCP/UDP endpoints and available per-UID TCP counters.
- Redacts common authorization headers, cookies, tokens, passwords, PIN fields, salts and sensitive URL query parameters before writing.
- ZIP export into the collector's own app-specific directory.
- Root is used for read commands only. The collector does not modify Likee files, memory, firewall, routing or system settings.
- No packet payload capture and no PCAP in this build. TLS application data remains encrypted.
- No process attachment or method hooks. This build inventories loaded libraries but does not trace individual LBS/PCS calls.
- Redaction is best-effort; review logs locally before sharing.
- Default package is `video.like` based on the supplied diagnostic capture; verify it against the installed app if `pidof` returns no PID.
- Logcat is filtered to the Likee PID; on Android builds that do not support `logcat --pid`, this section may be empty.
- Socket tables expose remote IP/port and connection state, not HTTP paths or decrypted HTTPS response bodies.

Use: install, grant root, set package name, start collection, open the feed, refresh it, play one video that fails to load, wait a few seconds, then repeat with one video that loads, stop, export ZIP.
