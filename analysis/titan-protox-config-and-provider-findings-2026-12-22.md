# Titan ProtoX configuration and provider-selection findings

Date: 2026-12-22. Source: Likee 5.52.1 APK, SHA-256 verified.

## 1. ProtoX enablement is a persisted local setting lookup

`video.like.e2l.<clinit>()` reads:

- MMKV-backed SharedPreferences file: `v_app_status`
- key: `use_protox_config`
- default: integer `0`
- type selector: integer `0` (int)

It stores the resolved integer in static field `e2l.y`; ProtoX boolean `e2l.z` is true only when the value equals exactly `2`.

`video.like.mgn.z(file,key,default,type)` obtains the SharedPreferences instance through `SingleMMKVSharedPreferences.w.y(file)`, then calls `getInt(key, default)`. The setter family `mgn.w/x` writes to the same preference store. This proves the setting is read from local persisted MMKV-backed preferences. It does not establish whether an earlier server/config-sync path may populate that preference; no such writer for this specific key is established in this report.

Because `e2l` reads the value in its class initializer and caches it in static fields, changes made after class initialization do not automatically change the cached value in this process.

## 2. processType is an explicit Titan config input, not inferred inside the factory

`video.like.tip$z.z(Context, int processType, ...)` validates that processType is one of 1, 2, or 3, then stores it in `tip.v`. `tip.r()` returns that field. Titan bootstrap `sg.bigo.titan.w` passes `tip.r()` as the final argument to `video.like.ttd.F(...)`.

Thus the factory receives a preselected process type. The builder method's caller supplies it; the factory does not discover it from Android process name in the shown code. The current exported references do not establish which caller value is used by the app's specific `cas` startup path, so runtime processType remains unknown.

## 3. Exact provider factory branches

In `ttd.F(..., processType)`, if `std.w` (ProtoX enabled) is false, it constructs `video.like.el0` for the LBS/Linkd transport.

If ProtoX is enabled:

- processType 1: `ProtoXImpl` if `ProtoXImpl.K()` reports loaded; otherwise fallback `el0`.
- processType 2: `ProtoXIpcUiImpl`.
- processType 3: `g2l` if `ProtoXImpl.K()` reports loaded; otherwise fallback `el0`.
- other values throw an unknown-process-type RuntimeException (although builder validation restricts values to 1,2,3).

The factory returns a `qtd` containing the selected implementations. `cas` then obtains `qtd.h()` as `ira` and `qtd.o()` as `asa`, configures the `asa` with the app HTTP client, and passes `asa` as the `e5b` argument into `jm0`. Since `asa` extends `e5b`, this is the concrete transport interface used by the token request `jm0.id()`.

This confirms the injection path but not the runtime concrete class because both cached ProtoX preference and the processType caller value are runtime-dependent.

## 4. Consequence for token recovery

The service-token request is dispatched by `jm0.id(callback)` through its injected `e5b` object. The next required static-analysis step is to trace the caller that constructs `tip` and supplies processType, then follow the selected `qtd.o()` implementation's `x(b3j, jm0$o)` dispatch and recover `b3j.uri()` plus its serialization.

## Evidence boundary

This is static analysis of the verified APK. It does not demonstrate a live service-token response, current effective MMKV setting, active processType, or successful server video URL response.


## 4. App startup supplies processType 3

A complete call-site trace in `video.like.j6n` resolves the previously open process-type input for the normal application Titan bootstrap. During startup, `j6n` creates `tip$z`, configures its collaborators, then invokes:

```smali
const/4 v4, 0x3
invoke-virtual/range {v2 .. v7}, Lvideo/like/tip$z;->z(Context, int, g27, ei0, t31) -> tip
invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;
invoke-virtual {v3, v2}, Lsg/bigo/titan/w;->g(tip)
```

Thus the normal `j6n` app-startup path explicitly configures `processType = 3`; it is not guessed from process name. `w.g(tip)` installs that configuration in the Titan singleton subsequently used to obtain `qtd` in the `cas` setup path. On this path, the ProtoX-enabled factory branch is therefore `g2l` when `ProtoXImpl.K()` reports loaded, otherwise fallback `el0`. If ProtoX is disabled by the cached MMKV flag, the selected transport is `el0` regardless.

This resolves process type for the traced normal startup path. It still does not establish the effective runtime value of `v_app_status/use_protox_config` on a particular device; its static default is 0 and it is read from MMKV-backed preferences and cached at class initialization.
