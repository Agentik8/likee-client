# libwbtable asset extraction and first-pass inspection — 2026-12-22

## Extraction result

The reference APK was downloaded by the GitHub Actions workflow and verified against the pinned APK SHA-256:

`ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`.

The workflow extracted the exact archive member:

`assets/libwbtable`

The exported binary is 349,188 bytes (`0x55404`) with SHA-256:

`d6e5ce9f6d0a9d89b784e1ab6bf60c5371b4fe43b92bf76a8892259f0eea38ec`

The Actions artifact `likee-signature-native-trace` (ID `17486215354`) contains:
- `libwbtable.bin` — exact extracted bytes;
- `libwbtable.sha256` — checksum;
- `libwbtable.hex.txt` — byte-for-byte hex dump;
- the native library and Thumb disassembly used for parser analysis.

## Initial binary observations

- The file has no recognized standard container/magic signature at offset zero; `file` classifies it as generic data.
- The first bytes are `f6 38 82 06 68 18 e8 87 bf d8 8b 2d 1c 04 20 b3`.
- All 256 byte values occur in the file.
- A whole-file byte-frequency entropy estimate is approximately 7.99978 bits/byte.
- No repeated 256-, 1024-, 4096-, 16384-, or 65536-byte aligned blocks were found.
- These observations are consistent with high-entropy/obfuscated or encrypted data, but do not by themselves prove encryption, identify a cipher, or establish that the whole file is one flat ciphertext.

## Parser relationship

The asset reader calls `AAssetManager_open` with the resolved name `libwbtable` and buffer mode, then passes the returned begin pointer and byte length to `0x24754`.

The parser:
- receives the global object at `0x55a44`;
- allocates/uses a `0x5400`-byte backing region at object offset `+0x0c`;
- runs a flattened state machine with many opaque 32-bit state constants;
- writes tagged/compact-object fields, including inline representation branches and pointer-backed object state.

The current disassembly slice confirms the parser's state-machine shape but does not yet reveal a trustworthy file grammar, key schedule, decryption primitive, or decoded output. Do not label the file as a database, key table, or a specific cipher without additional evidence.

## Next static-analysis targets

1. Recover every read from the asset cursor inside `0x24754`, including byte/word widths and bounds checks.
2. Reconstruct the flattened state transitions and map them to parser operations.
3. Identify the first decoded values written into the `0x5400` backing store and the tagged global object.
4. Trace the selected 64-byte source into `0x26fa4`, then connect it to the provider's 128-byte second-pass block and final 20-byte truncation.
5. Keep conclusions separate from hypotheses until the decoded asset structure is independently validated.

Static analysis only. No runtime vectors, dynamic memory inspection, or signer compatibility validation were performed.
