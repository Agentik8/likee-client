# YYService config Binder implementation: registration path correction

Date: 2026-12-22  
Reference APK: Likee 5.52.1, SHA-256 verified  
Source extract: `analysis/original-likee-yyservice-core-source.md`

## Confirmed registration path

The full decompiled `video.like.cas` constructor creates the service-side configuration object:

```java
hbs hbsVar = new hbs(applicationContext);
this.z = hbsVar;
pl3 pl3Var = new pl3(applicationContext, hbsVar);
...
iy1Var.y(dhb.class, new fas(this));
```

This corrects the earlier search hypothesis. The concrete implementation is registered in the `iy1` service-object registry as `new fas(this)`; it is not shown as a `dhb.Stub` subclass. Therefore, a scan limited to classes extending `dhb.z` would miss it. The focused export now explicitly includes `fas.java`.

The config interface is obtained from the same registry through `vbs.G()`, which returns `(dhb) a.y(dhb.class)` after checking that the YYService Binder is connected.

## Exact client-side token read

The generated Binder proxy for `com.yy.sdk.config.IYYConfig` implements:

```java
public final byte[] Cf() throws RemoteException {
    Parcel data = Parcel.obtain();
    Parcel reply = Parcel.obtain();
    try {
        data.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
        this.z.transact(6, data, reply, 0);
        reply.readException();
        return reply.createByteArray();
    } finally {
        reply.recycle();
        data.recycle();
    }
}
```

Thus transaction 6 returns a byte array. The profile HTTP path converts that byte array to a UTF-8 Java String and uses it as the `token` field in the signed request envelope. This confirms the client-side contract, not the token's server-side derivation, lifetime, or contents.

## HTTP provider registration remains unresolved

The profile path calls `s7n.z(sp9.class)`; the service locator returns the provider previously registered for `sp9`. The current 900 KB source extract contains the interface and call sites, including the `cas` constructor, but does not show a concrete `sp9` registration. No `implements sp9` class is present in that extract.

This is not proof that the original APK lacks the provider: the broad extract is capped at 900 KB and can omit later matching classes. The dedicated workflow export is designed to search the full JADX tree and include candidate registration/provider sources.

## Consequences

- The next decisive token-source file is `video.like.fas`, whose constructor receives the enclosing `cas` instance.
- `hbs` is created and retained by `cas`, and is passed into other service managers; it is not itself established as the Binder implementation.
- The service-token is not the REST login cookie. No evidence currently maps the REST cookie to the byte array returned by Binder transaction 6.
- No live PCS response or server video URL has been confirmed.

## Evidence boundary

All findings here are static decompilation evidence. They do not establish that the current standalone client can bind to the private Likee service, obtain the same token, pass the server's authorization checks, or receive populated media URL fields.
