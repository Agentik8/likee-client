# PCS service-token RPC entry-point trace

Reference: Likee 5.52.1 original APK, SHA-256 verified in the full-APK analysis workflow.

## Confirmed call chain

1. The `video.like.mba` Binder interface is `com.yy.sdk.module.userinfo.IAppUserManager`.
2. Its `id(o7b callback)` method is Binder transaction **27**. The proxy writes the interface token, callback Binder, and calls `transact(27, ...)`.
3. The Binder stub dispatches transaction 27 to `jm0.id(o7b)`.
4. `jm0.id` creates request model `b3j`, sets:
   - `b3j.x = 0x30` (the local app's request field; semantics not yet established);
   - `b3j.z = hbs.D()` (the current user/visitor UID selector);
   - `b3j.w = hbs.A5()` (a string from the service configuration facade).
5. It creates callback `jm0$o` and dispatches request+callback through `e5b.x(k5b, t4m)`.
6. On the response side, `c3j` implements `k5b` and its `unmarshall(ByteBuffer)` reads three 32-bit integers, a 16-bit status, and a length-prefixed byte array into field `v`. Its `uri()` returns `0x13f71d`.
7. `jm0.v(c3j, o7b)` treats status 0 or 200 as success; then copies `c3j.v` into `SDKUserData.token` and calls `save()`.

## Evidence boundary

The above statically confirms the Binder entry point, request model, callback registration, response model URI, response field layout, and token persistence sink.

It does **not yet** prove the URI of request model `b3j`, the exact implementation of `jm0$o`, or the transport's matching of the response URI to this callback. Those require exporting `b3j.smali`, `jm0$o.smali`, and the relevant `e5b` dispatcher / callback adapter. Do not equate `0x13f71d` with the request URI: it is the response model's URI.

No live service-token value or live response was captured. This is static analysis only.
