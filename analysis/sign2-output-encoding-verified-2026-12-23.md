# SIGN2 output encoding — verified against Likee 5.52.1

Date: 2026-12-23  
Reference APK SHA-256: `ecbfa6d11408f69537dbc83c8b11831c38775dd392919c1351809c0c7c00ffe7`

## Exact call chain

The profile HTTP signer in `video.like.guj.u(long, String, String)` builds:

```java
String input = bodyJson + token + elapsedRealtime;
byte[] bytes = input.getBytes("utf-8");
mnq.y(bytes.length, bytes);
RunUtil.safelyRun(new huj(resultHolder, input));
return resultHolder[0] == null ? "" : mnq.y(resultHolder[0].length, resultHolder[0]);
```

The `video.like.huj.run()` implementation is:

```java
this.z[0] = SignUtil.sign2(this.y.getBytes("utf-8"));
```

The exact byte-to-string conversion in `video.like.mnq.y(int, byte[])` iterates over the byte array, masks each byte with `0xff`, prefixes values below 16 with `0`, and appends `Integer.toHexString(value)`. Therefore the wire representation is lowercase hexadecimal, two characters per raw byte.

## Consequence for the Viewer bridge

The device diagnostic previously reported 20 raw bytes from `sign2()`. This is consistent with the original conversion: 20 bytes become a 40-character lowercase-hex string. It is not a mismatch with `getSignLen() == 64`; that method's value is not used as the output-array length in this call chain.

The Viewer signer bridge now exposes:
- `toHex(byte[])`: the same lowercase-hex conversion;
- `signHex(byte[])`: native `sign2()` followed by that conversion.

The diagnostic checks the known conversion vector `00 0f 10 ff -> 000f10ff` and reports only output length and the test result. It never logs the actual signature.

## Remaining blockers

This closes only the output-encoding question. It does not prove that the native signer produces a server-accepted signature for a live request. A valid service token from the original YYService/PCS token ingress is still required, as are the exact URI mapping and transport request options. No static personal token is embedded in the APK, and the REST login cookie is not treated as a substitute.

No live `welog_http2yy_ex` request or playable server MP4 URL has yet been obtained.
