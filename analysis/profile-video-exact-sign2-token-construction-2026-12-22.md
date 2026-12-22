# Profile PCS HTTP request: exact signer and token flow

Reference: Likee 5.52.1 APK, SHA-256 verified by workflow run 50973442059. Source extracted by JADX 1.5.1. Static analysis only; no live request was made.

## Confirmed dispatch

The profile puller invokes `x.W(...)`, which constructs `t9j` (`PCS_KKBatchGetVideoPost`) and calls `enh.x().w(0, t9j, callback)`. The mode-0 branch reaches `guj.a().d(qqa, callback)`. The `guj.d` method sets the URL to:

`https://welogapi.bigo.sg/welog_http2yy_ex`

and calls the shared HTTP client with a JSON request body.

## Exact request construction in guj.v

Before serialization, the request gets a sequence number from `s1l.v().u()`. The protocol body is:

`qqaVar.marshallJson().toString()`

The outer JSON object contains:

| Field | Value |
|---|---|
| `body` | serialized protocol JSON string |
| `fromUid` | unsigned 32-bit value of `yk3.A()`, rendered as a string |
| `token` | service token from `dhb.Cf()`, converted from bytes to String |
| `token_ext` | empty string |
| `uri` | `azc.z(qqaVar.uri())` |
| `ts` | `SystemClock.elapsedRealtime()`, rendered as a string |
| `sign_ver` | `SignUtil.getSignVersion()`, rendered as a string |
| `sign` | lowercase hex encoding of `SignUtil.sign2(UTF8(body + token + timestamp))` |

The exact signing helper is:

`u(long ts, String body, String token)`

It forms `body + token + ts`, encodes UTF-8, calls `SignUtil.sign2` via `RunUtil.safelyRun(new huj(...))`, and converts the returned bytes through `mnq.y(length, bytes)`. The `huj.run()` source explicitly calls `SignUtil.sign2(this.y.getBytes("utf-8"))`. `mnq.y` renders every output byte as exactly two lowercase hexadecimal digits (leading zero for values below 0x10). Thus the `sign` field is lowercase hex of the native byte array; this source alone does not determine the returned byte-array length for every runtime build.

This confirms that the profile-feed HTTP request itself uses native `sign2`; this is no longer an inference from the separate `welog_http2yy_ex` path.

## Service-token acquisition and refresh

The nested `guj.y` token manager caches a String token. When empty, it obtains the YY config facade through `vbs.G()`, calls `dhb.Cf()`, and converts the returned byte array to String.

If the token is empty, the request is queued and the manager invokes `vbs.A()`, then `mba.id(new z8m(iuj))` to request/update token state. On a token-invalid response, the request is retried through the same token-update queue. A second invalid-token result fails with `update token fail`. The `dhb` Binder proxy identifies the config interface descriptor as `com.yy.sdk.config.IYYConfig`; `Cf()` performs Binder transaction code `6` and reads a byte array from the reply. This is a private YYService configuration/authentication flow; the source does not map it to the REST login cookie. The refresh callback `iuj.w()` repeats the same `vbs.G().Cf()` read after the service operation succeeds. If the returned bytes are null or the service is unavailable, the manager increments its retry counter; the failure path eventually reports `update token fail`.

## Response and media fields

The mode-0 dispatcher parses the HTTP response JSON into `u9j` (`PCS_KKBatchGetVideoPostRes`). The response model parses `result.posts` into VideoPost objects. VideoPost maps `video_url`, `video_water_url`, and `urls` to media fields.

This proves the response schema can carry server media URLs. It does not prove a current server response will populate them or that the endpoint currently accepts this legacy app version.

## Remaining unknowns

- `h6a.z(url, json, requestOptions)` and the shared HTTP client still need inspection to establish exact HTTP headers, timeout/retry behavior, TLS/client metadata, and whether additional transport headers are injected.
- The concrete service-token refresh implementation behind `mba.id` and callback `z8m/iuj` remains to be traced end-to-end.
- Native `sign2` implementation is only statically reconstructed in part; its final output width is known, but a working independent implementation has not been produced.
- No current live PCS response containing a playable URL has been obtained.

## Evidence

- `analysis/original-likee-yyservice-core-source.md`: exact decompiled sources for `guj`, `huj`, `yk3`, `vbs`, `dhb`, `t9j`, and `u9j`.
- `analysis/profile-video-dispatch-followup-2026-12-22.md`: dispatcher and VideoPost media-field extracts.
- Workflow run: https://github.com/Agentik8/likee-client/actions/runs/50973442059
