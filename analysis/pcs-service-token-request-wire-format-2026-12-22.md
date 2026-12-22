# PCS service-token request: URI and wire layout

Date: 2026-12-22

## Confirmed request construction

The private Binder entry point is `IAppUserManager.id(o7b)`, Binder transaction 27. Its implementation is `video.like.jm0.id(o7b)`.

The method constructs a fresh `video.like.b3j` and assigns:

- `b3j.x = 48` (`0x30`);
- `b3j.z = hbs.D()`, which returns `SDKUserData.uid` when nonzero, otherwise `SDKUserData.visitorUid`, otherwise 0;
- `b3j.w = hbs.A5()`, which returns `sg.bigo.sdk.network.util.y.w(context)`.

The request is submitted through the injected `e5b` field:
`e5b.x(b3j, new jm0$o(listener))`.

## Request URI

The request model's `uri()` returns:

- hex: `0x13f61d`
- decimal: `1308189`

This is distinct from the response model `c3j.uri()`, which returns `0x13f71d` (decimal 1,308,445). The two IDs must not be conflated.

## Binary request layout

`b3j.marshall(ByteBuffer)` writes fields in this order:

1. `z`: 32-bit integer (UID or visitor UID);
2. `y`: 32-bit sequence ID (assigned by the protocol framework through `setSeq`);
3. `x`: 32-bit integer, set by caller to 48;
4. `w`: string encoded by `h1l.b(String, ByteBuffer)`.

The model's `size()` is `12 + h1l.z(w)`. Thus the fixed prefix is 12 bytes and the final field is a variable-length encoded string. The exact string-prefix encoding and ByteBuffer byte order are not established by this class alone; they depend on the helper/framework implementation.

The corresponding `unmarshall` reads three 32-bit integers in the same order, then reads a string using `b1l.z(ByteBuffer)`.

## Response and token persistence

The callback is `jm0$o extends t4m<c3j>`. Its `onResponse(c3j)` forwards directly to `jm0.v(c3j, listener)`; timeout reports error 13.

`c3j` is the response model. Its fields are three 32-bit integers, a 16-bit status, and a length-prefixed byte array `v`. `jm0.v` treats status 0 or 200 as success, copies `c3j.v` into `SDKUserData.token`, and calls `save()`. The token is then read by `hbs.Cf()` through the private `IYYConfig` Binder interface.

## Transport boundary

The `e5b` instance is constructor-injected into `jm0` by `cas`; it is not created by `jm0`. The app's Titan factory selects the concrete transport based on the ProtoX MMKV flag and process type. The static branch table and possible ProtoX Linkd implementation are documented separately in:

- [Titan ProtoX provider selection](titan-protox-provider-selection-trace-2026-12-22.md)
- [Titan ProtoX configuration provenance](titan-protox-config-provenance-2026-12-22.md)
- [PCS transport implementation and injection](pcs-transport-implementation-and-injection-trace-2026-12-22.md)

The current static trace establishes the request model, URI, serialization order, callback, and token persistence. It does not establish which transport branch is active in a particular running installation, nor does it provide a captured live request/response.

## Evidence boundary

This is static analysis of the verified Likee 5.52.1 APK. No live token was obtained and no request was replayed. The response URI is not evidence that the request URI is the same. The string field is the value returned by `hbs.A5()`; its semantic meaning should not be guessed from the helper name alone.


## Provenance of the two caller-supplied values

The full exported `hbs` implementation resolves the integer field precisely: `hbs.D()` returns `SDKUserData.uid` when nonzero; otherwise it returns `SDKUserData.visitorUid` when nonzero; otherwise 0. This is a fallback identity selector, not a combination of the two IDs.

The string field is returned by `hbs.A5()`, whose implementation is exactly `sg.bigo.sdk.network.util.y.w(context)`. The current evidence identifies the producer and its Context argument, but not the internal construction or semantic label of that string. It should therefore be described as a context-derived network-SDK string, not guessed to be a device ID, app key, signature, or user agent.
