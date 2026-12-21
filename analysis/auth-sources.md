# Likee authentication source extraction

Classes matched: 74

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.p007ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.gn4;

@gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {606}, m = "checkPinCodeForLogin")
@Metadata
/* loaded from: /tmp/dex/classes28.dex */
final class FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    short S$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlashCallVerifyViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1> continuation) {
        super(continuation);
        this.this$0 = flashCallVerifyViewModelImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
        return this.this$0.m8746ik(null, (short) 0, null, this);
    }
}

~~~

## sg/bigo/maillogin/bind/AbstractC5283z.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.bind;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EmailBusinessType;
import video.like.lh;

/* renamed from: sg.bigo.maillogin.bind.z */
/* loaded from: /tmp/dex/classes13.dex */
public abstract class AbstractC5283z extends lh {

    /* renamed from: sg.bigo.maillogin.bind.z$y */
    public static final class y extends AbstractC5283z {

        /* renamed from: y */
        @NotNull
        private final String f14180y;

        /* renamed from: z */
        @NotNull
        private final EmailBusinessType f14181z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull EmailBusinessType emailBusinessType, @NotNull String str) {
            super("getMailPinCode", null);
            Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
            Intrinsics.checkNotNullParameter(str, "email");
            this.f14181z = emailBusinessType;
            this.f14180y = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof y)) {
                return false;
            }
            y yVar = (y) obj;
            return this.f14181z == yVar.f14181z && Intrinsics.areEqual(this.f14180y, yVar.f14180y);
        }

        public final int hashCode() {
            return (this.f14181z.hashCode() * 31) + this.f14180y.hashCode();
        }

        @NotNull
        public final String toString() {
            return "GetPinCodeAction(businessType=" + this.f14181z + ", email=" + this.f14180y + ")";
        }

        @NotNull
        /* renamed from: x */
        public final String m14580x() {
            return this.f14180y;
        }

        @NotNull
        /* renamed from: y */
        public final EmailBusinessType m14581y() {
            return this.f14181z;
        }
    }

    /* renamed from: sg.bigo.maillogin.bind.z$z */
    public static final class z extends AbstractC5283z {

        /* renamed from: v */
        @Nullable
        private final String f14182v;

        /* renamed from: w */
        @Nullable
        private final String f14183w;

        /* renamed from: x */
        @NotNull
        private final String f14184x;

        /* renamed from: y */
        @NotNull
        private final String f14185y;

        /* renamed from: z */
        @NotNull
        private final EmailBusinessType f14186z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull EmailBusinessType emailBusinessType, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
            super("bind", null);
            Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
            Intrinsics.checkNotNullParameter(str, "email");
            Intrinsics.checkNotNullParameter(str2, "pinCode");
            this.f14186z = emailBusinessType;
            this.f14185y = str;
            this.f14184x = str2;
            this.f14183w = str3;
            this.f14182v = str4;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof z)) {
                return false;
            }
            z zVar = (z) obj;
            return this.f14186z == zVar.f14186z && Intrinsics.areEqual(this.f14185y, zVar.f14185y) && Intrinsics.areEqual(this.f14184x, zVar.f14184x) && Intrinsics.areEqual(this.f14183w, zVar.f14183w) && Intrinsics.areEqual(this.f14182v, zVar.f14182v);
        }

        public final int hashCode() {
            int iHashCode = ((((this.f14186z.hashCode() * 31) + this.f14185y.hashCode()) * 31) + this.f14184x.hashCode()) * 31;
            String str = this.f14183w;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f14182v;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "BindAction(businessType=" + this.f14186z + ", email=" + this.f14185y + ", pinCode=" + this.f14184x + ", prevEmail=" + this.f14183w + ", pinCodeCookie=" + this.f14182v + ")";
        }

        @Nullable
        /* renamed from: u */
        public final String m14582u() {
            return this.f14183w;
        }

        @Nullable
        /* renamed from: v */
        public final String m14583v() {
            return this.f14182v;
        }

        @NotNull
        /* renamed from: w */
        public final String m14584w() {
            return this.f14184x;
        }

        @NotNull
        /* renamed from: x */
        public final String m14585x() {
            return this.f14185y;
        }

        @NotNull
        /* renamed from: y */
        public final EmailBusinessType m14586y() {
            return this.f14186z;
        }
    }

    public AbstractC5283z(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("/mailBind/" + str);
    }
}

~~~

## sg/bigo/maillogin/bind/C5276a.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie

~~~java
package sg.bigo.maillogin.bind;

import android.os.IBinder;
import java.util.HashMap;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EmailBusinessType;
import video.like.dqa;
import video.like.v5m;

/* renamed from: sg.bigo.maillogin.bind.a */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5276a implements dqa {

    /* renamed from: x */
    final /* synthetic */ String f14165x;

    /* renamed from: y */
    final /* synthetic */ EmailBusinessType f14166y;

    /* renamed from: z */
    final /* synthetic */ C5279v f14167z;

    C5276a(C5279v c5279v, EmailBusinessType emailBusinessType, String str) {
        this.f14167z = c5279v;
        this.f14166y = emailBusinessType;
        this.f14165x = str;
    }

    /* renamed from: T0 */
    public final void m14569T0(int i) {
        this.f14167z.m14578ck().b(new v5m(this.f14166y, false, i, this.f14165x, null, 16, null));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: d3 */
    public final void m14570d3(int i, @Nullable HashMap map) {
        this.f14167z.m14578ck().b(new v5m(this.f14166y, true, i, this.f14165x, null, 16, null));
    }
}

~~~

## sg/bigo/maillogin/bind/C5278u.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie

~~~java
package sg.bigo.maillogin.bind;

import android.os.IBinder;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EmailBusinessType;
import video.like.o7b;
import video.like.v5m;

/* renamed from: sg.bigo.maillogin.bind.u */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5278u implements o7b {

    /* renamed from: w */
    final /* synthetic */ String f14170w;

    /* renamed from: x */
    final /* synthetic */ String f14171x;

    /* renamed from: y */
    final /* synthetic */ EmailBusinessType f14172y;

    /* renamed from: z */
    final /* synthetic */ C5279v f14173z;

    C5278u(C5279v c5279v, EmailBusinessType emailBusinessType, String str, String str2) {
        this.f14173z = c5279v;
        this.f14172y = emailBusinessType;
        this.f14171x = str;
        this.f14170w = str2;
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    public final void onOpFailed(int i) {
        this.f14173z.m14577bk().b(new v5m(this.f14172y, false, i, this.f14171x, this.f14170w));
    }

    /* renamed from: w */
    public final void m14573w() {
        this.f14173z.m14577bk().b(new v5m(this.f14172y, true, 0, this.f14171x, this.f14170w));
    }
}

~~~

## sg/bigo/maillogin/bind/C5279v.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie

~~~java
package sg.bigo.maillogin.bind;

import android.os.RemoteException;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.maillogin.bind.AbstractC5283z;
import video.like.bmk;
import video.like.ki3;
import video.like.ktd;
import video.like.kvd;
import video.like.lh;
import video.like.mba;
import video.like.v5m;
import video.like.vbs;
import video.like.yh;
import video.like.z8m;

/* renamed from: sg.bigo.maillogin.bind.v */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5279v extends ki3<Object> {

    /* renamed from: v */
    @NotNull
    public static final z f14174v = new z(null);

    /* renamed from: y */
    @NotNull
    private final EmptyList f14177y = EmptyList.INSTANCE;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<v5m> f14176x = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<v5m> f14175w = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: sg.bigo.maillogin.bind.v$z */
    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: ak */
    public static final void m14574ak(C5279v c5279v, EmailBusinessType emailBusinessType, String str) {
        Object obj;
        c5279v.getClass();
        try {
            Result.z zVar = Result.Companion;
            ktd.x(str, emailBusinessType.getValue(), new C5276a(c5279v, emailBusinessType, str));
            obj = Result.constructor-impl(Unit.z);
        } catch (Throwable th) {
            Result.z zVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.u.z(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            c5279v.f14176x.b(new v5m(emailBusinessType, false, 13, str, null, 16, null));
        }
    }

    /* renamed from: Xj */
    public final void m14575Xj(@NotNull lh lhVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(lhVar, "action");
        super.Xj(lhVar);
        if (lhVar instanceof AbstractC5283z.y) {
            AbstractC5283z.y yVar = (AbstractC5283z.y) lhVar;
            bmk.z(yVar.m14580x(), new C5277b(this, yVar));
            return;
        }
        if (lhVar instanceof AbstractC5283z.z) {
            AbstractC5283z.z zVar = (AbstractC5283z.z) lhVar;
            EmailBusinessType emailBusinessTypeM14586y = zVar.m14586y();
            String strM14585x = zVar.m14585x();
            String strM14584w = zVar.m14584w();
            String strM14582u = zVar.m14582u();
            String strM14583v = zVar.m14583v();
            try {
                Result.z zVar2 = Result.Companion;
                byte value = emailBusinessTypeM14586y.getValue();
                C5278u c5278u = new C5278u(this, emailBusinessTypeM14586y, strM14585x, strM14584w);
                mba mbaVarA = vbs.A();
                boolean z2 = false;
                if (mbaVarA == null) {
                    kvd.Q(9, c5278u, false);
                } else {
                    try {
                        mbaVarA.cd(strM14585x, strM14584w, strM14582u, strM14583v, value, new z8m(c5278u));
                        z2 = true;
                    } catch (RemoteException unused) {
                        kvd.Q(9, c5278u, false);
                    }
                }
                obj = Result.constructor-impl(Boolean.valueOf(z2));
            } catch (Throwable th) {
                Result.z zVar3 = Result.Companion;
                obj = Result.constructor-impl(kotlin.u.z(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                this.f14175w.b(new v5m(emailBusinessTypeM14586y, false, 13, strM14585x, strM14584w));
            }
        }
    }

    @NotNull
    /* renamed from: Zj */
    protected final List<yh> m14576Zj() {
        return this.f14177y;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<v5m> m14577bk() {
        return this.f14175w;
    }

    @NotNull
    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w<v5m> m14578ck() {
        return this.f14176x;
    }
}

~~~

## sg/bigo/maillogin/bind/MailBindActivity.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.bind;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.appcompat.widget.Toolbar;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import com.p002o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.p007ss.android.ttvecamera.TECameraResult;
import com.yy.iheima.login.BaseLoginActivity;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.widget.SmsVerifyButton;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailBindEntrance;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.live.config.CloudSettingsConsumer;
import sg.bigo.live.login.EmailSuffixView;
import sg.bigo.live.setting.SimplifyPwSettingActivity;
import sg.bigo.maillogin.bind.AbstractC5283z;
import sg.bigo.maillogin.bind.MailBindActivity;
import video.like.c8m;
import video.like.d6n;
import video.like.df;
import video.like.g1i;
import video.like.g3d;
import video.like.gn0;
import video.like.h9k;
import video.like.ixf;
import video.like.lvf;
import video.like.o6k;
import video.like.p6m;
import video.like.pkp;
import video.like.qdp;
import video.like.v5m;
import video.like.xmn;
import video.like.yk3;

@Metadata
@SourceDebugExtension({"SMAP\nMailBindActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MailBindActivity.kt\nsg/bigo/maillogin/bind/MailBindActivity\n+ 2 Strings.kt\nkotlin/text/StringsKt__StringsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,596:1\n107#2:597\n79#2,22:598\n372#3,7:620\n215#4,2:627\n*S KotlinDebug\n*F\n+ 1 MailBindActivity.kt\nsg/bigo/maillogin/bind/MailBindActivity\n*L\n393#1:597\n393#1:598,22\n518#1:620,7\n566#1:627,2\n*E\n"})
/* loaded from: /tmp/dex/classes13.dex */
public final class MailBindActivity extends BaseLoginActivity implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: s0 */
    public static final /* synthetic */ int f14150s0 = 0;

    /* renamed from: g0 */
    private ixf f14151g0;

    /* renamed from: j0 */
    private EMailBindEntrance f14154j0;

    /* renamed from: k0 */
    private int f14155k0;

    /* renamed from: m0 */
    private Runnable f14157m0;

    /* renamed from: n0 */
    @Nullable
    private InputMethodManager f14158n0;

    /* renamed from: p0 */
    private C5279v f14160p0;

    /* renamed from: h0 */
    @Nullable
    private String f14152h0 = "";

    /* renamed from: i0 */
    @Nullable
    private String f14153i0 = "";

    /* renamed from: l0 */
    @Nullable
    private String f14156l0 = "";

    /* renamed from: o0 */
    @NotNull
    private final LinkedHashMap f14159o0 = new LinkedHashMap();

    /* renamed from: q0 */
    @NotNull
    private final C5273x f14161q0 = new C5273x();

    /* renamed from: r0 */
    @NotNull
    private final Runnable f14162r0 = new Runnable() { // from class: video.like.kvf
        @Override // java.lang.Runnable
        public final void run() {
            MailBindActivity.m14557pj(this.f19316z);
        }
    };

    /* renamed from: sg.bigo.maillogin.bind.MailBindActivity$x */
    public static final class C5273x implements h9k.y {
        C5273x() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Activity, android.content.Context, sg.bigo.maillogin.bind.MailBindActivity] */
        public final void onFinish() {
            ?? r1 = MailBindActivity.this;
            String string = r1.getString(2131894264);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            r1.m14551Aj(string);
            ixf ixfVar = ((MailBindActivity) r1).f14151g0;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            sg.bigo.live.login.b.L(ixfVar.f18477w, (Activity) r1);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, sg.bigo.maillogin.bind.MailBindActivity] */
        public final void onRemainTime(int i) {
            ?? r2 = MailBindActivity.this;
            ixf ixfVar = ((MailBindActivity) r2).f14151g0;
            ixf ixfVar2 = null;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            ixfVar.f18477w.setEnabled(false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = r2.getString(2131891371);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ixf ixfVar3 = ((MailBindActivity) r2).f14151g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar3 = null;
            }
            ixfVar3.f18477w.setText(str);
            ixf ixfVar4 = ((MailBindActivity) r2).f14151g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar4;
            }
            ixfVar2.f18477w.setTextSize(2, 12.0f);
        }
    }

    /* renamed from: sg.bigo.maillogin.bind.MailBindActivity$y */
    public /* synthetic */ class C5274y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f14164z;

        static {
            int[] iArr = new int[EMailBindEntrance.values().length];
            try {
                iArr[EMailBindEntrance.BIND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f14164z = iArr;
        }
    }

    /* renamed from: sg.bigo.maillogin.bind.MailBindActivity$z */
    public static final class C5275z {
        public C5275z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5275z(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aj */
    public final void m14551Aj(String str) {
        ixf ixfVar = this.f14151g0;
        ixf ixfVar2 = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f18477w.setEnabled(true);
        ixf ixfVar3 = this.f14151g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        ixfVar3.f18477w.setText(str);
        ixf ixfVar4 = this.f14151g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar2 = ixfVar4;
        }
        ixfVar2.f18477w.setTextSize(2, 15.0f);
    }

    /* renamed from: Bj */
    private final void m14552Bj(boolean z) {
        ixf ixfVar = this.f14151g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f18472g.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Cj */
    private final void m14553Cj(boolean z) {
        h9k h9kVar;
        String string = getString(2131890662);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m14551Aj(string);
        String str = this.f14156l0;
        if (str == null || (h9kVar = (h9k) this.f14159o0.get(str)) == null) {
            return;
        }
        h9kVar.d((h9k.y) null);
        h9kVar.w();
        if (z) {
            h9kVar.c(PinCodeType.UNKNOWN);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: mj */
    public static void m14554mj(MailBindActivity mailBindActivity, v5m v5mVar) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        Intrinsics.checkNotNullParameter(v5mVar, "it");
        String strM21064x = v5mVar.m21064x();
        mailBindActivity.S0();
        ixf ixfVar = null;
        if (v5mVar.m21062v()) {
            o6k.m(TECameraResult.Info.TET_CAMERA_START_PREVIEW_DONE, mailBindActivity.f14155k0);
            ixf ixfVar2 = mailBindActivity.f14151g0;
            if (ixfVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar2;
            }
            ixfVar.f18469c.setText("");
            qdp.v(mailBindActivity.f14162r0, 200L);
            pkp.w(mailBindActivity.getResources().getString(2131891370, strM21064x), 1);
            return;
        }
        int iM21065y = v5mVar.m21065y();
        if (iM21065y == 409) {
            mailBindActivity.Qi(0, 2131892527, (MaterialDialog.a) null);
            mailBindActivity.m14553Cj(true);
        } else if (iM21065y != 522) {
            String strZ = p6m.z(v5mVar.m21065y(), mailBindActivity);
            Intrinsics.checkNotNullExpressionValue(strZ, "error2String(...)");
            mailBindActivity.Ui(0, strZ, (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            if (v5mVar.m21065y() == 422) {
                mailBindActivity.m14552Bj(true);
            }
            mailBindActivity.m14553Cj(true);
        } else {
            String string = mailBindActivity.getString(2131891370, strM21064x);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pkp.w(string, 1);
        }
        o6k.o(mailBindActivity.f14155k0, v5mVar.m21065y());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: nj */
    public static void m14555nj(MailBindActivity mailBindActivity, v5m v5mVar) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        Intrinsics.checkNotNullParameter(v5mVar, "it");
        mailBindActivity.S0();
        int iA = 0;
        if (!v5mVar.m21062v()) {
            int iM21065y = v5mVar.m21065y();
            if (iM21065y != 409) {
                String strZ = p6m.z(iM21065y, mailBindActivity);
                Intrinsics.checkNotNullExpressionValue(strZ, "error2String(...)");
                pkp.w(strZ, 0);
            }
            if (iM21065y == 409) {
                mailBindActivity.Qi(0, 2131892527, (MaterialDialog.a) null);
            } else if (iM21065y == 524) {
                mailBindActivity.m14553Cj(false);
            }
            o6k.n(mailBindActivity.f14155k0, iM21065y);
            return;
        }
        o6k.m(TECameraResult.Info.TET_CAMERA_HDR_PROFILES, mailBindActivity.f14155k0);
        try {
            Result.z zVar = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(yk3.K(v5mVar.m21064x())));
        } catch (Throwable th) {
            Result.z zVar2 = Result.Companion;
            Result.constructor-impl(kotlin.u.z(th));
        }
        mailBindActivity.m14553Cj(false);
        C5279v.f14174v.getClass();
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
        }
        d6n.x(gn0.w(), iA, new C5280w());
        mailBindActivity.finish();
        sg.bigo.core.eventbus.z.y().w((Bundle) null, "bind_email_success");
        if (df.x()) {
            return;
        }
        SimplifyPwSettingActivity.z.x(SimplifyPwSettingActivity.l0, mailBindActivity, 13, v5mVar.m21064x(), v5mVar.m21066z(), v5mVar.m21063w());
    }

    /* renamed from: oj */
    public static void m14556oj(MailBindActivity mailBindActivity) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        ixf ixfVar = mailBindActivity.f14151g0;
        ixf ixfVar2 = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        EditText editText = ixfVar.f18468b;
        ixf ixfVar3 = mailBindActivity.f14151g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        editText.setSelection(ixfVar3.f18468b.getText().length());
        ixf ixfVar4 = mailBindActivity.f14151g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar2 = ixfVar4;
        }
        ixfVar2.f18468b.requestFocus();
        InputMethodManager inputMethodManager = mailBindActivity.f14158n0;
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(1, 0);
        }
    }

    /* renamed from: pj */
    public static void m14557pj(MailBindActivity mailBindActivity) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        if (mailBindActivity.
~~~

## sg/bigo/maillogin/pwdLogin/AbstractC5312w.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.pwdLogin;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import video.like.i0k;
import video.like.lh;
import video.like.r29;
import video.like.t6m;
import video.like.u29;

/* renamed from: sg.bigo.maillogin.pwdLogin.w */
/* loaded from: /tmp/dex/classes13.dex */
public abstract class AbstractC5312w extends lh {

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$a */
    public static final class a extends AbstractC5312w {

        /* renamed from: z */
        @NotNull
        private final r29 f14228z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull r29 r29Var) {
            super("GoToForgetPasswordPage/" + r29Var.m19959y(), null);
            Intrinsics.checkNotNullParameter(r29Var, "params");
            this.f14228z = r29Var;
        }

        @NotNull
        /* renamed from: y */
        public final r29 m14653y() {
            return this.f14228z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$b */
    public static final class b extends AbstractC5312w {

        /* renamed from: z */
        @NotNull
        private final i0k f14229z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull i0k i0kVar) {
            super("TryPasswordLogin", null);
            Intrinsics.checkNotNullParameter(i0kVar, "params");
            this.f14229z = i0kVar;
        }

        @NotNull
        /* renamed from: y */
        public final i0k m14654y() {
            return this.f14229z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$u */
    public static final class u extends AbstractC5312w {

        /* renamed from: z */
        @NotNull
        private final r29 f14230z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull r29 r29Var) {
            super("GetPinCodeAndGotoVerifyPage/" + r29Var.m19959y(), null);
            Intrinsics.checkNotNullParameter(r29Var, "params");
            this.f14230z = r29Var;
        }

        @NotNull
        /* renamed from: y */
        public final r29 m14655y() {
            return this.f14230z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$v */
    public static final class v extends AbstractC5312w {
        public v() {
            super("TryExitPasswordLoginPage", null);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$w */
    public static final class w extends AbstractC5312w {
        public w() {
            super("TryExitForgetPasswordPage", null);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$x */
    public static final class x extends AbstractC5312w {

        /* renamed from: z */
        @NotNull
        private final r29 f14231z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(@NotNull r29 r29Var) {
            super("GotoVerifyPage/" + r29Var.m19959y(), null);
            Intrinsics.checkNotNullParameter(r29Var, "params");
            this.f14231z = r29Var;
        }

        @NotNull
        /* renamed from: y */
        public final r29 m14656y() {
            return this.f14231z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$y */
    public static final class y extends AbstractC5312w {

        /* renamed from: z */
        @NotNull
        private final u29 f14232z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull u29 u29Var) {
            super("ForgetPasswordPageSendPincode", null);
            Intrinsics.checkNotNullParameter(u29Var, "params");
            this.f14232z = u29Var;
        }

        @NotNull
        /* renamed from: y */
        public final u29 m14657y() {
            return this.f14232z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$z */
    public static final class z extends AbstractC5312w {

        /* renamed from: z */
        @NotNull
        private final t6m f14233z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull t6m t6mVar) {
            super("ForgetPasswordPageResetPassWord", null);
            Intrinsics.checkNotNullParameter(t6mVar, "params");
            this.f14233z = t6mVar;
        }

        @NotNull
        /* renamed from: y */
        public final t6m m14658y() {
            return this.f14233z;
        }
    }

    public AbstractC5312w(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("MailPasswordLoginActions/" + str);
    }
}

~~~

## sg/bigo/maillogin/pwdLogin/C5310u.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package sg.bigo.maillogin.pwdLogin;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.proto.lbs.LoginLbsAuthType;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.arch.mvvm.PublishData;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.maillogin.pwdLogin.AbstractC5312w;
import video.like.d9n;
import video.like.dqa;
import video.like.h0k;
import video.like.hra;
import video.like.hw2;
import video.like.i0k;
import video.like.iwf;
import video.like.j0k;
import video.like.ki3;
import video.like.ktd;
import video.like.kvd;
import video.like.lh;
import video.like.r29;
import video.like.rd8;
import video.like.s23;
import video.like.t19;
import video.like.vbs;
import video.like.yh;

/* renamed from: sg.bigo.maillogin.pwdLogin.u */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5310u extends ki3<j0k> implements j0k, rd8 {

    /* renamed from: b */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f14216b;

    /* renamed from: c */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r29> f14217c;

    /* renamed from: d */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r29> f14218d;

    /* renamed from: f */
    @NotNull
    private final sg.bigo.arch.mvvm.w<d9n> f14219f;

    /* renamed from: g */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f14220g;

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<h0k> f14221u;

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Boolean> f14222v;

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r29> f14223w;

    /* renamed from: x */
    @NotNull
    private final List<yh> f14224x;

    /* renamed from: y */
    private final /* synthetic */ rd8 f14225y;

    /* renamed from: sg.bigo.maillogin.pwdLogin.u$y */
    public static final class y implements dqa {

        /* renamed from: y */
        final /* synthetic */ r29 f14226y;

        y(r29 r29Var) {
            this.f14226y = r29Var;
        }

        /* renamed from: T0 */
        public final void m14649T0(int i) {
            C5310u c5310u = C5310u.this;
            c5310u.m14640hk().b(new d9n(false, null, 2, null));
            if (i == 522) {
                C5310u.m14626ak(c5310u, this.f14226y);
            } else {
                c5310u.m14641ik().b(Integer.valueOf(i));
            }
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* renamed from: d3 */
        public final void m14650d3(int i, @Nullable HashMap map) {
            C5310u c5310u = C5310u.this;
            c5310u.m14640hk().b(new d9n(false, null, 2, null));
            C5310u.m14626ak(c5310u, this.f14226y);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.u$z */
    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    public C5310u(@NotNull rd8 rd8Var) {
        Intrinsics.checkNotNullParameter(rd8Var, "forgetPasswordViewModel");
        this.f14225y = rd8Var;
        this.f14224x = CollectionsKt.S(rd8Var);
        this.f14223w = new sg.bigo.arch.mvvm.w<>();
        this.f14222v = new sg.bigo.arch.mvvm.w<>();
        this.f14221u = new sg.bigo.arch.mvvm.w<>();
        this.f14216b = new sg.bigo.arch.mvvm.w<>();
        this.f14217c = new sg.bigo.arch.mvvm.w<>();
        this.f14218d = new sg.bigo.arch.mvvm.w<>();
        this.f14219f = new sg.bigo.arch.mvvm.w<>();
        this.f14220g = new sg.bigo.arch.mvvm.w<>();
    }

    /* renamed from: ak */
    public static final void m14626ak(C5310u c5310u, r29 r29Var) {
        c5310u.f14218d.b(r29Var);
    }

    @Override // video.like.j0k
    /* renamed from: K6 */
    public final sg.bigo.arch.mvvm.w mo14627K6() {
        return this.f14216b;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: Rc */
    public final PublishData<Boolean> mo14628Rc() {
        return this.f14225y.mo14628Rc();
    }

    @Override // video.like.j0k
    /* renamed from: Sc */
    public final sg.bigo.arch.mvvm.w mo14629Sc() {
        return this.f14219f;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: Vg */
    public final PublishData<t19> mo14630Vg() {
        return this.f14225y.mo14630Vg();
    }

    /* renamed from: Xj */
    public final void m14631Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        try {
            if (lhVar instanceof AbstractC5312w.a) {
                r29 r29Var = new r29(((AbstractC5312w.a) lhVar).m14653y().m19960z(), 1, false, 4, null);
                String strM19960z = r29Var.m19960z();
                C5308a c5308a = new C5308a(this, r29Var);
                hra hraVarY = vbs.Y();
                if (hraVarY == null) {
                    kvd.z(c5308a, 9, strM19960z, 100);
                } else {
                    try {
                        hraVarY.od(strM19960z, 100, new hw2(c5308a));
                    } catch (RemoteException unused) {
                        kvd.z(c5308a, 9, strM19960z, 100);
                    }
                }
            } else {
                if (lhVar instanceof AbstractC5312w.b) {
                    i0k i0kVarM14654y = ((AbstractC5312w.b) lhVar).m14654y();
                    s23.b(i0kVarM14654y.m17327z(), LoginLbsAuthType.PASSWD.intValue(), i0kVarM14654y.m17325x(), i0kVarM14654y.m17326y(), "", new C5309b(i0kVarM14654y, this));
                    return;
                }
                if (lhVar instanceof AbstractC5312w.v) {
                    this.f14222v.b(Boolean.TRUE);
                    return;
                }
                if (!(lhVar instanceof AbstractC5312w.u)) {
                    if (lhVar instanceof AbstractC5312w.x) {
                        m14638fk(((AbstractC5312w.x) lhVar).m14656y());
                        return;
                    } else {
                        super.Xj(lhVar);
                        return;
                    }
                }
                r29 r29Var2 = new r29(((AbstractC5312w.u) lhVar).m14655y().m19960z(), 0, false, 4, null);
                String strM19960z2 = r29Var2.m19960z();
                C5308a c5308a2 = new C5308a(this, r29Var2);
                hra hraVarY2 = vbs.Y();
                if (hraVarY2 == null) {
                    kvd.z(c5308a2, 9, strM19960z2, 100);
                } else {
                    try {
                        hraVarY2.od(strM19960z2, 100, new hw2(c5308a2));
                    } catch (RemoteException unused2) {
                        kvd.z(c5308a2, 9, strM19960z2, 100);
                    }
                }
            }
        } catch (YYServiceUnboundException unused3) {
        }
    }

    @NotNull
    /* renamed from: Zj */
    protected final List<yh> m14632Zj() {
        return this.f14224x;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<Integer> m14633bk() {
        return this.f14216b;
    }

    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w m14634ck() {
        return this.f14222v;
    }

    /* renamed from: dk */
    public final sg.bigo.arch.mvvm.w m14635dk() {
        return this.f14223w;
    }

    /* renamed from: e9 */
    public final void m14636e9(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        super/*video.like.xmn*/.e9(lhVar);
    }

    @NotNull
    /* renamed from: ek */
    public final sg.bigo.arch.mvvm.w<r29> m14637ek() {
        return this.f14223w;
    }

    /* renamed from: fk */
    public final void m14638fk(@NotNull r29 r29Var) {
        Intrinsics.checkNotNullParameter(r29Var, "params");
        d9n d9nVar = new d9n(true, 2131890675);
        sg.bigo.arch.mvvm.w<d9n> wVar = this.f14219f;
        wVar.b(d9nVar);
        try {
            ktd.x(r29Var.m19960z(), (!r29Var.m19958x() ? EmailBusinessType.TYPE_REGISTER : EmailBusinessType.TYPE_LOGIN).getValue(), new y(r29Var));
        } catch (YYServiceUnboundException unused) {
            wVar.b(new d9n(false, null, 2, null));
        }
    }

    @NotNull
    /* renamed from: gk */
    public final sg.bigo.arch.mvvm.w<h0k> m14639gk() {
        return this.f14221u;
    }

    @NotNull
    /* renamed from: hk */
    public final sg.bigo.arch.mvvm.w<d9n> m14640hk() {
        return this.f14219f;
    }

    @NotNull
    /* renamed from: ik */
    public final sg.bigo.arch.mvvm.w<Integer> m14641ik() {
        return this.f14220g;
    }

    @NotNull
    /* renamed from: jk */
    public final sg.bigo.arch.mvvm.w<r29> m14642jk() {
        return this.f14217c;
    }

    @Override // video.like.j0k
    /* renamed from: kj */
    public final sg.bigo.arch.mvvm.w mo14643kj() {
        return this.f14221u;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: wa */
    public final PublishData<iwf> mo14644wa() {
        return this.f14225y.mo14644wa();
    }

    @Override // video.like.j0k
    /* renamed from: x1 */
    public final sg.bigo.arch.mvvm.w mo14645x1() {
        return this.f14220g;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: xe */
    public final PublishData<Integer> mo14646xe() {
        return this.f14225y.mo14646xe();
    }

    @Override // video.like.j0k
    /* renamed from: xj */
    public final sg.bigo.arch.mvvm.w mo14647xj() {
        return this.f14218d;
    }

    @Override // video.like.j0k
    /* renamed from: z2 */
    public final sg.bigo.arch.mvvm.w mo14648z2() {
        return this.f14217c;
    }
}

~~~

## sg/bigo/maillogin/pwdLogin/C5315z.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.pwdLogin;

import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.proto.lbs.LoginLbsAuthType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.arch.mvvm.PublishData;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.maillogin.pwdLogin.AbstractC5312w;
import video.like.d9n;
import video.like.enf;
import video.like.iwf;
import video.like.ktd;
import video.like.lh;
import video.like.rd8;
import video.like.s23;
import video.like.t19;
import video.like.t6m;
import video.like.u29;
import video.like.xmn;

/* renamed from: sg.bigo.maillogin.pwdLogin.z */
/* loaded from: /tmp/dex/classes13.dex */
final class C5315z extends xmn<rd8> implements rd8 {

    /* renamed from: y */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Boolean> f14242y = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<d9n> f14241x = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<t19> f14240w = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<iwf> f14239v = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f14238u = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: sg.bigo.maillogin.pwdLogin.z$z */
    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    @Override // video.like.rd8
    /* renamed from: Rc */
    public final PublishData mo14628Rc() {
        return this.f14242y;
    }

    @Override // video.like.rd8
    /* renamed from: Vg */
    public final PublishData mo14630Vg() {
        return this.f14240w;
    }

    /* renamed from: Xj */
    public final void m14664Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        if (lhVar instanceof AbstractC5312w.w) {
            this.f14242y.b(Boolean.TRUE);
            return;
        }
        try {
            if (lhVar instanceof AbstractC5312w.y) {
                u29 u29VarM14657y = ((AbstractC5312w.y) lhVar).m14657y();
                ktd.x(u29VarM14657y.m20768z(), EmailBusinessType.TYPE_FORGET_PASSWORD.getValue(), new C5313x(u29VarM14657y, this));
            } else {
                if (!(lhVar instanceof AbstractC5312w.z)) {
                    return;
                }
                t6m t6mVarM14658y = ((AbstractC5312w.z) lhVar).m14658y();
                enf enfVarY = enf.y();
                enfVarY.o("auto_fill_from", "3");
                enfVarY.w(338);
                this.f14241x.b(new d9n(true, 2131890675));
                s23.b(t6mVarM14658y.m20531z(), LoginLbsAuthType.PINCODE_RESET.intValue(), t6mVarM14658y.m20529x(), t6mVarM14658y.m20530y(), t6mVarM14658y.m20528w(), new C5314y(t6mVarM14658y, this));
            }
        } catch (YYServiceUnboundException unused) {
        }
    }

    @NotNull
    /* renamed from: Zj */
    public final sg.bigo.arch.mvvm.w<Integer> m14665Zj() {
        return this.f14238u;
    }

    @NotNull
    /* renamed from: ak */
    public final sg.bigo.arch.mvvm.w<d9n> m14666ak() {
        return this.f14241x;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<t19> m14667bk() {
        return this.f14240w;
    }

    @NotNull
    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w<iwf> m14668ck() {
        return this.f14239v;
    }

    @Override // video.like.rd8
    /* renamed from: wa */
    public final PublishData mo14644wa() {
        return this.f14239v;
    }

    @Override // video.like.rd8
    /* renamed from: xe */
    public final PublishData mo14646xe() {
        return this.f14238u;
    }
}

~~~

## sg/bigo/maillogin/pwdLogin/MailForgetPasswordFragment.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.pwdLogin;

import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.r;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.CompatBaseFragment;
import com.yy.iheima.login.nonormal.NonormalDeviceVerifyChannelActivity;
import com.yy.iheima.login.utils.LoginCommonErrorDialogKt;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.widget.SmsVerifyButton;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import m.x.common.utils.Utils;
import material.core.DialogAction;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.arch.mvvm.PublishData;
import sg.bigo.live.accountAuth.LoginForwardInterseptor;
import sg.bigo.live.accountAuth.h0;
import sg.bigo.live.setting.account.AccountDeletingDialog;
import sg.bigo.live.setting.multiaccount.AccountSwitcher;
import sg.bigo.live.util._ConstraintLayout;
import sg.bigo.maillogin.pwdLogin.AbstractC5312w;
import sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment;
import sg.bigo.uicomponent.dialog.property.ButtonType;
import sg.bigo.uicomponent.dialog.view.CommonDialog;
import video.like.a92;
import video.like.bxd;
import video.like.c8m;
import video.like.cg5;
import video.like.d6n;
import video.like.dzd;
import video.like.enf;
import video.like.g1i;
import video.like.gn0;
import video.like.h9k;
import video.like.hrp;
import video.like.iwf;
import video.like.j0k;
import video.like.lxf;
import video.like.n5i;
import video.like.o7b;
import video.like.oj1;
import video.like.omr;
import video.like.p6m;
import video.like.pkp;
import video.like.rrp;
import video.like.sf3;
import video.like.slf;
import video.like.t19;
import video.like.t6m;
import video.like.tjf;
import video.like.u29;
import video.like.ui9;
import video.like.wf3;
import video.like.yio;
import video.like.yk3;

@Metadata
@SourceDebugExtension({"SMAP\nMailForgetPasswordFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MailForgetPasswordFragment.kt\nsg/bigo/maillogin/pwdLogin/MailForgetPasswordFragment\n+ 2 SafeLet.kt\nsg/bigo/kt/utils/SafeLetKt\n*L\n1#1,518:1\n12#2,2:519\n*S KotlinDebug\n*F\n+ 1 MailForgetPasswordFragment.kt\nsg/bigo/maillogin/pwdLogin/MailForgetPasswordFragment\n*L\n321#1:519,2\n*E\n"})
/* loaded from: /tmp/dex/classes13.dex */
public final class MailForgetPasswordFragment extends CompatBaseFragment<oj1> implements h9k.y {

    @NotNull
    public static final C5294z Companion = new C5294z(null);

    @NotNull
    public static final String TAG = "ForgetPasswordFragment";

    @Nullable
    private lxf binding;
    private String emailAddress;
    private boolean inputClickFlag;

    @Nullable
    private h9k pinCodeTimer;
    private boolean pwdShowed;

    @Nullable
    private j0k viewModel;

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$a */
    public static final class C5284a implements a92 {

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f14187z;

        C5284a(CompatBaseActivity<?> compatBaseActivity) {
            this.f14187z = compatBaseActivity;
        }

        /* renamed from: z */
        public final void m14597z() {
            this.f14187z.finish();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$b */
    public static final class C5285b implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ iwf f14188y;

        C5285b(iwf iwfVar) {
            this.f14188y = iwfVar;
        }

        /* renamed from: z */
        public final void m14598z() {
            j0k j0kVar = MailForgetPasswordFragment.this.viewModel;
            if (j0kVar != null) {
                iwf iwfVar = this.f14188y;
                j0kVar.e9(new AbstractC5312w.z(new t6m(iwfVar.m17610y(), iwfVar.m17604a(), iwfVar.m17606u(), (short) (iwfVar.m17608w() | 64))));
            }
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$u */
    public static final class C5289u extends n5i {

        /* renamed from: w */
        final /* synthetic */ MailForgetPasswordFragment f14190w;

        /* renamed from: x */
        final /* synthetic */ lxf f14191x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C5289u(lxf lxfVar, MailForgetPasswordFragment mailForgetPasswordFragment) {
            super(1000L);
            this.f14191x = lxfVar;
            this.f14190w = mailForgetPasswordFragment;
        }

        /* renamed from: z */
        public final void m14599z(@Nullable View view) {
            lxf lxfVar = this.f14191x;
            CharSequence text = lxfVar.f19833y.getText();
            MailForgetPasswordFragment mailForgetPasswordFragment = this.f14190w;
            if (Intrinsics.areEqual(text, mailForgetPasswordFragment.getString(2131890662))) {
                EditText editText = lxfVar.f19829u;
                editText.requestFocus();
                CompatBaseActivity.showKeyboard(editText);
                enf.y().w(336);
            }
            h9k h9kVar = mailForgetPasswordFragment.pinCodeTimer;
            String str = null;
            if (h9kVar != null && h9kVar.e(PinCodeType.UNKNOWN)) {
                String str2 = mailForgetPasswordFragment.emailAddress;
                if (str2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("emailAddress");
                } else {
                    str = str2;
                }
                mailForgetPasswordFragment.showToast(mailForgetPasswordFragment.getString(2131891370, new Object[]{str}), 1);
                return;
            }
            j0k j0kVar = mailForgetPasswordFragment.viewModel;
            if (j0kVar != null) {
                String str3 = mailForgetPasswordFragment.emailAddress;
                if (str3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("emailAddress");
                } else {
                    str = str3;
                }
                j0kVar.e9(new AbstractC5312w.y(new u29(str)));
            }
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$v */
    public static final class C5290v implements TextWatcher {
        C5290v() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NotNull Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "s");
            MailForgetPasswordFragment mailForgetPasswordFragment = MailForgetPasswordFragment.this;
            mailForgetPasswordFragment.inputClickFlag = true;
            mailForgetPasswordFragment.checkInputFormatAndHint();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$w */
    public static final class C5291w implements TextWatcher {
        C5291w() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@NotNull Editable editable) {
            Intrinsics.checkNotNullParameter(editable, "s");
            MailForgetPasswordFragment.this.checkInputFormatAndHint();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$x */
    public static final class C5292x implements wf3.a {

        /* renamed from: x */
        final /* synthetic */ iwf f14194x;

        /* renamed from: y */
        final /* synthetic */ MailForgetPasswordFragment f14195y;

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f14196z;

        C5292x(CompatBaseActivity<?> compatBaseActivity, MailForgetPasswordFragment mailForgetPasswordFragment, iwf iwfVar) {
            this.f14196z = compatBaseActivity;
            this.f14195y = mailForgetPasswordFragment;
            this.f14194x = iwfVar;
        }

        public final void onCompleted() {
            this.f14196z.S0();
        }

        public final void onError(@NotNull Throwable th) {
            Intrinsics.checkNotNullParameter(th, "e");
            this.f14195y.onOpFailed(this.f14194x);
        }

        public final void onSubscribe(@NotNull yio yioVar) {
            Intrinsics.checkNotNullParameter(yioVar, "d");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$y */
    public static final class C5293y implements o7b {
        C5293y() {
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        public final void onOpFailed(int i) {
            MailForgetPasswordFragment mailForgetPasswordFragment = MailForgetPasswordFragment.this;
            CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
            if (activity != null) {
                activity.S0();
            }
            mailForgetPasswordFragment.doLoginForward();
        }

        /* renamed from: w */
        public final void m14600w() {
            MailForgetPasswordFragment mailForgetPasswordFragment = MailForgetPasswordFragment.this;
            CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
            if (activity != null) {
                activity.S0();
            }
            mailForgetPasswordFragment.doLoginForward();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$z */
    public static final class C5294z {
        public C5294z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    private final void change() {
        EditText editText;
        ImageView imageView;
        lxf lxfVar;
        EditText editText2;
        ImageView imageView2;
        EditText editText3;
        this.pwdShowed = !this.pwdShowed;
        lxf lxfVar2 = this.binding;
        int selectionEnd = (lxfVar2 == null || (editText3 = lxfVar2.f19830v) == null) ? -1 : editText3.getSelectionEnd();
        if (this.pwdShowed) {
            lxf lxfVar3 = this.binding;
            if (lxfVar3 != null && (imageView2 = lxfVar3.f19826c) != null) {
                imageView2.setImageResource(2131236514);
            }
            lxf lxfVar4 = this.binding;
            editText = lxfVar4 != null ? lxfVar4.f19830v : null;
            if (editText != null) {
                editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
        } else {
            lxf lxfVar5 = this.binding;
            if (lxfVar5 != null && (imageView = lxfVar5.f19826c) != null) {
                imageView.setImageResource(2131236513);
            }
            lxf lxfVar6 = this.binding;
            editText = lxfVar6 != null ? lxfVar6.f19830v : null;
            if (editText != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
        if (selectionEnd <= 0 || (lxfVar = this.binding) == null || (editText2 = lxfVar.f19830v) == null) {
            return;
        }
        editText2.setSelection(selectionEnd);
    }

    private final void checkFinish() {
        SmsVerifyButton smsVerifyButton;
        ensureHideKeyboard();
        enf.y().w(34);
        lxf lxfVar = this.binding;
        if (Intrinsics.areEqual((lxfVar == null || (smsVerifyButton = lxfVar.f19833y) == null) ? null : smsVerifyButton.getText(), getString(2131890662))) {
            enf.y().w(35);
            FragmentManager fragmentManager = getFragmentManager();
            if (fragmentManager != null) {
                fragmentManager.H0();
                return;
            }
            return;
        }
        FragmentActivity activity = getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? (CompatBaseActivity) activity : null;
        if (compatBaseActivity != null) {
            compatBaseActivity.Oi(0, 2131887371, 2131893504, 2131893237, new MaterialDialog.a() { // from class: video.like.wvf
                /* renamed from: x */
                public final void m21542x(MaterialDialog materialDialog, DialogAction dial
~~~

## sg/bigo/maillogin/pwdLogin/MailPasswordLoginFragment.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.pwdLogin;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.Selection;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.r;
import com.p002o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.p007ss.android.ttvecamera.TECameraResult;
import com.p007ss.android.ttvecamera.TECameraSettings;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.CompatBaseFragment;
import com.yy.iheima.login.LoginByPwdOverRiskLimitDialog;
import com.yy.iheima.login.nonormal.NonormalDeviceVerifyChannelActivity;
import com.yy.iheima.login.utils.LoginCommonErrorDialogKt;
import java.util.ArrayList;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import m.x.common.utils.Utils;
import material.core.DialogAction;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import sg.bigo.live.accountAuth.LoginForwardInterseptor;
import sg.bigo.live.accountAuth.h0;
import sg.bigo.live.config.CloudSettingsConsumer;
import sg.bigo.live.login.EmailSuffixView;
import sg.bigo.live.setting.account.AccountDeletingDialog;
import sg.bigo.live.setting.multiaccount.AccountSwitcher;
import sg.bigo.live.util._ConstraintLayout;
import sg.bigo.maillogin.pwdLogin.AbstractC5312w;
import sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment;
import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
import sg.bigo.uicomponent.dialog.property.ButtonType;
import sg.bigo.uicomponent.dialog.view.CommonDialog;
import video.like.a92;
import video.like.bxd;
import video.like.c8m;
import video.like.cg5;
import video.like.d6n;
import video.like.d9n;
import video.like.dzd;
import video.like.enf;
import video.like.g1i;
import video.like.g3d;
import video.like.gn0;
import video.like.h0k;
import video.like.hrp;
import video.like.i0k;
import video.like.j0k;
import video.like.mgn;
import video.like.mxf;
import video.like.n5i;
import video.like.o04;
import video.like.o7b;
import video.like.oj1;
import video.like.omr;
import video.like.p6m;
import video.like.pkp;
import video.like.r29;
import video.like.s73;
import video.like.sf3;
import video.like.slf;
import video.like.tjf;
import video.like.ui9;
import video.like.wf3;
import video.like.yio;
import video.like.yk3;

@Metadata
@SourceDebugExtension({"SMAP\nMailPasswordLoginFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MailPasswordLoginFragment.kt\nsg/bigo/maillogin/pwdLogin/MailPasswordLoginFragment\n+ 2 SafeLet.kt\nsg/bigo/kt/utils/SafeLetKt\n+ 3 ObjectExtension.kt\nsg/bigo/live/util/ObjectExtensionKt\n*L\n1#1,651:1\n12#2,2:652\n62#3,5:654\n*S KotlinDebug\n*F\n+ 1 MailPasswordLoginFragment.kt\nsg/bigo/maillogin/pwdLogin/MailPasswordLoginFragment\n*L\n564#1:652,2\n361#1:654,5\n*E\n"})
/* loaded from: /tmp/dex/classes13.dex */
public final class MailPasswordLoginFragment extends CompatBaseFragment<oj1> {

    @NotNull
    public static final C5307z Companion = new C5307z(null);

    @NotNull
    public static final String TAG = "MailPasswordLoginFragment";

    @NotNull
    private static final String sStrMailLoginWithPassword = "PasswordLoginViewModelImpl:mailloginWithPassword";

    @Nullable
    private mxf binding;

    @Nullable
    private String countryCode;

    @Nullable
    private String emailAddress;
    private boolean inputClickFlag;

    @Nullable
    private j0k viewModel;

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$a */
    public static final class C5296a implements a92 {

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f14199z;

        C5296a(CompatBaseActivity<?> compatBaseActivity) {
            this.f14199z = compatBaseActivity;
        }

        /* renamed from: z */
        public final void m14616z() {
            this.f14199z.finish();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$b */
    public static final class C5297b implements LoginByPwdOverRiskLimitDialog.z {

        /* renamed from: y */
        final /* synthetic */ LoginByPwdOverRiskLimitDialog f14200y;

        C5297b(LoginByPwdOverRiskLimitDialog loginByPwdOverRiskLimitDialog) {
            this.f14200y = loginByPwdOverRiskLimitDialog;
        }

        /* renamed from: z */
        public final void m14617z() {
            MailPasswordLoginFragment.this.goToForgetPwdClick();
            this.f14200y.dismissAllowingStateLoss();
            enf.y().w(TECameraSettings.FPS_480);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$c */
    public static final class C5298c implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ h0k f14202y;

        C5298c(h0k h0kVar) {
            this.f14202y = h0kVar;
        }

        /* renamed from: z */
        public final void m14618z() {
            j0k j0kVar;
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            String str = mailPasswordLoginFragment.emailAddress;
            if (str == null || (j0kVar = mailPasswordLoginFragment.viewModel) == null) {
                return;
            }
            h0k h0kVar = this.f14202y;
            j0kVar.e9(new AbstractC5312w.b(new i0k(str, h0kVar.m17054v(), (short) (h0kVar.m17056x() | 64))));
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$u */
    public static final class C5302u extends n5i {
        C5302u() {
            super(1000L);
        }

        /* renamed from: z */
        public final void m14619z(@Nullable View view) {
            j0k j0kVar;
            Editable text;
            enf.y().w(376);
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            mxf mxfVar = mailPasswordLoginFragment.binding;
            String strValueOf = String.valueOf((mxfVar == null || (text = mxfVar.f20177u.getText()) == null) ? null : StringsKt.u0(text));
            if (mailPasswordLoginFragment.checkMailBeforeNextStop(strValueOf) && (j0kVar = mailPasswordLoginFragment.viewModel) != null) {
                j0kVar.e9(new AbstractC5312w.u(new r29(strValueOf, 0, false, 6, null)));
            }
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$v */
    public static final class C5303v implements TextWatcher {
        C5303v() {
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            mailPasswordLoginFragment.inputClickFlag = true;
            mailPasswordLoginFragment.enableLogin();
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@Nullable CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$w */
    public static final class C5304w implements wf3.a {

        /* renamed from: x */
        final /* synthetic */ h0k f14206x;

        /* renamed from: y */
        final /* synthetic */ MailPasswordLoginFragment f14207y;

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f14208z;

        C5304w(CompatBaseActivity<?> compatBaseActivity, MailPasswordLoginFragment mailPasswordLoginFragment, h0k h0kVar) {
            this.f14208z = compatBaseActivity;
            this.f14207y = mailPasswordLoginFragment;
            this.f14206x = h0kVar;
        }

        public final void onCompleted() {
            this.f14208z.S0();
        }

        public final void onError(@NotNull Throwable th) {
            Intrinsics.checkNotNullParameter(th, "e");
            this.f14207y.onOpFailed(this.f14206x);
        }

        public final void onSubscribe(@NotNull yio yioVar) {
            Intrinsics.checkNotNullParameter(yioVar, "d");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$x */
    public static final class C5305x implements TextWatcher {

        /* renamed from: y */
        final /* synthetic */ mxf f14209y;

        C5305x(mxf mxfVar) {
            this.f14209y = mxfVar;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            if (mailPasswordLoginFragment.isAdded()) {
                this.f14209y.f20172c.setVisibility(string.length() == 0 ? 4 : 0);
                mailPasswordLoginFragment.enableLogin();
            }
        }

        @Override // android.text.TextWatcher
        public final void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }

        @Override // android.text.TextWatcher
        public final void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
            Intrinsics.checkNotNullParameter(charSequence, "s");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$y */
    public static final class C5306y implements o7b {
        C5306y() {
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        public final void onOpFailed(int i) {
            MailPasswordLoginFragment.this.doLoginForward();
        }

        /* renamed from: w */
        public final void m14620w() {
            MailPasswordLoginFragment.this.doLoginForward();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$z */
    public static final class C5307z {
        public C5307z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkMailBeforeNextStop(String str) {
        if (isEmailValid()) {
            CompatBaseActivity activity = getActivity();
            return activity != null && activity.Nh();
        }
        CompatBaseActivity activity2 = getActivity();
        if (activity2 != null) {
            activity2.Ui(2131888363, getString(2131887368, new Object[]{str}), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
        }
        return false;
    }

    private final void checkVideoCommunityEntrance(int i) {
        d6n.x(getContext(), i, new C5306y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doLoginForward() {
        CompatBaseActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        new LoginForwardInterseptor(100, 2, false, activity, (String) null).execute();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enableLogin() {
        mxf mxfVar = this.binding;
        if (mxfVar != null) {
            Object text = mxfVar.f20177u.getText();
            CharSequence charSequence = "";
            if (text == null) {
                text = "";
            } else {
                Intrinsics.checkNotNull(text);
            }
            CharSequence text2 = mxfVar.f20171b.getText();
            if (text2 != null) {
                Intrinsics.checkNotNull(text2);
                charSequence = text2;
            }
            mxfVar.f20181y.setEnabled(StringsKt.u0(text.toString()).toString().length() > 0 && StringsKt.u0(charSequence.toString()).toString().length() >= 6);
        }
    }

    private final void fillMailAddress() {
        String str = this.emailAddress;
        if (str == null) {
            str = "";
        }
        final mxf mxfVar = this.binding;
        if (mxfVar != null) {
            EditText editText = mxfVar.f20177u;
            editText.setText(str);
            mxfVar.f20172c.setVisibility(str.length() == 0 ? 4 : 0);
            editText.postDelayed(new Runnable() { // from class: video.like.qwf
                @Override // java.lang.Runnable
                public final void run() {
                    MailPasswordLoginFragment.fillMailAddress$lambda$20$lambda$19(mxfVar);
                }
            }, 100L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void fillMailAddress$lambda$20$lambda$19(mxf mxfVar) {
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        Editable text = mxfVar.
~~~

## sg/bigo/maillogin/verifycode/C5325u.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.verifycode;

import android.view.View;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import video.like.enf;
import video.like.n5i;

/* renamed from: sg.bigo.maillogin.verifycode.u */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5325u extends n5i {

    /* renamed from: x */
    final /* synthetic */ MailPinCodeVerifyActivity f14273x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5325u(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        super(1000L);
        this.f14273x = mailPinCodeVerifyActivity;
    }

    /* renamed from: z */
    public final void m14713z(@Nullable View view) {
        MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f14273x;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f14252h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(370);
        MailPinCodeVerifyActivity.m14707zj(mailPinCodeVerifyActivity);
    }
}

~~~

## sg/bigo/maillogin/verifycode/C5326v.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.verifycode;

import android.view.View;
import com.yy.iheima.widget.dialog.MailLoginVerifyHintHalfDialog;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import video.like.enf;
import video.like.n5i;

/* renamed from: sg.bigo.maillogin.verifycode.v */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5326v extends n5i {

    /* renamed from: x */
    final /* synthetic */ MailPinCodeVerifyActivity f14274x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C5326v(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        super(1000L);
        this.f14274x = mailPinCodeVerifyActivity;
    }

    /* renamed from: z */
    public final void m14714z(@Nullable View view) {
        MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
        MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f14274x;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f14252h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(387);
        if (mailPinCodeVerifyActivity.f14265u0 == null) {
            mailPinCodeVerifyActivity.f14265u0 = new MailLoginVerifyHintHalfDialog();
        }
        MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog2 = mailPinCodeVerifyActivity.f14265u0;
        if (mailLoginVerifyHintHalfDialog2 == null || mailLoginVerifyHintHalfDialog2.isAdded() || (mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f14265u0) == null) {
            return;
        }
        mailLoginVerifyHintHalfDialog.show(mailPinCodeVerifyActivity.getSupportFragmentManager(), "MailPinCodeVerifyActivity");
    }
}

~~~

## sg/bigo/maillogin/verifycode/C5327w.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.verifycode;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: sg.bigo.maillogin.verifycode.w */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5327w implements TextWatcher {

    /* renamed from: z */
    final /* synthetic */ MailPinCodeVerifyActivity f14275z;

    C5327w(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        this.f14275z = mailPinCodeVerifyActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@NotNull Editable editable) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(editable, "s");
        int length = editable.length();
        MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f14275z;
        if (length == 6) {
            mailPinCodeVerifyActivity.m14692Kj();
        }
        mailPinCodeVerifyActivity.f14263s0 = true;
    }

    @Override // android.text.TextWatcher
    public final void beforeTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "s");
    }

    @Override // android.text.TextWatcher
    public final void onTextChanged(@NotNull CharSequence charSequence, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(charSequence, "s");
    }
}

~~~

## sg/bigo/maillogin/verifycode/C5328x.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.verifycode;

import android.content.DialogInterface;
import android.os.IBinder;
import com.yy.iheima.CompatBaseActivity;
import java.util.HashMap;
import material.core.MaterialDialog;
import org.jetbrains.annotations.Nullable;
import video.like.dqa;
import video.like.p6m;
import video.like.pkp;

/* renamed from: sg.bigo.maillogin.verifycode.x */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5328x implements dqa {

    /* renamed from: z */
    final /* synthetic */ MailPinCodeVerifyActivity f14276z;

    C5328x(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        this.f14276z = mailPinCodeVerifyActivity;
    }

    /* renamed from: T0 */
    public final void m14715T0(int i) {
        CompatBaseActivity compatBaseActivity = this.f14276z;
        compatBaseActivity.S0();
        if (i == 522) {
            pkp.w(compatBaseActivity.getString(2131891370, ((MailPinCodeVerifyActivity) compatBaseActivity).f14256l0), 1);
        } else {
            compatBaseActivity.Ui(0, p6m.z(i, compatBaseActivity), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            MailPinCodeVerifyActivity.m14690Ij(compatBaseActivity);
        }
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: d3 */
    public final void m14716d3(int i, @Nullable HashMap map) {
        CompatBaseActivity compatBaseActivity = this.f14276z;
        compatBaseActivity.S0();
        pkp.w(compatBaseActivity.getString(2131891370, ((MailPinCodeVerifyActivity) compatBaseActivity).f14256l0), 1);
    }
}

~~~

## sg/bigo/maillogin/verifycode/C5330z.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY

~~~java
package sg.bigo.maillogin.verifycode;

import android.os.IBinder;
import android.os.RemoteException;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import video.like.o7b;

/* renamed from: sg.bigo.maillogin.verifycode.z */
/* loaded from: /tmp/dex/classes13.dex */
public final class C5330z implements o7b {

    /* renamed from: z */
    final /* synthetic */ MailLoginHelper f14282z;

    C5330z(MailLoginHelper mailLoginHelper) {
        this.f14282z = mailLoginHelper;
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    public final void onOpFailed(int i) throws RemoteException {
        MailLoginHelper mailLoginHelper = this.f14282z;
        if (mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
            MailLoginHelper.m14673y(mailLoginHelper);
        }
    }

    /* renamed from: w */
    public final void m14717w() throws RemoteException {
        MailLoginHelper mailLoginHelper = this.f14282z;
        if (mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f14245z.mo14712k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
            MailLoginHelper.m14673y(mailLoginHelper);
        }
    }
}

~~~

## sg/bigo/maillogin/verifycode/MailLoginHelper.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.verifycode;

import android.os.Bundle;
import android.os.IBinder;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentManager;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.nonormal.NonormalDeviceVerifyChannelActivity;
import com.yy.iheima.login.utils.LoginCommonErrorDialogKt;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.proto.lbs.LoginLbsAuthType;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import sg.bigo.live.accountAuth.LoginForwardInterseptor;
import sg.bigo.live.accountAuth.h0;
import sg.bigo.live.login.b;
import sg.bigo.live.setting.account.AccountDeletingDialog;
import sg.bigo.live.setting.multiaccount.AccountSwitcher;
import sg.bigo.live.util._ConstraintLayout;
import sg.bigo.uicomponent.dialog.property.ButtonType;
import sg.bigo.uicomponent.dialog.view.CommonDialog;
import video.like.a92;
import video.like.c8m;
import video.like.cg5;
import video.like.d6n;
import video.like.dzd;
import video.like.enf;
import video.like.hnf;
import video.like.hrp;
import video.like.k3m;
import video.like.p6m;
import video.like.pkp;
import video.like.s23;
import video.like.sf3;
import video.like.slf;
import video.like.tjf;
import video.like.ui9;
import video.like.vca;
import video.like.yk3;
import video.like.zua;

/* loaded from: /tmp/dex/classes13.dex */
public final class MailLoginHelper {

    /* renamed from: y */
    @NotNull
    private final CompatBaseActivity<?> f14244y;

    /* renamed from: z */
    @NotNull
    private final vca f14245z;

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$w */
    public static final class C5316w implements zua {

        /* renamed from: y */
        final /* synthetic */ short f14246y;

        C5316w(short s2) {
            this.f14246y = s2;
        }

        /* renamed from: Wc */
        public final void m14677Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) {
            MailLoginHelper mailLoginHelper = MailLoginHelper.this;
            if (mailLoginHelper.f14244y.m1()) {
                return;
            }
            int i2 = AccountSwitcher.w;
            AccountSwitcher.c(i, 100, mailLoginHelper.f14244y, z).f(new C5329y(MailLoginHelper.this, i, str, this.f14246y, map));
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
        /* renamed from: f4 */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m14678f4(@Nullable Map<Object, Object> map) {
            MailLoginHelper mailLoginHelper = MailLoginHelper.this;
            if (mailLoginHelper.f14244y.m1()) {
                return;
            }
            mailLoginHelper.f14244y.S0();
            long jCurrentTimeMillis = (System.currentTimeMillis() - mailLoginHelper.f14245z.mo14709H0()) / 1000;
            enf enfVarY = enf.y();
            EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = mailLoginHelper.f14245z.mo14712k();
            Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
            int i = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
            int i2 = 1;
            if (i != 1) {
                if (i != 2) {
                    i2 = 3;
                    if (i == 3) {
                        i2 = 2;
                    } else if (i != 4 && i != 5) {
                        i2 = 0;
                    }
                }
            }
            enfVarY.a(2, i2, jCurrentTimeMillis);
            mailLoginHelper.f14244y.setResult(-1);
            sg.bigo.sdk.blivestat.u.H().a0(mailLoginHelper.f14244y.getApplicationContext(), "email");
            try {
                yk3.A();
                yk3.K(mailLoginHelper.f14245z.mo14708G0());
                sg.bigo.live.pref.z.x().f.a(mailLoginHelper.f14245z.mo14708G0());
            } catch (YYServiceUnboundException unused) {
            }
            sg.bigo.sdk.blivestat.u.H().a0(mailLoginHelper.f14244y, "email");
            MailLoginHelper.m14674z(mailLoginHelper);
            b.I(100, false);
            b.B("2");
            CompatBaseActivity unused2 = mailLoginHelper.f14244y;
            hnf.y(11);
            b.H();
        }

        /* renamed from: z4 */
        public final void m14679z4() {
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$x */
    public static final class C5317x implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ short f14248y;

        C5317x(short s2) {
            this.f14248y = s2;
        }

        /* renamed from: z */
        public final void m14680z() {
            MailLoginHelper.this.m14669b((short) (this.f14248y | 64));
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$y */
    public static final class C5318y implements a92 {
        C5318y() {
        }

        /* renamed from: z */
        public final void m14681z() {
            MailLoginHelper.this.f14244y.finish();
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$z */
    public static final class C5319z {
        public C5319z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5319z(null);
    }

    public MailLoginHelper(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f14245z = vcaVar;
        this.f14244y = vcaVar.getActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m14669b(short s2) {
        vca vcaVar = this.f14245z;
        if (TextUtils.isEmpty(vcaVar.mo14711J0()) || TextUtils.isEmpty(vcaVar.mo14708G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f14244y;
        compatBaseActivity.mf(2131893378);
        try {
            s23.c(vcaVar.mo14708G0(), LoginLbsAuthType.PIN_CODE.intValue(), vcaVar.mo14711J0(), s2, new C5316w(s2));
        } catch (YYServiceUnboundException unused) {
            if (compatBaseActivity.m1()) {
                return;
            }
            compatBaseActivity.S0();
        }
    }

    /* renamed from: y */
    public static final void m14673y(MailLoginHelper mailLoginHelper) {
        new LoginForwardInterseptor(100, 2, false, mailLoginHelper.f14244y, (String) null).execute();
    }

    /* renamed from: z */
    public static final void m14674z(MailLoginHelper mailLoginHelper) {
        int iA;
        mailLoginHelper.getClass();
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
            iA = 0;
        }
        d6n.x(mailLoginHelper.f14244y.getApplicationContext(), iA, new C5330z(mailLoginHelper));
    }

    /* renamed from: a */
    public final void m14675a() {
        m14669b((short) 0);
    }

    /* renamed from: u */
    public final void m14676u(int i, @Nullable String str, short s2, @Nullable Map<Object, Object> map) {
        String str2 = str;
        b.A(i, "2");
        CompatBaseActivity<?> compatBaseActivity = this.f14244y;
        compatBaseActivity.S0();
        if (i == 25) {
            try {
                sf3 sf3Var = new sf3();
                if (str2 == null) {
                    str2 = "";
                }
                sf3Var.f(str2);
                if (sf3Var.v() != null) {
                    h0.i0(sf3Var, compatBaseActivity);
                } else if (sf3Var.z()) {
                    slf slfVar = new slf();
                    slfVar.d(compatBaseActivity);
                    slfVar.c();
                    slfVar.f(sf3Var.b());
                    slfVar.e(yk3.u());
                    slfVar.i(String.valueOf(sf3Var.e()));
                    slfVar.h(sf3Var.w());
                    slfVar.g(new C5318y());
                    slfVar.z().show(compatBaseActivity);
                } else {
                    hrp.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson success : " + sf3Var);
                    pkp.w(p6m.z(i, compatBaseActivity), 1);
                }
            } catch (Exception unused) {
                tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson fail");
                pkp.w(p6m.z(i, compatBaseActivity), 1);
            }
        } else if (i == 421) {
            NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
            Map<Object, Object> map2 = map == null ? null : map;
            zVar.getClass();
            NonormalDeviceVerifyChannelActivity.z.z(compatBaseActivity, str2, map2);
        } else if (i != 426) {
            if (i == 463) {
                CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(this.f14244y, (CharSequence) null, str, (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$3
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((dzd) obj);
                        return Unit.z;
                    }

                    public final void invoke(@NotNull dzd dzdVar) {
                        Intrinsics.checkNotNullParameter(dzdVar, "$this$likeeDialogStyle");
                        dzdVar.d();
                    }
                }), new Function0<Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$4
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m24748invoke();
                        return Unit.z;
                    }

                    /* renamed from: invoke, reason: collision with other method in class */
                    public final void m24748invoke() {
                    }
                }, new Function2<Integer, Pair<? extends ButtonType, ? extends CharSequence>, Boolean>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$5
                    @NotNull
                    public final Boolean invoke(int i2, @NotNull Pair<? extends ButtonType, ? extends CharSequence> pair) {
                        Intrinsics.checkNotNullParameter(pair, "<anonymous parameter 1>");
                        return Boolean.TRUE;
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                        return invoke(((Number) obj).intValue(), (Pair<? extends ButtonType, ? extends CharSequence>) obj2);
                    }
                }, 90);
                FragmentManager supportFragmentManager = compatBaseActivity.getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                commonDialogY.show(supportFragmentManager);
            } else if (i == 465) {
                LoginCommonErrorDialogKt.z(compatBaseActivity, c8m.d(2131890654));
            } else if (i != 466) {
                pkp.w(p6m.z(i, compatBaseActivity), 1);
            } else {
                LoginCommonErrorDialogKt.z(compatBaseActivity, c8m.d(2131890653));
            }
        } else if (str2 != null) {
            AccountDeletingDialog.z zVar2 = AccountDeletingDialog.Companion;
            FragmentManager supportFragmentManager2 = compatBaseActivity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            C5317x c5317x = new C5317x(s2);
            zVar2.getClass();
            AccountDeletingDialog.z.z(supportFragmentManager2, str2, "2", c5317x);
        }
        if (i == 13 && Utils.L(compatBaseActivity)) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", "LoginHelper:usePinForLogin");
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
        b.G();
        if (i == 524) {
            this.f14245z.mo14710I0();
        }
    }
}

~~~

## sg/bigo/maillogin/verifycode/MailPinCodeVerifyActivity.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package sg.bigo.maillogin.verifycode;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.SystemClock;
import android.text.InputFilter;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import com.p002o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.BaseLoginActivity;
import com.yy.iheima.login.ThirdLoginViewContainer;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.widget.dialog.MailLoginVerifyHintHalfDialog;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import material.core.DialogAction;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
import sg.bigo.live.login.b;
import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;
import video.like.c8m;
import video.like.enf;
import video.like.h9k;
import video.like.ktd;
import video.like.kxf;
import video.like.nxl;
import video.like.omr;
import video.like.pkp;
import video.like.qdp;
import video.like.qkn;
import video.like.s4q;
import video.like.uxd;
import video.like.vca;
import video.like.vmf;
import video.like.wcp;

@Metadata
/* loaded from: /tmp/dex/classes13.dex */
public final class MailPinCodeVerifyActivity extends BaseLoginActivity implements View.OnClickListener {

    /* renamed from: g0 */
    private kxf f14251g0;

    /* renamed from: h0 */
    private EMailVerifyCodeEntrance f14252h0;

    /* renamed from: i0 */
    @Nullable
    private h9k f14253i0;

    /* renamed from: j0 */
    private long f14254j0;

    /* renamed from: k0 */
    private int f14255k0;

    /* renamed from: l0 */
    @Nullable
    private String f14256l0;

    /* renamed from: m0 */
    @Nullable
    private String f14257m0;

    /* renamed from: n0 */
    @Nullable
    private vmf f14258n0;

    /* renamed from: o0 */
    @Nullable
    private wcp f14259o0;

    /* renamed from: p0 */
    @Nullable
    private nxl f14260p0;

    /* renamed from: q0 */
    @Nullable
    private s4q f14261q0;

    /* renamed from: r0 */
    @Nullable
    private MailLoginHelper f14262r0;

    /* renamed from: s0 */
    private boolean f14263s0;

    /* renamed from: t0 */
    private boolean f14264t0;

    /* renamed from: u0 */
    @Nullable
    private MailLoginVerifyHintHalfDialog f14265u0;

    /* renamed from: v0 */
    private boolean f14266v0;

    /* renamed from: w0 */
    @NotNull
    private CountDownTimer f14267w0 = new CountDownTimerC5320v();

    /* renamed from: x0 */
    @NotNull
    private final h9k.y f14268x0 = new C5322x();

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$v */
    public static final class CountDownTimerC5320v extends CountDownTimer {
        CountDownTimerC5320v() {
            super(120000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
            MailPinCodeVerifyActivity mailPinCodeVerifyActivity = MailPinCodeVerifyActivity.this;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f14252h0;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance3 = null;
            if (eMailVerifyCodeEntrance2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                eMailVerifyCodeEntrance2 = null;
            }
            if (eMailVerifyCodeEntrance != eMailVerifyCodeEntrance2) {
                EMailVerifyCodeEntrance eMailVerifyCodeEntrance4 = EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE;
                EMailVerifyCodeEntrance eMailVerifyCodeEntrance5 = mailPinCodeVerifyActivity.f14252h0;
                if (eMailVerifyCodeEntrance5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                } else {
                    eMailVerifyCodeEntrance3 = eMailVerifyCodeEntrance5;
                }
                if (eMailVerifyCodeEntrance4 != eMailVerifyCodeEntrance3) {
                    return;
                }
            }
            if (mailPinCodeVerifyActivity.f14266v0) {
                return;
            }
            if (mailPinCodeVerifyActivity.f14265u0 == null || !((mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f14265u0) == null || mailLoginVerifyHintHalfDialog.isVisible())) {
                wcp wcpVar = mailPinCodeVerifyActivity.f14259o0;
                if (wcpVar != null) {
                    wcpVar.m21401c();
                }
                mailPinCodeVerifyActivity.f14266v0 = true;
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$w */
    public static final class C5321w implements vca {
        C5321w() {
        }

        @Override // video.like.vca
        @Nullable
        /* renamed from: G0 */
        public final String mo14708G0() {
            return MailPinCodeVerifyActivity.this.f14256l0;
        }

        @Override // video.like.vca
        /* renamed from: H0 */
        public final long mo14709H0() {
            return MailPinCodeVerifyActivity.this.f14254j0;
        }

        @Override // video.like.vca
        /* renamed from: I0 */
        public final void mo14710I0() {
            MailPinCodeVerifyActivity.m14690Ij(MailPinCodeVerifyActivity.this);
        }

        @Override // video.like.vca
        @Nullable
        /* renamed from: J0 */
        public final String mo14711J0() {
            return MailPinCodeVerifyActivity.m14705xj(MailPinCodeVerifyActivity.this);
        }

        @Override // video.like.vca
        @NotNull
        public final CompatBaseActivity<?> getActivity() {
            return MailPinCodeVerifyActivity.this;
        }

        @Override // video.like.vca
        @Nullable
        public final String getCountryCode() {
            return MailPinCodeVerifyActivity.this.f14257m0;
        }

        @Override // video.like.vca
        @NotNull
        /* renamed from: k */
        public final EMailVerifyCodeEntrance mo14712k() {
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = MailPinCodeVerifyActivity.this.f14252h0;
            if (eMailVerifyCodeEntrance != null) {
                return eMailVerifyCodeEntrance;
            }
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            return null;
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$x */
    public static final class C5322x implements h9k.y {
        C5322x() {
        }

        public final void onFinish() {
            MailPinCodeVerifyActivity.this.m14693Lj();
        }

        public final void onRemainTime(int i) {
            MailPinCodeVerifyActivity.m14689Hj(MailPinCodeVerifyActivity.this, i);
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$y */
    public /* synthetic */ class C5323y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f14272z;

        static {
            int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f14272z = iArr;
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$z */
    public static final class C5324z {
        public C5324z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5324z(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Hj */
    public static final void m14689Hj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, long j) {
        kxf kxfVar = mailPinCodeVerifyActivity.f14251g0;
        kxf kxfVar2 = null;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        if (kxfVar.f19329b.getVisibility() == 0) {
            kxf kxfVar3 = mailPinCodeVerifyActivity.f14251g0;
            if (kxfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar3 = null;
            }
            kxfVar3.f19329b.setEnabled(false);
            kxf kxfVar4 = mailPinCodeVerifyActivity.f14251g0;
            if (kxfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                kxfVar2 = kxfVar4;
            }
            kxfVar2.f19329b.setText(mailPinCodeVerifyActivity.getString(2131891371, String.valueOf(j)));
        }
    }

    /* renamed from: Ij */
    public static final void m14690Ij(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        h9k h9kVar = mailPinCodeVerifyActivity.f14253i0;
        if (h9kVar != null) {
            h9kVar.w();
        }
        h9k h9kVar2 = mailPinCodeVerifyActivity.f14253i0;
        if (h9kVar2 != null) {
            h9kVar2.c(PinCodeType.UNKNOWN);
        }
        mailPinCodeVerifyActivity.m14693Lj();
    }

    /* renamed from: Jj */
    private final void m14691Jj() {
        wcp wcpVar = this.f14259o0;
        if (wcpVar != null) {
            Intrinsics.checkNotNull(wcpVar);
            if (!wcpVar.m21406y()) {
                wcp wcpVar2 = this.f14259o0;
                if (wcpVar2 != null) {
                    wcpVar2.m21405x();
                    return;
                }
                return;
            }
        }
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f14252h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(372);
        Oi(0, 2131887371, 2131893504, 2131893237, new MaterialDialog.a() { // from class: video.like.gxf
            /* renamed from: x */
            public final void m17033x(MaterialDialog materialDialog, DialogAction dialogAction) {
                MailPinCodeVerifyActivity.m14699rj(this.f17578z, materialDialog, dialogAction);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kj */
    public final void m14692Kj() throws NumberFormatException {
        Enum r0 = this.f14252h0;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            r0 = null;
        }
        switch (C5323y.f14272z[r0.ordinal()]) {
            case 1:
                nxl nxlVar = this.f14260p0;
                if (nxlVar != null) {
                    nxlVar.m18959d();
                    break;
                }
                break;
            case 2:
            case 3:
                MailLoginHelper mailLoginHelper = this.f14262r0;
                if (mailLoginHelper != null) {
                    mailLoginHelper.m14675a();
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                s4q s4qVar = this.f14261q0;
                if (s4qVar != null) {
                    EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f14252h0;
                    if (eMailVerifyCodeEntrance == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                        eMailVerifyCodeEntrance = null;
                    }
                    s4qVar.m20300x(eMailVerifyCodeEntrance);
                    break;
                }
                break;
        }
        int i = this.f14255k0;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f14252h0;
  
~~~

## p018s/p019b/p020p/page/UserProfilePage.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package p018s.p019b.p020p.page;

import android.content.Intent;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.q;
import androidx.lifecycle.r;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.BaseShareBean;
import com.o.zzz.dynamicmodule.im.imsharedialog.beans.ProfileShareBean;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.CompatBaseFragment;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.outlets.getuserinfo.UserStructLocalInfo;
import com.yy.iheima.pop.Rate5StarDialogUiManagerKt;
import com.yy.iheima.util.RateGPConditionUtils;
import com.yy.sdk.protocol.videocommunity.KKUserInfo;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.pdata.VideoPost;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import p018s.p019b.p020p.background.ProfileBgUpdateViewModel;
import p018s.p019b.p020p.page.UserProfilePage;
import p018s.p019b.p020p.visitlimit.VisitProfileLimitDialogKt;
import p018s.p023z.p024t.friendlist.FriendRecommendFragment;
import s.f.s.api.ISubscribeResult;
import sg.bigo.core.eventbus.y;
import sg.bigo.core.eventbus.z;
import sg.bigo.core.task.AppExecutors;
import sg.bigo.core.task.TaskType;
import sg.bigo.live.accountAuth.LinkAccountDialogHelper;
import sg.bigo.live.aidl.UserInfoStruct;
import sg.bigo.live.album.AlbumBean;
import sg.bigo.live.bigostat.info.shortvideo.BigoVideoDetail;
import sg.bigo.live.bigostat.info.videowalker.VideoWalkerStat;
import sg.bigo.live.community.mediashare.detail.report.UserReportWebActivity;
import sg.bigo.live.community.mediashare.personalpage.UserPostVideosListFragment;
import sg.bigo.live.community.mediashare.personalpage.UserVideosListFragment;
import sg.bigo.live.community.mediashare.puller.j;
import sg.bigo.live.login.b;
import sg.bigo.live.partialban.PartialBanLet;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.share.p;
import sg.bigo.live.storage.x;
import sg.bigo.live.superfollow.SuperFollowCache;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.user.BaseProfilePage;
import sg.bigo.live.user.UserInfoDataModel;
import sg.bigo.live.user.UserProfileActivity;
import sg.bigo.live.user.profile.ProfileConfigHelperKt;
import sg.bigo.live.user.profile.vm.ProfileAdViewModel;
import sg.bigo.live.user.profile.vm.z;
import video.like.a20;
import video.like.awk;
import video.like.bkr;
import video.like.bmb;
import video.like.bor;
import video.like.bz7;
import video.like.c8m;
import video.like.cxk;
import video.like.d4c;
import video.like.deq;
import video.like.dhb;
import video.like.dzk;
import video.like.g10;
import video.like.g1i;
import video.like.gn0;
import video.like.h6j;
import video.like.h9n;
import video.like.hgq;
import video.like.hrp;
import video.like.khq;
import video.like.l68;
import video.like.l6k;
import video.like.liq;
import video.like.miq;
import video.like.n4b;
import video.like.o51;
import video.like.oe;
import video.like.oeb;
import video.like.oqh;
import video.like.ozk;
import video.like.pgm;
import video.like.pkk;
import video.like.pkp;
import video.like.qdp;
import video.like.qiq;
import video.like.sph;
import video.like.t9b;
import video.like.tjf;
import video.like.tvi;
import video.like.u7e;
import video.like.vbs;
import video.like.vnn;
import video.like.vvj;
import video.like.vvk;
import video.like.wbb;
import video.like.wvk;
import video.like.yk3;

/* loaded from: /tmp/dex/classes30.dex */
public abstract class UserProfilePage extends BaseProfilePage implements vnn.y, y.z, g10.x, n4b {

    /* renamed from: A */
    private Runnable f9105A;

    /* renamed from: B */
    private boolean f9106B;

    /* renamed from: C */
    private HashMap f9107C;

    /* renamed from: d */
    @Nullable
    protected BaseProfilePageView f9108d;

    /* renamed from: f */
    UserInfoDataModel f9109f;

    /* renamed from: g */
    private p f9110g;

    /* renamed from: h */
    private int f9111h = -1;

    /* renamed from: i */
    private boolean f9112i = false;

    /* renamed from: j */
    protected oeb f9113j;

    /* renamed from: k */
    protected ProfileBgUpdateViewModel f9114k;

    /* renamed from: l */
    private KKUserInfo f9115l;

    /* renamed from: m */
    private awk f9116m;

    /* renamed from: n */
    protected ProfileGuideManagerProxy f9117n;

    /* renamed from: o */
    protected Runnable f9118o;

    /* renamed from: p */
    private ISubscribeResult f9119p;

    /* renamed from: q */
    private Runnable f9120q;

    /* renamed from: r */
    private UserInfoDataModel.v f9121r;

    /* renamed from: s */
    private final AtomicBoolean f9122s;

    /* renamed from: t */
    private ProfileShareBean f9123t;

    /* renamed from: s.b.p.page.UserProfilePage$v */
    final class C3590v implements g1i<dzk> {
        C3590v() {
        }

        public final void onChanged(Object obj) {
            UserProfilePage.this.f9108d.mo8058w((dzk) obj);
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$w */
    final class C3591w implements g1i<Integer> {
        C3591w() {
        }

        public final void onChanged(Object obj) {
            UserProfilePage.this.f9108d.m8025l0(((Integer) obj).intValue());
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$x */
    final class C3592x extends UserInfoDataModel.v {
        C3592x() {
        }

        /* renamed from: f */
        public final void m8205f(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestSuccess(847389);
            if (userProfilePage.c()) {
                return;
            }
            if (bArr.length <= 0) {
                userProfilePage.m8140V0(-1, "relation");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putByte("key_relationship_old", ((Byte) ((BaseProfilePage) userProfilePage).c.za().getValue()).byteValue());
            bundle.putByte("key_relationship_new", bArr[0]);
            z.y().w(bundle, "action_relationship_changed");
            byte b = bArr[0];
            byte b2 = bArr2[0];
            byte b3 = bArr3[0];
            userProfilePage.m8140V0(b, "relation");
            ((BaseProfilePage) userProfilePage).c.e9(new z.i(b));
            UserInfoStruct userInfoStructM8185g0 = userProfilePage.m8185g0();
            if (userInfoStructM8185g0 != null) {
                userProfilePage.f9108d.m8006c(userInfoStructM8185g0);
            }
            userProfilePage.f9108d.m7993N();
            userProfilePage.f9108d.m8029n0(b, Byte.valueOf(b2), Byte.valueOf(b3));
        }

        /* renamed from: g */
        public final void m8206g(int i) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestFail(518685, i);
            if (userProfilePage.c()) {
                return;
            }
            CompatBaseActivity unused = ((BaseProfilePage) userProfilePage).y;
            n();
            userProfilePage.m8140V0(1, "live_status");
            userProfilePage.f9122s.set(false);
        }

        /* renamed from: k */
        public final void m8207k() {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestFail(1802525, -1);
            if (userProfilePage.c()) {
                return;
            }
            userProfilePage.m8140V0(0, "rank_show");
            CompatBaseActivity unused = ((BaseProfilePage) userProfilePage).y;
            n();
        }

        /* renamed from: l */
        public final void m8208l(h6j h6jVar) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestSuccess(1802525);
            if (userProfilePage.c()) {
                return;
            }
            int i = (h6jVar == null || h6jVar.g <= 0) ? 0 : 1;
            if (i != 0) {
                userProfilePage.f9108d.m8019i0(h6jVar);
            }
            userProfilePage.m8140V0(i, "rank_show");
        }

        /* renamed from: m */
        public final void m8209m() {
            UserProfilePage.this.m8134Q0();
        }

        /* renamed from: v */
        public final void m8210v(HashMap<Integer, UserInfoStruct> map) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestSuccess(518685);
            if (userProfilePage.c()) {
                return;
            }
            UserInfoStruct userInfoStruct = new UserInfoStruct();
            int i = 1;
            userInfoStruct.copyValue(map.get(Integer.valueOf(userProfilePage.m8165B0().uintValue())), true);
            UserInfoStruct userInfoStructM8185g0 = userProfilePage.m8185g0();
            if (userInfoStructM8185g0 != null && !userInfoStructM8185g0.isMicStatusSame(userInfoStruct)) {
                userInfoStruct.micOwnerUid = userInfoStructM8185g0.micOwnerUid;
                userInfoStruct.micRoomId = userInfoStructM8185g0.micRoomId;
            }
            if (userInfoStruct.relation == -1) {
                userInfoStruct.relation = ((Byte) ((BaseProfilePage) userProfilePage).c.za().getValue()).byteValue();
            }
            userProfilePage.mo8195q0(userInfoStruct);
            if (!userProfilePage.m8167G0()) {
                userProfilePage.o(userInfoStruct);
            }
            UserInfoStruct userInfoStructM8185g02 = userProfilePage.m8185g0();
            if (userProfilePage.m8165B0() != null && !userProfilePage.m8165B0().isMyself() && userInfoStructM8185g02 != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("key_live_uid", userProfilePage.m8165B0().uintValue());
                sg.bigo.core.eventbus.z.y().w(bundle, "action_update_user_live_info");
            }
            if (!userProfilePage.m8165B0().isMyself() && !x.a() && userInfoStruct.roomId > 0) {
                i = 2;
            }
            if (userProfilePage.m8165B0().isMyself()) {
                String name = userInfoStruct.getName();
                AppExecutors.g().a(TaskType.IO, new oe(0, name, userInfoStruct.getDisplayHeadUrl()));
                hrp.u("AccountSwitcherProcess", "update account for nickName=" + name + ".");
                try {
                    yk3.O(userInfoStruct.getName());
                    yk3.N(userInfoStruct.middleHeadUrl);
                    yk3.H(userInfoStruct.bigHeadUrl);
                    yk3.I(userInfoStruct.bigoId);
                    int i2 = userInfoStruct.interestBirthYear;
                    dhb dhbVarG = vbs.G();
                    if (dhbVarG != null) {
                        try {
                            dhbVarG.p9(i2);
                        } catch (RemoteException unused) {
                        }
                    }
                    boolean z = userInfoStruct.profileAdEnable;
                    dhb dhbVarG2 = vbs.G();
                    if (dhbVarG2 != null) {
                        try {
                            dhbVarG2.s7(z);
                        } catch (RemoteException unused2) {
                        }
                    }
                    boolean z2 = userInfoStruct.monetizationSwitchEnable;
                    dhb dhbVarG3 = vbs.G();
                    if (dhbVarG3 != null) {
                        try {
                            dhbVarG3.g2(z2);
                        } catch (RemoteException unused3) {
                        }
                    }
                    boolean z3 = userInfoStruct.profileShowGender;
                    dhb dhbVarG4 = vbs.G();
                    if (dhbVarG4 != null) {
                        try {
                            dhbVarG4.e3(z3);
                        } catch (RemoteException unused4) {
                        }
                    }
                    boolean z4 = userInfoStruct.profileShowAge;
                    dhb dhbVarG5 = vbs.G();
                    if (dhbVarG5 != null) {
                        try {
                            dhbVarG5.t9(z4);
                        } catch (RemoteException unused5) {
                        }
                    }
                    sg.bigo.core.eventbus.z.y().w((Bundle) null, "video.like.action.MY_CONFIGLET_INFO_CHANGED");
                } catch (YYServiceUnboundException e) {
                    tjf.x("UserProfilePage", e.toString());
                }
                if (((BaseProfilePage) userProfilePage).y != null) {
                    r.y(((BaseProfilePage) userProfilePage).y, (q.y) null).z(ProfileAdViewModel.class).ck(userInfoStruct.monetizationSwitchEnable);
                }
            } else if (((BaseProfilePage) userProfilePage).y != null) {
                ProfileAdViewModel profileAdViewModelZ = r.y(((BaseProfilePage) userProfilePage).y, (q.y) null).z(ProfileAdViewModel.class);
                profileAdViewModelZ.ck(userInfoStruct.monetizationSwitchEnable);
                profileAdViewModelZ.dk(userInfoStruct.profileAdEnable);
                profileAdViewModelZ.fk(userInfoStruct);
            }
            userProfilePage.m8140V0(i, "live_status");
            if (!userProfilePage.m8165B0().isMyself()) {
                bor.v(Uid.from(userProfilePage.m8165B0().uintValue()).longValue());
            }
            ((BaseProfilePage) 
~~~

## sg/bigo/flashcall/AbstractC3868z.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.yy.iheima.outlets.PhoneCallLogData;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.beans.UserRegisterInfo;
import video.like.lh;

/* renamed from: sg.bigo.flashcall.z */
/* loaded from: /tmp/dex/classes28.dex */
public abstract class AbstractC3868z extends lh {

    /* renamed from: sg.bigo.flashcall.z$a */
    public static final class a extends AbstractC3868z {

        /* renamed from: x */
        @Nullable
        private final PhoneCallLogData f9695x;

        /* renamed from: y */
        @NotNull
        private final UserRegisterInfo f9696y;

        /* renamed from: z */
        @NotNull
        private final HashMap<String, String> f9697z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull HashMap<String, String> map, @NotNull UserRegisterInfo userRegisterInfo, @Nullable PhoneCallLogData phoneCallLogData) {
            super("RegWithPin", null);
            Intrinsics.checkNotNullParameter(map, "infos");
            Intrinsics.checkNotNullParameter(userRegisterInfo, "registerInfo");
            this.f9697z = map;
            this.f9696y = userRegisterInfo;
            this.f9695x = phoneCallLogData;
        }

        @NotNull
        /* renamed from: w */
        public final UserRegisterInfo m8822w() {
            return this.f9696y;
        }

        @NotNull
        /* renamed from: x */
        public final HashMap<String, String> m8823x() {
            return this.f9697z;
        }

        @Nullable
        /* renamed from: y */
        public final PhoneCallLogData m8824y() {
            return this.f9695x;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$b */
    public static final class b extends AbstractC3868z {
        public b() {
            super("TimeOut", null);
        }
    }

    /* renamed from: sg.bigo.flashcall.z$u */
    public static final class u extends AbstractC3868z {

        /* renamed from: x */
        @Nullable
        private final PhoneCallLogData f9698x;

        /* renamed from: y */
        private final short f9699y;

        /* renamed from: z */
        @NotNull
        private final String f9700z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull String str, short s2, @Nullable PhoneCallLogData phoneCallLogData) {
            super("LoginWithPinCode", null);
            Intrinsics.checkNotNullParameter(str, "pin");
            this.f9700z = str;
            this.f9699y = s2;
            this.f9698x = phoneCallLogData;
        }

        @NotNull
        /* renamed from: w */
        public final String m8825w() {
            return this.f9700z;
        }

        /* renamed from: x */
        public final short m8826x() {
            return this.f9699y;
        }

        @Nullable
        /* renamed from: y */
        public final PhoneCallLogData m8827y() {
            return this.f9698x;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$v */
    public static final class v extends AbstractC3868z {

        /* renamed from: z */
        private final long f9701z;

        public v(long j) {
            super("ListenFlashCall", null);
            this.f9701z = j;
        }

        /* renamed from: y */
        public final long m8828y() {
            return this.f9701z;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$w */
    public static final class w extends AbstractC3868z {
        public w() {
            super("GoToPhoneChannelPage", null);
        }
    }

    /* renamed from: sg.bigo.flashcall.z$x */
    public static final class x extends AbstractC3868z {

        /* renamed from: z */
        private final long f9702z;

        public x(long j) {
            super("GetFlashCallNumber", null);
            this.f9702z = j;
        }

        /* renamed from: y */
        public final long m8829y() {
            return this.f9702z;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$y */
    public static final class y extends AbstractC3868z {

        /* renamed from: x */
        @Nullable
        private final PhoneCallLogData f9703x;

        /* renamed from: y */
        private final short f9704y;

        /* renamed from: z */
        @NotNull
        private final String f9705z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull String str, short s2, @Nullable PhoneCallLogData phoneCallLogData) {
            super("CheckPinCodeAndSetPwd", null);
            Intrinsics.checkNotNullParameter(str, "pin");
            this.f9705z = str;
            this.f9704y = s2;
            this.f9703x = phoneCallLogData;
        }

        @NotNull
        /* renamed from: w */
        public final String m8830w() {
            return this.f9705z;
        }

        /* renamed from: x */
        public final short m8831x() {
            return this.f9704y;
        }

        @Nullable
        /* renamed from: y */
        public final PhoneCallLogData m8832y() {
            return this.f9703x;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$z */
    public static final class z extends AbstractC3868z {

        /* renamed from: y */
        private final boolean f9706y;

        /* renamed from: z */
        private final long f9707z;

        public z(long j, boolean z) {
            super("CheckCallLog", null);
            this.f9707z = j;
            this.f9706y = z;
        }

        /* renamed from: x */
        public final boolean m8833x() {
            return this.f9706y;
        }

        /* renamed from: y */
        public final long m8834y() {
            return this.f9707z;
        }
    }

    public AbstractC3868z(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("FlashCallVerifyAction/" + str);
    }
}

~~~

## sg/bigo/flashcall/C3854a.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.PhoneCallLogData;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import video.like.enf;
import video.like.hrp;
import video.like.rrp;
import video.like.uw2;
import video.like.yk3;
import video.like.zua;

/* renamed from: sg.bigo.flashcall.a */
/* loaded from: /tmp/dex/classes28.dex */
public final class C3854a implements zua {

    /* renamed from: x */
    final /* synthetic */ PhoneCallLogData f9660x;

    /* renamed from: y */
    final /* synthetic */ String f9661y;

    /* renamed from: z */
    final /* synthetic */ FlashCallVerifyViewModelImpl f9662z;

    C3854a(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, String str, PhoneCallLogData phoneCallLogData) {
        this.f9662z = flashCallVerifyViewModelImpl;
        this.f9661y = str;
        this.f9660x = phoneCallLogData;
    }

    /* renamed from: Wc */
    public final void m8778Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9662z;
        hrp.x("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin fail, error=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m8777yk().getOpType());
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8763nk(), new uw2(i, str, z, this.f9661y, this.f9660x));
        enf enfVarY = enf.y();
        enfVarY.o("flashcall_fail", String.valueOf(i));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
        enfVarY.w(441);
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m8779f4(@Nullable Map<Object, Object> map) throws RemoteException {
        int iA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9662z;
        enf.y().a(2, flashCallVerifyViewModelImpl.m8777yk().getOpType().toCodeVerificationSrc(), (jCurrentTimeMillis - flashCallVerifyViewModelImpl.m8765pk()) / 1000);
        enf enfVarY = enf.y();
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
        enfVarY.w(440);
        try {
            iA = yk3.A();
            try {
                yk3.P(flashCallVerifyViewModelImpl.m8777yk().getServerPhoneNum());
                sg.bigo.live.pref.z.x().b.a(flashCallVerifyViewModelImpl.m8777yk().getPhoneWithCountry());
            } catch (YYServiceUnboundException unused) {
            }
        } catch (YYServiceUnboundException unused2) {
            iA = 0;
        }
        hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin onOpSuccess, cur uid:" + iA);
        sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
        FlashCallVerifyViewModelImpl.m8738ak(flashCallVerifyViewModelImpl);
        sg.bigo.live.login.b.J(false);
        sg.bigo.live.login.b.E("7", (PinCodeType) null);
    }

    /* renamed from: z4 */
    public final void m8780z4() throws RemoteException {
    }
}

~~~

## sg/bigo/flashcall/C3856c.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.PhoneCallLogData;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import video.like.enf;
import video.like.hrp;
import video.like.rrp;
import video.like.sw2;
import video.like.tw2;
import video.like.yk3;
import video.like.zua;

/* renamed from: sg.bigo.flashcall.c */
/* loaded from: /tmp/dex/classes28.dex */
public final class C3856c implements zua {

    /* renamed from: w */
    final /* synthetic */ short f9664w;

    /* renamed from: x */
    final /* synthetic */ PhoneCallLogData f9665x;

    /* renamed from: y */
    final /* synthetic */ String f9666y;

    /* renamed from: z */
    final /* synthetic */ FlashCallVerifyViewModelImpl f9667z;

    C3856c(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, String str, PhoneCallLogData phoneCallLogData, short s2) {
        this.f9667z = flashCallVerifyViewModelImpl;
        this.f9666y = str;
        this.f9665x = phoneCallLogData;
        this.f9664w = s2;
    }

    /* renamed from: Wc */
    public final void m8782Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9667z;
        hrp.x("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd fail, reason=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m8777yk() + ".opType");
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8760lk(), new sw2(i, str, z, this.f9666y, this.f9665x, this.f9664w));
        enf enfVarY = enf.y();
        enfVarY.o("flashcall_fail", String.valueOf(i));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
        enfVarY.w(441);
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m8783f4(@Nullable Map<Object, Object> map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9667z;
        hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd onOpSuccess");
        sg.bigo.live.login.b.J(false);
        try {
            rrp.w();
            flashCallVerifyViewModelImpl.m8777yk().getServerPhoneNum();
            yk3.M();
            yk3.P(flashCallVerifyViewModelImpl.m8777yk().getServerPhoneNum());
        } catch (YYServiceUnboundException unused) {
        }
        enf.y().a(2, flashCallVerifyViewModelImpl.m8777yk().getOpType().toCodeVerificationSrc(), (System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()) / 1000);
        enf enfVarY = enf.y();
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m8765pk()));
        enfVarY.w(440);
        FlashCallVerifyViewModelImpl.m8738ak(flashCallVerifyViewModelImpl);
        sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8761mk(), new tw2(this.f9666y, this.f9665x));
    }

    /* renamed from: z4 */
    public final void m8784z4() throws RemoteException {
    }
}

~~~

## sg/bigo/flashcall/C3858e.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.util.Country;
import java.util.Map;
import kotlin.Unit;
import org.jetbrains.annotations.Nullable;
import sg.bigo.flashcall.AbstractC3868z;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import video.like.enf;
import video.like.hrp;
import video.like.nma;
import video.like.s29;

/* renamed from: sg.bigo.flashcall.e */
/* loaded from: /tmp/dex/classes28.dex */
public final class C3858e implements nma {

    /* renamed from: y */
    final /* synthetic */ long f9671y;

    /* renamed from: z */
    final /* synthetic */ FlashCallVerifyViewModelImpl f9672z;

    C3858e(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, long j) {
        this.f9672z = flashCallVerifyViewModelImpl;
        this.f9671y = j;
    }

    /* renamed from: Ug */
    public final void m8787Ug(int i, int i2) throws RemoteException {
        hrp.x("FlashCallVerifyViewModelImpl", "getFlashCallNumber onOpFailed " + i);
        sg.bigo.live.login.b.D("7", (PinCodeType) null);
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9672z;
        flashCallVerifyViewModelImpl.m8751Bk(flashCallVerifyViewModelImpl.m8770sk() + 1);
        enf enfVarY = enf.y();
        enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m8736Ak()));
        enfVarY.o("flashcall_fail", String.valueOf(i));
        enfVarY.o("required_pincode_type", String.valueOf(i2));
        enfVarY.o("get_pin_count", String.valueOf(flashCallVerifyViewModelImpl.m8770sk()));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - this.f9671y));
        enfVarY.w(460);
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8766qk(), new s29(i, i2));
        if (i == 2 || i == 11 || i == 13) {
            FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, "6");
            return;
        }
        if (i != 422) {
            FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, MakeCommonException.ERROR_CODE_OTHER);
            return;
        }
        enf enfVarY2 = enf.y();
        flashCallVerifyViewModelImpl.m8777yk().getPurePhone();
        Country country = flashCallVerifyViewModelImpl.m8777yk().getCountry();
        String str = country != null ? country.prefix : null;
        if (str == null) {
            str = "";
        }
        enfVarY2.d(str);
        FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, "4");
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m8788c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) throws RemoteException {
        hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber success, SMS template:" + str + ", c_code:" + i + " flashcallPrefix:" + str3 + " requiredPincodeType:" + i2);
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9672z;
        if (flashCallVerifyViewModelImpl.m8777yk().isSignUp()) {
            FlashCallVerifyViewModelImpl.m8745hk(flashCallVerifyViewModelImpl, "1");
        }
        long j3 = this.f9671y;
        if (str3 != null && str3.length() != 0) {
            FlashCallVerifyViewModelImpl.m8744gk(flashCallVerifyViewModelImpl, j3);
            flashCallVerifyViewModelImpl.m8749zk(j3, str3);
            flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8767rk(), Unit.z);
            return;
        }
        hrp.x("FlashCallVerifyViewModelImpl", "get pin code success, but flashcallPrefix is null:" + str3);
        flashCallVerifyViewModelImpl.m8751Bk(flashCallVerifyViewModelImpl.m8770sk() + 1);
        enf enfVarY = enf.y();
        enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m8736Ak()));
        enfVarY.o("flashcall_fail", MakeCommonException.ERROR_CODE_OTHER);
        enfVarY.o("get_pin_count", String.valueOf(flashCallVerifyViewModelImpl.m8770sk()));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - j3));
        enfVarY.w(460);
        flashCallVerifyViewModelImpl.e9(new AbstractC3868z.w());
    }
}

~~~

## sg/bigo/flashcall/C3860g.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import com.facebook.appevents.AppEventsLogger;
import com.yy.iheima.outlets.PhoneCallLogData;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import video.like.beans.UserRegisterInfo;
import video.like.enf;
import video.like.exl;
import video.like.fxl;
import video.like.hnf;
import video.like.hrp;
import video.like.rrp;
import video.like.w82;
import video.like.yk3;
import video.like.zua;

/* renamed from: sg.bigo.flashcall.g */
/* loaded from: /tmp/dex/classes28.dex */
public final class C3860g implements zua {

    /* renamed from: x */
    final /* synthetic */ PhoneCallLogData f9673x;

    /* renamed from: y */
    final /* synthetic */ FlashCallVerifyViewModelImpl f9674y;

    /* renamed from: z */
    final /* synthetic */ UserRegisterInfo f9675z;

    C3860g(UserRegisterInfo userRegisterInfo, FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, PhoneCallLogData phoneCallLogData) {
        this.f9675z = userRegisterInfo;
        this.f9674y = flashCallVerifyViewModelImpl;
        this.f9673x = phoneCallLogData;
    }

    /* renamed from: Wc */
    public final void m8789Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9674y;
        hrp.x("FlashCallVerifyViewModelImpl", "performRegWithPinReq fail, reason=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m8777yk().getOpType());
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8775wk(), new exl(i, str2));
        sg.bigo.live.login.b.G();
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m8790f4(@Nullable Map<Object, Object> map) throws RemoteException {
        UserRegisterInfo userRegisterInfo = this.f9675z;
        hrp.u("FlashCallVerifyViewModelImpl", "performRegWithPinReq onOpSuccess");
        try {
            yk3.G(userRegisterInfo, (String) null);
        } catch (YYServiceUnboundException unused) {
        }
        sg.bigo.live.login.b.J(true);
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f9674y;
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m8776xk(), new fxl(userRegisterInfo, this.f9673x));
        enf enfVarY = enf.y();
        enfVarY.o("phone_register_from", "2");
        enfVarY.w(129);
        sg.bigo.live.login.b.E("7", (PinCodeType) null);
        w82.y().getClass();
        w82.b("phone");
        Bundle bundle = new Bundle();
        bundle.putString("isNewUser", "1");
        bundle.putString("loginType", "255");
        AppEventsLogger.z zVar = AppEventsLogger.y;
        Context contextW = rrp.w();
        zVar.getClass();
        AppEventsLogger.z.y(contextW).y(bundle, "AdEvent_Login");
        rrp.w();
        hnf.y(12);
    }

    /* renamed from: z4 */
    public final void m8791z4() throws RemoteException {
    }
}

~~~

## sg/bigo/flashcall/C3865w.java

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY

~~~java
package sg.bigo.flashcall;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.LoginOperationType;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyParams;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.Utils;
import m.x.common.utils.network.x;
import org.jetbrains.annotations.NotNull;
import sg.bigo.flashcall.util.PhoneCallControlUtils;
import sg.bigo.live.config.ABSettingsConsumer;
import sg.bigo.live.config.ABSettingsDelegate;
import video.like.hrp;
import video.like.xc3;
import video.like.zja;

/* renamed from: sg.bigo.flashcall.w */
/* loaded from: /tmp/dex/classes28.dex */
public final class C3865w implements zja {

    /* renamed from: sg.bigo.flashcall.w$y */
    public /* synthetic */ class y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f9689z;

        static {
            int[] iArr = new int[LoginOperationType.values().length];
            try {
                iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginOperationType.VERIFY_SET_PASSWORD_PIN_CODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginOperationType.VERIFY_RESET_PWD_BY_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoginOperationType.SECURITY_VERIFY_BY_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LoginOperationType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9689z = iArr;
        }
    }

    /* renamed from: sg.bigo.flashcall.w$z */
    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    /* renamed from: w */
    private static boolean m8811w(LoginOperationType loginOperationType) {
        int i = y.f9689z[loginOperationType.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
            int i2 = xc3.z;
            return false;
        }
        hrp.u("FlashCallVerifyImpl", "isChannelSupport: opType:" + loginOperationType + " false");
        return true;
    }

    /* renamed from: x */
    public void m8812x(@NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull PhoneVerifyParams phoneVerifyParams, boolean z2) {
        Intrinsics.checkNotNullParameter(compatBaseActivity, "context");
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        hrp.u("FlashCallVerifyImpl", "startFlashCallVerify");
        FlashCallVerifyActivity.f9610r0.getClass();
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) FlashCallVerifyActivity.class);
        intent.putExtra("extra_param", (Parcelable) phoneVerifyParams);
        intent.putExtra("extra_force_request_permission", z2);
        compatBaseActivity.startActivity(intent);
    }

    /* renamed from: y */
    public boolean m8813y(@NotNull Activity activity, @NotNull LoginOperationType loginOperationType) {
        Intrinsics.checkNotNullParameter(activity, "act");
        Intrinsics.checkNotNullParameter(loginOperationType, "opType");
        m.x.common.utils.network.x.z.getClass();
        hrp.u("FlashCallVerifyImpl", "canShowFlashCallChannel hasSIMCard: " + x.z.w() + ", isAirModeOn:" + x.z.v(activity) + ",flashCallPermissionReqTime:" + sg.bigo.live.pref.z.x().R5.v() + ", DeniedPhonePermissions size:" + PhoneCallControlUtils.m8800x().size() + ", todayFlashCallFailedTime isToday:" + Utils.P(sg.bigo.live.pref.z.x().S5.v()) + ",todayFlashCallFailedCount:" + sg.bigo.live.pref.z.x().T5.v() + ",");
        if (m8811w(loginOperationType)) {
            return false;
        }
        boolean zW = x.z.w();
        int i = ABSettingsConsumer.n4;
        return ABSettingsDelegate.INSTANCE.isSupportFlashCallVerify() && zW && !x.z.v(activity);
    }

    /* renamed from: z */
    public boolean m8814z(@NotNull Activity activity, @NotNull LoginOperationType loginOperationType) {
        Intrinsics.checkNotNullParameter(activity, "act");
        Intrinsics.checkNotNullParameter(loginOperationType, "opType");
        m.x.common.utils.network.x.z.getClass();
        hrp.u("FlashCallVerifyImpl", "canUseFlashCall hasSIMCard: " + x.z.w() + ", isAirModeOn:" + x.z.v(activity) + ",flashCallPermissionReqTime:" + sg.bigo.live.pref.z.x().R5.v() + ", DeniedPhonePermissions size:" + PhoneCallControlUtils.m8800x().size() + ", todayFlashCallFailedTime isToday:" + Utils.P(sg.bigo.live.pref.z.x().S5.v()) + ",todayFlashCallFailedCount:" + sg.bigo.live.pref.z.x().T5.v() + ",");
        if (m8811w(loginOperationType)) {
            return false;
        }
        boolean zW = x.z.w();
        int i = ABSettingsConsumer.n4;
        if (!ABSettingsDelegate.INSTANCE.isSupportFlashCallVerify() || !zW || x.z.v(activity)) {
            return false;
        }
        if (Utils.P(sg.bigo.live.pref.z.x().S5.v())) {
            int iV = sg.bigo.live.pref.z.x().T5.v();
            FlashCallVerifyComponent.f9623j.getClass();
            if (iV >= ((Number) FlashCallVerifyComponent.f9624k.getValue()).intValue()) {
                return false;
            }
        }
        if (PhoneCallControlUtils.m8800x().size() != 0) {
            return sg.bigo.live.pref.z.x().R5.v() < 2 && (sg.bigo.live.pref.z.x().R5.v() <= 0 || PhoneCallControlUtils.m8802z(activity));
        }
        return true;
    }
}

~~~

## sg/bigo/flashcall/FlashCallVerifyComponent.java

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.LoginOperationType;
import com.yy.iheima.login.PinCodeVerifyActivityV2;
import com.yy.iheima.login.SignupPwActivity;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyChannelChooseActivity;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyParams;
import com.yy.iheima.login.phoneverifychannel.VerifyOverTimesDialog;
import com.yy.iheima.login.utils.LoginCommonErrorDialogKt;
import com.yy.iheima.outlets.PhoneCallLogData;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.util.Country;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import m.x.common.utils.Utils;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.arch.mvvm.ViewComponent;
import sg.bigo.flashcall.AbstractC3868z;
import sg.bigo.flashcall.C3866x;
import sg.bigo.flashcall.FlashCallVerifyComponent;
import sg.bigo.flashcall.InterfaceC3861u;
import sg.bigo.flashcall.util.PhoneCallControlUtils;
import sg.bigo.live.accountAuth.LoginForwardInterseptor;
import sg.bigo.live.accountAuth.h0;
import sg.bigo.live.bigostat.info.loginreg.StatValuePhonePageSource;
import sg.bigo.live.config.CloudSettingsDelegate;
import sg.bigo.live.login.LoginHelperKt;
import sg.bigo.live.setting.SimplifyPwSettingActivity;
import sg.bigo.live.setting.account.AccountDeletingDialog;
import sg.bigo.live.setting.multiaccount.AccountSwitcher;
import video.like.a92;
import video.like.axl;
import video.like.b39;
import video.like.beans.UserRegisterInfo;
import video.like.bxd;
import video.like.bxl;
import video.like.enf;
import video.like.exl;
import video.like.fxl;
import video.like.g18;
import video.like.hrp;
import video.like.ijq;
import video.like.kqd;
import video.like.oqh;
import video.like.p6m;
import video.like.pkp;
import video.like.rrp;
import video.like.s29;
import video.like.sf3;
import video.like.slf;
import video.like.sw2;
import video.like.tjf;
import video.like.tw2;
import video.like.uw2;
import video.like.vl0;
import video.like.wf3;
import video.like.yio;
import video.like.yk3;

@Metadata
@SourceDebugExtension({"SMAP\nFlashCallVerifyComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlashCallVerifyComponent.kt\nsg/bigo/flashcall/FlashCallVerifyComponent\n+ 2 ObjectExtension.kt\nsg/bigo/live/util/ObjectExtensionKt\n*L\n1#1,529:1\n62#2,5:530\n*S KotlinDebug\n*F\n+ 1 FlashCallVerifyComponent.kt\nsg/bigo/flashcall/FlashCallVerifyComponent\n*L\n297#1:530,5\n*E\n"})
/* loaded from: /tmp/dex/classes28.dex */
public final class FlashCallVerifyComponent extends ViewComponent {

    /* renamed from: j */
    @NotNull
    public static final C3850z f9623j = new C3850z(null);

    /* renamed from: k */
    @NotNull
    private static final kqd<Integer> f9624k = kotlin.x.y(new Function0<Integer>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent$Companion$oneDayFlashCallFailedMaxCount$2
        @NotNull
        /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m23807invoke() {
            return Integer.valueOf(CloudSettingsDelegate.INSTANCE.flashCallOneDayFailMaxCount());
        }
    });

    /* renamed from: b */
    @NotNull
    private final InterfaceC3861u f9625b;

    /* renamed from: c */
    @NotNull
    private final PhoneVerifyParams f9626c;

    /* renamed from: d */
    @NotNull
    private final FragmentManager f9627d;

    /* renamed from: f */
    @NotNull
    private final CompatBaseActivity<?> f9628f;

    /* renamed from: g */
    @NotNull
    private final C3866x f9629g;

    /* renamed from: h */
    @NotNull
    private final g18 f9630h;

    /* renamed from: i */
    private long f9631i;

    @Metadata
    @SourceDebugExtension({"SMAP\nFlashCallVerifyComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlashCallVerifyComponent.kt\nsg/bigo/flashcall/FlashCallVerifyComponent$onCreate$3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,529:1\n262#2,2:530\n262#2,2:532\n262#2,2:534\n*S KotlinDebug\n*F\n+ 1 FlashCallVerifyComponent.kt\nsg/bigo/flashcall/FlashCallVerifyComponent$onCreate$3\n*L\n110#1:530,2\n112#1:532,2\n123#1:534,2\n*E\n"})
    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$3 */
    static final class C38403 extends Lambda implements Function1<s29, Unit> {
        C38403() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(s29 s29Var, FlashCallVerifyComponent flashCallVerifyComponent, DialogInterface dialogInterface) {
            Intrinsics.checkNotNullParameter(s29Var, "$data");
            Intrinsics.checkNotNullParameter(flashCallVerifyComponent, "this$0");
            if (s29Var.m20279z() == 453) {
                flashCallVerifyComponent.m8727R0().e9(new AbstractC3868z.w());
                TextView textView = flashCallVerifyComponent.m8720K0().f17094u;
                Intrinsics.checkNotNullExpressionValue(textView, "tvTryOtherMethod");
                textView.setVisibility(0);
            }
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((s29) obj);
            return Unit.z;
        }

        public final void invoke(@NotNull final s29 s29Var) {
            Intrinsics.checkNotNullParameter(s29Var, "data");
            FlashCallVerifyComponent.this.m8723N0().S0();
            VerifyOverTimesDialog.z zVar = VerifyOverTimesDialog.Companion;
            int iM20279z = s29Var.m20279z();
            PinCodeType pinCodeType = PinCodeType.FLASH_CALL;
            zVar.getClass();
            if (VerifyOverTimesDialog.z.z(iM20279z, pinCodeType)) {
                FragmentManager fragmentManagerM8726Q0 = FlashCallVerifyComponent.this.m8726Q0();
                int codeVerificationSrc = FlashCallVerifyComponent.this.m8724O0().getOpType().toCodeVerificationSrc();
                int iM20279z2 = s29Var.m20279z();
                final FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
                VerifyOverTimesDialog.z.y(fragmentManagerM8726Q0, codeVerificationSrc, iM20279z2, new Function0<Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.3.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m23808invoke();
                        return Unit.z;
                    }

                    /* renamed from: invoke, reason: collision with other method in class */
                    public final void m23808invoke() {
                        PhoneVerifyChannelChooseActivity.z zVar2 = PhoneVerifyChannelChooseActivity.l0;
                        CompatBaseActivity compatBaseActivityW0 = flashCallVerifyComponent.w0();
                        Intrinsics.checkNotNull(compatBaseActivityW0, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
                        PhoneVerifyParams phoneVerifyParamsM8724O0 = flashCallVerifyComponent.m8724O0();
                        StatValuePhonePageSource.z zVar3 = StatValuePhonePageSource.Companion;
                        PinCodeType pinCodeType2 = PinCodeType.FLASH_CALL;
                        zVar3.getClass();
                        StatValuePhonePageSource statValuePhonePageSourceZ = StatValuePhonePageSource.z.z(pinCodeType2);
                        zVar2.getClass();
                        PhoneVerifyChannelChooseActivity.z.z(compatBaseActivityW0, phoneVerifyParamsM8724O0, statValuePhonePageSourceZ);
                    }
                });
                TextView textView = FlashCallVerifyComponent.this.m8720K0().f17094u;
                Intrinsics.checkNotNullExpressionValue(textView, "tvTryOtherMethod");
                textView.setVisibility(0);
                return;
            }
            if (s29Var.m20279z() == 525 && s29Var.m20278y() == PinCodeType.PIN_CODE.getValue()) {
                TextView textView2 = FlashCallVerifyComponent.this.m8720K0().f17094u;
                Intrinsics.checkNotNullExpressionValue(textView2, "tvTryOtherMethod");
                textView2.setVisibility(0);
                FlashCallVerifyComponent.this.m8723N0().S0();
                LoginHelperKt.a((Function0) null, FlashCallVerifyComponent.this.m8723N0(), FlashCallVerifyComponent.this.m8724O0(), pinCodeType);
                return;
            }
            if (s29Var.m20279z() != 522) {
                CompatBaseActivity<?> compatBaseActivityM8723N0 = FlashCallVerifyComponent.this.m8723N0();
                String strZ = p6m.z(s29Var.m20279z(), rrp.w());
                final FlashCallVerifyComponent flashCallVerifyComponent2 = FlashCallVerifyComponent.this;
                compatBaseActivityM8723N0.Ui(0, strZ, (MaterialDialog.a) null, new DialogInterface.OnDismissListener() { // from class: sg.bigo.flashcall.y
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        FlashCallVerifyComponent.C38403.invoke$lambda$0(s29Var, flashCallVerifyComponent2, dialogInterface);
                    }
                });
                FlashCallVerifyComponent.this.m8731V0();
            }
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$w */
    public static final class C3847w implements AccountDeletingDialog.y {

        /* renamed from: x */
        final /* synthetic */ PhoneCallLogData f9637x;

        /* renamed from: y */
        final /* synthetic */ String f9638y;

        C3847w(String str, PhoneCallLogData phoneCallLogData) {
            this.f9638y = str;
            this.f9637x = phoneCallLogData;
        }

        /* renamed from: z */
        public final void m8733z() {
            FlashCallVerifyComponent.this.m8727R0().e9(new AbstractC3868z.u(this.f9638y, (short) 64, this.f9637x));
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$x */
    public static final class C3848x implements a92 {
        C3848x() {
        }

        /* renamed from: z */
        public final void m8734z() {
            FlashCallVerifyComponent.this.m8723N0().finish();
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$y */
    public static final class C3849y implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ sw2 f9641y;

        C3849y(sw2 sw2Var) {
            this.f9641y = sw2Var;
        }

        /* renamed from: z */
        public final void m8735z() {
            FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
            if (flashCallVerifyComponent.m8724O0().getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || flashCallVerifyComponent.m8724O0().getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
                InterfaceC3861u interfaceC3861uM8727R0 = flashCallVerifyComponent.m8727R0();
                sw2 sw2Var = this.f9641y;
                interfaceC3861uM8727R0.e9(new AbstractC3868z.y(sw2Var.m20465w(), (short) 64, sw2Var.m20468z()));
            }
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$z */
    public static final class C3850z {
        public C3850z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashCallVerifyComponent(@NotNull bxd bxdVar, @NotNull InterfaceC3861u interfaceC3861u, @NotNull PhoneVerifyParams phoneVerifyParams, @NotNull FragmentManager fragmentManager, @NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull C3866x c3866x, @NotNull g18 g18Var) {
        super(bxdVar);
        Intrinsics.checkNotNullParameter(bxdVar, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interfaceC3861u, "viewModel");
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        Intrinsics.checkNotNullParameter(fragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullParameter(compatBaseActivity, "flashCallActivity");
        Intrinsics.checkNotNullParameter(c3866x, "countDownTimer");
        Intrinsics.checkNotNullParameter(g18Var, "binding");
        this.f9625b = interfaceC3861u;
        this.f9626c = phoneVerifyParams;
        this.f9627d = fragmentManager;
        this.f9628f = compatBaseActivity;
        this.f9629g = c3866x;
        this.f9630h = g18Var;
    }

    /* renamed from: F0 */
    public static final void m8715F0(FlashCallVerifyComponent flashCallVerifyComponent) {
        new LoginForwardInterseptor(0, 2, false, flashCallVerifyComponent.f9628f, (String) null).execute();
    }

    /* renamed from: H0 */
    public static final void m8717H0(FlashCallVerifyComponent flashCallVerifyComponent, UserRegisterInfo userRegisterInfo, PhoneCallLogData phoneCallLogData) {
        flashCallVerifyComponent.getClass();
        rrp.w();
        vl0.y(4);
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f9626c;
        String phoneWithCountry = phoneVerifyParams.getPhoneWithCountry();
        byte reportType = phoneVerifyParams.getReportType();
        String str = userRegisterInfo.pinCode
~~~

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.p007ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.gn4;

@gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {671}, m = "doCheckPinCodeAndSetPwd")
@Metadata
/* loaded from: /tmp/dex/classes28.dex */
final class FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    short S$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlashCallVerifyViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1> continuation) {
        super(continuation);
        this.this$0 = flashCallVerifyViewModelImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
        return this.this$0.m8747jk(null, (short) 0, null, this);
    }
}

~~~

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doRegCheckPinCode$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.p007ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.gn4;

@gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {475}, m = "doRegCheckPinCode")
@Metadata
/* loaded from: /tmp/dex/classes28.dex */
final class FlashCallVerifyViewModelImpl$doRegCheckPinCode$1 extends ContinuationImpl {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ FlashCallVerifyViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    FlashCallVerifyViewModelImpl$doRegCheckPinCode$1(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, Continuation<? super FlashCallVerifyViewModelImpl$doRegCheckPinCode$1> continuation) {
        super(continuation);
        this.this$0 = flashCallVerifyViewModelImpl;
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
        return this.this$0.m8759kk(null, null, this);
    }
}

~~~

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl.java

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import android.content.Context;
import com.p007ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import com.yy.iheima.login.LoginOperationType;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyParams;
import com.yy.iheima.outlets.PhoneCallLogData;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.HashMap;
import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.h0;
import m.x.common.utils.network.x;
import m.x.common.utils.sys.TelephonyInfo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.flashcall.AbstractC3868z;
import sg.bigo.flashcall.InterfaceC3861u;
import sg.bigo.flashcall.util.PhoneCallControlUtils;
import sg.bigo.flashcall.util.PhoneStateReceiver;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import video.like.axl;
import video.like.b39;
import video.like.beans.UserRegisterInfo;
import video.like.bxl;
import video.like.d6n;
import video.like.enf;
import video.like.exl;
import video.like.fxl;
import video.like.hrp;
import video.like.i9k;
import video.like.ktd;
import video.like.lh;
import video.like.rrp;
import video.like.s23;
import video.like.s29;
import video.like.sw2;
import video.like.tw2;
import video.like.uw2;
import video.like.xmn;
import video.like.yk3;

@SourceDebugExtension({"SMAP\nFlashCallVerifyViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlashCallVerifyViewModel.kt\nsg/bigo/flashcall/FlashCallVerifyViewModelImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,777:1\n1054#2:778\n1855#2,2:779\n*S KotlinDebug\n*F\n+ 1 FlashCallVerifyViewModel.kt\nsg/bigo/flashcall/FlashCallVerifyViewModelImpl\n*L\n439#1:778\n440#1:779,2\n*E\n"})
/* loaded from: /tmp/dex/classes28.dex */
final class FlashCallVerifyViewModelImpl extends xmn<InterfaceC3861u> implements InterfaceC3861u {

    /* renamed from: b */
    @NotNull
    private final sg.bigo.arch.mvvm.w<b39> f9643b;

    /* renamed from: c */
    @NotNull
    private final sg.bigo.arch.mvvm.w<bxl> f9644c;

    /* renamed from: d */
    @NotNull
    private final sg.bigo.arch.mvvm.w<axl> f9645d;

    /* renamed from: f */
    @NotNull
    private final sg.bigo.arch.mvvm.w<fxl> f9646f;

    /* renamed from: g */
    @NotNull
    private final sg.bigo.arch.mvvm.w<exl> f9647g;

    /* renamed from: h */
    @NotNull
    private final sg.bigo.arch.mvvm.w<uw2> f9648h;

    /* renamed from: i */
    @NotNull
    private final sg.bigo.arch.mvvm.w<tw2> f9649i;

    /* renamed from: j */
    @NotNull
    private final sg.bigo.arch.mvvm.w<sw2> f9650j;

    /* renamed from: k */
    @Nullable
    private h0 f9651k;

    /* renamed from: l */
    private long f9652l;

    /* renamed from: m */
    private int f9653m;

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Unit> f9654u;

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<s29> f9655v;

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Unit> f9656w;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Unit> f9657x;

    /* renamed from: y */
    @NotNull
    private final PhoneVerifyParams f9658y;

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyViewModelImpl$y */
    public /* synthetic */ class C3852y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f9659z;

        static {
            int[] iArr = new int[LoginOperationType.values().length];
            try {
                iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LoginOperationType.OPERATION_LOGIN_PIN_CODE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[LoginOperationType.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f9659z = iArr;
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyViewModelImpl$z */
    public static final class C3853z {
        public C3853z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C3853z(null);
    }

    public FlashCallVerifyViewModelImpl(@NotNull PhoneVerifyParams phoneVerifyParams) {
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        this.f9658y = phoneVerifyParams;
        this.f9657x = new sg.bigo.arch.mvvm.w<>();
        this.f9656w = new sg.bigo.arch.mvvm.w<>();
        this.f9655v = new sg.bigo.arch.mvvm.w<>();
        this.f9654u = new sg.bigo.arch.mvvm.w<>();
        this.f9643b = new sg.bigo.arch.mvvm.w<>();
        this.f9644c = new sg.bigo.arch.mvvm.w<>();
        this.f9645d = new sg.bigo.arch.mvvm.w<>();
        this.f9646f = new sg.bigo.arch.mvvm.w<>();
        this.f9647g = new sg.bigo.arch.mvvm.w<>();
        this.f9648h = new sg.bigo.arch.mvvm.w<>();
        this.f9649i = new sg.bigo.arch.mvvm.w<>();
        this.f9650j = new sg.bigo.arch.mvvm.w<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ak */
    public final boolean m8736Ak() {
        String strU = TelephonyInfo.u(0, rrp.w());
        if (strU == null) {
            strU = "";
        }
        String strU2 = TelephonyInfo.u(1, rrp.w());
        if (strU2 == null) {
            strU2 = "";
        }
        String strU3 = TelephonyInfo.u(2, rrp.w());
        String str = strU3 != null ? strU3 : "";
        PhoneVerifyParams phoneVerifyParams = this.f9658y;
        return StringsKt.o(strU, phoneVerifyParams.getPurePhone(), false) || StringsKt.o(phoneVerifyParams.getPurePhone(), strU, false) || StringsKt.o(strU2, phoneVerifyParams.getPurePhone(), false) || StringsKt.o(phoneVerifyParams.getPurePhone(), strU2, false) || StringsKt.o(str, phoneVerifyParams.getPurePhone(), false) || StringsKt.o(phoneVerifyParams.getPurePhone(), str, false);
    }

    /* renamed from: ak */
    public static final void m8738ak(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl) {
        int iA;
        hrp.u("FlashCallVerifyViewModelImpl", "checkVideoCommunityEntrance");
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
            iA = 0;
        }
        d6n.x(rrp.w(), iA, new C3855b(flashCallVerifyViewModelImpl));
    }

    /* renamed from: dk */
    public static final Object m8741dk(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, PhoneCallControlUtils.C3862z c3862z, PhoneCallLogData phoneCallLogData, boolean z, SuspendLambda suspendLambda) {
        String number;
        String number2;
        flashCallVerifyViewModelImpl.getClass();
        enf enfVarY = enf.y();
        enfVarY.o("is_time_out", String.valueOf(z));
        enfVarY.o("is_end_call", String.valueOf(c3862z.m8804x()));
        enfVarY.o("flashcall_prefix", InterfaceC3861u.z.m8795z());
        String strM8805y = "";
        if (phoneCallLogData == null || (number = phoneCallLogData.getNumber()) == null) {
            number = "";
        }
        enfVarY.o("call_log_number", number);
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f9658y;
        enfVarY.o("mobile_num", String.valueOf(phoneVerifyParams.getServerPhoneNum()));
        enfVarY.o("code_verification_src", String.valueOf(phoneVerifyParams.getOpType().toCodeVerificationSrc()));
        enfVarY.w(447);
        hrp.u("FlashCallVerifyViewModelImpl", "handleGotCalledNextStep endCallData:" + c3862z + ", callLog:" + phoneCallLogData);
        if (c3862z.m8804x() || phoneCallLogData != null) {
            InterfaceC3861u.z.m8793x("");
            InterfaceC3861u.z.m8792w(0L);
            if (c3862z.m8804x()) {
                strM8805y = c3862z.m8805y();
            } else if (phoneCallLogData != null && (number2 = phoneCallLogData.getNumber()) != null) {
                strM8805y = number2;
            }
            int i = C3852y.f9659z[phoneVerifyParams.getOpType().ordinal()];
            if (i != 2) {
                if (i == 3) {
                    Object objM8746ik = flashCallVerifyViewModelImpl.m8746ik(strM8805y, (short) 0, phoneCallLogData, suspendLambda);
                    return objM8746ik == CoroutineSingletons.COROUTINE_SUSPENDED ? objM8746ik : Unit.z;
                }
                if (i != 4) {
                    if (i == 5) {
                        Object objM8759kk = flashCallVerifyViewModelImpl.m8759kk(strM8805y, phoneCallLogData, suspendLambda);
                        return objM8759kk == CoroutineSingletons.COROUTINE_SUSPENDED ? objM8759kk : Unit.z;
                    }
                    hrp.x("FlashCallVerifyViewModelImpl", "endCallAction unknown opType:" + phoneVerifyParams.getOpType());
                }
            }
            Object objM8747jk = flashCallVerifyViewModelImpl.m8747jk(strM8805y, (short) 0, phoneCallLogData, suspendLambda);
            return objM8747jk == CoroutineSingletons.COROUTINE_SUSPENDED ? objM8747jk : Unit.z;
        }
        hrp.x("FlashCallVerifyViewModelImpl", "endCallAction error isEndCall:" + c3862z.m8804x() + " callLog:" + phoneCallLogData);
        enf enfVarY2 = enf.y();
        enfVarY2.o("is_end_call", String.valueOf(c3862z.m8804x() ? 1 : 0));
        enfVarY2.w(445);
        return Unit.z;
    }

    /* renamed from: gk */
    public static final void m8744gk(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, long j) {
        flashCallVerifyViewModelImpl.getClass();
        enf enfVarY = enf.y();
        enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m8736Ak()));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - j));
        PhoneStateReceiver.C3863z c3863z = PhoneStateReceiver.f9686y;
        Context contextW = rrp.w();
        c3863z.getClass();
        Integer numM8808z = PhoneStateReceiver.C3863z.m8808z(contextW);
        enfVarY.o("call_state", numM8808z != null ? numM8808z.toString() : null);
        enfVarY.w(449);
    }

    /* renamed from: hk */
    public static final void m8745hk(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, String str) {
        flashCallVerifyViewModelImpl.getClass();
        enf.y().E(str);
        enf enfVarY = enf.y();
        enfVarY.o("phone_register_from", "2");
        enfVarY.w(53);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: ik */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8746ik(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
        FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1 flashCallVerifyViewModelImpl$checkPinCodeForLogin$1;
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
        if (continuationImpl instanceof FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1) {
            flashCallVerifyViewModelImpl$checkPinCodeForLogin$1 = (FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1) continuationImpl;
            int i = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label;
            if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
                flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
            } else {
                flashCallVerifyViewModelImpl$checkPinCodeForLogin$1 = new FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1(this, continuationImpl);
            }
        }
        Object obj = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label;
        if (i2 == 0) {
            kotlin.u.y(obj);
            hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin pin:" + str);
            x.z zVar = m.x.common.utils.network.x.z;
            flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$0 = this;
            flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$1 = str;
            flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$2 = phoneCallLogData;
            flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.S$0 = s2;
            flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.label = 1;
            zVar.getClass();
            if (x.z.y(flashCallVerifyViewModelImpl$checkPinCodeForLogin$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            flashCallVerifyViewModelImpl = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            s2 = flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.S$0;
            phoneCallLogData = (PhoneCallLogData) flashCallVerifyView
~~~

## sg/bigo/uplinksms/AbstractC5376y.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import kotlin.jvm.internal.DefaultConstructorMarker;
import video.like.lh;

/* renamed from: sg.bigo.uplinksms.y */
/* loaded from: /tmp/dex/classes19.dex */
public abstract class AbstractC5376y extends lh {

    /* renamed from: sg.bigo.uplinksms.y$w */
    public static final class w extends AbstractC5376y {

        /* renamed from: z */
        private final short f14389z;

        public w() {
            this((short) 0, 1, null);
        }

        public w(short s2) {
            super("VerifyUplinkSmsPinCode", null);
            this.f14389z = s2;
        }

        public /* synthetic */ w(short s2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? (short) 0 : s2);
        }

        /* renamed from: y */
        public final short m14827y() {
            return this.f14389z;
        }
    }

    /* renamed from: sg.bigo.uplinksms.y$x */
    public static final class x extends AbstractC5376y {
        public x() {
            super("StartVerifyCountDown", null);
        }
    }

    /* renamed from: sg.bigo.uplinksms.y$y */
    public static final class y extends AbstractC5376y {
        public y() {
            super("OnBackPress", null);
        }
    }

    /* renamed from: sg.bigo.uplinksms.y$z */
    public static final class z extends AbstractC5376y {

        /* renamed from: z */
        private final boolean f14390z;

        public z(boolean z) {
            super("GetUplinkSmsPinCode", null);
            this.f14390z = z;
        }

        /* renamed from: y */
        public final boolean m14828y() {
            return this.f14390z;
        }
    }

    public AbstractC5376y(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("UplinkSmsSendAction/" + str);
    }
}

~~~

## sg/bigo/uplinksms/C5364a.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.os.IBinder;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.login.m;
import video.like.hrp;
import video.like.nma;
import video.like.q8q;
import video.like.r8q;
import video.like.rrp;

/* renamed from: sg.bigo.uplinksms.a */
/* loaded from: /tmp/dex/classes19.dex */
public final class C5364a implements nma {

    /* renamed from: y */
    final /* synthetic */ boolean f14366y;

    /* renamed from: z */
    final /* synthetic */ C5373v f14367z;

    C5364a(C5373v c5373v, boolean z) {
        this.f14367z = c5373v;
        this.f14366y = z;
    }

    /* renamed from: Ug */
    public final void m14789Ug(int i, int i2) {
        hrp.x("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
        C5373v c5373v = this.f14367z;
        c5373v.emit(c5373v.m14819ak(), new r8q(this.f14366y, i, i2));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m14790c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
        hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i + ", requiredPincodeType:" + i2);
        boolean z = this.f14366y;
        C5373v c5373v = this.f14367z;
        if (j2 == 0 || str4 == null || str4.length() == 0) {
            c5373v.emit(c5373v.m14819ak(), new r8q(z, 500, i2));
            return;
        }
        rrp.w();
        m.C(c5373v.m14821ck().getCountry(), c5373v.m14821ck().getPhoneVerifyParams().getPurePhone());
        c5373v.mo14815Eg(j2);
        c5373v.mo14816M1(str4);
        c5373v.emit(c5373v.m14820bk(), new q8q(z, str4, j2));
    }
}

~~~

## sg/bigo/uplinksms/C5365b.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.os.IBinder;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.login.m;
import video.like.hrp;
import video.like.nma;
import video.like.q8q;
import video.like.r8q;
import video.like.rrp;

/* renamed from: sg.bigo.uplinksms.b */
/* loaded from: /tmp/dex/classes19.dex */
public final class C5365b implements nma {

    /* renamed from: y */
    final /* synthetic */ boolean f14368y;

    /* renamed from: z */
    final /* synthetic */ C5373v f14369z;

    C5365b(C5373v c5373v, boolean z) {
        this.f14369z = c5373v;
        this.f14368y = z;
    }

    /* renamed from: Ug */
    public final void m14791Ug(int i, int i2) {
        hrp.x("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
        C5373v c5373v = this.f14369z;
        c5373v.emit(c5373v.m14819ak(), new r8q(this.f14368y, i, i2));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m14792c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
        hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i);
        boolean z = this.f14368y;
        C5373v c5373v = this.f14369z;
        if (j2 == 0 || str4 == null || str4.length() == 0) {
            c5373v.emit(c5373v.m14819ak(), new r8q(z, 500, i2));
            return;
        }
        rrp.w();
        m.C(c5373v.m14821ck().getCountry(), c5373v.m14821ck().getPhoneVerifyParams().getPurePhone());
        c5373v.mo14815Eg(j2);
        c5373v.mo14816M1(str4);
        c5373v.emit(c5373v.m14820bk(), new q8q(z, str4, j2));
    }
}

~~~

## sg/bigo/uplinksms/C5370g.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import video.like.hrp;
import video.like.o8q;
import video.like.p8q;
import video.like.yk3;
import video.like.zua;

/* renamed from: sg.bigo.uplinksms.g */
/* loaded from: /tmp/dex/classes19.dex */
public final class C5370g implements zua {

    /* renamed from: y */
    final /* synthetic */ long f14375y;

    /* renamed from: z */
    final /* synthetic */ UplinkSmsVerifyViewModelImpl f14376z;

    C5370g(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, long j) {
        this.f14376z = uplinkSmsVerifyViewModelImpl;
        this.f14375y = j;
    }

    /* renamed from: Wc */
    public final void m14805Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f14376z;
        hrp.x("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode fail, reason=" + i + ",data=" + str + ",mOpType=" + uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getPhoneVerifyParams().getOpType());
        uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m14776bk(), new o8q(i, str, this.f14375y));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m14806f4(@Nullable Map<Object, Object> map) throws RemoteException {
        UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f14376z;
        hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode onOpSuccess");
        try {
            yk3.P(uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getServerPhoneNum());
        } catch (YYServiceUnboundException unused) {
        }
        uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m14777ck(), new p8q(this.f14375y));
        uplinkSmsVerifyViewModelImpl.m14779dk().m14793c();
    }

    /* renamed from: z4 */
    public final void m14807z4() throws RemoteException {
    }
}

~~~

## sg/bigo/uplinksms/C5372u.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.os.IBinder;
import android.os.RemoteException;
import java.util.Map;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.login.m;
import video.like.hrp;
import video.like.hx3;
import video.like.nma;
import video.like.q8q;
import video.like.r8q;
import video.like.rrp;

/* renamed from: sg.bigo.uplinksms.u */
/* loaded from: /tmp/dex/classes19.dex */
public final class C5372u implements nma {

    /* renamed from: y */
    final /* synthetic */ boolean f14379y;

    /* renamed from: z */
    final /* synthetic */ C5373v f14380z;

    C5372u(C5373v c5373v, boolean z) {
        this.f14380z = c5373v;
        this.f14379y = z;
    }

    /* renamed from: Ug */
    public final void m14811Ug(int i, int i2) throws RemoteException {
        hrp.x("UplinkSmsSendViewModelImpl", "bindGetPin onOpFailed " + i + ", requiredPincodeType：" + i2);
        C5373v c5373v = this.f14380z;
        c5373v.emit(c5373v.m14819ak(), new r8q(this.f14379y, i, i2));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m14812c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) throws RemoteException {
        C5373v c5373v = this.f14380z;
        hrp.u("UplinkSmsSendViewModelImpl", "bindGetPin onOpSuccess, SMS template:" + str + ", businessType=" + ((int) c5373v.m14821ck().getBusinessType()));
        boolean z = this.f14379y;
        if (j2 == 0 || str4 == null || str4.length() == 0) {
            c5373v.emit(c5373v.m14819ak(), new r8q(z, 500, i2));
            return;
        }
        rrp.w();
        m.C(hx3.x(rrp.w(), c5373v.m14821ck().getCountryCode()), c5373v.m14821ck().getPhoneVerifyParams().getPurePhone());
        c5373v.mo14815Eg(j2);
        c5373v.mo14816M1(str4);
        c5373v.emit(c5373v.m14820bk(), new q8q(z, str4, j2));
    }
}

~~~

## sg/bigo/uplinksms/C5373v.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.text.TextUtils;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.likee.login.UplinkSmsSendParams;
import sg.bigo.uplinksms.AbstractC5376y;
import video.like.c8m;
import video.like.gn0;
import video.like.hrp;
import video.like.ktd;
import video.like.lh;
import video.like.oqh;
import video.like.q8q;
import video.like.r8q;
import video.like.sph;
import video.like.xmn;
import video.like.z8q;
import video.like.zm0;

/* renamed from: sg.bigo.uplinksms.v */
/* loaded from: /tmp/dex/classes19.dex */
final class C5373v extends xmn<z8q> implements z8q {

    /* renamed from: b */
    private long f14381b;

    /* renamed from: y */
    public UplinkSmsSendParams f14387y;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<String> f14386x = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Boolean> f14385w = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<q8q> f14384v = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r8q> f14383u = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: c */
    @NotNull
    private String f14382c = "";

    /* renamed from: sg.bigo.uplinksms.v$z */
    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new z(null);
    }

    @Override // video.like.z8q
    @NotNull
    /* renamed from: Bh */
    public final String mo14814Bh() {
        return this.f14382c;
    }

    @Override // video.like.z8q
    /* renamed from: Eg */
    public final void mo14815Eg(long j) {
        this.f14381b = j;
    }

    @Override // video.like.z8q
    /* renamed from: M1 */
    public final void mo14816M1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f14382c = str;
    }

    @Override // video.like.z8q
    /* renamed from: R */
    public final sg.bigo.arch.mvvm.w mo14817R() {
        return this.f14383u;
    }

    /* renamed from: Xj */
    public final void m14818Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        if (lhVar instanceof AbstractC5376y.z) {
            boolean zM14828y = ((AbstractC5376y.z) lhVar).m14828y();
            byte businessType = m14821ck().getBusinessType();
            sg.bigo.arch.mvvm.w<Boolean> wVar = this.f14385w;
            try {
                if (businessType == 6 || businessType == 5) {
                    emit(wVar, Boolean.valueOf(zM14828y));
                    zm0.m(m14821ck().getServerPhoneNum(), m14821ck().getBusinessType(), false, PinCodeType.UPLINK_SMS.getValue(), new C5372u(this, zM14828y));
                } else {
                    sg.bigo.arch.mvvm.w<String> wVar2 = this.f14386x;
                    if (businessType == 8) {
                        if (!sph.z(c8m.d(2131891168))) {
                            return;
                        }
                        if (TextUtils.isEmpty(m14821ck().getPhoneWithCountry())) {
                            String strA = oqh.a(2131888628, new Object[0]);
                            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                            wVar2.b(strA);
                        } else {
                            hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin: " + zM14828y);
                            boolean zN = sg.bigo.live.login.b.n(gn0.w());
                            emit(wVar, Boolean.valueOf(zM14828y));
                            ktd.u(m14821ck().getPhoneVerifyParams().getSecurityUid(), m14821ck().getBusinessType(), false, zN, PinCodeType.UPLINK_SMS.getValue(), new C5364a(this, zM14828y));
                        }
                    } else {
                        if (!sph.z(c8m.d(2131891168))) {
                            return;
                        }
                        if (TextUtils.isEmpty(m14821ck().getPhoneWithCountry())) {
                            String strA2 = oqh.a(2131888628, new Object[0]);
                            Intrinsics.checkNotNullExpressionValue(strA2, "getString(...)");
                            wVar2.b(strA2);
                        } else {
                            hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode: " + zM14828y);
                            boolean zN2 = sg.bigo.live.login.b.n(gn0.w());
                            emit(wVar, Boolean.valueOf(zM14828y));
                            ktd.v(m14821ck().getBusinessType(), PinCodeType.UPLINK_SMS.getValue(), m14821ck().getServerPhoneNum(), new C5365b(this, zM14828y), false, zN2);
                        }
                    }
                }
            } catch (YYServiceUnboundException unused) {
            }
        }
    }

    @NotNull
    /* renamed from: ak */
    public final sg.bigo.arch.mvvm.w<r8q> m14819ak() {
        return this.f14383u;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<q8q> m14820bk() {
        return this.f14384v;
    }

    @NotNull
    /* renamed from: ck */
    public final UplinkSmsSendParams m14821ck() {
        UplinkSmsSendParams uplinkSmsSendParams = this.f14387y;
        if (uplinkSmsSendParams != null) {
            return uplinkSmsSendParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @Override // video.like.z8q
    /* renamed from: dj */
    public final long mo14822dj() {
        return this.f14381b;
    }

    @Override // video.like.z8q
    /* renamed from: n0 */
    public final sg.bigo.arch.mvvm.w mo14823n0() {
        return this.f14384v;
    }

    @Override // video.like.z8q
    /* renamed from: y5 */
    public final sg.bigo.arch.mvvm.w mo14824y5() {
        return this.f14385w;
    }
}

~~~

## sg/bigo/uplinksms/UplinkSmsSendDialog.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.q;
import com.p007ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyChannelChooseActivity;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyParams;
import com.yy.iheima.outlets.PinCodeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.kt.common.DisplayUtilsKt;
import sg.bigo.likee.login.UplinkSmsSendDialogState;
import sg.bigo.likee.login.UplinkSmsSendParams;
import sg.bigo.live.bigostat.info.loginreg.StatValuePhonePageSource;
import sg.bigo.live.login.LoginHelperKt;
import sg.bigo.live.model.live.basedlg.LiveBaseDialog;
import sg.bigo.live.utils.LoginStateObserver;
import sg.bigo.live.widget.CommonLoadingViewV4;
import sg.bigo.uplinksms.AbstractC5376y;
import sg.bigo.uplinksms.UplinkSmsByOtherActivity;
import sg.bigo.uplinksms.UplinkSmsSendDialog;
import sg.bigo.uplinksms.UplinkSmsVerifyDialog;
import video.like.bgr;
import video.like.boh;
import video.like.c8m;
import video.like.enf;
import video.like.g96;
import video.like.hrp;
import video.like.kod;
import video.like.oqh;
import video.like.p6m;
import video.like.pkp;
import video.like.q8q;
import video.like.r8q;
import video.like.x8q;
import video.like.z8q;
import video.like.zl5;

@Metadata
@SourceDebugExtension({"SMAP\nUplinkSmsSendDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n+ 2 DisplayUtils.kt\nsg/bigo/kt/common/DisplayUtilsKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt\n*L\n1#1,427:1\n58#2:428\n71#2:429\n58#2:430\n71#2:431\n58#2:432\n71#2:433\n58#2:434\n71#2:435\n58#2:436\n58#2:437\n262#3,2:438\n262#3,2:440\n262#3,2:442\n262#3,2:459\n262#3,2:461\n262#3,2:463\n262#3,2:465\n262#3,2:467\n262#3,2:469\n262#3,2:471\n262#3,2:473\n262#3,2:475\n262#3,2:477\n262#3,2:479\n262#3,2:481\n262#3,2:483\n262#3,2:485\n262#3,2:487\n111#4:444\n99#4:445\n112#4:446\n111#4:447\n99#4:448\n112#4:449\n111#4:450\n99#4:451\n112#4:452\n111#4:453\n99#4:454\n112#4:455\n111#4:456\n99#4:457\n112#4:458\n*S KotlinDebug\n*F\n+ 1 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n85#1:428\n100#1:429\n100#1:430\n101#1:431\n101#1:432\n105#1:433\n105#1:434\n109#1:435\n109#1:436\n110#1:437\n221#1:438,2\n223#1:440,2\n225#1:442,2\n315#1:459,2\n317#1:461,2\n318#1:463,2\n319#1:465,2\n321#1:467,2\n324#1:469,2\n325#1:471,2\n326#1:473,2\n327#1:475,2\n329#1:477,2\n332#1:479,2\n334#1:481,2\n335#1:483,2\n336#1:485,2\n343#1:487,2\n227#1:444\n227#1:445\n227#1:446\n230#1:447\n230#1:448\n230#1:449\n248#1:450\n248#1:451\n248#1:452\n261#1:453\n261#1:454\n261#1:455\n275#1:456\n275#1:457\n275#1:458\n*E\n"})
/* loaded from: /tmp/dex/classes19.dex */
public final class UplinkSmsSendDialog extends LiveBaseDialog implements LoginStateObserver.z {

    @NotNull
    public static final C5351z Companion = new C5351z(null);

    @NotNull
    public static final String PARAMS_DATA = "params_data";

    @NotNull
    public static final String TAG = "UplinkSmsSendDialog";
    public kod binding;
    private boolean isOnceGotoSms;
    public UplinkSmsSendParams params;
    public x8q uplinkSmsConfigManagerViewModel;
    public z8q uplinkSmsSendViewModel;

    @Metadata
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$initVM$2 */
    static final class C53442 extends Lambda implements Function1<q8q, Unit> {
        C53442() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(UplinkSmsSendDialog uplinkSmsSendDialog) {
            Intrinsics.checkNotNullParameter(uplinkSmsSendDialog, "this$0");
            uplinkSmsSendDialog.getBinding().f19203x.x();
            uplinkSmsSendDialog.switchState(new UplinkSmsSendDialogState.SENT());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((q8q) obj);
            return Unit.z;
        }

        public final void invoke(@NotNull q8q q8qVar) {
            Intrinsics.checkNotNullParameter(q8qVar, "it");
            enf enfVarY = enf.y();
            enfVarY.o("sms_id", q8qVar.m19693y());
            enfVarY.w(506);
            if (q8qVar.m19694z()) {
                UplinkSmsSendDialog.this.sendSms(q8qVar);
                ConstraintLayout constraintLayout = UplinkSmsSendDialog.this.getBinding().f19202w;
                final UplinkSmsSendDialog uplinkSmsSendDialog = UplinkSmsSendDialog.this;
                constraintLayout.postDelayed(new Runnable() { // from class: sg.bigo.uplinksms.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        UplinkSmsSendDialog.C53442.invoke$lambda$0(uplinkSmsSendDialog);
                    }
                }, 1000L);
                return;
            }
            UplinkSmsSendDialog.this.getBinding().f19204y.x();
            if (!UplinkSmsSendDialog.this.getParams().isInOtherPage()) {
                CompatBaseActivity activity = UplinkSmsSendDialog.this.getActivity();
                CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
                if (compatBaseActivity != null) {
                    UplinkSmsSendDialog uplinkSmsSendDialog2 = UplinkSmsSendDialog.this;
                    UplinkSmsByOtherActivity.C5342z c5342z = UplinkSmsByOtherActivity.f14330j0;
                    UplinkSmsVerifyData uplinkSmsVerifyData = new UplinkSmsVerifyData(uplinkSmsSendDialog2.getParams(), uplinkSmsSendDialog2.getUplinkSmsSendViewModel().mo14822dj(), uplinkSmsSendDialog2.getUplinkSmsSendViewModel().mo14814Bh());
                    c5342z.getClass();
                    Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
                    Intrinsics.checkNotNullParameter(uplinkSmsVerifyData, "params");
                    Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) UplinkSmsByOtherActivity.class);
                    intent.putExtra("extra_param", uplinkSmsVerifyData);
                    compatBaseActivity.startActivity(intent);
                }
            }
            UplinkSmsSendDialog.this.dismissAllowingStateLoss();
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n276#2,21:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$u */
    public static final class ViewOnClickListenerC5346u implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f14336x;

        /* renamed from: y */
        final /* synthetic */ long f14337y;

        /* renamed from: z */
        final /* synthetic */ View f14338z;

        public ViewOnClickListenerC5346u(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f14338z = view;
            this.f14337y = j;
            this.f14336x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f14338z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f14337y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                PhoneVerifyChannelChooseActivity.z zVar = PhoneVerifyChannelChooseActivity.l0;
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f14336x;
                CompatBaseActivity activity = uplinkSmsSendDialog.getActivity();
                Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
                PhoneVerifyParams phoneVerifyParams = uplinkSmsSendDialog.getParams().getPhoneVerifyParams();
                StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.UPLINK;
                zVar.getClass();
                PhoneVerifyChannelChooseActivity.z.z(activity, phoneVerifyParams, statValuePhonePageSource);
                uplinkSmsSendDialog.dismissAllowingStateLoss();
                if (uplinkSmsSendDialog.getParams().isInOtherPage()) {
                    if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
                        enf enfVarY = enf.y();
                        enfVarY.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
                        enfVarY.w(521);
                        return;
                    }
                    return;
                }
                if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
                    enf enfVarY2 = enf.y();
                    enfVarY2.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
                    enfVarY2.w(519);
                } else {
                    enf enfVarY3 = enf.y();
                    enfVarY3.o("code_verification_src", String.valueOf(uplinkSmsSendDialog.getParams().getOpType().toCodeVerificationSrc()));
                    enfVarY3.w(518);
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n262#2,13:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$v */
    public static final class ViewOnClickListenerC5347v implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f14339x;

        /* renamed from: y */
        final /* synthetic */ long f14340y;

        /* renamed from: z */
        final /* synthetic */ View f14341z;

        public ViewOnClickListenerC5347v(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f14341z = view;
            this.f14340y = j;
            this.f14339x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f14341z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f14340y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f14339x;
                uplinkSmsSendDialog.getContext();
                if (boh.z() && !uplinkSmsSendDialog.checkIsLoadingAndToast()) {
                    if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
                        enf.y().w(510);
                    } else {
                        enf.y().w(486);
                    }
                    uplinkSmsSendDialog.getUplinkSmsSendViewModel().e9(new AbstractC5376y.z(false));
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n249#2,12:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$w */
    public static final class ViewOnClickListenerC5348w implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f14342x;

        /* renamed from: y */
        final /* synthetic */ long f14343y;

        /* renamed from: z */
        final /* synthetic */ View f14344z;

        public ViewOnClickListenerC5348w(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f14344z = view;
            this.f14343y = j;
            this.f14342x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f14344z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f14343y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis))
~~~

## sg/bigo/uplinksms/UplinkSmsVerifyDialog.java

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.RotateAnimation;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.q;
import com.p007ss.android.ttvecamera.TECameraResult;
import com.p007ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.FillPhoneNumberActivityV3;
import com.yy.iheima.login.LoginOperationType;
import com.yy.iheima.login.phoneverifychannel.PhoneVerifyParams;
import com.yy.iheima.login.utils.LoginCommonErrorDialogKt;
import com.yy.iheima.outlets.PhoneCallLogData;
import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m.x.common.utils.Utils;
import material.core.DialogAction;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.kt.common.DisplayUtilsKt;
import sg.bigo.likee.login.UplinkSmsSendDialogSource;
import sg.bigo.likee.login.UplinkSmsSendDialogState;
import sg.bigo.likee.login.UplinkSmsSendParams;
import sg.bigo.live.accountAuth.LoginForwardInterseptor;
import sg.bigo.live.model.live.basedlg.LiveBaseDialog;
import sg.bigo.live.setting.SimplifyPwSettingActivity;
import sg.bigo.live.setting.account.AccountDeletingDialog;
import sg.bigo.live.setting.multiaccount.AccountSwitcher;
import sg.bigo.uplinksms.AbstractC5376y;
import sg.bigo.uplinksms.UplinkSmsSendDialog;
import sg.bigo.uplinksms.UplinkSmsVerifyDialog;
import video.like.b9q;
import video.like.bgr;
import video.like.c8m;
import video.like.d6n;
import video.like.d9q;
import video.like.df;
import video.like.dhb;
import video.like.enf;
import video.like.g96;
import video.like.gxl;
import video.like.hrp;
import video.like.jh;
import video.like.lod;
import video.like.lw3;
import video.like.n9i;
import video.like.o7b;
import video.like.o8q;
import video.like.oqh;
import video.like.p8q;
import video.like.s23;
import video.like.vbs;
import video.like.vl0;
import video.like.wf3;
import video.like.xc3;
import video.like.yk3;
import video.like.zl5;

@Metadata
@SourceDebugExtension({"SMAP\nUplinkSmsVerifyDialog.kt\nKotlin\n*S Kotlin\n*F\n+ 1 UplinkSmsVerifyDialog.kt\nsg/bigo/uplinksms/UplinkSmsVerifyDialog\n+ 2 DisplayUtils.kt\nsg/bigo/kt/common/DisplayUtilsKt\n+ 3 ObjectExtension.kt\nsg/bigo/live/util/ObjectExtensionKt\n*L\n1#1,472:1\n58#2:473\n71#2:474\n58#2:475\n23#3,4:476\n30#3,4:480\n*S KotlinDebug\n*F\n+ 1 UplinkSmsVerifyDialog.kt\nsg/bigo/uplinksms/UplinkSmsVerifyDialog\n*L\n99#1:473\n111#1:474\n111#1:475\n131#1:476,4\n134#1:480,4\n*E\n"})
/* loaded from: /tmp/dex/classes19.dex */
public final class UplinkSmsVerifyDialog extends LiveBaseDialog {

    @NotNull
    public static final C5361z Companion = new C5361z(null);

    @NotNull
    public static final String PARAMS_DATA = "params_data";

    @NotNull
    public static final String TAG = "UplinkSmsVerifyDialog";
    public static final int TIME_TO_SEND_REQ = 5;
    public lod binding;
    private int lastCheckPinFailedCode = 500;
    public UplinkSmsVerifyData params;
    public d9q uplinkSmsVerifyViewModel;

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$y */
    public static final class C5360y implements o7b {
        C5360y() {
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        public final void onOpFailed(int i) throws RemoteException {
            UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
            if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
                uplinkSmsVerifyDialog.doLoginForward();
            }
        }

        /* renamed from: w */
        public final void m14769w() throws RemoteException {
            UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
            if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
                uplinkSmsVerifyDialog.doLoginForward();
            }
        }
    }

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$z */
    public static final class C5361z {
        public C5361z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        /* renamed from: z */
        public static void m14770z(@NotNull Activity activity, @NotNull UplinkSmsVerifyData uplinkSmsVerifyData) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uplinkSmsVerifyData, "data");
            UplinkSmsVerifyDialog uplinkSmsVerifyDialog = new UplinkSmsVerifyDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("params_data", uplinkSmsVerifyData);
            uplinkSmsVerifyDialog.setArguments(bundle);
            uplinkSmsVerifyDialog.show(activity instanceof CompatBaseActivity ? (CompatBaseActivity) activity : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkVideoCommunityEntrance() {
        int iA;
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
            iA = 0;
        }
        d6n.x(getContext(), iA, new C5360y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doLoginForward() {
        CompatBaseActivity activity = getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
        if (compatBaseActivity == null || compatBaseActivity.isFinishing()) {
            return;
        }
        new LoginForwardInterseptor(0, 2, false, compatBaseActivity, (String) null).execute();
    }

    private final void initVM() {
        if (getParams().getSendParams().getUplinkSource() instanceof UplinkSmsSendDialogSource.SELF) {
            UplinkSmsVerifyData params = getParams();
            Intrinsics.checkNotNullParameter(this, "viewModelStoreOwner");
            Intrinsics.checkNotNullParameter(params, "params");
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImplZ = new q(this, new C5367d()).z(UplinkSmsVerifyViewModelImpl.class);
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = uplinkSmsVerifyViewModelImplZ;
            uplinkSmsVerifyViewModelImpl.getClass();
            Intrinsics.checkNotNullParameter(params, "<set-?>");
            uplinkSmsVerifyViewModelImpl.f14363y = params;
            setUplinkSmsVerifyViewModel(uplinkSmsVerifyViewModelImplZ);
        } else {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                dismissAllowingStateLoss();
            } else {
                UplinkSmsVerifyData params2 = getParams();
                Intrinsics.checkNotNullParameter(activity, "viewModelStoreOwner");
                Intrinsics.checkNotNullParameter(params2, "params");
                UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImplZ2 = new q(activity, new C5367d()).z(UplinkSmsVerifyViewModelImpl.class);
                UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl2 = uplinkSmsVerifyViewModelImplZ2;
                uplinkSmsVerifyViewModelImpl2.getClass();
                Intrinsics.checkNotNullParameter(params2, "<set-?>");
                uplinkSmsVerifyViewModelImpl2.f14363y = params2;
                setUplinkSmsVerifyViewModel(uplinkSmsVerifyViewModelImplZ2);
            }
        }
        getUplinkSmsVerifyViewModel().mo14774Pi().w(this, new Function1<p8q, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.1

            /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$initVM$1$z */
            public /* synthetic */ class z {

                /* renamed from: z */
                public static final /* synthetic */ int[] f14351z;

                static {
                    int[] iArr = new int[LoginOperationType.values().length];
                    try {
                        iArr[LoginOperationType.VERIFY_RESET_PWD_BY_CODE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[LoginOperationType.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[LoginOperationType.SECURITY_VERIFY_BY_CODE.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    f14351z = iArr;
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((p8q) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull p8q p8qVar) {
                int i;
                Intrinsics.checkNotNullParameter(p8qVar, "it");
                hrp.u(UplinkSmsVerifyDialog.TAG, ": checkPinSuccess ");
                FragmentActivity activity2 = UplinkSmsVerifyDialog.this.getActivity();
                if (activity2 == null) {
                    return;
                }
                UplinkSmsVerifyDialog.this.checkVideoCommunityEntrance();
                if (!UplinkSmsVerifyDialog.this.getParams().getSendParams().isInOtherPage()) {
                    activity2.setResult(-1);
                }
                if (UplinkSmsVerifyDialog.this.getParams().getSendParams().isInOtherPage()) {
                    enf enfVarY = enf.y();
                    enfVarY.o("sms_check_time", String.valueOf(System.currentTimeMillis() - p8qVar.m19297z()));
                    enfVarY.w(495);
                } else {
                    enf enfVarY2 = enf.y();
                    enfVarY2.o("sms_check_time", String.valueOf(System.currentTimeMillis() - p8qVar.m19297z()));
                    enfVarY2.w(488);
                }
                int i2 = z.f14351z[UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType().ordinal()];
                if (i2 == 1 || i2 == 2) {
                    LoginOperationType opType = UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType();
                    LoginOperationType loginOperationType = LoginOperationType.OPERATION_FORGET_PW;
                    if (opType == loginOperationType) {
                        sg.bigo.live.login.b.J(false);
                        sg.bigo.live.login.b.E("10", (PinCodeType) null);
                    }
                    if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() == LoginOperationType.VERIFY_RESET_PWD_BY_CODE) {
                        i = 15;
                    } else if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() == loginOperationType) {
                        i = 14;
                    } else {
                        int i3 = xc3.z;
                        i = 1;
                    }
                    SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
                    String phoneWithCountry = UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry();
                    byte businessType = UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType();
                    String strValueOf = String.valueOf(UplinkSmsVerifyDialog.this.getParams().getInBoundCode());
                    int value = PinCodeType.UPLINK_SMS.getValue();
                    zVar.getClass();
                    SimplifyPwSettingActivity.z.w(activity2, phoneWithCountry, businessType, i, strValueOf, value, (PhoneCallLogData) null, (byte[]) null);
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    activity2.finish();
                    return;
                }
                if (i2 == 3) {
                    if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType() != 5 && UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType() != 6) {
                        FillPhoneNumberActivityV3.q0.z(3, activity2);
                        UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                        if (UplinkSmsVerifyDialog.this.getParams().getSendParams().isInOtherPage()) {
                            activity2.finish();
                            return;
                        }
                        return;
                    }
                    n9i.z();
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    activity2.finish();
                    if (!df.x()) {
                        SimplifyPwSettingActivity.z.v(SimplifyPwSettingActivity.l0, activity2, UplinkS
~~~

## sg/bigo/uplinksms/UplinkSmsVerifyViewModelImpl$checkPinCode$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.ew3;
import video.like.gn4;
import video.like.hrp;
import video.like.s23;
import video.like.zm0;

@gn4(c = "sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$checkPinCode$1", f = "UplinkSmsVerifyViewModel.kt", l = {}, m = "invokeSuspend")
@Metadata
/* loaded from: /tmp/dex/classes19.dex */
final class UplinkSmsVerifyViewModelImpl$checkPinCode$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ short $extraFlag;
    int label;
    final /* synthetic */ UplinkSmsVerifyViewModelImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UplinkSmsVerifyViewModelImpl$checkPinCode$1(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, short s2, Continuation<? super UplinkSmsVerifyViewModelImpl$checkPinCode$1> continuation) {
        super(2, continuation);
        this.this$0 = uplinkSmsVerifyViewModelImpl;
        this.$extraFlag = s2;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this.this$0, this.$extraFlag, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        kotlin.u.y(obj);
        byte reportType = this.this$0.m14782gk().getSendParams().getPhoneVerifyParams().getReportType();
        if (reportType == 5 || reportType == 6) {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.this$0;
            hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinAndBindPhone param:" + uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundPhone());
            try {
                zm0.n(uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getServerPhoneNum(), (int) uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundCode(), uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getPhoneVerifyParams().getReportType(), new C5368e(uplinkSmsVerifyViewModelImpl, System.currentTimeMillis()));
            } catch (YYServiceUnboundException e) {
                hrp.w("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone error", e);
            }
        } else if (reportType == 8) {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl2 = this.this$0;
            uplinkSmsVerifyViewModelImpl2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int securityUid = uplinkSmsVerifyViewModelImpl2.m14782gk().getSendParams().getPhoneVerifyParams().getSecurityUid();
            byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl2.m14782gk().getInBoundCode()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            s23.u(securityUid, bytes, PinCodeType.UPLINK_SMS.getValue(), new C5369f(uplinkSmsVerifyViewModelImpl2, jCurrentTimeMillis));
        } else {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl3 = this.this$0;
            short s2 = this.$extraFlag;
            hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode param:" + uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl3.m14782gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl3.m14782gk().getInBoundPhone());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean z = uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
            long serverPhoneNum = uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams().getServerPhoneNum();
            byte[] bytes2 = String.valueOf(uplinkSmsVerifyViewModelImpl3.m14782gk().getInBoundCode()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            s23.v(serverPhoneNum, bytes2, uplinkSmsVerifyViewModelImpl3.m14782gk().getSendParams().getPhoneVerifyParams().getReportType(), s2, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C5370g(uplinkSmsVerifyViewModelImpl3, jCurrentTimeMillis2));
        }
        return Unit.z;
    }
}

~~~

## sg/bigo/uplinksms/UplinkSmsVerifyViewModelImpl.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import com.yy.iheima.outlets.PinCodeType;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.concurrent.CancellationException;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.uplinksms.AbstractC5376y;
import sg.bigo.uplinksms.C5366c;
import video.like.d9q;
import video.like.enf;
import video.like.gxl;
import video.like.hrp;
import video.like.kqd;
import video.like.lh;
import video.like.lw3;
import video.like.o8q;
import video.like.p8q;
import video.like.s23;
import video.like.xmn;

/* loaded from: /tmp/dex/classes19.dex */
final class UplinkSmsVerifyViewModelImpl extends xmn<d9q> implements d9q {

    /* renamed from: b */
    @NotNull
    private final sg.bigo.arch.mvvm.w<lw3> f14354b;

    /* renamed from: c */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f14355c;

    /* renamed from: d */
    @NotNull
    private final kqd f14356d;

    /* renamed from: f */
    @Nullable
    private h0 f14357f;

    /* renamed from: g */
    @NotNull
    private final C5362y f14358g;

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<gxl> f14359u;

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<o8q> f14360v;

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<p8q> f14361w;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<String> f14362x;

    /* renamed from: y */
    public UplinkSmsVerifyData f14363y;

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$y */
    public static final class C5362y implements C5366c.y {

        /* renamed from: z */
        private long f14365z = System.currentTimeMillis();

        C5362y() {
        }

        @Override // sg.bigo.uplinksms.C5366c.y
        public final void onFinish(boolean z) {
            hrp.u("UplinkSmsVerifyViewModelImpl", "sendTimerListener onFinish finishByUser:" + z);
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = UplinkSmsVerifyViewModelImpl.this;
            uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m14780ek(), new lw3(z, this.f14365z));
            uplinkSmsVerifyViewModelImpl.m14779dk().w();
            if (z) {
                uplinkSmsVerifyViewModelImpl.m14784ik();
            }
        }

        @Override // sg.bigo.uplinksms.C5366c.y
        public final void onRemainTime(int i) {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = UplinkSmsVerifyViewModelImpl.this;
            uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m14781fk(), Integer.valueOf(i));
            if ((i + 1) % 5 == 0) {
                uplinkSmsVerifyViewModelImpl.e9(new AbstractC5376y.w((short) 0, 1, null));
            }
        }

        @Override // sg.bigo.uplinksms.C5366c.y
        public final void onStart() {
            this.f14365z = System.currentTimeMillis();
        }

        /* renamed from: z */
        public final long m14788z() {
            return this.f14365z;
        }
    }

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$z */
    public static final class C5363z {
        public C5363z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5363z(null);
    }

    public UplinkSmsVerifyViewModelImpl() {
        new sg.bigo.arch.mvvm.w();
        this.f14362x = new sg.bigo.arch.mvvm.w<>();
        this.f14361w = new sg.bigo.arch.mvvm.w<>();
        this.f14360v = new sg.bigo.arch.mvvm.w<>();
        this.f14359u = new sg.bigo.arch.mvvm.w<>();
        this.f14354b = new sg.bigo.arch.mvvm.w<>();
        this.f14355c = new sg.bigo.arch.mvvm.w<>();
        this.f14356d = kotlin.x.y(new Function0<C5366c>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$countDownTimer$2
            {
                super(0);
            }

            @NotNull
            public final C5366c invoke() {
                return new C5366c(this.this$0.m14782gk().getSendParams().getPhoneWithCountry());
            }
        });
        this.f14358g = new C5362y();
    }

    /* renamed from: ak */
    public static final void m14772ak(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, long j) {
        uplinkSmsVerifyViewModelImpl.getClass();
        hrp.u("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone");
        try {
            boolean z = uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
            long serverPhoneNum = uplinkSmsVerifyViewModelImpl.m14782gk().getSendParams().getServerPhoneNum();
            byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl.m14782gk().getInBoundCode()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            s23.v(serverPhoneNum, bytes, (byte) 5, (short) 0, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C5371h(uplinkSmsVerifyViewModelImpl, j));
        } catch (YYServiceUnboundException e) {
            hrp.w("UplinkSmsVerifyViewModelImpl", "regetCookie error", e);
        }
    }

    @Override // video.like.d9q
    /* renamed from: Fd */
    public final sg.bigo.arch.mvvm.w mo14773Fd() {
        return this.f14355c;
    }

    @Override // video.like.d9q
    /* renamed from: Pi */
    public final sg.bigo.arch.mvvm.w mo14774Pi() {
        return this.f14361w;
    }

    /* renamed from: Xj */
    public final void m14775Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        if (!(lhVar instanceof AbstractC5376y.w)) {
            if (lhVar instanceof AbstractC5376y.x) {
                m14779dk().m14794d(this.f14358g);
                m14779dk().m14795e();
                return;
            } else {
                if (lhVar instanceof AbstractC5376y.y) {
                    m14779dk().w();
                    m14784ik();
                    return;
                }
                return;
            }
        }
        short sM14827y = ((AbstractC5376y.w) lhVar).m14827y();
        hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinCode opType:" + m14782gk().getSendParams().getPhoneVerifyParams().getOpType() + ", businessType:" + ((int) m14782gk().getSendParams().getPhoneVerifyParams().getReportType()));
        JobSupport jobSupport = this.f14357f;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        this.f14357f = kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this, sM14827y, null), 3);
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<o8q> m14776bk() {
        return this.f14360v;
    }

    @NotNull
    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w<p8q> m14777ck() {
        return this.f14361w;
    }

    @Override // video.like.d9q
    /* renamed from: dc */
    public final sg.bigo.arch.mvvm.w mo14778dc() {
        return this.f14354b;
    }

    @NotNull
    /* renamed from: dk */
    public final C5366c m14779dk() {
        return (C5366c) this.f14356d.getValue();
    }

    @NotNull
    /* renamed from: ek */
    public final sg.bigo.arch.mvvm.w<lw3> m14780ek() {
        return this.f14354b;
    }

    @NotNull
    /* renamed from: fk */
    public final sg.bigo.arch.mvvm.w<Integer> m14781fk() {
        return this.f14355c;
    }

    @NotNull
    /* renamed from: gk */
    public final UplinkSmsVerifyData m14782gk() {
        UplinkSmsVerifyData uplinkSmsVerifyData = this.f14363y;
        if (uplinkSmsVerifyData != null) {
            return uplinkSmsVerifyData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @NotNull
    /* renamed from: hk */
    public final sg.bigo.arch.mvvm.w<gxl> m14783hk() {
        return this.f14359u;
    }

    /* renamed from: ik */
    public final void m14784ik() {
        boolean zIsInOtherPage = m14782gk().getSendParams().isInOtherPage();
        C5362y c5362y = this.f14358g;
        if (zIsInOtherPage) {
            enf enfVarY = enf.y();
            enfVarY.o("sms_check_time", String.valueOf(System.currentTimeMillis() - c5362y.m14788z()));
            enfVarY.w(513);
        } else {
            enf enfVarY2 = enf.y();
            enfVarY2.o("sms_check_time", String.valueOf(System.currentTimeMillis() - c5362y.m14788z()));
            enfVarY2.w(511);
        }
    }

    @Override // video.like.d9q
    /* renamed from: k9 */
    public final sg.bigo.arch.mvvm.w mo14785k9() {
        return this.f14359u;
    }

    @Override // video.like.d9q
    /* renamed from: m9 */
    public final sg.bigo.arch.mvvm.w mo14786m9() {
        return this.f14360v;
    }

    @Override // video.like.d9q
    /* renamed from: x1 */
    public final sg.bigo.arch.mvvm.w mo14787x1() {
        return this.f14362x;
    }
}

~~~

## video/like/axl.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class axl {

    /* renamed from: z */
    private final int f14955z;

    public axl(int i) {
        this.f14955z = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof axl) && this.f14955z == ((axl) obj).f14955z;
    }

    public final int hashCode() {
        return this.f14955z;
    }

    @NotNull
    public final String toString() {
        return "RegCheckPinCodeFailedData(reason=" + this.f14955z + ")";
    }

    /* renamed from: z */
    public final int m15572z() {
        return this.f14955z;
    }
}

~~~

## video/like/b39.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class b39 {

    /* renamed from: y */
    private final boolean f14992y;

    /* renamed from: z */
    private final int f14993z;

    public b39(int i, boolean z) {
        this.f14993z = i;
        this.f14992y = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b39)) {
            return false;
        }
        b39 b39Var = (b39) obj;
        return this.f14993z == b39Var.f14993z && this.f14992y == b39Var.f14992y;
    }

    public final int hashCode() {
        return (this.f14993z * 31) + (this.f14992y ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        return "GetSmsPinCodeFailedData(reason=" + this.f14993z + ", finishWhenFailed=" + this.f14992y + ")";
    }

    /* renamed from: y */
    public final int m15582y() {
        return this.f14993z;
    }

    /* renamed from: z */
    public final boolean m15583z() {
        return this.f14992y;
    }
}

~~~

## video/like/bxl.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import com.yy.iheima.outlets.PhoneCallLogData;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class bxl {

    /* renamed from: w */
    @Nullable
    private final PhoneCallLogData f15346w;

    /* renamed from: x */
    @Nullable
    private final byte[] f15347x;

    /* renamed from: y */
    @Nullable
    private final byte[] f15348y;

    /* renamed from: z */
    @NotNull
    private final String f15349z;

    public bxl(@NotNull String str, @Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable PhoneCallLogData phoneCallLogData) {
        Intrinsics.checkNotNullParameter(str, "pinCodeStr");
        this.f15349z = str;
        this.f15348y = bArr;
        this.f15347x = bArr2;
        this.f15346w = phoneCallLogData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bxl)) {
            return false;
        }
        bxl bxlVar = (bxl) obj;
        return Intrinsics.areEqual(this.f15349z, bxlVar.f15349z) && Intrinsics.areEqual(this.f15348y, bxlVar.f15348y) && Intrinsics.areEqual(this.f15347x, bxlVar.f15347x) && Intrinsics.areEqual(this.f15346w, bxlVar.f15346w);
    }

    public final int hashCode() {
        int iHashCode = this.f15349z.hashCode() * 31;
        byte[] bArr = this.f15348y;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.f15347x;
        int iHashCode3 = (iHashCode2 + (bArr2 == null ? 0 : Arrays.hashCode(bArr2))) * 31;
        PhoneCallLogData phoneCallLogData = this.f15346w;
        return iHashCode3 + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "RegCheckPinCodeSucceedData(pinCodeStr=" + this.f15349z + ", cookie=" + Arrays.toString(this.f15348y) + ", salt=" + Arrays.toString(this.f15347x) + ", callLog=" + this.f15346w + ")";
    }

    @Nullable
    /* renamed from: w */
    public final byte[] m15763w() {
        return this.f15347x;
    }

    @NotNull
    /* renamed from: x */
    public final String m15764x() {
        return this.f15349z;
    }

    @Nullable
    /* renamed from: y */
    public final byte[] m15765y() {
        return this.f15348y;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m15766z() {
        return this.f15346w;
    }
}

~~~

## video/like/chi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class chi implements k5b {

    /* renamed from: f */
    @NotNull
    public static final C5532z f15577f = new C5532z(null);

    /* renamed from: g */
    private static int f15578g = 1058068;

    /* renamed from: c */
    private int f15580c;

    /* renamed from: u */
    private byte f15582u;

    /* renamed from: v */
    private byte f15583v;

    /* renamed from: w */
    private byte f15584w;

    /* renamed from: y */
    private int f15586y;

    /* renamed from: z */
    @Nullable
    private String f15587z = "";

    /* renamed from: x */
    @Nullable
    private String f15585x = "";

    /* renamed from: b */
    @NotNull
    private t13 f15579b = new t13();

    /* renamed from: d */
    @NotNull
    private bd0 f15581d = new bd0();

    /* renamed from: video.like.chi$z */
    public static final class C5532z {
        public C5532z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m15905a(byte b) {
        this.f15584w = b;
    }

    /* renamed from: b */
    public final void m15906b(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f15579b = t13Var;
    }

    /* renamed from: c */
    public final void m15907c(int i) {
        this.f15580c = i;
    }

    /* renamed from: d */
    public final void m15908d(@Nullable String str) {
        this.f15587z = str;
    }

    /* renamed from: e */
    public final void m15909e(byte b) {
        this.f15582u = b;
    }

    /* renamed from: f */
    public final void m15910f(byte b) {
        this.f15583v = b;
    }

    /* renamed from: g */
    public final void m15911g(@Nullable String str) {
        this.f15585x = str;
    }

    /* renamed from: h */
    public final void m15912h(int i) {
        this.f15586y = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        h1l.b(this.f15587z, byteBuffer);
        byteBuffer.putInt(this.f15586y);
        h1l.b(this.f15585x, byteBuffer);
        byteBuffer.put(this.f15584w);
        byteBuffer.put(this.f15583v);
        byteBuffer.put(this.f15582u);
        this.f15579b.marshall(byteBuffer);
        byteBuffer.putInt(this.f15580c);
        this.f15581d.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f15586y;
    }

    public final void setSeq(int i) {
        this.f15586y = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f15587z) + 4 + h1l.z(this.f15585x) + 3;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f15579b;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4 + IProtocolCompat32.z.z(this.f15581d, true);
    }

    @NotNull
    public final String toString() {
        String str = this.f15587z;
        int i = this.f15586y;
        String str2 = this.f15585x;
        byte b = this.f15584w;
        byte b2 = this.f15583v;
        byte b3 = this.f15582u;
        return " PCS_64CheckEmailPinCodeReq{email=" + str + ",seqId=" + i + ",pinCode=" + str2 + ",businesstype=" + ((int) b) + ",needSalt=" + ((int) b2) + ",linkedStep=" + ((int) b3) + ",clientInfo=" + this.f15579b + ",clientVersionCode=" + this.f15580c + ",antibanClient=" + this.f15581d + "}";
    }

    /* renamed from: u */
    public final void m15913u(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f15581d = bd0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f15587z = b1l.z(byteBuffer);
            this.f15586y = byteBuffer.getInt();
            this.f15585x = b1l.z(byteBuffer);
            this.f15584w = byteBuffer.get();
            this.f15583v = byteBuffer.get();
            this.f15582u = byteBuffer.get();
            this.f15579b.unmarshall(byteBuffer);
            this.f15580c = byteBuffer.getInt();
            this.f15581d.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f15578g;
    }
}

~~~

## video/like/dhi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class dhi implements k5b {

    /* renamed from: u */
    private static int f15934u;

    /* renamed from: w */
    @Nullable
    private byte[] f15936w;

    /* renamed from: y */
    private int f15938y;

    /* renamed from: z */
    private int f15939z;

    /* renamed from: x */
    @Nullable
    private String f15937x = "";

    /* renamed from: v */
    @NotNull
    private id0 f15935v = new id0();

    /* renamed from: video.like.dhi$z */
    public static final class C5570z {
        public C5570z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5570z(null);
        f15934u = 1058324;
    }

    /* renamed from: a */
    public final int m16133a() {
        return this.f15939z;
    }

    @Nullable
    /* renamed from: b */
    public final byte[] m16134b() {
        return this.f15936w;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f15939z);
        byteBuffer.putInt(this.f15938y);
        h1l.b(this.f15937x, byteBuffer);
        h1l.c(this.f15936w, byteBuffer);
        this.f15935v.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f15938y;
    }

    public final void setSeq(int i) {
        this.f15938y = i;
    }

    public final int size() {
        int iZ = 8 + h1l.z(this.f15937x) + h1l.w(this.f15936w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        id0 id0Var = this.f15935v;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(id0Var, true);
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckEmailPinCodeRes{resCode=" + this.f15939z + ",seqId=" + this.f15938y + ",pincodeCookie=" + this.f15937x + ",salt=" + this.f15936w + ",antibanServer=" + this.f15935v;
    }

    @Nullable
    /* renamed from: u */
    public final String m16135u() {
        return this.f15937x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f15939z = byteBuffer.getInt();
            this.f15938y = byteBuffer.getInt();
            this.f15937x = b1l.z(byteBuffer);
            this.f15936w = h1l.k(byteBuffer);
            this.f15935v.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f15934u;
    }

    @NotNull
    /* renamed from: x */
    public final id0 m16136x() {
        return this.f15935v;
    }
}

~~~

## video/like/dtd.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class dtd extends xtd {

    /* renamed from: f */
    @Nullable
    private final fda f16117f;

    /* renamed from: g */
    @Nullable
    private final String f16118g;

    /* renamed from: h */
    private final byte f16119h;

    /* renamed from: video.like.dtd$y */
    public static final class C5578y extends t4m<lhi> {
        C5578y() {
        }

        public void onResponse(@Nullable lhi lhiVar) {
            dtd dtdVar = dtd.this;
            int i = kh1.d;
            dtdVar.c(lhiVar);
            dtd.this.m16217g(lhiVar);
        }

        public void onTimeout() {
            dtd dtdVar = dtd.this;
            int i = kh1.d;
            dtdVar.b((byte) 1, true);
        }
    }

    /* renamed from: video.like.dtd$z */
    public static final class C5579z {
        public C5579z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5579z(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtd(@NotNull String str, @NotNull Context context, @NotNull ira iraVar, @Nullable fda fdaVar, @Nullable String str2, byte b) {
        super(str, context, iraVar);
        Intrinsics.checkNotNullParameter(str, "sessionKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iraVar, "lbsManager");
        this.f16117f = fdaVar;
        this.f16118g = str2;
        this.f16119h = b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m16217g(lhi lhiVar) {
        if (lhiVar != null) {
            if (lhiVar.m18349x() == 200) {
                m16218h(0);
            } else {
                tjf.x("LbsGetMailPinCode", "LbsGetPinCode failed, resCode:" + lhiVar.m18349x());
                m16218h(lhiVar.m18349x());
            }
        }
        if (lhiVar == null) {
            m16219d();
        }
    }

    /* renamed from: h */
    private final void m16218h(int i) {
        fda fdaVar = this.f16117f;
        if (fdaVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("result_code", i);
            fdaVar.onResult(bundle);
        }
    }

    /* renamed from: d */
    public final void m16219d() {
        tjf.x("LbsGetMailPinCode", "LbsGetPinCode.onAllFailed");
        m16218h(13);
    }

    /* renamed from: e */
    public final void m16220e() {
    }

    @NotNull
    /* renamed from: u */
    public final k5b m16221u() {
        return new lhi();
    }

    @NotNull
    /* renamed from: w */
    public final k5b m16222w() {
        khi khiVar = new khi();
        khiVar.m18024d(Utils.k(gn0.w()));
        khiVar.m18023c(this.f16118g);
        khiVar.m18026u(this.f16119h);
        khiVar.m18021a(ysd.m22004y(false));
        khiVar.m18022b(fvj.a());
        khiVar.m18025e(((kh1) this).y.g());
        return khiVar;
    }

    /* renamed from: x */
    public final boolean m16223x(@Nullable Object obj) {
        return obj instanceof dtd;
    }

    /* renamed from: y */
    public final boolean m16224y(@Nullable k5b k5bVar) {
        if (!(k5bVar instanceof lhi)) {
            return false;
        }
        m16217g((lhi) k5bVar);
        return true;
    }

    /* renamed from: z */
    public final int m16225z() {
        k5b k5bVarM16222w = m16222w();
        q8n q8nVarK = q8n.k();
        khi.f19086b.getClass();
        khi khiVar = (khi) k5bVarM16222w;
        q8nVarK.R(khi.f19087c, khiVar.size(), ((kh1) this).w, true);
        ((kh1) this).y.x(k5bVarM16222w, new C5578y());
        return khiVar.size();
    }
}

~~~

## video/like/dwf.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.app.Activity;
import android.content.Context;
import com.p002o.zzz.imchat.chathistory.ChatHistoryFragment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /tmp/dex/classes13.dex */
public final class dwf implements awa {
    /* renamed from: w */
    public void m16233w(@NotNull Context context, @NotNull axf axfVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(axfVar, "params");
        von.y().getClass();
        g2c g2cVarZ = von.z("/mailLogin/mailLoginWithPwd");
        g2cVarZ.a("extra_email_address", axfVar.y());
        g2cVarZ.a("extra_country_code", axfVar.z());
        g2cVarZ.c(context);
    }

    /* renamed from: x */
    public void m16234x(@NotNull Context context, @NotNull wx1 wx1Var) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wx1Var, "params");
        von.y().getClass();
        g2c g2cVarZ = von.z("/mailLogin/mailBind");
        g2cVarZ.x(wx1Var.z().getEntrance(), "entrance");
        g2cVarZ.a("mail", wx1Var.x());
        g2cVarZ.a("pincode_cookie", wx1Var.y());
        g2cVarZ.x(wx1Var.w(), ChatHistoryFragment.SOURCE_FROM);
        g2cVarZ.c(context);
    }

    /* renamed from: y */
    public void m16235y(@NotNull Context context, @NotNull pvq pvqVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pvqVar, "params");
        von.y().getClass();
        g2c g2cVarZ = von.z("/mailLogin/verifyCode");
        g2cVarZ.x(pvqVar.y().getEntrance(), "entrance");
        g2cVarZ.a("mail", pvqVar.x());
        g2cVarZ.x(pvqVar.w(), ChatHistoryFragment.SOURCE_FROM);
        g2cVarZ.a("country_code", pvqVar.z());
        g2cVarZ.c(context);
    }

    /* renamed from: z */
    public void m16236z(@NotNull Context context, @NotNull pvq pvqVar, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pvqVar, "params");
        von.y().getClass();
        g2c g2cVarZ = von.z("/mailLogin/verifyCode");
        g2cVarZ.x(pvqVar.y().getEntrance(), "entrance");
        g2cVarZ.a("mail", pvqVar.x());
        g2cVarZ.x(pvqVar.w(), ChatHistoryFragment.SOURCE_FROM);
        g2cVarZ.a("country_code", pvqVar.z());
        g2cVarZ.d((Activity) context, i);
    }
}

~~~

## video/like/ekm.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.view.View;
import java.util.HashSet;
import sg.bigo.maillogin.bind.MailBindActivity;
import sg.bigo.maillogin.pwdLogin.MailPasswordLoginActivity;
import sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity;

/* loaded from: /tmp/dex/classes13.dex */
public final class ekm implements jkm {

    /* renamed from: z */
    private ikm f16423z;

    /* renamed from: video.like.ekm$y */
    final class C5607y implements whr<View> {

        /* renamed from: z */
        private HashSet<String> f16424z;

        /* renamed from: z */
        public final HashSet<String> m16359z() {
            HashSet<String> hashSet = this.f16424z;
            if (hashSet != null) {
                return hashSet;
            }
            HashSet<String> hashSet2 = new HashSet<>();
            this.f16424z = hashSet2;
            return hashSet2;
        }
    }

    /* renamed from: video.like.ekm$z */
    final class C5608z implements uzb {

        /* renamed from: z */
        private HashSet<String> f16425z;

        public final Object create(String str) {
            return null;
        }

        /* renamed from: z */
        public final HashSet<String> m16360z() {
            HashSet<String> hashSet = this.f16425z;
            if (hashSet != null) {
                return hashSet;
            }
            HashSet<String> hashSet2 = new HashSet<>();
            this.f16425z = hashSet2;
            return hashSet2;
        }
    }

    public ekm() {
        ikm ikmVar = new ikm();
        this.f16423z = ikmVar;
        ikmVar.z(MailPasswordLoginActivity.class, "/maillogin/mailloginwithpwd");
        ikmVar.z(MailBindActivity.class, "/maillogin/mailbind");
        ikmVar.z(MailPinCodeVerifyActivity.class, "/maillogin/verifycode");
        ikmVar.w(new C5608z());
        ikmVar.v(new C5607y());
    }

    /* renamed from: z */
    public ikm m16358z() {
        return this.f16423z;
    }
}

~~~

## video/like/ghi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class ghi implements k5b {

    /* renamed from: m */
    @NotNull
    public static final C5699z f17345m = new C5699z(null);

    /* renamed from: n */
    private static int f17346n = 1060884;

    /* renamed from: c */
    private int f17348c;

    /* renamed from: d */
    private int f17349d;

    /* renamed from: f */
    private int f17350f;

    /* renamed from: g */
    private short f17351g;

    /* renamed from: i */
    private byte f17353i;

    /* renamed from: x */
    private int f17360x;

    /* renamed from: z */
    private int f17362z;

    /* renamed from: y */
    @Nullable
    private String f17361y = "";

    /* renamed from: w */
    @NotNull
    private byte[] f17359w = new byte[0];

    /* renamed from: v */
    @Nullable
    private String f17358v = "";

    /* renamed from: u */
    @Nullable
    private String f17357u = "";

    /* renamed from: b */
    @Nullable
    private String f17347b = "";

    /* renamed from: h */
    @Nullable
    private String f17352h = "";

    /* renamed from: j */
    @NotNull
    private t13 f17354j = new t13();

    /* renamed from: k */
    @NotNull
    private bd0 f17355k = new bd0();

    /* renamed from: l */
    @NotNull
    private oe7 f17356l = new oe7();

    /* renamed from: video.like.ghi$z */
    public static final class C5699z {
        public C5699z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m16898a(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f17355k = bd0Var;
    }

    /* renamed from: b */
    public final void m16899b(int i) {
        this.f17360x = i;
    }

    /* renamed from: c */
    public final void m16900c(@Nullable String str) {
        this.f17352h = str;
    }

    /* renamed from: d */
    public final void m16901d(short s2) {
        this.f17351g = s2;
    }

    /* renamed from: e */
    public final void m16902e(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f17354j = t13Var;
    }

    /* renamed from: f */
    public final void m16903f(int i) {
        this.f17348c = i;
    }

    /* renamed from: g */
    public final void m16904g(@Nullable String str) {
        this.f17347b = str;
    }

    /* renamed from: h */
    public final void m16905h(@Nullable String str) {
        this.f17361y = str;
    }

    /* renamed from: i */
    public final void m16906i(@Nullable String str) {
        this.f17358v = str;
    }

    /* renamed from: j */
    public final void m16907j(@NotNull oe7 oe7Var) {
        Intrinsics.checkNotNullParameter(oe7Var, "<set-?>");
        this.f17356l = oe7Var;
    }

    /* renamed from: k */
    public final void m16908k(byte b) {
        this.f17353i = b;
    }

    /* renamed from: l */
    public final void m16909l(@Nullable String str) {
        this.f17357u = str;
    }

    /* renamed from: m */
    public final void m16910m(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f17359w = bArr;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f17362z);
        h1l.b(this.f17361y, byteBuffer);
        byteBuffer.putInt(this.f17360x);
        h1l.c(this.f17359w, byteBuffer);
        h1l.b(this.f17358v, byteBuffer);
        h1l.b(this.f17357u, byteBuffer);
        h1l.b(this.f17347b, byteBuffer);
        byteBuffer.putInt(this.f17348c);
        byteBuffer.putInt(this.f17349d);
        byteBuffer.putInt(this.f17350f);
        byteBuffer.putShort(this.f17351g);
        h1l.b(this.f17352h, byteBuffer);
        byteBuffer.put(this.f17353i);
        this.f17354j.marshall(byteBuffer);
        this.f17355k.marshall(byteBuffer);
        this.f17356l.marshall(byteBuffer);
        return byteBuffer;
    }

    /* renamed from: n */
    public final void m16911n(int i) {
        this.f17349d = i;
    }

    /* renamed from: o */
    public final void m16912o(int i) {
        this.f17362z = i;
    }

    /* renamed from: p */
    public final void m16913p(int i) {
        this.f17350f = i;
    }

    public final int seq() {
        return this.f17362z;
    }

    public final void setSeq(int i) {
        this.f17362z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f17361y) + 8 + h1l.w(this.f17359w) + h1l.z(this.f17358v) + h1l.z(this.f17357u) + h1l.z(this.f17347b) + 14 + h1l.z(this.f17352h) + 1;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f17354j;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + IProtocolCompat32.z.z(this.f17355k, true) + IProtocolCompat32.z.z(this.f17356l, true);
    }

    @NotNull
    public final String toString() {
        int i = this.f17362z;
        String str = this.f17361y;
        int i2 = this.f17360x;
        byte[] bArr = this.f17359w;
        String str2 = this.f17358v;
        String str3 = this.f17357u;
        String str4 = this.f17347b;
        int i3 = this.f17348c;
        int i4 = this.f17349d;
        int i5 = this.f17350f;
        short s2 = this.f17351g;
        String str5 = this.f17352h;
        byte b = this.f17353i;
        return " PCS_64EmailLoginReq{seqId=" + i + ",email=" + str + ",authtype=" + i2 + ",salt=" + bArr + ",encryptedPasswd=" + str2 + ",pinCode=" + str3 + ",devName=" + str4 + ",clientVersionCode=" + i3 + ",sdkVersion=" + i4 + ",userFlag=" + i5 + ",auxFlag=" + ((int) s2) + ",auxData=" + str5 + ",linkedStep=" + ((int) b) + ",clientInfo=" + this.f17354j + ",antibanClient=" + this.f17355k + ",extraClientInfo=" + this.f17356l + "}";
    }

    /* renamed from: u */
    public final short m16914u() {
        return this.f17351g;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f17362z = byteBuffer.getInt();
            this.f17361y = b1l.z(byteBuffer);
            this.f17360x = byteBuffer.getInt();
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f17359w = bArrK;
            this.f17358v = b1l.z(byteBuffer);
            this.f17357u = b1l.z(byteBuffer);
            this.f17347b = b1l.z(byteBuffer);
            this.f17348c = byteBuffer.getInt();
            this.f17349d = byteBuffer.getInt();
            this.f17350f = byteBuffer.getInt();
            this.f17351g = byteBuffer.getShort();
            this.f17352h = b1l.z(byteBuffer);
            this.f17353i = byteBuffer.get();
            this.f17354j.unmarshall(byteBuffer);
            this.f17355k.unmarshall(byteBuffer);
            this.f17356l.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f17346n;
    }
}

~~~

## video/like/h0k.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class h0k {

    /* renamed from: a */
    @Nullable
    private final Map<Object, Object> f17612a;

    /* renamed from: u */
    @Nullable
    private final String f17613u;

    /* renamed from: v */
    @NotNull
    private final String f17614v;

    /* renamed from: w */
    private final short f17615w;

    /* renamed from: x */
    @NotNull
    private final String f17616x;

    /* renamed from: y */
    private final int f17617y;

    /* renamed from: z */
    private final boolean f17618z;

    public h0k(boolean z, int i, @NotNull String str, short s2, @NotNull String str2, @Nullable String str3, @Nullable Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        Intrinsics.checkNotNullParameter(str2, "passwordMd5");
        this.f17618z = z;
        this.f17617y = i;
        this.f17616x = str;
        this.f17615w = s2;
        this.f17614v = str2;
        this.f17613u = str3;
        this.f17612a = map;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0k)) {
            return false;
        }
        h0k h0kVar = (h0k) obj;
        return this.f17618z == h0kVar.f17618z && this.f17617y == h0kVar.f17617y && Intrinsics.areEqual(this.f17616x, h0kVar.f17616x) && this.f17615w == h0kVar.f17615w && Intrinsics.areEqual(this.f17614v, h0kVar.f17614v) && Intrinsics.areEqual(this.f17613u, h0kVar.f17613u) && Intrinsics.areEqual(this.f17612a, h0kVar.f17612a);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.f17618z ? 1231 : 1237) * 31) + this.f17617y) * 31) + this.f17616x.hashCode()) * 31) + this.f17615w) * 31) + this.f17614v.hashCode()) * 31;
        String str = this.f17613u;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<Object, Object> map = this.f17612a;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "PasswordLoginFailedParams(lbsSuccess=" + this.f17618z + ", reason=" + this.f17617y + ", emailAddress=" + this.f17616x + ", extraFlag=" + ((int) this.f17615w) + ", passwordMd5=" + this.f17614v + ", data=" + this.f17613u + ", extInfosMap=" + this.f17612a + ")";
    }

    /* renamed from: u */
    public final int m17053u() {
        return this.f17617y;
    }

    @NotNull
    /* renamed from: v */
    public final String m17054v() {
        return this.f17614v;
    }

    /* renamed from: w */
    public final boolean m17055w() {
        return this.f17618z;
    }

    /* renamed from: x */
    public final short m17056x() {
        return this.f17615w;
    }

    @Nullable
    /* renamed from: y */
    public final Map<Object, Object> m17057y() {
        return this.f17612a;
    }

    @Nullable
    /* renamed from: z */
    public final String m17058z() {
        return this.f17613u;
    }
}

~~~

## video/like/i0k.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class i0k {

    /* renamed from: x */
    private final short f18015x;

    /* renamed from: y */
    @NotNull
    private final String f18016y;

    /* renamed from: z */
    @NotNull
    private final String f18017z;

    public i0k(@NotNull String str, @NotNull String str2, short s2) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        Intrinsics.checkNotNullParameter(str2, "password");
        this.f18017z = str;
        this.f18016y = str2;
        this.f18015x = s2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0k)) {
            return false;
        }
        i0k i0kVar = (i0k) obj;
        return Intrinsics.areEqual(this.f18017z, i0kVar.f18017z) && Intrinsics.areEqual(this.f18016y, i0kVar.f18016y) && this.f18015x == i0kVar.f18015x;
    }

    public final int hashCode() {
        return (((this.f18017z.hashCode() * 31) + this.f18016y.hashCode()) * 31) + this.f18015x;
    }

    @NotNull
    public final String toString() {
        return "PasswordLoginParams(emailAddress=" + this.f18017z + ", password=" + this.f18016y + ", extraFlag=" + ((int) this.f18015x) + ")";
    }

    @NotNull
    /* renamed from: x */
    public final String m17325x() {
        return this.f18016y;
    }

    /* renamed from: y */
    public final short m17326y() {
        return this.f18015x;
    }

    @NotNull
    /* renamed from: z */
    public final String m17327z() {
        return this.f18017z;
    }
}

~~~

## video/like/ihi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class ihi implements k5b {

    /* renamed from: h */
    @NotNull
    public static final C5780z f18231h = new C5780z(null);

    /* renamed from: i */
    private static int f18232i = 1059092;

    /* renamed from: b */
    private byte f18233b;

    /* renamed from: f */
    private int f18236f;

    /* renamed from: z */
    private int f18243z;

    /* renamed from: y */
    @Nullable
    private String f18242y = "";

    /* renamed from: x */
    @Nullable
    private String f18241x = "";

    /* renamed from: w */
    @Nullable
    private String f18240w = "";

    /* renamed from: v */
    @Nullable
    private String f18239v = "";

    /* renamed from: u */
    @NotNull
    private byte[] f18238u = new byte[0];

    /* renamed from: c */
    @NotNull
    private t13 f18234c = new t13();

    /* renamed from: d */
    @NotNull
    private oe7 f18235d = new oe7();

    /* renamed from: g */
    @NotNull
    private bd0 f18237g = new bd0();

    /* renamed from: video.like.ihi$z */
    public static final class C5780z {
        public C5780z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m17446a(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f18234c = t13Var;
    }

    /* renamed from: b */
    public final void m17447b(int i) {
        this.f18236f = i;
    }

    /* renamed from: c */
    public final void m17448c(@Nullable String str) {
        this.f18241x = str;
    }

    /* renamed from: d */
    public final void m17449d(@Nullable String str) {
        this.f18242y = str;
    }

    /* renamed from: e */
    public final void m17450e(@NotNull oe7 oe7Var) {
        Intrinsics.checkNotNullParameter(oe7Var, "<set-?>");
        this.f18235d = oe7Var;
    }

    /* renamed from: f */
    public final void m17451f(byte b) {
        this.f18233b = b;
    }

    /* renamed from: g */
    public final void m17452g(@Nullable String str) {
        this.f18240w = str;
    }

    /* renamed from: h */
    public final void m17453h(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f18238u = bArr;
    }

    /* renamed from: i */
    public final void m17454i(int i) {
        this.f18243z = i;
    }

    /* renamed from: j */
    public final void m17455j(@Nullable String str) {
        this.f18239v = str;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f18243z);
        h1l.b(this.f18242y, byteBuffer);
        h1l.b(this.f18241x, byteBuffer);
        h1l.b(this.f18240w, byteBuffer);
        h1l.b(this.f18239v, byteBuffer);
        h1l.c(this.f18238u, byteBuffer);
        byteBuffer.put(this.f18233b);
        this.f18234c.marshall(byteBuffer);
        this.f18235d.marshall(byteBuffer);
        byteBuffer.putInt(this.f18236f);
        this.f18237g.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f18243z;
    }

    public final void setSeq(int i) {
        this.f18243z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f18242y) + 4 + h1l.z(this.f18241x) + h1l.z(this.f18240w) + h1l.z(this.f18239v) + h1l.w(this.f18238u) + 1;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f18234c;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + IProtocolCompat32.z.z(this.f18235d, true) + 4 + IProtocolCompat32.z.z(this.f18237g, true);
    }

    @NotNull
    public final String toString() {
        int i = this.f18243z;
        String str = this.f18242y;
        String str2 = this.f18241x;
        String str3 = this.f18240w;
        String str4 = this.f18239v;
        byte[] bArr = this.f18238u;
        byte b = this.f18233b;
        return " PCS_64EmailRegisterReq{seqId=" + i + ",email=" + str + ",devName=" + str2 + ",pincodeCookie=" + str3 + ",userPasswd=" + str4 + ",salt=" + bArr + ",linkedStep=" + ((int) b) + ",clientInfo=" + this.f18234c + ",extraClientInfo=" + this.f18235d + ",clientVersionCode=" + this.f18236f + ",antibanClient=" + this.f18237g + "}";
    }

    /* renamed from: u */
    public final void m17456u(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f18237g = bd0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f18243z = byteBuffer.getInt();
            this.f18242y = b1l.z(byteBuffer);
            this.f18241x = b1l.z(byteBuffer);
            this.f18240w = b1l.z(byteBuffer);
            this.f18239v = b1l.z(byteBuffer);
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f18238u = bArrK;
            this.f18233b = byteBuffer.get();
            this.f18234c.unmarshall(byteBuffer);
            this.f18235d.unmarshall(byteBuffer);
            this.f18236f = byteBuffer.getInt();
            this.f18237g.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f18232i;
    }
}

~~~

## video/like/iwf.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class iwf {

    /* renamed from: a */
    @NotNull
    private final String f18451a;

    /* renamed from: b */
    @Nullable
    private final Map<String, String> f18452b;

    /* renamed from: u */
    private final short f18453u;

    /* renamed from: v */
    @NotNull
    private final String f18454v;

    /* renamed from: w */
    @NotNull
    private final String f18455w;

    /* renamed from: x */
    @Nullable
    private final String f18456x;

    /* renamed from: y */
    private final int f18457y;

    /* renamed from: z */
    private final boolean f18458z;

    public iwf(boolean z, int i, @Nullable String str, @NotNull String str2, @NotNull String str3, short s2, @NotNull String str4, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str2, "emailAddress");
        Intrinsics.checkNotNullParameter(str3, "pinCode");
        Intrinsics.checkNotNullParameter(str4, "newPassword");
        this.f18458z = z;
        this.f18457y = i;
        this.f18456x = str;
        this.f18455w = str2;
        this.f18454v = str3;
        this.f18453u = s2;
        this.f18451a = str4;
        this.f18452b = map;
    }

    @NotNull
    /* renamed from: a */
    public final String m17604a() {
        return this.f18454v;
    }

    /* renamed from: b */
    public final int m17605b() {
        return this.f18457y;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwf)) {
            return false;
        }
        iwf iwfVar = (iwf) obj;
        return this.f18458z == iwfVar.f18458z && this.f18457y == iwfVar.f18457y && Intrinsics.areEqual(this.f18456x, iwfVar.f18456x) && Intrinsics.areEqual(this.f18455w, iwfVar.f18455w) && Intrinsics.areEqual(this.f18454v, iwfVar.f18454v) && this.f18453u == iwfVar.f18453u && Intrinsics.areEqual(this.f18451a, iwfVar.f18451a) && Intrinsics.areEqual(this.f18452b, iwfVar.f18452b);
    }

    public final int hashCode() {
        int i = (((this.f18458z ? 1231 : 1237) * 31) + this.f18457y) * 31;
        String str = this.f18456x;
        int iHashCode = (((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.f18455w.hashCode()) * 31) + this.f18454v.hashCode()) * 31) + this.f18453u) * 31) + this.f18451a.hashCode()) * 31;
        Map<String, String> map = this.f18452b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "MailLoginWithPasswordFailedParams(lbsSuccess=" + this.f18458z + ", reason=" + this.f18457y + ", data=" + this.f18456x + ", emailAddress=" + this.f18455w + ", pinCode=" + this.f18454v + ", extraFlag=" + ((int) this.f18453u) + ", newPassword=" + this.f18451a + ", extInfosMap=" + this.f18452b + ")";
    }

    @NotNull
    /* renamed from: u */
    public final String m17606u() {
        return this.f18451a;
    }

    /* renamed from: v */
    public final boolean m17607v() {
        return this.f18458z;
    }

    /* renamed from: w */
    public final short m17608w() {
        return this.f18453u;
    }

    @Nullable
    /* renamed from: x */
    public final Map<String, String> m17609x() {
        return this.f18452b;
    }

    @NotNull
    /* renamed from: y */
    public final String m17610y() {
        return this.f18455w;
    }

    @Nullable
    /* renamed from: z */
    public final String m17611z() {
        return this.f18456x;
    }
}

~~~

## video/like/jhi.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class jhi implements k5b {

    /* renamed from: j */
    private static int f18734j;

    /* renamed from: b */
    private int f18735b;

    /* renamed from: c */
    private int f18736c;

    /* renamed from: d */
    private int f18737d;

    /* renamed from: f */
    @NotNull
    private ArrayList f18738f = new ArrayList();

    /* renamed from: g */
    @NotNull
    private ArrayList f18739g = new ArrayList();

    /* renamed from: h */
    @NotNull
    private id0 f18740h = new id0();

    /* renamed from: i */
    @Nullable
    private String f18741i = "";

    /* renamed from: u */
    @Nullable
    private byte[] f18742u;

    /* renamed from: v */
    private int f18743v;

    /* renamed from: w */
    @Nullable
    private byte[] f18744w;

    /* renamed from: x */
    private long f18745x;

    /* renamed from: y */
    private int f18746y;

    /* renamed from: z */
    private int f18747z;

    /* renamed from: video.like.jhi$z */
    public static final class C5820z {
        public C5820z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5820z(null);
        f18734j = 1059348;
    }

    /* renamed from: a */
    public final int m17793a() {
        return this.f18736c;
    }

    @Nullable
    /* renamed from: b */
    public final byte[] m17794b() {
        return this.f18744w;
    }

    @Nullable
    /* renamed from: c */
    public final String m17795c() {
        return this.f18741i;
    }

    @NotNull
    /* renamed from: d */
    public final ArrayList m17796d() {
        return this.f18738f;
    }

    /* renamed from: e */
    public final int m17797e() {
        return this.f18747z;
    }

    @Nullable
    /* renamed from: f */
    public final byte[] m17798f() {
        return this.f18742u;
    }

    /* renamed from: g */
    public final int m17799g() {
        return this.f18743v;
    }

    /* renamed from: h */
    public final int m17800h() {
        return this.f18735b;
    }

    @NotNull
    /* renamed from: i */
    public final ArrayList m17801i() {
        return this.f18739g;
    }

    /* renamed from: j */
    public final long m17802j() {
        return this.f18745x;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f18747z);
        byteBuffer.putInt(this.f18746y);
        byteBuffer.putLong(this.f18745x);
        h1l.c(this.f18744w, byteBuffer);
        byteBuffer.putInt(this.f18743v);
        h1l.c(this.f18742u, byteBuffer);
        byteBuffer.putInt(this.f18735b);
        byteBuffer.putInt(this.f18736c);
        byteBuffer.putInt(this.f18737d);
        h1l.u(byteBuffer, this.f18738f, mb2.class);
        h1l.u(byteBuffer, this.f18739g, mb2.class);
        this.f18740h.marshall(byteBuffer);
        h1l.b(this.f18741i, byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f18746y;
    }

    public final void setSeq(int i) {
        this.f18746y = i;
    }

    public final int size() {
        int iW = h1l.w(this.f18744w) + 20 + h1l.w(this.f18742u) + 12 + h1l.y(this.f18738f) + h1l.y(this.f18739g);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        id0 id0Var = this.f18740h;
        zVar.getClass();
        return iW + IProtocolCompat32.z.z(id0Var, true) + h1l.z(this.f18741i);
    }

    @NotNull
    public final String toString() {
        return " PCS_64EmailRegisterRes{resCode=" + this.f18747z + ",seqId=" + this.f18746y + ",uid=" + this.f18745x + ",cookie=" + this.f18744w + ",shortId=" + this.f18743v + ",serviceToken=" + this.f18742u + ",timestamp=" + this.f18735b + ",clientIp=" + this.f18736c + ",appId=" + this.f18737d + ",linkds=" + this.f18738f + ",udpLinkds=" + this.f18739g + ",antibanServer=" + this.f18740h + ",extInfo=" + this.f18741i + "}";
    }

    /* renamed from: u */
    public final int m17803u() {
        return this.f18737d;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f18747z = byteBuffer.getInt();
            this.f18746y = byteBuffer.getInt();
            this.f18745x = byteBuffer.getLong();
            this.f18744w = h1l.k(byteBuffer);
            this.f18743v = byteBuffer.getInt();
            this.f18742u = h1l.k(byteBuffer);
            this.f18735b = byteBuffer.getInt();
            this.f18736c = byteBuffer.getInt();
            this.f18737d = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f18738f, mb2.class);
            h1l.h(byteBuffer, this.f18739g, mb2.class);
            this.f18740h.unmarshall(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                this.f18741i = b1l.z(byteBuffer);
            }
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f18734j;
    }

    @NotNull
    /* renamed from: x */
    public final id0 m17804x() {
        return this.f18740h;
    }
}

~~~

## video/like/k3m.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY

~~~java
package video.like;

import sg.bigo.likee.login.EMailVerifyCodeEntrance;

/* loaded from: /tmp/dex/classes13.dex */
public final /* synthetic */ class k3m {

    /* renamed from: z */
    public static final /* synthetic */ int[] f18927z;

    static {
        int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
        try {
            iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            iArr[EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        f18927z = iArr;
    }
}

~~~

## video/like/khi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class khi implements k5b {

    /* renamed from: b */
    @NotNull
    public static final C5878z f19086b = new C5878z(null);

    /* renamed from: c */
    private static int f19087c = 1057044;

    /* renamed from: u */
    private int f19088u;

    /* renamed from: x */
    private byte f19091x;

    /* renamed from: y */
    private int f19092y;

    /* renamed from: z */
    @Nullable
    private String f19093z = "";

    /* renamed from: w */
    @Nullable
    private String f19090w = "";

    /* renamed from: v */
    @NotNull
    private t13 f19089v = new t13();

    /* renamed from: video.like.khi$z */
    public static final class C5878z {
        public C5878z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m18021a(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f19089v = t13Var;
    }

    /* renamed from: b */
    public final void m18022b(int i) {
        this.f19088u = i;
    }

    /* renamed from: c */
    public final void m18023c(@Nullable String str) {
        this.f19093z = str;
    }

    /* renamed from: d */
    public final void m18024d(@Nullable String str) {
        this.f19090w = str;
    }

    /* renamed from: e */
    public final void m18025e(int i) {
        this.f19092y = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        h1l.b(this.f19093z, byteBuffer);
        byteBuffer.putInt(this.f19092y);
        byteBuffer.put(this.f19091x);
        h1l.b(this.f19090w, byteBuffer);
        this.f19089v.marshall(byteBuffer);
        byteBuffer.putInt(this.f19088u);
        return byteBuffer;
    }

    public final int seq() {
        return this.f19092y;
    }

    public final void setSeq(int i) {
        this.f19092y = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f19093z) + 5 + h1l.z(this.f19090w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f19089v;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        String str = this.f19093z;
        int i = this.f19092y;
        byte b = this.f19091x;
        return " PCS_64GetEmailPinCodeReq{email=" + str + ",seqId=" + i + ",businesstype=" + ((int) b) + ",lang=" + this.f19090w + ",clientInfo=" + this.f19089v + ",clientVersionCode=" + this.f19088u + "}";
    }

    /* renamed from: u */
    public final void m18026u(byte b) {
        this.f19091x = b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f19093z = b1l.z(byteBuffer);
            this.f19092y = byteBuffer.getInt();
            this.f19091x = byteBuffer.get();
            this.f19090w = b1l.z(byteBuffer);
            this.f19089v.unmarshall(byteBuffer);
            this.f19088u = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f19087c;
    }
}

~~~

## video/like/lhi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class lhi implements k5b {

    /* renamed from: x */
    private static int f19567x;

    /* renamed from: y */
    private int f19568y;

    /* renamed from: z */
    private int f19569z;

    /* renamed from: video.like.lhi$z */
    public static final class C5914z {
        public C5914z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5914z(null);
        f19567x = 1057300;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f19569z);
        byteBuffer.putInt(this.f19568y);
        return byteBuffer;
    }

    public final int seq() {
        return this.f19568y;
    }

    public final void setSeq(int i) {
        this.f19568y = i;
    }

    public final int size() {
        return 8;
    }

    @NotNull
    public final String toString() {
        return " PCS_64GetEmailPinCodeRes{resCode=" + this.f19569z + ",seqId=" + this.f19568y + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f19569z = byteBuffer.getInt();
            this.f19568y = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f19567x;
    }

    /* renamed from: x */
    public final int m18349x() {
        return this.f19569z;
    }
}

~~~

## video/like/nxl.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package video.like;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.SignupPwActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import material.core.MaterialDialog;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.live.setting.SimplifyPwSettingActivity;
import video.like.beans.UserRegisterInfo;

/* loaded from: /tmp/dex/classes13.dex */
public final class nxl {

    /* renamed from: a */
    @NotNull
    private final UserRegisterInfo f20570a;

    /* renamed from: u */
    @NotNull
    private final CompatBaseActivity<?> f20571u;

    /* renamed from: v */
    private final long f20572v;

    /* renamed from: w */
    private long f20573w;

    /* renamed from: x */
    private int f20574x;

    /* renamed from: y */
    @Nullable
    private String f20575y;

    /* renamed from: z */
    @NotNull
    private final vca f20576z;

    /* renamed from: video.like.nxl$y */
    public static final class C5990y implements lea {

        /* renamed from: y */
        final /* synthetic */ int f20577y;

        C5990y(int i) {
            this.f20577y = i;
        }

        /* renamed from: Ff */
        public final void m18960Ff(final int i, @Nullable String str, @Nullable byte[] bArr) {
            final nxl nxlVar = nxl.this;
            if (nxlVar.f20571u.m1()) {
                return;
            }
            final int i2 = this.f20577y;
            qdp.w(new Runnable() { // from class: video.like.qxl
                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    nxl nxlVar2 = nxlVar;
                    Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                    if (nxlVar2.f20571u.m1()) {
                        return;
                    }
                    enf enfVarY = enf.y();
                    EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = nxlVar2.f20576z.mo14712k();
                    Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
                    int i4 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
                    if (i4 != 1) {
                        i3 = 2;
                        if (i4 != 2 && i4 != 3) {
                            i3 = (i4 == 4 || i4 == 5) ? 3 : 0;
                        }
                    } else {
                        i3 = 1;
                    }
                    enfVarY.a(3, i3, 0L);
                    nxlVar2.f20571u.S0();
                    int i5 = i;
                    if (i5 == 409) {
                        return;
                    }
                    if (i5 == 420) {
                        pkp.w(p6m.z(i5, gn0.w()), 1);
                    } else {
                        qkn.z();
                        if (qkn.v()) {
                            qkn.u(nxlVar2.f20571u, true);
                        } else if (i5 == 521) {
                            nxlVar2.f20571u.Ui(0, p6m.z(i5, gn0.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                        } else {
                            pkp.w(p6m.z(i5, gn0.w()), 1);
                        }
                    }
                    if (i5 == 524) {
                        nxlVar2.f20576z.mo14710I0();
                    }
                    if (i5 == 521) {
                        nxlVar2.f20575y = nxlVar2.f20576z.mo14708G0();
                        nxlVar2.f20574x = i2;
                        nxlVar2.f20573w = System.currentTimeMillis();
                    }
                }
            });
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* renamed from: bb */
        public final void m18961bb(int i, @Nullable final String str, @Nullable final byte[] bArr) {
            final nxl nxlVar = nxl.this;
            if (nxlVar.f20571u.m1()) {
                return;
            }
            qdp.w(new Runnable() { // from class: video.like.rxl
                /* JADX WARN: Removed duplicated region for block: B:12:0x0043  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final void run() {
                    nxl nxlVar2 = nxlVar;
                    Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                    long jCurrentTimeMillis = (System.currentTimeMillis() - nxlVar2.f20576z.mo14709H0()) / 1000;
                    enf enfVarY = enf.y();
                    EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = nxlVar2.f20576z.mo14712k();
                    Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
                    int i2 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
                    int i3 = 1;
                    if (i2 != 1) {
                        if (i2 != 2) {
                            i3 = 3;
                            if (i2 == 3) {
                                i3 = 2;
                            } else if (i2 != 4 && i2 != 5) {
                                i3 = 0;
                            }
                        }
                    }
                    enfVarY.a(2, i3, jCurrentTimeMillis);
                    boolean zX = ijq.x();
                    String str2 = str;
                    byte[] bArr2 = bArr;
                    if (!zX) {
                        nxl.m18953v(nxlVar2, nxlVar2.f20576z.mo14708G0(), nxlVar2.f20576z.mo14711J0(), str2, new byte[0], bArr2);
                    } else {
                        nxlVar2.f20571u.S0();
                        nxl.m18954w(nxlVar2, str2, new byte[0], bArr2);
                    }
                }
            });
        }
    }

    /* renamed from: video.like.nxl$z */
    public static final class C5991z {
        public C5991z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C5991z(null);
    }

    public nxl(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f20576z = vcaVar;
        this.f20575y = "";
        this.f20572v = TimeUnit.SECONDS.toMillis(15L);
        this.f20571u = vcaVar.getActivity();
        this.f20570a = new UserRegisterInfo();
    }

    /* renamed from: v */
    public static final void m18953v(nxl nxlVar, String str, String str2, String str3, byte[] bArr, byte[] bArr2) {
        UserRegisterInfo userRegisterInfo = nxlVar.f20570a;
        userRegisterInfo.email = str;
        vca vcaVar = nxlVar.f20576z;
        userRegisterInfo.countryCode = vcaVar.getCountryCode();
        userRegisterInfo.pinCode = str2;
        userRegisterInfo.tempCookie = bArr;
        userRegisterInfo.tempSalt = bArr2;
        userRegisterInfo.forceRegister = 0;
        userRegisterInfo.regMode = 1;
        userRegisterInfo.gender = "2";
        userRegisterInfo.company = null;
        userRegisterInfo.iconUrl = null;
        userRegisterInfo.iconUrlBig = null;
        userRegisterInfo.selfSetAvatar = false;
        userRegisterInfo.middleIconUrl = null;
        if (bArr2 == null) {
            pkp.z(2131894262, 1);
            CompatBaseActivity<?> compatBaseActivity = nxlVar.f20571u;
            compatBaseActivity.S0();
            compatBaseActivity.finish();
            return;
        }
        enf enfVarY = enf.y();
        enfVarY.o("send_loginlbs_src", "10");
        enfVarY.w(224);
        s23.d(vcaVar.mo14708G0(), str3, "", bArr2, new pxl(nxlVar));
    }

    /* renamed from: w */
    public static final void m18954w(nxl nxlVar, String str, byte[] bArr, byte[] bArr2) {
        nxlVar.getClass();
        CompatBaseActivity<?> compatBaseActivity = nxlVar.f20571u;
        Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) SignupPwActivity.class);
        vca vcaVar = nxlVar.f20576z;
        intent.putExtra("email", vcaVar.mo14708G0());
        intent.putExtra("pinCode", vcaVar.mo14711J0());
        intent.putExtra("pinCodeCookie", str);
        intent.putExtra("countryCode", vcaVar.getCountryCode());
        intent.putExtra("tempCookie", bArr);
        if (bArr2 != null) {
            intent.putExtra("salt", bArr2);
        }
        intent.putExtra("regMode", 1);
        int i = SignupPwActivity.w0;
        intent.putExtra("from_page", 4);
        compatBaseActivity.startActivity(intent);
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        String strMo14708G0 = vcaVar.mo14708G0();
        String countryCode = vcaVar.getCountryCode();
        String strMo14711J0 = vcaVar.mo14711J0();
        zVar.getClass();
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intent intent2 = new Intent((Context) compatBaseActivity, (Class<?>) SimplifyPwSettingActivity.class);
        intent2.putExtra("extra_key_pw_setting_helper_from", 17);
        intent2.putExtra("email", strMo14708G0);
        intent2.putExtra("pinCode", strMo14711J0);
        intent2.putExtra("pinCodeCookie", str);
        intent2.putExtra("countryCode", countryCode);
        intent2.putExtra("tempCookie", bArr);
        if (bArr2 != null) {
            intent2.putExtra("salt", bArr2);
        }
        intent2.putExtra("regMode", 1);
        intent2.putExtra("from_page", 4);
        compatBaseActivity.startActivity(intent2);
        compatBaseActivity.finish();
    }

    /* renamed from: c */
    public final void m18958c() {
        vl0.y(4);
        CompatBaseActivity<?> compatBaseActivity = this.f20571u;
        compatBaseActivity.S0();
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        UserRegisterInfo userRegisterInfo = this.f20570a;
        SimplifyPwSettingActivity.z.x(zVar, this.f20571u, 11, userRegisterInfo.email, EmailBusinessType.TYPE_REGISTER, userRegisterInfo.pinCode);
        compatBaseActivity.finish();
    }

    /* renamed from: d */
    public final void m18959d() throws NumberFormatException {
        int i;
        vca vcaVar = this.f20576z;
        if (TextUtils.isEmpty(vcaVar.mo14711J0()) || TextUtils.isEmpty(vcaVar.mo14708G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        try {
            String strMo14711J0 = vcaVar.mo14711J0();
            Intrinsics.checkNotNull(strMo14711J0);
            i = Integer.parseInt(strMo14711J0);
        } catch (Exception unused) {
            i = 0;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f20571u;
        if (i < 100000) {
            qkn.z();
            if (qkn.v()) {
                qkn.u(compatBaseActivity, true);
                return;
            } else {
                pkp.z(2131888373, 1);
                return;
            }
        }
        if (i == this.f20574x && Intrinsics.areEqual(vcaVar.mo14708G0(), this.f20575y) && System.currentTimeMillis() - this.f20573w <= this.f20572v) {
            compatBaseActivity.Ui(0, p6m.z(521, gn0.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            return;
        }
        if (ijq.x()) {
            compatBaseActivity.mf(2131893378);
        } else {
            compatBaseActivity.mf(2131892279);
        }
        try {
            ktd.z(vcaVar.mo14708G0(), vcaVar.mo14711J0(), EmailBusinessType.TYPE_REGISTER.getValue(), new C5990y(i));
        } catch (YYServiceUnboundException unused2) {
            compatBaseActivity.S0();
        }
    }
}

~~~

## video/like/pxl.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.os.Bundle;
import android.os.IBinder;
import com.facebook.appevents.AppEventsLogger;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.SignupPwActivity;
import com.yy.iheima.login.utils.LoginCommonErrorDialogKt;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.Nullable;
import sg.bigo.core.eventbus.z;
import sg.bigo.live.accountAuth.h0;
import sg.bigo.live.login.b;

/* loaded from: /tmp/dex/classes13.dex */
public final class pxl implements zua {

    /* renamed from: z */
    final /* synthetic */ nxl f21542z;

    pxl(nxl nxlVar) {
        this.f21542z = nxlVar;
    }

    /* renamed from: Wc */
    public final void m19619Wc(final int i, boolean z, @Nullable String str, @Nullable final String str2, @Nullable Map map) {
        hrp.x("RegisterHelper", "registerWithPinCode onOpFailed error:" + i + ", data:" + str);
        final nxl nxlVar = this.f21542z;
        qdp.w(new Runnable() { // from class: video.like.oxl
            @Override // java.lang.Runnable
            public final void run() {
                nxl nxlVar2 = nxlVar;
                Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                int i2 = i;
                b.C(i2);
                nxlVar2.f20571u.S0();
                if (i2 == 420) {
                    SignupPwActivity.sj(nxlVar2.f20571u);
                } else if (i2 == 524) {
                    pkp.w(p6m.z(i2, nxlVar2.f20571u), 1);
                    CompatBaseActivity compatBaseActivity = nxlVar2.f20571u;
                    Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
                    compatBaseActivity.finish();
                    b.K();
                } else if (i2 == 531) {
                    try {
                        sf3 sf3Var = new sf3();
                        String str3 = str2;
                        if (str3 == null) {
                            str3 = "";
                        }
                        sf3Var.f(str3);
                        if (sf3Var.v() != null) {
                            h0.i0(sf3Var, nxlVar2.f20571u);
                        } else {
                            pkp.w(p6m.z(i2, nxlVar2.f20571u), 1);
                        }
                    } catch (Exception unused) {
                        hrp.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                        pkp.w(p6m.z(i2, nxlVar2.f20571u), 1);
                    }
                } else if (i2 == 465) {
                    LoginCommonErrorDialogKt.z(nxlVar2.f20571u, c8m.d(2131890654));
                } else if (i2 != 466) {
                    pkp.w(p6m.z(i2, nxlVar2.f20571u), 1);
                } else {
                    LoginCommonErrorDialogKt.z(nxlVar2.f20571u, c8m.d(2131890653));
                }
                nxlVar2.f20576z.mo14710I0();
                if (i2 == 13 && Utils.L(nxlVar2.f20571u)) {
                    Bundle bundle = new Bundle();
                    bundle.putString("EXTRA", "RegisterHelper:registerMailAndLoginWithPinCode");
                    z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
                }
                b.G();
            }
        });
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m19620f4(@Nullable Map<Object, Object> map) {
        hrp.u("RegisterHelper", "registerWithPinCode onOpSuccess");
        nxl nxlVar = this.f21542z;
        if (nxlVar.f20571u.m1()) {
            return;
        }
        try {
            yk3.G(nxlVar.f20570a, (String) null);
        } catch (YYServiceUnboundException unused) {
        }
        b.I(100, true);
        nxlVar.m18958c();
        enf.y().w(364);
        b.M();
        w82.y().getClass();
        w82.b("email");
        CompatBaseActivity compatBaseActivity = nxlVar.f20571u;
        Intrinsics.checkNotNullParameter(compatBaseActivity, "context");
        Bundle bundle = new Bundle();
        bundle.putString("isNewUser", "1");
        bundle.putString("loginType", "100");
        AppEventsLogger.y.getClass();
        AppEventsLogger.z.y(compatBaseActivity).y(bundle, "AdEvent_Login");
        CompatBaseActivity unused2 = nxlVar.f20571u;
        hnf.y(11);
    }

    /* renamed from: z4 */
    public final void m19621z4() {
    }
}

~~~

## video/like/q8q.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes19.dex */
public final class q8q {

    /* renamed from: x */
    private final long f21682x;

    /* renamed from: y */
    @Nullable
    private final String f21683y;

    /* renamed from: z */
    private final boolean f21684z;

    public q8q(boolean z, @Nullable String str, long j) {
        this.f21684z = z;
        this.f21683y = str;
        this.f21682x = j;
    }

    public /* synthetic */ q8q(boolean z, String str, long j, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(z, (i & 2) != 0 ? "" : str, j);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q8q)) {
            return false;
        }
        q8q q8qVar = (q8q) obj;
        return this.f21684z == q8qVar.f21684z && Intrinsics.areEqual(this.f21683y, q8qVar.f21683y) && this.f21682x == q8qVar.f21682x;
    }

    public final int hashCode() {
        int i = (this.f21684z ? 1231 : 1237) * 31;
        String str = this.f21683y;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f21682x;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public final String toString() {
        return "UplinkPinCodeData(localVerify=" + this.f21684z + ", uplinkPhoneNum=" + this.f21683y + ", uplinkPinCode=" + this.f21682x + ")";
    }

    /* renamed from: x */
    public final long m19692x() {
        return this.f21682x;
    }

    @Nullable
    /* renamed from: y */
    public final String m19693y() {
        return this.f21683y;
    }

    /* renamed from: z */
    public final boolean m19694z() {
        return this.f21684z;
    }
}

~~~

## video/like/qhi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex/classes13.dex */
public final class qhi implements k5b {

    /* renamed from: h */
    @NotNull
    public static final C6102z f21779h = new C6102z(null);

    /* renamed from: i */
    private static int f21780i = 1062932;

    /* renamed from: d */
    private int f21783d;

    /* renamed from: g */
    private int f21785g;

    /* renamed from: w */
    private int f21788w;

    /* renamed from: x */
    private int f21789x;

    /* renamed from: z */
    private int f21791z;

    /* renamed from: y */
    @Nullable
    private String f21790y = "";

    /* renamed from: v */
    @Nullable
    private String f21787v = "";

    /* renamed from: u */
    @NotNull
    private byte[] f21786u = new byte[0];

    /* renamed from: b */
    @Nullable
    private String f21781b = "";

    /* renamed from: c */
    @Nullable
    private String f21782c = "";

    /* renamed from: f */
    @NotNull
    private t13 f21784f = new t13();

    /* renamed from: video.like.qhi$z */
    public static final class C6102z {
        public C6102z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m19733a(int i) {
        this.f21789x = i;
    }

    /* renamed from: b */
    public final void m19734b(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f21784f = t13Var;
    }

    /* renamed from: c */
    public final void m19735c(int i) {
        this.f21785g = i;
    }

    /* renamed from: d */
    public final void m19736d(@Nullable String str) {
        this.f21782c = str;
    }

    /* renamed from: e */
    public final void m19737e(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f21786u = bArr;
    }

    /* renamed from: f */
    public final void m19738f(@Nullable String str) {
        this.f21781b = str;
    }

    /* renamed from: g */
    public final void m19739g(@Nullable String str) {
        this.f21787v = str;
    }

    /* renamed from: h */
    public final void m19740h(int i) {
        this.f21791z = i;
    }

    /* renamed from: i */
    public final void m19741i(int i) {
        this.f21788w = i;
    }

    /* renamed from: j */
    public final void m19742j(int i) {
        this.f21783d = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f21791z);
        h1l.b(this.f21790y, byteBuffer);
        byteBuffer.putInt(this.f21789x);
        byteBuffer.putInt(this.f21788w);
        h1l.b(this.f21787v, byteBuffer);
        h1l.c(this.f21786u, byteBuffer);
        h1l.b(this.f21781b, byteBuffer);
        h1l.b(this.f21782c, byteBuffer);
        byteBuffer.putInt(this.f21783d);
        this.f21784f.marshall(byteBuffer);
        byteBuffer.putInt(this.f21785g);
        return byteBuffer;
    }

    public final int seq() {
        return this.f21791z;
    }

    public final void setSeq(int i) {
        this.f21791z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f21790y) + 12 + h1l.z(this.f21787v) + h1l.w(this.f21786u) + h1l.z(this.f21781b) + h1l.z(this.f21782c) + 4;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f21784f;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64UpdatePasswdReq{seqId=" + this.f21791z + ",account=" + this.f21790y + ",accountType=" + this.f21789x + ",type=" + this.f21788w + ",pinCode=" + this.f21787v + ",newSalt=" + this.f21786u + ",oldEncryptedPasswd=" + this.f21781b + ",newEncryptedPasswd=" + this.f21782c + ",updateScene=" + this.f21783d + ",clientInfo=" + this.f21784f + ",clientVersionCode=" + this.f21785g + "}";
    }

    /* renamed from: u */
    public final void m19743u(@Nullable String str) {
        this.f21790y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f21791z = byteBuffer.getInt();
            this.f21790y = b1l.z(byteBuffer);
            this.f21789x = byteBuffer.getInt();
            this.f21788w = byteBuffer.getInt();
            this.f21787v = b1l.z(byteBuffer);
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f21786u = bArrK;
            this.f21781b = b1l.z(byteBuffer);
            this.f21782c = b1l.z(byteBuffer);
            this.f21783d = byteBuffer.getInt();
            this.f21784f.unmarshall(byteBuffer);
            this.f21785g = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f21780i;
    }
}

~~~

## video/like/r29.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package video.like;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class r29 {

    /* renamed from: x */
    private final boolean f22104x;

    /* renamed from: y */
    private final int f22105y;

    /* renamed from: z */
    @NotNull
    private final String f22106z;

    public r29(@NotNull String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.f22106z = str;
        this.f22105y = i;
        this.f22104x = z;
    }

    public /* synthetic */ r29(String str, int i, boolean z, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i2 & 2) != 0 ? 0 : i, (i2 & 4) != 0 ? false : z);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r29)) {
            return false;
        }
        r29 r29Var = (r29) obj;
        return Intrinsics.areEqual(this.f22106z, r29Var.f22106z) && this.f22105y == r29Var.f22105y && this.f22104x == r29Var.f22104x;
    }

    public final int hashCode() {
        return (((this.f22106z.hashCode() * 31) + this.f22105y) * 31) + (this.f22104x ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        return "GetPinCodeAndGoNextParams(emailAddress=" + this.f22106z + ", source=" + this.f22105y + ", isRegistered=" + this.f22104x + ")";
    }

    /* renamed from: x */
    public final boolean m19958x() {
        return this.f22104x;
    }

    /* renamed from: y */
    public final int m19959y() {
        return this.f22105y;
    }

    @NotNull
    /* renamed from: z */
    public final String m19960z() {
        return this.f22106z;
    }
}

~~~

## video/like/r8q.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes19.dex */
public final class r8q {

    /* renamed from: x */
    private final int f22182x;

    /* renamed from: y */
    private final int f22183y;

    /* renamed from: z */
    private final boolean f22184z;

    public r8q(boolean z, int i, int i2) {
        this.f22184z = z;
        this.f22183y = i;
        this.f22182x = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r8q)) {
            return false;
        }
        r8q r8qVar = (r8q) obj;
        return this.f22184z == r8qVar.f22184z && this.f22183y == r8qVar.f22183y && this.f22182x == r8qVar.f22182x;
    }

    public final int hashCode() {
        return ((((this.f22184z ? 1231 : 1237) * 31) + this.f22183y) * 31) + this.f22182x;
    }

    @NotNull
    public final String toString() {
        return "UplinkPinCodeFailedData(localVerify=" + this.f22184z + ", code=" + this.f22183y + ", requiredPincodeType=" + this.f22182x + ")";
    }

    /* renamed from: y */
    public final boolean m19992y() {
        return this.f22184z;
    }

    /* renamed from: z */
    public final int m19993z() {
        return this.f22183y;
    }
}

~~~

## video/like/s29.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class s29 {

    /* renamed from: y */
    private final int f22575y;

    /* renamed from: z */
    private final int f22576z;

    public s29(int i, int i2) {
        this.f22576z = i;
        this.f22575y = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s29)) {
            return false;
        }
        s29 s29Var = (s29) obj;
        return this.f22576z == s29Var.f22576z && this.f22575y == s29Var.f22575y;
    }

    public final int hashCode() {
        return (this.f22576z * 31) + this.f22575y;
    }

    @NotNull
    public final String toString() {
        return "GetPinCodeFailedData(reason=" + this.f22576z + ", requiredPincodeType=" + this.f22575y + ")";
    }

    /* renamed from: y */
    public final int m20278y() {
        return this.f22575y;
    }

    /* renamed from: z */
    public final int m20279z() {
        return this.f22576z;
    }
}

~~~

## video/like/s4q.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import sg.bigo.likee.login.EmailBusinessType;
import sg.bigo.live.setting.SimplifyPwSettingActivity;
import sg.bigo.sdk.blivestat.u;

/* loaded from: /tmp/dex/classes13.dex */
public final class s4q {

    /* renamed from: y */
    @NotNull
    private final CompatBaseActivity<?> f22609y;

    /* renamed from: z */
    @NotNull
    private final vca f22610z;

    /* renamed from: video.like.s4q$x */
    public static final class C6190x implements lea {

        /* renamed from: y */
        final /* synthetic */ EMailVerifyCodeEntrance f22611y;

        C6190x(EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
            this.f22611y = eMailVerifyCodeEntrance;
        }

        /* renamed from: Ff */
        public final void m20301Ff(int i, @Nullable String str, @Nullable byte[] bArr) {
            int i2;
            s4q s4qVar = s4q.this;
            s4qVar.f22609y.S0();
            enf enfVarY = enf.y();
            EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = s4qVar.f22610z.mo14712k();
            Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
            int i3 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
            if (i3 != 1) {
                i2 = 2;
                if (i3 != 2 && i3 != 3) {
                    i2 = (i3 == 4 || i3 == 5) ? 3 : 0;
                }
            } else {
                i2 = 1;
            }
            enfVarY.a(3, i2, 0L);
            pkp.w(p6m.z(i, s4qVar.f22609y), 1);
            if (i == 524) {
                s4qVar.f22610z.mo14710I0();
            }
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0044  */
        /* renamed from: bb */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void m20302bb(int i, @Nullable String str, @Nullable byte[] bArr) {
            int i2;
            s4q s4qVar = s4q.this;
            s4qVar.f22609y.S0();
            long jCurrentTimeMillis = (System.currentTimeMillis() - s4qVar.f22610z.mo14709H0()) / 1000;
            enf enfVarY = enf.y();
            EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo14712k = s4qVar.f22610z.mo14712k();
            Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo14712k, "entrance");
            int i3 = k3m.f18927z[eMailVerifyCodeEntranceMo14712k.ordinal()];
            if (i3 == 1) {
                i2 = 1;
            } else if (i3 != 2) {
                i2 = 3;
                if (i3 == 3) {
                    i2 = 2;
                } else if (i3 != 4 && i3 != 5) {
                    i2 = 0;
                }
            }
            enfVarY.a(2, i2, jCurrentTimeMillis);
            try {
                yk3.K(s4qVar.f22610z.mo14708G0());
            } catch (YYServiceUnboundException unused) {
            }
            Intent intent = new Intent();
            intent.putExtra("pincode_cookie", str);
            intent.putExtra("mail", s4qVar.f22610z.mo14708G0());
            s4qVar.f22609y.setResult(-1, intent);
            s4qVar.f22609y.finish();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f22611y;
            if (eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD) {
                SimplifyPwSettingActivity.z.x(SimplifyPwSettingActivity.l0, s4qVar.f22609y, eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD ? 16 : 1, s4qVar.f22610z.mo14708G0(), EmailBusinessType.TYPE_UPDATE_PASSWORD, s4qVar.f22610z.mo14711J0());
            }
            u.H().a0(s4qVar.f22609y.getApplicationContext(), "email");
        }
    }

    /* renamed from: video.like.s4q$y */
    public /* synthetic */ class C6191y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f22613z;

        static {
            int[] iArr = new int[EMailVerifyCodeEntrance.values().length];
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_ONLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_REBIND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22613z = iArr;
        }
    }

    /* renamed from: video.like.s4q$z */
    public static final class C6192z {
        public C6192z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C6192z(null);
    }

    public s4q(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f22610z = vcaVar;
        this.f22609y = vcaVar.getActivity();
    }

    /* renamed from: x */
    public final void m20300x(@NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
        Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
        vca vcaVar = this.f22610z;
        if (TextUtils.isEmpty(vcaVar.mo14711J0()) || TextUtils.isEmpty(vcaVar.mo14708G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f22609y;
        compatBaseActivity.mf(2131893378);
        int i = C6191y.f22613z[eMailVerifyCodeEntrance.ordinal()];
        byte value = i != 1 ? i != 2 ? (i == 3 || i == 4) ? EmailBusinessType.TYPE_UPDATE_PASSWORD.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue() : EmailBusinessType.TYPE_REBIND_MAIL.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue();
        try {
            ktd.z(vcaVar.mo14708G0(), vcaVar.mo14711J0(), value, new C6190x(eMailVerifyCodeEntrance));
        } catch (YYServiceUnboundException unused) {
            compatBaseActivity.S0();
        }
    }
}

~~~

## video/like/sw2.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import com.yy.iheima.outlets.PhoneCallLogData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class sw2 {

    /* renamed from: u */
    private final short f22898u;

    /* renamed from: v */
    @Nullable
    private final PhoneCallLogData f22899v;

    /* renamed from: w */
    @NotNull
    private final String f22900w;

    /* renamed from: x */
    private final boolean f22901x;

    /* renamed from: y */
    @Nullable
    private final String f22902y;

    /* renamed from: z */
    private final int f22903z;

    public sw2(int i, @Nullable String str, boolean z, @NotNull String str2, @Nullable PhoneCallLogData phoneCallLogData, short s2) {
        Intrinsics.checkNotNullParameter(str2, "pin");
        this.f22903z = i;
        this.f22902y = str;
        this.f22901x = z;
        this.f22900w = str2;
        this.f22899v = phoneCallLogData;
        this.f22898u = s2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw2)) {
            return false;
        }
        sw2 sw2Var = (sw2) obj;
        return this.f22903z == sw2Var.f22903z && Intrinsics.areEqual(this.f22902y, sw2Var.f22902y) && this.f22901x == sw2Var.f22901x && Intrinsics.areEqual(this.f22900w, sw2Var.f22900w) && Intrinsics.areEqual(this.f22899v, sw2Var.f22899v) && this.f22898u == sw2Var.f22898u;
    }

    public final int hashCode() {
        int i = this.f22903z * 31;
        String str = this.f22902y;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.f22901x ? 1231 : 1237)) * 31) + this.f22900w.hashCode()) * 31;
        PhoneCallLogData phoneCallLogData = this.f22899v;
        return ((iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0)) * 31) + this.f22898u;
    }

    @NotNull
    public final String toString() {
        return "CheckPinCodeAndSetPwdFailedData(reason=" + this.f22903z + ", data=" + this.f22902y + ", lbsSuccess=" + this.f22901x + ", pin=" + this.f22900w + ", callLog=" + this.f22899v + ", extraFlag=" + ((int) this.f22898u) + ")";
    }

    /* renamed from: v */
    public final int m20464v() {
        return this.f22903z;
    }

    @NotNull
    /* renamed from: w */
    public final String m20465w() {
        return this.f22900w;
    }

    /* renamed from: x */
    public final boolean m20466x() {
        return this.f22901x;
    }

    @Nullable
    /* renamed from: y */
    public final String m20467y() {
        return this.f22902y;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m20468z() {
        return this.f22899v;
    }
}

~~~

## video/like/t19.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class t19 {

    /* renamed from: y */
    private final int f22931y;

    /* renamed from: z */
    @NotNull
    private final String f22932z;

    public t19(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.f22932z = str;
        this.f22931y = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t19)) {
            return false;
        }
        t19 t19Var = (t19) obj;
        return Intrinsics.areEqual(this.f22932z, t19Var.f22932z) && this.f22931y == t19Var.f22931y;
    }

    public final int hashCode() {
        return (this.f22932z.hashCode() * 31) + this.f22931y;
    }

    @NotNull
    public final String toString() {
        return "GetMailPinCodeFailedParams(emailAddress=" + this.f22932z + ", reason=" + this.f22931y + ")";
    }

    /* renamed from: y */
    public final int m20491y() {
        return this.f22931y;
    }

    @NotNull
    /* renamed from: z */
    public final String m20492z() {
        return this.f22932z;
    }
}

~~~

## video/like/t6m.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class t6m {

    /* renamed from: w */
    private final short f22991w;

    /* renamed from: x */
    @NotNull
    private final String f22992x;

    /* renamed from: y */
    @NotNull
    private final String f22993y;

    /* renamed from: z */
    @NotNull
    private final String f22994z;

    public t6m(@NotNull String str, @NotNull String str2, @NotNull String str3, short s2) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        Intrinsics.checkNotNullParameter(str2, "pinCode");
        Intrinsics.checkNotNullParameter(str3, "newPassword");
        this.f22994z = str;
        this.f22993y = str2;
        this.f22992x = str3;
        this.f22991w = s2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6m)) {
            return false;
        }
        t6m t6mVar = (t6m) obj;
        return Intrinsics.areEqual(this.f22994z, t6mVar.f22994z) && Intrinsics.areEqual(this.f22993y, t6mVar.f22993y) && Intrinsics.areEqual(this.f22992x, t6mVar.f22992x) && this.f22991w == t6mVar.f22991w;
    }

    public final int hashCode() {
        return (((((this.f22994z.hashCode() * 31) + this.f22993y.hashCode()) * 31) + this.f22992x.hashCode()) * 31) + this.f22991w;
    }

    @NotNull
    public final String toString() {
        return "ResetPasswordParams(emailAddress=" + this.f22994z + ", pinCode=" + this.f22993y + ", newPassword=" + this.f22992x + ", extraFlag=" + ((int) this.f22991w) + ")";
    }

    @NotNull
    /* renamed from: w */
    public final String m20528w() {
        return this.f22993y;
    }

    @NotNull
    /* renamed from: x */
    public final String m20529x() {
        return this.f22992x;
    }

    /* renamed from: y */
    public final short m20530y() {
        return this.f22991w;
    }

    @NotNull
    /* renamed from: z */
    public final String m20531z() {
        return this.f22994z;
    }
}

~~~

## video/like/tw2.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import com.yy.iheima.outlets.PhoneCallLogData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class tw2 {

    /* renamed from: y */
    @Nullable
    private final PhoneCallLogData f23346y;

    /* renamed from: z */
    @NotNull
    private final String f23347z;

    public tw2(@NotNull String str, @Nullable PhoneCallLogData phoneCallLogData) {
        Intrinsics.checkNotNullParameter(str, "pin");
        this.f23347z = str;
        this.f23346y = phoneCallLogData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw2)) {
            return false;
        }
        tw2 tw2Var = (tw2) obj;
        return Intrinsics.areEqual(this.f23347z, tw2Var.f23347z) && Intrinsics.areEqual(this.f23346y, tw2Var.f23346y);
    }

    public final int hashCode() {
        int iHashCode = this.f23347z.hashCode() * 31;
        PhoneCallLogData phoneCallLogData = this.f23346y;
        return iHashCode + (phoneCallLogData == null ? 0 : phoneCallLogData.hashCode());
    }

    @NotNull
    public final String toString() {
        return "CheckPinCodeAndSetPwdSuccessData(pin=" + this.f23347z + ", callLog=" + this.f23346y + ")";
    }

    @NotNull
    /* renamed from: y */
    public final String m20732y() {
        return this.f23347z;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m20733z() {
        return this.f23346y;
    }
}

~~~

## video/like/u29.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class u29 {

    /* renamed from: z */
    @NotNull
    private final String f23416z;

    public u29(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.f23416z = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u29) && Intrinsics.areEqual(this.f23416z, ((u29) obj).f23416z);
    }

    public final int hashCode() {
        return this.f23416z.hashCode();
    }

    @NotNull
    public final String toString() {
        return "GetPincodeParams(emailAddress=" + this.f23416z + ")";
    }

    @NotNull
    /* renamed from: z */
    public final String m20768z() {
        return this.f23416z;
    }
}

~~~

## video/like/usd.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.content.Context;
import android.os.Bundle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes13.dex */
public final class usd extends xtd {

    /* renamed from: f */
    @Nullable
    private final fda f23712f;

    /* renamed from: g */
    @Nullable
    private final String f23713g;

    /* renamed from: h */
    @Nullable
    private final String f23714h;

    /* renamed from: i */
    private final byte f23715i;

    /* renamed from: j */
    private final byte f23716j;

    /* renamed from: k */
    @Nullable
    private String f23717k;

    /* renamed from: video.like.usd$y */
    public static final class C6290y extends t4m<dhi> {
        C6290y() {
        }

        public void onResponse(@Nullable dhi dhiVar) {
            usd usdVar = usd.this;
            int i = kh1.d;
            usdVar.c(dhiVar);
            usd.this.m20951g(dhiVar);
        }

        public void onTimeout() {
            usd usdVar = usd.this;
            int i = kh1.d;
            usdVar.b((byte) 1, true);
        }
    }

    /* renamed from: video.like.usd$z */
    public static final class C6291z {
        public C6291z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C6291z(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public usd(@NotNull String str, @NotNull Context context, @NotNull ira iraVar, @Nullable fda fdaVar, @Nullable String str2, @Nullable String str3, byte b, byte b2) {
        super(str, context, iraVar);
        Intrinsics.checkNotNullParameter(str, "sessionKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iraVar, "lbsManager");
        this.f23712f = fdaVar;
        this.f23713g = str2;
        this.f23714h = str3;
        this.f23715i = b;
        this.f23716j = b2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m20951g(dhi dhiVar) {
        if (dhiVar != null) {
            int iM16133a = dhiVar.m16133a();
            fda fdaVar = this.f23712f;
            if (iM16133a == 200) {
                id0 id0VarM16136x = dhiVar.m16136x();
                ira iraVar = ((kh1) this).y;
                if (id0VarM16136x != null) {
                    iraVar.saveDefaultLbsAddress(id0VarM16136x.b(), id0VarM16136x.a());
                    iraVar.saveBackupLbsAddress(id0VarM16136x.u(), id0VarM16136x.x());
                }
                int iO = iraVar.a0() ? iraVar.O() : 0;
                if (id0VarM16136x != null) {
                    ((kh1) this).y.saveHardCodeProxyFromLbs(this.f23717k, id0VarM16136x.d(), id0VarM16136x.c(), id0VarM16136x.e(), id0VarM16136x.f(), iO);
                }
                String strM16135u = dhiVar.m16135u();
                byte[] bArrM16134b = dhiVar.m16134b();
                if (fdaVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("result_code", 0);
                    bundle.putString("pincode_cookie", strM16135u);
                    bundle.putByteArray("salt", bArrM16134b);
                    fdaVar.onResult(bundle);
                }
            } else {
                tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode failed, resCode:" + dhiVar.m16133a());
                int iM16133a2 = dhiVar.m16133a();
                String strM16135u2 = dhiVar.m16135u();
                byte[] bArrM16134b2 = dhiVar.m16134b();
                if (fdaVar != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("result_code", iM16133a2);
                    bundle2.putString("pincode_cookie", strM16135u2);
                    bundle2.putByteArray("salt", bArrM16134b2);
                    fdaVar.onResult(bundle2);
                }
            }
        }
        if (dhiVar == null) {
            m20952d();
        }
    }

    /* renamed from: d */
    public final void m20952d() {
        tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode.onAllFailed");
        fda fdaVar = this.f23712f;
        if (fdaVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("result_code", 13);
            bundle.putString("pincode_cookie", null);
            bundle.putByteArray("salt", null);
            fdaVar.onResult(bundle);
        }
    }

    /* renamed from: e */
    public final void m20953e() {
    }

    @NotNull
    /* renamed from: u */
    public final k5b m20954u() {
        return new dhi();
    }

    @NotNull
    /* renamed from: w */
    public final k5b m20955w() {
        Context context = ((kh1) this).z;
        this.f23717k = mnq.a(mnq.i(context), mnq.g(context), context);
        chi chiVar = new chi();
        chiVar.m15908d(this.f23713g);
        chiVar.m15911g(this.f23714h);
        chiVar.m15905a(this.f23715i);
        chiVar.m15910f(this.f23716j);
        ira iraVar = ((kh1) this).y;
        chiVar.m15909e(iraVar.t());
        chiVar.m15906b(ysd.m22004y(false));
        chiVar.m15907c(fvj.a());
        Intrinsics.checkNotNullExpressionValue(iraVar, "mLbsManager");
        chiVar.m15913u(ysd.m22005z(iraVar));
        chiVar.m15912h(iraVar.g());
        return chiVar;
    }

    /* renamed from: x */
    public final boolean m20956x(@Nullable Object obj) {
        return obj instanceof usd;
    }

    /* renamed from: y */
    public final boolean m20957y(@Nullable k5b k5bVar) {
        if (!(k5bVar instanceof dhi)) {
            return false;
        }
        m20951g((dhi) k5bVar);
        return true;
    }

    /* renamed from: z */
    public final int m20958z() {
        k5b k5bVarM20955w = m20955w();
        q8n q8nVarK = q8n.k();
        chi.f15577f.getClass();
        chi chiVar = (chi) k5bVarM20955w;
        q8nVarK.R(chi.f15578g, chiVar.size(), ((kh1) this).w, true);
        ((kh1) this).y.x(k5bVarM20955w, new C6290y());
        return chiVar.size();
    }
}

~~~

## video/like/uw2.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import com.yy.iheima.outlets.PhoneCallLogData;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex/classes28.dex */
public final class uw2 {

    /* renamed from: v */
    @Nullable
    private final PhoneCallLogData f23738v;

    /* renamed from: w */
    @NotNull
    private final String f23739w;

    /* renamed from: x */
    private final boolean f23740x;

    /* renamed from: y */
    @Nullable
    private final String f23741y;

    /* renamed from: z */
    private final int f23742z;

    public uw2(int i, @Nullable String str, boolean z, @NotNull String str2, @Nullable PhoneCallLogData phoneCallLogData) {
        Intrinsics.checkNotNullParameter(str2, "pin");
        this.f23742z = i;
        this.f23741y = str;
        this.f23740x = z;
        this.f23739w = str2;
        this.f23738v = phoneCallLogData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw2)) {
            return false;
        }
        uw2 uw2Var = (uw2) obj;
        return this.f23742z == uw2Var.f23742z && Intrinsics.areEqual(this.f23741y, uw2Var.f23741y) && this.f23740x == uw2Var.f23740x && Intrinsics.areEqual(this.f23739w, uw2Var.f23739w) && Intrinsics.areEqual(this.f23738v, uw2Var.f23738v);
    }

    public final int hashCode() {
        int i = this.f23742z * 31;
        String str = this.f23741y;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.f23740x ? 1231 : 1237)) * 31) + this.f23739w.hashCode()) * 31;
        PhoneCallLogData phoneCallLogData = this.f23738v;
        return iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CheckPinCodeForLoginFailedData(reason=" + this.f23742z + ", data=" + this.f23741y + ", lbsSuccess=" + this.f23740x + ", pin=" + this.f23739w + ", callLog=" + this.f23738v + ")";
    }

    /* renamed from: v */
    public final int m20970v() {
        return this.f23742z;
    }

    @NotNull
    /* renamed from: w */
    public final String m20971w() {
        return this.f23739w;
    }

    /* renamed from: x */
    public final boolean m20972x() {
        return this.f23740x;
    }

    @Nullable
    /* renamed from: y */
    public final String m20973y() {
        return this.f23741y;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m20974z() {
        return this.f23738v;
    }
}

~~~

## video/like/v5m.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EmailBusinessType;

/* loaded from: /tmp/dex/classes13.dex */
public final class v5m {

    /* renamed from: v */
    @NotNull
    private final String f23849v;

    /* renamed from: w */
    @NotNull
    private final String f23850w;

    /* renamed from: x */
    private final int f23851x;

    /* renamed from: y */
    private final boolean f23852y;

    /* renamed from: z */
    @NotNull
    private final EmailBusinessType f23853z;

    public v5m(@NotNull EmailBusinessType emailBusinessType, boolean z, int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "pinCode");
        this.f23853z = emailBusinessType;
        this.f23852y = z;
        this.f23851x = i;
        this.f23850w = str;
        this.f23849v = str2;
    }

    public /* synthetic */ v5m(EmailBusinessType emailBusinessType, boolean z, int i, String str, String str2, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(emailBusinessType, z, i, (i2 & 8) != 0 ? "" : str, (i2 & 16) != 0 ? "" : str2);
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v5m)) {
            return false;
        }
        v5m v5mVar = (v5m) obj;
        return this.f23853z == v5mVar.f23853z && this.f23852y == v5mVar.f23852y && this.f23851x == v5mVar.f23851x && Intrinsics.areEqual(this.f23850w, v5mVar.f23850w) && Intrinsics.areEqual(this.f23849v, v5mVar.f23849v);
    }

    public final int hashCode() {
        return (((((((this.f23853z.hashCode() * 31) + (this.f23852y ? 1231 : 1237)) * 31) + this.f23851x) * 31) + this.f23850w.hashCode()) * 31) + this.f23849v.hashCode();
    }

    @NotNull
    public final String toString() {
        return "RequestResult(businessType=" + this.f23853z + ", result=" + this.f23852y + ", code=" + this.f23851x + ", email=" + this.f23850w + ", pinCode=" + this.f23849v + ")";
    }

    /* renamed from: v */
    public final boolean m21062v() {
        return this.f23852y;
    }

    @NotNull
    /* renamed from: w */
    public final String m21063w() {
        return this.f23849v;
    }

    @NotNull
    /* renamed from: x */
    public final String m21064x() {
        return this.f23850w;
    }

    /* renamed from: y */
    public final int m21065y() {
        return this.f23851x;
    }

    @NotNull
    /* renamed from: z */
    public final EmailBusinessType m21066z() {
        return this.f23853z;
    }
}

~~~

## video/like/vca.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie

~~~java
package video.like;

import com.yy.iheima.CompatBaseActivity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;

/* loaded from: /tmp/dex/classes13.dex */
public interface vca {
    @Nullable
    /* renamed from: G0 */
    String mo14708G0();

    /* renamed from: H0 */
    long mo14709H0();

    /* renamed from: I0 */
    void mo14710I0();

    @Nullable
    /* renamed from: J0 */
    String mo14711J0();

    @NotNull
    CompatBaseActivity<?> getActivity();

    @Nullable
    String getCountryCode();

    @NotNull
    /* renamed from: k */
    EMailVerifyCodeEntrance mo14712k();
}

~~~

## video/like/wcp.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY

~~~java
package video.like;

import android.content.Intent;
import android.os.Bundle;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.ThirdLoginViewContainer;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import sg.bigo.live.login.LoginActivity;
import sg.bigo.live.login.b;

/* loaded from: /tmp/dex/classes13.dex */
public final class wcp {

    /* renamed from: v */
    @Nullable
    private ycp f24377v;

    /* renamed from: w */
    @Nullable
    private jmf f24378w;

    /* renamed from: x */
    @NotNull
    private final EMailVerifyCodeEntrance f24379x;

    /* renamed from: y */
    @NotNull
    private final ThirdLoginViewContainer f24380y;

    /* renamed from: z */
    @NotNull
    private final CompatBaseActivity<?> f24381z;

    public wcp(@NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull ThirdLoginViewContainer thirdLoginViewContainer, @NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intrinsics.checkNotNullParameter(thirdLoginViewContainer, "thirdLoginViewContainer");
        Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
        this.f24381z = compatBaseActivity;
        this.f24380y = thirdLoginViewContainer;
        this.f24379x = eMailVerifyCodeEntrance;
    }

    /* renamed from: z */
    public static void m21398z(wcp wcpVar, ycp ycpVar, omf omfVar) {
        Intrinsics.checkNotNullParameter(wcpVar, "this$0");
        Intrinsics.checkNotNullParameter(ycpVar, "$it");
        if (omfVar.y == -2) {
            wcpVar.f24381z.finish();
            LoginActivity loginActivityNj = LoginActivity.nj();
            if (loginActivityNj != null) {
                loginActivityNj.finish();
            }
            b.q(901, wcpVar.f24381z, -2);
        } else {
            ycpVar.c(omfVar);
        }
        int iK = ogn.k();
        if (-1 != iK) {
            enf enfVarY = enf.y();
            enfVarY.o("login_result", LoginActivity.oj(iK));
            enfVarY.w(149);
        }
        if (66 == omfVar.y) {
            enf.y().w(173);
        }
    }

    /* renamed from: a */
    public final void m21399a() {
        ycp ycpVar;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
        if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f24377v) != null) {
            ycpVar.b();
        }
    }

    /* renamed from: b */
    public final void m21400b(@NotNull Bundle bundle) {
        ycp ycpVar;
        Intrinsics.checkNotNullParameter(bundle, "outState");
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
        if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f24377v) != null) {
            bundle.putInt("auth_type", ycpVar.y());
        }
        jmf jmfVar = this.f24378w;
        if (jmfVar == null || !jmfVar.isShowing()) {
            return;
        }
        bundle.putBoolean("key_state_third_login_dialog_show", true);
    }

    /* renamed from: c */
    public final void m21401c() {
        CompatBaseActivity<?> compatBaseActivity = this.f24381z;
        if (compatBaseActivity.m1()) {
            return;
        }
        if (this.f24378w == null) {
            if (this.f24377v == null) {
                this.f24377v = new ycp(compatBaseActivity, new vcp(), 100);
            }
            this.f24378w = new jmf(compatBaseActivity, this.f24377v);
        }
        ycp ycpVar = this.f24377v;
        if (ycpVar != null) {
            ycpVar.f("3");
        }
        jmf jmfVar = this.f24378w;
        if (jmfVar == null || jmfVar.isShowing()) {
            return;
        }
        jmfVar.show();
        enf.y().w(58);
    }

    /* renamed from: u */
    public final void m21402u(int i, int i2, @Nullable Intent intent) {
        ycp ycpVar;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
        if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f24377v) != null) {
            ycpVar.a(i, i2, intent);
        }
    }

    /* renamed from: v */
    public final void m21403v(@Nullable Bundle bundle) {
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        ThirdLoginViewContainer thirdLoginViewContainer = this.f24380y;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f24379x;
        if (eMailVerifyCodeEntrance2 != eMailVerifyCodeEntrance && eMailVerifyCodeEntrance2 != EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) {
            thirdLoginViewContainer.setVisibility(8);
            return;
        }
        ycp ycpVar = this.f24377v;
        CompatBaseActivity<?> compatBaseActivity = this.f24381z;
        if (ycpVar == null) {
            this.f24377v = new ycp(compatBaseActivity, new vcp(), 100);
        }
        ycp ycpVar2 = this.f24377v;
        Intrinsics.checkNotNull(ycpVar2);
        ycpVar2.f("2");
        if (bundle != null) {
            int i = bundle.getInt("auth_type");
            ycp ycpVar3 = this.f24377v;
            if (ycpVar3 != null) {
                ycpVar3.d(i);
            }
        }
        final ycp ycpVar4 = this.f24377v;
        if (ycpVar4 != null) {
            thirdLoginViewContainer.i(ThirdLoginViewContainer.p, ycpVar4.w(), false);
            thirdLoginViewContainer.setEntryHandler(new ThirdLoginViewContainer.z() { // from class: video.like.ucp
                /* renamed from: y */
                public final void m20823y(omf omfVar) {
                    wcp.m21398z(this.f23509z, ycpVar4, omfVar);
                }
            });
        }
        thirdLoginViewContainer.setLineAndArrowParams(compatBaseActivity.getResources().getColor(2131099834), 2131237141);
    }

    /* renamed from: w */
    public final void m21404w() {
        jmf jmfVar = this.f24378w;
        if (jmfVar == null || !jmfVar.isShowing()) {
            return;
        }
        jmfVar.dismiss();
    }

    /* renamed from: x */
    public final void m21405x() {
        if (this.f24381z.m1()) {
            return;
        }
        jmf jmfVar = this.f24378w;
        if (jmfVar != null && jmfVar.isShowing()) {
            jmfVar.dismiss();
        }
        ycp ycpVar = this.f24377v;
        if (ycpVar != null) {
            ycpVar.f("2");
        }
    }

    /* renamed from: y */
    public final boolean m21406y() {
        jmf jmfVar = this.f24378w;
        if (jmfVar != null) {
            Intrinsics.checkNotNull(jmfVar);
            if (jmfVar.isShowing()) {
                return false;
            }
        }
        return true;
    }
}

~~~
