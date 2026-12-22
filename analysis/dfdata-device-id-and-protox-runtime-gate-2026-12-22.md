# DFData device-ID producer and ProtoX runtime gate audit\n\nSource: SHA-256 verified Likee 5.52.1 APK.\n\nFocused classes found: 24\n\n## CLASS smali_classes3/video/like/e2l.smali\n~~~smali\n.class public final Lvideo/like/e2l;
.super Ljava/lang/Object;


# static fields
.field static final y:I

.field static final z:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const/4 v0, 0x0

    invoke-static {v0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "v_app_status"

    const-string v3, "use_protox_config"

    invoke-static {v2, v3, v1, v0}, Lvideo/like/mgn;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Integer;

    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    sput v1, Lvideo/like/e2l;->y:I

    const/4 v2, 0x2

    if-ne v1, v2, :cond_0

    const/4 v0, 0x1

    :cond_0
    sput-boolean v0, Lvideo/like/e2l;->z:Z

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static y()Z
    .locals 1

    sget-boolean v0, Lvideo/like/e2l;->z:Z

    return v0
.end method

.method public static z()I
    .locals 1

    sget v0, Lvideo/like/e2l;->y:I

    return v0
.end method
\n~~~\n\n## CLASS smali_classes3/video/like/mgn.smali\n~~~smali\n.class public final Lvideo/like/mgn;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static u(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    :try_start_0
    invoke-static {p0}, Lvideo/like/mgn;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-interface {p0, p1}, Landroid/content/SharedPreferences$Editor;->remove(Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    invoke-static {}, Lvideo/like/sgn;->y()Lvideo/like/sgn;

    move-result-object p1

    invoke-virtual {p1, p0}, Lvideo/like/sgn;->z(Landroid/content/SharedPreferences$Editor;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    const-string p1, "SharedPreferenceManager"

    const-string v0, "remove() catch an exception."

    invoke-static {p1, v0, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    return-void
.end method

.method public static v(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Object;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/content/SharedPreferences$Editor;",
            "Ljava/lang/String;",
            "TT;I)V"
        }
    .end annotation

    if-eqz p0, :cond_e

    if-eqz p3, :cond_c

    const/4 v0, 0x1

    if-eq p3, v0, :cond_a

    const/4 v0, 0x2

    if-eq p3, v0, :cond_8

    const/4 v0, 0x3

    if-eq p3, v0, :cond_5

    const/4 v0, 0x4

    if-eq p3, v0, :cond_3

    const/4 v0, 0x5

    if-eq p3, v0, :cond_0

    goto/16 :goto_2

    :cond_0
    if-eqz p2, :cond_2

    instance-of p3, p2, Ljava/util/Set;

    if-eqz p3, :cond_1

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_2
    :goto_0
    check-cast p2, Ljava/util/Set;

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putStringSet(Ljava/lang/String;Ljava/util/Set;)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_3
    instance-of p3, p2, Ljava/lang/Boolean;

    if-eqz p3, :cond_4

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_4
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_5
    if-eqz p2, :cond_7

    instance-of p3, p2, Ljava/lang/String;

    if-eqz p3, :cond_6

    goto :goto_1

    :cond_6
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_7
    :goto_1
    check-cast p2, Ljava/lang/String;

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_8
    instance-of p3, p2, Ljava/lang/Number;

    if-eqz p3, :cond_9

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putFloat(Ljava/lang/String;F)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_9
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    throw p0

    :cond_a
    instance-of p3, p2, Ljava/lang/Number;

    if-eqz p3, :cond_b

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide p2

    invoke-interface {p0, p1, p2, p3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_b
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    throw p0

    :cond_c
    instance-of p3, p2, Ljava/lang/Number;

    if-eqz p3, :cond_d

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_2

    :cond_d
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    throw p0

    :cond_e
    :goto_2
    return-void
.end method

.method public static w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;I)V
    .locals 0

    :try_start_0
    invoke-static {p0}, Lvideo/like/mgn;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p0

    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    invoke-static {p0, p1, p2, p3}, Lvideo/like/mgn;->v(Landroid/content/SharedPreferences$Editor;Ljava/lang/String;Ljava/lang/Object;I)V

    invoke-static {}, Lvideo/like/sgn;->y()Lvideo/like/sgn;

    move-result-object p1

    invoke-virtual {p1, p0}, Lvideo/like/sgn;->z(Landroid/content/SharedPreferences$Editor;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    const-string p1, "SharedPreferenceManager"

    const-string p2, "catch an exception when put to sp."

    invoke-static {p1, p2, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    return-void
.end method

.method public static x(ILjava/lang/String;Ljava/lang/Object;)V
    .locals 1

    const-string v0, "v_app_status"

    invoke-static {v0, p1, p2, p0}, Lvideo/like/mgn;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;I)V

    return-void
.end method

.method public static y(Ljava/lang/String;)Landroid/content/SharedPreferences;
    .locals 1

    sget v0, Lvideo/like/gn0;->u:I

    sget-object v0, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;

    invoke-virtual {v0, p0}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p0

    return-object p0
.end method

.method public static z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Object;I)Ljava/lang/Object;
    .locals 1

    invoke-static {p0}, Lvideo/like/mgn;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p0

    if-eqz p0, :cond_e

    if-eqz p3, :cond_c

    const/4 v0, 0x1

    if-eq p3, v0, :cond_a

    const/4 v0, 0x2

    if-eq p3, v0, :cond_8

    const/4 v0, 0x3

    if-eq p3, v0, :cond_5

    const/4 v0, 0x4

    if-eq p3, v0, :cond_3

    const/4 v0, 0x5

    if-eq p3, v0, :cond_0

    goto/16 :goto_2

    :cond_0
    if-eqz p2, :cond_2

    instance-of p3, p2, Ljava/util/Set;

    if-eqz p3, :cond_1

    goto :goto_0

    :cond_1
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_2
    :goto_0
    check-cast p2, Ljava/util/Set;

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getStringSet(Ljava/lang/String;Ljava/util/Set;)Ljava/util/Set;

    move-result-object p0

    return-object p0

    :cond_3
    instance-of p3, p2, Ljava/lang/Boolean;

    if-eqz p3, :cond_4

    check-cast p2, Ljava/lang/Boolean;

    invoke-virtual {p2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    return-object p0

    :cond_4
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_5
    if-eqz p2, :cond_7

    instance-of p3, p2, Ljava/lang/String;

    if-eqz p3, :cond_6

    goto :goto_1

    :cond_6
    new-instance p0, Ljava/lang/ClassCastException;

    invoke-direct {p0}, Ljava/lang/ClassCastException;-><init>()V

    throw p0

    :cond_7
    :goto_1
    check-cast p2, Ljava/lang/String;

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_8
    instance-of p3, p2, Ljava/lang/Number;

    if-eqz p3, :cond_9

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->floatValue()F

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getFloat(Ljava/lang/String;F)F

    move-result p0

    invoke-static {p0}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object p0

    return-object p0

    :cond_9
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    throw p0

    :cond_a
    instance-of p3, p2, Ljava/lang/Number;

    if-eqz p3, :cond_b

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide p2

    invoke-interface {p0, p1, p2, p3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p0

    return-object p0

    :cond_b
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    throw p0

    :cond_c
    instance-of p3, p2, Ljava/lang/Number;

    if-eqz p3, :cond_d

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-interface {p0, p1, p2}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result p0

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    return-object p0

    :cond_d
    new-instance p0, Ljava/lang/NumberFormatException;

    invoke-direct {p0}, Ljava/lang/NumberFormatException;-><init>()V

    throw p0

    :cond_e
    :goto_2
    const/4 p0, 0x0

    return-object p0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/DFData$z.smali\n~~~smali\n.class public final Lsg/bigo/sdk/network/util/DFData$z;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsg/bigo/sdk/network/util/DFData;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "z"
.end annotation


# instance fields
.field public x:Ljava/lang/String;

.field public final y:Ljava/util/ArrayList;

.field public z:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/String;
    .locals 7

    new-instance v0, Ljava/lang/StringBuffer;

    invoke-direct {v0}, Ljava/lang/StringBuffer;-><init>()V

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Exception;

    invoke-virtual {v0}, Ljava/lang/StringBuffer;->length()I

    move-result v3

    const-string v4, "\n"

    if-lez v3, :cond_0

    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    :cond_0
    invoke-virtual {v2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    new-instance v5, Ljava/io/StringWriter;

    invoke-direct {v5}, Ljava/io/StringWriter;-><init>()V

    new-instance v6, Ljava/io/PrintWriter;

    invoke-direct {v6, v5}, Ljava/io/PrintWriter;-><init>(Ljava/io/Writer;)V

    invoke-virtual {v2, v6}, Ljava/lang/Throwable;->printStackTrace(Ljava/io/PrintWriter;)V

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v0, v3}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    :cond_1
    invoke-virtual {v5}, Ljava/io/StringWriter;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuffer;->append(Ljava/lang/String;)Ljava/lang/StringBuffer;

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuffer;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/DFData.smali\n~~~smali\n.class public Lsg/bigo/sdk/network/util/DFData;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/io/Serializable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/sdk/network/util/DFData$z;
    }
.end annotation


# static fields
.field private static final CONFIG_VERSION:I = 0x0

.field private static final FILE_NAME:Ljava/lang/String; = "df.dat"

.field private static final FILE_V2_NAME:Ljava/lang/String; = "dfv2.dat"

.field private static final IV_BYTES:[B

.field private static final KEY_BYTES:[B

.field private static final TAG:Ljava/lang/String; = "DFData"

.field private static final serialVersionUID:J = 0x1L


# instance fields
.field private configVersion:I

.field protected ctime:J

.field protected devId:Ljava/lang/String;

.field protected dfs:Ljava/util/LinkedList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/LinkedList<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private transient mContext:Landroid/content/Context;

.field private final transient mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    const/16 v0, 0x10

    new-array v1, v0, [B

    fill-array-data v1, :array_0

    sput-object v1, Lsg/bigo/sdk/network/util/DFData;->IV_BYTES:[B

    new-array v0, v0, [B

    fill-array-data v0, :array_1

    sput-object v0, Lsg/bigo/sdk/network/util/DFData;->KEY_BYTES:[B

    return-void

    nop

    :array_0
    .array-data 1
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
        0x0t
    .end array-data

    :array_1
    .array-data 1
        0x22t
        0x35t
        0x46t
        0x73t
        0x11t
        0x72t
        0x53t
        0x32t
        0x10t
        0x55t
        0x12t
        0x16t
        0x18t
        0x27t
        0x61t
        0x13t
    .end array-data
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 3

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    new-instance v0, Lsg/bigo/sdk/network/util/DFData$z;

    invoke-direct {v0}, Lsg/bigo/sdk/network/util/DFData$z;-><init>()V

    iput-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    invoke-direct {p0}, Lsg/bigo/sdk/network/util/DFData;->load()V

    iget-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-static {}, Lvideo/like/th4;->x()Landroid/os/Handler;

    move-result-object v1

    new-instance v2, Lsg/bigo/sdk/network/util/x;

    invoke-direct {v2, p1, v0}, Lsg/bigo/sdk/network/util/x;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    :goto_0
    return-void
.end method

.method private static compose([B[B)[B
    .locals 5

    array-length v0, p0

    new-array v0, v0, [B

    const/4 v1, 0x0

    :goto_0
    array-length v2, p0

    if-ge v1, v2, :cond_0

    aget-byte v2, p0, v1

    int-to-byte v3, v1

    array-length v4, p1

    xor-int/2addr v2, v3

    int-to-byte v2, v2

    aput-byte v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method private copy(Lsg/bigo/sdk/network/util/DFData;)V
    .locals 2

    iget v0, p1, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    iput v0, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    iget-wide v0, p1, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    iput-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    iget-object v0, p1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    iput-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    iget-object p1, p1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    return-void
.end method

.method public static decrypt([B[B)[B
    .locals 0
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    :try_start_0
    invoke-static {p0, p1}, Lsg/bigo/sdk/network/util/DFData;->decryptWithoutCatch([B[B)[B

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static decryptWithoutCatch([B[B)[B
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-string v0, ",input data:"

    const-string v1, "sdk cipher.decrypt new key failed:,input len:"

    const-string v2, "DFData"

    new-instance v3, Ljavax/crypto/spec/SecretKeySpec;

    const-string v4, "AES"

    invoke-direct {v3, p1, v4}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;

    sget-object v4, Lsg/bigo/sdk/network/util/DFData;->IV_BYTES:[B

    invoke-direct {p1, v4}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    :try_start_0
    const-string v4, "AES/CBC/PKCS5Padding"

    invoke-static {v4}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v4

    const/4 v5, 0x2

    invoke-virtual {v4, v5, v3, p1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    invoke-virtual {v4, p0}, Ljavax/crypto/Cipher;->doFinal([B)[B

    move-result-object p0
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p0

    :catch_0
    move-exception p1

    goto :goto_0

    :catch_1
    move-exception p1

    goto :goto_1

    :goto_0
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v1, p0

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v3, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0, p1}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance p0, Ljava/lang/Exception;

    const-string v0, "decrypt error"

    invoke-direct {p0, v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p0

    :goto_1
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v1, p0

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p0}, Ljava/util/Arrays;->toString([B)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v2, v0, p1}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object p0
.end method

.method private doUpgrade(II)V
    .locals 0

    if-ne p1, p2, :cond_0

    return-void

    :cond_0
    iput p2, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    return-void
.end method

.method public static encrypt([B[B)[B
    .locals 5
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "TrulyRandom"
        }
    .end annotation

    const-string v0, "sdk cipher.encrypt failed"

    const-string v1, "DFData"

    new-instance v2, Ljavax/crypto/spec/SecretKeySpec;

    const-string v3, "AES"

    invoke-direct {v2, p1, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V

    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;

    sget-object v3, Lsg/bigo/sdk/network/util/DFData;->IV_BYTES:[B

    invoke-direct {p1, v3}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    :try_start_0
    const-string v3, "AES/CBC/PKCS5Padding"

    invoke-static {v3}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v3, v4, v2, p1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V

    invoke-virtual {v3, p0}, Ljavax/crypto/Cipher;->doFinal([B)[B

    move-result-object p0
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_5
    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_4
    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljavax/crypto/IllegalBlockSizeException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljavax/crypto/BadPaddingException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_6

    :catch_0
    move-exception p0

    goto :goto_0

    :catch_1
    move-exception p0

    goto :goto_1

    :catch_2
    move-exception p0

    goto :goto_2

    :catch_3
    move-exception p0

    goto :goto_3

    :catch_4
    move-exception p0

    goto :goto_4

    :catch_5
    move-exception p1

    goto :goto_7

    :goto_0
    invoke-static {v1, v0, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :goto_1
    invoke-static {v1, v0, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :goto_2
    invoke-static {v1, v0, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :goto_3
    invoke-static {v1, v0, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    goto :goto_5

    :goto_4
    invoke-static {v1, v0, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_5
    const/4 p0, 0x0

    :goto_6
    return-object p0

    :goto_7
    const-string v0, "sdk cipher.encrypt failed, no such algorithm"

    invoke-static {v1, v0, p1}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    return-object p0
.end method

.method private static genKeyBytes(Landroid/content/Context;)[B
    .locals 2

    invoke-static {p0}, Lvideo/like/mnq;->u(Landroid/content/Context;)J

    move-result-wide v0

    sget-object p0, Lsg/bigo/sdk/network/util/DFData;->KEY_BYTES:[B

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    move-result-object v0

    invoke-static {p0, v0}, Lsg/bigo/sdk/network/util/DFData;->compose([B[B)[B

    move-result-object p0

    return-object p0
.end method

.method private static genKeyBytesV2(Landroid/content/Context;)[B
    .locals 1

    sget-object v0, Lsg/bigo/sdk/network/util/DFData;->KEY_BYTES:[B

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    invoke-static {v0, p0}, Lsg/bigo/sdk/network/util/DFData;->compose([B[B)[B

    move-result-object p0

    return-object p0
.end method

.method private getExtraMsg()Ljava/lang/String;
    .locals 2

    iget-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private declared-synchronized load()V
    .locals 7

    const-string v0, "DFData decrypt failed length="

    monitor-enter p0

    :try_start_0
    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v2, ""

    iput-object v2, v1, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    iget-object v3, v1, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V

    iput-object v2, v1, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const/4 v1, 0x0

    :try_start_1
    iget-object v2, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    const-string v3, "dfv2.dat"

    invoke-static {v2, v3}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :try_start_2
    invoke-static {v2}, Lvideo/like/mnq;->E(Ljava/io/File;)[B

    move-result-object v3
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception v0

    goto/16 :goto_8

    :catch_0
    move-exception v3

    :try_start_3
    const-string v4, "DeviceId"

    const-string v5, "DFData read v2 file failed."

    invoke-static {v4, v5, v3}, Lvideo/like/hrp;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    iget-object v4, v4, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v3, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v4, "read_v2"

    iput-object v4, v3, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    iget-object v3, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v4, "read_v2_failed"

    iput-object v4, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;

    move-object v3, v1

    :goto_0
    if-eqz v3, :cond_0

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    invoke-static {v4}, Lsg/bigo/sdk/network/util/DFData;->genKeyBytesV2(Landroid/content/Context;)[B

    move-result-object v4

    goto :goto_2

    :catch_1
    move-exception v0

    goto/16 :goto_6

    :cond_0
    iget-object v2, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    const-string v4, "df.dat"

    invoke-static {v2, v4}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object v2
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    invoke-static {v2}, Lvideo/like/mnq;->E(Ljava/io/File;)[B

    move-result-object v3
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_1

    :catch_2
    move-exception v4

    :try_start_5
    const-string v5, "DeviceId"

    const-string v6, "DFData read v1 file failed."

    invoke-static {v5, v6, v4}, Lvideo/like/hrp;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v5, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    iget-object v5, v5, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v5, "read_v1"

    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v5, "read_v1_failed"

    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;

    :goto_1
    if-eqz v3, :cond_3

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    invoke-static {v4}, Lsg/bigo/sdk/network/util/DFData;->genKeyBytes(Landroid/content/Context;)[B

    move-result-object v4
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_2
    :try_start_6
    invoke-static {v3, v4}, Lsg/bigo/sdk/network/util/DFData;->decryptWithoutCatch([B[B)[B

    move-result-object v4
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    goto :goto_3

    :catch_3
    move-exception v4

    :try_start_7
    iget-object v5, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    iget-object v5, v5, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v5, "decrypt"

    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v5, "decrypt_failed"

    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;

    move-object v4, v1

    :goto_3
    if-nez v4, :cond_1

    const-string v4, "DeviceId"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length v0, v3

    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v2}, Ljava/io/File;->delete()Z
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    monitor-exit p0

    return-void

    :cond_1
    :try_start_8
    new-instance v0, Ljava/io/ByteArrayInputStream;

    invoke-direct {v0, v4}, Ljava/io/ByteArrayInputStream;-><init>([B)V

    new-instance v2, Ljava/io/ObjectInputStream;

    invoke-direct {v2, v0}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    :try_start_9
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsg/bigo/sdk/network/util/DFData;

    if-eqz v0, :cond_2

    invoke-direct {p0, v0}, Lsg/bigo/sdk/network/util/DFData;->copy(Lsg/bigo/sdk/network/util/DFData;)V

    iget v0, v0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    const/4 v1, 0x0

    invoke-direct {p0, v0, v1}, Lsg/bigo/sdk/network/util/DFData;->doUpgrade(II)V

    goto :goto_4

    :catchall_1
    move-exception v0

    move-object v1, v2

    goto :goto_8

    :catch_4
    move-exception v0

    move-object v1, v2

    goto :goto_6

    :cond_2
    :goto_4
    invoke-virtual {p0}, Lsg/bigo/sdk/network/util/DFData;->toString()Ljava/lang/String;
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    :try_start_a
    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5
    .catchall {:try_start_a .. :try_end_a} :catchall_2

    goto :goto_7

    :catchall_2
    move-exception v0

    goto :goto_a

    :catch_5
    move-exception v0

    :try_start_b
    const-string v1, "DeviceId"

    const-string v2, "DFData close DFData input stream failed"

    :goto_5
    invoke-static {v1, v2, v0}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_2

    goto :goto_7

    :cond_3
    :try_start_c
    const-string v0, "DeviceId"

    const-string v2, "DFData load empty file."

    invoke-static {v0, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_c
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    monitor-exit p0

    return-void

    :goto_6
    :try_start_d
    const-string v2, "DeviceId"

    const-string v3, "DFData load failed"

    invoke-static {v2, v3, v0}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v2, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    const-string v2, "load"

    iput-object v2, v0, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    const-string v2, "load_failed"

    iput-object v2, v0, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    if-eqz v1, :cond_4

    :try_start_e
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_e
    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_6
    .catchall {:try_start_e .. :try_end_e} :catchall_2

    goto :goto_7

    :catch_6
    move-exception v0

    :try_start_f
    const-string v1, "DeviceId"

    const-string v2, "DFData close DFData input stream failed"
    :try_end_f
    .catchall {:try_start_f .. :try_end_f} :catchall_2

    goto :goto_5

    :cond_4
    :goto_7
    monitor-exit p0

    return-void

    :goto_8
    if-eqz v1, :cond_5

    :try_start_10
    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_7
    .catchall {:try_start_10 .. :try_end_10} :catchall_2

    goto :goto_9

    :catch_7
    move-exception v1

    :try_start_11
    const-string v2, "DeviceId"

    const-string v3, "DFData close DFData input stream failed"

    invoke-static {v2, v3, v1}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_5
    :goto_9
    throw v0

    :goto_a
    monitor-exit p0
    :try_end_11
    .catchall {:try_start_11 .. :try_end_11} :catchall_2

    throw v0
.end method


# virtual methods
.method public getErrorMessage()Lsg/bigo/sdk/network/util/DFData$z;
    .locals 1

    iget-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;

    return-object v0
.end method

.method public declared-synchronized reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V
    .locals 5

    const-string v0, "reset devId="

    monitor-enter p0

    :try_start_0
    const-string v1, "DeviceId"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", curDf="

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    iput v0, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-nez v4, :cond_0

    const-wide/16 v0, 0x1

    :cond_0
    iput-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    new-instance p1, Ljava/util/LinkedList;

    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V

    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    if-eqz p2, :cond_1

    invoke-direct {p0}, Lsg/bigo/sdk/network/util/DFData;->getExtraMsg()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lsg/bigo/sdk/network/util/z;->v(Ljava/lang/String;)V

    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {p2}, Lsg/bigo/sdk/network/util/z;->a()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :cond_1
    :goto_0
    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_2

    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    iget-object p2, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-static {}, Lvideo/like/th4;->x()Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lsg/bigo/sdk/network/util/w;

    invoke-direct {v1, p1, p2, p3}, Lsg/bigo/sdk/network/util/w;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit p0

    return-void

    :goto_1
    :try_start_1
    monitor-exit p0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public declared-synchronized save(Landroid/content/Context;)V
    .locals 4

    const-string v0, "DFData network data encrypt failed length="

    const-string v1, "DFData save devId="

    monitor-enter p0

    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Lvideo/like/ps1;

    invoke-interface {p1}, Lvideo/like/ps1;->E()Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "DeviceId"

    const-string v0, "DFData save must be called from service process"

    invoke-static {p1, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    goto/16 :goto_7

    :cond_0
    :try_start_1
    const-string p1, "DeviceId"

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p1, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/4 p1, 0x0

    :try_start_2
    new-instance v1, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V

    new-instance v2, Ljava/io/ObjectOutputStream;

    invoke-direct {v2, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {v2, p0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V

    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->flush()V

    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p1

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    invoke-static {v1}, Lsg/bigo/sdk/network/util/DFData;->genKeyBytesV2(Landroid/content/Context;)[B

    move-result-object v1

    invoke-static {p1, v1}, Lsg/bigo/sdk/network/util/DFData;->encrypt([B[B)[B

    move-result-object v1

    if-nez v1, :cond_2

    if-eqz p1, :cond_1

    const-string v1, "DeviceId"

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    array-length p1, p1

    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1, p1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :catchall_1
    move-exception p1

    goto/16 :goto_5

    :catch_0
    move-exception p1

    goto :goto_3

    :cond_1
    const-string p1, "DeviceId"

    const-string v0, "DFData network data encrypt failed data is null!"

    invoke-static {p1, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :goto_0
    :try_start_4
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    goto :goto_1

    :catch_1
    move-exception p1

    :try_start_5
    const-string v0, "DFData"

    const-string v1, "DFData close DFData output stream failed"

    invoke-static {v0, v1, p1}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :goto_1
    monitor-exit p0

    return-void

    :cond_2
    :try_start_6
    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    const-string v0, "dfv2.dat"

    invoke-static {p1, v0}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-static {p1, v1}, Lvideo/like/mnq;->I(Ljava/io/File;[B)V

    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    const-string v0, "df.dat"

    invoke-static {p1, v0}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/File;->exists()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-virtual {p1}, Ljava/io/File;->delete()Z

    :cond_3
    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;

    invoke-direct {p0}, Lsg/bigo/sdk/network/util/DFData;->getExtraMsg()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lvideo/like/mnq;->v(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    :try_start_7
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_7
    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_4

    :catch_2
    move-exception p1

    :try_start_8
    const-string v0, "DFData"

    const-string v1, "DFData close DFData output stream failed"

    :goto_2
    invoke-static {v0, v1, p1}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_0

    goto :goto_4

    :catchall_2
    move-exception v0

    move-object v2, p1

    move-object p1, v0

    goto :goto_5

    :catch_3
    move-exception v0

    move-object v2, p1

    move-object p1, v0

    :goto_3
    :try_start_9
    const-string v0, "DeviceId"

    const-string v1, "DFData save failed"

    invoke-static {v0, v1, p1}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_1

    if-eqz v2, :cond_4

    :try_start_a
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_4
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    goto :goto_4

    :catch_4
    move-exception p1

    :try_start_b
    const-string v0, "DFData"

    const-string v1, "DFData close DFData output stream failed"
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    goto :goto_2

    :cond_4
    :goto_4
    monitor-exit p0

    return-void

    :goto_5
    if-eqz v2, :cond_5

    :try_start_c
    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_5
    .catchall {:try_start_c .. :try_end_c} :catchall_0

    goto :goto_6

    :catch_5
    move-exception v0

    :try_start_d
    const-string v1, "DFData"

    const-string v2, "DFData close DFData output stream failed"

    invoke-static {v1, v2, v0}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_5
    :goto_6
    throw p1

    :goto_7
    monitor-exit p0
    :try_end_d
    .catchall {:try_start_d .. :try_end_d} :catchall_0

    throw p1
.end method

.method public toString()Ljava/lang/String;
    .locals 5

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[DFData configVer:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget v1, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ",ctime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ",devId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",dfs.size="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    if-nez v1, :cond_0

    const-string v1, "0"

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    const-string v2, "]"

    if-eqz v1, :cond_2

    const-string v1, ",dfs={"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    const-string v4, "\n["

    invoke-static {v0, v4, v3, v2}, Lvideo/like/u9;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const-string v1, "}"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/u.smali\n~~~smali\n.class final Lsg/bigo/sdk/network/util/u;
.super Ljava/lang/Object;


# static fields
.field private static y:Ljava/lang/String; = ""

.field private static z:Z


# direct methods
.method constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static x(Landroid/content/Context;)V
    .locals 7

    sget-boolean v0, Lsg/bigo/sdk/network/util/u;->z:Z

    if-eqz v0, :cond_0

    return-void

    :cond_0
    const-class v0, Lsg/bigo/sdk/network/util/u;

    monitor-enter v0

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object p0

    const-string v1, "android_id"

    invoke-static {p0, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catch_0
    move-exception p0

    :try_start_1
    const-string v1, "DeviceInfo"

    const-string v2, "getAndroidId failed"

    invoke-static {v1, v2, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    const/4 p0, 0x0

    :goto_0
    sput-object p0, Lsg/bigo/sdk/network/util/u;->y:Ljava/lang/String;

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v1, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v4, 0x8

    if-ge v1, v4, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    array-length v1, p0

    const/4 v4, 0x0

    :goto_1
    if-ge v4, v1, :cond_4

    aget-char v5, p0, v4

    const/16 v6, 0x30

    if-eq v5, v6, :cond_3

    const/4 v3, 0x1

    goto :goto_2

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    if-nez v3, :cond_5

    const-string p0, ""

    sput-object p0, Lsg/bigo/sdk/network/util/u;->y:Ljava/lang/String;

    goto :goto_3

    :catchall_0
    move-exception p0

    goto :goto_4

    :cond_5
    :goto_3
    sput-boolean v2, Lsg/bigo/sdk/network/util/u;->z:Z

    monitor-exit v0

    return-void

    :goto_4
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static y(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    invoke-static {p0}, Lsg/bigo/sdk/network/util/u;->x(Landroid/content/Context;)V

    sget-object p0, Lsg/bigo/sdk/network/util/u;->y:Ljava/lang/String;

    return-object p0
.end method

.method public static z(Landroid/content/Context;)Ljava/lang/String;
    .locals 0

    invoke-static {p0}, Lsg/bigo/sdk/network/util/u;->x(Landroid/content/Context;)V

    invoke-static {}, Lvideo/like/mnq;->w()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/w.smali\n~~~smali\n.class final Lsg/bigo/sdk/network/util/w;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic x:Ljava/lang/String;

.field final synthetic y:Ljava/lang/String;

.field final synthetic z:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/sdk/network/util/w;->z:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/sdk/network/util/w;->y:Ljava/lang/String;

    iput-object p3, p0, Lsg/bigo/sdk/network/util/w;->x:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    iget-object v0, p0, Lsg/bigo/sdk/network/util/w;->z:Landroid/content/Context;

    invoke-static {v0}, Lsg/bigo/sdk/network/util/v;->z(Landroid/content/Context;)V

    iget-object v0, p0, Lsg/bigo/sdk/network/util/w;->y:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_0

    invoke-static {v0}, Lvideo/like/mnq;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_0

    :cond_0
    const-string v1, ""

    :goto_0
    const-string v2, "*"

    invoke-static {}, Lsg/bigo/sdk/network/util/v;->y()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-static {v1}, Lsg/bigo/sdk/network/util/v;->x(Ljava/lang/String;)V

    return-void

    :cond_1
    invoke-static {}, Lsg/bigo/sdk/network/util/v;->y()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    invoke-static {v1}, Lsg/bigo/sdk/network/util/v;->x(Ljava/lang/String;)V

    iget-object v1, p0, Lsg/bigo/sdk/network/util/w;->x:Ljava/lang/String;

    invoke-static {v1, v0}, Lsg/bigo/sdk/network/util/v;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/x.smali\n~~~smali\n.class final Lsg/bigo/sdk/network/util/x;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field final synthetic y:Ljava/lang/String;

.field final synthetic z:Landroid/content/Context;


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/sdk/network/util/x;->z:Landroid/content/Context;

    iput-object p2, p0, Lsg/bigo/sdk/network/util/x;->y:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 2

    iget-object v0, p0, Lsg/bigo/sdk/network/util/x;->z:Landroid/content/Context;

    invoke-static {v0}, Lsg/bigo/sdk/network/util/v;->z(Landroid/content/Context;)V

    const-string v0, "*"

    invoke-static {}, Lsg/bigo/sdk/network/util/v;->y()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lsg/bigo/sdk/network/util/x;->y:Ljava/lang/String;

    invoke-static {v0}, Lvideo/like/mnq;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lsg/bigo/sdk/network/util/v;->x(Ljava/lang/String;)V

    :cond_0
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/y.smali\n~~~smali\n.class public final Lsg/bigo/sdk/network/util/y;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lsg/bigo/sdk/network/util/y$y;,
        Lsg/bigo/sdk/network/util/y$x;
    }
.end annotation


# static fields
.field private static u:Lsg/bigo/sdk/network/util/y$y; = null

.field private static v:Z = false

.field private static w:I = -0x1

.field private static x:I = -0x1

.field private static y:Lsg/bigo/sdk/network/util/z;

.field private static z:Lsg/bigo/sdk/network/util/DFData;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static declared-synchronized a(ILandroid/content/Context;)V
    .locals 5

    const-string v0, "onGetDFThreshold, devId="

    const-string v1, "onGetDFThreshold sScore="

    const-class v2, Lsg/bigo/sdk/network/util/y;

    monitor-enter v2

    :try_start_0
    invoke-static {p1}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V

    if-ltz p0, :cond_2

    const/16 v3, 0x46

    if-le p0, v3, :cond_0

    goto :goto_1

    :cond_0
    sput p0, Lsg/bigo/sdk/network/util/y;->w:I

    const-string v3, "DeviceId"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget v1, Lsg/bigo/sdk/network/util/y;->x:I

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", sThreshold="

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget v1, Lsg/bigo/sdk/network/util/y;->w:I

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    sget v1, Lsg/bigo/sdk/network/util/y;->x:I

    const/4 v3, -0x1

    if-eq v1, v3, :cond_1

    if-ge v1, p0, :cond_1

    sget-object p0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->u()Ljava/lang/String;

    move-result-object v1

    sget-object v3, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    const-string v4, "score_low"

    invoke-virtual {p0, v1, v3, v4}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V

    sget-object p0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    invoke-virtual {p0, p1}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V

    const/16 p0, 0x64

    sput p0, Lsg/bigo/sdk/network/util/y;->x:I

    const-string p0, "DeviceId"

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v0, v0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    sget-object p0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;

    if-eqz p0, :cond_1

    const/4 p1, 0x1

    invoke-interface {p0, p1}, Lsg/bigo/sdk/network/util/y$y;->z(I)V
    :try_end_0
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

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    iput-object v1, v0, Lvideo/like/dli;->w:Ljava/lang/String;

    sget v1, Lsg/bigo/sdk/network/util/y;->x:I

    int-to-byte v1, v1

    iput-byte v1, v0, Lvideo/like/dli;->v:B

    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->b()Ljava/util/HashMap;

    move-result-object v1

    iput-object v1, v0, Lvideo/like/dli;->u:Ljava/util/HashMap;

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    if-eqz v1, :cond_2

    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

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

    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v2}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;

    move-result-object v2

    invoke-virtual {v1, v2}, Lsg/bigo/sdk/network/util/z;->y(Lsg/bigo/sdk/network/util/z;)Z

    move-result v1

    if-nez v1, :cond_2

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->a()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    new-instance v3, Ljava/util/LinkedList;

    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V

    iput-object v3, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_1

    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v2, v1}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    :cond_1
    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    invoke-virtual {v1, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V

    const/16 p0, 0x64

    sput p0, Lsg/bigo/sdk/network/util/y;->x:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_2
    monitor-exit v0

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method public static d(Lsg/bigo/sdk/network/util/y$y;)V
    .locals 0

    sput-object p0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;

    return-void
.end method

.method private static declared-synchronized e(Landroid/content/Context;)V
    .locals 3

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

    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v2}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;

    move-result-object v2

    invoke-virtual {v1, v2}, Lsg/bigo/sdk/network/util/z;->y(Lsg/bigo/sdk/network/util/z;)Z

    move-result v1

    if-nez v1, :cond_4

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v2, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    if-nez v2, :cond_1

    new-instance v2, Ljava/util/LinkedList;

    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V

    iput-object v2, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    :cond_1
    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->a()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_2

    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v2, v1}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    :cond_2
    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I

    move-result v1

    const/4 v2, 0x3

    if-le v1, v2, :cond_3

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    invoke-virtual {v1}, Ljava/util/LinkedList;->removeLast()Ljava/lang/Object;

    :cond_3
    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    invoke-virtual {v1, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_4
    monitor-exit v0

    return-void

    :goto_1
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method private static declared-synchronized u(Landroid/content/Context;)V
    .locals 10

    const-string v0, "init, devId="

    const-string v1, "init reset new, "

    const-string v2, "init reset old, "

    const-string v3, "init, devId="

    const-class v4, Lsg/bigo/sdk/network/util/y;

    monitor-enter v4

    :try_start_0
    sget-object v5, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    if-nez v5, :cond_0

    new-instance v5, Lsg/bigo/sdk/network/util/DFData;

    invoke-direct {v5, p0}, Lsg/bigo/sdk/network/util/DFData;-><init>(Landroid/content/Context;)V

    sput-object v5, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    const-string v5, "DeviceId"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v3, v3, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v5, v3}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :catchall_0
    move-exception p0

    goto/16 :goto_6

    :cond_0
    :goto_0
    sget-object v3, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    if-nez v3, :cond_1

    const-string v3, "DeviceId"

    const-string v5, "init, do getDFInfo."

    invoke-static {v3, v5}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {p0}, Lsg/bigo/sdk/network/util/z;->w(Landroid/content/Context;)Lsg/bigo/sdk/network/util/z;

    move-result-object v3

    sput-object v3, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    :cond_1
    sget-object v3, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-wide v5, v3, Lsg/bigo/sdk/network/util/DFData;->ctime:J

    const-wide/16 v7, 0x0

    cmp-long v9, v5, v7

    if-nez v9, :cond_7

    invoke-virtual {v3}, Lsg/bigo/sdk/network/util/DFData;->getErrorMessage()Lsg/bigo/sdk/network/util/DFData$z;

    move-result-object v3

    invoke-static {}, Lsg/bigo/sdk/network/util/y;->v()Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v6

    if-nez v6, :cond_3

    const-string v1, "DeviceId"

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    sget-object v2, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    iget-object v6, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_2

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v7, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "_old_device"

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    goto :goto_1

    :cond_2
    const-string v6, ""

    :goto_1
    invoke-virtual {v1, v5, v2, v6}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V

    const/4 v1, 0x3

    goto :goto_3

    :cond_3
    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    sget-object v5, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v5}, Lsg/bigo/sdk/network/util/z;->u()Ljava/lang/String;

    move-result-object v5

    sget-object v6, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    iget-object v7, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_4

    iget-object v7, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;

    goto :goto_2

    :cond_4
    const-string v7, ""

    :goto_2
    invoke-virtual {v2, v5, v6, v7}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V

    const-string v2, "DeviceId"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v1, 0x4

    :goto_3
    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    invoke-virtual {v2, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V

    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->e(Landroid/content/Context;)V

    sget-object v2, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;

    if-eqz v2, :cond_5

    invoke-interface {v2, v1}, Lsg/bigo/sdk/network/util/y$y;->z(I)V

    :cond_5
    const/16 v1, 0x64

    sput v1, Lsg/bigo/sdk/network/util/y;->x:I

    iget-object v1, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_6

    iget-object v1, v3, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    invoke-virtual {v3}, Lsg/bigo/sdk/network/util/DFData$z;->z()Ljava/lang/String;

    move-result-object v2

    invoke-static {p0, v1, v2}, Lsg/bigo/sdk/network/util/v;->u(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, ""

    iput-object p0, v3, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V

    iput-object p0, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;

    :cond_6
    const-string p0, "DeviceId"

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v0, v0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_5

    :cond_7
    sget p0, Lsg/bigo/sdk/network/util/y;->x:I

    const/4 v0, -0x1

    if-ne p0, v0, :cond_9

    sget-object p0, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    iget-object v0, v3, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;

    new-instance v1, Ljava/util/LinkedList;

    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V

    if-eqz v0, :cond_8

    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V

    goto :goto_4

    :cond_8
    invoke-virtual {p0, v1}, Lsg/bigo/sdk/network/util/z;->z(Ljava/util/LinkedList;)S

    move-result p0

    sput p0, Lsg/bigo/sdk/network/util/y;->x:I

    sget-object v0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;

    if-eqz v0, :cond_9

    invoke-interface {v0, p0}, Lsg/bigo/sdk/network/util/y$y;->y(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :cond_9
    :goto_5
    monitor-exit v4

    return-void

    :goto_6
    :try_start_1
    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method private static declared-synchronized v()Ljava/lang/String;
    .locals 5

    const-string v0, "get deviceId by sharedpref:"

    const-class v1, Lsg/bigo/sdk/network/util/y;

    monitor-enter v1

    :try_start_0
    const-string v2, "deviceId"

    sget-object v3, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences;->w:Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;

    invoke-virtual {v3, v2}, Lsg/bigo/mmkv/wrapper/SingleMMKVSharedPreferences$z;->y(Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v2

    const-string v3, "deviceId"

    const/4 v4, 0x0

    invoke-interface {v2, v3, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_0

    const-string v3, "DeviceId"

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v1

    return-object v2

    :catchall_0
    move-exception v0

    goto :goto_0

    :cond_0
    monitor-exit v1

    return-object v4

    :goto_0
    :try_start_1
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method public static w(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lvideo/like/mnq;->C(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static x(Landroid/content/Context;)V
    .locals 6

    const-string v0, "check_df"

    const-string v1, "resetDevId, devId="

    const-class v2, Lsg/bigo/sdk/network/util/y;

    monitor-enter v2

    :try_start_0
    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V

    sget-object v3, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    sget-object v4, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v4}, Lsg/bigo/sdk/network/util/z;->u()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;

    invoke-virtual {v3, v4, v5, v0}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V

    sget-object v0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    invoke-virtual {v0, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V

    const/16 p0, 0x64

    sput p0, Lsg/bigo/sdk/network/util/y;->x:I

    const/4 p0, -0x1

    sput p0, Lsg/bigo/sdk/network/util/y;->w:I

    const-string p0, "DeviceId"

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;

    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    sget-object p0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;

    if-eqz p0, :cond_0

    const/4 v0, 0x2

    invoke-interface {p0, v0}, Lsg/bigo/sdk/network/util/y$y;->z(I)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v2

    return-void

    :goto_1
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p0
.end method

.method static synthetic y(Landroid/content/Context;)V
    .locals 0

    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->e(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic z()V
    .locals 1

    const/4 v0, 0x1

    sput-boolean v0, Lsg/bigo/sdk/network/util/y;->v:Z

    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/sdk/network/util/z.smali\n~~~smali\n.class public final Lsg/bigo/sdk/network/util/z;
.super Ljava/lang/Object;


# instance fields
.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Ljava/lang/String;

.field private d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Ljava/lang/String;

.field private u:Ljava/lang/String;

.field private v:Ljava/lang/String;

.field private w:Ljava/lang/String;

.field private x:Ljava/lang/String;

.field private y:Ljava/lang/String;

.field private z:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static c(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method private static d(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-static {p0, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return p0
.end method

.method public static w(Landroid/content/Context;)Lsg/bigo/sdk/network/util/z;
    .locals 6

    new-instance v0, Lsg/bigo/sdk/network/util/z;

    invoke-direct {v0}, Lsg/bigo/sdk/network/util/z;-><init>()V

    invoke-static {p0}, Lvideo/like/mnq;->u(Landroid/content/Context;)J

    move-result-wide v1

    invoke-static {v1, v2}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    :try_start_0
    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    move-result-object v1

    new-instance v2, Landroid/os/StatFs;

    invoke-virtual {v1}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v2, v1}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2}, Landroid/os/StatFs;->getBlockSize()I

    move-result v1

    int-to-long v3, v1

    invoke-virtual {v2}, Landroid/os/StatFs;->getBlockCount()I

    move-result v1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    int-to-long v1, v1

    mul-long v3, v3, v1

    goto :goto_0

    :catch_0
    const-wide/16 v3, 0x0

    :goto_0
    invoke-static {v3, v4}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    const-string v1, ""

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    const-string v1, "activity"

    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/ActivityManager;

    invoke-virtual {v1}, Landroid/app/ActivityManager;->getRunningAppProcesses()Ljava/util/List;

    move-result-object v1

    const/4 v2, 0x0

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Landroid/app/ActivityManager$RunningAppProcessInfo;

    iget-object v4, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->processName:Ljava/lang/String;

    if-eqz v4, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    iget v1, v3, Landroid/app/ActivityManager$RunningAppProcessInfo;->uid:I

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    invoke-static {p0}, Lsg/bigo/sdk/network/util/u;->y(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-static {p0}, Lsg/bigo/sdk/network/util/u;->z(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    const-string v1, "ro.serialno"

    invoke-static {v1}, Lvideo/like/mnq;->p(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    const-string v1, "ro.build.product"

    invoke-static {v1}, Lvideo/like/mnq;->p(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    const-string v1, "ro.product.manufacturer"

    invoke-static {v1}, Lvideo/like/mnq;->p(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    const-string v1, "ro.product.model"

    invoke-static {v1}, Lvideo/like/mnq;->p(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    const-string v1, "ro.sf.lcd_density"

    invoke-static {v1}, Lvideo/like/mnq;->p(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, v0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    invoke-static {p0, v2}, Lvideo/like/mnq;->v(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v1, "getDFInfo: "

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Lsg/bigo/sdk/network/util/z;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    const-string v1, "DFInfo"

    invoke-static {v1, p0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return-object v0
.end method

.method public static x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;
    .locals 3

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return-object v1

    :cond_0
    :try_start_0
    new-instance v0, Lsg/bigo/sdk/network/util/z;

    invoke-direct {v0}, Lsg/bigo/sdk/network/util/z;-><init>()V

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p0, "appFirstInstallTime"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    const-string p0, "romCapacity"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    const-string p0, "imei"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    const-string p0, "linuxUid"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    const-string p0, "androidId"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    const-string p0, "advertisingId"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    const-string p0, "sn"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    const-string p0, "product"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    const-string p0, "manufacturer"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    const-string p0, "model"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    const-string p0, "lcd_density"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    const-string p0, "externalMsg"

    invoke-virtual {v2, p0}, Lorg/json/JSONObject;->optString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    iput-object p0, v0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    return-object v1
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 3

    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "appFirstInstallTime"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "romCapacity"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "imei"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "linuxUid"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "androidId"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "advertisingId"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "sn"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "product"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "manufacturer"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "model"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "lcd_density"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "externalMsg"

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final b()Ljava/util/HashMap;
    .locals 4

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    const-string v2, ""

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    move-object v1, v2

    :goto_0
    const-string v3, "appFirstInstallTime"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    move-object v1, v2

    :goto_1
    const-string v3, "romCapacity"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    move-object v1, v2

    :goto_2
    const-string v3, "imei"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    if-eqz v1, :cond_3

    goto :goto_3

    :cond_3
    move-object v1, v2

    :goto_3
    const-string v3, "linuxUid"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    if-eqz v1, :cond_4

    goto :goto_4

    :cond_4
    move-object v1, v2

    :goto_4
    const-string v3, "androidId"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    if-eqz v1, :cond_5

    goto :goto_5

    :cond_5
    move-object v1, v2

    :goto_5
    const-string v3, "advertisingId"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    if-eqz v1, :cond_6

    goto :goto_6

    :cond_6
    move-object v1, v2

    :goto_6
    const-string v3, "sn"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    if-eqz v1, :cond_7

    goto :goto_7

    :cond_7
    move-object v1, v2

    :goto_7
    const-string v3, "product"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    if-eqz v1, :cond_8

    goto :goto_8

    :cond_8
    move-object v1, v2

    :goto_8
    const-string v3, "manufacturer"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    if-eqz v1, :cond_9

    goto :goto_9

    :cond_9
    move-object v1, v2

    :goto_9
    const-string v3, "model"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    if-eqz v1, :cond_a

    goto :goto_a

    :cond_a
    move-object v1, v2

    :goto_a
    const-string v3, "lcd_density"

    invoke-virtual {v0, v3, v1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    if-eqz v1, :cond_b

    move-object v2, v1

    :cond_b
    const-string v1, "externalMsg"

    invoke-virtual {v0, v1, v2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "[DFData  appFirstInstallTime:"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",romCapacity:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",imei:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",linuxUid:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",androidId:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",advertisingId:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",sn:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",product:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",manufacturer:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",model:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",lcd_density:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ",externalMsg:"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    const-string v2, "]"

    invoke-static {v0, v1, v2}, Lvideo/like/rrg;->x(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method final u()Ljava/lang/String;
    .locals 3

    iget-object v0, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "DeviceId"

    if-nez v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "DFInfo get deviceId by advertisingId:"

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-static {v0, v2, v1}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    return-object v0

    :cond_0
    iget-object v0, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "DFInfo get deviceId by imei:"

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-static {v0, v2, v1}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    return-object v0

    :cond_1
    iget-object v0, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "DFInfo get deviceId by androidId:"

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-static {v0, v2, v1}, Lvideo/like/q9q;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    return-object v0

    :cond_2
    const-string v0, "get deviceId by randomUUID."

    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method final v(Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    return-void
.end method

.method public final y(Lsg/bigo/sdk/network/util/z;)Z
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return v0

    :cond_0
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_1

    return v0

    :cond_1
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    return v0

    :cond_2
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_3

    return v0

    :cond_3
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_4

    return v0

    :cond_4
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_5

    return v0

    :cond_5
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_6

    return v0

    :cond_6
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_7

    return v0

    :cond_7
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_8

    return v0

    :cond_8
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_9

    return v0

    :cond_9
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_a

    return v0

    :cond_a
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    iget-object v2, p1, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    invoke-static {v1, v2}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_b

    return v0

    :cond_b
    iget-object v1, p0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    iget-object p1, p1, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    invoke-static {v1, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_c

    return v0

    :cond_c
    const/4 p1, 0x1

    return p1
.end method

.method public final z(Ljava/util/LinkedList;)S
    .locals 19
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/LinkedList<",
            "Lsg/bigo/sdk/network/util/z;",
            ">;)S"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    invoke-virtual/range {p1 .. p1}, Ljava/util/AbstractCollection;->isEmpty()Z

    move-result v2

    const-string v3, "DFInfo"

    const/16 v4, 0x64

    if-eqz v2, :cond_0

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v5, "infos="

    invoke-direct {v2, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return v4

    :cond_0
    invoke-virtual/range {p1 .. p1}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lsg/bigo/sdk/network/util/z;

    if-nez v2, :cond_1

    const-string v1, "first=null"

    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    return v4

    :cond_1
    iget-object v5, v0, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    iget-object v6, v2, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    invoke-static {v5, v6}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v5

    if-eqz v5, :cond_2

    const/16 v5, 0xa

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    :goto_0
    iget-object v8, v0, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    iget-object v9, v2, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    invoke-static {v8, v9}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v8

    if-eqz v8, :cond_3

    const/4 v8, 0x5

    goto :goto_1

    :cond_3
    const/4 v8, 0x0

    :goto_1
    iget-object v9, v0, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    iget-object v10, v2, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-static {v9, v10}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v9

    if-eqz v9, :cond_4

    const/16 v9, 0xa

    goto :goto_2

    :cond_4
    const/4 v9, 0x0

    :goto_2
    iget-object v10, v0, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    iget-object v11, v2, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    invoke-static {v10, v11}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v10

    if-eqz v10, :cond_5

    const/16 v10, 0xa

    goto :goto_3

    :cond_5
    const/4 v10, 0x0

    :goto_3
    iget-object v11, v0, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    iget-object v12, v2, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-static {v11, v12}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v11

    if-eqz v11, :cond_6

    const/16 v11, 0xa

    goto :goto_4

    :cond_6
    const/4 v11, 0x0

    :goto_4
    iget-object v12, v0, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    iget-object v13, v2, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-static {v12, v13}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v12

    if-eqz v12, :cond_7

    const/16 v12, 0xa

    goto :goto_5

    :cond_7
    const/4 v12, 0x0

    :goto_5
    iget-object v13, v0, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    iget-object v14, v2, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    invoke-static {v13, v14}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v13

    if-eqz v13, :cond_8

    const/16 v13, 0xa

    goto :goto_6

    :cond_8
    const/4 v13, 0x0

    :goto_6
    iget-object v14, v0, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    iget-object v15, v2, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    invoke-static {v14, v15}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v14

    if-eqz v14, :cond_9

    const/16 v14, 0xa

    goto :goto_7

    :cond_9
    const/4 v14, 0x0

    :goto_7
    iget-object v15, v0, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    iget-object v6, v2, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    invoke-static {v15, v6}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v6

    if-eqz v6, :cond_a

    const/16 v6, 0xa

    goto :goto_8

    :cond_a
    const/4 v6, 0x0

    :goto_8
    iget-object v15, v0, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    iget-object v7, v2, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    invoke-static {v15, v7}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v7

    if-eqz v7, :cond_b

    const/16 v7, 0xa

    goto :goto_9

    :cond_b
    const/4 v7, 0x0

    :goto_9
    iget-object v15, v0, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    iget-object v4, v2, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    invoke-static {v15, v4}, Lsg/bigo/sdk/network/util/z;->d(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_c

    const/16 v4, 0xa

    goto :goto_a

    :cond_c
    const/4 v4, 0x0

    :goto_a
    iget-object v15, v0, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    invoke-static {v15, v0}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d

    const/16 v16, 0x0

    goto :goto_b

    :cond_d
    const/16 v16, 0xa

    :goto_b
    move-object/from16 v17, v3

    move/from16 v15, v16

    const/4 v0, 0x1

    :goto_c
    invoke-virtual/range {p1 .. p1}, Ljava/util/LinkedList;->size()I

    move-result v3

    if-ge v0, v3, :cond_1c

    invoke-virtual {v1, v0}, Ljava/util/LinkedList;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lsg/bigo/sdk/network/util/z;

    if-nez v3, :cond_e

    move/from16 v18, v0

    goto/16 :goto_19

    :cond_e
    if-eqz v5, :cond_f

    iget-object v1, v2, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    move/from16 v18, v0

    iget-object v0, v3, Lsg/bigo/sdk/network/util/z;->z:Ljava/lang/String;

    invoke-static {v1, v0}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_10

    const/4 v0, 0x1

    goto :goto_d

    :cond_f
    move/from16 v18, v0

    :cond_10
    const/4 v0, 0x0

    :goto_d
    add-int/2addr v5, v0

    if-eqz v8, :cond_11

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->y:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_11

    const/4 v0, 0x1

    goto :goto_e

    :cond_11
    const/4 v0, 0x0

    :goto_e
    add-int/2addr v8, v0

    if-eqz v9, :cond_12

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->x:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_12

    const/4 v0, 0x1

    goto :goto_f

    :cond_12
    const/4 v0, 0x0

    :goto_f
    add-int/2addr v9, v0

    if-eqz v10, :cond_13

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->w:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_13

    const/4 v0, 0x1

    goto :goto_10

    :cond_13
    const/4 v0, 0x0

    :goto_10
    add-int/2addr v10, v0

    if-eqz v11, :cond_14

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->v:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_14

    const/4 v0, 0x1

    goto :goto_11

    :cond_14
    const/4 v0, 0x0

    :goto_11
    add-int/2addr v11, v0

    if-eqz v12, :cond_15

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->u:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_15

    const/4 v0, 0x1

    goto :goto_12

    :cond_15
    const/4 v0, 0x0

    :goto_12
    add-int/2addr v12, v0

    if-eqz v13, :cond_16

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->a:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_16

    const/4 v0, 0x1

    goto :goto_13

    :cond_16
    const/4 v0, 0x0

    :goto_13
    add-int/2addr v13, v0

    if-eqz v14, :cond_17

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->b:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_17

    const/4 v0, 0x1

    goto :goto_14

    :cond_17
    const/4 v0, 0x0

    :goto_14
    add-int/2addr v14, v0

    if-eqz v6, :cond_18

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->c:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_18

    const/4 v0, 0x1

    goto :goto_15

    :cond_18
    const/4 v0, 0x0

    :goto_15
    add-int/2addr v6, v0

    if-eqz v7, :cond_19

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->d:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_19

    const/4 v0, 0x1

    goto :goto_16

    :cond_19
    const/4 v0, 0x0

    :goto_16
    add-int/2addr v7, v0

    if-eqz v4, :cond_1a

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->e:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1a

    const/4 v0, 0x1

    goto :goto_17

    :cond_1a
    const/4 v0, 0x0

    :goto_17
    add-int/2addr v4, v0

    if-eqz v15, :cond_1b

    iget-object v0, v2, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    iget-object v1, v3, Lsg/bigo/sdk/network/util/z;->f:Ljava/lang/String;

    invoke-static {v0, v1}, Lsg/bigo/sdk/network/util/z;->c(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1b

    const/4 v0, 0x1

    goto :goto_18

    :cond_1b
    const/4 v0, 0x0

    :goto_18
    add-int/2addr v15, v0

    :goto_19
    add-int/lit8 v0, v18, 0x1

    move-object/from16 v1, p1

    goto/16 :goto_c

    :cond_1c
    rsub-int/lit8 v0, v5, 0x64

    int-to-short v0, v0

    sub-int/2addr v0, v8

    int-to-short v0, v0

    sub-int/2addr v0, v9

    int-to-short v0, v0

    sub-int/2addr v0, v10

    int-to-short v0, v0

    sub-int/2addr v0, v11

    int-to-short v0, v0

    sub-int/2addr v0, v12

    int-to-short v0, v0

    sub-int/2addr v0, v13

    int-to-short v0, v0

    sub-int/2addr v0, v14

    int-to-short v0, v0

    sub-int/2addr v0, v6

    int-to-short v0, v0

    sub-int/2addr v0, v7

    int-to-short v0, v0

    sub-int/2addr v0, v4

    int-to-short v0, v0

    const/16 v1, 0x64

    if-ne v0, v1, :cond_1d

    const/4 v2, 0x0

    goto :goto_1a

    :cond_1d
    move v2, v15

    :goto_1a
    sub-int/2addr v0, v2

    int-to-short v0, v0

    if-eq v0, v1, :cond_2a

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, ", "

    if-eqz v5, :cond_1e

    const-string v3, "appFirstInstallTimeScore="

    invoke-static {v1, v3, v5, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_1e
    if-eqz v8, :cond_1f

    const-string v3, "romCapacityScore="

    invoke-static {v1, v3, v8, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_1f
    if-eqz v9, :cond_20

    const-string v3, "imeiScore="

    invoke-static {v1, v3, v9, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_20
    if-eqz v10, :cond_21

    const-string v3, "linuxUidScore="

    invoke-static {v1, v3, v10, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_21
    if-eqz v11, :cond_22

    const-string v3, "androidIdScore="

    invoke-static {v1, v3, v11, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_22
    if-eqz v12, :cond_23

    const-string v3, "advertisingIdScore="

    invoke-static {v1, v3, v12, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_23
    if-eqz v13, :cond_24

    const-string v3, "snScore="

    invoke-static {v1, v3, v13, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_24
    if-eqz v14, :cond_25

    const-string v3, "productScore="

    invoke-static {v1, v3, v14, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_25
    if-eqz v6, :cond_26

    const-string v3, "manufacturerScore="

    invoke-static {v1, v3, v6, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_26
    if-eqz v7, :cond_27

    const-string v3, "modelScore="

    invoke-static {v1, v3, v7, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_27
    if-eqz v4, :cond_28

    const-string v3, "lcd_densityScore="

    invoke-static {v1, v3, v4, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_28
    if-eqz v15, :cond_29

    const-string v3, "externalMsgScore="

    invoke-static {v1, v3, v15, v2}, Lvideo/like/er4;->z(Ljava/lang/StringBuilder;Ljava/lang/String;ILjava/lang/String;)V

    :cond_29
    const-string v2, "end"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "df score: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v3, " detail: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v2, v17

    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    :cond_2a
    if-lez v0, :cond_2b

    move v7, v0

    goto :goto_1b

    :cond_2b
    const/4 v7, 0x0

    :goto_1b
    return v7
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$10.smali\n~~~smali\n.class Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;
.super Lsg/bigo/protox/api/YYPushCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->p(Lvideo/like/l8l;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/protox/api/YYPushCallback<",
        "TE;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

.field final synthetic val$callback:Lvideo/like/l8l;


# direct methods
.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/l8l;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;->val$callback:Lvideo/like/l8l;

    invoke-direct {p0}, Lsg/bigo/protox/api/YYPushCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public createNewInstance()Lvideo/like/k5b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;->val$callback:Lvideo/like/l8l;

    invoke-virtual {v0}, Lvideo/like/u2l;->createNewInstance()Lvideo/like/k5b;

    move-result-object v0

    return-object v0
.end method

.method public onPush(Lvideo/like/k5b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;->val$callback:Lvideo/like/l8l;

    invoke-virtual {v0, p1}, Lvideo/like/l8l;->onPush(Lvideo/like/k5b;)V

    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$8.smali\n~~~smali\n.class Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;
.super Lsg/bigo/protox/api/YYRequestCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/protox/api/YYRequestCallback<",
        "TE;>;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

.field final synthetic val$callback:Lvideo/like/t4m;

.field final synthetic val$fakeSeqId:I

.field final synthetic val$request:Lvideo/like/k5b;


# direct methods
.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/t4m;Lvideo/like/k5b;I)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$callback:Lvideo/like/t4m;

    iput-object p3, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$request:Lvideo/like/k5b;

    iput p4, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$fakeSeqId:I

    invoke-direct {p0}, Lsg/bigo/protox/api/YYRequestCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public createNewInstance()Lvideo/like/k5b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TE;"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$callback:Lvideo/like/t4m;

    invoke-virtual {v0}, Lvideo/like/u2l;->createNewInstance()Lvideo/like/k5b;

    move-result-object v0

    return-object v0
.end method

.method public onError(I)V
    .locals 2

    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$request:Lvideo/like/k5b;

    invoke-interface {v0}, Lvideo/like/k5b;->uri()I

    move-result v0

    iget v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$fakeSeqId:I

    invoke-static {p1, v0, v1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->J(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V

    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$callback:Lvideo/like/t4m;

    invoke-virtual {p1}, Lvideo/like/t4m;->onTimeout()V

    return-void
.end method

.method public onResponse(Lvideo/like/k5b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TE;)V"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$request:Lvideo/like/k5b;

    invoke-interface {v1}, Lvideo/like/k5b;->uri()I

    move-result v1

    iget v2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$fakeSeqId:I

    invoke-static {v0, v1, v2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->I(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$callback:Lvideo/like/t4m;

    invoke-virtual {v0, p1}, Lvideo/like/t4m;->onResponse(Lvideo/like/k5b;)V

    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$9.smali\n~~~smali\n.class Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;
.super Lsg/bigo/protox/api/YYRequestCallback;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/protox/api/YYRequestCallback<",
        "Lvideo/like/k5b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

.field final synthetic val$callback:Lsg/bigo/protox/api/YYRequestCallback;

.field final synthetic val$fakeSeqId:I

.field final synthetic val$request:Lvideo/like/k5b;


# direct methods
.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lsg/bigo/protox/api/YYRequestCallback;Lvideo/like/k5b;I)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$callback:Lsg/bigo/protox/api/YYRequestCallback;

    iput-object p3, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$request:Lvideo/like/k5b;

    iput p4, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$fakeSeqId:I

    invoke-direct {p0}, Lsg/bigo/protox/api/YYRequestCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public createNewInstance()Lvideo/like/k5b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lvideo/like/k5b;"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$callback:Lsg/bigo/protox/api/YYRequestCallback;

    invoke-virtual {v0}, Lsg/bigo/protox/api/YYCallback;->createNewInstance()Lvideo/like/k5b;

    move-result-object v0

    return-object v0
.end method

.method public onError(I)V
    .locals 3

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$request:Lvideo/like/k5b;

    invoke-interface {v1}, Lvideo/like/k5b;->uri()I

    move-result v1

    iget v2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$fakeSeqId:I

    invoke-static {v0, v1, v2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->J(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$callback:Lsg/bigo/protox/api/YYRequestCallback;

    invoke-virtual {v0, p1}, Lsg/bigo/protox/api/YYRequestCallback;->onError(I)V

    return-void
.end method

.method public onResponse(Lvideo/like/k5b;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lvideo/like/k5b;",
            ")V"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$request:Lvideo/like/k5b;

    invoke-interface {v1}, Lvideo/like/k5b;->uri()I

    move-result v1

    iget v2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$fakeSeqId:I

    invoke-static {v0, v1, v2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->I(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$callback:Lsg/bigo/protox/api/YYRequestCallback;

    invoke-virtual {v0, p1}, Lsg/bigo/protox/api/YYRequestCallback;->onResponse(Lvideo/like/k5b;)V

    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$u.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/gsa;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/std;


# direct methods
.method constructor <init>(Lvideo/like/std;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;->z:Lvideo/like/std;

    return-void
.end method


# virtual methods
.method public final onStateChange(I)V
    .locals 1

    const/4 v0, 0x1

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;->z:Lvideo/like/std;

    iget-object p1, p1, Lvideo/like/std;->v:Lvideo/like/bl0;

    iget-object p1, p1, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    const/4 v0, 0x0

    check-cast p1, Lvideo/like/pl3;

    invoke-virtual {p1, v0}, Lvideo/like/pl3;->q(Z)V

    :cond_0
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$v.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;
.super Lsg/bigo/protox/TunnelConfig;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/std;


# direct methods
.method constructor <init>(Lvideo/like/std;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;->z:Lvideo/like/std;

    invoke-direct {p0}, Lsg/bigo/protox/TunnelConfig;-><init>()V

    return-void
.end method


# virtual methods
.method public final isSupportTunnelUri(I)Z
    .locals 0

    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;->z:Lvideo/like/std;

    iget-object p1, p1, Lvideo/like/std;->x:Lvideo/like/zdk;

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method public final isSupportUpCompressUri(I)Z
    .locals 0

    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;->z:Lvideo/like/std;

    iget-object p1, p1, Lvideo/like/std;->x:Lvideo/like/zdk;

    const/4 p1, 0x0

    return p1
.end method

.method public final judgeSupportTunnelWithLinkdVersion()Z
    .locals 1

    const/4 v0, 0x1

    return v0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/fda;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;->z(Lvideo/like/k2l$x$z;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lvideo/like/k2l$x$z;


# direct methods
.method constructor <init>(Lvideo/like/k2l$x$z;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;->z:Lvideo/like/k2l$x$z;

    return-void
.end method


# virtual methods
.method public final onResult(Landroid/os/Bundle;)V
    .locals 2

    const-string v0, "result_code"

    const/16 v1, 0xc

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->getInt(Ljava/lang/String;I)I

    move-result p1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;->z:Lvideo/like/k2l$x$z;

    if-nez p1, :cond_0

    invoke-interface {v0}, Lvideo/like/k2l$x$z;->onSuccess()V

    goto :goto_0

    :cond_0
    invoke-interface {v0, p1}, Lvideo/like/k2l$x$z;->onFail(I)V

    :goto_0
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$w.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/k2l$x;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;


# direct methods
.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    return-void
.end method


# virtual methods
.method public final z(Lvideo/like/k2l$x$z;)V
    .locals 5

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->E(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/b2l;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/b2l;->getCookie()[B

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->E(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/b2l;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/b2l;->getCookie()[B

    move-result-object v1

    array-length v1, v1

    if-gtz v1, :cond_1

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v1

    const-string v2, "ProtoXImpl"

    const-string v3, "request linkd ip but no cookie"

    invoke-virtual {v1, v2, v3}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/vnr;->z()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;

    move-result-object v1

    invoke-virtual {v1}, Lvideo/like/vnr;->v()Z

    move-result v1

    if-nez v1, :cond_1

    :cond_0
    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "request linkd ip but visitor unavailable, client:"

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;

    move-result-object v4

    invoke-virtual {v4}, Lvideo/like/vnr;->z()Z

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v4, ", server:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/vnr;->v()Z

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v0, 0x16

    invoke-interface {p1, v0}, Lvideo/like/k2l$x$z;->onFail(I)V

    return-void

    :cond_1
    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->G(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/cud;

    move-result-object v0

    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;

    invoke-direct {v1, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;-><init>(Lvideo/like/k2l$x$z;)V

    const-string p1, ""

    invoke-virtual {v0, p1, v1}, Lvideo/like/cud;->S(Ljava/lang/String;Lvideo/like/fda;)Z

    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/ue2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;->post(Ljava/lang/String;Ljava/lang/String;Lsg/bigo/protox/LinkdHttpDnsCallback;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lsg/bigo/protox/LinkdHttpDnsCallback;


# direct methods
.method constructor <init>(Lsg/bigo/protox/LinkdHttpDnsCallback;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z;->z:Lsg/bigo/protox/LinkdHttpDnsCallback;

    return-void
.end method


# virtual methods
.method public final onFailure(Lvideo/like/ge2;Ljava/io/IOException;)V
    .locals 0

    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z;->z:Lsg/bigo/protox/LinkdHttpDnsCallback;

    if-eqz p1, :cond_0

    const/4 p2, -0x1

    invoke-virtual {p1, p2}, Lsg/bigo/protox/LinkdHttpDnsCallback;->onHttpFail(I)V

    :cond_0
    return-void
.end method

.method public final onResponse(Lvideo/like/ge2;Lvideo/like/m8m;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p2}, Lvideo/like/m8m;->o()I

    move-result p1

    const/16 v0, 0xc8

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z;->z:Lsg/bigo/protox/LinkdHttpDnsCallback;

    if-eq p1, v0, :cond_1

    if-eqz v1, :cond_0

    invoke-virtual {p2}, Lvideo/like/m8m;->o()I

    move-result p1

    invoke-virtual {v1, p1}, Lsg/bigo/protox/LinkdHttpDnsCallback;->onHttpFail(I)V

    :cond_0
    return-void

    :cond_1
    if-eqz v1, :cond_3

    invoke-virtual {p2}, Lvideo/like/m8m;->x()Lvideo/like/q8m;

    move-result-object p1

    if-eqz p1, :cond_2

    invoke-virtual {p2}, Lvideo/like/m8m;->x()Lvideo/like/q8m;

    move-result-object p1

    invoke-virtual {p1}, Lvideo/like/q8m;->string()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_2
    const-string p1, ""

    :goto_0
    invoke-virtual {v1, p1}, Lsg/bigo/protox/LinkdHttpDnsCallback;->onHttpSuccess(Ljava/lang/String;)V

    :cond_3
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;
.super Lsg/bigo/protox/LinkdHttpDnsClient;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;


# direct methods
.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;

    invoke-direct {p0}, Lsg/bigo/protox/LinkdHttpDnsClient;-><init>()V

    return-void
.end method


# virtual methods
.method public final post(Ljava/lang/String;Ljava/lang/String;Lsg/bigo/protox/LinkdHttpDnsCallback;)V
    .locals 2
    .param p3    # Lsg/bigo/protox/LinkdHttpDnsCallback;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;

    iget-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    invoke-static {v1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;

    move-result-object v1

    check-cast v1, Lvideo/like/vip;

    invoke-virtual {v1}, Lvideo/like/vip;->x()Lvideo/like/b4a;

    move-result-object v1

    if-eqz v1, :cond_0

    iget-object v0, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;

    move-result-object v0

    check-cast v0, Lvideo/like/vip;

    invoke-virtual {v0}, Lvideo/like/vip;->x()Lvideo/like/b4a;

    move-result-object v0

    check-cast v0, Lvideo/like/z5a;

    invoke-virtual {v0}, Lvideo/like/z5a;->J()Lvideo/like/t2i;

    move-result-object v0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    sget-object v1, Lvideo/like/khg;->v:Lvideo/like/khg$z;

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    const-string v1, "application/json"

    invoke-static {v1}, Lvideo/like/khg$z;->y(Ljava/lang/String;)Lvideo/like/khg;

    move-result-object v1

    invoke-static {v1, p2}, Lvideo/like/q4m;->create(Lvideo/like/khg;Ljava/lang/String;)Lvideo/like/q4m;

    move-result-object p2

    new-instance v1, Lvideo/like/l4m$z;

    invoke-direct {v1}, Lvideo/like/l4m$z;-><init>()V

    invoke-virtual {v1, p1}, Lvideo/like/l4m$z;->e(Ljava/lang/String;)Lvideo/like/l4m$z;

    move-result-object p1

    invoke-virtual {p1, p2}, Lvideo/like/l4m$z;->b(Lvideo/like/q4m;)V

    invoke-virtual {p1}, Lvideo/like/l4m$z;->y()Lvideo/like/l4m;

    move-result-object p1

    invoke-virtual {v0, p1}, Lvideo/like/t2i;->z(Lvideo/like/l4m;)Lvideo/like/qjl;

    move-result-object p1

    new-instance p2, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z;

    invoke-direct {p2, p3}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z$z;-><init>(Lsg/bigo/protox/LinkdHttpDnsCallback;)V

    invoke-virtual {p1, p2}, Lvideo/like/qjl;->h(Lvideo/like/ue2;)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object p1

    const-string p2, "ProtoXImpl"

    const-string v0, "LinkdHttpDns post but http client is null"

    invoke-virtual {p1, p2, v0}, Lsg/bigo/titan/x;->e(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz p3, :cond_2

    const/4 p1, -0x2

    invoke-virtual {p3, p1}, Lsg/bigo/protox/LinkdHttpDnsCallback;->onHttpFail(I)V

    :cond_2
    :goto_1
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$x.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;
.super Lsg/bigo/protox/LinkdHttpDnsProvider;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

.field final synthetic y:Lvideo/like/std;

.field z:Lsg/bigo/protox/LinkdHttpDnsClient;


# direct methods
.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/std;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;

    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->y:Lvideo/like/std;

    invoke-direct {p0}, Lsg/bigo/protox/LinkdHttpDnsProvider;-><init>()V

    new-instance p1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;

    invoke-direct {p1, p0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;)V

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->z:Lsg/bigo/protox/LinkdHttpDnsClient;

    return-void
.end method


# virtual methods
.method public final getHttpClient()Lsg/bigo/protox/LinkdHttpDnsClient;
    .locals 1
    .annotation build Landroidx/annotation/Nullable;
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->z:Lsg/bigo/protox/LinkdHttpDnsClient;

    return-object v0
.end method

.method public final getHttpDnsSwitch()Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->y:Lvideo/like/std;

    iget-object v0, v0, Lvideo/like/std;->z:Lvideo/like/jjp;

    invoke-virtual {v0}, Lvideo/like/jjp;->x()Lvideo/like/rtd$x;

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final getHttpDnsUrl()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->y:Lvideo/like/std;

    iget-object v0, v0, Lvideo/like/std;->z:Lvideo/like/jjp;

    invoke-virtual {v0}, Lvideo/like/jjp;->x()Lvideo/like/rtd$x;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/rtd$x;->z()V

    const-string v0, "https://https-api.like.video/getas"

    goto :goto_0

    :cond_0
    const-string v0, ""

    :goto_0
    return-object v0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$y.smali\n~~~smali\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/wea;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic y:Lvideo/like/hjp;

.field final synthetic z:Lsg/bigo/titan/y;


# direct methods
.method constructor <init>(Lsg/bigo/titan/y;Lvideo/like/hjp;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;->z:Lsg/bigo/titan/y;

    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;->y:Lvideo/like/hjp;

    return-void
.end method


# virtual methods
.method public final d(I)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;->z:Lsg/bigo/titan/y;

    invoke-interface {v0, p1}, Lsg/bigo/titan/y;->d(I)V

    return-void
.end method

.method public final j()I
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;->y:Lvideo/like/hjp;

    check-cast v0, Lvideo/like/ijp;

    invoke-virtual {v0}, Lvideo/like/ijp;->D()I

    move-result v0

    return v0
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$z.smali\n~~~smali\n.class final synthetic Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1008
    name = null
.end annotation


# static fields
.field static final synthetic z:[I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lsg/bigo/titan/NetworkType;->values()[Lsg/bigo/titan/NetworkType;

    move-result-object v0

    array-length v0, v0

    new-array v0, v0, [I

    sput-object v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    :try_start_0
    sget-object v1, Lsg/bigo/titan/NetworkType;->N_NONE:Lsg/bigo/titan/NetworkType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x1

    aput v2, v0, v1
    :try_end_0
    .catch Ljava/lang/NoSuchFieldError; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :try_start_1
    sget-object v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    sget-object v1, Lsg/bigo/titan/NetworkType;->N_2G:Lsg/bigo/titan/NetworkType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x2

    aput v2, v0, v1
    :try_end_1
    .catch Ljava/lang/NoSuchFieldError; {:try_start_1 .. :try_end_1} :catch_1

    :catch_1
    :try_start_2
    sget-object v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    sget-object v1, Lsg/bigo/titan/NetworkType;->N_3G:Lsg/bigo/titan/NetworkType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x3

    aput v2, v0, v1
    :try_end_2
    .catch Ljava/lang/NoSuchFieldError; {:try_start_2 .. :try_end_2} :catch_2

    :catch_2
    :try_start_3
    sget-object v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    sget-object v1, Lsg/bigo/titan/NetworkType;->N_4G:Lsg/bigo/titan/NetworkType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x4

    aput v2, v0, v1
    :try_end_3
    .catch Ljava/lang/NoSuchFieldError; {:try_start_3 .. :try_end_3} :catch_3

    :catch_3
    :try_start_4
    sget-object v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    sget-object v1, Lsg/bigo/titan/NetworkType;->N_5G:Lsg/bigo/titan/NetworkType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x5

    aput v2, v0, v1
    :try_end_4
    .catch Ljava/lang/NoSuchFieldError; {:try_start_4 .. :try_end_4} :catch_4

    :catch_4
    :try_start_5
    sget-object v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    sget-object v1, Lsg/bigo/titan/NetworkType;->N_WIFI:Lsg/bigo/titan/NetworkType;

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    const/4 v2, 0x6

    aput v2, v0, v1
    :try_end_5
    .catch Ljava/lang/NoSuchFieldError; {:try_start_5 .. :try_end_5} :catch_5

    :catch_5
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl.smali\n~~~smali\n.class public Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;
.super Lsg/bigo/titan/y$y;

# interfaces
.implements Lvideo/like/qtd;


# static fields
.field private static h:Z

.field public static final synthetic i:I


# instance fields
.field a:Lvideo/like/k2l;

.field private final b:Lvideo/like/b2l;

.field private final c:Lvideo/like/vfa;

.field private final d:Lvideo/like/cud;

.field private final e:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;

.field private final f:Lvideo/like/p4n;

.field private final g:Ljava/util/concurrent/CopyOnWriteArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/CopyOnWriteArrayList<",
            "Lvideo/like/qtd$y;",
            ">;"
        }
    .end annotation
.end field

.field private final u:Lvideo/like/vnr;

.field private final v:Lj$/util/concurrent/ConcurrentHashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lj$/util/concurrent/ConcurrentHashMap<",
            "Lvideo/like/l8l;",
            "Lsg/bigo/protox/api/YYPushCallback;",
            ">;"
        }
    .end annotation
.end field

.field protected final w:Lsg/bigo/protox/YYProtoX;

.field protected final x:Lsg/bigo/protox/y;

.field private final y:Lvideo/like/di0;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end field

.field private final z:Lvideo/like/uip;
    .annotation build Landroidx/annotation/NonNull;
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 13

    const-string v0, "load "

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const-string v3, "zstd-jni"

    const-string v4, "protox_shared"

    filled-new-array {v3, v4}, [Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    sput-boolean v4, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z

    invoke-static {}, Lvideo/like/xdf;->z()Lvideo/like/wdf;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    :goto_0
    const-string v7, "ProtoXImpl"

    const/4 v8, 0x2

    if-ge v6, v8, :cond_2

    aget-object v8, v3, v6

    const-string v9, " fail"

    const-string v10, " success"

    if-eqz v4, :cond_1

    move-object v11, v4

    check-cast v11, Lvideo/like/ydf;

    invoke-virtual {v11, v8}, Lvideo/like/ydf;->z(Ljava/lang/String;)Z

    move-result v11

    const-string v12, "use loadLibraryDelegate load "

    if-eqz v11, :cond_0

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v9

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v9, v7, v8}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_0
    sput-boolean v5, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v10

    new-instance v11, Ljava/lang/StringBuilder;

    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v10, v7, v8}, Lsg/bigo/titan/x;->e(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    :try_start_0
    invoke-static {v8}, Lvideo/like/oe6;->z(Ljava/lang/String;)V

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v11

    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v12, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v11, v7, v10}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v10

    sput-boolean v5, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v11

    invoke-static {v0, v8, v9}, Lvideo/like/lag;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v11, v7, v8, v10}, Lsg/bigo/titan/x;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_1
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    :cond_2
    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v0

    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "load ProtoX so cost "

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    sub-long/2addr v4, v1

    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, "ms"

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v7, v1}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public constructor <init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V
    .locals 29
    .param p1    # Lvideo/like/uip;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/std;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p4    # Lvideo/like/ubn;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # Lsg/bigo/titan/y;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p6    # Lvideo/like/di0;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p7    # Lvideo/like/f27;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p8    # Lvideo/like/d3m;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p9    # Lvideo/like/hjp;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v15, p3

    move-object/from16 v3, p5

    move-object/from16 v4, p6

    move-object/from16 v7, p7

    invoke-direct/range {p0 .. p0}, Lsg/bigo/titan/y$y;-><init>()V

    new-instance v5, Lj$/util/concurrent/ConcurrentHashMap;

    invoke-direct {v5}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v5, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->v:Lj$/util/concurrent/ConcurrentHashMap;

    new-instance v5, Lvideo/like/p4n;

    invoke-direct {v5}, Lvideo/like/p4n;-><init>()V

    iput-object v5, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->f:Lvideo/like/p4n;

    new-instance v5, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v5}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v5, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;

    iput-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->z:Lvideo/like/uip;

    iput-object v4, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->y:Lvideo/like/di0;

    invoke-interface {v3, v0}, Lsg/bigo/titan/y;->P1(Lsg/bigo/titan/y$z;)V

    new-instance v5, Lvideo/like/y77;

    invoke-direct {v5}, Lvideo/like/y77;-><init>()V

    new-instance v6, Lvideo/like/n2l;

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v8

    invoke-direct {v6, v8}, Lvideo/like/n2l;-><init>(Lvideo/like/xjf;)V

    new-instance v8, Lvideo/like/r2l;

    move-object/from16 v9, p8

    invoke-direct {v8, v9}, Lvideo/like/r2l;-><init>(Lvideo/like/d3m;)V

    const/4 v9, 0x0

    invoke-static {v5, v6, v8, v9}, Lsg/bigo/protox/YYProtoX;->globalInitialize(Lsg/bigo/protox/ExchangeKeyHandlerProvider;Lsg/bigo/protox/Logger;Lsg/bigo/protox/StatManager;Z)V

    iget-object v5, v15, Lvideo/like/std;->v:Lvideo/like/bl0;

    if-nez v5, :cond_0

    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;

    move-result-object v5

    const-string v6, "ProtoXImpl"

    const-string v8, "appSDKHistoricalConfig is null"

    invoke-virtual {v5, v6, v8}, Lsg/bigo/titan/x;->w(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    iget-object v14, v15, Lvideo/like/std;->v:Lvideo/like/bl0;

    iget-object v13, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    iput-object v13, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->c:Lvideo/like/vfa;

    iget-short v5, v14, Lvideo/like/bl0;->y:S

    invoke-static {v5}, Lvideo/like/an0;->u(I)V

    iget-object v5, v14, Lvideo/like/bl0;->x:Ljava/lang/String;

    invoke-static {v5}, Lvideo/like/an0;->v(Ljava/lang/String;)V

    new-instance v12, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;

    move-object/from16 v5, p9

    invoke-direct {v12, v3, v5}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;-><init>(Lsg/bigo/titan/y;Lvideo/like/hjp;)V

    new-instance v6, Lvideo/like/a2l;

    iget-object v3, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    invoke-direct {v6, v4, v3}, Lvideo/like/a2l;-><init>(Lvideo/like/di0;Lvideo/like/vfa;)V

    new-instance v11, Lvideo/like/b2l;

    iget-object v3, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    iget-object v5, v14, Lvideo/like/bl0;->d:Lvideo/like/tea;

    invoke-direct {v11, v3, v5}, Lvideo/like/b2l;-><init>(Lvideo/like/vfa;Lvideo/like/tea;)V

    iput-object v11, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->b:Lvideo/like/b2l;

    new-instance v3, Lvideo/like/d2l;

    invoke-direct {v3, v2, v7, v12}, Lvideo/like/d2l;-><init>(Landroid/content/Context;Lvideo/like/f27;Lvideo/like/wea;)V

    new-instance v5, Lvideo/like/h2l;

    iget-object v8, v15, Lvideo/like/std;->z:Lvideo/like/jjp;

    invoke-direct {v5, v1, v8, v4}, Lvideo/like/h2l;-><init>(Lvideo/like/uip;Lvideo/like/rtd;Lvideo/like/di0;)V

    new-instance v10, Lvideo/like/p2l;

    iget-object v9, v15, Lvideo/like/std;->y:Lvideo/like/rd7;

    invoke-direct {v10, v9}, Lvideo/like/p2l;-><init>(Lvideo/like/rd7;)V

    new-instance v9, Lvideo/like/c2l;

    invoke-direct {v9, v2}, Lvideo/like/c2l;-><init>(Landroid/content/Context;)V

    move-object/from16 p5, v10

    new-instance v10, Lvideo/like/f2l;

    invoke-direct {v10, v1, v8, v4}, Lvideo/like/f2l;-><init>(Lvideo/like/uip;Lvideo/like/rtd;Lvideo/like/di0;)V

    new-instance v4, Lvideo/like/vnr;

    invoke-direct {v4, v2, v14}, Lvideo/like/vnr;-><init>(Landroid/content/Context;Lvideo/like/qd7;)V

    iput-object v4, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->u:Lvideo/like/vnr;

    new-instance v1, Lvideo/like/lhq;

    move-object/from16 p1, v4

    iget-object v4, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;

    invoke-direct {v1, v4}, Lvideo/like/lhq;-><init>(Lvideo/like/vfa;)V

    new-instance v4, Lvideo/like/n95;

    invoke-direct {v4, v2}, Lvideo/like/n95;-><init>(Landroid/content/Context;)V

    move-object/from16 p10, v13

    new-instance v13, Lvideo/like/m2l;

    invoke-direct {v13, v14}, Lvideo/like/m2l;-><init>(Lvideo/like/qd7;)V

    move-object/from16 v23, v12

    new-instance v12, Lvideo/like/s2l;

    invoke-direct {v12, v2, v7, v14}, Lvideo/like/s2l;-><init>(Landroid/content/Context;Lvideo/like/f27;Lvideo/like/qd7;)V

    invoke-virtual/range {p2 .. p2}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v16

    invoke-virtual/range {v16 .. v16}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v21

    const/16 v20, 0x0

    move-object/from16 v16, v6

    move-object/from16 v17, v12

    move-object/from16 v18, v11

    move-object/from16 v19, v3

    move-object/from16 v22, v9

    invoke-static/range {v16 .. v22}, Lsg/bigo/protox/YYProtoX;->newInstance(Lsg/bigo/protox/AppConfig;Lsg/bigo/protox/VersionConfig;Lsg/bigo/protox/AuthInfoProvider;Lsg/bigo/protox/EnvironmentInfoProvider;Lsg/bigo/protox/YYSeqParseDelegate;Ljava/lang/String;Lsg/bigo/protox/BackgroundScheduler;)Lsg/bigo/protox/YYProtoX;

    move-result-object v9

    iput-object v9, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    new-instance v3, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;

    invoke-direct {v3, v0, v15}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/std;)V

    invoke-virtual {v9, v3}, Lsg/bigo/protox/YYProtoX;->setLinkdHttpDnsProvider(Lsg/bigo/protox/LinkdHttpDnsProvider;)V

    const/4 v3, 0x0

    invoke-virtual {v9, v3}, Lsg/bigo/protox/YYProtoX;->onForegroundChanged(Z)V

    invoke-static/range {p2 .. p2}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v3

    move-object/from16 p6, v1

    const/4 v1, 0x1

    if-eq v3, v1, :cond_3

    const/4 v1, 0x2

    if-eq v3, v1, :cond_2

    const/4 v1, 0x3

    if-eq v3, v1, :cond_1

    sget-object v1, Lsg/bigo/protox/NetworkType;->N_WIFI:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :cond_1
    sget-object v1, Lsg/bigo/protox/NetworkType;->N_3G:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :cond_2
    sget-object v1, Lsg/bigo/protox/NetworkType;->N_2G:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :cond_3
    sget-object v1, Lsg/bigo/protox/NetworkType;->N_WIFI:Lsg/bigo/protox/NetworkType;

    :goto_0
    invoke-virtual {v9, v1}, Lsg/bigo/protox/YYProtoX;->onNetworkChanged(Lsg/bigo/protox/NetworkType;)V

    new-instance v3, Lsg/bigo/protox/y;

    invoke-direct {v3, v9}, Lsg/bigo/protox/y;-><init>(Lsg/bigo/protox/YYProtoX;)V

    iput-object v3, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    new-instance v1, Lvideo/like/k2l;

    invoke-direct {v1}, Lvideo/like/k2l;-><init>()V

    iput-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->a:Lvideo/like/k2l;

    new-instance v2, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;

    invoke-direct {v2, v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V

    invoke-virtual {v1, v2}, Lvideo/like/k2l;->u(Lvideo/like/k2l$x;)V

    new-instance v2, Lvideo/like/o2l;

    invoke-direct {v2}, Lvideo/like/o2l;-><init>()V

    move-object/from16 p8, v3

    invoke-virtual {v10}, Lvideo/like/f2l;->e()Lsg/bigo/protox/HardCodeLbsAddrProvider;

    move-result-object v3

    move-object/from16 p9, v4

    invoke-virtual {v1}, Lvideo/like/k2l;->v()Lsg/bigo/protox/LinkdIPRequest;

    move-result-object v4

    invoke-virtual {v9, v5, v3, v2, v4}, Lsg/bigo/protox/YYProtoX;->initLbs(Lsg/bigo/protox/LbsAddrProvider;Lsg/bigo/protox/HardCodeLbsAddrProvider;Lsg/bigo/protox/ProxyConfigProvider;Lsg/bigo/protox/LinkdIPRequest;)V

    new-instance v5, Lvideo/like/cud;

    new-instance v4, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/lbs/z;

    iget-object v3, v14, Lvideo/like/bl0;->d:Lvideo/like/tea;

    invoke-virtual {v10}, Lvideo/like/f2l;->f()Lvideo/like/hoa;

    move-result-object v16

    invoke-virtual {v1}, Lvideo/like/k2l;->w()Lvideo/like/bsa;

    move-result-object v17

    invoke-virtual {v8}, Lvideo/like/jjp;->v()Lvideo/like/rtd$v;

    move-result-object v1

    if-eqz p11, :cond_4

    new-instance v8, Lsg/bigo/titan/lbslinkd/protox/y;

    invoke-direct {v8, v0, v1}, Lsg/bigo/titan/lbslinkd/protox/y;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/rtd$v;)V

    move-object/from16 v19, p6

    move-object/from16 v18, v8

    goto :goto_1

    :cond_4
    move-object/from16 v19, p6

    move-object/from16 v18, v1

    :goto_1
    move-object v1, v4

    move-object v10, v2

    move-object/from16 v2, p2

    move-object/from16 v8, p8

    move-object/from16 v20, v3

    move-object v3, v9

    move-object/from16 v21, p1

    move-object v0, v4

    move-object v4, v8

    move-object/from16 v24, v5

    move-object v5, v6

    move-object/from16 v7, p7

    move-object v8, v12

    move-object v12, v9

    move-object v9, v11

    move-object/from16 p1, p5

    move-object/from16 p2, v10

    move-object/from16 v10, v20

    move-object/from16 v20, v11

    move-object/from16 v11, p1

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

    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/z;

    invoke-direct {v1, v0}, Lsg/bigo/titan/lbslinkd/protox/z;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V

    invoke-virtual {v4, v1}, Lsg/bigo/protox/YYProtoX;->setProxyProvider(Lsg/bigo/protox/ProxyProvider;)V

    :cond_5
    return-void
.end method

.method static synthetic D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;
    .locals 0

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->z:Lvideo/like/uip;

    return-object p0
.end method

.method static synthetic E(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/b2l;
    .locals 0

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->b:Lvideo/like/b2l;

    return-object p0
.end method

.method static synthetic F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;
    .locals 0

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->u:Lvideo/like/vnr;

    return-object p0
.end method

.method static synthetic G(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/cud;
    .locals 0

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;

    return-object p0
.end method

.method static synthetic H(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/di0;
    .locals 0

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->y:Lvideo/like/di0;

    return-object p0
.end method

.method static I(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V
    .locals 3

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lvideo/like/qtd$y;

    const/4 v1, 0x0

    const/4 v2, 0x2

    invoke-interface {v0, v2, p1, p2, v1}, Lvideo/like/qtd$y;->y(IIII)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method static J(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V
    .locals 2

    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lvideo/like/qtd$y;

    const/4 v1, 0x2

    invoke-interface {v0, v1, p1, p2}, Lvideo/like/qtd$y;->x(III)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method public static K()Z
    .locals 1

    sget-boolean v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z

    return v0
.end method

.method private M(Lvideo/like/ubn;)V
    .locals 4
    .param p1    # Lvideo/like/ubn;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    if-eqz p1, :cond_0

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    if-eqz v0, :cond_0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    check-cast p1, Lvideo/like/kjp;

    const/16 v3, 0x101

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x201

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x3

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x301

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x401

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x5

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x501

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x6

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x601

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v2, 0x7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/16 v3, 0x901

    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lsg/bigo/protox/YYProtoX;->onSettingsChanged(Ljava/util/HashMap;)V

    :cond_0
    return-void
.end method


# virtual methods
.method public final A(Lsg/bigo/titan/antiban/config/OverwallRequestClient$y;)Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0, p1}, Lsg/bigo/protox/y;->j(Lvideo/like/gsa;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final C(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;)Z
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(",
            "Lvideo/like/k5b;",
            "Lsg/bigo/protox/api/YYRequestCallback<",
            "TE;>;)Z"
        }
    .end annotation

    const/4 v0, 0x0

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v1, p1, p2, v0}, Lsg/bigo/protox/y;->p(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;Lsg/bigo/protox/api/SendParamsWrapper;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final L(ZB[B)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    invoke-virtual {v0, p1, p2, p3}, Lsg/bigo/protox/YYProtoX;->onRoomStateChanged(ZB[B)V

    return-void
.end method

.method public final a(Lvideo/like/ubn;)V
    .locals 0
    .param p1    # Lvideo/like/ubn;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    invoke-direct {p0, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->M(Lvideo/like/ubn;)V

    return-void
.end method

.method public final c()I
    .locals 1

    const/4 v0, 0x2

    return v0
.end method

.method public final d(ILsg/bigo/protox/api/YYPushCallback;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lvideo/like/k5b;",
            ">(I",
            "Lsg/bigo/protox/api/YYPushCallback<",
            "TE;>;)Z"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0, p1, p2}, Lsg/bigo/protox/y;->h(ILsg/bigo/protox/api/YYPushCallback;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final e(Lvideo/like/l8l;)Z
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

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->v:Lj$/util/concurrent/ConcurrentHashMap;

    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lsg/bigo/protox/api/YYPushCallback;

    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {p1}, Lvideo/like/u2l;->getResUri()I

    move-result p1

    invoke-virtual {v1, p1, v0}, Lsg/bigo/protox/y;->t(ILsg/bigo/protox/api/YYPushCallback;)V

    const/4 p1, 0x1

    return p1

    :cond_0
    const/4 p1, 0x0

    return p1
.end method

.method public final f(II)Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0, p1, p2}, Lsg/bigo/protox/y;->a(II)V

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
            "Lvideo/like/n1l;",
            ")Z"
        }
    .end annotation

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->f:Lvideo/like/p4n;

    invoke-virtual {v0}, Lvideo/like/p4n;->z()I

    move-result v0

    const/4 v1, 0x2

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz p3, :cond_4

    new-instance v4, Lsg/bigo/protox/api/SendParamsWrapper$y;

    invoke-direct {v4}, Lsg/bigo/protox/api/SendParamsWrapper$y;-><init>()V

    iget-boolean v5, p3, Lvideo/like/n1l;->a:Z

    invoke-virtual {v4, v5}, Lsg/bigo/protox/api/SendParamsWrapper$y;->w(Z)V

    sget v5, Lvideo/like/z1l;->z:I

    iget v5, p3, Lvideo/like/n1l;->z:I

    const/4 v6, 0x0

    if-eqz v5, :cond_3

    if-eq v5, v2, :cond_2

    const/4 v7, 0x3

    if-eq v5, v7, :cond_1

    const/4 v7, 0x5

    if-eq v5, v7, :cond_0

    goto :goto_0

    :cond_0
    const/4 v6, 0x4

    goto :goto_0

    :cond_1
    const/4 v6, 0x3

    goto :goto_0

    :cond_2
    const/4 v6, 0x2

    :cond_3
    :goto_0
    invoke-virtual {v4, v6}, Lsg/bigo/protox/api/SendParamsWrapper$y;->x(I)V

    iget v5, p3, Lvideo/like/n1l;->x:I

    invoke-virtual {v4, v5}, Lsg/bigo/protox/api/SendParamsWrapper$y;->v(I)V

    iget p3, p3, Lvideo/like/n1l;->y:I

    invoke-virtual {v4, p3}, Lsg/bigo/protox/api/SendParamsWrapper$y;->u(I)V

    invoke-virtual {v4}, Lsg/bigo/protox/api/SendParamsWrapper$y;->z()Lsg/bigo/protox/api/SendParamsWrapper;

    move-result-object p3

    goto :goto_1

    :cond_4
    move-object p3, v3

    :goto_1
    if-eqz p2, :cond_5

    new-instance v3, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;

    invoke-direct {v3, p0, p2, p1, v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/t4m;Lvideo/like/k5b;I)V

    :cond_5
    invoke-interface {p1}, Lvideo/like/k5b;->uri()I

    move-result p2

    iget-object v4, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;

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

    invoke-virtual {v0, p1}, Lsg/bigo/protox/YYProtoX;->onForegroundChanged(Z)V

    return-void
.end method

.method public final s0()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    invoke-virtual {v0}, Lsg/bigo/protox/YYProtoX;->getTitanStat()Lsg/bigo/protox/TitanStat;

    move-result-object v0

    return-object v0
.end method

.method public final t(Ljava/lang/String;Lcom/google/protobuf/GeneratedMessageLite;Lsg/bigo/protox/api/PBRequestCallback;)Z
    .locals 1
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

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0, p1, p2, p3}, Lsg/bigo/protox/y;->m(Ljava/lang/String;Lcom/google/protobuf/GeneratedMessageLite;Lsg/bigo/protox/api/PBRequestCallback;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final u(Lvideo/like/qtd$y;)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;

    invoke-virtual {v0, p1}, Lvideo/like/cud;->b0(Lvideo/like/qtd$y;)V

    return-void
.end method

.method public final v(Lvideo/like/gsa;)Z
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    invoke-virtual {v0, p1}, Lsg/bigo/protox/y;->x(Lvideo/like/gsa;)V

    const/4 p1, 0x1

    return p1
.end method

.method public final x(Lsg/bigo/titan/NetworkType;Z)V
    .locals 0

    iget-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->a:Lvideo/like/k2l;

    invoke-virtual {p2}, Lvideo/like/k2l;->w()Lvideo/like/bsa;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-interface {p2}, Lvideo/like/bsa;->clear()V

    :cond_0
    sget-object p2, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    packed-switch p1, :pswitch_data_0

    sget-object p1, Lsg/bigo/protox/NetworkType;->N_NONE:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :pswitch_0
    sget-object p1, Lsg/bigo/protox/NetworkType;->N_WIFI:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :pswitch_1
    sget-object p1, Lsg/bigo/protox/NetworkType;->N_5G:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :pswitch_2
    sget-object p1, Lsg/bigo/protox/NetworkType;->N_4G:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :pswitch_3
    sget-object p1, Lsg/bigo/protox/NetworkType;->N_3G:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :pswitch_4
    sget-object p1, Lsg/bigo/protox/NetworkType;->N_2G:Lsg/bigo/protox/NetworkType;

    goto :goto_0

    :pswitch_5
    sget-object p1, Lsg/bigo/protox/NetworkType;->N_NONE:Lsg/bigo/protox/NetworkType;

    :goto_0
    iget-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    invoke-virtual {p2, p1}, Lsg/bigo/protox/YYProtoX;->onNetworkChanged(Lsg/bigo/protox/NetworkType;)V

    return-void

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final y(Z)V
    .locals 1

    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    invoke-virtual {v0, p1}, Lsg/bigo/protox/YYProtoX;->onScreenStateChanged(Z)V

    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/video/like/g2l.smali\n~~~smali\n.class public final Lvideo/like/g2l;
.super Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;


# direct methods
.method public constructor <init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lsg/bigo/titan/ipc/y;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/d3m;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/hjp;IZ)V
    .locals 13
    .param p1    # Lvideo/like/uip;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p2    # Landroid/content/Context;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p3    # Lvideo/like/std;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p4    # Lsg/bigo/titan/ipc/y;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p5    # Lvideo/like/ubn;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p6    # Lsg/bigo/titan/y;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p7    # Lvideo/like/d3m;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p8    # Lvideo/like/di0;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p9    # Lvideo/like/f27;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param
    .param p10    # Lvideo/like/hjp;
        .annotation build Landroidx/annotation/NonNull;
        .end annotation
    .end param

    move-object v12, p0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    move-object/from16 v5, p6

    move-object/from16 v6, p8

    move-object/from16 v7, p9

    move-object/from16 v8, p7

    move-object/from16 v9, p10

    move/from16 v10, p11

    move/from16 v11, p12

    invoke-direct/range {v0 .. v11}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V

    const/4 v0, 0x3

    move/from16 v1, p11

    if-ne v1, v0, :cond_0

    invoke-static {}, Lsg/bigo/titan/ipc/protox/b;->u()Lsg/bigo/titan/ipc/protox/b;

    move-result-object v0

    iget-object v1, v12, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;

    iget-object v2, v12, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;

    move-object/from16 v3, p4

    move-object/from16 v4, p7

    invoke-virtual {v0, v3, v1, v2, v4}, Lsg/bigo/titan/ipc/protox/b;->g(Lsg/bigo/titan/ipc/y;Lvideo/like/h5b;Lsg/bigo/protox/YYProtoX;Lvideo/like/d3m;)V

    :cond_0
    return-void
.end method
\n~~~\n\n## CLASS smali_classes6/video/like/mnq.smali\n~~~smali\n.class public Lvideo/like/mnq;
.super Ljava/lang/Object;


# static fields
.field public static final synthetic u:I

.field private static v:Ljava/lang/String;

.field private static final w:Ljava/lang/Object;

.field private static x:Ljava/util/Properties;

.field private static final y:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field private static final z:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    sput-object v0, Lvideo/like/mnq;->z:Ljava/util/HashSet;

    new-instance v1, Ljava/util/HashSet;

    invoke-direct {v1}, Ljava/util/HashSet;-><init>()V

    sput-object v1, Lvideo/like/mnq;->y:Ljava/util/HashSet;

    const/4 v2, 0x1

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x4

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v2, 0x7

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v2, 0xb

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v2, 0x10

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x3

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x5

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v1, 0x6

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0x8

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0x9

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0xa

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0xc

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0xd

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0xe

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0xf

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0x11

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0x12

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/16 v1, 0x13

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    const/4 v0, 0x0

    sput-object v0, Lvideo/like/mnq;->x:Ljava/util/Properties;

    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    sput-object v0, Lvideo/like/mnq;->w:Ljava/lang/Object;

    new-instance v0, Ljava/text/SimpleDateFormat;

    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    const-string v2, "yyMMdd_HHmmss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v2, "HHmmss"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v2, "yy-MM-dd"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v2, "yy-MM-dd HH:mm"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v0, Ljava/text/SimpleDateFormat;

    const-string v2, "yyyy-MM-dd"

    invoke-direct {v0, v2, v1}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    const-string v0, ""

    sput-object v0, Lvideo/like/mnq;->v:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private static A()Ljava/util/Properties;
    .locals 6

    const-string v0, "failed to create BuildProperties"

    new-instance v1, Ljava/util/Properties;

    invoke-direct {v1}, Ljava/util/Properties;-><init>()V

    const/4 v2, 0x0

    :try_start_0
    new-instance v3, Ljava/io/File;

    invoke-static {}, Landroid/os/Environment;->getRootDirectory()Ljava/io/File;

    move-result-object v4

    const-string v5, "build.prop"

    invoke-direct {v3, v4, v5}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    new-instance v4, Ljava/io/FileInputStream;

    invoke-direct {v4, v3}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v1, v4}, Ljava/util/Properties;->load(Ljava/io/InputStream;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :goto_0
    :try_start_2
    invoke-virtual {v4}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catchall_0
    move-exception v2

    goto :goto_1

    :catchall_1
    move-exception v3

    move-object v4, v2

    move-object v2, v3

    :goto_1
    :try_start_3
    const-string v3, "mnq"

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz v4, :cond_0

    goto :goto_0

    :catch_0
    :cond_0
    :goto_2
    return-object v1

    :catchall_2
    move-exception v0

    if-eqz v4, :cond_1

    :try_start_4
    invoke-virtual {v4}, Ljava/io/FileInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    :catch_1
    :cond_1
    throw v0
.end method

.method private static B(Ljava/io/File;)Ljava/io/File;
    .locals 2

    new-instance v0, Ljava/io/File;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p0, ".bak"

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V

    return-object v0
.end method

.method public static C(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    :try_start_0
    const-string v1, "MD5"

    invoke-static {v1}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v1

    invoke-virtual {v1, p0}, Ljava/security/MessageDigest;->digest([B)[B

    move-result-object p0

    array-length v1, p0

    invoke-static {v1, p0}, Lvideo/like/mnq;->y(I[B)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p0

    const-string v1, "mnq"

    const-string v2, "md5"

    invoke-static {v1, v2, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_0
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static D(Ljava/net/InetAddress;Ljava/lang/String;)Ljava/net/InetAddress;
    .locals 4

    const-string v0, "nat64ToIpv6Address:  InetAddress "

    const/4 v1, 0x0

    if-nez p0, :cond_0

    return-object v1

    :cond_0
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "nat64ToIpv6Address:  ipv6Prefix "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " inetAddress "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "mnq"

    invoke-static {v3, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Ljava/net/InetAddress;->getHostAddress()Ljava/lang/String;

    move-result-object p0

    if-eqz p0, :cond_1

    invoke-static {p1, p0}, Lvideo/like/j90;->z(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :try_start_0
    invoke-static {p0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object p1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " ipv6 "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v3, p0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p1

    :catchall_0
    :cond_1
    return-object v1
.end method

.method public static E(Ljava/io/File;)[B
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    const-string v0, " failed"

    const-string v1, "read file "

    const-string v2, " failed, data\'s length is 0."

    const-string v3, "read "

    const-string v4, "mnq"

    invoke-static {p0}, Lvideo/like/mnq;->B(Ljava/io/File;)Ljava/io/File;

    move-result-object v5

    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v6

    if-eqz v6, :cond_0

    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    invoke-virtual {v5, p0}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v5

    const/4 v6, 0x0

    if-nez v5, :cond_1

    return-object v6

    :cond_1
    :try_start_0
    invoke-virtual {p0}, Ljava/io/File;->length()J

    move-result-wide v7

    long-to-int v5, v7

    if-eqz v5, :cond_3

    new-instance v7, Ljava/io/FileInputStream;

    invoke-direct {v7, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    new-array v6, v5, [B

    invoke-virtual {v7, v6}, Ljava/io/FileInputStream;->read([B)I

    move-result v8
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne v8, v5, :cond_2

    :try_start_2
    invoke-virtual {v7}, Ljava/io/FileInputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_0

    :catch_0
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    :goto_0
    return-object v6

    :cond_2
    move-object v6, v7

    goto :goto_1

    :catchall_0
    move-exception v0

    move-object v6, v7

    goto/16 :goto_5

    :catch_1
    move-exception v2

    move-object v6, v7

    goto :goto_4

    :catchall_1
    move-exception v0

    goto/16 :goto_5

    :catch_2
    move-exception v2

    goto :goto_4

    :cond_3
    :goto_1
    :try_start_3
    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    new-instance v5, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v5}, Ljava/io/ByteArrayOutputStream;-><init>()V

    new-instance v7, Ljava/io/FileInputStream;

    invoke-direct {v7, p0}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    const/16 v6, 0x400

    :try_start_4
    new-array v6, v6, [B

    :goto_2
    invoke-virtual {v7, v6}, Ljava/io/FileInputStream;->read([B)I

    move-result v8

    const/4 v9, -0x1

    if-eq v8, v9, :cond_4

    const/4 v9, 0x0

    invoke-virtual {v5, v6, v9, v8}, Ljava/io/ByteArrayOutputStream;->write([BII)V

    goto :goto_2

    :cond_4
    invoke-virtual {v5}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object v5

    array-length v6, v5

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    array-length v6, v5
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_1
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    if-eqz v6, :cond_5

    :try_start_5
    invoke-virtual {v7}, Ljava/io/FileInputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    goto :goto_3

    :catch_3
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    :goto_3
    return-object v5

    :cond_5
    :try_start_6
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v4, v5}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v5, Ljava/lang/Exception;

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v5, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw v5
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_0

    :goto_4
    :try_start_7
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v4, v3, v2}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    new-instance v3, Ljava/lang/Exception;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v3, v0, v2}, Ljava/lang/Exception;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :goto_5
    if-eqz v6, :cond_6

    :try_start_8
    invoke-virtual {v6}, Ljava/io/FileInputStream;->close()V
    :try_end_8
    .catch Ljava/io/IOException; {:try_start_8 .. :try_end_8} :catch_4

    goto :goto_6

    :catch_4
    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    :cond_6
    :goto_6
    throw v0
.end method

.method public static F(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, Landroid/content/Context;->sendBroadcast(Landroid/content/Intent;)V

    return-void
.end method

.method public static G(Ljava/lang/String;)V
    .locals 0

    sput-object p0, Lvideo/like/mnq;->v:Ljava/lang/String;

    return-void
.end method

.method public static H(Ljava/lang/String;)I
    .locals 5

    const/4 v0, 0x0

    :try_start_0
    invoke-static {p0}, Ljava/net/InetAddress;->getByName(Ljava/lang/String;)Ljava/net/InetAddress;

    move-result-object p0

    invoke-virtual {p0}, Ljava/net/InetAddress;->getAddress()[B

    move-result-object p0

    aget-byte v1, p0, v0

    invoke-static {v1}, Lvideo/like/mnq;->z(B)I

    move-result v1

    const/4 v2, 0x1

    aget-byte v2, p0, v2

    invoke-static {v2}, Lvideo/like/mnq;->z(B)I

    move-result v2

    const/4 v3, 0x2

    aget-byte v3, p0, v3

    invoke-static {v3}, Lvideo/like/mnq;->z(B)I

    move-result v3

    const/4 v4, 0x3

    aget-byte p0, p0, v4

    invoke-static {p0}, Lvideo/like/mnq;->z(B)I

    move-result p0
    :try_end_0
    .catch Ljava/net/UnknownHostException; {:try_start_0 .. :try_end_0} :catch_0

    shl-int/lit8 p0, p0, 0x18

    shl-int/lit8 v0, v3, 0x10

    or-int/2addr p0, v0

    shl-int/lit8 v0, v2, 0x8

    or-int/2addr p0, v0

    or-int/2addr p0, v1

    return p0

    :catch_0
    return v0
.end method

.method public static I(Ljava/io/File;[B)V
    .locals 7

    const-string v0, "delete locked file with exception failed: "

    const-string v1, "write file "

    const-string v2, "delete backup file failed: "

    invoke-static {p0}, Lvideo/like/mnq;->B(Ljava/io/File;)Ljava/io/File;

    move-result-object v3

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v4

    const-string v5, "mnq"

    if-eqz v4, :cond_1

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result v4

    if-nez v4, :cond_0

    invoke-virtual {p0, v3}, Ljava/io/File;->renameTo(Ljava/io/File;)Z

    move-result v4

    if-nez v4, :cond_1

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "rename locked file failed: "

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result v4

    if-nez v4, :cond_1

    new-instance v4, Ljava/lang/StringBuilder;

    const-string v6, "delete locked file failed: "

    invoke-direct {v4, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    :goto_0
    const/4 v4, 0x0

    :try_start_0
    new-instance v6, Ljava/io/FileOutputStream;

    invoke-direct {v6, p0}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :try_start_1
    invoke-virtual {v6, p1}, Ljava/io/FileOutputStream;->write([B)V

    invoke-virtual {v6}, Ljava/io/FileOutputStream;->getFD()Ljava/io/FileDescriptor;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/FileDescriptor;->sync()V

    invoke-virtual {v3}, Ljava/io/File;->exists()Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v3}, Ljava/io/File;->delete()Z

    move-result p1

    if-nez p1, :cond_2

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v5, p1}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    move-object v4, v6

    goto :goto_4

    :catch_0
    move-exception p1

    move-object v4, v6

    goto :goto_2

    :cond_2
    :goto_1
    :try_start_2
    invoke-virtual {v6}, Ljava/io/FileOutputStream;->close()V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_3

    :catchall_1
    move-exception p0

    goto :goto_4

    :catch_1
    move-exception p1

    :goto_2
    :try_start_3
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getPath()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " failed"

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v5, v1, p1}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result p1

    if-nez p1, :cond_3

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v5, p0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :cond_3
    if-eqz v4, :cond_4

    :try_start_4
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_2

    :catch_2
    :cond_4
    :goto_3
    return-void

    :goto_4
    if-eqz v4, :cond_5

    :try_start_5
    invoke-virtual {v4}, Ljava/io/FileOutputStream;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_3

    :catch_3
    :cond_5
    throw p0
.end method

.method public static a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    const/4 v0, 0x1

    if-ne p0, v0, :cond_1

    invoke-static {p2}, Lvideo/like/mnq;->q(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_0

    const-string p1, "Wifi"

    invoke-static {p1, p0}, Lvideo/like/sr4;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0

    :cond_1
    const-string p0, "Operator"

    invoke-static {p0, p1}, Lvideo/like/sr4;->w(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static b(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    invoke-static {p0}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v0

    invoke-static {p0}, Lvideo/like/mnq;->g(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p0}, Lvideo/like/mnq;->a(ILjava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;)S
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    const/4 v0, 0x2

    if-nez p0, :cond_0

    return v0

    :cond_0
    invoke-virtual {p0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object p0

    iget-object p0, p0, Landroid/content/res/Configuration;->locale:Ljava/util/Locale;

    invoke-virtual {p0}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto/16 :goto_0

    :cond_1
    sget-object v1, Ljava/util/Locale;->CHINESE:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v0, 0x1

    goto/16 :goto_0

    :cond_2
    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3

    goto/16 :goto_0

    :cond_3
    sget-object v1, Ljava/util/Locale;->GERMAN:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_4

    const/4 v0, 0x3

    goto/16 :goto_0

    :cond_4
    sget-object v1, Ljava/util/Locale;->FRENCH:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_5

    const/4 v0, 0x4

    goto/16 :goto_0

    :cond_5
    sget-object v1, Ljava/util/Locale;->JAPANESE:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_6

    const/4 v0, 0x5

    goto/16 :goto_0

    :cond_6
    const-string v1, "ru"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_7

    const/4 v0, 0x6

    goto/16 :goto_0

    :cond_7
    const-string v1, "es"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_8

    const/4 v0, 0x7

    goto/16 :goto_0

    :cond_8
    const-string v1, "pt"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_9

    const/16 v0, 0x8

    goto/16 :goto_0

    :cond_9
    sget-object v1, Ljava/util/Locale;->KOREAN:Ljava/util/Locale;

    invoke-virtual {v1}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_a

    const/16 v0, 0x9

    goto/16 :goto_0

    :cond_a
    const-string v1, "ar"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_b

    const/16 v0, 0xa

    goto/16 :goto_0

    :cond_b
    const-string v1, "af"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_c

    const/16 v0, 0xb

    goto/16 :goto_0

    :cond_c
    const-string v1, "sq"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_d

    const/16 v0, 0xc

    goto/16 :goto_0

    :cond_d
    const-string v1, "hy"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_e

    const/16 v0, 0xd

    goto/16 :goto_0

    :cond_e
    const-string v1, "eu"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_f

    const/16 v0, 0xe

    goto/16 :goto_0

    :cond_f
    const-string v1, "bn"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_10

    const/16 v0, 0xf

    goto/16 :goto_0

    :cond_10
    const-string v1, "bs"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_11

    const/16 v0, 0x10

    goto/16 :goto_0

    :cond_11
    const-string v1, "bg"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_12

    const/16 v0, 0x11

    goto/16 :goto_0

    :cond_12
    const-string v1, "ca"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_13

    const/16 v0, 0x12

    goto/16 :goto_0

    :cond_13
    const-string v1, "hr"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_14

    const/16 v0, 0x13

    goto/16 :goto_0

    :cond_14
    const-string v1, "cs"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_15

    const/16 v0, 0x14

    goto/16 :goto_0

    :cond_15
    const-string v1, "da"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_16

    const/16 v0, 0x15

    goto/16 :goto_0

    :cond_16
    const-string v1, "prs"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_17

    const/16 v0, 0x16

    goto/16 :goto_0

    :cond_17
    const-string v1, "nl"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_18

    const/16 v0, 0x17

    goto/16 :goto_0

    :cond_18
    const-string v1, "et"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_19

    const/16 v0, 0x18

    goto/16 :goto_0

    :cond_19
    const-string v1, "fil"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1a

    const/16 v0, 0x19

    goto/16 :goto_0

    :cond_1a
    const-string v1, "fi"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1b

    const/16 v0, 0x1a

    goto/16 :goto_0

    :cond_1b
    const-string v1, "gl"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1c

    const/16 v0, 0x1b

    goto/16 :goto_0

    :cond_1c
    const-string v1, "ka"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1d

    const/16 v0, 0x1c

    goto/16 :goto_0

    :cond_1d
    const-string v1, "el"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1e

    const/16 v0, 0x1d

    goto/16 :goto_0

    :cond_1e
    const-string v1, "gu"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1f

    const/16 v0, 0x1e

    goto/16 :goto_0

    :cond_1f
    const-string v1, "he"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_20

    const/16 v0, 0x1f

    goto/16 :goto_0

    :cond_20
    const-string v1, "hi"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_21

    const/16 v0, 0x20

    goto/16 :goto_0

    :cond_21
    const-string v1, "hu"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_22

    const/16 v0, 0x21

    goto/16 :goto_0

    :cond_22
    const-string v1, "is"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_23

    const/16 v0, 0x22

    goto/16 :goto_0

    :cond_23
    const-string v1, "id"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_24

    const/16 v0, 0x23

    goto/16 :goto_0

    :cond_24
    const-string v1, "zu"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_25

    const/16 v0, 0x24

    goto/16 :goto_0

    :cond_25
    const-string v1, "it"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_26

    const/16 v0, 0x25

    goto/16 :goto_0

    :cond_26
    const-string v1, "kn"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_27

    const/16 v0, 0x26

    goto/16 :goto_0

    :cond_27
    const-string v1, "kk"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_28

    const/16 v0, 0x27

    goto/16 :goto_0

    :cond_28
    const-string v1, "km"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_29

    const/16 v0, 0x28

    goto/16 :goto_0

    :cond_29
    const-string v1, "sw"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2a

    const/16 v0, 0x29

    goto/16 :goto_0

    :cond_2a
    const-string v1, "kow"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2b

    const/16 v0, 0x2a

    goto/16 :goto_0

    :cond_2b
    const-string v1, "lv"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2c

    const/16 v0, 0x2b

    goto/16 :goto_0

    :cond_2c
    const-string v1, "ln"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2d

    const/16 v0, 0x2c

    goto/16 :goto_0

    :cond_2d
    const-string v1, "lt"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2e

    const/16 v0, 0x2d

    goto/16 :goto_0

    :cond_2e
    const-string v1, "lb"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_2f

    const/16 v0, 0x2e

    goto/16 :goto_0

    :cond_2f
    const-string v1, "ms"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_30

    const/16 v0, 0x2f

    goto/16 :goto_0

    :cond_30
    const-string v1, "mr"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_31

    const/16 v0, 0x30

    goto/16 :goto_0

    :cond_31
    const-string v1, "ne"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_32

    const/16 v0, 0x31

    goto/16 :goto_0

    :cond_32
    const-string v1, "no"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_33

    const/16 v0, 0x32

    goto/16 :goto_0

    :cond_33
    const-string v1, "or"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_34

    const/16 v0, 0x33

    goto/16 :goto_0

    :cond_34
    const-string v1, "fa"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_35

    const/16 v0, 0x34

    goto/16 :goto_0

    :cond_35
    const-string v1, "pa"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_36

    const/16 v0, 0x36

    goto/16 :goto_0

    :cond_36
    const-string v1, "pi"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_37

    const/16 v0, 0x35

    goto/16 :goto_0

    :cond_37
    const-string v1, "ro"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_38

    const/16 v0, 0x37

    goto/16 :goto_0

    :cond_38
    const-string v1, "sr"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_39

    const/16 v0, 0x38

    goto :goto_0

    :cond_39
    const-string v1, "sk"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3a

    const/16 v0, 0x39

    goto :goto_0

    :cond_3a
    const-string v1, "sl"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3b

    const/16 v0, 0x3a

    goto :goto_0

    :cond_3b
    const-string v1, "sv"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3c

    const/16 v0, 0x3b

    goto :goto_0

    :cond_3c
    const-string v1, "ta"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3d

    const/16 v0, 0x3c

    goto :goto_0

    :cond_3d
    const-string v1, "te"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3e

    const/16 v0, 0x3d

    goto :goto_0

    :cond_3e
    const-string v1, "th"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_3f

    const/16 v0, 0x3e

    goto :goto_0

    :cond_3f
    const-string v1, "tr"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_40

    const/16 v0, 0x3f

    goto :goto_0

    :cond_40
    const-string v1, "uk"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_41

    const/16 v0, 0x40

    goto :goto_0

    :cond_41
    const-string v1, "vi"

    invoke-virtual {p0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_42

    const/16 v0, 0x41

    :cond_42
    :goto_0
    return v0
.end method

.method public static d([B)I
    .locals 2

    const/4 v0, 0x0

    aget-byte v0, p0, v0

    and-int/lit16 v0, v0, 0xff

    const/4 v1, 0x1

    aget-byte v1, p0, v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x8

    or-int/2addr v0, v1

    const/4 v1, 0x2

    aget-byte v1, p0, v1

    and-int/lit16 v1, v1, 0xff

    shl-int/lit8 v1, v1, 0x10

    or-int/2addr v0, v1

    const/4 v1, 0x3

    aget-byte p0, p0, v1

    and-int/lit16 p0, p0, 0xff

    shl-int/lit8 p0, p0, 0x18

    or-int/2addr p0, v0

    return p0
.end method

.method public static e(I)Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    and-int/lit16 v1, p0, 0xff

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, "."

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    ushr-int/lit8 v2, p0, 0x8

    and-int/lit16 v2, v2, 0xff

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    ushr-int/lit8 v2, p0, 0x10

    and-int/lit16 v2, v2, 0xff

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    ushr-int/lit8 p0, p0, 0x18

    and-int/lit16 p0, p0, 0xff

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method public static f()Ljava/lang/String;
    .locals 1

    invoke-static {}, Lvideo/like/ci0;->d()Lvideo/like/ci0;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/ci0;->b()Lvideo/like/rpa;

    move-result-object v0

    if-eqz v0, :cond_0

    invoke-interface {v0}, Lvideo/like/rpa;->z()Ljava/lang/String;

    move-result-object v0

    goto :goto_0

    :cond_0
    const-string v0, ""

    :goto_0
    return-object v0
.end method

.method public static g(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    :try_start_0
    const-string v0, "phone"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/telephony/TelephonyManager;

    invoke-virtual {p0}, Landroid/telephony/TelephonyManager;->getNetworkOperator()Ljava/lang/String;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const-string p0, ""

    :goto_0
    return-object p0
.end method

.method public static h(Ljava/lang/String;)I
    .locals 2

    invoke-static {p0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    return v1

    :cond_0
    const-string v0, "46000"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "46002"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "46007"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_2

    :cond_1
    const-string v0, "46001"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_5

    const-string v0, "46006"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    const-string v0, "46003"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "46005"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "46011"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    const-string v0, "46099"

    invoke-virtual {p0, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    goto :goto_0

    :cond_3
    return v1

    :cond_4
    :goto_0
    const/4 p0, 0x3

    return p0

    :cond_5
    :goto_1
    const/4 p0, 0x2

    return p0

    :cond_6
    :goto_2
    const/4 p0, 0x1

    return p0
.end method

.method public static i(Landroid/content/Context;)I
    .locals 3

    const-string v0, "connectivity"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    const/4 v0, 0x5

    if-nez p0, :cond_0

    return v0

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object p0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/4 p0, 0x0

    :goto_0
    if-eqz p0, :cond_3

    invoke-virtual {p0}, Landroid/net/NetworkInfo;->getType()I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    if-nez v1, :cond_3

    invoke-virtual {p0}, Landroid/net/NetworkInfo;->getSubtype()I

    move-result p0

    sget-object v1, Lvideo/like/mnq;->y:Ljava/util/HashSet;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    const/4 v0, 0x2

    goto :goto_1

    :cond_2
    sget-object v1, Lvideo/like/mnq;->z:Ljava/util/HashSet;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result p0

    if-eqz p0, :cond_3

    const/4 v0, 0x3

    :cond_3
    :goto_1
    return v0
.end method

.method public static j(Ljava/util/ArrayList;)Ljava/net/InetAddress;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/ArrayList<",
            "Ljava/net/InetAddress;",
            ">;)",
            "Ljava/net/InetAddress;"
        }
    .end annotation

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/net/InetAddress;

    return-object p0

    :cond_1
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/net/InetAddress;

    return-object p0

    :cond_2
    new-instance v0, Ljava/util/Random;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/util/Random;-><init>(J)V

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->remove(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/net/InetAddress;

    return-object p0

    :cond_3
    :goto_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static k(Landroid/content/Context;)I
    .locals 2

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/16 v1, 0x4000

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    iget p0, p0, Landroid/content/pm/PackageInfo;->versionCode:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return p0

    :catch_0
    const/4 p0, 0x0

    return p0
.end method

.method public static final l(Ljava/util/ArrayList;)Ljava/lang/Object;
    .locals 3

    if-eqz p0, :cond_0

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_0

    new-instance v0, Ljava/util/Random;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/util/Random;-><init>(J)V

    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    invoke-interface {p0, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static final m([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">([TT;)TT;"
        }
    .end annotation

    array-length v0, p0

    if-lez v0, :cond_0

    new-instance v0, Ljava/util/Random;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/util/Random;-><init>(J)V

    array-length v1, p0

    invoke-virtual {v0, v1}, Ljava/util/Random;->nextInt(I)I

    move-result v0

    aget-object p0, p0, v0

    return-object p0

    :cond_0
    const/4 p0, 0x0

    return-object p0
.end method

.method public static n([Ljava/util/List;IZ)Ljava/util/ArrayList;
    .locals 11

    if-eqz p0, :cond_6

    array-length v0, p0

    if-eqz v0, :cond_6

    if-gtz p1, :cond_0

    goto/16 :goto_5

    :cond_0
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    array-length v1, p0

    const/4 v2, 0x0

    move v4, p1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v1, :cond_4

    aget-object v5, p0, v3

    new-instance v6, Ljava/util/LinkedList;

    invoke-direct {v6}, Ljava/util/LinkedList;-><init>()V

    if-eqz v5, :cond_2

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-nez v7, :cond_2

    if-gtz v4, :cond_1

    goto :goto_2

    :cond_1
    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v7

    invoke-static {v7, v4}, Ljava/lang/Math;->min(II)I

    move-result v4

    new-instance v7, Ljava/util/Random;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v8

    invoke-direct {v7, v8, v9}, Ljava/util/Random;-><init>(J)V

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v8

    invoke-virtual {v7, v8}, Ljava/util/Random;->nextInt(I)I

    move-result v7

    const/4 v8, 0x0

    :goto_1
    if-ge v8, v4, :cond_2

    add-int v9, v7, v8

    invoke-interface {v5}, Ljava/util/List;->size()I

    move-result v10

    rem-int/2addr v9, v10

    invoke-interface {v5, v9}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v9

    invoke-virtual {v6, v9}, Ljava/util/LinkedList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    invoke-interface {v0, v6}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {v0}, Ljava/util/HashSet;->size()I

    move-result v4

    sub-int v4, p1, v4

    if-gtz v4, :cond_3

    goto :goto_3

    :cond_3
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :cond_4
    :goto_3
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    if-eqz p2, :cond_5

    if-lez v4, :cond_5

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p2

    if-lez p2, :cond_5

    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result p2

    :goto_4
    invoke-virtual {p0}, Ljava/util/ArrayList;->size()I

    move-result v0

    if-ge v0, p1, :cond_5

    invoke-virtual {p0, v2}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v2, v2, 0x1

    rem-int/2addr v2, p2

    goto :goto_4

    :cond_5
    return-object p0

    :cond_6
    :goto_5
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    return-object p0
.end method

.method public static o(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    const-string v0, "getprop "

    sget-object v1, Lvideo/like/mnq;->x:Ljava/util/Properties;

    if-nez v1, :cond_1

    sget-object v1, Lvideo/like/mnq;->w:Ljava/lang/Object;

    monitor-enter v1

    :try_start_0
    sget-object v2, Lvideo/like/mnq;->x:Ljava/util/Properties;

    if-nez v2, :cond_0

    invoke-static {}, Lvideo/like/mnq;->A()Ljava/util/Properties;

    move-result-object v2

    sput-object v2, Lvideo/like/mnq;->x:Ljava/util/Properties;

    goto :goto_0

    :catchall_0
    move-exception p0

    goto :goto_1

    :cond_0
    :goto_0
    monitor-exit v1

    goto :goto_2

    :goto_1
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_2
    sget-object v1, Lvideo/like/mnq;->x:Ljava/util/Properties;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    const-string v3, ""

    invoke-virtual {v1, p0, v3}, Ljava/util/Properties;->getProperty(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    goto :goto_3

    :cond_2
    move-object v1, v2

    :goto_3
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_3

    return-object v1

    :cond_3
    :try_start_1
    invoke-static {p0}, Lsg/bigo/svcapi/util/SystemProperty;->z(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1
    :try_end_1
    .catch Lsg/bigo/svcapi/util/SystemProperty$NoSuchPropertyException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :catch_0
    nop

    move-object v1, v2

    :goto_4
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v3

    if-nez v3, :cond_4

    return-object v1

    :cond_4
    const-string v1, "Exception while closing InputStream"

    const-string v3, "mnq"

    :try_start_2
    invoke-static {}, Ljava/lang/Runtime;->getRuntime()Ljava/lang/Runtime;

    move-result-object v4

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v4, p0}, Ljava/lang/Runtime;->exec(Ljava/lang/String;)Ljava/lang/Process;

    move-result-object p0

    new-instance v0, Ljava/io/BufferedReader;

    new-instance v4, Ljava/io/InputStreamReader;

    invoke-virtual {p0}, Ljava/lang/Process;->getInputStream()Ljava/io/InputStream;

    move-result-object p0

    invoke-direct {v4, p0}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V

    const/16 p0, 0x400

    invoke-direct {v0, v4, p0}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;I)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    :try_start_3
    invoke-virtual {v0}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_2
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :try_start_4
    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_1

    goto :goto_5

    :catch_1
    move-exception v0

    invoke-static {v3, v1, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :goto_5
    move-object v2, p0

    goto :goto_9

    :catchall_1
    move-exception p0

    move-object v2, v0

    goto :goto_6

    :catch_2
    nop

    goto :goto_8

    :catchall_2
    move-exception p0

    goto :goto_6

    :catch_3
    nop

    move-object v0, v2

    goto :goto_8

    :goto_6
    if-eqz v2, :cond_5

    :try_start_5
    invoke-virtual {v2}, Ljava/io/BufferedReader;->close()V
    :try_end_5
    .catch Ljava/io/IOException; {:try_start_5 .. :try_end_5} :catch_4

    goto :goto_7

    :catch_4
    move-exception v0

    invoke-static {v3, v1, v0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_5
    :goto_7
    throw p0

    :goto_8
    if-eqz v0, :cond_6

    :try_start_6
    invoke-virtual {v0}, Ljava/io/BufferedReader;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_5

    goto :goto_9

    :catch_5
    move-exception p0

    invoke-static {v3, v1, p0}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_6
    :goto_9
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p0

    if-nez p0, :cond_7

    return-object v2

    :cond_7
    const-string p0, ""

    return-object p0
.end method

.method public static p(Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    const/4 v0, 0x1

    const/4 v1, 0x0

    const/4 v2, 0x2

    const/4 v3, 0x0

    :try_start_0
    const-string v4, "android.os.SystemProperties"

    invoke-static {v4}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v4

    const-string v5, "get"

    new-array v6, v2, [Ljava/lang/Class;

    const-class v7, Ljava/lang/String;

    aput-object v7, v6, v1

    aput-object v7, v6, v0

    invoke-virtual {v4, v5, v6}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    new-array v2, v2, [Ljava/lang/Object;

    aput-object p0, v2, v1

    const-string v1, ""

    aput-object v1, v2, v0

    invoke-virtual {v5, v4, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    move-object v0, v3

    :goto_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-static {p0}, Lvideo/like/mnq;->o(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :cond_0
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p0

    if-eqz p0, :cond_1

    goto :goto_1

    :cond_1
    move-object v3, v0

    :goto_1
    return-object v3
.end method

.method public static q(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    invoke-static {p0}, Lvideo/like/mnq;->i(Landroid/content/Context;)I

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-ne v0, v1, :cond_0

    :try_start_0
    const-string v0, "wifi"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/wifi/WifiManager;

    invoke-virtual {p0}, Landroid/net/wifi/WifiManager;->getConnectionInfo()Landroid/net/wifi/WifiInfo;

    move-result-object p0

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Landroid/net/wifi/WifiInfo;->getSSID()Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    :cond_0
    return-object v2
.end method

.method public static r(Ljava/util/ArrayList;)[I
    .locals 3

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    :cond_0
    invoke-interface {p0}, Ljava/util/Collection;->size()I

    move-result v0

    new-array v0, v0, [I

    invoke-interface {p0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object p0

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    aput v2, v0, v1

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-object v0
.end method

.method public static s(Landroid/content/Context;)Z
    .locals 5

    const-string v0, "connectivity"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    :try_start_0
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    move-result-object v1

    if-eqz v1, :cond_2

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_2

    aget-object v4, v1, v3

    invoke-virtual {p0, v4}, Landroid/net/ConnectivityManager;->getNetworkInfo(Landroid/net/Network;)Landroid/net/NetworkInfo;

    move-result-object v4

    if-eqz v4, :cond_1

    invoke-virtual {v4}, Landroid/net/NetworkInfo;->isConnectedOrConnecting()Z

    move-result v4
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-eqz v4, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v3, v3, 0x1

    goto :goto_0

    :catch_0
    :cond_2
    :goto_1
    return v0
.end method

.method public static t(Landroid/content/Context;)Z
    .locals 4

    const-string v0, "connectivity"

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    const/4 v0, 0x0

    if-nez p0, :cond_0

    return v0

    :cond_0
    const/4 v1, 0x0

    :try_start_0
    invoke-virtual {p0, v0}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    nop

    move-object v2, v1

    :goto_0
    const/4 v3, 0x1

    if-eqz v2, :cond_1

    invoke-virtual {v2}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v2

    if-eqz v2, :cond_1

    return v3

    :cond_1
    :try_start_1
    invoke-virtual {p0, v3}, Landroid/net/ConnectivityManager;->getNetworkInfo(I)Landroid/net/NetworkInfo;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    nop

    move-object v2, v1

    :goto_1
    if-eqz v2, :cond_2

    invoke-virtual {v2}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result v2

    if-eqz v2, :cond_2

    return v3

    :cond_2
    :try_start_2
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object v1
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    goto :goto_2

    :catch_2
    nop

    :goto_2
    if-eqz v1, :cond_3

    invoke-virtual {v1}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result p0

    if-eqz p0, :cond_3

    return v3

    :cond_3
    return v0
.end method

.method public static u(Landroid/content/Context;)J
    .locals 2

    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    const/4 v1, 0x0

    invoke-virtual {v0, p0, v1}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p0

    iget-wide v0, p0, Landroid/content/pm/PackageInfo;->firstInstallTime:J
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-wide v0

    :catch_0
    const-wide/16 v0, 0x0

    return-wide v0
.end method

.method public static v(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 8

    const/4 v0, 0x0

    :try_start_0
    invoke-static {}, Landroid/os/Environment;->getExternalStorageState()Ljava/lang/String;

    move-result-object v1

    const-string v2, "mounted"

    invoke-virtual {v1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_0

    return-object v0

    :cond_0
    new-instance v1, Ljava/io/File;

    invoke-virtual {p0, v0}, Landroid/content/Context;->getExternalFilesDir(Ljava/lang/String;)Ljava/io/File;

    move-result-object p0

    const-string v2, "dmsg.bin"

    invoke-direct {v1, p0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result p0

    const/4 v2, 0x0

    if-eqz p0, :cond_3

    invoke-virtual {v1}, Ljava/io/File;->isFile()Z

    move-result p0

    if-eqz p0, :cond_3

    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long p0, v3, v5

    if-lez p0, :cond_3

    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_c

    const-wide/16 v5, 0x40

    cmp-long p0, v3, v5

    if-gez p0, :cond_3

    :try_start_1
    new-instance p0, Ljava/io/FileInputStream;

    invoke-direct {p0, v1}, Ljava/io/FileInputStream;-><init>(Ljava/io/File;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_2
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    invoke-virtual {v1}, Ljava/io/File;->length()J

    move-result-wide v3

    long-to-int v4, v3

    new-array v3, v4, [B

    invoke-virtual {p0, v3}, Ljava/io/FileInputStream;->read([B)I

    move-result v4

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v4, :cond_1

    aget-byte v6, v3, v5

    mul-int/lit8 v7, v5, 0x19

    add-int/2addr v7, v5

    rem-int/lit16 v7, v7, 0x100

    xor-int/2addr v6, v7

    int-to-byte v6, v6

    aput-byte v6, v3, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    nop

    goto :goto_2

    :cond_1
    new-instance v4, Ljava/lang/String;

    invoke-direct {v4, v3}, Ljava/lang/String;-><init>([B)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    invoke-virtual {p0}, Ljava/io/FileInputStream;->close()V
    :try_end_3
    .catch Ljava/io/IOException; {:try_start_3 .. :try_end_3} :catch_5
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1

    goto :goto_3

    :catch_1
    move-object v0, v4

    goto/16 :goto_9

    :catchall_1
    move-exception p1

    move-object p0, v0

    goto :goto_1

    :catch_2
    nop

    move-object p0, v0

    goto :goto_2

    :goto_1
    if-eqz p0, :cond_2

    :try_start_4
    invoke-virtual {p0}, Ljava/io/FileInputStream;->close()V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_3
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_c

    :catch_3
    :cond_2
    :try_start_5
    throw p1
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_c

    :goto_2
    if-eqz p0, :cond_3

    :try_start_6
    invoke-virtual {p0}, Ljava/io/FileInputStream;->close()V
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_4
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_c

    :catch_4
    :cond_3
    move-object v4, v0

    :catch_5
    :goto_3
    :try_start_7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p0

    if-nez p0, :cond_8

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    if-lez p0, :cond_8

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p0

    const/16 v3, 0x40

    if-ge p0, v3, :cond_8

    invoke-static {v4, p1}, Landroid/text/TextUtils;->equals(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Z

    move-result p0
    :try_end_7
    .catch Ljava/lang/Exception; {:try_start_7 .. :try_end_7} :catch_1

    if-nez p0, :cond_8

    :try_start_8
    new-instance p0, Ljava/io/FileOutputStream;

    invoke-direct {p0, v1}, Ljava/io/FileOutputStream;-><init>(Ljava/io/File;)V
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    :try_start_9
    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object p1

    :goto_4
    array-length v0, p1

    if-ge v2, v0, :cond_4

    aget-byte v0, p1, v2

    mul-int/lit8 v1, v2, 0x19

    add-int/2addr v1, v2

    rem-int/lit16 v1, v1, 0x100

    xor-int/2addr v0, v1

    int-to-byte v0, v0

    aput-byte v0, p1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :catchall_2
    move-exception p1

    move-object v0, p0

    goto :goto_5

    :catch_6
    nop

    move-object v0, p0

    goto :goto_7

    :cond_4
    invoke-virtual {p0, p1}, Ljava/io/FileOutputStream;->write([B)V
    :try_end_9
    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_6
    .catchall {:try_start_9 .. :try_end_9} :catchall_2

    :try_start_a
    invoke-virtual {p0}, Ljava/io/OutputStream;->flush()V
    :try_end_a
    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_7
    .catch Ljava/lang/Exception; {:try_start_a .. :try_end_a} :catch_1

    :catch_7
    :try_start_b
    invoke-virtual {p0}, Ljava/io/FileOutputStream;->close()V
    :try_end_b
    .catch Ljava/io/IOException; {:try_start_b .. :try_end_b} :catch_d
    .catch Ljava/lang/Exception; {:try_start_b .. :try_end_b} :catch_1

    goto :goto_a

    :catchall_3
    move-exception p1

    goto :goto_5

    :catch_8
    nop

    goto :goto_7

    :goto_5
    if-eqz v0, :cond_5

    :try_start_c
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_c
    .catch Ljava/io/IOException; {:try_start_c .. :try_end_c} :catch_9
    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1

    goto :goto_6

    :catch_9
    nop

    :cond_5
    :goto_6
    if-eqz v0, :cond_6

    :try_start_d
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_d
    .catch Ljava/io/IOException; {:try_start_d .. :try_end_d} :catch_a
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_1

    :catch_a
    :cond_6
    :try_start_e
    throw p1
    :try_end_e
    .catch Ljava/lang/Exception; {:try_start_e .. :try_end_e} :catch_1

    :goto_7
    if-eqz v0, :cond_7

    :try_start_f
    invoke-virtual {v0}, Ljava/io/OutputStream;->flush()V
    :try_end_f
    .catch Ljava/io/IOException; {:try_start_f .. :try_end_f} :catch_b
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_1

    goto :goto_8

    :catch_b
    nop

    :cond_7
    :goto_8
    if-eqz v0, :cond_8

    :try_start_10
    invoke-virtual {v0}, Ljava/io/FileOutputStream;->close()V
    :try_end_10
    .catch Ljava/io/IOException; {:try_start_10 .. :try_end_10} :catch_d
    .catch Ljava/lang/Exception; {:try_start_10 .. :try_end_10} :catch_1

    goto :goto_a

    :catch_c
    :goto_9
    move-object v4, v0

    :catch_d
    :cond_8
    :goto_a
    return-object v4
.end method

.method public static w()Ljava/lang/String;
    .locals 1

    sget-object v0, Lvideo/like/mnq;->v:Ljava/lang/String;

    return-object v0
.end method

.method public static x(Ljava/io/File;)V
    .locals 4

    invoke-static {p0}, Lvideo/like/mnq;->B(Ljava/io/File;)Ljava/io/File;

    move-result-object v0

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result v1

    const-string v2, "mnq"

    if-eqz v1, :cond_0

    invoke-virtual {p0}, Ljava/io/File;->delete()Z

    move-result v1

    if-nez v1, :cond_0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "delete file when clear file failed: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    :cond_0
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

    move-result p0

    if-eqz p0, :cond_1

    invoke-virtual {v0}, Ljava/io/File;->delete()Z

    move-result p0

    if-nez p0, :cond_1

    new-instance p0, Ljava/lang/StringBuilder;

    const-string v1, "delete backup file when clear file failed: "

    invoke-direct {p0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {v2, p0}, Lvideo/like/tjf;->x(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    return-void
.end method

.method public static y(I[B)Ljava/lang/String;
    .locals 4

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    :goto_0
    if-ge v1, p0, :cond_1

    array-length v2, p1

    if-ge v1, v2, :cond_1

    aget-byte v2, p1, v1

    and-int/lit16 v2, v2, 0xff

    const/16 v3, 0x10

    if-ge v2, v3, :cond_0

    const-string v3, "0"

    invoke-virtual {v0, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    :cond_0
    invoke-static {v2}, Ljava/lang/Integer;->toHexString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static z(B)I
    .locals 1

    and-int/lit8 v0, p0, 0x7f

    if-gez p0, :cond_0

    or-int/lit16 v0, v0, 0x80

    :cond_0
    return v0
.end method
\n~~~\n\n## Cross-references to DFData.devId and ProtoXImpl\n\n### smali_classes3/video/like/pl3.smali\n~~~smali\n...\n\n    sget-object p3, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;\n\n    invoke-virtual {p1, p3}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;\n\n    invoke-interface {p2, p1}, Lvideo/like/o2g;->marshall(Ljava/nio/ByteBuffer;)Ljava/nio/ByteBuffer;\n\n    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->rewind()Ljava/nio/Buffer;\n\n    invoke-virtual {p1}, Ljava/nio/ByteBuffer;->array()[B\n\n    move-result-object p1\n\n    :cond_0\n    iget-object p2, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    const/4 p3, 0x1\n\n    invoke-virtual {p2, p3, v2, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->L(ZB[B)V\n\n    return-void\n\n    :cond_1\n    iget-object p1, p0, Lvideo/like/pl3;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    new-array p2, v2, [B\n\n    invoke-virtual {p1, v2, v2, p2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->L(ZB[B)V\n\n    return-void\n.end method\n\n.method public final J()I\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->e0()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final a()Ljava/lang/String;\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->getCountryCode()Ljava/lang/String;\n\n    move-result-object v0\n\n~~~\n\n### smali_classes3/com/xiaomi/mipush/sdk/c0$z.smali\n~~~smali\n...\n    iput-object p3, p0, Lcom/xiaomi/mipush/sdk/c0$z;->b:Ljava/lang/String;\n\n    invoke-static {}, Lcom/xiaomi/mipush/sdk/c0;->y()Landroid/content/SharedPreferences;\n\n    move-result-object v1\n\n    invoke-interface {v1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;\n\n    move-result-object v1\n\n    const-string v2, "regId"\n\n    invoke-interface {v1, v2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;\n\n    const-string p1, "regSec"\n\n    invoke-interface {v1, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;\n\n    const-string p1, "devId"\n\n    iget-object p2, p0, Lcom/xiaomi/mipush/sdk/c0$z;->u:Ljava/lang/String;\n\n    invoke-interface {v1, p1, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;\n\n    iget-object p1, p0, Lcom/xiaomi/mipush/sdk/c0$z;->f:Landroid/content/Context;\n\n    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-static {p1, p2}, Lcom/xiaomi/push/h;->a(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p1\n\n    const-string p2, "vName"\n\n    invoke-interface {v1, p2, p1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;\n\n    const-string p1, "valid"\n\n    invoke-interface {v1, p1, v0}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;\n\n    const-string p1, "appRegion"\n\n~~~\n\n### smali_classes3/com/xiaomi/mipush/sdk/c.smali\n~~~smali\n...\n\n    :try_start_1\n    monitor-exit v0\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    throw p0\n.end method\n\n.method static y(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V\n    .locals 24\n\n    move-object/from16 v1, p1\n\n    move-object/from16 v2, p2\n\n    const-string v3, "last_pull_notification"\n\n    const-string v4, "update_devId"\n\n    :try_start_0\n    invoke-virtual/range {p0 .. p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object v0\n\n    invoke-static {v0}, Lvideo/like/cms;->w(Landroid/content/Context;)V\n\n    const-string v0, "sdk_version = 4_9_1"\n\n    invoke-static {v0}, Lvideo/like/cms;->g(Ljava/lang/String;)V\n\n    invoke-static/range {p0 .. p0}, Lvideo/like/tms;->z(Landroid/content/Context;)Lvideo/like/tms;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    sget v0, Lvideo/like/mss;->y:I\n\n    sget-object v0, Lcom/xiaomi/mipush/sdk/c;->z:Landroid/content/Context;\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    const/4 v5, 0x2\n~~~\n\n### smali_classes3/com/xiaomi/mipush/sdk/c0.smali\n~~~smali\n...\n    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v2\n\n    iput-object v2, v1, Lcom/xiaomi/mipush/sdk/c0$z;->x:Ljava/lang/String;\n\n    iget-object v1, p0, Lcom/xiaomi/mipush/sdk/c0;->y:Lcom/xiaomi/mipush/sdk/c0$z;\n\n    const-string v2, "regSec"\n\n    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v2\n\n    iput-object v2, v1, Lcom/xiaomi/mipush/sdk/c0$z;->w:Ljava/lang/String;\n\n    iget-object v1, p0, Lcom/xiaomi/mipush/sdk/c0;->y:Lcom/xiaomi/mipush/sdk/c0$z;\n\n    const-string v2, "devId"\n\n    invoke-interface {v0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v4\n\n    iput-object v4, v1, Lcom/xiaomi/mipush/sdk/c0$z;->u:Ljava/lang/String;\n\n    iget-object v1, p0, Lcom/xiaomi/mipush/sdk/c0;->y:Lcom/xiaomi/mipush/sdk/c0$z;\n\n    iget-object v1, v1, Lcom/xiaomi/mipush/sdk/c0$z;->u:Ljava/lang/String;\n\n    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v1\n\n    if-nez v1, :cond_0\n\n    iget-object v1, p0, Lcom/xiaomi/mipush/sdk/c0;->y:Lcom/xiaomi/mipush/sdk/c0$z;\n\n    iget-object v1, v1, Lcom/xiaomi/mipush/sdk/c0$z;->u:Ljava/lang/String;\n\n    invoke-static {v1}, Lvideo/like/h8t;->u(Ljava/lang/String;)Z\n\n    move-result v1\n\n...\n    const-string v1, "appToken"\n\n    iget-object v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->y:Ljava/lang/String;\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n\n    const-string v1, "regId"\n\n    iget-object v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->x:Ljava/lang/String;\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n\n    const-string v1, "regSec"\n\n    iget-object v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->w:Ljava/lang/String;\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n\n    const-string v1, "devId"\n\n    iget-object v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->u:Ljava/lang/String;\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n\n    const-string v1, "vName"\n\n    iget-object v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->v:Ljava/lang/String;\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;\n\n    const-string v1, "valid"\n\n    iget-boolean v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->c:Z\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;\n\n    const-string v1, "paused"\n\n    iget-boolean v2, p2, Lcom/xiaomi/mipush/sdk/c0$z;->d:Z\n\n    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;\n\n    const-string v1, "envType"\n\n~~~\n\n### smali_classes6/video/like/ttd$z.smali\n~~~smali\n...\n    iput-object p1, p0, Lvideo/like/ttd$z;->z:Lvideo/like/ttd;\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final run()V\n    .locals 6\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v0\n\n    iget-object v2, p0, Lvideo/like/ttd$z;->z:Lvideo/like/ttd;\n\n    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    sget v2, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->i:I\n\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v2\n\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    const-string v4, "titan-sdk cost "\n\n    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v4\n\n    sub-long/2addr v4, v0\n\n    invoke-virtual {v3, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    const-string v0, "ms to prepareProtoXSO in the background thread"\n\n    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n~~~\n\n### smali_classes6/video/like/g2l.smali\n~~~smali\n...\n    move-object/from16 v3, p3\n\n    move-object/from16 v4, p5\n\n    move-object/from16 v5, p6\n\n    move-object/from16 v6, p8\n\n    move-object/from16 v7, p9\n\n    move-object/from16 v8, p7\n\n    move-object/from16 v9, p10\n\n    move/from16 v10, p11\n\n    move/from16 v11, p12\n\n    invoke-direct/range {v0 .. v11}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n\n    const/4 v0, 0x3\n\n    move/from16 v1, p11\n\n    if-ne v1, v0, :cond_0\n\n    invoke-static {}, Lsg/bigo/titan/ipc/protox/b;->u()Lsg/bigo/titan/ipc/protox/b;\n\n    move-result-object v0\n\n    iget-object v1, v12, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    iget-object v2, v12, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    move-object/from16 v3, p4\n\n    move-object/from16 v4, p7\n\n    invoke-virtual {v0, v3, v1, v2, v4}, Lsg/bigo/titan/ipc/protox/b;->g(Lsg/bigo/titan/ipc/y;Lvideo/like/h5b;Lsg/bigo/protox/YYProtoX;Lvideo/like/d3m;)V\n\n    :cond_0\n    return-void\n.end method\n~~~\n\n### smali_classes6/video/like/ttd.smali\n~~~smali\n...\n    const/4 v8, 0x0\n\n    move-object/from16 v15, p0\n\n    iget-object v12, v15, Lvideo/like/ttd;->w:Lvideo/like/l91;\n\n    if-eqz v0, :cond_5\n\n    const/16 v16, 0x1\n\n    const/4 v0, 0x1\n\n    const-string v1, "createLbsLinkd but protox so load fail"\n\n    const-string v2, "LbsLinkdCreator"\n\n    if-ne v14, v0, :cond_1\n\n    invoke-static {}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->K()Z\n\n    move-result v17\n\n    if-eqz v17, :cond_0\n\n    new-instance v18, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    move-object/from16 v0, v18\n\n    move-object/from16 v1, p2\n\n    move-object/from16 v2, p1\n\n    move-object/from16 v3, p3\n\n    move-object/from16 v4, p6\n\n    move-object/from16 v5, p7\n\n    move-object/from16 v6, p9\n\n    move-object/from16 v7, p10\n\n    move-object/from16 v8, p8\n\n    move-object/from16 v9, p11\n\n    move/from16 v10, p12\n\n    move/from16 v11, v16\n\n    invoke-direct/range {v0 .. v11}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n\n    :goto_0\n    move-object v13, v12\n\n    :goto_1\n    move/from16 v7, v17\n\n    move-object/from16 v9, v18\n\n    goto/16 :goto_3\n\n    :cond_0\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v0\n\n    invoke-virtual {v0, v2, v1}, Lsg/bigo/titan/x;->w(Ljava/lang/String;Ljava/lang/String;)V\n\n    new-instance v18, Lvideo/like/el0;\n\n    move-object/from16 v0, v18\n\n    move-object/from16 v1, p1\n\n    move-object/from16 v2, p2\n...\n    move-object v9, v0\n\n    move-object v13, v12\n\n    :goto_2\n    const/4 v7, 0x0\n\n    goto/16 :goto_3\n\n    :cond_2\n    move-object/from16 v6, p7\n\n    move-object/from16 v11, p8\n\n    const/4 v0, 0x3\n\n    if-ne v14, v0, :cond_4\n\n    invoke-static {}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->K()Z\n\n    move-result v17\n\n    if-eqz v17, :cond_3\n\n    new-instance v18, Lvideo/like/g2l;\n\n    move-object/from16 v0, v18\n\n    move-object/from16 v1, p2\n\n    move-object/from16 v2, p1\n\n    move-object/from16 v3, p3\n\n    move-object/from16 v4, p5\n\n    move-object/from16 v5, p6\n\n    move-object/from16 v6, p7\n\n    move-object/from16 v7, p8\n\n    move-object/from16 v8, p9\n\n~~~\n\n### smali_classes6/sg/bigo/sdk/network/util/DFData$z.smali\n~~~smali\n...\n.class public final Lsg/bigo/sdk/network/util/DFData$z;\n.super Ljava/lang/Object;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingClass;\n    value = Lsg/bigo/sdk/network/util/DFData;\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x9\n    name = "z"\n.end annotation\n\n\n# instance fields\n.field public x:Ljava/lang/String;\n\n.field public final y:Ljava/util/ArrayList;\n\n.field public z:Ljava/lang/String;\n\n\n# direct methods\n.method public constructor <init>()V\n    .locals 1\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    new-instance v0, Ljava/util/ArrayList;\n\n    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V\n~~~\n\n### smali_classes6/sg/bigo/sdk/network/util/DFData.smali\n~~~smali\n...\n.class public Lsg/bigo/sdk/network/util/DFData;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Ljava/io/Serializable;\n\n\n# annotations\n.annotation system Ldalvik/annotation/MemberClasses;\n    value = {\n        Lsg/bigo/sdk/network/util/DFData$z;\n    }\n.end annotation\n\n\n# static fields\n.field private static final CONFIG_VERSION:I = 0x0\n\n.field private static final FILE_NAME:Ljava/lang/String; = "df.dat"\n\n.field private static final FILE_V2_NAME:Ljava/lang/String; = "dfv2.dat"\n\n.field private static final IV_BYTES:[B\n\n.field private static final KEY_BYTES:[B\n\n.field private static final TAG:Ljava/lang/String; = "DFData"\n\n.field private static final serialVersionUID:J = 0x1L\n\n\n# instance fields\n.field private configVersion:I\n\n.field protected ctime:J\n\n.field protected devId:Ljava/lang/String;\n\n.field protected dfs:Ljava/util/LinkedList;\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "Ljava/util/LinkedList<",\n            "Ljava/lang/String;",\n            ">;"\n        }\n    .end annotation\n.end field\n\n.field private transient mContext:Landroid/content/Context;\n\n.field private final transient mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n\n# direct methods\n.method static constructor <clinit>()V\n    .locals 2\n\n    const/16 v0, 0x10\n\n    new-array v1, v0, [B\n\n    fill-array-data v1, :array_0\n\n    sput-object v1, Lsg/bigo/sdk/network/util/DFData;->IV_BYTES:[B\n\n    new-array v0, v0, [B\n\n    fill-array-data v0, :array_1\n\n    sput-object v0, Lsg/bigo/sdk/network/util/DFData;->KEY_BYTES:[B\n\n    return-void\n\n    nop\n\n    :array_0\n    .array-data 1\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n        0x0t\n    .end array-data\n\n...\n        0x10t\n        0x55t\n        0x12t\n        0x16t\n        0x18t\n        0x27t\n        0x61t\n        0x13t\n    .end array-data\n.end method\n\n.method public constructor <init>(Landroid/content/Context;)V\n    .locals 3\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    const/4 v0, 0x0\n\n    iput v0, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    new-instance v0, Lsg/bigo/sdk/network/util/DFData$z;\n\n    invoke-direct {v0}, Lsg/bigo/sdk/network/util/DFData$z;-><init>()V\n\n    iput-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    invoke-direct {p0}, Lsg/bigo/sdk/network/util/DFData;->load()V\n\n    iget-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v1\n\n    if-eqz v1, :cond_0\n\n    goto :goto_0\n\n    :cond_0\n    invoke-static {}, Lvideo/like/th4;->x()Landroid/os/Handler;\n\n    move-result-object v1\n\n    new-instance v2, Lsg/bigo/sdk/network/util/x;\n\n    invoke-direct {v2, p1, v0}, Lsg/bigo/sdk/network/util/x;-><init>(Landroid/content/Context;Ljava/lang/String;)V\n\n    invoke-virtual {v1, v2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n\n    :goto_0\n    return-void\n.end method\n\n.method private static compose([B[B)[B\n...\n    int-to-byte v3, v1\n\n    array-length v4, p1\n\n    xor-int/2addr v2, v3\n\n    int-to-byte v2, v2\n\n    aput-byte v2, v0, v1\n\n    add-int/lit8 v1, v1, 0x1\n\n    goto :goto_0\n\n    :cond_0\n    return-object v0\n.end method\n\n.method private copy(Lsg/bigo/sdk/network/util/DFData;)V\n    .locals 2\n\n    iget v0, p1, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    iput v0, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    iget-wide v0, p1, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    iput-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    iget-object v0, p1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    iput-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    iget-object p1, p1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    return-void\n.end method\n\n.method public static decrypt([B[B)[B\n    .locals 0\n    .annotation runtime Ljava/lang/Deprecated;\n    .end annotation\n\n    :try_start_0\n    invoke-static {p0, p1}, Lsg/bigo/sdk/network/util/DFData;->decryptWithoutCatch([B[B)[B\n\n    move-result-object p0\n    :try_end_0\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object p0\n\n    :catch_0\n    const/4 p0, 0x0\n\n    return-object p0\n.end method\n\n.method public static decryptWithoutCatch([B[B)[B\n    .locals 6\n    .annotation system Ldalvik/annotation/Throws;\n        value = {\n            Ljava/lang/Exception;\n        }\n    .end annotation\n\n    const-string v0, ",input data:"\n\n    const-string v1, "sdk cipher.decrypt new key failed:,input len:"\n\n    const-string v2, "DFData"\n\n    new-instance v3, Ljavax/crypto/spec/SecretKeySpec;\n\n    const-string v4, "AES"\n\n    invoke-direct {v3, p1, v4}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V\n\n    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;\n\n    sget-object v4, Lsg/bigo/sdk/network/util/DFData;->IV_BYTES:[B\n\n    invoke-direct {p1, v4}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V\n\n    :try_start_0\n    const-string v4, "AES/CBC/PKCS5Padding"\n\n    invoke-static {v4}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;\n\n    move-result-object v4\n\n    const/4 v5, 0x2\n\n    invoke-virtual {v4, v5, v3, p1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V\n\n    invoke-virtual {v4, p0}, Ljavax/crypto/Cipher;->doFinal([B)[B\n\n    move-result-object p0\n    :try_end_0\n    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_1\n    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0\n\n    return-object p0\n\n    :catch_0\n    move-exception p1\n...\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v2, v0, p1}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    return-object p0\n.end method\n\n.method private doUpgrade(II)V\n    .locals 0\n\n    if-ne p1, p2, :cond_0\n\n    return-void\n\n    :cond_0\n    iput p2, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    return-void\n.end method\n\n.method public static encrypt([B[B)[B\n    .locals 5\n    .annotation build Landroid/annotation/SuppressLint;\n        value = {\n            "TrulyRandom"\n        }\n    .end annotation\n\n    const-string v0, "sdk cipher.encrypt failed"\n\n    const-string v1, "DFData"\n\n    new-instance v2, Ljavax/crypto/spec/SecretKeySpec;\n\n    const-string v3, "AES"\n\n    invoke-direct {v2, p1, v3}, Ljavax/crypto/spec/SecretKeySpec;-><init>([BLjava/lang/String;)V\n\n    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;\n\n    sget-object v3, Lsg/bigo/sdk/network/util/DFData;->IV_BYTES:[B\n\n    invoke-direct {p1, v3}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V\n\n    :try_start_0\n    const-string v3, "AES/CBC/PKCS5Padding"\n\n    invoke-static {v3}, Ljavax/crypto/Cipher;->getInstance(Ljava/lang/String;)Ljavax/crypto/Cipher;\n\n    move-result-object v3\n\n    const/4 v4, 0x1\n\n    invoke-virtual {v3, v4, v2, p1}, Ljavax/crypto/Cipher;->init(ILjava/security/Key;Ljava/security/spec/AlgorithmParameterSpec;)V\n\n    invoke-virtual {v3, p0}, Ljavax/crypto/Cipher;->doFinal([B)[B\n\n    move-result-object p0\n    :try_end_0\n    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_5\n    .catch Ljavax/crypto/NoSuchPaddingException; {:try_start_0 .. :try_end_0} :catch_4\n    .catch Ljava/security/InvalidKeyException; {:try_start_0 .. :try_end_0} :catch_3\n    .catch Ljava/security/InvalidAlgorithmParameterException; {:try_start_0 .. :try_end_0} :catch_2\n    .catch Ljavax/crypto/IllegalBlockSizeException; {:try_start_0 .. :try_end_0} :catch_1\n    .catch Ljavax/crypto/BadPaddingException; {:try_start_0 .. :try_end_0} :catch_0\n\n...\n    :goto_6\n    return-object p0\n\n    :goto_7\n    const-string v0, "sdk cipher.encrypt failed, no such algorithm"\n\n    invoke-static {v1, v0, p1}, Lvideo/like/tjf;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    return-object p0\n.end method\n\n.method private static genKeyBytes(Landroid/content/Context;)[B\n    .locals 2\n\n    invoke-static {p0}, Lvideo/like/mnq;->u(Landroid/content/Context;)J\n\n    move-result-wide v0\n\n    sget-object p0, Lsg/bigo/sdk/network/util/DFData;->KEY_BYTES:[B\n\n    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B\n\n    move-result-object v0\n\n    invoke-static {p0, v0}, Lsg/bigo/sdk/network/util/DFData;->compose([B[B)[B\n\n    move-result-object p0\n\n    return-object p0\n.end method\n\n.method private static genKeyBytesV2(Landroid/content/Context;)[B\n    .locals 1\n\n    sget-object v0, Lsg/bigo/sdk/network/util/DFData;->KEY_BYTES:[B\n\n    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;\n\n    move-result-object p0\n\n    invoke-virtual {p0}, Ljava/lang/String;->getBytes()[B\n\n    move-result-object p0\n\n    invoke-static {v0, p0}, Lsg/bigo/sdk/network/util/DFData;->compose([B[B)[B\n\n    move-result-object p0\n\n    return-object p0\n.end method\n\n.method private getExtraMsg()Ljava/lang/String;\n    .locals 2\n\n    iget-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method private declared-synchronized load()V\n    .locals 7\n\n    const-string v0, "DFData decrypt failed length="\n\n    monitor-enter p0\n\n    :try_start_0\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v2, ""\n\n    iput-object v2, v1, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    iget-object v3, v1, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v3}, Ljava/util/ArrayList;->clear()V\n\n    iput-object v2, v1, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_2\n\n    const/4 v1, 0x0\n\n    :try_start_1\n    iget-object v2, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    const-string v3, "dfv2.dat"\n\n    invoke-static {v2, v3}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;\n\n    move-result-object v2\n    :try_end_1\n    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    :try_start_2\n    invoke-static {v2}, Lvideo/like/mnq;->E(Ljava/io/File;)[B\n\n    move-result-object v3\n    :try_end_2\n    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0\n    .catchall {:try_start_2 .. :try_end_2} :catchall_0\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception v0\n\n    goto/16 :goto_8\n\n    :catch_0\n    move-exception v3\n\n    :try_start_3\n    const-string v4, "DeviceId"\n\n    const-string v5, "DFData read v2 file failed."\n\n    invoke-static {v4, v5, v3}, Lvideo/like/hrp;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    iget-object v4, v4, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v4, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    iget-object v3, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v4, "read_v2"\n\n    iput-object v4, v3, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    iget-object v3, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v4, "read_v2_failed"\n\n    iput-object v4, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n\n    move-object v3, v1\n\n    :goto_0\n    if-eqz v3, :cond_0\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    invoke-static {v4}, Lsg/bigo/sdk/network/util/DFData;->genKeyBytesV2(Landroid/content/Context;)[B\n\n    move-result-object v4\n\n    goto :goto_2\n\n    :catch_1\n    move-exception v0\n\n    goto/16 :goto_6\n\n    :cond_0\n    iget-object v2, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    const-string v4, "df.dat"\n\n    invoke-static {v2, v4}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;\n\n    move-result-object v2\n    :try_end_3\n    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1\n    .catchall {:try_start_3 .. :try_end_3} :catchall_0\n\n    :try_start_4\n    invoke-static {v2}, Lvideo/like/mnq;->E(Ljava/io/File;)[B\n\n    move-result-object v3\n    :try_end_4\n    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_2\n    .catchall {:try_start_4 .. :try_end_4} :catchall_0\n\n    goto :goto_1\n\n    :catch_2\n    move-exception v4\n\n    :try_start_5\n    const-string v5, "DeviceId"\n\n    const-string v6, "DFData read v1 file failed."\n\n    invoke-static {v5, v6, v4}, Lvideo/like/hrp;->a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    iget-object v5, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    iget-object v5, v5, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v5, "read_v1"\n\n    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v5, "read_v1_failed"\n\n    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n\n    :goto_1\n    if-eqz v3, :cond_3\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    invoke-static {v4}, Lsg/bigo/sdk/network/util/DFData;->genKeyBytes(Landroid/content/Context;)[B\n\n    move-result-object v4\n    :try_end_5\n    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1\n    .catchall {:try_start_5 .. :try_end_5} :catchall_0\n\n    :goto_2\n    :try_start_6\n    invoke-static {v3, v4}, Lsg/bigo/sdk/network/util/DFData;->decryptWithoutCatch([B[B)[B\n\n    move-result-object v4\n    :try_end_6\n    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_3\n    .catchall {:try_start_6 .. :try_end_6} :catchall_0\n\n    goto :goto_3\n\n    :catch_3\n    move-exception v4\n\n    :try_start_7\n    iget-object v5, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    iget-object v5, v5, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v5, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v5, "decrypt"\n\n    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    iget-object v4, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v5, "decrypt_failed"\n\n    iput-object v5, v4, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n\n    move-object v4, v1\n\n    :goto_3\n    if-nez v4, :cond_1\n\n    const-string v4, "DeviceId"\n\n    new-instance v5, Ljava/lang/StringBuilder;\n\n    invoke-direct {v5, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    array-length v0, v3\n\n    invoke-virtual {v5, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v4, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n...\n    :cond_1\n    :try_start_8\n    new-instance v0, Ljava/io/ByteArrayInputStream;\n\n    invoke-direct {v0, v4}, Ljava/io/ByteArrayInputStream;-><init>([B)V\n\n    new-instance v2, Ljava/io/ObjectInputStream;\n\n    invoke-direct {v2, v0}, Ljava/io/ObjectInputStream;-><init>(Ljava/io/InputStream;)V\n    :try_end_8\n    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_1\n    .catchall {:try_start_8 .. :try_end_8} :catchall_0\n\n    :try_start_9\n    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->readObject()Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lsg/bigo/sdk/network/util/DFData;\n\n    if-eqz v0, :cond_2\n\n    invoke-direct {p0, v0}, Lsg/bigo/sdk/network/util/DFData;->copy(Lsg/bigo/sdk/network/util/DFData;)V\n\n    iget v0, v0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    const/4 v1, 0x0\n\n    invoke-direct {p0, v0, v1}, Lsg/bigo/sdk/network/util/DFData;->doUpgrade(II)V\n\n    goto :goto_4\n\n    :catchall_1\n    move-exception v0\n\n    move-object v1, v2\n\n    goto :goto_8\n\n    :catch_4\n    move-exception v0\n\n    move-object v1, v2\n\n    goto :goto_6\n\n    :cond_2\n    :goto_4\n    invoke-virtual {p0}, Lsg/bigo/sdk/network/util/DFData;->toString()Ljava/lang/String;\n    :try_end_9\n    .catch Ljava/lang/Exception; {:try_start_9 .. :try_end_9} :catch_4\n    .catchall {:try_start_9 .. :try_end_9} :catchall_1\n\n    :try_start_a\n    invoke-virtual {v2}, Ljava/io/ObjectInputStream;->close()V\n    :try_end_a\n    .catch Ljava/io/IOException; {:try_start_a .. :try_end_a} :catch_5\n    .catchall {:try_start_a .. :try_end_a} :catchall_2\n\n    goto :goto_7\n\n    :catchall_2\n    move-exception v0\n\n    goto :goto_a\n\n    :catch_5\n    move-exception v0\n\n    :try_start_b\n    const-string v1, "DeviceId"\n\n    const-string v2, "DFData close DFData input stream failed"\n\n...\n\n    invoke-static {v0, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n    :try_end_c\n    .catch Ljava/lang/Exception; {:try_start_c .. :try_end_c} :catch_1\n    .catchall {:try_start_c .. :try_end_c} :catchall_0\n\n    monitor-exit p0\n\n    return-void\n\n    :goto_6\n    :try_start_d\n    const-string v2, "DeviceId"\n\n    const-string v3, "DFData load failed"\n\n    invoke-static {v2, v3, v0}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n\n    iget-object v2, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v2, v0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    iget-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    const-string v2, "load"\n\n    iput-object v2, v0, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    const-string v2, "load_failed"\n\n    iput-object v2, v0, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n    :try_end_d\n    .catchall {:try_start_d .. :try_end_d} :catchall_0\n\n    if-eqz v1, :cond_4\n\n    :try_start_e\n    invoke-virtual {v1}, Ljava/io/ObjectInputStream;->close()V\n    :try_end_e\n    .catch Ljava/io/IOException; {:try_start_e .. :try_end_e} :catch_6\n    .catchall {:try_start_e .. :try_end_e} :catchall_2\n\n    goto :goto_7\n\n    :catch_6\n    move-exception v0\n\n    :try_start_f\n...\n\n    :cond_5\n    :goto_9\n    throw v0\n\n    :goto_a\n    monitor-exit p0\n    :try_end_11\n    .catchall {:try_start_11 .. :try_end_11} :catchall_2\n\n    throw v0\n.end method\n\n\n# virtual methods\n.method public getErrorMessage()Lsg/bigo/sdk/network/util/DFData$z;\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/sdk/network/util/DFData;->mErrorMsg:Lsg/bigo/sdk/network/util/DFData$z;\n\n    return-object v0\n.end method\n\n.method public declared-synchronized reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V\n    .locals 5\n\n    const-string v0, "reset devId="\n\n    monitor-enter p0\n\n    :try_start_0\n    const-string v1, "DeviceId"\n\n    new-instance v2, Ljava/lang/StringBuilder;\n\n    invoke-direct {v2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v0, ", curDf="\n\n    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {v1, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v0, 0x0\n\n    iput v0, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v0\n\n    iput-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    const-wide/16 v2, 0x0\n\n    cmp-long v4, v0, v2\n\n    if-nez v4, :cond_0\n\n    const-wide/16 v0, 0x1\n\n    :cond_0\n    iput-wide v0, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    new-instance p1, Ljava/util/LinkedList;\n\n    invoke-direct {p1}, Ljava/util/LinkedList;-><init>()V\n\n    iput-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    if-eqz p2, :cond_1\n\n    invoke-direct {p0}, Lsg/bigo/sdk/network/util/DFData;->getExtraMsg()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {p2, p1}, Lsg/bigo/sdk/network/util/z;->v(Ljava/lang/String;)V\n\n    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {p2}, Lsg/bigo/sdk/network/util/z;->a()Ljava/lang/String;\n\n    move-result-object p2\n\n    invoke-virtual {p1, p2}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p1\n\n    goto :goto_1\n\n    :cond_1\n    :goto_0\n    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result p1\n\n    if-nez p1, :cond_2\n\n    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    iget-object p2, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-static {}, Lvideo/like/th4;->x()Landroid/os/Handler;\n\n    move-result-object v0\n\n    new-instance v1, Lsg/bigo/sdk/network/util/w;\n\n    invoke-direct {v1, p1, p2, p3}, Lsg/bigo/sdk/network/util/w;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V\n\n    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    :cond_2\n    monitor-exit p0\n\n    return-void\n\n    :goto_1\n    :try_start_1\n    monitor-exit p0\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    throw p1\n.end method\n\n.method public declared-synchronized save(Landroid/content/Context;)V\n    .locals 4\n\n    const-string v0, "DFData network data encrypt failed length="\n\n    const-string v1, "DFData save devId="\n\n    monitor-enter p0\n\n    :try_start_0\n    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;\n\n    move-result-object p1\n\n    check-cast p1, Lvideo/like/ps1;\n\n    invoke-interface {p1}, Lvideo/like/ps1;->E()Z\n\n    move-result p1\n\n    if-nez p1, :cond_0\n\n    const-string p1, "DeviceId"\n\n    const-string v0, "DFData save must be called from service process"\n\n    invoke-static {p1, v0}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    monitor-exit p0\n\n    return-void\n\n    :catchall_0\n    move-exception p1\n\n    goto/16 :goto_7\n\n    :cond_0\n    :try_start_1\n    const-string p1, "DeviceId"\n\n    new-instance v2, Ljava/lang/StringBuilder;\n\n    invoke-direct {v2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-static {p1, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    const/4 p1, 0x0\n\n    :try_start_2\n    new-instance v1, Ljava/io/ByteArrayOutputStream;\n\n    invoke-direct {v1}, Ljava/io/ByteArrayOutputStream;-><init>()V\n\n    new-instance v2, Ljava/io/ObjectOutputStream;\n\n    invoke-direct {v2, v1}, Ljava/io/ObjectOutputStream;-><init>(Ljava/io/OutputStream;)V\n    :try_end_2\n    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_3\n    .catchall {:try_start_2 .. :try_end_2} :catchall_2\n\n    :try_start_3\n    invoke-virtual {v2, p0}, Ljava/io/ObjectOutputStream;->writeObject(Ljava/lang/Object;)V\n\n    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->flush()V\n\n    invoke-virtual {v1}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B\n\n    move-result-object p1\n\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    invoke-static {v1}, Lsg/bigo/sdk/network/util/DFData;->genKeyBytesV2(Landroid/content/Context;)[B\n\n    move-result-object v1\n\n    invoke-static {p1, v1}, Lsg/bigo/sdk/network/util/DFData;->encrypt([B[B)[B\n\n    move-result-object v1\n\n    if-nez v1, :cond_2\n\n    if-eqz p1, :cond_1\n\n    const-string v1, "DeviceId"\n\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    invoke-direct {v3, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    array-length p1, p1\n\n    invoke-virtual {v3, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {v1, p1}, Lvideo/like/hrp;->x(Ljava/lang/String;Ljava/lang/String;)I\n\n    goto :goto_0\n\n...\n    move-exception p1\n\n    :try_start_5\n    const-string v0, "DFData"\n\n    const-string v1, "DFData close DFData output stream failed"\n\n    invoke-static {v0, v1, p1}, Lvideo/like/hrp;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I\n    :try_end_5\n    .catchall {:try_start_5 .. :try_end_5} :catchall_0\n\n    :goto_1\n    monitor-exit p0\n\n    return-void\n\n    :cond_2\n    :try_start_6\n    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    const-string v0, "dfv2.dat"\n\n    invoke-static {p1, v0}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;\n\n    move-result-object p1\n\n    invoke-static {p1, v1}, Lvideo/like/mnq;->I(Ljava/io/File;[B)V\n\n    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    const-string v0, "df.dat"\n\n    invoke-static {p1, v0}, Lvideo/like/an0;->y(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;\n\n    move-result-object p1\n\n    invoke-virtual {p1}, Ljava/io/File;->exists()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_3\n\n    invoke-virtual {p1}, Ljava/io/File;->delete()Z\n\n    :cond_3\n    iget-object p1, p0, Lsg/bigo/sdk/network/util/DFData;->mContext:Landroid/content/Context;\n\n    invoke-direct {p0}, Lsg/bigo/sdk/network/util/DFData;->getExtraMsg()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {p1, v0}, Lvideo/like/mnq;->v(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;\n    :try_end_6\n    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0\n    .catchall {:try_start_6 .. :try_end_6} :catchall_1\n\n    :try_start_7\n    invoke-virtual {v2}, Ljava/io/ObjectOutputStream;->close()V\n    :try_end_7\n    .catch Ljava/io/IOException; {:try_start_7 .. :try_end_7} :catch_2\n    .catchall {:try_start_7 .. :try_end_7} :catchall_0\n\n    goto :goto_4\n\n    :catch_2\n    move-exception p1\n\n    :try_start_8\n    const-string v0, "DFData"\n\n    const-string v1, "DFData close DFData output stream failed"\n\n    :goto_2\n...\n\n    :goto_7\n    monitor-exit p0\n    :try_end_d\n    .catchall {:try_start_d .. :try_end_d} :catchall_0\n\n    throw p1\n.end method\n\n.method public toString()Ljava/lang/String;\n    .locals 5\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    const-string v1, "[DFData configVer:"\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    iget v1, p0, Lsg/bigo/sdk/network/util/DFData;->configVersion:I\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    const-string v1, ",ctime="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-wide v1, p0, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;\n\n    const-string v1, ",devId="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v1, ",dfs.size="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    if-nez v1, :cond_0\n\n    const-string v1, "0"\n\n    goto :goto_0\n\n    :cond_0\n    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I\n\n    move-result v1\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    :goto_0\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    const-string v2, "]"\n\n    if-eqz v1, :cond_2\n\n    const-string v1, ",dfs={"\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-object v1, p0, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;\n\n    move-result-object v1\n\n    :goto_1\n    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v3\n\n    if-eqz v3, :cond_1\n\n    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v3\n\n    check-cast v3, Ljava/lang/String;\n\n    const-string v4, "\n["\n\n    invoke-static {v0, v4, v3, v2}, Lvideo/like/u9;->z(Ljava/lang/StringBuilder;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_1\n\n    :cond_1\n~~~\n\n### smali_classes6/sg/bigo/sdk/network/util/y.smali\n~~~smali\n...\n    value = {\n        Lsg/bigo/sdk/network/util/y$y;,\n        Lsg/bigo/sdk/network/util/y$x;\n    }\n.end annotation\n\n\n# static fields\n.field private static u:Lsg/bigo/sdk/network/util/y$y; = null\n\n.field private static v:Z = false\n\n.field private static w:I = -0x1\n\n.field private static x:I = -0x1\n\n.field private static y:Lsg/bigo/sdk/network/util/z;\n\n.field private static z:Lsg/bigo/sdk/network/util/DFData;\n\n\n# direct methods\n.method public constructor <init>()V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    return-void\n.end method\n\n.method public static declared-synchronized a(ILandroid/content/Context;)V\n    .locals 5\n\n    const-string v0, "onGetDFThreshold, devId="\n\n    const-string v1, "onGetDFThreshold sScore="\n\n    const-class v2, Lsg/bigo/sdk/network/util/y;\n\n    monitor-enter v2\n\n    :try_start_0\n    invoke-static {p1}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V\n\n    if-ltz p0, :cond_2\n\n    const/16 v3, 0x46\n\n    if-le p0, v3, :cond_0\n\n    goto :goto_1\n\n    :cond_0\n    sput p0, Lsg/bigo/sdk/network/util/y;->w:I\n\n    const-string v3, "DeviceId"\n\n    new-instance v4, Ljava/lang/StringBuilder;\n\n...\n    sget v1, Lsg/bigo/sdk/network/util/y;->w:I\n\n    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-static {v3, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget v1, Lsg/bigo/sdk/network/util/y;->x:I\n\n    const/4 v3, -0x1\n\n    if-eq v1, v3, :cond_1\n\n    if-ge v1, p0, :cond_1\n\n    sget-object p0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->u()Ljava/lang/String;\n\n    move-result-object v1\n\n    sget-object v3, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    const-string v4, "score_low"\n\n    invoke-virtual {p0, v1, v3, v4}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V\n\n    sget-object p0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    invoke-virtual {p0, p1}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V\n\n    const/16 p0, 0x64\n\n    sput p0, Lsg/bigo/sdk/network/util/y;->x:I\n\n    const-string p0, "DeviceId"\n\n    new-instance p1, Ljava/lang/StringBuilder;\n\n    invoke-direct {p1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    sget-object v0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v0, v0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-static {p0, p1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget-object p0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;\n\n    if-eqz p0, :cond_1\n\n    const/4 p1, 0x1\n\n    invoke-interface {p0, p1}, Lsg/bigo/sdk/network/util/y$y;->z(I)V\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p0\n\n    goto :goto_2\n...\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V\n\n    new-instance v0, Lvideo/like/dli;\n\n    invoke-direct {v0}, Lvideo/like/dli;-><init>()V\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v1\n\n    long-to-int v2, v1\n\n    iput v2, v0, Lvideo/like/dli;->z:I\n\n    const/4 v1, 0x1\n\n    iput v1, v0, Lvideo/like/dli;->y:I\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    iput-object v1, v0, Lvideo/like/dli;->w:Ljava/lang/String;\n\n    sget v1, Lsg/bigo/sdk/network/util/y;->x:I\n\n    int-to-byte v1, v1\n\n    iput-byte v1, v0, Lvideo/like/dli;->v:B\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->b()Ljava/util/HashMap;\n\n    move-result-object v1\n\n    iput-object v1, v0, Lvideo/like/dli;->u:Ljava/util/HashMap;\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    if-eqz v1, :cond_2\n\n    invoke-virtual {v1}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;\n\n    move-result-object v1\n\n    :cond_1\n    :goto_0\n    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v2\n\n    if-eqz v2, :cond_2\n\n    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Ljava/lang/String;\n\n    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;\n\n    move-result-object v2\n\n...\n\n    invoke-interface {p1, v0, v1}, Lvideo/like/e5b;->x(Lvideo/like/k5b;Lvideo/like/t4m;)V\n\n    :cond_3\n    :goto_1\n    return-void\n.end method\n\n.method public static declared-synchronized c(Landroid/content/Context;)V\n    .locals 4\n\n    const-class v0, Lsg/bigo/sdk/network/util/y;\n\n    monitor-enter v0\n\n    :try_start_0\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    if-eqz v1, :cond_0\n\n    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z\n\n    move-result v1\n\n    if-nez v1, :cond_0\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I\n\n    move-result v1\n\n    const/4 v2, 0x1\n\n    if-ne v1, v2, :cond_0\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v2}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Ljava/lang/String;\n\n    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;\n\n    move-result-object v2\n\n    invoke-virtual {v1, v2}, Lsg/bigo/sdk/network/util/z;->y(Lsg/bigo/sdk/network/util/z;)Z\n\n    move-result v1\n\n    if-nez v1, :cond_2\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p0\n\n    goto :goto_1\n\n    :cond_0\n    :goto_0\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->a()Ljava/lang/String;\n\n    move-result-object v1\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    new-instance v3, Ljava/util/LinkedList;\n\n    invoke-direct {v3}, Ljava/util/LinkedList;-><init>()V\n\n    iput-object v3, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v2\n\n    if-nez v2, :cond_1\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v2, v1}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V\n\n    :cond_1\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    invoke-virtual {v1, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V\n\n    const/16 p0, 0x64\n\n    sput p0, Lsg/bigo/sdk/network/util/y;->x:I\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    :cond_2\n    monitor-exit v0\n\n    return-void\n\n    :goto_1\n    :try_start_1\n    monitor-exit v0\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    throw p0\n.end method\n\n.method public static d(Lsg/bigo/sdk/network/util/y$y;)V\n    .locals 0\n\n    sput-object p0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;\n\n    return-void\n.end method\n\n.method private static declared-synchronized e(Landroid/content/Context;)V\n    .locals 3\n\n    const-class v0, Lsg/bigo/sdk/network/util/y;\n\n    monitor-enter v0\n\n    :try_start_0\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    if-eqz v1, :cond_0\n\n    invoke-virtual {v1}, Ljava/util/AbstractCollection;->isEmpty()Z\n\n    move-result v1\n\n    if-nez v1, :cond_0\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v2}, Ljava/util/LinkedList;->getFirst()Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Ljava/lang/String;\n\n    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;\n\n    move-result-object v2\n\n    invoke-virtual {v1, v2}, Lsg/bigo/sdk/network/util/z;->y(Lsg/bigo/sdk/network/util/z;)Z\n\n    move-result v1\n\n    if-nez v1, :cond_4\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p0\n\n    goto :goto_1\n\n    :cond_0\n    :goto_0\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v2, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    if-nez v2, :cond_1\n\n    new-instance v2, Ljava/util/LinkedList;\n\n    invoke-direct {v2}, Ljava/util/LinkedList;-><init>()V\n\n    iput-object v2, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    :cond_1\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v1}, Lsg/bigo/sdk/network/util/z;->a()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v2\n\n    if-nez v2, :cond_2\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v2, v2, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v2, v1}, Ljava/util/LinkedList;->addFirst(Ljava/lang/Object;)V\n\n    :cond_2\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v1}, Ljava/util/LinkedList;->size()I\n\n    move-result v1\n\n    const/4 v2, 0x3\n\n    if-le v1, v2, :cond_3\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    invoke-virtual {v1}, Ljava/util/LinkedList;->removeLast()Ljava/lang/Object;\n\n    :cond_3\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    invoke-virtual {v1, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    :cond_4\n    monitor-exit v0\n\n    return-void\n\n    :goto_1\n    :try_start_1\n    monitor-exit v0\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    throw p0\n.end method\n\n.method private static declared-synchronized u(Landroid/content/Context;)V\n    .locals 10\n\n    const-string v0, "init, devId="\n\n    const-string v1, "init reset new, "\n\n    const-string v2, "init reset old, "\n\n    const-string v3, "init, devId="\n\n    const-class v4, Lsg/bigo/sdk/network/util/y;\n\n    monitor-enter v4\n\n    :try_start_0\n    sget-object v5, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    if-nez v5, :cond_0\n\n    new-instance v5, Lsg/bigo/sdk/network/util/DFData;\n\n    invoke-direct {v5, p0}, Lsg/bigo/sdk/network/util/DFData;-><init>(Landroid/content/Context;)V\n\n    sput-object v5, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    const-string v5, "DeviceId"\n\n    new-instance v6, Ljava/lang/StringBuilder;\n\n    invoke-direct {v6, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    sget-object v3, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v3, v3, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-static {v5, v3}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p0\n\n    goto/16 :goto_6\n\n    :cond_0\n    :goto_0\n    sget-object v3, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    if-nez v3, :cond_1\n\n    const-string v3, "DeviceId"\n\n    const-string v5, "init, do getDFInfo."\n\n    invoke-static {v3, v5}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/z;->w(Landroid/content/Context;)Lsg/bigo/sdk/network/util/z;\n\n    move-result-object v3\n\n    sput-object v3, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    :cond_1\n    sget-object v3, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-wide v5, v3, Lsg/bigo/sdk/network/util/DFData;->ctime:J\n\n    const-wide/16 v7, 0x0\n\n    cmp-long v9, v5, v7\n\n    if-nez v9, :cond_7\n\n    invoke-virtual {v3}, Lsg/bigo/sdk/network/util/DFData;->getErrorMessage()Lsg/bigo/sdk/network/util/DFData$z;\n\n    move-result-object v3\n\n    invoke-static {}, Lsg/bigo/sdk/network/util/y;->v()Ljava/lang/String;\n\n    move-result-object v5\n\n    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z\n\n    move-result v6\n\n    if-nez v6, :cond_3\n\n    const-string v1, "DeviceId"\n\n    new-instance v6, Ljava/lang/StringBuilder;\n\n    invoke-direct {v6, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v6, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v2\n\n    invoke-static {v1, v2}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    iget-object v6, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v6}, Ljava/util/ArrayList;->isEmpty()Z\n\n    move-result v6\n\n    if-nez v6, :cond_2\n\n    new-instance v6, Ljava/lang/StringBuilder;\n\n    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V\n\n    iget-object v7, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n\n    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    const-string v7, "_old_device"\n\n    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v6\n\n    goto :goto_1\n\n    :cond_2\n    const-string v6, ""\n\n    :goto_1\n    invoke-virtual {v1, v5, v2, v6}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V\n\n    const/4 v1, 0x3\n\n    goto :goto_3\n\n    :cond_3\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    sget-object v5, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v5}, Lsg/bigo/sdk/network/util/z;->u()Ljava/lang/String;\n\n    move-result-object v5\n\n    sget-object v6, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    iget-object v7, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v7}, Ljava/util/ArrayList;->isEmpty()Z\n\n    move-result v7\n\n    if-nez v7, :cond_4\n\n    iget-object v7, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n\n    goto :goto_2\n\n    :cond_4\n    const-string v7, ""\n\n    :goto_2\n    invoke-virtual {v2, v5, v6, v7}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V\n\n    const-string v2, "DeviceId"\n\n    new-instance v5, Ljava/lang/StringBuilder;\n\n    invoke-direct {v5, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v1\n\n    invoke-static {v2, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    const/4 v1, 0x4\n\n    :goto_3\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    invoke-virtual {v2, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V\n\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->e(Landroid/content/Context;)V\n\n    sget-object v2, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;\n\n    if-eqz v2, :cond_5\n\n    invoke-interface {v2, v1}, Lsg/bigo/sdk/network/util/y$y;->z(I)V\n\n    :cond_5\n    const/16 v1, 0x64\n\n    sput v1, Lsg/bigo/sdk/network/util/y;->x:I\n\n    iget-object v1, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z\n\n    move-result v1\n\n    if-nez v1, :cond_6\n\n    iget-object v1, v3, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    invoke-virtual {v3}, Lsg/bigo/sdk/network/util/DFData$z;->z()Ljava/lang/String;\n...\n\n    const-string p0, ""\n\n    iput-object p0, v3, Lsg/bigo/sdk/network/util/DFData$z;->z:Ljava/lang/String;\n\n    iget-object v1, v3, Lsg/bigo/sdk/network/util/DFData$z;->y:Ljava/util/ArrayList;\n\n    invoke-virtual {v1}, Ljava/util/ArrayList;->clear()V\n\n    iput-object p0, v3, Lsg/bigo/sdk/network/util/DFData$z;->x:Ljava/lang/String;\n\n    :cond_6\n    const-string p0, "DeviceId"\n\n    new-instance v1, Ljava/lang/StringBuilder;\n\n    invoke-direct {v1, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    sget-object v0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v0, v0, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {p0, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    goto :goto_5\n\n    :cond_7\n    sget p0, Lsg/bigo/sdk/network/util/y;->x:I\n\n    const/4 v0, -0x1\n\n    if-ne p0, v0, :cond_9\n\n    sget-object p0, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    iget-object v0, v3, Lsg/bigo/sdk/network/util/DFData;->dfs:Ljava/util/LinkedList;\n\n    new-instance v1, Ljava/util/LinkedList;\n\n    invoke-direct {v1}, Ljava/util/LinkedList;-><init>()V\n\n    if-eqz v0, :cond_8\n\n    invoke-virtual {v0}, Ljava/util/AbstractCollection;->iterator()Ljava/util/Iterator;\n\n    move-result-object v0\n\n    :goto_4\n    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v2\n\n    if-eqz v2, :cond_8\n\n    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v2\n\n    check-cast v2, Ljava/lang/String;\n\n    invoke-static {v2}, Lsg/bigo/sdk/network/util/z;->x(Ljava/lang/String;)Lsg/bigo/sdk/network/util/z;\n...\n    :goto_0\n    :try_start_1\n    monitor-exit v1\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    throw v0\n.end method\n\n.method public static w(Landroid/content/Context;)Ljava/lang/String;\n    .locals 2\n\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;\n\n    move-result-object p0\n\n    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object p0\n\n    invoke-static {p0}, Lvideo/like/mnq;->C(Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object p0\n\n    return-object p0\n.end method\n\n.method static x(Landroid/content/Context;)V\n    .locals 6\n\n    const-string v0, "check_df"\n\n    const-string v1, "resetDevId, devId="\n\n    const-class v2, Lsg/bigo/sdk/network/util/y;\n\n    monitor-enter v2\n\n    :try_start_0\n    invoke-static {p0}, Lsg/bigo/sdk/network/util/y;->u(Landroid/content/Context;)V\n\n    sget-object v3, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    sget-object v4, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v4}, Lsg/bigo/sdk/network/util/z;->u()Ljava/lang/String;\n\n    move-result-object v4\n\n    sget-object v5, Lsg/bigo/sdk/network/util/y;->y:Lsg/bigo/sdk/network/util/z;\n\n    invoke-virtual {v3, v4, v5, v0}, Lsg/bigo/sdk/network/util/DFData;->reset(Ljava/lang/String;Lsg/bigo/sdk/network/util/z;Ljava/lang/String;)V\n\n    sget-object v0, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    invoke-virtual {v0, p0}, Lsg/bigo/sdk/network/util/DFData;->save(Landroid/content/Context;)V\n\n    const/16 p0, 0x64\n\n    sput p0, Lsg/bigo/sdk/network/util/y;->x:I\n\n    const/4 p0, -0x1\n\n    sput p0, Lsg/bigo/sdk/network/util/y;->w:I\n\n    const-string p0, "DeviceId"\n\n    new-instance v0, Ljava/lang/StringBuilder;\n\n    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    sget-object v1, Lsg/bigo/sdk/network/util/y;->z:Lsg/bigo/sdk/network/util/DFData;\n\n    iget-object v1, v1, Lsg/bigo/sdk/network/util/DFData;->devId:Ljava/lang/String;\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-static {p0, v0}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I\n\n    sget-object p0, Lsg/bigo/sdk/network/util/y;->u:Lsg/bigo/sdk/network/util/y$y;\n\n    if-eqz p0, :cond_0\n\n    const/4 v0, 0x2\n\n    invoke-interface {p0, v0}, Lsg/bigo/sdk/network/util/y$y;->z(I)V\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    goto :goto_0\n\n    :catchall_0\n    move-exception p0\n\n    goto :goto_1\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$9.smali\n~~~smali\n...\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public onError(I)V\n    .locals 3\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$request:Lvideo/like/k5b;\n\n    invoke-interface {v1}, Lvideo/like/k5b;->uri()I\n\n    move-result v1\n\n    iget v2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$fakeSeqId:I\n\n    invoke-static {v0, v1, v2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->J(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$callback:Lsg/bigo/protox/api/YYRequestCallback;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/api/YYRequestCallback;->onError(I)V\n\n    return-void\n.end method\n\n.method public onResponse(Lvideo/like/k5b;)V\n    .locals 3\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(",\n            "Lvideo/like/k5b;",\n            ")V"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$request:Lvideo/like/k5b;\n\n    invoke-interface {v1}, Lvideo/like/k5b;->uri()I\n\n    move-result v1\n\n    iget v2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$fakeSeqId:I\n\n    invoke-static {v0, v1, v2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->I(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$9;->val$callback:Lsg/bigo/protox/api/YYRequestCallback;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/api/YYRequestCallback;->onResponse(Lvideo/like/k5b;)V\n\n    return-void\n.end method\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$10.smali\n~~~smali\n...\n.class Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;\n.super Lsg/bigo/protox/api/YYPushCallback;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->p(Lvideo/like/l8l;)Z\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n.annotation system Ldalvik/annotation/Signature;\n    value = {\n        "Lsg/bigo/protox/api/YYPushCallback<",\n        "TE;>;"\n    }\n.end annotation\n\n\n# instance fields\n.field final synthetic this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n.field final synthetic val$callback:Lvideo/like/l8l;\n\n\n# direct methods\n.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/l8l;)V\n    .locals 0\n\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$y.smali\n~~~smali\n...\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/wea;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n\n# instance fields\n.field final synthetic y:Lvideo/like/hjp;\n\n.field final synthetic z:Lsg/bigo/titan/y;\n\n\n# direct methods\n.method constructor <init>(Lsg/bigo/titan/y;Lvideo/like/hjp;)V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;->z:Lsg/bigo/titan/y;\n\n    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;->y:Lvideo/like/hjp;\n\n    return-void\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/z.smali\n~~~smali\n...\n# direct methods\n.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V\n    .locals 0\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/z;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-direct {p0}, Lsg/bigo/protox/ProxyProvider;-><init>()V\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final create(BBILsg/bigo/proxy/ProxyCallback;)Lsg/bigo/proxy/ProxyClient;\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/z;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/vip;\n\n    invoke-virtual {v0}, Lvideo/like/vip;->z()Lvideo/like/ed0;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_0\n\n    invoke-static {}, Lvideo/like/u3l;->f()Lvideo/like/u3l;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lvideo/like/u3l;->h()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    invoke-static {p1, p2, p3, p4}, Lsg/bigo/proxy/Proxy;->create(BBILsg/bigo/proxy/ProxyCallback;)Lsg/bigo/proxy/ProxyClient;\n\n    move-result-object p1\n\n    return-object p1\n\n    :cond_0\n    const/4 p1, 0x0\n\n    return-object p1\n.end method\n\n.method public final supportChannel(IB)Z\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/z;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/vip;\n\n    invoke-virtual {v0}, Lvideo/like/vip;->z()Lvideo/like/ed0;\n\n    move-result-object v0\n\n    if-eqz v0, :cond_0\n\n    invoke-static {}, Lvideo/like/u3l;->f()Lvideo/like/u3l;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lvideo/like/u3l;->h()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    invoke-static {}, Lvideo/like/u3l;->f()Lvideo/like/u3l;\n\n    move-result-object v0\n\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$w.smali\n~~~smali\n...\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/k2l$x;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n\n# instance fields\n.field final synthetic z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n\n# direct methods\n.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final z(Lvideo/like/k2l$x$z;)V\n    .locals 5\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->E(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/b2l;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/b2l;->getCookie()[B\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->E(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/b2l;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/b2l;->getCookie()[B\n\n    move-result-object v1\n\n    array-length v1, v1\n\n    if-gtz v1, :cond_1\n\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v1\n\n    const-string v2, "ProtoXImpl"\n\n    const-string v3, "request linkd ip but no cookie"\n\n    invoke-virtual {v1, v2, v3}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/vnr;->z()Z\n\n    move-result v1\n\n    if-eqz v1, :cond_0\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;\n\n    move-result-object v1\n\n    invoke-virtual {v1}, Lvideo/like/vnr;->v()Z\n\n    move-result v1\n\n    if-nez v1, :cond_1\n\n    :cond_0\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v1\n\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    const-string v4, "request linkd ip but visitor unavailable, client:"\n\n    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;\n\n    move-result-object v4\n\n    invoke-virtual {v4}, Lvideo/like/vnr;->z()Z\n\n    move-result v4\n\n    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    const-string v4, ", server:"\n\n    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Lvideo/like/vnr;->v()Z\n\n    move-result v0\n\n    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v0\n\n    invoke-virtual {v1, v2, v0}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V\n\n    const/16 v0, 0x16\n\n    invoke-interface {p1, v0}, Lvideo/like/k2l$x$z;->onFail(I)V\n\n    return-void\n\n    :cond_1\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->G(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/cud;\n\n    move-result-object v0\n\n    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;\n\n    invoke-direct {v1, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w$z;-><init>(Lvideo/like/k2l$x$z;)V\n\n    const-string p1, ""\n\n    invoke-virtual {v0, p1, v1}, Lvideo/like/cud;->S(Ljava/lang/String;Lvideo/like/fda;)Z\n\n    return-void\n.end method\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$u.smali\n~~~smali\n...\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;\n.super Ljava/lang/Object;\n\n# interfaces\n.implements Lvideo/like/gsa;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n\n# instance fields\n.field final synthetic z:Lvideo/like/std;\n\n\n# direct methods\n.method constructor <init>(Lvideo/like/std;)V\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;->z:Lvideo/like/std;\n\n    return-void\n.end method\n\n\n# virtual methods\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$v.smali\n~~~smali\n...\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;\n.super Lsg/bigo/protox/TunnelConfig;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n\n# instance fields\n.field final synthetic z:Lvideo/like/std;\n\n\n# direct methods\n.method constructor <init>(Lvideo/like/std;)V\n    .locals 0\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;->z:Lvideo/like/std;\n\n    invoke-direct {p0}, Lsg/bigo/protox/TunnelConfig;-><init>()V\n\n    return-void\n.end method\n\n\n# virtual methods\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z.smali\n~~~smali\n...\n    invoke-direct {p0}, Lsg/bigo/protox/LinkdHttpDnsClient;-><init>()V\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final post(Ljava/lang/String;Ljava/lang/String;Lsg/bigo/protox/LinkdHttpDnsCallback;)V\n    .locals 2\n    .param p3    # Lsg/bigo/protox/LinkdHttpDnsCallback;\n        .annotation build Landroidx/annotation/Nullable;\n        .end annotation\n    .end param\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x$z;->z:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;\n\n    iget-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n\n    move-result-object v1\n\n    check-cast v1, Lvideo/like/vip;\n\n    invoke-virtual {v1}, Lvideo/like/vip;->x()Lvideo/like/b4a;\n\n    move-result-object v1\n\n    if-eqz v1, :cond_0\n\n    iget-object v0, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/vip;\n\n    invoke-virtual {v0}, Lvideo/like/vip;->x()Lvideo/like/b4a;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/z5a;\n\n    invoke-virtual {v0}, Lvideo/like/z5a;->J()Lvideo/like/t2i;\n\n    move-result-object v0\n\n    goto :goto_0\n\n    :cond_0\n    const/4 v0, 0x0\n\n    :goto_0\n    if-eqz v0, :cond_1\n\n    sget-object v1, Lvideo/like/khg;->v:Lvideo/like/khg$z;\n\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$x.smali\n~~~smali\n...\n.class final Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;\n.super Lsg/bigo/protox/LinkdHttpDnsProvider;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;-><init>(Lvideo/like/uip;Landroid/content/Context;Lvideo/like/std;Lvideo/like/ubn;Lsg/bigo/titan/y;Lvideo/like/di0;Lvideo/like/f27;Lvideo/like/d3m;Lvideo/like/hjp;IZ)V\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n\n# instance fields\n.field final synthetic x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n.field final synthetic y:Lvideo/like/std;\n\n.field z:Lsg/bigo/protox/LinkdHttpDnsClient;\n\n\n# direct methods\n.method constructor <init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/std;)V\n    .locals 0\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->x:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;->y:Lvideo/like/std;\n\n    invoke-direct {p0}, Lsg/bigo/protox/LinkdHttpDnsProvider;-><init>()V\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl$8.smali\n~~~smali\n...\n.class Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;\n.super Lsg/bigo/protox/api/YYRequestCallback;\n\n\n# annotations\n.annotation system Ldalvik/annotation/EnclosingMethod;\n    value = Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z\n.end annotation\n\n.annotation system Ldalvik/annotation/InnerClass;\n    accessFlags = 0x0\n    name = null\n.end annotation\n\n.annotation system Ldalvik/annotation/Signature;\n    value = {\n        "Lsg/bigo/protox/api/YYRequestCallback<",\n        "TE;>;"\n    }\n.end annotation\n\n\n# instance fields\n.field final synthetic this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n.field final synthetic val$callback:Lvideo/like/t4m;\n\n.field final synthetic val$fakeSeqId:I\n\n.field final synthetic val$request:Lvideo/like/k5b;\n\n\n...\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public onError(I)V\n    .locals 2\n\n    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$request:Lvideo/like/k5b;\n\n    invoke-interface {v0}, Lvideo/like/k5b;->uri()I\n\n    move-result v0\n\n    iget v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$fakeSeqId:I\n\n    invoke-static {p1, v0, v1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->J(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V\n\n    iget-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$callback:Lvideo/like/t4m;\n\n    invoke-virtual {p1}, Lvideo/like/t4m;->onTimeout()V\n\n    return-void\n.end method\n\n.method public onResponse(Lvideo/like/k5b;)V\n    .locals 3\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "(TE;)V"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->this$0:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$request:Lvideo/like/k5b;\n\n    invoke-interface {v1}, Lvideo/like/k5b;->uri()I\n\n    move-result v1\n\n    iget v2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$fakeSeqId:I\n\n    invoke-static {v0, v1, v2}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->I(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;->val$callback:Lvideo/like/t4m;\n\n    invoke-virtual {v0, p1}, Lvideo/like/t4m;->onResponse(Lvideo/like/k5b;)V\n\n    return-void\n.end method\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/ProtoXImpl.smali\n~~~smali\n...\n    .locals 13\n\n    const-string v0, "load "\n\n    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J\n\n    move-result-wide v1\n\n    const-string v3, "zstd-jni"\n\n    const-string v4, "protox_shared"\n\n    filled-new-array {v3, v4}, [Ljava/lang/String;\n\n    move-result-object v3\n\n    const/4 v4, 0x1\n\n    sput-boolean v4, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z\n\n    invoke-static {}, Lvideo/like/xdf;->z()Lvideo/like/wdf;\n\n    move-result-object v4\n\n    const/4 v5, 0x0\n\n    const/4 v6, 0x0\n\n    :goto_0\n    const-string v7, "ProtoXImpl"\n\n    const/4 v8, 0x2\n\n    if-ge v6, v8, :cond_2\n\n    aget-object v8, v3, v6\n\n    const-string v9, " fail"\n\n    const-string v10, " success"\n\n    if-eqz v4, :cond_1\n\n    move-object v11, v4\n...\n\n    new-instance v11, Ljava/lang/StringBuilder;\n\n    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v11, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v8\n\n    invoke-virtual {v9, v7, v8}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_1\n\n    :cond_0\n    sput-boolean v5, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z\n\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v10\n\n    new-instance v11, Ljava/lang/StringBuilder;\n\n    invoke-direct {v11, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V\n\n    invoke-virtual {v11, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v11, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v11}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v8\n\n    invoke-virtual {v10, v7, v8}, Lsg/bigo/titan/x;->e(Ljava/lang/String;Ljava/lang/String;)V\n\n    goto :goto_1\n\n    :cond_1\n    :try_start_0\n    invoke-static {v8}, Lvideo/like/oe6;->z(Ljava/lang/String;)V\n\n...\n\n    invoke-virtual {v12, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v12, v10}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    invoke-virtual {v12}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;\n\n    move-result-object v10\n\n    invoke-virtual {v11, v7, v10}, Lsg/bigo/titan/x;->i(Ljava/lang/String;Ljava/lang/String;)V\n    :try_end_0\n    .catchall {:try_start_0 .. :try_end_0} :catchall_0\n\n    goto :goto_1\n\n    :catchall_0\n    move-exception v10\n\n    sput-boolean v5, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z\n\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v11\n\n    invoke-static {v0, v8, v9}, Lvideo/like/lag;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;\n\n    move-result-object v8\n\n    invoke-virtual {v11, v7, v8, v10}, Lsg/bigo/titan/x;->y(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V\n\n    :goto_1\n    add-int/lit8 v6, v6, 0x1\n\n    goto :goto_0\n\n    :cond_2\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v0\n\n    new-instance v3, Ljava/lang/StringBuilder;\n\n    const-string v4, "load ProtoX so cost "\n\n...\n    move-object/from16 v1, p1\n\n    move-object/from16 v2, p2\n\n    move-object/from16 v15, p3\n\n    move-object/from16 v3, p5\n\n    move-object/from16 v4, p6\n\n    move-object/from16 v7, p7\n\n    invoke-direct/range {p0 .. p0}, Lsg/bigo/titan/y$y;-><init>()V\n\n    new-instance v5, Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-direct {v5}, Lj$/util/concurrent/ConcurrentHashMap;-><init>()V\n\n    iput-object v5, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->v:Lj$/util/concurrent/ConcurrentHashMap;\n\n    new-instance v5, Lvideo/like/p4n;\n\n    invoke-direct {v5}, Lvideo/like/p4n;-><init>()V\n\n    iput-object v5, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->f:Lvideo/like/p4n;\n\n    new-instance v5, Ljava/util/concurrent/CopyOnWriteArrayList;\n\n    invoke-direct {v5}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V\n\n    iput-object v5, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;\n\n    iput-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->z:Lvideo/like/uip;\n\n    iput-object v4, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->y:Lvideo/like/di0;\n\n    invoke-interface {v3, v0}, Lsg/bigo/titan/y;->P1(Lsg/bigo/titan/y$z;)V\n\n    new-instance v5, Lvideo/like/y77;\n\n    invoke-direct {v5}, Lvideo/like/y77;-><init>()V\n\n    new-instance v6, Lvideo/like/n2l;\n\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v8\n\n    invoke-direct {v6, v8}, Lvideo/like/n2l;-><init>(Lvideo/like/xjf;)V\n\n    new-instance v8, Lvideo/like/r2l;\n\n    move-object/from16 v9, p8\n\n    invoke-direct {v8, v9}, Lvideo/like/r2l;-><init>(Lvideo/like/d3m;)V\n\n    const/4 v9, 0x0\n\n    invoke-static {v5, v6, v8, v9}, Lsg/bigo/protox/YYProtoX;->globalInitialize(Lsg/bigo/protox/ExchangeKeyHandlerProvider;Lsg/bigo/protox/Logger;Lsg/bigo/protox/StatManager;Z)V\n\n...\n\n    if-nez v5, :cond_0\n\n    invoke-static {}, Lsg/bigo/titan/x;->u()Lsg/bigo/titan/x;\n\n    move-result-object v5\n\n    const-string v6, "ProtoXImpl"\n\n    const-string v8, "appSDKHistoricalConfig is null"\n\n    invoke-virtual {v5, v6, v8}, Lsg/bigo/titan/x;->w(Ljava/lang/String;Ljava/lang/String;)V\n\n    :cond_0\n    iget-object v14, v15, Lvideo/like/std;->v:Lvideo/like/bl0;\n\n    iget-object v13, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;\n\n    iput-object v13, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->c:Lvideo/like/vfa;\n\n    iget-short v5, v14, Lvideo/like/bl0;->y:S\n\n    invoke-static {v5}, Lvideo/like/an0;->u(I)V\n\n    iget-object v5, v14, Lvideo/like/bl0;->x:Ljava/lang/String;\n\n    invoke-static {v5}, Lvideo/like/an0;->v(Ljava/lang/String;)V\n\n    new-instance v12, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;\n\n    move-object/from16 v5, p9\n\n    invoke-direct {v12, v3, v5}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$y;-><init>(Lsg/bigo/titan/y;Lvideo/like/hjp;)V\n\n    new-instance v6, Lvideo/like/a2l;\n\n    iget-object v3, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;\n\n    invoke-direct {v6, v4, v3}, Lvideo/like/a2l;-><init>(Lvideo/like/di0;Lvideo/like/vfa;)V\n\n    new-instance v11, Lvideo/like/b2l;\n\n    iget-object v3, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;\n\n    iget-object v5, v14, Lvideo/like/bl0;->d:Lvideo/like/tea;\n\n    invoke-direct {v11, v3, v5}, Lvideo/like/b2l;-><init>(Lvideo/like/vfa;Lvideo/like/tea;)V\n\n    iput-object v11, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->b:Lvideo/like/b2l;\n\n    new-instance v3, Lvideo/like/d2l;\n\n    invoke-direct {v3, v2, v7, v12}, Lvideo/like/d2l;-><init>(Landroid/content/Context;Lvideo/like/f27;Lvideo/like/wea;)V\n\n    new-instance v5, Lvideo/like/h2l;\n\n    iget-object v8, v15, Lvideo/like/std;->z:Lvideo/like/jjp;\n\n    invoke-direct {v5, v1, v8, v4}, Lvideo/like/h2l;-><init>(Lvideo/like/uip;Lvideo/like/rtd;Lvideo/like/di0;)V\n\n    new-instance v10, Lvideo/like/p2l;\n\n    iget-object v9, v15, Lvideo/like/std;->y:Lvideo/like/rd7;\n\n    invoke-direct {v10, v9}, Lvideo/like/p2l;-><init>(Lvideo/like/rd7;)V\n\n    new-instance v9, Lvideo/like/c2l;\n\n    invoke-direct {v9, v2}, Lvideo/like/c2l;-><init>(Landroid/content/Context;)V\n\n    move-object/from16 p5, v10\n\n    new-instance v10, Lvideo/like/f2l;\n\n    invoke-direct {v10, v1, v8, v4}, Lvideo/like/f2l;-><init>(Lvideo/like/uip;Lvideo/like/rtd;Lvideo/like/di0;)V\n\n    new-instance v4, Lvideo/like/vnr;\n\n    invoke-direct {v4, v2, v14}, Lvideo/like/vnr;-><init>(Landroid/content/Context;Lvideo/like/qd7;)V\n\n    iput-object v4, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->u:Lvideo/like/vnr;\n\n    new-instance v1, Lvideo/like/lhq;\n\n    move-object/from16 p1, v4\n\n    iget-object v4, v14, Lvideo/like/bl0;->c:Lvideo/like/vfa;\n\n    invoke-direct {v1, v4}, Lvideo/like/lhq;-><init>(Lvideo/like/vfa;)V\n\n    new-instance v4, Lvideo/like/n95;\n\n    invoke-direct {v4, v2}, Lvideo/like/n95;-><init>(Landroid/content/Context;)V\n\n    move-object/from16 p10, v13\n\n    new-instance v13, Lvideo/like/m2l;\n\n    invoke-direct {v13, v14}, Lvideo/like/m2l;-><init>(Lvideo/like/qd7;)V\n\n    move-object/from16 v23, v12\n\n    new-instance v12, Lvideo/like/s2l;\n\n    invoke-direct {v12, v2, v7, v14}, Lvideo/like/s2l;-><init>(Landroid/content/Context;Lvideo/like/f27;Lvideo/like/qd7;)V\n\n...\n    move-result-object v21\n\n    const/16 v20, 0x0\n\n    move-object/from16 v16, v6\n\n    move-object/from16 v17, v12\n\n    move-object/from16 v18, v11\n\n    move-object/from16 v19, v3\n\n    move-object/from16 v22, v9\n\n    invoke-static/range {v16 .. v22}, Lsg/bigo/protox/YYProtoX;->newInstance(Lsg/bigo/protox/AppConfig;Lsg/bigo/protox/VersionConfig;Lsg/bigo/protox/AuthInfoProvider;Lsg/bigo/protox/EnvironmentInfoProvider;Lsg/bigo/protox/YYSeqParseDelegate;Ljava/lang/String;Lsg/bigo/protox/BackgroundScheduler;)Lsg/bigo/protox/YYProtoX;\n\n    move-result-object v9\n\n    iput-object v9, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    new-instance v3, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;\n\n    invoke-direct {v3, v0, v15}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$x;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/std;)V\n\n    invoke-virtual {v9, v3}, Lsg/bigo/protox/YYProtoX;->setLinkdHttpDnsProvider(Lsg/bigo/protox/LinkdHttpDnsProvider;)V\n\n    const/4 v3, 0x0\n\n    invoke-virtual {v9, v3}, Lsg/bigo/protox/YYProtoX;->onForegroundChanged(Z)V\n\n    invoke-static/range {p2 .. p2}, Lvideo/like/mnq;->i(Landroid/content/Context;)I\n\n    move-result v3\n\n    move-object/from16 p6, v1\n\n    const/4 v1, 0x1\n\n    if-eq v3, v1, :cond_3\n\n    const/4 v1, 0x2\n\n    if-eq v3, v1, :cond_2\n\n...\n\n    goto :goto_0\n\n    :cond_2\n    sget-object v1, Lsg/bigo/protox/NetworkType;->N_2G:Lsg/bigo/protox/NetworkType;\n\n    goto :goto_0\n\n    :cond_3\n    sget-object v1, Lsg/bigo/protox/NetworkType;->N_WIFI:Lsg/bigo/protox/NetworkType;\n\n    :goto_0\n    invoke-virtual {v9, v1}, Lsg/bigo/protox/YYProtoX;->onNetworkChanged(Lsg/bigo/protox/NetworkType;)V\n\n    new-instance v3, Lsg/bigo/protox/y;\n\n    invoke-direct {v3, v9}, Lsg/bigo/protox/y;-><init>(Lsg/bigo/protox/YYProtoX;)V\n\n    iput-object v3, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    new-instance v1, Lvideo/like/k2l;\n\n    invoke-direct {v1}, Lvideo/like/k2l;-><init>()V\n\n    iput-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->a:Lvideo/like/k2l;\n\n    new-instance v2, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;\n\n    invoke-direct {v2, v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$w;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V\n\n    invoke-virtual {v1, v2}, Lvideo/like/k2l;->u(Lvideo/like/k2l$x;)V\n\n    new-instance v2, Lvideo/like/o2l;\n\n    invoke-direct {v2}, Lvideo/like/o2l;-><init>()V\n\n    move-object/from16 p8, v3\n\n    invoke-virtual {v10}, Lvideo/like/f2l;->e()Lsg/bigo/protox/HardCodeLbsAddrProvider;\n\n    move-result-object v3\n\n    move-object/from16 p9, v4\n\n    invoke-virtual {v1}, Lvideo/like/k2l;->v()Lsg/bigo/protox/LinkdIPRequest;\n\n    move-result-object v4\n\n    invoke-virtual {v9, v5, v3, v2, v4}, Lsg/bigo/protox/YYProtoX;->initLbs(Lsg/bigo/protox/LbsAddrProvider;Lsg/bigo/protox/HardCodeLbsAddrProvider;Lsg/bigo/protox/ProxyConfigProvider;Lsg/bigo/protox/LinkdIPRequest;)V\n\n...\n    move-object/from16 v15, v16\n\n    move-object/from16 v16, v17\n\n    move-object/from16 v17, p2\n\n    move-object/from16 v19, v22\n\n    invoke-direct/range {v1 .. v19}, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/lbs/z;-><init>(Landroid/content/Context;Lsg/bigo/protox/YYProtoX;Lvideo/like/g5b;Lsg/bigo/protox/AppConfig;Lvideo/like/iba;Lvideo/like/f27;Lsg/bigo/protox/VersionConfig;Lsg/bigo/protox/AuthInfoProvider;Lvideo/like/tea;Lsg/bigo/protox/SecurityPacketProvider;Lvideo/like/rgb;Lvideo/like/keb;Lvideo/like/dha;Lvideo/like/hoa;Lvideo/like/bsa;Lvideo/like/ioa;Lvideo/like/rtd$v;Lvideo/like/wea;)V\n\n    move-object/from16 v2, v24\n\n    move-object/from16 v1, v26\n\n    invoke-direct {v2, v0, v1}, Lvideo/like/cud;-><init>(Lvideo/like/ira;Lvideo/like/vfa;)V\n\n    move-object/from16 v0, p0\n\n    iput-object v2, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;\n\n    move-object/from16 v1, p1\n\n    move-object/from16 v5, p2\n\n    move-object/from16 v4, v25\n\n    move-object/from16 v3, v27\n\n    invoke-virtual {v4, v5, v3, v1}, Lsg/bigo/protox/YYProtoX;->initLinkd(Lsg/bigo/protox/ProxyConfigProvider;Lsg/bigo/protox/LinkdEventListener;Lsg/bigo/protox/SecurityPacketProvider;)V\n\n    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;\n\n    move-object/from16 v5, p3\n\n    invoke-direct {v1, v5}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$v;-><init>(Lvideo/like/std;)V\n\n    invoke-virtual {v4, v1}, Lsg/bigo/protox/YYProtoX;->setupTunnelConfig(Lsg/bigo/protox/TunnelConfig;)V\n\n    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;\n\n    move-object v15, v1\n\n    move-object/from16 v16, v4\n\n    move-object/from16 v17, p8\n\n    move-object/from16 v18, v2\n\n    move-object/from16 v19, v20\n\n    move-object/from16 v20, v21\n\n    move-object/from16 v21, v3\n\n    invoke-direct/range {v15 .. v21}, Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;-><init>(Lsg/bigo/protox/YYProtoX;Lsg/bigo/protox/y;Lvideo/like/ira;Lsg/bigo/protox/AuthInfoProvider;Lvideo/like/rgb;Lvideo/like/m2l;)V\n\n    iput-object v1, v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->e:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;\n\n    invoke-virtual {v3, v1}, Lvideo/like/m2l;->y(Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;)V\n\n    move-object/from16 v6, p8\n\n    move-object/from16 v2, p9\n\n    invoke-virtual {v2, v1, v6, v3}, Lvideo/like/n95;->u(Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;Lsg/bigo/protox/y;Lvideo/like/m2l;)V\n\n    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;\n\n    invoke-direct {v1, v5}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$u;-><init>(Lvideo/like/std;)V\n\n    invoke-virtual {v6, v1}, Lsg/bigo/protox/y;->x(Lvideo/like/gsa;)V\n\n    move-object/from16 v1, p4\n\n    invoke-direct {v0, v1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->M(Lvideo/like/ubn;)V\n\n    move-object/from16 v1, v28\n\n    iget-object v1, v1, Lvideo/like/bl0;->c:Lvideo/like/vfa;\n\n    check-cast v1, Lvideo/like/pl3;\n\n    invoke-virtual {v1, v0}, Lvideo/like/pl3;->r(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V\n\n    new-instance v1, Ljava/util/ArrayList;\n\n    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V\n\n    const v2, 0x7d201\n\n    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z\n\n    invoke-virtual {v4, v1}, Lsg/bigo/protox/YYProtoX;->setKnownNoSeqResUris(Ljava/util/ArrayList;)V\n\n    if-eqz p11, :cond_5\n\n    new-instance v1, Lsg/bigo/titan/lbslinkd/protox/z;\n\n    invoke-direct {v1, v0}, Lsg/bigo/titan/lbslinkd/protox/z;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)V\n\n    invoke-virtual {v4, v1}, Lsg/bigo/protox/YYProtoX;->setProxyProvider(Lsg/bigo/protox/ProxyProvider;)V\n\n    :cond_5\n    return-void\n.end method\n\n.method static synthetic D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n    .locals 0\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->z:Lvideo/like/uip;\n\n    return-object p0\n.end method\n\n.method static synthetic E(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/b2l;\n    .locals 0\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->b:Lvideo/like/b2l;\n\n    return-object p0\n.end method\n\n.method static synthetic F(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/vnr;\n    .locals 0\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->u:Lvideo/like/vnr;\n\n    return-object p0\n.end method\n\n.method static synthetic G(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/cud;\n    .locals 0\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;\n\n    return-object p0\n.end method\n\n.method static synthetic H(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/di0;\n    .locals 0\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->y:Lvideo/like/di0;\n\n    return-object p0\n.end method\n\n.method static I(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V\n    .locals 3\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;\n\n    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;\n\n    move-result-object p0\n\n    :goto_0\n    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/qtd$y;\n\n    const/4 v1, 0x0\n\n    const/4 v2, 0x2\n\n    invoke-interface {v0, v2, p1, p2, v1}, Lvideo/like/qtd$y;->y(IIII)V\n\n    goto :goto_0\n\n    :cond_0\n    return-void\n.end method\n\n.method static J(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;II)V\n    .locals 2\n\n    iget-object p0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;\n\n    invoke-virtual {p0}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;\n\n    move-result-object p0\n\n    :goto_0\n    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v0\n\n    if-eqz v0, :cond_0\n\n    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lvideo/like/qtd$y;\n\n    const/4 v1, 0x2\n\n    invoke-interface {v0, v1, p1, p2}, Lvideo/like/qtd$y;->x(III)V\n\n    goto :goto_0\n\n    :cond_0\n    return-void\n.end method\n\n.method public static K()Z\n    .locals 1\n\n    sget-boolean v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->h:Z\n\n    return v0\n.end method\n\n.method private M(Lvideo/like/ubn;)V\n    .locals 4\n    .param p1    # Lvideo/like/ubn;\n        .annotation build Landroidx/annotation/Nullable;\n        .end annotation\n    .end param\n\n    if-eqz p1, :cond_0\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    if-eqz v0, :cond_0\n\n    new-instance v1, Ljava/util/HashMap;\n\n    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V\n\n    const/4 v2, 0x1\n\n    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    check-cast p1, Lvideo/like/kjp;\n\n    const/16 v3, 0x101\n\n    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;\n\n    move-result-object v3\n\n    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    const/4 v2, 0x2\n\n...\n\n    invoke-virtual {p1, v3}, Lvideo/like/kjp;->y(I)Ljava/lang/String;\n\n    move-result-object p1\n\n    invoke-virtual {v1, v2, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    invoke-virtual {v0, v1}, Lsg/bigo/protox/YYProtoX;->onSettingsChanged(Ljava/util/HashMap;)V\n\n    :cond_0\n    return-void\n.end method\n\n\n# virtual methods\n.method public final A(Lsg/bigo/titan/antiban/config/OverwallRequestClient$y;)Z\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/y;->j(Lvideo/like/gsa;)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final C(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;)Z\n    .locals 2\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<E::",\n            "Lvideo/like/k5b;",\n            ">(",\n            "Lvideo/like/k5b;",\n            "Lsg/bigo/protox/api/YYRequestCallback<",\n            "TE;>;)Z"\n        }\n    .end annotation\n\n    const/4 v0, 0x0\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v1, p1, p2, v0}, Lsg/bigo/protox/y;->p(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;Lsg/bigo/protox/api/SendParamsWrapper;)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final L(ZB[B)V\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    invoke-virtual {v0, p1, p2, p3}, Lsg/bigo/protox/YYProtoX;->onRoomStateChanged(ZB[B)V\n\n    return-void\n.end method\n\n.method public final a(Lvideo/like/ubn;)V\n    .locals 0\n    .param p1    # Lvideo/like/ubn;\n        .annotation build Landroidx/annotation/Nullable;\n        .end annotation\n    .end param\n\n    invoke-direct {p0, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->M(Lvideo/like/ubn;)V\n\n    return-void\n.end method\n\n.method public final c()I\n    .locals 1\n\n    const/4 v0, 0x2\n\n    return v0\n.end method\n\n.method public final d(ILsg/bigo/protox/api/YYPushCallback;)Z\n    .locals 1\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<E::",\n            "Lvideo/like/k5b;",\n            ">(I",\n            "Lsg/bigo/protox/api/YYPushCallback<",\n            "TE;>;)Z"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0, p1, p2}, Lsg/bigo/protox/y;->h(ILsg/bigo/protox/api/YYPushCallback;)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final e(Lvideo/like/l8l;)Z\n    .locals 2\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<E::",\n            "Lvideo/like/k5b;",\n            ">(",\n            "Lvideo/like/l8l<",\n            "TE;>;)Z"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->v:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->containsKey(Ljava/lang/Object;)Z\n\n    move-result v1\n\n    if-eqz v1, :cond_0\n\n    invoke-virtual {v0, p1}, Lj$/util/concurrent/ConcurrentHashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;\n\n    move-result-object v0\n\n    check-cast v0, Lsg/bigo/protox/api/YYPushCallback;\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {p1}, Lvideo/like/u2l;->getResUri()I\n\n    move-result p1\n\n    invoke-virtual {v1, p1, v0}, Lsg/bigo/protox/y;->t(ILsg/bigo/protox/api/YYPushCallback;)V\n\n    const/4 p1, 0x1\n\n    return p1\n\n    :cond_0\n    const/4 p1, 0x0\n\n    return p1\n.end method\n\n.method public final f(II)Z\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0, p1, p2}, Lsg/bigo/protox/y;->a(II)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final g()I\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0}, Lsg/bigo/protox/y;->e()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final getLinkdState()I\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0}, Lsg/bigo/protox/y;->d()I\n\n    move-result v0\n\n    return v0\n.end method\n\n.method public final h()Lvideo/like/ira;\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;\n\n    return-object v0\n.end method\n\n.method public final i(I)Z\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/y;->u(I)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final k(I)V\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->c:Lvideo/like/vfa;\n\n    if-eqz v0, :cond_0\n\n    check-cast v0, Lvideo/like/pl3;\n\n    invoke-virtual {v0, p1}, Lvideo/like/pl3;->k(I)V\n\n    :cond_0\n    return-void\n.end method\n\n.method public final m(Lvideo/like/k5b;Lvideo/like/t4m;Lvideo/like/n1l;)Z\n    .locals 8\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<E::",\n            "Lvideo/like/k5b;",\n            ">(",\n            "Lvideo/like/k5b;",\n            "Lvideo/like/t4m<",\n            "TE;>;",\n            "Lvideo/like/n1l;",\n            ")Z"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->f:Lvideo/like/p4n;\n\n    invoke-virtual {v0}, Lvideo/like/p4n;->z()I\n\n    move-result v0\n\n    const/4 v1, 0x2\n\n    const/4 v2, 0x1\n\n    const/4 v3, 0x0\n\n    if-eqz p3, :cond_4\n\n    new-instance v4, Lsg/bigo/protox/api/SendParamsWrapper$y;\n\n    invoke-direct {v4}, Lsg/bigo/protox/api/SendParamsWrapper$y;-><init>()V\n\n    iget-boolean v5, p3, Lvideo/like/n1l;->a:Z\n\n    invoke-virtual {v4, v5}, Lsg/bigo/protox/api/SendParamsWrapper$y;->w(Z)V\n\n    sget v5, Lvideo/like/z1l;->z:I\n\n    iget v5, p3, Lvideo/like/n1l;->z:I\n\n...\n\n    goto :goto_1\n\n    :cond_4\n    move-object p3, v3\n\n    :goto_1\n    if-eqz p2, :cond_5\n\n    new-instance v3, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;\n\n    invoke-direct {v3, p0, p2, p1, v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$8;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/t4m;Lvideo/like/k5b;I)V\n\n    :cond_5\n    invoke-interface {p1}, Lvideo/like/k5b;->uri()I\n\n    move-result p2\n\n    iget-object v4, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;\n\n    invoke-virtual {v4}, Ljava/util/concurrent/CopyOnWriteArrayList;->iterator()Ljava/util/Iterator;\n\n    move-result-object v4\n\n    :goto_2\n    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z\n\n    move-result v5\n\n    if-eqz v5, :cond_6\n\n    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;\n\n    move-result-object v5\n\n    check-cast v5, Lvideo/like/qtd$y;\n\n    invoke-interface {v5, v1, p2, v0}, Lvideo/like/qtd$y;->z(III)V\n\n    goto :goto_2\n\n    :cond_6\n    iget-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {p2, p1, v3, p3}, Lsg/bigo/protox/y;->p(Lvideo/like/k5b;Lsg/bigo/protox/api/YYRequestCallback;Lsg/bigo/protox/api/SendParamsWrapper;)V\n\n    return v2\n.end method\n\n.method public final o()Lvideo/like/asa;\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->e:Lsg/bigo/titan/lbslinkd/protox/protoxwrapper/linkd/y;\n\n    return-object v0\n.end method\n\n.method public final p(Lvideo/like/l8l;)Z\n    .locals 2\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<E::",\n            "Lvideo/like/k5b;",\n            ">(",\n            "Lvideo/like/l8l<",\n            "TE;>;)Z"\n        }\n    .end annotation\n\n    new-instance v0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;\n\n    invoke-direct {v0, p0, p1}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$10;-><init>(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;Lvideo/like/l8l;)V\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->v:Lj$/util/concurrent/ConcurrentHashMap;\n\n    invoke-virtual {v1, p1, v0}, Lj$/util/concurrent/ConcurrentHashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;\n\n    iget-object v1, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {p1}, Lvideo/like/u2l;->getResUri()I\n\n    move-result p1\n\n    invoke-virtual {v1, p1, v0}, Lsg/bigo/protox/y;->h(ILsg/bigo/protox/api/YYPushCallback;)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final s(Z)V\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/YYProtoX;->onForegroundChanged(Z)V\n\n    return-void\n.end method\n\n.method public final s0()Ljava/lang/Object;\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    invoke-virtual {v0}, Lsg/bigo/protox/YYProtoX;->getTitanStat()Lsg/bigo/protox/TitanStat;\n\n    move-result-object v0\n\n    return-object v0\n.end method\n\n.method public final t(Ljava/lang/String;Lcom/google/protobuf/GeneratedMessageLite;Lsg/bigo/protox/api/PBRequestCallback;)Z\n    .locals 1\n    .annotation system Ldalvik/annotation/Signature;\n        value = {\n            "<E:",\n            "Lcom/google/protobuf/GeneratedMessageLite;",\n            ">(",\n            "Ljava/lang/String;",\n            "Lcom/google/protobuf/GeneratedMessageLite;",\n            "Lsg/bigo/protox/api/PBRequestCallback<",\n            "TE;>;)Z"\n        }\n    .end annotation\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0, p1, p2, p3}, Lsg/bigo/protox/y;->m(Ljava/lang/String;Lcom/google/protobuf/GeneratedMessageLite;Lsg/bigo/protox/api/PBRequestCallback;)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final u(Lvideo/like/qtd$y;)V\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->g:Ljava/util/concurrent/CopyOnWriteArrayList;\n\n    invoke-virtual {v0, p1}, Ljava/util/concurrent/CopyOnWriteArrayList;->add(Ljava/lang/Object;)Z\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->d:Lvideo/like/cud;\n\n    invoke-virtual {v0, p1}, Lvideo/like/cud;->b0(Lvideo/like/qtd$y;)V\n\n    return-void\n.end method\n\n.method public final v(Lvideo/like/gsa;)Z\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->x:Lsg/bigo/protox/y;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/y;->x(Lvideo/like/gsa;)V\n\n    const/4 p1, 0x1\n\n    return p1\n.end method\n\n.method public final x(Lsg/bigo/titan/NetworkType;Z)V\n    .locals 0\n\n    iget-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->a:Lvideo/like/k2l;\n\n    invoke-virtual {p2}, Lvideo/like/k2l;->w()Lvideo/like/bsa;\n\n    move-result-object p2\n\n    if-eqz p2, :cond_0\n\n    invoke-interface {p2}, Lvideo/like/bsa;->clear()V\n\n    :cond_0\n    sget-object p2, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl$z;->z:[I\n\n    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I\n\n    move-result p1\n\n    aget p1, p2, p1\n\n    packed-switch p1, :pswitch_data_0\n\n    sget-object p1, Lsg/bigo/protox/NetworkType;->N_NONE:Lsg/bigo/protox/NetworkType;\n\n    goto :goto_0\n\n    :pswitch_0\n...\n    sget-object p1, Lsg/bigo/protox/NetworkType;->N_4G:Lsg/bigo/protox/NetworkType;\n\n    goto :goto_0\n\n    :pswitch_3\n    sget-object p1, Lsg/bigo/protox/NetworkType;->N_3G:Lsg/bigo/protox/NetworkType;\n\n    goto :goto_0\n\n    :pswitch_4\n    sget-object p1, Lsg/bigo/protox/NetworkType;->N_2G:Lsg/bigo/protox/NetworkType;\n\n    goto :goto_0\n\n    :pswitch_5\n    sget-object p1, Lsg/bigo/protox/NetworkType;->N_NONE:Lsg/bigo/protox/NetworkType;\n\n    :goto_0\n    iget-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    invoke-virtual {p2, p1}, Lsg/bigo/protox/YYProtoX;->onNetworkChanged(Lsg/bigo/protox/NetworkType;)V\n\n    return-void\n\n    :pswitch_data_0\n    .packed-switch 0x1\n        :pswitch_5\n        :pswitch_4\n        :pswitch_3\n        :pswitch_2\n        :pswitch_1\n        :pswitch_0\n    .end packed-switch\n.end method\n\n.method public final y(Z)V\n    .locals 1\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->w:Lsg/bigo/protox/YYProtoX;\n\n    invoke-virtual {v0, p1}, Lsg/bigo/protox/YYProtoX;->onScreenStateChanged(Z)V\n\n    return-void\n.end method\n~~~\n\n### smali_classes6/sg/bigo/titan/lbslinkd/protox/y.smali\n~~~smali\n...\n    .locals 0\n\n    invoke-direct {p0}, Ljava/lang/Object;-><init>()V\n\n    iput-object p1, p0, Lsg/bigo/titan/lbslinkd/protox/y;->y:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    iput-object p2, p0, Lsg/bigo/titan/lbslinkd/protox/y;->z:Lvideo/like/rtd$v;\n\n    return-void\n.end method\n\n\n# virtual methods\n.method public final y()I\n    .locals 3\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/y;->y:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n\n    move-result-object v1\n\n    check-cast v1, Lvideo/like/vip;\n\n    invoke-virtual {v1}, Lvideo/like/vip;->z()Lvideo/like/ed0;\n\n    move-result-object v1\n\n    if-eqz v1, :cond_0\n\n    invoke-interface {v1}, Lvideo/like/ed0;->config()Lvideo/like/hk3;\n\n    move-result-object v1\n\n    instance-of v2, v1, Lvideo/like/vk3;\n\n    if-eqz v2, :cond_0\n\n    check-cast v1, Lvideo/like/vk3;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->H(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/di0;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-interface {v1}, Lvideo/like/vk3;->y()I\n\n    move-result v0\n\n    if-lez v0, :cond_0\n\n    return v0\n\n    :cond_0\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/y;->z:Lvideo/like/rtd$v;\n\n    if-eqz v0, :cond_1\n\n    invoke-interface {v0}, Lvideo/like/rtd$v;->y()I\n\n    move-result v0\n\n    return v0\n\n    :cond_1\n    const/4 v0, 0x0\n\n    return v0\n.end method\n\n.method public final z()I\n    .locals 3\n\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/y;->y:Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->D(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/uip;\n\n    move-result-object v1\n\n    check-cast v1, Lvideo/like/vip;\n\n    invoke-virtual {v1}, Lvideo/like/vip;->z()Lvideo/like/ed0;\n\n    move-result-object v1\n\n    if-eqz v1, :cond_0\n\n    invoke-interface {v1}, Lvideo/like/ed0;->config()Lvideo/like/hk3;\n\n    move-result-object v1\n\n    instance-of v2, v1, Lvideo/like/vk3;\n\n    if-eqz v2, :cond_0\n\n    check-cast v1, Lvideo/like/vk3;\n\n    invoke-static {v0}, Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;->H(Lsg/bigo/titan/lbslinkd/protox/ProtoXImpl;)Lvideo/like/di0;\n\n    move-result-object v0\n\n    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;\n\n    invoke-interface {v1}, Lvideo/like/vk3;->x()I\n\n    move-result v0\n\n    if-lez v0, :cond_0\n\n    return v0\n\n    :cond_0\n    iget-object v0, p0, Lsg/bigo/titan/lbslinkd/protox/y;->z:Lvideo/like/rtd$v;\n\n    if-eqz v0, :cond_1\n\n    invoke-interface {v0}, Lvideo/like/rtd$v;->z()I\n\n    move-result v0\n\n    return v0\n\n    :cond_1\n~~~\n