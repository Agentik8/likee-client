# DFInfo device-ID selection and PCS token request field

Source: SHA-256 verified Likee 5.52.1 APK. Static Smali trace.

## Confirmed selection order

`sg.bigo.sdk.network.util.z.u()` returns the first non-empty value in this order:

1. `advertisingId` — field `u`.
2. `imei` — field `x`.
3. `androidId` — field `v`.
4. `UUID.randomUUID().toString()` — fallback when all three are empty.

The log strings in the same method explicitly label the selected source. This is a precedence chain; it does not prove that every source is available or readable on a particular Android version/device.

## Where the candidate values are populated

`sg.bigo.sdk.network.util.z.w(Context)` constructs the DFInfo object:

- `advertisingId` is assigned from `sg.bigo.sdk.network.util.u.z(Context)`.
- `androidId` is assigned from `sg.bigo.sdk.network.util.u.y(Context)`.
- `imei` is explicitly initialized to the empty string in this method.
- It also collects process UID, storage capacity, first-install time, selected system properties, and other device diagnostics; these are not selected by `z.u()` as the devId source.

The concrete implementations of `sg.bigo.sdk.network.util.u.y/z` are still being exported/audited. Therefore the exact provider/API used for advertising ID and Android ID is not yet asserted here.

## PCS token request field

`hbs.A5()` calls `sg.bigo.sdk.network.util.y.w(Context)`. That method concatenates:

`DFData.devId + context.getPackageName()`

and passes the resulting string to `video.like.mnq.C(String)`.

`mnq.C(String)` computes MD5 over `String.getBytes()` (no explicit charset) and returns the full digest as 32 lowercase hexadecimal characters. This value is assigned to request model `b3j.w`.

## Boundaries

- The exact ID source depends on runtime availability and Android permission/provider behavior.
- This is static analysis of Likee 5.52.1, not a runtime observation from a device.
- It does not reveal the value of any user's identifiers.
- It does not produce the private YYService token itself; it describes one input field in the token-request model.


## Runtime-construction qualification

The generic selector `z.u()` supports four branches in order: advertising ID, IMEI, Android ID, then random UUID. However, the ordinary context collector `z.w(Context)` explicitly assigns `imei = ""` before it populates the advertising ID and Android ID fields. Consequently, in the ordinary fresh-collection path, the effective sequence is advertising ID → Android ID → random UUID. The IMEI branch is reachable only if another path supplies a non-empty `imei` field (for example, deserialization or another population path); this collector does not read IMEI from TelephonyManager.

The helper implementations `sg.bigo.sdk.network.util.u.y(Context)` and `u.z(Context)` are the next source-level audit targets. Their precise Android APIs/providers are not asserted until their method bodies are inspected.
