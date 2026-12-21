# sign2 global payload is populated from an Android asset — 2026-12-22

## Direct producer call site

The function at `0x24640` is a loader/adapter around Android's asset manager. It obtains an asset-manager object through the process Java/context state, invokes the asset-reading helper at `0x1487c`, and receives a begin/end byte range in its local stack object.

At `0x24656`, the caller loads the two range pointers from `[sp]` and `[sp+4]`. It then loads the literal at `0x24698`, adds the Thumb PC value `0x24660`, and obtains exactly:

`0x24660 + 0x000313e4 = 0x55a44`.

At `0x24660`, it computes `length = end - begin` and calls:

`0x24754(object = 0x55a44, data = begin, length = end - begin)`.

This is a direct call-site proof that the parser helper `0x24754` receives the exact global object later consumed by the sign2 dispatcher, and that its input bytes originate from the Android asset-reading path.

## Asset-reader evidence

The helper at `0x1487c` uses Android asset-manager APIs, including `AAssetManager_fromJava`, `AAssetManager_open`, `AAsset_getLength`, `AAsset_getBuffer`, and `AAsset_close`. On success it exposes the asset's byte range to the caller. Thus the parser input is not a hardcoded string literal or an arbitrary heap buffer: it is data loaded from an APK asset.

The asset-name argument is supplied through a PC-relative/relocated literal near `0x1497c`; its exact decoded name is not yet resolved in this note. Do not infer the asset's filename or contents from the nearby `database` string; that is a separate literal used in the signing provider path.

## Parser and object dataflow

The parser `0x24754` receives:
- `r0 = 0x55a44` (global tagged object);
- `r1 = asset data begin`;
- `r2 = asset data length`.

It uses the backing allocation at object `+0x0c` and its flattened parser state machine to build tagged representation data. The sign2 dispatcher later passes the same object to `0x26fa4`, which selects inline or pointer-backed data and routes a 64-byte block through custom-IV transform `0x31948`.

This closes the previously missing producer boundary at the call-graph level: the global object's contents are derived from parsed Android asset bytes before the sign2 path consumes them.

## Remaining work

- Extract and inspect the bytes of `assets/libwbtable` from the exact reference APK (SHA-256 `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`). An automated GitHub Actions export has been added; its artifact is pending.
- Decode the parser state machine sufficiently to recover the exact tagged representation and selected 64-byte source block.
- Trace the resulting transformed block into the provider's 128-byte second-pass block and the final 20-byte truncation.
- Validate against original native `sign2` test vectors; static disassembly alone cannot establish runtime branch selection or output correctness.

Static ELF/Thumb disassembly only. No runtime execution, dynamic memory inspection, or APK modification.
