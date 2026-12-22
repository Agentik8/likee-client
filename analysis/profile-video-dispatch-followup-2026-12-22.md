# PCS dispatcher and VideoPost field follow-up

Reference APK: Likee 5.52.1, SHA-256 verified.

## Java source files

### video/like/enh.java
~~~java
package video.like;

import android.os.RemoteException;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import org.json.JSONObject;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import video.like.guj;
import video.like.n1l;

/* loaded from: classes8.dex */
public final class enh {
    private static volatile enh y;
    private a35 z;

    private static class w<P extends qqa> {
        int a;
        int b;
        byte c;
        boolean d;
        int e;
        boolean f;
        boolean g;
        HashMap h;
        boolean u;
        boolean v;
        boolean w;

        /* renamed from: x, reason: collision with root package name */
        int f12824x;
        int y;
        P z;
    }

    final class x implements guj.x {
        final /* synthetic */ w y;
        final /* synthetic */ u4m z;

        x(u4m u4mVar, w wVar) {
            this.z = u4mVar;
            this.y = wVar;
        }

        @Override // video.like.guj.x
        public final void onFailure(Exception exc) {
            StringBuilder sb = new StringBuilder("http failure uri=");
            w wVar = this.y;
            sb.append(m1l.z(wVar.z.uri()));
            hrp.w("NetworkClient", sb.toString(), exc);
            enh.z(enh.this, wVar, exc, 1, this.z);
        }

        @Override // video.like.guj.x
        public final void onSuccess(String str) {
            u4m u4mVar = this.z;
            try {
                JSONObject jSONObject = new JSONObject(str);
                E newInstance = u4mVar.getNewInstance();
                if (newInstance instanceof cyc) {
                    ((cyc) newInstance).unMarshallJson(jSONObject);
                }
                u4mVar.onResponse(newInstance);
            } catch (Exception unused) {
            }
        }
    }

    final class y implements Runnable {
        final /* synthetic */ u4m y;
        final /* synthetic */ String z;

        y(String str, u4m u4mVar) {
            this.z = str;
            this.y = u4mVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            hrp.d("NetworkClient", "ensureSend call onError " + this.z);
            this.y.onFail(new IllegalStateException("ensureSend return false"), 1001);
        }
    }

    final class z extends t4m {
        final /* synthetic */ u4m val$callback;
        final /* synthetic */ w val$requestModel;

        z(u4m u4mVar, w wVar) {
            this.val$callback = u4mVar;
            this.val$requestModel = wVar;
        }

        /* JADX WARN: Incorrect return type in method signature: ()TV; */
        /* JADX WARN: Type inference failed for: r0v1, types: [video.like.k5b] */
        @Override // video.like.u2l
        public k5b createNewInstance() {
            return this.val$callback.getNewInstance();
        }

        @Override // video.like.t4m
        public void onError(int i) {
            this.val$callback.putExtras(getExtras());
            enh.z(enh.this, this.val$requestModel, new IOException("linkd not support"), i + 300, this.val$callback);
        }

        @Override // video.like.t4m
        public void onPartialResponse(byte b, ByteBuffer byteBuffer, int i, boolean z) {
            this.val$callback.putExtras(getExtras());
            this.val$callback.onPartialResponse(b, byteBuffer, i, z);
        }

        @Override // video.like.t4m
        public void onResponse(k5b k5bVar) {
            this.val$callback.putExtras(getExtras());
            this.val$callback.onResponse(k5bVar);
        }

        @Override // video.like.t4m
        public void onTimeout() {
            this.val$callback.putExtras(getExtras());
            enh.z(enh.this, this.val$requestModel, new IOException("linkd request failed"), 13, this.val$callback);
        }
    }

    private enh() {
        new k9a();
        this.z = new a35();
    }

    private <P extends qqa, V extends k5b> void a(w<P> wVar, u4m<V> u4mVar) {
        P p;
        if (wVar == null || (p = wVar.z) == null) {
            throw new NullPointerException("request can not be null");
        }
        int y2 = y(wVar.y, p);
        wVar.f12824x = y2;
        if (y2 != 1) {
            if (y2 == 2) {
                guj a = guj.a();
                this.z.getClass();
                a.d(wVar.z, new x(u4mVar, wVar));
                return;
            } else {
                if (y2 != 3) {
                    throw new IllegalStateException("client only support YY and HTTP");
                }
                u4mVar.onFail(new RuntimeException("linkd or http not available"), 1);
                return;
            }
        }
        z zVar = new z(u4mVar, wVar);
        zVar.timePoints = u4mVar.timePoints;
        int i = wVar.a;
        if (i <= 5000) {
            i = p1l.w(wVar.v);
        }
        int i2 = wVar.b;
        if (i2 <= 0) {
            i2 = p1l.x(false);
        }
        n1l.z zVar2 = new n1l.z();
        zVar2.v(0);
        zVar2.e(i);
        zVar2.d(i2);
        zVar2.w(false);
        zVar2.c(wVar.u);
        zVar2.f(wVar.c);
        zVar2.b(wVar.d);
        zVar2.x(wVar.e);
        zVar2.y(wVar.f);
        zVar2.u(wVar.h);
        zVar2.a(wVar.g);
        if (s1l.v().w(wVar.z, zVar, zVar2.z())) {
            return;
        }
        String z2 = m1l.z(wVar.z.uri());
        hrp.d("NetworkClient", "ensureSend failed" + z2);
        AppExecutors.g().a(TaskType.NETWORK, new y(z2, u4mVar));
    }

    public static enh x() {
        if (y == null) {
            synchronized (enh.class) {
                try {
                    if (y == null) {
                        y = new enh();
                    }
                } finally {
                }
            }
        }
        return y;
    }

    private static int y(int i, qqa qqaVar) {
        boolean z2 = false;
        if (i != 2) {
            if (i == 3) {
                if (!guj.a().c(qqaVar.uri())) {
                    return 3;
                }
            } else if (i == 0) {
                try {
                    zra Z = vbs.Z();
                    if (Z != null) {
                        z2 = Z.isConnected();
                    }
                } catch (RemoteException | YYServiceUnboundException unused) {
                }
                if (!z2 && guj.a().c(qqaVar.uri())) {
                }
            } else if (i != 1 || !guj.a().c(qqaVar.uri())) {
            }
            return 2;
        }
        try {
            zra Z2 = vbs.Z();
            if (Z2 != null) {
                z2 = Z2.isConnected();
            }
        } catch (RemoteException | YYServiceUnboundException unused2) {
        }
        if (!z2) {
            return 3;
        }
        return 1;
    }

    static void z(enh enhVar, w wVar, Exception exc, int i, u4m u4mVar) {
        int i2;
        enhVar.getClass();
        if (!wVar.w && ((1 == (i2 = wVar.y) && 2 == wVar.f12824x) || (i2 == 0 && 1 == wVar.f12824x))) {
            wVar.w = true;
            if (i2 == 1) {
                wVar.y = 2;
            }
            if (wVar.y == 0) {
                wVar.y = 3;
            }
            if (y(wVar.y, wVar.z) != 3) {
                enhVar.a(wVar, u4mVar);
                return;
            }
        }
        u4mVar.onFail(exc, i);
    }

    public final <P extends qqa, V extends k5b> void u(int i, P p, boolean z2, boolean z3, u4m<V> u4mVar) {
        int i2 = n1l.j;
        v(i, p, z2, z3, 0, 0, (byte) -1, false, 0, false, false, u4mVar);
    }

    public final <P extends qqa, V extends k5b> void v(int i, P p, boolean z2, boolean z3, int i2, int i3, byte b, boolean z4, int i4, boolean z5, boolean z6, u4m<V> u4mVar) {
        w<P> wVar = new w<>();
        wVar.z = p;
        wVar.y = i;
        wVar.v = z2;
        wVar.u = z3;
        wVar.a = i2;
        wVar.b = i3;
        wVar.c = b;
        wVar.d = z4;
        wVar.e = i4;
        wVar.f = z5;
        wVar.g = z6;
        int z7 = f7e.z(p);
        if (z7 > 0) {
            int i5 = (z7 << 8) | 29;
            if (wVar.h == null) {
                wVar.h = new HashMap();
            }
            HashMap hashMap = wVar.h;
            int i6 = n1l.j;
            hashMap.put((short) 1, String.valueOf(i5));
        }
        a(wVar, u4mVar);
    }

    public final <P extends qqa, V extends k5b> void w(int i, P p, u4m<V> u4mVar) {
        u(i, p, false, false, u4mVar);
    }
}

~~~

### video/like/s1l.java
~~~java
package video.like;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import sg.bigo.titan.y;
import video.like.n1l;

@Deprecated
/* loaded from: classes6.dex */
public final class s1l {
    private static volatile s1l w;
    private y.C1237y z;
    private CopyOnWriteArrayList<l8l> y = new CopyOnWriteArrayList<>();

    /* renamed from: x, reason: collision with root package name */
    private CopyOnWriteArrayList<l8l> f18504x = new CopyOnWriteArrayList<>();

    final class z implements Runnable {
        final /* synthetic */ ArrayList y;
        final /* synthetic */ ArrayList z;

        z(ArrayList arrayList, ArrayList arrayList2) {
            this.z = arrayList;
            this.y = arrayList2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            s1l s1lVar;
            Iterator it = this.z.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                s1lVar = s1l.this;
                if (!hasNext) {
                    break;
                }
                s1lVar.z.p((l8l) it.next());
            }
            Iterator it2 = this.y.iterator();
            while (it2.hasNext()) {
                s1lVar.z.e((l8l) it2.next());
            }
        }
    }

    private s1l() {
    }

    public static s1l v() {
        if (w == null) {
            synchronized (s1l.class) {
                try {
                    if (w == null) {
                        w = new s1l();
                    }
                } finally {
                }
            }
        }
        return w;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(qtd qtdVar, l91 l91Var) {
        this.z = (y.C1237y) qtdVar;
        CopyOnWriteArrayList<l8l> copyOnWriteArrayList = this.y;
        int size = copyOnWriteArrayList.size();
        CopyOnWriteArrayList<l8l> copyOnWriteArrayList2 = this.f18504x;
        if (size > 0 || copyOnWriteArrayList2.size() > 0) {
            ArrayList arrayList = new ArrayList(copyOnWriteArrayList);
            ArrayList arrayList2 = new ArrayList(copyOnWriteArrayList2);
            copyOnWriteArrayList.clear();
            copyOnWriteArrayList2.clear();
            ((m91) l91Var).z(new z(arrayList, arrayList2));
        }
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final void b(q9j q9jVar, t4m t4mVar) {
        n1l.z zVar = new n1l.z();
        zVar.v(5);
        zVar.e(bds.z(false));
        zVar.d(2);
        n1l z2 = zVar.z();
        ?? r1 = this.z;
        if (r1 != 0) {
            r1.m(q9jVar, t4mVar, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final void c(l8l l8lVar) {
        ?? r0 = this.z;
        if (r0 != 0) {
            r0.p(l8lVar);
        } else {
            this.y.add(l8lVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final void d() {
        ?? r0 = this.z;
        if (r0 != 0) {
            r0.i(1604125);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final void e(int i, int i2) {
        ?? r0 = this.z;
        if (r0 != 0) {
            r0.f(i, i2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final void f(k5b k5bVar) {
        ?? r0 = this.z;
        if (r0 != 0) {
            r0.C(k5bVar, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final void g(l8l l8lVar) {
        ?? r0 = this.z;
        if (r0 != 0) {
            r0.e(l8lVar);
        } else {
            this.f18504x.add(l8lVar);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final int u() {
        ?? r0 = this.z;
        if (r0 != 0) {
            return r0.g();
        }
        return 0;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public final <E extends k5b> boolean w(k5b k5bVar, t4m<E> t4mVar, n1l n1lVar) {
        ?? r0 = this.z;
        if (r0 != 0) {
            return r0.m(k5bVar, t4mVar, n1lVar);
        }
        return false;
    }

    @Deprecated
    public final boolean x(k5b k5bVar, t4m t4mVar, int i, int i2, boolean z2) {
        int i3 = n1l.j;
        n1l.z zVar = new n1l.z();
        zVar.v(0);
        zVar.e(i);
        zVar.d(i2);
        zVar.w(false);
        zVar.c(z2);
        zVar.f((byte) -1);
        return w(k5bVar, t4mVar, zVar.z());
    }

    @Deprecated
    public final <E extends k5b> boolean y(k5b k5bVar, t4m<E> t4mVar) {
        return x(k5bVar, t4mVar, bds.z(false), 2, false);
    }
}

~~~

### sg/bigo/live/manager/video/l.java
~~~java
package sg.bigo.live.manager.video;

import com.yy.sdk.module.videocommunity.data.MusicMagicMaterial;
import java.util.List;
import video.like.enh;
import video.like.q0i;
import video.like.sio;
import video.like.wpi;

/* loaded from: classes3.dex */
final class l implements q0i.z<List<MusicMagicMaterial>> {
    final /* synthetic */ wpi z;

    l(wpi wpiVar) {
        this.z = wpiVar;
    }

    @Override // video.like.jh
    /* renamed from: call */
    public final void mo616call(Object obj) {
        enh.x().w(1, this.z, new k(this, (sio) obj));
    }
}

~~~

### sg/bigo/live/community/mediashare/puller/e0.java
~~~java
package sg.bigo.live.community.mediashare.puller;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import m.x.common.pdata.VideoPost;
import org.jetbrains.annotations.NotNull;
import sg.bigo.live.community.mediashare.personalpage.UserLikeVideosListFragment;
import sg.bigo.live.community.mediashare.puller.l;
import sg.bigo.live.community.mediashare.puller.s0;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.uid.Uid;
import video.like.b0d;
import video.like.gh6;
import video.like.hrp;
import video.like.oeg;
import video.like.vy7;

/* loaded from: classes7.dex */
public final class e0 extends j<VideoPost> implements l.z<VideoPost> {
    public static final /* synthetic */ int n = 0;
    private long j;

    @NonNull
    private Uid k = Uid.invalidUid();
    private oeg l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private l<VideoPost> f7676m;

    public interface y {
    }

    final class z implements b0d {
        final /* synthetic */ s0.b y;
        final /* synthetic */ boolean z;

        z(boolean z, s0.b bVar) {
            this.z = z;
            this.y = bVar;
        }

        @Override // video.like.b0d
        public final void y(int i) {
            e0.this.P(i, this.y, this.z);
        }

        /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
        @Override // video.like.b0d
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void z(byte b, ArrayList arrayList, HashMap hashMap) {
            byte b2;
            byte b3;
            e0 e0Var;
            if (hashMap != null && !hashMap.isEmpty()) {
                boolean z = false;
                try {
                    String str = (String) hashMap.get("likelist_mode");
                    b3 = !TextUtils.isEmpty(str) ? Byte.parseByte(str) : (byte) 0;
                    try {
                        String str2 = (String) hashMap.get("has_like_video");
                        if (!TextUtils.isEmpty(str2)) {
                            if (Byte.parseByte(str2) != 0) {
                                z = true;
                            }
                        }
                    } catch (NumberFormatException e) {
                        b2 = b3;
                        e = e;
                        int i = e0.n;
                        hrp.w("e0", "onKKBatchGetVideoPostSucceed", e);
                        b3 = b2;
                        e0Var = e0.this;
                        if (e0Var.l != null) {
                        }
                        e0.u0(e0.this, arrayList, hashMap, ABSettingsConsumer.C1(), this.z, this.y);
                    }
                } catch (NumberFormatException e2) {
                    e = e2;
                    b2 = 0;
                }
                e0Var = e0.this;
                if (e0Var.l != null) {
                    UserLikeVideosListFragment.initPuller$lambda$0((UserLikeVideosListFragment) ((oeg) e0Var.l).y, b3, z);
                }
            }
            e0.u0(e0.this, arrayList, hashMap, ABSettingsConsumer.C1(), this.z, this.y);
        }
    }

    static void u0(e0 e0Var, ArrayList arrayList, HashMap hashMap, int i, boolean z2, s0.b bVar) {
        if (e0Var.f7676m == null) {
            e0Var.f7676m = new l<>(e0Var, 15, i);
        }
        e0Var.f7676m.v(arrayList, hashMap, z2, bVar, new f0(e0Var, new AtomicBoolean(z2), bVar));
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void A() {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final <R> void c(boolean z2, R r2, @Nullable s0.b bVar) {
        throw new UnsupportedOperationException("Not implemented!");
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final void d(boolean z2, @Nullable s0.b bVar) {
        if (z2) {
            this.j = 0L;
        }
        vy7.z.getClass();
        vy7.z.u();
        v0(z2, bVar, this.j, new z(z2, bVar));
    }

    @Override // sg.bigo.live.community.mediashare.puller.j, sg.bigo.live.community.mediashare.puller.s0
    protected final void g0() {
        super.g0();
        this.j = 0L;
        this.k = Uid.invalidUid();
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void h0() {
    }

    public final void v0(boolean z2, @Nullable s0.b bVar, long j, @Nullable b0d b0dVar) {
        try {
            sg.bigo.live.manager.video.x.W(false, this.k, (byte) 1, false, 30, j, null, null, null, b0dVar);
        } catch (YYServiceUnboundException unused) {
            P(9, bVar, z2);
        }
    }

    public final void w0(oeg oegVar) {
        this.l = oegVar;
    }

    public final void x0(@NotNull Uid uid) {
        gh6.f(uid, "uid can not be null");
        this.k = uid;
    }
}

~~~

### m/x/common/pdata/VideoPost.java
~~~java
package m.x.common.pdata;

import android.os.Parcel;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.facebook.appevents.q;
import com.google.gson.reflect.TypeToken;
import com.yy.sdk.module.videocommunity.data.HotSpotData;
import com.yy.sdk.module.videocommunity.data.LiveSimpleItem;
import com.yy.sdk.module.videocommunity.data.PostEventInfo;
import com.yy.sdk.protocol.userinfo.UserRelationType;
import com.yy.sdk.protocol.videocommunity.AtInfo;
import com.yy.sdk.protocol.videocommunity.DuetV2Info;
import com.yy.sdk.protocol.videocommunity.VideoComment;
import com.yy.sdk.protocol.videocommunity.VideoLike;
import com.yy.sdk.protocol.videocommunity.snsmsg.KKMsgAttriMapInfo;
import com.yysdk.mobile.vpsdk.Log;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import m.x.common.utils.app.PendantUtils;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.core.apicache.GsonHelper;
import sg.bigo.live.produce.publish.MediaShareDataUtils;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.live.storage.x;
import sg.bigo.live.uid.Uid;
import sg.bigo.svcapi.proto.InvalidProtocolData;
import video.like.b1l;
import video.like.ceq;
import video.like.cyc;
import video.like.f5n;
import video.like.h1l;
import video.like.hre;
import video.like.hrp;
import video.like.i7r;
import video.like.jfr;
import video.like.ms4;
import video.like.r23;
import video.like.tjf;
import video.like.u7e;
import video.like.vwm;
import video.like.wer;
import video.like.xyc;

/* loaded from: classes8.dex */
public final class VideoPost extends IProtocolCompat32.y implements f5n, cyc {
    public int A;
    public byte D;
    public List<AtInfo> E;
    public String G;
    public String H;
    public int I;
    public boolean J;
    private boolean K;
    private boolean L;
    public i7r M;

    @Nullable
    public hre N;
    private String O;

    @Nullable
    public Map<String, PostEventInfo> P;
    public long R;
    private int S;
    private boolean T;
    private long U;
    private boolean V;
    public int b;
    public int c;
    public int d;
    public long f;
    public String g;
    public String h;
    public String i;
    public String j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public String f6372m;
    public int q;

    /* renamed from: r, reason: collision with root package name */
    public int f6373r;

    /* renamed from: s, reason: collision with root package name */
    public int f6374s;
    public int t;
    public int u;
    public byte v;
    public int w;

    /* renamed from: x, reason: collision with root package name */
    public String f6375x;
    public long z;
    public Uid y = Uid.invalidUid();
    public ArrayList n = new ArrayList();
    public ArrayList o = new ArrayList();
    public ArrayList p = new ArrayList();
    public HashMap<Short, String> B = new HashMap<>();
    public HashMap<Short, Integer> C = new HashMap<>();
    public boolean F = false;
    private long Q = -1;

    public VideoPost() {
        new ArrayList();
        this.S = 0;
        this.T = false;
        this.U = 0L;
        this.V = false;
    }

    private void a(String str) {
        if (TextUtils.isEmpty(str) || !wer.z() || this.F) {
            return;
        }
        String z = jfr.z(str);
        if (TextUtils.isEmpty(z)) {
            return;
        }
        this.i = z;
        this.F = true;
    }

    public static boolean n0(int i) {
        return i == 2 || i == 3;
    }

    public static boolean u0(byte b) {
        return b == 10 || b == 11 || b == 12;
    }

    public final String A() {
        HashMap<Short, String> hashMap = this.B;
        return (hashMap.size() <= 0 || !hashMap.containsKey((short) 64)) ? "" : hashMap.get((short) 64);
    }

    public final boolean A0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 51) && (num = hashMap.get((short) 51)) != null && num.intValue() == 1;
    }

    public final int B() {
        if (TextUtils.isEmpty(this.f6372m)) {
            hrp.x("ViewPost", "getMusicStart: Empty option data");
            return -1;
        }
        try {
            return new JSONObject(this.f6372m).optInt("music_start", -1);
        } catch (JSONException e) {
            hrp.w("ViewPost", "getMusicStart failed. option data = " + this.f6372m, e);
            return -1;
        }
    }

    public final boolean B0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 52) && (num = hashMap.get((short) 52)) != null && num.intValue() == 1;
    }

    public final String C() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 21)) {
            String str = hashMap.get((short) 21);
            if (!TextUtils.isEmpty(str)) {
                try {
                    return new JSONObject(str).optString("owner_name", "");
                } catch (JSONException unused) {
                }
            }
        }
        return "";
    }

    public final boolean C0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 65) && (num = hashMap.get((short) 65)) != null && num.intValue() == 1;
    }

    public final int D() {
        String E = E();
        if (TextUtils.isEmpty(E)) {
            return 0;
        }
        try {
            String optString = new JSONObject(E).optString("duetV2_count");
            if (TextUtils.isEmpty(optString)) {
                return 0;
            }
            return Integer.parseInt(optString);
        } catch (Exception e) {
            hrp.w("ViewPost", "getOriginVideoDuetCount", e);
            return 0;
        }
    }

    public final boolean D0() {
        try {
            Integer num = this.C.get((short) 28);
            if (num != null) {
                return num.intValue() == 1;
            }
            return false;
        } catch (NumberFormatException e) {
            tjf.x("ViewPost", "top video error " + e.getMessage());
            return false;
        }
    }

    public final String E() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0) {
            return hashMap.get((short) 53);
        }
        return null;
    }

    public final boolean E0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 54) && (num = hashMap.get((short) 54)) != null && num.intValue() == 1;
    }

    public final String F() {
        HashMap<Short, String> hashMap = this.B;
        return (hashMap.size() <= 0 || !hashMap.containsKey((short) 33)) ? "" : PendantUtils.z(hashMap.get((short) 33));
    }

    public final boolean F0() {
        return G0() && E0();
    }

    @Nullable
    public final String G() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0) {
            return hashMap.get((short) 74);
        }
        return null;
    }

    public final boolean G0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 53) && (num = hashMap.get((short) 53)) != null && num.intValue() == 1;
    }

    public final synchronized Map<String, PostEventInfo> H() {
        try {
            Map map = null;
            if (m0()) {
                if (this.P == null) {
                    HashMap<Short, String> hashMap = this.B;
                    if (!hashMap.isEmpty()) {
                        map = Collections.emptyMap();
                    }
                    this.P = PostEventInfo.getLongContentPostEventInfo(hashMap, map);
                }
            } else if (this.P == null) {
                HashMap<Short, String> hashMap2 = this.B;
                if (!hashMap2.isEmpty()) {
                    map = Collections.emptyMap();
                }
                this.P = PostEventInfo.getPostEventInfo(hashMap2, (Map<String, PostEventInfo>) map);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.P;
    }

    public final void H0() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 15)) {
            hashMap.remove((short) 15);
        }
        this.O = "";
    }

    @Nullable
    public final String I() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0) {
            return hashMap.get((short) 72);
        }
        return null;
    }

    public final void I0(int i) {
        this.C.put((short) 14, Integer.valueOf(i));
    }

    public final int J() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 11)) {
            String str = hashMap.get((short) 11);
            if (!TextUtils.isEmpty(str)) {
                try {
                    return new JSONObject(str).optInt("music_id", 0);
                } catch (Exception unused) {
                }
            }
        }
        return 0;
    }

    public final void J0() {
        HashMap<Short, Integer> hashMap = this.C;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 5)) {
            this.q = 0;
        } else {
            Integer num = hashMap.get((short) 5);
            this.q = num != null ? num.intValue() : 0;
        }
    }

    public final String K() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 11)) {
            return null;
        }
        String str = hashMap.get((short) 11);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString("music_name");
        } catch (JSONException unused) {
            return null;
        }
    }

    public final void K0(boolean z) {
        this.C.put((short) 28, Integer.valueOf(z ? 1 : 0));
    }

    public final String L() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 11)) {
            return null;
        }
        String str = hashMap.get((short) 11);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str).optString("thumbnail_pic");
        } catch (Exception unused) {
            return null;
        }
    }

    public final void L0(Boolean bool) {
        if (this.J != bool.booleanValue()) {
            this.I = r() + (bool.booleanValue() ? 1 : -1);
            this.J = bool.booleanValue();
            HashMap<Short, Integer> hashMap = this.C;
            hashMap.put((short) 57, Integer.valueOf(this.I));
            hashMap.put((short) 58, Integer.valueOf(bool.booleanValue() ? 1 : 0));
        }
    }

    @Nullable
    public final String M() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0) {
            return hashMap.get((short) 0);
        }
        return null;
    }

    public final void M0(Boolean bool) {
        if (bool.booleanValue() != this.K) {
            this.C.put((short) 72, Integer.valueOf(bool.booleanValue() ? 1 : 0));
            this.K = bool.booleanValue();
        }
    }

    public final int N() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 14) || (num = hashMap.get((short) 14)) == null) {
            return 983055;
        }
        return num.intValue();
    }

    public final void N0(Boolean bool) {
        if (bool.booleanValue() != this.L) {
            this.C.put((short) 73, Integer.valueOf(bool.booleanValue() ? 1 : 0));
            this.L = bool.booleanValue();
        }
    }

    public final long O() {
        long j = this.Q;
        if (j != -1) {
            return j;
        }
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 35)) {
            try {
                this.Q = xyc.b(new JSONObject(hashMap.get((short) 35)), "wdbean_total", 0L);
            } catch (JSONException e) {
                tjf.x("ViewPost", "getRewardIncome error" + e);
                return 0L;
            }
        }
        return this.Q;
    }

    public final void O0(int i) {
        HashMap<Short, Integer> hashMap = this.C;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 68)) {
            return;
        }
        this.u = U() + i;
        hashMap.put((short) 68, Integer.valueOf(this.u));
    }

    public final long P() {
        if (Uid.notNullEqual(this.y, x.z())) {
            return 0L;
        }
        if (!this.V) {
            HashMap<Short, String> hashMap = this.B;
            if (hashMap.size() > 0 && hashMap.containsKey((short) 22)) {
                try {
                    this.U = xyc.b(new JSONObject(hashMap.get((short) 22)), LiveSimpleItem.KEY_STR_ROOM_ID, 0L);
                } catch (JSONException unused) {
                }
            }
            this.V = true;
        }
        return this.U;
    }

    public final int Q() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 22)) {
            try {
                return xyc.u("roomType", 0, new JSONObject(hashMap.get((short) 22)));
            } catch (JSONException unused) {
            }
        }
        return 0;
    }

    public final String R() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 21)) {
            String str = hashMap.get((short) 21);
            if (!TextUtils.isEmpty(str)) {
                try {
                    return new JSONObject(str).optString("avatar", "");
                } catch (JSONException unused) {
                }
            }
        }
        return "";
    }

    public final long S() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 21)) {
            return 0L;
        }
        String str = hashMap.get((short) 21);
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.valueOf(new JSONObject(str).optString(DuetV2Info.KEY_JSON_SOUND_ID, "0")).longValue();
        } catch (Exception unused) {
            return 0L;
        }
    }

    public final String T() {
        HashMap<Short, String> hashMap = this.B;
        return (hashMap.isEmpty() || !hashMap.containsKey((short) 83)) ? "" : hashMap.get((short) 83);
    }

    public final int U() {
        HashMap<Short, Integer> hashMap = this.C;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 68)) {
            try {
                Integer num = hashMap.get((short) 68);
                if (num == null) {
                    return 0;
                }
                this.u = num.intValue();
                return num.intValue();
            } catch (NumberFormatException e) {
                hrp.w("ViewPost", "getSuperLikeCount", e);
            }
        }
        return 0;
    }

    public final String V() {
        HashMap<Short, String> hashMap = this.B;
        return ceq.y((hashMap.size() <= 0 || !hashMap.containsKey((short) 32)) ? "" : hashMap.get((short) 32));
    }

    public final String W() {
        HashMap<Short, String> hashMap = this.B;
        if (u7e.x(hashMap) || !hashMap.containsKey((short) 36)) {
            return null;
        }
        return hashMap.get((short) 36);
    }

    public final String X() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0) {
            return hashMap.get((short) 60);
        }
        return null;
    }

    public final String Y() {
        String str = this.O;
        return (str == null || str.isEmpty()) ? "DF" : this.O;
    }

    public final String Z() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 12)) {
            return null;
        }
        return hashMap.get((short) 12);
    }

    public final boolean a0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 60) && (num = hashMap.get((short) 60)) != null && num.intValue() == 1;
    }

    public final boolean b0() {
        Map<String, PostEventInfo> H = H();
        if (u7e.x(H)) {
            return false;
        }
        Iterator<PostEventInfo> it = H.values().iterator();
        while (it.hasNext()) {
            if (it.next().isSuperTopic()) {
                return true;
            }
        }
        return false;
    }

    public final List<AtInfo> c() {
        boolean m0 = m0();
        HashMap<Short, String> hashMap = this.B;
        if (m0) {
            if (hashMap.size() <= 0 || !hashMap.containsKey((short) 66)) {
                return null;
            }
            return AtInfo.toAtInfo(hashMap.get((short) 66));
        }
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 17)) {
            return null;
        }
        return AtInfo.toAtInfo(hashMap.get((short) 17));
    }

    public final boolean c0() {
        HashMap<Short, Integer> hashMap = this.C;
        if (!hashMap.containsKey((short) 46)) {
            return false;
        }
        try {
            Integer num = hashMap.get((short) 46);
            if (num != null) {
                return num.intValue() == 1;
            }
        } catch (NumberFormatException e) {
            hrp.w("ViewPost", "hasExternalLink", e);
        }
        return false;
    }

    public final List<String> d() {
        ArrayList arrayList = new ArrayList();
        HashMap<Short, String> hashMap = this.B;
        if (hashMap == null) {
            return arrayList;
        }
        try {
            return (hashMap.isEmpty() || !hashMap.containsKey((short) 62)) ? arrayList : (List) GsonHelper.z().fromJson(hashMap.get((short) 62), new TypeToken<List<String>>() { // from class: m.x.common.pdata.VideoPost.1
            }.getType());
        } catch (Exception unused) {
            hrp.x("ViewPost", "getAtlasUrls failed");
            return arrayList;
        }
    }

    public final void d0(long j) {
        hrp.z("ViewPost", "increaseCurRewardIncome=" + j);
        long j2 = this.Q;
        if (j2 == -1 || j <= 0) {
            return;
        }
        this.Q = j2 + j;
    }

    public final int e() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        if (hashMap.isEmpty() || !hashMap.containsKey((short) 74) || (num = hashMap.get((short) 74)) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final boolean e0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 67) && (num = hashMap.get((short) 67)) != null && num.intValue() == 1;
    }

    public final boolean f() {
        if (this.D != 6) {
            return true;
        }
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 41) && hashMap.get((short) 41).intValue() == 1;
    }

    public final boolean f0() {
        return this.v == 5;
    }

    @Nullable
    public final CollectionInfo g() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 69)) {
            try {
                return (CollectionInfo) GsonHelper.z().fromJson(hashMap.get((short) 69), CollectionInfo.class);
            } catch (Exception e) {
                q.z(e, "getCollectionInfo error:", "ViewPost");
            }
        }
        return null;
    }

    public final boolean g0() {
        try {
            Integer num = this.C.get((short) 25);
            if (num == null || num.intValue() == 2) {
                return false;
            }
            return num.intValue() == 3 ? false : false;
        } catch (NumberFormatException e) {
            hrp.x("ViewPost", "get block relation " + e.getMessage());
            return false;
        }
    }

    public final int getDuration() {
        if (!this.T) {
            if (TextUtils.isEmpty(this.f6372m)) {
                hrp.x("ViewPost", "Empty option data");
            } else {
                try {
                    this.S = new JSONObject(this.f6372m).optInt("dur");
                } catch (JSONException e) {
                    hrp.w("ViewPost", "Parse option data failed. option_data = " + this.f6372m, e);
                }
            }
            this.T = true;
        }
        return this.S;
    }

    public final String getOriginSoundName() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 21)) {
            String str = hashMap.get((short) 21);
            if (!TextUtils.isEmpty(str)) {
                try {
                    return new JSONObject(str).optString("sound_name", "");
                } catch (JSONException unused) {
                }
            }
        }
        return "";
    }

    public final String getUserAuthJson() {
        HashMap<Short, String> hashMap = this.B;
        return (hashMap.size() <= 0 || !hashMap.containsKey((short) 32)) ? "" : hashMap.get((short) 32);
    }

    public final UserRelationType getUserRelationType() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 19)) {
            return null;
        }
        return UserRelationType.toUserRelationType(hashMap.get((short) 19));
    }

    public final long h() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.isEmpty()) {
            return 0L;
        }
        String str = hashMap.get((short) 47);
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            Log.e("ViewPost", "getCommodityId", e);
            return 0L;
        }
    }

    public final boolean h0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 70) && (num = hashMap.get((short) 70)) != null && num.intValue() == 1;
    }

    public final String i() {
        return this.O;
    }

    public final boolean i0() {
        String E = E();
        if (!TextUtils.isEmpty(E)) {
            try {
                String optString = new JSONObject(E).optString("is_show");
                if (TextUtils.isEmpty(optString)) {
                    return true;
                }
                return "1".equals(optString);
            } catch (Exception e) {
                hrp.w("ViewPost", "isEnableDuetShow", e);
            }
        }
        return true;
    }

    public final String j() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 16)) {
            return null;
        }
        return hashMap.get((short) 16);
    }

    public final boolean j0() {
        HashMap<Short, Integer> hashMap = this.C;
        boolean z = false;
        if (hashMap.size() > 0 && hashMap.containsKey((short) 58)) {
            Integer num = hashMap.get((short) 58);
            if (num != null && num.intValue() == 1) {
                z = true;
            }
            this.J = z;
        }
        return z;
    }

    public final String k() {
        HashMap<Short, String> hashMap = this.B;
        return (hashMap == null || hashMap.isEmpty() || !hashMap.containsKey((short) 23)) ? "" : hashMap.get((short) 23);
    }

    public final boolean k0() {
        return this.f != 0;
    }

    public final String l() {
        ArrayList arrayList = this.n;
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return (String) this.n.get(0);
    }

    public final boolean l0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 59) && (num = hashMap.get((short) 59)) != null && num.intValue() == 1;
    }

    public final Uid m() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 55)) {
            return null;
        }
        String str = hashMap.get((short) 55);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            String optString = new JSONObject(str).optString("owner_uid");
            if (TextUtils.isEmpty(optString)) {
                return null;
            }
            return Uid.from(optString);
        } catch (JSONException e) {
            hrp.w("ViewPost", "getDuetOriOwnerUid error", e);
            return null;
        }
    }

    public final boolean m0() {
        return !TextUtils.isEmpty(A());
    }

    @Override // video.like.o2g
    public final ByteBuffer marshall(ByteBuffer byteBuffer) {
        throw new UnsupportedOperationException();
    }

    public final long n() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 24)) {
            return 0L;
        }
        String str = hashMap.get((short) 24);
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        try {
            String optString = new JSONObject(str).optString("duetV2_id");
            if (TextUtils.isEmpty(optString)) {
                return 0L;
            }
            return Long.parseLong(optString);
        } catch (JSONException unused) {
            return 0L;
        }
    }

    @Nullable
    public final String o() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 55)) {
            return null;
        }
        return hashMap.get((short) 55);
    }

    public final boolean o0() {
        return S() != 0;
    }

    @Nullable
    public final String p() {
        HashMap<Short, String> hashMap = this.B;
        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 24)) {
            return null;
        }
        return hashMap.get((short) 24);
    }

    public final boolean p0() {
        return n() == 0;
    }

    public final String q() {
        if (TextUtils.isEmpty(this.f6372m)) {
            hrp.x("ViewPost", "getVideoEndingId: Empty option data");
            return "";
        }
        try {
            return new JSONObject(this.f6372m).optString(MediaShareDataUtils.ExtendData.KEY_ENDING_ID, "");
        } catch (Exception e) {
            hrp.w("ViewPost", "getVideoEndingId failed. option data = " + this.f6372m, e);
            return "";
        }
    }

    public final boolean q0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 62) && (num = hashMap.get((short) 62)) != null && num.intValue() == 1;
    }

    public final int r() {
        HashMap<Short, Integer> hashMap = this.C;
        if (hashMap.size() <= 0) {
            return 0;
        }
        try {
            Integer num = hashMap.get((short) 57);
            if (num == null) {
                return 0;
            }
            this.I = num.intValue();
            return num.intValue();
        } catch (NumberFormatException e) {
            hrp.w("ViewPost", "getFavouriteCount", e);
            return 0;
        }
    }

    public final boolean r0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 61) && (num = hashMap.get((short) 61)) != null && num.intValue() == 1;
    }

    @Override // video.like.f5n
    public final void readFromParcel(Parcel parcel) {
        this.z = parcel.readLong();
        this.y = (Uid) parcel.readParcelable(Uid.class.getClassLoader());
        this.f6375x = parcel.readString();
        this.w = parcel.readInt();
        this.v = parcel.readByte();
        this.u = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
        this.d = parcel.readInt();
        this.f = parcel.readLong();
        this.g = parcel.readString();
        this.h = parcel.readString();
        this.k = parcel.readInt();
        this.l = parcel.readInt();
        this.f6372m = parcel.readString();
        int readInt = parcel.readInt();
        for (int i = 0; i < readInt; i++) {
            this.n.add(parcel.readString());
        }
        int readInt2 = parcel.readInt();
        for (int i2 = 0; i2 < readInt2; i2++) {
            this.o.add((VideoComment) parcel.readParcelable(VideoComment.class.getClassLoader()));
        }
        int readInt3 = parcel.readInt();
        for (int i3 = 0; i3 < readInt3; i3++) {
            this.p.add((VideoLike) parcel.readParcelable(VideoLike.class.getClassLoader()));
        }
        int readInt4 = parcel.readInt();
        for (int i4 = 0; i4 < readInt4; i4++) {
            this.B.put(Short.valueOf((short) parcel.readInt()), parcel.readString());
        }
        int readInt5 = parcel.readInt();
        for (int i5 = 0; i5 < readInt5; i5++) {
            this.C.put(Short.valueOf((short) parcel.readInt()), Integer.valueOf(parcel.readInt()));
        }
        this.D = parcel.readByte();
        this.F = parcel.readByte() == 1;
        this.G = parcel.readString();
        this.H = parcel.readString();
        this.I = parcel.readInt();
        this.J = parcel.readByte() == 1;
        this.K = parcel.readByte() == 1;
        this.L = parcel.readByte() == 1;
        a(this.h);
    }

    public final byte s() {
        HashMap<Short, Integer> hashMap = this.C;
        if (!hashMap.containsKey((short) 35)) {
            return (byte) 0;
        }
        try {
            Integer num = hashMap.get((short) 35);
            if (num != null) {
                return num.byteValue();
            }
        } catch (NumberFormatException e) {
            hrp.w("ViewPost", "getFollowCardFlag", e);
        }
        return (byte) 0;
    }

    public final boolean s0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 63) && f0() && (num = hashMap.get((short) 63)) != null && num.intValue() == 1;
    }

    @Override // video.like.o2g
    public final int size() {
        throw new UnsupportedOperationException();
    }

    public final HotSpotData t() {
        String str = this.B.get((short) 46);
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("rank");
            if (optInt > 50) {
                return null;
            }
            String optString = jSONObject.optString("ev_id");
            return new HotSpotData(TextUtils.isEmpty(optString) ? 0L : Long.valueOf(optString).longValue(), (byte) jSONObject.optInt("type"), optInt, jSONObject.optString("name"), jSONObject.optString("icon"), (byte) jSONObject.optInt("skip_type"), jSONObject.optString("skip_url"));
        } catch (NumberFormatException | JSONException e) {
            ms4.z(e, new StringBuilder("getHotSpot failed : ex = "), "ViewPost");
            return null;
        }
    }

    public final boolean t0() {
        return P() > 0;
    }

    @NotNull
    public final String toString() {
        return r23.z(new StringBuilder("VP{"), this.z, "}");
    }

    public final boolean u() {
        return (!t0() || x.a() || e0()) ? false : true;
    }

    @Override // video.like.cyc
    public final void unMarshallJson(JSONObject jSONObject) throws JSONException {
        JSONArray optJSONArray;
        JSONArray optJSONArray2;
        JSONArray optJSONArray3;
        if (!jSONObject.isNull("post_id")) {
            this.z = xyc.b(jSONObject, "post_id", 0L);
        }
        if (!jSONObject.isNull(DuetV2Info.KEY_JSON_POSTER_UID)) {
            this.y = Uid.from(jSONObject.optString(DuetV2Info.KEY_JSON_POSTER_UID));
        }
        if (!jSONObject.isNull("nick_name")) {
            this.f6375x = jSONObject.optString("nick_name");
        }
        if (!jSONObject.isNull("post_time")) {
            this.w = jSONObject.optInt("post_time");
        }
        if (!jSONObject.isNull(KKMsgAttriMapInfo.KEY_POST_INFO_POST_TYPE)) {
            this.v = (byte) jSONObject.optInt(KKMsgAttriMapInfo.KEY_POST_INFO_POST_TYPE);
        }
        if (!jSONObject.isNull(KKMsgAttriMapInfo.KEY_POST_INFO_LIKECOUNT)) {
            this.b = jSONObject.optInt(KKMsgAttriMapInfo.KEY_POST_INFO_LIKECOUNT);
        }
        if (!jSONObject.isNull("comment_count")) {
            this.c = jSONObject.optInt("comment_count");
        }
        if (!jSONObject.isNull(vwm.KEY_PLAY_COUNT)) {
            this.d = jSONObject.optInt(vwm.KEY_PLAY_COUNT);
        }
        if (!jSONObject.isNull("likeIdByGetter")) {
            xyc.b(jSONObject, "likeIdByGetter", 0L);
        }
        if (!jSONObject.isNull(KKMsgAttriMapInfo.KEY_POST_INFO_MSGTEXT)) {
            this.g = jSONObject.optString(KKMsgAttriMapInfo.KEY_POST_INFO_MSGTEXT);
        }
        if (!jSONObject.isNull("video_url")) {
            this.h = jSONObject.optString("video_url");
        }
        if (!jSONObject.isNull("video_water_url")) {
            this.j = jSONObject.optString("video_water_url");
        }
        if (!jSONObject.isNull("video_width")) {
            this.k = jSONObject.optInt("video_width");
        }
        if (!jSONObject.isNull("video_height")) {
            this.l = jSONObject.optInt("video_height");
        }
        if (!jSONObject.isNull("option_data")) {
            this.f6372m = jSONObject.optString("option_data");
        }
        if (!jSONObject.isNull("urls") && (optJSONArray3 = jSONObject.optJSONArray("urls")) != null) {
            int length = optJSONArray3.length();
            for (int i = 0; i < length; i++) {
                this.n.add(optJSONArray3.optString(i));
            }
        }
        if (!jSONObject.isNull("comments") && (optJSONArray2 = jSONObject.optJSONArray("comments")) != null) {
            int length2 = optJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                VideoComment videoComment = new VideoComment();
                videoComment.unMarshallJson(optJSONArray2.optJSONObject(i2));
                this.o.add(videoComment);
            }
        }
        if (!jSONObject.isNull("likes") && (optJSONArray = jSONObject.optJSONArray("likes")) != null) {
            int length3 = optJSONArray.length();
            for (int i3 = 0; i3 < length3; i3++) {
                VideoLike videoLike = new VideoLike();
                videoLike.unMarshallJson(optJSONArray.optJSONObject(i3));
                this.p.add(videoLike);
            }
        }
        if (!jSONObject.isNull("sharesCount")) {
            this.q = jSONObject.optInt("sharesCount");
        }
        if (!jSONObject.isNull("saveCount")) {
            this.f6373r = jSONObject.optInt("saveCount");
        }
        if (!jSONObject.isNull("eventPostsCount")) {
            this.t = jSONObject.optInt("eventPostsCount");
        }
        if (!jSONObject.isNull("eventFansCount")) {
            this.A = jSONObject.optInt("eventFansCount");
        }
        if (!jSONObject.isNull("mapStrAttr")) {
            xyc.c(jSONObject, "mapStrAttr", this.B, Short.class, String.class);
        }
        if (!jSONObject.isNull("mapIntAttr")) {
            xyc.c(jSONObject, "mapIntAttr", this.C, Short.class, Integer.class);
        }
        if (!jSONObject.isNull(KKMsgAttriMapInfo.KEY_POST_INFO_CHECK_STATUS)) {
            this.D = (byte) jSONObject.optInt(KKMsgAttriMapInfo.KEY_POST_INFO_CHECK_STATUS);
        }
        a(this.h);
    }

    @Override // video.like.o2g
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        this.z = byteBuffer.getLong();
        this.y = IProtocolCompat32.E(byteBuffer, is64());
        this.f6375x = b1l.z(byteBuffer);
        this.w = byteBuffer.getInt();
        this.v = byteBuffer.get();
        this.b = byteBuffer.getInt();
        this.c = byteBuffer.getInt();
        this.d = byteBuffer.getInt();
        this.f = byteBuffer.getLong();
        this.g = b1l.z(byteBuffer);
        this.h = b1l.z(byteBuffer);
        this.k = byteBuffer.getInt();
        this.l = byteBuffer.getInt();
        this.f6372m = b1l.z(byteBuffer);
        h1l.h(byteBuffer, this.n, String.class);
        IProtocolCompat32.I(byteBuffer, this.o, VideoComment.class, is64());
        IProtocolCompat32.I(byteBuffer, this.p, VideoLike.class, is64());
        HashMap<Short, String> hashMap = this.B;
        h1l.i(byteBuffer, hashMap, Short.class, String.class);
        h1l.i(byteBuffer, this.C, Short.class, Integer.class);
        this.D = byteBuffer.get();
        a(this.h);
        if (hashMap.size() > 0 && hashMap.containsKey((short) 15)) {
            this.O = hashMap.get((short) 15);
        }
        if (this.O == null) {
            this.O = "";
        }
    }

    public final boolean v0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 69) && (num = hashMap.get((short) 69)) != null && num.intValue() == 1;
    }

    public final boolean w0() {
        Integer num;
        HashMap<Short, Integer> hashMap = this.C;
        return hashMap.size() > 0 && hashMap.containsKey((short) 66) && (num = hashMap.get((short) 66)) != null && num.intValue() == 1;
    }

    @Override // video.like.f5n
    public final void x(Parcel parcel) {
        parcel.writeLong(this.z);
        parcel.writeParcelable(this.y, 0);
        parcel.writeString(this.f6375x);
        parcel.writeInt(this.w);
        parcel.writeByte(this.v);
        parcel.writeInt(this.u);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
        parcel.writeInt(this.d);
        parcel.writeLong(this.f);
        parcel.writeString(this.g);
        parcel.writeString(this.h);
        parcel.writeInt(this.k);
        parcel.writeInt(this.l);
        parcel.writeString(this.f6372m);
        parcel.writeInt(this.n.size());
        Iterator it = this.n.iterator();
        while (it.hasNext()) {
            parcel.writeString((String) it.next());
        }
        ArrayList arrayList = this.o;
        parcel.writeInt(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            parcel.writeParcelable((VideoComment) it2.next(), 0);
        }
        ArrayList arrayList2 = this.p;
        parcel.writeInt(arrayList2.size());
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            parcel.writeParcelable((VideoLike) it3.next(), 0);
        }
        HashMap<Short, String> hashMap = this.B;
        parcel.writeInt(hashMap.size());
        for (Map.Entry<Short, String> entry : hashMap.entrySet()) {
            parcel.writeInt(entry.getKey().shortValue());
            parcel.writeString(entry.getValue());
        }
        HashMap<Short, Integer> hashMap2 = this.C;
        parcel.writeInt(hashMap2.size());
        for (Map.Entry<Short, Integer> entry2 : hashMap2.entrySet()) {
            parcel.writeInt(entry2.getKey().shortValue());
            parcel.writeInt(entry2.getValue().intValue());
        }
        parcel.writeByte(this.D);
        parcel.writeByte(this.F ? (byte) 1 : (byte) 0);
        parcel.writeString(this.G);
        parcel.writeString(this.H);
        parcel.writeInt(this.I);
        parcel.writeByte(this.J ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.K ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.L ? (byte) 1 : (byte) 0);
    }

    public final boolean x0() {
        try {
            Integer num = this.C.get((short) 24);
            if (num != null) {
                return num.intValue() != 0;
            }
        } catch (NumberFormatException e) {
            hrp.w("ViewPost", "isRecommend", e);
        }
        return false;
    }

    public final boolean y0() {
        HashMap<Short, Integer> hashMap = this.C;
        boolean z = false;
        if (!hashMap.isEmpty() && hashMap.containsKey((short) 72)) {
            Integer num = hashMap.get((short) 72);
            if (num != null && num.intValue() == 1) {
                z = true;
            }
            this.K = z;
        }
        return z;
    }

    public final boolean z0() {
        HashMap<Short, Integer> hashMap = this.C;
        boolean z = false;
        if (!hashMap.isEmpty() && hashMap.containsKey((short) 73)) {
            Integer num = hashMap.get((short) 73);
            if (num != null && num.intValue() == 1) {
                z = true;
            }
            this.L = z;
        }
        return z;
    }
}

~~~

### video/like/t9j.java
~~~java
package video.like;

import com.ss.android.ugc.tools.mob.perform.Performance;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.uid.Uid;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes3.dex */
public final class t9j extends i5b implements v8b {
    public int d;
    public byte f;
    public int g;
    public long h;
    public Uid c = Uid.invalidUid();
    public int i = 1;
    public int j = fvj.a();
    public HashSet<String> k = new HashSet<>();
    public HashMap<String, String> l = new HashMap<>();

    @Override // sg.bigo.live.protocol.IProtocolCompat32
    protected final int L() {
        return 828189;
    }

    @Override // video.like.o2g
    public final ByteBuffer marshall(ByteBuffer byteBuffer) {
        A(this.c, byteBuffer);
        byteBuffer.putInt(this.d);
        byteBuffer.put(this.f);
        byteBuffer.putInt(this.g);
        byteBuffer.putLong(this.h);
        byteBuffer.put((byte) 0);
        byteBuffer.putInt(this.i);
        byteBuffer.putInt(this.j);
        h1l.u(byteBuffer, this.k, String.class);
        h1l.a(byteBuffer, this.l, String.class);
        return byteBuffer;
    }

    @Override // video.like.cyc
    public final JSONObject marshallJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        String stringValue = this.c.stringValue();
        if (stringValue == null) {
            stringValue = "";
        }
        jSONObject.put("uid", stringValue);
        String valueOf = String.valueOf(this.d & 4294967295L);
        if (valueOf == null) {
            valueOf = "";
        }
        jSONObject.put("seqId", valueOf);
        String valueOf2 = String.valueOf((int) this.f);
        if (valueOf2 == null) {
            valueOf2 = "";
        }
        jSONObject.put("tabType", valueOf2);
        String valueOf3 = String.valueOf(this.g & 4294967295L);
        if (valueOf3 == null) {
            valueOf3 = "";
        }
        jSONObject.put(Performance.TOOL_PERFORMANCE_COUNT, valueOf3);
        String w = xyc.w(this.h);
        if (w == null) {
            w = "";
        }
        jSONObject.put("last_postId", w);
        String valueOf4 = String.valueOf(0);
        if (valueOf4 == null) {
            valueOf4 = "";
        }
        jSONObject.put("reqFrom", valueOf4);
        String valueOf5 = String.valueOf(this.i & 4294967295L);
        if (valueOf5 == null) {
            valueOf5 = "";
        }
        jSONObject.put("platform", valueOf5);
        String valueOf6 = String.valueOf(this.j & 4294967295L);
        jSONObject.put("clientVersionCode", valueOf6 != null ? valueOf6 : "");
        xyc.z("otherValue", this.l, jSONObject);
        return jSONObject;
    }

    @Override // video.like.k5b
    public final int seq() {
        return this.d;
    }

    @Override // video.like.k5b
    public final void setSeq(int i) {
        this.d = i;
    }

    @Override // sg.bigo.live.protocol.IProtocolCompat32, video.like.o2g
    public final int size() {
        return C() + h1l.x(this.l) + h1l.y(this.k) + super.size() + 26;
    }

    @Override // sg.bigo.live.protocol.IProtocolCompat32
    public final String toString() {
        return "PCS_KKBatchGetVideoPost{uid=" + this.c + ", seqId=" + this.d + ", tabType=" + ((int) this.f) + ", count=" + this.g + ", last_postId=" + this.h + ", reqFrom=0, platform=" + this.i + ", clientVersionCode=" + this.j + '}' + super.toString();
    }

    @Override // video.like.cyc
    public final void unMarshallJson(JSONObject jSONObject) throws JSONException {
    }

    @Override // video.like.o2g
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        throw new UnsupportedOperationException();
    }

    @Override // video.like.v8b
    public final String y() {
        byte b = this.f;
        return b == 0 ? "USER_POST_VIDEO" : b == 1 ? "USER_LIKE_VIDEO" : "";
    }
}

~~~

### video/like/u9j.java
~~~java
package video.like;

import com.ss.android.ugc.tools.mob.perform.Performance;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import m.x.common.pdata.VideoPost;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.uid.Uid;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes3.dex */
public final class u9j extends j5b implements n7b, cyc {
    public int g;
    public byte h;
    private int j;
    public Uid f = Uid.invalidUid();
    public ArrayList i = new ArrayList();
    public HashMap<String, String> k = new HashMap<>();

    @Override // sg.bigo.live.protocol.IProtocolCompat32
    public final int L() {
        return 828445;
    }

    @Override // sg.bigo.live.protocol.y, video.like.o2g
    public final ByteBuffer marshall(ByteBuffer byteBuffer) {
        super.marshall(byteBuffer);
        throw new UnsupportedOperationException();
    }

    @Override // video.like.k5b
    public final int seq() {
        return this.g;
    }

    @Override // video.like.k5b
    public final void setSeq(int i) {
        this.g = i;
    }

    @Override // sg.bigo.live.protocol.y, sg.bigo.live.protocol.IProtocolCompat32, video.like.o2g
    public final int size() {
        super.size();
        throw new UnsupportedOperationException();
    }

    @Override // sg.bigo.live.protocol.y, sg.bigo.live.protocol.IProtocolCompat32
    public final String toString() {
        return "PCS_KKBatchGetVideoPostRes{uid=" + this.f + ", seqId=" + this.g + ", tabType=" + ((int) this.h) + ", posts=" + this.i + ", otherVal=" + this.k + '}' + super.toString();
    }

    @Override // video.like.cyc
    public final void unMarshallJson(JSONObject jSONObject) throws JSONException {
        int optInt = jSONObject.optInt(Performance.TOOL_PERFORMANCE_CODE);
        this.j = optInt;
        if (optInt == 0) {
            JSONObject optJSONObject = jSONObject.optJSONObject("result");
            if (!optJSONObject.isNull("uid")) {
                this.f = Uid.from(jSONObject.optLong("uid"));
            }
            if (!optJSONObject.isNull("seqId")) {
                this.g = (int) xyc.b(optJSONObject, "seqId", 0L);
            }
            if (!optJSONObject.isNull("tabType")) {
                this.h = xyc.v(optJSONObject, "tabType", (byte) 0);
            }
            if (!optJSONObject.isNull("posts")) {
                JSONArray optJSONArray = optJSONObject.optJSONArray("posts");
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    VideoPost videoPost = new VideoPost();
                    videoPost.unMarshallJson(optJSONArray.optJSONObject(i));
                    this.i.add(videoPost);
                }
            }
            if (optJSONObject.isNull("otherVal")) {
                return;
            }
            xyc.c(jSONObject, "otherVal", this.k, String.class, String.class);
        }
    }

    @Override // sg.bigo.live.protocol.y, video.like.o2g
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            super.unmarshall(byteBuffer);
            this.f = D(byteBuffer);
            this.g = byteBuffer.getInt();
            this.h = byteBuffer.get();
            H(byteBuffer, this.i, VideoPost.class);
            if (byteBuffer.hasRemaining()) {
                h1l.i(byteBuffer, this.k, String.class, String.class);
            }
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    @Override // video.like.n7b
    public final boolean x() {
        int i = this.j;
        return i == 0 || 200 == i;
    }
}

~~~

### video/like/guj.java
~~~java
package video.like;

import android.content.Context;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.vk.silentauth.SilentAuthInfo;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yysdk.mobile.vpsdk.utils.RunUtil;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import m.x.common.proto.http.PTHttpException;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.sdk.exchangekey.SignUtil;
import video.like.o8a;

/* loaded from: classes8.dex */
public final class guj {
    private static volatile guj w;

    /* renamed from: x, reason: collision with root package name */
    private Context f13791x;
    private y z = new y();
    private f9a y = new f9a();

    private static class w {
        boolean v;
        o8a.z w;

        /* renamed from: x, reason: collision with root package name */
        x f13792x;
        qqa y;
        String z;

        public w(String str, qqa qqaVar, o8a.z zVar, x xVar) {
            this.z = str;
            this.y = qqaVar;
            this.w = zVar;
            this.f13792x = xVar;
        }
    }

    public interface x {
        void onFailure(Exception exc);

        void onSuccess(String str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class y {
        private boolean y;
        private String z;

        /* renamed from: x, reason: collision with root package name */
        private ArrayList f13793x = new ArrayList();
        private AtomicInteger w = new AtomicInteger();

        y() {
        }

        static void v(y yVar) {
            synchronized (yVar) {
                try {
                    ArrayList arrayList = new ArrayList(yVar.f13793x);
                    yVar.f13793x.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        w wVar = (w) it.next();
                        if (wVar.v) {
                            o8a.y();
                            wVar.w.w = true;
                        }
                        guj.a().v(wVar);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        static void w(y yVar, int i) {
            if (i < 2) {
                if (yVar.y) {
                    return;
                }
                yVar.y = true;
                try {
                    iuj iujVar = new iuj(yVar);
                    mba A = vbs.A();
                    if (A == null) {
                        iujVar.onOpFailed(9);
                    } else {
                        A.id(new z8m(iujVar));
                    }
                    return;
                } catch (RemoteException | Exception unused) {
                    return;
                }
            }
            synchronized (yVar) {
                try {
                    ArrayList arrayList = new ArrayList(yVar.f13793x);
                    yVar.f13793x.clear();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        w wVar = (w) it.next();
                        if (wVar.v) {
                            o8a.y();
                            wVar.w.w = true;
                        }
                        x xVar = wVar.f13792x;
                        if (xVar != null) {
                            xVar.onFailure(new RuntimeException("update token fail"));
                        }
                    }
                } finally {
                }
            }
        }

        public final synchronized void a(w wVar) {
            this.f13793x.add(wVar);
            if (!this.y) {
                this.y = true;
                try {
                    iuj iujVar = new iuj(this);
                    mba A = vbs.A();
                    if (A == null) {
                        iujVar.onOpFailed(9);
                    } else {
                        A.id(new z8m(iujVar));
                    }
                } catch (RemoteException | Exception unused) {
                }
            }
        }

        public final String u() {
            byte[] Cf;
            if (TextUtils.isEmpty(this.z)) {
                try {
                    dhb G = vbs.G();
                    if (G != null && (Cf = G.Cf()) != null) {
                        this.z = new String(Cf);
                    }
                } catch (RemoteException | YYServiceUnboundException unused) {
                }
            }
            return this.z;
        }
    }

    final class z implements ue2 {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ x f13794x;
        final /* synthetic */ w y;
        final /* synthetic */ int z;

        z(int i, w wVar, x xVar) {
            this.z = i;
            this.y = wVar;
            this.f13794x = xVar;
        }

        @Override // video.like.ue2
        public final void onFailure(ge2 ge2Var, IOException iOException) {
            w wVar = this.y;
            guj gujVar = guj.this;
            if (ge2Var != null && !ge2Var.isCanceled()) {
                tjf.w("LikeHttpRequest", "Http request failed uri=" + this.z, iOException);
                o8a.y().w(gujVar.f13791x, wVar.w, iOException, false);
            }
            guj.w(gujVar, wVar.y.uri());
            this.f13794x.onFailure(iOException);
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x005c A[Catch: Exception -> 0x0088, TRY_ENTER, TryCatch #0 {Exception -> 0x0088, blocks: (B:7:0x0021, B:16:0x005c, B:18:0x0060, B:22:0x008a, B:33:0x00b9, B:35:0x00ca, B:36:0x00da), top: B:6:0x0021 }] */
        /* JADX WARN: Removed duplicated region for block: B:23:0x009b A[EXC_TOP_SPLITTER, SYNTHETIC] */
        @Override // video.like.ue2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void onResponse(ge2 ge2Var, m8m m8mVar) {
            int i;
            JSONObject jSONObject;
            guj gujVar = guj.this;
            boolean l0 = m8mVar.l0();
            x xVar = this.f13794x;
            if (!l0) {
                xVar.onFailure(new PTHttpException(m8mVar.o(), m8mVar.m0()));
                return;
            }
            try {
                int o = m8mVar.o();
                String string = m8mVar.x().string();
                hrp.u("LikeHttpRequest", "response body=" + string);
                gujVar.getClass();
                boolean z = false;
                try {
                    jSONObject = new JSONObject(string);
                } catch (Exception unused) {
                }
                if (jSONObject.has(Performance.TOOL_PERFORMANCE_CODE)) {
                    i = jSONObject.getInt(Performance.TOOL_PERFORMANCE_CODE);
                    w wVar = this.y;
                    if (i == 403) {
                        try {
                            JSONObject jSONObject2 = new JSONObject(string);
                            if (jSONObject2.has("error") && jSONObject2.has(Performance.TOOL_PERFORMANCE_CODE)) {
                                if (jSONObject2.has("result")) {
                                    z = true;
                                }
                            }
                        } catch (Exception unused2) {
                        }
                        o8a.y().v(gujVar.f13791x, wVar.w, o, i, !z);
                        if (z) {
                            xVar.onSuccess(string);
                        } else {
                            guj.w(gujVar, this.z);
                            xVar.onFailure(new PTHttpException(o, "response content invalid"));
                        }
                    } else if (wVar.v) {
                        o8a.y().u(gujVar.f13791x, wVar.w);
                        xVar.onFailure(new PTHttpException(o, "token invalid seqId=" + wVar.y.seq()));
                    } else {
                        o8a.y();
                        wVar.w.f16857x = true;
                        wVar.v = true;
                        gujVar.z.a(wVar);
                    }
                }
                i = 0;
                w wVar2 = this.y;
                if (i == 403) {
                }
            } catch (Exception e) {
                xVar.onFailure(e);
            }
        }
    }

    private guj() {
    }

    public static guj a() {
        if (w == null) {
            synchronized (guj.class) {
                try {
                    if (w == null) {
                        w = new guj();
                    }
                } finally {
                }
            }
        }
        return w;
    }

    private static String u(long j, String str, String str2) {
        try {
            String str3 = str + str2 + j;
            byte[] bytes = str3.getBytes("utf-8");
            int i = mnq.u;
            mnq.y(bytes.length, bytes);
            byte[][] bArr = {null};
            RunUtil.safelyRun(new huj(bArr, str3));
            byte[] bArr2 = bArr[0];
            return bArr2 == null ? "" : mnq.y(bArr2.length, bArr2);
        } catch (UnsupportedEncodingException unused) {
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(w wVar) {
        JSONObject jSONObject;
        wVar.y.setSeq(s1l.v().u());
        qqa qqaVar = wVar.y;
        int uri = qqaVar.uri();
        if (wVar.w == null) {
            o8a.y();
            wVar.w = o8a.z(uri == 1537821 ? 1 : uri == 834333 ? 2 : uri == 514583 ? 3 : uri == 518685 ? 4 : uri == 1280541 ? 9 : uri == 1282077 ? 8 : uri == 1792797 ? 10 : uri == 1793309 ? 11 : -1);
        }
        y yVar = this.z;
        String u = yVar.u();
        if (TextUtils.isEmpty(u)) {
            yVar.a(wVar);
            return;
        }
        try {
            jSONObject = new JSONObject();
            String u2 = yVar.u();
            String jSONObject2 = qqaVar.marshallJson().toString();
            long elapsedRealtime = SystemClock.elapsedRealtime();
            jSONObject.put("body", jSONObject2);
            jSONObject.put("fromUid", "" + (yk3.A() & 4294967295L));
            jSONObject.put(SilentAuthInfo.KEY_TOKEN, u2);
            jSONObject.put("token_ext", "");
            jSONObject.put("uri", azc.z(qqaVar.uri()));
            jSONObject.put("ts", String.valueOf(elapsedRealtime));
            jSONObject.put("sign_ver", String.valueOf(SignUtil.getSignVersion()));
            jSONObject.put("sign", u(elapsedRealtime, jSONObject2, u2));
        } catch (YYServiceUnboundException | JSONException unused) {
            jSONObject = null;
        }
        x xVar = wVar.f13792x;
        if (jSONObject == null) {
            xVar.onFailure(new NullPointerException("request can't be null"));
            return;
        }
        StringBuilder sb = new StringBuilder("url=");
        String str = wVar.z;
        sb.append(str);
        sb.append("\nuri=");
        sb.append(qqaVar.uri());
        sb.append("\nseqId=");
        sb.append(qqaVar.seq());
        sb.append("\ntoken=");
        sb.append(u);
        hrp.u("LikeHttpRequest", sb.toString());
        ((sp9) s7n.z(sp9.class)).d().z(h6a.z(str, jSONObject.toString(), wVar.w)).h(new z(uri, wVar, xVar));
    }

    static void w(guj gujVar, int i) {
        gujVar.y.w(i);
    }

    public final void b(Context context) {
        this.f13791x = context;
        this.y.z();
    }

    public final boolean c(int i) {
        return this.y.y(i);
    }

    public final void d(qqa qqaVar, x xVar) {
        if (this.f13791x == null && gn0.w() != null) {
            b(gn0.w());
        }
        if (this.f13791x == null) {
            xVar.onFailure(new NullPointerException("context is null"));
        } else {
            v(new w("https://welogapi.bigo.sg/welog_http2yy_ex", qqaVar, null, xVar));
        }
    }

    public final void e(ArrayList arrayList) {
        if (ibs.z) {
            StringBuffer stringBuffer = new StringBuffer();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                stringBuffer.append((Integer) it.next());
                stringBuffer.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
            }
        }
        this.y.v(arrayList);
    }
}

~~~

### video/like/qqa.java
~~~java
package video.like;

/* loaded from: classes8.dex */
public interface qqa extends k5b, cyc {
}

~~~

### video/like/a35.java
~~~java
package video.like;

/* loaded from: classes8.dex */
public final class a35 {
}

~~~

### video/like/u4m.java
~~~java
package video.like;

import java.io.IOException;
import video.like.k5b;

/* loaded from: classes8.dex */
public abstract class u4m<T extends k5b> extends t4m<T> {
    public u4m() {
        markTimePoint("start");
    }

    @Override // video.like.t4m
    public void onError(int i) {
        onFail(new IOException(yh4.x(i, "request error, code=")), i + 300);
    }

    public abstract void onFail(Throwable th, int i);

    @Override // video.like.t4m
    public void onTimeout() {
        onFail(new IOException("request time out"), 13);
    }
}

~~~

### video/like/huj.java
~~~java
package video.like;

import java.io.UnsupportedEncodingException;
import sg.bigo.sdk.exchangekey.SignUtil;

/* loaded from: classes8.dex */
final class huj implements Runnable {
    final /* synthetic */ String y;
    final /* synthetic */ byte[][] z;

    huj(byte[][] bArr, String str) {
        this.z = bArr;
        this.y = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            this.z[0] = SignUtil.sign2(this.y.getBytes("utf-8"));
        } catch (UnsupportedEncodingException unused) {
        }
    }
}

~~~

### video/like/mnq.java
~~~java
package video.like;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.os.Environment;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.vk.silentauth.SilentAuthInfo;
import com.yysdk.mobile.venus.VenusCommonDefined;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.security.MessageDigest;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Properties;
import java.util.Random;
import sg.bigo.svcapi.util.SystemProperty;

/* loaded from: classes6.dex */
public class mnq {
    public static final /* synthetic */ int u = 0;
    private static String v;
    private static final Object w;

    /* renamed from: x, reason: collision with root package name */
    private static Properties f16228x;
    private static final HashSet<Integer> y;
    private static final HashSet<Integer> z;

    static {
        HashSet<Integer> hashSet = new HashSet<>();
        z = hashSet;
        HashSet<Integer> hashSet2 = new HashSet<>();
        y = hashSet2;
        hashSet2.add(1);
        hashSet2.add(2);
        hashSet2.add(4);
        hashSet2.add(7);
        hashSet2.add(11);
        hashSet2.add(16);
        hashSet.add(3);
        hashSet.add(5);
        hashSet.add(6);
        hashSet.add(8);
        hashSet.add(9);
        hashSet.add(10);
        hashSet.add(12);
        hashSet.add(13);
        hashSet.add(14);
        hashSet.add(15);
        hashSet.add(17);
        hashSet.add(18);
        hashSet.add(19);
        f16228x = null;
        w = new Object();
        Locale locale = Locale.ENGLISH;
        new SimpleDateFormat("yyMMdd_HHmmss", locale);
        new SimpleDateFormat("HHmmss", locale);
        new SimpleDateFormat("yy-MM-dd", locale);
        new SimpleDateFormat("yy-MM-dd HH:mm", locale);
        new SimpleDateFormat("yyyy-MM-dd", locale);
        v = "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0035, code lost:
    
        if (r4 == null) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Properties A() {
        FileInputStream fileInputStream;
        Object th;
        Properties properties = new Properties();
        try {
            fileInputStream = new FileInputStream(new File(Environment.getRootDirectory(), "build.prop"));
        } catch (Throwable th2) {
            fileInputStream = null;
            th = th2;
        }
        try {
            properties.load(fileInputStream);
        } catch (Throwable th3) {
            th = th3;
            try {
                tjf.x("mnq", "failed to create BuildProperties" + th);
            } catch (Throwable th4) {
                if (fileInputStream != null) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused) {
                    }
                }
                throw th4;
            }
        }
        try {
            fileInputStream.close();
        } catch (IOException unused2) {
        }
        return properties;
    }

    private static File B(File file) {
        return new File(file.getPath() + ".bak");
    }

    public static String C(String str) {
        if (str == null) {
            return null;
        }
        byte[] bytes = str.getBytes();
        StringBuilder sb = new StringBuilder();
        try {
            byte[] digest = MessageDigest.getInstance("MD5").digest(bytes);
            sb.append(y(digest.length, digest));
        } catch (Exception e) {
            tjf.w("mnq", "md5", e);
        }
        return sb.toString();
    }

    public static InetAddress D(InetAddress inetAddress, String str) {
        if (inetAddress == null) {
            return null;
        }
        hrp.u("mnq", "nat64ToIpv6Address:  ipv6Prefix " + str + " inetAddress " + inetAddress);
        String hostAddress = inetAddress.getHostAddress();
        if (hostAddress != null) {
            String z2 = j90.z(str, hostAddress);
            try {
                InetAddress byName = InetAddress.getByName(z2);
                hrp.u("mnq", "nat64ToIpv6Address:  InetAddress " + byName + " ipv6 " + z2);
                return byName;
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static byte[] E(File file) throws Exception {
        FileInputStream fileInputStream;
        File B = B(file);
        if (B.exists()) {
            file.delete();
            B.renameTo(file);
        }
        FileInputStream fileInputStream2 = null;
        if (!file.exists()) {
            return null;
        }
        try {
            try {
                int length = (int) file.length();
                if (length != 0) {
                    fileInputStream = new FileInputStream(file);
                    try {
                        byte[] bArr = new byte[length];
                        if (fileInputStream.read(bArr) == length) {
                            try {
                                fileInputStream.close();
                            } catch (IOException unused) {
                                file.getPath();
                            }
                            return bArr;
                        }
                        fileInputStream2 = fileInputStream;
                    } catch (Exception e) {
                        e = e;
                        fileInputStream2 = fileInputStream;
                        tjf.w("mnq", "read file " + file.getPath() + " failed", e);
                        throw new Exception("read file " + file.getPath() + " failed", e);
                    } catch (Throwable th) {
                        th = th;
                        fileInputStream2 = fileInputStream;
                        if (fileInputStream2 != null) {
                            try {
                                fileInputStream2.close();
                            } catch (IOException unused2) {
                                file.getPath();
                            }
                        }
                        throw th;
                    }
                }
                file.getName();
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                fileInputStream = new FileInputStream(file);
                byte[] bArr2 = new byte[1024];
                while (true) {
                    int read = fileInputStream.read(bArr2);
                    if (read == -1) {
                        break;
                    }
                    byteArrayOutputStream.write(bArr2, 0, read);
                }
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                int length2 = byteArray.length;
                file.getName();
                if (byteArray.length != 0) {
                    try {
                        fileInputStream.close();
                    } catch (IOException unused3) {
                        file.getPath();
                    }
                    return byteArray;
                }
                tjf.x("mnq", "read " + file.getName() + " failed, data's length is 0.");
                throw new Exception("read " + file.getName() + " failed, data's length is 0.");
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static void F(Context context, String str, Bundle bundle) {
        Intent intent = new Intent(str);
        intent.putExtras(bundle);
        intent.setPackage(context.getPackageName());
        context.sendBroadcast(intent);
    }

    public static void G(String str) {
        v = str;
    }

    public static int H(String str) {
        try {
            byte[] address = InetAddress.getByName(str).getAddress();
            int z2 = z(address[0]);
            int z3 = z(address[1]);
            return (z(address[3]) << 24) | (z(address[2]) << 16) | (z3 << 8) | z2;
        } catch (UnknownHostException unused) {
            return 0;
        }
    }

    public static void I(File file, byte[] bArr) {
        FileOutputStream fileOutputStream;
        File B = B(file);
        if (file.exists()) {
            if (B.exists()) {
                if (!file.delete()) {
                    tjf.x("mnq", "delete locked file failed: " + file.getName());
                }
            } else if (!file.renameTo(B)) {
                tjf.x("mnq", "rename locked file failed: " + file.getName());
            }
        }
        FileOutputStream fileOutputStream2 = null;
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException unused) {
                    return;
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            fileOutputStream.write(bArr);
            fileOutputStream.getFD().sync();
            if (B.exists() && !B.delete()) {
                tjf.x("mnq", "delete backup file failed: " + B.getName());
            }
            fileOutputStream.close();
        } catch (Exception e2) {
            e = e2;
            fileOutputStream2 = fileOutputStream;
            tjf.w("mnq", "write file " + file.getPath() + " failed", e);
            if (file.exists() && !file.delete()) {
                tjf.x("mnq", "delete locked file with exception failed: " + file.getName());
            }
            if (fileOutputStream2 != null) {
                fileOutputStream2.close();
            }
        } catch (Throwable th2) {
            th = th2;
            fileOutputStream2 = fileOutputStream;
            if (fileOutputStream2 != null) {
                try {
                    fileOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
    }

    public static String a(int i, String str, Context context) {
        if (i != 1) {
            return sr4.w("Operator", str);
        }
        String q = q(context);
        if (TextUtils.isEmpty(q)) {
            return null;
        }
        return sr4.w("Wifi", q);
    }

    public static String b(Context context) {
        return a(i(context), g(context), context);
    }

    public static short c(Context context) {
        Resources resources = context.getResources();
        if (resources == null) {
            return (short) 2;
        }
        String language = resources.getConfiguration().locale.getLanguage();
        if (TextUtils.isEmpty(language)) {
            return (short) 2;
        }
        if (language.equalsIgnoreCase(Locale.CHINESE.getLanguage())) {
            return (short) 1;
        }
        if (language.equalsIgnoreCase(Locale.ENGLISH.getLanguage())) {
            return (short) 2;
        }
        if (language.equalsIgnoreCase(Locale.GERMAN.getLanguage())) {
            return (short) 3;
        }
        if (language.equalsIgnoreCase(Locale.FRENCH.getLanguage())) {
            return (short) 4;
        }
        if (language.equalsIgnoreCase(Locale.JAPANESE.getLanguage())) {
            return (short) 5;
        }
        if (language.equalsIgnoreCase("ru")) {
            return (short) 6;
        }
        if (language.equalsIgnoreCase("es")) {
            return (short) 7;
        }
        if (language.equalsIgnoreCase("pt")) {
            return (short) 8;
        }
        if (language.equalsIgnoreCase(Locale.KOREAN.getLanguage())) {
            return (short) 9;
        }
        if (language.equalsIgnoreCase("ar")) {
            return (short) 10;
        }
        if (language.equalsIgnoreCase("af")) {
            return (short) 11;
        }
        if (language.equalsIgnoreCase("sq")) {
            return (short) 12;
        }
        if (language.equalsIgnoreCase("hy")) {
            return (short) 13;
        }
        if (language.equalsIgnoreCase("eu")) {
            return (short) 14;
        }
        if (language.equalsIgnoreCase("bn")) {
            return (short) 15;
        }
        if (language.equalsIgnoreCase("bs")) {
            return (short) 16;
        }
        if (language.equalsIgnoreCase("bg")) {
            return (short) 17;
        }
        if (language.equalsIgnoreCase("ca")) {
            return (short) 18;
        }
        if (language.equalsIgnoreCase("hr")) {
            return (short) 19;
        }
        if (language.equalsIgnoreCase("cs")) {
            return (short) 20;
        }
        if (language.equalsIgnoreCase("da")) {
            return (short) 21;
        }
        if (language.equalsIgnoreCase("prs")) {
            return (short) 22;
        }
        if (language.equalsIgnoreCase("nl")) {
            return (short) 23;
        }
        if (language.equalsIgnoreCase("et")) {
            return (short) 24;
        }
        if (language.equalsIgnoreCase("fil")) {
            return (short) 25;
        }
        if (language.equalsIgnoreCase("fi")) {
            return (short) 26;
        }
        if (language.equalsIgnoreCase("gl")) {
            return (short) 27;
        }
        if (language.equalsIgnoreCase("ka")) {
            return (short) 28;
        }
        if (language.equalsIgnoreCase("el")) {
            return (short) 29;
        }
        if (language.equalsIgnoreCase("gu")) {
            return (short) 30;
        }
        if (language.equalsIgnoreCase("he")) {
            return (short) 31;
        }
        if (language.equalsIgnoreCase("hi")) {
            return (short) 32;
        }
        if (language.equalsIgnoreCase("hu")) {
            return (short) 33;
        }
        if (language.equalsIgnoreCase("is")) {
            return (short) 34;
        }
        if (language.equalsIgnoreCase(SilentAuthInfo.KEY_ID)) {
            return (short) 35;
        }
        if (language.equalsIgnoreCase("zu")) {
            return (short) 36;
        }
        if (language.equalsIgnoreCase("it")) {
            return (short) 37;
        }
        if (language.equalsIgnoreCase("kn")) {
            return (short) 38;
        }
        if (language.equalsIgnoreCase("kk")) {
            return (short) 39;
        }
        if (language.equalsIgnoreCase("km")) {
            return (short) 40;
        }
        if (language.equalsIgnoreCase("sw")) {
            return (short) 41;
        }
        if (language.equalsIgnoreCase("kow")) {
            return (short) 42;
        }
        if (language.equalsIgnoreCase("lv")) {
            return (short) 43;
        }
        if (language.equalsIgnoreCase("ln")) {
            return (short) 44;
        }
        if (language.equalsIgnoreCase("lt")) {
            return (short) 45;
        }
        if (language.equalsIgnoreCase("lb")) {
            return (short) 46;
        }
        if (language.equalsIgnoreCase("ms")) {
            return (short) 47;
        }
        if (language.equalsIgnoreCase("mr")) {
            return (short) 48;
        }
        if (language.equalsIgnoreCase("ne")) {
            return (short) 49;
        }
        if (language.equalsIgnoreCase("no")) {
            return (short) 50;
        }
        if (language.equalsIgnoreCase("or")) {
            return (short) 51;
        }
        if (language.equalsIgnoreCase("fa")) {
            return (short) 52;
        }
        if (language.equalsIgnoreCase("pa")) {
            return (short) 54;
        }
        if (language.equalsIgnoreCase("pi")) {
            return (short) 53;
        }
        if (language.equalsIgnoreCase("ro")) {
            return (short) 55;
        }
        if (language.equalsIgnoreCase("sr")) {
            return (short) 56;
        }
        if (language.equalsIgnoreCase("sk")) {
            return (short) 57;
        }
        if (language.equalsIgnoreCase("sl")) {
            return (short) 58;
        }
        if (language.equalsIgnoreCase("sv")) {
            return (short) 59;
        }
        if (language.equalsIgnoreCase("ta")) {
            return (short) 60;
        }
        if (language.equalsIgnoreCase("te")) {
            return (short) 61;
        }
        if (language.equalsIgnoreCase("th")) {
            return (short) 62;
        }
        if (language.equalsIgnoreCase("tr")) {
            return (short) 63;
        }
        if (language.equalsIgnoreCase("uk")) {
            return (short) 64;
        }
        return language.equalsIgnoreCase("vi") ? (short) 65 : (short) 2;
    }

    public static int d(byte[] bArr) {
        return ((bArr[3] & 255) << 24) | (bArr[0] & 255) | ((bArr[1] & 255) << 8) | ((bArr[2] & 255) << 16);
    }

    public static String e(int i) {
        return (i & 255) + "." + ((i >>> 8) & 255) + "." + ((i >>> 16) & 255) + "." + ((i >>> 24) & 255);
    }

    public static String f() {
        rpa b = ci0.d().b();
        return b != null ? b.z() : "";
    }

    public static String g(Context context) {
        try {
            return ((TelephonyManager) context.getSystemService("phone")).getNetworkOperator();
        } catch (Exception unused) {
            return "";
        }
    }

    public static int h(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        if (str.equals("46000") || str.equals("46002") || str.equals("46007")) {
            return 1;
        }
        if (str.equals("46001") || str.equals("46006")) {
            return 2;
        }
        return (str.equals("46003") || str.equals("46005") || str.equals("46011") || str.equals("46099")) ? 3 : 0;
    }

    public static int i(Context context) {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return 5;
        }
        try {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused) {
            networkInfo = null;
        }
        if (networkInfo == null) {
            return 5;
        }
        int type = networkInfo.getType();
        if (type == 1) {
            return 1;
        }
        if (type != 0) {
            return 5;
        }
        int subtype = networkInfo.getSubtype();
        if (y.contains(Integer.valueOf(subtype))) {
            return 2;
        }
        return z.contains(Integer.valueOf(subtype)) ? 3 : 5;
    }

    public static InetAddress j(ArrayList<InetAddress> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            return null;
        }
        return arrayList.size() == 1 ? arrayList.get(0) : arrayList.size() == 2 ? arrayList.remove(0) : arrayList.remove(new Random(System.currentTimeMillis()).nextInt(arrayList.size()));
    }

    public static int k(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), VenusCommonDefined.ST_MOBILE_HAND_LOVE).versionCode;
        } catch (Exception unused) {
            return 0;
        }
    }

    public static final Object l(ArrayList arrayList) {
        if (arrayList == null || arrayList.size() <= 0) {
            return null;
        }
        return arrayList.get(new Random(System.currentTimeMillis()).nextInt(arrayList.size()));
    }

    public static final <T> T m(T[] tArr) {
        if (tArr.length > 0) {
            return tArr[new Random(System.currentTimeMillis()).nextInt(tArr.length)];
        }
        return null;
    }

    public static ArrayList n(List[] listArr, int i, boolean z2) {
        if (listArr == null || listArr.length == 0 || i <= 0) {
            return new ArrayList();
        }
        HashSet hashSet = new HashSet();
        int i2 = 0;
        int i3 = i;
        for (List list : listArr) {
            LinkedList linkedList = new LinkedList();
            if (list != null && !list.isEmpty() && i3 > 0) {
                int min = Math.min(list.size(), i3);
                int nextInt = new Random(System.currentTimeMillis()).nextInt(list.size());
                for (int i4 = 0; i4 < min; i4++) {
                    linkedList.add(list.get((nextInt + i4) % list.size()));
                }
            }
            hashSet.addAll(linkedList);
            i3 = i - hashSet.size();
            if (i3 <= 0) {
                break;
            }
        }
        ArrayList arrayList = new ArrayList(hashSet);
        if (z2 && i3 > 0 && arrayList.size() > 0) {
            int size = arrayList.size();
            while (arrayList.size() < i) {
                arrayList.add(arrayList.get(i2));
                i2 = (i2 + 1) % size;
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0092 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String o(String str) {
        String str2;
        BufferedReader bufferedReader;
        if (f16228x == null) {
            synchronized (w) {
                try {
                    if (f16228x == null) {
                        f16228x = A();
                    }
                } finally {
                }
            }
        }
        Properties properties = f16228x;
        BufferedReader bufferedReader2 = null;
        r2 = null;
        r2 = null;
        String str3 = null;
        String property = properties != null ? properties.getProperty(str, "") : null;
        if (!TextUtils.isEmpty(property)) {
            return property;
        }
        try {
            str2 = SystemProperty.z(str);
        } catch (SystemProperty.NoSuchPropertyException unused) {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        try {
            bufferedReader = new BufferedReader(new InputStreamReader(Runtime.getRuntime().exec("getprop ".concat(str)).getInputStream()), 1024);
        } catch (IOException unused2) {
            bufferedReader = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            String readLine = bufferedReader.readLine();
            bufferedReader.close();
            try {
                bufferedReader.close();
            } catch (IOException e) {
                tjf.w("mnq", "Exception while closing InputStream", e);
            }
            str3 = readLine;
        } catch (IOException unused3) {
            if (bufferedReader != null) {
                try {
                    bufferedReader.close();
                } catch (IOException e2) {
                    tjf.w("mnq", "Exception while closing InputStream", e2);
                }
            }
            if (TextUtils.isEmpty(str3)) {
            }
        } catch (Throwable th2) {
            th = th2;
            bufferedReader2 = bufferedReader;
            if (bufferedReader2 != null) {
                try {
                    bufferedReader2.close();
                } catch (IOException e3) {
                    tjf.w("mnq", "Exception while closing InputStream", e3);
                }
            }
            throw th;
        }
        return TextUtils.isEmpty(str3) ? str3 : "";
    }

    public static String p(String str) {
        String str2;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str2 = (String) cls.getMethod("get", String.class, String.class).invoke(cls, str, "");
        } catch (Exception unused) {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = o(str);
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        return str2;
    }

    public static String q(Context context) {
        if (i(context) != 1) {
            return null;
        }
        try {
            WifiInfo connectionInfo = ((WifiManager) context.getSystemService("wifi")).getConnectionInfo();
            if (connectionInfo != null) {
                return connectionInfo.getSSID();
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static int[] r(ArrayList arrayList) {
        if (arrayList == null) {
            return null;
        }
        int[] iArr = new int[arrayList.size()];
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            iArr[i] = ((Integer) it.next()).intValue();
            i++;
        }
        return iArr;
    }

    public static boolean s(Context context) {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        try {
            Network[] allNetworks = connectivityManager.getAllNetworks();
            if (allNetworks == null) {
                return false;
            }
            for (Network network : allNetworks) {
                NetworkInfo networkInfo = connectivityManager.getNetworkInfo(network);
                if (networkInfo != null && networkInfo.isConnectedOrConnecting()) {
                    return true;
                }
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean t(Context context) {
        NetworkInfo networkInfo;
        NetworkInfo networkInfo2;
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null) {
            return false;
        }
        NetworkInfo networkInfo3 = null;
        try {
            networkInfo = connectivityManager.getNetworkInfo(0);
        } catch (Exception unused) {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        try {
            networkInfo2 = connectivityManager.getNetworkInfo(1);
        } catch (Exception unused2) {
            networkInfo2 = null;
        }
        if (networkInfo2 != null && networkInfo2.isConnected()) {
            return true;
        }
        try {
            networkInfo3 = connectivityManager.getActiveNetworkInfo();
        } catch (Exception unused3) {
        }
        return networkInfo3 != null && networkInfo3.isConnected();
    }

    public static long u(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception unused) {
            return 0L;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0083 A[Catch: Exception -> 0x0068, TryCatch #11 {Exception -> 0x0068, blocks: (B:26:0x0064, B:27:0x007d, B:29:0x0083, B:31:0x0089, B:33:0x0091, B:47:0x00ba, B:48:0x00bd, B:76:0x00c7, B:69:0x00ce, B:70:0x00d1, B:61:0x00d4, B:58:0x00db), top: B:25:0x0064 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String v(Context context, String str) {
        String str2;
        FileOutputStream fileOutputStream;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream2 = null;
        try {
            if (!Environment.getExternalStorageState().equalsIgnoreCase("mounted")) {
                return null;
            }
            File file = new File(context.getExternalFilesDir(null), "dmsg.bin");
            if (file.exists() && file.isFile() && file.length() > 0 && file.length() < 64) {
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Exception unused) {
                    fileInputStream = null;
                } catch (Throwable th) {
                    th = th;
                    fileInputStream = null;
                }
                try {
                    byte[] bArr = new byte[(int) file.length()];
                    int read = fileInputStream.read(bArr);
                    for (int i = 0; i < read; i++) {
                        bArr[i] = (byte) (bArr[i] ^ (((i * 25) + i) % 256));
                    }
                    str2 = new String(bArr);
                    try {
                        try {
                            fileInputStream.close();
                        } catch (Exception unused2) {
                            fileOutputStream2 = str2;
                            return fileOutputStream2;
                        }
                    } catch (IOException unused3) {
                    }
                } catch (Exception unused4) {
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused5) {
                        }
                    }
                    str2 = 0;
                    if (TextUtils.isEmpty(str)) {
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (fileInputStream != null) {
                        try {
                            fileInputStream.close();
                        } catch (IOException unused6) {
                        }
                    }
                    throw th;
                }
                if (TextUtils.isEmpty(str) || str.length() <= 0 || str.length() >= 64) {
                    return str2;
                }
                try {
                    if (TextUtils.equals(str2, str)) {
                        return str2;
                    }
                    try {
                        fileOutputStream = new FileOutputStream(file);
                    } catch (Exception unused7) {
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    try {
                        byte[] bytes = str.getBytes();
                        for (int i2 = 0; i2 < bytes.length; i2++) {
                            bytes[i2] = (byte) (bytes[i2] ^ (((i2 * 25) + i2) % 256));
                        }
                        fileOutputStream.write(bytes);
                        try {
                            fileOutputStream.flush();
                        } catch (IOException unused8) {
                        }
                        fileOutputStream.close();
                    } catch (Exception unused9) {
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.flush();
                            } catch (IOException unused10) {
                            }
                        }
                        if (fileOutputStream2 == null) {
                            return str2;
                        }
                        fileOutputStream2.close();
                        return str2;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream2 = fileOutputStream;
                        if (fileOutputStream2 != null) {
                            try {
                                fileOutputStream2.flush();
                            } catch (IOException unused11) {
                            }
                        }
                        if (fileOutputStream2 == null) {
                            throw th;
                        }
                        try {
                            fileOutputStream2.close();
                            throw th;
                        } catch (IOException unused12) {
                            throw th;
                        }
                    }
                    return str2;
                } catch (IOException unused13) {
                    return str2;
                }
            }
            str2 = 0;
            return TextUtils.isEmpty(str) ? str2 : str2;
        } catch (Exception unused14) {
        }
    }

    public static String w() {
        return v;
    }

    public static void x(File file) {
        File B = B(file);
        if (file.exists() && !file.delete()) {
            tjf.x("mnq", "delete file when clear file failed: " + file.getName());
        }
        if (!B.exists() || B.delete()) {
            return;
        }
        tjf.x("mnq", "delete backup file when clear file failed: " + B.getName());
    }

    public static String y(int i, byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < i && i2 < bArr.length; i2++) {
            int i3 = bArr[i2] & 255;
            if (i3 < 16) {
                sb.append("0");
            }
            sb.append(Integer.toHexString(i3));
        }
        return sb.toString();
    }

    private static int z(byte b) {
        int i = b & Byte.MAX_VALUE;
        return b < 0 ? i | 128 : i;
    }
}

~~~

### video/like/yk3.java
~~~java
package video.like;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.config.AvatarDeckData;
import com.yy.sdk.config.UserAuthData;
import java.util.Calendar;
import sg.bigo.common.PhoneNumUtils;
import sg.bigo.live.uid.Uid;
import video.like.beans.UserRegisterInfo;

/* loaded from: classes3.dex */
public final class yk3 {

    public static class z {
        @NonNull
        public static String a() {
            try {
                String D = yk3.D();
                return !TextUtils.isEmpty(D) ? D : "";
            } catch (YYServiceUnboundException unused) {
                return "";
            }
        }

        public static Uid u() {
            try {
                return yk3.B();
            } catch (YYServiceUnboundException unused) {
                return Uid.invalidUid();
            }
        }

        @Deprecated
        public static int v() {
            return u().uintValue();
        }

        @NonNull
        public static String w() {
            String F;
            try {
                F = yk3.F();
            } catch (YYServiceUnboundException unused) {
            }
            if (!TextUtils.isEmpty(F)) {
                return F;
            }
            String s2 = yk3.s();
            if (!TextUtils.isEmpty(s2)) {
                return s2;
            }
            String x2 = yk3.x();
            return x2 != null ? x2 : "";
        }

        public static String x() {
            String str;
            int i;
            try {
                str = yk3.w();
            } catch (YYServiceUnboundException unused) {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
            StringBuilder z = r9m.z();
            try {
                i = yk3.W();
            } catch (YYServiceUnboundException unused2) {
                i = 0;
            }
            z.append(i);
            return z.toString();
        }

        public static String y() {
            try {
                return !TextUtils.isEmpty(yk3.x()) ? yk3.x() : !TextUtils.isEmpty(yk3.s()) ? yk3.s() : yk3.F();
            } catch (YYServiceUnboundException unused) {
                return "";
            }
        }

        @NonNull
        public static String z() {
            try {
                return !TextUtils.isEmpty(yk3.s()) ? yk3.s() : !TextUtils.isEmpty(yk3.x()) ? yk3.x() : !TextUtils.isEmpty(yk3.F()) ? yk3.F() : "";
            } catch (YYServiceUnboundException unused) {
                return "";
            }
        }
    }

    @Deprecated
    public static int A() throws YYServiceUnboundException {
        return B().uintValue();
    }

    public static Uid B() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return Uid.invalidUid();
        }
        try {
            return Uid.from(G.D());
        } catch (RemoteException | IllegalStateException unused) {
            return Uid.invalidUid();
        }
    }

    public static long C() throws YYServiceUnboundException {
        return B().longValue();
    }

    public static String D() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.ka();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static String E() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return "";
        }
        try {
            return PhoneNumUtils.a(G.sc());
        } catch (RemoteException unused) {
            return "";
        }
    }

    public static String F() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.j8();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static void G(UserRegisterInfo userRegisterInfo, String str) throws YYServiceUnboundException {
        O(userRegisterInfo.nickName);
        P(userRegisterInfo.phoneNo);
        K(userRegisterInfo.email);
        int v = v();
        if (!TextUtils.isEmpty(str) && (v & 32) == 0) {
            J(v | 32);
        }
        if (!TextUtils.isEmpty(userRegisterInfo.iconUrl)) {
            Q(userRegisterInfo.iconUrl);
        }
        int i = gn0.u;
        M();
        if (userRegisterInfo.regMode == 2) {
            long j = userRegisterInfo.phoneNo;
            dhb G = vbs.G();
            if (G == null) {
                return;
            }
            try {
                G.tg(j);
            } catch (RemoteException unused) {
            }
        }
    }

    public static void H(String str) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.Oa(str);
        } catch (RemoteException unused) {
        }
    }

    public static void I(String str) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.l4(str);
        } catch (RemoteException unused) {
        }
    }

    public static void J(int i) throws YYServiceUnboundException {
        hrp.u("ConfigLet", "setBindStatus:" + i);
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.F6(i);
        } catch (RemoteException unused) {
        }
    }

    public static boolean K(String str) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return false;
        }
        try {
            G.k6(str);
            return true;
        } catch (RemoteException unused) {
            return false;
        }
    }

    public static void L(String str) throws YYServiceUnboundException {
        j8c.w();
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.K4(str);
        } catch (RemoteException unused) {
        }
    }

    public static void M() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.fh(null);
        } catch (RemoteException unused) {
        }
    }

    public static void N(String str) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.B2(str);
        } catch (RemoteException unused) {
        }
    }

    public static void O(String str) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.setNickName(str);
        } catch (RemoteException unused) {
        }
    }

    public static void P(long j) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.b8(j);
        } catch (RemoteException unused) {
        }
    }

    public static void Q(String str) throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return;
        }
        try {
            G.Q3(str);
        } catch (RemoteException unused) {
        }
    }

    public static String R() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.Ia();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static String S() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return "";
        }
        try {
            return G.Y6();
        } catch (RemoteException unused) {
            return "";
        }
    }

    public static String T() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.a2();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static int U() {
        dhb dhbVar;
        try {
            dhbVar = vbs.G();
        } catch (YYServiceUnboundException unused) {
            dhbVar = null;
        }
        if (dhbVar == null) {
            return 0;
        }
        try {
            return dhbVar.D5();
        } catch (RemoteException unused2) {
            return 0;
        }
    }

    public static int V() {
        try {
            dhb G = vbs.G();
            if (G == null) {
                return 0;
            }
            return G.e0();
        } catch (RemoteException | YYServiceUnboundException unused) {
            return 0;
        }
    }

    public static int W() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return 0;
        }
        try {
            return G.P6();
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public static String a() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return "";
        }
        try {
            return G.G0();
        } catch (RemoteException unused) {
            return "";
        }
    }

    public static String b() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.Ld();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    public static String c() throws YYServiceUnboundException {
        String str;
        i8c y = j8c.y(4099);
        if (y != null) {
            try {
                str = (String) y.z();
            } catch (Throwable unused) {
                y = null;
                str = null;
            }
        } else {
            str = null;
        }
        if (y != null) {
            return str;
        }
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            str = G.J8();
            j8c.x(4099, str);
            return str;
        } catch (RemoteException unused2) {
            return str;
        }
    }

    @Nullable
    public static AvatarDeckData d() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.Wf();
        } catch (RemoteException unused) {
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:5:0x001a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static int e() {
        int intValue;
        i8c y = j8c.y(4097);
        dhb dhbVar = null;
        if (y != null) {
            try {
                intValue = ((Integer) y.z()).intValue();
            } catch (Throwable unused) {
                y = null;
            }
            if (y == null) {
                return intValue;
            }
            try {
                dhbVar = vbs.G();
            } catch (YYServiceUnboundException unused2) {
            }
            if (dhbVar == null) {
                return 0;
            }
            try {
                intValue = dhbVar.F1();
                int i = j8c.y;
                j8c.x(4097, Integer.valueOf(intValue));
                return intValue;
            } catch (RemoteException unused3) {
                return intValue;
            }
        }
        intValue = 0;
        if (y == null) {
        }
    }

    public static String f() {
        dhb dhbVar;
        String str = null;
        try {
            dhbVar = vbs.G();
        } catch (YYServiceUnboundException unused) {
            dhbVar = null;
        }
        if (dhbVar == null) {
            return "";
        }
        try {
            str = dhbVar.getCountryCode();
        } catch (RemoteException unused2) {
        }
        return str == null ? "" : str;
    }

    public static String g() throws YYServiceUnboundException {
        StringBuilder z2 = r9m.z();
        if (!TextUtils.isEmpty(x())) {
            z2.append(x());
        } else if (TextUtils.isEmpty(s())) {
            z2.append(F());
        } else {
            z2.append(s());
        }
        return z2.toString();
    }

    public static String h() throws YYServiceUnboundException {
        String w = w();
        if (!TextUtils.isEmpty(w)) {
            return w;
        }
        StringBuilder z2 = r9m.z();
        z2.append(W());
        return z2.toString();
    }

    public static String i() throws YYServiceUnboundException {
        StringBuilder z2 = r9m.z();
        if (!TextUtils.isEmpty(F())) {
            z2.append(F());
        } else if (TextUtils.isEmpty(s())) {
            z2.append(x());
        } else {
            z2.append(s());
        }
        return z2.toString();
    }

    public static int j() {
        int i = Calendar.getInstance().get(1);
        int i2 = 0;
        try {
            dhb G = vbs.G();
            if (G != null) {
                i2 = G.ia();
            }
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
        return i - i2;
    }

    public static int k() {
        try {
            dhb G = vbs.G();
            if (G == null) {
                return 0;
            }
            return G.L2();
        } catch (RemoteException | YYServiceUnboundException unused) {
            return 0;
        }
    }

    @Nullable
    public static UserAuthData l() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.o6();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static String m() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return "";
        }
        try {
            return G.k2();
        } catch (RemoteException unused) {
            return "";
        }
    }

    public static String n() {
        try {
            dhb G = vbs.G();
            if (G == null) {
                return null;
            }
            return G.c4();
        } catch (RemoteException | YYServiceUnboundException unused) {
            return null;
        }
    }

    public static boolean o() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return false;
        }
        try {
            return G.La();
        } catch (RemoteException unused) {
            return false;
        }
    }

    public static boolean p() {
        try {
            dhb G = vbs.G();
            if (G == null) {
                return false;
            }
            return G.n7();
        } catch (RemoteException | YYServiceUnboundException unused) {
            return false;
        }
    }

    public static boolean q() {
        try {
            dhb G = vbs.G();
            if (G == null) {
                return false;
            }
            return G.Ob();
        } catch (RemoteException | YYServiceUnboundException unused) {
            return false;
        }
    }

    public static boolean r() {
        try {
            dhb G = vbs.G();
            if (G == null) {
                return false;
            }
            return G.k9();
        } catch (RemoteException | YYServiceUnboundException unused) {
            return false;
        }
    }

    public static String s() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.m5();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    public static byte[] t() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.J2();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    public static String u() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.A5();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static int v() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return 0;
        }
        try {
            return G.e2();
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public static String w() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.l7();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static String x() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return null;
        }
        try {
            return G.de();
        } catch (RemoteException unused) {
            return null;
        }
    }

    public static int y() throws YYServiceUnboundException {
        dhb G = vbs.G();
        if (G == null) {
            return 0;
        }
        try {
            return G.V9();
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public static long z() {
        chb E;
        long currentTimeMillis = System.currentTimeMillis();
        i8c y = j8c.y(4098);
        if (y != null) {
            try {
                currentTimeMillis = (currentTimeMillis - y.x()) + ((Long) y.z()).longValue();
            } catch (Throwable unused) {
                y = null;
            }
        }
        if (y != null || (E = vbs.E()) == null) {
            return currentTimeMillis;
        }
        try {
            currentTimeMillis = E.i4();
            int i = j8c.y;
            j8c.x(4098, Long.valueOf(currentTimeMillis));
            return currentTimeMillis;
        } catch (RemoteException unused2) {
            return currentTimeMillis;
        }
    }
}

~~~

### video/like/iuj.java
~~~java
package video.like;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.io.UnsupportedEncodingException;
import java.util.concurrent.atomic.AtomicInteger;
import video.like.guj;

/* loaded from: classes8.dex */
final class iuj implements o7b {
    final /* synthetic */ guj.y z;

    iuj(guj.y yVar) {
        this.z = yVar;
    }

    @Override // android.os.IInterface
    public final IBinder asBinder() {
        return null;
    }

    @Override // video.like.o7b
    public final void onOpFailed(int i) {
        AtomicInteger atomicInteger;
        guj.y yVar = this.z;
        atomicInteger = yVar.w;
        int andIncrement = atomicInteger.getAndIncrement();
        yVar.y = false;
        guj.y.w(yVar, andIncrement);
    }

    @Override // video.like.o7b
    public final void w() throws RemoteException {
        AtomicInteger atomicInteger;
        guj.y yVar = this.z;
        atomicInteger = yVar.w;
        int andIncrement = atomicInteger.getAndIncrement();
        yVar.y = false;
        try {
            dhb G = vbs.G();
            if (G == null) {
                guj.y.w(yVar, andIncrement);
                return;
            }
            byte[] Cf = G.Cf();
            if (Cf == null) {
                guj.y.w(yVar, andIncrement);
            } else {
                yVar.z = new String(Cf, "utf-8");
                guj.y.v(yVar);
            }
        } catch (YYServiceUnboundException unused) {
            guj.y.w(yVar, andIncrement);
        } catch (UnsupportedEncodingException e) {
            tjf.w("HttpTokenFetch", "token unsupported", e);
            guj.y.w(yVar, andIncrement);
        } catch (NullPointerException e2) {
            tjf.w("HttpTokenFetch", "Config token is null", e2);
            guj.y.w(yVar, andIncrement);
        }
    }
}

~~~

### video/like/z8m.java
~~~java
package video.like;

import video.like.o7b;

/* loaded from: classes3.dex */
public class z8m extends o7b.y {
    private o7b z;

    public z8m(o7b o7bVar) {
        this.z = o7bVar;
    }

    @Override // video.like.o7b
    public final void onOpFailed(int i) {
        kvd.Q(i, this.z, false);
        this.z = null;
    }

    public void w() {
        kvd.Q(0, this.z, true);
        this.z = null;
    }
}

~~~

### video/like/f9a.java
~~~java
package video.like;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import sg.bigo.sdk.network.extra.NetworkReceiver;

/* loaded from: classes8.dex */
final class f9a implements doh {
    private rxn<Boolean> z = new rxn<>();
    private rxn<Integer> y = new rxn<>();

    private void x() {
        Set set = (Set) mgn.z("https_proto_config", "key_enable_http_uris", new HashSet(), 5);
        ArrayList arrayList = new ArrayList();
        Iterator it = set.iterator();
        while (it.hasNext()) {
            try {
                arrayList.add(Integer.valueOf(Integer.parseInt((String) it.next())));
            } catch (Exception unused) {
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.z.c(((Integer) it2.next()).intValue(), Boolean.TRUE);
        }
    }

    @Override // video.like.doh
    public final void onNetworkStateChanged(boolean z) {
        if (z) {
            this.z.y();
            this.y.y();
            x();
        }
    }

    public final void v(ArrayList arrayList) {
        HashSet hashSet = new HashSet();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            hashSet.add(String.valueOf((Integer) it.next()));
        }
        mgn.w("https_proto_config", "key_enable_http_uris", hashSet, 5);
        rxn<Boolean> rxnVar = this.z;
        rxnVar.y();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            rxnVar.c(((Integer) it2.next()).intValue(), Boolean.TRUE);
        }
    }

    public final void w(int i) {
        synchronized (this.y) {
            int intValue = this.y.u(i, 0).intValue() + 1;
            if (intValue >= 3) {
                this.z.c(i, Boolean.FALSE);
            }
            tjf.x("HttpUriSwitcher", "addErrorTimes uri:" + azc.z(i) + ", times:" + intValue);
            this.y.c(i, Integer.valueOf(intValue));
        }
    }

    public final boolean y(int i) {
        return this.z.u(i, Boolean.FALSE).booleanValue();
    }

    public final void z() {
        x();
        NetworkReceiver.w().x(this);
    }
}

~~~

### video/like/h6a.java
~~~java
package video.like;

import android.util.Base64;
import java.util.HashMap;
import java.util.Map;
import m.x.common.utils.Utils;
import video.like.khg;
import video.like.l4m;
import video.like.o8a;
import video.like.sd8;

/* loaded from: classes8.dex */
public final class h6a {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f13951x = 0;
    private static qjl y;
    private static final khg z;

    static {
        khg.v.getClass();
        khg.z.y("text/plain; charset=utf-8");
        z = khg.z.y("application/json");
        khg.z.y("image/jpeg");
        khg.z.y("video/mp4");
        khg.z.y("image/webp");
        khg.z.y("audio/mpeg3");
    }

    public static void w(String str, b5i b5iVar) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String w = sr4.w("http://data.calldev.bigo.sg/Statistic/statistic.php?signature=", Utils.Y("12da478c-079a-11e7-93ae-92361f002671:MTJkYTQ3OGMtMDc5YS0xMWU3LTkzYWUtOTIzNjFmMDAyNjcx:" + currentTimeMillis));
        String encodeToString = Base64.encodeToString(("12da478c-079a-11e7-93ae-92361f002671:" + currentTimeMillis).getBytes(), 2);
        HashMap hashMap = new HashMap(1);
        hashMap.put("Authorization", encodeToString);
        ((sp9) s7n.z(sp9.class)).g(w, q4m.create(z, str), hashMap, new g6a(b5iVar));
    }

    public static void x(HashMap hashMap, b5i b5iVar) {
        sd8.z zVar = new sd8.z();
        if (!u7e.x(hashMap)) {
            for (Map.Entry entry : hashMap.entrySet()) {
                String str = (String) entry.getValue();
                String str2 = (String) entry.getKey();
                if (str == null) {
                    str = "";
                }
                zVar.y(str2, str);
            }
        }
        l4m.z e = new a5m().e("https://likee.video/app/music/submit");
        e.v("User-Agent", hx4.z);
        e.b(zVar.x());
        qjl z2 = ((sp9) s7n.z(sp9.class)).a().z(e.y());
        y = z2;
        z2.h(new f6a(b5iVar));
    }

    public static void y() {
        qjl qjlVar = y;
        if (qjlVar == null) {
            return;
        }
        if (qjlVar.p()) {
            y = null;
        } else {
            if (y.isCanceled()) {
                return;
            }
            y.cancel();
            y = null;
        }
    }

    public static l4m z(String str, String str2, o8a.z zVar) {
        q4m create = q4m.create(z, str2);
        l4m.z e = new a5m().e(str);
        e.d(Object.class, zVar);
        e.v("User-Agent", hx4.z);
        e.b(create);
        return e.y();
    }
}

~~~

### video/like/sp9.java
~~~java
package video.like;

import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes8.dex */
public interface sp9 extends p9b {
    t2i a();

    void b(@NonNull String str, @NonNull f6h f6hVar, b5i b5iVar);

    t2i d();

    m8m f(@NonNull String str) throws IOException;

    void g(@NonNull String str, @NonNull q4m q4mVar, Map<String, String> map, @NonNull ue2 ue2Var);

    void i(@NonNull String str, b5i b5iVar);

    t2i j();

    t2i l();

    m8m v(@NonNull p4m p4mVar) throws IOException;

    void w(@NonNull String str, @NonNull ue2 ue2Var);

    void x(int i, @NonNull HashMap hashMap);

    m8m y(@NonNull t2i t2iVar, @NonNull String str, @NonNull p4m p4mVar, Map map) throws IOException;
}

~~~

### video/like/mba.java
~~~java
package video.like;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.yy.sdk.protocol.userinfo.AppUserInfoMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import video.like.dma;
import video.like.dqa;
import video.like.kba;
import video.like.lwa;
import video.like.nma;
import video.like.o7b;
import video.like.pdb;
import video.like.s7b;
import video.like.vla;

/* loaded from: classes3.dex */
public interface mba extends IInterface {

    public static abstract class z extends Binder implements mba {

        /* renamed from: video.like.mba$z$z, reason: collision with other inner class name */
        private static class C1404z implements mba {
            private IBinder z;

            C1404z(IBinder iBinder) {
                this.z = iBinder;
            }

            @Override // video.like.mba
            public final void B6(int i, int i2, String str, int[] iArr, String[] strArr, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeIntArray(iArr);
                    obtain.writeStringArray(strArr);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(10, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void D6(int i, int i2, String str, String str2, String str3, int i3, String str4, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i3);
                    obtain.writeString(str4);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(13, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void Ha(int i, int i2, String str, String str2, String str3, int i3, String str4, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i3);
                    obtain.writeString(str4);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void K6(String str, lwa lwaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeString(str);
                    obtain.writeStrongInterface(lwaVar);
                    this.z.transact(34, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void P3(int[] iArr, ArrayList arrayList, lwa lwaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeIntArray(iArr);
                    obtain.writeList(arrayList);
                    obtain.writeStrongInterface(lwaVar);
                    this.z.transact(24, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void Qb(int[] iArr, lwa lwaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeIntArray(iArr);
                    obtain.writeStrongInterface(lwaVar);
                    this.z.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void S6(AppUserInfoMap appUserInfoMap) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    if (appUserInfoMap != null) {
                        obtain.writeInt(1);
                        appUserInfoMap.writeToParcel(obtain, 0);
                    } else {
                        obtain.writeInt(0);
                    }
                    this.z.transact(28, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void V6(int i, HashMap hashMap, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeInt(0);
                    obtain.writeMap(hashMap);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(23, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void aa(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeInt(i);
                    this.z.transact(30, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.z;
            }

            @Override // video.like.mba
            public final void c3(long j, int i, byte b, byte b2, pdb pdbVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeLong(j);
                    obtain.writeInt(i);
                    obtain.writeByte((byte) 0);
                    obtain.writeByte(b2);
                    obtain.writeStrongInterface(pdbVar);
                    this.z.transact(7, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void cd(String str, String str2, String str3, String str4, byte b, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    obtain.writeByte(b);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(33, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void id(o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(27, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void jg(int i, byte b, long j, dma dmaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeInt(i);
                    obtain.writeByte(b);
                    obtain.writeLong(j);
                    obtain.writeStrongInterface(dmaVar);
                    this.z.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void l9(String str, byte[] bArr, byte b, byte[] bArr2, byte[] bArr3, int i, byte b2, int i2, HashMap hashMap, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeString(str);
                    obtain.writeByteArray(bArr);
                    obtain.writeByte(b);
                    obtain.writeByteArray(bArr2);
                    obtain.writeByteArray(bArr3);
                    obtain.writeInt(i);
                    obtain.writeByte(b2);
                    obtain.writeInt(i2);
                    obtain.writeMap(hashMap);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void md(byte b, int i, long j, nma nmaVar, boolean z, boolean z2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeLong(j);
                    obtain.writeInt(1);
                    obtain.writeByte(b);
                    obtain.writeInt(z2 ? 1 : 0);
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(nmaVar);
                    this.z.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void r3(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeString(str);
                    this.z.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void r5(String[] strArr, String[] strArr2, byte b, String str, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeStringArray(strArr);
                    obtain.writeStringArray(strArr2);
                    obtain.writeByte(b);
                    obtain.writeString(str);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void re(String str, int i, int i2, int i3, String str2, String str3, String str4, HashMap hashMap, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeString(str);
                    obtain.writeInt(100);
                    obtain.writeInt(i2);
                    obtain.writeInt(i3);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeString(str4);
                    obtain.writeMap(hashMap);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(32, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void u3(String str, String str2, vla vlaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeString(str);
                    obtain.writeString(null);
                    obtain.writeStrongInterface(vlaVar);
                    this.z.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void va(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, boolean z, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeStringArray(strArr);
                    obtain.writeStringArray(strArr2);
                    obtain.writeStringArray(strArr3);
                    obtain.writeStringArray(strArr4);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void xd(String[] strArr, lwa lwaVar, int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeStringArray(strArr);
                    obtain.writeStrongInterface(lwaVar);
                    obtain.writeInt(i);
                    this.z.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.mba
            public final void yg(Map map, o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.module.userinfo.IAppUserManager");
                    obtain.writeMap(map);
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(25, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public z() {
            attachInterface(this, "com.yy.sdk.module.userinfo.IAppUserManager");
        }

        public static mba z(IBinder iBinder) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.yy.sdk.module.userinfo.IAppUserManager");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof mba)) ? new C1404z(iBinder) : (mba) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.yy.sdk.module.userinfo.IAppUserManager");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.yy.sdk.module.userinfo.IAppUserManager");
                return true;
            }
            kba kbaVar = null;
            oba obaVar = null;
            gma fmaVar = null;
            dma c1285z = null;
            pdb c1449z = null;
            switch (i) {
                case 1:
                    ((jm0) this).t(parcel.readString(), parcel.readString(), lwa.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 2:
                    String readString = parcel.readString();
                    parcel.readString();
                    lwa.z.z(parcel.readStrongBinder());
                    ((jm0) this).H(readString);
                    parcel2.writeNoException();
                    return true;
                case 3:
                    ((jm0) this).l9(parcel.readString(), parcel.createByteArray(), parcel.readByte(), parcel.createByteArray(), parcel.createByteArray(), parcel.readInt(), parcel.readByte(), parcel.readInt(), parcel.readHashMap(getClass().getClassLoader()), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 4:
                    ((jm0) this).va(parcel.createStringArray(), parcel.createStringArray(), parcel.createStringArray(), parcel.createStringArray(), parcel.readInt() != 0, o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 5:
                    String readString2 = parcel.readString();
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder != null) {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.yy.sdk.module.userinfo.IAppUserInfoListener");
                        kbaVar = (queryLocalInterface == null || !(queryLocalInterface instanceof kba)) ? new kba.z.C1387z(readStrongBinder) : (kba) queryLocalInterface;
                    }
                    ((jm0) this).K(readString2, kbaVar);
                    parcel2.writeNoException();
                    return true;
                case 6:
                    ((jm0) this).md(parcel.readByte(), parcel.readInt(), parcel.readLong(), nma.z.z(parcel.readStrongBinder()), parcel.readInt() != 0, parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 7:
                    long readLong = parcel.readLong();
                    int readInt = parcel.readInt();
                    byte readByte = parcel.readByte();
                    byte readByte2 = parcel.readByte();
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 != null) {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.yy.sdk.module.userinfo.IUpdateTelephoneResultListener");
                        c1449z = (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof pdb)) ? new pdb.z.C1449z(readStrongBinder2) : (pdb) queryLocalInterface2;
                    }
                    ((jm0) this).c3(readLong, readInt, readByte, readByte2, c1449z);
                    parcel2.writeNoException();
                    return true;
                case 8:
                    ((jm0) this).o(vla.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 9:
                    ((jm0) this).u3(parcel.readString(), parcel.readString(), vla.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 10:
                    ((jm0) this).B6(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.createIntArray(), parcel.createStringArray(), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 11:
                    int readInt2 = parcel.readInt();
                    byte readByte3 = parcel.readByte();
                    long readLong2 = parcel.readLong();
                    IBinder readStrongBinder3 = parcel.readStrongBinder();
                    if (readStrongBinder3 != null) {
                        IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.yy.sdk.module.userinfo.IGetFollowCountListener");
                        c1285z = (queryLocalInterface3 == null || !(queryLocalInterface3 instanceof dma)) ? new dma.z.C1285z(readStrongBinder3) : (dma) queryLocalInterface3;
                    }
                    ((jm0) this).jg(readInt2, readByte3, readLong2, c1285z);
                    parcel2.writeNoException();
                    return true;
                case 12:
                    ArrayList readArrayList = parcel.readArrayList(getClass().getClassLoader());
                    byte readByte4 = parcel.readByte();
                    long readLong3 = parcel.readLong();
                    IBinder readStrongBinder4 = parcel.readStrongBinder();
                    if (readStrongBinder4 != null) {
                        IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.yy.sdk.module.userinfo.IGetFollowsCountListener");
                        fmaVar = (queryLocalInterface4 == null || !(queryLocalInterface4 instanceof gma)) ? new fma(readStrongBinder4) : (gma) queryLocalInterface4;
                    }
                    ((jm0) this).q(readArrayList, readByte4, readLong3, fmaVar);
                    parcel2.writeNoException();
                    return true;
                case 13:
                    ((jm0) this).D6(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 14:
                    ((jm0) this).Qb(parcel.createIntArray(), lwa.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 15:
                    ((jm0) this).Ha(parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 16:
                    ((jm0) this).i(parcel.readString(), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 17:
                    String[] createStringArray = parcel.createStringArray();
                    IBinder readStrongBinder5 = parcel.readStrongBinder();
                    if (readStrongBinder5 != null) {
                        IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.yy.sdk.module.userinfo.IAppUserQueryListener");
                        obaVar = (queryLocalInterface5 == null || !(queryLocalInterface5 instanceof oba)) ? new nba(readStrongBinder5) : (oba) queryLocalInterface5;
                    }
                    ((jm0) this).J(createStringArray, obaVar);
                    parcel2.writeNoException();
                    return true;
                case 18:
                    ((jm0) this).s(dqa.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 19:
                    ((jm0) this).M(dqa.z.z(parcel.readStrongBinder()));
                    return true;
                case 20:
                    ((jm0) this).p(parcel.createIntArray(), lwa.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 21:
                    ((jm0) this).r5(parcel.createStringArray(), parcel.createStringArray(), parcel.readByte(), parcel.readString(), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 22:
                    ((jm0) this).k(parcel.readInt(), s7b.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 23:
                    ((jm0) this).V6(parcel.readInt(), parcel.readHashMap(getClass().getClassLoader()), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 24:
                    ((jm0) this).P3(parcel.createIntArray(), parcel.readArrayList(getClass().getClassLoader()), lwa.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 25:
                    ((jm0) this).yg(parcel.readHashMap(getClass().getClassLoader()), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 26:
                    ((jm0) this).xd(parcel.createStringArray(), lwa.z.z(parcel.readStrongBinder()), parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    ((jm0) this).id(o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 28:
                    ((jm0) this).S6(parcel.readInt() != 0 ? AppUserInfoMap.CREATOR.createFromParcel(parcel) : null);
                    parcel2.writeNoException();
                    return true;
                case 29:
                    ((jm0) this).r3(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 30:
                    ((jm0) this).aa(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 31:
                    ((jm0) this).A(vla.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 32:
                    ((jm0) this).re(parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readHashMap(getClass().getClassLoader()), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 33:
                    ((jm0) this).cd(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readByte(), o7b.y.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                case 34:
                    ((jm0) this).K6(parcel.readString(), lwa.z.z(parcel.readStrongBinder()));
                    parcel2.writeNoException();
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void B6(int i, int i2, String str, int[] iArr, String[] strArr, o7b o7bVar) throws RemoteException;

    void D6(int i, int i2, String str, String str2, String str3, int i3, String str4, o7b o7bVar) throws RemoteException;

    void Ha(int i, int i2, String str, String str2, String str3, int i3, String str4, o7b o7bVar) throws RemoteException;

    void K6(String str, lwa lwaVar) throws RemoteException;

    void P3(int[] iArr, ArrayList arrayList, lwa lwaVar) throws RemoteException;

    void Qb(int[] iArr, lwa lwaVar) throws RemoteException;

    void S6(AppUserInfoMap appUserInfoMap) throws RemoteException;

    void V6(int i, HashMap hashMap, o7b o7bVar) throws RemoteException;

    void aa(int i) throws RemoteException;

    void c3(long j, int i, byte b, byte b2, pdb pdbVar) throws RemoteException;

    void cd(String str, String str2, String str3, String str4, byte b, o7b o7bVar) throws RemoteException;

    void id(o7b o7bVar) throws RemoteException;

    void jg(int i, byte b, long j, dma dmaVar) throws RemoteException;

    void l9(String str, byte[] bArr, byte b, byte[] bArr2, byte[] bArr3, int i, byte b2, int i2, HashMap hashMap, o7b o7bVar) throws RemoteException;

    void md(byte b, int i, long j, nma nmaVar, boolean z2, boolean z3) throws RemoteException;

    void r3(String str) throws RemoteException;

    void r5(String[] strArr, String[] strArr2, byte b, String str, o7b o7bVar) throws RemoteException;

    void re(String str, int i, int i2, int i3, String str2, String str3, String str4, HashMap hashMap, o7b o7bVar) throws RemoteException;

    void u3(String str, String str2, vla vlaVar) throws RemoteException;

    void va(String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, boolean z2, o7b o7bVar) throws RemoteException;

    void xd(String[] strArr, lwa lwaVar, int i) throws RemoteException;

    void yg(Map map, o7b o7bVar) throws RemoteException;
}

~~~

### video/like/azc.java
~~~java
package video.like;

import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;

/* loaded from: classes8.dex */
public final class azc {
    public static String z(int i) {
        return ((i >> 8) & 4294967295L) + HiAnalyticsConstant.REPORT_VAL_SEPARATOR + (i & 255);
    }
}

~~~

### video/like/o8a.java
~~~java
package video.like;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import javax.net.ssl.SSLException;
import m.x.common.utils.Utils;
import sg.bigo.sdk.network.extra.NetworkReceiver;

/* loaded from: classes8.dex */
public final class o8a {

    /* renamed from: x, reason: collision with root package name */
    private static o8a f16856x;
    private final f8a z = new f8a();
    private final tqf<String, z> y = new tqf<>(100);

    public static class z implements doh {
        public boolean b;
        public int c = -1;
        public int d;
        public int f;
        public int g;
        public int h;
        public long i;
        public long j;
        public String k;
        public boolean u;
        public boolean v;
        public boolean w;

        /* renamed from: x, reason: collision with root package name */
        public boolean f16857x;
        public boolean y;
        public boolean z;

        @Override // video.like.doh
        public final void onNetworkStateChanged(boolean z) {
            this.v = true;
        }

        public final String toString() {
            StringBuilder sb = new StringBuilder();
            sb.append("#mStatType: " + (this.c & 4294967295L) + "\n");
            sb.append("#mClientIp: " + (((long) this.d) & 4294967295L) + "\n");
            sb.append("#mServerIp: " + (((long) this.f) & 4294967295L) + "\n");
            sb.append("#mStatusCode: " + (((long) this.g) & 4294967295L) + "\n");
            sb.append("#mProtoErrCode: " + (((long) this.h) & 4294967295L) + "\n");
            StringBuilder y = hr0.y(new StringBuilder("#mExceptionClassName: "), this.k, "\n", sb, "#mStartUtcTs: ");
            y.append(this.i);
            y.append("\n");
            sb.append(y.toString());
            sb.append("#mDuring: " + this.j + "\n");
            sb.append("#mHasStarted: " + this.z + "\n");
            sb.append("#mBodyReadFinish: " + this.y + "\n");
            sb.append("#mHasRetry: false\n");
            sb.append("#mHasUpdateToken: " + this.f16857x + "\n");
            sb.append("#mIsInvalid: " + this.v + "\n");
            sb.append("#mIsJsonProtoInVaild: " + this.b + "\n");
            return sb.toString();
        }

        public final boolean y() {
            return (this.v || this.c == -1) ? false : true;
        }

        /* renamed from: z, reason: merged with bridge method [inline-methods] */
        public final z clone() {
            z zVar = new z();
            zVar.z = this.z;
            zVar.y = this.y;
            zVar.f16857x = this.f16857x;
            zVar.w = this.w;
            zVar.v = this.v;
            zVar.u = this.u;
            zVar.b = this.b;
            zVar.c = this.c;
            zVar.d = this.d;
            zVar.f = this.f;
            zVar.g = this.g;
            zVar.h = this.h;
            zVar.i = this.i;
            zVar.j = this.j;
            zVar.k = TextUtils.isEmpty(this.k) ? "" : this.k;
            return zVar;
        }
    }

    public static o8a y() {
        o8a o8aVar = f16856x;
        if (o8aVar == null) {
            synchronized (o8a.class) {
                try {
                    o8aVar = f16856x;
                    if (o8aVar == null) {
                        o8aVar = new o8a();
                        f16856x = o8aVar;
                    }
                } finally {
                }
            }
        }
        return o8aVar;
    }

    public static z z(int i) {
        z zVar = new z();
        zVar.c = i;
        zVar.d = yk3.e();
        System.currentTimeMillis();
        zVar.i = SystemClock.elapsedRealtime();
        return zVar;
    }

    public final void a(boolean z2) {
        this.z.w(z2);
    }

    public final void b(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.y) {
            this.y.remove(str);
        }
    }

    public final void c(String str, z zVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.y) {
            try {
                z zVar2 = this.y.get(str);
                if (zVar2 != null) {
                    if (zVar2.u) {
                    }
                }
                this.y.put(str, zVar);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void u(Context context, z zVar) {
        zVar.getClass();
        NetworkReceiver.w().a(zVar);
        zVar.w = false;
        zVar.y = false;
        zVar.g = 1005;
        zVar.j = SystemClock.elapsedRealtime() - zVar.i;
        if (!Utils.L(context)) {
            zVar.v = true;
        }
        tjf.x("HttpStatManager", "mark->onUpdateTokenFailure->statType:" + zVar.c + ", vaild:" + zVar.y());
        if (zVar.z && zVar.y()) {
            this.z.x(zVar);
        }
    }

    public final void v(Context context, z zVar, int i, int i2, boolean z2) {
        zVar.getClass();
        NetworkReceiver.w().a(zVar);
        if (!Utils.L(context)) {
            zVar.v = true;
        }
        if (zVar.z && zVar.y() && !zVar.u) {
            zVar.y = true;
            zVar.g = i;
            zVar.j = SystemClock.elapsedRealtime() - zVar.i;
            zVar.h = i2;
            zVar.b = z2;
            if (zVar.z && zVar.y() && !zVar.u) {
                zVar.u = true;
                this.z.x(zVar);
            }
        }
    }

    public final void w(Context context, z zVar, Throwable th, boolean z2) {
        String str;
        zVar.getClass();
        NetworkReceiver.w().a(zVar);
        if (!Utils.L(context)) {
            zVar.v = true;
        }
        if (zVar.z && zVar.y() && !zVar.u) {
            zVar.y = false;
            if (th != null) {
                try {
                    zVar.k = th.getClass().getSimpleName();
                } catch (Exception unused) {
                }
            }
            if (z2) {
                zVar.g = 1006;
                str = "ReadBodyException";
            } else if (th instanceof UnknownHostException) {
                zVar.g = 1001;
                str = "UnknownHostException";
            } else if (th instanceof SocketTimeoutException) {
                zVar.g = 1002;
                str = "SocketTimeoutException";
            } else if (th instanceof SSLException) {
                zVar.g = 1003;
                str = "SSLException";
            } else {
                zVar.g = 1000;
                str = "UnknownException";
            }
            zVar.j = SystemClock.elapsedRealtime() - zVar.i;
            StringBuilder sb = new StringBuilder("mark->onFailure->statType:");
            ar4.y(zVar.c, ", exception:", str, ", vaild:", sb);
            sb.append(zVar.y());
            tjf.x("HttpStatManager", sb.toString());
            zVar.u = true;
            this.z.x(zVar);
        }
    }

    public final z x(String str) {
        z zVar;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.y) {
            zVar = this.y.get(str);
        }
        return zVar;
    }
}

~~~

### video/like/ue2.java
~~~java
package video.like;

import java.io.IOException;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes8.dex */
public interface ue2 {
    void onFailure(@NotNull ge2 ge2Var, @NotNull IOException iOException);

    void onResponse(@NotNull ge2 ge2Var, @NotNull m8m m8mVar) throws IOException;
}

~~~

### video/like/a5m.java
~~~java
package video.like;

import video.like.l4m;

/* loaded from: classes8.dex */
public final class a5m extends l4m.z {
    public a5m() {
    }

    public a5m(l4m l4mVar) {
        super(l4mVar);
    }

    @Override // video.like.l4m.z
    public final l4m.z e(String str) {
        try {
            return super.e(str);
        } catch (Throwable unused) {
            sg.bigo.titan.x.u().e("HTTPRequestExt", "url error:" + str);
            return super.e("http://err.url.fake_bigo?nothing");
        }
    }

    @Override // video.like.l4m.z
    public final l4m.z f(g9a g9aVar) {
        try {
            super.f(g9aVar);
            return this;
        } catch (Exception unused) {
            sg.bigo.titan.x.u().e("HTTPRequestExt", "url error:" + g9aVar);
            return super.e("http://err.url.fake_bigo?nothing");
        }
    }
}

~~~

### video/like/s7n.java
~~~java
package video.like;

import androidx.annotation.UiThread;

/* loaded from: classes8.dex */
public final class s7n {
    private static final po0<String, p9b> z = new po0<>();

    @UiThread
    public static <T extends p9b> void y(Class<T> cls, T t) {
        String canonicalName = cls.getCanonicalName();
        po0<String, p9b> po0Var = z;
        if (po0Var.containsKey(canonicalName)) {
            return;
        }
        po0Var.put(canonicalName, t);
    }

    public static synchronized <T extends p9b> T z(Class<T> cls) {
        T t;
        synchronized (s7n.class) {
            t = (T) z.getOrDefault(cls.getCanonicalName(), null);
            t.getClass();
            if (!t.isReady()) {
                t.init();
            }
        }
        return t;
    }
}

~~~

### video/like/p9b.java
~~~java
package video.like;

/* loaded from: classes8.dex */
public interface p9b {
    void init();

    boolean isReady();
}

~~~

### video/like/q4m.java
~~~java
package video.like;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.khg;

/* loaded from: classes8.dex */
public abstract class q4m {

    @NotNull
    public static final z Companion = new z(null);

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        public static /* synthetic */ p4m v(z zVar, byte[] bArr, khg khgVar, int i, int i2) {
            if ((i2 & 1) != 0) {
                khgVar = null;
            }
            if ((i2 & 2) != 0) {
                i = 0;
            }
            int length = bArr.length;
            zVar.getClass();
            return x(khgVar, bArr, i, length);
        }

        public static p4m w(z zVar, khg khgVar, byte[] content, int i, int i2) {
            if ((i2 & 4) != 0) {
                i = 0;
            }
            int length = content.length;
            zVar.getClass();
            Intrinsics.checkNotNullParameter(content, "content");
            return x(khgVar, content, i, length);
        }

        @NotNull
        public static p4m x(@Nullable khg khgVar, @NotNull byte[] bArr, int i, int i2) {
            Intrinsics.checkNotNullParameter(bArr, "<this>");
            long length = bArr.length;
            long j = i;
            long j2 = i2;
            byte[] bArr2 = anq.z;
            if ((j | j2) < 0 || j > length || length - j < j2) {
                throw new ArrayIndexOutOfBoundsException();
            }
            return new p4m(khgVar, bArr, i2, i);
        }

        @NotNull
        public static p4m y(@Nullable khg khgVar, @NotNull String content) {
            Intrinsics.checkNotNullParameter(content, "content");
            return z(content, khgVar);
        }

        @NotNull
        public static p4m z(@NotNull String str, @Nullable khg khgVar) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Charset charset = Charsets.UTF_8;
            if (khgVar != null) {
                khg.z zVar = khg.v;
                Charset x2 = khgVar.x(null);
                if (x2 == null) {
                    khg.v.getClass();
                    khgVar = khg.z.y(khgVar + "; charset=utf-8");
                } else {
                    charset = x2;
                }
            }
            byte[] bytes = str.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "this as java.lang.String).getBytes(charset)");
            return x(khgVar, bytes, 0, bytes.length);
        }
    }

    @NotNull
    public static final q4m create(@NotNull File file, @Nullable khg khgVar) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new n4m(khgVar, file);
    }

    @NotNull
    public static final q4m create(@NotNull String str, @Nullable khg khgVar) {
        Companion.getClass();
        return z.z(str, khgVar);
    }

    @NotNull
    public static final q4m create(@NotNull ByteString byteString, @Nullable khg khgVar) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(byteString, "<this>");
        return new o4m(khgVar, byteString);
    }

    @NotNull
    public static final q4m create(@Nullable khg khgVar, @NotNull File file) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(file, "<this>");
        return new n4m(khgVar, file);
    }

    @NotNull
    public static final q4m create(@Nullable khg khgVar, @NotNull String str) {
        Companion.getClass();
        return z.y(khgVar, str);
    }

    @NotNull
    public static final q4m create(@Nullable khg khgVar, @NotNull ByteString content) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(content, "<this>");
        return new o4m(khgVar, content);
    }

    @NotNull
    public static final q4m create(@Nullable khg khgVar, @NotNull byte[] content) {
        z zVar = Companion;
        zVar.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return z.w(zVar, khgVar, content, 0, 12);
    }

    @NotNull
    public static final q4m create(@Nullable khg khgVar, @NotNull byte[] content, int i) {
        z zVar = Companion;
        zVar.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return z.w(zVar, khgVar, content, i, 8);
    }

    @NotNull
    public static final q4m create(@Nullable khg khgVar, @NotNull byte[] content, int i, int i2) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(content, "content");
        return z.x(khgVar, content, i, i2);
    }

    @NotNull
    public static final q4m create(@NotNull byte[] bArr) {
        z zVar = Companion;
        zVar.getClass();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return z.v(zVar, bArr, null, 0, 7);
    }

    @NotNull
    public static final q4m create(@NotNull byte[] bArr, @Nullable khg khgVar) {
        z zVar = Companion;
        zVar.getClass();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return z.v(zVar, bArr, khgVar, 0, 6);
    }

    @NotNull
    public static final q4m create(@NotNull byte[] bArr, @Nullable khg khgVar, int i) {
        z zVar = Companion;
        zVar.getClass();
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return z.v(zVar, bArr, khgVar, i, 4);
    }

    @NotNull
    public static final q4m create(@NotNull byte[] bArr, @Nullable khg khgVar, int i, int i2) {
        Companion.getClass();
        return z.x(khgVar, bArr, i, i2);
    }

    public long contentLength() throws IOException {
        return -1L;
    }

    @Nullable
    public abstract khg contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(@NotNull y72 y72Var) throws IOException;
}

~~~

### video/like/l4m.java
~~~java
package video.like;

import j$.util.DesugarCollections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.fu9;
import video.like.g9a;
import video.like.pc2;

/* loaded from: classes8.dex */
public final class l4m {

    @Nullable
    private pc2 u;

    @NotNull
    private final Map<Class<?>, Object> v;

    @Nullable
    private final q4m w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final fu9 f15604x;

    @NotNull
    private final String y;

    @NotNull
    private final g9a z;

    public static class z {

        @NotNull
        private LinkedHashMap v;

        @Nullable
        private q4m w;

        /* renamed from: x, reason: collision with root package name */
        @NotNull
        private fu9.z f15605x;

        @NotNull
        private String y;

        @Nullable
        private g9a z;

        public z() {
            this.v = new LinkedHashMap();
            this.y = "GET";
            this.f15605x = new fu9.z();
        }

        public z(@NotNull l4m request) {
            Intrinsics.checkNotNullParameter(request, "request");
            this.v = new LinkedHashMap();
            this.z = request.d();
            this.y = request.b();
            this.w = request.z();
            this.v = request.x().isEmpty() ? new LinkedHashMap() : kotlin.collections.r.n(request.x());
            this.f15605x = request.u().v();
        }

        @NotNull
        public final void a(@NotNull String method, @Nullable q4m q4mVar) {
            Intrinsics.checkNotNullParameter(method, "method");
            if (method.length() <= 0) {
                throw new IllegalArgumentException("method.isEmpty() == true");
            }
            if (q4mVar == null) {
                Intrinsics.checkNotNullParameter(method, "method");
                if (Intrinsics.areEqual(method, "POST") || Intrinsics.areEqual(method, "PUT") || Intrinsics.areEqual(method, "PATCH") || Intrinsics.areEqual(method, "PROPPATCH") || Intrinsics.areEqual(method, "REPORT")) {
                    throw new IllegalArgumentException(lag.y("method ", method, " must have a request body.").toString());
                }
            } else if (!hgq.v(method)) {
                throw new IllegalArgumentException(lag.y("method ", method, " must not have a request body.").toString());
            }
            Intrinsics.checkNotNullParameter(method, "<set-?>");
            this.y = method;
            this.w = q4mVar;
        }

        @NotNull
        public final void b(@NotNull q4m body) {
            Intrinsics.checkNotNullParameter(body, "body");
            a("POST", body);
        }

        @NotNull
        public final void c(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.f15605x.a(name);
        }

        @NotNull
        public final void d(@NotNull Class type, @Nullable Object obj) {
            Intrinsics.checkNotNullParameter(type, "type");
            if (obj == null) {
                this.v.remove(type);
                return;
            }
            if (this.v.isEmpty()) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Intrinsics.checkNotNullParameter(linkedHashMap, "<set-?>");
                this.v = linkedHashMap;
            }
            LinkedHashMap linkedHashMap2 = this.v;
            Object cast = type.cast(obj);
            Intrinsics.checkNotNull(cast);
            linkedHashMap2.put(type, cast);
        }

        @NotNull
        public z e(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            if (StringsKt.e0(url, "ws:", true)) {
                String substring = url.substring(3);
                Intrinsics.checkNotNullExpressionValue(substring, "this as java.lang.String).substring(startIndex)");
                url = Intrinsics.stringPlus("http:", substring);
            } else if (StringsKt.e0(url, "wss:", true)) {
                String substring2 = url.substring(4);
                Intrinsics.checkNotNullExpressionValue(substring2, "this as java.lang.String).substring(startIndex)");
                url = Intrinsics.stringPlus("https:", substring2);
            }
            g9a.e.getClass();
            return f(g9a.y.x(url));
        }

        @NotNull
        public z f(@NotNull g9a url) {
            Intrinsics.checkNotNullParameter(url, "url");
            this.z = url;
            return this;
        }

        @NotNull
        public final void u(@NotNull fu9 headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            fu9.z v = headers.v();
            Intrinsics.checkNotNullParameter(v, "<set-?>");
            this.f15605x = v;
        }

        @NotNull
        public final void v(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            fu9.z zVar = this.f15605x;
            zVar.getClass();
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            fu9.y yVar = fu9.y;
            fu9.y.z(yVar, name);
            fu9.y.y(yVar, value, name);
            zVar.a(name);
            zVar.x(name, value);
        }

        @NotNull
        public final void w() {
            a("GET", null);
        }

        @NotNull
        public final void x(@NotNull pc2 cacheControl) {
            Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            String pc2Var = cacheControl.toString();
            if (pc2Var.length() == 0) {
                c("Cache-Control");
            } else {
                v("Cache-Control", pc2Var);
            }
        }

        @NotNull
        public final l4m y() {
            Map unmodifiableMap;
            g9a g9aVar = this.z;
            if (g9aVar == null) {
                throw new IllegalStateException("url == null");
            }
            String str = this.y;
            fu9 w = this.f15605x.w();
            q4m q4mVar = this.w;
            LinkedHashMap linkedHashMap = this.v;
            byte[] bArr = anq.z;
            Intrinsics.checkNotNullParameter(linkedHashMap, "<this>");
            if (linkedHashMap.isEmpty()) {
                unmodifiableMap = kotlin.collections.r.w();
            } else {
                unmodifiableMap = DesugarCollections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
                Intrinsics.checkNotNullExpressionValue(unmodifiableMap, "{\n    Collections.unmodi…(LinkedHashMap(this))\n  }");
            }
            return new l4m(g9aVar, str, w, q4mVar, unmodifiableMap);
        }

        @NotNull
        public final void z(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.f15605x.z(name, value);
        }
    }

    public l4m(@NotNull g9a url, @NotNull String method, @NotNull fu9 headers, @Nullable q4m q4mVar, @NotNull Map<Class<?>, ? extends Object> tags) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(tags, "tags");
        this.z = url;
        this.y = method;
        this.f15604x = headers;
        this.w = q4mVar;
        this.v = tags;
    }

    public final boolean a() {
        return this.z.b();
    }

    @NotNull
    public final String b() {
        return this.y;
    }

    @Nullable
    public final <T> T c(@NotNull Class<? extends T> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return type.cast(this.v.get(type));
    }

    @NotNull
    public final g9a d() {
        return this.z;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.y);
        sb.append(", url=");
        sb.append(this.z);
        fu9 fu9Var = this.f15604x;
        if (fu9Var.size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Pair<? extends String, ? extends String> pair : fu9Var) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt.z0();
                    throw null;
                }
                Pair<? extends String, ? extends String> pair2 = pair;
                String component1 = pair2.component1();
                String component2 = pair2.component2();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(component1);
                sb.append(':');
                sb.append(component2);
                i = i2;
            }
            sb.append(']');
        }
        Map<Class<?>, Object> map = this.v;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        String sb2 = sb.toString();
        Intrinsics.checkNotNullExpressionValue(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    @NotNull
    public final fu9 u() {
        return this.f15604x;
    }

    @NotNull
    public final List<String> v(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f15604x.f(name);
    }

    @Nullable
    public final String w(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f15604x.z(name);
    }

    @NotNull
    public final Map<Class<?>, Object> x() {
        return this.v;
    }

    @NotNull
    public final pc2 y() {
        pc2 pc2Var = this.u;
        if (pc2Var != null) {
            return pc2Var;
        }
        pc2.h.getClass();
        pc2 z2 = pc2.y.z(this.f15604x);
        this.u = z2;
        return z2;
    }

    @Nullable
    public final q4m z() {
        return this.w;
    }
}

~~~

### video/like/t2i.java
~~~java
package video.like;

import j$.util.DesugarCollections;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.CertificatePinner;
import okhttp3.Protocol;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.ge2;
import video.like.j8s;
import video.like.mn2;
import video.like.r57;
import video.like.uck;

/* loaded from: classes8.dex */
public class t2i implements Cloneable, ge2.z {

    @NotNull
    public static final y G = new y(null);

    @NotNull
    private static final List<Protocol> H = anq.g(Protocol.HTTP_2, Protocol.HTTP_1_1);

    @NotNull
    private static final List<rm3> I = anq.g(rm3.v, rm3.u);
    private final int A;
    private final int B;
    private final int C;
    private final int D;
    private final long E;

    @NotNull
    private final ggm F;

    @NotNull
    private final d41 b;
    private final boolean c;
    private final boolean d;

    @NotNull
    private final zu3 f;

    @Nullable
    private final okhttp3.z g;

    @NotNull
    private final j36 h;

    @Nullable
    private final Proxy i;

    @NotNull
    private final ProxySelector j;

    @NotNull
    private final d41 k;

    @NotNull
    private final SocketFactory l;

    /* renamed from: m, reason: collision with root package name */
    @Nullable
    private final SSLSocketFactory f18951m;

    @Nullable
    private final X509TrustManager n;

    @NotNull
    private final List<rm3> o;

    @NotNull
    private final List<Protocol> p;

    @NotNull
    private final HostnameVerifier q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    private final CertificatePinner f18952r;

    /* renamed from: s, reason: collision with root package name */
    @Nullable
    private final mn2 f18953s;
    private final int t;
    private final boolean u;

    @NotNull
    private final r57.x v;

    @NotNull
    private final List<k3c> w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final List<k3c> f18954x;

    @NotNull
    private final qm3 y;

    @NotNull
    private final ml5 z;

    public static final class y {
        public y(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static final class z {
        private int A;
        private int B;
        private long C;

        @Nullable
        private ggm D;

        @NotNull
        private d41 a;
        private boolean b;
        private boolean c;

        @NotNull
        private zu3 d;

        @Nullable
        private okhttp3.z e;

        @NotNull
        private j36 f;

        @Nullable
        private Proxy g;

        @Nullable
        private ProxySelector h;

        @NotNull
        private d41 i;

        @NotNull
        private SocketFactory j;

        @Nullable
        private SSLSocketFactory k;

        @Nullable
        private X509TrustManager l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        private List<rm3> f18955m;

        @NotNull
        private List<? extends Protocol> n;

        @NotNull
        private HostnameVerifier o;

        @NotNull
        private CertificatePinner p;

        @Nullable
        private mn2 q;

        /* renamed from: r, reason: collision with root package name */
        private int f18956r;

        /* renamed from: s, reason: collision with root package name */
        private int f18957s;
        private int t;
        private boolean u;

        @NotNull
        private r57.x v;

        @NotNull
        private final ArrayList w;

        /* renamed from: x, reason: collision with root package name */
        @NotNull
        private final ArrayList f18958x;

        @NotNull
        private qm3 y;

        @NotNull
        private ml5 z;

        public z() {
            this.z = new ml5();
            this.y = new qm3();
            this.f18958x = new ArrayList();
            this.w = new ArrayList();
            r57 r57Var = r57.NONE;
            byte[] bArr = anq.z;
            Intrinsics.checkNotNullParameter(r57Var, "<this>");
            this.v = new yf(r57Var);
            this.u = true;
            d41 d41Var = d41.z;
            this.a = d41Var;
            this.b = true;
            this.c = true;
            this.d = zu3.z;
            this.f = j36.z;
            this.i = d41Var;
            SocketFactory socketFactory = SocketFactory.getDefault();
            Intrinsics.checkNotNullExpressionValue(socketFactory, "getDefault()");
            this.j = socketFactory;
            t2i.G.getClass();
            this.f18955m = t2i.I;
            this.n = t2i.H;
            this.o = r2i.z;
            this.p = CertificatePinner.w;
            this.f18957s = 10000;
            this.t = 10000;
            this.A = 10000;
            this.C = 1024L;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public z(@NotNull t2i okHttpClient) {
            this();
            Intrinsics.checkNotNullParameter(okHttpClient, "okHttpClient");
            this.z = okHttpClient.o();
            this.y = okHttpClient.l();
            CollectionsKt.f(okHttpClient.B(), this.f18958x);
            CollectionsKt.f(okHttpClient.D(), this.w);
            this.v = okHttpClient.q();
            this.u = okHttpClient.L();
            this.a = okHttpClient.v();
            this.b = okHttpClient.r();
            this.c = okHttpClient.s();
            this.d = okHttpClient.n();
            this.e = okHttpClient.u();
            this.f = okHttpClient.p();
            this.g = okHttpClient.H();
            this.h = okHttpClient.J();
            this.i = okHttpClient.I();
            this.j = okHttpClient.M();
            this.k = okHttpClient.f18951m;
            this.l = okHttpClient.P();
            this.f18955m = okHttpClient.m();
            this.n = okHttpClient.G();
            this.o = okHttpClient.A();
            this.p = okHttpClient.j();
            this.q = okHttpClient.i();
            this.f18956r = okHttpClient.a();
            this.f18957s = okHttpClient.k();
            this.t = okHttpClient.K();
            this.A = okHttpClient.O();
            this.B = okHttpClient.F();
            this.C = okHttpClient.C();
            this.D = okHttpClient.t();
        }

        public final boolean A() {
            return this.c;
        }

        @NotNull
        public final HostnameVerifier B() {
            return this.o;
        }

        @NotNull
        public final List<k3c> C() {
            return this.f18958x;
        }

        public final long D() {
            return this.C;
        }

        @NotNull
        public final List<k3c> E() {
            return this.w;
        }

        public final int F() {
            return this.B;
        }

        @NotNull
        public final List<Protocol> G() {
            return this.n;
        }

        @Nullable
        public final Proxy H() {
            return this.g;
        }

        @NotNull
        public final d41 I() {
            return this.i;
        }

        @Nullable
        public final ProxySelector J() {
            return this.h;
        }

        public final int K() {
            return this.t;
        }

        public final boolean L() {
            return this.u;
        }

        @Nullable
        public final ggm M() {
            return this.D;
        }

        @NotNull
        public final SocketFactory N() {
            return this.j;
        }

        @Nullable
        public final SSLSocketFactory O() {
            return this.k;
        }

        public final int P() {
            return this.A;
        }

        @Nullable
        public final X509TrustManager Q() {
            return this.l;
        }

        @NotNull
        public final void R(@NotNull HostnameVerifier hostnameVerifier) {
            Intrinsics.checkNotNullParameter(hostnameVerifier, "hostnameVerifier");
            if (!Intrinsics.areEqual(hostnameVerifier, this.o)) {
                this.D = null;
            }
            Intrinsics.checkNotNullParameter(hostnameVerifier, "<set-?>");
            this.o = hostnameVerifier;
        }

        @NotNull
        public final ArrayList S() {
            return this.f18958x;
        }

        @NotNull
        public final ArrayList T() {
            return this.w;
        }

        @NotNull
        public final void U(@NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.B = anq.x("interval", 5L, unit);
        }

        @NotNull
        public final void V(@NotNull List protocols) {
            Intrinsics.checkNotNullParameter(protocols, "protocols");
            ArrayList H0 = CollectionsKt.H0(protocols);
            Protocol protocol = Protocol.H2_PRIOR_KNOWLEDGE;
            if (!H0.contains(protocol) && !H0.contains(Protocol.HTTP_1_1)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("protocols must contain h2_prior_knowledge or http/1.1: ", H0).toString());
            }
            if (H0.contains(protocol) && H0.size() > 1) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("protocols containing h2_prior_knowledge cannot use other protocols: ", H0).toString());
            }
            if (H0.contains(Protocol.HTTP_1_0)) {
                throw new IllegalArgumentException(Intrinsics.stringPlus("protocols must not contain http/1.0: ", H0).toString());
            }
            if (H0.contains(null)) {
                throw new IllegalArgumentException("protocols must not contain null");
            }
            H0.remove(Protocol.SPDY_3);
            if (!Intrinsics.areEqual(H0, this.n)) {
                this.D = null;
            }
            List<? extends Protocol> unmodifiableList = DesugarCollections.unmodifiableList(H0);
            Intrinsics.checkNotNullExpressionValue(unmodifiableList, "unmodifiableList(protocolsCopy)");
            Intrinsics.checkNotNullParameter(unmodifiableList, "<set-?>");
            this.n = unmodifiableList;
        }

        @NotNull
        public final void W(@Nullable Proxy proxy) {
            if (!Intrinsics.areEqual(proxy, this.g)) {
                this.D = null;
            }
            this.g = proxy;
        }

        @NotNull
        public final void X(@NotNull ProxySelector proxySelector) {
            Intrinsics.checkNotNullParameter(proxySelector, "proxySelector");
            if (!Intrinsics.areEqual(proxySelector, this.h)) {
                this.D = null;
            }
            this.h = proxySelector;
        }

        @NotNull
        public final void Y(long j, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.t = anq.x("timeout", j, unit);
        }

        @NotNull
        public final void Z() {
            this.u = true;
        }

        @NotNull
        public final void a(@NotNull qm3 connectionPool) {
            Intrinsics.checkNotNullParameter(connectionPool, "connectionPool");
            Intrinsics.checkNotNullParameter(connectionPool, "<set-?>");
            this.y = connectionPool;
        }

        public final void a0(@NotNull r57.x xVar) {
            Intrinsics.checkNotNullParameter(xVar, "<set-?>");
            this.v = xVar;
        }

        @NotNull
        public final void b(@NotNull zu3 cookieJar) {
            Intrinsics.checkNotNullParameter(cookieJar, "cookieJar");
            Intrinsics.checkNotNullParameter(cookieJar, "<set-?>");
            this.d = cookieJar;
        }

        @NotNull
        public final void b0(@NotNull q3l socketFactory) {
            Intrinsics.checkNotNullParameter(socketFactory, "socketFactory");
            if (!Intrinsics.areEqual(socketFactory, this.j)) {
                this.D = null;
            }
            Intrinsics.checkNotNullParameter(socketFactory, "<set-?>");
            this.j = socketFactory;
        }

        @NotNull
        public final void c(@NotNull ml5 dispatcher) {
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            Intrinsics.checkNotNullParameter(dispatcher, "<set-?>");
            this.z = dispatcher;
        }

        @NotNull
        public final void c0(@NotNull SSLSocketFactory sslSocketFactory, @NotNull X509TrustManager trustManager) {
            Intrinsics.checkNotNullParameter(sslSocketFactory, "sslSocketFactory");
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            if (!Intrinsics.areEqual(sslSocketFactory, this.k) || !Intrinsics.areEqual(trustManager, this.l)) {
                this.D = null;
            }
            this.k = sslSocketFactory;
            mn2.z.getClass();
            Intrinsics.checkNotNullParameter(trustManager, "trustManager");
            uck.z.getClass();
            this.q = uck.y.x(trustManager);
            this.l = trustManager;
        }

        @NotNull
        public final void d(@NotNull j36 dns) {
            Intrinsics.checkNotNullParameter(dns, "dns");
            if (!Intrinsics.areEqual(dns, this.f)) {
                this.D = null;
            }
            Intrinsics.checkNotNullParameter(dns, "<set-?>");
            this.f = dns;
        }

        @NotNull
        public final void d0(long j, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.A = anq.x("timeout", j, unit);
        }

        @NotNull
        public final void e(@NotNull r57 eventListener) {
            Intrinsics.checkNotNullParameter(eventListener, "eventListener");
            byte[] bArr = anq.z;
            Intrinsics.checkNotNullParameter(eventListener, "<this>");
            yf yfVar = new yf(eventListener);
            Intrinsics.checkNotNullParameter(yfVar, "<set-?>");
            this.v = yfVar;
        }

        @NotNull
        public final void f(boolean z) {
            this.b = z;
        }

        @NotNull
        public final void g(boolean z) {
            this.c = z;
        }

        @NotNull
        public final d41 h() {
            return this.a;
        }

        @Nullable
        public final okhttp3.z i() {
            return this.e;
        }

        public final int j() {
            return this.f18956r;
        }

        @Nullable
        public final mn2 k() {
            return this.q;
        }

        @NotNull
        public final CertificatePinner l() {
            return this.p;
        }

        public final int m() {
            return this.f18957s;
        }

        @NotNull
        public final qm3 n() {
            return this.y;
        }

        @NotNull
        public final List<rm3> o() {
            return this.f18955m;
        }

        @NotNull
        public final zu3 p() {
            return this.d;
        }

        @NotNull
        public final ml5 q() {
            return this.z;
        }

        @NotNull
        public final j36 r() {
            return this.f;
        }

        @NotNull
        public final r57.x s() {
            return this.v;
        }

        public final boolean t() {
            return this.b;
        }

        @NotNull
        public final void u(long j, @NotNull TimeUnit unit) {
            Intrinsics.checkNotNullParameter(unit, "unit");
            this.f18957s = anq.x("timeout", j, unit);
        }

        @NotNull
        public final void v(@NotNull CertificatePinner certificatePinner) {
            Intrinsics.checkNotNullParameter(certificatePinner, "certificatePinner");
            if (!Intrinsics.areEqual(certificatePinner, this.p)) {
                this.D = null;
            }
            Intrinsics.checkNotNullParameter(certificatePinner, "<set-?>");
            this.p = certificatePinner;
        }

        @NotNull
        public final void w(@Nullable okhttp3.z zVar) {
            this.e = zVar;
        }

        @NotNull
        public final void x(@NotNull jk9 authenticator) {
            Intrinsics.checkNotNullParameter(authenticator, "authenticator");
            Intrinsics.checkNotNullParameter(authenticator, "<set-?>");
            this.a = authenticator;
        }

        @NotNull
        public final void y(@NotNull k3c interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.w.add(interceptor);
        }

        @NotNull
        public final void z(@NotNull k3c interceptor) {
            Intrinsics.checkNotNullParameter(interceptor, "interceptor");
            this.f18958x.add(interceptor);
        }
    }

    public t2i() {
        this(new z());
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0200  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public t2i(@NotNull z builder) {
        ProxySelector J;
        List<k3c> list;
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.z = builder.q();
        this.y = builder.n();
        this.f18954x = anq.A(builder.C());
        this.w = anq.A(builder.E());
        this.v = builder.s();
        this.u = builder.L();
        this.b = builder.h();
        this.c = builder.t();
        this.d = builder.A();
        this.f = builder.p();
        this.g = builder.i();
        this.h = builder.r();
        this.i = builder.H();
        if (builder.H() != null) {
            J = zyh.z;
        } else {
            J = builder.J();
            J = J == null ? ProxySelector.getDefault() : J;
            if (J == null) {
                J = zyh.z;
            }
        }
        this.j = J;
        this.k = builder.I();
        this.l = builder.N();
        List<rm3> o = builder.o();
        this.o = o;
        this.p = builder.G();
        this.q = builder.B();
        this.t = builder.j();
        this.A = builder.m();
        this.B = builder.K();
        this.C = builder.P();
        this.D = builder.F();
        this.E = builder.D();
        ggm M = builder.M();
        this.F = M == null ? new ggm() : M;
        List<rm3> list2 = o;
        if (!(list2 instanceof Collection) || !list2.isEmpty()) {
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                if (((rm3) it.next()).u()) {
                    if (builder.O() != null) {
                        this.f18951m = builder.O();
                        mn2 k = builder.k();
                        Intrinsics.checkNotNull(k);
                        this.f18953s = k;
                        X509TrustManager Q = builder.Q();
                        Intrinsics.checkNotNull(Q);
                        this.n = Q;
                        CertificatePinner l = builder.l();
                        Intrinsics.checkNotNull(k);
                        this.f18952r = l.w(k);
                    } else {
                        uck.z zVar = uck.z;
                        zVar.getClass();
                        X509TrustManager trustManager = uck.y.i();
                        this.n = trustManager;
                        uck uckVar = uck.y;
                        Intrinsics.checkNotNull(trustManager);
                        this.f18951m = uckVar.h(trustManager);
                        mn2.z zVar2 = mn2.z;
                        Intrinsics.checkNotNull(trustManager);
                        zVar2.getClass();
                        Intrinsics.checkNotNullParameter(trustManager, "trustManager");
                        zVar.getClass();
                        mn2 x2 = uck.y.x(trustManager);
                        this.f18953s = x2;
                        CertificatePinner l2 = builder.l();
                        Intrinsics.checkNotNull(x2);
                        this.f18952r = l2.w(x2);
                    }
                    list = this.f18954x;
                    if (!list.contains(null)) {
                        throw new IllegalStateException(Intrinsics.stringPlus("Null interceptor: ", list).toString());
                    }
                    List<k3c> list3 = this.w;
                    if (list3.contains(null)) {
                        throw new IllegalStateException(Intrinsics.stringPlus("Null network interceptor: ", list3).toString());
                    }
                    List<rm3> list4 = this.o;
                    boolean z2 = list4 instanceof Collection;
                    X509TrustManager x509TrustManager = this.n;
                    mn2 mn2Var = this.f18953s;
                    SSLSocketFactory sSLSocketFactory = this.f18951m;
                    if (!z2 || !list4.isEmpty()) {
                        Iterator<T> it2 = list4.iterator();
                        while (it2.hasNext()) {
                            if (((rm3) it2.next()).u()) {
                                if (sSLSocketFactory == null) {
                                    throw new IllegalStateException("sslSocketFactory == null");
                                }
                                if (mn2Var == null) {
                                    throw new IllegalStateException("certificateChainCleaner == null");
                                }
                                if (x509TrustManager == null) {
                                    throw new IllegalStateException("x509TrustManager == null");
                                }
                                return;
                            }
                        }
                    }
                    if (sSLSocketFactory != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (mn2Var != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (x509TrustManager != null) {
                        throw new IllegalStateException("Check failed.");
                    }
                    if (!Intrinsics.areEqual(this.f18952r, CertificatePinner.w)) {
                        throw new IllegalStateException("Check failed.");
                    }
                    return;
                }
            }
        }
        this.f18951m = null;
        this.f18953s = null;
        this.n = null;
        this.f18952r = CertificatePinner.w;
        list = this.f18954x;
        if (!list.contains(null)) {
        }
    }

    @NotNull
    public final HostnameVerifier A() {
        return this.q;
    }

    @NotNull
    public final List<k3c> B() {
        return this.f18954x;
    }

    public final long C() {
        return this.E;
    }

    @NotNull
    public final List<k3c> D() {
        return this.w;
    }

    @NotNull
    public final dkl E(@NotNull l4m request, @NotNull j8s.z listener) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(listener, "listener");
        dkl dklVar = new dkl(xzo.c, request, listener, new Random(), this.D, null, this.E);
        dklVar.f(this);
        return dklVar;
    }

    public final int F() {
        return this.D;
    }

    @NotNull
    public final List<Protocol> G() {
        return this.p;
    }

    @Nullable
    public final Proxy H() {
        return this.i;
    }

    @NotNull
    public final d41 I() {
        return this.k;
    }

    @NotNull
    public final ProxySelector J() {
        return this.j;
    }

    public final int K() {
        return this.B;
    }

    public final boolean L() {
        return this.u;
    }

    @NotNull
    public final SocketFactory M() {
        return this.l;
    }

    @NotNull
    public final SSLSocketFactory N() {
        SSLSocketFactory sSLSocketFactory = this.f18951m;
        if (sSLSocketFactory != null) {
            return sSLSocketFactory;
        }
        throw new IllegalStateException("CLEARTEXT-only client");
    }

    public final int O() {
        return this.C;
    }

    @Nullable
    public final X509TrustManager P() {
        return this.n;
    }

    public final int a() {
        return this.t;
    }

    @NotNull
    public final Object clone() {
        return super.clone();
    }

    @Nullable
    public final mn2 i() {
        return this.f18953s;
    }

    @NotNull
    public final CertificatePinner j() {
        return this.f18952r;
    }

    public final int k() {
        return this.A;
    }

    @NotNull
    public final qm3 l() {
        return this.y;
    }

    @NotNull
    public final List<rm3> m() {
        return this.o;
    }

    @NotNull
    public final zu3 n() {
        return this.f;
    }

    @NotNull
    public final ml5 o() {
        return this.z;
    }

    @NotNull
    public final j36 p() {
        return this.h;
    }

    @NotNull
    public final r57.x q() {
        return this.v;
    }

    public final boolean r() {
        return this.c;
    }

    public final boolean s() {
        return this.d;
    }

    @NotNull
    public final ggm t() {
        return this.F;
    }

    @Nullable
    public final okhttp3.z u() {
        return this.g;
    }

    @NotNull
    public final d41 v() {
        return this.b;
    }

    @Override // video.like.ge2.z
    @NotNull
    public final qjl z(@NotNull l4m request) {
        Intrinsics.checkNotNullParameter(request, "request");
        return new qjl(this, request, false);
    }
}

~~~

### video/like/dhb.java
~~~java
package video.like;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import com.yy.sdk.config.AvatarDeckData;
import com.yy.sdk.config.Taillight;
import com.yy.sdk.config.UserAuthData;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.util.ArrayList;
import java.util.List;
import sg.bigo.sdk.network.proxy.ProxyInfo;

/* loaded from: classes3.dex */
public interface dhb extends IInterface {

    public static class y {
        static void z(Parcel parcel, Parcelable parcelable) {
            if (parcelable == null) {
                parcel.writeInt(0);
            } else {
                parcel.writeInt(1);
                parcelable.writeToParcel(parcel, 1);
            }
        }
    }

    public static abstract class z extends Binder implements dhb {

        /* renamed from: video.like.dhb$z$z, reason: collision with other inner class name */
        private static class C1284z implements dhb {
            private IBinder z;

            C1284z(IBinder iBinder) {
                this.z = iBinder;
            }

            @Override // video.like.dhb
            public final String A5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(9, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Ab() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(64, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void B2(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(53, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Be() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(99, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final byte[] Cf() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(6, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createByteArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int D() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int D5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(43, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int F1() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(8, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void F6(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(i);
                    this.z.transact(30, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String G0() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(111, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void H2(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(57, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String H3() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void H9(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(96, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Hf() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(102, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void I3(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(127, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String I6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(69, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Ia() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(41, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final byte[] J2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(4, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createByteArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String J6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(78, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String J8() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(33, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean Ja() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(123, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void K4(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(34, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void Ka(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(55, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int L2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(114, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean La() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(14, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Ld() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(54, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void M5(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(89, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Ma() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(104, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Me() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(40, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Mg() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(62, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void Oa(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(49, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean Ob() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(128, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int P6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(38, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void Q3(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(32, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Qc() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(35, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void Qf(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(87, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Qg() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(82, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void S1(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(94, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void T4(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(44, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Ta() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(93, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final List<String> Ud() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(125, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createStringArrayList();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int V9() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(39, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void W3(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(103, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final Taillight W8() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(70, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? Taillight.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final AvatarDeckData Wf() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(75, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? AvatarDeckData.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void X6(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(92, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Y4() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(106, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Y6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(80, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Y7() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(107, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean Z1() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(15, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String Z2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(71, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void Zb(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(90, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String a2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(58, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String a5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(60, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void ac(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(81, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.z;
            }

            @Override // video.like.dhb
            public final void b8(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeLong(j);
                    this.z.transact(20, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String c4() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(113, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String c6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(101, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String ce() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(95, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String da() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(56, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String de() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(48, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void dg(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(i);
                    this.z.transact(67, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int e0() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int e2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(29, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void e3(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(122, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void fh(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void g2(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(120, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void g3(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(65, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String getCountryCode() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(46, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String h5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(97, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void h8(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(105, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final byte[] h9() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(5, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.createByteArray();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void he(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(85, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int ia() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(115, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void ig(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(83, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String j8() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(31, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String jc() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(84, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String k2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(73, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void k6(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(112, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean k9() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(121, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String ka() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(25, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final int kf() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(66, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void l4(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(51, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String l7() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(50, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean la() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(16, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String m5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(52, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean n7() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(119, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String na() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(109, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String name() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(3, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final UserAuthData o6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(74, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? UserAuthData.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final boolean o7() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(72, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String oa() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(110, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String p8() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(108, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void p9(int i) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(i);
                    this.z.transact(116, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void q2(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(47, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void q6(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(79, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void s7(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(118, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final ProxyInfo sa() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(36, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0 ? ProxyInfo.CREATOR.createFromParcel(obtain2) : null;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final long sc() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void setNickName(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(26, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String t2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(76, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void t9(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(124, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void tg(long j) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeLong(j);
                    this.z.transact(24, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void u5(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(77, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void v9(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeString(str);
                    this.z.transact(28, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final byte x1() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(11, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readByte();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final void xf(ArrayList arrayList) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    obtain.writeStringList(arrayList);
                    this.z.transact(126, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String ya() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(37, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.dhb
            public final String z7() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.config.IYYConfig");
                    this.z.transact(91, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public z() {
            attachInterface(this, "com.yy.sdk.config.IYYConfig");
        }

        public static dhb z(IBinder iBinder) {
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.yy.sdk.config.IYYConfig");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof dhb)) ? new C1284z(iBinder) : (dhb) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.yy.sdk.config.IYYConfig");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.yy.sdk.config.IYYConfig");
                return true;
            }
            switch (i) {
                case 1:
                    int D = ((hbs) this).D();
                    parcel2.writeNoException();
                    parcel2.writeInt(D);
                    return true;
                case 2:
                    int e0 = ((hbs) this).e0();
                    parcel2.writeNoException();
                    parcel2.writeInt(e0);
                    return true;
                case 3:
                    String name = ((hbs) this).name();
                    parcel2.writeNoException();
                    parcel2.writeString(name);
                    return true;
                case 4:
                    byte[] J2 = ((hbs) this).J2();
                    parcel2.writeNoException();
                    parcel2.writeByteArray(J2);
                    return true;
                case 5:
                    byte[] h9 = ((hbs) this).h9();
                    parcel2.writeNoException();
                    parcel2.writeByteArray(h9);
                    return true;
                case 6:
                    byte[] Cf = ((hbs) this).Cf();
                    parcel2.writeNoException();
                    parcel2.writeByteArray(Cf);
                    return true;
                case 7:
                    parcel2.writeNoException();
                    parcel2.writeInt(48);
                    return true;
                case 8:
                    int F1 = ((hbs) this).F1();
                    parcel2.writeNoException();
                    parcel2.writeInt(F1);
                    return true;
                case 9:
                    String A5 = ((hbs) this).A5();
                    parcel2.writeNoException();
                    parcel2.writeString(A5);
                    return true;
                case 10:
                    int t = ((hbs) this).t();
                    parcel2.writeNoException();
                    parcel2.writeInt(t);
                    return true;
                case 11:
                    byte x1 = ((hbs) this).x1();
                    parcel2.writeNoException();
                    parcel2.writeByte(x1);
                    return true;
                case 12:
                    int U = ((hbs) this).U();
                    parcel2.writeNoException();
                    parcel2.writeInt(U);
                    return true;
                case 13:
                    String h = ((hbs) this).h();
                    parcel2.writeNoException();
                    parcel2.writeString(h);
                    return true;
                case 14:
                    boolean La = ((hbs) this).La();
                    parcel2.writeNoException();
                    parcel2.writeInt(La ? 1 : 0);
                    return true;
                case 15:
                    boolean Z1 = ((hbs) this).Z1();
                    parcel2.writeNoException();
                    parcel2.writeInt(Z1 ? 1 : 0);
                    return true;
                case 16:
                    boolean la = ((hbs) this).la();
                    parcel2.writeNoException();
                    parcel2.writeInt(la ? 1 : 0);
                    return true;
                case 17:
                    ((hbs) this).v();
                    parcel2.writeNoException();
                    return true;
                case 18:
                    ((hbs) this).f();
                    parcel2.writeNoException();
                    return true;
                case 19:
                    long sc = ((hbs) this).sc();
                    parcel2.writeNoException();
                    parcel2.writeLong(sc);
                    return true;
                case 20:
                    ((hbs) this).b8(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 21:
                    String H3 = ((hbs) this).H3();
                    parcel2.writeNoException();
                    parcel2.writeString(H3);
                    return true;
                case 22:
                    ((hbs) this).fh(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 23:
                    long i3 = ((hbs) this).i();
                    parcel2.writeNoException();
                    parcel2.writeLong(i3);
                    return true;
                case 24:
                    ((hbs) this).tg(parcel.readLong());
                    parcel2.writeNoException();
                    return true;
                case 25:
                    String ka = ((hbs) this).ka();
                    parcel2.writeNoException();
                    parcel2.writeString(ka);
                    return true;
                case 26:
                    ((hbs) this).setNickName(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 27:
                    String C = ((hbs) this).C();
                    parcel2.writeNoException();
                    parcel2.writeString(C);
                    return true;
                case 28:
                    ((hbs) this).v9(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 29:
                    int e2 = ((hbs) this).e2();
                    parcel2.writeNoException();
                    parcel2.writeInt(e2);
                    return true;
                case 30:
                    ((hbs) this).F6(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 31:
                    String j8 = ((hbs) this).j8();
                    parcel2.writeNoException();
                    parcel2.writeString(j8);
                    return true;
                case 32:
                    ((hbs) this).Q3(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 33:
                    String J8 = ((hbs) this).J8();
                    parcel2.writeNoException();
                    parcel2.writeString(J8);
                    return true;
                case 34:
                    ((hbs) this).K4(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 35:
                    String Qc = ((hbs) this).Qc();
                    parcel2.writeNoException();
                    parcel2.writeString(Qc);
                    return true;
                case 36:
                    ProxyInfo sa = ((hbs) this).sa();
                    parcel2.writeNoException();
                    y.z(parcel2, sa);
                    return true;
                case 37:
                    String ya = ((hbs) this).ya();
                    parcel2.writeNoException();
                    parcel2.writeString(ya);
                    return true;
                case 38:
                    int P6 = ((hbs) this).P6();
                    parcel2.writeNoException();
                    parcel2.writeInt(P6);
                    return true;
                case 39:
                    int V9 = ((hbs) this).V9();
                    parcel2.writeNoException();
                    parcel2.writeInt(V9);
                    return true;
                case 40:
                    String Me = ((hbs) this).Me();
                    parcel2.writeNoException();
                    parcel2.writeString(Me);
                    return true;
                case 41:
                    String Ia = ((hbs) this).Ia();
                    parcel2.writeNoException();
                    parcel2.writeString(Ia);
                    return true;
                case 42:
                    String s2 = ((hbs) this).s();
                    parcel2.writeNoException();
                    parcel2.writeString(s2);
                    return true;
                case 43:
                    int D5 = ((hbs) this).D5();
                    parcel2.writeNoException();
                    parcel2.writeInt(D5);
                    return true;
                case 44:
                    ((hbs) this).T4(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 45:
                    String c0 = ((hbs) this).c0();
                    parcel2.writeNoException();
                    parcel2.writeString(c0);
                    return true;
                case 46:
                    String countryCode = ((hbs) this).getCountryCode();
                    parcel2.writeNoException();
                    parcel2.writeString(countryCode);
                    return true;
                case 47:
                    ((hbs) this).q2(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 48:
                    String de = ((hbs) this).de();
                    parcel2.writeNoException();
                    parcel2.writeString(de);
                    return true;
                case 49:
                    ((hbs) this).Oa(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 50:
                    String l7 = ((hbs) this).l7();
                    parcel2.writeNoException();
                    parcel2.writeString(l7);
                    return true;
                case 51:
                    ((hbs) this).l4(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 52:
                    String m5 = ((hbs) this).m5();
                    parcel2.writeNoException();
                    parcel2.writeString(m5);
                    return true;
                case 53:
                    ((hbs) this).B2(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 54:
                    String Ld = ((hbs) this).Ld();
                    parcel2.writeNoException();
                    parcel2.writeString(Ld);
                    return true;
                case 55:
                    ((hbs) this).Ka(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 56:
                    String da = ((hbs) this).da();
                    parcel2.writeNoException();
                    parcel2.writeString(da);
                    return true;
                case 57:
                    ((hbs) this).H2(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 58:
                    String a2 = ((hbs) this).a2();
                    parcel2.writeNoException();
                    parcel2.writeString(a2);
                    return true;
                case 59:
                    ((hbs) this).M(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 60:
                    String a5 = ((hbs) this).a5();
                    parcel2.writeNoException();
                    parcel2.writeString(a5);
                    return true;
                case 61:
                    ((hbs) this).N(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 62:
                    String Mg = ((hbs) this).Mg();
                    parcel2.writeNoException();
                    parcel2.writeString(Mg);
                    return true;
                case 63:
                    ((hbs) this).O(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 64:
                    String Ab = ((hbs) this).Ab();
                    parcel2.writeNoException();
                    parcel2.writeString(Ab);
                    return true;
                case 65:
                    ((hbs) this).g3(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 66:
                    int kf = ((hbs) this).kf();
                    parcel2.writeNoException();
                    parcel2.writeInt(kf);
                    return true;
                case 67:
                    ((hbs) this).dg(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 68:
                    List<String> k = ((hbs) this).k();
                    parcel2.writeNoException();
                    parcel2.writeStringList(k);
                    return true;
                case 69:
                    String I6 = ((hbs) this).I6();
                    parcel2.writeNoException();
                    parcel2.writeString(I6);
                    return true;
                case 70:
                    Taillight W8 = ((hbs) this).W8();
                    parcel2.writeNoException();
                    y.z(parcel2, W8);
                    return true;
                case 71:
                    String Z2 = ((hbs) this).Z2();
                    parcel2.writeNoException();
                    parcel2.writeString(Z2);
                    return true;
                case 72:
                    boolean o7 = ((hbs) this).o7();
                    parcel2.writeNoException();
                    parcel2.writeInt(o7 ? 1 : 0);
                    return true;
                case 73:
                    String k2 = ((hbs) this).k2();
                    parcel2.writeNoException();
                    parcel2.writeString(k2);
                    return true;
                case 74:
                    UserAuthData o6 = ((hbs) this).o6();
                    parcel2.writeNoException();
                    y.z(parcel2, o6);
                    return true;
                case 75:
                    AvatarDeckData Wf = ((hbs) this).Wf();
                    parcel2.writeNoException();
                    y.z(parcel2, Wf);
                    return true;
                case 76:
                    String t2 = ((hbs) this).t2();
                    parcel2.writeNoException();
                    parcel2.writeString(t2);
                    return true;
                case 77:
                    ((hbs) this).u5(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 78:
                    String J6 = ((hbs) this).J6();
                    parcel2.writeNoException();
                    parcel2.writeString(J6);
                    return true;
                case 79:
                    ((hbs) this).q6(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 80:
                    String Y6 = ((hbs) this).Y6();
                    parcel2.writeNoException();
                    parcel2.writeString(Y6);
                    return true;
                case 81:
                    ((hbs) this).ac(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 82:
                    String Qg = ((hbs) this).Qg();
                    parcel2.writeNoException();
                    parcel2.writeString(Qg);
                    return true;
                case 83:
                    ((hbs) this).ig(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 84:
                    String jc = ((hbs) this).jc();
                    parcel2.writeNoException();
                    parcel2.writeString(jc);
                    return true;
                case VPSDKCommon.VIDEO_FILTER_EDITOR_DECORATION /* 85 */:
                    ((hbs) this).he(parcel.readString());
                    return true;
                case 86:
                    String x2 = ((hbs) this).x();
                    parcel2.writeNoException();
                    parcel2.writeString(x2);
                    return true;
                case VPSDKCommon.VIDEO_FILTER_EDITOR_ERASE /* 87 */:
                    ((hbs) this).Qf(parcel.readString());
                    return true;
                case 88:
                    String o = ((hbs) this).o();
                    parcel2.writeNoException();
                    parcel2.writeString(o);
                    return true;
                case 89:
                    ((hbs) this).M5(parcel.readString());
                    return true;
                case 90:
                    ((hbs) this).Zb(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 91:
                    String z7 = ((hbs) this).z7();
                    parcel2.writeNoException();
                    parcel2.writeString(z7);
                    return true;
                case VPSDKCommon.VIDEO_FILTER_WARM_BEACH /* 92 */:
                    ((hbs) this).X6(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case VPSDKCommon.VIDEO_FILTER_SWEET_PIXIE /* 93 */:
                    String Ta = ((hbs) this).Ta();
                    parcel2.writeNoException();
                    parcel2.writeString(Ta);
                    return true;
                case VPSDKCommon.VIDEO_FILTER_SUNNY /* 94 */:
                    ((hbs) this).S1(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case VPSDKCommon.VIDEO_FILTER_LOMO /* 95 */:
                    String ce = ((hbs) this).ce();
                    parcel2.writeNoException();
                    parcel2.writeString(ce);
                    return true;
                case VPSDKCommon.VIDEO_FILTER_FACE_BW /* 96 */:
                    ((hbs) this).H9(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 97:
                    String h5 = ((hbs) this).h5();
                    parcel2.writeNoException();
                    parcel2.writeString(h5);
                    return true;
                case VPSDKCommon.VIDEO_FILTER_BRIGHT /* 98 */:
                    ((hbs) this).Q(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 99:
                    String Be = ((hbs) this).Be();
                    parcel2.writeNoException();
                    parcel2.writeString(Be);
                    return true;
                case 100:
                    ((hbs) this).S(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 101:
                    String c6 = ((hbs) this).c6();
                    parcel2.writeNoException();
                    parcel2.writeString(c6);
                    return true;
                case 102:
                    String Hf = ((hbs) this).Hf();
                    parcel2.writeNoException();
                    parcel2.writeString(Hf);
                    return true;
                case 103:
                    ((hbs) this).W3(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 104:
                    String Ma = ((hbs) this).Ma();
                    parcel2.writeNoException();
                    parcel2.writeString(Ma);
                    return true;
                case 105:
                    ((hbs) this).h8(parcel.readString());
                    parcel2.writeNoException();
                    return true;
                case 106:
                    String Y4 = ((hbs) this).Y4();
                    parcel2.writeNoException();
                    parcel2.writeString(Y4);
                    return true;
                case 107:
                    String Y7 = ((hbs) this).Y7();
                    parcel2.writeNoException();
                    parcel2.writeString(Y7);
                    return true;
                case 108:
                    String p8 = ((hbs) this).p8();
                    parcel2.writeNoException();
                    parcel2.writeString(p8);
                    return true;
                case 109:
                    String na = ((hbs) this).na();
                    parcel2.writeNoException();
                    parcel2.writeString(na);
                    return true;
                case 110:
                    String oa = ((hbs) this).oa();
                    parcel2.writeNoException();
                    parcel2.writeString(oa);
                    return true;
                case 111:
                    String G0 = ((hbs) this).G0();
                    parcel2.writeNoException();
                    parcel2.writeString(G0);
                    return true;
                case 112:
                    ((hbs) this).k6(parcel.readString());
                    return true;
                case 113:
                    String c4 = ((hbs) this).c4();
                    parcel2.writeNoException();
                    parcel2.writeString(c4);
                    return true;
                case 114:
                    int L2 = ((hbs) this).L2();
                    parcel2.writeNoException();
                    parcel2.writeInt(L2);
                    return true;
                case 115:
                    int ia = ((hbs) this).ia();
                    parcel2.writeNoException();
                    parcel2.writeInt(ia);
                    return true;
                case 116:
                    ((hbs) this).p9(parcel.readInt());
                    parcel2.writeNoException();
                    return true;
                case 117:
                    boolean q = ((hbs) this).q();
                    parcel2.writeNoException();
                    parcel2.writeInt(q ? 1 : 0);
                    return true;
                case 118:
                    ((hbs) this).s7(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 119:
                    boolean n7 = ((hbs) this).n7();
                    parcel2.writeNoException();
                    parcel2.writeInt(n7 ? 1 : 0);
                    return true;
                case 120:
                    ((hbs) this).g2(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 121:
                    boolean k9 = ((hbs) this).k9();
                    parcel2.writeNoException();
                    parcel2.writeInt(k9 ? 1 : 0);
                    return true;
                case 122:
                    ((hbs) this).e3(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 123:
                    boolean Ja = ((hbs) this).Ja();
                    parcel2.writeNoException();
                    parcel2.writeInt(Ja ? 1 : 0);
                    return true;
                case 124:
                    ((hbs) this).t9(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 125:
                    List<String> Ud = ((hbs) this).Ud();
                    parcel2.writeNoException();
                    parcel2.writeStringList(Ud);
                    return true;
                case 126:
                    ((hbs) this).xf(parcel.createStringArrayList());
                    parcel2.writeNoException();
                    return true;
                case 127:
                    ((hbs) this).I3(parcel.readInt() != 0);
                    parcel2.writeNoException();
                    return true;
                case 128:
                    boolean Ob = ((hbs) this).Ob();
                    parcel2.writeNoException();
                    parcel2.writeInt(Ob ? 1 : 0);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    String A5() throws RemoteException;

    String Ab() throws RemoteException;

    void B2(String str) throws RemoteException;

    String Be() throws RemoteException;

    byte[] Cf() throws RemoteException;

    int D() throws RemoteException;

    int D5() throws RemoteException;

    int F1() throws RemoteException;

    void F6(int i) throws RemoteException;

    String G0() throws RemoteException;

    void H2(String str) throws RemoteException;

    String H3() throws RemoteException;

    void H9(String str) throws RemoteException;

    String Hf() throws RemoteException;

    void I3(boolean z2) throws RemoteException;

    String I6() throws RemoteException;

    String Ia() throws RemoteException;

    byte[] J2() throws RemoteException;

    String J6() throws RemoteException;

    String J8() throws RemoteException;

    boolean Ja() throws RemoteException;

    void K4(String str) throws RemoteException;

    void Ka(String str) throws RemoteException;

    int L2() throws RemoteException;

    boolean La() throws RemoteException;

    String Ld() throws RemoteException;

    void M5(String str) throws RemoteException;

    String Ma() throws RemoteException;

    String Me() throws RemoteException;

    String Mg() throws RemoteException;

    void Oa(String str) throws RemoteException;

    boolean Ob() throws RemoteException;

    int P6() throws RemoteException;

    void Q3(String str) throws RemoteException;

    String Qc() throws RemoteException;

    void Qf(String str) throws RemoteException;

    String Qg() throws RemoteException;

    void S1(String str) throws RemoteException;

    void T4(String str) throws RemoteException;

    String Ta() throws RemoteException;

    List<String> Ud() throws RemoteException;

    int V9() throws RemoteException;

    void W3(String str) throws RemoteException;

    Taillight W8() throws RemoteException;

    AvatarDeckData Wf() throws RemoteException;

    void X6(String str) throws RemoteException;

    String Y4() throws RemoteException;

    String Y6() throws RemoteException;

    String Y7() throws RemoteException;

    boolean Z1() throws RemoteException;

    String Z2() throws RemoteException;

    void Zb(String str) throws RemoteException;

    String a2() throws RemoteException;

    String a5() throws RemoteException;

    void ac(String str) throws RemoteException;

    void b8(long j) throws RemoteException;

    String c4() throws RemoteException;

    String c6() throws RemoteException;

    String ce() throws RemoteException;

    String da() throws RemoteException;

    String de() throws RemoteException;

    void dg(int i) throws RemoteException;

    int e0() throws RemoteException;

    int e2() throws RemoteException;

    void e3(boolean z2) throws RemoteException;

    void fh(String str) throws RemoteException;

    void g2(boolean z2) throws RemoteException;

    void g3(String str) throws RemoteException;

    String getCountryCode() throws RemoteException;

    String h5() throws RemoteException;

    void h8(String str) throws RemoteException;

    byte[] h9() throws RemoteException;

    void he(String str) throws RemoteException;

    int ia() throws RemoteException;

    void ig(String str) throws RemoteException;

    String j8() throws RemoteException;

    String jc() throws RemoteException;

    String k2() throws RemoteException;

    void k6(String str) throws RemoteException;

    boolean k9() throws RemoteException;

    String ka() throws RemoteException;

    int kf() throws RemoteException;

    void l4(String str) throws RemoteException;

    String l7() throws RemoteException;

    boolean la() throws RemoteException;

    String m5() throws RemoteException;

    boolean n7() throws RemoteException;

    String na() throws RemoteException;

    String name() throws RemoteException;

    UserAuthData o6() throws RemoteException;

    boolean o7() throws RemoteException;

    String oa() throws RemoteException;

    String p8() throws RemoteException;

    void p9(int i) throws RemoteException;

    void q2(String str) throws RemoteException;

    void q6(String str) throws RemoteException;

    void s7(boolean z2) throws RemoteException;

    ProxyInfo sa() throws RemoteException;

    long sc() throws RemoteException;

    void setNickName(String str) throws RemoteException;

    String t2() throws RemoteException;

    void t9(boolean z2) throws RemoteException;

    void tg(long j) throws RemoteException;

    void u5(String str) throws RemoteException;

    void v9(String str) throws RemoteException;

    byte x1() throws RemoteException;

    void xf(ArrayList arrayList) throws RemoteException;

    String ya() throws RemoteException;

    String z7() throws RemoteException;
}

~~~

### video/like/chb.java
~~~java
package video.like;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import java.util.HashMap;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import video.like.ada;
import video.like.c6b;
import video.like.d0b;
import video.like.kca;
import video.like.o7b;
import video.like.oja;
import video.like.s7b;
import video.like.zua;

/* loaded from: classes3.dex */
public interface chb extends IInterface {

    public static abstract class z extends Binder implements chb {

        /* renamed from: video.like.chb$z$z, reason: collision with other inner class name */
        private static class C1273z implements chb {
            private IBinder z;

            C1273z(IBinder iBinder) {
                this.z = iBinder;
            }

            @Override // video.like.chb
            public final void Bd(c6b c6bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(c6bVar);
                    this.z.transact(61, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Cd(HashMap hashMap) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeMap(hashMap);
                    this.z.transact(59, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Ce(long j, String str, zua zuaVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(7, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void D0(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(26, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void D2(long j, byte[] bArr, byte b, int i, int i2, byte b2, int i3, boolean z, boolean z2, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    obtain.writeByte(b);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeByte(b2);
                    obtain.writeInt(i3);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeInt(z2 ? 1 : 0);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(20, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void D9(int i, byte[] bArr, int i2, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    obtain.writeInt(i2);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(13, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Dd() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(15, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void E(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(23, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void E2(String str, int i, String str2, int i2, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    obtain.writeInt(i2);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(63, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Eg(int i, byte[] bArr, int i2, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(i);
                    obtain.writeByteArray(bArr);
                    obtain.writeInt(i2);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(12, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Gg(kca kcaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(kcaVar);
                    this.z.transact(33, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void I1(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(53, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final long Ib() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(39, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Kd(boolean z) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(z ? 1 : 0);
                    this.z.transact(56, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void M2(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    this.z.transact(3, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Mb() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(38, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final long O5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(2, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final String T2() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(30, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Td() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(22, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void U6(zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(11, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void U8(o7b o7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(o7bVar);
                    this.z.transact(16, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Va(ada adaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(adaVar);
                    this.z.transact(44, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final IBinder W(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    this.z.transact(37, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readStrongBinder();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void W5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(21, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void Xg(boolean z, s7b s7bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(s7bVar);
                    this.z.transact(29, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public final IBinder asBinder() {
                return this.z;
            }

            @Override // video.like.chb
            public final int f1() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(42, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void f5() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(19, obtain, obtain2, 0);
                    obtain2.readException();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final int fb() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(66, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final long ha() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(40, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final long i4() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(34, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readLong();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void j3(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    this.z.transact(51, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void j5(String str, int i, String str2, String str3, int i2, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeInt(i2);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(64, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void j9(long j, byte[] bArr, boolean z, int i, int i2, byte b, int i3, boolean z2, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    obtain.writeInt(0);
                    obtain.writeInt(i);
                    obtain.writeInt(i2);
                    obtain.writeByte(b);
                    obtain.writeInt(i3);
                    obtain.writeInt(z2 ? 1 : 0);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(5, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void jd(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    this.z.transact(57, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void lh(long j, byte[] bArr, boolean z, zua zuaVar, String[] strArr, String[] strArr2, String str, int i, byte b, int i2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    obtain.writeInt(z ? 1 : 0);
                    obtain.writeStrongInterface(zuaVar);
                    obtain.writeStringArray(strArr);
                    obtain.writeStringArray(strArr2);
                    obtain.writeString(str);
                    obtain.writeInt(i);
                    obtain.writeByte(b);
                    obtain.writeInt(i2);
                    this.z.transact(4, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void m2(String str, String str2, String str3, byte[] bArr, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeString(str3);
                    obtain.writeByteArray(bArr);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(65, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void m6(String str, String str2) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    this.z.transact(32, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void r1(int[] iArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeIntArray(iArr);
                    this.z.transact(24, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void rc(long j, String str, zua zuaVar, byte[] bArr) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeLong(j);
                    obtain.writeByteArray(bArr);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(62, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void rd(String str, String str2, int i, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(9, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void sf(String str, String str2, int i, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeString(str2);
                    obtain.writeInt(i);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(6, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void t7(String str, zua zuaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    obtain.writeStrongInterface(zuaVar);
                    this.z.transact(8, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void td(String str) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeString(str);
                    this.z.transact(36, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final String u6() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(1, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readString();
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void ug(d0b d0bVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(d0bVar);
                    this.z.transact(31, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final void x7(oja ojaVar) throws RemoteException {
                Parcel obtain = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    obtain.writeStrongInterface(ojaVar);
                    this.z.transact(58, obtain, null, 1);
                } finally {
                    obtain.recycle();
                }
            }

            @Override // video.like.chb
            public final boolean yf() throws RemoteException {
                Parcel obtain = Parcel.obtain();
                Parcel obtain2 = Parcel.obtain();
                try {
                    obtain.writeInterfaceToken("com.yy.sdk.client.IYYClient");
                    this.z.transact(60, obtain, obtain2, 0);
                    obtain2.readException();
                    return obtain2.readInt() != 0;
                } finally {
                    obtain2.recycle();
                    obtain.recycle();
                }
            }
        }

        public z() {
            attachInterface(this, "com.yy.sdk.client.IYYClient");
        }

        public static chb y(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.yy.sdk.client.IYYClient");
            return (queryLocalInterface == null || !(queryLocalInterface instanceof chb)) ? new C1273z(iBinder) : (chb) queryLocalInterface;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return this;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        @Override // android.os.Binder
        public final boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) throws RemoteException {
            d0b c1279z;
            kca c1388z;
            ada c1262z;
            oja c1440z;
            c6b c1272z;
            if (i >= 1 && i <= 16777215) {
                parcel.enforceInterface("com.yy.sdk.client.IYYClient");
            }
            if (i == 1598968902) {
                parcel2.writeString("com.yy.sdk.client.IYYClient");
                return true;
            }
            switch (i) {
                case 1:
                    String u6 = ((cas) this).u6();
                    parcel2.writeNoException();
                    parcel2.writeString(u6);
                    return true;
                case 2:
                    long j = vbs.y;
                    parcel2.writeNoException();
                    parcel2.writeLong(j);
                    return true;
                case 3:
                    ((cas) this).M2(parcel.readString());
                    return true;
                case 4:
                    ((cas) this).lh(parcel.readLong(), parcel.createByteArray(), parcel.readInt() != 0, zua.z.z(parcel.readStrongBinder()), parcel.createStringArray(), parcel.createStringArray(), parcel.readString(), parcel.readInt(), parcel.readByte(), parcel.readInt());
                    return true;
                case 5:
                    ((cas) this).j9(parcel.readLong(), parcel.createByteArray(), parcel.readInt() != 0, parcel.readInt(), parcel.readInt(), parcel.readByte(), parcel.readInt(), parcel.readInt() != 0, zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 6:
                    ((cas) this).sf(parcel.readString(), parcel.readString(), parcel.readInt(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 7:
                    ((cas) this).Ce(parcel.readLong(), parcel.readString(), zua.z.z(parcel.readStrongBinder()), parcel.createByteArray());
                    return true;
                case 8:
                    ((cas) this).t7(parcel.readString(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 9:
                    ((cas) this).rd(parcel.readString(), parcel.readString(), parcel.readInt(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 10:
                    ((cas) this).v1(parcel.readLong(), parcel.readString(), zua.z.z(parcel.readStrongBinder()), parcel.createByteArray());
                    return true;
                case 11:
                    ((cas) this).U6(zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 12:
                    ((cas) this).Eg(parcel.readInt(), parcel.createByteArray(), parcel.readInt(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 13:
                    ((cas) this).D9(parcel.readInt(), parcel.createByteArray(), parcel.readInt(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 14:
                    AppExecutors.g().a(TaskType.NETWORK, new zas((cas) this, zua.z.z(parcel.readStrongBinder()), parcel.readInt(), parcel.readString()));
                    return true;
                case 15:
                    ((cas) this).Dd();
                    return true;
                case 16:
                    ((cas) this).U8(o7b.y.z(parcel.readStrongBinder()));
                    return true;
                case 17:
                    ((cas) this).i3(parcel.readInt() != 0);
                    return true;
                case 18:
                    ((cas) this).p2(parcel.readInt() != 0);
                    return true;
                case 19:
                    tjf.v();
                    parcel2.writeNoException();
                    return true;
                case 20:
                    ((cas) this).D2(parcel.readLong(), parcel.createByteArray(), parcel.readByte(), parcel.readInt(), parcel.readInt(), parcel.readByte(), parcel.readInt(), parcel.readInt() != 0, parcel.readInt() != 0, zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 21:
                    ((cas) this).W5();
                    parcel2.writeNoException();
                    return true;
                case 22:
                    ((cas) this).Td();
                    parcel2.writeNoException();
                    return true;
                case 23:
                    ((cas) this).E(parcel.readInt() != 0);
                    return true;
                case 24:
                    ((cas) this).r1(parcel.createIntArray());
                    return true;
                case 25:
                    ((cas) this).R2(parcel.createIntArray());
                    return true;
                case 26:
                    ((cas) this).D0(parcel.readInt() != 0);
                    return true;
                case 27:
                    ((cas) this).j2(parcel.readLong(), parcel.readByte());
                    return true;
                case 28:
                    ((cas) this).n2(parcel.readByte(), parcel.readInt(), parcel.readLong());
                    return true;
                case 29:
                    ((cas) this).Xg(parcel.readInt() != 0, s7b.z.z(parcel.readStrongBinder()));
                    return true;
                case 30:
                    String T2 = ((cas) this).T2();
                    parcel2.writeNoException();
                    parcel2.writeString(T2);
                    return true;
                case 31:
                    IBinder readStrongBinder = parcel.readStrongBinder();
                    if (readStrongBinder == null) {
                        c1279z = null;
                    } else {
                        IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.yy.sdk.client.INotifyListener");
                        c1279z = (queryLocalInterface == null || !(queryLocalInterface instanceof d0b)) ? new d0b.z.C1279z(readStrongBinder) : (d0b) queryLocalInterface;
                    }
                    ((cas) this).ug(c1279z);
                    return true;
                case 32:
                    ((cas) this).m6(parcel.readString(), parcel.readString());
                    return true;
                case 33:
                    IBinder readStrongBinder2 = parcel.readStrongBinder();
                    if (readStrongBinder2 == null) {
                        c1388z = null;
                    } else {
                        IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("sg.bigo.sdk.blivestat.IBLiveStatisSender");
                        c1388z = (queryLocalInterface2 == null || !(queryLocalInterface2 instanceof kca)) ? new kca.z.C1388z(readStrongBinder2) : (kca) queryLocalInterface2;
                    }
                    ((cas) this).Gg(c1388z);
                    return true;
                case 34:
                    long i4 = ((cas) this).i4();
                    parcel2.writeNoException();
                    parcel2.writeLong(i4);
                    return true;
                case 35:
                    ci0.d().g = parcel.readInt();
                    return true;
                case 36:
                    r8n.b(parcel.readString());
                    return true;
                case 37:
                    IBinder W = ((cas) this).W(parcel.readString());
                    parcel2.writeNoException();
                    parcel2.writeStrongBinder(W);
                    return true;
                case 38:
                case 50:
                    return true;
                case 39:
                    long j2 = cas.B;
                    parcel2.writeNoException();
                    parcel2.writeLong(j2);
                    return true;
                case 40:
                    long j3 = cas.C;
                    parcel2.writeNoException();
                    parcel2.writeLong(j3);
                    return true;
                case 41:
                    ((cas) this).K2(parcel.readInt());
                    return true;
                case 42:
                    int f1 = ((cas) this).f1();
                    parcel2.writeNoException();
                    parcel2.writeInt(f1);
                    return true;
                case 43:
                    ((cas) this).I2(parcel.readInt());
                    return true;
                case 44:
                    IBinder readStrongBinder3 = parcel.readStrongBinder();
                    if (readStrongBinder3 == null) {
                        c1262z = null;
                    } else {
                        IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.yy.sdk.service.IBooleanResultListener");
                        c1262z = (queryLocalInterface3 == null || !(queryLocalInterface3 instanceof ada)) ? new ada.z.C1262z(readStrongBinder3) : (ada) queryLocalInterface3;
                    }
                    ((cas) this).Va(c1262z);
                    return true;
                case 45:
                    sg.bigo.live.storage.w.z().c(parcel.readString());
                    return true;
                case 46:
                    sg.bigo.live.storage.w.z().e(parcel.readInt() != 0);
                    return true;
                case 47:
                    sg.bigo.live.storage.w.z().d(parcel.readInt() != 0);
                    return true;
                case 48:
                    ((cas) this).l3(parcel.readInt() != 0);
                    return true;
                case 49:
                    ((cas) this).v2(parcel.readString());
                    return true;
                case 51:
                    ((cas) this).j3(parcel.readString());
                    return true;
                case 52:
                    int m1 = ((cas) this).m1();
                    parcel2.writeNoException();
                    parcel2.writeInt(m1);
                    return true;
                case 53:
                    ((cas) this).I1(parcel.readInt() != 0);
                    return true;
                case 54:
                    boolean q1 = ((cas) this).q1();
                    parcel2.writeNoException();
                    parcel2.writeInt(q1 ? 1 : 0);
                    return true;
                case 55:
                    String l1 = ((cas) this).l1();
                    parcel2.writeNoException();
                    parcel2.writeString(l1);
                    return true;
                case 56:
                    n1l.w(parcel.readInt() != 0);
                    return true;
                case 57:
                    ((cas) this).jd(parcel.readString());
                    return true;
                case 58:
                    IBinder readStrongBinder4 = parcel.readStrongBinder();
                    if (readStrongBinder4 == null) {
                        c1440z = null;
                    } else {
                        IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("sg.bigo.sdk.network.ipc.IFcmTokenListener");
                        c1440z = (queryLocalInterface4 == null || !(queryLocalInterface4 instanceof oja)) ? new oja.z.C1440z(readStrongBinder4) : (oja) queryLocalInterface4;
                    }
                    ((cas) this).x7(c1440z);
                    return true;
                case 59:
                    ((cas) this).Cd(parcel.readHashMap(getClass().getClassLoader()));
                    return true;
                case 60:
                    boolean yf = ((cas) this).yf();
                    parcel2.writeNoException();
                    parcel2.writeInt(yf ? 1 : 0);
                    return true;
                case 61:
                    IBinder readStrongBinder5 = parcel.readStrongBinder();
                    if (readStrongBinder5 == null) {
                        c1272z = null;
                    } else {
                        IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("sg.bigo.live.aidl.IPushHandlerManager");
                        c1272z = (queryLocalInterface5 == null || !(queryLocalInterface5 instanceof c6b)) ? new c6b.z.C1272z(readStrongBinder5) : (c6b) queryLocalInterface5;
                    }
                    ((cas) this).Bd(c1272z);
                    return true;
                case 62:
                    ((cas) this).rc(parcel.readLong(), parcel.readString(), zua.z.z(parcel.readStrongBinder()), parcel.createByteArray());
                    return true;
                case 63:
                    ((cas) this).E2(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readInt(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 64:
                    ((cas) this).j5(parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readString(), parcel.readInt(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 65:
                    ((cas) this).m2(parcel.readString(), parcel.readString(), parcel.readString(), parcel.createByteArray(), zua.z.z(parcel.readStrongBinder()));
                    return true;
                case 66:
                    int fb = ((cas) this).fb();
                    parcel2.writeNoException();
                    parcel2.writeInt(fb);
                    return true;
                default:
                    return super.onTransact(i, parcel, parcel2, i2);
            }
        }
    }

    void Bd(c6b c6bVar) throws RemoteException;

    void Cd(HashMap hashMap) throws RemoteException;

    void Ce(long j, String str, zua zuaVar, byte[] bArr) throws RemoteException;

    void D0(boolean z2) throws RemoteException;

    void D2(long j, byte[] bArr, byte b, int i, int i2, byte b2, int i3, boolean z2, boolean z3, zua zuaVar) throws RemoteException;

    void D9(int i, byte[] bArr, int i2, zua zuaVar) throws RemoteException;

    void Dd() throws RemoteException;

    void E(boolean z2) throws RemoteException;

    void E2(String str, int i, String str2, int i2, zua zuaVar) throws RemoteException;

    void Eg(int i, byte[] bArr, int i2, zua zuaVar) throws RemoteException;

    void Gg(kca kcaVar) throws RemoteException;

    void I1(boolean z2) throws RemoteException;

    long Ib() throws RemoteException;

    void Kd(boolean z2) throws RemoteException;

    void M2(String str) throws RemoteException;

    void Mb() throws RemoteException;

    long O5() throws RemoteException;

    String T2() throws RemoteException;

    void Td() throws RemoteException;

    void U6(zua zuaVar) throws RemoteException;

    void U8(o7b o7bVar) throws RemoteException;

    void Va(ada adaVar) throws RemoteException;

    IBinder W(String str) throws RemoteException;

    void W5() throws RemoteException;

    void Xg(boolean z2, s7b s7bVar) throws RemoteException;

    int f1() throws RemoteException;

    void f5() throws RemoteException;

    int fb() throws RemoteException;

    long ha() throws RemoteException;

    long i4() throws RemoteException;

    void j3(String str) throws RemoteException;

    void j5(String str, int i, String str2, String str3, int i2, zua zuaVar) throws RemoteException;

    void j9(long j, byte[] bArr, boolean z2, int i, int i2, byte b, int i3, boolean z3, zua zuaVar) throws RemoteException;

    void jd(String str) throws RemoteException;

    void lh(long j, byte[] bArr, boolean z2, zua zuaVar, String[] strArr, String[] strArr2, String str, int i, byte b, int i2) throws RemoteException;

    void m2(String str, String str2, String str3, byte[] bArr, zua zuaVar) throws RemoteException;

    void m6(String str, String str2) throws RemoteException;

    void r1(int[] iArr) throws RemoteException;

    void rc(long j, String str, zua zuaVar, byte[] bArr) throws RemoteException;

    void rd(String str, String str2, int i, zua zuaVar) throws RemoteException;

    void sf(String str, String str2, int i, zua zuaVar) throws RemoteException;

    void t7(String str, zua zuaVar) throws RemoteException;

    void td(String str) throws RemoteException;

    String u6() throws RemoteException;

    void ug(d0b d0bVar) throws RemoteException;

    void x7(oja ojaVar) throws RemoteException;

    boolean yf() throws RemoteException;
}

~~~

### video/like/cas.java
~~~java
package video.like;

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

~~~

### additional: video/like/fzq.java
~~~java
package video.like;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.yy.iheima.CompatBaseActivity;
import com.yy.sdk.module.videocommunity.data.CommunityLabelEntry;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.eventbus.LocalBus;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.ad.ADModule;
import sg.bigo.live.bigostat.info.stat.atlas.AtlasPlayerStatHelper;
import sg.bigo.live.bigostat.info.stat.atlas.SDKAtlasPlayerStat;
import sg.bigo.live.bigostat.info.stat.atlas.SDKAtlasPlayerStatHelper;
import sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource;
import sg.bigo.live.community.mediashare.detail.recommend.RepostFeedPuller;
import sg.bigo.live.community.mediashare.detail.utils.VideoDetailBean;
import sg.bigo.live.community.mediashare.puller.HotSpotPolyPuller;
import sg.bigo.live.explore.news.DailyNewsFragment;
import sg.bigo.live.explore.news.NewsRecorder;
import sg.bigo.live.uid.Uid;

/* loaded from: classes7.dex */
public final class fzq {

    public /* synthetic */ class z {
        public static final /* synthetic */ int[] z;

        static {
            int[] iArr = new int[VideoDetailBean.SourceType.values().length];
            try {
                iArr[VideoDetailBean.SourceType.SINGLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VideoDetailBean.SourceType.TOPVIEWAD_FROM_SPLASH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VideoDetailBean.SourceType.TOPVIEWAD_FROM_LIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VideoDetailBean.SourceType.FIND_FRIEND_REC_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[VideoDetailBean.SourceType.DEEPLINK_WITH_PULLER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[VideoDetailBean.SourceType.BELL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[VideoDetailBean.SourceType.BELL_WITH_POSTID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[VideoDetailBean.SourceType.EMPTY.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[VideoDetailBean.SourceType.DEEPLINK.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[VideoDetailBean.SourceType.Unknown.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            z = iArr;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:109:0x04f1  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0515 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0515 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0541  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x064f  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0664  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0672  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x069c  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:190:0x074b  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x078c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0842 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x078f  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x066e  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x0601  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void z(@NotNull Context context, @Nullable View view, @NotNull VideoDetailBean bean) {
        boolean g;
        VideoDetailDataSource videoDetailDataSource;
        VideoDetailDataSource o;
        VideoDetailDataSource o2;
        sg.bigo.live.community.mediashare.puller.s0 g2;
        boolean z2;
        sg.bigo.live.community.mediashare.puller.s0 g3;
        HashMap hashMap;
        int i;
        String str;
        int i2;
        int i3;
        sg.bigo.live.bigostat.info.stat.w u;
        SDKAtlasPlayerStat y;
        VideoPost videoPost;
        long j;
        String V;
        sg.bigo.live.bigostat.info.stat.w u2;
        VideoDetailDataSource l;
        VideoDetailDataSource.DetailData videoPost2Detail;
        String ivalue;
        byte b;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
        if (VideoPost.n0(bean.H) && ((b = bean.n) == 9 || b == 10)) {
            CompatBaseActivity compatBaseActivity = context instanceof CompatBaseActivity ? (CompatBaseActivity) context : null;
            if (compatBaseActivity != null) {
                compatBaseActivity.Ni(C2433R.string.cmb, C2433R.string.dxh);
            } else {
                hrp.u("LongVideoPuller", "checkLongVideoValid error context ");
            }
            g = false;
        } else {
            g = bean.z == VideoDetailBean.SourceType.TOPVIEWAD_FROM_SPLASH ? ADModule.z.g() : true;
        }
        if (g) {
            efb x2 = kv8.x();
            Intent intent = new Intent(context, x2 != null ? x2.e() : null);
            yu1.z();
            if (!ij0.z && bean.f != 68) {
                sg.bigo.live.pref.z.x().j5.a(true);
            }
            if (bean.y == 1) {
                nm9.B();
            }
            int i4 = bean.H;
            if (bean.F) {
                neg.C.y(VideoPost.n0(i4));
            }
            if (ij0.z) {
                bean.f = 74;
            }
            if (!(context instanceof Activity)) {
                intent.setFlags(268435456);
            }
            intent.putExtra("is_from_inside_push", bean.J);
            intent.putExtra("entrance_type", bean.f);
            intent.putExtra("entrance_child_type", bean.g);
            intent.putExtra("push_type", bean.o);
            intent.putExtra("push_content_type", bean.p);
            intent.putExtra("jump_push_type", bean.q);
            intent.putExtra("key_from_which_tab", bean.y);
            intent.putExtra("key_from_position", bean.f7519x);
            intent.putExtra("key_position_in_list", bean.w);
            intent.putExtra("key_from_index", bean.v);
            intent.putExtra("key_init_post_id", bean.u);
            intent.putExtra("key_with_data", bean.F);
            intent.putExtra("key_from_hotspot", false);
            intent.putExtra("key_search_id", bean.I);
            intent.putExtra("key_tag_id", 0L);
            intent.putExtra("key_topic_music_type", bean.N);
            intent.putExtra("is_clappers_card", bean.R);
            intent.putExtra("key_is_follow_rec", bean.U);
            intent.putExtra("key_other_profile_ad_switch_enable", bean.W);
            intent.putExtra("key_other_profile_user_avatar_url", bean.b0);
            intent.putExtra("key_other_profile_peer_uid", bean.X);
            intent.putExtra("key_other_profile_user_role", bean.Y);
            intent.putExtra("key_other_profile_list_type", bean.Z);
            intent.putExtra("key_other_profile_user_relation", bean.a0);
            intent.putExtra("key_im_share_post_data", bean.c0);
            intent.putExtra("key_profile_repost_user", bean.e0);
            intent.putExtra("rec_multi_target_tag", bean.d0);
            Bundle bundle = bean.G;
            if (bundle != null) {
                intent.putExtras(bundle);
            }
            if (!TextUtils.isEmpty(bean.k)) {
                intent.putExtra("source", bean.k);
            }
            if (!TextUtils.isEmpty(bean.l)) {
                intent.putExtra("open_with", bean.l);
            }
            long j2 = bean.f7516m;
            if (j2 != 0) {
                intent.putExtra("push_seq_id", j2);
            }
            if (!TextUtils.isEmpty(bean.f7517r)) {
                intent.putExtra("key_push_tag", bean.f7517r);
            }
            long j3 = bean.f7518s;
            if (j3 != 0) {
                intent.putExtra("key_event_id", j3);
            }
            if (!TextUtils.isEmpty(bean.e)) {
                intent.putExtra("key_parent_page", bean.e);
            }
            if (!TextUtils.isEmpty(bean.c)) {
                intent.putExtra("key_country", bean.c);
            }
            if (bean.d) {
                intent.putExtra("music_from_record", true);
            }
            if (!TextUtils.isEmpty(null)) {
                intent.putExtra("key_hotspot_title", (String) null);
            }
            long j4 = bean.h;
            if (j4 > 0) {
                intent.putExtra("entrance_comment_id", j4);
                intent.putExtra("entrance_reply_comment_id", bean.i);
                intent.putExtra("entrance_origin_comment_id", bean.j);
            }
            Object obj = bean.M;
            if (obj != null) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Parcelable");
                intent.putExtra("key_video_topic", (Parcelable) obj);
            }
            long j5 = bean.V;
            if (j5 > 0) {
                intent.putExtra("wp_hashtag_id", j5);
            }
            Uid uid = bean.Q;
            Intrinsics.checkNotNullParameter(intent, "intent");
            intent.putExtra("duet_owner_uid", (Parcelable) uid);
            long j6 = bean.u;
            VideoDetailBean.SourceType sourceType = bean.z;
            VideoDetailBean.SourceType sourceType2 = VideoDetailBean.SourceType.SINGLE;
            if (sourceType == sourceType2) {
                VideoSimpleItem videoSimpleItem = bean.B;
                if (videoSimpleItem != null) {
                    j6 = videoSimpleItem.post_id;
                }
            } else if (sourceType == VideoDetailBean.SourceType.BELL) {
                j6 = bean.A.z;
            }
            String str2 = bean.b;
            if (sourceType == sourceType2) {
                VideoSimpleItem videoSimpleItem2 = bean.B;
                if (videoSimpleItem2 != null) {
                    str2 = videoSimpleItem2.video_url;
                }
            } else if (sourceType == VideoDetailBean.SourceType.BELL) {
                str2 = bean.A.h;
            }
            String str3 = str2 == null ? "" : str2;
            long longValue = sourceType == sourceType2 ? bean.B.poster_uid.longValue() : bean.E;
            VideoDetailBean.SourceType sourceType3 = bean.z;
            switch (sourceType3 == null ? -1 : z.z[sourceType3.ordinal()]) {
                case 1:
                    if (bean.B != null) {
                        videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 99);
                        videoDetailDataSource.o0(bean.B);
                        break;
                    }
                    videoDetailDataSource = null;
                    break;
                case 2:
                    z9a z9aVar = (z9a) gw1.y(z9a.class);
                    s5 J = z9aVar != null ? z9aVar.J(true) : null;
                    Intrinsics.checkNotNull(J);
                    o = VideoDetailDataSource.o(VideoDetailDataSource.P(), 29);
                    o.q0(true);
                    o.a(VideoDetailDataSource.DetailData.topView(J));
                    videoDetailDataSource = o;
                    break;
                case 3:
                default:
                    videoDetailDataSource = null;
                    break;
                case 4:
                    if (bean.D == 23 && bean.E != 0) {
                        o = VideoDetailDataSource.o(bean.a, 23);
                        o.q0(true);
                        sg.bigo.live.community.mediashare.puller.s0 g4 = sg.bigo.live.community.mediashare.puller.s0.g(o.n(), 23);
                        if (g4 instanceof sg.bigo.live.community.mediashare.puller.i0) {
                            Uid.y yVar = Uid.Companion;
                            long j7 = bean.E;
                            yVar.getClass();
                            ((sg.bigo.live.community.mediashare.puller.i0) g4).L0(Uid.y.y(j7));
                        }
                        videoDetailDataSource = o;
                        break;
                    }
                    videoDetailDataSource = null;
                    break;
                case 5:
                    int i5 = bean.D;
                    if (i5 == 23 && bean.E != 0) {
                        o2 = VideoDetailDataSource.o(VideoDetailDataSource.P(), 23);
                        o2.q0(true);
                        sg.bigo.live.community.mediashare.puller.s0 g5 = sg.bigo.live.community.mediashare.puller.s0.g(o2.n(), 23);
                        if (g5 instanceof sg.bigo.live.community.mediashare.puller.i0) {
                            Uid.y yVar2 = Uid.Companion;
                            long j8 = bean.E;
                            yVar2.getClass();
                            ((sg.bigo.live.community.mediashare.puller.i0) g5).L0(Uid.y.y(j8));
                            z2 = true;
                        }
                        z2 = false;
                    } else if (i5 == 21) {
                        o2 = VideoDetailDataSource.o(VideoDetailDataSource.P(), 21);
                        o2.q0(true);
                        sg.bigo.live.community.mediashare.puller.s0 g6 = sg.bigo.live.community.mediashare.puller.s0.g(o2.n(), 21);
                        if (g6 instanceof sg.bigo.live.community.mediashare.puller.a0) {
                            ((sg.bigo.live.community.mediashare.puller.a0) g6).u0(bean.f7518s);
                            z2 = true;
                        }
                        z2 = false;
                    } else if (i5 == 31 || i5 == 34 || i5 == 1) {
                        if (i5 == 1) {
                            o2 = VideoDetailDataSource.p(1);
                            g2 = sg.bigo.live.community.mediashare.puller.s0.f(bean.D);
                            Intrinsics.checkNotNullExpressionValue(g2, "get(...)");
                        } else {
                            o2 = VideoDetailDataSource.o(VideoDetailDataSource.P(), bean.D);
                            o2.q0(true);
                            g2 = sg.bigo.live.community.mediashare.puller.s0.g(o2.n(), bean.D);
                            Intrinsics.checkNotNullExpressionValue(g2, "get(...)");
                        }
                        if (g2 instanceof sg.bigo.live.community.mediashare.puller.x) {
                            sg.bigo.live.explore.news.d z3 = sg.bigo.live.explore.news.e.z(new NewsRecorder(bean.f7518s));
                            sg.bigo.live.community.mediashare.puller.x xVar = (sg.bigo.live.community.mediashare.puller.x) g2;
                            xVar.A0(bean.f7518s);
                            xVar.C0(z3);
                        } else {
                            if (g2 instanceof sg.bigo.live.community.mediashare.puller.d0) {
                                ((sg.bigo.live.community.mediashare.puller.d0) g2).u0(bean.f7518s);
                            }
                            z2 = false;
                        }
                        z2 = true;
                    } else {
                        z2 = false;
                        o2 = null;
                    }
                    if (z2) {
                        videoDetailDataSource = o2;
                    } else {
                        videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 29);
                        videoDetailDataSource.q0(true);
                    }
                    VideoDetailDataSource.DetailData detailData = new VideoDetailDataSource.DetailData();
                    detailData.postId = bean.u;
                    detailData.check_status = bean.n;
                    if (!TextUtils.isEmpty(bean.b)) {
                        detailData.videoUrl = bean.b;
                    }
                    CommunityLabelEntry communityLabelEntry = bean.C;
                    if (communityLabelEntry != null) {
                        detailData.communityLabelEntry = communityLabelEntry;
                    }
                    detailData.postType = bean.H;
                    Intrinsics.checkNotNull(videoDetailDataSource);
                    videoDetailDataSource.a(detailData);
                    break;
                case 6:
                    videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 99);
                    videoDetailDataSource.p0(bean.A);
                    break;
                case 7:
                    videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 99);
                    videoDetailDataSource.n0(j6);
                    break;
                case 8:
                    intent.putExtra("key_cus_puller_type", bean.D);
                    int i6 = bean.D;
                    if (i6 == 21) {
                        videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 21);
                        videoDetailDataSource.q0(true);
                        intent.putExtra("key_refreshable", true);
                        g3 = sg.bigo.live.community.mediashare.puller.s0.g(videoDetailDataSource.n(), 21);
                        if (g3 instanceof sg.bigo.live.community.mediashare.puller.a0) {
                            ((sg.bigo.live.community.mediashare.puller.a0) g3).u0(bean.f7518s);
                        }
                    } else if (i6 == 38) {
                        videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 38);
                        videoDetailDataSource.q0(true);
                        intent.putExtra("key_refreshable", true);
                        g3 = sg.bigo.live.community.mediashare.puller.s0.g(videoDetailDataSource.n(), 38);
                        if (g3 instanceof HotSpotPolyPuller) {
                            ((HotSpotPolyPuller) g3).G0(bean.f7518s);
                        }
                    } else if (i6 != 51) {
                        videoDetailDataSource = null;
                        g3 = null;
                    } else {
                        videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 51);
                        videoDetailDataSource.q0(true);
                        intent.putExtra("key_refreshable", true);
                        g3 = sg.bigo.live.community.mediashare.puller.s0.g(videoDetailDataSource.n(), 51);
                        if (g3 instanceof RepostFeedPuller) {
                            ((RepostFeedPuller) g3).B0(bean.u);
                        }
                    }
                    if (g3 != null) {
                        g3.X(true, null);
                        break;
                    }
                    break;
                case 9:
                    videoDetailDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 99);
                    VideoDetailDataSource.DetailData n0 = videoDetailDataSource.n0(j6);
                    Uid.y yVar3 = Uid.Companion;
                    long j9 = bean.E;
                    yVar3.getClass();
                    n0.postUid = Uid.y.y(j9);
                    n0.videoUrl = str3;
                    break;
            }
            int n = videoDetailDataSource != null ? videoDetailDataSource.n() : bean.a;
            if (n == 2 && (l = VideoDetailDataSource.l(n)) != null) {
                int i7 = bean.w;
                StringBuilder sb = new StringBuilder();
                int i8 = 1;
                for (int i9 = 4; i8 <= i9; i9 = 4) {
                    int i10 = i7 + i8;
                    if (i10 >= 0) {
                        sg.bigo.live.community.mediashare.puller.s0 U = l.U();
                        if (U.t()) {
                            ArrayList j10 = U.j();
                            if (j10 != null && i10 < j10.size()) {
                                videoPost2Detail = VideoDetailDataSource.DetailData.videoSimplePost2Detail((VideoSimpleItem) j10.get(i10));
                                if (videoPost2Detail == null && !TextUtils.isEmpty(videoPost2Detail.videoUrl)) {
                                    ivalue = videoPost2Detail.getIvalue();
                                    if (ivalue.length() > 0) {
                                        if (sb.length() == 0) {
                                            sb.append(ivalue);
                                        } else {
                                            sb.append(",");
                                            sb.append(ivalue);
                                        }
                                    }
                                }
                                i8++;
                            }
                        } else {
                            ArrayList j11 = U.j();
                            if (j11 != null && i10 < j11.size()) {
                                videoPost2Detail = VideoDetailDataSource.DetailData.videoPost2Detail((VideoPost) j11.get(i10));
                                if (videoPost2Detail == null) {
                                    ivalue = videoPost2Detail.getIvalue();
                                    if (ivalue.length() > 0) {
                                    }
                                }
                                i8++;
                            }
                        }
                    }
                    videoPost2Detail = null;
                    if (videoPost2Detail == null) {
                    }
                    i8++;
                }
                if (sb.length() != 0) {
                    hashMap = new HashMap();
                    hashMap.put(6, sb.toString());
                    i = bean.f;
                    if (i == 0) {
                        i = sg.bigo.live.bigostat.info.stat.u.c(bean.y);
                    }
                    if (bean.F) {
                        str = str3;
                    } else if (bean.y == 4) {
                        str = str3;
                        sg.bigo.live.bigostat.info.stat.u.w().L(i, bean.o, 0, j6, bean.J, false).M1 = (byte) (bean.h >= 0 ? 1 : 0);
                        SDKAtlasPlayerStatHelper.z.getClass();
                        SDKAtlasPlayerStatHelper z4 = SDKAtlasPlayerStatHelper.z.z();
                        int i11 = bean.o;
                        boolean z5 = bean.J;
                        int i12 = bean.U;
                        z4.getClass();
                        SDKAtlasPlayerStatHelper.d(i, i11, i12, j6, z5, false);
                    } else {
                        str = str3;
                        sg.bigo.live.bigostat.info.stat.u.w().L(i, bean.o, bean.U, j6, bean.J, false);
                        SDKAtlasPlayerStatHelper.z.getClass();
                        SDKAtlasPlayerStatHelper z6 = SDKAtlasPlayerStatHelper.z.z();
                        int i13 = bean.o;
                        boolean z7 = bean.J;
                        int i14 = bean.U;
                        z6.getClass();
                        SDKAtlasPlayerStatHelper.d(i, i13, i14, j6, z7, false);
                        int i15 = bean.y;
                        if (i15 == 27 || i15 == 16 || i15 == 17) {
                            sg.bigo.live.bigostat.info.stat.u w = sg.bigo.live.bigostat.info.stat.u.w();
                            int f = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
                            String str4 = bean.I;
                            sg.bigo.live.bigostat.info.stat.w u3 = w.u(f);
                            if (u3 != null) {
                                u3.k4 = str4;
                            }
                            SDKAtlasPlayerStatHelper z8 = SDKAtlasPlayerStatHelper.z.z();
                            AtlasPlayerStatHelper.f7305x.getClass();
                            int y2 = AtlasPlayerStatHelper.z.z().y();
                            String str5 = bean.I;
                            z8.getClass();
                            SDKAtlasPlayerStat y3 = SDKAtlasPlayerStatHelper.y(y2);
                            if (y3 != null) {
                                y3.k4 = str5;
                            }
                        }
                    }
                    if (79 != i || 80 == i || 46 == i) {
                        intent.putExtra("moment_source", bean.L);
                        intent.putExtra("moment_id", bean.K);
                        azq.n().k(Integer.valueOf(bean.L), "moment_source");
                        azq.n().k(Long.valueOf(bean.K), "moment_id");
                        bt0 bt0Var = bt0.v;
                        bt0Var.k(Integer.valueOf(bean.L), "moment_source");
                        bt0Var.k(Long.valueOf(bean.K), "moment_id");
                    }
                    if (bean.S) {
                        intent.putExtra("open_comment", true);
                    }
                    i2 = bean.T;
                    if (i2 > -1) {
                        intent.putExtra("follow_filter_tab", i2);
                    }
                    int i16 = sg.bigo.live.bigostat.info.stat.u.u;
                    i3 = i == 11 ? i != 83 ? 0 : 2 : 1;
                    if (i3 != 0) {
                        azq.n().k(Integer.valueOf(i3), "follow_video_list_type");
                        bt0.v.k(Integer.valueOf(i3), "follow_video_list_type");
                    }
                    sg.bigo.live.bigostat.info.stat.u w2 = sg.bigo.live.bigostat.info.stat.u.w();
                    int f2 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
                    long j12 = bean.f7518s;
                    u = w2.u(f2);
                    if (u != null) {
                        u.h4 = j12;
                    }
                    SDKAtlasPlayerStatHelper.z.getClass();
                    SDKAtlasPlayerStatHelper z9 = SDKAtlasPlayerStatHelper.z.z();
                    AtlasPlayerStatHelper.f7305x.getClass();
                    int y4 = AtlasPlayerStatHelper.z.z().y();
                    long j13 = bean.f7518s;
                    z9.getClass();
                    y = SDKAtlasPlayerStatHelper.y(y4);
                    if (y != null) {
                        y.h4 = j13;
                    }
                    if (bean.E != 0) {
                        sg.bigo.live.bigostat.info.stat.u.w().G(sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f(), bean.u, bean.E);
                        SDKAtlasPlayerStatHelper z10 = SDKAtlasPlayerStatHelper.z.z();
                        int y5 = AtlasPlayerStatHelper.z.z().y();
                        long j14 = bean.u;
                        long j15 = bean.E;
                        z10.getClass();
                        SDKAtlasPlayerStatHelper.c(y5, j14, j15);
                    }
                    videoPost = bean.A;
                    if (videoPost != null && !TextUtils.isEmpty(videoPost.V())) {
                        sg.bigo.live.bigostat.info.stat.u w3 = sg.bigo.live.bigostat.info.stat.u.w();
                        int f3 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
                        long j16 = bean.u;
                        V = bean.A.V();
                        u2 = w3.u(f3);
                        if (u2 != null && u2.J == j16) {
                            u2.l5 = V;
                        }
                        SDKAtlasPlayerStatHelper z11 = SDKAtlasPlayerStatHelper.z.z();
                        int y6 = AtlasPlayerStatHelper.z.z().y();
                        long j17 = bean.u;
                        String V2 = bean.A.V();
                        Intrinsics.checkNotNullExpressionValue(V2, "getUserAuthType(...)");
                        z11.getClass();
                        SDKAtlasPlayerStatHelper.b(y6, j17, V2);
                    }
                    j = bean.t;
                    if (j != 0) {
                        intent.putExtra("key_refer_session_id", j);
                        sg.bigo.live.bigostat.info.stat.u w4 = sg.bigo.live.bigostat.info.stat.u.w();
                        int f4 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
                        long j18 = bean.t;
                        sg.bigo.live.bigostat.info.stat.w u4 = w4.u(f4);
                        if (u4 != null) {
                            u4.j4 = j18;
                        }
                        SDKAtlasPlayerStatHelper z12 = SDKAtlasPlayerStatHelper.z.z();
                        int y7 = AtlasPlayerStatHelper.z.z().y();
                        long j19 = bean.t;
                        z12.getClass();
                        SDKAtlasPlayerStat y8 = SDKAtlasPlayerStatHelper.y(y7);
                        if (y8 != null) {
                            y8.j4 = j19;
                        }
                    }
                    intent.putExtra(DailyNewsFragment.KEY_FROM, n);
                    intent.putExtra("key_video_url", !TextUtils.isEmpty(str) ? "" : str);
                    intent.putExtra("key_post_type", bean.H);
                    if (!TextUtils.isEmpty(str)) {
                        if (VideoPost.n0(bean.H)) {
                            fjm fjmVar = fjm.u;
                            fjmVar.y = 0;
                            fjmVar.f13221x = 0;
                            fjmVar.w = 0;
                            fjmVar.v = -1L;
                            fjmVar.z = 0;
                        } else {
                            ifr urlInfo = new ifr();
                            urlInfo.z = str;
                            urlInfo.y = hashMap;
                            urlInfo.b = longValue == sg.bigo.live.storage.x.w();
                            urlInfo.c = kotlin.collections.r.c(new Pair(140, bean.P));
                            Intrinsics.checkNotNullParameter(urlInfo, "urlInfo");
                            nt1.m().l();
                            sg.bigo.live.community.mediashare.sdkvideoplayer.z u5 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u();
                            u5.d(urlInfo.z, urlInfo.y);
                            u5.I0(urlInfo.z, 0, null, true, urlInfo.b, urlInfo.c);
                            sg.bigo.live.bigostat.info.stat.u w5 = sg.bigo.live.bigostat.info.stat.u.w();
                            int f5 = u5.f();
                            sg.bigo.live.bigostat.info.stat.w u6 = w5.u(f5);
                            if (u6 != null) {
                                long elapsedRealtime = SystemClock.elapsedRealtime() - u6.l0;
                                sg.bigo.live.bigostat.info.stat.w u7 = w5.u(f5);
                                if (u7 != null) {
                                    u7.U3 = elapsedRealtime;
                                }
                            }
                        }
                    }
                    AppExecutors.g().a(TaskType.BACKGROUND, new h1r());
                    Bundle bundle2 = null;
                    ((LocalBus) sg.bigo.core.eventbus.z.y()).v(null, "going_show_video_detail_page ");
                    if (view != null) {
                        try {
                            if (context instanceof Activity) {
                                try {
                                    bundle2 = jm.y(view, view.getWidth(), view.getHeight()).x();
                                } catch (Exception unused) {
                                }
                                mj.b((Activity) context, intent, bean.O, bundle2);
                            }
                        } catch (IllegalArgumentException | IllegalStateException unused2) {
                            return;
                        }
                    }
                    context.startActivity(intent);
                    if (bean.z == VideoDetailBean.SourceType.TOPVIEWAD_FROM_SPLASH && (context instanceof Activity)) {
                        ((Activity) context).overridePendingTransition(0, 0);
                    }
                }
            }
            hashMap = null;
            i = bean.f;
            if (i == 0) {
            }
            if (bean.F) {
            }
            if (79 != i) {
            }
            intent.putExtra("moment_source", bean.L);
            intent.putExtra("moment_id", bean.K);
            azq.n().k(Integer.valueOf(bean.L), "moment_source");
            azq.n().k(Long.valueOf(bean.K), "moment_id");
            bt0 bt0Var2 = bt0.v;
            bt0Var2.k(Integer.valueOf(bean.L), "moment_source");
            bt0Var2.k(Long.valueOf(bean.K), "moment_id");
            if (bean.S) {
            }
            i2 = bean.T;
            if (i2 > -1) {
            }
            int i162 = sg.bigo.live.bigostat.info.stat.u.u;
            if (i == 11) {
            }
            if (i3 != 0) {
            }
            sg.bigo.live.bigostat.info.stat.u w22 = sg.bigo.live.bigostat.info.stat.u.w();
            int f22 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
            long j122 = bean.f7518s;
            u = w22.u(f22);
            if (u != null) {
            }
            SDKAtlasPlayerStatHelper.z.getClass();
            SDKAtlasPlayerStatHelper z92 = SDKAtlasPlayerStatHelper.z.z();
            AtlasPlayerStatHelper.f7305x.getClass();
            int y42 = AtlasPlayerStatHelper.z.z().y();
            long j132 = bean.f7518s;
            z92.getClass();
            y = SDKAtlasPlayerStatHelper.y(y42);
            if (y != null) {
            }
            if (bean.E != 0) {
            }
            videoPost = bean.A;
            if (videoPost != null) {
                sg.bigo.live.bigostat.info.stat.u w32 = sg.bigo.live.bigostat.info.stat.u.w();
                int f32 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
                long j162 = bean.u;
                V = bean.A.V();
                u2 = w32.u(f32);
                if (u2 != null) {
                    u2.l5 = V;
                }
                SDKAtlasPlayerStatHelper z112 = SDKAtlasPlayerStatHelper.z.z();
                int y62 = AtlasPlayerStatHelper.z.z().y();
                long j172 = bean.u;
                String V22 = bean.A.V();
                Intrinsics.checkNotNullExpressionValue(V22, "getUserAuthType(...)");
                z112.getClass();
                SDKAtlasPlayerStatHelper.b(y62, j172, V22);
            }
            j = bean.t;
            if (j != 0) {
            }
            intent.putExtra(DailyNewsFragment.KEY_FROM, n);
            intent.putExtra("key_video_url", !TextUtils.isEmpty(str) ? "" : str);
            intent.putExtra("key_post_type", bean.H);
            if (!TextUtils.isEmpty(str)) {
            }
            AppExecutors.g().a(TaskType.BACKGROUND, new h1r());
            Bundle bundle22 = null;
            ((LocalBus) sg.bigo.core.eventbus.z.y()).v(null, "going_show_video_detail_page ");
            if (view != null) {
            }
            context.startActivity(intent);
            if (bean.z == VideoDetailBean.SourceType.TOPVIEWAD_FROM_SPLASH) {
                ((Activity) context).overridePendingTransition(0, 0);
            }
        }
    }
}

~~~

### additional: video/like/yuh.java
~~~java
package video.like;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import com.proxy.ad.adsdk.AdError;
import java.io.File;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.produce.publish.dynamicfeature.PublishState;
import sg.bigo.live.produce.publish.newpublish.PublishException;
import sg.bigo.live.produce.publish.newpublish.PublishTaskContext;
import sg.bigo.live.produce.publish.newpublish.task.UploadVideoTaskLocalContext;
import video.like.kt7;

/* loaded from: classes16.dex */
final class yuh extends sbq {

    @Nullable
    private ue3 A;

    /* renamed from: r, reason: collision with root package name */
    private int f21487r;

    /* renamed from: s, reason: collision with root package name */
    private final int f21488s = AdError.ERROR_CODE_WEBVIEW;
    private final int t = AdError.ERROR_CODE_AD_TYPE_BANNER_RES;

    public static final class z implements kt7.z {
        final /* synthetic */ rbq w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ yuh f21489x;
        final /* synthetic */ UploadVideoTaskLocalContext y;
        final /* synthetic */ PublishTaskContext z;

        z(PublishTaskContext publishTaskContext, UploadVideoTaskLocalContext uploadVideoTaskLocalContext, yuh yuhVar, rbq rbqVar) {
            this.z = publishTaskContext;
            this.y = uploadVideoTaskLocalContext;
            this.f21489x = yuhVar;
            this.w = rbqVar;
        }

        @Override // video.like.kt7.z
        public final void onProgress(int i, int i2) {
            PublishTaskContext publishTaskContext = this.z;
            hrp.z("NEW_PUBLISH", "uploadVideo progress: " + i + ", video size: " + publishTaskContext.getExportVideoSize());
            long j = (long) i2;
            UploadVideoTaskLocalContext uploadVideoTaskLocalContext = this.y;
            uploadVideoTaskLocalContext.updateProgress(publishTaskContext, i, j);
            uploadVideoTaskLocalContext.updatePolicy(11, i);
            yuh yuhVar = this.f21489x;
            yuhVar.d(yuhVar, i);
        }

        @Override // video.like.kt7.z
        public final void x(long j) {
            this.y.setUploadVideoTaskId(j);
        }

        @Override // video.like.kt7.z
        public final void y(@Nullable final String str, int i, int i2, @Nullable String str2, @Nullable String str3, int i3, @Nullable Map<Integer, String> map) {
            hrp.u("NEW_PUBLISH", "onUploadSuccess videoUrl: " + str);
            yuh yuhVar = this.f21489x;
            String name = yuhVar.getName();
            final PublishTaskContext publishTaskContext = this.z;
            if (publishTaskContext.isTaskInterrupted(name)) {
                hrp.x("NEW_PUBLISH", "onUploadSuccess, TaskInterrupted");
                return;
            }
            publishTaskContext.setMissionState(PublishState.VIDEO_UPLOADED);
            UploadVideoTaskLocalContext uploadVideoTaskLocalContext = this.y;
            uploadVideoTaskLocalContext.updatePolicy(i2, 100);
            uploadVideoTaskLocalContext.setUploadVideoFileSize(i);
            uploadVideoTaskLocalContext.setErrorCode(0);
            uploadVideoTaskLocalContext.setNetworkStateWhenUpload(true);
            uploadVideoTaskLocalContext.setOtherStat(map);
            i9m C = yuhVar.C();
            Intrinsics.checkNotNull(C, "null cannot be cast to non-null type sg.bigo.live.produce.publish.newpublish.TaskRetryInfo");
            uploadVideoTaskLocalContext.setRetryInfo((wzo) C);
            uploadVideoTaskLocalContext.setUploadVideoUseTime(SystemClock.elapsedRealtime() - uploadVideoTaskLocalContext.getStartTime());
            if (str == null || str.length() == 0) {
                yuhVar.D(yuhVar, publishTaskContext, new PublishException(-5, "url null"));
                return;
            }
            publishTaskContext.setVideoUrl(str);
            yuhVar.e(yuhVar);
            AppExecutors.g().a(TaskType.IO, new Runnable() { // from class: video.like.vuh
                @Override // java.lang.Runnable
                public final void run() {
                    PublishTaskContext context = publishTaskContext;
                    Intrinsics.checkNotNullParameter(context, "$context");
                    Context w = gn0.w();
                    String videoExportPath = context.getVideoExportPath();
                    if (m2r.t0(0L, w, true) == null) {
                        return;
                    }
                    File file = new File(videoExportPath);
                    String str4 = str;
                    if (TextUtils.isEmpty(str4) || !file.isFile()) {
                        return;
                    }
                    File o = m2r.o(w, str4, false);
                    if (o != null) {
                        m2r.a(file, o);
                        return;
                    }
                    tjf.x("VideoFileUtils", "targetFile is null url " + str4 + " localPath: " + videoExportPath);
                }
            });
        }

        @Override // video.like.kt7.z
        public final void z(int i, int i2, @Nullable String str, @Nullable Map map) {
            hrp.x("NEW_PUBLISH", "uploadFiled, error = " + i2 + ", desc = " + str);
            final yuh yuhVar = this.f21489x;
            String name = yuhVar.getName();
            final PublishTaskContext publishTaskContext = this.z;
            if (publishTaskContext.isTaskInterrupted(name)) {
                hrp.x("NEW_PUBLISH", "uploadFiled, TaskInterrupted error = " + i2 + ", desc = " + str);
                return;
            }
            int i3 = yuhVar.f21488s;
            final UploadVideoTaskLocalContext uploadVideoTaskLocalContext = this.y;
            final rbq rbqVar = this.w;
            if (i3 == i2 && yuhVar.f21487r <= 2) {
                yuhVar.f21487r++;
                AppExecutors.g().a(TaskType.BACKGROUND, new Runnable() { // from class: video.like.wuh
                    @Override // java.lang.Runnable
                    public final void run() {
                        PublishTaskContext context = PublishTaskContext.this;
                        Intrinsics.checkNotNullParameter(context, "$context");
                        rbq params = rbqVar;
                        Intrinsics.checkNotNullParameter(params, "$params");
                        yuh this$0 = yuhVar;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        UploadVideoTaskLocalContext taskContext = uploadVideoTaskLocalContext;
                        Intrinsics.checkNotNullParameter(taskContext, "$taskContext");
                        context.setPreUploadId(-1L);
                        sg.bigo.live.produce.publish.newpublish.preuplaod.z.x(null, params.w());
                        this$0.E(context, taskContext, params);
                        sg.bigo.live.bigostat.info.shortvideo.y c = sg.bigo.live.bigostat.info.shortvideo.y.c(689);
                        c.r(2, "start_upload_status");
                        c.k();
                    }
                });
                return;
            }
            if (yuhVar.t == i2 && yuhVar.f21487r <= 2) {
                yuhVar.f21487r++;
                AppExecutors.g().a(TaskType.BACKGROUND, new Runnable() { // from class: video.like.xuh
                    @Override // java.lang.Runnable
                    public final void run() {
                        yuh this$0 = yuhVar;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        PublishTaskContext context = publishTaskContext;
                        Intrinsics.checkNotNullParameter(context, "$context");
                        UploadVideoTaskLocalContext taskContext = uploadVideoTaskLocalContext;
                        Intrinsics.checkNotNullParameter(taskContext, "$taskContext");
                        rbq params = rbqVar;
                        Intrinsics.checkNotNullParameter(params, "$params");
                        this$0.E(context, taskContext, params);
                    }
                });
                return;
            }
            publishTaskContext.setPreUploadId(-1L);
            publishTaskContext.setMissionState(PublishState.VIDEO_UPLOAD_ERROR);
            uploadVideoTaskLocalContext.updatePolicy(11, -1);
            uploadVideoTaskLocalContext.setUploadVideoFileSize(-1);
            uploadVideoTaskLocalContext.setErrorCode(i2);
            int i4 = gn0.u;
            uploadVideoTaskLocalContext.setNetworkStateWhenUpload(sph.a());
            uploadVideoTaskLocalContext.setUploadSpeed(-1);
            uploadVideoTaskLocalContext.setOtherStat(map);
            i9m C = yuhVar.C();
            Intrinsics.checkNotNull(C, "null cannot be cast to non-null type sg.bigo.live.produce.publish.newpublish.TaskRetryInfo");
            uploadVideoTaskLocalContext.setRetryInfo((wzo) C);
            if (yuhVar.C() instanceof wzo) {
                ((wzo) yuhVar.C()).x(i2);
            }
            yuhVar.D(yuhVar, publishTaskContext, new PublishException(-5, "err = " + i2 + ", originErr = " + i));
        }
    }

    @Override // video.like.sbq
    public final void E(@NotNull PublishTaskContext context, @NotNull UploadVideoTaskLocalContext taskContext, @NotNull rbq params) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(params, "params");
        ue3 ue3Var = new ue3(params.w(), 2, taskContext.getUploadVideoTaskId(), params.v(), params.y() == 0 && params.x() == 0, params.u(), params.a(), context.getExportAndUpload(), context, new z(context, taskContext, this, params));
        ue3Var.c(context.getVideoInfo().getCoverData().webpStart);
        ue3Var.b(context.getDisplayId());
        this.A = ue3Var;
        ue3Var.d();
    }

    @Override // sg.bigo.live.produce.publish.newpublish.task.z, sg.bigo.live.produce.publish.newpublish.task.v
    public final void i() {
        super.i();
        hrp.x("NEW_PUBLISH", "upload video cancel");
        ue3 ue3Var = this.A;
        if (ue3Var != null) {
            ue3Var.a();
        }
    }

    @Override // sg.bigo.live.produce.publish.newpublish.task.v
    public final sg1 k(PublishTaskContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new rbq(context.getExportId(), context.getVideoExportPath(), context.getVideoExtraBuff(), context.getVideoInfo().getMusicId(), context.getVideoInfo().getSoundId(), context.getVideoInfo().getRecordType(), context.getVideoInfo().isPrivate());
    }
}

~~~

### additional: video/like/g4r.java
~~~java
package video.like;

import android.content.Intent;
import android.media.MediaMetadataRetriever;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import com.yy.iheima.CompatBaseActivity;
import java.io.File;
import java.lang.ref.WeakReference;
import sg.bigo.like.produce.api.videogif.VideoGifBean;
import sg.bigo.like.produce.videogif.VideoGifEditorActivity;
import sg.bigo.live.bigostat.info.videowalker.VideoWalkerStat;
import sg.bigo.live.community.mediashare.detail.component.share.panel.ShareComponent;
import sg.bigo.titan.nerv.NervImpl;

/* loaded from: classes27.dex */
public final class g4r implements fhb {
    static volatile g4r u;
    private WeakReference<CompatBaseActivity> v;
    private long w;

    /* renamed from: x, reason: collision with root package name */
    private int f13460x;
    private float y;
    private boolean z = false;

    final class v implements Runnable {
        final /* synthetic */ short z;

        v(short s2) {
            this.z = s2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            g4r g4rVar = g4r.this;
            CompatBaseActivity d = g4r.d(g4rVar);
            if (d == null) {
                return;
            }
            d.kj((int) (((this.z + 100.0f) - g4rVar.f13460x) * g4rVar.y));
        }
    }

    final class w implements Runnable {
        w() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            g4r g4rVar = g4r.this;
            if (!g4r.c(g4rVar)) {
                g4rVar.v.clear();
                return;
            }
            CompatBaseActivity d = g4r.d(g4rVar);
            if (d != null) {
                d.kj(100);
                d.hideProgressCustom();
                g4rVar.v.clear();
            }
        }
    }

    final class x implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            pkp.z(C2433R.string.yi, 0);
        }
    }

    final class y implements o7b {
        final /* synthetic */ VideoGifBean z;

        y(VideoGifBean videoGifBean) {
            this.z = videoGifBean;
        }

        @Override // android.os.IInterface
        public final IBinder asBinder() {
            return null;
        }

        @Override // video.like.o7b
        public final void onOpFailed(int i) throws RemoteException {
            tjf.x("VideoGifLoadManager", "load fail " + i);
            g4r.this.k();
        }

        @Override // video.like.o7b
        public final void w() throws RemoteException {
            g4r g4rVar = g4r.this;
            CompatBaseActivity d = g4r.d(g4rVar);
            if (d != null) {
                int i = VideoGifEditorActivity.J0;
                Intent intent = new Intent(d, (Class<?>) VideoGifEditorActivity.class);
                intent.putExtra("key_video_gif_bean", this.z);
                d.startActivity(intent);
            }
            g4rVar.l();
            azq n = azq.n();
            n.l((byte) 57, "action");
            n.l(String.valueOf(SystemClock.elapsedRealtime() - g4rVar.w), "gif_load_time");
            n.f();
        }
    }

    final class z implements jfb {
        final /* synthetic */ VideoGifBean y;
        final /* synthetic */ ShareComponent.y z;

        /* renamed from: video.like.g4r$z$z, reason: collision with other inner class name */
        final class RunnableC1321z implements Runnable {
            final /* synthetic */ int z;

            RunnableC1321z(int i) {
                this.z = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                z zVar = z.this;
                boolean c = g4r.c(g4r.this);
                g4r g4rVar = g4r.this;
                if (!c) {
                    g4rVar.l();
                    return;
                }
                boolean z = g4rVar.z;
                int i = this.z;
                if (!z) {
                    g4rVar.z = true;
                    g4rVar.f13460x = i;
                    g4rVar.y = 100.0f / (200.0f - i);
                }
                CompatBaseActivity d = g4r.d(g4rVar);
                if (d != null) {
                    d.kj((int) ((i - g4rVar.f13460x) * g4rVar.y));
                }
            }
        }

        z(ShareComponent.y yVar, VideoGifBean videoGifBean) {
            this.z = yVar;
            this.y = videoGifBean;
        }

        @Override // video.like.jfb
        public final void x() {
            this.z.f();
            g4r.this.i(this.y);
        }

        @Override // video.like.jfb
        public final void y(boolean z) {
            if (z) {
                return;
            }
            this.z.f();
            g4r.this.k();
        }

        @Override // video.like.jfb
        public final void z(int i) {
            qdp.w(new RunnableC1321z(i));
        }
    }

    static boolean c(g4r g4rVar) {
        WeakReference<CompatBaseActivity> weakReference = g4rVar.v;
        CompatBaseActivity compatBaseActivity = weakReference == null ? null : weakReference.get();
        return (compatBaseActivity == null || compatBaseActivity.m1()) ? false : true;
    }

    static CompatBaseActivity d(g4r g4rVar) {
        WeakReference<CompatBaseActivity> weakReference = g4rVar.v;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public static g4r h() {
        if (u == null) {
            synchronized (dc6.class) {
                try {
                    if (u == null) {
                        u = new g4r();
                    }
                } finally {
                }
            }
        }
        return u;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v2, types: [sg.bigo.live.imchat.videomanager.z] */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.media.MediaMetadataRetriever] */
    /* JADX WARN: Type inference failed for: r1v6, types: [boolean] */
    public void i(VideoGifBean videoGifBean) {
        int i;
        String str = "VideoGifLoadManager";
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(videoGifBean.videoPath);
                i = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9));
            } finally {
                try {
                    mediaMetadataRetriever.release();
                } catch (Exception e) {
                    tjf.x(str, e.toString());
                }
            }
        } catch (Exception e2) {
            tjf.x("VideoGifLoadManager", e2.getMessage());
            try {
                mediaMetadataRetriever.release();
            } catch (Exception e3) {
                tjf.x("VideoGifLoadManager", e3.toString());
            }
            i = 0;
        }
        str = sg.bigo.live.imchat.videomanager.z.X0();
        str.h3();
        mediaMetadataRetriever = str.l();
        if (mediaMetadataRetriever == 0) {
            l();
            return;
        }
        str.D3();
        str.I(this);
        if (!this.z) {
            this.z = true;
            this.f13460x = 100;
            this.y = 1.0f;
        }
        str.x2(videoGifBean.videoPath, i, new y(videoGifBean));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        VideoWalkerStat.xlogInfo("VideoGifLoadManager releaseVideoManager");
        sg.bigo.live.imchat.videomanager.z X0 = sg.bigo.live.imchat.videomanager.z.X0();
        X0.g(this);
        X0.stopRecord();
        X0.H();
        X0.O(true);
        X0.q();
        qdp.w(new x());
        l();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        qdp.w(new w());
    }

    public final void j(CompatBaseActivity compatBaseActivity, VideoGifBean videoGifBean, ShareComponent.y yVar) {
        this.v = new WeakReference<>(compatBaseActivity);
        this.z = false;
        if (!yco.v(5242880L)) {
            pkp.z(C2433R.string.eko, 0);
            l();
            return;
        }
        if (sg.bigo.live.produce.publish.i0.z().checkPublishing()) {
            pkp.z(C2433R.string.ef9, 0);
            l();
            return;
        }
        int state = sg.bigo.live.imchat.videomanager.z.X0().getState();
        if (state == 7) {
            pkp.w(compatBaseActivity.getString(C2433R.string.xk), 1);
            l();
            return;
        }
        if (state == 4) {
            VideoWalkerStat.xlogInfo("VideoGifLoadManager checkVideoManagerState");
            sg.bigo.live.imchat.videomanager.z.X0().H();
            sg.bigo.live.imchat.videomanager.z.X0().M(null, 0);
        }
        String K = ((NervImpl) sg.bigo.titan.w.e().h()).K(videoGifBean.videoUrl);
        if (K == null) {
            tjf.x("VideoGifLoadManager", "nerv file error");
            pkp.z(C2433R.string.yi, 0);
            l();
            return;
        }
        this.w = SystemClock.elapsedRealtime();
        compatBaseActivity.showProgressCustom(c8m.d(C2433R.string.cj4), false);
        videoGifBean.videoPath = K;
        File file = new File(K);
        if (((NervImpl) sg.bigo.titan.w.e().h()).N(videoGifBean.videoUrl) && file.exists() && file.isFile()) {
            i(videoGifBean);
            return;
        }
        if (yVar.i()) {
            k();
        } else if (yVar.u()) {
            i(videoGifBean);
        } else {
            yVar.h(new z(yVar, videoGifBean));
        }
    }

    @Override // video.like.fhb
    public final void onYYVideoEvent(byte b) {
    }

    @Override // video.like.fhb
    public final void onYYVideoProgress(short s2, int i) {
        WeakReference<CompatBaseActivity> weakReference = this.v;
        CompatBaseActivity compatBaseActivity = weakReference == null ? null : weakReference.get();
        if (compatBaseActivity == null || compatBaseActivity.m1()) {
            return;
        }
        qdp.w(new v(s2));
        if (s2 < 100) {
            return;
        }
        sg.bigo.live.imchat.videomanager.z.X0().g(this);
    }
}

~~~

### additional: video/like/zrc.java
~~~java
package video.like;

import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.yy.iheima.CompatBaseActivity;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import sg.bigo.live.web.WebPageFragment;

/* loaded from: classes6.dex */
public final class zrc implements auc {

    @Nullable
    private pnc y;

    @NotNull
    private final CompatBaseActivity<?> z;

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    public zrc(@NotNull CompatBaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.z = activity;
    }

    @Override // video.like.auc
    public final void y(@NotNull JSONObject json, @Nullable pnc pncVar) {
        int i;
        Intrinsics.checkNotNullParameter(json, "json");
        this.y = pncVar;
        String optString = json.optString("videoFilePath");
        if (optString == null) {
            optString = "";
        }
        int optInt = json.optInt("accountType");
        if (TextUtils.isEmpty(optString)) {
            pncVar.y(new JSONObject().put(Performance.TOOL_PERFORMANCE_CODE, "1"));
            return;
        }
        Uri z2 = ts7.z(gn0.w(), new File(optString));
        if (z2 == null) {
            pncVar.y(new JSONObject().put(Performance.TOOL_PERFORMANCE_CODE, "1"));
            return;
        }
        String optString2 = json.optString("images");
        String str = optString2 == null ? "" : optString2;
        String optString3 = json.optString("videoUrl");
        String str2 = optString3 == null ? "" : optString3;
        String optString4 = json.optString("content");
        String str3 = optString4 == null ? "" : optString4;
        json.optString("url");
        json.optString(WebPageFragment.EXTRA_TITLE);
        switch (optInt) {
            case 1:
                i = 1;
                break;
            case 2:
                i = 2;
                break;
            case 3:
                i = 16;
                break;
            case 4:
            case 16:
                i = 64;
                break;
            case 5:
                i = 130;
                break;
            case 6:
                i = 131;
                break;
            case 7:
                i = 137;
                break;
            case 8:
                i = 140;
                break;
            case 9:
                i = 138;
                break;
            case 10:
                i = VPSDKCommon.VIDEO_FILTER_WAVE;
                break;
            case 11:
                i = VPSDKCommon.VIDEO_FILTER_TONE_ROTATION;
                break;
            case 12:
                i = 129;
                break;
            case 13:
                i = 128;
                break;
            case 14:
                i = VPSDKCommon.VIDEO_FILTER_SPLIT_MIRROR;
                break;
            case 15:
                i = 146;
                break;
            case 17:
                i = 153;
                break;
            case 18:
                i = VPSDKCommon.VIDEO_FILTER_REPEAT;
                break;
            case 19:
                i = 154;
                break;
            case 20:
                i = 32;
                break;
            case 21:
                i = 133;
                break;
            case 22:
                i = 134;
                break;
            case 23:
                i = VPSDKCommon.VIDEO_FILTER_GLITCH;
                break;
            case 24:
                i = 155;
                break;
            case 25:
                i = 147;
                break;
            case 26:
                i = 1100;
                break;
            case 27:
                i = 157;
                break;
            case 28:
                i = 152;
                break;
            case 29:
                i = 166;
                break;
            case 30:
                i = 1340;
                break;
            case 31:
                i = 1341;
                break;
            case 32:
                i = 1342;
                break;
            default:
                i = -1;
                break;
        }
        CompatBaseActivity<?> compatBaseActivity = this.z;
        if (i == 129 || i == 128 || sg.bigo.live.share.j0.x(gn0.w(), i, false)) {
            sg.bigo.live.share.o0.y(new ym(compatBaseActivity), false, i, str, str2, z2, str3, (byte) 0, true, new asc(this));
        } else {
            pkp.w(compatBaseActivity.getString(C2433R.string.duz), 0);
            pncVar.y(new JSONObject().put(Performance.TOOL_PERFORMANCE_CODE, "1"));
        }
    }

    @Override // video.like.auc
    @NotNull
    public final String z() {
        return "shareLocalVideo";
    }
}

~~~

### additional: video/like/o3n.java
~~~java
package video.like;

import android.text.TextUtils;
import com.yy.sdk.module.videocommunity.data.MSenseArMaterial;
import sg.bigo.live.database.utils.SenseArMaterialWrapper;
import sg.bigo.live.produce.record.sensear.FaceDetectionConfig;
import sg.bigo.live.produce.record.sensear.SenseMeMaterial;
import video.like.gnq;

/* loaded from: classes7.dex */
final class o3n implements gnq.y<MSenseArMaterial, SenseArMaterialWrapper> {
    @Override // video.like.gnq.y
    public final SenseArMaterialWrapper z(MSenseArMaterial mSenseArMaterial) {
        MSenseArMaterial mSenseArMaterial2 = mSenseArMaterial;
        SenseArMaterialWrapper senseArMaterialWrapper = new SenseArMaterialWrapper();
        SenseMeMaterial senseMeMaterial = new SenseMeMaterial(false, mSenseArMaterial2.senseArId, mSenseArMaterial2.id);
        senseArMaterialWrapper.f7948material = senseMeMaterial;
        senseMeMaterial.name = mSenseArMaterial2.name;
        senseMeMaterial.thumbnail = mSenseArMaterial2.thumbnail;
        senseArMaterialWrapper.id = mSenseArMaterial2.senseArId;
        senseArMaterialWrapper.groupId = mSenseArMaterial2.groupId;
        senseArMaterialWrapper.sortIndex = mSenseArMaterial2.sortIndex;
        senseArMaterialWrapper.version = mSenseArMaterial2.version;
        senseArMaterialWrapper.apiLevel = mSenseArMaterial2.apilevel;
        senseArMaterialWrapper.description = mSenseArMaterial2.descriptionText;
        senseArMaterialWrapper.shrinkRadio = mSenseArMaterial2.shrinkRatio;
        senseMeMaterial.materialFileId = mSenseArMaterial2.materialFileId;
        senseMeMaterial.requestId = mSenseArMaterial2.requestId;
        senseMeMaterial.type = mSenseArMaterial2.type;
        senseMeMaterial.materials = mSenseArMaterial2.materials;
        senseArMaterialWrapper.faceDetectionConfig = new FaceDetectionConfig(mSenseArMaterial2.getNeedFace(), mSenseArMaterial2.getFaceDetectPointModel());
        senseArMaterialWrapper.name = mSenseArMaterial2.name;
        senseArMaterialWrapper.thumbnail = mSenseArMaterial2.thumbnail;
        senseArMaterialWrapper.userLevel = mSenseArMaterial2.getUserLevel();
        senseArMaterialWrapper.type = mSenseArMaterial2.getStickerType();
        senseArMaterialWrapper.modelIds = mSenseArMaterial2.getModelIds();
        senseArMaterialWrapper.setAggregateType(mSenseArMaterial2.getAggregateType());
        senseArMaterialWrapper.setChildrenIds(mSenseArMaterial2.getChildren());
        senseArMaterialWrapper.setParentId(mSenseArMaterial2.getParent());
        senseArMaterialWrapper.hashTag = mSenseArMaterial2.otherAttrVal.get(ki1.KEY_MAGIC_HASH_TAG);
        if (!TextUtils.isEmpty(mSenseArMaterial2.actionIds)) {
            String[] split = dnq.z.split(mSenseArMaterial2.actionIds);
            int length = split.length;
            int[] iArr = new int[length];
            for (int i = 0; i < length; i++) {
                iArr[i] = 0;
                try {
                    iArr[i] = Integer.valueOf(split[i]).intValue();
                } catch (Exception unused) {
                }
            }
            senseArMaterialWrapper.f7948material.triggerActionIds = iArr;
        }
        senseArMaterialWrapper.videoUrl = mSenseArMaterial2.getStickerVideoUrl();
        senseArMaterialWrapper.musicId = mSenseArMaterial2.getStickerMusicId();
        senseArMaterialWrapper.musicType = mSenseArMaterial2.getStickerMusicType();
        senseArMaterialWrapper.effectLimit = mSenseArMaterial2.getEffectLimit();
        return senseArMaterialWrapper;
    }
}

~~~

### additional: video/like/nsc.java
~~~java
package video.like;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.iheima.CompatBaseActivity;
import m.x.common.utils.Utils;
import org.json.JSONObject;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;

/* loaded from: classes6.dex */
public final class nsc implements auc {
    private CompatBaseActivity z;

    public nsc(CompatBaseActivity compatBaseActivity) {
        this.z = compatBaseActivity;
    }

    @Override // video.like.auc
    public final void y(@NonNull JSONObject jSONObject, pnc pncVar) {
        hrp.c("JSMethodStartDuetRecord", "startDuetRecord");
        if (this.z == null) {
            hrp.d("JSMethodStartDuetRecord", "activity null");
            return;
        }
        if (y0d.k()) {
            return;
        }
        long optLong = jSONObject.optLong("postId");
        try {
            int b0 = Utils.b0(jSONObject.optString("posterUid"));
            String optString = jSONObject.optString("nickName");
            String optString2 = jSONObject.optString("videoUrl");
            String optString3 = jSONObject.optString("hashTag");
            long optLong2 = jSONObject.optLong("musicId");
            long optLong3 = jSONObject.optLong("soundId");
            if (optLong != 0 && b0 != 0 && !TextUtils.isEmpty(optString) && !TextUtils.isEmpty(optString2)) {
                sg.bigo.live.bigostat.info.shortvideo.y.C((byte) 6, "record_source");
                sg.bigo.live.bigostat.info.shortvideo.y.C("", BigoVideoTopicAction.KEY_DEEPLINK_SOURCE);
                sg.bigo.live.bigostat.info.shortvideo.y.C((byte) 0, "bottom_tab");
                jc6.x(this.z, 8, (byte) 6, optLong, optLong, b0, optString, optString2, optString3, optLong3, optLong2);
                return;
            }
            StringBuilder z = zq4.z(b0, optLong, "startDuetRecord failed, postId=", ", posterUid=");
            dm0.y(z, ", nickName=", optString, ", videoUrl=", optString2);
            u9.z(z, ", hashTag=", optString3, ", musicId=");
            z.append(optLong2);
            z.append(", soundId=");
            z.append(optLong3);
            hrp.d("JSMethodStartDuetRecord", z.toString());
        } catch (NumberFormatException e) {
            hrp.e("JSMethodStartDuetRecord", "parse poster id failed", e);
        }
    }

    @Override // video.like.auc
    public final String z() {
        return "startDuetRecord";
    }
}

~~~

### additional: video/like/app.java
~~~java
package video.like;

import androidx.annotation.Nullable;
import sg.bigo.live.web.WebPageFragment;

/* loaded from: classes3.dex */
public class app {

    @s5n("headerUrl")
    public String a;

    @s5n("video_type")
    public int b;

    @s5n("uid")
    public int u;

    @Nullable
    @s5n("videoUrl")
    public String v;

    @s5n("cover")
    public String w;

    /* renamed from: x, reason: collision with root package name */
    @s5n("content")
    public String f11225x;

    @s5n(WebPageFragment.EXTRA_TITLE)
    public String y;

    @s5n("postId")
    public long z;

    public app() {
    }

    public app(long j, String str, String str2, String str3, String str4) {
        this.z = j;
        this.y = str;
        this.f11225x = str2;
        this.w = str3;
        this.v = str4;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TopicNews{mPostId=");
        sb.append(this.z);
        sb.append(", mTitle='");
        sb.append(this.y);
        sb.append("', mContent='");
        sb.append(this.f11225x);
        sb.append("', mCover=");
        sb.append(this.w);
        sb.append(", mVideoUrl='");
        return rrg.x(sb, this.v, "'}");
    }
}

~~~

### additional: video/like/ax0.java
~~~java
package video.like;

import android.content.Context;
import android.util.Pair;
import android.view.ViewGroup;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.AtlasShareBean;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.live.image.WebpCoverImageView;
import sg.bigo.live.imchat.datatypes.BGAtlasShareMessage;
import sg.bigo.sdk.message.datatype.BigoMessage;
import video.like.dpm;

/* loaded from: classes29.dex */
public final class ax0 extends rmb<AtlasShareBean> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ax0(@NotNull Context context, @NotNull AtlasShareBean bean) {
        super(context, bean);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bean, "bean");
    }

    @Override // video.like.rmb
    @NotNull
    protected final BigoMessage x() {
        byte b;
        boolean z;
        T t = this.u;
        AtlasShareBean atlasShareBean = (AtlasShareBean) t;
        int i = (atlasShareBean == null || !atlasShareBean.isAnonymous()) ? 85 : 93;
        Intrinsics.checkNotNull(t);
        int i2 = ((AtlasShareBean) t).ownedUid;
        Intrinsics.checkNotNull(t);
        String str = ((AtlasShareBean) t).ownerName;
        Intrinsics.checkNotNull(t);
        String str2 = ((AtlasShareBean) t).ownerAvatar;
        Intrinsics.checkNotNull(t);
        int pgc = ((AtlasShareBean) t).getPgc();
        Intrinsics.checkNotNull(t);
        long postId = ((AtlasShareBean) t).getPostId();
        Intrinsics.checkNotNull(t);
        String videoUrl = ((AtlasShareBean) t).getVideoUrl();
        Intrinsics.checkNotNull(t);
        int width = ((AtlasShareBean) t).getWidth();
        Intrinsics.checkNotNull(t);
        int height = ((AtlasShareBean) t).getHeight();
        Intrinsics.checkNotNull(t);
        String title = ((AtlasShareBean) t).getTitle();
        Intrinsics.checkNotNull(t);
        String thumbUrl = ((AtlasShareBean) t).getThumbUrl();
        Intrinsics.checkNotNull(t);
        byte b2 = ((AtlasShareBean) t).chatType;
        AtlasShareBean atlasShareBean2 = (AtlasShareBean) t;
        if (atlasShareBean2 == null || atlasShareBean2.isPictureText() != 1) {
            b = b2;
            z = false;
        } else {
            b = b2;
            z = true;
        }
        return new BGAtlasShareMessage.z(i2, str, str2, pgc, postId, videoUrl, width, height, title, thumbUrl, i, b, z).z();
    }

    @Override // video.like.rmb
    protected final void y() {
        ViewGroup.LayoutParams layoutParams = this.z.getLayoutParams();
        T t = this.u;
        Intrinsics.checkNotNull(t);
        AtlasShareBean atlasShareBean = (AtlasShareBean) t;
        int width = atlasShareBean.getWidth();
        Intrinsics.checkNotNull(t);
        Pair<Integer, Integer> y = umb.y(width, atlasShareBean.getHeight(), zl5.x(160.0f));
        Object first = y.first;
        Intrinsics.checkNotNullExpressionValue(first, "first");
        layoutParams.width = ((Number) first).intValue();
        Object second = y.second;
        Intrinsics.checkNotNullExpressionValue(second, "second");
        layoutParams.height = ((Number) second).intValue();
        this.z.setLayoutParams(layoutParams);
        this.z.getHierarchy().l(dpm.y.a);
        this.z.getHierarchy().t(C2433R.drawable.bg_dark_vlog);
        WebpCoverImageView webpCoverImageView = this.z;
        Intrinsics.checkNotNull(t);
        webpCoverImageView.E(atlasShareBean.getThumbUrl(), true);
    }
}

~~~

### additional: video/like/sbq.java
~~~java
package video.like;

import android.os.SystemClock;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.av.task.TaskRunType;
import sg.bigo.live.produce.publish.dynamicfeature.PublishState;
import sg.bigo.live.produce.publish.newpublish.PublishException;
import sg.bigo.live.produce.publish.newpublish.PublishTaskContext;
import sg.bigo.live.produce.publish.newpublish.task.BaseLocalContext;
import sg.bigo.live.produce.publish.newpublish.task.UploadVideoTaskLocalContext;

/* loaded from: classes16.dex */
public abstract class sbq extends sg.bigo.live.produce.publish.newpublish.task.c<rbq, UploadVideoTaskLocalContext> {

    @NotNull
    public static final z q = new z(null);

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static sbq z() {
            return new yuh();
        }
    }

    public sbq() {
        super(new wzo(0, 0L, 0, 7, null), new sg.bigo.live.produce.publish.newpublish.b(), "UploadVideoFileTask", TaskRunType.NETWORK, false, 16, null);
    }

    public abstract void E(@NotNull PublishTaskContext publishTaskContext, @NotNull UploadVideoTaskLocalContext uploadVideoTaskLocalContext, @NotNull rbq rbqVar);

    @Override // sg.bigo.live.produce.publish.newpublish.task.v
    @NotNull
    /* renamed from: F, reason: merged with bridge method [inline-methods] */
    public final UploadVideoTaskLocalContext o(@NotNull PublishTaskContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        UploadVideoTaskLocalContext uploadVideoTaskLocalContext = (UploadVideoTaskLocalContext) context.get((ia) this);
        if (uploadVideoTaskLocalContext != null) {
            return uploadVideoTaskLocalContext;
        }
        UploadVideoTaskLocalContext uploadVideoTaskLocalContext2 = new UploadVideoTaskLocalContext(0L, 0, 0L, false, 0, false, 0, 0, null, 0, 0L, null, null, null, null, 32767, null);
        ia.g(context, this, uploadVideoTaskLocalContext2);
        return uploadVideoTaskLocalContext2;
    }

    @Override // sg.bigo.live.produce.publish.newpublish.task.v, video.like.ga, video.like.dzo
    /* renamed from: h */
    public final boolean u(@NotNull PublishTaskContext context) {
        String videoUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context.isPrePublish()) {
            o(context);
            return true;
        }
        UploadVideoTaskLocalContext uploadVideoTaskLocalContext = (UploadVideoTaskLocalContext) context.get((ia) this);
        if (uploadVideoTaskLocalContext == null || System.currentTimeMillis() - uploadVideoTaskLocalContext.getNonSaveStartTime() >= 3600000 || (videoUrl = context.getVideoUrl()) == null) {
            return false;
        }
        return videoUrl.length() > 0;
    }

    @Override // sg.bigo.live.produce.publish.newpublish.task.v
    public final boolean j(@NotNull PublishTaskContext context) {
        String videoUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        UploadVideoTaskLocalContext uploadVideoTaskLocalContext = (UploadVideoTaskLocalContext) context.get((ia) this);
        return uploadVideoTaskLocalContext != null && uploadVideoTaskLocalContext.getTaskResult() && (videoUrl = context.getVideoUrl()) != null && videoUrl.length() > 0;
    }

    @Override // sg.bigo.live.produce.publish.newpublish.task.z, sg.bigo.live.produce.publish.newpublish.task.v
    public final void l(PublishTaskContext context, BaseLocalContext baseLocalContext, sg1 sg1Var) {
        UploadVideoTaskLocalContext taskContext = (UploadVideoTaskLocalContext) baseLocalContext;
        rbq params = (rbq) sg1Var;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        Intrinsics.checkNotNullParameter(params, "params");
        super.l(context, taskContext, params);
        context.setMissionState(PublishState.VIDEO_UPLOADING);
        if (taskContext.getNonSaveStartTime() > 0) {
            context.setPreUploadId(-1L);
        }
        taskContext.setNonSaveStartTime(System.currentTimeMillis());
        taskContext.setStartTime(SystemClock.elapsedRealtime());
        hrp.u("NEW_PUBLISH", getName() + " start, video path: " + context.getVideoExportPath() + " net: " + sph.a() + " linkd: " + p5e.w());
        File file = new File(params.w());
        if (dv3.l(file)) {
            i9m C = C();
            Intrinsics.checkNotNull(C, "null cannot be cast to non-null type sg.bigo.live.produce.publish.newpublish.TaskRetryInfo");
            taskContext.setRetryInfo((wzo) C);
            context.setExportVideoSize(file.length());
            if (context.getPreUploadId() <= 0) {
                sg.bigo.live.produce.publish.newpublish.preuplaod.z.x(null, params.w());
            }
            E(context, taskContext, params);
            return;
        }
        taskContext.setErrorCode(100002);
        hrp.x("NEW_PUBLISH", "missing file " + file);
        c(this, new PublishException(-1, "missing video file " + file));
    }
}

~~~

### additional: video/like/a9o.java
~~~java
package video.like;

import android.database.Cursor;
import androidx.room.RoomDatabase;
import com.ss.android.vesdk.VEConfigCenter;
import com.vk.silentauth.SilentAuthInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import sg.bigo.live.database.user.stickerdetail.StickerDetailEntity;

/* loaded from: classes7.dex */
final class a9o implements Callable<List<StickerDetailEntity>> {
    final /* synthetic */ z8o y;
    final /* synthetic */ kem z;

    a9o(z8o z8oVar, kem kemVar) {
        this.y = z8oVar;
        this.z = kemVar;
    }

    @Override // java.util.concurrent.Callable
    public final List<StickerDetailEntity> call() throws Exception {
        RoomDatabase roomDatabase;
        kem kemVar;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        int i3;
        String string4;
        int i4;
        String string5;
        int i5;
        String string6;
        int i6;
        String string7;
        int i7;
        String string8;
        int i8;
        String string9;
        int i9;
        String string10;
        int i10;
        roomDatabase = this.y.z;
        kem kemVar2 = this.z;
        Cursor y = ih4.y(roomDatabase, kemVar2, false);
        try {
            int y2 = g44.y(y, SilentAuthInfo.KEY_ID);
            int y3 = g44.y(y, "groupId");
            int y4 = g44.y(y, "stickerType");
            int y5 = g44.y(y, "name");
            int y6 = g44.y(y, "thumbnail");
            int y7 = g44.y(y, "isNew");
            int y8 = g44.y(y, "sortIndex");
            int y9 = g44.y(y, "version");
            int y10 = g44.y(y, "apiLevel");
            int y11 = g44.y(y, "shrinkRadio");
            int y12 = g44.y(y, "isNeedFace");
            int y13 = g44.y(y, "faceDetectPointModel");
            int y14 = g44.y(y, "userLevel");
            int y15 = g44.y(y, "hashTag");
            kemVar = kemVar2;
            try {
                int y16 = g44.y(y, "modelIds");
                int y17 = g44.y(y, "aggregateType");
                int y18 = g44.y(y, "parentId");
                int y19 = g44.y(y, "childIds");
                int y20 = g44.y(y, "recentChildId");
                int y21 = g44.y(y, "videoUrl");
                int y22 = g44.y(y, "materialId");
                int y23 = g44.y(y, "materialUrl");
                int y24 = g44.y(y, "materialFileId");
                int y25 = g44.y(y, "materialType");
                int y26 = g44.y(y, "requestId");
                int y27 = g44.y(y, VEConfigCenter.JSONKeys.NAME_DESCRIPTION);
                int y28 = g44.y(y, "triggerActionIds");
                int y29 = g44.y(y, "musicId");
                int y30 = g44.y(y, "musicType");
                int y31 = g44.y(y, "effectLimit");
                int i11 = y15;
                ArrayList arrayList = new ArrayList(y.getCount());
                while (y.moveToNext()) {
                    int i12 = y.getInt(y2);
                    int i13 = y.getInt(y3);
                    int i14 = y.getInt(y4);
                    String string11 = y.isNull(y5) ? null : y.getString(y5);
                    String string12 = y.isNull(y6) ? null : y.getString(y6);
                    boolean z = y.getInt(y7) != 0;
                    int i15 = y.getInt(y8);
                    int i16 = y.getInt(y9);
                    int i17 = y.getInt(y10);
                    int i18 = y.getInt(y11);
                    boolean z2 = y.getInt(y12) != 0;
                    int i19 = y.getInt(y13);
                    int i20 = y.getInt(y14);
                    int i21 = y2;
                    int i22 = i11;
                    if (y.isNull(i22)) {
                        i11 = i22;
                        i = y16;
                        string = null;
                    } else {
                        string = y.getString(i22);
                        i11 = i22;
                        i = y16;
                    }
                    if (y.isNull(i)) {
                        y16 = i;
                        i2 = y17;
                        string2 = null;
                    } else {
                        string2 = y.getString(i);
                        y16 = i;
                        i2 = y17;
                    }
                    int i23 = y.getInt(i2);
                    y17 = i2;
                    int i24 = y18;
                    int i25 = y.getInt(i24);
                    y18 = i24;
                    int i26 = y19;
                    if (y.isNull(i26)) {
                        y19 = i26;
                        i3 = y20;
                        string3 = null;
                    } else {
                        string3 = y.getString(i26);
                        y19 = i26;
                        i3 = y20;
                    }
                    int i27 = y.getInt(i3);
                    y20 = i3;
                    int i28 = y21;
                    if (y.isNull(i28)) {
                        y21 = i28;
                        i4 = y22;
                        string4 = null;
                    } else {
                        string4 = y.getString(i28);
                        y21 = i28;
                        i4 = y22;
                    }
                    if (y.isNull(i4)) {
                        y22 = i4;
                        i5 = y23;
                        string5 = null;
                    } else {
                        string5 = y.getString(i4);
                        y22 = i4;
                        i5 = y23;
                    }
                    if (y.isNull(i5)) {
                        y23 = i5;
                        i6 = y24;
                        string6 = null;
                    } else {
                        string6 = y.getString(i5);
                        y23 = i5;
                        i6 = y24;
                    }
                    if (y.isNull(i6)) {
                        y24 = i6;
                        i7 = y25;
                        string7 = null;
                    } else {
                        string7 = y.getString(i6);
                        y24 = i6;
                        i7 = y25;
                    }
                    int i29 = y.getInt(i7);
                    y25 = i7;
                    int i30 = y26;
                    if (y.isNull(i30)) {
                        y26 = i30;
                        i8 = y27;
                        string8 = null;
                    } else {
                        string8 = y.getString(i30);
                        y26 = i30;
                        i8 = y27;
                    }
                    if (y.isNull(i8)) {
                        y27 = i8;
                        i9 = y28;
                        string9 = null;
                    } else {
                        string9 = y.getString(i8);
                        y27 = i8;
                        i9 = y28;
                    }
                    if (y.isNull(i9)) {
                        y28 = i9;
                        i10 = y29;
                        string10 = null;
                    } else {
                        string10 = y.getString(i9);
                        y28 = i9;
                        i10 = y29;
                    }
                    long j = y.getLong(i10);
                    y29 = i10;
                    int i31 = y30;
                    int i32 = y.getInt(i31);
                    y30 = i31;
                    int i33 = y31;
                    y31 = i33;
                    arrayList.add(new StickerDetailEntity(i12, i13, i14, string11, string12, z, i15, i16, i17, i18, z2, i19, i20, string, string2, i23, i25, string3, i27, string4, string5, string6, string7, i29, string8, string9, string10, j, i32, y.getInt(i33)));
                    y2 = i21;
                }
                y.close();
                kemVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                y.close();
                kemVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kemVar = kemVar2;
        }
    }
}

~~~

### additional: video/like/exq.java
~~~java
package video.like;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.ss.android.ugc.tools.CukaieConstants;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.produce.publish.blackcheck.VideoSource;

/* loaded from: classes8.dex */
public final class exq {

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private static Bitmap f12944x;

    @NotNull
    private static final String y;

    @NotNull
    private static final HashMap<Double, Double> z;

    static {
        Double valueOf = Double.valueOf(0.25d);
        z = kotlin.collections.r.a(new Pair(valueOf, valueOf), new Pair(valueOf, Double.valueOf(0.5d)), new Pair(valueOf, Double.valueOf(0.75d)), new Pair(Double.valueOf(0.5d), valueOf), new Pair(Double.valueOf(0.5d), Double.valueOf(0.5d)), new Pair(Double.valueOf(0.5d), Double.valueOf(0.75d)), new Pair(Double.valueOf(0.75d), valueOf), new Pair(Double.valueOf(0.75d), Double.valueOf(0.5d)), new Pair(Double.valueOf(0.75d), Double.valueOf(0.75d)));
        y = "BitmapCheck";
    }

    public static final void u() {
        Bitmap bitmap = f12944x;
        if (bitmap != null) {
            bitmap.recycle();
        }
        f12944x = null;
    }

    public static /* synthetic */ void v(VideoSource videoSource, String str, int i) {
        if ((i & 2) != 0) {
            str = sg.bigo.live.bigostat.info.shortvideo.y.g(CukaieConstants.KEYS.KEY_SESSION_ID);
            Intrinsics.checkNotNullExpressionValue(str, "getS(...)");
        }
        w(videoSource, str, "", 0);
    }

    public static final void w(@NotNull VideoSource source, @NotNull String sessionId, @NotNull String videoUrl, int i) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        sg.bigo.live.bigostat.info.shortvideo.y c = sg.bigo.live.bigostat.info.shortvideo.y.c(10205);
        c.r(source.name(), "source");
        c.r(videoUrl, "video_url");
        c.r(Integer.valueOf(i), "time_cost");
        c.r(sessionId, CukaieConstants.KEYS.KEY_SESSION_ID);
        c.n();
    }

    public static final boolean x(@NotNull String path) {
        Bitmap decodeFile;
        Intrinsics.checkNotNullParameter(path, "path");
        long currentTimeMillis = System.currentTimeMillis();
        if (path.length() == 0 || !dv3.l(new File(path)) || (decodeFile = BitmapFactory.decodeFile(path)) == null) {
            return false;
        }
        boolean y2 = y(decodeFile);
        hrp.u(y, "checkBitmapBlack end，result = " + y2 + " time cost = " + (System.currentTimeMillis() - currentTimeMillis));
        return y2;
    }

    public static final boolean y(@NotNull Bitmap bitmap) {
        String str;
        int[] iArr;
        long j;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        if (width <= 0 || height <= 0) {
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        int v = eei.v(3);
        Iterator<Map.Entry<Double, Double>> it = z.entrySet().iterator();
        while (true) {
            boolean hasNext = it.hasNext();
            String str2 = y;
            if (!hasNext) {
                cua.v(System.currentTimeMillis() - currentTimeMillis, "bitmap black， time cost = ", str2);
                return true;
            }
            Map.Entry<Double, Double> next = it.next();
            int i = v * v;
            try {
                iArr = new int[i];
                j = currentTimeMillis;
                str = str2;
            } catch (Exception e) {
                e = e;
                str = str2;
            }
            try {
                bitmap.getPixels(iArr, 0, v, (int) (next.getKey().doubleValue() * width), (int) (next.getValue().doubleValue() * height), v, v);
                for (int i2 = 0; i2 < i; i2++) {
                    int i3 = iArr[i2];
                    if (((i3 & 255) * 0.0722d) + (((65280 & i3) >> 8) * 0.7152d) + (((16711680 & i3) >> 16) * 0.2126d) >= 40.0d) {
                        hrp.u(str, "bitmap normal， time cost = " + (System.currentTimeMillis() - j));
                        return false;
                    }
                }
                currentTimeMillis = j;
            } catch (Exception e2) {
                e = e2;
                hrp.w(str, "checkBitmapBlack", e);
                return false;
            }
        }
    }

    public static final boolean z(int i, int i2, @NotNull byte[] byteArray) {
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(byteArray, "byteArray");
        long currentTimeMillis = System.currentTimeMillis();
        Bitmap bitmap2 = f12944x;
        if (bitmap2 == null || bitmap2.getWidth() != i || (bitmap = f12944x) == null || bitmap.getHeight() != i2) {
            Bitmap bitmap3 = f12944x;
            if (bitmap3 != null) {
                bitmap3.recycle();
            }
            f12944x = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        }
        Bitmap bitmap4 = f12944x;
        if (bitmap4 == null) {
            return false;
        }
        bitmap4.copyPixelsFromBuffer(ByteBuffer.wrap(byteArray));
        boolean y2 = y(bitmap4);
        hrp.u(y, "checkBitmapBlack end，result = " + y2 + " time cost = " + (System.currentTimeMillis() - currentTimeMillis));
        return y2;
    }
}

~~~

### additional: video/like/bfj.java
~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes16.dex */
public final class bfj implements k5b {
    private static int v;

    /* renamed from: x, reason: collision with root package name */
    private long f11500x;
    private int z;

    @Nullable
    private String y = "";

    @NotNull
    private HashMap w = new HashMap();

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
        v = 18842397;
    }

    public final void a(@Nullable String str) {
        this.y = str;
    }

    @Override // video.like.o2g
    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer out) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.putInt(this.z);
        h1l.b(this.y, out);
        out.putLong(this.f11500x);
        h1l.a(out, this.w, String.class);
        return out;
    }

    @Override // video.like.k5b
    public final int seq() {
        return this.z;
    }

    @Override // video.like.k5b
    public final void setSeq(int i) {
        this.z = i;
    }

    @Override // video.like.o2g
    public final int size() {
        return h1l.z(this.y) + 12 + h1l.x(this.w);
    }

    @NotNull
    public final String toString() {
        return " seqId = " + this.z + " videoUrl = " + this.y + " videoSize = " + this.f11500x;
    }

    public final void u(long j) {
        this.f11500x = j;
    }

    @Override // video.like.o2g
    public final void unmarshall(@NotNull ByteBuffer inByteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(inByteBuffer, "inByteBuffer");
        try {
            this.z = inByteBuffer.getInt();
            this.y = b1l.z(inByteBuffer);
            this.f11500x = inByteBuffer.getLong();
            h1l.i(inByteBuffer, this.w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    @Override // video.like.k5b
    public final int uri() {
        return v;
    }

    public final void x(int i) {
        this.z = i;
    }
}

~~~

### additional: video/like/ltb.java
~~~java
package video.like;

import com.huawei.hms.push.constant.RemoteMessageConst;
import com.yysdk.mobile.vpsdk.Log;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.live.imchat.datatypes.BGMessage;
import sg.bigo.live.imchat.datatypes.BGPictureMessage;
import sg.bigo.live.imchat.datatypes.BGProfileMessage;
import sg.bigo.live.imchat.datatypes.BGVideoMessage;
import sg.bigo.live.imchat.datatypes.BGVideoShareMessage;
import sg.bigo.sdk.message.datatype.BigoMessage;

/* loaded from: classes7.dex */
public final class ltb {

    /* renamed from: x, reason: collision with root package name */
    private int f15863x;
    private int y;
    private long z;

    @NotNull
    private ArrayList w = new ArrayList();
    private int v = -1;
    private long u = -1;

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    public final void a(long j) {
        this.u = j;
    }

    public final void b(int i) {
        this.v = i;
    }

    public final void c(long j) {
        this.z = j;
    }

    public final void d(int i) {
        this.y = i;
    }

    @NotNull
    public final JSONObject e() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uid", Utils.l0(this.y));
            jSONObject.put("time", String.valueOf(this.z));
            int i = this.f15863x;
            ArrayList arrayList = this.w;
            if (i == 2 || i == 3) {
                jSONObject.put("content", new JSONArray((Collection) arrayList).toString());
            } else {
                jSONObject.put("content", arrayList.get(0));
            }
            jSONObject.put(BigoMessage.PIN_MSG_MSG_TYPE, String.valueOf(this.v));
            jSONObject.put(RemoteMessageConst.MSGID, String.valueOf(this.u));
            return jSONObject;
        } catch (Exception e) {
            Log.e("Impeach_ImpeachChatHistoryBean", "toImpeachContent error:" + e);
            return new JSONObject();
        }
    }

    @NotNull
    public final String toString() {
        long j = this.z;
        int i = this.f15863x;
        ArrayList arrayList = this.w;
        int i2 = this.v;
        long j2 = this.u;
        JSONObject e = e();
        StringBuilder y = t9.y(j, "ImpeachChatHistoryBean(time=", ", uid=");
        ko4.z(i, this.y & 4294967295L, ", type=", y);
        y.append(", content=");
        y.append(arrayList);
        y.append(", msgType = ");
        y.append(i2);
        br4.v(j2, ", msgId = ", "),toImpeachContent=", y);
        y.append(e);
        return y.toString();
    }

    public final int u() {
        return this.y;
    }

    public final long v() {
        return this.z;
    }

    public final int w() {
        return this.v;
    }

    public final long x() {
        return this.u;
    }

    @NotNull
    public final void y(@NotNull BigoMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.y = message.uid;
        this.z = message.time;
        byte b = message.msgType;
        this.v = b;
        this.u = message.id;
        ArrayList arrayList = this.w;
        if (b == 1) {
            if (10 != BGMessage.showTypeOfMessage(message.content)) {
                this.f15863x = 1;
                String content = message.content;
                Intrinsics.checkNotNullExpressionValue(content, "content");
                arrayList.add(content);
                return;
            }
            BGProfileMessage bGProfileMessage = new BGProfileMessage(message);
            int type = bGProfileMessage.type();
            if (type == 0) {
                this.f15863x = 2;
                ArrayList<String> photoUrls = bGProfileMessage.photoUrls();
                Intrinsics.checkNotNullExpressionValue(photoUrls, "photoUrls(...)");
                arrayList.addAll(photoUrls);
                return;
            }
            if (type != 1) {
                this.f15863x = 7;
                String content2 = message.content;
                Intrinsics.checkNotNullExpressionValue(content2, "content");
                arrayList.add(content2);
                return;
            }
            this.f15863x = 1;
            String bio = bGProfileMessage.bio();
            Intrinsics.checkNotNullExpressionValue(bio, "bio(...)");
            arrayList.add(bio);
            return;
        }
        if (b == 2) {
            BGPictureMessage bGPictureMessage = new BGPictureMessage(message);
            this.f15863x = 2;
            String url = bGPictureMessage.getUrl();
            arrayList.add(url != null ? url : "");
            return;
        }
        if (b == 4) {
            BGVideoMessage bGVideoMessage = new BGVideoMessage(message);
            this.f15863x = 3;
            String videoUrl = bGVideoMessage.getVideoUrl();
            arrayList.add(videoUrl != null ? videoUrl : "");
            return;
        }
        if (b != 31 && b != 42 && b != 92) {
            this.f15863x = 7;
            String content3 = message.content;
            Intrinsics.checkNotNullExpressionValue(content3, "content");
            arrayList.add(content3);
            return;
        }
        BGVideoShareMessage y = new BGVideoShareMessage.z(b).y(message);
        this.f15863x = 3;
        String videoUrl2 = y.getVideoUrl();
        Intrinsics.checkNotNullExpressionValue(videoUrl2, "getVideoUrl(...)");
        arrayList.add(videoUrl2);
    }

    @NotNull
    public final ArrayList z() {
        return this.w;
    }
}

~~~

### additional: video/like/z8o.java
~~~java
package video.like;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.room.RoomDatabase;
import androidx.room.SharedSQLiteStatement;
import com.ss.android.vesdk.VEConfigCenter;
import com.vk.silentauth.SilentAuthInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import sg.bigo.live.database.user.stickerdetail.StickerDetailEntity;

/* loaded from: classes7.dex */
public final class z8o implements y8o {
    private final SharedSQLiteStatement a;
    private final SharedSQLiteStatement b;
    private final SharedSQLiteStatement u;
    private final SharedSQLiteStatement v;
    private final SharedSQLiteStatement w;

    /* renamed from: x, reason: collision with root package name */
    private final m17<StickerDetailEntity> f21671x;
    private final o17<StickerDetailEntity> y;
    private final RoomDatabase z;

    final class a extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "UPDATE sensear_detail SET materialFileId=?, requestId=?, materialType=?, triggerActionIds=?, materialUrl=?  WHERE materialId=?";
        }
    }

    final class b extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "UPDATE sensear_detail SET isNew = ? WHERE id=?";
        }
    }

    final class c extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "UPDATE sensear_detail SET isNew = ? WHERE materialId=?";
        }
    }

    final class d extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "UPDATE sensear_detail SET version = ? WHERE id=? AND version<?";
        }
    }

    final class u extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "DELETE FROM sensear_detail";
        }
    }

    final class v extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "DELETE FROM sensear_detail WHERE groupId=?";
        }
    }

    final class w extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "DELETE FROM sensear_detail WHERE id=?";
        }
    }

    final class x extends m17<StickerDetailEntity> {
        @Override // video.like.m17
        public final void v(rqo rqoVar, StickerDetailEntity stickerDetailEntity) {
            StickerDetailEntity stickerDetailEntity2 = stickerDetailEntity;
            rqoVar.bindLong(1, stickerDetailEntity2.getId());
            rqoVar.bindLong(2, stickerDetailEntity2.getGroupId());
            rqoVar.bindLong(3, stickerDetailEntity2.getStickerType());
            if (stickerDetailEntity2.getName() == null) {
                rqoVar.bindNull(4);
            } else {
                rqoVar.bindString(4, stickerDetailEntity2.getName());
            }
            if (stickerDetailEntity2.getThumbnail() == null) {
                rqoVar.bindNull(5);
            } else {
                rqoVar.bindString(5, stickerDetailEntity2.getThumbnail());
            }
            rqoVar.bindLong(6, stickerDetailEntity2.isNew() ? 1L : 0L);
            rqoVar.bindLong(7, stickerDetailEntity2.getSortIndex());
            rqoVar.bindLong(8, stickerDetailEntity2.getVersion());
            rqoVar.bindLong(9, stickerDetailEntity2.getApiLevel());
            rqoVar.bindLong(10, stickerDetailEntity2.getShrinkRadio());
            rqoVar.bindLong(11, stickerDetailEntity2.isNeedFace() ? 1L : 0L);
            rqoVar.bindLong(12, stickerDetailEntity2.getFaceDetectPointModel());
            rqoVar.bindLong(13, stickerDetailEntity2.getUserLevel());
            if (stickerDetailEntity2.getHashTag() == null) {
                rqoVar.bindNull(14);
            } else {
                rqoVar.bindString(14, stickerDetailEntity2.getHashTag());
            }
            if (stickerDetailEntity2.getModelIds() == null) {
                rqoVar.bindNull(15);
            } else {
                rqoVar.bindString(15, stickerDetailEntity2.getModelIds());
            }
            rqoVar.bindLong(16, stickerDetailEntity2.getAggregateType());
            rqoVar.bindLong(17, stickerDetailEntity2.getParentId());
            if (stickerDetailEntity2.getChildIds() == null) {
                rqoVar.bindNull(18);
            } else {
                rqoVar.bindString(18, stickerDetailEntity2.getChildIds());
            }
            rqoVar.bindLong(19, stickerDetailEntity2.getRecentChildId());
            if (stickerDetailEntity2.getVideoUrl() == null) {
                rqoVar.bindNull(20);
            } else {
                rqoVar.bindString(20, stickerDetailEntity2.getVideoUrl());
            }
            if (stickerDetailEntity2.getMaterialId() == null) {
                rqoVar.bindNull(21);
            } else {
                rqoVar.bindString(21, stickerDetailEntity2.getMaterialId());
            }
            if (stickerDetailEntity2.getMaterialUrl() == null) {
                rqoVar.bindNull(22);
            } else {
                rqoVar.bindString(22, stickerDetailEntity2.getMaterialUrl());
            }
            if (stickerDetailEntity2.getMaterialFileId() == null) {
                rqoVar.bindNull(23);
            } else {
                rqoVar.bindString(23, stickerDetailEntity2.getMaterialFileId());
            }
            rqoVar.bindLong(24, stickerDetailEntity2.getMaterialType());
            if (stickerDetailEntity2.getRequestId() == null) {
                rqoVar.bindNull(25);
            } else {
                rqoVar.bindString(25, stickerDetailEntity2.getRequestId());
            }
            if (stickerDetailEntity2.getDescription() == null) {
                rqoVar.bindNull(26);
            } else {
                rqoVar.bindString(26, stickerDetailEntity2.getDescription());
            }
            if (stickerDetailEntity2.getTriggerActionIds() == null) {
                rqoVar.bindNull(27);
            } else {
                rqoVar.bindString(27, stickerDetailEntity2.getTriggerActionIds());
            }
            rqoVar.bindLong(28, stickerDetailEntity2.getMusicId());
            rqoVar.bindLong(29, stickerDetailEntity2.getMusicType());
            rqoVar.bindLong(30, stickerDetailEntity2.getEffectLimit());
            rqoVar.bindLong(31, stickerDetailEntity2.getId());
            rqoVar.bindLong(32, stickerDetailEntity2.getGroupId());
        }

        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "UPDATE OR REPLACE `sensear_detail` SET `id` = ?,`groupId` = ?,`stickerType` = ?,`name` = ?,`thumbnail` = ?,`isNew` = ?,`sortIndex` = ?,`version` = ?,`apiLevel` = ?,`shrinkRadio` = ?,`isNeedFace` = ?,`faceDetectPointModel` = ?,`userLevel` = ?,`hashTag` = ?,`modelIds` = ?,`aggregateType` = ?,`parentId` = ?,`childIds` = ?,`recentChildId` = ?,`videoUrl` = ?,`materialId` = ?,`materialUrl` = ?,`materialFileId` = ?,`materialType` = ?,`requestId` = ?,`description` = ?,`triggerActionIds` = ?,`musicId` = ?,`musicType` = ?,`effectLimit` = ? WHERE `id` = ? AND `groupId` = ?";
        }
    }

    final class y extends o17<StickerDetailEntity> {
        @Override // video.like.o17
        public final void v(rqo rqoVar, StickerDetailEntity stickerDetailEntity) {
            StickerDetailEntity stickerDetailEntity2 = stickerDetailEntity;
            rqoVar.bindLong(1, stickerDetailEntity2.getId());
            rqoVar.bindLong(2, stickerDetailEntity2.getGroupId());
            rqoVar.bindLong(3, stickerDetailEntity2.getStickerType());
            if (stickerDetailEntity2.getName() == null) {
                rqoVar.bindNull(4);
            } else {
                rqoVar.bindString(4, stickerDetailEntity2.getName());
            }
            if (stickerDetailEntity2.getThumbnail() == null) {
                rqoVar.bindNull(5);
            } else {
                rqoVar.bindString(5, stickerDetailEntity2.getThumbnail());
            }
            rqoVar.bindLong(6, stickerDetailEntity2.isNew() ? 1L : 0L);
            rqoVar.bindLong(7, stickerDetailEntity2.getSortIndex());
            rqoVar.bindLong(8, stickerDetailEntity2.getVersion());
            rqoVar.bindLong(9, stickerDetailEntity2.getApiLevel());
            rqoVar.bindLong(10, stickerDetailEntity2.getShrinkRadio());
            rqoVar.bindLong(11, stickerDetailEntity2.isNeedFace() ? 1L : 0L);
            rqoVar.bindLong(12, stickerDetailEntity2.getFaceDetectPointModel());
            rqoVar.bindLong(13, stickerDetailEntity2.getUserLevel());
            if (stickerDetailEntity2.getHashTag() == null) {
                rqoVar.bindNull(14);
            } else {
                rqoVar.bindString(14, stickerDetailEntity2.getHashTag());
            }
            if (stickerDetailEntity2.getModelIds() == null) {
                rqoVar.bindNull(15);
            } else {
                rqoVar.bindString(15, stickerDetailEntity2.getModelIds());
            }
            rqoVar.bindLong(16, stickerDetailEntity2.getAggregateType());
            rqoVar.bindLong(17, stickerDetailEntity2.getParentId());
            if (stickerDetailEntity2.getChildIds() == null) {
                rqoVar.bindNull(18);
            } else {
                rqoVar.bindString(18, stickerDetailEntity2.getChildIds());
            }
            rqoVar.bindLong(19, stickerDetailEntity2.getRecentChildId());
            if (stickerDetailEntity2.getVideoUrl() == null) {
                rqoVar.bindNull(20);
            } else {
                rqoVar.bindString(20, stickerDetailEntity2.getVideoUrl());
            }
            if (stickerDetailEntity2.getMaterialId() == null) {
                rqoVar.bindNull(21);
            } else {
                rqoVar.bindString(21, stickerDetailEntity2.getMaterialId());
            }
            if (stickerDetailEntity2.getMaterialUrl() == null) {
                rqoVar.bindNull(22);
            } else {
                rqoVar.bindString(22, stickerDetailEntity2.getMaterialUrl());
            }
            if (stickerDetailEntity2.getMaterialFileId() == null) {
                rqoVar.bindNull(23);
            } else {
                rqoVar.bindString(23, stickerDetailEntity2.getMaterialFileId());
            }
            rqoVar.bindLong(24, stickerDetailEntity2.getMaterialType());
            if (stickerDetailEntity2.getRequestId() == null) {
                rqoVar.bindNull(25);
            } else {
                rqoVar.bindString(25, stickerDetailEntity2.getRequestId());
            }
            if (stickerDetailEntity2.getDescription() == null) {
                rqoVar.bindNull(26);
            } else {
                rqoVar.bindString(26, stickerDetailEntity2.getDescription());
            }
            if (stickerDetailEntity2.getTriggerActionIds() == null) {
                rqoVar.bindNull(27);
            } else {
                rqoVar.bindString(27, stickerDetailEntity2.getTriggerActionIds());
            }
            rqoVar.bindLong(28, stickerDetailEntity2.getMusicId());
            rqoVar.bindLong(29, stickerDetailEntity2.getMusicType());
            rqoVar.bindLong(30, stickerDetailEntity2.getEffectLimit());
        }

        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "INSERT OR REPLACE INTO `sensear_detail` (`id`,`groupId`,`stickerType`,`name`,`thumbnail`,`isNew`,`sortIndex`,`version`,`apiLevel`,`shrinkRadio`,`isNeedFace`,`faceDetectPointModel`,`userLevel`,`hashTag`,`modelIds`,`aggregateType`,`parentId`,`childIds`,`recentChildId`,`videoUrl`,`materialId`,`materialUrl`,`materialFileId`,`materialType`,`requestId`,`description`,`triggerActionIds`,`musicId`,`musicType`,`effectLimit`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }
    }

    final class z extends SharedSQLiteStatement {
        @Override // androidx.room.SharedSQLiteStatement
        public final String x() {
            return "UPDATE sensear_detail SET version = ? WHERE materialId=? AND version<?";
        }
    }

    public z8o(RoomDatabase roomDatabase) {
        this.z = roomDatabase;
        this.y = new y(roomDatabase);
        this.f21671x = new x(roomDatabase);
        this.w = new w(roomDatabase);
        this.v = new v(roomDatabase);
        this.u = new u(roomDatabase);
        new a(roomDatabase);
        new b(roomDatabase);
        this.a = new c(roomDatabase);
        new d(roomDatabase);
        this.b = new z(roomDatabase);
    }

    @Override // video.like.y8o
    public final void a(int i) {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        SharedSQLiteStatement sharedSQLiteStatement = this.v;
        rqo y2 = sharedSQLiteStatement.y();
        y2.bindLong(1, i);
        roomDatabase.v();
        try {
            y2.executeUpdateDelete();
            roomDatabase.A();
        } finally {
            roomDatabase.c();
            sharedSQLiteStatement.w(y2);
        }
    }

    @Override // video.like.y8o
    public final void b(String str) {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        SharedSQLiteStatement sharedSQLiteStatement = this.a;
        rqo y2 = sharedSQLiteStatement.y();
        y2.bindLong(1, 0);
        if (str == null) {
            y2.bindNull(2);
        } else {
            y2.bindString(2, str);
        }
        roomDatabase.v();
        try {
            y2.executeUpdateDelete();
            roomDatabase.A();
        } finally {
            roomDatabase.c();
            sharedSQLiteStatement.w(y2);
        }
    }

    @Override // video.like.y8o
    public final ArrayList c(String str) {
        kem kemVar;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        int i3;
        String string4;
        int i4;
        String string5;
        int i5;
        String string6;
        int i6;
        String string7;
        int i7;
        String string8;
        int i8;
        kem b2 = kem.b(1, "SELECT * FROM sensear_detail WHERE materialId=?");
        if (str == null) {
            b2.bindNull(1);
        } else {
            b2.bindString(1, str);
        }
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        Cursor y2 = ih4.y(roomDatabase, b2, false);
        try {
            int y3 = g44.y(y2, SilentAuthInfo.KEY_ID);
            int y4 = g44.y(y2, "groupId");
            int y5 = g44.y(y2, "stickerType");
            int y6 = g44.y(y2, "name");
            int y7 = g44.y(y2, "thumbnail");
            int y8 = g44.y(y2, "isNew");
            int y9 = g44.y(y2, "sortIndex");
            int y10 = g44.y(y2, "version");
            int y11 = g44.y(y2, "apiLevel");
            int y12 = g44.y(y2, "shrinkRadio");
            int y13 = g44.y(y2, "isNeedFace");
            int y14 = g44.y(y2, "faceDetectPointModel");
            int y15 = g44.y(y2, "userLevel");
            int y16 = g44.y(y2, "hashTag");
            kemVar = b2;
            try {
                int y17 = g44.y(y2, "modelIds");
                int y18 = g44.y(y2, "aggregateType");
                int y19 = g44.y(y2, "parentId");
                int y20 = g44.y(y2, "childIds");
                int y21 = g44.y(y2, "recentChildId");
                int y22 = g44.y(y2, "videoUrl");
                int y23 = g44.y(y2, "materialId");
                int y24 = g44.y(y2, "materialUrl");
                int y25 = g44.y(y2, "materialFileId");
                int y26 = g44.y(y2, "materialType");
                int y27 = g44.y(y2, "requestId");
                int y28 = g44.y(y2, VEConfigCenter.JSONKeys.NAME_DESCRIPTION);
                int y29 = g44.y(y2, "triggerActionIds");
                int y30 = g44.y(y2, "musicId");
                int y31 = g44.y(y2, "musicType");
                int y32 = g44.y(y2, "effectLimit");
                int i9 = y16;
                ArrayList arrayList = new ArrayList(y2.getCount());
                while (y2.moveToNext()) {
                    int i10 = y2.getInt(y3);
                    int i11 = y2.getInt(y4);
                    int i12 = y2.getInt(y5);
                    String string9 = y2.isNull(y6) ? null : y2.getString(y6);
                    String string10 = y2.isNull(y7) ? null : y2.getString(y7);
                    boolean z2 = y2.getInt(y8) != 0;
                    int i13 = y2.getInt(y9);
                    int i14 = y2.getInt(y10);
                    int i15 = y2.getInt(y11);
                    int i16 = y2.getInt(y12);
                    boolean z3 = y2.getInt(y13) != 0;
                    int i17 = y2.getInt(y14);
                    int i18 = y2.getInt(y15);
                    int i19 = i9;
                    String string11 = y2.isNull(i19) ? null : y2.getString(i19);
                    int i20 = y17;
                    int i21 = y3;
                    String string12 = y2.isNull(i20) ? null : y2.getString(i20);
                    int i22 = y18;
                    int i23 = y2.getInt(i22);
                    int i24 = y19;
                    int i25 = y2.getInt(i24);
                    y19 = i24;
                    int i26 = y20;
                    if (y2.isNull(i26)) {
                        y20 = i26;
                        i = y21;
                        string = null;
                    } else {
                        string = y2.getString(i26);
                        y20 = i26;
                        i = y21;
                    }
                    int i27 = y2.getInt(i);
                    y21 = i;
                    int i28 = y22;
                    if (y2.isNull(i28)) {
                        y22 = i28;
                        i2 = y23;
                        string2 = null;
                    } else {
                        string2 = y2.getString(i28);
                        y22 = i28;
                        i2 = y23;
                    }
                    if (y2.isNull(i2)) {
                        y23 = i2;
                        i3 = y24;
                        string3 = null;
                    } else {
                        string3 = y2.getString(i2);
                        y23 = i2;
                        i3 = y24;
                    }
                    if (y2.isNull(i3)) {
                        y24 = i3;
                        i4 = y25;
                        string4 = null;
                    } else {
                        string4 = y2.getString(i3);
                        y24 = i3;
                        i4 = y25;
                    }
                    if (y2.isNull(i4)) {
                        y25 = i4;
                        i5 = y26;
                        string5 = null;
                    } else {
                        string5 = y2.getString(i4);
                        y25 = i4;
                        i5 = y26;
                    }
                    int i29 = y2.getInt(i5);
                    y26 = i5;
                    int i30 = y27;
                    if (y2.isNull(i30)) {
                        y27 = i30;
                        i6 = y28;
                        string6 = null;
                    } else {
                        string6 = y2.getString(i30);
                        y27 = i30;
                        i6 = y28;
                    }
                    if (y2.isNull(i6)) {
                        y28 = i6;
                        i7 = y29;
                        string7 = null;
                    } else {
                        string7 = y2.getString(i6);
                        y28 = i6;
                        i7 = y29;
                    }
                    if (y2.isNull(i7)) {
                        y29 = i7;
                        i8 = y30;
                        string8 = null;
                    } else {
                        string8 = y2.getString(i7);
                        y29 = i7;
                        i8 = y30;
                    }
                    long j = y2.getLong(i8);
                    y30 = i8;
                    int i31 = y31;
                    int i32 = y2.getInt(i31);
                    y31 = i31;
                    int i33 = y32;
                    y32 = i33;
                    arrayList.add(new StickerDetailEntity(i10, i11, i12, string9, string10, z2, i13, i14, i15, i16, z3, i17, i18, string11, string12, i23, i25, string, i27, string2, string3, string4, string5, i29, string6, string7, string8, j, i32, y2.getInt(i33)));
                    y3 = i21;
                    y17 = i20;
                    y18 = i22;
                    i9 = i19;
                }
                y2.close();
                kemVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                y2.close();
                kemVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kemVar = b2;
        }
    }

    @Override // video.like.y8o
    public final ArrayList d(int i) {
        kem kemVar;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        String string;
        int i2;
        String string2;
        int i3;
        String string3;
        int i4;
        String string4;
        int i5;
        String string5;
        int i6;
        String string6;
        int i7;
        String string7;
        int i8;
        String string8;
        int i9;
        kem b2 = kem.b(1, "SELECT * FROM sensear_detail WHERE id=?");
        b2.bindLong(1, i);
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        Cursor y16 = ih4.y(roomDatabase, b2, false);
        try {
            y2 = g44.y(y16, SilentAuthInfo.KEY_ID);
            y3 = g44.y(y16, "groupId");
            y4 = g44.y(y16, "stickerType");
            y5 = g44.y(y16, "name");
            y6 = g44.y(y16, "thumbnail");
            y7 = g44.y(y16, "isNew");
            y8 = g44.y(y16, "sortIndex");
            y9 = g44.y(y16, "version");
            y10 = g44.y(y16, "apiLevel");
            y11 = g44.y(y16, "shrinkRadio");
            y12 = g44.y(y16, "isNeedFace");
            y13 = g44.y(y16, "faceDetectPointModel");
            y14 = g44.y(y16, "userLevel");
            y15 = g44.y(y16, "hashTag");
            kemVar = b2;
        } catch (Throwable th) {
            th = th;
            kemVar = b2;
        }
        try {
            int y17 = g44.y(y16, "modelIds");
            int y18 = g44.y(y16, "aggregateType");
            int y19 = g44.y(y16, "parentId");
            int y20 = g44.y(y16, "childIds");
            int y21 = g44.y(y16, "recentChildId");
            int y22 = g44.y(y16, "videoUrl");
            int y23 = g44.y(y16, "materialId");
            int y24 = g44.y(y16, "materialUrl");
            int y25 = g44.y(y16, "materialFileId");
            int y26 = g44.y(y16, "materialType");
            int y27 = g44.y(y16, "requestId");
            int y28 = g44.y(y16, VEConfigCenter.JSONKeys.NAME_DESCRIPTION);
            int y29 = g44.y(y16, "triggerActionIds");
            int y30 = g44.y(y16, "musicId");
            int y31 = g44.y(y16, "musicType");
            int y32 = g44.y(y16, "effectLimit");
            int i10 = y15;
            ArrayList arrayList = new ArrayList(y16.getCount());
            while (y16.moveToNext()) {
                int i11 = y16.getInt(y2);
                int i12 = y16.getInt(y3);
                int i13 = y16.getInt(y4);
                String string9 = y16.isNull(y5) ? null : y16.getString(y5);
                String string10 = y16.isNull(y6) ? null : y16.getString(y6);
                boolean z2 = y16.getInt(y7) != 0;
                int i14 = y16.getInt(y8);
                int i15 = y16.getInt(y9);
                int i16 = y16.getInt(y10);
                int i17 = y16.getInt(y11);
                boolean z3 = y16.getInt(y12) != 0;
                int i18 = y16.getInt(y13);
                int i19 = y16.getInt(y14);
                int i20 = i10;
                String string11 = y16.isNull(i20) ? null : y16.getString(i20);
                int i21 = y17;
                int i22 = y2;
                String string12 = y16.isNull(i21) ? null : y16.getString(i21);
                int i23 = y18;
                int i24 = y16.getInt(i23);
                int i25 = y19;
                int i26 = y16.getInt(i25);
                y19 = i25;
                int i27 = y20;
                if (y16.isNull(i27)) {
                    y20 = i27;
                    i2 = y21;
                    string = null;
                } else {
                    string = y16.getString(i27);
                    y20 = i27;
                    i2 = y21;
                }
                int i28 = y16.getInt(i2);
                y21 = i2;
                int i29 = y22;
                if (y16.isNull(i29)) {
                    y22 = i29;
                    i3 = y23;
                    string2 = null;
                } else {
                    string2 = y16.getString(i29);
                    y22 = i29;
                    i3 = y23;
                }
                if (y16.isNull(i3)) {
                    y23 = i3;
                    i4 = y24;
                    string3 = null;
                } else {
                    string3 = y16.getString(i3);
                    y23 = i3;
                    i4 = y24;
                }
                if (y16.isNull(i4)) {
                    y24 = i4;
                    i5 = y25;
                    string4 = null;
                } else {
                    string4 = y16.getString(i4);
                    y24 = i4;
                    i5 = y25;
                }
                if (y16.isNull(i5)) {
                    y25 = i5;
                    i6 = y26;
                    string5 = null;
                } else {
                    string5 = y16.getString(i5);
                    y25 = i5;
                    i6 = y26;
                }
                int i30 = y16.getInt(i6);
                y26 = i6;
                int i31 = y27;
                if (y16.isNull(i31)) {
                    y27 = i31;
                    i7 = y28;
                    string6 = null;
                } else {
                    string6 = y16.getString(i31);
                    y27 = i31;
                    i7 = y28;
                }
                if (y16.isNull(i7)) {
                    y28 = i7;
                    i8 = y29;
                    string7 = null;
                } else {
                    string7 = y16.getString(i7);
                    y28 = i7;
                    i8 = y29;
                }
                if (y16.isNull(i8)) {
                    y29 = i8;
                    i9 = y30;
                    string8 = null;
                } else {
                    string8 = y16.getString(i8);
                    y29 = i8;
                    i9 = y30;
                }
                long j = y16.getLong(i9);
                y30 = i9;
                int i32 = y31;
                int i33 = y16.getInt(i32);
                y31 = i32;
                int i34 = y32;
                y32 = i34;
                arrayList.add(new StickerDetailEntity(i11, i12, i13, string9, string10, z2, i14, i15, i16, i17, z3, i18, i19, string11, string12, i24, i26, string, i28, string2, string3, string4, string5, i30, string6, string7, string8, j, i33, y16.getInt(i34)));
                y2 = i22;
                y17 = i21;
                y18 = i23;
                i10 = i20;
            }
            y16.close();
            kemVar.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            y16.close();
            kemVar.release();
            throw th;
        }
    }

    @Override // video.like.y8o
    public final Object e(int i, ContinuationImpl continuationImpl) {
        kem b2 = kem.b(1, "SELECT * FROM sensear_detail WHERE groupId=? ORDER BY sortIndex ASC");
        b2.bindLong(1, i);
        return androidx.room.w.y(this.z, new CancellationSignal(), new a9o(this, b2), continuationImpl);
    }

    @Override // video.like.y8o
    public final void f(int i) {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        SharedSQLiteStatement sharedSQLiteStatement = this.w;
        rqo y2 = sharedSQLiteStatement.y();
        y2.bindLong(1, i);
        roomDatabase.v();
        try {
            y2.executeUpdateDelete();
            roomDatabase.A();
        } finally {
            roomDatabase.c();
            sharedSQLiteStatement.w(y2);
        }
    }

    @Override // video.like.y8o
    public final void g(int i, String str) {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        SharedSQLiteStatement sharedSQLiteStatement = this.b;
        rqo y2 = sharedSQLiteStatement.y();
        long j = i;
        y2.bindLong(1, j);
        if (str == null) {
            y2.bindNull(2);
        } else {
            y2.bindString(2, str);
        }
        y2.bindLong(3, j);
        roomDatabase.v();
        try {
            y2.executeUpdateDelete();
            roomDatabase.A();
        } finally {
            roomDatabase.c();
            sharedSQLiteStatement.w(y2);
        }
    }

    @Override // video.like.y8o
    public final StickerDetailEntity u(int i) {
        kem kemVar;
        String string;
        int i2;
        String string2;
        int i3;
        String string3;
        int i4;
        String string4;
        int i5;
        String string5;
        int i6;
        String string6;
        int i7;
        String string7;
        int i8;
        String string8;
        int i9;
        String string9;
        int i10;
        kem b2 = kem.b(1, "SELECT * FROM sensear_detail WHERE id=? LIMIT 1");
        b2.bindLong(1, i);
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        Cursor y2 = ih4.y(roomDatabase, b2, false);
        try {
            int y3 = g44.y(y2, SilentAuthInfo.KEY_ID);
            int y4 = g44.y(y2, "groupId");
            int y5 = g44.y(y2, "stickerType");
            int y6 = g44.y(y2, "name");
            int y7 = g44.y(y2, "thumbnail");
            int y8 = g44.y(y2, "isNew");
            int y9 = g44.y(y2, "sortIndex");
            int y10 = g44.y(y2, "version");
            int y11 = g44.y(y2, "apiLevel");
            int y12 = g44.y(y2, "shrinkRadio");
            int y13 = g44.y(y2, "isNeedFace");
            int y14 = g44.y(y2, "faceDetectPointModel");
            int y15 = g44.y(y2, "userLevel");
            int y16 = g44.y(y2, "hashTag");
            kemVar = b2;
            try {
                int y17 = g44.y(y2, "modelIds");
                int y18 = g44.y(y2, "aggregateType");
                int y19 = g44.y(y2, "parentId");
                int y20 = g44.y(y2, "childIds");
                int y21 = g44.y(y2, "recentChildId");
                int y22 = g44.y(y2, "videoUrl");
                int y23 = g44.y(y2, "materialId");
                int y24 = g44.y(y2, "materialUrl");
                int y25 = g44.y(y2, "materialFileId");
                int y26 = g44.y(y2, "materialType");
                int y27 = g44.y(y2, "requestId");
                int y28 = g44.y(y2, VEConfigCenter.JSONKeys.NAME_DESCRIPTION);
                int y29 = g44.y(y2, "triggerActionIds");
                int y30 = g44.y(y2, "musicId");
                int y31 = g44.y(y2, "musicType");
                int y32 = g44.y(y2, "effectLimit");
                StickerDetailEntity stickerDetailEntity = null;
                if (y2.moveToFirst()) {
                    int i11 = y2.getInt(y3);
                    int i12 = y2.getInt(y4);
                    int i13 = y2.getInt(y5);
                    String string10 = y2.isNull(y6) ? null : y2.getString(y6);
                    String string11 = y2.isNull(y7) ? null : y2.getString(y7);
                    boolean z2 = y2.getInt(y8) != 0;
                    int i14 = y2.getInt(y9);
                    int i15 = y2.getInt(y10);
                    int i16 = y2.getInt(y11);
                    int i17 = y2.getInt(y12);
                    boolean z3 = y2.getInt(y13) != 0;
                    int i18 = y2.getInt(y14);
                    int i19 = y2.getInt(y15);
                    if (y2.isNull(y16)) {
                        i2 = y17;
                        string = null;
                    } else {
                        string = y2.getString(y16);
                        i2 = y17;
                    }
                    if (y2.isNull(i2)) {
                        i3 = y18;
                        string2 = null;
                    } else {
                        string2 = y2.getString(i2);
                        i3 = y18;
                    }
                    int i20 = y2.getInt(i3);
                    int i21 = y2.getInt(y19);
                    if (y2.isNull(y20)) {
                        i4 = y21;
                        string3 = null;
                    } else {
                        string3 = y2.getString(y20);
                        i4 = y21;
                    }
                    int i22 = y2.getInt(i4);
                    if (y2.isNull(y22)) {
                        i5 = y23;
                        string4 = null;
                    } else {
                        string4 = y2.getString(y22);
                        i5 = y23;
                    }
                    if (y2.isNull(i5)) {
                        i6 = y24;
                        string5 = null;
                    } else {
                        string5 = y2.getString(i5);
                        i6 = y24;
                    }
                    if (y2.isNull(i6)) {
                        i7 = y25;
                        string6 = null;
                    } else {
                        string6 = y2.getString(i6);
                        i7 = y25;
                    }
                    if (y2.isNull(i7)) {
                        i8 = y26;
                        string7 = null;
                    } else {
                        string7 = y2.getString(i7);
                        i8 = y26;
                    }
                    int i23 = y2.getInt(i8);
                    if (y2.isNull(y27)) {
                        i9 = y28;
                        string8 = null;
                    } else {
                        string8 = y2.getString(y27);
                        i9 = y28;
                    }
                    if (y2.isNull(i9)) {
                        i10 = y29;
                        string9 = null;
                    } else {
                        string9 = y2.getString(i9);
                        i10 = y29;
                    }
                    stickerDetailEntity = new StickerDetailEntity(i11, i12, i13, string10, string11, z2, i14, i15, i16, i17, z3, i18, i19, string, string2, i20, i21, string3, i22, string4, string5, string6, string7, i23, string8, string9, y2.isNull(i10) ? null : y2.getString(i10), y2.getLong(y30), y2.getInt(y31), y2.getInt(y32));
                }
                y2.close();
                kemVar.release();
                return stickerDetailEntity;
            } catch (Throwable th) {
                th = th;
                y2.close();
                kemVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kemVar = b2;
        }
    }

    @Override // video.like.y8o
    public final void v(StickerDetailEntity... stickerDetailEntityArr) {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        roomDatabase.v();
        try {
            this.f21671x.a(stickerDetailEntityArr);
            roomDatabase.A();
        } finally {
            roomDatabase.c();
        }
    }

    @Override // video.like.y8o
    public final ArrayList w(int i) {
        kem kemVar;
        int y2;
        int y3;
        int y4;
        int y5;
        int y6;
        int y7;
        int y8;
        int y9;
        int y10;
        int y11;
        int y12;
        int y13;
        int y14;
        int y15;
        String string;
        int i2;
        String string2;
        int i3;
        String string3;
        int i4;
        String string4;
        int i5;
        String string5;
        int i6;
        String string6;
        int i7;
        String string7;
        int i8;
        String string8;
        int i9;
        kem b2 = kem.b(1, "SELECT * FROM sensear_detail WHERE groupId=?");
        b2.bindLong(1, i);
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        Cursor y16 = ih4.y(roomDatabase, b2, false);
        try {
            y2 = g44.y(y16, SilentAuthInfo.KEY_ID);
            y3 = g44.y(y16, "groupId");
            y4 = g44.y(y16, "stickerType");
            y5 = g44.y(y16, "name");
            y6 = g44.y(y16, "thumbnail");
            y7 = g44.y(y16, "isNew");
            y8 = g44.y(y16, "sortIndex");
            y9 = g44.y(y16, "version");
            y10 = g44.y(y16, "apiLevel");
            y11 = g44.y(y16, "shrinkRadio");
            y12 = g44.y(y16, "isNeedFace");
            y13 = g44.y(y16, "faceDetectPointModel");
            y14 = g44.y(y16, "userLevel");
            y15 = g44.y(y16, "hashTag");
            kemVar = b2;
        } catch (Throwable th) {
            th = th;
            kemVar = b2;
        }
        try {
            int y17 = g44.y(y16, "modelIds");
            int y18 = g44.y(y16, "aggregateType");
            int y19 = g44.y(y16, "parentId");
            int y20 = g44.y(y16, "childIds");
            int y21 = g44.y(y16, "recentChildId");
            int y22 = g44.y(y16, "videoUrl");
            int y23 = g44.y(y16, "materialId");
            int y24 = g44.y(y16, "materialUrl");
            int y25 = g44.y(y16, "materialFileId");
            int y26 = g44.y(y16, "materialType");
            int y27 = g44.y(y16, "requestId");
            int y28 = g44.y(y16, VEConfigCenter.JSONKeys.NAME_DESCRIPTION);
            int y29 = g44.y(y16, "triggerActionIds");
            int y30 = g44.y(y16, "musicId");
            int y31 = g44.y(y16, "musicType");
            int y32 = g44.y(y16, "effectLimit");
            int i10 = y15;
            ArrayList arrayList = new ArrayList(y16.getCount());
            while (y16.moveToNext()) {
                int i11 = y16.getInt(y2);
                int i12 = y16.getInt(y3);
                int i13 = y16.getInt(y4);
                String string9 = y16.isNull(y5) ? null : y16.getString(y5);
                String string10 = y16.isNull(y6) ? null : y16.getString(y6);
                boolean z2 = y16.getInt(y7) != 0;
                int i14 = y16.getInt(y8);
                int i15 = y16.getInt(y9);
                int i16 = y16.getInt(y10);
                int i17 = y16.getInt(y11);
                boolean z3 = y16.getInt(y12) != 0;
                int i18 = y16.getInt(y13);
                int i19 = y16.getInt(y14);
                int i20 = i10;
                String string11 = y16.isNull(i20) ? null : y16.getString(i20);
                int i21 = y17;
                int i22 = y2;
                String string12 = y16.isNull(i21) ? null : y16.getString(i21);
                int i23 = y18;
                int i24 = y16.getInt(i23);
                int i25 = y19;
                int i26 = y16.getInt(i25);
                y19 = i25;
                int i27 = y20;
                if (y16.isNull(i27)) {
                    y20 = i27;
                    i2 = y21;
                    string = null;
                } else {
                    string = y16.getString(i27);
                    y20 = i27;
                    i2 = y21;
                }
                int i28 = y16.getInt(i2);
                y21 = i2;
                int i29 = y22;
                if (y16.isNull(i29)) {
                    y22 = i29;
                    i3 = y23;
                    string2 = null;
                } else {
                    string2 = y16.getString(i29);
                    y22 = i29;
                    i3 = y23;
                }
                if (y16.isNull(i3)) {
                    y23 = i3;
                    i4 = y24;
                    string3 = null;
                } else {
                    string3 = y16.getString(i3);
                    y23 = i3;
                    i4 = y24;
                }
                if (y16.isNull(i4)) {
                    y24 = i4;
                    i5 = y25;
                    string4 = null;
                } else {
                    string4 = y16.getString(i4);
                    y24 = i4;
                    i5 = y25;
                }
                if (y16.isNull(i5)) {
                    y25 = i5;
                    i6 = y26;
                    string5 = null;
                } else {
                    string5 = y16.getString(i5);
                    y25 = i5;
                    i6 = y26;
                }
                int i30 = y16.getInt(i6);
                y26 = i6;
                int i31 = y27;
                if (y16.isNull(i31)) {
                    y27 = i31;
                    i7 = y28;
                    string6 = null;
                } else {
                    string6 = y16.getString(i31);
                    y27 = i31;
                    i7 = y28;
                }
                if (y16.isNull(i7)) {
                    y28 = i7;
                    i8 = y29;
                    string7 = null;
                } else {
                    string7 = y16.getString(i7);
                    y28 = i7;
                    i8 = y29;
                }
                if (y16.isNull(i8)) {
                    y29 = i8;
                    i9 = y30;
                    string8 = null;
                } else {
                    string8 = y16.getString(i8);
                    y29 = i8;
                    i9 = y30;
                }
                long j = y16.getLong(i9);
                y30 = i9;
                int i32 = y31;
                int i33 = y16.getInt(i32);
                y31 = i32;
                int i34 = y32;
                y32 = i34;
                arrayList.add(new StickerDetailEntity(i11, i12, i13, string9, string10, z2, i14, i15, i16, i17, z3, i18, i19, string11, string12, i24, i26, string, i28, string2, string3, string4, string5, i30, string6, string7, string8, j, i33, y16.getInt(i34)));
                y2 = i22;
                y17 = i21;
                y18 = i23;
                i10 = i20;
            }
            y16.close();
            kemVar.release();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            y16.close();
            kemVar.release();
            throw th;
        }
    }

    @Override // video.like.y8o
    public final ArrayList x(List list) {
        kem kemVar;
        String string;
        int i;
        String string2;
        int i2;
        String string3;
        int i3;
        String string4;
        int i4;
        String string5;
        int i5;
        String string6;
        int i6;
        String string7;
        int i7;
        String string8;
        int i8;
        StringBuilder z2 = gp3.z("SELECT * FROM sensear_detail WHERE id IN (");
        int size = list.size();
        ggo.z(size, z2);
        z2.append(")");
        kem b2 = kem.b(size, z2.toString());
        Iterator it = list.iterator();
        int i9 = 1;
        while (it.hasNext()) {
            b2.bindLong(i9, ((Integer) it.next()).intValue());
            i9++;
        }
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        Cursor y2 = ih4.y(roomDatabase, b2, false);
        try {
            int y3 = g44.y(y2, SilentAuthInfo.KEY_ID);
            int y4 = g44.y(y2, "groupId");
            int y5 = g44.y(y2, "stickerType");
            int y6 = g44.y(y2, "name");
            int y7 = g44.y(y2, "thumbnail");
            int y8 = g44.y(y2, "isNew");
            int y9 = g44.y(y2, "sortIndex");
            int y10 = g44.y(y2, "version");
            int y11 = g44.y(y2, "apiLevel");
            int y12 = g44.y(y2, "shrinkRadio");
            int y13 = g44.y(y2, "isNeedFace");
            int y14 = g44.y(y2, "faceDetectPointModel");
            int y15 = g44.y(y2, "userLevel");
            int y16 = g44.y(y2, "hashTag");
            kemVar = b2;
            try {
                int y17 = g44.y(y2, "modelIds");
                int y18 = g44.y(y2, "aggregateType");
                int y19 = g44.y(y2, "parentId");
                int y20 = g44.y(y2, "childIds");
                int y21 = g44.y(y2, "recentChildId");
                int y22 = g44.y(y2, "videoUrl");
                int y23 = g44.y(y2, "materialId");
                int y24 = g44.y(y2, "materialUrl");
                int y25 = g44.y(y2, "materialFileId");
                int y26 = g44.y(y2, "materialType");
                int y27 = g44.y(y2, "requestId");
                int y28 = g44.y(y2, VEConfigCenter.JSONKeys.NAME_DESCRIPTION);
                int y29 = g44.y(y2, "triggerActionIds");
                int y30 = g44.y(y2, "musicId");
                int y31 = g44.y(y2, "musicType");
                int y32 = g44.y(y2, "effectLimit");
                int i10 = y16;
                ArrayList arrayList = new ArrayList(y2.getCount());
                while (y2.moveToNext()) {
                    int i11 = y2.getInt(y3);
                    int i12 = y2.getInt(y4);
                    int i13 = y2.getInt(y5);
                    String string9 = y2.isNull(y6) ? null : y2.getString(y6);
                    String string10 = y2.isNull(y7) ? null : y2.getString(y7);
                    boolean z3 = y2.getInt(y8) != 0;
                    int i14 = y2.getInt(y9);
                    int i15 = y2.getInt(y10);
                    int i16 = y2.getInt(y11);
                    int i17 = y2.getInt(y12);
                    boolean z4 = y2.getInt(y13) != 0;
                    int i18 = y2.getInt(y14);
                    int i19 = y2.getInt(y15);
                    int i20 = i10;
                    String string11 = y2.isNull(i20) ? null : y2.getString(i20);
                    int i21 = y17;
                    int i22 = y3;
                    String string12 = y2.isNull(i21) ? null : y2.getString(i21);
                    int i23 = y18;
                    int i24 = y2.getInt(i23);
                    int i25 = y19;
                    int i26 = y2.getInt(i25);
                    y19 = i25;
                    int i27 = y20;
                    if (y2.isNull(i27)) {
                        y20 = i27;
                        i = y21;
                        string = null;
                    } else {
                        string = y2.getString(i27);
                        y20 = i27;
                        i = y21;
                    }
                    int i28 = y2.getInt(i);
                    y21 = i;
                    int i29 = y22;
                    if (y2.isNull(i29)) {
                        y22 = i29;
                        i2 = y23;
                        string2 = null;
                    } else {
                        string2 = y2.getString(i29);
                        y22 = i29;
                        i2 = y23;
                    }
                    if (y2.isNull(i2)) {
                        y23 = i2;
                        i3 = y24;
                        string3 = null;
                    } else {
                        string3 = y2.getString(i2);
                        y23 = i2;
                        i3 = y24;
                    }
                    if (y2.isNull(i3)) {
                        y24 = i3;
                        i4 = y25;
                        string4 = null;
                    } else {
                        string4 = y2.getString(i3);
                        y24 = i3;
                        i4 = y25;
                    }
                    if (y2.isNull(i4)) {
                        y25 = i4;
                        i5 = y26;
                        string5 = null;
                    } else {
                        string5 = y2.getString(i4);
                        y25 = i4;
                        i5 = y26;
                    }
                    int i30 = y2.getInt(i5);
                    y26 = i5;
                    int i31 = y27;
                    if (y2.isNull(i31)) {
                        y27 = i31;
                        i6 = y28;
                        string6 = null;
                    } else {
                        string6 = y2.getString(i31);
                        y27 = i31;
                        i6 = y28;
                    }
                    if (y2.isNull(i6)) {
                        y28 = i6;
                        i7 = y29;
                        string7 = null;
                    } else {
                        string7 = y2.getString(i6);
                        y28 = i6;
                        i7 = y29;
                    }
                    if (y2.isNull(i7)) {
                        y29 = i7;
                        i8 = y30;
                        string8 = null;
                    } else {
                        string8 = y2.getString(i7);
                        y29 = i7;
                        i8 = y30;
                    }
                    long j = y2.getLong(i8);
                    y30 = i8;
                    int i32 = y31;
                    int i33 = y2.getInt(i32);
                    y31 = i32;
                    int i34 = y32;
                    y32 = i34;
                    arrayList.add(new StickerDetailEntity(i11, i12, i13, string9, string10, z3, i14, i15, i16, i17, z4, i18, i19, string11, string12, i24, i26, string, i28, string2, string3, string4, string5, i30, string6, string7, string8, j, i33, y2.getInt(i34)));
                    y3 = i22;
                    y17 = i21;
                    y18 = i23;
                    i10 = i20;
                }
                y2.close();
                kemVar.release();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                y2.close();
                kemVar.release();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            kemVar = b2;
        }
    }

    @Override // video.like.y8o
    public final int y() {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        SharedSQLiteStatement sharedSQLiteStatement = this.u;
        rqo y2 = sharedSQLiteStatement.y();
        roomDatabase.v();
        try {
            int executeUpdateDelete = y2.executeUpdateDelete();
            roomDatabase.A();
            return executeUpdateDelete;
        } finally {
            roomDatabase.c();
            sharedSQLiteStatement.w(y2);
        }
    }

    @Override // video.like.y8o
    public final void z(ArrayList arrayList) {
        RoomDatabase roomDatabase = this.z;
        roomDatabase.w();
        roomDatabase.v();
        try {
            this.y.u(arrayList);
            roomDatabase.A();
        } finally {
            roomDatabase.c();
        }
    }
}

~~~

### additional: video/like/naj.java
~~~java
package video.like;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import sg.bigo.live.uid.Uid;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes3.dex */
public final class naj extends i5b {
    public static final /* synthetic */ int M = 0;
    public String A;
    public byte B;
    public String C;
    public long D;
    public String E;
    public long F;
    public long G;
    public int H;
    public List<String> I;
    public long J;
    public byte K;
    public HashMap<String, String> L;
    public int c;
    public byte d;
    public String f;
    public String g;
    public int h;
    public int i;
    public String j;
    public int k;
    public ArrayList<String> l;

    /* renamed from: m, reason: collision with root package name */
    private final List<Integer> f16496m;
    private final ArrayList<Uid> n;
    public byte o;
    public String p;
    public long q;

    /* renamed from: r, reason: collision with root package name */
    public byte f16497r;

    /* renamed from: s, reason: collision with root package name */
    public List<String> f16498s;
    public int t;

    public naj() {
        a();
        this.l = new ArrayList<>(1);
        this.f16496m = Collections.emptyList();
        this.n = new ArrayList<>();
        this.f16498s = new ArrayList();
        this.I = Collections.emptyList();
        this.L = new HashMap<>();
    }

    @Override // sg.bigo.live.protocol.IProtocolCompat32
    public final int L() {
        return 823069;
    }

    @Override // video.like.o2g
    public final ByteBuffer marshall(ByteBuffer byteBuffer) {
        p(byteBuffer);
        byteBuffer.putInt(this.c);
        byteBuffer.put(this.d);
        h1l.b(this.f, byteBuffer);
        h1l.b(this.g, byteBuffer);
        byteBuffer.putInt(this.h);
        byteBuffer.putInt(this.i);
        h1l.b(this.j, byteBuffer);
        h1l.u(byteBuffer, this.l, String.class);
        h1l.u(byteBuffer, this.f16496m, Integer.class);
        l(byteBuffer, this.n, Uid.class);
        byteBuffer.put(this.o);
        h1l.b(this.p, byteBuffer);
        byteBuffer.putLong(this.q);
        byteBuffer.put(this.f16497r);
        h1l.u(byteBuffer, this.f16498s, String.class);
        byteBuffer.put((byte) 0);
        byteBuffer.putInt(this.t);
        h1l.b(this.A, byteBuffer);
        byteBuffer.put(this.B);
        byteBuffer.putInt(this.k);
        h1l.b(this.C, byteBuffer);
        byteBuffer.putLong(this.D);
        h1l.b(this.E, byteBuffer);
        byteBuffer.putLong(this.F);
        byteBuffer.putLong(this.G);
        byteBuffer.putInt(this.H);
        h1l.u(byteBuffer, this.I, String.class);
        byteBuffer.putLong(this.J);
        byteBuffer.put(this.K);
        h1l.a(byteBuffer, this.L, String.class);
        return byteBuffer;
    }

    @Override // video.like.k5b
    public final int seq() {
        return this.c;
    }

    @Override // video.like.k5b
    public final void setSeq(int i) {
        this.c = i;
    }

    @Override // sg.bigo.live.protocol.IProtocolCompat32, video.like.o2g
    public final int size() {
        return h1l.x(this.L) + h1l.y(this.I) + h1l.z(this.E) + h1l.z(this.C) + h1l.z(this.A) + h1l.y(this.f16498s) + h1l.z(this.p) + d(this.n) + h1l.y(this.f16496m) + h1l.y(this.l) + h1l.z(this.j) + h1l.z(this.g) + h1l.z(this.f) + super.size() + 69 + 1;
    }

    @Override // sg.bigo.live.protocol.IProtocolCompat32
    @NonNull
    public final String toString() {
        return "PCS_KKPublishPost{,sessionId=" + this.k + ",seqId=" + this.c + ",type=" + ((int) this.d) + ",msgText=" + this.f + ",videoUrl=" + this.g + ",videoWidth=" + this.h + ",videoHeight=" + this.i + ",optionData=" + this.j + ",urls=" + this.l + ",videoLabels=" + this.f16496m + ",atUids=" + this.n + ",flag=" + ((int) this.o) + ",userLoc=" + this.p + ",taskId=" + this.q + ",nearBy=" + ((int) this.f16497r) + ",hashTags=" + this.f16498s + ",versionCode=0,musicId=" + this.t + ",musicName=" + this.A + ",privateFlag=" + ((int) this.B) + ",atInfo=" + this.C + ",soundId=" + this.D + ",coverText=" + this.E + ",duetPostId=" + this.F + ",duetPostIdV2" + this.G + "privacySwitch=" + this.H + "titleCoverUrls=" + this.I + "exportAndUpload=" + ((int) this.K) + "}" + super.toString();
    }

    @Override // video.like.o2g
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        throw new UnsupportedOperationException();
    }
}

~~~

### additional: video/like/g6l.java
~~~java
package video.like;

import com.yy.sdk.protocol.videocommunity.PublishLinkData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.produce.publish.MediaShareDataUtils;
import sg.bigo.live.uid.Uid;

/* loaded from: classes16.dex */
public final class g6l extends sg1 {
    private final long A;
    private final int B;

    @Nullable
    private final Long C;

    @Nullable
    private final PublishLinkData D;

    @Nullable
    private final b6l E;
    private final int F;
    private final int G;
    private final boolean H;

    @NotNull
    private final String a;

    @NotNull
    private final String b;

    @NotNull
    private final String c;

    @NotNull
    private final String d;

    @NotNull
    private final String e;

    @Nullable
    private final Long f;

    @NotNull
    private final Uid g;

    @Nullable
    private final String h;
    private final int i;
    private final byte j;

    @NotNull
    private final String k;

    @NotNull
    private final MediaShareDataUtils.ExtendData l;

    /* renamed from: m, reason: collision with root package name */
    private final int f13494m;

    @NotNull
    private final String n;
    private final boolean o;
    private final boolean p;

    @NotNull
    private final String q;

    /* renamed from: r, reason: collision with root package name */
    private final long f13495r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    private final String f13496s;
    private final long t;

    @Nullable
    private final String u;
    private final boolean v;

    @NotNull
    private final String w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final String f13497x;
    private final long y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g6l(long j, @NotNull String videoExportPath, @NotNull String doExportToMoviesDensity, boolean z, @Nullable String str, @NotNull String thumbJpgUrl, @NotNull String thumbWhiteBorderUrl, @NotNull String titleCoverUrl, @NotNull String titleCoverJpgUrl, @NotNull String titleCoverWhiteBorderUrl, @Nullable Long l, @NotNull Uid uid, @Nullable String str2, int i, byte b, @NotNull String text, @NotNull MediaShareDataUtils.ExtendData extendData, int i2, @NotNull String musicName, boolean z2, boolean z3, @NotNull String atInfoStr, long j2, @NotNull String coverText, long j3, long j4, int i3, @Nullable Long l2, @Nullable PublishLinkData publishLinkData, @Nullable b6l b6lVar, int i4, int i5, boolean z4) {
        super(j);
        Intrinsics.checkNotNullParameter(videoExportPath, "videoExportPath");
        Intrinsics.checkNotNullParameter(doExportToMoviesDensity, "doExportToMoviesDensity");
        Intrinsics.checkNotNullParameter(thumbJpgUrl, "thumbJpgUrl");
        Intrinsics.checkNotNullParameter(thumbWhiteBorderUrl, "thumbWhiteBorderUrl");
        Intrinsics.checkNotNullParameter(titleCoverUrl, "titleCoverUrl");
        Intrinsics.checkNotNullParameter(titleCoverJpgUrl, "titleCoverJpgUrl");
        Intrinsics.checkNotNullParameter(titleCoverWhiteBorderUrl, "titleCoverWhiteBorderUrl");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(extendData, "extendData");
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullParameter(atInfoStr, "atInfoStr");
        Intrinsics.checkNotNullParameter(coverText, "coverText");
        this.y = j;
        this.f13497x = videoExportPath;
        this.w = doExportToMoviesDensity;
        this.v = z;
        this.u = str;
        this.a = thumbJpgUrl;
        this.b = thumbWhiteBorderUrl;
        this.c = titleCoverUrl;
        this.d = titleCoverJpgUrl;
        this.e = titleCoverWhiteBorderUrl;
        this.f = l;
        this.g = uid;
        this.h = str2;
        this.i = i;
        this.j = b;
        this.k = text;
        this.l = extendData;
        this.f13494m = i2;
        this.n = musicName;
        this.o = z2;
        this.p = z3;
        this.q = atInfoStr;
        this.f13495r = j2;
        this.f13496s = coverText;
        this.t = j3;
        this.A = j4;
        this.B = i3;
        this.C = l2;
        this.D = publishLinkData;
        this.E = b6lVar;
        this.F = i4;
        this.G = i5;
        this.H = z4;
    }

    @Nullable
    public final Long A() {
        return this.f;
    }

    public final int B() {
        return this.l.mVideoDuration;
    }

    @NotNull
    public final String C() {
        return this.f13497x;
    }

    public final int D() {
        return this.i;
    }

    @Nullable
    public final String E() {
        return this.h;
    }

    public final boolean F() {
        return this.i == 0 && this.j == 9;
    }

    public final boolean G() {
        return this.H;
    }

    public final boolean H() {
        return this.i == 0 && this.j == 10;
    }

    public final boolean I() {
        return this.o;
    }

    public final boolean J() {
        return this.p;
    }

    @NotNull
    public final MediaShareDataUtils.ExtendData a() {
        return this.l;
    }

    public final int b() {
        return this.f13494m;
    }

    @NotNull
    public final String c() {
        return this.n;
    }

    public final int d() {
        return this.F;
    }

    public final boolean e() {
        return this.v;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g6l)) {
            return false;
        }
        g6l g6lVar = (g6l) obj;
        return this.y == g6lVar.y && Intrinsics.areEqual(this.f13497x, g6lVar.f13497x) && Intrinsics.areEqual(this.w, g6lVar.w) && this.v == g6lVar.v && Intrinsics.areEqual(this.u, g6lVar.u) && Intrinsics.areEqual(this.a, g6lVar.a) && Intrinsics.areEqual(this.b, g6lVar.b) && Intrinsics.areEqual(this.c, g6lVar.c) && Intrinsics.areEqual(this.d, g6lVar.d) && Intrinsics.areEqual(this.e, g6lVar.e) && Intrinsics.areEqual(this.f, g6lVar.f) && Intrinsics.areEqual(this.g, g6lVar.g) && Intrinsics.areEqual(this.h, g6lVar.h) && this.i == g6lVar.i && this.j == g6lVar.j && Intrinsics.areEqual(this.k, g6lVar.k) && Intrinsics.areEqual(this.l, g6lVar.l) && this.f13494m == g6lVar.f13494m && Intrinsics.areEqual(this.n, g6lVar.n) && this.o == g6lVar.o && this.p == g6lVar.p && Intrinsics.areEqual(this.q, g6lVar.q) && this.f13495r == g6lVar.f13495r && Intrinsics.areEqual(this.f13496s, g6lVar.f13496s) && this.t == g6lVar.t && this.A == g6lVar.A && this.B == g6lVar.B && Intrinsics.areEqual(this.C, g6lVar.C) && Intrinsics.areEqual(this.D, g6lVar.D) && Intrinsics.areEqual(this.E, g6lVar.E) && this.F == g6lVar.F && this.G == g6lVar.G && this.H == g6lVar.H;
    }

    public final int f() {
        return this.G;
    }

    @Nullable
    public final Long g() {
        return this.C;
    }

    public final int h() {
        return this.B;
    }

    public final int hashCode() {
        long j = this.y;
        int hashCode = ((((((((int) (j ^ (j >>> 32))) * 31) + this.f13497x.hashCode()) * 31) + this.w.hashCode()) * 31) + (this.v ? 1231 : 1237)) * 31;
        String str = this.u;
        int hashCode2 = (((((((((((hashCode + (str == null ? 0 : str.hashCode())) * 31) + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31;
        Long l = this.f;
        int hashCode3 = (((hashCode2 + (l == null ? 0 : l.hashCode())) * 31) + this.g.hashCode()) * 31;
        String str2 = this.h;
        int hashCode4 = (((((((((((((((((((hashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.i) * 31) + this.j) * 31) + this.k.hashCode()) * 31) + this.l.hashCode()) * 31) + this.f13494m) * 31) + this.n.hashCode()) * 31) + (this.o ? 1231 : 1237)) * 31) + (this.p ? 1231 : 1237)) * 31) + this.q.hashCode()) * 31;
        long j2 = this.f13495r;
        int hashCode5 = (((hashCode4 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.f13496s.hashCode()) * 31;
        long j3 = this.t;
        int i = (hashCode5 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.A;
        int i2 = (((i + ((int) (j4 ^ (j4 >>> 32)))) * 31) + this.B) * 31;
        Long l2 = this.C;
        int hashCode6 = (i2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        PublishLinkData publishLinkData = this.D;
        int hashCode7 = (hashCode6 + (publishLinkData == null ? 0 : publishLinkData.hashCode())) * 31;
        b6l b6lVar = this.E;
        return ((((((hashCode7 + (b6lVar != null ? b6lVar.hashCode() : 0)) * 31) + this.F) * 31) + this.G) * 31) + (this.H ? 1231 : 1237);
    }

    @Nullable
    public final PublishLinkData i() {
        return this.D;
    }

    @Nullable
    public final b6l j() {
        return this.E;
    }

    public final byte k() {
        return this.j;
    }

    public final long l() {
        return this.f13495r;
    }

    @NotNull
    public final String m() {
        return this.k;
    }

    @NotNull
    public final String n() {
        return this.a;
    }

    @Nullable
    public final String o() {
        return this.u;
    }

    @NotNull
    public final String p() {
        return this.b;
    }

    @NotNull
    public final String q() {
        return this.d;
    }

    @NotNull
    public final String r() {
        return this.c;
    }

    @NotNull
    public final String s() {
        return this.e;
    }

    @NotNull
    public final Uid t() {
        return this.g;
    }

    @NotNull
    public final String toString() {
        return "PublishParams(exportId=" + this.y + ", videoExportPath=" + this.f13497x + ", doExportToMoviesDensity=" + this.w + ", needTitleCover=" + this.v + ", thumbUrl=" + this.u + ", thumbJpgUrl=" + this.a + ", thumbWhiteBorderUrl=" + this.b + ", titleCoverUrl=" + this.c + ", titleCoverJpgUrl=" + this.d + ", titleCoverWhiteBorderUrl=" + this.e + ", uploadVideoTaskId=" + this.f + ", uid=" + this.g + ", videoUrl=" + this.h + ", videoType=" + this.i + ", recordType=" + ((int) this.j) + ", text=" + this.k + ", extendData=" + this.l + ", musicId=" + this.f13494m + ", musicName=" + this.n + ", isPrivate=" + this.o + ", isSuperFollowPost=" + this.p + ", atInfoStr=" + this.q + ", soundId=" + this.f13495r + ", coverText=" + this.f13496s + ", duetPostId=" + this.t + ", duetPostIdV2=" + this.A + ", privacySwitch=" + this.B + ", preUploadId=" + this.C + ", publishLinkData=" + this.D + ", publishOtherValue=" + this.E + ", musicVolume=" + this.F + ", originalVolume=" + this.G + ", isEffectOnePublish=" + this.H + ")";
    }

    public final long u() {
        return this.A;
    }

    public final long v() {
        return this.t;
    }

    @NotNull
    public final String w() {
        return this.w;
    }

    @NotNull
    public final String x() {
        return this.f13496s;
    }

    @NotNull
    public final String y() {
        return this.q;
    }

    @Override // video.like.sg1
    public final long z() {
        return this.y;
    }
}

~~~

### additional: video/like/udn.java
~~~java
package video.like;

import android.net.Uri;

/* loaded from: classes6.dex */
public final class udn {
    public Uri a;
    public String u;
    public String v;
    public String w;

    /* renamed from: x, reason: collision with root package name */
    public String f19519x;
    public String y;
    public String z;

    public udn(String str, String str2, String str3, String str4, String str5, String str6) {
        this.z = str;
        this.y = str2;
        this.f19519x = str3;
        this.w = str4;
        this.v = str5;
        this.u = str6;
    }

    public final String toString() {
        return "ShareContent{shareUrl='" + this.z + "', shareContent='" + this.y + "', shareSubContent='" + this.f19519x + "', msgText='" + this.w + "', coverUrl='" + this.v + "', videoUrl='" + this.u + "', localVideoUri=" + this.a + '}';
    }
}

~~~

### additional: video/like/ger.java
~~~java
package video.like;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.FragmentActivity;
import com.appsflyer.AppsFlyerLib;
import com.facebook.internal.CallbackManagerImpl;
import com.ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.startup.MainActivity;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import j$.util.Objects;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import sg.bigo.arch.mvvm.LifeCycleExtKt;
import sg.bigo.core.eventbus.LocalBus;
import sg.bigo.core.eventbus.y;
import sg.bigo.like.produce.api.videogif.VideoGifBean;
import sg.bigo.live.bigostat.info.imchat.BigoProfileUse;
import sg.bigo.live.bigostat.info.shortvideo.BigoVideoDetail;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;
import sg.bigo.live.bigostat.info.stat.atlas.SDKAtlasPlayerStat;
import sg.bigo.live.bigostat.info.stat.atlas.SDKAtlasPlayerStatHelper;
import sg.bigo.live.community.mediashare.VideoPrivacySettingsActivity;
import sg.bigo.live.community.mediashare.detail.component.share.panel.ShareComponent;
import sg.bigo.live.community.mediashare.detail.longpress.LongPressPanelView;
import sg.bigo.live.community.mediashare.detail.report.UserReportWebActivity;
import sg.bigo.live.community.mediashare.detail.share.ShareFriendsBiz;
import sg.bigo.live.community.mediashare.detail.viewmodel.VideoDetailViewModelImpl;
import sg.bigo.live.community.mediashare.detail.viewmodel.n;
import sg.bigo.live.community.mediashare.detail.viewmodel.u;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.config.ABSettingsDelegate;
import sg.bigo.live.config.CloudSettingsDelegate;
import sg.bigo.live.configdata.WallpaperAbConfig;
import sg.bigo.live.model.live.forevergame.favorites.FavoriteRoomRepo;
import sg.bigo.live.recommend.post.RecommendToFriendsManager;
import sg.bigo.live.recommend.post.RecommendToFriendsManagerKt;
import sg.bigo.live.setting.resolution.FromPage;
import sg.bigo.live.setting.settings.PreferenceSwitchListActivity;
import sg.bigo.live.share.ChooseContactFragment;
import sg.bigo.live.share.FaceBookShare;
import sg.bigo.live.share.d;
import sg.bigo.live.share.presenter.video.IVideoSharePresenterImpl;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.user.profile.ProfileConfigHelperKt;
import sg.bigo.live.utils.CommonSettingConsumerKt;
import sg.bigo.live.utils.VisitorOperationCache;
import sg.bigo.live.web.WebPageActivity;
import sg.bigo.live.web.p;
import sg.bigo.sdk.message.datatype.BigoMessage;
import video.like.e4l;
import video.like.vuf;

/* loaded from: classes7.dex */
public final class ger implements d.v {
    private static long I;
    private final y.z A;
    private xba B;
    private LongPressPanelView C;
    private byte D;
    private l85 E;
    private DialogInterface.OnDismissListener F;
    private DialogInterface.OnShowListener G;
    private boolean H;
    private String b;
    private View.OnClickListener f;
    private sg.bigo.live.community.mediashare.detail.component.share.list.z g;
    private y0r h;
    private yuf i;
    private boolean j;

    @NonNull
    protected ama k;
    private ShareComponent.z l;

    /* renamed from: m, reason: collision with root package name */
    ShareComponent.y f13587m;
    private nen n;
    private bxd o;
    private IVideoSharePresenterImpl p;
    private rs3 q;

    /* renamed from: r, reason: collision with root package name */
    private long f13588r;
    private sg.bigo.live.share.d u;
    private long v;
    private int w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f13590x;
    private boolean y;
    private CompatBaseActivity z;
    private Uid a = Uid.invalidUid();
    private boolean c = false;
    private boolean d = false;
    private boolean e = true;

    /* renamed from: s, reason: collision with root package name */
    private byte f13589s = 2;
    private ConcurrentHashMap t = new ConcurrentHashMap();

    final class v extends VisitorOperationCache.x {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f13591x;
        final /* synthetic */ long y;

        v(long j, int i) {
            this.y = j;
            this.f13591x = i;
        }

        @Override // sg.bigo.live.utils.VisitorOperationCache.x
        public final void x() {
            Boolean bool = Boolean.FALSE;
            ger.this.O(this.y, this.f13591x, "", bool, "");
        }
    }

    final class w extends VisitorOperationCache.x {
        final /* synthetic */ BigoVideoDetail w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f13592x;
        final /* synthetic */ long y;

        w(long j, int i, BigoVideoDetail bigoVideoDetail) {
            this.y = j;
            this.f13592x = i;
            this.w = bigoVideoDetail;
        }

        @Override // sg.bigo.live.utils.VisitorOperationCache.x
        public final void x() {
            BigoVideoDetail bigoVideoDetail = this.w;
            String str = bigoVideoDetail.boostDispatchId;
            Boolean valueOf = Boolean.valueOf(bigoVideoDetail.isPosterLiving());
            String str2 = bigoVideoDetail.boostOrderId;
            ger.this.O(this.y, this.f13592x, str, valueOf, str2);
        }
    }

    final class x implements DialogInterface.OnShowListener {
        x() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            ger gerVar = ger.this;
            if (gerVar.G != null) {
                gerVar.G.onShow(dialogInterface);
            }
        }
    }

    final class y implements DialogInterface.OnDismissListener {
        y() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            ger gerVar = ger.this;
            gerVar.P();
            gerVar.u.X();
            if (gerVar.F != null) {
                gerVar.F.onDismiss(dialogInterface);
            }
        }
    }

    final class z implements y.z {
        z() {
        }

        @Override // sg.bigo.core.eventbus.y.z
        public final void onBusEvent(String str, @Nullable Bundle bundle) {
            ger gerVar;
            BigoMessage bigoMessage;
            byte b;
            long j;
            final int i;
            BigoVideoDetail x2;
            int i2;
            long j2;
            str.getClass();
            gerVar = ger.this;
            switch (str) {
                case "video.like.action.ACTION_IM_SEND_ACK":
                    if (bundle != null && (bigoMessage = (BigoMessage) bundle.getParcelable("key_message")) != null) {
                        boolean z = bundle.getBoolean("key_is_batch_send_type", false);
                        if (z) {
                            if (gerVar.t.size() > 10) {
                                Iterator it = gerVar.t.entrySet().iterator();
                                while (it.hasNext()) {
                                    Long l = (Long) ((Map.Entry) it.next()).getValue();
                                    if (l != null && System.currentTimeMillis() - l.longValue() > TimeUnit.SECONDS.toMillis(2L)) {
                                        it.remove();
                                    }
                                }
                            }
                            Long l2 = (Long) gerVar.t.get(Long.valueOf(bigoMessage.chatId));
                            if (l2 != null && System.currentTimeMillis() - l2.longValue() < TimeUnit.SECONDS.toMillis(2L)) {
                            }
                        } else if (System.currentTimeMillis() - gerVar.f13588r <= TimeUnit.SECONDS.toMillis(2L)) {
                        }
                        byte b2 = bigoMessage.msgType;
                        if ((b2 == 31 || b2 == 42 || b2 == 85 || b2 == 92 || b2 == 93) && (b = bigoMessage.status) != 1 && b != 2) {
                            byte b3 = lnq.w(bigoMessage.chatType) ? (byte) 61 : (byte) 38;
                            BigoVideoDetail bigoVideoDetail = new BigoVideoDetail();
                            gwq W = gerVar.W();
                            bigoVideoDetail.source = (byte) 3;
                            bigoVideoDetail.share_source = b3;
                            bigoVideoDetail.videoShareSource = gerVar.f13589s;
                            ShareFriendsBiz.f7508x.getClass();
                            bigoVideoDetail.shareImSource = ShareFriendsBiz.z.z().d();
                            bigoVideoDetail.post_id = W == null ? 0L : W.getPostId();
                            bigoVideoDetail.post_uid = W == null ? Uid.invalidUid() : W.x();
                            bigoVideoDetail.toUid = bigoMessage.chatId;
                            bigoVideoDetail.fromList = W == null ? (byte) 0 : (byte) W.V();
                            byte b4 = bigoMessage.status;
                            if (b4 == 3) {
                                bigoVideoDetail.action = (byte) 5;
                            } else {
                                bigoVideoDetail.action = (byte) 6;
                                bigoVideoDetail.fail_result = b4;
                            }
                            if (z) {
                                gerVar.t.put(Long.valueOf(bigoMessage.chatId), Long.valueOf(System.currentTimeMillis()));
                            } else {
                                gerVar.f13588r = System.currentTimeMillis();
                            }
                            if (W != null) {
                                if (W.k()) {
                                    bigoVideoDetail.isTextVideo = 1;
                                } else if (W.isAtlas()) {
                                    bigoVideoDetail.isTextVideo = 0;
                                } else {
                                    bigoVideoDetail.isTextVideo = 2;
                                }
                            }
                            lv.z(bigoVideoDetail, BigoVideoDetail.EVENT_ID);
                            break;
                        }
                    }
                    break;
                case "video.like.action.ACTION_IN_SAVE_ATLAS_SUCCESS":
                case "video.like.action.ACTION_IN_SAVE_VIDEO_SUCCESS":
                    hrp.u("ShareLog_VideoSharePresenter", "save video/atlas success.");
                    if (!k66.z(gerVar.p)) {
                        final gwq W2 = gerVar.W();
                        if (W2 != null) {
                            if (bundle != null) {
                                j = bundle.getLong("key_video_id");
                                i = (j == 0 || j == W2.getPostId()) ? bundle.getInt("key_video_uid") : 0;
                            } else {
                                j = 0;
                            }
                            gerVar.c0(VPSDKCommon.VIDEO_FILTER_MOVENSHAKE, i, j);
                            if (!str.equals("video.like.action.ACTION_IN_SAVE_VIDEO_SUCCESS")) {
                                ger.F(gerVar, W2, j, i);
                                break;
                            } else {
                                gerVar.l.n(W2.getPostId());
                                final long j3 = j;
                                Function0<Unit> doShowSuccessSaveDialog = new Function0() { // from class: video.like.ydr
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        ger.F(ger.this, W2, j3, i);
                                        return Unit.z;
                                    }
                                };
                                Intrinsics.checkNotNullParameter(doShowSuccessSaveDialog, "doShowSuccessSaveDialog");
                                z9a z9aVar = (z9a) gw1.y(z9a.class);
                                if (z9aVar != null) {
                                    z9aVar.c(doShowSuccessSaveDialog);
                                    break;
                                }
                            }
                        }
                    } else {
                        gwq W3 = gerVar.W();
                        if (W3 != null && str.equals("video.like.action.ACTION_IN_SAVE_VIDEO_SUCCESS")) {
                            gerVar.l.n(W3.getPostId());
                            break;
                        }
                    }
                    break;
                case "video.like.action.ACTION_INTENT_SHARE_RESULT":
                    Context context = gerVar.q.getContext();
                    int hashCode = context == null ? 0 : context.hashCode();
                    if (bundle != null && bundle.getInt("key_page_hashcode", 0) == hashCode && !Objects.equals(bundle.getString("key_pkg"), "package_copylinke") && (x2 = l85.x(gerVar.z)) != null) {
                        x2.share_source = gerVar.n == null ? (byte) 0 : sg.bigo.live.share.j0.m(gerVar.n.x());
                        int i3 = bundle.getInt("key_result", 0);
                        if (i3 == 0) {
                            x2.action = (byte) 6;
                        } else if (i3 == 1) {
                            x2.action = (byte) 5;
                        }
                        lv.z(x2, BigoVideoDetail.EVENT_ID);
                        break;
                    }
                    break;
                case "video.like.action.NOTIFY_SET_WALLPAPER_VIDEO_SUCCESS":
                    gwq W4 = gerVar.W();
                    if (W4 != null) {
                        if (bundle != null) {
                            long j4 = bundle.getLong("key_video_id");
                            i2 = bundle.getInt("key_video_uid");
                            j2 = (j4 == 0 || j4 == W4.getPostId()) ? j4 : 0L;
                        } else {
                            i2 = 0;
                        }
                        gerVar.l.n(W4.getPostId());
                        if (!W4.J1() && !W4.isSuperFollowPost() && !W4.V1() && !W4.G1() && ((gerVar.u == null || gerVar.u.H() != 12) && !W4.isAtlas() && !W4.isAnonymityPublish())) {
                            ger.this.o0(false, true, W4.G1(), 13, 0, true, 0L, W4.X1(), null);
                            gerVar.d0((byte) 31, (byte) 20, j2, i2);
                            break;
                        } else {
                            pkp.w(c8m.d(C2433R.string.fda), 0);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    public ger(CompatBaseActivity compatBaseActivity, ama amaVar, ShareComponent.z zVar, ShareComponent.y yVar, @Nullable y0r y0rVar, bxd bxdVar) {
        z zVar2 = new z();
        this.A = zVar2;
        this.H = false;
        this.z = compatBaseActivity;
        this.k = amaVar;
        this.l = zVar;
        this.f13587m = yVar;
        this.h = y0rVar;
        this.o = bxdVar;
        IVideoSharePresenterImpl iVideoSharePresenterImpl = new IVideoSharePresenterImpl(new ier(this));
        this.p = iVideoSharePresenterImpl;
        iVideoSharePresenterImpl.k9(this.q);
        ((LocalBus) sg.bigo.core.eventbus.z.y()).x(zVar2, "video.like.action.ACTION_INTENT_SHARE_RESULT", "video.like.action.ACTION_IN_SAVE_VIDEO_SUCCESS", "video.like.action.ACTION_IN_SAVE_ATLAS_SUCCESS", "video.like.action.NOTIFY_SET_WALLPAPER_VIDEO_SUCCESS", "video.like.action.ACTION_IM_SEND_ACK");
    }

    static void F(ger gerVar, gwq gwqVar, long j, int i) {
        gerVar.getClass();
        if (gwqVar.J1() || gwqVar.isSuperFollowPost() || gwqVar.V1() || gwqVar.G1()) {
            return;
        }
        sg.bigo.live.share.d dVar = gerVar.u;
        if ((dVar == null || dVar.H() != 12) && !gwqVar.isAnonymityPublish()) {
            gerVar.o0(false, true, gwqVar.G1(), 9, 0, true, 0L, gwqVar.X1(), null);
            gerVar.d0((byte) 32, (byte) 21, j, i);
        }
    }

    private static void H(ArrayList arrayList) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            nen nenVar = (nen) it.next();
            if (nenVar.z() != 14 && nenVar.z() != 31 && nenVar.x() != 1002 && nenVar.x() != 1108 && nenVar.x() != 1109 && nenVar.x() != 1111 && nenVar.x() != 1006 && nenVar.x() != 1112 && nenVar.x() != 1003 && nenVar.x() != 1000 && nenVar.x() != 169 && nenVar.x() != 1001 && nenVar.z() != 118 && nenVar.z() != 130 && nenVar.x() != 1009 && nenVar.z() != 126) {
                it.remove();
            }
        }
    }

    private static void I(ArrayList arrayList, boolean z2) {
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            nen nenVar = (nen) it.next();
            if (z2) {
                if (nenVar.z() != 14 && nenVar.x() != 1009 && nenVar.x() != 1002) {
                    it.remove();
                }
            } else if (nenVar.x() != 1003 && nenVar.z() != 14) {
                it.remove();
            }
        }
    }

    private static void J(gwq gwqVar, ArrayList arrayList) {
        if (uh.a(gwqVar)) {
            arrayList.add(new nen(!uh.g() ? C2433R.drawable.ic_share_pip_on : C2433R.drawable.ic_share_pip_off, c8m.d(C2433R.string.ek2), 183, uh.g() ? 1065 : 1066));
        }
        if (uh.u(gwqVar)) {
            arrayList.add(new nen(!uh.e() ? C2433R.drawable.ic_share_bg_audio_on : C2433R.drawable.ic_share_bg_audio_off, c8m.d(C2433R.string.ejv), 184, uh.e() ? 1067 : 1068));
        }
    }

    private void K(ArrayList arrayList, boolean z2) {
        boolean setWallpaperEnable;
        boolean z3 = false;
        if (CloudSettingsDelegate.INSTANCE.getWallpaperExamineSwitch() && vxc.c()) {
            setWallpaperEnable = true;
        } else {
            pyr.z().d("TAG", "");
            WallpaperAbConfig wallpaperSwitch = ABSettingsDelegate.INSTANCE.getWallpaperSwitch();
            setWallpaperEnable = wallpaperSwitch != null ? wallpaperSwitch.getSetWallpaperEnable() : false;
        }
        if (setWallpaperEnable) {
            if (!vxc.c() || (!ABSettingsDelegate.INSTANCE.isPhoneCannotSetWallpaper() && z2 && vxc.b(this.p.getVideoDuration()))) {
                z3 = true;
            }
            if (z3) {
                arrayList.add(new nen(C2433R.drawable.btn_share_wallpaper, c8m.d(C2433R.string.fd6), 170, 1062));
            } else {
                arrayList.add(new nen(C2433R.drawable.btn_share_wallpaper_gray, c8m.d(C2433R.string.fd6), 170, 1063));
            }
        }
    }

    private byte L() {
        if (this.y) {
            return (byte) 1;
        }
        sg.bigo.live.share.d dVar = this.u;
        if (dVar == null || dVar.H() != 9) {
            sg.bigo.live.share.d dVar2 = this.u;
            return (dVar2 == null || dVar2.H() != 13) ? (byte) 2 : (byte) 5;
        }
        if (!this.c) {
            return (byte) 4;
        }
        this.c = false;
        return (byte) 3;
    }

    private int M() {
        return yek.y(R());
    }

    private static ff1 N(int i, gwq gwqVar) {
        if (gwqVar == null || !gwqVar.isAtlas()) {
            return azq.o(i);
        }
        bt0 bt0Var = bt0.v;
        bt0Var.m(i);
        return bt0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O(long j, int i, String str, Boolean bool, String str2) {
        CompatBaseActivity compatBaseActivity;
        String v2 = sg.bigo.live.pref.z.x().I3.v();
        if (TextUtils.isEmpty(v2) || j == 0 || (compatBaseActivity = this.z) == null) {
            return;
        }
        sg.bigo.live.pref.z.x().H3.v();
        p.z zVar = new p.z();
        zVar.d(v2 + j);
        zVar.e(true);
        WebPageActivity.tk(compatBaseActivity, zVar.z());
        sg.bigo.live.pref.z.x().L3.a(true);
        m32 z2 = m32.z();
        boolean booleanValue = bool.booleanValue();
        z2.getClass();
        m32.x(1, 1, j, i, str, booleanValue, str2);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01e9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private ArrayList Q(int i, long j, boolean z2, boolean z3) {
        boolean z4;
        ArrayList arrayList = new ArrayList();
        gwq W = W();
        if (W == null) {
            return arrayList;
        }
        boolean isMyself = W.x().isMyself();
        boolean G1 = W.G1();
        byte i2 = W.i();
        int i3 = o7j.o;
        boolean z5 = i2 == 4;
        boolean X = W.X();
        boolean isSuperFollowPost = W.isSuperFollowPost();
        boolean V1 = W.V1();
        boolean isAnonymityPublish = W.isAnonymityPublish();
        boolean M1 = W.M1();
        W.C1();
        VideoPost y2 = W.y();
        if (y2 != null && ABSettingsConsumer.J2()) {
            RecommendToFriendsManager.z.getClass();
            if (RecommendToFriendsManager.z.z(y2)) {
                boolean z0 = y2.z0();
                int i4 = z0 ? C2433R.drawable.ic_share_unrecommend_to_friend : C2433R.drawable.ic_share_recommend_to_friend;
                int i5 = z0 ? C2433R.string.dqf : C2433R.string.dqc;
                int i6 = z0 ? 182 : 181;
                String d = c8m.d(i5);
                z4 = X;
                arrayList.add(new nen(i4, d, i6, 130));
                if (z3) {
                    arrayList.add(new nen(C2433R.drawable.selector_share_not_interest, c8m.d(C2433R.string.fa4), 1006, 106));
                }
                if (z2 && !isMyself && !vg.z(W.x().longValue())) {
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_disturbing, c8m.d(C2433R.string.f_1), 1000, 1110));
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_report, c8m.d(C2433R.string.aq3), 1003, 103));
                }
                if (!W.X1()) {
                    if (isMyself) {
                        if (CommonSettingConsumerKt.z()) {
                            arrayList.add(new nen(M1 ? C2433R.drawable.icon_share_favorite_video : C2433R.drawable.icon_share_favorite_video_nor, c8m.d(C2433R.string.ae3), M1 ? 176 : 175, 126));
                        }
                        arrayList.add(new nen(C2433R.drawable.btn_share_save, c8m.d(C2433R.string.dlm), 171, 1064));
                        J(W, arrayList);
                        K(arrayList, true);
                    } else {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save_gray, c8m.d(C2433R.string.dlm), 164, 31));
                        J(W, arrayList);
                        K(arrayList, false);
                    }
                    if (isMyself && ABSettingsConsumer.A()) {
                        if (W.L() > System.currentTimeMillis() - 2592000000L) {
                            arrayList.add(new nen(C2433R.drawable.btn_share_more_reedit, c8m.d(C2433R.string.ene), 1108, 128));
                        } else {
                            arrayList.add(new nen(C2433R.drawable.icon_share_un_reedit, c8m.d(C2433R.string.ene), 1109, 128));
                        }
                    }
                    if (isMyself) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_more_delete, c8m.d(C2433R.string.f8c), 1002, 102));
                    }
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_resolution, c8m.d(C2433R.string.dkg), 1104, 119));
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_permission, c8m.d(C2433R.string.faw), 1009, 105));
                    if (W.isAtlas()) {
                        H(arrayList);
                    }
                    if (ProfileConfigHelperKt.b()) {
                        I(arrayList, isMyself);
                    }
                    return arrayList;
                }
                if (!isMyself && !G1 && CommonSettingConsumerKt.z()) {
                    arrayList.add(new nen(M1 ? C2433R.drawable.icon_share_favorite_video : C2433R.drawable.icon_share_favorite_video_nor, c8m.d(C2433R.string.ae3), M1 ? 176 : 175, 126));
                }
                if (isMyself && !isAnonymityPublish) {
                    if (W.N1()) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save, c8m.d(C2433R.string.dlm), 177, 1770));
                    } else {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save, c8m.d(C2433R.string.dlm), 136, 14));
                    }
                    J(W, arrayList);
                    K(arrayList, true);
                } else if (!isSuperFollowPost && !V1 && !isAnonymityPublish) {
                    if (!fpn.D(W.g0())) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save_gray, c8m.d(C2433R.string.dlm), 163, 31));
                        J(W, arrayList);
                        K(arrayList, false);
                    } else if (!this.e) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save_gray, c8m.d(C2433R.string.dlm), 161, 31));
                        J(W, arrayList);
                        K(arrayList, false);
                    } else if (z5) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save_gray, c8m.d(C2433R.string.dlm), 162, 31));
                        J(W, arrayList);
                        K(arrayList, false);
                    } else {
                        arrayList.add(new nen(C2433R.drawable.btn_share_save, c8m.d(C2433R.string.dlm), 136, 14));
                        J(W, arrayList);
                        K(arrayList, true);
                    }
                }
                if (h6k.z() && !G1 && !isSuperFollowPost && !V1 && !isAnonymityPublish) {
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_boost, c8m.d(C2433R.string.dq0), 160, 114));
                }
                if (!isSuperFollowPost && !V1 && i == 1 && !isAnonymityPublish) {
                    arrayList.add(new nen(C2433R.drawable.icon_sharing_rewared, c8m.d(C2433R.string.fbl), 1101, 117, j));
                } else if (!isSuperFollowPost && !V1 && i == 2 && !isAnonymityPublish) {
                    arrayList.add(new nen(C2433R.drawable.icon_sharing_gift, c8m.d(C2433R.string.fbk), 1105, 121, j));
                }
                if (z5 && isMyself && !G1) {
                    arrayList.add(new nen(C2433R.drawable.icon_top_video, z4 ? c8m.d(C2433R.string.dcf) : c8m.d(C2433R.string.dce), z4 ? 1103 : 1102, 118));
                }
                if (!isSuperFollowPost && !V1 && !z5 && z2 && isMyself && G1 && !sg.bigo.live.storage.x.a() && !isAnonymityPublish) {
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_set_public, c8m.d(C2433R.string.f8f), 1001, 101));
                }
                boolean U = y0d.U();
                if (isMyself && CommonSettingConsumerKt.z()) {
                    arrayList.add(new nen(M1 ? C2433R.drawable.icon_share_favorite_video : C2433R.drawable.icon_share_favorite_video_nor, c8m.d(C2433R.string.ae3), M1 ? 176 : 175, 126));
                }
                if (!z5 && isMyself && !G1) {
                    arrayList.add(new nen(C2433R.drawable.icon_top_video, z4 ? c8m.d(C2433R.string.dcf) : c8m.d(C2433R.string.dce), z4 ? 1103 : 1102, 118));
                }
                if (!isSuperFollowPost && !V1 && !U) {
                    long postId = W.getPostId();
                    if (postId != 0) {
                        vuf.z v2 = vuf.w().v(postId);
                        if (v2 == null || !v2.c()) {
                            this.u.s0(-1);
                        } else {
                            arrayList.add(new nen(C2433R.drawable.btn_share_more_effect, c8m.d(C2433R.string.f9h), 1007, 107, ""));
                            this.u.s0(1007);
                        }
                    }
                    if (!z5) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_gif, c8m.d(C2433R.string.dq2), 151, 108));
                    }
                }
                if (ABSettingsConsumer.y3()) {
                    if (!z5) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_more_resolution, c8m.d(C2433R.string.dkg), 1104, 119));
                    }
                    if (!isSuperFollowPost && !V1 && !U && !isAnonymityPublish && !z5 && fpn.E(W.g0())) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_more_duet, c8m.d(C2433R.string.a6c), 1005, 105));
                    }
                } else {
                    if (!isSuperFollowPost && !V1 && !U && !isAnonymityPublish && !z5 && fpn.E(W.g0())) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_more_duet, c8m.d(C2433R.string.a6c), 1005, 105));
                    }
                    if (!z5) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_more_resolution, c8m.d(C2433R.string.dkg), 1104, 119));
                    }
                }
                if (z2 && isMyself && ABSettingsConsumer.A()) {
                    if (W.L() > System.currentTimeMillis() - 2592000000L) {
                        arrayList.add(new nen(C2433R.drawable.btn_share_more_reedit, c8m.d(C2433R.string.ene), 1108, 128));
                    } else {
                        arrayList.add(new nen(C2433R.drawable.icon_share_un_reedit, c8m.d(C2433R.string.ene), 1109, 128));
                    }
                }
                if (!z5 && isMyself && !G1 && ProfileConfigHelperKt.b()) {
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_permission, c8m.d(C2433R.string.faw), 1009, 105));
                }
                if (z2 && isMyself) {
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_delete, c8m.d(C2433R.string.f8c), 1002, 102));
                }
                if (!z5 && isMyself && !G1 && !ProfileConfigHelperKt.b()) {
                    arrayList.add(new nen(C2433R.drawable.btn_share_more_permission, c8m.d(C2433R.string.faw), 1009, 105));
                }
                if (W.isAtlas()) {
                    H(arrayList);
                }
                if (ProfileConfigHelperKt.b()) {
                    I(arrayList, isMyself);
                }
                return arrayList;
            }
        }
        z4 = X;
        if (z3) {
        }
        if (z2) {
            arrayList.add(new nen(C2433R.drawable.btn_share_more_disturbing, c8m.d(C2433R.string.f_1), 1000, 1110));
            arrayList.add(new nen(C2433R.drawable.btn_share_more_report, c8m.d(C2433R.string.aq3), 1003, 103));
        }
        if (!W.X1()) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean R() {
        gwq W = W();
        return W != null && W.isAtlas();
    }

    private void U(int i, Byte b) {
        y0r y0rVar = this.h;
        if (y0rVar != null) {
            y0rVar.i(i, b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public gwq W() {
        sg.bigo.live.community.mediashare.detail.component.share.panel.z zVar = (sg.bigo.live.community.mediashare.detail.component.share.panel.z) this.k.z(sg.bigo.live.community.mediashare.detail.component.share.panel.z.class);
        if (zVar == null) {
            return null;
        }
        return zVar.r();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public BigoVideoDetail a0(Intent intent, byte b) {
        BigoVideoDetail x2 = l85.x(this.z);
        if (x2 != null) {
            int intExtra = intent != null ? intent.getIntExtra("extra_account_type", 0) : 0;
            x2.action = b;
            if (intExtra == 1) {
                x2.share_source = (byte) 3;
            } else if (intExtra == 2) {
                x2.share_source = (byte) 4;
            } else if (intExtra == 32) {
                x2.share_source = (byte) 2;
            }
        }
        return x2;
    }

    private void b0(int i, int i2, long j, boolean z2) {
        byte b = 1;
        if (i != 1) {
            b = 3;
            if (i != 3) {
                b = 0;
            } else {
                ff1 N = N(z2 ? VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_MEDIACODEC : 259, W());
                N.l(Integer.valueOf(i2), "fromlist");
                N.l(Integer.valueOf(r0r.e().u()), BigoVideoTopicAction.KEY_ENTRANCE);
                N.l(Byte.valueOf(r0r.e().a()), "first_entrance");
                N.l(Long.valueOf(j), "postid");
                N.f();
            }
        } else {
            ff1 N2 = N(z2 ? 254 : 253, W());
            N2.l(Integer.valueOf(i2), "fromlist");
            N2.l(Integer.valueOf(r0r.e().u()), BigoVideoTopicAction.KEY_ENTRANCE);
            N2.l(Byte.valueOf(r0r.e().a()), "first_entrance");
            N2.l(Long.valueOf(j), "postid");
            N2.f();
        }
        sg.bigo.live.bigostat.info.stat.w u = sg.bigo.live.bigostat.info.stat.u.w().u(yek.y(R()));
        if (u == null) {
            return;
        }
        u.f3 = b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(int i, int i2, long j) {
        if (W() == null) {
            this.z.ef();
            return;
        }
        if (this.E == null) {
            this.E = new l85();
        }
        gwq W = W();
        if (j == 0) {
            if (W == null) {
                return;
            }
            j = W.getPostId();
            i2 = W.x().uintValue();
        }
        int i3 = i2;
        long j2 = j;
        if (sg.bigo.live.share.l.a(i)) {
            return;
        }
        if (136 == i || 148 == i) {
            AppsFlyerLib.getInstance();
            gn0.w();
            nr4.z(ix7.y(), "save_video");
        } else {
            AppsFlyerLib.getInstance();
            gn0.w();
            nr4.z(ix7.y(), "share_video");
        }
        l85 l85Var = this.E;
        sg.bigo.live.storage.x.z();
        l85Var.b(i, j2, i3, new aer(this, i, W));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(byte b, byte b2, long j, int i) {
        BigoVideoDetail bigoVideoDetail = new BigoVideoDetail();
        bigoVideoDetail.action = b;
        bigoVideoDetail.source = b2;
        bigoVideoDetail.post_id = j;
        bigoVideoDetail.post_uid = Uid.from(i);
        bigoVideoDetail.videoShareSource = this.f13589s;
        lv.z(bigoVideoDetail, BigoVideoDetail.EVENT_ID);
    }

    private void n0(int i, int i2, String str, byte b) {
        gwq W;
        CompatBaseActivity compatBaseActivity = this.z;
        if (compatBaseActivity == null || compatBaseActivity.m1() || (W = W()) == null || W.w() == null) {
            return;
        }
        if (b == 1) {
            W.w().z(24, i, i2, str, this);
        } else if (b == 3) {
            W.w().z(VPSDKCommon.KEY_VPSDK_ANDROID_CONTROL_CONFIG, i, i2, str, this);
        } else {
            W.w().z(25, i, i2, str, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void x(ger gerVar, VideoPost videoPost, boolean z2, long j, Boolean bool) {
        azq azqVar;
        if (videoPost != null) {
            gerVar.getClass();
            videoPost.N0(bool);
            if (!z2) {
                r0r.e().p(j, videoPost.f0(), videoPost.s0());
            }
            int i = z2 ? 342 : 341;
            sg.bigo.live.bigostat.info.stat.w u = sg.bigo.live.bigostat.info.stat.u.w().u(gerVar.M());
            if (u == null) {
                azqVar = null;
            } else if (videoPost.f0()) {
                bt0 bt0Var = bt0.v;
                bt0Var.m(i);
                bt0Var.l(Long.valueOf(u.J), "postid");
                bt0Var.l(Byte.valueOf(u.X0), "fromlist");
                bt0Var.l(Integer.valueOf(u.k1), BigoVideoTopicAction.KEY_ENTRANCE);
                bt0Var.l(Byte.valueOf(u.F()), "first_entrance");
                azqVar = bt0Var;
            } else {
                azqVar = azq.o(i);
                azqVar.l(Byte.valueOf(u.X0), "fromlist");
                azqVar.l(Byte.valueOf(u.F()), "first_entrance");
                azqVar.l(Integer.valueOf(u.k1), BigoVideoTopicAction.KEY_ENTRANCE);
                azqVar.l(Long.valueOf(u.J), "postid");
            }
            if (azqVar != null) {
                azqVar.l(1, "recommend_souce");
                azqVar.f();
            }
            byte b = z2 ? (byte) 39 : (byte) 38;
            byte b2 = gerVar.D;
            int uintValue = videoPost.y.uintValue();
            BigoVideoDetail bigoVideoDetail = new BigoVideoDetail();
            bigoVideoDetail.action = b;
            bigoVideoDetail.source = (byte) 3;
            bigoVideoDetail.share_source = b2;
            bigoVideoDetail.post_id = j;
            bigoVideoDetail.post_uid = Uid.from(uintValue);
            bigoVideoDetail.videoShareSource = gerVar.f13589s;
            lv.z(bigoVideoDetail, BigoVideoDetail.EVENT_ID);
        }
        sg.bigo.live.share.d dVar = gerVar.u;
        if (dVar != null) {
            dVar.dismiss();
        }
    }

    public static /* synthetic */ void z(ger gerVar) {
        gerVar.u.c0(true);
        gerVar.u.U();
    }

    public final void G() {
        yuf yufVar = this.i;
        if (yufVar != null) {
            yufVar.r();
        }
        ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this.A);
    }

    public final void P() {
        sg.bigo.live.share.d dVar = this.u;
        if (dVar == null) {
            return;
        }
        dVar.M();
    }

    public final boolean S() {
        return this.y;
    }

    public final boolean T() {
        sg.bigo.live.share.d dVar = this.u;
        return dVar != null && dVar.isShowing();
    }

    public final void V(int i, long j, boolean z2, boolean z3) {
        sg.bigo.live.share.d dVar = this.u;
        if (dVar != null) {
            this.y = true;
            this.f13590x = z2;
            this.w = i;
            this.v = j;
            dVar.p0(Q(i, j, true, z2));
        }
    }

    public final void X(int i, int i2, Intent intent) {
        gwq W;
        BigoVideoDetail a0;
        CompatBaseActivity compatBaseActivity = this.z;
        if (i == 1001) {
            if (i2 == -1) {
                if (intent == null) {
                    pkp.w(compatBaseActivity.getText(C2433R.string.ek4), 0);
                } else {
                    sg.bigo.live.share.o0.u(this.q, intent, new ber(this, intent));
                }
            } else if (i2 == 0 && (a0 = a0(intent, (byte) 6)) != null) {
                a0.fail_result = (byte) 4;
                lv.z(a0, BigoVideoDetail.EVENT_ID);
            }
        } else if (i == 20000 && i2 == -1 && intent != null && (W = W()) != null) {
            int intExtra = intent.getIntExtra("key_privacy_switch", 983055);
            long longExtra = intent.getLongExtra("key_video_postid", 0L);
            W.E1(intExtra, longExtra);
            Bundle bundle = new Bundle();
            bundle.putLong("key_init_post_id", longExtra);
            bundle.putInt("key_privacy_switch", intExtra);
            ((LocalBus) sg.bigo.core.eventbus.z.y()).w(bundle, "follow_and_ring_update");
        }
        if (FaceBookShare.w(compatBaseActivity) != null) {
            ((CallbackManagerImpl) FaceBookShare.w(compatBaseActivity)).onActivityResult(i, i2, intent);
        }
        if (sg.bigo.live.share.k0.y() != null) {
            sg.bigo.live.share.k0.y().y(i, i2, intent);
        }
    }

    public final boolean Y() {
        LongPressPanelView longPressPanelView = this.C;
        if (longPressPanelView != null && longPressPanelView.k()) {
            this.C.h();
            this.C = null;
            return true;
        }
        xba xbaVar = this.B;
        if (xbaVar == null || !xbaVar.u()) {
            return false;
        }
        this.B.z();
        this.B = null;
        return true;
    }

    public final void Z(int i) {
        IVideoSharePresenterImpl iVideoSharePresenterImpl = this.p;
        if (iVideoSharePresenterImpl != null) {
            iVideoSharePresenterImpl.c(i);
        }
    }

    public final void e0(boolean z2) {
        this.e = z2;
    }

    public final void f0(rs3 rs3Var) {
        this.q = rs3Var;
        IVideoSharePresenterImpl iVideoSharePresenterImpl = this.p;
        if (iVideoSharePresenterImpl instanceof IVideoSharePresenterImpl) {
            iVideoSharePresenterImpl.k9(rs3Var);
        }
    }

    public final void g0(boolean z2) {
        this.d = z2;
    }

    public final void h0(boolean z2) {
        this.c = z2;
    }

    public final void i0(boolean z2) {
        this.H = z2;
    }

    public final void j0(DialogInterface.OnDismissListener onDismissListener) {
        this.F = onDismissListener;
    }

    public final void k0(DialogInterface.OnShowListener onShowListener) {
        this.G = onShowListener;
    }

    public final void l0(@Nullable y0r y0rVar) {
        this.h = y0rVar;
    }

    public final void m0(FragmentActivity fragmentActivity, VideoDetailViewModelImpl videoDetailViewModelImpl, int i, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, w6i w6iVar) {
        String str;
        boolean z7;
        boolean z8;
        this.f13589s = (byte) 1;
        ShareFriendsBiz.f7508x.getClass();
        ShareFriendsBiz.z.z().b();
        gwq W = W();
        if (W != null) {
            z7 = Uid.safeIsMySelf(W.x());
            str = W.O1();
        } else {
            str = "";
            z7 = false;
        }
        boolean z9 = W != null && W.G1();
        boolean z10 = W != null && W.X1();
        boolean z11 = W != null && W.isSuperFollowPost();
        boolean z12 = W != null && W.J1();
        boolean z13 = W != null && W.V1();
        boolean z14 = this.e;
        if (ABSettingsConsumer.J2()) {
            VideoPost y2 = W != null ? W.y() : null;
            RecommendToFriendsManager.z.getClass();
            if (RecommendToFriendsManager.z.z(y2)) {
                z8 = true;
                LongPressPanelView longPressPanelView = new LongPressPanelView(fragmentActivity, videoDetailViewModelImpl, this.k, i, z2, z3, z4, z5, this, z7, str, z9, z10, z11, z12, z13, z14, z8, W == null && W.y() != null && W.y().z0(), z6);
                this.C = longPressPanelView;
                longPressPanelView.l(w6iVar);
                this.C.n(fragmentActivity);
            }
        }
        z8 = false;
        LongPressPanelView longPressPanelView2 = new LongPressPanelView(fragmentActivity, videoDetailViewModelImpl, this.k, i, z2, z3, z4, z5, this, z7, str, z9, z10, z11, z12, z13, z14, z8, W == null && W.y() != null && W.y().z0(), z6);
        this.C = longPressPanelView2;
        longPressPanelView2.l(w6iVar);
        this.C.n(fragmentActivity);
    }

    public final void o0(boolean z2, boolean z3, boolean z4, int i, int i2, boolean z5, long j, boolean z6, d.w wVar) {
        nen nenVar;
        gwq W;
        ShareFriendsBiz.f7508x.getClass();
        ShareFriendsBiz.z.z().b();
        this.y = z2;
        this.f13589s = (byte) 2;
        if (W() == null) {
            this.z.ef();
            return;
        }
        CompatBaseActivity compatBaseActivity = this.z;
        if (compatBaseActivity == null || !compatBaseActivity.ef() || sg.bigo.live.storage.x.z().isInValid() || compatBaseActivity.m1()) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - I < 500) {
            return;
        }
        I = elapsedRealtime;
        if (this.u == null) {
            sg.bigo.live.share.d dVar = new sg.bigo.live.share.d(compatBaseActivity, i, this);
            this.u = dVar;
            if (wVar != null) {
                dVar.e0(wVar);
            }
            this.u.setOnDismissListener(new y());
            this.u.setOnShowListener(new x());
        }
        this.u.q0(i);
        gwq W2 = W();
        boolean z7 = W2 != null && W2.J1();
        if (i == 9 || i == 13) {
            this.u.Q();
            this.u.C0(false);
        } else {
            this.u.p0(Q(i2, j, z2, z3));
            this.u.Z();
            this.u.C0(true);
        }
        boolean z8 = W2 != null && W2.isSuperFollowPost();
        this.u.t0(z8);
        boolean z9 = W2 != null && W2.V1();
        this.u.m0(z9);
        boolean z10 = i == 12;
        boolean z11 = W2 != null && W2.isAtlas();
        if (z10 || z8 || z7) {
            this.u.P();
        }
        if (z4 || z6 || z10 || z8 || z7 || z9 || ProfileConfigHelperKt.b()) {
            this.u.N();
        } else if (sg.bigo.live.storage.x.a()) {
            this.u.N();
        } else if (sg.bigo.live.storage.x.c()) {
            this.u.c0(true);
        } else {
            this.u.c0(false);
            this.u.x0(W(), L(), new qd(this));
        }
        ArrayList arrayList = new ArrayList();
        if (!wxb.y(compatBaseActivity, null, false)) {
            arrayList.add(147);
        }
        if (!FaceBookShare.x()) {
            arrayList.add(154);
        }
        if (i == 9 || i == 13) {
            arrayList.add(128);
        }
        if (W2 != null && VideoPost.n0(W2.Y1())) {
            arrayList.addAll(sg.bigo.live.share.l.u());
        }
        if (z11) {
            arrayList.addAll(sg.bigo.live.share.l.y());
        }
        this.u.Y();
        this.u.k0(arrayList);
        this.u.getWindow().getAttributes().dimAmount = 0.0f;
        if (this.u.isShowing()) {
            return;
        }
        sg.bigo.live.share.d dVar2 = this.u;
        if (dVar2 != null) {
            gwq W3 = W();
            if (W3 != null && W3.x().isMyself() && !W3.isSuperFollowPost() && !W3.V1()) {
                if (this.f == null) {
                    this.f = new jer(this, W3, wVar);
                }
                dVar2.L(this.f);
            } else if (dVar2.H() != 16) {
                dVar2.K(Boolean.FALSE, new isk(dVar2, 1));
            } else {
                dVar2.A0();
            }
        }
        if (TextUtils.isEmpty(this.b) && (W = W()) != null && !this.a.equals(W.x())) {
            try {
                zm0.w(new int[]{W.x().uintValue()}, fkq.g(), new ker(this, W));
            } catch (YYServiceUnboundException unused) {
            }
        }
        this.u.i0(z7);
        this.u.h0(z5);
        this.u.n0();
        this.u.show();
        ShareComponent.z zVar = this.l;
        if (zVar != null) {
            nenVar = zVar.z();
            if (z2) {
                this.u.U();
                sg.bigo.live.share.d dVar3 = this.u;
                if (dVar3 != null) {
                    dVar3.a0();
                }
            } else {
                sg.bigo.live.share.d dVar4 = this.u;
                if (dVar4 != null && nenVar != null) {
                    dVar4.b0(nenVar);
                }
                zVar.Z();
            }
        } else {
            nenVar = null;
        }
        byte b = nenVar == null ? (byte) 0 : (byte) 1;
        sg.bigo.live.bigostat.info.stat.u.w().d(yek.y(z11), 5);
        if (this.H) {
            SDKAtlasPlayerStatHelper.z.getClass();
            SDKAtlasPlayerStatHelper z12 = SDKAtlasPlayerStatHelper.z.z();
            int y2 = yek.y(z11);
            z12.getClass();
            SDKAtlasPlayerStat y3 = SDKAtlasPlayerStatHelper.y(y2);
            if (y3 != null) {
                y3.s0();
            }
        }
        String I2 = this.u.I();
        BigoVideoDetail x2 = l85.x(compatBaseActivity);
        if (x2 != null) {
            x2.action = z2 ? (byte) 8 : (byte) 2;
            x2.iconshow = I2;
            if (!z2) {
                x2.animation = b;
            }
            lv.z(x2, BigoVideoDetail.EVENT_ID);
        }
        if (z10) {
            U(226, null);
        } else {
            U(9, Byte.valueOf(nenVar != null ? l85.v(nenVar.x()) : (byte) 0));
        }
        if (this.u.F() != 1007 || W2 == null) {
            return;
        }
        sg.bigo.live.bigostat.info.stat.u.w().d(yek.y(W2.isAtlas()), 47);
        ff1 N = N(z2 ? VPSDKCommon.VIDEO_FILTER_TONE_ROTATION : VPSDKCommon.VIDEO_FILTER_MOTION_MIRROR, W2);
        N.l(Integer.valueOf(W2.K1()), "same_effect_type");
        N.f();
        sg.bigo.live.bigostat.info.stat.u w2 = sg.bigo.live.bigostat.info.stat.u.w();
        int y4 = yek.y(W2.isAtlas());
        int K1 = W2.K1();
        sg.bigo.live.bigostat.info.stat.w u = w2.u(y4);
        if (u != null) {
            u.v3 = K1;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0547  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x054d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x056a  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x056d  */
    /* JADX WARN: Type inference failed for: r1v9, types: [video.like.j4b] */
    @Override // sg.bigo.live.share.d.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onShareItemClick(nen nenVar) {
        int i;
        long j;
        int i2;
        int i3;
        ?? r1;
        long j2;
        long j3;
        long j4;
        long j5;
        byte b;
        gwq W;
        long j6;
        gwq W2;
        gwq W3;
        byte b2;
        byte b3;
        byte b4;
        int i4;
        sg.bigo.live.bigostat.info.stat.w u;
        long j7;
        long j8;
        boolean z2;
        byte b5;
        byte b6;
        bxd bxdVar = this.o;
        IVideoSharePresenterImpl iVideoSharePresenterImpl = this.p;
        hrp.u("ShareLog_VideoSharePresenter", "onShareItemClick: entry:" + nenVar.toString());
        gwq W4 = W();
        if (W4 == null) {
            return;
        }
        final long postId = W4.getPostId();
        this.D = l85.v(nenVar.x());
        String w2 = l85.w(nenVar.x());
        if (!TextUtils.isEmpty(w2)) {
            r0r.e().A(postId, w2, (byte) W4.Y1(), W4.getDuration(), W4.d(), W4.isAtlas(), W4.k());
            sg.bigo.live.bigostat.info.stat.u.w().d(yek.y(W4.isAtlas()), 22);
            if (this.H) {
                SDKAtlasPlayerStatHelper.z.getClass();
                SDKAtlasPlayerStatHelper z3 = SDKAtlasPlayerStatHelper.z.z();
                int y2 = yek.y(W4.isAtlas());
                z3.getClass();
                SDKAtlasPlayerStat y3 = SDKAtlasPlayerStatHelper.y(y2);
                if (y3 != null) {
                    y3.h0();
                }
            }
        }
        byte L = L();
        if (this.f13589s == 1) {
            this.f13589s = nenVar.u();
        }
        if (this.d) {
            this.d = false;
            i = 0;
        } else {
            int i5 = nenVar.x() == 1108 ? 1 : 0;
            byte b7 = this.D;
            sg.bigo.live.share.d dVar = this.u;
            i = 0;
            l85.u(this.z, b7, dVar == null ? "" : dVar.I(), L, this.c, nenVar.d() ? (byte) 3 : (byte) 1, 0L, i5, this.f13589s);
        }
        sg.bigo.live.share.d dVar2 = this.u;
        if (dVar2 != null) {
            dVar2.H();
        }
        int x2 = nenVar.x();
        if (x2 != 136) {
            CompatBaseActivity<?> activity = this.z;
            if (x2 != 151) {
                int i6 = 2;
                if (x2 != 1009) {
                    if (x2 == 1111) {
                        i2 = 0;
                        j2 = 0;
                        n0(1111, W4.C(), W4.O1(), this.f13589s);
                        sg.bigo.live.bigostat.info.stat.u.w().d(yek.y(W4.isAtlas()), 58);
                        b0(this.f13589s, W4.V(), postId, true);
                    } else {
                        if (x2 != 1112) {
                            switch (x2) {
                                case 160:
                                    j2 = 0;
                                    if (activity != null) {
                                        int V = W4.V();
                                        if (!sg.bigo.live.login.b.c(515, activity)) {
                                            if (n9i.v()) {
                                                n9i.b(activity, 17);
                                                break;
                                            } else {
                                                BigoVideoDetail x3 = l85.x(activity);
                                                if (x3 != null) {
                                                    hrp.z("ShareLog_VideoSharePresenter", "get posterliving" + x3.isPosterLiving() + "," + x3.post_uid + ",," + x3.roomId);
                                                    i2 = 0;
                                                    O(postId, V, x3.boostDispatchId, Boolean.valueOf(x3.isPosterLiving()), x3.boostOrderId);
                                                    break;
                                                } else {
                                                    i2 = 0;
                                                    O(postId, V, "", Boolean.FALSE, "");
                                                    break;
                                                }
                                            }
                                        } else if (!activity.m1()) {
                                            BigoVideoDetail x4 = l85.x(activity);
                                            if (x4 != null) {
                                                VisitorOperationCache.v(activity, new w(postId, V, x4));
                                            } else {
                                                VisitorOperationCache.v(activity, new v(postId, V));
                                            }
                                        }
                                    }
                                    i2 = 0;
                                    break;
                                case 161:
                                    j3 = 0;
                                    ff1 N = N(124, W4);
                                    N.l(2, "save_status");
                                    N.f();
                                    sg.bigo.live.bigostat.info.stat.u.w().d(M(), 45);
                                    if (this.H) {
                                        SDKAtlasPlayerStatHelper.z.getClass();
                                        SDKAtlasPlayerStatHelper z4 = SDKAtlasPlayerStatHelper.z.z();
                                        int M = M();
                                        z4.getClass();
                                        SDKAtlasPlayerStatHelper.u(M);
                                    }
                                    if (W4.G1()) {
                                        pkp.w(c8m.d(C2433R.string.dlo), 0);
                                    } else {
                                        iVideoSharePresenterImpl.j9(nenVar);
                                    }
                                    j = j3;
                                    i2 = 0;
                                    break;
                                case 162:
                                    j3 = 0;
                                    ff1 N2 = N(124, W4);
                                    N2.l(3, "save_status");
                                    N2.f();
                                    sg.bigo.live.bigostat.info.stat.u.w().d(M(), 45);
                                    if (this.H) {
                                        SDKAtlasPlayerStatHelper.z.getClass();
                                        SDKAtlasPlayerStatHelper z5 = SDKAtlasPlayerStatHelper.z.z();
                                        int M2 = M();
                                        z5.getClass();
                                        SDKAtlasPlayerStatHelper.u(M2);
                                    }
                                    if (W4.G1()) {
                                        pkp.w(c8m.d(C2433R.string.dlo), 0);
                                    } else {
                                        iVideoSharePresenterImpl.j9(nenVar);
                                    }
                                    j = j3;
                                    i2 = 0;
                                    break;
                                case 163:
                                    j3 = 0;
                                    if (W4.G1()) {
                                        pkp.w(c8m.d(C2433R.string.dlo), 0);
                                    } else {
                                        iVideoSharePresenterImpl.j9(nenVar);
                                    }
                                    ff1 N3 = N(124, W4);
                                    N3.l(5, "save_status");
                                    N3.f();
                                    sg.bigo.live.bigostat.info.stat.u.w().d(M(), 45);
                                    if (this.H) {
                                        SDKAtlasPlayerStatHelper.z.getClass();
                                        SDKAtlasPlayerStatHelper z6 = SDKAtlasPlayerStatHelper.z.z();
                                        int M3 = M();
                                        z6.getClass();
                                        SDKAtlasPlayerStatHelper.u(M3);
                                    }
                                    j = j3;
                                    i2 = 0;
                                    break;
                                case 164:
                                    j3 = 0;
                                    ff1 N4 = N(124, W4);
                                    N4.l(2, "save_status");
                                    N4.f();
                                    sg.bigo.live.bigostat.info.stat.u.w().d(M(), 45);
                                    if (this.H) {
                                        SDKAtlasPlayerStatHelper.z.getClass();
                                        SDKAtlasPlayerStatHelper z7 = SDKAtlasPlayerStatHelper.z.z();
                                        int M4 = M();
                                        z7.getClass();
                                        SDKAtlasPlayerStatHelper.u(M4);
                                    }
                                    pkp.w(c8m.d(C2433R.string.dlo), 0);
                                    j = j3;
                                    i2 = 0;
                                    break;
                                case 165:
                                    j3 = 0;
                                    ff1 N5 = N(124, W4);
                                    N5.l(6, "save_status");
                                    N5.f();
                                    sg.bigo.live.bigostat.info.stat.u.w().d(M(), 45);
                                    if (this.H) {
                                        SDKAtlasPlayerStatHelper.z.getClass();
                                        SDKAtlasPlayerStatHelper z8 = SDKAtlasPlayerStatHelpe
~~~

### additional: video/like/lxi.java
~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: classes6.dex */
public final class lxi implements k5b {
    private int y;
    private int z;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private String f15906x = "";

    @Nullable
    private String w = "";

    @NotNull
    private LinkedHashMap v = new LinkedHashMap();

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    @Override // video.like.o2g
    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer out) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.putInt(this.z);
        out.putInt(this.y);
        h1l.b(this.f15906x, out);
        h1l.b(this.w, out);
        h1l.a(out, this.v, String.class);
        return out;
    }

    @Override // video.like.k5b
    public final int seq() {
        return this.z;
    }

    @Override // video.like.k5b
    public final void setSeq(int i) {
        this.z = i;
    }

    @Override // video.like.o2g
    public final int size() {
        return h1l.x(this.v) + h1l.z(this.w) + h1l.z(this.f15906x) + 8;
    }

    @NotNull
    public final String toString() {
        int i = this.z;
        int i2 = this.y;
        String str = this.f15906x;
        String str2 = this.w;
        LinkedHashMap linkedHashMap = this.v;
        StringBuilder y = wq4.y(" PCS_GetHWAdaptorInfoRes{seqId=", i, ",resCode=", i2, ",adaptorValue=");
        dm0.y(y, str, ",videoUrl=", str2, ",reserve=");
        return ppi.z(y, linkedHashMap, "}");
    }

    @Nullable
    public final String u() {
        return this.w;
    }

    @Override // video.like.o2g
    public final void unmarshall(@NotNull ByteBuffer inByteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(inByteBuffer, "inByteBuffer");
        try {
            this.z = inByteBuffer.getInt();
            this.y = inByteBuffer.getInt();
            this.f15906x = b1l.z(inByteBuffer);
            this.w = b1l.z(inByteBuffer);
            h1l.i(inByteBuffer, this.v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    @Override // video.like.k5b
    public final int uri() {
        return 459247;
    }

    @Nullable
    public final String x() {
        return this.f15906x;
    }
}

~~~

### additional: video/like/tdr.java
~~~java
package video.like;

import android.content.Context;
import android.util.Pair;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.VideoShareBean;
import sg.bigo.live.imchat.datatypes.BGVideoShareMessage;
import sg.bigo.sdk.message.datatype.BigoMessage;
import video.like.dpm;

/* loaded from: classes29.dex */
public final class tdr extends rmb<VideoShareBean> {
    public tdr(@NonNull Context context, VideoShareBean videoShareBean) {
        super(context, videoShareBean);
    }

    @Override // video.like.rmb
    protected final BigoMessage x() {
        int i;
        VideoShareBean videoShareBean = (VideoShareBean) this.u;
        if (videoShareBean.isAnonymous) {
            i = 92;
        } else {
            byte b = videoShareBean.videoType;
            int i2 = o7j.o;
            i = b == 4 ? 42 : 31;
        }
        return new BGVideoShareMessage.z(videoShareBean.ownedUid, videoShareBean.ownerName, videoShareBean.ownerAvatar, videoShareBean.pgc, videoShareBean.postId, videoShareBean.videoUrl, videoShareBean.width, videoShareBean.height, videoShareBean.title, videoShareBean.thumbUrl, i, Byte.valueOf(videoShareBean.chatType)).z();
    }

    @Override // video.like.rmb
    protected final void y() {
        VideoShareBean videoShareBean = (VideoShareBean) this.u;
        ViewGroup.LayoutParams layoutParams = this.z.getLayoutParams();
        Pair<Integer, Integer> y = umb.y(videoShareBean.width, videoShareBean.height, eei.v(160));
        layoutParams.width = ((Integer) y.first).intValue();
        layoutParams.height = ((Integer) y.second).intValue();
        this.z.setLayoutParams(layoutParams);
        this.z.getHierarchy().l(dpm.y.a);
        this.z.getHierarchy().t(C2433R.drawable.bg_dark_vlog);
        this.z.E(videoShareBean.thumbUrl, true);
    }
}

~~~

### additional: video/like/wrr.java
~~~java
package video.like;

import com.yy.iheima.CompatBaseActivity;
import java.io.File;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.internal.util.ScalarSynchronousObservable;
import sg.bigo.av.watermark.WaterMark;
import sg.bigo.live.config.CloudSettingsDelegate;
import video.like.q0i;
import video.like.zrr;

@SourceDebugExtension({"SMAP\nWallpaperVideoContentFetcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WallpaperVideoContentFetcher.kt\nsg/bigo/live/share/model/video/consumer/content/WallpaperVideoContentFetcher\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,183:1\n13309#2,2:184\n*S KotlinDebug\n*F\n+ 1 WallpaperVideoContentFetcher.kt\nsg/bigo/live/share/model/video/consumer/content/WallpaperVideoContentFetcher\n*L\n169#1:184,2\n*E\n"})
/* loaded from: classes6.dex */
public final class wrr extends vdn<String> {

    @NotNull
    private usr v;

    @Nullable
    private zrr w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final String f20588x;

    public static final class y {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ nen f20589x;
        final /* synthetic */ sio<? super String> y;
        final /* synthetic */ wrr z;

        y(nen nenVar, sio sioVar, wrr wrrVar) {
            this.z = wrrVar;
            this.y = sioVar;
            this.f20589x = nenVar;
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wrr(@NotNull egb presenter, @Nullable f65 f65Var, @NotNull xdn shareContext) {
        super(presenter, shareContext);
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(shareContext, "shareContext");
        zrr.z zVar = zrr.f;
        CompatBaseActivity activity = presenter.getActivity();
        long postId = presenter.getPostId();
        zVar.getClass();
        this.f20588x = zrr.z.y(activity) + File.separator + "Like_" + postId + ".mp4";
        this.v = new usr(presenter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final q0i<String> u(final nen nenVar) {
        egb egbVar = this.z;
        String videoUrl = egbVar.getVideoUrl();
        Intrinsics.checkNotNullExpressionValue(videoUrl, "getVideoUrl(...)");
        this.w = new zrr(videoUrl, this.f20588x, egbVar.getVideoDuration(), 2, egbVar.M(), egbVar.s());
        q0i<String> x2 = q0i.x(new q0i.z() { // from class: video.like.vrr
            @Override // video.like.jh
            /* renamed from: call */
            public final void mo616call(Object obj) {
                wrr.y(nenVar, (sio) obj, wrr.this);
            }
        });
        Intrinsics.checkNotNullExpressionValue(x2, "create(...)");
        return x2;
    }

    public static void x(nen entry, sio subscriber, wrr this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(entry, "$entry");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        if (ud3.z(this$0.z)) {
            this$0.v.k(entry, this$0.f20588x, zl5.d(gn0.w()), zl5.c(gn0.w())).A(new xrr(entry, subscriber, this$0));
        }
    }

    public static void y(nen entry, sio subscriber, wrr this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(entry, "$entry");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        zrr zrrVar = this$0.w;
        if (zrrVar != null) {
            zrrVar.l(new y(entry, subscriber, this$0));
        }
        zrr zrrVar2 = this$0.w;
        if (zrrVar2 != null) {
            zrrVar2.i();
        }
    }

    public final void v() {
        int i = srr.b;
        if (i != 1) {
            if (i == 2) {
                this.v.g();
            }
        } else {
            zrr zrrVar = this.w;
            if (zrrVar != null) {
                zrrVar.m();
            }
        }
    }

    @Override // video.like.vdn
    @NotNull
    public final q0i<String> z(@NotNull final nen entry) {
        File[] listFiles;
        Intrinsics.checkNotNullParameter(entry, "entry");
        String str = this.f20588x;
        if (new File(str).exists()) {
            ScalarSynchronousObservable K = ScalarSynchronousObservable.K(str);
            Intrinsics.checkNotNull(K);
            return K;
        }
        zrr.z zVar = zrr.f;
        CompatBaseActivity activity = this.z.getActivity();
        zVar.getClass();
        String y2 = zrr.z.y(activity);
        if (y2 != null) {
            File file = new File(y2);
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                Intrinsics.checkNotNull(listFiles);
                for (File file2 : listFiles) {
                    file2.delete();
                }
            }
        }
        rtr.q();
        if (!CloudSettingsDelegate.INSTANCE.getWallpaperOptimizeSwitch() || hsr.z() > 3 || !WaterMark.x()) {
            return u(entry);
        }
        hrp.u("WallpaperFetcher", "genWallpaperVideo isHardCodeCropVideoEnable: true");
        q0i<String> x2 = q0i.x(new q0i.z() { // from class: video.like.urr
            @Override // video.like.jh
            /* renamed from: call */
            public final void mo616call(Object obj) {
                wrr.x(entry, (sio) obj, wrr.this);
            }
        });
        Intrinsics.checkNotNull(x2);
        return x2;
    }
}

~~~

### additional: video/like/zrr.java
~~~java
package video.like;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.yysdk.mobile.vpsdk.Watermark;
import com.yysdk.mobile.vpsdk.camera.CameraCommon;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.bigostat.info.shortvideo.WallpaperTimeMonitorHelper;
import sg.bigo.live.bigostat.info.shortvideo.x;
import sg.bigo.live.community.mediashare.sdkvideoplayer.NervSdkVideoPlayerManager;
import sg.bigo.live.config.CloudSettingsDelegate;
import sg.bigo.live.share.model.video.VideoShareException;
import sg.bigo.sdkvideoplayer.PlayerManagerListener;
import sg.bigo.titan.nerv.NervImpl;
import video.like.wrr;

@SourceDebugExtension({"SMAP\nWallpaperVideoHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WallpaperVideoHelper.kt\nsg/bigo/live/community/mediashare/utils/WallpaperVideoHelper\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,433:1\n11095#2:434\n11430#2,3:435\n*S KotlinDebug\n*F\n+ 1 WallpaperVideoHelper.kt\nsg/bigo/live/community/mediashare/utils/WallpaperVideoHelper\n*L\n285#1:434\n285#1:435,3\n*E\n"})
/* loaded from: classes7.dex */
public final class zrr {

    @NotNull
    public static final z f = new z(null);
    private boolean a;
    private boolean b;
    private boolean c;

    @Nullable
    private wrr.y d;

    @NotNull
    private final y e;
    private int u;

    @Nullable
    private String v;
    private boolean w;

    /* renamed from: x, reason: collision with root package name */
    private int f21916x;

    @Nullable
    private String y;

    @Nullable
    private String z;

    public static final class y implements PlayerManagerListener {
        y() {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onDownloadProcess(int i) {
            zrr zrrVar = zrr.this;
            if (zrrVar.w) {
                i /= 2;
            }
            zrrVar.u = i;
            zrr.d(zrrVar, 0);
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onDownloadSuccess() {
            WallpaperTimeMonitorHelper.f7301x.getClass();
            WallpaperTimeMonitorHelper.z.z().x(srr.v);
            zrr zrrVar = zrr.this;
            zrrVar.k();
            zrrVar.h();
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayComplete() {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayError(@NotNull PlayerManagerListener.playErrorCode code) {
            Intrinsics.checkNotNullParameter(code, "code");
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayPause(boolean z) {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayPrepared() {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayProgress(long j, long j2, long j3) {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayStarted() {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayStatus(int i, int i2) {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onPlayStopped(boolean z) {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onStreamList(@NotNull List<String> list) {
            Intrinsics.checkNotNullParameter(list, "list");
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onStreamSelected(@Nullable String str) {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onSurfaceAvailable() {
        }

        @Override // sg.bigo.sdkvideoplayer.PlayerManagerListener
        public final void onVideoSizeChanged(int i, int i2) {
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static String y(@Nullable Context context) {
            File v = q0k.z(context, "wallpaper").v();
            if (!v.exists() && !v.mkdirs()) {
                return "";
            }
            String absolutePath = v.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            return absolutePath;
        }

        public static void z(@Nullable Context context, @NotNull String fileName) {
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            String y = s9.y(y(context), File.separator, fileName);
            File file = new File(y);
            if (file.exists()) {
                hrp.u("WallpaperVideoHelper", "deleteWallpaperVideoFile filePath:" + y);
                file.delete();
            }
        }
    }

    public zrr(@NotNull String videoUrl, @NotNull String targetPath, int i, @Watermark.CropType int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(targetPath, "targetPath");
        this.e = new y();
        this.z = videoUrl;
        this.y = targetPath;
        this.f21916x = i2;
        this.w = (i2 == 1 || i2 == 2) && vxc.d(i4, i3);
    }

    public static final void b(zrr zrrVar, int i) {
        if (!zrrVar.a) {
            zrrVar.j(i);
        } else {
            hrp.z("WallpaperVideoHelper", "notifyCancel");
            odp.w(new sj7(zrrVar, 1));
        }
    }

    public static final void c(zrr zrrVar, File file, boolean z2) {
        zrrVar.getClass();
        hrp.z("WallpaperVideoHelper", "crop wallpaper video onFinish: " + z2);
        if (zrrVar.a) {
            hrp.z("WallpaperVideoHelper", "notifyCancel");
            odp.w(new sj7(zrrVar, 1));
            return;
        }
        if (!z2) {
            zrrVar.j(-7);
            hrp.u("WallpaperVideoHelper", "dealWallpaperVideoProgress with cache fail!");
            return;
        }
        File file2 = new File(file.getAbsolutePath());
        if (!file2.isFile()) {
            zrrVar.j(-6);
            return;
        }
        try {
            boolean renameTo = file2.renameTo(new File(zrrVar.y));
            hrp.z("WallpaperVideoHelper", "rename " + renameTo);
            if (renameTo) {
                hrp.z("WallpaperVideoHelper", "notifyDone");
                odp.w(new rj7(zrrVar, 3));
            } else {
                zrrVar.j(-5);
            }
        } catch (Exception e) {
            bt4.z("dealWallpaperVideoProgress with cache fail! e:", e.getMessage(), "WallpaperVideoHelper");
            zrrVar.j(-1);
        }
    }

    public static final void d(zrr zrrVar, int i) {
        int i2 = 100 - zrrVar.u;
        Ref.IntRef intRef = new Ref.IntRef();
        int i3 = ((i * i2) / 100) + zrrVar.u;
        intRef.element = i3;
        hrp.z("WallpaperVideoHelper", "notifyProgress " + i3);
        odp.w(new m78(1, zrrVar, intRef));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h() {
        ((NervSdkVideoPlayerManager) NervSdkVideoPlayerManager.A()).D(this.e);
        File file = new File(((NervImpl) sg.bigo.titan.w.e().h()).K(this.z));
        hrp.z("WallpaperVideoHelper", "dealWallpaperVideoProgress");
        if (!file.isFile()) {
            j(-8);
            return;
        }
        hrp.z("WallpaperVideoHelper", "start dealWallpaperVideo");
        File file2 = new File(rrg.x(new StringBuilder(), this.y, ".tmp"));
        if (file2.exists()) {
            file2.delete();
        }
        hrp.z("WallpaperVideoHelper", "OutputFile path:" + file2.getAbsolutePath());
        this.v = file2.getAbsolutePath();
        this.b = true;
        WallpaperTimeMonitorHelper.f7301x.getClass();
        WallpaperTimeMonitorHelper.z.z().y();
        AppExecutors.g().a(TaskType.BACKGROUND, new zs6(1, file2, file, this));
    }

    private final void j(int i) {
        hrp.z("WallpaperVideoHelper", "notifyFail " + i);
        odp.w(new yrr(this, i, 0));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void k() {
        if (this.c && CloudSettingsDelegate.INSTANCE.getWallpaperOptimizeSwitch()) {
            hrp.u("WallpaperUtils", "resetPreDownload paused: false");
            sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().m();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0149  */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r7v29 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void v(File srcFile, zrr this$0, File dstFile) {
        int i;
        int[] iArr;
        int i2;
        int i3;
        int i4;
        int i5;
        Integer intOrNull;
        Integer intOrNull2;
        Intrinsics.checkNotNullParameter(srcFile, "$srcFile");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(dstFile, "$dstFile");
        String path = srcFile.getPath();
        if (path != null && path.length() == 0) {
            this$0.j(-10);
            return;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(srcFile.getPath());
        int i6 = 100;
        try {
            String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
            if (extractMetadata != null) {
                i6 = Integer.parseInt(extractMetadata);
            }
        } catch (Exception e) {
            hrp.w("WallpaperVideoHelper", "cropWallPaperVideo get duration", e);
            try {
                String extractMetadata2 = mediaMetadataRetriever.extractMetadata(20);
                if (extractMetadata2 != null) {
                    i6 = (int) (((srcFile.length() * 8) / Long.parseLong(extractMetadata2)) * 1000);
                }
            } catch (Exception unused) {
            }
            i = 100;
        }
        i = i6;
        String extractMetadata3 = mediaMetadataRetriever.extractMetadata(18);
        int intValue = (extractMetadata3 == null || (intOrNull2 = StringsKt.toIntOrNull(extractMetadata3)) == null) ? 0 : intOrNull2.intValue();
        String extractMetadata4 = mediaMetadataRetriever.extractMetadata(19);
        int intValue2 = (extractMetadata4 == null || (intOrNull = StringsKt.toIntOrNull(extractMetadata4)) == null) ? 0 : intOrNull.intValue();
        if (intValue == 0 || intValue2 == 0) {
            intValue = 480;
            intValue2 = CameraCommon.IM_STANDARD_RES_HEIGHT;
        }
        int i7 = this$0.f21916x;
        ?? r7 = ((i7 == 1 || i7 == 2) && vxc.d(intValue2, intValue)) ? 1 : 0;
        this$0.w = r7;
        srr.b = r7;
        x.z zVar = sg.bigo.live.bigostat.info.shortvideo.x.z;
        long j = srr.v;
        int i8 = srr.u;
        int i9 = srr.b;
        zVar.getClass();
        x.z.a(i8, i9, j);
        boolean z2 = this$0.w;
        if (!z2) {
            try {
                ot7.z(srcFile, new File(this$0.y));
                if (dstFile.exists()) {
                    dstFile.delete();
                }
                hrp.z("WallpaperVideoHelper", "notifyDone");
                odp.w(new rj7(this$0, 3));
                return;
            } catch (Exception e2) {
                bt4.z("cropWallPaperVideo with cache fail! e:", e2.getMessage(), "WallpaperVideoHelper");
                this$0.j(-1);
                return;
            }
        }
        this$0.u = 50;
        if (z2) {
            int c = zl5.c(gn0.w());
            int d = zl5.d(gn0.w());
            if (d > c) {
                Double y2 = b5g.y(d, c, 2);
                Intrinsics.checkNotNull(y2);
                double doubleValue = intValue / y2.doubleValue();
                double d2 = intValue2;
                if (d2 > doubleValue) {
                    i2 = (int) ((d2 - doubleValue) / 2);
                    i4 = (int) doubleValue;
                    i5 = 0;
                    i3 = intValue;
                    if (i5 % 2 != 0) {
                        i5--;
                    }
                    if (i2 % 2 != 0) {
                        i2--;
                    }
                    iArr = new int[]{i5, i2, i3, i4};
                } else {
                    int doubleValue2 = (int) (y2.doubleValue() * d2);
                    i3 = doubleValue2;
                    i5 = (intValue - doubleValue2) / 2;
                    i2 = 0;
                    i4 = intValue2;
                    if (i5 % 2 != 0) {
                    }
                    if (i2 % 2 != 0) {
                    }
                    iArr = new int[]{i5, i2, i3, i4};
                }
            } else {
                if (d < c) {
                    Double y3 = b5g.y(c, d, 2);
                    Intrinsics.checkNotNull(y3);
                    double doubleValue3 = intValue2 / y3.doubleValue();
                    double d3 = intValue;
                    if (d3 > doubleValue3) {
                        int i10 = (int) ((d3 - doubleValue3) / 2);
                        i3 = (int) doubleValue3;
                        i4 = intValue2;
                        i5 = i10;
                        i2 = 0;
                    } else {
                        int doubleValue4 = (int) (y3.doubleValue() * d3);
                        i4 = doubleValue4;
                        i2 = (intValue2 - doubleValue4) / 2;
                        i5 = 0;
                        i3 = intValue;
                    }
                } else if (intValue > intValue2) {
                    i3 = intValue2;
                    i5 = (intValue - intValue2) / 2;
                    i2 = 0;
                    i4 = i3;
                } else {
                    i2 = (intValue2 - intValue) / 2;
                    i3 = intValue;
                    i4 = i3;
                    i5 = 0;
                }
                if (i5 % 2 != 0) {
                }
                if (i2 % 2 != 0) {
                }
                iArr = new int[]{i5, i2, i3, i4};
            }
        } else {
            iArr = new int[0];
        }
        int[] iArr2 = iArr;
        ArrayList arrayList = new ArrayList(iArr2.length);
        int length = iArr2.length;
        for (int i11 = 0; i11 < length; i11 = tx7.y(iArr2[i11], arrayList, i11, 1)) {
        }
        StringBuilder y4 = wq4.y("cropWallPaperVideo vWidth: ", intValue, " vHeight: ", intValue2, " cropRect: ");
        y4.append(arrayList);
        hrp.u("WallpaperVideoHelper", y4.toString());
        rtr.u(dstFile.getPath(), srcFile.getPath(), i, null, this$0.f21916x, iArr2, new asr(this$0, dstFile));
    }

    public static void w(zrr this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        wrr.y yVar = this$0.d;
        if (yVar != null) {
            String str = this$0.y;
            yVar.getClass();
            qcp.z("cropVideoFromVpSDK suc path:", str, "WallpaperFetcher");
            x.z zVar = sg.bigo.live.bigostat.info.shortvideo.x.z;
            wrr wrrVar = yVar.z;
            long postId = wrrVar.z.getPostId();
            egb egbVar = wrrVar.z;
            int x2 = egbVar.x();
            int i = srr.b;
            zVar.getClass();
            x.z.x(x2, i, postId);
            WallpaperTimeMonitorHelper.f7301x.getClass();
            WallpaperTimeMonitorHelper.z.z().w(srr.b, egbVar.getPostId(), true);
            sio<? super String> sioVar = yVar.y;
            sioVar.onNext(str);
            sioVar.onCompleted();
        }
    }

    public static void x(zrr this$0, int i) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        wrr.y yVar = this$0.d;
        if (yVar != null) {
            yVar.getClass();
            j21.z(i, "cropVideoFromVpSDK onFailure:", "WallpaperFetcher");
            x.z zVar = sg.bigo.live.bigostat.info.shortvideo.x.z;
            wrr wrrVar = yVar.z;
            long postId = wrrVar.z.getPostId();
            int x2 = wrrVar.z.x();
            int i2 = srr.b;
            zVar.getClass();
            x.z.y(x2, i, i2, postId);
            yVar.y.onError(new VideoShareException(9, yh4.x(i, "wallpaperVideoHelper fail")));
        }
    }

    public static void y(zrr this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        wrr.y yVar = this$0.d;
        if (yVar != null) {
            yVar.getClass();
            hrp.d("WallpaperFetcher", "cropVideoFromVpSDK onCancel");
            yVar.y.onError(new VideoShareException(10));
        }
    }

    public static void z(zrr this$0, Ref.IntRef totalProgress) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(totalProgress, "$totalProgress");
        wrr.y yVar = this$0.d;
        if (yVar != null) {
            int i = totalProgress.element;
            yVar.getClass();
            hrp.z("WallpaperFetcher", "cropVideoFromVpSDK onProgress:" + i);
            wrr wrrVar = yVar.z;
            if (ud3.z(wrrVar.z)) {
                wrrVar.z.X0(i, yVar.f20589x);
            }
        }
    }

    public final void i() {
        boolean z2;
        if (new File(this.y).exists()) {
            hrp.z("WallpaperVideoHelper", "notifyDone");
            odp.w(new rj7(this, 3));
            return;
        }
        String str = this.z;
        if (TextUtils.isEmpty(str)) {
            hrp.d("WallpaperVideoHelper", "videoUrl null");
            j(-9);
            return;
        }
        ((NervSdkVideoPlayerManager) NervSdkVideoPlayerManager.A()).r(this.e);
        if (((NervImpl) sg.bigo.titan.w.e().h()).N(str)) {
            h();
            return;
        }
        WallpaperTimeMonitorHelper.f7301x.getClass();
        WallpaperTimeMonitorHelper.z.z().y();
        if (CloudSettingsDelegate.INSTANCE.getWallpaperOptimizeSwitch()) {
            hrp.u("WallpaperUtils", "resetPreDownload paused: true");
            sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().h();
            z2 = true;
        } else {
            z2 = false;
        }
        this.c = z2;
    }

    public final void l(@NotNull wrr.y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d = listener;
    }

    public final void m() {
        hrp.z("WallpaperVideoHelper", "stop");
        this.a = true;
        k();
        if (this.b) {
            ((NervSdkVideoPlayerManager) NervSdkVideoPlayerManager.A()).D(this.e);
            rtr.c(this.v);
        }
    }
}

~~~

### additional: video/like/t1r.java
~~~java
package video.like;

import com.yy.iheima.CompatBaseActivity;
import com.yy.sdk.module.videocommunity.data.TopicBaseData;
import com.yy.sdk.protocol.videocommunity.DuetV2Info;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.community.mediashare.detail.ApplyTopicEvent;
import sg.bigo.live.uid.Uid;

/* loaded from: classes7.dex */
public final class t1r implements lgb {

    @Nullable
    private Function1<? super ApplyTopicEvent, Unit> z;

    public final void x(@Nullable Function1<? super ApplyTopicEvent, Unit> function1) {
        this.z = function1;
    }

    @Override // video.like.lgb
    public final void y(@NotNull CompatBaseActivity<?> activity, @NotNull TopicBaseData videoTopicData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoTopicData, "videoTopicData");
        if (videoTopicData instanceof DuetV2Info) {
            DuetV2Info duetV2Info = (DuetV2Info) videoTopicData;
            duetV2Info.initRootVideoInfo();
            hrp.u("VideoTopicApplyHelper", "applyDuetTopic");
            if (sg.bigo.live.produce.publish.i0.z().checkPublishing()) {
                Function1<? super ApplyTopicEvent, Unit> function1 = this.z;
                if (function1 != null) {
                    function1.invoke(ApplyTopicEvent.EVENT_ERROR_IN_PUBLISHING);
                }
                hrp.x("VideoTopicApplyHelper", "applyDuetTopic error: in Publishing");
                return;
            }
            String videoUrl = duetV2Info.getVideoUrl();
            if (videoUrl == null || videoUrl.length() == 0) {
                Function1<? super ApplyTopicEvent, Unit> function12 = this.z;
                if (function12 != null) {
                    function12.invoke(ApplyTopicEvent.EVENT_ERROR_INFO_NULL);
                }
                hrp.x("VideoTopicApplyHelper", "applyDuetTopic error: duetInfo.videoUrl null");
                return;
            }
            sg.bigo.live.bigostat.info.shortvideo.y.C((byte) 39, "record_source");
            sg.bigo.live.bigostat.info.shortvideo.y.C((byte) 0, "bottom_tab");
            duetV2Info.initRootVideoInfo();
            long postId = duetV2Info.getPostId();
            long postId2 = duetV2Info.getPostId();
            Uid posterUid = duetV2Info.getPosterUid();
            jc6.x(activity, 18, (byte) 39, postId, postId2, posterUid.uintValue(), duetV2Info.getNickName(), duetV2Info.getVideoUrl(), null, duetV2Info.getSoundId(), duetV2Info.getMusicId());
        }
    }

    @Override // video.like.lgb
    public final void z(@NotNull VideoPost videoPost) {
        Intrinsics.checkNotNullParameter(videoPost, "videoPost");
    }
}

~~~

### additional: video/like/ljf.java
~~~java
package video.like;

import androidx.annotation.Nullable;
import com.ss.android.ugc.tools.mob.perform.Performance;
import sg.bigo.live.web.WebPageFragment;
import sg.bigo.sdk.message.datatype.BigoMessage;

/* loaded from: classes3.dex */
public class ljf {

    @s5n(BigoMessage.PIN_MSG_MSG_TYPE)
    public final int a;

    @s5n("txtType")
    public final int b;

    @s5n("statJsonStr")
    public final String c;

    @s5n("lockScreenType")
    public final int d;

    @s5n("picSuffix")
    public final String e;

    @s5n(Performance.TOOL_PERFORMANCE_SIZE)
    public final int f;

    @s5n("uid")
    public int g;

    @s5n("postId")
    public long h;

    @Nullable
    @s5n("headerUrl")
    public String i;

    @Nullable
    @s5n("videoUrl")
    public String j;

    @s5n("videoType")
    public int k;

    @s5n("pushType")
    public final int u;

    @s5n("saveTime")
    public final long v;

    @s5n("content")
    public String w;

    /* renamed from: x, reason: collision with root package name */
    @s5n(WebPageFragment.EXTRA_TITLE)
    public String f15743x;

    @s5n("imgUrl")
    public String y;

    @s5n("seqId")
    public final long z;

    public ljf(long j, long j2, String str, String str2, String str3, long j3, int i, int i2, int i3, int i4, String str4, int i5, String str5, int i6, int i7) {
        this.h = j2;
        this.z = j;
        this.y = str;
        this.f15743x = str2;
        this.w = str3;
        this.v = j3;
        this.u = i2;
        this.a = i3;
        this.b = i4;
        this.c = str4;
        this.d = i5;
        this.e = str5;
        this.f = i6;
        this.g = i7;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("LockScreenPushData{mSeqId=");
        sb.append(this.z);
        sb.append(", mImgUrl='");
        sb.append(this.y);
        sb.append("', mTitle='");
        sb.append(this.f15743x);
        sb.append("', mContent='");
        sb.append(this.w);
        sb.append("', mSaveTimeMillis=");
        sb.append(this.v);
        sb.append(", mPushType=");
        sb.append(this.u);
        sb.append(", mMsgType=");
        sb.append(this.a);
        sb.append(", mTxtType=");
        sb.append(this.b);
        sb.append(", mStatJsonStr='");
        sb.append(this.c);
        sb.append("', mLockScreenType=");
        sb.append(this.d);
        sb.append(", mPicSuffix='");
        sb.append(this.e);
        sb.append("', mSize=");
        sb.append(this.f);
        sb.append(", mUid=");
        return j90.y(sb, this.g, '}');
    }
}

~~~

### additional: video/like/td2.java
~~~java
package video.like;

import com.yy.sdk.module.videocommunity.data.CommunityLabelEntry;
import com.yy.sdk.protocol.videocommunity.snsmsg.KKMsgAttriMapInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.aidl.UserInfoStruct;

@Metadata
/* loaded from: classes7.dex */
public final class td2 {

    @Nullable
    @s5n("rank")
    private final String a;

    @Nullable
    @s5n("communityLabelEntry")
    private final CommunityLabelEntry b;

    @Nullable
    @s5n("recall")
    private final String u;

    @Nullable
    @s5n(KKMsgAttriMapInfo.KEY_POST_INFO_POST_TYPE)
    private final Integer v;

    @Nullable
    @s5n("labelIds")
    private final String w;

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    @s5n(UserInfoStruct.DISPATCH_ID)
    private final String f19105x;

    @Nullable
    @s5n("videoUrl")
    private final String y;

    @s5n("postId")
    private final long z;

    public td2(long j, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable Integer num, @Nullable String str4, @Nullable String str5, @Nullable CommunityLabelEntry communityLabelEntry) {
        this.z = j;
        this.y = str;
        this.f19105x = str2;
        this.w = str3;
        this.v = num;
        this.u = str4;
        this.a = str5;
        this.b = communityLabelEntry;
    }

    @Nullable
    public final String a() {
        return this.u;
    }

    @Nullable
    public final String b() {
        return this.y;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof td2)) {
            return false;
        }
        td2 td2Var = (td2) obj;
        return this.z == td2Var.z && Intrinsics.areEqual(this.y, td2Var.y) && Intrinsics.areEqual(this.f19105x, td2Var.f19105x) && Intrinsics.areEqual(this.w, td2Var.w) && Intrinsics.areEqual(this.v, td2Var.v) && Intrinsics.areEqual(this.u, td2Var.u) && Intrinsics.areEqual(this.a, td2Var.a) && Intrinsics.areEqual(this.b, td2Var.b);
    }

    public final int hashCode() {
        long j = this.z;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.y;
        int hashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f19105x;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.w;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.v;
        int hashCode4 = (hashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str4 = this.u;
        int hashCode5 = (hashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.a;
        int hashCode6 = (hashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CommunityLabelEntry communityLabelEntry = this.b;
        return hashCode6 + (communityLabelEntry != null ? communityLabelEntry.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        long j = this.z;
        String str = this.y;
        String str2 = this.f19105x;
        String str3 = this.w;
        Integer num = this.v;
        String str4 = this.u;
        String str5 = this.a;
        CommunityLabelEntry communityLabelEntry = this.b;
        StringBuilder z = com.appsflyer.internal.b0.z(j, "CacheVideo(postId=", ", videoUrl=", str);
        dm0.y(z, ", dispatchId=", str2, ", labelIds=", str3);
        z.append(", postType=");
        z.append(num);
        z.append(", recall=");
        z.append(str4);
        z.append(", rank=");
        z.append(str5);
        z.append(", communityLabelEntry=");
        z.append(communityLabelEntry);
        z.append(")");
        return z.toString();
    }

    @Nullable
    public final String u() {
        return this.a;
    }

    @Nullable
    public final Integer v() {
        return this.v;
    }

    public final long w() {
        return this.z;
    }

    @Nullable
    public final String x() {
        return this.w;
    }

    @Nullable
    public final String y() {
        return this.f19105x;
    }

    @Nullable
    public final CommunityLabelEntry z() {
        return this.b;
    }
}

~~~

### additional: video/like/byq.java
~~~java
package video.like;

import android.os.Bundle;
import android.preference.PreferenceManager;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.startup.MainActivity;
import java.io.File;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import rx.internal.util.ScalarSynchronousObservable;
import sg.bigo.av.watermark.WaterMark;
import sg.bigo.core.eventbus.LocalBus;
import sg.bigo.live.share.model.video.VideoShareException;
import sg.bigo.live.web.nimbus.webcache.DelegateReporter;
import video.like.f65;
import video.like.q0i;

/* loaded from: classes6.dex */
public final class byq extends vdn<String> {
    private vi3 u;

    @Nullable
    private final f65 v;

    @NonNull
    private final usr w;

    /* renamed from: x, reason: collision with root package name */
    @NonNull
    private final fsr f11702x;

    final class z implements f65.x {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ nen f11703x;
        final /* synthetic */ long y;
        final /* synthetic */ sio z;

        z(sio sioVar, long j, nen nenVar) {
            this.z = sioVar;
            this.y = j;
            this.f11703x = nenVar;
        }

        @Override // video.like.f65.x
        public final void onSuccess(String str) {
            Bundle bundle;
            StringBuilder z = bi0.z("download onSuccess", str, ", isCancel: ");
            sio sioVar = this.z;
            z.append(sioVar.isUnsubscribed());
            hrp.u("ShareLog_VideoContentFetcher", z.toString());
            if (sioVar.isUnsubscribed()) {
                return;
            }
            long currentTimeMillis = System.currentTimeMillis() - this.y;
            long length = new File(str).length();
            byq byqVar = byq.this;
            l85.c(false, byqVar.z.getPostId(), currentTimeMillis, currentTimeMillis, 0L, 0L, length, 0, 0, 0L, false);
            nen nenVar = this.f11703x;
            if (nenVar.x() == 177 && nenVar.z() == 1771) {
                sg.bigo.live.bigostat.info.shortvideo.y c = sg.bigo.live.bigostat.info.shortvideo.y.c(843);
                c.r(Long.valueOf(qyd.y()), "original_postid");
                c.r(Long.valueOf(currentTimeMillis), "download_duration");
                c.k();
            }
            sg.bigo.live.bigostat.info.stat.w u = sg.bigo.live.bigostat.info.stat.u.w().u(yek.y(false));
            if (u != null) {
                u.A2 = currentTimeMillis;
            }
            sg.bigo.live.bigostat.info.stat.u.w().l(yek.y(false), 1);
            sioVar.onNext(str);
            sioVar.onCompleted();
            long lastModified = new File(str).lastModified();
            long currentTimeMillis2 = System.currentTimeMillis() - lastModified;
            if (Math.abs(currentTimeMillis2) > TimeUnit.MINUTES.toMillis(2L)) {
                p44.x(t9.y(currentTimeMillis2, "video file create time interval=", " is too long, modifiedTime="), lastModified, "ShareLog_VideoContentFetcher");
            }
            if (nenVar.x() != 136 || byqVar.y.M2()) {
                return;
            }
            sg.bigo.core.eventbus.y y = sg.bigo.core.eventbus.z.y();
            egb egbVar = byqVar.z;
            if (egbVar != null) {
                bundle = new Bundle();
                bundle.putLong("key_video_id", egbVar.getPostId());
                bundle.putInt("key_video_uid", egbVar.x());
            } else {
                bundle = null;
            }
            ((LocalBus) y).w(bundle, "video.like.action.ACTION_IN_SAVE_VIDEO_SUCCESS");
        }

        @Override // video.like.f65.x
        public final void z() {
            this.z.onError(new VideoShareException(2, ""));
        }
    }

    public byq(@NonNull egb egbVar, @Nullable f65 f65Var, @NonNull xdn xdnVar) {
        super(egbVar, xdnVar);
        this.u = new vi3();
        this.v = f65Var;
        this.f11702x = new fsr();
        this.w = new usr(egbVar);
    }

    private q0i<String> a(final nen nenVar, final String str) {
        hrp.u("ShareLog_VideoContentFetcher", "***download start");
        final long currentTimeMillis = System.currentTimeMillis();
        sg.bigo.live.bigostat.info.stat.u.w().l(yek.y(false), 0);
        return q0i.x(new q0i.z() { // from class: video.like.rxq
            @Override // video.like.jh
            /* renamed from: call */
            public final void mo616call(Object obj) {
                byq.w(byq.this, currentTimeMillis, nenVar, str, (sio) obj);
            }
        }).u(new jh() { // from class: video.like.sxq
            @Override // video.like.jh
            /* renamed from: call */
            public final void mo616call(Object obj) {
                Throwable th = (Throwable) obj;
                t9.v("download doOnError:", "ShareLog_VideoContentFetcher", th);
                nen nenVar2 = nen.this;
                if (nenVar2.x() == 177 && nenVar2.z() == 1771) {
                    sg.bigo.live.bigostat.info.shortvideo.y c = sg.bigo.live.bigostat.info.shortvideo.y.c(844);
                    c.r(Long.valueOf(qyd.y()), "original_postid");
                    c.r(Long.valueOf(System.currentTimeMillis() - currentTimeMillis), "download_duration");
                    c.r(th.toString(), "download_fail_reason");
                    c.k();
                }
                sg.bigo.live.bigostat.info.stat.u.w().l(yek.y(false), 2);
            }
        });
    }

    private String b() {
        String l0 = this.z.l0();
        if (l0 == null || !zzb.y(l0)) {
            return null;
        }
        return l0;
    }

    private String c(int i) {
        egb egbVar = this.z;
        long postId = ud3.z(egbVar) ? egbVar.getPostId() : 0L;
        if (1 == i) {
            String h = sg.bigo.live.share.j0.h(egbVar.getActivity());
            File file = new File(h);
            if (!file.exists()) {
                file.mkdirs();
            }
            return rrg.x(gp3.z(h), File.separator, "BIGOLIVE_SHARE_VIDEO_INS.mp4");
        }
        return sg.bigo.live.share.j0.c() + File.separator + sg.bigo.live.share.j0.g(postId, true);
    }

    public static q0i u(byq byqVar, nen nenVar, String str) {
        byqVar.getClass();
        ((LocalBus) sg.bigo.core.eventbus.z.y()).w(null, "key_local_event_detail_video_cancel_preload");
        q0i<String> a = byqVar.a(nenVar, str);
        return !byqVar.y.M2() ? a.e(new oxq(byqVar)) : a;
    }

    public static void v(byq byqVar, sio sioVar) {
        byqVar.getClass();
        int i = gn0.u;
        if (!sph.a()) {
            hrp.x("ShareLog_VideoContentFetcher", "fetchWaterVideoUrl network error return");
            sioVar.onError(new VideoShareException(3, "fetchWaterVideoUrl not network"));
            return;
        }
        egb egbVar = byqVar.z;
        String N = ud3.z(egbVar) ? egbVar.N() : "";
        if (TextUtils.isEmpty(N)) {
            byqVar.f11702x.w(egbVar.x()).A(new dyq(sioVar));
        } else {
            sioVar.onNext(N);
            sioVar.onCompleted();
        }
    }

    public static /* synthetic */ void w(byq byqVar, long j, nen nenVar, String str, sio sioVar) {
        String c = byqVar.c(0);
        egb egbVar = byqVar.z;
        l85.e(egbVar.getPostId(), true);
        long postId = egbVar.getPostId();
        f65 f65Var = byqVar.v;
        f65Var.o(postId);
        f65Var.p(k66.z(egbVar));
        f65Var.m(egbVar.h());
        f65Var.n(byqVar.new z(sioVar, j, nenVar));
        byqVar.v.i(str, nenVar, c, (byte) 1, nenVar.x() == 64 ? 0.5f : 1.0f, l85.v(nenVar.x()));
        byqVar.u.z(sioVar);
    }

    public static q0i x(final byq byqVar, final nen nenVar, String str) {
        q0i q0iVar;
        String A;
        byqVar.getClass();
        if (!TextUtils.isEmpty(str) && nenVar.x() != 177) {
            return ScalarSynchronousObservable.K(str);
        }
        if (nenVar.x() == 171 || nenVar.x() == 177) {
            hrp.z("ShareLog_VideoContentFetcher", "***fetchVideoUrl start");
            return q0i.x(new q0i.z() { // from class: video.like.vxq
                @Override // video.like.jh
                /* renamed from: call */
                public final void mo616call(Object obj) {
                    sio sioVar = (sio) obj;
                    byq byqVar2 = byq.this;
                    byqVar2.getClass();
                    gn0.w();
                    if (!sph.a()) {
                        hrp.x("ShareLog_VideoContentFetcher", "fetchVideoUrl network error return");
                        sioVar.onError(new VideoShareException(3, "fetchVideoUrl not network"));
                        return;
                    }
                    egb egbVar = byqVar2.z;
                    String videoUrl = ud3.z(egbVar) ? egbVar.getVideoUrl() : "";
                    if (TextUtils.isEmpty(videoUrl)) {
                        sioVar.onError(new VideoShareException(4, "videoUrl empty"));
                    } else {
                        sioVar.onNext(videoUrl);
                        sioVar.onCompleted();
                    }
                }
            }).u(new s9(5)).e(new ls8() { // from class: video.like.uxq
                @Override // video.like.ls8
                public final Object call(Object obj) {
                    return byq.u(byq.this, nenVar, (String) obj);
                }
            });
        }
        hrp.z("ShareLog_VideoContentFetcher", "***fetchWaterVideoUrl start");
        if (byqVar.b() == null) {
            egb egbVar = byqVar.z;
            if (egbVar == null || (A = egbVar.A()) == null || !zzb.y(A)) {
                A = null;
            }
            if (A == null) {
                if (nenVar.x() == 64 && doq.y(64) == 1) {
                    hrp.u("ShareLog_VideoContentFetcher", "isInstagramShare crop type, cannot use video url.");
                    q0iVar = ScalarSynchronousObservable.K(null);
                    return q0iVar.e(new z07(byqVar, nenVar));
                }
                PreferenceManager.getDefaultSharedPreferences(gn0.w());
                q0iVar = q0i.x(new q0i.z() { // from class: video.like.pxq
                    @Override // video.like.jh
                    /* renamed from: call */
                    public final void mo616call(Object obj) {
                        byq.v(byq.this, (sio) obj);
                    }
                }).u(new ms4());
                return q0iVar.e(new z07(byqVar, nenVar));
            }
        }
        hrp.u("ShareLog_VideoContentFetcher", "has file passed from outside, cannot use video url.");
        q0iVar = ScalarSynchronousObservable.K(null);
        return q0iVar.e(new z07(byqVar, nenVar));
    }

    public static q0i y(final byq byqVar, final nen nenVar, String str) {
        final boolean z2;
        q0i e;
        byqVar.getClass();
        rtr.q();
        egb egbVar = byqVar.z;
        long postId = egbVar.getPostId();
        int x2 = nenVar.x();
        HashMap hashMap = new HashMap();
        hashMap.put("post_id", String.valueOf(postId));
        hashMap.put(DelegateReporter.PARAM_POLICY, "11");
        hashMap.put("entry_id", String.valueOf(x2));
        hashMap.put("local_watermark_enable", String.valueOf(WaterMark.x()));
        hashMap.put("watermark_suc", String.valueOf(hsr.y()));
        hashMap.put("watermark_fail", String.valueOf(hsr.z()));
        hashMap.put("watermark_today_fail", String.valueOf(hsr.x()));
        w82.y().getClass();
        w82.v("0301009", hashMap);
        Integer.valueOf(PreferenceManager.getDefaultSharedPreferences(gn0.w()).getString("force_watermark_type_new", "0")).getClass();
        boolean isEmpty = TextUtils.isEmpty(str);
        final usr usrVar = byqVar.w;
        xdn xdnVar = byqVar.y;
        if (!isEmpty) {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).w(null, "key_local_event_detail_video_cancel_preload");
            q0i<R> e2 = byqVar.a(nenVar, str).e(new ls8() { // from class: video.like.qxq
                @Override // video.like.ls8
                public final Object call(Object obj) {
                    return usr.this.i(nenVar, (String) obj);
                }
            });
            return !xdnVar.M2() ? e2.e(new oxq(byqVar)) : e2;
        }
        final String c = byqVar.c(0);
        if (xdnVar.M2()) {
            z2 = false;
        } else {
            CompatBaseActivity activity = egbVar.getActivity();
            z2 = (activity instanceof MainActivity) || (activity instanceof dfb);
        }
        final long currentTimeMillis = System.currentTimeMillis();
        boolean z3 = nenVar.x() == 64;
        fsr fsrVar = byqVar.f11702x;
        if (z3 && doq.y(64) == 1) {
            final File file = new File(byqVar.c(1));
            e = fsrVar.w(egbVar.x()).e(new ls8() { // from class: video.like.wxq
                @Override // video.like.ls8
                public final Object call(Object obj) {
                    String str2 = (String) obj;
                    return usrVar.f(nenVar, file.getPath(), str2, z2, 2);
                }
            }).a(new xxq(byqVar, 0));
        } else {
            final Pair<String, String> x3 = pdg.x();
            final File file2 = new File(m2r.m0(gn0.w(), "video"), new File(c).getName());
            e = fsrVar.w(egbVar.x()).e(new ls8() { // from class: video.like.yxq
                @Override // video.like.ls8
                public final Object call(Object obj) {
                    String str2 = (String) obj;
                    return usrVar.f(nenVar, file2.getPath(), str2, z2, 0);
                }
            }).e(new ls8() { // from class: video.like.zxq
                @Override // video.like.ls8
                public final Object call(Object obj) {
                    final String str2 = (String) obj;
                    final String str3 = c;
                    final Pair pair = x3;
                    return q0i.x(new q0i.z() { // from class: video.like.txq
                        @Override // video.like.jh
                        /* renamed from: call */
                        public final void mo616call(Object obj2) {
                            sio sioVar = (sio) obj2;
                            String str4 = str3;
                            String name = new File(str4).getName();
                            Pair pair2 = pair;
                            pdg.d(str2, name, (String) pair2.second, (String) pair2.first, true);
                            m2r.G0();
                            sioVar.onNext(str4);
                            sioVar.onCompleted();
                        }
                    }).C(srm.x());
                }
            }).l(y80.z()).a(new jh() { // from class: video.like.ayq
                @Override // video.like.jh
                /* renamed from: call */
                public final void mo616call(Object obj) {
                    Bundle bundle;
                    boolean z4 = z2;
                    String str2 = (String) obj;
                    byq byqVar2 = byq.this;
                    nen nenVar2 = nenVar;
                    long j = currentTimeMillis;
                    byqVar2.getClass();
                    if (nenVar2.x() != 136 || byqVar2.y.M2()) {
                        return;
                    }
                    sg.bigo.core.eventbus.y y = sg.bigo.core.eventbus.z.y();
                    egb egbVar2 = byqVar2.z;
                    if (egbVar2 != null) {
                        bundle = new Bundle();
                        bundle.putLong("key_video_id", egbVar2.getPostId());
                        bundle.putInt("key_video_uid", egbVar2.x());
                    } else {
                        bundle = null;
                    }
                    ((LocalBus) y).w(bundle, "video.like.action.ACTION_IN_SAVE_VIDEO_SUCCESS");
                    long currentTimeMillis2 = System.currentTimeMillis() - j;
                    l85.c(true, egbVar2.getPostId(), currentTimeMillis2, currentTimeMillis2, 0L, 0L, new File(str2).length(), 0, 0, 0L, z4);
                }
            }).u(new tdg(file2, 2)).e(new ls8() { // from class: video.like.nxq
                @Override // video.like.ls8
                public final Object call(Object obj) {
                    return usr.this.i(nenVar, (String) obj);
                }
            });
        }
        return e;
    }

    public final q0i<String> d(nen nenVar) {
        String A;
        hrp.u("ShareLog_VideoContentFetcher", "getVideoLocalPath");
        String str = null;
        egb egbVar = this.z;
        if (egbVar != null && (A = egbVar.A()) != null && zzb.y(A)) {
            str = A;
        }
        String b = b();
        if (str == null) {
            str = c(0);
        }
        if (zzb.y(str) || b == null) {
            b = str;
        }
        return this.w.j(nenVar, b);
    }

    public final void e() {
        hrp.u("ShareLog_VideoContentFetcher", "stopDownload");
        this.u.unsubscribe();
        f65 f65Var = this.v;
        if (f65Var != null) {
            f65Var.k();
        }
        usr usrVar = this.w;
        if (usrVar != null) {
            usrVar.h();
            pkp.z(C2433R.string.d06, 0);
        }
    }

    @Override // video.like.vdn
    public final q0i<String> z(final nen nenVar) {
        String b = b();
        if (!this.y.M2() && b != null && nenVar.x() != 177) {
            return ScalarSynchronousObservable.K(b);
        }
        hrp.u("ShareLog_VideoContentFetcher", "***genVideoLocalPath start");
        return d(nenVar).e(new ls8() { // from class: video.like.mxq
            @Override // video.like.ls8
            public final Object call(Object obj) {
                return byq.x(byq.this, nenVar, (String) obj);
            }
        });
    }
}

~~~

### additional: video/like/i3r.java
~~~java
package video.like;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.startup.MainActivity;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import material.core.MaterialDialog;
import org.jetbrains.annotations.Nullable;
import sg.bigo.arch.mvvm.LiveDataTransformHelper;
import sg.bigo.core.component.AbstractComponent;
import sg.bigo.core.eventbus.LocalBus;
import sg.bigo.core.eventbus.y;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.live.aidl.UserInfoStruct;
import sg.bigo.live.bigostat.info.shortvideo.BigoVideoDetail;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;
import sg.bigo.live.bigostat.info.stat.y;
import sg.bigo.live.community.mediashare.detail.DetailPageVideoSizeUtils;
import sg.bigo.live.community.mediashare.detail.component.ending.EndingControlAction;
import sg.bigo.live.community.mediashare.detail.component.followcard.DetailFollowCardHelper;
import sg.bigo.live.community.mediashare.detail.flowtab.CustomVideoFlowReporter;
import sg.bigo.live.community.mediashare.detail.flowtab.cache.VideoFlowCache;
import sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource;
import sg.bigo.live.community.mediashare.detail.share.ShareFriendsBiz;
import sg.bigo.live.community.mediashare.detail.touchmode.TouchVideoScaleModeManager;
import sg.bigo.live.community.mediashare.detail.viewmodel.VideoDetailViewModelImpl;
import sg.bigo.live.community.mediashare.detail.viewmodel.j;
import sg.bigo.live.community.mediashare.detail.viewmodel.n;
import sg.bigo.live.community.mediashare.detail.viewmodel.u;
import sg.bigo.live.community.mediashare.sdkvideoplayer.x;
import sg.bigo.live.community.mediashare.stat.ExposedVideoType;
import sg.bigo.live.community.mediashare.ui.CommentBar;
import sg.bigo.live.config.ABSettingsDelegate;
import sg.bigo.live.home.tab.EHomeTab;
import sg.bigo.live.home.tab.EMainTab;
import sg.bigo.live.home.tab.MainBizKt;
import sg.bigo.live.main.MainFragment;
import sg.bigo.live.main.vm.a;
import sg.bigo.live.model.constant.ComponentBusEvent;
import sg.bigo.live.produce.publish.at.view.UserAtSearchActivity;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.utils.VisitorOperationCache;
import video.like.ay3;
import video.like.gwq;
import video.like.gzq;
import video.like.h65;

/* loaded from: classes7.dex */
public final class i3r extends sg.bigo.live.community.mediashare.detail.newpage.v {
    private int V;
    private String W;
    private a3r X;
    private boolean Y;
    private boolean Z;
    private stb a0;
    private int b0;
    private p0g c0;
    private int d0;
    private si8 e0;
    private gwq.z f0;
    private y.z g0;
    private gfa h0;
    private ay3 i0;
    private z2r j0;
    private boolean k0;
    private final jv1 l0;
    long m0;
    c3r n0;
    d3r o0;
    e3r p0;
    private boolean q0;
    private qy7 r0;
    private boolean s0;

    final class a implements g1i<Pair<Boolean, Boolean>> {
        a() {
        }

        @Override // video.like.g1i
        public final void onChanged(Pair<Boolean, Boolean> pair) {
            Pair<Boolean, Boolean> pair2 = pair;
            if (pair2.getFirst() == null) {
                return;
            }
            boolean booleanValue = pair2.getSecond().booleanValue();
            i3r i3rVar = i3r.this;
            if (booleanValue) {
                i3rVar.w1(1);
            } else {
                i3rVar.E1();
            }
        }
    }

    final class b implements gwq.z {
        b() {
        }

        @Override // video.like.gwq.z
        public final void z(int i) {
            i3r.this.L1(i);
        }
    }

    final class c implements x.u {
        c() {
        }

        @Override // sg.bigo.live.community.mediashare.sdkvideoplayer.x.u
        public final void A() {
        }

        @Override // sg.bigo.live.community.mediashare.sdkvideoplayer.x.u
        public final void o(boolean z) {
            if (z) {
                i3r.m2(i3r.this);
            }
        }

        @Override // sg.bigo.live.community.mediashare.sdkvideoplayer.x.u
        public final void onPlayProgress(long j, long j2, long j3) {
            i3r i3rVar = i3r.this;
            if (i3rVar.d != null) {
                i3rVar.d.e9(new u.k0(sg.bigo.live.community.mediashare.detail.newpage.v.k1(), i3rVar.d1(), j, j2, j3));
            }
        }

        @Override // sg.bigo.live.community.mediashare.sdkvideoplayer.x.u
        public final void onVideoComplete() {
        }

        @Override // sg.bigo.live.community.mediashare.sdkvideoplayer.x.u
        public final void onVideoStart() {
            i3r i3rVar = i3r.this;
            i3r.n2(i3rVar);
            z9a z9aVar = (z9a) gw1.y(z9a.class);
            if (z9aVar != null) {
                z9aVar.w(4);
            }
            if (i3rVar.c0 != null && i3rVar.c0.P2() != null && i3rVar.c0.P2().getValue().booleanValue() && i3rVar.l1() != null) {
                i3rVar.w1(1);
            }
            CustomVideoFlowReporter.a.getClass();
            CustomVideoFlowReporter y = CustomVideoFlowReporter.z.y(5);
            if (((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l == null || ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.getPostId() == y.y() || !y.w()) {
                return;
            }
            y.u(((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.getPostId());
        }
    }

    final class d implements gwq.y {
        d() {
        }

        @Override // video.like.gwq.y
        public final boolean y() {
            return i3r.this.Y;
        }

        @Override // video.like.gwq.y
        public final void z(int i, int i2, int i3, String str, ger gerVar) {
            i3r i3rVar = i3r.this;
            if (i == 26) {
                i3rVar.T2(true, false, false, false);
            } else {
                i3rVar.N1(i, i3, str, gerVar);
            }
        }
    }

    final class u implements Runnable {
        u() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            i3r i3rVar = i3r.this;
            CompatBaseActivity compatBaseActivity = i3rVar.y;
            if (compatBaseActivity == null || compatBaseActivity.m1() || i3rVar.w == null || i3rVar.w.A() == null || !i3rVar.w.A().isTopView()) {
                return;
            }
            i3rVar.o1();
        }
    }

    final class v implements q1g {
        v() {
        }

        @Override // video.like.q1g
        public final c0r U() {
            return i3r.this.f1();
        }

        @Override // video.like.q1g
        @Nullable
        public final sg.bigo.live.community.mediashare.puller.s0<VideoSimpleItem> getPuller() {
            return i3r.this.x1();
        }

        @Override // video.like.q1g
        @androidx.annotation.Nullable
        public final rs3 k() {
            return i3r.this.e0;
        }

        @Override // video.like.q1g
        public final gzq.y l() {
            return i3r.this;
        }

        @Override // video.like.q1g
        public final int m() {
            return 1;
        }

        @Override // video.like.q1g
        public final kr0 n() {
            return i3r.this;
        }

        @Override // video.like.q1g
        public final boolean z() {
            return false;
        }
    }

    final class w implements gfa {

        final class z extends sg.bigo.live.community.mediashare.detail.s {

            /* renamed from: x, reason: collision with root package name */
            final /* synthetic */ int f14321x;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            z(long j, lfr lfrVar, int i) {
                super(j, lfrVar);
                this.f14321x = i;
            }

            @Override // sg.bigo.live.community.mediashare.detail.s
            public final boolean y() {
                return true;
            }

            @Override // sg.bigo.live.community.mediashare.detail.s
            public final void z(h65 h65Var) {
                h65Var.I(this.f14321x);
            }
        }

        w() {
        }

        @Override // video.like.gfa
        public final void I(int i) {
            i3r i3rVar = i3r.this;
            i3rVar.b(new z(((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l == null ? 0L : ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.getPostId(), i3rVar, i));
        }

        @Override // video.like.gfa
        public final void u(boolean z2) {
            i3r i3rVar = i3r.this;
            if (((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l != null) {
                ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.u(z2);
            }
        }

        @Override // video.like.gfa
        public final void y(CommentBar commentBar) {
        }

        @Override // video.like.gfa
        public final void z(CommentBar commentBar) {
            sg.bigo.live.community.mediashare.detail.w wVar = ((sg.bigo.live.community.mediashare.detail.newpage.v) i3r.this).k;
            if (wVar != null) {
                commentBar.setIcon(C2433R.drawable.ic_close_comment_tip);
                if (wVar.z1()) {
                    commentBar.setIcon(C2433R.drawable.ic_close_comment_tip);
                    commentBar.setEditTextEmpty();
                    commentBar.setHint("");
                    commentBar.setEditable(false);
                    return;
                }
                if (sg.bigo.live.storage.x.a()) {
                    commentBar.setIcon(C2433R.drawable.ic_close_comment_tip);
                    commentBar.setEditTextEmpty();
                    commentBar.setHint(oqh.a(C2433R.string.ezd, new Object[0]));
                    commentBar.setEditable(false);
                    return;
                }
                if (fpn.C(wVar.g0())) {
                    commentBar.setIcon(C2433R.drawable.ic_out_comment_tip);
                    commentBar.setHint(oqh.a(wVar.I() > 0 ? C2433R.string.x1 : C2433R.string.a4h, new Object[0]));
                    commentBar.setEditable(true);
                } else {
                    commentBar.setIcon(C2433R.drawable.ic_close_comment_tip);
                    commentBar.setEditTextEmpty();
                    commentBar.setHint(oqh.a(C2433R.string.fat, new Object[0]));
                    commentBar.setEditable(false);
                }
            }
        }
    }

    final class x implements y.z {
        x() {
        }

        @Override // sg.bigo.core.eventbus.y.z
        public final void onBusEvent(String str, @androidx.annotation.Nullable Bundle bundle) {
            long j;
            int G;
            if (str == null) {
                return;
            }
            boolean equals = "video.like.action.NOTIFY_KANKAN_VIDEO_DELETED".equals(str);
            i3r i3rVar = i3r.this;
            if (equals) {
                VideoDetailDataSource.DetailData e1 = i3rVar.e1();
                j = bundle != null ? bundle.getLong("key_video_id", 0L) : 0L;
                if (e1 == null || e1.postId != j) {
                    return;
                }
                thc thcVar = i3rVar.v;
                sg.bigo.live.community.mediashare.detail.model.y yVar = i3rVar.w;
                if (thcVar == null || yVar == null) {
                    return;
                }
                if (a9r.z(i3rVar.y)) {
                    thcVar.z(yVar.G());
                    return;
                } else {
                    thcVar.removeItem(yVar.G());
                    return;
                }
            }
            if ("video.like.action.NOTIFY_ADD_FOLLOW".equals(str)) {
                ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).k.q1(bundle != null ? bundle.getIntegerArrayList("video.like.action.NOTIFY_ADD_FOLLOW_UIDS") : null, true, false);
                return;
            }
            if ("video.like.action.NOTIFY_ADD_FOLLOW_REQUESTED".equals(str)) {
                ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).k.q1(bundle != null ? bundle.getIntegerArrayList("video.like.action.NOTIFY_ADD_FOLLOW_UIDS") : null, true, true);
                return;
            }
            if ("video.like.action.NOTIFY_DELETE_FOLLOW".equals(str)) {
                ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).k.q1(bundle != null ? bundle.getIntegerArrayList("video.like.action.NOTIFY_DELETE_FOLLOW_UIDS") : null, false, false);
                return;
            }
            if ("video.like.action.NOTIFY_RECEIVE_VIDEO_REWARD".equals(str)) {
                j = bundle != null ? bundle.getLong("key_receive_video_reward_bean", 0L) : 0L;
                VideoPost z0 = ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).k.z0();
                if (z0 != null) {
                    z0.d0(j);
                    ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).k.a2(z0);
                    return;
                }
                return;
            }
            if ("video.like.action.NOTIFY_WEB_REPORT_DONE".equals(str)) {
                j = bundle != null ? bundle.getLong("post_id", 0L) : 0L;
                if (((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l == null || j != ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.getPostId() || i3rVar.w == null || i3rVar.w.t() <= (G = i3rVar.w.G()) || i3rVar.v == null) {
                    return;
                }
                i3rVar.v.removeItem(G);
            }
        }
    }

    final class y implements gzq.x {
        y() {
        }

        @Override // video.like.gzq.x
        public final int C5(MotionEvent motionEvent) {
            i3r i3rVar = i3r.this;
            if (((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l == null || i3rVar.Y) {
                return 3;
            }
            yga ygaVar = (yga) i3rVar.f21457x.getComponent().z(yga.class);
            return (motionEvent == null || (ygaVar != null && ygaVar.X8()) || !((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.m0().handleDispatchTouchEvent(motionEvent, ((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l.getPostId())) ? 1 : 3;
        }

        @Override // video.like.gzq.x
        public final String getKey() {
            return "key_video_scale_check";
        }

        @Override // video.like.gzq.x
        public final int getPriority() {
            return 1;
        }

        @Override // video.like.gzq.x
        public final boolean u1(int i) {
            i3r i3rVar = i3r.this;
            return i3rVar.w == null || i3rVar.w.A() == null || !i3rVar.w.A().isEmptyView();
        }
    }

    final class z implements gzq.x {
        z() {
        }

        @Override // video.like.gzq.x
        public final int C5(MotionEvent motionEvent) {
            i3r i3rVar = i3r.this;
            return (((sg.bigo.live.community.mediashare.detail.newpage.v) i3rVar).l == null || i3rVar.Y) ? 3 : 1;
        }

        @Override // video.like.gzq.x
        public final String getKey() {
            return "key_pre_check";
        }

        @Override // video.like.gzq.x
        public final int getPriority() {
            return 100;
        }

        @Override // video.like.gzq.x
        public final boolean u1(int i) {
            i3r i3rVar = i3r.this;
            return i3rVar.w == null || i3rVar.w.A() == null || !i3rVar.w.A().isEmptyView();
        }
    }

    /* JADX WARN: Type inference failed for: r4v4, types: [video.like.z2r] */
    /* JADX WARN: Type inference failed for: r4v6, types: [video.like.c3r] */
    /* JADX WARN: Type inference failed for: r4v7, types: [video.like.d3r] */
    /* JADX WARN: Type inference failed for: r4v8, types: [video.like.e3r] */
    public i3r(CompatBaseActivity<?> compatBaseActivity, bxd bxdVar) {
        super(compatBaseActivity, bxdVar, false);
        this.Y = false;
        this.Z = false;
        this.d0 = 0;
        this.g0 = new x();
        this.h0 = new w();
        this.i0 = new ay3();
        this.j0 = new ay3.z() { // from class: video.like.z2r
            @Override // video.like.ay3.z
            public final void J(long j, String str) {
                i3r.S1(i3r.this, j, str);
            }
        };
        this.k0 = false;
        this.l0 = new jv1(this);
        this.m0 = 0L;
        this.n0 = new y.z() { // from class: video.like.c3r
            @Override // sg.bigo.core.eventbus.y.z
            public final void onBusEvent(String str, Bundle bundle) {
                i3r.W1(i3r.this, str);
            }
        };
        this.o0 = new y.z() { // from class: video.like.d3r
            @Override // sg.bigo.core.eventbus.y.z
            public final void onBusEvent(String str, Bundle bundle) {
                i3r.d2(i3r.this, str);
            }
        };
        this.p0 = new y.z() { // from class: video.like.e3r
            @Override // sg.bigo.core.eventbus.y.z
            public final void onBusEvent(String str, Bundle bundle) {
                i3r.Q1(i3r.this, str, bundle);
            }
        };
        this.q0 = false;
        this.s0 = true;
        this.e0 = new si8((Fragment) this.c);
        final VideoDetailViewModelImpl z2 = n.z.z(bxdVar);
        z2.mg().observe(bxdVar, new g1i() { // from class: video.like.f3r
            @Override // video.like.g1i
            public final void onChanged(Object obj) {
                i3r.c2(i3r.this, z2, (Integer) obj);
            }
        });
        z2.ci().observe(bxdVar, new g1i() { // from class: video.like.g3r
            @Override // video.like.g1i
            public final void onChanged(Object obj) {
                i3r.Y1(i3r.this, z2, (Integer) obj);
            }
        });
        z2.hk().v(bxdVar, new ok9(this, 1));
        a.z.z(this.y).K7().observe(this.c, new x28(this, 4));
    }

    private void M2() {
        z zVar = new z();
        gzq gzqVar = this.E;
        gzqVar.z(zVar);
        gzqVar.z(new y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N2(boolean z2) {
        thc thcVar = this.v;
        if (thcVar != null) {
            if (z2) {
                thcVar.z(this.w.G());
            } else {
                thcVar.removeItem(this.w.G());
            }
        }
    }

    private static void O2(@NonNull ama amaVar, @NonNull qh3 qh3Var, Class cls, bxd bxdVar) {
        Object z2 = amaVar.z(cls);
        if (z2 != null) {
            if (z2 instanceof AbstractComponent) {
                ((AbstractComponent) z2).onStateChanged(bxdVar, Lifecycle.Event.ON_DESTROY);
            } else {
                qh3Var.x(cls);
            }
        }
    }

    private void P2() {
        boolean x2 = xo7.x(this.d.Z(), this.w);
        this.k.r1(x2);
        if (x2) {
            this.k.t1(new d());
        }
    }

    public static void Q1(i3r i3rVar, String str, Bundle bundle) {
        CompatBaseActivity compatBaseActivity;
        Uid uid;
        int G;
        long postId;
        i3rVar.getClass();
        str.getClass();
        if (!str.equals("local_event_remove_friend") || (compatBaseActivity = i3rVar.y) == null || compatBaseActivity.m1() || i3rVar.k == null || bundle == null || i3rVar.l == null || (uid = (Uid) bundle.getParcelable("key_live_uid")) == null || uid.isInValid()) {
            return;
        }
        if (uid.equals(i3rVar.l.x())) {
            sg.bigo.live.community.mediashare.detail.model.y yVar = i3rVar.w;
            Pair<Integer, Long> L = yVar.L(yVar.G());
            G = L.getFirst().intValue();
            postId = L.getSecond().longValue();
        } else {
            G = i3rVar.w.G();
            postId = i3rVar.l.getPostId();
        }
        if (G != -1) {
            i3rVar.v.y(G, postId, uid);
        } else {
            hrp.u("VideoFlowManager", "without next, refresh");
            i3rVar.v.f();
        }
    }

    private void Q2() {
        if (this.H == null) {
            ViewStub viewStub = (ViewStub) t().findViewById(C2433R.id.loading_stub);
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) viewStub.getLayoutParams();
            marginLayoutParams.bottomMargin = this.d0;
            viewStub.setLayoutParams(marginLayoutParams);
            this.H = new yef(viewStub, false);
        }
    }

    public static void R1(i3r i3rVar, Integer num, MaterialDialog materialDialog) {
        i3rVar.getClass();
        if (num.intValue() == 1) {
            sg.bigo.live.bigostat.info.stat.w y2 = c70.y(sg.bigo.live.bigostat.info.stat.u.w());
            if (y2 != null) {
                y2.q5 = (byte) 1;
            }
            i3rVar.S2(233);
        } else {
            sg.bigo.live.bigostat.info.stat.w y3 = c70.y(sg.bigo.live.bigostat.info.stat.u.w());
            if (y3 != null) {
                y3.s5 = (byte) 1;
            }
            i3rVar.S2(234);
        }
        if (flk.y() != null && i3rVar.l != null && i3rVar.v != null) {
            flk.y().x(i3rVar.l.x(), new hg(i3rVar));
        }
        materialDialog.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R2(int i, int i2, int i3, boolean z2) {
        moa moaVar = this.f21457x;
        yga ygaVar = (yga) moaVar.getComponent().z(yga.class);
        if (ygaVar == null || !ygaVar.R()) {
            bda bdaVar = this.u;
            if (bdaVar != null && bdaVar.R()) {
                this.q0 = true;
            }
        } else {
            this.q0 = true;
        }
        UserAtSearchActivity.Sj(this.e0, 1000, z2, i, i2, i3, d1());
        moaVar.getComponentHelp().x().z(ComponentBusEvent.EVENT_AT_LIST_SHOWN, null);
    }

    public static /* synthetic */ void S1(i3r i3rVar, long j, String str) {
        sg.bigo.live.community.mediashare.detail.w wVar = i3rVar.k;
        if (wVar != null) {
            wVar.o1(j, str);
        }
        sg.bigo.live.community.mediashare.detail.model.y yVar = i3rVar.w;
        if (yVar != null) {
            yVar.l0(j, str);
        }
    }

    private void S2(int i) {
        azq n = azq.n();
        n.j(Integer.valueOf(i), "action");
        VideoDetailViewModelImpl videoDetailViewModelImpl = this.d;
        n.j(Integer.valueOf(videoDetailViewModelImpl != null ? sg.bigo.live.bigostat.info.stat.u.a(sg.bigo.live.bigostat.info.stat.u.c(videoDetailViewModelImpl.Z()), -1, false) : (byte) 0), "fromlist");
        n.j(String.valueOf(r0r.e().u()), BigoVideoTopicAction.KEY_ENTRANCE);
        n.j(String.valueOf((int) r0r.e().a()), "first_entrance");
        h65 h65Var = this.l;
        n.j(String.valueOf(h65Var == null ? -1L : h65Var.getPostId()), "postid");
        n.e();
    }

    public static /* synthetic */ void T1(i3r i3rVar, Boolean bool) {
        h65 y2 = i3rVar.y();
        if (y2 != null) {
            sg.bigo.live.community.mediashare.sdkvideoplayer.x xVar = i3rVar.j;
            boolean F = xVar.F();
            if (bool.booleanValue() && y2.U() != null && fm4.x(y2.U().R2().getValue())) {
                i3rVar.s0 = false;
                y2.U().e9(new j.c0(EndingControlAction.PAUSE));
                xVar.a0(true);
                return;
            }
            if (bool.booleanValue() && !F) {
                i3rVar.s0 = false;
                y2.C0(6);
                y2.c0();
                xVar.a0(true);
                return;
            }
            if (!i3rVar.s0 && F && i3rVar.J) {
                if (i3rVar.y instanceof MainActivity) {
                    bwa z2 = MainBizKt.z();
                    if (!EMainTab.HOME.getTabName().equals(z2.x((MainActivity) i3rVar.y).getTabName()) || !EHomeTab.FORYOU.getTabName().equals(z2.y((MainActivity) i3rVar.y).getTabName())) {
                        hrp.u("VideoPlayer", "not for you tab");
                        return;
                    }
                }
                i3rVar.s0 = true;
                y2.resumeVideo();
                y2.d1(true);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void T2(boolean z2, boolean z3, boolean z4, boolean z5) {
        sg.bigo.live.bigostat.info.stat.w y2 = c70.y(sg.bigo.live.bigostat.info.stat.u.w());
        if (y2 != null) {
            y2.Y2 = 1;
        }
        h65 h65Var = this.l;
        long postId = h65Var != null ? h65Var.getPostId() : 0L;
        azq n = azq.n();
        n.j(215, "action");
        VideoDetailViewModelImpl videoDetailViewModelImpl = this.d;
        n.j(Integer.valueOf(videoDetailViewModelImpl == null ? (byte) 0 : sg.bigo.live.bigostat.info.stat.u.a(sg.bigo.live.bigostat.info.stat.u.c(videoDetailViewModelImpl.Z()), -1, false)), "fromlist");
        n.j(String.valueOf(r0r.e().u()), BigoVideoTopicAction.KEY_ENTRANCE);
        n.j(String.valueOf((int) r0r.e().a()), "first_entrance");
        n.j(String.valueOf(postId), "postid");
        n.e();
        if (this.l == null) {
            return;
        }
        BigoVideoDetail K = K();
        K.action = (byte) 33;
        lv.z(K, BigoVideoDetail.EVENT_ID);
        this.l.I1(0, z2, z3, this.l.C() == 1 && r1() && !this.l.n1(), z4, z5, new b3r(this));
    }

    public static /* synthetic */ void U1(i3r i3rVar, MotionEvent motionEvent) {
        VideoDetailViewModelImpl videoDetailViewModelImpl = i3rVar.d;
        if (videoDetailViewModelImpl == null) {
            return;
        }
        boolean z2 = false;
        boolean z3 = xo7.x(videoDetailViewModelImpl.Z(), i3rVar.w) && i3rVar.r1();
        boolean r1 = i3rVar.r1();
        if (xo7.w() && i3rVar.q1()) {
            z2 = true;
        }
        i3rVar.T2(z3, r1, z2, jol.v(motionEvent));
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void U2(int i) {
        MainFragment mainFragment;
        CompatBaseActivity compatBaseActivity = this.y;
        if ((compatBaseActivity instanceof MainActivity) && (mainFragment = (MainFragment) compatBaseActivity.getSupportFragmentManager().c0("tab")) != null) {
            re5 dialogManager = mainFragment.dialogManager();
            VideoDetailViewModelImpl z2 = n.z.z(this.c);
            Integer valueOf = Integer.valueOf(i);
            Integer num = (Integer) z2.ci().getValue();
            TouchVideoScaleModeManager.e.getClass();
            if (TouchVideoScaleModeManager.z.w(valueOf, num)) {
                dialogManager.s(false);
            } else {
                dialogManager.s(true);
                qdp.w(new qe5(dialogManager, 0));
            }
        }
    }

    public static /* synthetic */ void V1(i3r i3rVar) {
        CompatBaseActivity compatBaseActivity = i3rVar.y;
        if (compatBaseActivity == null || compatBaseActivity.m1()) {
            return;
        }
        i3rVar.a0.dismiss();
    }

    public static /* synthetic */ void W1(i3r i3rVar, String str) {
        i3rVar.getClass();
        if ("language_change".equals(str)) {
            i3rVar.P = false;
        }
    }

    public static /* synthetic */ void X1(i3r i3rVar) {
        sg.bigo.live.community.mediashare.detail.w wVar = i3rVar.k;
        if (wVar != null) {
            wVar.j1();
        }
    }

    public static void Y1(i3r i3rVar, VideoDetailViewModelImpl videoDetailViewModelImpl, Integer num) {
        i3rVar.getClass();
        TouchVideoScaleModeManager.e.getClass();
        if (TouchVideoScaleModeManager.z.y(num) || TouchVideoScaleModeManager.z.y(Integer.valueOf(videoDetailViewModelImpl.pk()))) {
            boolean z2 = !TouchVideoScaleModeManager.z.y(num) && TouchVideoScaleModeManager.z.y(Integer.valueOf(videoDetailViewModelImpl.pk()));
            sg.bigo.live.community.mediashare.sdkvideoplayer.x xVar = i3rVar.j;
            if (z2) {
                xVar.T();
            }
            ((LocalBus) sg.bigo.core.eventbus.z.y()).v(gke.z("key_show_all_wight_from_video_scale", z2), "local_event_show_all_wight_from_video_scale");
            super.K1(z2, false);
            i3rVar.U2(num.intValue());
            if (xVar.F()) {
                xVar.Y(z2);
            }
        }
    }

    public static void Z1(i3r i3rVar, long j, Uid uid, String str, String str2, long j2, String str3, boolean z2, boolean z3, long j3, long j4, long j5, boolean z4, long j6) {
        long j7;
        long j8;
        if (j != i3rVar.m0) {
            i3rVar.m0 = j;
            if (j2 == 0 || TextUtils.isEmpty(str3)) {
                r0r.e().x(j, uid, "", -1, -1, r0r.h(i3rVar.d.Z(), i3rVar.d.gk(), null), str, true, i3rVar.V, i3rVar.W, 1, 0, str2, 0L, 0L, 0L, z3, null, j3, j4, j5, 0, 0L, false, z4, j6);
            } else {
                if (z2) {
                    j8 = j2;
                    j7 = 0;
                } else {
                    j7 = j2;
                    j8 = 0;
                }
                r0r.e().x(j, uid, "", -1, -1, r0r.h(i3rVar.d.Z(), i3rVar.d.gk(), null), str, true, i3rVar.V, i3rVar.W, 1, 0, str2, j8, j7, 0L, z3, null, j3, j4, j5, 0, 0L, false, z4, j6);
            }
            r0r.e().C(j);
        }
    }

    public static /* synthetic */ void b2(i3r i3rVar) {
        thc thcVar;
        sg.bigo.live.community.mediashare.detail.model.y yVar = i3rVar.w;
        if (yVar == null) {
            return;
        }
        int G = yVar.G();
        if (i3rVar.w.t() > G && (thcVar = i3rVar.v) != null) {
            thcVar.removeItem(G);
        }
        stb stbVar = new stb(i3rVar.y);
        i3rVar.a0 = stbVar;
        stbVar.show();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void c2(i3r i3rVar, VideoDetailViewModelImpl videoDetailViewModelImpl, Integer num) {
        i3rVar.getClass();
        if (videoDetailViewModelImpl.hf()) {
            super.K1(false, false);
        } else if (g3c.v(Integer.valueOf(videoDetailViewModelImpl.y7()))) {
            Integer num2 = (Integer) videoDetailViewModelImpl.ci().getValue();
            TouchVideoScaleModeManager.e.getClass();
            if (!TouchVideoScaleModeManager.z.z(num2)) {
                super.K1(true, false);
            }
        }
        TouchVideoScaleModeManager.e.getClass();
        if (TouchVideoScaleModeManager.z.x(num) || TouchVideoScaleModeManager.z.x(Integer.valueOf(videoDetailViewModelImpl.y7()))) {
            boolean z2 = !TouchVideoScaleModeManager.z.x(num) && TouchVideoScaleModeManager.z.x(Integer.valueOf(videoDetailViewModelImpl.y7()));
            sg.bigo.live.community.mediashare.sdkvideoplayer.x xVar = i3rVar.j;
            if (z2) {
                xVar.T();
            }
            ((LocalBus) sg.bigo.core.eventbus.z.y()).v(gke.z("key_show_all_wight_from_video_scale", z2), "local_event_show_all_wight_from_video_scale");
            super.K1(z2, false);
            i3rVar.U2(num.intValue());
            if (xVar.F()) {
                xVar.Y(z2);
            }
        }
    }

    public static /* synthetic */ void d2(i3r i3rVar, String str) {
        i3rVar.getClass();
        str.getClass();
        if (str.equals("key_quick_reg_dialog_hide")) {
            i3rVar.Z = false;
            i3rVar.E1();
        } else if (str.equals("key_quick_reg_dialog_show")) {
            i3rVar.Z = true;
            sg.bigo.live.community.mediashare.sdkvideoplayer.x xVar = i3rVar.j;
            if (xVar != null) {
                xVar.M(3);
            }
        }
    }

    public static void e2(i3r i3rVar, boolean z2) {
        i3rVar.getClass();
        if (!z2) {
            pkp.w(c8m.d(C2433R.string.ais), 0);
            return;
        }
        pkp.w(c8m.d(C2433R.string.ait), 0);
        sg.bigo.live.community.mediashare.detail.model.y yVar = i3rVar.w;
        Pair<Integer, Long> L = yVar.L(yVar.G());
        h65 h65Var = i3rVar.l;
        if (h65Var != null) {
            Uid x2 = h65Var.x();
            int intValue = L.getFirst().intValue();
            long longValue = L.getSecond().longValue();
            if (intValue != -1) {
                i3rVar.v.y(intValue, longValue, x2);
            } else {
                hrp.u("VideoFlowManager", "without next, refresh");
                i3rVar.v.f();
            }
        }
    }

    public static void f2(i3r i3rVar, Integer num) {
        int i = 1;
        i3rVar.getClass();
        if (num.intValue() == 1) {
            sg.bigo.live.bigostat.info.stat.w y2 = c70.y(sg.bigo.live.bigostat.info.stat.u.w());
            if (y2 != null) {
                y2.p5 = (byte) 1;
            }
            i3rVar.S2(227);
        } else {
            sg.bigo.live.bigostat.info.stat.w y3 = c70.y(sg.bigo.live.bigostat.info.stat.u.w());
            if (y3 != null) {
                y3.r5 = (byte) 1;
            }
            i3rVar.S2(228);
        }
        if (i3rVar.y.m1() || i3rVar.w == null || i3rVar.v == null || i3rVar.l == null) {
            return;
        }
        int i2 = gn0.u;
        if (!sph.a()) {
            pkp.w(c8m.d(C2433R.string.cxg), 0);
            return;
        }
        MaterialDialog.y yVar = new MaterialDialog.y(i3rVar.y);
        yVar.N(c8m.d(C2433R.string.aix));
        yVar.a(c8m.d(C2433R.string.aiw));
        yVar.H(C2433R.string.aip);
        yVar.A(C2433R.string.aio);
        yVar.F(new fll(i3rVar, num));
        yVar.E(new iv1(i));
        yVar.y().show();
    }

    static void m2(i3r i3rVar) {
        i3rVar.Q2();
        i3rVar.H.x(0);
        i3rVar.H.v();
    }

    static void n2(i3r i3rVar) {
        yef yefVar = i3rVar.H;
        if (yefVar != null) {
            yefVar.a();
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void C1(VideoDetailDataSource.DetailData detailData) {
        VideoPost V0;
        sg.bigo.live.community.mediashare.detail.w wVar = this.k;
        final long h = (wVar == null || (V0 = wVar.V0(detailData.postId)) == null) ? 0L : V0.h();
        final long j = detailData.postId;
        final Uid uid = detailData.postUid;
        final String str = detailData.dispatchId;
        final String str2 = detailData.orderId;
        final long j2 = detailData.tagId;
        final String str3 = detailData.tagName;
        final boolean z2 = detailData.isHastag;
        final boolean z3 = detailData.isStarFollowFriend;
        final long j3 = detailData.discoverChannelId;
        final long j4 = detailData.discoverCountryId;
        final boolean z4 = detailData.isRecommendByMe;
        final long j5 = detailData.searchLogId;
        AppExecutors.g().j().execute(new Runnable() { // from class: video.like.h3r
            @Override // java.lang.Runnable
            public final void run() {
                i3r.Z1(i3r.this, j, uid, str, str2, j2, str3, z2, z3, h, j3, j4, z4, j5);
            }
        });
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void D1(int i, int i2) {
        if (i <= 0) {
            return;
        }
        if (this.r0 == null) {
            this.r0 = zgn.v();
        }
        long j = i;
        this.r0.y(j);
        if (i >= 5000) {
            this.r0.z(this.d.Z());
            nr4.z(ix7.y(), "event_valid_play");
            if (this.d.Z() == 32) {
                nr4.z(ix7.y(), "event_valid_play_hot");
            }
        }
        Bundle bundle = new Bundle();
        bundle.putLong("param_play_duration", j);
        ix7.y().x(bundle, "event_play_duration");
        if (i2 <= i) {
            nr4.z(ix7.y(), "event_complete_play");
            if (this.d.Z() == 32) {
                nr4.z(ix7.y(), "event_complete_play_hot");
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void F1() {
        sg.bigo.live.bigostat.info.stat.u w2 = sg.bigo.live.bigostat.info.stat.u.w();
        int f = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f();
        int gk = this.d.gk();
        sg.bigo.live.bigostat.info.stat.w u2 = w2.u(f);
        if (u2 != null) {
            u2.l1 = gk;
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void I() {
        super.I();
        if (y() == null) {
            return;
        }
        r0r.e().s(1);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void J1(h65 h65Var, VideoDetailDataSource.DetailData detailData) {
        h65Var.A0(this.d.Z(), this.d.gk(), this.d.Jk(), "", detailData, "", 0, false);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.qfr
    public final BigoVideoDetail K() {
        BigoVideoDetail K = super.K();
        K.fromList = sg.bigo.live.bigostat.info.stat.u.a(sg.bigo.live.bigostat.info.stat.u.c(this.d.Z()), -1, false);
        return K;
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void K1(boolean z2, boolean z3) {
        if (this.y.m1()) {
            return;
        }
        this.Y = !z2;
        super.K1(z2, false);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void M(Bundle bundle) {
        CompatBaseActivity compatBaseActivity;
        super.M(bundle);
        sg.bigo.live.community.mediashare.puller.s0<VideoSimpleItem> x1 = x1();
        if (x1 instanceof sg.bigo.live.community.mediashare.puller.m0) {
            x1.l0(new a2r(ExposedVideoType.VIDEO_FLOW));
        }
        x85 x85Var = new x85(this.y, this.k, new v());
        this.L = x85Var;
        x85Var.L(this.c);
        this.W = "3";
        this.V = 1;
        P2();
        if (this.d != null && this.c != null && (compatBaseActivity = this.y) != null && !compatBaseActivity.m1()) {
            int i = 3;
            this.d.ok().v(this.c, new fv1(this, i));
            this.d.mk().v(this.c, new gv1(this, i));
        }
        VideoDetailViewModelImpl videoDetailViewModelImpl = this.d;
        if (videoDetailViewModelImpl != null && this.c != null && this.y != null) {
            videoDetailViewModelImpl.zk().v(this.c, new ev1(this, 1));
        }
        bxd bxdVar = this.c;
        if (bxdVar != null) {
            bxdVar.getLifecycle();
        }
        this.f.i1(t());
        aha ahaVar = this.f;
        this.d.getClass();
        this.d.getClass();
        ahaVar.S8(-1);
        qdp.y(new u());
        bda bdaVar = this.u;
        if (bdaVar != null) {
            bdaVar.D(this);
            bdaVar.a(this);
            sg.bigo.live.community.mediashare.detail.w wVar = this.k;
            if (wVar instanceof gwq) {
                bdaVar.v(wVar);
            }
            bdaVar.Y0(new zf(this));
        }
        M2();
        z2r z2rVar = this.j0;
        ay3 ay3Var = this.i0;
        ay3Var.y(z2rVar);
        ay3Var.x();
        p0g z2 = a.z.z(this.y);
        this.c0 = z2;
        LiveDataTransformHelper.v(z2.P2()).observe(this.c, new a());
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void M1(int i) {
        if (a9r.z(this.y)) {
            hrp.u("VideoFlowManager", "showErrorMsg in pip, do not show error dialog.");
            N2(true);
            return;
        }
        try {
            this.y.Pi(0, i, C2433R.string.d14, 0, false, false, new j3r(this), null);
        } catch (MaterialDialog.DialogException e) {
            hrp.x("VideoFlowManager", "showErrorDialog failed : " + e.getMessage());
        }
    }

    @Override // video.like.yr3
    public final void N() {
        ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this.n0, "language_change");
        ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this.o0, "key_quick_reg_dialog_show", "key_quick_reg_dialog_hide");
        if (this.d.Z() == 35) {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this.p0, "local_event_remove_friend");
        }
        try {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this.g0, "video.like.action.NOTIFY_KANKAN_VIDEO_DELETED", "video.like.action.NOTIFY_ADD_FOLLOW", "video.like.action.NOTIFY_ADD_FOLLOW_REQUESTED", "video.like.action.NOTIFY_DELETE_FOLLOW", "video.like.action.NOTIFY_RECEIVE_VIDEO_REWARD", "video.like.action.NOTIFY_WEB_REPORT_DONE");
        } catch (Exception unused) {
        }
        ShareFriendsBiz.f7508x.getClass();
        ShareFriendsBiz.z.z().b();
    }

    @Override // video.like.yr3
    public final void O() {
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void O1(boolean z2, boolean z3) {
        super.O1(z2, z3);
        Q2();
        this.H.x(z2 ? 0 : 8);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void P() {
        super.P();
        if (this.y != null) {
            moa moaVar = this.f21457x;
            ama component = moaVar.getComponent();
            sfa componentHelp = moaVar.getComponentHelp();
            if (component != null && componentHelp != null) {
                qh3 z2 = componentHelp.z();
                yga ygaVar = (yga) component.z(yga.class);
                if (ygaVar != null) {
                    ygaVar.m7();
                }
                O2(component, z2, yga.class, this.y);
                O2(component, z2, sg.bigo.live.community.mediashare.detail.component.share.panel.z.class, this.y);
                O2(component, z2, wfb.class, this.y);
                O2(component, z2, sg.bigo.live.community.mediashare.detail.component.share.list.z.class, this.y);
                O2(component, z2, fra.class, this.y);
                O2(component, z2, sg.bigo.live.community.mediashare.detail.component.deeplink.z.class, this.y);
                O2(component, z2, aha.class, this.y);
            }
        }
        yef yefVar = this.H;
        if (yefVar != null) {
            yefVar.y();
        }
        this.i0.w();
    }

    @Override // video.like.yr3
    public final void Q() {
        ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this.n0);
        ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this.o0);
        if (this.d.Z() == 35) {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this.p0);
        }
        try {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this.g0);
        } catch (Exception unused) {
        }
    }

    @Override // video.like.yr3
    public final boolean T(int i, KeyEvent keyEvent) {
        if (this.k.l1(i) || this.f.A8(i)) {
            return true;
        }
        if (this.c != null && i == 4 && Y0(false)) {
            return true;
        }
        d6b d6bVar = (d6b) gw1.y(d6b.class);
        return d6bVar != null && d6bVar.B(this.y, i, "");
    }

    @Override // video.like.yr3
    public final void U() {
        if (pgm.z) {
            return;
        }
        sg.bigo.live.pref.z.x().l.a(true);
        P1();
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void W0() {
        super.W0();
        this.j.k(new c());
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void X() {
        h65 h65Var;
        sg.bigo.live.community.mediashare.detail.model.y yVar;
        super.X();
        if (video.like.z.x() == 13 || video.like.z.x() == 20) {
            sg.bigo.live.bigostat.info.stat.u.w().d(sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f(), 52);
            r0r.e().H(d1());
        }
        o0(video.like.z.x());
        Intrinsics.checkNotNullParameter(this, "feeder");
        sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().i(this);
        this.m0 = 0L;
        if (this.y.m1() && (yVar = this.w) != null) {
            yVar.n0();
        }
        if (this.l == null) {
            return;
        }
        yef yefVar = this.H;
        if (yefVar != null) {
            yefVar.u();
        }
        VideoDetailDataSource.DetailData e1 = e1();
        if (e1 == null || (h65Var = this.l) == null) {
            return;
        }
        int duration = h65Var.getDuration();
        int P0 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().P0();
        if (duration == -1 || P0 < 0) {
            return;
        }
        if (this.l.k()) {
            r0r.e().B(e1.postId);
        }
        if (uh.g()) {
            return;
        }
        r0r.e().g(e1.postId, duration, P0, this.V, this.W, 0, 0L, false, 0, false, e1.isRecommendByMe, e1.searchLogId);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final boolean X0() {
        yga ygaVar = (yga) this.f21457x.getComponent().z(yga.class);
        return ygaVar != null && ygaVar.X8();
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void Y() {
        super.Y();
        if (this.d.Z() == 32) {
            Intrinsics.checkNotNullParameter(this, "feeder");
            sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().k(this);
            int foruVideoCacheExtraCount = ABSettingsDelegate.INSTANCE.foruVideoCacheExtraCount();
            at4.y(foruVideoCacheExtraCount, "foruVideoCacheExtraCount ", "VideoPreloaderHelper");
            if (foruVideoCacheExtraCount > 0) {
                sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().n(false);
                sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().o();
            }
        } else {
            sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().k(this);
        }
        this.Y = false;
    }

    @Override // video.like.yr3
    public final void Z() {
        if (pgm.z) {
            sg.bigo.live.pref.z.x().l.a(true);
            P1();
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    protected final void b0() {
        sg.bigo.live.community.mediashare.detail.model.y yVar;
        super.b0();
        if (this.d.Z() == 35 || (yVar = this.w) == null) {
            return;
        }
        int K = yVar.K() + 1;
        new ArrayList();
        ArrayList arrayList = new ArrayList();
        VideoDetailDataSource.DetailData q = yVar.q(K);
        if (q != null) {
            Intrinsics.checkNotNull(q);
            arrayList.add(q);
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.l(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VideoDetailDataSource.DetailData detailData = (VideoDetailDataSource.DetailData) it.next();
            Intrinsics.checkNotNullParameter(detailData, "<this>");
            arrayList2.add(new td2(detailData.postId, detailData.videoUrl, detailData.dispatchId, detailData.labelIds, Integer.valueOf(detailData.postType), "", "", detailData.communityLabelEntry));
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt.l(arrayList2, 10));
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            arrayList3.add(Long.valueOf(((td2) it2.next()).w()));
        }
        hrp.u("VideoFlowCache", "saveCache index = " + K + ",postIds = " + arrayList3);
        me0.d(arrayList2, "video_flow_cache");
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final d65 c1() {
        return this.L;
    }

    @Override // video.like.yr3
    public final void d0(int i) {
        if (i != 1 && i != 5) {
            if (i != 0) {
                sg.bigo.live.pref.z.x().y3.a(true);
            }
        } else if (this.G == null) {
            mpf mpfVar = new mpf(this.c, t(), true, false);
            this.G = mpfVar;
            mpfVar.w(this.l0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // video.like.yr3
    public final void f0(ve1 ve1Var) {
        aha ahaVar;
        super.f0(ve1Var);
        yef yefVar = this.H;
        if (yefVar != null) {
            yefVar.a();
        }
        h65 h65Var = (h65) ve1Var;
        if (this.y == null || (ahaVar = (aha) this.f21457x.getComponent().z(aha.class)) == null) {
            return;
        }
        ahaVar.L7(h65Var);
    }

    @Override // video.like.eka
    public final int h() {
        return (this.d.Z() != 0 || this.d.gk() == 0) ? sg.bigo.live.bigostat.info.stat.u.a(sg.bigo.live.bigostat.info.stat.u.c(this.d.Z()), -1, false) : sg.bigo.live.bigostat.info.stat.u.a(this.d.gk(), -1, false);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void i0(ve1 ve1Var) {
        super.i0(ve1Var);
        if (this.f0 == null && r1()) {
            b bVar = new b();
            this.f0 = bVar;
            this.k.s1(bVar);
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    public final gfa i1() {
        return this.h0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final void j0(ve1 ve1Var) {
        VideoPost V0;
        int i = 1;
        super.j0(ve1Var);
        h65 h65Var = (h65) ve1Var;
        VideoDetailDataSource.DetailData n = h65Var.n();
        if (n != null) {
            VideoFlowCache.w(this.w.G(), n.postId);
            x(n.check_status);
            sg.bigo.live.bigostat.info.stat.u w2 = sg.bigo.live.bigostat.info.stat.u.w();
            int k1 = sg.bigo.live.community.mediashare.detail.newpage.v.k1();
            String str = n.orderId;
            sg.bigo.live.bigostat.info.stat.w u2 = w2.u(k1);
            if (u2 != null) {
                u2.g4 = str;
            }
            long postId = h65Var.getPostId();
            y.z zVar = sg.bigo.live.bigostat.info.stat.y.u;
            synchronized (sg.bigo.live.bigostat.info.stat.y.class) {
                sg.bigo.live.bigostat.info.stat.y.u.z(postId);
            }
            if (!TextUtils.isEmpty(n.videoUrl) && anh.c().g() && !this.j.G()) {
                Q2();
                this.H.x(0);
                this.H.v();
            }
            sg.bigo.live.community.mediashare.detail.model.y yVar = this.w;
            if (yVar != null && !yVar.Z() && !this.k0 && this.f != null) {
                qdp.y(new e9f(i, this, h65Var));
                this.k0 = true;
            }
        }
        sg.bigo.live.community.mediashare.detail.w wVar = this.k;
        if (wVar != null && (V0 = wVar.V0(h65Var.getPostId())) != null) {
            sg.bigo.live.bigostat.info.stat.u.w().K(V0, sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f());
            sg.bigo.live.bigostat.info.stat.u.w().J(sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().f(), V0.N());
        }
        fra fraVar = (fra) this.f21457x.getComponent().z(fra.class);
        if (fraVar != null) {
            fraVar.b();
        }
        ox7.v(11, "param_video_up_down_slide");
        if (this.d.Z() == 32) {
            sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().n(false);
            sg.bigo.live.community.mediashare.sdkvideoplayer.u.c().o();
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final ve1 k0(Bundle bundle) {
        return (ve1) ((h65) super.k0(bundle));
    }

    @Override // video.like.gzq.y
    public final gzq l() {
        return this.E;
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void m1() {
        this.b0 = 1;
    }

    @Override // video.like.yr3
    public final void n(int i) {
        this.d0 = i;
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void n1() {
        DetailFollowCardHelper.v.getClass();
        DetailFollowCardHelper.z.z().y(g1(), this.b0, y());
        this.b0++;
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    protected final void o(int i) {
        h65 h65Var = this.l;
        if (h65Var != null) {
            long postId = h65Var.getPostId();
            int duration = this.l.getDuration();
            int P0 = sg.bigo.live.community.mediashare.sdkvideoplayer.z.u().P0();
            int i2 = P0 == -1 ? 0 : P0;
            if (duration != -1 && i2 >= 0) {
                r0r e = r0r.e();
                if (this.l.k()) {
                    e.B(postId);
                }
                e.s(5);
                VideoDetailDataSource.DetailData e1 = e1();
                e.g(postId, duration, i2, this.V, this.W, -1, 0L, false, 0, false, e1 != null && e1.isRecommendByMe, e1 != null ? e1.searchLogId : 0L);
                e.P(postId, (byte) (i > 0 ? 1 : 2));
                e.O();
            }
        }
        this.W = i > 0 ? "1" : "0";
        this.V++;
        super.o(i);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v, video.like.yr3
    public final boolean q(MotionEvent motionEvent) {
        if (this.E.y(motionEvent)) {
            return true;
        }
        return super.q(motionEvent);
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    public final void u1(int i, Intent intent) {
        UserInfoStruct userInfoStruct;
        boolean z2;
        if (i != -1 || intent == null) {
            userInfoStruct = null;
            z2 = false;
        } else {
            z2 = intent.getBooleanExtra("key_result_insert_chat", false);
            userInfoStruct = (UserInfoStruct) intent.getParcelableExtra("key_result_user_struct");
        }
        yga ygaVar = (yga) this.f21457x.getComponent().z(yga.class);
        if (ygaVar == null || !ygaVar.X8()) {
            bda bdaVar = this.u;
            if (bdaVar != null) {
                if (userInfoStruct != null) {
                    bdaVar.I(userInfoStruct, z2);
                    this.u.d();
                } else if (this.q0) {
                    bdaVar.d();
                }
            }
        } else if (userInfoStruct != null) {
            ygaVar.I(userInfoStruct, z2);
            ygaVar.d();
        } else if (this.q0) {
            ygaVar.d();
        }
        this.q0 = false;
    }

    @Override // video.like.kr0
    public final void v(int i, int i2, int i3, boolean z2) {
        if (sg.bigo.live.login.b.c(901, this.y)) {
            VisitorOperationCache.v(this.y, new k3r(this, z2, i, i2, i3));
        } else {
            R2(i, i2, i3, z2);
        }
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [video.like.a3r] */
    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final void v1(sg.bigo.live.community.mediashare.detail.newpage.b0 b0Var) {
        if (this.X == null) {
            this.X = new h65.z() { // from class: video.like.a3r
                @Override // video.like.h65.z
                public final void onLongPress(MotionEvent motionEvent) {
                    i3r.U1(i3r.this, motionEvent);
                }
            };
        }
        b0Var.l4(this.X);
        CompatBaseActivity compatBaseActivity = this.y;
        int i = DetailPageVideoSizeUtils.y;
        Intrinsics.checkNotNullParameter(compatBaseActivity, "<this>");
        int y2 = DetailPageVideoSizeUtils.y();
        if (y2 != 1 && y2 != 2 && y2 != 3) {
            throw new IllegalStateException(yh4.x(DetailPageVideoSizeUtils.y(), "unknown type "));
        }
        b0Var.m4(this.R.booleanValue());
        b0Var.o3(true);
    }

    @Override // video.like.eka
    public final boolean w() {
        return this.d.Z() == 1 || this.d.Z() == 32;
    }

    @Override // video.like.lfr
    public final void x(byte b2) {
        int i = VideoDetailDataSource.j;
        Q2();
    }

    @Override // video.like.eka
    public final boolean z() {
        return this.d.l() != -1;
    }

    @Override // sg.bigo.live.community.mediashare.detail.newpage.v
    protected final boolean z1() {
        return this.Z;
    }
}

~~~

### additional: video/like/tn7.java
~~~java
package video.like;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.bigostat.info.shortvideo.BigoVideoDetail;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;
import sg.bigo.live.community.mediashare.topic.EffectsTopicActivity;
import sg.bigo.live.database.utils.SenseArMaterialWrapper;
import sg.bigo.live.produce.edit.magicList.protocol.EffectInfo;
import sg.bigo.live.produce.edit.magicList.protocol.EffectList;
import sg.bigo.live.produce.record.sensear.SenseMeMaterial;
import sg.bigo.live.user.profile.ProfileConfigHelperKt;
import video.like.tn7;
import video.like.wvk;

@SourceDebugExtension({"SMAP\nFavouriteEffectsDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FavouriteEffectsDelegate.kt\nsg/bigo/live/user/profile/favorite/effect/FavouriteEffectsDelegate\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n1#2:220\n*E\n"})
/* loaded from: classes6.dex */
public final class tn7 extends jmc<sn7, y> {

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private final xu6 f19235x;

    @Nullable
    private final FragmentActivity y;

    @SourceDebugExtension({"SMAP\nFavouriteEffectsDelegate.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FavouriteEffectsDelegate.kt\nsg/bigo/live/user/profile/favorite/effect/FavouriteEffectsDelegate$Holder\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,219:1\n262#2,2:220\n1#3:222\n*S KotlinDebug\n*F\n+ 1 FavouriteEffectsDelegate.kt\nsg/bigo/live/user/profile/favorite/effect/FavouriteEffectsDelegate$Holder\n*L\n87#1:220,2\n*E\n"})
    public final class y extends RecyclerView.d0 {
        final /* synthetic */ tn7 y;

        @NotNull
        private final kcc z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull tn7 tn7Var, kcc binding) {
            super(binding.w());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.y = tn7Var;
            this.z = binding;
        }

        public static void M(y this$0, sn7 item) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.R(item);
            this$0.S(item);
        }

        public static void N(y this$0, sn7 item) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.R(item);
            this$0.S(item);
        }

        public static void O(y this$0, sn7 item) {
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(item, "$item");
            this$0.getClass();
            if (sg.bigo.live.produce.publish.i0.z().checkPublishing()) {
                pkp.z(C2433R.string.ef9, 0);
            } else {
                sg.bigo.live.bigostat.info.shortvideo.y.C(Byte.valueOf(BigoVideoDetail.SHARE_CHANNEL_TWITTER_MSG), "record_source");
                if (item.x() == 9) {
                    AppExecutors.g().a(TaskType.IO, new y03(item.z(), 1));
                    SenseArMaterialWrapper z = item.z();
                    tn7 tn7Var = this$0.y;
                    new yuf(tn7Var.e()).D(z, null, false, new xn7(z, tn7Var), new yn7());
                } else {
                    pkp.z(C2433R.string.f4l, 0);
                }
                auk.c().i();
            }
            this$0.S(item);
        }

        private final void R(sn7 sn7Var) {
            Iterable<?> iterable;
            int[] iArr;
            FragmentActivity e = this.y.e();
            if (e != null) {
                EffectList effectList = new EffectList();
                uwc y = uwc.y(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                Iterable<?> iterable2 = sn7Var.z().modelIds;
                if (iterable2 == null) {
                    iterable2 = EmptyList.INSTANCE;
                }
                Pair pair = new Pair("modelId", y.z(iterable2));
                Pair pair2 = new Pair("postCnt", String.valueOf(sn7Var.y()));
                Pair pair3 = new Pair("groupId", String.valueOf(sn7Var.z().groupId));
                SenseMeMaterial senseMeMaterial = sn7Var.z().f7948material;
                String str = senseMeMaterial != null ? senseMeMaterial.materialFileId : null;
                if (str == null) {
                    str = "";
                }
                Pair pair4 = new Pair("materialFileId", str);
                Pair pair5 = new Pair("type", String.valueOf(sn7Var.z().type));
                uwc y2 = uwc.y(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
                List<Integer> childrenIds = sn7Var.z().getChildrenIds();
                if (childrenIds == null) {
                    childrenIds = EmptyList.INSTANCE;
                }
                Pair pair6 = new Pair("children_ids", y2.z(childrenIds));
                Pair pair7 = new Pair("videoUrl", sn7Var.z().videoUrl);
                Pair pair8 = new Pair("senseArId", String.valueOf(sn7Var.z().id));
                Pair pair9 = new Pair("shrinkRadio", String.valueOf((int) sn7Var.z().shrinkRadio));
                Pair pair10 = new Pair("thumbnail", sn7Var.z().thumbnail);
                Pair pair11 = new Pair("topicIcon", sn7Var.z().thumbnail);
                SenseMeMaterial senseMeMaterial2 = sn7Var.z().f7948material;
                Pair pair12 = new Pair("requestId", senseMeMaterial2 != null ? senseMeMaterial2.requestId : null);
                Pair pair13 = new Pair("modelType", String.valueOf(sn7Var.z().faceDetectionConfig.getFaceDetectionPointModel()));
                Pair pair14 = new Pair("faceRecog", sn7Var.z().faceDetectionConfig.getEnableFaceDetection() ? "1" : "");
                Pair pair15 = new Pair("version", String.valueOf(sn7Var.z().version));
                Pair pair16 = new Pair("apilevel", String.valueOf(sn7Var.z().apiLevel));
                SenseMeMaterial senseMeMaterial3 = sn7Var.z().f7948material;
                Pair pair17 = new Pair("materials", senseMeMaterial3 != null ? senseMeMaterial3.materials : null);
                Pair pair18 = new Pair("parent_id", String.valueOf(sn7Var.z().getParentId()));
                Pair pair19 = new Pair("name", sn7Var.z().name);
                Pair pair20 = new Pair(ki1.KEY_MAGIC_HASH_TAG, sn7Var.z().hashTag);
                Pair pair21 = new Pair("descriptionText", sn7Var.z().description);
                Pair pair22 = new Pair("subType", String.valueOf(sn7Var.z().type));
                Pair pair23 = new Pair("aggregate_type", String.valueOf(sn7Var.z().getAggregateType()));
                uwc y3 = uwc.y(";");
                SenseMeMaterial senseMeMaterial4 = sn7Var.z().f7948material;
                if (senseMeMaterial4 == null || (iArr = senseMeMaterial4.triggerActionIds) == null || (iterable = kotlin.collections.v.l0(iArr)) == null) {
                    iterable = EmptyList.INSTANCE;
                }
                HashMap a = kotlin.collections.r.a(pair, pair2, pair3, pair4, pair5, pair6, pair7, pair8, pair9, pair10, pair11, pair12, pair13, pair14, pair15, pair16, pair17, pair18, pair19, pair20, pair21, pair22, pair23, new Pair("actionIds", y3.z(iterable)));
                List<EffectInfo> list = effectList.dataList;
                EffectInfo effectInfo = new EffectInfo();
                effectInfo.dataMap = a;
                list.add(effectInfo);
                EffectsTopicActivity.Pj(e, r82.z(new Pair("key_effects_map", kotlin.collections.r.a(new Pair(Integer.valueOf(sn7Var.x()), effectList))), new Pair("key_top_topic_TYPE", Integer.valueOf(sn7Var.x())), new Pair("key_top_topic_id", Long.valueOf(sn7Var.z().id))));
            }
        }

        private final void S(sn7 sn7Var) {
            wvk.z.getClass();
            wvk z = wvk.z.z(254);
            z.z(true, this.y.e(), null);
            fva.z(sn7Var.z().id, z.with(BigoVideoTopicAction.KEY_EFFECT_TYPE, (Object) Integer.valueOf(sn7Var.x())), "effect_id");
        }

        public final void Q(@NotNull final sn7 item) {
            Intrinsics.checkNotNullParameter(item, "item");
            kcc kccVar = this.z;
            kccVar.w.setImageUrl(item.z().thumbnail);
            kccVar.u.setText(item.z().name);
            int x2 = item.x();
            kccVar.b.setText(x2 != 9 ? x2 != 10 ? x2 != 17 ? "" : oqh.a(C2433R.string.b6y, new Object[0]) : oqh.a(C2433R.string.b76, new Object[0]) : oqh.a(C2433R.string.b75, new Object[0]));
            kccVar.v.setText(oqh.a(C2433R.string.a07, iu1.w(item.y())));
            ImageView ivEffectRecord = kccVar.f15278x;
            Intrinsics.checkNotNullExpressionValue(ivEffectRecord, "ivEffectRecord");
            this.y.getClass();
            ivEffectRecord.setVisibility((y0d.U() || ProfileConfigHelperKt.b()) ? false : true ? 0 : 8);
            kccVar.f15278x.setOnClickListener(new un7(this, item, 0));
            kccVar.y.setOnClickListener(new vn7(this, item, 0));
            kccVar.w().setOnClickListener(new View.OnClickListener() { // from class: video.like.wn7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    tn7.y.M(tn7.y.this, item);
                }
            });
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    public tn7(@Nullable FragmentActivity fragmentActivity) {
        this.y = fragmentActivity;
        this.f19235x = fragmentActivity != null ? new xu6(fragmentActivity) : null;
    }

    @Nullable
    public final FragmentActivity e() {
        return this.y;
    }

    @Override // video.like.jmc
    public final y v(Context context, ViewGroup viewGroup) {
        kcc inflate = kcc.inflate(bb0.x(context, "context", viewGroup, "parent"), viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new y(this, inflate);
    }

    @Override // video.like.jmc
    public final void x(y yVar, sn7 sn7Var) {
        y holder = yVar;
        sn7 item = sn7Var;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.Q(item);
    }
}

~~~

### additional: welog/effect/FetchVolcEffectConfig$ResourceItem.java
~~~java
package welog.effect;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.e0;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import video.like.vq7;
import video.like.wq7;
import video.like.zyj;

/* loaded from: classes2.dex */
public final class FetchVolcEffectConfig$ResourceItem extends GeneratedMessageLite<FetchVolcEffectConfig$ResourceItem, z> implements vq7 {
    public static final int BUILTINICON_FIELD_NUMBER = 6;
    public static final int BUILTINVIDEO_FIELD_NUMBER = 8;
    public static final int DEFAULTON_FIELD_NUMBER = 12;
    private static final FetchVolcEffectConfig$ResourceItem DEFAULT_INSTANCE;
    public static final int EXTRA_FIELD_NUMBER = 15;
    public static final int ICONURL_FIELD_NUMBER = 5;
    public static final int MD5_FIELD_NUMBER = 9;
    public static final int ONLINE_FIELD_NUMBER = 11;
    public static final int PARAM_FIELD_NUMBER = 14;
    private static volatile zyj<FetchVolcEffectConfig$ResourceItem> PARSER = null;
    public static final int RELATIVEPATH_FIELD_NUMBER = 10;
    public static final int REQUIREMENTS_FIELD_NUMBER = 16;
    public static final int RESOURCEURL_FIELD_NUMBER = 17;
    public static final int SUBITEMS_FIELD_NUMBER = 13;
    public static final int SUBTITLE_FIELD_NUMBER = 4;
    public static final int TIPS_FIELD_NUMBER = 3;
    public static final int TITLE_FIELD_NUMBER = 2;
    public static final int VIDEOURL_FIELD_NUMBER = 7;
    public static final int VOLCEFFECTID_FIELD_NUMBER = 1;
    private int defaultOn_;
    private int online_;
    private long volcEffectId_;
    private MapFieldLite<String, String> param_ = MapFieldLite.emptyMapField();
    private MapFieldLite<String, String> extra_ = MapFieldLite.emptyMapField();
    private String title_ = "";
    private String tips_ = "";
    private String subTitle_ = "";
    private String iconUrl_ = "";
    private String builtInIcon_ = "";
    private String videoUrl_ = "";
    private String builtInVideo_ = "";
    private String md5_ = "";
    private String relativePath_ = "";
    private Internal.ProtobufList<FetchVolcEffectConfig$ResourceItem> subItems_ = GeneratedMessageLite.emptyProtobufList();
    private Internal.ProtobufList<FetchVolcEffectConfig$ResourceRequirement> requirements_ = GeneratedMessageLite.emptyProtobufList();
    private String resourceUrl_ = "";

    private static final class x {
        static final e0<String, String> z;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            z = e0.newDefaultInstance(fieldType, "", fieldType, "");
        }
    }

    private static final class y {
        static final e0<String, String> z;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            z = e0.newDefaultInstance(fieldType, "", fieldType, "");
        }
    }

    public static final class z extends GeneratedMessageLite.y<FetchVolcEffectConfig$ResourceItem, z> implements vq7 {
        private z() {
            super(FetchVolcEffectConfig$ResourceItem.DEFAULT_INSTANCE);
        }

        /* synthetic */ z(int i) {
            this();
        }
    }

    static {
        FetchVolcEffectConfig$ResourceItem fetchVolcEffectConfig$ResourceItem = new FetchVolcEffectConfig$ResourceItem();
        DEFAULT_INSTANCE = fetchVolcEffectConfig$ResourceItem;
        GeneratedMessageLite.registerDefaultInstance(FetchVolcEffectConfig$ResourceItem.class, fetchVolcEffectConfig$ResourceItem);
    }

    private FetchVolcEffectConfig$ResourceItem() {
    }

    private void addAllRequirements(Iterable<? extends FetchVolcEffectConfig$ResourceRequirement> iterable) {
        ensureRequirementsIsMutable();
        com.google.protobuf.z.addAll((Iterable) iterable, (List) this.requirements_);
    }

    private void addAllSubItems(Iterable<? extends FetchVolcEffectConfig$ResourceItem> iterable) {
        ensureSubItemsIsMutable();
        com.google.protobuf.z.addAll((Iterable) iterable, (List) this.subItems_);
    }

    private void addRequirements(int i, FetchVolcEffectConfig$ResourceRequirement fetchVolcEffectConfig$ResourceRequirement) {
        fetchVolcEffectConfig$ResourceRequirement.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.add(i, fetchVolcEffectConfig$ResourceRequirement);
    }

    private void addRequirements(FetchVolcEffectConfig$ResourceRequirement fetchVolcEffectConfig$ResourceRequirement) {
        fetchVolcEffectConfig$ResourceRequirement.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.add(fetchVolcEffectConfig$ResourceRequirement);
    }

    private void addSubItems(int i, FetchVolcEffectConfig$ResourceItem fetchVolcEffectConfig$ResourceItem) {
        fetchVolcEffectConfig$ResourceItem.getClass();
        ensureSubItemsIsMutable();
        this.subItems_.add(i, fetchVolcEffectConfig$ResourceItem);
    }

    private void addSubItems(FetchVolcEffectConfig$ResourceItem fetchVolcEffectConfig$ResourceItem) {
        fetchVolcEffectConfig$ResourceItem.getClass();
        ensureSubItemsIsMutable();
        this.subItems_.add(fetchVolcEffectConfig$ResourceItem);
    }

    private void clearBuiltInIcon() {
        this.builtInIcon_ = getDefaultInstance().getBuiltInIcon();
    }

    private void clearBuiltInVideo() {
        this.builtInVideo_ = getDefaultInstance().getBuiltInVideo();
    }

    private void clearDefaultOn() {
        this.defaultOn_ = 0;
    }

    private void clearIconUrl() {
        this.iconUrl_ = getDefaultInstance().getIconUrl();
    }

    private void clearMd5() {
        this.md5_ = getDefaultInstance().getMd5();
    }

    private void clearOnline() {
        this.online_ = 0;
    }

    private void clearRelativePath() {
        this.relativePath_ = getDefaultInstance().getRelativePath();
    }

    private void clearRequirements() {
        this.requirements_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void clearResourceUrl() {
        this.resourceUrl_ = getDefaultInstance().getResourceUrl();
    }

    private void clearSubItems() {
        this.subItems_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void clearSubTitle() {
        this.subTitle_ = getDefaultInstance().getSubTitle();
    }

    private void clearTips() {
        this.tips_ = getDefaultInstance().getTips();
    }

    private void clearTitle() {
        this.title_ = getDefaultInstance().getTitle();
    }

    private void clearVideoUrl() {
        this.videoUrl_ = getDefaultInstance().getVideoUrl();
    }

    private void clearVolcEffectId() {
        this.volcEffectId_ = 0L;
    }

    private void ensureRequirementsIsMutable() {
        Internal.ProtobufList<FetchVolcEffectConfig$ResourceRequirement> protobufList = this.requirements_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.requirements_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    private void ensureSubItemsIsMutable() {
        Internal.ProtobufList<FetchVolcEffectConfig$ResourceItem> protobufList = this.subItems_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.subItems_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static FetchVolcEffectConfig$ResourceItem getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private Map<String, String> getMutableExtraMap() {
        return internalGetMutableExtra();
    }

    private Map<String, String> getMutableParamMap() {
        return internalGetMutableParam();
    }

    private MapFieldLite<String, String> internalGetExtra() {
        return this.extra_;
    }

    private MapFieldLite<String, String> internalGetMutableExtra() {
        if (!this.extra_.isMutable()) {
            this.extra_ = this.extra_.mutableCopy();
        }
        return this.extra_;
    }

    private MapFieldLite<String, String> internalGetMutableParam() {
        if (!this.param_.isMutable()) {
            this.param_ = this.param_.mutableCopy();
        }
        return this.param_;
    }

    private MapFieldLite<String, String> internalGetParam() {
        return this.param_;
    }

    public static z newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static z newBuilder(FetchVolcEffectConfig$ResourceItem fetchVolcEffectConfig$ResourceItem) {
        return DEFAULT_INSTANCE.createBuilder(fetchVolcEffectConfig$ResourceItem);
    }

    public static FetchVolcEffectConfig$ResourceItem parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FetchVolcEffectConfig$ResourceItem parseDelimitedFrom(InputStream inputStream, com.google.protobuf.h hVar) throws IOException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, hVar);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(ByteString byteString, com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, hVar);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(com.google.protobuf.b bVar) throws IOException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bVar);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(com.google.protobuf.b bVar, com.google.protobuf.h hVar) throws IOException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bVar, hVar);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(InputStream inputStream) throws IOException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(InputStream inputStream, com.google.protobuf.h hVar) throws IOException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, hVar);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(ByteBuffer byteBuffer, com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, hVar);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static FetchVolcEffectConfig$ResourceItem parseFrom(byte[] bArr, com.google.protobuf.h hVar) throws InvalidProtocolBufferException {
        return (FetchVolcEffectConfig$ResourceItem) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, hVar);
    }

    public static zyj<FetchVolcEffectConfig$ResourceItem> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void removeRequirements(int i) {
        ensureRequirementsIsMutable();
        this.requirements_.remove(i);
    }

    private void removeSubItems(int i) {
        ensureSubItemsIsMutable();
        this.subItems_.remove(i);
    }

    private void setBuiltInIcon(String str) {
        str.getClass();
        this.builtInIcon_ = str;
    }

    private void setBuiltInIconBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.builtInIcon_ = byteString.toStringUtf8();
    }

    private void setBuiltInVideo(String str) {
        str.getClass();
        this.builtInVideo_ = str;
    }

    private void setBuiltInVideoBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.builtInVideo_ = byteString.toStringUtf8();
    }

    private void setDefaultOn(int i) {
        this.defaultOn_ = i;
    }

    private void setIconUrl(String str) {
        str.getClass();
        this.iconUrl_ = str;
    }

    private void setIconUrlBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.iconUrl_ = byteString.toStringUtf8();
    }

    private void setMd5(String str) {
        str.getClass();
        this.md5_ = str;
    }

    private void setMd5Bytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.md5_ = byteString.toStringUtf8();
    }

    private void setOnline(int i) {
        this.online_ = i;
    }

    private void setRelativePath(String str) {
        str.getClass();
        this.relativePath_ = str;
    }

    private void setRelativePathBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.relativePath_ = byteString.toStringUtf8();
    }

    private void setRequirements(int i, FetchVolcEffectConfig$ResourceRequirement fetchVolcEffectConfig$ResourceRequirement) {
        fetchVolcEffectConfig$ResourceRequirement.getClass();
        ensureRequirementsIsMutable();
        this.requirements_.set(i, fetchVolcEffectConfig$ResourceRequirement);
    }

    private void setResourceUrl(String str) {
        str.getClass();
        this.resourceUrl_ = str;
    }

    private void setResourceUrlBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.resourceUrl_ = byteString.toStringUtf8();
    }

    private void setSubItems(int i, FetchVolcEffectConfig$ResourceItem fetchVolcEffectConfig$ResourceItem) {
        fetchVolcEffectConfig$ResourceItem.getClass();
        ensureSubItemsIsMutable();
        this.subItems_.set(i, fetchVolcEffectConfig$ResourceItem);
    }

    private void setSubTitle(String str) {
        str.getClass();
        this.subTitle_ = str;
    }

    private void setSubTitleBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.subTitle_ = byteString.toStringUtf8();
    }

    private void setTips(String str) {
        str.getClass();
        this.tips_ = str;
    }

    private void setTipsBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.tips_ = byteString.toStringUtf8();
    }

    private void setTitle(String str) {
        str.getClass();
        this.title_ = str;
    }

    private void setTitleBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.title_ = byteString.toStringUtf8();
    }

    private void setVideoUrl(String str) {
        str.getClass();
        this.videoUrl_ = str;
    }

    private void setVideoUrlBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.videoUrl_ = byteString.toStringUtf8();
    }

    private void setVolcEffectId(long j) {
        this.volcEffectId_ = j;
    }

    public boolean containsExtra(String str) {
        str.getClass();
        return internalGetExtra().containsKey(str);
    }

    public boolean containsParam(String str) {
        str.getClass();
        return internalGetParam().containsKey(str);
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        int i = 0;
        switch (f.z[methodToInvoke.ordinal()]) {
            case 1:
                return new FetchVolcEffectConfig$ResourceItem();
            case 2:
                return new z(i);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0011\u0000\u0000\u0001\u0011\u0011\u0002\u0002\u0000\u0001\u0003\u0002Ȉ\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006Ȉ\u0007Ȉ\bȈ\tȈ\nȈ\u000b\u0004\f\u0004\r\u001b\u000e2\u000f2\u0010\u001b\u0011Ȉ", new Object[]{"volcEffectId_", "title_", "tips_", "subTitle_", "iconUrl_", "builtInIcon_", "videoUrl_", "builtInVideo_", "md5_", "relativePath_", "online_", "defaultOn_", "subItems_", FetchVolcEffectConfig$ResourceItem.class, "param_", x.z, "extra_", y.z, "requirements_", FetchVolcEffectConfig$ResourceRequirement.class, "resourceUrl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                zyj<FetchVolcEffectConfig$ResourceItem> zyjVar = PARSER;
                if (zyjVar == null) {
                    synchronized (FetchVolcEffectConfig$ResourceItem.class) {
                        try {
                            zyjVar = PARSER;
                            if (zyjVar == null) {
                                zyjVar = new GeneratedMessageLite.x<>(DEFAULT_INSTANCE);
                                PARSER = zyjVar;
                            }
                        } finally {
                        }
                    }
                }
                return zyjVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public String getBuiltInIcon() {
        return this.builtInIcon_;
    }

    public ByteString getBuiltInIconBytes() {
        return ByteString.copyFromUtf8(this.builtInIcon_);
    }

    public String getBuiltInVideo() {
        return this.builtInVideo_;
    }

    public ByteString getBuiltInVideoBytes() {
        return ByteString.copyFromUtf8(this.builtInVideo_);
    }

    public int getDefaultOn() {
        return this.defaultOn_;
    }

    @Deprecated
    public Map<String, String> getExtra() {
        return getExtraMap();
    }

    public int getExtraCount() {
        return internalGetExtra().size();
    }

    public Map<String, String> getExtraMap() {
        return DesugarCollections.unmodifiableMap(internalGetExtra());
    }

    public String getExtraOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> internalGetExtra = internalGetExtra();
        return internalGetExtra.containsKey(str) ? internalGetExtra.get(str) : str2;
    }

    public String getExtraOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> internalGetExtra = internalGetExtra();
        if (internalGetExtra.containsKey(str)) {
            return internalGetExtra.get(str);
        }
        throw new IllegalArgumentException();
    }

    public String getIconUrl() {
        return this.iconUrl_;
    }

    public ByteString getIconUrlBytes() {
        return ByteString.copyFromUtf8(this.iconUrl_);
    }

    public String getMd5() {
        return this.md5_;
    }

    public ByteString getMd5Bytes() {
        return ByteString.copyFromUtf8(this.md5_);
    }

    public int getOnline() {
        return this.online_;
    }

    @Deprecated
    public Map<String, String> getParam() {
        return getParamMap();
    }

    public int getParamCount() {
        return internalGetParam().size();
    }

    public Map<String, String> getParamMap() {
        return DesugarCollections.unmodifiableMap(internalGetParam());
    }

    public String getParamOrDefault(String str, String str2) {
        str.getClass();
        MapFieldLite<String, String> internalGetParam = internalGetParam();
        return internalGetParam.containsKey(str) ? internalGetParam.get(str) : str2;
    }

    public String getParamOrThrow(String str) {
        str.getClass();
        MapFieldLite<String, String> internalGetParam = internalGetParam();
        if (internalGetParam.containsKey(str)) {
            return internalGetParam.get(str);
        }
        throw new IllegalArgumentException();
    }

    public String getRelativePath() {
        return this.relativePath_;
    }

    public ByteString getRelativePathBytes() {
        return ByteString.copyFromUtf8(this.relativePath_);
    }

    public FetchVolcEffectConfig$ResourceRequirement getRequirements(int i) {
        return this.requirements_.get(i);
    }

    public int getRequirementsCount() {
        return this.requirements_.size();
    }

    public List<FetchVolcEffectConfig$ResourceRequirement> getRequirementsList() {
        return this.requirements_;
    }

    public wq7 getRequirementsOrBuilder(int i) {
        return this.requirements_.get(i);
    }

    public List<? extends wq7> getRequirementsOrBuilderList() {
        return this.requirements_;
    }

    public String getResourceUrl() {
        return this.resourceUrl_;
    }

    public ByteString getResourceUrlBytes() {
        return ByteString.copyFromUtf8(this.resourceUrl_);
    }

    public FetchVolcEffectConfig$ResourceItem getSubItems(int i) {
        return this.subItems_.get(i);
    }

    public int getSubItemsCount() {
        return this.subItems_.size();
    }

    public List<FetchVolcEffectConfig$ResourceItem> getSubItemsList() {
        return this.subItems_;
    }

    public vq7 getSubItemsOrBuilder(int i) {
        return this.subItems_.get(i);
    }

    public List<? extends vq7> getSubItemsOrBuilderList() {
        return this.subItems_;
    }

    public String getSubTitle() {
        return this.subTitle_;
    }

    public ByteString getSubTitleBytes() {
        return ByteString.copyFromUtf8(this.subTitle_);
    }

    public String getTips() {
        return this.tips_;
    }

    public ByteString getTipsBytes() {
        return ByteString.copyFromUtf8(this.tips_);
    }

    public String getTitle() {
        return this.title_;
    }

    public ByteString getTitleBytes() {
        return ByteString.copyFromUtf8(this.title_);
    }

    public String getVideoUrl() {
        return this.videoUrl_;
    }

    public ByteString getVideoUrlBytes() {
        return ByteString.copyFromUtf8(this.videoUrl_);
    }

    public long getVolcEffectId() {
        return this.volcEffectId_;
    }
}

~~~

### additional: welog/video_front/GetFavoriteVideoList$VideoPost.java
~~~java
package welog.video_front;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.b;
import com.google.protobuf.e0;
import com.google.protobuf.h;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import video.like.a19;
import video.like.zyj;

/* loaded from: classes2.dex */
public final class GetFavoriteVideoList$VideoPost extends GeneratedMessageLite<GetFavoriteVideoList$VideoPost, z> implements a19 {
    public static final int CHECK_STATUS_FIELD_NUMBER = 20;
    public static final int COMMENT_COUNT_FIELD_NUMBER = 7;
    private static final GetFavoriteVideoList$VideoPost DEFAULT_INSTANCE;
    public static final int INT_ATTR_FIELD_NUMBER = 19;
    public static final int LIKEID_BY_GETTER_FIELD_NUMBER = 9;
    public static final int LIKE_COUNT_FIELD_NUMBER = 6;
    public static final int MSG_TEXT_FIELD_NUMBER = 10;
    public static final int NICK_NAME_FIELD_NUMBER = 3;
    public static final int OPTION_DATA_FIELD_NUMBER = 14;
    private static volatile zyj<GetFavoriteVideoList$VideoPost> PARSER = null;
    public static final int PLAY_COUNT_FIELD_NUMBER = 8;
    public static final int POSTER_UID_FIELD_NUMBER = 2;
    public static final int POST_ID_FIELD_NUMBER = 1;
    public static final int POST_TIME_FIELD_NUMBER = 4;
    public static final int POST_TYPE_FIELD_NUMBER = 5;
    public static final int STR_ATTR_FIELD_NUMBER = 18;
    public static final int URLS_FIELD_NUMBER = 15;
    public static final int VIDEO_HEIGHT_FIELD_NUMBER = 13;
    public static final int VIDEO_URL_FIELD_NUMBER = 11;
    public static final int VIDEO_WIDTH_FIELD_NUMBER = 12;
    private int checkStatus_;
    private int commentCount_;
    private int likeCount_;
    private long likeidByGetter_;
    private int playCount_;
    private long postId_;
    private int postTime_;
    private int postType_;
    private long posterUid_;
    private int videoHeight_;
    private int videoWidth_;
    private MapFieldLite<Integer, String> strAttr_ = MapFieldLite.emptyMapField();
    private MapFieldLite<Integer, Integer> intAttr_ = MapFieldLite.emptyMapField();
    private String nickName_ = "";
    private String msgText_ = "";
    private String videoUrl_ = "";
    private String optionData_ = "";
    private Internal.ProtobufList<String> urls_ = GeneratedMessageLite.emptyProtobufList();

    private static final class x {
        static final e0<Integer, String> z = e0.newDefaultInstance(WireFormat.FieldType.UINT32, 0, WireFormat.FieldType.STRING, "");
    }

    private static final class y {
        static final e0<Integer, Integer> z;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.UINT32;
            z = e0.newDefaultInstance(fieldType, 0, fieldType, 0);
        }
    }

    public static final class z extends GeneratedMessageLite.y<GetFavoriteVideoList$VideoPost, z> implements a19 {
        private z() {
            super(GetFavoriteVideoList$VideoPost.DEFAULT_INSTANCE);
        }

        /* synthetic */ z(int i) {
            this();
        }
    }

    static {
        GetFavoriteVideoList$VideoPost getFavoriteVideoList$VideoPost = new GetFavoriteVideoList$VideoPost();
        DEFAULT_INSTANCE = getFavoriteVideoList$VideoPost;
        GeneratedMessageLite.registerDefaultInstance(GetFavoriteVideoList$VideoPost.class, getFavoriteVideoList$VideoPost);
    }

    private GetFavoriteVideoList$VideoPost() {
    }

    private void addAllUrls(Iterable<String> iterable) {
        ensureUrlsIsMutable();
        com.google.protobuf.z.addAll((Iterable) iterable, (List) this.urls_);
    }

    private void addUrls(String str) {
        str.getClass();
        ensureUrlsIsMutable();
        this.urls_.add(str);
    }

    private void addUrlsBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        ensureUrlsIsMutable();
        this.urls_.add(byteString.toStringUtf8());
    }

    private void clearCheckStatus() {
        this.checkStatus_ = 0;
    }

    private void clearCommentCount() {
        this.commentCount_ = 0;
    }

    private void clearLikeCount() {
        this.likeCount_ = 0;
    }

    private void clearLikeidByGetter() {
        this.likeidByGetter_ = 0L;
    }

    private void clearMsgText() {
        this.msgText_ = getDefaultInstance().getMsgText();
    }

    private void clearNickName() {
        this.nickName_ = getDefaultInstance().getNickName();
    }

    private void clearOptionData() {
        this.optionData_ = getDefaultInstance().getOptionData();
    }

    private void clearPlayCount() {
        this.playCount_ = 0;
    }

    private void clearPostId() {
        this.postId_ = 0L;
    }

    private void clearPostTime() {
        this.postTime_ = 0;
    }

    private void clearPostType() {
        this.postType_ = 0;
    }

    private void clearPosterUid() {
        this.posterUid_ = 0L;
    }

    private void clearUrls() {
        this.urls_ = GeneratedMessageLite.emptyProtobufList();
    }

    private void clearVideoHeight() {
        this.videoHeight_ = 0;
    }

    private void clearVideoUrl() {
        this.videoUrl_ = getDefaultInstance().getVideoUrl();
    }

    private void clearVideoWidth() {
        this.videoWidth_ = 0;
    }

    private void ensureUrlsIsMutable() {
        Internal.ProtobufList<String> protobufList = this.urls_;
        if (protobufList.isModifiable()) {
            return;
        }
        this.urls_ = GeneratedMessageLite.mutableCopy(protobufList);
    }

    public static GetFavoriteVideoList$VideoPost getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private Map<Integer, Integer> getMutableIntAttrMap() {
        return internalGetMutableIntAttr();
    }

    private Map<Integer, String> getMutableStrAttrMap() {
        return internalGetMutableStrAttr();
    }

    private MapFieldLite<Integer, Integer> internalGetIntAttr() {
        return this.intAttr_;
    }

    private MapFieldLite<Integer, Integer> internalGetMutableIntAttr() {
        if (!this.intAttr_.isMutable()) {
            this.intAttr_ = this.intAttr_.mutableCopy();
        }
        return this.intAttr_;
    }

    private MapFieldLite<Integer, String> internalGetMutableStrAttr() {
        if (!this.strAttr_.isMutable()) {
            this.strAttr_ = this.strAttr_.mutableCopy();
        }
        return this.strAttr_;
    }

    private MapFieldLite<Integer, String> internalGetStrAttr() {
        return this.strAttr_;
    }

    public static z newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static z newBuilder(GetFavoriteVideoList$VideoPost getFavoriteVideoList$VideoPost) {
        return DEFAULT_INSTANCE.createBuilder(getFavoriteVideoList$VideoPost);
    }

    public static GetFavoriteVideoList$VideoPost parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GetFavoriteVideoList$VideoPost parseDelimitedFrom(InputStream inputStream, h hVar) throws IOException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, hVar);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(ByteString byteString, h hVar) throws InvalidProtocolBufferException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, hVar);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(b bVar) throws IOException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bVar);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(b bVar, h hVar) throws IOException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bVar, hVar);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(InputStream inputStream) throws IOException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(InputStream inputStream, h hVar) throws IOException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, hVar);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(ByteBuffer byteBuffer, h hVar) throws InvalidProtocolBufferException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, hVar);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static GetFavoriteVideoList$VideoPost parseFrom(byte[] bArr, h hVar) throws InvalidProtocolBufferException {
        return (GetFavoriteVideoList$VideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, hVar);
    }

    public static zyj<GetFavoriteVideoList$VideoPost> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setCheckStatus(int i) {
        this.checkStatus_ = i;
    }

    private void setCommentCount(int i) {
        this.commentCount_ = i;
    }

    private void setLikeCount(int i) {
        this.likeCount_ = i;
    }

    private void setLikeidByGetter(long j) {
        this.likeidByGetter_ = j;
    }

    private void setMsgText(String str) {
        str.getClass();
        this.msgText_ = str;
    }

    private void setMsgTextBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.msgText_ = byteString.toStringUtf8();
    }

    private void setNickName(String str) {
        str.getClass();
        this.nickName_ = str;
    }

    private void setNickNameBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.nickName_ = byteString.toStringUtf8();
    }

    private void setOptionData(String str) {
        str.getClass();
        this.optionData_ = str;
    }

    private void setOptionDataBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.optionData_ = byteString.toStringUtf8();
    }

    private void setPlayCount(int i) {
        this.playCount_ = i;
    }

    private void setPostId(long j) {
        this.postId_ = j;
    }

    private void setPostTime(int i) {
        this.postTime_ = i;
    }

    private void setPostType(int i) {
        this.postType_ = i;
    }

    private void setPosterUid(long j) {
        this.posterUid_ = j;
    }

    private void setUrls(int i, String str) {
        str.getClass();
        ensureUrlsIsMutable();
        this.urls_.set(i, str);
    }

    private void setVideoHeight(int i) {
        this.videoHeight_ = i;
    }

    private void setVideoUrl(String str) {
        str.getClass();
        this.videoUrl_ = str;
    }

    private void setVideoUrlBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.videoUrl_ = byteString.toStringUtf8();
    }

    private void setVideoWidth(int i) {
        this.videoWidth_ = i;
    }

    public boolean containsIntAttr(int i) {
        return internalGetIntAttr().containsKey(Integer.valueOf(i));
    }

    public boolean containsStrAttr(int i) {
        return internalGetStrAttr().containsKey(Integer.valueOf(i));
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        int i = 0;
        switch (welog.video_front.z.z[methodToInvoke.ordinal()]) {
            case 1:
                return new GetFavoriteVideoList$VideoPost();
            case 2:
                return new z(i);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\u0012\u0000\u0000\u0001\u0014\u0012\u0002\u0001\u0000\u0001\u0003\u0002\u0003\u0003Ȉ\u0004\u000b\u0005\u000b\u0006\u000b\u0007\u000b\b\u000b\t\u0003\nȈ\u000bȈ\f\u000b\r\u000b\u000eȈ\u000fȚ\u00122\u00132\u0014\u000b", new Object[]{"postId_", "posterUid_", "nickName_", "postTime_", "postType_", "likeCount_", "commentCount_", "playCount_", "likeidByGetter_", "msgText_", "videoUrl_", "videoWidth_", "videoHeight_", "optionData_", "urls_", "strAttr_", x.z, "intAttr_", y.z, "checkStatus_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                zyj<GetFavoriteVideoList$VideoPost> zyjVar = PARSER;
                if (zyjVar == null) {
                    synchronized (GetFavoriteVideoList$VideoPost.class) {
                        try {
                            zyjVar = PARSER;
                            if (zyjVar == null) {
                                zyjVar = new GeneratedMessageLite.x<>(DEFAULT_INSTANCE);
                                PARSER = zyjVar;
                            }
                        } finally {
                        }
                    }
                }
                return zyjVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int getCheckStatus() {
        return this.checkStatus_;
    }

    public int getCommentCount() {
        return this.commentCount_;
    }

    @Deprecated
    public Map<Integer, Integer> getIntAttr() {
        return getIntAttrMap();
    }

    public int getIntAttrCount() {
        return internalGetIntAttr().size();
    }

    public Map<Integer, Integer> getIntAttrMap() {
        return DesugarCollections.unmodifiableMap(internalGetIntAttr());
    }

    public int getIntAttrOrDefault(int i, int i2) {
        MapFieldLite<Integer, Integer> internalGetIntAttr = internalGetIntAttr();
        return internalGetIntAttr.containsKey(Integer.valueOf(i)) ? internalGetIntAttr.get(Integer.valueOf(i)).intValue() : i2;
    }

    public int getIntAttrOrThrow(int i) {
        MapFieldLite<Integer, Integer> internalGetIntAttr = internalGetIntAttr();
        if (internalGetIntAttr.containsKey(Integer.valueOf(i))) {
            return internalGetIntAttr.get(Integer.valueOf(i)).intValue();
        }
        throw new IllegalArgumentException();
    }

    public int getLikeCount() {
        return this.likeCount_;
    }

    public long getLikeidByGetter() {
        return this.likeidByGetter_;
    }

    public String getMsgText() {
        return this.msgText_;
    }

    public ByteString getMsgTextBytes() {
        return ByteString.copyFromUtf8(this.msgText_);
    }

    public String getNickName() {
        return this.nickName_;
    }

    public ByteString getNickNameBytes() {
        return ByteString.copyFromUtf8(this.nickName_);
    }

    public String getOptionData() {
        return this.optionData_;
    }

    public ByteString getOptionDataBytes() {
        return ByteString.copyFromUtf8(this.optionData_);
    }

    public int getPlayCount() {
        return this.playCount_;
    }

    public long getPostId() {
        return this.postId_;
    }

    public int getPostTime() {
        return this.postTime_;
    }

    public int getPostType() {
        return this.postType_;
    }

    public long getPosterUid() {
        return this.posterUid_;
    }

    @Deprecated
    public Map<Integer, String> getStrAttr() {
        return getStrAttrMap();
    }

    public int getStrAttrCount() {
        return internalGetStrAttr().size();
    }

    public Map<Integer, String> getStrAttrMap() {
        return DesugarCollections.unmodifiableMap(internalGetStrAttr());
    }

    public String getStrAttrOrDefault(int i, String str) {
        MapFieldLite<Integer, String> internalGetStrAttr = internalGetStrAttr();
        return internalGetStrAttr.containsKey(Integer.valueOf(i)) ? internalGetStrAttr.get(Integer.valueOf(i)) : str;
    }

    public String getStrAttrOrThrow(int i) {
        MapFieldLite<Integer, String> internalGetStrAttr = internalGetStrAttr();
        if (internalGetStrAttr.containsKey(Integer.valueOf(i))) {
            return internalGetStrAttr.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException();
    }

    public String getUrls(int i) {
        return this.urls_.get(i);
    }

    public ByteString getUrlsBytes(int i) {
        return ByteString.copyFromUtf8(this.urls_.get(i));
    }

    public int getUrlsCount() {
        return this.urls_.size();
    }

    public List<String> getUrlsList() {
        return this.urls_;
    }

    public int getVideoHeight() {
        return this.videoHeight_;
    }

    public String getVideoUrl() {
        return this.videoUrl_;
    }

    public ByteString getVideoUrlBytes() {
        return ByteString.copyFromUtf8(this.videoUrl_);
    }

    public int getVideoWidth() {
        return this.videoWidth_;
    }
}

~~~

### additional: welog/welog_event_brpc/SuperTopic$SimpleVideoPost.java
~~~java
package welog.welog_event_brpc;

import com.google.protobuf.ByteString;
import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.MapFieldLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.b;
import com.google.protobuf.e0;
import com.google.protobuf.h;
import j$.util.DesugarCollections;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Map;
import video.like.ioo;
import video.like.zyj;

/* loaded from: classes2.dex */
public final class SuperTopic$SimpleVideoPost extends GeneratedMessageLite<SuperTopic$SimpleVideoPost, z> implements ioo {
    public static final int COMMENT_COUNT_FIELD_NUMBER = 5;
    public static final int COVER_URL_FIELD_NUMBER = 9;
    private static final SuperTopic$SimpleVideoPost DEFAULT_INSTANCE;
    public static final int LIKE_COUNT_FIELD_NUMBER = 4;
    public static final int MAP_INT_ATTR_FIELD_NUMBER = 13;
    public static final int MAP_STR_ATTR_FIELD_NUMBER = 12;
    public static final int MSG_TEXT_FIELD_NUMBER = 7;
    private static volatile zyj<SuperTopic$SimpleVideoPost> PARSER = null;
    public static final int PLAY_COUNT_FIELD_NUMBER = 6;
    public static final int POSTER_UID_FIELD_NUMBER = 2;
    public static final int POST_ID_FIELD_NUMBER = 1;
    public static final int POST_TIME_FIELD_NUMBER = 3;
    public static final int VIDEO_HEIGHT_FIELD_NUMBER = 11;
    public static final int VIDEO_URL_FIELD_NUMBER = 8;
    public static final int VIDEO_WIDTH_FIELD_NUMBER = 10;
    private int commentCount_;
    private int likeCount_;
    private int playCount_;
    private long postId_;
    private int postTime_;
    private long posterUid_;
    private int videoHeight_;
    private int videoWidth_;
    private MapFieldLite<Integer, String> mapStrAttr_ = MapFieldLite.emptyMapField();
    private MapFieldLite<Integer, Integer> mapIntAttr_ = MapFieldLite.emptyMapField();
    private String msgText_ = "";
    private String videoUrl_ = "";
    private String coverUrl_ = "";

    private static final class x {
        static final e0<Integer, String> z = e0.newDefaultInstance(WireFormat.FieldType.UINT32, 0, WireFormat.FieldType.STRING, "");
    }

    private static final class y {
        static final e0<Integer, Integer> z;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.UINT32;
            z = e0.newDefaultInstance(fieldType, 0, fieldType, 0);
        }
    }

    public static final class z extends GeneratedMessageLite.y<SuperTopic$SimpleVideoPost, z> implements ioo {
        private z() {
            super(SuperTopic$SimpleVideoPost.DEFAULT_INSTANCE);
        }

        /* synthetic */ z(int i) {
            this();
        }
    }

    static {
        SuperTopic$SimpleVideoPost superTopic$SimpleVideoPost = new SuperTopic$SimpleVideoPost();
        DEFAULT_INSTANCE = superTopic$SimpleVideoPost;
        GeneratedMessageLite.registerDefaultInstance(SuperTopic$SimpleVideoPost.class, superTopic$SimpleVideoPost);
    }

    private SuperTopic$SimpleVideoPost() {
    }

    private void clearCommentCount() {
        this.commentCount_ = 0;
    }

    private void clearCoverUrl() {
        this.coverUrl_ = getDefaultInstance().getCoverUrl();
    }

    private void clearLikeCount() {
        this.likeCount_ = 0;
    }

    private void clearMsgText() {
        this.msgText_ = getDefaultInstance().getMsgText();
    }

    private void clearPlayCount() {
        this.playCount_ = 0;
    }

    private void clearPostId() {
        this.postId_ = 0L;
    }

    private void clearPostTime() {
        this.postTime_ = 0;
    }

    private void clearPosterUid() {
        this.posterUid_ = 0L;
    }

    private void clearVideoHeight() {
        this.videoHeight_ = 0;
    }

    private void clearVideoUrl() {
        this.videoUrl_ = getDefaultInstance().getVideoUrl();
    }

    private void clearVideoWidth() {
        this.videoWidth_ = 0;
    }

    public static SuperTopic$SimpleVideoPost getDefaultInstance() {
        return DEFAULT_INSTANCE;
    }

    private Map<Integer, Integer> getMutableMapIntAttrMap() {
        return internalGetMutableMapIntAttr();
    }

    private Map<Integer, String> getMutableMapStrAttrMap() {
        return internalGetMutableMapStrAttr();
    }

    private MapFieldLite<Integer, Integer> internalGetMapIntAttr() {
        return this.mapIntAttr_;
    }

    private MapFieldLite<Integer, String> internalGetMapStrAttr() {
        return this.mapStrAttr_;
    }

    private MapFieldLite<Integer, Integer> internalGetMutableMapIntAttr() {
        if (!this.mapIntAttr_.isMutable()) {
            this.mapIntAttr_ = this.mapIntAttr_.mutableCopy();
        }
        return this.mapIntAttr_;
    }

    private MapFieldLite<Integer, String> internalGetMutableMapStrAttr() {
        if (!this.mapStrAttr_.isMutable()) {
            this.mapStrAttr_ = this.mapStrAttr_.mutableCopy();
        }
        return this.mapStrAttr_;
    }

    public static z newBuilder() {
        return DEFAULT_INSTANCE.createBuilder();
    }

    public static z newBuilder(SuperTopic$SimpleVideoPost superTopic$SimpleVideoPost) {
        return DEFAULT_INSTANCE.createBuilder(superTopic$SimpleVideoPost);
    }

    public static SuperTopic$SimpleVideoPost parseDelimitedFrom(InputStream inputStream) throws IOException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SuperTopic$SimpleVideoPost parseDelimitedFrom(InputStream inputStream, h hVar) throws IOException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseDelimitedFrom(DEFAULT_INSTANCE, inputStream, hVar);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(ByteString byteString) throws InvalidProtocolBufferException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(ByteString byteString, h hVar) throws InvalidProtocolBufferException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteString, hVar);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(b bVar) throws IOException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bVar);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(b bVar, h hVar) throws IOException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bVar, hVar);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(InputStream inputStream) throws IOException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(InputStream inputStream, h hVar) throws IOException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, inputStream, hVar);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(ByteBuffer byteBuffer) throws InvalidProtocolBufferException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(ByteBuffer byteBuffer, h hVar) throws InvalidProtocolBufferException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, byteBuffer, hVar);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(byte[] bArr) throws InvalidProtocolBufferException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr);
    }

    public static SuperTopic$SimpleVideoPost parseFrom(byte[] bArr, h hVar) throws InvalidProtocolBufferException {
        return (SuperTopic$SimpleVideoPost) GeneratedMessageLite.parseFrom(DEFAULT_INSTANCE, bArr, hVar);
    }

    public static zyj<SuperTopic$SimpleVideoPost> parser() {
        return DEFAULT_INSTANCE.getParserForType();
    }

    private void setCommentCount(int i) {
        this.commentCount_ = i;
    }

    private void setCoverUrl(String str) {
        str.getClass();
        this.coverUrl_ = str;
    }

    private void setCoverUrlBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.coverUrl_ = byteString.toStringUtf8();
    }

    private void setLikeCount(int i) {
        this.likeCount_ = i;
    }

    private void setMsgText(String str) {
        str.getClass();
        this.msgText_ = str;
    }

    private void setMsgTextBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.msgText_ = byteString.toStringUtf8();
    }

    private void setPlayCount(int i) {
        this.playCount_ = i;
    }

    private void setPostId(long j) {
        this.postId_ = j;
    }

    private void setPostTime(int i) {
        this.postTime_ = i;
    }

    private void setPosterUid(long j) {
        this.posterUid_ = j;
    }

    private void setVideoHeight(int i) {
        this.videoHeight_ = i;
    }

    private void setVideoUrl(String str) {
        str.getClass();
        this.videoUrl_ = str;
    }

    private void setVideoUrlBytes(ByteString byteString) {
        com.google.protobuf.z.checkByteStringIsUtf8(byteString);
        this.videoUrl_ = byteString.toStringUtf8();
    }

    private void setVideoWidth(int i) {
        this.videoWidth_ = i;
    }

    public boolean containsMapIntAttr(int i) {
        return internalGetMapIntAttr().containsKey(Integer.valueOf(i));
    }

    public boolean containsMapStrAttr(int i) {
        return internalGetMapStrAttr().containsKey(Integer.valueOf(i));
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object dynamicMethod(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        int i = 0;
        switch (welog.welog_event_brpc.x.z[methodToInvoke.ordinal()]) {
            case 1:
                return new SuperTopic$SimpleVideoPost();
            case 2:
                return new z(i);
            case 3:
                return GeneratedMessageLite.newMessageInfo(DEFAULT_INSTANCE, "\u0000\r\u0000\u0000\u0001\r\r\u0002\u0000\u0000\u0001\u0003\u0002\u0003\u0003\u000b\u0004\u000b\u0005\u000b\u0006\u000b\u0007Ȉ\bȈ\tȈ\n\u000b\u000b\u000b\f2\r2", new Object[]{"postId_", "posterUid_", "postTime_", "likeCount_", "commentCount_", "playCount_", "msgText_", "videoUrl_", "coverUrl_", "videoWidth_", "videoHeight_", "mapStrAttr_", x.z, "mapIntAttr_", y.z});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                zyj<SuperTopic$SimpleVideoPost> zyjVar = PARSER;
                if (zyjVar == null) {
                    synchronized (SuperTopic$SimpleVideoPost.class) {
                        try {
                            zyjVar = PARSER;
                            if (zyjVar == null) {
                                zyjVar = new GeneratedMessageLite.x<>(DEFAULT_INSTANCE);
                                PARSER = zyjVar;
                            }
                        } finally {
                        }
                    }
                }
                return zyjVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }

    public int getCommentCount() {
        return this.commentCount_;
    }

    public String getCoverUrl() {
        return this.coverUrl_;
    }

    public ByteString getCoverUrlBytes() {
        return ByteString.copyFromUtf8(this.coverUrl_);
    }

    public int getLikeCount() {
        return this.likeCount_;
    }

    @Deprecated
    public Map<Integer, Integer> getMapIntAttr() {
        return getMapIntAttrMap();
    }

    public int getMapIntAttrCount() {
        return internalGetMapIntAttr().size();
    }

    public Map<Integer, Integer> getMapIntAttrMap() {
        return DesugarCollections.unmodifiableMap(internalGetMapIntAttr());
    }

    public int getMapIntAttrOrDefault(int i, int i2) {
        MapFieldLite<Integer, Integer> internalGetMapIntAttr = internalGetMapIntAttr();
        return internalGetMapIntAttr.containsKey(Integer.valueOf(i)) ? internalGetMapIntAttr.get(Integer.valueOf(i)).intValue() : i2;
    }

    public int getMapIntAttrOrThrow(int i) {
        MapFieldLite<Integer, Integer> internalGetMapIntAttr = internalGetMapIntAttr();
        if (internalGetMapIntAttr.containsKey(Integer.valueOf(i))) {
            return internalGetMapIntAttr.get(Integer.valueOf(i)).intValue();
        }
        throw new IllegalArgumentException();
    }

    @Deprecated
    public Map<Integer, String> getMapStrAttr() {
        return getMapStrAttrMap();
    }

    public int getMapStrAttrCount() {
        return internalGetMapStrAttr().size();
    }

    public Map<Integer, String> getMapStrAttrMap() {
        return DesugarCollections.unmodifiableMap(internalGetMapStrAttr());
    }

    public String getMapStrAttrOrDefault(int i, String str) {
        MapFieldLite<Integer, String> internalGetMapStrAttr = internalGetMapStrAttr();
        return internalGetMapStrAttr.containsKey(Integer.valueOf(i)) ? internalGetMapStrAttr.get(Integer.valueOf(i)) : str;
    }

    public String getMapStrAttrOrThrow(int i) {
        MapFieldLite<Integer, String> internalGetMapStrAttr = internalGetMapStrAttr();
        if (internalGetMapStrAttr.containsKey(Integer.valueOf(i))) {
            return internalGetMapStrAttr.get(Integer.valueOf(i));
        }
        throw new IllegalArgumentException();
    }

    public String getMsgText() {
        return this.msgText_;
    }

    public ByteString getMsgTextBytes() {
        return ByteString.copyFromUtf8(this.msgText_);
    }

    public int getPlayCount() {
        return this.playCount_;
    }

    public long getPostId() {
        return this.postId_;
    }

    public int getPostTime() {
        return this.postTime_;
    }

    public long getPosterUid() {
        return this.posterUid_;
    }

    public int getVideoHeight() {
        return this.videoHeight_;
    }

    public String getVideoUrl() {
        return this.videoUrl_;
    }

    public ByteString getVideoUrlBytes() {
        return ByteString.copyFromUtf8(this.videoUrl_);
    }

    public int getVideoWidth() {
        return this.videoWidth_;
    }
}

~~~

### additional: com/o/zzz/imchat/chat/view/TextInputArea.java
~~~java
package com.o.zzz.imchat.chat.view;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.view.ContextMenu;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewStub;
import android.view.inputmethod.InputMethodManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.UiThread;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.AtlasShareBean;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.BaseShareBean;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.VideoShareBean;
import com.o.zzz.imchat.chat.view.BaseTimelineActivity;
import com.o.zzz.imchat.chat.view.TextInputArea;
import com.o.zzz.imchat.gif.manager.BigoGifConfigManager;
import com.o.zzz.imchat.gif.view.TenorGifPanelView;
import com.o.zzz.imchat.groupchat.GroupCoinDealersState;
import com.o.zzz.imchat.groupchat.GroupTimelineActivity;
import com.o.zzz.imchat.groupchat.GroupTimelineViewModelImpl;
import com.o.zzz.imchat.groupchat.b;
import com.opensource.svgaplayer.control.BigoSvgaView;
import com.yy.iheima.outlets.getuserinfo.UserStructLocalInfo;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.InputManagerHelper;
import material.core.MaterialDialog;
import net.sqlcipher.database.SQLiteDatabase;
import sg.bigo.core.apicache.GsonHelper;
import sg.bigo.live.aidl.UserInfoStruct;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;
import sg.bigo.live.community.mediashare.customemoji.CustomEmojiBean;
import sg.bigo.live.community.mediashare.customemoji.CustomEmojiUtil;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.image.YYNormalImageView;
import sg.bigo.live.imchat.datatypes.BGAtlasShareMessage;
import sg.bigo.live.imchat.datatypes.BGVideoShareMessage;
import sg.bigo.live.partialban.PartialBanLet;
import sg.bigo.live.produce.record.cutme.base.CutMeBaseEditorFragment;
import sg.bigo.live.setting.n0;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.web.WebPageActivity;
import sg.bigo.live.web.p;
import sg.bigo.live.widget.ListenerEditText;
import sg.bigo.live.widget.u;
import sg.bigo.sdk.message.datatype.BigoMessage;
import video.like.C2433R;
import video.like.c8m;
import video.like.eei;
import video.like.g1i;
import video.like.gm1;
import video.like.gn0;
import video.like.gva;
import video.like.hrp;
import video.like.i6p;
import video.like.jx6;
import video.like.khq;
import video.like.kj9;
import video.like.lj9;
import video.like.nd9;
import video.like.o7j;
import video.like.omb;
import video.like.oqh;
import video.like.pkp;
import video.like.plb;
import video.like.qdp;
import video.like.rdp;
import video.like.sph;
import video.like.tl1;
import video.like.u6p;
import video.like.vcq;
import video.like.vvg;
import video.like.yvg;
import video.like.z02;
import video.like.zl5;

/* loaded from: classes29.dex */
public class TextInputArea extends LinearLayout implements View.OnClickListener, View.OnLongClickListener, ListenerEditText.z {
    public static final int D = InputManagerHelper.z;
    public static int E;
    int A;
    public boolean B;
    long C;
    private ImageView b;
    private ImageView c;
    private ImageView d;
    private ImageView f;
    private ImageView g;
    private View h;
    private plb i;
    private final Rect j;
    private LinearLayout k;
    private boolean l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f3720m;
    private gm1 n;
    private lj9 o;
    private u6p p;
    private boolean q;

    /* renamed from: r, reason: collision with root package name */
    private final TextWatcher f3721r;

    /* renamed from: s, reason: collision with root package name */
    private b f3722s;
    private c t;
    private BigoSvgaView u;
    private View v;
    private View w;

    /* renamed from: x, reason: collision with root package name */
    private View f3723x;
    private ListenerEditText y;
    private final Handler z;

    /* JADX INFO: Access modifiers changed from: package-private */
    public static /* synthetic */ class a {
        static final /* synthetic */ int[] z;

        static {
            int[] iArr = new int[GroupCoinDealersState.values().length];
            z = iArr;
            try {
                iArr[GroupCoinDealersState.SHOW_COIN_DEALERS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                z[GroupCoinDealersState.SHOW_USER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public interface b {
        void Dc();

        void ff();

        void hf();
    }

    public interface c {
        void G9();

        void ca(Editable editable);
    }

    final class u implements View.OnClickListener {
        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public final class v implements InputManagerHelper.z {
        v() {
        }

        @Override // m.x.common.utils.InputManagerHelper.z
        public final void z(int i) {
            TextInputArea textInputArea = TextInputArea.this;
            if (textInputArea.getContext() == null || textInputArea.getHandler() == null) {
                return;
            }
            if (i == 0 || i == 2) {
                textInputArea.z.removeMessages(1);
                textInputArea.z.sendEmptyMessageDelayed(1, 250L);
            }
        }
    }

    final class w implements View.OnTouchListener {
        w() {
        }

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            int actionMasked = motionEvent.getActionMasked();
            TextInputArea textInputArea = TextInputArea.this;
            if (actionMasked == 0) {
                textInputArea.z.removeMessages(4);
                textInputArea.z.sendEmptyMessageDelayed(3, ViewConfiguration.getLongPressTimeout());
                return false;
            }
            if (actionMasked != 1 && actionMasked != 3) {
                return false;
            }
            textInputArea.z.removeMessages(3);
            textInputArea.z.removeMessages(4);
            return false;
        }
    }

    final class x implements View.OnCreateContextMenuListener {
        x() {
        }

        @Override // android.view.View.OnCreateContextMenuListener
        public final void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
            TextInputArea textInputArea = TextInputArea.this;
            if (textInputArea.p()) {
                textInputArea.C();
            }
        }
    }

    final class y implements TextWatcher {
        y() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(Editable editable) {
            TextInputArea textInputArea = TextInputArea.this;
            if (TextUtils.isEmpty(textInputArea.y.getText())) {
                if (textInputArea.f3720m) {
                    textInputArea.f.setVisibility(0);
                }
                textInputArea.b.setVisibility(8);
                return;
            }
            textInputArea.b.setVisibility(0);
            if (textInputArea.f3720m) {
                textInputArea.f.setVisibility(4);
            }
            if (textInputArea.t != null) {
                BigoGifConfigManager.z.getClass();
                if (BigoGifConfigManager.v()) {
                    textInputArea.t.ca(editable);
                }
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    final class z extends Handler {
        z(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            TextInputArea textInputArea = TextInputArea.this;
            if (textInputArea.getContext() == null) {
            }
            switch (message.what) {
                case 1:
                    if (textInputArea.p()) {
                        textInputArea.h();
                        break;
                    }
                    break;
                case 2:
                    if (textInputArea.r()) {
                        textInputArea.l();
                        break;
                    }
                    break;
                case 3:
                    textInputArea.z.sendEmptyMessage(4);
                    break;
                case 4:
                    if (!TextUtils.isEmpty(textInputArea.y.getText())) {
                        textInputArea.A();
                        textInputArea.z.sendEmptyMessageDelayed(4, ViewConfiguration.getKeyRepeatDelay());
                        break;
                    }
                    break;
                case 5:
                    if ((textInputArea.getContext() instanceof BaseTimelineActivity) && !((BaseTimelineActivity) textInputArea.getContext()).m1()) {
                        ListView Fj = ((BaseTimelineActivity) textInputArea.getContext()).Fj();
                        if (Fj == null || Fj.getLastVisiblePosition() != Fj.getAdapter().getCount() - 1) {
                            ((BaseTimelineActivity) textInputArea.getContext()).Zj(Integer.MAX_VALUE);
                            break;
                        }
                    }
                    break;
                case 6:
                    if (textInputArea.q()) {
                        textInputArea.i();
                        break;
                    }
                    break;
            }
        }
    }

    public TextInputArea(Context context) {
        super(context);
        this.z = new z(Looper.getMainLooper());
        this.j = new Rect();
        this.l = true;
        this.f3720m = false;
        this.n = null;
        this.o = null;
        this.p = new u6p();
        this.q = false;
        this.f3721r = new y();
        this.B = false;
        this.C = 0L;
        o();
    }

    public TextInputArea(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.z = new z(Looper.getMainLooper());
        this.j = new Rect();
        this.l = true;
        this.f3720m = false;
        this.n = null;
        this.o = null;
        this.p = new u6p();
        this.q = false;
        this.f3721r = new y();
        this.B = false;
        this.C = 0L;
        o();
    }

    public TextInputArea(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.z = new z(Looper.getMainLooper());
        this.j = new Rect();
        this.l = true;
        this.f3720m = false;
        this.n = null;
        this.o = null;
        this.p = new u6p();
        this.q = false;
        this.f3721r = new y();
        this.B = false;
        this.C = 0L;
        o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        Editable text = this.y.getText();
        if (TextUtils.isEmpty(text)) {
            return;
        }
        if (!this.y.hasFocus()) {
            this.y.requestFocus();
            Selection.setSelection(text, text.length());
        }
        this.y.dispatchKeyEvent(new KeyEvent(0, 67));
        this.y.dispatchKeyEvent(new KeyEvent(1, 67));
    }

    private void n(byte b2) {
        if (b2 == 0) {
            if (r()) {
                l();
            }
            if (q()) {
                i();
            }
            if (p()) {
                h();
                return;
            }
            return;
        }
        if (b2 == 1) {
            if (r()) {
                l();
            }
            if (q()) {
                i();
                return;
            }
            return;
        }
        if (b2 == 2) {
            if (p()) {
                h();
            }
            if (q()) {
                i();
                return;
            }
            return;
        }
        if (b2 != 3) {
            return;
        }
        if (r()) {
            l();
        }
        if (p()) {
            h();
        }
    }

    private void o() {
        View.inflate(getContext(), C2433R.layout.sv, this);
        setOrientation(1);
        this.k = (LinearLayout) findViewById(C2433R.id.ll_input_no_divider);
        ImageView imageView = (ImageView) findViewById(C2433R.id.timeline_txt_send_btn);
        this.b = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(C2433R.id.timeline_txt_more_btn);
        this.f = imageView2;
        imageView2.setOnClickListener(this);
        ListenerEditText listenerEditText = (ListenerEditText) findViewById(C2433R.id.timeline_input);
        this.y = listenerEditText;
        listenerEditText.addTextChangedListener(this.f3721r);
        this.y.setKeyImeChangeListener(this);
        this.y.setDeleteListener(new u.y() { // from class: video.like.m6p
            @Override // sg.bigo.live.widget.u.y
            public final boolean z() {
                return TextInputArea.w(TextInputArea.this);
            }
        });
        if (InputManagerHelper.z()) {
            ImageView imageView3 = (ImageView) findViewById(C2433R.id.timeline_emoticon_btn);
            this.c = imageView3;
            imageView3.setVisibility(0);
            this.c.setTag("emoji");
            this.c.setOnClickListener(this);
            this.y.setOnClickListener(this);
            this.y.setOnCreateContextMenuListener(new x());
        }
        this.u = (BigoSvgaView) findViewById(C2433R.id.timeline_gif_btn);
        BigoGifConfigManager.z.getClass();
        if (BigoGifConfigManager.w()) {
            this.u.setOnClickListener(this);
            this.u.setVisibility(0);
            setGifBtnUi(true ^ q());
        } else {
            this.u.setVisibility(8);
        }
        ImageView imageView4 = (ImageView) findViewById(C2433R.id.timeline_coin_btn);
        this.g = imageView4;
        imageView4.setOnClickListener(this);
        this.g.setVisibility(8);
        if (getContext() instanceof BaseTimelineActivity) {
            gm1 z2 = gm1.z.z((FragmentActivity) getContext());
            this.n = z2;
            z2.Ve().observe((FragmentActivity) getContext(), new g1i() { // from class: video.like.n6p
                @Override // video.like.g1i
                public final void onChanged(Object obj) {
                    TextInputArea.v(TextInputArea.this, ((Boolean) obj).booleanValue());
                }
            });
        }
        if (getContext() instanceof GroupTimelineActivity) {
            FragmentActivity activity = (FragmentActivity) getContext();
            Intrinsics.checkNotNullParameter(activity, "activity");
            lj9 lj9Var = (lj9) androidx.lifecycle.r.y(activity, new kj9()).z(GroupTimelineViewModelImpl.class);
            this.o = lj9Var;
            lj9Var.da().observe((FragmentActivity) getContext(), new g1i() { // from class: video.like.o6p
                @Override // video.like.g1i
                public final void onChanged(Object obj) {
                    TextInputArea textInputArea = TextInputArea.this;
                    textInputArea.getClass();
                    qdp.w(new i6p(textInputArea, (GroupCoinDealersState) obj));
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void s(int i) {
        gva.v(i).with("source", (Object) Integer.valueOf(gva.w())).with(BigoVideoTopicAction.KEY_TO_UID, (Object) omb.y(((BaseTimelineActivity) getContext()).wj(), ((BaseTimelineActivity) getContext()).Ej())).with("chat_pattern", (Object) Integer.valueOf(omb.w((Boolean) this.n.P9().getValue()))).report();
    }

    @UiThread
    private void setBanStyle(boolean z2) {
        hrp.u("TextInputArea", "setBanStyle, isBanned:" + z2);
        j();
        ListenerEditText listenerEditText = this.y;
        if (listenerEditText != null) {
            listenerEditText.setText("");
            if (z2) {
                this.y.setHint(C2433R.string.erq);
            } else {
                this.y.setHint(C2433R.string.erh);
            }
            this.y.setCursorVisible(false);
            this.y.setFocusable(false);
            this.y.setFocusableInTouchMode(false);
        }
        ImageView imageView = this.c;
        if (imageView != null) {
            imageView.setImageResource(C2433R.drawable.im_ic_emoji_pressed);
        }
        ImageView imageView2 = this.f;
        if (imageView2 != null) {
            imageView2.setImageResource(C2433R.drawable.im_ic_more_pressed);
        }
        BigoSvgaView bigoSvgaView = this.u;
        if (bigoSvgaView != null) {
            bigoSvgaView.setImageResource(C2433R.drawable.im_ic_gif_press);
        }
        ImageView imageView3 = this.g;
        if (imageView3 != null) {
            imageView3.setVisibility(8);
        }
        View view = this.h;
        if (view != null) {
            view.setVisibility(8);
            this.h.setOnClickListener(null);
        }
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    private void setPanelHeight(View view) {
        if (view == null) {
            return;
        }
        Handler handler = this.z;
        handler.removeMessages(5);
        handler.sendEmptyMessageDelayed(5, 100L);
        setWindowSoftInputMode(48);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        int i = E;
        if (i == 0) {
            i = (int) (eei.c(gn0.w()) * 0.45d);
        }
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
    }

    @UiThread
    private void setSilentStyle(int i) {
        View view;
        ImageView imageView;
        hrp.u("TextInputArea", "setSilentStyle, style:" + i);
        if (this.h == null) {
            return;
        }
        j();
        View view2 = this.h;
        if (view2 != null) {
            view2.setVisibility(getVisibility());
            this.h.setOnClickListener(new u());
            if (i == 8) {
                long j = this.C;
                if (j == 0) {
                    this.i.y.setText(oqh.a(C2433R.string.an2, new Object[0]));
                } else {
                    long days = TimeUnit.SECONDS.toDays(j);
                    this.i.y.setText(oqh.a(C2433R.string.alt, oqh.u().getQuantityString(C2433R.plurals.a5, (int) days, Long.valueOf(days))));
                }
            } else if (i == 2) {
                this.i.y.setText(oqh.a(C2433R.string.als, new Object[0]));
            } else {
                this.i.y.setText(oqh.a(C2433R.string.alm, new Object[0]));
            }
        }
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        g();
        if (!(getContext() instanceof GroupTimelineActivity) || this.o == null) {
            return;
        }
        this.n.e9(tl1.z.z);
        if (this.o.da().getValue() == null || (view = this.h) == null || (imageView = (ImageView) view.findViewById(C2433R.id.timeline_coin_silent_btn)) == null) {
            return;
        }
        int i2 = a.z[this.o.da().getValue().ordinal()];
        if (i2 == 1) {
            imageView.setVisibility(0);
            imageView.setImageResource(C2433R.drawable.im_selector_timeline_coin_dealers_manger);
        } else if (i2 != 2) {
            imageView.setVisibility(8);
        } else {
            imageView.setVisibility(0);
            imageView.setImageResource(C2433R.drawable.im_selector_timeline_coin_dealers_user);
        }
    }

    private void setWindowSoftInputMode(int i) {
        Context context = getContext();
        if (context != null) {
            ((Activity) context).getWindow().setSoftInputMode(i);
        }
    }

    private void t(int i) {
        ImageView imageView = this.g;
        if (imageView == null || imageView.getVisibility() != 8) {
            return;
        }
        gva.v(i).report();
    }

    public static void v(TextInputArea textInputArea, boolean z2) {
        if (textInputArea.w == null) {
            return;
        }
        if (!z2 && (textInputArea.getContext() instanceof GroupTimelineActivity) && textInputArea.w.findViewById(C2433R.id.ll_audio_living) != null) {
            textInputArea.w.findViewById(C2433R.id.ll_audio_living).setVisibility(8);
        } else if (textInputArea.w.findViewById(C2433R.id.ll_audio_living) != null) {
            textInputArea.w.findViewById(C2433R.id.ll_audio_living).setVisibility(0);
        }
    }

    public static boolean w(TextInputArea textInputArea) {
        return CustomEmojiUtil.y(textInputArea.y);
    }

    public static /* synthetic */ void x(TextInputArea textInputArea) {
        InputMethodManager inputMethodManager = (InputMethodManager) textInputArea.getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(textInputArea.y, 1, InputManagerHelper.z() ? new InputManagerHelper.InputManagerResultReceiver(null, textInputArea.new v()) : null);
        }
    }

    public static /* synthetic */ void z(TextInputArea textInputArea, GroupCoinDealersState groupCoinDealersState) {
        if (((BaseTimelineActivity) textInputArea.getContext()).m1() || textInputArea.g == null) {
            return;
        }
        u6p u6pVar = textInputArea.p;
        if (u6pVar.y(2) || u6pVar.y(1)) {
            textInputArea.g.setVisibility(8);
            return;
        }
        if (textInputArea.getContext() instanceof TimelineActivity) {
            if (groupCoinDealersState != GroupCoinDealersState.SHOW_COIN_DEALERS) {
                textInputArea.g.setVisibility(8);
                return;
            }
            textInputArea.t(CutMeBaseEditorFragment.REQUEST_CODE_PUBLISH_SHARE);
            textInputArea.g.setVisibility(0);
            textInputArea.g.setImageResource(C2433R.drawable.im_selector_timeline_coin_dealers_manger);
            return;
        }
        if (!(textInputArea.getContext() instanceof GroupTimelineActivity)) {
            textInputArea.g.setVisibility(8);
            return;
        }
        int i = a.z[groupCoinDealersState.ordinal()];
        if (i == 1) {
            textInputArea.t(VPSDKCommon.KEY_VPSDK_ANDROID_CONSTANTS_0);
            textInputArea.g.setVisibility(0);
            textInputArea.g.setImageResource(C2433R.drawable.im_selector_timeline_coin_dealers_manger);
        } else {
            if (i != 2) {
                textInputArea.g.setVisibility(8);
                return;
            }
            textInputArea.t(222);
            textInputArea.g.setVisibility(0);
            textInputArea.g.setImageResource(C2433R.drawable.im_selector_timeline_coin_dealers_user);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void B(final String str) {
        CharSequence charSequence;
        byte b2;
        BigoMessage bigoMessage;
        byte b3;
        boolean z2;
        int i;
        if (!sph.a()) {
            pkp.w(c8m.d(C2433R.string.cxg), 0);
            return;
        }
        if (com.o.zzz.imchat.utils.x.y(str)) {
            pkp.w(c8m.d(C2433R.string.asd), 0);
            return;
        }
        if (TextUtils.isEmpty(str != null ? Pattern.compile("\\s*|\t|\r|\n").matcher(str).replaceAll("") : "")) {
            MaterialDialog.y yVar = new MaterialDialog.y(getContext());
            yVar.M(C2433R.string.a8c);
            yVar.u(C2433R.string.a8b);
            yVar.H(C2433R.string.a8a);
            yVar.y().show();
            return;
        }
        final long wj = ((BaseTimelineActivity) getContext()).wj();
        boolean z3 = getContext() instanceof TimelineActivity;
        final byte Ej = ((BaseTimelineActivity) getContext()).Ej();
        boolean c2 = n0.b().c(Uid.from(Long.valueOf(wj)));
        if (z3 && c2) {
            z02 z02Var = new z02(z02.w(getContext()), (byte) 7);
            z02Var.v(this);
            ((TimelineActivity) getContext()).Hk(z02Var);
            return;
        }
        if (z3 && !((TimelineActivity) getContext()).Ek() && vcq.z(str)) {
            pkp.v(C2433R.string.f20, 0);
            return;
        }
        gm1 gm1Var = this.n;
        if (gm1Var == null || gm1Var.q2().getValue() == 0) {
            charSequence = "";
            rdp.a(new Runnable() { // from class: video.like.uvg
                @Override // java.lang.Runnable
                public final void run() {
                    byte b4 = Ej;
                    boolean w2 = lnq.w(b4);
                    long j = wj;
                    if (!w2) {
                        b4 = dwg.u(j);
                    }
                    dwg.c(pu1.j(b4, j, str));
                }
            });
        } else {
            BaseShareBean baseShareBean = (BaseShareBean) this.n.A8().getValue();
            if (baseShareBean != null) {
                if (baseShareBean instanceof VideoShareBean) {
                    VideoShareBean videoShareBean = (VideoShareBean) baseShareBean;
                    if (videoShareBean.isAnonymous) {
                        i = 92;
                    } else {
                        byte b4 = videoShareBean.videoType;
                        int i2 = o7j.o;
                        i = b4 == 4 ? 42 : 31;
                    }
                    charSequence = "";
                    b2 = Ej;
                    bigoMessage = new BGVideoShareMessage.z(videoShareBean.ownedUid, videoShareBean.ownerName, videoShareBean.ownerAvatar, videoShareBean.pgc, videoShareBean.postId, videoShareBean.videoUrl, videoShareBean.width, videoShareBean.height, videoShareBean.title, videoShareBean.thumbUrl, i, Byte.valueOf(videoShareBean.chatType)).z();
                } else {
                    b2 = Ej;
                    charSequence = "";
                    if (baseShareBean instanceof AtlasShareBean) {
                        AtlasShareBean atlasShareBean = (AtlasShareBean) baseShareBean;
                        int i3 = atlasShareBean.isAnonymous() ? 93 : 85;
                        int i4 = atlasShareBean.ownedUid;
                        String str2 = atlasShareBean.ownerName;
                        String str3 = atlasShareBean.ownerAvatar;
                        int pgc = atlasShareBean.getPgc();
                        long postId = atlasShareBean.getPostId();
                        String videoUrl = atlasShareBean.getVideoUrl();
                        int width = atlasShareBean.getWidth();
                        int height = atlasShareBean.getHeight();
                        String title = atlasShareBean.getTitle();
                        String thumbUrl = atlasShareBean.getThumbUrl();
                        byte b5 = atlasShareBean.chatType;
                        if (atlasShareBean.isPictureText() == 1) {
                            b3 = b5;
                            z2 = true;
                        } else {
                            b3 = b5;
                            z2 = false;
                        }
                        bigoMessage = new BGAtlasShareMessage.z(i4, str2, str3, pgc, postId, videoUrl, width, height, title, thumbUrl, i3, b3, z2).z();
                    } else {
                        bigoMessage = null;
                    }
                }
                if (bigoMessage != null) {
                    rdp.a(new vvg(wj, bigoMessage));
                }
            } else {
                b2 = Ej;
                charSequence = "";
            }
            rdp.a(new yvg(wj, b2, str, GsonHelper.z().toJson(this.n.q2().getValue())));
            this.n.e9(new tl1.u());
        }
        this.y.setText(charSequence);
    }

    public final void C() {
        if (this.y == null) {
            return;
        }
        boolean z2 = InputManagerHelper.z();
        Handler handler = this.z;
        if (z2) {
            handler.removeMessages(1);
            handler.sendEmptyMessageDelayed(1, 500L);
            this.c.setSelected(true);
        }
        if (r()) {
            handler.removeMessages(2);
            handler.sendEmptyMessageDelayed(2, 500L);
        }
        if (q()) {
            handler.removeMessages(6);
            handler.sendEmptyMessageDelayed(6, 500L);
        }
        this.y.requestFocus();
        this.y.post(new Runnable() { // from class: video.like.q6p
            @Override // java.lang.Runnable
            public final void run() {
                r0.y.post(new Runnable() { // from class: video.like.r6p
                    @Override // java.lang.Runnable
                    public final void run() {
                        TextInputArea.x(TextInputArea.this);
                    }
                });
            }
        });
    }

    public final void D() {
        u6p u6pVar = this.p;
        if (u6pVar.y(2)) {
            setBanStyle(false);
            setSilentStyle(2);
            return;
        }
        if (u6pVar.y(1)) {
            setBanStyle(true);
            return;
        }
        if (u6pVar.y(8)) {
            setSilentStyle(8);
            return;
        }
        if (u6pVar.y(4)) {
            setSilentStyle(4);
            return;
        }
        ListenerEditText listenerEditText = this.y;
        if (listenerEditText != null) {
            listenerEditText.setHint(C2433R.string.cts);
            this.y.setCursorVisible(true);
            this.y.setFocusable(true);
            this.y.setFocusableInTouchMode(true);
        }
        if (this.c != null) {
            if (p()) {
                this.c.setImageResource(C2433R.drawable.im_selector_timeline_keyboard);
            } else {
                this.c.setImageResource(C2433R.drawable.im_selector_timeline_emoji);
            }
        }
        if (this.f != null) {
            if (r()) {
                this.f.setImageResource(C2433R.drawable.im_selector_timeline_keyboard);
            } else {
                this.f.setImageResource(C2433R.drawable.im_selector_timeline_more);
            }
        }
        setGifBtnUi(!q());
        if (getContext() instanceof GroupTimelineActivity) {
            qdp.w(new i6p(this, this.o.da().getValue()));
        } else if (getContext() instanceof TimelineActivity) {
            UserStructLocalInfo c2 = khq.w().c(sg.bigo.live.storage.x.z().uintValue());
            UserInfoStruct userInfoStruct = c2 != null ? c2.mUserInfo : null;
            if (userInfoStruct != null && userInfoStruct.isCoinDealer && sg.bigo.live.pref.z.A().t5.v()) {
                qdp.w(new i6p(this, GroupCoinDealersState.SHOW_COIN_DEALERS));
            }
        }
        View view = this.h;
        if (view != null) {
            view.setVisibility(8);
            this.h.setOnClickListener(null);
        }
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
    }

    public final void g() {
        this.y.setText("");
    }

    public final void h() {
        this.z.removeMessages(1);
        this.f3723x.setVisibility(8);
        setWindowSoftInputMode(16);
        this.c.setSelected(false);
        this.c.setImageResource(C2433R.drawable.im_selector_timeline_emoji);
        this.c.setTag("emoji");
    }

    public final void i() {
        View view;
        BigoGifConfigManager.z.getClass();
        if (BigoGifConfigManager.w() && (view = this.v) != null) {
            if (view instanceof TenorGifPanelView) {
                ((TenorGifPanelView) view).c();
            }
            this.z.removeMessages(6);
            setGifBtnUi(true);
            setWindowSoftInputMode(16);
        }
    }

    public final void j() {
        n((byte) 0);
        k(true);
    }

    public final void k(boolean z2) {
        Context context = getContext();
        if (context != null) {
            ((InputMethodManager) context.getSystemService("input_method")).hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public final void l() {
        if (this.w != null) {
            this.f.setImageResource(C2433R.drawable.im_selector_timeline_more);
            this.z.removeMessages(2);
            this.w.setVisibility(8);
            setWindowSoftInputMode(16);
        }
    }

    public final void m(boolean z2) {
        LinearLayout linearLayout = this.k;
        if (linearLayout == null) {
            return;
        }
        if (z2) {
            linearLayout.setBackgroundResource(C2433R.color.ayj);
        } else {
            linearLayout.setBackgroundResource(C2433R.drawable.im_bg_text_input_area);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        lj9 lj9Var;
        Context context;
        if (this.p.y(2)) {
            return;
        }
        if ((PartialBanLet.c() && (getContext() instanceof TimelineActivity)) || (PartialBanLet.b() && (getContext() instanceof GroupTimelineActivity))) {
            if (PartialBanLet.d(view)) {
                return;
            }
            int id = view.getId();
            if ((id == C2433R.id.timeline_txt_send_btn || id == C2433R.id.timeline_emoticon_btn || id == C2433R.id.timeline_txt_more_btn || id == C2433R.id.timeline_gif_btn || id == C2433R.id.timeline_input || id == C2433R.id.ll_input_no_divider) && (context = getContext()) != null) {
                if (context instanceof TimelineActivity) {
                    PartialBanLet.g(context, 62, null);
                    return;
                } else {
                    PartialBanLet.g(context, 75, null);
                    return;
                }
            }
            return;
        }
        int id2 = view.getId();
        if (id2 == C2433R.id.timeline_txt_send_btn) {
            B(this.y.getText() != null ? this.y.getText().toString() : "");
            if (this.t != null) {
                BigoGifConfigManager.z.getClass();
                if (BigoGifConfigManager.v()) {
                    this.t.G9();
                    return;
                }
                return;
            }
            return;
        }
        Handler handler = this.z;
        if (id2 == C2433R.id.timeline_emoticon_btn) {
            String str = (String) this.c.getTag();
            if (str.equals("keyboard")) {
                C();
                return;
            }
            if (str.equals("emoji")) {
                n((byte) 1);
                handler.removeMessages(1);
                setPanelHeight(this.f3723x);
                this.f3723x.setVisibility(0);
                this.c.setSelected(false);
                this.c.setImageResource(C2433R.drawable.im_selector_timeline_keyboard);
                this.c.setTag("keyboard");
                k(false);
                Context context2 = getContext();
                if (context2 instanceof BaseTimelineActivity) {
                    BaseTimelineActivity baseTimelineActivity = (BaseTimelineActivity) context2;
                    gva.v(SQLiteDatabase.MAX_SQL_CACHE_SIZE).with("source", (Object) Integer.valueOf(gva.w())).with(BigoVideoTopicAction.KEY_TO_UID, (Object) omb.y(baseTimelineActivity.wj(), baseTimelineActivity.Ej())).with("chat_pattern", (Object) Integer.valueOf(omb.w((Boolean) this.n.P9().getValue()))).report();
                    return;
                }
                return;
            }
            return;
        }
        if (id2 == C2433R.id.timeline_txt_more_btn) {
            if (r()) {
                this.f.setImageResource(C2433R.drawable.im_selector_timeline_more);
                C();
                return;
            }
            k(false);
            n((byte) 2);
            boolean booleanValue = ((Boolean) this.n.Ve().getValue()).booleanValue();
            if (this.w != null) {
                handler.removeMessages(2);
                setPanelHeight(this.w);
                this.f.setImageResource(C2433R.drawable.im_selector_timeline_keyboard);
                this.w.setVisibility(0);
                if (!booleanValue && (getContext() instanceof GroupTimelineActivity) && this.w.findViewById(C2433R.id.ll_audio_living) != null) {
                    this.w.findViewById(C2433R.id.ll_audio_living).setVisibility(8);
                } else if (this.w.findViewById(C2433R.id.ll_audio_living) != null) {
                    this.w.findViewById(C2433R.id.ll_audio_living).setVisibility(0);
                    Context context3 = getContext();
                    if ((context3 instanceof BaseTimelineActivity) && !this.q) {
                        this.q = true;
                        BaseTimelineActivity baseTimelineActivity2 = (BaseTimelineActivity) context3;
                        gva.v(604).with("source", (Object) Integer.valueOf(gva.w())).with(BigoVideoTopicAction.KEY_TO_UID, (Object) omb.y(baseTimelineActivity2.wj(), baseTimelineActivity2.Ej())).with(RemoteMessageConst.MSGTYPE, context3 instanceof GroupTimelineActivity ? "2" : "1").report();
                    }
                }
            }
            Context context4 = getContext();
            if (context4 instanceof BaseTimelineActivity) {
                BaseTimelineActivity baseTimelineActivity3 = (BaseTimelineActivity) context4;
                gva.v(603).with("source", (Object) Integer.valueOf(gva.w())).with(BigoVideoTopicAction.KEY_TO_UID, (Object) omb.y(baseTimelineActivity3.wj(), baseTimelineActivity3.Ej())).with(RemoteMessageConst.MSGTYPE, (Object) (context4 instanceof GroupTimelineActivity ? "2" : "1")).with("chat_pattern", (Object) Integer.valueOf(omb.w((Boolean) this.n.P9().getValue()))).report();
                return;
            }
            return;
        }
        if (id2 == C2433R.id.timeline_gif_btn) {
            if (q()) {
                setGifBtnUi(true);
                C();
                return;
            }
            setGifBtnUi(false);
            s(127);
            k(false);
            n((byte) 3);
            BigoGifConfigManager.z.getClass();
            if (BigoGifConfigManager.w() && this.v != null) {
                handler.removeMessages(6);
                setPanelHeight(this.v);
                if (this.v instanceof TenorGifPanelView) {
                    setGifBtnUi(false);
                    ((TenorGifPanelView) this.v).f();
                }
                s(128);
            }
            if (ABSettingsConsumer.D0()) {
                sg.bigo.live.pref.z.A().W5.a(true);
                return;
            }
            return;
        }
        if (id2 == C2433R.id.timeline_input) {
            if (p() || r() || q()) {
                C();
                return;
            }
            return;
        }
        if (id2 == C2433R.id.timeline_txt_delete_btn) {
            if (CustomEmojiUtil.y(this.y)) {
                return;
            }
            A();
            return;
        }
        int i = z02.w;
        if (id2 == C2433R.id.tv_ok) {
            if ((view.getTag() instanceof Byte) && ((Byte) view.getTag()).byteValue() == 7) {
                n0.b().d((int) ((BaseTimelineActivity) getContext()).wj(), 2, null);
                return;
            }
            return;
        }
        if (id2 == C2433R.id.iv_im_more_photo) {
            b bVar = this.f3722s;
            if (bVar != null) {
                bVar.hf();
                return;
            }
            return;
        }
        if (id2 == C2433R.id.iv_im_more_gallery) {
            b bVar2 = this.f3722s;
            if (bVar2 != null) {
                bVar2.Dc();
                return;
            }
            return;
        }
        if (id2 == C2433R.id.ll_audio_living) {
            Boolean bool = (Boolean) this.n.Ve().getValue();
            if (bool == null || !bool.booleanValue()) {
                pkp.w(c8m.d(C2433R.string.dwk), 0);
                return;
            }
            b bVar3 = this.f3722s;
            if (bVar3 != null) {
                bVar3.ff();
                return;
            }
            return;
        }
        if (id2 != C2433R.id.timeline_coin_btn && id2 != C2433R.id.timeline_coin_silent_btn) {
            if (view instanceof YYNormalImageView) {
                int selectionStart = Selection.getSelectionStart(this.y.getText());
                Object tag = view.getTag();
                if (tag instanceof CustomEmojiBean) {
                    CustomEmojiBean customEmojiBean = (CustomEmojiBean) tag;
                    SpannableStringBuilder x2 = CustomEmojiUtil.x(customEmojiBean);
                    if (selectionStart < 0) {
                        this.y.append(x2);
                    } else {
                        this.y.getText().insert(selectionStart, x2);
                    }
                    Context context5 = getContext();
                    if (context5 instanceof BaseTimelineActivity) {
                        BaseTimelineActivity baseTimelineActivity4 = (BaseTimelineActivity) context5;
                        gva.v(280).with("source", (Object) Integer.valueOf(gva.w())).with(BigoVideoTopicAction.KEY_TO_UID, (Object) omb.y(baseTimelineActivity4.wj(), baseTimelineActivity4.Ej())).with("emoji_id", (Object) customEmojiBean.getId()).report();
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if ((getContext() instanceof GroupTimelineActivity) && (lj9Var = this.o) != null) {
            lj9Var.e9(new b.x());
            return;
        }
        if (getContext() instanceof TimelineActivity) {
            int wj = (int) ((BaseTimelineActivity) getContext()).wj();
            com.o.zzz.imchat.groupchat.y.z.getClass();
            Intrinsics.checkNotNullParameter("https://pay.like.video/reseller/index.html?path_name=agentQuickRecharge", "<this>");
            Uri.Builder buildUpon = Uri.parse("https://pay.like.video/reseller/index.html?path_name=agentQuickRecharge").buildUpon();
            buildUpon.appendQueryParameter("uid", Uid.from(wj).stringValue());
            buildUpon.appendQueryParameter("group_agent_source", "2");
            Context context6 = getContext();
            p.z zVar = new p.z();
            zVar.d(buildUpon.build().toString());
            zVar.e(true);
            WebPageActivity.tk(context6, zVar.z());
            gva.v(239).report();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.z.removeCallbacksAndMessages(null);
    }

    @Override // sg.bigo.live.widget.ListenerEditText.z
    public final boolean onKeyIme(int i, KeyEvent keyEvent) {
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected final void onLayout(boolean z2, int i, int i2, int i3, int i4) {
        int i5;
        super.onLayout(z2, i, i2, i3, i4);
        this.A = Math.max(this.A, i4);
        View rootView = getRootView();
        Rect rect = this.j;
        if (rootView != null) {
            rootView.getWindowVisibleDisplayFrame(rect);
            i5 = this.A - rect.bottom;
        } else {
            i5 = 0;
        }
        this.A = Math.max(this.A, rect.bottom);
        int i6 = D;
        int i7 = i5 > 0 ? i5 : i6 - 4;
        if (i5 <= 0) {
            this.B = false;
            return;
        }
        if (i7 >= i6) {
            E = i7;
            ImageView imageView = this.c;
            if (imageView != null && imageView.getVisibility() == 0) {
                this.c.setSelected(false);
                if ((PartialBanLet.c() && (getContext() instanceof TimelineActivity)) || ((PartialBanLet.b() && (getContext() instanceof GroupTimelineActivity)) || this.p.y(2))) {
                    this.c.setImageResource(C2433R.drawable.im_ic_emoji_pressed);
                } else {
                    this.c.setImageResource(C2433R.drawable.im_selector_timeline_emoji);
                }
                this.c.setTag("emoji");
            }
            Handler handler = this.z;
            handler.removeMessages(5);
            handler.sendEmptyMessageDelayed(5, 100L);
        } else {
            ImageView imageView2 = this.c;
            if (imageView2 != null && imageView2.getVisibility() == 0) {
                this.c.setSelected(false);
                this.c.setImageResource(C2433R.drawable.im_selector_timeline_keyboard);
                this.c.setTag("keyboard");
            }
        }
        this.B = true;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        return true;
    }

    final boolean p() {
        View view = this.f3723x;
        return view != null && view.getVisibility() == 0;
    }

    final boolean q() {
        View view;
        BigoGifConfigManager.z.getClass();
        return BigoGifConfigManager.w() && (view = this.v) != null && view.getVisibility() == 0;
    }

    final boolean r() {
        View view = this.w;
        return view != null && view.getVisibility() == 0;
    }

    public void setBanOrNormalStyle(boolean z2) {
        u6p u6pVar = this.p;
        if (z2) {
            u6pVar.z(1);
        } else {
            u6pVar.x(1);
        }
        qdp.w(new Runnable() { // from class: video.like.j6p
            @Override // java.lang.Runnable
            public final void run() {
                int i = TextInputArea.D;
                TextInputArea textInputArea = TextInputArea.this;
                if (((BaseTimelineActivity) textInputArea.getContext()).m1()) {
                    return;
                }
                textInputArea.D();
            }
        });
    }

    public void setDisabled(boolean z2) {
        u6p u6pVar = this.p;
        if (z2) {
            u6pVar.z(2);
        } else {
            u6pVar.x(2);
        }
        qdp.w(new Runnable() { // from class: video.like.p6p
            @Override // java.lang.Runnable
            public final void run() {
                int i = TextInputArea.D;
                TextInputArea textInputArea = TextInputArea.this;
                if (((BaseTimelineActivity) textInputArea.getContext()).m1()) {
                    return;
                }
                textInputArea.D();
            }
        });
    }

    public void setEditTextHint(int i) {
        ListenerEditText listenerEditText = this.y;
        if (listenerEditText == null) {
            return;
        }
        listenerEditText.setHint(i);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public void setEmoticonPanel(@NonNull ViewStub viewStub) {
        if (InputManagerHelper.z()) {
            View inflate = viewStub.inflate();
            this.f3723x = inflate;
            RecyclerView recyclerView = (RecyclerView) inflate.findViewById(C2433R.id.recycler_view);
            setWindowSoftInputMode(16);
            recyclerView.setAdapter(new jx6(this, (short) (eei.e(getContext()) / 8)));
            recyclerView.setHasFixedSize(true);
            recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 8));
            int e = (int) ((eei.e(getContext()) - (oqh.y(C2433R.dimen.abz) * 8.0f)) / 9.0f);
            recyclerView.setPadding(e, eei.v(4), e, zl5.x(52.0f));
            recyclerView.setClipToPadding(false);
            recyclerView.addItemDecoration(new nd9(8, e, eei.v(12), false));
            ImageView imageView = (ImageView) this.f3723x.findViewById(C2433R.id.timeline_txt_delete_btn);
            this.d = imageView;
            imageView.setOnClickListener(this);
            this.d.setOnLongClickListener(this);
            this.d.setOnTouchListener(new w());
        }
    }

    public void setGifBtnUi(boolean z2) {
        BigoSvgaView bigoSvgaView = this.u;
        if (bigoSvgaView == null) {
            return;
        }
        if (!z2) {
            bigoSvgaView.setImageResource(C2433R.drawable.im_selector_timeline_keyboard);
        } else if (!ABSettingsConsumer.D0() || sg.bigo.live.pref.z.A().W5.v()) {
            this.u.setImageResource(C2433R.drawable.im_selector_timeline_gif);
        } else {
            this.u.setUrl("https://static-web.likeevideo.com/as/likee-static/67305/superEmojiEntry.svga", null, null);
        }
    }

    public void setGifPanel(@NonNull ViewStub viewStub) {
        BigoGifConfigManager.z.getClass();
        if (BigoGifConfigManager.w()) {
            setWindowSoftInputMode(16);
            View inflate = viewStub.inflate();
            this.v = inflate;
            inflate.setVisibility(8);
        }
    }

    public void setHiddenEnable(boolean z2) {
        this.l = z2;
    }

    public void setIMatchTenorGifListener(c cVar) {
        this.t = cVar;
    }

    public void setMorePanel(@NonNull ViewStub viewStub) {
        setWindowSoftInputMode(16);
        View inflate = viewStub.inflate();
        this.w = inflate;
        inflate.setVisibility(8);
        this.w.findViewById(C2433R.id.iv_im_more_photo).setOnClickListener(this);
        this.w.findViewById(C2433R.id.iv_im_more_gallery).setOnClickListener(this);
        this.w.findViewById(C2433R.id.ll_audio_living).setOnClickListener(this);
    }

    public void setMute(boolean z2, long j) {
        u6p u6pVar = this.p;
        if (z2) {
            u6pVar.z(8);
            this.C = j;
        } else {
            u6pVar.x(8);
        }
        qdp.w(new Runnable() { // from class: video.like.l6p
            @Override // java.lang.Runnable
            public final void run() {
                int i = TextInputArea.D;
                TextInputArea textInputArea = TextInputArea.this;
                if (((BaseTimelineActivity) textInputArea.getContext()).m1()) {
                    return;
                }
                textInputArea.D();
            }
        });
    }

    public void setOnClickMorePanelListener(b bVar) {
        this.f3722s = bVar;
    }

    public void setSilentPanel(@NonNull ViewStub viewStub) {
        