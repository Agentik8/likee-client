# sign2 asset name resolved: libwbtable — 2026-12-22

## Exact AAssetManager_open name

The asset reader at `0x1487c` reaches the Android NDK asset APIs:
- `AAssetManager_fromJava` at `0x14912`;
- `AAssetManager_open` at `0x1491c`;
- `AAsset_getLength` at `0x14926`;
- `AAsset_getBuffer` at `0x1492e`;
- `AAsset_close` at `0x14940`.

At `0x14916`, the code loads a PC-relative literal from `0x1497c`, then adds the Thumb PC at `0x1491c`. The literal is `0xffff19b8`, so the resulting address is:

`0x1491c + 0xffff19b8 = 0x62d4`.

The NUL-terminated string at `.rodata:0x62d4` is exactly:

`libwbtable`

This is the filename passed as the second argument to `AAssetManager_open`. The third argument is `3`, i.e. `AASSET_MODE_BUFFER`, consistent with the subsequent `AAsset_getBuffer` call.

## Data path from asset to sign2 object

After opening the asset, the reader obtains its length and in-memory buffer pointer. It forms the begin/end range and passes that range to its output-span helper at `0x14980`.

The caller at `0x24640` then reads the begin/end pointers from its local span, computes `end - begin`, resolves the global object address to `0x55a44`, and calls:

`0x24754(object = 0x55a44, data = asset_begin, length = asset_length)`.

The parser uses the object's backing allocation at `+0x0c` and builds the tagged representation subsequently consumed by the sign2 dispatcher. Thus the exact asset name and the asset-to-parser call chain are statically established.

## What is not yet known

- The bytes contained in `assets/libwbtable` for the specific original APK build are not present in the static-analysis bundle currently available in this workspace; only the native library and its disassembly exports are present.
- The parser at `0x24754` is flattened/obfuscated, and its complete output representation has not yet been decoded.
- The exact 64-byte selected block and its relationship to the provider's 128-byte second-pass block remain unverified.

Do not confuse `libwbtable` with the separate `.rodata` string `Database` or `database` used elsewhere in the provider path. They are distinct strings with different call sites.

Static ELF/Thumb disassembly only. No runtime execution, asset extraction from an APK, dynamic memory inspection, or APK modification.
