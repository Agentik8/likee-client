# PCS/LBS Binder bridge boundary audit — 2026-12-22

## Result

The exported Likee DEX sources contain call sites for the email PIN and login flows, but the concrete bridge/service implementation needed to execute those calls is not present in the exported source set. The evidence points to an SDK/service boundary rather than a missing REST endpoint.

## Confirmed call sites

### Email PIN login

The existing-account PIN login screen calls:

```java
s23.c(email, LoginLbsAuthType.PIN_CODE.intValue(), pinCode, linkedStep, callback)
```

This is the PCS/LBS email-login path. The request model is `PCS_64EmailLoginReq` (URI 1060884). The response model includes a distinct binary `serviceToken`, along with UID and cookie/session fields.

### Email registration / bind path

The exported `C12520v` implementation shows a Binder-mediated path:

- It obtains a service interface through `vbs.A()`.
- If the interface is absent, it reports service-unavailable status.
- Otherwise it invokes `mba.cd(email, pinCode, previousEmail, pinCodeCookie, businessType, callback)`.
- The callback is wrapped in `z8m`.

This is direct evidence that the email PIN/bind flow depends on a bound service interface, not just the request/response model classes.

### Password login PIN acquisition

The password-login screen invokes `ktd.x(email, businessType, callback)` to request an email PIN. The exported classes import `video.like.ktd`, `video.like.s23`, and `video.like.vbs`, but their concrete source definitions are not present in the checked-in extraction. The OTP trace also does not contain a concrete `s23.java`, `ktd.java`, `vbs.java`, or `mba.java` implementation.

## What this establishes

1. Request/response protobuf-like classes and their field layouts are present in the DEX.
2. UI call sites are present and show the expected high-level operation.
3. At least one operation explicitly obtains an interface from a service manager and calls it through Binder.
4. The bridge classes that would reveal service binding, transaction codes, service component/action, and dispatch implementation are absent from the exported source.
5. The extracted DEX therefore does not currently provide enough implementation detail to recreate the PCS/LBS transport independently.

The absence of a decompiled Java source file does not by itself prove the code is an external AAR: the class may be in an unexported DEX, a native-generated wrapper, or a separately packaged SDK. The evidence supports “bridge implementation unavailable in this source export,” not a stronger claim about its exact packaging origin.

## Implication for the standalone client

A direct implementation of `PCS_64EmailLoginReq` using the known URI and fields would still be incomplete. It would lack:

- the service connection/bootstrap;
- the actual RPC dispatch implementation;
- sequence/session state;
- required client and anti-abuse metadata construction;
- response transport and callback dispatch.

Do not fabricate Binder component names, transaction IDs, or a PCS wire envelope. Do not treat the REST `cookie` as the PCS `serviceToken`.

## Next static-analysis target

The next useful source target is the original APK's manifest and class inventory around the Likee/BIGO service package, plus any bundled SDK JAR/AAR or DEX containing the bridge definitions. If those are unavailable, the native/YY service stack must be treated as an external runtime dependency rather than reconstructed from the current exported classes.

## Status

- PCS request/response models: identified.
- UI call sites: identified.
- Binder use: directly confirmed for email bind path.
- Concrete login bridge implementation: unavailable in exported sources.
- Service component/action and Binder transaction details: unresolved.
- Standalone PCS login implementation: not feasible from current source export alone.
- No runtime validation performed.


## Recheck after complete DEX export

The `Export Likee auth sources` workflow completed successfully (run `50962278050`) and committed `analysis/auth-sources.md`, `analysis/otp-transport-trace.md`, and `analysis/otp-sdk-dependency-inventory.md`. The dependency inventory explicitly reports zero definition files for `video.like.ktd`, `video.like.s23`, `video.like.vbs`, and `video.like.mba` in the exported source tree. The transport trace finds many `YYServiceUnboundException` references and the concrete UI call sites, but no `sendRequest` or `sendPacket` implementation matching the PCS bridge. The repository root contains only `dex1.zip` and `dex2.zip` as DEX archives; no additional DEX archive or bundled JAR/AAR is checked in.

This strengthens the boundary conclusion: the bridge is not merely omitted from the earlier filtered report; its concrete class definitions are absent from the full decompilation of the two supplied DEX archives. It still does not establish whether the bridge lives in a dynamically delivered split, an external SDK/native component, or an omitted original APK asset. No Binder action, component name, transaction code, or PCS envelope can be responsibly inferred from the current files.
