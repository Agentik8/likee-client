# Focused Likee HTTP provider and YY config token implementation trace\n\nReference APK: Likee 5.52.1, SHA-256 verified.\n\nThis report exports only concrete registration, provider, User-Agent, and config-token implementations.\n\n## video/like/tp9.java\n~~~java\npackage video.like;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import video.like.khg;
import video.like.l4m;
import video.like.ol3;
import video.like.t2i;

/* loaded from: classes8.dex */
public final class tp9 implements sp9 {
    private final b4a w;

    /* renamed from: x, reason: collision with root package name */
    private String f19263x;
    private volatile t2i z = null;
    private volatile t2i y = null;

    static {
        khg.v.getClass();
        khg.z.y("text/plain; charset=utf-8");
        khg.z.y("image/jpeg");
    }

    public tp9(b4a b4aVar, cpa cpaVar) {
        this.w = b4aVar;
    }

    @Override // video.like.sp9
    public final t2i a() {
        if (this.z == null) {
            synchronized (tp9.class) {
                try {
                    if (this.z == null) {
                        t2i d = d();
                        d.getClass();
                        t2i.z zVar = new t2i.z(d);
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        zVar.Y(300000L, timeUnit);
                        zVar.d0(45000L, timeUnit);
                        this.z = new t2i(zVar);
                    }
                } finally {
                }
            }
        }
        return this.z;
    }

    @Override // video.like.sp9
    public final void b(@NonNull String str, @NonNull f6h f6hVar, b5i b5iVar) {
        g(str, f6hVar, null, new zn3(b5iVar));
    }

    @Override // video.like.sp9
    public final t2i d() {
        return ((z5a) this.w).L();
    }

    @Override // video.like.sp9
    public final m8m f(@NonNull String str) throws IOException {
        l4m.z e = new a5m().e(str);
        e.z("User-Agent", n());
        return ((z5a) this.w).L().z(e.y()).execute();
    }

    @Override // video.like.sp9
    public final void g(@NonNull String str, @NonNull q4m q4mVar, Map<String, String> map, @NonNull ue2 ue2Var) {
        l4m.z e = new a5m().e(str);
        e.b(q4mVar);
        e.z("User-Agent", n());
        if (map != null && map.size() > 0) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                e.z(entry.getKey(), entry.getValue());
            }
        }
        a().z(e.y()).h(ue2Var);
    }

    @Override // video.like.sp9
    public final void i(@NonNull String str, b5i b5iVar) {
        w(str, new bo3(b5iVar));
    }

    @Override // video.like.p9b
    public final void init() {
    }

    @Override // video.like.p9b
    public final boolean isReady() {
        return true;
    }

    @Override // video.like.sp9
    public final t2i j() {
        return ((z5a) this.w).J();
    }

    @Override // video.like.sp9
    public final t2i l() {
        if (this.y == null) {
            synchronized (tp9.class) {
                try {
                    if (this.y == null) {
                        ol3.z zVar = new ol3.z();
                        zVar.b();
                        zVar.a();
                        zVar.y();
                        zVar.x();
                        zVar.v();
                        zVar.u();
                        t2i.z zVar2 = new t2i.z(((z5a) this.w).M(zVar.z()));
                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                        zVar2.Y(300000L, timeUnit);
                        zVar2.d0(45000L, timeUnit);
                        this.y = new t2i(zVar2);
                    }
                } finally {
                }
            }
        }
        return this.y;
    }

    public final String n() {
        if (TextUtils.isEmpty(this.f19263x)) {
            this.f19263x = rrg.x(bi0.z("BigoLive/", s9.y(fvj.b(), ".", String.valueOf(fvj.a())), "(Android,"), Build.VERSION.RELEASE, ")");
        }
        return this.f19263x;
    }

    @Override // video.like.sp9
    public final m8m v(@NonNull p4m p4mVar) throws IOException {
        l4m.z e = new a5m().e("https://api.like-video.com/likee-bs-flow-client/interestTag/getList");
        e.b(p4mVar);
        e.z("User-Agent", n());
        return a().z(e.y()).execute();
    }

    @Override // video.like.sp9
    public final void w(@NonNull String str, @NonNull ue2 ue2Var) {
        l4m.z e = new a5m().e(str);
        e.z("User-Agent", n());
        ((z5a) this.w).L().z(e.y()).h(ue2Var);
    }

    @Override // video.like.sp9
    public final void x(int i, @NonNull HashMap hashMap) {
        ((z5a) this.w).getClass();
        c5a.f().b(i, hashMap);
    }

    @Override // video.like.sp9
    public final m8m y(@NonNull t2i t2iVar, @NonNull String str, @NonNull p4m p4mVar, Map map) throws IOException {
        l4m.z e = new a5m().e(str);
        e.b(p4mVar);
        e.z("User-Agent", n());
        if (map != null && map.size() > 0) {
            for (Map.Entry entry : map.entrySet()) {
                e.z((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return t2iVar.z(e.y()).execute();
    }
}
\n~~~\n\n## video/like/cas.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/vbs.java\n~~~java\npackage video.like;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.yy.iheima.MyApplication;
import com.yy.iheima.mock.ProtocolTool;
import com.yy.iheima.outlets.LinkdClient;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.service.YYService;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import m.x.common.utils.Utils;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.manager.setting.ISettingManager;
import sg.bigo.live.manager.statistic.IStatisticManager;
import sg.bigo.live.room.controllers.micconnect.b;
import sg.bigo.live.uid.Uid;
import sg.bigo.protox.api.YYPushCallback;
import sg.bigo.titan.y;
import video.like.chb;
import video.like.h8b;
import video.like.kcb;
import video.like.std;

/* loaded from: classes3.dex */
public final class vbs {
    private static final hy1 a;
    private static final ServiceConnection b;
    private static t6n c;
    private static final CopyOnWriteArrayList d;
    private static final CopyOnWriteArrayList e;
    private static Runnable f;
    private static LinkdClient g;
    private static final AtomicBoolean h;
    private static volatile chb i;
    private static final HashSet<b> j;
    private static final HashSet<a> k;
    private static boolean l;

    /* renamed from: m, reason: collision with root package name */
    private static yca f19954m;
    public static final /* synthetic */ int n = 0;
    private static int u;
    private static volatile boolean v;
    private static y.C1237y w;

    /* renamed from: x, reason: collision with root package name */
    private static boolean f19955x;
    public static final long y;
    private static volatile Context z;

    public interface a {
        void z();
    }

    public interface b {
        void x(Uid uid, Uid uid2);
    }

    public interface c {
        void onYYServiceBound(boolean z);
    }

    final class u implements t6n {
        @Override // video.like.t6n
        public final IBinder W(String str) {
            try {
                return vbs.i.W(str);
            } catch (Exception unused) {
                return null;
            }
        }
    }

    final class v implements yca {
        @Override // video.like.yca
        public final void report(@NonNull HashMap hashMap) {
            if (t5o.z(8L)) {
                w82.y().getClass();
                w82.u("0501001", hashMap);
            }
        }
    }

    final class w implements c {
        final /* synthetic */ Runnable z;

        w(Runnable runnable) {
            this.z = runnable;
        }

        @Override // video.like.vbs.c
        public final void onYYServiceBound(boolean z) {
            vbs.e0(this);
            this.z.run();
        }
    }

    final class x implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            synchronized (vbs.class) {
                vbs.f19955x = false;
            }
        }
    }

    final class y implements c {
        @Override // video.like.vbs.c
        public final void onYYServiceBound(boolean z) {
            int i;
            try {
                i = vbs.Q();
            } catch (YYServiceUnboundException e) {
                hrp.e("YYGlobals", "getProtoXExpGroup", e);
                i = -1;
            }
            if (i == -1 || vbs.u == i) {
                return;
            }
            vbs.u = i;
            vbs.l(vbs.u);
        }
    }

    final class z extends q6n {
        @Override // video.like.q6n
        public final void u() {
            vbs.i = null;
            vbs.h();
            m6n.x().b();
            if (Utils.S(ptk.z())) {
                m1b.x().j();
                ea9.y();
            }
            vbs.l = false;
            vbs.i();
            zv1.u().d();
            dt1.x().getClass();
            u1b.g(j8l.f()).k();
            u1b.g(j8l.f()).m();
        }

        @Override // video.like.q6n
        public final void v(IBinder iBinder) {
            v5d.z = SystemClock.elapsedRealtime();
            vbs.i = chb.z.y(iBinder);
            vbs.h();
            vbs.a.u(vbs.c);
            boolean S = Utils.S(ptk.z());
            if (S) {
                vbs.k();
                vbs.o();
                AppExecutors g = AppExecutors.g();
                TaskType taskType = TaskType.BACKGROUND;
                g.a(taskType, new kcs());
                vbs.p();
                ea9.x();
                AppExecutors.g().a(taskType, new lcs());
            }
            vbs.j(S);
            vbs.n();
            qdp.w(new kbs(0));
            vbs.g();
            vbs.f();
            enh x2 = enh.x();
            Context w = gn0.w();
            x2.getClass();
            guj.a().b(w);
            m6n x3 = m6n.x();
            if (x3 != null) {
                x3.a();
            }
        }

        @Override // video.like.q6n
        public final Handler w() {
            if (vbs.v) {
                return rh4.y();
            }
            return null;
        }
    }

    static {
        System.currentTimeMillis();
        y = SystemClock.elapsedRealtime();
        f19955x = false;
        u = -1;
        a = new hy1();
        b = new z();
        c = new u();
        d = new CopyOnWriteArrayList();
        e = new CopyOnWriteArrayList();
        f = new x();
        g = new LinkdClient();
        h = new AtomicBoolean(false);
        j = new HashSet<>();
        k = new HashSet<>();
        l = false;
        f19954m = new v();
    }

    public static mba A() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (mba) a.y(mba.class);
        }
        throw new YYServiceUnboundException("appUserManager YYService is not bound!");
    }

    public static synchronized void B() {
        boolean z2;
        synchronized (vbs.class) {
            if (W()) {
                return;
            }
            if (!Utils.S(ptk.z())) {
                tjf.x("mark", "avoid binding YYService from service process");
                return;
            }
            if (f19955x) {
                return;
            }
            f19955x = true;
            try {
                Intent intent = new Intent(gn0.w(), (Class<?>) YYService.class);
                intent.putExtra("FromYYGlobal", true);
                z2 = gn0.w().bindService(intent, b, 65);
            } catch (Exception e2) {
                tjf.w("mark", "YYGlobals.bind YYService caught Exception", e2);
                z2 = false;
            }
            if (z2) {
                qdp.v(f, 20000L);
            } else {
                tjf.x("mark", "YYGlobals.bind YYService return false!");
                f19955x = false;
            }
        }
    }

    public static void C() {
        if (W()) {
            return;
        }
        B();
    }

    public static void D(String str) {
        C();
        if (i == null) {
            return;
        }
        try {
            i.M2(str);
        } catch (RemoteException unused) {
        }
    }

    public static chb E() {
        C();
        return i;
    }

    public static uea F() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (uea) a.y(uea.class);
        }
        throw new YYServiceUnboundException("IClientInfoManager YYService is not bound yet");
    }

    public static dhb G() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (dhb) a.y(dhb.class);
        }
        throw new YYServiceUnboundException("config YYService is not bound yet");
    }

    public static void H(boolean z2) {
        if (i != null) {
            try {
                i.I1(z2);
            } catch (RemoteException | NullPointerException unused) {
            }
        }
    }

    public static rja I() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (rja) a.y(rja.class);
        }
        throw new YYServiceUnboundException("fetchServerConfigManager YYService is not bound!");
    }

    public static yja J() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (yja) a.y(yja.class);
        }
        throw new YYServiceUnboundException("IMessageReadManager YYService is not bound yet");
    }

    public static vpa K() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (vpa) a.y(vpa.class);
        }
        throw new YYServiceUnboundException("getSnsManager YYService is not bound yet");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [sg.bigo.titan.y$y, video.like.qtd] */
    public static qtd L() {
        return w;
    }

    public static int M() {
        if (i == null) {
            return 0;
        }
        try {
            return i.f1();
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public static nsa N() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (nsa) a.y(nsa.class);
        }
        throw new YYServiceUnboundException("getLiveAccountManager YYService is not bound yet");
    }

    public static hua O() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (hua) a.y(hua.class);
        }
        throw new YYServiceUnboundException("getLiveShareManager YYService is not bound yet");
    }

    public static p2b P() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (p2b) a.y(p2b.class);
        }
        throw new YYServiceUnboundException("purchaseManager YYService is not bound yet");
    }

    public static int Q() throws YYServiceUnboundException {
        C();
        if (i == null) {
            throw new YYServiceUnboundException("getProtoXExpGroup YYService is not bound yet");
        }
        try {
            return i.fb();
        } catch (RemoteException unused) {
            return 0;
        }
    }

    public static a6b R() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (a6b) a.y(a6b.class);
        }
        throw new YYServiceUnboundException("purchaseManager YYService is not bound yet");
    }

    public static ISettingManager S() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (ISettingManager) a.y(ISettingManager.class);
        }
        throw new YYServiceUnboundException("getSettingManager YYService is not bound yet");
    }

    public static ebb T() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (ebb) a.y(ebb.class);
        }
        throw new YYServiceUnboundException("snsManager YYService is not bound yet");
    }

    public static IStatisticManager U() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (IStatisticManager) a.y(IStatisticManager.class);
        }
        throw new YYServiceUnboundException("statisticManager YYService is not bound yet");
    }

    public static void V(String str) {
        boolean N = Utils.N(str);
        hy1 hy1Var = a;
        hy1Var.a(N);
        int i2 = gn0.u;
        hy1Var.v(false);
        hy1Var.w(f19954m);
        hy1Var.x(hra.class, new mcs());
        hy1Var.x(zra.class, new ncs());
        hy1Var.x(ebb.class, new ocs());
        hy1Var.x(mba.class, new pcs());
        hy1Var.x(rja.class, new qcs());
        hy1Var.x(IStatisticManager.class, new rcs());
        hy1Var.x(sg.bigo.sdk.message.service.z.class, new lbs());
        hy1Var.x(a6b.class, new mbs());
        hy1Var.x(p2b.class, new nbs());
        hy1Var.x(vpa.class, new obs());
        hy1Var.x(ncb.class, new pbs());
        hy1Var.x(hua.class, new qbs());
        hy1Var.x(ISettingManager.class, new rbs());
        hy1Var.x(nsa.class, new sbs());
        hy1Var.x(uea.class, new tbs());
        hy1Var.x(yja.class, new ubs());
        hy1Var.x(wgb.class, new wbs());
        hy1Var.x(f8b.class, new xbs());
        hy1Var.x(gua.class, new ybs());
        hy1Var.x(dhb.class, new zbs());
        hy1Var.x(opa.class, new acs());
        hy1Var.x(npa.class, new bcs());
        hy1Var.x(b6b.class, new ccs());
        hy1Var.x(l6b.class, new dcs());
        hy1Var.x(i9b.class, new ecs());
        hy1Var.x(com.yy.sdk.multiaccount.z.class, new fcs());
        if (!N) {
            if (Utils.S(str)) {
                hrp.u("YYGlobals", " init addSubBindListener");
                t(new y());
                return;
            }
            return;
        }
        cas casVar = new cas(gn0.w());
        i = casVar;
        casVar.b2();
        hy1Var.u(c);
        AppExecutors.g().a(TaskType.BACKGROUND, new lcs());
    }

    public static boolean W() {
        chb chbVar = i;
        return chbVar != null && chbVar.asBinder().isBinderAlive() && h.get();
    }

    public static boolean X() {
        return v;
    }

    public static hra Y() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (hra) a.y(hra.class);
        }
        throw new YYServiceUnboundException("lbs YYService is not bound yet");
    }

    public static zra Z() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (zra) a.y(zra.class);
        }
        throw new YYServiceUnboundException("linkd YYService is not bound yet");
    }

    public static LinkdClient a0() {
        return g;
    }

    public static gua b0() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (gua) a.y(gua.class);
        }
        throw new YYServiceUnboundException("ILiveRoomStickerManager YYService is not bound yet");
    }

    public static com.yy.sdk.multiaccount.z c0() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (com.yy.sdk.multiaccount.z) a.y(com.yy.sdk.multiaccount.z.class);
        }
        throw new YYServiceUnboundException("getIMultiAccount YYService is not bound yet");
    }

    public static void d0(Runnable runnable) {
        if (W()) {
            runnable.run();
        } else {
            q(new w(runnable));
        }
    }

    @Deprecated
    public static void e0(c cVar) {
        if (cVar != null) {
            d.remove(cVar);
        }
    }

    static void f() {
        IBinder iBinder;
        IBinder iBinder2 = null;
        try {
            chb chbVar = i;
            int i2 = dt1.w;
            iBinder = chbVar.W(l6b.class.getName());
            try {
                iBinder2 = i.W(i9b.class.getName());
            } catch (RemoteException unused) {
            }
        } catch (RemoteException unused2) {
            iBinder = null;
        }
        if (iBinder == null || iBinder2 == null) {
            hrp.x("bigo-push", "binder is null, receiveMessageBinder=" + iBinder + ", sendMessageBinder=" + iBinder2);
            return;
        }
        dt1 x2 = dt1.x();
        Context context = z;
        x2.getClass();
        if (j8l.x() == null) {
            j8l.j(context.getApplicationContext());
        }
        u1b.g(j8l.f()).j(iBinder);
        u1b.g(j8l.f()).l(iBinder2);
    }

    public static void f0(c cVar) {
        if (cVar != null) {
            e.remove(cVar);
        }
    }

    static void g() {
        IBinder iBinder;
        IBinder iBinder2 = null;
        try {
            chb chbVar = i;
            int i2 = zv1.w;
            iBinder = chbVar.W(b6b.class.getName());
            try {
                iBinder2 = i.W(l6b.class.getName());
            } catch (RemoteException unused) {
            }
        } catch (RemoteException unused2) {
            iBinder = null;
        }
        if (iBinder != null && iBinder2 != null) {
            zv1.u().c(z, iBinder, iBinder2);
            return;
        }
        hrp.x("bigo-push", "binder is null, pushBinder=" + iBinder + ", receiveMessageBinder=" + iBinder2);
    }

    public static sg.bigo.sdk.message.service.z g0() throws YYServiceUnboundException {
        C();
        if (i != null) {
            return (sg.bigo.sdk.message.service.z) a.y(sg.bigo.sdk.message.service.z.class);
        }
        throw new YYServiceUnboundException("IServiceMessageManager YYService is not bound yet");
    }

    static void h() {
        Runnable runnable = f;
        qdp.x(runnable);
        ((x) runnable).run();
    }

    public static void h0(MyApplication myApplication) {
        z = myApplication.getApplicationContext();
    }

    static void i() {
        g.x();
        h.set(false);
        if (i != null) {
            try {
                i.ug(null);
            } catch (RemoteException unused) {
            }
        }
        if (i != null) {
            try {
                i.Gg(null);
            } catch (RemoteException unused2) {
            }
        }
    }

    public static void i0(boolean z2) {
        v = z2;
    }

    static void j(boolean z2) {
        dhb dhbVar;
        if (h.getAndSet(true)) {
            return;
        }
        LinkdClient linkdClient = g;
        int i2 = gn0.u;
        linkdClient.w();
        if (z2) {
            t9b.w().Q(z.getApplicationContext(), 3);
            try {
                sem.v(tem.z());
            } catch (Exception e2) {
                tjf.w("RoomSession", "RoomSessionListenerManager.init failed", e2);
            }
            t9b.w().H();
            p5e.z(ddg.a());
            p5e.z(t9g.a());
            sg.bigo.live.room.stat.b.B().b0(z);
            sg.bigo.live.room.stat.z.D().W0(z);
            xog.a().i(gn0.w());
        }
        com.yy.iheima.h.e();
        String o = Utils.o(gn0.w(), false);
        if (!TextUtils.isEmpty(o)) {
            try {
                dhbVar = G();
            } catch (YYServiceUnboundException unused) {
                dhbVar = null;
            }
            if (dhbVar != null) {
                try {
                    dhbVar.q2(o);
                } catch (RemoteException unused2) {
                }
            }
        }
        fbk.N0(true);
        fbk.T0(pgm.z);
        zya D = ru3.b().D();
        if (D != null) {
            D.a(true);
        }
        if (i != null) {
            try {
                i.ug(new gcs());
            } catch (RemoteException e3) {
                tjf.w("YYGlobals", "registerNotifyListener error", e3);
            }
        }
        if (i != null) {
            try {
                i.Gg(new jcs());
            } catch (RemoteException unused3) {
            }
        }
        if (i != null) {
            try {
                i.x7(new ics());
            } catch (RemoteException unused4) {
            }
        }
        try {
            i.O5();
        } catch (RemoteException unused5) {
        }
    }

    public static boolean j0(String str) {
        if (i == null) {
            return false;
        }
        try {
            i.td(str);
            return true;
        } catch (RemoteException unused) {
            return false;
        } catch (NullPointerException unused2) {
            s04.y(new NullPointerException("YYClient is null caused crash"), false, null);
            return false;
        }
    }

    static void k() {
        String str;
        try {
            C();
        } catch (YYServiceUnboundException e2) {
            tjf.w("YYGlobals", "get IPCServer when YYService not binded", e2);
        }
        if (i == null) {
            throw new YYServiceUnboundException("getIPCServerHandler YYService is not bound yet");
        }
        opa opaVar = (opa) a.y(opa.class);
        C();
        if (i == null) {
            throw new YYServiceUnboundException("getIPCServerLSAddress YYService is not bound yet");
        }
        try {
            str = i.T2();
        } catch (RemoteException unused) {
            str = null;
        }
        if (opaVar != null) {
            C();
            if (i == null) {
                throw new YYServiceUnboundException("getIPCSeqGenerator YYService is not bound yet");
            }
            m1b.f(opaVar, (npa) a.y(npa.class));
            dl0.b(m1b.x());
            sg.bigo.titan.w.e().i();
        } else if (str != null) {
            C();
            if (i == null) {
                throw new YYServiceUnboundException("getIPCSeqGenerator YYService is not bound yet");
            }
            m1b.e(str, (npa) a.y(npa.class));
            dl0.b(m1b.x());
            sg.bigo.titan.w.e().i();
        } else {
            tjf.x("YYGlobals", "IPC Aidl and LS impl both empty!");
        }
        int i2 = y2l.z;
        ProtocolTool.z.getClass();
        if (i != null) {
            try {
                i.Bd(a9l.z);
            } catch (Exception unused2) {
                tjf.x("YYGlobals", "failed to register push handler manager");
            }
        }
    }

    public static void k0(String str) {
        if (i != null) {
            try {
                i.j3(str);
            } catch (RemoteException unused) {
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v1, types: [sg.bigo.titan.y$y, video.like.qtd] */
    /* JADX WARN: Type inference failed for: r14v5, types: [sg.bigo.titan.y$y, video.like.qtd] */
    static void l(int i2) {
        bl0 bl0Var = new bl0(13, (short) 4631, null, true, true, 3, true, (short) 256, "video.like.visitor.android", null, new a23(), true);
        boolean z2 = i2 == 2;
        hrp.u("YYGlobals", "isEnableProtoX :" + z2 + ", ProtoXExpGroup: " + i2);
        std.z zVar = new std.z();
        zVar.y(new jjp());
        zVar.v = bl0Var;
        zVar.w = z2;
        std z3 = zVar.z();
        kjp.z().w(i2);
        ?? r14 = w;
        int c2 = r14 != 0 ? r14.c() : 0;
        qtd c3 = sg.bigo.titan.w.e().c(z3);
        w = (y.C1237y) c3;
        if (c2 == 0 || c2 == c3.c()) {
            return;
        }
        ?? r142 = w;
        int c4 = r142.c();
        if (c2 == 1 && c4 == 2) {
            ConcurrentHashMap v2 = m1b.x().v();
            ConcurrentHashMap a2 = m1b.x().a();
            StringBuilder y2 = wq4.y("transferLastLbsLinkdIpcData lastLbsLinkdType:", c2, ", curLbsLinkdType: ", c4, ", connStatListenerMap size: ");
            y2.append(v2.size());
            y2.append(", pushCallbackMap size: ");
            y2.append(a2.size());
            hrp.u("YYGlobals", y2.toString());
            Iterator it = v2.values().iterator();
            while (it.hasNext()) {
                p5e.z((dsa) it.next());
            }
            Iterator it2 = a2.values().iterator();
            while (it2.hasNext()) {
                r142.p((l8l) it2.next());
            }
            return;
        }
        if (c2 == 2 && c4 == 1) {
            ConcurrentHashMap v3 = sg.bigo.titan.ipc.protox.w.x().v();
            ConcurrentHashMap a3 = sg.bigo.titan.ipc.protox.w.x().a();
            StringBuilder y3 = wq4.y("transferLastLbsLinkdIpcData lastLbsLinkdType:", c2, ", curLbsLinkdType: ", c4, ", connStatListenerMap size: ");
            y3.append(v3.size());
            y3.append(", pushCallbackMap size: ");
            y3.append(a3.size());
            hrp.u("YYGlobals", y3.toString());
            Iterator it3 = v3.values().iterator();
            while (it3.hasNext()) {
                r142.v((gsa) it3.next());
            }
            for (YYPushCallback yYPushCallback : a3.values()) {
                r142.d(yYPushCallback.getResUri(), yYPushCallback);
            }
        }
    }

    static void m() {
        Iterator it = d.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                cVar.onYYServiceBound(true);
            }
        }
    }

    static void n() {
        Iterator it = e.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar != null) {
                cVar.onYYServiceBound(true);
            }
        }
    }

    static void o() {
        if (l) {
            return;
        }
        l = true;
        iaf.w();
    }

    static void p() {
        try {
            C();
            if (i == null) {
                throw new YYServiceUnboundException("IRoomService YYService is not bound yet");
            }
            f8b f8bVar = (f8b) a.y(f8b.class);
            int i2 = lem.z;
            try {
                dwd.a(h8b.z.z(f8bVar.t5("mgr_room")), b.z.z(f8bVar.t5("mgr_mic")), kcb.z.z(f8bVar.t5("mgr_theme")));
            } catch (Exception e2) {
                tjf.w("RoomService", "initIPC failed ==> ", e2);
            }
        } catch (YYServiceUnboundException e3) {
            tjf.w("YYGlobals", "initRoomIPC ", e3);
        }
    }

    @Deprecated
    public static void q(c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = d;
        if (copyOnWriteArrayList.contains(cVar)) {
            return;
        }
        copyOnWriteArrayList.add(cVar);
    }

    public static void r(a aVar) {
        k.add(aVar);
    }

    public static void s(b bVar) {
        j.add(bVar);
    }

    public static void t(c cVar) {
        CopyOnWriteArrayList copyOnWriteArrayList = e;
        if (copyOnWriteArrayList.contains(cVar)) {
            return;
        }
        copyOnWriteArrayList.add(cVar);
    }
}
\n~~~\n\n## video/like/hk5.java\n~~~java\npackage video.like;

/* loaded from: classes8.dex */
public interface hk5 extends p9b {
    wj5 m(String str);
}
\n~~~\n\n## video/like/y9q.java\n~~~java\npackage video.like;

import androidx.annotation.NonNull;
import java.io.File;
import java.io.FileFilter;

/* loaded from: classes8.dex */
public interface y9q extends p9b {
    t2i c();

    void k(@NonNull File file, FileFilter fileFilter, int i, int i2, String str, String str2, long j, String str3, String str4, sdb sdbVar);

    void z(@NonNull File file, int i, int i2, long j, String str, String str2, sdb sdbVar);
}
\n~~~\n\n## video/like/s7n.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/dhb.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/sp9.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/guj.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/h6a.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/fas.java\n~~~java\npackage video.like;

import android.os.IBinder;

/* loaded from: classes3.dex */
final class fas implements s6n<IBinder> {
    final /* synthetic */ cas z;

    fas(cas casVar) {
        this.z = casVar;
    }

    @Override // video.like.s6n
    public final IBinder z() {
        hbs hbsVar;
        hbsVar = this.z.z;
        return hbsVar;
    }
}
\n~~~\n\n## video/like/hx4.java\n~~~java\npackage video.like;

/* loaded from: classes8.dex */
public interface hx4 {
    public static final String z = "Like-Android/" + fvj.a();
}
\n~~~\n\n## video/like/j6n.java\n~~~java\npackage video.like;

import android.content.Context;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.SystemClock;
import com.yy.iheima.CrashProtectionModule;
import com.yy.iheima.PerformanceMonitorInstaller;
import com.yy.iheima.mock.ProtocolTool;
import com.yy.sdk.titan.NetworkStatExtraInfoManager;
import m.x.common.utils.Utils;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.config.LikeeConfigInitHelperKt;
import sg.bigo.live.manager.live.LiveVideoDispatcher;
import sg.bigo.live.uid.Uid;
import sg.bigo.sdk.network.extra.NetworkReceiver;
import video.like.gip;
import video.like.tip;
import video.like.u92;
import video.like.vbs;

/* loaded from: classes3.dex */
public final class j6n extends com.yy.iheima.startup.w implements vbs.b {

    final class x implements u92.z {
        @Override // video.like.u92.z
        public final boolean z() {
            return false;
        }
    }

    final class y implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            Resources.getSystem().flushLayoutCache();
        }
    }

    final class z implements s6b {
        @Override // video.like.s6b
        public final void z(String str) {
            vbs.D(str);
        }
    }

    @Override // video.like.ln0
    public final void onConfigurationChanged(Configuration configuration) {
        v4d.a(this.z, configuration.locale);
    }

    @Override // video.like.ln0
    public final void onCreate() {
        com.yy.iheima.startup.w.a = System.currentTimeMillis();
        e7e.a = SystemClock.elapsedRealtime();
        boolean z2 = false;
        ibs.z = false;
        w99.z = false;
        w99.y = true;
        a5e.y();
        sg.bigo.live.storage.x.u();
        com.yy.iheima.startup.w.h();
        com.yy.iheima.startup.w.b();
        wh4.v().u();
        LikeeConfigInitHelperKt.u(this.z);
        com.yy.iheima.e.w(this.z, this);
        LiveVideoDispatcher.f(new vxf());
        zv1.u().z(gn0.w());
        dt1.x().y(gn0.w());
        vo2.u(this.z);
        uc0.w(this.z);
        ci0.n(new cl0());
        a(false, true);
        Context applicationContext = this.z.getApplicationContext();
        zip zipVar = new zip();
        tip.z zVar = new tip.z();
        c23 v = NetworkStatExtraInfoManager.v();
        zVar.a(new e3m());
        zVar.u(new zjf());
        zVar.v(new ydf());
        zVar.b(kjp.z());
        zVar.w(zipVar);
        zVar.x(sip.z(Utils.o(gn0.w(), false)));
        zVar.y(v);
        sg.bigo.titan.w.e().g(zVar.z(applicationContext, 3, new g27(), new ei0(), new t31()));
        s7n.y(sp9.class, new tp9(sg.bigo.titan.w.e().f(), zipVar.z()));
        gcn.f(new k6n());
        String str = this.y;
        f(str);
        ew1.c(gn0.w());
        CrashProtectionModule.x();
        vbs.h0(this.z);
        this.z.registerActivityLifecycleCallbacks(com.yy.iheima.startup.w.b);
        PerformanceMonitorInstaller.h(this.z, this);
        e62.w(this.f5817x, new IntentFilter("android.intent.action.LOCALE_CHANGED"), null, null);
        zif.e(false);
        rw7.z();
        w99.z(this.z);
        zcs.c().f();
        th4.v(rh4.x(), rh4.z(), rh4.u());
        gip.z zVar2 = this.u;
        zVar2.z("Step1");
        o3l.c = "socks.like.video";
        if (vo2.a()) {
            o3l.d = "";
            o3l.e = "";
            o3l.f = "";
        } else {
            o3l.d = "182.247.249.113";
            o3l.e = "36.248.20.21";
            o3l.f = "112.29.177.248";
        }
        i33.b();
        i33.v();
        i33.u();
        i33.a();
        hi0.z();
        gnh.x(new rff());
        knh.z(new z());
        NetworkReceiver.w().v(this.z);
        d(str, false);
        io7.w().x(this.z, false);
        zVar2.z("Step2");
        AppExecutors g = AppExecutors.g();
        TaskType taskType = TaskType.BACKGROUND;
        g.a(taskType, new y());
        i(false);
        vbs.V(str);
        v4d.b(this.z);
        com.yy.iheima.startup.w.k();
        if (ibs.z) {
            jg0.z();
        }
        i20.z().x(new ys4());
        yrg.y().x(new k0q());
        yrg.y().z(this.z, str);
        int i = y2l.z;
        ProtocolTool.z.getClass();
        vbs.s(this);
        AppExecutors.g().d(taskType, 3000L, new o95(z2));
        hrp.b();
        u92.u(new x(), ABSettingsConsumer.k3());
        hrp.u("like-app", "ServiceApplication.onCreate(): finish");
    }

    @Override // video.like.ln0
    public final void onTrimMemory(int i) {
    }

    @Override // video.like.vbs.b
    public final void x(Uid uid, Uid uid2) {
        uc0.a();
    }

    @Override // video.like.ln0
    public final void y() {
    }

    @Override // video.like.ln0
    public final void z(Context context) {
        PerformanceMonitorInstaller.m(SystemClock.elapsedRealtime());
        com.yy.iheima.e.d(SystemClock.elapsedRealtime());
    }
}
\n~~~\n\n## video/like/hbs.java\n~~~java\npackage video.like;

import android.content.Context;
import android.os.RemoteException;
import android.text.TextUtils;
import com.ss.android.ttve.common.TEDefine;
import com.yy.sdk.config.AppUserData;
import com.yy.sdk.config.AvatarDeckData;
import com.yy.sdk.config.NetworkData;
import com.yy.sdk.config.SDKUserData;
import com.yy.sdk.config.Taillight;
import com.yy.sdk.config.UserAuthData;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import m.x.common.utils.Utils;
import org.json.JSONObject;
import sg.bigo.live.uid.Uid;
import sg.bigo.sdk.network.proxy.ProxyInfo;
import video.like.dhb;

/* loaded from: classes3.dex */
public final class hbs extends dhb.z {
    public static final /* synthetic */ int d = 0;
    private dga b;
    private String c;
    private d0b u;
    private String v;
    private NetworkData w;

    /* renamed from: x, reason: collision with root package name */
    private AppUserData f14008x;
    private SDKUserData y;
    private Context z;

    public hbs(Context context) {
        this.z = context;
        boolean N = Utils.N(ptk.z());
        this.y = SDKUserData.getInstance(context, N);
        this.f14008x = AppUserData.getInstance(context, N);
        this.w = NetworkData.getInstance(context, N);
        this.v = Utils.o(context, false);
    }

    public final void A(int i, int i2) {
        if (this.u != null) {
            try {
                HashMap hashMap = new HashMap();
                hashMap.put("prev_uid", Uid.from(i).stringValue());
                hashMap.put("curr_uid", Uid.from(i2).stringValue());
                this.u.O4(1, hashMap);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // video.like.dhb
    public final String A5() {
        return sg.bigo.sdk.network.util.y.w(this.z);
    }

    @Override // video.like.dhb
    public final String Ab() {
        return this.f14008x.vkUrlSwitch;
    }

    public final void B(Uid uid, Uid uid2) {
        d0b d0bVar;
        if (uid.isInValid() && uid2.isValid() && (d0bVar = this.u) != null) {
            try {
                d0bVar.O4(2, null);
            } catch (RemoteException unused) {
            }
        }
    }

    @Override // video.like.dhb
    public final void B2(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.middleUrl = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Be() {
        return this.f14008x.weiboUidName;
    }

    public final String C() {
        int[] iArr = this.y.encryptedPasswordMd5;
        if (iArr == null) {
            return null;
        }
        int[] iArr2 = Utils.h;
        if (iArr.length % 2 != 0) {
            throw new IllegalArgumentException("value length should be even.");
        }
        if (iArr2.length != 4) {
            throw new IllegalArgumentException("key length should be 4.");
        }
        int length = iArr.length;
        int[] iArr3 = new int[length];
        int i = iArr2[0];
        int i2 = iArr2[1];
        int i3 = iArr2[2];
        int i4 = iArr2[3];
        for (int i5 = 0; i5 < iArr.length; i5 += 2) {
            int i6 = iArr[i5];
            int i7 = i5 + 1;
            int i8 = iArr[i7];
            int i9 = -957401312;
            for (int i10 = 32; i10 > 0; i10--) {
                i8 -= (((i6 << 4) + i3) ^ (i6 + i9)) ^ ((i6 >>> 5) + i4);
                i6 -= (((i8 << 4) + i) ^ (i8 + i9)) ^ ((i8 >>> 5) + i2);
                i9 += 1640531527;
            }
            iArr3[i5] = i6;
            iArr3[i7] = i8;
        }
        ByteBuffer allocate = ByteBuffer.allocate(length * 4);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.asIntBuffer().put(iArr3);
        return Utils.z(allocate.array());
    }

    @Override // video.like.dhb
    public final byte[] Cf() {
        return this.y.token;
    }

    @Override // video.like.dhb
    public final int D() {
        SDKUserData sDKUserData = this.y;
        int i = sDKUserData.uid;
        int i2 = sDKUserData.visitorUid;
        if (i != 0) {
            return i;
        }
        if (i2 != 0) {
            return i2;
        }
        return 0;
    }

    @Override // video.like.dhb
    public final int D5() {
        return this.f14008x.userLevel;
    }

    @Override // video.like.dhb
    public final int F1() {
        return this.y.clientIp;
    }

    @Override // video.like.dhb
    public final void F6(int i) {
        AppUserData appUserData = this.f14008x;
        appUserData.bindStatus = i;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String G0() throws RemoteException {
        return this.f14008x.anotherEmail;
    }

    public final void H(dga dgaVar) {
        this.b = dgaVar;
    }

    @Override // video.like.dhb
    public final void H2(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.fbUrlSwitch = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String H3() {
        SDKUserData sDKUserData = this.y;
        return sDKUserData == null ? "" : sDKUserData.loginIMSI;
    }

    @Override // video.like.dhb
    public final void H9(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.instagramUrlSwitch = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Hf() {
        return this.f14008x.mRegisterTime;
    }

    @Override // video.like.dhb
    public final void I3(boolean z) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.isPrivateAccount = z;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String I6() {
        return this.f14008x.liveMedal;
    }

    @Override // video.like.dhb
    public final String Ia() {
        return this.f14008x.signature;
    }

    public final void J(d0b d0bVar) {
        this.u = d0bVar;
    }

    @Override // video.like.dhb
    public final byte[] J2() {
        SDKUserData sDKUserData = this.y;
        byte[] bArr = sDKUserData.cookie;
        byte[] bArr2 = sDKUserData.visitorCookie;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        if (bArr2 == null || bArr2.length <= 0) {
            return null;
        }
        return bArr2;
    }

    @Override // video.like.dhb
    public final String J6() {
        return this.f14008x.big_album;
    }

    @Override // video.like.dhb
    public final String J8() {
        return this.f14008x.gender;
    }

    @Override // video.like.dhb
    public final boolean Ja() throws RemoteException {
        return this.f14008x.showProfileAge;
    }

    public final void K(boolean z) {
        SDKUserData sDKUserData = this.y;
        if (sDKUserData.mIsPending != z) {
            sDKUserData.mIsPending = z;
            sDKUserData.save();
        }
    }

    @Override // video.like.dhb
    public final void K4(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.gender = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void Ka(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.fbUidName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final int L2() {
        return this.f14008x.superFollowStatus;
    }

    @Override // video.like.dhb
    public final boolean La() {
        return J2() != null;
    }

    @Override // video.like.dhb
    public final String Ld() {
        return this.f14008x.fbUidName;
    }

    public final void M(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.twUidName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void M5(String str) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.mCoverWebpUrl = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Ma() {
        return this.f14008x.weiboNickName;
    }

    @Override // video.like.dhb
    public final String Me() {
        return this.f14008x.authInfo;
    }

    @Override // video.like.dhb
    public final String Mg() {
        return this.f14008x.vkUidName;
    }

    public final void N(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.twUrlSwitch = str;
        appUserData.save();
    }

    public final void O(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.vkUidName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void Oa(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.bigUrl = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final boolean Ob() throws RemoteException {
        return this.f14008x.isPrivateAccount;
    }

    @Override // video.like.dhb
    public final int P6() {
        return this.f14008x.yyUid;
    }

    public final void Q(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.weiboUidName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void Q3(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.url = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Qc() {
        return this.f14008x.birthday;
    }

    @Override // video.like.dhb
    public final void Qf(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.mCoverBigUrl = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Qg() throws RemoteException {
        return this.f14008x.webp_album;
    }

    public final void S(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.weiboUrlSwitch = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void S1(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.instagramUidName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void T4(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.signature = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Ta() {
        return this.f14008x.youtubeUrlSwitch;
    }

    public final int U() {
        return this.y.shortId;
    }

    @Override // video.like.dhb
    public final List<String> Ud() throws RemoteException {
        return this.f14008x.signatureRKNLinks;
    }

    @Override // video.like.dhb
    public final int V9() {
        return this.f14008x.authType;
    }

    @Override // video.like.dhb
    public final void W3(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.weiboNickName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final Taillight W8() {
        return this.f14008x.taillight;
    }

    @Override // video.like.dhb
    public final AvatarDeckData Wf() {
        return this.f14008x.avatarDeckData;
    }

    public final SDKUserData X() {
        return this.y;
    }

    @Override // video.like.dhb
    public final void X6(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.youtubeUrlSwitch = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String Y4() {
        return this.f14008x.qqNickName;
    }

    @Override // video.like.dhb
    public final String Y6() {
        return this.f14008x.small_album;
    }

    @Override // video.like.dhb
    public final String Y7() {
        return this.f14008x.okUidName;
    }

    @Override // video.like.dhb
    public final boolean Z1() {
        SDKUserData sDKUserData = this.y;
        byte[] bArr = sDKUserData.cookie;
        return bArr == null || Arrays.equals(bArr, sDKUserData.visitorCookie);
    }

    @Override // video.like.dhb
    public final String Z2() {
        AppUserData appUserData = this.f14008x;
        if (appUserData != null) {
            return appUserData.avatarDeck;
        }
        return null;
    }

    @Override // video.like.dhb
    public final void Zb(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.youtubeUidName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String a2() {
        return this.f14008x.twUidName;
    }

    @Override // video.like.dhb
    public final String a5() {
        return this.f14008x.twUrlSwitch;
    }

    @Override // video.like.dhb
    public final void ac(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.small_album = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void b8(long j) {
        AppUserData appUserData = this.f14008x;
        appUserData.phoneNo = j;
        appUserData.save();
    }

    public final String c0() {
        return this.f14008x.userType;
    }

    @Override // video.like.dhb
    public final String c4() throws RemoteException {
        return this.f14008x.videoProducerLevel;
    }

    @Override // video.like.dhb
    public final String c6() {
        return this.f14008x.weiboUrlSwitch;
    }

    @Override // video.like.dhb
    public final String ce() {
        return this.f14008x.instagramUidName;
    }

    @Override // video.like.dhb
    public final String da() {
        return this.f14008x.fbUrlSwitch;
    }

    @Override // video.like.dhb
    public final String de() {
        return this.f14008x.bigUrl;
    }

    @Override // video.like.dhb
    public final void dg(int i) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.weathLevel = i;
        appUserData.save();
    }

    public final void e() {
        Context context = this.z;
        if (context != null) {
            try {
                o5o.y(0, "stat_sdk_config_version", context);
                o5o.y(-1, "stat_sdk_step", context);
                o5o.x(context, "[]");
                hrp.u("StatClient", "clearStatTcpConfig");
            } catch (Exception unused) {
            }
        }
    }

    @Override // video.like.dhb
    public final int e0() {
        return this.y.visitorUid;
    }

    @Override // video.like.dhb
    public final int e2() {
        return this.f14008x.bindStatus;
    }

    @Override // video.like.dhb
    public final void e3(boolean z) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.showProfileGender = z;
        appUserData.save();
    }

    public final void f() {
        this.y.clear();
    }

    @Override // video.like.dhb
    public final void fh(String str) {
        SDKUserData sDKUserData = this.y;
        sDKUserData.loginIMSI = str;
        sDKUserData.save();
    }

    @Override // video.like.dhb
    public final void g2(boolean z) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.monetizationSwitch = z;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void g3(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.vkUrlSwitch = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String getCountryCode() {
        return this.v;
    }

    public final String h() {
        return this.y.extInfo;
    }

    @Override // video.like.dhb
    public final String h5() {
        return this.f14008x.instagramUrlSwitch;
    }

    @Override // video.like.dhb
    public final void h8(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.qqNickName = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final byte[] h9() {
        byte[] bArr = this.y.visitorCookie;
        if (bArr == null || bArr.length <= 0) {
            return null;
        }
        return bArr;
    }

    @Override // video.like.dhb
    public final void he(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.mCoverMidUrl = str;
        appUserData.save();
    }

    public final long i() {
        return this.f14008x.getCurPhone();
    }

    @Override // video.like.dhb
    public final int ia() {
        return this.f14008x.interestBirthYear;
    }

    @Override // video.like.dhb
    public final void ig(String str) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.webp_album = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String j8() {
        return this.f14008x.url;
    }

    @Override // video.like.dhb
    public final String jc() {
        return this.f14008x.mCoverMidUrl;
    }

    public final List<String> k() {
        return this.f14008x.medal;
    }

    @Override // video.like.dhb
    public final String k2() throws RemoteException {
        return this.f14008x.pendantUrl;
    }

    @Override // video.like.dhb
    public final void k6(String str) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.anotherEmail = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final boolean k9() throws RemoteException {
        return this.f14008x.showProfileGender;
    }

    @Override // video.like.dhb
    public final String ka() {
        return this.f14008x.nickName;
    }

    @Override // video.like.dhb
    public final int kf() throws RemoteException {
        return this.f14008x.weathLevel;
    }

    public final NetworkData l() {
        return this.w;
    }

    @Override // video.like.dhb
    public final void l4(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.bigoId = str;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final String l7() {
        return this.f14008x.bigoId;
    }

    @Override // video.like.dhb
    public final boolean la() {
        return this.y.isVisitorServiceValid;
    }

    @Override // video.like.dhb
    public final String m5() {
        return this.f14008x.middleUrl;
    }

    @Override // video.like.dhb
    public final boolean n7() throws RemoteException {
        return this.f14008x.monetizationSwitch;
    }

    @Override // video.like.dhb
    public final String na() {
        return this.f14008x.mChatBubbleJson;
    }

    @Override // video.like.dhb
    public final String name() {
        return this.y.name;
    }

    public final String o() throws RemoteException {
        return this.f14008x.mCoverWebpUrl;
    }

    @Override // video.like.dhb
    public final UserAuthData o6() {
        return this.f14008x.userAuthData;
    }

    @Override // video.like.dhb
    public final boolean o7() {
        String str = this.f14008x.christmasInfo;
        if (str == null) {
            return false;
        }
        try {
            return new JSONObject(str).optInt("xmas", 0) > 0;
        } catch (Exception unused) {
            return false;
        }
    }

    @Override // video.like.dhb
    public final String oa() throws RemoteException {
        return l95.y(this.z);
    }

    public final boolean p() {
        return this.y.mIsPending;
    }

    @Override // video.like.dhb
    public final String p8() {
        return this.f14008x.okUrlSwitch;
    }

    @Override // video.like.dhb
    public final void p9(int i) {
        AppUserData appUserData = this.f14008x;
        appUserData.interestBirthYear = i;
        appUserData.save();
    }

    public final boolean q() throws RemoteException {
        return this.f14008x.profileAdSwitch;
    }

    @Override // video.like.dhb
    public final void q2(String str) {
        this.v = str;
        if (this.b != null) {
            if (TextUtils.isEmpty(this.c)) {
                if (!TextUtils.isEmpty(str)) {
                    this.b.z();
                }
            } else if (!this.c.equals(this.v)) {
                this.b.z();
            }
        }
        this.c = this.v;
    }

    @Override // video.like.dhb
    public final void q6(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.big_album = str;
        appUserData.save();
    }

    public final String s() {
        return this.f14008x.location;
    }

    @Override // video.like.dhb
    public final void s7(boolean z) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.profileAdSwitch = z;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final ProxyInfo sa() throws RemoteException {
        if (o3l.a().h() || o3l.a().m()) {
            return o3l.a().e();
        }
        return null;
    }

    @Override // video.like.dhb
    public final long sc() {
        return this.f14008x.phoneNo;
    }

    @Override // video.like.dhb
    public final void setNickName(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.nickName = str;
        appUserData.save();
    }

    public final int t() {
        return this.y.loginTS;
    }

    @Override // video.like.dhb
    public final String t2() {
        return this.f14008x.mid_album;
    }

    @Override // video.like.dhb
    public final void t9(boolean z) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.showProfileAge = z;
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void tg(long j) {
        AppUserData appUserData = this.f14008x;
        appUserData.updateCurPhone(j);
        appUserData.save();
    }

    @Override // video.like.dhb
    public final void u5(String str) {
        AppUserData appUserData = this.f14008x;
        appUserData.mid_album = str;
        appUserData.save();
    }

    public final void v() {
        this.f14008x.clear();
    }

    @Override // video.like.dhb
    public final void v9(String str) {
        int[] iArr = null;
        SDKUserData sDKUserData = this.y;
        if (str == null) {
            sDKUserData.encryptedPasswordMd5 = null;
        } else {
            byte[] G = Utils.G(str);
            if (G != null) {
                if (G.length % 4 != 0) {
                    throw new IllegalArgumentException("byte array length should be a multiple of 4.");
                }
                iArr = new int[G.length / 4];
                ByteBuffer.wrap(G).order(ByteOrder.LITTLE_ENDIAN).asIntBuffer().get(iArr);
            }
            int[] iArr2 = Utils.h;
            if (iArr.length % 2 != 0) {
                throw new IllegalArgumentException("value length should be even.");
            }
            if (iArr2.length != 4) {
                throw new IllegalArgumentException("key length should be 4.");
            }
            int[] iArr3 = new int[iArr.length];
            int i = iArr2[0];
            int i2 = iArr2[1];
            int i3 = iArr2[2];
            int i4 = iArr2[3];
            for (int i5 = 0; i5 < iArr.length; i5 += 2) {
                int i6 = iArr[i5];
                int i7 = i5 + 1;
                int i8 = iArr[i7];
                int i9 = 0;
                for (int i10 = 32; i10 > 0; i10--) {
                    i9 -= 1640531527;
                    i6 += (((i8 << 4) + i) ^ (i8 + i9)) ^ ((i8 >>> 5) + i2);
                    i8 += (((i6 << 4) + i3) ^ (i6 + i9)) ^ ((i6 >>> 5) + i4);
                }
                iArr3[i5] = i6;
                iArr3[i7] = i8;
            }
            sDKUserData.encryptedPasswordMd5 = iArr3;
        }
        sDKUserData.save();
    }

    public final String x() {
        return this.f14008x.mCoverBigUrl;
    }

    @Override // video.like.dhb
    public final byte x1() {
        return this.y.status;
    }

    @Override // video.like.dhb
    public final void xf(ArrayList arrayList) throws RemoteException {
        AppUserData appUserData = this.f14008x;
        appUserData.signatureRKNLinks = arrayList;
        appUserData.save();
    }

    public final AppUserData y() {
        return this.f14008x;
    }

    @Override // video.like.dhb
    public final String ya() throws RemoteException {
        try {
            return (this.w.toString() + "\n\n") + this.y.toString();
        } catch (Throwable unused) {
            return TEDefine.FACE_BEAUTY_NULL;
        }
    }

    @Override // video.like.dhb
    public final String z7() {
        return this.f14008x.youtubeUidName;
    }
}
\n~~~\n\n## video/like/z5a.java\n~~~java\npackage video.like;

import android.content.Context;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import sg.bigo.live.produce.record.RecorderInputFragment;
import sg.bigo.proxy.HttpClient;
import sg.bigo.proxy.Proxy;
import sg.bigo.titan.antiban.OwUrl;
import sg.bigo.titan.y;
import video.like.fk3;
import video.like.hk3;
import video.like.k3c;
import video.like.t2i;
import video.like.t99;
import video.like.voa;

/* loaded from: classes6.dex */
public final class z5a extends y.C1237y implements b4a, hk3.z {

    @NonNull
    private final uip a;

    @NonNull
    private final hjp b;

    @NonNull
    private final f27 c;

    @NonNull
    di0 d;
    boolean u;
    private k3c v;
    private f3l w;

    /* renamed from: x, reason: collision with root package name */
    private final v f21626x;
    private final w y = new w();
    private final u4a z;

    private static class v {
        private final u4a y;
        private volatile ojp z = null;

        public v(u4a u4aVar) {
            this.y = u4aVar;
        }

        static ojp z(v vVar) {
            if (vVar.z == null) {
                synchronized (vVar) {
                    try {
                        if (vVar.z == null) {
                            ((zip) vVar.y).getClass();
                            vVar.z = new ojp(ptk.x(ptk.z()) ? sg.bigo.live.monitor.z.x().w() : null);
                        }
                    } finally {
                    }
                }
            }
            return vVar.z;
        }
    }

    private final class w {
        private t2i b;
        private t2i d;
        private String z = "";
        boolean y = false;

        /* renamed from: x, reason: collision with root package name */
        int f21627x = 5;
        int w = 5;
        qm3 v = null;
        final ml5 u = new ml5();
        private final Object a = new Object();
        private final Object c = new Object();

        w() {
        }

        /* JADX WARN: Removed duplicated region for block: B:23:0x0048 A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:7:0x000b, B:9:0x0016, B:11:0x001e, B:14:0x0029, B:16:0x002d, B:17:0x0032, B:19:0x0035, B:21:0x003d, B:23:0x0048, B:28:0x005e, B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006d, B:36:0x0071, B:38:0x0079, B:40:0x0086, B:42:0x008b, B:43:0x009c, B:44:0x009e, B:48:0x00a2, B:49:0x00a4, B:58:0x00ab, B:62:0x00ae, B:63:0x009a, B:51:0x00a5, B:52:0x00a7, B:46:0x009f, B:47:0x00a1), top: B:6:0x000b, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0062 A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:7:0x000b, B:9:0x0016, B:11:0x001e, B:14:0x0029, B:16:0x002d, B:17:0x0032, B:19:0x0035, B:21:0x003d, B:23:0x0048, B:28:0x005e, B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006d, B:36:0x0071, B:38:0x0079, B:40:0x0086, B:42:0x008b, B:43:0x009c, B:44:0x009e, B:48:0x00a2, B:49:0x00a4, B:58:0x00ab, B:62:0x00ae, B:63:0x009a, B:51:0x00a5, B:52:0x00a7, B:46:0x009f, B:47:0x00a1), top: B:6:0x000b, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:33:0x0069 A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:7:0x000b, B:9:0x0016, B:11:0x001e, B:14:0x0029, B:16:0x002d, B:17:0x0032, B:19:0x0035, B:21:0x003d, B:23:0x0048, B:28:0x005e, B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006d, B:36:0x0071, B:38:0x0079, B:40:0x0086, B:42:0x008b, B:43:0x009c, B:44:0x009e, B:48:0x00a2, B:49:0x00a4, B:58:0x00ab, B:62:0x00ae, B:63:0x009a, B:51:0x00a5, B:52:0x00a7, B:46:0x009f, B:47:0x00a1), top: B:6:0x000b, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x0071 A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:7:0x000b, B:9:0x0016, B:11:0x001e, B:14:0x0029, B:16:0x002d, B:17:0x0032, B:19:0x0035, B:21:0x003d, B:23:0x0048, B:28:0x005e, B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006d, B:36:0x0071, B:38:0x0079, B:40:0x0086, B:42:0x008b, B:43:0x009c, B:44:0x009e, B:48:0x00a2, B:49:0x00a4, B:58:0x00ab, B:62:0x00ae, B:63:0x009a, B:51:0x00a5, B:52:0x00a7, B:46:0x009f, B:47:0x00a1), top: B:6:0x000b, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x0086 A[Catch: all -> 0x00af, TryCatch #2 {all -> 0x00af, blocks: (B:7:0x000b, B:9:0x0016, B:11:0x001e, B:14:0x0029, B:16:0x002d, B:17:0x0032, B:19:0x0035, B:21:0x003d, B:23:0x0048, B:28:0x005e, B:30:0x0062, B:31:0x0065, B:33:0x0069, B:34:0x006d, B:36:0x0071, B:38:0x0079, B:40:0x0086, B:42:0x008b, B:43:0x009c, B:44:0x009e, B:48:0x00a2, B:49:0x00a4, B:58:0x00ab, B:62:0x00ae, B:63:0x009a, B:51:0x00a5, B:52:0x00a7, B:46:0x009f, B:47:0x00a1), top: B:6:0x000b, inners: #0, #1 }] */
        /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:66:0x005c  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void w(String str) {
            boolean z;
            String[] split;
            int i;
            if (this.z.equals(str)) {
                return;
            }
            this.z = str;
            try {
                String[] split2 = str.split("\\|");
                int i2 = 0;
                boolean z2 = true;
                if (split2.length > 0 && !split2[0].isEmpty()) {
                    boolean z3 = Integer.parseInt(split2[0]) != 0;
                    if (this.y != z3) {
                        this.y = z3;
                        z = true;
                        if (split2.length > 1 && !split2[1].isEmpty()) {
                            split = split2[1].split(",");
                            if (split.length <= 1) {
                                int parseInt = Integer.parseInt(split[0]);
                                i = Integer.parseInt(split[1]);
                                if (parseInt >= 0) {
                                    i2 = parseInt;
                                }
                                if (i <= 0) {
                                    i = 1;
                                }
                            } else {
                                i = 5;
                                i2 = 5;
                            }
                            if (this.f21627x != i2) {
                                this.f21627x = i2;
                                z = true;
                            }
                            if (this.w != i) {
                                this.w = i;
                                if (split2.length > 2 && !split2[2].isEmpty()) {
                                    this.u.j(Integer.parseInt(split2[2]));
                                }
                                if (z2) {
                                    if (this.y) {
                                        this.v = new qm3(this.f21627x, this.w, TimeUnit.SECONDS);
                                    } else {
                                        this.v = null;
                                    }
                                    synchronized (this.a) {
                                        this.b = null;
                                    }
                                    synchronized (this.c) {
                                        this.d = null;
                                    }
                                    return;
                                }
                                return;
                            }
                        }
                        z2 = z;
                        if (split2.length > 2) {
                            this.u.j(Integer.parseInt(split2[2]));
                        }
                        if (z2) {
                        }
                    }
                }
                z = false;
                if (split2.length > 1) {
                    split = split2[1].split(",");
                    if (split.length <= 1) {
                    }
                    if (this.f21627x != i2) {
                    }
                    if (this.w != i) {
                    }
                }
                z2 = z;
                if (split2.length > 2) {
                }
                if (z2) {
                }
            } catch (Throwable unused) {
                sg.bigo.titan.x.u().e("HttpImpl", "parse http config fail: " + str);
            }
        }

        public final t2i x(fk3 fk3Var, boolean z) {
            LinkedList linkedList;
            t2i.z x2 = ot1.x(fk3Var);
            z5a z5aVar = z5a.this;
            if (z) {
                ((zip) z5aVar.z).getClass();
                linkedList = new LinkedList();
                linkedList.add(new c4a());
                linkedList.add(new d6a());
            } else {
                ((zip) z5aVar.z).getClass();
                linkedList = new LinkedList();
                linkedList.add(new d6a());
                linkedList.add(new c4a());
                linkedList.add(new e9a());
            }
            ((zip) z5aVar.z).getClass();
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(new z7a());
            if (linkedList.size() > 0) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    x2.z((k3c) it.next());
                }
            }
            if (z5aVar.u && z5aVar.v != null) {
                x2.z(z5aVar.v);
            }
            if (linkedList2.size() > 0) {
                Iterator it2 = linkedList2.iterator();
                while (it2.hasNext()) {
                    x2.y((k3c) it2.next());
                }
            }
            ((sg.bigo.titan.z) z5aVar.c).getClass();
            int i = gn0.u;
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            x2.u(20000L, timeUnit);
            x2.Y(20000L, timeUnit);
            x2.d0(20000L, timeUnit);
            x2.c(this.u);
            qm3 qm3Var = this.v;
            if (qm3Var != null) {
                x2.a(qm3Var);
            }
            return new t2i(x2);
        }

        public final t2i y() {
            t2i t2iVar;
            synchronized (this.a) {
                try {
                    if (this.b == null) {
                        fk3.z zVar = new fk3.z();
                        zVar.c();
                        zVar.b();
                        zVar.x();
                        zVar.w();
                        zVar.u();
                        this.b = x(zVar.z(), false);
                    }
                    t2iVar = this.b;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t2iVar;
        }

        public final t2i z() {
            t2i t2iVar;
            synchronized (this.c) {
                try {
                    if (this.d == null) {
                        this.d = x(new fk3(), true);
                    }
                    t2iVar = this.d;
                } catch (Throwable th) {
                    throw th;
                }
            }
            return t2iVar;
        }
    }

    final class x implements gsa {
        x() {
        }

        @Override // video.like.gsa
        public final void onStateChange(int i) {
            if (i == 1) {
                int D = ((ijp) z5a.this.b).D();
                sg.bigo.titan.x.u().d("HttpImpl", "HttpDnsCache linkdStatChange, ip: " + D);
                c5a.f().h(D);
            }
        }
    }

    final class y implements k3c {
        y() {
        }

        @Override // video.like.k3c
        public final m8m intercept(k3c.z zVar) throws IOException {
            ed0 z = ((vip) z5a.this.a).z();
            return z != null ? z.b().intercept(zVar) : zVar.proceed(zVar.request());
        }
    }

    final class z implements n5b {
        z() {
        }

        @Override // video.like.n5b
        public final int A1() {
            z5a z5aVar = z5a.this;
            if (z5aVar.w == null) {
                return 0;
            }
            ((k3l) z5aVar.w).getClass();
            return u3l.f().b();
        }

        @Override // video.like.n5b
        @Nullable
        public final Pair<m8m, IOException> B1(@NonNull HashMap<String, String> hashMap, @NonNull l4m l4mVar, k3c.z zVar, @Nullable r57 r57Var) {
            HttpClient createHttpClient;
            z5a z5aVar = z5a.this;
            if (z5aVar.w == null) {
                return null;
            }
            ((k3l) z5aVar.w).getClass();
            u3l f = u3l.f();
            f.getClass();
            String str = hashMap.get("__cfg_ext_type");
            String str2 = "1".equals(str) ? "1" : "2";
            IOException iOException = null;
            if (ewd.y()) {
                synchronized (f.w) {
                    try {
                        if (f.w.containsKey(str2)) {
                            createHttpClient = f.w.get(str2);
                        } else {
                            createHttpClient = Proxy.createHttpClient(0, new HashMap(), "", RecorderInputFragment.RECORD_DURATION_30, 20);
                            synchronized (f.w) {
                                f.w.put(str2, createHttpClient);
                            }
                        }
                    } finally {
                    }
                }
            } else {
                createHttpClient = null;
            }
            if (createHttpClient == null) {
                u3l.d.LogE("PR-ProxyWrapper", "get client fail");
                return null;
            }
            String str3 = "1";
            if ("22".equals(str)) {
                str3 = "2";
            } else if ("23".equals(str)) {
                str3 = "3";
            }
            hashMap.put("__cfg_http_ver", str3);
            n8m f2 = new g3l(createHttpClient, hashMap, l4mVar, 30, zVar, r57Var).f();
            m8m m8mVar = f2.y;
            IOException iOException2 = f2.f16468x;
            if (iOException2 != null) {
                iOException = iOException2;
            } else {
                int i = f2.z;
                if (i == 1) {
                    iOException = new SocketTimeoutException("proxy req timeout! when");
                } else if (i != 0) {
                    iOException = new InterruptedIOException("proxy req fail!");
                }
            }
            return new Pair<>(m8mVar, iOException);
        }

        @Override // video.like.n5b
        public final boolean C1(String str) {
            z5a z5aVar = z5a.this;
            return z5aVar.w != null && ((k3l) z5aVar.w).b(str);
        }

        @Override // video.like.n5b
        public final q3l D1(String str) {
            z5a z5aVar = z5a.this;
            if (z5aVar.w != null) {
                return ((k3l) z5aVar.w).d(str);
            }
            return null;
        }

        @Override // video.like.n5b
        public final boolean isEnable() {
            z5a z5aVar = z5a.this;
            if (z5aVar.w != null) {
                ((k3l) z5aVar.w).getClass();
                if (u3l.f().h()) {
                    return true;
                }
            }
            return false;
        }

        @Override // video.like.n5b
        @NonNull
        public final String j() {
            z5a z5aVar = z5a.this;
            if (z5aVar.w == null) {
                return "";
            }
            ((k3l) z5aVar.w).getClass();
            return u3l.f().u();
        }

        @Override // video.like.n5b
        public final ArrayList z(String str) {
            z5a z5aVar = z5a.this;
            if (z5aVar.w != null) {
                return ((k3l) z5aVar.w).c(str);
            }
            return null;
        }
    }

    public z5a(@NonNull uip uipVar, @NonNull di0 di0Var, @NonNull u4a u4aVar, @NonNull f27 f27Var, @NonNull d3m d3mVar, @NonNull Context context, @NonNull sg.bigo.titan.y yVar, @NonNull hjp hjpVar, boolean z2) {
        ed0 z3;
        z zVar = null;
        this.w = null;
        this.v = null;
        this.z = u4aVar;
        this.d = di0Var;
        this.c = f27Var;
        this.a = uipVar;
        this.b = hjpVar;
        this.u = z2;
        yVar.P1(this);
        v vVar = new v(u4aVar);
        this.f21626x = vVar;
        t99.z zVar2 = new t99.z();
        ((sg.bigo.titan.z) f27Var).getClass();
        int i = gn0.u;
        zVar2.z.f19048x = !false;
        zip zipVar = (zip) u4aVar;
        new s36(zipVar.z());
        zVar2.z.getClass();
        gx4 gx4Var = new gx4();
        l0a l0aVar = new l0a(zipVar.z());
        t99 t99Var = zVar2.z;
        t99Var.b = gx4Var;
        t99Var.c = l0aVar;
        qjf.v(new ikf());
        k36 k36Var = new k36(u4aVar, f27Var);
        l36 l36Var = new l36(u4aVar);
        t99 t99Var2 = zVar2.z;
        t99Var2.d = k36Var;
        t99Var2.f = l36Var;
        t99Var2.e = k36Var.z();
        zipVar.getClass();
        zVar2.z.y = hx4.z;
        u4aVar.getClass();
        jln jlnVar = new jln();
        if (z2) {
            zVar = new z();
            this.v = new y();
        }
        pt1 pt1Var = new pt1(u4aVar, d3mVar, uipVar);
        zVar2.z.a = pt1Var;
        zVar2.z.g = pt1Var;
        zVar2.z.v = c9a.x();
        zVar2.z.u = jlnVar;
        zVar2.z.w = new yc3(f27Var);
        zVar2.z.i = b6a.x();
        zVar2.z.j = zVar;
        zVar2.z.h = pt1Var;
        zVar2.z.k = v.z(vVar);
        Context applicationContext = context.getApplicationContext();
        t99 t99Var3 = zVar2.z;
        t99Var3.z = applicationContext;
        ot1.y(t99Var3);
        if (!z2 || (z3 = ((vip) uipVar).z()) == null) {
            return;
        }
        this.w = z3.j();
        hk3 config = z3.config();
        di0Var.getClass();
        config.N1(48, this);
    }

    public final t2i J() {
        return this.y.z();
    }

    public final void K() {
        this.z.getClass();
    }

    public final t2i L() {
        return this.y.y();
    }

    public final t2i M(@NonNull ol3 ol3Var) {
        fk3.z zVar = new fk3.z();
        ol3Var.getClass();
        zVar.e(null);
        if (!ol3Var.d()) {
            zVar.w();
        }
        if (!ol3Var.j()) {
            zVar.c();
        }
        if (!ol3Var.c()) {
            zVar.x();
        }
        if (!ol3Var.h()) {
            zVar.b();
        }
        if (!ol3Var.g()) {
            zVar.a();
        }
        if (!ol3Var.f()) {
            zVar.u();
        }
        if (!ol3Var.i()) {
            zVar.z.e = false;
        }
        if (!ol3Var.e()) {
            zVar.z.f = false;
        }
        return this.y.x(zVar.z(), false);
    }

    @Override // sg.bigo.titan.y.C1237y, sg.bigo.titan.y.z
    public final void a(@Nullable ubn ubnVar) {
        if (ubnVar != null) {
            this.y.w(((kjp) ubnVar).y(VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_MEDIACODEC));
        }
    }

    @Override // video.like.hk3.z
    public final void n() {
        ed0 z2 = ((vip) this.a).z();
        if (z2 != null) {
            hk3 config = z2.config();
            this.d.getClass();
            Map<String, OwUrl> Z = config.Z(48);
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, OwUrl> entry : Z.entrySet()) {
                OwUrl value = entry.getValue();
                voa.z zVar = new voa.z(value.getUrl(), value.getDfDomain());
                zVar.f20112x = value.getExternalClient();
                zVar.w = value.getDfMode();
                zVar.v = value.getTlsConfName();
                hashMap.put(entry.getKey(), zVar);
            }
            rp9.v(hashMap);
        }
    }

    @Override // sg.bigo.titan.y.C1237y, sg.bigo.titan.y.z
    public final void q(int i) {
        ed0 z2;
        qtd w2;
        uip uipVar = this.a;
        if (i == 2 && (w2 = ((vip) uipVar).w()) != null) {
            w2.v(new x());
        }
        if (this.w == null && i == 4 && (z2 = ((vip) uipVar).z()) != null) {
            this.w = z2.j();
            hk3 config = z2.config();
            this.d.getClass();
            config.N1(48, this);
        }
    }

    @Override // video.like.hk3.z
    public final void r(int i) {
        n();
    }

    @Override // sg.bigo.titan.y.C1237y, sg.bigo.titan.y.z
    public final void s(boolean z2) {
        sg.bigo.bigohttp.stat.v.z().getClass();
        sg.bigo.bigohttp.stat.v.u(z2);
    }

    public final Object s0() {
        return v.z(this.f21626x).z();
    }
}
\n~~~\n\n## video/like/iuj.java\n~~~java\npackage video.like;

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
\n~~~\n\n## video/like/zxf.java\n~~~java\npackage video.like;

import android.app.Application;
import android.content.Context;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.ContentFrameLayout;
import androidx.appcompat.widget.FitWindowsLinearLayout;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.widget.ViewStubCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.legacy.widget.Space;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import androidx.work.WorkManager;
import androidx.work.z;
import com.android.installreferrer.api.InstallReferrerClient;
import com.google.android.material.appbar.AppBarLayout;
import com.opensource.svgaplayer.control.BigoSvgaView;
import com.refresh.MaterialRefreshLayout;
import com.yy.iheima.CrashProtectionModule;
import com.yy.iheima.MyApplication;
import com.yy.iheima.PerformanceMonitorInstaller;
import com.yy.iheima.ThirdPartAwakeComponent;
import com.yy.iheima.image.avatar.YYAvatar;
import com.yy.iheima.lifecycle.LiveAudioPlaybackCycle;
import com.yy.iheima.local.likecache.VideoLikedCache;
import com.yy.iheima.widget.DotView;
import com.yy.iheima.widget.HWSafeTextView;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import com.yy.sdk.titan.NetworkStatExtraInfoManager;
import com.yysdk.mobile.venus.VenusLogCallback;
import java.io.File;
import java.io.IOException;
import java.lang.Thread;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.task.HandlerDelegate;
import m.x.common.utils.Utils;
import m.x.common.utils.deeplink.DeeplinkSource;
import m.x.common.utils.location.LocationInfo;
import sg.bigo.abtest.AgeSexSelectLocalAB;
import sg.bigo.abtest.AutoPlayVideoLocalAB;
import sg.bigo.abtest.DauPromoteGuideLocalAB;
import sg.bigo.abtest.DetailUserGuideOptLocalAB;
import sg.bigo.abtest.InterestExpBangladesh;
import sg.bigo.abtest.InterestExpMiddleEase;
import sg.bigo.abtest.PopularUserGuideOptLocalAB;
import sg.bigo.abtest.ReChooseInterestPortraitAB;
import sg.bigo.apm.plugins.boot.y;
import sg.bigo.asyncinflate.AsyncInflateManager;
import sg.bigo.compress.CompressFactory;
import sg.bigo.compress.SDKLog;
import sg.bigo.compress.zip.ZipDecompressor;
import sg.bigo.compress.zstd.TarZstdDecompressor;
import sg.bigo.core.apicache.GsonHelper;
import sg.bigo.core.pref.MultiprocessSharedPreferences;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.DeepLinkActivity;
import sg.bigo.live.albumtools.AllAlbumPicFragment;
import sg.bigo.live.bigostat.info.shortvideo.LikeRecordStatReporter;
import sg.bigo.live.community.mediashare.livetab.LiveGlobalButton;
import sg.bigo.live.community.mediashare.staggeredgridview.view.ScaleImageView;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.config.ABSettingsDelegate;
import sg.bigo.live.config.CloudSettingsDelegate;
import sg.bigo.live.config.LikeeConfigInitHelperKt;
import sg.bigo.live.config.SettingGroupHelper;
import sg.bigo.live.filetransfer.ext.muti.utils.DownloadSwitcher;
import sg.bigo.live.image.WebpCoverImageView;
import sg.bigo.live.image.YYImageView;
import sg.bigo.live.image.YYNormalImageView;
import sg.bigo.live.manager.live.LiveVideoDispatcher;
import sg.bigo.live.manager.video.GAIDGetter;
import sg.bigo.live.model.live.LiveMediaPresetter;
import sg.bigo.live.model.live.floatwindow.FloatWindowController;
import sg.bigo.live.model.live.mystical.MysticalManager;
import sg.bigo.live.model.liveapi.multilineapi.z;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.utils.VisitorOperationCache;
import sg.bigo.live.wealthlevel.WealthLevelManager;
import sg.bigo.live.web.nimbus.NimbusSDKInitHelper;
import sg.bigo.live.widget.AutoResizeTextView;
import sg.bigo.live.widget.HackViewPager;
import sg.bigo.live.widget.HollowTextView;
import sg.bigo.live.widget.PagerSlidingTabStrip;
import sg.bigo.mmkv.wrapper.SingleMMKVSharedPreferences;
import sg.bigo.nerv.ABKey;
import sg.bigo.nerv.ChanType;
import sg.bigo.nerv.ConnectionPoolConfig;
import sg.bigo.sdk.blivestat.GNStatReportWrapper;
import sg.bigo.sdk.network.extra.NetworkReceiver;
import sg.bigo.titan.nerv.ConnectionType;
import sg.bigo.titan.nerv.z;
import sg.bigo.web.WebViewSDK;
import video.like.anh.x;
import video.like.bmb;
import video.like.csr;
import video.like.dyj;
import video.like.gip;
import video.like.l4m;
import video.like.rh4;
import video.like.tip;
import video.like.vbs;
import video.like.zxf;

/* loaded from: classes3.dex */
public final class zxf extends com.yy.iheima.startup.w implements vbs.b, y.x {
    private static String h;
    public static final /* synthetic */ int i = 0;
    private boolean e = false;
    private err f = new err(3);
    private boolean g = false;

    final class a implements vbs.c {
        @Override // video.like.vbs.c
        public final void onYYServiceBound(boolean z) {
            try {
                chb E = vbs.E();
                int i = ABSettingsConsumer.n4;
                E.Kd(ABSettingsDelegate.INSTANCE.isSupportPartial());
            } catch (Exception unused) {
            }
        }
    }

    final class b implements Runnable {
        final /* synthetic */ Context z;

        b(Context context) {
            this.z = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Context context = this.z;
            zxf.this.getClass();
            try {
                long[] c = e3o.c();
                rx7.j(context);
                e3o.d("FirebaseApp", c);
                PerformanceMonitorInstaller.i(SystemClock.uptimeMillis() - c[0]);
            } catch (Exception e) {
                hrp.w("like-app", "failed to init firebase", e);
            }
        }
    }

    final class c implements ue2 {
        @Override // video.like.ue2
        public final void onFailure(ge2 ge2Var, IOException iOException) {
        }

        @Override // video.like.ue2
        public final void onResponse(ge2 ge2Var, m8m m8mVar) throws IOException {
        }
    }

    final class d implements Runnable {
        final /* synthetic */ Context z;

        d(Context context) {
            this.z = context;
        }

        @Override // java.lang.Runnable
        public final void run() {
            hrp.u("LOG", "xlog so load");
            dlh.w0().getClass();
            fwd.z();
            boolean w = sg.bigo.asyncinflate.y.w();
            Context context = this.z;
            if (w) {
                sg.bigo.asyncinflate.y.z.getClass();
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    ts3 ts3Var = new ts3(context, C2433R.style.hb);
                    new LinearLayout(ts3Var);
                    new ViewStub(ts3Var);
                    new FrameLayout(ts3Var);
                    new FitWindowsLinearLayout(ts3Var);
                    new ViewStubCompat(ts3Var, null);
                    new ContentFrameLayout(ts3Var);
                    new AppCompatTextView(ts3Var);
                    new HackViewPager(ts3Var);
                    new View(ts3Var);
                    new PagerSlidingTabStrip(ts3Var);
                    new ViewPager2(ts3Var);
                    new LiveGlobalButton(ts3Var, null, 0, 6, null);
                    new AppCompatImageView(ts3Var);
                    new BigoSvgaView(ts3Var);
                    new DotView(ts3Var);
                    new AppBarLayout(ts3Var);
                    new Toolbar(ts3Var);
                    new RelativeLayout(ts3Var);
                    new Space(ts3Var);
                    new MaterialRefreshLayout(ts3Var);
                    new ConstraintLayout(ts3Var);
                    new TextView(ts3Var);
                    new RecyclerView(ts3Var);
                    new HollowTextView(ts3Var);
                    new HWSafeTextView(ts3Var);
                    new ImageView(ts3Var);
                    new android.widget.Space(ts3Var);
                    new AutoResizeTextView(ts3Var);
                } catch (Exception e) {
                    eva.z(e, "preInitForLaunchView error:", "AsyncInflateBiz");
                }
            }
            nn0.y(context);
            ezp.x(context);
        }
    }

    final class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            b3o b3oVar = b3o.z;
            b3o.x("initddHeif", new eq3(zxf.this, 6));
        }
    }

    final class f implements Thread.UncaughtExceptionHandler {
        @Override // java.lang.Thread.UncaughtExceptionHandler
        public final void uncaughtException(Thread thread, Throwable th) {
            me0.x();
            AppExecutors.g().a(TaskType.BACKGROUND, new dyj.v());
        }
    }

    final class g implements VisitorOperationCache.y {
        @Override // sg.bigo.live.utils.VisitorOperationCache.y
        public final void z(int i, Context context) {
            sg.bigo.live.login.b.N(i, context);
        }
    }

    final class u implements jcn {
        u() {
        }

        @Override // video.like.jcn
        public final void z(ArrayList arrayList) {
            zxf.p(zxf.this);
            DownloadSwitcher.x(ABSettingsDelegate.INSTANCE.getDownloadStraegyConfig());
            p41 p41Var = p41.z;
            p41.v();
            p41.a();
            p41.c(false);
            uc6.x();
            jvk.z();
        }
    }

    final class v implements Runnable {
        v() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            Application context = ((com.yy.iheima.startup.w) zxf.this).z;
            sg.bigo.asyncinflate.y.z.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                ts3 ts3Var = new ts3(context, C2433R.style.hb);
                new WebpCoverImageView(ts3Var);
                new YYAvatar(ts3Var);
                new YYNormalImageView(ts3Var);
                new YYImageView(ts3Var);
                new ScaleImageView(ts3Var);
            } catch (Exception e) {
                eva.z(e, "preInitForFrescoView error:", "AsyncInflateBiz");
            }
        }
    }

    final class w extends wkf {
        @Override // video.like.wkf
        public final void y(@NonNull String str, @NonNull String str2, @NonNull Throwable th) {
            tjf.x(str, str2);
        }

        @Override // video.like.wkf
        public final void z(@NonNull String str, @NonNull String str2) {
            tjf.x(str, str2);
        }
    }

    final class x implements jcn {
        @Override // video.like.jcn
        public final void z(ArrayList arrayList) {
            sg.bigo.titan.w.e().l();
        }
    }

    final class y implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            int i = ABSettingsConsumer.n4;
            vbs.i0(ABSettingsDelegate.INSTANCE.getYYServiceAsyncSwitch() == 1);
            vbs.B();
        }
    }

    final class z extends nx6 {
        @Override // video.like.nx6
        protected final void v() {
            ljp.n().j();
        }
    }

    public static void C() {
        if (DownloadSwitcher.z() != 2) {
            return;
        }
        String[] strArr = {"https://img.like.video/asia_live/4h2/2wSKgg.png", "https://videosnap.like.video/asia_live/4h2/2wSKgg.png"};
        for (int i2 = 0; i2 < 2; i2++) {
            ((sp9) s7n.z(sp9.class)).d().z(new l4m.z().e(strArr[i2]).y()).h(new c());
        }
    }

    public static String E() {
        return h;
    }

    private static void N() {
        HashMap<ABKey, String> hashMap = new HashMap<>();
        ABKey aBKey = ABKey.SPEED_ESTIMATE_TYPE;
        StringBuilder sb = new StringBuilder("");
        ABSettingsDelegate aBSettingsDelegate = ABSettingsDelegate.INSTANCE;
        sb.append(aBSettingsDelegate.getNervSpdEstimateMode());
        hashMap.put(aBKey, sb.toString());
        hashMap.put(ABKey.DOWNLOAD_CONF, "" + aBSettingsDelegate.getNervDownloadConfig());
        hashMap.put(ABKey.UPLOAD_CONF, "" + aBSettingsDelegate.getNervUploadConfig());
        hashMap.put(ABKey.CHAN_SPEC_CONF, aBSettingsDelegate.getNervChanSpecConf());
        hashMap.put(ABKey.CHAN_SPEC_TASKPARAMS, aBSettingsDelegate.getNervChanSpecTaskParams());
        hashMap.put(ABKey.CACHE_EXPIRE_TS, "" + aBSettingsDelegate.getNervCacheExpireTs());
        hashMap.put(ABKey.PLAY_CHAN_NUM, "" + aBSettingsDelegate.getNervPlayChanNum());
        hashMap.put(ABKey.DOWNLOAD_VIDEO_CONF, "" + aBSettingsDelegate.getNervDownloadVideoConfig());
        hashMap.put(ABKey.UPLOAD_VIDEO_CONF, "" + aBSettingsDelegate.getNervUploadVideoConfig());
        hashMap.put(ABKey.DOWNLOAD_SMALL_CONF, "" + aBSettingsDelegate.getNervDownloadSmallConfig());
        hashMap.put(ABKey.UPLOAD_SMALL_CONF, "" + aBSettingsDelegate.getNervUploadSmallConfig());
        hashMap.put(ABKey.DOWNLOAD_LARGE_CONF, "" + aBSettingsDelegate.getNervDownloadLargeConfig());
        hashMap.put(ABKey.UPLOAD_LARGE_CONF, "" + aBSettingsDelegate.getNervUploadLargeConfig());
        hashMap.put(ABKey.THEAD_CONF, "" + aBSettingsDelegate.getNervThreadConfig());
        hashMap.put(ABKey.IDENTIYY_CONF, aBSettingsDelegate.getNervFilterIdentityConf());
        hashMap.put(ABKey.ACK_SEND_CONF, "" + aBSettingsDelegate.getAckSendStrategySwitch());
        hashMap.put(ABKey.BWESAMPLE_REPORT, "" + aBSettingsDelegate.getBwesampleFlag());
        hashMap.put(ABKey.BWESAMPLE_MODE, "" + aBSettingsDelegate.getBwesampleMode());
        hashMap.put(ABKey.PIECE_SAMPLE_MODE, "" + aBSettingsDelegate.getPiecesampleMode());
        hashMap.put(ABKey.VIDEO_COMPATIBILITY_MODE_CONF, "" + aBSettingsDelegate.getVideoModeStrategySwitch());
        hashMap.put(ABKey.VIDEO_UPLOAD_PRIORITY_CONF, "" + aBSettingsDelegate.getVideoUploadPriorityConf());
        hashMap.put(ABKey.PLAYING_VIDEO_FLUSH_CONF, "" + aBSettingsDelegate.getPlayingVideoFlushConf());
        hashMap.put(ABKey.CLEAR_REVBUF_WHEN_CONNECTION_IDEL, "" + aBSettingsDelegate.getNervClearRcvBufConnIdelSwitch());
        hashMap.put(ABKey.VIDEO_LEVEL_SWITCH_STRATEGY_CONF, "" + ABSettingsConsumer.i1());
        hashMap.put(ABKey.OVERRIDE_TIMEOUT_IP_THRESHOLD, "" + aBSettingsDelegate.getNervDownOverrideTimeoutIpThreshold());
        hashMap.put(ABKey.STAT_CHANNEL_CONF, aBSettingsDelegate.getStatChannelConf());
        hashMap.put(ABKey.ENABLE_REGET_TOKEN_PUSH, aBSettingsDelegate.getNervEnableRegetTokenPush());
        hashMap.put(ABKey.NEW_DECODE_ESTIMATE, "" + aBSettingsDelegate.newDecodeEstimate());
        hashMap.put(ABKey.LIKEE_LEVEL_MASK, "" + aBSettingsDelegate.likeeLevelMask());
        hashMap.put(ABKey.RES_THRESHOLD_CHECK, "" + aBSettingsDelegate.resThresholdCheck());
        hashMap.put(ABKey.SHORT_VIDEO_ABR, SettingGroupHelper.u());
        for (Map.Entry<ABKey, String> entry : hashMap.entrySet()) {
        }
        dlh.w0().i0(hashMap);
        String nervDownPingInterval = ABSettingsDelegate.INSTANCE.getNervDownPingInterval();
        if (!TextUtils.isEmpty(nervDownPingInterval)) {
            try {
                dlh.w0().z(ChanType.DOWNLOAD, new ConnectionPoolConfig(5, 90, 10, true, Integer.parseInt(nervDownPingInterval)));
            } catch (Exception unused) {
            }
        }
        HashMap hashMap2 = new HashMap();
        ABSettingsDelegate aBSettingsDelegate2 = ABSettingsDelegate.INSTANCE;
        hashMap2.put("target>filetransfer.entry>ewma.spicklevelmode", Long.valueOf(aBSettingsDelegate2.getPicklevelMode()));
        hashMap2.put("target>filetransfer.entry>report.speedmode", Long.valueOf(aBSettingsDelegate2.getBwEstimateMode()));
        hashMap2.put("target>filetransfer.entry>report.bweside", Long.valueOf(aBSettingsDelegate2.getBweSide()));
        hashMap2.put("target>filetransfer.entry>report.avgspeed", Long.valueOf(aBSettingsDelegate2.getAvgSpeed()));
        hashMap2.put("target>filetransfer.entry>report.use264", Long.valueOf(aBSettingsDelegate2.getUse264()));
        hashMap2.put("target>filetransfer.entry>picklevelindependent", Long.valueOf(aBSettingsDelegate2.getPicklevelindependent()));
        hashMap2.put("target>filetransfer.entry>play.own", Long.valueOf(aBSettingsDelegate2.getPlayOwn()));
        hashMap2.put("target>filetransfer.entry>decode.mode", Long.valueOf(aBSettingsDelegate2.getDecodeMode()));
        hashMap2.put("target>filetransfer.entry>report.bwedef", Long.valueOf(aBSettingsDelegate2.getBweDef()));
        hashMap2.put("target>filetransfer.entry>report.limitlevel", Long.valueOf(aBSettingsDelegate2.getLimitReslevel()));
        hashMap2.put("target>filetransfer.entry>abrparam", Long.valueOf(aBSettingsDelegate2.getAbrParam()));
        et7.w(hashMap2);
        chb E = vbs.E();
        if (E != null) {
            try {
                E.Kd(aBSettingsDelegate2.isSupportPartial());
            } catch (Exception unused2) {
            }
        } else {
            vbs.t(new a());
        }
        ABSettingsDelegate aBSettingsDelegate3 = ABSettingsDelegate.INSTANCE;
        n1l.w(aBSettingsDelegate3.isSupportPartial());
        n1l.v(aBSettingsDelegate3.getTraceUriConfig());
    }

    public static void n(zxf zxfVar) {
        e62.w(zxfVar.f5817x, new IntentFilter("android.intent.action.LOCALE_CHANGED"), null, null);
    }

    public static void o(zxf zxfVar, hv9 hv9Var) {
        if (zxfVar.e) {
            return;
        }
        int v2 = hv9Var.v();
        if ((v2 & 8) == 8 || (v2 & 4) == 4) {
            zxfVar.e = true;
            sg.bigo.sdk.blivestat.u.H().getClass();
            new GNStatReportWrapper().putData("heif_error", v2 + "").reportDefer("0501073");
        }
    }

    static /* bridge */ /* synthetic */ void p(zxf zxfVar) {
        zxfVar.getClass();
        N();
    }

    public final void B() {
        pcp pcpVar;
        int i2 = 1;
        p5e.z(new csr.z());
        lxd.j().g(DeepLinkActivity.class.getName());
        lxd.j().h(new fzf());
        lxd.j().h(new n51());
        lxd.j().h(new sxh());
        lxd.j().h(new LiveAudioPlaybackCycle());
        d6b d6bVar = (d6b) gw1.y(d6b.class);
        if (d6bVar != null) {
            d6bVar.b();
        }
        c();
        GsonHelper.w(VideoSimpleItem.class, new VideoSimpleItem.VideoGsonAdapter());
        com.yy.iheima.h.z(new f());
        b3o b3oVar = b3o.z;
        b3o.x("markUIProcessInit", new e7());
        int i3 = Build.VERSION.SDK_INT;
        if (i3 == 27) {
            this.z.registerActivityLifecycleCallbacks(new rxp());
        }
        gip.z zVar = this.u;
        zVar.z("Step3");
        i(true);
        com.yy.iheima.startup.w.e();
        r9q.b();
        sb2.z();
        if (ibs.z) {
            jg0.z();
        }
        yrg.y().x(new k0q());
        yrg.y().z(this.z, this.y);
        VideoLikedCache videoLikedCache = VideoLikedCache.z;
        VideoLikedCache.v(true);
        bo0.z();
        AppExecutors.g().a(TaskType.BACKGROUND, new f7());
        VisitorOperationCache.x(new g());
        s7e.y(new o6e());
        d6b d6bVar2 = (d6b) gw1.y(d6b.class);
        if (d6bVar2 != null) {
            d6bVar2.y();
            d6bVar2.z();
        }
        anh c2 = anh.c();
        c2.getClass();
        AppExecutors.g().a(TaskType.BACKGROUND, c2.new x());
        if (d6bVar2 != null) {
            qdp.v(new t75(d6bVar2, 3), d6bVar2.d());
        }
        zVar.z("create");
        if (ibs.z && i3 >= 28) {
            HashSet<Integer> hashSet = Utils.f;
            try {
                Class.forName("android.content.pm.PackageParser$Package").getDeclaredConstructor(String.class).setAccessible(true);
            } catch (Exception unused) {
            }
            try {
                Class<?> cls = Class.forName("android.app.ActivityThread");
                Method declaredMethod = cls.getDeclaredMethod("currentActivityThread", null);
                declaredMethod.setAccessible(true);
                Object invoke = declaredMethod.invoke(null, null);
                Field declaredField = cls.getDeclaredField("mHiddenApiWarningShown");
                declaredField.setAccessible(true);
                declaredField.setBoolean(invoke, true);
            } catch (Exception unused2) {
            }
        }
        int i4 = fj1.v;
        int i5 = a8m.z;
        o04.v(new ys4());
        le6 le6Var = le6.z;
        i.f();
        xkf.w(j.z);
        this.z.registerActivityLifecycleCallbacks(new z());
        AppExecutors.g().d(TaskType.IO, 300000L, new d7(i2));
        if (com.yy.iheima.l.u.z(this.z).a()) {
            LikeRecordStatReporter.reportWebViewLocked();
        }
        int i6 = kj3.f15344x;
        qzk.v();
        pv callBack = new pv();
        Intrinsics.checkParameterIsNotNull(callBack, "callBack");
        qzk.w(callBack);
        ys4 callBack2 = new ys4();
        Intrinsics.checkParameterIsNotNull(callBack2, "callBack");
        SDKLog.w(callBack2);
        ZipDecompressor decompress = new ZipDecompressor();
        Intrinsics.checkParameterIsNotNull(decompress, "decompress");
        CompressFactory compressFactory = CompressFactory.INSTANCE;
        compressFactory.addDecompressor(decompress);
        TarZstdDecompressor decompress2 = new TarZstdDecompressor();
        Intrinsics.checkParameterIsNotNull(decompress2, "decompress");
        compressFactory.addDecompressor(decompress2);
        yu1.z();
        sg.bigo.live.bigostat.info.stat.b.l().p();
        ThirdPartAwakeComponent.z.getClass();
        AppExecutors g2 = AppExecutors.g();
        TaskType taskType = TaskType.BACKGROUND;
        pcpVar = ThirdPartAwakeComponent.c;
        g2.d(taskType, 60000L, pcpVar);
        sg.bigo.asyncinflate.y.z.getClass();
        AsyncInflateManager.u.getClass();
        AsyncInflateManager.y.z().a(new sg.bigo.asyncinflate.z());
    }

    public final void D() {
        hrp.u("java_crash_catch", "install ? true");
        com.yy.iheima.a.y(this.z);
    }

    public final void F() {
        bm0.w().v(this.z);
    }

    public final void G() {
        vo2.u(this.z);
        ci0.n(new cl0());
        new cgq();
    }

    public final void H() {
        d(this.y, true);
        io7.w().x(this.z, true);
        gyh v2 = gyh.v();
        xvh xvhVar = xvh.z;
        v2.a();
        gyh.v().b();
        uk0.a(new byf());
        MyApplication myApplication = this.z;
        synchronized (com.yy.iheima.startup.w.class) {
            bmb.z.getClass();
            if (bmb.z.z() != null) {
                bmb.z.z().D(myApplication);
            }
        }
        final d6b d6bVar = (d6b) gw1.y(d6b.class);
        if (d6bVar != null) {
            rh4.y().post(new Runnable() { // from class: com.yy.iheima.startup.x
                @Override // java.lang.Runnable
                public final void run() {
                    zxf zxfVar = zxf.this;
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.intent.action.USER_PRESENT");
                    intentFilter.addAction("android.intent.action.SCREEN_ON");
                    intentFilter.addAction("android.intent.action.SCREEN_OFF");
                    zxfVar.z.registerReceiver(new f(d6bVar), intentFilter, null, rh4.y());
                }
            });
            d6bVar.w();
        }
    }

    public final void I() {
        MyApplication myApplication;
        if (((Boolean) mgn.z("v_app_status", "KEY_APP_INSTALL_REPORT", Boolean.FALSE, 4)).booleanValue() || (myApplication = this.z) == null) {
            return;
        }
        try {
            InstallReferrerClient build = InstallReferrerClient.newBuilder(myApplication).build();
            Intrinsics.checkNotNullExpressionValue(build, "build(...)");
            build.startConnection(new kzb(build));
            int i2 = o35.f16799x;
            o35.w(DeeplinkSource.GP_INSTALL_REFER);
        } catch (Throwable th) {
            t9.v("getInstallRefferrer exception ", "InstallReferrerHelper", th);
        }
    }

    public final void J() {
        String str = "";
        rwr.z().getClass();
        try {
            WebViewSDK webViewSDK = WebViewSDK.INSTANC;
            webViewSDK.setDebug(false);
            webViewSDK.setReporter(new t23());
            c3m c3mVar = new c3m();
            String b2 = fvj.b();
            if (b2 == null) {
                b2 = "";
            }
            c3mVar.f11761x = b2;
            LocationInfo v2 = zif.v(gn0.w());
            if (v2 != null) {
                String str2 = v2.longitude + "," + v2.latitude;
                if (str2 == null) {
                    str2 = "";
                }
                c3mVar.u = str2;
            }
            String str3 = Build.MODEL;
            if (str3 != null) {
                str = str3;
            }
            c3mVar.v = str;
            c3mVar.z = "Like";
            c3mVar.a = new qwr();
            webViewSDK.setReportConfig(c3mVar);
            webViewSDK.setWebkitLogger(new qyr());
            CloudSettingsDelegate cloudSettingsDelegate = CloudSettingsDelegate.INSTANCE;
            webViewSDK.setEnableStatisticInject(cloudSettingsDelegate.getHtmlInjectEnabled());
            if (cloudSettingsDelegate.getBigoHttpClientEnabled() && sg.bigo.titan.w.e().f() != null) {
                int i2 = xxr.y;
                webViewSDK.setOkHttpClient(xxr.y(((z5a) sg.bigo.titan.w.e().f()).L()));
            }
            vnc.u().d();
            vnc.u().x(cwr.z());
            vnc.u().y(new pwr());
        } catch (Exception e2) {
            hrp.x("WebSDKInitHelper", e2.toString());
        }
        NimbusSDKInitHelper.z.x(this.z);
    }

    public final void K(Context context) {
        long seconds;
        long j;
        kjp.z().x(new rip());
        tip.z zVar = new tip.z();
        zip zipVar = new zip();
        c23 v2 = NetworkStatExtraInfoManager.v();
        zVar.a(new e3m());
        zVar.u(new zjf());
        zVar.v(new ydf());
        zVar.b(kjp.z());
        zVar.w(zipVar);
        byte b2 = (byte) 4;
        File externalCacheDir = this.z.getExternalCacheDir();
        if (externalCacheDir == null) {
            externalCacheDir = this.z.getCacheDir();
        }
        String str = externalCacheDir.getAbsolutePath() + "/nerv-cache";
        h = str;
        if (m2r.h0(yco.y()) <= 8.0d) {
            seconds = TimeUnit.HOURS.toSeconds(1L);
            j = AllAlbumPicFragment.MAX_VIDEO_SIZE;
        } else {
            seconds = TimeUnit.HOURS.toSeconds(4L);
            j = 104857600;
        }
        z.C1236z c1236z = new z.C1236z(str, !gn0.b());
        c1236z.w(b2);
        c1236z.x(j, seconds);
        c1236z.y(ConnectionType.DOWNLOAD, new sg.bigo.titan.nerv.y(5));
        zVar.z.e = c1236z.z();
        zVar.x(sip.z(Utils.o(gn0.w(), false)));
        zVar.y(v2);
        sg.bigo.titan.w.e().g(zVar.z(context, 2, new g27(), new ei0(), new t31()));
        s7n.y(sp9.class, new tp9(sg.bigo.titan.w.e().f(), zipVar.z()));
        gcn.f(new x());
    }

    public final void L() {
        try {
            wkf.w(new w(2));
            z.C0115z c0115z = new z.C0115z();
            c0115z.m(new g77(0, 2, 2L, TimeUnit.MINUTES, new LinkedBlockingQueue(), new wxf()));
            c0115z.n(g77.z(new xxf()));
            androidx.work.z zVar = new androidx.work.z(c0115z);
            jxn.z.v(this.z, zVar, this.y);
            WorkManager.v(this.z, zVar);
        } catch (Exception e2) {
            com.yy.iheima.h.c(e2, false, null);
        }
    }

    public final void M() {
        vbs.h0(this.z);
        vbs.V(this.y);
        b3o b3oVar = b3o.z;
        b3o.x(" YYGlobals.bound", new y());
    }

    @Override // video.like.ln0
    public final void onConfigurationChanged(Configuration configuration) {
        v4d.a(this.z, configuration.locale);
        if (PerformanceMonitorInstaller.d()) {
            zl5.i();
            sg.bigo.live.imchat.videomanager.z.y0();
            ovh.w();
            eei.k();
        }
    }

    @Override // video.like.ln0
    public final void onCreate() {
        gip.x().v();
        gip.z zVar = this.u;
        zVar.z("Step0");
        long currentTimeMillis = System.currentTimeMillis();
        com.yy.iheima.startup.w.a = currentTimeMillis;
        e7e.h = currentTimeMillis;
        e7e.a = SystemClock.elapsedRealtime();
        ibs.z = false;
        boolean z2 = true;
        w99.z = true;
        w99.y = false;
        a5e.y();
        sg.bigo.live.pref.x.z();
        s5d s5dVar = s5d.z;
        s5dVar.x();
        s5dVar.w();
        s5dVar.z(new fbn());
        s5dVar.z(new od3());
        s5dVar.z(new n());
        s5d.v();
        h3o.x(this.z, this);
        h3o.w();
        if (Utils.S(this.y)) {
            WealthLevelManager wealthLevelManager = WealthLevelManager.z;
            wealthLevelManager.getClass();
            ea9.z(wealthLevelManager);
            MysticalManager mysticalManager = MysticalManager.z;
            mysticalManager.getClass();
            ea9.z(mysticalManager);
        }
        von.y().v(new ayf());
        CrashProtectionModule.x();
        this.z.registerActivityLifecycleCallbacks(com.yy.iheima.startup.w.b);
        this.z.registerActivityLifecycleCallbacks(new sg.bigo.live.monitor.y());
        if ("Huawei".equalsIgnoreCase(Build.MANUFACTURER)) {
            qef.z(this.z);
        }
        b3o b3oVar = b3o.z;
        b3o.x("register-local-change-receiver", new m03(this, 3));
        SystemClock.elapsedRealtime();
        ru3.c(new FloatWindowController());
        yar yarVar = new yar();
        i72 i72Var = new i72();
        int i2 = lem.z;
        boolean z3 = ibs.z;
        cwd.y = 48;
        cwd.z = z3;
        cwd.f12088x = "";
        dwd.c(ru3.x(), new a2q(yarVar, i72Var));
        LiveMediaPresetter.b();
        aef.z = new cyf(this);
        VenusLogCallback.setVenusLogCallback(new dyf());
        zdf.z = new eyf();
        zcs.c().f();
        zVar.z("Step1");
        o3l.c = "socks.like.video";
        if (vo2.a()) {
            o3l.d = "";
            o3l.e = "";
            o3l.f = "";
        } else {
            o3l.d = "182.247.249.113";
            o3l.e = "36.248.20.21";
            o3l.f = "112.29.177.248";
        }
        i33.b();
        i33.v();
        i33.u();
        i33.a();
        hi0.z();
        gnh.x(new rff());
        knh.z(null);
        NetworkReceiver.w().v(this.z);
        zVar.z("Step2");
        this.w.z(vcs.w());
        com.yy.iheima.startup.w.j(new e());
        b3o.x("FinalizeDaemonOptimize-init", new qw7());
        vbs.s(this);
        vbs.t(new vbs.c() { // from class: video.like.uxf
            @Override // video.like.vbs.c
            public final void onYYServiceBound(boolean z4) {
                zxf.this.getClass();
                n9i.y();
                LikeeConfigInitHelperKt.c();
                gcn.g();
            }
        });
        AppExecutors.g().d(TaskType.BACKGROUND, 3000L, new o95(z2));
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.f.x();
        h3o.v();
        PerformanceMonitorInstaller.l(SystemClock.elapsedRealtime() - elapsedRealtime);
        PerformanceMonitorInstaller.k();
        zVar.z("finish");
        hrp.u("like-app", "MainApplication.onCreate(): finish");
    }

    @Override // video.like.ln0
    public final void onTrimMemory(int i2) {
        if (PerformanceMonitorInstaller.d() && !this.g) {
            this.g = true;
            qdp.v(new q75(this, 3), 15000L);
            this.w.y(i2);
            if (t9b.c().isValid()) {
                fbk.V0(i2);
                zya h2 = z.C1011z.h();
                if (h2 == null || !z.C1011z.b()) {
                    return;
                }
                h2.o(i2);
            }
        }
    }

    public final void q() {
        try {
            long[] c2 = e3o.c();
            com.facebook.nativeload.y.y(this.z, ryl.y);
            e3o.d("NativeLoader", c2);
            long[] c3 = e3o.c();
            MyApplication myApplication = this.z;
            mm8.x(myApplication, eqb.y(myApplication, this.w));
            PerformanceMonitorInstaller.j(SystemClock.uptimeMillis() - c3[0]);
            e3o.d("Fresco_initialize", c3);
            if (sg.bigo.asyncinflate.y.w()) {
                rh4.y().post(new v());
            }
        } catch (RuntimeException e2) {
            tjf.x("like-app", "fresco initialize error " + e2);
        }
    }

    public final void r() {
        long[] c2 = e3o.c();
        ozj.v().u();
        int i2 = GAIDGetter.v;
        int i3 = com.yy.iheima.deeplink.s2s.z.y;
        HandlerDelegate.y().u(new tb9());
        o35.y();
        e3o.d("PartialConfigHelper_init", c2);
        long[] c3 = e3o.c();
        String b2 = v4d.b(this.z);
        if (!TextUtils.equals(b2, "") && vl0.z() == 0) {
            enf.y().u(b2);
        }
        e3o.d("setDefaultLanguage", c3);
    }

    public final void s() {
        kqd kqdVar;
        kqd kqdVar2;
        kqd kqdVar3;
        kqd kqdVar4;
        kqd kqdVar5;
        kqd kqdVar6;
        e3o.d("LocalABManager", e3o.c());
        hrp.u("like-app", "initConfigManager");
        kff w2 = kff.w(gn0.w());
        ArrayList arrayList = new ArrayList();
        try {
            AutoPlayVideoLocalAB.f6710x.getClass();
            arrayList.add((lff) AutoPlayVideoLocalAB.v.getValue());
            DauPromoteGuideLocalAB.f6712x.getClass();
            kqdVar = DauPromoteGuideLocalAB.v;
            arrayList.add((lff) kqdVar.getValue());
            PopularUserGuideOptLocalAB.f6718x.getClass();
            kqdVar2 = PopularUserGuideOptLocalAB.v;
            arrayList.add((lff) kqdVar2.getValue());
            DetailUserGuideOptLocalAB.f6713x.getClass();
            kqdVar3 = DetailUserGuideOptLocalAB.v;
            arrayList.add((lff) kqdVar3.getValue());
            AgeSexSelectLocalAB.f6709x.getClass();
            arrayList.add((lff) AgeSexSelectLocalAB.v.getValue());
            InterestExpMiddleEase.f6715x.getClass();
            kqdVar4 = InterestExpMiddleEase.u;
            arrayList.add((InterestExpMiddleEase) kqdVar4.getValue());
            InterestExpBangladesh.f6714x.getClass();
            kqdVar5 = InterestExpBangladesh.u;
            arrayList.add((InterestExpBangladesh) kqdVar5.getValue());
            ReChooseInterestPortraitAB.f6719x.getClass();
            kqdVar6 = ReChooseInterestPortraitAB.u;
            arrayList.add((ReChooseInterestPortraitAB) kqdVar6.getValue());
        } catch (Exception e2) {
            com.facebook.appevents.q.z(e2, "makeLocalModelList error:", "ABTestModule");
        }
        w2.a(arrayList);
        AppExecutors.g().b(TaskType.BACKGROUND, new m(0), new d2m());
        long[] c2 = e3o.c();
        LiveVideoDispatcher.f(new vxf());
        LiveVideoDispatcher.a1(ABSettingsConsumer.Z());
        N();
        e3o.d("updateNervConfig", c2);
        gcn.f(new u());
    }

    @Override // video.like.vbs.b
    public final void x(Uid uid, Uid uid2) {
        SingleMMKVSharedPreferences.w.y("login_sharepref").edit().clear().apply();
        bmb.z.getClass();
        if (bmb.z.z() != null) {
            bmb.z.z().n().reset();
        }
        sg.bigo.live.produce.publish.i0.z().clearAllMission();
        SharedPreferences z2 = MultiprocessSharedPreferences.z("kk_global_pref");
        z2.edit().putString("key_video_logs_tab_url", "").apply();
        z2.edit().remove("key_4d_demo_new_version").remove("key_ma_demo_new_version").apply();
        try {
            gmm.z();
        } catch (Exception unused) {
        }
        sg.bigo.live.setting.n0.b().v();
        w73.a().c(2, 10, 18, 27);
        t9g.a().w();
        ddg.a().y();
        sg.bigo.live.pref.z.x().H.x();
        sg.bigo.live.pref.z.x().H.a(0L);
        sg.bigo.live.pref.z.x().F.a(false);
        t9b.u().g();
        jvk.z();
        uc0.a();
        com.yy.iheima.startup.m.z(uid, uid2, new yxf(0));
    }

    @Override // video.like.ln0
    public final void y() {
        this.w.x(vcs.w());
    }

    @Override // video.like.ln0
    public final void z(Context context) {
        this.f.y(new b(context));
        rh4.y().post(new d(context));
        sg.bigo.live.pref.z.o(context);
        com.yy.iheima.l.u.z(context).u();
        x53.y(true);
        cj0.y(true);
        PerformanceMonitorInstaller.m(SystemClock.elapsedRealtime());
        com.yy.iheima.e.d(SystemClock.elapsedRealtime());
        sg.bigo.apm.plugins.boot.y.p(this);
    }
}
\n~~~\n\n## video/like/x9q.java\n~~~java\npackage video.like;

import androidx.annotation.NonNull;
import java.io.File;

/* loaded from: classes8.dex */
public interface x9q extends p9b {
    void e(int i, int i2, @NonNull File file, rdb rdbVar);

    void h(int i, int i2, @NonNull File file, rdb rdbVar);

    t2i u();
}
\n~~~\n\n## com/yy/iheima/e.java\n~~~java\npackage com.yy.iheima;

import android.app.Activity;
import android.app.Application;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteFullException;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.WindowManager;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.imagepipeline.request.ImageRequest;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.volcengine.effectone.editorui.crop.EditorVideoCropFragment;
import com.yy.iheima.startup.MainActivity;
import com.yy.iheima.util.FeedbackManagerKt;
import com.yy.iheima.util.FeedbackType;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import com.yysdk.mobile.vpsdk.cutme.CutMePhotoTimelineManager;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;
import sg.bigo.apm.plugins.crash.data.JavaCrash;
import sg.bigo.core.pref.MultiprocessSharedPreferences;
import sg.bigo.live.anr.IMOAnrFeatManager;
import sg.bigo.live.bigostat.info.stat.SessionHolder;
import sg.bigo.live.bigostat.info.videowalker.VideoWalkerStat;
import sg.bigo.live.community.mediashare.puller.s0;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.home.tab.EMainTab;
import sg.bigo.live.home.tab.MainBizKt;
import sg.bigo.live.image.webp.WebpImageView;
import sg.bigo.live.manager.setting.ISettingManager;
import sg.bigo.live.manager.statistic.IStatisticManager;
import sg.bigo.live.model.live.LiveVideoShowActivity;
import sg.bigo.live.model.liveapi.multilineapi.MultiLineEndReason;
import sg.bigo.live.model.liveapi.multilineapi.z;
import sg.bigo.live.produce.publish.dynamicfeature.PublishViewHelper;
import sg.bigo.live.produce.record.dynamic.RecordDFManager;
import sg.bigo.live.produce.record.helper.RecordWarehouse;
import sg.bigo.live.web.WebPageActivity;
import sg.bigo.mmkv.wrapper.SingleMMKVSharedPreferences;
import video.like.af1;
import video.like.bkr;
import video.like.bo0;
import video.like.cd2;
import video.like.cqb;
import video.like.dd6;
import video.like.dn0;
import video.like.e7e;
import video.like.evf;
import video.like.f43;
import video.like.fb8;
import video.like.fbk;
import video.like.fz3;
import video.like.gga;
import video.like.gn0;
import video.like.gqb;
import video.like.gtk;
import video.like.guk;
import video.like.gw1;
import video.like.hrp;
import video.like.hx4;
import video.like.ivr;
import video.like.iz3;
import video.like.j4b;
import video.like.jzg;
import video.like.l48;
import video.like.l62;
import video.like.l9o;
import video.like.lkf;
import video.like.ln0;
import video.like.ls6;
import video.like.ltk;
import video.like.m1b;
import video.like.mgn;
import video.like.myr;
import video.like.qe6;
import video.like.r9q;
import video.like.ru3;
import video.like.s04;
import video.like.s23;
import video.like.s7n;
import video.like.t2i;
import video.like.t4;
import video.like.t9b;
import video.like.tjf;
import video.like.tz3;
import video.like.uc0;
import video.like.uq4;
import video.like.v5d;
import video.like.w04;
import video.like.w82;
import video.like.w99;
import video.like.wer;
import video.like.ww3;
import video.like.x9q;
import video.like.y9q;
import video.like.yco;
import video.like.ys4;
import video.like.z9a;
import video.like.zcm;
import video.like.zya;

/* loaded from: classes3.dex */
public final class e {
    private static final HashMap u = new HashMap();
    public static volatile boolean v = false;
    public static volatile long w = -1;

    /* renamed from: x, reason: collision with root package name */
    private static Uri f5678x;
    private static long y;
    private static long z;

    final class y implements fz3.z {
        final /* synthetic */ boolean z;

        y(boolean z) {
            this.z = z;
        }

        @Override // video.like.fz3.z
        public final void v(Map<String, String> map) {
            if (this.z) {
                tjf.x("CrashReportModuleInstaller", "[DDAI] reportSysExitInfo" + map);
                w82.y().getClass();
                w82.u("05010199901", map);
            }
        }

        @Override // video.like.fz3.z
        public final void w(int i, @Nullable Throwable th, @NonNull HashMap hashMap) {
            e.u(i, th, hashMap);
        }

        @Override // video.like.fz3.z
        public final void x(String crashThreadName, HashMap map) {
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(crashThreadName, "crashThreadName");
            t4.u.getClass();
            if (t4.y.x()) {
                t4.y.z().d(crashThreadName);
            }
        }

        @Override // video.like.fz3.z
        public final void y(HashMap hashMap) {
            e.c(hashMap);
        }

        @Override // video.like.fz3.z
        public final void z(Thread thread, Throwable throwable) {
            Intrinsics.checkNotNullParameter(thread, "thread");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
        }
    }

    final class z implements gga {
        @Override // video.like.gga
        public final t2i getOkHttpClient() {
            return (r9q.a() == 0 && r9q.u()) ? ((x9q) s7n.z(x9q.class)).u() : (r9q.a() == 0 || !r9q.v()) ? ((x9q) s7n.z(x9q.class)).u() : ((y9q) s7n.z(y9q.class)).c();
        }

        @Override // video.like.gga
        public final long getUid() {
            return lkf.y().x();
        }

        @Override // video.like.gga
        @Nullable
        public final Boolean y() {
            try {
                return uc0.y();
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // video.like.gga
        public final byte[] z() {
            return lkf.y().z();
        }
    }

    public static void a(af1 af1Var) {
        HashMap hashMap = new HashMap();
        if (af1Var instanceof JavaCrash) {
            u(0, ((JavaCrash) af1Var).h(), hashMap);
        } else if (af1Var instanceof sg.bigo.apm.plugins.crash.data.z) {
            u(2, null, hashMap);
        }
        af1Var.u(hashMap);
    }

    public static void b(WebView webView) {
        String valueOf;
        try {
            valueOf = webView.getResources().getResourceEntryName(webView.getId());
        } catch (Resources.NotFoundException unused) {
            valueOf = String.valueOf(webView.getId());
        }
        u.remove(Integer.toHexString(System.identityHashCode(webView)) + EditorVideoCropFragment.FORWARD_SPLASH + valueOf);
    }

    public static void c(Map<String, String> params) {
        if (params == null) {
            return;
        }
        IMOAnrFeatManager iMOAnrFeatManager = IMOAnrFeatManager.z;
        IMOAnrFeatManager.u(params);
        try {
            sg.bigo.live.pref.z.h().x0().b();
        } catch (Throwable unused) {
            tjf.x("CrashReportModuleInstaller", "set startup web protect flag failed");
        }
        FeedbackManagerKt.x(FeedbackType.ANR);
        try {
            z9a z9aVar = (z9a) gw1.y(z9a.class);
            JSONArray L = z9aVar != null ? z9aVar.L() : null;
            if (L != null) {
                params.put("ad_dump_info", L.toString());
            }
        } catch (Exception e) {
            tjf.x("CrashReportModuleInstaller", e.getMessage());
        }
        try {
            z9a z9aVar2 = (z9a) gw1.y(z9a.class);
            Map<String, String> I = z9aVar2 != null ? z9aVar2.I() : null;
            if (I != null && I.size() > 0) {
                params.putAll(I);
            }
        } catch (Exception e2) {
            tjf.x("CrashReportModuleInstaller", e2.getMessage());
        }
        params.put("crashed", String.valueOf(v));
        w82.y().getClass();
        w82.u("0501072", params);
        Intrinsics.checkNotNullParameter(params, "params");
        PerformanceMonitorInstaller.n(5);
    }

    public static final void d(long j) {
        z = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0316, code lost:
    
        if (r3.y(r7) != false) goto L103;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v87, types: [video.like.j4b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void u(int i, Throwable th, HashMap hashMap) {
        String str;
        jzg m2;
        ?? r2;
        v = true;
        if (w99.z) {
            FeedbackManagerKt.x(FeedbackType.CRASH);
            try {
                sg.bigo.live.pref.z.h().x0().b();
            } catch (Throwable unused) {
                tjf.x("CrashReportModuleInstaller", "set startup web protect flag failed");
            }
        }
        if (i == 0) {
            if (!bo0.z()) {
                PerformanceMonitorInstaller.n(3);
            }
            if (th != null) {
                String w2 = sg.bigo.crashreporter.y.w(th.getStackTrace());
                if (!TextUtils.isEmpty(w2) && (w2.contains("at android.view.HardwareRenderer") || w2.contains("at android.view.ThreadedRenderer"))) {
                    int i2 = gn0.u;
                    SharedPreferences y2 = SingleMMKVSharedPreferences.w.y("device_setting");
                    try {
                        HashMap hashMap2 = new HashMap();
                        hashMap2.put(zcm.z(), Boolean.toString(true));
                        y2.edit().putString("hrc2", new JSONObject(hashMap2).toString()).apply();
                    } catch (Exception unused2) {
                    }
                }
            }
            if (th instanceof WindowManager.BadTokenException) {
                hashMap.put("window_hook_err", CrashProtectionModule.f5659x);
            }
            if (th instanceof SecurityException) {
                hashMap.put("binder_interface_name", "IStatisticManager name:" + IStatisticManager.class.getName() + " ISettingManager name:" + ISettingManager.class.getName());
            }
            if ((th instanceof OutOfMemoryError) && th != null) {
                String w3 = sg.bigo.crashreporter.y.w(th.getStackTrace());
                if (!TextUtils.isEmpty(w3) && w3.contains("com.facebook.imagepipeline")) {
                    if (gn0.v() instanceof LiveVideoShowActivity) {
                        mgn.w("pref_live_common_conf", "key_live_oom_crash", Long.valueOf(System.currentTimeMillis()), 1);
                    } else if (gn0.v() instanceof MainActivity) {
                        mgn.w("pref_live_common_conf", "main_page_oom_happen_ts", Long.valueOf(System.currentTimeMillis()), 1);
                    }
                    ww3<cd2, f43> x2 = gqb.d().x();
                    hashMap.put("image_all_memory", x2.j() + "");
                    hashMap.put("image_memory_used", x2.i() + "");
                    hashMap.put("image_evict_memory", x2.g() + "");
                    StringBuilder sb = new StringBuilder();
                    sg.bigo.live.image.webp.u uVar = WebpImageView.I;
                    sb.append(uVar.h());
                    sb.append("");
                    hashMap.put("ani_image_all_memory", sb.toString());
                    hashMap.put("ani_image_memory_used", uVar.g() + "");
                    hashMap.put("ani_image_evict_memory", uVar.e() + "");
                    Uri uri = f5678x;
                    if (uri != null) {
                        hashMap.put("image_uri", uri.toString());
                    }
                }
            }
            if ((th instanceof SQLiteFullException) || (th instanceof SQLiteDiskIOException)) {
                hashMap.put("internal_disk_free", String.valueOf(yco.x()));
                hashMap.put("external_disk_free", String.valueOf(yco.z()));
            }
        } else if (i == 2) {
            if (!bo0.z()) {
                PerformanceMonitorInstaller.n(4);
            }
            hrp.x("CrashReportModuleInstaller", "native crash detected");
            s23.z();
            lkf y3 = lkf.y();
            int i3 = gn0.u;
            long currentTimeMillis = System.currentTimeMillis();
            synchronized (y3) {
                MultiprocessSharedPreferences.z("v_app_status").edit().putLong("last_jni_crash_time", currentTimeMillis).apply();
            }
            try {
                VideoWalkerStat.getInstance().onEvent("crash");
                VideoWalkerStat.getInstance().dumpToFile();
            } catch (Exception e) {
                tjf.x("CrashReportModuleInstaller", "dump session log e:" + e.getLocalizedMessage());
            }
            int i4 = gn0.u;
            MultiprocessSharedPreferences.z("c_w_f_n").edit().putBoolean("key_exchangekey_native_crash", true).apply();
        }
        if (w99.z) {
            String y4 = bkr.w().y();
            if (!TextUtils.isEmpty(y4)) {
                hashMap.put("viewPageTrack", y4);
            }
        }
        hashMap.put("animatedCover", String.valueOf(wer.z()));
        hashMap.put("trimMemLevel", String.valueOf(MyApplication.b));
        int f = RecordDFManager.f();
        if (f != Integer.MIN_VALUE) {
            hashMap.put("recordSticker", String.valueOf(f));
        }
        hashMap.put("venus_root_id", String.valueOf(l9o.l()));
        Activity v2 = gn0.v();
        if (v2 instanceof MainActivity) {
            MainActivity mainActivity = (MainActivity) v2;
            if (mainActivity.Cj()) {
                hashMap.put("main_activity_page", MainBizKt.z().x(mainActivity) == EMainTab.HOME ? MainBizKt.z().y(mainActivity).getTabName() : MainBizKt.z().x(mainActivity).getTabName());
            }
        }
        if ((v2 instanceof WebPageActivity) && !TextUtils.isEmpty(WebPageActivity.a1)) {
            hashMap.put("web_loading_url", WebPageActivity.a1);
        }
        if (v2 != null) {
            if (!RecordDFManager.J(v2.getClass().getName())) {
                PublishViewHelper.y.getClass();
                if (!PublishViewHelper.z.z().u(v2)) {
                    boolean h = guk.h.h();
                    dd6 dd6Var = dd6.z;
                    if (h && (r2 = (j4b) gw1.y(j4b.class)) != 0) {
                        dd6Var = r2;
                    }
                }
            }
            hashMap.put("effect_status", ls6.p().r() ? "1" : "2");
            hashMap.put("magic_status", evf.m().h() ? "1" : "2");
            sg.bigo.live.bigostat.info.shortvideo.y c = sg.bigo.live.bigostat.info.shortvideo.y.c(68);
            hashMap.put("upload_source_num", c.a("upload_source_num"));
            hashMap.put("photo_nums", c.a("photo_nums"));
            hashMap.put("video_nums", c.a("video_nums"));
            hashMap.put("is_transition_type", c.a("is_transition_type"));
            hashMap.put("record_shoot_speed", c.a("record_shoot_speed"));
            hashMap.put("picture_ratio", c.a("picture_ratio"));
            hashMap.put("rotate_state", c.a("rotate_state"));
            hashMap.put("is_mute", c.a("is_mute"));
            hashMap.put("background_color", c.a("background_color"));
            hashMap.put("is_edit_zoom", c.a("is_edit_zoom"));
            hashMap.put("is_edit_move", c.a("is_edit_move"));
            hashMap.put("is_cut_video", c.a("is_cut_video"));
            hashMap.put("is_sort_video", c.a("is_sort_video"));
            hashMap.put("is_delete_video", c.a("is_delete_video"));
            hashMap.put("is_add_video", c.a("is_add_video"));
        }
        if ((v2 instanceof CompatBaseActivity) && v2.getClass().getName().contains("CutMeMorph")) {
            hashMap.put("cutme_morph_id", String.valueOf(RecordWarehouse.g0().B()));
        }
        SessionHolder.z(hashMap);
        try {
            if (w99.z) {
                hashMap.put("running_time", String.valueOf((System.currentTimeMillis() - e7e.h) / 1000));
                hashMap.put("live_view_cnt", String.valueOf(y));
                hashMap.put("enter_record_cnt", String.valueOf(RecordDFManager.i()));
                hashMap.putAll(l48.c.n());
                hashMap.put("g_play_count", String.valueOf(l62.y()));
                hashMap.put("puller_item_size", s0.l());
                fb8.y(hashMap);
                boolean d = PerformanceMonitorInstaller.d();
                hashMap.put("is_boot_complete", String.valueOf(d));
                if (d) {
                    hashMap.put("is_first_boot", String.valueOf(v5d.d));
                }
                hashMap.put("is_app_init_finish", String.valueOf(PerformanceMonitorInstaller.f()));
                hashMap.put("web_view_ver", myr.v());
                hashMap.put("cut_me_photo_size", String.valueOf(CutMePhotoTimelineManager.INSTANCE.getCutMePhotoInfos().size()));
                int i5 = -1;
                try {
                    Field declaredField = m1b.x().getClass().getDeclaredField("mCallbackMap");
                    declaredField.setAccessible(true);
                    Map map = (Map) declaredField.get(m1b.x());
                    if (map != null) {
                        i5 = map.size();
                    }
                } catch (Exception unused3) {
                }
                hashMap.put("ipc_client_callback_size", String.valueOf(i5));
                hashMap.put("wv_protect_state", String.valueOf(ivr.w()));
                hashMap.put("dm_inst_st", qe6.z());
                try {
                    HashMap hashMap3 = u;
                    hashMap.put("activeWebView", hashMap3.toString());
                    hashMap.put("activeWebView_cnt", String.valueOf(hashMap3.size()));
                } catch (Throwable unused4) {
                }
                uq4.u(hashMap);
                try {
                    z9a z9aVar = (z9a) gw1.y(z9a.class);
                    JSONArray N = z9aVar != null ? z9aVar.N() : null;
                    if (N != null) {
                        hashMap.put("ad_dump_info", N.toString());
                    }
                } catch (Exception e2) {
                    tjf.x("CrashReportModuleInstaller", e2.getMessage());
                }
                try {
                    z9a z9aVar2 = (z9a) gw1.y(z9a.class);
                    Map<String, String> I = z9aVar2 != null ? z9aVar2.I() : null;
                    if (I != null && I.size() > 0) {
                        hashMap.putAll(I);
                    }
                } catch (Exception e3) {
                    tjf.x("CrashReportModuleInstaller", e3.getMessage());
                }
            }
            if (t9b.c().isMyRoom()) {
                if (t9b.v().n()) {
                    tjf.x("CrashReportModuleInstaller", "[refreshEndReason] crash when living and pking!");
                    ((fbk) t9b.v()).P0(i == 2 ? 94 : 93, true);
                    hashMap.put("live_is_pk", InneractiveMediationDefs.SHOW_HOUSE_AD_YES);
                }
                if (t9b.c().isMultiLineRoom()) {
                    int value = (i == 2 ? MultiLineEndReason.PK_RES_JNI_CRASH_ERR : MultiLineEndReason.PK_RES_APP_CRASH_ERR).getValue();
                    zya h2 = z.C1011z.h();
                    if (h2 != null) {
                        h2.w(value, true);
                    }
                }
            }
            if (ru3.a().I() && (m2 = ru3.a().m()) != null) {
                hashMap.put("live_multi_game_id", String.valueOf(m2.v()));
            }
            hashMap.put("in_room", String.valueOf(t9b.c().isValid()));
            hashMap.put("max_fd", gtk.x());
            ltk w4 = gtk.w();
            hashMap.put("thread_num", w4.b());
            hashMap.put("VmPeak", w4.c());
            hashMap.put("VmSize", w4.d());
            if (w4.a() != null) {
                hashMap.put("process_status_error", w4.a());
            }
            ThreadGroup threadGroup = Thread.currentThread().getThreadGroup();
            if (threadGroup != null) {
                str = threadGroup.activeCount() + "";
            } else {
                str = "";
            }
            hashMap.put("java_thread_num", str);
            hashMap.put("cur_fd_num", gtk.y());
            hashMap.put("cur_runtime_abi", gtk.z(gn0.w()));
            if (ABSettingsConsumer.s0() > 0) {
                hashMap.put("gl_error", String.valueOf(PerformanceMonitorInstaller.g()));
            }
        } catch (Exception e4) {
            tjf.x("CrashReportModuleInstaller", e4.getMessage());
        }
        try {
            boolean isMyRoom = t9b.c().isMyRoom();
            if (t9b.c().isInRoom()) {
                if (isMyRoom) {
                    tjf.x("CrashReportModuleInstaller", "crash when living!");
                    sg.bigo.live.room.stat.b.B().k0();
                } else {
                    tjf.x("CrashReportModuleInstaller", "crash when watch living!");
                    t9b.w().z();
                }
            }
            if (t9b.c().isValid()) {
                hashMap.put("live_is_owner", String.valueOf(isMyRoom));
                hashMap.put("live_room_id", String.valueOf(t9b.c().roomId()));
            }
        } catch (Exception e5) {
            tjf.x("CrashReportModuleInstaller", e5.getMessage());
        }
    }

    public static void v() {
        y++;
    }

    public static void w(@NonNull Application application, @NonNull ln0 ln0Var) {
        cqb.A(new ys4());
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (h.x()) {
            dn0.b(application);
            w04.f = false;
            PerformanceMonitorInstaller.h(application, ln0Var);
            w = SystemClock.elapsedRealtime() - elapsedRealtime;
            return;
        }
        boolean v2 = sg.bigo.live.pref.z.h().b().v();
        int v3 = sg.bigo.live.pref.z.h().v().v();
        int i = Build.VERSION.SDK_INT;
        boolean z2 = i < 29 || sg.bigo.live.pref.z.h().w().v();
        s04.z zVar = new s04.z(application);
        zVar.y(String.valueOf(VPSDKCommon.VIDEO_FILTER_WAVE), "SDK_VERSION");
        zVar.y(48, "APP_ID");
        zVar.y(hx4.z, "USER_AGENT");
        zVar.y("https://crash.bigo.sg/logs/upload_log.php?", "UPLOAD_URL_PREFIX");
        zVar.x(z);
        w04.a = v2;
        w04.u = true;
        w04.b = Math.max(10, 0);
        zVar.v(sg.bigo.live.pref.z.x().E8.v() == 0 ? null : new g());
        w04.c = new String[]{".*libmediasdk.*"};
        w04.e = new iz3(20, 259200000L, 60000L);
        w04.g = 2;
        w04.w = i != 29;
        w04.z = (v3 & 1) == 1;
        w04.y = (v3 & 2) == 2;
        w04.v = z2;
        w04.f20257x = z2;
        zVar.w(new y(v2));
        tz3.w().d(new z());
        s04.z(zVar.z());
        w = SystemClock.elapsedRealtime() - elapsedRealtime;
    }

    public static void x(WebView webView) {
        String valueOf;
        try {
            valueOf = webView.getResources().getResourceEntryName(webView.getId());
        } catch (Resources.NotFoundException unused) {
            valueOf = String.valueOf(webView.getId());
        }
        HashMap hashMap = u;
        String str = Integer.toHexString(System.identityHashCode(webView)) + EditorVideoCropFragment.FORWARD_SPLASH + valueOf;
        StringBuilder sb = new StringBuilder("{\n");
        try {
            for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
                sb.append(stackTraceElement.toString());
                sb.append('\n');
            }
        } catch (Exception unused2) {
        }
        sb.append("\n}");
        hashMap.put(str, sb.toString());
    }

    public static /* synthetic */ void z(ImageRequest imageRequest) {
        if (imageRequest != null) {
            f5678x = imageRequest.j();
        }
    }
}
\n~~~\n\n## com/yy/iheima/PerformanceMonitorInstaller$buildCrashConfig$1.java\n~~~java\npackage com.yy.iheima;

import android.app.Application;
import android.os.Build;
import com.ss.android.ttve.mediacodec.TEMediaCodecDecoder;
import com.yy.iheima.util.FeedbackManagerKt;
import com.yy.iheima.util.FeedbackType;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.apm.plugins.crash.data.JavaCrash;
import video.like.az3;
import video.like.ez3;
import video.like.hx4;
import video.like.jz3;
import video.like.k35;
import video.like.lkf;
import video.like.nc0;
import video.like.oc0;
import video.like.r9q;
import video.like.s7n;
import video.like.t2i;
import video.like.uc0;
import video.like.vjh;
import video.like.w99;
import video.like.x9q;
import video.like.y9q;

/* JADX INFO: Access modifiers changed from: package-private */
@Metadata
@SourceDebugExtension({"SMAP\nPerformanceMonitorInstaller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PerformanceMonitorInstaller.kt\ncom/yy/iheima/PerformanceMonitorInstaller$buildCrashConfig$1\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,878:1\n26#2:879\n*S KotlinDebug\n*F\n+ 1 PerformanceMonitorInstaller.kt\ncom/yy/iheima/PerformanceMonitorInstaller$buildCrashConfig$1\n*L\n380#1:879\n*E\n"})
/* loaded from: classes3.dex */
public final class PerformanceMonitorInstaller$buildCrashConfig$1 extends Lambda implements Function1<ez3.z, Unit> {
    final /* synthetic */ Application $app;

    public static final class y implements k35 {
        @Override // video.like.k35
        @Nullable
        public final t2i getOkHttpClient() {
            return (r9q.a() == 0 && r9q.u()) ? ((x9q) s7n.z(x9q.class)).u() : (r9q.a() == 0 || !r9q.v()) ? ((x9q) s7n.z(x9q.class)).u() : ((y9q) s7n.z(y9q.class)).c();
        }

        @Override // video.like.k35
        public final long getUid() {
            return lkf.y().x();
        }

        @Override // video.like.k35
        @Nullable
        public final n w() {
            if (sg.bigo.live.pref.z.x().E8.v() == 0) {
                return null;
            }
            return new n();
        }

        @Override // video.like.k35
        @Nullable
        public final Boolean x() {
            try {
                return uc0.y();
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // video.like.k35
        @NotNull
        public final Map<String, String> y() {
            return r.w();
        }

        @Override // video.like.k35
        @Nullable
        public final byte[] z() {
            return lkf.y().z();
        }
    }

    public static final class z implements az3 {
        @Override // video.like.az3
        public final void x(@NotNull sg.bigo.apm.plugins.crash.data.z crash) {
            Intrinsics.checkNotNullParameter(crash, "crash");
            e.a(crash);
            Map<String, String> a = crash.a();
            String crashThreadName = crash.f();
            HashMap map = (HashMap) a;
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(crashThreadName, "crashThreadName");
            if (w99.z) {
                FeedbackManagerKt.x(FeedbackType.CRASH);
            }
        }

        @Override // video.like.az3
        public final void y(@NotNull oc0 info) {
            Intrinsics.checkNotNullParameter(info, "info");
            FeedbackManagerKt.x(FeedbackType.ANR);
        }

        @Override // video.like.az3
        public final void z(@NotNull JavaCrash crash) {
            Intrinsics.checkNotNullParameter(crash, "crash");
            e.a(crash);
            Thread thread = crash.g();
            if (thread == null) {
                thread = Thread.currentThread();
            }
            Intrinsics.checkNotNull(thread);
            Throwable throwable = crash.h();
            Intrinsics.checkNotNullParameter(thread, "thread");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            if (w99.z) {
                FeedbackManagerKt.x(FeedbackType.CRASH);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    PerformanceMonitorInstaller$buildCrashConfig$1(Application application) {
        super(1);
        this.$app = application;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(ez3.z zVar) {
        invoke2(zVar);
        return Unit.z;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(@NotNull ez3.z build) {
        long j;
        Intrinsics.checkNotNullParameter(build, "$this$build");
        int v = sg.bigo.live.pref.z.h().v().v();
        int i = Build.VERSION.SDK_INT;
        boolean z2 = i < 29 || sg.bigo.live.pref.z.h().w().v();
        build.a(h.w());
        build.x();
        String USER_AGENT = hx4.z;
        Intrinsics.checkNotNullExpressionValue(USER_AGENT, "USER_AGENT");
        Intrinsics.checkNotNullParameter(USER_AGENT, "<set-?>");
        build.y = USER_AGENT;
        Intrinsics.checkNotNullParameter("https://crash.bigo.sg/logs/upload_log.php?", "<set-?>");
        build.f12960x = "https://crash.bigo.sg/logs/upload_log.php?";
        String valueOf = String.valueOf(VPSDKCommon.VIDEO_FILTER_WAVE);
        Intrinsics.checkNotNullParameter(valueOf, "<set-?>");
        build.w = valueOf;
        j = PerformanceMonitorInstaller.z;
        build.w(j);
        build.y(new nc0(true, i != 29, z2, (v & 1) == 1, (v & 2) == 2, z2, 0, false, false, 448, null));
        build.u(new vjh(true, 10, new String[]{".*libmediasdk.*"}, 0, h.v(), false, new String[0], 0, TEMediaCodecDecoder.TEMediaCodecType.TECODEC_VP9, null));
        build.v(new jz3(20, 259200000L, 60000L));
        z zVar = new z();
        Intrinsics.checkNotNullParameter(zVar, "<set-?>");
        build.f = zVar;
        y yVar = new y();
        Intrinsics.checkNotNullParameter(yVar, "<set-?>");
        build.g = yVar;
    }
}
\n~~~\n\n## com/yy/iheima/BaseApplication.java\n~~~java\npackage com.yy.iheima;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Handler;
import sg.bigo.core.task.AppExecutors;
import video.like.d62;
import video.like.e62;
import video.like.gn0;
import video.like.hk5;
import video.like.pel;
import video.like.s7n;
import video.like.wqf;
import video.like.x7k;
import video.like.xg0;

/* loaded from: classes3.dex */
public abstract class BaseApplication extends Application {
    private boolean z = false;

    @Override // android.content.ContextWrapper
    protected void attachBaseContext(Context context) {
        super.attachBaseContext(context);
        gn0.d(context);
        String[] strArr = {"video.like", "com.yy.iheima", "sg.bigo", "stat_sdk", "video.like"};
        int i = e62.f12605x;
        synchronized (e62.class) {
            d62.x(strArr);
        }
    }

    @Override // android.app.Application
    public void onCreate() {
        super.onCreate();
        gn0.a(this);
        pel.z();
        AppExecutors.h();
        z();
        s7n.y(hk5.class, new wqf(this));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        if (this.z || broadcastReceiver == null || !broadcastReceiver.getClass().getName().startsWith("rcalc") || !intentFilter.hasAction("android.intent.action.BATTERY_CHANGED")) {
            return e62.w(broadcastReceiver, intentFilter, null, null);
        }
        this.z = true;
        return null;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final Intent registerReceiver(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, Handler handler) {
        return e62.w(broadcastReceiver, intentFilter, str, handler);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendBroadcast(Intent intent) {
        if (Build.VERSION.SDK_INT < 30 || !x7k.y()) {
            e62.u(intent);
            return;
        }
        try {
            e62.u(intent);
        } catch (Exception e) {
            if (sg.bigo.live.pref.z.b().u().v()) {
                return;
            }
            sg.bigo.live.pref.z.b().u().a(true);
            h.c(e, false, null);
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void sendBroadcast(Intent intent, String str) {
        e62.a(intent, str);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final void unregisterReceiver(BroadcastReceiver broadcastReceiver) {
        e62.b(broadcastReceiver);
    }

    public abstract xg0 z();
}
\n~~~\n\n## com/yy/iheima/MyApplication.java\n~~~java\npackage com.yy.iheima;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import com.yy.iheima.l;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.Utils;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.likee.apkcheck.ApkChecker;
import sg.bigo.live.dynamicfeature.abnormal.AbnormalApkActivity;
import sg.bigo.mobile.android.market.gp.GpDelegate;
import video.like.aaq;
import video.like.e3o;
import video.like.eaq;
import video.like.gn0;
import video.like.ibs;
import video.like.iw1;
import video.like.j6n;
import video.like.n5;
import video.like.ps1;
import video.like.ptk;
import video.like.px6;
import video.like.qgn;
import video.like.qo2;
import video.like.s7n;
import video.like.sdf;
import video.like.sdg;
import video.like.sxp;
import video.like.u9q;
import video.like.vtf;
import video.like.wt4;
import video.like.wtf;
import video.like.x9q;
import video.like.xg0;
import video.like.y9q;
import video.like.yk3;
import video.like.zxf;

/* loaded from: classes3.dex */
public class MyApplication extends BaseApplication implements ps1 {

    @Deprecated
    public static long u;
    private static MyApplication w;

    /* renamed from: x, reason: collision with root package name */
    private int f5665x;
    private com.yy.iheima.startup.w y;
    private static e3o v = new e3o();

    @Deprecated
    public static int b = -1;

    public static Application x() {
        return w;
    }

    @Override // video.like.ps1
    public final int D() {
        int v2 = yk3.z.v();
        if (v2 != 0) {
            this.f5665x = v2;
        }
        if (this.f5665x == 0) {
            this.f5665x = qgn.z("pref_config_wrapper").getInt("pref_key_uid", 0);
        }
        return this.f5665x;
    }

    @Override // video.like.ps1
    public final boolean E() {
        return Utils.N(ptk.z());
    }

    @Override // video.like.ps1
    public final boolean F() {
        return Utils.S(ptk.z());
    }

    @Override // com.yy.iheima.BaseApplication, android.content.ContextWrapper
    protected final void attachBaseContext(Context context) {
        e3o e3oVar = v;
        e3oVar.f();
        int i = gn0.u;
        super.attachBaseContext(context);
        if (!sdf.y(context)) {
            video.like.i.c(this, ibs.z, new GpDelegate());
            Intrinsics.checkNotNullParameter(this, "context");
            String z = ptk.z();
            ApkChecker.f7196x.getClass();
            boolean y = ApkChecker.y();
            if (!y && ptk.x(z)) {
                Intent intent = new Intent(this, (Class<?>) AbnormalApkActivity.class);
                intent.addFlags(268468224);
                startActivity(intent);
            }
            if (!y && !n5.z(z)) {
                System.exit(0);
                throw new RuntimeException("System.exit returned normally, while it was supposed to halt JVM.");
            }
            if (!n5.z(ptk.z())) {
                com.tencent.mmkv.c.v(this, new wtf(), new vtf());
            }
            iw1.z(this);
        }
        String z2 = ptk.z();
        if (ptk.x(z2)) {
            this.y = new zxf();
        } else if (z2 == null || !z2.endsWith(":service")) {
            HashSet<Integer> hashSet = Utils.f;
            if ((z2 == null || !z2.endsWith(":loaddex")) && !n5.z(z2)) {
                this.y = new wt4();
            } else {
                this.y = new px6();
            }
        } else {
            this.y = new j6n();
        }
        this.y.z(context);
        e3oVar.e();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        this.y.onConfigurationChanged(configuration);
    }

    @Override // com.yy.iheima.BaseApplication, android.app.Application
    public final void onCreate() {
        e3o e3oVar = v;
        e3oVar.h();
        if (n5.z(ptk.z())) {
            return;
        }
        super.onCreate();
        s7n.y(x9q.class, new eaq(getApplicationContext(), new u9q()));
        s7n.y(y9q.class, new aaq(getApplicationContext()));
        u = System.currentTimeMillis();
        w = this;
        sdg sdgVar = new sdg();
        Intrinsics.checkNotNullParameter(sdgVar, "<set-?>");
        qo2.z = sdgVar;
        this.y.l(this);
        this.y.onCreate();
        l.z zVar = l.u;
        zVar.z(getApplicationContext()).w();
        synchronized (zVar) {
            l.a = null;
        }
        AppExecutors.g().x().execute(new k(this));
        e3oVar.g();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks
    public final void onLowMemory() {
        super.onLowMemory();
        this.y.getClass();
    }

    @Override // android.app.Application
    public final void onTerminate() {
        super.onTerminate();
        this.y.y();
    }

    @Override // android.app.Application, android.content.ComponentCallbacks2
    public final void onTrimMemory(int i) {
        if (sdf.y(this)) {
            b = i;
            sxp.y(i);
            super.onTrimMemory(i);
            this.y.onTrimMemory(i);
        }
    }

    @Override // com.yy.iheima.BaseApplication
    public final xg0 z() {
        return new xg0();
    }
}
\n~~~\n\n## Matching smali definitions\n\n### smali_classes3/video/like/hbs.smali\n~~~smali\n.class public final Lvideo/like/hbs;
.super Lvideo/like/dhb$z;


# static fields
.field public static final synthetic d:I


# instance fields
.field private b:Lvideo/like/dga;

.field private c:Ljava/lang/String;

.field private u:Lvideo/like/d0b;

.field private v:Ljava/lang/String;

.field private w:Lcom/yy/sdk/config/NetworkData;

.field private x:Lcom/yy/sdk/config/AppUserData;

.field private y:Lcom/yy/sdk/config/SDKUserData;

.field private z:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Lvideo/like/dhb$z;-><init>()V

    iput-object p1, p0, Lvideo/like/hbs;->z:Landroid/content/Context;

    invoke-static {}, Lvideo/like/ptk;->z()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lm/x/common/utils/Utils;->N(Ljava/lang/String;)Z

    move-result v0

    invoke-static {p1, v0}, Lcom/yy/sdk/config/SDKUserData;->getInstance(Landroid/content/Context;Z)Lcom/yy/sdk/config/SDKUserData;

    move-result-object v1

    iput-object v1, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    invoke-static {p1, v0}, Lcom/yy/sdk/config/AppUserData;->getInstance(Landroid/content/Context;Z)Lcom/yy/sdk/config/AppUserData;

    move-result-object v1

    iput-object v1, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    invoke-static {p1, v0}, Lcom/yy/sdk/config/NetworkData;->getInstance(Landroid/content/Context;Z)Lcom/yy/sdk/config/NetworkData;

    move-result-object v0

    iput-object v0, p0, Lvideo/like/hbs;->w:Lcom/yy/sdk/config/NetworkData;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lm/x/common/utils/Utils;->o(Landroid/content/Context;Z)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lvideo/like/hbs;->v:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final A(II)V
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->u:Lvideo/like/d0b;

    if-eqz v0, :cond_0

    :try_start_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "prev_uid"

    invoke-static {p1}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p1

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->stringValue()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "curr_uid"

    invoke-static {p2}, Lsg/bigo/live/uid/Uid;->from(I)Lsg/bigo/live/uid/Uid;

    move-result-object p2

    invoke-virtual {p2}, Lsg/bigo/live/uid/Uid;->stringValue()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p1, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, Lvideo/like/hbs;->u:Lvideo/like/d0b;

    const/4 p2, 0x1

    invoke-interface {p1, p2, v0}, Lvideo/like/d0b;->O4(ILjava/util/HashMap;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method public final A5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->z:Landroid/content/Context;

    invoke-static {v0}, Lsg/bigo/sdk/network/util/y;->w(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final Ab()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->vkUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final B(Lsg/bigo/live/uid/Uid;Lsg/bigo/live/uid/Uid;)V
    .locals 1

    invoke-virtual {p1}, Lsg/bigo/live/uid/Uid;->isInValid()Z

    move-result p1

    if-eqz p1, :cond_0

    invoke-virtual {p2}, Lsg/bigo/live/uid/Uid;->isValid()Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lvideo/like/hbs;->u:Lvideo/like/d0b;

    if-eqz p1, :cond_0

    const/4 p2, 0x2

    const/4 v0, 0x0

    :try_start_0
    invoke-interface {p1, p2, v0}, Lvideo/like/d0b;->O4(ILjava/util/HashMap;)V
    :try_end_0
    .catch Landroid/os/RemoteException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method public final B2(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->middleUrl:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Be()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->weiboUidName:Ljava/lang/String;

    return-object v0
.end method

.method public final C()Ljava/lang/String;
    .locals 17

    move-object/from16 v0, p0

    iget-object v1, v0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v1, v1, Lcom/yy/sdk/config/SDKUserData;->encryptedPasswordMd5:[I

    if-nez v1, :cond_0

    const/4 v1, 0x0

    return-object v1

    :cond_0
    sget-object v2, Lm/x/common/utils/Utils;->h:[I

    array-length v3, v1

    const/4 v4, 0x2

    rem-int/2addr v3, v4

    if-nez v3, :cond_4

    array-length v3, v2

    const/4 v5, 0x4

    if-ne v3, v5, :cond_3

    array-length v3, v1

    new-array v6, v3, [I

    const/4 v7, 0x0

    aget v8, v2, v7

    const/4 v9, 0x1

    aget v9, v2, v9

    aget v4, v2, v4

    const/4 v10, 0x3

    aget v2, v2, v10

    :goto_0
    array-length v10, v1

    if-ge v7, v10, :cond_2

    aget v10, v1, v7

    add-int/lit8 v11, v7, 0x1

    aget v12, v1, v11

    const v13, -0x3910c8e0

    const/16 v14, 0x20

    :goto_1
    if-lez v14, :cond_1

    shl-int/lit8 v15, v10, 0x4

    add-int/2addr v15, v4

    add-int v16, v10, v13

    xor-int v15, v15, v16

    ushr-int/lit8 v16, v10, 0x5

    add-int v16, v16, v2

    xor-int v15, v15, v16

    sub-int/2addr v12, v15

    shl-int/lit8 v15, v12, 0x4

    add-int/2addr v15, v8

    add-int v16, v12, v13

    xor-int v15, v15, v16

    ushr-int/lit8 v16, v12, 0x5

    add-int v16, v16, v9

    xor-int v15, v15, v16

    sub-int/2addr v10, v15

    const v15, 0x61c88647

    add-int/2addr v13, v15

    add-int/lit8 v14, v14, -0x1

    goto :goto_1

    :cond_1
    aput v10, v6, v7

    aput v12, v6, v11

    add-int/lit8 v7, v7, 0x2

    goto :goto_0

    :cond_2
    mul-int/lit8 v3, v3, 0x4

    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocate(I)Ljava/nio/ByteBuffer;

    move-result-object v1

    sget-object v2, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    move-result-object v2

    invoke-virtual {v2, v6}, Ljava/nio/IntBuffer;->put([I)Ljava/nio/IntBuffer;

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v1

    invoke-static {v1}, Lm/x/common/utils/Utils;->z([B)Ljava/lang/String;

    move-result-object v1

    return-object v1

    :cond_3
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "key length should be 4."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1

    :cond_4
    new-instance v1, Ljava/lang/IllegalArgumentException;

    const-string v2, "value length should be even."

    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v1
.end method

.method public final Cf()[B
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->token:[B

    return-object v0
.end method

.method public final D()I
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget v1, v0, Lcom/yy/sdk/config/SDKUserData;->uid:I

    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorUid:I

    if-eqz v1, :cond_0

    return v1

    :cond_0
    if-eqz v0, :cond_1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public final D5()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->userLevel:I

    return v0
.end method

.method public final F1()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I

    return v0
.end method

.method public final F6(I)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput p1, v0, Lcom/yy/sdk/config/AppUserData;->bindStatus:I

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final G0()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->anotherEmail:Ljava/lang/String;

    return-object v0
.end method

.method public final H(Lvideo/like/dga;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/hbs;->b:Lvideo/like/dga;

    return-void
.end method

.method public final H2(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->fbUrlSwitch:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final H3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    if-nez v0, :cond_0

    const-string v0, ""

    return-object v0

    :cond_0
    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->loginIMSI:Ljava/lang/String;

    return-object v0
.end method

.method public final H9(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->instagramUrlSwitch:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Hf()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->mRegisterTime:Ljava/lang/String;

    return-object v0
.end method

.method public final I3(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-boolean p1, v0, Lcom/yy/sdk/config/AppUserData;->isPrivateAccount:Z

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final I6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->liveMedal:Ljava/lang/String;

    return-object v0
.end method

.method public final Ia()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->signature:Ljava/lang/String;

    return-object v0
.end method

.method public final J(Lvideo/like/d0b;)V
    .locals 0

    iput-object p1, p0, Lvideo/like/hbs;->u:Lvideo/like/d0b;

    return-void
.end method

.method public final J2()[B
    .locals 3

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v1, v0, Lcom/yy/sdk/config/SDKUserData;->cookie:[B

    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorCookie:[B

    if-eqz v1, :cond_0

    array-length v2, v1

    if-lez v2, :cond_0

    return-object v1

    :cond_0
    if-eqz v0, :cond_1

    array-length v1, v0

    if-lez v1, :cond_1

    return-object v0

    :cond_1
    const/4 v0, 0x0

    return-object v0
.end method

.method public final J6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->big_album:Ljava/lang/String;

    return-object v0
.end method

.method public final J8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->gender:Ljava/lang/String;

    return-object v0
.end method

.method public final Ja()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/AppUserData;->showProfileAge:Z

    return v0
.end method

.method public final K(Z)V
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-boolean v1, v0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z

    if-eq v1, p1, :cond_0

    iput-boolean p1, v0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z

    invoke-virtual {v0}, Lcom/yy/sdk/config/SDKUserData;->save()V

    :cond_0
    return-void
.end method

.method public final K4(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->gender:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Ka(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->fbUidName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final L2()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->superFollowStatus:I

    return v0
.end method

.method public final La()Z
    .locals 1

    invoke-virtual {p0}, Lvideo/like/hbs;->J2()[B

    move-result-object v0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public final Ld()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->fbUidName:Ljava/lang/String;

    return-object v0
.end method

.method public final M(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->twUidName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final M5(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->mCoverWebpUrl:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Ma()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->weiboNickName:Ljava/lang/String;

    return-object v0
.end method

.method public final Me()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->authInfo:Ljava/lang/String;

    return-object v0
.end method

.method public final Mg()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->vkUidName:Ljava/lang/String;

    return-object v0
.end method

.method public final N(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->twUrlSwitch:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final O(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->vkUidName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Oa(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->bigUrl:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Ob()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/AppUserData;->isPrivateAccount:Z

    return v0
.end method

.method public final P6()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->yyUid:I

    return v0
.end method

.method public final Q(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->weiboUidName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Q3(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->url:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Qc()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->birthday:Ljava/lang/String;

    return-object v0
.end method

.method public final Qf(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->mCoverBigUrl:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Qg()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->webp_album:Ljava/lang/String;

    return-object v0
.end method

.method public final S(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->weiboUrlSwitch:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final S1(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->instagramUidName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final T4(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->signature:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Ta()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->youtubeUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final U()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->shortId:I

    return v0
.end method

.method public final Ud()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->signatureRKNLinks:Ljava/util/List;

    return-object v0
.end method

.method public final V9()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->authType:I

    return v0
.end method

.method public final W3(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->weiboNickName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final W8()Lcom/yy/sdk/config/Taillight;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->taillight:Lcom/yy/sdk/config/Taillight;

    return-object v0
.end method

.method public final Wf()Lcom/yy/sdk/config/AvatarDeckData;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->avatarDeckData:Lcom/yy/sdk/config/AvatarDeckData;

    return-object v0
.end method

.method public final X()Lcom/yy/sdk/config/SDKUserData;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    return-object v0
.end method

.method public final X6(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->youtubeUrlSwitch:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final Y4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->qqNickName:Ljava/lang/String;

    return-object v0
.end method

.method public final Y6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->small_album:Ljava/lang/String;

    return-object v0
.end method

.method public final Y7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->okUidName:Ljava/lang/String;

    return-object v0
.end method

.method public final Z1()Z
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v1, v0, Lcom/yy/sdk/config/SDKUserData;->cookie:[B

    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorCookie:[B

    if-eqz v1, :cond_1

    invoke-static {v1, v0}, Ljava/util/Arrays;->equals([B[B)Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    return v0
.end method

.method public final Z2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    if-eqz v0, :cond_0

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->avatarDeck:Ljava/lang/String;

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final Zb(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->youtubeUidName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final a2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->twUidName:Ljava/lang/String;

    return-object v0
.end method

.method public final a5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->twUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final ac(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->small_album:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final b8(J)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-wide p1, v0, Lcom/yy/sdk/config/AppUserData;->phoneNo:J

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final c0()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->userType:Ljava/lang/String;

    return-object v0
.end method

.method public final c4()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->videoProducerLevel:Ljava/lang/String;

    return-object v0
.end method

.method public final c6()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->weiboUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final ce()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->instagramUidName:Ljava/lang/String;

    return-object v0
.end method

.method public final da()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->fbUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final de()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->bigUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final dg(I)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput p1, v0, Lcom/yy/sdk/config/AppUserData;->weathLevel:I

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final e()V
    .locals 3

    iget-object v0, p0, Lvideo/like/hbs;->z:Landroid/content/Context;

    if-eqz v0, :cond_0

    :try_start_0
    const-string v1, "stat_sdk_config_version"

    const/4 v2, 0x0

    invoke-static {v2, v1, v0}, Lvideo/like/o5o;->y(ILjava/lang/String;Landroid/content/Context;)V

    const-string v1, "stat_sdk_step"

    const/4 v2, -0x1

    invoke-static {v2, v1, v0}, Lvideo/like/o5o;->y(ILjava/lang/String;Landroid/content/Context;)V

    const-string v1, "[]"

    invoke-static {v0, v1}, Lvideo/like/o5o;->x(Landroid/content/Context;Ljava/lang/String;)V

    const-string v0, "StatClient"

    const-string v1, "clearStatTcpConfig"

    invoke-static {v0, v1}, Lvideo/like/hrp;->u(Ljava/lang/String;Ljava/lang/String;)I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    :cond_0
    return-void
.end method

.method public final e0()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorUid:I

    return v0
.end method

.method public final e2()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->bindStatus:I

    return v0
.end method

.method public final e3(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-boolean p1, v0, Lcom/yy/sdk/config/AppUserData;->showProfileGender:Z

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final f()V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    invoke-virtual {v0}, Lcom/yy/sdk/config/SDKUserData;->clear()V

    return-void
.end method

.method public final fh(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/SDKUserData;->loginIMSI:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/SDKUserData;->save()V

    return-void
.end method

.method public final g2(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-boolean p1, v0, Lcom/yy/sdk/config/AppUserData;->monetizationSwitch:Z

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final g3(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->vkUrlSwitch:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final getCountryCode()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->v:Ljava/lang/String;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;

    return-object v0
.end method

.method public final h5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->instagramUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final h8(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->qqNickName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final h9()[B
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorCookie:[B

    if-eqz v0, :cond_0

    array-length v1, v0

    if-lez v1, :cond_0

    return-object v0

    :cond_0
    const/4 v0, 0x0

    return-object v0
.end method

.method public final he(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->mCoverMidUrl:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final i()J
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->getCurPhone()J

    move-result-wide v0

    return-wide v0
.end method

.method public final ia()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->interestBirthYear:I

    return v0
.end method

.method public final ig(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->webp_album:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final j8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->url:Ljava/lang/String;

    return-object v0
.end method

.method public final jc()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->mCoverMidUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final k()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->medal:Ljava/util/List;

    return-object v0
.end method

.method public final k2()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->pendantUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final k6(Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->anotherEmail:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final k9()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/AppUserData;->showProfileGender:Z

    return v0
.end method

.method public final ka()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->nickName:Ljava/lang/String;

    return-object v0
.end method

.method public final kf()I
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget v0, v0, Lcom/yy/sdk/config/AppUserData;->weathLevel:I

    return v0
.end method

.method public final l()Lcom/yy/sdk/config/NetworkData;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->w:Lcom/yy/sdk/config/NetworkData;

    return-object v0
.end method

.method public final l4(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->bigoId:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final l7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->bigoId:Ljava/lang/String;

    return-object v0
.end method

.method public final la()Z
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/SDKUserData;->isVisitorServiceValid:Z

    return v0
.end method

.method public final m5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->middleUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final n7()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/AppUserData;->monetizationSwitch:Z

    return v0
.end method

.method public final na()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->mChatBubbleJson:Ljava/lang/String;

    return-object v0
.end method

.method public final name()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->name:Ljava/lang/String;

    return-object v0
.end method

.method public final o()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->mCoverWebpUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final o6()Lcom/yy/sdk/config/UserAuthData;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->userAuthData:Lcom/yy/sdk/config/UserAuthData;

    return-object v0
.end method

.method public final o7()Z
    .locals 3

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->christmasInfo:Ljava/lang/String;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    :try_start_0
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2, v0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v0, "xmas"

    invoke-virtual {v2, v0, v1}, Lorg/json/JSONObject;->optInt(Ljava/lang/String;I)I

    move-result v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    if-lez v0, :cond_0

    const/4 v1, 0x1

    :catch_0
    :cond_0
    return v1
.end method

.method public final oa()Ljava/lang/String;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->z:Landroid/content/Context;

    invoke-static {v0}, Lvideo/like/l95;->y(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final p()Z
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z

    return v0
.end method

.method public final p8()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->okUrlSwitch:Ljava/lang/String;

    return-object v0
.end method

.method public final p9(I)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput p1, v0, Lcom/yy/sdk/config/AppUserData;->interestBirthYear:I

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final q()Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-boolean v0, v0, Lcom/yy/sdk/config/AppUserData;->profileAdSwitch:Z

    return v0
.end method

.method public final q2(Ljava/lang/String;)V
    .locals 1

    iput-object p1, p0, Lvideo/like/hbs;->v:Ljava/lang/String;

    iget-object v0, p0, Lvideo/like/hbs;->b:Lvideo/like/dga;

    if-eqz v0, :cond_1

    iget-object v0, p0, Lvideo/like/hbs;->c:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lvideo/like/hbs;->b:Lvideo/like/dga;

    invoke-interface {p1}, Lvideo/like/dga;->z()V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lvideo/like/hbs;->c:Ljava/lang/String;

    iget-object v0, p0, Lvideo/like/hbs;->v:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, Lvideo/like/hbs;->b:Lvideo/like/dga;

    invoke-interface {p1}, Lvideo/like/dga;->z()V

    :cond_1
    :goto_0
    iget-object p1, p0, Lvideo/like/hbs;->v:Ljava/lang/String;

    iput-object p1, p0, Lvideo/like/hbs;->c:Ljava/lang/String;

    return-void
.end method

.method public final q6(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->big_album:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final s()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->location:Ljava/lang/String;

    return-object v0
.end method

.method public final s7(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-boolean p1, v0, Lcom/yy/sdk/config/AppUserData;->profileAdSwitch:Z

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final sa()Lsg/bigo/sdk/network/proxy/ProxyInfo;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {}, Lvideo/like/o3l;->a()Lvideo/like/o3l;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/o3l;->h()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lvideo/like/o3l;->a()Lvideo/like/o3l;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/o3l;->m()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    return-object v0

    :cond_1
    :goto_0
    invoke-static {}, Lvideo/like/o3l;->a()Lvideo/like/o3l;

    move-result-object v0

    invoke-virtual {v0}, Lvideo/like/o3l;->e()Lsg/bigo/sdk/network/proxy/ProxyInfo;

    move-result-object v0

    return-object v0
.end method

.method public final sc()J
    .locals 2

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-wide v0, v0, Lcom/yy/sdk/config/AppUserData;->phoneNo:J

    return-wide v0
.end method

.method public final setNickName(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->nickName:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final t()I
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->loginTS:I

    return v0
.end method

.method public final t2()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->mid_album:Ljava/lang/String;

    return-object v0
.end method

.method public final t9(Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-boolean p1, v0, Lcom/yy/sdk/config/AppUserData;->showProfileAge:Z

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final tg(J)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    invoke-virtual {v0, p1, p2}, Lcom/yy/sdk/config/AppUserData;->updateCurPhone(J)V

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final u5(Ljava/lang/String;)V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->mid_album:Ljava/lang/String;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final v()V
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->clear()V

    return-void
.end method

.method public final v9(Ljava/lang/String;)V
    .locals 17

    const/4 v0, 0x0

    move-object/from16 v1, p0

    iget-object v2, v1, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    if-nez p1, :cond_0

    iput-object v0, v2, Lcom/yy/sdk/config/SDKUserData;->encryptedPasswordMd5:[I

    goto/16 :goto_3

    :cond_0
    invoke-static/range {p1 .. p1}, Lm/x/common/utils/Utils;->G(Ljava/lang/String;)[B

    move-result-object v3

    const/4 v4, 0x4

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    array-length v0, v3

    rem-int/2addr v0, v4

    if-nez v0, :cond_6

    array-length v0, v3

    div-int/2addr v0, v4

    new-array v0, v0, [I

    invoke-static {v3}, Ljava/nio/ByteBuffer;->wrap([B)Ljava/nio/ByteBuffer;

    move-result-object v3

    sget-object v5, Ljava/nio/ByteOrder;->LITTLE_ENDIAN:Ljava/nio/ByteOrder;

    invoke-virtual {v3, v5}, Ljava/nio/ByteBuffer;->order(Ljava/nio/ByteOrder;)Ljava/nio/ByteBuffer;

    move-result-object v3

    invoke-virtual {v3}, Ljava/nio/ByteBuffer;->asIntBuffer()Ljava/nio/IntBuffer;

    move-result-object v3

    invoke-virtual {v3, v0}, Ljava/nio/IntBuffer;->get([I)Ljava/nio/IntBuffer;

    :goto_0
    sget-object v3, Lm/x/common/utils/Utils;->h:[I

    array-length v5, v0

    const/4 v6, 0x2

    rem-int/2addr v5, v6

    if-nez v5, :cond_5

    array-length v5, v3

    if-ne v5, v4, :cond_4

    array-length v4, v0

    new-array v4, v4, [I

    const/4 v5, 0x0

    aget v7, v3, v5

    const/4 v8, 0x1

    aget v8, v3, v8

    aget v6, v3, v6

    const/4 v9, 0x3

    aget v3, v3, v9

    const/4 v9, 0x0

    :goto_1
    array-length v10, v0

    if-ge v9, v10, :cond_3

    aget v10, v0, v9

    add-int/lit8 v11, v9, 0x1

    aget v12, v0, v11

    const/16 v13, 0x20

    const/4 v14, 0x0

    :goto_2
    if-lez v13, :cond_2

    const v15, 0x61c88647

    sub-int/2addr v14, v15

    shl-int/lit8 v15, v12, 0x4

    add-int/2addr v15, v7

    add-int v16, v12, v14

    xor-int v15, v15, v16

    ushr-int/lit8 v16, v12, 0x5

    add-int v16, v16, v8

    xor-int v15, v15, v16

    add-int/2addr v10, v15

    shl-int/lit8 v15, v10, 0x4

    add-int/2addr v15, v6

    add-int v16, v10, v14

    xor-int v15, v15, v16

    ushr-int/lit8 v16, v10, 0x5

    add-int v16, v16, v3

    xor-int v15, v15, v16

    add-int/2addr v12, v15

    add-int/lit8 v13, v13, -0x1

    goto :goto_2

    :cond_2
    aput v10, v4, v9

    aput v12, v4, v11

    add-int/lit8 v9, v9, 0x2

    goto :goto_1

    :cond_3
    iput-object v4, v2, Lcom/yy/sdk/config/SDKUserData;->encryptedPasswordMd5:[I

    :goto_3
    invoke-virtual {v2}, Lcom/yy/sdk/config/SDKUserData;->save()V

    return-void

    :cond_4
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "key length should be 4."

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_5
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "value length should be even."

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_6
    new-instance v0, Ljava/lang/IllegalArgumentException;

    const-string v2, "byte array length should be a multiple of 4."

    invoke-direct {v0, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final x()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->mCoverBigUrl:Ljava/lang/String;

    return-object v0
.end method

.method public final x1()B
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    iget-byte v0, v0, Lcom/yy/sdk/config/SDKUserData;->status:B

    return v0
.end method

.method public final xf(Ljava/util/ArrayList;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iput-object p1, v0, Lcom/yy/sdk/config/AppUserData;->signatureRKNLinks:Ljava/util/List;

    invoke-virtual {v0}, Lcom/yy/sdk/config/AppUserData;->save()V

    return-void
.end method

.method public final y()Lcom/yy/sdk/config/AppUserData;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    return-object v0
.end method

.method public final ya()Ljava/lang/String;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Landroid/os/RemoteException;
        }
    .end annotation

    const-string v0, "null"

    :try_start_0
    iget-object v1, p0, Lvideo/like/hbs;->w:Lcom/yy/sdk/config/NetworkData;

    invoke-virtual {v1}, Lcom/yy/sdk/config/NetworkData;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, "\n\n"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;

    invoke-virtual {v2}, Lcom/yy/sdk/config/SDKUserData;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    return-object v0
.end method

.method public final z7()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lvideo/like/hbs;->x:Lcom/yy/sdk/config/AppUserData;

    iget-object v0, v0, Lcom/yy/sdk/config/AppUserData;->youtubeUidName:Ljava/lang/String;

    return-object v0
.end method
\n~~~\n\n### smali_classes3/video/like/fas.smali\n~~~smali\n.class final Lvideo/like/fas;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/s6n;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lvideo/like/s6n<",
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

    iput-object p1, p0, Lvideo/like/fas;->z:Lvideo/like/cas;

    return-void
.end method


# virtual methods
.method public final z()Ljava/lang/Object;
    .locals 1

    iget-object v0, p0, Lvideo/like/fas;->z:Lvideo/like/cas;

    invoke-static {v0}, Lvideo/like/cas;->f(Lvideo/like/cas;)Lvideo/like/hbs;

    move-result-object v0

    return-object v0
.end method
\n~~~\n\n### smali_classes8/video/like/hx4.smali\n~~~smali\n.class public interface abstract Lvideo/like/hx4;
.super Ljava/lang/Object;


# static fields
.field public static final z:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Like-Android/"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, Lvideo/like/fvj;->a()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lvideo/like/hx4;->z:Ljava/lang/String;

    return-void
.end method
\n~~~\n\n## Summary\n\nJava source files exported: 22\n