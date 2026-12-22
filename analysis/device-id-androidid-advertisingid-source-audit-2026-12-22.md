# Device ID source audit — Android ID and Advertising ID

APK: Likee 5.52.1, SHA-256 verified as ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7.

## Android ID

Class: `sg.bigo.sdk.network.util.u`.

- `u.x(Context)` obtains `Context.getContentResolver()` and calls `Settings.Secure.getString(resolver, "android_id")`.
- The value is rejected when null/empty, shorter than 8 characters, or made entirely of the character `0`.
- `u.y(Context)` returns the cached validated value.

This is direct evidence of the Android API used; it is not inferred from the field name.

## Advertising ID handoff

- `u.z(Context)` calls `video.like.mnq.w()`.
- `mnq.w()` returns static field `mnq.v`.
- `mnq.G(String)` is a setter for that field.
- In the exported Smali, the static initializer sets the field to the empty string. The focused cross-reference search did not identify a caller of `mnq.G(String)`.

Therefore the return path is confirmed, but the upstream producer of the cached Advertising ID is not yet established. Do not claim a particular provider (for example Google Play services AdvertisingIdClient) until a concrete call chain is found.

## Effective devId selection

The previously documented selector checks Advertising ID first, then IMEI, then Android ID, then UUID. The ordinary fresh DFInfo collector initializes IMEI to an empty string, so for that collector the effective path is:

1. cached Advertising ID, if populated;
2. validated Android ID;
3. UUID fallback.

The request field subsequently uses MD5 of the selected `DFData.devId` concatenated with the app package name, encoded using the platform-default `String.getBytes()` charset, and rendered as lowercase hex. This MD5 is the derived `b3j.w` value, not the raw device identifier.

## Remaining boundary

Static analysis has not established which component calls `mnq.G(String)` at runtime or whether that value is populated on a fresh install. No runtime device value was collected.
