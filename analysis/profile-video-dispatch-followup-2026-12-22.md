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

### additional: com/bytedance/ies/nle/editor_jni/NLEModelExporterListenerParamBody.java
~~~java
package com.bytedance.ies.nle.editor_jni;

/* loaded from: classes21.dex */
public class NLEModelExporterListenerParamBody {
    private transient boolean swigCMemOwn;
    private transient long swigCPtr;

    public NLEModelExporterListenerParamBody() {
        this(NLEMediaJniJNI.new_NLEModelExporterListenerParamBody(), true);
    }

    protected NLEModelExporterListenerParamBody(long j, boolean z) {
        this.swigCMemOwn = z;
        this.swigCPtr = j;
    }

    protected static long getCPtr(NLEModelExporterListenerParamBody nLEModelExporterListenerParamBody) {
        if (nLEModelExporterListenerParamBody == null) {
            return 0L;
        }
        return nLEModelExporterListenerParamBody.swigCPtr;
    }

    public synchronized void delete() {
        try {
            long j = this.swigCPtr;
            if (j != 0) {
                if (this.swigCMemOwn) {
                    this.swigCMemOwn = false;
                    NLEMediaJniJNI.delete_NLEModelExporterListenerParamBody(j);
                }
                this.swigCPtr = 0L;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    protected void finalize() {
        delete();
    }

    public String getStrParam() {
        return NLEMediaJniJNI.NLEModelExporterListenerParamBody_strParam_get(this.swigCPtr, this);
    }

    public String getVideoUrl() {
        return NLEMediaJniJNI.NLEModelExporterListenerParamBody_videoUrl_get(this.swigCPtr, this);
    }

    public void setStrParam(String str) {
        NLEMediaJniJNI.NLEModelExporterListenerParamBody_strParam_set(this.swigCPtr, this, str);
    }

    public void setVideoUrl(String str) {
        NLEMediaJniJNI.NLEModelExporterListenerParamBody_videoUrl_set(this.swigCPtr, this, str);
    }

    protected void swigSetCMemOwn(boolean z) {
        this.swigCMemOwn = z;
    }
}

~~~

### additional: com/bytedance/ies/nle/editor_jni/NLEMediaJniJNI.java
~~~java
package com.bytedance.ies.nle.editor_jni;

import java.math.BigInteger;

/* loaded from: classes21.dex */
public class NLEMediaJniJNI {
    static {
        swig_module_init();
    }

    public static final native void INLEAsyncRenderPlayStatusListener_change_ownership(INLEAsyncRenderPlayStatusListener iNLEAsyncRenderPlayStatusListener, long j, boolean z);

    public static final native void INLEAsyncRenderPlayStatusListener_director_connect(INLEAsyncRenderPlayStatusListener iNLEAsyncRenderPlayStatusListener, long j, boolean z, boolean z2);

    public static final native void INLEAsyncRenderPlayStatusListener_onPauseInner(long j, INLEAsyncRenderPlayStatusListener iNLEAsyncRenderPlayStatusListener);

    public static final native void INLEAsyncRenderPlayStatusListener_onPlayInner(long j, INLEAsyncRenderPlayStatusListener iNLEAsyncRenderPlayStatusListener);

    public static final native void INLEMattingListener_change_ownership(INLEMattingListener iNLEMattingListener, long j, boolean z);

    public static final native void INLEMattingListener_director_connect(INLEMattingListener iNLEMattingListener, long j, boolean z, boolean z2);

    public static final native void INLEMattingListener_onMattingClipDoneCallback(long j, INLEMattingListener iNLEMattingListener, String str, float f, float f2);

    public static final native void INLEMattingListener_onMattingDoneCallback(long j, INLEMattingListener iNLEMattingListener, float f);

    public static final native void INLEMattingListener_onMattingErrorCallback__SWIG_0(long j, INLEMattingListener iNLEMattingListener, int i, int i2, float f);

    public static final native void INLEMattingListener_onMattingErrorCallback__SWIG_1(long j, INLEMattingListener iNLEMattingListener, int i, String str);

    public static final native void INLEMattingListener_onMattingProgressCallback(long j, INLEMattingListener iNLEMattingListener, String str, float f, float f2, boolean z);

    public static final native void INLEMattingListener_onMattingStartedCallback(long j, INLEMattingListener iNLEMattingListener);

    public static final native void INLENecessaryResourceFetchCallback_change_ownership(INLENecessaryResourceFetchCallback iNLENecessaryResourceFetchCallback, long j, boolean z);

    public static final native void INLENecessaryResourceFetchCallback_director_connect(INLENecessaryResourceFetchCallback iNLENecessaryResourceFetchCallback, long j, boolean z, boolean z2);

    public static final native void INLENecessaryResourceFetchCallback_onDone(long j, INLENecessaryResourceFetchCallback iNLENecessaryResourceFetchCallback, int i, int i2, int i3, String str);

    public static final native void INLENecessaryResourceFetchCallback_onPreFetch(long j, INLENecessaryResourceFetchCallback iNLENecessaryResourceFetchCallback, long j2, VecString vecString);

    public static final native void INLENecessaryResourceFetchCallback_onProgress(long j, INLENecessaryResourceFetchCallback iNLENecessaryResourceFetchCallback, float f);

    public static final native void INLENecessaryResourceFetchCallback_onSingleResourceFail(long j, INLENecessaryResourceFetchCallback iNLENecessaryResourceFetchCallback, String str, int i, String str2);

    public static final native int INLEResourceDownloadConfig_concurrentTaskNum_get(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig);

    public static final native void INLEResourceDownloadConfig_concurrentTaskNum_set(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig, int i);

    public static final native int INLEResourceDownloadConfig_maxPauseCount_get(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig);

    public static final native void INLEResourceDownloadConfig_maxPauseCount_set(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig, int i);

    public static final native int INLEResourceDownloadConfig_priorityRule_get(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig);

    public static final native void INLEResourceDownloadConfig_priorityRule_set(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig, int i);

    public static final native void INLEResourceDownloadConfig_setResourcePriorityConfig(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig, String str);

    public static final native int INLEResourceDownloadConfig_timeThreshold_get(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig);

    public static final native void INLEResourceDownloadConfig_timeThreshold_set(long j, INLEResourceDownloadConfig iNLEResourceDownloadConfig, int i);

    public static final native void INLEResourceDownloadStatusListener_change_ownership(INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener, long j, boolean z);

    public static final native void INLEResourceDownloadStatusListener_director_connect(INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener, long j, boolean z, boolean z2);

    public static final native void INLEResourceDownloadStatusListener_onAllResourceDownloadFinished(long j, INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener);

    public static final native void INLEResourceDownloadStatusListener_onFail(long j, INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener, long j2, NLEResourceNode nLEResourceNode, int i, String str);

    public static final native void INLEResourceDownloadStatusListener_onStart(long j, INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener, long j2, NLEResourceNode nLEResourceNode);

    public static final native void INLEResourceDownloadStatusListener_onSuccess(long j, INLEResourceDownloadStatusListener iNLEResourceDownloadStatusListener, long j2, NLEResourceNode nLEResourceNode, boolean z);

    public static final native String NLEAlgorithmPath_beatsPath_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_beatsPath_set(long j, NLEAlgorithmPath nLEAlgorithmPath, String str);

    public static final native String NLEAlgorithmPath_downBeatsPath_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_downBeatsPath_set(long j, NLEAlgorithmPath nLEAlgorithmPath, String str);

    public static final native String NLEAlgorithmPath_manMadePath_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_manMadePath_set(long j, NLEAlgorithmPath nLEAlgorithmPath, String str);

    public static final native int NLEAlgorithmPath_mode_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_mode_set(long j, NLEAlgorithmPath nLEAlgorithmPath, int i);

    public static final native String NLEAlgorithmPath_noStrengthBeatsPath_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_noStrengthBeatsPath_set(long j, NLEAlgorithmPath nLEAlgorithmPath, String str);

    public static final native String NLEAlgorithmPath_onlineBeatsPath_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_onlineBeatsPath_set(long j, NLEAlgorithmPath nLEAlgorithmPath, String str);

    public static final native int NLEAlgorithmPath_pictureDuration_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_pictureDuration_set(long j, NLEAlgorithmPath nLEAlgorithmPath, int i);

    public static final native int NLEAlgorithmPath_type_get(long j, NLEAlgorithmPath nLEAlgorithmPath);

    public static final native void NLEAlgorithmPath_type_set(long j, NLEAlgorithmPath nLEAlgorithmPath, int i);

    public static final native int NLEAudioCompileEncodeSettings_audioBps_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_audioBps_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, int i);

    public static final native int NLEAudioCompileEncodeSettings_channelCount_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_channelCount_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, int i);

    public static final native int NLEAudioCompileEncodeSettings_compileType_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_compileType_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, int i);

    public static final native boolean NLEAudioCompileEncodeSettings_enableHwBufferEncode_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_enableHwBufferEncode_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, boolean z);

    public static final native boolean NLEAudioCompileEncodeSettings_isSupportHWEncoder_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_isSupportHWEncoder_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, boolean z);

    public static final native long NLEAudioCompileEncodeSettings_mHWEncodeSetting_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_mHWEncodeSetting_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, long j2, NLEAudioHWEncodeSettings nLEAudioHWEncodeSettings);

    public static final native long NLEAudioCompileEncodeSettings_mSWEncodeSetting_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_mSWEncodeSetting_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, long j2, NLEAudioSWEncodeSettings nLEAudioSWEncodeSettings);

    public static final native int NLEAudioCompileEncodeSettings_sampleRate_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_sampleRate_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, int i);

    public static final native boolean NLEAudioCompileEncodeSettings_useHWEncoder_get(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native void NLEAudioCompileEncodeSettings_useHWEncoder_set(long j, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings, boolean z);

    public static final native long NLEAudioHWEncodeSettings_mBitrate_get(long j, NLEAudioHWEncodeSettings nLEAudioHWEncodeSettings);

    public static final native void NLEAudioHWEncodeSettings_mBitrate_set(long j, NLEAudioHWEncodeSettings nLEAudioHWEncodeSettings, long j2);

    public static final native long NLEAudioSWEncodeSettings_mBitrate_get(long j, NLEAudioSWEncodeSettings nLEAudioSWEncodeSettings);

    public static final native void NLEAudioSWEncodeSettings_mBitrate_set(long j, NLEAudioSWEncodeSettings nLEAudioSWEncodeSettings, long j2);

    public static final native int NLEBeatTrackingInfo_beat_get(long j, NLEBeatTrackingInfo nLEBeatTrackingInfo);

    public static final native void NLEBeatTrackingInfo_beat_set(long j, NLEBeatTrackingInfo nLEBeatTrackingInfo, int i);

    public static final native long NLEBeatTrackingInfo_offset_get(long j, NLEBeatTrackingInfo nLEBeatTrackingInfo);

    public static final native void NLEBeatTrackingInfo_offset_set(long j, NLEBeatTrackingInfo nLEBeatTrackingInfo, long j2);

    public static final native String NLEBeatTrackingParam_filePath_get(long j, NLEBeatTrackingParam nLEBeatTrackingParam);

    public static final native void NLEBeatTrackingParam_filePath_set(long j, NLEBeatTrackingParam nLEBeatTrackingParam, String str);

    public static final native String NLEBeatTrackingParam_modelPath_get(long j, NLEBeatTrackingParam nLEBeatTrackingParam);

    public static final native void NLEBeatTrackingParam_modelPath_set(long j, NLEBeatTrackingParam nLEBeatTrackingParam, String str);

    public static final native long NLEBeatTrackingParam_slice_get(long j, NLEBeatTrackingParam nLEBeatTrackingParam);

    public static final native void NLEBeatTrackingParam_slice_set(long j, NLEBeatTrackingParam nLEBeatTrackingParam, long j2);

    public static final native long NLEBeatTrackingParam_trimIn_get(long j, NLEBeatTrackingParam nLEBeatTrackingParam);

    public static final native void NLEBeatTrackingParam_trimIn_set(long j, NLEBeatTrackingParam nLEBeatTrackingParam, long j2);

    public static final native long NLEBeatTrackingParam_trimOut_get(long j, NLEBeatTrackingParam nLEBeatTrackingParam);

    public static final native void NLEBeatTrackingParam_trimOut_set(long j, NLEBeatTrackingParam nLEBeatTrackingParam, long j2);

    public static final native boolean NLEBrushStickerState_bboxCalculatedByPixel_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_bboxCalculatedByPixel_set(long j, NLEBrushStickerState nLEBrushStickerState, boolean z);

    public static final native float NLEBrushStickerState_bottom_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_bottom_set(long j, NLEBrushStickerState nLEBrushStickerState, float f);

    public static final native float NLEBrushStickerState_left_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_left_set(long j, NLEBrushStickerState nLEBrushStickerState, float f);

    public static final native long NLEBrushStickerState_memCacheSize_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_memCacheSize_set(long j, NLEBrushStickerState nLEBrushStickerState, long j2);

    public static final native int NLEBrushStickerState_redo_count_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_redo_count_set(long j, NLEBrushStickerState nLEBrushStickerState, int i);

    public static final native float NLEBrushStickerState_right_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_right_set(long j, NLEBrushStickerState nLEBrushStickerState, float f);

    public static final native float NLEBrushStickerState_stroke_size_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_stroke_size_set(long j, NLEBrushStickerState nLEBrushStickerState, float f);

    public static final native float NLEBrushStickerState_top_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_top_set(long j, NLEBrushStickerState nLEBrushStickerState, float f);

    public static final native long NLEBrushStickerState_totalCacheSize_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_totalCacheSize_set(long j, NLEBrushStickerState nLEBrushStickerState, long j2);

    public static final native int NLEBrushStickerState_undo_count_get(long j, NLEBrushStickerState nLEBrushStickerState);

    public static final native void NLEBrushStickerState_undo_count_set(long j, NLEBrushStickerState nLEBrushStickerState, int i);

    public static final native int NLEClipAlgorithmParam_bingoEffect_get(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam);

    public static final native void NLEClipAlgorithmParam_bingoEffect_set(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam, int i);

    public static final native int NLEClipAlgorithmParam_index_get(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam);

    public static final native void NLEClipAlgorithmParam_index_set(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam, int i);

    public static final native long NLEClipAlgorithmParam_range_get(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam);

    public static final native void NLEClipAlgorithmParam_range_set(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam, long j2);

    public static final native int NLEClipAlgorithmParam_rotate_get(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam);

    public static final native void NLEClipAlgorithmParam_rotate_set(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam, int i);

    public static final native long NLEClipAlgorithmParam_trimIn_get(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam);

    public static final native void NLEClipAlgorithmParam_trimIn_set(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam, long j2);

    public static final native long NLEClipAlgorithmParam_trimOut_get(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam);

    public static final native void NLEClipAlgorithmParam_trimOut_set(long j, NLEClipAlgorithmParam nLEClipAlgorithmParam, long j2);

    public static final native String NLECompileResult_compileHash_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_compileHash_set(long j, NLECompileResult nLECompileResult, String str);

    public static final native float NLECompileResult_compilePauseTime_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_compilePauseTime_set(long j, NLECompileResult nLECompileResult, float f);

    public static final native int NLECompileResult_encodeBitsType_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_encodeBitsType_set(long j, NLECompileResult nLECompileResult, int i);

    public static final native int NLECompileResult_encodeHdrType_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_encodeHdrType_set(long j, NLECompileResult nLECompileResult, int i);

    public static final native int NLECompileResult_encodeType_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_encodeType_set(long j, NLECompileResult nLECompileResult, int i);

    public static final native boolean NLECompileResult_isCompileHardEncode_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_isCompileHardEncode_set(long j, NLECompileResult nLECompileResult, boolean z);

    public static final native boolean NLECompileResult_isRecordHardEncode_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_isRecordHardEncode_set(long j, NLECompileResult nLECompileResult, boolean z);

    public static final native boolean NLECompileResult_isReencode_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_isReencode_set(long j, NLECompileResult nLECompileResult, boolean z);

    public static final native BigInteger NLECompileResult_notRemuxErrorCode_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_notRemuxErrorCode_set(long j, NLECompileResult nLECompileResult, BigInteger bigInteger);

    public static final native String NLECompileResult_outputVideoPath_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_outputVideoPath_set(long j, NLECompileResult nLECompileResult, String str);

    public static final native long NLECompileResult_riskyVideoInfo_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_riskyVideoInfo_set(long j, NLECompileResult nLECompileResult, long j2, MapStrStr mapStrStr);

    public static final native int NLECompileResult_transType_get(long j, NLECompileResult nLECompileResult);

    public static final native void NLECompileResult_transType_set(long j, NLECompileResult nLECompileResult, int i);

    public static final native double NLELoudnessDetectResult_avgLoudness_get(long j, NLELoudnessDetectResult nLELoudnessDetectResult);

    public static final native void NLELoudnessDetectResult_avgLoudness_set(long j, NLELoudnessDetectResult nLELoudnessDetectResult, double d);

    public static final native double NLELoudnessDetectResult_peakLoudness_get(long j, NLELoudnessDetectResult nLELoudnessDetectResult);

    public static final native void NLELoudnessDetectResult_peakLoudness_set(long j, NLELoudnessDetectResult nLELoudnessDetectResult, double d);

    public static final native int NLELoudnessDetectResult_result_get(long j, NLELoudnessDetectResult nLELoudnessDetectResult);

    public static final native void NLELoudnessDetectResult_result_set(long j, NLELoudnessDetectResult nLELoudnessDetectResult, int i);

    public static final native String NLEMVAudioInfo_path_get(long j, NLEMVAudioInfo nLEMVAudioInfo);

    public static final native void NLEMVAudioInfo_path_set(long j, NLEMVAudioInfo nLEMVAudioInfo, String str);

    public static final native long NLEMVAudioInfo_trimIn_get(long j, NLEMVAudioInfo nLEMVAudioInfo);

    public static final native void NLEMVAudioInfo_trimIn_set(long j, NLEMVAudioInfo nLEMVAudioInfo, long j2);

    public static final native long NLEMVAudioInfo_trimOut_get(long j, NLEMVAudioInfo nLEMVAudioInfo);

    public static final native void NLEMVAudioInfo_trimOut_set(long j, NLEMVAudioInfo nLEMVAudioInfo, long j2);

    public static final native int NLEMVInfoBean_fps_get(long j, NLEMVInfoBean nLEMVInfoBean);

    public static final native void NLEMVInfoBean_fps_set(long j, NLEMVInfoBean nLEMVInfoBean, int i);

    public static final native int NLEMVInfoBean_height_get(long j, NLEMVInfoBean nLEMVInfoBean);

    public static final native void NLEMVInfoBean_height_set(long j, NLEMVInfoBean nLEMVInfoBean, int i);

    public static final native long NLEMVInfoBean_resources_get(long j, NLEMVInfoBean nLEMVInfoBean);

    public static final native void NLEMVInfoBean_resources_set(long j, NLEMVInfoBean nLEMVInfoBean, long j2, VecNLEMVResourceBean vecNLEMVResourceBean);

    public static final native int NLEMVInfoBean_width_get(long j, NLEMVInfoBean nLEMVInfoBean);

    public static final native void NLEMVInfoBean_width_set(long j, NLEMVInfoBean nLEMVInfoBean, int i);

    public static final native int NLEMVResourceBean_clipIndex_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_clipIndex_set(long j, NLEMVResourceBean nLEMVResourceBean, int i);

    public static final native String NLEMVResourceBean_content_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_content_set(long j, NLEMVResourceBean nLEMVResourceBean, String str);

    public static final native int NLEMVResourceBean_isLoop_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_isLoop_set(long j, NLEMVResourceBean nLEMVResourceBean, int i);

    public static final native boolean NLEMVResourceBean_isMute_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_isMute_set(long j, NLEMVResourceBean nLEMVResourceBean, boolean z);

    public static final native int NLEMVResourceBean_rid_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_rid_set(long j, NLEMVResourceBean nLEMVResourceBean, int i);

    public static final native long NLEMVResourceBean_seqIn_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_seqIn_set(long j, NLEMVResourceBean nLEMVResourceBean, long j2);

    public static final native long NLEMVResourceBean_seqOut_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_seqOut_set(long j, NLEMVResourceBean nLEMVResourceBean, long j2);

    public static final native int NLEMVResourceBean_trackIndex_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_trackIndex_set(long j, NLEMVResourceBean nLEMVResourceBean, int i);

    public static final native long NLEMVResourceBean_trimIn_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_trimIn_set(long j, NLEMVResourceBean nLEMVResourceBean, long j2);

    public static final native long NLEMVResourceBean_trimOut_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_trimOut_set(long j, NLEMVResourceBean nLEMVResourceBean, long j2);

    public static final native String NLEMVResourceBean_type_get(long j, NLEMVResourceBean nLEMVResourceBean);

    public static final native void NLEMVResourceBean_type_set(long j, NLEMVResourceBean nLEMVResourceBean, String str);

    public static final native boolean NLEMediaABConfig_enableHotUpdate_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_enableHotUpdate_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_enableRebuildModelWhenMainTrackChange_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_enableRebuildModelWhenMainTrackChange_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_enableRenderWithStageModel_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_enableRenderWithStageModel_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_enableResourceAsyncRender_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_enableResourceAsyncRender_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_enableSyncModelInAudio_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_enableSyncModelInAudio_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_enableSyncModelInMainTrack_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_enableSyncModelInMainTrack_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_forCanvasMode_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_forCanvasMode_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native boolean NLEMediaABConfig_hotUpdateSwitchTemplateOpt_get(long j, NLEMediaABConfig nLEMediaABConfig);

    public static final native void NLEMediaABConfig_hotUpdateSwitchTemplateOpt_set(long j, NLEMediaABConfig nLEMediaABConfig, boolean z);

    public static final native long NLEMediaAudioInfo_channelSize_get(long j, NLEMediaAudioInfo nLEMediaAudioInfo);

    public static final native void NLEMediaAudioInfo_channelSize_set(long j, NLEMediaAudioInfo nLEMediaAudioInfo, long j2);

    public static final native long NLEMediaAudioInfo_duration_get(long j, NLEMediaAudioInfo nLEMediaAudioInfo);

    public static final native void NLEMediaAudioInfo_duration_set(long j, NLEMediaAudioInfo nLEMediaAudioInfo, long j2);

    public static final native long NLEMediaAudioInfo_sampleFormat_get(long j, NLEMediaAudioInfo nLEMediaAudioInfo);

    public static final native void NLEMediaAudioInfo_sampleFormat_set(long j, NLEMediaAudioInfo nLEMediaAudioInfo, long j2);

    public static final native long NLEMediaAudioInfo_sampleRate_get(long j, NLEMediaAudioInfo nLEMediaAudioInfo);

    public static final native void NLEMediaAudioInfo_sampleRate_set(long j, NLEMediaAudioInfo nLEMediaAudioInfo, long j2);

    public static final native String NLEMediaConfig_defaultFontPath_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_defaultFontPath_set(long j, NLEMediaConfig nLEMediaConfig, String str);

    public static final native boolean NLEMediaConfig_enableCatchExceptionInCallback_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableCatchExceptionInCallback_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableCoexistGlobalEffect_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableCoexistGlobalEffect_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableDestroyingCheck_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableDestroyingCheck_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableGetFirstFrameOptimize_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableGetFirstFrameOptimize_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableGetStateLock_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableGetStateLock_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableImageTemplateConfig_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableImageTemplateConfig_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableLogExecutor_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableLogExecutor_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableOptSmallImagePreview_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableOptSmallImagePreview_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enablePreviewWhenStartCompile_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enablePreviewWhenStartCompile_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableReleaseSurfaceLock_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableReleaseSurfaceLock_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableSetdataSourceAndGetDurationLock_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableSetdataSourceAndGetDurationLock_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_enableVEOperationEvent_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_enableVEOperationEvent_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_forceRenderEffectFilterForFirstThreeFrames_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_forceRenderEffectFilterForFirstThreeFrames_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_lockSetDataSourceAndDestroy_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_lockSetDataSourceAndDestroy_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native double NLEMediaConfig_maxFps_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_maxFps_set(long j, NLEMediaConfig nLEMediaConfig, double d);

    public static final native int NLEMediaConfig_mediaLogLevel_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_mediaLogLevel_set(long j, NLEMediaConfig nLEMediaConfig, int i);

    public static final native double NLEMediaConfig_minFps_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_minFps_set(long j, NLEMediaConfig nLEMediaConfig, double d);

    public static final native String NLEMediaConfig_modelPath_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_modelPath_set(long j, NLEMediaConfig nLEMediaConfig, String str);

    public static final native int NLEMediaConfig_nleImageLinearLayoutShortEdgeMaxLength_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleImageLinearLayoutShortEdgeMaxLength_set(long j, NLEMediaConfig nLEMediaConfig, int i);

    public static final native int NLEMediaConfig_nleImageMaxRenderHeight_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleImageMaxRenderHeight_set(long j, NLEMediaConfig nLEMediaConfig, int i);

    public static final native int NLEMediaConfig_nleImageMaxRenderWidth_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleImageMaxRenderWidth_set(long j, NLEMediaConfig nLEMediaConfig, int i);

    public static final native int NLEMediaConfig_nleImageRenderBackend_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleImageRenderBackend_set(long j, NLEMediaConfig nLEMediaConfig, int i);

    public static final native long NLEMediaConfig_nleMediaAbConfig_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleMediaAbConfig_set(long j, NLEMediaConfig nLEMediaConfig, long j2, NLEMediaABConfig nLEMediaABConfig);

    public static final native long NLEMediaConfig_nleVEGlobalConfig_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleVEGlobalConfig_set(long j, NLEMediaConfig nLEMediaConfig, long j2, NLEVEGlobalConfig nLEVEGlobalConfig);

    public static final native long NLEMediaConfig_nleVEUserConfig_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_nleVEUserConfig_set(long j, NLEMediaConfig nLEMediaConfig, long j2, NLEVEUserConfig nLEVEUserConfig);

    public static final native boolean NLEMediaConfig_reUseFirstAVInfo_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_reUseFirstAVInfo_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native boolean NLEMediaConfig_usingDefaultFpsToMinus1_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_usingDefaultFpsToMinus1_set(long j, NLEMediaConfig nLEMediaConfig, boolean z);

    public static final native String NLEMediaConfig_workSpace_get(long j, NLEMediaConfig nLEMediaConfig);

    public static final native void NLEMediaConfig_workSpace_set(long j, NLEMediaConfig nLEMediaConfig, String str);

    public static final native void NLEMediaMessageListener_change_ownership(NLEMediaMessageListener nLEMediaMessageListener, long j, boolean z);

    public static final native void NLEMediaMessageListener_director_connect(NLEMediaMessageListener nLEMediaMessageListener, long j, boolean z, boolean z2);

    public static final native void NLEMediaMessageListener_onError(long j, NLEMediaMessageListener nLEMediaMessageListener, int i, int i2, float f, String str);

    public static final native void NLEMediaMessageListener_onInfo(long j, NLEMediaMessageListener nLEMediaMessageListener, int i, long j2, float f, String str);

    public static final native void NLEMediaMessageListener_onKeyFrameProcess(long j, NLEMediaMessageListener nLEMediaMessageListener, String str, long j2, String str2);

    public static final native void NLEMediaMessageListener_onKeyFrameProcessWithType(long j, NLEMediaMessageListener nLEMediaMessageListener, String str, long j2, String str2, int i);

    public static final native long NLEMediaVideoInfo_bitrate_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_bitrate_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native long NLEMediaVideoInfo_codec_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_codec_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native long NLEMediaVideoInfo_duration_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_duration_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native double NLEMediaVideoInfo_fps_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_fps_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, double d);

    public static final native long NLEMediaVideoInfo_height_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_height_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native boolean NLEMediaVideoInfo_isImage_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_isImage_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, boolean z);

    public static final native long NLEMediaVideoInfo_keyFrameCount_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_keyFrameCount_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native long NLEMediaVideoInfo_rotation_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_rotation_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native long NLEMediaVideoInfo_width_get(long j, NLEMediaVideoInfo nLEMediaVideoInfo);

    public static final native void NLEMediaVideoInfo_width_set(long j, NLEMediaVideoInfo nLEMediaVideoInfo, long j2);

    public static final native String NLEModelExporterListenerParamBody_strParam_get(long j, NLEModelExporterListenerParamBody nLEModelExporterListenerParamBody);

    public static final native void NLEModelExporterListenerParamBody_strParam_set(long j, NLEModelExporterListenerParamBody nLEModelExporterListenerParamBody, String str);

    public static final native String NLEModelExporterListenerParamBody_videoUrl_get(long j, NLEModelExporterListenerParamBody nLEModelExporterListenerParamBody);

    public static final native void NLEModelExporterListenerParamBody_videoUrl_set(long j, NLEModelExporterListenerParamBody nLEModelExporterListenerParamBody, String str);

    public static final native float NLEPosition_x_get(long j, NLEPosition nLEPosition);

    public static final native void NLEPosition_x_set(long j, NLEPosition nLEPosition, float f);

    public static final native float NLEPosition_y_get(long j, NLEPosition nLEPosition);

    public static final native void NLEPosition_y_set(long j, NLEPosition nLEPosition, float f);

    public static final native float NLERectF_bottom_get(long j, NLERectF nLERectF);

    public static final native void NLERectF_bottom_set(long j, NLERectF nLERectF, float f);

    public static final native float NLERectF_left_get(long j, NLERectF nLERectF);

    public static final native void NLERectF_left_set(long j, NLERectF nLERectF, float f);

    public static final native float NLERectF_right_get(long j, NLERectF nLERectF);

    public static final native void NLERectF_right_set(long j, NLERectF nLERectF, float f);

    public static final native float NLERectF_top_get(long j, NLERectF nLERectF);

    public static final native void NLERectF_top_set(long j, NLERectF nLERectF, float f);

    public static final native void NLEResourceCallback_change_ownership(NLEResourceCallback nLEResourceCallback, long j, boolean z);

    public static final native void NLEResourceCallback_director_connect(NLEResourceCallback nLEResourceCallback, long j, boolean z, boolean z2);

    public static final native void NLEResourceCallback_onError(long j, NLEResourceCallback nLEResourceCallback, int i, String str);

    public static final native void NLEResourceCallback_onProgress(long j, NLEResourceCallback nLEResourceCallback, float f);

    public static final native void NLEResourceCallback_onSuccess(long j, NLEResourceCallback nLEResourceCallback, String str, String str2, boolean z);

    public static final native int NLEResourceManager_cancelTask(long j, NLEResourceManager nLEResourceManager, String str);

    public static final native void NLEResourceManager_change_ownership(NLEResourceManager nLEResourceManager, long j, boolean z);

    public static final native void NLEResourceManager_director_connect(NLEResourceManager nLEResourceManager, long j, boolean z, boolean z2);

    public static final native String NLEResourceManager_fetchResource__SWIG_0(long j, NLEResourceManager nLEResourceManager, String str, long j2, NLEResourceCallback nLEResourceCallback);

    public static final native String NLEResourceManager_fetchResource__SWIG_1(long j, NLEResourceManager nLEResourceManager, String str);

    public static final native int NLEResourceManager_pauseTask(long j, NLEResourceManager nLEResourceManager, String str);

    public static final native int NLEResourceManager_resumeTask__SWIG_0(long j, NLEResourceManager nLEResourceManager, String str, long j2, NLEResourceCallback nLEResourceCallback);

    public static final native int NLEResourceManager_resumeTask__SWIG_1(long j, NLEResourceManager nLEResourceManager, String str);

    public static final native long NLETimeRange_in_get(long j, NLETimeRange nLETimeRange);

    public static final native void NLETimeRange_in_set(long j, NLETimeRange nLETimeRange, long j2);

    public static final native long NLETimeRange_out_get(long j, NLETimeRange nLETimeRange);

    public static final native void NLETimeRange_out_set(long j, NLETimeRange nLETimeRange, long j2);

    public static final native void NLEVEGlobalConfig_addConfig__SWIG_0(long j, NLEVEGlobalConfig nLEVEGlobalConfig, String str, int i);

    public static final native void NLEVEGlobalConfig_addConfig__SWIG_1(long j, NLEVEGlobalConfig nLEVEGlobalConfig, String str, boolean z);

    public static final native void NLEVEGlobalConfig_addConfig__SWIG_2(long j, NLEVEGlobalConfig nLEVEGlobalConfig, int i, int i2);

    public static final native void NLEVEGlobalConfig_addConfig__SWIG_3(long j, NLEVEGlobalConfig nLEVEGlobalConfig, int i, boolean z);

    public static final native void NLEVEGlobalConfig_clearConfig(long j, NLEVEGlobalConfig nLEVEGlobalConfig);

    public static final native void NLEVEGlobalConfig_enableCheckCanvasFilter(long j, NLEVEGlobalConfig nLEVEGlobalConfig, boolean z);

    public static final native void NLEVEUserConfig_addConfig__SWIG_0(long j, NLEVEUserConfig nLEVEUserConfig, String str, int i);

    public static final native void NLEVEUserConfig_addConfig__SWIG_1(long j, NLEVEUserConfig nLEVEUserConfig, String str, boolean z);

    public static final native void NLEVEUserConfig_addConfig__SWIG_2(long j, NLEVEUserConfig nLEVEUserConfig, int i, int i2);

    public static final native void NLEVEUserConfig_addConfig__SWIG_3(long j, NLEVEUserConfig nLEVEUserConfig, int i, boolean z);

    public static final native void NLEVEUserConfig_clearConfig(long j, NLEVEUserConfig nLEVEUserConfig);

    public static final native boolean NLEVideoCompileEncodeSettings_enableHwBufferEncode_get(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native void NLEVideoCompileEncodeSettings_enableHwBufferEncode_set(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings, boolean z);

    public static final native boolean NLEVideoCompileEncodeSettings_isSupportHWEncoder_get(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native void NLEVideoCompileEncodeSettings_isSupportHWEncoder_set(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings, boolean z);

    public static final native long NLEVideoCompileEncodeSettings_mHWEncodeSetting_get(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native void NLEVideoCompileEncodeSettings_mHWEncodeSetting_set(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings, long j2, NLEVideoHWEncodeSettings nLEVideoHWEncodeSettings);

    public static final native long NLEVideoCompileEncodeSettings_mSWEncodeSetting_get(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native void NLEVideoCompileEncodeSettings_mSWEncodeSetting_set(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings, long j2, NLEVideoSWEncodeSettings nLEVideoSWEncodeSettings);

    public static final native boolean NLEVideoCompileEncodeSettings_useHWEncoder_get(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native void NLEVideoCompileEncodeSettings_useHWEncoder_set(long j, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings, boolean z);

    public static final native int NLEVideoEncodeSettings_bitrateMode_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_bitrateMode_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native String NLEVideoEncodeSettings_bitrateSettings_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_bitrateSettings_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, String str);

    public static final native int NLEVideoEncodeSettings_bps_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_bps_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native int NLEVideoEncodeSettings_colorSpace_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_colorSpace_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native int NLEVideoEncodeSettings_compileType_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_compileType_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native boolean NLEVideoEncodeSettings_enableAvInterleave_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableAvInterleave_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableByteVCRemuxVideo_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableByteVCRemuxVideo_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableHdr10BitEncode_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableHdr10BitEncode_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableHwBufferEncode_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableHwBufferEncode_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableInterLeave_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableInterLeave_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableInvisibleWatermark_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableInvisibleWatermark_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enablePreviewWhenStartCompile_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enablePreviewWhenStartCompile_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableRemuxVideoForRotation_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableRemuxVideoForRotation_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableRemuxVideoForShoot_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableRemuxVideoForShoot_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native int NLEVideoEncodeSettings_enableRemuxVideoRes_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableRemuxVideoRes_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native boolean NLEVideoEncodeSettings_enableRemuxVideo_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableRemuxVideo_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableUploadingWhileCompileCancelWriteFile_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableUploadingWhileCompileCancelWriteFile_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_enableUploadingWhileCompile_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_enableUploadingWhileCompile_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native int NLEVideoEncodeSettings_encodeProfile_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_encodeProfile_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native int NLEVideoEncodeSettings_encodeStandard_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_encodeStandard_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native long NLEVideoEncodeSettings_endTime_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_endTime_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2);

    public static final native String NLEVideoEncodeSettings_externalSettingsJsonStr_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_externalSettingsJsonStr_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, String str);

    public static final native int NLEVideoEncodeSettings_fps_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_fps_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native int NLEVideoEncodeSettings_gopSize_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_gopSize_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native long NLEVideoEncodeSettings_hw_video_bps_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_hw_video_bps_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2);

    public static final native boolean NLEVideoEncodeSettings_ignoreJsonBitrate_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_ignoreJsonBitrate_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native float NLEVideoEncodeSettings_imageQuality_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_imageQuality_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, float f);

    public static final native boolean NLEVideoEncodeSettings_isAudioOnly_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_isAudioOnly_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_isSupportHWEncoder_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_isSupportHWEncoder_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native String NLEVideoEncodeSettings_lastCompileHash_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_lastCompileHash_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, String str);

    public static final native long NLEVideoEncodeSettings_mAudioCompileEncodeSetting_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mAudioCompileEncodeSetting_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, NLEAudioCompileEncodeSettings nLEAudioCompileEncodeSettings);

    public static final native boolean NLEVideoEncodeSettings_mAutoModifyResolution_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mAutoModifyResolution_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native String NLEVideoEncodeSettings_mComment_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mComment_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, String str);

    public static final native boolean NLEVideoEncodeSettings_mCompileSoftInfo_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mCompileSoftInfo_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native String NLEVideoEncodeSettings_mDescription_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mDescription_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, String str);

    public static final native long NLEVideoEncodeSettings_mKeyFramePoints_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mKeyFramePoints_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, VecInt vecInt);

    public static final native boolean NLEVideoEncodeSettings_mOptRemuxWithCopy_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mOptRemuxWithCopy_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_mReEncodeOpt_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mReEncodeOpt_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native boolean NLEVideoEncodeSettings_mRecordingMp4_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mRecordingMp4_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native int NLEVideoEncodeSettings_mResolutionAlign_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mResolutionAlign_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, int i);

    public static final native boolean NLEVideoEncodeSettings_mTransitionKeyframeEnable_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mTransitionKeyframeEnable_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, boolean z);

    public static final native long NLEVideoEncodeSettings_mVideoCompileEncodeSetting_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mVideoCompileEncodeSetting_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native long NLEVideoEncodeSettings_mVideoInvisibleWatermark_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mVideoInvisibleWatermark_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, NLEVideoInvisibleWatermark nLEVideoInvisibleWatermark);

    public static final native long NLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mVideoWatermarkCompileEncodeSetting_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, NLEVideoCompileEncodeSettings nLEVideoCompileEncodeSettings);

    public static final native long NLEVideoEncodeSettings_mWatermarkParam_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_mWatermarkParam_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, NLEWatermarkParam nLEWatermarkParam);

    public static final native long NLEVideoEncodeSettings_metaMap_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_metaMap_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, MapStrStr mapStrStr);

    public static final native long NLEVideoEncodeSettings_nremuxBitrate_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_nremuxBitrate_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2);

    public static final native long NLEVideoEncodeSettings_outputSize_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    public static final native void NLEVideoEncodeSettings_outputSize_set(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings, long j2, PairIntInt pairIntInt);

    public static final native int NLEVideoEncodeSettings_remuxSizeLimit_get(long j, NLEVideoEncodeSettings nLEVideoEncodeSettings);

    pu
~~~

### additional: com/unity3d/services/ads/video/VideoPlayerView.java
~~~java
package com.unity3d.services.ads.video;

import android.content.Context;
import android.media.AudioManager;
import android.media.MediaPlayer;
import android.os.Build;
import android.widget.VideoView;
import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.webview.WebViewEventCategory;
import com.unity3d.services.core.webview.bridge.IEventSender;
import com.unity3d.services.core.webview.bridge.SharedInstances;
import java.util.Timer;
import java.util.TimerTask;

/* loaded from: classes39.dex */
public class VideoPlayerView extends VideoView {
    private AudioManager _audioManager;
    private final IEventSender _eventSender;
    private boolean _infoListenerEnabled;
    private MediaPlayer _mediaPlayer;
    private Timer _prepareTimer;
    private int _progressEventInterval;
    private Timer _videoTimer;
    private String _videoUrl;
    private Float _volume;

    public VideoPlayerView(Context context) {
        this(context, SharedInstances.INSTANCE.getWebViewEventSender());
    }

    public VideoPlayerView(Context context, IEventSender iEventSender) {
        super(context);
        this._progressEventInterval = 500;
        this._mediaPlayer = null;
        this._volume = null;
        this._infoListenerEnabled = true;
        this._audioManager = null;
        this._eventSender = iEventSender;
    }

    private void startPrepareTimer(long j) {
        Timer timer = new Timer();
        this._prepareTimer = timer;
        timer.schedule(new TimerTask() { // from class: com.unity3d.services.ads.video.VideoPlayerView.2
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                boolean z;
                try {
                    z = VideoPlayerView.this.isPlaying();
                    if (z) {
                        return;
                    }
                    try {
                        VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PREPARE_TIMEOUT, VideoPlayerView.this._videoUrl);
                        DeviceLog.error("Video player prepare timeout: " + VideoPlayerView.this._videoUrl);
                    } catch (IllegalStateException e) {
                        e = e;
                        DeviceLog.exception("Exception while preparing timer", e);
                        VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.ILLEGAL_STATE, VideoPlayerEvent.PREPARE_TIMEOUT, VideoPlayerView.this._videoUrl, Boolean.valueOf(z));
                    }
                } catch (IllegalStateException e2) {
                    e = e2;
                    z = false;
                }
            }
        }, j);
    }

    private void startVideoProgressTimer() {
        Timer timer = new Timer();
        this._videoTimer = timer;
        TimerTask timerTask = new TimerTask() { // from class: com.unity3d.services.ads.video.VideoPlayerView.1
            @Override // java.util.TimerTask, java.lang.Runnable
            public void run() {
                boolean z;
                try {
                    z = VideoPlayerView.this.isPlaying();
                    try {
                        VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PROGRESS, Integer.valueOf(VideoPlayerView.this.getCurrentPosition()));
                    } catch (IllegalStateException e) {
                        e = e;
                        DeviceLog.exception("Exception while sending current position to webapp", e);
                        VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.ILLEGAL_STATE, VideoPlayerEvent.PROGRESS, VideoPlayerView.this._videoUrl, Boolean.valueOf(z));
                    }
                } catch (IllegalStateException e2) {
                    e = e2;
                    z = false;
                }
            }
        };
        int i = this._progressEventInterval;
        timer.scheduleAtFixedRate(timerTask, i, i);
    }

    public int getProgressEventInterval() {
        return this._progressEventInterval;
    }

    public int[] getVideoViewRectangle() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        return new int[]{iArr[0], iArr[1], getMeasuredWidth(), getMeasuredHeight()};
    }

    public float getVolume() {
        return this._volume.floatValue();
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void pause() {
        try {
            super.pause();
            if (Build.VERSION.SDK_INT < 26) {
                AudioManager audioManager = this._audioManager;
                if (audioManager != null) {
                    audioManager.abandonAudioFocus(null);
                }
            } else {
                setAudioFocusRequest(0);
            }
            stopVideoProgressTimer();
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PAUSE, this._videoUrl);
        } catch (Exception e) {
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PAUSE_ERROR, this._videoUrl);
            DeviceLog.exception("Error pausing video", e);
        }
    }

    public void play() {
        DeviceLog.entered();
        setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.unity3d.services.ads.video.VideoPlayerView.5
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                if (mediaPlayer != null) {
                    VideoPlayerView.this._mediaPlayer = mediaPlayer;
                }
                VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.COMPLETED, VideoPlayerView.this._videoUrl);
                VideoPlayerView.this.stopVideoProgressTimer();
            }
        });
        try {
            start();
            stopVideoProgressTimer();
            startVideoProgressTimer();
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PLAY, this._videoUrl);
        } catch (IllegalStateException unused) {
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.ILLEGAL_STATE, this._videoUrl, Boolean.FALSE);
        }
    }

    public boolean prepare(String str, final float f, int i) {
        DeviceLog.entered();
        this._videoUrl = str;
        setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.unity3d.services.ads.video.VideoPlayerView.3
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                VideoPlayerView.this.stopPrepareTimer();
                if (mediaPlayer != null) {
                    VideoPlayerView.this._mediaPlayer = mediaPlayer;
                }
                VideoPlayerView.this.setVolume(Float.valueOf(f));
                VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PREPARED, VideoPlayerView.this._videoUrl, Integer.valueOf(mediaPlayer.getDuration()), Integer.valueOf(mediaPlayer.getVideoWidth()), Integer.valueOf(mediaPlayer.getVideoHeight()));
            }
        });
        setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.unity3d.services.ads.video.VideoPlayerView.4
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i2, int i3) {
                VideoPlayerView.this.stopPrepareTimer();
                if (mediaPlayer != null) {
                    VideoPlayerView.this._mediaPlayer = mediaPlayer;
                }
                VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.GENERIC_ERROR, VideoPlayerView.this._videoUrl, Integer.valueOf(i2), Integer.valueOf(i3));
                VideoPlayerView.this.stopVideoProgressTimer();
                return true;
            }
        });
        setInfoListenerEnabled(this._infoListenerEnabled);
        if (i > 0) {
            startPrepareTimer(i);
        }
        try {
            if (Build.VERSION.SDK_INT < 26) {
                AudioManager audioManager = (AudioManager) getContext().getSystemService("audio");
                this._audioManager = audioManager;
                if (audioManager != null) {
                    audioManager.requestAudioFocus(null, 3, 2);
                }
            } else {
                setAudioFocusRequest(2);
            }
            setVideoPath(this._videoUrl);
            return true;
        } catch (Exception e) {
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.PREPARE_ERROR, this._videoUrl);
            DeviceLog.exception("Error preparing video: " + this._videoUrl, e);
            return false;
        }
    }

    @Override // android.widget.VideoView, android.widget.MediaController.MediaPlayerControl
    public void seekTo(int i) {
        try {
            super.seekTo(i);
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.SEEKTO, this._videoUrl);
        } catch (Exception e) {
            this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.SEEKTO_ERROR, this._videoUrl);
            DeviceLog.exception("Error seeking video", e);
        }
    }

    public void setInfoListenerEnabled(boolean z) {
        this._infoListenerEnabled = z;
        if (z) {
            setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.unity3d.services.ads.video.VideoPlayerView.6
                @Override // android.media.MediaPlayer.OnInfoListener
                public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                    VideoPlayerView.this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.INFO, VideoPlayerView.this._videoUrl, Integer.valueOf(i), Integer.valueOf(i2));
                    return true;
                }
            });
        } else {
            setOnInfoListener(null);
        }
    }

    public void setProgressEventInterval(int i) {
        this._progressEventInterval = i;
        if (this._videoTimer != null) {
            stopVideoProgressTimer();
            startVideoProgressTimer();
        }
    }

    public void setVolume(Float f) {
        try {
            this._mediaPlayer.setVolume(f.floatValue(), f.floatValue());
            this._volume = f;
        } catch (Exception e) {
            DeviceLog.exception("MediaPlayer generic error", e);
        }
    }

    public void stop() {
        stopPlayback();
        stopVideoProgressTimer();
        if (Build.VERSION.SDK_INT < 26) {
            AudioManager audioManager = this._audioManager;
            if (audioManager != null) {
                audioManager.abandonAudioFocus(null);
            }
        } else {
            setAudioFocusRequest(0);
        }
        this._eventSender.sendEvent(WebViewEventCategory.VIDEOPLAYER, VideoPlayerEvent.STOP, this._videoUrl);
    }

    public void stopPrepareTimer() {
        Timer timer = this._prepareTimer;
        if (timer != null) {
            timer.cancel();
            this._prepareTimer.purge();
            this._prepareTimer = null;
        }
    }

    public void stopVideoProgressTimer() {
        Timer timer = this._videoTimer;
        if (timer != null) {
            timer.cancel();
            this._videoTimer.purge();
            this._videoTimer = null;
        }
    }
}

~~~

### additional: com/o/zzz/dynamicmodule/im/imsharedialog/beans/VideoShareBean.java
~~~java
package com.o.zzz.dynamicmodule.im.imsharedialog.beans;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes3.dex */
public class VideoShareBean extends BaseShareBean {
    public static final Parcelable.Creator<VideoShareBean> CREATOR = new z();
    private static final String TAG = "VideoShareBean";
    public int height;
    public boolean isAnonymous;
    public int pgc;
    public long postId;
    public String thumbUrl;
    public String title;
    public byte videoType;
    public String videoUrl;
    public int width;

    final class z implements Parcelable.Creator<VideoShareBean> {
        @Override // android.os.Parcelable.Creator
        public final VideoShareBean createFromParcel(Parcel parcel) {
            return new VideoShareBean(parcel, 0);
        }

        @Override // android.os.Parcelable.Creator
        public final VideoShareBean[] newArray(int i) {
            return new VideoShareBean[i];
        }
    }

    private VideoShareBean(Parcel parcel) {
        super(parcel);
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.thumbUrl = parcel.readString();
        this.postId = parcel.readLong();
        this.videoUrl = parcel.readString();
        this.title = parcel.readString();
        this.pgc = parcel.readInt();
        this.videoType = parcel.readByte();
        this.isAnonymous = parcel.readByte() == 1;
    }

    /* synthetic */ VideoShareBean(Parcel parcel, int i) {
        this(parcel);
    }

    public VideoShareBean(String str, String str2, int i, int i2, int i3, String str3, long j, String str4, String str5, int i4, byte b, boolean z2) {
        super(4, str, str2, i);
        this.width = i2;
        this.height = i3;
        this.thumbUrl = str3;
        this.postId = j;
        this.videoUrl = str4;
        this.title = str5;
        this.pgc = i4;
        this.videoType = b;
        this.isAnonymous = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.o.zzz.dynamicmodule.im.imsharedialog.beans.BaseShareBean
    public Object getReportId() {
        return Long.valueOf(this.postId);
    }

    @Override // com.o.zzz.dynamicmodule.im.imsharedialog.beans.BaseShareBean, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.width);
        parcel.writeInt(this.height);
        parcel.writeString(this.thumbUrl);
        parcel.writeLong(this.postId);
        parcel.writeString(this.videoUrl);
        parcel.writeString(this.title);
        parcel.writeInt(this.pgc);
        parcel.writeByte(this.videoType);
        parcel.writeByte(this.isAnonymous ? (byte) 1 : (byte) 0);
    }
}

~~~

### additional: com/o/zzz/dynamicmodule/im/imsharedialog/beans/AtlasShareBean.java
~~~java
package com.o.zzz.dynamicmodule.im.imsharedialog.beans;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata
/* loaded from: classes3.dex */
public final class AtlasShareBean extends BaseShareBean {

    @NotNull
    public static final z CREATOR = new z(null);

    @NotNull
    private static final String TAG = "AtlasShareBean";
    private int height;
    private boolean isAnonymous;
    private byte isPictureText;
    private int pgc;
    private long postId;

    @Nullable
    private String thumbUrl;

    @Nullable
    private String title;

    @Nullable
    private String videoUrl;
    private int width;

    public static final class z implements Parcelable.Creator<AtlasShareBean> {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @Override // android.os.Parcelable.Creator
        public final AtlasShareBean createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AtlasShareBean(parcel, null);
        }

        @Override // android.os.Parcelable.Creator
        public final AtlasShareBean[] newArray(int i) {
            return new AtlasShareBean[i];
        }
    }

    private AtlasShareBean(Parcel parcel) {
        super(parcel);
        this.width = parcel.readInt();
        this.height = parcel.readInt();
        this.thumbUrl = parcel.readString();
        this.postId = parcel.readLong();
        this.videoUrl = parcel.readString();
        this.title = parcel.readString();
        this.pgc = parcel.readInt();
        this.isPictureText = parcel.readByte();
        this.isAnonymous = parcel.readByte() == 1;
    }

    public /* synthetic */ AtlasShareBean(Parcel parcel, DefaultConstructorMarker defaultConstructorMarker) {
        this(parcel);
    }

    public AtlasShareBean(@Nullable String str, @Nullable String str2, int i, int i2, int i3, @Nullable String str3, long j, @Nullable String str4, @Nullable String str5, int i4, byte b, boolean z2) {
        super(4, str, str2, i);
        this.width = i2;
        this.height = i3;
        this.thumbUrl = str3;
        this.postId = j;
        this.videoUrl = str4;
        this.title = str5;
        this.pgc = i4;
        this.isPictureText = b;
        this.isAnonymous = z2;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getPgc() {
        return this.pgc;
    }

    public final long getPostId() {
        return this.postId;
    }

    @Override // com.o.zzz.dynamicmodule.im.imsharedialog.beans.BaseShareBean
    @NotNull
    public Object getReportId() {
        return Long.valueOf(this.postId);
    }

    @Nullable
    public final String getThumbUrl() {
        return this.thumbUrl;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final int getWidth() {
        return this.width;
    }

    public final boolean isAnonymous() {
        return this.isAnonymous;
    }

    public final byte isPictureText() {
        return this.isPictureText;
    }

    public final void setAnonymous(boolean z2) {
        this.isAnonymous = z2;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setPgc(int i) {
        this.pgc = i;
    }

    public final void setPictureText(byte b) {
        this.isPictureText = b;
    }

    public final void setPostId(long j) {
        this.postId = j;
    }

    public final void setThumbUrl(@Nullable String str) {
        this.thumbUrl = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    @Override // com.o.zzz.dynamicmodule.im.imsharedialog.beans.BaseShareBean, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, i);
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeString(this.thumbUrl);
        dest.writeLong(this.postId);
        dest.writeString(this.videoUrl);
        dest.writeString(this.title);
        dest.writeInt(this.pgc);
        dest.writeByte(this.isPictureText);
        dest.writeByte(this.isAnonymous ? (byte) 1 : (byte) 0);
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
        View inflate = viewStub.inflate();
        this.h = inflate;
        this.i = plb.w(inflate);
        this.h.setVisibility(8);
        this.h.findViewById(C2433R.id.timeline_coin_silent_btn).setOnClickListener(this);
    }

    public void setSilentStyleOrNormalStyle(boolean z2) {
        u6p u6pVar = this.p;
        if (z2) {
            u6pVar.z(4);
        } else {
            u6pVar.x(4);
        }
        qdp.w(new Runnable() { // from class: video.like.k6p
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

    public void setSupportMultiMedia(boolean z2) {
        this.f3720m = z2;
        if (TextUtils.isEmpty(this.y.getText())) {
            if (z2) {
                this.f.setVisibility(0);
            } else {
                this.f.setVisibility(8);
            }
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (this.l) {
            super.setVisibility(i);
        }
    }
}

~~~

### additional: com/my/target/p1.java
~~~java
package com.my.target;

import android.content.Context;
import android.net.TrafficStats;
import com.my.target.b2;
import com.vungle.ads.internal.presenter.MRAIDPresenter;
import java.io.File;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import video.like.myq;
import video.like.txs;
import video.like.uhs;
import video.like.zft;

/* loaded from: classes39.dex */
public final class p1 {
    public final List z;

    public class z implements b2.z {
        public final /* synthetic */ String w;

        /* renamed from: x, reason: collision with root package name */
        public final /* synthetic */ zft f3659x;
        public final /* synthetic */ CountDownLatch y;
        public final /* synthetic */ myq z;

        public z(p1 p1Var, myq myqVar, CountDownLatch countDownLatch, zft zftVar, String str) {
            this.z = myqVar;
            this.y = countDownLatch;
            this.f3659x = zftVar;
            this.w = str;
        }

        @Override // com.my.target.b2.z
        public final void a(Object obj) {
            this.z.w = (String) obj;
            this.y.countDown();
        }

        @Override // com.my.target.b2.z
        public final void z() {
            this.z.w = null;
            this.y.countDown();
            this.f3659x.y.y(0, 1, 4001, "videoUrl=" + this.w);
        }
    }

    public p1(List list) {
        this.z = list;
    }

    public final void z(final Context context) {
        if (txs.y()) {
            uhs.a(null, "VideoLoaderUtils: Method load called from main thread");
            return;
        }
        CountDownLatch countDownLatch = new CountDownLatch(this.z.size());
        for (zft zftVar : this.z) {
            myq myqVar = (myq) zftVar.z;
            final String str = myqVar.z;
            final z zVar = new z(this, myqVar, countDownLatch, zftVar, str);
            final j1 j1Var = j1.y;
            if (j1Var == null) {
                synchronized (o2.class) {
                    try {
                        j1Var = j1.y;
                        if (j1Var == null) {
                            j1Var = new j1();
                            j1.y = j1Var;
                        }
                    } finally {
                    }
                }
            }
            txs.z.execute(new Runnable() { // from class: video.like.ydt
                /* JADX WARN: Removed duplicated region for block: B:29:0x0123  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    String absolutePath;
                    HttpURLConnection httpURLConnection;
                    int responseCode;
                    StringBuilder sb;
                    com.my.target.j1 j1Var2 = com.my.target.j1.this;
                    String str2 = str;
                    if (j1Var2.y(str2, zVar)) {
                        uhs.u(null, "VideoLoader: can't load. Video already loading");
                        return;
                    }
                    Context applicationContext = context.getApplicationContext();
                    new ogt();
                    mdt mdtVar = new mdt();
                    trt u = trt.u(applicationContext);
                    if (u != null) {
                        synchronized (u) {
                            u.c();
                            File x2 = u.x(str2, ".mp4");
                            if (x2.exists()) {
                                uhs.u(null, "DiskCache: Get path - " + x2.getPath());
                                try {
                                    absolutePath = x2.getAbsolutePath();
                                } catch (Throwable th) {
                                    uhs.x(null, "DiskCache: exception - " + th);
                                }
                            }
                            absolutePath = null;
                        }
                        mdtVar.f16076x = absolutePath;
                        if (absolutePath == null) {
                            try {
                                uhs.u(null, "HttpVideoRequest: Send video request - " + str2);
                                TrafficStats.setThreadStatsTag(98543098);
                                httpURLConnection = (HttpURLConnection) new URL(str2).openConnection();
                            } catch (Throwable th2) {
                                th = th2;
                                httpURLConnection = null;
                            }
                            try {
                                httpURLConnection.setReadTimeout(10000);
                                httpURLConnection.setConnectTimeout(10000);
                                httpURLConnection.setInstanceFollowRedirects(true);
                                httpURLConnection.setRequestProperty("connection", MRAIDPresenter.CLOSE);
                                uhs.v(httpURLConnection);
                                httpURLConnection.connect();
                                responseCode = httpURLConnection.getResponseCode();
                                mdtVar.y = responseCode;
                            } catch (Throwable th3) {
                                th = th3;
                                mdtVar.z = false;
                                mdtVar.w = th.getMessage();
                                uhs.u(null, "HttpVideoRequest: Video request error - " + mdtVar.w);
                                if (httpURLConnection != null) {
                                }
                                j1Var2.z(str2, (String) mdtVar.f16076x);
                            }
                            if (responseCode == 200) {
                                File v = u.v(httpURLConnection.getInputStream(), str2);
                                if (v != null) {
                                    mdtVar.f16076x = v.getAbsolutePath();
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                } else {
                                    mdtVar.z = false;
                                    mdtVar.w = "Video request error - can't save video to disk cache";
                                    sb = new StringBuilder("HttpVideoRequest: ");
                                    sb.append(mdtVar.w);
                                }
                            } else {
                                mdtVar.z = false;
                                mdtVar.w = "Video request error - response code " + responseCode;
                                sb = new StringBuilder("HttpVideoRequest: ");
                                sb.append(mdtVar.w);
                            }
                            uhs.u(null, sb.toString());
                            if (httpURLConnection != null) {
                            }
                        }
                    } else {
                        uhs.u(null, "HttpVideoRequest: Unable to open disk cache and load/save video " + str2);
                        mdtVar.z = false;
                    }
                    j1Var2.z(str2, (String) mdtVar.f16076x);
                }
            });
        }
        try {
            countDownLatch.await();
            uhs.u(null, "VideoLoaderUtils: success media loading");
        } catch (InterruptedException unused) {
            uhs.u(null, "VideoLoaderUtils: awaiting media files load failed");
        }
    }
}

~~~

### additional: com/yy/sdk/protocol/videocommunity/DuetV2Info.java
~~~java
package com.yy.sdk.protocol.videocommunity;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.sdk.module.videocommunity.data.TopicBaseData;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.uid.Uid;
import sg.bigo.svcapi.proto.InvalidProtocolData;
import video.like.b1l;
import video.like.h1l;
import video.like.o2g;
import video.like.sii;

/* loaded from: classes3.dex */
public class DuetV2Info extends TopicBaseData implements Parcelable, o2g {
    public static final Parcelable.Creator<DuetV2Info> CREATOR = new z();
    public static final String KEY_JSON_MUSIC_ID = "music_id";
    public static final String KEY_JSON_NICK_NAME = "nick_name";
    public static final String KEY_JSON_POSTER_UID = "poster_uid";
    public static final String KEY_JSON_POSTER_UID64 = "poster_uid64";
    public static final String KEY_JSON_POST_ID = "post_id";
    public static final String KEY_JSON_SOUND_ID = "sound_id";
    public static final String KEY_JSON_VIDEO_COVER = "video_cover";
    public static final String KEY_JSON_VIDEO_URL = "video_url";
    public static final String KEY_ROOT_VIDEO_INFO = "root_video_info";
    public String bgUrl;
    public String coverUrl;
    public long duetId;

    @Nullable
    private long musicId;

    @Nullable
    private String nickName;
    public Map<String, String> otherValue;
    public int postCount;

    @Nullable
    private long postId;

    @Nullable
    private Uid posterUid;

    @Nullable
    private long soundId;

    @Nullable
    private String videoCover;

    @Nullable
    private String videoUrl;

    final class z implements Parcelable.Creator<DuetV2Info> {
        @Override // android.os.Parcelable.Creator
        public final DuetV2Info createFromParcel(Parcel parcel) {
            return new DuetV2Info(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final DuetV2Info[] newArray(int i) {
            return new DuetV2Info[i];
        }
    }

    public DuetV2Info() {
        this.otherValue = new HashMap();
        this.posterUid = Uid.invalidUid();
    }

    protected DuetV2Info(Parcel parcel) {
        this.otherValue = new HashMap();
        this.posterUid = Uid.invalidUid();
        this.duetId = parcel.readLong();
        this.coverUrl = parcel.readString();
        this.bgUrl = parcel.readString();
        this.postCount = parcel.readInt();
        int readInt = parcel.readInt();
        this.otherValue = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.otherValue.put(parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Nullable
    public long getMusicId() {
        return this.musicId;
    }

    @Nullable
    public String getNickName() {
        return this.nickName;
    }

    @Nullable
    public long getPostId() {
        return this.postId;
    }

    @Nullable
    public Uid getPosterUid() {
        return this.posterUid;
    }

    @Nullable
    public long getSoundId() {
        return this.soundId;
    }

    @Nullable
    public String getVideoCover() {
        return this.videoCover;
    }

    @Nullable
    public String getVideoUrl() {
        return this.videoUrl;
    }

    public void initRootVideoInfo() {
        Map<String, String> map = this.otherValue;
        if (map == null || !map.containsKey(KEY_ROOT_VIDEO_INFO)) {
            return;
        }
        String str = this.otherValue.get(KEY_ROOT_VIDEO_INFO);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            String optString = jSONObject.optString("post_id");
            if (!TextUtils.isEmpty(optString)) {
                this.postId = Long.parseLong(optString);
            }
            String optString2 = jSONObject.optString(KEY_JSON_POSTER_UID64);
            if (TextUtils.isEmpty(optString2)) {
                this.posterUid = Uid.from(jSONObject.optString(KEY_JSON_POSTER_UID));
            } else {
                this.posterUid = Uid.from(optString2);
            }
            this.videoCover = jSONObject.optString(KEY_JSON_VIDEO_COVER);
            this.videoUrl = jSONObject.optString("video_url");
            this.nickName = jSONObject.optString("nick_name");
            String optString3 = jSONObject.optString("music_id");
            if (!TextUtils.isEmpty(optString3)) {
                this.musicId = Long.parseLong(optString3);
            }
            String optString4 = jSONObject.optString(KEY_JSON_SOUND_ID);
            if (TextUtils.isEmpty(optString4)) {
                return;
            }
            this.soundId = Long.parseLong(optString4);
        } catch (JSONException unused) {
        }
    }

    @Override // video.like.o2g
    public ByteBuffer marshall(ByteBuffer byteBuffer) {
        byteBuffer.putLong(this.duetId);
        h1l.b(this.coverUrl, byteBuffer);
        h1l.b(this.bgUrl, byteBuffer);
        byteBuffer.putInt(this.postCount);
        h1l.a(byteBuffer, this.otherValue, String.class);
        return byteBuffer;
    }

    @Override // video.like.o2g
    public int size() {
        return h1l.x(this.otherValue) + h1l.z(this.bgUrl) + h1l.z(this.coverUrl) + 12;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("DuetV2Info{duetId=");
        sb.append(this.duetId);
        sb.append(",coverUrl=");
        sb.append(this.coverUrl);
        sb.append(",bgUrl=");
        sb.append(this.bgUrl);
        sb.append(",postCount=");
        sb.append(this.postCount);
        sb.append(",otherValue=");
        return sii.y(sb, this.otherValue, "}");
    }

    @Override // video.like.o2g
    public void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.duetId = byteBuffer.getLong();
            this.coverUrl = b1l.z(byteBuffer);
            this.bgUrl = b1l.z(byteBuffer);
            this.postCount = byteBuffer.getInt();
            h1l.i(byteBuffer, this.otherValue, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.duetId);
        parcel.writeString(this.coverUrl);
        parcel.writeString(this.bgUrl);
        parcel.writeInt(this.postCount);
        parcel.writeInt(this.otherValue.size());
        for (Map.Entry<String, String> entry : this.otherValue.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }
}

~~~

### additional: com/yy/sdk/module/videocommunity/data/MSenseArMaterial.java
~~~java
package com.yy.sdk.module.videocommunity.data;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.vk.silentauth.SilentAuthInfo;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.svcapi.proto.InvalidProtocolData;
import video.like.b1l;
import video.like.bt4;
import video.like.cyc;
import video.like.h1l;
import video.like.hrp;
import video.like.o2g;
import video.like.sii;
import video.like.xyc;

/* loaded from: classes3.dex */
public class MSenseArMaterial implements Parcelable, o2g, cyc {
    public static final Parcelable.Creator<MSenseArMaterial> CREATOR = new z();
    private static final String FACE_RECOG = "faceRecog";
    private static final String STICKER_AGGREGATE_TYPE = "aggregate_type";
    private static final String STICKER_CHILDREN_IDS = "children_ids";
    private static final String STICKER_EFFECT_LIMIT = "effect_limit";
    public static final String STICKER_ENGINE_SCRIPTID = "engineScriptId";
    private static final String STICKER_HASH_TAG = "hash_tag";
    private static final String STICKER_MODEL_ID = "modelId";
    private static final String STICKER_MODEL_TYPE = "modelType";
    private static final String STICKER_MUSIC_ID = "music_id";
    private static final String STICKER_MUSIC_TYPE = "music_type";
    private static final String STICKER_PARENT_ID = "parent_id";
    public static final String STICKER_TYPE = "subType";
    private static final String STICKER_VIDEO_URL = "videoUrl";
    private static final String TAG = "MSenseArMaterial";
    private static final String USER_LEVEL = "level";
    public String actionIds;
    public int apilevel;
    public String descriptionText;
    public int groupId;
    public String id;
    public String materialFileId;
    public String materialInstructions;
    public String materials;
    public String name;
    public Map<String, String> otherAttrVal;
    public String requestId;
    public int senseArId;
    public byte shrinkRatio;
    public int sortIndex;
    public String thumbnail;
    public byte type;
    public int version;

    final class z implements Parcelable.Creator<MSenseArMaterial> {
        @Override // android.os.Parcelable.Creator
        public final MSenseArMaterial createFromParcel(Parcel parcel) {
            return new MSenseArMaterial(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final MSenseArMaterial[] newArray(int i) {
            return new MSenseArMaterial[i];
        }
    }

    public MSenseArMaterial() {
        this.otherAttrVal = new HashMap();
    }

    protected MSenseArMaterial(Parcel parcel) {
        this.otherAttrVal = new HashMap();
        this.senseArId = parcel.readInt();
        this.groupId = parcel.readInt();
        this.sortIndex = parcel.readInt();
        this.version = parcel.readInt();
        this.apilevel = parcel.readInt();
        this.descriptionText = parcel.readString();
        this.id = parcel.readString();
        this.thumbnail = parcel.readString();
        this.name = parcel.readString();
        this.shrinkRatio = parcel.readByte();
        this.materialFileId = parcel.readString();
        this.requestId = parcel.readString();
        this.type = parcel.readByte();
        this.materialInstructions = parcel.readString();
        this.materials = parcel.readString();
        this.actionIds = parcel.readString();
        int readInt = parcel.readInt();
        this.otherAttrVal = new HashMap(readInt);
        for (int i = 0; i < readInt; i++) {
            this.otherAttrVal.put(parcel.readString(), parcel.readString());
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public int getAggregateType() {
        Map<String, String> map = this.otherAttrVal;
        if (map != null && map.containsKey(STICKER_AGGREGATE_TYPE)) {
            String str = this.otherAttrVal.get(STICKER_AGGREGATE_TYPE);
            if (String.valueOf(1).equals(str)) {
                return 1;
            }
            if (String.valueOf(2).equals(str)) {
                return 2;
            }
        }
        return 0;
    }

    @Nullable
    public List<Integer> getChildren() {
        if (this.otherAttrVal == null || getAggregateType() != 1 || !this.otherAttrVal.containsKey(STICKER_CHILDREN_IDS)) {
            return null;
        }
        String str = this.otherAttrVal.get(STICKER_CHILDREN_IDS);
        ArrayList arrayList = new ArrayList();
        try {
            if (!TextUtils.isEmpty(str)) {
                for (String str2 : str.split("\\|")) {
                    arrayList.add(Integer.valueOf(Integer.parseInt(str2)));
                }
            }
        } catch (NumberFormatException e) {
            hrp.w(TAG, "getChildren NumberFormatException, childIds=" + str, e);
        }
        return arrayList;
    }

    public int getEffectLimit() {
        Map<String, String> map = this.otherAttrVal;
        if (map == null || !map.containsKey(STICKER_EFFECT_LIMIT)) {
            return 0;
        }
        try {
            return Integer.parseInt(this.otherAttrVal.get(STICKER_EFFECT_LIMIT));
        } catch (NumberFormatException e) {
            hrp.x(TAG, "getEffectLimit NumberFormatException, " + e.getMessage());
            return 0;
        }
    }

    public int getEngineScriptId() {
        Map<String, String> map = this.otherAttrVal;
        if (map == null || !map.containsKey(STICKER_ENGINE_SCRIPTID)) {
            return 0;
        }
        try {
            return Integer.valueOf(this.otherAttrVal.get(STICKER_ENGINE_SCRIPTID)).intValue();
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public int getFaceDetectPointModel() {
        Map<String, String> map = this.otherAttrVal;
        if (map != null && map.containsKey(STICKER_MODEL_TYPE)) {
            if (String.valueOf(1).equals(this.otherAttrVal.get(STICKER_MODEL_TYPE))) {
                return 1;
            }
        }
        return 2;
    }

    @Nullable
    public List<Integer> getModelIds() {
        Map<String, String> map = this.otherAttrVal;
        if (map == null || !map.containsKey(STICKER_MODEL_ID)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String str = this.otherAttrVal.get(STICKER_MODEL_ID);
        if (!TextUtils.isEmpty(str) && !TextUtils.equals("0", str)) {
            for (String str2 : str.split("\\|")) {
                try {
                    Integer valueOf = Integer.valueOf(str2);
                    if (valueOf.intValue() > 0) {
                        arrayList.add(valueOf);
                    }
                } catch (Exception unused) {
                }
            }
        }
        return arrayList;
    }

    public boolean getNeedFace() {
        return !this.otherAttrVal.containsKey(FACE_RECOG) || "1".equals(this.otherAttrVal.get(FACE_RECOG));
    }

    public int getParent() {
        if (this.otherAttrVal == null || getAggregateType() != 2 || !this.otherAttrVal.containsKey(STICKER_PARENT_ID)) {
            return 0;
        }
        String str = this.otherAttrVal.get(STICKER_PARENT_ID);
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return Integer.valueOf(str).intValue();
        } catch (NumberFormatException e) {
            hrp.w(TAG, "getParent NumberFormatException, parent=" + str, e);
            return 0;
        }
    }

    public long getStickerMusicId() {
        Map<String, String> map = this.otherAttrVal;
        if (map == null || !map.containsKey("music_id")) {
            return 0L;
        }
        String str = this.otherAttrVal.get("music_id");
        try {
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (NumberFormatException e) {
            hrp.x(TAG, "getStickerMusicId NumberFormatException, e=" + e);
            return 0L;
        }
    }

    public int getStickerMusicType() {
        Map<String, String> map = this.otherAttrVal;
        if (map == null || !map.containsKey(STICKER_MUSIC_TYPE)) {
            return 0;
        }
        String str = this.otherAttrVal.get(STICKER_MUSIC_TYPE);
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            hrp.x(TAG, "getStickerMusicType NumberFormatException, e=" + e);
            return 0;
        }
    }

    public int getStickerType() {
        int parseInt;
        Map<String, String> map = this.otherAttrVal;
        if (map == null || !map.containsKey("subType")) {
            return 0;
        }
        String str = this.otherAttrVal.get("subType");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            parseInt = Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            bt4.z("getStickerType error: ", str, TAG);
        }
        if (parseInt < 0 || parseInt > 11) {
            return 0;
        }
        return parseInt;
    }

    @Nullable
    public String getStickerVideoUrl() {
        return this.otherAttrVal.get(STICKER_VIDEO_URL);
    }

    public int getUserLevel() {
        Map<String, String> map = this.otherAttrVal;
        if (map != null && map.containsKey("level")) {
            try {
                return Integer.valueOf(this.otherAttrVal.get("level")).intValue();
            } catch (NumberFormatException unused) {
            }
        }
        return 0;
    }

    @Override // video.like.o2g
    public ByteBuffer marshall(ByteBuffer byteBuffer) {
        byteBuffer.putInt(this.senseArId);
        byteBuffer.putInt(this.groupId);
        byteBuffer.putInt(this.sortIndex);
        byteBuffer.putInt(this.version);
        byteBuffer.putInt(this.apilevel);
        h1l.b(this.descriptionText, byteBuffer);
        h1l.b(this.id, byteBuffer);
        h1l.b(this.thumbnail, byteBuffer);
        h1l.b(this.name, byteBuffer);
        byteBuffer.put(this.shrinkRatio);
        h1l.b(this.materialFileId, byteBuffer);
        h1l.b(this.requestId, byteBuffer);
        byteBuffer.put(this.type);
        h1l.b(this.materialInstructions, byteBuffer);
        h1l.b(this.materials, byteBuffer);
        h1l.b(this.actionIds, byteBuffer);
        h1l.a(byteBuffer, this.otherAttrVal, String.class);
        return byteBuffer;
    }

    @Override // video.like.cyc
    public JSONObject marshallJson() throws JSONException {
        throw new UnsupportedOperationException("SenseArMaterial can not marshallJson");
    }

    @Override // video.like.o2g
    public int size() {
        return h1l.z(this.actionIds) + h1l.z(this.materials) + h1l.z(this.materialInstructions) + h1l.z(this.requestId) + h1l.z(this.materialFileId) + h1l.x(this.otherAttrVal) + h1l.z(this.name) + h1l.z(this.thumbnail) + h1l.z(this.id) + h1l.z(this.descriptionText) + 22;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SenseArMaterial{senseArId=");
        sb.append(this.senseArId);
        sb.append(",groupId=");
        sb.append(this.groupId);
        sb.append(",sortIndex=");
        sb.append(this.sortIndex);
        sb.append(",version=");
        sb.append(this.version);
        sb.append(",apilevel=");
        sb.append(this.apilevel);
        sb.append(",descriptionText=");
        sb.append(this.descriptionText);
        sb.append(",id=");
        sb.append(this.id);
        sb.append(",thumbnail=");
        sb.append(this.thumbnail);
        sb.append(",name=");
        sb.append(this.name);
        sb.append(",shrinkRatio=");
        sb.append((int) this.shrinkRatio);
        sb.append(",materialFileId=");
        sb.append(this.materialFileId);
        sb.append(",requestId=");
        sb.append(this.requestId);
        sb.append(",type=");
        sb.append((int) this.type);
        sb.append(",materialInstructions=");
        sb.append(this.materialInstructions);
        sb.append(",materials=");
        sb.append(this.materials);
        sb.append(",actionIds=");
        sb.append(this.actionIds);
        sb.append(",otherAttrVal=");
        return sii.y(sb, this.otherAttrVal, "}");
    }

    @Override // video.like.cyc
    public void unMarshallJson(JSONObject jSONObject) throws JSONException {
        this.senseArId = xyc.u("senseArId", 0, jSONObject);
        this.groupId = xyc.u("groupId", 0, jSONObject);
        this.sortIndex = xyc.u("sortIndex", 0, jSONObject);
        this.version = xyc.u("version", 0, jSONObject);
        this.apilevel = xyc.u("apilevel", 0, jSONObject);
        this.descriptionText = jSONObject.optString("descriptionText");
        if (jSONObject.has("stId")) {
            this.id = jSONObject.optString("stId");
        } else {
            this.id = jSONObject.optString(SilentAuthInfo.KEY_ID);
        }
        this.thumbnail = jSONObject.optString("thumbnail");
        this.name = jSONObject.optString("name");
        this.shrinkRatio = xyc.v(jSONObject, "shrinkRatio", (byte) 0);
        this.materialFileId = jSONObject.optString("materialFileId");
        this.requestId = jSONObject.optString("requestId");
        this.shrinkRatio = xyc.v(jSONObject, "type", (byte) 3);
        this.materialInstructions = jSONObject.optString("materialInstructions");
        this.materials = jSONObject.optString("materials");
        this.actionIds = jSONObject.optString("actionIds");
        if (jSONObject.has("otherAttrVal")) {
            xyc.c(jSONObject, "otherAttrVal", this.otherAttrVal, String.class, String.class);
            return;
        }
        this.otherAttrVal.put(FACE_RECOG, jSONObject.optString(FACE_RECOG));
        this.otherAttrVal.put(STICKER_MODEL_TYPE, jSONObject.optString(STICKER_MODEL_TYPE, String.valueOf(2)));
        this.otherAttrVal.put("level", jSONObject.optString("level"));
        this.otherAttrVal.put("subType", jSONObject.optString("subType"));
        this.otherAttrVal.put(STICKER_ENGINE_SCRIPTID, jSONObject.optString(STICKER_ENGINE_SCRIPTID));
        this.otherAttrVal.put(STICKER_MODEL_ID, jSONObject.optString(STICKER_MODEL_ID));
        this.otherAttrVal.put("hash_tag", jSONObject.optString("hash_tag"));
        this.otherAttrVal.put(STICKER_VIDEO_URL, jSONObject.optString(STICKER_VIDEO_URL));
        if (jSONObject.has(STICKER_EFFECT_LIMIT)) {
            this.otherAttrVal.put(STICKER_EFFECT_LIMIT, jSONObject.optString(STICKER_EFFECT_LIMIT));
        }
    }

    @Override // video.like.o2g
    public void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.senseArId = byteBuffer.getInt();
            this.groupId = byteBuffer.getInt();
            this.sortIndex = byteBuffer.getInt();
            this.version = byteBuffer.getInt();
            this.apilevel = byteBuffer.getInt();
            this.descriptionText = b1l.z(byteBuffer);
            this.id = b1l.z(byteBuffer);
            this.thumbnail = b1l.z(byteBuffer);
            this.name = b1l.z(byteBuffer);
            this.shrinkRatio = byteBuffer.get();
            this.materialFileId = b1l.z(byteBuffer);
            this.requestId = b1l.z(byteBuffer);
            this.type = byteBuffer.get();
            this.materialInstructions = b1l.z(byteBuffer);
            this.materials = b1l.z(byteBuffer);
            this.actionIds = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.otherAttrVal, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.senseArId);
        parcel.writeInt(this.groupId);
        parcel.writeInt(this.sortIndex);
        parcel.writeInt(this.version);
        parcel.writeInt(this.apilevel);
        parcel.writeString(this.descriptionText);
        parcel.writeString(this.id);
        parcel.writeString(this.thumbnail);
        parcel.writeString(this.name);
        parcel.writeByte(this.shrinkRatio);
        parcel.writeString(this.materialFileId);
        parcel.writeString(this.requestId);
        parcel.writeByte(this.type);
        parcel.writeString(this.materialInstructions);
        parcel.writeString(this.materials);
        parcel.writeString(this.actionIds);
        parcel.writeInt(this.otherAttrVal.size());
        for (Map.Entry<String, String> entry : this.otherAttrVal.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeString(entry.getValue());
        }
    }
}

~~~

### additional: com/yy/iheima/push/localcache/PushLocalCacheBiz.java
~~~java
package com.yy.iheima.push.localcache;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.AnyThread;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.yy.iheima.h;
import com.yy.iheima.pop.localpush.controller.LiveRoomPushPopController;
import com.yy.iheima.push.LivePushOptManager;
import com.yy.iheima.push.custom.b;
import com.yy.iheima.push.u;
import com.yy.iheima.push.w;
import j$.util.Objects;
import java.io.File;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.common.TimeUtils;
import sg.bigo.live.storage.x;
import sg.bigo.sdk.message.datatype.BigoMessage;
import sg.bigo.titan.nerv.NervImpl;
import sg.bigo.titan.nerv.task.DownloadType;
import sg.bigo.titan.nerv.task.z;
import video.like.bs4;
import video.like.c5n;
import video.like.d2m;
import video.like.dm0;
import video.like.dr4;
import video.like.efb;
import video.like.exc;
import video.like.gn0;
import video.like.gzb;
import video.like.hk5;
import video.like.i54;
import video.like.ibs;
import video.like.iyc;
import video.like.jdf;
import video.like.kv8;
import video.like.l87;
import video.like.lxd;
import video.like.lyh;
import video.like.m2r;
import video.like.p44;
import video.like.pbl;
import video.like.qcl;
import video.like.rxc;
import video.like.s5n;
import video.like.s7n;
import video.like.s9;
import video.like.sik;
import video.like.sxc;
import video.like.t9;
import video.like.tjf;
import video.like.txc;
import video.like.vy1;
import video.like.wal;
import video.like.wj5;
import video.like.xi4;
import video.like.yco;

/* loaded from: classes3.dex */
public final class PushLocalCacheBiz {

    @Nullable
    private static ArrayList w;

    @NotNull
    public static final Companion z = new Companion(null);

    @NotNull
    private static final c5n y = l87.d();

    /* renamed from: x, reason: collision with root package name */
    @Nullable
    private static Gson f5797x = new Gson();

    @Metadata
    public static final class CacheBeanDeserializer implements sxc<z> {
        @Override // video.like.sxc
        public final z y(txc json, Type typeOfT, rxc context) {
            Intrinsics.checkNotNullParameter(json, "json");
            Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
            Intrinsics.checkNotNullParameter(context, "context");
            json.getClass();
            if (!(json instanceof iyc)) {
                return null;
            }
            iyc d = json.d();
            try {
                long f = d.k("cachedTime").f();
                long f2 = d.k("assetReadyTime").f();
                String g = d.k("imgUrl").g();
                String g2 = d.k("imgFilePath").g();
                String g3 = d.k("videoUrl").g();
                String g4 = d.k("videoFilePath").g();
                String g5 = d.k("payloadStr").g();
                int v = d.k("status").v();
                String g6 = d.k("seqid").g();
                String g7 = d.k("postid").g();
                String g8 = d.k(BigoMessage.PIN_MSG_MSG_TYPE).g();
                String g9 = d.k("cType").g();
                Intrinsics.checkNotNull(g);
                Intrinsics.checkNotNull(g2);
                Intrinsics.checkNotNull(g3);
                Intrinsics.checkNotNull(g4);
                Intrinsics.checkNotNull(g5);
                Intrinsics.checkNotNull(g6);
                Intrinsics.checkNotNull(g7);
                Intrinsics.checkNotNull(g8);
                Intrinsics.checkNotNull(g9);
                return new z(f, f2, g, g2, g3, g4, g5, v, g6, g7, g8, g9);
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    @SourceDebugExtension({"SMAP\nPushLocalCacheBiz.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PushLocalCacheBiz.kt\ncom/yy/iheima/push/localcache/PushLocalCacheBiz$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1132:1\n1855#2,2:1133\n*S KotlinDebug\n*F\n+ 1 PushLocalCacheBiz.kt\ncom/yy/iheima/push/localcache/PushLocalCacheBiz$Companion\n*L\n303#1:1133,2\n*E\n"})
    public static final class Companion {
        public Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        /* JADX WARN: Can't wrap try/catch for region: R(17:65|(3:67|(2:69|(2:71|72))|73)(4:160|(1:162)(2:167|(3:169|(1:171)(1:175)|(2:173|(2:165|166))(1:174))(1:176))|163|(0))|74|(9:113|(1:115)|116|117|118|(1:120)(1:157)|121|(1:123)(1:137)|(2:125|(13:(1:136)(1:134)|135|77|(1:112)(1:84)|(2:86|(8:92|93|94|95|96|(4:98|(1:102)|103|(1:105))|106|107))|111|93|94|95|96|(0)|106|107)))|76|77|(2:80|82)|112|(0)|111|93|94|95|96|(0)|106|107) */
        /* JADX WARN: Code restructure failed: missing block: B:109:0x043d, code lost:
        
            r0 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:110:0x043e, code lost:
        
            video.like.d2m.u("cacheThePush failed with ", r0.getMessage(), "PushLocalCacheBiz");
         */
        /* JADX WARN: Code restructure failed: missing block: B:138:0x02c4, code lost:
        
            if (r3.mkdirs() != false) goto L120;
         */
        /* JADX WARN: Code restructure failed: missing block: B:154:0x0330, code lost:
        
            if (r3.mkdirs() == false) goto L119;
         */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0338  */
        /* JADX WARN: Removed duplicated region for block: B:165:0x023d  */
        /* JADX WARN: Removed duplicated region for block: B:79:0x039e A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:86:0x03ab  */
        /* JADX WARN: Removed duplicated region for block: B:98:0x0476  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static void a(wal struct, Bundle extra) {
            File D0;
            int i;
            boolean z;
            Context context;
            File file;
            File filesDir;
            String str;
            String str2;
            int J;
            File externalCacheDir;
            int f;
            int a;
            int i2;
            Class<?> e;
            Intrinsics.checkNotNullParameter(struct, "$struct");
            Intrinsics.checkNotNullParameter(extra, "$extra");
            PushLocalCacheBiz.z.getClass();
            if (lyh.z(gn0.w()) == -1) {
                g(struct, extra);
                return;
            }
            if (u.y().z()) {
                w.z.getClass();
                if (w.z.z().z() == 1 && struct.f() == 217) {
                    int i3 = LivePushOptManager.g;
                    if (LivePushOptManager.c(struct)) {
                        qcl.w(11, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
                        tjf.x("PushLocalCacheBiz", "reportEvent. event[11]");
                        e();
                        return;
                    } else {
                        qcl.w(12, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
                        tjf.x("PushLocalCacheBiz", "reportEvent. event[12]");
                        g(struct, extra);
                        return;
                    }
                }
            }
            if (struct.f() == 217 && struct.i() != 101 && struct.O == 2) {
                jdf.x xVar = new jdf.x(struct, true);
                if (!x.c() && xVar.isValid()) {
                    LiveRoomPushPopController.g.getClass();
                    if (!LiveRoomPushPopController.z.y().i(xVar)) {
                        struct.O = 4;
                        extra.putInt("block_reason", 4);
                    }
                }
            }
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            long j = struct.V;
            if (1 <= j && j < currentTimeMillis) {
                g(struct, extra);
                return;
            }
            if (b.v(struct)) {
                g(struct, extra);
                return;
            }
            if (yco.x() <= 500000000) {
                g(struct, extra);
                return;
            }
            String str3 = struct.f20386x;
            if (TextUtils.isEmpty(str3)) {
                g(struct, extra);
                return;
            }
            int f2 = struct.f();
            int a2 = struct.a();
            if (f2 == 14 && (a2 == 1 || a2 == 3)) {
                g(struct, extra);
                return;
            }
            D0 = m2r.h0(yco.y()) <= 8.0d ? m2r.D0(gn0.w(), str3) : m2r.o(gn0.w(), str3, true);
            if (D0 == null) {
                g(struct, extra);
                return;
            }
            if (sg.bigo.live.pref.z.A().C0.v() == TimeUtils.a() && sg.bigo.live.pref.z.A().D0.v() >= 6) {
                sg.bigo.live.pref.z.A().D0.v();
                g(struct, extra);
                return;
            }
            List c = c();
            ArrayList arrayList = (ArrayList) c;
            if (arrayList.size() >= 2) {
                if (!arrayList.isEmpty()) {
                    if (System.currentTimeMillis() - ((z) CollectionsKt.C(c)).x() <= TimeUnit.HOURS.toMillis(48L)) {
                        g(struct, extra);
                        return;
                    }
                }
                z zVar = (z) arrayList.remove(0);
                Objects.toString(zVar);
                zVar.z();
            } else {
                if (arrayList.isEmpty()) {
                    sg.bigo.live.pref.z.x().y2.a(0);
                } else if (struct.f() == pbl.x(((z) CollectionsKt.Q(c)).a()).z) {
                    int v = sg.bigo.live.pref.z.x().y2.v();
                    int i4 = v % 100000;
                    if (v / 100000 == struct.f()) {
                        i = i4 + 1;
                        sg.bigo.live.pref.z.x().y2.a(v + 1);
                    } else {
                        sg.bigo.live.pref.z.x().y2.a((struct.f() * 100000) + 1);
                        i = 1;
                    }
                    if (i < 2) {
                        z = true;
                        if (z) {
                            g(struct, extra);
                            return;
                        }
                    } else {
                        sg.bigo.live.pref.z.x().y2.a(0);
                    }
                } else {
                    sg.bigo.live.pref.z.x().y2.a(0);
                }
                z = false;
                if (z) {
                }
            }
            Intrinsics.checkNotNull(D0);
            y.z zVar2 = y.z;
            String url = struct.a;
            Intrinsics.checkNotNull(url);
            zVar2.getClass();
            Intrinsics.checkNotNullParameter(url, "url");
            String str4 = null;
            if (!TextUtils.isEmpty(url)) {
                Context w = gn0.w();
                if (w == null) {
                    w = gn0.w();
                }
                context = w;
                try {
                    Intrinsics.checkNotNull(context);
                    if (TextUtils.isEmpty(y.y)) {
                        externalCacheDir = context.getExternalCacheDir();
                        Intrinsics.checkNotNull(externalCacheDir);
                        String absolutePath = externalCacheDir.getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
                        y.y = absolutePath;
                    } else {
                        externalCacheDir = new File(y.y);
                    }
                    file = new File(externalCacheDir.getAbsolutePath() + File.separator + y.f5798x);
                    if (file.exists()) {
                    }
                } catch (Exception e2) {
                    tjf.x("PushLocalCacheBiz", e2.getMessage());
                }
                if (file != null) {
                    File file2 = new File(s9.y(file.getAbsolutePath(), File.separator, y.v));
                    if (file2.exists() || file2.mkdirs()) {
                        if (url == null || Intrinsics.areEqual("", url) || (J = StringsKt.J(url, "?", 0, false, 6)) < 0) {
                            str = url;
                        } else {
                            str = url.substring(0, J);
                            Intrinsics.checkNotNullExpressionValue(str, "substring(...)");
                        }
                        String absolutePath2 = new File(file2, bs4.z(Utils.x(str), "i_")).getAbsolutePath();
                        Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
                        str2 = absolutePath2;
                        String absolutePath3 = D0.getAbsolutePath();
                        f = struct.f();
                        a = struct.a();
                        if (!(f != 14 && (a == 0 || a == 2 || a == 5))) {
                            int i5 = gzb.y;
                            int f3 = struct.f();
                            int a3 = struct.a();
                            if (f3 != 208 || (a3 != 10 && a3 != 15)) {
                                i2 = 0;
                                vy1.z.getClass();
                                long currentTimeMillis2 = System.currentTimeMillis();
                                String str5 = struct.f20386x;
                                Intrinsics.checkNotNull(str5);
                                Intrinsics.checkNotNull(absolutePath3);
                                String j2 = struct.j();
                                Intrinsics.checkNotNullExpressionValue(j2, "getRawPayloadJson(...)");
                                String valueOf = String.valueOf(struct.g);
                                String h = struct.h();
                                Intrinsics.checkNotNullExpressionValue(h, "getPostId(...)");
                                z zVar3 = new z(currentTimeMillis2, 0L, url, str2, str5, absolutePath3, j2, i2, valueOf, h, String.valueOf(struct.f()), String.valueOf(struct.a()));
                                arrayList.add(zVar3);
                                new LocalPushStats().fillCommonKvs(zVar3).report("0");
                                wj5 d = d();
                                b();
                                Gson gson = PushLocalCacheBiz.f5797x;
                                Intrinsics.checkNotNull(gson);
                                d.y("PushLocalCacheKey", xi4.y(gson.toJson(c)));
                                qcl.w(9, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
                                if (lxd.j().l()) {
                                    String i6 = lxd.j().i();
                                    efb x2 = kv8.x();
                                    if (x2 != null && (e = x2.e()) != null) {
                                        str4 = e.getName();
                                    }
                                    if (!Intrinsics.areEqual(i6, str4)) {
                                        f();
                                    }
                                }
                                tjf.x("PushLocalCacheBiz", "reportCached.");
                                e();
                            }
                        }
                        i2 = 1;
                        vy1.z.getClass();
                        long currentTimeMillis22 = System.currentTimeMillis();
                        String str52 = struct.f20386x;
                        Intrinsics.checkNotNull(str52);
                        Intrinsics.checkNotNull(absolutePath3);
                        String j22 = struct.j();
                        Intrinsics.checkNotNullExpressionValue(j22, "getRawPayloadJson(...)");
                        String valueOf2 = String.valueOf(struct.g);
                        String h2 = struct.h();
                        Intrinsics.checkNotNullExpressionValue(h2, "getPostId(...)");
                        z zVar32 = new z(currentTimeMillis22, 0L, url, str2, str52, absolutePath3, j22, i2, valueOf2, h2, String.valueOf(struct.f()), String.valueOf(struct.a()));
                        arrayList.add(zVar32);
                        new LocalPushStats().fillCommonKvs(zVar32).report("0");
                        wj5 d2 = d();
                        b();
                        Gson gson2 = PushLocalCacheBiz.f5797x;
                        Intrinsics.checkNotNull(gson2);
                        d2.y("PushLocalCacheKey", xi4.y(gson2.toJson(c)));
                        qcl.w(9, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
                        if (lxd.j().l()) {
                        }
                        tjf.x("PushLocalCacheBiz", "reportCached.");
                        e();
                    }
                }
            }
            str2 = "";
            String absolutePath32 = D0.getAbsolutePath();
            f = struct.f();
            a = struct.a();
            if (!(f != 14 && (a == 0 || a == 2 || a == 5))) {
            }
            i2 = 1;
            vy1.z.getClass();
            long currentTimeMillis222 = System.currentTimeMillis();
            String str522 = struct.f20386x;
            Intrinsics.checkNotNull(str522);
            Intrinsics.checkNotNull(absolutePath32);
            String j222 = struct.j();
            Intrinsics.checkNotNullExpressionValue(j222, "getRawPayloadJson(...)");
            String valueOf22 = String.valueOf(struct.g);
            String h22 = struct.h();
            Intrinsics.checkNotNullExpressionValue(h22, "getPostId(...)");
            z zVar322 = new z(currentTimeMillis222, 0L, url, str2, str522, absolutePath32, j222, i2, valueOf22, h22, String.valueOf(struct.f()), String.valueOf(struct.a()));
            arrayList.add(zVar322);
            new LocalPushStats().fillCommonKvs(zVar322).report("0");
            wj5 d22 = d();
            b();
            Gson gson22 = PushLocalCacheBiz.f5797x;
            Intrinsics.checkNotNull(gson22);
            d22.y("PushLocalCacheKey", xi4.y(gson22.toJson(c)));
            qcl.w(9, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
            if (lxd.j().l()) {
            }
            tjf.x("PushLocalCacheBiz", "reportCached.");
            e();
            Intrinsics.checkNotNull(context);
            File cacheDir = context.getCacheDir();
            if (cacheDir == null && (filesDir = context.getFilesDir()) != null) {
                File file3 = new File(s9.y(filesDir.getAbsolutePath(), File.separator, y.w));
                if (file3.isDirectory() || (!file3.exists() && file3.mkdirs())) {
                    cacheDir = file3;
                }
            }
            if (cacheDir != null) {
                file = new File(s9.y(cacheDir.getAbsolutePath(), File.separator, y.f5798x));
                if (!file.exists()) {
                }
                if (file != null) {
                }
                str2 = "";
                String absolutePath322 = D0.getAbsolutePath();
                f = struct.f();
                a = struct.a();
                if (!(f != 14 && (a == 0 || a == 2 || a == 5))) {
                }
                i2 = 1;
                vy1.z.getClass();
                long currentTimeMillis2222 = System.currentTimeMillis();
                String str5222 = struct.f20386x;
                Intrinsics.checkNotNull(str5222);
                Intrinsics.checkNotNull(absolutePath322);
                String j2222 = struct.j();
                Intrinsics.checkNotNullExpressionValue(j2222, "getRawPayloadJson(...)");
                String valueOf222 = String.valueOf(struct.g);
                String h222 = struct.h();
                Intrinsics.checkNotNullExpressionValue(h222, "getPostId(...)");
                z zVar3222 = new z(currentTimeMillis2222, 0L, url, str2, str5222, absolutePath322, j2222, i2, valueOf222, h222, String.valueOf(struct.f()), String.valueOf(struct.a()));
                arrayList.add(zVar3222);
                new LocalPushStats().fillCommonKvs(zVar3222).report("0");
                wj5 d222 = d();
                b();
                Gson gson222 = PushLocalCacheBiz.f5797x;
                Intrinsics.checkNotNull(gson222);
                d222.y("PushLocalCacheKey", xi4.y(gson222.toJson(c)));
                qcl.w(9, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
                if (lxd.j().l()) {
                }
                tjf.x("PushLocalCacheBiz", "reportCached.");
                e();
            }
            file = null;
            if (file != null) {
            }
            str2 = "";
            String absolutePath3222 = D0.getAbsolutePath();
            f = struct.f();
            a = struct.a();
            if (!(f != 14 && (a == 0 || a == 2 || a == 5))) {
            }
            i2 = 1;
            vy1.z.getClass();
            long currentTimeMillis22222 = System.currentTimeMillis();
            String str52222 = struct.f20386x;
            Intrinsics.checkNotNull(str52222);
            Intrinsics.checkNotNull(absolutePath3222);
            String j22222 = struct.j();
            Intrinsics.checkNotNullExpressionValue(j22222, "getRawPayloadJson(...)");
            String valueOf2222 = String.valueOf(struct.g);
            String h2222 = struct.h();
            Intrinsics.checkNotNullExpressionValue(h2222, "getPostId(...)");
            z zVar32222 = new z(currentTimeMillis22222, 0L, url, str2, str52222, absolutePath3222, j22222, i2, valueOf2222, h2222, String.valueOf(struct.f()), String.valueOf(struct.a()));
            arrayList.add(zVar32222);
            new LocalPushStats().fillCommonKvs(zVar32222).report("0");
            wj5 d2222 = d();
            b();
            Gson gson2222 = PushLocalCacheBiz.f5797x;
            Intrinsics.checkNotNull(gson2222);
            d2222.y("PushLocalCacheKey", xi4.y(gson2222.toJson(c)));
            qcl.w(9, struct.i(), struct.g, struct.f(), struct.F, struct.i, !lxd.j().l(), struct.D(), extra);
            if (lxd.j().l()) {
            }
            tjf.x("PushLocalCacheBiz", "reportCached.");
            e();
        }

        private static void b() {
            if (PushLocalCacheBiz.f5797x == null) {
                synchronized (new PropertyReference1Impl() { // from class: com.yy.iheima.push.localcache.PushLocalCacheBiz$Companion$ensureGsonInit$1
                    @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                    @Nullable
                    public Object get(@Nullable Object obj) {
                        return obj.getClass();
                    }
                }) {
                    try {
                        if (PushLocalCacheBiz.f5797x == null) {
                            PushLocalCacheBiz.f5797x = new Gson();
                        }
                        Unit unit = Unit.z;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            }
        }

        private static List c() {
            List list = PushLocalCacheBiz.w;
            if (list != null) {
                return list;
            }
            ArrayList arrayList = new ArrayList();
            try {
                File file = d().get("PushLocalCacheKey");
                if (file != null) {
                    String g = sg.bigo.common.z.g(file);
                    Type type = new TypeToken<ArrayList<z>>() { // from class: com.yy.iheima.push.localcache.PushLocalCacheBiz$Companion$getCacheBeansSync$collectionType$1
                    }.getType();
                    b();
                    Gson gson = PushLocalCacheBiz.f5797x;
                    List<z> list2 = gson != null ? (List) gson.fromJson(g, type) : null;
                    if (list2 != null) {
                        for (z zVar : list2) {
                            if (zVar != null) {
                                arrayList.add(zVar);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                d2m.u("getCachedBeans failed with ", e.getMessage(), "PushLocalCacheBiz");
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z zVar2 = (z) it.next();
                zVar2.getClass();
                vy1.z zVar3 = vy1.z;
                zVar3.getClass();
                zVar3.getClass();
                zVar2.j();
            }
            arrayList.size();
            PushLocalCacheBiz.w = arrayList;
            return arrayList;
        }

        private static wj5 d() {
            wj5 m2 = ((hk5) s7n.z(hk5.class)).m("PushLocalCache");
            Intrinsics.checkNotNullExpressionValue(m2, "getPersistence(...)");
            return m2;
        }

        @AnyThread
        public static void e() {
            int a = TimeUtils.a();
            if (a == sg.bigo.live.pref.z.A().C0.v()) {
                sg.bigo.live.pref.z.A().D0.a(sg.bigo.live.pref.z.A().D0.v() + 1);
            } else {
                sg.bigo.live.pref.z.A().C0.a(a);
                sg.bigo.live.pref.z.A().D0.a(1);
            }
        }

        private static void f() {
            boolean z;
            Iterator it = ((ArrayList) c()).iterator();
            while (it.hasNext()) {
                z zVar = (z) it.next();
                if (!TextUtils.isEmpty(zVar.v()) && !TextUtils.isEmpty(zVar.w()) && !sg.bigo.common.z.f(zVar.w()) && !zVar.h()) {
                    vy1.z.getClass();
                    new LocalPushStats().fillCommonKvs(zVar).addKv(LocalPushStats.KEY_IMG_DOWNLOADER_TYPE, "2").report("1");
                    com.yy.iheima.push.localcache.z zVar2 = new com.yy.iheima.push.localcache.z(zVar);
                    z.y yVar = new z.y();
                    yVar.y(DownloadType.FILE);
                    yVar.a(zVar.v());
                    yVar.w(zVar.w());
                    yVar.x(zVar2);
                    sg.bigo.titan.nerv.task.z z2 = yVar.z();
                    ((NervImpl) sg.bigo.titan.w.e().h()).getClass();
                    new sg.bigo.titan.nerv.task.y(z2).u();
                    ibs.z();
                }
            }
            ArrayList arrayList = (ArrayList) c();
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    z = false;
                    break;
                } else if (((z) it2.next()).i()) {
                    z = true;
                    break;
                }
            }
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                z zVar3 = (z) it3.next();
                if (TextUtils.isEmpty(zVar3.e())) {
                    h.c(new RuntimeException("empty bean with " + zVar3), false, null);
                } else {
                    File file = new File(zVar3.e());
                    if (!zVar3.j() && !z) {
                        vy1.z.getClass();
                        new LocalPushStats().fillCommonKvs(zVar3).report("2");
                        com.yy.iheima.push.localcache.y yVar2 = new com.yy.iheima.push.localcache.y(zVar3, file);
                        z.y yVar3 = new z.y();
                        yVar3.y(DownloadType.SHORT_VIDEO);
                        yVar3.a(zVar3.f());
                        yVar3.w(((NervImpl) sg.bigo.titan.w.e().h()).K(zVar3.f()));
                        yVar3.x(yVar2);
                        sg.bigo.titan.nerv.task.z z3 = yVar3.z();
                        ((NervImpl) sg.bigo.titan.w.e().h()).getClass();
                        new sg.bigo.titan.nerv.task.y(z3).u();
                        ibs.z();
                        z = true;
                    }
                }
            }
        }

        private static void g(wal walVar, Bundle bundle) {
            qcl.w(3, walVar.i(), walVar.g, walVar.f(), walVar.F, walVar.i, !lxd.j().l(), walVar.D(), bundle);
            tjf.x("PushLocalCacheBiz", "reportBlock.");
            e();
        }

        private static void h() {
            try {
                List c = c();
                wj5 d = d();
                b();
                Gson gson = PushLocalCacheBiz.f5797x;
                Intrinsics.checkNotNull(gson);
                d.y("PushLocalCacheKey", xi4.y(gson.toJson(c)));
            } catch (Exception e) {
                d2m.u("syncCachedListToDisk failed with ", e.getMessage(), "PushLocalCacheBiz");
            }
        }

        private static void i(z zVar) {
            if (zVar.g()) {
                new LocalPushStats().fillCommonKvs(zVar).report(LocalPushStats.ACTION_ASSETS_READY);
                zVar.l(System.currentTimeMillis());
            }
            h();
        }

        public static void u(String imgUrl, File file, boolean z) {
            Intrinsics.checkNotNullParameter(imgUrl, "$imgUrl");
            PushLocalCacheBiz.z.getClass();
            Iterator it = ((ArrayList) c()).iterator();
            while (it.hasNext()) {
                z zVar = (z) it.next();
                if (Intrinsics.areEqual(imgUrl, zVar.v())) {
                    if (!z) {
                        sg.bigo.common.z.a(file);
                    }
                    vy1.z.getClass();
                    i(zVar);
                    return;
                }
            }
            sg.bigo.common.z.a(file);
        }

        public static void v() {
            PushLocalCacheBiz.z.getClass();
            f();
        }

        public static void w() {
            PushLocalCacheBiz.z.getClass();
            Iterator it = ((ArrayList) c()).iterator();
            boolean z = false;
            while (it.hasNext()) {
                z zVar = (z) it.next();
                if (!zVar.k()) {
                    zVar.z();
                    it.remove();
                    zVar.toString();
                    z = true;
                }
            }
            if (z) {
                h();
            }
        }

        public static void x() {
            PushLocalCacheBiz.z.getClass();
            h();
        }

        public static void y(String videoUrl, File cachedFile, boolean z) {
            Intrinsics.checkNotNullParameter(cachedFile, "$cachedFile");
            Intrinsics.checkNotNullParameter(videoUrl, "$videoUrl");
            PushLocalCacheBiz.z.getClass();
            Iterator it = ((ArrayList) c()).iterator();
            while (it.hasNext()) {
                z zVar = (z) it.next();
                if (Intrinsics.areEqual(videoUrl, zVar.f())) {
                    if (!z) {
                        m2r.F0(cachedFile);
                        sg.bigo.common.z.a(cachedFile);
                    }
                    vy1.z.getClass();
                    i(zVar);
                    return;
                }
            }
            m2r.F0(cachedFile);
            sg.bigo.common.z.a(cachedFile);
        }

        public static void z() {
            Integer num;
            int a = TimeUtils.a();
            if (sg.bigo.live.pref.z.A().z0.v() == a) {
                PushLocalCacheBiz.z.getClass();
                return;
            }
            if (sg.bigo.live.pref.z.A().A0.v() == a && sg.bigo.live.pref.z.A().B0.v() >= 3) {
                Companion companion = PushLocalCacheBiz.z;
                sg.bigo.live.pref.z.A().B0.v();
                companion.getClass();
                return;
            }
            if (lxd.j().l()) {
                PushLocalCacheBiz.z.getClass();
                return;
            }
            PushLocalCacheBiz.z.getClass();
            List c = c();
            HashMap hashMap = new HashMap();
            ArrayList arrayList = (ArrayList) c;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                z zVar = (z) it.next();
                if (zVar.w().length() > 0) {
                    if (hashMap.containsKey(zVar.w())) {
                        String w = zVar.w();
                        Object obj = hashMap.get(zVar.w());
                        Intrinsics.checkNotNull(obj);
                        hashMap.put(w, Integer.valueOf(((Number) obj).intValue() + 1));
                    } else {
                        hashMap.put(zVar.w(), 1);
                    }
                }
            }
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    Companion companion2 = PushLocalCacheBiz.z;
                    arrayList.size();
                    companion2.getClass();
                    break;
                }
                z zVar2 = (z) it2.next();
                if (zVar2.g()) {
                    wal walVar = new wal(zVar2.a(), pbl.x(zVar2.a()), 120);
                    walVar.F = i54.w(System.currentTimeMillis(), walVar);
                    walVar.H(zVar2.w());
                    walVar.I(new LocalPushStats().fillCommonKvs(zVar2));
                    sik.d(gn0.w(), walVar, -1);
                    new LocalPushStats().fillCommonKvs(zVar2).report("6");
                    arrayList.remove(zVar2);
                    Companion companion3 = PushLocalCacheBiz.z;
                    zVar2.toString();
                    companion3.getClass();
                    if (zVar2.w().length() > 0 && (num = (Integer) hashMap.get(zVar2.w())) != null && num.intValue() == 1) {
                        sg.bigo.common.z.a(new File(zVar2.w()));
                    }
                }
            }
            PushLocalCacheBiz.z.getClass();
            h();
        }
    }

    private static final class y {

        @NotNull
        public static final z z = new z(null);

        @NotNull
        private static String y = "";

        /* renamed from: x, reason: collision with root package name */
        @NotNull
        private static String f5798x = "local_push";

        @NotNull
        private static String w = "inter_temp";

        @NotNull
        private static String v = "local_push_img_cache";

        public static final class z {
            public z(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }
    }

    @Metadata
    @exc(CacheBeanDeserializer.class)
    public static final class z {

        @NotNull
        @s5n("payloadStr")
        private final String a;

        @s5n("status")
        private int b;

        @NotNull
        @s5n("seqid")
        private final String c;

        @NotNull
        @s5n("postid")
        private final String d;

        @NotNull
        @s5n(BigoMessage.PIN_MSG_MSG_TYPE)
        private final String e;

        @NotNull
        @s5n("cType")
        private final String f;

        @NotNull
        @s5n("videoFilePath")
        private final String u;

        @NotNull
        @s5n("videoUrl")
        private final String v;

        @NotNull
        @s5n("imgFilePath")
        private final String w;

        /* renamed from: x, reason: collision with root package name */
        @NotNull
        @s5n("imgUrl")
        private final String f5799x;

        @s5n("assetReadyTime")
        private long y;

        @s5n("cachedTime")
        private final long z;

        /* renamed from: com.yy.iheima.push.localcache.PushLocalCacheBiz$z$z, reason: collision with other inner class name */
        public static final class C0609z {
            public C0609z(DefaultConstructorMarker defaultConstructorMarker) {
            }
        }

        static {
            new C0609z(null);
        }

        public z(long j, long j2, @NotNull String imgUrl, @NotNull String imgFilePath, @NotNull String videoUrl, @NotNull String videoFilePath, @NotNull String payloadStr, int i, @NotNull String seqid, @NotNull String postid, @NotNull String msgType, @NotNull String cType) {
            Intrinsics.checkNotNullParameter(imgUrl, "imgUrl");
            Intrinsics.checkNotNullParameter(imgFilePath, "imgFilePath");
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            Intrinsics.checkNotNullParameter(videoFilePath, "videoFilePath");
            Intrinsics.checkNotNullParameter(payloadStr, "payloadStr");
            Intrinsics.checkNotNullParameter(seqid, "seqid");
            Intrinsics.checkNotNullParameter(postid, "postid");
            Intrinsics.checkNotNullParameter(msgType, "msgType");
            Intrinsics.checkNotNullParameter(cType, "cType");
            this.z = j;
            this.y = j2;
            this.f5799x = imgUrl;
            this.w = imgFilePath;
            this.v = videoUrl;
            this.u = videoFilePath;
            this.a = payloadStr;
            this.b = i;
            this.c = seqid;
            this.d = postid;
            this.e = msgType;
            this.f = cType;
        }

        @NotNull
        public final String a() {
            return this.a;
        }

        @NotNull
        public final String b() {
            return this.d;
        }

        @NotNull
        public final String c() {
            return this.c;
        }

        public final long d() {
            if (!((NervImpl) sg.bigo.titan.w.e().h()).N(this.v)) {
                return 0L;
            }
            String K = ((NervImpl) sg.bigo.titan.w.e().h()).K(this.v);
            if (K == null || K.length() == 0) {
                return 0L;
            }
            File file = new File(K);
            if (file.exists()) {
                return file.length();
            }
            return 0L;
        }

        @NotNull
        public final String e() {
            return this.u;
        }

        @NotNull
        public final String f() {
            return this.v;
        }

        public final boolean g() {
            return j() && (TextUtils.isEmpty(this.w) || sg.bigo.common.z.f(this.w));
        }

        public final boolean h() {
            vy1.z zVar = vy1.z;
            int i = this.b;
            zVar.getClass();
            return vy1.z.z(i, 2);
        }

        public final boolean i() {
            vy1.z zVar = vy1.z;
            int i = this.b;
            zVar.getClass();
            return vy1.z.z(i, 4);
        }

        public final boolean j() {
            return ((NervImpl) sg.bigo.titan.w.e().h()).N(this.v);
        }

        public final boolean k() {
            vy1.z zVar = vy1.z;
            int i = this.b;
            zVar.getClass();
            return vy1.z.z(i, 1);
        }

        public final void l(long j) {
            this.y = j;
        }

        @NotNull
        public final String toString() {
            long j = this.z;
            long j2 = this.y;
            String str = this.f5799x;
            String str2 = this.w;
            String str3 = this.v;
            String str4 = this.u;
            String str5 = this.a;
            int i = this.b;
            StringBuilder y = t9.y(j, "CacheBean(cachedTime=", ", assetReadyTime=");
            dr4.z(j2, ", imgUrl='", str, y);
            dm0.y(y, "', imgFilePath='", str2, "', videoUrl='", str3);
            dm0.y(y, "', videoFilePath='", str4, "', payloadStr='", str5);
            return p44.z(y, "', status=", i, ")");
        }

        @NotNull
        public final String u() {
            return this.e;
        }

        @NotNull
        public final String v() {
            return this.f5799x;
        }

        @NotNull
        public final String w() {
            return this.w;
        }

        public final long x() {
            return this.z;
        }

        @NotNull
        public final String y() {
            return this.f;
        }

        public final void z() {
            File file = new File(this.u);
            m2r.F0(file);
            sg.bigo.common.z.a(file);
            File file2 = TextUtils.isEmpty(this.w) ? null : new File(this.w);
            if (file2 != null) {
                sg.bigo.common.z.a(file2);
            }
        }
    }
}

~~~

### additional: com/yy/iheima/widget/dialog/GuideVideoPreviewDialog.java
~~~java
package com.yy.iheima.widget.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.OptIn;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.widget.dialog.GuideVideoPreviewDialog;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.produce.cutme.player.CutMeOnlinePlayer;
import sg.bigo.live.produce.record.videocut.MyPlayerView;
import video.like.C2433R;
import video.like.dgp;
import video.like.eup;
import video.like.g34;
import video.like.hrp;
import video.like.lbf;
import video.like.nek;
import video.like.odp;
import video.like.pkp;
import video.like.qek;
import video.like.qer;
import video.like.qm9;
import video.like.sm9;
import video.like.sph;
import video.like.tjf;
import video.like.tup;
import video.like.v7q;
import video.like.z9g;

@Metadata
@SourceDebugExtension({"SMAP\nGuideVideoPreviewDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GuideVideoPreviewDialog.kt\ncom/yy/iheima/widget/dialog/GuideVideoPreviewDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,446:1\n262#2,2:447\n*S KotlinDebug\n*F\n+ 1 GuideVideoPreviewDialog.kt\ncom/yy/iheima/widget/dialog/GuideVideoPreviewDialog\n*L\n343#1:447,2\n*E\n"})
/* loaded from: classes3.dex */
public class GuideVideoPreviewDialog extends DialogFragment {

    @NotNull
    public static final z Companion = new z(null);
    private long beginLoadVideoTime;
    private long beginVideoPlayTime;

    @DrawableRes
    @Nullable
    private Integer coverResId;

    @Nullable
    private String coverUrl;

    @Nullable
    private View customBottomView;
    private boolean dismissFromCustomView;

    @Nullable
    private CutMeOnlinePlayer onlinePlayer;

    @Nullable
    private x playCallback;
    private int playerHeight;
    private int playerWidth;
    private long videoLoadedTime;
    private long videoPlayedTime;

    @Nullable
    private String videoUrl;
    public sm9 viewBinding;
    private boolean dismissOnTouchOutside = true;
    private boolean showClose = true;

    public static final class w implements qek.x {
        w() {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void A(tup tupVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void B(dgp dgpVar, int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void D(androidx.media3.common.x xVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void F(eup eupVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void J(ExoPlaybackException exoPlaybackException) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void L(qek.y yVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void N(z9g z9gVar, int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void T(int i, qek.w wVar, qek.w wVar2) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void U() {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void V(nek nekVar) {
        }

        @Override // video.like.qek.x
        public final void e(@NotNull qer videoSize) {
            Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void n(g34 g34Var) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onCues(List list) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onIsLoadingChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onIsPlayingChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onPlaybackStateChanged(int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        }

        @Override // video.like.qek.x
        public final void onPlayerStateChanged(boolean z, int i) {
            GuideVideoPreviewDialog guideVideoPreviewDialog = GuideVideoPreviewDialog.this;
            if (i == 3 && z) {
                guideVideoPreviewDialog.hideAllErrorView();
            } else {
                guideVideoPreviewDialog.getViewBinding().c.setVisibility(0);
            }
            if (i == 2) {
                guideVideoPreviewDialog.showLoadingView();
                tjf.x("GuideVideoPreviewDialog", "play STATE_BUFFERING");
            }
        }

        @Override // video.like.qek.x
        public final void onRenderedFirstFrame() {
            Function1<Long, Unit> w;
            hrp.u("GuideVideoPreviewDialog", "cutMeOnlinePlayer onRenderedFirstFrame");
            GuideVideoPreviewDialog guideVideoPreviewDialog = GuideVideoPreviewDialog.this;
            odp.w(new lbf(guideVideoPreviewDialog, 2));
            guideVideoPreviewDialog.beginVideoPlayTime = System.currentTimeMillis();
            x xVar = guideVideoPreviewDialog.playCallback;
            if (xVar == null || (w = xVar.w()) == null) {
                return;
            }
            w.invoke(Long.valueOf((System.currentTimeMillis() + guideVideoPreviewDialog.videoLoadedTime) - guideVideoPreviewDialog.beginLoadVideoTime));
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onRepeatModeChanged(int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onVolumeChanged(float f) {
        }

        @Override // video.like.qek.x
        public final void q(@NotNull ExoPlaybackException error) {
            Function1<Long, Unit> x2;
            Intrinsics.checkNotNullParameter(error, "error");
            hrp.w("GuideVideoPreviewDialog", "cutMeOnlinePlayer onPlayerError", error);
            GuideVideoPreviewDialog guideVideoPreviewDialog = GuideVideoPreviewDialog.this;
            guideVideoPreviewDialog.showRetryView();
            guideVideoPreviewDialog.videoPlayedTime = 0L;
            guideVideoPreviewDialog.beginVideoPlayTime = 0L;
            x xVar = guideVideoPreviewDialog.playCallback;
            if (xVar == null || (x2 = xVar.x()) == null) {
                return;
            }
            x2.invoke(Long.valueOf((System.currentTimeMillis() + guideVideoPreviewDialog.videoLoadedTime) - guideVideoPreviewDialog.beginLoadVideoTime));
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void r(androidx.media3.common.Metadata metadata) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void t(qek.z zVar) {
        }
    }

    public class x {

        @Nullable
        private Lambda w;

        /* renamed from: x, reason: collision with root package name */
        @Nullable
        private Lambda f5840x;

        @Nullable
        private Lambda y;

        @Nullable
        private Lambda z;

        public x(GuideVideoPreviewDialog guideVideoPreviewDialog) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void a(@NotNull Function1<? super Long, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.w = (Lambda) action;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(@NotNull Function1<? super Long, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.f5840x = (Lambda) action;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void u(@NotNull Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.z = (Lambda) action;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void v(@NotNull Function2<? super Long, ? super Boolean, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.y = (Lambda) action;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit>, kotlin.jvm.internal.Lambda] */
        @Nullable
        public final Function1<Long, Unit> w() {
            return this.f5840x;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1<java.lang.Long, kotlin.Unit>, kotlin.jvm.internal.Lambda] */
        @Nullable
        public final Function1<Long, Unit> x() {
            return this.w;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.jvm.internal.Lambda] */
        @Nullable
        public final Function0<Unit> y() {
            return this.z;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function2<java.lang.Long, java.lang.Boolean, kotlin.Unit>, kotlin.jvm.internal.Lambda] */
        @Nullable
        public final Function2<Long, Boolean, Unit> z() {
            return this.y;
        }
    }

    public static class y {
        private boolean a;
        private boolean b;

        @NotNull
        private View u;
        private int v;
        private int w;

        /* renamed from: x, reason: collision with root package name */
        @Nullable
        private String f5841x;

        @Nullable
        private Integer y;

        @NotNull
        private String z;

        public y(@NotNull String videoUrl, @DrawableRes @Nullable Integer num, @Nullable String str, int i, int i2, @NotNull View customBottomView, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
            Intrinsics.checkNotNullParameter(customBottomView, "customBottomView");
            this.z = videoUrl;
            this.y = num;
            this.f5841x = str;
            this.w = i;
            this.v = i2;
            this.u = customBottomView;
            this.a = z;
            this.b = z2;
        }

        public /* synthetic */ y(String str, Integer num, String str2, int i, int i2, View view, boolean z, boolean z2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, num, (i3 & 4) != 0 ? null : str2, (i3 & 8) != 0 ? 0 : i, (i3 & 16) != 0 ? 0 : i2, view, (i3 & 64) != 0 ? true : z, (i3 & 128) != 0 ? true : z2);
        }

        public final boolean a() {
            return this.b;
        }

        @NotNull
        public final String b() {
            return this.z;
        }

        public final int u() {
            return this.w;
        }

        public final int v() {
            return this.v;
        }

        public final boolean w() {
            return this.a;
        }

        @NotNull
        public final View x() {
            return this.u;
        }

        @Nullable
        public final String y() {
            return this.f5841x;
        }

        @Nullable
        public final Integer z() {
            return this.y;
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static GuideVideoPreviewDialog z(@NotNull FragmentManager fragmentManager, @NotNull y dialogParam, @NotNull Function1 callback) {
            Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
            Intrinsics.checkNotNullParameter(dialogParam, "dialogParam");
            Intrinsics.checkNotNullParameter(callback, "callback");
            Fragment c0 = fragmentManager.c0("GuideVideoPreviewDialog");
            GuideVideoPreviewDialog guideVideoPreviewDialog = (c0 == null || !(c0 instanceof GuideVideoPreviewDialog)) ? null : (GuideVideoPreviewDialog) c0;
            if (guideVideoPreviewDialog == null) {
                guideVideoPreviewDialog = new GuideVideoPreviewDialog();
            }
            Bundle bundle = new Bundle();
            bundle.putString("video_url", dialogParam.b());
            bundle.putInt("player_width", dialogParam.u());
            bundle.putInt("player_height", dialogParam.v());
            bundle.putBoolean("dismissOnTouchOutside", dialogParam.w());
            bundle.putBoolean("show_close", dialogParam.a());
            guideVideoPreviewDialog.setArguments(bundle);
            guideVideoPreviewDialog.setPlayCallback(callback);
            guideVideoPreviewDialog.setCustomBottomView(dialogParam.x());
            guideVideoPreviewDialog.setCoverResId(dialogParam.z());
            guideVideoPreviewDialog.setCoverUrl(dialogParam.y());
            if (!guideVideoPreviewDialog.isAdded()) {
                guideVideoPreviewDialog.show(fragmentManager, "GuideVideoPreviewDialog");
            }
            return guideVideoPreviewDialog;
        }
    }

    public static /* synthetic */ void doDismiss$default(GuideVideoPreviewDialog guideVideoPreviewDialog, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
        }
        if ((i & 1) != 0) {
            z2 = false;
        }
        guideVideoPreviewDialog.doDismiss(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideAllErrorView() {
        getViewBinding().c.setVisibility(8);
        getViewBinding().u.setVisibility(8);
        getViewBinding().h.getVisibility();
        getViewBinding().v.setVisibility(8);
        getViewBinding().b.setVisibility(8);
    }

    private final void initListener() {
        getViewBinding().g.setOnClickListener(new qm9(this, 0));
        getViewBinding().d.setOnClickListener(new com.moloco.sdk.internal.publisher.nativead.ui.z(this, 2));
        if (this.showClose) {
            getViewBinding().w.setOnClickListener(new View.OnClickListener() { // from class: video.like.rm9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    GuideVideoPreviewDialog.initListener$lambda$12(GuideVideoPreviewDialog.this, view);
                }
            });
            return;
        }
        ImageView ivVideoPreviewClose = getViewBinding().w;
        Intrinsics.checkNotNullExpressionValue(ivVideoPreviewClose, "ivVideoPreviewClose");
        ivVideoPreviewClose.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$11(GuideVideoPreviewDialog this$0, View view) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewBinding().v.getVisibility() != 0 || (str = this$0.videoUrl) == null) {
            return;
        }
        this$0.releasePlayer();
        this$0.playVideo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$12(GuideVideoPreviewDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.doDismiss(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$9(GuideVideoPreviewDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.dismissOnTouchOutside) {
            this$0.doDismiss(false);
        }
    }

    @OptIn(markerClass = {v7q.class})
    private final void initPlayer() {
        if (this.onlinePlayer != null) {
            return;
        }
        Context context = getContext();
        if (context != null) {
            MyPlayerView videoPreviewMyplayerview = getViewBinding().f;
            Intrinsics.checkNotNullExpressionValue(videoPreviewMyplayerview, "videoPreviewMyplayerview");
            this.onlinePlayer = new CutMeOnlinePlayer(videoPreviewMyplayerview, context);
        }
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.h();
        }
        CutMeOnlinePlayer cutMeOnlinePlayer2 = this.onlinePlayer;
        if (cutMeOnlinePlayer2 != null) {
            cutMeOnlinePlayer2.x(new w());
        }
    }

    private final void initPlayerView() {
        sm9 viewBinding = getViewBinding();
        viewBinding.f.setUseController(false);
        MyPlayerView myPlayerView = viewBinding.f;
        myPlayerView.setShutterBackgroundColor(0);
        myPlayerView.g(false);
        myPlayerView.setBackgroundColor(0);
    }

    private final void onPausePlay() {
        if (this.beginVideoPlayTime != 0) {
            this.videoPlayedTime = System.currentTimeMillis() - this.beginVideoPlayTime;
        }
        this.videoLoadedTime = System.currentTimeMillis() - this.beginLoadVideoTime;
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer == null || !cutMeOnlinePlayer.c()) {
            return;
        }
        cutMeOnlinePlayer.j();
    }

    private final void onResumePlay() {
        if (sph.a()) {
            if (this.beginVideoPlayTime != 0 && this.videoPlayedTime != 0) {
                this.beginVideoPlayTime = System.currentTimeMillis();
            }
            this.beginLoadVideoTime = System.currentTimeMillis();
            CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
            if (cutMeOnlinePlayer != null) {
                cutMeOnlinePlayer.i();
            }
        }
    }

    private final void playVideo(String str) {
        this.beginVideoPlayTime = 0L;
        this.videoPlayedTime = 0L;
        if (!sph.a()) {
            showRetryView();
            pkp.z(C2433R.string.cz_, 0);
            return;
        }
        initPlayer();
        this.beginLoadVideoTime = System.currentTimeMillis();
        this.videoLoadedTime = 0L;
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.d(str);
        }
        CutMeOnlinePlayer cutMeOnlinePlayer2 = this.onlinePlayer;
        if (cutMeOnlinePlayer2 != null) {
            cutMeOnlinePlayer2.i();
        }
    }

    private final void releasePlayer() {
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.e();
        }
        this.onlinePlayer = null;
    }

    private final void setPlayerSize() {
        ViewGroup.LayoutParams layoutParams = getViewBinding().y.getLayoutParams();
        int i = this.playerHeight;
        if (i != 0) {
            layoutParams.height = i;
            getViewBinding().y.setLayoutParams(layoutParams);
        }
        ViewGroup.LayoutParams layoutParams2 = getViewBinding().d.getLayoutParams();
        int i2 = this.playerWidth;
        if (i2 != 0) {
            layoutParams2.width = i2;
            getViewBinding().d.setLayoutParams(layoutParams2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoadingView() {
        getViewBinding().c.setVisibility(0);
        getViewBinding().u.setVisibility(0);
        getViewBinding().h.getVisibility();
        getViewBinding().v.setVisibility(8);
        getViewBinding().b.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRetryView() {
        getViewBinding().v.setVisibility(0);
        getViewBinding().b.setVisibility(0);
        getViewBinding().h.setVisibility(0);
        getViewBinding().c.setVisibility(0);
        getViewBinding().u.setVisibility(8);
    }

    public final void doDismiss() {
        doDismiss$default(this, false, 1, null);
    }

    public final void doDismiss(boolean z2) {
        this.dismissFromCustomView = z2;
        super.dismiss();
    }

    @Nullable
    public final Integer getCoverResId() {
        return this.coverResId;
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @Nullable
    public final View getCustomBottomView() {
        return this.customBottomView;
    }

    public final int getPlayerHeight() {
        return this.playerHeight;
    }

    public final int getPlayerWidth() {
        return this.playerWidth;
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    @NotNull
    public final sm9 getViewBinding() {
        sm9 sm9Var = this.viewBinding;
        if (sm9Var != null) {
            return sm9Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.videoUrl = arguments.getString("video_url");
            this.playerWidth = arguments.getInt("player_width");
            this.playerHeight = arguments.getInt("player_height");
            this.dismissOnTouchOutside = arguments.getBoolean("dismissOnTouchOutside");
            this.showClose = arguments.getBoolean("show_close", true);
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(C2433R.color.axw);
        }
        sm9 inflate = sm9.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setViewBinding(inflate);
        View view = this.customBottomView;
        if (view != null) {
            getViewBinding().f18771x.addView(view);
        }
        getViewBinding().f.setClickable(false);
        setPlayerSize();
        Integer num = this.coverResId;
        if (num != null) {
            getViewBinding().h.setImageResource(num.intValue());
        }
        String str = this.coverUrl;
        if (str != null) {
            getViewBinding().h.setImageURI(str);
        }
        return getViewBinding().w();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Function2<Long, Boolean, Unit> z2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        long currentTimeMillis = this.beginVideoPlayTime != 0 ? (System.currentTimeMillis() + this.videoPlayedTime) - this.beginVideoPlayTime : 0L;
        x xVar = this.playCallback;
        if (xVar != null && (z2 = xVar.z()) != null) {
            z2.mo0invoke(Long.valueOf(currentTimeMillis), Boolean.valueOf(this.dismissFromCustomView));
        }
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.j();
        }
        releasePlayer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        onPausePlay();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        onResumePlay();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Function0<Unit> y2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initPlayer();
        initPlayerView();
        initListener();
        String str = this.videoUrl;
        if (str != null) {
            playVideo(str);
        }
        x xVar = this.playCallback;
        if (xVar != null && (y2 = xVar.y()) != null) {
            y2.invoke();
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(this.dismissOnTouchOutside);
        }
    }

    public final void setCoverResId(@Nullable Integer num) {
        this.coverResId = num;
    }

    public final void setCoverUrl(@Nullable String str) {
        this.coverUrl = str;
    }

    public final void setCustomBottomView(@Nullable View view) {
        this.customBottomView = view;
    }

    public final void setPlayCallback(@Nullable Function1<? super x, Unit> function1) {
        if (function1 == null) {
            this.playCallback = null;
            return;
        }
        x xVar = new x(this);
        function1.invoke(xVar);
        this.playCallback = xVar;
    }

    public final void setPlayerHeight(int i) {
        this.playerHeight = i;
    }

    public final void setPlayerWidth(int i) {
        this.playerWidth = i;
    }

    public final void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
    }

    public final void setViewBinding(@NotNull sm9 sm9Var) {
        Intrinsics.checkNotNullParameter(sm9Var, "<set-?>");
        this.viewBinding = sm9Var;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(@NotNull FragmentManager manager, @Nullable String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        p i = manager.i();
        Intrinsics.checkNotNullExpressionValue(i, "beginTransaction(...)");
        i.w(this, str);
        i.b();
    }

    public final void show(@NotNull CompatBaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.m1()) {
            return;
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        show(supportFragmentManager, "GuideVideoPreviewDialog");
    }
}

~~~

### additional: sg/bigo/likee/moment/struct/PostInfoStruct.java
~~~java
package sg.bigo.likee.moment.struct;

import android.os.Parcel;
import android.os.Parcelable;
import com.yy.sdk.module.videocommunity.data.PostEventInfo;
import com.yy.sdk.protocol.videocommunity.AtInfo;
import com.yy.sdk.protocol.videocommunity.BaseMomentTopicInfo;
import com.yysdk.mobile.venus.VenusCommonDefined;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.moment.link.MomentEventInfo;
import sg.bigo.likee.moment.upload.PictureInfoStruct;
import sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource;
import sg.bigo.live.protocol.live.pk.LinkFriendInfo;
import sg.bigo.live.storage.x;
import video.like.s5n;

@Metadata
@SourceDebugExtension({"SMAP\nPostInfoStruct.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PostInfoStruct.kt\nsg/bigo/likee/moment/struct/PostInfoStruct\n+ 2 ObjectExtension.kt\nsg/bigo/live/util/ObjectExtensionKt\n*L\n1#1,382:1\n62#2,5:383\n*S KotlinDebug\n*F\n+ 1 PostInfoStruct.kt\nsg/bigo/likee/moment/struct/PostInfoStruct\n*L\n241#1:383,5\n*E\n"})
/* loaded from: classes10.dex */
public final class PostInfoStruct implements Parcelable {
    public static final short CONTENT_TYPE_LIVE = 2;
    public static final short CONTENT_TYPE_MOMENT = 0;
    public static final short CONTENT_TYPE_VIDEO = 1;
    private static final long DRAFT_MOMENT_ID = 100;
    public static final short FORWARD_TYPE_NONE = 0;
    public static final short FORWARD_TYPE_VIDEO = 1;
    private static final short KEY_AT_INFO = 0;
    private static final short KEY_AVATAR = 2;
    public static final short KEY_COMMENT_CNT = 1;
    private static final short KEY_EVENT_INFO = 6;
    public static final short KEY_IS_LIKE = 10;
    public static final short KEY_LIKE_CNT = 0;
    private static final short KEY_LIVE_INFO = 8;
    public static final short KEY_NEARBY_DISTANCE = 3;
    private static final short KEY_NICKNAME = 1;
    private static final short KEY_PGC_INFO = 4;
    public static final short KEY_PRIVACY_TYPE = 2;
    public static final short KEY_RELATION = 4;
    public static final short KEY_TAG_TYPE = 5;
    private static final short KEY_TOPIC_INFO = 5;
    private static final short KEY_VIDEO_HASH_TAG_INFO = 9;
    private static final short KEY_VIDEO_INFO = 7;
    public static final short KEY_VIDEO_URL = 11;
    public static final int POST_TYPE_LIVE = 5;
    public static final int POST_TYPE_ONLY_PIC = 2;
    public static final int POST_TYPE_ONLY_TEXT = 1;
    public static final int POST_TYPE_TEXT_AND_PIC = 3;
    public static final int POST_TYPE_VIDEO = 4;
    public static final int PRIVACY_LEVEL_ALL = 0;
    public static final int PRIVACY_LEVEL_ERROR = 3;
    public static final int PRIVACY_LEVEL_MYSELF = 1;
    public static final int PRIVACY_LEVEL_NOBODY = 2;
    public static final int RELATION_FOLLOW = 1;
    public static final int RELATION_UN_FOLLOW = 0;

    @NotNull
    public static final String TAG = "PostInfoStruct";

    @NotNull
    private List<AtInfo> atInfo;

    @Nullable
    private String avatarUrl;
    private int commentCnt;

    @Nullable
    private String content;
    private short contentType;

    @Nullable
    private String dispatchId;
    private int distance;

    @NotNull
    private List<MomentEventInfo> eventInfos;
    private short forwardType;

    @Nullable
    private VideoDetailDataSource.DetailData forwardVideo;
    private int index;
    private int likeCnt;
    private int likeState;

    @Nullable
    private LiveStruct liveStrut;
    private long momentId;

    @Nullable
    private String momentVisitId;

    @Nullable
    private String name;

    @Nullable
    private String pgcType;

    @NotNull
    private List<PictureInfoStruct> pictureInfo;
    private long posterUid;
    private int privacyLevel;
    private int privacyType;
    private int relation;
    private int status;
    private int tagType;
    private int timestamp;

    @Nullable
    private String tips;

    @Nullable
    private BaseMomentTopicInfo topicInfo;
    private long uniqueId;

    @NotNull
    private VideoStruct videoStruct;

    @NotNull
    public static final z Companion = new z(null);

    @NotNull
    public static final Parcelable.Creator<PostInfoStruct> CREATOR = new y();

    @Metadata
    public static final class LiveStruct implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<LiveStruct> CREATOR = new z();

        @s5n(LinkFriendInfo.KEY_ROOMID)
        private final long roomId;

        @s5n("room_type")
        private final int roomType;

        @s5n("view_count")
        private final int viewCount;

        public static final class z implements Parcelable.Creator<LiveStruct> {
            @Override // android.os.Parcelable.Creator
            public final LiveStruct createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new LiveStruct(parcel.readLong(), parcel.readInt(), parcel.readInt());
            }

            @Override // android.os.Parcelable.Creator
            public final LiveStruct[] newArray(int i) {
                return new LiveStruct[i];
            }
        }

        public LiveStruct() {
            this(0L, 0, 0, 7, null);
        }

        public LiveStruct(long j, int i, int i2) {
            this.roomId = j;
            this.roomType = i;
            this.viewCount = i2;
        }

        public /* synthetic */ LiveStruct(long j, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
            this((i3 & 1) != 0 ? 0L : j, (i3 & 2) != 0 ? 0 : i, (i3 & 4) != 0 ? 0 : i2);
        }

        public static /* synthetic */ LiveStruct copy$default(LiveStruct liveStruct, long j, int i, int i2, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                j = liveStruct.roomId;
            }
            if ((i3 & 2) != 0) {
                i = liveStruct.roomType;
            }
            if ((i3 & 4) != 0) {
                i2 = liveStruct.viewCount;
            }
            return liveStruct.copy(j, i, i2);
        }

        public final long component1() {
            return this.roomId;
        }

        public final int component2() {
            return this.roomType;
        }

        public final int component3() {
            return this.viewCount;
        }

        @NotNull
        public final LiveStruct copy(long j, int i, int i2) {
            return new LiveStruct(j, i, i2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveStruct)) {
                return false;
            }
            LiveStruct liveStruct = (LiveStruct) obj;
            return this.roomId == liveStruct.roomId && this.roomType == liveStruct.roomType && this.viewCount == liveStruct.viewCount;
        }

        public final long getRoomId() {
            return this.roomId;
        }

        public final int getRoomType() {
            return this.roomType;
        }

        public final int getViewCount() {
            return this.viewCount;
        }

        public int hashCode() {
            long j = this.roomId;
            return (((((int) (j ^ (j >>> 32))) * 31) + this.roomType) * 31) + this.viewCount;
        }

        @NotNull
        public String toString() {
            return "LiveStruct(roomId=" + this.roomId + ", roomType=" + this.roomType + ", viewCount=" + this.viewCount + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            out.writeLong(this.roomId);
            out.writeInt(this.roomType);
            out.writeInt(this.viewCount);
        }
    }

    @Metadata
    public static final class VideoStruct implements Parcelable {

        @NotNull
        public static final Parcelable.Creator<VideoStruct> CREATOR = new z();

        @NotNull
        private Map<String, ? extends PostEventInfo> contentHashTagInfo;
        private long videoLikeId;

        @Nullable
        private String videoUrl;

        public static final class z implements Parcelable.Creator<VideoStruct> {
            @Override // android.os.Parcelable.Creator
            public final VideoStruct createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int readInt = parcel.readInt();
                LinkedHashMap linkedHashMap = new LinkedHashMap(readInt);
                for (int i = 0; i != readInt; i++) {
                    linkedHashMap.put(parcel.readString(), parcel.readParcelable(VideoStruct.class.getClassLoader()));
                }
                return new VideoStruct(linkedHashMap, parcel.readLong(), parcel.readString());
            }

            @Override // android.os.Parcelable.Creator
            public final VideoStruct[] newArray(int i) {
                return new VideoStruct[i];
            }
        }

        public VideoStruct() {
            this(null, 0L, null, 7, null);
        }

        public VideoStruct(@NotNull Map<String, ? extends PostEventInfo> contentHashTagInfo, long j, @Nullable String str) {
            Intrinsics.checkNotNullParameter(contentHashTagInfo, "contentHashTagInfo");
            this.contentHashTagInfo = contentHashTagInfo;
            this.videoLikeId = j;
            this.videoUrl = str;
        }

        public /* synthetic */ VideoStruct(Map map, long j, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? new HashMap() : map, (i & 2) != 0 ? 0L : j, (i & 4) != 0 ? null : str);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ VideoStruct copy$default(VideoStruct videoStruct, Map map, long j, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                map = videoStruct.contentHashTagInfo;
            }
            if ((i & 2) != 0) {
                j = videoStruct.videoLikeId;
            }
            if ((i & 4) != 0) {
                str = videoStruct.videoUrl;
            }
            return videoStruct.copy(map, j, str);
        }

        @NotNull
        public final Map<String, PostEventInfo> component1() {
            return this.contentHashTagInfo;
        }

        public final long component2() {
            return this.videoLikeId;
        }

        @Nullable
        public final String component3() {
            return this.videoUrl;
        }

        @NotNull
        public final VideoStruct copy(@NotNull Map<String, ? extends PostEventInfo> contentHashTagInfo, long j, @Nullable String str) {
            Intrinsics.checkNotNullParameter(contentHashTagInfo, "contentHashTagInfo");
            return new VideoStruct(contentHashTagInfo, j, str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof VideoStruct)) {
                return false;
            }
            VideoStruct videoStruct = (VideoStruct) obj;
            return Intrinsics.areEqual(this.contentHashTagInfo, videoStruct.contentHashTagInfo) && this.videoLikeId == videoStruct.videoLikeId && Intrinsics.areEqual(this.videoUrl, videoStruct.videoUrl);
        }

        @NotNull
        public final Map<String, PostEventInfo> getContentHashTagInfo() {
            return this.contentHashTagInfo;
        }

        public final long getVideoLikeId() {
            return this.videoLikeId;
        }

        @Nullable
        public final String getVideoUrl() {
            return this.videoUrl;
        }

        public int hashCode() {
            int hashCode = this.contentHashTagInfo.hashCode() * 31;
            long j = this.videoLikeId;
            int i = (hashCode + ((int) (j ^ (j >>> 32)))) * 31;
            String str = this.videoUrl;
            return i + (str == null ? 0 : str.hashCode());
        }

        public final void setContentHashTagInfo(@NotNull Map<String, ? extends PostEventInfo> map) {
            Intrinsics.checkNotNullParameter(map, "<set-?>");
            this.contentHashTagInfo = map;
        }

        public final void setVideoLikeId(long j) {
            this.videoLikeId = j;
        }

        public final void setVideoUrl(@Nullable String str) {
            this.videoUrl = str;
        }

        @NotNull
        public String toString() {
            return "VideoStruct(contentHashTagInfo=" + this.contentHashTagInfo + ", videoLikeId=" + this.videoLikeId + ", videoUrl=" + this.videoUrl + ")";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@NotNull Parcel out, int i) {
            Intrinsics.checkNotNullParameter(out, "out");
            Map<String, ? extends PostEventInfo> map = this.contentHashTagInfo;
            out.writeInt(map.size());
            for (Map.Entry<String, ? extends PostEventInfo> entry : map.entrySet()) {
                out.writeString(entry.getKey());
                out.writeParcelable(entry.getValue(), i);
            }
            out.writeLong(this.videoLikeId);
            out.writeString(this.videoUrl);
        }
    }

    public static final class y implements Parcelable.Creator<PostInfoStruct> {
        @Override // android.os.Parcelable.Creator
        public final PostInfoStruct createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int readInt = parcel.readInt();
            short readInt2 = (short) parcel.readInt();
            long readLong = parcel.readLong();
            long readLong2 = parcel.readLong();
            int readInt3 = parcel.readInt();
            int readInt4 = parcel.readInt();
            int readInt5 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt5);
            for (int i = 0; i != readInt5; i++) {
                arrayList.add(parcel.readParcelable(PostInfoStruct.class.getClassLoader()));
            }
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            String readString4 = parcel.readString();
            int readInt6 = parcel.readInt();
            int readInt7 = parcel.readInt();
            int readInt8 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(readInt8);
            int i2 = 0;
            while (i2 != readInt8) {
                arrayList2.add(parcel.readParcelable(PostInfoStruct.class.getClassLoader()));
                i2++;
                readInt8 = readInt8;
            }
            int readInt9 = parcel.readInt();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            int readInt10 = parcel.readInt();
            int readInt11 = parcel.readInt();
            int readInt12 = parcel.readInt();
            int readInt13 = parcel.readInt();
            String readString7 = parcel.readString();
            BaseMomentTopicInfo baseMomentTopicInfo = (BaseMomentTopicInfo) parcel.readParcelable(PostInfoStruct.class.getClassLoader());
            int readInt14 = parcel.readInt();
            int readInt15 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(readInt15);
            int i3 = 0;
            while (i3 != readInt15) {
                arrayList3.add(MomentEventInfo.CREATOR.createFromParcel(parcel));
                i3++;
                readInt15 = readInt15;
            }
            return new PostInfoStruct(readInt, readInt2, readLong, readLong2, readInt3, readInt4, arrayList, readString, readString2, readString3, readString4, readInt6, readInt7, arrayList2, readInt9, readString5, readString6, readInt10, readInt11, readInt12, readInt13, readString7, baseMomentTopicInfo, readInt14, arrayList3, (VideoDetailDataSource.DetailData) parcel.readParcelable(PostInfoStruct.class.getClassLoader()), parcel.readLong(), parcel.readInt() == 0 ? null : LiveStruct.CREATOR.createFromParcel(parcel), (short) parcel.readInt(), VideoStruct.CREATOR.createFromParcel(parcel));
        }

        @Override // android.os.Parcelable.Creator
        public final PostInfoStruct[] newArray(int i) {
            return new PostInfoStruct[i];
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public PostInfoStruct() {
        this(0, (short) 0, 0L, 0L, 0, 0, null, null, null, null, null, 0, 0, null, 0, null, null, 0, 0, 0, 0, null, null, 0, null, null, 0L, null, (short) 0, null, 1073741823, null);
    }

    public PostInfoStruct(int i, short s2, long j, long j2, int i2, int i3, @NotNull List<PictureInfoStruct> pictureInfo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i4, int i5, @NotNull List<AtInfo> atInfo, int i6, @Nullable String str5, @Nullable String str6, int i7, int i8, int i9, int i10, @Nullable String str7, @Nullable BaseMomentTopicInfo baseMomentTopicInfo, int i11, @NotNull List<MomentEventInfo> eventInfos, @Nullable VideoDetailDataSource.DetailData detailData, long j3, @Nullable LiveStruct liveStruct, short s3, @NotNull VideoStruct videoStruct) {
        Intrinsics.checkNotNullParameter(pictureInfo, "pictureInfo");
        Intrinsics.checkNotNullParameter(atInfo, "atInfo");
        Intrinsics.checkNotNullParameter(eventInfos, "eventInfos");
        Intrinsics.checkNotNullParameter(videoStruct, "videoStruct");
        this.privacyLevel = i;
        this.forwardType = s2;
        this.momentId = j;
        this.posterUid = j2;
        this.timestamp = i2;
        this.status = i3;
        this.pictureInfo = pictureInfo;
        this.avatarUrl = str;
        this.pgcType = str2;
        this.name = str3;
        this.content = str4;
        this.likeCnt = i4;
        this.commentCnt = i5;
        this.atInfo = atInfo;
        this.likeState = i6;
        this.momentVisitId = str5;
        this.tips = str6;
        this.relation = i7;
        this.privacyType = i8;
        this.distance = i9;
        this.index = i10;
        this.dispatchId = str7;
        this.topicInfo = baseMomentTopicInfo;
        this.tagType = i11;
        this.eventInfos = eventInfos;
        this.forwardVideo = detailData;
        this.uniqueId = j3;
        this.liveStrut = liveStruct;
        this.contentType = s3;
        this.videoStruct = videoStruct;
    }

    public /* synthetic */ PostInfoStruct(int i, short s2, long j, long j2, int i2, int i3, List list, String str, String str2, String str3, String str4, int i4, int i5, List list2, int i6, String str5, String str6, int i7, int i8, int i9, int i10, String str7, BaseMomentTopicInfo baseMomentTopicInfo, int i11, List list3, VideoDetailDataSource.DetailData detailData, long j3, LiveStruct liveStruct, short s3, VideoStruct videoStruct, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? 0 : i, (i12 & 2) != 0 ? (short) 0 : s2, (i12 & 4) != 0 ? 0L : j, (i12 & 8) != 0 ? 0L : j2, (i12 & 16) != 0 ? 0 : i2, (i12 & 32) != 0 ? 0 : i3, (i12 & 64) != 0 ? new ArrayList() : list, (i12 & 128) != 0 ? null : str, (i12 & 256) != 0 ? null : str2, (i12 & 512) != 0 ? null : str3, (i12 & 1024) != 0 ? null : str4, (i12 & 2048) != 0 ? 0 : i4, (i12 & 4096) != 0 ? 0 : i5, (i12 & VenusCommonDefined.ST_MOBILE_HAND_PISTOL) != 0 ? new ArrayList() : list2, (i12 & VenusCommonDefined.ST_MOBILE_HAND_LOVE) != 0 ? 0 : i6, (i12 & VenusCommonDefined.ST_MOBILE_HAND_HOLDUP) != 0 ? null : str5, (i12 & 65536) != 0 ? null : str6, (i12 & 131072) != 0 ? -1 : i7, (i12 & 262144) != 0 ? 0 : i8, (i12 & 524288) != 0 ? 0 : i9, (i12 & VenusCommonDefined.ST_MOBILE_HAND_FINGER_INDEX) != 0 ? 0 : i10, (i12 & 2097152) != 0 ? null : str7, (i12 & VenusCommonDefined.ST_MOBILE_HAND_666) != 0 ? null : baseMomentTopicInfo, (i12 & VenusCommonDefined.ST_MOBILE_HAND_BLESS) == 0 ? i11 : -1, (i12 & 16777216) != 0 ? new ArrayList() : list3, (i12 & VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_ENABLE_EXTRA_HD) != 0 ? null : detailData, (i12 & VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_DISABLE_EXTRA_HD) != 0 ? 0L : j3, (i12 & VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_ENABLE_EARLY_EXIT) != 0 ? null : liveStruct, (i12 & 268435456) != 0 ? (short) 0 : s3, (i12 & 536870912) != 0 ? new VideoStruct(null, 0L, null, 7, null) : videoStruct);
    }

    public final int component1() {
        return this.privacyLevel;
    }

    @Nullable
    public final String component10() {
        return this.name;
    }

    @Nullable
    public final String component11() {
        return this.content;
    }

    public final int component12() {
        return this.likeCnt;
    }

    public final int component13() {
        return this.commentCnt;
    }

    @NotNull
    public final List<AtInfo> component14() {
        return this.atInfo;
    }

    public final int component15() {
        return this.likeState;
    }

    @Nullable
    public final String component16() {
        return this.momentVisitId;
    }

    @Nullable
    public final String component17() {
        return this.tips;
    }

    public final int component18() {
        return this.relation;
    }

    public final int component19() {
        return this.privacyType;
    }

    public final short component2() {
        return this.forwardType;
    }

    public final int component20() {
        return this.distance;
    }

    public final int component21() {
        return this.index;
    }

    @Nullable
    public final String component22() {
        return this.dispatchId;
    }

    @Nullable
    public final BaseMomentTopicInfo component23() {
        return this.topicInfo;
    }

    public final int component24() {
        return this.tagType;
    }

    @NotNull
    public final List<MomentEventInfo> component25() {
        return this.eventInfos;
    }

    @Nullable
    public final VideoDetailDataSource.DetailData component26() {
        return this.forwardVideo;
    }

    public final long component27() {
        return this.uniqueId;
    }

    @Nullable
    public final LiveStruct component28() {
        return this.liveStrut;
    }

    public final short component29() {
        return this.contentType;
    }

    public final long component3() {
        return this.momentId;
    }

    @NotNull
    public final VideoStruct component30() {
        return this.videoStruct;
    }

    public final long component4() {
        return this.posterUid;
    }

    public final int component5() {
        return this.timestamp;
    }

    public final int component6() {
        return this.status;
    }

    @NotNull
    public final List<PictureInfoStruct> component7() {
        return this.pictureInfo;
    }

    @Nullable
    public final String component8() {
        return this.avatarUrl;
    }

    @Nullable
    public final String component9() {
        return this.pgcType;
    }

    @NotNull
    public final PostInfoStruct copy(int i, short s2, long j, long j2, int i2, int i3, @NotNull List<PictureInfoStruct> pictureInfo, @Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4, int i4, int i5, @NotNull List<AtInfo> atInfo, int i6, @Nullable String str5, @Nullable String str6, int i7, int i8, int i9, int i10, @Nullable String str7, @Nullable BaseMomentTopicInfo baseMomentTopicInfo, int i11, @NotNull List<MomentEventInfo> eventInfos, @Nullable VideoDetailDataSource.DetailData detailData, long j3, @Nullable LiveStruct liveStruct, short s3, @NotNull VideoStruct videoStruct) {
        Intrinsics.checkNotNullParameter(pictureInfo, "pictureInfo");
        Intrinsics.checkNotNullParameter(atInfo, "atInfo");
        Intrinsics.checkNotNullParameter(eventInfos, "eventInfos");
        Intrinsics.checkNotNullParameter(videoStruct, "videoStruct");
        return new PostInfoStruct(i, s2, j, j2, i2, i3, pictureInfo, str, str2, str3, str4, i4, i5, atInfo, i6, str5, str6, i7, i8, i9, i10, str7, baseMomentTopicInfo, i11, eventInfos, detailData, j3, liveStruct, s3, videoStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.areEqual(PostInfoStruct.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type sg.bigo.likee.moment.struct.PostInfoStruct");
        PostInfoStruct postInfoStruct = (PostInfoStruct) obj;
        return this.privacyLevel == postInfoStruct.privacyLevel && this.forwardType == postInfoStruct.forwardType && this.momentId == postInfoStruct.momentId && this.posterUid == postInfoStruct.posterUid && this.timestamp == postInfoStruct.timestamp && this.status == postInfoStruct.status && Intrinsics.areEqual(this.pictureInfo, postInfoStruct.pictureInfo) && Intrinsics.areEqual(this.avatarUrl, postInfoStruct.avatarUrl) && Intrinsics.areEqual(this.pgcType, postInfoStruct.pgcType) && Intrinsics.areEqual(this.name, postInfoStruct.name) && Intrinsics.areEqual(this.content, postInfoStruct.content) && this.likeCnt == postInfoStruct.likeCnt && this.commentCnt == postInfoStruct.commentCnt && Intrinsics.areEqual(this.atInfo, postInfoStruct.atInfo) && this.likeState == postInfoStruct.likeState && Intrinsics.areEqual(this.tips, postInfoStruct.tips) && this.relation == postInfoStruct.relation && this.privacyType == postInfoStruct.privacyType && this.distance == postInfoStruct.distance && this.index == postInfoStruct.index && Intrinsics.areEqual(this.topicInfo, postInfoStruct.topicInfo) && this.tagType == postInfoStruct.tagType && Intrinsics.areEqual(this.forwardVideo, postInfoStruct.forwardVideo) && this.uniqueId == postInfoStruct.uniqueId && this.contentType == postInfoStruct.contentType && Intrinsics.areEqual(this.videoStruct, postInfoStruct.videoStruct);
    }

    @NotNull
    public final List<AtInfo> getAtInfo() {
        return this.atInfo;
    }

    @Nullable
    public final String getAvatarUrl() {
        return this.avatarUrl;
    }

    public final int getCommentCnt() {
        return this.commentCnt;
    }

    @Nullable
    public final String getContent() {
        return this.content;
    }

    public final short getContentType() {
        return this.contentType;
    }

    @Nullable
    public final String getDispatchId() {
        return this.dispatchId;
    }

    public final int getDistance() {
        return this.distance;
    }

    @NotNull
    public final List<MomentEventInfo> getEventInfos() {
        return this.eventInfos;
    }

    public final short getForwardType() {
        return this.forwardType;
    }

    @Nullable
    public final VideoDetailDataSource.DetailData getForwardVideo() {
        return this.forwardVideo;
    }

    public final int getIndex() {
        return this.index;
    }

    public final int getLikeCnt() {
        return this.likeCnt;
    }

    public final int getLikeState() {
        return this.likeState;
    }

    @Nullable
    public final LiveStruct getLiveStrut() {
        return this.liveStrut;
    }

    public final long getMomentId() {
        return this.momentId;
    }

    @Nullable
    public final String getMomentVisitId() {
        return this.momentVisitId;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getPgcType() {
        return this.pgcType;
    }

    @NotNull
    public final List<PictureInfoStruct> getPictureInfo() {
        return this.pictureInfo;
    }

    public final int getPostType() {
        short s2 = this.contentType;
        if (s2 == 1) {
            return 4;
        }
        if (s2 == 2) {
            return 5;
        }
        String str = this.content;
        if (str == null || str.length() <= 0) {
            return 2;
        }
        return !this.pictureInfo.isEmpty() ? 3 : 1;
    }

    public final long getPosterUid() {
        return this.posterUid;
    }

    public final int getPrivacyLevel() {
        return this.privacyLevel;
    }

    public final int getPrivacyType() {
        return this.privacyType;
    }

    public final int getRelation() {
        return this.relation;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean getStructVisibility() {
        int i = this.privacyLevel;
        if (i == 0) {
            return true;
        }
        if (i != 1) {
            if (i != 2) {
            }
        } else if (this.posterUid == x.w()) {
            return true;
        }
        return false;
    }

    public final int getTagType() {
        return this.tagType;
    }

    public final int getTimestamp() {
        return this.timestamp;
    }

    @Nullable
    public final String getTips() {
        return this.tips;
    }

    @Nullable
    public final BaseMomentTopicInfo getTopicInfo() {
        return this.topicInfo;
    }

    public final long getUniqueId() {
        return this.uniqueId;
    }

    @NotNull
    public final VideoStruct getVideoStruct() {
        return this.videoStruct;
    }

    public final boolean hasTopic() {
        return this.topicInfo != null;
    }

    public int hashCode() {
        int i = ((this.privacyLevel * 31) + this.forwardType) * 31;
        long j = this.momentId;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.posterUid;
        int hashCode = (((((((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.timestamp) * 31) + this.status) * 31) + this.pictureInfo.hashCode()) * 31;
        String str = this.avatarUrl;
        int hashCode2 = (hashCode + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.pgcType;
        int hashCode3 = (hashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31;
        String str3 = this.name;
        int hashCode4 = (hashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
        String str4 = this.content;
        int hashCode5 = (((((((((hashCode4 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.likeCnt) * 31) + this.commentCnt) * 31) + this.atInfo.hashCode()) * 31) + this.likeState) * 31;
        String str5 = this.tips;
        int hashCode6 = (((((((((hashCode5 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.relation) * 31) + this.privacyType) * 31) + this.distance) * 31) + this.index) * 31;
        BaseMomentTopicInfo baseMomentTopicInfo = this.topicInfo;
        int hashCode7 = (((hashCode6 + (baseMomentTopicInfo != null ? baseMomentTopicInfo.hashCode() : 0)) * 31) + this.tagType) * 31;
        VideoDetailDataSource.DetailData detailData = this.forwardVideo;
        return ((((hashCode7 + (detailData != null ? detailData.hashCode() : 0)) * 31) + this.contentType) * 31) + this.videoStruct.hashCode();
    }

    public final boolean isFollowed() {
        return this.relation == 1;
    }

    public final boolean isForward() {
        return 1 == this.forwardType;
    }

    public final boolean isLiveContent() {
        return 2 == this.contentType;
    }

    public final boolean isVideoContent() {
        return 1 == this.contentType;
    }

    public final boolean needUpdateType() {
        return this.forwardType > 1;
    }

    public final void setAtInfo(@NotNull List<AtInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.atInfo = list;
    }

    public final void setAvatarUrl(@Nullable String str) {
        this.avatarUrl = str;
    }

    public final void setCommentCnt(int i) {
        this.commentCnt = i;
    }

    public final void setContent(@Nullable String str) {
        this.content = str;
    }

    public final void setContentType(short s2) {
        this.contentType = s2;
    }

    public final void setDispatchId(@Nullable String str) {
        this.dispatchId = str;
    }

    public final void setDistance(int i) {
        this.distance = i;
    }

    public final void setEventInfos(@NotNull List<MomentEventInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.eventInfos = list;
    }

    public final void setForwardType(short s2) {
        this.forwardType = s2;
    }

    public final void setForwardVideo(@Nullable VideoDetailDataSource.DetailData detailData) {
        this.forwardVideo = detailData;
    }

    public final void setIndex(int i) {
        this.index = i;
    }

    public final void setLikeCnt(int i) {
        this.likeCnt = i;
    }

    public final void setLikeState(int i) {
        this.likeState = i;
    }

    public final void setLiveStrut(@Nullable LiveStruct liveStruct) {
        this.liveStrut = liveStruct;
    }

    public final void setMomentId(long j) {
        this.momentId = j;
    }

    public final void setMomentVisitId(@Nullable String str) {
        this.momentVisitId = str;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setPgcType(@Nullable String str) {
        this.pgcType = str;
    }

    public final void setPictureInfo(@NotNull List<PictureInfoStruct> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.pictureInfo = list;
    }

    public final void setPosterUid(long j) {
        this.posterUid = j;
    }

    public final void setPrivacyLevel(int i) {
        this.privacyLevel = i;
    }

    public final void setPrivacyType(int i) {
        this.privacyType = i;
    }

    public final void setRelation(int i) {
        this.relation = i;
    }

    public final void setStatus(int i) {
        this.status = i;
    }

    public final void setTagType(int i) {
        this.tagType = i;
    }

    public final void setTimestamp(int i) {
        this.timestamp = i;
    }

    public final void setTips(@Nullable String str) {
        this.tips = str;
    }

    public final void setTopicInfo(@Nullable BaseMomentTopicInfo baseMomentTopicInfo) {
        this.topicInfo = baseMomentTopicInfo;
    }

    public final void setUniqueId(long j) {
        this.uniqueId = j;
    }

    public final void setVideoStruct(@NotNull VideoStruct videoStruct) {
        Intrinsics.checkNotNullParameter(videoStruct, "<set-?>");
        this.videoStruct = videoStruct;
    }

    @NotNull
    public String toString() {
        int i = this.privacyLevel;
        short s2 = this.forwardType;
        long j = this.momentId;
        long j2 = this.posterUid;
        int i2 = this.timestamp;
        int i3 = this.status;
        List<PictureInfoStruct> list = this.pictureInfo;
        String str = this.avatarUrl;
        String str2 = this.pgcType;
        String str3 = this.name;
        String str4 = this.content;
        int i4 = this.likeCnt;
        int i5 = this.commentCnt;
        List<AtInfo> list2 = this.atInfo;
        int i6 = this.likeState;
        String str5 = this.momentVisitId;
        String str6 = this.tips;
        int i7 = this.relation;
        int i8 = this.privacyType;
        int i9 = this.distance;
        int i10 = this.index;
        String str7 = this.dispatchId;
        BaseMomentTopicInfo baseMomentTopicInfo = this.topicInfo;
        int i11 = this.tagType;
        List<MomentEventInfo> list3 = this.eventInfos;
        VideoDetailDataSource.DetailData detailData = this.forwardVideo;
        long j3 = this.uniqueId;
        LiveStruct liveStruct = this.liveStrut;
        short s3 = this.contentType;
        return "PostInfoStruct(privacyLevel=" + i + ", forwardType=" + ((int) s2) + ", momentId=" + j + ", posterUid=" + j2 + ", timestamp=" + i2 + ", status=" + i3 + ", pictureInfo=" + list + ", avatarUrl=" + str + ", pgcType=" + str2 + ", name=" + str3 + ", content=" + str4 + ", likeCnt=" + i4 + ", commentCnt=" + i5 + ", atInfo=" + list2 + ", likeState=" + i6 + ", momentVisitId=" + str5 + ", tips=" + str6 + ", relation=" + i7 + ", privacyType=" + i8 + ", distance=" + i9 + ", index=" + i10 + ", dispatchId=" + str7 + " topicInfo=" + baseMomentTopicInfo + ", tagType=" + i11 + ", eventInfos=" + list3 + ", forwardVideo=" + detailData + ", uniqueId=" + j3 + ", liveStrut=" + liveStruct + ", contentType=" + ((int) s3) + ", videoStruct=" + this.videoStruct + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeInt(this.privacyLevel);
        out.writeInt(this.forwardType);
        out.writeLong(this.momentId);
        out.writeLong(this.posterUid);
        out.writeInt(this.timestamp);
        out.writeInt(this.status);
        List<PictureInfoStruct> list = this.pictureInfo;
        out.writeInt(list.size());
        Iterator<PictureInfoStruct> it = list.iterator();
        while (it.hasNext()) {
            out.writeParcelable(it.next(), i);
        }
        out.writeString(this.avatarUrl);
        out.writeString(this.pgcType);
        out.writeString(this.name);
        out.writeString(this.content);
        out.writeInt(this.likeCnt);
        out.writeInt(this.commentCnt);
        List<AtInfo> list2 = this.atInfo;
        out.writeInt(list2.size());
        Iterator<AtInfo> it2 = list2.iterator();
        while (it2.hasNext()) {
            out.writeParcelable(it2.next(), i);
        }
        out.writeInt(this.likeState);
        out.writeString(this.momentVisitId);
        out.writeString(this.tips);
        out.writeInt(this.relation);
        out.writeInt(this.privacyType);
        out.writeInt(this.distance);
        out.writeInt(this.index);
        out.writeString(this.dispatchId);
        out.writeParcelable(this.topicInfo, i);
        out.writeInt(this.tagType);
        List<MomentEventInfo> list3 = this.eventInfos;
        out.writeInt(list3.size());
        Iterator<MomentEventInfo> it3 = list3.iterator();
        while (it3.hasNext()) {
            it3.next().writeToParcel(out, i);
        }
        out.writeParcelable(this.forwardVideo, i);
        out.writeLong(this.uniqueId);
        LiveStruct liveStruct = this.liveStrut;
        if (liveStruct == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            liveStruct.writeToParcel(out, i);
        }
        out.writeInt(this.contentType);
        this.videoStruct.writeToParcel(out, i);
    }
}

~~~

### additional: sg/bigo/likee/moment/post/z.java
~~~java
package sg.bigo.likee.moment.post;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.yy.iheima.startup.MainActivity;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.moment.model.PostListModel;
import sg.bigo.likee.moment.post.z;
import sg.bigo.likee.moment.struct.PostInfoStruct;
import sg.bigo.likee.moment.views.PostCardView;
import sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource;
import sg.bigo.live.community.mediashare.detail.utils.VideoDetailBean;
import sg.bigo.live.community.mediashare.personalpage.UserVideosActivity;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.user.UserProfileActivity;
import video.like.C2433R;
import video.like.c8m;
import video.like.eei;
import video.like.fzq;
import video.like.gy8;
import video.like.hy8;
import video.like.jmc;
import video.like.lt8;
import video.like.pkp;
import video.like.pt8;
import video.like.qt8;
import video.like.sph;
import video.like.uye;
import video.like.vi1;

/* loaded from: classes10.dex */
public final class z extends jmc<PostInfoStruct, C0819z> {
    private final int u;
    private final int v;
    private final int w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private final pt8<PostInfoStruct, Integer, Long, Integer, View, Unit> f7203x;

    @NotNull
    private final PostListModel y;

    /* renamed from: sg.bigo.likee.moment.post.z$z, reason: collision with other inner class name */
    public static final class C0819z extends RecyclerView.d0 {

        @NotNull
        private final PostCardView z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0819z(@NotNull PostCardView cardView) {
            super(cardView);
            Intrinsics.checkNotNullParameter(cardView, "cardView");
            this.z = cardView;
        }

        public final void M(@NotNull PostInfoStruct data) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.z.W0(data);
        }

        @NotNull
        public final PostCardView N() {
            return this.z;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public z(@NotNull PostListModel postListModel, @NotNull pt8<? super PostInfoStruct, ? super Integer, ? super Long, ? super Integer, ? super View, Unit> gotoPreviewAction, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(postListModel, "postListModel");
        Intrinsics.checkNotNullParameter(gotoPreviewAction, "gotoPreviewAction");
        this.y = postListModel;
        this.f7203x = gotoPreviewAction;
        this.w = i;
        this.v = i2;
        this.u = i3;
    }

    public static final void d(z zVar, PostInfoStruct postInfo, int i, long j, int i2, View view, vi1 reportBuilder) {
        zVar.getClass();
        if (view == null) {
            return;
        }
        if (postInfo.isVideoContent()) {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Intrinsics.checkNotNullParameter(postInfo, "postInfo");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(reportBuilder, "reportBuilder");
            VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
            videoSimpleItem.post_id = postInfo.getMomentId();
            videoSimpleItem.video_url = postInfo.getVideoStruct().getVideoUrl();
            videoSimpleItem.postType = 0;
            reportBuilder.a(28);
            VideoDetailBean.z zVar2 = new VideoDetailBean.z();
            zVar2.E(VideoDetailBean.SourceType.SINGLE);
            zVar2.a(24);
            zVar2.G(12);
            zVar2.p(postInfo.getMomentId());
            zVar2.q(videoSimpleItem);
            zVar2.s(videoSimpleItem.postType);
            zVar2.F(postInfo.getVideoStruct().getVideoUrl());
            zVar2.T = false;
            VideoDetailBean z = zVar2.z();
            Intrinsics.checkNotNull(z);
            fzq.z(context, view, z);
            return;
        }
        if (!postInfo.isLiveContent()) {
            zVar.f7203x.invoke(postInfo, Integer.valueOf(i), Long.valueOf(j), Integer.valueOf(i2), view);
            return;
        }
        PostInfoStruct.LiveStruct liveStrut = postInfo.getLiveStrut();
        if (liveStrut != null) {
            reportBuilder.a(32);
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            Uid.y yVar = Uid.Companion;
            long posterUid = postInfo.getPosterUid();
            yVar.getClass();
            int uintValue = Uid.y.y(posterUid).uintValue();
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(liveStrut, "liveStrut");
            Bundle bundle = new Bundle();
            bundle.putInt("moment_source", i2);
            bundle.putInt("moment_page_tab", zVar.v);
            if (liveStrut.getRoomType() == 4) {
                sg.bigo.live.model.live.theme.x.y(context2, uintValue, liveStrut.getRoomId(), bundle, 603979776, 81);
            } else {
                uye.m(context2, uintValue, liveStrut.getRoomId(), "", 0, 81, bundle);
            }
        }
    }

    public static final void f(z zVar, Context context, long j, Object obj, View view) {
        zVar.getClass();
        if (!(obj instanceof VideoDetailDataSource.DetailData)) {
            boolean z = obj instanceof PostInfoStruct;
            return;
        }
        PostListModel postListModel = zVar.y;
        int i = ((postListModel instanceof sg.bigo.likee.moment.model.y) && ((context instanceof UserProfileActivity) || (context instanceof MainActivity))) ? sg.bigo.live.storage.x.w() == postListModel.gk() ? 1 : 2 : context instanceof UserVideosActivity ? 5 : 0;
        VideoDetailDataSource.DetailData info = (VideoDetailDataSource.DetailData) obj;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(context, "context");
        VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
        videoSimpleItem.post_id = info.postId;
        videoSimpleItem.video_url = info.videoUrl;
        videoSimpleItem.postType = info.postType;
        videoSimpleItem.cover_url = info.resizedCoverUrl;
        videoSimpleItem.video_width = info.coverWidth;
        videoSimpleItem.video_height = info.coverHeight;
        videoSimpleItem.checkStatus = info.check_status;
        VideoDetailBean.z zVar2 = new VideoDetailBean.z();
        zVar2.E(VideoDetailBean.SourceType.SINGLE);
        zVar2.a(79);
        zVar2.p(info.postId);
        zVar2.q(videoSimpleItem);
        zVar2.s(videoSimpleItem.postType);
        zVar2.M = i;
        zVar2.L = j;
        VideoDetailBean z2 = zVar2.z();
        Intrinsics.checkNotNull(z2);
        fzq.z(context, view, z2);
    }

    @Override // video.like.jmc
    public final C0819z v(Context context, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(parent, "parent");
        PostCardView postCardView = new PostCardView(context);
        postCardView.setConsumeSource(this.w);
        postCardView.setFromWitchFragment(this.v);
        PostListModel postListModel = this.y;
        if ((postListModel instanceof sg.bigo.likee.moment.model.y) && ((context instanceof UserProfileActivity) || (context instanceof MainActivity))) {
            postCardView.setProfileOwnerUid(postListModel.gk());
        }
        return new C0819z(postCardView);
    }

    @Override // video.like.jmc
    public final void w(C0819z c0819z, PostInfoStruct postInfoStruct, List payloads) {
        C0819z holder = c0819z;
        PostInfoStruct item = postInfoStruct;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (payloads.isEmpty()) {
            super.w(holder, item, payloads);
        }
    }

    @Override // video.like.jmc
    public final void x(C0819z c0819z, PostInfoStruct postInfoStruct) {
        final C0819z holder = c0819z;
        PostInfoStruct item = postInfoStruct;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        holder.N().setCardProcessListener(new Function1<PostCardView.y, Unit>() { // from class: sg.bigo.likee.moment.post.PostHolderDelegate$onBindViewHolder$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PostCardView.y yVar) {
                invoke2(yVar);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull PostCardView.y setCardProcessListener) {
                Intrinsics.checkNotNullParameter(setCardProcessListener, "$this$setCardProcessListener");
                final Context context = z.C0819z.this.N().getContext();
                final z zVar = this;
                setCardProcessListener.w(new Function0<Unit>() { // from class: sg.bigo.likee.moment.post.PostHolderDelegate$onBindViewHolder$1.1
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.z;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        PostListModel postListModel;
                        postListModel = z.this.y;
                        postListModel.Wj(true);
                    }
                });
                final z zVar2 = this;
                setCardProcessListener.a(new qt8<PostInfoStruct, Integer, Long, Integer, View, vi1, Unit>() { // from class: sg.bigo.likee.moment.post.PostHolderDelegate$onBindViewHolder$1.2
                    {
                        super(6);
                    }

                    @Override // video.like.qt8
                    public /* bridge */ /* synthetic */ Unit invoke(PostInfoStruct postInfoStruct2, Integer num, Long l, Integer num2, View view, vi1 vi1Var) {
                        invoke(postInfoStruct2, num.intValue(), l.longValue(), num2.intValue(), view, vi1Var);
                        return Unit.z;
                    }

                    public final void invoke(@NotNull PostInfoStruct postInfo, int i, long j, int i2, @Nullable View view, @NotNull vi1 reportBuilder) {
                        Intrinsics.checkNotNullParameter(postInfo, "postInfo");
                        Intrinsics.checkNotNullParameter(reportBuilder, "reportBuilder");
                        z.d(z.this, postInfo, i, j, i2, view, reportBuilder);
                    }
                });
                setCardProcessListener.v(new Function2<PostInfoStruct, vi1, Unit>() { // from class: sg.bigo.likee.moment.post.PostHolderDelegate$onBindViewHolder$1.3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(2);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    /* renamed from: invoke */
                    public /* bridge */ /* synthetic */ Unit mo0invoke(PostInfoStruct postInfoStruct2, vi1 vi1Var) {
                        invoke2(postInfoStruct2, vi1Var);
                        return Unit.z;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(@Nullable PostInfoStruct postInfoStruct2, @NotNull vi1 reportBuilder) {
                        String str;
                        Intrinsics.checkNotNullParameter(reportBuilder, "reportBuilder");
                        Context context2 = context;
                        if (postInfoStruct2 == null || (str = postInfoStruct2.getContent()) == null) {
                            str = "";
                        }
                        eei.z(context2, null, str);
                        String d = c8m.d(C2433R.string.fcw);
                        Intrinsics.checkNotNullExpressionValue(d, "getString(this)");
                        pkp.w(d, 0);
                    }
                });
                final z zVar3 = this;
                setCardProcessListener.u(new lt8<Long, Object, View, Unit>() { // from class: sg.bigo.likee.moment.post.PostHolderDelegate$onBindViewHolder$1.4
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(3);
                    }

                    @Override // video.like.lt8
                    public /* bridge */ /* synthetic */ Unit invoke(Long l, Object obj, View view) {
                        invoke(l.longValue(), obj, view);
                        return Unit.z;
                    }

                    public final void invoke(long j, @NotNull Object info, @Nullable View view) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        z zVar4 = z.this;
                        Context context2 = context;
                        Intrinsics.checkNotNullExpressionValue(context2, "$context");
                        z.f(zVar4, context2, j, info, view);
                    }
                });
            }
        });
        holder.M(item);
        PostListModel postListModel = this.y;
        if (postListModel.ak()) {
            gy8 z = hy8.z(sph.v(), this.u, 1, System.currentTimeMillis());
            hy8.a(z, this.w, this.v);
            z.report();
            postListModel.rk();
        }
    }
}

~~~

### additional: sg/bigo/likee/vlog/produce/network/ResourceNetWorker.java
~~~java
package sg.bigo.likee.vlog.produce.network;

import android.os.Build;
import com.facebook.appevents.l;
import com.google.protobuf.GeneratedMessageLite;
import com.yy.iheima.mock.ProtocolTool;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yysdk.mobile.vpsdk.utils.GpuUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.collections.CollectionsKt;
import kotlin.collections.r;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.u;
import kotlinx.coroutines.a;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.kt.common.LinkdHelperKt;
import sg.bigo.kt.common.ProtocalBufferSeqIdDetectorKt;
import sg.bigo.live.storage.x;
import sg.bigo.live.vlog.api.data.Data;
import sg.bigo.live.vlog.api.data.EOVolcEffectInfo;
import sg.bigo.live.vlog.api.data.ResResourceItem;
import sg.bigo.live.vlog.api.data.ResResourceRequirement;
import sg.bigo.live.vlog.api.data.ResourceItemResponseData;
import sg.bigo.live.vlog.api.data.ResponseData;
import sg.bigo.live.vlog.api.effectone.model.EOResLevel;
import sg.bigo.protox.api.PBRequestCallback;
import video.like.ae1;
import video.like.ak9;
import video.like.ca5;
import video.like.dc0;
import video.like.dsm;
import video.like.fmm;
import video.like.fvj;
import video.like.g8e;
import video.like.gn0;
import video.like.hia;
import video.like.hrp;
import video.like.j01;
import video.like.m7b;
import video.like.ot7;
import video.like.q66;
import video.like.qcp;
import video.like.qtd;
import video.like.s1l;
import video.like.t23;
import video.like.vbs;
import video.like.wb2;
import video.like.xb2;
import video.like.yh4;
import video.like.zj9;
import welog.effect.BatchGetVolcEffectConfig$BatchGetVolcEffectConfigRequest;
import welog.effect.BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse;
import welog.effect.BatchGetVolcEffectConfig$VolcEffectInfo;
import welog.effect.FetchVolcEffectConfig$FetchVolcEffectConfigRequest;
import welog.effect.FetchVolcEffectConfig$FetchVolcEffectConfigResponse;
import welog.effect.FetchVolcEffectConfig$ResourceItem;
import welog.effect.FetchVolcEffectConfig$ResourceRequirement;

@SourceDebugExtension({"SMAP\nResourceNetWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ResourceNetWorker.kt\nsg/bigo/likee/vlog/produce/network/ResourceNetWorker\n+ 2 ProtoSourceExt.kt\nsg/bigo/kt/common/ProtoSourceExtKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 StringExt.kt\nsg/bigo/live/util/StringExtKt\n*L\n1#1,343:1\n217#2,7:344\n237#2,2:351\n260#2,3:353\n217#2,7:374\n237#2,2:381\n260#2,3:383\n1855#3:356\n1855#3:357\n1855#3,2:358\n1856#3:360\n1856#3:361\n1549#3:362\n1620#3,3:363\n1549#3:366\n1620#3,3:367\n1549#3:386\n1620#3,3:387\n25#4,4:370\n*S KotlinDebug\n*F\n+ 1 ResourceNetWorker.kt\nsg/bigo/likee/vlog/produce/network/ResourceNetWorker\n*L\n188#1:344,7\n188#1:351,2\n188#1:353,3\n319#1:374,7\n319#1:381,2\n319#1:383,3\n214#1:356\n215#1:357\n216#1:358,2\n215#1:360\n214#1:361\n232#1:362\n232#1:363,3\n256#1:366\n256#1:367,3\n329#1:386\n329#1:387,3\n290#1:370,4\n*E\n"})
/* loaded from: classes8.dex */
public final class ResourceNetWorker implements m7b {

    public static final class y implements ae1 {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ String f7233x;
        final /* synthetic */ Object y;
        final /* synthetic */ g8e z;

        y(g8e g8eVar, Object obj, String str) {
            this.z = g8eVar;
            this.y = obj;
            this.f7233x = str;
        }

        @Override // video.like.ae1
        public final void onFailed(int i) {
            StringBuilder z = t23.z(i, "addDownloadTask onFail(", "): ");
            z.append(this.f7233x);
            hrp.x("ResourceNetWorker", z.toString());
            this.z.z(i, this.y);
        }

        @Override // video.like.ae1
        public final void onNotifyFileSize(long j) {
        }

        @Override // video.like.ae1
        public final void onProcess(int i) {
            this.z.onProgress(this.y, i);
        }

        @Override // video.like.ae1
        public final void onStart(boolean z) {
        }

        @Override // video.like.ae1
        public final void onSuccess(@Nullable File file) {
            qcp.z("downloadDetectionFile onSuccess file:", file != null ? file.getAbsolutePath() : null, "ResourceNetWorker");
            this.z.onSuccess(this.y);
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(2:3|(14:5|6|(1:(1:(6:10|11|12|13|14|(4:16|(3:22|(1:24)|25)|26|27)(1:29))(2:33|34))(1:35))(2:62|(1:64)(1:65))|36|(1:61)|42|(1:44)(1:60)|45|46|47|(1:49)(1:57)|50|(1:52)|(1:55)(4:56|13|14|(0)(0))))|66|6|(0)(0)|36|(1:38)|61|42|(0)(0)|45|46|47|(0)(0)|50|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01a6, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01a7, code lost:
    
        r3 = r8;
        r5 = r11;
        r2 = r13;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0195 A[Catch: YYServiceUnboundException -> 0x01a6, TryCatch #1 {YYServiceUnboundException -> 0x01a6, blocks: (B:47:0x016e, B:49:0x0195, B:50:0x01c0, B:52:0x01c6, B:57:0x01ab), top: B:46:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01c6 A[Catch: YYServiceUnboundException -> 0x01a6, TRY_LEAVE, TryCatch #1 {YYServiceUnboundException -> 0x01a6, blocks: (B:47:0x016e, B:49:0x0195, B:50:0x01c0, B:52:0x01c6, B:57:0x01ab), top: B:46:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x01cd A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01ab A[Catch: YYServiceUnboundException -> 0x01a6, TryCatch #1 {YYServiceUnboundException -> 0x01a6, blocks: (B:47:0x016e, B:49:0x0195, B:50:0x01c0, B:52:0x01c6, B:57:0x01ab), top: B:46:0x016e }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(int i, boolean z2, long j, int i2, int i3, int i4, Map map, ContinuationImpl continuationImpl) {
        ResourceNetWorker$getServerResourceConfig$1 frame;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i5;
        Map map2;
        boolean z3;
        long j2;
        int i6;
        int i7;
        ResourceNetWorker resourceNetWorker;
        int i8;
        int i9;
        hia w;
        String gpuParameters;
        long j3;
        int i10;
        ResourceNetWorker resourceNetWorker2;
        EOResLevel j4;
        wb2 zVar;
        FetchVolcEffectConfig$FetchVolcEffectConfigResponse fetchVolcEffectConfig$FetchVolcEffectConfigResponse;
        if (continuationImpl instanceof ResourceNetWorker$getServerResourceConfig$1) {
            frame = (ResourceNetWorker$getServerResourceConfig$1) continuationImpl;
            int i11 = frame.label;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                frame.label = i11 - Integer.MIN_VALUE;
                obj = frame.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i5 = frame.label;
                if (i5 != 0) {
                    u.y(obj);
                    frame.L$0 = this;
                    map2 = map;
                    frame.L$1 = map2;
                    frame.I$0 = i;
                    z3 = z2;
                    frame.Z$0 = z3;
                    j2 = j;
                    frame.J$0 = j2;
                    i6 = i2;
                    frame.I$1 = i6;
                    frame.I$2 = i3;
                    i7 = i4;
                    frame.I$3 = i7;
                    frame.label = 1;
                    if (LinkdHelperKt.y(frame) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    resourceNetWorker = this;
                    i8 = i3;
                    i9 = i;
                } else {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        j3 = frame.J$0;
                        i10 = frame.I$0;
                        resourceNetWorker2 = (ResourceNetWorker) frame.L$0;
                        try {
                            u.y(obj);
                            zVar = (wb2) obj;
                        } catch (YYServiceUnboundException e) {
                            e = e;
                            zVar = new wb2.z(e);
                            fetchVolcEffectConfig$FetchVolcEffectConfigResponse = (FetchVolcEffectConfig$FetchVolcEffectConfigResponse) xb2.z(zVar);
                            if (fetchVolcEffectConfig$FetchVolcEffectConfigResponse != null) {
                            }
                        }
                        fetchVolcEffectConfig$FetchVolcEffectConfigResponse = (FetchVolcEffectConfig$FetchVolcEffectConfigResponse) xb2.z(zVar);
                        if (fetchVolcEffectConfig$FetchVolcEffectConfigResponse != null) {
                            return null;
                        }
                        int resCode = fetchVolcEffectConfig$FetchVolcEffectConfigResponse.getResCode();
                        List<FetchVolcEffectConfig$ResourceItem> resourceItemList = fetchVolcEffectConfig$FetchVolcEffectConfigResponse.getResourceItemList();
                        Intrinsics.checkNotNullExpressionValue(resourceItemList, "getResourceItemList(...)");
                        resourceNetWorker2.getClass();
                        Data data = new Data(c(resourceItemList));
                        Map<String, String> otherValuesMap = fetchVolcEffectConfig$FetchVolcEffectConfigResponse.getOtherValuesMap();
                        Intrinsics.checkNotNullExpressionValue(otherValuesMap, "getOtherValuesMap(...)");
                        ResponseData responseData = new ResponseData(resCode, data, otherValuesMap);
                        hia w2 = dc0.w();
                        if (w2 != null && j3 == w2.h() && responseData.getResCode() == 0) {
                            hia w3 = dc0.w();
                            File file = new File(w3 != null ? w3.f() : null, j01.z(i10, ".txt"));
                            byte[] bytes = ak9.x(responseData).getBytes(Charsets.UTF_8);
                            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                            ot7.f(file, bytes);
                        }
                        return responseData;
                    }
                    int i12 = frame.I$3;
                    i8 = frame.I$2;
                    int i13 = frame.I$1;
                    j2 = frame.J$0;
                    boolean z4 = frame.Z$0;
                    i9 = frame.I$0;
                    Map map3 = (Map) frame.L$1;
                    resourceNetWorker = (ResourceNetWorker) frame.L$0;
                    u.y(obj);
                    map2 = map3;
                    i7 = i12;
                    i6 = i13;
                    z3 = z4;
                }
                LinkedHashMap n = r.n(map2);
                w = dc0.w();
                if (w != null || (j4 = w.j()) == null || (r4 = new Integer(j4.getValue()).toString()) == null) {
                    String str = "1";
                }
                n.put("phone_type", str);
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                n.put("phone_model", MODEL);
                String x2 = ca5.x();
                Intrinsics.checkNotNullExpressionValue(x2, "getCPUModel(...)");
                n.put("cpu_model", x2);
                gpuParameters = GpuUtil.getGpuParameters(gn0.w());
                if (gpuParameters != null) {
                    gpuParameters = "";
                } else {
                    Intrinsics.checkNotNull(gpuParameters);
                }
                n.put("gpu_model", gpuParameters);
                n.put("cpu_cores", String.valueOf(ca5.v()));
                n.put("cpu_max_freq", String.valueOf(ca5.y()));
                n.put("ram", String.valueOf(ca5.u()));
                Map l = r.l(n);
                FetchVolcEffectConfig$FetchVolcEffectConfigRequest.z newBuilder = FetchVolcEffectConfig$FetchVolcEffectConfigRequest.newBuilder();
                newBuilder.j(s1l.v().u());
                newBuilder.k(x.z().longValue());
                newBuilder.w(i9);
                newBuilder.i();
                newBuilder.x(fvj.a());
                newBuilder.v(Utils.o(gn0.w(), false));
                newBuilder.a(Utils.k(gn0.w()));
                newBuilder.c(z3);
                newBuilder.u(j2);
                newBuilder.d(i6);
                newBuilder.b(i8);
                newBuilder.y(i7);
                newBuilder.z(l);
                final FetchVolcEffectConfig$FetchVolcEffectConfigRequest build = newBuilder.build();
                final String str2 = "welog.effect/EffectServer/FetchVolcEffectConfig";
                Intrinsics.checkNotNullExpressionValue(s1l.v(), "getInstance(...)");
                Intrinsics.checkNotNull(build);
                frame.L$0 = resourceNetWorker;
                frame.L$1 = "welog.effect/EffectServer/FetchVolcEffectConfig";
                frame.L$2 = build;
                frame.I$0 = i9;
                frame.J$0 = j2;
                frame.label = 2;
                final fmm fmmVar = new fmm(kotlin.coroutines.intrinsics.z.x(frame));
                if (vbs.L() == null) {
                    ProtocolTool.z.getClass();
                    ProtocalBufferSeqIdDetectorKt.y(build);
                    new Function0<Boolean>() { // from class: sg.bigo.likee.vlog.produce.network.ResourceNetWorker$getServerResourceConfig$$inlined$ensureSendProtoBufCoroutine$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            qtd L = vbs.L();
                            final String str3 = str2;
                            GeneratedMessageLite generatedMessageLite = build;
                            final Continuation continuation = fmmVar;
                            return Boolean.valueOf(L.t(str3, generatedMessageLite, new PBRequestCallback<FetchVolcEffectConfig$FetchVolcEffectConfigResponse>() { // from class: sg.bigo.likee.vlog.produce.network.ResourceNetWorker$getServerResourceConfig$$inlined$ensureSendProtoBufCoroutine$1.1
                                @Override // sg.bigo.protox.api.PBRequestCallback
                                public void onError(int i14) {
                                    Continuation continuation2 = continuation;
                                    Result.z zVar2 = Result.Companion;
                                    continuation2.resumeWith(Result.m558constructorimpl(new wb2.z(new Exception(yh4.x(i14, "error code ")))));
                                }

                                @Override // sg.bigo.protox.api.PBRequestCallback
                                public void onResponse(FetchVolcEffectConfig$FetchVolcEffectConfigResponse fetchVolcEffectConfig$FetchVolcEffectConfigResponse2) {
                                    ProtocolTool.z.getClass();
                                    Continuation continuation2 = continuation;
                                    Result.z zVar2 = Result.Companion;
                                    l.v(fetchVolcEffectConfig$FetchVolcEffectConfigResponse2, continuation2);
                                }
                            }));
                        }
                    }.invoke();
                } else {
                    Result.z zVar2 = Result.Companion;
                    fmmVar.resumeWith(Result.m558constructorimpl(new wb2.z(new Exception("protobuf client not ready yet!!!"))));
                }
                obj = fmmVar.z();
                if (obj == coroutineSingletons) {
                    Intrinsics.checkNotNullParameter(frame, "frame");
                }
                if (obj != coroutineSingletons) {
                    return coroutineSingletons;
                }
                j3 = j2;
                i10 = i9;
                resourceNetWorker2 = resourceNetWorker;
                zVar = (wb2) obj;
                fetchVolcEffectConfig$FetchVolcEffectConfigResponse = (FetchVolcEffectConfig$FetchVolcEffectConfigResponse) xb2.z(zVar);
                if (fetchVolcEffectConfig$FetchVolcEffectConfigResponse != null) {
                }
            }
        }
        frame = new ResourceNetWorker$getServerResourceConfig$1(this, continuationImpl);
        obj = frame.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i5 = frame.label;
        if (i5 != 0) {
        }
        LinkedHashMap n2 = r.n(map2);
        w = dc0.w();
        if (w != null) {
        }
        String str3 = "1";
        n2.put("phone_type", str3);
        String MODEL2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL2, "MODEL");
        n2.put("phone_model", MODEL2);
        String x22 = ca5.x();
        Intrinsics.checkNotNullExpressionValue(x22, "getCPUModel(...)");
        n2.put("cpu_model", x22);
        gpuParameters = GpuUtil.getGpuParameters(gn0.w());
        if (gpuParameters != null) {
        }
        n2.put("gpu_model", gpuParameters);
        n2.put("cpu_cores", String.valueOf(ca5.v()));
        n2.put("cpu_max_freq", String.valueOf(ca5.y()));
        n2.put("ram", String.valueOf(ca5.u()));
        Map l2 = r.l(n2);
        FetchVolcEffectConfig$FetchVolcEffectConfigRequest.z newBuilder2 = FetchVolcEffectConfig$FetchVolcEffectConfigRequest.newBuilder();
        newBuilder2.j(s1l.v().u());
        newBuilder2.k(x.z().longValue());
        newBuilder2.w(i9);
        newBuilder2.i();
        newBuilder2.x(fvj.a());
        newBuilder2.v(Utils.o(gn0.w(), false));
        newBuilder2.a(Utils.k(gn0.w()));
        newBuilder2.c(z3);
        newBuilder2.u(j2);
        newBuilder2.d(i6);
        newBuilder2.b(i8);
        newBuilder2.y(i7);
        newBuilder2.z(l2);
        final GeneratedMessageLite build2 = newBuilder2.build();
        final String str22 = "welog.effect/EffectServer/FetchVolcEffectConfig";
        Intrinsics.checkNotNullExpressionValue(s1l.v(), "getInstance(...)");
        Intrinsics.checkNotNull(build2);
        frame.L$0 = resourceNetWorker;
        frame.L$1 = "welog.effect/EffectServer/FetchVolcEffectConfig";
        frame.L$2 = build2;
        frame.I$0 = i9;
        frame.J$0 = j2;
        frame.label = 2;
        final Continuation fmmVar2 = new fmm(kotlin.coroutines.intrinsics.z.x(frame));
        if (vbs.L() == null) {
        }
        obj = fmmVar2.z();
        if (obj == coroutineSingletons) {
        }
        if (obj != coroutineSingletons) {
        }
    }

    private static ArrayList c(List list) {
        List list2 = list;
        int i = 10;
        ArrayList arrayList = new ArrayList(CollectionsKt.l(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            FetchVolcEffectConfig$ResourceItem fetchVolcEffectConfig$ResourceItem = (FetchVolcEffectConfig$ResourceItem) it.next();
            long volcEffectId = fetchVolcEffectConfig$ResourceItem.getVolcEffectId();
            String title = fetchVolcEffectConfig$ResourceItem.getTitle();
            Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
            String tips = fetchVolcEffectConfig$ResourceItem.getTips();
            String subTitle = fetchVolcEffectConfig$ResourceItem.getSubTitle();
            Intrinsics.checkNotNullExpressionValue(subTitle, "getSubTitle(...)");
            String iconUrl = fetchVolcEffectConfig$ResourceItem.getIconUrl();
            String builtInIcon = fetchVolcEffectConfig$ResourceItem.getBuiltInIcon();
            String videoUrl = fetchVolcEffectConfig$ResourceItem.getVideoUrl();
            String builtInVideo = fetchVolcEffectConfig$ResourceItem.getBuiltInVideo();
            String md5 = fetchVolcEffectConfig$ResourceItem.getMd5();
            String relativePath = fetchVolcEffectConfig$ResourceItem.getRelativePath();
            int online = fetchVolcEffectConfig$ResourceItem.getOnline();
            int defaultOn = fetchVolcEffectConfig$ResourceItem.getDefaultOn();
            List<FetchVolcEffectConfig$ResourceItem> subItemsList = fetchVolcEffectConfig$ResourceItem.getSubItemsList();
            Intrinsics.checkNotNullExpressionValue(subItemsList, "getSubItemsList(...)");
            ArrayList c = c(subItemsList);
            Map<String, String> paramMap = fetchVolcEffectConfig$ResourceItem.getParamMap();
            Map<String, String> extraMap = fetchVolcEffectConfig$ResourceItem.getExtraMap();
            List<FetchVolcEffectConfig$ResourceRequirement> requirementsList = fetchVolcEffectConfig$ResourceItem.getRequirementsList();
            Intrinsics.checkNotNullExpressionValue(requirementsList, "getRequirementsList(...)");
            List<FetchVolcEffectConfig$ResourceRequirement> list3 = requirementsList;
            Iterator it2 = it;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.l(list3, i));
            Iterator it3 = list3.iterator();
            while (it3.hasNext()) {
                FetchVolcEffectConfig$ResourceRequirement fetchVolcEffectConfig$ResourceRequirement = (FetchVolcEffectConfig$ResourceRequirement) it3.next();
                Iterator it4 = it3;
                String resourceId = fetchVolcEffectConfig$ResourceRequirement.getResourceId();
                ArrayList arrayList3 = arrayList;
                Intrinsics.checkNotNullExpressionValue(resourceId, "getResourceId(...)");
                String md52 = fetchVolcEffectConfig$ResourceRequirement.getMd5();
                String str = builtInVideo;
                Intrinsics.checkNotNullExpressionValue(md52, "getMd5(...)");
                String type = fetchVolcEffectConfig$ResourceRequirement.getType();
                String str2 = videoUrl;
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                String relativePath2 = fetchVolcEffectConfig$ResourceRequirement.getRelativePath();
                Intrinsics.checkNotNullExpressionValue(relativePath2, "getRelativePath(...)");
                String resourceUrl = fetchVolcEffectConfig$ResourceRequirement.getResourceUrl();
                Intrinsics.checkNotNullExpressionValue(resourceUrl, "getResourceUrl(...)");
                arrayList2.add(new ResResourceRequirement(resourceId, md52, type, relativePath2, resourceUrl));
                it3 = it4;
                arrayList = arrayList3;
                builtInVideo = str;
                videoUrl = str2;
                builtInIcon = builtInIcon;
            }
            arrayList = arrayList;
            arrayList.add(new ResResourceItem(null, volcEffectId, title, tips, subTitle, iconUrl, builtInIcon, videoUrl, builtInVideo, md5, relativePath, online, defaultOn, c, paramMap, extraMap, arrayList2, fetchVolcEffectConfig$ResourceItem.getResourceUrl(), 1, null));
            it = it2;
            i = 10;
        }
        return arrayList;
    }

    private static void v(ResponseData responseData, List list) {
        LinkedHashMap linkedHashMap;
        String str;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ResResourceItem resResourceItem = (ResResourceItem) it.next();
                Iterator<T> it2 = responseData.getData().getTabs().iterator();
                while (it2.hasNext()) {
                    List<ResResourceItem> subItems = ((ResResourceItem) it2.next()).getSubItems();
                    if (subItems != null) {
                        for (ResResourceItem resResourceItem2 : subItems) {
                            if (resResourceItem.getVolcEffectId() == resResourceItem2.getVolcEffectId()) {
                                hrp.u("ResourceNetWorker", "before item params:" + resResourceItem2.getParams());
                                Map<String, String> params = resResourceItem2.getParams();
                                if (params != null) {
                                    linkedHashMap = r.n(params);
                                    Map<String, String> params2 = resResourceItem.getParams();
                                    if (params2 != null && (str = params2.get("localIntensity")) != null) {
                                        linkedHashMap.put("localIntensity", str);
                                    }
                                } else {
                                    linkedHashMap = null;
                                }
                                resResourceItem2.setParams(linkedHashMap);
                                hrp.u("ResourceNetWorker", "after item params:" + resResourceItem2.getParams());
                            }
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0026  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(int i, boolean z2, long j, int i2, int i3, int i4, @NotNull Map map, @Nullable List list, @NotNull ContinuationImpl continuationImpl) {
        ResourceNetWorker$getServerResourceConfigAndCopy$1 resourceNetWorker$getServerResourceConfigAndCopy$1;
        int i5;
        List list2;
        ResourceNetWorker resourceNetWorker;
        ResponseData responseData;
        if (continuationImpl instanceof ResourceNetWorker$getServerResourceConfigAndCopy$1) {
            resourceNetWorker$getServerResourceConfigAndCopy$1 = (ResourceNetWorker$getServerResourceConfigAndCopy$1) continuationImpl;
            int i6 = resourceNetWorker$getServerResourceConfigAndCopy$1.label;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                resourceNetWorker$getServerResourceConfigAndCopy$1.label = i6 - Integer.MIN_VALUE;
                ResourceNetWorker$getServerResourceConfigAndCopy$1 resourceNetWorker$getServerResourceConfigAndCopy$12 = resourceNetWorker$getServerResourceConfigAndCopy$1;
                Object obj = resourceNetWorker$getServerResourceConfigAndCopy$12.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i5 = resourceNetWorker$getServerResourceConfigAndCopy$12.label;
                if (i5 != 0) {
                    u.y(obj);
                    resourceNetWorker$getServerResourceConfigAndCopy$12.L$0 = this;
                    list2 = list;
                    resourceNetWorker$getServerResourceConfigAndCopy$12.L$1 = list2;
                    resourceNetWorker$getServerResourceConfigAndCopy$12.label = 1;
                    obj = a(i, z2, j, i2, i3, i4, map, resourceNetWorker$getServerResourceConfigAndCopy$12);
                    if (obj == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    resourceNetWorker = this;
                } else {
                    if (i5 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List list3 = (List) resourceNetWorker$getServerResourceConfigAndCopy$12.L$1;
                    resourceNetWorker = (ResourceNetWorker) resourceNetWorker$getServerResourceConfigAndCopy$12.L$0;
                    u.y(obj);
                    list2 = list3;
                }
                responseData = (ResponseData) obj;
                if (responseData != null) {
                    resourceNetWorker.getClass();
                    v(responseData, list2);
                }
                return obj;
            }
        }
        resourceNetWorker$getServerResourceConfigAndCopy$1 = new ResourceNetWorker$getServerResourceConfigAndCopy$1(this, continuationImpl);
        ResourceNetWorker$getServerResourceConfigAndCopy$1 resourceNetWorker$getServerResourceConfigAndCopy$122 = resourceNetWorker$getServerResourceConfigAndCopy$1;
        Object obj2 = resourceNetWorker$getServerResourceConfigAndCopy$122.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i5 = resourceNetWorker$getServerResourceConfigAndCopy$122.label;
        if (i5 != 0) {
        }
        responseData = (ResponseData) obj2;
        if (responseData != null) {
        }
        return obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:0|1|(2:3|(14:5|6|(1:(1:(6:10|11|12|13|14|(5:16|(2:19|17)|20|21|22)(1:24))(2:28|29))(1:30))(2:61|(1:63)(1:64))|31|(1:60)|37|(1:39)(1:59)|40|41|42|(1:44)(1:57)|45|(2:50|51)|(1:48)(4:49|13|14|(0)(0))))|65|6|(0)(0)|31|(1:33)|60|37|(0)(0)|40|41|42|(0)(0)|45|(0)|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x016c, code lost:
    
        r12 = e;
     */
    /* JADX WARN: Removed duplicated region for block: B:16:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0210 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x015b A[Catch: YYServiceUnboundException -> 0x016c, TryCatch #2 {YYServiceUnboundException -> 0x016c, blocks: (B:42:0x0138, B:44:0x015b, B:45:0x0184, B:57:0x016f), top: B:41:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0196 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x018a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x016f A[Catch: YYServiceUnboundException -> 0x016c, TryCatch #2 {YYServiceUnboundException -> 0x016c, blocks: (B:42:0x0138, B:44:0x015b, B:45:0x0184, B:57:0x016f), top: B:41:0x0138 }] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(@NotNull List<Long> list, int i, @NotNull Map<String, String> map, @NotNull Continuation<? super ResourceItemResponseData> continuation) {
        ResourceNetWorker$getResourceItemConfig$1 frame;
        Object obj;
        CoroutineSingletons coroutineSingletons;
        int i2;
        ResourceNetWorker resourceNetWorker;
        hia w;
        String gpuParameters;
        ResourceNetWorker resourceNetWorker2;
        EOResLevel j;
        wb2 zVar;
        BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse;
        if (continuation instanceof ResourceNetWorker$getResourceItemConfig$1) {
            frame = (ResourceNetWorker$getResourceItemConfig$1) continuation;
            int i3 = frame.label;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                frame.label = i3 - Integer.MIN_VALUE;
                obj = frame.result;
                coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = frame.label;
                if (i2 != 0) {
                    u.y(obj);
                    frame.L$0 = this;
                    frame.L$1 = list;
                    frame.L$2 = map;
                    frame.I$0 = i;
                    frame.label = 1;
                    if (LinkdHelperKt.y(frame) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    resourceNetWorker = this;
                } else {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        resourceNetWorker2 = (ResourceNetWorker) frame.L$0;
                        try {
                            u.y(obj);
                            zVar = (wb2) obj;
                        } catch (YYServiceUnboundException e) {
                            e = e;
                            zVar = new wb2.z(e);
                            batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse = (BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse) xb2.z(zVar);
                            if (batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse != null) {
                            }
                        }
                        batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse = (BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse) xb2.z(zVar);
                        if (batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse != null) {
                            return null;
                        }
                        int resCode = batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse.getResCode();
                        List<BatchGetVolcEffectConfig$VolcEffectInfo> volcEffectInfosList = batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse.getVolcEffectInfosList();
                        Intrinsics.checkNotNullExpressionValue(volcEffectInfosList, "getVolcEffectInfosList(...)");
                        List<BatchGetVolcEffectConfig$VolcEffectInfo> list2 = volcEffectInfosList;
                        ArrayList arrayList = new ArrayList(CollectionsKt.l(list2, 10));
                        for (BatchGetVolcEffectConfig$VolcEffectInfo batchGetVolcEffectConfig$VolcEffectInfo : list2) {
                            Intrinsics.checkNotNull(batchGetVolcEffectConfig$VolcEffectInfo);
                            resourceNetWorker2.getClass();
                            arrayList.add(new EOVolcEffectInfo(batchGetVolcEffectConfig$VolcEffectInfo.getVolcEffectId(), (ResResourceItem) CollectionsKt.C(c(CollectionsKt.S(batchGetVolcEffectConfig$VolcEffectInfo.getResourceItem()))), batchGetVolcEffectConfig$VolcEffectInfo.getGroupId(), batchGetVolcEffectConfig$VolcEffectInfo.getTypeValue()));
                        }
                        List<Long> removeEffectIdsList = batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse.getRemoveEffectIdsList();
                        Intrinsics.checkNotNullExpressionValue(removeEffectIdsList, "getRemoveEffectIdsList(...)");
                        return new ResourceItemResponseData(resCode, arrayList, removeEffectIdsList);
                    }
                    i = frame.I$0;
                    map = (Map) frame.L$2;
                    list = (List) frame.L$1;
                    resourceNetWorker = (ResourceNetWorker) frame.L$0;
                    u.y(obj);
                }
                LinkedHashMap n = r.n(map);
                w = dc0.w();
                if (w != null || (j = w.j()) == null || (r14 = new Integer(j.getValue()).toString()) == null) {
                    String str = "1";
                }
                n.put("phone_type", str);
                String MODEL = Build.MODEL;
                Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
                n.put("phone_model", MODEL);
                String x2 = ca5.x();
                Intrinsics.checkNotNullExpressionValue(x2, "getCPUModel(...)");
                n.put("cpu_model", x2);
                gpuParameters = GpuUtil.getGpuParameters(gn0.w());
                if (gpuParameters != null) {
                    gpuParameters = "";
                } else {
                    Intrinsics.checkNotNull(gpuParameters);
                }
                n.put("gpu_model", gpuParameters);
                n.put("cpu_cores", String.valueOf(ca5.v()));
                n.put("cpu_max_freq", String.valueOf(ca5.y()));
                n.put("ram", String.valueOf(ca5.u()));
                Map l = r.l(n);
                BatchGetVolcEffectConfig$BatchGetVolcEffectConfigRequest.z newBuilder = BatchGetVolcEffectConfig$BatchGetVolcEffectConfigRequest.newBuilder();
                newBuilder.b(s1l.v().u());
                newBuilder.d(x.z().longValue());
                newBuilder.a();
                newBuilder.w(fvj.a());
                newBuilder.v(Utils.o(gn0.w(), false));
                newBuilder.u(Utils.k(gn0.w()));
                newBuilder.z(list);
                newBuilder.x(i);
                newBuilder.y(l);
                final BatchGetVolcEffectConfig$BatchGetVolcEffectConfigRequest build = newBuilder.build();
                final String str2 = "welog.effect/EffectServer/BatchGetVolcEffectConfig";
                Intrinsics.checkNotNullExpressionValue(s1l.v(), "getInstance(...)");
                Intrinsics.checkNotNull(build);
                frame.L$0 = resourceNetWorker;
                frame.L$1 = "welog.effect/EffectServer/BatchGetVolcEffectConfig";
                frame.L$2 = build;
                frame.label = 2;
                final fmm fmmVar = new fmm(kotlin.coroutines.intrinsics.z.x(frame));
                if (vbs.L() == null) {
                    ProtocolTool.z.getClass();
                    ProtocalBufferSeqIdDetectorKt.y(build);
                    new Function0<Boolean>() { // from class: sg.bigo.likee.vlog.produce.network.ResourceNetWorker$getResourceItemConfig$$inlined$ensureSendProtoBufCoroutine$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        /* JADX WARN: Can't rename method to resolve collision */
                        @Override // kotlin.jvm.functions.Function0
                        @NotNull
                        public final Boolean invoke() {
                            qtd L = vbs.L();
                            final String str3 = str2;
                            GeneratedMessageLite generatedMessageLite = build;
                            final Continuation continuation2 = fmmVar;
                            return Boolean.valueOf(L.t(str3, generatedMessageLite, new PBRequestCallback<BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse>() { // from class: sg.bigo.likee.vlog.produce.network.ResourceNetWorker$getResourceItemConfig$$inlined$ensureSendProtoBufCoroutine$1.1
                                @Override // sg.bigo.protox.api.PBRequestCallback
                                public void onError(int i4) {
                                    Continuation continuation3 = continuation2;
                                    Result.z zVar2 = Result.Companion;
                                    continuation3.resumeWith(Result.m558constructorimpl(new wb2.z(new Exception(yh4.x(i4, "error code ")))));
                                }

                                @Override // sg.bigo.protox.api.PBRequestCallback
                                public void onResponse(BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse2) {
                                    ProtocolTool.z.getClass();
                                    Continuation continuation3 = continuation2;
                                    Result.z zVar2 = Result.Companion;
                                    l.v(batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse2, continuation3);
                                }
                            }));
                        }
                    }.invoke();
                } else {
                    Result.z zVar2 = Result.Companion;
                    fmmVar.resumeWith(Result.m558constructorimpl(new wb2.z(new Exception("protobuf client not ready yet!!!"))));
                }
                obj = fmmVar.z();
                if (obj == coroutineSingletons) {
                    try {
                        Intrinsics.checkNotNullParameter(frame, "frame");
                    } catch (YYServiceUnboundException e2) {
                        e = e2;
                        resourceNetWorker2 = resourceNetWorker;
                        zVar = new wb2.z(e);
                        batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse = (BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse) xb2.z(zVar);
                        if (batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse != null) {
                        }
                    }
                }
                if (obj != coroutineSingletons) {
                    return coroutineSingletons;
                }
                resourceNetWorker2 = resourceNetWorker;
                zVar = (wb2) obj;
                batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse = (BatchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse) xb2.z(zVar);
                if (batchGetVolcEffectConfig$BatchGetVolcEffectConfigResponse != null) {
                }
            }
        }
        frame = new ResourceNetWorker$getResourceItemConfig$1(this, continuation);
        obj = frame.result;
        coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = frame.label;
        if (i2 != 0) {
        }
        LinkedHashMap n2 = r.n(map);
        w = dc0.w();
        if (w != null) {
        }
        String str3 = "1";
        n2.put("phone_type", str3);
        String MODEL2 = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL2, "MODEL");
        n2.put("phone_model", MODEL2);
        String x22 = ca5.x();
        Intrinsics.checkNotNullExpressionValue(x22, "getCPUModel(...)");
        n2.put("cpu_model", x22);
        gpuParameters = GpuUtil.getGpuParameters(gn0.w());
        if (gpuParameters != null) {
        }
        n2.put("gpu_model", gpuParameters);
        n2.put("cpu_cores", String.valueOf(ca5.v()));
        n2.put("cpu_max_freq", String.valueOf(ca5.y()));
        n2.put("ram", String.valueOf(ca5.u()));
        Map l2 = r.l(n2);
        BatchGetVolcEffectConfig$BatchGetVolcEffectConfigRequest.z newBuilder2 = BatchGetVolcEffectConfig$BatchGetVolcEffectConfigRequest.newBuilder();
        newBuilder2.b(s1l.v().u());
        newBuilder2.d(x.z().longValue());
        newBuilder2.a();
        newBuilder2.w(fvj.a());
        newBuilder2.v(Utils.o(gn0.w(), false));
        newBuilder2.u(Utils.k(gn0.w()));
        newBuilder2.z(list);
        newBuilder2.x(i);
        newBuilder2.y(l2);
        final GeneratedMessageLite build2 = newBuilder2.build();
        final String str22 = "welog.effect/EffectServer/BatchGetVolcEffectConfig";
        Intrinsics.checkNotNullExpressionValue(s1l.v(), "getInstance(...)");
        Intrinsics.checkNotNull(build2);
        frame.L$0 = resourceNetWorker;
        frame.L$1 = "welog.effect/EffectServer/BatchGetVolcEffectConfig";
        frame.L$2 = build2;
        frame.label = 2;
        final Continuation fmmVar2 = new fmm(kotlin.coroutines.intrinsics.z.x(frame));
        if (vbs.L() == null) {
        }
        obj = fmmVar2.z();
        if (obj == coroutineSingletons) {
        }
        if (obj != coroutineSingletons) {
        }
    }

    @Override // video.like.m7b
    public final void x(@NotNull String url, @NotNull String savePath, @NotNull Object data, @Nullable g8e g8eVar) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(savePath, "savePath");
        Intrinsics.checkNotNullParameter(data, "data");
        q66.x(url, savePath, 55, false, new y(g8eVar, data, url));
    }

    @Override // video.like.m7b
    @Nullable
    public final Object y(int i, boolean z2, long j, int i2, int i3, int i4, @NotNull Map map, @Nullable List list, @NotNull ContinuationImpl continuationImpl) {
        hia w = dc0.w();
        File file = new File(w != null ? w.f() : null, j01.z(i, ".txt"));
        hia w2 = dc0.w();
        if (w2 == null || j != w2.h() || !file.exists()) {
            return b(i, z2, j, i2, i3, i4, map, list, continuationImpl);
        }
        try {
            Object fromJson = zj9.z().fromJson(ot7.a(file), (Class<Object>) ResponseData.class);
            ResponseData responseData = (ResponseData) fromJson;
            if (responseData != null) {
                try {
                    Intrinsics.checkNotNull(responseData);
                    v(responseData, list);
                } catch (Throwable th) {
                    th = th;
                    hrp.w("ResourceNetWorker", "getResourceConfig exception!", th);
                    Object b = b(i, z2, j, i2, i3, i4, map, list, continuationImpl);
                    return b == CoroutineSingletons.COROUTINE_SUSPENDED ? b : (ResponseData) b;
                }
            }
            a.x(dsm.z(), null, null, new ResourceNetWorker$getResourceConfig$2$1(this, i, z2, j, i2, i3, i4, map, null), 3);
            return (ResponseData) fromJson;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // video.like.m7b
    @Nullable
    public final Object z(int i, boolean z2, long j, int i2, int i3, int i4, @NotNull Map<String, String> map, @Nullable List<ResResourceItem> list, @NotNull Continuation<? super ResponseData> continuation) {
        return b(i, z2, j, i2, i3, i4, map, list, (ContinuationImpl) continuation);
    }
}

~~~

### additional: sg/bigo/mediasdk/autoHardEncode/HardEncodeAdaptDetection$startDetectionProcess$1.java
~~~java
package sg.bigo.mediasdk.autoHardEncode;

import android.os.SystemClock;
import com.yy.iheima.h;
import com.yy.sdk.call.MediaSdkManager;
import com.yysdk.mobile.hwAdapter.HWAdapterWrapper;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.ew3;
import video.like.gn4;
import video.like.hrp;
import video.like.ll2;
import video.like.lxi;
import video.like.mgn;
import video.like.n8o;
import video.like.ot7;
import video.like.q9q;
import video.like.qcp;
import video.like.sr4;
import video.like.xp9;

@gn4(c = "sg.bigo.mediasdk.autoHardEncode.HardEncodeAdaptDetection$startDetectionProcess$1", f = "HardEncodeAdaptDetection.kt", l = {287, 312, 337, 348}, m = "invokeSuspend")
@Metadata
/* loaded from: classes6.dex */
final class HardEncodeAdaptDetection$startDetectionProcess$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ HardEncodeAdaptDetection this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    HardEncodeAdaptDetection$startDetectionProcess$1(HardEncodeAdaptDetection hardEncodeAdaptDetection, Continuation<? super HardEncodeAdaptDetection$startDetectionProcess$1> continuation) {
        super(2, continuation);
        this.this$0 = hardEncodeAdaptDetection;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HardEncodeAdaptDetection$startDetectionProcess$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    @Nullable
    /* renamed from: invoke, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public final Object mo0invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return ((HardEncodeAdaptDetection$startDetectionProcess$1) create(ew3Var, continuation)).invokeSuspend(Unit.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0261  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x02ee  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        String x2;
        Object E;
        String str;
        Object w;
        String str2;
        String str3;
        int i;
        String str4;
        String str5;
        String str6;
        long elapsedRealtime;
        String str7;
        Object k;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        long j;
        String str14;
        int i2;
        int i3;
        Object m2;
        String str15;
        String str16;
        String str17;
        String str18;
        int i4;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i5 = this.label;
        if (i5 == 0) {
            u.y(obj);
            if (!this.this$0.H()) {
                return Unit.z;
            }
            if (!MediaSdkManager.K1()) {
                hrp.u("HardEncodeAdaptDetection", "cancel Detection Process because media sdk so is not loaded");
                return Unit.z;
            }
            xp9 xp9Var = new xp9(HWAdapterWrapper.getInstance().checkIfNeededHWAdaption());
            if (!xp9Var.y()) {
                hrp.u("HardEncodeAdaptDetection", "hwAdaptionInfo from sdk is null");
                this.this$0.z = true;
                return Unit.z;
            }
            this.this$0.y = xp9Var.z();
            z = this.this$0.y;
            if (!z) {
                hrp.u("HardEncodeAdaptDetection", "can not detection from sdk");
                this.this$0.z = true;
                return Unit.z;
            }
            x2 = xp9Var.x();
            String[] l = HardEncodeAdaptDetection.l(this.this$0, (String) mgn.z("pref_hard_encode_adapter", x2, "", 3));
            String obj2 = l != null ? l.toString() : null;
            if (obj2 == null) {
                obj2 = "";
            }
            hrp.u("HardEncodeAdaptDetection", "adaptorValueFromLocal:".concat(obj2));
            if (l != null) {
                this.this$0.z = true;
                this.this$0.c = l[1];
                String str19 = l[0];
                str = this.this$0.c;
                q9q.z(ll2.y("had detection for this device from local sp, colorFormat:", str19, " hWQuality:", str, ", bitrateDiffRatio:"), l[2], "HardEncodeAdaptDetection");
                return Unit.z;
            }
            HardEncodeAdaptDetection hardEncodeAdaptDetection = this.this$0;
            this.L$0 = x2;
            this.label = 1;
            E = hardEncodeAdaptDetection.E(x2, this);
            if (E == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i5 == 1) {
            x2 = (String) this.L$0;
            u.y(obj);
            E = obj;
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    if (i5 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    long j2 = this.J$0;
                    str18 = (String) this.L$3;
                    str15 = (String) this.L$2;
                    str16 = (String) this.L$1;
                    str17 = (String) this.L$0;
                    u.y(obj);
                    j = j2;
                    m2 = obj;
                    if (((Boolean) m2).booleanValue()) {
                        hrp.u("HardEncodeAdaptDetection", "checkQualityAvaliable fail,  send server fail");
                        HardEncodeAdaptDetection hardEncodeAdaptDetection2 = this.this$0;
                        i4 = hardEncodeAdaptDetection2.f;
                        hardEncodeAdaptDetection2.f = i4 + 1;
                        n8o.y(446);
                    } else {
                        this.this$0.z = true;
                        mgn.w("pref_hard_encode_adapter", str17, str16 + "_" + str18 + "_" + str15, 3);
                        n8o.x(446, (int) ((SystemClock.elapsedRealtime() - j) / ((long) 10)));
                    }
                    return Unit.z;
                }
                long j3 = this.J$0;
                str8 = (String) this.L$0;
                u.y(obj);
                elapsedRealtime = j3;
                k = obj;
                String[] strArr = (String[]) k;
                str12 = strArr[0];
                j = elapsedRealtime;
                str11 = strArr[2];
                str13 = strArr[1];
                str14 = str8;
                if (!HardEncodeAdaptDetection.y(this.this$0, str13)) {
                    qcp.z("checkQualityAvaliable fail, qualityFromSDK:", str13, "HardEncodeAdaptDetection");
                    HardEncodeAdaptDetection hardEncodeAdaptDetection3 = this.this$0;
                    i3 = hardEncodeAdaptDetection3.f;
                    hardEncodeAdaptDetection3.f = i3 + 1;
                    n8o.y(446);
                    return Unit.z;
                }
                this.this$0.c = str13;
                File file = new File(HardEncodeAdaptDetection.x(this.this$0));
                if (file.exists()) {
                    ot7.w(file);
                }
                HardEncodeAdaptDetection hardEncodeAdaptDetection4 = this.this$0;
                this.L$0 = str14;
                this.L$1 = str12;
                this.L$2 = str11;
                this.L$3 = str13;
                this.J$0 = j;
                this.label = 4;
                String str20 = str14;
                String str21 = str13;
                m2 = HardEncodeAdaptDetection.m(hardEncodeAdaptDetection4, str14, str12, str13, str11, this);
                if (m2 == coroutineSingletons) {
                    return coroutineSingletons;
                }
                str15 = str11;
                str16 = str12;
                str17 = str20;
                str18 = str21;
                if (((Boolean) m2).booleanValue()) {
                }
                return Unit.z;
            }
            x2 = (String) this.L$0;
            u.y(obj);
            w = obj;
            str3 = (String) w;
            if (str3 != null || str3.length() == 0) {
                hrp.u("HardEncodeAdaptDetection", "videoFilePath isNullOrEmpty");
                HardEncodeAdaptDetection hardEncodeAdaptDetection5 = this.this$0;
                i = hardEncodeAdaptDetection5.f;
                hardEncodeAdaptDetection5.f = i + 1;
                return Unit.z;
            }
            str4 = this.this$0.c;
            str5 = HardEncodeAdaptDetection.l;
            hrp.u("HardEncodeAdaptDetection", "pushStreamPathToHWAdapter cur hWQuality:" + str4 + ", adapterSettingValueToSdk:" + str5);
            str6 = HardEncodeAdaptDetection.l;
            if (str6.length() == 0) {
                hrp.u("HardEncodeAdaptDetection", "adapterSettingConfigToSdk is empty");
                HardEncodeAdaptDetection hardEncodeAdaptDetection6 = this.this$0;
                i2 = hardEncodeAdaptDetection6.f;
                hardEncodeAdaptDetection6.f = i2 + 1;
                return Unit.z;
            }
            if (!this.this$0.H()) {
                hrp.u("HardEncodeAdaptDetection", "download video , before pushStreamPathToSdk, is not support ");
                return Unit.z;
            }
            elapsedRealtime = SystemClock.elapsedRealtime();
            str7 = this.this$0.c;
            if (str7 != null && str7.length() != 0) {
                HardEncodeAdaptDetection hardEncodeAdaptDetection7 = this.this$0;
                str9 = hardEncodeAdaptDetection7.c;
                if (HardEncodeAdaptDetection.y(hardEncodeAdaptDetection7, str9)) {
                    str10 = this.this$0.c;
                    str11 = "";
                    str12 = str11;
                    str13 = str10;
                    j = elapsedRealtime;
                    str14 = x2;
                    if (!HardEncodeAdaptDetection.y(this.this$0, str13)) {
                    }
                }
            }
            HardEncodeAdaptDetection hardEncodeAdaptDetection8 = this.this$0;
            this.L$0 = x2;
            this.J$0 = elapsedRealtime;
            this.label = 3;
            k = HardEncodeAdaptDetection.k(hardEncodeAdaptDetection8, str3, this);
            if (k == coroutineSingletons) {
                return coroutineSingletons;
            }
            str8 = x2;
            String[] strArr2 = (String[]) k;
            str12 = strArr2[0];
            j = elapsedRealtime;
            str11 = strArr2[2];
            str13 = strArr2[1];
            str14 = str8;
            if (!HardEncodeAdaptDetection.y(this.this$0, str13)) {
            }
        }
        lxi lxiVar = (lxi) E;
        if (lxiVar == null) {
            return Unit.z;
        }
        String x3 = lxiVar.x();
        if (x3 == null || x3.length() == 0) {
            String u = lxiVar.u();
            if (u == null || u.length() == 0) {
                String u2 = lxiVar.u();
                hrp.u("HardEncodeAdaptDetection", "videoUrl is null :".concat(u2 != null ? u2 : ""));
                this.this$0.z = true;
                return Unit.z;
            }
            HardEncodeAdaptDetection hardEncodeAdaptDetection9 = this.this$0;
            String u3 = lxiVar.u();
            this.L$0 = x2;
            this.label = 2;
            w = HardEncodeAdaptDetection.w(hardEncodeAdaptDetection9, u3, this);
            if (w == coroutineSingletons) {
                return coroutineSingletons;
            }
            str3 = (String) w;
            if (str3 != null) {
            }
            hrp.u("HardEncodeAdaptDetection", "videoFilePath isNullOrEmpty");
            HardEncodeAdaptDetection hardEncodeAdaptDetection52 = this.this$0;
            i = hardEncodeAdaptDetection52.f;
            hardEncodeAdaptDetection52.f = i + 1;
            return Unit.z;
        }
        this.this$0.z = true;
        String[] l2 = HardEncodeAdaptDetection.l(this.this$0, lxiVar.x());
        if (l2 == null) {
            hrp.u("HardEncodeAdaptDetection", "adaptorValue is error");
            h.c(new IllegalStateException(sr4.w("adaptorValue error, ", lxiVar.x())), false, null);
            return Unit.z;
        }
        this.this$0.c = l2[1];
        mgn.w("pref_hard_encode_adapter", x2, l2[0] + "_" + l2[1] + "_" + l2[2], 3);
        String str22 = l2[0];
        str2 = this.this$0.c;
        q9q.z(ll2.y("had detection for this device from server, colorFormat:", str22, " hWQuality:", str2, ", bitrateDiffRatio:"), l2[2], "HardEncodeAdaptDetection");
        return Unit.z;
    }
}

~~~

### additional: sg/bigo/videodetail/page/VideoFlowFragment.java
~~~java
package sg.bigo.videodetail.page;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LiveData;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.startup.MainActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.arch.mvvm.PublishData;
import sg.bigo.live.bigostat.info.shortvideo.BigoVideoDetail;
import sg.bigo.live.community.mediashare.detail.DetailPageVideoSizeUtils;
import sg.bigo.live.community.mediashare.detail.flowtab.cache.VideoFlowCache;
import sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource;
import sg.bigo.live.community.mediashare.detail.viewmodel.n;
import sg.bigo.live.community.mediashare.puller.m0;
import sg.bigo.live.community.mediashare.puller.s0;
import sg.bigo.live.home.base.BaseHomeTabFragment;
import sg.bigo.live.home.tab.EMainTab;
import sg.bigo.live.home.tab.MainBizKt;
import sg.bigo.live.home.vm.y;
import sg.bigo.live.main.vm.a;
import sg.bigo.live.main.vm.z;
import sg.bigo.search_api.stat.RecommendMultiTargetTag;
import sg.bigo.videodetail.page.VideoFlowFragment;
import video.like.C2433R;
import video.like.ama;
import video.like.bwa;
import video.like.bxd;
import video.like.bz9;
import video.like.eaa;
import video.like.f80;
import video.like.fyf;
import video.like.g1i;
import video.like.gh8;
import video.like.gn0;
import video.like.h3b;
import video.like.hrp;
import video.like.j8i;
import video.like.kcn;
import video.like.kfb;
import video.like.kqd;
import video.like.mfb;
import video.like.moa;
import video.like.ot8;
import video.like.oxf;
import video.like.p0g;
import video.like.qdp;
import video.like.qlr;
import video.like.sfa;
import video.like.sj8;
import video.like.td2;
import video.like.wpr;
import video.like.y0d;
import video.like.y2r;
import video.like.y8b;
import video.like.yek;
import video.like.zl5;
import video.like.zud;

@Metadata
@SourceDebugExtension({"SMAP\nVideoFlowFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 VideoFlowFragment.kt\nsg/bigo/videodetail/page/VideoFlowFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 DisplayUtils.kt\nsg/bigo/kt/common/DisplayUtilsKt\n*L\n1#1,377:1\n1#2:378\n58#3:379\n*S KotlinDebug\n*F\n+ 1 VideoFlowFragment.kt\nsg/bigo/videodetail/page/VideoFlowFragment\n*L\n177#1:379\n*E\n"})
/* loaded from: classes23.dex */
public final class VideoFlowFragment extends BaseHomeTabFragment<sj8> implements bz9, CompatBaseActivity.d, kfb {

    @NotNull
    public static final z Companion = new z(null);

    @NotNull
    private static final String TAG = "VideoFlowFragment";

    @Nullable
    private moa<eaa> iHelp;
    private boolean isInMainTab;

    @NotNull
    private final kqd mainViewModel$delegate = kotlin.x.y(new Function0<p0g>() { // from class: sg.bigo.videodetail.page.VideoFlowFragment$mainViewModel$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @Nullable
        public final p0g invoke() {
            FragmentActivity activity = VideoFlowFragment.this.getActivity();
            if (activity != null) {
                return a.z.z(activity);
            }
            return null;
        }
    });

    @Nullable
    private Bundle savedInstanceStated;

    @Nullable
    private VideoFlowTabPage videoPage;

    @Nullable
    private mfb viewModel;

    static final class y implements g1i, FunctionAdapter {
        private final /* synthetic */ Function1 z;

        y(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.z = function;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof g1i) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.z, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final ot8<?> getFunctionDelegate() {
            return this.z;
        }

        public final int hashCode() {
            return this.z.hashCode();
        }

        @Override // video.like.g1i
        public final /* synthetic */ void onChanged(Object obj) {
            this.z.invoke(obj);
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        public static VideoFlowFragment z(boolean z, boolean z2) {
            ArrayList arrayList;
            Intent intent;
            Intent intent2;
            List<td2> y = VideoFlowCache.y();
            boolean z3 = !(y == null || y.isEmpty());
            VideoDetailDataSource p = VideoDetailDataSource.p(11);
            if (y != null) {
                arrayList = new ArrayList(CollectionsKt.l(y, 10));
                for (td2 td2Var : y) {
                    VideoDetailDataSource.DetailData detailData = new VideoDetailDataSource.DetailData();
                    detailData.postId = td2Var.w();
                    detailData.videoUrl = td2Var.b();
                    detailData.dispatchId = td2Var.y();
                    detailData.labelIds = td2Var.x();
                    detailData.isFromCache = true;
                    Integer v = td2Var.v();
                    detailData.postType = v != null ? v.intValue() : 0;
                    detailData.mDebugRecall = td2Var.a();
                    detailData.mDebugRank = td2Var.u();
                    detailData.communityLabelEntry = td2Var.z();
                    arrayList.add(detailData);
                }
            } else {
                arrayList = null;
            }
            p.t(arrayList);
            Activity v2 = gn0.v();
            int intExtra = (v2 == null || (intent2 = v2.getIntent()) == null) ? -1 : intent2.getIntExtra("extra_push_msg_type", -1);
            Activity v3 = gn0.v();
            y2r initData = new y2r(32, 0, 11, 11, false, z3, intExtra, (v3 == null || (intent = v3.getIntent()) == null) ? 0L : intent.getLongExtra("extra_push_seq_id", 0L), z, z2, 18, null);
            Intrinsics.checkNotNullParameter(initData, "initData");
            VideoFlowFragment videoFlowFragment = new VideoFlowFragment();
            videoFlowFragment.setArguments(initData.z());
            return videoFlowFragment;
        }
    }

    @NotNull
    public static final VideoFlowFragment createInstance(@NotNull y2r initData) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(initData, "initData");
        VideoFlowFragment videoFlowFragment = new VideoFlowFragment();
        videoFlowFragment.setArguments(initData.z());
        return videoFlowFragment;
    }

    @NotNull
    public static final VideoFlowFragment createPopularTabFragment(boolean z2, boolean z3) {
        Companion.getClass();
        return z.z(z2, z3);
    }

    private final sg.bigo.live.main.vm.a getMainViewModel() {
        return (sg.bigo.live.main.vm.a) this.mainViewModel$delegate.getValue();
    }

    private final void initVideoViewModel() {
        if (this.isInMainTab) {
            return;
        }
        PublishData<kcn> E7 = n.z.z(this).E7();
        bxd viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        E7.w(viewLifecycleOwner, new Function1<kcn, Unit>() { // from class: sg.bigo.videodetail.page.VideoFlowFragment$initVideoViewModel$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(kcn kcnVar) {
                invoke2(kcnVar);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull kcn it) {
                mfb mfbVar;
                mfb mfbVar2;
                LiveData<Boolean> P2;
                Intrinsics.checkNotNullParameter(it, "it");
                mfbVar = VideoFlowFragment.this.viewModel;
                if ((mfbVar == null || (P2 = mfbVar.P2()) == null) ? false : Intrinsics.areEqual(P2.getValue(), Boolean.TRUE)) {
                    hrp.u("VideoFlowFragment", "reset dialogShow when video slide");
                    mfbVar2 = VideoFlowFragment.this.viewModel;
                    if (mfbVar2 != null) {
                        mfbVar2.e9(new y.x(false));
                    }
                }
            }
        });
    }

    private final void initView() {
        qlr.y(getMBinding().w(), null, C2433R.id.top_cover);
        Bundle arguments = getArguments();
        boolean z2 = arguments != null ? arguments.getBoolean("key_is_in_main_tab") : false;
        this.isInMainTab = z2;
        if (!z2) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                fyf.z.z(activity).e9(new z.y(TAG, C2433R.color.axw));
                return;
            }
            return;
        }
        View x2 = qlr.y(getMBinding().w(), null, C2433R.id.vs_main_tab_top_bar).x();
        if (x2 != null) {
            wpr w = wpr.w(x2);
            Intrinsics.checkNotNullExpressionValue(w, "bind(...)");
            w.w.setOnClickListener(new View.OnClickListener() { // from class: video.like.v2r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoFlowFragment.initView$lambda$6$lambda$4(VideoFlowFragment.this, view);
                }
            });
            w.f20574x.setOnClickListener(new View.OnClickListener() { // from class: video.like.w2r
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    VideoFlowFragment.initView$lambda$6$lambda$5(VideoFlowFragment.this, view);
                }
            });
            if (DetailPageVideoSizeUtils.y() != 3) {
                ConstraintLayout constraintLayout = w.y;
                constraintLayout.setPadding(constraintLayout.getPaddingStart(), zl5.f(requireActivity()) + zl5.x(6), constraintLayout.getPaddingEnd(), 0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6$lambda$4(VideoFlowFragment this$0, View view) {
        VideoDetailDataSource.DetailData f;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        FragmentActivity activity = this$0.getActivity();
        if (activity != null) {
            sg.bigo.live.bigostat.info.stat.u w = sg.bigo.live.bigostat.info.stat.u.w();
            VideoFlowTabPage videoPage = this$0.getVideoPage();
            sg.bigo.live.bigostat.info.stat.w u = w.u(yek.y((videoPage == null || (f = videoPage.f()) == null) ? false : f.isAtlas()));
            RecommendMultiTargetTag recommendMultiTargetTag = (u == null || u.X0 != 1) ? null : new RecommendMultiTargetTag(Long.valueOf(u.J), u.t4, 1);
            y8b v = f80.v();
            if (v != null) {
                v.a(activity, 4, false, recommendMultiTargetTag);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$6$lambda$5(VideoFlowFragment this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        y0d.D(this$0.getActivity(), 1, BigoVideoDetail.SHARE_CHANNEL_INS_MSG, null, null);
    }

    private final void initViewModel() {
        LiveData<EMainTab> Vj;
        sg.bigo.live.main.vm.a mainViewModel = getMainViewModel();
        if (mainViewModel == null || (Vj = mainViewModel.Vj()) == null) {
            return;
        }
        Vj.observe(getViewLifecycleOwner(), new y(new Function1<EMainTab, Unit>() { // from class: sg.bigo.videodetail.page.VideoFlowFragment$initViewModel$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EMainTab eMainTab) {
                invoke2(eMainTab);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(EMainTab eMainTab) {
                if (eMainTab == EMainTab.FOR_U) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("refreshReason", 2);
                    VideoFlowFragment.this.gotoTopRefresh(bundle);
                }
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(VideoFlowFragment this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getActivity() == null || this$0.getLifecycle().y().compareTo(Lifecycle.State.RESUMED) < 0) {
            sg.bigo.live.bigostat.info.stat.y.u.x("page not resume immediately");
        }
    }

    @Override // video.like.kfb
    public /* bridge */ /* synthetic */ FragmentActivity context() {
        return context();
    }

    @Override // com.yy.iheima.CompatBaseActivity.d
    public boolean dispatchTouchEvent(@Nullable MotionEvent motionEvent) {
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            return videoFlowTabPage.e(motionEvent);
        }
        return false;
    }

    @Override // sg.bigo.core.base.BaseFragment, video.like.moa
    @Nullable
    public ama getComponent() {
        sfa componentHelp = getComponentHelp();
        if (componentHelp != null) {
            return componentHelp.z();
        }
        return null;
    }

    @Override // sg.bigo.core.base.BaseFragment, video.like.moa
    @Nullable
    public sfa getComponentHelp() {
        moa<eaa> moaVar = this.iHelp;
        if (moaVar != null) {
            return moaVar.getComponentHelp();
        }
        return null;
    }

    public int getFirstShowIndex() {
        return 0;
    }

    @Override // sg.bigo.core.base.BaseFragment, video.like.moa
    @Nullable
    public h3b getPostComponentBus() {
        sfa componentHelp = getComponentHelp();
        if (componentHelp != null) {
            return componentHelp.x();
        }
        return null;
    }

    @Override // video.like.kfb
    @Nullable
    public VideoFlowTabPage getVideoPage() {
        return this.videoPage;
    }

    @Override // video.like.bz9
    public void gotoTop() {
        s0 f = s0.f(11);
        m0 m0Var = f instanceof m0 ? (m0) f : null;
        if (m0Var != null) {
            m0Var.L0();
        }
        oxf.b(54);
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            videoFlowTabPage.d();
        }
    }

    @Override // video.like.bz9
    public void gotoTopRefresh(@Nullable Bundle bundle) {
        m0 m0Var;
        int i = bundle != null ? bundle.getInt("refreshReason") : 0;
        if (i == 3) {
            s0 f = s0.f(11);
            m0Var = f instanceof m0 ? (m0) f : null;
            if (m0Var != null) {
                m0Var.K0();
            }
            oxf.b(56);
        } else {
            s0 f2 = s0.f(11);
            m0Var = f2 instanceof m0 ? (m0) f2 : null;
            if (m0Var != null) {
                m0Var.M0();
            }
            oxf.b(55);
        }
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null && videoFlowTabPage.g()) {
            hrp.u(TAG, "gotoTopRefresh: page is notifying");
            return;
        }
        hrp.u(TAG, "gotoTopRefresh: " + i);
        VideoFlowTabPage videoFlowTabPage2 = this.videoPage;
        if (videoFlowTabPage2 != null) {
            videoFlowTabPage2.d();
        }
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment
    public void initData() {
        VideoFlowTabPage videoFlowTabPage = new VideoFlowTabPage();
        getLifecycle().z(videoFlowTabPage);
        this.videoPage = videoFlowTabPage;
        videoFlowTabPage.v(this, this.savedInstanceStated);
        initVideoViewModel();
        initViewModel();
    }

    @Override // video.like.bz9
    public boolean isAtTop() {
        return true;
    }

    @Override // video.like.bz9
    public boolean isScrolling() {
        return false;
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super.onActivityResult(i, i2, intent);
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            videoFlowTabPage.onActivityResult(i, i2, intent);
        }
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment
    public boolean onBackPressed() {
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null && videoFlowTabPage.i()) {
            return true;
        }
        VideoFlowTabPage videoFlowTabPage2 = this.videoPage;
        return videoFlowTabPage2 != null && videoFlowTabPage2.l(4, new KeyEvent(0, 4));
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            videoFlowTabPage.j(newConfig);
        }
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment, com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        this.savedInstanceStated = bundle;
        FragmentActivity activity = getActivity();
        this.viewModel = activity != null ? a.z.z(activity) : null;
        qdp.v(new Runnable() { // from class: video.like.x2r
            @Override // java.lang.Runnable
            public final void run() {
                VideoFlowFragment.onCreate$lambda$1(VideoFlowFragment.this);
            }
        }, 3000L);
        if (this.isInMainTab) {
            return;
        }
        int i = zud.w;
        bwa z2 = MainBizKt.z();
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.yy.iheima.startup.MainActivity");
        zud.w(z2.y((MainActivity) activity2));
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment, com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        FragmentActivity activity;
        super.onDestroyView();
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            videoFlowTabPage.k();
        }
        if (this.isInMainTab || (activity = getActivity()) == null) {
            return;
        }
        fyf.z.z(activity).e9(new z.y(TAG, C2433R.color.lh));
    }

    @Override // com.yy.iheima.CompatBaseFragment, video.like.nfa
    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage == null || !videoFlowTabPage.l(i, keyEvent)) {
            return super.onKeyDown(i, keyEvent);
        }
        return true;
    }

    @Override // video.like.kfb
    public void onPageSelected() {
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            Intrinsics.checkNotNull(videoFlowTabPage);
            videoFlowTabPage.m();
        }
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment, com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        if (getActivity() instanceof CompatBaseActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
            ((CompatBaseActivity) activity).Fi(this);
        }
        zud.v();
        FragmentActivity activity2 = getActivity();
        View findViewById = activity2 != null ? activity2.findViewById(C2433R.id.v_expand_touch_area) : null;
        if (findViewById == null) {
            return;
        }
        findViewById.setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPictureInPictureModeChanged(boolean z2) {
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            videoFlowTabPage.n(z2);
        }
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment, com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (getActivity() instanceof CompatBaseActivity) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
            ((CompatBaseActivity) activity).Hh(this);
        }
        if (n.z.z(this).l() > 0) {
            int i = sg.bigo.live.bigostat.info.stat.u.u;
            sg.bigo.live.bigostat.info.stat.w.J6 = (byte) 15;
        } else {
            int i2 = sg.bigo.live.bigostat.info.stat.u.u;
            sg.bigo.live.bigostat.info.stat.w.J6 = (byte) 11;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        VideoFlowTabPage videoFlowTabPage = this.videoPage;
        if (videoFlowTabPage != null) {
            videoFlowTabPage.o(outState);
        }
    }

    @Override // com.yy.iheima.CompatBaseActivity.d
    public void onTouchEvent(@Nullable MotionEvent motionEvent) {
    }

    @Override // video.like.kfb
    public void onUserLeaveHint() {
        VideoFlowTabPage videoFlowTabPage;
        FragmentActivity activity = getActivity();
        if (activity == null || (videoFlowTabPage = this.videoPage) == null) {
            return;
        }
        videoFlowTabPage.p(activity);
    }

    @Override // sg.bigo.live.home.base.BaseHomeTabFragment
    @NotNull
    public sj8 onViewBinding(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        sj8 inflate = sj8.inflate(inflater);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        sg.bigo.live.monitor.z.x().v().getClass();
        sg.bigo.live.monitor.u.y();
        FragmentActivity activity = getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? (CompatBaseActivity) activity : null;
        if (compatBaseActivity != null) {
            this.iHelp = new gh8(this, compatBaseActivity);
        }
    }

    @Override // video.like.bz9
    public void setupToolbar(@Nullable j8i j8iVar) {
    }
}

~~~

### additional: sg/bigo/like/produce/api/videogif/VideoGifBean.java
~~~java
package sg.bigo.like.produce.api.videogif;

import android.os.Parcel;
import android.os.Parcelable;

/* loaded from: classes8.dex */
public class VideoGifBean implements Parcelable {
    public static final Parcelable.Creator<VideoGifBean> CREATOR = new z();
    public long postId;
    public long postUid;
    public String videoPath;
    public String videoUrl;

    final class z implements Parcelable.Creator<VideoGifBean> {
        @Override // android.os.Parcelable.Creator
        public final VideoGifBean createFromParcel(Parcel parcel) {
            return new VideoGifBean(parcel);
        }

        @Override // android.os.Parcelable.Creator
        public final VideoGifBean[] newArray(int i) {
            return new VideoGifBean[i];
        }
    }

    public VideoGifBean() {
    }

    protected VideoGifBean(Parcel parcel) {
        this.postId = parcel.readLong();
        this.postUid = parcel.readLong();
        this.videoUrl = parcel.readString();
        this.videoPath = parcel.readString();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.postId);
        parcel.writeLong(this.postUid);
        parcel.writeString(this.videoUrl);
        parcel.writeString(this.videoPath);
    }
}

~~~

### additional: sg/bigo/like/produce/caption/bottombar/CaptionFeaturesDialog.java
~~~java
package sg.bigo.like.produce.caption.bottombar;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.annotation.OptIn;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.p;
import androidx.media3.exoplayer.ExoPlaybackException;
import com.yy.iheima.CompatBaseActivity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.like.produce.caption.bottombar.CaptionFeaturesDialog;
import sg.bigo.live.produce.cutme.player.CutMeOnlinePlayer;
import sg.bigo.live.produce.record.videocut.MyPlayerView;
import sg.bigo.live.widget.RoundCornerLayout;
import video.like.C2433R;
import video.like.dgp;
import video.like.eup;
import video.like.g34;
import video.like.hrp;
import video.like.nek;
import video.like.pa5;
import video.like.pkp;
import video.like.qdp;
import video.like.qek;
import video.like.qer;
import video.like.sph;
import video.like.tjf;
import video.like.tup;
import video.like.v7q;
import video.like.z9g;

@Metadata
@SourceDebugExtension({"SMAP\nCaptionFeaturesDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CaptionFeaturesDialog.kt\nsg/bigo/like/produce/caption/bottombar/CaptionFeaturesDialog\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,407:1\n315#2:408\n329#2,4:409\n316#2:413\n315#2:414\n329#2,4:415\n316#2:419\n*S KotlinDebug\n*F\n+ 1 CaptionFeaturesDialog.kt\nsg/bigo/like/produce/caption/bottombar/CaptionFeaturesDialog\n*L\n365#1:408\n365#1:409,4\n365#1:413\n372#1:414\n372#1:415,4\n372#1:419\n*E\n"})
/* loaded from: classes27.dex */
public class CaptionFeaturesDialog extends DialogFragment {

    @NotNull
    public static final z Companion = new z(null);
    private long beginLoadVideoTime;
    private long beginVideoPlayTime;

    @Nullable
    private String coverUrl;
    private boolean dismissFromCustomView;
    private boolean dismissOnTouchOutside;

    @Nullable
    private CutMeOnlinePlayer onlinePlayer;

    @Nullable
    private y playCallback;
    private int playerHeight;
    private int playerWidth;
    private long videoLoadedTime;
    private long videoPlayedTime;

    @Nullable
    private String videoUrl;
    public pa5 viewBinding;

    public static final class x implements qek.x {
        x() {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void A(tup tupVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void B(dgp dgpVar, int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void D(androidx.media3.common.x xVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void F(eup eupVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void J(ExoPlaybackException exoPlaybackException) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void L(qek.y yVar) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void N(z9g z9gVar, int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void T(int i, qek.w wVar, qek.w wVar2) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void U() {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void V(nek nekVar) {
        }

        @Override // video.like.qek.x
        public final void e(@NotNull qer videoSize) {
            Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void n(g34 g34Var) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onCues(List list) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onIsLoadingChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onIsPlayingChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onPlayWhenReadyChanged(boolean z, int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onPlaybackStateChanged(int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onPlaybackSuppressionReasonChanged(int i) {
        }

        @Override // video.like.qek.x
        public final void onPlayerStateChanged(boolean z, int i) {
            CaptionFeaturesDialog captionFeaturesDialog = CaptionFeaturesDialog.this;
            if (i == 3 && z) {
                captionFeaturesDialog.hideAllErrorView();
            } else {
                captionFeaturesDialog.getViewBinding().b.setVisibility(0);
            }
            if (i == 2) {
                captionFeaturesDialog.showLoadingView();
                tjf.x("CaptionFeaturesDialog", "play STATE_BUFFERING");
            }
        }

        @Override // video.like.qek.x
        public final void onRenderedFirstFrame() {
            hrp.u("CaptionFeaturesDialog", "cutMeOnlinePlayer onRenderedFirstFrame");
            final CaptionFeaturesDialog captionFeaturesDialog = CaptionFeaturesDialog.this;
            qdp.w(new Runnable() { // from class: video.like.jj2
                @Override // java.lang.Runnable
                public final void run() {
                    CaptionFeaturesDialog this$0 = CaptionFeaturesDialog.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    this$0.getViewBinding().d.setVisibility(0);
                    this$0.getViewBinding().f.setVisibility(8);
                }
            });
            captionFeaturesDialog.beginVideoPlayTime = System.currentTimeMillis();
            y unused = captionFeaturesDialog.playCallback;
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onRepeatModeChanged(int i) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onShuffleModeEnabledChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onSkipSilenceEnabledChanged(boolean z) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void onVolumeChanged(float f) {
        }

        @Override // video.like.qek.x
        public final void q(@NotNull ExoPlaybackException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hrp.w("CaptionFeaturesDialog", "cutMeOnlinePlayer onPlayerError", error);
            CaptionFeaturesDialog captionFeaturesDialog = CaptionFeaturesDialog.this;
            captionFeaturesDialog.showRetryView();
            captionFeaturesDialog.videoPlayedTime = 0L;
            captionFeaturesDialog.beginVideoPlayTime = 0L;
            y unused = captionFeaturesDialog.playCallback;
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void r(androidx.media3.common.Metadata metadata) {
        }

        @Override // video.like.qek.x
        public final /* synthetic */ void t(qek.z zVar) {
        }
    }

    public class y {

        @Nullable
        private Function2<? super Long, ? super Boolean, Unit> y;

        @Nullable
        private Function0<Unit> z;

        public y(CaptionFeaturesDialog captionFeaturesDialog) {
        }

        public final void w(@NotNull Function0<Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.z = action;
        }

        public final void x(@NotNull Function2<? super Long, ? super Boolean, Unit> action) {
            Intrinsics.checkNotNullParameter(action, "action");
            this.y = action;
        }

        @Nullable
        public final Function0<Unit> y() {
            return this.z;
        }

        @Nullable
        public final Function2<Long, Boolean, Unit> z() {
            return this.y;
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public static /* synthetic */ void doDismiss$default(CaptionFeaturesDialog captionFeaturesDialog, boolean z2, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dismiss");
        }
        if ((i & 1) != 0) {
            z2 = false;
        }
        captionFeaturesDialog.doDismiss(z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hideAllErrorView() {
        getViewBinding().b.setVisibility(8);
        getViewBinding().w.setVisibility(8);
        getViewBinding().f.getVisibility();
        getViewBinding().f17324x.setVisibility(8);
        getViewBinding().u.setVisibility(8);
    }

    private final void initListener() {
        getViewBinding().c.setOnClickListener(new View.OnClickListener() { // from class: video.like.hj2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CaptionFeaturesDialog.initListener$lambda$8(CaptionFeaturesDialog.this, view);
            }
        });
        getViewBinding().v.setOnClickListener(new View.OnClickListener() { // from class: video.like.ij2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CaptionFeaturesDialog.initListener$lambda$9(CaptionFeaturesDialog.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$8(CaptionFeaturesDialog this$0, View view) {
        String str;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (this$0.getViewBinding().f17324x.getVisibility() != 0 || (str = this$0.videoUrl) == null) {
            return;
        }
        this$0.releasePlayer();
        this$0.playVideo(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initListener$lambda$9(CaptionFeaturesDialog this$0, View view) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.dismiss();
    }

    @OptIn(markerClass = {v7q.class})
    private final void initPlayer() {
        if (this.onlinePlayer != null) {
            return;
        }
        Context context = getContext();
        if (context != null) {
            MyPlayerView videoPreviewMyplayerview = getViewBinding().d;
            Intrinsics.checkNotNullExpressionValue(videoPreviewMyplayerview, "videoPreviewMyplayerview");
            this.onlinePlayer = new CutMeOnlinePlayer(videoPreviewMyplayerview, context);
        }
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.h();
        }
        CutMeOnlinePlayer cutMeOnlinePlayer2 = this.onlinePlayer;
        if (cutMeOnlinePlayer2 != null) {
            cutMeOnlinePlayer2.x(new x());
        }
    }

    private final void initPlayerView() {
        pa5 viewBinding = getViewBinding();
        viewBinding.d.setUseController(false);
        MyPlayerView myPlayerView = viewBinding.d;
        myPlayerView.setShutterBackgroundColor(0);
        myPlayerView.g(false);
        myPlayerView.setBackgroundColor(0);
    }

    private final void onPausePlay() {
        if (this.beginVideoPlayTime != 0) {
            this.videoPlayedTime = System.currentTimeMillis() - this.beginVideoPlayTime;
        }
        this.videoLoadedTime = System.currentTimeMillis() - this.beginLoadVideoTime;
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer == null || !cutMeOnlinePlayer.c()) {
            return;
        }
        cutMeOnlinePlayer.j();
    }

    private final void onResumePlay() {
        if (sph.a()) {
            if (this.beginVideoPlayTime != 0 && this.videoPlayedTime != 0) {
                this.beginVideoPlayTime = System.currentTimeMillis();
            }
            this.beginLoadVideoTime = System.currentTimeMillis();
            CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
            if (cutMeOnlinePlayer != null) {
                cutMeOnlinePlayer.i();
            }
        }
    }

    private final void playVideo(String str) {
        this.beginVideoPlayTime = 0L;
        this.videoPlayedTime = 0L;
        if (!sph.a()) {
            showRetryView();
            pkp.z(C2433R.string.cz_, 0);
            return;
        }
        initPlayer();
        this.beginLoadVideoTime = System.currentTimeMillis();
        this.videoLoadedTime = 0L;
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.d(str);
        }
        CutMeOnlinePlayer cutMeOnlinePlayer2 = this.onlinePlayer;
        if (cutMeOnlinePlayer2 != null) {
            cutMeOnlinePlayer2.i();
        }
    }

    private final void releasePlayer() {
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.e();
        }
        this.onlinePlayer = null;
    }

    private final void setPlayerSize() {
        getViewBinding().c.post(new Runnable() { // from class: video.like.fj2
            @Override // java.lang.Runnable
            public final void run() {
                CaptionFeaturesDialog.setPlayerSize$lambda$11(CaptionFeaturesDialog.this);
            }
        });
        getViewBinding().y.post(new Runnable() { // from class: video.like.gj2
            @Override // java.lang.Runnable
            public final void run() {
                CaptionFeaturesDialog.setPlayerSize$lambda$13(CaptionFeaturesDialog.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPlayerSize$lambda$11(CaptionFeaturesDialog this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        RoundCornerLayout videoPreviewLayout = this$0.getViewBinding().c;
        Intrinsics.checkNotNullExpressionValue(videoPreviewLayout, "videoPreviewLayout");
        ViewGroup.LayoutParams layoutParams = videoPreviewLayout.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i = this$0.playerWidth;
        if (i != 0) {
            layoutParams.width = i;
        }
        videoPreviewLayout.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setPlayerSize$lambda$13(CaptionFeaturesDialog this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        ConstraintLayout clVideoPreviewRoot = this$0.getViewBinding().y;
        Intrinsics.checkNotNullExpressionValue(clVideoPreviewRoot, "clVideoPreviewRoot");
        ViewGroup.LayoutParams layoutParams = clVideoPreviewRoot.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int i = this$0.playerHeight;
        if (i != 0) {
            layoutParams.height = i;
        }
        clVideoPreviewRoot.setLayoutParams(layoutParams);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showLoadingView() {
        getViewBinding().b.setVisibility(0);
        getViewBinding().w.setVisibility(0);
        getViewBinding().f.getVisibility();
        getViewBinding().f17324x.setVisibility(8);
        getViewBinding().u.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showRetryView() {
        getViewBinding().f17324x.setVisibility(0);
        getViewBinding().u.setVisibility(0);
        getViewBinding().f.setVisibility(0);
        getViewBinding().b.setVisibility(0);
        getViewBinding().w.setVisibility(8);
    }

    public final void doDismiss() {
        doDismiss$default(this, false, 1, null);
    }

    public final void doDismiss(boolean z2) {
        this.dismissFromCustomView = z2;
        super.dismiss();
    }

    @Nullable
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final int getPlayerHeight() {
        return this.playerHeight;
    }

    public final int getPlayerWidth() {
        return this.playerWidth;
    }

    @Nullable
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    @NotNull
    public final pa5 getViewBinding() {
        pa5 pa5Var = this.viewBinding;
        if (pa5Var != null) {
            return pa5Var;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        return null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        if (bundle != null) {
            dismiss();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.videoUrl = arguments.getString("video_url");
            this.playerWidth = arguments.getInt("player_width");
            this.playerHeight = arguments.getInt("player_height");
            this.dismissOnTouchOutside = arguments.getBoolean("dismissOnTouchOutside");
        }
    }

    @Override // androidx.fragment.app.Fragment
    @Nullable
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Window window;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawableResource(C2433R.color.axw);
        }
        pa5 inflate = pa5.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        setViewBinding(inflate);
        getViewBinding().d.setClickable(false);
        setPlayerSize();
        String str = this.coverUrl;
        if (str != null) {
            getViewBinding().f.setImageURI(str);
        }
        return getViewBinding().w();
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(@NotNull DialogInterface dialog) {
        Function2<Long, Boolean, Unit> z2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        long currentTimeMillis = this.beginVideoPlayTime != 0 ? (this.videoPlayedTime + System.currentTimeMillis()) - this.beginVideoPlayTime : 0L;
        y yVar = this.playCallback;
        if (yVar != null && (z2 = yVar.z()) != null) {
            z2.mo0invoke(Long.valueOf(currentTimeMillis), Boolean.valueOf(this.dismissFromCustomView));
        }
        CutMeOnlinePlayer cutMeOnlinePlayer = this.onlinePlayer;
        if (cutMeOnlinePlayer != null) {
            cutMeOnlinePlayer.j();
        }
        releasePlayer();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        onPausePlay();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        onResumePlay();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle bundle) {
        Function0<Unit> y2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initPlayer();
        initPlayerView();
        initListener();
        String str = this.videoUrl;
        if (str != null) {
            playVideo(str);
        }
        y yVar = this.playCallback;
        if (yVar != null && (y2 = yVar.y()) != null) {
            y2.invoke();
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCanceledOnTouchOutside(this.dismissOnTouchOutside);
        }
    }

    public final void setCoverUrl(@Nullable String str) {
        this.coverUrl = str;
    }

    public final void setPlayCallback(@Nullable Function1<? super y, Unit> function1) {
        if (function1 == null) {
            this.playCallback = null;
            return;
        }
        y yVar = new y(this);
        function1.invoke(yVar);
        this.playCallback = yVar;
    }

    public final void setPlayerHeight(int i) {
        this.playerHeight = i;
    }

    public final void setPlayerWidth(int i) {
        this.playerWidth = i;
    }

    public final void setVideoUrl(@Nullable String str) {
        this.videoUrl = str;
    }

    public final void setViewBinding(@NotNull pa5 pa5Var) {
        Intrinsics.checkNotNullParameter(pa5Var, "<set-?>");
        this.viewBinding = pa5Var;
    }

    @Override // androidx.fragment.app.DialogFragment
    public void show(@NotNull FragmentManager manager, @Nullable String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        p i = manager.i();
        Intrinsics.checkNotNullExpressionValue(i, "beginTransaction(...)");
        i.w(this, str);
        i.b();
    }

    public final void show(@NotNull CompatBaseActivity<?> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.m1()) {
            return;
        }
        FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        show(supportFragmentManager, "CaptionFeaturesDialog");
    }
}

~~~

### additional: sg/bigo/like/aimagic/template/bean/AIMagicTemplate.java
~~~java
package sg.bigo.like.aimagic.template.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.vesdk.VEConfigCenter;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.ei5;
import video.like.s5n;

@Metadata
/* loaded from: classes26.dex */
public final class AIMagicTemplate implements Parcelable, ei5 {

    @NotNull
    public static final Parcelable.Creator<AIMagicTemplate> CREATOR = new z();

    @s5n("type")
    private final int buildType;

    @NotNull
    @s5n("cover_url")
    private final String coverUrl;

    @NotNull
    @s5n(VEConfigCenter.JSONKeys.NAME_DESCRIPTION)
    private final String desc;

    @s5n("diamond_price")
    private final long diamondNum;

    @NotNull
    @s5n("icon_url")
    private final String iconUrl;

    @s5n(SilentAuthInfo.KEY_ID)
    private final long id;

    @s5n("music_id")
    private final long musicId;

    @NotNull
    @s5n("name")
    private final String name;

    @s5n("input_image_count")
    private final int needMediaNum;

    @s5n("usage_count")
    private final int usageCount;

    @NotNull
    @s5n("preview_video_url")
    private final String videoUrl;

    public static final class z implements Parcelable.Creator<AIMagicTemplate> {
        @Override // android.os.Parcelable.Creator
        public final AIMagicTemplate createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AIMagicTemplate(parcel.readLong(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readString(), parcel.readLong(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        public final AIMagicTemplate[] newArray(int i) {
            return new AIMagicTemplate[i];
        }
    }

    public AIMagicTemplate() {
        this(0L, null, null, null, 0, null, 0L, 0, 0, 0L, null, 2047, null);
    }

    public AIMagicTemplate(long j, @NotNull String name, @NotNull String desc, @NotNull String coverUrl, int i, @NotNull String videoUrl, long j2, int i2, int i3, long j3, @NotNull String iconUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        this.id = j;
        this.name = name;
        this.desc = desc;
        this.coverUrl = coverUrl;
        this.usageCount = i;
        this.videoUrl = videoUrl;
        this.diamondNum = j2;
        this.needMediaNum = i2;
        this.buildType = i3;
        this.musicId = j3;
        this.iconUrl = iconUrl;
    }

    public /* synthetic */ AIMagicTemplate(long j, String str, String str2, String str3, int i, String str4, long j2, int i2, int i3, long j3, String str5, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0L : j, (i4 & 2) != 0 ? "" : str, (i4 & 4) != 0 ? "" : str2, (i4 & 8) != 0 ? "" : str3, (i4 & 16) != 0 ? 0 : i, (i4 & 32) != 0 ? "" : str4, (i4 & 64) != 0 ? 0L : j2, (i4 & 128) != 0 ? 0 : i2, (i4 & 256) == 0 ? i3 : 0, (i4 & 512) == 0 ? j3 : 0L, (i4 & 1024) == 0 ? str5 : "");
    }

    public final long component1() {
        return this.id;
    }

    public final long component10() {
        return this.musicId;
    }

    @NotNull
    public final String component11() {
        return this.iconUrl;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.desc;
    }

    @NotNull
    public final String component4() {
        return this.coverUrl;
    }

    public final int component5() {
        return this.usageCount;
    }

    @NotNull
    public final String component6() {
        return this.videoUrl;
    }

    public final long component7() {
        return this.diamondNum;
    }

    public final int component8() {
        return this.needMediaNum;
    }

    public final int component9() {
        return this.buildType;
    }

    @NotNull
    public final AIMagicTemplate copy(long j, @NotNull String name, @NotNull String desc, @NotNull String coverUrl, int i, @NotNull String videoUrl, long j2, int i2, int i3, long j3, @NotNull String iconUrl) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        Intrinsics.checkNotNullParameter(coverUrl, "coverUrl");
        Intrinsics.checkNotNullParameter(videoUrl, "videoUrl");
        Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
        return new AIMagicTemplate(j, name, desc, coverUrl, i, videoUrl, j2, i2, i3, j3, iconUrl);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AIMagicTemplate)) {
            return false;
        }
        AIMagicTemplate aIMagicTemplate = (AIMagicTemplate) obj;
        return this.id == aIMagicTemplate.id && Intrinsics.areEqual(this.name, aIMagicTemplate.name) && Intrinsics.areEqual(this.desc, aIMagicTemplate.desc) && Intrinsics.areEqual(this.coverUrl, aIMagicTemplate.coverUrl) && this.usageCount == aIMagicTemplate.usageCount && Intrinsics.areEqual(this.videoUrl, aIMagicTemplate.videoUrl) && this.diamondNum == aIMagicTemplate.diamondNum && this.needMediaNum == aIMagicTemplate.needMediaNum && this.buildType == aIMagicTemplate.buildType && this.musicId == aIMagicTemplate.musicId && Intrinsics.areEqual(this.iconUrl, aIMagicTemplate.iconUrl);
    }

    public final int getBuildType() {
        return this.buildType;
    }

    @NotNull
    public final String getCoverUrl() {
        return this.coverUrl;
    }

    @NotNull
    public final String getDesc() {
        return this.desc;
    }

    public final long getDiamondNum() {
        return this.diamondNum;
    }

    @NotNull
    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final long getId() {
        return this.id;
    }

    public final long getMusicId() {
        return this.musicId;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getNeedMediaNum() {
        return this.needMediaNum;
    }

    public final int getUsageCount() {
        return this.usageCount;
    }

    @NotNull
    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public int hashCode() {
        long j = this.id;
        int hashCode = ((((((((((((int) (j ^ (j >>> 32))) * 31) + this.name.hashCode()) * 31) + this.desc.hashCode()) * 31) + this.coverUrl.hashCode()) * 31) + this.usageCount) * 31) + this.videoUrl.hashCode()) * 31;
        long j2 = this.diamondNum;
        int i = (((((hashCode + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.needMediaNum) * 31) + this.buildType) * 31;
        long j3 = this.musicId;
        return ((i + ((int) (j3 ^ (j3 >>> 32)))) * 31) + this.iconUrl.hashCode();
    }

    @Override // video.like.ei5
    public boolean isContentTheSame(@NotNull Object newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        if (newItem instanceof AIMagicTemplate) {
            AIMagicTemplate aIMagicTemplate = (AIMagicTemplate) newItem;
            if (aIMagicTemplate.id == this.id && Intrinsics.areEqual(aIMagicTemplate.name, this.name) && Intrinsics.areEqual(aIMagicTemplate.desc, this.desc) && Intrinsics.areEqual(aIMagicTemplate.coverUrl, this.coverUrl) && aIMagicTemplate.usageCount == this.usageCount && Intrinsics.areEqual(aIMagicTemplate.videoUrl, this.videoUrl) && aIMagicTemplate.diamondNum == this.diamondNum && aIMagicTemplate.needMediaNum == this.needMediaNum && aIMagicTemplate.buildType == this.buildType && aIMagicTemplate.musicId == this.musicId) {
                return true;
            }
        }
        return false;
    }

    @Override // video.like.ei5
    public boolean isTheSameItem(@NotNull Object newItem) {
        Intrinsics.checkNotNullParameter(newItem, "newItem");
        return (newItem instanceof AIMagicTemplate) && ((AIMagicTemplate) newItem).id == this.id;
    }

    @NotNull
    public String toString() {
        return "AIMagicTemplate(id='" + this.id + "', name='" + this.name + "', desc='" + this.desc + "', coverUrl='" + this.coverUrl + "', usageCount=" + this.usageCount + ", videoUrl='" + this.videoUrl + "', diamondNum=" + this.diamondNum + ", needMediaNum=" + this.needMediaNum + ", buildType=" + this.buildType + ", musicId=" + this.musicId + ", iconUrl=" + this.iconUrl + ")";
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NotNull Parcel out, int i) {
        Intrinsics.checkNotNullParameter(out, "out");
        out.writeLong(this.id);
        out.writeString(this.name);
        out.writeString(this.desc);
        out.writeString(this.coverUrl);
        out.writeInt(this.usageCount);
        out.writeString(this.videoUrl);
        out.writeLong(this.diamondNum);
        out.writeInt(this.needMediaNum);
        out.writeInt(this.buildType);
        out.writeLong(this.musicId);
        out.writeString(this.iconUrl);
    }
}

~~~

### additional: sg/bigo/like/aimagic/preview/player/AIMagicPlayerFragment.java
~~~java
package sg.bigo.like.aimagic.preview.player;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.r;
import com.opensource.svgaplayer.control.BigoSvgaView;
import com.yy.iheima.CompatBaseFragment;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.like.aimagic.preview.component.AIMagicPreviewBottomComponent;
import sg.bigo.like.aimagic.preview.player.bean.AIMagicPlayerErrorType;
import sg.bigo.like.aimagic.preview.player.bean.AIMagicPlayerStateNfy;
import sg.bigo.like.aimagic.preview.player.z;
import sg.bigo.like.aimagic.preview.y;
import sg.bigo.like.aimagic.template.bean.AIMagicTemplate;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;
import sg.bigo.live.image.YYNormalImageView;
import sg.bigo.live.produce.record.videocut.MyPlayerView;
import video.like.C2433R;
import video.like.b3;
import video.like.bxd;
import video.like.g1i;
import video.like.ge4;
import video.like.kf8;
import video.like.kqd;
import video.like.oj1;
import video.like.ot8;
import video.like.sph;
import video.like.ul2;
import video.like.vfr;

@Metadata
@SourceDebugExtension({"SMAP\nAIMagicPlayerFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AIMagicPlayerFragment.kt\nsg/bigo/like/aimagic/preview/player/AIMagicPlayerFragment\n+ 2 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,205:1\n110#2,2:206\n99#2:208\n112#2:209\n262#3,2:210\n262#3,2:212\n262#3,2:214\n262#3,2:216\n262#3,2:218\n262#3,2:220\n262#3,2:222\n262#3,2:224\n*S KotlinDebug\n*F\n+ 1 AIMagicPlayerFragment.kt\nsg/bigo/like/aimagic/preview/player/AIMagicPlayerFragment\n*L\n88#1:206,2\n88#1:208\n88#1:209\n172#1:210,2\n173#1:212,2\n174#1:214,2\n182#1:216,2\n183#1:218,2\n184#1:220,2\n192#1:222,2\n193#1:224,2\n*E\n"})
/* loaded from: classes26.dex */
public final class AIMagicPlayerFragment extends CompatBaseFragment<oj1> {

    @NotNull
    public static final z Companion = new z(null);

    @NotNull
    private static final String SVGA_LOADING = "svga/live_loading.svga";

    @NotNull
    public static final String TAG = "AIMagicPlayerFragment";
    private kf8 binding;
    private ul2 caseHelper;

    @NotNull
    private final kqd activityViewModel$delegate = kotlin.x.y(new Function0<sg.bigo.like.aimagic.preview.y>() { // from class: sg.bigo.like.aimagic.preview.player.AIMagicPlayerFragment$activityViewModel$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final sg.bigo.like.aimagic.preview.y invoke() {
            FragmentActivity requireActivity = AIMagicPlayerFragment.this.requireActivity();
            Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
            return y.z.z(requireActivity);
        }
    });

    @NotNull
    private final kqd fragmentViewModel$delegate = kotlin.x.y(new Function0<b3>() { // from class: sg.bigo.like.aimagic.preview.player.AIMagicPlayerFragment$fragmentViewModel$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final b3 invoke() {
            AIMagicPlayerFragment fragment = AIMagicPlayerFragment.this;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return (b3) r.z(fragment, new y()).z(w.class);
        }
    });

    static final class x implements g1i, FunctionAdapter {
        private final /* synthetic */ Lambda z;

        /* JADX WARN: Multi-variable type inference failed */
        x(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.z = (Lambda) function;
        }

        public final boolean equals(@Nullable Object obj) {
            if (!(obj instanceof g1i) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.areEqual(this.z, ((FunctionAdapter) obj).getFunctionDelegate());
        }

        @Override // kotlin.jvm.internal.FunctionAdapter
        @NotNull
        public final ot8<?> getFunctionDelegate() {
            return this.z;
        }

        public final int hashCode() {
            return this.z.hashCode();
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [kotlin.jvm.functions.Function1, kotlin.jvm.internal.Lambda] */
        @Override // video.like.g1i
        public final /* synthetic */ void onChanged(Object obj) {
            this.z.invoke(obj);
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 AIMagicPlayerFragment.kt\nsg/bigo/like/aimagic/preview/player/AIMagicPlayerFragment\n*L\n1#1,250:1\n89#2,2:251\n*E\n"})
    public static final class y implements View.OnClickListener {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ AIMagicPlayerFragment f6957x;
        final /* synthetic */ long y;
        final /* synthetic */ View z;

        public y(View view, long j, AIMagicPlayerFragment aIMagicPlayerFragment) {
            this.z = view;
            this.y = j;
            this.f6957x = aIMagicPlayerFragment;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.z;
            Object tag = view2.getTag(C2433R.id.live_click_time_mills);
            Long l = tag instanceof Long ? (Long) tag : null;
            long longValue = l != null ? l.longValue() : 0L;
            long uptimeMillis = SystemClock.uptimeMillis();
            if (uptimeMillis - longValue > this.y) {
                view2.setTag(C2433R.id.live_click_time_mills, Long.valueOf(uptimeMillis));
                Intrinsics.checkNotNull(view);
                this.f6957x.handleClickVideoView();
            }
        }
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private final ge4 fillInfo(ge4 ge4Var, AIMagicTemplate aIMagicTemplate) {
        ge4Var.with(BigoVideoTopicAction.KEY_CUT_ME_ID, (Object) Long.valueOf(aIMagicTemplate.getId())).with("cutme_group_id", (Object) 9999).with(BigoVideoTopicAction.KEY_ENTRANCE, (Object) Integer.valueOf(getActivityViewModel().v()));
        return ge4Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final sg.bigo.like.aimagic.preview.y getActivityViewModel() {
        return (sg.bigo.like.aimagic.preview.y) this.activityViewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final b3 getFragmentViewModel() {
        return (b3) this.fragmentViewModel$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleClickVideoView() {
        if (getFragmentViewModel().isPlaying()) {
            getFragmentViewModel().e9(z.w.z);
        } else {
            getFragmentViewModel().e9(z.x.z);
        }
    }

    private final void initData() {
        b3 fragmentViewModel = getFragmentViewModel();
        kf8 kf8Var = this.binding;
        if (kf8Var == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kf8Var = null;
        }
        MyPlayerView aiMagicPlayerView = kf8Var.y;
        Intrinsics.checkNotNullExpressionValue(aiMagicPlayerView, "aiMagicPlayerView");
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        fragmentViewModel.e9(new z.C0773z(aiMagicPlayerView, requireContext));
        getActivityViewModel().Kb().observe(getViewLifecycleOwner(), new x(new Function1<AIMagicTemplate, Unit>() { // from class: sg.bigo.like.aimagic.preview.player.AIMagicPlayerFragment$initData$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AIMagicTemplate aIMagicTemplate) {
                invoke2(aIMagicTemplate);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AIMagicTemplate aIMagicTemplate) {
                kf8 kf8Var2;
                b3 fragmentViewModel2;
                kf8Var2 = AIMagicPlayerFragment.this.binding;
                if (kf8Var2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    kf8Var2 = null;
                }
                kf8Var2.v.setImageUrl(aIMagicTemplate.getCoverUrl());
                fragmentViewModel2 = AIMagicPlayerFragment.this.getFragmentViewModel();
                fragmentViewModel2.e9(new z.y(aIMagicTemplate.getVideoUrl()));
                AIMagicPlayerFragment.this.showLoading();
            }
        }));
        getFragmentViewModel().ka().observe(getViewLifecycleOwner(), new x(new Function1<AIMagicPlayerErrorType, Unit>() { // from class: sg.bigo.like.aimagic.preview.player.AIMagicPlayerFragment$initData$2

            public /* synthetic */ class z {
                public static final /* synthetic */ int[] z;

                static {
                    int[] iArr = new int[AIMagicPlayerErrorType.values().length];
                    try {
                        iArr[AIMagicPlayerErrorType.NETWORK_ERROR.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[AIMagicPlayerErrorType.PLAYER_ERROR.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[AIMagicPlayerErrorType.PLAYER_NOT_INITIALIZED.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    z = iArr;
                }
            }

            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AIMagicPlayerErrorType aIMagicPlayerErrorType) {
                invoke2(aIMagicPlayerErrorType);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
        