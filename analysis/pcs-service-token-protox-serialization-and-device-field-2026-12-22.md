# PCS service-token request: device fingerprint and concrete ProtoX wire path

Date: 2026-12-22  
Source: verified Likee 5.52.1 APK (SHA-256 `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`), focused Smali export.

## 1. Exact derivation of request field w

The request builder calls `hbs.A5()`. That method calls `sg.bigo.sdk.network.util.y.w(context)`.

The `y.w(context)` method:
1. Ensures the SDK `DFData` object is initialized.
2. Reads `DFData.devId`.
3. Concatenates the device-ID string with `context.getPackageName()`.
4. Passes the concatenated string to `video.like.mnq.C(String)`.

The implementation of `mnq.C(String)` is now recovered:
- null input returns null;
- otherwise it calls `String.getBytes()` (no explicit charset);
- computes `MessageDigest.getInstance("MD5").digest(bytes)`;
- converts the complete digest to lowercase hexadecimal using `mnq.y(length, digest)`.

Therefore, for a non-null input, request field `w` is the lowercase 32-character MD5 hex digest of the platform-default-charset bytes of:

`DFData.devId + context.getPackageName()`

This is not a raw Android ID or hardware serial. The underlying `DFData.devId` acquisition/generation algorithm remains a separate question. Because `getBytes()` has no explicit charset, the source does not pin the input encoding to UTF-8.

## 2. Concrete serialization path for the token request

The dependency chain is now closed statically for the ProtoX Linkd implementation:

`jm0.id(callback)`
→ `e5b.x(b3j, jm0$o)`
→ injected `asa` implementation's `x(k5b, t4m)`
→ `sg.bigo.titan.lbslinkd.protox.protoxwrapper.linkd.y.x(...)`
→ `sg.bigo.protox.y.p(...)`
→ `h1l.f(uri, model)`
→ `YYRequest`
→ `YYProtoX.sendLinkdWithParams(...)`.

The concrete Linkd adapter `linkd.y.x` builds `SendParamsWrapper`, wraps the callback as `ProtoXLinkd$6`, then calls `sg.bigo.protox.y.p`.

The ProtoX sender method `sg.bigo.protox.y.p`:
- assigns a sequence ID if the model has none;
- obtains the model URI;
- calls `h1l.f(uri, model)` to serialize the request;
- creates `YYRequest(requestUri, responseUri, seq, byteArray)`;
- calls `YYProtoX.sendLinkdWithParams`.

The serializer `h1l.f`:
- allocates exactly `model.size() + 10` bytes;
- explicitly sets `ByteOrder.LITTLE_ENDIAN`;
- writes a 32-bit total frame length;
- writes a 32-bit request URI;
- writes a 16-bit status/header value `200`;
- then calls the model's `marshall(ByteBuffer)`;
- flips the buffer before returning.

For `b3j`, model marshalling writes:
1. `z` as int32 (UID, sourced from main UID or visitor UID);
2. `y` as int32 (sequence ID);
3. `x` as int32 (48);
4. `w` as a length-prefixed string.

The string helper `h1l.b` writes a 16-bit byte length followed by `String.getBytes()` bytes; it does not explicitly set a charset. The frame's little-endian byte order is explicit. The byte order used for the 16-bit string length is therefore little-endian in this exact ProtoX path.

## 3. What is proven, and what remains conditional

The request's serialization and ProtoX Linkd send implementation are now statically connected. This removes the earlier uncertainty about whether `h1l.f` is actually used by the ProtoX sender.

The remaining selection condition is at the Titan provider factory:
- normal app startup sets process type to 3;
- the ProtoX feature flag comes from MMKV-backed `v_app_status/use_protox_config`, default 0, enabled only when the resolved value is exactly 2;
- for process type 3, the factory selects the ProtoX implementation when the flag is enabled and ProtoX is loaded; otherwise it selects the ordinary LBS/Linkd fallback.

The static APK proves the branches and request path, but not the runtime MMKV value or whether ProtoX is loaded in a particular app session. Thus the exact request format is established for the ProtoX branch, while actual runtime branch selection remains unobserved.

No live service-token request was sent by this analysis. No service token or server-hosted video URL has been retrieved. The response callback still indicates that a successful token response supplies bytes saved as `SDKUserData.token`.

## 4. Primary source locations in this repository

- `analysis/pcs-token-wire-helper-disassembly-2026-12-22.md` — extracted Smali for `mnq`, ProtoX sender, Linkd adapter, serializer, and request model.
- `analysis/pcs-service-token-request-wire-audit-2026-12-22.md` — request model and prior wire-format findings.
- `analysis/titan-protox-config-and-provider-findings-2026-12-22.md` — MMKV feature flag, process type, and provider factory selection.
- `analysis/service-token-ingress-trace-2026-12-22.md` — Binder entry point, request construction, callback, and token storage.

## Conclusion

The request field previously described only as a derived value is now precisely identified: MD5-hex of `DFData.devId + packageName`, using platform-default string encoding. The ProtoX sender's concrete serialization path is also confirmed: little-endian frame header followed by the `b3j` payload, then `sendLinkdWithParams`. The unresolved issue is no longer the ProtoX wire serializer; it is whether a given runtime session selects the ProtoX branch and can obtain the internal token from the service.
