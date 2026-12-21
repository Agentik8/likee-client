# Likee profile video protocol — reverse-engineering notes

**Status:** protocol path identified; authenticated HTTP request is not yet reproducible in this client.  
**Scope:** server-side profile video retrieval only. This document does not describe or investigate local media caches.

## 1. Why the current REST path is insufficient

The client's existing REST calls to `/likee-activity-flow-micro/...` can return profile-video metadata, but sampled `getUserVideo` responses have `videoUrl: null`. The square-feed and `getVideoInfo` calls have repeatedly returned Likee error `52010` ("system busy"). This is why the current REST parser cannot reliably obtain playable server URLs.

The original Likee Android application uses a separate internal RPC protocol for profile posts. The RPC response contains `VideoPost[]`; the original app maps the protobuf video URL field into its player model.

## 2. Confirmed request path in the original application

Relevant original-app classes:

- `sg.bigo.live.community.mediashare.puller.i0` — profile-post puller; builds pagination and tab parameters.
- `sg.bigo.live.manager.video.x` — request builder and callback dispatch.
- `video.like.t9j` — request model for `PCS_KKBatchGetVideoPost`.
- `video.like.u9j` — response model `PCS_KKBatchGetVideoPostRes`.
- `video.like.enh` — transport dispatcher; chooses the YY/Linkd transport or HTTP fallback.
- `video.like.guj` — HTTP fallback implementation.
- `sg.bigo.live.manager.video.x.l` — response callback.

The profile puller calls `x.W(...)`, which constructs a `t9j` request and submits it through `enh.x().w(0, request, callback)`.

### Request parameters assembled by the profile puller

| Parameter | Meaning / observed behavior |
|---|---|
| `uid` | Profile owner's Likee UID |
| `tabType` | `0` for user posts; `1` for liked videos |
| `count` | Usually 30; an alternate path uses 12 |
| `last_postId` | Numeric pagination cursor |
| `reserve` | Additional pagination/reservation value |
| `is_reserve` | Reservation-mode flag |
| recommendation group | Optional context, depending on the caller |
| compatibility flags | Optional feature flags, depending on settings |

The puller processes response pagination fields including `is_end`, `reserve`, `constructing_list`, and `next_postid`.

Observed optional `otherValue` entries include:

- `use_title_cover=1`
- `support_picture=1`
- `support_superfollow=1` when enabled
- `support_short_play=1` conditionally
- `get_top_post=1` for selected modes

These flags are conditional; do not assume every request sends all of them.

## 3. RPC request model

Request class: `video.like.t9j`

- RPC name: `PCS_KKBatchGetVideoPost`
- RPC ID: `828189` (`0xCA31D`)
- Compatibility base: `i5b`, which extends `IProtocolCompat32`
- `v8b.y()` maps tab type 0 to `USER_POST_VIDEO` and 1 to `USER_LIKE_VIDEO`.

Observed request fields:

| Field | Type | Default / notes |
|---|---|---|
| `uid` | `Uid` | Invalid UID by default; must be populated |
| `seqId` | int | Sequence ID |
| `tabType` | byte | 0 = posts, 1 = liked videos |
| `count` | int | Number of posts |
| `last_postId` | long | Pagination cursor |
| `platform` | int | Default 1 |
| `clientVersionCode` | int | Filled from app version provider |
| `otherValue` | map<string,string> | Optional request flags |

The JSON marshaller emits these keys:

```json
{
  "uid": "...",
  "seqId": 0,
  "tabType": 0,
  "count": 30,
  "last_postId": 0,
  "reqFrom": 0,
  "platform": 1,
  "clientVersionCode": 0,
  "otherValue": {}
}
```

This is a structural example, not a ready-to-send request. Real UID, sequence, client version and optional values must come from the runtime context.

The binary marshaller writes the fields in this order: UID, sequence ID, tab type, count, last post ID, request-origin byte (0), platform, client version, then the set/map payloads.

## 4. Response model and video URL path

Response class: `video.like.u9j`

- RPC name: `PCS_KKBatchGetVideoPostRes`
- RPC ID: `828445`
- Response fields: `code`, `uid`, `seqId`, `tabType`, `posts`, `otherVal`.
- JSON parsing reads root `code`; when it is 0, it reads `result.uid`, `result.seqId`, `result.tabType`, `result.posts`, and `result.otherVal`.
- Each item in `result.posts` is parsed as a `VideoPost`.
- The response model reports success for code 0 or 200.

The profile callback forwards tab type, posts and `otherVal` into `kvd.J(...)`. The profile puller converts returned proto posts with `VideoSimpleItem.readFromProto(...)` and then to the app's `VideoPost` model.

The original app's model path confirms that the protobuf `VideoPost` video URL field is mapped into `VideoSimpleItem.video_url` / detail-model `videoUrl`, which is subsequently supplied to the player. Therefore the profile RPC response is the relevant server-data source for playable URLs.

## 5. HTTP fallback transport

When the YY service connection is unavailable and the URI is eligible for HTTP fallback, `enh` routes the request through `guj`.

Observed endpoint:

```
https://welogapi.bigo.sg/welog_http2yy_ex
```

The HTTP fallback wraps the serialized RPC request in an envelope with these fields:

| Field | Source / purpose |
|---|---|
| `body` | JSON from `request.marshallJson()` |
| `fromUid` | Runtime UID from `yk3.A()`, masked to unsigned 32-bit |
| `token` | Service token obtained through the internal Likee service context |
| `token_ext` | Empty string in the observed code path |
| `uri` | Encoded RPC URI from `azc.z(request.uri())` |
| `ts` | `SystemClock.elapsedRealtime()` |
| `sign_ver` | `SignUtil.getSignVersion()` |
| `sign` | Native-backed signature over request body, token and timestamp |

Conceptually, the signature input assembled by the Java wrapper is:

```
body + token + timestamp
```

The bytes are passed to `SignUtil.sign2(byte[])` through a safe native-call wrapper; the returned bytes are rendered as hexadecimal. This is not sufficient information to reproduce the signature independently: the exact native implementation, signing version and runtime token are required.

The HTTP fallback also uses the app's runtime sequence provider (`s1l`) to assign a sequence ID before sending the request.

## 6. Authentication and transport dependencies

The HTTP envelope depends on app-internal runtime state:

1. **Service token:** obtained through `vbs.G()` and the service-token accessor (`dhb.Cf()`).
2. **Sender UID:** obtained from `yk3.A()`.
3. **Sequence ID:** assigned through the Linkd sequence provider (`s1l`).
4. **Signing version:** supplied by `SignUtil.getSignVersion()`.
5. **Signature:** computed through `SignUtil.sign2(byte[])` in `libexchangekey.so`.
6. **RPC URI encoding:** supplied by `azc.z(...)`.

Consequently, the endpoint and envelope alone do not make this a public unauthenticated API. Replaying a guessed JSON body without the correct token, sequence and signature is not a valid implementation.

## 7. What is established vs. still unknown

### Established from original-app code

- The profile-post request is `PCS_KKBatchGetVideoPost` (RPC 828189).
- Its response is `PCS_KKBatchGetVideoPostRes` (RPC 828445).
- The request includes UID, tab type, count and pagination cursor.
- The response contains a list of protobuf `VideoPost` objects.
- The original app maps the protobuf video URL into its player model.
- The dispatcher has a YY/Linkd transport and an HTTP fallback.
- The HTTP fallback endpoint and envelope field names are identified.
- The signature wrapper combines body, token and elapsed-realtime timestamp before calling `SignUtil.sign2(byte[])`.
- The JNI wrapper converts the native result back into a Java `byte[]`; `guj` subsequently hex-encodes those bytes.

### Not yet established / not implemented in this client

- Exact native algorithm and output semantics of `SignUtil.sign2`.
- Whether `sign2` uses the exchange-key/white-box path or a legacy path for a particular runtime configuration.
- Full implementation and runtime behavior of `SignUtil.getSignVersion()`.
- How to obtain a valid service token outside the original app's service context.
- Whether additional HTTP headers, device identifiers or anti-abuse checks are required.
- A complete request/response capture from a live authenticated original-app session.
- A tested implementation of this RPC in Likee Viewer.

Until these are resolved, do not treat the sample JSON as a working API call and do not claim that the current client can fetch playable video URLs through this route.

## 8. Suggested implementation sequence

1. Finish tracing the native signing mode selection and initialization dependencies.
2. Confirm the HTTP envelope against a real request generated by the original app, with secrets redacted.
3. Confirm the server response shape and the exact `VideoPost` URL field using a successful response.
4. Implement the RPC transport behind a separate API method; keep the existing REST metadata path isolated.
5. Add pagination and tab handling (`USER_POST_VIDEO` / `USER_LIKE_VIDEO`).
6. Validate that returned URLs are server-hosted, reachable and playable before wiring them into the player.

## 9. Reverse-engineering source map

The findings were extracted from the original Likee Android APK (package `video.like`, version `5.52.1`) using JADX/Smali inspection. Key classes to search in a decompilation:

- `sg/bigo/live/community/mediashare/puller/i0`
- `sg/bigo/live/manager/video/x`
- `video/like/t9j`
- `video/like/u9j`
- `video/like/enh`
- `video/like/guj`
- `video/like/s1l`
- `video/like/i5b`
- `com/yy/sdk/module/videocommunity/data/VideoSimpleItem`
- `VideoDetailDataSource.DetailData`

The exact line numbers can vary between JADX versions and decompilation settings.

## 10. Follow-up trace: authentication and signature details

Workflow run [50891035572](https://github.com/Agentik8/likee-client/actions/runs/50891035572) completed successfully. Its exported decompilation clarifies several runtime dependencies and corrects one earlier shorthand description.

### Service token and sender UID

- The HTTP fallback's nested token provider calls `vbs.G()` to obtain the service binder, then calls `dhb.Cf()`. The returned byte array is converted directly to a Java `String` and cached by the provider.
- `yk3.A()` delegates to `yk3.B()`; `B()` calls `vbs.G()`, then `dhb.D()`, and wraps the returned value as a `Uid`. If the service is unavailable, the code returns an invalid UID or raises the service-unbound exception handled by the caller.
- Thus both token and sender identity are supplied by the authenticated Likee/YY service context, not by the public profile REST endpoints.

### Signature: important distinction

The trace shows:

- `SignUtil` loads native libraries `c++_shared` and `exchangekey`.
- `SignUtil.getSignVersion()` is a native method.
- The HTTP fallback builds the UTF-8 string `body + token + elapsedRealtimeTimestamp`, then calls `RunUtil.safelyRun(new huj(...))` to populate the signature byte array.
- `mnq.y(length, bytes)` only converts bytes to lowercase hexadecimal. It is not the cryptographic signing operation itself.
- The exported Java source does not expose the implementation of the `huj` runnable's signing operation. The native library and/or runtime signing component therefore remain the unresolved part.

Accordingly, the accurate description is **native/runtime-backed signature generation followed by hex encoding**. It is not accurate to say that `mnq.y` itself calculates the signature.

### Request body construction and HTTP headers

The fallback creates a JSON request body using the JSON media type (`application/json`) and posts it to the fixed fallback URL through the app's HTTP client. In the inspected `h6a.z(...)` builder path, the request body and URL are set directly; the exported excerpt does not show a special per-request authorization header being added. Authentication is carried in the JSON envelope. This does not rule out defaults or interceptors configured in the shared HTTP client.

### Current implementation boundary

The trace has now established where token and UID come from, that the signing-version getter is native, and that the actual signing work is delegated through `huj`. It still does **not** provide a safe, standalone recipe for generating a valid signature or obtaining the service token outside the original app runtime. No production request should be synthesized from the envelope alone.

## 11. Follow-up trace: exact Java-to-native signing call

Workflow run [50893261837](https://github.com/Agentik8/likee-client/actions/runs/50893261837) completed successfully and exported the `huj` runnable, `SignUtil` declarations, and the native symbol inventory.

The previous section can now be made more precise:

1. `guj.u(timestamp, body, token)` constructs the UTF-8 input `body + token + timestamp`.
2. It creates a one-element byte-array holder and calls `RunUtil.safelyRun(new huj(holder, input))`.
3. `huj.run()` executes `SignUtil.sign2(input.getBytes("utf-8"))` and stores the returned bytes in the holder.
4. After the runnable completes, `guj.u()` converts the returned signature bytes to lowercase hexadecimal using `mnq.y(length, bytes)`.

This confirms that **`SignUtil.sign2(byte[])` is the exact native entry point used for the HTTP fallback signature**. `mnq.y` remains only a byte-to-hex conversion routine.

### Native library evidence

The original APK includes `libexchangekey.so`. Its exported JNI symbol inventory includes:

- `Java_sg_bigo_sdk_exchangekey_SignUtil_sign2`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_sign3`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_signWeb`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_getSignVersion`
- `Java_sg_bigo_sdk_exchangekey_SignUtil_getSignLen`

The symbol table confirms these native methods are implemented in the bundled library, but the Java trace and symbol names alone do not reveal the cryptographic algorithm, key material, signature format, or whether the native routine depends on additional initialized app state. `SignUtil` also loads `c++_shared` and `exchangekey` and initializes its native context from the Android application context.

### Updated status

**Now confirmed:** the exact signing call chain ends at `SignUtil.sign2(byte[])` in `libexchangekey.so`; its output is hex-encoded for the envelope's `sign` field.

**Still unresolved:** the native signing algorithm and runtime prerequisites; obtaining the service token and sender UID from the internal service; and validating a complete request against a live authenticated session. The app client still has no tested implementation of this RPC, and no APK behavior has changed as a result of this analysis.

## 12. Native signing initialization and mode selection

The follow-up Java trace confirms the initialization sequence around SignUtil:

- SignUtil loads `c++_shared` and `exchangekey`.
- It obtains the application context through the Likee runtime (`gn0.w()`) and calls the native `SignUtil.setContext(context)` when available.
- It then calls `SignUtil.setUseOldSign(z.b())`.
- `z.b()` selects the old-sign mode when no exchange-key configuration provider is registered, when the native-crash preference is set, or when the white-box-sign preference is disabled. The relevant preferences include `key_exchangekey_native_crash` and `key_exchangekey_whitebox_switch`.
- Startup initialization separately reads `key_exchangekey_ecdhv2_switch_2` and sets the next exchange-key protocol version accordingly. The exchange-key startup task initializes the `TcpNativeExchangeKeyImpl` path when requested.

`TcpNativeExchangeKeyImpl` is the separate TCP/Linkd exchange-key component. It initializes its native context with the app version (7347 in the inspected APK), selects an exchange-key protocol version, and creates a native key-exchanger instance. This is evidence of broader native exchange-key infrastructure, but it does not prove that `SignUtil.sign2()` directly uses that TCP key exchanger for each HTTP signature.

### Native ELF inspection

The bundled `libexchangekey.so` in this APK is an ARM 32-bit ELF shared object and is stripped. Its dynamic symbol table still exposes JNI entry points including `SignUtil.sign2`, `sign3`, `getSignVersion`, `setContext`, and `setUseOldSign`. Exported symbols establish the native boundary, but symbol names alone do not disclose the implementation.

## 13. Thumb disassembly: JNI wrapper and native-core boundaries

Workflow run [50895347825](https://github.com/Agentik8/likee-client/actions/runs/50895347825) completed successfully. The workflow now emits a second disassembly using the explicit `thumbv7a-linux-androideabi` target. This resolves the earlier ambiguity caused by reading ARM/Thumb code with the default disassembler mode.

### JNI wrapper behavior

The Thumb listing shows that `Java_sg_bigo_sdk_exchangekey_SignUtil_sign2` and `sign3` have nearly identical JNI marshalling wrappers:

1. Read the input Java byte-array length through the JNI `GetArrayLength` function-table slot.
2. Acquire the byte-array data through `GetByteArrayElements`.
3. Call a distinct internal native routine, passing the input length, input pointer and stack slots for output pointer/length.
4. Allocate a Java byte array of the returned length and copy the native output into it through `SetByteArrayRegion`.
5. Release the original input array with JNI mode `2` (abort copy-back; input is not modified).

The call targets differ:

| Java native entry point | Internal call target |
|---|---:|
| `SignUtil.sign2(byte[])` | `0x234b0` |
| `SignUtil.sign3(byte[])` | `0x23bc8` |

These addresses are offsets in this specific ARM32 `libexchangekey.so`; they are not stable API symbols and may change between Likee releases or ABIs.

### What the core listing does and does not prove

- The internal routine at `0x234b0` is a substantial stripped native routine. It contains initialization guards, stack-protector checks, allocation/copy operations and calls to additional internal helpers.
- The routine at `0x23bc8` is a separate, larger path with additional internal calls and initialization/utility code.
- The disassembler's nearby demangled C++ labels (for example, an `ostringstream` destructor label plus an offset) are nearest-symbol annotations, **not reliable names for these internal routines**.
- The dynamic imports do not expose a straightforward named OpenSSL `SHA`/`HMAC`/cipher call for these entry points. That absence does not prove a custom algorithm: the implementation may be statically linked, obfuscated, table-driven, or delegated to internal helpers.
- The presence of `time`, `random`, asset-manager and file I/O imports elsewhere in the library is library-wide evidence only; it does not establish that `sign2` uses them.

### Updated conclusion

The native boundary is now mapped down to two concrete internal entry addresses and the JNI byte-array conversion contract. However, the stripped/obfuscated native code does not yet support a defensible identification of the digest, MAC, key schedule or exchange-key mode used by `sign2`. No signing formula, key material or standalone signature generator has been established. The profile RPC remains unimplemented in Likee Viewer; this trace changed analysis/documentation only, not app behavior.


## 14. Native getter values and global mode flag

The Thumb disassembly also resolves two small but useful JNI getters in this exact ARM32 build:

- `SignUtil.getSignVersion()` branches to a two-instruction function that returns integer `2`.
- `SignUtil.getSignLen()` branches to a function that returns integer `64`.

These are build-specific observations, not constants guaranteed across Likee versions or ABIs. The 64-byte value is the native API's reported signature length; it is consistent with the returned byte-array interface, but should not be treated as proof of the cryptographic primitive or output encoding. The HTTP wrapper subsequently hex-encodes the returned byte array, so a 64-byte result would become 128 hexadecimal characters.

The JNI setter `setUseOldSign(boolean)` normalizes its argument to 0/1 and stores it in a native global byte. The paired `isUseOldSignPri()` reads that state. This confirms that the Java preference decision changes a process-global native mode flag. It does **not** by itself identify the old/new signing algorithms or prove which branch is taken for a particular request.

`setContext(Context)` delegates to a native initialization path guarded by `std::__ndk1::__call_once`; the inspected code establishes one-time initialization semantics, but the complete initializer's cryptographic effects are not yet decoded.

### Status after these findings

The following properties are now directly observed in the inspected APK build: signing version getter = 2, reported signature length = 64 bytes, and old-sign mode is a mutable native global flag. The cryptographic transformation performed by `sign2` remains unresolved. No request-signing implementation has been added to Likee Viewer.


## 15. ELF section and embedded-crypto inventory

Workflow run [50896891569](https://github.com/Agentik8/likee-client/actions/runs/50896891569) completed successfully and exported the original `libexchangekey.so` plus its section dump, full string table, relocations, symbols and ARM/Thumb disassembly.

### Confirmed binary layout

The inspected library is an ARM32 little-endian ELF shared object. Relevant sections include:

- `.text`: executable native code.
- `.rodata`: read-only constants and embedded strings.
- `.data.rel.ro`: relocation-backed read-only data.
- `.data` and `.bss`: writable state.

The new artifact includes the complete ELF, so these observations can be independently checked against the exact APK library.

### Embedded crypto components: evidence, not attribution

The library's string table contains recognizable implementation/source identifiers and algorithm names associated with:

- libsodium components: `crypto_generichash_blake2b`, `blake2b`, `randombytes`, `ed25519`, and `x25519blake2b`;
- digest/certificate support strings for SHA-1, SHA-2, MD5, RSA and ECDH;
- mbedTLS-related state, including a `mbedtls_ctr_drbg_context` type name;
- exchange-key classes such as `RsaKeyExchanger`, `ECDHEKeyExchanger`, and protocol-v2 exchange structures;
- the string `libwbtable`, suggesting a white-box table resource or component is present in the library's broader implementation.

This inventory establishes that the shared library bundles or references a broader cryptographic and exchange-key stack. It does **not** establish that the HTTP `sign2` path uses any particular one of these algorithms. The relevant strings may belong to other entry points such as TCP key exchange, encryption/decryption, certificate parsing, or web signing. The `sign2` internal routine still needs a reliable call/data-flow connection to a specific primitive before naming its algorithm.

### Updated conclusion

The native library is no longer represented only by disassembly excerpts: the exact ELF and its read-only data are now archived in the workflow artifact. The binary inventory narrows the likely implementation ecosystem (including libsodium-style BLAKE2b/Ed25519/X25519 code and mbedTLS-related components), but there is not yet a defensible attribution of the profile HTTP signature to BLAKE2b, Ed25519, HMAC, SHA-512, or a white-box routine. Treat those as library-wide clues, not a recovered `sign2` formula.


## 15. Full ELF export: crypto inventory and exact native constants

Workflow run [50897061187](https://github.com/Agentik8/likee-client/actions/runs/50897061187) completed successfully. Artifact `likee-signature-native-trace` now includes the original ARM32 `libexchangekey.so`, section table, raw `.rodata` / `.data` dumps, complete string-offset list, symbol table, relocations and both disassembly outputs.

### Confirmed native constants

The Thumb disassembly resolves the two getters exactly:

- `getSignVersion()`: address `0x21dd0`, instructions `movs r0, #2; bx lr` — returns **2**.
- `getSignLen()`: address `0x21dd4`, instructions `movs r0, #0x40; bx lr` — returns **64 bytes**.

The JNI wrapper for `sign2` calls the internal routine at `0x234b0`; `sign3` calls `0x23bc8`. Both wrappers copy the native output into a Java byte array. The HTTP envelope path hex-encodes the resulting byte array, so if `sign2` returns the reported 64-byte length, the resulting `sign` field is 128 hex characters. This length relationship is a format consequence, not identification of the algorithm.

### Cryptographic components visible in the ELF

The full `.rodata` string inventory contains concrete implementation identifiers including:

- libsodium BLAKE2b generic-hash routines (`crypto_generichash_blake2b_*`);
- libsodium random-byte support (`randombytes`, `sysrandom`, `/dev/urandom`);
- `ed25519`, `curve25519`, `x25519blake2b`;
- mbedTLS-related context/type strings;
- ASN.1 / X.509 / PKCS-style identifiers and digest names including SHA-1, SHA-224, SHA-256, SHA-384, SHA-512, and MD5;
- exchange-key class identifiers including `ECDHEKeyExchanger`, `PExchangeKeyV2`, and `PExchangeKeyECDHEV2`.

This establishes that the shared library contains crypto and exchange-key machinery. It does **not** establish that the HTTP `sign2` path uses BLAKE2b, Ed25519, X25519, any SHA digest, or any particular certificate/key routine. The library bundles multiple subsystems; string presence alone cannot map a primitive to a call site.

### Native mode state and one-time initialization

- `setUseOldSign(boolean)` stores a normalized byte in a native global; `isUseOldSignPri()` reads that same byte.
- `setContext(Context)` enters a native `std::__ndk1::__call_once` guarded initialization routine.
- The one-time initializer is not yet semantically decoded, and the two internal sign routines remain stripped/obfuscated.

### Artifact and current conclusion

Artifact: [likee-signature-native-trace.zip](https://github.com/Agentik8/likee-client/actions/runs/50897061187)

The ELF export materially expands the evidence base, but it does not yet yield a defensible standalone signing formula. In particular, do not implement a guessed BLAKE2b/SHA/Ed25519 construction based solely on bundled strings. A runtime-generated signature sample paired with the exact input and mode state, or a more complete call-graph/decompilation of the native core, is still needed. The Android client remains unchanged by this analysis.


## 16. Focused control-flow inspection of sign2 / sign3

The full Thumb listing from run [50897061187](https://github.com/Agentik8/likee-client/actions/runs/50897061187) was inspected around both JNI call targets.

### sign2 core at `0x234b0`

The routine is not a thin wrapper around one visibly imported digest function. Its observed structure includes:

- a stack-protected native function with substantial local state;
- opaque arithmetic and state-dependent branches near the entry;
- multiple dynamically sized stack regions;
- guard checks and branches into separate initialization/error/processing paths;
- one-time initialization calls through `__call_once`;
- heap allocation, memory copies and corresponding deallocation paths;
- calls to additional internal helpers, including code at `0x24d98`, `0x2be9c` and `0x2c0f4` in this build.

The call targets at those addresses are internal stripped-code offsets. Nearby demangled labels emitted by `llvm-objdump` are not reliable function names.

### sign3 core at `0x23bc8`

The second routine has a similar obfuscated entry/state-check pattern, but it is not the same function as `sign2`. Its body includes its own initialization guards, memory allocation/copy paths and helper calls. It reaches a distinct internal helper at `0x20f88` and shares some lower-level utility/initialization paths with the surrounding library.

### What can safely be concluded

1. `sign2` and `sign3` are distinct native implementations.
2. Both accept the JNI byte-array input and return an independently allocated byte-array result through the wrapper.
3. The native code uses obfuscation/control-flow complexity; a linear reading of the disassembly is not sufficient to infer the cryptographic transformation.
4. The current trace does not yet identify a direct call from `0x234b0` to a named BLAKE2b, Ed25519, SHA, HMAC or white-box primitive.
5. The embedded crypto strings remain library-wide evidence only. They must not be presented as the algorithm used by the profile HTTP `sign2` path.

### Next reverse-engineering step

The next useful step is a control-flow and data-flow reconstruction of `0x234b0`: resolve its branch graph, recover the actual helper boundaries, and trace the input buffer and candidate output through those helpers. If the primitive remains inlined or table-driven, compare its constants and memory access patterns against the embedded `.rodata` tables. A live original-app request with the exact input and output, while secrets are redacted, would provide a valuable validation vector.

No signing code has been added to Likee Viewer. The profile RPC remains unimplemented until the native transform and runtime prerequisites can be reproduced and validated.


## 17. Refined sign2 data flow and helper identification

A closer instruction-level pass over the archived Thumb listing (artifact from run [50897061187](https://github.com/Agentik8/likee-client/actions/runs/50897061187)) refines the earlier description of the native core.

### Input/output contract at the JNI boundary

The `sign2` JNI wrapper calls the native core with the Java byte-array length in `r0`, the acquired input pointer in `r1`, and stack addresses for output-length and output-pointer values. On return, the wrapper reads those output values, creates a Java byte array, copies the native output into it, and releases the input array with JNI mode 2. Thus the core's apparent 64-byte output allocation is internal behavior observed in this build, while the Java wrapper's output length is taken from the core's returned length slot.

### `0x234b0` and the 64-byte working buffer

The core at `0x234b0` contains a heavily flattened/obfuscated control flow. The observed path:

1. Saves the input length, input pointer and output slots in local stack storage.
2. Performs state/guard checks and reserves multiple stack regions.
3. Runs one-time initialization paths guarded by `__call_once`.
4. Allocates `0x40` bytes, initializes a 64-byte working area using NEON vector stores, and copies that area into the allocation.
5. Calls `0x24d98` with a state/context pointer, a pointer loaded from a PC-relative global, and a small object containing the working buffer.
6. Performs further state checks and cleanup; later paths prepare a variable-length temporary input and invoke a provider-style interface.

The NEON stores show initialization of a 64-byte working state, but the bytes are not yet attributed to a known cryptographic constant or key. `0x24d98` is a large flattened dispatcher with many opaque state comparisons and branches. Its nearest demangled C++ label is not a meaningful function name.

### Reclassification of helper calls

Two calls previously listed as generic internal helpers can now be characterized more narrowly:

- `0x2be9c` is a small table-dispatch accessor. With index `4` in `r0`, it loads and returns the corresponding function pointer from a PC-relative table. It is not itself a digest or signature primitive.
- `0x2c0f4` is a provider/interface adapter. It reads a function pointer from an object vtable, invokes it to obtain a provider object, allocates a small auxiliary structure, then invokes another vtable method. Its implementation is generic dispatch/adapter logic; the cryptographic meaning depends on the concrete runtime object and its vtable, which are not yet resolved.

This corrects the earlier wording: these call targets should not be described as crypto helpers. They are dispatch and provider plumbing unless/until the concrete provider implementation is identified.

### Current evidence boundary

The most useful lead is now the object/provider passed into `0x2c0f4` and the concrete function pointer selected through table index 4. Resolving those runtime objects and the `0x24d98` state machine is necessary to connect the 64-byte working state to a named primitive. No direct attribution to BLAKE2b, Ed25519, SHA, HMAC or a white-box signing primitive has been established. No standalone signer or Likee Viewer code change has been made.


## 18. Identification of an MD5 implementation elsewhere in the ELF (not yet linked to sign2)

A byte-level review of the Thumb listing identified a conventional MD5 implementation in the same `libexchangekey.so`:

- At `0x2c1d8`, the code loads/stores the standard MD5 initial chaining words `0x67452301`, `0xefcdab89`, `0x98badcfe`, and `0x10325476`.
- The following routine beginning around `0x2c214` performs the characteristic 32-bit add/rotate/Boolean-round operations and uses constants matching the MD5 compression schedule (for example `0xd76aa478`, `0xe8c7b756`, `0x242070db`, `0xc1bdceee`).
- The helper is reached from a separate utility path around `0x2cad0` / `0x2cb50`; the static call references found so far do not establish a call from the `sign2` core at `0x234b0` or its main dispatcher `0x24d98` into this MD5 path.

### Important attribution boundary

This is strong evidence that the ELF contains an MD5 implementation. It is **not** evidence that `SignUtil.sign2()` computes MD5, nor that MD5 is part of the `PCS_KKBatchGetVideoPost` HTTP signature. The identified MD5 path currently appears to be a separate library utility. No direct call-graph edge from `0x234b0` / `0x24d98` to the MD5 transform has been established.

### Consequence for the sign2 investigation

The presence of a recognizable MD5 routine narrows the binary inventory, but does not resolve the signing algorithm. The next step remains resolving the runtime provider object and virtual dispatch used by `0x2c0f4`, then determining whether that provider reaches a digest/MAC/white-box implementation. Until that is done, do not implement MD5 or any other guessed primitive in the client.


## 19. Resolving the provider table: sign2 selects SHA-384

The table lookup at `0x2be9c` is now resolved from the ELF relocation table and `.data.rel.ro` contents.

1. The Thumb literal at `0x2beb0` is `0x00028388`. The `add r1, pc` at `0x2bea8` forms table base `0x54234`.
2. The lookup is `ldr.w r0, [r1, r0, lsl #2]`. `sign2` passes index `4` at `0x238cc`, so it loads the fifth table entry at `0x54244`.
3. The relocation-backed pointer at `0x54244` resolves to descriptor `0x5430c`.
4. Descriptor `0x5430c` contains:
   - algorithm/provider ID `7`;
   - name pointer `0x6623`, which resolves to the literal string `SHA384` in `.rodata`;
   - digest length `0x30` (48 bytes);
   - block/work size `0x80` (128 bytes);
   - a set of implementation callback entry points beginning at `0x2cc2b`.

The neighboring table records corroborate the descriptor layout: their names resolve to `MD5`, `SHA1`, `SHA224`, `SHA256`, and `SHA512`, with the expected digest lengths and block sizes. The table therefore enumerates hash providers, not arbitrary vtables. In this build, the provider selected by index 4 is unambiguously SHA-384.

### What this establishes—and what it does not

- **Established:** the `sign2` core's observed index-4 lookup selects the SHA-384 provider descriptor. This is a much stronger attribution than the earlier mere presence of MD5 in the same ELF.
- **Not yet established:** whether the final signature is plain `SHA384(input)`, HMAC-SHA384, or a keyed/white-box construction that uses SHA-384 as its underlying digest. The provider adapter (`0x2c0f4`) and state dispatcher (`0x24d98`) still need to be followed far enough to identify key setup, input framing, and finalization.
- Do not implement plain SHA-384 or HMAC-SHA384 in the client until the remaining key and message construction are recovered and the result is validated against a known Likee request/signature pair.

The previous section's MD5 observation remains valid as a separate provider entry; MD5 is not the algorithm selected by the `sign2` index-4 path.


## 20. SHA-384 provider callbacks and digest mechanics recovered

The callback addresses in the selected descriptor at `0x5430c` have now been followed into executable code. This confirms that the descriptor is an operational SHA-384 provider, not merely a name/metadata record.

- The descriptor records digest size `0x30` (48 bytes) and block size `0x80` (128 bytes).
- The update callback routes to `0x31638`. It maintains a 128-bit byte counter, buffers partial input in the context at offset `0x50`, and invokes the compression routine for each complete 128-byte block.
- The finalization callback routes to `0x316d6`. It appends the `0x80` padding byte, zero-fills the remainder, and writes the message bit length in big-endian byte order before the final compression pass. It copies the 48-byte digest from the SHA-384 state in big-endian word order.
- The compression routine is `0x30c70`. It parses 128-byte blocks as big-endian 64-bit words, expands the SHA-512 message schedule, and performs the 80-round SHA-512 compression structure. SHA-384 uses this SHA-512 compression function with its own initial state and truncates the result to 48 bytes.
- The SHA-384 initial state is initialized in the nearby provider initialization path; its context layout is 0xd8 bytes, including counters, buffered block and eight 64-bit chaining words.

This establishes the selected provider's digest implementation and its update/final semantics. It still does **not** establish the complete `SignUtil.sign2` construction: the caller-side `0x24d98` dispatcher and provider adapter must still be traced to determine exactly which bytes are fed to the digest, whether a secret key is mixed in, and whether there is an outer/inner hash or other keyed transform. The SHA-384 compression routine is not by itself proof of HMAC-SHA384.

### Implementation status

No client-side signing code has been added. A correct implementation requires recovering the precise message/key framing and validating output against a captured request, timestamp, token and signature tuple from the original application. Until that evidence exists, using `MessageDigest("SHA-384")` or a generic HMAC implementation would be a guess.


## 21. Caller-side data flow into the selected digest provider

The call site around `0x23876–0x2390e` clarifies the immediate input contract of the provider adapter:

- `r4` is treated as a small input descriptor: byte `[r4]` is a mode/ownership flag, `[r4+4]` is the input length, and `[r4+8]` is the input pointer. The code allocates an aligned stack buffer of that length and copies from `[r4+8]` (or from inline bytes at `r4+1` in the alternate mode).
- The stack copy is passed onward as `r1` and its length as `r2` to `0x2c0f4`.
- `r6` is passed as the selected provider/context object. `0x2c0f4` invokes its method at offset `0x20` to obtain an operation object, allocates a two-element auxiliary structure, then invokes a method at offset `0x14` on the returned interface. The operation receives the copied input and length, plus additional caller-provided state/output arguments.
- The adapter returns a status/result in `r0`; the caller checks it and, on the success path, copies a resulting NUL-terminated byte sequence into the caller's output buffer. This observed output path uses `strlen` and `memcpy`, so the native `sign2` result at this stage is represented as text rather than a raw 48-byte SHA-384 digest.

### Interpretation boundary

This narrows the framing question: the bytes hashed/processed are first materialized as a byte sequence described by the `(mode, length, pointer)` input descriptor. The call site alone does not reveal who constructed that descriptor or whether its payload already contains a key, prefix, timestamp, token, or encoded body. Nor does the text-output copy establish the final signature encoding (hex/base64/etc.) without tracing the provider result construction. The exact secret/key schedule and message composition therefore remain unresolved.

The `strlen`/`memcpy` observation is important: do not assume the Java `byte[]` returned by `SignUtil.sign2` is the 48-byte digest. The core may format or encode a digest-derived value before returning it.


## 22. Correction: sign2's second-stage descriptor is global configuration, not the Java message

A closer register/stack reconstruction of `0x234b0` corrects the interpretation in the preceding section. The object in `r4` at `0x23876` is loaded from a global/GOT-backed location near function entry (`0x234ca–0x234d2`); it is not the Java input buffer and should not be described as a descriptor created from the Java argument.

The Java JNI arguments are preserved separately by the core prologue:

- `[r7-0x3c]`: output byte-array pointer slot (original `r3`);
- `[r7-0x38]`: input byte-array pointer (original `r1`);
- `[r7-0x30]`: output-length slot (original `r2`);
- `[r7-0x34]`: original input length (original `r0`).

At `0x23876–0x238b8`, the code reads the global descriptor:

- `[r4]`: mode byte;
- `[r4+4]`: byte count (or a mode-derived count);
- `[r4+8]`: pointer to configured bytes; alternate mode uses inline bytes beginning at `r4+1`.

Those configured bytes are copied to a temporary stack buffer (`r8`). The subsequent call at `0x2390e` passes the provider/context object (`r6`), that copied configuration (`r8`, length `r5`), and two additional arguments: the original Java input pointer (`[r7-0x38]`) and the 64-byte initialized state buffer (`r6`/its related state, as arranged by the caller). The provider adapter therefore receives both configured material and the Java-supplied message/state; the earlier statement that the descriptor itself represented the input message was incorrect.

### What this narrows down

This is consistent with a keyed or configured SHA-384 operation: the core supplies a global configured byte sequence separately from the Java input. It does **not** yet prove that the configured sequence is a secret key, nor establish whether the adapter implements HMAC, a keyed digest, a white-box transform, or a protocol-specific composition. The global descriptor's initialization site and the implementation behind the provider's virtual calls remain the next targets.

The output path at `0x2399e–0x239b4` also confirms that the adapter's text result is measured with `strlen`, its length is written through the output-length pointer, and the bytes are copied to the Java output buffer. This is the native core's immediate Java-facing result contract.


## 23. Provenance of the sign2 configuration pointer: global `y.37`

The global-descriptor provenance can now be stated more precisely from the GOT relocation and stack data flow:

- At `0x234cc–0x234d4`, the core forms GOT address `0x54688` and loads the pointer stored there.
- `.rel.dyn` identifies the GOT slot `0x54688` as `R_ARM_GLOB_DAT` for global object `y.37` at BSS address `0x559d4`.
- The loaded `y.37` pointer is saved in the local at `[r7-0x2c]` at `0x23500`; the later path reloads that pointer into `r4` at `0x23782`.
- Therefore the descriptor read at `0x23876` is reached through the global pointer `y.37`. The field reads `[r4]`, `[r4+4]`, and `[r4+8]` are real, but the object is not the Java byte array and is not constructed from the Java argument at that point.
- The `std::call_once` path at `0x236ec–0x236fe` passes a Thumb function pointer resolving to `0x24635` as its initializer, and a once flag near `0x55cd2`. This is consistent with lazy one-time initialization of state associated with the provider/configuration path. The initializer's flattened code has not yet been decoded sufficiently to say whether it populates `y.37`, allocates the descriptor, or obtains bytes from an external key/configuration source.

### Evidence boundary

The symbol `y.37` is a compiler-generated local/global symbol name, not a semantic name. The fact that it is a pointer reached via GOT and accessed as a mode/length/data descriptor does not establish that its contents are a secret, an ExchangeKey, or a server-issued key. No source of the descriptor bytes has yet been proven. The next static target is the initializer at `0x24634` (Thumb entry `0x24635`) and its stores/allocations, followed by any constructor or registration path that installs the descriptor pointer.

This section supersedes any stronger reading of section 22: the global pointer identity is now resolved to `y.37`; the semantic meaning and origin of the pointed-to bytes remain unknown.


## 24. Reassessment of the `std::call_once` initializer target

The Thumb entry passed from the `sign2` `call_once` site is `0x24635` (function-pointer low bit set). The instruction stream at `0x24634–0x2463c` is not a normal prologue; it immediately branches to `0x24640`. The actual reachable body therefore begins at `0x24640`, not at a clean function boundary at `0x24635`.

At `0x24640`, the reachable code:

- establishes a stack-canary guard;
- constructs a C++ `basic_ifstream`-related object on the stack via a call to `0x1487c`;
- obtains two pointer/iterator values from that object;
- computes their difference and passes a global destination address plus the range to the heavily flattened helper at `0x24754`;
- performs cleanup and checks the stack canary.

The helper `0x24754` begins with an obfuscated state machine and manipulates a destination object around global address `0x54004` / `0x5400c`. The currently exported linear disassembly does not establish a clear assignment to `y.37` (`0x559d4`) or identify a filename, environment variable, network response, or ExchangeKey callback as the source of the bytes. Thus the previous section's wording that this initializer may populate `y.37` must remain a hypothesis, not a finding.

### Updated conclusion

The `call_once` initializer is now narrowed to a C++ stream/range-processing path followed by an obfuscated helper. Its semantic purpose and relation to `y.37` are unresolved. Static xrefs in the available disassembly show the GOT reference to `y.37` in `sign2`, but do not by themselves prove the initializer writes that global. The next reliable step is dynamic observation of the original app at `SignUtil.sign2` / native `0x234b0`: capture the `y.37` pointer and descriptor bytes after `setContext`, plus the arguments passed into the provider adapter. Do not infer the key source or implement a guessed signer from the static trace alone.


## 25. Runtime capture harness added; static initializer semantics remain open

The static export is insufficient to identify the origin/meaning of the `y.37` descriptor. A local Frida probe has therefore been added:

- `tools/frida/trace-sign2-metadata.js`
- `tools/frida/README.md`

The probe targets only the inspected ARM32 5.52.1 build. It observes `setContext`, the Thumb `std::call_once` callback pointer (`0x24635`), the `y.37` global (`0x559d4`), and the native `sign2` core (`0x234b0`). It records pointer/mode/length metadata and the native input/output lengths; it intentionally does not dump request bodies, tokens, configured bytes, keys, or signature contents.

This provides the next concrete experiment: run the original app on a locally controlled test device, trigger a `sign2` call, and compare the descriptor state before/after initialization with the core's input/output contract. No runtime capture has been performed in this environment because no Android device/process is attached. The probe is committed but not executed or validated against a live process.

### Addressing note

The callback pointer is Thumb-tagged (`0x24635`); its code entry is `0x24634`, which immediately branches into the body at `0x24640`. Treating `0x24640` as the callback's literal entry omitted those initial instructions. The probe hooks the Thumb-tagged callback pointer.


## Runtime probe hardening (2026-12-22)

The metadata-only Frida probe in `tools/frida/trace-sign2-metadata.js` was hardened:

- It waits for `libexchangekey.so` to load and installs hooks once.
- It rejects non-32-bit-ARM processes rather than applying ARM32 offsets to another ABI.
- It checks that hook addresses fall inside the loaded module and logs installation failures.
- It records only pointer/length/mode metadata; it does not dump input, output, token, key, or configured bytes.
- The probe still requires a real Likee 5.52.1 ARM32 process and has not been runtime-validated in this environment.

The offsets are build-specific. A successful hook installation is not proof that the observed descriptor interpretation is correct; that requires comparing the runtime metadata and call sequence with the static analysis. No native signing algorithm or Android client implementation is claimed by this tooling change.


## Static ELF re-check: SHA-384 provider table and correction to y.37 (2026-12-22)

A fresh inspection of artifact `likee-signature-native-trace` (workflow run 50899274220, original ARM32 `libexchangekey.so`) resolves the algorithm table selected by `sign2` and narrows an earlier claim about global `y.37`.

### Provider table selected by sign2

At `0x2be9c`, the helper bounds-checks an index against 5, loads the table base using a PC-relative literal, and returns `table[index]`. The literal resolves to table address `0x54234`. The six relocated pointers are:

| Index | Descriptor address |
|---:|---:|
| 0 | `0x5424c` |
| 1 | `0x5427c` |
| 2 | `0x542ac` |
| 3 | `0x542dc` |
| 4 | `0x5430c` |
| 5 | `0x5433c` |

The `sign2` path sets index 4 at `0x238ca` and calls the accessor at `0x238cc`. Descriptor `0x5430c` contains:
- algorithm-name pointer `0x6623`, whose string is `SHA384`;
- digest output length `0x30` (48 bytes);
- block size `0x80` (128 bytes);
- function pointers beginning at `0x2cc2b`.

This directly confirms that the selected provider descriptor is SHA-384. It does **not** establish that the overall `sign2` construction is plain SHA-384 or HMAC-SHA-384; keying/framing and provider invocation semantics remain unresolved.

### Correction: do not treat y.37 as a proven key/config descriptor

The ELF relocation at GOT slot `0x54688` names global symbol `y.37` at `0x559d4`. That establishes the symbol and relocation only. It does not establish that the target is a three-field configuration descriptor, nor that it contains secret/key bytes. The earlier documentation's interpretation of `y.37` as a mode/length/data descriptor was stronger than the static evidence supports and is withdrawn.

Likewise, `0x24640` is a stream-based initialization/parser path: it constructs a C++ input stream object, obtains a begin/end range, and passes the range to the obfuscated routine at `0x24754`. The exact source and semantic meaning of those bytes have not been established. No direct write from that path to `y.37` has been proven.

The Frida probe was corrected accordingly: it now logs only the GOT slot and pointer value for `y.37`; it no longer dereferences that pointer as if it were a known descriptor. The speculative hook at `0x24635` was removed.

### Current evidence boundary

- Confirmed: `sign2` selects descriptor index 4, which is SHA-384 (48-byte digest, 128-byte block).
- Confirmed: `sign2` calls through an obfuscated dispatcher and provider adapter.
- Not confirmed: the exact key source, HMAC construction, pre/post-processing, or output encoding.
- Not confirmed: any semantic relationship between `y.37` and the SHA-384 key/configuration.
- Not implemented: a replacement signer or the authenticated profile RPC in Likee Viewer.

This correction supersedes the earlier speculative description of `y.37` as a configuration descriptor.


### SHA-384 descriptor method map

The function-pointer slots in descriptor `0x5430c` were followed into the Thumb code:

| Descriptor slot | Thumb thunk / target | Static behavior |
|---|---|---|
| `+0x10` | `0x2cc2a → 0x30b98` | Initializes the digest context with mode argument 1 |
| `+0x14` | `0x2cc30 → 0x31638` | Updates the digest with input bytes |
| `+0x18` | `0x2cc34 → 0x316d6` | Finalizes the digest |
| `+0x1c` | `0x2cc38 → 0x31948` | Auxiliary operation; exact caller-level semantics not yet established |
| `+0x20` | `0x2cc3e` | Allocates a zeroed `0xd8`-byte context and calls `0x30b70` |
| `+0x24` | `0x2cc58 → 0x30b7c` | Context cleanup |
| `+0x2c` | `0x2cc70 → 0x30c70` | SHA-512-family compression routine used by SHA-384 |

This links the selected descriptor to concrete context allocation, update, finalization and compression code. It still does not identify the higher-level construction that consumes the digest provider (for example HMAC versus a custom keyed wrapper), because the caller's key setup and framing are not yet resolved.


## Further SHA-384 call-path analysis (2026-12-22)

A fresh pass over the disassembly found additional non-obfuscated routines that directly call the SHA-384 provider methods:

- `0x2bbd8` calls the SHA-384 update routine at `0x31638` for a 2-byte prefix and then for a caller-supplied byte range. The prefix bytes are assembled in stack locals from the function arguments; this routine is a concrete framing/update helper, not evidence by itself of HMAC.
- `0x2bc7c` iterates over a list of input segments (records are 0x14 bytes, count at object offset `+0xe0`), invokes a function pointer in each record with a 128-byte temporary buffer, and appends produced segments to an aggregate state. This is a segmented-stream adapter.
- `0x2bd3c` validates the segment list, initializes a SHA-384 context, updates it with a 64-byte zero-initialized block and then finalizes the context. The observed calls are to `0x316d6`, `0x30b7c`, `0x30b70`, `0x30b98`, `0x31638`, and `0x31948`. This is a concrete digest-processing helper, but the static excerpt does not prove that the zero block is an HMAC ipad/opad or reveal a secret key.
- The large routine `0x24d98` remains a flattened dispatcher. Its entry initializes stack state and repeatedly compares opaque state constants before jumping into case blocks. The current disassembly does not establish a reliable semantic mapping from those states to a key-derivation algorithm.

### Updated conclusion

The native library contains a SHA-384 implementation and several concrete helpers that construct/update/finalize SHA-384 contexts. Some helpers process framed or segmented input. However, the available static evidence still does not establish the exact key bytes, the full byte sequence passed through the digest, or whether the overall scheme is HMAC-SHA-384, a nested hash, or a proprietary construction. In particular, the presence of a 64-byte zero-initialized buffer is insufficient to identify HMAC without proving the corresponding key XOR/pad operations and data flow.

No signer implementation has been added to the Android client. The next static target is the caller/data-flow feeding `0x2bbd8` and `0x2bd3c`, especially the construction of the segment records and the arguments that populate the two-byte prefix.


## Refined SHA-384 helper data flow (2026-12-22, static disassembly)

The direct callers clarify the roles of the helper routines more precisely:

- `0x2bbd8` accepts a digest-context/object pointer, a one-byte tag, a data pointer, and a length. It stores a two-byte prefix in stack locals in the order `tag`, `effective_length`; then it updates the selected digest context with exactly those 2 bytes followed by the data bytes. For input lengths below 65, the original pointer and length are used directly.
- For input lengths of 65 bytes or more, `0x2bbd8` first calls `0x31948` on the input and substitutes a 64-byte stack buffer as the data source. It then hashes the two-byte prefix and that 64-byte result. This is a confirmed long-input normalization branch. The output buffer is treated as 64 bytes by the caller; this alone does not establish that all 64 bytes are meaningful digest output.
- `0x2bc7c` walks 0x14-byte segment records. Each record supplies a callback, an associated object/argument, a byte count/state field, and a running offset. The callback is invoked with a 128-byte scratch area; any produced bytes are passed through `0x2bbd8`, using the record index (truncated to one byte) as the tag. The record's running offset is advanced by the callback's produced length.
- `0x2bd3c` accepts a target output buffer and length, rejects lengths above 64, validates the segment records, and runs the segment-processing pass. It then initializes a fresh digest context, updates it with a 64-byte zero-filled block, finalizes it through `0x31948`, clears the segment record offsets, and copies the resulting 64-byte working buffer to the caller's output.

### Interpretation boundary

This establishes a tagged, segmented digest pipeline with a special long-input normalization path and a separate zero-block-derived 64-byte working value. It is materially more specific than merely observing SHA-384 calls. However, the available excerpt still does not establish the semantic identity of the tag bytes, the full source of the segment callback data, whether the 64-byte working value is a key/pad, or the complete final signature construction. It would be premature to label the construction HMAC-SHA-384 or implement it as such.

The next useful static target is the code that creates the 0x14-byte segment records and supplies their callbacks and input objects, plus the caller that provides the target buffer to `0x2bd3c`.


## Correction: exact role of helper 0x31948 and tagged update (2026-12-22)

A re-read of the Thumb instructions corrected the earlier shorthand description of `0x31948`. It is not merely an opaque “normalizer” call:

- It creates a temporary SHA-384 context, initializes it, updates it with one of two fixed 64-byte constant blocks selected by its fourth argument, updates it with the caller's input, and finalizes into the caller-provided output buffer.
- The two constant blocks are embedded in the executable image at virtual addresses `0x319f0` and `0x31a30`. They are static binary constants, not runtime device secrets. Their presence does not establish how the higher-level signer combines them with any exchange key.
- In `0x2bbd8`, inputs of at least 65 bytes take this helper path with selector argument zero; the returned working buffer is then fed to the main SHA-384 context. Shorter inputs are fed directly.
- The main tagged update in `0x2bbd8` prefixes each segment with two bytes: the one-byte segment tag followed by the effective input length (or 64 on the long-input branch). It then updates the active SHA-384 context with that prefix and the selected data buffer.
- `0x2bc7c` obtains each segment from a callback into a 128-byte scratch area, then submits the produced bytes to `0x2bbd8`. The tag is the low byte of the segment index. The record's offset is advanced by the callback's produced byte count.

### What this narrows down

The pipeline now has a concrete per-segment framing rule and a two-variant, fixed-prefix SHA-384 helper. This is not sufficient to call the construction HMAC: the fixed prefixes are embedded constants and the observed data flow does not show the standard HMAC key normalization and ipad/opad XOR sequence. Also, the helper's output-buffer contract and the higher-level source of segment callbacks still need confirmation before reproducing it byte-for-byte.

The earlier phrase “64-byte zero-block-derived working value” should be read narrowly: `0x2bd3c` hashes a 64-byte zero block through the same fixed-prefix helper; it does not demonstrate a secret key or an HMAC pad.


### Embedded fixed-prefix constants (raw bytes)

The two 64-byte blocks consumed by `0x31948` are:

- Variant 0 (selected by the long-segment path in `0x2bbd8`):
  `6bbd41fbabd9831f79217e1319cde05bd182e6ad7f520e511f6c3e2b8c68059b2bf894fe72f36e3cf1361d5f3af54fa508c9bcf367e6096a3ba7ca8485ae67bb`
- Variant 1:
  `a78ff9640d2e0cdba44ffabe1d48b547310bc0ff6726336711155868874ab48e17dd70305a01599139590ef7d8ec2f15d89e05c15d9dbbcb07d57c362a299a62`

These bytes are read directly from the ELF image at `0x319f0` and `0x31a30`, respectively. They are 64-byte fixed constants. They should not be described as a secret key, an HMAC pad, or a digest result. The selected provider is SHA-384 (48-byte digest size), while the surrounding helper reserves 64-byte working buffers; the exact treatment of the remaining 16 bytes at each call boundary is not yet established and must be traced before reproducing the operation.


## Critical correction: 0x31948 seeds a custom SHA-384 IV; it does not hash the constants as a prefix

A fresh instruction-by-instruction read of `0x31948` corrects the interpretation in the preceding section:

- The function zeroes a 0xD8-byte SHA-384 context on the stack.
- It copies one of two 64-byte constant blocks into the context's internal state area at offset `+0x10`. The branch is selected by argument `r3`.
- It then calls the SHA-384 update routine `0x31638` on the caller's input pointer and length, and finalizes through `0x316d6` into the caller's output pointer.
- Therefore, the constants are custom initial-state material (a non-standard SHA-384 IV/state seed), not a 64-byte message prefix. The helper is a custom-IV SHA-384 operation over the supplied data.
- In the long-segment branch of `0x2bbd8`, `0x31948(data, length, temp64, 0)` computes this custom-IV digest, and the outer tagged update then uses a 64-byte effective length.
- In `0x2bd3c`, the 64-byte zero buffer is processed through the same custom-IV helper; it is not simply fed as a block into a freshly initialized standard SHA-384 context.

The two embedded 64-byte values listed above are thus custom initial state values. The previous description of them as fixed-prefix blocks consumed as message data is withdrawn. The exact semantic naming of the two IV variants is unknown; do not call either one a secret key or an HMAC pad.

### Updated model

The supported model is now: standard SHA-384 provider primitives are reused to implement a custom-IV SHA-384 subroutine; the outer digest pipeline frames segments with `tag || effective_length`, and long segments are first reduced to 64 bytes using the custom-IV subroutine. This still does not recover the complete signing construction or the segment callback sources.


### Additional caller-side confirmation

The obfuscated routine beginning at `0x26fa4` contains a call site at `0x274a6–0x274b0` that passes the same 64-byte scratch pointer as both the input and output to `0x31948`, with selector `r3=0`. Thus the custom-IV SHA-384 helper is also used in-place on a prepared 64-byte block in a higher-level transform, not only in the segment normalizer and zero-block path. The surrounding routine is control-flow flattened; the present static trace does not yet prove how that scratch block is assembled or whether this in-place operation is part of final signing or key setup.

This is another reason not to interpret the 64-byte buffer as a standard SHA-384 digest or HMAC pad: it is an intermediate block transformed by a custom-initial-state hash helper, and its higher-level role remains unresolved.


## Important output-size resolution: custom-IV helper produces 64 bytes, not 48

The concern about the last 16 bytes of the custom-IV helper output is resolved by tracing the SHA-384-family finalizer at `0x316d6`:

- The finalizer always writes the first 48 digest bytes to the supplied output buffer.
- It then checks the context mode word at offset `+0xd0`. When this word is zero, it writes a further 16 bytes (total 64); when nonzero, it stops at 48.
- The SHA-384 descriptor initializer sets this mode word to 1, so ordinary selected SHA-384 descriptor operations produce a 48-byte digest.
- `0x31948` clears the full context, copies its 64-byte custom initial state to `context+0x10`, and does not set the mode word. It therefore takes the 64-byte finalization branch.
- Consequently, the 64-byte output consumed by `0x2bbd8` is fully written by `0x31948`; the final 16 bytes are not uninitialized stack residue. The same applies to the in-place 64-byte transform call in `0x26fa4`.

This reveals that the custom-IV helper is more accurately a SHA-512-width compression/hash mode with one of two custom 512-bit initial states, while the descriptor selected by sign2 is the SHA-384 mode of the same SHA-512-family implementation. It is not simply a 48-byte SHA-384 digest padded or extended to 64 bytes.

The long-input segment path therefore performs a 64-byte custom-IV hash, then tags and feeds all 64 bytes into the outer SHA-384 context. The two fixed 64-byte constants are the custom 512-bit initial chaining states (IVs), not message prefixes, secret keys, or HMAC pads.


### More precise view of the in-place transform in 0x26fa4

The local data preparation immediately before the call at `0x274a6–0x274b0` is now clearer:

- The routine zero-fills a 64-byte scratch block.
- It obtains a source pointer from the input object at `r4+8`; when a one-byte mode flag at `r7-113` is nonzero, it instead uses the inline address `r4+1`.
- It copies exactly 64 bytes from that selected source into the scratch block.
- It calls `0x31948(scratch, 64, scratch, 0)`, i.e. custom-IV variant 0 in place.
- Later branches in the same flattened routine also copy 64-byte blocks between object-backed storage and the scratch area.

This confirms the custom-IV operation is applied to a 64-byte block obtained from a structured input object, with a pointer-vs-inline-data representation selected by a flag. The type and origin of that object are not yet identified, so this does not establish that the block is a secret, a key, or any particular signing field.


## Segment accumulator: record construction and callback contract

The native record layout is now supported by both the registration helper and the iterator:

- `0x2bb88` initializes the accumulator: clears the count at object offset `+0xe0`, clears the record area `+0xe4` for `0x190` bytes (20 records × 0x14 bytes), resets the digest context at `+8`, and initializes the status word at offset 0.
- The same helper appends one 20-byte record when the count is below 20. It increments `+0xe0` and writes:
  - `+0x00`: callback function pointer;
  - `+0x04`: callback context pointer (zero in this registration path);
  - `+0x08`: running consumed-byte offset (initially zero);
  - `+0x0c`: literal `0x20` (32) in this registration path;
  - `+0x10`: literal `1` (record flag).
- `0x2bc7c` walks the records at `+0xe4`, stride `0x14`. It invokes each callback with a 128-byte scratch capacity and an output-length pointer. When the callback succeeds and emits bytes, it calls `0x2bbd8` with the record index truncated to one byte as the tag, then advances the record's running offset by the emitted length.
- `0x2bbd8` feeds `tag || effective_length_byte || data` into the outer digest context. For inputs of 65 bytes or more, it first computes the 64-byte custom-IV transform with `0x31948` and frames that 64-byte result instead.

The value `0x20` is confirmed as the field written at record offset `+0x0c`; its precise semantic role is not yet established. Likewise, the callback's higher-level meaning and the source of its output are still unresolved. The flag at `+0x10` is read by the iterator, but its full semantics are not named.

## Finalization order in 0x2bd3c

The previous uncertainty about call order is resolved by the instruction sequence:

1. It validates the requested output length (maximum 64).
2. It repeatedly invokes `0x2bc7c` to process registered callback records, with a loop bound of `0x101` iterations and record-offset checks.
3. It finalizes the accumulated digest context at object offset `+8` into a 64-byte stack buffer using `0x316d6`.
4. It cleans up and reinitializes that digest context, updates it with a 64-byte zero block, and applies `0x31948` custom-IV variant 0 in place to that zero block.
5. It resets each record's running offset and copies the resulting stack buffer to the caller's output.

This is an observed operation order, not a complete semantic explanation of the output construction. In particular, the static trace does not yet establish why the zero-block transform is combined with the finalized accumulator output, or which caller-level field consumes the resulting bytes.


## The registered callback is file-backed

A GOT/relocation cross-check resolves the callback pointer written by `0x2bb88`:

- The helper loads the callback address through the relative-relocation slot at `0x546a8`.
- The relocated value is `0x2be49` (Thumb entry `0x2be48`).
- `0x2be48` is a small file-reading routine. It receives destination buffer, requested byte count, and output-length pointer; opens a fixed path using `fopen`, reads with `fread`, closes the file, and reports success only when the requested number of bytes was read.
- The callback ignores its context argument in this implementation. The path and open mode are loaded through literal-pool references; their string values have not yet been resolved.

This is stronger than the earlier generic callback description: at least this registered segment source is a fixed-path file read, not an arbitrary application callback. It is a native signing-input path; this finding is unrelated to Likee video playback or the app's video cache. The exact file identity and why its contents are included in the accumulator remain undetermined.


## Fixed-path callback strings resolved: it reads the OS random source

The literal-pool addresses in `0x2be48` resolve exactly:

- First argument to `fopen`: `0x685c` -> `/dev/urandom`.
- Second argument to `fopen`: `0x645b` -> `rb`.

Therefore the registered callback is not reading an app data file, credential file, or persistent signing-input file. It reads the operating-system random byte stream from `/dev/urandom`, with `fread(dst, 1, requested_count, fp)`, and succeeds only when the requested number of bytes is returned.

This changes the interpretation of the segment accumulator materially: at least one registered segment contributes fresh random bytes to the cryptographic construction. The native trace establishes the random-source path and exact read behavior, but it does not yet establish whether these bytes are a nonce, blinding material, salt, or another internal random input. The prior phrase “fixed-path file-backed signing input” should be read as an OS entropy source, not a stored file.
