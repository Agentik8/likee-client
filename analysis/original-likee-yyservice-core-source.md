# Original Likee 5.52.1: exact YYService and profile PCS source extracts

Generated from the SHA-256-verified reference APK by JADX 1.5.1.

The extracts are static source evidence. They do not establish runtime success.

## video/like/vbs.java
~~~java
package video.like;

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

~~~

## video/like/chb.java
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

## video/like/cas.java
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

## video/like/dhb.java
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

## video/like/enh.java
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

## video/like/s1l.java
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

## video/like/t9j.java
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

## video/like/u9j.java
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

## video/like/guj.java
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

## video/like/qqa.java
~~~java
package video.like;

/* loaded from: classes8.dex */
public interface qqa extends k5b, cyc {
}

~~~

## video/like/a35.java
~~~java
package video.like;

/* loaded from: classes8.dex */
public final class a35 {
}

~~~

## video/like/u4m.java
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

## video/like/huj.java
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

## video/like/mnq.java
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

## video/like/yk3.java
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

## video/like/iuj.java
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

## video/like/z8m.java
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

## video/like/f9a.java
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

## video/like/h6a.java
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

## video/like/sp9.java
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

## video/like/mba.java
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

## video/like/azc.java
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

## video/like/o8a.java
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

## video/like/ue2.java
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

## video/like/a5m.java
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

## video/like/s7n.java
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

## video/like/p9b.java
~~~java
package video.like;

/* loaded from: classes8.dex */
public interface p9b {
    void init();

    boolean isReady();
}

~~~

## video/like/q4m.java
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

## video/like/l4m.java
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

## video/like/t2i.java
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

## video/like/dhb.java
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

## video/like/chb.java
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

## video/like/cas.java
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

## m/x/common/pdata/VideoPost.java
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

## sg/bigo/live/community/mediashare/puller/i0.java
~~~java
package sg.bigo.live.community.mediashare.puller;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import m.x.common.pdata.VideoPost;
import sg.bigo.live.community.mediashare.puller.s0;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.config.ABSettingsDelegate;
import sg.bigo.live.uid.Uid;
import video.like.b0d;
import video.like.gh6;
import video.like.gpn;
import video.like.hrp;
import video.like.khq;
import video.like.ll2;
import video.like.qdp;
import video.like.u7e;
import video.like.vy7;

/* loaded from: classes7.dex */
public final class i0 extends j<VideoPost> {
    public static final /* synthetic */ int A = 0;
    private long j;
    private long k;
    private int n;
    private String q;

    /* renamed from: r, reason: collision with root package name */
    private String f7693r;

    /* renamed from: s, reason: collision with root package name */
    @Nullable
    private String f7694s;

    @Nullable
    private VideoPost t;
    private boolean l = false;

    /* renamed from: m, reason: collision with root package name */
    @NonNull
    private Uid f7692m = Uid.invalidUid();
    private final ArrayList o = new ArrayList();
    private boolean p = false;

    final class z implements b0d {
        final /* synthetic */ long v;
        final /* synthetic */ boolean w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ s0.b f7695x;
        final /* synthetic */ boolean y;
        final /* synthetic */ boolean z;

        z(boolean z, boolean z2, s0.b bVar, boolean z3, long j) {
            this.z = z;
            this.y = z2;
            this.f7695x = bVar;
            this.w = z3;
            this.v = j;
        }

        @Override // video.like.b0d
        public final void y(int i) {
            i0.this.P(i, this.f7695x, this.y);
        }

        @Override // video.like.b0d
        public final void z(byte b, ArrayList arrayList, HashMap hashMap) {
            boolean z = !"1".equals(hashMap.get("is_end"));
            i0 i0Var = i0.this;
            i0Var.b = z;
            String str = (String) hashMap.get("reserve");
            boolean z2 = this.z;
            if (z2 && "list_end".equals(str)) {
                i0Var.p = true;
            }
            boolean z3 = this.y;
            boolean z4 = !z3 && z2;
            if (z4 && i0Var.p) {
                arrayList.addAll(0, i0Var.o);
            } else if (i0Var.f7694s != null) {
                i0.E0(i0Var, arrayList);
            }
            if (z2) {
                i0Var.f7693r = str;
            } else {
                i0Var.q = str;
            }
            String str2 = (String) hashMap.get("constructing_list");
            if (str2 != null && str2.equals("1")) {
                qdp.y(new h0());
            }
            boolean y = u7e.y(arrayList);
            s0.b bVar = this.f7695x;
            if (y) {
                if (z3 && b == 0) {
                    i0Var.p0(true, arrayList, false, false);
                    khq.w().m(i0Var.f7692m, arrayList);
                }
                i0Var.U(0, bVar, z3);
                return;
            }
            if (!this.w) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    VideoPost videoPost = (VideoPost) it.next();
                    if (videoPost.e0() && !videoPost.y.isMyself()) {
                        int i = i0.A;
                        hrp.u("i0", "filter anonymity post " + videoPost.z);
                        it.remove();
                    }
                }
            }
            i0Var.q0(arrayList, z3);
            String str3 = (String) hashMap.get("next_postid");
            if (!u7e.y(arrayList)) {
                if (z2) {
                    i0Var.k = ((VideoPost) arrayList.get(0)).z;
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            i0Var.k = Long.parseLong(str3);
                        } catch (Exception unused) {
                            int i2 = i0.A;
                            hrp.x("i0", "parseNextPostId exception!");
                        }
                    }
                    if (i0Var.t != null) {
                        if (this.v == i0Var.t.z) {
                            arrayList.add(i0Var.t);
                        }
                    }
                } else {
                    i0Var.j = ((VideoPost) ll2.z(1, arrayList)).z;
                    if (!TextUtils.isEmpty(str3)) {
                        try {
                            i0Var.j = Long.parseLong(str3);
                        } catch (Exception unused2) {
                            int i3 = i0.A;
                            hrp.x("i0", "parseNextPostId exception!");
                        }
                    }
                }
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    VideoPost videoPost2 = (VideoPost) it2.next();
                    if (videoPost2.D0()) {
                        i0Var.o.add(videoPost2);
                        i0Var.n++;
                    }
                }
            }
            i0Var.p0(z3, arrayList, false, z4);
            if (z3 && b == 0) {
                khq.w().m(i0Var.f7692m, arrayList);
            }
            i0Var.U(arrayList.size(), bVar, z3);
        }
    }

    static void E0(i0 i0Var, ArrayList arrayList) {
        i0Var.getClass();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            VideoPost videoPost = (VideoPost) it.next();
            if (videoPost != null) {
                Iterator it2 = i0Var.o.iterator();
                while (it2.hasNext()) {
                    if (((VideoPost) it2.next()).z == videoPost.z) {
                        it.remove();
                    }
                }
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void A() {
    }

    @Nullable
    public final String F0() {
        return this.f7694s;
    }

    public final int G0() {
        return this.n;
    }

    public final void H0(List<gpn> list) {
        ArrayList arrayList = new ArrayList();
        for (gpn gpnVar : list) {
            VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
            videoSimpleItem.readFromProto(gpnVar, false);
            arrayList.add(videoSimpleItem.toVideoPost());
        }
        q0(arrayList, true);
        q(arrayList);
    }

    public final boolean I0() {
        return this.p;
    }

    public final void J0() {
        this.l = true;
    }

    public final void K0(@Nullable VideoPost videoPost, String str) {
        this.f7694s = str;
        this.t = videoPost;
        if (videoPost != null) {
            if ("1".equals(str)) {
                this.k = videoPost.z;
            } else {
                this.j = videoPost.z;
            }
        }
    }

    public final void L0(@NonNull Uid uid) {
        gh6.f(uid, "uid == null");
        this.f7692m = uid;
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final <R> void c(boolean z2, R r2, @Nullable s0.b bVar) {
        d(z2, bVar);
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final void d(boolean z2, @Nullable s0.b bVar) {
        String str = null;
        if (z2) {
            if (this.f7694s == null) {
                this.j = 0L;
                this.k = 0L;
                this.o.clear();
                this.p = false;
            }
            this.n = 0;
            this.q = null;
            this.f7693r = null;
        }
        try {
            boolean isMyself = this.f7692m.isMyself();
            String profileRecommendStrategy = ABSettingsDelegate.INSTANCE.getProfileRecommendStrategy();
            if (!isMyself && profileRecommendStrategy != null && profileRecommendStrategy.equals("1")) {
                str = "ab_a";
            }
            String str2 = str;
            vy7.z.getClass();
            vy7.z.u();
            boolean equals = "1".equals(this.f7694s);
            long j = equals ? this.k : this.j;
            String str3 = equals ? this.f7693r : this.q;
            sg.bigo.live.manager.video.x.W(z2 && ABSettingsConsumer.L2(), this.f7692m, (byte) 0, this.l, equals ? 12 : 30, j, str2, str3, this.f7694s, new z(equals, z2, bVar, isMyself, j));
        } catch (Exception unused) {
            P(9, bVar, z2);
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.j, sg.bigo.live.community.mediashare.puller.s0
    protected final void g0() {
        super.g0();
        this.j = 0L;
        this.f7692m = Uid.invalidUid();
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void h0() {
    }
}

~~~

## sg/bigo/live/community/mediashare/puller/e0.java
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

## sg/bigo/live/manager/video/x.java
~~~java
package sg.bigo.live.manager.video;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.fyber.inneractive.sdk.external.InneractiveMediationDefs;
import com.unity3d.services.ads.gmascar.utils.ScarConstants;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.push.localcache.LocalPushStats;
import com.yy.sdk.module.videocommunity.data.LiveSimpleItem;
import com.yy.sdk.module.videocommunity.data.MSenseArGroup;
import com.yy.sdk.module.videocommunity.data.MusicMagicGroup;
import com.yy.sdk.module.videocommunity.data.SMusicTypeInfo;
import com.yy.sdk.module.videocommunity.data.SVideoEffectInfos;
import com.yy.sdk.module.videocommunity.data.VideoDistanceItem;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import com.yy.sdk.protocol.videocommunity.PublishLinkData;
import com.yy.sdk.protocol.videocommunity.RecContext;
import com.yy.sdk.protocol.videocommunity.snsmsg.KKMsgAttriMapInfo;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.io.File;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.Vector;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import m.x.common.utils.Utils;
import m.x.common.utils.text.Extractor;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.aidl.RoomStruct;
import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
import sg.bigo.live.community.mediashare.livesquare.LiveSquareLuckyBoxDialog;
import sg.bigo.live.community.mediashare.puller.v;
import sg.bigo.live.database.content.KKProvider;
import sg.bigo.live.database.content.VideoEffectCacheProviderV2;
import sg.bigo.live.database.utils.MusicCacheHelper;
import sg.bigo.live.database.utils.MusicDetailDbUtil;
import sg.bigo.live.database.utils.SenseArMaterialWrapper;
import sg.bigo.live.filetransfer.OnMutiUploadListener;
import sg.bigo.live.filetransfer.ext.muti.utils.DownloadSwitcher;
import sg.bigo.live.home.newlive.proto.FirstLevelTabInfo;
import sg.bigo.live.produce.record.RecorderInputFragment;
import sg.bigo.live.recommend.OptType;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.utils.CommonSettingConsumerKt;
import video.like.a7j;
import video.like.ajk;
import video.like.ana;
import video.like.aqi;
import video.like.ara;
import video.like.ari;
import video.like.b0d;
import video.like.b6l;
import video.like.b7j;
import video.like.bds;
import video.like.bna;
import video.like.bqi;
import video.like.bra;
import video.like.bri;
import video.like.c7j;
import video.like.ckj;
import video.like.cna;
import video.like.cqi;
import video.like.d0d;
import video.like.d1d;
import video.like.d2m;
import video.like.d7j;
import video.like.daj;
import video.like.djj;
import video.like.dkj;
import video.like.dna;
import video.like.dqi;
import video.like.e7e;
import video.like.e7j;
import video.like.eaj;
import video.like.ejj;
import video.like.ejk;
import video.like.ekj;
import video.like.ena;
import video.like.enh;
import video.like.eqi;
import video.like.f7e;
import video.like.f7j;
import video.like.faj;
import video.like.fna;
import video.like.fpj;
import video.like.fpn;
import video.like.fvj;
import video.like.g7j;
import video.like.gaj;
import video.like.gn0;
import video.like.gri;
import video.like.gui;
import video.like.h7j;
import video.like.h83;
import video.like.hbs;
import video.like.hij;
import video.like.hmk;
import video.like.hoe;
import video.like.hrp;
import video.like.hui;
import video.like.hxe;
import video.like.hy8;
import video.like.iui;
import video.like.jfm;
import video.like.jmj;
import video.like.jpi;
import video.like.js4;
import video.like.jui;
import video.like.kmj;
import video.like.kn4;
import video.like.kp0;
import video.like.kpi;
import video.like.kqi;
import video.like.kvd;
import video.like.kvn;
import video.like.l5i;
import video.like.laj;
import video.like.lvn;
import video.like.lwa;
import video.like.m2b;
import video.like.m7r;
import video.like.mm8;
import video.like.mqi;
import video.like.ms4;
import video.like.n1l;
import video.like.naj;
import video.like.noi;
import video.like.o1d;
import video.like.o7b;
import video.like.ooi;
import video.like.oqi;
import video.like.oui;
import video.like.oyi;
import video.like.ozj;
import video.like.p1l;
import video.like.p3n;
import video.like.p6c;
import video.like.pki;
import video.like.q0i;
import video.like.qki;
import video.like.qqi;
import video.like.r8n;
import video.like.rli;
import video.like.s1l;
import video.like.sio;
import video.like.sli;
import video.like.sph;
import video.like.spi;
import video.like.sqi;
import video.like.srm;
import video.like.st1;
import video.like.t1l;
import video.like.t4m;
import video.like.t9j;
import video.like.tcf;
import video.like.tjf;
import video.like.tpi;
import video.like.tqa;
import video.like.tqi;
import video.like.tx7;
import video.like.u4m;
import video.like.u7e;
import video.like.u9j;
import video.like.uab;
import video.like.uji;
import video.like.ulj;
import video.like.uob;
import video.like.upi;
import video.like.uqa;
import video.like.uqi;
import video.like.v4m;
import video.like.v9j;
import video.like.vab;
import video.like.vlj;
import video.like.vp7;
import video.like.vqa;
import video.like.vqi;
import video.like.w9j;
import video.like.wjf;
import video.like.wlo;
import video.like.wp7;
import video.like.wpi;
import video.like.wqa;
import video.like.wqi;
import video.like.x29;
import video.like.xe7;
import video.like.xkh;
import video.like.xqa;
import video.like.xqi;
import video.like.xtk;
import video.like.xxe;
import video.like.y0j;
import video.like.y1g;
import video.like.y5m;
import video.like.y6j;
import video.like.yk3;
import video.like.ypi;
import video.like.yqa;
import video.like.yzj;
import video.like.z0j;
import video.like.zpi;

/* loaded from: classes3.dex */
public final class x {
    private static final Handler z = new Handler(Looper.getMainLooper());
    private static final Context y = gn0.w().getApplicationContext();

    /* renamed from: x, reason: collision with root package name */
    public static final byte f8351x = 1;
    public static final byte w = 1;
    public static int v = 0;
    public static final String[] u = {"new_user_auto_play_default0", "new_user_auto_play_exp1", "new_user_auto_play_exp2", "new_user_auto_play_exp3", "new_user_auto_play_exp4", "new_user_auto_play_exp5"};
    public static int a = 1;

    final class a implements q0i.z<List<MusicMagicGroup>> {
        final /* synthetic */ upi z;

        a(upi upiVar) {
            this.z = upiVar;
        }

        @Override // video.like.jh
        /* renamed from: call */
        public final void mo616call(Object obj) {
            enh.x().w(1, this.z, new sg.bigo.live.manager.video.n(this, (sio) obj));
        }
    }

    final class a0 extends u4m<z0j> {
        final /* synthetic */ fna val$listener;
        final /* synthetic */ y0j val$req;
        final /* synthetic */ long val$startTs;

        final class z implements Runnable {
            final /* synthetic */ int z;

            z(int i) {
                this.z = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                fna fnaVar = a0.this.val$listener;
                if (fnaVar != null) {
                    try {
                        fnaVar.G3(this.z);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        a0(fna fnaVar, y0j y0jVar, long j) {
            this.val$listener = fnaVar;
            this.val$req = y0jVar;
            this.val$startTs = j;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            tjf.w("VideoLetTag", "getNearByVideoPost failed", th);
            x.z.post(new z(i));
            f7e.y(this.val$req, null, -1L);
            String str = this.val$req.i;
            str.getClass();
            if (str.equals("WELOG_LATEST")) {
                if (i == 13) {
                    e7e.w((byte) 2, this.val$req.c).h();
                    return;
                } else {
                    e7e.w((byte) 2, this.val$req.c).f(i, -1, SystemClock.elapsedRealtime());
                    return;
                }
            }
            if (str.equals("WELOG_NEARBY")) {
                if (i == 13) {
                    e7e.w((byte) 3, this.val$req.c).h();
                } else {
                    e7e.w((byte) 3, this.val$req.c).f(i, -1, SystemClock.elapsedRealtime());
                }
            }
        }

        @Override // video.like.t4m
        public void onResponse(z0j z0jVar) {
            x.f(this.val$listener, z0jVar);
            f7e.y(this.val$req, z0jVar, SystemClock.elapsedRealtime() - this.val$startTs);
            String str = this.val$req.i;
            str.getClass();
            if (str.equals("WELOG_LATEST")) {
                e7e.w((byte) 2, this.val$req.c).f(z0jVar.h, z0jVar.j.size(), SystemClock.elapsedRealtime());
            } else if (str.equals("WELOG_NEARBY")) {
                e7e.w((byte) 3, this.val$req.c).f(z0jVar.h, z0jVar.j.size(), SystemClock.elapsedRealtime());
            }
        }
    }

    final class b extends u4m<kpi> {
        final /* synthetic */ u4m val$listener;

        b(u4m u4mVar) {
            this.val$listener = u4mVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            u4m u4mVar = this.val$listener;
            if (u4mVar != null) {
                u4mVar.onFail(th, i);
            }
        }

        @Override // video.like.t4m
        public void onResponse(kpi kpiVar) {
            u4m u4mVar = this.val$listener;
            if (u4mVar != null) {
                u4mVar.onResponse(kpiVar);
            }
        }
    }

    public interface b0 {
        void y(int i);

        void z();
    }

    final class c extends u4m<tpi> {
        final /* synthetic */ xqa val$listener;
        final /* synthetic */ int val$startIndex;

        final class z implements Runnable {
            final /* synthetic */ int z;

            z(int i) {
                this.z = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                xqa xqaVar = c.this.val$listener;
                if (xqaVar != null) {
                    try {
                        xqaVar.rb(this.z);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        c(int i, xqa xqaVar) {
            this.val$startIndex = i;
            this.val$listener = xqaVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            x.z.post(new z(i));
        }

        @Override // video.like.t4m
        public void onResponse(tpi tpiVar) {
            int i = tpiVar.y;
            if (i == 0) {
                x.c(this.val$listener, tpiVar);
            } else {
                onFail(null, i);
            }
        }
    }

    public interface c0 {
        void y();

        void z(jui juiVar);
    }

    final class d extends u4m<qki> {
        final /* synthetic */ byte val$action;
        final /* synthetic */ long val$id;
        final /* synthetic */ vqa val$listener;

        final class z implements Runnable {
            z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                vqa vqaVar = d.this.val$listener;
                if (vqaVar != null) {
                    try {
                        vqaVar.d8(1);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        d(vqa vqaVar, long j, byte b) {
            this.val$listener = vqaVar;
            this.val$id = j;
            this.val$action = b;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            x.z.post(new z());
        }

        @Override // video.like.t4m
        public void onResponse(qki qkiVar) {
            x.g(this.val$id, this.val$action, qkiVar, this.val$listener);
        }
    }

    public interface d0 {
        void R(HashMap hashMap);

        void z();
    }

    final class e extends u4m<com.yy.sdk.protocol.partial.y> {
        private com.yy.sdk.protocol.partial.y mWrapper;
        final /* synthetic */ boolean val$isHotPopular;
        final /* synthetic */ boolean val$isLiveSingleSlide;
        final /* synthetic */ m2b val$listener;
        final /* synthetic */ int val$liveSingleListSlideType;
        final /* synthetic */ ejk val$params;
        final /* synthetic */ boolean val$reportVisitor;
        final /* synthetic */ y0j val$req;
        final /* synthetic */ long val$startMs;

        final class z implements Runnable {
            final /* synthetic */ int z;

            z(int i) {
                this.z = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                m2b m2bVar = e.this.val$listener;
                if (m2bVar != null) {
                    m2bVar.z(this.z);
                }
            }
        }

        e(ejk ejkVar, m2b m2bVar, y0j y0jVar, int i, long j, boolean z2, boolean z3, boolean z4) {
            this.val$params = ejkVar;
            this.val$listener = m2bVar;
            this.val$req = y0jVar;
            this.val$liveSingleListSlideType = i;
            this.val$startMs = j;
            this.val$reportVisitor = z2;
            this.val$isHotPopular = z3;
            this.val$isLiveSingleSlide = z4;
        }

        @Override // video.like.u2l
        public com.yy.sdk.protocol.partial.y createNewInstance() {
            try {
                boolean z2 = this.val$params.f12761r;
                if (z2) {
                    if (this.mWrapper == null) {
                    }
                    return this.mWrapper;
                }
                if (z2) {
                    this.mWrapper = new com.yy.sdk.protocol.partial.z();
                } else {
                    this.mWrapper = new ajk();
                }
                return this.mWrapper;
            } catch (IllegalAccessException e) {
                tjf.w("VideoLetTag", "", e);
                return null;
            } catch (InstantiationException e2) {
                tjf.w("VideoLetTag", "", e2);
                return null;
            }
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            hrp.w("VideoLetTag", "handleVideoResponse error", th);
            if (this.val$reportVisitor) {
                sg.bigo.live.pref.z.x().u0.a(true);
            }
            x.z.post(new z(i));
            f7e.y(this.val$req, null, -1L);
            boolean equals = "WELOG_FEATURED".equals(this.val$req.i);
            boolean equals2 = "WELOG_FOLLOW_V2".equals(this.val$req.i);
            byte b = this.val$isHotPopular ? (byte) 1 : equals ? (byte) 5 : equals2 ? (byte) 7 : this.val$isLiveSingleSlide ? (byte) 9 : (byte) 0;
            e7e w = e7e.w(b, this.val$req.c);
            if (b == 1) {
                String str = (String) this.val$params.d.get("new_maintab_ab");
                w.n(str);
                if (str != null && str.equals("1")) {
                    w.i(Integer.valueOf(this.val$params.c0), "has_custom_video_flow");
                    w.i(Long.valueOf(this.val$params.d0), "custom_video_flow_before_update_cost");
                    w.i(Long.valueOf(this.val$params.e0), "custom_video_flow_and_updated_cost");
                }
            }
            w.i(getExtrasJson(), "linkd_detail");
            if (this.val$isHotPopular || equals || equals2 || this.val$isLiveSingleSlide) {
                if (i == 13) {
                    w.h();
                } else {
                    w.f(i, -1, SystemClock.elapsedRealtime());
                }
            }
            hoe.z.getClass();
            LikeBaseReporter likeBaseReporter = LikeBaseReporter.getInstance(0, hoe.class);
            Intrinsics.checkNotNullExpressionValue(likeBaseReporter, "getInstance(...)");
            hoe hoeVar = (hoe) likeBaseReporter;
            if (hxe.z(this.val$params.b) && this.val$params.v == 1 && i == 13) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.val$startMs;
                String str2 = this.val$req.j.reserve.get(RecContext.RESERVE_KEY_FIRST_LABEL);
                String str3 = this.val$req.j.reserve.get(RecContext.RESERVE_KEY_SECOND_LABEL);
                y0j y0jVar = this.val$req;
                hoeVar.z(0, elapsedRealtime, str2, str3, y0jVar.i, Integer.valueOf(y0jVar.g), this.val$req.j.reserve.get("req_from"), this.val$req.j.reserve.get("refer_from"), this.val$req.j.reserve.get(RecContext.RESERVE_KEY_REQUEST_TYPE), this.val$req.j.reserve.get(RecContext.RESERVE_KEY_DISPLAY_TYPE), false, this.val$params.f12761r, null, 0, i);
            }
        }

        @Override // video.like.t4m
        public void onResponse(com.yy.sdk.protocol.partial.y yVar) {
            x.i(yVar, this.val$listener, this.val$req, this.val$params, getExtrasJson(), this.val$liveSingleListSlideType);
            markTimePoint("biz.end");
            int size = yVar.k().size();
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.val$startMs;
            hoe.z.getClass();
            LikeBaseReporter likeBaseReporter = LikeBaseReporter.getInstance(0, hoe.class);
            Intrinsics.checkNotNullExpressionValue(likeBaseReporter, "getInstance(...)");
            hoe hoeVar = (hoe) likeBaseReporter;
            if (hxe.z(this.val$params.b) && this.val$params.v == 1) {
                String str = this.val$req.j.reserve.get(RecContext.RESERVE_KEY_FIRST_LABEL);
                String str2 = this.val$req.j.reserve.get(RecContext.RESERVE_KEY_SECOND_LABEL);
                y0j y0jVar = this.val$req;
                hoeVar.z(size, elapsedRealtime, str, str2, y0jVar.i, Integer.valueOf(y0jVar.g), this.val$req.j.reserve.get("req_from"), this.val$req.j.reserve.get("refer_from"), this.val$req.j.reserve.get(RecContext.RESERVE_KEY_REQUEST_TYPE), this.val$req.j.reserve.get(RecContext.RESERVE_KEY_DISPLAY_TYPE), yVar.z(), this.val$params.f12761r, yVar.u(), yVar.i(), yVar.g());
            }
        }
    }

    public interface e0 {
        void onFail(int i);

        void z(ArrayList arrayList, boolean z);
    }

    final class f extends u4m<h7j> {
        final /* synthetic */ dna val$listener;

        final class z implements Runnable {
            z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    f.this.val$listener.Ad(13);
                } catch (RemoteException unused) {
                }
            }
        }

        f(dna dnaVar) {
            this.val$listener = dnaVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            x.z.post(new z());
        }

        @Override // video.like.t4m
        public void onResponse(h7j h7jVar) {
            dna dnaVar = this.val$listener;
            if (dnaVar != null) {
                x.u(dnaVar, h7jVar);
            }
        }
    }

    public interface f0 {
        void y(int i);

        void z();
    }

    final class g extends u4m<b7j> {
        final /* synthetic */ bna val$listener;

        final class z implements Runnable {
            z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    g.this.val$listener.O7(13);
                } catch (RemoteException unused) {
                }
            }
        }

        g(bna bnaVar) {
            this.val$listener = bnaVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            x.z.post(new z());
        }

        @Override // video.like.t4m
        public void onResponse(b7j b7jVar) {
            bna bnaVar = this.val$listener;
            if (bnaVar != null) {
                x.x(bnaVar, b7jVar);
            }
        }
    }

    final class h extends u4m<f7j> {
        final /* synthetic */ dna val$listener;

        final class z implements Runnable {
            z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    h.this.val$listener.Ad(13);
                } catch (RemoteException unused) {
                }
            }
        }

        h(dna dnaVar) {
            this.val$listener = dnaVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            x.z.post(new z());
        }

        @Override // video.like.t4m
        public void onResponse(f7j f7jVar) {
            dna dnaVar = this.val$listener;
            if (dnaVar != null) {
                x.v(dnaVar, f7jVar);
            }
        }
    }

    final class i extends v4m<eaj> {
        final /* synthetic */ b0d val$listener;

        i(b0d b0dVar) {
            this.val$listener = b0dVar;
        }

        @Override // video.like.t4m
        public String getTimePoints() {
            return super.getTimePoints();
        }

        @Override // video.like.t4m
        public void markTimePoint(String str) {
            super.markTimePoint(str);
        }

        @Override // video.like.t4m
        public void markTimePoint(String str, long j) {
            super.markTimePoint(str, j);
        }

        @Override // video.like.t4m
        public boolean needRawResponse() {
            return super.needRawResponse();
        }

        @Override // video.like.t4m
        public void onError(int i) {
            h83.x(i, "onError: ", "VideoLetTag");
            super.onError(i);
        }

        @Override // video.like.t4m
        public void onPartialResponse(byte b, ByteBuffer byteBuffer, int i, boolean z) {
            super.onPartialResponse(b, byteBuffer, i, z);
        }

        @Override // video.like.t4m
        public void onRemoveSend(boolean z) {
            super.onRemoveSend(z);
        }

        @Override // video.like.t4m
        public void onResponse(ByteBuffer byteBuffer, boolean z, int i, int i2, String str) {
            super.onResponse(byteBuffer, z, i, i2, str);
        }

        @Override // video.like.t4m
        public void onResponse(eaj eajVar) {
            b0d b0dVar = this.val$listener;
            byte b = x.f8351x;
            if (b0dVar != null) {
                ArrayList<VideoPost> arrayList = eajVar.g;
                if (arrayList != null) {
                    Iterator<VideoPost> it = arrayList.iterator();
                    while (it.hasNext()) {
                        VideoPost next = it.next();
                        next.J0();
                        HashMap<Short, Integer> hashMap = next.C;
                        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 13)) {
                            next.f6373r = 0;
                        } else {
                            Integer num = hashMap.get((short) 13);
                            next.f6373r = num == null ? 0 : num.intValue();
                        }
                        if (hashMap.size() <= 0 || !hashMap.containsKey((short) 34)) {
                            next.f6374s = 0;
                        } else {
                            Integer num2 = hashMap.get((short) 34);
                            next.f6374s = num2 == null ? 0 : num2.intValue();
                        }
                    }
                }
                kvd.J(false, b0dVar, (byte) 0, eajVar.g, null);
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            tjf.x("VideoLetTag", "getVideoPostById timeout");
            kvd.I(this.val$listener, 13);
        }
    }

    final class j extends t4m<w9j> {
        final /* synthetic */ kvn val$wrapper;

        j(kvn kvnVar) {
            this.val$wrapper = kvnVar;
        }

        @Override // video.like.t4m
        public void onResponse(w9j w9jVar) {
            int i = w9jVar.f;
            x.h(w9jVar.i, w9jVar.g, this.val$wrapper);
        }

        @Override // video.like.t4m
        public void onTimeout() {
            kvn kvnVar = this.val$wrapper;
            if (kvnVar != null) {
                try {
                    kvnVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class k extends t4m<gaj> {
        final /* synthetic */ kvn val$wrapper;

        k(kvn kvnVar) {
            this.val$wrapper = kvnVar;
        }

        @Override // video.like.t4m
        public void onResponse(gaj gajVar) {
            int i = gajVar.f;
            x.h(gajVar.h, gajVar.g, this.val$wrapper);
        }

        @Override // video.like.t4m
        public void onTimeout() {
            kvn kvnVar = this.val$wrapper;
            if (kvnVar != null) {
                try {
                    kvnVar.onOpFailed(13);
                } catch (RemoteException unused) {
                }
            }
        }
    }

    final class l extends u4m<u9j> {
        final /* synthetic */ b0d val$listener;
        final /* synthetic */ boolean val$needFastResponse;
        final /* synthetic */ t9j val$req;
        final /* synthetic */ long val$startTs;

        l(b0d b0dVar, t9j t9jVar, boolean z, long j) {
            this.val$listener = b0dVar;
            this.val$req = t9jVar;
            this.val$needFastResponse = z;
            this.val$startTs = j;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            kvd.I(this.val$listener, i);
            f7e.y(this.val$req, null, -1L);
        }

        @Override // video.like.t4m
        public void onResponse(u9j u9jVar) {
            m7r.f15999x = SystemClock.elapsedRealtime();
            boolean z = this.val$needFastResponse;
            b0d b0dVar = this.val$listener;
            byte b = x.f8351x;
            if (b0dVar != null) {
                kvd.J(z, b0dVar, u9jVar.h, u9jVar.i, u9jVar.k);
            }
            f7e.y(this.val$req, u9jVar, SystemClock.elapsedRealtime() - this.val$startTs);
        }
    }

    final class m extends t4m<vlj> {
        final /* synthetic */ bra val$listener;
        final /* synthetic */ o1d val$wrapper;

        final class z implements Runnable {
            z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                bra braVar = m.this.val$listener;
                if (braVar != null) {
                    try {
                        braVar.ve(13);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        m(o1d o1dVar, bra braVar) {
            this.val$wrapper = o1dVar;
            this.val$listener = braVar;
        }

        @Override // video.like.t4m
        public void onResponse(vlj vljVar) {
            o1d o1dVar = this.val$wrapper;
            byte b = x.f8351x;
            if (o1dVar != null) {
                try {
                    int i = vljVar.h;
                    if (i == 0) {
                        o1dVar.d9(vljVar.f, vljVar.g, vljVar.h().uintValue(), vljVar.h);
                    } else {
                        o1dVar.ve(i);
                    }
                } catch (Exception unused) {
                }
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            x.z.post(new z());
        }
    }

    final class n extends y5m<wp7> {
        final /* synthetic */ y5m val$callback;

        n(y5m y5mVar) {
            this.val$callback = y5mVar;
        }

        @Override // video.like.y5m
        public void onUIResponse(wp7 wp7Var) {
            y5m y5mVar = this.val$callback;
            if (y5mVar != null) {
                y5mVar.onUIResponse(wp7Var);
            }
        }

        @Override // video.like.y5m
        public void onUITimeout() {
            y5m y5mVar = this.val$callback;
            if (y5mVar != null) {
                y5mVar.onUITimeout();
            }
        }
    }

    final class o extends u4m<dkj> {
        final /* synthetic */ yqa val$listener;
        final /* synthetic */ int val$startIndex;

        final class z implements Runnable {
            z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                yqa yqaVar = o.this.val$listener;
                if (yqaVar != null) {
                    try {
                        yqaVar.W2();
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        o(yqa yqaVar, int i) {
            this.val$listener = yqaVar;
            this.val$startIndex = i;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            x.z.post(new z());
        }

        @Override // video.like.t4m
        public void onResponse(dkj dkjVar) {
            x.d(this.val$listener, dkjVar);
        }
    }

    final class p extends y5m<kmj> {
        final /* synthetic */ o7b val$listener;

        p(o7b o7bVar) {
            this.val$listener = o7bVar;
        }

        @Override // video.like.y5m
        public void onUIResponse(kmj kmjVar) {
            int i = kmjVar.y;
            try {
                if (i == 0 || i == 200) {
                    this.val$listener.w();
                } else {
                    this.val$listener.onOpFailed(i);
                }
            } catch (RemoteException unused) {
            }
        }

        @Override // video.like.y5m
        public void onUITimeout() {
            try {
                this.val$listener.onOpFailed(13);
            } catch (RemoteException unused) {
            }
        }
    }

    final class q extends y5m<sli> {
        final /* synthetic */ b0 val$callback;

        q(b0 b0Var) {
            this.val$callback = b0Var;
        }

        @Override // video.like.y5m
        public void onUIResponse(sli sliVar) {
            b0 b0Var = this.val$callback;
            if (b0Var != null) {
                b0Var.y(sliVar.y);
            }
        }

        @Override // video.like.y5m
        public void onUITimeout() {
            b0 b0Var = this.val$callback;
            if (b0Var != null) {
                b0Var.z();
            }
        }
    }

    final class r extends t4m<ejj> {
        final /* synthetic */ f0 val$callback;

        r(f0 f0Var) {
            this.val$callback = f0Var;
        }

        @Override // video.like.t4m
        public void onResponse(ejj ejjVar) {
            f0 f0Var = this.val$callback;
            if (f0Var != null) {
                f0Var.y(ejjVar.y);
            }
        }

        @Override // video.like.t4m
        public void onTimeout() {
            f0 f0Var = this.val$callback;
            if (f0Var != null) {
                f0Var.z();
            }
        }
    }

    final class s extends u4m<jui> {
        final /* synthetic */ c0 val$callback;

        s(c0 c0Var) {
            this.val$callback = c0Var;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            this.val$callback.y();
        }

        @Override // video.like.t4m
        public void onResponse(jui juiVar) {
            this.val$callback.z(juiVar);
        }
    }

    final class t extends u4m<hui> {
        final /* synthetic */ d0 val$callback;

        t(d0 d0Var) {
            this.val$callback = d0Var;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            d0 d0Var = this.val$callback;
            if (d0Var != null) {
                d0Var.z();
            }
        }

        @Override // video.like.t4m
        public void onResponse(hui huiVar) {
            d0 d0Var = this.val$callback;
            if (d0Var == null || huiVar == null) {
                return;
            }
            d0Var.R(huiVar.y);
        }
    }

    final class u implements q0i.z<Vector<SVideoEffectInfos>> {
        final /* synthetic */ oqi z;

        u(oqi oqiVar) {
            this.z = oqiVar;
        }

        @Override // video.like.jh
        /* renamed from: call */
        public final void mo616call(Object obj) {
            s1l.v().y(this.z, new sg.bigo.live.manager.video.m(this, (sio) obj));
        }
    }

    final class v extends u4m<xqi> {
        final /* synthetic */ u4m val$callback;

        v(u4m u4mVar) {
            this.val$callback = u4mVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            u4m u4mVar = this.val$callback;
            if (u4mVar != null) {
                u4mVar.onFail(th, i);
            }
        }

        @Override // video.like.t4m
        public void onResponse(xqi xqiVar) {
            u4m u4mVar = this.val$callback;
            if (u4mVar != null) {
                u4mVar.onResponse(xqiVar);
            }
        }
    }

    final class w implements q0i.z<List<MSenseArGroup>> {
        final /* synthetic */ kqi z;

        w(kqi kqiVar) {
            this.z = kqiVar;
        }

        @Override // video.like.jh
        /* renamed from: call */
        public final void mo616call(Object obj) {
            enh.x().w(1, this.z, new sg.bigo.live.manager.video.j(this, (sio) obj));
        }
    }

    /* renamed from: sg.bigo.live.manager.video.x$x, reason: collision with other inner class name */
    final class C0930x extends y5m<zpi> {
        final /* synthetic */ y5m val$callback;

        C0930x(y5m y5mVar) {
            this.val$callback = y5mVar;
        }

        @Override // video.like.y5m
        public void onUIResponse(zpi zpiVar) {
            y5m y5mVar = this.val$callback;
            if (y5mVar != null) {
                y5mVar.onUIResponse(zpiVar);
            }
        }

        @Override // video.like.y5m
        public void onUITimeout() {
            y5m y5mVar = this.val$callback;
            if (y5mVar != null) {
                y5mVar.onUITimeout();
            }
        }
    }

    final class y extends y5m<vqi> {
        final /* synthetic */ y5m val$callback;

        y(y5m y5mVar) {
            this.val$callback = y5mVar;
        }

        @Override // video.like.y5m
        public void onUIResponse(vqi vqiVar) {
            y5m y5mVar = this.val$callback;
            if (y5mVar != null) {
                y5mVar.onUIResponse(vqiVar);
            }
        }

        @Override // video.like.y5m
        public void onUITimeout() {
            y5m y5mVar = this.val$callback;
            if (y5mVar != null) {
                y5mVar.onUITimeout();
            }
        }
    }

    final class z extends u4m<ooi> {
        final /* synthetic */ int val$fromPage;
        final /* synthetic */ int val$hashCode;
        final /* synthetic */ uqa val$listener;
        final /* synthetic */ noi val$req;
        final /* synthetic */ long val$startTime;

        /* renamed from: sg.bigo.live.manager.video.x$z$z, reason: collision with other inner class name */
        final class RunnableC0931z implements Runnable {
            final /* synthetic */ int z;

            RunnableC0931z(int i) {
                this.z = i;
            }

            @Override // java.lang.Runnable
            public final void run() {
                uqa uqaVar = z.this.val$listener;
                if (uqaVar != null) {
                    try {
                        uqaVar.Ba(this.z);
                    } catch (RemoteException unused) {
                    }
                }
            }
        }

        z(int i, long j, noi noiVar, int i2, uqa uqaVar) {
            this.val$hashCode = i;
            this.val$startTime = j;
            this.val$req = noiVar;
            this.val$fromPage = i2;
            this.val$listener = uqaVar;
        }

        @Override // video.like.u4m
        public void onFail(Throwable th, int i) {
            if (this.val$hashCode != 0) {
                long currentTimeMillis = System.currentTimeMillis();
                h83.w(this.val$fromPage, hy8.v(sph.v(), 0, 2, this.val$req.uri(), currentTimeMillis, System.currentTimeMillis() - this.val$startTime), "topic_page_type");
            }
            tjf.w("VideoLetTag", "fetchCloudMusicInfosWithIds failed", th);
            x.z.post(new RunnableC0931z(i));
        }

        @Override // video.like.t4m
        public void onResponse(ooi ooiVar) {
            if (this.val$hashCode != 0) {
                h83.w(this.val$fromPage, hy8.w(System.currentTimeMillis(), sph.v(), 0, ooiVar.i, 0, System.currentTimeMillis() - this.val$startTime, 2, this.val$req.uri()), "topic_page_type");
            }
            x.b(this.val$listener, ooiVar);
        }
    }

    private static void A(int[] iArr, uqa uqaVar, int i2, int i3, int i4) throws RemoteException, YYServiceUnboundException {
        noi noiVar = new noi();
        noiVar.c = 48;
        int i5 = 0;
        noiVar.f = Utils.o(y, false);
        int i6 = hbs.d;
        noiVar.g = fvj.a();
        int length = iArr.length;
        while (i5 < length) {
            i5 = tx7.y(iArr[i5], noiVar.h, i5, 1);
        }
        noiVar.i = i2;
        long currentTimeMillis = System.currentTimeMillis();
        if (i4 != 0) {
            h83.w(i3, hy8.x(sph.v(), 0, i4, 2, noiVar.uri(), currentTimeMillis), "topic_page_type");
        }
        enh.x().w(1, noiVar, new z(i4, currentTimeMillis, noiVar, i3, uqaVar));
    }

    public static void B(long j2, y5m<wp7> y5mVar) throws YYServiceUnboundException {
        vp7 vp7Var = new vp7();
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(Long.valueOf(j2));
        vp7Var.f20122x = arrayList;
        vp7Var.z = 48;
        s1l.v().y(vp7Var, new n(y5mVar));
    }

    public static q0i<Vector<SVideoEffectInfos>> C(int i2, int i3, int i4) {
        oqi oqiVar = new oqi();
        oqiVar.y = yk3.z.v();
        oqiVar.z = s1l.v().u();
        oqiVar.f17077x = i3;
        oqiVar.w = i2;
        oqiVar.u = Utils.k(gn0.w());
        oqiVar.v = Utils.o(gn0.w(), false);
        Vector<Integer> vector = new Vector<>();
        vector.add(Integer.valueOf(i4));
        oqiVar.b = vector;
        return q0i.x(new u(oqiVar));
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.util.Map] */
    public static void D(@NonNull List list, HashMap hashMap, u4m u4mVar) throws YYServiceUnboundException {
        jpi jpiVar = new jpi();
        jpiVar.w = yk3.z.v();
        jpiVar.y = 48;
        jpiVar.f15029x = s1l.v().u();
        jpiVar.v = list;
        HashMap hashMap2 = new HashMap();
        jpiVar.u = hashMap2;
        hashMap2.putAll(hashMap);
        jpiVar.u.put("platform", "2");
        jpiVar.u.put("client_version", fvj.b());
        enh.x().w(2, jpiVar, new sg.bigo.live.manager.video.o(u4mVar));
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Object, java.util.Map] */
    public static void E(@NonNull List<Integer> list, u4m<kpi> u4mVar) throws YYServiceUnboundException {
        jpi jpiVar = new jpi();
        jpiVar.w = yk3.z.v();
        jpiVar.y = 48;
        jpiVar.f15029x = s1l.v().u();
        jpiVar.v = list;
        jpiVar.u.put("platform", "2");
        jpiVar.u.put("client_version", fvj.b());
        jpiVar.u.put("country_code", yk3.f());
        enh.x().w(2, jpiVar, new b(u4mVar));
    }

    public static void F(int i2, int i3, byte b2, wqa.z zVar) {
        uji ujiVar = new uji();
        ujiVar.d = i2;
        ujiVar.f = i3;
        ujiVar.g = b2;
        enh.x().w(1, ujiVar, new sg.bigo.live.manager.video.s(zVar));
    }

    public static void G(int i2, int i3, int i4, xqa xqaVar) {
        spi spiVar = new spi();
        spiVar.y = Utils.o(y, false);
        spiVar.f18812x = i2;
        spiVar.w = i3;
        spiVar.v = i4;
        enh.x().w(1, spiVar, new c(i3, xqaVar));
    }

    public static q0i H(int i2, int i3) throws YYServiceUnboundException {
        wpi wpiVar = new wpi();
        wpiVar.c = sg.bigo.live.storage.x.z();
        wpiVar.d = 48;
        wpiVar.g = i2;
        wpiVar.h = i3;
        wpiVar.i = 20;
        wpiVar.j = xtk.y;
        wpiVar.k = Utils.o(gn0.w(), false);
        wpiVar.l = Utils.k(gn0.w());
        return q0i.x(new sg.bigo.live.manager.video.l(wpiVar));
    }

    public static q0i<List<MusicMagicGroup>> I() throws YYServiceUnboundException {
        upi upiVar = new upi();
        upiVar.c = sg.bigo.live.storage.x.z();
        upiVar.d = 48;
        upiVar.g = xtk.y;
        upiVar.h = Utils.o(gn0.w(), false);
        return q0i.x(new a(upiVar));
    }

    public static void J(long[] jArr, y5m<zpi> y5mVar) throws YYServiceUnboundException {
        ypi ypiVar = new ypi();
        ypiVar.b = s1l.v().u();
        for (long j2 : jArr) {
            ypiVar.c.add(Long.valueOf(j2));
        }
        s1l.v().y(ypiVar, new C0930x(y5mVar));
    }

    public static void K(t4m<bqi> t4mVar) {
        aqi aqiVar = new aqi();
        aqiVar.z = s1l.v().u();
        aqiVar.y = xtk.b;
        int i2 = gn0.u;
        int i3 = hbs.d;
        aqiVar.w = fvj.a();
        aqiVar.v = Utils.o(gn0.w(), false);
        aqiVar.u = Utils.j(gn0.w());
        s1l.v().y(aqiVar, t4mVar);
    }

    public static void L(int i2, int i3, int i4, t4m<dqi> t4mVar) {
        cqi cqiVar = new cqi();
        cqiVar.z = s1l.v().u();
        cqiVar.v = xtk.b;
        cqiVar.c = Utils.o(gn0.w(), false);
        int i5 = hbs.d;
        cqiVar.b = fvj.a();
        cqiVar.d = Utils.j(gn0.w());
        cqiVar.y = i2;
        cqiVar.f12040x = i3;
        cqiVar.w = i4;
        s1l.v().y(cqiVar, t4mVar);
    }

    public static void M(String str, int i2, int i3, boolean z2, yqa yqaVar) throws RemoteException, YYServiceUnboundException {
        ckj ckjVar = new ckj();
        ckjVar.z = 48;
        ckjVar.y = s1l.v().u();
        ckjVar.f11972x = str;
        ckjVar.w = i2;
        ckjVar.v = i3;
        if (z2) {
            ckjVar.u.put("likee_live_scene", InneractiveMediationDefs.SHOW_HOUSE_AD_YES);
        }
        enh.x().w(1, ckjVar, new o(yqaVar, i2));
    }

    public static void N(int i2, int i3, int i4, int i5, String str, byte b2, Map map, t4m t4mVar) throws RemoteException, YYServiceUnboundException {
        eqi eqiVar = new eqi();
        RecContext recContext = new RecContext();
        recContext.setIs64(true);
        recContext.fillDataCommon(gn0.w(), r8n.w(), null);
        eqiVar.k(s1l.v().u());
        eqiVar.g(recContext);
        eqiVar.a(i2);
        eqiVar.i(1);
        eqiVar.d(i4);
        eqiVar.e(i5);
        eqiVar.f(i3);
        eqiVar.h(str);
        eqiVar.j(b2);
        if (map != null && !map.isEmpty()) {
            eqiVar.x().putAll(map);
        }
        s1l.v().y(eqiVar, new sg.bigo.live.manager.video.p(t4mVar));
        tjf.x("VideoLetTag", "fetchShortVideoMusicDetail2 scene:" + ((int) eqiVar.u()) + ", " + eqiVar);
    }

    public static void O(tqa tqaVar, int i2, int i3) throws RemoteException, YYServiceUnboundException {
        sqi sqiVar = new sqi();
        sqiVar.c = 48;
        Context context = y;
        sqiVar.f = Utils.o(context, false);
        int i4 = hbs.d;
        sqiVar.g = fvj.a();
        sqiVar.h = (byte) i2;
        sqiVar.j = i3;
        sqiVar.i = Utils.j(context);
        enh.x().w(1, sqiVar, new sg.bigo.live.manager.video.t(tqaVar, i2, i3));
        hrp.u("xlog_Mus", "fetchShortVideoMusicType " + sqiVar);
    }

    public static void P(int[] iArr, uqa uqaVar) throws RemoteException, YYServiceUnboundException {
        A(iArr, uqaVar, 1, 0, 0);
    }

    public static void Q(long[] jArr, y5m<vqi> y5mVar) throws YYServiceUnboundException {
        uqi uqiVar = new uqi();
        uqiVar.z = 48;
        uqiVar.y = s1l.v().u();
        for (long j2 : jArr) {
            uqiVar.f19704x.add(Long.valueOf(j2));
        }
        s1l.v().y(uqiVar, new y(y5mVar));
    }

    public static void R(long j2, int i2, d0 d0Var) {
        gui guiVar = new gui();
        guiVar.y = j2;
        guiVar.f13790x = (byte) 1;
        int i3 = gn0.u;
        int i4 = hbs.d;
        guiVar.w = fvj.a();
        HashMap hashMap = new HashMap(5);
        guiVar.v = hashMap;
        hashMap.put(1, Integer.valueOf(xtk.z));
        guiVar.v.put(9, 2);
        guiVar.v.put(4, Integer.valueOf(xtk.y));
        guiVar.v.put(5, Integer.valueOf(xtk.c));
        guiVar.v.put(7, Integer.valueOf(xtk.c));
        if (kp0.u() != null && kp0.u().z()) {
            guiVar.v.put(10, 1);
        }
        guiVar.g = xtk.h;
        guiVar.u = i2;
        guiVar.b = Utils.o(gn0.w(), false);
        guiVar.c = Utils.k(gn0.w());
        guiVar.d = new HashMap(0);
        s1l.v().y(guiVar, new t(d0Var));
    }

    public static void S(long j2, int i2, @NonNull String str, @NonNull String str2, @NonNull HashMap hashMap, @NonNull lwa lwaVar, int i3) {
        gri griVar = new gri();
        griVar.V(j2);
        griVar.S();
        griVar.P(i2);
        griVar.Q(str);
        griVar.R(str2);
        griVar.U(hashMap);
        x29 N = griVar.N();
        N.fillDataCommon(gn0.w(), r8n.w(), null);
        N.D = f8351x;
        N.E = UUID.randomUUID().toString();
        N.F = wjf.a(gn0.w());
        N.y = 10;
        griVar.T(N);
        griVar.O().put("support_super_topic", "1");
        y1g y1gVar = new y1g(lwaVar);
        n1l.z y2 = p1l.y(griVar);
        y2.c(true);
        long currentTimeMillis = System.currentTimeMillis();
        hy8.x(sph.v(), 0, i3, 2, griVar.uri(), currentTimeMillis).with("topic_page_type", (Object) 9).report();
        s1l.v().w(griVar, new v0(currentTimeMillis, griVar, y1gVar), y2.z());
    }

    private static void T(ejk ejkVar, com.yy.sdk.protocol.partial.y yVar, ArrayList arrayList) {
        if (ejkVar.d() || (ejkVar.b.equals("WELOG_LIVE_HOMEPAGE_BOTTOM") && FirstLevelTabInfo.LABEL_POPULAR.equals(ejkVar.f12760m))) {
            U(ejkVar.e(), yVar.u(), arrayList, OptType.DEFAULT, false);
        } else if (ejkVar.c()) {
            U(ejkVar.e(), yVar.u(), arrayList, OptType.HOT, false);
        } else if (TextUtils.equals(ejkVar.b, "WELOG_LIVE_PREPAGE_SUP_REC")) {
            U(ejkVar.e(), yVar.u(), arrayList, OptType.HOT, true);
        }
    }

    private static void U(boolean z2, String str, @NonNull ArrayList arrayList, OptType optType, boolean z3) {
        int size = arrayList.size();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (int i2 = 0; i2 < size; i2++) {
            RoomStruct roomStruct = ((VideoSimpleItem) arrayList.get(i2)).roomStruct;
            if (roomStruct != null) {
                linkedHashSet.add(Long.valueOf(roomStruct.roomId));
            }
        }
        xxe.d(str, linkedHashSet, optType, z3);
    }

    public static void V(Context context, c0 c0Var) {
        iui iuiVar = new iui();
        iuiVar.y = (byte) 1;
        int i2 = hbs.d;
        iuiVar.f14627x = fvj.a();
        iuiVar.w = w;
        iuiVar.v = Utils.o(context, false);
        iuiVar.u = Utils.k(gn0.w());
        HashMap hashMap = new HashMap();
        iuiVar.b = hashMap;
        hashMap.put("fetchNewSplashInfo", "1");
        enh.x().w(1, iuiVar, new s(c0Var));
    }

    public static void W(boolean z2, Uid uid, byte b2, boolean z3, int i2, long j2, String str, String str2, @Nullable String str3, b0d b0dVar) throws YYServiceUnboundException {
        t9j t9jVar = new t9j();
        t9jVar.c = uid;
        t9jVar.f = b2;
        t9jVar.g = i2;
        t9jVar.h = j2;
        if (str != null && str.length() > 0) {
            t9jVar.l.put("recommend_group", str);
        }
        t9jVar.l.put("use_title_cover", "1");
        if (wlo.y()) {
            t9jVar.l.put("support_superfollow", "1");
        }
        if (!sg.bigo.live.storage.x.a()) {
            t9jVar.l.put("support_short_play", "1");
        }
        if ((b2 == 0 || b2 == 3) && !z3) {
            t9jVar.l.put("get_top_post", "1");
        }
        t9jVar.l.put("support_picture", "1");
        if (str2 != null) {
            t9jVar.l.put("reserve", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            t9jVar.l.put("is_reserve", str3);
        }
        enh.x().w(0, t9jVar, new l(b0dVar, t9jVar, z2, SystemClock.elapsedRealtime()));
    }

    public static RecContext X(ejk ejkVar, String str, boolean z2, String str2) {
        RecContext recContext = new RecContext();
        recContext.fillDataCommon(gn0.w(), ejkVar.f12763x, ejkVar.d);
        recContext.missed = ejkVar.e;
        js4.z(new StringBuilder(), ejkVar.i, "", recContext.reserve, RecContext.RESERVE_KEY_DISPLAY_TYPE);
        js4.z(new StringBuilder(), ejkVar.j, "", recContext.reserve, RecContext.RESERVE_KEY_REQUEST_TYPE);
        recContext.reserve.put("clickedVideo", ejkVar.k);
        js4.z(new StringBuilder(), ejkVar.l, "", recContext.reserve, "tlSwitch");
        recContext.reserve.put("expectResolutionLevel", "-1");
        recContext.reserve.put("adolescent_mode", String.valueOf(ejkVar.D ? 1 : 0));
        int i2 = ejkVar.E;
        if (i2 == 1) {
            recContext.reserve.put("sup_rp", String.valueOf(i2));
        }
        int i3 = ejkVar.F;
        if (i3 == 1) {
            recContext.reserve.put("sup_age", String.valueOf(i3));
        }
        recContext.reserve.put("protoVer", LocalPushStats.ACTION_VIDEO_CACHE_DONE);
        recContext.reserve.put("use_title_cover", str);
        recContext.reserve.put("gaid", str2);
        if (!TextUtils.isEmpty(ejkVar.K)) {
            recContext.reserve.put("show_list", ejkVar.K);
        }
        if (!TextUtils.isEmpty(ejkVar.P)) {
            recContext.reserve.put("video_group_list", ejkVar.P);
        }
        if (!TextUtils.isEmpty(ejkVar.Z)) {
            recContext.reserve.put("ee_task_list", ejkVar.Z);
        }
        if (!TextUtils.isEmpty(ejkVar.S)) {
            recContext.reserve.put("duration_list", ejkVar.S);
        }
        if (!TextUtils.isEmpty(ejkVar.M)) {
            recContext.reserve.put("live_show_list", ejkVar.M);
        }
        if (!TextUtils.isEmpty(ejkVar.O)) {
            recContext.reserve.put("live_preview_show_list", ejkVar.O);
        }
        js4.z(new StringBuilder(), ejkVar.Q, "", recContext.reserve, "played_list");
        js4.z(new StringBuilder(), ejkVar.R, "", recContext.reserve, "completed_list");
        js4.z(new StringBuilder(), ejkVar.T, "", recContext.reserve, "liked_list");
        js4.z(new StringBuilder(), ejkVar.U, "", recContext.reserve, "clicked_list");
        js4.z(new StringBuilder(), ejkVar.V, "", recContext.reserve, "shared_list");
        js4.z(new StringBuilder(), ejkVar.W, "", recContext.reserve, "followed_list");
        js4.z(new StringBuilder(), ejkVar.X, "", recContext.reserve, "commented_list");
        js4.z(new StringBuilder(), ejkVar.Y, "", recContext.reserve, "downloaded_list");
        js4.z(new StringBuilder(), ejkVar.a0, "", recContext.reserve, "favorite_list");
        js4.z(new StringBuilder(), ejkVar.L, "", recContext.reserve, "live_clicked_list");
        js4.z(new StringBuilder(), ejkVar.N, "", recContext.reserve, "live_preview_clicked_list");
        String str3 = "0";
        recContext.reserve.put("have_favorite", CommonSettingConsumerKt.z() ? "1" : "0");
        if (!TextUtils.isEmpty(ejkVar.f12760m)) {
            recContext.reserve.put(RecContext.RESERVE_KEY_FIRST_LABEL, ejkVar.f12760m);
        }
        if (!TextUtils.isEmpty(ejkVar.n)) {
            recContext.reserve.put(RecContext.RESERVE_KEY_SECOND_LABEL, ejkVar.n);
        }
        if ("WELOG_POPULAR".equals(ejkVar.b) || "WELOG_FOLLOW_V2".equals(ejkVar.b) || "WELOG_NEARBY".equals(ejkVar.b)) {
            recContext.reserve.put("need_commercial", "1");
        }
        if (!TextUtils.isEmpty(ejkVar.q)) {
            recContext.reserve.put("game_id", ejkVar.q);
        }
        if (!TextUtils.isEmpty(ejkVar.o)) {
            recContext.reserve.put(LiveSimpleItem.KEY_LIVE_TAG, ejkVar.o);
        }
        if (z2) {
            Locale m2 = Utils.m(gn0.w().getApplicationContext());
            String locale = m2.toString();
            if ("zh".equalsIgnoreCase(m2.getLanguage())) {
                locale = "cn".equalsIgnoreCase(m2.getCountry()) ? "zh-Hans" : "zh-Hant";
            } else if (ScarConstants.IN_SIGNAL_KEY.equalsIgnoreCase(m2.getLanguage())) {
                locale = "id_ID";
            }
            if (ejkVar.G) {
                recContext.reserve.put("req_from_redpoint", "1");
            }
            recContext.lan = locale;
        }
        if ("WELOG_POPULAR".equals(ejkVar.b)) {
            recContext.fillUserPortraitData();
            recContext.fillUserFeedbackData();
        }
        if (!TextUtils.isEmpty(ejkVar.H)) {
            recContext.reserve.put(RecContext.KEY_APP_LIST, ejkVar.H);
        }
        if (!TextUtils.isEmpty(sg.bigo.live.pref.z.x().Ba.v())) {
            recContext.reserve.put(RecContext.KEY_SELF_USER_AGE_TYPE, sg.bigo.live.pref.z.x().Ba.v());
        }
        HashMap<String, String> hashMap = recContext.reserve;
        if (kp0.u() != null && kp0.u().y()) {
            str3 = "1";
        }
        hashMap.put(RecContext.KEY_SELF_USER_AGE_AB_ENABLE, str3);
        if (!TextUtils.isEmpty(ejkVar.I)) {
            recContext.reserve.put(RecContext.KEY_LOCAL_STARTUP_SHOWUP_TIME_IN_VIDEO_DETAIL, ejkVar.I);
        }
        if (!TextUtils.isEmpty(ejkVar.J)) {
            recContext.reserve.put(RecContext.KEY_APP_LAUNCH_COUNT, ejkVar.J);
        }
        if (sg.bigo.live.pref.z.x().X8.v() != 0) {
            recContext.reserve.put("int_card_ts", String.valueOf(sg.bigo.live.pref.z.x().X8.v()));
        }
        if (sg.bigo.live.pref.z.x().Y8.v() != 0) {
            recContext.reserve.put("int_card_times", String.valueOf(sg.bigo.live.pref.z.x().Y8.v()));
        }
        return recContext;
    }

    public static void Y(boolean z2, int i2, int i3, int i4, v.y yVar) {
        oui ouiVar = new oui();
        ouiVar.a(i2);
        ouiVar.x();
        Intrinsics.checkNotNullParameter("TOPIC_EXPLORE", "<set-?>");
        x29 x29Var = new x29();
        x29Var.fillDataCommon(gn0.w(), r8n.w(), null);
        x29Var.B = i4;
        x29Var.y = 20;
        x29Var.F = wjf.a(gn0.w());
        x29Var.D = f8351x;
        x29Var.E = UUID.randomUUID().toString();
        x29Var.K.put("reqIdx", String.valueOf(i3));
        ouiVar.u(x29Var);
        s1l.v().w(ouiVar, new w0(yVar, z2), p1l.y(ouiVar).z());
    }

    public static void Z(int[] iArr, ArrayList arrayList, ara araVar) throws YYServiceUnboundException {
        if (iArr.length <= 0) {
            kvd.g(araVar, 14);
            return;
        }
        try {
            a0(iArr, (String[]) arrayList.toArray(new String[arrayList.size()]), new d1d(araVar));
        } catch (RemoteException unused) {
            kvd.g(araVar, 9);
        }
    }

    static ArrayList a(List list, boolean z2) {
        ArrayList w2 = p3n.w(list);
        if (!z2 && !u7e.y(w2)) {
            Iterator it = w2.iterator();
            while (it.hasNext()) {
                SenseArMaterialWrapper senseArMaterialWrapper = (SenseArMaterialWrapper) it.next();
                if (senseArMaterialWrapper.isChildSticker()) {
                    senseArMaterialWrapper.setAggregateType(0);
                }
            }
        }
        return w2;
    }

    public static void a0(int[] iArr, String[] strArr, d1d d1dVar) throws RemoteException, YYServiceUnboundException {
        ArrayList arrayList = new ArrayList();
        ArrayList<String> arrayList2 = new ArrayList<>();
        int length = iArr.length;
        int i2 = 0;
        while (i2 < length) {
            i2 = tx7.y(iArr[i2], arrayList, i2, 1);
        }
        Collections.addAll(arrayList2, strArr);
        oyi oyiVar = new oyi();
        oyiVar.c = 48;
        ArrayList<Uid> arrayList3 = new ArrayList<>();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList3.add(Uid.from(((Integer) it.next()).intValue()));
        }
        oyiVar.f = arrayList3;
        oyiVar.g = arrayList2;
        oyiVar.h = 3;
        s1l.v().y(oyiVar, new p0(d1dVar));
    }

    static void b(uqa uqaVar, ooi ooiVar) {
        z.post(new sg.bigo.live.manager.video.w(uqaVar, ooiVar));
    }

    public static void b0(xkh xkhVar, fna fnaVar) {
        y0j y0jVar = new y0j();
        y0jVar.f = f8351x;
        y0jVar.c = s1l.v().u();
        y0jVar.d = xkhVar.z;
        y0jVar.g = xkhVar.f20950x;
        y0jVar.h = xkhVar.w;
        y0jVar.i = xkhVar.u;
        RecContext recContext = new RecContext();
        recContext.fillDataCommon(y, xkhVar.y, xkhVar.a);
        recContext.missed = xkhVar.b;
        int i2 = GAIDGetter.v;
        recContext.reserve.put("gaid", GAIDGetter.v());
        recContext.reserve.put("need_commercial", "1");
        recContext.reserve.put("use_title_cover", "1");
        y0jVar.j = recContext;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        String str = y0jVar.i;
        str.getClass();
        if (str.equals("WELOG_LATEST")) {
            recContext.reserve.put(RecContext.INSERT_LIVE_ROOM, Integer.toString(1));
            e7e.w((byte) 2, y0jVar.c).d();
        } else if (str.equals("WELOG_NEARBY")) {
            recContext.reserve.put(RecContext.INSERT_LIVE_ROOM, Integer.toString(1));
            e7e.w((byte) 3, y0jVar.c).d();
        }
        recContext.reserve.put("expectResolutionLevel", "-1");
        enh.x().w(1, y0jVar, new a0(fnaVar, y0jVar, elapsedRealtime));
    }

    static void c(xqa xqaVar, tpi tpiVar) {
        z.post(new sg.bigo.live.manager.video.q(xqaVar, tpiVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void c0(@NonNull ejk ejkVar, m2b m2bVar, boolean z2, String str, int i2) {
        boolean z3;
        byte b2;
        int i3;
        boolean z4;
        byte b3;
        boolean z5;
        y0j y0jVar = new y0j();
        y0jVar.c = ejkVar.z;
        y0jVar.f = f8351x;
        y0jVar.d = ejkVar.y;
        y0jVar.g = ejkVar.w;
        y0jVar.h = ejkVar.v;
        y0jVar.i = ejkVar.b;
        int i4 = GAIDGetter.v;
        String v2 = GAIDGetter.v();
        RecContext X = X(ejkVar, str, z2, v2);
        y0jVar.j = X;
        boolean isEmpty = TextUtils.isEmpty(ejkVar.a);
        boolean z6 = ejkVar.c;
        boolean c2 = ejkVar.c();
        byte b4 = 0;
        boolean z7 = i2 == 1 || i2 == 2;
        int i5 = n1l.j;
        if (c2) {
            e7e w2 = e7e.w((byte) 1, y0jVar.c);
            w2.i(Long.valueOf(SystemClock.elapsedRealtime() - ejkVar.t), "params_build_cost");
            w2.n((String) ejkVar.d.get("new_maintab_ab"));
            w2.l(ejkVar.b0);
            w2.k(v2);
            w2.m(X.reserve.get(RecContext.RESERVE_KEY_NEW_INTEREST_TAG));
            w2.d();
            z3 = true;
        } else {
            if ("WELOG_FEATURED".equals(y0jVar.i)) {
                e7e.w((byte) 5, y0jVar.c).d();
            } else if ("WELOG_FOLLOW_V2".equals(y0jVar.i)) {
                e7e.w((byte) 7, y0jVar.c).d();
            } else if (z7) {
                e7e.w((byte) 9, y0jVar.c).e(y0jVar.g, i2);
            }
            z3 = false;
        }
        int i6 = 1553310973;
        if (ejkVar.f12761r) {
            if (ozj.v().a()) {
                if (ozj.v().w()) {
                    b3 = 2;
                    b4 = 2;
                    z5 = true;
                } else {
                    ejkVar.f12761r = false;
                    b3 = 0;
                    i6 = 0;
                    z5 = false;
                }
                b2 = b3;
                i3 = i6;
                z4 = z5;
                y0jVar.k = b4;
                ejkVar.A = SystemClock.elapsedRealtime();
                if (hxe.z(ejkVar.b)) {
                    y0jVar.j.reserve.put("tab_enter_type", Integer.toString(tcf.n));
                }
                if (!ejkVar.d() || (ejkVar.b.equals("WELOG_LIVE_HOMEPAGE_BOTTOM") && FirstLevelTabInfo.LABEL_POPULAR.equals(ejkVar.f12760m))) {
                    if (ejkVar.v == 1) {
                        HashMap<String, String> hashMap = y0jVar.j.reserve;
                        int i7 = xxe.b;
                        hashMap.putAll(xxe.e(OptType.DEFAULT));
                    } else if (!ejkVar.e()) {
                        HashMap<String, String> hashMap2 = y0jVar.j.reserve;
                        int i8 = xxe.b;
                        OptType optType = OptType.DEFAULT;
                        hashMap2.putAll(xxe.e(optType));
                        xxe.p(optType);
                    }
                } else if (ejkVar.c()) {
                    if (ejkVar.v == 1) {
                        HashMap<String, String> hashMap3 = y0jVar.j.reserve;
                        int i9 = xxe.b;
                        OptType optType2 = OptType.HOT;
                        hashMap3.putAll(xxe.e(optType2));
                        xxe.p(optType2);
                    } else {
                        HashMap<String, String> hashMap4 = y0jVar.j.reserve;
                        int i10 = xxe.b;
                        hashMap4.putAll(xxe.e(OptType.HOT));
                    }
                }
                n(y0jVar.j.reserve);
                enh.x().v(1, y0jVar, false, isEmpty, RecorderInputFragment.RECORD_DURATION_30, 6, b2, z3, i3, ejkVar.f12762s, z4, new e(ejkVar, m2bVar, y0jVar, i2, SystemClock.elapsedRealtime(), z6, c2, z7));
            }
            ejkVar.f12761r = false;
        } else if (n1l.y()) {
            if (!c2) {
                b2 = 2;
                i3 = 0;
                z4 = false;
                y0jVar.k = b4;
                ejkVar.A = SystemClock.elapsedRealtime();
                if (hxe.z(ejkVar.b)) {
                }
                if (ejkVar.d()) {
                }
                if (ejkVar.v == 1) {
                }
                n(y0jVar.j.reserve);
                enh.x().v(1, y0jVar, false, isEmpty, RecorderInputFragment.RECORD_DURATION_30, 6, b2, z3, i3, ejkVar.f12762s, z4, new e(ejkVar, m2bVar, y0jVar, i2, SystemClock.elapsedRealtime(), z6, c2, z7));
            }
            ejkVar.f12761r = true;
            b4 = 2;
            b2 = 2;
            i3 = 1553310973;
            z4 = false;
            y0jVar.k = b4;
            ejkVar.A = SystemClock.elapsedRealtime();
            if (hxe.z(ejkVar.b)) {
            }
            if (ejkVar.d()) {
            }
            if (ejkVar.v == 1) {
            }
            n(y0jVar.j.reserve);
            enh.x().v(1, y0jVar, false, isEmpty, RecorderInputFragment.RECORD_DURATION_30, 6, b2, z3, i3, ejkVar.f12762s, z4, new e(ejkVar, m2bVar, y0jVar, i2, SystemClock.elapsedRealtime(), z6, c2, z7));
        }
        b2 = 0;
        i3 = 0;
        z4 = false;
        y0jVar.k = b4;
        ejkVar.A = SystemClock.elapsedRealtime();
        if (hxe.z(ejkVar.b)) {
        }
        if (ejkVar.d()) {
        }
        if (ejkVar.v == 1) {
        }
        n(y0jVar.j.reserve);
        enh.x().v(1, y0jVar, false, isEmpty, RecorderInputFragment.RECORD_DURATION_30, 6, b2, z3, i3, ejkVar.f12762s, z4, new e(ejkVar, m2bVar, y0jVar, i2, SystemClock.elapsedRealtime(), z6, c2, z7));
    }

    static void d(yqa yqaVar, dkj dkjVar) {
        ArrayList arrayList = dkjVar.f12364x;
        if (arrayList != null) {
            MusicCacheHelper.e(-4, arrayList);
        }
        z.post(new s0(yqaVar, dkjVar));
    }

    public static void d0(String str, boolean z2, Map map, y5m y5mVar) {
        ekj ekjVar = new ekj();
        ekjVar.z = 48;
        ekjVar.y = s1l.v().u();
        ekjVar.f12785x = str;
        ekjVar.w = 20;
        if (z2) {
            ekjVar.v.put("music_sug", InneractiveMediationDefs.SHOW_HOUSE_AD_YES);
        }
        if (!u7e.x(map)) {
            ekjVar.v.putAll(map);
        }
        s1l.v().w(ekjVar, y5mVar, p1l.y(ekjVar).z());
    }

    static void e(int i2, int i3, tqi tqiVar, tqa tqaVar) {
        p6c.x("clearItemsTypes musicPos=", i2, ", typeId=", i3, "xlog_Mus");
        Context context = y;
        if (context != null) {
            context.getContentResolver().delete(KKProvider.y, null, new String[]{String.valueOf(i2), String.valueOf(i3)});
        }
        if (i3 == 0) {
            MusicDetailDbUtil musicDetailDbUtil = MusicDetailDbUtil.z;
            Context context2 = gn0.w();
            musicDetailDbUtil.getClass();
            Intrinsics.checkNotNullParameter(context2, "context");
            try {
                hrp.u("MusicDetailDbUtil", "clear items count=" + context2.getContentResolver().delete(VideoEffectCacheProviderV2.f7944x, "category_id!=-5 ", null));
            } catch (Exception e2) {
                hrp.w("MusicDetailDbUtil", "clear", e2);
                kn4.x(false);
            }
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<Integer, SMusicTypeInfo> entry : tqiVar.i.entrySet()) {
            if (entry != null) {
                SMusicTypeInfo value = entry.getValue();
                value.setTypeId(entry.getKey().intValue());
                arrayList.add(value);
            }
        }
        if (arrayList.size() > 0 && arrayList.size() > 0) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SMusicTypeInfo sMusicTypeInfo = (SMusicTypeInfo) it.next();
                if (sMusicTypeInfo.isLegal()) {
                    ContentValues contentValues = new ContentValues();
                    if (sMusicTypeInfo.getTypeId() > 0) {
                        contentValues.put("musictype_id", Integer.valueOf(sMusicTypeInfo.getTypeId()));
                        contentValues.put("musictype_name", sMusicTypeInfo.getTypeName());
                        contentValues.put("musictype_order", Integer.valueOf(sMusicTypeInfo.getOrder()));
                        contentValues.put("musictype_cover_url", sMusicTypeInfo.getCoverUrl());
                        contentValues.put("musictype_position", Integer.valueOf(sMusicTypeInfo.getPosition()));
                        contentValues.put("musictype_assignation", Integer.valueOf(sMusicTypeInfo.getIsAssignation()));
                        contentValues.put("musictype_subtype", Integer.valueOf(sMusicTypeInfo.getSubType()));
                    }
                    contentValues.put("__sql_insert_with_on_conflict_", Boolean.TRUE);
                    contentValues.put("musictype_typeid", Integer.valueOf(i3));
                    arrayList2.add(contentValues);
                } else {
                    hrp.u("xlog_Mus", "musicTypeInfo is illlegal: " + sMusicTypeInfo.getTypeId());
                }
            }
            context.getContentResolver().bulkInsert(KKProvider.y, (ContentValues[]) arrayList2.toArray(new ContentValues[0]));
        }
        z.post(new sg.bigo.live.manager.video.a0(tqaVar, tqiVar));
    }

    public static void e0(long j2, int i2, int i3, boolean z2, int i4, Long l2, byte b2, long j3, Map map, ena enaVar) {
        ari ariVar = new ari();
        x29 x29Var = new x29();
        x29Var.fillDataCommon(y, r8n.w(), null);
        x29Var.y = i3;
        x29Var.f20710x = i2;
        x29Var.B = z2 ? 1 : 2;
        x29Var.C = i4;
        x29Var.D = f8351x;
        x29Var.E = UUID.randomUUID().toString();
        x29Var.F = wjf.a(gn0.w());
        x29Var.K.put("last_vid", String.valueOf(j3));
        x29Var.K.put("adolescent_mode", String.valueOf(sg.bigo.live.storage.x.a() ? 1 : 0));
        ariVar.f = x29Var;
        ariVar.d = j2;
        if (map != null && !map.isEmpty()) {
            ariVar.g.putAll(map);
        }
        if (l2.longValue() != 0) {
            x29Var.K.put("refer_post_id", l2.toString());
        }
        if (!TextUtils.isEmpty("WELOG_HASHTAG_TOPIC")) {
            ariVar.g.put("recScene", "WELOG_HASHTAG_TOPIC");
        }
        ariVar.h = b2;
        ariVar.g.put("deviceId", Utils.h(gn0.w()));
        s1l.v().y(ariVar, new sg.bigo.live.manager.video.b0(enaVar));
    }

    static void f(fna fnaVar, z0j z0jVar) {
        VideoSimpleItem videoDistanceItem;
        if (fnaVar != null) {
            if (z0jVar.h == 200) {
                z0jVar.h = 0;
            }
            int i2 = z0jVar.h;
            Handler handler = z;
            if (i2 != 0) {
                handler.postAtFrontOfQueue(new sg.bigo.live.manager.video.y(fnaVar, z0jVar));
                return;
            }
            ArrayList<fpn> arrayList = z0jVar.j;
            ArrayList arrayList2 = new ArrayList(arrayList == null ? 0 : arrayList.size());
            ArrayList<fpn> arrayList3 = z0jVar.j;
            if (arrayList3 != null) {
                Iterator<fpn> it = arrayList3.iterator();
                while (it.hasNext()) {
                    fpn next = it.next();
                    if (LiveSimpleItem.isLieItem(next.y)) {
                        videoDistanceItem = new LiveSimpleItem();
                        videoDistanceItem.readFromProto(next, true);
                    } else {
                        videoDistanceItem = new VideoDistanceItem();
                        videoDistanceItem.readFromProto(next, false);
                    }
                    videoDistanceItem.dispatchId = z0jVar.i;
                    arrayList2.add(videoDistanceItem);
                }
            }
            handler.postAtFrontOfQueue(new sg.bigo.live.manager.video.z(fnaVar, z0jVar, arrayList2));
        }
    }

    public static void f0(long j2, ana anaVar, int i2, int i3) throws YYServiceUnboundException {
        Context context = y;
        if (context == null) {
            kvd.C(anaVar, null, 9);
            return;
        }
        d0d d0dVar = new d0d(anaVar);
        y6j y6jVar = new y6j();
        y6jVar.z = 48;
        y6jVar.f21204x = j2;
        y6jVar.w = Utils.l(context);
        y6jVar.v = (byte) 1;
        int i4 = hbs.d;
        y6jVar.u = fvj.a();
        y6jVar.b = f8351x;
        y6jVar.c.put("need_small_entry_url", "1");
        hrp.u("VideoLetTag", "getVideoEventInfo req=" + y6jVar);
        long currentTimeMillis = System.currentTimeMillis();
        if (i3 != 0) {
            h83.w(i2, hy8.x(sph.v(), 0, i3, 2, 1792285, currentTimeMillis), "topic_page_type");
        }
        s1l.v().w(y6jVar, new r0(i3, currentTimeMillis, y6jVar, i2, d0dVar), p1l.y(y6jVar).z());
    }

    static void g(long j2, byte b2, qki qkiVar, vqa vqaVar) {
        if (qkiVar.y == 0) {
            MusicCacheHelper.y(j2, b2 == 1);
        }
        z.post(new sg.bigo.live.manager.video.r(vqaVar, qkiVar));
    }

    public static void g0(long j2, long j3, int i2, bna bnaVar) throws RemoteException, YYServiceUnboundException {
        a7j a7jVar = new a7j();
        a7jVar.c = 48;
        a7jVar.f = j2;
        a7jVar.g = j3;
        a7jVar.h = i2;
        int i3 = hbs.d;
        a7jVar.i = fvj.a();
        a7jVar.j = 1;
        enh.x().w(1, a7jVar, new g(bnaVar));
    }

    static void h(int i2, long j2, uab uabVar) {
        if (i2 == 0) {
            l0(uabVar, true, 0, j2);
        } else {
            l0(uabVar, false, i2, j2);
        }
    }

    public static void h0(long j2, int i2, int i3, int i4, cna cnaVar) throws RemoteException, YYServiceUnboundException {
        c7j c7jVar = new c7j();
        c7jVar.b = 48;
        c7jVar.d = j2;
        c7jVar.f = i2;
        c7jVar.g = i3;
        int i5 = hbs.d;
        c7jVar.h = fvj.a();
        c7jVar.j = 1;
        if (i2 == 0 && i4 > 0) {
            c7jVar.i.put("unReadCnt", String.valueOf(i4));
        }
        if (!TextUtils.isEmpty(null)) {
            c7jVar.i.put("scene", null);
        }
        if (!TextUtils.isEmpty(null)) {
            c7jVar.i.put("recScene", null);
        }
        c7jVar.i.put("deviceId", Utils.h(gn0.w()));
        enh.x().w(1, c7jVar, new sg.bigo.live.manager.video.e0(cnaVar));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x02c0 A[LOOP:3: B:124:0x02ba->B:126:0x02c0, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02ee  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0228  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static void i(com.yy.sdk.protocol.partial.y yVar, m2b m2bVar, y0j y0jVar, ejk ejkVar, String str, int i2) {
        List<fpn> list;
        ArrayList<fpn> k2;
        boolean c2 = ejkVar.c();
        boolean z2 = ejkVar.f12761r && !yVar.z();
        if (m2bVar == null || !(yVar instanceof com.yy.sdk.protocol.partial.y)) {
            hrp.d("VideoLetTag", "missing handler for handleVideoResponse seqId=" + (4294967295L & yVar.seq()));
        } else {
            int g2 = yVar.g();
            if (200 == g2) {
                StringBuilder sb = new StringBuilder("handleVideoResponse(): seqId=");
                sb.append(4294967295L & yVar.seq());
                sb.append(", index=");
                sb.append((int) yVar.d());
                sb.append(", isHot=");
                sb.append(ejkVar.c());
                sb.append(", partial=");
                sb.append(z2);
                sb.append(", videoSize=");
                sb.append(!u7e.y(yVar.k()) ? yVar.k().size() : 0);
                hrp.u("VideoLetTag", sb.toString());
                Map<String, String> f2 = yVar.f();
                if (f2 != null && !f2.isEmpty()) {
                    try {
                        HashMap hashMap = new HashMap();
                        for (Map.Entry<String, String> entry : f2.entrySet()) {
                            if (!TextUtils.isEmpty(entry.getKey()) && entry.getKey().contains("abflags")) {
                                hashMap.put(entry.getKey(), entry.getValue());
                            }
                        }
                        if (!hashMap.isEmpty()) {
                            xe7.y().z(hashMap);
                        }
                    } catch (Exception e2) {
                        ms4.z(e2, new StringBuilder("handleABFlags error "), "VideoLetTag");
                    }
                }
                Map<String, String> h2 = yVar.h();
                int v2 = sg.bigo.live.pref.z.x().e6.v();
                String[] strArr = u;
                if (v2 != -1) {
                    int v3 = sg.bigo.live.pref.z.x().e6.v();
                    v = v3;
                    if (v3 >= 0 && v3 < strArr.length) {
                        xe7.y().w(strArr[v3]);
                        if (ejkVar.C.compareAndSet(false, true) && 1 == ejkVar.B) {
                            k2 = yVar.k();
                            if (DownloadSwitcher.z() != 2 || DownloadSwitcher.z() == 3) {
                                for (fpn fpnVar : k2) {
                                    if (!TextUtils.isEmpty(fpnVar.d) && fpnVar.d.startsWith("http://")) {
                                        fpnVar.d = fpnVar.d.replace("http://", "https://");
                                    }
                                    if (!TextUtils.isEmpty(fpnVar.c) && fpnVar.c.startsWith("http://")) {
                                        fpnVar.c = fpnVar.c.replace("http://", "https://");
                                    }
                                }
                            }
                            if (!u7e.y(k2)) {
                                Context w2 = gn0.w();
                                int min = Math.min(4, k2.size());
                                uob w3 = uob.w((byte) 1);
                                for (int i3 = 0; i3 < min; i3++) {
                                    String str2 = st1.a(((fpn) k2.get(i3)).d, 2, (r15.f * 1.0f) / r15.g)[0];
                                    if (!TextUtils.isEmpty(str2)) {
                                        hmk hmkVar = new hmk(str2);
                                        w3.a(hmkVar);
                                        ImageRequestBuilder o2 = ImageRequestBuilder.o(Uri.parse(str2));
                                        o2.G(jfm.y());
                                        o2.D(hmkVar);
                                        o2.E(Priority.HIGH);
                                        mm8.z().i(o2.z(), w2);
                                    }
                                }
                            }
                        }
                        if (ejkVar.f12761r) {
                            ArrayList<fpn> k3 = yVar.k();
                            ArrayList arrayList = new ArrayList();
                            if (k3 != null && k3.size() > 0) {
                                for (fpn fpnVar2 : k3) {
                                    VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
                                    videoSimpleItem.dispatchId = yVar.u();
                                    boolean z3 = ejkVar.f;
                                    videoSimpleItem.readFromProto(fpnVar2, z3, !z3, ejkVar.g, ejkVar.b);
                                    arrayList.add(videoSimpleItem);
                                }
                            }
                            T(ejkVar, yVar, arrayList);
                            yzj yzjVar = new yzj();
                            yzjVar.y = -1;
                            yzjVar.w = yVar.g();
                            yzjVar.f21536x = false;
                            yzjVar.v = yVar.i();
                            yzjVar.u = yVar.e();
                            yzjVar.a = yVar.f();
                            yzjVar.b = yVar.h();
                            yzjVar.d = arrayList;
                            z.post(new x0(m2bVar, yzjVar));
                        } else {
                            if (ejkVar.c()) {
                                e7e w4 = e7e.w((byte) 1, yVar.i());
                                if (!w4.x("first_partial")) {
                                    w4.i(Long.valueOf(SystemClock.elapsedRealtime() - ejkVar.A), "first_partial");
                                }
                            }
                            ArrayList k4 = yVar.k();
                            if (!z2 || (k4 != null && k4.size() >= 4)) {
                                if (ejkVar.c()) {
                                    e7e w5 = e7e.w((byte) 1, yVar.i());
                                    if (!w5.x("partial_show")) {
                                        w5.i(Long.valueOf(SystemClock.elapsedRealtime() - ejkVar.A), "partial_show");
                                    }
                                }
                                yzj c3 = yVar.c();
                                if (k4 != null) {
                                    int size = k4.size();
                                    int i4 = c3.c;
                                    if (size > i4) {
                                        list = k4.subList(i4, k4.size());
                                        if (z2 || (list != null && !list.isEmpty())) {
                                            ArrayList arrayList2 = new ArrayList();
                                            if (list != null && list.size() > 0) {
                                                for (fpn fpnVar3 : list) {
                                                    VideoSimpleItem videoSimpleItem2 = new VideoSimpleItem();
                                                    videoSimpleItem2.dispatchId = yVar.u();
                                                    boolean z4 = ejkVar.f;
                                                    videoSimpleItem2.readFromProto(fpnVar3, z4, !z4, ejkVar.g, ejkVar.b);
                                                    arrayList2.add(videoSimpleItem2);
                                                }
                                                c3.c = list.size() + c3.c;
                                            }
                                            synchronized (yVar.c) {
                                                try {
                                                    c3.y = -1;
                                                    c3.w = yVar.g();
                                                    c3.f21536x = z2;
                                                    c3.v = yVar.i();
                                                    c3.u = yVar.e();
                                                    c3.a = yVar.f();
                                                    c3.b = yVar.h();
                                                    ArrayList arrayList3 = c3.d;
                                                    if (arrayList3 != null) {
                                                        c3.d = arrayList3;
                                                        if (!arrayList2.isEmpty()) {
                                                            c3.d.addAll(arrayList2);
                                                        }
                                                    } else {
                                                        c3.d = arrayList2;
                                                        T(ejkVar, yVar, arrayList2);
                                                        y0 y0Var = new y0(yVar, m2bVar, c3);
                                                        Looper myLooper = Looper.myLooper();
                                                        Handler handler = z;
                                                        if (myLooper == handler.getLooper()) {
                                                            y0Var.run();
                                                        } else {
                                                            handler.post(y0Var);
                                                        }
                                                    }
                                                } finally {
                                                }
                                            }
                                        }
                                    }
                                }
                                list = null;
                                if (z2) {
                                }
                                ArrayList arrayList22 = new ArrayList();
                                if (list != null) {
                                    while (r8.hasNext()) {
                                    }
                                    c3.c = list.size() + c3.c;
                                }
                                synchronized (yVar.c) {
                                }
                            }
                        }
                    }
                }
                if (h2 != null && h2.containsKey("new_user_auto_play_ab")) {
                    String str3 = h2.get("new_user_auto_play_ab");
                    try {
                        if (!TextUtils.isEmpty(str3)) {
                            int parseInt = Integer.parseInt(str3);
                            v = parseInt;
                            if (parseInt >= 0 && parseInt < strArr.length) {
                                xe7.y().w(strArr[parseInt]);
                                sg.bigo.live.pref.z.x().e6.a(parseInt);
                            }
                        }
                    } catch (Exception unused) {
                    }
                }
                if (ejkVar.C.compareAndSet(false, true)) {
                    k2 = yVar.k();
                    if (DownloadSwitcher.z() != 2) {
                    }
                    while (r9.hasNext()) {
                    }
                    if (!u7e.y(k2)) {
                    }
                }
                if (ejkVar.f12761r) {
                }
            } else {
                hrp.x("VideoLetTag", "handleVideoResponse failed seqId=" + (4294967295L & yVar.seq()) + " resCode=" + g2);
                z.post(new o0(m2bVar, g2));
            }
        }
        if (z2) {
            return;
        }
        AppExecutors.g().a(TaskType.BACKGROUND, new t0(y0jVar, yVar, SystemClock.elapsedRealtime(), ejkVar, c2, str, i2));
    }

    public static void i0(long j2, List<Long> list, b0d b0dVar, Map<String, String> map) throws YYServiceUnboundException {
        if (y == null) {
            kvd.I(b0dVar, 9);
            return;
        }
        if (list == null || list.isEmpty()) {
            kvd.I(b0dVar, 9);
            return;
        }
        daj dajVar = new daj();
        HashMap hashMap = dajVar.f;
        hashMap.put("room_info", "1");
        hashMap.put("get_theme_room", "1");
        hashMap.put("get_mic_room", "1");
        dajVar.f.put(KKMsgAttriMapInfo.KEY_USER_INFO_BLACK_RELATION, "1");
        if (!u7e.x(map)) {
            dajVar.f.putAll(map);
        }
        for (Long l2 : list) {
            if (l2 instanceof Long) {
                dajVar.d.add(l2);
            }
        }
        if (CommonSettingConsumerKt.z()) {
            dajVar.f.put("support_favorite", "1");
        }
        if (CommonSettingConsumerKt.y()) {
            dajVar.f.put("support_poi", "1");
        }
        dajVar.f.put("support_pri_account", "1");
        dajVar.i = j2;
        n(dajVar.f);
        t1l z2 = t1l.z();
        i iVar = new i(b0dVar);
        int z3 = bds.z(false);
        z2.getClass();
        s1l.v().x(dajVar, iVar, z3, 2, true);
    }

    static void j(ena enaVar, bri briVar) {
        int i2 = briVar.g;
        Handler handler = z;
        if (i2 != 0) {
            handler.post(new sg.bigo.live.manager.video.d0(enaVar, briVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = briVar.i;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                fpn fpnVar = (fpn) it.next();
                VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
                videoSimpleItem.dispatchId = (String) briVar.j.get(LiveSquareLuckyBoxDialog.KEY_DISPATCH_ID);
                videoSimpleItem.readFromProto(fpnVar, false);
                arrayList.add(videoSimpleItem);
            }
        }
        handler.post(new sg.bigo.live.manager.video.c0(enaVar, arrayList));
    }

    public static void j0(long j2, int i2, int i3, int i4, long j3, dna dnaVar) throws YYServiceUnboundException {
        e7j e7jVar = new e7j();
        e7jVar.c = 48;
        e7jVar.f = j2;
        e7jVar.g = i2;
        e7jVar.h = i3;
        e7jVar.i = i4;
        int i5 = hbs.d;
        e7jVar.j = fvj.a();
        e7jVar.l = 1;
        e7jVar.f12626m = j3;
        enh.x().w(1, e7jVar, new h(dnaVar));
    }

    public static void k(byte b2, long j2, long j3, long[] jArr, int i2, long j4, long j5, long j6, uab uabVar) {
        kvn kvnVar = new kvn(uabVar);
        if (j3 == 0) {
            l0(kvnVar, false, 9, 0L);
            return;
        }
        v9j v9jVar = new v9j();
        v9jVar.d = b2;
        v9jVar.f = j2;
        v9jVar.g = j3;
        v9jVar.h = t0(jArr);
        v9jVar.i = i2;
        v9jVar.j = j4;
        v9jVar.k = j5;
        v9jVar.l = j6;
        s1l.v().y(v9jVar, new j(kvnVar));
    }

    public static void k0(long j2, int i2, int i3, dna dnaVar) throws RemoteException, YYServiceUnboundException {
        g7j g7jVar = new g7j();
        g7jVar.c = 48;
        g7jVar.f = j2;
        g7jVar.g = i2;
        g7jVar.h = i3;
        int i4 = hbs.d;
        g7jVar.i = fvj.a();
        g7jVar.j = 1;
        enh.x().w(1, g7jVar, new f(dnaVar));
    }

    public static void l(long j2, byte b2, long[] jArr, long j3, uab uabVar) throws YYServiceUnboundException {
        kvn kvnVar = new kvn(uabVar);
        faj fajVar = new faj();
        fajVar.d = j2;
        fajVar.f = b2;
        fajVar.g = t0(jArr);
        fajVar.h = j3;
        s1l.v().y(fajVar, new k(kvnVar));
    }

    private static void l0(uab uabVar, boolean z2, int i2, long j2) {
        if (uabVar != null) {
            try {
                if (z2) {
                    uabVar.wb(j2);
                } else {
                    uabVar.onOpFailed(i2);
                }
            } catch (RemoteException unused) {
            }
        }
    }

    public static void m(long j2, Uid uid, long[] jArr, Map map, uab uabVar) throws YYServiceUnboundException {
        kvn kvnVar = new kvn(uabVar);
        if (j2 == 0) {
            l0(kvnVar, false, 9, 0L);
            return;
        }
        laj lajVar = new laj();
        lajVar.d = j2;
        lajVar.f = uid;
        lajVar.g = t0(jArr);
        lajVar.h = map;
        s1l.v().y(lajVar, new q0(kvnVar));
    }

    public static q0i m0(int i2, l5i l5iVar) throws YYServiceUnboundException {
        qqi qqiVar = new qqi();
        qqiVar.c = sg.bigo.live.storage.x.z();
        qqiVar.d = 48;
        qqiVar.h = VPSDKCommon.VIDEO_FILTER_GLITCH;
        qqiVar.g = i2;
        int i3 = gn0.u;
        int i4 = hbs.d;
        qqiVar.i = fvj.a();
        if (i2 == 1) {
            qqiVar.j = xtk.u;
        } else if (i2 == 2) {
            qqiVar.j = xtk.f21059x;
        } else if (i2 == 3) {
            qqiVar.j = xtk.v;
        } else if (i2 == 4) {
            qqiVar.j = xtk.w;
        } else if (i2 == 5) {
            qqiVar.j = xtk.a;
        }
        qqiVar.k = Utils.o(gn0.w(), false);
        qqiVar.l = Utils.k(gn0.w());
        return q0i.x(new sg.bigo.live.manager.video.a(i2, qqiVar)).l(srm.z()).k(new sg.bigo.live.manager.video.v(l5iVar));
    }

    public static void n(Map<String, String> map) {
        map.put("adolescent_mode", sg.bigo.live.storage.x.a() ? "1" : "0");
        if (sg.bigo.live.storage.x.a()) {
            return;
        }
        map.put("support_superfollow", "1");
    }

    public static void n0(byte b2, long j2, byte b3, byte b4, vqa vqaVar) {
        pki pkiVar = new pki();
        pkiVar.y = b2;
        pkiVar.f17472x = j2;
        pkiVar.w = b3;
        pkiVar.v = b4;
        enh.x().w(1, pkiVar, new d(vqaVar, j2, b3));
    }

    public static void o(u4m<xqi> u4mVar) {
        wqi wqiVar = new wqi();
        wqiVar.y = xtk.z;
        enh.x().w(1, wqiVar, new v(u4mVar));
    }

    public static int o0(byte b2, String str, String str2, int i2, int i3, String[] strArr, String str3, String str4, long j2, byte b3, int i4, String str5, boolean z2, boolean z3, int i5, String str6, long j3, String str7, long j4, long j5, int i6, ArrayList arrayList, long j6, byte b4, String str8, PublishLinkData publishLinkData, b6l b6lVar, boolean z4, vab vabVar) throws YYServiceUnboundException {
        lvn lvnVar = new lvn(vabVar);
        naj najVar = new naj();
        najVar.d = b2;
        najVar.f = str;
        najVar.g = str2;
        najVar.h = i2;
        najVar.i = i3;
        najVar.j = str3;
        najVar.o = f8351x;
        for (String str9 : strArr) {
            if (TextUtils.isEmpty(str9)) {
                najVar.l.add("");
            } else {
                najVar.l.add(str9);
            }
        }
        najVar.p = str4;
        najVar.q = j2;
        najVar.f16497r = b3;
        najVar.f16498s = Extractor.z(str);
        najVar.t = i4;
        najVar.A = str5;
        najVar.B = z2 ? (byte) 1 : (byte) 0;
        int u2 = s1l.v().u();
        najVar.c = u2;
        if (i5 != 0) {
            u2 = i5;
        }
        najVar.k = u2;
        najVar.C = str6;
        najVar.D = j3;
        najVar.E = str7;
        najVar.F = j4;
        najVar.G = j5;
        najVar.H = i6;
        najVar.I = arrayList;
        najVar.J = j6;
        najVar.K = b4;
        najVar.L.put("publish_extend_data", str8);
        if (publishLinkData != null) {
            HashMap<String, String> hashMap = najVar.L;
            int i7 = naj.M;
            hashMap.put("video_link_type", String.valueOf(publishLinkData.getLinkType()));
            if (!TextUtils.isEmpty(publishLinkData.getLinkTitle())) {
                najVar.L.put("video_link_title", publishLinkData.getLinkTitle());
            }
            if (!TextUtils.isEmpty(publishLinkData.getLinkUrl())) {
                najVar.L.put("video_link", publishLinkData.getLinkUrl());
            }
            if (publishLinkData.getLinkType() != -1 && publishLinkData.getLinkType() != 0) {
                najVar.L.put("video_link_type", String.valueOf(publishLinkData.getLinkType()));
            }
        }
        HashMap<String, String> hashMap2 = najVar.L;
        int i8 = naj.M;
        hashMap2.put(KKMsgAttriMapInfo.KEY_IS_SUPER_FOLLOW_POST, String.valueOf(z3 ? 1 : 0));
        if (b6lVar != null) {
            if (!TextUtils.isEmpty(b6lVar.z())) {
                najVar.L.put("poi", b6lVar.z());
            }
            if (b6lVar.w()) {
                najVar.L.put(KKMsgAttriMapInfo.KEY_ANONYMOUS, "1");
            }
            if (b6lVar.y() != 0) {
                najVar.L.put("statement_type", String.valueOf(b6lVar.y()));
            }
            if (b6lVar.x()) {
                najVar.L.put("ai_gen_publish", "1");
            }
        }
        if (z4) {
            najVar.L.put("volc_publish", "1");
        }
        najVar.toString();
        String str10 = "publish flag is " + ((int) najVar.o);
        if (najVar.o == 1) {
            if (!s1l.v().x(najVar, new n0(lvnVar), RecorderInputFragment.RECORD_DURATION_30, 5, true)) {
                try {
                    lvnVar.onOpFailed(3);
                } catch (RemoteException unused) {
                }
            }
            return u2;
        }
        if (TextUtils.isEmpty(str10)) {
            throw new AssertionError();
        }
        throw new AssertionError(str10);
    }

    public static void p(String str, b0 b0Var, int i2) throws RemoteException, YYServiceUnboundException {
        rli rliVar = new rli();
        rliVar.f18332x = i2;
        rliVar.y = str;
        s1l.v().y(rliVar, new q(b0Var));
    }

    public static q0i p0(int i2, List list, boolean z2) {
        hij hijVar = new hij();
        hijVar.v = list;
        hijVar.y = xtk.z;
        hijVar.d = xtk.h;
        hijVar.f14086x = Utils.o(gn0.w(), false);
        hijVar.w = Utils.k(gn0.w());
        hijVar.u = i2;
        int i3 = hbs.d;
        hijVar.b = fvj.a();
        return q0i.x(new sg.bigo.live.manager.video.i(hijVar)).k(new sg.bigo.live.manager.video.g(i2)).k(new sg.bigo.live.manager.video.f(z2));
    }

    public static q0i<List<MSenseArGroup>> q(int i2) throws YYServiceUnboundException {
        kqi kqiVar = new kqi();
        kqiVar.c = sg.bigo.live.storage.x.z();
        kqiVar.d = 48;
        kqiVar.g = xtk.z;
        kqiVar.l = xtk.h;
        kqiVar.h = Utils.o(y, false);
        kqiVar.i = Utils.k(gn0.w());
        kqiVar.j = i2;
        return q0i.x(new w(kqiVar));
    }

    public static void q0(long j2, Vector<String> vector, f0 f0Var) throws RemoteException, YYServiceUnboundException {
        djj djjVar = new djj();
        djjVar.y = j2;
        djjVar.f12348x = vector;
        s1l.v().y(djjVar, new r(f0Var));
    }

    public static q0i r(int i2, int i3, int i4) throws YYServiceUnboundException {
        mqi mqiVar = new mqi();
        mqiVar.c = sg.bigo.live.storage.x.z();
        mqiVar.d = 48;
        mqiVar.g = i2;
        mqiVar.h = i4;
        mqiVar.i = 20;
        mqiVar.j = xtk.z;
        mqiVar.p = xtk.h;
        mqiVar.k = Utils.o(gn0.w(), false);
        mqiVar.l = Utils.k(gn0.w());
        mqiVar.f16253m = i3;
        int i5 = hbs.d;
        mqiVar.n = fvj.a();
        return q0i.x(new sg.bigo.live.manager.video.e(mqiVar)).k(new sg.bigo.live.manager.video.c(i3)).k(new sg.bigo.live.manager.video.b());
    }

    public static void r0(long j2, long[] jArr, bra braVar) throws YYServiceUnboundException {
        ulj uljVar = new ulj();
        uljVar.c = 48;
        uljVar.f = j2;
        uljVar.g = t0(jArr);
        s1l.v().y(uljVar, new m(new o1d(braVar), braVar));
    }

    public static void s(int[] iArr, uqa uqaVar) throws RemoteException, YYServiceUnboundException {
        A(iArr, uqaVar, 0, 0, 0);
    }

    public static void s0(long j2, String str, o7b o7bVar) throws YYServiceUnboundException {
        jmj jmjVar = new jmj();
        jmjVar.z = 48;
        jmjVar.f14993x = j2;
        jmjVar.w.put("sound_name", str);
        s1l.v().y(jmjVar, new p(o7bVar));
    }

    public static void t(int[] iArr, uqa uqaVar, int i2, int i3) throws RemoteException, YYServiceUnboundException {
        A(iArr, uqaVar, 0, i2, i3);
    }

    public static List<Long> t0(@Nullable long[] jArr) {
        if (jArr == null || jArr.length <= 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(jArr.length);
        for (long j2 : jArr) {
            arrayList.add(Long.valueOf(j2));
        }
        return arrayList;
    }

    static void u(dna dnaVar, h7j h7jVar) {
        byte b2 = h7jVar.j;
        Handler handler = z;
        if (b2 != 0) {
            handler.post(new i0(dnaVar, h7jVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = h7jVar.k;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                fpn fpnVar = (fpn) it.next();
                VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
                videoSimpleItem.readFromProto(fpnVar, false);
                arrayList.add(videoSimpleItem);
            }
        }
        handler.post(new h0(dnaVar, arrayList));
    }

    public static void u0(int i2, long j2, long j3) {
        fpj fpjVar = new fpj();
        fpjVar.y = j2;
        fpjVar.w = j3;
        fpjVar.f13286x = i2;
        s1l.v().w(fpjVar, new u0(), p1l.y(fpjVar).z());
    }

    static void v(dna dnaVar, f7j f7jVar) {
        byte b2 = f7jVar.j;
        Handler handler = z;
        if (b2 != 0) {
            handler.post(new m0(dnaVar, f7jVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean z2 = f7jVar.l != 0;
        ArrayList arrayList2 = f7jVar.k;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                fpn fpnVar = (fpn) it.next();
                VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
                videoSimpleItem.readFromProto(fpnVar, false);
                arrayList.add(videoSimpleItem);
            }
        }
        handler.post(new l0(dnaVar, arrayList, z2));
    }

    public static boolean v0(String str, @NonNull OnMutiUploadListener onMutiUploadListener) {
        if (yk3.t() == null) {
            tjf.x("VideoLetTag", "uploadPhoto myCookie is null");
            return false;
        }
        File file = new File(str);
        if (!file.exists() || file.length() <= 0) {
            d2m.u("uploadPhoto imgFile not exise, path=", str, "VideoLetTag");
            return false;
        }
        sg.bigo.live.filetransfer.y.y().getClass();
        sg.bigo.live.filetransfer.y.v(file, 23, onMutiUploadListener);
        return true;
    }

    static void w(cna cnaVar, d7j d7jVar) {
        byte b2 = d7jVar.i;
        Handler handler = z;
        if (b2 != 0) {
            handler.post(new g0(cnaVar, d7jVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = d7jVar.j;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                fpn fpnVar = (fpn) it.next();
                VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
                videoSimpleItem.readFromProto(fpnVar, false);
                arrayList.add(videoSimpleItem);
            }
        }
        handler.post(new sg.bigo.live.manager.video.f0(cnaVar, arrayList));
    }

    static void x(bna bnaVar, b7j b7jVar) {
        byte b2 = b7jVar.j;
        Handler handler = z;
        if (b2 != 0) {
            handler.post(new k0(bnaVar, b7jVar));
            return;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = b7jVar.k;
        if (arrayList2 != null) {
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                fpn fpnVar = (fpn) it.next();
                VideoSimpleItem videoSimpleItem = new VideoSimpleItem();
                videoSimpleItem.readFromProto(fpnVar, false);
                arrayList.add(videoSimpleItem);
            }
        }
        handler.post(new j0(bnaVar, arrayList));
    }

    static void y(byte b2, com.yy.sdk.protocol.partial.y yVar, ejk ejkVar, String str, long j2, String str2, int i2) {
        int g2 = yVar.g();
        int size = yVar.k() != null ? yVar.k().size() : 0;
        e7e w2 = e7e.w(b2, yVar.seq());
        if (b2 == 1) {
            w2.n(str2);
            if (str2.equals("1")) {
                w2.i(Integer.valueOf(ejkVar.c0), "has_custom_video_flow");
                w2.i(Long.valueOf(ejkVar.d0), "custom_video_flow_before_update_cost");
                w2.i(Long.valueOf(ejkVar.e0), "custom_video_flow_and_updated_cost");
            }
        }
        int i3 = ejkVar.B;
        if (b2 == 9) {
            int i4 = i2 == 1 ? 1 : 0;
            String u2 = yVar.u();
            if (!TextUtils.isEmpty(u2)) {
                w2.i(u2, "dispatch_id");
            }
            i3 = i4;
        }
        w2.i(Integer.valueOf(i3), "is_refresh");
        w2.i(Boolean.FALSE, "is_hot_tab");
        w2.i(Integer.valueOf(ejkVar.f12762s ? 1 : 0), "dync_retry");
        w2.i(str, "linkd_detail");
        w2.f(g2, size, j2);
        if (e7e.e == -1) {
            e7e.e = j2;
        }
    }
}

~~~

## com/yy/sdk/service/YYService.java
~~~java
package com.yy.sdk.service;

import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;
import android.os.PowerManager;
import android.os.SystemClock;
import android.util.Log;
import java.util.concurrent.atomic.AtomicInteger;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import video.like.asa;
import video.like.cas;
import video.like.dwd;
import video.like.hrp;
import video.like.knh;
import video.like.lbl;
import video.like.m6n;
import video.like.oo3;
import video.like.qdp;
import video.like.qmm;
import video.like.rh4;
import video.like.tjf;
import video.like.vbs;

/* loaded from: classes3.dex */
public class YYService extends Service {
    private long z = -1;
    private AtomicInteger y = new AtomicInteger();

    /* renamed from: x, reason: collision with root package name */
    private com.yy.sdk.service.z f5943x = new com.yy.sdk.service.z();

    final class w implements Runnable {
        final /* synthetic */ boolean z;

        w(boolean z) {
            this.z = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            YYService.z(YYService.this, this.z);
        }
    }

    final class x implements oo3<Throwable> {
        @Override // video.like.oo3
        public final void accept(Throwable th) {
            tjf.x("YYService", Log.getStackTraceString(th));
        }
    }

    final class y implements Runnable {
        @Override // java.lang.Runnable
        public final void run() {
            m6n.x().a();
        }
    }

    final class z implements Runnable {
        final /* synthetic */ cas y;
        final /* synthetic */ Intent z;

        z(Intent intent, cas casVar) {
            this.z = intent;
            this.y = casVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                YYService.y(YYService.this, this.z, this.y);
            } catch (SecurityException e) {
                tjf.x("yysdk-svc", "triggerKeepAliveStrategy ex : " + e.getMessage());
            }
        }
    }

    static void y(YYService yYService, Intent intent, cas casVar) {
        yYService.getClass();
        if (intent == null || !knh.z.equals(intent.getAction())) {
            return;
        }
        intent.getIntExtra("requestCode", -1);
        if (intent.getLongExtra("oriTime", 0L) > 0) {
            SystemClock.elapsedRealtime();
        }
        if (yYService.z <= 0 || SystemClock.elapsedRealtime() - yYService.z > 20000) {
            qmm qmmVar = new qmm(((PowerManager) yYService.getSystemService("power")).newWakeLock(1, "BigoLiveService"), "[BigoLiveService@" + SystemClock.elapsedRealtime() + "]");
            qmmVar.z();
            qmmVar.x();
            asa i2 = casVar.i2();
            if (i2 != null && !i2.R1(qmmVar)) {
                qmmVar.y();
            }
            yYService.z = SystemClock.elapsedRealtime();
        }
    }

    static void z(YYService yYService, boolean z2) {
        yYService.getClass();
        cas casVar = (cas) vbs.E();
        if (yYService.y.get() <= 0 || z2) {
            casVar.E(false);
            casVar.D0(false);
            casVar.y2();
            dwd.g();
        }
    }

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        hrp.u("RoomProXLog", "[YYService]onBind bindCnt is " + this.y.incrementAndGet());
        AppExecutors.g().b(TaskType.BACKGROUND, new y(), new x());
        cas casVar = (cas) vbs.E();
        com.yy.sdk.service.z zVar = this.f5943x;
        zVar.getClass();
        int i = Build.VERSION.SDK_INT;
        if (i == 21 || i == 22) {
            qdp.v(new com.yy.sdk.service.y(zVar), 5000L);
        }
        return casVar;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        hrp.u("RoomProXLog", "[YYService]onDestroy");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final void onRebind(Intent intent) {
        super.onRebind(intent);
        hrp.u("RoomProXLog", "[YYService]onRebind bindCnt is " + this.y.incrementAndGet());
        lbl.v().w();
        m6n.x().a();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) {
        String action = intent != null ? intent.getAction() : "";
        hrp.u("RoomProXLog", "[YYService]onStartCommand:" + action);
        rh4.w().post(new z(intent, (cas) vbs.E()));
        vbs.D(action);
        return 1;
    }

    @Override // android.app.Service
    public final boolean onUnbind(Intent intent) {
        m6n.x().b();
        int decrementAndGet = this.y.decrementAndGet();
        boolean booleanExtra = intent.getBooleanExtra("FromYYGlobal", false);
        hrp.u("RoomProXLog", "[YYService]onUnbind bindCnt is " + decrementAndGet + ", from YYGlobal is " + booleanExtra);
        AppExecutors.g().a(TaskType.BACKGROUND, new w(booleanExtra));
        return true;
    }
}

~~~

## com/yy/sdk/service/z.java
~~~java
package com.yy.sdk.service;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import video.like.chb;
import video.like.qdp;
import video.like.tjf;

/* loaded from: classes3.dex */
public final class z {
    private ServiceConnection y = new ServiceConnectionC0625z();
    private chb z;

    /* renamed from: com.yy.sdk.service.z$z, reason: collision with other inner class name */
    final class ServiceConnectionC0625z implements ServiceConnection {

        /* renamed from: com.yy.sdk.service.z$z$z, reason: collision with other inner class name */
        final class RunnableC0626z implements Runnable {
            RunnableC0626z() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                ServiceConnectionC0625z serviceConnectionC0625z = ServiceConnectionC0625z.this;
                if (z.this.z == null || !z.this.z.asBinder().isBinderAlive()) {
                    return;
                }
                try {
                    z.this.z.Mb();
                    qdp.x(this);
                    qdp.v(this, 15000L);
                } catch (RemoteException e) {
                    tjf.x("FakeDaemonClient", "fake client ping err!");
                    tjf.x("FakeDaemonClient", Log.getStackTraceString(e));
                }
            }
        }

        ServiceConnectionC0625z() {
        }

        @Override // android.content.ServiceConnection
        public final void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            z.this.z = chb.z.y(iBinder);
            qdp.v(new RunnableC0626z(), 15000L);
        }

        @Override // android.content.ServiceConnection
        public final void onServiceDisconnected(ComponentName componentName) {
            tjf.x("FakeDaemonClient", "fake client disconnected!");
        }
    }
}

~~~

## com/yy/sdk/service/y.java
~~~java
package com.yy.sdk.service;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import video.like.eva;
import video.like.gn0;

/* loaded from: classes3.dex */
final class y implements Runnable {
    final /* synthetic */ z z;

    y(z zVar) {
        this.z = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ServiceConnection serviceConnection;
        try {
            Context w = gn0.w();
            Intent intent = new Intent(gn0.w(), (Class<?>) YYService.class);
            serviceConnection = this.z.y;
            w.bindService(intent, serviceConnection, 1);
        } catch (Exception e) {
            eva.z(e, "bindService error:", "FakeDaemonClient");
        }
    }
}

~~~

## sg/bigo/live/manager/video/w.java
~~~java
package sg.bigo.live.manager.video;

import android.os.RemoteException;
import video.like.ooi;
import video.like.uqa;

/* loaded from: classes3.dex */
final class w implements Runnable {
    final /* synthetic */ ooi y;
    final /* synthetic */ uqa z;

    w(uqa uqaVar, ooi ooiVar) {
        this.z = uqaVar;
        this.y = ooiVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        uqa uqaVar = this.z;
        if (uqaVar != null) {
            try {
                uqaVar.ie(this.y.j);
            } catch (RemoteException unused) {
            }
        }
    }
}

~~~

## Transport and service implementation discovery

### com/o/zzz/imchat/gif/manager/TenorManager.java
~~~java
package com.o.zzz.imchat.gif.manager;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.o.zzz.imchat.gif.bean.TenorGifBean;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.u;
import kotlin.x;
import kotlinx.coroutines.a;
import kotlinx.coroutines.g;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.apicache.GsonHelper;
import sg.bigo.kt.coroutine.AppDispatchers;
import video.like.C2433R;
import video.like.c8m;
import video.like.kqd;
import video.like.l4m;
import video.like.m8m;
import video.like.n8o;
import video.like.o1p;
import video.like.q8m;
import video.like.s7n;
import video.like.sp9;
import video.like.t2i;
import video.like.tjf;

/* loaded from: classes29.dex */
public final class TenorManager {

    @NotNull
    public static final TenorManager z = new TenorManager();

    @NotNull
    private static final HashMap<String, Pair<String, List<o1p>>> y = new HashMap<>();

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private static final kqd f3785x = x.y(new Function0<t2i>() { // from class: com.o.zzz.imchat.gif.manager.TenorManager$okHttpClient$2
        @Override // kotlin.jvm.functions.Function0
        public final t2i invoke() {
            return ((sp9) s7n.z(sp9.class)).j();
        }
    });

    private TenorManager() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00c0 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    /* JADX WARN: Type inference failed for: r18v0, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Serializable v(String str, String str2, String str3, boolean z2, int i, ContinuationImpl continuationImpl) {
        TenorManager$requestGifList$1 tenorManager$requestGifList$1;
        int i2;
        ArrayList arrayList;
        String str4;
        boolean z3;
        int i3;
        TenorManager tenorManager;
        Ref.ObjectRef objectRef;
        g w;
        TenorManager$requestGifList$2 tenorManager$requestGifList$2;
        ArrayList arrayList2;
        boolean z4;
        Pair<String, List<o1p>> pair;
        if (continuationImpl instanceof TenorManager$requestGifList$1) {
            tenorManager$requestGifList$1 = (TenorManager$requestGifList$1) continuationImpl;
            int i4 = tenorManager$requestGifList$1.label;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                tenorManager$requestGifList$1.label = i4 - Integer.MIN_VALUE;
                Object obj = tenorManager$requestGifList$1.result;
                CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                i2 = tenorManager$requestGifList$1.label;
                if (i2 != 0) {
                    u.y(obj);
                    arrayList = new ArrayList();
                    Ref.ObjectRef objectRef2 = new Ref.ObjectRef();
                    objectRef2.element = str3;
                    try {
                        w = AppDispatchers.w();
                        tenorManager$requestGifList$2 = new TenorManager$requestGifList$2(str2, i, objectRef2, arrayList, null);
                        tenorManager$requestGifList$1.L$0 = this;
                        str4 = str;
                    } catch (Exception e) {
                        e = e;
                        str4 = str;
                    }
                    try {
                        tenorManager$requestGifList$1.L$1 = str4;
                        tenorManager$requestGifList$1.L$2 = arrayList;
                        tenorManager$requestGifList$1.L$3 = objectRef2;
                        z3 = z2;
                    } catch (Exception e2) {
                        e = e2;
                        z3 = z2;
                        i3 = i;
                        tenorManager = this;
                        objectRef = objectRef2;
                        tjf.w("TenorManager", "requestGifList", e);
                        n8o.y(i3);
                        arrayList2 = arrayList;
                        z4 = z3;
                        Pair<String, List<o1p>> pair2 = new Pair<>(objectRef.element, arrayList2);
                        String str5 = (String) objectRef.element;
                        tenorManager.getClass();
                        if (z4) {
                        }
                        return pair2;
                    }
                    try {
                        tenorManager$requestGifList$1.Z$0 = z3;
                        i3 = i;
                    } catch (Exception e3) {
                        e = e3;
                        i3 = i;
                        tenorManager = this;
                        objectRef = objectRef2;
                        tjf.w("TenorManager", "requestGifList", e);
                        n8o.y(i3);
                        arrayList2 = arrayList;
                        z4 = z3;
                        Pair<String, List<o1p>> pair22 = new Pair<>(objectRef.element, arrayList2);
                        String str52 = (String) objectRef.element;
                        tenorManager.getClass();
                        if (z4) {
                        }
                        return pair22;
                    }
                    try {
                        tenorManager$requestGifList$1.I$0 = i3;
                        tenorManager$requestGifList$1.label = 1;
                        if (a.v(w, tenorManager$requestGifList$2, tenorManager$requestGifList$1) == coroutineSingletons) {
                            return coroutineSingletons;
                        }
                        tenorManager = this;
                        arrayList2 = arrayList;
                        z4 = z3;
                        objectRef = objectRef2;
                    } catch (Exception e4) {
                        e = e4;
                        tenorManager = this;
                        objectRef = objectRef2;
                        tjf.w("TenorManager", "requestGifList", e);
                        n8o.y(i3);
                        arrayList2 = arrayList;
                        z4 = z3;
                        Pair<String, List<o1p>> pair222 = new Pair<>(objectRef.element, arrayList2);
                        String str522 = (String) objectRef.element;
                        tenorManager.getClass();
                        if (z4) {
                        }
                        return pair222;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    int i5 = tenorManager$requestGifList$1.I$0;
                    z4 = tenorManager$requestGifList$1.Z$0;
                    objectRef = (Ref.ObjectRef) tenorManager$requestGifList$1.L$3;
                    ?? r6 = (List) tenorManager$requestGifList$1.L$2;
                    String str6 = (String) tenorManager$requestGifList$1.L$1;
                    tenorManager = (TenorManager) tenorManager$requestGifList$1.L$0;
                    try {
                        u.y(obj);
                        arrayList2 = r6;
                        str4 = str6;
                    } catch (Exception e5) {
                        e = e5;
                        i3 = i5;
                        z3 = z4;
                        arrayList = r6;
                        str4 = str6;
                        tjf.w("TenorManager", "requestGifList", e);
                        n8o.y(i3);
                        arrayList2 = arrayList;
                        z4 = z3;
                        Pair<String, List<o1p>> pair2222 = new Pair<>(objectRef.element, arrayList2);
                        String str5222 = (String) objectRef.element;
                        tenorManager.getClass();
                        if (z4) {
                        }
                        return pair2222;
                    }
                }
                Pair<String, List<o1p>> pair22222 = new Pair<>(objectRef.element, arrayList2);
                String str52222 = (String) objectRef.element;
                tenorManager.getClass();
                if (z4 && str4 != null && !TextUtils.isEmpty(str4)) {
                    HashMap<String, Pair<String, List<o1p>>> hashMap = y;
                    pair = hashMap.get(str4);
                    if (pair != null) {
                        hashMap.put(str4, pair22222);
                    } else {
                        List<o1p> second = pair.getSecond();
                        ArrayList arrayList3 = new ArrayList();
                        arrayList3.addAll(second);
                        arrayList3.addAll(arrayList2);
                        hashMap.put(str4, new Pair<>(str52222, arrayList3));
                    }
                }
                return pair22222;
            }
        }
        tenorManager$requestGifList$1 = new TenorManager$requestGifList$1(this, continuationImpl);
        Object obj2 = tenorManager$requestGifList$1.result;
        CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        i2 = tenorManager$requestGifList$1.label;
        if (i2 != 0) {
        }
        Pair<String, List<o1p>> pair222222 = new Pair<>(objectRef.element, arrayList2);
        String str522222 = (String) objectRef.element;
        tenorManager.getClass();
        if (z4) {
            HashMap<String, Pair<String, List<o1p>>> hashMap2 = y;
            pair = hashMap2.get(str4);
            if (pair != null) {
            }
        }
        return pair222222;
    }

    @Nullable
    public static TenorGifBean y(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            l4m.z e = new l4m.z().e(url);
            e.w();
            l4m y2 = e.y();
            Object value = f3785x.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            m8m execute = ((t2i) value).z(y2).execute();
            if (execute.l0()) {
                if (execute.x() != null) {
                    try {
                        Gson z2 = GsonHelper.z();
                        q8m x2 = execute.x();
                        return (TenorGifBean) z2.fromJson(x2 != null ? x2.string() : null, TenorGifBean.class);
                    } catch (Exception unused) {
                        return null;
                    }
                }
            }
        } catch (Exception e2) {
            tjf.w("TenorManager", "get exception", e2);
        }
        return null;
    }

    @Nullable
    public final Serializable w(int i, @Nullable String str, @NotNull SuspendLambda suspendLambda) {
        String d = c8m.d(C2433R.string.dws);
        Pair<String, List<o1p>> pair = str == null ? y.get(d) : null;
        if (pair != null) {
            return pair;
        }
        String language = Locale.getDefault().getLanguage();
        if (language == null) {
            language = "en";
        }
        return v(d, "https://g.tenor.com/v1/trending?key=KO7NEZABFHCY&limit=" + i + "&locale=" + language + "&contentfilter=high" + (str != null ? "&pos=".concat(str) : ""), str, true, 302, suspendLambda);
    }

    @Nullable
    public final Serializable x(@Nullable String str, int i, @Nullable String str2, boolean z2, @NotNull SuspendLambda suspendLambda) {
        if (z2) {
            Pair<String, List<o1p>> pair = str2 == null ? y.get(str) : null;
            if (pair != null) {
                return pair;
            }
        }
        String language = Locale.getDefault().getLanguage();
        if (language == null) {
            language = "en";
        }
        return v(str, "https://g.tenor.com/v1/search?q=" + str + "&key=KO7NEZABFHCY&limit=" + i + "&locale=" + language + "&contentfilter=high" + (str2 != null ? "&pos=".concat(str2) : ""), str2, z2, 301, suspendLambda);
    }
}

~~~

### com/yy/iheima/BaseApplication.java
~~~java
package com.yy.iheima;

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

~~~

### com/yy/iheima/MyApplication.java
~~~java
package com.yy.iheima;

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

~~~

### sg/bigo/live/accountAuth/m.java
~~~java
package sg.bigo.live.accountAuth;

import video.like.b5i;
import video.like.hrp;
import video.like.s7n;
import video.like.sp9;

/* loaded from: classes8.dex */
final class m implements b5i {
    final /* synthetic */ q z;

    m(q qVar) {
        this.z = qVar;
    }

    @Override // video.like.b5i
    public final void onProgress(int i, int i2) {
    }

    @Override // video.like.b5i
    public final void y(int i, String str, Throwable th) {
        q.f(this.z, i, str, th);
    }

    @Override // video.like.b5i
    public final void z(int i, String str) {
        String str2;
        hrp.u("InstagramAuth", "code:" + i + " result:" + str);
        q qVar = this.z;
        q.h(qVar, str);
        str2 = qVar.b;
        qVar.u;
        StringBuilder sb = new StringBuilder();
        int i2 = InstagramConfig.a;
        sb.append(InstagramConfig.u());
        sb.append(str2);
        ((sp9) s7n.z(sp9.class)).i(sb.toString(), new n(qVar, str2));
    }
}

~~~

### sg/bigo/live/accountAuth/m1.java
~~~java
package sg.bigo.live.accountAuth;

import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.RemoteException;
import androidx.annotation.Nullable;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.vk.silentauth.SilentAuthInfo;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yysdk.mobile.vpsdk.VPSDKCommon;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;
import m.x.common.utils.Utils;
import net.openid.appauth.AuthorizationException;
import net.openid.appauth.RegistrationResponse;
import net.openid.appauth.a;
import net.openid.appauth.e;
import net.openid.appauth.u;
import net.openid.appauth.w;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.accountAuth.v;
import video.like.C2433R;
import video.like.b5i;
import video.like.dhb;
import video.like.hrp;
import video.like.pkp;
import video.like.qcp;
import video.like.rs3;
import video.like.s7n;
import video.like.sp9;
import video.like.ug0;
import video.like.vbs;
import video.like.y31;
import video.like.yne;
import video.like.yv4;

/* loaded from: classes8.dex */
public final class m1 {
    private String a;
    private String b;
    private v.w c;
    private v.x d;
    private Handler e;
    private net.openid.appauth.a u;
    private AtomicReference<String> v;
    private y31 w;

    /* renamed from: x, reason: collision with root package name */
    private net.openid.appauth.u f7267x;
    private AuthConfiguration y;
    private rs3 z;

    final class w implements b5i {
        final /* synthetic */ String y;
        final /* synthetic */ String z;

        w(String str, String str2) {
            this.z = str;
            this.y = str2;
        }

        @Override // video.like.b5i
        public final void onProgress(int i, int i2) {
        }

        @Override // video.like.b5i
        public final void y(int i, String str, Throwable th) {
            hrp.u("YoutubeAuth", "youtube errorCode:" + i);
            hrp.u("YoutubeAuth", "youtube result:" + str);
        }

        @Override // video.like.b5i
        public final void z(int i, String str) {
            qcp.z("youtube info:", str, "YoutubeAuth");
            m1 m1Var = m1.this;
            m1.c(m1Var, str, this.z, this.y);
            try {
                String str2 = m1Var.a;
                dhb G = vbs.G();
                if (G != null) {
                    try {
                        G.Zb(str2);
                    } catch (RemoteException unused) {
                    }
                }
                String str3 = m1Var.b;
                dhb G2 = vbs.G();
                if (G2 == null) {
                    return;
                }
                G2.X6(str3);
            } catch (RemoteException | YYServiceUnboundException unused2) {
            }
        }
    }

    final class x implements u.y {
        x() {
        }

        @Override // net.openid.appauth.u.y
        public final void z(@Nullable RegistrationResponse registrationResponse, @Nullable AuthorizationException authorizationException) {
            hrp.u("YoutubeAuth", "registrationRequest complete");
            m1 m1Var = m1.this;
            y31 y31Var = m1Var.w;
            net.openid.appauth.x y = y31Var.y();
            if (authorizationException == null) {
                y.e(registrationResponse);
                y31Var.x(y);
            }
            if (registrationResponse == null) {
                return;
            }
            m1Var.v.set(registrationResponse.y);
            m1Var.e();
        }
    }

    final class y implements a.y {
        y() {
        }

        @Override // net.openid.appauth.a.y
        public final void z(@Nullable net.openid.appauth.a aVar) {
            m1.b(m1.this, aVar);
        }
    }

    final class z implements a.y {
        z() {
        }

        @Override // net.openid.appauth.a.y
        public final void z(@Nullable net.openid.appauth.a aVar) {
            m1.b(m1.this, aVar);
        }
    }

    public m1(rs3 rs3Var) {
        this(rs3Var, null);
    }

    public m1(rs3 rs3Var, v.w wVar) {
        this.v = new AtomicReference<>();
        this.e = new Handler(Looper.getMainLooper());
        this.z = rs3Var;
        this.c = wVar;
        Context applicationContext = rs3Var.getContext().getApplicationContext();
        this.w = y31.z(applicationContext);
        this.y = AuthConfiguration.w(applicationContext);
    }

    static void b(m1 m1Var, net.openid.appauth.a aVar) {
        m1Var.getClass();
        if (aVar == null) {
            hrp.u("YoutubeAuth", "AuthorizationServiceConfiguration is null");
            return;
        }
        hrp.u("YoutubeAuth", "handleFetchConfigComplete");
        m1Var.u = aVar;
        AppExecutors.g().a(TaskType.BACKGROUND, new yne(m1Var, 3));
    }

    static void c(m1 m1Var, String str, String str2, String str3) {
        m1Var.getClass();
        hrp.u("YoutubeAuth", "parseUserInfo: " + str);
        try {
            JSONArray optJSONArray = new JSONObject(str).optJSONArray("items");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                m1Var.a = optJSONArray.optJSONObject(0).optString(SilentAuthInfo.KEY_ID);
            }
            m1Var.b = "1";
            v vVar = new v(m1Var.z, new o1(m1Var));
            vVar.b(m1Var.d);
            vVar.c(32, str2, str3, m1Var.a, m1Var.b, true, true);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        hrp.u("YoutubeAuth", "initClient");
        if (this.y.z() != null) {
            this.v.set(this.y.z());
            e();
            return;
        }
        RegistrationResponse u = this.w.y().u();
        this.w.x(new net.openid.appauth.x(u));
        if (u != null) {
            this.v.set(u.y);
            return;
        }
        e.z zVar = new e.z(this.w.y().w(), Collections.singletonList(this.y.v()));
        zVar.u();
        net.openid.appauth.e z2 = zVar.z();
        synchronized (this) {
            this.f7267x.v(z2, new x());
        }
    }

    private void j() {
        synchronized (this) {
            net.openid.appauth.u uVar = this.f7267x;
            if (uVar != null) {
                try {
                    uVar.x();
                } catch (IllegalArgumentException unused) {
                }
            }
            ug0.z zVar = new ug0.z();
            yv4 yv4Var = yv4.z;
            zVar.y();
            this.f7267x = new net.openid.appauth.u(this.z.getContext(), zVar.z());
        }
    }

    public static void m(Context context) {
        y31 z2 = y31.z(context);
        net.openid.appauth.x y2 = z2.y();
        net.openid.appauth.x xVar = new net.openid.appauth.x();
        if (y2.u() != null) {
            xVar.e(y2.u());
        }
        z2.x(xVar);
    }

    public final void d() {
        Long x2;
        if (!Utils.L(this.z.getContext())) {
            pkp.w(this.z.getContext().getString(C2433R.string.cz_), 0);
            return;
        }
        j();
        if (this.w.y().x() != null && ((x2 = this.w.y().x()) == null || x2.longValue() >= System.currentTimeMillis())) {
            f(this.w.y().y(), this.w.y().a());
            return;
        }
        Long x3 = this.w.y().x();
        if (x3 != null && x3.longValue() < System.currentTimeMillis()) {
            j();
            net.openid.appauth.g z2 = this.w.y().z();
            synchronized (this) {
                this.f7267x.u(z2, new n1(this));
            }
            return;
        }
        if (this.w.y().w() != null) {
            h();
        } else if (this.y.x() != null) {
            net.openid.appauth.a.z(this.y.x(), new z());
        } else {
            this.w.x(new net.openid.appauth.x());
            h();
        }
    }

    public final void e() {
        hrp.u("YoutubeAuth", "do auth");
        j();
        try {
            PendingIntent activity = PendingIntent.getActivity(this.z.getContext(), 0, new Intent(this.z.getContext(), (Class<?>) YoutubeTokenActivity.class), Build.VERSION.SDK_INT >= 31 ? VPSDKCommon.KEY_VPSDK_ANDROID_CONFIG_ENABLE_EXTRA_HD : 0);
            synchronized (this) {
                net.openid.appauth.u uVar = this.f7267x;
                net.openid.appauth.a w2 = this.w.y().w();
                if (w2 == null) {
                    w2 = this.u;
                }
                AuthConfiguration authConfiguration = this.y;
                w.z zVar = new w.z(w2, authConfiguration.z(), Performance.TOOL_PERFORMANCE_CODE, authConfiguration.v());
                zVar.b(authConfiguration.b());
                uVar.w(zVar.z(), activity);
            }
        } catch (ActivityNotFoundException | IllegalStateException e) {
            hrp.w("YoutubeAuth", "doAuth", e);
        }
    }

    public final void f(String str, String str2) {
        hrp.u("YoutubeAuth", "youtube accessToken:" + str);
        ((sp9) s7n.z(sp9.class)).i("https://www.googleapis.com/youtube/v3/channels?part=snippet%2CcontentDetails%2CbrandingSettings&mine=true&access_token=" + str, new w(str, str2));
    }

    public final void g() {
        net.openid.appauth.a.z(this.y.x(), new y());
    }

    public final void i() {
        net.openid.appauth.u uVar = this.f7267x;
        if (uVar != null) {
            try {
                uVar.x();
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    public final void k(u.w wVar) {
        j();
        net.openid.appauth.g z2 = this.w.y().z();
        synchronized (this) {
            this.f7267x.u(z2, wVar);
        }
    }

    public final void l(v.x xVar) {
        this.d = xVar;
    }
}

~~~

### sg/bigo/live/accountAuth/q.java
~~~java
package sg.bigo.live.accountAuth;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.applovin.sdk.AppLovinEventParameters;
import com.facebook.AccessToken;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.vk.silentauth.SilentAuthInfo;
import com.yy.iheima.CompatBaseActivity;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.accountAuth.v;
import sg.bigo.live.login.LoginInsFailFeedbackDialog;
import sg.bigo.live.setting.BigoLiveAccountActivity;
import sg.bigo.live.web.WebPageForInstagram;
import video.like.cua;
import video.like.eep;
import video.like.enf;
import video.like.f21;
import video.like.f6h;
import video.like.s7n;
import video.like.sp9;
import video.like.t23;
import video.like.ym;

/* loaded from: classes8.dex */
public final class q {
    private static int f;
    private String a;
    private String b;
    private String c;
    private Handler d = new Handler(Looper.getMainLooper());
    private long e;
    private String u;
    private v.x v;
    private v.w w;

    /* renamed from: x, reason: collision with root package name */
    private boolean f7270x;
    private Context y;
    private CompatBaseActivity z;

    public q(CompatBaseActivity compatBaseActivity, v.w wVar) {
        this.z = compatBaseActivity;
        this.w = wVar;
        this.y = compatBaseActivity.getApplicationContext();
    }

    public q(CompatBaseActivity compatBaseActivity, v.w wVar, boolean z) {
        this.z = compatBaseActivity;
        this.w = wVar;
        this.y = compatBaseActivity.getApplicationContext();
        this.f7270x = z;
    }

    static void f(q qVar, int i, String str, Throwable th) {
        qVar.getClass();
        BigoLiveAccountActivity.hk("insAuth getToken onFailure, errorCode =" + i + " result:" + str);
        enf y = enf.y();
        StringBuilder w = cua.w(i, "ins errorCode=", ", result=", str, ", Throwable=");
        w.append(th);
        y.o("3rd_party_auth_error", w.toString());
        qVar.d.post(new p(qVar, i));
        eep.z(f).with("operation", (Object) 4).with("is_login", (Object) Boolean.valueOf(qVar.f7270x)).with("interval", (Object) Long.valueOf(System.currentTimeMillis() - qVar.e)).with("fail_info", (Object) f21.y(i, "getToken errorCode=", ",result=", str)).report();
    }

    static void g(q qVar, int i) {
        qVar.d.post(new p(qVar, i));
    }

    static void h(q qVar, String str) {
        qVar.getClass();
        try {
            JSONObject jSONObject = new JSONObject(str);
            qVar.b = jSONObject.optString(AccessToken.ACCESS_TOKEN_KEY);
            qVar.u = jSONObject.optString("user_id");
        } catch (JSONException unused) {
        }
    }

    static void i(q qVar, String str) {
        v vVar = new v(new ym(qVar.z), new o(qVar));
        vVar.b(qVar.v);
        vVar.d(64, str, qVar.a, qVar.c, true, true);
    }

    public final void k(boolean z) {
        CompatBaseActivity<?> compatBaseActivity = this.z;
        if (z) {
            new LoginInsFailFeedbackDialog().show(compatBaseActivity);
            return;
        }
        this.e = System.currentTimeMillis();
        this.f7270x = z;
        int i = InstagramConfig.a;
        WebPageForInstagram.Ak(compatBaseActivity, InstagramConfig.x());
        f = 4;
        eep.z(4).with("operation", (Object) 1).with("is_login", (Object) Boolean.valueOf(this.f7270x)).report();
    }

    public final void l(int i, int i2, Intent intent) {
        if (intent == null || i2 != -1) {
            enf.y().o("3rd_party_auth_error", "ins resultCode=" + i2);
            this.d.post(new p(this, 0));
            if (i2 == 0) {
                t23.y(System.currentTimeMillis() - this.e, eep.z(f).with("operation", (Object) 3).with("is_login", (Object) Boolean.valueOf(this.f7270x)), "interval");
                return;
            }
            eep.z(f).with("operation", (Object) 4).with("is_login", (Object) Boolean.valueOf(this.f7270x)).with("interval", (Object) Long.valueOf(System.currentTimeMillis() - this.e)).with("fail_info", (Object) ("onActivityResult resultCode=" + i + ",data=" + intent)).report();
            return;
        }
        String stringExtra = intent.getStringExtra(Performance.TOOL_PERFORMANCE_CODE);
        if (!TextUtils.isEmpty(stringExtra)) {
            f6h.z zVar = new f6h.z();
            zVar.v(f6h.a);
            int i3 = InstagramConfig.a;
            zVar.z("client_id", InstagramConfig.w());
            zVar.z("client_secret", InstagramConfig.v());
            zVar.z("grant_type", "authorization_code");
            zVar.z("redirect_uri", "https://like.video/instagram/auth");
            zVar.z(Performance.TOOL_PERFORMANCE_CODE, stringExtra);
            ((sp9) s7n.z(sp9.class)).b(InstagramConfig.y(), zVar.w(), new m(this));
            return;
        }
        boolean booleanExtra = intent.getBooleanExtra("fallback", false);
        eep.z(f).with("operation", (Object) 4).with("is_login", (Object) Boolean.valueOf(this.f7270x)).with("interval", (Object) Long.valueOf(System.currentTimeMillis() - this.e)).with("fail_info", (Object) intent.getStringExtra("fallback_reason")).report();
        if (!booleanExtra) {
            k(this.f7270x);
            return;
        }
        f = 4;
        this.e = System.currentTimeMillis();
        eep.z(f).with("operation", (Object) 1).with("is_login", (Object) Boolean.valueOf(this.f7270x)).report();
        int i4 = InstagramConfig.a;
        WebPageForInstagram.Ak(this.z, InstagramConfig.x());
    }

    public final void m(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.optString(AppLovinEventParameters.USER_ACCOUNT_IDENTIFIER);
            this.u = jSONObject.optString(SilentAuthInfo.KEY_ID);
        } catch (Exception unused) {
        }
    }

    public final void n(v.x xVar) {
        this.v = xVar;
    }
}

~~~

### sg/bigo/live/config/SettingGroupHelper.java
~~~java
package sg.bigo.live.config;

import android.content.Context;
import android.os.Build;
import com.google.gson.Gson;
import com.huawei.hms.framework.common.ContainerUtils;
import com.huawei.hms.push.constant.RemoteMessageConst;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.call.h;
import com.yysdk.mobile.vpsdk.utils.DeviceLevelUtils;
import io.appmetrica.analytics.networktasks.internal.CommonUrlParts;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptySet;
import kotlin.collections.r;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.x.common.utils.Utils;
import m.x.common.utils.location.LocationInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.bigostat.info.shortvideo.NearByReporter;
import sg.bigo.live.imchat.datatypes.BGGroupInviteMessage;
import video.like.ac9;
import video.like.ca5;
import video.like.fvj;
import video.like.gcn;
import video.like.gn0;
import video.like.hrp;
import video.like.jq;
import video.like.khg;
import video.like.lt8;
import video.like.mnk;
import video.like.p4m;
import video.like.pk3;
import video.like.q4m;
import video.like.q8m;
import video.like.rl0;
import video.like.s1l;
import video.like.s7n;
import video.like.s9;
import video.like.snk;
import video.like.sp9;
import video.like.t2i;
import video.like.tbn;
import video.like.uj9;
import video.like.vo2;
import video.like.wjf;
import video.like.yk3;
import video.like.zif;

@SourceDebugExtension({"SMAP\nSettingGroupHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SettingGroupHelper.kt\nsg/bigo/live/config/SettingGroupHelper\n+ 2 StringExt.kt\nsg/bigo/live/util/StringExtKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n+ 5 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 6 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,345:1\n25#2,4:346\n25#2,4:350\n25#2,4:363\n25#2,4:367\n25#2,4:379\n1#3:354\n37#4,2:355\n13309#5:357\n13310#5:360\n13309#5:361\n13310#5:372\n13309#5,2:376\n1855#6,2:358\n1855#6:362\n1856#6:371\n1855#6,2:373\n1855#6:375\n1856#6:378\n*S KotlinDebug\n*F\n+ 1 SettingGroupHelper.kt\nsg/bigo/live/config/SettingGroupHelper\n*L\n61#1:346,4\n62#1:350,4\n204#1:363,4\n206#1:367,4\n343#1:379,4\n151#1:355,2\n156#1:357\n156#1:360\n193#1:361\n193#1:372\n325#1:376,2\n159#1:358,2\n194#1:362\n194#1:371\n253#1:373,2\n323#1:375\n323#1:378\n*E\n"})
/* loaded from: classes7.dex */
public final class SettingGroupHelper {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f7927x = 0;
    private static final long z = TimeUnit.HOURS.toMillis(6);

    @NotNull
    private static String y = "";

    private static JSONArray a(String str) {
        JSONArray jSONArray = new JSONArray();
        if (!Intrinsics.areEqual(str, "likee_group_v1")) {
            return jSONArray;
        }
        Set<String> z2 = z();
        if (z2.isEmpty()) {
            z2 = null;
        }
        if (z2 != null) {
            for (String str2 : z2) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", str2);
                jSONArray.put(jSONObject);
            }
        }
        return jSONArray;
    }

    private static Pair b(String str) {
        if (str == null) {
            return null;
        }
        switch (str.hashCode()) {
            case -1755928148:
                if (str.equals("likee_group_v1")) {
                    return new Pair(sg.bigo.live.pref.z.A().P5, sg.bigo.live.pref.z.A().R5);
                }
                return null;
            case -804450152:
                if (str.equals("config_v1")) {
                    return new Pair(sg.bigo.live.pref.z.A().O5, sg.bigo.live.pref.z.A().S5);
                }
                return null;
            case 1804369491:
                str.equals("likee_mediaSDK_group_v1");
                return null;
            case 2059348264:
                if (str.equals("goose_config")) {
                    return new Pair(sg.bigo.live.pref.z.A().Q5, sg.bigo.live.pref.z.A().T5);
                }
                return null;
            default:
                return null;
        }
    }

    public static void c(@NotNull String resultJson, @NotNull ArrayList targetAbFlags) {
        JSONObject optJSONObject;
        JSONArray optJSONArray;
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(targetAbFlags, "targetAbFlags");
        Intrinsics.checkNotNullParameter(resultJson, "resultJson");
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject2 = new JSONObject(resultJson);
            if (jSONObject2.optInt(Performance.TOOL_PERFORMANCE_CODE, 0) != 200) {
                jSONObject2 = null;
            }
            if (jSONObject2 != null && (optJSONObject = jSONObject2.optJSONObject("data")) != null && (optJSONArray = optJSONObject.optJSONArray("newConfigList")) != null) {
                int length = optJSONArray.length();
                for (int i = 0; i < length; i++) {
                    try {
                        jSONObject = optJSONArray.optJSONObject(i);
                    } catch (Exception unused) {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        if (Intrinsics.areEqual(BizType.SDK.getBizTypeName(), jSONObject.optString("bizType"))) {
                            final String optString = jSONObject.optString(BGGroupInviteMessage.KEY_GROUP_NAME);
                            final JSONArray optJSONArray2 = jSONObject.optJSONArray("configList");
                            final boolean optBoolean = jSONObject.optBoolean("changed", true);
                            if (optJSONArray2 != null && optJSONArray2.length() > 0 && optBoolean) {
                                if (optString != null) {
                                    int hashCode = optString.hashCode();
                                    if (hashCode == -453257520) {
                                        if (!optString.equals("abr_config")) {
                                        }
                                        d(optJSONArray2, arrayList, new lt8<String[], String[], String[], Unit>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(3);
                                            }

                                            @Override // video.like.lt8
                                            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr, String[] strArr2, String[] strArr3) {
                                                invoke2(strArr, strArr2, strArr3);
                                                return Unit.z;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull final String[] keys, @NotNull final String[] values, @NotNull final String[] obsoleteKeys) {
                                                Intrinsics.checkNotNullParameter(keys, "keys");
                                                Intrinsics.checkNotNullParameter(values, "values");
                                                Intrinsics.checkNotNullParameter(obsoleteKeys, "obsoleteKeys");
                                                int i2 = SettingGroupHelper.f7927x;
                                                final String str = optString;
                                                new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final String invoke() {
                                                        String str2 = str;
                                                        int length2 = keys.length;
                                                        int length3 = values.length;
                                                        int length4 = obsoleteKeys.length;
                                                        StringBuilder z2 = jq.z(length2, "handleOtherGroup grouName = ", str2, ",key=", ",values=");
                                                        z2.append(length3);
                                                        z2.append(",obsoleteKeys=");
                                                        z2.append(length4);
                                                        return z2.toString();
                                                    }
                                                };
                                                if (Intrinsics.areEqual(optString, "goose_config")) {
                                                    ac9.w().a(keys, values);
                                                    ac9.w().z(obsoleteKeys);
                                                    return;
                                                }
                                                if (!Intrinsics.areEqual(optString, "abr_config")) {
                                                    h.x().a(keys, values);
                                                    return;
                                                }
                                                try {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    int length2 = keys.length;
                                                    int i3 = 0;
                                                    int i4 = 0;
                                                    while (i3 < length2) {
                                                        linkedHashMap.put(keys[i3], values[i4]);
                                                        i3++;
                                                        i4++;
                                                    }
                                                    int i5 = SettingGroupHelper.f7927x;
                                                    String json = new Gson().toJson(linkedHashMap);
                                                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                                                    SettingGroupHelper.f(json);
                                                } catch (Exception e) {
                                                    hrp.d("catch block", String.valueOf(e));
                                                }
                                            }
                                        });
                                    } else if (hashCode != 1804369491) {
                                        if (hashCode == 2059348264) {
                                            if (!optString.equals("goose_config")) {
                                            }
                                            d(optJSONArray2, arrayList, new lt8<String[], String[], String[], Unit>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$2
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(3);
                                                }

                                                @Override // video.like.lt8
                                                public /* bridge */ /* synthetic */ Unit invoke(String[] strArr, String[] strArr2, String[] strArr3) {
                                                    invoke2(strArr, strArr2, strArr3);
                                                    return Unit.z;
                                                }

                                                /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                                public final void invoke2(@NotNull final String[] keys, @NotNull final String[] values, @NotNull final String[] obsoleteKeys) {
                                                    Intrinsics.checkNotNullParameter(keys, "keys");
                                                    Intrinsics.checkNotNullParameter(values, "values");
                                                    Intrinsics.checkNotNullParameter(obsoleteKeys, "obsoleteKeys");
                                                    int i2 = SettingGroupHelper.f7927x;
                                                    final String str = optString;
                                                    new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$2.1
                                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                        {
                                                            super(0);
                                                        }

                                                        @Override // kotlin.jvm.functions.Function0
                                                        @NotNull
                                                        public final String invoke() {
                                                            String str2 = str;
                                                            int length2 = keys.length;
                                                            int length3 = values.length;
                                                            int length4 = obsoleteKeys.length;
                                                            StringBuilder z2 = jq.z(length2, "handleOtherGroup grouName = ", str2, ",key=", ",values=");
                                                            z2.append(length3);
                                                            z2.append(",obsoleteKeys=");
                                                            z2.append(length4);
                                                            return z2.toString();
                                                        }
                                                    };
                                                    if (Intrinsics.areEqual(optString, "goose_config")) {
                                                        ac9.w().a(keys, values);
                                                        ac9.w().z(obsoleteKeys);
                                                        return;
                                                    }
                                                    if (!Intrinsics.areEqual(optString, "abr_config")) {
                                                        h.x().a(keys, values);
                                                        return;
                                                    }
                                                    try {
                                                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                        int length2 = keys.length;
                                                        int i3 = 0;
                                                        int i4 = 0;
                                                        while (i3 < length2) {
                                                            linkedHashMap.put(keys[i3], values[i4]);
                                                            i3++;
                                                            i4++;
                                                        }
                                                        int i5 = SettingGroupHelper.f7927x;
                                                        String json = new Gson().toJson(linkedHashMap);
                                                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                                                        SettingGroupHelper.f(json);
                                                    } catch (Exception e) {
                                                        hrp.d("catch block", String.valueOf(e));
                                                    }
                                                }
                                            });
                                        }
                                    } else if (optString.equals("likee_mediaSDK_group_v1")) {
                                        d(optJSONArray2, arrayList, new lt8<String[], String[], String[], Unit>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$2
                                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                            {
                                                super(3);
                                            }

                                            @Override // video.like.lt8
                                            public /* bridge */ /* synthetic */ Unit invoke(String[] strArr, String[] strArr2, String[] strArr3) {
                                                invoke2(strArr, strArr2, strArr3);
                                                return Unit.z;
                                            }

                                            /* renamed from: invoke, reason: avoid collision after fix types in other method */
                                            public final void invoke2(@NotNull final String[] keys, @NotNull final String[] values, @NotNull final String[] obsoleteKeys) {
                                                Intrinsics.checkNotNullParameter(keys, "keys");
                                                Intrinsics.checkNotNullParameter(values, "values");
                                                Intrinsics.checkNotNullParameter(obsoleteKeys, "obsoleteKeys");
                                                int i2 = SettingGroupHelper.f7927x;
                                                final String str = optString;
                                                new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$2.1
                                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                    {
                                                        super(0);
                                                    }

                                                    @Override // kotlin.jvm.functions.Function0
                                                    @NotNull
                                                    public final String invoke() {
                                                        String str2 = str;
                                                        int length2 = keys.length;
                                                        int length3 = values.length;
                                                        int length4 = obsoleteKeys.length;
                                                        StringBuilder z2 = jq.z(length2, "handleOtherGroup grouName = ", str2, ",key=", ",values=");
                                                        z2.append(length3);
                                                        z2.append(",obsoleteKeys=");
                                                        z2.append(length4);
                                                        return z2.toString();
                                                    }
                                                };
                                                if (Intrinsics.areEqual(optString, "goose_config")) {
                                                    ac9.w().a(keys, values);
                                                    ac9.w().z(obsoleteKeys);
                                                    return;
                                                }
                                                if (!Intrinsics.areEqual(optString, "abr_config")) {
                                                    h.x().a(keys, values);
                                                    return;
                                                }
                                                try {
                                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                                    int length2 = keys.length;
                                                    int i3 = 0;
                                                    int i4 = 0;
                                                    while (i3 < length2) {
                                                        linkedHashMap.put(keys[i3], values[i4]);
                                                        i3++;
                                                        i4++;
                                                    }
                                                    int i5 = SettingGroupHelper.f7927x;
                                                    String json = new Gson().toJson(linkedHashMap);
                                                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                                                    SettingGroupHelper.f(json);
                                                } catch (Exception e) {
                                                    hrp.d("catch block", String.valueOf(e));
                                                }
                                            }
                                        });
                                    }
                                }
                            }
                            new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$handleOtherGroup$2$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final String invoke() {
                                    String str = optString;
                                    JSONArray jSONArray = optJSONArray2;
                                    return "handleOtherGroup groupName=" + str + ",len=" + (jSONArray != null ? Integer.valueOf(jSONArray.length()) : null) + ",change=" + optBoolean;
                                }
                            };
                        }
                    }
                }
            }
        } catch (JSONException unused2) {
        }
        targetAbFlags.addAll(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static void d(JSONArray jSONArray, ArrayList arrayList, lt8 lt8Var) {
        JSONObject jSONObject;
        String optString;
        String optString2;
        String[] strArr = new String[jSONArray.length()];
        String[] strArr2 = new String[jSONArray.length()];
        ArrayList arrayList2 = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            try {
                jSONObject = jSONArray.optJSONObject(i);
            } catch (JSONException unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                int optInt = jSONObject.optInt("status");
                if (-1 == optInt) {
                    String optString3 = jSONObject.optString("key");
                    if (optString3 != null) {
                        arrayList2.add(optString3);
                        optString = jSONObject.optString("key");
                        if (optString != null && (optString2 = jSONObject.optString("value")) != null) {
                            strArr[i] = optString;
                            strArr2[i] = optString2;
                            if (jSONObject.optInt(RemoteMessageConst.FROM) != 1) {
                                String optString4 = jSONObject.optString("abflag");
                                Intrinsics.checkNotNullExpressionValue(optString4, "optString(...)");
                                arrayList.add(optString4);
                            }
                        }
                    }
                } else {
                    if (1 != optInt) {
                    }
                    optString = jSONObject.optString("key");
                    if (optString != null) {
                        strArr[i] = optString;
                        strArr2[i] = optString2;
                        if (jSONObject.optInt(RemoteMessageConst.FROM) != 1) {
                        }
                    }
                }
            }
        }
        lt8Var.invoke(strArr, strArr2, arrayList2.toArray(new String[0]));
    }

    public static void e(@NotNull uj9 groupedResponse) {
        JSONObject z2;
        Intrinsics.checkNotNullParameter(groupedResponse, "groupedResponse");
        if (!groupedResponse.z) {
            SettingGroupHelper$recordVersions$1 settingGroupHelper$recordVersions$1 = new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$recordVersions$1
                @Override // kotlin.jvm.functions.Function0
                @NotNull
                public final String invoke() {
                    return "recordVersions request not success";
                }
            };
            return;
        }
        for (BizType bizType : BizType.values()) {
            for (String str : bizType.getGroupList()) {
                Pair b = b(str);
                if (b != null) {
                    String str2 = (String) groupedResponse.f19602x.get(uj9.z(bizType.getBizTypeName(), str));
                    if (str2 == null) {
                        str2 = "";
                    }
                    String v = v(str);
                    tbn tbnVar = groupedResponse.y(bizType.getBizTypeName(), str).f21251x;
                    if (((tbnVar == null || (z2 = tbnVar.z()) == null) ? 0 : z2.length()) > 0 && !Intrinsics.areEqual(v, str2)) {
                        snk snkVar = (snk) b.getFirst();
                        if (snkVar != null) {
                            snkVar.a(str2);
                        }
                        mnk mnkVar = (mnk) b.getSecond();
                        if (mnkVar != null) {
                            mnkVar.a(System.currentTimeMillis());
                        }
                    }
                    Unit unit = Unit.z;
                }
            }
        }
    }

    public static void f(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        y = str;
    }

    @NotNull
    public static String u() {
        return y;
    }

    private static String v(String str) {
        snk snkVar;
        Pair b = b(str);
        String str2 = null;
        if (b != null) {
            long currentTimeMillis = System.currentTimeMillis();
            mnk mnkVar = (mnk) b.getSecond();
            if (Math.abs(currentTimeMillis - (mnkVar != null ? mnkVar.v() : 0L)) >= z) {
                b = null;
            }
            if (b != null && (snkVar = (snk) b.getFirst()) != null) {
                str2 = snkVar.v();
            }
        }
        return str2 == null ? "" : str2;
    }

    private static JSONArray w() {
        JSONArray jSONArray = new JSONArray();
        for (BizType bizType : BizType.values()) {
            try {
                JSONArray jSONArray2 = new JSONArray();
                for (final String str : bizType.getGroupList()) {
                    if (!Intrinsics.areEqual(str, "h5_gray_v1") || ABSettingsDelegate.INSTANCE.isWebGrayReplaceEnable()) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put(BGGroupInviteMessage.KEY_GROUP_NAME, str);
                        jSONObject.put("version", v(str));
                        final JSONArray a = a(str);
                        if (a.length() > 0) {
                            jSONObject.put("keyInfoList", a);
                            new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$genBizTypeListStr$1$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                @NotNull
                                public final String invoke() {
                                    return "group = " + str + ",specify keyInfoList size=" + a.length();
                                }
                            };
                            int length = a.length();
                            for (final int i = 0; i < length; i++) {
                                new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$genBizTypeListStr$1$1$2
                                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                    {
                                        super(0);
                                    }

                                    @Override // kotlin.jvm.functions.Function0
                                    @NotNull
                                    public final String invoke() {
                                        String str2 = str;
                                        JSONObject optJSONObject = a.optJSONObject(i);
                                        return s9.x("req#groupName=", str2, ContainerUtils.KEY_VALUE_DELIMITER, optJSONObject != null ? optJSONObject.optString("key") : null);
                                    }
                                };
                            }
                        }
                        jSONArray2.put(jSONObject);
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("bizType", bizType.getBizTypeName());
                jSONObject2.put("groupInfoList", jSONArray2);
                jSONArray.put(jSONObject2);
            } catch (JSONException unused) {
            }
        }
        return jSONArray;
    }

    @NotNull
    public static String x(@NotNull String url, @Nullable Function1 function1) {
        Intrinsics.checkNotNullParameter(url, "url");
        try {
            String content = y(w());
            if (content == null) {
                content = "";
            }
            q4m.z zVar = q4m.Companion;
            khg a = LikeeConfigInitHelperKt.a();
            zVar.getClass();
            Intrinsics.checkNotNullParameter(content, "content");
            p4m z2 = q4m.z.z(content, a);
            t2i l = ((sp9) s7n.z(sp9.class)).l();
            if (function1 != null) {
                Intrinsics.checkNotNull(l);
                t2i t2iVar = (t2i) function1.invoke(l);
                if (t2iVar != null) {
                    l = t2iVar;
                }
            }
            q8m x2 = ((sp9) s7n.z(sp9.class)).y(l, url, z2, r.w()).x();
            String string = x2 != null ? x2.string() : null;
            return string == null ? "" : string;
        } catch (Exception unused) {
            return "";
        }
    }

    private static String y(JSONArray jSONArray) {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            Locale m2 = Utils.m(gn0.w());
            if (m2 != null) {
                str = m2.getLanguage() + "_" + m2.getCountry();
            } else {
                Locale locale = Locale.US;
                str = locale.getLanguage() + "_" + locale.getCountry();
            }
            LocationInfo v = zif.v(gn0.w());
            jSONObject.put("uid", yk3.z.u());
            jSONObject.put(CommonUrlParts.DEVICE_ID, yk3.u());
            jSONObject.put("appid", 48 & 4294967295L);
            jSONObject.put("client_version", fvj.b());
            jSONObject.put("country", Utils.o(gn0.w(), false));
            jSONObject.put("platform", 1);
            jSONObject.put("language", str);
            jSONObject.put("seqid", s1l.v().u() & 4294967295L);
            jSONObject.put("lng", v != null ? v.longitude : 0);
            jSONObject.put(NearByReporter.PARAM_LATITUDE, v != null ? v.latitude : 0);
            Context w = gn0.w();
            Intrinsics.checkNotNullExpressionValue(w, "getContext(...)");
            jSONObject.put("hdid", wjf.a(w));
            jSONObject.put("source", 3);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("alphaVersionFlag", 0);
            jSONObject.put("client_version_code", fvj.a());
            jSONObject.put("bizTypeList", jSONArray);
            jSONObject.put(CommonUrlParts.OS_VERSION, String.valueOf(Build.VERSION.SDK_INT));
            int u = ca5.u();
            Integer valueOf = Integer.valueOf(u);
            if (u <= 0) {
                valueOf = null;
            }
            jSONObject.put("ram", valueOf != null ? valueOf.intValue() : 0);
            String v2 = vo2.v();
            if (v2 == null) {
                v2 = "";
            }
            jSONObject.put("channel", v2);
            jSONObject.put("java_heap_max", (pk3.z / 1024) / 1024);
            jSONObject.put("weak_device", DeviceLevelUtils.isWeakDevice2(gn0.w()) ? 1 : 0);
            jSONObject.put("cpu_freq", String.valueOf(ca5.y()));
            String x2 = ca5.x();
            if (x2 == null) {
                x2 = "None";
            }
            jSONObject.put("cpu_model", x2);
            jSONObject.put("cpu_core", String.valueOf(ca5.v()));
        } catch (YYServiceUnboundException | JSONException unused) {
        }
        return jSONObject.toString();
    }

    private static Set z() {
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList v = gcn.v();
        Intrinsics.checkNotNullExpressionValue(v, "getSettings(...)");
        Iterator it = v.iterator();
        while (it.hasNext()) {
            final Class cls = (Class) it.next();
            try {
                Method[] declaredMethods = cls.getDeclaredMethods();
                Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
                for (Method method : declaredMethods) {
                    rl0 rl0Var = (rl0) method.getAnnotation(rl0.class);
                    if (rl0Var != null && (r6 = rl0Var.key()) != null) {
                        linkedHashSet.add(r6);
                    }
                    String str = "";
                    linkedHashSet.add(str);
                }
                new Function0<String>() { // from class: sg.bigo.live.config.SettingGroupHelper$allAbKeys$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    @NotNull
                    public final String invoke() {
                        return "read ISetting is " + cls + ",keySet size = " + linkedHashSet.size();
                    }
                };
            } catch (Exception unused) {
            } catch (Throwable unused2) {
                return EmptySet.INSTANCE;
            }
        }
        return linkedHashSet;
    }
}

~~~

### sg/bigo/live/cooperategame/customBridge/game9377/GameJsCheckOpenId.java
~~~java
package sg.bigo.live.cooperategame.customBridge.game9377;

import android.content.Context;
import com.google.android.gms.common.Scopes;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import sg.bigo.live.cooperategame.Game9377EntranceCenter;
import sg.bigo.live.cooperategame.Game9377WebActivity;
import sg.bigo.live.cooperategame.customBridge.game9377.w;
import video.like.bw8;
import video.like.khg;
import video.like.pla;
import video.like.q4m;
import video.like.qa0;
import video.like.s7n;
import video.like.sp9;

/* loaded from: classes7.dex */
public final class GameJsCheckOpenId extends pla {
    private static long w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private static final String f7935x;

    @NotNull
    private final String y;

    @NotNull
    private final Context z;

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
        int i = Game9377EntranceCenter.y;
        f7935x = "https://9377api.like.video/oauth2/user-auth";
    }

    public GameJsCheckOpenId(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = context;
        this.y = "checkUserValid";
    }

    public static final void u(GameJsCheckOpenId gameJsCheckOpenId, int i) {
        Context context = gameJsCheckOpenId.z;
        Game9377WebActivity game9377WebActivity = context instanceof Game9377WebActivity ? (Game9377WebActivity) context : null;
        if (game9377WebActivity != null) {
            game9377WebActivity.Jj(i);
        }
    }

    public static final void v(GameJsCheckOpenId gameJsCheckOpenId, String str, String str2, bw8 bw8Var) {
        gameJsCheckOpenId.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("appid", 48);
        jSONObject.put(Scopes.OPEN_ID, str2);
        q4m.z zVar = q4m.Companion;
        khg.v.getClass();
        khg y = khg.z.y("application/json");
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        zVar.getClass();
        ((sp9) s7n.z(sp9.class)).g(f7935x, q4m.z.y(y, jSONObject2), r.d(new Pair("Content-Type", "application/json"), new Pair(SilentAuthInfo.KEY_TOKEN, str)), new sg.bigo.live.cooperategame.customBridge.game9377.z(bw8Var, gameJsCheckOpenId, str2));
    }

    @Override // video.like.ola
    public final void x(@NotNull JSONObject jsonParam, @NotNull final bw8 callBack) {
        Intrinsics.checkNotNullParameter(jsonParam, "jsonParam");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        final String optString = jsonParam.optString("openId", "");
        if (optString == null || optString.length() == 0) {
            qa0.y("error openId empty?", 201, callBack);
            return;
        }
        if (sg.bigo.live.storage.x.c()) {
            qa0.y("error for visitor", 201, callBack);
            return;
        }
        if (Math.abs(System.currentTimeMillis() - w) < 1000) {
            w.z zVar = w.y;
            long currentTimeMillis = System.currentTimeMillis() - w;
            zVar.getClass();
            w.z.z(2, currentTimeMillis);
        }
        w = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        pla.w(f7935x, new Function1<String, Unit>() { // from class: sg.bigo.live.cooperategame.customBridge.game9377.GameJsCheckOpenId$handleCall$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                if (str == null || str.length() == 0) {
                    qa0.y("fetch inner token empty", 203, bw8.this);
                    return;
                }
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.element) {
                    w.y.getClass();
                    w.z.z(2, 0L);
                    return;
                }
                booleanRef2.element = true;
                try {
                    GameJsCheckOpenId gameJsCheckOpenId = this;
                    String openId = optString;
                    Intrinsics.checkNotNullExpressionValue(openId, "$openId");
                    GameJsCheckOpenId.v(gameJsCheckOpenId, str, openId, bw8.this);
                } catch (Exception unused) {
                    qa0.y("fetch inner token empty", 203, bw8.this);
                    GameJsCheckOpenId.u(this, 2);
                }
            }
        });
    }

    @Override // video.like.pla, video.like.ola
    public final boolean y() {
        return true;
    }

    @Override // video.like.ola
    @NotNull
    public final String z() {
        return this.y;
    }
}

~~~

### sg/bigo/live/cooperategame/customBridge/game9377/GameJsGetAuthCode.java
~~~java
package sg.bigo.live.cooperategame.customBridge.game9377;

import android.content.Context;
import com.vk.silentauth.SilentAuthInfo;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.r;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import sg.bigo.live.cooperategame.Game9377EntranceCenter;
import sg.bigo.live.cooperategame.Game9377WebActivity;
import sg.bigo.live.cooperategame.customBridge.game9377.w;
import sg.bigo.sdk.socialapi.share.SharePlatformConfig;
import video.like.bw8;
import video.like.khg;
import video.like.pla;
import video.like.q4m;
import video.like.qa0;
import video.like.s7n;
import video.like.sp9;

@SourceDebugExtension({"SMAP\nGameJsGetAuthCode.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GameJsGetAuthCode.kt\nsg/bigo/live/cooperategame/customBridge/game9377/GameJsGetAuthCode\n+ 2 StringExt.kt\nsg/bigo/live/util/StringExtKt\n*L\n1#1,139:1\n25#2,4:140\n*S KotlinDebug\n*F\n+ 1 GameJsGetAuthCode.kt\nsg/bigo/live/cooperategame/customBridge/game9377/GameJsGetAuthCode\n*L\n102#1:140,4\n*E\n"})
/* loaded from: classes7.dex */
public final class GameJsGetAuthCode extends pla {
    private static long w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    private static final String f7936x;

    @NotNull
    private final String y;

    @NotNull
    private final Context z;

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
        int i = Game9377EntranceCenter.y;
        f7936x = "https://9377api.like.video/oauth2/code-by-authtoken";
    }

    public GameJsGetAuthCode(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = context;
        this.y = "getAuthCode";
    }

    public static final void u(GameJsGetAuthCode gameJsGetAuthCode, int i) {
        Context context = gameJsGetAuthCode.z;
        Game9377WebActivity game9377WebActivity = context instanceof Game9377WebActivity ? (Game9377WebActivity) context : null;
        if (game9377WebActivity != null) {
            game9377WebActivity.Ij(i);
        }
    }

    public static final void v(GameJsGetAuthCode gameJsGetAuthCode, String str, String str2, String str3, String str4, String str5, bw8 bw8Var) {
        gameJsGetAuthCode.getClass();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("response_type", str2);
        jSONObject.put("client_id", str3);
        jSONObject.put(SharePlatformConfig.SCOPE, str4);
        jSONObject.put("redirect_uri", str5);
        jSONObject.put("uid", sg.bigo.live.storage.x.z().stringValue());
        jSONObject.put("appid", 48);
        jSONObject.put("country", "");
        q4m.z zVar = q4m.Companion;
        khg.v.getClass();
        khg y = khg.z.y("application/json");
        String jSONObject2 = jSONObject.toString();
        Intrinsics.checkNotNullExpressionValue(jSONObject2, "toString(...)");
        zVar.getClass();
        ((sp9) s7n.z(sp9.class)).g(f7936x, q4m.z.y(y, jSONObject2), r.d(new Pair("Content-Type", "application/json"), new Pair(SilentAuthInfo.KEY_TOKEN, str)), new y(bw8Var, gameJsGetAuthCode));
    }

    @Override // video.like.ola
    public final void x(@NotNull JSONObject jsonParam, @NotNull final bw8 callBack) {
        Intrinsics.checkNotNullParameter(jsonParam, "jsonParam");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (sg.bigo.live.storage.x.c()) {
            qa0.y("error for visitor", 201, callBack);
            return;
        }
        final String optString = jsonParam.optString("responseType", "");
        final String optString2 = jsonParam.optString("clientId", "");
        final String optString3 = jsonParam.optString(SharePlatformConfig.SCOPE, "");
        final String optString4 = jsonParam.optString("redirectUri", "");
        if (optString == null || optString.length() == 0 || optString2 == null || optString2.length() == 0 || optString3 == null || optString3.length() == 0 || optString4 == null || optString4.length() == 0) {
            qa0.y("param error", 201, callBack);
            return;
        }
        if (Math.abs(System.currentTimeMillis() - w) < 1000) {
            w.z zVar = w.y;
            long currentTimeMillis = System.currentTimeMillis() - w;
            zVar.getClass();
            w.z.z(1, currentTimeMillis);
        }
        w = System.currentTimeMillis();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        pla.w(f7936x, new Function1<String, Unit>() { // from class: sg.bigo.live.cooperategame.customBridge.game9377.GameJsGetAuthCode$handleCall$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(String str) {
                invoke2(str);
                return Unit.z;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@Nullable String str) {
                if (str == null || str.length() == 0) {
                    qa0.y("fetch inner token empty", 203, bw8.this);
                    return;
                }
                Ref.BooleanRef booleanRef2 = booleanRef;
                if (booleanRef2.element) {
                    w.y.getClass();
                    w.z.z(1, 0L);
                    return;
                }
                booleanRef2.element = true;
                try {
                    GameJsGetAuthCode gameJsGetAuthCode = this;
                    String type = optString;
                    Intrinsics.checkNotNullExpressionValue(type, "$type");
                    String clientId = optString2;
                    Intrinsics.checkNotNullExpressionValue(clientId, "$clientId");
                    String scope = optString3;
                    Intrinsics.checkNotNullExpressionValue(scope, "$scope");
                    String uri = optString4;
                    Intrinsics.checkNotNullExpressionValue(uri, "$uri");
                    GameJsGetAuthCode.v(gameJsGetAuthCode, str, type, clientId, scope, uri, bw8.this);
                } catch (Exception unused) {
                    qa0.y("fetch inner network error", 203, bw8.this);
                    GameJsGetAuthCode.u(this, 2);
                }
            }
        });
    }

    @Override // video.like.pla, video.like.ola
    public final boolean y() {
        return true;
    }

    @Override // video.like.ola
    @NotNull
    public final String z() {
        return this.y;
    }
}

~~~

### sg/bigo/live/filetransfer/ext/muti/task/HttpLruTask.java
~~~java
package sg.bigo.live.filetransfer.ext.muti.task;

import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import com.facebook.appevents.t;
import com.yysdk.mobile.venus.VenusCommonDefined;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.util.HashMap;
import sg.bigo.live.filetransfer.ext.muti.utils.DownloadSwitcher;
import sg.bigo.live.imchat.datatypes.BGProfileMessage;
import video.like.a5m;
import video.like.ae1;
import video.like.b7i;
import video.like.di1;
import video.like.ge2;
import video.like.gn0;
import video.like.hrp;
import video.like.ibs;
import video.like.j0b;
import video.like.j21;
import video.like.j90;
import video.like.k4m;
import video.like.klh;
import video.like.l4m;
import video.like.lt4;
import video.like.m8m;
import video.like.q9q;
import video.like.qjl;
import video.like.r23;
import video.like.s7n;
import video.like.sp9;
import video.like.sph;
import video.like.t23;
import video.like.ue2;
import video.like.ur4;
import video.like.y56;
import video.like.y5a;
import video.like.yco;
import video.like.yh4;

/* loaded from: classes7.dex */
public final class HttpLruTask extends di1 {
    private String b;
    protected y5a.z c;
    private qjl d;
    private boolean f;
    private boolean g;
    private long h;
    private long i;
    private klh j;
    private boolean k;
    protected int l;

    /* renamed from: m, reason: collision with root package name */
    private boolean f8062m;
    private HashMap u;
    private ae1 v;
    private String w;

    /* renamed from: x, reason: collision with root package name */
    private File f8063x;
    private File y;
    private int z;

    public static class NetworkException extends IOException {
        public NetworkException() {
        }

        public NetworkException(String str) {
            super(str);
        }

        public NetworkException(String str, Throwable th) {
            super(str, th);
        }

        public NetworkException(Throwable th) {
            super(th == null ? null : th.toString(), th);
        }
    }

    public static class StorageException extends IOException {
        public StorageException() {
        }

        public StorageException(String str) {
            super(str);
        }

        public StorageException(String str, Throwable th) {
            super(str, th);
        }

        public StorageException(Throwable th) {
            super(th == null ? null : th.toString(), th);
        }
    }

    final class z implements ue2 {
        z() {
        }

        @Override // video.like.ue2
        public final void onFailure(ge2 ge2Var, IOException iOException) {
            HttpLruTask httpLruTask = HttpLruTask.this;
            httpLruTask.a(0, 0);
            httpLruTask.g = false;
        }

        @Override // video.like.ue2
        public final void onResponse(ge2 ge2Var, m8m m8mVar) throws IOException {
            HttpLruTask httpLruTask = HttpLruTask.this;
            httpLruTask.a(httpLruTask.u(m8mVar), m8mVar.o());
            httpLruTask.g = false;
        }
    }

    public HttpLruTask(String str, String str2, int i, ae1 ae1Var) {
        HashMap hashMap = new HashMap();
        this.u = hashMap;
        this.f = false;
        this.k = true;
        this.f8062m = false;
        this.b = str;
        this.z = i;
        int i2 = gn0.u;
        File file = new File(str2);
        this.y = file;
        File parentFile = file.getParentFile();
        this.f8063x = parentFile;
        String name = file.getName();
        if (!parentFile.exists()) {
            parentFile.mkdirs();
        }
        this.w = j90.z(name, "_temp");
        this.v = ae1Var;
        if (i == 3) {
            hashMap.put("music_id", name);
        } else {
            hashMap.put("file_name", name);
        }
        if (i == 3) {
            this.l = 1;
        } else if (i == 16) {
            this.l = 2;
        } else if (i == 18) {
            this.l = 3;
        }
        if (i == 16 || i == 19 || i == 26) {
            return;
        }
        k4m.z(str, BGProfileMessage.JSON_KEY_TYPE + i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i, int i2) {
        String str;
        if (!this.f) {
            HashMap hashMap = this.u;
            lt4.y(hashMap, "result", i, i == 2 ? "1" : "0", "err_code");
            hashMap.put("error_info", v(i));
            hashMap.put("http_code", String.valueOf(i2));
            hashMap.put("time", String.valueOf(SystemClock.elapsedRealtime() - this.h));
            if (i == 1) {
                hashMap.put("errortype", String.valueOf(1));
            } else {
                hashMap.put("errortype", String.valueOf(0));
            }
            if (!this.f8062m) {
                this.f8062m = true;
                y5a.z zVar = this.c;
                if (zVar != null && (str = zVar.z) != null) {
                    hashMap.put("host_ip", str);
                }
                int i3 = this.l;
                if (i3 == 1) {
                    t.z("0301003", hashMap);
                } else if (i3 == 3) {
                    t.z("0301021", hashMap);
                }
            }
        }
        ae1 ae1Var = this.v;
        File file = this.y;
        if (i == 2) {
            hrp.u("HttpLruTask", "success");
            ae1Var.onSuccess(file);
            return;
        }
        StringBuilder z2 = t23.z(i2, "failed res:", " ");
        z2.append(v(i));
        hrp.u("HttpLruTask", z2.toString());
        hrp.d("HttpLruTask", "download, onFailure " + i);
        if (this.f) {
            i = 3;
        }
        int y = DownloadSwitcher.y(1, this.z, this.b, true);
        if (y56.z(i2)) {
            this.k = false;
        }
        if (this.k && !this.f) {
            int i4 = gn0.u;
            if (sph.a() && y != -1) {
                if (y == 2) {
                    hrp.u("HttpLruTask", "use nerv retry ");
                    klh klhVar = new klh(this.b, file.getAbsolutePath(), this.z, true, this.v);
                    klhVar.p();
                    this.j = klhVar;
                    klhVar.run();
                    return;
                }
                j21.z(y, "don.t have usable channel, must be error!!! channel=", "HttpLruTask");
            }
        }
        ae1Var.onFailed(i);
    }

    private int c(m8m m8mVar) throws IOException {
        FileOutputStream fileOutputStream;
        InputStream byteStream;
        InputStream inputStream;
        InputStream inputStream2;
        InputStream inputStream3;
        long contentLength;
        File file;
        FileOutputStream fileOutputStream2;
        InputStream inputStream4 = null;
        try {
            try {
                byteStream = m8mVar.x().byteStream();
                try {
                    contentLength = m8mVar.x().contentLength() + this.i;
                    File file2 = this.f8063x;
                    if (file2 != null && !file2.exists()) {
                        file2.mkdirs();
                    }
                    file = new File(file2, this.w);
                    fileOutputStream2 = new FileOutputStream(file, this.i > 0);
                } catch (FileNotFoundException e) {
                    e = e;
                    inputStream3 = byteStream;
                } catch (IOException e2) {
                    e = e2;
                    inputStream2 = byteStream;
                } catch (Throwable th) {
                    th = th;
                    inputStream = byteStream;
                    fileOutputStream = null;
                }
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                long j = this.i;
                byte[] bArr = new byte[VenusCommonDefined.ST_MOBILE_HAND_PISTOL];
                do {
                    int read = byteStream.read(bArr);
                    if (read == -1) {
                        fileOutputStream2.flush();
                        fileOutputStream2.close();
                        if (sg.bigo.common.z.h(file, this.y)) {
                            j0b.z(byteStream);
                            j0b.z(fileOutputStream2);
                            return 2;
                        }
                        j0b.z(byteStream);
                        j0b.z(fileOutputStream2);
                        return 4;
                    }
                    fileOutputStream2.write(bArr, 0, read);
                    j += read;
                    this.v.onProcess((int) ((100 * j) / contentLength));
                } while (!this.f);
                j0b.z(byteStream);
                j0b.z(fileOutputStream2);
                return 3;
            } catch (FileNotFoundException e3) {
                inputStream3 = byteStream;
                e = e3;
                throw e;
            } catch (IOException e4) {
                inputStream2 = byteStream;
                e = e4;
                throw e;
            } catch (Throwable th3) {
                inputStream = byteStream;
                fileOutputStream = fileOutputStream2;
                th = th3;
                inputStream4 = inputStream;
                j0b.z(inputStream4);
                j0b.z(fileOutputStream);
                throw th;
            }
        } catch (FileNotFoundException e5) {
            throw e5;
        } catch (IOException e6) {
            throw e6;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int u(m8m m8mVar) {
        String str = this.b;
        try {
            int o = m8mVar.o();
            HashMap hashMap = this.u;
            hashMap.put("res_code", String.valueOf(o));
            if (m8mVar.l0()) {
                this.v.onNotifyFileSize(m8mVar.x().contentLength());
                if (yco.v(m8mVar.x().contentLength())) {
                    return c(m8mVar);
                }
                int z2 = (int) (yco.z() / PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
                hrp.u("HttpLruTask", " remain space: " + z2);
                hashMap.put("storage", String.valueOf(z2));
                return 1;
            }
            String m0 = m8mVar.m0();
            if (m0 != null && (m0.toLowerCase().contains("range not satisfiable") || o == 416)) {
                if (sg.bigo.common.z.h(new File(this.f8063x, this.w), this.y)) {
                    return 2;
                }
                hrp.u("HttpLruTask", "rename error");
                return 4;
            }
            hrp.u("HttpLruTask", "url: " + str + " err code: " + m8mVar.o());
            return 0;
        } catch (InterruptedIOException e) {
            this.f = true;
            StringBuilder z3 = ur4.z(str, " down err ");
            z3.append(e.toString());
            hrp.u("HttpLruTask", z3.toString());
            return 3;
        } catch (IOException e2) {
            StringBuilder z4 = ur4.z(str, " down err ");
            z4.append(e2.toString());
            hrp.u("HttpLruTask", z4.toString());
            return 4;
        }
    }

    private static String v(int i) {
        return i != 0 ? i != 1 ? i != 3 ? i != 4 ? yh4.x(i, "errCode ") : "io error" : "cancel" : "Insufficient storage space" : "network error";
    }

    private qjl w() {
        a5m a5mVar = new a5m();
        File file = new File(this.f8063x, this.w);
        long length = !file.exists() ? 0L : file.length();
        this.i = length;
        if (length > 0) {
            a5mVar.z("RANGE", r23.z(new StringBuilder("bytes="), this.i, "-"));
        }
        this.c = new y5a.z();
        l4m.z e = a5mVar.e(this.b);
        e.d(Object.class, this.c);
        return ((sp9) s7n.z(sp9.class)).d().z(e.y());
    }

    public final void b() {
        this.k = false;
    }

    @Override // video.like.ecb
    public final boolean isRunning() {
        return !this.f && this.g;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ibs.z();
        q9q.z(new StringBuilder("run download: "), this.b, "HttpLruTask");
        this.g = true;
        this.h = SystemClock.elapsedRealtime();
        this.v.onStart(false);
        qjl w = w();
        synchronized (this) {
            this.d = w;
        }
        int i = 2;
        try {
            m8m execute = w.execute();
            i = u(execute);
            a(i, execute.o());
        } catch (IOException unused) {
            a(0, 0);
        } catch (Throwable th) {
            a(i, 0);
            this.g = false;
            throw th;
        }
        this.g = false;
    }

    @Override // video.like.ecb
    public final void start() {
        q9q.z(new StringBuilder("start download: "), this.b, "HttpLruTask");
        this.g = true;
        this.v.onStart(false);
        this.h = SystemClock.elapsedRealtime();
        qjl w = w();
        synchronized (this) {
            this.d = w;
        }
        w.h(new z());
    }

    @Override // video.like.ecb
    public final void stop() {
        synchronized (this) {
            try {
                this.f = true;
                ae1 ae1Var = this.v;
                if (ae1Var instanceof b7i) {
                    ((b7i) ae1Var).z();
                }
                qjl qjlVar = this.d;
                if (qjlVar != null && !qjlVar.isCanceled()) {
                    this.d.cancel();
                }
                klh klhVar = this.j;
                if (klhVar != null) {
                    klhVar.stop();
                    this.j = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}

~~~

### sg/bigo/live/fresco/c.java
~~~java
package sg.bigo.live.fresco;

import android.content.Context;
import android.os.SystemClock;
import java.io.IOException;
import java.io.InputStream;
import java.net.URI;
import java.util.HashMap;
import java.util.Map;
import m.x.common.utils.Utils;
import sg.bigo.live.filetransfer.ext.muti.utils.DownloadSwitcher;
import sg.bigo.titan.nerv.NervImpl;
import video.like.dlh;
import video.like.dt7;
import video.like.gn0;
import video.like.hrp;
import video.like.ko3;
import video.like.mgn;
import video.like.mnh;
import video.like.n8o;
import video.like.nlh;
import video.like.p5a;
import video.like.plh;
import video.like.s7n;
import video.like.sf1;
import video.like.sp9;
import video.like.sq7;
import video.like.u7e;
import video.like.xuk;
import video.like.yi1;

/* loaded from: classes7.dex */
public final class c extends yi1<sg.bigo.live.fresco.z> {
    private b y;
    private sg.bigo.live.fresco.y z;

    private static class x implements mnh.z {
        private long y = 0;
        private final mnh.z z;

        x(mnh.z zVar) {
            this.z = zVar;
        }

        @Override // video.like.mnh.z
        public final void onFailure(Throwable th) {
            mnh.z zVar = this.z;
            if (zVar != null) {
                n8o.y(289);
                zVar.onFailure(th);
            }
        }

        final void x() {
            this.y = SystemClock.elapsedRealtime();
        }

        @Override // video.like.mnh.z
        public final void y(InputStream inputStream, int i) throws IOException {
            mnh.z zVar = this.z;
            if (zVar != null) {
                long elapsedRealtime = SystemClock.elapsedRealtime() - this.y;
                if (elapsedRealtime >= 0 && elapsedRealtime < 2147483647L) {
                    n8o.x(289, (int) elapsedRealtime);
                }
                zVar.y(inputStream, i);
            }
        }

        @Override // video.like.mnh.z
        public final void z() {
            mnh.z zVar = this.z;
            if (zVar != null) {
                zVar.z();
            }
        }
    }

    final class y extends d {
        y(mnh.z zVar) {
            super(zVar);
        }

        @Override // sg.bigo.live.fresco.d
        final void w(sg.bigo.live.fresco.z zVar, mnh.z zVar2) {
            if (zVar2 instanceof d) {
                throw new IllegalStateException("fetchByNerv onSwitch should not handle a SwitchCallback " + zVar.b());
            }
            hrp.u("NetworkFetcherProxy", "onSwitch to http " + zVar.b());
            c.this.b(zVar, zVar2, false, true);
        }
    }

    final class z extends d {
        z(mnh.z zVar) {
            super(zVar);
        }

        @Override // sg.bigo.live.fresco.d
        final void w(sg.bigo.live.fresco.z zVar, mnh.z zVar2) {
            if (zVar2 instanceof d) {
                throw new IllegalStateException("fetchByOkHttp onSwitch should not handle a SwitchCallback " + zVar.b());
            }
            hrp.u("NetworkFetcherProxy", "onSwitch to filesdk " + zVar.b() + " disableTransfer true");
            c.this.a(zVar, zVar2, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(sg.bigo.live.fresco.z zVar, mnh.z zVar2, boolean z2) {
        if (this.y == null) {
            this.y = new b();
        }
        zVar.d = (byte) 3;
        zVar.e = z2;
        if (z2) {
            this.y.w(zVar, zVar2);
        } else {
            this.y.w(zVar, new y(zVar2));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(sg.bigo.live.fresco.z zVar, mnh.z zVar2, boolean z2, boolean z3) {
        if (this.z == null) {
            this.z = new sg.bigo.live.fresco.y(((sp9) s7n.z(sp9.class)).d());
        }
        zVar.d = (byte) 1;
        zVar.e = z3;
        if (z3 || !z2) {
            this.z.w(zVar, zVar2);
        } else {
            this.z.w(zVar, new z(zVar2));
        }
    }

    @Override // video.like.mnh
    public final void w(sq7 sq7Var, mnh.z zVar) {
        sg.bigo.live.fresco.z zVar2 = (sg.bigo.live.fresco.z) sq7Var;
        Context w = gn0.w();
        x xVar = new x(zVar);
        xVar.x();
        int intValue = ((Integer) mgn.z("v_app_status", "key_img_down_type", 0, 0)).intValue();
        if (intValue == 0 && "TM".equalsIgnoreCase(Utils.g(w))) {
            intValue = 2;
        }
        boolean w2 = dt7.y().w(zVar2.b().toString());
        if (!w2) {
            try {
                hrp.u("NetworkFetcherProxy", "no in white list, host=" + new URI(zVar2.b().toString()).getHost());
            } catch (Exception unused) {
            }
        }
        ((NervImpl) sg.bigo.titan.w.e().h()).getClass();
        boolean z2 = true;
        boolean z3 = w2 && dlh.w0().s();
        if (z3 && intValue == 2) {
            a(zVar2, xVar, false);
            return;
        }
        if (!z3 || (intValue != 1 && intValue != 0 && intValue != 3)) {
            z2 = false;
        }
        int z4 = DownloadSwitcher.z();
        if ((z4 == 3 || z4 == 4) && z3) {
            a(zVar2, xVar, false);
        } else {
            b(zVar2, xVar, z2, false);
        }
    }

    @Override // video.like.mnh
    public final sq7 x(ko3 ko3Var, xuk xukVar) {
        return new sg.bigo.live.fresco.z(ko3Var, xukVar);
    }

    @Override // video.like.yi1, video.like.mnh
    public final void y(sq7 sq7Var) {
        ((sg.bigo.live.fresco.z) sq7Var).b = SystemClock.elapsedRealtime();
    }

    @Override // video.like.yi1, video.like.mnh
    public final Map z(sq7 sq7Var, int i) {
        HashMap w;
        plh plhVar;
        sg.bigo.live.fresco.z zVar = (sg.bigo.live.fresco.z) sq7Var;
        HashMap hashMap = new HashMap(4);
        hashMap.put("queue_time", Long.toString(zVar.a - zVar.u));
        hashMap.put("fetch_time", Long.toString(zVar.b - zVar.a));
        hashMap.put("total_time", Long.toString(zVar.b - zVar.u));
        hashMap.put("image_size", Integer.toString(i));
        hashMap.put("down_type", Integer.toString(zVar.d));
        byte b = zVar.c;
        if (b > 0) {
            hashMap.put("pre_down_type", Byte.toString(b));
        }
        sf1 sf1Var = zVar.g;
        if (sf1Var == null) {
            w = new HashMap();
        } else {
            sf1Var.y(zVar.e);
            zVar.g.z(i);
            sf1 sf1Var2 = zVar.g;
            if (!(sf1Var2 instanceof p5a) && (sf1Var2 instanceof nlh) && (plhVar = zVar.f) != null) {
                HashMap<Integer, Str