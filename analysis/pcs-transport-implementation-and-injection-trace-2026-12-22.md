# PCS transport implementation and injection trace

Reference APK: Likee 5.52.1. SHA-256 verified.

Static DEX/Smali analysis; no runtime values inferred.

## Interface hierarchy and concrete implementors

### smali_classes6/video/like/asa.smali

- .class public interface abstract Lvideo/like/asa;
- .super Ljava/lang/Object;
- .implements Lvideo/like/e5b;

### smali_classes6/video/like/cud.smali

- .class public final Lvideo/like/cud;
- .super Ljava/lang/Object;
- .implements Lvideo/like/ira;

### smali_classes6/video/like/ira.smali

- .class public interface abstract Lvideo/like/ira;
- .super Ljava/lang/Object;
- .implements Lvideo/like/e5b;

### smali_classes6/video/like/mh1.smali

- .class public abstract Lvideo/like/mh1;
- .super Ljava/lang/Object;
- .implements Lvideo/like/asa;
- .implements Lvideo/like/uga;
- .implements Lvideo/like/gcq;
- .implements Lvideo/like/doh;
- .implements Lvideo/like/a4q$x;
- .implements Lvideo/like/cha;

### smali_classes6/video/like/gh1.smali

- .class public Lvideo/like/gh1;
- .super Ljava/lang/Object;
- .implements Lvideo/like/ira;
- .implements Lvideo/like/jra;
- .implements Lvideo/like/doh;

### smali_classes6/video/like/jtd.smali

- .class public final Lvideo/like/jtd;
- .super Ljava/lang/Object;
- .implements Lvideo/like/ira;

### smali_classes6/video/like/ntd.smali

- .class public final Lvideo/like/ntd;
- .super Ljava/lang/Object;
- .implements Lvideo/like/uga;
- .implements Lvideo/like/e5b;
- .implements Lvideo/like/gcq;

### smali_classes6/video/like/lh1.smali

- .class public abstract Lvideo/like/lh1;
- .super Ljava/lang/Object;
- .implements Lvideo/like/asa;

### smali_classes6/sg/bigo/titan/lbslinkd/protox/protoxwrapper/lbs/z.smali

- .class public final Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/lbs/z;
- .super Ljava/lang/Object;
- .implements Lvideo/like/ira;

### smali_classes6/sg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y.smali

- .class public final Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;
- .super Ljava/lang/Object;
- .implements Lvideo/like/asa;

## e5b, ira and asa interface definitions

### smali_classes6/video/like/asa.smali
~~~smali
.class public interface abstract Lvideo/like/asa;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/e5b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvideo/like/asa$z;
    }
.end annotation


# virtual methods
.method public abstract D0(Z)V
.end method

.method public abstract E(Z)V
.end method

.method public abstract F()I
.end method

.method public abstract I1(Z)V
.end method

.method public abstract J1(Ljava/lang/String;)V
.end method

.method public abstract K1()I
.end method

.method public abstract L1(Lvideo/like/a43;)V
.end method

.method public abstract M1()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract N1([I)V
.end method

.method public abstract O1([I[I)V
.end method

.method public abstract P1()Z
.end method

.method public abstract Q1(Lvideo/like/y4o;)V
.end method

.method public abstract R1(Lvideo/like/qmm;)Z
.end method

.method public abstract S1(I)V
.end method

.method public abstract T1(Lvideo/like/fda;)V
.end method

.method public abstract U1(Lvideo/like/cas;)V
.end method

.method public abstract V1(Lvideo/like/k5e;)V
.end method

.method public abstract W0()J
.end method

.method public abstract W1(Z)V
.end method

.method public abstract X1(Lvideo/like/dsa;)V
.end method

.method public abstract Y1([I)V
.end method

.method public abstract Z1(Ljava/lang/String;Lvideo/like/fda;)V
.end method

.method public abstract a2(I)V
.end method

.method public abstract b2(Lvideo/like/dsa;)V
.end method

.method public abstract c2(Lvideo/like/t2i;)V
.end method

.method public abstract d2()Ljava/net/InetSocketAddress;
.end method

.method public abstract disconnect()V
.end method

.method public abstract f1()I
.end method

.method public abstract r1([I)V
.end method

.method public abstract u()I
.end method

.method public abstract w1()J
.end method

.method public abstract x0()J
.end method

~~~

### smali_classes6/video/like/ira.smali
~~~smali
.class public interface abstract Lvideo/like/ira;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/e5b;


# virtual methods
.method public abstract B()Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end method

.method public abstract C()S
.end method

.method public abstract D(Ljava/lang/String;Ljava/lang/String;Lvideo/like/fda;)Z
.end method

.method public abstract G(SLjava/util/ArrayList;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S",
            "Ljava/util/ArrayList<",
            "Ljava/net/InetSocketAddress;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract I(Ljava/lang/String;Ljava/lang/String;JLvideo/like/fda;)Z
.end method

.method public abstract K(Ljava/lang/String;Ljava/lang/String;J[B[B[BBIBILjava/util/HashMap;Lvideo/like/fda;)V
.end method

.method public abstract L(Ljava/lang/String;JLvideo/like/fda;)Z
.end method

.method public abstract M(Ljava/lang/String;JBZZIZILjava/util/HashMap;Lvideo/like/fda;)Z
.end method

.method public abstract O()I
.end method

.method public abstract Q(Ljava/lang/String;I[BBLvideo/like/fda;)Z
.end method

.method public abstract R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z
.end method

.method public abstract S(Ljava/lang/String;Lvideo/like/fda;)Z
.end method

.method public abstract T(Ljava/lang/String;JLvideo/like/fda;)Z
.end method

.method public abstract U()V
.end method

.method public abstract V(Ljava/lang/String;JIZBILjava/lang/String;BILvideo/like/fda;)Z
.end method

.method public abstract W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SIILjava/util/HashMap;Lvideo/like/fda;)Z
.end method

.method public abstract X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BSLvideo/like/fda;)Z
.end method

.method public abstract Y(Ljava/lang/String;Lvideo/like/fda;Ljava/lang/String;I)Z
.end method

.method public abstract Z(Ljava/lang/String;J[BLjava/lang/String;ILvideo/like/fda;)Z
.end method

.method public abstract a(Ljava/lang/String;ILjava/lang/String;BLvideo/like/fda;)Z
.end method

.method public abstract a0()Z
.end method

.method public abstract b(SLjava/util/ArrayList;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S",
            "Ljava/util/ArrayList<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract c0(Ljava/lang/String;IILjava/lang/String;Lvideo/like/fda;)Z
.end method

.method public abstract d(Z)V
.end method

.method public abstract disconnect()V
.end method

.method public abstract getHardCodeProxyConfig(Ljava/lang/String;)[I
.end method

.method public abstract h(Ljava/lang/String;I[BBILvideo/like/q9s;)Z
.end method

.method public abstract i(Ljava/lang/String;Ljava/lang/String;Lvideo/like/o9s;)Z
.end method

.method public abstract j()S
.end method

.method public abstract k(Lvideo/like/kh1;)Z
.end method

.method public abstract n()V
.end method

.method public abstract o(Ljava/lang/String;JLvideo/like/fda;)Z
.end method

.method public abstract p(Ljava/lang/String;Ljava/lang/String;J[BLvideo/like/fda;)Z
.end method

.method public abstract q(Ljava/lang/String;Lvideo/like/fda;)Z
.end method

.method public abstract r(Ljava/lang/String;JZLjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;IBILvideo/like/fda;)Z
.end method

.method public abstract s(Ljava/lang/String;J[BZBSIBILvideo/like/p9s;)Z
.end method

.method public abstract saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S",
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Short;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(S",
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Short;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "S",
            "Ljava/util/LinkedHashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Short;",
            ">;SII)V"
        }
    .end annotation
.end method

.method public abstract t()B
.end method

.method public abstract v(Ljava/util/ArrayList;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/net/InetSocketAddress;",
            ">;)V"
        }
    .end annotation
.end method

.method public abstract y(Ljava/lang/String;Ljava/lang/String;Lvideo/like/fda;)Z
.end method

~~~

### smali_classes6/video/like/e5b.smali
~~~smali
.class public interface abstract Lvideo/like/e5b;
.super Ljava/lang/Object;


# virtual methods
.method public abstract A(Lvideo/like/k5b;Lvideo/like/t4m;)V
.end method

.method public abstract H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;Z)V"
        }
    .end annotation
.end method

.method public abstract J(Lvideo/like/l8l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)V"
        }
    .end annotation
.end method

.method public abstract N(Ljava/nio/ByteBuffer;ILvideo/like/t4m;Lvideo/like/n1l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Ljava/nio/ByteBuffer;",
            "I",
            "Lvideo/like/t4m<",
            "TE;>;",
            "Lvideo/like/n1l;",
            ")V"
        }
    .end annotation
.end method

.method public abstract P(Lvideo/like/k5b;)Z
.end method

.method public abstract e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;",
            "Lvideo/like/n1l;",
            ")V"
        }
    .end annotation
.end method

.method public abstract g()I
.end method

.method public abstract isConnected()Z
.end method

.method public abstract isConnecting()Z
.end method

.method public abstract l(II)V
.end method

.method public abstract m(I)V
.end method

.method public abstract w(Lvideo/like/l8l;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)V"
        }
    .end annotation
.end method

.method public abstract x(Lvideo/like/k5b;Lvideo/like/t4m;)V
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;)V"
        }
    .end annotation
.end method

.method public abstract z(Lvideo/like/hcj;I)Z
.end method

~~~

## jm0 construction sites and dependency injection

### smali_classes3/video/like/cas.smali
~~~smali

    new-instance v0, Lvideo/like/k5e;

    invoke-direct {v0, v15, v3, v4, v2}, Lvideo/like/k5e;-><init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lvideo/like/fbb;)V

    iput-object v0, v6, Lvideo/like/cas;->f:Lvideo/like/k5e;

    invoke-interface {v3, v0}, Lvideo/like/asa;->V1(Lvideo/like/k5e;)V

    new-instance v0, Lvideo/like/cas$z;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lvideo/like/cas$y;

    invoke-direct {v1, v6}, Lvideo/like/cas$y;-><init>(Lvideo/like/cas;)V

    invoke-static {v15, v2, v0, v1}, Lvideo/like/q8n;->o(Landroid/content/Context;Lvideo/like/y4o;Lvideo/like/q8n$x;Lvideo/like/q8n$y;)V

    new-instance v0, Lvideo/like/fbs;

    invoke-direct {v0, v6}, Lvideo/like/fbs;-><init>(Lvideo/like/cas;)V

    const-class v1, Lvideo/like/hra;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V

    new-instance v0, Lvideo/like/gbs;

    invoke-direct {v0, v6}, Lvideo/like/gbs;-><init>(Lvideo/like/cas;)V

    const-class v1, Lvideo/like/zra;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V

    new-instance v0, Lvideo/like/s9s;

    invoke-direct {v0, v6}, Lvideo/like/s9s;-><init>(Lvideo/like/cas;)V

    const-class v1, Lvideo/like/ebb;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V

    new-instance v0, Lvideo/like/jm0;

    move-object v9, v0

    move-object v10, v15

    move-object v11, v5

    move-object v12, v4

    move-object v13, v3

    invoke-direct/range {v9 .. v14}, Lvideo/like/jm0;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/ira;)V

    const-class v1, Lvideo/like/mba;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V

    new-instance v0, Lvideo/like/t9s;

    invoke-direct {v0, v6}, Lvideo/like/t9s;-><init>(Lvideo/like/cas;)V

    const-class v1, Lvideo/like/rja;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V

    new-instance v0, Lvideo/like/u9s;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    const-class v1, Lsg/bigo/live/manager/statistic/IStatisticManager;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V

    new-instance v9, Lsg/bigo/sdk/message/service/i;

    const/4 v10, 0x1

    move-object v0, v9

    move-object v1, v15

    move-object v13, v2

    move-object v2, v4

    move-object v14, v3

    move-object v12, v4

    move-object/from16 v4, p0

    move-object v11, v5

    move v5, v10

    invoke-direct/range {v0 .. v5}, Lsg/bigo/sdk/message/service/i;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;B)V

    new-instance v0, Lvideo/like/u1i;

    invoke-direct {v0, v15, v14, v12, v9}, Lvideo/like/u1i;-><init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lsg/bigo/sdk/message/service/i;)V

    iput-object v0, v6, Lvideo/like/cas;->w:Lvideo/like/u1i;

    const-class v0, Lsg/bigo/sdk/message/service/z;

    invoke-virtual {v7, v0, v9}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V

    new-instance v0, Lvideo/like/v9s;

    invoke-direct {v0, v6}, Lvideo/like/v9s;-><init>(Lvideo/like/cas;)V

    const-class v1, Lvideo/like/a6b;

    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V

    new-instance v0, Lvideo/like/g3k;
...
~~~

## Additional references to transport interfaces

### smali_classes13/video/like/usd.smali
~~~smali
.end field

.field private final h:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final i:B

.field private final j:B

.field private k:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvideo/like/usd$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/usd$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;BB)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/usd;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/usd;->g:Ljava/lang/String;

...
    iput-object p6, p0, Lvideo/like/usd;->h:Ljava/lang/String;

    iput-byte p7, p0, Lvideo/like/usd;->i:B

    iput-byte p8, p0, Lvideo/like/usd;->j:B

    return-void
.end method

.method public static final synthetic f(Lvideo/like/usd;Lvideo/like/dhi;)V
...
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/usd;->g(Lvideo/like/dhi;)V

    return-void
.end method

.method private final g(Lvideo/like/dhi;)V
    .locals 16

    move-object/from16 v0, p0

    if-eqz p1, :cond_4

    invoke-virtual/range {p1 .. p1}, Lvideo/like/dhi;->a()I

    move-result v1

    const/16 v2, 0xc8

    const-string v3, "salt"

    const-string v4, "pincode_cookie"

    const-string v5, "result_code"

    iget-object v6, v0, Lvideo/like/usd;->f:Lvideo/like/fda;

    if-ne v1, v2, :cond_3
...

    invoke-virtual/range {p1 .. p1}, Lvideo/like/dhi;->x()Lvideo/like/id0;

    move-result-object v1

    iget-object v2, v0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Lvideo/like/id0;->b()S

    move-result v7

    invoke-virtual {v1}, Lvideo/like/id0;->a()Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-interface {v2, v7, v8}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-virtual {v1}, Lvideo/like/id0;->u()S

    move-result v7

    invoke-virtual {v1}, Lvideo/like/id0;->x()Ljava/util/LinkedHashMap;

    move-result-object v8

    invoke-interface {v2, v7, v8}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    :cond_0
    invoke-interface {v2}, Lvideo/like/ira;->O()I

    move-result v7

    invoke-interface {v2}, Lvideo/like/ira;->a0()Z

    move-result v2

    const/4 v8, 0x0

    if-eqz v2, :cond_1

    move v15, v7

    goto :goto_0

    :cond_1
    const/4 v15, 0x0

    :goto_0
...
    if-eqz v1, :cond_2

    iget-object v10, v0, Lvideo/like/usd;->k:Ljava/lang/String;

    invoke-virtual {v1}, Lvideo/like/id0;->d()S

    move-result v11

    invoke-virtual {v1}, Lvideo/like/id0;->c()Ljava/util/LinkedHashMap;

    move-result-object v12

...
    invoke-virtual {v1}, Lvideo/like/id0;->e()S

    move-result v13

    invoke-virtual {v1}, Lvideo/like/id0;->f()I

    move-result v14

    iget-object v9, v0, Lvideo/like/kh1;->y:Lvideo/like/ira;

...
    invoke-interface/range {v9 .. v15}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    :cond_2
...
    invoke-virtual/range {p1 .. p1}, Lvideo/like/dhi;->u()Ljava/lang/String;

    move-result-object v1

...
    invoke-virtual/range {p1 .. p1}, Lvideo/like/dhi;->b()[B

    move-result-object v2

    if-eqz v6, :cond_4

    new-instance v7, Landroid/os/Bundle;

    invoke-direct {v7}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v7, v5, v8}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    invoke-virtual {v7, v4, v1}, Landroid/os/BaseBundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v7, v3, v2}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    invoke-interface {v6, v7}, Lvideo/like/fda;->onResult(Landroid/os/Bundle;)V

    goto :goto_1

    :cond_3
    invoke-virtual/range {p1 .. p1}, Lvideo/like/dhi;->a()I

    move-result v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v7, "LbsCheckPinCode failed, resCode:"

    invoke-direct {v2, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1
...

    const-string v2, "LbsCheckMailPinCode"
...
    invoke-static {v0}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, v0}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Lvideo/like/usd;->k:Ljava/lang/String;

    new-instance v0, Lvideo/like/chi;

    invoke-direct {v0}, Lvideo/like/chi;-><init>()V

    iget-object v1, p0, Lvideo/like/usd;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lvideo/like/chi;->d(Ljava/lang/String;)V

    iget-object v1, p0, Lvideo/like/usd;->h:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lvideo/like/chi;->g(Ljava/lang/String;)V

    iget-byte v1, p0, Lvideo/like/usd;->i:B

    invoke-virtual {v0, v1}, Lvideo/like/chi;->a(B)V

    iget-byte v1, p0, Lvideo/like/usd;->j:B

    invoke-virtual {v0, v1}, Lvideo/like/chi;->f(B)V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/ira;->t()B

    move-result v2

    invoke-virtual {v0, v2}, Lvideo/like/chi;->e(B)V

    const/4 v2, 0x0

    invoke-static {v2}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v2

    invoke-virtual {v0, v2}, Lvideo/like/chi;->b(Lvideo/like/t13;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v2

    invoke-virtual {v0, v2}, Lvideo/like/chi;->c(I)V

    const-string v2, "mLbsManager"

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-static {v1}, Lvideo/like/ysd;->z(Lvideo/like/ira;)Lvideo/like/bd0;

    move-result-object v2

    invoke-virtual {v0, v2}, Lvideo/like/chi;->u(Lvideo/like/bd0;)V

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/chi;->h(I)V

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
...
        .end annotation
    .end param
...

    instance-of p1, p1, Lvideo/like/usd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1
    .param p1    # Lvideo/like/k5b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of v0, p1, Lvideo/like/dhi;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/dhi;

    invoke-direct {p0, p1}, Lvideo/like/usd;->g(Lvideo/like/dhi;)V

    const/4 p1, 0x1

    goto :goto_0
...

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    sget-object v2, Lvideo/like/chi;->f:Lvideo/like/chi$z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/chi;->x()I

    move-result v2

    move-object v3, v0

    check-cast v3, Lvideo/like/chi;

    invoke-virtual {v3}, Lvideo/like/chi;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/usd$y;

    invoke-direct {v1, p0}, Lvideo/like/usd$y;-><init>(Lvideo/like/usd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/chi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes13/video/like/dtd.smali
~~~smali
.end annotation


# instance fields
.field private final f:Lvideo/like/fda;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final h:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvideo/like/dtd$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/dtd$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;B)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/dtd;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/dtd;->g:Ljava/lang/String;

    iput-byte p6, p0, Lvideo/like/dtd;->h:B

    return-void
.end method
...

.method public static final synthetic f(Lvideo/like/dtd;Lvideo/like/lhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/dtd;->g(Lvideo/like/lhi;)V

    return-void
.end method

.method private final g(Lvideo/like/lhi;)V
...
    .locals 3

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lvideo/like/lhi;->x()I

    move-result v0

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lvideo/like/dtd;->h(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lvideo/like/lhi;->x()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

...
    move-result-object v1

    invoke-static {v1}, Lm/x/common/utils/Utils;->k(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/khi;->d(Ljava/lang/String;)V

    iget-object v1, p0, Lvideo/like/dtd;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lvideo/like/khi;->c(Ljava/lang/String;)V

    iget-byte v1, p0, Lvideo/like/dtd;->h:B

    invoke-virtual {v0, v1}, Lvideo/like/khi;->u(B)V

    const/4 v1, 0x0

    invoke-static {v1}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/khi;->a(Lvideo/like/t13;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/khi;->b(I)V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/khi;->e(I)V

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of p1, p1, Lvideo/like/dtd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1
    .param p1    # Lvideo/like/k5b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of v0, p1, Lvideo/like/lhi;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/lhi;

    invoke-direct {p0, p1}, Lvideo/like/dtd;->g(Lvideo/like/lhi;)V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

...
    :goto_0
    return p1
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    sget-object v2, Lvideo/like/khi;->b:Lvideo/like/khi$z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/khi;->x()I

    move-result v2

    move-object v3, v0

    check-cast v3, Lvideo/like/khi;

    invoke-virtual {v3}, Lvideo/like/khi;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/dtd$y;

    invoke-direct {v1, p0}, Lvideo/like/dtd$y;-><init>(Lvideo/like/dtd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/khi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes13/video/like/tsd.smali
~~~smali
.end annotation


# instance fields
.field private final f:Lvideo/like/fda;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final h:I


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvideo/like/tsd$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/tsd$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;I)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/tsd;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/tsd;->g:Ljava/lang/String;

    iput p6, p0, Lvideo/like/tsd;->h:I

    return-void
.end method
...

.method public static final synthetic f(Lvideo/like/tsd;Lvideo/like/fhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/tsd;->g(Lvideo/like/fhi;)V

    return-void
.end method

.method private final g(Lvideo/like/fhi;)V
...
    .locals 8

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lvideo/like/fhi;->b()I

    move-result v0

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    invoke-virtual {p1}, Lvideo/like/fhi;->x()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, Lvideo/like/fhi;->u()I

    move-result v5

    invoke-virtual {p1}, Lvideo/like/fhi;->a()B

    move-result v6

    invoke-virtual {p1}, Lvideo/like/fhi;->c()B
...
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    new-instance v0, Lvideo/like/ehi;

    invoke-direct {v0}, Lvideo/like/ehi;-><init>()V

    iget-object v1, p0, Lvideo/like/tsd;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lvideo/like/ehi;->u(Ljava/lang/String;)V

    iget v1, p0, Lvideo/like/tsd;->h:I

    invoke-virtual {v0, v1}, Lvideo/like/ehi;->a(I)V

    const/4 v1, 0x0

    invoke-static {v1}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ehi;->b(Lvideo/like/t13;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/ehi;->c(I)V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/ehi;->d(I)V

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of p1, p1, Lvideo/like/tsd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1
    .param p1    # Lvideo/like/k5b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of v0, p1, Lvideo/like/fhi;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/fhi;

    invoke-direct {p0, p1}, Lvideo/like/tsd;->g(Lvideo/like/fhi;)V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

...
    :goto_0
    return p1
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    sget-object v2, Lvideo/like/ehi;->u:Lvideo/like/ehi$z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/ehi;->x()I

    move-result v2

    move-object v3, v0

    check-cast v3, Lvideo/like/ehi;

    invoke-virtual {v3}, Lvideo/like/ehi;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/tsd$y;

    invoke-direct {v1, p0}, Lvideo/like/tsd$y;-><init>(Lvideo/like/tsd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/ehi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes13/video/like/zsd.smali
~~~smali
.class public final Lvideo/like/zsd;
.super Lvideo/like/xtd;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvideo/like/zsd$z;
    }
.end annotation


# instance fields
.field private final f:Lvideo/like/ira;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final g:Lvideo/like/fda;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final h:Lvideo/like/vfa;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final i:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final j:I

.field private final k:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final l:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final m:[B
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final n:S

.field private final o:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final p:Ljava/util/Map;
...
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private q:I

.field private r:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvideo/like/zsd$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/zsd$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;Ljava/util/Map;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/vfa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p13    # Ljava/util/Map;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
...
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lvideo/like/ira;",
            "Lvideo/like/fda;",
            "Lvideo/like/vfa;",
            "Ljava/lang/String;",
...
            "I",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "[BS",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mConfig"

    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "salt"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p3, p0, Lvideo/like/zsd;->f:Lvideo/like/ira;

    iput-object p4, p0, Lvideo/like/zsd;->g:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/zsd;->h:Lvideo/like/vfa;

    iput-object p6, p0, Lvideo/like/zsd;->i:Ljava/lang/String;

    iput p7, p0, Lvideo/like/zsd;->j:I

    iput-object p8, p0, Lvideo/like/zsd;->k:Ljava/lang/String;

    iput-object p9, p0, Lvideo/like/zsd;->l:Ljava/lang/String;

    iput-object p10, p0, Lvideo/like/zsd;->m:[B
...

    iput-short p11, p0, Lvideo/like/zsd;->n:S

    iput-object p12, p0, Lvideo/like/zsd;->o:Ljava/lang/String;

    iput-object p13, p0, Lvideo/like/zsd;->p:Ljava/util/Map;

    const/4 p1, -0x1

    iput p1, p0, Lvideo/like/zsd;->q:I

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    move/from16 v0, p14

    and-int/lit16 v1, v0, 0x400

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    const/4 v13, 0x0

    goto :goto_0
...

    :cond_0
...
    move/from16 v13, p11

    :goto_0
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_1

    const-string v1, ""

    move-object v14, v1

    goto :goto_1

    :cond_1
    move-object/from16 v14, p12

    :goto_1
    and-int/lit16 v0, v0, 0x1000

    if-eqz v0, :cond_2

    new-instance v0, Ljava/util/LinkedHashMap;

    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    move-object v15, v0

    goto :goto_2

...
    :cond_2
    move-object/from16 v15, p13

    :goto_2
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move/from16 v9, p7

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    invoke-direct/range {v2 .. v15}, Lvideo/like/zsd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public static final synthetic f(Lvideo/like/zsd;Lvideo/like/hhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/zsd;->g(Lvideo/like/hhi;)V

    return-void
.end method

.method private final g(Lvideo/like/hhi;)V
    .locals 19

    move-object/from16 v11, p0

    move-object/from16 v0, p1

    if-nez v0, :cond_0

    invoke-virtual/range {p0 .. p0}, Lvideo/like/zsd;->d()V

    return-void

    :cond_0
    sget-object v1, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->n()J

    move-result-wide v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v2, v3}, Lsg/bigo/live/uid/Uid$y;->y(J)Lsg/bigo/live/uid/Uid;

    move-result-object v1

    invoke-virtual {v1}, Lsg/bigo/live/uid/Uid;->uintValue()I

    move-result v7

    new-instance v1, Ljava/lang/StringBuilder;

...

    move-result v3

    invoke-virtual {v1, v3}, Lvideo/like/pl3;->j(I)V

    :goto_4
    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->c()I

    move-result v3

    invoke-virtual {v1, v3}, Lvideo/like/pl3;->k(I)V

    invoke-virtual {v1}, Lvideo/like/pl3;->h()V

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->b()S

    move-result v1

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v3

    invoke-virtual {v3}, Lvideo/like/id0;->a()Ljava/util/LinkedHashMap;

    move-result-object v3

    iget-object v4, v11, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v4, v1, v3}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->u()S

    move-result v1

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v3

    invoke-virtual {v3}, Lvideo/like/id0;->x()Ljava/util/LinkedHashMap;

    move-result-object v3

    invoke-interface {v4, v1, v3}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v4}, Lvideo/like/ira;->O()I

    move-result v1

    invoke-interface {v4}, Lvideo/like/ira;->a0()Z

    move-result v3

    if-eqz v3, :cond_7

    :goto_5
    move/from16 v18, v1

    goto :goto_6

    :cond_7
    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->c()I

    move-result v1

    goto :goto_5

    :goto_6
...
    iget-object v13, v11, Lvideo/like/zsd;->r:Ljava/lang/String;

...
    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->d()S

    move-result v14

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->c()Ljava/util/LinkedHashMap;

    move-result-object v15

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

...
    move-result-object v1

...
    invoke-virtual {v1}, Lvideo/like/id0;->e()S

    move-result v16

...
    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->f()I

    move-result v17

    iget-object v12, v11, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface/range {v12 .. v18}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    iget-object v1, v11, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v1}, Lsg/bigo/sdk/network/util/y;->c(Landroid/content/Context;)V

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->e()Ljava/lang/String;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->j()I

    move-result v8

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->k()B

    move-result v9

    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->f()Ljava/util/LinkedHashMap;

    move-result-object v10

    const-string v5, ""

    iget v6, v11, Lvideo/like/zsd;->j:I

    const/4 v1, 0x0

    const/4 v3, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v10}, Lvideo/like/zsd;->h(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/util/Map;)V

    goto/16 :goto_7

    :cond_8
    invoke-virtual/range {p1 .. p1}, Lvideo/like/hhi;->h()I

    move-result v1

    const/16 v2, 0x20e

...
    if-ne v1, v2, :cond_9

...
    const-string v0, "LbsEmailLogin"

    const-string v1, "LbsGetLinkd.onTimeout"

    invoke-static {v0, v1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    new-instance v0, Lvideo/like/hhi;

    invoke-direct {v0}, Lvideo/like/hhi;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 7
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    new-instance v0, Lvideo/like/ghi;

    invoke-direct {v0}, Lvideo/like/ghi;-><init>()V

    iget-object v1, p0, Lvideo/like/zsd;->f:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->o(I)V

    iget-object v2, p0, Lvideo/like/zsd;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->h(Ljava/lang/String;)V

    iget v2, p0, Lvideo/like/zsd;->j:I

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->b(I)V

    iget-object v2, p0, Lvideo/like/zsd;->m:[B

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->m([B)V

    iget-object v2, p0, Lvideo/like/zsd;->l:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->i(Ljava/lang/String;)V

    iget-object v2, p0, Lvideo/like/zsd;->k:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->l(Ljava/lang/String;)V

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ghi;->g(Ljava/lang/String;)V

    invoke-static {}, Lvideo/like/i33;->y()Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    invoke-virtual {v0, v3}, Lvideo/like/ghi;->d(S)V

    :cond_0
    invoke-virtual {v0}, Lvideo/like/ghi;->u()S

...
    move-result v2

...
    invoke-static {v2}, Lvideo/like/an0;->x(Landroid/content/Context;)I

    move-result v6

    invoke-virtual {v0, v6}, Lvideo/like/ghi;->n(I)V

    const/16 v6, 0xd

    invoke-static {v5, v6}, Lvideo/like/i33;->z(II)I

    move-result v5

    invoke-virtual {v0, v5}, Lvideo/like/ghi;->p(I)V

    invoke-virtual {v0}, Lvideo/like/ghi;->u()S

    move-result v5

    iget-short v6, p0, Lvideo/like/zsd;->n:S

    or-int/2addr v5, v6

    int-to-short v5, v5

    invoke-virtual {v0, v5}, Lvideo/like/ghi;->d(S)V

    iget-object v5, p0, Lvideo/like/zsd;->o:Ljava/lang/String;

    invoke-virtual {v0, v5}, Lvideo/like/ghi;->c(Ljava/lang/String;)V

    iget-object v5, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v5}, Lvideo/like/ira;->t()B

    move-result v5

    invoke-virtual {v0, v5}, Lvideo/like/ghi;->k(B)V

    invoke-static {v3}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v3

    iget-object v5, p0, Lvideo/like/zsd;->p:Ljava/util/Map;

    if-eqz v5, :cond_3

    invoke-virtual {v3}, Lvideo/like/t13;->x()Ljava/util/Map;

    move-result-object v6

    invoke-interface {v6, v5}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    invoke-virtual {v3, v6}, Lvideo/like/t13;->e(Ljava/util/Map;)V

    :cond_3
    invoke-virtual {v0, v3}, Lvideo/like/ghi;->e(Lvideo/like/t13;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v3

    invoke-virtual {v0, v3}, Lvideo/like/ghi;->f(I)V

    invoke-static {v1}, Lvideo/like/ysd;->z(Lvideo/like/ira;)Lvideo/like/bd0;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ghi;->a(Lvideo/like/bd0;)V

    invoke-static {}, Lvideo/like/ysd;->x()Lvideo/like/oe7;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ghi;->j(Lvideo/like/oe7;)V

...
    invoke-static {v2}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

...
    move-result-object v1

    invoke-static {v4, v1, v2}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lvideo/like/zsd;->r:Ljava/lang/String;

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 1
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "obj"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of p1, p1, Lvideo/like/zsd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1
    .param p1    # Lvideo/like/k5b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
...

    if-ne v2, v3, :cond_0

    sget-object v2, Lvideo/like/ghi;->m:Lvideo/like/ghi$z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/ghi;->x()I

    move-result v2

    :cond_0
    move-object v3, v0

    check-cast v3, Lvideo/like/ghi;

    invoke-virtual {v3}, Lvideo/like/ghi;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/zsd$y;

    invoke-direct {v1, p0}, Lvideo/like/zsd$y;-><init>(Lvideo/like/zsd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/ghi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes13/video/like/cwf.smali
~~~smali
.class public final Lvideo/like/cwf;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/zva;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;B)Lvideo/like/xtd;
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/dtd;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

...
    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move v7, p6

    invoke-direct/range {v1 .. v7}, Lvideo/like/dtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;B)V

...
    return-object v0
.end method

.method public b(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvideo/like/xtd;
    .locals 15
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p11    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p13    # Ljava/util/Map;
        .annotation build Lorg/jetbrains/annotations/Nullable;
...
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
...
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lvideo/like/ira;",
            "Lvideo/like/fda;",
            "Ljava/lang/String;",
            "III",
            "Ljava/lang/String;",
            "[B",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
...
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lvideo/like/xtd;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "sessionKey"

    move-object/from16 v2, p1

    invoke-static {v2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    move-object/from16 v3, p2

    invoke-static {v3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    move-object/from16 v4, p3

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "newSalt"

    move-object/from16 v11, p10

    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/hud;

...
    move-object v1, v0

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    move-object/from16 v10, p9

    move-object/from16 v12, p11

    move-object/from16 v13, p12

    move-object/from16 v14, p13

    invoke-direct/range {v1 .. v14}, Lvideo/like/hud;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-object v0
.end method

.method public b1()Lvideo/like/t13;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const/4 v0, 0x0

    invoke-static {v0}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v0

    return-object v0
.end method

.method public u(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;BB)Lvideo/like/xtd;
    .locals 10
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
...
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "sessionKey"

    move-object v2, p1

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    move-object v3, p2

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    move-object v4, p3

...
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/usd;

    move-object v1, v0

    move-object v5, p4

    move-object v6, p5

...
    move-object/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-direct/range {v1 .. v9}, Lvideo/like/usd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;BB)V

    return-object v0
.end method

.method public v(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)Lvideo/like/xtd;
    .locals 11
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/vfa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
...

    const-string v0, "lbsManager"

    move-object v4, p3

...
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    move-object/from16 v6, p5

    invoke-static {v6, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "salt"

...
    move-object/from16 v10, p9

    invoke-static {v10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/atd;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p2

    move-object v5, p4

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    move-object/from16 v9, p8

    invoke-direct/range {v1 .. v10}, Lvideo/like/atd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V

    return-object v0
.end method

.method public w(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;I)Lvideo/like/xtd;
    .locals 8
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "listener"

    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V
...

    new-instance v0, Lvideo/like/tsd;

    move-object v1, v0

...
    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

...
    move v7, p6

    invoke-direct/range {v1 .. v7}, Lvideo/like/tsd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;I)V

    return-object v0
.end method

.method public x(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;)Lvideo/like/xtd;
    .locals 17
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/vfa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
...
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

...
    const-string v0, "lbsManager"

    move-object/from16 v4, p3

    invoke-static {v4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    move-object/from16 v6, p5

...
    invoke-static {v11, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/zsd;

    const/16 v15, 0x1000

    const/16 v16, 0x0

    const/4 v14, 0x0

    move-object v1, v0

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v5, p4

    move-object/from16 v7, p6

    move/from16 v8, p7

    move-object/from16 v9, p8

    move-object/from16 v10, p9

    move/from16 v12, p11

    move-object/from16 v13, p12

    invoke-direct/range {v1 .. v16}, Lvideo/like/zsd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-object v0
.end method

.method public y()I
    .locals 1

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v0

    return v0
.end method

.method public z(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IB)Lvideo/like/xtd;
    .locals 9
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "sessionKey"

    move-object v2, p1

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V
...

    const-string v0, "context"

    move-object v3, p2

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    move-object v4, p3

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/gtd;

...
    move-object v1, v0

    move-object v5, p4

    move-object v6, p5

    move v7, p6

    move/from16 v8, p7

...
    invoke-direct/range {v1 .. v8}, Lvideo/like/gtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IB)V

    return-object v0
.end method
...
~~~

### smali_classes13/video/like/ysd.smali
~~~smali
    invoke-virtual {p0}, Lsg/bigo/live/uid/Uid;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lvideo/like/tc0;->y(Ljava/lang/String;)[B

    move-result-object p0

    if-eqz p0, :cond_0

    const/4 v2, 0x2

    invoke-static {p0, v2}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p0

    const-string v2, "encodeToString(...)"

    invoke-static {p0, v2}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "sec_packet"

    invoke-interface {v1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    invoke-virtual {v0, v1}, Lvideo/like/t13;->e(Ljava/util/Map;)V

    return-object v0
.end method

.method public static final z(Lvideo/like/ira;)Lvideo/like/bd0;
    .locals 6
    .param p0    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    const-string v0, "lbsManager"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lvideo/like/bd0;

    invoke-direct {v0}, Lvideo/like/bd0;-><init>()V

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v1

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lm/x/common/utils/Utils;->t(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v3

    invoke-static {v1, v2, v3}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {p0}, Lvideo/like/ira;->j()S

    move-result v3

...
    invoke-virtual {v0, v3}, Lvideo/like/bd0;->u(S)V

...
    invoke-interface {p0}, Lvideo/like/ira;->C()S

    move-result v3

    invoke-virtual {v0, v3}, Lvideo/like/bd0;->x(S)V

    new-instance v3, Lvideo/like/z23;

    invoke-direct {v3}, Lvideo/like/z23;-><init>()V

    invoke-interface {p0, v1}, Lvideo/like/ira;->getHardCodeProxyConfig(Ljava/lang/String;)[I

    move-result-object p0

    const/4 v1, 0x0

    const/4 v4, 0x3

    if-eqz p0, :cond_0

    array-length v5, p0

    if-ne v5, v4, :cond_0

    const/4 v5, 0x2

    aget v5, p0, v5

    invoke-virtual {v3, v5}, Lvideo/like/z23;->x(I)V

    aget v5, p0, v1

    int-to-short v5, v5

    invoke-virtual {v3, v5}, Lvideo/like/z23;->c(S)V

    const/4 v5, 0x1

    aget p0, p0, v5
...

    invoke-virtual {v3, p0}, Lvideo/like/z23;->d(I)V

    :cond_0
    if-eqz v2, :cond_1

...
    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result p0

    const/4 v5, 0x5

    if-lt p0, v5, :cond_1

    invoke-virtual {v2, v1, v4}, Ljava/lang/String;->substring(II)Ljava/lang/String;

...
~~~

### smali_classes13/video/like/hud.smali
~~~smali
.end field

.field private final o:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvideo/like/hud$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/hud$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p11    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p13    # Ljava/util/Map;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
...
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lvideo/like/ira;",
            "Lvideo/like/fda;",
            "Ljava/lang/String;",
            "III",
            "Ljava/lang/String;",
            "[B",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
...
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "newSalt"

    invoke-static {p10, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/hud;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/hud;->g:Ljava/lang/String;

    iput p6, p0, Lvideo/like/hud;->h:I

    iput p7, p0, Lvideo/like/hud;->i:I

    iput p8, p0, Lvideo/like/hud;->j:I

    iput-object p9, p0, Lvideo/like/hud;->k:Ljava/lang/String;

...
    iput-object p10, p0, Lvideo/like/hud;->l:[B

    iput-object p11, p0, Lvideo/like/hud;->m:Ljava/lang/String;

    iput-object p12, p0, Lvideo/like/hud;->n:Ljava/lang/String;

    iput-object p13, p0, Lvideo/like/hud;->o:Ljava/util/Map;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 16

    move/from16 v0, p14

    and-int/lit16 v1, v0, 0x200

    if-eqz v1, :cond_0

    const/4 v1, 0x0

    new-array v1, v1, [B

    move-object v12, v1

    goto :goto_0

    :cond_0
    move-object/from16 v12, p10

...
    :goto_0
    and-int/lit16 v1, v0, 0x400

    const-string v2, ""

    if-eqz v1, :cond_1

    move-object v13, v2

    goto :goto_1

    :cond_1
    move-object/from16 v13, p11

    :goto_1
    and-int/lit16 v1, v0, 0x800

    if-eqz v1, :cond_2

    move-object v14, v2

    goto :goto_2

    :cond_2
    move-object/from16 v14, p12
...
    invoke-direct {v0}, Ljava/util/LinkedHashMap;-><init>()V

    move-object v15, v0

    goto :goto_3

    :cond_3
    move-object/from16 v15, p13

    :goto_3
    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    move-object/from16 v7, p5

    move/from16 v8, p6

    move/from16 v9, p7

    move/from16 v10, p8

    move-object/from16 v11, p9

    invoke-direct/range {v2 .. v15}, Lvideo/like/hud;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    return-void
.end method

.method public static final synthetic f(Lvideo/like/hud;Lvideo/like/rhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/hud;->g(Lvideo/like/rhi;)V

    return-void
.end method

.method private final g(Lvideo/like/rhi;)V
    .locals 3

    if-eqz p1, :cond_1

    invoke-virtual {p1}, Lvideo/like/rhi;->x()I

    move-result v0

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    const/4 v0, 0x0

    invoke-direct {p0, v0}, Lvideo/like/hud;->h(I)V

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Lvideo/like/rhi;->x()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "LbsUpdatePassword failed, resCode:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

...

    invoke-virtual {v0, v1}, Lvideo/like/qhi;->d(Ljava/lang/String;)V

    const/4 v1, 0x0

    invoke-static {v1}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v1

    iget-object v2, p0, Lvideo/like/hud;->o:Ljava/util/Map;

    if-eqz v2, :cond_0

    invoke-virtual {v1}, Lvideo/like/t13;->x()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    invoke-virtual {v1, v3}, Lvideo/like/t13;->e(Ljava/util/Map;)V

    :cond_0
    invoke-virtual {v0, v1}, Lvideo/like/qhi;->b(Lvideo/like/t13;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/qhi;->c(I)V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/qhi;->h(I)V

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of p1, p1, Lvideo/like/hud;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1
    .param p1    # Lvideo/like/k5b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of v0, p1, Lvideo/like/rhi;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/rhi;

    invoke-direct {p0, p1}, Lvideo/like/hud;->g(Lvideo/like/rhi;)V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

...
    :goto_0
    return p1
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    sget-object v2, Lvideo/like/qhi;->h:Lvideo/like/qhi$z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/qhi;->x()I

    move-result v2

    move-object v3, v0

    check-cast v3, Lvideo/like/qhi;

    invoke-virtual {v3}, Lvideo/like/qhi;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/hud$y;

    invoke-direct {v1, p0}, Lvideo/like/hud$y;-><init>(Lvideo/like/hud;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/qhi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes13/video/like/atd.smali
~~~smali
.class public final Lvideo/like/atd;
.super Lvideo/like/xtd;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvideo/like/atd$z;
    }
.end annotation


# instance fields
.field private final f:Lvideo/like/ira;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final g:Lvideo/like/fda;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final h:Lvideo/like/vfa;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private final i:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final j:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final k:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final l:[B
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field

.field private m:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

...
    new-instance v0, Lvideo/like/atd$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/atd$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/vfa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p7    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "mConfig"

...
    invoke-static {p5, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "salt"

    invoke-static {p9, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p3, p0, Lvideo/like/atd;->f:Lvideo/like/ira;

...
    iput-object p4, p0, Lvideo/like/atd;->g:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/atd;->h:Lvideo/like/vfa;

    iput-object p6, p0, Lvideo/like/atd;->i:Ljava/lang/String;

    iput-object p7, p0, Lvideo/like/atd;->j:Ljava/lang/String;

    iput-object p8, p0, Lvideo/like/atd;->k:Ljava/lang/String;

    iput-object p9, p0, Lvideo/like/atd;->l:[B

    return-void
.end method

.method public static final synthetic f(Lvideo/like/atd;Lvideo/like/jhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/atd;->g(Lvideo/like/jhi;)V

    return-void
.end method

.method private final g(Lvideo/like/jhi;)V
    .locals 14

    if-nez p1, :cond_0

    invoke-virtual {p0}, Lvideo/like/atd;->d()V

    return-void

    :cond_0
    sget-object v0, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    invoke-virtual {p1}, Lvideo/like/jhi;->j()J

    move-result-wide v1

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

...
    invoke-static {v1, v2}, Lsg/bigo/live/uid/Uid$y;->y(J)Lsg/bigo/live/uid/Uid;

...

    move-result v0

    invoke-virtual {v1, v0}, Lvideo/like/pl3;->j(I)V

    :goto_3
    invoke-virtual {p1}, Lvideo/like/jhi;->a()I

    move-result v0

    invoke-virtual {v1, v0}, Lvideo/like/pl3;->k(I)V

    invoke-virtual {v1}, Lvideo/like/pl3;->h()V

    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/id0;->b()S

    move-result v0

    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->a()Ljava/util/LinkedHashMap;

    move-result-object v1

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/id0;->u()S

    move-result v0

    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/id0;->x()Ljava/util/LinkedHashMap;

    move-result-object v1

    invoke-interface {v3, v0, v1}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v3}, Lvideo/like/ira;->O()I

    move-result v0

    invoke-interface {v3}, Lvideo/like/ira;->a0()Z

    move-result v1

    if-eqz v1, :cond_5

    :goto_4
    move v13, v0

    goto :goto_5

    :cond_5
    invoke-virtual {p1}, Lvideo/like/jhi;->a()I

    move-result v0

    goto :goto_4

    :goto_5
...
    iget-object v8, p0, Lvideo/like/atd;->m:Ljava/lang/String;

...
    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/id0;->d()S

    move-result v9

    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/id0;->c()Ljava/util/LinkedHashMap;

    move-result-object v10

    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

...
    move-result-object v0

...
    invoke-virtual {v0}, Lvideo/like/id0;->e()S

    move-result v11

...
    invoke-virtual {p1}, Lvideo/like/jhi;->x()Lvideo/like/id0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/id0;->f()I

    move-result v12

    iget-object v7, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface/range {v7 .. v13}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    iget-object v0, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v0}, Lsg/bigo/sdk/network/util/y;->c(Landroid/content/Context;)V

    invoke-virtual {p1}, Lvideo/like/jhi;->g()I

    move-result v0

    invoke-virtual {p1}, Lvideo/like/jhi;->c()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, v6, v0, p1, v2}, Lvideo/like/atd;->h(IILjava/lang/String;Z)V

    goto :goto_6

    :cond_6
    invoke-virtual {p1}, Lvideo/like/jhi;->e()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "lbs register user fail: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p1}, Lvideo/like/jhi;->e()I

    move-result v0

    const/16 v1, 0x199

...
    if-ne v0, v1, :cond_7

...
    return-void
.end method

.method public final e()V
    .locals 0

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    new-instance v0, Lvideo/like/jhi;

    invoke-direct {v0}, Lvideo/like/jhi;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 4
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    new-instance v0, Lvideo/like/ihi;

    invoke-direct {v0}, Lvideo/like/ihi;-><init>()V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    invoke-virtual {v0, v2}, Lvideo/like/ihi;->i(I)V

    iget-object v2, p0, Lvideo/like/atd;->i:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ihi;->d(Ljava/lang/String;)V

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ihi;->c(Ljava/lang/String;)V

    iget-object v2, p0, Lvideo/like/atd;->j:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ihi;->g(Ljava/lang/String;)V

    iget-object v2, p0, Lvideo/like/atd;->k:Ljava/lang/String;

    invoke-virtual {v0, v2}, Lvideo/like/ihi;->j(Ljava/lang/String;)V

    iget-object v2, p0, Lvideo/like/atd;->l:[B

    invoke-virtual {v0, v2}, Lvideo/like/ihi;->h([B)V

    invoke-interface {v1}, Lvideo/like/ira;->t()B

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/ihi;->f(B)V

    const/4 v1, 0x1

    invoke-static {v1}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ihi;->a(Lvideo/like/t13;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1
...

    invoke-virtual {v0, v1}, Lvideo/like/ihi;->b(I)V
...

    iget-object v1, p0, Lvideo/like/atd;->f:Lvideo/like/ira;

    invoke-static {v1}, Lvideo/like/ysd;->z(Lvideo/like/ira;)Lvideo/like/bd0;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ihi;->u(Lvideo/like/bd0;)V

    invoke-static {}, Lvideo/like/ysd;->x()Lvideo/like/oe7;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ihi;->e(Lvideo/like/oe7;)V

    iget-object v1, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v1}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v2

    invoke-static {v1}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v2, v3, v1}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;
...

    move-result-object v1

    iput-object v1, p0, Lvideo/like/atd;->m:Ljava/lang/String;

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of p1, p1, Lvideo/like/atd;

    return p1
.end method

...
.method public final y(Lvideo/like/k5b;)Z
    .locals 1
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    sget-object v2, Lvideo/like/ihi;->h:Lvideo/like/ihi$z;

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/ihi;->x()I

    move-result v2

    move-object v3, v0

    check-cast v3, Lvideo/like/ihi;

    invoke-virtual {v3}, Lvideo/like/ihi;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/atd$y;

    invoke-direct {v1, p0}, Lvideo/like/atd$y;-><init>(Lvideo/like/atd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/ihi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes13/video/like/gtd.smali
~~~smali

# instance fields
.field private final f:Lvideo/like/fda;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final g:Ljava/lang/String;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private final h:I

.field private final i:B


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lvideo/like/gtd$z;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lvideo/like/gtd$z;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IB)V
    .locals 1
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    const-string v0, "sessionKey"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "context"

    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "lbsManager"

    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/gtd;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/gtd;->g:Ljava/lang/String;

    iput p6, p0, Lvideo/like/gtd;->h:I

    iput-byte p7, p0, Lvideo/like/gtd;->i:B

...
    return-void
.end method

.method public static final synthetic f(Lvideo/like/gtd;Lvideo/like/nhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/gtd;->g(Lvideo/like/nhi;)V

    return-void
.end method
...

.method private final g(Lvideo/like/nhi;)V
    .locals 7

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Lvideo/like/nhi;->a()I

    move-result v0

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_1

    invoke-virtual {p1}, Lvideo/like/nhi;->b()[B

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Lvideo/like/nhi;->u()[B

    move-result-object v0

    if-nez v0, :cond_0
...

.method public final w()Lvideo/like/k5b;
    .locals 2
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation

    new-instance v0, Lvideo/like/mhi;

    invoke-direct {v0}, Lvideo/like/mhi;-><init>()V

    iget-object v1, p0, Lvideo/like/gtd;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lvideo/like/mhi;->u(Ljava/lang/String;)V

    iget v1, p0, Lvideo/like/gtd;->h:I

    invoke-virtual {v0, v1}, Lvideo/like/mhi;->d(I)V

    iget-byte v1, p0, Lvideo/like/gtd;->i:B

    invoke-virtual {v0, v1}, Lvideo/like/mhi;->b(B)V

    const/4 v1, 0x0

    invoke-static {v1}, Lvideo/like/ysd;->y(Z)Lvideo/like/t13;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/mhi;->a(Lvideo/like/t13;)V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    invoke-virtual {v0, v1}, Lvideo/like/mhi;->c(I)V

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0
    .param p1    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of p1, p1, Lvideo/like/gtd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1
    .param p1    # Lvideo/like/k5b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    instance-of v0, p1, Lvideo/like/nhi;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/nhi;

    invoke-direct {p0, p1}, Lvideo/like/gtd;->g(Lvideo/like/nhi;)V

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

...
    :goto_0
    return p1
...
    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/n1l$z;

    invoke-direct {v1}, Lvideo/like/n1l$z;-><init>()V

    invoke-static {}, Lvideo/like/bds;->x()I

    move-result v2

    invoke-virtual {v1, v2}, Lvideo/like/n1l$z;->e(I)V

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    new-instance v2, Lvideo/like/gtd$y;

    invoke-direct {v2, p0}, Lvideo/like/gtd$y;-><init>(Lvideo/like/gtd;)V

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v4, v0, v2, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    invoke-virtual {v3}, Lvideo/like/mhi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes3/video/like/w5e.smali
~~~smali
.class public final Lvideo/like/w5e;
.super Lvideo/like/zra$z;


# instance fields
.field private z:Lvideo/like/asa;


# direct methods
.method public constructor <init>(Lvideo/like/asa;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/zra$z;-><init>()V

    iput-object p1, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    return-void
.end method


# virtual methods
.method public final F()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->F()I

    move-result v0

    return v0
.end method

.method public final G5(Lvideo/like/zua;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0

...
    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

...
    move-result-object v0

    new-instance v1, Lvideo/like/w5e$z;

    invoke-direct {v1, v0, p1}, Lvideo/like/w5e$z;-><init>(Ljava/lang/String;Lvideo/like/zua;)V
...

    iget-object p1, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {p1, v0, v1}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V

    return-void
.end method

.method public final W0()J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation
...

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;
...

    invoke-interface {v0}, Lvideo/like/asa;->W0()J

    move-result-wide v0

    return-wide v0
.end method

.method public final isConnected()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

    return v0
.end method

.method public final u()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
...
            Landroid/os/RemoteException;
        }
...
    .end annotation

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->u()I

    move-result v0

    return v0
.end method

.method public final w1()J
    .locals 2
...
    .annotation system Ldalvik/annotation/Throws;
        value = {
...
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->w1()J

    move-result-wide v0

    return-wide v0
.end method

.method public final x0()J
    .locals 2
...
    .annotation system Ldalvik/annotation/Throws;
        value = {
...
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->x0()J

    move-result-wide v0

    return-wide v0
.end method

.method public final y()V
    .locals 1
...
    .annotation system Ldalvik/annotation/Throws;
        value = {
...
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w5e;->z:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->disconnect()V

    return-void
.end method
...
...
...
...
...
...
~~~

### smali_classes3/video/like/g3k.smali
~~~smali
.class public final Lvideo/like/g3k;
.super Lvideo/like/p2b$z;


# static fields
.field public static final synthetic v:I


# instance fields
.field private w:Lvideo/like/z0b;

.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/hbs;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 1

    invoke-direct {p0}, Lvideo/like/p2b$z;-><init>()V

    const/4 v0, 0x0

    iput-object v0, p0, Lvideo/like/g3k;->w:Lvideo/like/z0b;

    iput-object p1, p0, Lvideo/like/g3k;->z:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    new-instance p1, Lvideo/like/g3k$a;

    invoke-direct {p1, p0}, Lvideo/like/g3k$a;-><init>(Lvideo/like/g3k;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/g3k$b;

    invoke-direct {p1, p0}, Lvideo/like/g3k$b;-><init>(Lvideo/like/g3k;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method static a(Lvideo/like/g3k;Lsg/bigo/live/protocol/payment/GiveGiftNotificationV3;)V
    .locals 0

    iget-object p0, p0, Lvideo/like/g3k;->w:Lvideo/like/z0b;

    if-eqz p0, :cond_0

...
    :try_start_0
    invoke-interface {p0, p1}, Lvideo/like/z0b;->N0(Lsg/bigo/live/protocol/payment/GiveGiftNotificationV3;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
...
.end method

.method private k(Ljava/util/ArrayList;)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    if-nez p1, :cond_0

    return-void

    :cond_0
    :try_start_0
...
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    new-instance v1, Lorg/json/JSONArray;

...
    invoke-direct {v1}, Lorg/json/JSONArray;-><init>()V

    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

...
    iput-object p1, v0, Lvideo/like/ugj;->x:Ljava/lang/String;

    const/4 p1, 0x0

    iput p1, v0, Lvideo/like/ugj;->w:I

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "getRechargeListUnit64 req="

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "PaymentManager"

    invoke-static {v1, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, Lvideo/like/g3k$e;

    invoke-direct {p1, p0, p2}, Lvideo/like/g3k$e;-><init>(Lvideo/like/g3k;Lvideo/like/s0b;)V

    iget-object p2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final F2(Lvideo/like/lma;)V
    .locals 3

    new-instance v0, Lvideo/like/d6j;

    invoke-direct {v0}, Lvideo/like/d6j;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/d6j;->z:I

    new-instance v1, Lvideo/like/g3k$x;

    invoke-direct {v1, p0, p1}, Lvideo/like/g3k$x;-><init>(Lvideo/like/g3k;Lvideo/like/lma;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p1

    iget-object v2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {v2, v0, v1, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final Xd(Ljava/lang/String;Lvideo/like/jfa;)V
    .locals 3

    new-instance v0, Lvideo/like/lki;
...

    invoke-direct {v0}, Lvideo/like/lki;-><init>()V
...

    iget-object v1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v0, Lvideo/like/lki;->z:I

    const-string v2, "like"

    iput-object v2, v0, Lvideo/like/lki;->y:Ljava/lang/String;

    iput-object p1, v0, Lvideo/like/lki;->x:Ljava/lang/String;

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v2, "cancelOrder64 req="

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lvideo/like/lki;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "PaymentManager"
...

    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
...

    new-instance p1, Lvideo/like/g3k$y;

    invoke-direct {p1, p0, p2}, Lvideo/like/g3k$y;-><init>(Lvideo/like/g3k;Lvideo/like/jfa;)V

    invoke-interface {v1, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final b(Ljava/lang/String;)V
    .locals 2
...

    new-instance v0, Lvideo/like/jki;
...

    invoke-direct {v0}, Lvideo/like/jki;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/jki;->z:I

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/jki;->y:I

    const/4 v1, 0x1

    iput-short v1, v0, Lvideo/like/jki;->w:S

    iput-object p1, v0, Lvideo/like/jki;->v:Ljava/lang/String;

    new-instance p1, Lvideo/like/h3k;

    invoke-direct {p1, p0}, Lvideo/like/h3k;-><init>(Lvideo/like/g3k;)V

    iget-object v1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {v1, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final b9(Lvideo/like/dqa;)V
    .locals 3

    new-instance v0, Lvideo/like/ggj;
...

    invoke-direct {v0}, Lvideo/like/ggj;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/ggj;->y:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/ggj;->x:I

    new-instance v1, Lvideo/like/g3k$u;

    invoke-direct {v1, p0, p1}, Lvideo/like/g3k$u;-><init>(Lvideo/like/g3k;Lvideo/like/dqa;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p1

    iget-object v2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {v2, v0, v1, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
...
.end method

...
.method public final dd()Lsg/bigo/live/manager/payment/VirtualMoney;
    .locals 3

    sget-object v0, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;

    const-string v1, "service_payment_pref"

    invoke-virtual {v0, v1}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "key_my_money"

    const-string v2, ""

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lsg/bigo/live/manager/payment/VirtualMoney;->createFromJsonString(Ljava/lang/String;)Lsg/bigo/live/manager/payment/VirtualMoney;

    move-result-object v0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final e(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lvideo/like/v29;)V
...
    .locals 3

...

    if-ne p1, p2, :cond_1

    const-string p1, "9apps"

    iput-object p1, v0, Lvideo/like/h1j;->b:Ljava/lang/String;

    goto :goto_0

    :cond_1
    const/4 p2, 0x1

    if-ne p1, p2, :cond_2

    const-string p1, "hms-pay"

    iput-object p1, v0, Lvideo/like/h1j;->b:Ljava/lang/String;

    :cond_2
    :goto_0
    const-string p1, ""

    iput-object p1, v0, Lvideo/like/h1j;->j:Ljava/lang/String;

    iput-object p7, v0, Lvideo/like/h1j;->k:Ljava/lang/String;

    new-instance p1, Lvideo/like/g3k$h;

    invoke-direct {p1, p0, p8}, Lvideo/like/g3k$h;-><init>(Lvideo/like/g3k;Lvideo/like/v29;)V

    iget-object p2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final f(IILvideo/like/s0b;)V
    .locals 2

    new-instance v0, Lvideo/like/vwi;

    invoke-direct {v0}, Lvideo/like/vwi;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/vwi;->x:I

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/vwi;->z:I

    iput p2, v0, Lvideo/like/vwi;->v:I

    iput p1, v0, Lvideo/like/vwi;->w:I

    new-instance p2, Lvideo/like/g3k$d;

    invoke-direct {p2, p0, p1, p3}, Lvideo/like/g3k$d;-><init>(Lvideo/like/g3k;ILvideo/like/s0b;)V

    iget-object p1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p1, v0, p2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final h(ILvideo/like/s0b;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
...

    new-instance v0, Lvideo/like/b6j;
...

    invoke-direct {v0}, Lvideo/like/b6j;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/b6j;->z:I

    iput p1, v0, Lvideo/like/b6j;->x:I

    new-instance p1, Lvideo/like/g3k$c;

    invoke-direct {p1, p0, p2}, Lvideo/like/g3k$c;-><init>(Lvideo/like/g3k;Lvideo/like/s0b;)V

    iget-object p2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final h2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/svq;)V
    .locals 4

    new-instance v0, Lvideo/like/uhi;

    invoke-direct {v0}, Lvideo/like/uhi;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;
...

    invoke-interface {v1}, Lvideo/like/e5b;->g()I
...

    move-result v2

    iput v2, v0, Lvideo/like/uhi;->z:I

    const/4 v2, 0x0

    iput v2, v0, Lvideo/like/uhi;->y:I

    const-string v3, "like"

    iput-object v3, v0, Lvideo/like/uhi;->w:Ljava/lang/String;

    iput-object p1, v0, Lvideo/like/uhi;->x:Ljava/lang/String;

    iput-object p2, v0, Lvideo/like/uhi;->v:Ljava/lang/String;

    iput-object p3, v0, Lvideo/like/uhi;->u:Ljava/lang/String;

    iput-object p4, v0, Lvideo/like/uhi;->b:Ljava/lang/String;

    iput-object p5, v0, Lvideo/like/uhi;->c:Ljava/lang/String;

    iput-object p6, v0, Lvideo/like/uhi;->d:Ljava/lang/String;

    iput v2, v0, Lvideo/like/uhi;->f:I

    if-eqz p7, :cond_0
...

    iget-object p1, v0, Lvideo/like/uhi;->g:Ljava/util/HashMap;
...

    invoke-virtual {p1, p7}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p3, "ackonwledgePurchase req="

    invoke-direct {p1, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lvideo/like/uhi;->toString()Ljava/lang/String;

...
    move-result-object p3

...
    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p3, "PaymentManager"

    invoke-static {p3, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, Lvideo/like/g3k$g;

    invoke-direct {p1, p0, p2, p8}, Lvideo/like/g3k$g;-><init>(Lvideo/like/g3k;Ljava/lang/String;Lvideo/like/svq;)V

    invoke-interface {v1, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final i(Lvideo/like/z0b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iput-object p1, p0, Lvideo/like/g3k;->w:Lvideo/like/z0b;

    return-void
.end method

.method public final i6(IIIIJILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/t0b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/f8j;

    invoke-direct {v0}, Lvideo/like/f8j;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/f8j;->z:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/f8j;->x:I

    iput p1, v0, Lvideo/like/f8j;->w:I
...

    if-eqz p8, :cond_0

    const-string p1, "toNickName"

    invoke-interface {p10, p1, p8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    iget-object p1, v0, Lvideo/like/f8j;->i:Ljava/util/Map;

    const-string p2, "giftProtocolVersion"

    const-string p3, "1"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, v0, Lvideo/like/f8j;->i:Ljava/util/Map;

    const-string p2, "hotNews"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p1, Lvideo/like/k5m;

    invoke-direct {p1, v0, p11}, Lvideo/like/k5m;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    new-instance p2, Lvideo/like/g3k$w;

    invoke-direct {p2, p0, p1, p11, v0}, Lvideo/like/g3k$w;-><init>(Lvideo/like/g3k;Lvideo/like/k5m;Lvideo/like/t0b;Lvideo/like/f8j;)V

    iget-object p1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p1, v0, p2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final l(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/svq;)V
    .locals 4

    new-instance v0, Lvideo/like/mqj;

    invoke-direct {v0}, Lvideo/like/mqj;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v0, Lvideo/like/mqj;->x:I

    iget-object v2, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {v2}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/mqj;->z:I

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/mqj;->y:I

    iput-object p1, v0, Lvideo/like/mqj;->u:Ljava/lang/String;

    iput-object p2, v0, Lvideo/like/mqj;->b:Ljava/lang/String;

    const/4 p1, 0x1

    iput-short p1, v0, Lvideo/like/mqj;->w:S

    invoke-static {}, Lvideo/like/e82;->z()I

    move-result p1
...

    int-to-short p1, p1
...

    iput-short p1, v0, Lvideo/like/mqj;->c:S

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    const-wide/16 v2, 0x3e8

    div-long/2addr p1, v2

    long-to-int p2, p1
...

    iput p2, v0, Lvideo/like/mqj;->v:I
...

    iput-object p3, v0, Lvideo/like/mqj;->d:Ljava/lang/String;

    iput-object p4, v0, Lvideo/like/mqj;->f:Ljava/lang/String;

    iput-object p5, v0, Lvideo/like/mqj;->g:Ljava/lang/String;

    new-instance p1, Lvideo/like/g3k$f;

    invoke-direct {p1, p0, p6}, Lvideo/like/g3k$f;-><init>(Lvideo/like/g3k;Lvideo/like/svq;)V

    invoke-interface {v1, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final p4(JLjava/lang/String;Lvideo/like/q0b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/swi;

    invoke-direct {v0}, Lvideo/like/swi;-><init>()V

    const/4 v1, 0x1

    iput v1, v0, Lvideo/like/swi;->x:I

    iput v1, v0, Lvideo/like/swi;->w:I

    iput-wide p1, v0, Lvideo/like/swi;->u:J

    iget-object p1, p0, Lvideo/like/g3k;->y:Lvideo/like/hbs;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/swi;->y:I

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result p1

    int-to-short p1, p1

    iput-short p1, v0, Lvideo/like/swi;->v:S

    iput-object p3, v0, Lvideo/like/swi;->c:Ljava/lang/String;

    new-instance p1, Lvideo/like/g3k$v;

...
    invoke-direct {p1, p0, p4}, Lvideo/like/g3k$v;-><init>(Lvideo/like/g3k;Lvideo/like/q0b;)V

    iget-object p2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final t3(Ljava/lang/String;Lvideo/like/u0b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/f4j;

    invoke-direct {v0}, Lvideo/like/f4j;-><init>()V

    invoke-virtual {v0}, Lvideo/like/f4j;->x()V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    int-to-short v1, v1

    invoke-virtual {v0, v1}, Lvideo/like/f4j;->u(I)V

    invoke-virtual {v0, p1}, Lvideo/like/f4j;->a(Ljava/lang/String;)V

    sget-boolean p1, Lvideo/like/ibs;->z:Z

    new-instance p1, Lvideo/like/i3k;

    invoke-direct {p1, p0, p2}, Lvideo/like/i3k;-><init>(Lvideo/like/g3k;Lvideo/like/u0b;)V

    iget-object p2, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final v6(JLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/v29;)V
...
    .locals 3

...
    new-instance v0, Lvideo/like/ymi;

    invoke-direct {v0}, Lvideo/like/ymi;-><init>()V

    iget-object v1, p0, Lvideo/like/g3k;->x:Lvideo/like/e5b;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v0, Lvideo/like/ymi;->z:I

    const-string v2, "like"

    iput-object v2, v0, Lvideo/like/ymi;->y:Ljava/lang/String;

    iput-wide p1, v0, Lvideo/like/ymi;->x:J

    iput-object p3, v0, Lvideo/like/ymi;->w:Ljava/lang/String;

    iput-object p4, v0, Lvideo/like/ymi;->v:Ljava/lang/String;

    iput-object p5, v0, Lvideo/like/ymi;->u:Ljava/lang/String;

    iput-object p6, v0, Lvideo/like/ymi;->b:Ljava/lang/String;

    const/4 p1, 0x0

    iput p1, v0, Lvideo/like/ymi;->c:I

    iget-object p1, v0, Lvideo/like/ymi;->d:Ljava/util/HashMap;

    const-string p2, "coupon_id"

    invoke-virtual {p1, p2, p7}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
...

    invoke-static {p8}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
...

    move-result p1

    if-nez p1, :cond_0

    iget-object p1, v0, Lvideo/like/ymi;->d:Ljava/util/HashMap;

    const-string p2, "recharge_scene"

    invoke-virtual {p1, p2, p8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
...
    invoke-static {p9}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

...

    const-string p2, "game_extra_info"

    invoke-virtual {p1, p2, p9}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "createPurchaseOrder req="

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lvideo/like/ymi;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "PaymentManager"

    invoke-static {p2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, Lvideo/like/g3k$z;

    invoke-direct {p1, p0, p10}, Lvideo/like/g3k$z;-><init>(Lvideo/like/g3k;Lvideo/like/v29;)V

    invoke-interface {v1, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method
...
~~~

### smali_classes3/video/like/pas.smali
~~~smali
    const-string v3, "like-biz"

    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, Lvideo/like/pas;->a:Lvideo/like/cas;

    if-nez v0, :cond_1

    iget-object v0, p0, Lvideo/like/pas;->z:Ljava/lang/String;

    invoke-static {v0, p1}, Lm/x/common/utils/Utils;->a(Ljava/lang/String;[B)Ljava/lang/String;

    move-result-object v7

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/hbs;->l()Lcom/yy/sdk/config/NetworkData;

    move-result-object p1

    invoke-virtual {p1}, Lcom/yy/sdk/config/NetworkData;->getLinkdAddressPool()Lsg/bigo/svcapi/network/z;

    move-result-object p1

    check-cast p1, Lsg/bigo/sdk/network/linkd/LinkdAddressPool;

    invoke-virtual {p1}, Lsg/bigo/sdk/network/linkd/LinkdAddressPool;->l()V

    invoke-static {v1}, Lvideo/like/cas;->B(Lvideo/like/cas;)Lvideo/like/ira;

    move-result-object v2

    new-instance v9, Lvideo/like/pas$z;

    invoke-direct {v9, p0}, Lvideo/like/pas$z;-><init>(Lvideo/like/pas;)V

    iget-object v6, p0, Lvideo/like/pas;->w:[B

    iget v8, p0, Lvideo/like/pas;->v:I

    iget-object v3, p0, Lvideo/like/pas;->y:Ljava/lang/String;

    iget-wide v4, p0, Lvideo/like/pas;->x:J

    invoke-interface/range {v2 .. v9}, Lvideo/like/ira;->Z(Ljava/lang/String;J[BLjava/lang/String;ILvideo/like/fda;)Z

    goto :goto_1

    :cond_1
    iget-object p1, p0, Lvideo/like/pas;->y:Ljava/lang/String;

    invoke-static {v0, p1}, Lvideo/like/lme;->d(ILjava/lang/String;)V

    iget-object p1, p0, Lvideo/like/pas;->u:Lvideo/like/zua;

    const/4 v3, 0x0

    invoke-static {v0, v3, p1, v1, v2}, Lvideo/like/cas;->L0(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V

    :goto_1
    invoke-static {v1}, Lvideo/like/cas;->J(Lvideo/like/cas;)V

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/zva.smali
~~~smali
.class public interface abstract Lvideo/like/zva;
.super Ljava/lang/Object;


# virtual methods
.method public abstract a(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;B)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract b(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
...
    .end param
    .param p9    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
...
    .param p11    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p13    # Ljava/util/Map;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
...
            "Landroid/content/Context;",
            "Lvideo/like/ira;",
            "Lvideo/like/fda;",
            "Ljava/lang/String;",
            "III",
            "Ljava/lang/String;",
            "[B",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
...
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lvideo/like/xtd;"
        }
    .end annotation

    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract b1()Lvideo/like/t13;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract u(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;BB)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
...
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract v(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
...
    .end param
    .param p5    # Lvideo/like/vfa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
...
    .param p7    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p9    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract w(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;I)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
...
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
...
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

.method public abstract x(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/vfa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
...
    .end param
    .param p6    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p8    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
...
    .param p9    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p10    # [B
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p12    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method

...
.method public abstract y()I
.end method

.method public abstract z(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IB)Lvideo/like/xtd;
    .param p1    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
...
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/ira;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/fda;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p5    # Ljava/lang/String;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end method
...
...
~~~

### smali_classes3/video/like/y13.smali
~~~smali
.class public final Lvideo/like/y13;
.super Lvideo/like/uea$z;


# instance fields
.field private v:Lvideo/like/v13;

.field private w:Lvideo/like/x13;

.field private x:Lvideo/like/w13;

.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/vfa;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/uea$z;-><init>()V

    iput-object p2, p0, Lvideo/like/y13;->z:Lvideo/like/vfa;

    iput-object p3, p0, Lvideo/like/y13;->y:Lvideo/like/e5b;

    invoke-static {}, Lvideo/like/th4;->w()Landroid/os/Handler;

    new-instance p3, Lvideo/like/w13;

    invoke-direct {p3, p1, p2}, Lvideo/like/w13;-><init>(Landroid/content/Context;Lvideo/like/vfa;)V

    iput-object p3, p0, Lvideo/like/y13;->x:Lvideo/like/w13;

    new-instance p3, Lvideo/like/x13;

    invoke-direct {p3, p1, p2}, Lvideo/like/x13;-><init>(Landroid/content/Context;Lvideo/like/vfa;)V

    iput-object p3, p0, Lvideo/like/y13;->w:Lvideo/like/x13;

    new-instance p3, Lvideo/like/v13;

    invoke-direct {p3, p1, p2}, Lvideo/like/v13;-><init>(Landroid/content/Context;Lvideo/like/vfa;)V

    iput-object p3, p0, Lvideo/like/y13;->v:Lvideo/like/v13;

    return-void
.end method

.method private v()V
    .locals 10

    const-string v0, "client_info_key_longitude"

    const-string v1, "client_info_key_latitude"

...
    const-string v2, "client_info_key_loc_type"

    const-string v3, "ClientInfoManager"

    const-string v4, "reportClientInfoAll()"

...
    invoke-static {v3, v4}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v3, p0, Lvideo/like/y13;->v:Lvideo/like/v13;

    iget-object v4, v3, Lvideo/like/u13;->u:Ljava/util/HashMap;

    new-instance v5, Lvideo/like/xfj;
...

    move-result-object v1

    if-eqz v1, :cond_1f

    iget-object v1, v5, Lvideo/like/xfj;->O:Ljava/util/HashMap;

    invoke-virtual {v4, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    const-string v2, "security_packet"

    invoke-virtual {v1, v2, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1f
    new-instance v0, Lvideo/like/y13$z;

    invoke-direct {v0, p0}, Lvideo/like/y13$z;-><init>(Lvideo/like/y13;)V

    invoke-static {v5}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    iget-object v2, p0, Lvideo/like/y13;->y:Lvideo/like/e5b;

    invoke-interface {v2, v5, v0, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method static y(Lvideo/like/y13;Lvideo/like/yfj;)V
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "handlePushClientInfoAll, resCode:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lvideo/like/yfj;->g:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", seqId:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lvideo/like/yfj;->f:I

    const-string v2, "ClientInfoManager"

    invoke-static {v0, v1, v2}, Lvideo/like/qs;->y(Ljava/lang/StringBuilder;ILjava/lang/String;)V

    iget-object p0, p0, Lvideo/like/y13;->v:Lvideo/like/v13;

    iget-object v0, p0, Lvideo/like/u13;->v:Ljava/util/HashMap;

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    iget-object v1, p0, Lvideo/like/u13;->u:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0
...

    iget-object v2, p0, Lvideo/like/u13;->w:Landroid/content/SharedPreferences;
...
    move-result-wide v3

    cmp-long p1, v1, v3

    if-gez p1, :cond_0

    invoke-virtual {v0}, Lvideo/like/v13;->z()Z

    move-result p1

    if-eqz p1, :cond_1

    :cond_0
    invoke-direct {p0}, Lvideo/like/y13;->v()V

    :cond_1
    return-void
.end method

.method public final pf()Z
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/y13;->v:Lvideo/like/v13;

    :try_start_0
    iget-object v1, p0, Lvideo/like/y13;->y:Lvideo/like/e5b;

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const-string v3, "client_info_key_last_report_time"

    iget-object v4, v0, Lvideo/like/u13;->w:Landroid/content/SharedPreferences;

    const-wide/16 v5, 0x0

    invoke-interface {v4, v3, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v3

    sub-long/2addr v1, v3

    const-wide/16 v7, 0x3e8

    div-long/2addr v1, v7

    invoke-virtual {v0}, Lvideo/like/v13;->y()V

    cmp-long v7, v3, v5

    if-eqz v7, :cond_1

    const-wide/16 v3, 0x12c

    cmp-long v7, v1, v3

    if-gez v7, :cond_0

    cmp-long v3, v1, v5

    if-gez v3, :cond_2

    :cond_0
...
    invoke-virtual {v0}, Lvideo/like/v13;->z()Z

...
~~~

### smali_classes3/video/like/qas.smali
~~~smali
    move-result v0

    const-string v1, "salt"

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    move-result-object p1

    iget-object v2, p0, Lvideo/like/qas;->a:Lvideo/like/cas;

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "YYClient doLogin with password onGetPasswordSaltSucceed salt="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v1, p1

    const-string v3, "like-biz"

    invoke-static {v0, v1, v3}, Lvideo/like/qs;->y(Ljava/lang/StringBuilder;ILjava/lang/String;)V

    iget-object v0, p0, Lvideo/like/qas;->z:Ljava/lang/String;

    invoke-static {v0, p1}, Lm/x/common/utils/Utils;->a(Ljava/lang/String;[B)Ljava/lang/String;

    move-result-object v6

    invoke-static {v2}, Lvideo/like/cas;->B(Lvideo/like/cas;)Lvideo/like/ira;

    move-result-object v3

    new-instance v9, Lvideo/like/qas$z;

    invoke-direct {v9, p0}, Lvideo/like/qas$z;-><init>(Lvideo/like/qas;)V

    iget-byte v7, p0, Lvideo/like/qas;->w:B

    iget-short v8, p0, Lvideo/like/qas;->v:S

    iget-object v4, p0, Lvideo/like/qas;->y:Ljava/lang/String;

    iget-object v5, p0, Lvideo/like/qas;->x:Ljava/lang/String;

    invoke-interface/range {v3 .. v9}, Lvideo/like/ira;->X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BSLvideo/like/fda;)Z

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lvideo/like/qas;->y:Ljava/lang/String;

    invoke-static {v0, p1}, Lvideo/like/lme;->d(ILjava/lang/String;)V

    iget-object p1, p0, Lvideo/like/qas;->u:Lvideo/like/zua;

    const/4 v3, 0x0

    const/4 v4, 0x0

    invoke-static {v0, v3, p1, v2, v4}, Lvideo/like/cas;->L0(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V

    const/4 p1, 0x6

    invoke-static {p1}, Lvideo/like/t9k;->z(I)Lvideo/like/t9k;

    move-result-object p1

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v3, "code"

...
    invoke-virtual {p1, v3, v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object p1

    const-string v0, "extra"

    invoke-virtual {p1, v0, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object p1

    invoke-virtual {p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V

    :goto_0
    invoke-static {v2}, Lvideo/like/cas;->J(Lvideo/like/cas;)V

    return-void
...
~~~

### smali_classes3/video/like/tvr.smali
~~~smali
.class public final Lvideo/like/tvr;
.super Lvideo/like/wgb$z;


# static fields
.field public static final synthetic x:I


# instance fields
.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/wgb$z;-><init>()V

    iput-object p2, p0, Lvideo/like/tvr;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/tvr;->y:Lvideo/like/e5b;

    new-instance p1, Lvideo/like/u5m;

    invoke-static {}, Lvideo/like/rh4;->v()Landroid/os/Handler;

    move-result-object p2

    invoke-direct {p1, p3, p2}, Lvideo/like/u5m;-><init>(Lvideo/like/e5b;Landroid/os/Handler;)V

    return-void
.end method


# virtual methods
.method public final v(I[B)V
    .locals 3

    new-instance v0, Lvideo/like/xkj;

    invoke-direct {v0}, Lvideo/like/xkj;-><init>()V

    iget-object v1, p0, Lvideo/like/tvr;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/xkj;->y:I

    iput-object p2, v0, Lvideo/like/xkj;->x:[B

...
    invoke-virtual {v1}, Lvideo/like/hbs;->name()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v0, Lvideo/like/xkj;->w:Ljava/lang/String;

...
    invoke-virtual {v1}, Lvideo/like/hbs;->A5()Ljava/lang/String;

    move-result-object p2

    iput-object p2, v0, Lvideo/like/xkj;->v:Ljava/lang/String;

    new-instance p2, Lvideo/like/wkj;
...

    invoke-direct {p2}, Lvideo/like/wkj;-><init>()V

    iput p1, p2, Lvideo/like/wkj;->z:I

    const p1, 0x4ce1d

    iput p1, p2, Lvideo/like/wkj;->y:I
...

    iput-object v0, p2, Lvideo/like/wkj;->x:Lvideo/like/xkj;

    iget-object p1, p0, Lvideo/like/tvr;->y:Lvideo/like/e5b;

    invoke-interface {p1, p2}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    return-void
.end method

.method public final x(Ljava/lang/String;Ljava/lang/String;Lvideo/like/tma;)V
    .locals 3

    new-instance v0, Lvideo/like/m4j;

    invoke-direct {v0}, Lvideo/like/m4j;-><init>()V

    iget-object v1, p0, Lvideo/like/tvr;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/m4j;->w:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/m4j;->z:I

    iput-object p1, v0, Lvideo/like/m4j;->y:Ljava/lang/String;

    invoke-virtual {v1}, Lvideo/like/hbs;->A5()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/m4j;->v:Ljava/lang/String;

    iput-object p2, v0, Lvideo/like/m4j;->u:Ljava/lang/String;

    new-instance p1, Lvideo/like/tvr$y;

    invoke-direct {p1, p0, p3}, Lvideo/like/tvr$y;-><init>(Lvideo/like/tvr;Lvideo/like/tma;)V

    iget-object p2, p0, Lvideo/like/tvr;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V
...

    return-void
...
.end method

.method public final y(BLvideo/like/o7b;)V
    .locals 3

    new-instance v0, Lvideo/like/nki;

    invoke-direct {v0}, Lvideo/like/nki;-><init>()V

    iget-object v1, p0, Lvideo/like/tvr;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/nki;->y:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/nki;->x:I

    iput-byte p1, v0, Lvideo/like/nki;->w:B

    invoke-virtual {v1}, Lvideo/like/hbs;->A5()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/nki;->v:Ljava/lang/String;

    new-instance p1, Lvideo/like/tvr$z;

    invoke-direct {p1, p0, p2}, Lvideo/like/tvr$z;-><init>(Lvideo/like/tvr;Lvideo/like/o7b;)V

    iget-object p2, p0, Lvideo/like/tvr;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
...
.end method
...
...
...
~~~

### smali_classes3/video/like/g3k$b.smali
~~~smali
.class final Lvideo/like/g3k$b;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/g3k;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/kp2;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/g3k;


# direct methods
.method constructor <init>(Lvideo/like/g3k;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/g3k$b;->this$0:Lvideo/like/g3k;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic onPush(Lvideo/like/k5b;)V
    .locals 0

    check-cast p1, Lvideo/like/kp2;

    invoke-virtual {p0, p1}, Lvideo/like/g3k$b;->onPush(Lvideo/like/kp2;)V

    return-void
.end method

.method public onPush(Lvideo/like/kp2;)V
...
~~~

### smali_classes3/video/like/pas$z.smali
~~~smali
    invoke-static {v0}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;

    move-result-object v0

    iget-object v4, v3, Lvideo/like/pas;->a:Lvideo/like/cas;

    invoke-static {v4}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v5

    invoke-virtual {v5}, Lvideo/like/hbs;->D()I

    move-result v5

    const/4 v6, 0x1

    invoke-interface {v0, v5, v6}, Lvideo/like/via;->z(II)V

    const-string v0, "account_changed"

    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    const-string v0, "loginWithDeviceVerify onOpSuccess, accountChanged="

    invoke-static {v0, v1, p1}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz p1, :cond_0

    invoke-static {v4}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object p1

    invoke-interface {p1}, Lvideo/like/asa;->disconnect()V

    :cond_0
    invoke-static {v4}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object p1

    new-instance v0, Lvideo/like/pas$z$z;

    invoke-direct {v0, p0}, Lvideo/like/pas$z$z;-><init>(Lvideo/like/pas$z;)V

    iget-object v1, v3, Lvideo/like/pas;->y:Ljava/lang/String;

    invoke-interface {p1, v1, v0}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V

    iget-object p1, v3, Lvideo/like/pas;->u:Lvideo/like/zua;

    const/4 v0, 0x0

    invoke-static {v2, v0, p1, v4, v6}, Lvideo/like/cas;->L0(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V

    goto :goto_0

    :cond_1
    const-string v4, "result_data"

    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "loginWithDeviceVerify onOpFailed:"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, ", data="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
...

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
...

    move-result-object v4

...
    invoke-static {v1, v4}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, v3, Lvideo/like/pas;->y:Ljava/lang/String;

    invoke-static {v0, v1}, Lvideo/like/lme;->d(ILjava/lang/String;)V

    iget-object v1, v3, Lvideo/like/pas;->a:Lvideo/like/cas;

    iget-object v3, v3, Lvideo/like/pas;->u:Lvideo/like/zua;

...
~~~

### smali_classes3/video/like/jm0.smali
~~~smali
.class public final Lvideo/like/jm0;
.super Lvideo/like/mba$z;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvideo/like/jm0$r;
    }
.end annotation


# static fields
.field public static final synthetic b:I


# instance fields
.field private u:Lvideo/like/dqa;

.field private v:Lvideo/like/ira;

.field private w:Lvideo/like/e5b;

.field private x:Lvideo/like/vfa;

.field private y:Lvideo/like/hbs;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/ira;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/mba$z;-><init>()V

    iput-object p1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/jm0;->x:Lvideo/like/vfa;

    iput-object p4, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    iput-object p5, p0, Lvideo/like/jm0;->v:Lvideo/like/ira;

    new-instance p1, Lvideo/like/nm0;

    invoke-direct {p1, p0}, Lvideo/like/nm0;-><init>(Lvideo/like/jm0;)V

    invoke-interface {p4, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/pm0;

    invoke-direct {p1, p0}, Lvideo/like/pm0;-><init>(Lvideo/like/jm0;)V

    invoke-interface {p4, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method public static B(Lvideo/like/gti;Lvideo/like/vla;)V
    .locals 3

...
    if-eqz p1, :cond_1

...
    iget-object v0, p0, Lvideo/like/gti;->x:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    :try_start_0
    iget v0, p0, Lvideo/like/gti;->v:I
...

    iget v1, p0, Lvideo/like/gti;->y:I

    iget-object v2, p0, Lvideo/like/gti;->x:Ljava/lang/String;

    iget p0, p0, Lvideo/like/gti;->w:I

    invoke-interface {p1, v0, v1, p0, v2}, Lvideo/like/vla;->mg(IIILjava/lang/String;)V

    goto :goto_0

...
    :cond_0
    iget p0, p0, Lvideo/like/gti;->v:I
...

    invoke-interface {p1, p0}, Lvideo/like/vla;->g1(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
...
    :cond_1
    :goto_0
    return-void
.end method

.method public static C(Landroid/content/Context;)Z
...

    if-eqz p2, :cond_1

    iget p0, p1, Lvideo/like/luj;->z:I

    const/16 p1, 0xc8

    if-ne p0, p1, :cond_0

    :try_start_0
    invoke-interface {p2}, Lvideo/like/o7b;->w()V

    goto :goto_0

    :cond_0
    invoke-interface {p2, p0}, Lvideo/like/o7b;->onOpFailed(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method static f(Lvideo/like/jm0;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lvideo/like/um0;)V
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;

    if-eqz v1, :cond_0

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v3

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iget-object v6, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;

    move-object/from16 v4, p1

    move-object/from16 v7, p11

    move-object/from16 v8, p2

    move/from16 v9, p3

    move/from16 v10, p4

    move/from16 v11, p5

    move-object/from16 v12, p6

    move-object/from16 v13, p7

    move-object/from16 v14, p8

    move-object/from16 v15, p9

    move-object/from16 v16, p10
...

    invoke-interface/range {v3 .. v16}, Lvideo/like/zva;->b(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvideo/like/xtd;

    move-result-object v0

    invoke-interface {v1, v0}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z

    :cond_0
    return-void
.end method

.method static h(Lvideo/like/jm0;[B[B[B[BLjava/util/HashMap;Lvideo/like/o7b;)V
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lvideo/like/kuj;

    invoke-direct {v0}, Lvideo/like/kuj;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

...
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/kuj;->z:I

    const/4 v1, 0x0

    if-nez p2, :cond_0

    move-object p1, v1

    goto :goto_0

    :cond_0
    new-instance v2, Ljava/lang/String;

    invoke-direct {v2, p2}, Ljava/lang/String;-><init>([B)V

    invoke-static {v2, p1}, Lm/x/common/utils/Utils;->a(Ljava/lang/String;[B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B
...

    move-result-object p1

    :goto_0
...

    invoke-static {p1, p3}, Lm/x/common/utils/Utils;->a(Ljava/lang/String;[B)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object v1

    :goto_1
    iput-object v1, v0, Lvideo/like/kuj;->w:[B

    iput-object p3, v0, Lvideo/like/kuj;->v:[B

    invoke-static {}, Lsg/bigo/live/storage/x;->z()Lsg/bigo/live/uid/Uid;

    move-result-object p1

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->longValue()J

    move-result-wide p1

    iput-wide p1, v0, Lvideo/like/kuj;->u:J

    iput-object p5, v0, Lvideo/like/kuj;->b:Ljava/util/HashMap;

    new-instance p1, Lvideo/like/qm0;

    invoke-direct {p1, p0, p6}, Lvideo/like/qm0;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p0, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p0, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method static v(Lvideo/like/jm0;Lvideo/like/c3j;Lvideo/like/o7b;)V
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-short v0, p1, Lvideo/like/c3j;->w:S

    const/16 v1, 0xc8

    if-eq v0, v1, :cond_1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_2

    iget-object p0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;

    move-result-object v1

    iget-object v2, p1, Lvideo/like/c3j;->v:[B

    iput-object v2, v1, Lcom/yy/sdk/config/SDKUserData;->token:[B

    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;
...

    move-result-object p0
...

    invoke-virtual {p0}, Lcom/yy/sdk/config/SDKUserData;->save()V

    :cond_2
    if-eqz p2, :cond_4

    if-eqz v0, :cond_3

    :try_start_0
    invoke-interface {p2}, Lvideo/like/o7b;->w()V

    goto :goto_2

    :cond_3
    iget-short p0, p1, Lvideo/like/c3j;->w:S

    invoke-interface {p2, p0}, Lvideo/like/o7b;->onOpFailed(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_4
    :goto_2
    return-void
.end method

.method static bridge synthetic x(Lvideo/like/jm0;)Lvideo/like/ira;
    .locals 0

    iget-object p0, p0, Lvideo/like/jm0;->v:Lvideo/like/ira;

    return-object p0
.end method

.method static bridge synthetic y(Lvideo/like/jm0;)Lvideo/like/hbs;
    .locals 0

    iget-object p0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    return-object p0
.end method


# virtual methods
.method public final A(Lvideo/like/vla;)V
    .locals 2

    new-instance v0, Lvideo/like/w4j;

    invoke-direct {v0}, Lvideo/like/w4j;-><init>()V

    invoke-static {}, Lvideo/like/s1l;->v()Lvideo/like/s1l;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/s1l;->u()I

    move-result v1

    iput v1, v0, Lvideo/like/w4j;->z:I

    const-string v1, "s1ci8dn5zv9ikt3sln0yjzh9594rkxg0"

    iput-object v1, v0, Lvideo/like/w4j;->y:Ljava/lang/String;

    new-instance v1, Lvideo/like/jm0$e;

    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$e;-><init>(Lvideo/like/jm0;Lvideo/like/vla;)V

    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

...
    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
...
.end method

.method public final B6(IILjava/lang/String;[I[Ljava/lang/String;Lvideo/like/o7b;)V
    .locals 3

    new-instance v0, Lvideo/like/c9j;

    invoke-direct {v0}, Lvideo/like/c9j;-><init>()V

    iput p1, v0, Lvideo/like/c9j;->d:I

    iput p2, v0, Lvideo/like/c9j;->f:I

    iput-object p3, v0, Lvideo/like/c9j;->g:Ljava/lang/String;

    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/c9j;->i:I

    if-eqz p4, :cond_0

    if-eqz p5, :cond_0

    array-length p1, p4

    array-length p2, p5

    if-ne p1, p2, :cond_0

    const/4 p1, 0x0

    :goto_0
    array-length p2, p4

    if-ge p1, p2, :cond_0

...
    iget-object p2, v0, Lvideo/like/c9j;->h:Ljava/util/ArrayList;

...
    new-instance p3, Lvideo/like/mtb;

    aget v1, p4, p1

    aget-object v2, p5, p1

    invoke-direct {p3, v1, v2}, Lvideo/like/mtb;-><init>(ILjava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lvideo/like/jm0$f;

    invoke-direct {p1, p0, p6}, Lvideo/like/jm0$f;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final D6(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lvideo/like/o7b;)V
    .locals 2

    new-instance v0, Lvideo/like/jpj;

    invoke-direct {v0}, Lvideo/like/jpj;-><init>()V

    sget-object v1, Lm/x/common/utils/Utils;->f:Ljava/util/HashSet;

    iput p1, v0, Lvideo/like/jpj;->g:I

    iput p2, v0, Lvideo/like/jpj;->h:I

    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x30

    iput p2, v0, Lvideo/like/jpj;->c:I

    iput-object p3, v0, Lvideo/like/jpj;->i:Ljava/lang/String;

    iput-object p4, v0, Lvideo/like/jpj;->j:Ljava/lang/String;

    invoke-virtual {p1}, Lvideo/like/hbs;->F1()I

    move-result p1

    iput p1, v0, Lvideo/like/jpj;->l:I

    iput-object p5, v0, Lvideo/like/jpj;->m:Ljava/lang/String;

    iput p6, v0, Lvideo/like/jpj;->f:I

    iput-object p7, v0, Lvideo/like/jpj;->n:Ljava/lang/String;

    iget-object p1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;
...

    invoke-static {p1}, Lvideo/like/q95;->d(Landroid/content/Context;)Ljava/lang/String;
...

    move-result-object p1

    iput-object p1, v0, Lvideo/like/jpj;->k:Ljava/lang/String;

    new-instance p1, Lvideo/like/jm0$x;

    invoke-direct {p1, p0, p8}, Lvideo/like/jm0$x;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final H(Ljava/lang/String;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "AppUMgr:mailUpdatePassword email="

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "yysdk-app"

    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0

    const/16 v1, 0xf

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lvideo/like/rm0;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

...
    iget-object v2, p0, Lvideo/like/jm0;->v:Lvideo/like/ira;

...
    const/4 v3, 0x1

    invoke-static {v2, v0, p1, v3, v1}, Lvideo/like/cas;->e1(Lvideo/like/ira;Ljava/lang/String;Ljava/lang/String;BLvideo/like/fda;)V

    return-void
.end method

.method public final Ha(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lvideo/like/o7b;)V
    .locals 1

    new-instance v0, Lvideo/like/cqj;

    invoke-direct {v0}, Lvideo/like/cqj;-><init>()V

    iput p1, v0, Lvideo/like/cqj;->g:I

    iput p2, v0, Lvideo/like/cqj;->h:I

    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x30

    iput p2, v0, Lvideo/like/cqj;->c:I

    iput-object p3, v0, Lvideo/like/cqj;->i:Ljava/lang/String;

    iput-object p4, v0, Lvideo/like/cqj;->j:Ljava/lang/String;

    invoke-virtual {p1}, Lvideo/like/hbs;->F1()I

    move-result p1

    iput p1, v0, Lvideo/like/cqj;->l:I

    iput-object p5, v0, Lvideo/like/cqj;->m:Ljava/lang/String;

    iput p6, v0, Lvideo/like/cqj;->f:I

    iput-object p7, v0, Lvideo/like/cqj;->n:Ljava/lang/String;

    iget-object p1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;
...

    invoke-static {p1}, Lvideo/like/q95;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1
...

    iput-object p1, v0, Lvideo/like/cqj;->k:Ljava/lang/String;

    new-instance p1, Lvideo/like/jm0$w;

    invoke-direct {p1, p0, p8}, Lvideo/like/jm0$w;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final J([Ljava/lang/String;Lvideo/like/oba;)V
    .locals 5

    if-eqz p1, :cond_2

    array-length v0, p1

    if-gtz v0, :cond_0

    goto :goto_1

    :cond_0
    new-instance v0, Lvideo/like/a5j;

    invoke-direct {v0}, Lvideo/like/a5j;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/a5j;->c:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    array-length v2, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_1

    aget-object v4, p1, v3

    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z
...

    add-int/lit8 v3, v3, 0x1
...

    goto :goto_0

    :cond_1
    iput-object v1, v0, Lvideo/like/a5j;->f:Ljava/util/ArrayList;

    new-instance p1, Lvideo/like/jm0$h;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$h;-><init>(Lvideo/like/jm0;Lvideo/like/oba;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object v1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {v1, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public final K(Ljava/lang/String;Lvideo/like/kba;)V
    .locals 2

    new-instance v0, Lvideo/like/euj;

    invoke-direct {v0}, Lvideo/like/euj;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/euj;->z:I

    iput-object p1, v0, Lvideo/like/euj;->x:Ljava/lang/String;

    const/4 p1, 0x0

    iput p1, v0, Lvideo/like/euj;->w:I

    new-instance p1, Lvideo/like/jm0$r;

    invoke-direct {p1}, Ljava/lang/Object;-><init>()V

    new-instance v1, Lvideo/like/lba;

    invoke-direct {v1, p2}, Lvideo/like/lba;-><init>(Lvideo/like/kba;)V

    iput-object v1, p1, Lvideo/like/jm0$r;->z:Lvideo/like/lba;

    new-instance p2, Lvideo/like/jm0$q;

    invoke-direct {p2, p0, p1}, Lvideo/like/jm0$q;-><init>(Lvideo/like/jm0;Lvideo/like/jm0$r;)V

    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;
...

    invoke-interface {p1, v0, p2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V
...

    return-void
.end method

.method public final K6(Ljava/lang/String;Lvideo/like/lwa;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/ahi;

    invoke-direct {v0}, Lvideo/like/ahi;-><init>()V

    invoke-virtual {v0, p1}, Lvideo/like/ahi;->a(Ljava/lang/String;)V

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-interface {p1}, Lvideo/like/zva;->b1()Lvideo/like/t13;

    move-result-object v1

    invoke-virtual {v0, v1}, Lvideo/like/ahi;->x(Lvideo/like/t13;)V

    invoke-interface {p1}, Lvideo/like/zva;->y()I

    move-result p1

    invoke-virtual {v0, p1}, Lvideo/like/ahi;->u(I)V

    :cond_0
    new-instance p1, Lvideo/like/jm0$b;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$b;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;
...

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V
...

    return-void
.end method

.method public final M(Lvideo/like/dqa;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/jm0;->u:Lvideo/like/dqa;

    return-void
.end method

.method public final P3([ILjava/util/ArrayList;Lvideo/like/lwa;)V
    .locals 4

    new-instance v0, Lvideo/like/g5j;

    invoke-direct {v0}, Lvideo/like/g5j;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/g5j;->c:I

    iput-object p2, v0, Lvideo/like/g5j;->g:Ljava/util/List;

    array-length p2, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p2, :cond_0

    iget-object v2, v0, Lvideo/like/g5j;->f:Ljava/util/ArrayList;

    aget v3, p1, v1

    invoke-static {v3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

...
    move-result-object v3

...
    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lvideo/like/lm0;

    invoke-direct {p1, p0, p3}, Lvideo/like/lm0;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final Qb([ILvideo/like/lwa;)V
    .locals 5

    new-instance v0, Lvideo/like/w5j;

    invoke-direct {v0}, Lvideo/like/w5j;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/w5j;->c:I

    iget-object v1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;

    invoke-static {v1}, Lm/x/common/utils/Utils;->m(Landroid/content/Context;)Ljava/util/Locale;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/Locale;->toString()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/w5j;->f:Ljava/lang/String;

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget v3, p1, v2

    iget-object v4, v0, Lvideo/like/w5j;->g:Ljava/util/ArrayList;

...
    invoke-static {v3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

...
    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lvideo/like/jm0$v;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$v;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final S6(Lcom/yy/sdk/protocol/userinfo/AppUserInfoMap;)V
    .locals 16

    move-object/from16 v1, p0

    iget-object v0, v1, Lvideo/like/jm0;->z:Landroid/content/Context;

    invoke-static {v0}, Lvideo/like/mm4;->z(Landroid/content/Context;)Lvideo/like/koa;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-object/from16 v0, p1

    iget-object v2, v0, Lcom/yy/sdk/protocol/userinfo/AppUserInfoMap;->infos:Ljava/util/HashMap;

    iget-object v0, v1, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v0}, Lvideo/like/hbs;->y()Lcom/yy/sdk/config/AppUserData;

    move-result-object v3

    const-string v0, "telphone"

    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    const-wide/16 v5, 0x0

    if-nez v4, :cond_0
...

    :try_start_0
...
    invoke-virtual {v3}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final V6(ILjava/util/HashMap;Lvideo/like/o7b;)V
    .locals 2

    new-instance v0, Lvideo/like/cji;

    invoke-direct {v0}, Lvideo/like/cji;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/cji;->c:I

    int-to-byte p1, p1

    iput-byte p1, v0, Lvideo/like/cji;->f:B

    iput-object p2, v0, Lvideo/like/cji;->g:Ljava/util/HashMap;

    new-instance p1, Lvideo/like/km0;

    invoke-direct {p1, p0, p3}, Lvideo/like/km0;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final aa(I)V
    .locals 1

    iget-object v0, p0, Lvideo/like/jm0;->z:Landroid/content/Context;

    invoke-static {v0}, Lvideo/like/mm4;->z(Landroid/content/Context;)Lvideo/like/koa;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v0}, Lvideo/like/hbs;->y()Lcom/yy/sdk/config/AppUserData;

    move-result-object v0

    iput p1, v0, Lcom/yy/sdk/config/AppUserData;->superFollowStatus:I

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final c3(JIBBLvideo/like/pdb;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lvideo/like/jm0;->C(Landroid/content/Context;)Z

...
    move-result v0

...
    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x30

    iput p2, v1, Lvideo/like/ouj;->y:I

    iput p3, v1, Lvideo/like/ouj;->v:I

    iput-byte p4, v1, Lvideo/like/ouj;->u:B

    iput-byte p5, v1, Lvideo/like/ouj;->c:B

    invoke-virtual {p1}, Lvideo/like/hbs;->A5()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lvideo/like/ouj;->d:Ljava/lang/String;

    invoke-static {}, Lvideo/like/y1l;->z()Ljava/util/HashMap;

    move-result-object p1

    iput-object p1, v1, Lvideo/like/ouj;->f:Ljava/util/HashMap;

    new-instance p1, Lvideo/like/jm0$u;

    invoke-direct {p1, p0, v0, p3, p6}, Lvideo/like/jm0$u;-><init>(Lvideo/like/jm0;ZILvideo/like/pdb;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v1, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final cd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BLvideo/like/o7b;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lvideo/like/jm0;->C(Landroid/content/Context;)Z

    move-result v3

    const/4 v0, 0x3

    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;

    move-result-object v0

    const-string v1, "email"

    invoke-virtual {v0, v1, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v0

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "canMonitor"

    invoke-virtual {v0, v2, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v0

...
    const-string v1, "pincode"

...

    invoke-interface {p3}, Lvideo/like/zva;->b1()Lvideo/like/t13;

    move-result-object p5

    invoke-virtual {v0, p5}, Lvideo/like/ohi;->x(Lvideo/like/t13;)V

    invoke-interface {p3}, Lvideo/like/zva;->y()I

    move-result p3

    invoke-virtual {v0, p3}, Lvideo/like/ohi;->u(I)V

    :cond_0
    new-instance p3, Lvideo/like/jm0$a;

    move-object v1, p3

    move-object v2, p0

    move-object v4, p1

    move-object v5, p2

    move-object v6, p4

    move-object v7, p6

    invoke-direct/range {v1 .. v7}, Lvideo/like/jm0$a;-><init>(Lvideo/like/jm0;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/o7b;)V

    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p1, v0, p3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final i(Ljava/lang/String;Lvideo/like/o7b;)V
    .locals 2

    new-instance v0, Lvideo/like/eji;

    invoke-direct {v0}, Lvideo/like/eji;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/eji;->c:I

    const/4 v1, 0x1

    iput-short v1, v0, Lvideo/like/eji;->d:S

    iput-object p1, v0, Lvideo/like/eji;->f:Ljava/lang/String;

    const/4 p1, 0x0

    iput-object p1, v0, Lvideo/like/eji;->g:Ljava/lang/String;

    new-instance p1, Lvideo/like/jm0$z;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$z;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final id(Lvideo/like/o7b;)V
    .locals 3
...

    new-instance v0, Lvideo/like/b3j;
...

    invoke-direct {v0}, Lvideo/like/b3j;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/b3j;->x:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/b3j;->z:I

    invoke-virtual {v1}, Lvideo/like/hbs;->A5()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/b3j;->w:Ljava/lang/String;

    new-instance v1, Lvideo/like/jm0$o;

    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$o;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

...
.method public final jg(IBJLvideo/like/dma;)V
    .locals 2
...

    new-instance v0, Lvideo/like/mvi;

    invoke-direct {v0}, Lvideo/like/mvi;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/mvi;->c:I

    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/mvi;->f:Lsg/bigo/live/uid/Uid;

    iput-byte p2, v0, Lvideo/like/mvi;->g:B

    iput-wide p3, v0, Lvideo/like/mvi;->h:J

    new-instance p1, Lvideo/like/jm0$g;

    invoke-direct {p1, p0, p5}, Lvideo/like/jm0$g;-><init>(Lvideo/like/jm0;Lvideo/like/dma;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final k(ILvideo/like/s7b;)V
    .locals 2
...

    new-instance v0, Lvideo/like/zki;
...

    invoke-direct {v0}, Lvideo/like/zki;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/zki;->c:I

    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/zki;->d:Lsg/bigo/live/uid/Uid;

    new-instance p1, Lvideo/like/jm0$l;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$l;-><init>(Lvideo/like/jm0;Lvideo/like/s7b;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final l(Lvideo/like/kba;)V
    .locals 3

    new-instance v0, Lvideo/like/ati;

    invoke-direct {v0}, Lvideo/like/ati;-><init>()V
...

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;
...

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/ati;->c:I

    iget-object v1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;

    invoke-static {v1}, Lm/x/common/utils/Utils;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lvideo/like/ati;->f:Ljava/lang/String;

    invoke-static {v1}, Lm/x/common/utils/Utils;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/ati;->g:Ljava/lang/String;

    new-instance v1, Lvideo/like/jm0$r;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    new-instance v2, Lvideo/like/lba;

    invoke-direct {v2, p1}, Lvideo/like/lba;-><init>(Lvideo/like/kba;)V

    iput-object v2, v1, Lvideo/like/jm0$r;->z:Lvideo/like/lba;
...

    new-instance p1, Lvideo/like/jm0$i;
...

    invoke-direct {p1, p0, v1}, Lvideo/like/jm0$i;-><init>(Lvideo/like/jm0;Lvideo/like/jm0$r;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    iget-object v2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {v2, v0, p1, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final l9(Ljava/lang/String;[BB[B[BIBILjava/util/HashMap;Lvideo/like/o7b;)V
    .locals 21

    move-object/from16 v14, p0

    move-object/from16 v0, p1

    move-object/from16 v3, p2

    iget-object v1, v14, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->l7()Ljava/lang/String;

    move-result-object v2

    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    const-string v5, ""

    const-wide/16 v6, 0x0

    if-nez v4, :cond_1

    const-string v2, "+"

    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_0

    const/4 v2, 0x1

    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0
...

    :cond_0
...
    new-instance v20, Lvideo/like/tm0;

    move-object/from16 v0, v20

    move-object/from16 v1, p0

    move-object/from16 v2, v18

    move-object/from16 v3, p2

    move-wide/from16 v4, v16

    move-object/from16 v6, p5

    move/from16 v7, p3

    move/from16 v8, p6

    move/from16 v9, p7

    move/from16 v10, p8

    move-object/from16 v11, p9

    move-object/from16 v12, p10

    move-object/from16 v13, p4

    invoke-direct/range {v0 .. v13}, Lvideo/like/tm0;-><init>(Lvideo/like/jm0;Ljava/lang/String;[BJ[BBIBILjava/util/HashMap;Lvideo/like/o7b;[B)V

    iget-object v0, v14, Lvideo/like/jm0;->v:Lvideo/like/ira;

    const/4 v1, 0x1

    move-object/from16 p1, v0

    move-object/from16 p2, v18

    move-object/from16 p3, v15

    move/from16 p4, v19

    move-wide/from16 p5, v16

    move/from16 p7, v1

    move-object/from16 p8, v20

    invoke-interface/range {p1 .. p8}, Lvideo/like/ira;->R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z

    return-void
.end method

.method public final md(BIJLvideo/like/nma;ZZ)V
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    move-object v8, p0

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lvideo/like/jm0;->C(Landroid/content/Context;)Z

    move-result v6

    const/4 v0, 0x2

    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;

...
    move-result-object v1

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v2

    const-string v3, "business"

    invoke-virtual {v1, v3, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v1

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v3, "pincodetype"

...
    iput-object v0, v9, Lvideo/like/muj;->h:Ljava/util/HashMap;

    sget-object v0, Lcom/yy/sdk/module/userinfo/SecurityPacketEncodeType;->TYPE_BASE64:Lcom/yy/sdk/module/userinfo/SecurityPacketEncodeType;

    invoke-virtual {v0}, Lcom/yy/sdk/module/userinfo/SecurityPacketEncodeType;->getValue()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    iput-object v0, v9, Lvideo/like/muj;->i:Ljava/lang/String;

    new-instance v10, Lvideo/like/mm0;

    move-object v0, v10

    move-object v1, p0

    move-object/from16 v2, p5

    move-wide v3, p3

    move v5, p1

    move v7, p2

    invoke-direct/range {v0 .. v7}, Lvideo/like/mm0;-><init>(Lvideo/like/jm0;Lvideo/like/nma;JBZI)V

    iget-object v0, v8, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    move/from16 v1, p6

    invoke-interface {v0, v9, v10, v1}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V

    return-void
.end method

.method public final o(Lvideo/like/vla;)V
    .locals 2

    new-instance v0, Lvideo/like/eti;

    invoke-direct {v0}, Lvideo/like/eti;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/eti;->z:I

    new-instance v1, Lvideo/like/jm0$c;

    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$c;-><init>(Lvideo/like/jm0;Lvideo/like/vla;)V

    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final p([ILvideo/like/lwa;)V
    .locals 6

    new-instance v0, Lvideo/like/aki;

    invoke-direct {v0}, Lvideo/like/aki;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
...

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/aki;->z:I
...

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget v3, p1, v2

    iget-object v4, v0, Lvideo/like/aki;->x:Ljava/util/ArrayList;

    const/4 v5, 0x1

    invoke-static {v3, v4, v2, v5}, Lvideo/like/tx7;->y(ILjava/util/ArrayList;II)I

    move-result v2

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Lvideo/like/aki;->toString()Ljava/lang/String;

    new-instance p1, Lvideo/like/jm0$k;
...

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$k;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V
...

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final q(Ljava/util/ArrayList;BJLvideo/like/gma;)V
    .locals 2

    new-instance v0, Lvideo/like/yvi;

    invoke-direct {v0}, Lvideo/like/yvi;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/yvi;->c:I

    iput-object p1, v0, Lvideo/like/yvi;->h:Ljava/util/ArrayList;

    iput-byte p2, v0, Lvideo/like/yvi;->f:B

    iput-wide p3, v0, Lvideo/like/yvi;->g:J

    new-instance p1, Lvideo/like/om0;

    invoke-direct {p1, p0, p5}, Lvideo/like/om0;-><init>(Lvideo/like/jm0;Lvideo/like/gma;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final r3(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/jm0;->z:Landroid/content/Context;

    invoke-static {v0}, Lvideo/like/mm4;->z(Landroid/content/Context;)Lvideo/like/koa;
...

    move-result-object v0
...

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-object v0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v0}, Lvideo/like/hbs;->y()Lcom/yy/sdk/config/AppUserData;

    move-result-object v0

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->videoProducerLevel:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final r5([Ljava/lang/String;[Ljava/lang/String;BLjava/lang/String;Lvideo/like/o7b;)V
    .locals 5

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

...
    aget-object v3, p1, v2

...

    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lvideo/like/dpj;

    invoke-direct {p1}, Lvideo/like/dpj;-><init>()V

    iget-object p2, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x30

    iput p2, p1, Lvideo/like/dpj;->c:I

    iput-object v0, p1, Lvideo/like/dpj;->h:Ljava/util/HashMap;

    iput-byte p3, p1, Lvideo/like/dpj;->f:B

    iput-object p4, p1, Lvideo/like/dpj;->g:Ljava/lang/String;

    new-instance p2, Lvideo/like/jm0$y;

    invoke-direct {p2, p0, p5}, Lvideo/like/jm0$y;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    const/4 p4, 0x1

    invoke-interface {p3, p1, p2, p4}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V

    return-void
.end method

.method public final re(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lvideo/like/o7b;)V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    move-object/from16 v12, p1

    const-string v0, "AppUMgr:mailUpdatePassword pincode="

    const-string v1, ", type="

    const-string v2, ", updateScene="

    move/from16 v8, p3

    invoke-static {v8, v0, v12, v1, v2}, Lvideo/like/jq;->z(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    move/from16 v9, p4

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", clientInfoExt:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual/range {p8 .. p8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

...
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

...
    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V

    new-instance v14, Lvideo/like/wm0;

    move-object v0, v14

    move-object v1, p0

    move-object/from16 v3, p6

    move-object/from16 v4, p7

    move-object v5, v13

    move-object/from16 v6, p1

    move/from16 v7, p2

    move-object/from16 v10, p8

    move-object/from16 v11, p9

    invoke-direct/range {v0 .. v11}, Lvideo/like/wm0;-><init>(Lvideo/like/jm0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/HashMap;Lvideo/like/o7b;)V

    move-object v0, p0

    iget-object v1, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;

    const/4 v2, 0x1

    invoke-static {v1, v13, v12, v2, v14}, Lvideo/like/cas;->e1(Lvideo/like/ira;Ljava/lang/String;Ljava/lang/String;BLvideo/like/fda;)V

    return-void
.end method

.method public final s(Lvideo/like/dqa;)V
    .locals 3

    new-instance v0, Lvideo/like/g0j;

    invoke-direct {v0}, Lvideo/like/g0j;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/g0j;->c:I

    new-instance v1, Lvideo/like/jm0$j;

    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$j;-><init>(Lvideo/like/jm0;Lvideo/like/dqa;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p1

    iget-object v2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {v2, v0, v1, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final t(Ljava/lang/String;Ljava/lang/String;Lvideo/like/lwa;)V
    .locals 15
...

    move-object v0, p0

    move-object/from16 v1, p1
...

    iget-object v2, v0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v2}, Lvideo/like/hbs;->l7()Ljava/lang/String;

    move-result-object v3

    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    const-wide/16 v5, 0x0

    if-nez v4, :cond_1

    const-string v3, "+"

    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    const/4 v3, 0x1

    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v1

    :cond_0
    :goto_0
    move-object v9, v1
...

    goto :goto_1
...

    move-result-wide v5
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-wide v11, v5

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    const/16 v3, 0xf

    invoke-virtual {v1, v3}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v2}, Lvideo/like/hbs;->D()I

    move-result v10

    new-instance v14, Lvideo/like/jm0$p;

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    invoke-direct {v14, v8, v1, v2}, Lvideo/like/jm0$p;-><init>(Ljava/lang/String;Ljava/lang/String;Lvideo/like/lwa;)V

    iget-object v7, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;

    const/4 v13, 0x1

    invoke-interface/range {v7 .. v14}, Lvideo/like/ira;->R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z

    return-void
.end method

.method public final u3(Ljava/lang/String;Ljava/lang/String;Lvideo/like/vla;)V
    .locals 2

    new-instance v0, Lvideo/like/fti;

    invoke-direct {v0}, Lvideo/like/fti;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/eti;->z:I

    iput-object p1, v0, Lvideo/like/fti;->x:Ljava/lang/String;

    iput-object p2, v0, Lvideo/like/fti;->w:Ljava/lang/String;

    new-instance p1, Lvideo/like/jm0$d;

    invoke-direct {p1, p0, p3}, Lvideo/like/jm0$d;-><init>(Lvideo/like/jm0;Lvideo/like/vla;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final va([Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;ZLvideo/like/o7b;)V
    .locals 7

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V
...

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V
...

    array-length v2, p1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    aget-object v5, p1, v4

    aget-object v6, p2, v4

    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    array-length p1, p3

    :goto_1
    if-ge v3, p1, :cond_1

    aget-object p2, p3, v3

...
    aget-object v2, p4, v3

...
    invoke-virtual {v1, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    new-instance p1, Lvideo/like/iji;

    invoke-direct {p1}, Lvideo/like/iji;-><init>()V

    iget-object p2, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p2, 0x30

    iput p2, p1, Lvideo/like/iji;->c:I

    iput-object v0, p1, Lvideo/like/iji;->f:Ljava/util/HashMap;

    iput-object v1, p1, Lvideo/like/iji;->h:Ljava/util/HashMap;

    iput-byte p5, p1, Lvideo/like/iji;->g:B

    new-instance p2, Lvideo/like/xm0;

    invoke-direct {p2, p0, p6}, Lvideo/like/xm0;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    const/4 p4, 0x1

    invoke-interface {p3, p1, p2, p4}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V

    return-void
.end method

.method public final xd([Ljava/lang/String;Lvideo/like/lwa;I)V
    .locals 5

    new-instance v0, Lvideo/like/k5j;

    invoke-direct {v0}, Lvideo/like/k5j;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/k5j;->c:I

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/k5j;->f:Ljava/util/List;

    int-to-long v1, p3

    const-wide/16 v3, 0x0

    cmp-long p1, v1, v3

    if-eqz p1, :cond_0

    invoke-static {p3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/k5j;->g:Lsg/bigo/live/uid/Uid;

    :cond_0
...
    new-instance p1, Lvideo/like/jm0$n;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$n;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V

...
    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final yg(Ljava/util/Map;Lvideo/like/o7b;)V
    .locals 6

    new-instance v0, Lvideo/like/dmj;

    invoke-direct {v0}, Lvideo/like/dmj;-><init>()V

    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/dmj;->c:I

    const-string v1, "local_room_id"

    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    iput-object p1, v0, Lvideo/like/dmj;->f:Ljava/util/Map;

    const-wide/16 v2, 0x0

    if-eqz v1, :cond_0

    :try_start_0
    check-cast v1, Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v4

    iput-wide v4, v0, Lvideo/like/dmj;->g:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

...
    goto :goto_0

...
    :catch_0
    iput-wide v2, v0, Lvideo/like/dmj;->g:J

    goto :goto_0

    :cond_0
    iput-wide v2, v0, Lvideo/like/dmj;->g:J

    :goto_0
    new-instance p1, Lvideo/like/jm0$m;

    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$m;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V

    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/aas.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/aas;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/aae;

    iget-object v1, p0, Lvideo/like/aas;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/aae;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/vw7.smali
~~~smali
.class public final Lvideo/like/vw7;
.super Lvideo/like/yja$z;


# static fields
.field public static final synthetic w:I


# instance fields
.field private x:Lvideo/like/dqa;

.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/yja$z;-><init>()V

    iput-object p2, p0, Lvideo/like/vw7;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/vw7;->y:Lvideo/like/e5b;

    new-instance p1, Lvideo/like/tw7;

    invoke-direct {p1, p0}, Lvideo/like/tw7;-><init>(Lvideo/like/vw7;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method private static v(Ljava/util/ArrayList;IILvideo/like/pja;)V
    .locals 5

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    new-array v0, v0, [I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const/4 v2, 0x0

    :goto_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v3

    if-ge v2, v3, :cond_0
...

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lvideo/like/pri;
...

    iget-byte v4, v3, Lvideo/like/pri;->y:B

    aput v4, v0, v2

    iget-object v4, v3, Lvideo/like/pri;->x:Ljava/util/HashMap;

...
    invoke-static {v4}, Lvideo/like/fkq;->v(Ljava/util/Map;)Lsg/bigo/live/aidl/UserInfoStruct;

    move-result-object v4

    iget-object v3, v3, Lvideo/like/pri;->z:Lsg/bigo/live/uid/Uid;

...
    iget-object v1, p0, Lvideo/like/vw7;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/abj;->c:I

    iput p1, v0, Lvideo/like/abj;->f:I

    iput p2, v0, Lvideo/like/abj;->g:I

    iput p3, v0, Lvideo/like/abj;->h:I

    iput-byte p4, v0, Lvideo/like/abj;->i:B

    iput-object p5, v0, Lvideo/like/abj;->j:Ljava/util/ArrayList;

    new-instance p1, Lvideo/like/uw7;

    invoke-direct {p1, p0, p6}, Lvideo/like/uw7;-><init>(Lvideo/like/vw7;Lvideo/like/pja;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/vw7;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final le(ILjava/lang/String;Lvideo/like/dqa;I)V
    .locals 2

    new-instance v0, Lvideo/like/xli;

    invoke-direct {v0}, Lvideo/like/xli;-><init>()V

    iget-object v1, p0, Lvideo/like/vw7;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/xli;->c:I

    iput p1, v0, Lvideo/like/xli;->f:I

    iput-object p2, v0, Lvideo/like/xli;->g:Ljava/lang/String;

    iput p4, v0, Lvideo/like/xli;->h:I

    new-instance p1, Lvideo/like/vw7$z;

    invoke-direct {p1, p0, p3}, Lvideo/like/vw7$z;-><init>(Lvideo/like/vw7;Lvideo/like/dqa;)V

    iget-object p2, p0, Lvideo/like/vw7;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final x5(Lvideo/like/dqa;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/vw7;->x:Lvideo/like/dqa;

    return-void
...
.end method
...
...
...
~~~

### smali_classes3/video/like/x9s.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/x9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/bfp;

    iget-object v1, p0, Lvideo/like/x9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/bfp;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/z9s.smali
~~~smali
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/z9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 5

    new-instance v0, Lsg/bigo/live/manager/setting/v;

    iget-object v1, p0, Lvideo/like/z9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->A(Lvideo/like/cas;)Lvideo/like/pl3;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v4

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v4, v1}, Lsg/bigo/live/manager/setting/v;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/uas.smali
~~~smali
    invoke-virtual {p1, v2, v3}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result v2

    const-string v3, "salt"

    invoke-virtual {p1, v3}, Landroid/os/Bundle;->getByteArray(Ljava/lang/String;)[B

    move-result-object v3

    const-string v4, "like-biz"

    const/4 v5, 0x0

    iget-object v6, p0, Lvideo/like/uas;->u:Lvideo/like/cas;

    if-nez v2, :cond_4

    new-instance p1, Ljava/lang/String;

    invoke-direct {p1, v3}, Ljava/lang/String;-><init>([B)V

    const-string v0, "YYClient doLogin with SECURITY_VERIFY_PAY_PWD getPayPasswordSalt Succeed salt="

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v4, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v6}, Lvideo/like/cas;->B(Lvideo/like/cas;)Lvideo/like/ira;

    move-result-object v7

    sget-object p1, Lm/x/common/utils/Utils;->f:Ljava/util/HashSet;

    iget-object p1, p0, Lvideo/like/uas;->x:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "Utils"

    const-string v2, ""

    if-nez v0, :cond_3

    if-nez v3, :cond_0

    goto/16 :goto_3

    :cond_0
    :try_start_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v4

    const/4 v6, 0x5

    if-lt v4, v6, :cond_2

    invoke-virtual {p1}, Ljava/lang/String;->length()I
...
    move-exception p1

    const-string v0, "encryptPayPassword Exception "

    invoke-static {p1, v0, v1}, Lvideo/like/eva;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V

    :goto_2
    move-object v10, v2

    goto :goto_4

    :cond_3
    :goto_3
    const-string p1, "encryptPayPassword params inValid"

    invoke-static {v1, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :goto_4
    new-instance v12, Lvideo/like/uas$z;

    invoke-direct {v12, p0}, Lvideo/like/uas$z;-><init>(Lvideo/like/uas;)V

    iget v9, p0, Lvideo/like/uas;->y:I

    iget-byte v11, p0, Lvideo/like/uas;->w:B

    iget-object v8, p0, Lvideo/like/uas;->z:Ljava/lang/String;

    invoke-interface/range {v7 .. v12}, Lvideo/like/ira;->a(Ljava/lang/String;ILjava/lang/String;BLvideo/like/fda;)Z

    goto :goto_6

    :cond_4
    const/16 v3, 0x1a5

    iget-object v7, p0, Lvideo/like/uas;->v:Lvideo/like/zua;

    iget-object v8, p0, Lvideo/like/uas;->z:Ljava/lang/String;

    if-ne v2, v3, :cond_5

    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    :try_start_3
    invoke-virtual {p1, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I

    move-result v9

    invoke-virtual {v3, v1, v9}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    invoke-virtual {p1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, v0, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    goto :goto_5

    :catch_2
    move-exception p1

    const-string v0, "YYClient login with SECURITY_VERIFY_PIN_CODE onOpFailed exception:"

    invoke-static {p1, v0, v4}, Lcom/facebook/appevents/q;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V

    :goto_5
    const-string p1, "YYClient with login SECURITY_VERIFY_PIN_CODE onOpFailed:"

    const-string v0, "data:"
...
~~~

### smali_classes3/video/like/gbs.smali
~~~smali
        "Landroid/os/IBinder;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/cas;


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/gbs;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 2

    new-instance v0, Lvideo/like/w5e;

    iget-object v1, p0, Lvideo/like/gbs;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object v1

    invoke-direct {v0, v1}, Lvideo/like/w5e;-><init>(Lvideo/like/asa;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/jnb.smali
~~~smali
.class public final Lvideo/like/jnb;
.super Lvideo/like/vpa$z;


# static fields
.field public static final synthetic w:I


# instance fields
.field private x:Landroid/os/RemoteCallbackList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/os/RemoteCallbackList<",
            "Lvideo/like/upa;",
            ">;"
        }
    .end annotation
.end field

.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 1

    invoke-direct {p0}, Lvideo/like/vpa$z;-><init>()V

    new-instance p1, Lvideo/like/gd6;

    invoke-direct {p1}, Lvideo/like/gd6;-><init>()V

    new-instance v0, Landroid/os/RemoteCallbackList;

    invoke-direct {v0}, Landroid/os/RemoteCallbackList;-><init>()V

    iput-object v0, p0, Lvideo/like/jnb;->x:Landroid/os/RemoteCallbackList;

    iput-object p2, p0, Lvideo/like/jnb;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/jnb;->y:Lvideo/like/e5b;

    invoke-static {}, Lvideo/like/th4;->w()Landroid/os/Handler;

    const p2, 0xf8f1d

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V

    return-void
.end method


# virtual methods
.method public final n9(ILvideo/like/upa;)V
    .locals 2

    new-instance v0, Lvideo/like/i5j;

    invoke-direct {v0}, Lvideo/like/i5j;-><init>()V

    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

...
    move-result-object p1

    iput-object p1, v0, Lvideo/like/i5j;->c:Lsg/bigo/live/uid/Uid;

    iget-object p1, p0, Lvideo/like/jnb;->z:Lvideo/like/hbs;

...
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/i5j;->d:I

    new-instance p1, Lvideo/like/jnb$z;

    invoke-direct {p1, p0, p2}, Lvideo/like/jnb$z;-><init>(Lvideo/like/jnb;Lvideo/like/upa;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2
...

    iget-object v1, p0, Lvideo/like/jnb;->y:Lvideo/like/e5b;

    invoke-interface {v1, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final x(Lvideo/like/upa;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/jnb;->x:Landroid/os/RemoteCallbackList;

    invoke-virtual {v0, p1}, Landroid/os/RemoteCallbackList;->unregister(Landroid/os/IInterface;)Z

    return-void
.end method

.method public final y(Lvideo/like/upa;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lvideo/like/jnb;->x:Landroid/os/RemoteCallbackList;

    invoke-virtual {v0, p1}, Landroid/os/RemoteCallbackList;->register(Landroid/os/IInterface;)Z

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/s9s.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/s9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 5

    new-instance v0, Lvideo/like/d5o;

    iget-object v1, p0, Lvideo/like/s9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->A(Lvideo/like/cas;)Lvideo/like/pl3;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object v4

    invoke-static {v1}, Lvideo/like/cas;->H(Lvideo/like/cas;)Lvideo/like/fbb;

    move-result-object v1

    invoke-direct {v0, v2, v3, v4, v1}, Lvideo/like/d5o;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/fbb;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/i2f.smali
~~~smali
.class public final Lvideo/like/i2f;
.super Lvideo/like/hua$z;


# static fields
.field public static final synthetic x:I


# instance fields
.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/hua$z;-><init>()V

    iput-object p2, p0, Lvideo/like/i2f;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    return-void
.end method


# virtual methods
.method public final J4(ILjava/lang/String;Lsg/bigo/live/uid/Uid;IJBLjava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/iab;)V
    .locals 10

    move-object v0, p0

    move-object/from16 v1, p10

    new-instance v2, Lvideo/like/f3j;

    invoke-direct {v2}, Lvideo/like/f3j;-><init>()V

    iget-object v3, v0, Lvideo/like/i2f;->z:Lvideo/like/hbs;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v3, 0x30

    iput v3, v2, Lvideo/like/f3j;->c:I

    move-object v3, p2

    iput-object v3, v2, Lvideo/like/f3j;->g:Ljava/lang/String;

    move v3, p1

...
    iput v3, v2, Lvideo/like/f3j;->f:I

    move-object v3, p3

    iput-object v3, v2, Lvideo/like/f3j;->h:Lsg/bigo/live/uid/Uid;

...
    move v3, p4

    iput v3, v2, Lvideo/like/f3j;->i:I

    new-instance v9, Lvideo/like/top;

    move-object v3, v9
...

    move-wide v4, p5

    move/from16 v6, p7

    move-object/from16 v7, p8

    move-object/from16 v8, p9

    invoke-direct/range {v3 .. v8}, Lvideo/like/top;-><init>(JBLjava/lang/String;Ljava/lang/String;)V

    iput-object v9, v2, Lvideo/like/f3j;->j:Lvideo/like/top;

    if-eqz v1, :cond_0

    iput-object v1, v2, Lvideo/like/f3j;->k:Ljava/util/Map;

    :cond_0
    new-instance v1, Lvideo/like/i2f$x;

    move-object/from16 v3, p11

    invoke-direct {v1, p0, v3}, Lvideo/like/i2f$x;-><init>(Lvideo/like/i2f;Lvideo/like/iab;)V

    iget-object v3, v0, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    invoke-interface {v3, v2, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Kg(Lsg/bigo/live/manager/share/OneKeyShareParam;Lvideo/like/e1b;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/udj;

    invoke-direct {v0}, Lvideo/like/udj;-><init>()V

    iget-object v1, p0, Lvideo/like/i2f;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/udj;->z:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/udj;->x:I

    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getNickName()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/udj;->w:Ljava/lang/String;

    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getPhotourl()Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/udj;->v:Ljava/lang/String;

...
    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getActor_uid()I

...
    iput-wide v1, v0, Lvideo/like/udj;->f:J

    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getShareMode()B

    move-result v1

    iput-byte v1, v0, Lvideo/like/udj;->g:B

    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getReserve()I

    move-result v1

    iput v1, v0, Lvideo/like/udj;->h:I

    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getYyuid()I

    move-result v1

    iput v1, v0, Lvideo/like/udj;->j:I

    invoke-virtual {p1}, Lsg/bigo/live/manager/share/OneKeyShareParam;->getRoomType()B

    move-result p1

    iput-byte p1, v0, Lvideo/like/udj;->k:B

    new-instance p1, Lvideo/like/i2f$y;

    invoke-direct {p1, p0, p2}, Lvideo/like/i2f$y;-><init>(Lvideo/like/i2f;Lvideo/like/e1b;)V

    iget-object p2, p0, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Nd([ILvideo/like/e1b;)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/tli;

    invoke-direct {v0}, Lvideo/like/tli;-><init>()V

    iget-object v1, p0, Lvideo/like/i2f;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/tli;->c:I

    new-instance v1, Ljava/util/Vector;

    invoke-direct {v1}, Ljava/util/Vector;-><init>()V

    array-length v2, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget v4, p1, v3

    int-to-short v4, v4

    invoke-static {v4}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v4
...

    invoke-virtual {v1, v4}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z
...

    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_0
    iput-object v1, v0, Lvideo/like/tli;->f:Ljava/util/Vector;

    new-instance p1, Lvideo/like/i2f$z;

    invoke-direct {p1, p0, p2}, Lvideo/like/i2f$z;-><init>(Lvideo/like/i2f;Lvideo/like/e1b;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object v1, p0, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    invoke-interface {v1, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final Q9(JILjava/lang/String;Ljava/lang/String;ZBBLjava/lang/String;BIIILjava/util/HashMap;Lvideo/like/fgb;)V
    .locals 6

    move-object v1, p0

    move-object/from16 v0, p14

    new-instance v2, Lvideo/like/o7j;

    invoke-direct {v2}, Lvideo/like/o7j;-><init>()V

    iget-object v3, v1, Lvideo/like/i2f;->z:Lvideo/like/hbs;

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v3, 0x30

    iput v3, v2, Lvideo/like/o7j;->c:I

    move-object v3, p4

    iput-object v3, v2, Lvideo/like/o7j;->h:Ljava/lang/String;

    move-object v3, p5

    iput-object v3, v2, Lvideo/like/o7j;->i:Ljava/lang/String;

    move-wide v3, p1

    iput-wide v3, v2, Lvideo/like/o7j;->g:J

    move v3, p3

    iput v3, v2, Lvideo/like/o7j;->f:I

    move v3, p6

    iput v3, v2, Lvideo/like/o7j;->j:I
...

    move v3, p7
...
    move-result v3

    if-nez v3, :cond_2

    :try_start_0
    iget-object v3, v2, Lvideo/like/o7j;->n:Ljava/util/HashMap;

    invoke-virtual {v3, v0}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    const-string v3, "LiveShareManager"

    const-string v4, "getShareVideoUrl otherValue:"

    invoke-static {v3, v4, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_2
    :goto_0
    new-instance v0, Lvideo/like/j2f;

    move-object/from16 v3, p15

    invoke-direct {v0, p0, v3}, Lvideo/like/j2f;-><init>(Lvideo/like/i2f;Lvideo/like/fgb;)V

    iget-object v3, v1, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    invoke-interface {v3, v2, v0}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Uf(Ljava/lang/String;Lvideo/like/cma;)V
    .locals 2

    new-instance v0, Lvideo/like/hoi;

    invoke-direct {v0}, Lvideo/like/hoi;-><init>()V

    iget-object v1, p0, Lvideo/like/i2f;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/hoi;->c:I

    iput-object p1, v0, Lvideo/like/hoi;->f:Ljava/lang/String;

    new-instance p1, Lvideo/like/i2f$v;

    invoke-direct {p1, p0, p2}, Lvideo/like/i2f$v;-><init>(Lvideo/like/i2f;Lvideo/like/cma;)V

    iget-object p2, p0, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final ae(Ljava/lang/String;Lvideo/like/kma;)V
    .locals 1

    new-instance v0, Lvideo/like/ezi;

    invoke-direct {v0}, Lvideo/like/ezi;-><init>()V

    iput-object p1, v0, Lvideo/like/ezi;->y:Ljava/lang/String;

    new-instance p1, Lvideo/like/i2f$w;
...

    invoke-direct {p1, p0, p2}, Lvideo/like/i2f$w;-><init>(Lvideo/like/i2f;Lvideo/like/kma;)V
...

    iget-object p2, p0, Lvideo/like/i2f;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method
...
...
...
...
~~~

### smali_classes3/video/like/tm0.smali
~~~smali
    invoke-static {v4}, Lvideo/like/jm0;->y(Lvideo/like/jm0;)Lvideo/like/hbs;

    move-result-object v2

    invoke-virtual {v2}, Lvideo/like/hbs;->sc()J

    move-result-wide v2

    move-wide v9, v2

    goto :goto_0

    :cond_0
    move-wide v9, v5

    :goto_0
    invoke-static {v4}, Lvideo/like/jm0;->y(Lvideo/like/jm0;)Lvideo/like/hbs;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v4}, Lvideo/like/jm0;->y(Lvideo/like/jm0;)Lvideo/like/hbs;

    move-result-object v2

    invoke-virtual {v2}, Lvideo/like/hbs;->A5()Ljava/lang/String;

    move-result-object v8

    invoke-static {v4}, Lvideo/like/jm0;->x(Lvideo/like/jm0;)Lvideo/like/ira;

    move-result-object v6

    new-instance v2, Lvideo/like/sm0;

    iget-object v11, v0, Lvideo/like/tm0;->y:[B

    invoke-direct {v2, v11, v1}, Lvideo/like/sm0;-><init>([BLvideo/like/o7b;)V

    iget-byte v1, v0, Lvideo/like/tm0;->a:B

    iget v3, v0, Lvideo/like/tm0;->b:I

    iget-object v7, v0, Lvideo/like/tm0;->z:Ljava/lang/String;

    iget-object v13, v0, Lvideo/like/tm0;->w:[B

    iget-byte v14, v0, Lvideo/like/tm0;->v:B

    iget v15, v0, Lvideo/like/tm0;->u:I

    iget-object v4, v0, Lvideo/like/tm0;->c:Ljava/util/HashMap;

    move/from16 v16, v1

    move/from16 v17, v3

    move-object/from16 v18, v4

    move-object/from16 v19, v2

    invoke-interface/range {v6 .. v19}, Lvideo/like/ira;->K(Ljava/lang/String;Ljava/lang/String;J[B[B[BBIBILjava/util/HashMap;Lvideo/like/fda;)V

    goto :goto_2

    :cond_1
    iget-object v6, v0, Lvideo/like/tm0;->e:[B

    iget-object v8, v0, Lvideo/like/tm0;->w:[B

    iget-object v4, v0, Lvideo/like/tm0;->f:Lvideo/like/jm0;

    iget-object v9, v0, Lvideo/like/tm0;->c:Ljava/util/HashMap;

...
    iget-object v10, v0, Lvideo/like/tm0;->d:Lvideo/like/o7b;

    move-object v7, v12

    invoke-static/range {v4 .. v10}, Lvideo/like/jm0;->h(Lvideo/like/jm0;[B[B[B[BLjava/util/HashMap;Lvideo/like/o7b;)V

    goto :goto_2

    :cond_2
    const-string v5, "AppUMgr:updatePassword onGetPasswordSaltFailed."

    invoke-static {v6, v5}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    const/16 v5, 0x9

    invoke-static {v5}, Lvideo/like/t9k;->z(I)Lvideo/like/t9k;

    move-result-object v5

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const-string v6, "code"

    invoke-virtual {v5, v6, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v2

    if-nez v4, :cond_3

    const/4 v4, 0x0
...
~~~

### smali_classes3/video/like/vas.smali
~~~smali
    invoke-static {v8}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;

    move-result-object v0

    invoke-static {v8}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-virtual {v3}, Lvideo/like/hbs;->D()I

    move-result v3

    invoke-interface {v0, v3, v4}, Lvideo/like/via;->z(II)V

    const-string v0, "account_changed"

    invoke-virtual {p1, v0, v2}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    const-string v0, "registerWithPinCode onOpSuccess, accountChanged="

    invoke-static {v0, v5, p1}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz p1, :cond_2

    invoke-static {v8}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object p1

    invoke-interface {p1}, Lvideo/like/asa;->disconnect()V

    :cond_2
    invoke-static {v8}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object p1

    new-instance v0, Lvideo/like/vas$z;

    invoke-direct {v0, p0}, Lvideo/like/vas$z;-><init>(Lvideo/like/vas;)V

    invoke-interface {p1, v7, v0}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V

    const/4 p1, 0x0

    invoke-static {v2, p1, v1, v8, v4}, Lvideo/like/cas;->L0(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V

    goto :goto_2

    :cond_3
    const/16 v4, 0x199

    if-ne v0, v4, :cond_4

    const-string v4, "prevPhoneUserNick"

    invoke-virtual {p1, v4, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1, v1, v8, v2}, Lvideo/like/cas;->L0(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "registerWithPinCode onOpFailed RES_ECONFLICT:"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, ",prevPhoneUserNick:"
...

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
...

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

...
    move-result-object p1

    invoke-static {v5, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_1

    :cond_4
    const-string p1, "registerWithPinCode onOpFailed:"
...
~~~

### smali_classes3/video/like/fbs.smali
~~~smali
        "Landroid/os/IBinder;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/cas;


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/fbs;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 3

    new-instance v0, Lvideo/like/kud;

    iget-object v1, p0, Lvideo/like/fbs;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->B(Lvideo/like/cas;)Lvideo/like/ira;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->A(Lvideo/like/cas;)Lvideo/like/pl3;

    move-result-object v1

    invoke-direct {v0, v2, v1}, Lvideo/like/kud;-><init>(Lvideo/like/ira;Lvideo/like/vfa;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/tze.smali
~~~smali
.class public final Lvideo/like/tze;
.super Lvideo/like/gua$z;


# static fields
.field public static final synthetic x:I


# instance fields
.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/gua$z;-><init>()V

    iput-object p2, p0, Lvideo/like/tze;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/tze;->y:Lvideo/like/e5b;

    return-void
.end method


# virtual methods
.method public final K8(JLjava/util/ArrayList;Lvideo/like/o7b;)V
    .locals 2

    if-nez p4, :cond_0

    return-void

    :cond_0
    new-instance v0, Lvideo/like/coj;

    invoke-direct {v0}, Lvideo/like/coj;-><init>()V

    iget-object v1, p0, Lvideo/like/tze;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/coj;->y:I

    iput-wide p1, v0, Lvideo/like/coj;->x:J

    const-wide/16 p1, 0x0

    iput-wide p1, v0, Lvideo/like/coj;->w:J
...

    iput-object p3, v0, Lvideo/like/coj;->v:Ljava/util/ArrayList;

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/coj;->u:I
...

    new-instance p1, Lvideo/like/uze;

    invoke-direct {p1, p0, p4}, Lvideo/like/uze;-><init>(Lvideo/like/tze;Lvideo/like/o7b;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

...
    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/tze;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final Od(ILjava/lang/String;Lvideo/like/uma;)V
    .locals 2

    new-instance v0, Lvideo/like/n3j;

    invoke-direct {v0}, Lvideo/like/n3j;-><init>()V

    iget-object v1, p0, Lvideo/like/tze;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/n3j;->x:I

    iput-object p2, v0, Lvideo/like/n3j;->v:Ljava/lang/String;

    iput p1, v0, Lvideo/like/n3j;->w:I

    new-instance p1, Lvideo/like/tze$z;

    invoke-direct {p1, p0, p3}, Lvideo/like/tze$z;-><init>(Lvideo/like/tze;Lvideo/like/uma;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/tze;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

...
.method public final Tf(JLvideo/like/yla;)V
    .locals 1
...

    new-instance v0, Lvideo/like/nti;

    invoke-direct {v0}, Lvideo/like/nti;-><init>()V

    iput-wide p1, v0, Lvideo/like/nti;->x:J

    iget-object p1, p0, Lvideo/like/tze;->z:Lvideo/like/hbs;

    invoke-virtual {p1}, Lvideo/like/hbs;->D()I

    move-result p1

    iput p1, v0, Lvideo/like/nti;->y:I

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/nti;->w:I

    new-instance p1, Lvideo/like/tze$y;

    invoke-direct {p1, p0, p3}, Lvideo/like/tze$y;-><init>(Lvideo/like/tze;Lvideo/like/yla;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/tze;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
...
.end method
...
...
...
~~~

### smali_classes3/video/like/cas$w.smali
~~~smali
.field final synthetic y:Lvideo/like/cas;

.field final synthetic z:Lvideo/like/o7b;


# direct methods
.method constructor <init>(Lvideo/like/cas;Lvideo/like/o7b;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/cas$w;->y:Lvideo/like/cas;

    iput-object p2, p0, Lvideo/like/cas$w;->z:Lvideo/like/o7b;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lvideo/like/cas$w;->y:Lvideo/like/cas;

    invoke-static {v0}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object v0

    new-instance v1, Lvideo/like/cas$w$z;

    invoke-direct {v1, p0}, Lvideo/like/cas$w$z;-><init>(Lvideo/like/cas$w;)V

    invoke-interface {v0, v1}, Lvideo/like/asa;->T1(Lvideo/like/fda;)V

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/g3k$a.smali
~~~smali
.class final Lvideo/like/g3k$a;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/g3k;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lsg/bigo/live/protocol/payment/GiveGiftNotificationV3;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/g3k;


# direct methods
.method constructor <init>(Lvideo/like/g3k;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/g3k$a;->this$0:Lvideo/like/g3k;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public onPush(Lsg/bigo/live/protocol/payment/GiveGiftNotificationV3;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/g3k$a;->this$0:Lvideo/like/g3k;

    invoke-static {v0, p1}, Lvideo/like/g3k;->a(Lvideo/like/g3k;Lsg/bigo/live/protocol/payment/GiveGiftNotificationV3;)V

    return-void
.end method

.method public bridge synthetic onPush(Lvideo/like/k5b;)V
...
~~~

### smali_classes3/video/like/aae.smali
~~~smali
.class public final Lvideo/like/aae;
.super Lvideo/like/nsa$z;


# static fields
.field public static final synthetic x:I


# instance fields
.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/nsa$z;-><init>()V

    iput-object p2, p0, Lvideo/like/aae;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/aae;->y:Lvideo/like/e5b;

    return-void
.end method


# virtual methods
.method public final P7(ILjava/lang/String;Ljava/lang/String;ZLjava/util/HashMap;Lvideo/like/dqa;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/fki;

    invoke-direct {v0}, Lvideo/like/fki;-><init>()V

    invoke-static {}, Lvideo/like/s1l;->v()Lvideo/like/s1l;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/s1l;->u()I

    move-result v1

    iput v1, v0, Lvideo/like/fki;->x:I

    iget-object v1, p0, Lvideo/like/aae;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;
...

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/fki;->z:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I
...

    move-result v1

    iput v1, v0, Lvideo/like/fki;->y:I

    iput p1, v0, Lvideo/like/fki;->w:I

...
    move-result p2

    if-nez p2, :cond_0

    :try_start_0
    invoke-virtual {p1, p5}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p2

    const-string p5, "LiveAccountManager"

    const-string v1, "bind3rdPartyAccount extraMap error:"

    invoke-static {p5, v1, p2}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    :goto_0
    iput-object p1, v0, Lvideo/like/fki;->b:Ljava/util/HashMap;

    iput-object p3, v0, Lvideo/like/fki;->c:Ljava/lang/String;

    new-instance p1, Lvideo/like/z9e;

    invoke-direct {p1, p0, p6}, Lvideo/like/z9e;-><init>(Lvideo/like/aae;Lvideo/like/dqa;)V

    iget-object p2, p0, Lvideo/like/aae;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1, p4}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V

    return-void
.end method

.method public final k3(Lvideo/like/lwa;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/xki;

    invoke-direct {v0}, Lvideo/like/xki;-><init>()V

    iget-object v1, p0, Lvideo/like/aae;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/xki;->z:I

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v2

    iput v2, v0, Lvideo/like/xki;->y:I

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "check3rdPartyBinding uid:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

...
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

...
    move-result-object v1

    const-string v2, "LiveAccountManager"

    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v1, Lvideo/like/aae$y;

    invoke-direct {v1, p0, p1}, Lvideo/like/aae$y;-><init>(Lvideo/like/aae;Lvideo/like/lwa;)V

    iget-object p1, p0, Lvideo/like/aae;->y:Lvideo/like/e5b;

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final x6(ILvideo/like/dqa;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/ynj;

    invoke-direct {v0}, Lvideo/like/ynj;-><init>()V

    iget-object v1, p0, Lvideo/like/aae;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result v1

    iput v1, v0, Lvideo/like/ynj;->y:I

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/ynj;->z:I

    iput p1, v0, Lvideo/like/ynj;->w:I

    const/4 p1, 0x3

    iput p1, v0, Lvideo/like/ynj;->v:I

    new-instance p1, Lvideo/like/aae$z;

    invoke-direct {p1, p0, p2}, Lvideo/like/aae$z;-><init>(Lvideo/like/aae;Lvideo/like/dqa;)V

    iget-object p2, p0, Lvideo/like/aae;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

...
    return-void
.end method
...
...
...
~~~

### smali_classes3/video/like/y9s.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/y9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/i2f;

    iget-object v1, p0, Lvideo/like/y9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/i2f;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/y7l.smali
~~~smali
.class public final Lvideo/like/y7l;
.super Lvideo/like/a6b$z;


# static fields
.field public static final synthetic w:I


# instance fields
.field private x:Lvideo/like/jfa;

.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/a6b$z;-><init>()V

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p2, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    new-instance p1, Lvideo/like/z7l;

    invoke-direct {p1, p0}, Lvideo/like/z7l;-><init>(Lvideo/like/y7l;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method static a(Lvideo/like/y7l;Lvideo/like/mri;Lvideo/like/zma;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p2, :cond_1

    :try_start_0
    iget p0, p1, Lvideo/like/lkj;->z:I

    if-nez p0, :cond_0

    invoke-static {p1}, Lvideo/like/y7l;->h(Lvideo/like/lkj;)Ljava/util/ArrayList;

    move-result-object p0

    iget-wide v0, p1, Lvideo/like/lkj;->v:J
...

    invoke-interface {p2, v0, v1, p0}, Lvideo/like/zma;->Sf(JLjava/util/ArrayList;)V

    goto :goto_0

    :cond_0
...
    invoke-interface {p2, p0}, Lvideo/like/zma;->u0(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_1
    :goto_0
    return-void
.end method

.method static b(Lvideo/like/y7l;Lvideo/like/bkj;Lvideo/like/rma;)V
...
    .locals 8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p2, :cond_6

...
    const/4 p2, 0x2

    iput p2, v0, Lvideo/like/jfj;->f:I

    iput p10, v0, Lvideo/like/jfj;->g:I

    iput p11, v0, Lvideo/like/jfj;->h:I

    iget-object p2, v0, Lvideo/like/jfj;->i:Ljava/util/HashMap;

    invoke-static {p12}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p3

    const-string p4, "nb"

    invoke-virtual {p2, p4, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p2, Lvideo/like/y7l$x;

    invoke-direct {p2, p0, p13, p1}, Lvideo/like/y7l$x;-><init>(Lvideo/like/y7l;Lvideo/like/t5b;I)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p1

    iget-object p3, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p2, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final L6([ILvideo/like/jfa;)V
    .locals 4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget v3, p1, v2

    invoke-static {v3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lvideo/like/mni;

    invoke-direct {p1}, Lvideo/like/mni;-><init>()V

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, p1, Lvideo/like/mni;->c:I
...

    iput-object v0, p1, Lvideo/like/mni;->f:Ljava/util/ArrayList;
...

    new-instance v0, Lvideo/like/y7l$w;

    invoke-direct {v0, p0, p2}, Lvideo/like/y7l$w;-><init>(Lvideo/like/y7l;Lvideo/like/jfa;)V

    iget-object p2, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p2, p1, v0}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final M9(IIIIJLjava/util/ArrayList;Lvideo/like/ema;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/wvi;

    invoke-direct {v0}, Lvideo/like/wvi;-><init>()V

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/wvi;->c:I

    if-eqz p4, :cond_0

    invoke-static {p4}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p4

    iput-object p4, v0, Lvideo/like/wvi;->f:Lsg/bigo/live/uid/Uid;

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Lvideo/like/hbs;->D()I

    move-result p4

    invoke-static {p4}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p4
...

    iput-object p4, v0, Lvideo/like/wvi;->f:Lsg/bigo/live/uid/Uid;
...

    :goto_0
    iput p1, v0, Lvideo/like/wvi;->g:I

    iput-wide p5, v0, Lvideo/like/wvi;->h:J

    iput p2, v0, Lvideo/like/wvi;->i:I

    int-to-byte p1, p3

    iput-byte p1, v0, Lvideo/like/wvi;->j:B

    iput-object p7, v0, Lvideo/like/wvi;->k:Ljava/util/ArrayList;

    new-instance p1, Lvideo/like/b8l;

    invoke-direct {p1, p0, p8, v0}, Lvideo/like/b8l;-><init>(Lvideo/like/y7l;Lvideo/like/ema;Lvideo/like/wvi;)V

    iget-object p2, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Sd(Ljava/lang/String;IILjava/util/ArrayList;Lvideo/like/rma;)V
    .locals 2

    new-instance v0, Lvideo/like/akj;

    invoke-direct {v0}, Lvideo/like/akj;-><init>()V

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/akj;->c:I

    iput p2, v0, Lvideo/like/akj;->g:I

    iput-object p1, v0, Lvideo/like/akj;->f:Ljava/lang/String;

    iput p3, v0, Lvideo/like/akj;->h:I

    iput-object p4, v0, Lvideo/like/akj;->i:Ljava/util/ArrayList;

    new-instance p1, Lvideo/like/a8l;

    invoke-direct {p1, p0, p5}, Lvideo/like/a8l;-><init>(Lvideo/like/y7l;Lvideo/like/rma;)V

    iget-object p2, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final cb([ILvideo/like/pma;I)V
    .locals 3

    new-instance v0, Lvideo/like/svi;
...

    invoke-direct {v0}, Lvideo/like/svi;-><init>()V
...

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/svi;->c:I

    iput p3, v0, Lvideo/like/svi;->f:I

    const/4 p3, 0x0

    :goto_0
    array-length v1, p1

    if-ge p3, v1, :cond_0

    iget-object v1, v0, Lvideo/like/svi;->g:Ljava/util/ArrayList;

    aget v2, p1, p3

    invoke-static {v2}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 p3, p3, 0x1

    goto :goto_0

...
    :cond_0
    new-instance p1, Lvideo/like/y7l$z;
...

    invoke-direct {p1, p0, p2}, Lvideo/like/y7l$z;-><init>(Lvideo/like/y7l;Lvideo/like/pma;)V

    iget-object p2, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final dc([ILjava/util/HashMap;Lvideo/like/jfa;)V
    .locals 4

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget v3, p1, v2

    invoke-static {v3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object v3

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lvideo/like/oni;

    invoke-direct {p1}, Lvideo/like/oni;-><init>()V

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, p1, Lvideo/like/oni;->c:I
...

    iput-object v0, p1, Lvideo/like/oni;->f:Ljava/util/ArrayList;
...

    invoke-static {p2}, Lvideo/like/y7l;->f(Ljava/util/HashMap;)Ljava/util/HashMap;

    move-result-object p2

    iput-object p2, p1, Lvideo/like/oni;->g:Ljava/util/HashMap;

    new-instance p2, Lvideo/like/c8l;

    invoke-direct {p2, p0, p3}, Lvideo/like/c8l;-><init>(Lvideo/like/y7l;Lvideo/like/jfa;)V

    iget-object p3, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p3, p1, p2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final i(Ljava/lang/String;IILvideo/like/zma;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/lri;

    invoke-direct {v0}, Lvideo/like/lri;-><init>()V

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/kkj;->z:I

    iput p2, v0, Lvideo/like/kkj;->w:I

    iput p3, v0, Lvideo/like/kkj;->v:I

    iput-object p1, v0, Lvideo/like/kkj;->x:Ljava/lang/String;

    new-instance p1, Lvideo/like/y7l$u;

    invoke-direct {p1, p0, p4}, Lvideo/like/y7l$u;-><init>(Lvideo/like/y7l;Lvideo/like/zma;)V

    iget-object p2, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final k(Ljava/lang/String;IILjava/lang/String;Lvideo/like/zma;)V
...
    .locals 2

...
    new-instance v0, Lvideo/like/kkj;

    invoke-direct {v0}, Lvideo/like/kkj;-><init>()V

    iget-object v1, p0, Lvideo/like/y7l;->z:Lvideo/like/hbs;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/kkj;->z:I

    iput p2, v0, Lvideo/like/kkj;->w:I

    iput p3, v0, Lvideo/like/kkj;->v:I

    iput-object p1, v0, Lvideo/like/kkj;->x:Ljava/lang/String;

    if-eqz p4, :cond_0

    iget-object p1, v0, Lvideo/like/kkj;->b:Ljava/util/HashMap;

    const-string p2, "uid"

    invoke-virtual {p1, p2, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    new-instance p1, Lvideo/like/y7l$v;

    invoke-direct {p1, p0, p5}, Lvideo/like/y7l$v;-><init>(Lvideo/like/y7l;Lvideo/like/zma;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

...
    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

...
    move-result-object p2

    iget-object p3, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final l(Lvideo/like/jfa;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iput-object p1, p0, Lvideo/like/y7l;->x:Lvideo/like/jfa;

    return-void
.end method

.method public final t8(IILvideo/like/u5b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/ani;

    invoke-direct {v0}, Lvideo/like/ani;-><init>()V

    iput p1, v0, Lvideo/like/ani;->y:I

    iput p2, v0, Lvideo/like/ani;->x:I

    new-instance p1, Lvideo/like/y7l$y;

    invoke-direct {p1, p0, p3, v0}, Lvideo/like/y7l$y;-><init>(Lvideo/like/y7l;Lvideo/like/u5b;Lvideo/like/ani;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;
...

    move-result-object p2
...

    iget-object p3, p0, Lvideo/like/y7l;->y:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/cas$l.smali
~~~smali
    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lvideo/like/cas$l;->z:Lvideo/like/cas;

    invoke-static {v0}, Lvideo/like/cas;->A(Lvideo/like/cas;)Lvideo/like/pl3;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/pl3;->u()Lvideo/like/ul0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/ul0;->z()Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lvideo/like/cas;->o(Lvideo/like/cas;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object v0

    invoke-interface {v0}, Lvideo/like/asa;->disconnect()V

    :cond_0
    return-void
.end method
...
...
~~~

### smali_classes3/video/like/qq7.smali
~~~smali
.class public final Lvideo/like/qq7;
.super Lvideo/like/rja$z;


# static fields
.field public static final synthetic w:I


# instance fields
.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/vfa;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/rja$z;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lvideo/like/qq7;->z:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/qq7;->y:Lvideo/like/vfa;

    iput-object p3, p0, Lvideo/like/qq7;->x:Lvideo/like/e5b;

    return-void
.end method


# virtual methods
.method public final A2([ILjava/util/HashMap;ZLvideo/like/qja;)V
    .locals 4

    new-instance p3, Lvideo/like/roi;

    invoke-direct {p3}, Lvideo/like/roi;-><init>()V

    iput-object p2, p3, Lvideo/like/roi;->g:Ljava/util/HashMap;

    sget-object p2, Lm/x/common/utils/Utils;->f:Ljava/util/HashSet;

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_1

...
    :cond_0
    new-instance p2, Ljava/util/ArrayList;

    invoke-direct {p2}, Ljava/util/ArrayList;-><init>()V

    array-length v0, p1

    const/4 v1, 0x0
...

    :goto_0
    if-ge v1, v0, :cond_1

    aget v2, p1, v1

    const/4 v3, 0x1

    invoke-static {v2, p2, v1, v3}, Lvideo/like/tx7;->y(ILjava/util/ArrayList;II)I

    move-result v1

    goto :goto_0
...

    :cond_1
    move-object p1, p2

    :goto_1
    iput-object p1, p3, Lvideo/like/roi;->f:Ljava/util/ArrayList;

    iget-object p1, p0, Lvideo/like/qq7;->y:Lvideo/like/vfa;

    check-cast p1, Lvideo/like/pl3;

    invoke-virtual {p1}, Lvideo/like/pl3;->y()V

    const/16 p1, 0x30

    iput p1, p3, Lvideo/like/roi;->c:I

    new-instance p1, Lvideo/like/oq7;

    invoke-direct {p1, p0, p4}, Lvideo/like/oq7;-><init>(Lvideo/like/qq7;Lvideo/like/qja;)V

    invoke-static {p3}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p4, p0, Lvideo/like/qq7;->x:Lvideo/like/e5b;

    invoke-interface {p4, p3, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final vc(Ljava/util/List;Ljava/util/HashMap;Lvideo/like/qja;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    new-instance v0, Lvideo/like/toi;

    invoke-direct {v0}, Lvideo/like/toi;-><init>()V

    iput-object p1, v0, Lvideo/like/toi;->y:Ljava/util/List;

    iget-object p1, p0, Lvideo/like/qq7;->z:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {p1, v1}, Lm/x/common/utils/Utils;->o(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/toi;->v:Ljava/lang/String;

    invoke-static {p1}, Lm/x/common/utils/Utils;->k(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/toi;->u:Ljava/lang/String;

    const/4 p1, 0x1

    iput p1, v0, Lvideo/like/toi;->x:I

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result p1

...
    iput p1, v0, Lvideo/like/toi;->w:I

...
    iput-object p2, v0, Lvideo/like/toi;->b:Ljava/util/HashMap;

    new-instance p1, Lvideo/like/pq7;

    invoke-direct {p1, p0, p3}, Lvideo/like/pq7;-><init>(Lvideo/like/qq7;Lvideo/like/qja;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lvideo/like/qq7;->x:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/bas.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/bas;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/y13;

    iget-object v1, p0, Lvideo/like/bas;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->A(Lvideo/like/cas;)Lvideo/like/pl3;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/y13;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/was.smali
~~~smali
    move-result-object v1

    invoke-static {v1}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;

    move-result-object v1

    invoke-static {v0}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v2

    invoke-virtual {v2}, Lvideo/like/hbs;->D()I

    move-result v2

    const/16 v4, 0xd

    invoke-interface {v1, v2, v4}, Lvideo/like/via;->z(II)V

    const-string v1, "account_changed"

    invoke-virtual {p1, v1, v3}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result p1

    const-string v1, "registerWithPinCode onOpSuccess, accountChanged="

    invoke-static {v1, v9, p1}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V

    if-eqz p1, :cond_0

    invoke-static {v0}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object p1

    invoke-interface {p1}, Lvideo/like/asa;->disconnect()V

    :cond_0
    invoke-static {v0}, Lvideo/like/cas;->C(Lvideo/like/cas;)Lvideo/like/asa;

    move-result-object p1

    new-instance v0, Lvideo/like/was$z;

    invoke-direct {v0, p0}, Lvideo/like/was$z;-><init>(Lvideo/like/was;)V

    invoke-interface {p1, v7, v0}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V

    const/4 v5, 0x1

    const/4 v6, 0x0

    iget-object v3, p0, Lvideo/like/was;->v:Lvideo/like/cas;

    iget-object v4, p0, Lvideo/like/was;->w:Lvideo/like/zua;

    const/4 v7, 0x0

    invoke-static/range {v3 .. v8}, Lvideo/like/cas;->Q0(Lvideo/like/cas;Lvideo/like/zua;ZILjava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const/16 v1, 0x199

    if-ne v0, v1, :cond_2

    const-string v1, "prevPhoneUserNick"

    invoke-virtual {p1, v1, v2}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, Lvideo/like/was;->v:Lvideo/like/cas;

    iget-object v2, p0, Lvideo/like/was;->w:Lvideo/like/zua;
...

    const/4 v3, 0x0

    move v4, v0
...

    move-object v5, p1

...
    move-object v6, v8

    invoke-static/range {v1 .. v6}, Lvideo/like/cas;->Q0(Lvideo/like/cas;Lvideo/like/zua;ZILjava/lang/String;Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "registerWithPinCode onOpFailed RES_ECONFLICT:"

...
~~~

### smali_classes3/video/like/w9s.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/w9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/jnb;

    iget-object v1, p0, Lvideo/like/w9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/jnb;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/das.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/das;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/tvr;

    iget-object v1, p0, Lvideo/like/das;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/tvr;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/kud.smali
~~~smali
.class public final Lvideo/like/kud;
.super Lvideo/like/hra$z;


# instance fields
.field private z:Lvideo/like/ira;


# direct methods
.method public constructor <init>(Lvideo/like/ira;Lvideo/like/vfa;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/hra$z;-><init>()V

    iput-object p1, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    return-void
.end method


# virtual methods
.method public final C9(Ljava/lang/String;JIBILjava/lang/String;BILvideo/like/mea;)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const-string v0, "checkPin() called with: phoneNo = ["

    const-string v1, "], pinCode = ["

    move-wide/from16 v12, p2

    move/from16 v14, p4

    invoke-static {v14, v12, v13, v0, v1}, Lvideo/like/zq4;->z(IJLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "], businessType = ["

    const-string v2, "], pincodeType = ["

    move/from16 v15, p5

    move/from16 v11, p6

    invoke-static {v15, v11, v1, v2, v0}, Lvideo/like/b9g;->z(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V
...

    const-string v1, "], pinCodeStr = ["

    const-string v2, "],flashCallAnswerFlag = ["
...

    move-object/from16 v9, p7

    move/from16 v10, p8

...
    move-result-object v2

    const/4 v3, 0x7

    invoke-virtual {v2, v3}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v16

    new-instance v17, Lvideo/like/kud$x;

    move-object/from16 v2, v17

    move/from16 v3, p5

    move v4, v0

    move/from16 v5, p4

    move/from16 v6, p6

    move-object/from16 v8, v16

    move-wide/from16 v9, p2

    move-object/from16 v11, p10

    invoke-direct/range {v2 .. v11}, Lvideo/like/kud$x;-><init>(BZIILjava/lang/String;Ljava/lang/String;JLvideo/like/mea;)V

    move-object/from16 v11, p0

    iget-object v2, v11, Lvideo/like/kud;->z:Lvideo/like/ira;

    move-object/from16 v3, v16

    move-wide/from16 v4, p2

    move/from16 v6, p4

    move v7, v0

    move/from16 v8, p5

    move/from16 v9, p6

    move-object/from16 v10, p7

    move/from16 v11, p8

    move/from16 v12, p9

    move-object/from16 v13, v17

    invoke-interface/range {v2 .. v13}, Lvideo/like/ira;->V(Ljava/lang/String;JIZBILjava/lang/String;BILvideo/like/fda;)Z

    const/4 v0, 0x1

    return v0
.end method

.method public final O8(Ljava/lang/String;BLvideo/like/dqa;)Z
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

...
    move-result-object v2

    if-eqz v2, :cond_0

    invoke-static {v1}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;

    move-result-object v2

    invoke-static {p2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v3

    const-string v4, "business"

    invoke-virtual {v2, v4, v3}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v2

    const-string v3, "email"

    invoke-virtual {v2, v3, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

...
    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    const-string v4, "canMonitor"

    invoke-virtual {v2, v4, v3}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v2

    invoke-virtual {v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v2
...

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v5

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v4

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v6

    new-instance v8, Lvideo/like/kud$z;

    invoke-direct {v8, p2, p1, v5, p3}, Lvideo/like/kud$z;-><init>(BLjava/lang/String;Ljava/lang/String;Lvideo/like/dqa;)V

    iget-object v7, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    move-object v9, p1

    move v10, p2

    invoke-interface/range {v4 .. v10}, Lvideo/like/zva;->a(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;B)Lvideo/like/xtd;

    move-result-object p1

    invoke-interface {v0, p1}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z

    :cond_0
    return v1
.end method

.method public final a(ILjava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0

    const/16 v1, 0xc

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lvideo/like/oud;

    invoke-direct {v1, v0}, Lvideo/like/oud;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    invoke-interface {v2, v0, v1, p2, p1}, Lvideo/like/ira;->Y(Ljava/lang/String;Lvideo/like/fda;Ljava/lang/String;I)Z

    return-void
.end method

...
.method public final e9(Ljava/lang/String;Ljava/lang/String;BBLvideo/like/lea;)Z
    .locals 14
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
...
    .end annotation

    move-object v0, p0

...
    iget-object v1, v0, Lvideo/like/kud;->z:Lvideo/like/ira;

    if-eqz v1, :cond_0

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v2

    if-eqz v2, :cond_0

    const/4 v2, 0x4

    invoke-static {v2}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;

    move-result-object v2

    invoke-static/range {p3 .. p3}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v3

    const-string v4, "business"

    invoke-virtual {v2, v4, v3}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v2

    sget-object v3, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

...
    const-string v4, "canMonitor"

...
    invoke-virtual {v2, v4, v3}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v2

    const-string v4, "email"

    move-object v11, p1

    invoke-virtual {v2, v4, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;

    move-result-object v2

    const-string v4, "pincode"

    move-object/from16 v12, p2
...
    move-result-object v2

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v3

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v4

    invoke-virtual {v4}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    new-instance v13, Lvideo/like/kud$u;

    move-object v5, v13

    move/from16 v6, p3

    move-object v7, p1

    move-object/from16 v8, p2

    move-object v9, v2

    move-object/from16 v10, p5

    invoke-direct/range {v5 .. v10}, Lvideo/like/kud$u;-><init>(BLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/lea;)V

    iget-object v8, v0, Lvideo/like/kud;->z:Lvideo/like/ira;

    move-object v5, v3

    move-object v6, v2

    move-object v7, v4

    move-object v9, v13

    move-object v10, p1

    move-object/from16 v11, p2

    move/from16 v12, p3

    move/from16 v13, p4

    invoke-interface/range {v5 .. v13}, Lvideo/like/zva;->u(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;BB)Lvideo/like/xtd;

    move-result-object v2

    invoke-interface {v1, v2}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z

    :cond_0
    const/4 v1, 0x1

    return v1
.end method

.method public final ed(JLvideo/like/xma;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0

    const/16 v1, 0xd

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;
...

    move-result-object v0

    new-instance v1, Lvideo/like/kud$w;

    invoke-direct {v1, v0, p3}, Lvideo/like/kud$w;-><init>(Ljava/lang/String;Lvideo/like/xma;)V

    iget-object p3, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    invoke-interface {p3, v0, p1, p2, v1}, Lvideo/like/ira;->o(Ljava/lang/String;JLvideo/like/fda;)Z

    const/4 p1, 0x1

    return p1
.end method

.method public final isConnecting()Z
    .locals 1
...
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
...
    .end annotation

    iget-object v0, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    invoke-interface {v0}, Lvideo/like/e5b;->isConnecting()Z

    move-result v0

    return v0
.end method

.method public final od(Ljava/lang/String;ILvideo/like/kea;)Z
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    if-eqz v0, :cond_0

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v1

    if-eqz v1, :cond_0

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;
...

    move-result-object v1
...

    const/16 v2, 0xd

    invoke-virtual {v1, v2}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v4

    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;

    move-result-object v3

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v1

...
    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

...
    move-result-object v5

    new-instance v7, Lvideo/like/kud$v;

    invoke-direct {v7, v4, p3}, Lvideo/like/kud$v;-><init>(Ljava/lang/String;Lvideo/like/kea;)V

    iget-object v6, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    move-object v8, p1

    move v9, p2

    invoke-interface/range {v3 .. v9}, Lvideo/like/zva;->w(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;I)Lvideo/like/xtd;

    move-result-object p1
...

    invoke-interface {v0, p1}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z

    :cond_0
    const/4 p1, 0x1

    return p1
.end method

.method public final pg(JBZZZIILvideo/like/nma;)Z
    .locals 18
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const-string v0, "getPin() called with: phoneNo = ["

    const-string v1, "], businessType = ["

    move-wide/from16 v10, p1

    move/from16 v12, p3

    invoke-static {v12, v10, v11, v0, v1}, Lvideo/like/zq4;->z(IJLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "], isGoogleSmsFormat = ["

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v1, p4

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;
...

    const-string v2, "], smsEnable = ["

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move/from16 v13, p5
...

    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v2, "], pincodeType = ["
...
    move-result-object v2

    const/16 v3, 0x8

    invoke-virtual {v2, v3}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v15

    invoke-static {}, Lvideo/like/y1l;->z()Ljava/util/HashMap;

    move-result-object v16

    new-instance v17, Lvideo/like/kud$y;

    move-object/from16 v2, v17

    move/from16 v3, p3

    move/from16 v4, p8

    move/from16 v5, p5

    move-object v6, v15

    move-wide/from16 v7, p1

    invoke-direct/range {v2 .. v9}, Lvideo/like/kud$y;-><init>(BIZLjava/lang/String;JLvideo/like/nma;)V

    move-object/from16 v9, p0

    iget-object v2, v9, Lvideo/like/kud;->z:Lvideo/like/ira;

    move-object v3, v15

    move-wide/from16 v4, p1

    move/from16 v6, p3

    move/from16 v7, p4

    move/from16 v8, p5

    move/from16 v9, p7

    move/from16 v10, p6

    move/from16 v11, p8

    move-object/from16 v12, v16

    move-object/from16 v13, v17

    invoke-interface/range {v2 .. v13}, Lvideo/like/ira;->M(Ljava/lang/String;JBZZIZILjava/util/HashMap;Lvideo/like/fda;)Z

    return v0
.end method

.method public final v(JLvideo/like/s7b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v0

...
    new-instance v1, Lvideo/like/lud;

    invoke-direct {v1, v0, p3}, Lvideo/like/lud;-><init>(Ljava/lang/String;Lvideo/like/s7b;)V

    iget-object p3, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    invoke-interface {p3, v0, p1, p2, v1}, Lvideo/like/ira;->T(Ljava/lang/String;JLvideo/like/fda;)Z

    return-void
.end method

.method public final x(JLvideo/like/ula;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0
...

    const/16 v1, 0xb

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Lvideo/like/nud;

    invoke-direct {v1, v0, p3}, Lvideo/like/nud;-><init>(Ljava/lang/String;Lvideo/like/ula;)V

    iget-object p3, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    invoke-interface {p3, v0, p1, p2, v1}, Lvideo/like/ira;->L(Ljava/lang/String;JLvideo/like/fda;)Z

    return-void
.end method

.method public final y(IILjava/lang/String;Lvideo/like/qea;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;
...

    move-result-object v0
...

    const/16 v1, 0x9

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;

    move-result-object v3

    new-instance v7, Lvideo/like/mud;

    invoke-direct {v7, v3, p4}, Lvideo/like/mud;-><init>(Ljava/lang/String;Lvideo/like/qea;)V

    iget-object v2, p0, Lvideo/like/kud;->z:Lvideo/like/ira;

    move v4, p1

    move v5, p2

    move-object v6, p3

    invoke-interface/range {v2 .. v7}, Lvideo/like/ira;->c0(Ljava/lang/String;IILjava/lang/String;Lvideo/like/fda;)Z

    return-void
.end method
...
...
...
...
~~~

### smali_classes3/video/like/bfp.smali
~~~smali
.class public final Lvideo/like/bfp;
.super Lvideo/like/ncb$z;


# instance fields
.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/hbs;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/ncb$z;-><init>()V

    iput-object p2, p0, Lvideo/like/bfp;->z:Lvideo/like/hbs;

    iput-object p3, p0, Lvideo/like/bfp;->y:Lvideo/like/e5b;

    return-void
.end method

.method static y(Lvideo/like/bfp;Lvideo/like/m6j;Lvideo/like/x0b;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p2, :cond_1

    :try_start_0
    iget v0, p1, Lvideo/like/m6j;->v:I

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    iget v0, p1, Lvideo/like/m6j;->x:I

    iget-object p0, p0, Lvideo/like/bfp;->z:Lvideo/like/hbs;

    invoke-virtual {p0}, Lvideo/like/hbs;->D()I

    move-result p0

    if-ne v0, p0, :cond_0

    iget p0, p1, Lvideo/like/m6j;->w:I

    const-string v0, "service_ticket_pref"
...

    sget-object v1, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;

    invoke-virtual {v1, v0}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v0
...

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    const-string v1, "pref_key_my_tickets"

...
    invoke-static {p0, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    :catch_0
    :goto_0
    return-void
.end method


# virtual methods
.method public final x(ILvideo/like/x0b;)V
    .locals 1

    new-instance v0, Lvideo/like/n6j;

    invoke-direct {v0}, Lvideo/like/n6j;-><init>()V

    iput p1, v0, Lvideo/like/n6j;->x:I

    iget-object p1, p0, Lvideo/like/bfp;->z:Lvideo/like/hbs;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/n6j;->z:I

    new-instance p1, Lvideo/like/bfp$z;

    invoke-direct {p1, p0, p2}, Lvideo/like/bfp$z;-><init>(Lvideo/like/bfp;Lvideo/like/x0b;)V

    iget-object p2, p0, Lvideo/like/bfp;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method
...
...
~~~

### smali_classes3/video/like/v9s.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/v9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/y7l;

    iget-object v1, p0, Lvideo/like/v9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/y7l;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/t9s.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/t9s;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/qq7;

    iget-object v1, p0, Lvideo/like/t9s;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->A(Lvideo/like/cas;)Lvideo/like/pl3;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/qq7;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/video/like/eas.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/cas;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/eas;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 4

    new-instance v0, Lvideo/like/tze;

    iget-object v1, p0, Lvideo/like/eas;->z:Lvideo/like/cas;

    invoke-static {v1}, Lvideo/like/cas;->i(Lvideo/like/cas;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v1}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v3

    invoke-static {v1}, Lvideo/like/cas;->t(Lvideo/like/cas;)Lvideo/like/e5b;

    move-result-object v1

    invoke-direct {v0, v2, v3, v1}, Lvideo/like/tze;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V

    return-object v0
.end method
...
...
~~~

### smali_classes3/com/yy/sdk/service/YYService.smali
~~~smali
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "]"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    const-string v2, "BigoLiveService"

    invoke-virtual {p1, v1, v2}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object p1

    new-instance v1, Lvideo/like/qmm;

    invoke-direct {v1, p1, v0}, Lvideo/like/qmm;-><init>(Landroid/os/PowerManager$WakeLock;Ljava/lang/String;)V

    invoke-virtual {v1}, Lvideo/like/qmm;->z()V

    invoke-virtual {v1}, Lvideo/like/qmm;->x()V

    invoke-virtual {p2}, Lvideo/like/cas;->i2()Lvideo/like/asa;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-interface {p1, v1}, Lvideo/like/asa;->R1(Lvideo/like/qmm;)Z

    move-result p1

    if-nez p1, :cond_2

    invoke-virtual {v1}, Lvideo/like/qmm;->y()V

    :cond_2
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide p1

    iput-wide p1, p0, Lcom/yy/sdk/service/YYService;->z:J

    :cond_3
    return-void
.end method

.method static z(Lcom/yy/sdk/service/YYService;Z)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/vbs;->E()Lvideo/like/chb;

    move-result-object v0

    check-cast v0, Lvideo/like/cas;

    iget-object p0, p0, Lcom/yy/sdk/service/YYService;->y:Ljava/util/concurrent/atomic/AtomicInteger;

    invoke-virtual {p0}, Ljava/util/concurrent/atomic/AtomicInteger;->get()I

    move-result p0

    if-lez p0, :cond_0

    if-eqz p1, :cond_1
...

    :cond_0
    const/4 p0, 0x0

    invoke-virtual {v0, p0}, Lvideo/like/cas;->E(Z)V

...
~~~

### smali_classes3/sg/bigo/live/manager/setting/v.smali
~~~smali
.class public final Lsg/bigo/live/manager/setting/v;
.super Lsg/bigo/live/manager/setting/ISettingManager$z;


# static fields
.field public static final synthetic v:I


# instance fields
.field final w:Lsg/bigo/live/manager/setting/w;

.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/vfa;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 1

    invoke-direct {p0}, Lsg/bigo/live/manager/setting/ISettingManager$z;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/manager/setting/v;->z:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/live/manager/setting/v;->y:Lvideo/like/vfa;

    iput-object p4, p0, Lsg/bigo/live/manager/setting/v;->x:Lvideo/like/e5b;

    new-instance v0, Lsg/bigo/live/manager/setting/w;

    invoke-direct {v0, p1, p2, p3, p4}, Lsg/bigo/live/manager/setting/w;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/hbs;Lvideo/like/e5b;)V

    iput-object v0, p0, Lsg/bigo/live/manager/setting/v;->w:Lsg/bigo/live/manager/setting/w;

    return-void
.end method

.method private static a(ILvideo/like/g6b;)V
    .locals 2

    if-nez p1, :cond_0

    return-void

    :cond_0
    if-nez p0, :cond_1

    :try_start_0
    sget p0, Lvideo/like/sy7;->y:I

    sget-object v0, Lvideo/like/sy7;->v:Ljava/util/HashMap;

    sget-object v1, Lvideo/like/sy7;->b:Ljava/util/HashMap;

...
    invoke-interface {p1, p0, v0, v1}, Lvideo/like/g6b;->df(ILjava/util/HashMap;Ljava/util/HashMap;)V

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    if-ne p0, v0, :cond_2
...

    sget p0, Lvideo/like/sy7;->x:I

    sget-object v0, Lvideo/like/sy7;->u:Ljava/util/HashMap;

    const/4 v1, 0x0

    invoke-interface {p1, p0, v0, v1}, Lvideo/like/g6b;->df(ILjava/util/HashMap;Ljava/util/HashMap;)V

...
    goto :goto_0

    :cond_2
    const/4 v0, 0x2
...
    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result p1

    iput p1, v0, Lvideo/like/isj;->v:I

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object p1

    const/4 v1, 0x0

    invoke-static {p1, v1}, Lm/x/common/utils/Utils;->o(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/isj;->u:Ljava/lang/String;

    new-instance p1, Lsg/bigo/live/manager/setting/v$x;

    invoke-direct {p1, p0, p2}, Lsg/bigo/live/manager/setting/v$x;-><init>(Lsg/bigo/live/manager/setting/v;Lvideo/like/uoa;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object v1, p0, Lsg/bigo/live/manager/setting/v;->x:Lvideo/like/e5b;

    invoke-interface {v1, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final G()Ljava/util/HashMap;
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/manager/setting/v;->w:Lsg/bigo/live/manager/setting/w;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Ljava/util/HashMap;

    iget-object v0, v0, Lsg/bigo/live/manager/setting/w;->b:Ljava/util/HashMap;

    invoke-direct {v1, v0}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    return-object v1
.end method

.method public final S8([Lsg/bigo/live/uid/Uid;ILvideo/like/jfa;)V
    .locals 4

    new-instance v0, Lvideo/like/yii;

    invoke-direct {v0}, Lvideo/like/yii;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/manager/setting/v;->y:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/yii;->c:I

    int-to-byte p2, p2

    iput-byte p2, v0, Lvideo/like/yii;->g:B

    array-length p2, p1
...

    const/4 v1, 0x0
...

    :goto_0
    if-ge v1, p2, :cond_0

    aget-object v2, p1, v1

    iget-object v3, v0, Lvideo/like/yii;->f:Ljava/util/Vector;

    invoke-virtual {v3, v2}, Ljava/util/Vector;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    new-instance p1, Lsg/bigo/live/manager/setting/v$z;

    invoke-direct {p1, p0, p3}, Lsg/bigo/live/manager/setting/v$z;-><init>(Lsg/bigo/live/manager/setting/v;Lvideo/like/jfa;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p2

    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p2

    iget-object p3, p0, Lsg/bigo/live/manager/setting/v;->x:Lvideo/like/e5b;

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final Tc(Lvideo/like/s5b;)V
    .locals 2

    new-instance v0, Lvideo/like/ysi;

    invoke-direct {v0}, Lvideo/like/ysi;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/manager/setting/v;->y:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/ysi;->c:I

    new-instance v1, Lsg/bigo/live/manager/setting/v$y;

    invoke-direct {v1, p0, p1}, Lsg/bigo/live/manager/setting/v$y;-><init>(Lsg/bigo/live/manager/setting/v;Lvideo/like/s5b;)V

    iget-object p1, p0, Lsg/bigo/live/manager/setting/v;->x:Lvideo/like/e5b;

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Ua(ILvideo/like/g6b;)V
    .locals 1

    sget-boolean v0, Lvideo/like/sy7;->z:Z

    if-nez v0, :cond_0

    new-instance v0, Lsg/bigo/live/manager/setting/v$w;

    invoke-direct {v0, p0, p1, p2}, Lsg/bigo/live/manager/setting/v$w;-><init>(Lsg/bigo/live/manager/setting/v;ILvideo/like/g6b;)V
...

    invoke-virtual {p0, v0}, Lsg/bigo/live/manager/setting/v;->f(Lvideo/like/g6b;)V
...

    goto :goto_0

    :cond_0
    invoke-static {p1, p2}, Lsg/bigo/live/manager/setting/v;->a(ILvideo/like/g6b;)V

    :goto_0
    return-void
.end method

.method public final b(Z)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/manager/setting/v;->w:Lsg/bigo/live/manager/setting/w;

    if-eqz p1, :cond_0

    iget-object p1, v0, Lsg/bigo/live/manager/setting/w;->x:Lvideo/like/e5b;

    invoke-interface {p1}, Lvideo/like/e5b;->isConnected()Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x0
...

    invoke-virtual {v0, p1}, Lsg/bigo/live/manager/setting/w;->y(Z)V
...

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :cond_1
    :goto_0
    return-void
.end method

.method public final e()Lsg/bigo/live/manager/setting/w;
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/manager/setting/v;->w:Lsg/bigo/live/manager/setting/w;

    return-object v0
.end method

.method public final f(Lvideo/like/g6b;)V
    .locals 4

    invoke-static {}, Lvideo/like/th4;->z()Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lsg/bigo/live/manager/setting/u;

    invoke-direct {v1, p0, p1}, Lsg/bigo/live/manager/setting/u;-><init>(Lsg/bigo/live/manager/setting/v;Lvideo/like/g6b;)V

    const-wide/16 v2, 0x64

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

...
    return-void
.end method
...
~~~

### smali_classes3/sg/bigo/live/manager/setting/w.smali
~~~smali
.class public final Lsg/bigo/live/manager/setting/w;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/dsa;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/manager/setting/w$z;
    }
.end annotation


# instance fields
.field final b:Ljava/util/HashMap;

.field private u:Lsg/bigo/live/manager/setting/w$z;

.field v:I

.field w:J

.field final x:Lvideo/like/e5b;

.field final y:Lvideo/like/hbs;

.field final z:Lvideo/like/vfa;


# direct methods
.method constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/hbs;Lvideo/like/e5b;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/manager/setting/w;->w:J

    const/4 p1, 0x0

    iput p1, p0, Lsg/bigo/live/manager/setting/w;->v:I

    const/4 p1, 0x0

    iput-object p1, p0, Lsg/bigo/live/manager/setting/w;->u:Lsg/bigo/live/manager/setting/w$z;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/manager/setting/w;->b:Ljava/util/HashMap;

    iput-object p2, p0, Lsg/bigo/live/manager/setting/w;->z:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/live/manager/setting/w;->y:Lvideo/like/hbs;

    new-instance p1, Lsg/bigo/live/manager/setting/x;

    invoke-direct {p1, p0}, Lsg/bigo/live/manager/setting/x;-><init>(Lsg/bigo/live/manager/setting/w;)V

    invoke-virtual {p3, p1}, Lvideo/like/hbs;->H(Lvideo/like/dga;)V

    iput-object p4, p0, Lsg/bigo/live/manager/setting/w;->x:Lvideo/like/e5b;

    sget-object p1, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;

...
    const-string p2, "sdk_config"

    invoke-virtual {p1, p2}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p1

    :try_start_0
    const-string p2, "config"
...

    new-instance p3, Lorg/json/JSONObject;

    invoke-direct {p3}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-interface {p1, p2, p3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result p3

    if-eqz p3, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;
...
    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iput p1, v0, Lvideo/like/cti;->v:I

    new-instance v1, Lsg/bigo/live/manager/setting/z;

    move-object v4, v1

    move-object v5, p0

    move-object v6, p2

    move-object v7, p3

    move-object v8, p4

    move v9, p1

    invoke-direct/range {v4 .. v9}, Lsg/bigo/live/manager/setting/z;-><init>(Lsg/bigo/live/manager/setting/w;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p1

    iget-object p2, p0, Lsg/bigo/live/manager/setting/w;->x:Lvideo/like/e5b;

    invoke-interface {p2, v0, v1, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/n95.smali
~~~smali
.implements Lvideo/like/dha;


# instance fields
.field private x:Lsg/bigo/protox/y;

.field private y:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/n95;->z:Landroid/content/Context;

    return-void
.end method

.method static synthetic x(Lvideo/like/n95;)Lsg/bigo/protox/y;
    .locals 0

    iget-object p0, p0, Lvideo/like/n95;->x:Lsg/bigo/protox/y;

    return-object p0
.end method

.method static synthetic y(Lvideo/like/n95;)Lvideo/like/e5b;
    .locals 0

    iget-object p0, p0, Lvideo/like/n95;->y:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

    return-object p0
.end method

.method static synthetic z(Lvideo/like/n95;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lvideo/like/n95;->z:Landroid/content/Context;

    return-object p0
.end method


# virtual methods
.method public final u(Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;Lsg/bigo/protox/y;Lvideo/like/m2l;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/n95;->y:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

    iput-object p2, p0, Lvideo/like/n95;->x:Lsg/bigo/protox/y;

    new-instance p1, Lvideo/like/m95;

    invoke-direct {p1, p0, p3}, Lvideo/like/m95;-><init>(Lvideo/like/n95;Lvideo/like/m2l;)V

    invoke-virtual {p2, p1}, Lsg/bigo/protox/y;->x(Lvideo/like/gsa;)V

    return-void
.end method

.method public final v()V
    .locals 1

    iget-object v0, p0, Lvideo/like/n95;->z:Landroid/content/Context;

    invoke-static {v0}, Lsg/bigo/sdk/network/util/y;->c(Landroid/content/Context;)V

    return-void
.end method

.method public final w(B)V
...
~~~

### smali_classes6/video/like/aw1.smali
~~~smali

    sput-object v0, Lvideo/like/aw1;->y:Lvideo/like/aw1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lvideo/like/kcl;

    invoke-direct {v0}, Lvideo/like/kcl;-><init>()V

    iput-object v0, p0, Lvideo/like/aw1;->z:Lvideo/like/kcl;

    return-void
.end method

.method public static z()Lvideo/like/aw1;
    .locals 1

    sget-object v0, Lvideo/like/aw1;->y:Lvideo/like/aw1;

    return-object v0
.end method


# virtual methods
.method public final x(Landroid/content/Context;Lvideo/like/asa;Lvideo/like/asa;Lvideo/like/pl3;)V
    .locals 1

    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;

    move-result-object v0

    if-nez v0, :cond_0

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-static {p1}, Lvideo/like/j8l;->j(Landroid/content/Context;)V

    :cond_0
    new-instance p1, Lvideo/like/jk3;

    invoke-direct {p1, p4}, Lvideo/like/jk3;-><init>(Lvideo/like/pl3;)V

    iget-object p4, p0, Lvideo/like/aw1;->z:Lvideo/like/kcl;

    invoke-virtual {p4, p2, p3, p1}, Lvideo/like/kcl;->x(Lvideo/like/asa;Lvideo/like/asa;Lvideo/like/jk3;)V

    new-instance p4, Lvideo/like/rbl;

    invoke-direct {p4, p3, p1}, Lvideo/like/rbl;-><init>(Lvideo/like/e5b;Lvideo/like/jk3;)V

    invoke-interface {p2, p4}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    return-void
.end method

.method public final y()Lvideo/like/kcl;
    .locals 1

    iget-object v0, p0, Lvideo/like/aw1;->z:Lvideo/like/kcl;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-object v0
.end method
...
...
...
...
~~~

### smali_classes6/video/like/ssd.smali
~~~smali
.class public final Lvideo/like/ssd;
.super Lvideo/like/xtd;


# instance fields
.field private f:Lvideo/like/vfa;

.field private g:Lvideo/like/fda;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/ssd;->f:Lvideo/like/vfa;

    iput-object p5, p0, Lvideo/like/ssd;->g:Lvideo/like/fda;

    return-void
.end method

.method static synthetic f(Lvideo/like/ssd;Lvideo/like/zhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/ssd;->g(Lvideo/like/zhi;)V

    return-void
.end method

.method private g(Lvideo/like/zhi;)V
    .locals 8

    invoke-virtual {p1}, Lvideo/like/zhi;->toString()Ljava/lang/String;

    iget v0, p1, Lvideo/like/zhi;->z:I

    const/16 v1, 0xc8

    const-string v2, "result_code"

    if-ne v0, v1, :cond_3

    iget-object v0, p1, Lvideo/like/zhi;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

...
    return-void
.end method

.method public final e()V
    .locals 1

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 2

    new-instance v0, Lvideo/like/yhi;

    invoke-direct {v0}, Lvideo/like/yhi;-><init>()V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    iput v1, v0, Lvideo/like/yhi;->z:I

    iget-object v1, p0, Lvideo/like/ssd;->f:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/yhi;->y:I

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v1

    iget-object v1, v1, Lvideo/like/ci0;->f:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/yhi;->x:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v1}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/yhi;->w:Ljava/lang/String;

    const-string v1, ""

    iput-object v1, v0, Lvideo/like/yhi;->v:Ljava/lang/String;

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v1

    iget-short v1, v1, Lvideo/like/ci0;->e:S

    iput-short v1, v0, Lvideo/like/yhi;->u:S
...

    return-object v0
...
    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/yhi;

    invoke-virtual {v2}, Lvideo/like/yhi;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x101f01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    new-instance v1, Lvideo/like/ssd$z;

    invoke-direct {v1, p0}, Lvideo/like/ssd$z;-><init>(Lvideo/like/ssd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/yhi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/xtd.smali
~~~smali
.class public abstract Lvideo/like/xtd;
.super Lvideo/like/kh1;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/kh1;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    return-void
.end method


# virtual methods
.method public final v()V
    .locals 2

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v0

    iget-object v1, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lvideo/like/q8n;->I(Ljava/lang/String;)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/lem.smali
~~~smali
.class public final Lvideo/like/lem;
.super Lvideo/like/f8b$z;


# static fields
.field public static final synthetic z:I


# direct methods
.method public constructor <init>(Lvideo/like/vfa;Lvideo/like/asa;)V
    .locals 2

    invoke-direct {p0}, Lvideo/like/f8b$z;-><init>()V

    sget-boolean v0, Lvideo/like/ibs;->z:Z

    const/16 v1, 0x30

    sput v1, Lvideo/like/cwd;->y:I

    sput-boolean v0, Lvideo/like/cwd;->z:Z

    const-string v0, ""

    sput-object v0, Lvideo/like/cwd;->x:Ljava/lang/String;

    new-instance v0, Lvideo/like/n6n;

    invoke-direct {v0}, Lvideo/like/n6n;-><init>()V

    invoke-static {p1, p2, v0}, Lvideo/like/dwd;->b(Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/n6n;)V

    return-void
.end method


# virtual methods
.method public final t5(Ljava/lang/String;)Landroid/os/IBinder;
    .locals 0

    invoke-static {p1}, Lvideo/like/dwd;->x(Ljava/lang/String;)Landroid/os/Binder;

    move-result-object p1

    return-object p1
.end method
...
...
~~~

### smali_classes6/video/like/jud.smali
~~~smali
.class public final Lvideo/like/jud;
.super Lvideo/like/xtd;


# instance fields
.field private f:Lvideo/like/vfa;

.field private g:Lvideo/like/fda;

.field private h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/jud;->f:Lvideo/like/vfa;

    iput-object p5, p0, Lvideo/like/jud;->g:Lvideo/like/fda;

    return-void
.end method

.method static synthetic f(Lvideo/like/jud;Lvideo/like/pqj;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/jud;->g(Lvideo/like/pqj;)V

    return-void
.end method

.method private g(Lvideo/like/pqj;)V
    .locals 10

    invoke-virtual {p1}, Lvideo/like/pqj;->toString()Ljava/lang/String;

    iget v0, p1, Lvideo/like/pqj;->z:I

    iget-object v1, p0, Lvideo/like/jud;->f:Lvideo/like/vfa;

    const/16 v2, 0xc8

    const-string v3, "LbsVisitorLogin"

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    if-ne v0, v2, :cond_4

    iget-object v0, p1, Lvideo/like/pqj;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

...
    if-eqz v5, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvideo/like/mb2;

    invoke-virtual {v5}, Lvideo/like/mb2;->toString()Ljava/lang/String;

    goto :goto_0

    :cond_0
    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->b()Lcom/yy/sdk/config/NetworkData;

    move-result-object v2

    invoke-interface {v2}, Lvideo/like/vza;->getLinkdAddressPool()Lsg/bigo/svcapi/network/z;

    move-result-object v2

    invoke-static {v0}, Lvideo/like/oph;->z(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v0

    check-cast v2, Lsg/bigo/sdk/network/linkd/LinkdAddressPool;

    invoke-virtual {v2, v0}, Lsg/bigo/sdk/network/linkd/LinkdAddressPool;->i(Ljava/util/ArrayList;)V
...
    div-long/2addr v5, v7

    long-to-int v3, v5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    invoke-virtual {v1, v3, v5, v6}, Lvideo/like/pl3;->l(IJ)V

    iget v3, p1, Lvideo/like/pqj;->x:I

    if-gtz v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1, v3}, Lvideo/like/pl3;->j(I)V

    :goto_2
    iget v3, p1, Lvideo/like/pqj;->u:I

    invoke-virtual {v1, v3}, Lvideo/like/pl3;->k(I)V

    invoke-virtual {v1}, Lvideo/like/pl3;->h()V

    iget-short v1, p1, Lvideo/like/pqj;->f:S

    iget-object v3, p1, Lvideo/like/pqj;->g:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v1, v3}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    iget-short v1, p1, Lvideo/like/pqj;->h:S

    iget-object v3, p1, Lvideo/like/pqj;->i:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v1, v3}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v4}, Lvideo/like/ira;->O()I

    move-result v1

    invoke-interface {v4}, Lvideo/like/ira;->a0()Z

    move-result v3

    if-eqz v3, :cond_3

    :goto_3
    move v9, v1

    goto :goto_4

    :cond_3
    iget v1, p1, Lvideo/like/pqj;->u:I

    goto :goto_3

    :goto_4
    iget-object v4, p0, Lvideo/like/jud;->h:Ljava/lang/String;

    iget-short v5, p1, Lvideo/like/pqj;->j:S

    iget-object v6, p1, Lvideo/like/pqj;->k:Ljava/util/LinkedHashMap;

    iget-short v7, p1, Lvideo/like/pqj;->l:S

    iget v8, p1, Lvideo/like/pqj;->m:I

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface/range {v3 .. v9}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    iget-object v1, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

...
    iget-byte p1, p1, Lvideo/like/pqj;->n:B

    invoke-static {p1, v1}, Lsg/bigo/sdk/network/util/y;->a(ILandroid/content/Context;)V

    iget-object p1, p0, Lvideo/like/jud;->g:Lvideo/like/fda;

...
    if-eqz p1, :cond_8

...
    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

...
    const-string v3, "result_code"

    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v2, "account_changed"

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-interface {p1, v1}, Lvideo/like/fda;->onResult(Landroid/os/Bundle;)V

    goto :goto_5

    :cond_4
    const/16 p1, 0x228

    if-ne v0, p1, :cond_5

    const-string p1, "login visitor account bug service unavailable"

    invoke-static {v3, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    invoke-interface {v4}, Lvideo/like/ira;->U()V

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->F()V

...
    const/16 p1, 0x10

...
    invoke-direct {p0, p1}, Lvideo/like/jud;->h(I)V

    goto :goto_5

    :cond_5
    const/16 p1, 0x20f

    if-ne v0, p1, :cond_6

    const/16 p1, 0x16

    invoke-direct {p0, p1}, Lvideo/like/jud;->h(I)V

    goto :goto_5

    :cond_6
    const/16 p1, 0xa

    if-ne v0, p1, :cond_7

    const/16 p1, 0x2b

    invoke-direct {p0, p1}, Lvideo/like/jud;->h(I)V

    goto :goto_5

    :cond_7
    invoke-direct {p0, v0}, Lvideo/like/jud;->h(I)V

    :cond_8
    :goto_5
    return-void
.end method

.method private h(I)V
    .locals 2

...
    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/pqj;

    invoke-direct {v0}, Lvideo/like/pqj;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 8

    new-instance v0, Lvideo/like/oqj;

    invoke-direct {v0}, Lvideo/like/oqj;-><init>()V

    iget-object v1, p0, Lvideo/like/jud;->f:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v2

    iput v2, v0, Lvideo/like/oqj;->z:I

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2}, Lvideo/like/e5b;->g()I

    move-result v3

    iput v3, v0, Lvideo/like/oqj;->y:I

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v3, 0x30

    iput v3, v0, Lvideo/like/oqj;->x:I

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v3

    iget-object v3, v3, Lvideo/like/ci0;->f:Ljava/lang/String;

    iput-object v3, v0, Lvideo/like/oqj;->w:Ljava/lang/String;

    iget-object v3, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v3}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v0, Lvideo/like/oqj;->v:Ljava/lang/String;

    invoke-virtual {v1}, Lvideo/like/pl3;->w()[B

    move-result-object v1

    iput-object v1, v0, Lvideo/like/oqj;->u:[B

    invoke-interface {v2}, Lvideo/like/ira;->j()S

    move-result v1

    iput-short v1, v0, Lvideo/like/oqj;->b:S

    invoke-interface {v2}, Lvideo/like/ira;->C()S

    move-result v1
...

    iput-short v1, v0, Lvideo/like/oqj;->c:S
...

    invoke-static {v3}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v1

    invoke-static {v3}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v4, v3}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, Lvideo/like/jud;->h:Ljava/lang/String;

    const/4 v1, 0x0

    const/4 v5, 0x3

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v7, 0x5

    if-lt v6, v7, :cond_0

    invoke-virtual {v4, v1, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;
...

    move-result-object v4

    goto :goto_0

    :cond_0
...
    const-string v6, ""

    move-object v4, v6

    :goto_0
    iget-object v7, p0, Lvideo/like/jud;->h:Ljava/lang/String;

    invoke-interface {v2, v7}, Lvideo/like/ira;->getHardCodeProxyConfig(Ljava/lang/String;)[I

    move-result-object v2

    if-eqz v2, :cond_1

    array-length v7, v2

    if-ne v7, v5, :cond_1

    const/4 v5, 0x2

    aget v5, v2, v5

    iput v5, v0, Lvideo/like/oqj;->d:I

    aget v1, v2, v1

    int-to-short v1, v1

    iput-short v1, v0, Lvideo/like/oqj;->f:S

    const/4 v1, 0x1

    aget v1, v2, v1

    iput v1, v0, Lvideo/like/oqj;->g:I

    :cond_1
    iput-object v6, v0, Lvideo/like/oqj;->h:Ljava/lang/String;

    iput-object v4, v0, Lvideo/like/oqj;->i:Ljava/lang/String;

    invoke-static {v3}, Lvideo/like/oph;->y(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/oqj;->j:Ljava/lang/String;

    invoke-static {}, Lvideo/like/h33;->z()B

    move-result v1

    iput-byte v1, v0, Lvideo/like/oqj;->k:B

...
    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/oqj;

    invoke-virtual {v2}, Lvideo/like/oqj;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x10ce01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    new-instance v1, Lvideo/like/jud$z;

    invoke-direct {v1, p0}, Lvideo/like/jud$z;-><init>(Lvideo/like/jud;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/oqj;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/htd.smali
~~~smali
.class public final Lvideo/like/htd;
.super Lvideo/like/xtd;


# static fields
.field private static m:Z


# instance fields
.field private f:Lvideo/like/fda;

.field private g:Lvideo/like/vfa;

.field private h:Ljava/lang/String;

.field private i:Ljava/lang/String;

.field private j:I

.field private k:I

.field private l:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/htd;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/htd;->g:Lvideo/like/vfa;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {p2}, Lvideo/like/mnq;->k(Landroid/content/Context;)I

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p2, ""

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lvideo/like/htd;->h:Ljava/lang/String;

    iput-object p6, p0, Lvideo/like/htd;->i:Ljava/lang/String;

    iput p7, p0, Lvideo/like/htd;->l:I

    return-void
.end method

.method static synthetic f(Lvideo/like/htd;Lvideo/like/q2j;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/htd;->g(Lvideo/like/q2j;)V

    return-void
.end method

.method private g(Lvideo/like/q2j;)V
    .locals 7

    new-instance v0, Ljava/lang/StringBuilder;
...

.method public final e()V
    .locals 1

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/q2j;

    invoke-direct {v0}, Lvideo/like/q2j;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 3

    new-instance v0, Lvideo/like/p2j;

    invoke-direct {v0}, Lvideo/like/p2j;-><init>()V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    iput v1, v0, Lvideo/like/p2j;->y:I

    iget-object v1, p0, Lvideo/like/htd;->g:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/p2j;->w:I

    invoke-virtual {v1}, Lvideo/like/pl3;->v()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lvideo/like/p2j;->z:Ljava/lang/String;

    iget-object v2, p0, Lvideo/like/htd;->h:Ljava/lang/String;

    iput-object v2, v0, Lvideo/like/p2j;->v:Ljava/lang/String;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/p2j;->x:I

    const-string v1, "0"

    iput-object v1, v0, Lvideo/like/p2j;->b:Ljava/lang/String;

    sget-object v1, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/p2j;->u:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/htd;->i:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/p2j;->c:Ljava/lang/String;
...

    iget v1, p0, Lvideo/like/htd;->j:I
...
    invoke-static {v3, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v2

    move-object v3, v1

    check-cast v3, Lvideo/like/p2j;

    invoke-virtual {v3}, Lvideo/like/p2j;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const v6, 0x102c01

    invoke-virtual {v2, v6, v4, v5, v0}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v0, Lvideo/like/htd$z;

    invoke-direct {v0, p0}, Lvideo/like/htd$z;-><init>(Lvideo/like/htd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v1, v0}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/p2j;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/vsd.smali
~~~smali
.class public final Lvideo/like/vsd;
.super Lvideo/like/xtd;


# instance fields
.field private f:I

.field private g:Ljava/lang/String;

.field private h:Lvideo/like/fda;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/gh1;Ljava/lang/String;Lvideo/like/fda;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object p1

    iget p1, p1, Lvideo/like/ci0;->x:I

    iput p1, p0, Lvideo/like/vsd;->f:I

    iput-object p4, p0, Lvideo/like/vsd;->g:Ljava/lang/String;

    iput-object p5, p0, Lvideo/like/vsd;->h:Lvideo/like/fda;

    return-void
.end method

.method static f(Lvideo/like/vsd;Lvideo/like/oli;)V
    .locals 1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget p1, p1, Lvideo/like/oli;->w:I

    iget-object p0, p0, Lvideo/like/vsd;->h:Lvideo/like/fda;

    if-eqz p0, :cond_0

    const-string v0, "result_code"

    invoke-static {v0, p1, p0}, Lvideo/like/my;->y(Ljava/lang/String;ILvideo/like/fda;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final d()V
    .locals 3

    const-string v0, "LbsCheckOneKeyRegStatus"

    const-string v1, "LbsCheckOneKeyRegStatus.onFailed"

...
    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x104a01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/n1l$z;

    invoke-direct {v1}, Lvideo/like/n1l$z;-><init>()V

    invoke-static {}, Lvideo/like/bds;->x()I

    move-result v3

    invoke-virtual {v1, v3}, Lvideo/like/n1l$z;->e(I)V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    new-instance v3, Lvideo/like/vsd$z;

    invoke-direct {v3, p0}, Lvideo/like/vsd$z;-><init>(Lvideo/like/vsd;)V

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v4, v0, v3, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-virtual {v2}, Lvideo/like/nli;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/rbl.smali
~~~smali
.class public final Lvideo/like/rbl;
.super Lvideo/like/t5e;

# interfaces
.implements Lvideo/like/dsa;


# static fields
.field public static final synthetic b:I


# instance fields
.field private u:Lvideo/like/e5b;


# direct methods
.method public constructor <init>(Lvideo/like/e5b;Lvideo/like/jk3;)V
    .locals 0

    invoke-direct {p0, p2}, Lvideo/like/t5e;-><init>(Lvideo/like/jk3;)V

    new-instance p2, Lvideo/like/rbl$y;

    invoke-direct {p2, p0}, Lvideo/like/rbl$y;-><init>(Lvideo/like/rbl;)V

    iput-object p1, p0, Lvideo/like/rbl;->u:Lvideo/like/e5b;

    invoke-interface {p1, p2}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method static synthetic f(Lvideo/like/rbl;)Lvideo/like/e5b;
    .locals 0

    iget-object p0, p0, Lvideo/like/rbl;->u:Lvideo/like/e5b;

    return-object p0
.end method


# virtual methods
.method protected final e(I)V
    .locals 5

    new-instance v0, Lvideo/like/k1j;

    invoke-direct {v0}, Lvideo/like/k1j;-><init>()V

    iget-object v1, p0, Lvideo/like/t5e;->z:Lvideo/like/jk3;

    invoke-virtual {v1}, Lvideo/like/jk3;->y()V

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/k1j;->z:I

...
    invoke-virtual {v1}, Lvideo/like/jk3;->v()I

    move-result v1

...
    iput v1, v0, Lvideo/like/k1j;->y:I

    const/16 v1, 0xa

    iput v1, v0, Lvideo/like/k1j;->w:I

    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;

    move-result-object v1
...

    sget v2, Lvideo/like/mnq;->u:I
...

    if-nez v1, :cond_0

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

...
    goto :goto_0

    :cond_0
...
    goto :goto_1

    :cond_3
    const-string v2, "zh-Hant"

    goto :goto_1

    :cond_4
    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    const-string v3, "in"

    invoke-virtual {v1, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    const-string v2, "id_ID"

    :cond_5
    :goto_1
    iput-object v2, v0, Lvideo/like/k1j;->v:Ljava/lang/String;

    new-instance v1, Lvideo/like/rbl$z;

    invoke-direct {v1, p0, p1, v0}, Lvideo/like/rbl$z;-><init>(Lvideo/like/rbl;ILvideo/like/k1j;)V

    iget-object p1, p0, Lvideo/like/rbl;->u:Lvideo/like/e5b;

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "pullOfflineMessage req{"

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "}."

    const-string v1, "bigo-push"

    invoke-static {p1, v0, v1}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final onLinkdConnCookieChanged(I[B)V
    .locals 0

    return-void
.end method

.method public final onLinkdConnStat(I)V
    .locals 1

    const/4 v0, 0x2

    if-ne v0, p1, :cond_0

    invoke-virtual {p0}, Lvideo/like/t5e;->u()V

    invoke-virtual {p0}, Lvideo/like/t5e;->c()V

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Lvideo/like/t5e;->d()V

    :goto_0
    return-void
...
.end method

...

    check-cast v3, Lvideo/like/fbl;

    new-instance v4, Lvideo/like/sqn;

    invoke-direct {v4}, Lvideo/like/sqn;-><init>()V

    iget v5, v3, Lvideo/like/fbl;->y:I

    int-to-byte v5, v5

    iput-byte v5, v4, Lvideo/like/sqn;->y:B

    iget v5, v3, Lvideo/like/fbl;->b:I

    iput v5, v4, Lvideo/like/sqn;->z:I

    iget-object v5, v0, Lvideo/like/j1j;->w:Ljava/util/HashMap;

    iget-wide v6, v3, Lvideo/like/fbl;->v:J

    invoke-static {v6, v7}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v5, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_0
    iget-object v2, p0, Lvideo/like/rbl;->u:Lvideo/like/e5b;

    invoke-interface {v2}, Lvideo/like/e5b;->isConnected()Z

    move-result v3

    if-nez v3, :cond_1

    return-void

    :cond_1
    invoke-interface {v2, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "ackPushMessage ack{"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, "}."

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "bigo-push"

    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;

    move-result-object v0

    invoke-virtual {v1}, Lvideo/like/jk3;->w()Lsg/bigo/sdk/push/UidWrapper;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lvideo/like/rm4;->b(Landroid/content/Context;Lsg/bigo/sdk/push/UidWrapper;Ljava/util/LinkedHashSet;)V

    return-void
.end method
...

.method protected final w(IIIIIJ)V
...
    .locals 8

    new-instance v0, Lvideo/like/rmi;

    invoke-direct {v0}, Lvideo/like/rmi;-><init>()V

    iget-object v1, p0, Lvideo/like/t5e;->z:Lvideo/like/jk3;

    invoke-virtual {v1}, Lvideo/like/jk3;->y()V
...

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/rmi;->z:I

    iput p3, v0, Lvideo/like/rmi;->y:I

    iput p4, v0, Lvideo/like/rmi;->x:I

    invoke-virtual {v1}, Lvideo/like/jk3;->v()I

    move-result p3

    iput p3, v0, Lvideo/like/rmi;->w:I

    iput-wide p6, v0, Lvideo/like/rmi;->v:J

    iput p5, v0, Lvideo/like/rmi;->u:I

    iget-object p3, p0, Lvideo/like/rbl;->u:Lvideo/like/e5b;

    invoke-interface {p3, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "ackOnlinePushMessage, type="

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p4, ", subType="

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p4, ", "

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    const-string p4, "bigo-push"

    invoke-static {p4, p3}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v1}, Lvideo/like/jk3;->w()Lsg/bigo/sdk/push/UidWrapper;

    move-result-object v3

    move v4, p1

    move v5, p2

    move-wide v6, p6
...

    invoke-static/range {v2 .. v7}, Lvideo/like/rm4;->a(Landroid/content/Context;Lsg/bigo/sdk/push/UidWrapper;IIJ)V
...
~~~

### smali_classes6/video/like/r7n.smali
~~~smali
# instance fields
.field final synthetic x:Lvideo/like/v6n;

.field final synthetic y:I

.field final synthetic z:J


# direct methods
.method constructor <init>(Lvideo/like/v6n;JI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/r7n;->x:Lvideo/like/v6n;

    iput-wide p2, p0, Lvideo/like/r7n;->z:J

    iput p4, p0, Lvideo/like/r7n;->y:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 8

    iget-object v0, p0, Lvideo/like/r7n;->x:Lvideo/like/v6n;

    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v1

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    iget v2, p0, Lvideo/like/r7n;->y:I

    const-string v3, "imsdk-group"

    iget-wide v4, p0, Lvideo/like/r7n;->z:J

    if-eqz v1, :cond_2

    invoke-static {v0}, Lvideo/like/v6n;->x(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v1

    const/4 v6, 0x0

    invoke-virtual {v1, v4, v5, v6}, Lvideo/like/hpf;->u(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/LinkedList;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    invoke-static {v0}, Lvideo/like/v6n;->x(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v6

    invoke-virtual {v6, v4, v5, v1}, Lvideo/like/hpf;->k(JLjava/lang/Object;)V

    :cond_0
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v6

...
    const/4 v7, 0x2

    if-lt v6, v7, :cond_1

...
~~~

### smali_classes6/video/like/u5m.smali
~~~smali
.class public final Lvideo/like/u5m;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvideo/like/u5m$z;,
        Lvideo/like/u5m$y;
    }
.end annotation


# instance fields
.field private x:Landroid/util/SparseArray;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Landroid/util/SparseArray<",
            "Lvideo/like/u5m$y;",
            ">;"
        }
    .end annotation
.end field

.field private y:Landroid/os/Handler;

.field private z:Lvideo/like/e5b;


# direct methods
.method public constructor <init>(Lvideo/like/e5b;Landroid/os/Handler;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/u5m;->z:Lvideo/like/e5b;

    iput-object p2, p0, Lvideo/like/u5m;->y:Landroid/os/Handler;

    new-instance p1, Landroid/util/SparseArray;

    invoke-direct {p1}, Landroid/util/SparseArray;-><init>()V

    iput-object p1, p0, Lvideo/like/u5m;->x:Landroid/util/SparseArray;

    return-void
.end method

.method static synthetic z(Lvideo/like/u5m;)Landroid/util/SparseArray;
    .locals 0

    iget-object p0, p0, Lvideo/like/u5m;->x:Landroid/util/SparseArray;

    return-object p0
.end method


# virtual methods
.method public final w(I)V
    .locals 2

    iget-object v0, p0, Lvideo/like/u5m;->x:Landroid/util/SparseArray;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lvideo/like/u5m;->x:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->get(I)Ljava/lang/Object;

    move-result-object v1
...

    check-cast v1, Lvideo/like/u5m$y;

    if-eqz v1, :cond_0
...

    iget-object v1, p0, Lvideo/like/u5m;->x:Landroid/util/SparseArray;

    invoke-virtual {v1, p1}, Landroid/util/SparseArray;->remove(I)V

...
    iget-object v0, p0, Lvideo/like/u5m;->y:Landroid/os/Handler;

    new-instance v1, Lvideo/like/t5m;

    invoke-direct {v1, p0, p1, p2}, Lvideo/like/t5m;-><init>(Lvideo/like/u5m;Lvideo/like/u5m$y;Lvideo/like/u5m$z;)V

    const p1, 0xafc8

    int-to-long p1, p1

    invoke-virtual {v0, v1, p1, p2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final y()Lvideo/like/u5m$y;
    .locals 2

    new-instance v0, Lvideo/like/u5m$y;

    iget-object v1, p0, Lvideo/like/u5m;->z:Lvideo/like/e5b;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    invoke-direct {v0, v1}, Lvideo/like/u5m$y;-><init>(I)V

    return-object v0
.end method
...
...
~~~

### smali_classes6/video/like/am3$z.smali
~~~smali
.class final Lvideo/like/am3$z;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/am3;-><init>(Landroid/content/Context;Lvideo/like/fbb;Lvideo/like/vfa;Lvideo/like/e5b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/am3;


# direct methods
.method constructor <init>(Lvideo/like/am3;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/am3$z;->z:Lvideo/like/am3;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lvideo/like/am3$z;->z:Lvideo/like/am3;

    invoke-static {v0}, Lvideo/like/am3;->y(Lvideo/like/am3;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lvideo/like/am3$z;->z:Lvideo/like/am3;

    invoke-static {v1}, Lvideo/like/am3;->x(Lvideo/like/am3;)V

    monitor-exit v0

    return-void
...
~~~

### smali_classes6/video/like/iud.smali
~~~smali
        }
    .end annotation
.end field

.field private q:Lvideo/like/fda;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;ILjava/lang/String;J[B[B[BBIBILjava/util/HashMap;Lvideo/like/fda;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lvideo/like/wtd;",
            "I",
            "Ljava/lang/String;",
            "J[B[B[BBIBI",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Lvideo/like/fda;",
            ")V"
        }
    .end annotation

    move-object v0, p0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    move v1, p4

    iput v1, v0, Lvideo/like/iud;->f:I

    move-object v1, p5

    iput-object v1, v0, Lvideo/like/iud;->g:Ljava/lang/String;

    move-wide v1, p6

    iput-wide v1, v0, Lvideo/like/iud;->h:J

    move-object v1, p8

    iput-object v1, v0, Lvideo/like/iud;->i:[B

    move-object v1, p9

    iput-object v1, v0, Lvideo/like/iud;->j:[B

    move-object v1, p10

    iput-object v1, v0, Lvideo/like/iud;->k:[B

    move v1, p11

    iput-byte v1, v0, Lvideo/like/iud;->l:B

    move-object/from16 v1, p16

    iput-object v1, v0, Lvideo/like/iud;->q:Lvideo/like/fda;

    move v1, p12

    iput v1, v0, Lvideo/like/iud;->m:I

    move/from16 v1, p13

    iput-byte v1, v0, Lvideo/like/iud;->n:B

    move/from16 v1, p14

    iput v1, v0, Lvideo/like/iud;->o:I
...

    if-ne p1, v0, :cond_0

    invoke-direct {p0, v1}, Lvideo/like/iud;->g(I)V

    goto :goto_0

    :cond_0
    invoke-direct {p0, p1}, Lvideo/like/iud;->g(I)V

    :goto_0
    const/4 p1, 0x1

    return p1

    :cond_1
    return v1
.end method

.method public final z()I
    .locals 3

    invoke-virtual {p0}, Lvideo/like/iud;->w()Lvideo/like/k5b;

    move-result-object v0

    new-instance v1, Lvideo/like/iud$z;

    invoke-direct {v1, p0}, Lvideo/like/iud$z;-><init>(Lvideo/like/iud;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    check-cast v0, Lvideo/like/jtj;

    invoke-virtual {v0}, Lvideo/like/jtj;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/y6n.smali
~~~smali
    move-result-object v1

    invoke-static {v1}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    :cond_0
    invoke-static {v0}, Lvideo/like/v6n;->y(Lvideo/like/v6n;)Ljava/util/LinkedList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/LinkedList;->removeFirst()Ljava/lang/Object;

    invoke-static {v0}, Lvideo/like/v6n;->y(Lvideo/like/v6n;)Ljava/util/LinkedList;

    move-result-object v1

    invoke-static {v1}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v1

    if-eqz v1, :cond_1

    return-void

    :cond_1
    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v1

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    if-nez v1, :cond_2

    return-void

    :cond_2
    invoke-static {v0}, Lvideo/like/v6n;->y(Lvideo/like/v6n;)Ljava/util/LinkedList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvideo/like/wg9;

    const-wide/16 v2, 0x0

    iget-object v1, v1, Lvideo/like/wg9;->y:Ljava/util/Set;

    invoke-static {v0, v2, v3, v1}, Lvideo/like/v6n;->A(Lvideo/like/v6n;JLjava/util/Set;)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/qdm.smali
~~~smali
.class public final Lvideo/like/qdm;
.super Ljava/lang/Object;


# instance fields
.field private y:Lvideo/like/asa;

.field private z:Lvideo/like/vfa;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lvideo/like/qdm;->z:Lvideo/like/vfa;

    iput-object p3, p0, Lvideo/like/qdm;->y:Lvideo/like/asa;

    return-void
.end method


# virtual methods
.method public final z(ZLvideo/like/ava;)V
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "fetchMyRoom game uid:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lvideo/like/qdm;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "RoomProXLog"

...
    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lvideo/like/uqj;

    invoke-direct {v0}, Lvideo/like/uqj;-><init>()V

...
    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/uqj;->y:I

    new-instance v1, Lvideo/like/qdm$z;
...

    invoke-direct {v1, p0, p2}, Lvideo/like/qdm$z;-><init>(Lvideo/like/qdm;Lvideo/like/ava;)V

    iget-object p2, p0, Lvideo/like/qdm;->y:Lvideo/like/asa;

    if-eqz p1, :cond_0

    invoke-interface {p2, v0, v1}, Lvideo/like/e5b;->A(Lvideo/like/k5b;Lvideo/like/t4m;)V

    goto :goto_0

    :cond_0
    invoke-interface {p2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    :goto_0
    return-void
.end method
...
...
...
~~~

### smali_classes6/video/like/v6n.smali
~~~smali
.class public final Lvideo/like/v6n;
.super Lvideo/like/q9b$z;

# interfaces
.implements Lvideo/like/dsa;


# static fields
.field private static k:Lvideo/like/v6n;

.field public static final synthetic l:I


# instance fields
.field private b:Lvideo/like/vfa;

.field private c:Lvideo/like/asa;

.field private final d:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Lvideo/like/wg9;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Lvideo/like/hpf;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvideo/like/hpf<",
            "Ljava/util/LinkedList<",
            "Lvideo/like/dg9;",
            ">;>;"
        }
    .end annotation
.end field

.field private final g:Lvideo/like/hpf;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvideo/like/hpf<",
            "Ljava/util/LinkedList<",
            "Lvideo/like/ah9;",
            ">;>;"
        }
    .end annotation
.end field

.field private final h:Lvideo/like/hpf;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvideo/like/hpf<",
            "Lvideo/like/xf9;",
            ">;"
        }
    .end annotation
.end field

.field private i:J
...

.field private j:Z

.field private u:Lsg/bigo/sdk/message/service/i;

.field private v:Landroid/content/Context;

.field private w:I

.field private x:Lvideo/like/sna;

.field private y:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lsg/bigo/sdk/message/service/i;Lvideo/like/vfa;Lvideo/like/asa;)V
    .locals 2

    invoke-direct {p0}, Lvideo/like/q9b$z;-><init>()V

    const/16 v0, 0x64

    iput v0, p0, Lvideo/like/v6n;->y:I

    const/4 v0, 0x0

    iput-object v0, p0, Lvideo/like/v6n;->x:Lvideo/like/sna;

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lvideo/like/v6n;->i:J

    const/4 v0, 0x0

    iput-boolean v0, p0, Lvideo/like/v6n;->j:Z

    sput-object p0, Lvideo/like/v6n;->k:Lvideo/like/v6n;

    iput-object p1, p0, Lvideo/like/v6n;->v:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/v6n;->u:Lsg/bigo/sdk/message/service/i;

    iput-object p3, p0, Lvideo/like/v6n;->b:Lvideo/like/vfa;

    iput-object p4, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p1, Ljava/util/LinkedList;

    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    iput-object p1, p0, Lvideo/like/v6n;->d:Ljava/util/LinkedList;

    new-instance p1, Lvideo/like/hpf;

    invoke-direct {p1}, Lvideo/like/hpf;-><init>()V

    iput-object p1, p0, Lvideo/like/v6n;->f:Lvideo/like/hpf;

    new-instance p1, Lvideo/like/hpf;

...
    invoke-direct {p1}, Lvideo/like/hpf;-><init>()V

    iput-object p1, p0, Lvideo/like/v6n;->g:Lvideo/like/hpf;

    new-instance p1, Lvideo/like/hpf;

    invoke-direct {p1}, Lvideo/like/hpf;-><init>()V

    iput-object p1, p0, Lvideo/like/v6n;->h:Lvideo/like/hpf;

    return-void
.end method

.method static A(Lvideo/like/v6n;JLjava/util/Set;)V
    .locals 3

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lvideo/like/b7n;

    invoke-direct {v0, p0}, Lvideo/like/b7n;-><init>(Lvideo/like/v6n;)V

    invoke-static {v0}, Lvideo/like/rdp;->a(Ljava/lang/Runnable;)V

    new-instance v0, Lvideo/like/a0j;

    invoke-direct {v0}, Lvideo/like/a0j;-><init>()V

    iget-object v1, p0, Lvideo/like/v6n;->b:Lvideo/like/vfa;
...
    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/a0j;->z:I

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/a0j;->x:I

    iput-wide p1, v0, Lvideo/like/a0j;->w:J

    const/16 p1, 0x32

    iput p1, v0, Lvideo/like/a0j;->v:I

    const/4 p1, 0x0

    iput p1, v0, Lvideo/like/a0j;->u:I

    iput-object p3, v0, Lvideo/like/a0j;->b:Ljava/util/Set;

    const-string p1, "ServiceGroupChatManager#performSyncGroupList: req send"

    const-string p2, "imsdk-group"

    invoke-static {p2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance v1, Lvideo/like/z6n;

    invoke-direct {v1, p0, p3}, Lvideo/like/z6n;-><init>(Lvideo/like/v6n;Ljava/util/Set;)V

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Service#performSyncGroupList, "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p2, p0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method static B(Lvideo/like/v6n;JI)V
    .locals 4

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lvideo/like/k7n;

    invoke-direct {v0, p0, p1, p2}, Lvideo/like/k7n;-><init>(Lvideo/like/v6n;J)V

    invoke-static {v0}, Lvideo/like/rdp;->a(Ljava/lang/Runnable;)V

    new-instance v0, Lvideo/like/yzi;

    invoke-direct {v0}, Lvideo/like/yzi;-><init>()V

    iget-object v1, p0, Lvideo/like/v6n;->b:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V
...

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/yzi;->z:I

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I
...

    move-result v1

    iput v1, v0, Lvideo/like/yzi;->x:I

    iput-wide p1, v0, Lvideo/like/yzi;->w:J

    iput p3, v0, Lvideo/like/yzi;->v:I

    const-string v1, "ServiceGroupChatManager#performSyncGroupInfo: req send"

    const-string v2, "imsdk-group"

    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance v3, Lvideo/like/c7n;

    invoke-direct {v3, p0, p1, p2, p3}, Lvideo/like/c7n;-><init>(Lvideo/like/v6n;JI)V

    invoke-interface {v1, v0, v3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p0, Ljava/lang/StringBuilder;

    const-string p1, "Service#performSyncGroupInfo, "

    invoke-direct {p0, p1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method static C(Lvideo/like/v6n;JJJII)V
    .locals 12

    move-object v1, p0

    move-wide v2, p1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Lvideo/like/l7n;

    invoke-direct {v0, p0, p1, p2}, Lvideo/like/l7n;-><init>(Lvideo/like/v6n;J)V

    invoke-static {v0}, Lvideo/like/rdp;->a(Ljava/lang/Runnable;)V

    new-instance v8, Lvideo/like/exi;

    invoke-direct {v8}, Lvideo/like/exi;-><init>()V

    iget-object v0, v1, Lvideo/like/v6n;->b:Lvideo/like/vfa;
...

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->y()V

    const/16 v4, 0x30
...
    invoke-virtual {v0}, Lvideo/like/pl3;->H()I

    move-result v0

    iput v0, v8, Lvideo/like/exi;->x:I

    iput-wide v2, v8, Lvideo/like/exi;->w:J

    const/4 v0, 0x0

    iput-byte v0, v8, Lvideo/like/exi;->v:B

    move-wide v4, p3

    iput-wide v4, v8, Lvideo/like/exi;->u:J

    move-wide/from16 v4, p5

    iput-wide v4, v8, Lvideo/like/exi;->b:J

    move/from16 v7, p8

    iput v7, v8, Lvideo/like/exi;->c:I

    const-string v0, "ServiceGroupChatManager#performSyncGroupMember: req send"

    const-string v9, "imsdk-group"

    invoke-static {v9, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v10, v1, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance v11, Lvideo/like/e7n;

    move-object v0, v11

    move-object v1, p0

    move-wide v2, p1

    move/from16 v6, p7

    invoke-direct/range {v0 .. v7}, Lvideo/like/e7n;-><init>(Lvideo/like/v6n;JJII)V

    invoke-interface {v10, v8, v11}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Service#performSyncGroupMember, "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v9, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method static synthetic H(Lvideo/like/v6n;)I
    .locals 0

    iget p0, p0, Lvideo/like/v6n;->y:I

    return p0
.end method

.method static synthetic J(Lvideo/like/v6n;I)V
    .locals 0

    iput p1, p0, Lvideo/like/v6n;->y:I
...

    return-void
.end method

.method static synthetic K(Lvideo/like/v6n;)Lvideo/like/sna;
    .locals 0

    iget-object p0, p0, Lvideo/like/v6n;->x:Lvideo/like/sna;

    return-object p0
.end method

.method static synthetic M(Lvideo/like/v6n;Lvideo/like/sna;)V
    .locals 0
...

    iput p5, v0, Lvideo/like/axi;->v:I

    goto :goto_0

    :cond_0
    iput p5, v0, Lvideo/like/axi;->v:I

    :goto_0
    if-eqz p6, :cond_1

    iput-object p6, v0, Lvideo/like/axi;->u:Ljava/lang/String;

    :cond_1
    new-instance p5, Ljava/lang/StringBuilder;

    const-string p6, "ServiceGroupChatManager#performSyncGroupHistoryMessages: req send, "

    invoke-direct {p5, p6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p5, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p5

    const-string p6, "imsdk-group"

    invoke-static {p6, p5}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p5, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p6, Lvideo/like/f7n;

    move-object v1, p6

    move-object v2, p0

    move-wide v3, p1

    move-wide v5, p3

    move-object v7, p7

    invoke-direct/range {v1 .. v7}, Lvideo/like/f7n;-><init>(Lvideo/like/v6n;JJLvideo/like/sna;)V

    invoke-interface {p5, v0, p6}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public static Q(ILjava/lang/String;)I
    .locals 6

    const-string v0, "ServiceGroupChatManager#getGroupStatus unknown status = "

    const/16 v1, 0xc8

    const/4 v2, 0x1

    const/4 v3, 0x0

    const/4 v4, 0x6

    const-string v5, "imsdk-group"

    if-eq p0, v1, :cond_1

    const/16 v1, 0x528

    if-eq p0, v1, :cond_0

    packed-switch p0, :pswitch_data_0

    const-string v1, "ServiceGroupChatManager#getGroupStatus unknown successful rescode = "
...

    invoke-static {p0, v1, v5}, Lvideo/like/j21;->z(ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :pswitch_0
    const/4 v3, 0x1

    goto :goto_0

    :pswitch_1
    const/4 v3, 0x4

    goto :goto_0

    :pswitch_2
...

    iput p5, v0, Lvideo/like/bcj;->x:I

    goto :goto_0

    :cond_0
    iput p5, v0, Lvideo/like/bcj;->x:I

    :goto_0
    iput-wide p1, v0, Lvideo/like/bcj;->w:J

    iput-byte p3, v0, Lvideo/like/bcj;->v:B

    iget-object p1, v0, Lvideo/like/bcj;->u:Ljava/util/LinkedHashSet;

    invoke-interface {p1, p4}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    iput p6, v0, Lvideo/like/bcj;->b:I

    if-eqz p7, :cond_1

    iget-object p1, v0, Lvideo/like/bcj;->c:Ljava/util/HashMap;

    invoke-virtual {p1, p7}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_1
    const-string p1, "ServiceGroupChatManager#performManageMember: req send, reqType:"

    invoke-static {p3, p1, v2}, Lvideo/like/at4;->y(ILjava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p2, Lvideo/like/v6n$v;

    invoke-direct {p2, p0, p6, p8}, Lvideo/like/v6n$v;-><init>(Lvideo/like/v6n;ILvideo/like/yna;)V

    invoke-interface {p1, v0, p2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p1, Ljava/lang/StringBuilder;

    const-string p2, "Service#performManageMember, "

    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method static a(Lvideo/like/v6n;ZLjava/lang/String;ILjava/util/ArrayList;Lvideo/like/sna;)V
    .locals 2

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string p0, "ServiceGroupChatManager"

    if-nez p5, :cond_0

    const-string p1, "ServiceGroupChatManager#markSyncGroupHistoryListner listener is null"

    invoke-static {p0, p1}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "ServiceGroupChatManager#markSyncGroupHistoryListner success is "

...
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, " errorMsg is "

...
    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->z()J

    move-result-wide v4

    iget-short v3, p1, Lvideo/like/ccj;->u:S

    iget-object v6, p1, Lvideo/like/ccj;->b:Ljava/util/HashMap;

    move-object v2, p3

    invoke-interface/range {v2 .. v7}, Lvideo/like/yna;->y3(IJLjava/util/HashMap;Z)V
    :try_end_1
    .catch Landroid/os/RemoteException; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :cond_5
    :goto_2
    return-void
.end method

.method static synthetic t(Lvideo/like/v6n;)Lvideo/like/hpf;
    .locals 0

    iget-object p0, p0, Lvideo/like/v6n;->h:Lvideo/like/hpf;

    return-object p0
.end method

.method static synthetic v(Lvideo/like/v6n;)Lvideo/like/asa;
    .locals 0

    iget-object p0, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    return-object p0
.end method

.method static synthetic x(Lvideo/like/v6n;)Lvideo/like/hpf;
    .locals 0

    iget-object p0, p0, Lvideo/like/v6n;->f:Lvideo/like/hpf;

    return-object p0
.end method

.method static synthetic y(Lvideo/like/v6n;)Ljava/util/LinkedList;
    .locals 0

    iget-object p0, p0, Lvideo/like/v6n;->d:Ljava/util/LinkedList;

    return-object p0
.end method


# virtual methods
.method public final B8(JLjava/util/List;IILjava/util/Map;Lvideo/like/yna;)V
    .locals 9

    const/4 v3, 0x1

    move-object v0, p0

    move-wide v1, p1

    move-object v4, p3

    move v5, p4

    move v6, p5

    move-object v7, p6

    move-object/from16 v8, p7

...
    invoke-direct/range {v0 .. v8}, Lvideo/like/v6n;->U(JBLjava/util/List;IILjava/util/Map;Lvideo/like/yna;)V

    return-void
...

    invoke-direct {v0}, Lvideo/like/sni;-><init>()V

    iget-object v1, p0, Lvideo/like/v6n;->b:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/sni;->z:I

    iput-wide p3, v0, Lvideo/like/sni;->x:J

    iput-wide p1, v0, Lvideo/like/sni;->w:J

    if-eqz p5, :cond_0

    iget-object p1, v0, Lvideo/like/sni;->v:Ljava/util/HashMap;

    invoke-virtual {p1, p5}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_0
    const-string p1, "imsdk-group"

    const-string p2, "ServiceGroupChatManager#dissolveGroup: req send"

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p3, Lvideo/like/v6n$w;

    invoke-direct {p3, p0, p6}, Lvideo/like/v6n$w;-><init>(Lvideo/like/v6n;Lvideo/like/yna;)V

    invoke-interface {p2, v0, p3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Service#dissolveGroup, "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final O(Ljava/util/ArrayList;Lvideo/like/oea;)V
    .locals 3

    new-instance v0, Lvideo/like/cmi;

    invoke-direct {v0}, Lvideo/like/cmi;-><init>()V

    iget-object v1, v0, Lvideo/like/cmi;->y:Ljava/util/ArrayList;

    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    const-string p1, "imsdk-group"

    const-string v1, "ServiceGroupChatManager#checkUserInGroup: req send"

    invoke-static {p1, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v1, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance v2, Lvideo/like/x6n;
...

    invoke-direct {v2, p0, p2}, Lvideo/like/x6n;-><init>(Lvideo/like/v6n;Lvideo/like/oea;)V

    invoke-interface {v1, v0, v2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p2, Ljava/lang/StringBuilder;
...

    const-string v1, "Service#checkUserInGroup, "

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final P8(JBLjava/util/List;ILjava/util/Map;Lvideo/like/yna;)V
    .locals 9

    const/4 v5, 0x0

    move-object v0, p0

    move-wide v1, p1

    move v3, p3

    move-object v4, p4

    move v6, p5

    move-object v7, p6

    move-object/from16 v8, p7

    invoke-direct/range {v0 .. v8}, Lvideo/like/v6n;->U(JBLjava/util/List;IILjava/util/Map;Lvideo/like/yna;)V
...

    return-void
.end method

.method public final R9(JJILvideo/like/sna;)V
    .locals 9
...
    iget-object v1, p0, Lvideo/like/v6n;->b:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v2, 0x30

    iput v2, v0, Lvideo/like/fcj;->z:I

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/fcj;->x:I

    iput-wide p1, v0, Lvideo/like/fcj;->w:J

    iget-object p1, v0, Lvideo/like/fcj;->v:Ljava/util/HashMap;

    invoke-virtual {p1, p3}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    iput p4, v0, Lvideo/like/fcj;->u:I

    const-string p1, "imsdk-group"

    const-string p2, "ServiceGroupChatManager#sendMemberOperation: req send"

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p3, Lvideo/like/w6n;

    invoke-direct {p3, p0, p4, p5}, Lvideo/like/w6n;-><init>(Lvideo/like/v6n;ILvideo/like/yna;)V

    invoke-interface {p2, v0, p3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Service#sendMemberOperation, "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final X(IJ)V
    .locals 1

    new-instance v0, Lvideo/like/r7n;

    invoke-direct {v0, p0, p2, p3, p1}, Lvideo/like/r7n;-><init>(Lvideo/like/v6n;JI)V

    invoke-static {v0}, Lvideo/like/rdp;->a(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final c0(Ljava/util/LinkedHashSet;)V
    .locals 1

    new-instance v0, Lvideo/like/q7n;

    invoke-direct {v0, p0, p1}, Lvideo/like/q7n;-><init>(Lvideo/like/v6n;Ljava/util/LinkedHashSet;)V

    invoke-static {v0}, Lvideo/like/rdp;->a(Ljava/lang/Runnable;)V
...

    return-void
.end method

.method public final f0(IJJ)V
    .locals 8
...

    iput v2, v0, Lvideo/like/ooj;->x:I

    iput-wide p1, v0, Lvideo/like/ooj;->w:J

    iget-object p1, v0, Lvideo/like/ooj;->v:Ljava/util/HashMap;

    invoke-virtual {p1, p3}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    invoke-virtual {v1}, Lvideo/like/pl3;->a()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/ooj;->u:Ljava/lang/String;

    iput p4, v0, Lvideo/like/ooj;->b:I

    if-eqz p5, :cond_0

    iget-object p1, v0, Lvideo/like/ooj;->c:Ljava/util/HashMap;

    invoke-virtual {p1, p5}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_0
    const-string p1, "imsdk-group"

    const-string p2, "ServiceGroupChatManager#updateGroupAttr: req send"

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p3, Lvideo/like/v6n$x;

    invoke-direct {p3, p0, p4, p6}, Lvideo/like/v6n$x;-><init>(Lvideo/like/v6n;ILvideo/like/yna;)V

    invoke-interface {p2, v0, p3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Service#updateGroupAttr, "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final onLinkdConnCookieChanged(I[B)V
    .locals 0

    return-void
.end method

.method public final onLinkdConnStat(I)V
    .locals 6

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    const-string p1, "ServiceGroupChatManager#onLinkdConnStat: linkd connected, run pending reqs"

    const-string v0, "imsdk-group"

    invoke-static {v0, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget p1, p0, Lvideo/like/v6n;->w:I
...

    iget-object v1, p0, Lvideo/like/v6n;->b:Lvideo/like/vfa;

    if-eqz p1, :cond_0

    move-object v2, v1
...

    iput-wide v2, v0, Lvideo/like/wmi;->w:J

    iput-object p1, v0, Lvideo/like/wmi;->v:Ljava/lang/String;

    iput-object p2, v0, Lvideo/like/wmi;->u:Ljava/lang/String;

    iget-object p1, v0, Lvideo/like/wmi;->b:Ljava/util/LinkedHashSet;

    invoke-interface {p1, p3}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v1}, Lvideo/like/pl3;->a()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v0, Lvideo/like/wmi;->c:Ljava/lang/String;

    if-eqz p4, :cond_2

    iget-object p1, v0, Lvideo/like/wmi;->d:Ljava/util/HashMap;

    invoke-virtual {p1, p4}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_2
    const-string p1, "imsdk-group"

    const-string p2, "ServiceGroupChatManager#createGroup: req send"

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p2, p0, Lvideo/like/v6n;->c:Lvideo/like/asa;

    new-instance p3, Lvideo/like/v6n$y;

    invoke-direct {p3, p0, p5}, Lvideo/like/v6n$y;-><init>(Lvideo/like/v6n;Lvideo/like/hga;)V

    invoke-interface {p2, v0, p3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p3, "Service#createGroup, "

    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/a43.smali
~~~smali
.class public final Lvideo/like/a43;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/doh;
.implements Lvideo/like/dsa;


# instance fields
.field private u:I

.field private v:Lvideo/like/l91;

.field private final w:Lvideo/like/yl3;

.field private final x:Lvideo/like/xl3;

.field private final y:Lvideo/like/omh;

.field private final z:Lvideo/like/smh;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/asa;Lvideo/like/d3m;Lvideo/like/wza;ZLjava/lang/String;Ljava/lang/String;Lvideo/like/l91;)V
    .locals 16
    .param p1    # Landroid/content/Context;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Lvideo/like/asa;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/d3m;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/wza;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p8    # Lvideo/like/l91;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    move/from16 v11, p5

    move-object/from16 v12, p6

    move-object/from16 v13, p7

    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    const/4 v1, -0x1

    iput v1, v0, Lvideo/like/a43;->u:I

    move-object/from16 v6, p8

...
    iput-object v6, v0, Lvideo/like/a43;->v:Lvideo/like/l91;

    new-instance v14, Lvideo/like/smh;

    invoke-direct {v14}, Lvideo/like/smh;-><init>()V

...
    new-instance v7, Lvideo/like/xl3;

    move-object v1, v7

    move-object/from16 v2, p1

    move-object/from16 v3, p3

    move-object/from16 v4, p6

    move-object/from16 v5, p7

    move-object v9, v7

    move/from16 v7, p5

    invoke-direct/range {v1 .. v7}, Lvideo/like/xl3;-><init>(Landroid/content/Context;Lvideo/like/d3m;Ljava/lang/String;Ljava/lang/String;Lvideo/like/l91;Z)V

    iput-object v9, v0, Lvideo/like/a43;->x:Lvideo/like/xl3;

    new-instance v1, Lvideo/like/yl3;

    invoke-direct {v1, v8, v10, v12, v13}, Lvideo/like/yl3;-><init>(Landroid/content/Context;Lvideo/like/d3m;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, Lvideo/like/a43;->w:Lvideo/like/yl3;

    invoke-static/range {p1 .. p1}, Lvideo/like/mnq;->s(Landroid/content/Context;)Z

    move-result v2

    invoke-interface/range {p2 .. p2}, Lvideo/like/asa;->F()I

    move-result v3

    const/4 v4, 0x2

    if-ne v3, v4, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    invoke-virtual {v14, v11, v2, v3}, Lvideo/like/smh;->y(ZZZ)V

    invoke-virtual {v15, v14, v11}, Lvideo/like/omh;->z(Lvideo/like/smh;Z)V

    invoke-interface/range {p2 .. p2}, Lvideo/like/asa;->F()I

    move-result v2

    invoke-virtual {v9, v14, v2}, Lvideo/like/xl3;->a(Lvideo/like/smh;I)V

    invoke-interface/range {p2 .. p2}, Lvideo/like/asa;->F()I

    move-result v2

    invoke-virtual {v1, v14, v2}, Lvideo/like/yl3;->z(Lvideo/like/smh;I)V

    move-object/from16 v1, p2

    invoke-interface {v1, v0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    invoke-interface {v1, v0}, Lvideo/like/asa;->L1(Lvideo/like/a43;)V

    move-object/from16 v1, p4

    check-cast v1, Lsg/bigo/sdk/network/extra/NetworkReceiver;

    invoke-virtual {v1, v0}, Lsg/bigo/sdk/network/extra/NetworkReceiver;->x(Lvideo/like/doh;)V

    return-void
...
.end method

.method static synthetic u(Lvideo/like/a43;)Lvideo/like/yl3;
    .locals 0

    iget-object p0, p0, Lvideo/like/a43;->w:Lvideo/like/yl3;

    return-object p0
.end method

.method static synthetic v(Lvideo/like/a43;I)V
    .locals 0

    iput p1, p0, Lvideo/like/a43;->u:I

    return-void
.end method

.method static synthetic w(Lvideo/like/a43;)I
    .locals 0
...

    iget p0, p0, Lvideo/like/a43;->u:I

    return p0
.end method

...
.method static synthetic x(Lvideo/like/a43;)Lvideo/like/xl3;
    .locals 0

    iget-object p0, p0, Lvideo/like/a43;->x:Lvideo/like/xl3;

    return-object p0
.end method

...
.method static synthetic y(Lvideo/like/a43;)Lvideo/like/omh;
    .locals 0
...
~~~

### smali_classes6/video/like/xsd.smali
~~~smali
.class public final Lvideo/like/xsd;
.super Lvideo/like/xtd;


# instance fields
.field private f:Lvideo/like/fda;

.field private g:Lvideo/like/vfa;

.field private h:I

.field private i:I

.field private j:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;IILjava/lang/String;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/xsd;->g:Lvideo/like/vfa;

    iput-object p5, p0, Lvideo/like/xsd;->f:Lvideo/like/fda;

    iput p6, p0, Lvideo/like/xsd;->h:I

    iput p7, p0, Lvideo/like/xsd;->i:I

    iput-object p8, p0, Lvideo/like/xsd;->j:Ljava/lang/String;

    return-void
.end method

.method static synthetic f(Lvideo/like/xsd;Lvideo/like/tgi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/xsd;->g(Lvideo/like/tgi;)V

    return-void
.end method

.method private g(Lvideo/like/tgi;)V
    .locals 10

    const-string v0, "md5"

    invoke-virtual {p1}, Lvideo/like/tgi;->toString()Ljava/lang/String;

    new-instance v1, Lsg/bigo/svcapi/AppVersion;

    invoke-direct {v1}, Lsg/bigo/svcapi/AppVersion;-><init>()V

    iget v2, p1, Lvideo/like/tgi;->z:I

    invoke-virtual {v1, v2}, Lsg/bigo/svcapi/AppVersion;->setVersionCode(I)V

    iget v2, p1, Lvideo/like/tgi;->y:I

    invoke-virtual {v1, v2}, Lsg/bigo/svcapi/AppVersion;->setMiniVersionCode(I)V

    iget-object v2, p1, Lvideo/like/tgi;->x:Ljava/lang/String;

    invoke-virtual {v1, v2}, Lsg/bigo/svcapi/AppVersion;->setUrl(Ljava/lang/String;)V
...
    invoke-virtual {p0}, Lvideo/like/xsd;->w()Lvideo/like/k5b;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/sgi;

    invoke-virtual {v2}, Lvideo/like/sgi;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x3f701

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/xsd$z;

    invoke-direct {v1, p0}, Lvideo/like/xsd$z;-><init>(Lvideo/like/xsd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/sgi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/ctd.smali
~~~smali
    invoke-direct/range {v0 .. v7}, Lvideo/like/ctd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;I[B)V

    move-object v1, p7

    iput-object v1, v0, Lvideo/like/ctd;->j:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;ILjava/lang/String;[BBSIBI)V
    .locals 0

    invoke-direct/range {p0 .. p8}, Lvideo/like/ctd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;ILjava/lang/String;[B)V

    iput-byte p9, p0, Lvideo/like/ctd;->p:B

    iput-short p10, p0, Lvideo/like/ctd;->l:S

    iput p11, p0, Lvideo/like/ctd;->s:I

    iput-byte p12, p0, Lvideo/like/ctd;->t:B

    iput p13, p0, Lvideo/like/ctd;->A:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;ILjava/lang/String;[BLjava/lang/String;SI)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lvideo/like/ctd;->q:Z

    iput p1, p0, Lvideo/like/ctd;->s:I

    iput-object p4, p0, Lvideo/like/ctd;->f:Lvideo/like/vfa;

    iput-object p5, p0, Lvideo/like/ctd;->g:Lvideo/like/fda;

    iput p6, p0, Lvideo/like/ctd;->h:I

    iput-object p8, p0, Lvideo/like/ctd;->i:[B

    iput-object p7, p0, Lvideo/like/ctd;->j:Ljava/lang/String;

    iput-object p9, p0, Lvideo/like/ctd;->m:Ljava/lang/String;

    iput-short p10, p0, Lvideo/like/ctd;->l:S

    iput p11, p0, Lvideo/like/ctd;->n:I

    invoke-virtual {p3}, Lvideo/like/gh1;->g()I

    move-result p1

    iput p1, p0, Lvideo/like/ctd;->r:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;ILjava/lang/String;[BLjava/lang/String;SII)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    const/4 p1, 0x0

    iput-boolean p1, p0, Lvideo/like/ctd;->q:Z

    iput p1, p0, Lvideo/like/ctd;->s:I

    iput-object p4, p0, Lvideo/like/ctd;->f:Lvideo/like/vfa;
...

    iput-object p5, p0, Lvideo/like/ctd;->g:Lvideo/like/fda;

    iput p6, p0, Lvideo/like/ctd;->h:I

    iput-object p8, p0, Lvideo/like/ctd;->i:[B

    iput-object p7, p0, Lvideo/like/ctd;->j:Ljava/lang/String;

    iput-object p9, p0, Lvideo/like/ctd;->m:Ljava/lang/String;

    iput-short p10, p0, Lvideo/like/ctd;->l:S

    iput p11, p0, Lvideo/like/ctd;->n:I

    iput p12, p0, Lvideo/like/ctd;->r:I

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;I[B)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    const/4 p1, 0x0

    iput-short p1, p0, Lvideo/like/ctd;->l:S

    const/4 p2, -0x1

    iput p2, p0, Lvideo/like/ctd;->n:I

    iput-boolean p1, p0, Lvideo/like/ctd;->q:Z

    iput p1, p0, Lvideo/like/ctd;->s:I
...

    iput-object p4, p0, Lvideo/like/ctd;->f:Lvideo/like/vfa;

    iput-object p5, p0, Lvideo/like/ctd;->g:Lvideo/like/fda;

    iput p6, p0, Lvideo/like/ctd;->h:I

    iput-object p7, p0, Lvideo/like/ctd;->i:[B

    invoke-virtual {p3}, Lvideo/like/gh1;->g()I

    move-result p1

    iput p1, p0, Lvideo/like/ctd;->r:I

    return-void
.end method

.method static synthetic f(Lvideo/like/ctd;)I
    .locals 0

    iget p0, p0, Lvideo/like/ctd;->n:I

    return p0
.end method

.method static synthetic g(Lvideo/like/ctd;Lvideo/like/sbj;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/ctd;->h(Lvideo/like/sbj;)V

    return-void
...

    invoke-virtual {v3}, Lvideo/like/pl3;->u()Lvideo/like/ul0;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    goto :goto_5

    :cond_5
    if-ne v1, v4, :cond_6

    iget-object v3, v0, Lvideo/like/sbj;->f:Ljava/lang/String;

    :goto_4
    move-object v5, v3

    goto :goto_6

    :cond_6
    :goto_5
    const-string v3, ""

    goto :goto_4

    :goto_6
    iget-short v3, v0, Lvideo/like/sbj;->h:S

    iget-object v4, v0, Lvideo/like/sbj;->i:Ljava/util/LinkedHashMap;

    iget-object v6, v11, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v6, v3, v4}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    iget-short v3, v0, Lvideo/like/sbj;->o:S

    iget-object v4, v0, Lvideo/like/sbj;->p:Ljava/util/LinkedHashMap;

    invoke-interface {v6, v3, v4}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v6}, Lvideo/like/ira;->O()I

    move-result v3

    invoke-interface {v6}, Lvideo/like/ira;->a0()Z

    move-result v4

    if-eqz v4, :cond_7

    :goto_7
    move/from16 v18, v3

    goto :goto_8

    :cond_7
    iget v3, v0, Lvideo/like/sbj;->b:I

    goto :goto_7

    :goto_8
    iget-object v13, v11, Lvideo/like/ctd;->o:Ljava/lang/String;

    iget-short v14, v0, Lvideo/like/sbj;->r:S

    iget-object v15, v0, Lvideo/like/sbj;->s:Ljava/util/LinkedHashMap;

    iget-short v3, v0, Lvideo/like/sbj;->t:S

    iget v4, v0, Lvideo/like/sbj;->A:I

    iget-object v12, v11, Lvideo/like/kh1;->y:Lvideo/like/ira;

    move/from16 v16, v3

...
    move/from16 v17, v4

...
    invoke-interface/range {v12 .. v18}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    const/4 v3, 0x3

    iget-object v4, v11, Lvideo/like/kh1;->z:Landroid/content/Context;

...
    if-ne v1, v3, :cond_8

...
    iget-byte v1, v0, Lvideo/like/sbj;->B:B

    invoke-static {v1, v4}, Lsg/bigo/sdk/network/util/y;->a(ILandroid/content/Context;)V

...
    goto :goto_9

    :cond_8
    invoke-static {v4}, Lsg/bigo/sdk/network/util/y;->c(Landroid/content/Context;)V

    :goto_9
    iget-object v4, v0, Lvideo/like/sbj;->n:Ljava/lang/String;

    iget v7, v0, Lvideo/like/sbj;->x:I

    iget v8, v0, Lvideo/like/sbj;->m:I

    iget-byte v9, v0, Lvideo/like/sbj;->g:B

    const/4 v3, 0x0

    iget v6, v11, Lvideo/like/ctd;->h:I

    const/4 v1, 0x0

    move-object/from16 v0, p0

    invoke-direct/range {v0 .. v10}, Lvideo/like/ctd;->i(IZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IIIILjava/util/HashMap;)V

    goto/16 :goto_a

    :cond_9
...
    iget-object v3, v0, Lvideo/like/sbj;->l:Ljava/lang/String;

    const/16 v2, 0x20e

    if-ne v1, v2, :cond_a

...
    iput v3, v0, Lvideo/like/rbj;->b:I

    invoke-static {v2}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v3

    invoke-static {v3}, Lvideo/like/i33;->c(I)I

    move-result v4

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v5

    iget v5, v5, Lvideo/like/ci0;->u:I

    invoke-static {v4, v5}, Lvideo/like/i33;->z(II)I

    move-result v4

    iput v4, v0, Lvideo/like/rbj;->c:I

    const-wide/16 v4, 0x0

    iput-wide v4, v0, Lvideo/like/rbj;->f:J

    sget-object v4, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iput-object v4, v0, Lvideo/like/rbj;->g:Ljava/lang/String;

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v4}, Lvideo/like/ira;->j()S

    move-result v5

    iput-short v5, v0, Lvideo/like/rbj;->i:S

    invoke-static {}, Lvideo/like/i33;->y()Z

    move-result v5

    const/4 v6, 0x1

    if-eqz v5, :cond_0

    iput-short v6, v0, Lvideo/like/rbj;->j:S

    :cond_0
    iget-short v5, v0, Lvideo/like/rbj;->j:S

    const/4 v7, 0x4

    or-int/2addr v5, v7

    int-to-short v5, v5

    iput-short v5, v0, Lvideo/like/rbj;->j:S

    invoke-static {}, Lvideo/like/i33;->x()Z

    move-result v5

    if-eqz v5, :cond_1

    iget-short v5, v0, Lvideo/like/rbj;->j:S

    or-int/lit8 v5, v5, 0x20

    int-to-short v5, v5

    iput-short v5, v0, Lvideo/like/rbj;->j:S

    :cond_1
    const/16 v5, 0xf
...

    const/16 v8, 0x400
...

    or-int/lit16 v5, v5, 0x800

    int-to-short v5, v5

    iput-short v5, v0, Lvideo/like/rbj;->j:S

    :cond_4
    iget-short v5, v0, Lvideo/like/rbj;->j:S

    iget-short v9, p0, Lvideo/like/ctd;->l:S

    or-int/2addr v5, v9

    int-to-short v5, v5

    iput-short v5, v0, Lvideo/like/rbj;->j:S

    iget-object v5, p0, Lvideo/like/ctd;->m:Ljava/lang/String;

    iput-object v5, v0, Lvideo/like/rbj;->k:Ljava/lang/String;

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v5

    iget-object v5, v5, Lvideo/like/ci0;->w:Ljava/lang/String;

    iput-object v5, v0, Lvideo/like/rbj;->l:Ljava/lang/String;

    invoke-interface {v4}, Lvideo/like/ira;->C()S

    move-result v5

    iput-short v5, v0, Lvideo/like/rbj;->m:S

    invoke-interface {v4}, Lvideo/like/ira;->t()B

    move-result v5

    iput-byte v5, v0, Lvideo/like/rbj;->n:B

    invoke-static {v2}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v3, v5, v2}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lvideo/like/ctd;->o:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v9, 0x5

    const/4 v10, 0x3

    if-eqz v5, :cond_5

    invoke-virtual {v5}, Ljava/lang/String;->length()I

    move-result v11

    if-lt v11, v9, :cond_5

    invoke-virtual {v5, v3, v10}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v5, v10}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v5

    goto :goto_0
...

    :cond_5
    const-string v11, ""

    move-object v5, v11

...
    :goto_0
    iget-object v12, p0, Lvideo/like/ctd;->o:Ljava/lang/String;

    invoke-interface {v4, v12}, Lvideo/like/ira;->getHardCodeProxyConfig(Ljava/lang/String;)[I

    move-result-object v12

    const/4 v13, 0x2

    if-eqz v12, :cond_6

    array-length v14, v12

    if-ne v14, v10, :cond_6

    aget v14, v12, v13

    iput v14, v0, Lvideo/like/rbj;->o:I

    aget v3, v12, v3

    int-to-short v3, v3

    iput-short v3, v0, Lvideo/like/rbj;->p:S

    aget v3, v12, v6

    iput v3, v0, Lvideo/like/rbj;->q:I

    :cond_6
    iput-object v11, v0, Lvideo/like/rbj;->r:Ljava/lang/String;

    iput-object v5, v0, Lvideo/like/rbj;->s:Ljava/lang/String;

    iget-object v3, p0, Lvideo/like/ctd;->f:Lvideo/like/vfa;

    check-cast v3, Lvideo/like/pl3;

    invoke-virtual {v3}, Lvideo/like/pl3;->a()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_7

...

    if-eqz v1, :cond_11

    iget-object v1, v1, Lvideo/like/pe7;->j:Ljava/util/HashMap;

    if-eqz v1, :cond_11

    iget-object v2, p0, Lvideo/like/ctd;->B:Ljava/util/HashMap;

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_11
    invoke-static {}, Lvideo/like/h33;->z()B

    move-result v1

    iput-byte v1, v0, Lvideo/like/rbj;->E:B

    iget v1, p0, Lvideo/like/ctd;->s:I

    iput v1, v0, Lvideo/like/rbj;->F:I

    iget-byte v1, p0, Lvideo/like/ctd;->t:B

    iput-byte v1, v0, Lvideo/like/rbj;->G:B

    iget v1, p0, Lvideo/like/ctd;->A:I

    iput v1, v0, Lvideo/like/rbj;->H:I

    invoke-interface {v4}, Lvideo/like/ira;->B()Ljava/util/Map;

    move-result-object v1

    iget-object v2, v0, Lvideo/like/rbj;->I:Ljava/util/HashMap;

    if-nez v2, :cond_12

    const-string v1, "addLoginLbsAntibanInfo error extInfo null "

    invoke-static {v5, v1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_5

    :cond_12
    if-nez v1, :cond_13

    goto :goto_5

    :cond_13
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :goto_5
    const-string v1, "ab_security_packet"

    invoke-static {v1}, Lvideo/like/ci0;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "1"

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_14

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    iget-object v1, v0, Lvideo/like/rbj;->u:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

...

    if-ne v2, v3, :cond_0

    const v2, 0x7d101

    :cond_0
    move-object v3, v0

    check-cast v3, Lvideo/like/rbj;

    invoke-virtual {v3}, Lvideo/like/rbj;->size()I

    move-result v4

    iget-object v5, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v6, 0x1

    invoke-virtual {v1, v2, v4, v5, v6}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/ctd$z;

    invoke-direct {v1, p0}, Lvideo/like/ctd$z;-><init>(Lvideo/like/ctd;)V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v3}, Lvideo/like/rbj;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/qtd.smali
~~~smali
            "Lsg/bigo/protox/api/YYPushCallback<",
            "TE;>;)Z"
        }
    .end annotation
.end method

.method public abstract e(Lvideo/like/l8l;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)Z"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract f(II)Z
.end method

.method public abstract g()I
.end method

.method public abstract getLinkdState()I
.end method

.method public abstract h()Lvideo/like/ira;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract i(I)Z
.end method

.method public abstract m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;",
            "Lvideo/like/n1l;",
            ")Z"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract o()Lvideo/like/asa;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method

.method public abstract p(Lvideo/like/l8l;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)Z"
        }
    .end annotation

    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end method
...

.method public abstract s0()Ljava/lang/Object;
.end method

.method public abstract t(Ljava/lang/String;Lcom/google/protobuf/GeneratedMessageLite;Lsg/bigo/protox/api/PBRequestCallback;)Z
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E:",
            "Lcom/google/protobuf/GeneratedMessageLite;",
            ">(",
            "Ljava/lang/String;",
            "Lcom/google/protobuf/GeneratedMessageLite;",
            "Lsg/bigo/protox/api/PBRequestCallback<",
            "TE;>;)Z"
        }
    .end annotation
.end method

.method public abstract u(Lvideo/like/qtd$y;)V
.end method

.method public abstract v(Lvideo/like/gsa;)Z
.end method
...
~~~

### smali_classes6/video/like/u6n.smali
~~~smali

.field final synthetic y:J

.field final synthetic z:J


# direct methods
.method constructor <init>(Lvideo/like/v6n;JJI)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/u6n;->w:Lvideo/like/v6n;

    iput-wide p2, p0, Lvideo/like/u6n;->z:J

    iput-wide p4, p0, Lvideo/like/u6n;->y:J

    iput p6, p0, Lvideo/like/u6n;->x:I

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget-object v0, p0, Lvideo/like/u6n;->w:Lvideo/like/v6n;

    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v1

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    const-string v2, "imsdk-group"

    iget-wide v3, p0, Lvideo/like/u6n;->z:J

    if-eqz v1, :cond_2

    invoke-static {v0}, Lvideo/like/v6n;->p(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v1

    const/4 v5, 0x0

    invoke-virtual {v1, v3, v4, v5}, Lvideo/like/hpf;->u(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/LinkedList;

    if-nez v1, :cond_0

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    invoke-static {v0}, Lvideo/like/v6n;->p(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v0

    invoke-virtual {v0, v3, v4, v1}, Lvideo/like/hpf;->k(JLjava/lang/Object;)V

    :cond_0
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v0

    const/4 v3, 0x2

...
    if-lt v0, v3, :cond_1

    const-string v0, "ServiceGroupChatManager#syncGroupMember: pending list size >= 2"

...
~~~

### smali_classes6/video/like/w1l.smali
~~~smali
            "Ljava/lang/Integer;",
            "Lvideo/like/mtj$v;",
            ">;"
        }
    .end annotation
.end field

.field private i:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Integer;",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private j:I

.field private k:I

.field private l:Ljava/lang/Runnable;

.field private u:Landroid/os/Looper;

.field private v:Landroid/os/Handler;

.field private w:Lvideo/like/y4o;

.field private x:Lvideo/like/asa;

.field private y:Lvideo/like/pl3;

.field private z:Landroid/content/Context;


# direct methods
.method private constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lvideo/like/w1l;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, Lvideo/like/w1l;->d:Landroid/util/SparseBooleanArray;

    new-instance v0, Landroid/util/SparseBooleanArray;

    invoke-direct {v0}, Landroid/util/SparseBooleanArray;-><init>()V

    iput-object v0, p0, Lvideo/like/w1l;->f:Landroid/util/SparseBooleanArray;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lvideo/like/w1l;->h:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lvideo/like/w1l;->i:Ljava/util/HashMap;

    const v0, 0x17771d

...
    return-void
.end method

.method static i(Lvideo/like/w1l;)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lvideo/like/z4e;->w()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lvideo/like/w1l;->c:Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    :cond_0
    const/4 v0, 0x0

    iput-object v0, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    return-void
.end method

.method static synthetic j(Lvideo/like/w1l;)Lvideo/like/asa;
    .locals 0

    iget-object p0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    return-object p0
.end method

.method static synthetic k(Lvideo/like/w1l;)Lvideo/like/vfa;
    .locals 0

    iget-object p0, p0, Lvideo/like/w1l;->y:Lvideo/like/pl3;

    return-object p0
.end method

.method static synthetic l(Lvideo/like/w1l;)Lvideo/like/z4e;
    .locals 0

    iget-object p0, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    return-object p0
.end method

.method static synthetic m(Lvideo/like/w1l;Lvideo/like/z4e;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    return-void
.end method

.method static synthetic n(Lvideo/like/w1l;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lvideo/like/w1l;->z:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic o(Lvideo/like/w1l;)Landroid/util/SparseBooleanArray;
    .locals 0

    iget-object p0, p0, Lvideo/like/w1l;->f:Landroid/util/SparseBooleanArray;

...
    return-object p0
.end method

...
    iget-object v1, p0, Lvideo/like/w1l;->y:Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v3

    iget-object v1, p0, Lvideo/like/w1l;->y:Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    iget-object v6, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    iget-object v7, p0, Lvideo/like/w1l;->w:Lvideo/like/y4o;

    const/16 v4, 0x30

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, Lvideo/like/t4e;-><init>(BIILjava/lang/String;Landroid/os/Handler;Lvideo/like/fbb;)V

    iput-object v0, p0, Lvideo/like/w1l;->g:Lvideo/like/t4e;

    return-void
.end method

.method private r(Z)V
    .locals 3

    if-eqz p1, :cond_1

    iget-object p1, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    invoke-interface {p1}, Lvideo/like/e5b;->isConnected()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    if-nez p1, :cond_0

    new-instance p1, Lvideo/like/z4e;

    iget-object v0, p0, Lvideo/like/w1l;->z:Landroid/content/Context;

    invoke-static {v0}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v0

    int-to-byte v0, v0

    iget-object v1, p0, Lvideo/like/w1l;->y:Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->x()I

    move-result v1

    iget-object v2, p0, Lvideo/like/w1l;->f:Landroid/util/SparseBooleanArray;

    invoke-direct {p1, v0, v1, v2}, Lvideo/like/z4e;-><init>(BILandroid/util/SparseBooleanArray;)V

    iput-object p1, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    :cond_0
    iget-object p1, p0, Lvideo/like/w1l;->g:Lvideo/like/t4e;

    if-nez p1, :cond_1

    invoke-direct {p0}, Lvideo/like/w1l;->q()V

    :cond_1
    return-void
.end method

...
.method private s(I)V
    .locals 3
...
    iget-object v1, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    invoke-virtual {v1, p1}, Lvideo/like/z4e;->b(I)V

    if-eqz v0, :cond_2

    iget-object p1, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    invoke-virtual {p1, v0}, Lvideo/like/z4e;->b(I)V

    :cond_2
    :goto_1
    return-void
.end method

.method private y(IIZ)V
    .locals 1

    iget-object v0, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    if-eqz v0, :cond_0

    invoke-virtual {v0, p1, p2}, Lvideo/like/z4e;->a(II)V

    if-eqz p3, :cond_0

    iget p3, p0, Lvideo/like/w1l;->j:I

    if-ne p1, p3, :cond_0

    iget-object p1, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    invoke-interface {p1}, Lvideo/like/e5b;->g()I

    move-result p1

    iget-object p3, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    iget v0, p0, Lvideo/like/w1l;->k:I

    invoke-virtual {p3, v0, p1}, Lvideo/like/z4e;->a(II)V

    iget-object p3, p0, Lvideo/like/w1l;->i:Ljava/util/HashMap;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p2

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {p3, p2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_0
    return-void
.end method

.method private z(ZIS)V
    .locals 1

    iget-object v0, p0, Lvideo/like/w1l;->b:Lvideo/like/z4e;

    if-eqz v0, :cond_5

    if-eqz p1, :cond_1

    iget-object p1, p0, Lvideo/like/w1l;->i:Ljava/util/HashMap;

    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/util/HashMap;->containsKey(Ljava/lang/Object;)Z

...
    move-result v0

...

    invoke-static {p2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_4
    invoke-static {p3}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object p2

    invoke-static {v0}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_5
    :goto_1
    return-void
.end method


# virtual methods
.method public final C(IJ)I
    .locals 3

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    :cond_0
    invoke-interface {v0}, Lvideo/like/e5b;->g()I

    move-result v0

    iget-object v1, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v2, Lvideo/like/w1l$d;

    invoke-direct {v2, p0, p1, v0}, Lvideo/like/w1l$d;-><init>(Lvideo/like/w1l;II)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    iget-object p1, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$e;

    invoke-direct {v1, p0, v0}, Lvideo/like/w1l$e;-><init>(Lvideo/like/w1l;I)V

    invoke-virtual {p1, v1, p2, p3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return v0
.end method

.method public final D(I)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$f;
...

    invoke-direct {v1, p0, p1}, Lvideo/like/w1l$f;-><init>(Lvideo/like/w1l;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final E(ZIS)V
...
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p2, :cond_1

    return-void

    :cond_1
    invoke-direct {p0}, Lvideo/like/w1l;->B()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/w1l;->z(ZIS)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;
...

    new-instance v1, Lvideo/like/x1l;

    invoke-direct {v1, p0, p2, p3, p1}, Lvideo/like/x1l;-><init>(Lvideo/like/w1l;ISZ)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method public final F(I)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
...
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$z;

    invoke-direct {v1, p0, p1}, Lvideo/like/w1l$z;-><init>(Lvideo/like/w1l;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final G(I)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$x;

    invoke-direct {v1, p0, p1}, Lvideo/like/w1l$x;-><init>(Lvideo/like/w1l;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final H(II)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0
...

    return-void

    :cond_0
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$y;

    invoke-direct {v1, p0, p1, p2}, Lvideo/like/w1l$y;-><init>(Lvideo/like/w1l;II)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method public final I(IIZ)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0
...

    return-void

    :cond_0
    if-nez p2, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, Lvideo/like/w1l;->y:Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->u()Lvideo/like/ul0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/ul0;->z()Z

    move-result v0

    if-nez v0, :cond_2

...
    return-void

    :cond_2
    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

    if-nez v0, :cond_3

    return-void

    :cond_3
    iget-object v0, p0, Lvideo/like/w1l;->d:Landroid/util/SparseBooleanArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseBooleanArray;->get(I)Z

    move-result v0

    if-eqz v0, :cond_4
...

    invoke-static {p1}, Lvideo/like/m1l;->z(I)Ljava/lang/String;

    return-void

    :cond_4
    invoke-direct {p0}, Lvideo/like/w1l;->B()Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/w1l;->y(IIZ)V

    goto :goto_0

    :cond_5
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$v;

    invoke-direct {v1, p0, p1, p2, p3}, Lvideo/like/w1l$v;-><init>(Lvideo/like/w1l;IIZ)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
...
.end method

...
.method public final J(I)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
    if-nez p1, :cond_1

    return-void

    :cond_1
    invoke-direct {p0}, Lvideo/like/w1l;->B()Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-direct {p0, p1}, Lvideo/like/w1l;->x(I)V

    goto :goto_0

    :cond_2
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$u;

    invoke-direct {v1, p0, p1}, Lvideo/like/w1l$u;-><init>(Lvideo/like/w1l;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method public final K(Z)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
...
    invoke-direct {p0}, Lvideo/like/w1l;->B()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Lvideo/like/w1l;->r(Z)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$c;

    invoke-direct {v1, p0, p1}, Lvideo/like/w1l$c;-><init>(Lvideo/like/w1l;Z)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method public final L(II)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lvideo/like/w1l;->B()Z

    move-result v0

    if-eqz v0, :cond_1
...

    iget-object v0, p0, Lvideo/like/w1l;->g:Lvideo/like/t4e;

    if-eqz v0, :cond_2

    int-to-short p2, p2

    invoke-virtual {v0, p1, p2}, Lvideo/like/t4e;->b(IS)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$w;

    invoke-direct {v1, p0, p1, p2}, Lvideo/like/w1l$w;-><init>(Lvideo/like/w1l;II)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :cond_2
    :goto_0
    return-void
.end method

.method public final M(Landroid/util/SparseBooleanArray;Landroid/util/SparseBooleanArray;)V
    .locals 0

    if-eqz p1, :cond_0

    iput-object p1, p0, Lvideo/like/w1l;->d:Landroid/util/SparseBooleanArray;

    :cond_0
...
    if-eqz p2, :cond_1

    iput-object p2, p0, Lvideo/like/w1l;->f:Landroid/util/SparseBooleanArray;

    :cond_1
    invoke-static {p1}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    invoke-static {p2}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    return-void
.end method

.method public final onLinkdConnCookieChanged(I[B)V
    .locals 0

    return-void
.end method

.method public final onLinkdConnStat(I)V
    .locals 2

    iget-object v0, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    if-nez v0, :cond_0

    return-void

    :cond_0
    invoke-direct {p0}, Lvideo/like/w1l;->B()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, Lvideo/like/w1l;->s(I)V

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    new-instance v1, Lvideo/like/w1l$b;

    invoke-direct {v1, p0, p1}, Lvideo/like/w1l$b;-><init>(Lvideo/like/w1l;I)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method public final t(Landroid/content/Context;Lvideo/like/pl3;Lvideo/like/asa;Lvideo/like/y4o;Landroid/os/Handler;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/w1l;->z:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/w1l;->y:Lvideo/like/pl3;

    iput-object p3, p0, Lvideo/like/w1l;->x:Lvideo/like/asa;

    iput-object p4, p0, Lvideo/like/w1l;->w:Lvideo/like/y4o;

    iput-object p5, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    invoke-virtual {p5}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

...
    move-result-object p1

    iput-object p1, p0, Lvideo/like/w1l;->u:Landroid/os/Looper;

    iget-object p1, p0, Lvideo/like/w1l;->v:Landroid/os/Handler;

    iget-object p2, p0, Lvideo/like/w1l;->l:Ljava/lang/Runnable;

    sget-object p3, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 p4, 0x3

    invoke-virtual {p3, p4, p5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide p3

    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/utd.smali
~~~smali
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/utd;->c:Lvideo/like/ttd;

    iput-object p2, p0, Lvideo/like/utd;->z:Landroid/content/Context;

    check-cast p3, Lsg/bigo/titan/y$y;

    iput-object p3, p0, Lvideo/like/utd;->y:Lsg/bigo/titan/y$y;

    iput-object p4, p0, Lvideo/like/utd;->x:Lvideo/like/d3m;

    iput p5, p0, Lvideo/like/utd;->w:I

    iput-object p6, p0, Lvideo/like/utd;->v:Lvideo/like/std;

    iput-boolean p7, p0, Lvideo/like/utd;->u:Z

    iput-object p8, p0, Lvideo/like/utd;->b:Lvideo/like/ubn;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 10

    iget-object v5, p0, Lvideo/like/utd;->y:Lsg/bigo/titan/y$y;

    invoke-interface {v5}, Lvideo/like/qtd;->o()Lvideo/like/asa;

    move-result-object v2

    iget-object v0, p0, Lvideo/like/utd;->c:Lvideo/like/ttd;

    invoke-static {v0}, Lvideo/like/ttd;->D(Lvideo/like/ttd;)Lvideo/like/l91;

    move-result-object v4

    iget-object v0, p0, Lvideo/like/utd;->v:Lvideo/like/std;

    iget-boolean v7, v0, Lvideo/like/std;->w:Z

    iget v6, p0, Lvideo/like/utd;->w:I

    iget-object v0, p0, Lvideo/like/utd;->c:Lvideo/like/ttd;

    iget-object v1, p0, Lvideo/like/utd;->z:Landroid/content/Context;

    iget-object v3, p0, Lvideo/like/utd;->x:Lvideo/like/d3m;

    iget-boolean v8, p0, Lvideo/like/utd;->u:Z

    iget-object v9, p0, Lvideo/like/utd;->b:Lvideo/like/ubn;

    invoke-static/range {v0 .. v9}, Lvideo/like/ttd;->E(Lvideo/like/ttd;Landroid/content/Context;Lvideo/like/asa;Lvideo/like/d3m;Lvideo/like/l91;Lvideo/like/qtd;IZZLvideo/like/ubn;)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/am3.smali
~~~smali
.class public final Lvideo/like/am3;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/ibb;


# instance fields
.field private a:Ljava/lang/Runnable;

.field private final u:Ljava/lang/Object;

.field private v:Lvideo/like/urj;

.field private w:Landroid/os/Handler;

.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/vfa;

.field private z:Lvideo/like/fbb;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/fbb;Lvideo/like/vfa;Lvideo/like/e5b;)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-static {}, Lvideo/like/th4;->y()Landroid/os/Handler;

    move-result-object p1

    iput-object p1, p0, Lvideo/like/am3;->w:Landroid/os/Handler;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lvideo/like/am3;->u:Ljava/lang/Object;

    new-instance v0, Lvideo/like/am3$y;

    invoke-direct {v0, p0}, Lvideo/like/am3$y;-><init>(Lvideo/like/am3;)V

    iput-object v0, p0, Lvideo/like/am3;->a:Ljava/lang/Runnable;

    iput-object p2, p0, Lvideo/like/am3;->z:Lvideo/like/fbb;

    iput-object p3, p0, Lvideo/like/am3;->y:Lvideo/like/vfa;

    iput-object p4, p0, Lvideo/like/am3;->x:Lvideo/like/e5b;

    new-instance p2, Lvideo/like/am3$z;

    invoke-direct {p2, p0}, Lvideo/like/am3$z;-><init>(Lvideo/like/am3;)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
...

.method static synthetic a(Lvideo/like/am3;)Lvideo/like/fbb;
    .locals 0

    iget-object p0, p0, Lvideo/like/am3;->z:Lvideo/like/fbb;

    return-object p0
.end method
...

.method static synthetic b(Lvideo/like/am3;)Lvideo/like/e5b;
    .locals 0

    iget-object p0, p0, Lvideo/like/am3;->x:Lvideo/like/e5b;

    return-object p0
.end method

.method private h()Landroid/content/SharedPreferences;
    .locals 6

    iget-object v0, p0, Lvideo/like/am3;->y:Lvideo/like/vfa;

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->H()I

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "conn_stat_"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    const-wide v2, 0xffffffffL
...

    int-to-long v4, v0

    and-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;

    invoke-virtual {v1, v0}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v0

    return-object v0
.end method
...

.method static u(Lvideo/like/am3;)V
    .locals 3
...
~~~

### smali_classes6/video/like/q5e$z.smali
~~~smali
.class final Lvideo/like/q5e$z;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/q5e;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/z8j;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/q5e;


# direct methods
.method constructor <init>(Lvideo/like/q5e;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/q5e$z;->this$0:Lvideo/like/q5e;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic onPush(Lvideo/like/k5b;)V
    .locals 0

    check-cast p1, Lvideo/like/z8j;

    invoke-virtual {p0, p1}, Lvideo/like/q5e$z;->onPush(Lvideo/like/z8j;)V

    return-void
.end method

.method public onPush(Lvideo/like/z8j;)V
...
~~~

### smali_classes6/video/like/d7n.smali
~~~smali

    if-eqz v1, :cond_0

    invoke-static {v0}, Lvideo/like/v6n;->p(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lvideo/like/hpf;->l(J)V

    :cond_0
    return-void

    :cond_1
    invoke-virtual {v1}, Ljava/util/LinkedList;->removeFirst()Ljava/lang/Object;

    invoke-static {v1}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {v0}, Lvideo/like/v6n;->p(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lvideo/like/hpf;->l(J)V

    return-void

    :cond_2
    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v0

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

    if-nez v0, :cond_3

    return-void

    :cond_3
    invoke-virtual {v1}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lvideo/like/ah9;

    iget-wide v4, v0, Lvideo/like/ah9;->y:J

    iget-wide v2, p0, Lvideo/like/d7n;->z:J

    const-wide/16 v6, 0x0

    iget-object v1, p0, Lvideo/like/d7n;->y:Lvideo/like/v6n;

    const/4 v8, -0x1

    iget v9, v0, Lvideo/like/ah9;->w:I

    invoke-static/range {v1 .. v9}, Lvideo/like/v6n;->C(Lvideo/like/v6n;JJJII)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/bm3.smali
~~~smali

    goto :goto_0

    :cond_5
    iget v2, v1, Lvideo/like/urj;->f:I

    if-lez v2, :cond_6

    goto :goto_0

    :cond_6
    iget v2, v1, Lvideo/like/urj;->g:I

    if-lez v2, :cond_7

    goto :goto_0

    :cond_7
    iget v2, v1, Lvideo/like/urj;->h:I

    if-lez v2, :cond_8

    goto :goto_0

    :cond_8
    iget v2, v1, Lvideo/like/urj;->i:I

    if-lez v2, :cond_9

    :goto_0
    invoke-static {v0}, Lvideo/like/am3;->b(Lvideo/like/am3;)Lvideo/like/e5b;

    move-result-object v2

    invoke-interface {v2}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v1, Lvideo/like/urj;->x:I

    invoke-virtual {v1}, Lvideo/like/urj;->toString()Ljava/lang/String;

    invoke-static {v0}, Lvideo/like/am3;->a(Lvideo/like/am3;)Lvideo/like/fbb;

    move-result-object v0

    check-cast v0, Lvideo/like/y4o;

    invoke-virtual {v0, v1, v2}, Lvideo/like/y4o;->d(Lvideo/like/urj;I)V

    :cond_9
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_0
    .end packed-switch
.end method
...
...
~~~

### smali_classes6/video/like/y4o.smali
~~~smali
        Lvideo/like/y4o$w;
    }
.end annotation


# instance fields
.field private a:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lvideo/like/ibb;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/ArrayList;

.field private final c:Ljava/util/ArrayList;

.field private volatile d:Lvideo/like/kca;

.field private volatile u:Z

.field private v:Lvideo/like/dsa;

.field private w:Lsg/bigo/sdk/stat/HistoryItem;

.field private x:Lsg/bigo/sdk/stat/HistoryQueue;

.field private y:Lvideo/like/asa;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/asa;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lsg/bigo/sdk/stat/HistoryQueue;

    invoke-direct {v0}, Lsg/bigo/sdk/stat/HistoryQueue;-><init>()V

    iput-object v0, p0, Lvideo/like/y4o;->x:Lsg/bigo/sdk/stat/HistoryQueue;

    const/4 v0, 0x0

    iput-object v0, p0, Lvideo/like/y4o;->w:Lsg/bigo/sdk/stat/HistoryItem;

    new-instance v0, Lvideo/like/y4o$w;

    invoke-direct {v0, p0}, Lvideo/like/y4o$w;-><init>(Lvideo/like/y4o;)V

    const/4 v1, 0x0

    iput-boolean v1, p0, Lvideo/like/y4o;->u:Z

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lvideo/like/y4o;->a:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lvideo/like/y4o;->b:Ljava/util/ArrayList;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

...
    iput-object v1, p0, Lvideo/like/y4o;->c:Ljava/util/ArrayList;

    iput-object p1, p0, Lvideo/like/y4o;->z:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/y4o;->y:Lvideo/like/asa;

...
    invoke-interface {p2, v0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    invoke-static {}, Lvideo/like/th4;->y()Landroid/os/Handler;

    move-result-object p1

    new-instance p2, Lvideo/like/y4o$z;

    invoke-direct {p2, p0}, Lvideo/like/y4o$z;-><init>(Lvideo/like/y4o;)V

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method static a(Lvideo/like/y4o;)V
    .locals 2

    const/4 v0, 0x0

    iput-object v0, p0, Lvideo/like/y4o;->w:Lsg/bigo/sdk/stat/HistoryItem;

    iget-object v0, p0, Lvideo/like/y4o;->x:Lsg/bigo/sdk/stat/HistoryQueue;

    const v1, 0x7dfc8

    invoke-virtual {v0, v1}, Lsg/bigo/sdk/stat/HistoryQueue;->removeFirst(I)V

    iget-object v0, p0, Lvideo/like/y4o;->x:Lsg/bigo/sdk/stat/HistoryQueue;

    iget-object v1, p0, Lvideo/like/y4o;->z:Landroid/content/Context;

    invoke-virtual {v0, v1}, Lsg/bigo/sdk/stat/HistoryQueue;->save(Landroid/content/Context;)V

    invoke-static {}, Lvideo/like/th4;->y()Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lvideo/like/a5o;

    invoke-direct {v1, p0}, Lvideo/like/a5o;-><init>(Lvideo/like/y4o;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
...

    return-void
...

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Lsg/bigo/sdk/stat/HistoryQueue;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    iput-boolean v0, p0, Lvideo/like/y4o;->u:Z

    iget-object v0, p0, Lvideo/like/y4o;->x:Lsg/bigo/sdk/stat/HistoryQueue;

    invoke-virtual {v0}, Lsg/bigo/sdk/stat/HistoryQueue;->getFirst()Lsg/bigo/sdk/stat/HistoryItem;

    move-result-object v0

    iput-object v0, p0, Lvideo/like/y4o;->w:Lsg/bigo/sdk/stat/HistoryItem;

    iget v0, v0, Lsg/bigo/sdk/stat/HistoryItem;->uri:I

    iget-object v0, p0, Lvideo/like/y4o;->x:Lsg/bigo/sdk/stat/HistoryQueue;

    invoke-virtual {v0}, Lsg/bigo/sdk/stat/HistoryQueue;->size()I

    iget-object v0, p0, Lvideo/like/y4o;->y:Lvideo/like/asa;

    iget-object v1, p0, Lvideo/like/y4o;->w:Lsg/bigo/sdk/stat/HistoryItem;

    iget-object v1, v1, Lsg/bigo/sdk/stat/HistoryItem;->mData:Lsg/bigo/svcapi/IProtocolSerializable;

    new-instance v2, Lvideo/like/b5o;

    invoke-direct {v2, p0}, Lvideo/like/b5o;-><init>(Lvideo/like/y4o;)V

    invoke-interface {v0, v1, v2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_1
    :goto_0
    const/4 v0, 0x0

    :try_start_1
    iput-boolean v0, p0, Lvideo/like/y4o;->u:Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    :goto_1
    return-void

    :goto_2
    :try_start_2
    monitor-exit p0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0
.end method
...

.method static synthetic v(Lvideo/like/y4o;)Z
    .locals 0

    iget-boolean p0, p0, Lvideo/like/y4o;->u:Z

    return p0
.end method

.method static synthetic w(Lvideo/like/y4o;)Ljava/util/ArrayList;
...
    return-void
.end method

.method public final e(ILvideo/like/o2g;)V
    .locals 2

    invoke-interface {p2}, Lvideo/like/o2g;->size()I

    move-result v0

    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v0

    sget-object v1, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v0, v1}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    invoke-interface {p2, v0}, Lvideo/like/o2g;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    move-result-object p2

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;

    new-instance v0, Lsg/bigo/sdk/stat/proto/PWeiHuiNormalStats;

    invoke-direct {v0}, Lsg/bigo/sdk/stat/proto/PWeiHuiNormalStats;-><init>()V

    iput p1, v0, Lsg/bigo/sdk/stat/proto/PWeiHuiNormalStats;->mRuri:I

    iget-object p1, p0, Lvideo/like/y4o;->y:Lvideo/like/asa;

    invoke-interface {p1}, Lvideo/like/e5b;->g()I

    move-result v1

    iput v1, v0, Lsg/bigo/sdk/stat/proto/PWeiHuiNormalStats;->mSeqId:I

    invoke-virtual {p2}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object p2

    iput-object p2, v0, Lsg/bigo/sdk/stat/proto/PWeiHuiNormalStats;->mPayLoad:[B

    invoke-interface {p1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    return-void
.end method

.method public final f(Lvideo/like/kca;)V
    .locals 5

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    monitor-enter p0

    :try_start_0
    iput-object p1, p0, Lvideo/like/y4o;->d:Lvideo/like/kca;

    iget-object p1, p0, Lvideo/like/y4o;->d:Lvideo/like/kca;

    if-eqz p1, :cond_0

    iget-object p1, p0, Lvideo/like/y4o;->b:Ljava/util/ArrayList;

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, Lvideo/like/y4o;->c:Ljava/util/ArrayList;

...
    invoke-virtual {v1, p1}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

...
    iget-object p1, p0, Lvideo/like/y4o;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    iget-object p1, p0, Lvideo/like/y4o;->c:Ljava/util/ArrayList;

    invoke-virtual {p1}, Ljava/util/ArrayList;->clear()V

    goto :goto_0

    :catchall_0
    move-exception p1
...
~~~

### smali_classes6/video/like/itd.smali
~~~smali
.class public final Lvideo/like/itd;
.super Lvideo/like/xtd;


# instance fields
.field private f:J

.field private g:I

.field private h:Lvideo/like/fda;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;JILvideo/like/fda;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-wide p5, p0, Lvideo/like/itd;->f:J

    iput p7, p0, Lvideo/like/itd;->g:I

    iput-object p8, p0, Lvideo/like/itd;->h:Lvideo/like/fda;

    return-void
.end method

.method static synthetic f(Lvideo/like/itd;Lvideo/like/nsj;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/itd;->g(Lvideo/like/nsj;)V

    return-void
.end method

.method private g(Lvideo/like/nsj;)V
    .locals 12

    invoke-virtual {p1}, Lvideo/like/nsj;->toString()Ljava/lang/String;

    iget v0, p1, Lvideo/like/nsj;->x:I

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    iget-wide v4, p1, Lvideo/like/nsj;->z:J

    iget-boolean v6, p1, Lvideo/like/nsj;->w:Z

    iget-boolean v7, p1, Lvideo/like/nsj;->v:Z

    iget-object v8, p1, Lvideo/like/nsj;->u:Ljava/util/HashMap;

    iget-object v9, p1, Lvideo/like/nsj;->b:Ljava/util/HashMap;

    iget-boolean v10, p1, Lvideo/like/nsj;->c:Z

    const/4 v3, 0x0

    move-object v2, p0
...
    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/nsj;

    invoke-direct {v0}, Lvideo/like/nsj;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 3

    new-instance v0, Lvideo/like/msj;

    invoke-direct {v0}, Lvideo/like/msj;-><init>()V

    iget-wide v1, p0, Lvideo/like/itd;->f:J

    iput-wide v1, v0, Lvideo/like/msj;->z:J

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    iput v1, v0, Lvideo/like/msj;->y:I

    iget v1, p0, Lvideo/like/itd;->g:I

    iput v1, v0, Lvideo/like/msj;->x:I

    iget-object v1, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v1}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/msj;->w:Ljava/lang/String;

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, Lvideo/like/itd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1

    instance-of v0, p1, Lvideo/like/nsj;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/nsj;

    invoke-direct {p0, p1}, Lvideo/like/itd;->g(Lvideo/like/nsj;)V

    const/4 p1, 0x1

    return p1
...

    :cond_0
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/msj;

    invoke-virtual {v2}, Lvideo/like/msj;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x103601

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/itd$z;

    invoke-direct {v1, p0}, Lvideo/like/itd$z;-><init>(Lvideo/like/itd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/msj;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/el0.smali
~~~smali

    new-instance v4, Lvideo/like/gl0;

    iget-object v5, v11, Lvideo/like/std;->u:Lvideo/like/vtd;

    invoke-direct {v4, v5}, Lvideo/like/gl0;-><init>(Lvideo/like/vtd;)V

    invoke-virtual {v2, v4}, Lvideo/like/ci0;->m(Lvideo/like/rpa;)V

    :goto_3
    const/4 v2, 0x3

    move/from16 v4, p4

    if-ne v4, v2, :cond_5

    new-instance v2, Lvideo/like/cud;

    new-instance v4, Lvideo/like/jtd;

    iget-object v5, v3, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    invoke-static {}, Lsg/bigo/sdk/network/extra/NetworkReceiver;->w()Lsg/bigo/sdk/network/extra/NetworkReceiver;

    move-result-object v6

    invoke-direct {v4, v10, v5, v6, v1}, Lvideo/like/jtd;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/wza;Lvideo/like/epa;)V

    iget-object v1, v3, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    invoke-direct {v2, v4, v1}, Lvideo/like/cud;-><init>(Lvideo/like/ira;Lvideo/like/vfa;)V

    iput-object v2, v0, Lvideo/like/el0;->y:Lvideo/like/cud;

    new-instance v8, Lvideo/like/f48;

    invoke-direct {v8}, Lvideo/like/f48;-><init>()V

    new-instance v14, Lvideo/like/o5e;

    iget-object v3, v3, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    iget-object v4, v0, Lvideo/like/el0;->y:Lvideo/like/cud;

    new-instance v5, Lvideo/like/lol;

    invoke-direct {v5, v10}, Lvideo/like/lol;-><init>(Landroid/content/Context;)V

    invoke-static {}, Lsg/bigo/sdk/network/extra/NetworkReceiver;->w()Lsg/bigo/sdk/network/extra/NetworkReceiver;

    move-result-object v6

    new-instance v7, Lvideo/like/s1d;

    invoke-direct {v7, v10}, Lvideo/like/s1d;-><init>(Landroid/content/Context;)V

    const/4 v9, 0x0

    move-object v1, v14

    move-object/from16 v2, p1

    invoke-direct/range {v1 .. v9}, Lvideo/like/o5e;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V

    iput-object v14, v0, Lvideo/like/el0;->z:Lvideo/like/o5e;

    invoke-static {v14, v14}, Lvideo/like/dl0;->c(Lvideo/like/o5e;Lvideo/like/o5e;)V

    iget-object v1, v0, Lvideo/like/el0;->z:Lvideo/like/o5e;

    new-instance v2, Lvideo/like/hl0;

    invoke-direct {v2, v13, v12, v11}, Lvideo/like/hl0;-><init>(Lvideo/like/f27;Lsg/bigo/titan/y;Lvideo/like/std;)V

    invoke-virtual {v1, v2}, Lvideo/like/lh1;->b2(Lvideo/like/dsa;)V
...

    :cond_5
    invoke-static {}, Lvideo/like/xgi;->y()Lvideo/like/xgi;

    move-result-object v1

    new-instance v2, Lvideo/like/el0$z;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    invoke-virtual {v1, v2, v10}, Lvideo/like/xgi;->x(Lvideo/like/xgi$x;Landroid/content/Context;)V

    return-void
.end method

.method static synthetic D(Lvideo/like/el0;)Lvideo/like/uip;
    .locals 0

    iget-object p0, p0, Lvideo/like/el0;->a:Lvideo/like/uip;

    return-object p0
.end method

.method static E(Lvideo/like/el0;II)V
    .locals 3

    iget-object p0, p0, Lvideo/like/el0;->v:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

...
    invoke-static {}, Lvideo/like/dl0;->v()Lvideo/like/dl0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/dl0;->u()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    if-eq v0, v2, :cond_1

    if-eq v0, v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    :cond_1
    :goto_0
    return v1
.end method

.method public final h()Lvideo/like/ira;
    .locals 1

    iget-object v0, p0, Lvideo/like/el0;->y:Lvideo/like/cud;

    return-object v0
.end method

.method public final i(I)Z
    .locals 1

    invoke-static {}, Lvideo/like/dl0;->v()Lvideo/like/dl0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lvideo/like/dl0;->e(I)Z

    move-result p1

    return p1
.end method

.method public final m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;",
            "Lvideo/like/n1l;",
            ")Z"
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/el0;->x:Lvideo/like/p4n;

    invoke-virtual {v0}, Lvideo/like/p4n;->z()I

    move-result v0

...
    :cond_3
    if-eqz p3, :cond_4

    invoke-static {}, Lvideo/like/dl0;->v()Lvideo/like/dl0;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1, v1, p3}, Lvideo/like/dl0;->w(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z

    move-result p1

    goto :goto_2

    :cond_4
    invoke-static {}, Lvideo/like/dl0;->v()Lvideo/like/dl0;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lvideo/like/dl0;->h(Lvideo/like/k5b;)Z

    move-result p1

    :goto_2
    return p1
.end method

.method public final o()Lvideo/like/asa;
    .locals 1

    iget-object v0, p0, Lvideo/like/el0;->z:Lvideo/like/o5e;

    return-object v0
.end method

.method public final p(Lvideo/like/l8l;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)Z"
        }
    .end annotation

    invoke-static {}, Lvideo/like/dl0;->v()Lvideo/like/dl0;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p1}, Lvideo/like/dl0;->d(Lvideo/like/l8l;)Z

    move-result p1

    return p1
.end method

.method public final s0()Ljava/lang/Object;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final t(Ljava/lang/String;Lcom/google/protobuf/GeneratedMessageLite;Lsg/bigo/protox/api/PBRequestCallback;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
...
~~~

### smali_classes6/video/like/wsd.smali
~~~smali
.field private k:I

.field private l:Ljava/lang/String;

.field private m:B
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SupportAnnotationUsage"
        }
    .end annotation
.end field

.field private n:I

.field private o:Ljava/lang/String;

.field private p:B

.field private q:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;JIIBILjava/lang/String;BI)V
    .locals 0
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SupportAnnotationUsage"
        }
    .end annotation

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p5, p0, Lvideo/like/wsd;->g:Ljava/lang/String;

    iput-object p6, p0, Lvideo/like/wsd;->h:Ljava/lang/String;

    iput-wide p7, p0, Lvideo/like/wsd;->i:J

    iput p9, p0, Lvideo/like/wsd;->j:I

    iput-object p4, p0, Lvideo/like/wsd;->f:Lvideo/like/fda;

    iput p10, p0, Lvideo/like/wsd;->k:I

    iput-byte p11, p0, Lvideo/like/wsd;->m:B

    iput p12, p0, Lvideo/like/wsd;->n:I

    iput-object p13, p0, Lvideo/like/wsd;->o:Ljava/lang/String;

    iput-byte p14, p0, Lvideo/like/wsd;->p:B

    iput p15, p0, Lvideo/like/wsd;->q:I

    return-void
.end method

.method static synthetic f(Lvideo/like/wsd;Lvideo/like/qrj;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/wsd;->g(Lvideo/like/qrj;)V

    return-void
.end method

.method private g(Lvideo/like/qrj;)V
    .locals 10

    invoke-static {p1}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    iget v0, p1, Lvideo/like/qrj;->z:I

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_1
...

    iget-object v0, p1, Lvideo/like/qrj;->u:Lvideo/like/vsj;

    invoke-static {v0}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;

    iget-short v0, p1, Lvideo/like/qrj;->c:S

    iget-object v1, p1, Lvideo/like/qrj;->d:Ljava/util/LinkedHashMap;

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    iget-short v0, p1, Lvideo/like/qrj;->i:S

    iget-object v1, p1, Lvideo/like/qrj;->j:Ljava/util/LinkedHashMap;

    invoke-interface {v2, v0, v1}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v2}, Lvideo/like/ira;->O()I

    move-result v0

    invoke-interface {v2}, Lvideo/like/ira;->a0()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    move v9, v0

    goto :goto_0

    :cond_0
    const/4 v9, 0x0

    :goto_0
    iget-object v4, p0, Lvideo/like/wsd;->l:Ljava/lang/String;

    iget-short v5, p1, Lvideo/like/qrj;->k:S

    iget-object v6, p1, Lvideo/like/qrj;->l:Ljava/util/LinkedHashMap;

    iget-short v7, p1, Lvideo/like/qrj;->m:S

    iget v8, p1, Lvideo/like/qrj;->n:I

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface/range {v3 .. v9}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    iget-object v0, p1, Lvideo/like/qrj;->u:Lvideo/like/vsj;
...

    iget-object v0, v0, Lvideo/like/vsj;->y:[B
...

    iget-object p1, p1, Lvideo/like/qrj;->g:[B

    iget-object v1, p0, Lvideo/like/wsd;->f:Lvideo/like/fda;

    if-eqz v1, :cond_3
...

    new-instance v3, Landroid/os/Bundle;
...

    invoke-direct {v3}, Landroid/os/Bundle;-><init>()V

    const-string v4, "result_code"
...

    invoke-virtual {v3, v4, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v2, "cookie"

    invoke-virtual {v3, v2, v0}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    const-string v0, "salt"

    invoke-virtual {v3, v0, p1}, Landroid/os/Bundle;->putByteArray(Ljava/lang/String;[B)V

    invoke-interface {v1, v3}, Lvideo/like/fda;->onResult(Landroid/os/Bundle;)V

    goto :goto_2

    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "LbsCheckPinCode failed, resCode:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lvideo/like/qrj;->z:I

    const-string v2, "LbsCheckPinCode"

...
    invoke-static {v0, v1, v2}, Lvideo/like/kt4;->z(Ljava/lang/StringBuilder;ILjava/lang/String;)V

...

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/qrj;

    invoke-direct {v0}, Lvideo/like/qrj;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 8

    new-instance v0, Lvideo/like/prj;

    invoke-direct {v0}, Lvideo/like/prj;-><init>()V

    iget-object v1, p0, Lvideo/like/wsd;->g:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/prj;->x:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/wsd;->h:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/prj;->w:Ljava/lang/String;

    iget-wide v1, p0, Lvideo/like/wsd;->i:J

    iput-wide v1, v0, Lvideo/like/prj;->z:J

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v0, Lvideo/like/prj;->y:I

    iget v2, p0, Lvideo/like/wsd;->j:I

    int-to-short v3, v2

    iput-short v3, v0, Lvideo/like/prj;->v:S

    iget-object v3, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v3}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    iput-object v4, v0, Lvideo/like/prj;->u:Ljava/lang/String;

    iget v4, p0, Lvideo/like/wsd;->k:I

    iput v4, v0, Lvideo/like/prj;->c:I

    iget-object v4, p0, Lvideo/like/wsd;->o:Ljava/lang/String;

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v4

    :goto_0
    iput-object v4, v0, Lvideo/like/prj;->d:Ljava/lang/String;

    invoke-interface {v1}, Lvideo/like/ira;->j()S

    move-result v2

    iput-short v2, v0, Lvideo/like/prj;->f:S
...

    invoke-interface {v1}, Lvideo/like/ira;->C()S
...

    move-result v2

    iput-short v2, v0, Lvideo/like/prj;->g:S

    invoke-interface {v1}, Lvideo/like/ira;->t()B

    move-result v2

    iput-byte v2, v0, Lvideo/like/prj;->h:B

    iget-byte v2, p0, Lvideo/like/wsd;->m:B

    iput-byte v2, v0, Lvideo/like/prj;->o:B

    invoke-static {v3}, Lvideo/like/an0;->z(Landroid/content/Context;)I

    move-result v2

    invoke-static {v2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lvideo/like/prj;->q:Ljava/lang/String;

    invoke-static {v3}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v2

    invoke-static {v3}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4, v3}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, Lvideo/like/wsd;->l:Ljava/lang/String;
...

    const/4 v2, 0x0

    const/4 v5, 0x3

    if-eqz v4, :cond_1
...

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v7, 0x5
...

    if-lt v6, v7, :cond_1

    invoke-virtual {v4, v2, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v4

    goto :goto_1

    :cond_1
    const-string v6, ""

    move-object v4, v6

    :goto_1
    iget-object v7, p0, Lvideo/like/wsd;->l:Ljava/lang/String;

    invoke-interface {v1, v7}, Lvideo/like/ira;->getHardCodeProxyConfig(Ljava/lang/String;)[I

    move-result-object v1

    if-eqz v1, :cond_2

    array-length v7, v1

    if-ne v7, v5, :cond_2

    const/4 v5, 0x2

    aget v5, v1, v5

    iput v5, v0, Lvideo/like/prj;->i:I

    aget v2, v1, v2

    int-to-short v2, v2

    iput-short v2, v0, Lvideo/like/prj;->j:S

    const/4 v2, 0x1

    aget v1, v1, v2

    iput v1, v0, Lvideo/like/prj;->k:I

    :cond_2
    iput-object v6, v0, Lvideo/like/prj;->l:Ljava/lang/String;

    iput-object v4, v0, Lvideo/like/prj;->m:Ljava/lang/String;

    invoke-static {v3}, Lvideo/like/oph;->y(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/prj;->n:Ljava/lang/String;

    iget v1, p0, Lvideo/like/wsd;->n:I

    iput v1, v0, Lvideo/like/prj;->r:I

    iget-byte v1, p0, Lvideo/like/wsd;->p:B

...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/prj;

    invoke-virtual {v2}, Lvideo/like/prj;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x3ee01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/wsd$z;

    invoke-direct {v1, p0}, Lvideo/like/wsd$z;-><init>(Lvideo/like/wsd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/prj;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/w1b$x.smali
~~~smali

    move-result-object p2

    iget-object p5, p0, Lvideo/like/w1b$x;->traceSpan:Lvideo/like/orp;

    invoke-virtual {p1, p2, p5}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x1

    iput-boolean p1, v7, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;->tracing:Z

    :cond_0
    iget-object p1, p0, Lvideo/like/w1b$x;->this$0:Lvideo/like/w1b;

    invoke-virtual {p1, v7}, Lvideo/like/w1b;->i(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;)Z

    move-result p1

    if-nez p1, :cond_1

    if-lez p3, :cond_1

    if-lez p4, :cond_1

    iget-boolean p1, p0, Lvideo/like/w1b$x;->multiRes:Z

    if-eqz p1, :cond_1

    iget-object p1, p0, Lvideo/like/w1b$x;->this$0:Lvideo/like/w1b;

    invoke-static {p1}, Lvideo/like/w1b;->x(Lvideo/like/w1b;)Lvideo/like/e5b;

    move-result-object p1

    invoke-interface {p1, p3, p4}, Lvideo/like/e5b;->l(II)V

    :cond_1
    return-void
.end method

.method public onResponse(Lvideo/like/k5b;)V
    .locals 1

    const-string p1, "IPCServer"

    const-string v0, "onResponse with iprotocol is called"

    invoke-static {p1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public onTimeout()V
    .locals 4

    new-instance v0, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;

    iget v1, p0, Lvideo/like/w1b$x;->callbackCode:I

    const/4 v2, 0x0

    const/4 v3, 0x0

    invoke-direct {v0, v2, v3, v1}, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;-><init>(Lvideo/like/k5b;BI)V

    invoke-virtual {p0}, Lvideo/like/u2l;->getExtras()Ljava/util/HashMap;

    move-result-object v1

    invoke-virtual {v0, v1}, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;->setExtraMap(Ljava/util/HashMap;)V

    iget-object v1, p0, Lvideo/like/w1b$x;->this$0:Lvideo/like/w1b;

    invoke-virtual {v1, v0}, Lvideo/like/w1b;->i(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;)Z

...
    iget-object v0, p0, Lvideo/like/w1b$x;->traceSpan:Lvideo/like/orp;

    if-eqz v0, :cond_0

...
~~~

### smali_classes6/video/like/q5e.smali
~~~smali
.class public final Lvideo/like/q5e;
.super Lvideo/like/mh1;


# instance fields
.field private W:Z

.field private X:J

.field private Y:J

.field private Z:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V
    .locals 0

    invoke-direct/range {p0 .. p8}, Lvideo/like/mh1;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V

    new-instance p1, Lvideo/like/q5e$z;

    invoke-direct {p1, p0}, Lvideo/like/q5e$z;-><init>(Lvideo/like/q5e;)V

    invoke-virtual {p0, p1}, Lvideo/like/mh1;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/q5e$y;

    invoke-direct {p1, p0}, Lvideo/like/q5e$y;-><init>(Lvideo/like/q5e;)V

    invoke-virtual {p0, p1}, Lvideo/like/mh1;->J(Lvideo/like/l8l;)V

    return-void
.end method


# virtual methods
.method public final declared-synchronized D0(Z)V
    .locals 5

    monitor-enter p0

    :try_start_0
    iget-boolean v0, p0, Lvideo/like/q5e;->Z:Z

    if-eq v0, p1, :cond_2

    iput-boolean p1, p0, Lvideo/like/q5e;->Z:Z

    const-wide/16 v0, 0x0

    if-eqz p1, :cond_0

    iget-wide v2, p0, Lvideo/like/q5e;->X:J

    cmp-long v4, v2, v0

    if-nez v4, :cond_0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
...

    move-result-wide v0

...
    invoke-virtual {v0}, Lvideo/like/s1d;->z()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final P0()V
    .locals 5

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v0

    iget-boolean v0, v0, Lvideo/like/ci0;->c:Z

    if-eqz v0, :cond_1

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x20

    const-string v2, "jobscheduler"

    const/16 v3, 0x1f

    iget-object v4, p0, Lvideo/like/mh1;->f:Landroid/content/Context;

    if-lt v0, v3, :cond_0

    sget-object v0, Lsg/bigo/sdk/network/linkd/PushPingJobService;->x:Lvideo/like/asa;

    invoke-virtual {v4, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobScheduler;

    invoke-virtual {v0, v1}, Landroid/app/job/JobScheduler;->cancel(I)V

    goto :goto_0

    :cond_0
    sget-object v0, Lsg/bigo/sdk/network/linkd/PushPingJobService;->x:Lvideo/like/asa;

    invoke-virtual {v4, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/app/job/JobScheduler;

    invoke-virtual {v0, v1}, Landroid/app/job/JobScheduler;->cancel(I)V

    iget-object v0, p0, Lvideo/like/mh1;->i:Lvideo/like/cra;

    check-cast v0, Lvideo/like/s1d;

    invoke-virtual {v0}, Lvideo/like/s1d;->y()V

    :cond_1
    :goto_0
    return-void
.end method

.method public final y0()J
    .locals 2

    iget-wide v0, p0, Lvideo/like/q5e;->X:J

    return-wide v0
.end method

.method public final z0()J
    .locals 2

...
    iget-wide v0, p0, Lvideo/like/q5e;->Y:J

    return-wide v0
.end method
...
~~~

### smali_classes6/video/like/rsd.smali
~~~smali
.class public final Lvideo/like/rsd;
.super Lvideo/like/xtd;


# instance fields
.field private f:Lvideo/like/vfa;

.field private g:Lvideo/like/fda;

.field private h:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;Lvideo/like/fda;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/rsd;->f:Lvideo/like/vfa;

    iput-object p5, p0, Lvideo/like/rsd;->g:Lvideo/like/fda;

    return-void
.end method

.method static synthetic f(Lvideo/like/rsd;Lvideo/like/xhi;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/rsd;->g(Lvideo/like/xhi;)V

    return-void
.end method

.method private g(Lvideo/like/xhi;)V
    .locals 10

    invoke-virtual {p1}, Lvideo/like/xhi;->toString()Ljava/lang/String;

    iget v0, p1, Lvideo/like/xhi;->z:I

    iget-object v1, p0, Lvideo/like/rsd;->f:Lvideo/like/vfa;

    const/16 v2, 0xc8

    const-string v3, "LbsActivateVisitorAccount"

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    if-ne v0, v2, :cond_4

    iget-object v0, p1, Lvideo/like/xhi;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

...
    if-eqz v5, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvideo/like/mb2;

    invoke-virtual {v5}, Lvideo/like/mb2;->toString()Ljava/lang/String;

    goto :goto_0

    :cond_0
    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->b()Lcom/yy/sdk/config/NetworkData;

    move-result-object v2

    invoke-interface {v2}, Lvideo/like/vza;->getLinkdAddressPool()Lsg/bigo/svcapi/network/z;

    move-result-object v2

    invoke-static {v0}, Lvideo/like/oph;->z(Ljava/util/ArrayList;)Ljava/util/ArrayList;

    move-result-object v0

    check-cast v2, Lsg/bigo/sdk/network/linkd/LinkdAddressPool;

    invoke-virtual {v2, v0}, Lsg/bigo/sdk/network/linkd/LinkdAddressPool;->i(Ljava/util/ArrayList;)V
...
    div-long/2addr v5, v7

    long-to-int v3, v5

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v5

    invoke-virtual {v1, v3, v5, v6}, Lvideo/like/pl3;->l(IJ)V

    iget v3, p1, Lvideo/like/xhi;->x:I

    if-gtz v3, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v1, v3}, Lvideo/like/pl3;->j(I)V

    :goto_2
    iget v3, p1, Lvideo/like/xhi;->u:I

    invoke-virtual {v1, v3}, Lvideo/like/pl3;->k(I)V

    invoke-virtual {v1}, Lvideo/like/pl3;->h()V

    iget-short v1, p1, Lvideo/like/xhi;->f:S

    iget-object v3, p1, Lvideo/like/xhi;->g:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v1, v3}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    iget-short v1, p1, Lvideo/like/xhi;->h:S

    iget-object v3, p1, Lvideo/like/xhi;->i:Ljava/util/LinkedHashMap;

    invoke-interface {v4, v1, v3}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v4}, Lvideo/like/ira;->O()I

    move-result v1

    invoke-interface {v4}, Lvideo/like/ira;->a0()Z

    move-result v3

    if-eqz v3, :cond_3

    :goto_3
    move v9, v1

    goto :goto_4

    :cond_3
    iget v1, p1, Lvideo/like/xhi;->u:I

    goto :goto_3

    :goto_4
    iget-object v4, p0, Lvideo/like/rsd;->h:Ljava/lang/String;

    iget-short v5, p1, Lvideo/like/xhi;->j:S

    iget-object v6, p1, Lvideo/like/xhi;->k:Ljava/util/LinkedHashMap;

    iget-short v7, p1, Lvideo/like/xhi;->l:S

    iget v8, p1, Lvideo/like/xhi;->m:I

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface/range {v3 .. v9}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

    iget-object p1, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

...
    invoke-static {p1}, Lsg/bigo/sdk/network/util/y;->c(Landroid/content/Context;)V

    iget-object p1, p0, Lvideo/like/rsd;->g:Lvideo/like/fda;

    if-eqz p1, :cond_8

...
    new-instance v1, Landroid/os/Bundle;

...
    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    const-string v3, "result_code"

...
    invoke-virtual {v1, v3, v2}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    const-string v2, "account_changed"

    invoke-virtual {v1, v2, v0}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-interface {p1, v1}, Lvideo/like/fda;->onResult(Landroid/os/Bundle;)V

    goto :goto_5

    :cond_4
    const/16 p1, 0x228

    if-ne v0, p1, :cond_5

    const-string p1, "activate visitor account bug service unavailable"

    invoke-static {v3, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    invoke-interface {v4}, Lvideo/like/ira;->U()V

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->F()V

    const/16 p1, 0x10

...
    invoke-direct {p0, p1}, Lvideo/like/rsd;->h(I)V

...
    goto :goto_5

    :cond_5
    const/16 p1, 0x20f

    if-ne v0, p1, :cond_6

    const/16 p1, 0x16

    invoke-direct {p0, p1}, Lvideo/like/rsd;->h(I)V

    goto :goto_5

    :cond_6
    const/16 p1, 0xa

    if-ne v0, p1, :cond_7

    const/16 p1, 0x2b

    invoke-direct {p0, p1}, Lvideo/like/rsd;->h(I)V

    goto :goto_5

    :cond_7
    invoke-direct {p0, v0}, Lvideo/like/rsd;->h(I)V

    :cond_8
    :goto_5
    return-void
.end method

.method private h(I)V
    .locals 2

...

.method public final e()V
    .locals 1

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/xhi;

    invoke-direct {v0}, Lvideo/like/xhi;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 8

    new-instance v0, Lvideo/like/whi;

    invoke-direct {v0}, Lvideo/like/whi;-><init>()V

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v0, Lvideo/like/whi;->z:I

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v2

    iget-object v2, v2, Lvideo/like/ci0;->f:Ljava/lang/String;

    iput-object v2, v0, Lvideo/like/whi;->y:Ljava/lang/String;

    iget-object v2, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v2}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v0, Lvideo/like/whi;->x:Ljava/lang/String;

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v3

    iget-short v3, v3, Lvideo/like/ci0;->e:S

    iput-short v3, v0, Lvideo/like/whi;->w:S

    invoke-interface {v1}, Lvideo/like/ira;->j()S

    move-result v3

    iput-short v3, v0, Lvideo/like/whi;->v:S

    invoke-interface {v1}, Lvideo/like/ira;->C()S

    move-result v3

    iput-short v3, v0, Lvideo/like/whi;->u:S

    invoke-static {v2}, Lvideo/like/mnq;->i(Landroid/content/Context;)I
...

    move-result v3
...

    invoke-static {v2}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4, v2}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lvideo/like/rsd;->h:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v5, 0x3

    if-eqz v4, :cond_0

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v7, 0x5

    if-lt v6, v7, :cond_0

    invoke-virtual {v4, v3, v5}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v5}, Ljava/lang/String;->substring(I)Ljava/lang/String;
...

    move-result-object v4

    goto :goto_0

    :cond_0
...
    const-string v6, ""

    move-object v4, v6

    :goto_0
    iget-object v7, p0, Lvideo/like/rsd;->h:Ljava/lang/String;

    invoke-interface {v1, v7}, Lvideo/like/ira;->getHardCodeProxyConfig(Ljava/lang/String;)[I

    move-result-object v1

    if-eqz v1, :cond_1

    array-length v7, v1

    if-ne v7, v5, :cond_1

    const/4 v5, 0x2

    aget v5, v1, v5

    iput v5, v0, Lvideo/like/whi;->b:I

    aget v3, v1, v3

    int-to-short v3, v3

    iput-short v3, v0, Lvideo/like/whi;->c:S

    const/4 v3, 0x1

    aget v1, v1, v3

    iput v1, v0, Lvideo/like/whi;->d:I

    :cond_1
    iput-object v6, v0, Lvideo/like/whi;->f:Ljava/lang/String;

    iput-object v4, v0, Lvideo/like/whi;->g:Ljava/lang/String;

    invoke-static {v2}, Lvideo/like/oph;->y(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/whi;->h:Ljava/lang/String;

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/ci0;->z()Lvideo/like/tea;

...
    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/whi;

    invoke-virtual {v2}, Lvideo/like/whi;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x10cc01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    new-instance v1, Lvideo/like/rsd$z;

    invoke-direct {v1, p0}, Lvideo/like/rsd$z;-><init>(Lvideo/like/rsd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/whi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/w1b.smali
~~~smali
# interfaces
.implements Lvideo/like/qpa;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lvideo/like/w1b$x;
    }
.end annotation


# instance fields
.field private b:Lj$/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj$/util/concurrent/ConcurrentHashMap<",
            "Ljava/lang/Integer;",
            "Lvideo/like/orp;",
            ">;"
        }
    .end annotation
.end field

.field private u:Lj$/util/concurrent/ConcurrentHashMap;

.field private v:Lj$/util/concurrent/ConcurrentHashMap;

.field private w:Lvideo/like/y1b;

.field private x:Lvideo/like/asa;

.field private y:Lvideo/like/e5b;


# direct methods
.method public constructor <init>(Lvideo/like/e5b;Lvideo/like/asa;)V
    .locals 1

    invoke-direct {p0}, Lvideo/like/npa$z;-><init>()V

    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lvideo/like/w1b;->v:Lj$/util/concurrent/ConcurrentHashMap;

    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lvideo/like/w1b;->u:Lj$/util/concurrent/ConcurrentHashMap;

    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, p0, Lvideo/like/w1b;->b:Lj$/util/concurrent/ConcurrentHashMap;

    iput-object p1, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

    iput-object p2, p0, Lvideo/like/w1b;->x:Lvideo/like/asa;

    new-instance p1, Lvideo/like/y1b;

    invoke-direct {p1, p0}, Lvideo/like/y1b;-><init>(Lvideo/like/qpa;)V

    iput-object p1, p0, Lvideo/like/w1b;->w:Lvideo/like/y1b;

    return-void
.end method

.method static synthetic x(Lvideo/like/w1b;)Lvideo/like/e5b;
    .locals 0

...
    iget-object p0, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

...
    return-object p0
.end method

.method static synthetic y(Lvideo/like/w1b;)Lj$/util/concurrent/ConcurrentHashMap;
...
    .locals 0

    iget-object p0, p0, Lvideo/like/w1b;->b:Lj$/util/concurrent/ConcurrentHashMap;

    return-object p0
.end method


# virtual methods
.method public final F3(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveLinkdListenerEntity;)V
    .locals 1

    if-nez p1, :cond_0

    const-string p1, "IPCServer"

    const-string v0, "handleRemoveStateListener got null unRegPushEntity"

    invoke-static {p1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
...
    iget-object v0, p0, Lvideo/like/w1b;->u:Lj$/util/concurrent/ConcurrentHashMap;

...
    iget p1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveLinkdListenerEntity;->callbackCode:I

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lvideo/like/dsa;
...

    if-eqz p1, :cond_1

...
    iget-object v0, p0, Lvideo/like/w1b;->x:Lvideo/like/asa;

    invoke-interface {v0, p1}, Lvideo/like/asa;->X1(Lvideo/like/dsa;)V

    :cond_1
    return-void
.end method

.method public final Gd(IJ)V
    .locals 3

    iget-object v0, p0, Lvideo/like/w1b;->b:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvideo/like/orp;

    if-eqz v1, :cond_0

    const/4 v2, 0x3

    invoke-virtual {v1, v2, p2, p3}, Lvideo/like/orp;->z(IJ)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Lvideo/like/grp;->v()Lvideo/like/grp;

    move-result-object p1

    iget-object p2, v1, Lvideo/like/orp;->z:Ljava/lang/String;

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p3}, Lvideo/like/grp;->y(Ljava/lang/String;Z)V

...
    :cond_0
    return-void
...
.method public final I4(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCUnRegPushEntity;)V
    .locals 3

    const-string v0, "IPCServer"

    if-nez p1, :cond_0

    const-string p1, "handleUnRegPush got null unRegPushEntity"

    invoke-static {v0, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-object v1, p0, Lvideo/like/w1b;->v:Lj$/util/concurrent/ConcurrentHashMap;

    iget v2, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCUnRegPushEntity;->callbackCode:I

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvideo/like/l8l;

    if-eqz v1, :cond_1

    iget-object v2, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

    invoke-interface {v2, v1}, Lvideo/like/e5b;->w(Lvideo/like/l8l;)V

    :cond_1
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "IPCServer unregpush callback code "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget p1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCUnRegPushEntity;->callbackCode:I

    invoke-static {v1, p1, v0}, Lvideo/like/cz3;->x(Ljava/lang/StringBuilder;ILjava/lang/String;)V

    return-void
.end method

.method public final Yf(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCAddLinkdListenerEntity;)V
    .locals 3

    if-nez p1, :cond_0

    const-string p1, "IPCServer"

    const-string v0, "handleAddStateListener got null regPushEntity"

    invoke-static {p1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget p1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCAddLinkdListenerEntity;->callbackCode:I

    new-instance v0, Lvideo/like/w1b$y;

    invoke-direct {v0, p0, p1}, Lvideo/like/w1b$y;-><init>(Lvideo/like/w1b;I)V

    iget-object v1, p0, Lvideo/like/w1b;->u:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z
...

    move-result v2
...

    if-nez v2, :cond_1

    iget-object v2, p0, Lvideo/like/w1b;->x:Lvideo/like/asa;

    invoke-interface {v2, v0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public final ba(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRegPushEntity;)V
    .locals 5

    const-string v0, "IPCServer"

    if-nez p1, :cond_0

    const-string p1, "handleRegPush got null regPushEntity"

    invoke-static {v0, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRegPushEntity;->callbackCode:I

    iget-object p1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRegPushEntity;->resClzName:Ljava/lang/String;

    new-instance v2, Lvideo/like/w1b$z;

    invoke-direct {v2, p0, v1, p1}, Lvideo/like/w1b$z;-><init>(Lvideo/like/w1b;ILjava/lang/String;)V

    iget-object v3, p0, Lvideo/like/w1b;->v:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v4
...

    if-nez v4, :cond_1
...

    iget-object v4, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

    invoke-interface {v4, v2}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    invoke-virtual {v3, v4, v2}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "IPCServer regpush clzname "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ", callback code "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final e()Lvideo/like/y1b;
    .locals 2

    iget-object v0, p0, Lvideo/like/w1b;->w:Lvideo/like/y1b;

    instance-of v1, v0, Lvideo/like/y1b;

    if-eqz v1, :cond_0

    return-object v0

...
    :cond_0
    const/4 v0, 0x0
...

    return-object v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final g()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

    invoke-interface {v0}, Lvideo/like/e5b;->g()I

    move-result v0

    return v0
.end method

.method public final g5(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveSendEntity;)V
    .locals 4

    const-string v0, "IPCServer"

    if-nez p1, :cond_0

    const-string p1, "handleRemoveSend got null removeSendEntity"

    invoke-static {v0, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget-byte v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveSendEntity;->mode:B

    iget-object v2, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

    if-nez v1, :cond_1

    iget p1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveSendEntity;->uri:I

    invoke-interface {v2, p1}, Lvideo/like/e5b;->m(I)V

    goto :goto_0

    :cond_1
    const/4 v3, 0x1

    if-ne v1, v3, :cond_2

    iget v0, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveSendEntity;->uri:I

    iget p1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRemoveSendEntity;->seq:I

    invoke-interface {v2, v0, p1}, Lvideo/like/e5b;->l(II)V
...

    goto :goto_0
...

    :cond_2
    const-string p1, "handleRemoveSend wiht error mode"

    invoke-static {v0, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    :goto_0
    return-void
.end method

.method public final getLinkdState()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w1b;->x:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->F()I

    move-result v0
...

    return v0
.end method

.method public final h(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCPushEntity;)V
    .locals 2
...

    iget-object v0, p0, Lvideo/like/w1b;->v:Lj$/util/concurrent/ConcurrentHashMap;

    iget v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCPushEntity;->callbackCode:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

...
    if-eqz v0, :cond_0

    iget-object v0, p0, Lvideo/like/w1b;->w:Lvideo/like/y1b;

    invoke-virtual {v0, p1}, Lvideo/like/y1b;->x(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCPushEntity;)Z

    :cond_0
    return-void
.end method

.method public final i(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;)Z
    .locals 4

    iget-object v0, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCResponseEntity;->mExtraMap:Ljava/util/HashMap;

    const/4 v1, 0x6

    invoke-static {v1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v1

...
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

...
    iget v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCLinkdStateEntity;->callbackCode:I

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lvideo/like/w1b;->w:Lvideo/like/y1b;

    invoke-virtual {v0, p1}, Lvideo/like/y1b;->a(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCLinkdStateEntity;)Z

    :cond_0
    return-void
.end method

.method public final l()V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const/4 v0, 0x0

    iget-object v1, p0, Lvideo/like/w1b;->x:Lvideo/like/asa;

    const-string v2, "IPCServer"

    invoke-interface {v1, v2, v0}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V

    return-void
.end method

.method public final reset()V
    .locals 3

    const-string v0, "IPCServer"

    const-string v1, "reset called"

    invoke-static {v0, v1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Ljava/util/LinkedList;

    iget-object v1, p0, Lvideo/like/w1b;->v:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentHashMap;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/util/LinkedList;-><init>(Ljava/util/Collection;)V

    invoke-virtual {v1}, Lj$/util/concurrent/ConcurrentHashMap;->clear()V

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

...
    check-cast v1, Lvideo/like/l8l;

    iget-object v2, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

...
    invoke-interface {v2, v1}, Lvideo/like/e5b;->w(Lvideo/like/l8l;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public final v()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/w1b;->x:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->disconnect()V

    return-void
.end method

.method public final z8(Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;)V
    .locals 6

    if-nez p1, :cond_0

    const-string p1, "IPCServer"

    const-string v0, "handleRequest got null requestEntity"

    invoke-static {p1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    iget v0, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->callbackCode:I

    iget-object v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->resClzName:Ljava/lang/String;

    iget-boolean v2, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->multiRes:Z

...
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

...
    move-result v3

    const/4 v4, 0x0

    if-nez v3, :cond_1

    new-instance v3, Lvideo/like/w1b$x;

    invoke-direct {v3, p0, v0, v1, v2}, Lvideo/like/w1b$x;-><init>(Lvideo/like/w1b;ILjava/lang/String;Z)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    const/4 v2, 0x5

...
    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

...
    iget-boolean v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->traceEnable:Z

    iput-boolean v1, v0, Lvideo/like/n1l$z;->d:Z

    iput-object v4, v0, Lvideo/like/n1l$z;->f:Ljava/lang/String;

    iget-object v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->partialExtra:Ljava/util/Map;

    invoke-virtual {v0, v1}, Lvideo/like/n1l$z;->u(Ljava/util/Map;)V

    iget-boolean v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->partialRes:Z

    invoke-virtual {v0, v1}, Lvideo/like/n1l$z;->a(Z)V

    iget v1, p1, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCRequestEntity;->statReqUri:I

    iput v1, v0, Lvideo/like/n1l$z;->g:I

    invoke-virtual {v0}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v0

    invoke-virtual {p1}, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCProtocolBaseEntity;->getRawData()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {p1}, Lsg/bigo/sdk/network/ipc/bridge/entity/IPCProtocolBaseEntity;->getSeq()I

    move-result p1

    iget-object v2, p0, Lvideo/like/w1b;->y:Lvideo/like/e5b;

    invoke-interface {v2, v1, p1, v3, v0}, Lvideo/like/e5b;->N(Ljava/nio/ByteBuffer;ILvideo/like/t4m;Lvideo/like/n1l;)V

    :cond_3
    return-void
.end method
...
...
~~~

### smali_classes6/video/like/kh1.smali
~~~smali
.class public abstract Lvideo/like/kh1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field private static c:Ljava/util/concurrent/atomic/AtomicInteger;

.field public static final synthetic d:I


# instance fields
.field private final b:Ljava/lang/Object;

.field private u:Ljava/util/HashSet;

.field protected v:Ljava/util/ArrayList;

.field public w:Ljava/lang/String;

.field protected x:J

.field protected final y:Lvideo/like/ira;

.field protected final z:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V

    sput-object v0, Lvideo/like/kh1;->c:Ljava/util/concurrent/atomic/AtomicInteger;

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    const/4 v1, 0x2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, Lvideo/like/kh1;->v:Ljava/util/ArrayList;

    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2, v1}, Ljava/util/HashSet;-><init>(I)V

    iput-object v2, p0, Lvideo/like/kh1;->u:Ljava/util/HashSet;

    new-instance v1, Ljava/lang/Object;

    invoke-direct {v1}, Ljava/lang/Object;-><init>()V

    iput-object v1, p0, Lvideo/like/kh1;->b:Ljava/lang/Object;

...
    iput-object p1, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    iput-object p2, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    iput-object p3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    monitor-enter v1

    const/4 p1, 0x1

    :try_start_0
    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    monitor-exit v1

    return-void
...

    :catchall_0
    move-exception p1

    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method


# virtual methods
.method public final a()B
    .locals 4

    iget-object v0, p0, Lvideo/like/kh1;->b:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lvideo/like/kh1;->v:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    const/4 v2, 0x0

...
    const-string v3, "diagnose_network_action"

    invoke-direct {v2, v3}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    :cond_0
    iget-object v1, p0, Lvideo/like/kh1;->b:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    iget-object v2, p0, Lvideo/like/kh1;->u:Ljava/util/HashSet;

    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashSet;->remove(Ljava/lang/Object;)Z

    iget-object v2, p0, Lvideo/like/kh1;->v:Ljava/util/ArrayList;

    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I

    move-result v2

    if-lez v2, :cond_1

    invoke-virtual {p0}, Lvideo/like/kh1;->v()V

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, p0}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v2, p0, Lvideo/like/kh1;->u:Ljava/util/HashSet;

    invoke-virtual {v2}, Ljava/util/HashSet;->size()I

    move-result v2

    const/4 v3, 0x1

    if-nez v2, :cond_2

    const/4 v0, 0x1

    :cond_2
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Lvideo/like/kh1;->d()V

    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v4, p0, Lvideo/like/kh1;->x:J

    sub-long/2addr v0, v4

    if-ne p1, v3, :cond_4

...
    const-wide/16 v4, 0x0

...
    cmp-long v2, v0, v4

    if-lez v2, :cond_4

    invoke-static {}, Lvideo/like/bds;->x()I

    move-result v2

    mul-int/lit8 v2, v2, 0x2

    int-to-long v4, v2

    cmp-long v2, v0, v4

    if-gez v2, :cond_4

    invoke-virtual {p0}, Lvideo/like/kh1;->e()V

    :cond_4
    if-ne p1, v3, :cond_5

    iget-object v0, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v0, p2}, Lvideo/like/ira;->d(Z)V

    :cond_5
    if-ne p1, v3, :cond_7

    iget-object p1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {p1}, Lvideo/like/e5b;->isConnected()Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {p1}, Lvideo/like/e5b;->isConnecting()Z

    move-result p1

    if-eqz p1, :cond_7

    :cond_6
    iget-object p1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {p1}, Lvideo/like/ira;->disconnect()V

    :cond_7
    return-void

    :goto_1
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final c(Lvideo/like/k5b;)V
    .locals 0

    iget-object p1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

...
    invoke-interface {p1}, Lvideo/like/ira;->n()V

...
    return-void
.end method

.method public abstract d()V
.end method
...

.method public abstract e()V
...
.end method

.method public final run()V
    .locals 2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J
...

    move-result-wide v0
...

    iput-wide v0, p0, Lvideo/like/kh1;->x:J

    invoke-virtual {p0}, Lvideo/like/kh1;->z()I

    return-void
.end method
...

.method public abstract u()Lvideo/like/k5b;
...
.end method

.method public abstract v()V
.end method

.method public abstract w()Lvideo/like/k5b;
.end method

.method public abstract x(Ljava/lang/Object;)Z
.end method

.method public abstract y(Lvideo/like/k5b;)Z
.end method

.method public abstract z()I
.end method
...
...
~~~

### smali_classes6/video/like/w1l$a.smali
~~~smali
.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/w1l;


# direct methods
.method constructor <init>(Lvideo/like/w1l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/w1l$a;->z:Lvideo/like/w1l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lvideo/like/w1l$a;->z:Lvideo/like/w1l;

    invoke-static {v0}, Lvideo/like/w1l;->i(Lvideo/like/w1l;)V

    invoke-static {v0}, Lvideo/like/w1l;->j(Lvideo/like/w1l;)Lvideo/like/asa;

    move-result-object v1

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, Lvideo/like/w1l;->k(Lvideo/like/w1l;)Lvideo/like/vfa;

    move-result-object v1

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->u()Lvideo/like/ul0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/ul0;->z()Z

    move-result v1

    if-eqz v1, :cond_0

    new-instance v1, Lvideo/like/z4e;

    invoke-static {v0}, Lvideo/like/w1l;->n(Lvideo/like/w1l;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v2

    int-to-byte v2, v2

    invoke-static {v0}, Lvideo/like/w1l;->k(Lvideo/like/w1l;)Lvideo/like/vfa;

    move-result-object v3

    check-cast v3, Lvideo/like/pl3;

    invoke-virtual {v3}, Lvideo/like/pl3;->x()I
...

    move-result v3

    invoke-static {v0}, Lvideo/like/w1l;->o(Lvideo/like/w1l;)Landroid/util/SparseBooleanArray;
...
    const/16 v2, 0x30

    iput v2, v1, Lvideo/like/mtj;->z:I

    invoke-static {v0}, Lvideo/like/w1l;->k(Lvideo/like/w1l;)Lvideo/like/vfa;

    move-result-object v2

    check-cast v2, Lvideo/like/pl3;

    invoke-virtual {v2}, Lvideo/like/pl3;->H()I

    move-result v2

    iput v2, v1, Lvideo/like/mtj;->y:I

    const/4 v2, 0x0

    iput-byte v2, v1, Lvideo/like/mtj;->x:B

    invoke-static {v0}, Lvideo/like/w1l;->n(Lvideo/like/w1l;)Landroid/content/Context;

    move-result-object v2

    invoke-static {v2}, Lvideo/like/an0;->z(Landroid/content/Context;)I

    move-result v2

    iput v2, v1, Lvideo/like/mtj;->w:I

    invoke-static {v0}, Lvideo/like/w1l;->j(Lvideo/like/w1l;)Lvideo/like/asa;

    move-result-object v2

    invoke-interface {v2}, Lvideo/like/asa;->M1()Ljava/util/Map;

    move-result-object v2

    iput-object v2, v1, Lvideo/like/mtj;->i:Ljava/util/Map;

    invoke-static {v0}, Lvideo/like/w1l;->n(Lvideo/like/w1l;)Landroid/content/Context;

    move-result-object v2

    const-string v3, "phone"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/telephony/TelephonyManager;

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getPhoneType()I

    move-result v3

    const/4 v4, 0x4

    if-eq v3, v4, :cond_1

    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getNetworkCountryIso()Ljava/lang/String;

    move-result-object v3

    iput-object v3, v1, Lvideo/like/mtj;->v:Ljava/lang/String;

    invoke-virtual {v2}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object v2

    iput-object v2, v1, Lvideo/like/mtj;->u:Ljava/lang/String;

    :cond_1
...
    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iput-object v2, v1, Lvideo/like/mtj;->b:Ljava/lang/String;

...
~~~

### smali_classes6/video/like/ieb.smali
~~~smali
.class public final Lvideo/like/ieb;
.super Lvideo/like/jeb$z;


# instance fields
.field private v:Ljava/lang/String;

.field private final w:Lsg/bigo/live/room/RoomLogin;

.field private final x:Lvideo/like/asa;

.field private final y:Lvideo/like/vfa;


# direct methods
.method public constructor <init>(Lvideo/like/vfa;Lvideo/like/asa;Lsg/bigo/live/room/RoomLogin;Ljava/lang/String;)V
    .locals 1

    invoke-direct {p0}, Lvideo/like/jeb$z;-><init>()V

    const-string v0, ""

    iput-object v0, p0, Lvideo/like/ieb;->v:Ljava/lang/String;

    iput-object p1, p0, Lvideo/like/ieb;->y:Lvideo/like/vfa;

    iput-object p2, p0, Lvideo/like/ieb;->x:Lvideo/like/asa;

    iput-object p3, p0, Lvideo/like/ieb;->w:Lsg/bigo/live/room/RoomLogin;

    invoke-static {p4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_0

    move-object p4, v0

    :cond_0
    iput-object p4, p0, Lvideo/like/ieb;->v:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final F1()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

...
    iget-object v0, p0, Lvideo/like/ieb;->y:Lvideo/like/vfa;

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->x()I

...
    move-result v0

    return v0
.end method

.method public final Hd()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
...
    return-object v0
.end method

.method public final h0()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/ieb;->y:Lvideo/like/vfa;

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->H()I

    move-result v0

    return v0
.end method

.method public final l5()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/ieb;->x:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/asa;->F()I

    move-result v0

    return v0
.end method

.method public final q2(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    const-string p1, ""

    :cond_0
    iput-object p1, p0, Lvideo/like/ieb;->v:Ljava/lang/String;

    return-void
.end method

.method public final y()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/ieb;->y:Lvideo/like/vfa;

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->f()Ljava/lang/String;

...
    move-result-object v0

...
~~~

### smali_classes6/video/like/dud.smali
~~~smali
.field private r:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/vfa;JLjava/lang/String;Ljava/lang/String;ZLvideo/like/fda;Ljava/lang/String;Ljava/util/HashMap;Ljava/lang/String;IBI)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lvideo/like/wtd;",
            "Lvideo/like/vfa;",
            "J",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Lvideo/like/fda;",
            "Ljava/lang/String;",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "IBI)V"
        }
    .end annotation

    move-object v0, p0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    move-object v1, p4

    iput-object v1, v0, Lvideo/like/dud;->f:Lvideo/like/vfa;

    move-wide v1, p5

    iput-wide v1, v0, Lvideo/like/dud;->g:J

    move-object v1, p7

    iput-object v1, v0, Lvideo/like/dud;->h:Ljava/lang/String;

    move-object v1, p8

    iput-object v1, v0, Lvideo/like/dud;->i:Ljava/lang/String;

    move v1, p9

    iput-boolean v1, v0, Lvideo/like/dud;->j:Z

    move-object v1, p10

    iput-object v1, v0, Lvideo/like/dud;->k:Lvideo/like/fda;

    move-object v1, p11

    iput-object v1, v0, Lvideo/like/dud;->l:Ljava/lang/String;

    move-object v1, p12

    iput-object v1, v0, Lvideo/like/dud;->m:Ljava/util/HashMap;

    move-object/from16 v1, p13

    iput-object v1, v0, Lvideo/like/dud;->n:Ljava/lang/String;

    move/from16 v1, p14

    iput v1, v0, Lvideo/like/dud;->p:I

    move/from16 v1, p15

    iput-byte v1, v0, Lvideo/like/dud;->q:B
...
    iget v0, p1, Lvideo/like/vgi;->n:I

    invoke-virtual {v5, v0}, Lvideo/like/pl3;->B(I)V

    iget v0, p1, Lvideo/like/vgi;->c:I

    if-gtz v0, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {v5, v0}, Lvideo/like/pl3;->j(I)V

    :goto_3
    iget v0, p1, Lvideo/like/vgi;->d:I

    invoke-virtual {v5, v0}, Lvideo/like/pl3;->k(I)V

    invoke-virtual {v5}, Lvideo/like/pl3;->h()V

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    iget-object v0, p1, Lvideo/like/vgi;->u:[B

    invoke-static {v0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    iget-short v0, p1, Lvideo/like/vgi;->k:S

    iget-object v1, p1, Lvideo/like/vgi;->l:Ljava/util/LinkedHashMap;

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2, v0, v1}, Lvideo/like/ira;->saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V

    iget-short v0, p1, Lvideo/like/vgi;->q:S

    iget-object v1, p1, Lvideo/like/vgi;->r:Ljava/util/LinkedHashMap;

    invoke-interface {v2, v0, v1}, Lvideo/like/ira;->saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V

    invoke-interface {v2}, Lvideo/like/ira;->O()I

    move-result v0

    invoke-interface {v2}, Lvideo/like/ira;->a0()Z

    move-result v1

    if-eqz v1, :cond_4

    :goto_4
    move v7, v0

    goto :goto_5

    :cond_4
    iget v0, p1, Lvideo/like/vgi;->d:I

    goto :goto_4

    :goto_5
    iget-object v2, p0, Lvideo/like/dud;->o:Ljava/lang/String;

    iget-short v3, p1, Lvideo/like/vgi;->t:S

    iget-object v4, p1, Lvideo/like/vgi;->A:Ljava/util/LinkedHashMap;

    iget-short v5, p1, Lvideo/like/vgi;->B:S

    iget v6, p1, Lvideo/like/vgi;->C:I

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface/range {v1 .. v7}, Lvideo/like/ira;->saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V

...
    iget-object v0, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

...
    invoke-static {v0}, Lsg/bigo/sdk/network/util/y;->c(Landroid/content/Context;)V

    iget v10, p1, Lvideo/like/vgi;->n:I

    iget-object v12, p1, Lvideo/like/vgi;->E:Ljava/lang/String;

...
    const/4 v9, 0x0

...
    const/4 v8, 0x0

    move-object v7, p0

...
    invoke-direct/range {v7 .. v12}, Lvideo/like/dud;->h(Ljava/lang/String;IIZLjava/lang/String;)V

    goto :goto_6

    :cond_5
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "lbs register user fail: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v2, p1, Lvideo/like/vgi;->z:I

    invoke-static {v0, v2, v1}, Lvideo/like/kt4;->z(Ljava/lang/StringBuilder;ILjava/lang/String;)V

    iget v5, p1, Lvideo/like/vgi;->z:I

    const/16 v0, 0x199

    if-ne v5, v0, :cond_6

    iget v6, p1, Lvideo/like/vgi;->n:I

    iget-object v4, p1, Lvideo/like/vgi;->p:Ljava/lang/String;

    const-string v8, ""

...
    const/4 v7, 0x0

...
    .locals 9

    new-instance v0, Lvideo/like/ugi;

    invoke-direct {v0}, Lvideo/like/ugi;-><init>()V

    iget-object v1, p0, Lvideo/like/dud;->h:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/ugi;->v:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/dud;->i:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/ugi;->u:Ljava/lang/String;

    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/ugi;->b:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v1}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lvideo/like/ugi;->z:Ljava/lang/String;

    iget-wide v2, p0, Lvideo/like/dud;->g:J

    iput-wide v2, v0, Lvideo/like/ugi;->x:J

    iget-object v2, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v2}, Lvideo/like/e5b;->g()I

    move-result v3

    iput v3, v0, Lvideo/like/ugi;->y:I

    iget-boolean v3, p0, Lvideo/like/dud;->j:Z

    or-int/lit8 v3, v3, 0x18

    iput v3, v0, Lvideo/like/ugi;->c:I

    iget-object v3, p0, Lvideo/like/dud;->n:Ljava/lang/String;

    iput-object v3, v0, Lvideo/like/ugi;->g:Ljava/lang/String;

    iget-object v3, p0, Lvideo/like/dud;->l:Ljava/lang/String;

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    const/4 v5, 0x2

    if-nez v4, :cond_0

    iput-object v3, v0, Lvideo/like/ugi;->d:Ljava/lang/String;

    iget v3, v0, Lvideo/like/ugi;->c:I

    or-int/2addr v3, v5

    iput v3, v0, Lvideo/like/ugi;->c:I

    :cond_0
    iget-object v3, p0, Lvideo/like/dud;->m:Ljava/util/HashMap;

    iput-object v3, v0, Lvideo/like/ugi;->f:Ljava/util/HashMap;

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v3

...
    iget-object v3, v3, Lvideo/like/ci0;->w:Ljava/lang/String;

...
    iput-object v3, v0, Lvideo/like/ugi;->i:Ljava/lang/String;

    invoke-interface {v2}, Lvideo/like/ira;->j()S

    move-result v3

    iput-short v3, v0, Lvideo/like/ugi;->j:S

    invoke-static {v1}, Lvideo/like/an0;->z(Landroid/content/Context;)I

    move-result v3

    iput v3, v0, Lvideo/like/ugi;->k:I

    invoke-interface {v2}, Lvideo/like/ira;->C()S

    move-result v3

    iput-short v3, v0, Lvideo/like/ugi;->l:S

    invoke-interface {v2}, Lvideo/like/ira;->t()B

    move-result v3

    iput-byte v3, v0, Lvideo/like/ugi;->m:B

    invoke-static {v1}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v3

    invoke-static {v1}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    invoke-static {v3, v4, v1}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lvideo/like/dud;->o:Ljava/lang/String;

    const/4 v3, 0x0

    const/4 v6, 0x3

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Ljava/lang/String;->length()I
...

    move-result v7

    const/4 v8, 0x5

    if-lt v7, v8, :cond_1

    invoke-virtual {v4, v3, v6}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v6}, Ljava/lang/String;->substring(I)Ljava/lang/String;
...

    move-result-object v4

    goto :goto_0

    :cond_1
...
    const-string v7, ""

    move-object v4, v7

    :goto_0
    iget-object v8, p0, Lvideo/like/dud;->o:Ljava/lang/String;

    invoke-interface {v2, v8}, Lvideo/like/ira;->getHardCodeProxyConfig(Ljava/lang/String;)[I

    move-result-object v2

    if-eqz v2, :cond_2

    array-length v8, v2

    if-ne v8, v6, :cond_2

    aget v6, v2, v5

    iput v6, v0, Lvideo/like/ugi;->n:I

    aget v3, v2, v3

    int-to-short v3, v3

    iput-short v3, v0, Lvideo/like/ugi;->o:S

    const/4 v3, 0x1

    aget v2, v2, v3

    iput v2, v0, Lvideo/like/ugi;->p:I

    :cond_2
    iput-object v7, v0, Lvideo/like/ugi;->q:Ljava/lang/String;

    iput-object v4, v0, Lvideo/like/ugi;->r:Ljava/lang/String;

    invoke-static {v1}, Lvideo/like/oph;->y(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/ugi;->s:Ljava/lang/String;

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/ci0;->z()Lvideo/like/tea;

    move-result-object v1

...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/ugi;

    invoke-virtual {v2}, Lvideo/like/ugi;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0xbc301

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/dud$z;

    invoke-direct {v1, p0}, Lvideo/like/dud$z;-><init>(Lvideo/like/dud;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/ugi;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/mh1$e.smali
~~~smali
.class final Lvideo/like/mh1$e;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/e17$v;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/mh1;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/mh1;


# direct methods
.method constructor <init>(Lvideo/like/mh1;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/mh1$e;->z:Lvideo/like/mh1;

    return-void
.end method


# virtual methods
.method public final u()I
    .locals 1

    iget-object v0, p0, Lvideo/like/mh1$e;->z:Lvideo/like/mh1;

    invoke-virtual {v0}, Lvideo/like/mh1;->u()I

    move-result v0

    return v0
.end method
...
~~~

### smali_classes6/video/like/ftd.smali
~~~smali
# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;JLvideo/like/vfa;IIBIBILjava/util/HashMap;)V
    .locals 3
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "SupportAnnotationUsage"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Landroid/content/Context;",
            "Lvideo/like/wtd;",
            "Lvideo/like/fda;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "J",
            "Lvideo/like/vfa;",
            "IIBIBI",
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    move-object v0, p0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    move-object v1, p5

    iput-object v1, v0, Lvideo/like/ftd;->g:Ljava/lang/String;

    move-object v1, p6

    iput-object v1, v0, Lvideo/like/ftd;->h:Ljava/lang/String;

    move-object v1, p4

    iput-object v1, v0, Lvideo/like/ftd;->f:Lvideo/like/fda;

    move-wide v1, p7

    iput-wide v1, v0, Lvideo/like/ftd;->i:J

    move-object v1, p9

    iput-object v1, v0, Lvideo/like/ftd;->j:Lvideo/like/vfa;

    move v1, p10

    iput v1, v0, Lvideo/like/ftd;->k:I

    move v1, p11

    iput v1, v0, Lvideo/like/ftd;->l:I

    move v1, p12

    iput-byte v1, v0, Lvideo/like/ftd;->m:B

    move/from16 v1, p13

    iput v1, v0, Lvideo/like/ftd;->n:I

    move/from16 v1, p14

    iput-byte v1, v0, Lvideo/like/ftd;->o:B

    move/from16 v1, p15

    iput v1, v0, Lvideo/like/ftd;->p:I
...
    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 5

    new-instance v0, Lvideo/like/ksj;

    invoke-direct {v0}, Lvideo/like/ksj;-><init>()V

    iget-object v1, p0, Lvideo/like/ftd;->g:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/ksj;->v:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/ftd;->h:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/ksj;->u:Ljava/lang/String;

    iget-wide v1, p0, Lvideo/like/ftd;->i:J

    iput-wide v1, v0, Lvideo/like/ksj;->z:J

    iget-object v3, p0, Lvideo/like/kh1;->z:Landroid/content/Context;

    invoke-static {v3}, Lvideo/like/mnq;->c(Landroid/content/Context;)S

    move-result v4

    iput-short v4, v0, Lvideo/like/ksj;->x:S

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v4}, Lvideo/like/e5b;->g()I

    move-result v4

    iput v4, v0, Lvideo/like/ksj;->w:I

    iget-object v4, p0, Lvideo/like/ftd;->j:Lvideo/like/vfa;

    check-cast v4, Lvideo/like/pl3;

    invoke-virtual {v4}, Lvideo/like/pl3;->v()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->getBytes()[B

    move-result-object v4

    iput-object v4, v0, Lvideo/like/ksj;->y:[B

    iget v4, p0, Lvideo/like/ftd;->k:I

    iput v4, v0, Lvideo/like/ksj;->b:I

    iget v4, p0, Lvideo/like/ftd;->l:I

    iput v4, v0, Lvideo/like/ksj;->c:I

    iget-byte v4, p0, Lvideo/like/ftd;->m:B

    iput-byte v4, v0, Lvideo/like/ksj;->d:B

    invoke-static {v3}, Lvideo/like/mnq;->k(Landroid/content/Context;)I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    iput-object v3, v0, Lvideo/like/ksj;->g:Ljava/lang/String;

    iget v3, p0, Lvideo/like/ftd;->n:I
...

    iput v3, v0, Lvideo/like/ksj;->h:I
...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/ksj;

    invoke-virtual {v2}, Lvideo/like/ksj;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x3e801

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/ftd$z;

    invoke-direct {v1, p0}, Lvideo/like/ftd$z;-><init>(Lvideo/like/ftd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/ksj;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/ttd.smali
~~~smali

    const/4 p2, 0x3

    if-eq p3, p2, :cond_0

    const/4 p2, 0x1

    if-ne p3, p2, :cond_1

    :cond_0
    new-instance p2, Lvideo/like/ttd$z;

    invoke-direct {p2, p0}, Lvideo/like/ttd$z;-><init>(Lvideo/like/ttd;)V

    check-cast p1, Lvideo/like/m91;

    invoke-virtual {p1, p2}, Lvideo/like/m91;->z(Ljava/lang/Runnable;)V

    :cond_1
    return-void
.end method

.method static synthetic D(Lvideo/like/ttd;)Lvideo/like/l91;
    .locals 0

    iget-object p0, p0, Lvideo/like/ttd;->w:Lvideo/like/l91;

    return-object p0
.end method

.method static E(Lvideo/like/ttd;Landroid/content/Context;Lvideo/like/asa;Lvideo/like/d3m;Lvideo/like/l91;Lvideo/like/qtd;IZZLvideo/like/ubn;)V
    .locals 15

    move-object v0, p0

    move-object/from16 v1, p5

    move/from16 v2, p6

    move/from16 v3, p8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-eqz p9, :cond_5

    move-object/from16 v4, p9

    check-cast v4, Lvideo/like/kjp;

    const/16 v5, 0x801

    invoke-virtual {v4, v5}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v5

    const/16 v6, 0x701

    invoke-virtual {v4, v6}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v4

    const/4 v6, 0x3

    if-eq v2, v6, :cond_1

    const/4 v6, 0x1

    if-ne v2, v6, :cond_0

    goto :goto_1

    :cond_0
    move-object/from16 v13, p3

    move-object/from16 v14, p4
...

    if-eqz v2, :cond_2

    const-string v4, "1"

    :cond_2
    if-eqz p2, :cond_3

    new-instance v2, Lvideo/like/a43;

    invoke-static {}, Lsg/bigo/sdk/network/extra/NetworkReceiver;->w()Lsg/bigo/sdk/network/extra/NetworkReceiver;

    move-result-object v10

    iget-boolean v11, v0, Lvideo/like/ttd;->u:Z

    move-object v6, v2

    move-object/from16 v7, p1

    move-object/from16 v8, p2

    move-object/from16 v9, p3

    move-object v12, v5

    move-object v13, v4

    move-object/from16 v14, p4

    invoke-direct/range {v6 .. v14}, Lvideo/like/a43;-><init>(Landroid/content/Context;Lvideo/like/asa;Lvideo/like/d3m;Lvideo/like/wza;ZLjava/lang/String;Ljava/lang/String;Lvideo/like/l91;)V

    iput-object v2, v0, Lvideo/like/ttd;->z:Lvideo/like/a43;

    :cond_3
    if-eqz p7, :cond_4

    new-instance v2, Lvideo/like/q2l;

    move-object/from16 v13, p3

    move-object/from16 v14, p4

    invoke-direct {v2, v3, v5, v13, v14}, Lvideo/like/q2l;-><init>(ZLjava/lang/String;Lvideo/like/d3m;Lvideo/like/l91;)V

    iput-object v2, v0, Lvideo/like/ttd;->v:Lvideo/like/q2l;

    goto :goto_2

    :cond_4
    move-object/from16 v13, p3

    move-object/from16 v14, p4

    :goto_2
    new-instance v2, Lvideo/like/aud;

    iget-boolean v9, v0, Lvideo/like/ttd;->u:Z

    move-object v6, v2

    move-object/from16 v7, p1

    move-object/from16 v8, p3

    move-object v10, v5

    move-object v11, v4

    move-object/from16 v12, p4

    invoke-direct/range {v6 .. v12}, Lvideo/like/aud;-><init>(Landroid/content/Context;Lvideo/like/d3m;ZLjava/lang/String;Ljava/lang/String;Lvideo/like/l91;)V

    iput-object v2, v0, Lvideo/like/ttd;->x:Lvideo/like/aud;

...
~~~

### smali_classes6/video/like/tcl.smali
~~~smali
.class public final Lvideo/like/tcl;
.super Ljava/lang/Object;


# instance fields
.field private final y:Lvideo/like/e5b;

.field private final z:Lvideo/like/jk3;


# direct methods
.method public constructor <init>(Lvideo/like/jk3;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/tcl;->z:Lvideo/like/jk3;

    iput-object p2, p0, Lvideo/like/tcl;->y:Lvideo/like/e5b;

    return-void
.end method


# virtual methods
.method public final w(Lsg/bigo/sdk/push/UidWrapper;Ljava/lang/String;ILjava/lang/String;Lvideo/like/m8l;)V
    .locals 6
    .param p2    # Ljava/lang/String;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p5    # Lvideo/like/m8l;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lsg/bigo/sdk/push/UidWrapper;",
            "Ljava/lang/String;",
            "I",
            "Ljava/lang/String;",
            "Lvideo/like/m8l<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    invoke-static {p3}, Lvideo/like/blp;->b(I)I

...
    move-result v0

    new-instance v1, Lvideo/like/ioj;

    invoke-direct {v1}, Lvideo/like/ioj;-><init>()V

...
    invoke-virtual {p1}, Lsg/bigo/sdk/push/UidWrapper;->uid32()I

    move-result p1

    iput p1, v1, Lvideo/like/ioj;->z:I

    iget-object p1, p0, Lvideo/like/tcl;->z:Lvideo/like/jk3;
...
    iget v2, v1, Lvideo/like/ioj;->z:I

    int-to-long v2, v2

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    const-string v4, ", uploadTokenType="

    invoke-static {v0, v2, v3, v4, p1}, Lvideo/like/ko4;->z(IJLjava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v0, ", region = "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p4, "bigo-push"

    invoke-static {p4, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, Lvideo/like/tcl$z;

    invoke-direct {p1, p0, p3, p2, p5}, Lvideo/like/tcl$z;-><init>(Lvideo/like/tcl;ILjava/lang/String;Lvideo/like/m8l;)V

    iget-object p2, p0, Lvideo/like/tcl;->y:Lvideo/like/e5b;

    invoke-interface {p2, v1, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final x(Lsg/bigo/sdk/push/UidWrapper;Lsg/bigo/sdk/push/UidWrapper;IIILjava/util/ArrayList;Lvideo/like/qbq;)V
    .locals 12
    .param p6    # Ljava/util/ArrayList;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p7    # Lvideo/like/qbq;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    move-object v0, p0

    move v1, p3

    const-string v2, "bigo-push"

    if-eqz p6, :cond_4

    invoke-interface/range {p6 .. p6}, Ljava/util/List;->size()I

    move-result v3

    if-nez v3, :cond_0

    goto/16 :goto_1

    :cond_0
    invoke-static {p3}, Lvideo/like/blp;->b(I)I

    move-result v3

    const/4 v4, -0x1

    if-ne v3, v4, :cond_1

    const-string v3, "uploadMultiTokenToServer, token type is -1, selectType="

...
    invoke-static {p3, v3, v2}, Lvideo/like/j21;->z(ILjava/lang/String;Ljava/lang/String;)V

...

    :cond_3
    invoke-virtual {v11}, Lvideo/like/soj$z;->y()Lvideo/like/soj;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "uploadMultiTokenToServer, "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Lvideo/like/soj;->i()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v4}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v2, Lvideo/like/ucl;

    move-object/from16 v4, p7

    invoke-direct {v2, p0, p3, v4}, Lvideo/like/ucl;-><init>(Lvideo/like/tcl;ILvideo/like/qbq;)V

    iget-object v1, v0, Lvideo/like/tcl;->y:Lvideo/like/e5b;

    invoke-interface {v1, v3, v2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void

    :cond_4
    :goto_1
    const-string v1, "uploadMultiTokenToServer, tokens is empty"

    invoke-static {v2, v1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final y(Lsg/bigo/sdk/push/UidWrapper;Lvideo/like/m8l;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lsg/bigo/sdk/push/UidWrapper;",
            "Lvideo/like/m8l<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Lvideo/like/xij$z;

    iget-object v1, p0, Lvideo/like/tcl;->z:Lvideo/like/jk3;

    invoke-virtual {v1}, Lvideo/like/jk3;->y()V

    invoke-virtual {p1}, Lsg/bigo/sdk/push/UidWrapper;->uid32()I

    move-result v1

    const/16 v2, 0x30

    invoke-direct {v0, v2, v1}, Lvideo/like/xij$z;-><init>(II)V

    invoke-virtual {v0}, Lvideo/like/xij$z;->z()Lvideo/like/xij;

    move-result-object v0

...
    new-instance v1, Ljava/lang/StringBuilder;

...
    const-string v2, "removeMultiToken, uid="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lsg/bigo/sdk/push/UidWrapper;->uid32()I

    move-result p1

    int-to-long v2, p1

    const-wide v4, 0xffffffffL

    and-long/2addr v2, v4

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "bigo-push"

    invoke-static {v1, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance p1, Lvideo/like/tcl$x;

    invoke-direct {p1, p0, p2}, Lvideo/like/tcl$x;-><init>(Lvideo/like/tcl;Lvideo/like/m8l;)V

    iget-object p2, p0, Lvideo/like/tcl;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final z(Lsg/bigo/sdk/push/UidWrapper;Lvideo/like/m8l;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lsg/bigo/sdk/push/UidWrapper;",
            "Lvideo/like/m8l<",
            "Ljava/lang/Integer;",
            ">;)V"
        }
    .end annotation

    new-instance v0, Lvideo/like/vij;

    invoke-direct {v0}, Lvideo/like/vij;-><init>()V

    invoke-virtual {p1}, Lsg/bigo/sdk/push/UidWrapper;->uid32()I

    move-result p1

    iput p1, v0, Lvideo/like/vij;->z:I

    iget-object p1, p0, Lvideo/like/tcl;->z:Lvideo/like/jk3;

    invoke-virtual {p1}, Lvideo/like/jk3;->y()V

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/vij;->y:I

    new-instance p1, Lvideo/like/tcl$y;

    invoke-direct {p1, p0, p2}, Lvideo/like/tcl$y;-><init>(Lvideo/like/tcl;Lvideo/like/m8l;)V

    iget-object p2, p0, Lvideo/like/tcl;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

...
    return-void
.end method
...
...
...
~~~

### smali_classes6/video/like/xbp$z.smali
~~~smali
.class final Lvideo/like/xbp$z;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/xbp;-><init>(Lvideo/like/vfa;Lvideo/like/e5b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/knj;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/xbp;


# direct methods
.method constructor <init>(Lvideo/like/xbp;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/xbp$z;->this$0:Lvideo/like/xbp;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic onPush(Lvideo/like/k5b;)V
    .locals 0

    check-cast p1, Lvideo/like/knj;

    invoke-virtual {p0, p1}, Lvideo/like/xbp$z;->onPush(Lvideo/like/knj;)V

    return-void
.end method

.method public onPush(Lvideo/like/knj;)V
...
~~~

### smali_classes6/video/like/xbp.smali
~~~smali
.class public final Lvideo/like/xbp;
.super Lvideo/like/kcb$z;


# static fields
.field public static final synthetic w:I


# instance fields
.field private x:Lvideo/like/wbp;

.field private y:Lvideo/like/e5b;

.field private z:Lvideo/like/vfa;


# direct methods
.method public constructor <init>(Lvideo/like/vfa;Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/kcb$z;-><init>()V

    iput-object p1, p0, Lvideo/like/xbp;->z:Lvideo/like/vfa;

    iput-object p2, p0, Lvideo/like/xbp;->y:Lvideo/like/e5b;

    new-instance p1, Lvideo/like/wbp;

    invoke-direct {p1}, Lvideo/like/wbp;-><init>()V

    iput-object p1, p0, Lvideo/like/xbp;->x:Lvideo/like/wbp;

    new-instance p1, Lvideo/like/xbp$z;

    invoke-direct {p1, p0}, Lvideo/like/xbp$z;-><init>(Lvideo/like/xbp;)V

    invoke-interface {p2, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/xbp$y;

    invoke-direct {p1, p0}, Lvideo/like/xbp$y;-><init>(Lvideo/like/xbp;)V

    invoke-interface {p2, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method static x(Lvideo/like/xbp;Lvideo/like/knj;)V
    .locals 11

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "handleMicUserNotify:"

...
    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p1, Lvideo/like/knj;->v:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

...
    const-string v1, ",uid:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lvideo/like/knj;->z:I

    int-to-long v1, v1
...

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",op:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lvideo/like/knj;->y:I
...

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ",ts:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
...
    invoke-virtual/range {v3 .. v12}, Lvideo/like/wbp;->uc(IJLjava/lang/String;ILjava/lang/String;JI)V

    return-void
.end method


# virtual methods
.method public final L8(IJJ)V
    .locals 2

    new-instance v0, Lvideo/like/hnj;

    invoke-direct {v0}, Lvideo/like/hnj;-><init>()V

    iget-object v1, p0, Lvideo/like/xbp;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/hnj;->z:I

    iput-wide p2, v0, Lvideo/like/hnj;->y:J

    iput p1, v0, Lvideo/like/hnj;->x:I

    iput-wide p4, v0, Lvideo/like/hnj;->w:J

    iget-object p1, p0, Lvideo/like/xbp;->y:Lvideo/like/e5b;

    invoke-interface {p1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    return-void
.end method

.method public final N2(JLvideo/like/wma;)V
    .locals 3

    new-instance v0, Lvideo/like/s4j;

    invoke-direct {v0}, Lvideo/like/s4j;-><init>()V

    iget-object v1, p0, Lvideo/like/xbp;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v2

    iput v2, v0, Lvideo/like/s4j;->z:I

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/s4j;->x:I

    iput-wide p1, v0, Lvideo/like/s4j;->w:J

    new-instance p1, Lvideo/like/xbp$x;

    invoke-direct {p1, p0, p3}, Lvideo/like/xbp$x;-><init>(Lvideo/like/xbp;Lvideo/like/wma;)V

    iget-object p2, p0, Lvideo/like/xbp;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Ub(Lvideo/like/jcb;)V
    .locals 1
...

    iget-object v0, p0, Lvideo/like/xbp;->x:Lvideo/like/wbp;
...

    invoke-virtual {v0, p1}, Lvideo/like/wbp;->z(Lvideo/like/jcb;)V

    return-void
.end method

.method public final Vg(JIJLvideo/like/eqa;)V
    .locals 2

    new-instance v0, Lvideo/like/inj;

    invoke-direct {v0}, Lvideo/like/inj;-><init>()V

    iget-object v1, p0, Lvideo/like/xbp;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/inj;->z:I

    iput-wide p1, v0, Lvideo/like/inj;->y:J

    iput p3, v0, Lvideo/like/inj;->w:I

    iput-wide p4, v0, Lvideo/like/inj;->v:J

    new-instance p1, Lvideo/like/xbp$v;

    invoke-direct {p1, p0, p6, v0}, Lvideo/like/xbp$v;-><init>(Lvideo/like/xbp;Lvideo/like/eqa;Lvideo/like/inj;)V

    const/4 p2, 0x1
...

    iget-object p3, p0, Lvideo/like/xbp;->y:Lvideo/like/e5b;
...

    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V

    return-void
.end method

.method public final h3(JLvideo/like/aqa;)V
    .locals 3

    new-instance v0, Lvideo/like/q4j;

    invoke-direct {v0}, Lvideo/like/q4j;-><init>()V

    iget-object v1, p0, Lvideo/like/xbp;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v2

    iput v2, v0, Lvideo/like/q4j;->z:I

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/q4j;->x:I

    iput-wide p1, v0, Lvideo/like/q4j;->w:J

    new-instance p1, Lvideo/like/xbp$u;

    invoke-direct {p1, p0, p3}, Lvideo/like/xbp$u;-><init>(Lvideo/like/xbp;Lvideo/like/aqa;)V

    iget-object p2, p0, Lvideo/like/xbp;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final o2(JLvideo/like/eba;Lvideo/like/cqa;)V
    .locals 3
...

    new-instance v0, Lvideo/like/u4j;
...

    invoke-direct {v0}, Lvideo/like/u4j;-><init>()V

    iget-object v1, p0, Lvideo/like/xbp;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v2

    iput v2, v0, Lvideo/like/u4j;->z:I

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/u4j;->x:I

    iput-wide p1, v0, Lvideo/like/u4j;->w:J

    new-instance p1, Lvideo/like/xbp$w;

    invoke-direct {p1, p0, p3, p4, v0}, Lvideo/like/xbp$w;-><init>(Lvideo/like/xbp;Lvideo/like/eba;Lvideo/like/cqa;Lvideo/like/u4j;)V

    iget-object p2, p0, Lvideo/like/xbp;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method
...
...
...
...
~~~

### smali_classes6/video/like/etd.smali
~~~smali
.class public final Lvideo/like/etd;
.super Lvideo/like/xtd;


# instance fields
.field private f:Lvideo/like/fda;

.field private g:Ljava/lang/String;

.field private h:Ljava/lang/String;

.field private i:Z

.field public j:J

.field public k:I

.field public l:Ljava/lang/String;

.field public m:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;ZJILjava/lang/String;I)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p5, p0, Lvideo/like/etd;->g:Ljava/lang/String;

    iput-object p6, p0, Lvideo/like/etd;->h:Ljava/lang/String;

    iput-boolean p7, p0, Lvideo/like/etd;->i:Z

    iput-wide p8, p0, Lvideo/like/etd;->j:J

    iput p10, p0, Lvideo/like/etd;->k:I

    iput-object p11, p0, Lvideo/like/etd;->l:Ljava/lang/String;

    iput-object p4, p0, Lvideo/like/etd;->f:Lvideo/like/fda;

    iput p12, p0, Lvideo/like/etd;->m:I

    return-void
.end method

.method static synthetic f(Lvideo/like/etd;Lvideo/like/o2j;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/etd;->g(Lvideo/like/o2j;)V

    return-void
.end method

.method private g(Lvideo/like/o2j;)V
    .locals 5

    iget v0, p1, Lvideo/like/o2j;->z:I

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_1

    iget-object v0, p1, Lvideo/like/o2j;->d:[B

    if-nez v0, :cond_0

    iget-object v1, p1, Lvideo/like/o2j;->f:[B

    if-nez v1, :cond_0
...
    .locals 0

    return-void
.end method

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/o2j;

    invoke-direct {v0}, Lvideo/like/o2j;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 3

    new-instance v0, Lvideo/like/n2j;

    invoke-direct {v0}, Lvideo/like/n2j;-><init>()V

    iget-object v1, p0, Lvideo/like/etd;->g:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/n2j;->z:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/etd;->h:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/n2j;->x:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    iput v1, v0, Lvideo/like/n2j;->y:I

    iget-boolean v1, p0, Lvideo/like/etd;->i:Z

    iput-boolean v1, v0, Lvideo/like/n2j;->w:Z

    iget-wide v1, p0, Lvideo/like/etd;->j:J

    iput-wide v1, v0, Lvideo/like/n2j;->v:J

    iget v1, p0, Lvideo/like/etd;->k:I

    iput v1, v0, Lvideo/like/n2j;->u:I

    iget-object v1, p0, Lvideo/like/etd;->l:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/n2j;->b:Ljava/lang/String;

    iget v1, p0, Lvideo/like/etd;->m:I

    iput v1, v0, Lvideo/like/n2j;->c:I

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, Lvideo/like/etd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1

    instance-of v0, p1, Lvideo/like/o2j;

    if-eqz v0, :cond_0
...

    check-cast p1, Lvideo/like/o2j;
...
    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0x3fa01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    new-instance v1, Lvideo/like/n1l$z;

    invoke-direct {v1}, Lvideo/like/n1l$z;-><init>()V

    invoke-static {}, Lvideo/like/bds;->x()I

    move-result v3

    invoke-virtual {v1, v3}, Lvideo/like/n1l$z;->e(I)V

    const/4 v3, 0x0

    invoke-virtual {v1, v3}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    new-instance v3, Lvideo/like/etd$z;

    invoke-direct {v3, p0}, Lvideo/like/etd$z;-><init>(Lvideo/like/etd;)V

    iget-object v4, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v4, v0, v3, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    invoke-virtual {v2}, Lvideo/like/n2j;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/q5e$y.smali
~~~smali
.class final Lvideo/like/q5e$y;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/q5e;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/a9j;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/q5e;


# direct methods
.method constructor <init>(Lvideo/like/q5e;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/q5e$y;->this$0:Lvideo/like/q5e;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public onPush(Lvideo/like/a9j;)V
    .locals 0

    iget-object p1, p0, Lvideo/like/q5e$y;->this$0:Lvideo/like/q5e;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public bridge synthetic onPush(Lvideo/like/k5b;)V
...
~~~

### smali_classes6/video/like/asa$z.smali
~~~smali
.class public interface abstract Lvideo/like/asa$z;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lvideo/like/asa;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x609
    name = "z"
.end annotation
...
~~~

### smali_classes6/video/like/v6n$z.smali
~~~smali

.field final synthetic z:J


# direct methods
.method constructor <init>(Lvideo/like/v6n;JJILvideo/like/sna;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/v6n$z;->v:Lvideo/like/v6n;

    iput-wide p2, p0, Lvideo/like/v6n$z;->z:J

    iput-wide p4, p0, Lvideo/like/v6n$z;->y:J

    iput p6, p0, Lvideo/like/v6n$z;->x:I

    iput-object p7, p0, Lvideo/like/v6n$z;->w:Lvideo/like/sna;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 12

    iget-object v0, p0, Lvideo/like/v6n$z;->v:Lvideo/like/v6n;

    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v1

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    const-string v2, "imsdk-group"

    iget-wide v3, p0, Lvideo/like/v6n$z;->z:J

    if-eqz v1, :cond_2

    invoke-static {v0}, Lvideo/like/v6n;->t(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v1

    const/4 v5, 0x0

    invoke-virtual {v1, v3, v4, v5}, Lvideo/like/hpf;->u(JLjava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvideo/like/xf9;

    if-nez v1, :cond_0

    new-instance v1, Lvideo/like/xf9;

    iget-wide v7, p0, Lvideo/like/v6n$z;->z:J

    iget-wide v9, p0, Lvideo/like/v6n$z;->y:J

    const/4 v11, 0x0

    const/4 v6, 0x0

    move-object v5, v1

    invoke-direct/range {v5 .. v11}, Lvideo/like/xf9;-><init>(IJJLjava/lang/String;)V

    invoke-static {v0}, Lvideo/like/v6n;->t(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v5
...

    invoke-virtual {v5, v3, v4, v1}, Lvideo/like/hpf;->k(JLjava/lang/Object;)V

    new-instance v3, Ljava/lang/StringBuilder;
...
~~~

### smali_classes6/video/like/o5e.smali
~~~smali
.class public final Lvideo/like/o5e;
.super Lvideo/like/lh1;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V
    .locals 10

    new-instance v9, Lvideo/like/q5e;

    move-object v0, v9

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-direct/range {v0 .. v8}, Lvideo/like/q5e;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/ira;Lvideo/like/r6b;Lvideo/like/wza;Lvideo/like/cra;Lvideo/like/gka;Lvideo/like/e17$u;)V

    move-object v0, p0

    invoke-direct {p0, v9}, Lvideo/like/lh1;-><init>(Lvideo/like/q5e;)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/btd.smali
~~~smali
.class public final Lvideo/like/btd;
.super Lvideo/like/xtd;


# instance fields
.field private f:Lvideo/like/fda;

.field private g:Ljava/lang/String;

.field private h:Ljava/lang/String;

.field private i:J


# direct methods
.method public constructor <init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/wtd;Lvideo/like/fda;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Lvideo/like/xtd;-><init>(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;)V

    iput-object p4, p0, Lvideo/like/btd;->f:Lvideo/like/fda;

    iput-object p5, p0, Lvideo/like/btd;->g:Ljava/lang/String;

    iput-object p6, p0, Lvideo/like/btd;->h:Ljava/lang/String;

    iput-wide p7, p0, Lvideo/like/btd;->i:J

    return-void
.end method

.method static synthetic f(Lvideo/like/btd;Lvideo/like/pji;)V
    .locals 0

    invoke-direct {p0, p1}, Lvideo/like/btd;->g(Lvideo/like/pji;)V

    return-void
.end method

.method private g(Lvideo/like/pji;)V
    .locals 3

    iget v0, p1, Lvideo/like/pji;->z:I

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_0

    iget v0, p1, Lvideo/like/pji;->w:I

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    iget-object p1, p1, Lvideo/like/pji;->y:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Long;->valueOf(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1
...

.method public final u()Lvideo/like/k5b;
    .locals 1

    new-instance v0, Lvideo/like/pji;

    invoke-direct {v0}, Lvideo/like/pji;-><init>()V

    return-object v0
.end method

.method public final w()Lvideo/like/k5b;
    .locals 3

    new-instance v0, Lvideo/like/oji;

    invoke-direct {v0}, Lvideo/like/oji;-><init>()V

    iget-object v1, p0, Lvideo/like/btd;->g:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/oji;->z:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/btd;->h:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/oji;->y:Ljava/lang/String;

    iget-wide v1, p0, Lvideo/like/btd;->i:J

    iput-wide v1, v0, Lvideo/like/oji;->x:J

    iget-object v1, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v1

    iput v1, v0, Lvideo/like/oji;->w:I

    return-object v0
.end method

.method public final x(Ljava/lang/Object;)Z
    .locals 0

    instance-of p1, p1, Lvideo/like/btd;

    return p1
.end method

.method public final y(Lvideo/like/k5b;)Z
    .locals 1

    instance-of v0, p1, Lvideo/like/pji;

    if-eqz v0, :cond_0

    check-cast p1, Lvideo/like/pji;

    invoke-direct {p0, p1}, Lvideo/like/btd;->g(Lvideo/like/pji;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final z()I
    .locals 7

    invoke-virtual {p0}, Lvideo/like/btd;->w()Lvideo/like/k5b;

...
    move-result-object v0

...
    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;

    move-result-object v1

    move-object v2, v0

    check-cast v2, Lvideo/like/oji;

    invoke-virtual {v2}, Lvideo/like/oji;->size()I

    move-result v3

    iget-object v4, p0, Lvideo/like/kh1;->w:Ljava/lang/String;

    const/4 v5, 0x1

    const v6, 0xbea01

    invoke-virtual {v1, v6, v3, v4, v5}, Lvideo/like/q8n;->R(IILjava/lang/String;Z)V

    invoke-static {}, Lvideo/like/zmf;->z()Lvideo/like/zmf;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/btd$z;

    invoke-direct {v1, p0}, Lvideo/like/btd$z;-><init>(Lvideo/like/btd;)V

    iget-object v3, p0, Lvideo/like/kh1;->y:Lvideo/like/ira;

    invoke-interface {v3, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v2}, Lvideo/like/oji;->size()I

    move-result v0

    return v0
.end method
...
...
~~~

### smali_classes6/video/like/y4o$z.smali
~~~smali
.class final Lvideo/like/y4o$z;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/y4o;-><init>(Landroid/content/Context;Lvideo/like/asa;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/y4o;


# direct methods
.method constructor <init>(Lvideo/like/y4o;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/y4o$z;->z:Lvideo/like/y4o;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lvideo/like/y4o$z;->z:Lvideo/like/y4o;

    invoke-static {v0}, Lvideo/like/y4o;->x(Lvideo/like/y4o;)Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lsg/bigo/sdk/stat/HistoryQueue;->load(Landroid/content/Context;)Lsg/bigo/sdk/stat/HistoryQueue;

    move-result-object v1

    invoke-static {v0, v1}, Lvideo/like/y4o;->y(Lvideo/like/y4o;Lsg/bigo/sdk/stat/HistoryQueue;)V

    iget-object v0, p0, Lvideo/like/y4o$z;->z:Lvideo/like/y4o;

    invoke-static {v0}, Lvideo/like/y4o;->z(Lvideo/like/y4o;)Lsg/bigo/sdk/stat/HistoryQueue;

...
~~~

### smali_classes6/video/like/m95.smali
~~~smali


# direct methods
.method constructor <init>(Lvideo/like/n95;Lvideo/like/m2l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/m95;->y:Lvideo/like/n95;

    iput-object p2, p0, Lvideo/like/m95;->z:Lvideo/like/m2l;

    return-void
.end method


# virtual methods
.method public final onStateChange(I)V
    .locals 2

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lvideo/like/m95;->y:Lvideo/like/n95;

    invoke-static {p1}, Lvideo/like/n95;->z(Lvideo/like/n95;)Landroid/content/Context;

    move-result-object v0

    invoke-static {p1}, Lvideo/like/n95;->y(Lvideo/like/n95;)Lvideo/like/e5b;

    move-result-object p1

    new-instance v1, Lvideo/like/m95$z;

    invoke-direct {v1, p0}, Lvideo/like/m95$z;-><init>(Lvideo/like/m95;)V

    invoke-static {v0, p1, v1}, Lsg/bigo/sdk/network/util/y;->b(Landroid/content/Context;Lvideo/like/e5b;Lsg/bigo/sdk/network/util/y$x;)V

    :cond_0
    return-void
.end method
...
...
~~~

### smali_classes6/video/like/kcl.smali
~~~smali
.class public final Lvideo/like/kcl;
.super Lvideo/like/gcl;

# interfaces
.implements Lvideo/like/dsa;


# instance fields
.field private v:Lvideo/like/asa;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Lvideo/like/gcl;-><init>()V

    return-void
.end method


# virtual methods
.method public final isConnected()Z
    .locals 1

    iget-object v0, p0, Lvideo/like/kcl;->v:Lvideo/like/asa;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    :cond_0
    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

    return v0
.end method

.method public final onLinkdConnCookieChanged(I[B)V
    .locals 0

    return-void
.end method

.method public final x(Lvideo/like/asa;Lvideo/like/asa;Lvideo/like/jk3;)V
    .locals 1

    iput-object p2, p0, Lvideo/like/kcl;->v:Lvideo/like/asa;

    new-instance v0, Lvideo/like/tcl;
...

    invoke-direct {v0, p3, p2}, Lvideo/like/tcl;-><init>(Lvideo/like/jk3;Lvideo/like/e5b;)V

    invoke-virtual {p0, p3, v0}, Lvideo/like/gcl;->y(Lvideo/like/jk3;Lvideo/like/tcl;)V

    invoke-interface {p1, p0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    return-void
.end method
...
...
...
...
...
...
~~~

### smali_classes6/video/like/k5e.smali
~~~smali
.field private g:I

.field private h:B

.field private i:J

.field private j:J

.field private k:I

.field private l:I

.field private m:Lvideo/like/j5e;

.field private n:Ljava/util/ArrayList;

.field private o:Lvideo/like/m5e;

.field private p:Z

.field private q:J

.field private r:Lvideo/like/k5e$x;

.field private u:Lvideo/like/wb8;

.field private v:Lvideo/like/fbb;

.field private w:Lvideo/like/vfa;

.field private x:Lvideo/like/e5b;

.field private y:Landroid/content/Context;

.field private z:Lvideo/like/k5e$w;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lvideo/like/fbb;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lvideo/like/k5e;->i:J

    iput-wide v0, p0, Lvideo/like/k5e;->j:J

    const/4 v0, 0x0

    iput v0, p0, Lvideo/like/k5e;->k:I

    const/4 v1, -0x1

    iput v1, p0, Lvideo/like/k5e;->l:I

    const/4 v1, 0x0

    iput-object v1, p0, Lvideo/like/k5e;->m:Lvideo/like/j5e;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, Lvideo/like/k5e;->n:Ljava/util/ArrayList;

    new-instance v1, Lvideo/like/m5e;

    invoke-direct {v1}, Lvideo/like/m5e;-><init>()V

    iput-object v1, p0, Lvideo/like/k5e;->o:Lvideo/like/m5e;

    iput-boolean v0, p0, Lvideo/like/k5e;->p:Z

...
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p0, Lvideo/like/k5e;->q:J

    new-instance v0, Lvideo/like/k5e$x;

...
    invoke-direct {v0}, Lvideo/like/k5e$x;-><init>()V

    iput-object v0, p0, Lvideo/like/k5e;->r:Lvideo/like/k5e$x;

    iput-object p1, p0, Lvideo/like/k5e;->y:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/k5e;->x:Lvideo/like/e5b;

    iput-object p3, p0, Lvideo/like/k5e;->w:Lvideo/like/vfa;

    iput-object p4, p0, Lvideo/like/k5e;->v:Lvideo/like/fbb;

    new-instance p2, Lvideo/like/cm3;

    invoke-direct {p2, p4}, Lvideo/like/cm3;-><init>(Lvideo/like/fbb;)V

    iput-object p2, p0, Lvideo/like/k5e;->a:Lvideo/like/cm3;

    new-instance p2, Lvideo/like/wb8;

    invoke-direct {p2, p1, p4}, Lvideo/like/wb8;-><init>(Landroid/content/Context;Lvideo/like/fbb;)V

    iput-object p2, p0, Lvideo/like/k5e;->u:Lvideo/like/wb8;

    new-instance p2, Lvideo/like/k5e$w;

    invoke-direct {p2, p0, p1}, Lvideo/like/k5e$w;-><init>(Lvideo/like/k5e;Landroid/content/Context;)V

    iput-object p2, p0, Lvideo/like/k5e;->z:Lvideo/like/k5e$w;

    new-instance p2, Landroid/content/IntentFilter;

    invoke-direct {p2}, Landroid/content/IntentFilter;-><init>()V

    const-string p3, "android.intent.action.SCREEN_ON"

    invoke-virtual {p2, p3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    const-string p3, "android.intent.action.SCREEN_OFF"

    invoke-virtual {p2, p3}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V

    sget p3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 p4, 0x17

    if-lt p3, p4, :cond_0

    const-string p4, "android.os.action.DEVICE_IDLE_MODE_CHANGED"

    invoke-virtual {p2, p4}, Landroid/content/IntentFilter;->addAction(Ljava/lang/String;)V
...

    :cond_1
    :goto_0
    return-void
.end method

.method static synthetic w(Lvideo/like/k5e;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Lvideo/like/k5e;->d:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic x(Lvideo/like/k5e;)I
    .locals 0

    iget p0, p0, Lvideo/like/k5e;->c:I

    return p0
.end method

.method static synthetic y(Lvideo/like/k5e;)Landroid/content/Context;
    .locals 0

    iget-object p0, p0, Lvideo/like/k5e;->y:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic z(Lvideo/like/k5e;)Lvideo/like/e5b;
    .locals 0

    iget-object p0, p0, Lvideo/like/k5e;->x:Lvideo/like/e5b;

    return-object p0
.end method


# virtual methods
.method public final b()V
    .locals 8

    iget-object v0, p0, Lvideo/like/k5e;->a:Lvideo/like/cm3;

    invoke-virtual {v0}, Lvideo/like/cm3;->w()Z

    move-result v0

    if-nez v0, :cond_3

    monitor-enter p0

    :try_start_0
    iget-object v0, p0, Lvideo/like/k5e;->a:Lvideo/like/cm3;

    invoke-virtual {v0}, Lvideo/like/cm3;->w()Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lvideo/like/k5e;->a:Lvideo/like/cm3;

    iget-object v1, p0, Lvideo/like/k5e;->y:Landroid/content/Context;

    iget-object v2, p0, Lvideo/like/k5e;->b:Lvideo/like/cm3;

    if-eqz v2, :cond_0

    invoke-virtual {v2}, Lvideo/like/cm3;->x()Lvideo/like/zl3;

    move-result-object v2

    goto :goto_0
...

    :catchall_0
    move-exception v0
...

    if-nez p1, :cond_0

    iget-wide v0, p0, Lvideo/like/k5e;->q:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-gez v4, :cond_1

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p0, Lvideo/like/k5e;->q:J

    goto :goto_0

    :cond_0
    const-wide/16 v0, -0x1

    iput-wide v0, p0, Lvideo/like/k5e;->q:J

    :cond_1
    :goto_0
    if-eqz p2, :cond_3

    iget-object p2, p0, Lvideo/like/k5e;->y:Landroid/content/Context;

    iget-object v0, p0, Lvideo/like/k5e;->x:Lvideo/like/e5b;

    iget-object v1, p0, Lvideo/like/k5e;->o:Lvideo/like/m5e;

    if-eqz p1, :cond_2

    invoke-interface {v0}, Lvideo/like/e5b;->isConnecting()Z

    move-result v0

    invoke-virtual {v1, v0}, Lvideo/like/m5e;->y(Z)V

    invoke-static {p2}, Lvideo/like/mnq;->s(Landroid/content/Context;)Z

    move-result p2

    iget-boolean v0, v1, Lvideo/like/m5e;->y:Z

    or-int/2addr p2, v0

    iput-boolean p2, v1, Lvideo/like/m5e;->y:Z

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {p2}, Lvideo/like/mnq;->s(Landroid/content/Context;)Z

    move-result v2

    iget-boolean v3, v1, Lvideo/like/m5e;->y:Z

    or-int/2addr v2, v3

    iput-boolean v2, v1, Lvideo/like/m5e;->y:Z

    invoke-interface {v0}, Lvideo/like/e5b;->isConnecting()Z

    move-result v2

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

...
    invoke-virtual {v1, p2, v2, v0}, Lvideo/like/m5e;->z(Landroid/content/Context;ZZ)V

    :goto_1
    invoke-direct {p0}, Lvideo/like/k5e;->j()V

    :cond_3
...
    iget-object p2, p0, Lvideo/like/k5e;->a:Lvideo/like/cm3;

    invoke-virtual {p2, p1}, Lvideo/like/cm3;->b(Z)V

    iget-object p2, p0, Lvideo/like/k5e;->r:Lvideo/like/k5e$x;

    invoke-virtual {p2, p1}, Lvideo/like/k5e$x;->y(Z)V

    iget-object p2, p0, Lvideo/like/k5e;->u:Lvideo/like/wb8;

    invoke-virtual {p2, p1}, Lvideo/like/wb8;->b(Z)V

    return-void
.end method

.method public final v()J
    .locals 2

    iget-object v0, p0, Lvideo/like/k5e;->a:Lvideo/like/cm3;

    invoke-virtual {v0}, Lvideo/like/cm3;->x()Lvideo/like/zl3;

    move-result-object v0

    iget-wide v0, v0, Lvideo/like/zl3;->z:J

    return-wide v0
.end method
...
...
~~~

### smali_classes6/video/like/dwd.smali
~~~smali

    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    sput-object v0, Lvideo/like/dwd;->u:Lj$/util/concurrent/ConcurrentHashMap;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lvideo/like/h8b;Lsg/bigo/live/room/controllers/micconnect/b;Lvideo/like/kcb;)V
    .locals 0

    sput-object p0, Lvideo/like/dwd;->z:Lvideo/like/h8b;

    sput-object p1, Lvideo/like/dwd;->y:Lsg/bigo/live/room/controllers/micconnect/b;

    sput-object p2, Lvideo/like/dwd;->x:Lvideo/like/kcb;

    return-void
.end method

.method public static b(Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/n6n;)V
    .locals 2

    sput-object p2, Lvideo/like/dwd;->v:Lvideo/like/n6n;

    new-instance p2, Lsg/bigo/live/room/g;

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v0

    const-string v1, ""

    invoke-direct {p2, v0, p0, p1, v1}, Lsg/bigo/live/room/g;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Ljava/lang/String;)V

    sput-object p2, Lvideo/like/dwd;->z:Lvideo/like/h8b;

    new-instance p2, Lsg/bigo/live/room/controllers/micconnect/t0;

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v0

    sget-object v1, Lvideo/like/dwd;->z:Lvideo/like/h8b;

    check-cast v1, Lsg/bigo/live/room/g;

    invoke-direct {p2, v0, p0, p1, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lsg/bigo/live/room/g;)V

    sput-object p2, Lvideo/like/dwd;->y:Lsg/bigo/live/room/controllers/micconnect/b;

    new-instance p2, Lvideo/like/xbp;

    invoke-direct {p2, p0, p1}, Lvideo/like/xbp;-><init>(Lvideo/like/vfa;Lvideo/like/e5b;)V

    sput-object p2, Lvideo/like/dwd;->x:Lvideo/like/kcb;

    return-void
.end method

.method public static c(Ljava/util/HashMap;Lvideo/like/a2q;)V
    .locals 1

    sget-object v0, Lvideo/like/dwd;->u:Lj$/util/concurrent/ConcurrentHashMap;

...
    invoke-virtual {v0, p0}, Lj$/util/concurrent/ConcurrentHashMap;->putAll(Ljava/util/Map;)V

    sput-object p1, Lvideo/like/dwd;->w:Lvideo/like/a2q;

    invoke-static {}, Lvideo/like/mem;->v1()Lvideo/like/s9b;

    move-result-object p0

    check-cast p0, Lvideo/like/mem;

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-virtual {p0}, Lvideo/like/mem;->n1()V
...

    return-void
.end method

.method public static d()Lsg/bigo/live/room/controllers/micconnect/b;
    .locals 1

    sget-object v0, Lvideo/like/dwd;->w:Lvideo/like/a2q;

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0
...

    :cond_0
    invoke-virtual {v0}, Lvideo/like/a2q;->z()Z

    move-result v0

...
~~~

### smali_classes6/video/like/xbp$y.smali
~~~smali
.class final Lvideo/like/xbp$y;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/xbp;-><init>(Lvideo/like/vfa;Lvideo/like/e5b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/gnj;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/xbp;


# direct methods
.method constructor <init>(Lvideo/like/xbp;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/xbp$y;->this$0:Lvideo/like/xbp;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public onPush(Lvideo/like/gnj;)V
    .locals 3

    if-eqz p1, :cond_0

    iget-object v0, p0, Lvideo/like/xbp$y;->this$0:Lvideo/like/xbp;

    iget-wide v1, p1, Lvideo/like/gnj;->u:J

    invoke-static {v0, v1, v2, p1}, Lvideo/like/xbp;->y(Lvideo/like/xbp;JLvideo/like/gnj;)V

...
~~~

### smali_classes6/video/like/q7n.smali
~~~smali
# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic y:Lvideo/like/v6n;

.field final synthetic z:Ljava/util/LinkedHashSet;


# direct methods
.method constructor <init>(Lvideo/like/v6n;Ljava/util/LinkedHashSet;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lvideo/like/q7n;->y:Lvideo/like/v6n;

    iput-object p2, p0, Lvideo/like/q7n;->z:Ljava/util/LinkedHashSet;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 5

    iget-object v0, p0, Lvideo/like/q7n;->y:Lvideo/like/v6n;

    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v1

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    iget-object v2, p0, Lvideo/like/q7n;->z:Ljava/util/LinkedHashSet;

    const-string v3, "imsdk-group"

    if-eqz v1, :cond_1

    invoke-static {v0}, Lvideo/like/v6n;->y(Lvideo/like/v6n;)Ljava/util/LinkedList;

    move-result-object v1

    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v1

    const/4 v4, 0x2

    if-lt v1, v4, :cond_0

    const-string v0, "ServiceGroupChatManager#syncGroupList: pending list size >= 2"

    invoke-static {v3, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_0
    invoke-static {v0}, Lvideo/like/v6n;->y(Lvideo/like/v6n;)Ljava/util/LinkedList;

    move-result-object v1

    new-instance v4, Lvideo/like/wg9;

    invoke-direct {v4, v2}, Lvideo/like/wg9;-><init>(Ljava/util/Set;)V

    invoke-virtual {v1, v4}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    const-string v1, "ServiceGroupChatManager#syncGroupList: request pending"

...
    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {v0}, Lvideo/like/v6n;->y(Lvideo/like/v6n;)Ljava/util/LinkedList;

...
~~~

### smali_classes6/video/like/k5e$z.smali
~~~smali
    move-result v3

    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v4, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v4}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    invoke-virtual {v1, v3}, Lvideo/like/j5e;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;

    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;

    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v3

    iput-object v3, v2, Lvideo/like/wd3;->x:[B

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v3

    iget v3, v3, Lvideo/like/ci0;->x:I

    iput v3, v2, Lvideo/like/wd3;->w:I

    iget-object v3, p0, Lvideo/like/k5e$z;->y:Lvideo/like/k5e;

    invoke-static {v3}, Lvideo/like/k5e;->z(Lvideo/like/k5e;)Lvideo/like/e5b;

    move-result-object v3

    new-instance v4, Lvideo/like/k5e$z$z;

    invoke-direct {v4, p0, v2}, Lvideo/like/k5e$z$z;-><init>(Lvideo/like/k5e$z;Lvideo/like/wd3;)V

    invoke-interface {v3, v2, v4}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {v1}, Lvideo/like/j5e;->toString()Ljava/lang/String;

    goto :goto_0

    :cond_0
    return-void
.end method
...
...
~~~

### smali_classes6/video/like/a7n.smali
~~~smali

    if-eqz v1, :cond_0

    invoke-static {v0}, Lvideo/like/v6n;->x(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lvideo/like/hpf;->l(J)V

    :cond_0
    return-void

    :cond_1
    invoke-virtual {v1}, Ljava/util/LinkedList;->removeFirst()Ljava/lang/Object;

    invoke-static {v1}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-static {v0}, Lvideo/like/v6n;->x(Lvideo/like/v6n;)Lvideo/like/hpf;

    move-result-object v0

    invoke-virtual {v0, v2, v3}, Lvideo/like/hpf;->l(J)V

    return-void

    :cond_2
    invoke-static {v0}, Lvideo/like/v6n;->v(Lvideo/like/v6n;)Lvideo/like/asa;

    move-result-object v4

    invoke-interface {v4}, Lvideo/like/e5b;->isConnected()Z

    move-result v4

    if-nez v4, :cond_3

    return-void

    :cond_3
    invoke-virtual {v1}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lvideo/like/dg9;

    iget v1, v1, Lvideo/like/dg9;->x:I

    invoke-static {v0, v2, v3, v1}, Lvideo/like/v6n;->B(Lvideo/like/v6n;JI)V

    return-void
.end method
...
...
~~~

### smali_classes6/video/like/sbl.smali
~~~smali

    :goto_0
    iget-object v7, v1, Lvideo/like/t5e;->z:Lvideo/like/jk3;

    if-nez v6, :cond_3

    new-instance v4, Lvideo/like/rmi;

    invoke-direct {v4}, Lvideo/like/rmi;-><init>()V

    invoke-virtual {v7}, Lvideo/like/jk3;->y()V

    const/16 v5, 0x30

    iput v5, v4, Lvideo/like/rmi;->z:I

    iget v5, v2, Lvideo/like/qmi;->y:I

    iput v5, v4, Lvideo/like/rmi;->y:I

    iget v2, v2, Lvideo/like/qmi;->x:I

    iput v2, v4, Lvideo/like/rmi;->x:I

    invoke-virtual {v7}, Lvideo/like/jk3;->v()I

    move-result v2

    iput v2, v4, Lvideo/like/rmi;->w:I

    invoke-static {v1}, Lvideo/like/rbl;->f(Lvideo/like/rbl;)Lvideo/like/e5b;

    move-result-object v1

    invoke-interface {v1, v4}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    const-string v1, "handleOldCommonOnlinePushNotify pushMessage is null, ack old proto"

    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void

    :cond_3
    invoke-virtual {v7}, Lvideo/like/jk3;->w()Lsg/bigo/sdk/push/UidWrapper;

    move-result-object v8

    invoke-static {v8, v6, v4, v5}, Lvideo/like/cdl;->v(Lsg/bigo/sdk/push/UidWrapper;Lvideo/like/fbl;J)V

    new-instance v4, Ljava/util/LinkedHashSet;

    invoke-direct {v4}, Ljava/util/LinkedHashSet;-><init>()V

    invoke-virtual {v4, v6}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;

    move-result-object v5

    invoke-virtual {v7}, Lvideo/like/jk3;->w()Lsg/bigo/sdk/push/UidWrapper;

    move-result-object v8

    invoke-static {v5, v8, v4}, Lvideo/like/rm4;->c(Landroid/content/Context;Lsg/bigo/sdk/push/UidWrapper;Ljava/util/LinkedHashSet;)Ljava/util/LinkedHashSet;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_4
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5
...

    if-eqz v5, :cond_5

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;
...
~~~

### smali_classes6/sg/bigo/sdk/network/util/y$z.smali
~~~smali
.class final Lsg/bigo/sdk/network/util/y$z;
.super Lvideo/like/t4m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/sdk/network/util/y;->b(Landroid/content/Context;Lvideo/like/e5b;Lsg/bigo/sdk/network/util/y$x;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/t4m<",
        "Lvideo/like/eli;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$listener:Lsg/bigo/sdk/network/util/y$x;


# direct methods
.method constructor <init>(Landroid/content/Context;Lsg/bigo/sdk/network/util/y$x;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/sdk/network/util/y$z;->val$context:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/sdk/network/util/y$z;->val$listener:Lsg/bigo/sdk/network/util/y$x;

    invoke-direct {p0}, Lvideo/like/t4m;-><init>()V

    return-void
.end method


# virtual methods
.method public onResponse(Lvideo/like/eli;)V
    .locals 1

    invoke-virtual {p1}, Lvideo/like/eli;->toString()Ljava/lang/String;

    invoke-static {}, Lsg/bigo/sdk/network/util/y;->z()V

...
~~~

### smali_classes6/sg/bigo/sdk/network/util/y.smali
~~~smali
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_2

    :cond_1
    :goto_0
    monitor-exit v2

    return-void

    :cond_2
    :goto_1
    monitor-exit v2

    return-void

    :goto_2
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static b(Landroid/content/Context;Lvideo/like/e5b;Lsg/bigo/sdk/network/util/y$x;)V
    .locals 4

    sget-boolean v0, Lsg/bigo/sdk/network/util/y;->v:Z

    if-nez v0, :cond_3

    sget v0, Lsg/bigo/sdk/network/util/y;->x:I

    const/4 v1, -0x1

    if-eq v0, v1, :cond_3

    const/16 v2, 0x64

    if-eq v0, v2, :cond_3

    sget v2, Lsg/bigo/sdk/network/util/y;->w:I

    if-eq v2, v1, :cond_3

    if-ge v0, v2, :cond_0

    goto :goto_1

    :cond_0
    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V

    new-instance v0, Lvideo/like/dli;

    invoke-direct {v0}, Lvideo/like/dli;-><init>()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    long-to-int v2, v1

    iput v2, v0, Lvideo/like/dli;->z:I

    const/4 v1, 0x1

    iput v1, v0, Lvideo/like/dli;->y:I

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;
...

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v3, v0, Lvideo/like/dli;->b:Ljava/util/ArrayList;

    invoke-virtual {v2}, Lsg/bigo/sdk/network/util/z;->b()Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_2
    new-instance v1, Lsg/bigo/sdk/network/util/y$z;

    invoke-direct {v1, p0, p2}, Lsg/bigo/sdk/network/util/y$z;-><init>(Landroid/content/Context;Lsg/bigo/sdk/network/util/y$x;)V

    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public static declared-synchronized c(Landroid/content/Context;)V
    .locals 4

    const-class v0, Lsg/bigo/sdk/network/util/y;

    monitor-enter v0

    :try_start_0
    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

...
~~~

### smali_classes6/sg/bigo/sdk/network/linkd/PushPingJobService.smali
~~~smali
.class public Lsg/bigo/sdk/network/linkd/PushPingJobService;
.super Landroid/app/job/JobService;


# annotations
.annotation build Landroidx/annotation/RequiresApi;
    api = 0x15
.end annotation


# static fields
.field public static x:Lvideo/like/asa;

.field public static final y:J

.field public static final z:J


# direct methods
.method static constructor <clinit>()V
    .locals 5

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x5

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    const-wide/16 v3, 0x4

    invoke-virtual {v0, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v3

    sput-wide v3, Lsg/bigo/sdk/network/linkd/PushPingJobService;->z:J

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, Lsg/bigo/sdk/network/linkd/PushPingJobService;->y:J

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Landroid/app/job/JobService;-><init>()V

    return-void
.end method

.method public static z(Landroid/content/Context;)V
    .locals 4

...

    move-result-object p0

    check-cast p0, Landroid/app/job/JobScheduler;

    :try_start_0
    invoke-virtual {v1}, Landroid/app/job/JobInfo$Builder;->build()Landroid/app/job/JobInfo;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/app/job/JobScheduler;->schedule(Landroid/app/job/JobInfo;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    :goto_0
    return-void
.end method


# virtual methods
.method public final onStartJob(Landroid/app/job/JobParameters;)Z
    .locals 4

    sget-object p1, Lsg/bigo/sdk/network/linkd/PushPingJobService;->x:Lvideo/like/asa;

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const-string p1, "jobscheduler"

    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/app/job/JobScheduler;

    const/16 v1, 0x20

    invoke-virtual {p1, v1}, Landroid/app/job/JobScheduler;->cancel(I)V

    return v0

    :cond_0
    const-string p1, "power"

    invoke-virtual {p0, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/PowerManager;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "[PushPingJobService@"

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, "]"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

...
    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    const-string v3, "PushPingJobService"

    invoke-virtual {p1, v2, v3}, Landroid/os/PowerManager;->newWakeLock(ILjava/lang/String;)Landroid/os/PowerManager$WakeLock;

    move-result-object p1

    new-instance v2, Lvideo/like/qmm;

    invoke-direct {v2, p1, v1}, Lvideo/like/qmm;-><init>(Landroid/os/PowerManager$WakeLock;Ljava/lang/String;)V

    invoke-virtual {v2}, Lvideo/like/qmm;->z()V

    invoke-virtual {v2}, Lvideo/like/qmm;->x()V

    sget-object p1, Lsg/bigo/sdk/network/linkd/PushPingJobService;->x:Lvideo/like/asa;

    invoke-interface {p1, v2}, Lvideo/like/asa;->R1(Lvideo/like/qmm;)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-virtual {v2}, Lvideo/like/qmm;->y()V

    :cond_1
    return v0
.end method

.method public final onStopJob(Landroid/app/job/JobParameters;)Z
    .locals 0

    const/4 p1, 0x0

    return p1
.end method
...
...
~~~

### smali_classes6/sg/bigo/sdk/message/service/i.smali
~~~smali
.class public final Lsg/bigo/sdk/message/service/i;
.super Lsg/bigo/sdk/message/service/h;


# instance fields
.field private k:Lvideo/like/v6n;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;B)V
    .locals 7

    const/4 v6, 0x1

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lsg/bigo/sdk/message/service/i;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZ)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZ)V
    .locals 8

    const/4 v7, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    move v6, p6

    invoke-direct/range {v0 .. v7}, Lsg/bigo/sdk/message/service/i;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZB)V

    return-void
.end method
...

.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZB)V
    .locals 9

    const/4 v8, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5
...

    move v6, p6

    move/from16 v7, p7

...
    invoke-direct/range {v0 .. v8}, Lsg/bigo/sdk/message/service/i;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZBLvideo/like/qu1;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZBLvideo/like/qu1;)V
    .locals 0

    invoke-direct/range {p0 .. p8}, Lsg/bigo/sdk/message/service/h;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZBLvideo/like/qu1;)V

    sput-object p0, Lsg/bigo/sdk/message/service/h;->j:Lsg/bigo/sdk/message/service/i;

    return-void
.end method


# virtual methods
.method protected final f()Ljava/util/HashMap;
    .locals 5
...
    .annotation build Landroidx/annotation/NonNull;
    .end annotation

    new-instance v0, Ljava/util/HashMap;

...
    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    new-instance v1, Lvideo/like/v6n;

    iget-object v2, p0, Lsg/bigo/sdk/message/service/h;->w:Lvideo/like/asa;

    iget-object v3, p0, Lsg/bigo/sdk/message/service/h;->y:Landroid/content/Context;

    iget-object v4, p0, Lsg/bigo/sdk/message/service/h;->x:Lvideo/like/vfa;

    invoke-direct {v1, v3, p0, v4, v2}, Lvideo/like/v6n;-><init>(Landroid/content/Context;Lsg/bigo/sdk/message/service/i;Lvideo/like/vfa;Lvideo/like/asa;)V

    iput-object v1, p0, Lsg/bigo/sdk/message/service/i;->k:Lvideo/like/v6n;

    const-class v1, Lvideo/like/q9b;

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lsg/bigo/sdk/message/service/i;->k:Lvideo/like/v6n;
...

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method
...

.method public final onLinkdConnCookieChanged(I[B)V
    .locals 0
...

    iget-object p1, p0, Lsg/bigo/sdk/message/service/i;->k:Lvideo/like/v6n;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final onLinkdConnStat(I)V
    .locals 1

    invoke-super {p0, p1}, Lsg/bigo/sdk/message/service/h;->onLinkdConnStat(I)V

    iget-object v0, p0, Lsg/bigo/sdk/message/service/i;->k:Lvideo/like/v6n;

    invoke-virtual {v0, p1}, Lvideo/like/v6n;->onLinkdConnStat(I)V

    return-void
.end method
...
...
~~~

### smali_classes6/sg/bigo/sdk/message/service/x.smali
~~~smali
.class public final Lsg/bigo/sdk/message/service/x;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/sdk/message/service/x$y;
    }
.end annotation


# instance fields
.field private a:J

.field private b:Lsg/bigo/sdk/message/service/x$y;

.field private c:Lsg/bigo/sdk/message/service/x$y;

.field private d:B

.field private u:Lvideo/like/i4o;

.field private v:B

.field private w:Lvideo/like/r3b;

.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/vfa;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/r3b;B)V
    .locals 7

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move v5, p5

    invoke-direct/range {v0 .. v6}, Lsg/bigo/sdk/message/service/x;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/r3b;BB)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/r3b;BB)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lsg/bigo/sdk/message/service/x$z;

    invoke-direct {v0, p0}, Lsg/bigo/sdk/message/service/x$z;-><init>(Lsg/bigo/sdk/message/service/x;)V

    iput-object p1, p0, Lsg/bigo/sdk/message/service/x;->z:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/sdk/message/service/x;->y:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/sdk/message/service/x;->x:Lvideo/like/e5b;

...
    iput-object p4, p0, Lsg/bigo/sdk/message/service/x;->w:Lvideo/like/r3b;

    iput-byte p5, p0, Lsg/bigo/sdk/message/service/x;->v:B

    iput-byte p6, p0, Lsg/bigo/sdk/message/service/x;->d:B

    new-instance p1, Lvideo/like/i4o;

...
    invoke-direct {p1, p2}, Lvideo/like/i4o;-><init>(Lvideo/like/vfa;)V

    iput-object p1, p0, Lsg/bigo/sdk/message/service/x;->u:Lvideo/like/i4o;

    invoke-interface {p3, v0}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method static synthetic a(Lsg/bigo/sdk/message/service/x;)J
    .locals 2

    invoke-direct {p0}, Lsg/bigo/sdk/message/service/x;->g()J

    move-result-wide v0

    return-wide v0
...
.end method

.method static b(IJLsg/bigo/sdk/message/service/x;)Ljava/util/HashMap;
    .locals 6

...
    iget-object v0, p3, Lsg/bigo/sdk/message/service/x;->b:Lsg/bigo/sdk/message/service/x$y;

    const/4 v1, 0x0

    if-eqz v0, :cond_2

    iget v2, v0, Lsg/bigo/sdk/message/service/x$y;->x:I

    const/4 v3, 0x1

    if-le v2, v3, :cond_0

    goto :goto_0
...

    :cond_0
    if-gtz p0, :cond_1

    invoke-virtual {v0}, Lsg/bigo/sdk/message/service/x$y;->z()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p3, Lsg/bigo/sdk/message/service/x;->b:Lsg/bigo/sdk/message/service/x$y;

    iget-wide v2, v0, Lsg/bigo/sdk/message/service/x$y;->y:J

...
    :cond_28
    :goto_13
    iget-object v0, v2, Lsg/bigo/sdk/message/service/x;->b:Lsg/bigo/sdk/message/service/x$y;

    iput-object v0, v2, Lsg/bigo/sdk/message/service/x;->c:Lsg/bigo/sdk/message/service/x$y;

    iget v1, v0, Lsg/bigo/sdk/message/service/x$y;->x:I

    const/4 v3, 0x1

    add-int/2addr v1, v3

    iput v1, v0, Lsg/bigo/sdk/message/service/x$y;->x:I

    :goto_14
    return v3

    :goto_15
    const-string v0, "Reader#saveMessages messages is empty."

    invoke-static {v5, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v1, 0x0

    return v1
.end method

.method static u(Lsg/bigo/sdk/message/service/x;)V
    .locals 8

    iget-object v0, p0, Lsg/bigo/sdk/message/service/x;->x:Lvideo/like/e5b;

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    const-string v2, "imsdk-message"

    if-nez v1, :cond_0

    const-string v0, "Reader#performSync, linkd is disconnect."

    invoke-static {v2, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    iput-object v0, p0, Lsg/bigo/sdk/message/service/x;->b:Lsg/bigo/sdk/message/service/x$y;

    iput-object v0, p0, Lsg/bigo/sdk/message/service/x;->c:Lsg/bigo/sdk/message/service/x$y;

    goto/16 :goto_1

    :cond_0
    iget-object v1, p0, Lsg/bigo/sdk/message/service/x;->b:Lsg/bigo/sdk/message/service/x$y;

    if-nez v1, :cond_1

    const-string p0, "Reader#performSync, mCurrentReqData is null."

    invoke-static {v2, p0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_1

    :cond_1
    invoke-virtual {v1}, Lsg/bigo/sdk/message/service/x$y;->z()Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v1, 0x1

    goto :goto_0

    :cond_2
...
    const/4 v1, 0x2

...
    move-result-wide v3

    iput-wide v3, v5, Lvideo/like/qzi;->d:J

    new-instance v1, Lvideo/like/f8n;

    invoke-virtual {v6}, Lvideo/like/pl3;->H()I

    move-result v6

    const/4 v7, 0x0

    invoke-direct {v1, v3, v4, v7, v6}, Lvideo/like/f8n;-><init>(JII)V

    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v3

    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v3

    const-string v4, "reqtime"

    invoke-virtual {v1, v4, v3}, Lvideo/like/f8n;->y(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v3, Lsg/bigo/sdk/message/service/a;

    invoke-direct {v3, p0, v5}, Lsg/bigo/sdk/message/service/a;-><init>(Lsg/bigo/sdk/message/service/x;Lvideo/like/qzi;)V

    invoke-interface {v0, v5, v3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-static {}, Lvideo/like/m4o;->g()Lvideo/like/m4o;

    move-result-object v0

    iget-wide v3, v5, Lvideo/like/qzi;->d:J

    iget v6, v5, Lvideo/like/qzi;->y:I

    invoke-virtual {v0, v3, v4, v6, v1}, Lvideo/like/m4o;->b(JILvideo/like/f8n;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Reader#performGetMessages, "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Lvideo/like/qzi;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", reqData="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p0, p0, Lsg/bigo/sdk/message/service/x;->b:Lsg/bigo/sdk/message/service/x$y;

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    return-void
.end method

.method static synthetic v(Lsg/bigo/sdk/message/service/x;Lsg/bigo/sdk/message/service/x$y;)V
    .locals 0

...
~~~

### smali_classes6/sg/bigo/sdk/message/service/e.smali
~~~smali


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/sdk/message/service/e$v;,
        Lsg/bigo/sdk/message/service/e$u;
    }
.end annotation


# instance fields
.field private a:Lvideo/like/u1n;

.field private b:Lsg/bigo/sdk/message/service/e$u;

.field private c:[B

.field private final d:Ljava/lang/Object;

.field private e:Ljava/util/ArrayList;

.field private f:Ljava/lang/Runnable;

.field private u:Z

.field private v:B

.field private w:Lsg/bigo/sdk/message/service/g;

.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/vfa;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lsg/bigo/sdk/message/service/g;BZ)V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    new-array v0, v0, [B

    iput-object v0, p0, Lsg/bigo/sdk/message/service/e;->c:[B

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lsg/bigo/sdk/message/service/e;->d:Ljava/lang/Object;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lsg/bigo/sdk/message/service/e;->e:Ljava/util/ArrayList;

    new-instance v0, Lsg/bigo/sdk/message/service/e$w;

    invoke-direct {v0, p0}, Lsg/bigo/sdk/message/service/e$w;-><init>(Lsg/bigo/sdk/message/service/e;)V

    iput-object v0, p0, Lsg/bigo/sdk/message/service/e;->f:Ljava/lang/Runnable;

    iput-object p1, p0, Lsg/bigo/sdk/message/service/e;->z:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/sdk/message/service/e;->y:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/sdk/message/service/e;->x:Lvideo/like/e5b;

    iput-object p4, p0, Lsg/bigo/sdk/message/service/e;->w:Lsg/bigo/sdk/message/service/g;

...
    iput-byte p5, p0, Lsg/bigo/sdk/message/service/e;->v:B

    iput-boolean p6, p0, Lsg/bigo/sdk/message/service/e;->u:Z

    new-instance p4, Lsg/bigo/sdk/message/service/e$z;

    invoke-direct {p4, p0}, Lsg/bigo/sdk/message/service/e$z;-><init>(Lsg/bigo/sdk/message/service/e;)V

...
    invoke-interface {p3, p4}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p3, Lvideo/like/u1n;

    move-object p4, p2

    check-cast p4, Lvideo/like/pl3;

    invoke-virtual {p4}, Lvideo/like/pl3;->i()I

    move-result p4

    invoke-direct {p3, p1, p2, p4}, Lvideo/like/u1n;-><init>(Landroid/content/Context;Lvideo/like/vfa;I)V

    iput-object p3, p0, Lsg/bigo/sdk/message/service/e;->a:Lvideo/like/u1n;

    return-void
.end method

.method private c(Lsg/bigo/sdk/message/service/e$v;)V
    .locals 8

    iget-object v0, p0, Lsg/bigo/sdk/message/service/e;->d:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/sdk/message/service/e;->e:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

...
    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsg/bigo/sdk/message/service/e$v;
...

    const/4 v11, 0x3

    :goto_7
    invoke-static {}, Lvideo/like/p1n;->w()Lvideo/like/p1n;

    move-result-object v12

    iget-object v2, v0, Lsg/bigo/sdk/message/service/e$v;->y:Lsg/bigo/sdk/message/datatype/BigoMessage;

    iget v13, v2, Lsg/bigo/sdk/message/datatype/BigoMessage;->uid:I

    iget-wide v5, v2, Lsg/bigo/sdk/message/datatype/BigoMessage;->sendSeq:J

    iget-byte v3, v2, Lsg/bigo/sdk/message/datatype/BigoMessage;->status:B

    iget-byte v2, v2, Lsg/bigo/sdk/message/datatype/BigoMessage;->readStatus:B

    const/4 v14, 0x7

    const/16 v17, 0x1

    move-wide v15, v5

    move/from16 v18, v3

    move/from16 v19, v2

    invoke-virtual/range {v12 .. v19}, Lvideo/like/p1n;->u(IIJZII)V

    iget-object v2, v8, Lsg/bigo/sdk/message/service/e;->x:Lvideo/like/e5b;

    invoke-interface {v2, v1, v11}, Lvideo/like/e5b;->z(Lvideo/like/hcj;I)Z

    iget-byte v2, v0, Lsg/bigo/sdk/message/service/e$v;->w:B

    const/4 v3, 0x1

    if-ne v2, v3, :cond_13

    invoke-static {}, Lvideo/like/w1l;->A()Lvideo/like/w1l;

    move-result-object v2

    invoke-virtual {v1}, Lvideo/like/hcj;->seq()I

    move-result v1

    const/16 v3, 0x1a0

    const/4 v5, 0x0

    invoke-virtual {v2, v3, v1, v5}, Lvideo/like/w1l;->I(IIZ)V

    :cond_13
    const-string v1, "imsdk-message"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Sender, MsgSender.send chat message sendSeq="

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v5, v0, Lsg/bigo/sdk/message/service/e$v;->z:J

    invoke-static {v2, v5, v6, v1}, Lvideo/like/q44;->y(Ljava/lang/StringBuilder;JLjava/lang/String;)V

    iget v1, v0, Lsg/bigo/sdk/message/service/e$v;->a:I

    if-nez v1, :cond_15

    iget-object v1, v0, Lsg/bigo/sdk/message/service/e$v;->y:Lsg/bigo/sdk/message/datatype/BigoMessage;

    iget-byte v2, v1, Lsg/bigo/sdk/message/datatype/BigoMessage;->status:B

...
    if-ne v2, v4, :cond_14

...
~~~

### smali_classes6/sg/bigo/sdk/message/service/e$z.smali
~~~smali
.class final Lsg/bigo/sdk/message/service/e$z;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/sdk/message/service/e;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lsg/bigo/sdk/message/service/g;BZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/icj;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lsg/bigo/sdk/message/service/e;


# direct methods
.method constructor <init>(Lsg/bigo/sdk/message/service/e;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/sdk/message/service/e$z;->this$0:Lsg/bigo/sdk/message/service/e;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public onPush(Lvideo/like/icj;)V
    .locals 1

    if-nez p1, :cond_0

    const-string p1, "imsdk-message"

    const-string v0, "PCS_MessageFromUserAck is null"

    invoke-static {p1, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

...
~~~

### smali_classes6/sg/bigo/sdk/message/service/h.smali
~~~smali


# instance fields
.field private b:Lsg/bigo/sdk/message/service/y;

.field private c:Lsg/bigo/sdk/message/service/g;

.field private d:Z

.field private final f:Lvideo/like/po0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lvideo/like/po0<",
            "Ljava/lang/String;",
            "Landroid/os/IBinder;",
            ">;"
        }
    .end annotation
.end field

.field private g:Ljava/lang/Runnable;

.field private h:Ljava/lang/Runnable;

.field private i:Ljava/lang/Runnable;

.field private u:Lsg/bigo/sdk/message/service/e;

.field private v:Lsg/bigo/sdk/message/service/x;

.field protected final w:Lvideo/like/asa;

.field protected final x:Lvideo/like/vfa;

.field protected final y:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;BZBLvideo/like/qu1;)V
    .locals 16

    move-object/from16 v0, p0

    move-object/from16 v8, p1

    move-object/from16 v9, p2

    move-object/from16 v10, p3

    invoke-direct/range {p0 .. p0}, Lsg/bigo/sdk/message/service/z$z;-><init>()V

    new-instance v1, Lsg/bigo/sdk/message/service/h$y;

    move-object v2, v0

    check-cast v2, Lsg/bigo/sdk/message/service/i;

    invoke-direct {v1, v2}, Lsg/bigo/sdk/message/service/h$y;-><init>(Lsg/bigo/sdk/message/service/i;)V

    iput-object v1, v0, Lsg/bigo/sdk/message/service/h;->g:Ljava/lang/Runnable;

    new-instance v1, Lsg/bigo/sdk/message/service/h$x;

    invoke-direct {v1, v2}, Lsg/bigo/sdk/message/service/h$x;-><init>(Lsg/bigo/sdk/message/service/i;)V

    iput-object v1, v0, Lsg/bigo/sdk/message/service/h;->h:Ljava/lang/Runnable;

    new-instance v11, Lsg/bigo/sdk/message/service/h$w;

    invoke-direct {v11, v2}, Lsg/bigo/sdk/message/service/h$w;-><init>(Lsg/bigo/sdk/message/service/i;)V

    iput-object v8, v0, Lsg/bigo/sdk/message/service/h;->y:Landroid/content/Context;

    iput-object v9, v0, Lsg/bigo/sdk/message/service/h;->x:Lvideo/like/vfa;

...
    iput-object v10, v0, Lsg/bigo/sdk/message/service/h;->w:Lvideo/like/asa;

    move/from16 v12, p6

    iput-boolean v12, v0, Lsg/bigo/sdk/message/service/h;->d:Z

    new-instance v13, Lsg/bigo/sdk/message/service/g;

...
    move/from16 v14, p5

    invoke-direct {v13, v8, v9, v14}, Lsg/bigo/sdk/message/service/g;-><init>(Landroid/content/Context;Lvideo/like/vfa;B)V

    iput-object v13, v0, Lsg/bigo/sdk/message/service/h;->c:Lsg/bigo/sdk/message/service/g;

    new-instance v15, Lsg/bigo/sdk/message/service/x;

    move-object v1, v15

    move-object/from16 v2, p1

    move-object/from16 v3, p2

    move-object/from16 v4, p3

    move-object/from16 v5, p4

    move/from16 v6, p5

    move/from16 v7, p7

    invoke-direct/range {v1 .. v7}, Lsg/bigo/sdk/message/service/x;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/r3b;BB)V

    iput-object v15, v0, Lsg/bigo/sdk/message/service/h;->v:Lsg/bigo/sdk/message/service/x;

    new-instance v7, Lsg/bigo/sdk/message/service/e;

    move-object v1, v7

    move-object v5, v13

    move-object v13, v7

    move/from16 v7, p6

    invoke-direct/range {v1 .. v7}, Lsg/bigo/sdk/message/service/e;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lsg/bigo/sdk/message/service/g;BZ)V
...

    iput-object v13, v0, Lsg/bigo/sdk/message/service/h;->u:Lsg/bigo/sdk/message/service/e;

    new-instance v1, Lsg/bigo/sdk/message/service/y;

    invoke-direct {v1, v15, v10}, Lsg/bigo/sdk/message/service/y;-><init>(Lsg/bigo/sdk/message/service/x;Lvideo/like/asa;)V

    iput-object v1, v0, Lsg/bigo/sdk/message/service/h;->b:Lsg/bigo/sdk/message/service/y;

    invoke-interface {v10, v0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    if-eqz p8, :cond_0

    invoke-static/range {p8 .. p8}, Lvideo/like/r6n;->u(Lvideo/like/qu1;)V

    :cond_0
    invoke-static {}, Lvideo/like/sh4;->z()Landroid/os/Handler;

    move-result-object v1

    iget-object v2, v0, Lsg/bigo/sdk/message/service/h;->h:Ljava/lang/Runnable;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    invoke-static {}, Lvideo/like/sh4;->z()Landroid/os/Handler;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

...
    move-object v1, v9

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    invoke-static {v1}, Lvideo/like/gh4;->z(I)V

    new-instance v1, Lvideo/like/po0;

    invoke-direct {v1}, Lvideo/like/po0;-><init>()V

...
    iput-object v1, v0, Lsg/bigo/sdk/message/service/h;->f:Lvideo/like/po0;

    invoke-virtual/range {p0 .. p0}, Lsg/bigo/sdk/message/service/h;->f()Ljava/util/HashMap;

    move-result-object v2

...
    invoke-virtual {v1, v2}, Lvideo/like/po0;->putAll(Ljava/util/Map;)V

    invoke-static {}, Lvideo/like/p1n;->w()Lvideo/like/p1n;

...
~~~

### smali_classes6/sg/bigo/sdk/message/service/h$y.smali
~~~smali
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lsg/bigo/sdk/message/service/i;


# direct methods
.method constructor <init>(Lsg/bigo/sdk/message/service/i;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/sdk/message/service/h$y;->z:Lsg/bigo/sdk/message/service/i;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 14

    iget-object v0, p0, Lsg/bigo/sdk/message/service/h$y;->z:Lsg/bigo/sdk/message/service/i;

    iget-object v1, v0, Lsg/bigo/sdk/message/service/h;->w:Lvideo/like/asa;

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v1

    if-nez v1, :cond_0

    return-void

    :cond_0
    iget-object v1, v0, Lsg/bigo/sdk/message/service/h;->x:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    const-string v2, "queryAllFailedReadMessages providerClient release error"

    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iget-object v4, v0, Lsg/bigo/sdk/message/service/h;->y:Landroid/content/Context;

    const-string v5, "imsdk-db"

    if-nez v4, :cond_1

    const-string v1, "DatabaseOperator#queryAllFailedReadMessages error, context is null."

    invoke-static {v5, v1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_2

    :cond_1
    if-nez v1, :cond_2

    const-string v1, "DatabaseOperator#queryAllFailedReadMessages error, uid is 0."

    invoke-static {v5, v1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_2
...

    :cond_2
...
~~~

### smali_classes6/sg/bigo/sdk/message/service/y.smali
~~~smali
.class final Lsg/bigo/sdk/message/service/y;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# static fields
.field public static final u:J


# instance fields
.field private v:I

.field private w:Lvideo/like/asa;

.field private x:J

.field private y:J

.field private z:Lsg/bigo/sdk/message/service/x;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x8

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    const-wide/16 v1, 0xc

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    sput-wide v0, Lsg/bigo/sdk/message/service/y;->u:J

    return-void
.end method

.method public constructor <init>(Lsg/bigo/sdk/message/service/x;Lvideo/like/asa;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/sdk/message/service/y;->x:J

    iput-object p1, p0, Lsg/bigo/sdk/message/service/y;->z:Lsg/bigo/sdk/message/service/x;

    sget-wide v0, Lsg/bigo/sdk/message/service/y;->u:J

    iput-wide v0, p0, Lsg/bigo/sdk/message/service/y;->y:J

...
    const/4 p1, 0x5

    iput p1, p0, Lsg/bigo/sdk/message/service/y;->v:I

    iput-object p2, p0, Lsg/bigo/sdk/message/service/y;->w:Lvideo/like/asa;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    iget-object v0, p0, Lsg/bigo/sdk/message/service/y;->w:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

    const-wide/16 v1, 0x0

    if-eqz v0, :cond_1

    iget-wide v3, p0, Lsg/bigo/sdk/message/service/y;->x:J

    const-wide/16 v5, 0x1

    add-long/2addr v3, v5

...
    iput-wide v3, p0, Lsg/bigo/sdk/message/service/y;->x:J

    cmp-long v0, v3, v1

    if-gez v0, :cond_0

    iput-wide v5, p0, Lsg/bigo/sdk/message/service/y;->x:J

    :cond_0
    iget-object v0, p0, Lsg/bigo/sdk/message/service/y;->z:Lsg/bigo/sdk/message/service/x;

    iget v3, p0, Lsg/bigo/sdk/message/service/y;->v:I

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v4, Lsg/bigo/sdk/message/service/v;

    invoke-direct {v4, v3, v1, v2, v0}, Lsg/bigo/sdk/message/service/v;-><init>(IJLsg/bigo/sdk/message/service/x;)V

...
    invoke-static {v4}, Lvideo/like/rdp;->a(Ljava/lang/Runnable;)V

    const/4 v0, 0x5

    iput v0, p0, Lsg/bigo/sdk/message/service/y;->v:I

    invoke-static {}, Lvideo/like/sh4;->z()Landroid/os/Handler;

    move-result-object v0

...
    iget-wide v1, p0, Lsg/bigo/sdk/message/service/y;->y:J

...

    move-result-object p1

    iget-wide v0, p0, Lsg/bigo/sdk/message/service/y;->y:J

    invoke-virtual {p1, p0, v0, v1}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    goto :goto_0

    :cond_0
    if-nez p1, :cond_1

    invoke-static {}, Lvideo/like/sh4;->z()Landroid/os/Handler;

    move-result-object p1

    invoke-virtual {p1, p0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/sdk/message/service/y;->x:J

    :cond_1
    :goto_0
    return-void
.end method

.method public final z()V
    .locals 6

    iget-object v0, p0, Lsg/bigo/sdk/message/service/y;->w:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z

    move-result v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "MessageChecker#check, check right now, mCheckTimes="

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v2, p0, Lsg/bigo/sdk/message/service/y;->x:J

    invoke-virtual {v1, v2, v3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v2, ", isConnected="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "imsdk-message"

    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-wide v1, p0, Lsg/bigo/sdk/message/service/y;->x:J

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_1

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lvideo/like/sh4;->z()Landroid/os/Handler;

...
    move-result-object v0

...
~~~

### smali_classes6/sg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl.smali
~~~smali
.end method

.method public final g()I
    .locals 1

    invoke-static {}, Lsg/bigo/titan/ipc/protox/b;->u()Lsg/bigo/titan/ipc/protox/b;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/titan/ipc/protox/b;->b()I

    move-result v0

    return v0
.end method

.method public final getLinkdState()I
    .locals 1

    invoke-static {}, Lsg/bigo/titan/ipc/protox/b;->u()Lsg/bigo/titan/ipc/protox/b;

    move-result-object v0

    invoke-virtual {v0}, Lsg/bigo/titan/ipc/protox/b;->a()I

    move-result v0

    return v0
.end method

.method public final h()Lvideo/like/ira;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final i(I)Z
    .locals 1

    invoke-static {}, Lsg/bigo/titan/ipc/protox/b;->u()Lsg/bigo/titan/ipc/protox/b;

    move-result-object v0

    invoke-virtual {v0, p1}, Lsg/bigo/titan/ipc/protox/b;->w(I)Z

    move-result p1

    return p1
.end method

.method public final m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;",
            "Lvideo/like/n1l;",
            ")Z"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl;->y:Lvideo/like/p4n;

    invoke-virtual {v0}, Lvideo/like/p4n;->z()I

    move-result v0

    const/4 v1, 0x2

...

    :goto_2
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_6

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lvideo/like/qtd$y;

    invoke-interface {v4, v1, p2, v0}, Lvideo/like/qtd$y;->z(III)V

    goto :goto_2

    :cond_6
    invoke-static {}, Lsg/bigo/titan/ipc/protox/b;->u()Lsg/bigo/titan/ipc/protox/b;

    move-result-object p2

    invoke-virtual {p2, p1, v2, p3}, Lsg/bigo/titan/ipc/protox/b;->l(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;Lsg/bigo/protox/api/SendParamsWrapper;)Z

    move-result p1

    return p1
.end method

.method public final o()Lvideo/like/asa;
    .locals 1

    const/4 v0, 0x0

    return-object v0
.end method

.method public final p(Lvideo/like/l8l;)Z
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)Z"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p1, :cond_3

    new-instance v1, Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl$4;

    invoke-direct {v1, p0, p1}, Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl$4;-><init>(Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl;Lvideo/like/l8l;)V

    iget-object v2, p0, Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl;->z:Lj$/util/concurrent/ConcurrentHashMap;

    monitor-enter v2

    :try_start_0
    iget-object v3, p0, Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl;->z:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v3, p1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v3

    const/4 v4, 0x1

    if-nez v3, :cond_0

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protoxipc/ProtoXIpcUiImpl;->z:Lj$/util/concurrent/ConcurrentHashMap;

...
~~~

### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl.smali
~~~smali
    move-object/from16 v25, v12

    move-object/from16 v22, v23

    move-object/from16 v12, v21

    move-object/from16 v26, p10

    move-object/from16 v27, v13

    move-object/from16 v13, v19

    move-object/from16 v28, v14

    move-object/from16 v14, p9

    move-object/from16 v15, v16

    move-object/from16 v16, v17

    move-object/from16 v17, p2

    move-object/from16 v19, v22

    invoke-direct/range {v1 .. v19}, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/lbs/z;-><init>(Landroid/content/Context;Lsg/bigo/protox/YYProtoX;Lvideo/like/g5b;Lsg/bigo/protox/AppConfig;Lvideo/like/iba;Lvideo/like/f27;Lsg/bigo/protox/VersionConfig;Lsg/bigo/protox/AuthInfoProvider;Lvideo/like/tea;Lsg/bigo/protox/SecurityPacketProvider;Lvideo/like/rgb;Lvideo/like/keb;Lvideo/like/dha;Lvideo/like/hoa;Lvideo/like/bsa;Lvideo/like/ioa;Lvideo/like/rtd$v;Lvideo/like/wea;)V

    move-object/from16 v2, v24

    move-object/from16 v1, v26

    invoke-direct {v2, v0, v1}, Lvideo/like/cud;-><init>(Lvideo/like/ira;Lvideo/like/vfa;)V

    move-object/from16 v0, p0

    iput-object v2, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;

    move-object/from16 v1, p1

    move-object/from16 v5, p2

    move-object/from16 v4, v25

    move-object/from16 v3, v27

    invoke-virtual {v4, v5, v3, v1}, Lsg/bigo/protox/YYProtoX;->initLinkd(Lsg/bigo/protox/ProxyConfigProvider;Lsg/bigo/protox/LinkdEventListener;Lsg/bigo/protox/SecurityPacketProvider;)V

    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;

    move-object/from16 v5, p3

    invoke-direct {v1, v5}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;-><init>(Lvideo/like/std;)V

    invoke-virtual {v4, v1}, Lsg/bigo/protox/YYProtoX;->setupTunnelConfig(Lsg/bigo/protox/TunnelConfig;)V

    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

    move-object v15, v1

    move-object/from16 v16, v4

    move-object/from16 v17, p8

    move-object/from16 v18, v2

    move-object/from16 v19, v20

    move-object/from16 v20, v21

    move-object/from16 v21, v3

    invoke-direct/range {v15 .. v21}, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;-><init>(Lsg/bigo/protox/YYProtoX;Lsg/bigo/protox/y;Lvideo/like/ira;Lsg/bigo/protox/AuthInfoProvider;Lvideo/like/rgb;Lvideo/like/m2l;)V

    iput-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->e:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

    invoke-virtual {v3, v1}, Lvideo/like/m2l;->y(Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;)V
...

    move-object/from16 v6, p8

    move-object/from16 v2, p9

    invoke-virtual {v2, v1, v6, v3}, Lvideo/like/n95;->u(Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;Lsg/bigo/protox/y;Lvideo/like/m2l;)V

    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;

    invoke-direct {v1, v5}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;-><init>(Lvideo/like/std;)V

    invoke-virtual {v6, v1}, Lsg/bigo/protox/y;->x(Lvideo/like/gsa;)V

    move-object/from16 v1, p4

    invoke-direct {v0, v1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->M(Lvideo/like/ubn;)V

    move-object/from16 v1, v28

    iget-object v1, v1, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1, v0}, Lvideo/like/pl3;->r(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    const v2, 0x7d201

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    invoke-virtual {v4, v1}, Lsg/bigo/protox/YYProtoX;->setKnownNoSeqResUris(Ljava/util/ArrayList;)V

    if-eqz p11, :cond_5
...

    const/4 p1, 0x1

    return p1
.end method

.method public final g()I
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0}, Lsg/bigo/protox/y;->e()I

    move-result v0

    return v0
.end method

.method public final getLinkdState()I
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0}, Lsg/bigo/protox/y;->d()I

    move-result v0

    return v0
.end method

.method public final h()Lvideo/like/ira;
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;

    return-object v0
.end method

.method public final i(I)Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0, p1}, Lsg/bigo/protox/y;->u(I)V

    const/4 p1, 0x1

    return p1
.end method

.method public final k(I)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->c:Lvideo/like/vfa;

    if-eqz v0, :cond_0

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0, p1}, Lvideo/like/pl3;->k(I)V

    :cond_0
    return-void
.end method

.method public final m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lvideo/like/t4m<",
            "TE;>;",
...

    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_6

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Lvideo/like/qtd$y;

    invoke-interface {v5, v1, p2, v0}, Lvideo/like/qtd$y;->z(III)V

    goto :goto_2

    :cond_6
    iget-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {p2, p1, v3, p3}, Lsg/bigo/protox/y;->p(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;Lsg/bigo/protox/api/SendParamsWrapper;)V

    return v2
.end method

.method public final o()Lvideo/like/asa;
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->e:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

    return-object v0
.end method

.method public final p(Lvideo/like/l8l;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/l8l<",
            "TE;>;)Z"
        }
    .end annotation

    new-instance v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;

    invoke-direct {v0, p0, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/l8l;)V

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->v:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v1, p1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {p1}, Lvideo/like/u2l;->getResUri()I

    move-result p1

    invoke-virtual {v1, p1, v0}, Lsg/bigo/protox/y;->h(ILsg/bigo/protox/api/YYPushCallback;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final s(Z)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;
...
~~~

### smali_classes6/sg/bigo/live/room/x.smali
~~~smali
    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "joinCurrentMediaGroupCall timeout:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p0, Lsg/bigo/live/room/x;->z:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", tried times:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/live/room/x;->x:Lsg/bigo/live/room/RoomLogin;

    iget v1, v1, Lsg/bigo/live/room/RoomLogin;->Q:I

    invoke-static {v0, v1, p1}, Lvideo/like/kt4;->z(Ljava/lang/StringBuilder;ILjava/lang/String;)V

    iget-object p1, p0, Lsg/bigo/live/room/x;->x:Lsg/bigo/live/room/RoomLogin;

    iget v0, p1, Lsg/bigo/live/room/RoomLogin;->Q:I

    const/4 v1, 0x2

    if-ge v0, v1, :cond_2

    iget-object p1, p1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {p1}, Lvideo/like/e5b;->isConnected()Z

    move-result p1

    if-nez p1, :cond_0

    goto :goto_2

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/room/x;->x:Lsg/bigo/live/room/RoomLogin;

    iget-wide v0, p1, Lvideo/like/ydm;->z:J

    iget-wide v2, p0, Lsg/bigo/live/room/x;->z:J

    cmp-long p1, v0, v2

    if-nez p1, :cond_3

    sget-object p1, Lvideo/like/cwd;->x:Ljava/lang/String;

    const-string v0, "RoomLogin"

    invoke-virtual {v0, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "joinCurrentMediaGroupCall retry:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lsg/bigo/live/room/x;->x:Lsg/bigo/live/room/RoomLogin;

    iget v1, v1, Lsg/bigo/live/room/RoomLogin;->Q:I

    invoke-static {v0, v1, p1}, Lvideo/like/kt4;->z(Ljava/lang/StringBuilder;ILjava/lang/String;)V

    iget-object p1, p0, Lsg/bigo/live/room/x;->x:Lsg/bigo/live/room/RoomLogin;

    iget-object p1, p1, Lsg/bigo/live/room/RoomLogin;->H:Ljava/lang/Object;

...
    monitor-enter p1

...
~~~

### smali_classes6/sg/bigo/live/room/RoomLogin$z.smali
~~~smali
.class final Lsg/bigo/live/room/RoomLogin$z;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/live/room/RoomLogin;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/g8b;Ljava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/hsj;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lsg/bigo/live/room/RoomLogin;


# direct methods
.method constructor <init>(Lsg/bigo/live/room/RoomLogin;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/room/RoomLogin$z;->this$0:Lsg/bigo/live/room/RoomLogin;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public onPush(Lvideo/like/hsj;)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin$z;->this$0:Lsg/bigo/live/room/RoomLogin;

    invoke-static {v0, p1}, Lsg/bigo/live/room/RoomLogin;->c(Lsg/bigo/live/room/RoomLogin;Lvideo/like/hsj;)V

    return-void
.end method

.method public bridge synthetic onPush(Lvideo/like/k5b;)V
...
~~~

### smali_classes6/sg/bigo/live/room/RoomLogin.smali
~~~smali
.class public abstract Lsg/bigo/live/room/RoomLogin;
.super Lvideo/like/ydm;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/live/room/RoomLogin$SignalState;,
        Lsg/bigo/live/room/RoomLogin$w;,
        Lsg/bigo/live/room/RoomLogin$x;
    }
.end annotation


# instance fields
.field protected B:Landroid/content/Context;

.field protected C:Lvideo/like/vfa;

.field protected D:Lvideo/like/asa;

.field protected final E:Lvideo/like/ieb;

.field private final F:Lvideo/like/g8b;

.field protected G:Lsg/bigo/live/room/RoomLogin$SignalState;

.field final H:Ljava/lang/Object;

.field final I:Landroid/util/SparseIntArray;

.field final J:Landroid/util/SparseIntArray;

.field final K:Landroid/util/SparseIntArray;

.field private final L:Landroid/util/SparseIntArray;

.field private final M:Landroid/util/SparseIntArray;

.field private N:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Lsg/bigo/live/room/z;",
            ">;"
        }
    .end annotation
.end field

.field protected O:Z

.field protected P:Ljava/util/concurrent/ConcurrentLinkedQueue;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/ConcurrentLinkedQueue<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected Q:I

...
.field private R:Lsg/bigo/live/room/RoomLogin$w;

.field protected S:Z

.field protected T:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/g8b;Ljava/lang/String;)V
    .locals 2

    invoke-direct {p0}, Lvideo/like/ydm;-><init>()V

    sget-object v0, Lsg/bigo/live/room/RoomLogin$SignalState;->GCST_IDLE:Lsg/bigo/live/room/RoomLogin$SignalState;

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->G:Lsg/bigo/live/room/RoomLogin$SignalState;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->H:Ljava/lang/Object;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->J:Landroid/util/SparseIntArray;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->L:Landroid/util/SparseIntArray;

    new-instance v0, Landroid/util/SparseIntArray;

    invoke-direct {v0}, Landroid/util/SparseIntArray;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->M:Landroid/util/SparseIntArray;

...
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->N:Ljava/util/HashMap;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lsg/bigo/live/room/RoomLogin;->O:Z

    new-instance v1, Ljava/util/concurrent/ConcurrentLinkedQueue;

    invoke-direct {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;-><init>()V

    iput-object v1, p0, Lsg/bigo/live/room/RoomLogin;->P:Ljava/util/concurrent/ConcurrentLinkedQueue;

    iput v0, p0, Lsg/bigo/live/room/RoomLogin;->Q:I

    const/4 v1, 0x0

    iput-object v1, p0, Lsg/bigo/live/room/RoomLogin;->R:Lsg/bigo/live/room/RoomLogin$w;

    iput-boolean v0, p0, Lsg/bigo/live/room/RoomLogin;->S:Z

    iput-boolean v0, p0, Lsg/bigo/live/room/RoomLogin;->T:Z

    iput-object p1, p0, Lsg/bigo/live/room/RoomLogin;->B:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    iput-object p4, p0, Lsg/bigo/live/room/RoomLogin;->F:Lvideo/like/g8b;

    new-instance p1, Lvideo/like/ieb;

    invoke-direct {p1, p2, p3, p0, p5}, Lvideo/like/ieb;-><init>(Lvideo/like/vfa;Lvideo/like/asa;Lsg/bigo/live/room/RoomLogin;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/room/RoomLogin;->E:Lvideo/like/ieb;

    new-instance p1, Lsg/bigo/live/room/RoomLogin$z;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/RoomLogin$z;-><init>(Lsg/bigo/live/room/RoomLogin;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method private I()V
    .locals 2

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lvideo/like/ydm;->z:J

    iput-wide v0, p0, Lvideo/like/ydm;->g:J

    const/4 v0, 0x0

    iput-boolean v0, p0, Lvideo/like/ydm;->y:Z

    iput-boolean v0, p0, Lsg/bigo/live/room/RoomLogin;->O:Z

    sget-object v1, Lsg/bigo/live/room/RoomLogin$SignalState;->GCST_IDLE:Lsg/bigo/live/room/RoomLogin$SignalState;

    iput-object v1, p0, Lsg/bigo/live/room/RoomLogin;->G:Lsg/bigo/live/room/RoomLogin$SignalState;

    iput v0, p0, Lvideo/like/ydm;->h:I

    const-string v1, ""

    iput-object v1, p0, Lvideo/like/ydm;->o:Ljava/lang/String;

    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->P:Ljava/util/concurrent/ConcurrentLinkedQueue;
...

    invoke-virtual {v1}, Ljava/util/concurrent/ConcurrentLinkedQueue;->clear()V

    iput v0, p0, Lsg/bigo/live/room/RoomLogin;->Q:I

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->N:Ljava/util/HashMap;
...

    invoke-virtual {v0}, Ljava/util/HashMap;->clear()V

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->R:Lsg/bigo/live/room/RoomLogin$w;

    if-eqz v0, :cond_0

    invoke-static {}, Lvideo/like/th4;->w()Landroid/os/Handler;
...

    move-result-object v0

    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->R:Lsg/bigo/live/room/RoomLogin$w;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    const/4 v0, 0x0

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->R:Lsg/bigo/live/room/RoomLogin$w;

    :cond_0
    return-void
.end method

.method private K(JJ)V
    .locals 5

    iget-object p3, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {p3}, Lvideo/like/e5b;->g()I

    move-result p3

    const-wide v0, 0xffffffffL

    and-long/2addr v0, p1

    long-to-int p4, v0

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->H:Ljava/lang/Object;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->J:Landroid/util/SparseIntArray;

    invoke-virtual {v1, p4}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result v1

    if-ltz v1, :cond_0

    iget-object v2, p0, Lsg/bigo/live/room/RoomLogin;->J:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v2

    invoke-virtual {p0, v2}, Lsg/bigo/live/room/RoomLogin;->G(I)V

    iget-object v2, p0, Lsg/bigo/live/room/RoomLogin;->J:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->removeAt(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_0
...
    :goto_0
    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;
...

    invoke-virtual {v1, p4}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result v1

    if-ltz v1, :cond_1

    iget-object v2, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v2

    iget-object v3, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    const/16 v4, 0x4c8

    invoke-interface {v3, v4, v2}, Lvideo/like/e5b;->l(II)V

    iget-object v2, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->removeAt(I)V

    :cond_1
    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {v1, p4}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result v1

    if-ltz v1, :cond_2

    iget-object v2, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v1

    invoke-virtual {p0, v1}, Lsg/bigo/live/room/RoomLogin;->H(I)V

    :cond_2
    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {v1, p4, p3}, Landroid/util/SparseIntArray;->put(II)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p0, p3, p1, p2}, Lsg/bigo/live/room/RoomLogin;->s(IJ)V

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0
...

    throw p1
.end method

...
    iget-wide v1, p0, Lvideo/like/ydm;->z:J

    invoke-direct {v0, p0, v1, v2}, Lsg/bigo/live/room/RoomLogin$w;-><init>(Lsg/bigo/live/room/RoomLogin;J)V

    iput-object v0, p0, Lsg/bigo/live/room/RoomLogin;->R:Lsg/bigo/live/room/RoomLogin$w;

    invoke-static {}, Lvideo/like/th4;->w()Landroid/os/Handler;

    move-result-object v0

    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->R:Lsg/bigo/live/room/RoomLogin$w;

    const-wide/32 v2, 0x15f90

    invoke-virtual {v0, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    :cond_4
    :goto_4
    return-void
.end method

.method public final C(IJZ)V
    .locals 9

    new-instance v8, Lvideo/like/osj;

    invoke-direct {v8}, Lvideo/like/osj;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/e5b;->g()I

    move-result v2

    const-string v5, ""

    invoke-virtual {p0}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object v6

    const/4 v4, 0x0

    move-object v0, v8

    move v3, p1

    move v7, p4

    invoke-virtual/range {v0 .. v7}, Lvideo/like/osj;->x(Lvideo/like/vfa;IIZLjava/lang/String;Ljava/lang/String;Z)V

    iget-object p4, p0, Lsg/bigo/live/room/RoomLogin;->L:Landroid/util/SparseIntArray;

    monitor-enter p4

    :try_start_0
    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->L:Landroid/util/SparseIntArray;

    invoke-virtual {v0, p1}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result v0

    if-ltz v0, :cond_0

    monitor-exit p4

    return-void

    :catchall_0
    move-exception p1

    goto :goto_0

    :cond_0
...
    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->L:Landroid/util/SparseIntArray;

...
    iget v1, v8, Lvideo/like/osj;->z:I

    invoke-virtual {v0, p1, v1}, Landroid/util/SparseIntArray;->put(II)V

    monitor-exit p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance p4, Lsg/bigo/live/room/v;

    move-object v0, p4

    move-object v1, p0

    move v2, p1

    move-wide v3, p2

    move-object v5, v8

    invoke-direct/range {v0 .. v5}, Lsg/bigo/live/room/v;-><init>(Lsg/bigo/live/room/RoomLogin;IJLvideo/like/osj;)V

    iget-object p2, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {p2, v8, p4}, Lvideo/like/e5b;->A(Lvideo/like/k5b;Lvideo/like/t4m;)V

    const-string p2, "RoomProXLog"

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "[RoomLogin] preJoinMediaChannel uid:"

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p4, p0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    check-cast p4, Lvideo/like/pl3;

    invoke-virtual {p4}, Lvideo/like/pl3;->H()I

    move-result p4

    int-to-long v0, p4

    const-wide v2, 0xffffffffL

    and-long/2addr v0, v2

    invoke-virtual {p3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p4, ",sid:"

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    int-to-long v0, p1

    and-long/2addr v0, v2

    invoke-virtual {p3, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    iget p1, v8, Lvideo/like/osj;->z:I

    invoke-static {p1}, Lsg/bigo/live/room/RoomLogin;->i(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1, p2}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V
...

    return-void
...
.method public final F(IJLjava/lang/String;ZZ)I
    .locals 7
    .param p4    # Ljava/lang/String;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    const/4 v0, 0x1

    if-nez p5, :cond_0

    if-nez p6, :cond_0

    const-string p1, "RoomLogin"

    const-string p2, "regetMediaChannel#at least one of needAudio and need Video should be true"

    invoke-static {p1, p2}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I

    return v0

    :cond_0
    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->B:Landroid/content/Context;

    invoke-static {v1}, Lvideo/like/mnq;->t(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_5

    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z

    move-result v2

    if-nez v2, :cond_1

    goto/16 :goto_0

    :cond_1
    new-instance v2, Lvideo/like/ntj;

    invoke-direct {v2}, Lvideo/like/ntj;-><init>()V

    iget-object v3, p0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    check-cast v3, Lvideo/like/pl3;

    invoke-virtual {v3}, Lvideo/like/pl3;->y()V

    const/16 v4, 0x30

    iput v4, v2, Lvideo/like/ntj;->b:I

    invoke-virtual {v3}, Lvideo/like/pl3;->H()I

    move-result v4

    iput v4, v2, Lvideo/like/ntj;->y:I

    invoke-virtual {v3}, Lvideo/like/pl3;->H()I

    move-result v4

    iput v4, v2, Lvideo/like/ntj;->x:I

    invoke-virtual {v3}, Lvideo/like/pl3;->x()I

    move-result v4

    iput v4, v2, Lvideo/like/ntj;->w:I

    iput p1, v2, Lvideo/like/ntj;->v:I

...
    const/16 v4, 0xb0

...
    :cond_3
    iget-boolean p1, p0, Lvideo/like/ydm;->y:Z

    if-nez p1, :cond_4

    iget-boolean p1, p0, Lsg/bigo/live/room/RoomLogin;->S:Z

    if-eqz p1, :cond_4

    iget-short p1, v2, Lvideo/like/ntj;->u:S

    or-int/lit8 p1, p1, 0x8

    int-to-short p1, p1

    iput-short p1, v2, Lvideo/like/ntj;->u:S

    :cond_4
    invoke-virtual {p0}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v2, Lvideo/like/ntj;->c:Ljava/lang/String;

    iput-object p4, v2, Lvideo/like/ntj;->d:Ljava/lang/String;

    new-instance p1, Lsg/bigo/live/room/a;

    invoke-direct {p1, p0, p2, p3}, Lsg/bigo/live/room/a;-><init>(Lsg/bigo/live/room/RoomLogin;J)V

    invoke-interface {v1, v2, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    const/4 p1, 0x0

    return p1

    :cond_5
    :goto_0
    const/16 p1, 0xb

    return p1
.end method

.method public abstract G(I)V
.end method

.method public abstract H(I)V
.end method

.method public final J(J)V
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->G:Lsg/bigo/live/room/RoomLogin$SignalState;

    sget-object v1, Lsg/bigo/live/room/RoomLogin$SignalState;->GCST_IDLE:Lsg/bigo/live/room/RoomLogin$SignalState;

    if-ne v0, v1, :cond_0

    return-void

    :cond_0
    sget-object v1, Lsg/bigo/live/room/RoomLogin$SignalState;->GCST_END:Lsg/bigo/live/room/RoomLogin$SignalState;

    if-eq v0, v1, :cond_1

    iget-wide v0, p0, Lvideo/like/ydm;->z:J

    invoke-direct {p0, v0, v1, p1, p2}, Lsg/bigo/live/room/RoomLogin;->K(JJ)V

    :cond_1
    invoke-direct {p0}, Lsg/bigo/live/room/RoomLogin;->I()V

    return-void
.end method

...

    :goto_0
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_1
    :goto_1
    return-void
.end method

.method public abstract p(ZJZZZZZLjava/lang/String;IZZLjava/lang/String;ZZZILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILsg/bigo/live/room/RoomLogin$x;)I
    .param p28    # Lsg/bigo/live/room/RoomLogin$x;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
.end method

.method public final q(IJLjava/lang/String;ZZ)V
    .locals 9

    new-instance v8, Lvideo/like/osj;

    invoke-direct {v8}, Lvideo/like/osj;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v0}, Lvideo/like/e5b;->g()I

    move-result v2

    invoke-virtual {p0}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object v6

    move-object v0, v8

    move v3, p1

    move v4, p5

    move-object v5, p4

    move v7, p6

    invoke-virtual/range {v0 .. v7}, Lvideo/like/osj;->x(Lvideo/like/vfa;IIZLjava/lang/String;Ljava/lang/String;Z)V

    iput-wide p2, p0, Lvideo/like/ydm;->z:J

    iput-boolean p5, p0, Lvideo/like/ydm;->y:Z

    iget-object p4, p0, Lsg/bigo/live/room/RoomLogin;->H:Ljava/lang/Object;

    monitor-enter p4

    :try_start_0
    iget-object p5, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {p5, p1}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result p5

    if-ltz p5, :cond_0

    iget-object p6, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {p6, p5}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result p6

...
    invoke-virtual {p0, p6}, Lsg/bigo/live/room/RoomLogin;->H(I)V

...
    iget-object p6, p0, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {p6, p5}, Landroid/util/SparseIntArray;->removeAt(I)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto/16 :goto_1

    :cond_0
    :goto_0
    iget-object p5, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {p5, p1}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result p5

    if-ltz p5, :cond_1

    iget-object p6, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {p6, p5}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result p5

    iget-object p6, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    const/16 v0, 0x4c8

    invoke-interface {p6, v0, p5}, Lvideo/like/e5b;->l(II)V

    :cond_1
    iget-object p5, p0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    iget p6, v8, Lvideo/like/osj;->z:I

    invoke-virtual {p5, p1, p6}, Landroid/util/SparseIntArray;->put(II)V

    monitor-exit p4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance p4, Lsg/bigo/live/room/w;

    invoke-direct {p4, p0, p2, p3, v8}, Lsg/bigo/live/room/w;-><init>(Lsg/bigo/live/room/RoomLogin;JLvideo/like/osj;)V

    iget-object p2, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {p2, v8, p4}, Lvideo/like/e5b;->A(Lvideo/like/k5b;Lvideo/like/t4m;)V

    const-string p2, "RoomProXLog"

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "[RoomLogin] joinMediaChannel uid:"

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object p4, p0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    check-cast p4, Lvideo/like/pl3;

    invoke-virtual {p4}, Lvideo/like/pl3;->H()I

    move-result p4

    int-to-long p4, p4

    const-wide v0, 0xffffffffL

...
    and-long/2addr p4, v0

    invoke-virtual {p3, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

...
    const-string p4, ",sid:"

    invoke-virtual {p3, p4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    int-to-long p4, p1

    and-long/2addr p4, v0

    invoke-virtual {p3, p4, p5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, ",flag:"

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-short p1, v8, Lvideo/like/osj;->w:S

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
...

    const-string p1, ",appid:"
...

    invoke-static {v1, v2, v3, v0}, Lvideo/like/q44;->y(Ljava/lang/StringBuilder;JLjava/lang/String;)V

    const/4 v0, 0x1

    move-object/from16 v6, p4

    :try_start_0
    invoke-interface {v6, v0}, Lvideo/like/oqa;->c8(I)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void

    :cond_0
    move-object/from16 v6, p4

    iget-wide v1, v0, Lsg/bigo/live/room/controllers/pk/PkInfo;->mRoomId:J

    and-long/2addr v1, v11

    long-to-int v7, v1

    new-instance v4, Lvideo/like/osj;

    invoke-direct {v4}, Lvideo/like/osj;-><init>()V

    iget-object v14, v8, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    iget-object v1, v8, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v15

    const-string v18, ""

    invoke-virtual/range {p0 .. p0}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object v19

    const/16 v17, 0x0

    move-object v13, v4

    move/from16 v16, v7

    move/from16 v20, p5

    invoke-virtual/range {v13 .. v20}, Lvideo/like/osj;->x(Lvideo/like/vfa;IIZLjava/lang/String;Ljava/lang/String;Z)V

    iget-object v1, v8, Lsg/bigo/live/room/RoomLogin;->M:Landroid/util/SparseIntArray;

    monitor-enter v1

    :try_start_1
    iget-object v2, v8, Lsg/bigo/live/room/RoomLogin;->M:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v7}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result v2

    if-ltz v2, :cond_1

    monitor-exit v1

    return-void

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_1
...
    iget-object v2, v8, Lsg/bigo/live/room/RoomLogin;->M:Landroid/util/SparseIntArray;

...
    iget v3, v4, Lvideo/like/osj;->z:I

    invoke-virtual {v2, v7, v3}, Landroid/util/SparseIntArray;->put(II)V

    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    new-instance v13, Lsg/bigo/live/room/RoomLogin$y;

    move-object v1, v13

    move-object/from16 v2, p0

    move v3, v7

    move-object v14, v4

    move-wide/from16 v4, p1

    move-object/from16 v6, p4

    move v15, v7

    move-object/from16 v7, p3

    invoke-direct/range {v1 .. v7}, Lsg/bigo/live/room/RoomLogin$y;-><init>(Lsg/bigo/live/room/RoomLogin;IJLvideo/like/oqa;Lsg/bigo/live/room/controllers/pk/PkInfo;)V

    iget-object v1, v8, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v1, v14, v13}, Lvideo/like/e5b;->A(Lvideo/like/k5b;Lvideo/like/t4m;)V

    sget-object v1, Lvideo/like/cwd;->x:Ljava/lang/String;

    const-string v2, "RoomLogin"

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "[RoomLogin] joinPkRoom  uid:"

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, v8, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    check-cast v3, Lvideo/like/pl3;

    invoke-virtual {v3}, Lvideo/like/pl3;->H()I

    move-result v3

    int-to-long v3, v3

    and-long/2addr v3, v11

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v3, ", mainRoomId="

    const-string v4, ", pkRoomId="

    invoke-static {v9, v10, v3, v4, v2}, Lvideo/like/br4;->v(JLjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V

    iget-wide v3, v0, Lsg/bigo/live/room/controllers/pk/PkInfo;->mRoomId:J

    const-string v0, ", pkSid="

    invoke-static {v15, v3, v4, v0, v2}, Lvideo/like/ko4;->z(IJLjava/lang/String;Ljava/lang/StringBuilder;)V

    const-string v0, ", reqId="
...

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
...
~~~

### smali_classes6/sg/bigo/live/room/f.smali
~~~smali
.class public final Lsg/bigo/live/room/f;
.super Lsg/bigo/live/room/RoomLogin;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/g8b;Ljava/lang/String;)V
    .locals 0

    invoke-direct/range {p0 .. p5}, Lsg/bigo/live/room/RoomLogin;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/g8b;Ljava/lang/String;)V

    return-void
.end method

.method static L(I)Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, " seqId:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    int-to-long v1, p0

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final G(I)V
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[RoomLogin] removeJoinLiving seqId:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    int-to-long v1, p1

...
    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3
...

    const-string v3, "RoomProXLog"

    invoke-static {v0, v1, v2, v3}, Lvideo/like/q44;->y(Ljava/lang/StringBuilder;JLjava/lang/String;)V

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    const/16 v1, 0x483

    invoke-interface {v0, v1, p1}, Lvideo/like/e5b;->l(II)V

    const/16 v1, 0x283

    invoke-interface {v0, v1, p1}, Lvideo/like/e5b;->l(II)V

    return-void
.end method

.method public final H(I)V
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[RoomLogin] removeLeaveLiving seqId:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    int-to-long v1, p1

    const-wide v3, 0xffffffffL

    and-long/2addr v1, v3

    const-string v3, "RoomProXLog"

    invoke-static {v0, v1, v2, v3}, Lvideo/like/q44;->y(Ljava/lang/StringBuilder;JLjava/lang/String;)V

    iget-object v0, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    const/16 v1, 0x1583

    invoke-interface {v0, v1, p1}, Lvideo/like/e5b;->l(II)V

    return-void
.end method

.method public final p(ZJZZZZZLjava/lang/String;IZZLjava/lang/String;ZZZILjava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJILsg/bigo/live/room/RoomLogin$x;)I
    .locals 12
    .param p28    # Lsg/bigo/live/room/RoomLogin$x;
        .annotation build Landroidx/annotation/NonNull;
...
        .end annotation
    .end param

    move-object v1, p0
...

    move-wide v2, p2

    iget-object v0, v1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;
...

    invoke-interface {v0}, Lvideo/like/e5b;->g()I

    move-result v0

    const-wide v4, 0xffffffffL

    and-long/2addr v4, v2

    long-to-int v5, v4

    iget-object v4, v1, Lsg/bigo/live/room/RoomLogin;->H:Ljava/lang/Object;

    monitor-enter v4

    :try_start_0
    iget-object v6, v1, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {v6, v5}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result v6

    if-ltz v6, :cond_0

...
    iget-object v7, v1, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {v7, v6}, Landroid/util/SparseIntArray;->valueAt(I)I

...
    move-result v7

    invoke-virtual {p0, v7}, Lsg/bigo/live/room/f;->H(I)V

    iget-object v7, v1, Lsg/bigo/live/room/RoomLogin;->I:Landroid/util/SparseIntArray;

    invoke-virtual {v7, v6}, Landroid/util/SparseIntArray;->removeAt(I)V

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_b

    :cond_0
...
    :goto_0
    iget-object v6, v1, Lsg/bigo/live/room/RoomLogin;->J:Landroid/util/SparseIntArray;
...
    move-result-object v7

    invoke-virtual {v5, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v4, Lsg/bigo/live/room/c;

    move-object/from16 p10, v4

    move-object/from16 p11, p0

    move-object/from16 p12, v6

    move-object/from16 p13, p9

    move-wide/from16 p14, p2

    move/from16 p16, v0

    move-object/from16 p17, p28

    invoke-direct/range {p10 .. p17}, Lsg/bigo/live/room/c;-><init>(Lsg/bigo/live/room/f;Lvideo/like/fej;Ljava/lang/String;JILsg/bigo/live/room/RoomLogin$x;)V

    if-eqz p1, :cond_11

    iget-object v2, v1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v2, v6, v4}, Lvideo/like/e5b;->A(Lvideo/like/k5b;Lvideo/like/t4m;)V

    goto/16 :goto_a

    :cond_11
    iget-object v2, v1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v2, v6, v4}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    goto :goto_a

    :cond_12
    new-instance v6, Lvideo/like/p9j;

    invoke-direct {v6}, Lvideo/like/p9j;-><init>()V

    iget-object v7, v1, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    check-cast v7, Lvideo/like/pl3;

    invoke-virtual {v7}, Lvideo/like/pl3;->y()V

    iput v4, v6, Lvideo/like/p9j;->z:I

    iput v0, v6, Lvideo/like/p9j;->y:I

    iput-wide v2, v6, Lvideo/like/p9j;->x:J

    iput-byte v5, v6, Lvideo/like/p9j;->w:B

    const/16 v4, 0xa

    iput v4, v6, Lvideo/like/p9j;->v:I

    move-object/from16 v4, p9

    iput-object v4, v6, Lvideo/like/p9j;->u:Ljava/lang/String;

    move/from16 v5, p17

    iput v5, v6, Lvideo/like/p9j;->b:I

    invoke-static/range {p18 .. p18}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z
...

    move-result v5
...

    if-nez v5, :cond_13

    iget-object v5, v6, Lvideo/like/p9j;->c:Ljava/util/HashMap;

...
    const-string v7, "mode_code"

...

    iget-object v5, v6, Lvideo/like/p9j;->c:Ljava/util/HashMap;

    const-string v7, "extra_info"

    move-object/from16 v8, p22

    invoke-virtual {v5, v7, v8}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_14
    const-string v5, "RoomProXLog"

    new-instance v7, Ljava/lang/StringBuilder;

    const-string v8, "[RoomLogin] joinLiving audience ==> "

    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6}, Lvideo/like/p9j;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-static {v5, v7}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v5, v1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    new-instance v7, Lsg/bigo/live/room/d;

    move-object/from16 p10, v7

    move-object/from16 p11, p0

    move-object/from16 p12, p9

    move-wide/from16 p13, p2

    move/from16 p15, v0

    move-object/from16 p16, p28

    invoke-direct/range {p10 .. p16}, Lsg/bigo/live/room/d;-><init>(Lsg/bigo/live/room/f;Ljava/lang/String;JILsg/bigo/live/room/RoomLogin$x;)V

    invoke-interface {v5, v6, v7}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    :goto_a
    return v0

    :goto_b
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public final s(IJ)V
    .locals 3

    new-instance v0, Lvideo/like/raj;

    invoke-direct {v0}, Lvideo/like/raj;-><init>()V

    iput p1, v0, Lvideo/like/raj;->z:I

    iput-wide p2, v0, Lvideo/like/raj;->y:J

    new-instance v1, Ljava/lang/StringBuilder;

...
    const-string v2, "[RoomLogin] leaveLiving ==> "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lvideo/like/raj;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "RoomProXLog"

    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

...
    iget-object v1, p0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    new-instance v2, Lsg/bigo/live/room/e;

    invoke-direct {v2, p0, p2, p3, p1}, Lsg/bigo/live/room/e;-><init>(Lsg/bigo/live/room/f;JI)V

    invoke-interface {v1, v0, v2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method
...
...
~~~

### smali_classes6/sg/bigo/live/room/g.smali
~~~smali
.class public final Lsg/bigo/live/room/g;
.super Lvideo/like/h8b$z;

# interfaces
.implements Lvideo/like/dsa;


# static fields
.field public static final synthetic u:I


# instance fields
.field private v:Lvideo/like/qdm;

.field private w:Lsg/bigo/live/room/f;

.field private x:Lvideo/like/uem;

.field private y:Lvideo/like/asa;

.field private z:Lvideo/like/vfa;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Ljava/lang/String;)V
    .locals 9

    invoke-direct {p0}, Lvideo/like/h8b$z;-><init>()V

    new-instance v0, Lsg/bigo/live/room/g$z;

    invoke-direct {v0, p0}, Lsg/bigo/live/room/g$z;-><init>(Lsg/bigo/live/room/g;)V

    new-instance v1, Lsg/bigo/live/room/g$y;

    invoke-direct {v1, p0}, Lsg/bigo/live/room/g$y;-><init>(Lsg/bigo/live/room/g;)V

    iput-object p2, p0, Lsg/bigo/live/room/g;->z:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    new-instance v6, Lvideo/like/uem;

    invoke-direct {v6}, Lvideo/like/uem;-><init>()V

    iput-object v6, p0, Lsg/bigo/live/room/g;->x:Lvideo/like/uem;

    new-instance v8, Lsg/bigo/live/room/f;

    move-object v2, v8

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v7, p4

    invoke-direct/range {v2 .. v7}, Lsg/bigo/live/room/f;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/g8b;Ljava/lang/String;)V

    iput-object v8, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

...
    new-instance p4, Lvideo/like/qdm;

    invoke-direct {p4, p1, p2, p3}, Lvideo/like/qdm;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;)V

    iput-object p4, p0, Lsg/bigo/live/room/g;->v:Lvideo/like/qdm;

...
    invoke-interface {p3, p0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V

    invoke-interface {p3, v0}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    invoke-interface {p3, v1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method static v(Lsg/bigo/live/room/g;)Z
    .locals 0

    iget-object p0, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    invoke-interface {p0}, Lvideo/like/e5b;->isConnected()Z
...

    move-result p0

    return p0
.end method

.method static x(Lsg/bigo/live/room/g;Lvideo/like/xpj;)V
    .locals 6

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "handleUserForceFinish:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-wide v1, p1, Lvideo/like/xpj;->y:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;
...

    const-string v1, ","

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, p1, Lvideo/like/xpj;->z:I
...

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
...

    iget v1, p1, Lvideo/like/xpj;->w:I
...

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;
...

    const-string v1, ",strOther="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p1, Lvideo/like/xpj;->b:Ljava/util/HashMap;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;
...

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
...
    :try_start_0
    iget-object v0, p0, Lsg/bigo/live/room/g;->x:Lvideo/like/uem;

    iget-wide v3, p1, Lvideo/like/xpj;->y:J

    iget-short v5, p1, Lvideo/like/xpj;->v:S

    invoke-virtual {v0, v5, v3, v4, v1}, Lvideo/like/uem;->we(IJLjava/util/HashMap;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    new-instance v0, Lvideo/like/ypj;

    invoke-direct {v0}, Lvideo/like/ypj;-><init>()V

    iget-wide v3, p1, Lvideo/like/xpj;->y:J

    iput-wide v3, v0, Lvideo/like/ypj;->y:J

    invoke-virtual {v2}, Lvideo/like/pl3;->H()I

    move-result p1

    iput p1, v0, Lvideo/like/ypj;->z:I

    const/16 p1, 0xc8

    iput p1, v0, Lvideo/like/ypj;->x:I

    iget-object p0, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    invoke-interface {p0, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    :goto_0
    return-void
.end method

.method static y(Lsg/bigo/live/room/g;Lvideo/like/vej;)V
    .locals 7

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    :try_start_0
    iget-object v0, p0, Lsg/bigo/live/room/g;->x:Lvideo/like/uem;

    iget-wide v3, p1, Lvideo/like/vej;->z:J

    iget v1, p1, Lvideo/like/vej;->y:I

    iget-byte v2, p1, Lvideo/like/vej;->w:B

    iget-wide v5, p1, Lvideo/like/vej;->x:J

    invoke-virtual/range {v0 .. v6}, Lvideo/like/uem;->nd(IBJJ)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method


# virtual methods
.method public final Aa(Z)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    iput-boolean p1, v0, Lsg/bigo/live/room/RoomLogin;->T:Z

    return-void
.end method

.method public final Bg(I)V
...
    .locals 1

...
    new-instance v0, Lvideo/like/dij;

    invoke-direct {v0}, Lvideo/like/dij;-><init>()V

    iput-wide p1, v0, Lvideo/like/dij;->y:J

    iget-object p1, p0, Lsg/bigo/live/room/g;->z:Lvideo/like/vfa;

    check-cast p1, Lvideo/like/pl3;

    invoke-virtual {p1}, Lvideo/like/pl3;->H()I

    move-result p2

    iput p2, v0, Lvideo/like/dij;->z:I

    iput p3, v0, Lvideo/like/dij;->x:I

    iput p4, v0, Lvideo/like/dij;->w:I

    invoke-virtual {p1}, Lvideo/like/pl3;->y()V

    const/16 p1, 0x30

    iput p1, v0, Lvideo/like/dij;->u:I

    new-instance p1, Lsg/bigo/live/room/g$x;

    invoke-direct {p1, p0, p5}, Lsg/bigo/live/room/g$x;-><init>(Lsg/bigo/live/room/g;Lvideo/like/h6b;)V

    iget-object p2, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final Gb(JILvideo/like/q7b;)V
    .locals 4

    iget-object p3, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    invoke-virtual {p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    if-nez p4, :cond_0

    goto :goto_0

    :cond_0
    :try_start_0
    invoke-virtual {p3}, Lsg/bigo/live/room/RoomLogin;->n()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-wide v0, p3, Lvideo/like/ydm;->z:J

    const-wide/16 v2, 0x0

    cmp-long p3, v0, v2

    if-eqz p3, :cond_1

    cmp-long p3, p1, v0

    if-nez p3, :cond_1

    invoke-interface {p4}, Lvideo/like/q7b;->w()V

    goto :goto_0

    :cond_1
    const/4 p1, 0x1

...
    invoke-interface {p4, p1}, Lvideo/like/q7b;->onOpFailed(I)V
    :try_end_0
...
    invoke-virtual {p5, p4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z

    :cond_2
    iget-boolean p4, v1, Lvideo/like/ydm;->y:Z

    if-nez p4, :cond_3

    iget-boolean p4, v1, Lsg/bigo/live/room/RoomLogin;->S:Z

    if-eqz p4, :cond_3

    iget-short p4, v7, Lvideo/like/ntj;->u:S

    or-int/lit8 p4, p4, 0x8

    int-to-short p4, p4

    iput-short p4, v7, Lvideo/like/ntj;->u:S

    :cond_3
    invoke-virtual {v1}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object p4

    iput-object p4, v7, Lvideo/like/ntj;->c:Ljava/lang/String;

    const-string p4, ""

    iput-object p4, v7, Lvideo/like/ntj;->d:Ljava/lang/String;

    iget-object p4, v1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    new-instance p5, Lsg/bigo/live/room/u;

    move-object v0, p5

    move-object v2, p6

    move-wide v3, p1

    move v5, p3

    invoke-direct/range {v0 .. v5}, Lsg/bigo/live/room/u;-><init>(Lsg/bigo/live/room/RoomLogin;Lvideo/like/oqa;JI)V

    invoke-interface {p4, v7, p5}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    :catch_0
    :goto_0
    return-void
.end method

.method public final L4(IJLjava/lang/String;ZZ)I
    .locals 7

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    move v1, p1

    move-wide v2, p2

    move-object v4, p4

    move v5, p5

    move v6, p6

    invoke-virtual/range {v0 .. v6}, Lsg/bigo/live/room/RoomLogin;->F(IJLjava/lang/String;ZZ)I

    move-result p1

    return p1
.end method

.method public final Ra(JLjava/lang/String;ZZ)V
    .locals 9
...

    const-wide v0, 0xffffffffL

    and-long/2addr v0, p1

    long-to-int v3, v0

    iget-object v2, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    move-wide v4, p1

    move-object v6, p3

    move v7, p4
...

.method public final T6(IJ)V
    .locals 2

    new-instance v0, Lvideo/like/cjj;

    invoke-direct {v0}, Lvideo/like/cjj;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/room/g;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/cjj;->y:I

    iput-wide p2, v0, Lvideo/like/cjj;->x:J

    iget-object p2, v0, Lvideo/like/cjj;->w:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    const-string p3, "blackscreen"

    invoke-virtual {p2, p3, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    invoke-interface {p1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    return-void
.end method

.method public final T9([I)V
    .locals 5

    new-instance v0, Ljava/util/ArrayList;

    array-length v1, p1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    array-length v1, p1

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    aget v3, p1, v2

    const/4 v4, 0x1

    invoke-static {v3, v0, v2, v4}, Lvideo/like/tx7;->y(ILjava/util/ArrayList;II)I

    move-result v2

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v1, Lvideo/like/gsj;

    invoke-direct {v1}, Lvideo/like/gsj;-><init>()V

    iget-object v2, p1, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v2}, Lvideo/like/e5b;->g()I
...

    move-result v3
...

    iput v3, v1, Lvideo/like/gsj;->z:I

    iget-object v3, p1, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    check-cast v3, Lvideo/like/pl3;

    invoke-virtual {v3}, Lvideo/like/pl3;->H()I

    move-result v4

    iput v4, v1, Lvideo/like/gsj;->y:I

    const/16 v4, 0xb3

    int-to-short v4, v4

    iput-short v4, v1, Lvideo/like/gsj;->x:S

    invoke-virtual {v3}, Lvideo/like/pl3;->x()I

    move-result v4

    iput v4, v1, Lvideo/like/gsj;->w:I

    invoke-virtual {v3}, Lvideo/like/pl3;->y()V

    const/16 v3, 0x30

    iput v3, v1, Lvideo/like/gsj;->u:I

    iput-object v0, v1, Lvideo/like/gsj;->b:Ljava/util/ArrayList;

    invoke-virtual {p1}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object p1

    iput-object p1, v1, Lvideo/like/gsj;->c:Ljava/lang/String;

    invoke-interface {v2, v1}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z
...

    return-void
...
.end method

.method public final U7(ZJLjava/util/Map;Lvideo/like/iea;)V
    .locals 2

    new-instance p1, Lvideo/like/jli;

    invoke-direct {p1}, Lvideo/like/jli;-><init>()V

    iget-object v0, p0, Lsg/bigo/live/room/g;->z:Lvideo/like/vfa;

    check-cast v0, Lvideo/like/pl3;

    invoke-virtual {v0}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, p1, Lvideo/like/jli;->z:I

    iput-wide p2, p1, Lvideo/like/jli;->x:J

    invoke-virtual {v0}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, p1, Lvideo/like/jli;->w:I

    invoke-static {}, Lvideo/like/dwd;->w()Lvideo/like/n6n;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lm/x/common/utils/Utils;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p1, Lvideo/like/jli;->v:Ljava/lang/String;
...

    const/4 v0, 0x4

    iput v0, p1, Lvideo/like/jli;->b:I

    if-eqz p4, :cond_0

    invoke-interface {p4}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p1, Lvideo/like/jli;->c:Ljava/util/HashMap;

    invoke-virtual {v0, p4}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V

    :cond_0
    iget-object p4, p1, Lvideo/like/jli;->c:Ljava/util/HashMap;

    const-string v0, "1"

    const-string v1, "protoVersion"

    invoke-virtual {p4, v1, v0}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance p4, Lsg/bigo/live/room/h;

    invoke-direct {p4, p0, p5, p1}, Lsg/bigo/live/room/h;-><init>(Lsg/bigo/live/room/g;Lvideo/like/iea;Lvideo/like/jli;)V

    iget-object p5, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    invoke-interface {p5, p1, p4}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance p4, Ljava/lang/StringBuilder;

    const-string v0, "checkCanLive:"

    invoke-direct {p4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p4, p2, p3}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p2, ",seq:"

    invoke-virtual {p4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget p1, p1, Lvideo/like/jli;->y:I

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p1, ",isAlpha:"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/4 p1, 0x0

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p1, ",isLinkdConnected"

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {p5}, Lvideo/like/e5b;->isConnected()Z

    move-result p1

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "RoomProXLog"

    invoke-static {p2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
...

    return-void
...
.end method

.method public final a(Lvideo/like/xla;)V
    .locals 4

    new-instance v0, Lvideo/like/jti;

    invoke-direct {v0}, Lvideo/like/jti;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/room/g;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/jti;->z:I

    const/4 v1, 0x2

    iput v1, v0, Lvideo/like/jti;->x:I

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    iput v1, v0, Lvideo/like/jti;->w:I

    const/16 v1, 0x8d
...
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/jti;->b:Ljava/lang/String;

    invoke-static {}, Lvideo/like/sph;->v()I

    move-result v1

    iput v1, v0, Lvideo/like/jti;->c:I

    new-instance v1, Lvideo/like/n1l$z;

    invoke-direct {v1}, Lvideo/like/n1l$z;-><init>()V

    invoke-static {v2}, Lvideo/like/bds;->z(Z)I

    move-result v3

    invoke-virtual {v1, v3}, Lvideo/like/n1l$z;->e(I)V

    invoke-virtual {v1, v2}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    new-instance v2, Lsg/bigo/live/room/g$w;

    invoke-direct {v2, p0, p1}, Lsg/bigo/live/room/g$w;-><init>(Lsg/bigo/live/room/g;Lvideo/like/xla;)V

    iget-object p1, p0, Lsg/bigo/live/room/g;->y:Lvideo/like/asa;

    invoke-interface {p1, v0, v2, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final d5()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    return-void
.end method

.method public final e()Z
    .locals 2

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    invoke-virtual {v0}, Lsg/bigo/live/room/RoomLogin;->n()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-boolean v0, v0, Lvideo/like/ydm;->w:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
...
.end method

...
    :cond_0
    return-void
.end method

.method public final lc(IJ)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    invoke-virtual {v0, p1, p2, p3}, Lsg/bigo/live/room/RoomLogin;->E(IJ)V

    return-void
.end method

.method public final nb()V
    .locals 11

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    new-instance v9, Lvideo/like/osj;

    invoke-direct {v9}, Lvideo/like/osj;-><init>()V

    iget-object v10, v0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    invoke-interface {v10}, Lvideo/like/e5b;->g()I

    move-result v3

    iget-wide v1, v0, Lvideo/like/ydm;->z:J

    const-wide v4, 0xffffffffL

    and-long/2addr v1, v4

    long-to-int v4, v1

    invoke-virtual {v0}, Lsg/bigo/live/room/RoomLogin;->f()Ljava/lang/String;

    move-result-object v7

    iget-object v2, v0, Lsg/bigo/live/room/RoomLogin;->C:Lvideo/like/vfa;

    const/4 v5, 0x0

    const/4 v8, 0x1

    const-string v6, ""

    move-object v1, v9

    invoke-virtual/range {v1 .. v8}, Lvideo/like/osj;->x(Lvideo/like/vfa;IIZLjava/lang/String;Ljava/lang/String;Z)V

    new-instance v1, Lsg/bigo/live/room/b;

    invoke-direct {v1, v0, v9}, Lsg/bigo/live/room/b;-><init>(Lsg/bigo/live/room/RoomLogin;Lvideo/like/osj;)V

    invoke-interface {v10, v9, v1}, Lvideo/like/e5b;->A(Lvideo/like/k5b;Lvideo/like/t4m;)V

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[RoomSessionImpl]fetchMediaDirector[uid= "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, v9, Lvideo/like/osj;->y:I

    invoke-static {v1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;
...

    move-result-object v1
...

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "], req:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "RoomProXLog"

    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public final oh(Z)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    iput-boolean p1, v0, Lsg/bigo/live/room/RoomLogin;->S:Z

    return-void
.end method

.method public final onLinkdConnCookieChanged(I[B)V
    .locals 0
...

    invoke-virtual {v0, v2}, Lsg/bigo/live/room/f;->G(I)V

    iget-object v2, v0, Lsg/bigo/live/room/RoomLogin;->J:Landroid/util/SparseIntArray;

    invoke-virtual {v2, v1}, Landroid/util/SparseIntArray;->removeAt(I)V

    goto :goto_0

    :catchall_0
    move-exception p2

    goto :goto_1

    :cond_0
    :goto_0
    iget-object v1, v0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {v1, p2}, Landroid/util/SparseIntArray;->indexOfKey(I)I

    move-result p2

    if-ltz p2, :cond_1

    iget-object v1, v0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {v1, p2}, Landroid/util/SparseIntArray;->valueAt(I)I

    move-result v1

    iget-object v2, v0, Lsg/bigo/live/room/RoomLogin;->D:Lvideo/like/asa;

    const/16 v3, 0x4c8

    invoke-interface {v2, v3, v1}, Lvideo/like/e5b;->l(II)V

    iget-object v0, v0, Lsg/bigo/live/room/RoomLogin;->K:Landroid/util/SparseIntArray;

    invoke-virtual {v0, p2}, Landroid/util/SparseIntArray;->removeAt(I)V

    :cond_1
    monitor-exit p1

    return-void

    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p2
.end method

.method public final v8(Lsg/bigo/live/room/ipc/RoomLoginInfo;)V
    .locals 33

    move-object/from16 v0, p1

    iget-boolean v1, v0, Lsg/bigo/live/room/ipc/RoomLoginInfo;->isRelogin:Z

    move-object/from16 v2, p0

    iget-object v4, v2, Lsg/bigo/live/room/g;->w:Lsg/bigo/live/room/f;

    if-nez v1, :cond_2

    iget-wide v5, v0, Lsg/bigo/live/room/ipc/RoomLoginInfo;->roomId:J

    invoke-virtual {v4, v5, v6}, Lsg/bigo/live/room/RoomLogin;->J(J)V

    iget-boolean v1, v0, Lsg/bigo/live/room/ipc/RoomLoginInfo;->isDeprecated:Z

    if-nez v1, :cond_0

    iget-boolean v1, v0, Lsg/bigo/live/room/ipc/RoomLoginInfo;->isRoomOwner:Z
...

    iput-boolean v1, v4, Lvideo/like/ydm;->y:Z

    iget v3, v0, Lsg/bigo/live/room/ipc/RoomLoginInfo;->extraAttr:I
...
~~~

### smali_classes6/sg/bigo/live/room/controllers/micconnect/b1.smali
~~~smali
.class public final Lsg/bigo/live/room/controllers/micconnect/b1;
.super Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/u5m;Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/mya;I)V
    .locals 0

    invoke-direct/range {p0 .. p7}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/u5m;Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/mya;I)V

    return-void
.end method


# virtual methods
.method public final v(Lvideo/like/gpg;)V
    .locals 21

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-super/range {p0 .. p1}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v(Lvideo/like/gpg;)V

    iget-byte v2, v1, Lvideo/like/gpg;->y:B

    const/4 v3, 0x4

    iget v10, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    iget-object v11, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    iget-object v12, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    if-eq v2, v3, :cond_10

    const/4 v3, 0x3

    if-ne v2, v3, :cond_0

    goto/16 :goto_9

    :cond_0
    const/4 v3, 0x2

    const/4 v4, 0x1

    if-eq v2, v4, :cond_1

    if-ne v2, v3, :cond_11
...

    :cond_1
    const/16 v2, 0x8
...
    iget p2, v0, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->micUid:I

    if-ne p1, p2, :cond_7

    goto :goto_3

    :cond_7
    :goto_4
    iput p2, v1, Lvideo/like/pcj;->v:I

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    sget-object p2, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_INVITING:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    if-ne p1, p2, :cond_8

    goto :goto_5

    :cond_8
    iget-short v2, v0, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    :goto_5
    iput-short v2, v1, Lvideo/like/pcj;->u:S

    iput-byte p3, v1, Lvideo/like/pcj;->b:B

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/b1$z;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/b1$z;-><init>(Lsg/bigo/live/room/controllers/micconnect/b1;)V

    iget-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    invoke-interface {p2, v1, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method protected final x(Lvideo/like/kcj;)Lvideo/like/lcj;
    .locals 3

    new-instance v0, Lvideo/like/lcj;

    invoke-direct {v0}, Lvideo/like/lcj;-><init>()V

    iget v1, p1, Lvideo/like/kcj;->y:I

    iput v1, v0, Lvideo/like/lcj;->y:I

    iget-byte v1, p1, Lvideo/like/kcj;->u:B

    iput-byte v1, v0, Lvideo/like/lcj;->u:B

    iget-wide v1, p1, Lvideo/like/kcj;->x:J

    iput-wide v1, v0, Lvideo/like/lcj;->x:J

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->z:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->H()I

    move-result v1

    iput v1, v0, Lvideo/like/lcj;->w:I

    iget v1, p1, Lvideo/like/kcj;->v:I

    iput v1, v0, Lvideo/like/lcj;->v:I

    iget-short p1, p1, Lvideo/like/kcj;->b:S

    iput-short p1, v0, Lvideo/like/lcj;->b:S

    return-object v0
...
.end method
...
~~~

### smali_classes6/sg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl.smali
~~~smali

# instance fields
.field protected final a:I

.field protected final b:I

.field protected final c:I

.field protected final d:Z

.field protected e:Lvideo/like/lcj;

.field protected f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

.field protected g:Lvideo/like/eqa;

.field protected h:Lvideo/like/eqa;

.field protected i:I

.field protected j:I

.field protected final u:Lsg/bigo/live/room/controllers/micconnect/t0;

.field protected final v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

.field protected final w:Lvideo/like/mya;

.field protected final x:Lvideo/like/u5m;

.field protected final y:Lvideo/like/e5b;

.field protected final z:Lvideo/like/vfa;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/u5m;Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/mya;I)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object p1, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_IDLE:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iput-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->z:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    iput-object p4, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->x:Lvideo/like/u5m;

    iput-object p5, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    iput-object p6, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->w:Lvideo/like/mya;

    iput p7, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    invoke-direct {p1}, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    invoke-virtual {p5}, Lsg/bigo/live/room/controllers/micconnect/t0;->i5()Lsg/bigo/live/room/SessionState;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p1}, Lsg/bigo/live/room/SessionState;->ownerUid()I

    move-result p3

    iput p3, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->b:I

...
    invoke-virtual {p1}, Lsg/bigo/live/room/SessionState;->isMyRoom()Z

    move-result p1

    iput-boolean p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->d:Z

...
    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    iput p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->b:I

    iput-boolean p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->d:Z

    :goto_0
    check-cast p2, Lvideo/like/pl3;
...

    :cond_1
    return-void
.end method


# virtual methods
.method protected final a(BLvideo/like/ava$z;)V
    .locals 4

    new-instance v0, Lvideo/like/vcj;

    invoke-direct {v0}, Lvideo/like/vcj;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iget-wide v2, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mRoomId:J

    iput-wide v2, v0, Lvideo/like/vcj;->y:J

    iget v1, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->micUid:I

    iput v1, v0, Lvideo/like/vcj;->x:I

    iput-byte p1, v0, Lvideo/like/vcj;->w:B

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/u;

    invoke-direct {p1, p0, p2}, Lsg/bigo/live/room/controllers/micconnect/u;-><init>(Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;Lvideo/like/ava;)V

    iget-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    return-void
.end method

.method public final u(IJLjava/util/HashMap;)V
    .locals 2

    sget-object v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_IDLE:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iput-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iget-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->x:Lvideo/like/u5m;

    iget v1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->j:I

    invoke-virtual {v0, v1}, Lvideo/like/u5m;->w(I)V

    new-instance v0, Lvideo/like/ncj;

    invoke-direct {v0}, Lvideo/like/ncj;-><init>()V

    iget v1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    iput v1, v0, Lvideo/like/ncj;->y:I

    iput-wide p2, v0, Lvideo/like/ncj;->x:J

    iput p1, v0, Lvideo/like/ncj;->w:I

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->z:Lvideo/like/vfa;

    check-cast p1, Lvideo/like/pl3;

    invoke-virtual {p1}, Lvideo/like/pl3;->H()I

    move-result p1

    iput p1, v0, Lvideo/like/ncj;->v:I

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->e:Lvideo/like/lcj;

    iget-byte p1, p1, Lvideo/like/lcj;->u:B
...

    iput-byte p1, v0, Lvideo/like/ncj;->u:B
...

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iget-short p1, p1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    iput-short p1, v0, Lvideo/like/ncj;->b:S

    const/4 p1, 0x1

    iput-byte p1, v0, Lvideo/like/ncj;->c:B

    invoke-static {v0, p4}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y(Lvideo/like/ncj;Ljava/util/HashMap;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/v;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/v;-><init>(Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;)V

    iget-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    const/4 p2, 0x6

    invoke-virtual {p1, v1, p2}, Lsg/bigo/live/room/controllers/micconnect/t0;->O(II)V

    const/16 p2, 0xc

    invoke-virtual {p1, v1, p2}, Lsg/bigo/live/room/controllers/micconnect/t0;->Ed(II)V

    return-void
.end method

.method public v(Lvideo/like/gpg;)V
    .locals 1
    .annotation build Landroidx/annotation/CallSuper;
    .end annotation

    iget-byte p1, p1, Lvideo/like/gpg;->y:B

    const/4 v0, 0x1

    if-eq p1, v0, :cond_0

    const/4 v0, 0x2

    if-ne p1, v0, :cond_1

    :cond_0
    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    sget-object v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_ALERTING:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->x:Lvideo/like/u5m;

    iget v0, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->i:I

    invoke-virtual {p1, v0}, Lvideo/like/u5m;->w(I)V

...
    :cond_1
    return-void
...
    check-cast p1, Lvideo/like/pl3;

    invoke-virtual {p1}, Lvideo/like/pl3;->H()I

    move-result p1

    iput p1, p6, Lvideo/like/ncj;->v:I

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->e:Lvideo/like/lcj;

    iget-byte p1, p1, Lvideo/like/lcj;->u:B

    iput-byte p1, p6, Lvideo/like/ncj;->u:B

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iget-short p1, p1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    iput-short p1, p6, Lvideo/like/ncj;->b:S

    iput-byte v0, p6, Lvideo/like/ncj;->c:B

    iput-byte p4, p6, Lvideo/like/ncj;->d:B

    invoke-static {p6, p5}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y(Lvideo/like/ncj;Ljava/util/HashMap;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/w;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/w;-><init>(Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;)V

    iget-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    invoke-interface {p2, p6, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    const/4 p1, 0x6

    iget-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    invoke-virtual {p2, v1, p1}, Lsg/bigo/live/room/controllers/micconnect/t0;->O(II)V

    return-void
.end method
...
...
~~~

### smali_classes6/sg/bigo/live/room/controllers/micconnect/t0.smali
~~~smali

.field private f:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Short;",
            "Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;",
            ">;"
        }
    .end annotation
.end field

.field private g:Ljava/util/concurrent/atomic/AtomicLong;

.field private h:I

.field private i:B

.field private j:I

.field private k:J

.field private l:I

.field private u:Lvideo/like/mya;

.field private v:Lsg/bigo/live/room/g;

.field private w:Lvideo/like/u5m;

.field private x:Lvideo/like/e5b;

.field private y:Lvideo/like/vfa;

.field private z:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x2

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0xa

    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    long-to-int v1, v0

    sput v1, Lsg/bigo/live/room/controllers/micconnect/t0;->m:I

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    sput-object v0, Lsg/bigo/live/room/controllers/micconnect/t0;->n:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lsg/bigo/live/room/g;)V
    .locals 3

...
    invoke-direct {p0}, Lsg/bigo/live/room/controllers/micconnect/b$z;-><init>()V

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->c:Ljava/util/HashMap;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->d:Ljava/util/HashMap;

    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    const-wide/16 v1, 0x0

    invoke-direct {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicLong;-><init>(J)V

    iput-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->g:Ljava/util/concurrent/atomic/AtomicLong;

    const/4 v0, 0x1

    iput-byte v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->i:B

    iput v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->j:I

    iput-wide v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->k:J

    const/4 v0, 0x0

    iput v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->l:I

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->z:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->y:Lvideo/like/vfa;

    iput-object p3, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    iput-object p4, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->v:Lsg/bigo/live/room/g;

...
    invoke-virtual {p4}, Lsg/bigo/live/room/g;->i()V

    new-instance p1, Lvideo/like/u5m;

    invoke-static {}, Lvideo/like/th4;->w()Landroid/os/Handler;

    move-result-object p2

    invoke-direct {p1, p3, p2}, Lvideo/like/u5m;-><init>(Lvideo/like/e5b;Landroid/os/Handler;)V

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->w:Lvideo/like/u5m;

    new-instance p1, Lvideo/like/mya;

    invoke-direct {p1}, Lvideo/like/mya;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->u:Lvideo/like/mya;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->f:Ljava/util/HashMap;

    new-instance p1, Lvideo/like/gd6;

    invoke-direct {p1}, Lvideo/like/gd6;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->b:Lvideo/like/gd6;

    const/16 p2, 0x18c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V

    const/16 p2, 0x38c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V

    const/16 p2, 0x58c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V
...

    const/16 p2, 0x78c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V

    const/16 p2, 0x98c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V

    const/16 p2, 0x88c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V
...

    const/16 p2, 0x138c

    invoke-virtual {p1, p2}, Lvideo/like/gd6;->z(I)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/u0;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/u0;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/v0;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/v0;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/w0;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/w0;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/x0;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/x0;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/y0;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/y0;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/z0;

    invoke-direct {p1, p0}, Lsg/bigo/live/room/controllers/micconnect/z0;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;)V

    invoke-interface {p3, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method

.method private B(I)Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->f:Ljava/util/HashMap;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->f:Ljava/util/HashMap;

...
    invoke-virtual {v1}, Ljava/util/HashMap;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

...
    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2
...

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2
...

    check-cast v2, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;

    iget v3, v2, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    if-ne p1, v3, :cond_0
...

    monitor-exit v0

    return-object v2

    :catchall_0
...

    iget-byte v1, p1, Lvideo/like/jcj;->u:B

    iput-byte v1, v0, Lvideo/like/kcj;->u:B

    iget-short v1, p1, Lvideo/like/jcj;->b:S

    iput-short v1, v0, Lvideo/like/kcj;->b:S

    iget-wide v1, p1, Lvideo/like/jcj;->c:J

    iput-wide v1, v0, Lvideo/like/kcj;->d:J

    iput-byte p3, v0, Lvideo/like/kcj;->c:B

    if-eqz p2, :cond_4

    invoke-virtual {p2}, Ljava/util/HashMap;->isEmpty()Z

    move-result p3

    if-nez p3, :cond_4

    iput-object p2, v0, Lvideo/like/kcj;->f:Ljava/util/HashMap;

    :cond_4
    iget-byte p1, p1, Lvideo/like/jcj;->d:B

    iput-byte p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->i:B

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {p1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    return-void
.end method

.method private Q(JLsg/bigo/live/room/SessionState;Ljava/util/HashMap;)V
    .locals 8

    if-eqz p3, :cond_7

    invoke-virtual {p3}, Lsg/bigo/live/room/SessionState;->getMultiRoomType()I

    move-result v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-wide v2, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->k:J

    const-wide/16 v4, 0x0

    cmp-long v0, v2, v4

    if-eqz v0, :cond_1

    cmp-long v0, v2, p1

    if-eqz v0, :cond_2

    :cond_1
    invoke-virtual {p3}, Lsg/bigo/live/room/SessionState;->ownerUid()I

    move-result v0

    iput v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->l:I

    iput-wide p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->k:J

    :cond_2
...
    invoke-virtual {p3}, Lsg/bigo/live/room/SessionState;->isMultiLive()Z

...

    move-result-object p3

    invoke-direct {v1, p4, p5, p3}, Lsg/bigo/live/room/data/MediaSrcInfo;-><init>(J[I)V

    invoke-virtual {v0, p1, p2, v1}, Lvideo/like/mya;->Qd(JLsg/bigo/live/room/data/MediaSrcInfo;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_3
    :goto_1
    return-void
.end method

.method static a(Lsg/bigo/live/room/controllers/micconnect/t0;)V
    .locals 2

    iget v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->h:I

    if-eqz v0, :cond_0

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->w:Lvideo/like/u5m;

    invoke-virtual {v1, v0}, Lvideo/like/u5m;->w(I)V

    const/4 v0, 0x0

    iput v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->h:I

    iget-object p0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    const/16 v1, 0x108c

    invoke-interface {p0, v1, v0}, Lvideo/like/e5b;->l(II)V

    :cond_0
    return-void
.end method

.method static b(Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/jcj;)V
    .locals 8

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    iget-wide v0, p1, Lvideo/like/jcj;->x:J

    invoke-virtual {p0, v0, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;->p(J)Z

    move-result v0

    const/4 v1, 0x2

    if-nez v0, :cond_0

    iget v0, p1, Lvideo/like/jcj;->y:I

    const/4 v2, 0x3

    invoke-virtual {p0, v0, v2}, Lsg/bigo/live/room/controllers/micconnect/t0;->Ed(II)V

    const/4 v3, 0x2

    goto :goto_5

    :cond_0
    iget-short v0, p1, Lvideo/like/jcj;->b:S

    iget-byte v2, p1, Lvideo/like/jcj;->u:B

    invoke-static {v2}, Lvideo/like/gpg;->u(B)I

    move-result v2

    const/4 v3, 0x0
...

    const/4 v4, 0x1

    if-ne v2, v1, :cond_3
...
    int-to-long v4, v4

    and-long/2addr v4, v6

    invoke-static {v4, v5}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v4

    const-string v5, "owner"

    invoke-virtual {v2, v5, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    new-instance v2, Lvideo/like/n1l$z;

    invoke-direct {v2}, Lvideo/like/n1l$z;-><init>()V

    const/16 v4, 0x2328

    invoke-virtual {v2, v4}, Lvideo/like/n1l$z;->e(I)V

    invoke-virtual {v2, v1}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    new-instance v2, Lsg/bigo/live/room/controllers/micconnect/a1;

    invoke-direct {v2, p0, p1, v3}, Lsg/bigo/live/room/controllers/micconnect/a1;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/jcj;B)V

    iget-object p0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {p0, v0, v2, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    goto :goto_6

    :cond_8
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0, v3}, Lsg/bigo/live/room/controllers/micconnect/t0;->J(Lvideo/like/jcj;Ljava/util/HashMap;B)V

    :goto_6
    return-void
.end method

.method private c0(SJ)V
    .locals 4

    iget-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->c:Ljava/util/HashMap;

    monitor-enter v0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->c:Ljava/util/HashMap;

    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Long;

    if-eqz v1, :cond_0

    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    cmp-long v3, v1, p2

    if-gez v3, :cond_1

...
    goto :goto_0

...
    iget-byte v3, p1, Lvideo/like/lcj;->u:B

    iput-byte v3, v0, Lvideo/like/mcj;->u:B

    iget-short v3, p1, Lvideo/like/lcj;->b:S

    iput-short v3, v0, Lvideo/like/mcj;->b:S

    invoke-virtual {p0, v1, v2}, Lsg/bigo/live/room/controllers/micconnect/t0;->p(J)Z

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    :goto_0
    int-to-byte v1, v1

    iput-byte v1, v0, Lvideo/like/mcj;->c:B

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {v1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    iget v0, p1, Lvideo/like/lcj;->y:I

    const/4 v1, 0x4

    invoke-virtual {p0, v0, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;->O(II)V

    iget-wide v0, p1, Lvideo/like/lcj;->x:J

    invoke-virtual {p0, v0, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;->p(J)Z

    move-result v0

    if-nez v0, :cond_2

    iget p1, p1, Lvideo/like/lcj;->y:I

    const/4 v0, 0x3

    invoke-virtual {p0, p1, v0}, Lsg/bigo/live/room/controllers/micconnect/t0;->Ed(II)V

    goto/16 :goto_2

    :cond_2
    iget-wide v0, p1, Lvideo/like/lcj;->x:J

    iget v4, p1, Lvideo/like/lcj;->w:I

    iget v5, p1, Lvideo/like/lcj;->v:I

    invoke-direct {p0, v4, v5, v0, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;->H(IIJ)Landroid/util/Pair;

    move-result-object v0

    if-eqz v0, :cond_4

    iget-wide v10, p1, Lvideo/like/lcj;->x:J

    iget v5, p1, Lvideo/like/lcj;->y:I

    iget-object v1, v0, Landroid/util/Pair;->first:Ljava/lang/Object;

...
    check-cast v1, Ljava/lang/Integer;

...
    iget-byte v3, p1, Lvideo/like/ncj;->u:B

    iput-byte v3, v0, Lvideo/like/ocj;->u:B

    iget-short v3, p1, Lvideo/like/ncj;->b:S

    iput-short v3, v0, Lvideo/like/ocj;->b:S

    invoke-virtual {p0, v1, v2}, Lsg/bigo/live/room/controllers/micconnect/t0;->p(J)Z

    move-result v1

    const/4 v2, 0x2

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    const/4 v1, 0x2

    :goto_0
    int-to-byte v1, v1

    iput-byte v1, v0, Lvideo/like/ocj;->c:B

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {v1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    iget-wide v0, p1, Lvideo/like/ncj;->x:J

    invoke-virtual {p0, v0, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;->p(J)Z

    move-result v0

    if-nez v0, :cond_2

    goto/16 :goto_1

    :cond_2
    iget-short v0, p1, Lvideo/like/ncj;->b:S

    iget v1, p1, Lvideo/like/ncj;->y:I

    invoke-direct {p0, v1, v0}, Lsg/bigo/live/room/controllers/micconnect/t0;->C(IS)Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;

    move-result-object p0

    if-eqz p0, :cond_7

    iget-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    iget v1, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    const/4 v4, 0x7

    invoke-virtual {v0, v1, v4}, Lsg/bigo/live/room/controllers/micconnect/t0;->O(II)V

    iget-object v4, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->x:Lvideo/like/u5m;

    iget v5, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->i:I

    invoke-virtual {v4, v5}, Lvideo/like/u5m;->w(I)V

    sget-object v4, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$z;->z:[I

    iget-object v5, p0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    invoke-virtual {v5}, Ljava/lang/Enum;->ordinal()I

...
    move-result v5

...

    :cond_0
    new-instance v0, Lvideo/like/qcj;

    invoke-direct {v0}, Lvideo/like/qcj;-><init>()V

    iget v1, p1, Lvideo/like/pcj;->z:I

    iput v1, v0, Lvideo/like/qcj;->z:I

    iget v1, p1, Lvideo/like/pcj;->y:I

    iput v1, v0, Lvideo/like/qcj;->y:I

    iget-wide v1, p1, Lvideo/like/pcj;->x:J

    iput-wide v1, v0, Lvideo/like/qcj;->x:J

    iget v1, p1, Lvideo/like/pcj;->w:I

    iput v1, v0, Lvideo/like/qcj;->w:I

    iget v1, p1, Lvideo/like/pcj;->v:I

    iput v1, v0, Lvideo/like/qcj;->v:I

    const/4 v1, 0x0

    iput-byte v1, v0, Lvideo/like/qcj;->u:B

    iget-object v2, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {v2, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    iget-short v0, p1, Lvideo/like/pcj;->u:S

    iget v2, p1, Lvideo/like/pcj;->y:I

    invoke-direct {p0, v2, v0}, Lsg/bigo/live/room/controllers/micconnect/t0;->C(IS)Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;

    move-result-object v0

    if-eqz v0, :cond_3

    iget-object v2, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    sget-object v3, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_IDLE:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iget v10, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    iget-object v11, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iget-object v12, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    if-ne v2, v3, :cond_1

    iget-short v0, v11, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    invoke-virtual {v12, v10, v0}, Lsg/bigo/live/room/controllers/micconnect/t0;->S(IS)V

    goto :goto_0

    :cond_1
    iget-object v4, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->w:Lvideo/like/mya;

    if-eqz v4, :cond_2

    :try_start_0
    iget-short v5, v11, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    iget-wide v8, p1, Lvideo/like/pcj;->x:J

    iget-byte v7, p1, Lvideo/like/pcj;->b:B

    move v6, v10
...

    invoke-virtual/range {v4 .. v9}, Lvideo/like/mya;->Ze(IIIJ)V
...

    move-object v8, p0

    move/from16 v9, p5

    if-eqz v9, :cond_1

    const/4 v0, 0x2

    if-ne v9, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    new-instance v10, Lsg/bigo/live/room/controllers/micconnect/b1;

    iget-object v4, v8, Lsg/bigo/live/room/controllers/micconnect/t0;->w:Lvideo/like/u5m;

    iget-object v6, v8, Lsg/bigo/live/room/controllers/micconnect/t0;->u:Lvideo/like/mya;

    iget-object v1, v8, Lsg/bigo/live/room/controllers/micconnect/t0;->z:Landroid/content/Context;

    iget-object v2, v8, Lsg/bigo/live/room/controllers/micconnect/t0;->y:Lvideo/like/vfa;

    iget-object v3, v8, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    move-object v0, v10

    move-object v5, p0

    move v7, p1

    invoke-direct/range {v0 .. v7}, Lsg/bigo/live/room/controllers/micconnect/b1;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/u5m;Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/mya;I)V

    iget-object v0, v10, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iput v9, v0, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mLinkMode:I

    move-object v0, v10

    :goto_1
    if-eqz v0, :cond_2

    iget-object v1, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    move-wide/from16 v2, p6

    iput-wide v2, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mRoomId:J

    move v2, p2

    iput v2, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->micUid:I

    move v2, p3

    iput v2, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->ownerUid:I

    move v2, p4

    iput v2, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicconectType:I

    iput v9, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mLinkMode:I

    :cond_2
    return-object v0
.end method

.method public static t()I
    .locals 6
...

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    sget-object v2, Lsg/bigo/live/room/controllers/micconnect/t0;->n:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicLong;->get()J
...
    goto :goto_1

    :cond_1
    const/4 v5, 0x0

    :goto_1
    iget v6, v3, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->c:I

    if-ne v5, v6, :cond_0

    :cond_2
    iget-object v5, v3, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iget-wide v5, v5, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mRoomId:J

    invoke-virtual {v3, v5, v6, v4}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->w(JB)V

    goto :goto_0

    :cond_3
    iget v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->h:I

    if-eqz v0, :cond_4

    iget-object v3, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->w:Lvideo/like/u5m;

    invoke-virtual {v3, v0}, Lvideo/like/u5m;->w(I)V

    iput v4, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->h:I

    iget-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    const/16 v3, 0x108c

    invoke-interface {v0, v3, v4}, Lvideo/like/e5b;->l(II)V

    :cond_4
    iput-wide v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->k:J

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    monitor-exit v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v0

    :catchall_1
    move-exception v1

    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v1
.end method

.method public final Ed(II)V
    .locals 1

    :try_start_0
    iget-object v0, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->u:Lvideo/like/mya;

    invoke-virtual {v0, p1, p2}, Lvideo/like/mya;->Ed(II)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    return-void
.end method
...

.method public final F7(II)V
    .locals 5

...
    move v3, p4

    move v4, p5

    move-object v5, p6

    move-object v6, p7

    invoke-virtual/range {v0 .. v6}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->z(JIBLjava/util/HashMap;Lvideo/like/eqa;)V

    goto :goto_0

    :cond_0
    const-string p2, "accept but cannot get impl for sessionId:"

    const-string p3, "MicconnectManager"

    invoke-static {p1, p2, p3}, Lvideo/like/h83;->x(ILjava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final Je(JLvideo/like/eqa;)V
    .locals 3

    new-instance v0, Lvideo/like/uzi;

    invoke-direct {v0}, Lvideo/like/uzi;-><init>()V

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {v1}, Lvideo/like/e5b;->g()I

    move-result v2

    iput v2, v0, Lvideo/like/uzi;->z:I

    iput v2, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->h:I

    iput-wide p1, v0, Lvideo/like/uzi;->y:J

    new-instance p1, Lvideo/like/n1l$z;

    invoke-direct {p1}, Lvideo/like/n1l$z;-><init>()V

    sget p2, Lsg/bigo/live/room/controllers/micconnect/t0;->m:I

    invoke-virtual {p1, p2}, Lvideo/like/n1l$z;->e(I)V

    const/16 p2, 0x14

    invoke-virtual {p1, p2}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object p1

    new-instance p2, Lsg/bigo/live/room/controllers/micconnect/t0$y;

    invoke-direct {p2, p0, p3}, Lsg/bigo/live/room/controllers/micconnect/t0$y;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;Lvideo/like/eqa;)V

    invoke-interface {v1, v0, p2, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final K(Lvideo/like/kcj;)V
    .locals 8

    iget v0, p1, Lvideo/like/kcj;->z:I

    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->b:Lvideo/like/gd6;

    const/16 v2, 0x28c
...

    invoke-virtual {v1, v2, v0}, Lvideo/like/gd6;->y(II)Z
...

    move-result v0

    if-eqz v0, :cond_0

    return-void

    :cond_0
    iget-short v0, p1, Lvideo/like/kcj;->b:S

    iget-wide v1, p1, Lvideo/like/kcj;->d:J

    invoke-direct {p0, v0, v1, v2}, Lsg/bigo/live/room/controllers/micconnect/t0;->c0(SJ)V

    iget v0, p1, Lvideo/like/kcj;->y:I

    const/4 v1, 0x2

    invoke-virtual {p0, v0, v1}, Lsg/bigo/live/room/controllers/micconnect/t0;->O(II)V

    iget-wide v2, p1, Lvideo/like/kcj;->x:J

    invoke-virtual {p0, v2, v3}, Lsg/bigo/live/room/controllers/micconnect/t0;->p(J)Z

    move-result v0

    if-nez v0, :cond_1

    return-void

...
    sget-object v2, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_ALERTING:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iput-object v2, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    iget-short v3, p1, Lvideo/like/kcj;->b:S

    iput-short v3, v5, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    invoke-virtual {v0, p1}, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->x(Lvideo/like/kcj;)Lvideo/like/lcj;

    move-result-object v3

    new-instance v5, Lvideo/like/n1l$z;

    invoke-direct {v5}, Lvideo/like/n1l$z;-><init>()V

    const/16 v7, 0x7530

    invoke-virtual {v5, v7}, Lvideo/like/n1l$z;->e(I)V

    invoke-virtual {v5, v1}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v5}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v1

    new-instance v5, Lsg/bigo/live/room/controllers/micconnect/y;

    invoke-direct {v5, v0, p1}, Lsg/bigo/live/room/controllers/micconnect/y;-><init>(Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;Lvideo/like/kcj;)V

    iget-object p1, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    invoke-interface {p1, v3, v5, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    iput-object v2, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->f:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;

    const/4 p1, 0x3

    invoke-virtual {v6, v4, p1}, Lsg/bigo/live/room/controllers/micconnect/t0;->O(II)V

    :catch_0
    :cond_5
    :goto_0
    return-void
.end method

.method public final M(Lvideo/like/ocj;)V
    .locals 7

    iget-short v0, p1, Lvideo/like/ocj;->b:S

    iget v1, p1, Lvideo/like/ocj;->y:I

    invoke-direct {p0, v1, v0}, Lsg/bigo/live/room/controllers/micconnect/t0;->C(IS)Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-byte v4, p1, Lvideo/like/ocj;->c:B

    if-eqz v4, :cond_1

    :try_start_0
    iget-object v1, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->w:Lvideo/like/mya;

    iget-short v2, p1, Lvideo/like/ocj;->b:S

    iget v3, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    iget-object v5, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    iget-wide v5, v5, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mRoomId:J

    invoke-virtual/range {v1 .. v6}, Lvideo/like/mya;->Ze(IIIJ)V
...

    sget-object v1, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;->SIGNAL_STATE_IDLE:Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl$MicconnectSignalState;
...
    move-result v6

    iput v6, v2, Lvideo/like/jcj;->w:I

    iput v0, v2, Lvideo/like/jcj;->v:I

    iput-short v3, v2, Lvideo/like/jcj;->b:S

    move/from16 v0, p8

    iput v0, v2, Lvideo/like/jcj;->f:I

    new-instance v0, Lvideo/like/n1l$z;

    invoke-direct {v0}, Lvideo/like/n1l$z;-><init>()V

    const/16 v6, 0x3a98

    invoke-virtual {v0, v6}, Lvideo/like/n1l$z;->e(I)V

    invoke-virtual {v0, v4}, Lvideo/like/n1l$z;->d(I)V

    invoke-virtual {v0}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v0

    new-instance v6, Lsg/bigo/live/room/controllers/micconnect/z;

    invoke-direct {v6, v1, v10, v11, v13}, Lsg/bigo/live/room/controllers/micconnect/z;-><init>(Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;JLvideo/like/eqa;)V

    iget-object v7, v1, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->y:Lvideo/like/e5b;

    invoke-interface {v7, v2, v6, v0}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    sget v0, Lvideo/like/xog;->g:I

    if-eqz v12, :cond_3

    if-eq v12, v14, :cond_5

    if-eq v12, v4, :cond_4

    :cond_3
    const/4 v14, 0x0

    goto :goto_1

    :cond_4
    const/4 v14, 0x2

    :cond_5
    :goto_1
    iget-object v0, v1, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

    if-eqz v0, :cond_6

    iget v5, v0, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->micUid:I

    :cond_6
    iget-short v0, v0, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->mMicSeat:S

    iget-object v4, v1, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->u:Lsg/bigo/live/room/controllers/micconnect/t0;

    iget v6, v1, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->a:I

    const/4 v7, 0x0

    move-object/from16 p1, v4

    move/from16 p2, v6

    move/from16 p3, v14

    move/from16 p4, v7

...
    move/from16 p5, v5

...

    :try_start_0
    iget-object v1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->c:Ljava/util/HashMap;

    invoke-static {p3}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    new-instance v0, Lvideo/like/imi;

    invoke-direct {v0}, Lvideo/like/imi;-><init>()V

    iput-wide p1, v0, Lvideo/like/imi;->z:J

    iput-short p3, v0, Lvideo/like/imi;->y:S

    iput p4, v0, Lvideo/like/imi;->x:I

    iput p5, v0, Lvideo/like/imi;->w:I

    iput-byte p6, v0, Lvideo/like/imi;->v:B

    iput-byte p7, v0, Lvideo/like/imi;->u:B

    iget-object p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->x:Lvideo/like/e5b;

    invoke-interface {p1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    return-void

    :catchall_0
    move-exception p1

    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public final xa(I)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iput p1, p0, Lsg/bigo/live/room/controllers/micconnect/t0;->j:I

    return-void
.end method

.method public final yd(IZ)V
    .locals 5

    invoke-direct {p0, p1}, Lsg/bigo/live/room/controllers/micconnect/t0;->B(I)Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;

    move-result-object v0

    if-eqz v0, :cond_0

    new-instance p1, Lsg/bigo/live/room/controllers/micconnect/t0$w;

    invoke-direct {p1, p0, v0}, Lsg/bigo/live/room/controllers/micconnect/t0$w;-><init>(Lsg/bigo/live/room/controllers/micconnect/t0;Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;)V

    iget-object v1, v0, Lsg/bigo/live/room/controllers/micconnect/BaseMicconnectImpl;->v:Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;

...
    iput-boolean p2, v1, Lsg/bigo/live/room/controllers/micconnect/MicconnectInfo;->isAbsent:Z

...
~~~

### smali_classes7/video/like/u1i$y.smali
~~~smali
.class final Lvideo/like/u1i$y;
.super Lvideo/like/l8l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lvideo/like/u1i;-><init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lsg/bigo/sdk/message/service/i;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/l8l<",
        "Lvideo/like/sdj;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lvideo/like/u1i;


# direct methods
.method constructor <init>(Lvideo/like/u1i;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/u1i$y;->this$0:Lvideo/like/u1i;

    invoke-direct {p0}, Lvideo/like/l8l;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic onPush(Lvideo/like/k5b;)V
    .locals 0

    check-cast p1, Lvideo/like/sdj;

    invoke-virtual {p0, p1}, Lvideo/like/u1i$y;->onPush(Lvideo/like/sdj;)V

    return-void
.end method

.method public onPush(Lvideo/like/sdj;)V
...
~~~

### smali_classes7/video/like/u1i.smali
~~~smali
.class public final Lvideo/like/u1i;
.super Ljava/lang/Object;


# instance fields
.field private a:Lvideo/like/ar9;

.field private final u:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private v:J

.field private w:Lvideo/like/e5b;

.field private x:Lvideo/like/vfa;

.field private y:Lsg/bigo/sdk/message/service/i;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lsg/bigo/sdk/message/service/i;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lvideo/like/u1i;->v:J

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lvideo/like/u1i;->u:Ljava/util/HashMap;

    invoke-static {}, Lm/x/common/task/HandlerDelegate;->y()Lm/x/common/task/z;

    move-result-object v0

    new-instance v1, Lvideo/like/u1i$z;

    invoke-direct {v1, p0}, Lvideo/like/u1i$z;-><init>(Lvideo/like/u1i;)V

    invoke-virtual {v0, v1}, Lm/x/common/task/z;->v(Ljava/lang/Runnable;)Lvideo/like/ar9;

    move-result-object v0

    iput-object v0, p0, Lvideo/like/u1i;->a:Lvideo/like/ar9;

    iput-object p1, p0, Lvideo/like/u1i;->z:Landroid/content/Context;

    iput-object p2, p0, Lvideo/like/u1i;->w:Lvideo/like/e5b;

    iput-object p3, p0, Lvideo/like/u1i;->x:Lvideo/like/vfa;

...
    iput-object p4, p0, Lvideo/like/u1i;->y:Lsg/bigo/sdk/message/service/i;

    new-instance p1, Lvideo/like/u1i$y;

    invoke-direct {p1, p0}, Lvideo/like/u1i$y;-><init>(Lvideo/like/u1i;)V

    invoke-interface {p2, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
.end method
...

.method private a(II[BIB)Lsg/bigo/sdk/message/datatype/BigoMessage;
    .locals 9

    const-string v0, "repeat msg!! uid="

    const-string v1, "imsdk-message"

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "OfficalMsgManager#praseMsgData, officialUid = "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, ", msgId = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V
...

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "_"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;
...
    new-instance v0, Lvideo/like/tdj;

    invoke-direct {v0}, Lvideo/like/tdj;-><init>()V

    iget v1, p1, Lvideo/like/sdj;->z:I

    iput v1, v0, Lvideo/like/tdj;->z:I

    iget v1, p1, Lvideo/like/sdj;->x:I

    iput v1, v0, Lvideo/like/tdj;->y:I

    iget v1, p1, Lvideo/like/sdj;->y:I

    iput v1, v0, Lvideo/like/tdj;->x:I

    iget-object v1, p0, Lvideo/like/u1i;->z:Landroid/content/Context;

    invoke-static {v1}, Lm/x/common/utils/Utils;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lvideo/like/tdj;->w:Ljava/lang/String;

    invoke-static {v1}, Lm/x/common/utils/Utils;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/tdj;->v:Ljava/lang/String;

    iget-object v1, p0, Lvideo/like/u1i;->w:Lvideo/like/e5b;

    invoke-interface {v1, v0}, Lvideo/like/e5b;->P(Lvideo/like/k5b;)Z

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "OfficialMsgManager#handleOfficalMsg officialUid = "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p1, Lvideo/like/sdj;->y:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", msgId = "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p1, Lvideo/like/sdj;->x:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "ack="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "imsdk-message"

    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    iget v0, p1, Lvideo/like/sdj;->y:I

    invoke-static {v0}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object v0

    invoke-virtual {p0, v0}, Lvideo/like/u1i;->v(Lsg/bigo/live/uid/Uid;)I

    move-result v0
...

    iget v3, p1, Lvideo/like/sdj;->x:I
...

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    iget-object v0, p0, Lvideo/like/u1i;->z:Landroid/content/Context;

    invoke-static {v0}, Lm/x/common/utils/Utils;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p1, Lvideo/like/dnj;->v:Ljava/lang/String;

    invoke-static {v0}, Lm/x/common/utils/Utils;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p1, Lvideo/like/dnj;->u:Ljava/lang/String;

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v0

    iput v0, p1, Lvideo/like/dnj;->b:I

    new-instance v0, Lvideo/like/w1i;

    invoke-direct {v0, p0}, Lvideo/like/w1i;-><init>(Lvideo/like/u1i;)V

    iget-object v1, p0, Lvideo/like/u1i;->w:Lvideo/like/e5b;

    invoke-interface {v1, p1, v0}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V

    invoke-virtual {p1}, Lvideo/like/dnj;->toString()Ljava/lang/String;

    return-void
.end method

.method public final c()V
    .locals 4

    new-instance v0, Lvideo/like/eoj;

    invoke-direct {v0}, Lvideo/like/eoj;-><init>()V

    iget-object v1, p0, Lvideo/like/u1i;->x:Lvideo/like/vfa;

    check-cast v1, Lvideo/like/pl3;

    invoke-virtual {v1}, Lvideo/like/pl3;->y()V

    const/16 v1, 0x30

    iput v1, v0, Lvideo/like/eoj;->z:I

    iget-object v1, p0, Lvideo/like/u1i;->z:Landroid/content/Context;

    invoke-static {v1}, Lm/x/common/utils/Utils;->j(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    iput-object v2, v0, Lvideo/like/eoj;->x:Ljava/lang/String;

    invoke-static {v1}, Lm/x/common/utils/Utils;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/eoj;->w:Ljava/lang/String;

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    iput v1, v0, Lvideo/like/eoj;->v:I
...

    new-instance v1, Lvideo/like/u1i$x;
...

    invoke-direct {v1, p0}, Lvideo/like/u1i$x;-><init>(Lvideo/like/u1i;)V

    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;

    move-result-object v2

    invoke-virtual {v2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;

    move-result-object v2

    iget-object v3, p0, Lvideo/like/u1i;->w:Lvideo/like/e5b;

    invoke-interface {v3, v0, v1, v2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V

    return-void
.end method

.method public final u()Z
    .locals 7

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iget-wide v2, p0, Lvideo/like/u1i;->v:J

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-eqz v6, :cond_1

    sub-long/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->abs(J)J

    move-result-wide v0

    const-wide/32 v2, 0x36ee80

    cmp-long v4, v0, v2

    if-lez v4, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

...
    :goto_1
    return v0
...
~~~

### smali_classes8/video/like/u1l.smali
~~~smali
.class public final Lvideo/like/u1l;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>(Lvideo/like/e5b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
...
~~~

### smali_classes8/video/like/ral.smali
~~~smali
.super Ljava/lang/Object;


# static fields
.field private static volatile y:Lvideo/like/c6b;
    .annotation build Lorg/jetbrains/annotations/Nullable;
    .end annotation
.end field

.field private static final z:Ljava/util/concurrent/atomic/AtomicBoolean;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V

    sput-object v0, Lvideo/like/ral;->z:Ljava/util/concurrent/atomic/AtomicBoolean;

    return-void
.end method

.method public static final y(Lvideo/like/asa;Lvideo/like/c6b;)V
    .locals 2
    .param p0    # Lvideo/like/asa;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p1    # Lvideo/like/c6b;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "protoSource"

    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "pushHandlerManager"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object p1, Lvideo/like/ral;->y:Lvideo/like/c6b;

    sget-object p1, Lvideo/like/ral;->z:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z

    move-result p1

    if-nez p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Lvideo/like/l9l;

    invoke-direct {p1}, Lvideo/like/l9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/w9l;

    invoke-direct {p1}, Lvideo/like/w9l;-><init>()V
...

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V
...

    new-instance p1, Lvideo/like/hal;

    invoke-direct {p1}, Lvideo/like/hal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/lal;

    invoke-direct {p1}, Lvideo/like/lal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/mal;

    invoke-direct {p1}, Lvideo/like/mal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/nal;

    invoke-direct {p1}, Lvideo/like/nal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/oal;

    invoke-direct {p1}, Lvideo/like/oal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/pal;

    invoke-direct {p1}, Lvideo/like/pal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/qal;
...

    invoke-direct {p1}, Lvideo/like/qal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/b9l;
...

    invoke-direct {p1}, Lvideo/like/b9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/c9l;
...

    invoke-direct {p1}, Lvideo/like/c9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/d9l;
...

    invoke-direct {p1}, Lvideo/like/d9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/e9l;
...

    invoke-direct {p1}, Lvideo/like/e9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/f9l;
...

    invoke-direct {p1}, Lvideo/like/f9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/g9l;
...

    invoke-direct {p1}, Lvideo/like/g9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/h9l;
...

    invoke-direct {p1}, Lvideo/like/h9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/i9l;
...

    invoke-direct {p1}, Lvideo/like/i9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/j9l;
...

    invoke-direct {p1}, Lvideo/like/j9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/k9l;
...

    invoke-direct {p1}, Lvideo/like/k9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/m9l;
...

    invoke-direct {p1}, Lvideo/like/m9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/n9l;
...

    invoke-direct {p1}, Lvideo/like/n9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/o9l;
...

    invoke-direct {p1}, Lvideo/like/o9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/p9l;
...

    invoke-direct {p1}, Lvideo/like/p9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/q9l;
...

    invoke-direct {p1}, Lvideo/like/q9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/r9l;
...

    invoke-direct {p1}, Lvideo/like/r9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/s9l;
...

    invoke-direct {p1}, Lvideo/like/s9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/t9l;
...

    invoke-direct {p1}, Lvideo/like/t9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/u9l;
...

    invoke-direct {p1}, Lvideo/like/u9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/v9l;
...

    invoke-direct {p1}, Lvideo/like/v9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/x9l;
...

    invoke-direct {p1}, Lvideo/like/x9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/y9l;
...

    invoke-direct {p1}, Lvideo/like/y9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/z9l;
...

    invoke-direct {p1}, Lvideo/like/z9l;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/aal;
...

    invoke-direct {p1}, Lvideo/like/aal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/bal;
...

    invoke-direct {p1}, Lvideo/like/bal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/cal;
...

    invoke-direct {p1}, Lvideo/like/cal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/dal;
...

    invoke-direct {p1}, Lvideo/like/dal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/eal;
...

    invoke-direct {p1}, Lvideo/like/eal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/fal;
...

    invoke-direct {p1}, Lvideo/like/fal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/gal;
...

    invoke-direct {p1}, Lvideo/like/gal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/ial;
...

    invoke-direct {p1}, Lvideo/like/ial;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/jal;
...

    invoke-direct {p1}, Lvideo/like/jal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    new-instance p1, Lvideo/like/kal;
...

    invoke-direct {p1}, Lvideo/like/kal;-><init>()V

    invoke-interface {p0, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V

    return-void
...
.end method

.method public static final synthetic z()Lvideo/like/c6b;
    .locals 1

    sget-object v0, Lvideo/like/ral;->y:Lvideo/like/c6b;
...

    return-object v0
.end method
...
...
...
...
...
...
~~~

### smali_classes8/video/like/d5o.smali
~~~smali
.class public final Lvideo/like/d5o;
.super Lvideo/like/ebb$z;


# instance fields
.field private z:Lvideo/like/fbb;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/fbb;)V
    .locals 0

    invoke-direct {p0}, Lvideo/like/ebb$z;-><init>()V

    iput-object p4, p0, Lvideo/like/d5o;->z:Lvideo/like/fbb;

    return-void
.end method

.method static bridge synthetic y(Lvideo/like/d5o;)Lvideo/like/fbb;
    .locals 0

    iget-object p0, p0, Lvideo/like/d5o;->z:Lvideo/like/fbb;

    return-object p0
.end method


# virtual methods
.method public final N5(Lsg/bigo/live/protocol/PHttpUploadDetailStat;)V
    .locals 3

    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;

    move-result-object v0

    sget-object v1, Lsg/bigo/core/task/TaskType;->BACKGROUND:Lsg/bigo/core/task/TaskType;

    new-instance v2, Lvideo/like/d5o$z;

    invoke-direct {v2, p0, p1}, Lvideo/like/d5o$z;-><init>(Lvideo/like/d5o;Lsg/bigo/live/protocol/PHttpUploadDetailStat;)V

    invoke-virtual {v0, v1, v2}, Lsg/bigo/core/task/AppExecutors;->a(Lsg/bigo/core/task/TaskType;Ljava/lang/Runnable;)Lvideo/like/yio;

    return-void
.end method
...
~~~

Selected interface/constructor classes: 12
