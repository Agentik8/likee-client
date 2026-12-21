# Likee email OTP protocol trace

Source: decompiled `dex1.zip` + `dex2.zip`, JADX 1.5.2. This is a reverse-engineering note, not an implementation.

## Confirmed PCS/LBS messages

| Operation | Request class | URI | Response |
|---|---|---:|---|
| Request email PIN | `video.like.khi` (`PCS_64GetEmailPinCodeReq`) | `1057044` | `video.like.lhi` (`PCS_64GetEmailPinCodeRes`, URI `1057300`) |
| Check email PIN | `video.like.chi` (`PCS_64CheckEmailPinCodeReq`) | `1058068` | `video.like.dhi` (`PCS_64CheckEmailPinCodeRes`) |
| Register email | `video.like.ihi` (`PCS_64EmailRegisterReq`) | `1059092` | `PCS_64EmailRegisterRes` |

### Request fields recovered

- Get PIN: `email`, `seqId`, `businessType`, `lang`, `clientInfo`, `clientVersionCode`.
- Check PIN: `email`, `seqId`, `pinCode`, `businessType`, `needSalt`, `linkedStep`, `clientInfo`, `clientVersionCode`, `antibanClient`.
- Check PIN response: `resCode`, `seqId`, `pincodeCookie`, `salt`, `antibanServer`.
- Email registration: `email`, `devName`, `pincodeCookie`, `userPasswd`, `salt`, `linkedStep`, `clientInfo`, `extraClientInfo`, `clientVersionCode`, `antibanClient`.
- Email registration response includes `uid`, `cookie`, `shortId`, `serviceToken` and additional session metadata.
- Email login request class `video.like.ghi` (`PCS_64EmailLoginReq`) includes `email`, `authType`, `salt`, `encryptedPasswd`, `pinCode`, device/client fields and linked-step metadata.

## App call flow recovered

- Email PIN send: `ktd.x(email, businessType, callback)`.
- Email PIN check: `ktd.z(email, pinCode, businessType, callback)`.
- Successful registration path obtains temporary cookie/salt, then calls `s23.d(...)`; login path uses `s23.c(...)` with `LoginLbsAuthType.PIN_CODE`.
- These are LBS/PCS RPC calls through Likee's SDK/service binding, not ordinary REST calls to `api.like-video.com`.
- The local action names `/mailBind/getMailPinCode` and `/mailBind/bind` are app action names, not confirmed public HTTP endpoints.

## Call-site confirmation from the decompiled application

- PIN sending is invoked by `ktd.x(...)` from `MailPinCodeVerifyActivity`, `C12520v` (mail binding), `C12551u` (password/login flow), and `C12556z` (forgot-password flow). The business type varies by entrance (register, login, verify mail, update password, etc.).
- PIN verification for registration is invoked as `ktd.z(email, pinCode, TYPE_REGISTER, callback)` from `video.like.nxl`; other mail verification entrances use the same bridge with a different business type.
- PIN login calls `s23.c(email, LoginLbsAuthType.PIN_CODE.intValue(), pinCode, linkedStep, callback)` from `MailLoginHelper`.
- Registration calls `s23.d(email, password-related value, empty auxiliary string, temporary cookie bytes, callback)` from `video.like.nxl`. The flow then opens `SignupPwActivity` with email, PIN, `pincodeCookie`, `tempCookie`, optional `salt`, and `regMode=1`.
- `PCS_64EmailRegisterRes` is `video.like.jhi`; its decoded fields include `resCode`, `seqId`, `uid`, `cookie`, `shortId`, `serviceToken`, timestamp, client IP, app ID, link/UDP metadata, anti-ban server data, and ext info.
- The bridge calls catch `com.yy.iheima.outlets.YYServiceUnboundException`. The request objects depend on `sg.bigo.live.protocol.IProtocolCompat32` and `sg.bigo.svcapi.proto.InvalidProtocolData`.

## Birthday/year field

The DEX contains `interestBirthYear` in user-profile data and age/interest preference flows. The current trace does **not** establish it as a required email-signup request field or a mandatory post-OTP step. Do not send an invented birthday field.

## Remaining blocker before implementation

The standalone Android client is built directly with `javac` against the Android platform jar and currently has only the REST transport in `Api.java`; it does not have the Likee LBS/PCS SDK wired in. The decompiled source contains call sites for `ktd`/`s23`, but their concrete implementations have not appeared in the source extraction. The protocol request classes are visible, but their transport bootstrap, client-info/anti-ban object construction, and service binding are not yet reconstructed. Message IDs and field layouts alone are insufficient to safely implement compatible RPC requests. Do not substitute guessed REST routes or fabricate request values. Next trace must establish whether the SDK bridge classes are packaged in the supplied DEX or are external SDK dependencies, then recover the transport/bootstrap before wiring native OTP screens.


## Existing-account PIN login (separate from registration)

The uploaded diagnostic session is described by the user as an existing-account login. The relevant DEX call site is therefore `sg.bigo.maillogin.verifycode.MailLoginHelper`, not the registration flow in `video.like.nxl`.

Confirmed existing-account call:
`s23.c(email, LoginLbsAuthType.PIN_CODE.intValue(), pinCode, linkedStep, callback)`.

The request message class is `video.like.ghi` (`PCS_64EmailLoginReq`), URI `1060884`. Its decoded field order is:
1. `seqId` (int)
2. `email` (string)
3. `authType` (int)
4. `salt` (byte array)
5. `encryptedPasswd` (string)
6. `pinCode` (string)
7. `devName` (string)
8. `clientVersionCode` (int)
9. `sdkVersion` (int)
10. `userFlag` (int)
11. `auxFlag` (short)
12. `auxData` (string)
13. `linkedStep` (byte)
14. `clientInfo` (`t13`)
15. `antibanClient` (`bd0`)
16. `extraClientInfo` (`oe7`)

The corresponding response class is present as `PCS_64EmailLoginRes`. Its decoded data includes `resCode`, `seqId`, `uid`, binary `cookie`, `shortId`, `extInfo`, binary `serviceToken`, timestamp, client IP, app ID, auxiliary fields, status/threshold, user ID, link metadata and anti-ban server data. This supports that successful PIN login returns session material, but does not tell us the transport bootstrap or how to construct the required client/anti-ban fields.

## New evidence from the uploaded diagnostic capture

The capture confirms process/package `video.like` (UID 10291) and records `MailPinCodeVerifyActivity` rendering. It also shows loaded native libraries including `libgonet.so`, `libopenssl.so`, `libanti.so`, `libImSdk.so` and `libyycommonlib.so`.

The capture contains no PCS/LBS method names, RPC request/response data, or TLS plaintext. Its TCP table is system-wide and cannot associate an established socket with the PIN-login request. Therefore it does not supply enough information to implement the RPC in the standalone client.

## Remaining implementation blocker

The exact existing-account operation is now identified as PIN-code login (`s23.c` / `PCS_64EmailLoginReq`, URI 1060884), distinct from registration. However:
- concrete `s23` and `ktd` bridge definitions remain absent from the exported source;
- the RPC service/bootstrap and request dispatch implementation remain unavailable;
- `t13`, `bd0`, and `oe7` must be populated from actual SDK/runtime state, not guessed;
- the diagnostic capture does not expose the server's PIN-check/login result or returned session bytes.

Do not replace this with an invented REST URL or send a partial/guessed PCS frame. A working implementation requires the matching Likee/BIGO LBS/PCS SDK/service dependency (including its binder/service setup and protocol runtime), or a complete legitimate SDK interface package that can be integrated into this project.
