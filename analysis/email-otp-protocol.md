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

## Birthday/year field

The DEX contains `interestBirthYear` in user-profile data and age/interest preference flows. The current trace does **not** establish it as a required email-signup request field or a mandatory post-OTP step. Do not send an invented birthday field.

## Remaining blocker before implementation

The standalone Android client currently has the REST transport in `Api.java`, but does not include Likee's LBS/PCS SDK transport, client-info/anti-ban serializers, or service-binding setup. The message IDs and field layouts alone are insufficient to safely implement compatible RPC requests. Do not substitute guessed REST routes or fabricate request values. Next trace must recover the transport/bootstrap and the concrete `ktd`/`s23` call implementations, then implement the RPC layer and wire the native screens.
