# libwbtable native asset-reader cross-reference audit — 2026-12-22

## Native file-access inventory

The disassembly of the reference `libexchangekey.so` contains exactly one direct call site to `AAssetManager_open`:

- `0x1491c` calls `AAssetManager_open`;
- the name argument resolves to `libwbtable`;
- mode argument is 3 (`AASSET_MODE_BUFFER`);
- the same loader obtains length and buffer, calls parser `0x24754`, then closes the asset.

There are no other direct call sites to `AAssetManager_open`, `AAssetManager_openDir`, `AAsset_getBuffer`, or `AAsset_getLength` in this library.

The only direct `fopen`/`fread` call site is the already identified entropy callback at `0x2be48`, which reads `/dev/urandom`. The disassembly has no direct call sites to `mmap`, POSIX `open`, or POSIX `read`.

## Consequence for the trailing 0x50000 bytes

Within this native library, the only observed Android asset read is the `libwbtable` path. Its parser materializes the 4-byte header and copies exactly 0x5400 bytes from offset 4 into the global backing buffer.

No second native asset-open/read path was found in this shared object that could independently consume `libwbtable[0x5404:0x55404]`.

This narrows the likely possibilities but does not settle them:
- the tail may be unused by this native library;
- it may be consumed by another library or Java-side loader;
- it may be intentionally retained as opaque/decoy payload;
- the asset may be shared with a component not included in this single-library trace.

Do not state that the tail is globally unused until the APK's other native libraries and Java asset access are checked.

## Evidence boundary

This audit is a static call-site inventory of the extracted `libexchangekey.so`; it is not a whole-APK asset-access audit. The direct link from the copied 0x5400-byte prefix to the final sign2 provider's second-pass block also remains unproven.
