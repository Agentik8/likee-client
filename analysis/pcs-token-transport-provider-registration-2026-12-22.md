# PCS token transport provider and protocol registration follow-up\n\nReference APK: Likee 5.52.1, SHA-256 verified.\n\nStatic export. No runtime values inferred.\n\n## smali_classes3/video/like/jm0.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/jm0;\n.super Lvideo/like/mba$z;\n\n\n# annotations\n.annotation system Ldalvik/annotation/MemberClasses;\n    value = {\n        Lvideo/like/jm0$r;\n    }\n.end annotation\n\n\n# static fields\n.field public static final synthetic b:I\n\n\n# instance fields\n.field private u:Lvideo/like/dqa;\n\n.field private v:Lvideo/like/ira;\n\n.field private w:Lvideo/like/e5b;\n\n.field private x:Lvideo/like/vfa;\n\n.field private y:Lvideo/like/hbs;\n\n.field private z:Landroid/content/Context;\n\n\n# direct methods\n.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/ira;)V\n    .locals 0\n\n    invoke-direct {p0}, Lvideo/like/mba$z;-><init>()V\n\n    iput-object p1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    iput-object p2, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    iput-object p3, p0, Lvideo/like/jm0;->x:Lvideo/like/vfa;\n\n    iput-object p4, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    iput-object p5, p0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    new-instance p1, Lvideo/like/nm0;\n\n    invoke-direct {p1, p0}, Lvideo/like/nm0;-><init>(Lvideo/like/jm0;)V\n\n    invoke-interface {p4, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V\n\n    new-instance p1, Lvideo/like/pm0;\n\n    invoke-direct {p1, p0}, Lvideo/like/pm0;-><init>(Lvideo/like/jm0;)V\n\n    invoke-interface {p4, p1}, Lvideo/like/e5b;->J(Lvideo/like/l8l;)V\n\n    return-void\n.end method\n\n.method public static B(Lvideo/like/gti;Lvideo/like/vla;)V\n    .locals 3\n\n    if-eqz p1, :cond_1\n\n    iget-object v0, p0, Lvideo/like/gti;->x:Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    :try_start_0\n    iget v0, p0, Lvideo/like/gti;->v:I\n\n    iget v1, p0, Lvideo/like/gti;->y:I\n\n    iget-object v2, p0, Lvideo/like/gti;->x:Ljava/lang/String;\n\n    iget p0, p0, Lvideo/like/gti;->w:I\n\n    invoke-interface {p1, v0, v1, p0, v2}, Lvideo/like/vla;->mg(IIILjava/lang/String;)V\n\n    goto :goto_0\n\n    :cond_0\n    iget p0, p0, Lvideo/like/gti;->v:I\n\n    invoke-interface {p1, p0}, Lvideo/like/vla;->g1(I)V\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    :cond_1\n    :goto_0\n    return-void\n.end method\n\n.method public static C(Landroid/content/Context;)Z\n    .locals 3\n\n    const/4 v0, 0x0\n\n    :try_start_0\n    const-string v1, "android.permission.RECEIVE_SMS"\n\n    invoke-static {p0, v1}, Lvideo/like/vye;->x(Landroid/content/Context;Ljava/lang/String;)I\n\n    move-result p0\n    :try_end_0\n    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0\n\n    if-nez p0, :cond_0\n\n    const/4 v0, 0x1\n\n    :cond_0\n    return v0\n\n    :catch_0\n    move-exception p0\n\n    const-string v1, "yysdk-app"\n\n    const-string v2, "hasReceiveSMSPermission"\n\n    invoke-static {v1, v2, p0}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    return v0\n.end method\n\n.method static a(Lvideo/like/jm0;Lvideo/like/gdj;)V\n    .locals 1\n\n    iget-object p0, p0, Lvideo/like/jm0;->u:Lvideo/like/dqa;\n\n    if-eqz p0, :cond_0\n\n    :try_start_0\n    iget p1, p1, Lvideo/like/gdj;->y:I\n\n    const/4 v0, 0x0\n\n    invoke-interface {p0, p1, v0}, Lvideo/like/dqa;->d3(ILjava/util/HashMap;)V\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    :cond_0\n    return-void\n.end method\n\n.method static b(Lvideo/like/jm0;Lvideo/like/wsj;)V\n    .locals 8\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    iget-wide v0, p1, Lvideo/like/wsj;->x:J\n\n    const-wide/16 v2, 0x0\n\n    cmp-long v4, v0, v2\n\n    if-eqz v4, :cond_1\n\n    iget-object v0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->sc()J\n\n    move-result-wide v4\n\n    iget-wide v6, p1, Lvideo/like/wsj;->x:J\n\n    cmp-long p1, v4, v6\n\n    if-nez p1, :cond_1\n\n    iget-object p0, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {p0}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;\n\n    move-result-object p1\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    const-string v4, "+"\n\n    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->sc()J\n\n    move-result-wide v4\n\n    invoke-virtual {v1, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-interface {p1, v1}, Lvideo/like/via;->y(Ljava/lang/String;)V\n\n    invoke-virtual {v0, v2, v3}, Lvideo/like/hbs;->b8(J)V\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->e2()I\n\n    move-result p1\n\n    and-int/lit8 p1, p1, 0x10\n\n    invoke-virtual {v0, p1}, Lvideo/like/hbs;->F6(I)V\n\n    invoke-static {}, Lvideo/like/zv1;->u()Lvideo/like/zv1;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;\n\n    move-result-object p1\n\n    if-nez p1, :cond_0\n\n    const-string p1, "bigo-push"\n\n    const-string v0, "onLogout but push sdk not inited"\n\n    invoke-static {p1, v0}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;\n\n    move-result-object p1\n\n    new-instance v0, Landroid/content/Intent;\n\n    invoke-static {}, Lvideo/like/j8l;->x()Landroid/content/Context;\n\n    move-result-object v1\n\n    const-class v4, Lsg/bigo/sdk/push/token/AccountChangeReceiver;\n\n    invoke-direct {v0, v1, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V\n\n    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;\n\n    invoke-virtual {p1, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V\n\n    :goto_0\n    const/16 p1, 0x1e\n\n    const-string v0, ""\n\n    invoke-static {p0, p1, v0, v2, v3}, Lvideo/like/cas;->U0(Landroid/content/Context;ILjava/lang/String;J)V\n\n    invoke-static {}, Lsg/bigo/core/eventbus/z;->z()Lsg/bigo/core/eventbus/y;\n\n    move-result-object p0\n\n    const/4 p1, 0x0\n\n    check-cast p0, Lsg/bigo/core/eventbus/BroadcastBus;\n\n    const-string v0, "video.like.action.KICKOFF"\n\n    invoke-virtual {p0, p1, v0}, Lsg/bigo/core/eventbus/BroadcastBus;->x(Landroid/os/Bundle;Ljava/lang/String;)V\n\n    :cond_1\n    return-void\n.end method\n\n.method static e(Lvideo/like/jm0;Lvideo/like/luj;Lvideo/like/o7b;)V\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/jm0;->x:Lvideo/like/vfa;\n\n    check-cast p0, Lvideo/like/pl3;\n\n    invoke-virtual {p0}, Lvideo/like/pl3;->u()Lvideo/like/ul0;\n\n    move-result-object p0\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    if-eqz p2, :cond_1\n\n    iget p0, p1, Lvideo/like/luj;->z:I\n\n    const/16 p1, 0xc8\n\n    if-ne p0, p1, :cond_0\n\n    :try_start_0\n    invoke-interface {p2}, Lvideo/like/o7b;->w()V\n\n    goto :goto_0\n\n    :cond_0\n    invoke-interface {p2, p0}, Lvideo/like/o7b;->onOpFailed(I)V\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    :cond_1\n    :goto_0\n    return-void\n.end method\n\n.method static f(Lvideo/like/jm0;Ljava/lang/String;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lvideo/like/um0;)V\n    .locals 17\n\n    move-object/from16 v0, p0\n\n    iget-object v1, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    if-eqz v1, :cond_0\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v2\n\n    if-eqz v2, :cond_0\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v3\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v5\n\n    iget-object v6, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    move-object/from16 v4, p1\n\n    move-object/from16 v7, p11\n\n    move-object/from16 v8, p2\n\n    move/from16 v9, p3\n\n    move/from16 v10, p4\n\n    move/from16 v11, p5\n\n    move-object/from16 v12, p6\n\n    move-object/from16 v13, p7\n\n    move-object/from16 v14, p8\n\n    move-object/from16 v15, p9\n\n    move-object/from16 v16, p10\n\n    invoke-interface/range {v3 .. v16}, Lvideo/like/zva;->b(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IIILjava/lang/String;[BLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)Lvideo/like/xtd;\n\n    move-result-object v0\n\n    invoke-interface {v1, v0}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z\n\n    :cond_0\n    return-void\n.end method\n\n.method static h(Lvideo/like/jm0;[B[B[B[BLjava/util/HashMap;Lvideo/like/o7b;)V\n    .locals 3\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    new-instance v0, Lvideo/like/kuj;\n\n    invoke-direct {v0}, Lvideo/like/kuj;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/kuj;->z:I\n\n    const/4 v1, 0x0\n\n    if-nez p2, :cond_0\n\n    move-object p1, v1\n\n    goto :goto_0\n\n    :cond_0\n    new-instance v2, Ljava/lang/String;\n\n    invoke-direct {v2, p2}, Ljava/lang/String;-><init>([B)V\n\n    invoke-static {v2, p1}, Lm/x/common/utils/Utils;->a(Ljava/lang/String;[B)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B\n\n    move-result-object p1\n\n    :goto_0\n    iput-object p1, v0, Lvideo/like/kuj;->x:[B\n\n    if-nez p4, :cond_1\n\n    goto :goto_1\n\n    :cond_1\n    new-instance p1, Ljava/lang/String;\n\n    invoke-direct {p1, p4}, Ljava/lang/String;-><init>([B)V\n\n    invoke-static {p1, p3}, Lm/x/common/utils/Utils;->a(Ljava/lang/String;[B)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B\n\n    move-result-object v1\n\n    :goto_1\n    iput-object v1, v0, Lvideo/like/kuj;->w:[B\n\n    iput-object p3, v0, Lvideo/like/kuj;->v:[B\n\n    invoke-static {}, Lsg/bigo/live/storage/x;->z()Lsg/bigo/live/uid/Uid;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->longValue()J\n\n    move-result-wide p1\n\n    iput-wide p1, v0, Lvideo/like/kuj;->u:J\n\n    iput-object p5, v0, Lvideo/like/kuj;->b:Ljava/util/HashMap;\n\n    new-instance p1, Lvideo/like/qm0;\n\n    invoke-direct {p1, p0, p6}, Lvideo/like/qm0;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p0, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p0, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method static v(Lvideo/like/jm0;Lvideo/like/c3j;Lvideo/like/o7b;)V\n    .locals 3\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    iget-short v0, p1, Lvideo/like/c3j;->w:S\n\n    const/16 v1, 0xc8\n\n    if-eq v0, v1, :cond_1\n\n    if-nez v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v0, 0x0\n\n    goto :goto_1\n\n    :cond_1\n    :goto_0\n    const/4 v0, 0x1\n\n    :goto_1\n    if-eqz v0, :cond_2\n\n    iget-object p0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iget-object v2, p1, Lvideo/like/c3j;->v:[B\n\n    iput-object v2, v1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object p0\n\n    invoke-virtual {p0}, Lcom/yy/sdk/config/SDKUserData;->save()V\n\n    :cond_2\n    if-eqz p2, :cond_4\n\n    if-eqz v0, :cond_3\n\n    :try_start_0\n    invoke-interface {p2}, Lvideo/like/o7b;->w()V\n\n    goto :goto_2\n\n    :cond_3\n    iget-short p0, p1, Lvideo/like/c3j;->w:S\n\n    invoke-interface {p2, p0}, Lvideo/like/o7b;->onOpFailed(I)V\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    :cond_4\n    :goto_2\n    return-void\n.end method\n\n.method static bridge synthetic x(Lvideo/like/jm0;)Lvideo/like/ira;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    return-object p0\n.end method\n\n.method static bridge synthetic y(Lvideo/like/jm0;)Lvideo/like/hbs;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    return-object p0\n.end method\n\n\n# virtual methods\n.method public final A(Lvideo/like/vla;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/w4j;\n\n    invoke-direct {v0}, Lvideo/like/w4j;-><init>()V\n\n    invoke-static {}, Lvideo/like/s1l;->v()Lvideo/like/s1l;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/s1l;->u()I\n\n    move-result v1\n\n    iput v1, v0, Lvideo/like/w4j;->z:I\n\n    const-string v1, "s1ci8dn5zv9ikt3sln0yjzh9594rkxg0"\n\n    iput-object v1, v0, Lvideo/like/w4j;->y:Ljava/lang/String;\n\n    new-instance v1, Lvideo/like/jm0$e;\n\n    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$e;-><init>(Lvideo/like/jm0;Lvideo/like/vla;)V\n\n    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final B6(IILjava/lang/String;[I[Ljava/lang/String;Lvideo/like/o7b;)V\n    .locals 3\n\n    new-instance v0, Lvideo/like/c9j;\n\n    invoke-direct {v0}, Lvideo/like/c9j;-><init>()V\n\n    iput p1, v0, Lvideo/like/c9j;->d:I\n\n    iput p2, v0, Lvideo/like/c9j;->f:I\n\n    iput-object p3, v0, Lvideo/like/c9j;->g:Ljava/lang/String;\n\n    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 p1, 0x30\n\n    iput p1, v0, Lvideo/like/c9j;->i:I\n\n    if-eqz p4, :cond_0\n\n    if-eqz p5, :cond_0\n\n    array-length p1, p4\n\n    array-length p2, p5\n\n    if-ne p1, p2, :cond_0\n\n    const/4 p1, 0x0\n\n    :goto_0\n    array-length p2, p4\n\n    if-ge p1, p2, :cond_0\n\n    iget-object p2, v0, Lvideo/like/c9j;->h:Ljava/util/ArrayList;\n\n    new-instance p3, Lvideo/like/mtb;\n\n    aget v1, p4, p1\n\n    aget-object v2, p5, p1\n\n    invoke-direct {p3, v1, v2}, Lvideo/like/mtb;-><init>(ILjava/lang/String;)V\n\n    invoke-virtual {p2, p3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    add-int/lit8 p1, p1, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    new-instance p1, Lvideo/like/jm0$f;\n\n    invoke-direct {p1, p0, p6}, Lvideo/like/jm0$f;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final D6(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lvideo/like/o7b;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/jpj;\n\n    invoke-direct {v0}, Lvideo/like/jpj;-><init>()V\n\n    sget-object v1, Lm/x/common/utils/Utils;->f:Ljava/util/HashSet;\n\n    iput p1, v0, Lvideo/like/jpj;->g:I\n\n    iput p2, v0, Lvideo/like/jpj;->h:I\n\n    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 p2, 0x30\n\n    iput p2, v0, Lvideo/like/jpj;->c:I\n\n    iput-object p3, v0, Lvideo/like/jpj;->i:Ljava/lang/String;\n\n    iput-object p4, v0, Lvideo/like/jpj;->j:Ljava/lang/String;\n\n    invoke-virtual {p1}, Lvideo/like/hbs;->F1()I\n\n    move-result p1\n\n    iput p1, v0, Lvideo/like/jpj;->l:I\n\n    iput-object p5, v0, Lvideo/like/jpj;->m:Ljava/lang/String;\n\n    iput p6, v0, Lvideo/like/jpj;->f:I\n\n    iput-object p7, v0, Lvideo/like/jpj;->n:Ljava/lang/String;\n\n    iget-object p1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {p1}, Lvideo/like/q95;->d(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/jpj;->k:Ljava/lang/String;\n\n    new-instance p1, Lvideo/like/jm0$x;\n\n    invoke-direct {p1, p0, p8}, Lvideo/like/jm0$x;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n\n    move-result-object p2\n\n    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;\n\n    move-result-object p2\n\n    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V\n\n    return-void\n.end method\n\n.method public final H(Ljava/lang/String;)V\n    .locals 4\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "AppUMgr:mailUpdatePassword email="\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "yysdk-app"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/16 v1, 0xf\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v0\n\n    new-instance v1, Lvideo/like/rm0;\n\n    invoke-direct {v1}, Ljava/lang/Object;-><init>()V\n\n    iget-object v2, p0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    const/4 v3, 0x1\n\n    invoke-static {v2, v0, p1, v3, v1}, Lvideo/like/cas;->e1(Lvideo/like/ira;Ljava/lang/String;Ljava/lang/String;BLvideo/like/fda;)V\n\n    return-void\n.end method\n\n.method public final Ha(IILjava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lvideo/like/o7b;)V\n    .locals 1\n\n    new-instance v0, Lvideo/like/cqj;\n\n    invoke-direct {v0}, Lvideo/like/cqj;-><init>()V\n\n    iput p1, v0, Lvideo/like/cqj;->g:I\n\n    iput p2, v0, Lvideo/like/cqj;->h:I\n\n    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 p2, 0x30\n\n    iput p2, v0, Lvideo/like/cqj;->c:I\n\n    iput-object p3, v0, Lvideo/like/cqj;->i:Ljava/lang/String;\n\n    iput-object p4, v0, Lvideo/like/cqj;->j:Ljava/lang/String;\n\n    invoke-virtual {p1}, Lvideo/like/hbs;->F1()I\n\n    move-result p1\n\n    iput p1, v0, Lvideo/like/cqj;->l:I\n\n    iput-object p5, v0, Lvideo/like/cqj;->m:Ljava/lang/String;\n\n    iput p6, v0, Lvideo/like/cqj;->f:I\n\n    iput-object p7, v0, Lvideo/like/cqj;->n:Ljava/lang/String;\n\n    iget-object p1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {p1}, Lvideo/like/q95;->d(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/cqj;->k:Ljava/lang/String;\n\n    new-instance p1, Lvideo/like/jm0$w;\n\n    invoke-direct {p1, p0, p8}, Lvideo/like/jm0$w;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n\n    move-result-object p2\n\n    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;\n\n    move-result-object p2\n\n    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V\n\n    return-void\n.end method\n\n.method public final J([Ljava/lang/String;Lvideo/like/oba;)V\n    .locals 5\n\n    if-eqz p1, :cond_2\n\n    array-length v0, p1\n\n    if-gtz v0, :cond_0\n\n    goto :goto_1\n\n    :cond_0\n    new-instance v0, Lvideo/like/a5j;\n\n    invoke-direct {v0}, Lvideo/like/a5j;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/a5j;->c:I\n\n    new-instance v1, Ljava/util/ArrayList;\n\n    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V\n\n    array-length v2, p1\n\n    const/4 v3, 0x0\n\n    :goto_0\n    if-ge v3, v2, :cond_1\n\n    aget-object v4, p1, v3\n\n    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    add-int/lit8 v3, v3, 0x1\n\n    goto :goto_0\n\n    :cond_1\n    iput-object v1, v0, Lvideo/like/a5j;->f:Ljava/util/ArrayList;\n\n    new-instance p1, Lvideo/like/jm0$h;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$h;-><init>(Lvideo/like/jm0;Lvideo/like/oba;)V\n\n    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n\n    move-result-object p2\n\n    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;\n\n    move-result-object p2\n\n    iget-object v1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {v1, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V\n\n    :cond_2\n    :goto_1\n    return-void\n.end method\n\n.method public final K(Ljava/lang/String;Lvideo/like/kba;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/euj;\n\n    invoke-direct {v0}, Lvideo/like/euj;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/euj;->z:I\n\n    iput-object p1, v0, Lvideo/like/euj;->x:Ljava/lang/String;\n\n    const/4 p1, 0x0\n\n    iput p1, v0, Lvideo/like/euj;->w:I\n\n    new-instance p1, Lvideo/like/jm0$r;\n\n    invoke-direct {p1}, Ljava/lang/Object;-><init>()V\n\n    new-instance v1, Lvideo/like/lba;\n\n    invoke-direct {v1, p2}, Lvideo/like/lba;-><init>(Lvideo/like/kba;)V\n\n    iput-object v1, p1, Lvideo/like/jm0$r;->z:Lvideo/like/lba;\n\n    new-instance p2, Lvideo/like/jm0$q;\n\n    invoke-direct {p2, p0, p1}, Lvideo/like/jm0$q;-><init>(Lvideo/like/jm0;Lvideo/like/jm0$r;)V\n\n    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p1, v0, p2}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final K6(Ljava/lang/String;Lvideo/like/lwa;)V\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v0, Lvideo/like/ahi;\n\n    invoke-direct {v0}, Lvideo/like/ahi;-><init>()V\n\n    invoke-virtual {v0, p1}, Lvideo/like/ahi;->a(Ljava/lang/String;)V\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object p1\n\n    if-eqz p1, :cond_0\n\n    invoke-interface {p1}, Lvideo/like/zva;->b1()Lvideo/like/t13;\n\n    move-result-object v1\n\n    invoke-virtual {v0, v1}, Lvideo/like/ahi;->x(Lvideo/like/t13;)V\n\n    invoke-interface {p1}, Lvideo/like/zva;->y()I\n\n    move-result p1\n\n    invoke-virtual {v0, p1}, Lvideo/like/ahi;->u(I)V\n\n    :cond_0\n    new-instance p1, Lvideo/like/jm0$b;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$b;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final M(Lvideo/like/dqa;)V\n    .locals 0\n\n    iput-object p1, p0, Lvideo/like/jm0;->u:Lvideo/like/dqa;\n\n    return-void\n.end method\n\n.method public final P3([ILjava/util/ArrayList;Lvideo/like/lwa;)V\n    .locals 4\n\n    new-instance v0, Lvideo/like/g5j;\n\n    invoke-direct {v0}, Lvideo/like/g5j;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/g5j;->c:I\n\n    iput-object p2, v0, Lvideo/like/g5j;->g:Ljava/util/List;\n\n    array-length p2, p1\n\n    const/4 v1, 0x0\n\n    :goto_0\n    if-ge v1, p2, :cond_0\n\n    iget-object v2, v0, Lvideo/like/g5j;->f:Ljava/util/ArrayList;\n\n    aget v3, p1, v1\n\n    invoke-static {v3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object v3\n\n    invoke-virtual {v2, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    add-int/lit8 v1, v1, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    new-instance p1, Lvideo/like/lm0;\n\n    invoke-direct {p1, p0, p3}, Lvideo/like/lm0;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V\n\n    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n\n    move-result-object p2\n\n    invoke-virtual {p2}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;\n\n    move-result-object p2\n\n    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p3, v0, p1, p2}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V\n\n    return-void\n.end method\n\n.method public final Qb([ILvideo/like/lwa;)V\n    .locals 5\n\n    new-instance v0, Lvideo/like/w5j;\n\n    invoke-direct {v0}, Lvideo/like/w5j;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/w5j;->c:I\n\n    iget-object v1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {v1}, Lm/x/common/utils/Utils;->m(Landroid/content/Context;)Ljava/util/Locale;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Ljava/util/Locale;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    iput-object v1, v0, Lvideo/like/w5j;->f:Ljava/lang/String;\n\n    array-length v1, p1\n\n    const/4 v2, 0x0\n\n    :goto_0\n    if-ge v2, v1, :cond_0\n\n    aget v3, p1, v2\n\n    iget-object v4, v0, Lvideo/like/w5j;->g:Ljava/util/ArrayList;\n\n    invoke-static {v3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object v3\n\n    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    add-int/lit8 v2, v2, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    new-instance p1, Lvideo/like/jm0$v;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$v;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final S6(Lcom/yy/sdk/protocol/userinfo/AppUserInfoMap;)V\n    .locals 16\n\n    move-object/from16 v1, p0\n\n    iget-object v0, v1, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {v0}, Lvideo/like/mm4;->z(Landroid/content/Context;)Lvideo/like/koa;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-object/from16 v0, p1\n\n    iget-object v2, v0, Lcom/yy/sdk/protocol/userinfo/AppUserInfoMap;->infos:Ljava/util/HashMap;\n\n    iget-object v0, v1, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->y()Lcom/yy/sdk/config/AppUserData;\n\n    move-result-object v3\n\n    const-string v0, "telphone"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    const-wide/16 v5, 0x0\n\n    if-nez v4, :cond_0\n\n    :try_start_0\n    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J\n\n    move-result-wide v7\n\n    iput-wide v7, v3, Lcom/yy/sdk/config/AppUserData;->phoneNo:J\n    :try_end_0\n    .catch Ljava/lang/NumberFormatException; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    iput-wide v5, v3, Lcom/yy/sdk/config/AppUserData;->phoneNo:J\n\n    goto :goto_0\n\n    :cond_0\n    iput-wide v5, v3, Lcom/yy/sdk/config/AppUserData;->phoneNo:J\n\n    :goto_0\n    const-string v0, "nick_name"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->nickName:Ljava/lang/String;\n\n    const-string v0, "data1"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->url:Ljava/lang/String;\n\n    const-string v0, "data5"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->middleUrl:Ljava/lang/String;\n\n    const-string v0, "registertime"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->mRegisterTime:Ljava/lang/String;\n\n    const-string v0, "video_producer_level"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->videoProducerLevel:Ljava/lang/String;\n\n    const/4 v4, 0x0\n\n    :try_start_1\n    const-string v0, "fans_group_count"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    if-nez v7, :cond_1\n\n    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    iput v0, v3, Lcom/yy/sdk/config/AppUserData;->fansGroupChatCount:I\n\n    goto :goto_1\n\n    :catch_1\n    nop\n\n    goto :goto_2\n\n    :cond_1\n    :goto_1\n    const-string v0, "interest_year"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    if-nez v7, :cond_2\n\n    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    iput v0, v3, Lcom/yy/sdk/config/AppUserData;->interestBirthYear:I\n\n    goto :goto_2\n\n    :cond_2\n    iput v4, v3, Lcom/yy/sdk/config/AppUserData;->interestBirthYear:I\n    :try_end_1\n    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1\n\n    :goto_2\n    const-string v0, "interest_gender"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->interestGender:Ljava/lang/String;\n\n    const-string v0, "new_interest_tag"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->interestTag:Ljava/lang/String;\n\n    invoke-static {}, Lsg/bigo/live/pref/z;->h()Lvideo/like/u5d;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lvideo/like/u5d;->s()Lvideo/like/snk;\n\n    move-result-object v0\n\n    iget-object v7, v3, Lcom/yy/sdk/config/AppUserData;->interestTag:Ljava/lang/String;\n\n    invoke-virtual {v0, v7}, Lvideo/like/snk;->a(Ljava/lang/String;)V\n\n    const-string v0, "video_interest_lang"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->interestVideoLanguage:Ljava/lang/String;\n\n    invoke-static {}, Lsg/bigo/live/pref/z;->a()Lvideo/like/yd3;\n\n    move-result-object v0\n\n    iget-object v0, v0, Lvideo/like/yd3;->v:Lvideo/like/snk;\n\n    iget-object v7, v3, Lcom/yy/sdk/config/AppUserData;->interestVideoLanguage:Ljava/lang/String;\n\n    invoke-virtual {v0, v7}, Lvideo/like/snk;->a(Ljava/lang/String;)V\n\n    const-string v0, "profile_ad_switch"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    const-string v7, "1"\n\n    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z\n\n    move-result v0\n\n    iput-boolean v0, v3, Lcom/yy/sdk/config/AppUserData;->profileAdSwitch:Z\n\n    const-string v0, "monetization_switch"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z\n\n    move-result v0\n\n    iput-boolean v0, v3, Lcom/yy/sdk/config/AppUserData;->monetizationSwitch:Z\n\n    const-string v0, "profile_show_gender"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    const-string v8, "profile_show_age"\n\n    invoke-virtual {v2, v8}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v8\n\n    check-cast v8, Ljava/lang/String;\n\n    invoke-virtual {v7, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z\n\n    move-result v0\n\n    iput-boolean v0, v3, Lcom/yy/sdk/config/AppUserData;->showProfileGender:Z\n\n    invoke-virtual {v7, v8}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z\n\n    move-result v0\n\n    iput-boolean v0, v3, Lcom/yy/sdk/config/AppUserData;->showProfileAge:Z\n\n    invoke-static {v2}, Lvideo/like/fkq;->B(Ljava/util/Map;)Ljava/util/ArrayList;\n\n    move-result-object v0\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->signatureRKNLinks:Ljava/util/List;\n\n    const-string v0, "yyuid"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    if-nez v7, :cond_3\n\n    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I\n\n    move-result v0\n\n    iput v0, v3, Lcom/yy/sdk/config/AppUserData;->yyUid:I\n\n    goto :goto_3\n\n    :cond_3\n    iput v4, v3, Lcom/yy/sdk/config/AppUserData;->yyUid:I\n\n    :goto_3\n    const-string v0, "loc"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    const/4 v8, 0x0\n\n    if-nez v7, :cond_4\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->location:Ljava/lang/String;\n\n    goto :goto_4\n\n    :cond_4\n    iput-object v8, v3, Lcom/yy/sdk/config/AppUserData;->location:Ljava/lang/String;\n\n    :goto_4\n    const-string v0, "bind_status"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    const/4 v9, 0x1\n\n    if-nez v7, :cond_8\n\n    invoke-static {v0}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I\n\n    move-result v0\n\n    iput v0, v3, Lcom/yy/sdk/config/AppUserData;->bindStatus:I\n\n    and-int/2addr v0, v9\n\n    const-string v7, ""\n\n    if-eqz v0, :cond_5\n\n    const-string v0, "user_name"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->bigoId:Ljava/lang/String;\n\n    goto :goto_5\n\n    :cond_5\n    iput-object v7, v3, Lcom/yy/sdk/config/AppUserData;->bigoId:Ljava/lang/String;\n\n    :goto_5\n    iget v0, v3, Lcom/yy/sdk/config/AppUserData;->bindStatus:I\n\n    and-int/lit8 v10, v0, 0x4\n\n    if-nez v10, :cond_7\n\n    and-int/lit8 v0, v0, 0x2\n\n    if-eqz v0, :cond_6\n\n    goto :goto_6\n\n    :cond_6\n    iput-object v7, v3, Lcom/yy/sdk/config/AppUserData;->email:Ljava/lang/String;\n\n    goto :goto_7\n\n    :cond_7\n    :goto_6\n    const-string v0, "account_mail"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->email:Ljava/lang/String;\n\n    :cond_8\n    :goto_7\n    const-string v0, "msgbubble"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->mChatBubbleJson:Ljava/lang/String;\n\n    const-string v0, "data2"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    move-object v7, v0\n\n    check-cast v7, Ljava/lang/String;\n\n    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    const-string v10, "like-app"\n\n    if-eqz v0, :cond_9\n\n    goto :goto_8\n\n    :cond_9\n    :try_start_2\n    new-instance v0, Lorg/json/JSONObject;\n\n    invoke-direct {v0, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V\n\n    const-string v11, "gender"\n\n    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v11\n\n    iput-object v11, v3, Lcom/yy/sdk/config/AppUserData;->gender:Ljava/lang/String;\n\n    const-string v11, "bigUrl"\n\n    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->bigUrl:Ljava/lang/String;\n    :try_end_2\n    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_2\n\n    goto :goto_8\n\n    :catch_2\n    move-exception v0\n\n    new-instance v11, Ljava/lang/StringBuilder;\n\n    const-string v12, "parseContactBasicInfoJson parse json failed:"\n\n    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v7\n\n    invoke-static {v10, v7, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    :goto_8\n    const-string v0, "data4"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    if-eqz v7, :cond_a\n\n    goto :goto_b\n\n    :cond_a\n    const-string v7, "null"\n\n    invoke-virtual {v0, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v7\n\n    if-nez v7, :cond_c\n\n    const-string v7, "NULL"\n\n    invoke-virtual {v0, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v7\n\n    if-eqz v7, :cond_b\n\n    goto :goto_9\n\n    :cond_b\n    move-object v7, v0\n\n    goto :goto_a\n\n    :cond_c\n    :goto_9\n    invoke-virtual {v0}, Ljava/lang/String;->length()I\n\n    move-result v7\n\n    const/4 v11, 0x4\n\n    invoke-virtual {v0, v11, v7}, Ljava/lang/String;->substring(II)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v7\n\n    if-eqz v7, :cond_b\n\n    goto :goto_b\n\n    :goto_a\n    :try_start_3\n    new-instance v0, Lorg/json/JSONObject;\n\n    invoke-direct {v0, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V\n\n    const-string v11, "auth_type"\n\n    invoke-virtual {v0, v11, v4}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I\n\n    move-result v11\n\n    iput v11, v3, Lcom/yy/sdk/config/AppUserData;->authType:I\n\n    const-string v11, "auth_info"\n\n    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v11\n\n    iput-object v11, v3, Lcom/yy/sdk/config/AppUserData;->authInfo:Ljava/lang/String;\n\n    const-string v11, "st"\n\n    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->signature:Ljava/lang/String;\n    :try_end_3\n    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_3\n\n    goto :goto_b\n\n    :catch_3\n    move-exception v0\n\n    new-instance v11, Ljava/lang/StringBuilder;\n\n    const-string v12, "parseSubUserInfoJson parse json failed:"\n\n    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v11, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v7\n\n    invoke-static {v10, v7, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    :goto_b\n    const-string v0, "data6"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    move-object v7, v0\n\n    check-cast v7, Ljava/lang/String;\n\n    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_d\n\n    goto/16 :goto_e\n\n    :cond_d\n    :try_start_4\n    new-instance v0, Lorg/json/JSONObject;\n\n    invoke-direct {v0, v7}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V\n\n    const-string v11, "fb"\n\n    invoke-virtual {v0, v11}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v11\n\n    const-string v12, "tw"\n\n    invoke-virtual {v0, v12}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v12\n\n    const-string v13, "vk"\n\n    invoke-virtual {v0, v13}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v13\n\n    const-string v14, "yt"\n\n    invoke-virtual {v0, v14}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v14\n\n    const-string v15, "ig"\n\n    invoke-virtual {v0, v15}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v15\n\n    const-string v4, "weibo"\n\n    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v4\n\n    const-string v8, "ok"\n\n    invoke-virtual {v0, v8}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v8\n    :try_end_4\n    .catch Lorg/json/JSONException; {:try_start_4 .. :try_end_4} :catch_4\n\n    const-string v9, "status"\n\n    const-string v5, "name"\n\n    if-eqz v11, :cond_e\n\n    :try_start_5\n    invoke-virtual {v11, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->fbUidName:Ljava/lang/String;\n\n    invoke-virtual {v11, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->fbUrlSwitch:Ljava/lang/String;\n\n    goto :goto_c\n\n    :catch_4\n    move-exception v0\n\n    goto/16 :goto_d\n\n    :cond_e\n    :goto_c\n    if-eqz v12, :cond_f\n\n    invoke-virtual {v12, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->twUidName:Ljava/lang/String;\n\n    invoke-virtual {v12, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->twUrlSwitch:Ljava/lang/String;\n\n    :cond_f\n    if-eqz v13, :cond_10\n\n    invoke-virtual {v13, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->vkUidName:Ljava/lang/String;\n\n    invoke-virtual {v13, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->vkUrlSwitch:Ljava/lang/String;\n\n    :cond_10\n    if-eqz v14, :cond_11\n\n    invoke-virtual {v14, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->youtubeUidName:Ljava/lang/String;\n\n    invoke-virtual {v14, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->youtubeUrlSwitch:Ljava/lang/String;\n\n    :cond_11\n    if-eqz v15, :cond_12\n\n    invoke-virtual {v15, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->instagramUidName:Ljava/lang/String;\n\n    invoke-virtual {v15, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->instagramUrlSwitch:Ljava/lang/String;\n\n    :cond_12\n    if-eqz v4, :cond_13\n\n    invoke-virtual {v4, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v3, Lcom/yy/sdk/config/AppUserData;->weiboUidName:Ljava/lang/String;\n\n    invoke-virtual {v4, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->weiboUrlSwitch:Ljava/lang/String;\n\n    :cond_13\n    if-eqz v8, :cond_14\n\n    invoke-virtual {v8, v5}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->okUidName:Ljava/lang/String;\n\n    invoke-virtual {v8, v9}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->okUrlSwitch:Ljava/lang/String;\n\n    :cond_14\n    const-string v4, "extra_attr"\n\n    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_16\n\n    const-string v4, "birthday"\n\n    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->birthday:Ljava/lang/String;\n\n    const-string v4, "hometown"\n\n    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->hometown:Ljava/lang/String;\n\n    const-string v4, "education"\n\n    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;\n\n    move-result-object v4\n\n    if-eqz v4, :cond_15\n\n    invoke-static {v4}, Lsg/bigo/live/aidl/School;->parseFromJsonArray(Lorg/json/JSONArray;)Ljava/util/List;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->schools:Ljava/util/List;\n\n    :cond_15\n    const-string v4, "career"\n\n    invoke-virtual {v0, v4}, Lorg/json/JSONObject;->optJSONArray(Ljava/lang/String;)Lorg/json/JSONArray;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_16\n\n    invoke-static {v0}, Lsg/bigo/live/aidl/Company;->parseFromJsonArray(Lorg/json/JSONArray;)Ljava/util/List;\n\n    move-result-object v0\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->companies:Ljava/util/List;\n    :try_end_5\n    .catch Lorg/json/JSONException; {:try_start_5 .. :try_end_5} :catch_4\n\n    goto :goto_e\n\n    :goto_d\n    new-instance v4, Ljava/lang/StringBuilder;\n\n    const-string v5, "parseThirdPartyInfoJson parse json failed:"\n\n    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v4\n\n    invoke-static {v10, v4, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    :cond_16\n    :goto_e\n    const-string v0, "logo"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v4\n\n    check-cast v4, Ljava/lang/String;\n\n    invoke-static {v4}, Lvideo/like/ym0;->y(Ljava/lang/String;)Ljava/util/ArrayList;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->medal:Ljava/util/List;\n\n    const-string v4, "live_logo"\n\n    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v4\n\n    check-cast v4, Ljava/lang/String;\n\n    invoke-static {v4}, Lvideo/like/oaf;->A(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->liveMedal:Ljava/lang/String;\n\n    invoke-static {v2}, Lcom/yy/sdk/config/Taillight;->parse(Ljava/util/Map;)Lcom/yy/sdk/config/Taillight;\n\n    move-result-object v4\n\n    iput-object v4, v3, Lcom/yy/sdk/config/AppUserData;->taillight:Lcom/yy/sdk/config/Taillight;\n\n    const-string v4, "glory_level"\n\n    invoke-virtual {v2, v4}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v4\n\n    check-cast v4, Ljava/lang/String;\n\n    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v5\n\n    if-eqz v5, :cond_17\n\n    :catch_5\n    const/4 v4, 0x0\n\n    goto :goto_f\n\n    :cond_17\n    :try_start_6\n    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I\n\n    move-result v4\n    :try_end_6\n    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_5\n\n    :goto_f\n    iput v4, v3, Lcom/yy/sdk/config/AppUserData;->weathLevel:I\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Lvideo/like/ym0;->z(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->avatarDeck:Ljava/lang/String;\n\n    const-string v0, "active_activity"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->christmasInfo:Ljava/lang/String;\n\n    const-string v0, "pendant"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Lm/x/common/utils/app/PendantUtils;->z(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->pendantUrl:Ljava/lang/String;\n\n    const-string v0, "PGC"\n\n    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    if-eqz v4, :cond_18\n\n    const/4 v0, 0x0\n\n    goto :goto_10\n\n    :cond_18\n    invoke-static {v0}, Lvideo/like/ceq;->v(Ljava/lang/String;)Lcom/yy/sdk/config/UserAuthData;\n\n    move-result-object v0\n\n    :goto_10\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->userAuthData:Lcom/yy/sdk/config/UserAuthData;\n\n    const-string v0, "photoframe"\n\n    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    if-eqz v4, :cond_19\n\n    const/4 v8, 0x0\n\n    goto :goto_11\n\n    :cond_19\n    invoke-static {v0}, Lvideo/like/e71;->z(Ljava/lang/String;)Lcom/yy/sdk/config/AvatarDeckData;\n\n    move-result-object v8\n\n    :goto_11\n    iput-object v8, v3, Lcom/yy/sdk/config/AppUserData;->avatarDeckData:Lcom/yy/sdk/config/AvatarDeckData;\n\n    const-string v0, "current_phone"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    if-nez v4, :cond_1a\n\n    :try_start_7\n    invoke-static {v0}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J\n\n    move-result-wide v4\n\n    iput-wide v4, v3, Lcom/yy/sdk/config/AppUserData;->curPhoneOnSvr:J\n    :try_end_7\n    .catch Ljava/lang/NumberFormatException; {:try_start_7 .. :try_end_7} :catch_6\n\n    goto :goto_12\n\n    :catch_6\n    const-wide/16 v4, 0x0\n\n    iput-wide v4, v3, Lcom/yy/sdk/config/AppUserData;->curPhoneOnSvr:J\n\n    goto :goto_12\n\n    :cond_1a\n    const-wide/16 v4, 0x0\n\n    iput-wide v4, v3, Lcom/yy/sdk/config/AppUserData;->curPhoneOnSvr:J\n\n    :goto_12\n    const-string v0, "small_album"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->small_album:Ljava/lang/String;\n\n    const-string v0, "mid_album"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->mid_album:Ljava/lang/String;\n\n    const-string v0, "big_album"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    iput-object v0, v3, Lcom/yy/sdk/config/AppUserData;->big_album:Ljava/lang/String;\n\n    const-string v0, "pri_account_switch"\n\n    invoke-virtual {v2, v0}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v2\n\n    if-nez v2, :cond_1c\n\n    :try_start_8\n    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    const/4 v2, 0x1\n\n    if-ne v2, v0, :cond_1b\n\n    const/4 v4, 0x1\n\n    goto :goto_13\n\n    :cond_1b\n    const/4 v4, 0x0\n\n    :goto_13\n    iput-boolean v4, v3, Lcom/yy/sdk/config/AppUserData;->isPrivateAccount:Z\n    :try_end_8\n    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_7\n\n    goto :goto_14\n\n    :catch_7\n    move-exception v0\n\n    const-string v2, "parse isPrivateAccount e: "\n\n    const-string v4, "like-database"\n\n    invoke-static {v0, v2, v4}, Lvideo/like/eva;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_1c\n    :goto_14\n    invoke-virtual {v3}, Lcom/yy/sdk/config/AppUserData;->save()V\n\n    return-void\n.end method\n\n.method public final V6(ILjava/util/HashMap;Lvideo/like/o7b;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/cji;\n\n    invoke-direct {v0}, Lvideo/like/cji;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/cji;->c:I\n\n    int-to-byte p1, p1\n\n    iput-byte p1, v0, Lvideo/like/cji;->f:B\n\n    iput-object p2, v0, Lvideo/like/cji;->g:Ljava/util/HashMap;\n\n    new-instance p1, Lvideo/like/km0;\n\n    invoke-direct {p1, p0, p3}, Lvideo/like/km0;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final aa(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {v0}, Lvideo/like/mm4;->z(Landroid/content/Context;)Lvideo/like/koa;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    iget-object v0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->y()Lcom/yy/sdk/config/AppUserData;\n\n    move-result-object v0\n\n    iput p1, v0, Lcom/yy/sdk/config/AppUserData;->superFollowStatus:I\n\n    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V\n\n    return-void\n.end method\n\n.method public final c3(JIBBLvideo/like/pdb;)V\n    .locals 4\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v0\n\n    invoke-static {v0}, Lvideo/like/jm0;->C(Landroid/content/Context;)Z\n\n    move-result v0\n\n    const/4 v1, 0x3\n\n    invoke-static {v1}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v1\n\n    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;\n\n    move-result-object v2\n\n    const-string v3, "canMonitor"\n\n    invoke-virtual {v1, v3, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    invoke-static {p3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    const-string v3, "pincode"\n\n    invoke-virtual {v1, v3, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-instance v1, Lvideo/like/ouj;\n\n    invoke-direct {v1}, Lvideo/like/ouj;-><init>()V\n\n    iput-wide p1, v1, Lvideo/like/ouj;->z:J\n\n    iget-object p1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 p2, 0x30\n\n    iput p2, v1, Lvideo/like/ouj;->y:I\n\n    iput p3, v1, Lvideo/like/ouj;->v:I\n\n    iput-byte p4, v1, Lvideo/like/ouj;->u:B\n\n    iput-byte p5, v1, Lvideo/like/ouj;->c:B\n\n    invoke-virtual {p1}, Lvideo/like/hbs;->A5()Ljava/lang/String;\n\n    move-result-object p1\n\n    iput-object p1, v1, Lvideo/like/ouj;->d:Ljava/lang/String;\n\n    invoke-static {}, Lvideo/like/y1l;->z()Ljava/util/HashMap;\n\n    move-result-object p1\n\n    iput-object p1, v1, Lvideo/like/ouj;->f:Ljava/util/HashMap;\n\n    new-instance p1, Lvideo/like/jm0$u;\n\n    invoke-direct {p1, p0, v0, p3, p6}, Lvideo/like/jm0$u;-><init>(Lvideo/like/jm0;ZILvideo/like/pdb;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v1, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final cd(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BLvideo/like/o7b;)V\n    .locals 8\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v0\n\n    invoke-static {v0}, Lvideo/like/jm0;->C(Landroid/content/Context;)Z\n\n    move-result v3\n\n    const/4 v0, 0x3\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    const-string v1, "email"\n\n    invoke-virtual {v0, v1, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;\n\n    move-result-object v1\n\n    const-string v2, "canMonitor"\n\n    invoke-virtual {v0, v2, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    const-string v1, "pincode"\n\n    invoke-virtual {v0, v1, p2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    const-string v1, "pincodeCookie"\n\n    invoke-virtual {v0, v1, p4}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-instance v0, Lvideo/like/ohi;\n\n    invoke-direct {v0}, Lvideo/like/ohi;-><init>()V\n\n    invoke-virtual {v0, p1}, Lvideo/like/ohi;->a(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p2}, Lvideo/like/ohi;->b(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p3}, Lvideo/like/ohi;->d(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p4}, Lvideo/like/ohi;->c(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p5}, Lvideo/like/ohi;->e(B)V\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object p3\n\n    if-eqz p3, :cond_0\n\n    invoke-interface {p3}, Lvideo/like/zva;->b1()Lvideo/like/t13;\n\n    move-result-object p5\n\n    invoke-virtual {v0, p5}, Lvideo/like/ohi;->x(Lvideo/like/t13;)V\n\n    invoke-interface {p3}, Lvideo/like/zva;->y()I\n\n    move-result p3\n\n    invoke-virtual {v0, p3}, Lvideo/like/ohi;->u(I)V\n\n    :cond_0\n    new-instance p3, Lvideo/like/jm0$a;\n\n    move-object v1, p3\n\n    move-object v2, p0\n\n    move-object v4, p1\n\n    move-object v5, p2\n\n    move-object v6, p4\n\n    move-object v7, p6\n\n    invoke-direct/range {v1 .. v7}, Lvideo/like/jm0$a;-><init>(Lvideo/like/jm0;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/o7b;)V\n\n    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p1, v0, p3}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final i(Ljava/lang/String;Lvideo/like/o7b;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/eji;\n\n    invoke-direct {v0}, Lvideo/like/eji;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/eji;->c:I\n\n    const/4 v1, 0x1\n\n    iput-short v1, v0, Lvideo/like/eji;->d:S\n\n    iput-object p1, v0, Lvideo/like/eji;->f:Ljava/lang/String;\n\n    const/4 p1, 0x0\n\n    iput-object p1, v0, Lvideo/like/eji;->g:Ljava/lang/String;\n\n    new-instance p1, Lvideo/like/jm0$z;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$z;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final id(Lvideo/like/o7b;)V\n    .locals 3\n\n    new-instance v0, Lvideo/like/b3j;\n\n    invoke-direct {v0}, Lvideo/like/b3j;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v2, 0x30\n\n    iput v2, v0, Lvideo/like/b3j;->x:I\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->D()I\n\n    move-result v2\n\n    iput v2, v0, Lvideo/like/b3j;->z:I\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->A5()Ljava/lang/String;\n\n    move-result-object v1\n\n    iput-object v1, v0, Lvideo/like/b3j;->w:Ljava/lang/String;\n\n    new-instance v1, Lvideo/like/jm0$o;\n\n    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$o;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final jg(IBJLvideo/like/dma;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/mvi;\n\n    invoke-direct {v0}, Lvideo/like/mvi;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/mvi;->c:I\n\n    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/mvi;->f:Lsg/bigo/live/uid/Uid;\n\n    iput-byte p2, v0, Lvideo/like/mvi;->g:B\n\n    iput-wide p3, v0, Lvideo/like/mvi;->h:J\n\n    new-instance p1, Lvideo/like/jm0$g;\n\n    invoke-direct {p1, p0, p5}, Lvideo/like/jm0$g;-><init>(Lvideo/like/jm0;Lvideo/like/dma;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final k(ILvideo/like/s7b;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/zki;\n\n    invoke-direct {v0}, Lvideo/like/zki;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/zki;->c:I\n\n    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/zki;->d:Lsg/bigo/live/uid/Uid;\n\n    new-instance p1, Lvideo/like/jm0$l;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$l;-><init>(Lvideo/like/jm0;Lvideo/like/s7b;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final l(Lvideo/like/kba;)V\n    .locals 3\n\n    new-instance v0, Lvideo/like/ati;\n\n    invoke-direct {v0}, Lvideo/like/ati;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/ati;->c:I\n\n    iget-object v1, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {v1}, Lm/x/common/utils/Utils;->j(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object v2\n\n    iput-object v2, v0, Lvideo/like/ati;->f:Ljava/lang/String;\n\n    invoke-static {v1}, Lm/x/common/utils/Utils;->g(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object v1\n\n    iput-object v1, v0, Lvideo/like/ati;->g:Ljava/lang/String;\n\n    new-instance v1, Lvideo/like/jm0$r;\n\n    invoke-direct {v1}, Ljava/lang/Object;-><init>()V\n\n    new-instance v2, Lvideo/like/lba;\n\n    invoke-direct {v2, p1}, Lvideo/like/lba;-><init>(Lvideo/like/kba;)V\n\n    iput-object v2, v1, Lvideo/like/jm0$r;->z:Lvideo/like/lba;\n\n    new-instance p1, Lvideo/like/jm0$i;\n\n    invoke-direct {p1, p0, v1}, Lvideo/like/jm0$i;-><init>(Lvideo/like/jm0;Lvideo/like/jm0$r;)V\n\n    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;\n\n    move-result-object v1\n\n    iget-object v2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {v2, v0, p1, v1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V\n\n    return-void\n.end method\n\n.method public final l9(Ljava/lang/String;[BB[B[BIBILjava/util/HashMap;Lvideo/like/o7b;)V\n    .locals 21\n\n    move-object/from16 v14, p0\n\n    move-object/from16 v0, p1\n\n    move-object/from16 v3, p2\n\n    iget-object v1, v14, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->l7()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    const-string v5, ""\n\n    const-wide/16 v6, 0x0\n\n    if-nez v4, :cond_1\n\n    const-string v2, "+"\n\n    invoke-virtual {v0, v2}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_0\n\n    const/4 v2, 0x1\n\n    invoke-virtual {v0, v2}, Ljava/lang/String;->substring(I)Ljava/lang/String;\n\n    move-result-object v0\n\n    :cond_0\n    :goto_0\n    move-object v15, v0\n\n    goto :goto_1\n\n    :cond_1\n    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_2\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->sc()J\n\n    move-result-wide v8\n\n    cmp-long v0, v8, v6\n\n    if-eqz v0, :cond_2\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    invoke-direct {v0, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->sc()J\n\n    move-result-wide v8\n\n    invoke-virtual {v0, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    goto :goto_0\n\n    :cond_2\n    move-object v15, v2\n\n    :goto_1\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v2, "AppUMgr:updatePassword pincode="\n\n    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    if-nez v3, :cond_3\n\n    goto :goto_2\n\n    :cond_3\n    new-instance v5, Ljava/lang/String;\n\n    invoke-direct {v5, v3}, Ljava/lang/String;-><init>([B)V\n\n    :goto_2\n    const-string v2, ", businessType="\n\n    const-string v4, ", userName="\n\n    move/from16 v8, p3\n\n    invoke-static {v8, v5, v2, v4, v0}, Lvideo/like/a70;->y(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V\n\n    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v2, ", clientInfo:"\n\n    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual/range {p9 .. p9}, Ljava/lang/Object;->toString()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v2, "yysdk-app"\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    :try_start_0\n    invoke-static {v15}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J\n\n    move-result-wide v6\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    :goto_3\n    move-wide/from16 v16, v6\n\n    goto :goto_4\n\n    :catch_0\n    nop\n\n    goto :goto_3\n\n    :goto_4\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/16 v2, 0xf\n\n    invoke-virtual {v0, v2}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v18\n\n    const/16 v0, 0x9\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    if-nez v3, :cond_4\n\n    const/4 v2, 0x0\n\n    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    goto :goto_5\n\n    :cond_4\n    new-instance v2, Ljava/lang/String;\n\n    invoke-direct {v2, v3}, Ljava/lang/String;-><init>([B)V\n\n    :goto_5\n    const-string v4, "pincode"\n\n    invoke-virtual {v0, v4, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->D()I\n\n    move-result v19\n\n    new-instance v20, Lvideo/like/tm0;\n\n    move-object/from16 v0, v20\n\n    move-object/from16 v1, p0\n\n    move-object/from16 v2, v18\n\n    move-object/from16 v3, p2\n\n    move-wide/from16 v4, v16\n\n    move-object/from16 v6, p5\n\n    move/from16 v7, p3\n\n    move/from16 v8, p6\n\n    move/from16 v9, p7\n\n    move/from16 v10, p8\n\n    move-object/from16 v11, p9\n\n    move-object/from16 v12, p10\n\n    move-object/from16 v13, p4\n\n    invoke-direct/range {v0 .. v13}, Lvideo/like/tm0;-><init>(Lvideo/like/jm0;Ljava/lang/String;[BJ[BBIBILjava/util/HashMap;Lvideo/like/o7b;[B)V\n\n    iget-object v0, v14, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    const/4 v1, 0x1\n\n    move-object/from16 p1, v0\n\n    move-object/from16 p2, v18\n\n    move-object/from16 p3, v15\n\n    move/from16 p4, v19\n\n    move-wide/from16 p5, v16\n\n    move/from16 p7, v1\n\n    move-object/from16 p8, v20\n\n    invoke-interface/range {p1 .. p8}, Lvideo/like/ira;->R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z\n\n    return-void\n.end method\n\n.method public final md(BIJLvideo/like/nma;ZZ)V\n    .locals 11\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    move-object v8, p0\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v0\n\n    invoke-static {v0}, Lvideo/like/jm0;->C(Landroid/content/Context;)Z\n\n    move-result v6\n\n    const/4 v0, 0x2\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v1\n\n    invoke-static {p1}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;\n\n    move-result-object v2\n\n    const-string v3, "business"\n\n    invoke-virtual {v1, v3, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    invoke-static {p2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    const-string v3, "pincodetype"\n\n    invoke-virtual {v1, v3, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;\n\n    move-result-object v2\n\n    const-string v3, "canMonitor"\n\n    invoke-virtual {v1, v3, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-instance v9, Lvideo/like/muj;\n\n    invoke-direct {v9}, Lvideo/like/muj;-><init>()V\n\n    move-wide v3, p3\n\n    iput-wide v3, v9, Lvideo/like/muj;->z:J\n\n    iget-object v1, v8, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v2, 0x30\n\n    iput v2, v9, Lvideo/like/muj;->y:I\n\n    iget-object v2, v8, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {v2}, Lvideo/like/mnq;->c(Landroid/content/Context;)S\n\n    move-result v5\n\n    iput-short v5, v9, Lvideo/like/muj;->x:S\n\n    const/4 v5, 0x1\n\n    iput v5, v9, Lvideo/like/muj;->v:I\n\n    if-eqz v6, :cond_0\n\n    const/16 v5, 0x21\n\n    iput v5, v9, Lvideo/like/muj;->v:I\n\n    :cond_0\n    if-eqz p7, :cond_1\n\n    iget v5, v9, Lvideo/like/muj;->v:I\n\n    or-int/lit8 v5, v5, 0x8\n\n    iput v5, v9, Lvideo/like/muj;->v:I\n\n    :cond_1\n    move v5, p1\n\n    iput-byte v5, v9, Lvideo/like/muj;->u:B\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->A5()Ljava/lang/String;\n\n    move-result-object v1\n\n    iput-object v1, v9, Lvideo/like/muj;->b:Ljava/lang/String;\n\n    invoke-static {v2}, Lvideo/like/mnq;->k(Landroid/content/Context;)I\n\n    move-result v1\n\n    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object v1\n\n    iput-object v1, v9, Lvideo/like/muj;->d:Ljava/lang/String;\n\n    invoke-static {}, Lvideo/like/yk3$z;->u()Lsg/bigo/live/uid/Uid;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lsg/bigo/live/uid/Uid;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-static {v1}, Lvideo/like/tc0;->y(Ljava/lang/String;)[B\n\n    move-result-object v1\n\n    if-eqz v1, :cond_2\n\n    invoke-static {v1, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;\n\n    move-result-object v0\n\n    iput-object v0, v9, Lvideo/like/muj;->f:Ljava/lang/String;\n\n    :cond_2\n    move v7, p2\n\n    iput v7, v9, Lvideo/like/muj;->g:I\n\n    invoke-static {}, Lvideo/like/y1l;->z()Ljava/util/HashMap;\n\n    move-result-object v0\n\n    iput-object v0, v9, Lvideo/like/muj;->h:Ljava/util/HashMap;\n\n    sget-object v0, Lcom/yy/sdk/module/userinfo/SecurityPacketEncodeType;->TYPE_BASE64:Lcom/yy/sdk/module/userinfo/SecurityPacketEncodeType;\n\n    invoke-virtual {v0}, Lcom/yy/sdk/module/userinfo/SecurityPacketEncodeType;->getValue()I\n\n    move-result v0\n\n    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object v0\n\n    iput-object v0, v9, Lvideo/like/muj;->i:Ljava/lang/String;\n\n    new-instance v10, Lvideo/like/mm0;\n\n    move-object v0, v10\n\n    move-object v1, p0\n\n    move-object/from16 v2, p5\n\n    move-wide v3, p3\n\n    move v5, p1\n\n    move v7, p2\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/mm0;-><init>(Lvideo/like/jm0;Lvideo/like/nma;JBZI)V\n\n    iget-object v0, v8, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    move/from16 v1, p6\n\n    invoke-interface {v0, v9, v10, v1}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V\n\n    return-void\n.end method\n\n.method public final o(Lvideo/like/vla;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/eti;\n\n    invoke-direct {v0}, Lvideo/like/eti;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/eti;->z:I\n\n    new-instance v1, Lvideo/like/jm0$c;\n\n    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$c;-><init>(Lvideo/like/jm0;Lvideo/like/vla;)V\n\n    iget-object p1, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final p([ILvideo/like/lwa;)V\n    .locals 6\n\n    new-instance v0, Lvideo/like/aki;\n\n    invoke-direct {v0}, Lvideo/like/aki;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/aki;->z:I\n\n    array-length v1, p1\n\n    const/4 v2, 0x0\n\n    :goto_0\n    if-ge v2, v1, :cond_0\n\n    aget v3, p1, v2\n\n    iget-object v4, v0, Lvideo/like/aki;->x:Ljava/util/ArrayList;\n\n    const/4 v5, 0x1\n\n    invoke-static {v3, v4, v2, v5}, Lvideo/like/tx7;->y(ILjava/util/ArrayList;II)I\n\n    move-result v2\n\n    goto :goto_0\n\n    :cond_0\n    invoke-virtual {v0}, Lvideo/like/aki;->toString()Ljava/lang/String;\n\n    new-instance p1, Lvideo/like/jm0$k;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$k;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final q(Ljava/util/ArrayList;BJLvideo/like/gma;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/yvi;\n\n    invoke-direct {v0}, Lvideo/like/yvi;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/yvi;->c:I\n\n    iput-object p1, v0, Lvideo/like/yvi;->h:Ljava/util/ArrayList;\n\n    iput-byte p2, v0, Lvideo/like/yvi;->f:B\n\n    iput-wide p3, v0, Lvideo/like/yvi;->g:J\n\n    new-instance p1, Lvideo/like/om0;\n\n    invoke-direct {p1, p0, p5}, Lvideo/like/om0;-><init>(Lvideo/like/jm0;Lvideo/like/gma;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final r3(Ljava/lang/String;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/jm0;->z:Landroid/content/Context;\n\n    invoke-static {v0}, Lvideo/like/mm4;->z(Landroid/content/Context;)Lvideo/like/koa;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    iget-object v0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->y()Lcom/yy/sdk/config/AppUserData;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->videoProducerLevel:Ljava/lang/String;\n\n    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V\n\n    return-void\n.end method\n\n.method public final r5([Ljava/lang/String;[Ljava/lang/String;BLjava/lang/String;Lvideo/like/o7b;)V\n    .locals 5\n\n    new-instance v0, Ljava/util/HashMap;\n\n    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V\n\n    array-length v1, p1\n\n    const/4 v2, 0x0\n\n    :goto_0\n    if-ge v2, v1, :cond_0\n\n    aget-object v3, p1, v2\n\n    aget-object v4, p2, v2\n\n    invoke-virtual {v0, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    add-int/lit8 v2, v2, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    new-instance p1, Lvideo/like/dpj;\n\n    invoke-direct {p1}, Lvideo/like/dpj;-><init>()V\n\n    iget-object p2, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 p2, 0x30\n\n    iput p2, p1, Lvideo/like/dpj;->c:I\n\n    iput-object v0, p1, Lvideo/like/dpj;->h:Ljava/util/HashMap;\n\n    iput-byte p3, p1, Lvideo/like/dpj;->f:B\n\n    iput-object p4, p1, Lvideo/like/dpj;->g:Ljava/lang/String;\n\n    new-instance p2, Lvideo/like/jm0$y;\n\n    invoke-direct {p2, p0, p5}, Lvideo/like/jm0$y;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    const/4 p4, 0x1\n\n    invoke-interface {p3, p1, p2, p4}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V\n\n    return-void\n.end method\n\n.method public final re(Ljava/lang/String;IIILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Lvideo/like/o7b;)V\n    .locals 15\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    move-object/from16 v12, p1\n\n    const-string v0, "AppUMgr:mailUpdatePassword pincode="\n\n    const-string v1, ", type="\n\n    const-string v2, ", updateScene="\n\n    move/from16 v8, p3\n\n    invoke-static {v8, v0, v12, v1, v2}, Lvideo/like/jq;->z(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object v0\n\n    move/from16 v9, p4\n\n    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v1, ", clientInfoExt:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual/range {p8 .. p8}, Ljava/lang/Object;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "yysdk-app"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/16 v1, 0xf\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v13\n\n    const/16 v0, 0x9\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    const-string v1, "email"\n\n    invoke-virtual {v0, v1, v12}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    const-string v1, "pincode"\n\n    move-object/from16 v2, p5\n\n    invoke-virtual {v0, v1, v2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-instance v14, Lvideo/like/wm0;\n\n    move-object v0, v14\n\n    move-object v1, p0\n\n    move-object/from16 v3, p6\n\n    move-object/from16 v4, p7\n\n    move-object v5, v13\n\n    move-object/from16 v6, p1\n\n    move/from16 v7, p2\n\n    move-object/from16 v10, p8\n\n    move-object/from16 v11, p9\n\n    invoke-direct/range {v0 .. v11}, Lvideo/like/wm0;-><init>(Lvideo/like/jm0;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IIILjava/util/HashMap;Lvideo/like/o7b;)V\n\n    move-object v0, p0\n\n    iget-object v1, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    const/4 v2, 0x1\n\n    invoke-static {v1, v13, v12, v2, v14}, Lvideo/like/cas;->e1(Lvideo/like/ira;Ljava/lang/String;Ljava/lang/String;BLvideo/like/fda;)V\n\n    return-void\n.end method\n\n.method public final s(Lvideo/like/dqa;)V\n    .locals 3\n\n    new-instance v0, Lvideo/like/g0j;\n\n    invoke-direct {v0}, Lvideo/like/g0j;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/g0j;->c:I\n\n    new-instance v1, Lvideo/like/jm0$j;\n\n    invoke-direct {v1, p0, p1}, Lvideo/like/jm0$j;-><init>(Lvideo/like/jm0;Lvideo/like/dqa;)V\n\n    invoke-static {v0}, Lvideo/like/p1l;->y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Lvideo/like/n1l$z;->z()Lvideo/like/n1l;\n\n    move-result-object p1\n\n    iget-object v2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {v2, v0, v1, p1}, Lvideo/like/e5b;->e(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)V\n\n    return-void\n.end method\n\n.method public final t(Ljava/lang/String;Ljava/lang/String;Lvideo/like/lwa;)V\n    .locals 15\n\n    move-object v0, p0\n\n    move-object/from16 v1, p1\n\n    iget-object v2, v0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->l7()Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-static/range {p1 .. p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    const-wide/16 v5, 0x0\n\n    if-nez v4, :cond_1\n\n    const-string v3, "+"\n\n    invoke-virtual {v1, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v3\n\n    if-eqz v3, :cond_0\n\n    const/4 v3, 0x1\n\n    invoke-virtual {v1, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;\n\n    move-result-object v1\n\n    :cond_0\n    :goto_0\n    move-object v9, v1\n\n    goto :goto_1\n\n    :cond_1\n    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v1\n\n    if-eqz v1, :cond_2\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->sc()J\n\n    move-result-wide v7\n\n    cmp-long v1, v7, v5\n\n    if-eqz v1, :cond_2\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    const-string v3, ""\n\n    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->sc()J\n\n    move-result-wide v3\n\n    invoke-virtual {v1, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    goto :goto_0\n\n    :cond_2\n    move-object v9, v3\n\n    :goto_1\n    const-string v1, "AppUMgr:getSaltEncryptPasswd userName="\n\n    const-string v3, "yysdk-app"\n\n    invoke-static {v1, v9, v3}, Lvideo/like/qcp;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    :try_start_0\n    invoke-static {v9}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J\n\n    move-result-wide v5\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    move-wide v11, v5\n\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v1\n\n    const/16 v3, 0xf\n\n    invoke-virtual {v1, v3}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v8\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->D()I\n\n    move-result v10\n\n    new-instance v14, Lvideo/like/jm0$p;\n\n    move-object/from16 v1, p2\n\n    move-object/from16 v2, p3\n\n    invoke-direct {v14, v8, v1, v2}, Lvideo/like/jm0$p;-><init>(Ljava/lang/String;Ljava/lang/String;Lvideo/like/lwa;)V\n\n    iget-object v7, v0, Lvideo/like/jm0;->v:Lvideo/like/ira;\n\n    const/4 v13, 0x1\n\n    invoke-interface/range {v7 .. v14}, Lvideo/like/ira;->R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z\n\n    return-void\n.end method\n\n.method public final u3(Ljava/lang/String;Ljava/lang/String;Lvideo/like/vla;)V\n    .locals 2\n\n    new-instance v0, Lvideo/like/fti;\n\n    invoke-direct {v0}, Lvideo/like/fti;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/eti;->z:I\n\n    iput-object p1, v0, Lvideo/like/fti;->x:Ljava/lang/String;\n\n    iput-object p2, v0, Lvideo/like/fti;->w:Ljava/lang/String;\n\n    new-instance p1, Lvideo/like/jm0$d;\n\n    invoke-direct {p1, p0, p3}, Lvideo/like/jm0$d;-><init>(Lvideo/like/jm0;Lvideo/like/vla;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final va([Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;[Ljava/lang/String;ZLvideo/like/o7b;)V\n    .locals 7\n\n    new-instance v0, Ljava/util/HashMap;\n\n    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V\n\n    new-instance v1, Ljava/util/HashMap;\n\n    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V\n\n    array-length v2, p1\n\n    const/4 v3, 0x0\n\n    const/4 v4, 0x0\n\n    :goto_0\n    if-ge v4, v2, :cond_0\n\n    aget-object v5, p1, v4\n\n    aget-object v6, p2, v4\n\n    invoke-virtual {v0, v5, v6}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    add-int/lit8 v4, v4, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    array-length p1, p3\n\n    :goto_1\n    if-ge v3, p1, :cond_1\n\n    aget-object p2, p3, v3\n\n    aget-object v2, p4, v3\n\n    invoke-virtual {v1, p2, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    add-int/lit8 v3, v3, 0x1\n\n    goto :goto_1\n\n    :cond_1\n    new-instance p1, Lvideo/like/iji;\n\n    invoke-direct {p1}, Lvideo/like/iji;-><init>()V\n\n    iget-object p2, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 p2, 0x30\n\n    iput p2, p1, Lvideo/like/iji;->c:I\n\n    iput-object v0, p1, Lvideo/like/iji;->f:Ljava/util/HashMap;\n\n    iput-object v1, p1, Lvideo/like/iji;->h:Ljava/util/HashMap;\n\n    iput-byte p5, p1, Lvideo/like/iji;->g:B\n\n    new-instance p2, Lvideo/like/xm0;\n\n    invoke-direct {p2, p0, p6}, Lvideo/like/xm0;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p3, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    const/4 p4, 0x1\n\n    invoke-interface {p3, p1, p2, p4}, Lvideo/like/e5b;->H(Lvideo/like/k5b;Lvideo/like/t4m;Z)V\n\n    return-void\n.end method\n\n.method public final xd([Ljava/lang/String;Lvideo/like/lwa;I)V\n    .locals 5\n\n    new-instance v0, Lvideo/like/k5j;\n\n    invoke-direct {v0}, Lvideo/like/k5j;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/k5j;->c:I\n\n    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/k5j;->f:Ljava/util/List;\n\n    int-to-long v1, p3\n\n    const-wide/16 v3, 0x0\n\n    cmp-long p1, v1, v3\n\n    if-eqz p1, :cond_0\n\n    invoke-static {p3}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/k5j;->g:Lsg/bigo/live/uid/Uid;\n\n    :cond_0\n    new-instance p1, Lvideo/like/jm0$n;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$n;-><init>(Lvideo/like/jm0;Lvideo/like/lwa;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n\n.method public final yg(Ljava/util/Map;Lvideo/like/o7b;)V\n    .locals 6\n\n    new-instance v0, Lvideo/like/dmj;\n\n    invoke-direct {v0}, Lvideo/like/dmj;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const/16 v1, 0x30\n\n    iput v1, v0, Lvideo/like/dmj;->c:I\n\n    const-string v1, "local_room_id"\n\n    invoke-interface {p1, v1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v1\n\n    iput-object p1, v0, Lvideo/like/dmj;->f:Ljava/util/Map;\n\n    const-wide/16 v2, 0x0\n\n    if-eqz v1, :cond_0\n\n    :try_start_0\n    check-cast v1, Ljava/lang/String;\n\n    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J\n\n    move-result-wide v4\n\n    iput-wide v4, v0, Lvideo/like/dmj;->g:J\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    iput-wide v2, v0, Lvideo/like/dmj;->g:J\n\n    goto :goto_0\n\n    :cond_0\n    iput-wide v2, v0, Lvideo/like/dmj;->g:J\n\n    :goto_0\n    new-instance p1, Lvideo/like/jm0$m;\n\n    invoke-direct {p1, p0, p2}, Lvideo/like/jm0$m;-><init>(Lvideo/like/jm0;Lvideo/like/o7b;)V\n\n    iget-object p2, p0, Lvideo/like/jm0;->w:Lvideo/like/e5b;\n\n    invoke-interface {p2, v0, p1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    return-void\n.end method\n~~~\n\n## smali_classes3/video/like/cas.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/cas;\n.super Lvideo/like/chb$z;\n\n# interfaces\n.implements Lvideo/like/dsa;\n.implements Lvideo/like/asa$z;\n.implements Lvideo/like/r3b;\n.implements Lvideo/like/doh;\n\n\n# annotations\n.annotation system Ldalvik/annotation/MemberClasses;\n    value = {\n        Lvideo/like/cas$q;\n    }\n.end annotation\n\n\n# static fields\n.field private static final A:J\n\n.field public static B:J\n\n.field public static C:J\n\n.field private static D:I\n\n.field private static E:I\n\n.field private static F:J\n\n.field private static G:J\n\n.field public static t:I\n\n\n# instance fields\n.field private b:Lvideo/like/ira;\n\n.field private c:Lvideo/like/y4o;\n\n.field private d:Lvideo/like/asa;\n\n.field private f:Lvideo/like/k5e;\n\n.field private g:Lvideo/like/w1b;\n\n.field private h:Z\n\n.field private i:Z\n\n.field private final j:Lvideo/like/iy1;\n\n.field private volatile k:Z\n\n.field private l:Z\n\n.field private m:Z\n\n.field private n:Lsg/bigo/titan/y$y;\n\n.field private o:Ljava/lang/Runnable;\n\n.field private p:Ljava/lang/Runnable;\n\n.field private q:Ljava/util/concurrent/atomic/AtomicBoolean;\n\n.field private r:Ljava/lang/Runnable;\n\n.field private s:Z\n\n.field private u:Lvideo/like/asa;\n\n.field private v:Landroid/os/Handler;\n\n.field private w:Lvideo/like/u1i;\n\n.field private x:Landroid/content/Context;\n\n.field private y:Lvideo/like/pl3;\n\n.field private z:Lvideo/like/hbs;\n\n\n# direct methods\n.method static constructor <clinit>()V\n    .locals 3\n\n    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;\n\n    const-wide/16 v1, 0x5\n\n    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J\n\n    move-result-wide v0\n\n    sput-wide v0, Lvideo/like/cas;->A:J\n\n    const-wide/16 v0, -0x1\n\n    sput-wide v0, Lvideo/like/cas;->B:J\n\n    sput-wide v0, Lvideo/like/cas;->C:J\n\n    const/4 v0, 0x3\n\n    sput v0, Lvideo/like/cas;->D:I\n\n    const/4 v0, 0x4\n\n    sput v0, Lvideo/like/cas;->E:I\n\n    return-void\n.end method\n\n.method public constructor <init>(Landroid/content/Context;)V\n    .locals 29\n\n    move-object/from16 v6, p0\n\n    invoke-direct/range {p0 .. p0}, Lvideo/like/chb$z;-><init>()V\n\n    invoke-static {}, Lvideo/like/rh4;->v()Landroid/os/Handler;\n\n    move-result-object v0\n\n    iput-object v0, v6, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    const/4 v0, 0x0\n\n    iput-boolean v0, v6, Lvideo/like/cas;->h:Z\n\n    iput-boolean v0, v6, Lvideo/like/cas;->i:Z\n\n    new-instance v7, Lvideo/like/iy1;\n\n    invoke-direct {v7}, Lvideo/like/iy1;-><init>()V\n\n    iput-object v7, v6, Lvideo/like/cas;->j:Lvideo/like/iy1;\n\n    iput-boolean v0, v6, Lvideo/like/cas;->k:Z\n\n    iput-boolean v0, v6, Lvideo/like/cas;->l:Z\n\n    const/4 v8, 0x1\n\n    iput-boolean v8, v6, Lvideo/like/cas;->m:Z\n\n    new-instance v1, Lvideo/like/cas$x;\n\n    invoke-direct {v1, v6}, Lvideo/like/cas$x;-><init>(Lvideo/like/cas;)V\n\n    iput-object v1, v6, Lvideo/like/cas;->o:Ljava/lang/Runnable;\n\n    new-instance v1, Ljava/util/concurrent/atomic/AtomicBoolean;\n\n    invoke-direct {v1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;-><init>(Z)V\n\n    iput-object v1, v6, Lvideo/like/cas;->q:Ljava/util/concurrent/atomic/AtomicBoolean;\n\n    new-instance v0, Lvideo/like/cas$l;\n\n    invoke-direct {v0, v6}, Lvideo/like/cas$l;-><init>(Lvideo/like/cas;)V\n\n    iput-object v0, v6, Lvideo/like/cas;->r:Ljava/lang/Runnable;\n\n    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v15\n\n    iput-object v15, v6, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    new-instance v5, Lvideo/like/hbs;\n\n    invoke-direct {v5, v15}, Lvideo/like/hbs;-><init>(Landroid/content/Context;)V\n\n    iput-object v5, v6, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    new-instance v4, Lvideo/like/pl3;\n\n    invoke-direct {v4, v15, v5}, Lvideo/like/pl3;-><init>(Landroid/content/Context;Lvideo/like/hbs;)V\n\n    iput-object v4, v6, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v5}, Lvideo/like/hbs;->D()I\n\n    move-result v0\n\n    sput v0, Lvideo/like/cas;->t:I\n\n    invoke-static/range {p1 .. p1}, Lvideo/like/e6b;->x(Landroid/content/Context;)V\n\n    new-instance v0, Lvideo/like/bl0;\n\n    new-instance v27, Lvideo/like/a23;\n\n    invoke-direct/range {v27 .. v27}, Lvideo/like/a23;-><init>()V\n\n    const/16 v23, 0x1\n\n    const/16 v28, 0x1\n\n    const/16 v17, 0xd\n\n    const/16 v18, 0x1217\n\n    const/16 v19, 0x0\n\n    const/16 v20, 0x1\n\n    const/16 v21, 0x1\n\n    const/16 v22, 0x3\n\n    const/16 v24, 0x100\n\n    const-string v25, "video.like.visitor.android"\n\n    move-object/from16 v16, v0\n\n    move-object/from16 v26, v4\n\n    invoke-direct/range {v16 .. v28}, Lvideo/like/bl0;-><init>(ISLjava/lang/String;ZZIZSLjava/lang/String;Lvideo/like/vfa;Lvideo/like/tea;Z)V\n\n    new-instance v1, Lvideo/like/std$z;\n\n    invoke-direct {v1}, Lvideo/like/std$z;-><init>()V\n\n    new-instance v2, Lvideo/like/jjp;\n\n    invoke-direct {v2}, Lvideo/like/jjp;-><init>()V\n\n    invoke-virtual {v1, v2}, Lvideo/like/std$z;->y(Lvideo/like/jjp;)V\n\n    new-instance v2, Lvideo/like/vtd;\n\n    invoke-direct {v2}, Lvideo/like/vtd;-><init>()V\n\n    iput-object v2, v1, Lvideo/like/std$z;->u:Lvideo/like/vtd;\n\n    new-instance v2, Lvideo/like/zdk;\n\n    invoke-direct {v2}, Ljava/lang/Object;-><init>()V\n\n    iput-object v2, v1, Lvideo/like/std$z;->x:Lvideo/like/zdk;\n\n    new-instance v2, Lvideo/like/yas;\n\n    invoke-direct {v2, v6}, Lvideo/like/yas;-><init>(Lvideo/like/cas;)V\n\n    iput-object v2, v1, Lvideo/like/std$z;->y:Lvideo/like/rd7;\n\n    iput-object v0, v1, Lvideo/like/std$z;->v:Lvideo/like/bl0;\n\n    invoke-static {}, Lvideo/like/e2l;->y()Z\n\n    move-result v0\n\n    iput-boolean v0, v1, Lvideo/like/std$z;->w:Z\n\n    invoke-virtual {v1}, Lvideo/like/std$z;->z()Lvideo/like/std;\n\n    move-result-object v0\n\n    invoke-static {}, Lvideo/like/kjp;->z()Lvideo/like/kjp;\n\n    move-result-object v1\n\n    invoke-static {}, Lvideo/like/e2l;->z()I\n\n    move-result v2\n\n    invoke-virtual {v1, v2}, Lvideo/like/kjp;->w(I)V\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    const-string v2, "initLbsLinkd, isEnableProtoX :"\n\n    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-static {}, Lvideo/like/e2l;->y()Z\n\n    move-result v2\n\n    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    const-string v2, "YYClient"\n\n    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;\n\n    move-result-object v1\n\n    invoke-virtual {v1, v0}, Lsg/bigo/titan/w;->c(Lvideo/like/std;)Lvideo/like/qtd;\n\n    move-result-object v0\n\n    move-object v1, v0\n\n    check-cast v1, Lsg/bigo/titan/y$y;\n\n    iput-object v1, v6, Lvideo/like/cas;->n:Lsg/bigo/titan/y$y;\n\n    invoke-virtual {v5}, Lvideo/like/hbs;->D()I\n\n    move-result v1\n\n    invoke-static {v1}, Lsg/bigo/live/storage/x;->e(I)V\n\n    invoke-virtual {v5}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v1\n\n    invoke-static {v1}, Lsg/bigo/live/storage/x;->i(Z)V\n\n    sget v1, Lvideo/like/cas;->D:I\n\n    sget v2, Lvideo/like/cas;->E:I\n\n    sput v1, Lvideo/like/mja;->z:I\n\n    sput v2, Lvideo/like/mja;->y:I\n\n    invoke-static {}, Lvideo/like/o3l;->a()Lvideo/like/o3l;\n\n    move-result-object v1\n\n    invoke-virtual {v5}, Lvideo/like/hbs;->l()Lcom/yy/sdk/config/NetworkData;\n\n    move-result-object v2\n\n    invoke-virtual {v1, v15, v2}, Lvideo/like/o3l;->g(Landroid/content/Context;Lcom/yy/sdk/config/NetworkData;)V\n\n    invoke-interface {v0}, Lvideo/like/qtd;->h()Lvideo/like/ira;\n\n    move-result-object v14\n\n    iput-object v14, v6, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-interface {v0}, Lvideo/like/qtd;->o()Lvideo/like/asa;\n\n    move-result-object v3\n\n    iput-object v3, v6, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    new-instance v2, Lvideo/like/y4o;\n\n    invoke-direct {v2, v15, v3}, Lvideo/like/y4o;-><init>(Landroid/content/Context;Lvideo/like/asa;)V\n\n    iput-object v2, v6, Lvideo/like/cas;->c:Lvideo/like/y4o;\n\n    invoke-static {v2}, Lvideo/like/grp;->w(Lvideo/like/y4o;)V\n\n    invoke-interface {v3, v2}, Lvideo/like/asa;->Q1(Lvideo/like/y4o;)V\n\n    invoke-interface {v3, v6}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V\n\n    invoke-interface {v3, v6}, Lvideo/like/asa;->U1(Lvideo/like/cas;)V\n\n    const/16 v0, 0x4c8\n\n    filled-new-array {v0}, [I\n\n    move-result-object v0\n\n    const/4 v1, 0x7\n\n    new-array v1, v1, [I\n\n    fill-array-data v1, :array_0\n\n    invoke-interface {v3, v0, v1}, Lvideo/like/asa;->O1([I[I)V\n\n    const v0, 0x17771d\n\n    filled-new-array {v0}, [I\n\n    move-result-object v0\n\n    invoke-interface {v3, v0}, Lvideo/like/asa;->Y1([I)V\n\n    invoke-interface {v3, v8}, Lvideo/like/asa;->W1(Z)V\n\n    const-class v0, Lvideo/like/sp9;\n\n    invoke-static {v0}, Lvideo/like/s7n;->z(Ljava/lang/Class;)Lvideo/like/p9b;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/sp9;\n\n    invoke-interface {v0}, Lvideo/like/sp9;->j()Lvideo/like/t2i;\n\n    move-result-object v0\n\n    invoke-interface {v3, v0}, Lvideo/like/asa;->c2(Lvideo/like/t2i;)V\n\n    iput-object v3, v6, Lvideo/like/cas;->d:Lvideo/like/asa;\n\n    new-instance v0, Lvideo/like/u1l;\n\n    invoke-direct {v0, v3}, Lvideo/like/u1l;-><init>(Lvideo/like/e5b;)V\n\n    invoke-static {}, Lvideo/like/zv1;->u()Lvideo/like/zv1;\n\n    move-result-object v0\n\n    invoke-virtual/range {p1 .. p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v1\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {}, Lvideo/like/aw1;->z()Lvideo/like/aw1;\n\n    move-result-object v0\n\n    invoke-virtual {v0, v1, v3, v3, v4}, Lvideo/like/aw1;->x(Landroid/content/Context;Lvideo/like/asa;Lvideo/like/asa;Lvideo/like/pl3;)V\n\n    new-instance v0, Lvideo/like/k5e;\n\n    invoke-direct {v0, v15, v3, v4, v2}, Lvideo/like/k5e;-><init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lvideo/like/fbb;)V\n\n    iput-object v0, v6, Lvideo/like/cas;->f:Lvideo/like/k5e;\n\n    invoke-interface {v3, v0}, Lvideo/like/asa;->V1(Lvideo/like/k5e;)V\n\n    new-instance v0, Lvideo/like/cas$z;\n\n    invoke-direct {v0}, Ljava/lang/Object;-><init>()V\n\n    new-instance v1, Lvideo/like/cas$y;\n\n    invoke-direct {v1, v6}, Lvideo/like/cas$y;-><init>(Lvideo/like/cas;)V\n\n    invoke-static {v15, v2, v0, v1}, Lvideo/like/q8n;->o(Landroid/content/Context;Lvideo/like/y4o;Lvideo/like/q8n$x;Lvideo/like/q8n$y;)V\n\n    new-instance v0, Lvideo/like/fbs;\n\n    invoke-direct {v0, v6}, Lvideo/like/fbs;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/hra;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/gbs;\n\n    invoke-direct {v0, v6}, Lvideo/like/gbs;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/zra;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/s9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/s9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/ebb;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/jm0;\n\n    move-object v9, v0\n\n    move-object v10, v15\n\n    move-object v11, v5\n\n    move-object v12, v4\n\n    move-object v13, v3\n\n    invoke-direct/range {v9 .. v14}, Lvideo/like/jm0;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/vfa;Lvideo/like/e5b;Lvideo/like/ira;)V\n\n    const-class v1, Lvideo/like/mba;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V\n\n    new-instance v0, Lvideo/like/t9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/t9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/rja;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/u9s;\n\n    invoke-direct {v0}, Ljava/lang/Object;-><init>()V\n\n    const-class v1, Lsg/bigo/live/manager/statistic/IStatisticManager;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v9, Lsg/bigo/sdk/message/service/i;\n\n    const/4 v10, 0x1\n\n    move-object v0, v9\n\n    move-object v1, v15\n\n    move-object v13, v2\n\n    move-object v2, v4\n\n    move-object v14, v3\n\n    move-object v12, v4\n\n    move-object/from16 v4, p0\n\n    move-object v11, v5\n\n    move v5, v10\n\n    invoke-direct/range {v0 .. v5}, Lsg/bigo/sdk/message/service/i;-><init>(Landroid/content/Context;Lvideo/like/vfa;Lvideo/like/asa;Lvideo/like/r3b;B)V\n\n    new-instance v0, Lvideo/like/u1i;\n\n    invoke-direct {v0, v15, v14, v12, v9}, Lvideo/like/u1i;-><init>(Landroid/content/Context;Lvideo/like/e5b;Lvideo/like/vfa;Lsg/bigo/sdk/message/service/i;)V\n\n    iput-object v0, v6, Lvideo/like/cas;->w:Lvideo/like/u1i;\n\n    const-class v0, Lsg/bigo/sdk/message/service/z;\n\n    invoke-virtual {v7, v0, v9}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V\n\n    new-instance v0, Lvideo/like/v9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/v9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/a6b;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/g3k;\n\n    invoke-direct {v0, v15, v11, v14}, Lvideo/like/g3k;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V\n\n    const-class v1, Lvideo/like/p2b;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V\n\n    new-instance v0, Lvideo/like/w9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/w9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/vpa;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/x9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/x9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/ncb;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/y9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/y9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/hua;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/z9s;\n\n    invoke-direct {v0, v6}, Lvideo/like/z9s;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lsg/bigo/live/manager/setting/ISettingManager;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/aas;\n\n    invoke-direct {v0, v6}, Lvideo/like/aas;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/nsa;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/bas;\n\n    invoke-direct {v0, v6}, Lvideo/like/bas;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/uea;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/vw7;\n\n    invoke-direct {v0, v15, v11, v14}, Lvideo/like/vw7;-><init>(Landroid/content/Context;Lvideo/like/hbs;Lvideo/like/e5b;)V\n\n    const-class v1, Lvideo/like/yja;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V\n\n    new-instance v0, Lvideo/like/das;\n\n    invoke-direct {v0, v6}, Lvideo/like/das;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/wgb;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/lem;\n\n    invoke-direct {v0, v12, v14}, Lvideo/like/lem;-><init>(Lvideo/like/vfa;Lvideo/like/asa;)V\n\n    const-class v1, Lvideo/like/f8b;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V\n\n    new-instance v0, Lvideo/like/eas;\n\n    invoke-direct {v0, v6}, Lvideo/like/eas;-><init>(Lvideo/like/cas;)V\n\n    const-class v1, Lvideo/like/gua;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    invoke-static {}, Lvideo/like/zv1;->u()Lvideo/like/zv1;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {}, Lvideo/like/aw1;->z()Lvideo/like/aw1;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lvideo/like/aw1;->y()Lvideo/like/kcl;\n\n    move-result-object v0\n\n    const-class v1, Lvideo/like/b6b;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->z(Ljava/lang/Class;Landroid/os/IBinder;)V\n\n    new-instance v0, Lvideo/like/fas;\n\n    invoke-direct {v0, v6}, Lvideo/like/fas;-><init>(Lvideo/like/cas;)V\n\n    const-class v2, Lvideo/like/dhb;\n\n    invoke-virtual {v7, v2, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/gas;\n\n    invoke-direct {v0, v6}, Lvideo/like/gas;-><init>(Lvideo/like/cas;)V\n\n    const-class v2, Lvideo/like/opa;\n\n    invoke-virtual {v7, v2, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/has;\n\n    invoke-direct {v0, v6}, Lvideo/like/has;-><init>(Lvideo/like/cas;)V\n\n    const-class v2, Lvideo/like/npa;\n\n    invoke-virtual {v7, v2, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/ias;\n\n    invoke-direct {v0}, Ljava/lang/Object;-><init>()V\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/jas;\n\n    invoke-direct {v0}, Ljava/lang/Object;-><init>()V\n\n    const-class v1, Lvideo/like/l6b;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    sget v0, Lvideo/like/dt1;->w:I\n\n    new-instance v0, Lvideo/like/kas;\n\n    invoke-direct {v0}, Ljava/lang/Object;-><init>()V\n\n    const-class v1, Lvideo/like/i9b;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    new-instance v0, Lvideo/like/las;\n\n    invoke-direct {v0}, Ljava/lang/Object;-><init>()V\n\n    const-class v1, Lcom/yy/sdk/multiaccount/z;\n\n    invoke-virtual {v7, v1, v0}, Lvideo/like/iy1;->y(Ljava/lang/Class;Lvideo/like/s6n;)V\n\n    invoke-static {}, Lvideo/like/w1l;->A()Lvideo/like/w1l;\n\n    move-result-object v9\n\n    invoke-static {}, Lvideo/like/rh4;->a()Landroid/os/Handler;\n\n    move-result-object v0\n\n    move-object v10, v15\n\n    move-object v11, v12\n\n    move-object v1, v12\n\n    move-object v12, v14\n\n    move-object v2, v14\n\n    move-object v14, v0\n\n    invoke-virtual/range {v9 .. v14}, Lvideo/like/w1l;->t(Landroid/content/Context;Lvideo/like/pl3;Lvideo/like/asa;Lvideo/like/y4o;Landroid/os/Handler;)V\n\n    invoke-static {}, Lvideo/like/w1l;->A()Lvideo/like/w1l;\n\n    move-result-object v0\n\n    sget-object v3, Lvideo/like/ibs;->w:Landroid/util/SparseBooleanArray;\n\n    sget-object v4, Lvideo/like/ibs;->v:Landroid/util/SparseBooleanArray;\n\n    invoke-virtual {v0, v3, v4}, Lvideo/like/w1l;->M(Landroid/util/SparseBooleanArray;Landroid/util/SparseBooleanArray;)V\n\n    invoke-static {}, Lvideo/like/w1l;->A()Lvideo/like/w1l;\n\n    move-result-object v0\n\n    invoke-interface {v2, v0}, Lvideo/like/asa;->b2(Lvideo/like/dsa;)V\n\n    invoke-virtual {v1}, Lvideo/like/pl3;->H()I\n\n    move-result v0\n\n    invoke-interface {v2}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v1\n\n    invoke-static {v15, v0, v1}, Lvideo/like/ibs;->x(Landroid/content/Context;IZ)V\n\n    new-instance v0, Lvideo/like/w1b;\n\n    invoke-direct {v0, v2, v2}, Lvideo/like/w1b;-><init>(Lvideo/like/e5b;Lvideo/like/asa;)V\n\n    iput-object v0, v6, Lvideo/like/cas;->g:Lvideo/like/w1b;\n\n    sput-object v2, Lsg/bigo/sdk/network/linkd/PushPingJobService;->x:Lvideo/like/asa;\n\n    invoke-static {}, Lsg/bigo/sdk/network/extra/NetworkReceiver;->w()Lsg/bigo/sdk/network/extra/NetworkReceiver;\n\n    move-result-object v0\n\n    invoke-virtual {v0, v6}, Lsg/bigo/sdk/network/extra/NetworkReceiver;->x(Lvideo/like/doh;)V\n\n    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;\n\n    move-result-object v0\n\n    sget-object v1, Lsg/bigo/core/task/TaskType;->IO:Lsg/bigo/core/task/TaskType;\n\n    new-instance v2, Lvideo/like/z4o;\n\n    invoke-direct {v2, v6, v8}, Lvideo/like/z4o;-><init>(Ljava/lang/Object;I)V\n\n    invoke-virtual {v0, v1, v2}, Lsg/bigo/core/task/AppExecutors;->a(Lsg/bigo/core/task/TaskType;Ljava/lang/Runnable;)Lvideo/like/yio;\n\n    return-void\n\n    :array_0\n    .array-data 4\n        0x31c8\n        0xd68c\n        0x242489\n        0xf6a1d\n        0x55a0\n        0x2a0\n        0x1e5a0\n    .end array-data\n.end method\n\n.method static bridge synthetic A(Lvideo/like/cas;)Lvideo/like/pl3;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    return-object p0\n.end method\n\n.method static bridge synthetic A0(Lvideo/like/cas;)Landroid/os/IBinder;\n    .locals 1\n\n    const-class v0, Lsg/bigo/live/manager/setting/ISettingManager;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object p0\n\n    check-cast p0, Landroid/os/IBinder;\n\n    return-object p0\n.end method\n\n.method static bridge synthetic B(Lvideo/like/cas;)Lvideo/like/ira;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    return-object p0\n.end method\n\n.method static bridge synthetic C(Lvideo/like/cas;)Lvideo/like/asa;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    return-object p0\n.end method\n\n.method static bridge synthetic C0(Landroid/os/Bundle;Ljava/lang/String;Lvideo/like/zua;Lvideo/like/cas;)V\n    .locals 0\n\n    invoke-direct {p3, p0, p1, p2}, Lvideo/like/cas;->n1(Landroid/os/Bundle;Ljava/lang/String;Lvideo/like/zua;)V\n\n    return-void\n.end method\n\n.method private C1(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;[BLjava/lang/String;Ljava/lang/Short;Lvideo/like/fda;)V\n    .locals 16\n\n    move-object/from16 v0, p0\n\n    iget-object v1, v0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    if-eqz v1, :cond_0\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v2\n\n    if-eqz v2, :cond_0\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v3\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v5\n\n    iget-object v8, v0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual/range {p7 .. p7}, Ljava/lang/Short;->shortValue()S\n\n    move-result v14\n\n    iget-object v6, v0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    const-string v15, ""\n\n    move-object/from16 v4, p1\n\n    move-object/from16 v7, p8\n\n    move-object/from16 v9, p2\n\n    move/from16 v10, p3\n\n    move-object/from16 v11, p4\n\n    move-object/from16 v12, p6\n\n    move-object/from16 v13, p5\n\n    invoke-interface/range {v3 .. v15}, Lvideo/like/zva;->x(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;[BSLjava/lang/String;)Lvideo/like/xtd;\n\n    move-result-object v2\n\n    invoke-interface {v1, v2}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z\n\n    :cond_0\n    return-void\n.end method\n\n.method static E0(Lvideo/like/cas;)V\n    .locals 3\n\n    iget-object v0, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    const-string v0, "protocol_partial_config"\n\n    invoke-static {v0}, Lsg/bigo/core/pref/MultiprocessSharedPreferences;->z(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object v0\n\n    const-string v1, "protocol_partial_size"\n\n    const/4 v2, 0x6\n\n    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Lvideo/like/cas;->K2(I)V\n\n    const/16 v0, 0x8\n\n    invoke-virtual {p0, v0}, Lvideo/like/cas;->I2(I)V\n\n    return-void\n.end method\n\n.method static bridge synthetic H(Lvideo/like/cas;)Lvideo/like/fbb;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->c:Lvideo/like/y4o;\n\n    return-object p0\n.end method\n\n.method static H0(Lvideo/like/cas;)V\n    .locals 9\n\n    iget-object v0, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    const-string v0, "c_w_f_n"\n\n    invoke-static {v0}, Lsg/bigo/core/pref/MultiprocessSharedPreferences;->z(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object v0\n\n    const/16 v1, 0xb\n\n    new-array v2, v1, [I\n\n    const v3, 0x17771d\n\n    const/4 v4, 0x0\n\n    aput v3, v2, v4\n\n    const v3, 0xca31d\n\n    const/4 v5, 0x1\n\n    aput v3, v2, v5\n\n    const v3, 0xc3d1d\n\n    const/4 v5, 0x2\n\n    aput v3, v2, v5\n\n    const/4 v3, 0x3\n\n    const v6, 0x1b5b1d\n\n    aput v6, v2, v3\n\n    const/4 v3, 0x4\n\n    const v6, 0xc8f1d\n\n    aput v6, v2, v3\n\n    const/4 v3, 0x5\n\n    const v6, 0x1b941d\n\n    aput v6, v2, v3\n\n    const/4 v3, 0x6\n\n    const v6, 0x1bd51d\n\n    aput v6, v2, v3\n\n    const/4 v3, 0x7\n\n    const v6, 0xc88b\n\n    aput v6, v2, v3\n\n    const/16 v3, 0x8\n\n    const v6, 0xcc8b\n\n    aput v6, v2, v3\n\n    const/16 v3, 0x9\n\n    const v6, 0xb6189\n\n    aput v6, v2, v3\n\n    const/16 v3, 0xa\n\n    const v6, 0x10e17\n\n    aput v6, v2, v3\n\n    const v3, 0xca11d\n\n    aput v3, v2, v5\n\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V\n\n    const/4 v5, 0x0\n\n    :goto_0\n    if-ge v5, v1, :cond_1\n\n    aget v6, v2, v5\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->length()I\n\n    move-result v7\n\n    if-lez v7, :cond_0\n\n    const-string v7, ","\n\n    invoke-virtual {v3, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    :cond_0\n    new-instance v7, Ljava/lang/StringBuilder;\n\n    const-string v8, ""\n\n    invoke-direct {v7, v8}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v6\n\n    invoke-virtual {v3, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    add-int/lit8 v5, v5, 0x1\n\n    goto :goto_0\n\n    :cond_1\n    const-string v1, "key_xcp_p0_protos"\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-virtual {p0, v1}, Lvideo/like/cas;->j3(Ljava/lang/String;)V\n\n    const-string v1, "key_xcp_enable"\n\n    invoke-interface {v0, v1, v4}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z\n\n    move-result v0\n\n    iget-object p0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p0, v0}, Lvideo/like/asa;->I1(Z)V\n\n    return-void\n.end method\n\n.method private H1(Lvideo/like/zua;ZILjava/lang/String;)V\n    .locals 8\n\n    const/4 v5, 0x0\n\n    const-string v6, ""\n\n    const/4 v7, 0x0\n\n    move-object v0, p0\n\n    move-object v1, p1\n\n    move v2, p2\n\n    move v3, p3\n\n    move-object v4, p4\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    return-void\n.end method\n\n.method static bridge synthetic J(Lvideo/like/cas;)V\n    .locals 1\n\n    const/4 v0, 0x0\n\n    iput-boolean v0, p0, Lvideo/like/cas;->k:Z\n\n    return-void\n.end method\n\n.method static bridge synthetic K(Lvideo/like/cas;)V\n    .locals 1\n\n    const/4 v0, 0x0\n\n    iput-boolean v0, p0, Lvideo/like/cas;->i:Z\n\n    return-void\n.end method\n\n.method static bridge synthetic K0(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;[BLjava/lang/String;Ljava/lang/Short;Lvideo/like/fda;)V\n    .locals 0\n\n    invoke-direct/range {p0 .. p8}, Lvideo/like/cas;->C1(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;[BLjava/lang/String;Ljava/lang/Short;Lvideo/like/fda;)V\n\n    return-void\n.end method\n\n.method static bridge synthetic L0(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V\n    .locals 0\n\n    invoke-direct {p3, p2, p4, p0, p1}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    return-void\n.end method\n\n.method static bridge synthetic M(Lvideo/like/cas;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;)V\n    .locals 0\n\n    invoke-direct/range {p0 .. p6}, Lvideo/like/cas;->V0(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;)V\n\n    return-void\n.end method\n\n.method static bridge synthetic N(Lvideo/like/cas;Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BLjava/lang/String;Ljava/lang/String;II)V\n    .locals 16\n\n    const/4 v14, 0x0\n\n    const/4 v15, 0x0\n\n    const-wide/16 v4, 0x0\n\n    const/4 v8, 0x0\n\n    const/4 v9, -0x1\n\n    const/16 v10, 0x8\n\n    const/4 v13, 0x0\n\n    move-object/from16 v0, p0\n\n    move-object/from16 v1, p1\n\n    move-object/from16 v2, p2\n\n    move-object/from16 v3, p3\n\n    move-object/from16 v6, p4\n\n    move-object/from16 v7, p5\n\n    move/from16 v11, p6\n\n    move/from16 v12, p7\n\n    invoke-direct/range {v0 .. v15}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    return-void\n.end method\n\n.method private N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n    .locals 6\n\n    if-eqz p2, :cond_0\n\n    :try_start_0\n    invoke-interface {p1, p7}, Lvideo/like/zua;->f4(Ljava/util/Map;)V\n\n    goto :goto_1\n\n    :catch_0\n    move-exception p1\n\n    move-object p4, p1\n\n    goto :goto_0\n\n    :cond_0\n    move-object v0, p1\n\n    move v1, p3\n\n    move v2, p5\n\n    move-object v3, p4\n\n    move-object v4, p6\n\n    move-object v5, p7\n\n    invoke-interface/range {v0 .. v5}, Lvideo/like/zua;->Wc(IZLjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_1\n    .catch Ljava/lang/NullPointerException; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_1\n\n    :goto_0\n    iget-object p2, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    const-string p3, "YYClient_NullPointerException"\n\n    const/4 p5, 0x0\n\n    const-wide/16 p6, -0x1\n\n    invoke-static/range {p2 .. p7}, Lcom/yy/iheima/h;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/NullPointerException;Ljava/lang/String;J)V\n\n    :catch_1\n    :goto_1\n    return-void\n.end method\n\n.method static O(JLjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;[B)V\n    .locals 9\n\n    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;\n\n    invoke-direct {p4, v0, p3}, Lvideo/like/cas;->U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/4 v1, 0x2\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v3\n\n    new-instance v8, Lvideo/like/oas;\n\n    invoke-direct {v8, p4, v3, p3}, Lvideo/like/oas;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    iget-object v2, p4, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    move-object v4, p2\n\n    move-wide v5, p0\n\n    move-object v7, p5\n\n    invoke-interface/range {v2 .. v8}, Lvideo/like/ira;->p(Ljava/lang/String;Ljava/lang/String;J[BLvideo/like/fda;)Z\n\n    :goto_0\n    return-void\n.end method\n\n.method static bridge synthetic O0(Lvideo/like/cas;Lvideo/like/zua;ILjava/lang/String;Ljava/lang/String;Ljava/util/Map;)V\n    .locals 8\n\n    const/4 v2, 0x0\n\n    const/4 v5, 0x0\n\n    move-object v0, p0\n\n    move-object v1, p1\n\n    move v3, p2\n\n    move-object v4, p3\n\n    move-object v6, p4\n\n    move-object v7, p5\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    return-void\n.end method\n\n.method static Q(JLjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;[B)V\n    .locals 16\n\n    invoke-virtual/range {p4 .. p4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->DEVICE_VERIFY:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    sget-object v0, Lcom/yy/iheima/outlets/PinCodeType;->PIN_CODE:Lcom/yy/iheima/outlets/PinCodeType;\n\n    invoke-virtual {v0}, Lcom/yy/iheima/outlets/PinCodeType;->getValue()I\n\n    move-result v12\n\n    const/4 v14, 0x0\n\n    const/4 v15, 0x0\n\n    const/4 v6, 0x0\n\n    const/4 v8, 0x0\n\n    const/4 v9, -0x1\n\n    const/4 v10, 0x0\n\n    const/4 v11, 0x0\n\n    const/4 v13, 0x0\n\n    move-object/from16 v0, p4\n\n    move-object/from16 v2, p3\n\n    move-object/from16 v3, p5\n\n    move-wide/from16 v4, p0\n\n    move-object/from16 v7, p2\n\n    invoke-direct/range {v0 .. v15}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    return-void\n.end method\n\n.method static Q0(Lvideo/like/cas;Lvideo/like/zua;ZILjava/lang/String;Ljava/lang/String;)V\n    .locals 8\n\n    const/4 v7, 0x0\n\n    const/4 v5, 0x0\n\n    move-object v0, p0\n\n    move-object v1, p1\n\n    move v2, p2\n\n    move v3, p3\n\n    move-object v4, p4\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    return-void\n.end method\n\n.method static S(Lvideo/like/cas;Lvideo/like/zua;)V\n    .locals 18\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "1k_"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    move-object/from16 v1, p0\n\n    iget-object v2, v1, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v2}, Lvideo/like/l95;->y(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v8\n\n    sget-object v3, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->ONE_KEY_REGISTER:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    sget-object v0, Lcom/yy/iheima/outlets/PinCodeType;->PIN_CODE:Lcom/yy/iheima/outlets/PinCodeType;\n\n    invoke-virtual {v0}, Lcom/yy/iheima/outlets/PinCodeType;->getValue()I\n\n    move-result v14\n\n    const/16 v16, 0x0\n\n    const/16 v17, 0x0\n\n    const/4 v5, 0x0\n\n    const-wide/16 v6, 0x0\n\n    const/4 v9, 0x0\n\n    const/4 v10, 0x0\n\n    const/4 v11, -0x1\n\n    const/4 v12, 0x0\n\n    const/4 v13, 0x0\n\n    const/4 v15, 0x0\n\n    move-object/from16 v2, p0\n\n    move-object/from16 v4, p1\n\n    invoke-direct/range {v2 .. v17}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    return-void\n.end method\n\n.method private S0()V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v0}, Lvideo/like/pl3;->u()Lvideo/like/ul0;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    iget-object v0, p0, Lvideo/like/cas;->r:Ljava/lang/Runnable;\n\n    iget-object v1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {v1, v0}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    const-string v0, "checkLinkDelayClose"\n\n    invoke-virtual {p0, v0}, Lvideo/like/cas;->M2(Ljava/lang/String;)V\n\n    :cond_0\n    return-void\n.end method\n\n.method static U(Lvideo/like/cas;Lvideo/like/zua;Ljava/lang/String;Ljava/lang/String;I)V\n    .locals 16\n\n    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PASSWD:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    move/from16 v0, p4\n\n    int-to-short v8, v0\n\n    sget-object v0, Lcom/yy/iheima/outlets/PinCodeType;->PIN_CODE:Lcom/yy/iheima/outlets/PinCodeType;\n\n    invoke-virtual {v0}, Lcom/yy/iheima/outlets/PinCodeType;->getValue()I\n\n    move-result v12\n\n    const/4 v14, 0x0\n\n    const/4 v15, 0x0\n\n    const/4 v3, 0x0\n\n    const-wide/16 v4, 0x0\n\n    const/4 v9, -0x1\n\n    const/4 v10, 0x2\n\n    const/4 v11, 0x0\n\n    const/4 v13, 0x0\n\n    move-object/from16 v0, p0\n\n    move-object/from16 v2, p1\n\n    move-object/from16 v6, p2\n\n    move-object/from16 v7, p3\n\n    invoke-direct/range {v0 .. v15}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    return-void\n.end method\n\n.method public static U0(Landroid/content/Context;ILjava/lang/String;J)V\n    .locals 2\n\n    new-instance v0, Ljava/io/File;\n\n    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;\n\n    move-result-object p0\n\n    const-string v1, "K979I2334C004K234E2546D"\n\n    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V\n\n    :try_start_0\n    invoke-virtual {v0}, Ljava/io/File;->createNewFile()Z\n\n    new-instance p0, Ljava/io/PrintWriter;\n\n    invoke-direct {p0, v0}, Ljava/io/PrintWriter;-><init>(Ljava/io/File;)V\n\n    invoke-virtual {p0, p1}, Ljava/io/PrintWriter;->println(I)V\n\n    invoke-virtual {p0, p3, p4}, Ljava/io/PrintWriter;->println(J)V\n\n    invoke-virtual {p0, p2}, Ljava/io/PrintWriter;->println(Ljava/lang/String;)V\n\n    invoke-virtual {p0}, Ljava/io/PrintWriter;->flush()V\n\n    invoke-virtual {p0}, Ljava/io/PrintWriter;->close()V\n    :try_end_0\n    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    return-void\n.end method\n\n.method private U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n    .locals 4\n\n    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z\n\n    move-result p1\n\n    const/4 v0, 0x0\n\n    const-string v1, "like-biz"\n\n    const/4 v2, 0x0\n\n    if-nez p1, :cond_0\n\n    invoke-static {}, Lm/x/common/utils/Utils;->M()Z\n\n    move-result p1\n\n    if-nez p1, :cond_0\n\n    const-string p1, "[client]login fail due to no network."\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 p1, 0x2\n\n    invoke-direct {p0, p2, v2, p1, v0}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    return v2\n\n    :cond_0\n    iget-object p1, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p1}, Lvideo/like/e5b;->isConnecting()Z\n\n    move-result p1\n\n    if-eqz p1, :cond_1\n\n    const-string p1, "[client]linkd is connecting, wait for the response."\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 p1, 0x5\n\n    invoke-direct {p0, p2, v2, p1, v0}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    return v2\n\n    :cond_1\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    if-eqz p1, :cond_2\n\n    iget-object v3, p0, Lvideo/like/cas;->p:Ljava/lang/Runnable;\n\n    invoke-virtual {p1, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V\n\n    :cond_2\n    invoke-direct {p0, p2}, Lvideo/like/cas;->q3(Lvideo/like/zua;)V\n\n    iget-boolean p1, p0, Lvideo/like/cas;->k:Z\n\n    const/4 v3, 0x1\n\n    if-eqz p1, :cond_3\n\n    const-string p1, "[client] can not start new login request"\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-direct {p0, p2, v2, v3, v0}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    return v2\n\n    :cond_3\n    iput-boolean v3, p0, Lvideo/like/cas;->k:Z\n\n    iget-object p1, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {p1}, Lvideo/like/hbs;->Z1()Z\n\n    move-result p1\n\n    iput-boolean p1, p0, Lvideo/like/cas;->m:Z\n\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    const-string p2, "prepareStartLogin mIsLoginFromVisitor:"\n\n    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    iget-boolean p2, p0, Lvideo/like/cas;->m:Z\n\n    const-string v0, "YYClient"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/of;->y(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return v3\n.end method\n\n.method private V0(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;)V\n    .locals 9\n\n    const-string v0, "doLbsSucceedAccountChanged onOpSuccess, accountChanged="\n\n    const-string v1, "like-biz"\n\n    invoke-static {v0, v1, p1}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V\n\n    if-eqz p1, :cond_0\n\n    new-instance p1, Lvideo/like/cas$a;\n\n    move-object v2, p1\n\n    move-object v3, p2\n\n    move-object v4, p3\n\n    move-object v5, p4\n\n    move-object v6, p5\n\n    move-object v7, p6\n\n    move-object v8, p0\n\n    invoke-direct/range {v2 .. v8}, Lvideo/like/cas$a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;Lvideo/like/cas;)V\n\n    iget-object p2, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p2, p1}, Lvideo/like/asa;->T1(Lvideo/like/fda;)V\n\n    goto :goto_0\n\n    :cond_0\n    new-instance p1, Lvideo/like/r9s;\n\n    move-object v0, p1\n\n    move-object v1, p2\n\n    move-object v2, p4\n\n    move-object v3, p3\n\n    move-object v4, p5\n\n    move-object v5, p6\n\n    move-object v6, p0\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/r9s;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;Lvideo/like/cas;)V\n\n    iget-object p3, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p3, p2, p1}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V\n\n    :goto_0\n    return-void\n.end method\n\n.method private V1()V\n    .locals 2\n\n    const-class v0, Lvideo/like/uea;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/y13;\n\n    if-eqz v0, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/y13;->reset()V\n\n    :cond_0\n    const-class v0, Lvideo/like/p2b;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/g3k;\n\n    if-eqz v0, :cond_1\n\n    sget-object v0, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;\n\n    const-string v1, "service_payment_pref"\n\n    invoke-virtual {v0, v1}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object v0\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;\n\n    move-result-object v0\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V\n\n    :cond_1\n    const-class v0, Lvideo/like/ncb;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/bfp;\n\n    if-eqz v0, :cond_2\n\n    sget-object v0, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;\n\n    const-string v1, "service_ticket_pref"\n\n    invoke-virtual {v0, v1}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object v0\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;\n\n    move-result-object v0\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->apply()V\n\n    :cond_2\n    const-class v0, Lsg/bigo/live/manager/setting/ISettingManager;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lsg/bigo/live/manager/setting/v;\n\n    const-class v0, Lsg/bigo/sdk/message/service/z;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lsg/bigo/sdk/message/service/i;\n\n    if-eqz v0, :cond_3\n\n    invoke-virtual {v0}, Lsg/bigo/sdk/message/service/i;->reset()V\n\n    :cond_3\n    return-void\n.end method\n\n.method static X(Lvideo/like/cas;Lvideo/like/zua;J[BBZZIIBIZ)V\n    .locals 28\n\n    move/from16 v0, p8\n\n    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    if-eqz p7, :cond_0\n\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PINCODE_RESET:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    int-to-short v8, v0\n\n    const/4 v9, -0x1\n\n    const/4 v11, 0x0\n\n    const/4 v6, 0x0\n\n    const/4 v7, 0x0\n\n    move-object/from16 v0, p0\n\n    move-object/from16 v2, p1\n\n    move-object/from16 v3, p4\n\n    move-wide/from16 v4, p2\n\n    move/from16 v10, p5\n\n    move/from16 v12, p9\n\n    move/from16 v13, p10\n\n    move/from16 v14, p11\n\n    move/from16 v15, p12\n\n    invoke-direct/range {v0 .. v15}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    goto :goto_0\n\n    :cond_0\n    sget-object v13, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PIN_CODE:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    int-to-short v0, v0\n\n    const/16 v21, -0x1\n\n    const/16 v23, 0x0\n\n    const/16 v18, 0x0\n\n    const/16 v19, 0x0\n\n    move-object/from16 v12, p0\n\n    move-object/from16 v14, p1\n\n    move-object/from16 v15, p4\n\n    move-wide/from16 v16, p2\n\n    move/from16 v20, v0\n\n    move/from16 v22, p5\n\n    move/from16 v24, p9\n\n    move/from16 v25, p10\n\n    move/from16 v26, p11\n\n    move/from16 v27, p12\n\n    invoke-direct/range {v12 .. v27}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    :goto_0\n    return-void\n.end method\n\n.method private X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n    .locals 22\n    .param p10    # B\n        .annotation build Landroid/annotation/SuppressLint;\n            value = {\n                "SupportAnnotationUsage"\n            }\n        .end annotation\n    .end param\n\n    move-object/from16 v9, p0\n\n    move-object/from16 v0, p1\n\n    move-object/from16 v8, p2\n\n    move-object/from16 v14, p3\n\n    move-wide/from16 v12, p4\n\n    move-object/from16 v10, p6\n\n    move-object/from16 v4, p7\n\n    move/from16 v15, p8\n\n    move/from16 v7, p9\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    const-string v2, "YYClient doLogin,pin:"\n\n    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v1, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    const-string v2, ",authType:"\n\n    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    const-string v2, ",phone:"\n\n    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v2, ",registerAgainfalse,extraFlag"\n\n    invoke-static {v15, v12, v13, v2, v1}, Lvideo/like/ko4;->z(IJLjava/lang/String;Ljava/lang/StringBuilder;)V\n\n    const-string v2, ",businessType:"\n\n    const-string v3, ",securutiUid:"\n\n    move/from16 v11, p10\n\n    move/from16 v5, p11\n\n    invoke-static {v11, v5, v2, v3, v1}, Lvideo/like/b9g;->z(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V\n\n    const-string v2, ",pinCodeType:"\n\n    const-string v3, ",flashCallAnswerFlag:"\n\n    move/from16 v6, p12\n\n    move/from16 v11, p13\n\n    invoke-static {v6, v11, v2, v3, v1}, Lvideo/like/b9g;->z(IILjava/lang/String;Ljava/lang/String;Ljava/lang/StringBuilder;)V\n\n    const-string v2, ",flashCallAnswerTime:"\n\n    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move/from16 v3, p14\n\n    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    const-string v2, "like-biz"\n\n    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    and-int/lit8 v1, v15, 0x40\n\n    const/16 v16, 0x1\n\n    if-lez v1, :cond_0\n\n    const/4 v1, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v1, 0x0\n\n    :goto_0\n    iput-boolean v1, v9, Lvideo/like/cas;->l:Z\n\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->OAUTH:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v1, :cond_1\n\n    invoke-static {}, Lsg/bigo/live/pref/z;->x()Lsg/bigo/live/pref/AppPrefStatus;\n\n    move-result-object v3\n\n    iget-object v3, v3, Lsg/bigo/live/pref/AppPrefStatus;->jb:Lvideo/like/enk;\n\n    invoke-virtual {v3}, Lvideo/like/enk;->v()Z\n\n    move-result v3\n\n    if-eqz v3, :cond_1\n\n    iget-boolean v3, v9, Lvideo/like/cas;->m:Z\n\n    if-eqz v3, :cond_1\n\n    iget-object v3, v9, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v3}, Lvideo/like/e5b;->isConnecting()Z\n\n    move-result v18\n\n    if-eqz v18, :cond_1\n\n    const-string v5, "stopVisitorLogin"\n\n    invoke-static {v2, v5}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-interface {v3}, Lvideo/like/asa;->disconnect()V\n\n    const/4 v3, 0x1\n\n    goto :goto_1\n\n    :cond_1\n    const/4 v3, 0x0\n\n    :goto_1\n    invoke-static/range {p15 .. p15}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;\n\n    move-result-object v5\n\n    invoke-direct {v9, v5, v8}, Lvideo/like/cas;->U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n\n    move-result v5\n\n    if-nez v5, :cond_2\n\n    return-void\n\n    :cond_2\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v5\n\n    const/4 v6, 0x2\n\n    invoke-virtual {v5, v6}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v6\n\n    sget-object v5, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->DEVICE_VERIFY:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    const-string v11, ""\n\n    if-ne v0, v5, :cond_3\n\n    const-string v0, "YYClient doLogin with device verify"\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v10, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-static {v12, v13, v11}, Lvideo/like/bs4;->z(JLjava/lang/String;)Ljava/lang/String;\n\n    move-result-object v11\n\n    new-instance v15, Lvideo/like/pas;\n\n    move-object v0, v15\n\n    move-object/from16 v1, p0\n\n    move-object/from16 v2, p7\n\n    move-object v3, v6\n\n    move-wide/from16 v4, p4\n\n    move-object/from16 v18, v6\n\n    move-object/from16 v6, p3\n\n    move/from16 v7, p9\n\n    move-object/from16 v8, p2\n\n    invoke-direct/range {v0 .. v8}, Lvideo/like/pas;-><init>(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;J[BILvideo/like/zua;)V\n\n    const/4 v0, 0x0\n\n    const/4 v1, 0x0\n\n    move-object/from16 p6, v10\n\n    move-object/from16 p7, v18\n\n    move-object/from16 p8, v11\n\n    move/from16 p9, v0\n\n    move-wide/from16 p10, p4\n\n    move/from16 p12, v1\n\n    move-object/from16 p13, v15\n\n    invoke-interface/range {p6 .. p13}, Lvideo/like/ira;->R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z\n\n    goto/16 :goto_6\n\n    :cond_3\n    move-object/from16 v18, v6\n\n    sget-object v5, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PIN_CODE:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-eq v0, v5, :cond_5\n\n    sget-object v5, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PINCODE_RESET:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v5, :cond_4\n\n    goto :goto_2\n\n    :cond_4\n    move v6, v15\n\n    goto :goto_5\n\n    :cond_5\n    :goto_2\n    if-eqz v14, :cond_4\n\n    const-string v1, "YYClient doLogin with Pin"\n\n    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PINCODE_RESET:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v1, :cond_6\n\n    goto :goto_3\n\n    :cond_6\n    const/16 v16, 0x0\n\n    :goto_3\n    if-eqz v16, :cond_7\n\n    const/16 v0, 0x8\n\n    goto :goto_4\n\n    :cond_7\n    const/4 v0, 0x7\n\n    :goto_4\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    new-instance v1, Ljava/lang/String;\n\n    invoke-direct {v1, v14}, Ljava/lang/String;-><init>([B)V\n\n    const-string v2, "pincode"\n\n    invoke-virtual {v0, v2, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    iget-object v10, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    new-instance v21, Lvideo/like/p9s;\n\n    move-object/from16 v0, v21\n\n    move-object/from16 v1, p0\n\n    move/from16 v2, v16\n\n    move-object/from16 v3, p3\n\n    move-wide/from16 v4, p4\n\n    move-object/from16 v6, v18\n\n    move-object/from16 v7, p2\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/p9s;-><init>(Lvideo/like/cas;Z[BJLjava/lang/String;Lvideo/like/zua;)V\n\n    move-object/from16 v11, v18\n\n    move-wide/from16 v12, p4\n\n    move-object/from16 v14, p3\n\n    move v6, v15\n\n    move/from16 v15, v16\n\n    move/from16 v16, p10\n\n    move/from16 v17, p8\n\n    move/from16 v18, p12\n\n    move/from16 v19, p13\n\n    move/from16 v20, p14\n\n    invoke-interface/range {v10 .. v21}, Lvideo/like/ira;->s(Ljava/lang/String;J[BZBSIBILvideo/like/p9s;)Z\n\n    goto/16 :goto_6\n\n    :goto_5\n    sget-object v5, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->PASSWD:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v5, :cond_8\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "YYClient doLogin with user:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, 0x6\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    iget-object v11, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    new-instance v14, Lvideo/like/qas;\n\n    move-object v0, v14\n\n    move-object/from16 v1, p0\n\n    move-object/from16 v2, p7\n\n    move-object/from16 v3, v18\n\n    move-object/from16 v4, p6\n\n    move/from16 v5, p10\n\n    move/from16 v6, p8\n\n    move-object/from16 v7, p2\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/qas;-><init>(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BSLvideo/like/zua;)V\n\n    const/4 v0, 0x0\n\n    const/4 v1, 0x0\n\n    move-object/from16 p7, v11\n\n    move-object/from16 p8, v18\n\n    move-object/from16 p9, p6\n\n    move/from16 p10, v0\n\n    move-wide/from16 p11, p4\n\n    move/from16 p13, v1\n\n    move-object/from16 p14, v14\n\n    invoke-interface/range {p7 .. p14}, Lvideo/like/ira;->R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z\n\n    goto/16 :goto_6\n\n    :cond_8\n    if-ne v0, v1, :cond_b\n\n    const-string v0, "YYClient doLogin with OAUTH, userName:"\n\n    const-string v1, " ;passwdMd5:"\n\n    const-string v5, " ;extraFlag:"\n\n    invoke-static {v0, v10, v1, v4, v5}, Lvideo/like/ll2;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object v0\n\n    invoke-virtual {v0, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v1, " ;extraUri:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    if-nez v4, :cond_9\n\n    move-object v4, v11\n\n    :cond_9\n    new-instance v11, Ljava/util/HashMap;\n\n    invoke-direct {v11}, Ljava/util/HashMap;-><init>()V\n\n    const/16 v0, 0x93\n\n    if-ne v7, v0, :cond_a\n\n    const-string v0, "oauth_token_format"\n\n    const-string v1, "json"\n\n    invoke-virtual {v11, v0, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    :cond_a\n    iget-object v0, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-static {}, Lvideo/like/s1l;->v()Lvideo/like/s1l;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/s1l;->u()I\n\n    move-result v12\n\n    new-instance v13, Lvideo/like/ras;\n\n    move-object/from16 p10, v13\n\n    move/from16 p11, p9\n\n    move-object/from16 p12, v18\n\n    move-object/from16 p13, p2\n\n    move-object/from16 p14, p0\n\n    move/from16 p15, v3\n\n    invoke-direct/range {p10 .. p15}, Lvideo/like/ras;-><init>(ILjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;Z)V\n\n    move-object/from16 v1, v18\n\n    move-object/from16 v2, p6\n\n    move-object v3, v4\n\n    move/from16 v4, p8\n\n    move/from16 v5, p9\n\n    move v6, v12\n\n    move-object v7, v11\n\n    move-object v8, v13\n\n    invoke-interface/range {v0 .. v8}, Lvideo/like/ira;->W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SIILjava/util/HashMap;Lvideo/like/fda;)Z\n\n    goto/16 :goto_6\n\n    :cond_b\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->ONE_KEY_REGISTER:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v1, :cond_c\n\n    const-string v0, "YYClient doLogin with OneKey, newDeviceId:"\n\n    invoke-static {v0, v10, v2}, Lvideo/like/qcp;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    iget-object v0, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    new-instance v1, Lvideo/like/sas;\n\n    move-object/from16 v7, v18\n\n    invoke-direct {v1, v9, v7, v8}, Lvideo/like/sas;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    invoke-interface {v0, v7, v10, v1}, Lvideo/like/ira;->y(Ljava/lang/String;Ljava/lang/String;Lvideo/like/fda;)Z\n\n    goto/16 :goto_6\n\n    :cond_c\n    move-object/from16 v7, v18\n\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->SECURITY_VERIFY_PIN_CODE:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v1, :cond_d\n\n    const-string v0, "YYClient doLogin with SECURITY_VERIFY_PIN_CODE"\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/16 v0, 0xa\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    iget-object v0, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    new-instance v1, Lvideo/like/tas;\n\n    invoke-direct {v1, v9, v7, v8}, Lvideo/like/tas;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    move-object/from16 p4, v0\n\n    move-object/from16 p5, v7\n\n    move/from16 p6, p11\n\n    move-object/from16 p7, p3\n\n    move/from16 p8, p10\n\n    move-object/from16 p9, v1\n\n    invoke-interface/range {p4 .. p9}, Lvideo/like/ira;->Q(Ljava/lang/String;I[BBLvideo/like/fda;)Z\n\n    goto/16 :goto_6\n\n    :cond_d\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->IM_PIN:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v1, :cond_e\n\n    const-string v0, "YYClient doLogin with IM_PIN"\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/16 v0, 0xb\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    iget-object v0, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    new-instance v6, Lvideo/like/q9s;\n\n    invoke-direct {v6, v9, v7, v8}, Lvideo/like/q9s;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    move-object v1, v7\n\n    move/from16 v2, p11\n\n    move-object/from16 v3, p3\n\n    move/from16 v4, p10\n\n    move/from16 v5, p12\n\n    invoke-interface/range {v0 .. v6}, Lvideo/like/ira;->h(Ljava/lang/String;I[BBILvideo/like/q9s;)Z\n\n    goto :goto_6\n\n    :cond_e\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->SECURITY_VERIFY_PAY_PWD:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    if-ne v0, v1, :cond_f\n\n    const-string v0, "YYClient doLogin with SECURITY_VERIFY_PAY_PWD"\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v11, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    new-instance v14, Lvideo/like/uas;\n\n    move-object v0, v14\n\n    move-object/from16 v1, p0\n\n    move-object v2, v7\n\n    move/from16 v3, p11\n\n    move-object/from16 v4, p7\n\n    move/from16 v5, p10\n\n    move-object/from16 v6, p2\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/uas;-><init>(Lvideo/like/cas;Ljava/lang/String;ILjava/lang/String;BLvideo/like/zua;)V\n\n    move-object/from16 p7, v11\n\n    move-object/from16 p8, v7\n\n    move-object/from16 p9, p6\n\n    move-wide/from16 p10, p4\n\n    move-object/from16 p12, v14\n\n    invoke-interface/range {p7 .. p12}, Lvideo/like/ira;->I(Ljava/lang/String;Ljava/lang/String;JLvideo/like/fda;)Z\n\n    goto :goto_6\n\n    :cond_f\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    const-string v3, "YYClient doLogin error: invalid argument!phone:"\n\n    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v1, v12, v13}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    const-string v3, ",auth:"\n\n    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/16 v0, 0x67\n\n    invoke-static {v0, v7}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    const/16 v0, 0x9\n\n    const/4 v1, 0x0\n\n    const/4 v2, 0x0\n\n    invoke-direct {v9, v8, v2, v0, v1}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    iput-boolean v2, v9, Lvideo/like/cas;->k:Z\n\n    :goto_6\n    return-void\n.end method\n\n.method public static a(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n    .locals 2\n\n    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;\n\n    invoke-direct {p0, v0, p2}, Lvideo/like/cas;->U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/4 v1, 0x2\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v0\n\n    new-instance v1, Lvideo/like/o9s;\n\n    invoke-direct {v1, p0, v0, p2}, Lvideo/like/o9s;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    iget-object p0, p0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-interface {p0, v0, p1, v1}, Lvideo/like/ira;->i(Ljava/lang/String;Ljava/lang/String;Lvideo/like/o9s;)Z\n\n    :goto_0\n    return-void\n.end method\n\n.method public static synthetic b(Landroid/os/Bundle;Ljava/lang/String;Lvideo/like/zua;Lvideo/like/cas;)V\n    .locals 15\n\n    move-object v1, p0\n\n    move-object/from16 v3, p1\n\n    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const-string v2, "YYClient loginWithSecurityVerifyImPin onOpFailed exception:"\n\n    const-string v4, "user_id"\n\n    const-string v5, "like-biz"\n\n    const-string v0, "result_code"\n\n    invoke-virtual {p0, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v9\n\n    const-string v6, "result_data"\n\n    invoke-virtual {p0, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v10\n\n    const-string v0, "ext_info"\n\n    const-string v7, ""\n\n    invoke-virtual {p0, v0, v7}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v12\n\n    const-string v0, "ext_infos_map"\n\n    invoke-virtual {p0, v0}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;\n\n    move-result-object v0\n\n    move-object v13, v0\n\n    check-cast v13, Ljava/util/Map;\n\n    :try_start_0\n    invoke-virtual {p0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object v0\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    move-exception v0\n\n    invoke-static {v0, v2, v5}, Lcom/facebook/appevents/q;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V\n\n    move-object v0, v7\n\n    :goto_0\n    const/4 v14, 0x0\n\n    if-nez v9, :cond_0\n\n    const-string v2, "account_changed"\n\n    invoke-virtual {p0, v2, v14}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z\n\n    move-result v2\n\n    const-string v1, "YYClient loginWithSecurityVerifyImPin onOpSuccess, accountChanged="\n\n    invoke-static {v1, v5, v2}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V\n\n    const/4 v6, 0x0\n\n    move-object/from16 v1, p3\n\n    move-object/from16 v3, p1\n\n    move-object v4, v10\n\n    move-object v5, v0\n\n    move-object/from16 v7, p2\n\n    invoke-direct/range {v1 .. v7}, Lvideo/like/cas;->V0(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;)V\n\n    goto :goto_3\n\n    :cond_0\n    const/16 v0, 0x1a5\n\n    const-string v7, "YYClient loginWithSecurityVerifyImPin onOpFailed:"\n\n    if-ne v9, v0, :cond_1\n\n    new-instance v8, Lorg/json/JSONObject;\n\n    invoke-direct {v8}, Lorg/json/JSONObject;-><init>()V\n\n    :try_start_1\n    invoke-virtual {p0, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    invoke-virtual {v8, v4, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;\n\n    invoke-virtual {p0, v6}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-virtual {v8, v6, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n    :try_end_1\n    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1\n\n    goto :goto_1\n\n    :catch_1\n    move-exception v0\n\n    invoke-static {v0, v2, v5}, Lcom/facebook/appevents/q;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V\n\n    :goto_1\n    const-string v0, "data:"\n\n    invoke-static {v9, v7, v0}, Lvideo/like/t23;->z(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object v0\n\n    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v5, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {v9, v3}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    invoke-virtual {v8}, Lorg/json/JSONObject;->toString()Ljava/lang/String;\n\n    move-result-object v10\n\n    const/4 v11, 0x0\n\n    const/4 v8, 0x0\n\n    move-object/from16 v6, p3\n\n    move-object/from16 v7, p2\n\n    invoke-direct/range {v6 .. v13}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    :goto_2\n    move-object/from16 v1, p3\n\n    goto :goto_3\n\n    :cond_1\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    invoke-direct {v0, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v5, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {v9, v3}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    const/4 v8, 0x0\n\n    const/4 v11, 0x0\n\n    move-object/from16 v6, p3\n\n    move-object/from16 v7, p2\n\n    invoke-direct/range {v6 .. v13}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    goto :goto_2\n\n    :goto_3\n    iput-boolean v14, v1, Lvideo/like/cas;->k:Z\n\n    return-void\n.end method\n\n.method private b1(ZZZ)V\n    .locals 4\n\n    const-string v0, "doLogoutLocal autoKickOff:"\n\n    const-string v1, "  isReset:"\n\n    const-string v2, "  realLogout:"\n\n    invoke-static {v0, v1, p1, p2, v2}, Lvideo/like/p6c;->y(Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object v0\n\n    const-string v1, "YYClient"\n\n    invoke-static {v0, p3, v1}, Lvideo/like/of;->y(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    if-eqz p2, :cond_0\n\n    iget-object p2, p0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-interface {p2}, Lvideo/like/ira;->disconnect()V\n\n    iget-object p2, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p2}, Lvideo/like/asa;->disconnect()V\n\n    iget-object p2, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {p2}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lcom/yy/sdk/config/SDKUserData;->clearForLogout(Z)V\n\n    invoke-virtual {p2}, Lvideo/like/hbs;->v()V\n\n    invoke-virtual {p2}, Lvideo/like/hbs;->e()V\n\n    invoke-static {}, Lvideo/like/lbl;->v()Lvideo/like/lbl;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {}, Lvideo/like/aih;->w()Lvideo/like/aih;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lvideo/like/aih;->v()V\n\n    invoke-direct {p0}, Lvideo/like/cas;->V1()V\n\n    new-instance v0, Landroid/content/ContentValues;\n\n    invoke-direct {v0}, Landroid/content/ContentValues;-><init>()V\n\n    invoke-virtual {p2}, Lvideo/like/hbs;->D()I\n\n    move-result v1\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    const-string v2, "uid"\n\n    invoke-virtual {v0, v2, v1}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V\n\n    const/4 v1, 0x0\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    const-string v3, "login_st"\n\n    invoke-virtual {v0, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Integer;)V\n\n    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;\n\n    const-string v3, "is_visitor"\n\n    invoke-virtual {v0, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V\n\n    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;\n\n    const-string v3, "is_have_related"\n\n    invoke-virtual {v0, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Boolean;)V\n\n    iget-object v2, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v2}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;\n\n    move-result-object v2\n\n    invoke-interface {v2, v0}, Lvideo/like/via;->x(Landroid/content/ContentValues;)V\n\n    sput v1, Lvideo/like/cas;->t:I\n\n    invoke-static {}, Lvideo/like/q95;->c()V\n\n    invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;\n\n    move-result-object v0\n\n    invoke-virtual {p2}, Lvideo/like/hbs;->D()I\n\n    move-result p2\n\n    invoke-virtual {v0, p2}, Lsg/bigo/titan/w;->m(I)V\n\n    :cond_0\n    const/4 p2, 0x0\n\n    if-eqz p1, :cond_1\n\n    invoke-static {}, Lsg/bigo/core/eventbus/z;->z()Lsg/bigo/core/eventbus/y;\n\n    move-result-object p1\n\n    const-string p3, "video.like.action.KICKOFF"\n\n    check-cast p1, Lsg/bigo/core/eventbus/BroadcastBus;\n\n    invoke-virtual {p1, p2, p3}, Lsg/bigo/core/eventbus/BroadcastBus;->x(Landroid/os/Bundle;Ljava/lang/String;)V\n\n    goto :goto_0\n\n    :cond_1\n    if-eqz p3, :cond_2\n\n    invoke-static {}, Lsg/bigo/core/eventbus/z;->z()Lsg/bigo/core/eventbus/y;\n\n    move-result-object p1\n\n    const-string p3, "video.like.action.LOCAL_LOGOUT"\n\n    check-cast p1, Lsg/bigo/core/eventbus/BroadcastBus;\n\n    invoke-virtual {p1, p2, p3}, Lsg/bigo/core/eventbus/BroadcastBus;->x(Landroid/os/Bundle;Ljava/lang/String;)V\n\n    :cond_2\n    :goto_0\n    return-void\n.end method\n\n.method static c0(Lvideo/like/cas;Lvideo/like/zua;Ljava/lang/String;Ljava/lang/String;S)V\n    .locals 16\n\n    move-object/from16 v6, p2\n\n    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static/range {p2 .. p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-nez v0, :cond_b\n\n    const-string v0, "fb"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    const/16 v0, 0x90\n\n    const/16 v9, 0x90\n\n    goto/16 :goto_1\n\n    :cond_0\n    const-string v0, "tw_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_1\n\n    const/16 v0, 0x92\n\n    const/16 v9, 0x92\n\n    goto/16 :goto_1\n\n    :cond_1\n    const-string v0, "line_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_2\n\n    goto/16 :goto_0\n\n    :cond_2\n    const-string v0, "gg_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_3\n\n    const/16 v0, 0x91\n\n    const/16 v9, 0x91\n\n    goto/16 :goto_1\n\n    :cond_3\n    const-string v0, "vk_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_4\n\n    const/16 v0, 0x93\n\n    const/16 v9, 0x93\n\n    goto :goto_1\n\n    :cond_4\n    const-string v0, "ig_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_5\n\n    const/16 v0, 0x94\n\n    const/16 v9, 0x94\n\n    goto :goto_1\n\n    :cond_5\n    const-string v0, "wx_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_6\n\n    const/16 v0, 0x95\n\n    const/16 v9, 0x95\n\n    goto :goto_1\n\n    :cond_6\n    const-string v0, "qq_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_7\n\n    const/16 v0, 0x96\n\n    const/16 v9, 0x96\n\n    goto :goto_1\n\n    :cond_7\n    const-string v0, "sina_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_8\n\n    const/16 v0, 0x97\n\n    const/16 v9, 0x97\n\n    goto :goto_1\n\n    :cond_8\n    const-string v0, "tc_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_9\n\n    const/16 v0, 0x98\n\n    const/16 v9, 0x98\n\n    goto :goto_1\n\n    :cond_9\n    const-string v0, "ok_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_a\n\n    const/16 v0, 0x99\n\n    const/16 v9, 0x99\n\n    goto :goto_1\n\n    :cond_a\n    const-string v0, "imo_"\n\n    invoke-virtual {v6, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_b\n\n    const/16 v0, 0x9b\n\n    const/16 v9, 0x9b\n\n    goto :goto_1\n\n    :cond_b\n    :goto_0\n    const/4 v0, -0x1\n\n    const/4 v9, -0x1\n\n    :goto_1\n    sget-object v1, Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;->OAUTH:Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;\n\n    sget-object v0, Lcom/yy/iheima/outlets/PinCodeType;->PIN_CODE:Lcom/yy/iheima/outlets/PinCodeType;\n\n    invoke-virtual {v0}, Lcom/yy/iheima/outlets/PinCodeType;->getValue()I\n\n    move-result v12\n\n    const/4 v14, 0x0\n\n    const/4 v15, 0x0\n\n    const/4 v3, 0x0\n\n    const-wide/16 v4, 0x0\n\n    const/4 v10, 0x0\n\n    const/4 v11, 0x0\n\n    const/4 v13, 0x0\n\n    move-object/from16 v0, p0\n\n    move-object/from16 v2, p1\n\n    move-object/from16 v6, p2\n\n    move-object/from16 v7, p3\n\n    move/from16 v8, p4\n\n    invoke-direct/range {v0 .. v15}, Lvideo/like/cas;->X0(Lcom/yy/sdk/proto/lbs/LoginLbsAuthType;Lvideo/like/zua;[BJLjava/lang/String;Ljava/lang/String;SIBIIBIZ)V\n\n    return-void\n.end method\n\n.method public static e(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;Ljava/util/Map;Ljava/lang/String;Landroid/os/Bundle;)V\n    .locals 15\n\n    move-object/from16 v0, p5\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    const-string v2, "doSdkLinkdConnect connect linkd result:"\n\n    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    const-string v2, "like-biz"\n\n    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const-string v1, "result_code"\n\n    const/16 v2, 0xc\n\n    invoke-virtual {v0, v1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I\n\n    move-result v6\n\n    move-object/from16 v0, p1\n\n    invoke-static {v6, v0}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    if-nez v6, :cond_0\n\n    const/4 v12, 0x1\n\n    const-string v13, ""\n\n    const/4 v9, 0x1\n\n    const/4 v10, 0x0\n\n    const/4 v11, 0x0\n\n    move-object v7, p0\n\n    move-object/from16 v8, p2\n\n    move-object/from16 v14, p3\n\n    invoke-direct/range {v7 .. v14}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    goto :goto_0\n\n    :cond_0\n    move-object v0, p0\n\n    iget-object v1, v0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lcom/yy/sdk/config/SDKUserData;->clearForLogout()V\n\n    const/4 v5, 0x0\n\n    const/4 v10, 0x0\n\n    const/4 v8, 0x1\n\n    const-string v9, ""\n\n    move-object v3, p0\n\n    move-object/from16 v4, p2\n\n    move-object/from16 v7, p4\n\n    invoke-direct/range {v3 .. v10}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    :goto_0\n    return-void\n.end method\n\n.method public static e1(Lvideo/like/ira;Ljava/lang/String;Ljava/lang/String;BLvideo/like/fda;)V\n    .locals 9\n\n    if-eqz p0, :cond_0\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_0\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v1\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v3\n\n    const/4 v7, 0x2\n\n    move-object v2, p1\n\n    move-object v4, p0\n\n    move-object v5, p4\n\n    move-object v6, p2\n\n    move v8, p3\n\n    invoke-interface/range {v1 .. v8}, Lvideo/like/zva;->z(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Ljava/lang/String;IB)Lvideo/like/xtd;\n\n    move-result-object p1\n\n    invoke-interface {p0, p1}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z\n\n    :cond_0\n    return-void\n.end method\n\n.method static bridge synthetic f(Lvideo/like/cas;)Lvideo/like/hbs;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    return-object p0\n.end method\n\n.method static f0(Lvideo/like/cas;)V\n    .locals 2\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const-string v0, "mark"\n\n    const-string v1, "doLogoutLocal"\n\n    invoke-static {v0, v1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, 0x1\n\n    const/4 v1, 0x0\n\n    invoke-direct {p0, v1, v0, v0}, Lvideo/like/cas;->b1(ZZZ)V\n\n    return-void\n.end method\n\n.method static bridge synthetic g0(Lvideo/like/cas;Z)V\n    .locals 1\n\n    const/4 v0, 0x0\n\n    invoke-direct {p0, v0, v0, p1}, Lvideo/like/cas;->b1(ZZZ)V\n\n    return-void\n.end method\n\n.method private h1(Ljava/lang/Class;)Landroid/os/IBinder;\n    .locals 1\n\n    :try_start_0\n    iget-object v0, p0, Lvideo/like/cas;->j:Lvideo/like/iy1;\n\n    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {v0, p1}, Lvideo/like/iy1;->y4(Ljava/lang/String;)Landroid/os/IBinder;\n\n    move-result-object p1\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0\n\n    check-cast p1, Landroid/os/IBinder;\n\n    return-object p1\n\n    :catch_0\n    const/4 p1, 0x0\n\n    return-object p1\n.end method\n\n.method static bridge synthetic i(Lvideo/like/cas;)Landroid/content/Context;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    return-object p0\n.end method\n\n.method static i0(Lvideo/like/cas;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILvideo/like/zua;)V\n    .locals 14\n\n    move-object v9, p0\n\n    move-object v10, p1\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    and-int/lit8 v0, p5, 0x40\n\n    const/4 v11, 0x0\n\n    if-lez v0, :cond_0\n\n    const/4 v0, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v0, 0x0\n\n    :goto_0\n    iput-boolean v0, v9, Lvideo/like/cas;->l:Z\n\n    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;\n\n    move-object/from16 v8, p6\n\n    invoke-direct {p0, v0, v8}, Lvideo/like/cas;->U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n\n    move-result v0\n\n    if-nez v0, :cond_1\n\n    goto :goto_1\n\n    :cond_1\n    const/4 v0, 0x6\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    const-string v1, "email"\n\n    invoke-virtual {v0, v1, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/4 v1, 0x2\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v12\n\n    new-instance v13, Lvideo/like/ebs;\n\n    move-object v0, v13\n\n    move-object v1, p0\n\n    move-object/from16 v2, p3\n\n    move-object v3, v12\n\n    move-object v4, p1\n\n    move/from16 v5, p2\n\n    move-object/from16 v6, p4\n\n    move/from16 v7, p5\n\n    move-object/from16 v8, p6\n\n    invoke-direct/range {v0 .. v8}, Lvideo/like/ebs;-><init>(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;ILvideo/like/zua;)V\n\n    iget-object v0, v9, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-static {v0, v12, p1, v11, v13}, Lvideo/like/cas;->e1(Lvideo/like/ira;Ljava/lang/String;Ljava/lang/String;BLvideo/like/fda;)V\n\n    :goto_1\n    return-void\n.end method\n\n.method static bridge synthetic k(Lvideo/like/cas;)Lvideo/like/w1b;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->g:Lvideo/like/w1b;\n\n    return-object p0\n.end method\n\n.method public static k1(Landroid/content/Context;)I\n    .locals 5\n\n    const-string v0, "getKickedReason result = "\n\n    new-instance v1, Ljava/io/File;\n\n    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;\n\n    move-result-object p0\n\n    const-string v2, "K979I2334C004K234E2546D"\n\n    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V\n\n    const/4 p0, 0x0\n\n    const/16 v2, 0x12\n\n    :try_start_0\n    new-instance v3, Ljava/io/BufferedReader;\n\n    new-instance v4, Ljava/io/FileReader;\n\n    invoke-direct {v4, v1}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V\n\n    invoke-direct {v3, v4}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2\n    .catchall {:try_start_0 .. :try_end_0} :catchall_1\n\n    :try_start_1\n    invoke-virtual {v3}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;\n\n    move-result-object p0\n\n    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V\n    :try_end_1\n    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    if-eqz p0, :cond_0\n\n    :try_start_2\n    invoke-static {p0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I\n\n    move-result v2\n    :try_end_2\n    .catch Ljava/lang/NumberFormatException; {:try_start_2 .. :try_end_2} :catch_1\n    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0\n    .catchall {:try_start_2 .. :try_end_2} :catchall_0\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p0\n\n    goto :goto_1\n\n    :catch_0\n    nop\n\n    move-object p0, v3\n\n    goto :goto_2\n\n    :catch_1\n    move-exception p0\n\n    :try_start_3\n    const-string v1, "YYClient"\n\n    const-string v4, "getKickedReason(): 18"\n\n    invoke-static {v1, v4, p0}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    :cond_0\n    :goto_0\n    const-string p0, "like-biz"\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {p0, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n    :try_end_3\n    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0\n    .catchall {:try_start_3 .. :try_end_3} :catchall_0\n\n    :try_start_4\n    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V\n    :try_end_4\n    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_4\n\n    goto :goto_3\n\n    :catchall_1\n    move-exception v0\n\n    move-object v3, p0\n\n    move-object p0, v0\n\n    goto :goto_1\n\n    :catch_2\n    nop\n\n    goto :goto_2\n\n    :goto_1\n    if-eqz v3, :cond_1\n\n    :try_start_5\n    invoke-virtual {v3}, Ljava/io/BufferedReader;->close()V\n    :try_end_5\n    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3\n\n    :catch_3\n    :cond_1\n    throw p0\n\n    :goto_2\n    if-eqz p0, :cond_2\n\n    :try_start_6\n    invoke-virtual {p0}, Ljava/io/BufferedReader;->close()V\n    :try_end_6\n    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4\n\n    :catch_4\n    :cond_2\n    :goto_3\n    return v2\n.end method\n\n.method static bridge synthetic l(Lvideo/like/cas;)Ljava/util/concurrent/atomic/AtomicBoolean;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->q:Ljava/util/concurrent/atomic/AtomicBoolean;\n\n    return-object p0\n.end method\n\n.method static l0(Lvideo/like/cas;Ljava/lang/String;ILjava/lang/String;ILvideo/like/zua;)V\n    .locals 14\n\n    move-object v6, p0\n\n    move/from16 v0, p4\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    and-int/lit8 v1, v0, 0x40\n\n    const/4 v2, 0x0\n\n    if-lez v1, :cond_0\n\n    const/4 v1, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v1, 0x0\n\n    :goto_0\n    iput-boolean v1, v6, Lvideo/like/cas;->l:Z\n\n    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;\n\n    move-object/from16 v5, p5\n\n    invoke-direct {p0, v1, v5}, Lvideo/like/cas;->U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n\n    move-result v1\n\n    if-nez v1, :cond_1\n\n    goto :goto_1\n\n    :cond_1\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v1\n\n    const/4 v3, 0x2\n\n    invoke-virtual {v1, v3}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v7\n\n    const/4 v1, 0x7\n\n    invoke-static {v1}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v1\n\n    const-string v3, "pincode"\n\n    move-object/from16 v8, p3\n\n    invoke-virtual {v1, v3, v8}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    const-string v3, "email"\n\n    move-object v9, p1\n\n    invoke-virtual {v1, v3, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-array v10, v2, [B\n\n    int-to-short v0, v0\n\n    invoke-static {v0}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object v11\n\n    new-instance v12, Lvideo/like/dbs;\n\n    move-object v0, v12\n\n    move-object v1, p0\n\n    move-object/from16 v2, p3\n\n    move-object v3, p1\n\n    move-object v4, v7\n\n    move-object/from16 v5, p5\n\n    invoke-direct/range {v0 .. v5}, Lvideo/like/dbs;-><init>(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/zua;)V\n\n    const-string v13, ""\n\n    move-object v0, p0\n\n    move-object v1, v7\n\n    move-object v2, p1\n\n    move/from16 v3, p2\n\n    move-object/from16 v4, p3\n\n    move-object v5, v10\n\n    move-object v6, v13\n\n    move-object v7, v11\n\n    move-object v8, v12\n\n    invoke-direct/range {v0 .. v8}, Lvideo/like/cas;->C1(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;[BLjava/lang/String;Ljava/lang/Short;Lvideo/like/fda;)V\n\n    :goto_1\n    return-void\n.end method\n\n.method private n1(Landroid/os/Bundle;Ljava/lang/String;Lvideo/like/zua;)V\n    .locals 11\n\n    const-string v1, "like-biz"\n\n    const-string v2, "user_id"\n\n    const-string v4, "result_code"\n\n    invoke-virtual {p1, v4}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v4\n\n    const-string v5, "result_data"\n\n    invoke-virtual {p1, v5}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v6\n\n    const-string v7, "ext_info"\n\n    const-string v8, ""\n\n    invoke-virtual {p1, v7, v8}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v7\n\n    const-string v8, "ext_infos_map"\n\n    invoke-virtual {p1, v8}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;\n\n    move-result-object v8\n\n    check-cast v8, Ljava/util/Map;\n\n    const/4 v9, 0x0\n\n    if-nez v4, :cond_0\n\n    iget-object v1, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v1}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;\n\n    move-result-object v1\n\n    iget-object v2, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->D()I\n\n    move-result v2\n\n    const/4 v4, 0x1\n\n    invoke-interface {v1, v2, v4}, Lvideo/like/via;->z(II)V\n\n    const-string v1, "account_changed"\n\n    invoke-virtual {p1, v1, v9}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z\n\n    move-result v2\n\n    iget-object v0, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->D()I\n\n    move-result v0\n\n    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object v5\n\n    const/4 v0, 0x0\n\n    move-object v1, p0\n\n    move-object v3, p2\n\n    move-object v4, v6\n\n    move-object v6, v0\n\n    move-object v7, p3\n\n    invoke-direct/range {v1 .. v7}, Lvideo/like/cas;->V0(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;)V\n\n    goto :goto_1\n\n    :cond_0\n    const/16 v10, 0x1a5\n\n    if-ne v4, v10, :cond_1\n\n    new-instance v10, Lorg/json/JSONObject;\n\n    invoke-direct {v10}, Lorg/json/JSONObject;-><init>()V\n\n    :try_start_0\n    invoke-virtual {p1, v2}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    invoke-virtual {v10, v2, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;\n\n    invoke-virtual {v10, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    move-exception v0\n\n    const-string v2, "YYClient handleLoginWithCookieResult onOpFailed exception:"\n\n    invoke-static {v0, v2, v1}, Lcom/facebook/appevents/q;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V\n\n    :goto_0\n    const-string v0, "YYClient handleLoginWithCookieResult onOpFailed:"\n\n    const-string v2, "data:"\n\n    invoke-static {v4, v0, v2}, Lvideo/like/t23;->z(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object v0\n\n    invoke-virtual {v10}, Lorg/json/JSONObject;->toString()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {v4, p2}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    invoke-virtual {v10}, Lorg/json/JSONObject;->toString()Ljava/lang/String;\n\n    move-result-object v5\n\n    const/4 v6, 0x0\n\n    const/4 v3, 0x0\n\n    move-object v1, p0\n\n    move-object v2, p3\n\n    invoke-direct/range {v1 .. v8}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    goto :goto_1\n\n    :cond_1\n    invoke-static {v4, p2}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    const/4 v3, 0x0\n\n    const/4 v0, 0x0\n\n    move-object v1, p0\n\n    move-object v2, p3\n\n    move-object v5, v6\n\n    move v6, v0\n\n    invoke-direct/range {v1 .. v8}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    :goto_1\n    iput-boolean v9, p0, Lvideo/like/cas;->k:Z\n\n    return-void\n.end method\n\n.method static bridge synthetic o(Lvideo/like/cas;)Z\n    .locals 0\n\n    iget-boolean p0, p0, Lvideo/like/cas;->s:Z\n\n    return p0\n.end method\n\n.method static o0(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLvideo/like/zua;)V\n    .locals 12\n\n    move-object v6, p0\n\n    move-object v7, p1\n\n    move-object v8, p2\n\n    move-object/from16 v5, p5\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "YYClient doRegisterWithPinCodeCookie,pin:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v1, ",phone:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "like-biz"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v0, v6, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v2\n\n    if-nez v2, :cond_0\n\n    invoke-interface {v0}, Lvideo/like/e5b;->isConnecting()Z\n\n    move-result v2\n\n    if-eqz v2, :cond_1\n\n    :cond_0\n    const-string v2, "[client]register user but linkd is in invalid state."\n\n    invoke-static {v1, v2}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v2, v6, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Lcom/yy/sdk/config/SDKUserData;->clearForLogout()V\n\n    invoke-interface {v0}, Lvideo/like/asa;->disconnect()V\n\n    :cond_1\n    invoke-static {}, Lm/x/common/utils/Utils;->M()Z\n\n    move-result v0\n\n    const/4 v2, 0x0\n\n    const/4 v3, 0x0\n\n    if-nez v0, :cond_2\n\n    const-string v0, "[client]login fail due to no network."\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, 0x2\n\n    invoke-direct {p0, v5, v3, v0, v2}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    goto/16 :goto_0\n\n    :cond_2\n    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_3\n\n    const-string v0, "[client]login fail due to phone is 0"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/16 v0, 0x9\n\n    invoke-direct {p0, v5, v3, v0, v2}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    goto/16 :goto_0\n\n    :cond_3\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/4 v1, 0x1\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v9\n\n    iget-object v0, v6, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    if-eqz v0, :cond_4\n\n    iget-object v1, v6, Lvideo/like/cas;->p:Ljava/lang/Runnable;\n\n    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V\n\n    :cond_4\n    invoke-direct {p0, v5}, Lvideo/like/cas;->q3(Lvideo/like/zua;)V\n\n    const/4 v0, 0x5\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    const-string v1, "email"\n\n    invoke-virtual {v0, v1, p1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    const-string v1, "pincodeCookie"\n\n    invoke-virtual {v0, v1, p2}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    const-string v2, "forceRegister"\n\n    invoke-virtual {v0, v2, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-instance v10, Lvideo/like/was;\n\n    move-object v0, v10\n\n    move-object v1, p0\n\n    move-object v2, p1\n\n    move-object v3, p2\n\n    move-object v4, v9\n\n    move-object/from16 v5, p5\n\n    invoke-direct/range {v0 .. v5}, Lvideo/like/was;-><init>(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/zua;)V\n\n    iget-object v11, v6, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    if-eqz v11, :cond_5\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_5\n\n    invoke-static {}, Lvideo/like/t2;->v()Lvideo/like/zva;\n\n    move-result-object v0\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v2\n\n    iget-object v3, v6, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    iget-object v5, v6, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    move-object v1, v9\n\n    move-object v4, v10\n\n    move-object v6, p1\n\n    move-object v7, p2\n\n    move-object v8, p3\n\n    move-object/from16 v9, p4\n\n    invoke-interface/range {v0 .. v9}, Lvideo/like/zva;->v(Ljava/lang/String;Landroid/content/Context;Lvideo/like/ira;Lvideo/like/fda;Lvideo/like/vfa;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B)Lvideo/like/xtd;\n\n    move-result-object v0\n\n    invoke-interface {v11, v0}, Lvideo/like/ira;->k(Lvideo/like/kh1;)Z\n\n    :cond_5\n    :goto_0\n    return-void\n.end method\n\n.method public static o1(Landroid/content/Context;)Z\n    .locals 2\n\n    new-instance v0, Ljava/io/File;\n\n    invoke-virtual {p0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;\n\n    move-result-object p0\n\n    const-string v1, "K979I2334C004K234E2546D"\n\n    invoke-direct {v0, p0, v1}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V\n\n    invoke-virtual {v0}, Ljava/io/File;->exists()Z\n\n    move-result p0\n\n    return p0\n.end method\n\n.method static bridge synthetic p(Lvideo/like/cas;)Z\n    .locals 0\n\n    iget-boolean p0, p0, Lvideo/like/cas;->m:Z\n\n    return p0\n.end method\n\n.method static bridge synthetic q(Lvideo/like/cas;)Lvideo/like/k5e;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->f:Lvideo/like/k5e;\n\n    return-object p0\n.end method\n\n.method private q3(Lvideo/like/zua;)V\n    .locals 3\n\n    new-instance v0, Lvideo/like/cas$q;\n\n    invoke-direct {v0, p0, p1}, Lvideo/like/cas$q;-><init>(Lvideo/like/cas;Lvideo/like/zua;)V\n\n    iput-object v0, p0, Lvideo/like/cas;->p:Ljava/lang/Runnable;\n\n    invoke-static {}, Lvideo/like/bds;->y()I\n\n    move-result p1\n\n    mul-int/lit8 p1, p1, 0x2\n\n    invoke-static {}, Lvideo/like/bds;->x()I\n\n    move-result v1\n\n    mul-int/lit8 v1, v1, 0x3\n\n    add-int/2addr v1, p1\n\n    const p1, 0x9c40\n\n    add-int/2addr v1, p1\n\n    int-to-long v1, v1\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v0, v1, v2}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z\n\n    return-void\n.end method\n\n.method static r0(Lvideo/like/cas;Lvideo/like/zua;[BJZ[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;IBI)V\n    .locals 18\n\n    move-object/from16 v8, p0\n\n    move-object/from16 v7, p1\n\n    move-object/from16 v3, p2\n\n    move-wide/from16 v9, p3\n\n    invoke-virtual/range {p0 .. p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "YYClient doRegisterWithPinCode,pin:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    new-instance v1, Ljava/lang/String;\n\n    invoke-direct {v1, v3}, Ljava/lang/String;-><init>([B)V\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v1, ",phone:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, v9, v10}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    const-string v1, ",registerAgain:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move/from16 v11, p5\n\n    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ",pinCodeType:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move/from16 v12, p9\n\n    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v1, ",flashCallAnswerFlag:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move/from16 v13, p10\n\n    invoke-virtual {v0, v13}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v1, ",flashCallAnswerTime:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move/from16 v14, p11\n\n    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "like-biz"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v0, v8, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v2\n\n    if-nez v2, :cond_0\n\n    invoke-interface {v0}, Lvideo/like/e5b;->isConnecting()Z\n\n    move-result v2\n\n    if-eqz v2, :cond_1\n\n    :cond_0\n    const-string v2, "[client]register user but linkd is in invalid state."\n\n    invoke-static {v1, v2}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v2, v8, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v2}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Lcom/yy/sdk/config/SDKUserData;->clearForLogout()V\n\n    invoke-interface {v0}, Lvideo/like/asa;->disconnect()V\n\n    :cond_1\n    invoke-static {}, Lm/x/common/utils/Utils;->M()Z\n\n    move-result v0\n\n    const/4 v2, 0x0\n\n    const/4 v4, 0x0\n\n    if-nez v0, :cond_2\n\n    const-string v0, "[client]login fail due to no network."\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, 0x2\n\n    invoke-direct {v8, v7, v4, v0, v2}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    goto/16 :goto_1\n\n    :cond_2\n    const-wide/16 v5, 0x0\n\n    cmp-long v0, v9, v5\n\n    if-nez v0, :cond_3\n\n    const-string v0, "[client]login fail due to phone is 0"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/16 v0, 0x9\n\n    invoke-direct {v8, v7, v4, v0, v2}, Lvideo/like/cas;->H1(Lvideo/like/zua;ZILjava/lang/String;)V\n\n    goto/16 :goto_1\n\n    :cond_3\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/4 v1, 0x1\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v15\n\n    iget-object v0, v8, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    if-eqz v0, :cond_4\n\n    iget-object v1, v8, Lvideo/like/cas;->p:Ljava/lang/Runnable;\n\n    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V\n\n    :cond_4\n    invoke-direct/range {p0 .. p1}, Lvideo/like/cas;->q3(Lvideo/like/zua;)V\n\n    const/4 v0, 0x5\n\n    invoke-static {v0}, Lvideo/like/s9k;->z(I)Lvideo/like/s9k;\n\n    move-result-object v0\n\n    if-nez v3, :cond_5\n\n    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    goto :goto_0\n\n    :cond_5\n    new-instance v1, Ljava/lang/String;\n\n    invoke-direct {v1, v3}, Ljava/lang/String;-><init>([B)V\n\n    :goto_0\n    const-string v2, "pincode"\n\n    invoke-virtual {v0, v2, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-static/range {p5 .. p5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    const-string v2, "forceRegister"\n\n    invoke-virtual {v0, v2, v1}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    new-instance v6, Ljava/lang/String;\n\n    invoke-direct {v6, v3}, Ljava/lang/String;-><init>([B)V\n\n    new-instance v16, Lvideo/like/vas;\n\n    move-object/from16 v0, v16\n\n    move-object/from16 v1, p0\n\n    move/from16 v2, p5\n\n    move-object/from16 v3, p2\n\n    move-wide/from16 v4, p3\n\n    move-object/from16 v17, v6\n\n    move-object v6, v15\n\n    move-object/from16 v7, p1\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/vas;-><init>(Lvideo/like/cas;Z[BJLjava/lang/String;Lvideo/like/zua;)V\n\n    iget-object v0, v8, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    move-object v1, v15\n\n    move-wide/from16 v2, p3\n\n    move/from16 v4, p5\n\n    move-object/from16 v5, v17\n\n    move-object/from16 v6, p6\n\n    move-object/from16 v7, p7\n\n    move-object/from16 v8, p8\n\n    move/from16 v9, p9\n\n    move/from16 v10, p10\n\n    move/from16 v11, p11\n\n    move-object/from16 v12, v16\n\n    invoke-interface/range {v0 .. v12}, Lvideo/like/ira;->r(Ljava/lang/String;JZLjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;IBILvideo/like/fda;)Z\n\n    :goto_1\n    return-void\n.end method\n\n.method static bridge synthetic s(Lvideo/like/cas;)Lvideo/like/u1i;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->w:Lvideo/like/u1i;\n\n    return-object p0\n.end method\n\n.method static bridge synthetic t(Lvideo/like/cas;)Lvideo/like/e5b;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/cas;->d:Lvideo/like/asa;\n\n    return-object p0\n.end method\n\n.method public static synthetic v(Landroid/os/Bundle;Ljava/lang/String;Lvideo/like/zua;Lvideo/like/cas;)V\n    .locals 0\n\n    invoke-direct {p3, p0, p1, p2}, Lvideo/like/cas;->n1(Landroid/os/Bundle;Ljava/lang/String;Lvideo/like/zua;)V\n\n    return-void\n.end method\n\n.method static w0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;Lvideo/like/cas;)V\n    .locals 8\n\n    invoke-virtual {p5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    new-instance v7, Lvideo/like/r9s;\n\n    move-object v0, v7\n\n    move-object v1, p0\n\n    move-object v2, p2\n\n    move-object v3, p1\n\n    move-object v4, p3\n\n    move-object v5, p4\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/r9s;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;Lvideo/like/cas;)V\n\n    iget-object p1, p5, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p1, p0, v7}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V\n\n    return-void\n.end method\n\n.method public static synthetic x(Lvideo/like/cas;Z[BJLjava/lang/String;Lvideo/like/zua;Landroid/os/Bundle;)V\n    .locals 12\n\n    move-object v9, p0\n\n    move-object/from16 v1, p7\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    const-string v2, "like-biz"\n\n    const-string v0, "result_code"\n\n    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v4\n\n    const-string v0, "result_data"\n\n    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v5\n\n    const-string v0, "ext_info"\n\n    const-string v3, ""\n\n    invoke-virtual {v1, v0, v3}, Landroid/os/BaseBundle;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v7\n\n    :try_start_0\n    const-string v0, "user_id"\n\n    invoke-virtual {v1, v0}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;)I\n\n    move-result v0\n\n    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object v0\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    move-exception v0\n\n    const-string v6, "YYClient loginWithPinCode get uidStr onOpFailed exception:"\n\n    invoke-static {v0, v6, v2}, Lcom/facebook/appevents/q;->z(Ljava/lang/Exception;Ljava/lang/String;Ljava/lang/String;)V\n\n    move-object v0, v3\n\n    :goto_0\n    const-string v3, "ext_infos_map"\n\n    invoke-virtual {v1, v3}, Landroid/os/Bundle;->getSerializable(Ljava/lang/String;)Ljava/io/Serializable;\n\n    move-result-object v3\n\n    move-object v8, v3\n\n    check-cast v8, Ljava/util/Map;\n\n    if-eqz p1, :cond_0\n\n    const/16 v3, 0x8\n\n    goto :goto_1\n\n    :cond_0\n    const/4 v3, 0x7\n\n    :goto_1\n    invoke-static {v3}, Lvideo/like/t9k;->z(I)Lvideo/like/t9k;\n\n    move-result-object v3\n\n    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v6\n\n    const-string v10, "code"\n\n    invoke-virtual {v3, v10, v6}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v3\n\n    new-instance v6, Ljava/lang/String;\n\n    move-object v10, p2\n\n    invoke-direct {v6, p2}, Ljava/lang/String;-><init>([B)V\n\n    const-string v10, "pincode"\n\n    invoke-virtual {v3, v10, v6}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->with(Ljava/lang/String;Ljava/lang/Object;)Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;\n\n    move-result-object v3\n\n    invoke-virtual {v3}, Lsg/bigo/live/bigostat/info/shortvideo/LikeBaseReporter;->report()V\n\n    const/16 v3, 0x209\n\n    if-eq v4, v3, :cond_2\n\n    const/16 v3, 0x1c5\n\n    if-eq v4, v3, :cond_2\n\n    if-eqz p1, :cond_1\n\n    const/4 v3, 0x3\n\n    :goto_2\n    move-wide v10, p3\n\n    goto :goto_3\n\n    :cond_1\n    const/4 v3, 0x2\n\n    goto :goto_2\n\n    :goto_3\n    invoke-static {v10, v11, v3}, Lvideo/like/c7k;->x(JB)V\n\n    :cond_2\n    const/4 v10, 0x0\n\n    if-nez v4, :cond_3\n\n    iget-object v3, v9, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v3}, Lsg/bigo/live/storage/y;->z(Landroid/content/Context;)Lvideo/like/via;\n\n    move-result-object v3\n\n    iget-object v4, v9, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v4}, Lvideo/like/hbs;->D()I\n\n    move-result v4\n\n    const/4 v6, 0x1\n\n    invoke-interface {v3, v4, v6}, Lvideo/like/via;->z(II)V\n\n    const-string v3, "account_changed"\n\n    invoke-virtual {v1, v3, v10}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z\n\n    move-result v3\n\n    const-string v1, "loginWithPinCode onOpSuccess, accountChanged="\n\n    invoke-static {v1, v2, v3}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V\n\n    const/4 v6, 0x0\n\n    move-object v1, p0\n\n    move v2, v3\n\n    move-object/from16 v3, p5\n\n    move-object v4, v5\n\n    move-object v5, v0\n\n    move-object/from16 v7, p6\n\n    invoke-direct/range {v1 .. v7}, Lvideo/like/cas;->V0(ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lvideo/like/zua;)V\n\n    goto :goto_4\n\n    :cond_3\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "loginWithPinCode onOpFailed:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    move-object/from16 v1, p5\n\n    invoke-static {v4, v1}, Lvideo/like/lme;->d(ILjava/lang/String;)V\n\n    const/4 v3, 0x0\n\n    const/4 v6, 0x0\n\n    move-object v1, p0\n\n    move-object/from16 v2, p6\n\n    invoke-direct/range {v1 .. v8}, Lvideo/like/cas;->N1(Lvideo/like/zua;ZILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;)V\n\n    :goto_4\n    iput-boolean v10, v9, Lvideo/like/cas;->k:Z\n\n    return-void\n.end method\n\n.method static y0(JLjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;[B)V\n    .locals 9\n\n    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;\n\n    invoke-direct {p4, v0, p3}, Lvideo/like/cas;->U1(Ljava/lang/Boolean;Lvideo/like/zua;)Z\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v0\n\n    const/4 v1, 0x2\n\n    invoke-virtual {v0, v1}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v3\n\n    new-instance v8, Lvideo/like/cbs;\n\n    invoke-direct {v8, p4, v3, p3}, Lvideo/like/cbs;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    iget-object v2, p4, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    move-object v4, p2\n\n    move-wide v5, p0\n\n    move-object v7, p5\n\n    invoke-interface/range {v2 .. v8}, Lvideo/like/ira;->p(Ljava/lang/String;Ljava/lang/String;J[BLvideo/like/fda;)Z\n\n    :goto_0\n    return-void\n.end method\n\n\n# virtual methods\n.method public final Bd(Lvideo/like/c6b;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/cas;->d:Lvideo/like/asa;\n\n    invoke-static {v0, p1}, Lvideo/like/ral;->y(Lvideo/like/asa;Lvideo/like/c6b;)V\n\n    return-void\n.end method\n\n.method public final Cd(Ljava/util/HashMap;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {}, Lvideo/like/no7;->x()Lvideo/like/no7;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lvideo/like/no7;->a:Ljava/util/HashMap;\n\n    sget p1, Lvideo/like/sip;->z:I\n\n    return-void\n.end method\n\n.method public final Ce(JLjava/lang/String;Lvideo/like/zua;[B)V\n    .locals 8\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v7, Lvideo/like/abs;\n\n    move-object v0, v7\n\n    move-wide v1, p1\n\n    move-object v3, p3\n\n    move-object v4, p4\n\n    move-object v5, p0\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/abs;-><init>(JLjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;[B)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final D0(Z)V\n    .locals 1\n\n    iput-boolean p1, p0, Lvideo/like/cas;->s:Z\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->D0(Z)V\n\n    invoke-direct {p0}, Lvideo/like/cas;->S0()V\n\n    invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lsg/bigo/titan/w;->k(Z)V\n\n    return-void\n.end method\n\n.method public final D2(J[BBIIBIZZLvideo/like/zua;)V\n    .locals 14\n\n    new-instance v13, Lvideo/like/cas$d;\n\n    move-object v0, v13\n\n    move-object v1, p0\n\n    move-object/from16 v2, p11\n\n    move-wide v3, p1\n\n    move-object/from16 v5, p3\n\n    move/from16 v6, p4\n\n    move/from16 v7, p10\n\n    move/from16 v8, p5\n\n    move/from16 v9, p6\n\n    move/from16 v10, p7\n\n    move/from16 v11, p8\n\n    move/from16 v12, p9\n\n    invoke-direct/range {v0 .. v12}, Lvideo/like/cas$d;-><init>(Lvideo/like/cas;Lvideo/like/zua;J[BBZIIBIZ)V\n\n    move-object v0, p0\n\n    iget-object v1, v0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {v1, v13}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final D9(I[BILvideo/like/zua;)V\n    .locals 9\n\n    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;\n\n    move-result-object v0\n\n    sget-object v1, Lsg/bigo/core/task/TaskType;->NETWORK:Lsg/bigo/core/task/TaskType;\n\n    new-instance v8, Lvideo/like/cas$g;\n\n    move-object v2, v8\n\n    move-object v3, p0\n\n    move-object v4, p4\n\n    move-object v5, p2\n\n    move v6, p1\n\n    move v7, p3\n\n    invoke-direct/range {v2 .. v7}, Lvideo/like/cas$g;-><init>(Lvideo/like/cas;Lvideo/like/zua;[BII)V\n\n    invoke-virtual {v0, v1, v8}, Lsg/bigo/core/task/AppExecutors;->a(Lsg/bigo/core/task/TaskType;Ljava/lang/Runnable;)Lvideo/like/yio;\n\n    return-void\n.end method\n\n.method public final Dd()V\n    .locals 2\n\n    const-string v0, "YYClient"\n\n    const-string v1, "post logoutLocal"\n\n    invoke-static {v0, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    new-instance v0, Lvideo/like/cas$v;\n\n    invoke-direct {v0, p0}, Lvideo/like/cas$v;-><init>(Lvideo/like/cas;)V\n\n    iget-object v1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final E(Z)V\n    .locals 2\n\n    const-string v0, "setForeground:"\n\n    const-string v1, "RoomProXLog"\n\n    invoke-static {v0, v1, p1}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V\n\n    iget-object v0, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v0}, Lvideo/like/pl3;->u()Lvideo/like/ul0;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lvideo/like/ul0;->v(Z)V\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->E(Z)V\n\n    const-class v0, Lsg/bigo/live/manager/setting/ISettingManager;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lsg/bigo/live/manager/setting/v;\n\n    if-eqz v0, :cond_0\n\n    invoke-virtual {v0, p1}, Lsg/bigo/live/manager/setting/v;->b(Z)V\n\n    :cond_0\n    invoke-static {}, Lvideo/like/w1l;->A()Lvideo/like/w1l;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lvideo/like/w1l;->K(Z)V\n\n    invoke-static {}, Lvideo/like/o8a;->y()Lvideo/like/o8a;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lvideo/like/o8a;->a(Z)V\n\n    invoke-direct {p0}, Lvideo/like/cas;->S0()V\n\n    invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lsg/bigo/titan/w;->j(Z)V\n\n    return-void\n.end method\n\n.method public final E2(Ljava/lang/String;ILjava/lang/String;ILvideo/like/zua;)V\n    .locals 8\n\n    new-instance v7, Lvideo/like/cas$n;\n\n    move-object v0, v7\n\n    move-object v1, p0\n\n    move-object v2, p1\n\n    move v3, p2\n\n    move-object v4, p3\n\n    move v5, p4\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/cas$n;-><init>(Lvideo/like/cas;Ljava/lang/String;ILjava/lang/String;ILvideo/like/zua;)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final Eg(I[BILvideo/like/zua;)V\n    .locals 9\n\n    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;\n\n    move-result-object v0\n\n    sget-object v1, Lsg/bigo/core/task/TaskType;->NETWORK:Lsg/bigo/core/task/TaskType;\n\n    new-instance v8, Lvideo/like/cas$f;\n\n    move-object v2, v8\n\n    move-object v3, p0\n\n    move-object v4, p4\n\n    move-object v5, p2\n\n    move v6, p1\n\n    move v7, p3\n\n    invoke-direct/range {v2 .. v7}, Lvideo/like/cas$f;-><init>(Lvideo/like/cas;Lvideo/like/zua;[BII)V\n\n    invoke-virtual {v0, v1, v8}, Lsg/bigo/core/task/AppExecutors;->a(Lsg/bigo/core/task/TaskType;Ljava/lang/Runnable;)Lvideo/like/yio;\n\n    return-void\n.end method\n\n.method public final Gg(Lvideo/like/kca;)V\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    if-nez p1, :cond_0\n\n    return-void\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/cas;->c:Lvideo/like/y4o;\n\n    instance-of v1, v0, Lvideo/like/y4o;\n\n    if-eqz v1, :cond_1\n\n    invoke-virtual {v0, p1}, Lvideo/like/y4o;->f(Lvideo/like/kca;)V\n\n    :cond_1\n    return-void\n.end method\n\n.method public final I1(Z)V\n    .locals 3\n\n    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;\n\n    move-result-object v0\n\n    sget-object v1, Lsg/bigo/core/task/TaskType;->IO:Lsg/bigo/core/task/TaskType;\n\n    new-instance v2, Lvideo/like/cas$p;\n\n    invoke-direct {v2, p0, p1}, Lvideo/like/cas$p;-><init>(Lvideo/like/cas;Z)V\n\n    invoke-virtual {v0, v1, v2}, Lsg/bigo/core/task/AppExecutors;->a(Lsg/bigo/core/task/TaskType;Ljava/lang/Runnable;)Lvideo/like/yio;\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->I1(Z)V\n\n    return-void\n.end method\n\n.method public final I2(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    if-eqz v0, :cond_0\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->a2(I)V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final Ib()J\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    sget-wide v0, Lvideo/like/cas;->B:J\n\n    return-wide v0\n.end method\n\n.method public final K2(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    if-eqz v0, :cond_0\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->S1(I)V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final Kd(Z)V\n    .locals 0\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {p1}, Lvideo/like/n1l;->w(Z)V\n\n    return-void\n.end method\n\n.method public final M2(Ljava/lang/String;)V\n    .locals 14\n\n    iget-object v0, p0, Lvideo/like/cas;->q:Ljava/util/concurrent/atomic/AtomicBoolean;\n\n    const/4 v1, 0x0\n\n    const/4 v2, 0x1\n\n    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->compareAndSet(ZZ)Z\n\n    move-result v3\n\n    if-nez v3, :cond_0\n\n    return-void\n\n    :cond_0\n    invoke-static {}, Lm/x/common/utils/Utils;->M()Z\n\n    move-result v3\n\n    iget-object v4, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v4}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v5\n\n    invoke-interface {v4}, Lvideo/like/e5b;->isConnecting()Z\n\n    move-result v6\n\n    iget-object v7, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v7}, Lvideo/like/hbs;->La()Z\n\n    move-result v8\n\n    iget-object v9, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v9}, Lvideo/like/pl3;->f()Ljava/lang/String;\n\n    move-result-object v10\n\n    invoke-static {v10}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v10\n\n    xor-int/2addr v2, v10\n\n    invoke-virtual {v9}, Lvideo/like/pl3;->u()Lvideo/like/ul0;\n\n    move-result-object v10\n\n    invoke-virtual {v10}, Lvideo/like/ul0;->z()Z\n\n    move-result v10\n\n    invoke-virtual {v9}, Lvideo/like/pl3;->c()Z\n\n    move-result v9\n\n    invoke-virtual {v7}, Lvideo/like/hbs;->Z1()Z\n\n    invoke-virtual {v7}, Lvideo/like/hbs;->la()Z\n\n    move-result v7\n\n    xor-int/lit8 v11, v10, 0x1\n\n    new-instance v12, Ljava/lang/StringBuilder;\n\n    const-string v13, "msg:"\n\n    invoke-direct {v12, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string p1, ", network="\n\n    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v12, v3}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string p1, ", networkJudgment="\n\n    invoke-virtual {v12, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string p1, ", isConnected="\n\n    const-string v13, ", isConnecting="\n\n    invoke-static {v12, v11, p1, v5, v13}, Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/e;->z(Ljava/lang/StringBuilder;ZLjava/lang/String;ZLjava/lang/String;)V\n\n    const-string p1, ", hasUserName="\n\n    const-string v11, ", foreground="\n\n    invoke-static {v12, v6, p1, v2, v11}, Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/e;->z(Ljava/lang/StringBuilder;ZLjava/lang/String;ZLjava/lang/String;)V\n\n    const-string p1, ", isPending="\n\n    const-string v2, ", isVisitorValid="\n\n    invoke-static {v12, v10, p1, v9, v2}, Lcom/moloco/sdk/xenoss/sdkdevkit/android/adrenderer/internal/e;->z(Ljava/lang/StringBuilder;ZLjava/lang/String;ZLjava/lang/String;)V\n\n    const-string p1, "YYClient"\n\n    invoke-static {v12, v7, p1}, Lvideo/like/of;->y(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    if-nez v3, :cond_1\n\n    if-eqz v10, :cond_3\n\n    :cond_1\n    if-nez v8, :cond_2\n\n    if-eqz v7, :cond_3\n\n    :cond_2\n    if-nez v5, :cond_3\n\n    if-nez v6, :cond_3\n\n    if-nez v9, :cond_3\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object p1\n\n    const/4 v0, 0x3\n\n    invoke-virtual {p1, v0}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object p1\n\n    new-instance v0, Lvideo/like/cas$k;\n\n    invoke-direct {v0, p0, p1}, Lvideo/like/cas$k;-><init>(Lvideo/like/cas;Ljava/lang/String;)V\n\n    invoke-interface {v4, p1, v0}, Lvideo/like/asa;->Z1(Ljava/lang/String;Lvideo/like/fda;)V\n\n    goto :goto_0\n\n    :cond_3\n    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V\n\n    :goto_0\n    return-void\n.end method\n\n.method public final Mb()V\n    .locals 0\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    return-void\n.end method\n\n.method public final O5()J\n    .locals 2\n\n    sget-wide v0, Lvideo/like/vbs;->y:J\n\n    return-wide v0\n.end method\n\n.method public final Q1(ILjava/lang/String;)V\n    .locals 6\n\n    sget v0, Lvideo/like/cas;->t:I\n\n    const/16 v1, 0x24\n\n    if-eq p1, v1, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;\n\n    move-result-object v2\n\n    sget-object v3, Lsg/bigo/core/task/TaskType;->WORK:Lsg/bigo/core/task/TaskType;\n\n    new-instance v4, Lvideo/like/mas;\n\n    invoke-direct {v4, v0}, Lvideo/like/mas;-><init>(I)V\n\n    invoke-virtual {v2, v3, v4}, Lsg/bigo/core/task/AppExecutors;->a(Lsg/bigo/core/task/TaskType;Ljava/lang/Runnable;)Lvideo/like/yio;\n\n    new-instance v2, Landroid/content/Intent;\n\n    invoke-direct {v2}, Landroid/content/Intent;-><init>()V\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v3\n\n    invoke-virtual {v3}, Landroid/content/Context;->getPackageName()Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-virtual {v2, v3}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;\n\n    const-string v3, "delAccKickOut"\n\n    invoke-virtual {v2, v3}, Landroid/content/Intent;->setAction(Ljava/lang/String;)Landroid/content/Intent;\n\n    const-string v3, "delUid"\n\n    invoke-virtual {v2, v3, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;\n\n    invoke-static {}, Lvideo/like/gn0;->w()Landroid/content/Context;\n\n    move-result-object v0\n\n    invoke-virtual {v0, v2}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V\n\n    :goto_0\n    iget-object v0, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    const/16 v2, 0x23\n\n    if-ne p1, v2, :cond_1\n\n    new-instance p1, Landroid/content/Intent;\n\n    const-string p2, "video.like.action.WEB_LOGIN"\n\n    invoke-direct {p1, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V\n\n    const-string p2, "video.like"\n\n    invoke-virtual {p1, p2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;\n\n    invoke-virtual {v0, p1}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V\n\n    goto/16 :goto_2\n\n    :cond_1\n    new-instance v2, Ljava/lang/StringBuilder;\n\n    const-string v3, "You are Global kicked offf, reason:"\n\n    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v3, ", info:"\n\n    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v2\n\n    const-string v3, "like-biz"\n\n    invoke-static {v3, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget v2, Lvideo/like/cas;->t:I\n\n    invoke-static {v2}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Lsg/bigo/live/uid/Uid;->longValue()J\n\n    move-result-wide v2\n\n    invoke-static {v0, p1, p2, v2, v3}, Lvideo/like/cas;->U0(Landroid/content/Context;ILjava/lang/String;J)V\n\n    const-string p1, "mark"\n\n    const-string p2, "doLogoutLocal"\n\n    invoke-static {p1, p2}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 p1, 0x1\n\n    invoke-direct {p0, p1, p1, p1}, Lvideo/like/cas;->b1(ZZZ)V\n\n    invoke-static {v0}, Lvideo/like/cas;->k1(Landroid/content/Context;)I\n\n    move-result p2\n\n    const/16 v2, 0x12\n\n    const v3, 0x7f121fdb\n\n    if-eq p2, v2, :cond_4\n\n    const/16 v2, 0x1c\n\n    if-eq p2, v2, :cond_5\n\n    const/16 v2, 0x1e\n\n    if-eq p2, v2, :cond_5\n\n    if-eq p2, v1, :cond_3\n\n    const/16 v1, 0x2c\n\n    if-eq p2, v1, :cond_2\n\n    goto :goto_1\n\n    :cond_2\n    const v3, 0x7f121fdc\n\n    goto :goto_1\n\n    :cond_3\n    const v3, 0x7f120486\n\n    :cond_4\n    :goto_1\n    invoke-static {}, Lvideo/like/uk0;->w()Lvideo/like/uk0;\n\n    move-result-object p2\n\n    invoke-virtual {p2}, Lvideo/like/uk0;->x()V\n\n    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;\n\n    move-result-object p2\n\n    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-virtual {p2, v1}, Landroid/content/pm/PackageManager;->getLaunchIntentForPackage(Ljava/lang/String;)Landroid/content/Intent;\n\n    move-result-object p2\n\n    if-eqz p2, :cond_5\n\n    const/high16 v1, 0x10000000\n\n    invoke-virtual {p2, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;\n\n    const v1, 0x8000\n\n    invoke-virtual {p2, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;\n\n    const-string v1, "come_from"\n\n    invoke-virtual {p2, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;\n\n    const/high16 v1, 0x4000000\n\n    const/4 v2, 0x0\n\n    invoke-static {v0, v2, p2, v1}, Landroid/app/PendingIntent;->getActivity(Landroid/content/Context;ILandroid/content/Intent;I)Landroid/app/PendingIntent;\n\n    move-result-object p2\n\n    const v1, 0x7f1202a0\n\n    invoke-static {v0, v1}, Lvideo/like/o6m;->z(Landroid/content/Context;I)Ljava/lang/String;\n\n    move-result-object v1\n\n    sget-object v4, Lvideo/like/qbl;->z:Lvideo/like/qbl$z;\n\n    invoke-virtual {v4}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {}, Lvideo/like/qbl$z;->z()I\n\n    move-result v4\n\n    const v5, 0x7f121fdd\n\n    invoke-static {v0, v5}, Lvideo/like/o6m;->z(Landroid/content/Context;I)Ljava/lang/String;\n\n    move-result-object v5\n\n    invoke-static {v0, v3}, Lvideo/like/o6m;->z(Landroid/content/Context;I)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {}, Lvideo/like/uk0;->w()Lvideo/like/uk0;\n\n    move-result-object v3\n\n    invoke-virtual {v3, v1}, Lvideo/like/uk0;->v(Ljava/lang/String;)Lvideo/like/exh;\n\n    move-result-object v1\n\n    invoke-virtual {v1, v4}, Lvideo/like/exh;->C(I)V\n\n    invoke-virtual {v1, v5}, Lvideo/like/exh;->e(Ljava/lang/CharSequence;)V\n\n    invoke-virtual {v1, v5}, Lvideo/like/exh;->F(Ljava/lang/CharSequence;)V\n\n    invoke-virtual {v1, v0}, Lvideo/like/exh;->d(Ljava/lang/CharSequence;)V\n\n    invoke-virtual {v1, p2}, Lvideo/like/exh;->c(Landroid/app/PendingIntent;)V\n\n    invoke-virtual {v1, v2}, Lvideo/like/exh;->q(Z)V\n\n    invoke-virtual {v1, p1}, Lvideo/like/exh;->v(Z)V\n\n    const/4 p2, -0x1\n\n    invoke-virtual {v1, p2}, Lvideo/like/exh;->g(I)V\n\n    const-string p2, "#FFFF00FF"\n\n    invoke-static {p2}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I\n\n    move-result p2\n\n    const/16 v0, 0x3e8\n\n    invoke-virtual {v1, p2, v0, v0}, Lvideo/like/exh;->n(III)V\n\n    invoke-virtual {v1}, Lvideo/like/exh;->x()Landroid/app/Notification;\n\n    move-result-object p2\n\n    iget v1, p2, Landroid/app/Notification;->flags:I\n\n    or-int/2addr v1, p1\n\n    iput v1, p2, Landroid/app/Notification;->flags:I\n\n    invoke-static {p1, p2}, Lvideo/like/uyh;->z(ILandroid/app/Notification;)V\n\n    invoke-static {}, Lvideo/like/uyh;->x()[J\n\n    move-result-object p1\n\n    iput-object p1, p2, Landroid/app/Notification;->vibrate:[J\n\n    invoke-static {}, Lvideo/like/uk0;->w()Lvideo/like/uk0;\n\n    move-result-object p1\n\n    invoke-virtual {p1, v0, p2}, Lvideo/like/uk0;->u(ILandroid/app/Notification;)V\n\n    :cond_5\n    :goto_2\n    return-void\n.end method\n\n.method public final R2([I)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->Y1([I)V\n\n    return-void\n.end method\n\n.method public final T2()Ljava/lang/String;\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/cas;->g:Lvideo/like/w1b;\n\n    invoke-virtual {v0}, Lvideo/like/w1b;->f()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final Td()V\n    .locals 3\n\n    const/4 v0, 0x1\n\n    iput-boolean v0, p0, Lvideo/like/cas;->h:Z\n\n    iget-boolean v0, p0, Lvideo/like/cas;->i:Z\n\n    if-nez v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/cas;->o:Ljava/lang/Runnable;\n\n    invoke-static {v0}, Lvideo/like/qdp;->x(Ljava/lang/Runnable;)V\n\n    iget-boolean v1, p0, Lvideo/like/cas;->h:Z\n\n    if-eqz v1, :cond_1\n\n    const-wide/16 v1, 0x0\n\n    invoke-static {v0, v1, v2}, Lvideo/like/qdp;->v(Ljava/lang/Runnable;J)V\n\n    goto :goto_0\n\n    :cond_1\n    sget-wide v1, Lvideo/like/cas;->A:J\n\n    invoke-static {v0, v1, v2}, Lvideo/like/qdp;->v(Ljava/lang/Runnable;J)V\n\n    :goto_0\n    return-void\n.end method\n\n.method public final U6(Lvideo/like/zua;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v0, Lvideo/like/cas$e;\n\n    invoke-direct {v0, p0, p1}, Lvideo/like/cas$e;-><init>(Lvideo/like/cas;Lvideo/like/zua;)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final U8(Lvideo/like/o7b;)V\n    .locals 1\n\n    new-instance v0, Lvideo/like/cas$w;\n\n    invoke-direct {v0, p0, p1}, Lvideo/like/cas$w;-><init>(Lvideo/like/cas;Lvideo/like/o7b;)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final Va(Lvideo/like/ada;)V\n    .locals 4\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    if-eqz p1, :cond_1\n\n    iget-object v0, p0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    if-eqz v0, :cond_0\n\n    invoke-static {}, Lvideo/like/q8n;->k()Lvideo/like/q8n;\n\n    move-result-object v1\n\n    const/16 v2, 0x13\n\n    invoke-virtual {v1, v2}, Lvideo/like/q8n;->V(B)Ljava/lang/String;\n\n    move-result-object v1\n\n    new-instance v2, Ljava/lang/StringBuilder;\n\n    const-string v3, "1k_"\n\n    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    iget-object v3, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v3}, Lvideo/like/l95;->y(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v2\n\n    new-instance v3, Lvideo/like/cas$m;\n\n    invoke-direct {v3, p1, v1}, Lvideo/like/cas$m;-><init>(Lvideo/like/ada;Ljava/lang/String;)V\n\n    invoke-interface {v0, v1, v2, v3}, Lvideo/like/ira;->D(Ljava/lang/String;Ljava/lang/String;Lvideo/like/fda;)Z\n\n    :cond_0\n    return-void\n\n    :cond_1\n    new-instance p1, Landroid/os/RemoteException;\n\n    const-string v0, "Parameter is null!"\n\n    invoke-direct {p1, v0}, Landroid/os/RemoteException;-><init>(Ljava/lang/String;)V\n\n    throw p1\n.end method\n\n.method public final W(Ljava/lang/String;)Landroid/os/IBinder;\n    .locals 1\n\n    :try_start_0\n    iget-object v0, p0, Lvideo/like/cas;->j:Lvideo/like/iy1;\n\n    invoke-virtual {v0, p1}, Lvideo/like/iy1;->y4(Ljava/lang/String;)Landroid/os/IBinder;\n\n    move-result-object p1\n    :try_end_0\n    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object p1\n\n    :catch_0\n    const/4 p1, 0x0\n\n    return-object p1\n.end method\n\n.method public final W5()V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->w:Lvideo/like/u1i;\n\n    if-eqz v0, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/u1i;->c()V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final Xg(ZLvideo/like/s7b;)V\n    .locals 3\n\n    iget-object v0, p0, Lvideo/like/cas;->w:Lvideo/like/u1i;\n\n    if-eqz v0, :cond_0\n\n    const-class v0, Lvideo/like/mba;\n\n    invoke-direct {p0, v0}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/jm0;\n\n    iget-object v1, p0, Lvideo/like/cas;->w:Lvideo/like/u1i;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    new-instance v2, Lvideo/like/v1i;\n\n    invoke-direct {v2, v1, p1, p2}, Lvideo/like/v1i;-><init>(Lvideo/like/u1i;ZLvideo/like/s7b;)V\n\n    invoke-virtual {v0, v2}, Lvideo/like/jm0;->l(Lvideo/like/kba;)V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final b2()V\n    .locals 2\n\n    new-instance v0, Lvideo/like/cas$u;\n\n    invoke-direct {v0, p0}, Lvideo/like/cas$u;-><init>(Lvideo/like/cas;)V\n\n    iget-object v1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {v1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final f1()I\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    if-eqz v0, :cond_0\n\n    invoke-interface {v0}, Lvideo/like/asa;->f1()I\n\n    move-result v0\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v0, 0x0\n\n    :goto_0\n    return v0\n.end method\n\n.method public final f5()V\n    .locals 0\n\n    invoke-static {}, Lvideo/like/tjf;->v()V\n\n    return-void\n.end method\n\n.method public final fb()I\n    .locals 4\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {}, Lvideo/like/e2l;->z()I\n\n    move-result v0\n\n    iget-object v1, p0, Lvideo/like/cas;->n:Lsg/bigo/titan/y$y;\n\n    const/4 v2, 0x0\n\n    if-eqz v1, :cond_0\n\n    invoke-interface {v1}, Lvideo/like/qtd;->c()I\n\n    move-result v1\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v1, 0x0\n\n    :goto_0\n    const/4 v3, 0x2\n\n    if-ne v0, v3, :cond_1\n\n    if-eq v1, v3, :cond_1\n\n    const/4 v0, 0x0\n\n    :cond_1\n    return v0\n.end method\n\n.method public final ha()J\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    sget-wide v0, Lvideo/like/cas;->C:J\n\n    return-wide v0\n.end method\n\n.method public final i2()Lvideo/like/asa;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    return-object v0\n.end method\n\n.method public final i3(Z)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0, p1}, Lvideo/like/hbs;->K(Z)V\n\n    if-eqz p1, :cond_0\n\n    iget-object p1, p0, Lvideo/like/cas;->b:Lvideo/like/ira;\n\n    invoke-interface {p1}, Lvideo/like/ira;->disconnect()V\n\n    iget-object p1, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p1}, Lvideo/like/asa;->disconnect()V\n\n    invoke-static {}, Lvideo/like/lbl;->v()Lvideo/like/lbl;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {}, Lvideo/like/aih;->w()Lvideo/like/aih;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Lvideo/like/aih;->v()V\n\n    invoke-direct {p0}, Lvideo/like/cas;->V1()V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final i4()J\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v0}, Lvideo/like/pl3;->z()J\n\n    move-result-wide v0\n\n    return-wide v0\n.end method\n\n.method public final j2(JB)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v0, p1, p2, p3}, Lvideo/like/pl3;->m(JB)V\n\n    return-void\n.end method\n\n.method public final j3(Ljava/lang/String;)V\n    .locals 3\n\n    const-string v0, ","\n\n    invoke-virtual {p1, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;\n\n    move-result-object p1\n\n    array-length v0, p1\n\n    new-array v0, v0, [I\n\n    const/4 v1, 0x0\n\n    :goto_0\n    array-length v2, p1\n\n    if-ge v1, v2, :cond_0\n\n    :try_start_0\n    aget-object v2, p1, v1\n\n    invoke-static {v2}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I\n\n    move-result v2\n\n    aput v2, v0, v1\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    :catch_0\n    add-int/lit8 v1, v1, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    iget-object p1, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {p1, v0}, Lvideo/like/asa;->N1([I)V\n\n    return-void\n.end method\n\n.method public final j5(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILvideo/like/zua;)V\n    .locals 9\n\n    new-instance v8, Lvideo/like/cas$o;\n\n    move-object v0, v8\n\n    move-object v1, p0\n\n    move-object v2, p1\n\n    move v3, p2\n\n    move-object v4, p3\n\n    move-object v5, p4\n\n    move v6, p5\n\n    move-object v7, p6\n\n    invoke-direct/range {v0 .. v7}, Lvideo/like/cas$o;-><init>(Lvideo/like/cas;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILvideo/like/zua;)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v8}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final j9(J[BZIIBIZLvideo/like/zua;)V\n    .locals 13\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v12, Lvideo/like/cas$c;\n\n    move-object v0, v12\n\n    move-object v1, p0\n\n    move-object/from16 v2, p10\n\n    move-wide v3, p1\n\n    move-object/from16 v5, p3\n\n    move/from16 v6, p4\n\n    move/from16 v7, p5\n\n    move/from16 v8, p6\n\n    move/from16 v9, p7\n\n    move/from16 v10, p8\n\n    move/from16 v11, p9\n\n    invoke-direct/range {v0 .. v11}, Lvideo/like/cas$c;-><init>(Lvideo/like/cas;Lvideo/like/zua;J[BZIIBIZ)V\n\n    move-object v0, p0\n\n    iget-object v1, v0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {v1, v12}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final jd(Ljava/lang/String;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {}, Lvideo/like/no7;->x()Lvideo/like/no7;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lvideo/like/no7;->b:Ljava/lang/String;\n\n    sget p1, Lvideo/like/sip;->z:I\n\n    return-void\n.end method\n\n.method public final l1()Ljava/lang/String;\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/asa;->F()I\n\n    move-result v1\n\n    const/4 v2, 0x2\n\n    const-string v3, "N/A"\n\n    if-ne v1, v2, :cond_0\n\n    invoke-interface {v0}, Lvideo/like/asa;->d2()Ljava/net/InetSocketAddress;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_0\n\n    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->toString()Ljava/lang/String;\n\n    move-result-object v3\n\n    :cond_0\n    return-object v3\n.end method\n\n.method public final l3(Z)V\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    const-string v0, "setUseZstd "\n\n    const-string v1, "YYClient"\n\n    invoke-static {v0, v1, p1}, Lcom/facebook/appevents/s;->z(Ljava/lang/String;Ljava/lang/String;Z)V\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->W1(Z)V\n\n    return-void\n.end method\n\n.method public final lh(J[BZLvideo/like/zua;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;IBI)V\n    .locals 15\n\n    const-string v0, "### YYClient register phone with pin code:"\n\n    const-string v1, ",code:"\n\n    move-wide/from16 v6, p1\n\n    invoke-static {v6, v7, v0, v1}, Lvideo/like/t9;->y(JLjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object v0\n\n    new-instance v1, Ljava/lang/String;\n\n    move-object/from16 v5, p3\n\n    invoke-direct {v1, v5}, Ljava/lang/String;-><init>([B)V\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v1, ",invitedCode:"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-object/from16 v1, p8\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v2, "like-app"\n\n    invoke-static {v2, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    new-instance v0, Lvideo/like/cas$h;\n\n    move-object v2, v0\n\n    move-object v3, p0\n\n    move-object/from16 v4, p5\n\n    move/from16 v8, p4\n\n    move-object/from16 v9, p6\n\n    move-object/from16 v10, p7\n\n    move-object/from16 v11, p8\n\n    move/from16 v12, p9\n\n    move/from16 v13, p10\n\n    move/from16 v14, p11\n\n    invoke-direct/range {v2 .. v14}, Lvideo/like/cas$h;-><init>(Lvideo/like/cas;Lvideo/like/zua;[BJZ[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;IBI)V\n\n    move-object v1, p0\n\n    iget-object v2, v1, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {v2, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final m1()I\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/asa;->K1()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final m2(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLvideo/like/zua;)V\n    .locals 8\n\n    new-instance v7, Lvideo/like/cas$i;\n\n    move-object v0, v7\n\n    move-object v1, p0\n\n    move-object v2, p1\n\n    move-object v3, p2\n\n    move-object v4, p3\n\n    move-object v5, p4\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/cas$i;-><init>(Lvideo/like/cas;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[BLvideo/like/zua;)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final m6(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v0, p1, p2}, Lvideo/like/j5d;->y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final n2(BIJ)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->y:Lvideo/like/pl3;\n\n    invoke-virtual {v0, p1, p2, p3, p4}, Lvideo/like/pl3;->n(BIJ)V\n\n    return-void\n.end method\n\n.method public final onLinkdConnCookieChanged(I[B)V\n    .locals 0\n\n    return-void\n.end method\n\n.method public final onLinkdConnStat(I)V\n    .locals 10\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "YYClient onLinkdConnStat:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "YYClient"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {}, Lsg/bigo/core/eventbus/z;->z()Lsg/bigo/core/eventbus/y;\n\n    move-result-object v0\n\n    const/4 v1, 0x0\n\n    check-cast v0, Lsg/bigo/core/eventbus/BroadcastBus;\n\n    const-string v2, "video.like.action.LINKD_CONN_CHANGE"\n\n    invoke-virtual {v0, v1, v2}, Lsg/bigo/core/eventbus/BroadcastBus;->x(Landroid/os/Bundle;Ljava/lang/String;)V\n\n    iget-object v0, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    if-eqz v0, :cond_0\n\n    iget-object v1, p0, Lvideo/like/cas;->p:Ljava/lang/Runnable;\n\n    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->D()I\n\n    move-result v1\n\n    iget-object v2, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v2}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v2\n\n    iget-object v3, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    invoke-static {v3, v1, v2}, Lvideo/like/ibs;->x(Landroid/content/Context;IZ)V\n\n    const-class v1, Lsg/bigo/live/manager/setting/ISettingManager;\n\n    invoke-direct {p0, v1}, Lvideo/like/cas;->h1(Ljava/lang/Class;)Landroid/os/IBinder;\n\n    move-result-object v1\n\n    check-cast v1, Lsg/bigo/live/manager/setting/v;\n\n    if-eqz v1, :cond_1\n\n    invoke-virtual {v1}, Lsg/bigo/live/manager/setting/v;->e()Lsg/bigo/live/manager/setting/w;\n\n    move-result-object v1\n\n    invoke-virtual {v1, p1}, Lsg/bigo/live/manager/setting/w;->onLinkdConnStat(I)V\n\n    :cond_1\n    const/4 v1, 0x2\n\n    const-wide/16 v2, 0x0\n\n    if-ne p1, v1, :cond_4\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->D()I\n\n    move-result p1\n\n    sput p1, Lvideo/like/cas;->t:I\n\n    const/4 p1, 0x1\n\n    iput-boolean p1, p0, Lvideo/like/cas;->i:Z\n\n    iget-object p1, p0, Lvideo/like/cas;->o:Ljava/lang/Runnable;\n\n    invoke-static {p1}, Lvideo/like/qdp;->x(Ljava/lang/Runnable;)V\n\n    iget-boolean v1, p0, Lvideo/like/cas;->h:Z\n\n    if-eqz v1, :cond_2\n\n    invoke-static {p1, v2, v3}, Lvideo/like/qdp;->v(Ljava/lang/Runnable;J)V\n\n    goto :goto_0\n\n    :cond_2\n    sget-wide v1, Lvideo/like/cas;->A:J\n\n    invoke-static {p1, v1, v2}, Lvideo/like/qdp;->v(Ljava/lang/Runnable;J)V\n\n    :goto_0\n    invoke-static {}, Lvideo/like/d7s;->x()Lsg/bigo/live/config/CommonSettings;\n\n    move-result-object p1\n\n    if-eqz p1, :cond_3\n\n    invoke-interface {p1}, Lsg/bigo/live/config/CommonSettings;->stuckOptLzt202507()Z\n\n    move-result p1\n\n    if-nez p1, :cond_3\n\n    invoke-static {}, Lsg/bigo/core/task/AppExecutors;->g()Lsg/bigo/core/task/AppExecutors;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Lsg/bigo/core/task/AppExecutors;->x()Ljava/util/concurrent/ThreadPoolExecutor;\n\n    move-result-object p1\n\n    new-instance v1, Lvideo/like/nas;\n\n    invoke-direct {v1, p0}, Lvideo/like/nas;-><init>(Lvideo/like/cas;)V\n\n    invoke-virtual {p1, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->execute(Ljava/lang/Runnable;)V\n\n    :cond_3\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v1\n\n    sput-wide v1, Lvideo/like/cas;->F:J\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object p1\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_7\n\n    if-eqz p1, :cond_7\n\n    const-string v0, "0"\n\n    iput-object v0, p1, Lcom/yy/sdk/config/SDKUserData;->name:Ljava/lang/String;\n\n    goto :goto_1\n\n    :cond_4\n    if-nez p1, :cond_7\n\n    sget-boolean p1, Lvideo/like/xto;->K:Z\n\n    if-eqz p1, :cond_5\n\n    const/4 p1, 0x0\n\n    sput-boolean p1, Lvideo/like/xto;->K:Z\n\n    sget-object p1, Lvideo/like/xto;->L:Ljava/util/LinkedList;\n\n    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;\n\n    move-result-object v7\n\n    sget-object v0, Ljava/util/concurrent/TimeUnit;->DAYS:Ljava/util/concurrent/TimeUnit;\n\n    const-wide/16 v4, 0x1\n\n    invoke-virtual {v0, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J\n\n    move-result-wide v8\n\n    iget-object v4, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    const-string v5, "tcp_overflow"\n\n    const/4 v6, 0x0\n\n    invoke-static/range {v4 .. v9}, Lcom/yy/iheima/h;->d(Landroid/content/Context;Ljava/lang/String;Ljava/lang/NullPointerException;Ljava/lang/String;J)V\n\n    invoke-virtual {p1}, Ljava/util/LinkedList;->clear()V\n\n    :cond_5\n    sget-wide v0, Lvideo/like/cas;->F:J\n\n    cmp-long p1, v0, v2\n\n    if-eqz p1, :cond_6\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    :cond_6\n    sput-wide v2, Lvideo/like/cas;->F:J\n\n    :cond_7\n    :goto_1\n    return-void\n.end method\n\n.method public final onNetworkStateChanged(Z)V\n    .locals 4\n\n    if-eqz p1, :cond_0\n\n    const-string p1, "onNetworkStateChanged"\n\n    invoke-virtual {p0, p1}, Lvideo/like/cas;->M2(Ljava/lang/String;)V\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v0\n\n    sput-wide v0, Lvideo/like/cas;->G:J\n\n    goto :goto_0\n\n    :cond_0\n    sget-wide v0, Lvideo/like/cas;->G:J\n\n    const-wide/16 v2, 0x0\n\n    cmp-long p1, v0, v2\n\n    if-eqz p1, :cond_1\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    :cond_1\n    sput-wide v2, Lvideo/like/cas;->G:J\n\n    :goto_0\n    return-void\n.end method\n\n.method public final p2(Z)V\n    .locals 2\n\n    sput-boolean p1, Lvideo/like/ibs;->z:Z\n\n    iget-object v0, p0, Lvideo/like/cas;->x:Landroid/content/Context;\n\n    if-eqz p1, :cond_0\n\n    iget-object p1, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {p1}, Lvideo/like/hbs;->D()I\n\n    move-result p1\n\n    iget-object v1, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v1}, Lvideo/like/e5b;->isConnected()Z\n\n    move-result v1\n\n    invoke-static {v0, p1, v1}, Lvideo/like/ibs;->x(Landroid/content/Context;IZ)V\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lvideo/like/ibs;->y()V\n\n    :goto_0\n    return-void\n.end method\n\n.method public final q1()Z\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/asa;->P1()Z\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final r1([I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->r1([I)V\n\n    return-void\n.end method\n\n.method public final rc(JLjava/lang/String;Lvideo/like/zua;[B)V\n    .locals 8\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v7, Lvideo/like/bbs;\n\n    move-object v0, v7\n\n    move-wide v1, p1\n\n    move-object v3, p3\n\n    move-object v4, p4\n\n    move-object v5, p0\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/bbs;-><init>(JLjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;[B)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final rd(Ljava/lang/String;Ljava/lang/String;ILvideo/like/zua;)V\n    .locals 7\n\n    new-instance v6, Lvideo/like/cas$j;\n\n    move-object v0, v6\n\n    move-object v1, p0\n\n    move-object v2, p4\n\n    move-object v3, p1\n\n    move-object v4, p2\n\n    move v5, p3\n\n    invoke-direct/range {v0 .. v5}, Lvideo/like/cas$j;-><init>(Lvideo/like/cas;Lvideo/like/zua;Ljava/lang/String;Ljava/lang/String;I)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v6}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final sf(Ljava/lang/String;Ljava/lang/String;ILvideo/like/zua;)V\n    .locals 8\n\n    const-string v0, "like-app"\n\n    const-string v1, "#### YYClient login with password,user:"\n\n    invoke-static {v0, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    new-instance v0, Lvideo/like/cas$b;\n\n    move-object v2, v0\n\n    move-object v3, p0\n\n    move-object v4, p4\n\n    move-object v5, p1\n\n    move-object v6, p2\n\n    move v7, p3\n\n    invoke-direct/range {v2 .. v7}, Lvideo/like/cas$b;-><init>(Lvideo/like/cas;Lvideo/like/zua;Ljava/lang/String;Ljava/lang/String;I)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final t7(Ljava/lang/String;Lvideo/like/zua;)V\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "#### YYClient loginWithAuthFree, user:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "like-app"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    new-instance v0, Lvideo/like/n9s;\n\n    invoke-direct {v0, p0, p1, p2}, Lvideo/like/n9s;-><init>(Lvideo/like/cas;Ljava/lang/String;Lvideo/like/zua;)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final td(Ljava/lang/String;)V\n    .locals 0\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {p1}, Lvideo/like/r8n;->b(Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final u6()Ljava/lang/String;\n    .locals 1\n\n    :try_start_0\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0}, Lvideo/like/asa;->d2()Ljava/net/InetSocketAddress;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;\n\n    move-result-object v0\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object v0\n\n    :catch_0\n    const-string v0, ""\n\n    return-object v0\n.end method\n\n.method public final ug(Lvideo/like/d0b;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0, p1}, Lvideo/like/hbs;->J(Lvideo/like/d0b;)V\n\n    return-void\n.end method\n\n.method public final v1(JLjava/lang/String;Lvideo/like/zua;[B)V\n    .locals 8\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    new-instance v7, Lvideo/like/xas;\n\n    move-object v0, v7\n\n    move-wide v1, p1\n\n    move-object v3, p3\n\n    move-object v4, p4\n\n    move-object v5, p0\n\n    move-object v6, p5\n\n    invoke-direct/range {v0 .. v6}, Lvideo/like/xas;-><init>(JLjava/lang/String;Lvideo/like/zua;Lvideo/like/cas;[B)V\n\n    iget-object p1, p0, Lvideo/like/cas;->v:Landroid/os/Handler;\n\n    invoke-virtual {p1, v7}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    return-void\n.end method\n\n.method public final v2(Ljava/lang/String;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/cas;->u:Lvideo/like/asa;\n\n    invoke-interface {v0, p1}, Lvideo/like/asa;->J1(Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final x7(Lvideo/like/oja;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Landroid/os/RemoteException;\n        }\n    .end annotation\n\n    invoke-static {}, Lvideo/like/io7;->w()Lvideo/like/io7;\n\n    move-result-object v0\n\n    invoke-virtual {v0, p1}, Lvideo/like/io7;->v(Lvideo/like/oja;)V\n\n    return-void\n.end method\n\n.method public final y2()V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/cas;->g:Lvideo/like/w1b;\n\n    if-eqz v0, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/w1b;->reset()V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final yf()Z\n    .locals 1\n\n    iget-boolean v0, p0, Lvideo/like/cas;->l:Z\n\n    return v0\n.end method\n\n.method public final z()Z\n    .locals 1\n\n    const/4 v0, 0x1\n\n    return v0\n.end method\n~~~\n\n## smali_classes3/video/like/pl3.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/pl3;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/vfa;\n\n\n# instance fields\n.field private x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n.field private final y:Lvideo/like/ul0;\n\n.field private z:Lvideo/like/hbs;\n\n\n# direct methods\n.method public constructor <init>(Landroid/content/Context;Lvideo/like/hbs;)V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput-object p2, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    new-instance p1, Lvideo/like/ul0;\n\n    invoke-direct {p1}, Lvideo/like/ul0;-><init>()V\n\n    iput-object p1, p0, Lvideo/like/pl3;->y:Lvideo/like/ul0;\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final A(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput p1, v0, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    return-void\n.end method\n\n.method public final B(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput p1, v0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    return-void\n.end method\n\n.method public final C(B)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-byte p1, v0, Lcom/yy/sdk/config/SDKUserData;->status:B\n\n    return-void\n.end method\n\n.method public final D([B)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method public final E([B)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iput-object p1, v1, Lcom/yy/sdk/config/SDKUserData;->visitorCookie:[B\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v0\n\n    invoke-static {v0}, Lsg/bigo/live/storage/x;->i(Z)V\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "ConfigWrapper.setVisitorCookie:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    if-nez p1, :cond_0\n\n    const-string p1, "null"\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {p1}, Lm/x/common/utils/Utils;->Z([B)Ljava/lang/String;\n\n    move-result-object p1\n\n    :goto_0\n    const-string v1, "yysdk-cookie"\n\n    invoke-static {v0, p1, v1}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final F()V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    const/4 v1, 0x0\n\n    iput-boolean v1, v0, Lcom/yy/sdk/config/SDKUserData;->isVisitorServiceValid:Z\n\n    return-void\n.end method\n\n.method public final G(I)V\n    .locals 4\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "setVisitorUid: "\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "yysdk-app"\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {}, Lsg/bigo/live/storage/x;->z()Lsg/bigo/live/uid/Uid;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v1}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v2\n\n    iput p1, v2, Lcom/yy/sdk/config/SDKUserData;->visitorUid:I\n\n    invoke-static {p1}, Lsg/bigo/live/storage/x;->e(I)V\n\n    sget-object v2, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;\n\n    const-string v3, "pref_config_wrapper"\n\n    invoke-virtual {v2, v3}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object v2\n\n    invoke-interface {v2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;\n\n    move-result-object v2\n\n    const-string v3, "pref_key_uid"\n\n    invoke-interface {v2, v3, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;\n\n    move-result-object v2\n\n    invoke-interface {v2}, Landroid/content/SharedPreferences$Editor;->apply()V\n\n    invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;\n\n    move-result-object v2\n\n    invoke-virtual {v2, p1}, Lsg/bigo/titan/w;->m(I)V\n\n    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;\n\n    move-result-object p1\n\n    invoke-virtual {v1, v0, p1}, Lvideo/like/hbs;->B(Lsg/bigo/live/uid/Uid;Lsg/bigo/live/uid/Uid;)V\n\n    return-void\n.end method\n\n.method public final H()I\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->D()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final I(JLandroid/util/Pair;)V\n    .locals 4\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(J",\n            "Landroid/util/Pair<",\n            "Ljava/lang/Byte;",\n            "Lvideo/like/o2g;",\n            ">;)V"\n        }\n    .end annotation\n\n    const-wide/16 v0, 0x0\n\n    const/4 v2, 0x0\n\n    cmp-long v3, p1, v0\n\n    if-eqz v3, :cond_1\n\n    new-array p1, v2, [B\n\n    if-eqz p3, :cond_0\n\n    iget-object p2, p3, Landroid/util/Pair;->first:Ljava/lang/Object;\n\n    check-cast p2, Ljava/lang/Byte;\n\n    invoke-virtual {p2}, Ljava/lang/Byte;->byteValue()B\n\n    move-result v2\n\n    iget-object p2, p3, Landroid/util/Pair;->second:Ljava/lang/Object;\n\n    check-cast p2, Lvideo/like/o2g;\n\n    if-eqz p2, :cond_0\n\n    invoke-interface {p2}, Lvideo/like/o2g;->size()I\n\n    move-result p1\n\n    invoke-static {p1}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;\n\n    move-result-object p1\n\n    sget-object p3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;\n\n    invoke-virtual {p1, p3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;\n\n    invoke-interface {p2, p1}, Lvideo/like/o2g;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;\n\n    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B\n\n    move-result-object p1\n\n    :cond_0\n    iget-object p2, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    const/4 p3, 0x1\n\n    invoke-virtual {p2, p3, v2, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->L(ZB[B)V\n\n    return-void\n\n    :cond_1\n    iget-object p1, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    new-array p2, v2, [B\n\n    invoke-virtual {p1, v2, v2, p2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->L(ZB[B)V\n\n    return-void\n.end method\n\n.method public final J()I\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->e0()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final a()Ljava/lang/String;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->getCountryCode()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final b()Lcom/yy/sdk/config/NetworkData;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->l()Lcom/yy/sdk/config/NetworkData;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final c()Z\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->p()Z\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final d()Z\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final e()Z\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iget-boolean v0, v0, Lcom/yy/sdk/config/SDKUserData;->isVisitorServiceValid:Z\n\n    return v0\n.end method\n\n.method public final f()Ljava/lang/String;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->name()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final g(II)V\n    .locals 2\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "onAccountChanged, prevUid: "\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v1, ", curUid: "\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "yysdk-app"\n\n    invoke-static {v1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0, p1, p2}, Lvideo/like/hbs;->A(II)V\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->v()V\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->f()V\n\n    sget-object p1, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;\n\n    const-string v1, "setting_save2srv_pref"\n\n    invoke-virtual {p1, v1}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object p1\n\n    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;\n\n    move-result-object p1\n\n    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;\n\n    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->e()V\n\n    invoke-static {}, Lsg/bigo/core/eventbus/z;->z()Lsg/bigo/core/eventbus/y;\n\n    move-result-object p1\n\n    check-cast p1, Lsg/bigo/core/eventbus/BroadcastBus;\n\n    const-string v0, "video.like.action.LOGIN_USER_CHANGED"\n\n    const/4 v1, 0x0\n\n    invoke-virtual {p1, v1, v0}, Lsg/bigo/core/eventbus/BroadcastBus;->x(Landroid/os/Bundle;Ljava/lang/String;)V\n\n    invoke-static {}, Lsg/bigo/titan/w;->e()Lsg/bigo/titan/w;\n\n    move-result-object p1\n\n    invoke-virtual {p1, p2}, Lsg/bigo/titan/w;->m(I)V\n\n    return-void\n.end method\n\n.method public final h()V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lcom/yy/sdk/config/SDKUserData;->save()V\n\n    return-void\n.end method\n\n.method public final i()I\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->t()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final j(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput p1, v0, Lcom/yy/sdk/config/SDKUserData;->appId:I\n\n    return-void\n.end method\n\n.method public final k(I)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput p1, v0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    return-void\n.end method\n\n.method public final l(IJ)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iput p1, v1, Lcom/yy/sdk/config/SDKUserData;->loginClientTS:I\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object p1\n\n    iput-wide p2, p1, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    return-void\n.end method\n\n.method public final m(JB)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->y:Lvideo/like/ul0;\n\n    invoke-virtual {v0, p1, p2, p3}, Lvideo/like/ul0;->x(JB)V\n\n    iget-object p3, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    if-eqz p3, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/ul0;->y()Landroid/util/Pair;\n\n    move-result-object p3\n\n    invoke-virtual {p0, p1, p2, p3}, Lvideo/like/pl3;->I(JLandroid/util/Pair;)V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final n(BIJ)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->y:Lvideo/like/ul0;\n\n    invoke-virtual {v0, p1, p2, p3, p4}, Lvideo/like/ul0;->w(BIJ)V\n\n    iget-object p1, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    if-eqz p1, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/ul0;->y()Landroid/util/Pair;\n\n    move-result-object p1\n\n    invoke-virtual {p0, p3, p4, p1}, Lvideo/like/pl3;->I(JLandroid/util/Pair;)V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final o(Ljava/lang/String;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    return-void\n.end method\n\n.method public final p(Ljava/lang/String;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lcom/yy/sdk/config/SDKUserData;->name:Ljava/lang/String;\n\n    return-void\n.end method\n\n.method public final q(Z)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0, p1}, Lvideo/like/hbs;->K(Z)V\n\n    return-void\n.end method\n\n.method public final r(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V\n    .locals 0\n\n    iput-object p1, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    return-void\n.end method\n\n.method public final s([B)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iput-object p1, v1, Lcom/yy/sdk/config/SDKUserData;->cookie:[B\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v0\n\n    invoke-static {v0}, Lsg/bigo/live/storage/x;->i(Z)V\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "ConfigWrapper.setCookie:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    if-nez p1, :cond_0\n\n    const-string p1, "null"\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {p1}, Lm/x/common/utils/Utils;->Z([B)Ljava/lang/String;\n\n    move-result-object p1\n\n    :goto_0\n    const-string v1, "yysdk-cookie"\n\n    invoke-static {v0, p1, v1}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final t(I)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput p1, v0, Lcom/yy/sdk/config/SDKUserData;->uid:I\n\n    invoke-static {p1}, Lsg/bigo/live/storage/x;->e(I)V\n\n    sget-object v0, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;\n\n    const-string v1, "pref_config_wrapper"\n\n    invoke-virtual {v0, v1}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;\n\n    move-result-object v0\n\n    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;\n\n    move-result-object v0\n\n    const-string v1, "pref_key_uid"\n\n    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;\n\n    move-result-object p1\n\n    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V\n\n    return-void\n.end method\n\n.method public final u()Lvideo/like/ul0;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->y:Lvideo/like/ul0;\n\n    return-object v0\n.end method\n\n.method public final v()Ljava/lang/String;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->A5()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final w()[B\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->J2()[B\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final x()I\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->F1()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final y()V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    return-void\n.end method\n\n.method public final z()J\n    .locals 6\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iget v1, v1, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    if-lez v1, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iget-wide v1, v1, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    const-wide/16 v3, 0x0\n\n    cmp-long v5, v1, v3\n\n    if-lez v5, :cond_0\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iget v1, v1, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    int-to-long v1, v1\n\n    const-wide/16 v3, 0x3e8\n\n    mul-long v1, v1, v3\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v3\n\n    add-long/2addr v3, v1\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iget-wide v0, v0, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    sub-long/2addr v3, v0\n\n    return-wide v3\n\n    :cond_0\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v0\n\n    return-wide v0\n.end method\n~~~\n\n## smali_classes40/com/yandex/mobile/ads/impl/jm0.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lcom/yandex/mobile/ads/impl/jm0;\n.super Ljava/lang/Object;\n\n\n# annotations\n.annotation system Ldalvik/annotation/Signature;\n    value = {\n        "<T:",\n        "Ljava/lang/Object;",\n        ">",\n        "Ljava/lang/Object;"\n    }\n.end annotation\n\n\n# instance fields\n.field private final a:Ljava/util/Queue;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "Ljava/util/Queue<",\n            "TT;>;"\n        }\n    .end annotation\n\n    .annotation build Lorg/jetbrains/annotations/NotNull;\n    .end annotation\n.end field\n\n\n# direct methods\n.method public constructor <init>(Ljava/util/Queue;)V\n    .locals 1\n    .param p1    # Ljava/util/Queue;\n        .annotation build Lorg/jetbrains/annotations/NotNull;\n        .end annotation\n    .end param\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Ljava/util/Queue<",\n            "TT;>;)V"\n        }\n    .end annotation\n\n    const-string v0, "queue"\n\n    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput-object p1, p0, Lcom/yandex/mobile/ads/impl/jm0;->a:Ljava/util/Queue;\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final a()I\n    .locals 1\n\n    iget-object v0, p0, Lcom/yandex/mobile/ads/impl/jm0;->a:Ljava/util/Queue;\n\n    invoke-interface {v0}, Ljava/util/Collection;->size()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final b()Ljava/lang/Object;\n    .locals 1\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "()TT;"\n        }\n    .end annotation\n\n    .annotation build Lorg/jetbrains/annotations/Nullable;\n    .end annotation\n\n    iget-object v0, p0, Lcom/yandex/mobile/ads/impl/jm0;->a:Ljava/util/Queue;\n\n    invoke-interface {v0}, Ljava/util/Queue;->poll()Ljava/lang/Object;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n~~~\n\n## smali_classes6/video/like/asa.smali\nConcrete e5b implementor: False\n~~~smali\n.class public interface abstract Lvideo/like/asa;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/e5b;\n\n\n# annotations\n.annotation system Ldalvik/annotation/MemberClasses;\n    value = {\n        Lvideo/like/asa$z;\n    }\n.end annotation\n\n\n# virtual methods\n.method public abstract D0(Z)V\n.end method\n\n.method public abstract E(Z)V\n.end method\n\n.method public abstract F()I\n.end method\n\n.method public abstract I1(Z)V\n.end method\n\n.method public abstract J1(Ljava/lang/String;)V\n.end method\n\n.method public abstract K1()I\n.end method\n\n.method public abstract L1(Lvideo/like/a43;)V\n.end method\n\n.method public abstract M1()Ljava/util/Map;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "()",\n            "Ljava/util/Map<",\n            "Ljava/lang/String;",\n            "Ljava/lang/String;",\n            ">;"\n        }\n    .end annotation\n.end method\n\n.method public abstract N1([I)V\n.end method\n\n.method public abstract O1([I[I)V\n.end method\n\n.method public abstract P1()Z\n.end method\n\n.method public abstract Q1(Lvideo/like/y4o;)V\n.end method\n\n.method public abstract R1(Lvideo/like/qmm;)Z\n.end method\n\n.method public abstract S1(I)V\n.end method\n\n.method public abstract T1(Lvideo/like/fda;)V\n.end method\n\n.method public abstract U1(Lvideo/like/cas;)V\n.end method\n\n.method public abstract V1(Lvideo/like/k5e;)V\n.end method\n\n.method public abstract W0()J\n.end method\n\n.method public abstract W1(Z)V\n.end method\n\n.method public abstract X1(Lvideo/like/dsa;)V\n.end method\n\n.method public abstract Y1([I)V\n.end method\n\n.method public abstract Z1(Ljava/lang/String;Lvideo/like/fda;)V\n.end method\n\n.method public abstract a2(I)V\n.end method\n\n.method public abstract b2(Lvideo/like/dsa;)V\n.end method\n\n.method public abstract c2(Lvideo/like/t2i;)V\n.end method\n\n.method public abstract d2()Ljava/net/InetSocketAddress;\n.end method\n\n.method public abstract disconnect()V\n.end method\n\n.method public abstract f1()I\n.end method\n\n.method public abstract r1([I)V\n.end method\n\n.method public abstract u()I\n.end method\n\n.method public abstract w1()J\n.end method\n\n.method public abstract x0()J\n.end method\n~~~\n\n## smali_classes6/video/like/p1l.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/p1l;\n.super Ljava/lang/Object;\n\n\n# static fields\n.field private static final v:I\n\n.field private static volatile w:I = 0x3\n\n.field private static volatile x:I\n\n.field private static volatile y:I\n\n.field private static volatile z:I\n\n\n# direct methods\n.method static constructor <clinit>()V\n    .locals 3\n\n    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;\n\n    const-wide/16 v1, 0x5\n\n    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J\n\n    move-result-wide v0\n\n    long-to-int v1, v0\n\n    sput v1, Lvideo/like/p1l;->v:I\n\n    return-void\n.end method\n\n.method public constructor <init>()V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    return-void\n.end method\n\n.method public static u(Ljava/util/Map;)V\n    .locals 4\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Ljava/util/Map<",\n            "Ljava/lang/String;",\n            "Ljava/lang/Integer;",\n            ">;)V"\n        }\n    .end annotation\n\n    const/4 v0, 0x0\n\n    sput v0, Lvideo/like/p1l;->z:I\n\n    sput v0, Lvideo/like/p1l;->y:I\n\n    sput v0, Lvideo/like/p1l;->x:I\n\n    if-eqz p0, :cond_7\n\n    :try_start_0\n    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z\n\n    move-result v1\n\n    if-nez v1, :cond_7\n\n    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;\n\n    move-result-object p0\n\n    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;\n\n    move-result-object p0\n\n    :cond_0\n    :goto_0\n    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v1\n\n    if-eqz v1, :cond_7\n\n    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/util/Map$Entry;\n\n    const-string v2, "2G"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_2\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    if-eqz v1, :cond_1\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    goto :goto_1\n\n    :cond_1\n    const/4 v1, 0x0\n\n    :goto_1\n    sput v1, Lvideo/like/p1l;->z:I\n\n    goto :goto_0\n\n    :cond_2\n    const-string v2, "3G"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_4\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    if-eqz v1, :cond_3\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    goto :goto_2\n\n    :cond_3\n    const/4 v1, 0x0\n\n    :goto_2\n    sput v1, Lvideo/like/p1l;->y:I\n\n    goto :goto_0\n\n    :cond_4\n    const-string v2, "4G"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_5\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    goto :goto_0\n\n    :cond_5\n    const-string v2, "WIFI"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_0\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    if-eqz v1, :cond_6\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    goto :goto_3\n\n    :cond_6\n    const/4 v1, 0x0\n\n    :goto_3\n    sput v1, Lvideo/like/p1l;->x:I\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    :cond_7\n    return-void\n.end method\n\n.method public static v(I)V\n    .locals 0\n\n    sput p0, Lvideo/like/p1l;->w:I\n\n    return-void\n.end method\n\n.method public static w(Z)I\n    .locals 1\n\n    invoke-static {}, Lvideo/like/p1l;->z()I\n\n    move-result v0\n\n    if-lez v0, :cond_0\n\n    return v0\n\n    :cond_0\n    if-eqz p0, :cond_1\n\n    const/16 p0, 0x4e20\n\n    return p0\n\n    :cond_1\n    const/16 p0, 0x7530\n\n    return p0\n.end method\n\n.method public static x(Z)I\n    .locals 1\n\n    invoke-static {}, Lvideo/like/p1l;->z()I\n\n    move-result v0\n\n    if-lez v0, :cond_0\n\n    const/4 p0, 0x2\n\n    return p0\n\n    :cond_0\n    if-eqz p0, :cond_1\n\n    const/4 p0, 0x5\n\n    return p0\n\n    :cond_1\n    const/4 p0, 0x6\n\n    return p0\n.end method\n\n.method public static y(Lvideo/like/k5b;)Lvideo/like/n1l$z;\n    .locals 3\n    .annotation build Landroidx/annotation/NonNull;\n    .end annotation\n\n    invoke-interface {p0}, Lvideo/like/k5b;->uri()I\n\n    move-result p0\n\n    const v0, 0x17771d\n\n    const/4 v1, 0x0\n\n    if-eq p0, v0, :cond_1\n\n    const v0, 0xc3d1d\n\n    if-ne p0, v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    const/4 p0, 0x0\n\n    goto :goto_1\n\n    :cond_1\n    :goto_0\n    const/4 p0, 0x1\n\n    :goto_1\n    new-instance v0, Lvideo/like/n1l$z;\n\n    invoke-direct {v0}, Lvideo/like/n1l$z;-><init>()V\n\n    invoke-virtual {v0, v1}, Lvideo/like/n1l$z;->v(I)V\n\n    invoke-static {v1}, Lvideo/like/bds;->z(Z)I\n\n    move-result v2\n\n    invoke-virtual {v0, v2}, Lvideo/like/n1l$z;->e(I)V\n\n    const/4 v2, 0x2\n\n    invoke-virtual {v0, v2}, Lvideo/like/n1l$z;->d(I)V\n\n    invoke-virtual {v0, v1}, Lvideo/like/n1l$z;->w(Z)V\n\n    invoke-virtual {v0, p0}, Lvideo/like/n1l$z;->c(Z)V\n\n    sget p0, Lvideo/like/n1l;->j:I\n\n    const/4 p0, -0x1\n\n    invoke-virtual {v0, p0}, Lvideo/like/n1l$z;->f(B)V\n\n    invoke-virtual {v0, v1}, Lvideo/like/n1l$z;->b(Z)V\n\n    return-object v0\n.end method\n\n.method private static z()I\n    .locals 3\n\n    sget v0, Lvideo/like/p1l;->w:I\n\n    const/4 v1, 0x2\n\n    const/4 v2, 0x0\n\n    if-ne v0, v1, :cond_1\n\n    sget v0, Lvideo/like/p1l;->z:I\n\n    if-lez v0, :cond_0\n\n    sget v2, Lvideo/like/p1l;->z:I\n\n    :cond_0\n    sget v0, Lvideo/like/p1l;->v:I\n\n    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I\n\n    move-result v0\n\n    return v0\n\n    :cond_1\n    sget v0, Lvideo/like/p1l;->w:I\n\n    const/4 v1, 0x3\n\n    if-ne v0, v1, :cond_3\n\n    sget v0, Lvideo/like/p1l;->y:I\n\n    if-lez v0, :cond_2\n\n    sget v2, Lvideo/like/p1l;->y:I\n\n    :cond_2\n    sget v0, Lvideo/like/p1l;->v:I\n\n    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I\n\n    move-result v0\n\n    return v0\n\n    :cond_3\n    sget v0, Lvideo/like/p1l;->x:I\n\n    if-lez v0, :cond_4\n\n    sget v2, Lvideo/like/p1l;->x:I\n\n    :cond_4\n    sget v0, Lvideo/like/p1l;->v:I\n\n    invoke-static {v0, v2}, Ljava/lang/Math;->min(II)I\n\n    move-result v0\n\n    return v0\n.end method\n~~~\n\n## smali_classes6/video/like/n1l.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/n1l;\n.super Ljava/lang/Object;\n\n\n# annotations\n.annotation system Ldalvik/annotation/MemberClasses;\n    value = {\n        Lvideo/like/n1l$z;\n    }\n.end annotation\n\n\n# static fields\n.field private static i:Z\n\n.field public static volatile j:I\n\n.field private static k:Ljava/util/HashSet;\n\n\n# instance fields\n.field public final a:Z\n\n.field public final b:I\n\n.field public final c:Z\n\n.field public final d:Z\n\n.field public final e:Z\n\n.field public final f:Ljava/lang/String;\n\n.field public final g:I\n\n.field public final h:Ljava/util/HashMap;\n\n.field public final u:B\n\n.field public final v:Z\n\n.field public final w:Z\n\n.field public final x:I\n\n.field public final y:I\n\n.field public final z:I\n\n\n# direct methods\n.method static constructor <clinit>()V\n    .locals 1\n\n    new-instance v0, Ljava/util/HashSet;\n\n    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V\n\n    sput-object v0, Lvideo/like/n1l;->k:Ljava/util/HashSet;\n\n    return-void\n.end method\n\n.method private constructor <init>()V\n    .locals 0\n\n    const/4 p0, 0x0\n\n    throw p0\n.end method\n\n.method constructor <init>(IIIZZBZIZZZLjava/lang/String;Ljava/util/HashMap;I)V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput p1, p0, Lvideo/like/n1l;->z:I\n\n    iput p2, p0, Lvideo/like/n1l;->y:I\n\n    iput p3, p0, Lvideo/like/n1l;->x:I\n\n    iput-boolean p4, p0, Lvideo/like/n1l;->w:Z\n\n    iput-boolean p5, p0, Lvideo/like/n1l;->v:Z\n\n    iput-byte p6, p0, Lvideo/like/n1l;->u:B\n\n    iput-boolean p7, p0, Lvideo/like/n1l;->a:Z\n\n    iput p8, p0, Lvideo/like/n1l;->b:I\n\n    iput-boolean p9, p0, Lvideo/like/n1l;->c:Z\n\n    iput-boolean p10, p0, Lvideo/like/n1l;->d:Z\n\n    iput-object p12, p0, Lvideo/like/n1l;->f:Ljava/lang/String;\n\n    iput-object p13, p0, Lvideo/like/n1l;->h:Ljava/util/HashMap;\n\n    iput-boolean p11, p0, Lvideo/like/n1l;->e:Z\n\n    iput p14, p0, Lvideo/like/n1l;->g:I\n\n    return-void\n.end method\n\n.method public static v(Ljava/lang/String;)V\n    .locals 6\n\n    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    const-class v0, Lvideo/like/n1l;\n\n    monitor-enter v0\n\n    :try_start_0\n    sget-object p0, Lvideo/like/n1l;->k:Ljava/util/HashSet;\n\n    invoke-virtual {p0}, Ljava/util/HashSet;->clear()V\n\n    monitor-exit v0\n\n    return-void\n\n    :catchall_0\n    move-exception p0\n\n    monitor-exit v0\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    throw p0\n\n    :cond_0\n    new-instance v0, Ljava/util/HashSet;\n\n    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V\n\n    const-string v1, ","\n\n    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;\n\n    move-result-object v1\n\n    array-length v2, v1\n\n    const/4 v3, 0x0\n\n    :goto_0\n    if-ge v3, v2, :cond_1\n\n    aget-object v4, v1, v3\n\n    :try_start_1\n    invoke-virtual {v4}, Ljava/lang/String;->trim()Ljava/lang/String;\n\n    move-result-object v4\n\n    invoke-static {v4}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I\n\n    move-result v4\n\n    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v4\n\n    invoke-virtual {v0, v4}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z\n    :try_end_1\n    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0\n\n    goto :goto_1\n\n    :catch_0\n    const-string v4, "yysdk-net"\n\n    const-string v5, "setTraceUri error "\n\n    invoke-virtual {v5, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v5\n\n    invoke-static {v4, v5}, Lvideo/like/hrp;->d(Ljava/lang/String;Ljava/lang/String;)I\n\n    :goto_1\n    add-int/lit8 v3, v3, 0x1\n\n    goto :goto_0\n\n    :cond_1\n    const-class p0, Lvideo/like/n1l;\n\n    monitor-enter p0\n\n    :try_start_2\n    sput-object v0, Lvideo/like/n1l;->k:Ljava/util/HashSet;\n\n    monitor-exit p0\n\n    return-void\n\n    :catchall_1\n    move-exception v0\n\n    monitor-exit p0\n    :try_end_2\n    .catchall {:try_start_2 .. :try_end_2} :catchall_1\n\n    throw v0\n.end method\n\n.method public static w(Z)V\n    .locals 0\n\n    sput-boolean p0, Lvideo/like/n1l;->i:Z\n\n    return-void\n.end method\n\n.method public static x(I)Z\n    .locals 2\n\n    const-class v0, Lvideo/like/n1l;\n\n    monitor-enter v0\n\n    :try_start_0\n    sget-object v1, Lvideo/like/n1l;->k:Ljava/util/HashSet;\n\n    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object p0\n\n    invoke-virtual {v1, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z\n\n    move-result p0\n\n    monitor-exit v0\n\n    return p0\n\n    :catchall_0\n    move-exception p0\n\n    monitor-exit v0\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    throw p0\n.end method\n\n.method public static y()Z\n    .locals 2\n\n    sget-boolean v0, Lvideo/like/n1l;->i:Z\n\n    if-eqz v0, :cond_0\n\n    sget v0, Lvideo/like/n1l;->j:I\n\n    const v1, 0x5dde4aad\n\n    if-lt v0, v1, :cond_0\n\n    const/4 v0, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v0, 0x0\n\n    :goto_0\n    return v0\n.end method\n\n\n# virtual methods\n.method public final z()Z\n    .locals 2\n\n    iget-byte v0, p0, Lvideo/like/n1l;->u:B\n\n    const/4 v1, 0x2\n\n    if-ne v0, v1, :cond_0\n\n    const/4 v0, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v0, 0x0\n\n    :goto_0\n    return v0\n.end method\n~~~\n\n## smali_classes6/video/like/t4m.smali\nConcrete e5b implementor: False\n~~~smali\n.class public abstract Lvideo/like/t4m;\n.super Lvideo/like/u2l;\n\n\n# annotations\n.annotation system Ldalvik/annotation/Signature;\n    value = {\n        "<E::",\n        "Lvideo/like/k5b;",\n        ">",\n        "Lvideo/like/u2l<",\n        "TE;>;"\n    }\n.end annotation\n\n\n# static fields\n.field public static ERR_LINKD_NOT_SUPPORT:I = 0x2\n\n.field public static ERR_SERVICE_DISCONNECT:I = 0x1\n\n.field public static ERR_UNCOMPRESS_ERROR:I = 0x3\n\n.field public static ERR_UNKNOWN:I = 0x0\n\n.field public static ERR_ZSTD_UNCOMPRESS_ERROR:I = 0x4\n\n.field private static final TAG:Ljava/lang/String; = "RequestCallback"\n\n\n# instance fields\n.field public timePoints:Ljava/util/List;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "Ljava/util/List<",\n            "Landroid/util/Pair<",\n            "Ljava/lang/String;",\n            "Ljava/lang/Long;",\n            ">;>;"\n        }\n    .end annotation\n.end field\n\n\n# direct methods\n.method public constructor <init>()V\n    .locals 1\n\n    invoke-direct {p0}, Lvideo/like/u2l;-><init>()V\n\n    new-instance v0, Ljava/util/ArrayList;\n\n    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V\n\n    iput-object v0, p0, Lvideo/like/t4m;->timePoints:Ljava/util/List;\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public getTimePoints()Ljava/lang/String;\n    .locals 9\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const/16 v1, 0x80\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V\n\n    iget-object v1, p0, Lvideo/like/t4m;->timePoints:Ljava/util/List;\n\n    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;\n\n    move-result-object v1\n\n    const-wide/16 v2, 0x0\n\n    move-wide v4, v2\n\n    :goto_0\n    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v6\n\n    if-eqz v6, :cond_2\n\n    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v6\n\n    check-cast v6, Landroid/util/Pair;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->length()I\n\n    move-result v7\n\n    if-lez v7, :cond_0\n\n    const-string v7, ", "\n\n    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    :cond_0\n    iget-object v7, v6, Landroid/util/Pair;->first:Ljava/lang/Object;\n\n    check-cast v7, Ljava/lang/String;\n\n    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v7, ":"\n\n    invoke-virtual {v0, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    cmp-long v7, v4, v2\n\n    if-nez v7, :cond_1\n\n    move-wide v7, v2\n\n    goto :goto_1\n\n    :cond_1\n    iget-object v7, v6, Landroid/util/Pair;->second:Ljava/lang/Object;\n\n    check-cast v7, Ljava/lang/Long;\n\n    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J\n\n    move-result-wide v7\n\n    sub-long/2addr v7, v4\n\n    :goto_1\n    invoke-virtual {v0, v7, v8}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    iget-object v4, v6, Landroid/util/Pair;->second:Ljava/lang/Object;\n\n    check-cast v4, Ljava/lang/Long;\n\n    invoke-virtual {v4}, Ljava/lang/Long;->longValue()J\n\n    move-result-wide v4\n\n    goto :goto_0\n\n    :cond_2\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public markTimePoint(Ljava/lang/String;)V\n    .locals 2\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v0\n\n    invoke-virtual {p0, p1, v0, v1}, Lvideo/like/t4m;->markTimePoint(Ljava/lang/String;J)V\n\n    return-void\n.end method\n\n.method public markTimePoint(Ljava/lang/String;J)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/t4m;->timePoints:Ljava/util/List;\n\n    new-instance v1, Landroid/util/Pair;\n\n    invoke-static {p2, p3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;\n\n    move-result-object p2\n\n    invoke-direct {v1, p1, p2}, Landroid/util/Pair;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V\n\n    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z\n\n    return-void\n.end method\n\n.method public needRawResponse()Z\n    .locals 1\n\n    const/4 v0, 0x0\n\n    return v0\n.end method\n\n.method public onError(I)V\n    .locals 0\n\n    invoke-virtual {p0}, Lvideo/like/u2l;->getResUri()I\n\n    return-void\n.end method\n\n.method public onPartialResponse(BLjava/nio/ByteBuffer;IZ)V\n    .locals 0\n\n    return-void\n.end method\n\n.method public onRemoveSend(Z)V\n    .locals 0\n\n    if-eqz p1, :cond_0\n\n    invoke-virtual {p0}, Lvideo/like/u2l;->getResClzName()Ljava/lang/String;\n\n    invoke-virtual {p0}, Lvideo/like/t4m;->onTimeout()V\n\n    :cond_0\n    return-void\n.end method\n\n.method public onResponse(Ljava/nio/ByteBuffer;ZIILjava/lang/String;)V\n    .locals 0\n\n    return-void\n.end method\n\n.method public abstract onResponse(Lvideo/like/k5b;)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(TE;)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract onTimeout()V\n.end method\n~~~\n\n## smali_classes6/video/like/k5b.smali\nConcrete e5b implementor: False\n~~~smali\n.class public interface abstract Lvideo/like/k5b;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/o2g;\n\n\n# virtual methods\n.method public abstract seq()I\n.end method\n\n.method public abstract setSeq(I)V\n.end method\n\n.method public abstract uri()I\n.end method\n~~~\n\n## smali_classes6/video/like/ira.smali\nConcrete e5b implementor: False\n~~~smali\n.class public interface abstract Lvideo/like/ira;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/e5b;\n\n\n# virtual methods\n.method public abstract B()Ljava/util/Map;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "()",\n            "Ljava/util/Map<",\n            "Ljava/lang/String;",\n            "Ljava/lang/String;",\n            ">;"\n        }\n    .end annotation\n.end method\n\n.method public abstract C()S\n.end method\n\n.method public abstract D(Ljava/lang/String;Ljava/lang/String;Lvideo/like/fda;)Z\n.end method\n\n.method public abstract G(SLjava/util/ArrayList;)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(S",\n            "Ljava/util/ArrayList<",\n            "Ljava/net/InetSocketAddress;",\n            ">;)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract I(Ljava/lang/String;Ljava/lang/String;JLvideo/like/fda;)Z\n.end method\n\n.method public abstract K(Ljava/lang/String;Ljava/lang/String;J[B[B[BBIBILjava/util/HashMap;Lvideo/like/fda;)V\n.end method\n\n.method public abstract L(Ljava/lang/String;JLvideo/like/fda;)Z\n.end method\n\n.method public abstract M(Ljava/lang/String;JBZZIZILjava/util/HashMap;Lvideo/like/fda;)Z\n.end method\n\n.method public abstract O()I\n.end method\n\n.method public abstract Q(Ljava/lang/String;I[BBLvideo/like/fda;)Z\n.end method\n\n.method public abstract R(Ljava/lang/String;Ljava/lang/String;IJZLvideo/like/fda;)Z\n.end method\n\n.method public abstract S(Ljava/lang/String;Lvideo/like/fda;)Z\n.end method\n\n.method public abstract T(Ljava/lang/String;JLvideo/like/fda;)Z\n.end method\n\n.method public abstract U()V\n.end method\n\n.method public abstract V(Ljava/lang/String;JIZBILjava/lang/String;BILvideo/like/fda;)Z\n.end method\n\n.method public abstract W(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;SIILjava/util/HashMap;Lvideo/like/fda;)Z\n.end method\n\n.method public abstract X(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;BSLvideo/like/fda;)Z\n.end method\n\n.method public abstract Y(Ljava/lang/String;Lvideo/like/fda;Ljava/lang/String;I)Z\n.end method\n\n.method public abstract Z(Ljava/lang/String;J[BLjava/lang/String;ILvideo/like/fda;)Z\n.end method\n\n.method public abstract a(Ljava/lang/String;ILjava/lang/String;BLvideo/like/fda;)Z\n.end method\n\n.method public abstract a0()Z\n.end method\n\n.method public abstract b(SLjava/util/ArrayList;)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(S",\n            "Ljava/util/ArrayList<",\n            "Ljava/lang/String;",\n            ">;)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract c0(Ljava/lang/String;IILjava/lang/String;Lvideo/like/fda;)Z\n.end method\n\n.method public abstract d(Z)V\n.end method\n\n.method public abstract disconnect()V\n.end method\n\n.method public abstract getHardCodeProxyConfig(Ljava/lang/String;)[I\n.end method\n\n.method public abstract h(Ljava/lang/String;I[BBILvideo/like/q9s;)Z\n.end method\n\n.method public abstract i(Ljava/lang/String;Ljava/lang/String;Lvideo/like/o9s;)Z\n.end method\n\n.method public abstract j()S\n.end method\n\n.method public abstract k(Lvideo/like/kh1;)Z\n.end method\n\n.method public abstract n()V\n.end method\n\n.method public abstract o(Ljava/lang/String;JLvideo/like/fda;)Z\n.end method\n\n.method public abstract p(Ljava/lang/String;Ljava/lang/String;J[BLvideo/like/fda;)Z\n.end method\n\n.method public abstract q(Ljava/lang/String;Lvideo/like/fda;)Z\n.end method\n\n.method public abstract r(Ljava/lang/String;JZLjava/lang/String;[Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;IBILvideo/like/fda;)Z\n.end method\n\n.method public abstract s(Ljava/lang/String;J[BZBSIBILvideo/like/p9s;)Z\n.end method\n\n.method public abstract saveBackupLbsAddress(SLjava/util/LinkedHashMap;)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(S",\n            "Ljava/util/LinkedHashMap<",\n            "Ljava/lang/Integer;",\n            "Ljava/lang/Short;",\n            ">;)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract saveDefaultLbsAddress(SLjava/util/LinkedHashMap;)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(S",\n            "Ljava/util/LinkedHashMap<",\n            "Ljava/lang/Integer;",\n            "Ljava/lang/Short;",\n            ">;)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract saveHardCodeProxyFromLbs(Ljava/lang/String;SLjava/util/LinkedHashMap;SII)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Ljava/lang/String;",\n            "S",\n            "Ljava/util/LinkedHashMap<",\n            "Ljava/lang/Integer;",\n            "Ljava/lang/Short;",\n            ">;SII)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract t()B\n.end method\n\n.method public abstract v(Ljava/util/ArrayList;)V\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Ljava/util/ArrayList<",\n            "Ljava/net/InetSocketAddress;",\n            ">;)V"\n        }\n    .end annotation\n.end method\n\n.method public abstract y(Ljava/lang/String;Ljava/lang/String;Lvideo/like/fda;)Z\n.end method\n~~~\n\n## smali_classes6/video/like/o2g.smali\nConcrete e5b implementor: False\n~~~smali\n.class public interface abstract Lvideo/like/o2g;\n.super Ljava/lang/Object;\n\n\n# virtual methods\n.method public abstract marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;\n.end method\n\n.method public abstract size()I\n.end method\n\n.method public abstract unmarshall(Ljava/nio/ByteBuffer;)V\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Lsg/bigo/svcapi/proto/InvalidProtocolData;\n        }\n    .end annotation\n.end method\n~~~\n\n## smali_classes6/video/like/bds.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/bds;\n.super Ljava/lang/Object;\n\n\n# static fields\n.field private static v:I\n\n.field private static w:I\n\n.field private static x:I\n\n.field private static y:I\n\n.field private static final z:I\n\n\n# direct methods\n.method static constructor <clinit>()V\n    .locals 3\n\n    sget-object v0, Ljava/util/concurrent/TimeUnit;->MINUTES:Ljava/util/concurrent/TimeUnit;\n\n    const-wide/16 v1, 0x5\n\n    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J\n\n    move-result-wide v0\n\n    long-to-int v1, v0\n\n    sput v1, Lvideo/like/bds;->z:I\n\n    const/4 v0, 0x0\n\n    sput v0, Lvideo/like/bds;->y:I\n\n    sput v0, Lvideo/like/bds;->x:I\n\n    sput v0, Lvideo/like/bds;->w:I\n\n    const/4 v0, 0x3\n\n    sput v0, Lvideo/like/bds;->v:I\n\n    return-void\n.end method\n\n.method public static v(Ljava/util/Map;)V\n    .locals 4\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Ljava/util/Map<",\n            "Ljava/lang/String;",\n            "Ljava/lang/Integer;",\n            ">;)V"\n        }\n    .end annotation\n\n    invoke-static {p0}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;\n\n    const/4 v0, 0x0\n\n    sput v0, Lvideo/like/bds;->y:I\n\n    sput v0, Lvideo/like/bds;->x:I\n\n    sput v0, Lvideo/like/bds;->w:I\n\n    if-eqz p0, :cond_7\n\n    :try_start_0\n    invoke-interface {p0}, Ljava/util/Map;->isEmpty()Z\n\n    move-result v1\n\n    if-nez v1, :cond_7\n\n    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;\n\n    move-result-object p0\n\n    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;\n\n    move-result-object p0\n\n    :cond_0\n    :goto_0\n    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v1\n\n    if-eqz v1, :cond_7\n\n    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/util/Map$Entry;\n\n    const-string v2, "2G"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_2\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_1\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    goto :goto_1\n\n    :cond_1\n    const/4 v1, 0x0\n\n    :goto_1\n    sput v1, Lvideo/like/bds;->y:I\n\n    goto :goto_0\n\n    :cond_2\n    const-string v2, "3G"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_4\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_3\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    goto :goto_2\n\n    :cond_3\n    const/4 v1, 0x0\n\n    :goto_2\n    sput v1, Lvideo/like/bds;->x:I\n\n    goto :goto_0\n\n    :cond_4\n    const-string v2, "4G"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_5\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_0\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    goto :goto_0\n\n    :cond_5\n    const-string v2, "WIFI"\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_0\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/lang/Integer;\n\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_6\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    goto :goto_3\n\n    :cond_6\n    const/4 v1, 0x0\n\n    :goto_3\n    sput v1, Lvideo/like/bds;->w:I\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto/16 :goto_0\n\n    :catch_0\n    :cond_7\n    return-void\n.end method\n\n.method public static w(I)V\n    .locals 0\n\n    sput p0, Lvideo/like/bds;->v:I\n\n    return-void\n.end method\n\n.method public static x()I\n    .locals 2\n\n    sget v0, Lvideo/like/bds;->v:I\n\n    const/4 v1, 0x2\n\n    if-ne v0, v1, :cond_0\n\n    const/16 v0, 0x4e20\n\n    return v0\n\n    :cond_0\n    const/4 v1, 0x3\n\n    if-ne v0, v1, :cond_1\n\n    const/16 v0, 0x3a98\n\n    return v0\n\n    :cond_1\n    const/16 v0, 0x2710\n\n    return v0\n.end method\n\n.method public static y()I\n    .locals 2\n\n    sget v0, Lvideo/like/bds;->v:I\n\n    const/4 v1, 0x2\n\n    if-ne v0, v1, :cond_0\n\n    const/16 v0, 0x61a8\n\n    return v0\n\n    :cond_0\n    const/4 v1, 0x3\n\n    if-ne v0, v1, :cond_1\n\n    const/16 v0, 0x4e20\n\n    return v0\n\n    :cond_1\n    const/16 v0, 0x1f40\n\n    return v0\n.end method\n\n.method public static z(Z)I\n    .locals 2\n\n    if-eqz p0, :cond_0\n\n    invoke-static {}, Lvideo/like/bds;->x()I\n\n    move-result p0\n\n    return p0\n\n    :cond_0\n    sget p0, Lvideo/like/bds;->v:I\n\n    const/4 v0, 0x2\n\n    sget v1, Lvideo/like/bds;->z:I\n\n    if-ne p0, v0, :cond_2\n\n    sget p0, Lvideo/like/bds;->y:I\n\n    if-lez p0, :cond_1\n\n    goto :goto_0\n\n    :cond_1\n    const/16 p0, 0x4e20\n\n    :goto_0\n    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I\n\n    move-result p0\n\n    return p0\n\n    :cond_2\n    const/4 v0, 0x3\n\n    if-ne p0, v0, :cond_4\n\n    sget p0, Lvideo/like/bds;->x:I\n\n    if-lez p0, :cond_3\n\n    goto :goto_1\n\n    :cond_3\n    const/16 p0, 0x3a98\n\n    :goto_1\n    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I\n\n    move-result p0\n\n    return p0\n\n    :cond_4\n    sget p0, Lvideo/like/bds;->w:I\n\n    if-lez p0, :cond_5\n\n    goto :goto_2\n\n    :cond_5\n    const/16 p0, 0x2710\n\n    :goto_2\n    invoke-static {v1, p0}, Ljava/lang/Math;->min(II)I\n\n    move-result p0\n\n    return p0\n.end method\n~~~\n\n## smali_classes6/video/like/h1l.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/h1l;\n.super Ljava/lang/Object;\n\n\n# direct methods\n.method public constructor <init>()V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    return-void\n.end method\n\n.method public static a(Ljava/nio/ByteBuffer;Ljava/util/Map;Ljava/lang/Class;)Ljava/nio/ByteBuffer;\n    .locals 3\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<K:",\n            "Ljava/lang/Object;",\n            "T:",\n            "Ljava/lang/Object;",\n            ">(",\n            "Ljava/nio/ByteBuffer;",\n            "Ljava/util/Map<",\n            "TK;TT;>;",\n            "Ljava/lang/Class<",\n            "TT;>;)",\n            "Ljava/nio/ByteBuffer;"\n        }\n    .end annotation\n\n    if-eqz p1, :cond_e\n\n    invoke-interface {p1}, Ljava/util/Map;->size()I\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    goto/16 :goto_2\n\n    :cond_0\n    invoke-interface {p1}, Ljava/util/Map;->size()I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;\n\n    move-result-object p1\n\n    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;\n\n    move-result-object p1\n\n    :goto_0\n    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_f\n\n    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/util/Map$Entry;\n\n    invoke-interface {v0}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v1\n\n    instance-of v2, v1, Ljava/lang/Short;\n\n    if-eqz v2, :cond_1\n\n    check-cast v1, Ljava/lang/Short;\n\n    invoke-virtual {v1}, Ljava/lang/Short;->shortValue()S\n\n    move-result v1\n\n    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    goto :goto_1\n\n    :cond_1\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_2\n\n    check-cast v1, Ljava/lang/Integer;\n\n    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I\n\n    move-result v1\n\n    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    goto :goto_1\n\n    :cond_2\n    instance-of v2, v1, Ljava/lang/Byte;\n\n    if-eqz v2, :cond_3\n\n    check-cast v1, Ljava/lang/Byte;\n\n    invoke-virtual {v1}, Ljava/lang/Byte;->byteValue()B\n\n    move-result v1\n\n    invoke-virtual {p0, v1}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;\n\n    goto :goto_1\n\n    :cond_3\n    instance-of v2, v1, Ljava/lang/Long;\n\n    if-eqz v2, :cond_4\n\n    check-cast v1, Ljava/lang/Long;\n\n    invoke-virtual {v1}, Ljava/lang/Long;->longValue()J\n\n    move-result-wide v1\n\n    invoke-virtual {p0, v1, v2}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;\n\n    goto :goto_1\n\n    :cond_4\n    instance-of v2, v1, Ljava/lang/String;\n\n    if-eqz v2, :cond_5\n\n    check-cast v1, Ljava/lang/String;\n\n    invoke-static {v1, p0}, Lvideo/like/h1l;->b(Ljava/lang/String;Ljava/nio/ByteBuffer;)V\n\n    goto :goto_1\n\n    :cond_5\n    instance-of v2, v1, [B\n\n    if-eqz v2, :cond_d\n\n    check-cast v1, [B\n\n    invoke-static {v1, p0}, Lvideo/like/h1l;->c([BLjava/nio/ByteBuffer;)V\n\n    :goto_1\n    invoke-interface {v0}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v0\n\n    const-class v1, Ljava/lang/Integer;\n\n    if-ne p2, v1, :cond_6\n\n    check-cast v0, Ljava/lang/Integer;\n\n    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_6\n    const-class v1, Ljava/lang/Short;\n\n    if-ne p2, v1, :cond_7\n\n    check-cast v0, Ljava/lang/Short;\n\n    invoke-virtual {v0}, Ljava/lang/Short;->shortValue()S\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_7\n    const-class v1, Ljava/lang/Byte;\n\n    if-ne p2, v1, :cond_8\n\n    check-cast v0, Ljava/lang/Byte;\n\n    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;\n\n    goto/16 :goto_0\n\n    :cond_8\n    const-class v1, Ljava/lang/Long;\n\n    if-ne p2, v1, :cond_9\n\n    check-cast v0, Ljava/lang/Long;\n\n    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J\n\n    move-result-wide v0\n\n    invoke-virtual {p0, v0, v1}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;\n\n    goto/16 :goto_0\n\n    :cond_9\n    instance-of v1, v0, Lvideo/like/o2g;\n\n    if-eqz v1, :cond_a\n\n    check-cast v0, Lvideo/like/o2g;\n\n    invoke-interface {v0, p0}, Lvideo/like/o2g;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;\n\n    move-result-object p0\n\n    goto/16 :goto_0\n\n    :cond_a\n    instance-of v1, v0, Ljava/lang/String;\n\n    if-eqz v1, :cond_b\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0, p0}, Lvideo/like/h1l;->b(Ljava/lang/String;Ljava/nio/ByteBuffer;)V\n\n    goto/16 :goto_0\n\n    :cond_b\n    instance-of v1, v0, [B\n\n    if-eqz v1, :cond_c\n\n    check-cast v0, [B\n\n    invoke-static {v0, p0}, Lvideo/like/h1l;->c([BLjava/nio/ByteBuffer;)V\n\n    goto/16 :goto_0\n\n    :cond_c\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string p2, "marshall Map but unknown value type: "\n\n    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_d\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string p2, "marshall Map but unknown key type: "\n\n    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_e\n    :goto_2\n    const/4 p1, 0x0\n\n    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    :cond_f\n    return-object p0\n.end method\n\n.method public static b(Ljava/lang/String;Ljava/nio/ByteBuffer;)V\n    .locals 1\n\n    if-eqz p0, :cond_0\n\n    invoke-virtual {p0}, Ljava/lang/String;->length()I\n\n    move-result v0\n\n    if-lez v0, :cond_0\n\n    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B\n\n    move-result-object p0\n\n    array-length v0, p0\n\n    int-to-short v0, v0\n\n    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_0\n    const/4 p0, 0x0\n\n    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    :goto_0\n    return-void\n.end method\n\n.method public static c([BLjava/nio/ByteBuffer;)V\n    .locals 1\n\n    if-eqz p0, :cond_0\n\n    array-length v0, p0\n\n    int-to-short v0, v0\n\n    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_0\n    const/4 p0, 0x0\n\n    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    :goto_0\n    return-void\n.end method\n\n.method public static d([BLjava/nio/ByteBuffer;)V\n    .locals 1\n\n    if-eqz p0, :cond_0\n\n    array-length v0, p0\n\n    invoke-virtual {p1, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->put([B)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_0\n    const/4 p0, 0x0\n\n    invoke-virtual {p1, p0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    :goto_0\n    return-void\n.end method\n\n.method public static e(Ljava/nio/ByteBuffer;)I\n    .locals 1\n\n    sget-object v0, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;\n\n    const/4 v0, 0x4\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->getInt(I)I\n\n    move-result p0\n\n    return p0\n.end method\n\n.method public static f(ILvideo/like/o2g;)Ljava/nio/ByteBuffer;\n    .locals 3\n\n    invoke-interface {p1}, Lvideo/like/o2g;->size()I\n\n    move-result v0\n\n    add-int/lit8 v0, v0, 0xa\n\n    invoke-static {v0}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;\n\n    move-result-object v1\n\n    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;\n\n    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {v1, p0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    const/16 v0, 0xc8\n\n    invoke-virtual {v1, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    invoke-interface {p1, v1}, Lvideo/like/o2g;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I\n\n    move-result v0\n\n    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I\n\n    move-result v1\n\n    if-eq v0, v1, :cond_0\n\n    const-string v0, "proto "\n\n    const-string v1, " marshal wrong size="\n\n    invoke-static {p0, v0, v1}, Lvideo/like/t23;->z(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p0\n\n    invoke-virtual {p1}, Ljava/nio/Buffer;->capacity()I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v0, ", actual="\n\n    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/nio/Buffer;->position()I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p0\n\n    const-string v0, "ProtoHelper"\n\n    :cond_0\n    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->flip()Ljava/nio/Buffer;\n\n    return-object p1\n.end method\n\n.method public static g(Ljava/nio/ByteBuffer;)V\n    .locals 1\n\n    const/16 v0, 0xa\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;\n\n    return-void\n.end method\n\n.method public static h(Ljava/nio/ByteBuffer;Ljava/util/Collection;Ljava/lang/Class;)V\n    .locals 6\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<T:",\n            "Ljava/lang/Object;",\n            ">(",\n            "Ljava/nio/ByteBuffer;",\n            "Ljava/util/Collection<",\n            "TT;>;",\n            "Ljava/lang/Class<",\n            "TT;>;)V"\n        }\n    .end annotation\n\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Lsg/bigo/svcapi/proto/InvalidProtocolData;\n        }\n    .end annotation\n\n    :try_start_0\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I\n\n    move-result v0\n\n    const/4 v1, 0x0\n\n    :goto_0\n    if-ge v1, v0, :cond_7\n\n    const-class v2, Ljava/lang/Integer;\n\n    if-ne p2, v2, :cond_0\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I\n\n    move-result v2\n\n    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    goto :goto_1\n\n    :catch_0\n    move-exception p0\n\n    goto/16 :goto_2\n\n    :cond_0\n    const-class v2, Ljava/lang/Short;\n\n    if-ne p2, v2, :cond_1\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S\n\n    move-result v2\n\n    invoke-static {v2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object v2\n\n    goto :goto_1\n\n    :cond_1\n    const-class v2, Ljava/lang/Byte;\n\n    if-ne p2, v2, :cond_2\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B\n\n    move-result v2\n\n    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;\n\n    move-result-object v2\n\n    goto :goto_1\n\n    :cond_2\n    const-class v2, Ljava/lang/Long;\n\n    if-ne p2, v2, :cond_3\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getLong()J\n\n    move-result-wide v2\n\n    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;\n\n    move-result-object v2\n\n    goto :goto_1\n\n    :cond_3\n    const-class v2, Ljava/lang/String;\n\n    if-ne p2, v2, :cond_4\n\n    invoke-static {p0}, Lvideo/like/h1l;->l(Ljava/nio/ByteBuffer;)Ljava/lang/String;\n\n    move-result-object v2\n\n    goto :goto_1\n\n    :cond_4\n    const-class v2, [B\n\n    if-ne p2, v2, :cond_5\n\n    invoke-static {p0}, Lvideo/like/h1l;->k(Ljava/nio/ByteBuffer;)[B\n\n    move-result-object v2\n\n    goto :goto_1\n\n    :cond_5\n    invoke-virtual {p2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;\n\n    move-result-object v2\n\n    instance-of v3, v2, Lvideo/like/o2g;\n\n    if-eqz v3, :cond_6\n\n    move-object v3, v2\n\n    check-cast v3, Lvideo/like/o2g;\n\n    invoke-interface {v3, p0}, Lvideo/like/o2g;->unmarshall(Ljava/nio/ByteBuffer;)V\n\n    goto :goto_1\n\n    :cond_6\n    const-string v3, "ProtoHelper"\n\n    new-instance v4, Ljava/lang/StringBuilder;\n\n    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V\n\n    const-string v5, "IProtoHelper::unMarshall invalid elemClass type "\n\n    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object v5\n\n    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v4\n\n    invoke-static {v3, v4}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I\n\n    :goto_1\n    invoke-interface {p1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    add-int/lit8 v1, v1, 0x1\n\n    goto :goto_0\n\n    :cond_7\n    return-void\n\n    :goto_2\n    new-instance p1, Lsg/bigo/svcapi/proto/InvalidProtocolData;\n\n    invoke-direct {p1, p0}, Lsg/bigo/svcapi/proto/InvalidProtocolData;-><init>(Ljava/lang/Exception;)V\n\n    throw p1\n.end method\n\n.method public static i(Ljava/nio/ByteBuffer;Ljava/util/Map;Ljava/lang/Class;Ljava/lang/Class;)V\n    .locals 10\n    .annotation build Landroid/annotation/SuppressLint;\n        value = {\n            "UseSparseArrays"\n        }\n    .end annotation\n\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<K:",\n            "Ljava/lang/Object;",\n            "T:",\n            "Ljava/lang/Object;",\n            ">(",\n            "Ljava/nio/ByteBuffer;",\n            "Ljava/util/Map<",\n            "TK;TT;>;",\n            "Ljava/lang/Class<",\n            "TK;>;",\n            "Ljava/lang/Class<",\n            "TT;>;)V"\n        }\n    .end annotation\n\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Lsg/bigo/svcapi/proto/InvalidProtocolData;\n        }\n    .end annotation\n\n    :try_start_0\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I\n\n    move-result v0\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    const/4 v1, 0x0\n\n    :goto_0\n    if-ge v1, v0, :cond_d\n\n    const-class v2, Ljava/lang/String;\n\n    const-class v3, [B\n\n    const-class v4, Ljava/lang/Long;\n\n    const-class v5, Ljava/lang/Byte;\n\n    const-class v6, Ljava/lang/Integer;\n\n    const-class v7, Ljava/lang/Short;\n\n    if-ne p2, v7, :cond_0\n\n    :try_start_1\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S\n\n    move-result v8\n\n    invoke-static {v8}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object v8\n\n    goto :goto_1\n\n    :catch_0\n    move-exception p0\n\n    goto/16 :goto_3\n\n    :cond_0\n    if-ne p2, v6, :cond_1\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I\n\n    move-result v8\n\n    invoke-static {v8}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v8\n\n    goto :goto_1\n\n    :cond_1\n    if-ne p2, v5, :cond_2\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B\n\n    move-result v8\n\n    invoke-static {v8}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;\n\n    move-result-object v8\n\n    goto :goto_1\n\n    :cond_2\n    if-ne p2, v4, :cond_3\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getLong()J\n\n    move-result-wide v8\n\n    invoke-static {v8, v9}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;\n\n    move-result-object v8\n\n    goto :goto_1\n\n    :cond_3\n    if-ne p2, v3, :cond_4\n\n    invoke-static {p0}, Lvideo/like/h1l;->k(Ljava/nio/ByteBuffer;)[B\n\n    move-result-object v8\n\n    goto :goto_1\n\n    :cond_4\n    if-ne p2, v2, :cond_c\n\n    invoke-static {p0}, Lvideo/like/h1l;->l(Ljava/nio/ByteBuffer;)Ljava/lang/String;\n\n    move-result-object v8\n\n    :goto_1\n    if-ne p3, v6, :cond_5\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I\n\n    move-result v2\n\n    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    goto :goto_2\n\n    :cond_5\n    if-ne p3, v7, :cond_6\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S\n\n    move-result v2\n\n    invoke-static {v2}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object v2\n\n    goto :goto_2\n\n    :cond_6\n    if-ne p3, v5, :cond_7\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->get()B\n\n    move-result v2\n\n    invoke-static {v2}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;\n\n    move-result-object v2\n\n    goto :goto_2\n\n    :cond_7\n    if-ne p3, v4, :cond_8\n\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getLong()J\n\n    move-result-wide v2\n\n    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;\n\n    move-result-object v2\n\n    goto :goto_2\n\n    :cond_8\n    if-ne p3, v3, :cond_9\n\n    invoke-static {p0}, Lvideo/like/h1l;->k(Ljava/nio/ByteBuffer;)[B\n\n    move-result-object v2\n\n    goto :goto_2\n\n    :cond_9\n    if-ne p3, v2, :cond_a\n\n    invoke-static {p0}, Lvideo/like/h1l;->l(Ljava/nio/ByteBuffer;)Ljava/lang/String;\n\n    move-result-object v2\n\n    goto :goto_2\n\n    :cond_a\n    invoke-virtual {p3}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;\n\n    move-result-object v2\n\n    instance-of v3, v2, Lvideo/like/o2g;\n\n    if-eqz v3, :cond_b\n\n    move-object v3, v2\n\n    check-cast v3, Lvideo/like/o2g;\n\n    invoke-interface {v3, p0}, Lvideo/like/o2g;->unmarshall(Ljava/nio/ByteBuffer;)V\n\n    :goto_2\n    invoke-interface {p1, v8, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    add-int/lit8 v1, v1, 0x1\n\n    goto/16 :goto_0\n\n    :cond_b\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V\n\n    const-string p2, "unMarshall Map but unknown value type: "\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p3}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_c\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V\n\n    const-string p3, "unMarshall Map but unknown key type: "\n\n    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-direct {p0, p1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n    :try_end_1\n    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0\n\n    :cond_d\n    return-void\n\n    :goto_3\n    new-instance p1, Lsg/bigo/svcapi/proto/InvalidProtocolData;\n\n    invoke-direct {p1, p0}, Lsg/bigo/svcapi/proto/InvalidProtocolData;-><init>(Ljava/lang/Exception;)V\n\n    throw p1\n.end method\n\n.method public static j(Ljava/nio/ByteBuffer;)[B\n    .locals 1\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Lsg/bigo/svcapi/proto/InvalidProtocolData;\n        }\n    .end annotation\n\n    :try_start_0\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getInt()I\n\n    move-result v0\n\n    if-ltz v0, :cond_1\n\n    if-lez v0, :cond_0\n\n    new-array v0, v0, [B\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;\n\n    return-object v0\n\n    :catch_0\n    move-exception p0\n\n    goto :goto_0\n\n    :cond_0\n    const/4 p0, 0x0\n\n    return-object p0\n\n    :cond_1\n    new-instance p0, Lsg/bigo/svcapi/proto/InvalidProtocolData;\n\n    const-string v0, "byteLen < 0"\n\n    invoke-direct {p0, v0}, Lsg/bigo/svcapi/proto/InvalidProtocolData;-><init>(Ljava/lang/String;)V\n\n    throw p0\n    :try_end_0\n    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0\n\n    :goto_0\n    new-instance v0, Lsg/bigo/svcapi/proto/InvalidProtocolData;\n\n    invoke-direct {v0, p0}, Lsg/bigo/svcapi/proto/InvalidProtocolData;-><init>(Ljava/lang/Exception;)V\n\n    throw v0\n.end method\n\n.method public static k(Ljava/nio/ByteBuffer;)[B\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Lsg/bigo/svcapi/proto/InvalidProtocolData;\n        }\n    .end annotation\n\n    :try_start_0\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S\n\n    move-result v0\n\n    if-gez v0, :cond_0\n\n    int-to-short v0, v0\n\n    const v1, 0xffff\n\n    and-int/2addr v0, v1\n\n    :cond_0\n    if-lez v0, :cond_1\n\n    new-array v0, v0, [B\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;\n    :try_end_0\n    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object v0\n\n    :catch_0\n    move-exception p0\n\n    goto :goto_0\n\n    :cond_1\n    const/4 p0, 0x0\n\n    return-object p0\n\n    :goto_0\n    new-instance v0, Lsg/bigo/svcapi/proto/InvalidProtocolData;\n\n    invoke-direct {v0, p0}, Lsg/bigo/svcapi/proto/InvalidProtocolData;-><init>(Ljava/lang/Exception;)V\n\n    throw v0\n.end method\n\n.method public static l(Ljava/nio/ByteBuffer;)Ljava/lang/String;\n    .locals 2\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Lsg/bigo/svcapi/proto/InvalidProtocolData;\n        }\n    .end annotation\n\n    :try_start_0\n    invoke-virtual {p0}, Ljava/nio/ByteBuffer;->getShort()S\n\n    move-result v0\n\n    if-gez v0, :cond_0\n\n    int-to-short v0, v0\n\n    const v1, 0xffff\n\n    and-int/2addr v0, v1\n\n    :cond_0\n    if-lez v0, :cond_1\n\n    new-array v0, v0, [B\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;\n\n    new-instance p0, Ljava/lang/String;\n\n    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([B)V\n    :try_end_0\n    .catch Ljava/nio/BufferUnderflowException; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object p0\n\n    :catch_0\n    move-exception p0\n\n    goto :goto_0\n\n    :cond_1\n    const/4 p0, 0x0\n\n    return-object p0\n\n    :goto_0\n    new-instance v0, Lsg/bigo/svcapi/proto/InvalidProtocolData;\n\n    invoke-direct {v0, p0}, Lsg/bigo/svcapi/proto/InvalidProtocolData;-><init>(Ljava/lang/Exception;)V\n\n    throw v0\n.end method\n\n.method public static u(Ljava/nio/ByteBuffer;Ljava/util/Collection;Ljava/lang/Class;)Ljava/nio/ByteBuffer;\n    .locals 2\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<T:",\n            "Ljava/lang/Object;",\n            ">(",\n            "Ljava/nio/ByteBuffer;",\n            "Ljava/util/Collection<",\n            "TT;>;",\n            "Ljava/lang/Class<",\n            "TT;>;)",\n            "Ljava/nio/ByteBuffer;"\n        }\n    .end annotation\n\n    if-eqz p1, :cond_8\n\n    invoke-interface {p1}, Ljava/util/Collection;->size()I\n\n    move-result v0\n\n    if-nez v0, :cond_0\n\n    goto/16 :goto_1\n\n    :cond_0\n    invoke-interface {p1}, Ljava/util/Collection;->size()I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    invoke-interface {p1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;\n\n    move-result-object p1\n\n    :goto_0\n    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_9\n\n    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v0\n\n    const-class v1, Ljava/lang/Integer;\n\n    if-ne p2, v1, :cond_1\n\n    check-cast v0, Ljava/lang/Integer;\n\n    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_1\n    const-class v1, Ljava/lang/Short;\n\n    if-ne p2, v1, :cond_2\n\n    check-cast v0, Ljava/lang/Short;\n\n    invoke-virtual {v0}, Ljava/lang/Short;->shortValue()S\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->putShort(S)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_2\n    const-class v1, Ljava/lang/Byte;\n\n    if-ne p2, v1, :cond_3\n\n    check-cast v0, Ljava/lang/Byte;\n\n    invoke-virtual {v0}, Ljava/lang/Byte;->byteValue()B\n\n    move-result v0\n\n    invoke-virtual {p0, v0}, Ljava/nio/ByteBuffer;->put(B)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_3\n    const-class v1, Ljava/lang/Long;\n\n    if-ne p2, v1, :cond_4\n\n    check-cast v0, Ljava/lang/Long;\n\n    invoke-virtual {v0}, Ljava/lang/Long;->longValue()J\n\n    move-result-wide v0\n\n    invoke-virtual {p0, v0, v1}, Ljava/nio/ByteBuffer;->putLong(J)Ljava/nio/ByteBuffer;\n\n    goto :goto_0\n\n    :cond_4\n    const-class v1, Ljava/lang/String;\n\n    if-ne p2, v1, :cond_5\n\n    check-cast v0, Ljava/lang/String;\n\n    invoke-static {v0, p0}, Lvideo/like/h1l;->b(Ljava/lang/String;Ljava/nio/ByteBuffer;)V\n\n    goto :goto_0\n\n    :cond_5\n    const-class v1, [B\n\n    if-ne p2, v1, :cond_6\n\n    check-cast v0, [B\n\n    invoke-static {v0, p0}, Lvideo/like/h1l;->c([BLjava/nio/ByteBuffer;)V\n\n    goto :goto_0\n\n    :cond_6\n    instance-of v1, v0, Lvideo/like/o2g;\n\n    if-eqz v1, :cond_7\n\n    check-cast v0, Lvideo/like/o2g;\n\n    invoke-interface {v0, p0}, Lvideo/like/o2g;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;\n\n    move-result-object p0\n\n    goto :goto_0\n\n    :cond_7\n    new-instance p0, Ljava/lang/RuntimeException;\n\n    invoke-virtual {p2}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string p2, "unable to marshal element of class "\n\n    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-direct {p0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_8\n    :goto_1\n    const/4 p1, 0x0\n\n    invoke-virtual {p0, p1}, Ljava/nio/ByteBuffer;->putInt(I)Ljava/nio/ByteBuffer;\n\n    :cond_9\n    return-object p0\n.end method\n\n.method public static v(Ljava/lang/String;)Ljava/lang/String;\n    .locals 2\n\n    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    return-object p0\n\n    :cond_0\n    invoke-virtual {p0}, Ljava/lang/String;->length()I\n\n    move-result v0\n\n    const/16 v1, 0x100\n\n    if-le v0, v1, :cond_1\n\n    const/4 v0, 0x0\n\n    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->substring(II)Ljava/lang/String;\n\n    move-result-object p0\n\n    :cond_1\n    return-object p0\n.end method\n\n.method public static w([B)I\n    .locals 1\n\n    const/4 v0, 0x2\n\n    if-eqz p0, :cond_0\n\n    array-length p0, p0\n\n    add-int/2addr p0, v0\n\n    return p0\n\n    :cond_0\n    return v0\n.end method\n\n.method public static x(Ljava/util/Map;)I\n    .locals 4\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<K:",\n            "Ljava/lang/Object;",\n            "T:",\n            "Ljava/lang/Object;",\n            ">(",\n            "Ljava/util/Map<",\n            "TK;TT;>;)I"\n        }\n    .end annotation\n\n    const/4 v0, 0x4\n\n    if-eqz p0, :cond_d\n\n    invoke-interface {p0}, Ljava/util/Map;->entrySet()Ljava/util/Set;\n\n    move-result-object p0\n\n    invoke-interface {p0}, Ljava/util/Set;->iterator()Ljava/util/Iterator;\n\n    move-result-object p0\n\n    :goto_0\n    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v1\n\n    if-eqz v1, :cond_d\n\n    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Ljava/util/Map$Entry;\n\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v2\n\n    instance-of v3, v2, Ljava/lang/Short;\n\n    if-eqz v3, :cond_0\n\n    add-int/lit8 v0, v0, 0x2\n\n    goto :goto_2\n\n    :cond_0\n    instance-of v3, v2, Ljava/lang/Integer;\n\n    if-eqz v3, :cond_1\n\n    add-int/lit8 v0, v0, 0x4\n\n    goto :goto_2\n\n    :cond_1\n    instance-of v3, v2, Ljava/lang/Long;\n\n    if-eqz v3, :cond_2\n\n    add-int/lit8 v0, v0, 0x8\n\n    goto :goto_2\n\n    :cond_2\n    instance-of v3, v2, [B\n\n    if-eqz v3, :cond_3\n\n    check-cast v2, [B\n\n    invoke-static {v2}, Lvideo/like/h1l;->w([B)I\n\n    move-result v2\n\n    :goto_1\n    add-int/2addr v0, v2\n\n    goto :goto_2\n\n    :cond_3\n    instance-of v3, v2, Ljava/lang/String;\n\n    if-eqz v3, :cond_4\n\n    check-cast v2, Ljava/lang/String;\n\n    invoke-static {v2}, Lvideo/like/h1l;->z(Ljava/lang/String;)I\n\n    move-result v2\n\n    goto :goto_1\n\n    :cond_4\n    instance-of v3, v2, Ljava/lang/Byte;\n\n    if-eqz v3, :cond_c\n\n    add-int/lit8 v0, v0, 0x1\n\n    :goto_2\n    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v1\n\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_5\n\n    add-int/lit8 v0, v0, 0x4\n\n    goto :goto_0\n\n    :cond_5\n    instance-of v2, v1, Ljava/lang/Short;\n\n    if-eqz v2, :cond_6\n\n    add-int/lit8 v0, v0, 0x2\n\n    goto :goto_0\n\n    :cond_6\n    instance-of v2, v1, Ljava/lang/Long;\n\n    if-eqz v2, :cond_7\n\n    add-int/lit8 v0, v0, 0x8\n\n    goto :goto_0\n\n    :cond_7\n    instance-of v2, v1, Lvideo/like/o2g;\n\n    if-eqz v2, :cond_8\n\n    check-cast v1, Lvideo/like/o2g;\n\n    invoke-interface {v1}, Lvideo/like/o2g;->size()I\n\n    move-result v1\n\n    :goto_3\n    add-int/2addr v1, v0\n\n    move v0, v1\n\n    goto :goto_0\n\n    :cond_8\n    instance-of v2, v1, Ljava/lang/String;\n\n    if-eqz v2, :cond_9\n\n    check-cast v1, Ljava/lang/String;\n\n    invoke-static {v1}, Lvideo/like/h1l;->z(Ljava/lang/String;)I\n\n    move-result v1\n\n    goto :goto_3\n\n    :cond_9\n    instance-of v2, v1, [B\n\n    if-eqz v2, :cond_a\n\n    check-cast v1, [B\n\n    invoke-static {v1}, Lvideo/like/h1l;->w([B)I\n\n    move-result v1\n\n    goto :goto_3\n\n    :cond_a\n    instance-of v2, v1, Ljava/lang/Byte;\n\n    if-eqz v2, :cond_b\n\n    add-int/lit8 v0, v0, 0x1\n\n    goto/16 :goto_0\n\n    :cond_b\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    const-string v0, "calcMarshallSize Map but unknown value type: "\n\n    invoke-static {v1, v0}, Lvideo/like/qo0;->y(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_c\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Class;->getName()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v1, "calcMarshallSize Map but unknown key type: "\n\n    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_d\n    return v0\n.end method\n\n.method public static y(Ljava/util/Collection;)I\n    .locals 3\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<T:",\n            "Ljava/lang/Object;",\n            ">(",\n            "Ljava/util/Collection<",\n            "TT;>;)I"\n        }\n    .end annotation\n\n    const/4 v0, 0x4\n\n    if-eqz p0, :cond_7\n\n    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;\n\n    move-result-object p0\n\n    :goto_0\n    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v1\n\n    if-eqz v1, :cond_7\n\n    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v1\n\n    instance-of v2, v1, Ljava/lang/Integer;\n\n    if-eqz v2, :cond_0\n\n    add-int/lit8 v0, v0, 0x4\n\n    goto :goto_0\n\n    :cond_0\n    instance-of v2, v1, Ljava/lang/Short;\n\n    if-eqz v2, :cond_1\n\n    add-int/lit8 v0, v0, 0x2\n\n    goto :goto_0\n\n    :cond_1\n    instance-of v2, v1, Ljava/lang/Byte;\n\n    if-eqz v2, :cond_2\n\n    add-int/lit8 v0, v0, 0x1\n\n    goto :goto_0\n\n    :cond_2\n    instance-of v2, v1, Ljava/lang/Long;\n\n    if-eqz v2, :cond_3\n\n    add-int/lit8 v0, v0, 0x8\n\n    goto :goto_0\n\n    :cond_3\n    instance-of v2, v1, Lvideo/like/o2g;\n\n    if-eqz v2, :cond_4\n\n    check-cast v1, Lvideo/like/o2g;\n\n    invoke-interface {v1}, Lvideo/like/o2g;->size()I\n\n    move-result v1\n\n    :goto_1\n    add-int/2addr v1, v0\n\n    move v0, v1\n\n    goto :goto_0\n\n    :cond_4\n    instance-of v2, v1, Ljava/lang/String;\n\n    if-eqz v2, :cond_5\n\n    check-cast v1, Ljava/lang/String;\n\n    invoke-static {v1}, Lvideo/like/h1l;->z(Ljava/lang/String;)I\n\n    move-result v1\n\n    goto :goto_1\n\n    :cond_5\n    instance-of v2, v1, [B\n\n    if-eqz v2, :cond_6\n\n    check-cast v1, [B\n\n    invoke-static {v1}, Lvideo/like/h1l;->w([B)I\n\n    move-result v1\n\n    goto :goto_1\n\n    :cond_6\n    new-instance p0, Ljava/lang/IllegalStateException;\n\n    const-string v0, "IProtoHelper::calcMarshallSize invalid T type:"\n\n    invoke-static {v1, v0}, Lvideo/like/qo0;->y(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V\n\n    throw p0\n\n    :cond_7\n    return v0\n.end method\n\n.method public static z(Ljava/lang/String;)I\n    .locals 1\n\n    const/4 v0, 0x2\n\n    if-eqz p0, :cond_0\n\n    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B\n\n    move-result-object p0\n\n    array-length p0, p0\n\n    add-int/2addr p0, v0\n\n    return p0\n\n    :cond_0\n    return v0\n.end method\n~~~\n\n## smali_classes6/video/like/q8n.smali\nConcrete e5b implementor: False\n~~~smali\n.class public final Lvideo/like/q8n;\n.super Ljava/lang/Object;\n\n\n# annotations\n.annotation system Ldalvik/annotation/MemberClasses;\n    value = {\n        Lvideo/like/q8n$y;,\n        Lvideo/like/q8n$x;\n    }\n.end annotation\n\n\n# static fields\n.field private static e:Landroid/content/Context;\n\n.field private static f:Lvideo/like/y4o;\n\n.field private static g:Lvideo/like/q8n$x;\n\n.field private static h:Lvideo/like/q8n$y;\n\n.field private static i:Lvideo/like/q8n;\n\n\n# instance fields\n.field private a:J\n\n.field private b:J\n\n.field private c:Ljava/util/concurrent/atomic/AtomicInteger;\n\n.field private d:Ljava/util/concurrent/atomic/AtomicInteger;\n\n.field private u:Ljava/lang/Runnable;\n\n.field private v:J\n\n.field private w:Z\n\n.field private x:J\n\n.field private y:Lj$/util/concurrent/ConcurrentHashMap;\n\n.field private z:Ljava/util/concurrent/atomic/AtomicInteger;\n\n\n# direct methods\n.method private constructor <init>()V\n    .locals 4\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;\n\n    const/4 v1, 0x0\n\n    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V\n\n    iput-object v0, p0, Lvideo/like/q8n;->z:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    new-instance v0, Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-direct {v0}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V\n\n    iput-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    const-wide/16 v2, -0x1\n\n    iput-wide v2, p0, Lvideo/like/q8n;->x:J\n\n    const/4 v0, 0x1\n\n    iput-boolean v0, p0, Lvideo/like/q8n;->w:Z\n\n    const-wide/16 v2, 0x0\n\n    iput-wide v2, p0, Lvideo/like/q8n;->v:J\n\n    new-instance v0, Lvideo/like/q8n$z;\n\n    invoke-direct {v0, p0}, Lvideo/like/q8n$z;-><init>(Lvideo/like/q8n;)V\n\n    iput-object v0, p0, Lvideo/like/q8n;->u:Ljava/lang/Runnable;\n\n    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;\n\n    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V\n\n    iput-object v0, p0, Lvideo/like/q8n;->c:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    new-instance v0, Ljava/util/concurrent/atomic/AtomicInteger;\n\n    invoke-direct {v0, v1}, Ljava/util/concurrent/atomic/AtomicInteger;-><init>(I)V\n\n    iput-object v0, p0, Lvideo/like/q8n;->d:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    :try_start_0\n    invoke-static {}, Lsg/bigo/overwall/config/OverwallConfigManager;->instance()Lsg/bigo/overwall/config/OverwallConfigManager;\n\n    move-result-object v0\n\n    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;\n\n    move-result-object v1\n\n    iget v1, v1, Lvideo/like/ci0;->x:I\n\n    new-instance v2, Lvideo/like/o8n;\n\n    invoke-direct {v2, p0}, Lvideo/like/o8n;-><init>(Lvideo/like/q8n;)V\n\n    invoke-virtual {v0, v1, v2}, Lsg/bigo/overwall/config/OverwallConfigManager;->addUpdateListener(ILsg/bigo/overwall/config/IOverwallUpdateListener;)V\n\n    invoke-static {}, Lsg/bigo/overwall/config/OverwallConfigManager;->instance()Lsg/bigo/overwall/config/OverwallConfigManager;\n\n    move-result-object v0\n\n    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;\n\n    move-result-object v1\n\n    iget v1, v1, Lvideo/like/ci0;->x:I\n\n    new-instance v2, Lvideo/like/p8n;\n\n    invoke-direct {v2, p0}, Lvideo/like/p8n;-><init>(Lvideo/like/q8n;)V\n\n    invoke-virtual {v0, v1, v2}, Lsg/bigo/overwall/config/OverwallConfigManager;->addCacheLoadListener(ILsg/bigo/overwall/config/IOverwallCacheListener;)V\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception v0\n\n    const-string v1, "SessionStatManager"\n\n    const-string v2, "init ovewrall config version fail"\n\n    invoke-static {v1, v2, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    :goto_0\n    return-void\n.end method\n\n.method static synthetic a()Landroid/content/Context;\n    .locals 1\n\n    sget-object v0, Lvideo/like/q8n;->e:Landroid/content/Context;\n\n    return-object v0\n.end method\n\n.method static synthetic b(Lvideo/like/q8n;Landroid/content/Context;)Ljava/lang/String;\n    .locals 0\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-static {p1}, Lvideo/like/q8n;->l(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object p0\n\n    return-object p0\n.end method\n\n.method static synthetic c(Lvideo/like/q8n;)J\n    .locals 2\n\n    iget-wide v0, p0, Lvideo/like/q8n;->a:J\n\n    return-wide v0\n.end method\n\n.method static synthetic d(Lvideo/like/q8n;J)V\n    .locals 0\n\n    iput-wide p1, p0, Lvideo/like/q8n;->a:J\n\n    return-void\n.end method\n\n.method static synthetic e(Lvideo/like/q8n;)J\n    .locals 2\n\n    iget-wide v0, p0, Lvideo/like/q8n;->b:J\n\n    return-wide v0\n.end method\n\n.method static synthetic f(Lvideo/like/q8n;)V\n    .locals 2\n\n    const-wide/16 v0, 0x0\n\n    iput-wide v0, p0, Lvideo/like/q8n;->b:J\n\n    return-void\n.end method\n\n.method static synthetic g()Lvideo/like/fbb;\n    .locals 1\n\n    sget-object v0, Lvideo/like/q8n;->f:Lvideo/like/y4o;\n\n    return-object v0\n.end method\n\n.method static synthetic h(Lvideo/like/q8n;)Ljava/util/concurrent/atomic/AtomicInteger;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/q8n;->z:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    return-object p0\n.end method\n\n.method public static k()Lvideo/like/q8n;\n    .locals 2\n\n    sget-object v0, Lvideo/like/q8n;->i:Lvideo/like/q8n;\n\n    if-nez v0, :cond_1\n\n    const-class v0, Lvideo/like/q8n;\n\n    monitor-enter v0\n\n    :try_start_0\n    sget-object v1, Lvideo/like/q8n;->i:Lvideo/like/q8n;\n\n    if-nez v1, :cond_0\n\n    new-instance v1, Lvideo/like/q8n;\n\n    invoke-direct {v1}, Lvideo/like/q8n;-><init>()V\n\n    sput-object v1, Lvideo/like/q8n;->i:Lvideo/like/q8n;\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception v1\n\n    goto :goto_1\n\n    :cond_0\n    :goto_0\n    monitor-exit v0\n\n    goto :goto_2\n\n    :goto_1\n    monitor-exit v0\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    throw v1\n\n    :cond_1\n    :goto_2\n    sget-object v0, Lvideo/like/q8n;->i:Lvideo/like/q8n;\n\n    return-object v0\n.end method\n\n.method private static l(Landroid/content/Context;)Ljava/lang/String;\n    .locals 4\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V\n\n    invoke-static {p0}, Lvideo/like/mnq;->i(Landroid/content/Context;)I\n\n    move-result v1\n\n    const/4 v2, 0x1\n\n    const-string v3, ")"\n\n    if-ne v1, v2, :cond_0\n\n    invoke-static {p0}, Lvideo/like/mnq;->q(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object p0\n\n    const-string v1, "wifi("\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    goto :goto_0\n\n    :cond_0\n    sget-object p0, Lvideo/like/q8n;->e:Landroid/content/Context;\n\n    invoke-static {p0}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object p0\n\n    const-string v1, "mobile("\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    :goto_0\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p0\n\n    return-object p0\n.end method\n\n.method private static m(Ljava/lang/String;)Ljava/lang/String;\n    .locals 3\n\n    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    const-string v1, ""\n\n    if-eqz v0, :cond_0\n\n    return-object v1\n\n    :cond_0\n    const-string v0, "#"\n\n    invoke-virtual {p0, v0}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;\n\n    move-result-object p0\n\n    array-length v0, p0\n\n    const/4 v2, 0x2\n\n    if-ne v0, v2, :cond_1\n\n    const/4 v0, 0x0\n\n    aget-object p0, p0, v0\n\n    return-object p0\n\n    :cond_1\n    return-object v1\n.end method\n\n.method private static n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n    .locals 2\n\n    if-eqz p1, :cond_1\n\n    const-string v0, "LBS-"\n\n    invoke-virtual {p1, v0}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    iget-object p0, p0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p0\n\n    check-cast p0, Lvideo/like/n8n$z;\n\n    return-object p0\n\n    :cond_0\n    iget-object p0, p0, Lvideo/like/n8n;->l:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {p0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p0\n\n    check-cast p0, Lvideo/like/n8n$z;\n\n    return-object p0\n\n    :cond_1\n    const-string p0, "getStatItem stat null? "\n\n    const/4 v0, 0x0\n\n    const-string v1, ", linkKey null? "\n\n    invoke-static {p0, v1, v0}, Lvideo/like/tr4;->z(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/StringBuilder;\n\n    move-result-object p0\n\n    if-nez p1, :cond_2\n\n    const/4 v0, 0x1\n\n    :cond_2\n    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p0\n\n    const-string p1, "SessionStatManager"\n\n    invoke-static {p1, p0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 p0, 0x0\n\n    return-object p0\n.end method\n\n.method public static o(Landroid/content/Context;Lvideo/like/y4o;Lvideo/like/q8n$x;Lvideo/like/q8n$y;)V\n    .locals 0\n\n    sput-object p0, Lvideo/like/q8n;->e:Landroid/content/Context;\n\n    sput-object p1, Lvideo/like/q8n;->f:Lvideo/like/y4o;\n\n    sput-object p2, Lvideo/like/q8n;->g:Lvideo/like/q8n$x;\n\n    sput-object p3, Lvideo/like/q8n;->h:Lvideo/like/q8n$y;\n\n    invoke-static {p1}, Lvideo/like/g62;->y(Lvideo/like/y4o;)V\n\n    return-void\n.end method\n\n.method private p(Ljava/lang/String;Z)Ljava/lang/String;\n    .locals 1\n\n    const-string v0, "#"\n\n    invoke-static {p1, v0}, Lvideo/like/ur4;->z(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    if-eqz p2, :cond_0\n\n    const-string p2, "LBS-"\n\n    goto :goto_0\n\n    :cond_0\n    const-string p2, "LINKD-"\n\n    :goto_0\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-object p2, p0, Lvideo/like/q8n;->d:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    invoke-virtual {p2}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I\n\n    move-result p2\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    return-object p1\n.end method\n\n.method static synthetic u()Lvideo/like/q8n$x;\n    .locals 1\n\n    sget-object v0, Lvideo/like/q8n;->g:Lvideo/like/q8n$x;\n\n    return-object v0\n.end method\n\n.method static synthetic v(Lvideo/like/q8n;)Lj$/util/concurrent/ConcurrentHashMap;\n    .locals 0\n\n    iget-object p0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    return-object p0\n.end method\n\n.method static synthetic w(Lvideo/like/q8n;)V\n    .locals 2\n\n    const-wide/16 v0, 0x0\n\n    iput-wide v0, p0, Lvideo/like/q8n;->v:J\n\n    return-void\n.end method\n\n.method static synthetic x(Lvideo/like/q8n;)J\n    .locals 2\n\n    iget-wide v0, p0, Lvideo/like/q8n;->v:J\n\n    return-wide v0\n.end method\n\n.method static synthetic y(Lvideo/like/q8n;J)V\n    .locals 0\n\n    iput-wide p1, p0, Lvideo/like/q8n;->x:J\n\n    return-void\n.end method\n\n.method static synthetic z(Lvideo/like/q8n;)J\n    .locals 2\n\n    iget-wide v0, p0, Lvideo/like/q8n;->x:J\n\n    return-wide v0\n.end method\n\n\n# virtual methods\n.method public final A(Ljava/lang/String;Ljava/net/InetSocketAddress;Lsg/bigo/sdk/network/proxy/ProxyInfo;ILsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;)V\n    .locals 8\n\n    const/4 v6, 0x0\n\n    const/4 v7, 0x0\n\n    move-object v0, p0\n\n    move-object v1, p1\n\n    move-object v2, p2\n\n    move-object v3, p3\n\n    move v4, p4\n\n    move-object v5, p5\n\n    invoke-virtual/range {v0 .. v7}, Lvideo/like/q8n;->B(Ljava/lang/String;Ljava/net/InetSocketAddress;Lsg/bigo/sdk/network/proxy/ProxyInfo;ILsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;Lsg/bigo/overwall/config/OwUrl;Lsg/bigo/overwall/config/OwUrl;)V\n\n    return-void\n.end method\n\n.method public final B(Ljava/lang/String;Ljava/net/InetSocketAddress;Lsg/bigo/sdk/network/proxy/ProxyInfo;ILsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;Lsg/bigo/overwall/config/OwUrl;Lsg/bigo/overwall/config/OwUrl;)V\n    .locals 4\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markConnStart got null sessionStat, key is "\n\n    const-string p3, ", fg is "\n\n    invoke-static {p2, p1, p3}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object v2\n\n    if-nez v2, :cond_1\n\n    const-string p2, "markConnStart got null statItem for "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_1\n    const-string v1, "abTag"\n\n    if-eqz p1, :cond_2\n\n    const-string v3, "LBS-"\n\n    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z\n\n    move-result p1\n\n    if-eqz p1, :cond_2\n\n    iget-object p1, v0, Lvideo/like/n8n;->n:Ljava/lang/String;\n\n    invoke-virtual {v2, v1, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_0\n\n    :cond_2\n    iget-object p1, v0, Lvideo/like/n8n;->o:Ljava/lang/String;\n\n    invoke-virtual {v2, v1, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :goto_0\n    invoke-virtual {p5}, Ljava/lang/Enum;->ordinal()I\n\n    move-result p1\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string v0, "httpMode"\n\n    invoke-virtual {v2, v0, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    sget-object p1, Lsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;->WEBSOCKET:Lsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;\n\n    if-ne p5, p1, :cond_3\n\n    invoke-static {p6}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;\n\n    if-eqz p6, :cond_5\n\n    const-string p1, "wssUrl"\n\n    invoke-virtual {p6}, Lsg/bigo/overwall/config/OwUrlBase;->getUrl()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p1, "wssDfDomain"\n\n    invoke-virtual {p6}, Lsg/bigo/overwall/config/OwUrlBase;->getDfDomain()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p1, "wssTlsSpec"\n\n    invoke-virtual {p6}, Lsg/bigo/overwall/config/OwUrlBase;->getTlsConfName()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_1\n\n    :cond_3\n    sget-object p1, Lsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;->CHUNKLINK:Lsg/bigo/svcapi/network/LinkdTcpAddrEntity$Faker;\n\n    if-ne p5, p1, :cond_4\n\n    invoke-static {p7}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;\n\n    if-eqz p7, :cond_5\n\n    const-string p1, "dfDomain"\n\n    invoke-virtual {p7}, Lsg/bigo/overwall/config/OwUrlBase;->getDfDomain()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p1, "dfHost"\n\n    invoke-virtual {p7}, Lsg/bigo/overwall/config/OwUrlBase;->getUrl()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p1, "dfTlsSpec"\n\n    invoke-virtual {p7}, Lsg/bigo/overwall/config/OwUrlBase;->getTlsConfName()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_1\n\n    :cond_4\n    invoke-static {p2}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;\n\n    invoke-static {p3}, Lj$/util/Objects;->toString(Ljava/lang/Object;)Ljava/lang/String;\n\n    if-eqz p2, :cond_5\n\n    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;\n\n    move-result-object p1\n\n    if-eqz p1, :cond_5\n\n    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/net/InetAddress;->getAddress()[B\n\n    move-result-object p1\n\n    if-eqz p1, :cond_5\n\n    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/net/InetAddress;->getAddress()[B\n\n    move-result-object p1\n\n    invoke-static {p1}, Lvideo/like/mnq;->d([B)I\n\n    move-result p1\n\n    iput p1, v2, Lvideo/like/n8n$z;->w:I\n\n    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getPort()I\n\n    move-result p1\n\n    int-to-short p1, p1\n\n    iput-short p1, v2, Lvideo/like/n8n$z;->v:S\n\n    invoke-virtual {p2}, Ljava/net/InetSocketAddress;->getAddress()Ljava/net/InetAddress;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string p2, "ipstr"\n\n    invoke-virtual {v2, p2, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_5\n    :goto_1\n    if-eqz p3, :cond_6\n\n    invoke-virtual {p3}, Lsg/bigo/sdk/network/proxy/ProxyInfo;->getProxyIp()I\n\n    move-result p1\n\n    iput p1, v2, Lvideo/like/n8n$z;->u:I\n\n    invoke-virtual {p3}, Lsg/bigo/sdk/network/proxy/ProxyInfo;->getInetAddress()Ljava/net/InetAddress;\n\n    move-result-object p1\n\n    if-eqz p1, :cond_6\n\n    const-string p2, "proxyipstr"\n\n    invoke-virtual {p1}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {v2, p2, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_6\n    int-to-byte p1, p4\n\n    iput-byte p1, v2, Lvideo/like/n8n$z;->b:B\n\n    const/4 p1, 0x2\n\n    iput-short p1, v2, Lvideo/like/n8n$z;->d:S\n\n    return-void\n.end method\n\n.method public final C(ILjava/lang/String;)V\n    .locals 4\n\n    invoke-static {p2}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", fg is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markExchangeKeyProto got null sessionStat, key is "\n\n    invoke-static {p1, p2, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v2}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    const-string v3, "markExchangeKeyProto key is "\n\n    invoke-static {v3, p2, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p2\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ", proto:"\n\n    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-static {v2, p2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const-string p2, "key_exchangekey_proto"\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {v0, p2, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final D(Ljava/lang/String;IB)V\n    .locals 3\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string v0, "markExchangeKeyRes got null sessionStat, key is "\n\n    const-string v2, ", fg is "\n\n    invoke-static {v0, p1, v2}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v0, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v0, ", protoVersion:"\n\n    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string p2, ", exchangeRes:"\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_0\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object v0\n\n    if-nez v0, :cond_1\n\n    const-string p2, "markExchangeKeyRes got null StatItem for "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_1\n    if-nez p2, :cond_2\n\n    const-string p1, "exchangekey_rsa"\n\n    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v0, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_0\n\n    :cond_2\n    const/4 v2, 0x1\n\n    if-ne p2, v2, :cond_3\n\n    const-string p1, "exchangekey_ecdhe"\n\n    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v0, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_0\n\n    :cond_3\n    new-instance p3, Ljava/lang/StringBuilder;\n\n    const-string v0, "protoVersion unknown for "\n\n    invoke-direct {p3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string p1, ", protoVersion: "\n\n    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    :goto_0\n    return-void\n.end method\n\n.method public final E(Ljava/lang/String;Z)V\n    .locals 2\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markExchangeKeyUseOldSignFail got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p2, p1, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object p1\n\n    if-eqz p2, :cond_1\n\n    const-string p2, "1"\n\n    goto :goto_0\n\n    :cond_1\n    const-string p2, "0"\n\n    :goto_0\n    const-string v0, "key_encrypt_fail"\n\n    invoke-virtual {p1, v0, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final F(Z)V\n    .locals 4\n\n    iput-boolean p1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {}, Lvideo/like/th4;->x()Landroid/os/Handler;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->u:Ljava/lang/Runnable;\n\n    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V\n\n    if-nez p1, :cond_0\n\n    invoke-static {}, Lvideo/like/th4;->x()Landroid/os/Handler;\n\n    move-result-object p1\n\n    const-wide/16 v2, 0x7530\n\n    invoke-virtual {p1, v1, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z\n\n    goto :goto_0\n\n    :cond_0\n    iget-wide v0, p0, Lvideo/like/q8n;->v:J\n\n    const-wide/16 v2, 0x0\n\n    cmp-long p1, v0, v2\n\n    if-gtz p1, :cond_1\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v0\n\n    iput-wide v0, p0, Lvideo/like/q8n;->v:J\n\n    :cond_1\n    :goto_0\n    return-void\n.end method\n\n.method public final G(ILjava/lang/String;Ljava/lang/String;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markHttpLbsError got null sessionStat, key is "\n\n    const-string p3, ", fg is "\n\n    invoke-static {p1, p2, p3}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string p3, "SessionStatManager"\n\n    invoke-static {p1, p2, p3}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p2, :cond_1\n\n    const/4 p2, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    check-cast p2, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p2, :cond_2\n\n    const-string v0, "code"\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p2, v0, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    invoke-static {p3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string p3, "msg"\n\n    invoke-virtual {p2, p3, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    return-void\n.end method\n\n.method public final H(ILjava/lang/String;Z)V\n    .locals 6\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markHttpLbsStart got null sessionStat, key is "\n\n    const-string p3, ", fg is "\n\n    invoke-static {p1, p2, p3}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    if-eqz p3, :cond_1\n\n    const/16 p3, 0x66\n\n    goto :goto_0\n\n    :cond_1\n    const/16 p3, 0x65\n\n    :goto_0\n    iget-object v2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    const/4 v3, 0x0\n\n    if-nez v2, :cond_2\n\n    invoke-virtual {p0, p3, p2, v3}, Lvideo/like/q8n;->M(BLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v2\n\n    iput-object v2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    :cond_2\n    iget-object v2, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    iget-object v4, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-virtual {v2, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v4\n\n    check-cast v4, Lvideo/like/n8n$z;\n\n    if-eqz v4, :cond_3\n\n    iget-byte v5, v4, Lvideo/like/n8n$z;->z:B\n\n    if-eq v5, p3, :cond_3\n\n    invoke-virtual {p0, p3, p2, v3}, Lvideo/like/q8n;->M(BLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iput-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-virtual {v2, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    move-object v4, p2\n\n    check-cast v4, Lvideo/like/n8n$z;\n\n    :cond_3\n    if-nez v4, :cond_4\n\n    const-string p1, "markHttpLbsStart got null statItem"\n\n    invoke-static {v1, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_4\n    shr-int/lit8 p2, p1, 0x8\n\n    if-lez p2, :cond_5\n\n    int-to-short p1, p2\n\n    goto :goto_1\n\n    :cond_5\n    int-to-short p1, p1\n\n    :goto_1\n    iput-short p1, v4, Lvideo/like/n8n$z;->d:S\n\n    return-void\n.end method\n\n.method public final I(Ljava/lang/String;)V\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string v0, "markLbsChanError got null sessionStat, sessionkey is "\n\n    const-string v2, ", fg is "\n\n    invoke-static {v0, p1, v2}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v0, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, v0, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object v2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_1\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v2, "markLbsChanError got empty mCurLbsLinkKey, sessionkey is "\n\n    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_1\n    iget-object p1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object p1\n\n    if-nez p1, :cond_2\n\n    const-string p1, "markLbsChanError got null statItem"\n\n    invoke-static {v1, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_2\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v0\n\n    iget-wide v2, p1, Lvideo/like/n8n$z;->i:J\n\n    sub-long/2addr v0, v2\n\n    long-to-double v0, v0\n\n    const-wide/high16 v2, 0x4024000000000000L    # 10.0\n\n    div-double/2addr v0, v2\n\n    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D\n\n    move-result-wide v0\n\n    double-to-int v0, v0\n\n    int-to-short v0, v0\n\n    iput-short v0, p1, Lvideo/like/n8n$z;->g:S\n\n    const/16 v0, 0x65\n\n    int-to-short v0, v0\n\n    iput-short v0, p1, Lvideo/like/n8n$z;->c:S\n\n    return-void\n.end method\n\n.method public final J(Ljava/lang/String;B)V\n    .locals 2\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markLbsDnsDetail got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p2, p1, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n$z;\n\n    if-nez v0, :cond_1\n\n    const-string p2, "markLbsDnsDetail got null lbsStatItem for "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_1\n    iput-byte p2, v0, Lvideo/like/n8n$z;->x:B\n\n    return-void\n.end method\n\n.method public final K(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", fg is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markLbsOverwallAbTag got null sessionStat, key is "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v2}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    const-string v3, "markLbsOverwallAbTag key is "\n\n    invoke-static {v3, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ", overwallAbTag:"\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iput-object p2, v0, Lvideo/like/n8n;->n:Ljava/lang/String;\n\n    return-void\n.end method\n\n.method public final L(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", fg is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markLbsOverwallVersion got null sessionStat, key is "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v2}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    const-string v3, "markLbsPreferStep key is "\n\n    invoke-static {v3, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ", lbsPreferStep:"\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const-string p1, "key_lbs_prefer_step"\n\n    invoke-virtual {v0, p1, p2}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final M(BLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n    .locals 6\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p1, "SessionStatManager"\n\n    const-string p3, "markLbsStart got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p3, p2, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p2\n\n    iget-boolean p3, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p2, p3, p1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    const-string p1, ""\n\n    return-object p1\n\n    :cond_0\n    iget-object v1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v1\n\n    if-nez v1, :cond_2\n\n    iget-object v1, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    iget-object v2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-virtual {v1, v2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v1\n\n    check-cast v1, Lvideo/like/n8n$z;\n\n    if-eqz v1, :cond_2\n\n    iget-byte v1, v1, Lvideo/like/n8n$z;->z:B\n\n    const/16 v2, 0x65\n\n    if-eq v1, v2, :cond_1\n\n    const/16 v2, 0x66\n\n    if-ne v1, v2, :cond_2\n\n    :cond_1\n    const/4 v1, 0x0\n\n    iput-object v1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    :cond_2\n    const/4 v1, 0x1\n\n    invoke-direct {p0, p2, v1}, Lvideo/like/q8n;->p(Ljava/lang/String;Z)Ljava/lang/String;\n\n    move-result-object p2\n\n    new-instance v1, Lvideo/like/n8n$z;\n\n    invoke-direct {v1}, Lvideo/like/n8n$z;-><init>()V\n\n    iput-byte p1, v1, Lvideo/like/n8n$z;->z:B\n\n    if-eqz p3, :cond_3\n\n    iput-object p3, v1, Lvideo/like/n8n$z;->y:Ljava/lang/String;\n\n    :cond_3\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v2\n\n    const-wide/16 v4, 0x3e8\n\n    div-long/2addr v2, v4\n\n    long-to-int p1, v2\n\n    iput p1, v1, Lvideo/like/n8n$z;->f:I\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v2\n\n    iput-wide v2, v1, Lvideo/like/n8n$z;->i:J\n\n    iget-object p1, v0, Lvideo/like/n8n;->i:Ljava/lang/Object;\n\n    monitor-enter p1\n\n    :try_start_0\n    iget-object p3, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {p3, p2, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    monitor-exit p1\n\n    return-object p2\n\n    :catchall_0\n    move-exception p2\n\n    monitor-exit p1\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    throw p2\n.end method\n\n.method public final N(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", fg is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markLbsOverwallVersion got null sessionStat, key is "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v2}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    const-string v3, "markLbsStepConfigVersion key is "\n\n    invoke-static {v3, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ", lbsStepConfigVersion:"\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const-string p1, "key_lbs_step_version"\n\n    invoke-virtual {v0, p1, p2}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final O(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", fg is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markLinkdOverwallAbTag got null sessionStat, key is "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v2}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    const-string v3, "markLinkdOverwallAbTag key is "\n\n    invoke-static {v3, p1, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ", overwallAbTag:"\n\n    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iput-object p2, v0, Lvideo/like/n8n;->o:Ljava/lang/String;\n\n    return-void\n.end method\n\n.method public final P(Ljava/lang/String;)Ljava/lang/String;\n    .locals 6\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string v0, "SessionStatManager"\n\n    const-string v1, "markLinkdStart got null sessionStat, key is "\n\n    const-string v2, ", fg is "\n\n    invoke-static {v1, p1, v2}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, v1, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    const-string p1, ""\n\n    return-object p1\n\n    :cond_0\n    const/4 v1, 0x0\n\n    invoke-direct {p0, p1, v1}, Lvideo/like/q8n;->p(Ljava/lang/String;Z)Ljava/lang/String;\n\n    move-result-object p1\n\n    new-instance v1, Lvideo/like/n8n$z;\n\n    invoke-direct {v1}, Lvideo/like/n8n$z;-><init>()V\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v2\n\n    const-wide/16 v4, 0x3e8\n\n    div-long/2addr v2, v4\n\n    long-to-int v3, v2\n\n    iput v3, v1, Lvideo/like/n8n$z;->f:I\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v2\n\n    iput-wide v2, v1, Lvideo/like/n8n$z;->i:J\n\n    iget-object v2, v0, Lvideo/like/n8n;->i:Ljava/lang/Object;\n\n    monitor-enter v2\n\n    :try_start_0\n    iget-object v3, v0, Lvideo/like/n8n;->l:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v3, p1, v1}, Ljava/util/AbstractMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    monitor-exit v2\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    iget-object v1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-eqz v1, :cond_1\n\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, v1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n$z;\n\n    if-eqz v0, :cond_1\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v1\n\n    iget-wide v3, v0, Lvideo/like/n8n$z;->i:J\n\n    sub-long/2addr v1, v3\n\n    long-to-double v1, v1\n\n    const-wide/high16 v3, 0x4024000000000000L    # 10.0\n\n    div-double/2addr v1, v3\n\n    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D\n\n    move-result-wide v1\n\n    double-to-int v1, v1\n\n    int-to-short v1, v1\n\n    iput-short v1, v0, Lvideo/like/n8n$z;->g:S\n\n    :cond_1\n    return-object p1\n\n    :catchall_0\n    move-exception p1\n\n    :try_start_1\n    monitor-exit v2\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    throw p1\n.end method\n\n.method public final Q(IILjava/lang/String;)V\n    .locals 4\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p3}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", fg is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markOverwallConfigUpdategot null sessionStat, key is "\n\n    invoke-static {p1, p3, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v2}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p2\n\n    const-string v3, "markOverwallConfigUpdate key is "\n\n    invoke-static {v3, p3, v1}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p3\n\n    iget-boolean v1, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v1, ", oldVersion:"\n\n    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v1, ", newVersion:"\n\n    invoke-virtual {p3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-static {p3, p2, v2}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p3, "ow_update"\n\n    const-string v1, "1"\n\n    invoke-virtual {v0, p3, v1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p3, "ow_old"\n\n    invoke-virtual {v0, p3, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p1, "ow_new"\n\n    invoke-virtual {v0, p1, p2}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final R(IILjava/lang/String;Z)V\n    .locals 5\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p3}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markProtoStart got null sessionStat, key is "\n\n    const-string p2, ", fg is "\n\n    invoke-static {p1, p3, p2}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object v2, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    if-eqz p4, :cond_3\n\n    iget-object v3, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez v3, :cond_1\n\n    goto :goto_0\n\n    :cond_1\n    invoke-virtual {v2, v3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Lvideo/like/n8n$z;\n\n    iget-byte v3, v3, Lvideo/like/n8n$z;->z:B\n\n    const/16 v4, 0x65\n\n    if-eq v3, v4, :cond_2\n\n    const/16 v4, 0x66\n\n    if-ne v3, v4, :cond_3\n\n    :cond_2\n    :goto_0\n    const/4 v3, 0x0\n\n    const/16 v4, 0x64\n\n    invoke-virtual {p0, v4, p3, v3}, Lvideo/like/q8n;->M(BLjava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p3\n\n    iput-object p3, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    :cond_3\n    if-eqz p4, :cond_4\n\n    iget-object p3, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    invoke-virtual {v2, p3}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p3\n\n    check-cast p3, Lvideo/like/n8n$z;\n\n    goto :goto_1\n\n    :cond_4\n    iget-object p3, v0, Lvideo/like/n8n;->l:Ljava/util/LinkedHashMap;\n\n    iget-object v0, v0, Lvideo/like/n8n;->m:Ljava/lang/String;\n\n    invoke-virtual {p3, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p3\n\n    check-cast p3, Lvideo/like/n8n$z;\n\n    :goto_1\n    if-nez p3, :cond_5\n\n    new-instance p2, Ljava/lang/StringBuilder;\n\n    const-string p3, "markProtoStart got null statItem for lbs? "\n\n    invoke-direct {p2, p3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string p3, ", uri: "\n\n    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_5\n    shr-int/lit8 p4, p1, 0x8\n\n    if-lez p4, :cond_6\n\n    int-to-short p1, p4\n\n    goto :goto_2\n\n    :cond_6\n    int-to-short p1, p1\n\n    :goto_2\n    iput-short p1, p3, Lvideo/like/n8n$z;->d:S\n\n    if-lez p2, :cond_7\n\n    const-string p1, "protosize"\n\n    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {p3, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_7\n    return-void\n.end method\n\n.method public final S(ILjava/lang/String;)V\n    .locals 1\n\n    invoke-static {p2}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markClError got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p1, p2, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p2, :cond_1\n\n    const/4 p2, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    check-cast p2, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p2, :cond_2\n\n    const-string v0, "proxyErrCode"\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p2, v0, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    return-void\n.end method\n\n.method public final T(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 1\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markProxyStat got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p2, p1, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p1, :cond_1\n\n    const/4 p1, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p1\n\n    check-cast p1, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p1, :cond_2\n\n    const-string v0, "proxy"\n\n    invoke-virtual {p1, v0, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    return-void\n.end method\n\n.method public final U(ILjava/lang/String;)V\n    .locals 10\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markSessionEnd got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p1, p2, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    iget-object v2, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    const/4 v3, 0x0\n\n    if-nez p2, :cond_1\n\n    move-object p2, v3\n\n    goto :goto_0\n\n    :cond_1\n    invoke-virtual {v2, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    check-cast p2, Lvideo/like/n8n$z;\n\n    :goto_0\n    iget-object v4, v0, Lvideo/like/n8n;->m:Ljava/lang/String;\n\n    iget-object v5, v0, Lvideo/like/n8n;->l:Ljava/util/LinkedHashMap;\n\n    if-nez v4, :cond_2\n\n    goto :goto_1\n\n    :cond_2\n    invoke-virtual {v5, v4}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Lvideo/like/n8n$z;\n\n    :goto_1\n    if-eqz v3, :cond_3\n\n    move-object v4, v3\n\n    goto :goto_2\n\n    :cond_3\n    move-object v4, p2\n\n    :goto_2\n    if-eqz v4, :cond_6\n\n    iget-short v6, v4, Lvideo/like/n8n$z;->g:S\n\n    if-nez v6, :cond_4\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v6\n\n    iget-wide v8, v4, Lvideo/like/n8n$z;->i:J\n\n    sub-long/2addr v6, v8\n\n    long-to-double v6, v6\n\n    const-wide/high16 v8, 0x4024000000000000L    # 10.0\n\n    div-double/2addr v6, v8\n\n    invoke-static {v6, v7}, Ljava/lang/Math;->ceil(D)D\n\n    move-result-wide v6\n\n    double-to-int v6, v6\n\n    int-to-short v6, v6\n\n    iput-short v6, v4, Lvideo/like/n8n$z;->g:S\n\n    :cond_4\n    if-lez p1, :cond_6\n\n    iget-short v6, v4, Lvideo/like/n8n$z;->c:S\n\n    if-gtz v6, :cond_5\n\n    add-int/lit16 p1, p1, 0xc8\n\n    int-to-short p1, p1\n\n    iput-short p1, v4, Lvideo/like/n8n$z;->c:S\n\n    goto :goto_3\n\n    :cond_5\n    const-string v6, "markSessionEnd with final errCode "\n\n    const-string v7, " but already with errCode "\n\n    invoke-static {p1, v6, v7}, Lvideo/like/t23;->z(ILjava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-short v4, v4, Lvideo/like/n8n$z;->c:S\n\n    invoke-static {p1, v4, v1}, Lvideo/like/cz3;->x(Ljava/lang/StringBuilder;ILjava/lang/String;)V\n\n    :cond_6\n    :goto_3\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v6\n\n    iget-wide v8, v0, Lvideo/like/n8n;->g:J\n\n    sub-long/2addr v6, v8\n\n    long-to-int p1, v6\n\n    div-int/lit8 p1, p1, 0x64\n\n    iput p1, v0, Lvideo/like/n8n;->u:I\n\n    new-instance p1, Ljava/util/ArrayList;\n\n    invoke-virtual {v2}, Ljava/util/AbstractMap;->size()I\n\n    move-result v4\n\n    invoke-virtual {v5}, Ljava/util/AbstractMap;->size()I\n\n    move-result v6\n\n    add-int/2addr v6, v4\n\n    invoke-direct {p1, v6}, Ljava/util/ArrayList;-><init>(I)V\n\n    iput-object p1, v0, Lvideo/like/n8n;->b:Ljava/util/ArrayList;\n\n    invoke-virtual {v2}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;\n\n    move-result-object v4\n\n    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z\n\n    iget-object p1, v0, Lvideo/like/n8n;->b:Ljava/util/ArrayList;\n\n    invoke-virtual {v5}, Ljava/util/LinkedHashMap;->values()Ljava/util/Collection;\n\n    move-result-object v4\n\n    invoke-virtual {p1, v4}, Ljava/util/ArrayList;->addAll(Ljava/util/Collection;)Z\n\n    invoke-virtual {v2}, Ljava/util/AbstractMap;->size()I\n\n    move-result p1\n\n    const/4 v2, -0x1\n\n    if-lez p1, :cond_7\n\n    iput-short v2, v0, Lvideo/like/n8n;->d:S\n\n    :cond_7\n    invoke-virtual {v5}, Ljava/util/AbstractMap;->size()I\n\n    move-result p1\n\n    if-lez p1, :cond_8\n\n    iput-short v2, v0, Lvideo/like/n8n;->f:S\n\n    :cond_8\n    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Lvideo/like/ci0;->b()Lvideo/like/rpa;\n\n    move-result-object p1\n\n    if-eqz p1, :cond_a\n\n    invoke-interface {p1}, Lvideo/like/rpa;->y()Z\n\n    move-result v2\n\n    if-eqz v2, :cond_a\n\n    const-string v2, "ip_stack_type_end"\n\n    invoke-interface {p1}, Lvideo/like/rpa;->x()Ljava/lang/String;\n\n    move-result-object v4\n\n    invoke-virtual {v0, v2, v4}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    invoke-interface {p1}, Lvideo/like/rpa;->z()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    if-nez v4, :cond_9\n\n    const-string v4, "ipv6_nat64_prefix_end"\n\n    invoke-virtual {v0, v4, v2}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_9\n    invoke-interface {p1}, Lvideo/like/rpa;->w()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v2\n\n    if-nez v2, :cond_a\n\n    const-string v2, "ipv6_trace_msg_end"\n\n    invoke-virtual {v0, v2, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_a\n    if-nez p2, :cond_b\n\n    if-eqz v3, :cond_e\n\n    :cond_b\n    const/4 p1, 0x0\n\n    :goto_4\n    iget-object v2, v0, Lvideo/like/n8n;->b:Ljava/util/ArrayList;\n\n    invoke-virtual {v2}, Ljava/util/ArrayList;->size()I\n\n    move-result v2\n\n    if-ge p1, v2, :cond_e\n\n    iget-object v2, v0, Lvideo/like/n8n;->b:Ljava/util/ArrayList;\n\n    invoke-virtual {v2, p1}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Lvideo/like/n8n$z;\n\n    if-eqz v2, :cond_c\n\n    invoke-virtual {v2, p2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z\n\n    move-result v4\n\n    if-eqz v4, :cond_c\n\n    int-to-short v2, p1\n\n    iput-short v2, v0, Lvideo/like/n8n;->d:S\n\n    if-nez v3, :cond_d\n\n    goto :goto_5\n\n    :cond_c\n    if-eqz v2, :cond_d\n\n    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z\n\n    move-result v2\n\n    if-eqz v2, :cond_d\n\n    int-to-short p1, p1\n\n    iput-short p1, v0, Lvideo/like/n8n;->f:S\n\n    goto :goto_5\n\n    :cond_d\n    add-int/lit8 p1, p1, 0x1\n\n    goto :goto_4\n\n    :cond_e\n    :goto_5\n    iget-object p1, v0, Lvideo/like/n8n;->z:Ljava/lang/String;\n\n    if-nez p1, :cond_f\n\n    sget-object p1, Lvideo/like/q8n;->g:Lvideo/like/q8n$x;\n\n    invoke-interface {p1}, Lvideo/like/q8n$x;->z()Ljava/lang/String;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/n8n;->z:Ljava/lang/String;\n\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    const-string p2, "reget sessionId when sessionEnd "\n\n    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    iget-object p2, v0, Lvideo/like/n8n;->z:Ljava/lang/String;\n\n    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    :cond_f\n    sget-object p1, Lvideo/like/q8n;->f:Lvideo/like/y4o;\n\n    if-eqz p1, :cond_11\n\n    iget-wide p1, p0, Lvideo/like/q8n;->v:J\n\n    const-wide/16 v2, 0x0\n\n    cmp-long v4, p1, v2\n\n    if-lez v4, :cond_11\n\n    iget-object p1, v0, Lvideo/like/n8n;->b:Ljava/util/ArrayList;\n\n    invoke-virtual {p1}, Ljava/util/ArrayList;->size()I\n\n    move-result p1\n\n    if-nez p1, :cond_10\n\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    const-string p2, "empty session, should be triggered while connection is still connected. NOT SENDING: "\n\n    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I\n\n    iget-object p1, p0, Lvideo/like/q8n;->z:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->decrementAndGet()I\n\n    goto :goto_6\n\n    :cond_10\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    const-string p2, "send stat "\n\n    invoke-direct {p1, p2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget-object p1, Lvideo/like/q8n;->f:Lvideo/like/y4o;\n\n    iget-object p2, v0, Lvideo/like/n8n;->p:Ljava/util/HashMap;\n\n    const v1, 0x42201\n\n    const/4 v2, 0x1\n\n    invoke-virtual {p1, v0, v1, v2, p2}, Lvideo/like/y4o;->c(Lvideo/like/o2g;IZLjava/util/HashMap;)V\n\n    :cond_11\n    :goto_6\n    return-void\n.end method\n\n.method public final V(B)Ljava/lang/String;\n    .locals 12\n\n    iget-boolean v0, p0, Lvideo/like/q8n;->w:Z\n\n    const-wide/16 v1, 0x0\n\n    if-nez v0, :cond_0\n\n    iget-wide v3, p0, Lvideo/like/q8n;->v:J\n\n    cmp-long v0, v3, v1\n\n    if-gtz v0, :cond_0\n\n    const-string p1, ""\n\n    return-object p1\n\n    :cond_0\n    sget-object v0, Lvideo/like/q8n;->h:Lvideo/like/q8n$y;\n\n    invoke-interface {v0}, Lvideo/like/q8n$y;->z()J\n\n    move-result-wide v3\n\n    new-instance v0, Lvideo/like/n8n;\n\n    invoke-direct {v0}, Lvideo/like/n8n;-><init>()V\n\n    new-instance v5, Ljava/lang/StringBuilder;\n\n    const-string v6, "SESSION-"\n\n    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    iget-object v6, p0, Lvideo/like/q8n;->c:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    invoke-virtual {v6}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I\n\n    move-result v6\n\n    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v5\n\n    iget-object v6, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v6, v5, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    sget-object v6, Lvideo/like/q8n;->g:Lvideo/like/q8n$x;\n\n    invoke-interface {v6}, Lvideo/like/q8n$x;->z()Ljava/lang/String;\n\n    move-result-object v6\n\n    iput-object v6, v0, Lvideo/like/n8n;->z:Ljava/lang/String;\n\n    iput-byte p1, v0, Lvideo/like/n8n;->y:B\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v6\n\n    iput-wide v6, v0, Lvideo/like/n8n;->g:J\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v6\n\n    const-wide/16 v8, 0x3e8\n\n    div-long/2addr v6, v8\n\n    long-to-int p1, v6\n\n    iput p1, v0, Lvideo/like/n8n;->h:I\n\n    iget-object p1, p0, Lvideo/like/q8n;->z:Ljava/util/concurrent/atomic/AtomicInteger;\n\n    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicInteger;->incrementAndGet()I\n\n    move-result p1\n\n    int-to-short p1, p1\n\n    iput-short p1, v0, Lvideo/like/n8n;->x:S\n\n    sget-object p1, Lvideo/like/q8n;->e:Landroid/content/Context;\n\n    invoke-static {p1}, Lvideo/like/q8n;->l(Landroid/content/Context;)Ljava/lang/String;\n\n    move-result-object p1\n\n    iput-object p1, v0, Lvideo/like/n8n;->w:Ljava/lang/String;\n\n    iget p1, v0, Lvideo/like/n8n;->h:I\n\n    iput p1, v0, Lvideo/like/n8n;->v:I\n\n    const-string p1, "key_conn_id"\n\n    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-virtual {v0, p1, v3}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    sget-object p1, Lvideo/like/q8n;->e:Landroid/content/Context;\n\n    invoke-static {p1}, Lvideo/like/mnq;->t(Landroid/content/Context;)Z\n\n    move-result p1\n\n    if-eqz p1, :cond_1\n\n    const-string p1, "1"\n\n    goto :goto_0\n\n    :cond_1\n    const-string p1, "0"\n\n    :goto_0\n    const-string v3, "net_stable"\n\n    invoke-virtual {v0, v3, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    const-string p1, "ab_linkd_ip"\n\n    invoke-static {p1}, Lvideo/like/ci0;->a(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string v3, "key_ab_config"\n\n    invoke-virtual {v0, v3, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    iget-wide v3, p0, Lvideo/like/q8n;->x:J\n\n    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string v3, "key_ow_config_version"\n\n    invoke-virtual {v0, v3, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Lvideo/like/ci0;->b()Lvideo/like/rpa;\n\n    move-result-object p1\n\n    if-eqz p1, :cond_3\n\n    invoke-interface {p1}, Lvideo/like/rpa;->y()Z\n\n    move-result v3\n\n    if-eqz v3, :cond_3\n\n    const-string v3, "ip_stack_type"\n\n    invoke-interface {p1}, Lvideo/like/rpa;->x()Ljava/lang/String;\n\n    move-result-object v4\n\n    invoke-virtual {v0, v3, v4}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    invoke-interface {p1}, Lvideo/like/rpa;->z()Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v4\n\n    if-nez v4, :cond_2\n\n    const-string v4, "ipv6_nat64_prefix"\n\n    invoke-virtual {v0, v4, v3}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    invoke-interface {p1}, Lvideo/like/rpa;->w()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v3\n\n    if-nez v3, :cond_3\n\n    const-string v3, "ipv6_trace_msg"\n\n    invoke-virtual {v0, v3, p1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_3\n    iget-wide v3, p0, Lvideo/like/q8n;->a:J\n\n    cmp-long p1, v3, v1\n\n    if-lez p1, :cond_5\n\n    iget-wide v6, p0, Lvideo/like/q8n;->b:J\n\n    cmp-long p1, v6, v3\n\n    if-lez p1, :cond_5\n\n    iget-wide v10, p0, Lvideo/like/q8n;->v:J\n\n    cmp-long p1, v6, v10\n\n    if-gez p1, :cond_4\n\n    goto :goto_1\n\n    :cond_4\n    invoke-static {v3, v4, v10, v11}, Ljava/lang/Math;->max(JJ)J\n\n    move-result-wide v3\n\n    sub-long/2addr v6, v3\n\n    div-long/2addr v6, v8\n\n    long-to-int p1, v6\n\n    iput p1, v0, Lvideo/like/n8n;->c:I\n\n    :goto_1\n    iput-wide v1, p0, Lvideo/like/q8n;->a:J\n\n    :cond_5\n    iput-wide v1, p0, Lvideo/like/q8n;->b:J\n\n    return-object v5\n.end method\n\n.method public final W(ILjava/lang/String;)V\n    .locals 1\n\n    invoke-static {p2}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markTlsError got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p1, p2, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p2, :cond_1\n\n    const/4 p2, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    check-cast p2, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p2, :cond_2\n\n    const-string v0, "tlsErrCode"\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p2, v0, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    return-void\n.end method\n\n.method public final X(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 1\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markTlsSNI got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p2, p1, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p1, :cond_1\n\n    const/4 p1, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p1}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p1\n\n    check-cast p1, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p1, :cond_3\n\n    if-nez p2, :cond_2\n\n    const-string p2, ""\n\n    :cond_2\n    const-string v0, "sni"\n\n    invoke-virtual {p1, v0, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_3\n    return-void\n.end method\n\n.method public final Y(ILjava/lang/String;)V\n    .locals 1\n\n    invoke-static {p2}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markWsError got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p1, p2, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p2, :cond_1\n\n    const/4 p2, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    check-cast p2, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p2, :cond_2\n\n    const-string v0, "wsErrCode"\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p2, v0, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    return-void\n.end method\n\n.method public final Z()V\n    .locals 2\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v0\n\n    iput-wide v0, p0, Lvideo/like/q8n;->a:J\n\n    return-void\n.end method\n\n.method public final a0()V\n    .locals 2\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v0\n\n    iput-wide v0, p0, Lvideo/like/q8n;->b:J\n\n    return-void\n.end method\n\n.method public final b0(Ljava/lang/String;B)V\n    .locals 5\n\n    if-eqz p1, :cond_2\n\n    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", sessionType is "\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_1\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v3, "updateSessionType got null sessionStat, key is "\n\n    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_1\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    const-string v4, "updateSessionType key is "\n\n    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    iput-byte p2, v0, Lvideo/like/n8n;->y:B\n\n    :cond_2\n    :goto_0\n    return-void\n.end method\n\n.method public final i(Ljava/lang/String;)V\n    .locals 5\n\n    if-eqz p1, :cond_2\n\n    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, ", msg is 1"\n\n    const-string v2, "SessionStatManager"\n\n    if-nez v0, :cond_1\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v3, "addReconnectInfo got null sessionStat, key is "\n\n    invoke-direct {v0, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->z(Ljava/lang/String;Ljava/lang/String;)I\n\n    return-void\n\n    :cond_1\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    const-string v4, "updateSessionType key is "\n\n    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v2, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const-string p1, "key_reconnect_info"\n\n    const-string v1, "1"\n\n    invoke-virtual {v0, p1, v1}, Lvideo/like/n8n;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    :goto_0\n    return-void\n.end method\n\n.method public final j(Ljava/lang/String;Ljava/lang/String;)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "addStatExtra got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p2, p1, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p1, v0, Lvideo/like/n8n;->l:Ljava/util/LinkedHashMap;\n\n    iget-object v0, v0, Lvideo/like/n8n;->m:Ljava/lang/String;\n\n    invoke-virtual {p1, v0}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p1\n\n    check-cast p1, Lvideo/like/n8n$z;\n\n    if-nez p1, :cond_1\n\n    const-string p1, "addStatExtra got null statItem for lbs? false,key: login_security, value: "\n\n    invoke-static {p1, p2, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_1\n    const-string v0, "login_security"\n\n    invoke-virtual {p1, v0, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n.end method\n\n.method public final q(ILjava/lang/String;)V\n    .locals 1\n\n    invoke-static {p2}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iget-object v0, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p2}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    if-nez v0, :cond_0\n\n    const-string p1, "markClError got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p1, p2, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    const-string v0, "SessionStatManager"\n\n    invoke-static {p1, p2, v0}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    iget-object p2, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    if-nez p2, :cond_1\n\n    const/4 p2, 0x0\n\n    goto :goto_0\n\n    :cond_1\n    iget-object v0, v0, Lvideo/like/n8n;->j:Ljava/util/LinkedHashMap;\n\n    invoke-virtual {v0, p2}, Ljava/util/LinkedHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p2\n\n    check-cast p2, Lvideo/like/n8n$z;\n\n    :goto_0\n    if-eqz p2, :cond_2\n\n    const-string v0, "clErrCode"\n\n    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p2, v0, p1}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_2\n    return-void\n.end method\n\n.method public final r(Ljava/lang/String;)V\n    .locals 5\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string v0, "markConnCancel got null sessionStat, key is "\n\n    const-string v2, ", fg is "\n\n    invoke-static {v0, p1, v2}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean v0, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, v0, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object v0\n\n    if-nez v0, :cond_1\n\n    const-string v0, "markConnCancel got null lbsStatItem for "\n\n    invoke-static {v0, p1, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_1\n    iget-short p1, v0, Lvideo/like/n8n$z;->c:S\n\n    if-nez p1, :cond_2\n\n    const/16 p1, 0x66\n\n    iput-short p1, v0, Lvideo/like/n8n$z;->c:S\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v1\n\n    iget-wide v3, v0, Lvideo/like/n8n$z;->i:J\n\n    sub-long/2addr v1, v3\n\n    long-to-double v1, v1\n\n    const-wide/high16 v3, 0x4024000000000000L    # 10.0\n\n    div-double/2addr v1, v3\n\n    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D\n\n    move-result-wide v1\n\n    double-to-int p1, v1\n\n    int-to-short p1, p1\n\n    iput-short p1, v0, Lvideo/like/n8n$z;->g:S\n\n    :cond_2\n    return-void\n.end method\n\n.method public final s(Ljava/lang/String;B)V\n    .locals 5\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markConnError got null sessionStat, key is "\n\n    const-string v0, ", fg is "\n\n    invoke-static {p2, p1, v0}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object v0\n\n    if-nez v0, :cond_1\n\n    const-string p2, "markConnError got null statItem for "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_1\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v1\n\n    iget-wide v3, v0, Lvideo/like/n8n$z;->i:J\n\n    sub-long/2addr v1, v3\n\n    long-to-double v1, v1\n\n    const-wide/high16 v3, 0x4024000000000000L    # 10.0\n\n    div-double/2addr v1, v3\n\n    invoke-static {v1, v2}, Ljava/lang/Math;->ceil(D)D\n\n    move-result-wide v1\n\n    double-to-int p1, v1\n\n    int-to-short p1, p1\n\n    iput-short p1, v0, Lvideo/like/n8n$z;->g:S\n\n    int-to-short p1, p2\n\n    iput-short p1, v0, Lvideo/like/n8n$z;->c:S\n\n    return-void\n.end method\n\n.method public final t(Ljava/lang/String;BB)V\n    .locals 8\n\n    invoke-static {p1}, Lvideo/like/q8n;->m(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    iget-object v1, p0, Lvideo/like/q8n;->y:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/n8n;\n\n    const-string v1, "SessionStatManager"\n\n    if-nez v0, :cond_0\n\n    const-string p2, "markConnProc got null sessionStat, key is "\n\n    const-string p3, ", fg is "\n\n    invoke-static {p2, p1, p3}, Lvideo/like/bi0;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    move-result-object p1\n\n    iget-boolean p2, p0, Lvideo/like/q8n;->w:Z\n\n    invoke-static {p1, p2, v1}, Lvideo/like/oy;->x(Ljava/lang/StringBuilder;ZLjava/lang/String;)V\n\n    return-void\n\n    :cond_0\n    invoke-static {v0, p1}, Lvideo/like/q8n;->n(Lvideo/like/n8n;Ljava/lang/String;)Lvideo/like/n8n$z;\n\n    move-result-object v2\n\n    if-eqz p1, :cond_1\n\n    const-string v3, "LBS-"\n\n    invoke-virtual {p1, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z\n\n    move-result v3\n\n    if-eqz v3, :cond_1\n\n    const/4 v3, 0x1\n\n    goto :goto_0\n\n    :cond_1\n    const/4 v3, 0x0\n\n    :goto_0\n    if-nez v2, :cond_2\n\n    const-string p2, "markConnProc got null statItem for "\n\n    invoke-static {p2, p1, v1}, Lvideo/like/d2m;->u(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    return-void\n\n    :cond_2\n    int-to-short v1, p2\n\n    iput-short v1, v2, Lvideo/like/n8n$z;->d:S\n\n    const/4 v1, 0x5\n\n    if-ne p2, v1, :cond_4\n\n    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J\n\n    move-result-wide v4\n\n    iget-wide v6, v2, Lvideo/like/n8n$z;->i:J\n\n    sub-long/2addr v4, v6\n\n    long-to-double v4, v4\n\n    const-wide/high16 v6, 0x4024000000000000L    # 10.0\n\n    div-double/2addr v4, v6\n\n    invoke-static {v4, v5}, Ljava/lang/Math;->ceil(D)D\n\n    move-result-wide v4\n\n    double-to-int p2, v4\n\n    int-to-short p2, p2\n\n    iput-short p2, v2, Lvideo/like/n8n$z;->g:S\n\n    if-eqz v3, :cond_3\n\n    iput-object p1, v0, Lvideo/like/n8n;->k:Ljava/lang/String;\n\n    goto :goto_1\n\n    :cond_3\n    iput-object p1, v0, Lvideo/like/n8n;->m:Ljava/lang/String;\n\n    :cond_4\n    :goto_1\n    const/4 p1, -0x1\n\n    if-eq p3, p1, :cond_5\n\n    const-string p1, "key_encrypt"\n\n    invoke-static {p3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {v2, p1, p2}, Lvideo/like/n8n$z;->x(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_5\n    return-void\n.end method\n~~~\n\n## smali_classes6/video/like/u2l.smali\nConcrete e5b implementor: False\n~~~smali\n.class public abstract Lvideo/like/u2l;\n.super Ljava/lang/Object;\n\n\n# annotations\n.annotation system Ldalvik/annotation/Signature;\n    value = {\n        "<E::",\n        "Lvideo/like/k5b;",\n        ">",\n        "Ljava/lang/Object;"\n    }\n.end annotation\n\n\n# static fields\n.field public static final KEY_DYNAMIC_RESEND:S = 0x0s\n\n.field public static final KEY_ENSURE_FLAGS:S = 0xas\n\n.field public static final KEY_IPC_REQ_HIS:S = 0x8s\n\n.field public static final KEY_IPC_REQ_IN_MS:S = 0x4s\n\n.field public static final KEY_IPC_REQ_OUT_MS:S = 0x5s\n\n.field public static final KEY_IPC_RES_HIS:S = 0x9s\n\n.field public static final KEY_IPC_RES_IN_MS:S = 0x6s\n\n.field public static final KEY_IPC_RES_OUT_MS:S = 0x7s\n\n.field public static final KEY_RCV_CHAN:S = 0x3s\n\n.field public static final KEY_RETRY_FLAGS:S = 0xbs\n\n.field public static final KEY_SEND_HIS:S = 0x2s\n\n.field public static final KEY_TIME_CONNECT:S = 0x1s\n\n.field private static final TAG:Ljava/lang/String; = "ProttocolBaseCallback"\n\n\n# instance fields\n.field private extraMap:Ljava/util/HashMap;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "Ljava/util/HashMap<",\n            "Ljava/lang/Short;",\n            "Ljava/lang/String;",\n            ">;"\n        }\n    .end annotation\n.end field\n\n.field private mNewInstance:Lvideo/like/k5b;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "TE;"\n        }\n    .end annotation\n.end field\n\n.field private mOldInstance:Lvideo/like/k5b;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "TE;"\n        }\n    .end annotation\n.end field\n\n.field private mResClass:Ljava/lang/Class;\n\n\n# direct methods\n.method public constructor <init>()V\n    .locals 1\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    new-instance v0, Ljava/util/HashMap;\n\n    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V\n\n    iput-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    return-void\n.end method\n\n.method public static getTargetActualTypeArgument(Ljava/lang/Class;)Ljava/lang/Class;\n    .locals 3\n\n    invoke-virtual {p0}, Ljava/lang/Class;->getGenericSuperclass()Ljava/lang/reflect/Type;\n\n    move-result-object p0\n\n    const/4 v0, 0x0\n\n    if-nez p0, :cond_0\n\n    return-object v0\n\n    :cond_0\n    instance-of v1, p0, Ljava/lang/reflect/ParameterizedType;\n\n    if-eqz v1, :cond_1\n\n    check-cast p0, Ljava/lang/reflect/ParameterizedType;\n\n    invoke-interface {p0}, Ljava/lang/reflect/ParameterizedType;->getActualTypeArguments()[Ljava/lang/reflect/Type;\n\n    move-result-object p0\n\n    const/4 v1, 0x0\n\n    aget-object p0, p0, v1\n\n    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;\n\n    move-result-object p0\n\n    const-string v1, " "\n\n    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;\n\n    move-result-object p0\n\n    const/4 v1, 0x1\n\n    aget-object p0, p0, v1\n\n    :try_start_0\n    invoke-static {p0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;\n\n    move-result-object p0\n    :try_end_0\n    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object p0\n\n    :catch_0\n    move-exception p0\n\n    const-string v1, "ProttocolBaseCallback"\n\n    const-string v2, "getTargetActualTypeArgument failed "\n\n    invoke-static {v1, v2, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    :cond_1\n    return-object v0\n.end method\n\n\n# virtual methods\n.method public appendExtra(SLjava/lang/String;)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object v1\n\n    invoke-virtual {v0, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Ljava/lang/String;\n\n    if-nez v0, :cond_0\n\n    const-string v0, ""\n\n    goto :goto_0\n\n    :cond_0\n    const-string v1, "|"\n\n    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    :goto_0\n    invoke-static {v0, p2}, Lvideo/like/j90;->z(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p2\n\n    iget-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object p1\n\n    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    return-void\n.end method\n\n.method public createNewInstance()Lvideo/like/k5b;\n    .locals 3\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "()TE;"\n        }\n    .end annotation\n\n    const-string v0, "IProtocol.newInstance instantiation fail "\n\n    const-string v1, "ProttocolBaseCallback"\n\n    iget-object v2, p0, Lvideo/like/u2l;->mResClass:Ljava/lang/Class;\n\n    if-nez v2, :cond_0\n\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v2\n\n    invoke-static {v2}, Lvideo/like/u2l;->getTargetActualTypeArgument(Ljava/lang/Class;)Ljava/lang/Class;\n\n    move-result-object v2\n\n    iput-object v2, p0, Lvideo/like/u2l;->mResClass:Ljava/lang/Class;\n\n    :cond_0\n    iget-object v2, p0, Lvideo/like/u2l;->mResClass:Ljava/lang/Class;\n\n    if-eqz v2, :cond_1\n\n    :try_start_0\n    invoke-virtual {v2}, Ljava/lang/Class;->newInstance()Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Lvideo/like/k5b;\n    :try_end_0\n    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_2\n    .catch Ljava/lang/InstantiationException; {:try_start_0 .. :try_end_0} :catch_1\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object v2\n\n    :catch_0\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    goto :goto_0\n\n    :catch_1\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v2\n\n    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-virtual {v0, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    goto :goto_0\n\n    :catch_2\n    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;\n\n    move-result-object v0\n\n    const-string v2, "IProtocol.newInstance illegal access "\n\n    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v1, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    :cond_1\n    :goto_0\n    const/4 v0, 0x0\n\n    return-object v0\n.end method\n\n.method public getExtra(S)Ljava/lang/String;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object p1\n\n    invoke-virtual {v0, p1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object p1\n\n    check-cast p1, Ljava/lang/String;\n\n    return-object p1\n.end method\n\n.method public getExtras()Ljava/util/HashMap;\n    .locals 1\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "()",\n            "Ljava/util/HashMap<",\n            "Ljava/lang/Short;",\n            "Ljava/lang/String;",\n            ">;"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    return-object v0\n.end method\n\n.method public getExtrasJson()Ljava/lang/String;\n    .locals 5\n\n    new-instance v0, Lorg/json/JSONObject;\n\n    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V\n\n    iget-object v1, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    invoke-virtual {v1}, Ljava/util/HashMap;->entrySet()Ljava/util/Set;\n\n    move-result-object v1\n\n    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;\n\n    move-result-object v1\n\n    :goto_0\n    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v2\n\n    if-eqz v2, :cond_0\n\n    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Ljava/util/Map$Entry;\n\n    :try_start_0\n    invoke-interface {v2}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;\n\n    move-result-object v3\n\n    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-interface {v2}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;\n\n    move-result-object v2\n\n    invoke-virtual {v0, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n    :try_end_0\n    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0\n\n    goto :goto_0\n\n    :catch_0\n    move-exception v2\n\n    const-string v3, "ProttocolBaseCallback"\n\n    const-string v4, "getExtrasJson error"\n\n    invoke-static {v3, v4, v2}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    goto :goto_0\n\n    :cond_0\n    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final getNewInstance()Lvideo/like/k5b;\n    .locals 2\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "()TE;"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/u2l;->mNewInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_0\n\n    iput-object v0, p0, Lvideo/like/u2l;->mOldInstance:Lvideo/like/k5b;\n\n    const/4 v1, 0x0\n\n    iput-object v1, p0, Lvideo/like/u2l;->mNewInstance:Lvideo/like/k5b;\n\n    return-object v0\n\n    :cond_0\n    invoke-virtual {p0}, Lvideo/like/u2l;->createNewInstance()Lvideo/like/k5b;\n\n    move-result-object v0\n\n    iput-object v0, p0, Lvideo/like/u2l;->mOldInstance:Lvideo/like/k5b;\n\n    return-object v0\n.end method\n\n.method public final getResClzName()Ljava/lang/String;\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/u2l;->mNewInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/u2l;->mOldInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_1\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n\n    :cond_1\n    invoke-virtual {p0}, Lvideo/like/u2l;->createNewInstance()Lvideo/like/k5b;\n\n    move-result-object v0\n\n    iput-object v0, p0, Lvideo/like/u2l;->mNewInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_2\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Class;->getCanonicalName()Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n\n    :cond_2\n    const-string v0, "ProttocolBaseCallback"\n\n    const-string v1, "ProtocolBaseCallback getResClzName failed"\n\n    invoke-static {v0, v1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, 0x0\n\n    return-object v0\n.end method\n\n.method public final getResUri()I\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/u2l;->mNewInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_0\n\n    invoke-interface {v0}, Lvideo/like/k5b;->uri()I\n\n    move-result v0\n\n    return v0\n\n    :cond_0\n    iget-object v0, p0, Lvideo/like/u2l;->mOldInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_1\n\n    invoke-interface {v0}, Lvideo/like/k5b;->uri()I\n\n    move-result v0\n\n    return v0\n\n    :cond_1\n    invoke-virtual {p0}, Lvideo/like/u2l;->createNewInstance()Lvideo/like/k5b;\n\n    move-result-object v0\n\n    iput-object v0, p0, Lvideo/like/u2l;->mNewInstance:Lvideo/like/k5b;\n\n    if-eqz v0, :cond_2\n\n    invoke-interface {v0}, Lvideo/like/k5b;->uri()I\n\n    move-result v0\n\n    return v0\n\n    :cond_2\n    const-string v0, "ProttocolBaseCallback"\n\n    const-string v1, "ProtocolBaseCallback getResUri failed"\n\n    invoke-static {v0, v1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, -0x1\n\n    return v0\n.end method\n\n.method public putExtra(SLjava/lang/String;)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    invoke-static {p1}, Ljava/lang/Short;->valueOf(S)Ljava/lang/Short;\n\n    move-result-object p1\n\n    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    return-void\n.end method\n\n.method public putExtras(Ljava/util/HashMap;)V\n    .locals 1\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Ljava/util/HashMap<",\n            "Ljava/lang/Short;",\n            "Ljava/lang/String;",\n            ">;)V"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lvideo/like/u2l;->extraMap:Ljava/util/HashMap;\n\n    invoke-virtual {v0, p1}, Ljava/util/HashMap;->putAll(Ljava/util/Map;)V\n\n    return-void\n.end method\n~~~\n\n## Java video/like/asa.java\n~~~java\npackage video.like;

import java.net.InetSocketAddress;
import java.util.Map;

/* loaded from: classes6.dex */
public interface asa extends e5b {

    public interface z {
    }

    void D0(boolean z2);

    void E(boolean z2);

    int F();

    void I1(boolean z2);

    void J1(String str);

    int K1();

    void L1(a43 a43Var);

    Map<String, String> M1();

    void N1(int[] iArr);

    void O1(int[] iArr, int[] iArr2);

    boolean P1();

    void Q1(y4o y4oVar);

    boolean R1(qmm qmmVar);

    void S1(int i);

    void T1(fda fdaVar);

    void U1(cas casVar);

    void V1(k5e k5eVar);

    long W0();

    void W1(boolean z2);

    void X1(dsa dsaVar);

    void Y1(int[] iArr);

    void Z1(String str, fda fdaVar);

    void a2(int i);

    void b2(dsa dsaVar);

    void c2(t2i t2iVar);

    InetSocketAddress d2();

    void disconnect();

    int f1();

    void r1(int[] iArr);

    int u();

    long w1();

    long x0();
}
\n~~~\n\n## Java video/like/bds.java\n~~~java\npackage video.like;

import j$.util.Objects;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* loaded from: classes6.dex */
public final class bds {
    private static final int z = (int) TimeUnit.MINUTES.toMillis(5);
    private static int y = 0;

    /* renamed from: x, reason: collision with root package name */
    private static int f11480x = 0;
    private static int w = 0;
    private static int v = 3;

    public static void v(Map<String, Integer> map) {
        Objects.toString(map);
        y = 0;
        f11480x = 0;
        w = 0;
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if ("2G".equalsIgnoreCase(entry.getKey())) {
                        Integer value = entry.getValue();
                        y = value instanceof Integer ? value.intValue() : 0;
                    } else if ("3G".equalsIgnoreCase(entry.getKey())) {
                        Integer value2 = entry.getValue();
                        f11480x = value2 instanceof Integer ? value2.intValue() : 0;
                    } else if ("4G".equalsIgnoreCase(entry.getKey())) {
                        Integer value3 = entry.getValue();
                        if (value3 instanceof Integer) {
                            value3.intValue();
                        }
                    } else if ("WIFI".equalsIgnoreCase(entry.getKey())) {
                        Integer value4 = entry.getValue();
                        w = value4 instanceof Integer ? value4.intValue() : 0;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void w(int i) {
        v = i;
    }

    public static int x() {
        int i = v;
        if (i == 2) {
            return 20000;
        }
        return i == 3 ? 15000 : 10000;
    }

    public static int y() {
        int i = v;
        if (i == 2) {
            return 25000;
        }
        return i == 3 ? 20000 : 8000;
    }

    public static int z(boolean z2) {
        if (z2) {
            return x();
        }
        int i = v;
        int i2 = z;
        if (i == 2) {
            int i3 = y;
            if (i3 <= 0) {
                i3 = 20000;
            }
            return Math.min(i2, i3);
        }
        if (i == 3) {
            int i4 = f11480x;
            if (i4 <= 0) {
                i4 = 15000;
            }
            return Math.min(i2, i4);
        }
        int i5 = w;
        if (i5 <= 0) {
            i5 = 10000;
        }
        return Math.min(i2, i5);
    }
}
\n~~~\n\n## Java video/like/cas.java\n~~~java\npackage video.like;

import android.annotation.SuppressLint;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ContentValues;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.sdk.config.SDKUserData;
import com.yy.sdk.proto.lbs.LoginLbsAuthType;
import com.yysdk.mobile.venus.VenusCommonDefined;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import com.yysdk.mobile.vpsdk.render.RenderCollectInfo;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.InetSocketAddress;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import m.x.common.utils.Utils;
import org.json.JSONObject;
import sg.bigo.core.eventbus.BroadcastBus;
import sg.bigo.core.pref.MultiprocessSharedPreferences;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.config.CommonSettings;
import sg.bigo.live.manager.setting.ISettingManager;
import sg.bigo.live.manager.statistic.IStatisticManager;
import sg.bigo.live.uid.Uid;
import sg.bigo.mmkv.wrapper.SingleMMKVSharedPreferences;
import sg.bigo.sdk.network.extra.NetworkReceiver;
import sg.bigo.sdk.network.linkd.PushPingJobService;
import sg.bigo.titan.y;
import video.like.asa;
import video.like.chb;
import video.like.q8n;
import video.like.qbl;
import video.like.std;
import video.like.xto;

/* loaded from: classes3.dex */
public final class cas extends chb.z implements dsa, asa.z, r3b, doh {
    private static final long A = TimeUnit.SECONDS.toMillis(5);
    public static long B = -1;
    public static long C = -1;
    private static int D = 3;
    private static int E = 4;
    private static long F;
    private static long G;
    public static int t;
    private ira b;
    private y4o c;
    private asa d;
    private k5e f;
    private w1b g;
    private final iy1 j;
    private volatile boolean k;
    private boolean l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f11850m;
    private y.C1237y n;
    private Runnable o;
    private Runnable p;
    private AtomicBoolean q;

    /* renamed from: r, reason: collision with root package name */
    private Runnable f11851r;

    /* renamed from: s, reason: collision with root package name */
    private boolean f11852s;
    private asa u;
    private u1i w;

    /* renamed from: x, reason: collision with root package name */
    private Context f11853x;
    private pl3 y;
    private hbs z;
    private Handler v = rh4.v();
    private boolean h = false;
    private boolean i = false;

    final class a implements fda {
        final /* synthetic */ cas u;
        final /* synthetic */ Map v;
        final /* synthetic */ String w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f11854x;
        final /* synthetic */ String y;
        final /* synthetic */ zua z;

        a(String str, String str2, String str3, Map map, zua zuaVar, cas casVar) {
            this.u = casVar;
            this.z = zuaVar;
            this.y = str;
            this.f11854x = str2;
            this.w = str3;
            this.v = map;
        }

        @Override // video.like.fda
        public final void onResult(Bundle bundle) {
            this.u.b1(false, false, !r7.f11850m);
            try {
                this.z.z4();
            } catch (RemoteException unused) {
            }
            cas.w0(this.y, this.f11854x, this.w, this.v, this.z, this.u);
        }
    }

    final class b implements Runnable {
        final /* synthetic */ int w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f11855x;
        final /* synthetic */ String y;
        final /* synthetic */ zua z;

        b(zua zuaVar, String str, String str2, int i) {
            this.z = zuaVar;
            this.y = str;
            this.f11855x = str2;
            this.w = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.c0(cas.this, this.z, this.y, this.f11855x, (short) this.w);
        }
    }

    final class c implements Runnable {
        final /* synthetic */ byte b;
        final /* synthetic */ int c;
        final /* synthetic */ boolean d;
        final /* synthetic */ int u;
        final /* synthetic */ int v;
        final /* synthetic */ boolean w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ byte[] f11856x;
        final /* synthetic */ long y;
        final /* synthetic */ zua z;

        c(zua zuaVar, long j, byte[] bArr, boolean z, int i, int i2, byte b, int i3, boolean z2) {
            this.z = zuaVar;
            this.y = j;
            this.f11856x = bArr;
            this.w = z;
            this.v = i;
            this.u = i2;
            this.b = b;
            this.c = i3;
            this.d = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.X(cas.this, this.z, this.y, this.f11856x, (byte) 2, this.w, false, this.v, this.u, this.b, this.c, this.d);
        }
    }

    final class d implements Runnable {
        final /* synthetic */ int b;
        final /* synthetic */ byte c;
        final /* synthetic */ int d;
        final /* synthetic */ boolean f;
        final /* synthetic */ int u;
        final /* synthetic */ boolean v;
        final /* synthetic */ byte w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ byte[] f11857x;
        final /* synthetic */ long y;
        final /* synthetic */ zua z;

        d(zua zuaVar, long j, byte[] bArr, byte b, boolean z, int i, int i2, byte b2, int i3, boolean z2) {
            this.z = zuaVar;
            this.y = j;
            this.f11857x = bArr;
            this.w = b;
            this.v = z;
            this.u = i;
            this.b = i2;
            this.c = b2;
            this.d = i3;
            this.f = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.X(cas.this, this.z, this.y, this.f11857x, this.w, false, this.v, this.u, this.b, this.c, this.d, this.f);
        }
    }

    final class e implements Runnable {
        final /* synthetic */ zua z;

        e(zua zuaVar) {
            this.z = zuaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.S(cas.this, this.z);
        }
    }

    final class f implements Runnable {
        final /* synthetic */ int w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f11858x;
        final /* synthetic */ byte[] y;
        final /* synthetic */ zua z;

        f(zua zuaVar, byte[] bArr, int i, int i2) {
            this.z = zuaVar;
            this.y = bArr;
            this.f11858x = i;
            this.w = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.this.X0(LoginLbsAuthType.IM_PIN, this.z, this.y, 0L, wg3.z(new StringBuilder(), this.f11858x, ""), "", (short) 0, -1, (byte) 8, this.f11858x, this.w, (byte) 0, 0, false);
        }
    }

    final class g implements Runnable {
        final /* synthetic */ int w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f11859x;
        final /* synthetic */ byte[] y;
        final /* synthetic */ zua z;

        g(zua zuaVar, byte[] bArr, int i, int i2) {
            this.z = zuaVar;
            this.y = bArr;
            this.f11859x = i;
            this.w = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.this.X0(LoginLbsAuthType.SECURITY_VERIFY_PIN_CODE, this.z, this.y, 0L, wg3.z(new StringBuilder(), this.f11859x, ""), "", (short) 0, -1, (byte) 8, this.f11859x, this.w, (byte) 0, 0, false);
        }
    }

    final class h implements Runnable {
        final /* synthetic */ String b;
        final /* synthetic */ int c;
        final /* synthetic */ byte d;
        final /* synthetic */ int f;
        final /* synthetic */ String[] u;
        final /* synthetic */ String[] v;
        final /* synthetic */ boolean w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ long f11860x;
        final /* synthetic */ byte[] y;
        final /* synthetic */ zua z;

        h(zua zuaVar, byte[] bArr, long j, boolean z, String[] strArr, String[] strArr2, String str, int i, byte b, int i2) {
            this.z = zuaVar;
            this.y = bArr;
            this.f11860x = j;
            this.w = z;
            this.v = strArr;
            this.u = strArr2;
            this.b = str;
            this.c = i;
            this.d = b;
            this.f = i2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.r0(cas.this, this.z, this.y, this.f11860x, this.w, this.v, this.u, this.b, this.c, this.d, this.f);
        }
    }

    final class i implements Runnable {
        final /* synthetic */ zua v;
        final /* synthetic */ byte[] w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f11861x;
        final /* synthetic */ String y;
        final /* synthetic */ String z;

        i(String str, String str2, String str3, byte[] bArr, zua zuaVar) {
            this.z = str;
            this.y = str2;
            this.f11861x = str3;
            this.w = bArr;
            this.v = zuaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.o0(cas.this, this.z, this.y, this.f11861x, this.w, this.v);
        }
    }

    final class j implements Runnable {
        final /* synthetic */ int w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f11862x;
        final /* synthetic */ String y;
        final /* synthetic */ zua z;

        j(zua zuaVar, String str, String str2, int i) {
            this.z = zuaVar;
            this.y = str;
            this.f11862x = str2;
            this.w = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.U(cas.this, this.z, this.y, this.f11862x, this.w);
        }
    }

    final class k implements fda {
        final /* synthetic */ String z;

        k(String str) {
            this.z = str;
        }

        @Override // video.like.fda
        public final void onResult(Bundle bundle) {
            cas.this.q.set(false);
            lme.d(bundle.getInt("result_code", 12), this.z);
        }
    }

    final class l implements Runnable {
        l() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas casVar = cas.this;
            if (casVar.y.u().z() || casVar.f11852s) {
                return;
            }
            casVar.u.disconnect();
        }
    }

    final class m implements fda {
        final /* synthetic */ String y;
        final /* synthetic */ ada z;

        m(ada adaVar, String str) {
            this.z = adaVar;
            this.y = str;
        }

        @Override // video.like.fda
        public final void onResult(Bundle bundle) {
            int i = bundle.getInt("result_code", 0);
            ada adaVar = this.z;
            try {
                if (i == 200) {
                    adaVar.Z7(false);
                } else if (i != 409) {
                    adaVar.Ve(i);
                } else {
                    adaVar.Z7(true);
                }
            } catch (RemoteException unused) {
            }
            lme.d(i, this.y);
        }
    }

    final class n implements Runnable {
        final /* synthetic */ zua v;
        final /* synthetic */ int w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f11863x;
        final /* synthetic */ int y;
        final /* synthetic */ String z;

        n(String str, int i, String str2, int i2, zua zuaVar) {
            this.z = str;
            this.y = i;
            this.f11863x = str2;
            this.w = i2;
            this.v = zuaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.l0(cas.this, this.z, this.y, this.f11863x, this.w, this.v);
        }
    }

    final class o implements Runnable {
        final /* synthetic */ zua u;
        final /* synthetic */ int v;
        final /* synthetic */ String w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f11864x;
        final /* synthetic */ int y;
        final /* synthetic */ String z;

        o(String str, int i, String str2, String str3, int i2, zua zuaVar) {
            this.z = str;
            this.y = i;
            this.f11864x = str2;
            this.w = str3;
            this.v = i2;
            this.u = zuaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.i0(cas.this, this.z, this.y, this.f11864x, this.w, this.v, this.u);
        }
    }

    final class p implements Runnable {
        final /* synthetic */ boolean z;

        p(boolean z) {
            this.z = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context unused = cas.this.f11853x;
            MultiprocessSharedPreferences.z("c_w_f_n").edit().putBoolean("key_xcp_enable", this.z).apply();
        }
    }

    class q implements Runnable {
        private zua z;

        public q(zua zuaVar) {
            this.z = zuaVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas casVar = cas.this;
            casVar.k = false;
            casVar.H1(this.z, false, 13, null);
        }
    }

    final class u implements Runnable {
        u() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.this.M2("onConstruct");
        }
    }

    final class v implements Runnable {
        v() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.f0(cas.this);
        }
    }

    final class w implements Runnable {
        final /* synthetic */ o7b z;

        final class z implements fda {
            z() {
            }

            @Override // video.like.fda
            public final void onResult(Bundle bundle) {
                w wVar = w.this;
                cas.f0(cas.this);
                o7b o7bVar = wVar.z;
                if (o7bVar != null) {
                    try {
                        o7bVar.w();
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        w(o7b o7bVar) {
            this.z = o7bVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas.this.u.T1(new z());
        }
    }

    final class x implements Runnable {
        x() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            cas casVar = cas.this;
            if (casVar.w != null) {
                casVar.w.b(null);
                casVar.w.c();
            }
            casVar.i = false;
        }
    }

    final class y implements q8n.y {
        y() {
        }

        @Override // video.like.q8n.y
        public final long z() {
            return cas.this.f.v();
        }
    }

    final class z implements q8n.x {
        @Override // video.like.q8n.x
        public final String z() {
            return r8n.v();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public cas(Context context) {
        iy1 iy1Var = new iy1();
        this.j = iy1Var;
        this.k = false;
        this.l = false;
        this.f11850m = true;
        this.o = new x();
        this.q = new AtomicBoolean(false);
        this.f11851r = new l();
        Context applicationContext = context.getApplicationContext();
        this.f11853x = applicationContext;
        hbs hbsVar = new hbs(applicationContext);
        this.z = hbsVar;
        pl3 pl3Var = new pl3(applicationContext, hbsVar);
        this.y = pl3Var;
        t = hbsVar.D();
        e6b.x(context);
        bl0 bl0Var = new bl0(13, (short) 4631, null, true, true, 3, true, (short) 256, "video.like.visitor.android", pl3Var, new a23(), true);
        std.z zVar = new std.z();
        zVar.y(new jjp());
        zVar.u = new vtd();
        zVar.f18851x = new zdk();
        zVar.y = new yas(this);
        zVar.v = bl0Var;
        zVar.w = e2l.y();
        std z2 = zVar.z();
        kjp.z().w(e2l.z());
        hrp.u("YYClient", "initLbsLinkd, isEnableProtoX :" + e2l.y());
        qtd c2 = sg.bigo.titan.w.e().c(z2);
        this.n = (y.C1237y) c2;
        sg.bigo.live.storage.x.e(hbsVar.D());
        sg.bigo.live.storage.x.i(hbsVar.Z1());
        int i2 = D;
        int i3 = E;
        mja.z = i2;
        mja.y = i3;
        o3l.a().g(applicationContext, hbsVar.l());
        ira h2 = c2.h();
        this.b = h2;
        asa o2 = c2.o();
        this.u = o2;
        y4o y4oVar = new y4o(applicationContext, o2);
        this.c = y4oVar;
        grp.w(y4oVar);
        o2.Q1(y4oVar);
        o2.b2(this);
        o2.U1(this);
        o2.O1(new int[]{1224}, new int[]{12744, 54924, 2368649, 1010205, 21920, 672, 124320});
        o2.Y1(new int[]{1537821});
        o2.W1(true);
        o2.c2(((sp9) s7n.z(sp9.class)).j());
        this.d = o2;
        new u1l(o2);
        zv1 u2 = zv1.u();
        Context applicationContext2 = context.getApplicationContext();
        u2.getClass();
        aw1.z().x(applicationContext2, o2, o2, pl3Var);
        k5e k5eVar = new k5e(applicationContext, o2, pl3Var, y4oVar);
        this.f = k5eVar;
        o2.V1(k5eVar);
        q8n.o(applicationContext, y4oVar, new z(), new y());
        iy1Var.y(hra.class, new fbs(this));
        iy1Var.y(zra.class, new gbs(this));
        iy1Var.y(ebb.class, new s9s(this));
        iy1Var.z(mba.class, new jm0(applicationContext, hbsVar, pl3Var, o2, h2));
        iy1Var.y(rja.class, new t9s(this));
        iy1Var.y(IStatisticManager.class, new u9s());
        sg.bigo.sdk.message.service.i iVar = new sg.bigo.sdk.message.service.i(applicationContext, pl3Var, o2, this, (byte) 1);
        this.w = new u1i(applicationContext, o2, pl3Var, iVar);
        iy1Var.z(sg.bigo.sdk.message.service.z.class, iVar);
        iy1Var.y(a6b.class, new v9s(this));
        iy1Var.z(p2b.class, new g3k(applicationContext, hbsVar, o2));
        iy1Var.y(vpa.class, new w9s(this));
        iy1Var.y(ncb.class, new x9s(this));
        iy1Var.y(hua.class, new y9s(this));
        iy1Var.y(ISettingManager.class, new z9s(this));
        iy1Var.y(nsa.class, new aas(this));
        iy1Var.y(uea.class, new bas(this));
        iy1Var.z(yja.class, new vw7(applicationContext, hbsVar, o2));
        iy1Var.y(wgb.class, new das(this));
        iy1Var.z(f8b.class, new lem(pl3Var, o2));
        iy1Var.y(gua.class, new eas(this));
        zv1.u().getClass();
        iy1Var.z(b6b.class, aw1.z().y());
        iy1Var.y(dhb.class, new fas(this));
        iy1Var.y(opa.class, new gas(this));
        iy1Var.y(npa.class, new has(this));
        iy1Var.y(b6b.class, new ias());
        iy1Var.y(l6b.class, new jas());
        int i4 = dt1.w;
        iy1Var.y(i9b.class, new kas());
        iy1Var.y(com.yy.sdk.multiaccount.z.class, new las());
        w1l.A().t(applicationContext, pl3Var, o2, y4oVar, rh4.a());
        w1l.A().M(ibs.w, ibs.v);
        o2.b2(w1l.A());
        ibs.x(applicationContext, pl3Var.H(), o2.isConnected());
        this.g = new w1b(o2, o2);
        PushPingJobService.f10734x = o2;
        NetworkReceiver.w().x(this);
        AppExecutors.g().a(TaskType.IO, new z4o(this, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C1(String str, String str2, int i2, String str3, byte[] bArr, String str4, Short sh, fda fdaVar) {
        ira iraVar = this.b;
        if (iraVar == null || t2.v() == null) {
            return;
        }
        iraVar.k(t2.v().x(str, gn0.w().getApplicationContext(), this.b, fdaVar, this.y, str2, i2, str3, str4, bArr, sh.shortValue(), ""));
    }

    static void E0(cas casVar) {
        Context context = casVar.f11853x;
        casVar.K2(MultiprocessSharedPreferences.z("protocol_partial_config").getInt("protocol_partial_size", 6));
        casVar.I2(8);
    }

    static void H0(cas casVar) {
        Context context = casVar.f11853x;
        SharedPreferences z2 = MultiprocessSharedPreferences.z("c_w_f_n");
        int[] iArr = {1537821, 828189, 802077, 1792797, 823069, 1807389, 1824029, 51339, 52363, 745865, 69143};
        iArr[2] = 827677;
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < 11; i2++) {
            int i3 = iArr[i2];
            if (sb.length() > 0) {
                sb.append(",");
            }
            sb.append("" + i3);
        }
        casVar.j3(z2.getString("key_xcp_p0_protos", sb.toString()));
        casVar.u.I1(z2.getBoolean("key_xcp_enable", false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H1(zua zuaVar, boolean z2, int i2, String str) {
        N1(zuaVar, z2, i2, str, false, "", null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N1(zua zuaVar, boolean z2, int i2, String str, boolean z3, String str2, Map map) {
        try {
            if (z2) {
                zuaVar.f4(map);
            } else {
                zuaVar.Wc(i2, z3, str, str2, map);
            }
        } catch (RemoteException unused) {
        } catch (NullPointerException e2) {
            com.yy.iheima.h.d(this.f11853x, "YYClient_NullPointerException", e2, null, -1L);
        }
    }

    static void O(long j2, String str, zua zuaVar, cas casVar, byte[] bArr) {
        if (casVar.U1(Boolean.FALSE, zuaVar)) {
            String V = q8n.k().V((byte) 2);
            casVar.b.p(V, str, j2, bArr, new oas(casVar, V, zuaVar));
        }
    }

    static void Q(long j2, String str, zua zuaVar, cas casVar, byte[] bArr) {
        casVar.getClass();
        casVar.X0(LoginLbsAuthType.DEVICE_VERIFY, zuaVar, bArr, j2, null, str, (short) 0, -1, (byte) 0, 0, PinCodeType.PIN_CODE.getValue(), (byte) 0, 0, false);
    }

    static void Q0(cas casVar, zua zuaVar, boolean z2, int i2, String str, String str2) {
        casVar.N1(zuaVar, z2, i2, str, false, str2, null);
    }

    static void S(cas casVar, zua zuaVar) {
        casVar.X0(LoginLbsAuthType.ONE_KEY_REGISTER, zuaVar, null, 0L, "1k_" + l95.y(casVar.f11853x), null, (short) 0, -1, (byte) 0, 0, PinCodeType.PIN_CODE.getValue(), (byte) 0, 0, false);
    }

    private void S0() {
        this.y.u().getClass();
        this.v.removeCallbacks(this.f11851r);
        if (this.u.isConnected()) {
            return;
        }
        M2("checkLinkDelayClose");
    }

    static void U(cas casVar, zua zuaVar, String str, String str2, int i2) {
        casVar.getClass();
        casVar.X0(LoginLbsAuthType.PASSWD, zuaVar, null, 0L, str, str2, (short) i2, -1, (byte) 2, 0, PinCodeType.PIN_CODE.getValue(), (byte) 0, 0, false);
    }

    public static void U0(Context context, int i2, String str, long j2) {
        File file = new File(context.getFilesDir(), "K979I2334C004K234E2546D");
        try {
            file.createNewFile();
            PrintWriter printWriter = new PrintWriter(file);
            printWriter.println(i2);
            printWriter.println(j2);
            printWriter.println(str);
            printWriter.flush();
            printWriter.close();
        } catch (IOException unused) {
        }
    }

    private boolean U1(Boolean bool, zua zuaVar) {
        if (!bool.booleanValue() && !Utils.M()) {
            hrp.d("like-biz", "[client]login fail due to no network.");
            H1(zuaVar, false, 2, null);
            return false;
        }
        if (this.u.isConnecting()) {
            hrp.d("like-biz", "[client]linkd is connecting, wait for the response.");
            H1(zuaVar, false, 5, null);
            return false;
        }
        Handler handler = this.v;
        if (handler != null) {
            handler.removeCallbacks(this.p);
        }
        q3(zuaVar);
        if (this.k) {
            hrp.d("like-biz", "[client] can not start new login request");
            H1(zuaVar, false, 1, null);
            return false;
        }
        this.k = true;
        this.f11850m = this.z.Z1();
        of.y(new StringBuilder("prepareStartLogin mIsLoginFromVisitor:"), this.f11850m, "YYClient");
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void V0(boolean z2, String str, String str2, String str3, Map map, zua zuaVar) {
        com.facebook.appevents.s.z("doLbsSucceedAccountChanged onOpSuccess, accountChanged=", "like-biz", z2);
        if (z2) {
            this.u.T1(new a(str, str2, str3, map, zuaVar, this));
        } else {
            this.u.Z1(str, new r9s(str, str3, str2, map, zuaVar, this));
        }
    }

    private void V1() {
        y13 y13Var = (y13) h1(uea.class);
        if (y13Var != null) {
            y13Var.reset();
        }
        if (((g3k) h1(p2b.class)) != null) {
            SharedPreferences.Editor edit = SingleMMKVSharedPreferences.w.y("service_payment_pref").edit();
            edit.clear();
            edit.apply();
        }
        if (((bfp) h1(ncb.class)) != null) {
            SharedPreferences.Editor edit2 = SingleMMKVSharedPreferences.w.y("service_ticket_pref").edit();
            edit2.clear();
            edit2.apply();
        }
        sg.bigo.sdk.message.service.i iVar = (sg.bigo.sdk.message.service.i) h1(sg.bigo.sdk.message.service.z.class);
        if (iVar != null) {
            iVar.reset();
        }
    }

    static void X(cas casVar, zua zuaVar, long j2, byte[] bArr, byte b2, boolean z2, boolean z3, int i2, int i3, byte b3, int i4, boolean z4) {
        casVar.getClass();
        if (z3) {
            casVar.X0(LoginLbsAuthType.PINCODE_RESET, zuaVar, bArr, j2, null, null, (short) i2, -1, b2, 0, i3, b3, i4, z4);
        } else {
            casVar.X0(LoginLbsAuthType.PIN_CODE, zuaVar, bArr, j2, null, null, (short) i2, -1, b2, 0, i3, b3, i4, z4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0093 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0094  */
    /* JADX WARN: Type inference failed for: r21v0, types: [video.like.p9s] */
    /* JADX WARN: Type inference failed for: r6v7, types: [video.like.q9s] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void X0(LoginLbsAuthType loginLbsAuthType, final zua zuaVar, final byte[] bArr, final long j2, String str, String str2, short s2, int i2, @SuppressLint({"SupportAnnotationUsage"}) byte b2, int i3, int i4, byte b3, int i5, boolean z2) {
        boolean z3;
        String str3 = str2;
        StringBuilder sb = new StringBuilder("YYClient doLogin,pin:");
        sb.append(bArr);
        sb.append(",authType:");
        sb.append(loginLbsAuthType);
        sb.append(",phone:");
        ko4.z(s2, j2, ",registerAgainfalse,extraFlag", sb);
        b9g.z(b2, i3, ",businessType:", ",securutiUid:", sb);
        b9g.z(i4, b3, ",pinCodeType:", ",flashCallAnswerFlag:", sb);
        sb.append(",flashCallAnswerTime:");
        sb.append(i5);
        hrp.u("like-biz", sb.toString());
        this.l = (s2 & 64) > 0;
        LoginLbsAuthType loginLbsAuthType2 = LoginLbsAuthType.OAUTH;
        if (loginLbsAuthType == loginLbsAuthType2 && sg.bigo.live.pref.z.x().jb.v() && this.f11850m) {
            asa asaVar = this.u;
            if (asaVar.isConnecting()) {
                hrp.u("like-biz", "stopVisitorLogin");
                asaVar.disconnect();
                z3 = true;
                if (U1(Boolean.valueOf(z2), zuaVar)) {
                    return;
                }
                final String V = q8n.k().V((byte) 2);
                if (loginLbsAuthType == LoginLbsAuthType.DEVICE_VERIFY) {
                    hrp.u("like-biz", "YYClient doLogin with device verify");
                    this.b.R(V, bs4.z(j2, ""), 0, j2, false, new pas(this, str2, V, j2, bArr, i2, zuaVar));
                    return;
                }
                if ((loginLbsAuthType == LoginLbsAuthType.PIN_CODE || loginLbsAuthType == LoginLbsAuthType.PINCODE_RESET) && bArr != null) {
                    hrp.u("like-biz", "YYClient doLogin with Pin");
                    boolean z4 = loginLbsAuthType == LoginLbsAuthType.PINCODE_RESET;
                    s9k.z(z4 ? 8 : 7).with("pincode", (Object) new String(bArr)).report();
                    final boolean z5 = z4;
                    this.b.s(V, j2, bArr, z4, b2, s2, i4, b3, i5, new fda() { // from class: video.like.p9s
                        @Override // video.like.fda
                        public final void onResult(Bundle bundle) {
                            cas.x(cas.this, z5, bArr, j2, V, zuaVar, bundle);
                        }
                    });
                    return;
                }
                if (loginLbsAuthType == LoginLbsAuthType.PASSWD) {
                    hrp.u("like-biz", "YYClient doLogin with user:" + str);
                    s9k.z(6).report();
                    this.b.R(V, str, 0, j2, false, new qas(this, str2, V, str, b2, s2, zuaVar));
                    return;
                }
                if (loginLbsAuthType == loginLbsAuthType2) {
                    StringBuilder y2 = ll2.y("YYClient doLogin with OAUTH, userName:", str, " ;passwdMd5:", str3, " ;extraFlag:");
                    y2.append((int) s2);
                    y2.append(" ;extraUri:");
                    y2.append(i2);
                    hrp.u("like-biz", y2.toString());
                    if (str3 == null) {
                        str3 = "";
                    }
                    HashMap hashMap = new HashMap();
                    if (i2 == 147) {
                        hashMap.put("oauth_token_format", "json");
                    }
                    this.b.W(V, str, str3, s2, i2, s1l.v().u(), hashMap, new ras(i2, V, zuaVar, this, z3));
                    return;
                }
                if (loginLbsAuthType == LoginLbsAuthType.ONE_KEY_REGISTER) {
                    qcp.z("YYClient doLogin with OneKey, newDeviceId:", str, "like-biz");
                    this.b.y(V, str, new sas(this, V, zuaVar));
                    return;
                }
                if (loginLbsAuthType == LoginLbsAuthType.SECURITY_VERIFY_PIN_CODE) {
                    hrp.u("like-biz", "YYClient doLogin with SECURITY_VERIFY_PIN_CODE");
                    s9k.z(10).report();
                    this.b.Q(V, i3, bArr, b2, new tas(this, V, zuaVar));
                    return;
                }
                if (loginLbsAuthType == LoginLbsAuthType.IM_PIN) {
                    hrp.u("like-biz", "YYClient doLogin with IM_PIN");
                    s9k.z(11).report();
                    this.b.h(V, i3, bArr, b2, i4, new fda() { // from class: video.like.q9s
                        @Override // video.like.fda
                        public final void onResult(Bundle bundle) {
                            cas.b(bundle, V, zuaVar, cas.this);
                        }
                    });
                    return;
                } else {
                    if (loginLbsAuthType == LoginLbsAuthType.SECURITY_VERIFY_PAY_PWD) {
                        hrp.u("like-biz", "YYClient doLogin with SECURITY_VERIFY_PAY_PWD");
                        this.b.I(V, str, j2, new uas(this, V, i3, str2, b2, zuaVar));
                        return;
                    }
                    hrp.x("like-biz", "YYClient doLogin error: invalid argument!phone:" + j2 + ",auth:" + loginLbsAuthType);
                    lme.d(103, V);
                    H1(zuaVar, false, 9, null);
                    this.k = false;
                    return;
                }
            }
        }
        z3 = false;
        if (U1(Boolean.valueOf(z2), zuaVar)) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [video.like.o9s] */
    public static void a(final cas casVar, String str, final zua zuaVar) {
        if (casVar.U1(Boolean.FALSE, zuaVar)) {
            final String V = q8n.k().V((byte) 2);
            casVar.b.i(V, str, new fda() { // from class: video.like.o9s
                @Override // video.like.fda
                public final void onResult(Bundle bundle) {
                    cas.this.n1(bundle, V, zuaVar);
                }
            });
        }
    }

    public static /* synthetic */ void b(Bundle bundle, String str, zua zuaVar, cas casVar) {
        String str2;
        cas casVar2;
        casVar.getClass();
        int i2 = bundle.getInt("result_code");
        String string = bundle.getString("result_data");
        String string2 = bundle.getString("ext_info", "");
        Map map = (Map) bundle.getSerializable("ext_infos_map");
        try {
            str2 = String.valueOf(bundle.getInt("user_id"));
        } catch (Exception e2) {
            com.facebook.appevents.q.z(e2, "YYClient loginWithSecurityVerifyImPin onOpFailed exception:", "like-biz");
            str2 = "";
        }
        if (i2 == 0) {
            boolean z2 = bundle.getBoolean("account_changed", false);
            com.facebook.appevents.s.z("YYClient loginWithSecurityVerifyImPin onOpSuccess, accountChanged=", "like-biz", z2);
            casVar2 = casVar;
            casVar2.V0(z2, str, string, str2, null, zuaVar);
        } else {
            if (i2 == 421) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("user_id", bundle.getInt("user_id"));
                    jSONObject.put("result_data", bundle.getString("result_data"));
                } catch (Exception e3) {
                    com.facebook.appevents.q.z(e3, "YYClient loginWithSecurityVerifyImPin onOpFailed exception:", "like-biz");
                }
                StringBuilder z3 = t23.z(i2, "YYClient loginWithSecurityVerifyImPin onOpFailed:", "data:");
                z3.append(jSONObject.toString());
                hrp.u("like-biz", z3.toString());
                lme.d(i2, str);
                casVar.N1(zuaVar, false, i2, jSONObject.toString(), false, string2, map);
            } else {
                hrp.x("like-biz", "YYClient loginWithSecurityVerifyImPin onOpFailed:" + i2);
                lme.d(i2, str);
                casVar.N1(zuaVar, false, i2, string, false, string2, map);
            }
            casVar2 = casVar;
        }
        casVar2.k = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b1(boolean z2, boolean z3, boolean z4) {
        of.y(p6c.y("doLogoutLocal autoKickOff:", "  isReset:", z2, z3, "  realLogout:"), z4, "YYClient");
        if (z3) {
            this.b.disconnect();
            this.u.disconnect();
            hbs hbsVar = this.z;
            hbsVar.X().clearForLogout(z2);
            hbsVar.v();
            hbsVar.e();
            lbl.v().getClass();
            aih.w().v();
            V1();
            ContentValues contentValues = new ContentValues();
            contentValues.put("uid", Integer.valueOf(hbsVar.D()));
            contentValues.put("login_st", (Integer) 0);
            contentValues.put("is_visitor", Boolean.TRUE);
            contentValues.put("is_have_related", Boolean.FALSE);
            sg.bigo.live.storage.y.z(this.f11853x).x(contentValues);
            t = 0;
            q95.c();
            sg.bigo.titan.w.e().m(hbsVar.D());
        }
        if (z2) {
            ((BroadcastBus) sg.bigo.core.eventbus.z.z()).x(null, "video.like.action.KICKOFF");
        } else if (z4) {
            ((BroadcastBus) sg.bigo.core.eventbus.z.z()).x(null, "video.like.action.LOCAL_LOGOUT");
        }
    }

    static void c0(cas casVar, zua zuaVar, String str, String str2, short s2) {
        int i2;
        casVar.getClass();
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("fb")) {
                i2 = VPSDKCommon.VIDEO_FILTER_BACKWARD;
            } else if (str.startsWith("tw_")) {
                i2 = 146;
            } else if (!str.startsWith("line_")) {
                if (str.startsWith("gg_")) {
                    i2 = VPSDKCommon.VIDEO_FILTER_SPLIT_MIRROR;
                } else if (str.startsWith("vk_")) {
                    i2 = 147;
                } else if (str.startsWith("ig_")) {
                    i2 = VPSDKCommon.VIDEO_FILTER_MOVENSHAKE;
                } else if (str.startsWith("wx_")) {
                    i2 = VPSDKCommon.VIDEO_FILTER_REPEAT;
                } else if (str.startsWith("qq_")) {
                    i2 = VPSDKCommon.VIDEO_FILTER_GLITCH;
                } else if (str.startsWith("sina_")) {
                    i2 = 151;
                } else if (str.startsWith("tc_")) {
                    i2 = 152;
                } else if (str.startsWith("ok_")) {
                    i2 = 153;
                } else if (str.startsWith("imo_")) {
                    i2 = 155;
                }
            }
            casVar.X0(LoginLbsAuthType.OAUTH, zuaVar, null, 0L, str, str2, s2, i2, (byte) 0, 0, PinCodeType.PIN_CODE.getValue(), (byte) 0, 0, false);
        }
        i2 = -1;
        casVar.X0(LoginLbsAuthType.OAUTH, zuaVar, null, 0L, str, str2, s2, i2, (byte) 0, 0, PinCodeType.PIN_CODE.getValue(), (byte) 0, 0, false);
    }

    public static void e(cas casVar, String str, zua zuaVar, Map map, String str2, Bundle bundle) {
        casVar.getClass();
        hrp.u("like-biz", "doSdkLinkdConnect connect linkd result:" + bundle);
        int i2 = bundle.getInt("result_code", 12);
        lme.d(i2, str);
        if (i2 == 0) {
            casVar.N1(zuaVar, true, 0, null, true, "", map);
        } else {
            casVar.z.X().clearForLogout();
            casVar.N1(zuaVar, false, i2, str2, true, "", null);
        }
    }

    public static void e1(ira iraVar, String str, String str2, byte b2, fda fdaVar) {
        if (iraVar == null || t2.v() == null) {
            return;
        }
        iraVar.k(t2.v().z(str, gn0.w().getApplicationContext(), iraVar, fdaVar, str2, 2, b2));
    }

    static void f0(cas casVar) {
        casVar.getClass();
        tjf.x("mark", "doLogoutLocal");
        casVar.b1(false, true, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public IBinder h1(Class cls) {
        try {
            return this.j.y4(cls.getName());
        } catch (RemoteException unused) {
            return null;
        }
    }

    static void i0(cas casVar, String str, int i2, String str2, String str3, int i3, zua zuaVar) {
        casVar.getClass();
        casVar.l = (i3 & 64) > 0;
        if (casVar.U1(Boolean.FALSE, zuaVar)) {
            s9k.z(6).with("email", (Object) str).report();
            String V = q8n.k().V((byte) 2);
            e1(casVar.b, V, str, (byte) 0, new ebs(casVar, str2, V, str, i2, str3, i3, zuaVar));
        }
    }

    public static int k1(Context context) {
        BufferedReader bufferedReader;
        Throwable th;
        File file = new File(context.getFilesDir(), "K979I2334C004K234E2546D");
        BufferedReader bufferedReader2 = null;
        int i2 = 18;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader(file));
            } catch (IOException unused) {
            }
        } catch (Exception unused2) {
        } catch (Throwable th2) {
            bufferedReader = null;
            th = th2;
        }
        try {
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            if (readLine != null) {
                try {
                    i2 = Integer.parseInt(readLine);
                } catch (NumberFormatException e2) {
                    hrp.w("YYClient", "getKickedReason(): 18", e2);
                }
            }
            hrp.u("like-biz", "getKickedReason result = " + i2);
            bufferedReader.close();
        } catch (Exception unused3) {
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                bufferedReader2.close();
            }
            return i2;
        } catch (Throwable th3) {
            th = th3;
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
        return i2;
    }

    static void l0(cas casVar, String str, int i2, String str2, int i3, zua zuaVar) {
        casVar.getClass();
        casVar.l = (i3 & 64) > 0;
        if (casVar.U1(Boolean.FALSE, zuaVar)) {
            String V = q8n.k().V((byte) 2);
            s9k.z(7).with("pincode", (Object) str2).with("email", (Object) str).report();
            casVar.C1(V, str, i2, str2, new byte[0], "", Short.valueOf((short) i3), new dbs(casVar, str2, str, V, zuaVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n1(Bundle bundle, String str, zua zuaVar) {
        int i2 = bundle.getInt("result_code");
        String string = bundle.getString("result_data");
        String string2 = bundle.getString("ext_info", "");
        Map map = (Map) bundle.getSerializable("ext_infos_map");
        if (i2 == 0) {
            sg.bigo.live.storage.y.z(this.f11853x).z(this.z.D(), 1);
            V0(bundle.getBoolean("account_changed", false), str, string, String.valueOf(this.z.D()), null, zuaVar);
        } else if (i2 == 421) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("user_id", bundle.getInt("user_id"));
                jSONObject.put("result_data", string);
            } catch (Exception e2) {
                com.facebook.appevents.q.z(e2, "YYClient handleLoginWithCookieResult onOpFailed exception:", "like-biz");
            }
            StringBuilder z2 = t23.z(i2, "YYClient handleLoginWithCookieResult onOpFailed:", "data:");
            z2.append(jSONObject.toString());
            hrp.u("like-biz", z2.toString());
            lme.d(i2, str);
            N1(zuaVar, false, i2, jSONObject.toString(), false, string2, map);
        } else {
            lme.d(i2, str);
            N1(zuaVar, false, i2, string, false, string2, map);
        }
        this.k = false;
    }

    static void o0(cas casVar, String str, String str2, String str3, byte[] bArr, zua zuaVar) {
        casVar.getClass();
        hrp.u("like-biz", "YYClient doRegisterWithPinCodeCookie,pin:" + str2 + ",phone:" + str);
        asa asaVar = casVar.u;
        if (asaVar.isConnected() || asaVar.isConnecting()) {
            hrp.x("like-biz", "[client]register user but linkd is in invalid state.");
            casVar.z.X().clearForLogout();
            asaVar.disconnect();
        }
        if (!Utils.M()) {
            hrp.d("like-biz", "[client]login fail due to no network.");
            casVar.H1(zuaVar, false, 2, null);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            hrp.d("like-biz", "[client]login fail due to phone is 0");
            casVar.H1(zuaVar, false, 9, null);
            return;
        }
        String V = q8n.k().V((byte) 1);
        Handler handler = casVar.v;
        if (handler != null) {
            handler.removeCallbacks(casVar.p);
        }
        casVar.q3(zuaVar);
        s9k.z(5).with("email", (Object) str).with("pincodeCookie", (Object) str2).with("forceRegister", (Object) 0).report();
        was wasVar = new was(casVar, str, str2, V, zuaVar);
        ira iraVar = casVar.b;
        if (iraVar == null || t2.v() == null) {
            return;
        }
        iraVar.k(t2.v().v(V, gn0.w().getApplicationContext(), casVar.b, wasVar, casVar.y, str, str2, str3, bArr));
    }

    public static boolean o1(Context context) {
        return new File(context.getFilesDir(), "K979I2334C004K234E2546D").exists();
    }

    private void q3(zua zuaVar) {
        q qVar = new q(zuaVar);
        this.p = qVar;
        this.v.postDelayed(qVar, (bds.x() * 3) + (bds.y() * 2) + 40000);
    }

    static void r0(cas casVar, zua zuaVar, byte[] bArr, long j2, boolean z2, String[] strArr, String[] strArr2, String str, int i2, byte b2, int i3) {
        casVar.getClass();
        hrp.u("like-biz", "YYClient doRegisterWithPinCode,pin:" + new String(bArr) + ",phone:" + j2 + ",registerAgain:" + z2 + ",pinCodeType:" + i2 + ",flashCallAnswerFlag:" + ((int) b2) + ",flashCallAnswerTime:" + i3);
        asa asaVar = casVar.u;
        if (asaVar.isConnected() || asaVar.isConnecting()) {
            hrp.x("like-biz", "[client]register user but linkd is in invalid state.");
            casVar.z.X().clearForLogout();
            asaVar.disconnect();
        }
        if (!Utils.M()) {
            hrp.d("like-biz", "[client]login fail due to no network.");
            casVar.H1(zuaVar, false, 2, null);
            return;
        }
        if (j2 == 0) {
            hrp.d("like-biz", "[client]login fail due to phone is 0");
            casVar.H1(zuaVar, false, 9, null);
            return;
        }
        String V = q8n.k().V((byte) 1);
        Handler handler = casVar.v;
        if (handler != null) {
            handler.removeCallbacks(casVar.p);
        }
        casVar.q3(zuaVar);
        s9k.z(5).with("pincode", bArr == null ? 0 : new String(bArr)).with("forceRegister", (Object) Integer.valueOf(z2 ? 1 : 0)).report();
        casVar.b.r(V, j2, z2, new String(bArr), strArr, strArr2, str, i2, b2, i3, new vas(casVar, z2, bArr, j2, V, zuaVar));
    }

    static void w0(String str, String str2, String str3, Map map, zua zuaVar, cas casVar) {
        casVar.getClass();
        casVar.u.Z1(str, new r9s(str, str3, str2, map, zuaVar, casVar));
    }

    public static /* synthetic */ void x(cas casVar, boolean z2, byte[] bArr, long j2, String str, zua zuaVar, Bundle bundle) {
        String str2;
        casVar.getClass();
        int i2 = bundle.getInt("result_code");
        String string = bundle.getString("result_data");
        String string2 = bundle.getString("ext_info", "");
        try {
            str2 = String.valueOf(bundle.getInt("user_id"));
        } catch (Exception e2) {
            com.facebook.appevents.q.z(e2, "YYClient loginWithPinCode get uidStr onOpFailed exception:", "like-biz");
            str2 = "";
        }
        Map map = (Map) bundle.getSerializable("ext_infos_map");
        t9k.z(z2 ? 8 : 7).with(Performance.TOOL_PERFORMANCE_CODE, (Object) Integer.valueOf(i2)).with("pincode", (Object) new String(bArr)).report();
        if (i2 != 521 && i2 != 453) {
            c7k.x(j2, z2 ? (byte) 3 : (byte) 2);
        }
        if (i2 == 0) {
            sg.bigo.live.storage.y.z(casVar.f11853x).z(casVar.z.D(), 1);
            boolean z3 = bundle.getBoolean("account_changed", false);
            com.facebook.appevents.s.z("loginWithPinCode onOpSuccess, accountChanged=", "like-biz", z3);
            casVar.V0(z3, str, string, str2, null, zuaVar);
        } else {
            hrp.u("like-biz", "loginWithPinCode onOpFailed:" + i2);
            lme.d(i2, str);
            casVar.N1(zuaVar, false, i2, string, false, string2, map);
        }
        casVar.k = false;
    }

    static void y0(long j2, String str, zua zuaVar, cas casVar, byte[] bArr) {
        if (casVar.U1(Boolean.FALSE, zuaVar)) {
            String V = q8n.k().V((byte) 2);
            casVar.b.p(V, str, j2, bArr, new cbs(casVar, V, zuaVar));
        }
    }

    @Override // video.like.chb
    public final void Bd(c6b c6bVar) throws RemoteException {
        ral.y(this.d, c6bVar);
    }

    @Override // video.like.chb
    public final void Cd(HashMap hashMap) throws RemoteException {
        no7.x().a = hashMap;
        int i2 = sip.z;
    }

    @Override // video.like.chb
    public final void Ce(long j2, String str, zua zuaVar, byte[] bArr) throws RemoteException {
        this.v.post(new abs(j2, str, zuaVar, this, bArr));
    }

    @Override // video.like.chb
    public final void D0(boolean z2) {
        this.f11852s = z2;
        this.u.D0(z2);
        S0();
        sg.bigo.titan.w.e().k(z2);
    }

    @Override // video.like.chb
    public final void D2(long j2, byte[] bArr, byte b2, int i2, int i3, byte b3, int i4, boolean z2, boolean z3, zua zuaVar) {
        this.v.post(new d(zuaVar, j2, bArr, b2, z3, i2, i3, b3, i4, z2));
    }

    @Override // video.like.chb
    public final void D9(int i2, byte[] bArr, int i3, zua zuaVar) {
        AppExecutors.g().a(TaskType.NETWORK, new g(zuaVar, bArr, i2, i3));
    }

    @Override // video.like.chb
    public final void Dd() {
        hrp.u("YYClient", "post logoutLocal");
        this.v.post(new v());
    }

    @Override // video.like.chb
    public final void E(boolean z2) {
        com.facebook.appevents.s.z("setForeground:", "RoomProXLog", z2);
        this.y.u().v(z2);
        this.u.E(z2);
        sg.bigo.live.manager.setting.v vVar = (sg.bigo.live.manager.setting.v) h1(ISettingManager.class);
        if (vVar != null) {
            vVar.b(z2);
        }
        w1l.A().K(z2);
        o8a.y().a(z2);
        S0();
        sg.bigo.titan.w.e().j(z2);
    }

    @Override // video.like.chb
    public final void E2(String str, int i2, String str2, int i3, zua zuaVar) {
        this.v.post(new n(str, i2, str2, i3, zuaVar));
    }

    @Override // video.like.chb
    public final void Eg(int i2, byte[] bArr, int i3, zua zuaVar) {
        AppExecutors.g().a(TaskType.NETWORK, new f(zuaVar, bArr, i2, i3));
    }

    @Override // video.like.chb
    public final void Gg(kca kcaVar) throws RemoteException {
        if (kcaVar == null) {
            return;
        }
        y4o y4oVar = this.c;
        if (y4oVar instanceof y4o) {
            y4oVar.f(kcaVar);
        }
    }

    @Override // video.like.chb
    public final void I1(boolean z2) {
        AppExecutors.g().a(TaskType.IO, new p(z2));
        this.u.I1(z2);
    }

    public final void I2(int i2) {
        asa asaVar = this.u;
        if (asaVar != null) {
            asaVar.a2(i2);
        }
    }

    @Override // video.like.chb
    public final long Ib() throws RemoteException {
        return B;
    }

    public final void K2(int i2) {
        asa asaVar = this.u;
        if (asaVar != null) {
            asaVar.S1(i2);
        }
    }

    @Override // video.like.chb
    public final void Kd(boolean z2) throws RemoteException {
        n1l.w(z2);
    }

    @Override // video.like.chb
    public final void M2(String str) {
        AtomicBoolean atomicBoolean = this.q;
        if (atomicBoolean.compareAndSet(false, true)) {
            boolean M = Utils.M();
            asa asaVar = this.u;
            boolean isConnected = asaVar.isConnected();
            boolean isConnecting = asaVar.isConnecting();
            hbs hbsVar = this.z;
            boolean La = hbsVar.La();
            pl3 pl3Var = this.y;
            boolean isEmpty = true ^ TextUtils.isEmpty(pl3Var.f());
            boolean z2 = pl3Var.u().z();
            boolean c2 = pl3Var.c();
            hbsVar.Z1();
            boolean la = hbsVar.la();
            StringBuilder sb = new StringBuilder("msg:");
            sb.append(str);
            sb.append(", network=");
            sb.append(M);
            sb.append(", networkJudgment=");
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e.z(sb, !z2, ", isConnected=", isConnected, ", isConnecting=");
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e.z(sb, isConnecting, ", hasUserName=", isEmpty, ", foreground=");
            com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.e.z(sb, z2, ", isPending=", c2, ", isVisitorValid=");
            of.y(sb, la, "YYClient");
            if ((!M && !z2) || ((!La && !la) || isConnected || isConnecting || c2)) {
                atomicBoolean.set(false);
                return;
            }
            SystemClock.elapsedRealtime();
            String V = q8n.k().V((byte) 3);
            asaVar.Z1(V, new k(V));
        }
    }

    @Override // video.like.chb
    public final void Mb() throws RemoteException {
    }

    @Override // video.like.chb
    public final long O5() {
        return vbs.y;
    }

    public final void Q1(int i2, String str) {
        int i3 = t;
        if (i2 == 36) {
            AppExecutors.g().a(TaskType.WORK, new mas(i3));
            Intent intent = new Intent();
            intent.setPackage(gn0.w().getPackageName());
            intent.setAction("delAccKickOut");
            intent.putExtra("delUid", i3);
            gn0.w().sendBroadcast(intent);
        }
        Context context = this.f11853x;
        if (i2 == 35) {
            Intent intent2 = new Intent("video.like.action.WEB_LOGIN");
            intent2.setPackage("video.like");
            context.sendBroadcast(intent2);
            return;
        }
        hrp.u("like-biz", "You are Global kicked offf, reason:" + i2 + ", info:" + str);
        U0(context, i2, str, Uid.from(t).longValue());
        tjf.x("mark", "doLogoutLocal");
        b1(true, true, true);
        int k1 = k1(context);
        int i4 = C2433R.string.f7t;
        if (k1 != 18) {
            if (k1 == 28 || k1 == 30) {
                return;
            }
            if (k1 == 36) {
                i4 = C2433R.string.a46;
            } else if (k1 == 44) {
                i4 = C2433R.string.f7u;
            }
        }
        uk0.w().x();
        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(context.getPackageName());
        if (launchIntentForPackage != null) {
            launchIntentForPackage.addFlags(268435456);
            launchIntentForPackage.addFlags(VenusCommonDefined.ST_MOBILE_HAND_HOLDUP);
            launchIntentForPackage.putExtra("come_from", 1);
            PendingIntent activity = PendingIntent.getActivity(context, 0, launchIntentForPackage, VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_DISABLE_EXTRA_HD);
            String z2 = o6m.z(context, C2433R.string.r2);
            qbl.z.getClass();
            int z3 = qbl.z.z();
            String z4 = o6m.z(context, C2433R.string.f7v);
            String z5 = o6m.z(context, i4);
            exh v2 = uk0.w().v(z2);
            v2.C(z3);
            v2.e(z4);
            v2.F(z4);
            v2.d(z5);
            v2.c(activity);
            v2.q(false);
            v2.v(true);
            v2.g(-1);
            v2.n(Color.parseColor("#FFFF00FF"), 1000, 1000);
            Notification x2 = v2.x();
            x2.flags |= 1;
            uyh.z(1, x2);
            x2.vibrate = uyh.x();
            uk0.w().u(1000, x2);
        }
    }

    public final void R2(int[] iArr) throws RemoteException {
        this.u.Y1(iArr);
    }

    @Override // video.like.chb
    public final String T2() throws RemoteException {
        return this.g.f();
    }

    @Override // video.like.chb
    public final void Td() {
        this.h = true;
        if (this.i) {
            Runnable runnable = this.o;
            qdp.x(runnable);
            if (this.h) {
                qdp.v(runnable, 0L);
            } else {
                qdp.v(runnable, A);
            }
        }
    }

    @Override // video.like.chb
    public final void U6(zua zuaVar) throws RemoteException {
        this.v.post(new e(zuaVar));
    }

    @Override // video.like.chb
    public final void U8(o7b o7bVar) {
        this.v.post(new w(o7bVar));
    }

    @Override // video.like.chb
    public final void Va(ada adaVar) throws RemoteException {
        if (adaVar == null) {
            throw new RemoteException("Parameter is null!");
        }
        ira iraVar = this.b;
        if (iraVar != null) {
            String V = q8n.k().V((byte) 19);
            iraVar.D(V, "1k_" + l95.y(this.f11853x), new m(adaVar, V));
        }
    }

    @Override // video.like.chb
    public final IBinder W(String str) {
        try {
            return this.j.y4(str);
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Override // video.like.chb
    public final void W5() {
        u1i u1iVar = this.w;
        if (u1iVar != null) {
            u1iVar.c();
        }
    }

    @Override // video.like.chb
    public final void Xg(boolean z2, s7b s7bVar) {
        if (this.w != null) {
            jm0 jm0Var = (jm0) h1(mba.class);
            u1i u1iVar = this.w;
            u1iVar.getClass();
            jm0Var.l(new v1i(u1iVar, z2, s7bVar));
        }
    }

    public final void b2() {
        this.v.post(new u());
    }

    @Override // video.like.chb
    public final int f1() throws RemoteException {
        asa asaVar = this.u;
        if (asaVar != null) {
            return asaVar.f1();
        }
        return 0;
    }

    @Override // video.like.chb
    public final void f5() {
        tjf.v();
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    @Override // video.like.chb
    public final int fb() throws RemoteException {
        int z2 = e2l.z();
        ?? r1 = this.n;
        int c2 = r1 != 0 ? r1.c() : 0;
        if (z2 != 2 || c2 == 2) {
            return z2;
        }
        return 0;
    }

    @Override // video.like.chb
    public final long ha() throws RemoteException {
        return C;
    }

    public final asa i2() {
        return this.u;
    }

    public final void i3(boolean z2) {
        this.z.K(z2);
        if (z2) {
            this.b.disconnect();
            this.u.disconnect();
            lbl.v().getClass();
            aih.w().v();
            V1();
        }
    }

    @Override // video.like.chb
    public final long i4() {
        return this.y.z();
    }

    public final void j2(long j2, byte b2) {
        this.y.m(j2, b2);
    }

    @Override // video.like.chb
    public final void j3(String str) {
        String[] split = str.split(",");
        int[] iArr = new int[split.length];
        for (int i2 = 0; i2 < split.length; i2++) {
            try {
                iArr[i2] = Integer.valueOf(split[i2]).intValue();
            } catch (Exception unused) {
            }
        }
        this.u.N1(iArr);
    }

    @Override // video.like.chb
    public final void j5(String str, int i2, String str2, String str3, int i3, zua zuaVar) {
        this.v.post(new o(str, i2, str2, str3, i3, zuaVar));
    }

    @Override // video.like.chb
    public final void j9(long j2, byte[] bArr, boolean z2, int i2, int i3, byte b2, int i4, boolean z3, zua zuaVar) throws RemoteException {
        this.v.post(new c(zuaVar, j2, bArr, z2, i2, i3, b2, i4, z3));
    }

    @Override // video.like.chb
    public final void jd(String str) throws RemoteException {
        no7.x().b = str;
        int i2 = sip.z;
    }

    public final String l1() {
        InetSocketAddress d2;
        asa asaVar = this.u;
        return (asaVar.F() != 2 || (d2 = asaVar.d2()) == null) ? RenderCollectInfo.INFO_GL_INVALID : d2.toString();
    }

    public final void l3(boolean z2) throws RemoteException {
        com.facebook.appevents.s.z("setUseZstd ", "YYClient", z2);
        this.u.W1(z2);
    }

    @Override // video.like.chb
    public final void lh(long j2, byte[] bArr, boolean z2, zua zuaVar, String[] strArr, String[] strArr2, String str, int i2, byte b2, int i3) {
        StringBuilder y2 = t9.y(j2, "### YYClient register phone with pin code:", ",code:");
        y2.append(new String(bArr));
        y2.append(",invitedCode:");
        y2.append(str);
        hrp.u("like-app", y2.toString());
        this.v.post(new h(zuaVar, bArr, j2, z2, strArr, strArr2, str, i2, b2, i3));
    }

    public final int m1() {
        return this.u.K1();
    }

    @Override // video.like.chb
    public final void m2(String str, String str2, String str3, byte[] bArr, zua zuaVar) {
        this.v.post(new i(str, str2, str3, bArr, zuaVar));
    }

    @Override // video.like.chb
    public final void m6(String str, String str2) {
        j5d.y(this.f11853x, str, str2);
    }

    public final void n2(byte b2, int i2, long j2) {
        this.y.n(b2, i2, j2);
    }

    @Override // video.like.dsa
    public final void onLinkdConnCookieChanged(int i2, byte[] bArr) {
    }

    @Override // video.like.dsa
    public final void onLinkdConnStat(int i2) {
        hrp.u("YYClient", "YYClient onLinkdConnStat:" + i2);
        ((BroadcastBus) sg.bigo.core.eventbus.z.z()).x(null, "video.like.action.LINKD_CONN_CHANGE");
        Handler handler = this.v;
        if (handler != null) {
            handler.removeCallbacks(this.p);
        }
        hbs hbsVar = this.z;
        ibs.x(this.f11853x, hbsVar.D(), this.u.isConnected());
        sg.bigo.live.manager.setting.v vVar = (sg.bigo.live.manager.setting.v) h1(ISettingManager.class);
        if (vVar != null) {
            vVar.e().onLinkdConnStat(i2);
        }
        if (i2 != 2) {
            if (i2 == 0) {
                if (xto.K) {
                    xto.K = false;
                    LinkedList<LinkedList<xto.y>> linkedList = xto.L;
                    com.yy.iheima.h.d(this.f11853x, "tcp_overflow", null, linkedList.toString(), TimeUnit.DAYS.toMillis(1L));
                    linkedList.clear();
                }
                if (F != 0) {
                    SystemClock.elapsedRealtime();
                }
                F = 0L;
                return;
            }
            return;
        }
        t = hbsVar.D();
        this.i = true;
        Runnable runnable = this.o;
        qdp.x(runnable);
        if (this.h) {
            qdp.v(runnable, 0L);
        } else {
            qdp.v(runnable, A);
        }
        CommonSettings x2 = d7s.x();
        if (x2 != null && !x2.stuckOptLzt202507()) {
            AppExecutors.g().x().execute(new nas(this));
        }
        F = SystemClock.elapsedRealtime();
        SDKUserData X = hbsVar.X();
        if (!hbsVar.Z1() || X == null) {
            return;
        }
        X.name = "0";
    }

    @Override // video.like.doh
    public final void onNetworkStateChanged(boolean z2) {
        if (z2) {
            M2("onNetworkStateChanged");
            G = SystemClock.elapsedRealtime();
        } else {
            if (G != 0) {
                SystemClock.elapsedRealtime();
            }
            G = 0L;
        }
    }

    public final void p2(boolean z2) {
        ibs.z = z2;
        Context context = this.f11853x;
        if (z2) {
            ibs.x(context, this.z.D(), this.u.isConnected());
        } else {
            ibs.y();
        }
    }

    public final boolean q1() {
        return this.u.P1();
    }

    @Override // video.like.chb
    public final void r1(int[] iArr) {
        this.u.r1(iArr);
    }

    @Override // video.like.chb
    public final void rc(long j2, String str, zua zuaVar, byte[] bArr) throws RemoteException {
        this.v.post(new bbs(j2, str, zuaVar, this, bArr));
    }

    @Override // video.like.chb
    public final void rd(String str, String str2, int i2, zua zuaVar) {
        this.v.post(new j(zuaVar, str, str2, i2));
    }

    @Override // video.like.chb
    public final void sf(String str, String str2, int i2, zua zuaVar) {
        hrp.u("like-app", "#### YYClient login with password,user:");
        this.v.post(new b(zuaVar, str, str2, i2));
    }

    @Override // video.like.chb
    public final void t7(final String str, final zua zuaVar) throws RemoteException {
        hrp.u("like-app", "#### YYClient loginWithAuthFree, user:" + str);
        this.v.post(new Runnable() { // from class: video.like.n9s
            @Override // java.lang.Runnable
            public final void run() {
                cas.a(cas.this, str, zuaVar);
            }
        });
    }

    @Override // video.like.chb
    public final void td(String str) throws RemoteException {
        r8n.b(str);
    }

    @Override // video.like.chb
    public final String u6() {
        try {
            return this.u.d2().getAddress().getHostAddress();
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // video.like.chb
    public final void ug(d0b d0bVar) {
        this.z.J(d0bVar);
    }

    public final void v1(long j2, String str, zua zuaVar, byte[] bArr) throws RemoteException {
        this.v.post(new xas(j2, str, zuaVar, this, bArr));
    }

    public final void v2(String str) throws RemoteException {
        this.u.J1(str);
    }

    @Override // video.like.chb
    public final void x7(oja ojaVar) throws RemoteException {
        io7.w().v(ojaVar);
    }

    public final void y2() {
        w1b w1bVar = this.g;
        if (w1bVar != null) {
            w1bVar.reset();
        }
    }

    @Override // video.like.chb
    public final boolean yf() {
        return this.l;
    }

    @Override // video.like.r3b
    public final boolean z() {
        return true;
    }
}
\n~~~\n\n## Java video/like/h1l.java\n~~~java\npackage video.like;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import android.util.Log;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Collection;
import java.util.Map;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes6.dex */
public final class h1l {
    public static <K, T> ByteBuffer a(ByteBuffer byteBuffer, Map<K, T> map, Class<T> cls) {
        if (map == null || map.size() == 0) {
            byteBuffer.putInt(0);
        } else {
            byteBuffer.putInt(map.size());
            for (Map.Entry<K, T> entry : map.entrySet()) {
                K key = entry.getKey();
                if (key instanceof Short) {
                    byteBuffer.putShort(((Short) key).shortValue());
                } else if (key instanceof Integer) {
                    byteBuffer.putInt(((Integer) key).intValue());
                } else if (key instanceof Byte) {
                    byteBuffer.put(((Byte) key).byteValue());
                } else if (key instanceof Long) {
                    byteBuffer.putLong(((Long) key).longValue());
                } else if (key instanceof String) {
                    b((String) key, byteBuffer);
                } else {
                    if (!(key instanceof byte[])) {
                        throw new IllegalStateException("marshall Map but unknown key type: ".concat(key.getClass().getName()));
                    }
                    c((byte[]) key, byteBuffer);
                }
                T value = entry.getValue();
                if (cls == Integer.class) {
                    byteBuffer.putInt(((Integer) value).intValue());
                } else if (cls == Short.class) {
                    byteBuffer.putShort(((Short) value).shortValue());
                } else if (cls == Byte.class) {
                    byteBuffer.put(((Byte) value).byteValue());
                } else if (cls == Long.class) {
                    byteBuffer.putLong(((Long) value).longValue());
                } else if (value instanceof o2g) {
                    byteBuffer = ((o2g) value).marshall(byteBuffer);
                } else if (value instanceof String) {
                    b((String) value, byteBuffer);
                } else {
                    if (!(value instanceof byte[])) {
                        throw new IllegalStateException("marshall Map but unknown value type: ".concat(value.getClass().getName()));
                    }
                    c((byte[]) value, byteBuffer);
                }
            }
        }
        return byteBuffer;
    }

    public static void b(String str, ByteBuffer byteBuffer) {
        if (str == null || str.length() <= 0) {
            byteBuffer.putShort((short) 0);
            return;
        }
        byte[] bytes = str.getBytes();
        byteBuffer.putShort((short) bytes.length);
        byteBuffer.put(bytes);
    }

    public static void c(byte[] bArr, ByteBuffer byteBuffer) {
        if (bArr == null) {
            byteBuffer.putShort((short) 0);
        } else {
            byteBuffer.putShort((short) bArr.length);
            byteBuffer.put(bArr);
        }
    }

    public static void d(byte[] bArr, ByteBuffer byteBuffer) {
        if (bArr == null) {
            byteBuffer.putInt(0);
        } else {
            byteBuffer.putInt(bArr.length);
            byteBuffer.put(bArr);
        }
    }

    public static int e(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        return byteBuffer.getInt(4);
    }

    public static ByteBuffer f(int i, o2g o2gVar) {
        int size = o2gVar.size() + 10;
        ByteBuffer allocate = ByteBuffer.allocate(size);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.putInt(size);
        allocate.putInt(i);
        allocate.putShort((short) 200);
        ByteBuffer marshall = o2gVar.marshall(allocate);
        if (marshall.position() != marshall.capacity()) {
            StringBuilder z = t23.z(i, "proto ", " marshal wrong size=");
            z.append(marshall.capacity());
            z.append(", actual=");
            z.append(marshall.position());
            z.toString();
        }
        marshall.flip();
        return marshall;
    }

    public static void g(ByteBuffer byteBuffer) {
        byteBuffer.position(10);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> void h(ByteBuffer byteBuffer, Collection<T> collection, Class<T> cls) throws InvalidProtocolData {
        T newInstance;
        try {
            int i = byteBuffer.getInt();
            for (int i2 = 0; i2 < i; i2++) {
                if (cls == Integer.class) {
                    newInstance = (T) Integer.valueOf(byteBuffer.getInt());
                } else if (cls == Short.class) {
                    newInstance = (T) Short.valueOf(byteBuffer.getShort());
                } else if (cls == Byte.class) {
                    newInstance = (T) Byte.valueOf(byteBuffer.get());
                } else if (cls == Long.class) {
                    newInstance = (T) Long.valueOf(byteBuffer.getLong());
                } else if (cls == String.class) {
                    newInstance = (T) l(byteBuffer);
                } else if (cls == byte[].class) {
                    newInstance = (T) k(byteBuffer);
                } else {
                    newInstance = cls.newInstance();
                    if (newInstance instanceof o2g) {
                        ((o2g) newInstance).unmarshall(byteBuffer);
                    } else {
                        Log.e("ProtoHelper", "IProtoHelper::unMarshall invalid elemClass type " + cls.getName());
                    }
                }
                collection.add(newInstance);
            }
        } catch (Exception e) {
            throw new InvalidProtocolData(e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @SuppressLint({"UseSparseArrays"})
    public static <K, T> void i(ByteBuffer byteBuffer, Map<K, T> map, Class<K> cls, Class<T> cls2) throws InvalidProtocolData {
        Object l;
        T newInstance;
        try {
            int i = byteBuffer.getInt();
            for (int i2 = 0; i2 < i; i2++) {
                if (cls == Short.class) {
                    l = Short.valueOf(byteBuffer.getShort());
                } else if (cls == Integer.class) {
                    l = Integer.valueOf(byteBuffer.getInt());
                } else if (cls == Byte.class) {
                    l = Byte.valueOf(byteBuffer.get());
                } else if (cls == Long.class) {
                    l = Long.valueOf(byteBuffer.getLong());
                } else if (cls == byte[].class) {
                    l = k(byteBuffer);
                } else {
                    if (cls != String.class) {
                        throw new IllegalStateException("unMarshall Map but unknown key type: " + cls.getName());
                    }
                    l = l(byteBuffer);
                }
                if (cls2 == Integer.class) {
                    newInstance = (T) Integer.valueOf(byteBuffer.getInt());
                } else if (cls2 == Short.class) {
                    newInstance = (T) Short.valueOf(byteBuffer.getShort());
                } else if (cls2 == Byte.class) {
                    newInstance = (T) Byte.valueOf(byteBuffer.get());
                } else if (cls2 == Long.class) {
                    newInstance = (T) Long.valueOf(byteBuffer.getLong());
                } else if (cls2 == byte[].class) {
                    newInstance = (T) k(byteBuffer);
                } else if (cls2 == String.class) {
                    newInstance = (T) l(byteBuffer);
                } else {
                    newInstance = cls2.newInstance();
                    if (!(newInstance instanceof o2g)) {
                        throw new IllegalStateException("unMarshall Map but unknown value type: " + cls2.getName());
                    }
                    ((o2g) newInstance).unmarshall(byteBuffer);
                }
                map.put(l, newInstance);
            }
        } catch (Exception e) {
            throw new InvalidProtocolData(e);
        }
    }

    public static byte[] j(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            int i = byteBuffer.getInt();
            if (i < 0) {
                throw new InvalidProtocolData("byteLen < 0");
            }
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public static byte[] k(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            int i = byteBuffer.getShort();
            if (i < 0) {
                i = ((short) i) & 65535;
            }
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return bArr;
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public static String l(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            int i = byteBuffer.getShort();
            if (i < 0) {
                i = ((short) i) & 65535;
            }
            if (i <= 0) {
                return null;
            }
            byte[] bArr = new byte[i];
            byteBuffer.get(bArr);
            return new String(bArr);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public static <T> ByteBuffer u(ByteBuffer byteBuffer, Collection<T> collection, Class<T> cls) {
        if (collection == null || collection.size() == 0) {
            byteBuffer.putInt(0);
        } else {
            byteBuffer.putInt(collection.size());
            for (T t : collection) {
                if (cls == Integer.class) {
                    byteBuffer.putInt(((Integer) t).intValue());
                } else if (cls == Short.class) {
                    byteBuffer.putShort(((Short) t).shortValue());
                } else if (cls == Byte.class) {
                    byteBuffer.put(((Byte) t).byteValue());
                } else if (cls == Long.class) {
                    byteBuffer.putLong(((Long) t).longValue());
                } else if (cls == String.class) {
                    b((String) t, byteBuffer);
                } else if (cls == byte[].class) {
                    c((byte[]) t, byteBuffer);
                } else {
                    if (!(t instanceof o2g)) {
                        throw new RuntimeException("unable to marshal element of class ".concat(cls.getName()));
                    }
                    byteBuffer = ((o2g) t).marshall(byteBuffer);
                }
            }
        }
        return byteBuffer;
    }

    public static String v(String str) {
        return (!TextUtils.isEmpty(str) && str.length() > 256) ? str.substring(0, 256) : str;
    }

    public static int w(byte[] bArr) {
        if (bArr != null) {
            return bArr.length + 2;
        }
        return 2;
    }

    public static <K, T> int x(Map<K, T> map) {
        int i;
        int z;
        int size;
        int i2 = 4;
        if (map != null) {
            for (Map.Entry<K, T> entry : map.entrySet()) {
                K key = entry.getKey();
                if (key instanceof Short) {
                    i = i2 + 2;
                } else if (key instanceof Integer) {
                    i = i2 + 4;
                } else if (key instanceof Long) {
                    i = i2 + 8;
                } else {
                    if (key instanceof byte[]) {
                        z = w((byte[]) key);
                    } else if (key instanceof String) {
                        z = z((String) key);
                    } else {
                        if (!(key instanceof Byte)) {
                            throw new IllegalStateException("calcMarshallSize Map but unknown key type: ".concat(key.getClass().getName()));
                        }
                        i = i2 + 1;
                    }
                    i = i2 + z;
                }
                T value = entry.getValue();
                if (value instanceof Integer) {
                    i2 = i + 4;
                } else if (value instanceof Short) {
                    i2 = i + 2;
                } else if (value instanceof Long) {
                    i2 = i + 8;
                } else {
                    if (value instanceof o2g) {
                        size = ((o2g) value).size();
                    } else if (value instanceof String) {
                        size = z((String) value);
                    } else if (value instanceof byte[]) {
                        size = w((byte[]) value);
                    } else {
                        if (!(value instanceof Byte)) {
                            throw new IllegalStateException(qo0.y(value, "calcMarshallSize Map but unknown value type: "));
                        }
                        i2 = i + 1;
                    }
                    i2 = size + i;
                }
            }
        }
        return i2;
    }

    public static <T> int y(Collection<T> collection) {
        int w;
        int i = 4;
        if (collection != null) {
            for (T t : collection) {
                if (t instanceof Integer) {
                    i += 4;
                } else if (t instanceof Short) {
                    i += 2;
                } else if (t instanceof Byte) {
                    i++;
                } else if (t instanceof Long) {
                    i += 8;
                } else {
                    if (t instanceof o2g) {
                        w = ((o2g) t).size();
                    } else if (t instanceof String) {
                        w = z((String) t);
                    } else {
                        if (!(t instanceof byte[])) {
                            throw new IllegalStateException(qo0.y(t, "IProtoHelper::calcMarshallSize invalid T type:"));
                        }
                        w = w((byte[]) t);
                    }
                    i = w + i;
                }
            }
        }
        return i;
    }

    public static int z(String str) {
        if (str != null) {
            return str.getBytes().length + 2;
        }
        return 2;
    }
}
\n~~~\n\n## Java video/like/ira.java\n~~~java\npackage video.like;

import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public interface ira extends e5b {
    Map<String, String> B();

    short C();

    boolean D(String str, String str2, fda fdaVar);

    void G(short s2, ArrayList<InetSocketAddress> arrayList);

    boolean I(String str, String str2, long j, fda fdaVar);

    void K(String str, String str2, long j, byte[] bArr, byte[] bArr2, byte[] bArr3, byte b, int i, byte b2, int i2, HashMap hashMap, fda fdaVar);

    boolean L(String str, long j, fda fdaVar);

    boolean M(String str, long j, byte b, boolean z, boolean z2, int i, boolean z3, int i2, HashMap hashMap, fda fdaVar);

    int O();

    boolean Q(String str, int i, byte[] bArr, byte b, fda fdaVar);

    boolean R(String str, String str2, int i, long j, boolean z, fda fdaVar);

    boolean S(String str, fda fdaVar);

    boolean T(String str, long j, fda fdaVar);

    void U();

    boolean V(String str, long j, int i, boolean z, byte b, int i2, String str2, byte b2, int i3, fda fdaVar);

    boolean W(String str, String str2, String str3, short s2, int i, int i2, HashMap hashMap, fda fdaVar);

    boolean X(String str, String str2, String str3, byte b, short s2, fda fdaVar);

    boolean Y(String str, fda fdaVar, String str2, int i);

    boolean Z(String str, long j, byte[] bArr, String str2, int i, fda fdaVar);

    boolean a(String str, int i, String str2, byte b, fda fdaVar);

    boolean a0();

    void b(short s2, ArrayList<String> arrayList);

    boolean c0(String str, int i, int i2, String str2, fda fdaVar);

    void d(boolean z);

    void disconnect();

    int[] getHardCodeProxyConfig(String str);

    boolean h(String str, int i, byte[] bArr, byte b, int i2, q9s q9sVar);

    boolean i(String str, String str2, o9s o9sVar);

    short j();

    boolean k(kh1 kh1Var);

    void n();

    boolean o(String str, long j, fda fdaVar);

    boolean p(String str, String str2, long j, byte[] bArr, fda fdaVar);

    boolean q(String str, fda fdaVar);

    boolean r(String str, long j, boolean z, String str2, String[] strArr, String[] strArr2, String str3, int i, byte b, int i2, fda fdaVar);

    boolean s(String str, long j, byte[] bArr, boolean z, byte b, short s2, int i, byte b2, int i2, p9s p9sVar);

    void saveBackupLbsAddress(short s2, LinkedHashMap<Integer, Short> linkedHashMap);

    void saveDefaultLbsAddress(short s2, LinkedHashMap<Integer, Short> linkedHashMap);

    void saveHardCodeProxyFromLbs(String str, short s2, LinkedHashMap<Integer, Short> linkedHashMap, short s3, int i, int i2);

    byte t();

    void v(ArrayList<InetSocketAddress> arrayList);

    boolean y(String str, String str2, fda fdaVar);
}
\n~~~\n\n## Java video/like/jm0.java\n~~~java\npackage video.like;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Base64;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.ss.android.ttve.common.TEDefine;
import com.ss.android.ttve.monitor.ApplogUtils;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.yy.sdk.config.AppUserData;
import com.yy.sdk.config.Taillight;
import com.yy.sdk.module.userinfo.SecurityPacketEncodeType;
import com.yy.sdk.protocol.userinfo.AppUserInfoMap;
import com.yy.sdk.protocol.videocommunity.RecContext;
import j$.util.Objects;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import m.x.common.utils.Utils;
import m.x.common.utils.app.PendantUtils;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.slf4j.Marker;
import sg.bigo.core.eventbus.BroadcastBus;
import sg.bigo.live.aidl.Company;
import sg.bigo.live.aidl.School;
import sg.bigo.live.model.component.luckybox.dialog.LuckyBoxAnimDialog;
import sg.bigo.live.model.live.prepare.LivePrepareFragment;
import sg.bigo.live.protocol.data.PullUserInfo;
import sg.bigo.live.uid.Uid;
import sg.bigo.sdk.push.token.AccountChangeReceiver;
import video.like.mba;
import video.like.yk3;

/* loaded from: classes3.dex */
public final class jm0 extends mba.z {
    public static final /* synthetic */ int b = 0;
    private dqa u;
    private ira v;
    private e5b w;

    /* renamed from: x, reason: collision with root package name */
    private vfa f14983x;
    private hbs y;
    private Context z;

    final class a extends t4m<phi> {
        final /* synthetic */ String val$email;
        final /* synthetic */ o7b val$listener;
        final /* synthetic */ String val$pinCode;
        final /* synthetic */ String val$pinCodeCookie;
        final /* synthetic */ boolean val$smsEnable;

        a(boolean z, String str, String str2, String str3, o7b o7bVar) {
            this.val$smsEnable = z;
            this.val$email = str;
            this.val$pinCode = str2;
            this.val$pinCodeCookie = str3;
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(phi phiVar) {
            t9k.z(3).with("canMonitor", (Object) Boolean.valueOf(this.val$smsEnable)).with("email", (Object) this.val$email).with("pincode", (Object) this.val$pinCode).with("pincodeCookie", (Object) this.val$pinCodeCookie).with(Performance.TOOL_PERFORMANCE_CODE, (Object) Integer.valueOf(phiVar.x())).report();
            if (this.val$listener != null) {
                try {
                    if (phiVar.x() == 200) {
                        this.val$listener.w();
                    } else {
                        this.val$listener.onOpFailed(phiVar.x());
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            fva.z(99, t9k.z(3).with("canMonitor", (Object) Boolean.valueOf(this.val$smsEnable)).with("email", (Object) this.val$email).with("pincode", (Object) this.val$pinCode).with("pincodeCookie", (Object) this.val$pinCodeCookie), Performance.TOOL_PERFORMANCE_CODE);
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class b extends t4m<bhi> {
        final /* synthetic */ lwa val$listener;

        b(lwa lwaVar) {
            this.val$listener = lwaVar;
        }

        @Override // video.like.t4m
        public void onResponse(bhi bhiVar) {
            if (this.val$listener != null) {
                try {
                    if (bhiVar.a() == 200) {
                        HashMap hashMap = new HashMap();
                        hashMap.put("canUnBind", Integer.valueOf(bhiVar.x()));
                        hashMap.put("emailAlreadyBind", Integer.valueOf(bhiVar.u()));
                        this.val$listener.Y(hashMap);
                    } else {
                        this.val$listener.onGetFailed(bhiVar.a());
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            lwa lwaVar = this.val$listener;
            if (lwaVar != null) {
                try {
                    lwaVar.onGetFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class c extends t4m<gti> {
        final /* synthetic */ vla val$listener;

        c(vla vlaVar) {
            this.val$listener = vlaVar;
        }

        @Override // video.like.t4m
        public void onResponse(gti gtiVar) {
            jm0 jm0Var = jm0.this;
            vla vlaVar = this.val$listener;
            jm0Var.getClass();
            jm0.B(gtiVar, vlaVar);
        }

        @Override // video.like.t4m
        public void onTimeout() {
            vla vlaVar = this.val$listener;
            if (vlaVar != null) {
                try {
                    vlaVar.g1(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class d extends t4m<gti> {
        final /* synthetic */ vla val$listener;

        d(vla vlaVar) {
            this.val$listener = vlaVar;
        }

        @Override // video.like.t4m
        public void onResponse(gti gtiVar) {
            jm0 jm0Var = jm0.this;
            vla vlaVar = this.val$listener;
            jm0Var.getClass();
            jm0.B(gtiVar, vlaVar);
        }

        @Override // video.like.t4m
        public void onTimeout() {
            vla vlaVar = this.val$listener;
            if (vlaVar != null) {
                try {
                    vlaVar.g1(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class e extends t4m<x4j> {
        final /* synthetic */ vla val$listener;

        e(vla vlaVar) {
            this.val$listener = vlaVar;
        }

        @Override // video.like.t4m
        public void onResponse(x4j x4jVar) {
            vla vlaVar = this.val$listener;
            if (vlaVar != null) {
                try {
                    vlaVar.mg(x4jVar.y, x4jVar.z, 0, x4jVar.f20732x);
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            vla vlaVar = this.val$listener;
            if (vlaVar != null) {
                try {
                    vlaVar.g1(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class f extends t4m<d9j> {
        final /* synthetic */ o7b val$listener;

        f(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(d9j d9jVar) {
            jm0 jm0Var = jm0.this;
            o7b o7bVar = this.val$listener;
            jm0Var.getClass();
            if (o7bVar != null) {
                byte b = d9jVar.g;
                try {
                    if (b == 0) {
                        o7bVar.w();
                    } else {
                        o7bVar.onOpFailed(b);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class g extends t4m<nvi> {
        final /* synthetic */ dma val$listener;

        g(dma dmaVar) {
            this.val$listener = dmaVar;
        }

        @Override // video.like.t4m
        public void onResponse(nvi nviVar) {
            jm0 jm0Var = jm0.this;
            dma dmaVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (dmaVar != null) {
                int i2 = nviVar.l;
                try {
                    if (i2 == 0) {
                        dmaVar.cc(nviVar.k, nviVar.i, nviVar.j, nviVar.f16726m);
                    } else {
                        dmaVar.onGetFailed(i2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            dma dmaVar = this.val$listener;
            if (dmaVar != null) {
                try {
                    dmaVar.onGetFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class h extends t4m<b5j> {
        final /* synthetic */ oba val$listener;

        h(oba obaVar) {
            this.val$listener = obaVar;
        }

        @Override // video.like.t4m
        public void onResponse(b5j b5jVar) {
            jm0 jm0Var = jm0.this;
            oba obaVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (obaVar != null) {
                int i2 = b5jVar.i;
                try {
                    if (i2 != 200) {
                        obaVar.y7(i2);
                    } else {
                        HashMap<String, Uid> hashMap = b5jVar.h;
                        int size = hashMap.size();
                        if (size <= 0) {
                            obaVar.y7(b5jVar.i);
                        } else {
                            int[] iArr = new int[size];
                            String[] strArr = new String[size];
                            int i3 = 0;
                            for (Map.Entry<String, Uid> entry : hashMap.entrySet()) {
                                strArr[i3] = entry.getKey();
                                iArr[i3] = entry.getValue().uintValue();
                                i3++;
                            }
                            obaVar.Ac(iArr, strArr);
                        }
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            oba obaVar = this.val$listener;
            if (obaVar != null) {
                try {
                    obaVar.y7(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class i extends t4m<bti> {
        final /* synthetic */ r val$req;

        i(r rVar) {
            this.val$req = rVar;
        }

        @Override // video.like.t4m
        public void onResponse(bti btiVar) {
            lba lbaVar;
            jm0 jm0Var = jm0.this;
            r rVar = this.val$req;
            int i = jm0.b;
            jm0Var.getClass();
            if (rVar == null || (lbaVar = rVar.z) == null) {
                return;
            }
            lbaVar.y(btiVar.g, new HashMap());
        }

        @Override // video.like.t4m
        public void onTimeout() {
            lba lbaVar;
            r rVar = this.val$req;
            if (rVar == null || (lbaVar = rVar.z) == null) {
                return;
            }
            lbaVar.z(13);
        }
    }

    final class j extends t4m<h0j> {
        final /* synthetic */ dqa val$l;

        j(dqa dqaVar) {
            this.val$l = dqaVar;
        }

        @Override // video.like.t4m
        public void onResponse(h0j h0jVar) {
            jm0 jm0Var = jm0.this;
            dqa dqaVar = this.val$l;
            int i = jm0.b;
            jm0Var.getClass();
            if (dqaVar != null) {
                int i2 = h0jVar.g;
                try {
                    if (i2 == 0) {
                        dqaVar.d3(h0jVar.h, null);
                    } else {
                        dqaVar.T0(i2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            dqa dqaVar = this.val$l;
            if (dqaVar != null) {
                try {
                    dqaVar.T0(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class k extends t4m<bki> {
        final /* synthetic */ lwa val$listener;

        k(lwa lwaVar) {
            this.val$listener = lwaVar;
        }

        @Override // video.like.t4m
        public void onResponse(bki bkiVar) {
            jm0 jm0Var = jm0.this;
            lwa lwaVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            Objects.toString(bkiVar);
            if (lwaVar != null) {
                try {
                    int i2 = bkiVar.y;
                    if (i2 == 0) {
                        lwaVar.Y(bkiVar.f11573x);
                    } else {
                        lwaVar.onGetFailed(i2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            lwa lwaVar = this.val$listener;
            if (lwaVar != null) {
                try {
                    lwaVar.onGetFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class l extends t4m<ali> {
        final /* synthetic */ s7b val$listener;

        l(s7b s7bVar) {
            this.val$listener = s7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(ali aliVar) {
            jm0 jm0Var = jm0.this;
            s7b s7bVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (s7bVar != null) {
                try {
                    s7bVar.Yd(aliVar.i, aliVar.j);
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            s7b s7bVar = this.val$listener;
            if (s7bVar != null) {
                try {
                    s7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class m extends t4m<cmj> {
        final /* synthetic */ o7b val$listener;

        m(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(cmj cmjVar) {
            jm0 jm0Var = jm0.this;
            o7b o7bVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (o7bVar != null) {
                try {
                    short s2 = cmjVar.h;
                    if (s2 == 0) {
                        o7bVar.w();
                    } else {
                        o7bVar.onOpFailed(s2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class n extends t4m<l5j> {
        final /* synthetic */ lwa val$listener;

        n(lwa lwaVar) {
            this.val$listener = lwaVar;
        }

        @Override // video.like.t4m
        public void onResponse(l5j l5jVar) {
            jm0 jm0Var = jm0.this;
            lwa lwaVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (lwaVar != null) {
                try {
                    short s2 = l5jVar.h;
                    if (s2 == 0) {
                        lwaVar.Y(l5jVar.i);
                    } else {
                        lwaVar.onGetFailed(s2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            lwa lwaVar = this.val$listener;
            if (lwaVar != null) {
                try {
                    lwaVar.onGetFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class o extends t4m<c3j> {
        final /* synthetic */ o7b val$listener;

        o(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(c3j c3jVar) {
            jm0.v(jm0.this, c3jVar, this.val$listener);
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class p implements fda {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ lwa f14984x;
        final /* synthetic */ String y;
        final /* synthetic */ String z;

        p(String str, String str2, lwa lwaVar) {
            this.z = str;
            this.y = str2;
            this.f14984x = lwaVar;
        }

        @Override // video.like.fda
        public final void onResult(Bundle bundle) {
            int i = bundle.getInt("result_code", 12);
            lme.d(i, this.z);
            byte[] byteArray = bundle.getByteArray("salt");
            bundle.getByteArray("new_salt");
            lwa lwaVar = this.f14984x;
            try {
                if (i == 0) {
                    hrp.u("yysdk-app", "AppUMgr:updatePassword onGetPasswordSaltSucceed.");
                    String str = this.y;
                    lwaVar.Y(com.appsflyer.internal.l.z("saltedpwdMd5", str == null ? null : Utils.a(str, byteArray)));
                } else {
                    hrp.u("yysdk-app", "AppUMgr:updatePassword onGetPasswordSaltFailed.");
                    if (lwaVar == null) {
                    } else {
                        lwaVar.onGetFailed(13);
                    }
                }
            } catch (RemoteException unused) {
            }
        }
    }

    final class q extends t4m<fuj> {
        final /* synthetic */ r val$req;

        q(r rVar) {
            this.val$req = rVar;
        }

        @Override // video.like.t4m
        public void onResponse(fuj fujVar) {
            lba lbaVar;
            jm0 jm0Var = jm0.this;
            r rVar = this.val$req;
            int i = jm0.b;
            jm0Var.getClass();
            if (rVar == null || (lbaVar = rVar.z) == null) {
                return;
            }
            lbaVar.y(Uid.transformInt2Uid(fujVar.u), new HashMap());
        }

        @Override // video.like.t4m
        public void onTimeout() {
            lba lbaVar;
            r rVar = this.val$req;
            if (rVar == null || (lbaVar = rVar.z) == null) {
                return;
            }
            lbaVar.z(13);
        }
    }

    static class r {
        lba z;
    }

    final class u extends t4m<puj> {
        final /* synthetic */ pdb val$listener;
        final /* synthetic */ int val$pin;
        final /* synthetic */ boolean val$smsEnable;

        u(boolean z, int i, pdb pdbVar) {
            this.val$smsEnable = z;
            this.val$pin = i;
            this.val$listener = pdbVar;
        }

        @Override // video.like.t4m
        public void onResponse(puj pujVar) {
            fva.z(pujVar.z, t9k.z(3).with("canMonitor", (Object) Boolean.valueOf(this.val$smsEnable)).with("pincode", (Object) Integer.valueOf(this.val$pin)), Performance.TOOL_PERFORMANCE_CODE);
            jm0 jm0Var = jm0.this;
            pdb pdbVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (pdbVar != null) {
                try {
                    int i2 = pujVar.z;
                    if (i2 == 200) {
                        pdbVar.w();
                    } else {
                        pdbVar.hc(i2, pujVar.v);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            fva.z(99, t9k.z(3).with("canMonitor", (Object) Boolean.valueOf(this.val$smsEnable)).with("pincode", (Object) Integer.valueOf(this.val$pin)), Performance.TOOL_PERFORMANCE_CODE);
            pdb pdbVar = this.val$listener;
            if (pdbVar != null) {
                try {
                    pdbVar.hc(13, 0);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class v extends t4m<x5j> {
        final /* synthetic */ lwa val$listener;

        v(lwa lwaVar) {
            this.val$listener = lwaVar;
        }

        @Override // video.like.t4m
        public void onResponse(x5j x5jVar) {
            jm0 jm0Var = jm0.this;
            lwa lwaVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (lwaVar != null) {
                try {
                    int i2 = x5jVar.h;
                    if (i2 == 0) {
                        lwaVar.Y(x5jVar.i);
                    } else {
                        lwaVar.onGetFailed(i2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            lwa lwaVar = this.val$listener;
            if (lwaVar != null) {
                try {
                    lwaVar.onGetFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class w extends t4m<dqj> {
        final /* synthetic */ o7b val$listener;

        w(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(dqj dqjVar) {
            jm0 jm0Var = jm0.this;
            o7b o7bVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (o7bVar != null) {
                int i2 = dqjVar.g;
                try {
                    if (i2 == 0) {
                        o7bVar.w();
                    } else {
                        o7bVar.onOpFailed(i2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class x extends t4m<kpj> {
        final /* synthetic */ o7b val$listener;

        x(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(kpj kpjVar) {
            jm0 jm0Var = jm0.this;
            o7b o7bVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (o7bVar != null) {
                int i2 = kpjVar.g;
                try {
                    if (i2 == 0) {
                        o7bVar.w();
                    } else {
                        o7bVar.onOpFailed(i2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class y extends t4m<epj> {
        final /* synthetic */ o7b val$listener;

        y(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(epj epjVar) {
            jm0 jm0Var = jm0.this;
            o7b o7bVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (o7bVar != null) {
                byte b = epjVar.h;
                try {
                    if (b == 0) {
                        o7bVar.w();
                    } else {
                        o7bVar.onOpFailed(b);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class z extends t4m<gji> {
        final /* synthetic */ o7b val$listener;

        z(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.t4m
        public void onResponse(gji gjiVar) {
            jm0 jm0Var = jm0.this;
            o7b o7bVar = this.val$listener;
            int i = jm0.b;
            jm0Var.getClass();
            if (o7bVar != null) {
                try {
                    short s2 = gjiVar.f;
                    if (s2 == 200) {
                        o7bVar.w();
                    } else {
                        o7bVar.onOpFailed(s2);
                    }
                } catch (RemoteException unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            o7b o7bVar = this.val$listener;
            if (o7bVar != null) {
                try {
                    o7bVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    public jm0(Context context, hbs hbsVar, vfa vfaVar, e5b e5bVar, ira iraVar) {
        this.z = context;
        this.y = hbsVar;
        this.f14983x = vfaVar;
        this.w = e5bVar;
        this.v = iraVar;
        e5bVar.J(new nm0(this));
        e5bVar.J(new pm0(this));
    }

    public static void B(gti gtiVar, vla vlaVar) {
        if (vlaVar != null) {
            try {
                if (TextUtils.isEmpty(gtiVar.f13781x)) {
                    vlaVar.g1(gtiVar.v);
                } else {
                    vlaVar.mg(gtiVar.v, gtiVar.y, gtiVar.w, gtiVar.f13781x);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public static boolean C(Context context) {
        try {
            return vye.x(context, "android.permission.RECEIVE_SMS") == 0;
        } catch (RuntimeException e2) {
            hrp.w("yysdk-app", "hasReceiveSMSPermission", e2);
            return false;
        }
    }

    static void a(jm0 jm0Var, gdj gdjVar) {
        dqa dqaVar = jm0Var.u;
        if (dqaVar != null) {
            try {
                dqaVar.d3(gdjVar.y, null);
            } catch (RemoteException unused) {
            }
        }
    }

    static void b(jm0 jm0Var, wsj wsjVar) {
        jm0Var.getClass();
        if (wsjVar.f20595x != 0) {
            hbs hbsVar = jm0Var.y;
            if (hbsVar.sc() == wsjVar.f20595x) {
                Context context = jm0Var.z;
                sg.bigo.live.storage.y.z(context).y(Marker.ANY_NON_NULL_MARKER + hbsVar.sc());
                hbsVar.b8(0L);
                hbsVar.F6(hbsVar.e2() & 16);
                zv1.u().getClass();
                if (j8l.x() == null) {
                    hrp.d("bigo-push", "onLogout but push sdk not inited");
                } else {
                    Context x2 = j8l.x();
                    Intent intent = new Intent(j8l.x(), (Class<?>) AccountChangeReceiver.class);
                    intent.setPackage(x2.getPackageName());
                    x2.sendBroadcast(intent);
                }
                cas.U0(context, 30, "", 0L);
                ((BroadcastBus) sg.bigo.core.eventbus.z.z()).x(null, "video.like.action.KICKOFF");
            }
        }
    }

    static void e(jm0 jm0Var, luj lujVar, o7b o7bVar) {
        ((pl3) jm0Var.f14983x).u().getClass();
        if (o7bVar != null) {
            int i2 = lujVar.z;
            try {
                if (i2 == 200) {
                    o7bVar.w();
                } else {
                    o7bVar.onOpFailed(i2);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    static void f(jm0 jm0Var, String str, String str2, int i2, int i3, int i4, String str3, byte[] bArr, String str4, String str5, HashMap hashMap, um0 um0Var) {
        ira iraVar = jm0Var.v;
        if (iraVar == null || t2.v() == null) {
            return;
        }
        iraVar.k(t2.v().b(str, gn0.w().getApplicationContext(), jm0Var.v, um0Var, str2, i2, i3, i4, str3, bArr, str4, str5, hashMap));
    }

    static void h(jm0 jm0Var, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, HashMap hashMap, o7b o7bVar) {
        jm0Var.getClass();
        kuj kujVar = new kuj();
        jm0Var.y.getClass();
        kujVar.z = 48;
        kujVar.f15491x = bArr2 == null ? null : Utils.a(new String(bArr2), bArr).getBytes();
        kujVar.w = bArr4 != null ? Utils.a(new String(bArr4), bArr3).getBytes() : null;
        kujVar.v = bArr3;
        kujVar.u = sg.bigo.live.storage.x.z().longValue();
        kujVar.b = hashMap;
        jm0Var.w.x(kujVar, new qm0(jm0Var, o7bVar));
    }

    static void v(jm0 jm0Var, c3j c3jVar, o7b o7bVar) {
        jm0Var.getClass();
        short s2 = c3jVar.w;
        boolean z2 = s2 == 200 || s2 == 0;
        if (z2) {
            hbs hbsVar = jm0Var.y;
            hbsVar.X().token = c3jVar.v;
            hbsVar.X().save();
        }
        if (o7bVar != null) {
            try {
                if (z2) {
                    o7bVar.w();
                } else {
                    o7bVar.onOpFailed(c3jVar.w);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public final void A(vla vlaVar) {
        w4j w4jVar = new w4j();
        w4jVar.z = s1l.v().u();
        w4jVar.y = "s1ci8dn5zv9ikt3sln0yjzh9594rkxg0";
        this.w.x(w4jVar, new e(vlaVar));
    }

    @Override // video.like.mba
    public final void B6(int i2, int i3, String str, int[] iArr, String[] strArr, o7b o7bVar) {
        c9j c9jVar = new c9j();
        c9jVar.d = i2;
        c9jVar.f = i3;
        c9jVar.g = str;
        this.y.getClass();
        c9jVar.i = 48;
        if (iArr != null && strArr != null && iArr.length == strArr.length) {
            for (int i4 = 0; i4 < iArr.length; i4++) {
                c9jVar.h.add(new mtb(iArr[i4], strArr[i4]));
            }
        }
        this.w.x(c9jVar, new f(o7bVar));
    }

    @Override // video.like.mba
    public final void D6(int i2, int i3, String str, String str2, String str3, int i4, String str4, o7b o7bVar) {
        jpj jpjVar = new jpj();
        HashSet<Integer> hashSet = Utils.f;
        jpjVar.g = i2;
        jpjVar.h = i3;
        hbs hbsVar = this.y;
        hbsVar.getClass();
        jpjVar.c = 48;
        jpjVar.i = str;
        jpjVar.j = str2;
        jpjVar.l = hbsVar.F1();
        jpjVar.f15030m = str3;
        jpjVar.f = i4;
        jpjVar.n = str4;
        jpjVar.k = q95.d(this.z);
        this.w.e(jpjVar, new x(o7bVar), p1l.y(jpjVar).z());
    }

    public final void H(String str) throws RemoteException {
        hrp.u("yysdk-app", "AppUMgr:mailUpdatePassword email=" + str);
        cas.e1(this.v, q8n.k().V((byte) 15), str, (byte) 1, new rm0());
    }

    @Override // video.like.mba
    public final void Ha(int i2, int i3, String str, String str2, String str3, int i4, String str4, o7b o7bVar) {
        cqj cqjVar = new cqj();
        cqjVar.g = i2;
        cqjVar.h = i3;
        hbs hbsVar = this.y;
        hbsVar.getClass();
        cqjVar.c = 48;
        cqjVar.i = str;
        cqjVar.j = str2;
        cqjVar.l = hbsVar.F1();
        cqjVar.f12041m = str3;
        cqjVar.f = i4;
        cqjVar.n = str4;
        cqjVar.k = q95.d(this.z);
        this.w.e(cqjVar, new w(o7bVar), p1l.y(cqjVar).z());
    }

    public final void J(String[] strArr, oba obaVar) {
        if (strArr == null || strArr.length <= 0) {
            return;
        }
        a5j a5jVar = new a5j();
        this.y.getClass();
        a5jVar.c = 48;
        ArrayList<String> arrayList = new ArrayList<>();
        for (String str : strArr) {
            arrayList.add(str);
        }
        a5jVar.f = arrayList;
        this.w.e(a5jVar, new h(obaVar), p1l.y(a5jVar).z());
    }

    public final void K(String str, kba kbaVar) {
        euj eujVar = new euj();
        this.y.getClass();
        eujVar.z = 48;
        eujVar.f12893x = str;
        eujVar.w = 0;
        r rVar = new r();
        rVar.z = new lba(kbaVar);
        this.w.x(eujVar, new q(rVar));
    }

    @Override // video.like.mba
    public final void K6(String str, lwa lwaVar) throws RemoteException {
        ahi ahiVar = new ahi();
        ahiVar.a(str);
        zva v2 = t2.v();
        if (v2 != null) {
            ahiVar.x(v2.b1());
            ahiVar.u(v2.y());
        }
        this.w.x(ahiVar, new b(lwaVar));
    }

    public final void M(dqa dqaVar) {
        this.u = dqaVar;
    }

    @Override // video.like.mba
    public final void P3(int[] iArr, ArrayList arrayList, lwa lwaVar) {
        g5j g5jVar = new g5j();
        this.y.getClass();
        g5jVar.c = 48;
        g5jVar.g = arrayList;
        for (int i2 : iArr) {
            g5jVar.f.add(Uid.from(i2));
        }
        this.w.e(g5jVar, new lm0(this, lwaVar), p1l.y(g5jVar).z());
    }

    @Override // video.like.mba
    public final void Qb(int[] iArr, lwa lwaVar) {
        w5j w5jVar = new w5j();
        this.y.getClass();
        w5jVar.c = 48;
        w5jVar.f = Utils.m(this.z).toString();
        for (int i2 : iArr) {
            w5jVar.g.add(Uid.from(i2));
        }
        this.w.x(w5jVar, new v(lwaVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:45:0x01e9, code lost:
    
        if (android.text.TextUtils.isEmpty(r0) != false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0376  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x03de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x03a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x038e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0378  */
    @Override // video.like.mba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void S6(AppUserInfoMap appUserInfoMap) {
        int parseInt;
        String str;
        String str2;
        mm4.z(this.z).getClass();
        HashMap<String, String> hashMap = appUserInfoMap.infos;
        AppUserData y2 = this.y.y();
        String str3 = hashMap.get("telphone");
        if (TextUtils.isEmpty(str3)) {
            y2.phoneNo = 0L;
        } else {
            try {
                y2.phoneNo = Long.parseLong(str3);
            } catch (NumberFormatException unused) {
                y2.phoneNo = 0L;
            }
        }
        y2.nickName = hashMap.get("nick_name");
        y2.url = hashMap.get("data1");
        y2.middleUrl = hashMap.get("data5");
        y2.mRegisterTime = hashMap.get("registertime");
        y2.videoProducerLevel = hashMap.get("video_producer_level");
        try {
            String str4 = hashMap.get("fans_group_count");
            if (!TextUtils.isEmpty(str4)) {
                y2.fansGroupChatCount = Integer.parseInt(str4);
            }
            String str5 = hashMap.get(RecContext.RESERVE_KEY_INTEREST_YEAR);
            if (TextUtils.isEmpty(str5)) {
                y2.interestBirthYear = 0;
            } else {
                y2.interestBirthYear = Integer.parseInt(str5);
            }
        } catch (Exception unused2) {
        }
        y2.interestGender = hashMap.get(RecContext.RESERVE_KEY_INTEREST_GENDER);
        y2.interestTag = hashMap.get(RecContext.RESERVE_KEY_NEW_INTEREST_TAG);
        sg.bigo.live.pref.z.h().s().a(y2.interestTag);
        y2.interestVideoLanguage = hashMap.get(RecContext.RESERVE_KEY_INTEREST_LANG);
        sg.bigo.live.pref.z.a().v.a(y2.interestVideoLanguage);
        y2.profileAdSwitch = "1".equals(hashMap.get("profile_ad_switch"));
        y2.monetizationSwitch = "1".equals(hashMap.get("monetization_switch"));
        String str6 = hashMap.get("profile_show_gender");
        String str7 = hashMap.get("profile_show_age");
        y2.showProfileGender = "1".equals(str6);
        y2.showProfileAge = "1".equals(str7);
        y2.signatureRKNLinks = fkq.B(hashMap);
        String str8 = hashMap.get("yyuid");
        if (TextUtils.isEmpty(str8)) {
            y2.yyUid = 0;
        } else {
            y2.yyUid = Integer.valueOf(str8).intValue();
        }
        String str9 = hashMap.get("loc");
        if (TextUtils.isEmpty(str9)) {
            y2.location = null;
        } else {
            y2.location = str9;
        }
        String str10 = hashMap.get("bind_status");
        if (!TextUtils.isEmpty(str10)) {
            int intValue = Integer.valueOf(str10).intValue();
            y2.bindStatus = intValue;
            if ((intValue & 1) != 0) {
                y2.bigoId = hashMap.get(LuckyBoxAnimDialog.SVGA_KEY_NAME);
            } else {
                y2.bigoId = "";
            }
            int i2 = y2.bindStatus;
            if ((i2 & 4) == 0 && (i2 & 2) == 0) {
                y2.email = "";
            } else {
                y2.email = hashMap.get("account_mail");
            }
        }
        y2.mChatBubbleJson = hashMap.get("msgbubble");
        String str11 = hashMap.get("data2");
        if (!TextUtils.isEmpty(str11)) {
            try {
                JSONObject jSONObject = new JSONObject(str11);
                y2.gender = jSONObject.optString(InneractiveMediationDefs.KEY_GENDER);
                y2.bigUrl = jSONObject.optString("bigUrl");
            } catch (JSONException e2) {
                tjf.w("like-app", "parseContactBasicInfoJson parse json failed:" + str11, e2);
            }
        }
        String str12 = hashMap.get("data4");
        if (!TextUtils.isEmpty(str12)) {
            if (str12.startsWith(TEDefine.FACE_BEAUTY_NULL) || str12.startsWith("NULL")) {
                str12 = str12.substring(4, str12.length());
            }
            String str13 = str12;
            try {
                JSONObject jSONObject2 = new JSONObject(str13);
                y2.authType = jSONObject2.optInt(LivePrepareFragment.SAVE_KEY_AUTH_TYPE, 0);
                y2.authInfo = jSONObject2.optString("auth_info");
                y2.signature = jSONObject2.optString("st");
            } catch (JSONException e3) {
                tjf.w("like-app", "parseSubUserInfoJson parse json failed:" + str13, e3);
            }
        }
        String str14 = hashMap.get("data6");
        if (!TextUtils.isEmpty(str14)) {
            try {
                JSONObject jSONObject3 = new JSONObject(str14);
                JSONObject optJSONObject = jSONObject3.optJSONObject("fb");
                JSONObject optJSONObject2 = jSONObject3.optJSONObject("tw");
                JSONObject optJSONObject3 = jSONObject3.optJSONObject(LivePrepareFragment.SHARE_TYPE_VK);
                JSONObject optJSONObject4 = jSONObject3.optJSONObject("yt");
                JSONObject optJSONObject5 = jSONObject3.optJSONObject("ig");
                JSONObject optJSONObject6 = jSONObject3.optJSONObject("weibo");
                JSONObject optJSONObject7 = jSONObject3.optJSONObject("ok");
                if (optJSONObject != null) {
                    y2.fbUidName = optJSONObject.optString("name");
                    y2.fbUrlSwitch = optJSONObject.optString("status");
                }
                if (optJSONObject2 != null) {
                    y2.twUidName = optJSONObject2.optString("name");
                    y2.twUrlSwitch = optJSONObject2.optString("status");
                }
                if (optJSONObject3 != null) {
                    y2.vkUidName = optJSONObject3.optString("name");
                    y2.vkUrlSwitch = optJSONObject3.optString("status");
                }
                if (optJSONObject4 != null) {
                    y2.youtubeUidName = optJSONObject4.optString("name");
                    y2.youtubeUrlSwitch = optJSONObject4.optString("status");
                }
                if (optJSONObject5 != null) {
                    y2.instagramUidName = optJSONObject5.optString("name");
                    y2.instagramUrlSwitch = optJSONObject5.optString("status");
                }
                if (optJSONObject6 != null) {
                    y2.weiboUidName = optJSONObject6.optString("name");
                    y2.weiboUrlSwitch = optJSONObject6.optString("status");
                }
                if (optJSONObject7 != null) {
                    y2.okUidName = optJSONObject7.optString("name");
                    y2.okUrlSwitch = optJSONObject7.optString("status");
                }
                JSONObject optJSONObject8 = jSONObject3.optJSONObject("extra_attr");
                if (optJSONObject8 != null) {
                    y2.birthday = optJSONObject8.optString("birthday");
                    y2.hometown = optJSONObject8.optString("hometown");
                    JSONArray optJSONArray = optJSONObject8.optJSONArray("education");
                    if (optJSONArray != null) {
                        y2.schools = School.parseFromJsonArray(optJSONArray);
                    }
                    JSONArray optJSONArray2 = optJSONObject8.optJSONArray("career");
                    if (optJSONArray2 != null) {
                        y2.companies = Company.parseFromJsonArray(optJSONArray2);
                    }
                }
            } catch (JSONException e4) {
                tjf.w("like-app", "parseThirdPartyInfoJson parse json failed:" + str14, e4);
            }
        }
        y2.medal = ym0.y(hashMap.get("logo"));
        y2.liveMedal = oaf.A(hashMap.get("live_logo"));
        y2.taillight = Taillight.parse(hashMap);
        String str15 = hashMap.get(PullUserInfo.WEALTH_LEVEL);
        if (!TextUtils.isEmpty(str15)) {
            try {
                parseInt = Integer.parseInt(str15);
            } catch (Exception unused3) {
            }
            y2.weathLevel = parseInt;
            y2.avatarDeck = ym0.z(hashMap.get("logo"));
            y2.christmasInfo = hashMap.get("active_activity");
            y2.pendantUrl = PendantUtils.z(hashMap.get("pendant"));
            String str16 = hashMap.get("PGC");
            y2.userAuthData = !TextUtils.isEmpty(str16) ? null : ceq.v(str16);
            String str17 = hashMap.get("photoframe");
            y2.avatarDeckData = !TextUtils.isEmpty(str17) ? null : e71.z(str17);
            str = hashMap.get("current_phone");
            if (TextUtils.isEmpty(str)) {
                try {
                    y2.curPhoneOnSvr = Long.parseLong(str);
                } catch (NumberFormatException unused4) {
                    y2.curPhoneOnSvr = 0L;
                }
            } else {
                y2.curPhoneOnSvr = 0L;
            }
            y2.small_album = hashMap.get("small_album");
            y2.mid_album = hashMap.get("mid_album");
            y2.big_album = hashMap.get("big_album");
            str2 = hashMap.get("pri_account_switch");
            if (!TextUtils.isEmpty(str2)) {
                try {
                    y2.isPrivateAccount = 1 == Integer.parseInt(str2);
                } catch (Exception e5) {
                    eva.z(e5, "parse isPrivateAccount e: ", "like-database");
                }
            }
            y2.save();
        }
        parseInt = 0;
        y2.weathLevel = parseInt;
        y2.avatarDeck = ym0.z(hashMap.get("logo"));
        y2.christmasInfo = hashMap.get("active_activity");
        y2.pendantUrl = PendantUtils.z(hashMap.get("pendant"));
        String str162 = hashMap.get("PGC");
        y2.userAuthData = !TextUtils.isEmpty(str162) ? null : ceq.v(str162);
        String str172 = hashMap.get("photoframe");
        y2.avatarDeckData = !TextUtils.isEmpty(str172) ? null : e71.z(str172);
        str = hashMap.get("current_phone");
        if (TextUtils.isEmpty(str)) {
        }
        y2.small_album = hashMap.get("small_album");
        y2.mid_album = hashMap.get("mid_album");
        y2.big_album = hashMap.get("big_album");
        str2 = hashMap.get("pri_account_switch");
        if (!TextUtils.isEmpty(str2)) {
        }
        y2.save();
    }

    @Override // video.like.mba
    public final void V6(int i2, HashMap hashMap, o7b o7bVar) {
        cji cjiVar = new cji();
        this.y.getClass();
        cjiVar.c = 48;
        cjiVar.f = (byte) i2;
        cjiVar.g = hashMap;
        this.w.x(cjiVar, new km0(this, o7bVar));
    }

    @Override // video.like.mba
    public final void aa(int i2) {
        mm4.z(this.z).getClass();
        AppUserData y2 = this.y.y();
        y2.superFollowStatus = i2;
        y2.save();
    }

    @Override // video.like.mba
    public final void c3(long j2, int i2, byte b2, byte b3, pdb pdbVar) throws RemoteException {
        boolean C = C(gn0.w());
        s9k.z(3).with("canMonitor", (Object) Boolean.valueOf(C)).with("pincode", (Object) Integer.valueOf(i2)).report();
        ouj oujVar = new ouj();
        oujVar.z = j2;
        hbs hbsVar = this.y;
        hbsVar.getClass();
        oujVar.y = 48;
        oujVar.v = i2;
        oujVar.u = b2;
        oujVar.c = b3;
        oujVar.d = hbsVar.A5();
        oujVar.f = y1l.z();
        this.w.x(oujVar, new u(C, i2, pdbVar));
    }

    @Override // video.like.mba
    public final void cd(String str, String str2, String str3, String str4, byte b2, o7b o7bVar) throws RemoteException {
        boolean C = C(gn0.w());
        s9k.z(3).with("email", (Object) str).with("canMonitor", (Object) Boolean.valueOf(C)).with("pincode", (Object) str2).with("pincodeCookie", (Object) str4).report();
        ohi ohiVar = new ohi();
        ohiVar.a(str);
        ohiVar.b(str2);
        ohiVar.d(str3);
        ohiVar.c(str4);
        ohiVar.e(b2);
        zva v2 = t2.v();
        if (v2 != null) {
            ohiVar.x(v2.b1());
            ohiVar.u(v2.y());
        }
        this.w.x(ohiVar, new a(C, str, str2, str4, o7bVar));
    }

    public final void i(String str, o7b o7bVar) {
        eji ejiVar = new eji();
        this.y.getClass();
        ejiVar.c = 48;
        ejiVar.d = (short) 1;
        ejiVar.f = str;
        ejiVar.g = null;
        this.w.x(ejiVar, new z(o7bVar));
    }

    @Override // video.like.mba
    public final void id(o7b o7bVar) {
        b3j b3jVar = new b3j();
        hbs hbsVar = this.y;
        hbsVar.getClass();
        b3jVar.f11353x = 48;
        b3jVar.z = hbsVar.D();
        b3jVar.w = hbsVar.A5();
        this.w.x(b3jVar, new o(o7bVar));
    }

    @Override // video.like.mba
    public final void jg(int i2, byte b2, long j2, dma dmaVar) {
        mvi mviVar = new mvi();
        this.y.getClass();
        mviVar.c = 48;
        mviVar.f = Uid.from(i2);
        mviVar.g = b2;
        mviVar.h = j2;
        this.w.x(mviVar, new g(dmaVar));
    }

    public final void k(int i2, s7b s7bVar) {
        zki zkiVar = new zki();
        this.y.getClass();
        zkiVar.c = 48;
        zkiVar.d = Uid.from(i2);
        this.w.x(zkiVar, new l(s7bVar));
    }

    public final void l(kba kbaVar) {
        ati atiVar = new ati();
        this.y.getClass();
        atiVar.c = 48;
        Context context = this.z;
        atiVar.f = Utils.j(context);
        atiVar.g = Utils.g(context);
        r rVar = new r();
        rVar.z = new lba(kbaVar);
        this.w.e(atiVar, new i(rVar), p1l.y(atiVar).z());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(14:0|1|(2:3|(1:5))(2:23|(11:28|7|(1:9)|10|11|12|13|14|(1:16)(1:20)|17|18)(1:27))|6|7|(0)|10|11|12|13|14|(0)(0)|17|18) */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x004f  */
    @Override // video.like.mba
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void l9(String str, byte[] bArr, byte b2, byte[] bArr2, byte[] bArr3, int i2, byte b3, int i3, HashMap hashMap, o7b o7bVar) {
        String str2;
        String str3 = str;
        hbs hbsVar = this.y;
        String l7 = hbsVar.l7();
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(l7) || hbsVar.sc() == 0) {
                str2 = l7;
                StringBuilder sb = new StringBuilder("AppUMgr:updatePassword pincode=");
                a70.y(b2, bArr != null ? new String(bArr) : "", ", businessType=", ", userName=", sb);
                sb.append(str2);
                sb.append(", clientInfo:");
                sb.append(hashMap.toString());
                hrp.u("yysdk-app", sb.toString());
                j2 = Long.parseLong(str2);
                long j3 = j2;
                String V = q8n.k().V((byte) 15);
                s9k.z(9).with("pincode", bArr != null ? 0 : new String(bArr)).report();
                this.v.R(V, str2, hbsVar.D(), j3, true, new tm0(this, V, bArr, j3, bArr3, b2, i2, b3, i3, hashMap, o7bVar, bArr2));
            }
            str3 = "" + hbsVar.sc();
        } else if (str3.startsWith(Marker.ANY_NON_NULL_MARKER)) {
            str3 = str3.substring(1);
        }
        str2 = str3;
        StringBuilder sb2 = new StringBuilder("AppUMgr:updatePassword pincode=");
        a70.y(b2, bArr != null ? new String(bArr) : "", ", businessType=", ", userName=", sb2);
        sb2.append(str2);
        sb2.append(", clientInfo:");
        sb2.append(hashMap.toString());
        hrp.u("yysdk-app", sb2.toString());
        j2 = Long.parseLong(str2);
        long j32 = j2;
        String V2 = q8n.k().V((byte) 15);
        s9k.z(9).with("pincode", bArr != null ? 0 : new String(bArr)).report();
        this.v.R(V2, str2, hbsVar.D(), j32, true, new tm0(this, V2, bArr, j32, bArr3, b2, i2, b3, i3, hashMap, o7bVar, bArr2));
    }

    @Override // video.like.mba
    public final void md(byte b2, int i2, long j2, nma nmaVar, boolean z2, boolean z3) throws RemoteException {
        boolean C = C(gn0.w());
        s9k.z(2).with(ApplogUtils.EVENT_TYPE_BUSINESS, (Object) Byte.valueOf(b2)).with("pincodetype", (Object) Integer.valueOf(i2)).with("canMonitor", (Object) Boolean.valueOf(C)).report();
        muj mujVar = new muj();
        mujVar.z = j2;
        hbs hbsVar = this.y;
        hbsVar.getClass();
        mujVar.y = 48;
        Context context = this.z;
        mujVar.f16310x = mnq.c(context);
        mujVar.v = 1;
        if (C) {
            mujVar.v = 33;
        }
        if (z3) {
            mujVar.v |= 8;
        }
        mujVar.u = b2;
        mujVar.b = hbsVar.A5();
        mujVar.d = String.valueOf(mnq.k(context));
        byte[] y2 = tc0.y(yk3.z.u().toString());
        if (y2 != null) {
            mujVar.f = Base64.encodeToString(y2, 2);
        }
        mujVar.g = i2;
        mujVar.h = y1l.z();
        mujVar.i = String.valueOf(SecurityPacketEncodeType.TYPE_BASE64.getValue());
        this.w.H(mujVar, new mm0(this, nmaVar, j2, b2, C, i2), z2);
    }

    public final void o(vla vlaVar) {
        eti etiVar = new eti();
        this.y.getClass();
        etiVar.z = 48;
        this.w.x(etiVar, new c(vlaVar));
    }

    public final void p(int[] iArr, lwa lwaVar) {
        aki akiVar = new aki();
        this.y.getClass();
        akiVar.z = 48;
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            i2 = tx7.y(iArr[i2], akiVar.f11168x, i2, 1);
        }
        akiVar.toString();
        this.w.x(akiVar, new k(lwaVar));
    }

    public final void q(ArrayList arrayList, byte b2, long j2, gma gmaVar) {
        yvi yviVar = new yvi();
        this.y.getClass();
        yviVar.c = 48;
        yviVar.h = arrayList;
        yviVar.f = b2;
        yviVar.g = j2;
        this.w.x(yviVar, new om0(this, gmaVar));
    }

    @Override // video.like.mba
    public final void r3(String str) {
        mm4.z(this.z).getClass();
        AppUserData y2 = this.y.y();
        y2.videoProducerLevel = str;
        y2.save();
    }

    @Override // video.like.mba
    public final void r5(String[] strArr, String[] strArr2, byte b2, String str, o7b o7bVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            hashMap.put(strArr[i2], strArr2[i2]);
        }
        dpj dpjVar = new dpj();
        this.y.getClass();
        dpjVar.c = 48;
        dpjVar.h = hashMap;
        dpjVar.f = b2;
        dpjVar.g = str;
        this.w.H(dpjVar, new y(o7bVar), true);
    }

    @Override // video.like.mba
    public final void re(String str, int i2, int i3, int i4, String str2, String str3, String str4, HashMap hashMap, o7b o7bVar) throws RemoteException {
        StringBuilder z2 = jq.z(i3, "AppUMgr:mailUpdatePassword pincode=", str, ", type=", ", updateScene=");
        z2.append(i4);
        z2.append(", clientInfoExt:");
        z2.append(hashMap.toString());
        hrp.u("yysdk-app", z2.toString());
        String V = q8n.k().V((byte) 15);
        s9k.z(9).with("email", (Object) str).with("pincode", (Object) str2).report();
        cas.e1(this.v, V, str, (byte) 1, new wm0(this, str2, str3, str4, V, str, i2, i3, i4, hashMap, o7bVar));
    }

    public final void s(dqa dqaVar) {
        g0j g0jVar = new g0j();
        this.y.getClass();
        g0jVar.c = 48;
        this.w.e(g0jVar, new j(dqaVar), p1l.y(g0jVar).z());
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:0|1|(2:3|(1:5))(2:15|(6:20|7|8|9|10|11)(1:19))|6|7|8|9|10|11) */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void t(String str, String str2, lwa lwaVar) {
        String str3;
        String str4 = str;
        hbs hbsVar = this.y;
        String l7 = hbsVar.l7();
        long j2 = 0;
        if (TextUtils.isEmpty(str)) {
            if (!TextUtils.isEmpty(l7) || hbsVar.sc() == 0) {
                str3 = l7;
                qcp.z("AppUMgr:getSaltEncryptPasswd userName=", str3, "yysdk-app");
                j2 = Long.parseLong(str3);
                String V = q8n.k().V((byte) 15);
                this.v.R(V, str3, hbsVar.D(), j2, true, new p(V, str2, lwaVar));
            }
            str4 = "" + hbsVar.sc();
        } else if (str4.startsWith(Marker.ANY_NON_NULL_MARKER)) {
            str4 = str4.substring(1);
        }
        str3 = str4;
        qcp.z("AppUMgr:getSaltEncryptPasswd userName=", str3, "yysdk-app");
        j2 = Long.parseLong(str3);
        String V2 = q8n.k().V((byte) 15);
        this.v.R(V2, str3, hbsVar.D(), j2, true, new p(V2, str2, lwaVar));
    }

    @Override // video.like.mba
    public final void u3(String str, String str2, vla vlaVar) {
        fti ftiVar = new fti();
        this.y.getClass();
        ftiVar.z = 48;
        ftiVar.f13323x = str;
        ftiVar.w = str2;
        this.w.x(ftiVar, new d(vlaVar));
    }

    @Override // video.like.mba
    public final void va(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, boolean z2, o7b o7bVar) {
        HashMap<String, String> hashMap = new HashMap<>();
        HashMap<String, String> hashMap2 = new HashMap<>();
        int length = strArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            hashMap.put(strArr[i2], strArr2[i2]);
        }
        int length2 = strArr3.length;
        for (int i3 = 0; i3 < length2; i3++) {
            hashMap2.put(strArr3[i3], strArr4[i3]);
        }
        iji ijiVar = new iji();
        this.y.getClass();
        ijiVar.c = 48;
        ijiVar.f = hashMap;
        ijiVar.h = hashMap2;
        ijiVar.g = z2 ? (byte) 1 : (byte) 0;
        this.w.H(ijiVar, new xm0(this, o7bVar), true);
    }

    @Override // video.like.mba
    public final void xd(String[] strArr, lwa lwaVar, int i2) {
        k5j k5jVar = new k5j();
        this.y.getClass();
        k5jVar.c = 48;
        k5jVar.f = Arrays.asList(strArr);
        if (i2 != 0) {
            k5jVar.g = Uid.from(i2);
        }
        this.w.x(k5jVar, new n(lwaVar));
    }

    @Override // video.like.mba
    public final void yg(Map map, o7b o7bVar) {
        dmj dmjVar = new dmj();
        this.y.getClass();
        dmjVar.c = 48;
        Object remove = map.remove("local_room_id");
        dmjVar.f = map;
        if (remove != null) {
            try {
                dmjVar.g = Long.parseLong((String) remove);
            } catch (Exception unused) {
                dmjVar.g = 0L;
            }
        } else {
            dmjVar.g = 0L;
        }
        this.w.x(dmjVar, new m(o7bVar));
    }
}
\n~~~\n\n## Java video/like/k5b.java\n~~~java\npackage video.like;

/* loaded from: classes6.dex */
public interface k5b extends o2g {
    int seq();

    void setSeq(int i);

    int uri();
}
\n~~~\n\n## Java video/like/n1l.java\n~~~java\npackage video.like;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* loaded from: classes6.dex */
public final class n1l {
    private static boolean i;
    public static volatile int j;
    private static HashSet k = new HashSet();
    public final boolean a;
    public final int b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final String f;
    public final int g;
    public final HashMap h;
    public final byte u;
    public final boolean v;
    public final boolean w;

    /* renamed from: x, reason: collision with root package name */
    public final int f16388x;
    public final int y;
    public final int z;

    public static class z {
        private boolean a;
        private int b;
        private boolean c;
        public boolean d;
        private boolean e;
        public String f;
        public int g;
        private HashMap h;
        private byte u;
        private boolean v;
        private boolean w;

        /* renamed from: x, reason: collision with root package name */
        private int f16389x;
        private int y;
        private int z;

        public z() {
            int i = n1l.j;
            this.u = (byte) -1;
            this.h = new HashMap();
        }

        public final void a(boolean z) {
            this.e = z;
        }

        public final void b(boolean z) {
            this.a = z;
        }

        public final void c(boolean z) {
            this.v = z;
        }

        public final void d(int i) {
            this.f16389x = i;
        }

        public final void e(int i) {
            this.y = i;
        }

        public final void f(byte b) {
            this.u = b;
        }

        public final void u(Map map) {
            if (map != null) {
                this.h.putAll(map);
            }
        }

        public final void v(int i) {
            this.z = i;
        }

        public final void w(boolean z) {
            this.w = z;
        }

        public final void x(int i) {
            this.b = i;
        }

        public final void y(boolean z) {
            this.c = z;
        }

        public final n1l z() {
            byte b = this.u;
            int i = n1l.j;
            if (b == -1) {
                if (n1l.y()) {
                    this.u = (byte) 2;
                } else {
                    this.u = (byte) 0;
                }
            }
            return new n1l(this.z, this.y, this.f16389x, this.w, this.v, this.u, this.a, this.b, this.c, this.d, this.e, this.f, this.h, this.g);
        }
    }

    private n1l() {
        throw null;
    }

    n1l(int i2, int i3, int i4, boolean z2, boolean z3, byte b, boolean z4, int i5, boolean z5, boolean z6, boolean z7, String str, HashMap hashMap, int i6) {
        this.z = i2;
        this.y = i3;
        this.f16388x = i4;
        this.w = z2;
        this.v = z3;
        this.u = b;
        this.a = z4;
        this.b = i5;
        this.c = z5;
        this.d = z6;
        this.f = str;
        this.h = hashMap;
        this.e = z7;
        this.g = i6;
    }

    public static void v(String str) {
        if (TextUtils.isEmpty(str)) {
            synchronized (n1l.class) {
                k.clear();
            }
            return;
        }
        HashSet hashSet = new HashSet();
        for (String str2 : str.split(",")) {
            try {
                hashSet.add(Integer.valueOf(Integer.parseInt(str2.trim())));
            } catch (Exception unused) {
                hrp.d("yysdk-net", "setTraceUri error ".concat(str));
            }
        }
        synchronized (n1l.class) {
            k = hashSet;
        }
    }

    public static void w(boolean z2) {
        i = z2;
    }

    public static boolean x(int i2) {
        boolean contains;
        synchronized (n1l.class) {
            contains = k.contains(Integer.valueOf(i2));
        }
        return contains;
    }

    public static boolean y() {
        return i && j >= 1574849197;
    }

    public final boolean z() {
        return this.u == 2;
    }
}
\n~~~\n\n## Java video/like/o2g.java\n~~~java\npackage video.like;

import java.nio.ByteBuffer;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes6.dex */
public interface o2g {
    ByteBuffer marshall(ByteBuffer byteBuffer);

    int size();

    void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData;
}
\n~~~\n\n## Java video/like/p1l.java\n~~~java\npackage video.like;

import androidx.annotation.NonNull;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import sg.bigo.live.produce.record.RecorderInputFragment;
import video.like.n1l;

/* loaded from: classes6.dex */
public final class p1l {
    private static final int v = (int) TimeUnit.MINUTES.toMillis(5);
    private static volatile int w = 3;

    /* renamed from: x, reason: collision with root package name */
    private static volatile int f17215x;
    private static volatile int y;
    private static volatile int z;

    public static void u(Map<String, Integer> map) {
        z = 0;
        y = 0;
        f17215x = 0;
        if (map != null) {
            try {
                if (map.isEmpty()) {
                    return;
                }
                for (Map.Entry<String, Integer> entry : map.entrySet()) {
                    if ("2G".equalsIgnoreCase(entry.getKey())) {
                        Integer value = entry.getValue();
                        z = value != null ? value.intValue() : 0;
                    } else if ("3G".equalsIgnoreCase(entry.getKey())) {
                        Integer value2 = entry.getValue();
                        y = value2 != null ? value2.intValue() : 0;
                    } else if ("4G".equalsIgnoreCase(entry.getKey())) {
                        entry.getValue();
                    } else if ("WIFI".equalsIgnoreCase(entry.getKey())) {
                        Integer value3 = entry.getValue();
                        f17215x = value3 != null ? value3.intValue() : 0;
                    }
                }
            } catch (Exception unused) {
            }
        }
    }

    public static void v(int i) {
        w = i;
    }

    public static int w(boolean z2) {
        int z3 = z();
        if (z3 > 0) {
            return z3;
        }
        if (z2) {
            return 20000;
        }
        return RecorderInputFragment.RECORD_DURATION_30;
    }

    public static int x(boolean z2) {
        if (z() > 0) {
            return 2;
        }
        return z2 ? 5 : 6;
    }

    @NonNull
    public static n1l.z y(k5b k5bVar) {
        int uri = k5bVar.uri();
        boolean z2 = uri == 1537821 || uri == 802077;
        n1l.z zVar = new n1l.z();
        zVar.v(0);
        zVar.e(bds.z(false));
        zVar.d(2);
        zVar.w(false);
        zVar.c(z2);
        int i = n1l.j;
        zVar.f((byte) -1);
        zVar.b(false);
        return zVar;
    }

    private static int z() {
        if (w == 2) {
            return Math.min(v, z > 0 ? z : 0);
        }
        if (w == 3) {
            return Math.min(v, y > 0 ? y : 0);
        }
        return Math.min(v, f17215x > 0 ? f17215x : 0);
    }
}
\n~~~\n\n## Java video/like/pl3.java\n~~~java\npackage video.like;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Pair;
import com.ss.android.ttve.common.TEDefine;
import com.yy.sdk.config.NetworkData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import m.x.common.utils.Utils;
import sg.bigo.core.eventbus.BroadcastBus;
import sg.bigo.live.uid.Uid;
import sg.bigo.mmkv.wrapper.SingleMMKVSharedPreferences;
import sg.bigo.titan.lbslinkd.protox.ProtoXImpl;

/* loaded from: classes3.dex */
public final class pl3 implements vfa {

    /* renamed from: x, reason: collision with root package name */
    private ProtoXImpl f17478x;
    private final ul0 y = new ul0();
    private hbs z;

    public pl3(Context context, hbs hbsVar) {
        this.z = hbsVar;
    }

    public final void A(int i) {
        this.z.X().loginTS = i;
    }

    public final void B(int i) {
        this.z.X().shortId = i;
    }

    public final void C(byte b) {
        this.z.X().status = b;
    }

    public final void D(byte[] bArr) {
        this.z.X().token = bArr;
    }

    public final void E(byte[] bArr) {
        hbs hbsVar = this.z;
        hbsVar.X().visitorCookie = bArr;
        sg.bigo.live.storage.x.i(hbsVar.Z1());
        q9q.z(new StringBuilder("ConfigWrapper.setVisitorCookie:"), bArr == null ? TEDefine.FACE_BEAUTY_NULL : Utils.Z(bArr), "yysdk-cookie");
    }

    public final void F() {
        this.z.X().isVisitorServiceValid = false;
    }

    public final void G(int i) {
        hrp.u("yysdk-app", "setVisitorUid: " + i);
        Uid z = sg.bigo.live.storage.x.z();
        hbs hbsVar = this.z;
        hbsVar.X().visitorUid = i;
        sg.bigo.live.storage.x.e(i);
        SingleMMKVSharedPreferences.w.y("pref_config_wrapper").edit().putInt("pref_key_uid", i).apply();
        sg.bigo.titan.w.e().m(i);
        hbsVar.B(z, Uid.from(i));
    }

    public final int H() {
        return this.z.D();
    }

    public final void I(long j, Pair<Byte, o2g> pair) {
        byte b = 0;
        if (j == 0) {
            this.f17478x.L(false, (byte) 0, new byte[0]);
            return;
        }
        byte[] bArr = new byte[0];
        if (pair != null) {
            b = ((Byte) pair.first).byteValue();
            o2g o2gVar = (o2g) pair.second;
            if (o2gVar != null) {
                ByteBuffer allocate = ByteBuffer.allocate(o2gVar.size());
                allocate.order(ByteOrder.LITTLE_ENDIAN);
                o2gVar.marshall(allocate);
                allocate.rewind();
                bArr = allocate.array();
            }
        }
        this.f17478x.L(true, b, bArr);
    }

    public final int J() {
        return this.z.e0();
    }

    public final String a() {
        return this.z.getCountryCode();
    }

    public final NetworkData b() {
        return this.z.l();
    }

    public final boolean c() {
        return this.z.p();
    }

    public final boolean d() {
        return this.z.Z1();
    }

    public final boolean e() {
        return this.z.X().isVisitorServiceValid;
    }

    public final String f() {
        return this.z.name();
    }

    public final void g(int i, int i2) {
        tjf.x("yysdk-app", "onAccountChanged, prevUid: " + i + ", curUid: " + i2);
        hbs hbsVar = this.z;
        hbsVar.A(i, i2);
        hbsVar.v();
        hbsVar.f();
        SharedPreferences.Editor edit = SingleMMKVSharedPreferences.w.y("setting_save2srv_pref").edit();
        edit.clear();
        edit.apply();
        hbsVar.e();
        ((BroadcastBus) sg.bigo.core.eventbus.z.z()).x(null, "video.like.action.LOGIN_USER_CHANGED");
        sg.bigo.titan.w.e().m(i2);
    }

    public final void h() {
        this.z.X().save();
    }

    public final int i() {
        return this.z.t();
    }

    public final void j(int i) {
        this.z.X().appId = i;
    }

    public final void k(int i) {
        this.z.X().clientIp = i;
    }

    public final void l(int i, long j) {
        hbs hbsVar = this.z;
        hbsVar.X().loginClientTS = i;
        hbsVar.X().loginClientElapsedMillies = j;
    }

    public final void m(long j, byte b) {
        ul0 ul0Var = this.y;
        ul0Var.x(j, b);
        if (this.f17478x != null) {
            I(j, ul0Var.y());
        }
    }

    public final void n(byte b, int i, long j) {
        ul0 ul0Var = this.y;
        ul0Var.w(b, i, j);
        if (this.f17478x != null) {
            I(j, ul0Var.y());
        }
    }

    public final void o(String str) {
        this.z.X().extInfo = str;
    }

    public final void p(String str) {
        this.z.X().name = str;
    }

    public final void q(boolean z) {
        this.z.K(z);
    }

    public final void r(ProtoXImpl protoXImpl) {
        this.f17478x = protoXImpl;
    }

    public final void s(byte[] bArr) {
        hbs hbsVar = this.z;
        hbsVar.X().cookie = bArr;
        sg.bigo.live.storage.x.i(hbsVar.Z1());
        q9q.z(new StringBuilder("ConfigWrapper.setCookie:"), bArr == null ? TEDefine.FACE_BEAUTY_NULL : Utils.Z(bArr), "yysdk-cookie");
    }

    public final void t(int i) {
        this.z.X().uid = i;
        sg.bigo.live.storage.x.e(i);
        SingleMMKVSharedPreferences.w.y("pref_config_wrapper").edit().putInt("pref_key_uid", i).apply();
    }

    public final ul0 u() {
        return this.y;
    }

    public final String v() {
        return this.z.A5();
    }

    public final byte[] w() {
        return this.z.J2();
    }

    public final int x() {
        return this.z.F1();
    }

    public final void y() {
        this.z.getClass();
    }

    public final long z() {
        hbs hbsVar = this.z;
        if (hbsVar.X().loginTS <= 0 || hbsVar.X().loginClientElapsedMillies <= 0) {
            return System.currentTimeMillis();
        }
        return (SystemClock.elapsedRealtime() + (hbsVar.X().loginTS * 1000)) - hbsVar.X().loginClientElapsedMillies;
    }
}
\n~~~\n\n## Java video/like/q8n.java\n~~~java\npackage video.like;

import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import com.ss.android.ugc.tools.mob.perform.Performance;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import sg.bigo.overwall.config.OverwallConfigManager;
import sg.bigo.overwall.config.OwUrl;
import sg.bigo.sdk.network.proxy.ProxyInfo;
import sg.bigo.svcapi.network.LinkdTcpAddrEntity;
import video.like.n8n;

/* loaded from: classes6.dex */
public final class q8n {
    private static Context e;
    private static y4o f;
    private static x g;
    private static y h;
    private static q8n i;
    private long a;
    private long b;
    private AtomicInteger z = new AtomicInteger(0);
    private ConcurrentHashMap y = new ConcurrentHashMap();

    /* renamed from: x, reason: collision with root package name */
    private long f17747x = -1;
    private boolean w = true;
    private long v = 0;
    private Runnable u = new z();
    private AtomicInteger c = new AtomicInteger(0);
    private AtomicInteger d = new AtomicInteger(0);

    public interface x {
        String z();
    }

    public interface y {
        long z();
    }

    final class z implements Runnable {
        z() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            q8n q8nVar = q8n.this;
            if (q8nVar.v <= 0) {
                return;
            }
            if (q8nVar.y.size() <= 0) {
                n8n n8nVar = new n8n();
                n8nVar.z = q8n.g.z();
                n8nVar.y = (byte) 6;
                n8nVar.w = q8n.b(q8nVar, q8n.e);
                n8nVar.v = (int) (System.currentTimeMillis() / 1000);
                n8nVar.x("net_stable", mnq.t(q8n.e) ? "1" : "0");
                n8nVar.x("key_ab_config", ci0.a("ab_linkd_ip"));
                n8nVar.x("key_ow_config_version", String.valueOf(q8nVar.f17747x));
                if (q8nVar.a > 0 && q8nVar.b > q8nVar.a) {
                    if (q8nVar.b >= q8nVar.v) {
                        n8nVar.c = (int) ((q8nVar.b - Math.max(q8nVar.a, q8nVar.v)) / 1000);
                    }
                    q8nVar.a = 0L;
                } else if (q8nVar.a > 0) {
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    n8nVar.c = (int) ((elapsedRealtime - Math.max(q8nVar.a, q8nVar.v)) / 1000);
                    q8nVar.a = elapsedRealtime;
                }
                q8nVar.b = 0L;
                if (q8n.f != null && ci0.g()) {
                    hrp.u("SessionStatManager", "send stat as leave foreground" + n8nVar);
                    ((y4o) q8n.f).c(n8nVar, 270849, true, n8nVar.p);
                }
            }
            q8nVar.z.set(0);
            q8nVar.v = 0L;
        }
    }

    private q8n() {
        try {
            OverwallConfigManager.instance().addUpdateListener(ci0.d().f11938x, new o8n(this));
            OverwallConfigManager.instance().addCacheLoadListener(ci0.d().f11938x, new p8n(this));
        } catch (Throwable th) {
            tjf.w("SessionStatManager", "init ovewrall config version fail", th);
        }
    }

    static /* synthetic */ String b(q8n q8nVar, Context context) {
        q8nVar.getClass();
        return l(context);
    }

    public static q8n k() {
        if (i == null) {
            synchronized (q8n.class) {
                try {
                    if (i == null) {
                        i = new q8n();
                    }
                } finally {
                }
            }
        }
        return i;
    }

    private static String l(Context context) {
        StringBuilder sb = new StringBuilder();
        if (mnq.i(context) == 1) {
            String q = mnq.q(context);
            sb.append("wifi(");
            sb.append(q);
            sb.append(")");
        } else {
            String g2 = mnq.g(e);
            sb.append("mobile(");
            sb.append(g2);
            sb.append(")");
        }
        return sb.toString();
    }

    private static String m(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("#");
        return split.length == 2 ? split[0] : "";
    }

    private static n8n.z n(n8n n8nVar, String str) {
        if (str != null) {
            return str.contains("LBS-") ? n8nVar.j.get(str) : n8nVar.l.get(str);
        }
        StringBuilder z2 = tr4.z("getStatItem stat null? ", ", linkKey null? ", false);
        z2.append(str == null);
        hrp.x("SessionStatManager", z2.toString());
        return null;
    }

    public static void o(Context context, y4o y4oVar, x xVar, y yVar) {
        e = context;
        f = y4oVar;
        g = xVar;
        h = yVar;
        g62.y(y4oVar);
    }

    private String p(String str, boolean z2) {
        StringBuilder z3 = ur4.z(str, "#");
        z3.append(z2 ? "LBS-" : "LINKD-");
        z3.append(this.d.incrementAndGet());
        return z3.toString();
    }

    public final void A(String str, InetSocketAddress inetSocketAddress, ProxyInfo proxyInfo, int i2, LinkdTcpAddrEntity.Faker faker) {
        B(str, inetSocketAddress, proxyInfo, i2, faker, null, null);
    }

    public final void B(String str, InetSocketAddress inetSocketAddress, ProxyInfo proxyInfo, int i2, LinkdTcpAddrEntity.Faker faker, OwUrl owUrl, OwUrl owUrl2) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            oy.x(bi0.z("markConnStart got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        n8n.z n = n(n8nVar, str);
        if (n == null) {
            d2m.u("markConnStart got null statItem for ", str, "SessionStatManager");
            return;
        }
        if (str == null || !str.contains("LBS-")) {
            n.x("abTag", n8nVar.o);
        } else {
            n.x("abTag", n8nVar.n);
        }
        n.x("httpMode", String.valueOf(faker.ordinal()));
        if (faker == LinkdTcpAddrEntity.Faker.WEBSOCKET) {
            Objects.toString(owUrl);
            if (owUrl != null) {
                n.x("wssUrl", owUrl.getUrl());
                n.x("wssDfDomain", owUrl.getDfDomain());
                n.x("wssTlsSpec", owUrl.getTlsConfName());
            }
        } else if (faker == LinkdTcpAddrEntity.Faker.CHUNKLINK) {
            Objects.toString(owUrl2);
            if (owUrl2 != null) {
                n.x("dfDomain", owUrl2.getDfDomain());
                n.x("dfHost", owUrl2.getUrl());
                n.x("dfTlsSpec", owUrl2.getTlsConfName());
            }
        } else {
            Objects.toString(inetSocketAddress);
            Objects.toString(proxyInfo);
            if (inetSocketAddress != null && inetSocketAddress.getAddress() != null && inetSocketAddress.getAddress().getAddress() != null) {
                n.w = mnq.d(inetSocketAddress.getAddress().getAddress());
                n.v = (short) inetSocketAddress.getPort();
                n.x("ipstr", inetSocketAddress.getAddress().getHostAddress());
            }
        }
        if (proxyInfo != null) {
            n.u = proxyInfo.getProxyIp();
            InetAddress inetAddress = proxyInfo.getInetAddress();
            if (inetAddress != null) {
                n.x("proxyipstr", inetAddress.getHostAddress());
            }
        }
        n.b = (byte) i2;
        n.d = (short) 2;
    }

    public final void C(int i2, String str) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markExchangeKeyProto got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        StringBuilder z2 = bi0.z("markExchangeKeyProto key is ", m2, ", fg is ");
        z2.append(this.w);
        z2.append(", proto:");
        z2.append(i2);
        hrp.u("SessionStatManager", z2.toString());
        n8nVar.x("key_exchangekey_proto", String.valueOf(i2));
    }

    public final void D(String str, int i2, byte b) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            StringBuilder z2 = bi0.z("markExchangeKeyRes got null sessionStat, key is ", str, ", fg is ");
            z2.append(this.w);
            z2.append(", protoVersion:");
            z2.append(i2);
            z2.append(", exchangeRes:");
            z2.append((int) b);
            hrp.z("SessionStatManager", z2.toString());
            return;
        }
        n8n.z n = n(n8nVar, str);
        if (n == null) {
            d2m.u("markExchangeKeyRes got null StatItem for ", str, "SessionStatManager");
            return;
        }
        if (i2 == 0) {
            n.x("exchangekey_rsa", String.valueOf((int) b));
            return;
        }
        if (i2 == 1) {
            n.x("exchangekey_ecdhe", String.valueOf((int) b));
            return;
        }
        tjf.x("SessionStatManager", "protoVersion unknown for " + str + ", protoVersion: " + i2);
    }

    public final void E(String str, boolean z2) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            oy.x(bi0.z("markExchangeKeyUseOldSignFail got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
        } else {
            n(n8nVar, str).x("key_encrypt_fail", z2 ? "1" : "0");
        }
    }

    public final void F(boolean z2) {
        this.w = z2;
        Handler x2 = th4.x();
        Runnable runnable = this.u;
        x2.removeCallbacks(runnable);
        if (!z2) {
            th4.x().postDelayed(runnable, 30000L);
        } else if (this.v <= 0) {
            this.v = SystemClock.elapsedRealtime();
        }
    }

    public final void G(int i2, String str, String str2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markHttpLbsError got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str3 = n8nVar.k;
        n8n.z zVar = str3 == null ? null : n8nVar.j.get(str3);
        if (zVar != null) {
            zVar.x(Performance.TOOL_PERFORMANCE_CODE, String.valueOf(i2));
            zVar.x("msg", String.valueOf(str2));
        }
    }

    public final void H(int i2, String str, boolean z2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markHttpLbsStart got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        byte b = z2 ? (byte) 102 : (byte) 101;
        if (n8nVar.k == null) {
            n8nVar.k = M(b, str, null);
        }
        LinkedHashMap<String, n8n.z> linkedHashMap = n8nVar.j;
        n8n.z zVar = linkedHashMap.get(n8nVar.k);
        if (zVar != null && zVar.z != b) {
            String M = M(b, str, null);
            n8nVar.k = M;
            zVar = linkedHashMap.get(M);
        }
        if (zVar == null) {
            tjf.x("SessionStatManager", "markHttpLbsStart got null statItem");
        } else {
            int i3 = i2 >> 8;
            zVar.d = i3 > 0 ? (short) i3 : (short) i2;
        }
    }

    public final void I(String str) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLbsChanError got null sessionStat, sessionkey is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        if (TextUtils.isEmpty(n8nVar.k)) {
            hrp.z("SessionStatManager", "markLbsChanError got empty mCurLbsLinkKey, sessionkey is " + str);
        } else {
            n8n.z n = n(n8nVar, n8nVar.k);
            if (n == null) {
                tjf.x("SessionStatManager", "markLbsChanError got null statItem");
            } else {
                n.g = (short) Math.ceil((SystemClock.elapsedRealtime() - n.i) / 10.0d);
                n.c = (short) 101;
            }
        }
    }

    public final void J(String str, byte b) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            oy.x(bi0.z("markLbsDnsDetail got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        n8n.z zVar = n8nVar.j.get(str);
        if (zVar == null) {
            d2m.u("markLbsDnsDetail got null lbsStatItem for ", str, "SessionStatManager");
        } else {
            zVar.f16471x = b;
        }
    }

    public final void K(String str, String str2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLbsOverwallAbTag got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        StringBuilder z2 = bi0.z("markLbsOverwallAbTag key is ", str, ", fg is ");
        z2.append(this.w);
        z2.append(", overwallAbTag:");
        z2.append(str2);
        hrp.u("SessionStatManager", z2.toString());
        n8nVar.n = str2;
    }

    public final void L(String str, String str2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLbsOverwallVersion got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        StringBuilder z2 = bi0.z("markLbsPreferStep key is ", str, ", fg is ");
        z2.append(this.w);
        z2.append(", lbsPreferStep:");
        z2.append(str2);
        hrp.u("SessionStatManager", z2.toString());
        n8nVar.x("key_lbs_prefer_step", str2);
    }

    public final String M(byte b, String str, String str2) {
        n8n.z zVar;
        byte b2;
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLbsStart got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return "";
        }
        if (!TextUtils.isEmpty(n8nVar.k) && (zVar = n8nVar.j.get(n8nVar.k)) != null && ((b2 = zVar.z) == 101 || b2 == 102)) {
            n8nVar.k = null;
        }
        String p = p(str, true);
        n8n.z zVar2 = new n8n.z();
        zVar2.z = b;
        if (str2 != null) {
            zVar2.y = str2;
        }
        zVar2.f = (int) (System.currentTimeMillis() / 1000);
        zVar2.i = SystemClock.elapsedRealtime();
        synchronized (n8nVar.i) {
            n8nVar.j.put(p, zVar2);
        }
        return p;
    }

    public final void N(String str, String str2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLbsOverwallVersion got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        StringBuilder z2 = bi0.z("markLbsStepConfigVersion key is ", str, ", fg is ");
        z2.append(this.w);
        z2.append(", lbsStepConfigVersion:");
        z2.append(str2);
        hrp.u("SessionStatManager", z2.toString());
        n8nVar.x("key_lbs_step_version", str2);
    }

    public final void O(String str, String str2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLinkdOverwallAbTag got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        StringBuilder z2 = bi0.z("markLinkdOverwallAbTag key is ", str, ", fg is ");
        z2.append(this.w);
        z2.append(", overwallAbTag:");
        z2.append(str2);
        hrp.u("SessionStatManager", z2.toString());
        n8nVar.o = str2;
    }

    public final String P(String str) {
        n8n.z zVar;
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markLinkdStart got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return "";
        }
        String p = p(str, false);
        n8n.z zVar2 = new n8n.z();
        zVar2.f = (int) (System.currentTimeMillis() / 1000);
        zVar2.i = SystemClock.elapsedRealtime();
        synchronized (n8nVar.i) {
            n8nVar.l.put(p, zVar2);
        }
        String str2 = n8nVar.k;
        if (str2 != null && (zVar = n8nVar.j.get(str2)) != null) {
            zVar.g = (short) Math.ceil((SystemClock.elapsedRealtime() - zVar.i) / 10.0d);
        }
        return p;
    }

    public final void Q(int i2, int i3, String str) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markOverwallConfigUpdategot null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String valueOf = String.valueOf(i2);
        String valueOf2 = String.valueOf(i3);
        StringBuilder z2 = bi0.z("markOverwallConfigUpdate key is ", str, ", fg is ");
        z2.append(this.w);
        z2.append(", oldVersion:");
        z2.append(valueOf);
        z2.append(", newVersion:");
        q9q.z(z2, valueOf2, "SessionStatManager");
        n8nVar.x("ow_update", "1");
        n8nVar.x("ow_old", valueOf);
        n8nVar.x("ow_new", valueOf2);
    }

    public final void R(int i2, int i3, String str, boolean z2) {
        String str2;
        byte b;
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markProtoStart got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        LinkedHashMap<String, n8n.z> linkedHashMap = n8nVar.j;
        if (z2 && ((str2 = n8nVar.k) == null || (b = linkedHashMap.get(str2).z) == 101 || b == 102)) {
            n8nVar.k = M((byte) 100, str, null);
        }
        n8n.z zVar = z2 ? linkedHashMap.get(n8nVar.k) : n8nVar.l.get(n8nVar.f16469m);
        if (zVar == null) {
            tjf.x("SessionStatManager", "markProtoStart got null statItem for lbs? " + z2 + ", uri: " + i2);
            return;
        }
        int i4 = i2 >> 8;
        zVar.d = i4 > 0 ? (short) i4 : (short) i2;
        if (i3 > 0) {
            zVar.x("protosize", String.valueOf(i3));
        }
    }

    public final void S(int i2, String str) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markClError got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str2 = n8nVar.k;
        n8n.z zVar = str2 == null ? null : n8nVar.j.get(str2);
        if (zVar != null) {
            zVar.x("proxyErrCode", String.valueOf(i2));
        }
    }

    public final void T(String str, String str2) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markProxyStat got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str3 = n8nVar.k;
        n8n.z zVar = str3 == null ? null : n8nVar.j.get(str3);
        if (zVar != null) {
            zVar.x("proxy", str2);
        }
    }

    public final void U(int i2, String str) {
        n8n n8nVar = (n8n) this.y.remove(str);
        if (n8nVar == null) {
            oy.x(bi0.z("markSessionEnd got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str2 = n8nVar.k;
        LinkedHashMap<String, n8n.z> linkedHashMap = n8nVar.j;
        n8n.z zVar = str2 == null ? null : linkedHashMap.get(str2);
        String str3 = n8nVar.f16469m;
        LinkedHashMap<String, n8n.z> linkedHashMap2 = n8nVar.l;
        n8n.z zVar2 = str3 != null ? linkedHashMap2.get(str3) : null;
        n8n.z zVar3 = zVar2 != null ? zVar2 : zVar;
        if (zVar3 != null) {
            if (zVar3.g == 0) {
                zVar3.g = (short) Math.ceil((SystemClock.elapsedRealtime() - zVar3.i) / 10.0d);
            }
            if (i2 > 0) {
                if (zVar3.c <= 0) {
                    zVar3.c = (short) (i2 + 200);
                } else {
                    cz3.x(t23.z(i2, "markSessionEnd with final errCode ", " but already with errCode "), zVar3.c, "SessionStatManager");
                }
            }
        }
        n8nVar.u = ((int) (SystemClock.elapsedRealtime() - n8nVar.g)) / 100;
        ArrayList arrayList = new ArrayList(linkedHashMap2.size() + linkedHashMap.size());
        n8nVar.b = arrayList;
        arrayList.addAll(linkedHashMap.values());
        n8nVar.b.addAll(linkedHashMap2.values());
        if (linkedHashMap.size() > 0) {
            n8nVar.d = (short) -1;
        }
        if (linkedHashMap2.size() > 0) {
            n8nVar.f = (short) -1;
        }
        rpa b = ci0.d().b();
        if (b != null && b.y()) {
            n8nVar.x("ip_stack_type_end", b.x());
            String z2 = b.z();
            if (!TextUtils.isEmpty(z2)) {
                n8nVar.x("ipv6_nat64_prefix_end", z2);
            }
            String w = b.w();
            if (!TextUtils.isEmpty(w)) {
                n8nVar.x("ipv6_trace_msg_end", w);
            }
        }
        if (zVar != null || zVar2 != null) {
            int i3 = 0;
            while (true) {
                if (i3 >= n8nVar.b.size()) {
                    break;
                }
                n8n.z zVar4 = (n8n.z) n8nVar.b.get(i3);
                if (zVar4 == null || !zVar4.equals(zVar)) {
                    if (zVar4 != null && zVar4.equals(zVar2)) {
                        n8nVar.f = (short) i3;
                        break;
                    }
                    i3++;
                } else {
                    n8nVar.d = (short) i3;
                    if (zVar2 == null) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
        }
        if (n8nVar.z == null) {
            n8nVar.z = g.z();
            tjf.x("SessionStatManager", "reget sessionId when sessionEnd " + n8nVar.z);
        }
        if (f == null || this.v <= 0) {
            return;
        }
        if (n8nVar.b.size() == 0) {
            hrp.z("SessionStatManager", "empty session, should be triggered while connection is still connected. NOT SENDING: " + n8nVar);
            this.z.decrementAndGet();
            return;
        }
        hrp.u("SessionStatManager", "send stat " + n8nVar);
        f.c(n8nVar, 270849, true, n8nVar.p);
    }

    public final String V(byte b) {
        if (!this.w && this.v <= 0) {
            return "";
        }
        long z2 = h.z();
        n8n n8nVar = new n8n();
        String str = "SESSION-" + this.c.incrementAndGet();
        this.y.put(str, n8nVar);
        n8nVar.z = g.z();
        n8nVar.y = b;
        n8nVar.g = SystemClock.elapsedRealtime();
        n8nVar.h = (int) (System.currentTimeMillis() / 1000);
        n8nVar.f16470x = (short) this.z.incrementAndGet();
        n8nVar.w = l(e);
        n8nVar.v = n8nVar.h;
        n8nVar.x("key_conn_id", String.valueOf(z2));
        n8nVar.x("net_stable", mnq.t(e) ? "1" : "0");
        n8nVar.x("key_ab_config", ci0.a("ab_linkd_ip"));
        n8nVar.x("key_ow_config_version", String.valueOf(this.f17747x));
        rpa b2 = ci0.d().b();
        if (b2 != null && b2.y()) {
            n8nVar.x("ip_stack_type", b2.x());
            String z3 = b2.z();
            if (!TextUtils.isEmpty(z3)) {
                n8nVar.x("ipv6_nat64_prefix", z3);
            }
            String w = b2.w();
            if (!TextUtils.isEmpty(w)) {
                n8nVar.x("ipv6_trace_msg", w);
            }
        }
        long j = this.a;
        if (j > 0) {
            long j2 = this.b;
            if (j2 > j) {
                long j3 = this.v;
                if (j2 >= j3) {
                    n8nVar.c = (int) ((j2 - Math.max(j, j3)) / 1000);
                }
                this.a = 0L;
            }
        }
        this.b = 0L;
        return str;
    }

    public final void W(int i2, String str) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markTlsError got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str2 = n8nVar.k;
        n8n.z zVar = str2 == null ? null : n8nVar.j.get(str2);
        if (zVar != null) {
            zVar.x("tlsErrCode", String.valueOf(i2));
        }
    }

    public final void X(String str, String str2) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markTlsSNI got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str3 = n8nVar.k;
        n8n.z zVar = str3 == null ? null : n8nVar.j.get(str3);
        if (zVar != null) {
            if (str2 == null) {
                str2 = "";
            }
            zVar.x("sni", str2);
        }
    }

    public final void Y(int i2, String str) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markWsError got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str2 = n8nVar.k;
        n8n.z zVar = str2 == null ? null : n8nVar.j.get(str2);
        if (zVar != null) {
            zVar.x("wsErrCode", String.valueOf(i2));
        }
    }

    public final void Z() {
        this.a = SystemClock.elapsedRealtime();
    }

    public final void a0() {
        this.b = SystemClock.elapsedRealtime();
    }

    public final void b0(String str, byte b) {
        if (str == null || str.isEmpty()) {
            return;
        }
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            hrp.z("SessionStatManager", "updateSessionType got null sessionStat, key is " + str + ", sessionType is " + ((int) b));
            return;
        }
        hrp.u("SessionStatManager", "updateSessionType key is " + str + ", sessionType is " + ((int) b));
        n8nVar.y = b;
    }

    public final void i(String str) {
        if (str == null || str.isEmpty()) {
            return;
        }
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            hrp.z("SessionStatManager", "addReconnectInfo got null sessionStat, key is " + str + ", msg is 1");
            return;
        }
        hrp.u("SessionStatManager", "updateSessionType key is " + str + ", msg is 1");
        n8nVar.x("key_reconnect_info", "1");
    }

    public final void j(String str, String str2) {
        n8n n8nVar = (n8n) this.y.get(str);
        if (n8nVar == null) {
            oy.x(bi0.z("addStatExtra got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        n8n.z zVar = n8nVar.l.get(n8nVar.f16469m);
        if (zVar == null) {
            d2m.u("addStatExtra got null statItem for lbs? false,key: login_security, value: ", str2, "SessionStatManager");
        } else {
            zVar.x("login_security", str2);
        }
    }

    public final void q(int i2, String str) {
        String m2 = m(str);
        n8n n8nVar = (n8n) this.y.get(m2);
        if (n8nVar == null) {
            oy.x(bi0.z("markClError got null sessionStat, key is ", m2, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        String str2 = n8nVar.k;
        n8n.z zVar = str2 == null ? null : n8nVar.j.get(str2);
        if (zVar != null) {
            zVar.x("clErrCode", String.valueOf(i2));
        }
    }

    public final void r(String str) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            oy.x(bi0.z("markConnCancel got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        n8n.z n = n(n8nVar, str);
        if (n == null) {
            d2m.u("markConnCancel got null lbsStatItem for ", str, "SessionStatManager");
        } else if (n.c == 0) {
            n.c = (short) 102;
            n.g = (short) Math.ceil((SystemClock.elapsedRealtime() - n.i) / 10.0d);
        }
    }

    public final void s(String str, byte b) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            oy.x(bi0.z("markConnError got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        n8n.z n = n(n8nVar, str);
        if (n == null) {
            d2m.u("markConnError got null statItem for ", str, "SessionStatManager");
        } else {
            n.g = (short) Math.ceil((SystemClock.elapsedRealtime() - n.i) / 10.0d);
            n.c = b;
        }
    }

    public final void t(String str, byte b, byte b2) {
        n8n n8nVar = (n8n) this.y.get(m(str));
        if (n8nVar == null) {
            oy.x(bi0.z("markConnProc got null sessionStat, key is ", str, ", fg is "), this.w, "SessionStatManager");
            return;
        }
        n8n.z n = n(n8nVar, str);
        boolean z2 = str != null && str.contains("LBS-");
        if (n == null) {
            d2m.u("markConnProc got null statItem for ", str, "SessionStatManager");
            return;
        }
        n.d = b;
        if (b == 5) {
            n.g = (short) Math.ceil((SystemClock.elapsedRealtime() - n.i) / 10.0d);
            if (z2) {
                n8nVar.k = str;
            } else {
                n8nVar.f16469m = str;
            }
        }
        if (b2 != -1) {
            n.x("key_encrypt", String.valueOf((int) b2));
        }
    }
}
\n~~~\n\n## Java video/like/t4m.java\n~~~java\npackage video.like;

import android.os.SystemClock;
import android.util.Pair;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import video.like.k5b;

/* loaded from: classes6.dex */
public abstract class t4m<E extends k5b> extends u2l<E> {
    public static int ERR_LINKD_NOT_SUPPORT = 2;
    public static int ERR_SERVICE_DISCONNECT = 1;
    public static int ERR_UNCOMPRESS_ERROR = 3;
    public static int ERR_UNKNOWN = 0;
    public static int ERR_ZSTD_UNCOMPRESS_ERROR = 4;
    private static final String TAG = "RequestCallback";
    public List<Pair<String, Long>> timePoints = new ArrayList();

    public String getTimePoints() {
        StringBuilder sb = new StringBuilder(128);
        long j = 0;
        for (Pair<String, Long> pair : this.timePoints) {
            if (sb.length() > 0) {
                sb.append(", ");
            }
            sb.append((String) pair.first);
            sb.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb.append(j == 0 ? 0L : ((Long) pair.second).longValue() - j);
            j = ((Long) pair.second).longValue();
        }
        return sb.toString();
    }

    public void markTimePoint(String str) {
        markTimePoint(str, SystemClock.elapsedRealtime());
    }

    public void markTimePoint(String str, long j) {
        this.timePoints.add(new Pair<>(str, Long.valueOf(j)));
    }

    public boolean needRawResponse() {
        return false;
    }

    public void onError(int i) {
        getResUri();
    }

    public void onPartialResponse(byte b, ByteBuffer byteBuffer, int i, boolean z) {
    }

    public void onRemoveSend(boolean z) {
        if (z) {
            getResClzName();
            onTimeout();
        }
    }

    public void onResponse(ByteBuffer byteBuffer, boolean z, int i, int i2, String str) {
    }

    public abstract void onResponse(E e);

    public abstract void onTimeout();
}
\n~~~\n\n## Java video/like/u2l.java\n~~~java\npackage video.like;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import video.like.k5b;

/* loaded from: classes6.dex */
public abstract class u2l<E extends k5b> {
    public static final short KEY_DYNAMIC_RESEND = 0;
    public static final short KEY_ENSURE_FLAGS = 10;
    public static final short KEY_IPC_REQ_HIS = 8;
    public static final short KEY_IPC_REQ_IN_MS = 4;
    public static final short KEY_IPC_REQ_OUT_MS = 5;
    public static final short KEY_IPC_RES_HIS = 9;
    public static final short KEY_IPC_RES_IN_MS = 6;
    public static final short KEY_IPC_RES_OUT_MS = 7;
    public static final short KEY_RCV_CHAN = 3;
    public static final short KEY_RETRY_FLAGS = 11;
    public static final short KEY_SEND_HIS = 2;
    public static final short KEY_TIME_CONNECT = 1;
    private static final String TAG = "ProttocolBaseCallback";
    private HashMap<Short, String> extraMap = new HashMap<>();
    private E mNewInstance;
    private E mOldInstance;
    private Class mResClass;

    public static Class getTargetActualTypeArgument(Class cls) {
        Type genericSuperclass = cls.getGenericSuperclass();
        if (genericSuperclass != null && (genericSuperclass instanceof ParameterizedType)) {
            try {
                return Class.forName(((ParameterizedType) genericSuperclass).getActualTypeArguments()[0].toString().split(" ")[1]);
            } catch (ClassNotFoundException e) {
                tjf.w(TAG, "getTargetActualTypeArgument failed ", e);
            }
        }
        return null;
    }

    public void appendExtra(short s2, String str) {
        String str2 = this.extraMap.get(Short.valueOf(s2));
        this.extraMap.put(Short.valueOf(s2), j90.z(str2 == null ? "" : str2.concat(HiAnalyticsConstant.REPORT_VAL_SEPARATOR), str));
    }

    public E createNewInstance() {
        if (this.mResClass == null) {
            this.mResClass = getTargetActualTypeArgument(getClass());
        }
        Class cls = this.mResClass;
        if (cls == null) {
            return null;
        }
        try {
            return (E) cls.newInstance();
        } catch (IllegalAccessException unused) {
            tjf.x(TAG, "IProtocol.newInstance illegal access ".concat(getClass().getSimpleName()));
            return null;
        } catch (InstantiationException unused2) {
            tjf.x(TAG, "IProtocol.newInstance instantiation fail ".concat(getClass().getSimpleName()));
            return null;
        } catch (Exception unused3) {
            tjf.x(TAG, "IProtocol.newInstance instantiation fail ".concat(getClass().getSimpleName()));
            return null;
        }
    }

    public String getExtra(short s2) {
        return this.extraMap.get(Short.valueOf(s2));
    }

    public HashMap<Short, String> getExtras() {
        return this.extraMap;
    }

    public String getExtrasJson() {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Short, String> entry : this.extraMap.entrySet()) {
            try {
                jSONObject.put(String.valueOf(entry.getKey()), entry.getValue());
            } catch (JSONException e) {
                tjf.w(TAG, "getExtrasJson error", e);
            }
        }
        return jSONObject.toString();
    }

    public final E getNewInstance() {
        E e = this.mNewInstance;
        if (e != null) {
            this.mOldInstance = e;
            this.mNewInstance = null;
            return e;
        }
        E createNewInstance = createNewInstance();
        this.mOldInstance = createNewInstance;
        return createNewInstance;
    }

    public final String getResClzName() {
        E e = this.mNewInstance;
        if (e != null) {
            return e.getClass().getCanonicalName();
        }
        E e2 = this.mOldInstance;
        if (e2 != null) {
            return e2.getClass().getCanonicalName();
        }
        E createNewInstance = createNewInstance();
        this.mNewInstance = createNewInstance;
        if (createNewInstance != null) {
            return createNewInstance.getClass().getCanonicalName();
        }
        tjf.x(TAG, "ProtocolBaseCallback getResClzName failed");
        return null;
    }

    public final int getResUri() {
        E e = this.mNewInstance;
        if (e != null) {
            return e.uri();
        }
        E e2 = this.mOldInstance;
        if (e2 != null) {
            return e2.uri();
        }
        E createNewInstance = createNewInstance();
        this.mNewInstance = createNewInstance;
        if (createNewInstance != null) {
            return createNewInstance.uri();
        }
        tjf.x(TAG, "ProtocolBaseCallback getResUri failed");
        return -1;
    }

    public void putExtra(short s2, String str) {
        this.extraMap.put(Short.valueOf(s2), str);
    }

    public void putExtras(HashMap<Short, String> hashMap) {
        this.extraMap.putAll(hashMap);
    }
}
\n~~~\n\nSmali classes included: 15\nJava classes included: 14\n