# YYService to PCS request: next static trace

The full APK audit confirms the in-manifest service `com.yy.sdk.service.YYService` runs in process `:service`, is enabled, and is not declared exported. `YYService.onBind()` returns `(cas) vbs.E()` directly as the Binder. The service-side keepalive client `com.yy.sdk.service.z` binds explicitly to `YYService` and wraps the returned Binder with `chb.z.y(iBinder)`. `CompatBaseActivity` and `CompatBaseFragment` register through `vbs.q(...)`, call `vbs.C()` to initiate service binding, and receive `onYYServiceBound(...)` before using `vbs.G()` / other service APIs.

The manifest declaration is:

```xml
<service android:enabled="true" android:label="BigoLiveService" android:name="com.yy.sdk.service.YYService" android:process=":service" android:stopWithTask="true"/>
```

This confirms the process boundary and the Binder object, but does not yet expose the full `vbs` service lifecycle implementation or the request-dispatch methods on `cas`/`chb`.

Next export must include the complete original decompiled definitions for `video.like.vbs`, `video.like.chb`, `video.like.cas`, `video.like.dhb`, profile request/response models `video.like.t9j` and `video.like.u9j`, `sg.bigo.live.community.mediashare.puller.i0`, and `sg.bigo.live.manager.video.x`. Then trace `i0` -> `x.W(...)` -> service facade method -> PCS protocol dispatcher and determine how `serviceToken` is populated. The REST login cookie remains a separate credential until source dataflow proves otherwise.

No Binder transaction ID, external standalone binding recipe, or playable URL is inferred from the current excerpts. Runtime RPC remains untested.

Source: `analysis/original-likee-service-sdk-inventory.md` and `analysis/original-likee-AndroidManifest.xml`, generated from the SHA-256-verified Likee 5.52.1 APK.
