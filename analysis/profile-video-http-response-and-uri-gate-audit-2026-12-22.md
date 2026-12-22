# Profile PCS HTTP fallback: response and URI gate audit

Reference: Likee 5.52.1 APK, SHA-256 verified in workflow run 50975986726. This report records static Java-source findings; it does not claim a live request was accepted.

## Confirmed request construction

The profile-feed HTTP fallback is `guj.d(qqa, callback)`, which queues a request to:

`https://welogapi.bigo.sg/welog_http2yy_ex`

Before transmission, `guj.v(w)`:
- assigns a sequence number through `s1l.v().u()`;
- obtains the request URI and chooses an `o8a` request-options object based on URI;
- reads the internal YYService token via `guj.y.u()`, backed by `vbs.G().Cf()`;
- serializes the protocol body using `qqa.marshallJson().toString()`;
- builds the JSON envelope fields `body`, `fromUid`, `token`, `token_ext`, `uri`, `ts`, `sign_ver`, and `sign`;
- signs UTF-8 bytes of `body + token + elapsedRealtime` through `SignUtil.sign2`;
- submits the URL and serialized envelope through `sp9.d().z(h6a.z(url, json, requestOptions)).h(callback)`.

`fromUid` is the unsigned 32-bit rendering of `yk3.A()`. `token_ext` is the empty string. `uri` is converted by `azc.z(qqa.uri())`. `ts` is `SystemClock.elapsedRealtime()`, not wall-clock Unix time. `sign_ver` comes from `SignUtil.getSignVersion()`.

## Response handling

The callback first checks the HTTP response wrapper's success predicate. A failed transport response is surfaced as `PTHttpException(status, message)`.

For a successful transport response, the body is parsed as JSON:
- If JSON contains `code == 403`, the code checks whether the body also contains `error` and `result`. If so, it treats the response as a structurally valid application response and forwards it to the RPC callback. Otherwise it records the failure through `o8a`, increments the URI error counter and fails with `response content invalid`.
- For other responses, the code follows the token-invalid path. On the first occurrence it marks the request as retried and places it in the token-refresh queue. If the retried request again receives a non-403 response, it reports `token invalid seqId=...` rather than queueing indefinitely.
- Network callback failures also increment the per-URI error count and fail the RPC callback.

The source therefore distinguishes HTTP transport success from the application-level response contract. HTTP 200 alone does not establish a successful PCS result.

## URI enable/disable gate

`f9a` maintains the HTTP URI allow-list in preferences:
- preference namespace: `https_proto_config`;
- key: `key_enable_http_uris`.
On network reconnection it restores enabled URI values. The profile request path is subject to this gate through the dispatcher and URI-specific request options.

For each URI, `f9a.w(uri)` increments a stored error counter. At three errors or more, `f9a` marks that URI disabled. This means repeated transport/application failures can suppress subsequent HTTP fallback attempts for that RPC URI.

## Remaining transport unknowns

The exported source extract currently does not contain definitions for `h6a`, `sp9`, `azc`, `o8a`, or `ue2`. Consequently, exact HTTP headers, body encoding/content type, connection timeout, TLS customization, proxy behavior, retry policy inside the shared HTTP client, and the precise mapping from request-options object to transport headers are not established here.

The GitHub Actions decompilation run 50975986726 remains at the JADX decode step; its source-export steps have not run. The report does not infer missing headers from common OkHttp defaults.

## Practical consequence

The internal PCS route is statically mapped through request serialization, token retrieval, signing, dispatch, and response parsing. The remaining hard blockers are the private YYService token source in a standalone client, missing transport helper implementations, and a live accepted response containing `video_url` or `video_water_url`. No server-hosted media URL has yet been obtained.
