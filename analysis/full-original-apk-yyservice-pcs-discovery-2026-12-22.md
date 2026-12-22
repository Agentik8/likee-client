# Full Likee 5.52.1 APK audit: YYService and PCS transport discovery

Date: 2026-12-22  
Reference APK: Likee 5.52.1, versionCode 7347  
Audit workflow: https://github.com/Agentik8/likee-client/actions/runs/50963431526

## Result

The full original APK decompilation completed successfully. The exported inventory contains 2,495 source files matching the broad YY/PCS/service patterns and includes concrete YY service implementation code. This corrects the earlier conclusion based only on the two checked-in DEX archives: the original APK is not devoid of the YY service implementation.

## Confirmed service implementation

The decompiled source inventory contains:

- `com.yy.sdk.service.YYService`, extending Android `Service`.
- Its `onBind(Intent)` obtains the service-side object through `vbs.E()`, casts it to `cas`, and returns that object's Binder.
- Its `onUnbind(Intent)` updates service lifecycle state and invokes background cleanup.
- The service-side object is also referenced by `com.yy.sdk.service.z`, a daemon client that binds to `YYService` and wraps the returned Binder through `chb.z.y(iBinder)`.
- `com.yy.iheima.CompatBaseActivity` implements `video.like.vbs.c`; its `onYYServiceBound` callback calls `vbs.e0(this)` and then accesses the service facade.
- Login code in `sg.bigo.live.login.m` invokes `ktd.v(...)` and `ktd.w(...)`; other extracted source call sites use `s23`, `mba`, and `vbs`.

These are concrete full-APK findings, not inferences from class-name strings alone.

## PCS/protobuf evidence

The decompiled full APK includes `sg.bigo.protox.api.PBRequestCallback`, `sg.bigo.kt.common.ProtocalBufferSeqIdDetectorKt`, and protocol models under `com.yy.sdk.protocol.videocommunity`. For example, `com.yy.sdk.protocol.videocommunity.snsmsg.KKMsgAttriMapInfo` extends `IProtocolCompat32.y` and unmarshals its payload using the protocol compatibility layer.

The previously identified profile request model `video.like.t9j` and response model `video.like.u9j` are part of the same original-app protocol path. This makes the internal YY service route a concrete candidate for retrieving profile posts with server media URLs.

## What remains unresolved

- The service class is confirmed, but the complete facade and request-dispatch implementation still need to be traced from `vbs.E()` through `cas`, `chb`, and the specific PCS request invocation.
- The precise manifest declaration and binding lifecycle for the YY service must be cross-checked before reproducing it in another application.
- The current client still has no integrated YY service bootstrap, no PCS authentication bootstrap, and no proven serviceToken acquisition.
- Finding protocol classes does not itself prove a request can be sent from the standalone client or that the response will include a playable `videoUrl`.
- No runtime RPC test has been performed.

## Revised conclusion

The previous checked-in-DEX-only boundary was too pessimistic. The full APK contains the YY service implementation and a real Binder-facing service object. Work should now focus on tracing the facade and dispatcher from the service Binder to `PCS_KKBatchGetVideoPost`, then establishing how the authenticated service context and serviceToken are initialized. Do not invent Binder transaction IDs or equate the REST cookie with the PCS serviceToken.

## Evidence source

The generated inventory is committed as `analysis/original-likee-service-sdk-inventory.md`. The original-APK audit workflow completed successfully and uploaded the native signature trace artifact.
