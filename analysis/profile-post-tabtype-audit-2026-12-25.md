# Original Likee profile-post tab type audit

Reference APK: Likee 5.52.1; SHA-256 verified.

Goal: determine the exact tabType used for the public profile posts list, not the liked-videos list.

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
            Iterator it = arrayList2.iterat
~~~

## sg/bigo/live/community/mediashare/personalpage/UserVideosListFragment.java
~~~java
package sg.bigo.live.community.mediashare.personalpage;

import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.app.Activity;
import android.content.Intent;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Property;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.yy.iheima.CompatBaseFragment;
import com.yy.iheima.startup.MainActivity;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import m.x.common.pdata.VideoPost;
import org.jetbrains.annotations.NotNull;
import s.b.p.a.statistic.ProfileDataConstructStatistic;
import sg.bigo.core.eventbus.LocalBus;
import sg.bigo.core.eventbus.v;
import sg.bigo.core.eventbus.y;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.aidl.RoomStruct;
import sg.bigo.live.bigostat.info.shortvideo.BigoVideoDetail;
import sg.bigo.live.bigostat.info.shortvideo.topic.BigoVideoTopicAction;
import sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource;
import sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment;
import sg.bigo.live.community.mediashare.personalpage.UserVideosPagerAdapter;
import sg.bigo.live.community.mediashare.personalpage.d;
import sg.bigo.live.community.mediashare.personalpage.list.UserVideosListAdapterV2;
import sg.bigo.live.community.mediashare.personalpage.list.y;
import sg.bigo.live.community.mediashare.puller.j;
import sg.bigo.live.community.mediashare.puller.s0;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.dynamicfeature.effectone.EffectOneAABDownloadManagerKt;
import sg.bigo.live.listreveal.RevealLivePage;
import sg.bigo.live.listreveal.RevealLiveScheduler;
import sg.bigo.live.main.vm.a;
import sg.bigo.live.manager.video.frescocontrol.WebpCoverRecyclerView;
import sg.bigo.live.produce.publish.i0;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.user.UserProfileActivity;
import sg.bigo.live.utils.LoginStateObserver;
import sg.bigo.live.widget.WrappedGridLayoutManager;
import video.like.C2433R;
import video.like.bb6;
import video.like.bkr;
import video.like.boh;
import video.like.c8m;
import video.like.cw3;
import video.like.cwj;
import video.like.den;
import video.like.dxm;
import video.like.eei;
import video.like.fwj;
import video.like.g6r;
import video.like.gle;
import video.like.gn0;
import video.like.hnr;
import video.like.hrp;
import video.like.ilo;
import video.like.j76;
import video.like.jpl;
import video.like.k70;
import video.like.kd9;
import video.like.l6k;
import video.like.m7r;
import video.like.n4b;
import video.like.n7k;
import video.like.nsg;
import video.like.o4e;
import video.like.o7r;
import video.like.od9;
import video.like.of;
import video.like.oj1;
import video.like.p0g;
import video.like.pkp;
import video.like.qkq;
import video.like.r14;
import video.like.u4b;
import video.like.ueb;
import video.like.ul2;
import video.like.uzd;
import video.like.ve;
import video.like.veb;
import video.like.wzd;
import video.like.y0d;

/* loaded from: classes7.dex */
public abstract class UserVideosListFragment extends CompatBaseFragment<oj1> implements View.OnClickListener, VideoDetailDataSource.y, y.z, SwipeRefreshLayout.a, s0.b, LoginStateObserver.z {
    protected static final String ARGS_KEY_TAB_TYPE = "args_key_tab_type";
    protected static final String ARGS_KEY_UID = "args_key_uid";
    protected static final String ARGS_KEY_VIDEO_CHOOSE = "args_key_video_choose";
    protected static final String CAN_SHOW_PROMOTE_TIP = "can_show_promote_tip";
    protected static final String KEY_IS_IN_PROFILE_TAB = "key_is_in_profile_tab";
    protected static final String SHOW_RECOMMEND = "show_recommend";
    protected static final String SHOW_SUPERFOLLOW_ENTRANCE = "show_superfollow_entrance";
    private static final int SPACE_IN_PROFILE = 8;
    private static final int SPACE_NOT_PROFILE = 1;
    public static final String STATISTIC = "statistic";
    protected static final String USE_PROMOTE_TIP_INSTEAD = "use_promote_tip_instead";
    protected static final String VERSION = "version";
    protected ul2 caseHelper;
    protected ConstraintLayout mContainer;
    private GridLayoutManager mLayoutManager;
    protected ueb mListAdapter;
    protected boolean mNewVersion;
    private cwj mPageScrollStatHelper;
    private fwj mPageStayStatHelper;
    protected n4b mProfileHandle;
    protected WebpCoverRecyclerView mRecyclerView;
    private SwipeRefreshLayout mRefreshLayout;
    protected boolean mResultReturn;
    private RevealLiveScheduler mRevealLiveScheduler;
    protected ProfileDataConstructStatistic mStatistic;
    private sg.bigo.core.eventbus.v mStickyEventManager;
    int mTabType;
    protected boolean mUsePromoteTipInstead;
    protected VideoDetailDataSource mUserVideoDataSource;
    private qkq mVideoChooseViewModel;
    protected j<VideoPost> mVideoPuller;
    private hnr<VideoPost> mVisibleListItemFinder;
    String searchId;
    private final String TAG = getClass().getSimpleName();
    protected boolean mCanShowPromoteTip = true;
    protected boolean isInProfileTab = false;
    private boolean hasJustWatchPostAnimated = false;
    protected Uid mUid = Uid.invalidUid();
    protected boolean isAllLoaded = false;
    protected boolean allowPullUp = false;
    private boolean isShown = false;
    private boolean firstResume = true;
    private final b mPullerChangedListener = new b();
    private boolean isVideoChoose = false;
    private LoginStateObserver mLoginObserver = null;
    private boolean refreshWhenResume = false;
    private final Runnable mMarkPageStayTask = new a();
    private boolean mFirstLoad = true;

    final class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserVideosListFragment userVideosListFragment = UserVideosListFragment.this;
            ueb uebVar = userVideosListFragment.mListAdapter;
            if (uebVar == null || veb.z(uebVar).getItemCount() <= 0) {
                return;
            }
            userVideosListFragment.mPageStayStatHelper.z();
        }
    }

    private class b extends s0.a<VideoPost> {
        b() {
        }

        @Override // sg.bigo.live.community.mediashare.puller.s0.a, sg.bigo.live.community.mediashare.puller.s0.u
        public final void onVideoItemLoad(boolean z, List<VideoPost> list, boolean z2, boolean z3) {
            super.onVideoItemLoad(z, list, z2, z3);
            UserVideosListFragment userVideosListFragment = UserVideosListFragment.this;
            if (userVideosListFragment.mVisibleListItemFinder != null) {
                userVideosListFragment.mVisibleListItemFinder.y();
            }
        }

        @Override // sg.bigo.live.community.mediashare.puller.s0.a
        public final void z(int i, boolean z) {
            UserVideosListFragment.this.onVideoItemsChangedCallBack(z, i);
        }
    }

    final class u implements hnr.y<VideoPost> {
        final /* synthetic */ RecyclerView.Adapter z;

        u(RecyclerView.Adapter adapter) {
            this.z = adapter;
        }

        @Override // video.like.hnr.y
        public final VideoPost getItem(int i) {
            Object mo652getItem = UserVideosListFragment.this.mListAdapter.mo652getItem(i);
            if (mo652getItem instanceof y.d) {
                return ((y.d) mo652getItem).y();
            }
            if (mo652getItem instanceof VideoPost) {
                return (VideoPost) mo652getItem;
            }
            return null;
        }

        @Override // video.like.hnr.y
        public final int getSize() {
            return this.z.getItemCount();
        }
    }

    final class v extends RecyclerView.m {
        v() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void u(@NotNull RecyclerView recyclerView, int i, int i2) {
            UserVideosListFragment userVideosListFragment = UserVideosListFragment.this;
            int i3 = userVideosListFragment.mTabType;
            if (i3 == 0) {
                l6k.h();
                if (userVideosListFragment.allowPullUp && i2 <= 0 && userVideosListFragment.isTopShow()) {
                    userVideosListFragment.onPullUpLoadMore();
                }
                userVideosListFragment.doJustWatchAnimationAndBroadcastIfNeed();
            } else if (i3 == 1) {
                l6k.b();
            }
            bb6.y(i2);
            userVideosListFragment.mPageScrollStatHelper.w();
            if (!userVideosListFragment.isAllLoaded && i2 >= 0 && userVideosListFragment.isBottomShow() && userVideosListFragment.mVideoPuller.u()) {
                userVideosListFragment.onLoadMore();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void v(@NotNull RecyclerView recyclerView, int i) {
            UserVideosListFragment userVideosListFragment = UserVideosListFragment.this;
            userVideosListFragment.mVisibleListItemFinder.y();
            if (i == 0) {
                userVideosListFragment.mListAdapter.V(false);
                int i2 = userVideosListFragment.mTabType;
                if (i2 == 0) {
                    l6k.g();
                } else if (i2 == 1) {
                    l6k.a();
                }
            } else {
                userVideosListFragment.mListAdapter.V(true);
            }
            if (i != 0) {
                userVideosListFragment.mPageStayStatHelper.y();
                if (i == 1) {
                    userVideosListFragment.mPageScrollStatHelper.u();
                    return;
                }
                return;
            }
            userVideosListFragment.mPageStayStatHelper.z();
            userVideosListFragment.mPageScrollStatHelper.a();
            if (userVideosListFragment.mTabType == 0) {
                l6k.g();
            } else {
                l6k.a();
            }
        }
    }

    final class w implements WebpCoverRecyclerView.z {
        w() {
        }

        @Override // sg.bigo.live.manager.video.frescocontrol.WebpCoverRecyclerView.z
        public final void y() {
            if (UserVideosListFragment.this.mTabType == 0) {
                l6k.f();
            } else {
                l6k.u();
            }
        }
    }

    final class x extends GridLayoutManager.y {
        x() {
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.y
        public final int getSpanSize(int i) {
            ueb uebVar = UserVideosListFragment.this.mListAdapter;
            if (uebVar instanceof d) {
                switch (((d) uebVar).getItemViewType(i)) {
                    case 7:
                    case 8:
                    case 9:
                    case 10:
                    case 11:
                        return 3;
                    default:
                        return 1;
                }
            }
            if (uebVar instanceof UserVideosListAdapterV2) {
                Object m584getItem = ((UserVideosListAdapterV2) uebVar).m584getItem(i);
                if ((m584getItem instanceof y.C0867y) || (m584getItem instanceof y.c) || (m584getItem instanceof y.u) || (m584getItem instanceof y.z) || (m584getItem instanceof y.w) || (m584getItem instanceof y.a)) {
                    return 3;
                }
            }
            return 1;
        }
    }

    final class y implements Function0<Unit> {
        final /* synthetic */ UserVideosListAdapterV2 z;

        y(UserVideosListAdapterV2 userVideosListAdapterV2) {
            this.z = userVideosListAdapterV2;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.z.z0(UserVideosListFragment.this.mVideoChooseViewModel);
            return null;
        }
    }

    final class z extends RecyclerView.c {
        z() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.c
        public final void onItemRangeRemoved(int i, int i2) {
            super.onItemRangeRemoved(i, i2);
            UserVideosListFragment.this.updateEmptyViewState();
        }
    }

    private RecyclerView.Adapter asRecyclerAdapter() {
        return (RecyclerView.Adapter) this.mListAdapter;
    }

    public static Bundle buildArguments(Uid uid, int i, String str, @Nullable ProfileDataConstructStatistic profileDataConstructStatistic, boolean z2, boolean z3) {
        Bundle bundle = new Bundle(3);
        bundle.putParcelable(ARGS_KEY_UID, uid);
        bundle.putInt(ARGS_KEY_TAB_TYPE, i);
        if (profileDataConstructStatistic != null) {
            bundle.putParcelable(STATISTIC, profileDataConstructStatistic.clone());
        }
        bundle.putString(BigoVideoTopicAction.KEY_SEARCH_ID, str);
        bundle.putBoolean(SHOW_SUPERFOLLOW_ENTRANCE, z2);
        bundle.putBoolean("key_is_in_profile_tab", z3);
        return bundle;
    }

    public static Bundle buildArgumentsV2(Uid uid, int i, String str, boolean z2, boolean z3, ProfileDataConstructStatistic profileDataConstructStatistic, boolean z4, boolean z5, boolean z6) {
        Bundle bundle = new Bundle(3);
        bundle.putParcelable(ARGS_KEY_UID, uid);
        bundle.putInt(ARGS_KEY_TAB_TYPE, i);
        bundle.putBoolean("version", true);
        if (profileDataConstructStatistic != null) {
            bundle.putParcelable(STATISTIC, profileDataConstructStatistic.clone());
        }
        bundle.putBoolean(USE_PROMOTE_TIP_INSTEAD, z2);
        bundle.putBoolean(SHOW_RECOMMEND, z3);
        bundle.putString(BigoVideoTopicAction.KEY_SEARCH_ID, str);
        bundle.putBoolean(CAN_SHOW_PROMOTE_TIP, z4);
        bundle.putBoolean(SHOW_SUPERFOLLOW_ENTRANCE, z5);
        bundle.putBoolean("key_is_in_profile_tab", z6);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doJustWatchAnimationAndBroadcastIfNeed() {
        if (this.hasJustWatchPostAnimated || (getActivity() instanceof MainActivity)) {
            return;
        }
        judgeJustWatchAnimationAndBroadcast();
    }

    private int getEmptyMarginTop() {
        return getActivity() instanceof UserVideosActivity ? eei.c(gn0.w()) / 7 : eei.v(40);
    }

    private long getJustWatchedPostId() {
        Intent intent;
        Serializable serializableExtra;
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (serializableExtra = intent.getSerializableExtra("from_video_detail")) == null) {
            return 0L;
        }
        return ((BigoVideoDetail) serializableExtra).post_id;
    }

    private void initDataSource() {
        if (this.mUserVideoDataSource == null) {
            this.mUserVideoDataSource = VideoDetailDataSource.o(VideoDetailDataSource.P(), 23);
            j<VideoPost> initPuller = initPuller();
            this.mVideoPuller = initPuller;
            initPuller.x(this.mPullerChangedListener);
        }
        this.mUserVideoDataSource.c(this);
    }

    private ueb initListAdapterV2(FragmentActivity fragmentActivity, int i, int i2, long j) {
        u4b v2 = dxm.v();
        byte b2 = ((fragmentActivity instanceof UserProfileActivity) || (fragmentActivity instanceof MainActivity)) ? (byte) 2 : (byte) 1;
        short s2 = (short) ((i - (i2 * 4)) * 0.44444445f);
        final UserVideosListAdapterV2 userVideosListAdapterV2 = new UserVideosListAdapterV2(fragmentActivity, this.mTabType, this.mUid, this.mRevealLiveScheduler, this.mRecyclerView);
        if (v2 != null) {
            userVideosListAdapterV2.c0(y.a.class, v2.u());
            userVideosListAdapterV2.c0(y.z.class, v2.b());
        }
        userVideosListAdapterV2.c0(y.C0867y.class, new r14(new Function0() { // from class: video.like.olq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$initListAdapterV2$1;
                lambda$initListAdapterV2$1 = UserVideosListFragment.this.lambda$initListAdapterV2$1(userVideosListAdapterV2);
                return lambda$initListAdapterV2$1;
            }
        }));
        userVideosListAdapterV2.c0(y.c.class, new ilo(new Function0() { // from class: video.like.plq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$initListAdapterV2$2;
                lambda$initListAdapterV2$2 = UserVideosListFragment.this.lambda$initListAdapterV2$2(userVideosListAdapterV2);
                return lambda$initListAdapterV2$2;
            }
        }));
        if (v2 != null) {
            userVideosListAdapterV2.c0(y.w.class, v2.e(new Function0() { // from class: video.like.qlq
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit lambda$initListAdapterV2$3;
                    lambda$initListAdapterV2$3 = UserVideosListFragment.this.lambda$initListAdapterV2$3(userVideosListAdapterV2);
                    return lambda$initListAdapterV2$3;
                }
            }));
        }
        userVideosListAdapterV2.c0(y.u.class, new nsg(new Function0() { // from class: video.like.rlq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$initListAdapterV2$4;
                lambda$initListAdapterV2$4 = UserVideosListFragment.this.lambda$initListAdapterV2$4(userVideosListAdapterV2);
                return lambda$initListAdapterV2$4;
            }
        }));
        userVideosListAdapterV2.c0(y.b.class, new jpl(this.isInProfileTab, s2));
        userVideosListAdapterV2.c0(y.x.class, new j76(this.isInProfileTab, b2, s2));
        userVideosListAdapterV2.c0(y.v.class, new gle(this.isInProfileTab, this.mRevealLiveScheduler, s2, new Function0() { // from class: video.like.slq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$initListAdapterV2$5;
                lambda$initListAdapterV2$5 = UserVideosListFragment.this.lambda$initListAdapterV2$5();
                return lambda$initListAdapterV2$5;
            }
        }));
        userVideosListAdapterV2.c0(y.d.class, new g6r(fragmentActivity, new PorterDuffColorFilter(-1895825408, PorterDuff.Mode.SRC_ATOP), this.mTabType, this.mUid, this.mUserVideoDataSource.n(), this.searchId, this.isInProfileTab, j, this.isVideoChoose, this.mVideoChooseViewModel, b2, s2, userVideosListAdapterV2.isScrolling(), new y(userVideosListAdapterV2)));
        return userVideosListAdapterV2;
    }

    private void initRecyclerView(@NonNull WebpCoverRecyclerView webpCoverRecyclerView, @NonNull RecyclerView.Adapter adapter) {
        WrappedGridLayoutManager wrappedGridLayoutManager = new WrappedGridLayoutManager(getActivity(), 3);
        this.mLayoutManager = wrappedGridLayoutManager;
        wrappedGridLayoutManager.setOrientation(1);
        this.mLayoutManager.I(new x());
        webpCoverRecyclerView.setLayoutManager(this.mLayoutManager);
        webpCoverRecyclerView.setOnCoverDetachListener(new w());
        webpCoverRecyclerView.addOnScrollListener(new v());
        if (this.isInProfileTab) {
            webpCoverRecyclerView.addItemDecoration(new od9((byte) 3, (byte) eei.v(8), true, true));
        } else {
            webpCoverRecyclerView.addItemDecoration(new od9((byte) 3, (byte) eei.v(1), false));
        }
        webpCoverRecyclerView.setAdapter(adapter);
        webpCoverRecyclerView.setHasFixedSize(true);
        this.mVisibleListItemFinder = new hnr<>(webpCoverRecyclerView, new kd9(this.mLayoutManager), new u(adapter), 0.9f);
    }

    private void initRevealLive() {
        RevealLiveScheduler revealLiveScheduler = new RevealLiveScheduler(RevealLivePage.PROFILE, this.mRecyclerView, getViewLifecycleOwner());
        this.mRevealLiveScheduler = revealLiveScheduler;
        revealLiveScheduler.H(new Function0() { // from class: video.like.tlq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Boolean lambda$initRevealLive$6;
                lambda$initRevealLive$6 = UserVideosListFragment.this.lambda$initRevealLive$6();
                return lambda$initRevealLive$6;
            }
        });
        this.mRevealLiveScheduler.I(new ve(this));
    }

    private void judgeJustWatchAnimationAndBroadcast() {
        GridLayoutManager gridLayoutManager = this.mLayoutManager;
        if (gridLayoutManager == null || this.mRecyclerView == null || this.mListAdapter == null) {
            return;
        }
        int findFirstVisibleItemPosition = gridLayoutManager.findFirstVisibleItemPosition();
        int findLastVisibleItemPosition = this.mLayoutManager.findLastVisibleItemPosition();
        if (this.mStatistic != null && findFirstVisibleItemPosition == 0 && findLastVisibleItemPosition > 0) {
            this.mStatistic.reportUserProfileFirstVideoListProcessAction(m7r.z, m7r.y, m7r.f15999x, m7r.w, SystemClock.elapsedRealtime());
            m7r.y = 0L;
            m7r.f15999x = 0L;
            m7r.w = 0L;
        }
        for (int i = findFirstVisibleItemPosition; i <= findLastVisibleItemPosition; i++) {
            RecyclerView.d0 findViewHolderForAdapterPosition = this.mRecyclerView.findViewHolderForAdapterPosition(i);
            if (findViewHolderForAdapterPosition instanceof d.c) {
                d.c cVar = (d.c) findViewHolderForAdapterPosition;
                Object mo652getItem = this.mListAdapter.mo652getItem(i);
                if (!(mo652getItem instanceof VideoPost)) {
                    continue;
                } else if (((VideoPost) mo652getItem).z == getJustWatchedPostId()) {
                    Rect rect = new Rect();
                    findViewHolderForAdapterPosition.itemView.getGlobalVisibleRect(rect);
                    Rect rect2 = new Rect();
                    this.mRecyclerView.getGlobalVisibleRect(rect2);
                    int i2 = c8m.u().heightPixels;
                    if (rect.top >= rect2.top && rect.bottom <= i2) {
                        ((LocalBus) sg.bigo.core.eventbus.z.y()).w(null, "video.like.action.JUST_WATCH_PROFILE_POST");
                        ObjectAnimator duration = ObjectAnimator.ofPropertyValuesHolder(cVar.itemView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.15f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.15f, 1.0f)).setDuration(400L);
                        cVar.E = duration;
                        duration.start();
                        this.hasJustWatchPostAnimated = true;
                        return;
                    }
                } else {
                    ObjectAnimator objectAnimator = cVar.E;
                    if (objectAnimator != null) {
                        objectAnimator.cancel();
                        cVar.E = null;
                    }
                }
            } else if (findViewHolderForAdapterPosition instanceof o7r) {
                o7r o7rVar = (o7r) findViewHolderForAdapterPosition;
                Object mo652getItem2 = this.mListAdapter.mo652getItem(i);
                if (!(mo652getItem2 instanceof y.d)) {
                    continue;
                } else if (((y.d) mo652getItem2).y().z == getJustWatchedPostId()) {
                    Rect rect3 = new Rect();
                    findViewHolderForAdapterPosition.itemView.getGlobalVisibleRect(rect3);
                    Rect rect4 = new Rect();
                    this.mRecyclerView.getGlobalVisibleRect(rect4);
                    int i3 = c8m.u().heightPixels;
                    if (rect3.top >= rect4.top && rect3.bottom <= i3) {
                        ((LocalBus) sg.bigo.core.eventbus.z.y()).w(null, "video.like.action.JUST_WATCH_PROFILE_POST");
                        ObjectAnimator duration2 = ObjectAnimator.ofPropertyValuesHolder(o7rVar.itemView, PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_X, 1.0f, 1.15f, 1.0f), PropertyValuesHolder.ofFloat((Property<?, Float>) View.SCALE_Y, 1.0f, 1.15f, 1.0f)).setDuration(400L);
                        o7rVar.N = duration2;
                        duration2.start();
                        this.hasJustWatchPostAnimated = true;
                        return;
                    }
                } else {
                    ObjectAnimator objectAnimator2 = o7rVar.N;
                    if (objectAnimator2 != null) {
                        objectAnimator2.cancel();
                        o7rVar.N = null;
                    }
                }
            } else {
                continue;
            }
        }
        if (this.hasJustWatchPostAnimated || findFirstVisibleItemPosition != 0 || findLastVisibleItemPosition <= 0) {
            return;
        }
        ((LocalBus) sg.bigo.core.eventbus.z.y()).w(null, "video.like.action.SHOULD_SHOW_JUST_WATCH_BTN");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$initListAdapterV2$1(UserVideosListAdapterV2 userVideosListAdapterV2) {
        hrp.z(this.TAG, "CreatorVerifyEntranceHolder onClicked");
        sg.bigo.live.pref.z.A().D5.a(true);
        userVideosListAdapterV2.getClass();
        UserVideosListAdapterV2.y0(userVideosListAdapterV2, true, null, 2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$initListAdapterV2$2(UserVideosListAdapterV2 userVideosListAdapterV2) {
        hrp.z(this.TAG, "SuperFollowSetHeadHolder onCloseClicked");
        sg.bigo.live.pref.z.A().b4.a(false);
        userVideosListAdapterV2.getClass();
        UserVideosListAdapterV2.y0(userVideosListAdapterV2, true, null, 2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$initListAdapterV2$3(UserVideosListAdapterV2 userVideosListAdapterV2) {
        hrp.z(this.TAG, "InspirationTopicGuideEntranceHolder onClicked");
        userVideosListAdapterV2.x0().b(null);
        UserVideosListAdapterV2.y0(userVideosListAdapterV2, true, null, 2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Unit lambda$initListAdapterV2$4(UserVideosListAdapterV2 userVideosListAdapterV2) {
        hrp.z(this.TAG, "MonetizationAdEntranceHolder onClicked");
        sg.bigo.live.pref.z.A().c4.a(false);
        userVideosListAdapterV2.getClass();
        UserVideosListAdapterV2.y0(userVideosListAdapterV2, true, null, 2);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$initListAdapterV2$5() {
        n4b n4bVar = this.mProfileHandle;
        if (n4bVar == null) {
            return null;
        }
        n4bVar.h0();
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$initRevealLive$6() {
        ueb uebVar;
        return Boolean.valueOf(isResumed() && this.mListAdapter.P() && ABSettingsConsumer.B1() && (uebVar = this.mListAdapter) != null && !uebVar.q());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ RoomStruct lambda$initRevealLive$7(int i) {
        return this.mListAdapter.F(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$onCreateView$0() {
        n4b n4bVar = this.mProfileHandle;
        if (n4bVar != null) {
            n4bVar.h0();
        }
        return Unit.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$10(UserVideosPagerAdapter.TabType tabType) {
        if (tabType.getValue() == this.mTabType) {
            onRefresh();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onViewCreated$11(UserVideosPagerAdapter.TabType tabType) {
        if (tabType.getValue() == this.mTabType) {
            this.mRecyclerView.scrollToPosition(0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$setupCaseHelper$8() {
        onRefresh();
        return Unit.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Unit lambda$setupCaseHelper$9() {
        byte b2;
        int i;
        if (getActivity() instanceof UserVideosActivity) {
            b2 = 4;
            i = 3;
        } else {
            b2 = 7;
            i = 9;
        }
        sg.bigo.live.bigostat.info.shortvideo.y.C(Byte.valueOf(b2), "record_source");
        boolean z2 = false;
        sg.bigo.live.bigostat.info.shortvideo.y.C(0, "bottom_tab");
        if (i0.z().checkPublishing()) {
            pkp.z(C2433R.string.ef9, 0);
            return Unit.z;
        }
        if (cw3.w()) {
            Activity v2 = gn0.v();
            if (k70.v() != null && k70.v().C() && !EffectOneAABDownloadManagerKt.z().u()) {
                z2 = true;
            }
            y0d.O(i, 5, v2, z2);
        } else {
            y0d.D(getContext(), i, b2, null, null);
        }
        return Unit.z;
    }

    private void markPageStayDelay() {
        this.mUIHandler.removeCallbacks(this.mMarkPageStayTask);
        this.mUIHandler.postDelayed(this.mMarkPageStayTask, 100L);
    }

    private void onPresentStateChanged(boolean z2) {
        this.isShown = z2;
        if (z2) {
            markPageStayDelay();
        } else {
            this.mPageStayStatHelper.y();
        }
    }

    private void setVideoChoose(Bundle bundle) {
        this.isVideoChoose = bundle.getBoolean(ARGS_KEY_VIDEO_CHOOSE);
        FragmentActivity activity = getActivity();
        if (!this.isVideoChoose || activity == null) {
            return;
        }
        this.mVideoChooseViewModel = (qkq) r.y(activity, null).z(qkq.class);
    }

    public j<VideoPost> getPuller() {
        return this.mVideoPuller;
    }

    protected void hideEmptyView() {
        this.mRecyclerView.setVisibility(0);
        ul2 ul2Var = this.caseHelper;
        if (ul2Var != null) {
            ul2Var.hide();
        }
    }

    protected abstract void initArguments(Bundle bundle);

    protected abstract void initOnCreateView(View view);

    protected abstract j<VideoPost> initPuller();

    protected boolean isBottomShow() {
        return this.mLayoutManager.getChildCount() > 0 && this.mLayoutManager.getItemCount() - this.mLayoutManager.findLastVisibleItemPosition() < 10;
    }

    protected boolean isTopShow() {
        return this.mLayoutManager.findFirstVisibleItemPosition() == 0;
    }

    protected ProfileDataConstructStatistic.RequestType loadState(boolean z2) {
        return !z2 ? ProfileDataConstructStatistic.RequestType.LoadMore : this.mFirstLoad ? ProfileDataConstructStatistic.RequestType.FirstLoad : ProfileDataConstructStatistic.RequestType.Refresh;
    }

    public void onBusEvent(String str, @Nullable Bundle bundle) {
        if (!this.isShown) {
            if (this.mStickyEventManager == null) {
                this.mStickyEventManager = new sg.bigo.core.eventbus.v();
            }
            sg.bigo.core.eventbus.v vVar = this.mStickyEventManager;
            synchronized (vVar) {
                vVar.z.add(new v.z(str, bundle));
            }
            return;
        }
        if ("video.like.action.NOTIFY_KANKAN_VIDEO_DELETED".equals(str)) {
            if (bundle == null) {
                return;
            }
            this.mVideoPuller.d0(bundle.getLong("key_video_id", 0L));
            return;
        }
        if ("video.like.action.NOTIFY_KANKAN_VIDEO_PRIVATE_CHANGED".equals(str)) {
            if (bundle == null) {
                return;
            }
            this.mVideoPuller.i0(bundle.getLong("key_video_id", 0L));
            return;
        }
        if ("action_set_top_video".equals(str) || "action_cancel_top_video".equals(str)) {
            onRefresh();
        } else if ("video.like.action.SYNC_USER_INFO".equals(str)) {
            onRefresh();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == C2433R.id.tv_simple_record_rightnow) {
            boolean z2 = false;
            if (i0.z().checkPublishing()) {
                showToast(C2433R.string.ef9, 0);
                return;
            }
            if (getActivity() instanceof UserVideosActivity) {
                sg.bigo.live.bigostat.info.shortvideo.y.C((byte) 4, "record_source");
                sg.bigo.live.bigostat.info.shortvideo.y.C(0, "bottom_tab");
                if (i0.z().checkPublishing()) {
                    pkp.z(C2433R.string.ef9, 0);
                    return;
                } else {
                    y0d.D(getContext(), 3, (byte) 4, null, null);
                    return;
                }
            }
            sg.bigo.live.bigostat.info.shortvideo.y.C((byte) 7, "record_source");
            sg.bigo.live.bigostat.info.shortvideo.y.C(0, "bottom_tab");
            if (i0.z().checkPublishing()) {
                pkp.z(C2433R.string.ef9, 0);
                return;
            }
            if (!cw3.w()) {
                y0d.D(getContext(), 9, (byte) 7, null, null);
                return;
            }
            Activity v2 = gn0.v();
            if (k70.v() != null && k70.v().C() && !EffectOneAABDownloadManagerKt.z().u()) {
                z2 = true;
            }
            y0d.O(9, 5, v2, z2);
        }
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.mUid = (Uid) arguments.getParcelable(ARGS_KEY_UID);
            this.mTabType = arguments.getInt(ARGS_KEY_TAB_TYPE);
            this.searchId = arguments.getString(BigoVideoTopicAction.KEY_SEARCH_ID);
            this.mNewVersion = arguments.getBoolean("version", false);
            ProfileDataConstructStatistic profileDataConstructStatistic = (ProfileDataConstructStatistic) arguments.getParcelable(STATISTIC);
            this.mStatistic = profileDataConstructStatistic;
            if (profileDataConstructStatistic == null && bundle != null) {
                this.mStatistic = (ProfileDataConstructStatistic) bundle.getParcelable(STATISTIC);
            }
            this.mUsePromoteTipInstead = arguments.getBoolean(USE_PROMOTE_TIP_INSTEAD);
            setCanShowPromoteTip(Boolean.valueOf(arguments.getBoolean(CAN_SHOW_PROMOTE_TIP)));
            this.isInProfileTab = arguments.getBoolean("key_is_in_profile_tab", false);
            setVideoChoose(arguments);
            initArguments(arguments);
        }
        initDataSource();
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C2433R.layout.abc, viewGroup, false);
        this.mRefreshLayout = (SwipeRefreshLayout) inflate.findViewById(C2433R.id.refresh_layout);
        this.mRecyclerView = (WebpCoverRecyclerView) inflate.findViewById(C2433R.id.recycler_view);
        this.mContainer = (ConstraintLayout) inflate.findViewById(C2433R.id.normal_container);
        this.mRefreshLayout.setEnabled(false);
        this.mRefreshLayout.setOverScrollMode(2);
        long justWatchedPostId = getJustWatchedPostId();
        int e = getActivity() != null ? getActivity().getResources().getDisplayMetrics().widthPixels : eei.e(getContext());
        initRevealLive();
        int v2 = eei.v(1);
        if (this.isInProfileTab) {
            v2 = eei.v(8);
        }
        int i = v2;
        FragmentActivity activity = getActivity();
        if (!ABSettingsConsumer.M2() || activity == null) {
            this.mListAdapter = new d(getActivity(), this.mTabType, this.mUid, this.mUserVideoDataSource.n(), (short) ((e - (i * 4)) * 0.44444445f), this.searchId, justWatchedPostId, this.isVideoChoose, this.mVideoChooseViewModel, this.mRevealLiveScheduler, this.isInProfileTab);
        } else {
            ueb uebVar = this.mListAdapter;
            if (uebVar == null || uebVar.getUid().longValue() != this.mUid.longValue()) {
                this.mListAdapter = initListAdapterV2(activity, e, i, justWatchedPostId);
            }
        }
        this.mListAdapter.k(new n7k(this, 2));
        veb.z(this.mListAdapter).registerAdapterDataObserver(new z());
        this.mLoginObserver = new LoginStateObserver(this, this);
        initRecyclerView(this.mRecyclerView, veb.z(this.mListAdapter));
        setupCaseHelper();
        initOnCreateView(inflate);
        if (this.firstResume && (this instanceof UserPostVideosListFragment) && ABSettingsConsumer.L2()) {
            m7r.y = SystemClock.elapsedRealtime();
            onRefresh();
        }
        this.mPageStayStatHelper = new fwj(this.mRecyclerView, new o4e(this.mLayoutManager), this.mListAdapter.h(), "personal_list");
        this.mPageScrollStatHelper = new cwj(this.mRecyclerView, new o4e(this.mLayoutManager), this.mListAdapter.h(), "personal_list");
        return inflate;
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        this.mVideoPuller.b0(this.mPullerChangedListener);
        this.mVideoPuller.o0();
        this.mUserVideoDataSource.Z(this);
        VideoDetailDataSource.Y(this.mUserVideoDataSource.n());
        ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this);
        LoginStateObserver loginStateObserver = this.mLoginObserver;
        if (loginStateObserver != null) {
            loginStateObserver.x();
        }
        super.onDestroy();
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.mUIHandler.removeCallbacks(this.mMarkPageStayTask);
        SwipeRefreshLayout swipeRefreshLayout = this.mRefreshLayout;
        if (swipeRefreshLayout != null) {
            swipeRefreshLayout.setOnRefreshListener(null);
        }
        WebpCoverRecyclerView webpCoverRecyclerView = this.mRecyclerView;
        if (webpCoverRecyclerView != null) {
            webpCoverRecyclerView.clearOnScrollListeners();
        }
    }

    @Override // sg.bigo.live.community.mediashare.detail.model.VideoDetailDataSource.y
    public void onItemIndexChange(int i, int i2, int i3) {
        WebpCoverRecyclerView webpCoverRecyclerView = this.mRecyclerView;
        if (webpCoverRecyclerView != null) {
            webpCoverRecyclerView.smoothScrollToPosition(i3);
        }
    }

    protected void onLoadMore() {
        if (this.mStatistic != null && !this.mVideoPuller.s()) {
            this.mStatistic.reportListRequestStart(828189, ProfileDataConstructStatistic.RequestType.LoadMore, tabTypeOf());
        }
        this.mVideoPuller.Z(false, this);
    }

    public void onLoginStateChanged(int i) {
        if (i == 2) {
            this.refreshWhenResume = true;
        }
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        onPresentStateChanged(false);
    }

    protected void onPullUpLoadMore() {
    }

    public void onRefresh() {
        if (isAdded()) {
            getContext();
            if (!boh.z()) {
                showEmptyView(2);
                return;
            }
            if (this.mStatistic != null && !this.mVideoPuller.s()) {
                this.mStatistic.reportListRequestStart(828189, loadState(true), tabTypeOf());
            }
            this.mVideoPuller.Z(true, this);
        }
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onResume() {
        sg.bigo.core.eventbus.v vVar;
        super.onResume();
        if (this.mUid.isMyself()) {
            int i = this.mTabType;
            if (i == 0) {
                bkr.w().j("v02");
            } else if (i == 6) {
                bkr.w().j("v21");
            } else if (i == 7) {
                bkr.w().j("v23");
            } else {
                bkr.w().j("v04");
            }
        } else {
            int i2 = this.mTabType;
            if (i2 == 0) {
                bkr.w().j("v03");
            } else if (i2 == 6) {
                bkr.w().j("v22");
            } else {
                bkr.w().j("v15");
            }
        }
        onPresentStateChanged(true);
        if (!this.firstResume && (vVar = this.mStickyEventManager) != null && !vVar.z.isEmpty()) {
            sg.bigo.core.eventbus.v vVar2 = this.mStickyEventManager;
            synchronized (vVar2) {
                try {
                    Iterator<v.z> it = vVar2.z.iterator();
                    while (it.hasNext()) {
                        v.z next = it.next();
                        onBusEvent(next.z, next.y);
                    }
                    vVar2.z.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        if (this.firstResume) {
            this.firstResume = false;
            if ((!(this instanceof UserPostVideosListFragment) && ABSettingsConsumer.L2()) || !ABSettingsConsumer.L2()) {
                if (!ABSettingsConsumer.L2()) {
                    m7r.y = SystemClock.elapsedRealtime();
                }
                onRefresh();
            }
        }
        if (this.refreshWhenResume) {
            this.refreshWhenResume = false;
            onRefresh();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NonNull Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable(STATISTIC, this.mStatistic);
    }

    @Override // com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        this.mPageStayStatHelper.y();
    }

    protected abstract void onVideoItemsChangedCallBack(boolean z2, int i);

    @Override // sg.bigo.live.community.mediashare.puller.s0.b
    public void onVideoPullFailure(int i, boolean z2) {
        ProfileDataConstructStatistic profileDataConstructStatistic = this.mStatistic;
        if (profileDataConstructStatistic != null) {
            profileDataConstructStatistic.reportListRequestFail(828189, i, loadState(z2), tabTypeOf());
        }
        if (isAdded()) {
            showToast(C2433R.string.cyy, 0);
            showEmptyView(i);
        }
    }

    public void onVideoPullSuccess(boolean z2, int i) {
        ProfileDataConstructStatistic profileDataConstructStatistic = this.mStatistic;
        if (profileDataConstructStatistic != null) {
            profileDataConstructStatistic.reportListRequestSuccess(828189, loadState(z2), tabTypeOf(), i);
        }
        if (isAdded()) {
            this.mFirstLoad = false;
            if (isUIAccessible()) {
                n4b n4bVar = this.mProfileHandle;
                if (n4bVar != null) {
                    n4bVar.i0((z2 && this.mTabType == 0 && ABSettingsConsumer.L2()) ? -1 : this.mTabType);
                } else if (getActivity() instanceof UserVideosActivity) {
                    UserVideosActivity userVideosActivity = (UserVideosActivity) getActivity();
                    int i2 = this.mTabType;
                    userVideosActivity.getClass();
                    AppExecutors.g().d(TaskType.BACKGROUND, 0L, new sg.bigo.live.community.mediashare.personalpage.a(userVideosActivity, i2));
                }
            }
            j<VideoPost> jVar = this.mVideoPuller;
            this.isAllLoaded = (jVar == null || jVar.u()) ? false : true;
            String str = this.TAG;
            StringBuilder sb = new StringBuilder("newIsAllLoaded:");
            sb.append(this.isAllLoaded);
            sb.append(", oldIsAllLoaded:");
            of.y(sb, i == 0, str);
            this.mResultReturn = true;
            updateEmptyViewState();
        }
    }

    public /* bridge */ /* synthetic */ void onVideoPullSuccess(boolean z2, int i, boolean z3) {
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity instanceof MainActivity) {
            p0g z2 = a.z.z(activity);
            z2.V2().observe(getViewLifecycleOwner(), new uzd(this, 1));
            z2.Vd().observe(getViewLifecycleOwner(), new wzd(this, 4));
        }
    }

    @Override // com.yy.iheima.CompatBaseFragment
    protected void onYYCreate() {
        super.onYYCreate();
        this.mRefreshLayout.setOnRefreshListener(this);
        if (this.mUid.isMyself()) {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this, "video.like.action.NOTIFY_KANKAN_VIDEO_DELETED", "video.like.action.NOTIFY_KANKAN_VIDEO_PUBLISH", "video.like.action.NOTIFY_KANKAN_ATLAS_PUBLISH", "video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED", "video.like.action.NOTIFY_KANKAN_VIDEO_PRIVATE_CHANGED", "action_set_top_video", "action_cancel_top_video", ".action.NOTIFY_USER_OWNER_COLLECTION_CHANGE", ".action.NOTIFY_COLLECTION_DELETE");
        } else {
            ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this, "video.like.action.NOTIFY_ADD_FOLLOW", "video.like.action.NOTIFY_ADD_FOLLOW_REQUESTED", "video.like.action.NOTIFY_DELETE_FOLLOW", "video.like.action.SYNC_USER_INFO");
        }
    }

    public void refreshWhenResume() {
        this.refreshWhenResume = true;
    }

    public void setCanShowPromoteTip(Boolean bool) {
        this.mCanShowPromoteTip = bool.booleanValue();
    }

    public void setProfileHandle(n4b n4bVar) {
        this.mProfileHandle = n4bVar;
    }

    protected void setupCaseHelper() {
        ul2.z zVar = new ul2.z(this.mContainer, getContext());
        zVar.g(new Function0() { // from class: video.like.nlq
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit lambda$setupCaseHelper$8;
                lambda$setupCaseHelper$8 = UserVideosListFragment.this.lambda$setupCaseHelper$8();
                return lambda$setupCaseHelper$8;
            }
        });
        zVar.c(getEmptyMarginTop());
        zVar.y(C2433R.color.ayj);
        ul2 z2 = zVar.z();
        this.caseHelper = z2;
        z2.m(new den(this, 1));
    }

    public void showAccountDeletedView() {
        ul2 ul2Var;
        if (!isAdded() || (ul2Var = this.caseHelper) == null) {
            return;
        }
        ul2Var.s(0);
        this.caseHelper.r(0);
        this.caseHelper.o(0);
        showEmptyView(14);
    }

    public void showBlockEmptyView() {
        ul2 ul2Var;
        if (!isAdded() || (ul2Var = this.caseHelper) == null) {
            return;
        }
        ul2Var.s(C2433R.string.p2);
        this.caseHelper.r(0);
        this.caseHelper.t(16);
        this.caseHelper.o(0);
        showEmptyView(14);
    }

    public void showEmptyView(int i) {
        this.mRecyclerView.setVisibility(8);
    }

    protected ProfileDataConstructStatistic.TabType tabTypeOf() {
        int i = this.mTabType;
        return i == 1 ? ProfileDataConstructStatistic.TabType.Like : i == 6 ? ProfileDataConstructStatistic.TabType.SuperFollow : ProfileDataConstructStatistic.TabType.Video;
    }

    protected abstract void updateEmptyViewState();
}

~~~

## sg/bigo/live/community/mediashare/personalpage/UserLikeVideosListFragment.java
~~~java
package sg.bigo.live.community.mediashare.personalpage;

import android.os.Bundle;
import android.view.View;
import com.yy.sdk.protocol.garble.DataStructWrapper;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.eventbus.LocalBus;
import sg.bigo.live.community.mediashare.puller.e0;
import sg.bigo.live.community.mediashare.puller.j;
import sg.bigo.live.community.mediashare.puller.s0;
import video.like.C2433R;
import video.like.oeg;
import video.like.ueb;
import video.like.ul2;
import video.like.veb;

@Metadata
/* loaded from: classes7.dex */
public final class UserLikeVideosListFragment extends UserVideosListFragment {

    @NotNull
    public static final z Companion = new z(null);

    @NotNull
    private static final String TAG = "UserLikeVideosListFragment";
    private boolean mHasLikeVideo;
    private byte mLikeListVisibility;

    @Nullable
    private y mLikeListVisibilityLoadedListener;

    public interface y {
    }

    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initPuller$lambda$0(UserLikeVideosListFragment this$0, byte b, boolean z2) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.mHasLikeVideo = z2;
        this$0.mLikeListVisibility = b;
        if (this$0.caseHelper != null) {
            if (z2 && !this$0.mUid.isMyself()) {
                this$0.caseHelper.s(C2433R.string.b73);
            } else {
                this$0.caseHelper.s(C2433R.string.zh);
                this$0.caseHelper.r(C2433R.drawable.video_my_like_null);
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    protected void initArguments(@Nullable Bundle bundle) {
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    protected void initOnCreateView(@Nullable View view) {
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    @NotNull
    protected j<VideoPost> initPuller() {
        s0 g = s0.g(this.mUserVideoDataSource.n(), 24);
        Intrinsics.checkNotNull(g, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.PostPuller<*>");
        j<VideoPost> jVar = (j) g;
        e0 e0Var = (e0) jVar;
        e0Var.x0(this.mUid);
        e0Var.w0(new oeg(this, 3));
        return jVar;
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment, sg.bigo.core.eventbus.y.z
    public void onBusEvent(@Nullable String str, @Nullable Bundle bundle) {
        super.onBusEvent(str, bundle);
        if (Intrinsics.areEqual("action_relationship_changed", str)) {
            if (bundle == null || this.mUid.isMyself() || !this.mHasLikeVideo || this.mLikeListVisibility != 1) {
                return;
            }
            byte b = bundle.getByte("key_relationship_old");
            byte b2 = bundle.getByte("key_relationship_new");
            if ((b == 1 || b2 != 1) && (b != 1 || b2 == 1)) {
                return;
            }
            onRefresh();
            return;
        }
        if (!Intrinsics.areEqual("video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED", str)) {
            if (Intrinsics.areEqual("video.like.action.NOTIFY_PAID_VIDEO_PAID", str)) {
                refreshWhenResume();
            }
        } else {
            if (bundle == null) {
                return;
            }
            long j = bundle.getLong("key_like_id", 0L);
            long j2 = bundle.getLong("key_video_id", 0L);
            DataStructWrapper dataStructWrapper = (DataStructWrapper) bundle.getParcelable("key_video_post");
            VideoPost videoPost = (VideoPost) ((dataStructWrapper == null || dataStructWrapper.getDataStruct() == null) ? null : dataStructWrapper.getDataStruct());
            if (j == 0) {
                this.mVideoPuller.d0(j2);
            } else if (videoPost != null) {
                this.mVideoPuller.p(videoPost);
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment, com.yy.iheima.CompatBaseFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        j<VideoPost> jVar = this.mVideoPuller;
        if (jVar instanceof e0) {
            Intrinsics.checkNotNull(jVar, "null cannot be cast to non-null type sg.bigo.live.community.mediashare.puller.UserLikePuller");
            ((e0) jVar).w0(null);
        }
        ((LocalBus) sg.bigo.core.eventbus.z.y()).u(this);
        super.onDestroy();
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    protected void onVideoItemsChangedCallBack(boolean z2, int i) {
        ueb uebVar = this.mListAdapter;
        ArrayList n = this.mVideoPuller.n();
        Intrinsics.checkNotNullExpressionValue(n, "getVideoItems(...)");
        uebVar.R(n, z2);
        updateEmptyViewState();
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment, sg.bigo.live.community.mediashare.puller.s0.b
    public /* bridge */ /* synthetic */ void onVideoPullSuccess(boolean z2, int i, boolean z3) {
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment, com.yy.iheima.CompatBaseFragment
    protected void onYYCreate() {
        super.onYYCreate();
        if (this.mUid.isMyself()) {
            return;
        }
        ((LocalBus) sg.bigo.core.eventbus.z.y()).x(this, "action_relationship_changed", "video.like.action.NOTIFY_PAID_VIDEO_PAID");
    }

    public final void setOnLikeListStatusLoadedListener(@NotNull y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    protected void setupCaseHelper() {
        super.setupCaseHelper();
        if (this.mUid.isMyself()) {
            this.caseHelper.s(C2433R.string.a0p);
            this.caseHelper.r(C2433R.drawable.video_my_like_null);
        } else if (this.mHasLikeVideo && !this.mUid.isMyself()) {
            this.caseHelper.s(C2433R.string.b73);
        } else {
            this.caseHelper.s(C2433R.string.zh);
            this.caseHelper.r(C2433R.drawable.video_my_like_null);
        }
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    public void showAccountDeletedView() {
        this.mHasLikeVideo = false;
        super.showAccountDeletedView();
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    public void showEmptyView(int i) {
        super.showEmptyView(i);
        if (this.mUid.isMyself() && this.mNewVersion && this.mUsePromoteTipInstead && this.mCanShowPromoteTip) {
            this.caseHelper.Q(1);
            return;
        }
        ul2 ul2Var = this.caseHelper;
        if (ul2Var != null) {
            ul2Var.z(i);
        }
    }

    @Override // sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment
    protected void updateEmptyViewState() {
        ueb mListAdapter = this.mListAdapter;
        Intrinsics.checkNotNullExpressionValue(mListAdapter, "mListAdapter");
        if (veb.z(mListAdapter).getItemCount() == 0) {
            showEmptyView(14);
        } else {
            hideEmptyView();
        }
    }
}

~~~

## sg/bigo/live/community/mediashare/puller/g0.java
~~~java
package sg.bigo.live.community.mediashare.puller;

import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import m.x.common.pdata.VideoPost;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.community.mediashare.puller.s0;
import sg.bigo.live.uid.Uid;
import video.like.b0d;
import video.like.ll2;
import video.like.rt4;
import video.like.u7e;
import video.like.vy7;

/* loaded from: classes7.dex */
public final class g0 extends j<VideoPost> {
    private long l;
    private byte j = 2;
    private int k = 30;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    private Uid f7685m = rt4.z(Uid.Companion);

    public static final class z implements b0d {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ s0.b f7686x;
        final /* synthetic */ boolean y;

        z(boolean z, s0.b bVar) {
            this.y = z;
            this.f7686x = bVar;
        }

        @Override // video.like.b0d
        public final void y(int i) {
            g0.this.P(i, this.f7686x, this.y);
        }

        @Override // video.like.b0d
        public final void z(byte b, @NotNull ArrayList posts, @NotNull HashMap otherVal) {
            Intrinsics.checkNotNullParameter(posts, "posts");
            Intrinsics.checkNotNullParameter(otherVal, "otherVal");
            g0 g0Var = g0.this;
            boolean z = this.y;
            g0Var.q0(posts, z);
            if (!u7e.y(posts)) {
                g0Var.l = ((VideoPost) ll2.z(1, posts)).z;
            }
            g0Var.b = !Intrinsics.areEqual("1", otherVal.get("is_end"));
            String str = (String) otherVal.get("next_postid");
            Long s0 = str != null ? StringsKt.s0(str) : null;
            if (s0 != null) {
                g0Var.l = s0.longValue();
            }
            g0Var.p0(z, posts, false, false);
            g0Var.U(posts.size(), this.f7686x, z);
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void A() {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final <R> void c(boolean z2, @Nullable R r2, @Nullable s0.b bVar) {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final void d(boolean z2, @Nullable s0.b bVar) {
        if (z2) {
            this.l = 0L;
        }
        try {
            vy7.z.getClass();
            vy7.z.u();
            sg.bigo.live.manager.video.x.W(false, this.f7685m, this.j, false, this.k, this.l, null, null, null, new z(z2, bVar));
        } catch (YYServiceUnboundException unused) {
            P(9, bVar, z2);
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.j, sg.bigo.live.community.mediashare.puller.s0
    protected final void g0() {
        super.g0();
        this.l = 0L;
        this.f7685m = rt4.z(Uid.Companion);
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void h0() {
    }

    public final void t0(@NotNull Uid uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Object[] objArr = new Object[0];
        if (uid == null) {
            throw new NullPointerException(com.google.common.base.f.x("uid can not be null", objArr));
        }
        Intrinsics.checkNotNullExpressionValue(uid, "checkNotNull(...)");
        this.f7685m = uid;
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

## sg/bigo/live/community/mediashare/puller/s0.java
~~~java
package sg.bigo.live.community.mediashare.puller;

import android.util.SparseArray;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import sg.bigo.live.community.mediashare.detail.flowtab.FeedbackRefreshManagerKt;
import sg.bigo.live.community.mediashare.detail.recommend.RepostFeedPuller;
import sg.bigo.live.community.mediashare.staggeredgridview.MediaShareFoundFragment;
import sg.bigo.live.user.profile.favorite.video.FavouriteVideoPuller;
import sg.bigo.live.user.profile.repost.RepostVideoPuller;
import video.like.a2r;
import video.like.g4e;
import video.like.ofb;
import video.like.qdp;
import video.like.u7e;
import video.like.vbs;
import video.like.x0a;

/* loaded from: classes7.dex */
public abstract class s0<T> {
    private static SparseArray<s0> g = new SparseArray<>();
    public static final /* synthetic */ int h = 0;
    protected boolean d;
    protected a2r z;
    protected int y = -1;

    /* renamed from: x, reason: collision with root package name */
    protected int f7712x = 0;
    protected final ArrayList<T> w = new ArrayList<>();
    private boolean v = false;
    private boolean u = false;
    protected boolean b = true;
    final HashSet<b> c = new HashSet<>();
    private ArrayList<u<T>> f = new ArrayList<>();

    public static abstract class a<T> implements u<T> {
        @Override // sg.bigo.live.community.mediashare.puller.s0.u
        public void onVideoItemContentChange(@NonNull List<T> list) {
            z(1, false);
        }

        @Override // sg.bigo.live.community.mediashare.puller.s0.u
        public final void onVideoItemInsert(@NonNull T t, int i) {
            z(1, false);
        }

        @Override // sg.bigo.live.community.mediashare.puller.s0.u
        public final void onVideoItemInsertAtFirst(@NonNull List<T> list, int i) {
        }

        @Override // sg.bigo.live.community.mediashare.puller.s0.u
        public void onVideoItemLoad(boolean z, List<T> list, boolean z2, boolean z3) {
            z(list.size(), z);
        }

        @Override // sg.bigo.live.community.mediashare.puller.s0.u
        public final void onVideoItemRemove(@NonNull T t) {
            z(1, false);
        }

        public abstract void z(int i, boolean z);
    }

    public interface b {
        void onVideoPullFailure(int i, boolean z);

        void onVideoPullSuccess(boolean z, int i);

        void onVideoPullSuccess(boolean z, int i, boolean z2);
    }

    public interface u<T> {
        void onVideoItemContentChange(@NonNull List<T> list);

        void onVideoItemInsert(@NonNull T t, int i);

        void onVideoItemInsertAtFirst(@NonNull List<T> list, int i);

        void onVideoItemLoad(boolean z, @NonNull List<T> list, boolean z2, boolean z3);

        void onVideoItemRemove(@NonNull T t);

        void onVideoItemsRemove(@NonNull List<T> list);

        void onVideoItemsReplaced(int i, @NonNull T t, @NonNull T t2);
    }

    public interface v<T> extends u<T> {
    }

    final class w implements Runnable {
        final /* synthetic */ ArrayList y;
        final /* synthetic */ ArrayList z;

        w(ArrayList arrayList, ArrayList arrayList2) {
            this.z = arrayList;
            this.y = arrayList2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.z.iterator();
            while (it.hasNext()) {
                u uVar = (u) it.next();
                if (uVar != null) {
                    uVar.onVideoItemContentChange(this.y);
                }
            }
        }
    }

    final class x implements Runnable {

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ s0 f7713x;
        final /* synthetic */ boolean y;
        final /* synthetic */ int z;

        x(int i, s0 s0Var, boolean z) {
            this.f7713x = s0Var;
            this.z = i;
            this.y = z;
        }

        @Override // java.lang.Runnable
        public final void run() {
            synchronized (this.f7713x.c) {
                try {
                    Iterator<b> it = this.f7713x.c.iterator();
                    while (it.hasNext()) {
                        it.next().onVideoPullFailure(this.z, this.y);
                    }
                    this.f7713x.c.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    final class y implements Runnable {
        final /* synthetic */ boolean w;

        /* renamed from: x, reason: collision with root package name */
        final /* synthetic */ int f7714x;
        final /* synthetic */ boolean y;
        final /* synthetic */ b z;

        y(b bVar, boolean z, int i, boolean z2) {
            this.z = bVar;
            this.y = z;
            this.f7714x = i;
            this.w = z2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.z.onVideoPullSuccess(this.y, this.f7714x, this.w);
        }
    }

    final class z implements Runnable {
        final /* synthetic */ Object y;
        final /* synthetic */ ArrayList z;

        z(ArrayList arrayList, Object obj) {
            this.z = arrayList;
            this.y = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public final void run() {
            Iterator it = this.z.iterator();
            while (it.hasNext()) {
                u uVar = (u) it.next();
                if (uVar != 0) {
                    uVar.onVideoItemRemove(this.y);
                }
            }
        }
    }

    s0() {
    }

    public static synchronized void a0(int i) {
        synchronized (s0.class) {
            g.remove(i);
        }
    }

    public static synchronized s0 f(int i) {
        s0 h2;
        synchronized (s0.class) {
            h2 = h(i);
        }
        return h2;
    }

    public static synchronized s0 g(int i, int i2) {
        synchronized (s0.class) {
            try {
                SparseArray<s0> sparseArray = g;
                s0 s0Var = sparseArray.get(i);
                if (s0Var != null) {
                    return s0Var;
                }
                if (i2 == 11) {
                    s0Var = new m0(true);
                    s0Var.v = true;
                } else if (i2 == 34) {
                    s0Var = new d0();
                    s0Var.v = true;
                } else if (i2 == 38) {
                    s0Var = new HotSpotPolyPuller();
                } else if (i2 == 42) {
                    s0Var = new c0();
                    s0Var.v = true;
                } else if (i2 == 31) {
                    s0Var = new sg.bigo.live.community.mediashare.puller.x();
                } else if (i2 != 32) {
                    switch (i2) {
                        case 21:
                            s0Var = new a0();
                            s0Var.v = true;
                            break;
                        case 22:
                            s0Var = new t();
                            s0Var.v = true;
                            break;
                        case 23:
                            s0Var = new i0();
                            s0Var.v = true;
                            break;
                        case 24:
                            s0Var = new e0();
                            s0Var.v = true;
                            break;
                        case 25:
                            s0Var = new b0();
                            s0Var.v = true;
                            break;
                        case 26:
                            s0Var = new sg.bigo.live.community.mediashare.puller.u();
                            break;
                        case 27:
                            s0Var = new i();
                            s0Var.v = true;
                            break;
                        case 28:
                            s0Var = new i();
                            s0Var.v = true;
                            break;
                        case 29:
                            s0Var = new f(true);
                            s0Var.v = true;
                            break;
                        default:
                            switch (i2) {
                                case 45:
                                    s0Var = new g0();
                                    break;
                                case 46:
                                    s0Var = new FavouriteVideoPuller();
                                    break;
                                case 47:
                                    s0Var = new CollectionVideoPuller();
                                    s0Var.v = true;
                                    break;
                                case 48:
                                    s0Var = new PoiTopicPuller();
                                    s0Var.v = true;
                                    break;
                                case 49:
                                    ofb y2 = g4e.y();
                                    if (y2 != null) {
                                        s0Var = (s0) y2.z();
                                        s0Var.v = true;
                                        break;
                                    }
                                    break;
                                case 50:
                                    s0Var = new RepostVideoPuller();
                                    break;
                                case 51:
                                    s0Var = new RepostFeedPuller();
                                    break;
                                default:
                                    throw new IllegalStateException("Unknown puller type: " + i2);
                            }
                    }
                } else {
                    s0Var = new a1();
                }
                sparseArray.put(i, s0Var);
                return s0Var;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static synchronized s0 h(int i) {
        s0 rVar;
        synchronized (s0.class) {
            try {
                if (i < 0 || i >= 20) {
                    throw new InvalidParameterException("unknown unique type " + i);
                }
                SparseArray<s0> sparseArray = g;
                s0 s0Var = sparseArray.get(i);
                if (s0Var != null) {
                    return s0Var;
                }
                if (i == 1 || i == 5) {
                    rVar = new r();
                } else if (i == 2) {
                    rVar = new f(false);
                } else if (i == 3) {
                    rVar = new NearByPuller(0);
                } else if (i == 4) {
                    rVar = new NearByPuller(1);
                } else if (i == 7) {
                    rVar = new x0a(false);
                } else if (i == 8) {
                    rVar = new h();
                } else if (i == 9) {
                    rVar = new sg.bigo.live.community.mediashare.puller.v();
                } else if (i == 10) {
                    rVar = new sg.bigo.live.community.mediashare.puller.y();
                } else if (i == 11) {
                    rVar = new m0(false);
                } else {
                    if (i != 47) {
                        throw new IllegalStateException("Unknown unique puller id: " + i);
                    }
                    rVar = new CollectionVideoPuller();
                }
                sparseArray.put(i, rVar);
                return rVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static String l() {
        long j = 0;
        int i = 0;
        while (true) {
            try {
                if (i >= g.size()) {
                    break;
                }
                j += r3.valueAt(i).w.size();
                i++;
            } catch (Exception unused) {
            }
        }
        return String.valueOf(j);
    }

    public abstract void A();

    public final void B(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.o(l.longValue());
            }
        }
    }

    public final void C(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.p(l.longValue());
            }
        }
    }

    public final void D(int i, Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.q(i, l.longValue());
            }
        }
    }

    public void E(long j) {
    }

    public final void F(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.r(l.longValue());
            }
        }
    }

    public final void G(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.s(l.longValue());
            }
        }
    }

    public final void H(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.t(l.longValue());
            }
        }
    }

    public void I(long j) {
    }

    public void J(long j) {
    }

    public final void K(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.E(l.longValue());
            }
        }
    }

    public final void L(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.F(l.longValue());
            }
        }
    }

    public void M(long j) {
    }

    public final void N(Long l) {
        if (this.z != null) {
            synchronized (this.w) {
                this.z.G(l.longValue());
            }
        }
    }

    protected final void O(@NonNull T t) {
        ArrayList<u<T>> arrayList = this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList(1);
        arrayList2.add(t);
        qdp.w(new w(new ArrayList(arrayList), arrayList2));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void P(int i, b bVar, boolean z2) {
        this.u = false;
        R(i, z2);
        if (bVar == null) {
            return;
        }
        qdp.w(new t0(i, bVar, z2));
    }

    protected final void Q(int i, @NonNull Object obj) {
        ArrayList<u<T>> arrayList = this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        qdp.w(new y0(i, obj, new ArrayList(arrayList)));
    }

    protected final void R(int i, boolean z2) {
        qdp.w(new x(i, this, z2));
    }

    @CallSuper
    protected void S(int i, boolean z2) {
        qdp.w(new v0(i, this, z2));
    }

    protected final void T(@NonNull T t) {
        ArrayList<u<T>> arrayList = this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        qdp.w(new z(new ArrayList(arrayList), t));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void U(int i, b bVar, boolean z2) {
        this.u = false;
        S(i, z2);
        if (bVar == null) {
            return;
        }
        qdp.w(new u0(i, bVar, z2));
    }

    protected final void V(b bVar, boolean z2, int i, boolean z3) {
        this.u = false;
        qdp.w(new w0(this, z2, i, z3));
        if (bVar == null) {
            return;
        }
        qdp.w(new y(bVar, z2, i, z3));
    }

    protected final void W(@NonNull List list, boolean z2, boolean z3) {
        ArrayList<u<T>> arrayList = this.f;
        if (arrayList.isEmpty()) {
            return;
        }
        qdp.w(new x0(this, new ArrayList(arrayList), z2, list, z3));
    }

    public void X(boolean z2, @Nullable b bVar) {
        Z(z2, bVar);
    }

    public <R> boolean Y(final boolean z2, final R r2, @Nullable final b bVar) {
        if (!this.u) {
            this.u = true;
            vbs.d0(new Runnable() { // from class: sg.bigo.live.community.mediashare.puller.q0
                @Override // java.lang.Runnable
                public final void run() {
                    s0.this.c(z2, r2, bVar);
                }
            });
            return true;
        }
        if (bVar == null) {
            return false;
        }
        synchronized (this.c) {
            this.c.add(bVar);
        }
        return false;
    }

    public final boolean Z(final boolean z2, @Nullable final b bVar) {
        if (!this.u) {
            this.u = true;
            vbs.d0(new Runnable() { // from class: sg.bigo.live.community.mediashare.puller.p0
                @Override // java.lang.Runnable
                public final void run() {
                    s0.this.d(z2, bVar);
                }
            });
            return true;
        }
        if (bVar == null) {
            return false;
        }
        synchronized (this.c) {
            this.c.add(bVar);
        }
        return false;
    }

    public final void a() {
        this.f.clear();
        this.c.clear();
    }

    public abstract void b(long j);

    public final void b0(u uVar) {
        this.f.remove(uVar);
    }

    protected abstract <R> void c(boolean z2, @Nullable R r2, @Nullable b bVar);

    public final void c0(sg.bigo.live.community.mediashare.detail.model.y yVar) {
        synchronized (this.c) {
            this.c.remove(yVar);
        }
    }

    protected abstract void d(boolean z2, @Nullable b bVar);

    public abstract void d0(long j);

    public final void e() {
        g0();
    }

    public void e0(int i) {
    }

    public void f0(long j, VideoSimpleItem videoSimpleItem, int i) {
    }

    @CallSuper
    protected void g0() {
        this.w.clear();
    }

    public abstract void h0();

    public List<Long> i() {
        return null;
    }

    public abstract void i0(long j);

    public final ArrayList j() {
        return this.w;
    }

    public abstract void j0(int i, long j);

    public final int k() {
        return this.f7712x;
    }

    public abstract void k0(int i, long j, long j2, long j3);

    public final void l0(a2r a2rVar) {
        this.z = a2rVar;
    }

    public final int m() {
        return this.w.size();
    }

    public abstract void m0(long j, long j2);

    public ArrayList n() {
        ArrayList arrayList;
        synchronized (this.w) {
            arrayList = new ArrayList(this.w);
        }
        return arrayList;
    }

    public abstract void n0(int i, long j);

    public abstract void o(VideoSimpleItem videoSimpleItem);

    public final boolean o0() {
        if (!this.v || !u7e.y(this.f)) {
            return false;
        }
        g0();
        return true;
    }

    public abstract void p(VideoSimpleItem videoSimpleItem);

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:28:0x0006, B:11:0x0040, B:12:0x004b, B:25:0x0046, B:5:0x0013, B:7:0x0017, B:9:0x001f, B:26:0x0039), top: B:27:0x0006 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[Catch: all -> 0x0011, TryCatch #0 {all -> 0x0011, blocks: (B:28:0x0006, B:11:0x0040, B:12:0x004b, B:25:0x0046, B:5:0x0013, B:7:0x0017, B:9:0x001f, B:26:0x0039), top: B:27:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void p0(boolean z2, List list, boolean z3, boolean z4) {
        synchronized (this.w) {
            if (!z2) {
                try {
                    if (FeedbackRefreshManagerKt.z().x()) {
                    }
                    if (z4) {
                        this.w.addAll(list);
                    } else {
                        this.w.addAll(0, list);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            int i = this.y;
            if (i < 0 || i >= this.w.size()) {
                this.w.clear();
            } else {
                ArrayList arrayList = new ArrayList(this.w.subList(0, this.y + 1));
                this.w.clear();
                this.w.addAll(arrayList);
            }
            if (z4) {
            }
        }
        if (this.y >= 0) {
            W(this.w, z2, z3);
        } else {
            W(list, z2, z3);
        }
        this.y = -1;
    }

    protected final void q(ArrayList arrayList) {
        synchronized (this.w) {
            this.w.clear();
            this.w.addAll(0, arrayList);
        }
        ArrayList<u<T>> arrayList2 = this.f;
        if (arrayList2.isEmpty()) {
            return;
        }
        qdp.w(new r0(new ArrayList(arrayList2), arrayList));
    }

    public final boolean r() {
        return u7e.y(this.w);
    }

    public final boolean s() {
        return this.u;
    }

    public abstract boolean t();

    public boolean u() {
        return this.b;
    }

    public abstract void v(long j);

    public final void w(MediaShareFoundFragment mediaShareFoundFragment) {
        synchronized (this.c) {
            this.c.add(mediaShareFoundFragment);
        }
    }

    public final void x(u uVar) {
        ArrayList<u<T>> arrayList = this.f;
        if (arrayList.contains(uVar)) {
            return;
        }
        arrayList.add(uVar);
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

## sg/bigo/live/community/mediashare/puller/j.java
~~~java
package sg.bigo.live.community.mediashare.puller;

import androidx.annotation.CallSuper;
import com.yy.sdk.module.videocommunity.data.VideoSimpleItem;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import m.x.common.pdata.VideoPost;

/* loaded from: classes7.dex */
public abstract class j<T extends VideoPost> extends s0<T> {
    private final HashSet i = new HashSet();

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void b(long j) {
        Iterator it = this.w.iterator();
        while (it.hasNext()) {
            VideoPost videoPost = (VideoPost) it.next();
            if (videoPost != null && videoPost.z == j) {
                it.remove();
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void d0(long j) {
        Iterator it = this.w.iterator();
        while (it.hasNext()) {
            VideoPost videoPost = (VideoPost) it.next();
            if (videoPost != null && videoPost.z == j) {
                it.remove();
                T(videoPost);
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    @CallSuper
    protected void g0() {
        super.g0();
        this.i.clear();
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void i0(long j) {
        Iterator it = this.w.iterator();
        VideoPost videoPost = null;
        while (it.hasNext()) {
            VideoPost videoPost2 = (VideoPost) it.next();
            if (videoPost2 != null && videoPost2.z == j) {
                videoPost2.D = (byte) 0;
                videoPost = videoPost2;
            }
        }
        if (videoPost != null) {
            O(videoPost);
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void j0(int i, long j) {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void k0(int i, long j, long j2, long j3) {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void m0(long j, long j2) {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void n0(int i, long j) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void o(VideoSimpleItem videoSimpleItem) {
        VideoPost videoPost = (VideoPost) videoSimpleItem;
        ArrayList<T> arrayList = this.w;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((VideoPost) it.next()).z == videoPost.z) {
                return;
            }
        }
        this.i.add(Long.valueOf(videoPost.z));
        arrayList.add(0, videoPost);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void q0(List list, boolean z) {
        synchronized (this.i) {
            if (z) {
                try {
                    this.i.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                VideoPost videoPost = (VideoPost) it.next();
                if (videoPost != null) {
                    if (this.i.contains(Long.valueOf(videoPost.z))) {
                        it.remove();
                    } else {
                        this.i.add(Long.valueOf(videoPost.z));
                    }
                }
            }
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    /* renamed from: r0, reason: merged with bridge method [inline-methods] */
    public final void p(T t) {
        ArrayList<T> arrayList = this.w;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((VideoPost) it.next()).z == t.z) {
                return;
            }
        }
        this.i.add(Long.valueOf(t.z));
        arrayList.add(0, t);
        Q(0, t);
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final boolean t() {
        return false;
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void v(long j) {
    }
}

~~~

## All Java call sites of manager.video.x.W

### video/like/iyl.java
~~~java
...
                }
                jnkVar7.a(0);
            }
            w().a(message.time);
        }
        long currentTimeMillis = System.currentTimeMillis();
        mnk mnkVar4 = d;
        if (mnkVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lastRecentlyPublishTipsShowTime");
            mnkVar4 = null;
        }
        if (currentTimeMillis - mnkVar4.v() < ABSettingsConsumer.C0() * 86400000) {
            return;
        }
        jnk jnkVar8 = e;
        if (jnkVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recentlyPublishPostTipsConsecutiveDays");
        } else {
            jnkVar = jnkVar8;
        }
        if (jnkVar.v() >= ABSettingsConsumer.B0()) {
            Uid.y yVar = Uid.Companion;
            int i = (int) message.chatId;
            yVar.getClass();
            sg.bigo.live.manager.video.x.W(true, Uid.y.z(i), (byte) 0, true, 30, 0L, null, null, null, new hyl(message));
        }
    }

    public static void e(@NotNull BigoMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        boolean z2 = message.uid == yk3.z.v();
        jnk jnkVar = null;
        if (z2) {
            jnk jnkVar2 = z;
            if (jnkVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sentNumber");
                jnkVar2 = null;
            }
            jnk jnkVar3 = z;
            if (jnkVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sentNumber");
                jnkVar3 = null;
            }
            jnkVar2.a(jnkVar3.v() + 1);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(message.time);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTimeInMillis(v().v());
        Calendar calendar3 = Calendar.getInstance();
        calendar3.setTimeInMillis(v().v());
        calendar3.add(6, 1);
        Calendar calendar4 = Calendar.getInstance();
        calendar4.setTimeInMillis(x().v());
        Calendar calendar5 = Calendar.getInstance();
        calendar5.setTimeInMillis(x().v());
~~~

### video/like/piq.java
~~~java
...
    @NotNull
    protected final List<yh> Zj() {
        return this.f17442x;
    }

    @NotNull
    public final ueh<Integer> bk() {
        return this.v;
    }

    @NotNull
    public final ueh<Integer> ck() {
        return this.w;
    }

    @Override // video.like.oeb
    public final ueh dd() {
        return this.w;
    }

    @Override // video.like.xmn, video.like.yh
    public final void e9(@NotNull lh action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof miq.y) {
            sg.bigo.live.manager.video.x.W(false, this.y, (byte) 1, false, 1, 0L, null, null, null, new oiq(this));
        } else {
            if (action instanceof miq.z) {
                try {
                    zm0.c(new String[]{"follow_list_mode"}, new niq(this), this.y);
                    return;
                } catch (YYServiceUnboundException e) {
                    ssk.z("getFollowVisibility error, e is ", e, "UserProfilePageViewModel");
                    return;
                }
            }
            if (action instanceof miq.x) {
                this.w.setValue(Integer.valueOf(((miq.x) action).y()));
            } else {
                Xj(action);
            }
        }
    }
}
~~~

### sg/bigo/live/community/mediashare/puller/g0.java
~~~java
...
            if (s0 != null) {
                g0Var.l = s0.longValue();
            }
            g0Var.p0(z, posts, false, false);
            g0Var.U(posts.size(), this.f7686x, z);
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void A() {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final <R> void c(boolean z2, @Nullable R r2, @Nullable s0.b bVar) {
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    protected final void d(boolean z2, @Nullable s0.b bVar) {
        if (z2) {
            this.l = 0L;
        }
        try {
            vy7.z.getClass();
            vy7.z.u();
            sg.bigo.live.manager.video.x.W(false, this.f7685m, this.j, false, this.k, this.l, null, null, null, new z(z2, bVar));
        } catch (YYServiceUnboundException unused) {
            P(9, bVar, z2);
        }
    }

    @Override // sg.bigo.live.community.mediashare.puller.j, sg.bigo.live.community.mediashare.puller.s0
    protected final void g0() {
        super.g0();
        this.l = 0L;
        this.f7685m = rt4.z(Uid.Companion);
    }

    @Override // sg.bigo.live.community.mediashare.puller.s0
    public final void h0() {
    }

    public final void t0(@NotNull Uid uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Object[] objArr = new Object[0];
        if (uid == null) {
            throw new NullPointerException(com.google.common.base.f.x("uid can not be null", objArr));
        }
        Intrinsics.checkNotNullExpressionValue(uid, "checkNotNull(...)");
        this.f7685m = uid;
    }
}
~~~

### sg/bigo/live/community/mediashare/puller/i0.java
~~~java
...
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

### sg/bigo/live/community/mediashare/puller/e0.java
~~~java
...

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

## Smali call sites and profile-tab field initialization

### smali_classes29/video/like/iyl.smali
~~~smali
...

    if-lt v1, v2, :cond_14

    sget-object v1, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    iget-wide v2, v0, Lsg/bigo/sdk/message/datatype/BigoMessage;->chatId:J

    long-to-int v3, v2

    invoke-virtual {v1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {v3}, Lsg/bigo/live/uid/Uid$y;->z(I)Lsg/bigo/live/uid/Uid;

    move-result-object v5

    new-instance v14, Lvideo/like/hyl;

    invoke-direct {v14, v0}, Lvideo/like/hyl;-><init>(Lsg/bigo/sdk/message/datatype/BigoMessage;)V

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const/4 v4, 0x1

    const/4 v6, 0x0

    const/4 v7, 0x1

    const/16 v8, 0x1e

    const/4 v12, 0x0

    const/4 v13, 0x0

    invoke-static/range {v4 .. v14}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V

    :cond_14
    return-void
.end method

.method public static e(Lsg/bigo/sdk/message/datatype/BigoMessage;)V
    .locals 18
    .param p0    # Lsg/bigo/sdk/message/datatype/BigoMessage;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    move-object/from16 v0, p0

    const-string v1, "message"

    invoke-static {v0, v1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    iget v1, v0, Lsg/bigo/sdk/message/datatype/BigoMessage;->uid:I

    invoke-static {}, Lvideo/like/yk3$z;->v()I

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne v1, v2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v2, "sentNumber"

    const/4 v5, 0x0

    if-eqz v1, :cond_3

~~~

### smali_classes3/sg/bigo/live/manager/video/x$l.smali
~~~smali
...
.class final Lsg/bigo/live/manager/video/x$l;
.super Lvideo/like/u4m;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lvideo/like/u4m<",
        "Lvideo/like/u9j;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic val$listener:Lvideo/like/b0d;

.field final synthetic val$needFastResponse:Z

.field final synthetic val$req:Lvideo/like/t9j;

.field final synthetic val$startTs:J


# direct methods
.method constructor <init>(Lvideo/like/b0d;Lvideo/like/t9j;ZJ)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/manager/video/x$l;->val$listener:Lvideo/like/b0d;

    iput-object p2, p0, Lsg/bigo/live/manager/video/x$l;->val$req:Lvideo/like/t9j;

    iput-boolean p3, p0, Lsg/bigo/live/manager/video/x$l;->val$needFastResponse:Z

    iput-wide p4, p0, Lsg/bigo/live/manager/video/x$l;->val$startTs:J

    invoke-direct {p0}, Lvideo/like/u4m;-><init>()V

    return-void
.end method


~~~

### smali_classes6/video/like/piq.smali
~~~smali
...
    .param p1    # Lvideo/like/lh;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "action"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    instance-of v0, p1, Lvideo/like/miq$y;

    if-eqz v0, :cond_0

    new-instance v11, Lvideo/like/oiq;

    invoke-direct {v11, p0}, Lvideo/like/oiq;-><init>(Lvideo/like/piq;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v1, 0x0

    iget-object v2, p0, Lvideo/like/piq;->y:Lsg/bigo/live/uid/Uid;

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x1

    const-wide/16 v6, 0x0

    const/4 v10, 0x0

    invoke-static/range {v1 .. v11}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V

    goto :goto_0

    :cond_0
    instance-of v0, p1, Lvideo/like/miq$z;

    if-eqz v0, :cond_1

    :try_start_0
    const-string p1, "follow_list_mode"

    filled-new-array {p1}, [Ljava/lang/String;

    move-result-object p1

    new-instance v0, Lvideo/like/niq;

    invoke-direct {v0, p0}, Lvideo/like/niq;-><init>(Lvideo/like/piq;)V

    iget-object v1, p0, Lvideo/like/piq;->y:Lsg/bigo/live/uid/Uid;

    invoke-static {p1, v0, v1}, Lvideo/like/zm0;->c([Ljava/lang/String;Lvideo/like/lwa;Lsg/bigo/live/uid/Uid;)V
    :try_end_0
    .catch Lcom/yy/iheima/outlets/YYServiceUnboundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    const-string v0, "getFollowVisibility error, e is "

    const-string v1, "UserProfilePageViewModel"

    invoke-static {v0, p1, v1}, Lvideo/like/ssk;->z(Ljava/lang/String;Lcom/yy/iheima/outlets/YYServiceUnboundException;Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    instance-of v0, p1, Lvideo/like/miq$x;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lvideo/like/piq;->w:Lvideo/like/ueh;
~~~

### smali_classes7/sg/bigo/live/community/mediashare/puller/e0.smali
~~~smali
...

.method public final v0(ZLsg/bigo/live/community/mediashare/puller/s0$b;JLvideo/like/b0d;)V
    .locals 12
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param
    .param p5    # Lvideo/like/b0d;
        .annotation build Landroidx/annotation/Nullable;
        .end annotation
    .end param

    move-object v0, p0

    :try_start_0
    iget-object v2, v0, Lsg/bigo/live/community/mediashare/puller/e0;->k:Lsg/bigo/live/uid/Uid;

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v3, 0x1

    const/16 v5, 0x1e

    const/4 v1, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    move-wide v6, p3

    move-object/from16 v11, p5

    invoke-static/range {v1 .. v11}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
    :try_end_0
    .catch Lcom/yy/iheima/outlets/YYServiceUnboundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/16 v1, 0x9

    move v2, p1

    move-object v3, p2

    invoke-virtual {p0, v1, p2, p1}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    :goto_0
    return-void
.end method

.method public final w0(Lvideo/like/oeg;)V
    .locals 0

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/e0;->l:Lvideo/like/oeg;

    return-void
.end method

.method public final x0(Lsg/bigo/live/uid/Uid;)V
    .locals 1
    .param p1    # Lsg/bigo/live/uid/Uid;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "uid can not be null"

    invoke-static {p1, v0}, Lvideo/like/gh6;->f(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/e0;->k:Lsg/bigo/live/uid/Uid;

    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/puller/i0.smali
~~~smali
...

    goto :goto_5

    :cond_6
    const/4 v10, 0x0

    :goto_5
    iget-object v11, v8, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    iget-boolean v13, v8, Lsg/bigo/live/community/mediashare/puller/i0;->l:Z

    iget-object v12, v8, Lsg/bigo/live/community/mediashare/puller/i0;->s:Ljava/lang/String;

    new-instance v20, Lsg/bigo/live/community/mediashare/puller/i0$z;

    move-object/from16 v0, v20

    move-object/from16 v1, p0

    move/from16 v3, p1

    move-object/from16 v4, p2

    move-wide v6, v15

    invoke-direct/range {v0 .. v7}, Lsg/bigo/live/community/mediashare/puller/i0$z;-><init>(Lsg/bigo/live/community/mediashare/puller/i0;ZZLsg/bigo/live/community/mediashare/puller/s0$b;ZJ)V

    const/4 v0, 0x0

    move-object v1, v12

    move v12, v0

    move-object/from16 v19, v1

    invoke-static/range {v10 .. v20}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_6

    :catch_0
    const/16 v0, 0x9

    move-object/from16 v1, p2

    invoke-virtual {v8, v0, v1, v9}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    :goto_6
    return-void
.end method

.method protected final g0()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/puller/j;->g0()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->j:J

    invoke-static {}, Lsg/bigo/live/uid/Uid;->invalidUid()Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/i0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public final h0()V
    .locals 0

    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/puller/g0$z.smali
~~~smali
...
.class public final Lsg/bigo/live/community/mediashare/puller/g0$z;
.super Ljava/lang/Object;

# interfaces
.implements Lvideo/like/b0d;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lsg/bigo/live/community/mediashare/puller/g0;->d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic x:Lsg/bigo/live/community/mediashare/puller/s0$b;

.field final synthetic y:Z

.field final synthetic z:Lsg/bigo/live/community/mediashare/puller/g0;


# direct methods
.method constructor <init>(Lsg/bigo/live/community/mediashare/puller/g0;ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->z:Lsg/bigo/live/community/mediashare/puller/g0;

    iput-boolean p2, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->y:Z

    iput-object p3, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->x:Lsg/bigo/live/community/mediashare/puller/s0$b;

    return-void
.end method


# virtual methods
.method public final y(I)V
    .locals 3

    iget-object v0, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->x:Lsg/bigo/live/community/mediashare/puller/s0$b;

    iget-boolean v1, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->y:Z

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->z:Lsg/bigo/live/community/mediashare/puller/g0;

    invoke-virtual {v2, p1, v0, v1}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    return-void
.end method

.method public final z(BLjava/util/ArrayList;Ljava/util/HashMap;)V
    .locals 5
    .param p2    # Ljava/util/ArrayList;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param
    .param p3    # Ljava/util/HashMap;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string p1, "posts"

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "otherVal"

    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->z:Lsg/bigo/live/community/mediashare/puller/g0;

    iget-boolean v0, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->y:Z

    invoke-virtual {p1, p2, v0}, Lsg/bigo/live/community/mediashare/puller/j;->q0(Ljava/util/List;Z)V

    invoke-static {p2}, Lvideo/like/u7e;->y(Ljava/util/Collection;)Z

    move-result v1

    const/4 v2, 0x1

    if-nez v1, :cond_0

    invoke-static {v2, p2}, Lvideo/like/ll2;->z(ILjava/util/ArrayList;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lm/x/common/pdata/VideoPost;

    iget-wide v3, v1, Lm/x/common/pdata/VideoPost;->z:J

    invoke-static {p1, v3, v4}, Lsg/bigo/live/community/mediashare/puller/g0;->s0(Lsg/bigo/live/community/mediashare/puller/g0;J)V

    :cond_0
    const-string v1, "is_end"

    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    const-string v3, "1"

    invoke-static {v3, v1}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    xor-int/2addr v1, v2

    iput-boolean v1, p1, Lsg/bigo/live/community/mediashare/puller/s0;->b:Z

    const-string v1, "next_postid"

    invoke-virtual {p3, v1}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, Ljava/lang/String;

    if-eqz p3, :cond_1

    invoke-static {p3}, Lkotlin/text/StringsKt;->s0(Ljava/lang/String;)Ljava/lang/Long;

    move-result-object p3

    goto :goto_0

    :cond_1
    const/4 p3, 0x0

    :goto_0
    if-eqz p3, :cond_2

    invoke-virtual {p3}, Ljava/lang/Long;->longValue()J

    move-result-wide v1

    invoke-static {p1, v1, v2}, Lsg/bigo/live/community/mediashare/puller/g0;->s0(Lsg/bigo/live/community/mediashare/puller/g0;J)V

    :cond_2
    const/4 p3, 0x0

    invoke-virtual {p1, v0, p2, p3, p3}, Lsg/bigo/live/community/mediashare/puller/s0;->p0(ZLjava/util/List;ZZ)V

    iget-object p3, p0, Lsg/bigo/live/community/mediashare/puller/g0$z;->x:Lsg/bigo/live/community/mediashare/puller/s0$b;

    invoke-virtual {p2}, Ljava/util/ArrayList;->size()I

    move-result p2

    invoke-virtual {p1, p2, p3, v0}, Lsg/bigo/live/community/mediashare/puller/s0;->U(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    return-void
.end method
~~~

### smali_classes7/sg/bigo/live/community/mediashare/puller/g0.smali
~~~smali
...
.class public final Lsg/bigo/live/community/mediashare/puller/g0;
.super Lsg/bigo/live/community/mediashare/puller/j;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lsg/bigo/live/community/mediashare/puller/j<",
        "Lm/x/common/pdata/VideoPost;",
        ">;"
    }
.end annotation


# instance fields
.field private j:B

.field private k:I

.field private l:J

.field private m:Lsg/bigo/live/uid/Uid;
    .annotation build Lorg/jetbrains/annotations/NotNull;
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Lsg/bigo/live/community/mediashare/puller/j;-><init>()V

    const/4 v0, 0x2

    iput-byte v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->j:B

    const/16 v0, 0x1e

    iput v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->k:I

    sget-object v0, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    invoke-static {v0}, Lvideo/like/rt4;->z(Lsg/bigo/live/uid/Uid$y;)Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public static final synthetic s0(Lsg/bigo/live/community/mediashare/puller/g0;J)V
    .locals 0

    iput-wide p1, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    return-void
.end method


# virtual methods
.method public final A()V
    .locals 0

    return-void
.end method

.method protected final c(ZLjava/lang/Object;Lsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 0
    .param p2    # Ljava/lang/Object;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .param p3    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(ZTR;",
            "Lsg/bigo/live/community/mediashare/puller/s0$b;",
            ")V"
        }
    .end annotation

    return-void
.end method

.method protected final d(ZLsg/bigo/live/community/mediashare/puller/s0$b;)V
    .locals 12
    .param p2    # Lsg/bigo/live/community/mediashare/puller/s0$b;
        .annotation build Lorg/jetbrains/annotations/Nullable;
        .end annotation
    .end param

    if-eqz p1, :cond_0

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    :cond_0
    :try_start_0
    sget-object v0, Lvideo/like/vy7;->z:Lvideo/like/vy7$z;

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    invoke-static {}, Lvideo/like/vy7$z;->u()V

    iget-object v2, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    iget-byte v3, p0, Lsg/bigo/live/community/mediashare/puller/g0;->j:B

    iget v5, p0, Lsg/bigo/live/community/mediashare/puller/g0;->k:I

    iget-wide v6, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    new-instance v11, Lsg/bigo/live/community/mediashare/puller/g0$z;

    invoke-direct {v11, p0, p1, p2}, Lsg/bigo/live/community/mediashare/puller/g0$z;-><init>(Lsg/bigo/live/community/mediashare/puller/g0;ZLsg/bigo/live/community/mediashare/puller/s0$b;)V

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v1, 0x0

    const/4 v10, 0x0

    const/4 v4, 0x0

    invoke-static/range {v1 .. v11}, Lsg/bigo/live/manager/video/x;->W(ZLsg/bigo/live/uid/Uid;BZIJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lvideo/like/b0d;)V
    :try_end_0
    .catch Lcom/yy/iheima/outlets/YYServiceUnboundException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    const/16 v0, 0x9

    invoke-virtual {p0, v0, p2, p1}, Lsg/bigo/live/community/mediashare/puller/s0;->P(ILsg/bigo/live/community/mediashare/puller/s0$b;Z)V

    :goto_0
    return-void
.end method

.method protected final g0()V
    .locals 2

    invoke-super {p0}, Lsg/bigo/live/community/mediashare/puller/j;->g0()V

    const-wide/16 v0, 0x0

    iput-wide v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->l:J

    sget-object v0, Lsg/bigo/live/uid/Uid;->Companion:Lsg/bigo/live/uid/Uid$y;

    invoke-static {v0}, Lvideo/like/rt4;->z(Lsg/bigo/live/uid/Uid$y;)Lsg/bigo/live/uid/Uid;

    move-result-object v0

    iput-object v0, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    return-void
.end method

.method public final h0()V
    .locals 0

    return-void
.end method

.method public final t0(Lsg/bigo/live/uid/Uid;)V
    .locals 2
    .param p1    # Lsg/bigo/live/uid/Uid;
        .annotation build Lorg/jetbrains/annotations/NotNull;
        .end annotation
    .end param

    const-string v0, "uid"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/Object;

    if-eqz p1, :cond_0

    const-string v0, "checkNotNull(...)"

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lsg/bigo/live/community/mediashare/puller/g0;->m:Lsg/bigo/live/uid/Uid;

    return-void

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v1, "uid can not be null"

    invoke-static {v1, v0}, Lcom/google/common/base/f;->x(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
~~~

## Export coverage

Focused Java classes found: 8
