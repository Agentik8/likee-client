# PCS service-token request wire audit — 2026-12-22

Verified source: Likee 5.52.1 APK, SHA-256 `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`. Evidence is static Smali; no live Binder/ProtoX request was executed.

## Request model b3j

`video.like.b3j` implements `k5b`. Its `uri()` returns `0x13f61d` (1,308,189). The `marshall(ByteBuffer)` method writes, in order:

1. `z` as `putInt`
2. `y` as `putInt` (the sequence ID; `seq()` returns this field)
3. `x` as `putInt`
4. `w` via `h1l.b(String, ByteBuffer)`

The request builder in `jm0.id()` sets `x=48`, `z=hbs.D()`, and `w=hbs.A5()`. The protocol framework assigns `y` through `setSeq`.

## String encoding

`h1l.b(String, ByteBuffer)`:
- For nonempty strings, calls Java `String.getBytes()` with no explicit charset.
- Writes the resulting byte length as a 16-bit short, then the bytes.
- For null/empty strings, writes a zero short.

`h1l.z(String)` computes the encoded size using the same `getBytes()` call plus two bytes.

The default decoder `h1l.l(ByteBuffer)` reads a signed short, interprets a negative value as unsigned 16-bit length, reads that many bytes, and constructs `new String(byte[])` without an explicit charset. `b1l.z(ByteBuffer)` normally delegates to this decoder. There is an alternate UTF-8 decoding branch gated by `w99.z` and `ABSettingsConsumer.k3()`; that branch alone does not establish that the encoder uses UTF-8. Therefore the exact charset is platform-default at these call sites, not explicitly pinned to UTF-8 in the source.

## Byte order boundary

The helper `h1l.f(int, o2g)` allocates a frame buffer and explicitly sets `ByteOrder.LITTLE_ENDIAN`; it writes a 32-bit frame length, 32-bit URI, 16-bit status value 200, then invokes the model's `marshall()`. This proves the framing helper's byte order and layout.

However, the focused trace has not yet established that the specific `b3j` request sent through the injected `e5b.x()` / ProtoX transport is serialized by this exact `h1l.f()` call path. The sender implementation delegates into Titan/ProtoX. Do not treat little-endian as proven for the actual token request until the concrete ProtoX serialization path is linked to this helper or its buffer configuration is recovered.

## Meaning of request field w

`hbs.A5()` delegates to `sg.bigo.sdk.network.util.y.w(context)`. That method:
1. ensures the SDK `DFData` object is initialized;
2. reads `DFData.devId`;
3. concatenates that value with `context.getPackageName()`;
4. passes the concatenated string to `mnq.C(String)` and returns the result.

Thus `w` is a derived string based on the SDK device identifier and Android package name. The exact transformation performed by `mnq.C` has not yet been established; do not label it MD5, SHA, an Android ID, or a hardware identifier.

## Current evidence boundary

Confirmed statically:
- request URI and model field order;
- x/z/w values supplied by the request builder;
- sequence ID stored in y;
- 16-bit length prefix for w and platform-default byte conversion;
- the separate framing helper's little-endian envelope;
- w's inputs are SDK DFData.devId and package name.

Still unresolved:
- exact runtime value of devId and resulting w;
- implementation/algorithm of `mnq.C`;
- effective ByteBuffer order on the concrete ProtoX request path;
- exact selected transport implementation under the effective runtime ProtoX configuration;
- live response containing a service token.

Source extracts: `analysis/pcs-token-wire-helper-disassembly-2026-12-22.md`, `analysis/service-token-ingress-trace-2026-12-22.md`, and `analysis/titan-protox-config-and-provider-findings-2026-12-22.md`.
