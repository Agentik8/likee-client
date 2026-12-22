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


## Additional callback confirmation

The exported `jm0` Java source and Smali confirm the callback class:

- `jm0.id(o7b)` creates `b3j`, sets request field `x=48`, sets `z=hbs.D()`, sets `w=hbs.A5()`, then calls `e5b.x(b3j, new jm0$o(listener))`.
- `jm0$o` extends `t4m<c3j>`.
- `jm0$o.onResponse(c3j)` directly calls `jm0.v(jm0, c3j, listener)`.
- `jm0$o.onTimeout()` reports operation failure 13.
- The Binder proxy method `mba.id(o7b)` transacts code 27 with descriptor `com.yy.sdk.module.userinfo.IAppUserManager`; the Binder stub's case 27 invokes `jm0.id(...)`.

This closes the request-to-response callback identity. The request URI and the actual `e5b` transport implementation remain pending the focused model/adapter export. The response URI remains `0x13f71d`; it must not be mistaken for the request URI.


## Request argument provenance refinement

The getters passed into b3j are now resolved at the hbs implementation boundary:

- hbs.D() returns the active account UID when nonzero, otherwise the visitor UID, otherwise 0. It reads SDKUserData.uid and SDKUserData.visitorUid.
- hbs.A5() returns sg.bigo.sdk.network.util.y.w(context). The called SDK utility method is not present in the focused source export, so the semantic identity and exact value of this string remain unverified. It must not be labelled a device ID, app key, or token without inspecting that method.
- b3j.x is assigned integer 48 (0x30).

Thus the statically established request tuple is b3j(x=48, z=active-or-visitor-UID, w=network-util.y.w(appContext)). This describes object fields at the call site; it does not yet establish their serialized wire names or the request URI.
