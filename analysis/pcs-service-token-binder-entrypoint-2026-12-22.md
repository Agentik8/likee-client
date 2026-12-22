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


## Request model URI and wire-field layout (run 70)

The full original-APK export completed successfully. Focused Java source for `video.like.b3j` resolves the request URI and serialization layout:

- `b3j.uri()` returns decimal `1308189`, hexadecimal `0x13f61d`. This is the **request** URI; it is distinct from response model `c3j.uri() = 0x13f71d`.
- `b3j.marshall(ByteBuffer)` writes four fields in this order: `z` as int32, `y` as int32, `f11353x` (the source field assigned by call-site as `x=48`) as int32, then `w` as a length-prefixed string via `h1l.b`.
- `b3j.size()` is `12 + h1l.z(w)`.
- `b3j.seq()` / `setSeq()` read and write `y`, so `y` is the protocol sequence field, not a separately supplied user value at the call site.
- `h1l.b` writes a 16-bit string length followed by `str.getBytes()`; for null/empty it writes length zero. The method itself does not explicitly set ByteBuffer byte order. A shared frame helper `h1l.f` configures little-endian buffers, but the focused export has not yet established that this exact helper is used by the `e5b.x` path for this request.

The request tuple is therefore statically represented as `b3j(z=UID, y=transport sequence, x=48, w=network-util string)`, with serialized field order `z, y, x, w`. The request URI is `0x13f61d`; the response URI remains `0x13f71d`.

## Remaining transport boundary

The export identifies `e5b` as an interface and shows `jm0` invoking `e5b.x(b3j, jm0$o)`. It does not contain a concrete class implementing `e5b`, nor the concrete `ira` provider stored in `jm0.w`. Thus the request's protocol ID and model serialization are now known, but the exact `ProtoXImpl`/Linkd dispatch, URI registration, and callback response matching are not yet established from this report. No live token or server response was captured.


## Concrete transport injection traced through app startup (2026-12-22)

A full-class Smali export now resolves the immediate injection site in `video.like.cas.<init>(Context)`:

1. The constructor builds a Titan configuration object via `std$z`, including `bl0`, `vtd`, `zdk`, `yas`, and the visitor service configuration.
2. It calls `sg.bigo.titan.w.e().c(std)`, receiving a `video.like.qtd` provider, then casts the returned object to `sg.bigo.titan.y$y` for storage.
3. It obtains two distinct interfaces from that provider:
   - `qtd.h() -> video.like.ira`
   - `qtd.o() -> video.like.asa`
4. The `asa` object is configured with the app HTTP client (`sp9.j() -> t2i`) via `asa.c2(t2i)`, plus app callbacks/configuration. It is also passed as the `e5b` argument to `jm0(Context,hbs,vfa,e5b,ira)`, because `asa` extends `e5b`.
5. The separate `ira` object is passed as the final constructor argument to `jm0`.

This is stronger than merely knowing that `jm0` receives an injected interface: the concrete object is sourced from the Titan `qtd` factory. The exact concrete class returned by `qtd.o()` remains unproven from this export alone. Candidate implementations include the ProtoX Linkd wrapper `sg.bigo.titan.lbslinkd.protox.protoxwrapper.linkd.y` (which directly implements `asa`) and app-side adapters `mh1/q5e/lh1`; class declarations alone do not prove which instance is selected.

The sibling `ira` hierarchy includes `sg.bigo.titan.lbslinkd.protox.protoxwrapper.lbs.z` and app wrappers such as `wtd/gh1`, but it is a separate dependency and should not be confused with the `e5b` request sender passed to `jm0`.

Evidence: `analysis/pcs-transport-concrete-class-bodies-2026-12-22.md`. A focused Titan factory trace is queued as workflow run `51003926191`; it will inspect `qtd`, `sg.bigo.titan.w`, and concrete provider construction paths.


## ProtoX Linkd sender method identified (static Smali, 2026-12-22)

The full body of `sg.bigo.titan.lbslinkd.protox.protoxwrapper.linkd.y` confirms that it implements `video.like.asa`, which extends `video.like.e5b`. Its method `x(k5b, t4m)` is a direct ProtoX request path:

- constructs `SendParamsWrapper$y`;
- sets the request priority/parameter from `video.like.bds.x()`;
- creates `ProtoXLinkd$6` as the `YYRequestCallback` adapter;
- calls `sg.bigo.protox.y.p(k5b, callback, SendParamsWrapper)`.

This method signature matches the `e5b.x(b3j, jm0$o)` call in `jm0.id()`. The wrapper therefore provides a concrete implementation capable of carrying the service-token request through ProtoX Linkd. Its sibling `A(k5b,t4m)` and `H(k5b,t4m,boolean)` methods also dispatch via `sg.bigo.protox.y.p(...)`, with different send-parameter settings.

Important boundary: this establishes the concrete sender implementation and its behavior, but not yet that the Titan factory selected this exact class for `qtd.o()` in the observed startup configuration. The factory-selection trace is still running (workflow `51003926191`). Do not treat ProtoX selection as runtime-confirmed until the factory's `o()` implementation and branch condition are traced.


## Factory trace refinement: two distinct Linkd-capable implementations

The concrete-class export reveals a second, app-side Linkd implementation that must be distinguished from the direct ProtoX wrapper:

- `video.like.q5e` is a concrete class extending abstract `video.like.mh1`, which implements `asa` and `e5b`.
- Its inherited `mh1.x(k5b,t4m)` builds request options and calls `mh1.e(k5b,t4m,n1l)`; that path serializes the protocol message and hands it to the `e17` transport layer.
- `video.like.lh1` is an abstract delegating adapter around a `q5e` instance.
- Separately, `sg.bigo.titan.lbslinkd.protox.protoxwrapper.linkd.y` directly implements `asa` and sends through `sg.bigo.protox.y.p(...)`.

Therefore, the earlier statement that the ProtoX wrapper is a concrete compatible sender remains true, but it does not establish that it is the selected sender. The Titan factory `ttd.F(...)` must be inspected to distinguish direct ProtoX wrapper from the app-side `q5e/lh1` path. The second focused factory export is run `51004284726`.


## Titan factory branch condition recovered (2026-12-22)

The second factory export resolves the exact branch logic in `video.like.ttd.F(..., std, ..., processType)`. The returned `qtd` implementation is selected as follows:

- If `std.w == false` (the `isEnableProtoX` configuration flag), the factory constructs `video.like.el0` (legacy LBS/Linkd path).
- If `std.w == true` and `processType == 1`, it calls `ProtoXImpl.K()`. When that gate is true, it constructs `sg.bigo.titan.lbslinkd.protox.ProtoXImpl`; when false, it logs `createLbsLinkd but protox so load fail` and falls back to `el0`.
- If `std.w == true` and `processType == 2`, it constructs `sg.bigo.titan.lbslinkd.protoxipc.ProtoXIpcUiImpl`.
- If `std.w == true` and `processType == 3`, it checks `ProtoXImpl.K()`; on true it constructs `video.like.g2l`, otherwise falls back to `el0`.
- Any other process type throws an unknown-process-type exception.

The app-side setup log labels `std.w` as `isEnableProtoX` and assigns it from `e2l.y()`; the factory's process type argument is supplied from `tip.r()` by `sg.bigo.titan.w.c(std)`.

This proves the selector logic and identifies the ProtoX implementation for the (enabled, processType=1, ProtoX-loaded) branch. It does **not** prove which branch was active in a particular run: static APK analysis does not reveal the runtime value of `e2l.y()`, `tip.r()`, or `ProtoXImpl.K()`. Therefore the actual selected provider for the captured app process remains unconfirmed without runtime state/logs. The app code also obtains `qtd.o()` from the returned `qtd`; the ProtoX wrapper is the concrete `asa` sender used by the ProtoX implementation, but the selected `qtd.o()` instance is branch-dependent.


## ProtoX enablement default and configuration source (2026-12-22)

The completed Titan factory trace also exports the static initializer of `video.like.e2l`:

- It reads integer configuration `v_app_status/use_protox_config` through `video.like.mgn.z(...)`.
- The default value passed to the configuration lookup is integer `0`.
- `e2l.y()` returns true only when the resolved integer equals `2`; otherwise it returns false.
- `cas` places `e2l.y()` into `std.w` as `isEnableProtoX`, and `ttd.F` uses that boolean to choose the legacy `el0` path or a ProtoX branch.

This establishes the **static default** as ProtoX disabled unless the configuration provider supplies value 2. It does not establish the effective value in a real app process: `mgn.z` may resolve a remotely or locally overridden configuration, and the static APK does not contain the runtime result. The process type is separately passed from `tip.r()`; its effective value also remains unknown.

Next static target: trace `mgn.z` and the config key `v_app_status/use_protox_config` to determine its persistence/remote-update sources, and trace the builder that populates `tip.v` (the process type). No runtime branch is claimed.
