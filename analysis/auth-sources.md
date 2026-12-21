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

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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
        if (mailBindActivity.m1()) {
            return;
        }
        ixf ixfVar = mailBindActivity.f14151g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f18469c.requestFocus();
        InputMethodManager inputMethodManager = mailBindActivity.f14158n0;
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(1, 0);
        }
    }

    /* renamed from: qj */
    public static void m14558qj(MailBindActivity mailBindActivity, boolean z) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        ixf ixfVar = null;
        if (!z) {
            ixf ixfVar2 = mailBindActivity.f14151g0;
            if (ixfVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar2;
            }
            ixfVar.f18471f.setVisibility(8);
            return;
        }
        ixf ixfVar3 = mailBindActivity.f14151g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        Editable text = ixfVar3.f18469c.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (StringsKt.u0(text).length() > 0) {
            ixf ixfVar4 = mailBindActivity.f14151g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar4;
            }
            ixfVar.f18471f.setVisibility(0);
            return;
        }
        ixf ixfVar5 = mailBindActivity.f14151g0;
        if (ixfVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar = ixfVar5;
        }
        ixfVar.f18471f.setVisibility(8);
    }

    /* renamed from: rj */
    public static void m14559rj(MailBindActivity mailBindActivity, View view) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        if (mailBindActivity.m14567zj()) {
            mailBindActivity.Oi(0, 2131887371, 2131893504, 2131893237, new lvf(mailBindActivity));
            return;
        }
        mailBindActivity.hideKeyboard(view);
        mailBindActivity.finish();
        sg.bigo.live.login.b.K();
    }

    /* renamed from: vj */
    public static final void m14563vj(MailBindActivity mailBindActivity) throws NumberFormatException {
        mailBindActivity.m14553Cj(false);
        ixf ixfVar = mailBindActivity.f14151g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f18469c.setEnabled(true);
        mailBindActivity.m14565xj(false);
    }

    /* renamed from: wj */
    private final void m14564wj() throws NumberFormatException {
        int i;
        if (m14566yj()) {
            ixf ixfVar = this.f14151g0;
            Enum r1 = null;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            String string = ixfVar.f18469c.getText().toString();
            int length = string.length() - 1;
            boolean z = false;
            int i2 = 0;
            boolean z2 = false;
            while (i2 <= length) {
                boolean z3 = Intrinsics.compare(string.charAt(!z2 ? i2 : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i2++;
                } else {
                    z2 = true;
                }
            }
            String string2 = string.subSequence(i2, length + 1).toString();
            if (TextUtils.isEmpty(string2)) {
                pkp.z(2131891373, 1);
            } else {
                try {
                    i = Integer.parseInt(string2);
                } catch (Exception unused) {
                    i = 0;
                }
                if (i < 100000) {
                    pkp.z(2131888373, 1);
                } else {
                    z = true;
                }
            }
            if (z) {
                ixf ixfVar2 = this.f14151g0;
                if (ixfVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    ixfVar2 = null;
                }
                Editable text = ixfVar2.f18468b.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                String string3 = StringsKt.u0(text).toString();
                ixf ixfVar3 = this.f14151g0;
                if (ixfVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    ixfVar3 = null;
                }
                Editable text2 = ixfVar3.f18469c.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                String string4 = StringsKt.u0(text2).toString();
                mf(2131890618);
                xmn xmnVar = this.f14160p0;
                if (xmnVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    xmnVar = null;
                }
                Enum r3 = this.f14154j0;
                if (r3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                } else {
                    r1 = r3;
                }
                xmnVar.e9(new AbstractC5283z.z(C5274y.f14164z[r1.ordinal()] == 1 ? EmailBusinessType.TYPE_BIND_MAIL : EmailBusinessType.TYPE_REBIND_MAIL, string3, string4, this.f14152h0, this.f14153i0));
                o6k.m(131, this.f14155k0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xj */
    public final void m14565xj(boolean z) throws NumberFormatException {
        ixf ixfVar = this.f14151g0;
        ixf ixfVar2 = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        if (StringsKt.u0(ixfVar.f18469c.getText().toString()).toString().length() != 6) {
            ixf ixfVar3 = this.f14151g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar3;
            }
            ixfVar2.f18478x.setEnabled(false);
            return;
        }
        ixf ixfVar4 = this.f14151g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar4 = null;
        }
        if (ixfVar4.f18468b.getText().toString().length() <= 0) {
            ixf ixfVar5 = this.f14151g0;
            if (ixfVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar5;
            }
            ixfVar2.f18478x.setEnabled(false);
            return;
        }
        ixf ixfVar6 = this.f14151g0;
        if (ixfVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar2 = ixfVar6;
        }
        ixfVar2.f18478x.setEnabled(true);
        if (z) {
            m14552Bj(false);
            m14564wj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: yj */
    private final boolean m14566yj() {
        ixf ixfVar = this.f14151g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        Editable text = ixfVar.f18468b.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String string = StringsKt.u0(text).toString();
        if (TextUtils.isEmpty(string)) {
            pkp.w(c8m.d(2131887367), 0);
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        if (!patternCompile.matcher(string).find()) {
            m14552Bj(true);
            Ui(2131888363, getString(2131887368, string), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            return false;
        }
        this.f14156l0 = string;
        EMailBindEntrance eMailBindEntrance = this.f14154j0;
        if (eMailBindEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailBindEntrance = null;
        }
        if (eMailBindEntrance == EMailBindEntrance.REBIND) {
            try {
                Result.z zVar = Result.Companion;
                String strA = yk3.a();
                if (!TextUtils.isEmpty(this.f14156l0) && StringsKt.E(this.f14156l0, strA, false)) {
                    Ui(2131888363, getString(2131892144), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                    return false;
                }
                Result.constructor-impl(Unit.z);
            } catch (Throwable th) {
                Result.z zVar2 = Result.Companion;
                Result.constructor-impl(kotlin.u.z(th));
            }
        }
        return Nh();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zj */
    private final boolean m14567zj() {
        ixf ixfVar = this.f14151g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        return !Intrinsics.areEqual(ixfVar.f18477w.getText().toString(), getString(2131890662));
    }

    /* renamed from: mi */
    protected final boolean m14568mi() {
        return true;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) throws NumberFormatException {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ixf ixfVar = null;
        if (id == 1996554260) {
            ixf ixfVar2 = this.f14151g0;
            if (ixfVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar2;
            }
            ixfVar.f18468b.setText("");
            return;
        }
        if (id == 1996554261) {
            ixf ixfVar3 = this.f14151g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar3;
            }
            ixfVar.f18469c.setText("");
            return;
        }
        if (id != 1996554245) {
            if (id == 1996554241) {
                o6k.m(TECameraResult.Info.TET_CAMERA_SUPPORT_HDR, this.f14155k0);
                m14552Bj(false);
                m14564wj();
                return;
            }
            return;
        }
        o6k.m(TECameraResult.Info.TET_CAMERA_STARTING_PREVIEW, this.f14155k0);
        m14552Bj(false);
        if (m14566yj()) {
            ixf ixfVar4 = this.f14151g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar4 = null;
            }
            Editable text = ixfVar4.f18468b.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String string = StringsKt.u0(text).toString();
            LinkedHashMap linkedHashMap = this.f14159o0;
            Object h9kVar = linkedHashMap.get(string);
            if (h9kVar == null) {
                h9kVar = new h9k(string);
                linkedHashMap.put(string, h9kVar);
            }
            h9k h9kVar2 = (h9k) h9kVar;
            h9kVar2.d(this.f14161q0);
            if (h9kVar2.e(PinCodeType.UNKNOWN)) {
                return;
            }
            mf(2131890583);
            xmn xmnVar = this.f14160p0;
            if (xmnVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                xmnVar = null;
            }
            Enum r4 = this.f14154j0;
            if (r4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                r4 = null;
            }
            EmailBusinessType emailBusinessType = C5274y.f14164z[r4.ordinal()] == 1 ? EmailBusinessType.TYPE_BIND_MAIL : EmailBusinessType.TYPE_REBIND_MAIL;
            ixf ixfVar5 = this.f14151g0;
            if (ixfVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar5;
            }
            Editable text2 = ixfVar.f18468b.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            xmnVar.e9(new AbstractC5283z.y(emailBusinessType, StringsKt.u0(text2).toString()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C5279v c5279v = null;
        this.f14160p0 = r.y(this, (q.y) null).z(C5279v.class);
        Intent intent = getIntent();
        EMailBindEntrance eMailBindEntrance = EMailBindEntrance.BIND;
        int intExtra = intent.getIntExtra("entrance", eMailBindEntrance.getEntrance());
        this.f14155k0 = getIntent().getIntExtra(ChatHistoryFragment.SOURCE_FROM, 0);
        this.f14152h0 = getIntent().getStringExtra("mail");
        this.f14153i0 = getIntent().getStringExtra("pincode_cookie");
        EMailBindEntrance.Companion.getClass();
        EMailBindEntrance eMailBindEntrance2 = (EMailBindEntrance) EMailBindEntrance.access$getValueMap$cp().get(Integer.valueOf(intExtra));
        if (eMailBindEntrance2 == null) {
            eMailBindEntrance2 = EMailBindEntrance.UNKNOWN;
        }
        this.f14154j0 = eMailBindEntrance2;
        ixf ixfVarInflate = ixf.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(ixfVarInflate, "inflate(...)");
        this.f14151g0 = ixfVarInflate;
        if (ixfVarInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVarInflate = null;
        }
        setContentView(ixfVarInflate.m17616w());
        ixf ixfVar = this.f14151g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        Hi(ixfVar.f18473h);
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.f14158n0 = (InputMethodManager) systemService;
        ixf ixfVar2 = this.f14151g0;
        if (ixfVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar2 = null;
        }
        ixfVar2.f18473h.setNavigationOnClickListener(new View.OnClickListener() { // from class: video.like.mvf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MailBindActivity.m14559rj(this.f20149z, view);
            }
        });
        this.f14157m0 = new Runnable() { // from class: video.like.qvf
            @Override // java.lang.Runnable
            public final void run() {
                MailBindActivity.m14556oj(this.f22028z);
            }
        };
        ixf ixfVar3 = this.f14151g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        EditText editText = ixfVar3.f18468b;
        Runnable runnable = this.f14157m0;
        if (runnable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
            runnable = null;
        }
        editText.postDelayed(runnable, 200L);
        final ixf ixfVar4 = this.f14151g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar4 = null;
        }
        ixfVar4.f18474i.setEditTextFocused(new Function0<Boolean>() { // from class: sg.bigo.maillogin.bind.MailBindActivity$initEtEmail$2$1
            {
                super(0);
            }

            @NotNull
            /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m24744invoke() {
                return Boolean.valueOf(ixfVar4.f18468b.isFocused());
            }
        });
        List listN0 = kotlin.collections.v.n0(CloudSettingsConsumer.a());
        Intrinsics.checkNotNull(listN0, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
        EmailSuffixView.y yVar = new EmailSuffixView.y((ArrayList) listN0);
        yVar.Z(new Function1<String, Unit>() { // from class: sg.bigo.maillogin.bind.MailBindActivity$initEtEmail$2$2$1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull String str) {
                String string;
                Intrinsics.checkNotNullParameter(str, "suffix");
                Editable text = ixfVar4.f18468b.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                int iJ = StringsKt.J(string, "@", 0, false, 6);
                if (iJ == -1) {
                    ixfVar4.f18468b.append(str);
                    Selection.setSelection(ixfVar4.f18468b.getText(), string.length());
                    return;
                }
                ixfVar4.f18468b.setText(((Object) string.subSequence(0, iJ)) + str);
                Selection.setSelection(ixfVar4.f18468b.getText(), iJ);
            }
        });
        EmailSuffixView emailSuffixView = ixfVar4.f18474i;
        emailSuffixView.getRecyclerView().setAdapter(yVar);
        Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
        emailSuffixView.v(this, this, false);
        ixfVar4.f18468b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rvf
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i = MailBindActivity.f14150s0;
                ixf ixfVar5 = ixfVar4;
                Intrinsics.checkNotNullParameter(ixfVar5, "$this_apply");
                if (z) {
                    Editable text = ixfVar5.f18468b.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    int length = StringsKt.u0(text).length();
                    ImageView imageView = ixfVar5.f18470d;
                    if (length > 0) {
                        imageView.setVisibility(0);
                    } else {
                        imageView.setVisibility(8);
                    }
                } else {
                    ixfVar5.f18470d.setVisibility(8);
                }
                ixfVar5.f18474i.u(z);
            }
        });
        EMailBindEntrance eMailBindEntrance3 = this.f14154j0;
        if (eMailBindEntrance3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailBindEntrance3 = null;
        }
        if (eMailBindEntrance3 == eMailBindEntrance) {
            String strV = sg.bigo.live.pref.z.x().g.v();
            if (!TextUtils.isEmpty(strV)) {
                ixf ixfVar5 = this.f14151g0;
                if (ixfVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    ixfVar5 = null;
                }
                ixfVar5.f18468b.setText(strV);
            }
        }
        ixf ixfVar6 = this.f14151g0;
        if (ixfVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar6 = null;
        }
        ixfVar6.f18479y.setOnTouchListener(this);
        ixf ixfVar7 = this.f14151g0;
        if (ixfVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar7 = null;
        }
        ixfVar7.f18468b.addTextChangedListener(new C5282y(this));
        ixf ixfVar8 = this.f14151g0;
        if (ixfVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar8 = null;
        }
        ixfVar8.f18470d.setOnClickListener(this);
        ixf ixfVar9 = this.f14151g0;
        if (ixfVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar9 = null;
        }
        ixfVar9.f18469c.addTextChangedListener(new C5281x(this));
        ixf ixfVar10 = this.f14151g0;
        if (ixfVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar10 = null;
        }
        ixfVar10.f18471f.setOnClickListener(this);
        ixf ixfVar11 = this.f14151g0;
        if (ixfVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar11 = null;
        }
        ixfVar11.f18476v.setOnClickListener(this);
        ixf ixfVar12 = this.f14151g0;
        if (ixfVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar12 = null;
        }
        SmsVerifyButton smsVerifyButton = ixfVar12.f18477w;
        ixf ixfVar13 = this.f14151g0;
        if (ixfVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar13 = null;
        }
        smsVerifyButton.setPView(ixfVar13.f18476v);
        ixf ixfVar14 = this.f14151g0;
        if (ixfVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar14 = null;
        }
        ixfVar14.f18478x.setOnClickListener(this);
        ixf ixfVar15 = this.f14151g0;
        if (ixfVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar15 = null;
        }
        ixfVar15.f18472g.setVisibility(8);
        ixf ixfVar16 = this.f14151g0;
        if (ixfVar16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar16 = null;
        }
        ixfVar16.f18469c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.nvf
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                MailBindActivity.m14558qj(this.f20536z, z);
            }
        });
        C5279v c5279v2 = this.f14160p0;
        if (c5279v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c5279v2 = null;
        }
        c5279v2.m14578ck().v(this, new g1i() { // from class: video.like.ovf
            public final void onChanged(Object obj) {
                MailBindActivity.m14554mj(this.f20995z, (v5m) obj);
            }
        });
        C5279v c5279v3 = this.f14160p0;
        if (c5279v3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c5279v = c5279v3;
        }
        c5279v.m14577bk().v(this, new g1i() { // from class: video.like.pvf
            public final void onChanged(Object obj) {
                MailBindActivity.m14555nj(this.f21516z, (v5m) obj);
            }
        });
        o6k.m(TECameraResult.Info.TET_DUAL_CAMERA_SWITCH_DONE, this.f14155k0);
    }

    protected final void onDestroy() {
        super.onDestroy();
        ixf ixfVar = this.f14151g0;
        Runnable runnable = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        g3d keyboardSizeWatcher = ixfVar.f18474i.getKeyboardSizeWatcher();
        if (keyboardSizeWatcher != null) {
            keyboardSizeWatcher.a();
        }
        LinkedHashMap linkedHashMap = this.f14159o0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((h9k) entry.getValue()).d((h9k.y) null);
            ((h9k) entry.getValue()).w();
        }
        linkedHashMap.clear();
        ixf ixfVar2 = this.f14151g0;
        if (ixfVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar2 = null;
        }
        EditText editText = ixfVar2.f18468b;
        Runnable runnable2 = this.f14157m0;
        if (runnable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
        } else {
            runnable = runnable2;
        }
        editText.removeCallbacks(runnable);
        qdp.x(this.f14162r0);
    }

    public final boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        if (i == 4) {
            sg.bigo.live.login.b.K();
            if (m14567zj()) {
                Oi(0, 2131887371, 2131893504, 2131893237, new lvf(this));
                return true;
            }
        }
        return super/*com.yy.iheima.CompatBaseActivity*/.onKeyDown(i, keyEvent);
    }

    protected final void onResume() {
        super/*com.yy.iheima.CompatBaseActivity*/.onResume();
        ixf ixfVar = this.f14151g0;
        EMailBindEntrance eMailBindEntrance = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        Toolbar toolbar = ixfVar.f18473h;
        EMailBindEntrance eMailBindEntrance2 = this.f14154j0;
        if (eMailBindEntrance2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
        } else {
            eMailBindEntrance = eMailBindEntrance2;
        }
        toolbar.setTitle(eMailBindEntrance == EMailBindEntrance.REBIND ? 2131892129 : 2131892145);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View.OnTouchListener
    @SuppressLint({"ClickableViewAccessibility"})
    public final boolean onTouch(@Nullable View view, @Nullable MotionEvent motionEvent) {
        if (view != null && view.getId() == 1996554240) {
            ixf ixfVar = this.f14151g0;
            ixf ixfVar2 = null;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            ixfVar.f18479y.setFocusable(true);
            ixf ixfVar3 = this.f14151g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar3 = null;
            }
            ixfVar3.f18479y.setFocusableInTouchMode(true);
            ixf ixfVar4 = this.f14151g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar4;
            }
            ixfVar2.f18479y.requestFocus();
            hideKeyboard(getCurrentFocus());
        }
        return false;
    }
}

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
                public final void m21542x(MaterialDialog materialDialog, DialogAction dialogAction) {
                    MailForgetPasswordFragment.checkFinish$lambda$13(this.f24616z, materialDialog, dialogAction);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkFinish$lambda$13(MailForgetPasswordFragment mailForgetPasswordFragment, MaterialDialog materialDialog, DialogAction dialogAction) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogAction, "which");
        if (dialogAction == DialogAction.NEGATIVE) {
            enf.y().w(35);
            FragmentManager fragmentManager = mailForgetPasswordFragment.getFragmentManager();
            if (fragmentManager != null) {
                fragmentManager.H0();
            }
            sg.bigo.live.login.b.K();
            return;
        }
        enf.y().w(36);
        CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
        if (compatBaseActivity != null) {
            compatBaseActivity.fi();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void checkInputFormatAndHint() {
        lxf lxfVar = this.binding;
        if (lxfVar != null) {
            CharSequence text = lxfVar.f19830v.getText();
            CharSequence charSequence = "";
            if (text == null) {
                text = "";
            } else {
                Intrinsics.checkNotNull(text);
            }
            CharSequence text2 = lxfVar.f19829u.getText();
            if (text2 != null) {
                Intrinsics.checkNotNull(text2);
                charSequence = text2;
            }
            lxfVar.f19827d.setEnabled(text.length() >= 6 && charSequence.length() == 6);
        }
    }

    private final void checkVideoCommunityEntrance(int i) {
        d6n.x(rrp.w(), i, new C5293y());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void doLoginForward() {
        CompatBaseActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return;
        }
        new LoginForwardInterseptor(100, 2, false, activity, (String) null, 1).execute();
    }

    private final void ensureHideKeyboard() {
        InputMethodManager inputMethodManager = (InputMethodManager) gn0.u("input_method");
        FragmentActivity activity = getActivity();
        View currentFocus = activity != null ? activity.getCurrentFocus() : null;
        if (inputMethodManager == null || currentFocus == null) {
            return;
        }
        inputMethodManager.hideSoftInputFromWindow(currentFocus.getWindowToken(), 2);
    }

    private final void initObserve() {
        j0k j0kVar = this.viewModel;
        if (j0kVar != null) {
            PublishData<Boolean> publishDataMo14628Rc = j0kVar.mo14628Rc();
            bxd viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            publishDataMo14628Rc.v(viewLifecycleOwner, new g1i() { // from class: video.like.svf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$8(this.f22892z, ((Boolean) obj).booleanValue());
                }
            });
            PublishData<t19> publishDataMo14630Vg = j0kVar.mo14630Vg();
            bxd viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            publishDataMo14630Vg.v(viewLifecycleOwner2, new g1i() { // from class: video.like.tvf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$9(this.f23341z, (t19) obj);
                }
            });
            PublishData<iwf> publishDataMo14644wa = j0kVar.mo14644wa();
            bxd viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            publishDataMo14644wa.v(viewLifecycleOwner3, new g1i() { // from class: video.like.uvf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$10(this.f23728z, (iwf) obj);
                }
            });
            PublishData<Integer> publishDataMo14646xe = j0kVar.mo14646xe();
            bxd viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            publishDataMo14646xe.v(viewLifecycleOwner4, new g1i() { // from class: video.like.vvf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$11(this.f24240z, ((Integer) obj).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$12$lambda$10(MailForgetPasswordFragment mailForgetPasswordFragment, iwf iwfVar) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        Intrinsics.checkNotNullParameter(iwfVar, "params");
        CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
        if (activity == null || activity.m1()) {
            return;
        }
        activity.S0();
        int i = AccountSwitcher.w;
        AccountSwitcher.c(iwfVar.m17605b(), 100, activity, iwfVar.m17607v()).f(new C5292x(activity, mailForgetPasswordFragment, iwfVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$12$lambda$11(MailForgetPasswordFragment mailForgetPasswordFragment, int i) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        mailForgetPasswordFragment.checkVideoCommunityEntrance(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$12$lambda$8(MailForgetPasswordFragment mailForgetPasswordFragment, boolean z) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        mailForgetPasswordFragment.checkFinish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$12$lambda$9(MailForgetPasswordFragment mailForgetPasswordFragment, t19 t19Var) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        Intrinsics.checkNotNullParameter(t19Var, "params");
        CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
        if (activity == null || activity.m1()) {
            return;
        }
        if (t19Var.m20491y() == 522) {
            pkp.w(c8m.e(2131891370, new Object[]{t19Var.m20492z()}), 1);
        } else {
            mailForgetPasswordFragment.showToast(p6m.z(t19Var.m20491y(), mailForgetPasswordFragment.getActivity()), 1);
            mailForgetPasswordFragment.resetCountDown();
        }
    }

    private final void initView() {
        h9k h9kVar;
        final lxf lxfVar = this.binding;
        if (lxfVar != null) {
            TextView textView = lxfVar.f19828f;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            omr.x(textView);
            lxfVar.f19825b.setOnClickListener(new View.OnClickListener() { // from class: video.like.xvf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$2(this.f25114z, view);
                }
            });
            lxfVar.f19826c.setOnClickListener(new View.OnClickListener() { // from class: video.like.yvf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$3(this.f25535z, view);
                }
            });
            View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: video.like.zvf
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$4(lxfVar, view, z);
                }
            };
            EditText editText = lxfVar.f19829u;
            editText.setOnFocusChangeListener(onFocusChangeListener);
            editText.addTextChangedListener(new C5291w());
            View.OnFocusChangeListener onFocusChangeListener2 = new View.OnFocusChangeListener() { // from class: video.like.awf
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$5(lxfVar, view, z);
                }
            };
            EditText editText2 = lxfVar.f19830v;
            editText2.setOnFocusChangeListener(onFocusChangeListener2);
            editText2.addTextChangedListener(new C5290v());
            lxfVar.f19833y.setOnClickListener(new C5289u(lxfVar, this));
            h9k.z zVar = h9k.b;
            String str = this.emailAddress;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emailAddress");
                str = null;
            }
            PinCodeType pinCodeType = PinCodeType.UNKNOWN;
            zVar.getClass();
            if (h9k.z.x(str, pinCodeType) && (h9kVar = this.pinCodeTimer) != null) {
                h9kVar.e(pinCodeType);
            }
            lxfVar.f19827d.setOnClickListener(new View.OnClickListener() { // from class: video.like.bwf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$6(lxfVar, this, view);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$2(MailForgetPasswordFragment mailForgetPasswordFragment, View view) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        j0k j0kVar = mailForgetPasswordFragment.viewModel;
        if (j0kVar != null) {
            j0kVar.e9(new AbstractC5312w.w());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$3(MailForgetPasswordFragment mailForgetPasswordFragment, View view) {
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        mailForgetPasswordFragment.change();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$4(lxf lxfVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(lxfVar, "$this_apply");
        if (z) {
            lxfVar.f19831w.setBackgroundResource(2131101404);
        } else {
            lxfVar.f19831w.setBackgroundResource(2131100564);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$5(lxf lxfVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(lxfVar, "$this_apply");
        if (z) {
            lxfVar.f19832x.setBackgroundResource(2131101404);
        } else {
            lxfVar.f19832x.setBackgroundResource(2131100564);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$6(lxf lxfVar, MailForgetPasswordFragment mailForgetPasswordFragment, View view) {
        Intrinsics.checkNotNullParameter(lxfVar, "$this_apply");
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        enf.y().w(337);
        CharSequence text = lxfVar.f19829u.getText();
        if (text == null) {
            text = "";
        }
        CharSequence text2 = lxfVar.f19830v.getText();
        CharSequence charSequence = text2 != null ? text2 : "";
        if (TextUtils.isEmpty(text)) {
            mailForgetPasswordFragment.showToast(2131891373, 0);
            return;
        }
        if (TextUtils.isEmpty(charSequence)) {
            mailForgetPasswordFragment.showToast(2131892190, 0);
            return;
        }
        CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
        if (activity != null) {
            activity.mf(2131890675);
        }
        j0k j0kVar = mailForgetPasswordFragment.viewModel;
        if (j0kVar != null) {
            String str = mailForgetPasswordFragment.emailAddress;
            if (str == null) {
                Intrinsics.throwUninitializedPropertyAccessException("emailAddress");
                str = null;
            }
            String string = text.toString();
            String strY = Utils.Y(charSequence.toString());
            Intrinsics.checkNotNullExpressionValue(strY, "md5(...)");
            j0kVar.e9(new AbstractC5312w.z(new t6m(str, string, strY, (short) 0)));
        }
    }

    @NotNull
    public static final MailForgetPasswordFragment newInstance(@Nullable String str) {
        Companion.getClass();
        MailForgetPasswordFragment mailForgetPasswordFragment = new MailForgetPasswordFragment();
        Bundle bundle = new Bundle();
        bundle.putString("extra_email_address", str);
        mailForgetPasswordFragment.setArguments(bundle);
        return mailForgetPasswordFragment;
    }

    private final void resetCountDown() {
        h9k h9kVar = this.pinCodeTimer;
        if (h9kVar != null) {
            h9kVar.w();
        }
        h9k h9kVar2 = this.pinCodeTimer;
        if (h9kVar2 != null) {
            h9kVar2.c(PinCodeType.UNKNOWN);
        }
        resetSendBtn();
    }

    private final void resetSendBtn() {
        lxf lxfVar = this.binding;
        SmsVerifyButton smsVerifyButton = lxfVar != null ? lxfVar.f19833y : null;
        if (smsVerifyButton != null) {
            smsVerifyButton.setEnabled(true);
        }
        lxf lxfVar2 = this.binding;
        SmsVerifyButton smsVerifyButton2 = lxfVar2 != null ? lxfVar2.f19833y : null;
        if (smsVerifyButton2 != null) {
            smsVerifyButton2.setText(getString(2131894264));
        }
        FragmentActivity activity = getActivity();
        lxf lxfVar3 = this.binding;
        sg.bigo.live.login.b.L(lxfVar3 != null ? lxfVar3.f19827d : null, activity);
    }

    public void onCreate(@Nullable Bundle bundle) {
        C5310u c5310u;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        String str = null;
        if (activity != null) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            c5310u = (C5310u) r.y(activity, new C5311v()).z(C5310u.class);
        } else {
            c5310u = null;
        }
        this.viewModel = c5310u;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("extra_email_address") : null;
        if (string == null) {
            string = "";
        }
        this.emailAddress = string;
        if (string.length() == 0) {
            j0k j0kVar = this.viewModel;
            if (j0kVar != null) {
                j0kVar.e9(new AbstractC5312w.w());
                return;
            }
            return;
        }
        String str2 = this.emailAddress;
        if (str2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("emailAddress");
        } else {
            str = str2;
        }
        h9k h9kVar = new h9k(str);
        this.pinCodeTimer = h9kVar;
        h9kVar.d(this);
        enf enfVarY = enf.y();
        enfVarY.o("setting_password_src", "2");
        enfVarY.w(335);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.binding = lxf.inflate(layoutInflater, viewGroup, false);
        initView();
        initObserve();
        lxf lxfVar = this.binding;
        if (lxfVar != null) {
            return lxfVar.m18490w();
        }
        return null;
    }

    public void onDestroy() {
        h9k h9kVar = this.pinCodeTimer;
        if (h9kVar != null) {
            h9kVar.d((h9k.y) null);
        }
        h9k h9kVar2 = this.pinCodeTimer;
        if (h9kVar2 != null) {
            h9kVar2.w();
        }
        super.onDestroy();
        if (this.inputClickFlag) {
            enf.y().w(379);
        }
    }

    public void onFinish() {
        resetSendBtn();
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        if (i != 4) {
            super.onKeyDown(i, keyEvent);
            return false;
        }
        j0k j0kVar = this.viewModel;
        if (j0kVar == null) {
            return true;
        }
        j0kVar.e9(new AbstractC5312w.w());
        return true;
    }

    public final void onOpFailed(@NotNull iwf iwfVar) {
        String str;
        Intrinsics.checkNotNullParameter(iwfVar, "params");
        CompatBaseActivity activity = getActivity();
        if (activity == null || activity.m1()) {
            return;
        }
        activity.S0();
        tjf.x(TAG, "login with pin code failed " + iwfVar.m17605b());
        int iM17605b = iwfVar.m17605b();
        str = "";
        if (iM17605b == 25) {
            try {
                sf3 sf3Var = new sf3();
                String strM17611z = iwfVar.m17611z();
                if (strM17611z != null) {
                    str = strM17611z;
                }
                sf3Var.f(str);
                if (sf3Var.v() != null) {
                    h0.i0(sf3Var, activity);
                } else if (sf3Var.z()) {
                    slf slfVar = new slf();
                    slfVar.d(activity);
                    slfVar.c();
                    slfVar.f(sf3Var.b());
                    slfVar.e(yk3.u());
                    slfVar.i(String.valueOf(sf3Var.e()));
                    slfVar.h(sf3Var.w());
                    slfVar.g(new C5284a(activity));
                    slfVar.z().show(activity);
                } else {
                    hrp.x("USER_COMPLAIN", "doLogin :parseJson success : " + sf3Var);
                    showToast(p6m.z(iwfVar.m17605b(), activity), 1);
                }
            } catch (Exception unused) {
                tjf.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                showToast(p6m.z(iwfVar.m17605b(), activity), 1);
            }
        } else if (iM17605b == 401) {
            showToast(2131892119, 0);
        } else if (iM17605b == 421) {
            NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
            String strM17611z2 = iwfVar.m17611z();
            Map<String, String> mapM17609x = iwfVar.m17609x();
            zVar.getClass();
            NonormalDeviceVerifyChannelActivity.z.z(activity, strM17611z2, mapM17609x);
        } else if (iM17605b == 426) {
            AccountDeletingDialog.z zVar2 = AccountDeletingDialog.Companion;
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            String strM17611z3 = iwfVar.m17611z();
            str = strM17611z3 != null ? strM17611z3 : "";
            C5285b c5285b = new C5285b(iwfVar);
            zVar2.getClass();
            AccountDeletingDialog.z.z(supportFragmentManager, str, "2", c5285b);
        } else if (iM17605b == 463) {
            CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(activity, (CharSequence) null, iwfVar.m17611z(), (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment.onOpFailed.3
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((dzd) obj);
                    return Unit.z;
                }

                public final void invoke(@NotNull dzd dzdVar) {
                    Intrinsics.checkNotNullParameter(dzdVar, "$this$likeeDialogStyle");
                    dzdVar.d();
                }
            }), new Function0<Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment.onOpFailed.4
                public /* bridge */ /* synthetic */ Object invoke() {
                    m24745invoke();
                    return Unit.z;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m24745invoke() {
                }
            }, new Function2<Integer, Pair<? extends ButtonType, ? extends CharSequence>, Boolean>() { // from class: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment.onOpFailed.5
                @NotNull
                public final Boolean invoke(int i, @NotNull Pair<? extends ButtonType, ? extends CharSequence> pair) {
                    Intrinsics.checkNotNullParameter(pair, "<anonymous parameter 1>");
                    return Boolean.TRUE;
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    return invoke(((Number) obj).intValue(), (Pair<? extends ButtonType, ? extends CharSequence>) obj2);
                }
            }, 90);
            FragmentManager supportFragmentManager2 = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager2, "getSupportFragmentManager(...)");
            commonDialogY.show(supportFragmentManager2);
        } else if (iM17605b == 465) {
            LoginCommonErrorDialogKt.z(activity, c8m.d(2131890654));
        } else if (iM17605b != 466) {
            showToast(p6m.z(iwfVar.m17605b(), activity), 1);
        } else {
            LoginCommonErrorDialogKt.z(activity, c8m.d(2131890653));
        }
        if (iwfVar.m17605b() == 13 && Utils.L(activity)) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", "loginWithPinCodeAndResetPasswd");
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
        sg.bigo.live.login.b.A(iwfVar.m17605b(), "3");
    }

    public void onRemainTime(int i) {
        lxf lxfVar = this.binding;
        SmsVerifyButton smsVerifyButton = lxfVar != null ? lxfVar.f19833y : null;
        if (smsVerifyButton != null) {
            smsVerifyButton.setEnabled(false);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(2131891371);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        lxf lxfVar2 = this.binding;
        SmsVerifyButton smsVerifyButton2 = lxfVar2 != null ? lxfVar2.f19833y : null;
        if (smsVerifyButton2 == null) {
            return;
        }
        smsVerifyButton2.setText(str);
    }
}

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
        Editable text = mxfVar.f20177u.getText();
        if (text == null || text.length() <= 0) {
            mxfVar.f20177u.requestFocus();
        } else {
            mxfVar.f20171b.requestFocus();
        }
        InputMethodManager inputMethodManager = (InputMethodManager) gn0.u("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(1, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void goToForgetPwdClick() {
        Editable text;
        mxf mxfVar = this.binding;
        String strValueOf = String.valueOf((mxfVar == null || (text = mxfVar.f20177u.getText()) == null) ? null : StringsKt.u0(text));
        if (checkMailBeforeNextStop(strValueOf)) {
            sg.bigo.live.pref.z.x().g.a(strValueOf);
            j0k j0kVar = this.viewModel;
            if (j0kVar != null) {
                j0kVar.e9(new AbstractC5312w.a(new r29(strValueOf, 0, false, 6, null)));
            }
        }
    }

    private final void goToVerifyPage(r29 r29Var) {
        Intent intent = new Intent((Context) getActivity(), (Class<?>) MailPinCodeVerifyActivity.class);
        intent.putExtra("entrance", (r29Var.m19958x() ? EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE : EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE).getEntrance());
        intent.putExtra("mail", r29Var.m19960z());
        intent.putExtra(ChatHistoryFragment.SOURCE_FROM, 0);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.startActivity(intent);
        }
    }

    @SuppressLint({"SetTextI18n"})
    private final void initEtEMail() {
        final mxf mxfVar = this.binding;
        if (mxfVar != null) {
            Function0<Boolean> function0 = new Function0<Boolean>() { // from class: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$initEtEMail$1$1
                {
                    super(0);
                }

                @NotNull
                /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
                public final Boolean m24746invoke() {
                    return Boolean.valueOf(mxfVar.f20177u.isFocused());
                }
            };
            EmailSuffixView emailSuffixView = mxfVar.f20176h;
            emailSuffixView.setEditTextFocused(function0);
            ArrayList arrayListQ0 = kotlin.collections.v.q0(CloudSettingsConsumer.a());
            Intrinsics.checkNotNull(arrayListQ0, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.String> }");
            EmailSuffixView.y yVar = new EmailSuffixView.y(arrayListQ0);
            yVar.Z(new Function1<String, Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$initEtEMail$1$2$1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return Unit.z;
                }

                public final void invoke(@NotNull String str) {
                    String string;
                    Intrinsics.checkNotNullParameter(str, "suffix");
                    Editable text = mxfVar.f20177u.getText();
                    if (text == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    int iJ = StringsKt.J(string, "@", 0, false, 6);
                    if (iJ == -1) {
                        mxfVar.f20177u.append(str);
                        Selection.setSelection(mxfVar.f20177u.getText(), string.length());
                        return;
                    }
                    mxfVar.f20177u.setText(((Object) string.subSequence(0, iJ)) + str);
                    Selection.setSelection(mxfVar.f20177u.getText(), iJ);
                }
            });
            emailSuffixView.getRecyclerView().setAdapter(yVar);
            Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
            emailSuffixView.v(getContext(), getActivity(), false);
            C5305x c5305x = new C5305x(mxfVar);
            EditText editText = mxfVar.f20177u;
            editText.addTextChangedListener(c5305x);
            editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rwf
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MailPasswordLoginFragment.initEtEMail$lambda$18$lambda$17(mxfVar, view, z);
                }
            });
            fillMailAddress();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initEtEMail$lambda$18$lambda$17(mxf mxfVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        mxfVar.f20176h.u(z);
        View view2 = mxfVar.f20179w;
        if (z) {
            view2.setBackgroundResource(2131101404);
        } else {
            view2.setBackgroundResource(2131100564);
        }
    }

    private final void initObserve() {
        j0k j0kVar = this.viewModel;
        if (j0kVar != null) {
            sg.bigo.arch.mvvm.w wVarMo14643kj = j0kVar.mo14643kj();
            bxd viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            wVarMo14643kj.v(viewLifecycleOwner, new g1i() { // from class: video.like.twf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$9(this.f23348z, (h0k) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo14627K6 = j0kVar.mo14627K6();
            bxd viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            wVarMo14627K6.v(viewLifecycleOwner2, new g1i() { // from class: video.like.uwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$10(this.f23745z, ((Integer) obj).intValue());
                }
            });
            sg.bigo.arch.mvvm.w wVarMo14648z2 = j0kVar.mo14648z2();
            bxd viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            wVarMo14648z2.v(viewLifecycleOwner3, new g1i() { // from class: video.like.vwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$11(this.f24256z, (r29) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo14647xj = j0kVar.mo14647xj();
            bxd viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            wVarMo14647xj.v(viewLifecycleOwner4, new g1i() { // from class: video.like.wwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$12(this.f24624z, (r29) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo14629Sc = j0kVar.mo14629Sc();
            bxd viewLifecycleOwner5 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
            wVarMo14629Sc.v(viewLifecycleOwner5, new g1i() { // from class: video.like.xwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$13(this.f25133z, (d9n) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo14645x1 = j0kVar.mo14645x1();
            bxd viewLifecycleOwner6 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
            wVarMo14645x1.v(viewLifecycleOwner6, new g1i() { // from class: video.like.ywf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$14(this.f25545z, ((Integer) obj).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$15$lambda$10(MailPasswordLoginFragment mailPasswordLoginFragment, int i) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        mailPasswordLoginFragment.checkVideoCommunityEntrance(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$15$lambda$11(MailPasswordLoginFragment mailPasswordLoginFragment, r29 r29Var) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(r29Var, "it");
        mailPasswordLoginFragment.showUnregisterDialog(r29Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$15$lambda$12(MailPasswordLoginFragment mailPasswordLoginFragment, r29 r29Var) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(r29Var, "params");
        mailPasswordLoginFragment.goToVerifyPage(r29Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$15$lambda$13(MailPasswordLoginFragment mailPasswordLoginFragment, d9n d9nVar) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(d9nVar, "it");
        if (!d9nVar.m16078z() || d9nVar.m16077y() == null) {
            CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
            if (activity != null) {
                activity.S0();
                return;
            }
            return;
        }
        CompatBaseActivity activity2 = mailPasswordLoginFragment.getActivity();
        if (activity2 != null) {
            activity2.mf(d9nVar.m16077y().intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$15$lambda$14(MailPasswordLoginFragment mailPasswordLoginFragment, int i) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
        if (activity != null) {
            activity.Ui(0, p6m.z(i, mailPasswordLoginFragment.getActivity()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initObserve$lambda$15$lambda$9(MailPasswordLoginFragment mailPasswordLoginFragment, h0k h0kVar) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(h0kVar, "params");
        CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
        if (activity == null || activity.m1()) {
            return;
        }
        int i = AccountSwitcher.w;
        AccountSwitcher.c(h0kVar.m17053u(), 100, activity, h0kVar.m17055w()).f(new C5304w(activity, mailPasswordLoginFragment, h0kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$2(mxf mxfVar, View view) {
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        mxfVar.f20177u.setText("");
        mxfVar.f20177u.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$3(mxf mxfVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        if (z) {
            mxfVar.f20178v.setBackgroundResource(2131101404);
        } else {
            mxfVar.f20178v.setBackgroundResource(2131100564);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$5(MailPasswordLoginFragment mailPasswordLoginFragment, mxf mxfVar, View view) {
        j0k j0kVar;
        Editable text;
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        enf.y().w(375);
        mxf mxfVar2 = mailPasswordLoginFragment.binding;
        String strValueOf = String.valueOf((mxfVar2 == null || (text = mxfVar2.f20177u.getText()) == null) ? null : StringsKt.u0(text));
        mxf mxfVar3 = mailPasswordLoginFragment.binding;
        if (!TextUtils.isEmpty(mxfVar3 != null ? mxfVar3.f20171b.getText() : null) && mailPasswordLoginFragment.isEmailValid()) {
            mailPasswordLoginFragment.emailAddress = strValueOf;
            sg.bigo.live.pref.z.x().g.a(mailPasswordLoginFragment.emailAddress);
            sg.bigo.live.pref.z.x().v.a(mailPasswordLoginFragment.countryCode);
            CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
            if (activity != null) {
                activity.mf(2131890675);
            }
            Object text2 = mxfVar.f20171b.getText();
            if (text2 == null) {
                text2 = "";
            }
            String str = mailPasswordLoginFragment.emailAddress;
            if (str == null || (j0kVar = mailPasswordLoginFragment.viewModel) == null) {
                return;
            }
            String strY = Utils.Y(text2.toString());
            Intrinsics.checkNotNullExpressionValue(strY, "md5(...)");
            j0kVar.e9(new AbstractC5312w.b(new i0k(str, strY, (short) 0)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$6(MailPasswordLoginFragment mailPasswordLoginFragment, View view) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        enf.y().w(378);
        mailPasswordLoginFragment.goToForgetPwdClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$7(MailPasswordLoginFragment mailPasswordLoginFragment, View view) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        mailPasswordLoginFragment.pageBack();
        j0k j0kVar = mailPasswordLoginFragment.viewModel;
        if (j0kVar != null) {
            j0kVar.e9(new AbstractC5312w.v());
        }
    }

    private final boolean isEmailValid() {
        EditText editText;
        Editable text;
        mxf mxfVar = this.binding;
        String strValueOf = String.valueOf((mxfVar == null || (editText = mxfVar.f20177u) == null || (text = editText.getText()) == null) ? null : StringsKt.u0(text));
        if (TextUtils.isEmpty(strValueOf)) {
            pkp.w(c8m.d(2131887367), 0);
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        if (patternCompile.matcher(strValueOf).find()) {
            return true;
        }
        pkp.w(c8m.e(2131887368, new Object[]{strValueOf}), 0);
        return false;
    }

    @NotNull
    public static final MailPasswordLoginFragment newInstance(@Nullable String str, @Nullable String str2) {
        Companion.getClass();
        MailPasswordLoginFragment mailPasswordLoginFragment = new MailPasswordLoginFragment();
        Bundle bundle = new Bundle();
        bundle.putString("extra_email_address", str);
        bundle.putString("extra_country_code", str2);
        mailPasswordLoginFragment.setArguments(bundle);
        return mailPasswordLoginFragment;
    }

    private final void pageBack() {
        enf.y().w(377);
    }

    private final void showAccountDeletingDialog(h0k h0kVar) {
        FragmentActivity activity = getActivity();
        FragmentManager supportFragmentManager = activity != null ? activity.getSupportFragmentManager() : null;
        String strM17058z = h0kVar.m17058z();
        if (supportFragmentManager == null || strM17058z == null) {
            return;
        }
        AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
        C5298c c5298c = new C5298c(h0kVar);
        zVar.getClass();
        AccountDeletingDialog.z.z(supportFragmentManager, strM17058z, "1", c5298c);
    }

    private final void showIncorrectPasswordAlert() {
        CompatBaseActivity activity = getActivity();
        if (activity != null) {
            activity.fg(2131892920, c8m.d(2131892919), 2131893235, 2131893062, new MaterialDialog.a() { // from class: video.like.lwf
                /* renamed from: x */
                public final void m18476x(MaterialDialog materialDialog, DialogAction dialogAction) {
                    MailPasswordLoginFragment.showIncorrectPasswordAlert$lambda$24(this.f19811z, materialDialog, dialogAction);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showIncorrectPasswordAlert$lambda$24(MailPasswordLoginFragment mailPasswordLoginFragment, MaterialDialog materialDialog, DialogAction dialogAction) {
        TextView textView;
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogAction, "which");
        if (dialogAction == DialogAction.POSITIVE) {
            mxf mxfVar = mailPasswordLoginFragment.binding;
            if (mxfVar != null && (textView = mxfVar.f20174f) != null) {
                textView.performClick();
            }
            enf.y().w(30);
        } else {
            enf.y().w(29);
        }
        CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
        if (activity != null) {
            activity.fi();
        }
    }

    private final void showUnregisterDialog(final r29 r29Var) {
        MaterialDialog.y yVar;
        Context context = getContext();
        if (context != null) {
            yVar = new MaterialDialog.y(context);
            yVar.a(c8m.e(2131887365, new Object[]{r29Var.m19960z()}));
            yVar.H(2131892268);
            yVar.A(2131892443);
            yVar.v(false);
            yVar.z(false);
            yVar.D(new MaterialDialog.a() { // from class: video.like.swf
                /* renamed from: x */
                public final void m20469x(MaterialDialog materialDialog, DialogAction dialogAction) {
                    MailPasswordLoginFragment.showUnregisterDialog$lambda$28$lambda$27(this.f22906z, r29Var, materialDialog, dialogAction);
                }
            });
        } else {
            yVar = null;
        }
        if (yVar != null) {
            yVar.K();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showUnregisterDialog$lambda$28$lambda$27(MailPasswordLoginFragment mailPasswordLoginFragment, r29 r29Var, MaterialDialog materialDialog, DialogAction dialogAction) {
        Intrinsics.checkNotNullParameter(mailPasswordLoginFragment, "this$0");
        Intrinsics.checkNotNullParameter(r29Var, "$params");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogAction, "which");
        if (dialogAction != DialogAction.POSITIVE) {
            if (dialogAction == DialogAction.NEGATIVE) {
                materialDialog.dismiss();
            }
        } else {
            materialDialog.dismiss();
            j0k j0kVar = mailPasswordLoginFragment.viewModel;
            if (j0kVar != null) {
                j0kVar.e9(new AbstractC5312w.x(r29Var));
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView() {
        final mxf mxfVar = this.binding;
        if (mxfVar != null) {
            TextView textView = mxfVar.f20175g;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            omr.x(textView);
            initEtEMail();
            mxfVar.f20172c.setOnClickListener(new View.OnClickListener() { // from class: video.like.zwf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$2(mxfVar, view);
                }
            });
            View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: video.like.mwf
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$3(mxfVar, view, z);
                }
            };
            EditText editText = mxfVar.f20171b;
            editText.setOnFocusChangeListener(onFocusChangeListener);
            editText.addTextChangedListener(new C5303v());
            enf.y().w(373);
            mxfVar.f20181y.setOnClickListener(new View.OnClickListener() { // from class: video.like.nwf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$5(this.f20548z, mxfVar, view);
                }
            });
            mxfVar.f20174f.setOnClickListener(new View.OnClickListener() { // from class: video.like.owf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$6(this.f21008z, view);
                }
            });
            mxfVar.f20173d.setOnClickListener(new View.OnClickListener() { // from class: video.like.pwf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$7(this.f21528z, view);
                }
            });
            mxfVar.f20180x.setOnClickListener(new C5302u());
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        C5310u c5310u;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.emailAddress = arguments.getString("extra_email_address");
            this.countryCode = arguments.getString("extra_country_code");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            c5310u = (C5310u) r.y(activity, new C5311v()).z(C5310u.class);
        } else {
            c5310u = null;
        }
        this.viewModel = c5310u;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.binding = mxf.inflate(layoutInflater, viewGroup, false);
        initView();
        initObserve();
        mxf mxfVar = this.binding;
        if (mxfVar != null) {
            return mxfVar.m18735w();
        }
        return null;
    }

    public void onDestroy() {
        EmailSuffixView emailSuffixView;
        g3d keyboardSizeWatcher;
        super.onDestroy();
        if (this.inputClickFlag) {
            enf.y().w(374);
        }
        mxf mxfVar = this.binding;
        if (mxfVar == null || (emailSuffixView = mxfVar.f20176h) == null || (keyboardSizeWatcher = emailSuffixView.getKeyboardSizeWatcher()) == null) {
            return;
        }
        keyboardSizeWatcher.a();
    }

    public boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        if (i == 4 && keyEvent != null && keyEvent.getRepeatCount() == 0) {
            pageBack();
            return false;
        }
        super.onKeyDown(i, keyEvent);
        return false;
    }

    public final void onOpFailed(@NotNull h0k h0kVar) {
        String str;
        RelativeLayout relativeLayoutM18735w;
        Intrinsics.checkNotNullParameter(h0kVar, "params");
        CompatBaseActivity activity = getActivity();
        if (activity == null || activity.m1()) {
            return;
        }
        CompatBaseActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
        CompatBaseActivity compatBaseActivity = activity2;
        sg.bigo.live.login.b.A(h0kVar.m17053u(), "1");
        compatBaseActivity.S0();
        if (h0kVar.m17053u() == 33) {
            compatBaseActivity.Ui(0, p6m.z(h0kVar.m17053u(), compatBaseActivity), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
        } else if (h0kVar.m17053u() == 23 || h0kVar.m17053u() == 401) {
            Map<Object, Object> mapM17057y = h0kVar.m17057y();
            if (!TypeIntrinsics.isMutableMap(mapM17057y)) {
                mapM17057y = null;
            }
            if (mapM17057y != null && (str = (String) mapM17057y.get("pwd_ck_limit")) != null) {
                intOrNull = StringsKt.toIntOrNull(str);
            }
            if (intOrNull == null || intOrNull.intValue() < 0) {
                int iIntValue = ((Integer) mgn.z("PREF_LOGIN", "KEY_MAIL_LOGIN_FAIL_TIPS_COUNT", 0, 0)).intValue();
                if (iIntValue >= 3) {
                    enf.y().w(28);
                    showIncorrectPasswordAlert();
                } else {
                    mgn.w("PREF_LOGIN", "KEY_MAIL_LOGIN_FAIL_TIPS_COUNT", Integer.valueOf(iIntValue + 1), 0);
                    pkp.z(2131894240, 0);
                }
            } else if (intOrNull.intValue() > 0) {
                Toast toastY = o04.y();
                if (toastY != null) {
                    toastY.cancel();
                }
                o04.a(0, 0, 0, TECameraResult.Info.TET_CAMERA_SUPPORT_HDR, c8m.c().getQuantityString(2131755059, intOrNull.intValue(), intOrNull));
                enf.y().w(478);
            } else {
                Toast toastY2 = o04.y();
                if (toastY2 != null) {
                    toastY2.cancel();
                }
                o04.a(0, 0, 0, TECameraResult.Info.TET_CAMERA_SUPPORT_HDR, c8m.d(2131892303));
            }
        } else if (h0kVar.m17053u() == 25) {
            try {
                String strM17058z = h0kVar.m17058z();
                if (strM17058z != null && strM17058z.length() != 0) {
                    String strM17058z2 = h0kVar.m17058z();
                    sf3 sf3Var = new sf3();
                    sf3Var.f(strM17058z2);
                    hrp.x("USER_COMPLAIN", "MOBILE_SDK_VERSION_CODE : 4631");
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
                        slfVar.g(new C5296a(compatBaseActivity));
                        slfVar.z().show(compatBaseActivity);
                    } else {
                        tjf.x("USER_COMPLAIN", "parseJson success : " + sf3Var);
                        if (!TextUtils.isEmpty(sf3Var.u())) {
                            strM17058z2 = sf3Var.u();
                        }
                        hrp.x("USER_COMPLAIN", "no complain :desc == empty -> " + TextUtils.isEmpty(strM17058z2));
                        compatBaseActivity.dj(0, strM17058z2, (s73) null, (DialogInterface.OnDismissListener) null);
                    }
                }
                compatBaseActivity.dj(0, c8m.d(2131891716), (s73) null, (DialogInterface.OnDismissListener) null);
                return;
            } catch (Exception unused) {
                tjf.x("USER_COMPLAIN", "no complain :parse fail");
                compatBaseActivity.dj(0, c8m.d(2131891716), (s73) null, (DialogInterface.OnDismissListener) null);
            }
        } else if (h0kVar.m17053u() == 426) {
            showAccountDeletingDialog(h0kVar);
        } else if (h0kVar.m17053u() == 454) {
            LoginByPwdOverRiskLimitDialog loginByPwdOverRiskLimitDialog = new LoginByPwdOverRiskLimitDialog();
            loginByPwdOverRiskLimitDialog.setCallBack(new C5297b(loginByPwdOverRiskLimitDialog));
            mxf mxfVar = this.binding;
            Context context = (mxfVar == null || (relativeLayoutM18735w = mxfVar.m18735w()) == null) ? null : relativeLayoutM18735w.getContext();
            intOrNull = context instanceof CompatBaseActivity ? (CompatBaseActivity) context : null;
            if (intOrNull != null) {
                loginByPwdOverRiskLimitDialog.show(intOrNull);
            }
            enf.y().w(479);
        } else if (h0kVar.m17053u() == 421) {
            NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
            String strM17058z3 = h0kVar.m17058z();
            CompatBaseActivity compatBaseActivityM17057y = h0kVar.m17057y();
            intOrNull = TypeIntrinsics.isMutableMap(compatBaseActivityM17057y) ? compatBaseActivityM17057y : null;
            zVar.getClass();
            NonormalDeviceVerifyChannelActivity.z.z(compatBaseActivity, strM17058z3, intOrNull);
        } else if (h0kVar.m17053u() == 463) {
            CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(compatBaseActivity, (CharSequence) null, h0kVar.m17058z(), (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment.onOpFailed.3
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((dzd) obj);
                    return Unit.z;
                }

                public final void invoke(@NotNull dzd dzdVar) {
                    Intrinsics.checkNotNullParameter(dzdVar, "$this$likeeDialogStyle");
                    dzdVar.d();
                }
            }), new Function0<Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment.onOpFailed.4
                public /* bridge */ /* synthetic */ Object invoke() {
                    m24747invoke();
                    return Unit.z;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m24747invoke() {
                }
            }, new Function2<Integer, Pair<? extends ButtonType, ? extends CharSequence>, Boolean>() { // from class: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment.onOpFailed.5
                @NotNull
                public final Boolean invoke(int i, @NotNull Pair<? extends ButtonType, ? extends CharSequence> pair) {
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
        } else if (h0kVar.m17053u() == 465) {
            LoginCommonErrorDialogKt.z(compatBaseActivity, c8m.d(2131890654));
        } else if (h0kVar.m17053u() == 466) {
            LoginCommonErrorDialogKt.z(compatBaseActivity, c8m.d(2131890653));
        } else {
            compatBaseActivity.Ui(0, p6m.z(h0kVar.m17053u(), compatBaseActivity), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
        }
        if (h0kVar.m17053u() == 13 && Utils.L(compatBaseActivity)) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", sStrMailLoginWithPassword);
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
    }

    public void onStop() {
        super.onStop();
        mgn.w("PREF_LOGIN", "KEY_MAIL_LOGIN_FAIL_TIPS_COUNT", 0, 0);
    }
}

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

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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
        if (eMailVerifyCodeEntrance2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance2 = null;
        }
        boolean z = this.f14264t0;
        Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance2, "eEntrance");
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance2 != null ? Integer.valueOf(eMailVerifyCodeEntrance2.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.o("code_fillin_type", z ? "2" : "1");
        enfVarY.w(371);
        if (i == 1) {
            LikeBaseReporter.getInstance(9, uxd.class).with("source", (byte) 1).report();
        } else if (i == 2) {
            LikeBaseReporter.getInstance(9, uxd.class).with("source", (byte) 2).report();
        } else {
            if (i != 4) {
                return;
            }
            LikeBaseReporter.getInstance(9, uxd.class).with("source", (byte) 4).report();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Lj */
    public final void m14693Lj() {
        kxf kxfVar = this.f14251g0;
        kxf kxfVar2 = null;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        if (kxfVar.f19329b.getVisibility() == 0) {
            kxf kxfVar3 = this.f14251g0;
            if (kxfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar3 = null;
            }
            kxfVar3.f19329b.setEnabled(true);
            kxf kxfVar4 = this.f14251g0;
            if (kxfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                kxfVar2 = kxfVar4;
            }
            kxfVar2.f19329b.setText(2131894264);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: mj */
    public static boolean m14694mj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i, KeyEvent keyEvent) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (66 != i || keyEvent.getAction() != 0) {
            return false;
        }
        mailPinCodeVerifyActivity.getClass();
        if (editText.getText().length() == 6) {
            mailPinCodeVerifyActivity.m14692Kj();
        } else {
            pkp.w(mailPinCodeVerifyActivity.getString(2131891374), 0);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: nj */
    public static boolean m14695nj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
        if (i != 6) {
            return false;
        }
        mailPinCodeVerifyActivity.getClass();
        if (editText.getText().length() == 6) {
            mailPinCodeVerifyActivity.m14692Kj();
        } else {
            pkp.w(mailPinCodeVerifyActivity.getString(2131891374), 0);
        }
        return true;
    }

    /* renamed from: oj */
    public static void m14696oj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        wcp wcpVar = mailPinCodeVerifyActivity.f14259o0;
        if (wcpVar != null) {
            wcpVar.m21401c();
        }
    }

    /* renamed from: pj */
    public static void m14697pj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        mailPinCodeVerifyActivity.m14691Jj();
    }

    /* renamed from: qj */
    public static void m14698qj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        mailPinCodeVerifyActivity.m14691Jj();
    }

    /* renamed from: rj */
    public static void m14699rj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogAction, "which");
        if (dialogAction != DialogAction.NEGATIVE) {
            mailPinCodeVerifyActivity.fi();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f14252h0;
            if (eMailVerifyCodeEntrance == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                eMailVerifyCodeEntrance = null;
            }
            enf enfVarY = enf.y();
            enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
            Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
            enfVarY.w(384);
            return;
        }
        mailPinCodeVerifyActivity.finish();
        b.K();
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f14252h0;
        if (eMailVerifyCodeEntrance2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance2 = null;
        }
        enf enfVarY2 = enf.y();
        enfVarY2.o("verify_page_source", eMailVerifyCodeEntrance2 != null ? Integer.valueOf(eMailVerifyCodeEntrance2.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY2, "setParam(...)");
        enfVarY2.w(383);
    }

    /* renamed from: xj */
    public static final String m14705xj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        kxf kxfVar = mailPinCodeVerifyActivity.f14251g0;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        Object text = kxfVar.f19337y.getText();
        if (text == null) {
            text = "";
        }
        return text.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zj */
    public static final void m14707zj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        byte value;
        if (TextUtils.isEmpty(mailPinCodeVerifyActivity.f14256l0)) {
            String string = mailPinCodeVerifyActivity.getString(2131887368, mailPinCodeVerifyActivity.f14256l0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pkp.w(string, 1);
            return;
        }
        h9k h9kVar = mailPinCodeVerifyActivity.f14253i0;
        if (h9kVar == null) {
            return;
        }
        if (h9kVar.e(PinCodeType.UNKNOWN)) {
            pkp.w(mailPinCodeVerifyActivity.getString(2131887373, mailPinCodeVerifyActivity.f14256l0), 1);
            return;
        }
        Enum r0 = mailPinCodeVerifyActivity.f14252h0;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            r0 = null;
        }
        switch (C5323y.f14272z[r0.ordinal()]) {
            case 1:
                value = EmailBusinessType.TYPE_REGISTER.getValue();
                break;
            case 2:
            case 3:
                value = EmailBusinessType.TYPE_LOGIN.getValue();
                break;
            case 4:
                value = EmailBusinessType.TYPE_REBIND_MAIL.getValue();
                break;
            case 5:
                value = EmailBusinessType.TYPE_VERIFY_MAIL.getValue();
                break;
            case 6:
                value = EmailBusinessType.TYPE_UPDATE_PASSWORD.getValue();
                break;
            default:
                value = EmailBusinessType.TYPE_DEFAULT.getValue();
                break;
        }
        try {
            ktd.x(mailPinCodeVerifyActivity.f14256l0, value, new C5328x(mailPinCodeVerifyActivity));
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean dispatchTouchEvent(@NotNull MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "ev");
        if (motionEvent.getAction() != 0) {
            if (getWindow().superDispatchTouchEvent(motionEvent)) {
                return true;
            }
            return onTouchEvent(motionEvent);
        }
        View currentFocus = getCurrentFocus();
        boolean zDispatchTouchEvent = super/*com.yy.iheima.CompatBaseActivity*/.dispatchTouchEvent(motionEvent);
        vmf vmfVar = this.f14258n0;
        if (vmfVar != null) {
            kxf kxfVar = this.f14251g0;
            if (kxfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar = null;
            }
            View view = kxfVar.f19332f;
            Intrinsics.checkNotNullExpressionValue(view, "vNewUiCodeTouchHotArea");
            vmfVar.b(view, motionEvent, currentFocus);
        }
        return zDispatchTouchEvent;
    }

    public final void finish() {
        wcp wcpVar = this.f14259o0;
        if (wcpVar != null) {
            wcpVar.m21404w();
        }
        super/*com.yy.iheima.CompatBaseActivity*/.finish();
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super/*com.yy.iheima.CompatBaseActivity*/.onActivityResult(i, i2, intent);
        wcp wcpVar = this.f14259o0;
        if (wcpVar != null) {
            wcpVar.m21402u(i, i2, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        if (view != null && view.getId() == 1996554259) {
            if (qkn.x()) {
                qkn.a(this, new DialogInterface.OnClickListener() { // from class: video.like.dxf
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MailPinCodeVerifyActivity.m14698qj(this.f16160z);
                    }
                });
            } else {
                m14691Jj();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void onCreate(@Nullable Bundle bundle) {
        boolean z;
        h9k h9kVar;
        super.onCreate(bundle);
        kxf kxfVarInflate = kxf.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(kxfVarInflate, "inflate(...)");
        this.f14251g0 = kxfVarInflate;
        if (kxfVarInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVarInflate = null;
        }
        setContentView(kxfVarInflate.m18173w());
        if (getIntent() != null) {
            this.f14255k0 = getIntent().getIntExtra(ChatHistoryFragment.SOURCE_FROM, 0);
            Intent intent = getIntent();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.UNKNOWN;
            int intExtra = intent.getIntExtra("entrance", eMailVerifyCodeEntrance.getEntrance());
            EMailVerifyCodeEntrance.Companion.getClass();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = (EMailVerifyCodeEntrance) EMailVerifyCodeEntrance.access$getValueMap$cp().get(Integer.valueOf(intExtra));
            if (eMailVerifyCodeEntrance2 != null) {
                eMailVerifyCodeEntrance = eMailVerifyCodeEntrance2;
            }
            this.f14252h0 = eMailVerifyCodeEntrance;
            this.f14256l0 = getIntent().getStringExtra("mail");
            this.f14257m0 = getIntent().getStringExtra("country_code");
            this.f14254j0 = System.currentTimeMillis();
            SystemClock.elapsedRealtime();
            if (TextUtils.isEmpty(this.f14256l0)) {
                finish();
            }
        }
        kxf kxfVar = this.f14251g0;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        kxfVar.f19333u.setText(c8m.d(2131887389));
        kxf kxfVar2 = this.f14251g0;
        if (kxfVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar2 = null;
        }
        TextView textView = kxfVar2.f19333u;
        Intrinsics.checkNotNullExpressionValue(textView, "tvNewUiPinCodeSmsSentHint");
        omr.z(textView);
        kxf kxfVar3 = this.f14251g0;
        if (kxfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar3 = null;
        }
        kxfVar3.f19333u.setTextSize(24.0f);
        kxf kxfVar4 = this.f14251g0;
        if (kxfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar4 = null;
        }
        kxfVar4.f19333u.setLineSpacing(0.0f, 1.05f);
        kxf kxfVar5 = this.f14251g0;
        if (kxfVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar5 = null;
        }
        kxfVar5.f19330c.setText(c8m.e(2131887388, new Object[]{this.f14256l0}));
        kxf kxfVar6 = this.f14251g0;
        if (kxfVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar6 = null;
        }
        kxfVar6.f19330c.setLineSpacing(0.0f, 1.2f);
        kxf kxfVar7 = this.f14251g0;
        if (kxfVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar7 = null;
        }
        kxfVar7.f19330c.setVisibility(0);
        kxf kxfVar8 = this.f14251g0;
        if (kxfVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar8 = null;
        }
        kxfVar8.f19334v.setOnClickListener(new C5326v(this));
        kxf kxfVar9 = this.f14251g0;
        if (kxfVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar9 = null;
        }
        kxfVar9.f19337y.setOnPasteCallback(new Function0<Unit>() { // from class: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$initViews$2
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m24749invoke();
                return Unit.z;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m24749invoke() {
                this.this$0.f14264t0 = true;
            }
        });
        kxf kxfVar10 = this.f14251g0;
        if (kxfVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar10 = null;
        }
        kxfVar10.f19336x.setOnClickListener(this);
        kxf kxfVar11 = this.f14251g0;
        if (kxfVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar11 = null;
        }
        kxfVar11.f19329b.setOnClickListener(new C5325u(this));
        kxf kxfVar12 = this.f14251g0;
        if (kxfVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar12 = null;
        }
        final AppCompatEditText appCompatEditText = kxfVar12.f19337y;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "etNewUiPinCode");
        appCompatEditText.setOnClickListener(this);
        appCompatEditText.addTextChangedListener(new C5327w(this));
        InputFilter[] filters = appCompatEditText.getFilters();
        InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
        System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
        inputFilterArr[filters.length] = new InputFilter.LengthFilter(6);
        appCompatEditText.setFilters(inputFilterArr);
        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: video.like.bxf
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                return MailPinCodeVerifyActivity.m14695nj(this.f15335z, appCompatEditText, i);
            }
        });
        appCompatEditText.setOnKeyListener(new View.OnKeyListener() { // from class: video.like.cxf
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return MailPinCodeVerifyActivity.m14694mj(this.f15718z, appCompatEditText, i, keyEvent);
            }
        });
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        kxf kxfVar13 = this.f14251g0;
        if (kxfVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar13 = null;
        }
        AppCompatEditText appCompatEditText2 = kxfVar13.f19337y;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText2, "etNewUiPinCode");
        this.f14258n0 = new vmf(this, window, appCompatEditText2);
        kxf kxfVar14 = this.f14251g0;
        if (kxfVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar14 = null;
        }
        ThirdLoginViewContainer thirdLoginViewContainer = kxfVar14.f19335w;
        Intrinsics.checkNotNullExpressionValue(thirdLoginViewContainer, "rlLoginThirdParty");
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance3 = this.f14252h0;
        if (eMailVerifyCodeEntrance3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance3 = null;
        }
        this.f14259o0 = new wcp(this, thirdLoginViewContainer, eMailVerifyCodeEntrance3);
        C5321w c5321w = new C5321w();
        this.f14260p0 = new nxl(c5321w);
        this.f14261q0 = new s4q(c5321w);
        this.f14262r0 = new MailLoginHelper(c5321w);
        vmf vmfVar = this.f14258n0;
        if (vmfVar != null) {
            vmfVar.w();
        }
        vmf vmfVar2 = this.f14258n0;
        if (vmfVar2 != null) {
            vmfVar2.u();
        }
        wcp wcpVar = this.f14259o0;
        if (wcpVar != null) {
            wcpVar.m21403v(bundle);
        }
        h9k h9kVar2 = new h9k(this.f14256l0);
        this.f14253i0 = h9kVar2;
        h9kVar2.d(this.f14268x0);
        if (bundle == null) {
            z = false;
        } else {
            z = bundle.getBoolean("key_state_third_login_dialog_show", false);
            if (z) {
                qdp.v(new Runnable() { // from class: video.like.exf
                    @Override // java.lang.Runnable
                    public final void run() {
                        MailPinCodeVerifyActivity.m14696oj(this.f16590z);
                    }
                }, 200L);
            }
            int i = bundle.getInt("key_state_op_type");
            EMailVerifyCodeEntrance.Companion.getClass();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance4 = (EMailVerifyCodeEntrance) EMailVerifyCodeEntrance.access$getValueMap$cp().get(Integer.valueOf(i));
            if (eMailVerifyCodeEntrance4 == null) {
                eMailVerifyCodeEntrance4 = EMailVerifyCodeEntrance.UNKNOWN;
            }
            this.f14252h0 = eMailVerifyCodeEntrance4;
            kxf kxfVar15 = this.f14251g0;
            if (kxfVar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar15 = null;
            }
            if (kxfVar15.f19329b.isEnabled()) {
                kxf kxfVar16 = this.f14251g0;
                if (kxfVar16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    kxfVar16 = null;
                }
                kxfVar16.f19329b.setText(2131894264);
            }
        }
        if (!z && (h9kVar = this.f14253i0) != null) {
            h9kVar.e(PinCodeType.UNKNOWN);
            pkp.w(getString(2131891370, this.f14256l0), 1);
        }
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance5 = this.f14252h0;
        if (eMailVerifyCodeEntrance5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance5 = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance5 != null ? Integer.valueOf(eMailVerifyCodeEntrance5.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(368);
        this.f14267w0.start();
    }

    protected final void onDestroy() {
        super.onDestroy();
        wcp wcpVar = this.f14259o0;
        if (wcpVar != null) {
            wcpVar.m21399a();
        }
        vmf vmfVar = this.f14258n0;
        if (vmfVar != null) {
            vmfVar.x();
        }
        h9k h9kVar = this.f14253i0;
        if (h9kVar != null) {
            h9kVar.d((h9k.y) null);
        }
        h9k h9kVar2 = this.f14253i0;
        if (h9kVar2 != null) {
            h9kVar2.w();
        }
        this.f14267w0.cancel();
        if (this.f14263s0) {
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f14252h0;
            if (eMailVerifyCodeEntrance == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                eMailVerifyCodeEntrance = null;
            }
            enf enfVarY = enf.y();
            enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
            Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
            enfVarY.o("code_fillin_type", this.f14264t0 ? "2" : "1");
            enfVarY.w(369);
        }
    }

    public final boolean onKeyDown(int i, @NotNull KeyEvent keyEvent) {
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (i != 4 || keyEvent.getRepeatCount() != 0) {
            super/*com.yy.iheima.CompatBaseActivity*/.onKeyDown(i, keyEvent);
            return false;
        }
        if (qkn.x()) {
            qkn.a(this, new DialogInterface.OnClickListener() { // from class: video.like.fxf
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    MailPinCodeVerifyActivity.m14697pj(this.f17064z);
                }
            });
            return false;
        }
        m14691Jj();
        return false;
    }

    protected final void onPause() {
        super/*com.yy.iheima.CompatBaseActivity*/.onPause();
        vmf vmfVar = this.f14258n0;
        if (vmfVar != null) {
            vmfVar.a(false);
        }
    }

    protected final void onResume() {
        super/*com.yy.iheima.CompatBaseActivity*/.onResume();
        vmf vmfVar = this.f14258n0;
        if (vmfVar != null) {
            vmfVar.v();
        }
    }

    protected final void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        wcp wcpVar = this.f14259o0;
        if (wcpVar != null) {
            wcpVar.m21400b(bundle);
        }
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f14252h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        bundle.putInt("key_state_op_type", eMailVerifyCodeEntrance.getEntrance());
    }
}

~~~

## p018s/p019b/p020p/page/UserProfilePage.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

~~~java
package p018s.p019b.p020p.page;

import android.content.Intent;
import android.content.res.Resources;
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
        public final void m8210v(HashMap<Integer, UserInfoStruct> map) throws Resources.NotFoundException {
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
            ((BaseProfilePage) userProfilePage).c.e9(new z.p());
            userProfilePage.f9122s.set(false);
        }

        /* renamed from: x */
        public final void m8211x(KKUserInfo kKUserInfo) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            if (userProfilePage.c()) {
                return;
            }
            khq.w().j(userProfilePage.m8165B0(), kKUserInfo);
            if (userProfilePage.m8119F0() || userProfilePage.m8126K0()) {
                userProfilePage.f9108d.m8023k0(0);
            } else {
                userProfilePage.f9108d.m8023k0(kKUserInfo.getUserAllLikeCount());
            }
            if (userProfilePage.m8123I0() || userProfilePage.m8119F0() || userProfilePage.m8126K0()) {
                userProfilePage.m8148a1();
                return;
            }
            userProfilePage.f9115l = kKUserInfo;
            sg.bigo.live.pref.z.A().o1.a(kKUserInfo.getMomentNum());
            userProfilePage.f9111h = -1;
            ((BaseProfilePage) userProfilePage).c.e9(new z.l(new h9n(userProfilePage.f9111h, kKUserInfo.getVideosNum(), kKUserInfo.getLikesNum(), kKUserInfo.getTopicsNum(), kKUserInfo.getSuperFollowVideosNum(), kKUserInfo.getFavoritesVideoAndMusicNum(), kKUserInfo.getUserFansGroupCount(), kKUserInfo.getRepostPostNum())));
        }

        /* renamed from: y */
        public final void m8212y(int i) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestFail(847389, i);
            if (userProfilePage.c()) {
                return;
            }
            userProfilePage.m8140V0(-1, "relation");
            CompatBaseActivity unused = ((BaseProfilePage) userProfilePage).y;
            n();
        }

        /* renamed from: z */
        public final void m8213z() {
            UserProfilePage userProfilePage = UserProfilePage.this;
            UserInfoStruct userInfoStructM8185g0 = userProfilePage.m8185g0();
            if (userInfoStructM8185g0 != null) {
                bz7.x(userInfoStructM8185g0.getName(), ((BaseProfilePage) userProfilePage).y, 2, Uid.from(userInfoStructM8185g0.uid), 0, 0L);
            }
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$y */
    final class RunnableC3593y implements Runnable {
        RunnableC3593y() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserProfilePage.this.mo8202x0();
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$z */
    final class RunnableC3594z implements Runnable {
        RunnableC3594z() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PartialBanLet.z.w(new liq(), new WeakReference(((BaseProfilePage) UserProfilePage.this).y));
        }
    }

    public UserProfilePage() {
        awk awkVar = new awk();
        this.f9116m = awkVar;
        this.f9117n = new ProfileGuideManagerProxy(awkVar, this);
        this.f9118o = new RunnableC3593y();
        this.f9119p = new ISubscribeResult() { // from class: s.b.p.page.UserProfilePage.2
            public void subscribeSuccess() {
                hrp.u("UserProfilePage", "subscribeSuccess");
                UserProfilePage.this.f9112i = true;
            }
        };
        this.f9120q = null;
        this.f9121r = new C3592x();
        this.f9122s = new AtomicBoolean(false);
        this.f9105A = new RunnableC3594z();
        this.f9106B = false;
        this.f9107C = new HashMap();
    }

    @Nullable
    /* renamed from: C0 */
    private qiq m8115C0() {
        C3616v c3616vM8018i;
        BaseProfilePageView baseProfilePageView = this.f9108d;
        if (baseProfilePageView == null || (c3616vM8018i = baseProfilePageView.m8018i()) == null) {
            return null;
        }
        for (int i = 0; i < c3616vM8018i.m8261n(); i++) {
            ProfileVideosTabFragment profileVideosTabFragmentS = c3616vM8018i.S(i);
            if (profileVideosTabFragmentS instanceof ProfileVideosTabFragment) {
                return profileVideosTabFragmentS.getMPagerAdapter();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F0 */
    public boolean m8119F0() {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        return userInfoStructM8185g0 != null && userInfoStructM8185g0.isAccountDeleted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public boolean m8123I0() {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        return (m8165B0().isMyself() || userInfoStructM8185g0 == null || !userInfoStructM8185g0.isBlocked()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public boolean m8126K0() {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        return userInfoStructM8185g0 != null && userInfoStructM8185g0.isVisitProfileLimit();
    }

    /* renamed from: P0 */
    private void m8132P0() throws Resources.NotFoundException {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        UserStructLocalInfo userStructLocalInfoC = khq.w().c(m8165B0().uintValue());
        UserInfoStruct userInfoStruct = userStructLocalInfoC != null ? userStructLocalInfoC.mUserInfo : null;
        if (userInfoStruct != null && userInfoStructM8185g0 != null && !userInfoStructM8185g0.isMicStatusSame(userInfoStruct)) {
            userInfoStruct.micOwnerUid = userInfoStructM8185g0.micOwnerUid;
            userInfoStruct.micRoomId = userInfoStructM8185g0.micRoomId;
        }
        byte bF = l68.d().f(m8165B0().uintValue());
        ((BaseProfilePage) this).c.e9(new z.i(bF));
        if (userInfoStruct != null) {
            userInfoStruct.relation = bF;
        }
        if (userInfoStruct != null) {
            mo8195q0(userInfoStruct);
        }
        KKUserInfo kKUserInfoV = khq.w().v(m8165B0());
        if (kKUserInfoV != null) {
            if (!m8123I0() && !m8119F0() && !m8126K0()) {
                ((BaseProfilePage) this).c.e9(new z.l(new h9n(this.f9111h, kKUserInfoV.getVideosNum(), kKUserInfoV.getLikesNum(), kKUserInfoV.getTopicsNum(), kKUserInfoV.getSuperFollowVideosNum(), kKUserInfoV.getFavoritesVideoAndMusicNum(), kKUserInfoV.getUserFansGroupCount(), kKUserInfoV.getRepostPostNum())));
            }
            if (!m8119F0() && !m8126K0()) {
                this.f9108d.m8023k0(kKUserInfoV.getUserAllLikeCount());
            }
            this.f9115l = kKUserInfoV;
        }
        SuperFollowCache.y.getClass();
        this.f9108d.m8029n0(bF, null, Byte.valueOf(SuperFollowCache.z.z().y(m8165B0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m8134Q0() {
        b().reportRequestStart(847389);
        UserInfoDataModel userInfoDataModel = this.f9109f;
        if (userInfoDataModel != null) {
            userInfoDataModel.t9(new int[]{m8165B0().uintValue()});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public synchronized void m8140V0(int i, String str) {
        try {
            if (!this.f9106B && !TextUtils.isEmpty(str)) {
                if (this.f9107C.get(str) == null) {
                    this.f9107C.put(str, String.valueOf(i));
                }
                UserInfoStruct userInfoStructM8185g0 = m8185g0();
                if (this.f9107C.containsKey("rank_show") && this.f9107C.containsKey("live_status") && this.f9107C.containsKey("relation")) {
                    wvk.z.getClass();
                    wvk wvkVarZ = wvk.z.z(7);
                    wvkVarZ.z(true, ((BaseProfilePage) this).y, this);
                    wvkVarZ.with("bigo_id", userInfoStructM8185g0 != null ? Utils.l0(userInfoStructM8185g0.id) : 0).with("profile_uid", m8165B0().stringValue()).with("rank_show", this.f9107C.get("rank_show")).with("live_status", this.f9107C.get("live_status")).with("relation", this.f9107C.get("relation")).with("refer_moment_source", ((BaseProfilePage) this).c.Yc().getValue()).with("refer_moment_tab", ((BaseProfilePage) this).c.Ff().getValue()).with("page_source", ((BaseProfilePage) this).c.P0().getValue());
                    wvk wvkVarZ2 = wvk.z.z(m8165B0().isMyself() ? 58 : 59);
                    wvkVarZ2.z(true, ((BaseProfilePage) this).y, this);
                    wvkVarZ2.with("bigo_id", userInfoStructM8185g0 != null ? Utils.l0(userInfoStructM8185g0.id) : 0).with("profile_uid", m8165B0().stringValue()).with("rank_show", this.f9107C.get("rank_show")).with("live_status", this.f9107C.get("live_status")).with("relation", this.f9107C.get("relation")).with("refer_moment_source", ((BaseProfilePage) this).c.Yc().getValue()).with("refer_moment_tab", ((BaseProfilePage) this).c.Ff().getValue()).with("page_source", ((BaseProfilePage) this).c.P0().getValue());
                    if (!m8165B0().isMyself()) {
                        wvkVarZ2.with("visible_tab", this.f9108d.m7985G());
                    }
                    if (m8165B0().isMyself()) {
                        int iM8003Y = this.f9108d.m8003Y();
                        if (iM8003Y == 1) {
                            wvkVarZ2.with("pat_status", 1);
                            wvkVarZ2.with("visitor_status", 0);
                        } else if (iM8003Y != 2) {
                            wvkVarZ2.with("pat_status", 0);
                            wvkVarZ2.with("visitor_status", 0);
                        } else {
                            wvkVarZ2.with("pat_status", 0);
                            wvkVarZ2.with("visitor_status", 1);
                        }
                    }
                    if (userInfoStructM8185g0 != null) {
                        wvkVarZ2.with("profie_completeness", Integer.valueOf(sg.bigo.live.setting.profilesettings.z.v(userInfoStructM8185g0)));
                        if (m8165B0().isMyself()) {
                            wvkVarZ.with("profie_completeness", Integer.valueOf(sg.bigo.live.setting.profilesettings.z.v(userInfoStructM8185g0)));
                        }
                        wvkVarZ.with("profile_uid_private_status", Integer.valueOf(m8185g0().isPrivateAccount ? 1 : 0));
                    }
                    wvkVarZ.report();
                    wvkVarZ2.report();
                    if (!a()) {
                        this.f9107C.clear();
                        this.f9106B = true;
                    }
                }
            }
        } finally {
        }
    }

    /* renamed from: X0 */
    private void m8143X0() {
        VisitProfileLimitDialogKt.m8326z(((BaseProfilePage) this).y, new C3600f(this));
    }

    /* renamed from: Y0 */
    private void m8145Y0() {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        if (x.c() || !m8165B0().isMyself() || userInfoStructM8185g0 == null || userInfoStructM8185g0.profileBgId == 0) {
            return;
        }
        this.f9117n.m8067c(userInfoStructM8185g0.profileBgId, userInfoStructM8185g0.profileBgExpireTime * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m8148a1() {
        this.f9111h = -1;
        ((BaseProfilePage) this).c.e9(new z.l(new h9n(-1, 0, 0, 0, 0, 0, 0, 0)));
        if (m8119F0() || m8126K0()) {
            this.f9108d.m8023k0(0);
        }
        ((BaseProfilePage) this).c.e9(new z.t());
    }

    /* renamed from: p */
    public static void m8157p(UserProfilePage userProfilePage) {
        ProfileGuideManagerProxy profileGuideManagerProxy = userProfilePage.f9117n;
        profileGuideManagerProxy.m8073x(true);
        if (!x.c() && userProfilePage.m8165B0().isMyself()) {
            profileGuideManagerProxy.m8068d();
        }
        userProfilePage.m8145Y0();
        final awk awkVar = userProfilePage.f9116m;
        awkVar.getClass();
        qdp.w(new Runnable() { // from class: video.like.zvk
            @Override // java.lang.Runnable
            public final void run() {
                awk.m15556y(awkVar);
            }
        });
    }

    /* renamed from: w0 */
    private void m8163w0() {
        if (!a() || m8165B0() == null || m8165B0().longValue() == x.z().longValue()) {
            return;
        }
        m8180Z0(x.z());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p m8164A0() {
        String str;
        String str2;
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        if (this.f9110g != null) {
            str = "";
        } else if (userInfoStructM8185g0 == null) {
            str2 = "https://static-web.likeevideo.com/as/likee-static/61062/default_logo.webp";
            String str3 = str2;
            this.f9110g = new p(this, ((BaseProfilePage) this).y, 4, m8165B0(), str3);
            str = str3;
        } else {
            if (!TextUtils.isEmpty(userInfoStructM8185g0.middleHeadUrl)) {
                str2 = userInfoStructM8185g0.middleHeadUrl;
            } else if (!TextUtils.isEmpty(userInfoStructM8185g0.bigHeadUrl)) {
                str2 = userInfoStructM8185g0.bigHeadUrl;
            } else if (!TextUtils.isEmpty(userInfoStructM8185g0.headUrl)) {
                str2 = userInfoStructM8185g0.headUrl;
            }
            String str32 = str2;
            this.f9110g = new p(this, ((BaseProfilePage) this).y, 4, m8165B0(), str32);
            str = str32;
        }
        if (userInfoStructM8185g0 != null) {
            if (this.f9123t == null) {
                ProfileShareBean profileShareBean = new ProfileShareBean(str, userInfoStructM8185g0.getName(), m8165B0().uintValue(), userInfoStructM8185g0.getDisplayId(), deq.w(userInfoStructM8185g0.getUserAuthType()), (List) null);
                this.f9123t = profileShareBean;
                this.f9110g.J(profileShareBean);
            } else {
                if (!TextUtils.isEmpty(userInfoStructM8185g0.middleHeadUrl)) {
                    ((BaseShareBean) this.f9123t).ownerAvatar = userInfoStructM8185g0.middleHeadUrl;
                } else if (!TextUtils.isEmpty(userInfoStructM8185g0.bigHeadUrl)) {
                    ((BaseShareBean) this.f9123t).ownerAvatar = userInfoStructM8185g0.bigHeadUrl;
                } else if (!TextUtils.isEmpty(userInfoStructM8185g0.headUrl)) {
                    ((BaseShareBean) this.f9123t).ownerAvatar = userInfoStructM8185g0.headUrl;
                }
                ((BaseShareBean) this.f9123t).ownerName = userInfoStructM8185g0.getName();
                ProfileShareBean profileShareBean2 = this.f9123t;
                ((BaseShareBean) profileShareBean2).ownedUid = userInfoStructM8185g0.uid;
                profileShareBean2.likeId = userInfoStructM8185g0.getDisplayId();
                this.f9123t.pgc = deq.w(userInfoStructM8185g0.getUserAuthType());
            }
            if (u7e.y(this.f9123t.urls)) {
                final ProfileShareBean profileShareBean3 = this.f9123t;
                final qiq qiqVarM8115C0 = m8115C0();
                AppExecutors.g().a(TaskType.IO, new Runnable() { // from class: video.like.kiq
                    @Override // java.lang.Runnable
                    public final void run() {
                        j puller;
                        qiq qiqVar = qiqVarM8115C0;
                        if (qiqVar == null || qiqVar.n() <= 0) {
                            return;
                        }
                        UserVideosListFragment userVideosListFragmentS = qiqVar.S(0);
                        if (!(userVideosListFragmentS instanceof UserVideosListFragment) || (puller = userVideosListFragmentS.getPuller()) == null) {
                            return;
                        }
                        ArrayList arrayListN = puller.n();
                        if (u7e.y(arrayListN)) {
                            return;
                        }
                        ArrayList arrayList = new ArrayList();
                        Iterator it = arrayListN.iterator();
                        while (it.hasNext()) {
                            VideoPost videoPost = (VideoPost) it.next();
                            if (videoPost != null && !TextUtils.isEmpty(videoPost.l()) && !VideoPost.u0(videoPost.D)) {
                                arrayList.add(videoPost.l());
                            }
                            if (arrayList.size() >= 3) {
                                break;
                            }
                        }
                        ProfileShareBean profileShareBean4 = profileShareBean3;
                        if (profileShareBean4 == null || arrayList.size() < 3) {
                            return;
                        }
                        profileShareBean4.setUrls(arrayList);
                    }
                });
            }
            this.f9110g.N(userInfoStructM8185g0.getName() != null ? userInfoStructM8185g0.getName() : "");
            this.f9110g.G(a20.x(userInfoStructM8185g0));
            this.f9110g.H(tvi.N(((Byte) ((BaseProfilePage) this).c.za().getValue()).byteValue()));
        }
        return this.f9110g;
    }

    /* renamed from: B0 */
    protected final Uid m8165B0() {
        ozk ozkVar = ((BaseProfilePage) this).c;
        return ozkVar != null ? (Uid) ozkVar.getUid().getValue() : Uid.invalidUid();
    }

    /* renamed from: D0 */
    protected void mo8048D0() {
        CompatBaseActivity compatBaseActivity = ((BaseProfilePage) this).y;
        oeb oebVarZ = oeb.z.z(compatBaseActivity, m8165B0());
        this.f9113j = oebVarZ;
        oebVarZ.e9(new miq.z());
        this.f9113j.Pa().observe(compatBaseActivity, new C3591w());
        this.f9108d.m7991L();
        this.f9114k.m7241dk().observe(compatBaseActivity, new C3590v());
    }

    /* renamed from: E0 */
    protected void mo8166E0() {
        UserInfoDataModel userInfoDataModel = this.f9109f;
        if (userInfoDataModel != null) {
            userInfoDataModel.u9(this.f9121r);
        }
        m8163w0();
        this.f9108d.mo7992M();
    }

    /* renamed from: G0 */
    public final boolean m8167G0() {
        return m8168H0() || this.f9116m.m15559b();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m8168H0() {
        boolean guideState;
        if (!BaseProfilePage.j(((BaseProfilePage) this).y) && !((BaseProfilePage) this).w.Wj()) {
            qiq qiqVarM8115C0 = m8115C0();
            if (qiqVarM8115C0 == null || qiqVarM8115C0.n() <= 0) {
                guideState = false;
                if (guideState) {
                    return false;
                }
            } else {
                UserPostVideosListFragment userPostVideosListFragmentS = qiqVarM8115C0.S(0);
                if (userPostVideosListFragmentS instanceof UserPostVideosListFragment) {
                    guideState = userPostVideosListFragmentS.getGuideState();
                }
                if (guideState) {
                }
            }
        }
        return true;
    }

    /* renamed from: J0 */
    public final boolean m8169J0() {
        if (a()) {
            CompatBaseFragment compatBaseFragment = ((BaseProfilePage) this).x;
            if (compatBaseFragment == null || !compatBaseFragment.isResumed() || !((BaseProfilePage) this).x.isVisible()) {
                return false;
            }
        } else {
            CompatBaseActivity compatBaseActivity = ((BaseProfilePage) this).y;
            if (compatBaseActivity == null || !compatBaseActivity.bi()) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: K2 */
    public final boolean m8170K2(boolean z) {
        if (!pgm.z && z) {
            return false;
        }
        if (pgm.z && !z) {
            return false;
        }
        m8173N0();
        ((BaseProfilePage) this).y.finish();
        return true;
    }

    /* renamed from: L0 */
    protected final void m8171L0() throws Resources.NotFoundException {
        m8201w();
        m8132P0();
        this.f9108d.m7996R();
        b().reportRequestStart(1802525);
        UserInfoDataModel userInfoDataModel = this.f9109f;
        if (userInfoDataModel != null) {
            userInfoDataModel.r9(m8165B0());
        }
        m8189i0(-1);
        m8134Q0();
    }

    /* renamed from: M0 */
    public final void m8172M0() {
        this.f9108d.m8000W();
    }

    /* renamed from: N0 */
    public final void m8173N0() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar == null || (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) == null) {
            return;
        }
        pkk.y(bigoVideoDetail.post_id, bigoVideoDetail.post_uid.longValue(), true);
    }

    /* renamed from: O0 */
    protected final void m8174O0() {
        CompatBaseFragment compatBaseFragment = a() ? ((BaseProfilePage) this).x : ((BaseProfilePage) this).y;
        if (ProfileConfigHelperKt.u()) {
            this.f9108d = new LiveProfilePageView(compatBaseFragment, a(), this, this, ((BaseProfilePage) this).y, this.f9117n, mo8056z0(), ((BaseProfilePage) this).c, ((BaseProfilePage) this).w, this.f9114k);
        } else {
            this.f9108d = new StandardProfilePageView(compatBaseFragment, a(), this, this, ((BaseProfilePage) this).y, this.f9117n, mo8056z0(), ((BaseProfilePage) this).c, ((BaseProfilePage) this).w, this.f9114k);
        }
        this.f9108d.mo8059x();
    }

    /* renamed from: R0 */
    public final void m8175R0() {
        m8163w0();
        ((BaseProfilePage) this).c.e9(new z.u());
    }

    /* renamed from: S0 */
    public final void m8176S0() {
        ((BaseProfilePage) this).c.e9(new z.p());
    }

    /* renamed from: T0 */
    public final void m8177T0(byte b) {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        wvk.z.getClass();
        wvk wvkVarZ = wvk.z.z(b);
        wvkVarZ.z(vvk.x(b), ((BaseProfilePage) this).y, this);
        wvkVarZ.with("bigo_id", Integer.valueOf(userInfoStructM8185g0 != null ? userInfoStructM8185g0.id : 0)).with("profile_uid", Integer.valueOf(m8165B0().uintValue())).with("rank_show", 0).with("follow_uid", 0).with("create_time", Long.valueOf(System.currentTimeMillis() / 1000)).with("useflutter", 0).with("is_following_flutter", 0).with("top_cnt", 0).with("special_friend_setting_status", 0).with("post_id", 0).with("user_click", 0).report();
    }

    /* renamed from: U0 */
    public final void m8178U0(byte b, int i, int i2) {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        wvk.z.getClass();
        wvk wvkVarZ = wvk.z.z(b);
        wvkVarZ.z(vvk.x(b), ((BaseProfilePage) this).y, this);
        wvkVarZ.with("bigo_id", Integer.valueOf(userInfoStructM8185g0 != null ? userInfoStructM8185g0.id : 0)).with("profile_uid", Integer.valueOf(m8165B0().uintValue())).with("rank_show", 0).with("follow_uid", 0).with("create_time", Long.valueOf(System.currentTimeMillis() / 1000)).with("useflutter", 0).with("is_following_flutter", 0).with("top_cnt", 0).with("special_friend_setting_status", 0).with("post_id", 0).with("user_click", 0);
        if (i != -1) {
            wvkVarZ.with("refer_moment_source", Integer.valueOf(i));
        }
        if (i2 != -1) {
            wvkVarZ.with("refer_moment_tab", Integer.valueOf(i2));
        }
        wvkVarZ.report();
    }

    /* renamed from: W0 */
    public final void m8179W0(byte b) {
        UserInfoStruct userInfoStructM8185g0;
        int i;
        if (m8119F0()) {
            pkp.w(oqh.a(2131886378, new Object[0]), 0);
            return;
        }
        if (m8119F0()) {
            pkp.w(oqh.a(2131891709, new Object[0]), 0);
            return;
        }
        m8177T0(b);
        m8164A0();
        this.f9110g.T(m8165B0());
        this.f9110g.getClass();
        this.f9110g.X();
        UserInfoStruct userInfoStructM8185g02 = m8185g0();
        if (m8165B0().isMyself() || ((userInfoStructM8185g02 == null || !userInfoStructM8185g02.isLessThan13User || (i = userInfoStructM8185g02.relation) == 0 || i == 1) && ((userInfoStructM8185g0 = m8185g0()) == null || !userInfoStructM8185g0.isPrivateAccount))) {
            this.f9110g.R(true);
        } else {
            this.f9110g.R(false);
        }
    }

    /* renamed from: Z0 */
    protected final void m8180Z0(@Nullable Uid uid) {
        if (uid == null) {
            uid = Uid.invalidUid();
        }
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar != null) {
            ozkVar.e9(new z.q(uid));
        }
    }

    @NotNull
    /* renamed from: d */
    public final String m8181d() {
        return ((BaseProfilePage) this).c.d().getValue() != null ? (String) ((BaseProfilePage) this).c.d().getValue() : "";
    }

    public final void dispatchTouchEvent(MotionEvent motionEvent) {
        this.f9108d.m8012f(motionEvent);
    }

    @NotNull
    /* renamed from: e */
    public final String m8182e() {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        return (userInfoStructM8185g0 == null || userInfoStructM8185g0.roomId <= 0) ? "" : String.valueOf(t9b.c().getSessionId());
    }

    @NotNull
    /* renamed from: f */
    public final String m8183f() {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        if (userInfoStructM8185g0 == null) {
            return "";
        }
        long j = userInfoStructM8185g0.roomId;
        return j > 0 ? String.valueOf(j) : "";
    }

    @NotNull
    /* renamed from: g */
    public final String m8184g() {
        BaseProfilePageView baseProfilePageView = this.f9108d;
        return baseProfilePageView != null ? baseProfilePageView.m8026m() : "";
    }

    @Nullable
    /* renamed from: g0 */
    public final UserInfoStruct m8185g0() {
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar != null) {
            return (UserInfoStruct) ozkVar.g0().getValue();
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public final String m8186h() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        return (ozkVar == null || (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) == null) ? "" : String.valueOf(bigoVideoDetail.post_id);
    }

    /* renamed from: h0 */
    public final void m8187h0() {
        cxk cxkVar = new cxk(((BaseProfilePage) this).y);
        cxkVar.w(m8185g0(), m8165B0().uintValue());
        cxkVar.u(139, ((BaseProfilePage) this).y, this);
    }

    @NotNull
    /* renamed from: i */
    public final String m8188i() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        return (ozkVar == null || (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) == null) ? "" : String.valueOf((int) bigoVideoDetail.fromList);
    }

    /* renamed from: i0 */
    public final void m8189i0(int i) {
        if (this.f9109f == null || !m8165B0().isValid()) {
            return;
        }
        this.f9111h = i;
        this.f9109f.p9(m8165B0().uintValue());
    }

    /* renamed from: j0 */
    public final void m8190j0(int i) {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        wvk.z.getClass();
        wvk wvkVarZ = wvk.z.z(81);
        wvkVarZ.z(vvk.x(81), ((BaseProfilePage) this).y, this);
        wvkVarZ.with("bigo_id", Integer.valueOf(userInfoStructM8185g0 != null ? userInfoStructM8185g0.id : 0)).with("profile_uid", Integer.valueOf(m8165B0().uintValue())).with("rank_show", 0).with("follow_uid", 0).with("create_time", Long.valueOf(System.currentTimeMillis() / 1000)).with("useflutter", 0).with("is_following_flutter", 0).with("top_cnt", Integer.valueOf(i)).with("special_friend_setting_status", 0).with("post_id", 0).with("user_click", 0).report();
    }

    /* renamed from: k */
    public void mo8051k(@org.jetbrains.annotations.Nullable CompatBaseActivity<?> compatBaseActivity, @org.jetbrains.annotations.Nullable CompatBaseFragment<?> compatBaseFragment, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.k(compatBaseActivity, compatBaseFragment, bundle);
        wbb wbbVarY = d4c.y();
        if (wbbVarY != null && (compatBaseActivity instanceof UserProfileActivity)) {
            wbbVarY.e(this.f9119p);
        }
        this.f9114k = r.y(v(), (q.y) null).z(ProfileBgUpdateViewModel.class);
        FragmentManager fragmentManagerL0 = l0();
        if (bundle == null || fragmentManagerL0 == null) {
            return;
        }
        for (Fragment fragment : fragmentManagerL0.l0()) {
            if (fragment != null && ((fragment instanceof ProfileTabLiveItemTabFragment) || (fragment instanceof ProfileVideosTabFragment))) {
                androidx.fragment.app.p pVarI = fragmentManagerL0.i();
                pVarI.i(fragment);
                pVarI.b();
                hrp.u("UserProfilePage", "deleteProfileTabRestoreFragmentIfNeed, f= ".concat(fragment.getClass().getName()));
            }
        }
    }

    /* renamed from: k0 */
    public final void m8191k0() {
        this.f9108d.m7998T();
    }

    /* renamed from: l */
    public final void m8192l() {
        UserInfoDataModel userInfoDataModel = this.f9109f;
        if (userInfoDataModel != null) {
            userInfoDataModel.v9(this.f9121r);
        }
        sg.bigo.core.eventbus.z.y().u(this);
        m8177T0((byte) 20);
        bmb.z.getClass();
        if (bmb.z.z() != null) {
            bmb.z.z().h().y(((BaseProfilePage) this).y);
        }
        g10.n((byte) 5).s(this);
        C3618x c3618x = C3618x.f9196z;
        C3618x.m8268g(((BaseProfilePage) this).y);
        Runnable runnable = this.f9120q;
        if (runnable != null) {
            qdp.x(runnable);
        }
        wbb wbbVarY = d4c.y();
        if (wbbVarY != null) {
            wbbVarY.b(this.f9119p);
        }
        this.f9108d.mo7999V();
    }

    /* renamed from: m */
    public final void m8193m() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar != null && (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) != null) {
            pkk.y(bigoVideoDetail.post_id, bigoVideoDetail.post_uid.longValue(), false);
        }
        qdp.x(this.f9105A);
    }

    /* renamed from: n */
    public final void m8194n() {
        HashMap map;
        boolean zA = a();
        ProfileGuideManagerProxy profileGuideManagerProxy = this.f9117n;
        if (zA && m8165B0() != null && m8165B0().isMyself() && yk3.q()) {
            profileGuideManagerProxy.m8066b(((BaseProfilePage) this).y);
        }
        if (a() && m8165B0() != null && m8165B0().isMyself() && LinkAccountDialogHelper.y(LinkAccountDialogHelper.EntranceType.ONE_KEY_IN_ME_PAGE)) {
            profileGuideManagerProxy.m8065a(((BaseProfilePage) this).y);
        }
        this.f9108d.mo8002X();
        if (!a()) {
            bkr.w().j("p02");
        }
        l6k.k();
        if (!m8165B0().isMyself() && RateGPConditionUtils.l()) {
            RateGPConditionUtils.C(2);
            RateGPConditionUtils.D(1);
            if (!m8167G0()) {
                Rate5StarDialogUiManagerKt.z(((BaseProfilePage) this).y);
            }
        }
        if (m8165B0().isMyself() && RateGPConditionUtils.m()) {
            RateGPConditionUtils.C(3);
            RateGPConditionUtils.D(1);
            if (!m8167G0()) {
                Rate5StarDialogUiManagerKt.z(((BaseProfilePage) this).y);
            }
        }
        if (m8165B0().isMyself() && a() && (map = this.f9107C) != null && map.containsKey("rank_show") && map.containsKey("live_status") && map.containsKey("relation")) {
            m8140V0(0, "rank_show");
        }
        if (this.f9112i) {
            this.f9112i = false;
            hrp.u("UserProfilePage", "reloadDataWhenResume");
            m8134Q0();
            ((BaseProfilePage) this).c.e9(new z.o());
        }
        qdp.v(new Runnable() { // from class: video.like.jiq
            @Override // java.lang.Runnable
            public final void run() {
                UserProfilePage.m8157p(this.f18751z);
            }
        }, 500L);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        int i3 = i2 & 15;
        int i4 = i2 & 240;
        if (i != 1) {
            m8164A0();
            this.f9110g.B(i, i2, intent);
            return;
        }
        if (i4 == 16) {
            this.f9108d.m8016h(m8165B0());
        }
        if (i3 == 1) {
            m8201w();
            return;
        }
        if (i3 == 4 || i3 == 3) {
            if (i3 == 4) {
                m8201w();
            }
            if (c() || ((BaseProfilePage) this).y == null) {
                return;
            }
            Runnable runnable = this.f9105A;
            qdp.x(runnable);
            qdp.w(runnable);
        }
    }

    public final void onBackPressed() {
        m8173N0();
    }

    public void onBusEvent(String str, @Nullable Bundle bundle) throws Resources.NotFoundException {
        ArrayList parcelableArrayList;
        ArrayList parcelableArrayList2;
        if (TextUtils.equals(str, "video.like.action.NOTIFY_ADD_FOLLOW") || TextUtils.equals(str, "video.like.action.NOTIFY_ADD_FOLLOW_REQUESTED")) {
            if (bundle == null) {
                return;
            }
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("video.like.action.NOTIFY_ADD_FOLLOW_UIDS");
            this.f9108d.m7997S(integerArrayList);
            if (integerArrayList == null || !integerArrayList.contains(Integer.valueOf(m8165B0().uintValue()))) {
                return;
            }
            m8134Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_DELETE_FOLLOW")) {
            if (bundle == null) {
                return;
            }
            ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("video.like.action.NOTIFY_DELETE_FOLLOW_UIDS");
            this.f9108d.m7997S(integerArrayList2);
            if (integerArrayList2 == null || !integerArrayList2.contains(Integer.valueOf(m8165B0().uintValue()))) {
                return;
            }
            m8134Q0();
            return;
        }
        if ("video.like.action.NOTIFY_KANKAN_VIDEO_DELETED".equals(str) || "video.like.action.NOTIFY_KANKAN_VIDEO_PUBLISH".equals(str) || "video.like.action.NOTIFY_KANKAN_ATLAS_PUBLISH".equals(str) || "video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED".equals(str) || "video.like.action.NOTIFY_FAVORITES_VIDEO_CHANGE".equals(str) || "local_collect_music".equals(str) || ".action.NOTIFY_FANS_GROUP_CHANGE".equals(str) || ".action.NOTIFY_RECOMMEND_TO_FRIEND_ACTION".equals(str)) {
            m8189i0(-1);
            return;
        }
        if (".action.NOTIFY_FAVORITES_STICKER_CHANGE".equals(str)) {
            this.f9111h = 7;
            KKUserInfo kKUserInfo = this.f9115l;
            if (kKUserInfo != null) {
                ((BaseProfilePage) this).c.e9(new z.l(new h9n(7, kKUserInfo.getVideosNum(), this.f9115l.getLikesNum(), this.f9115l.getTopicsNum(), this.f9115l.getSuperFollowVideosNum(), this.f9115l.getFavoritesVideoAndMusicNum(), this.f9115l.getUserFansGroupCount(), this.f9115l.getRepostPostNum())));
                return;
            }
            return;
        }
        if (".action.NOTIFY_USER_FAVORITE_COLLECTION_CHANGE".equals(str) || "topic_follow_changed".equals(str) || ".action.NOTIFY_FAVORITES_POI_CHANGE".equals(str)) {
            this.f9111h = 7;
            m8189i0(7);
            return;
        }
        if ("action_profile_live_status_changed".equals(str)) {
            if (bundle == null) {
                return;
            }
            int i = bundle.getInt("key_live_uid");
            if (m8165B0() == null || i == 0 || m8165B0().uintValue() == i) {
                UserInfoStruct userInfoStructM8185g0 = m8185g0();
                if (bundle.getBoolean("key_user_live_status", false)) {
                    if (m8165B0() != null && userInfoStructM8185g0 != null && !userInfoStructM8185g0.isLiving) {
                        Intrinsics.checkNotNullParameter(userInfoStructM8185g0, "<this>");
                        if (userInfoStructM8185g0.isOnMic()) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("key_live_uid", m8165B0().uintValue());
                            sg.bigo.core.eventbus.z.y().w(bundle2, "action_update_user_live_info");
                            return;
                        }
                    }
                    if (userInfoStructM8185g0 == null || userInfoStructM8185g0.roomId != 0) {
                        return;
                    }
                    m8201w();
                    return;
                }
                if (m8165B0() == null || userInfoStructM8185g0 == null) {
                    return;
                }
                if (userInfoStructM8185g0.roomId <= 0) {
                    Intrinsics.checkNotNullParameter(userInfoStructM8185g0, "<this>");
                    if (!userInfoStructM8185g0.isOnMic()) {
                        return;
                    }
                }
                userInfoStructM8185g0.roomId = 0L;
                userInfoStructM8185g0.micOwnerUid = 0L;
                userInfoStructM8185g0.micRoomId = 0L;
                Bundle bundle3 = new Bundle();
                bundle3.putInt("key_live_uid", m8165B0().uintValue());
                sg.bigo.core.eventbus.z.y().w(bundle3, "action_update_user_live_info");
                return;
            }
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_ADD_STAR_FRIEND")) {
            if (bundle == null || (parcelableArrayList2 = bundle.getParcelableArrayList("video.like.action.NOTIFY_ADD_STAR_FRIEND_UIDS")) == null || !parcelableArrayList2.contains(m8165B0())) {
                return;
            }
            m8134Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_DELETE_STAR_FRIEND")) {
            if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("video.like.action.NOTIFY_DELETE_STAR_FRIEND_UIDS")) == null || !parcelableArrayList.contains(m8165B0())) {
                return;
            }
            m8134Q0();
            return;
        }
        if (TextUtils.equals(str, "notify_visitor_count_changed")) {
            if (bundle != null) {
                bundle.getLong("key_total_visit_count");
                this.f9108d.m7987I(bundle.getLong("key_new_visit_count"), bundle.getLong("key_new_pat_count"));
                return;
            }
            return;
        }
        if (TextUtils.equals(str, "local_event_change_show_on_profile") || TextUtils.equals(str, "local_event_bind_third_account_success") || TextUtils.equals(str, "local_event_unbind_third_account")) {
            Runnable runnable = new Runnable() { // from class: s.b.p.page.d
                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.f9132z.m8171L0();
                }
            };
            this.f9120q = runnable;
            qdp.v(runnable, FriendRecommendFragment.TIMEOUT_UPLOAD_CONTACT_TIME_MILLIS);
            return;
        }
        if (TextUtils.equals(str, "video.like.action.SYNC_USER_INFO")) {
            m8201w();
            this.f9108d.m8014g();
            m8134Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_UPDATE_RELATION_FOR_BECOME_FRIEND")) {
            if (bundle == null) {
                return;
            }
            ArrayList<Integer> integerArrayList3 = bundle.getIntegerArrayList("video.like.action.NOTIFY_UPDATE_RELATION_FOR_BECOME_FRIEND");
            this.f9108d.m7997S(integerArrayList3);
            if (integerArrayList3 == null || !integerArrayList3.contains(Integer.valueOf(m8165B0().uintValue()))) {
                return;
            }
            m8134Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_SUBSCRIBE_SUPERFOLLOW")) {
            m8134Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_MY_USER_INFO")) {
            if (bundle == null) {
                return;
            }
            mo8195q0((UserInfoStruct) bundle.getParcelable("key_refresh_my_user_info"));
            return;
        }
        if (!TextUtils.equals(str, "local_event_user_profile_change")) {
            if (TextUtils.equals(str, ".action.NOTIFY_REPOSTS_TAB_MODE_CHANGE")) {
                if (bundle == null) {
                    return;
                }
                ((BaseProfilePage) this).c.e9(new z.j(bundle.getInt("key_reposts_tab_mode", 0)));
                return;
            } else {
                if (!TextUtils.equals(str, ".action.NOTIFY_LIKE_VISIBILITY_CHANGE") || bundle == null) {
                    return;
                }
                this.f9113j.e9(new miq.x(bundle.getInt("key_like_visibility", 0)));
                return;
            }
        }
        if (bundle == null) {
            return;
        }
        int i2 = bundle.getInt("key_local_event_user_profile_change_dressup", -1);
        if (i2 == 0 || i2 == 1) {
            if (a() || m8165B0().isMyself()) {
                m8132P0();
                return;
            }
            return;
        }
        if (i2 != 2) {
            return;
        }
        long j = bundle.getLong("key_local_event_user_profile_change_uid");
        if (m8165B0().longValue() == j || (a() && j == x.w())) {
            m8132P0();
        }
    }

    public final void onLoadError(Throwable th) {
    }

    public final void onLoadFinish(List<AlbumBean> list) {
        if (u7e.y(list)) {
            return;
        }
        sg.bigo.live.pref.z.A().p1.a(list.get(0).getModified());
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public final void onUserLeaveHint() {
        if (m8165B0().isMyself()) {
            VideoWalkerStat.getInstance().onEvent("p_profile#ex");
        }
    }

    /* renamed from: q0 */
    protected void mo8195q0(@NonNull UserInfoStruct userInfoStruct) throws Resources.NotFoundException {
        if (!a() && userInfoStruct.isVisitProfileLimit()) {
            m8143X0();
        }
        ((BaseProfilePage) this).c.e9(new z.r(userInfoStruct));
        this.f9108d.m8008d(userInfoStruct);
        this.f9108d.m8013f0(userInfoStruct);
        if (m8123I0() || m8119F0() || m8126K0()) {
            m8148a1();
        }
        this.f9108d.mo8057U(userInfoStruct);
        this.f9108d.m8006c(userInfoStruct);
        m8145Y0();
        if (!x.c() && m8165B0().isMyself() && hgq.x()) {
            this.f9114k.m7240ck();
        }
        if (m8119F0() || m8126K0()) {
            this.f9108d.m8015g0(MakeCommonException.ERROR_CODE_OTHER);
            this.f9108d.m8017h0(MakeCommonException.ERROR_CODE_OTHER);
        }
    }

    /* renamed from: r0 */
    public final String m8196r0() {
        return vvj.y(m8165B0());
    }

    @org.jetbrains.annotations.Nullable
    /* renamed from: s0 */
    public final o51 m8197s0() {
        return o51.y();
    }

    /* renamed from: t0 */
    public final boolean m8198t0(MenuItem menuItem) {
        UserInfoStruct userInfoStructM8185g0 = m8185g0();
        if (userInfoStructM8185g0 != null && userInfoStructM8185g0.isAccountDeleted() && menuItem.getItemId() != 16908332) {
            pkp.w(c8m.d(2131886378), 0);
            return true;
        }
        if (userInfoStructM8185g0 != null && userInfoStructM8185g0.isVisitProfileLimit() && menuItem.getItemId() != 16908332) {
            pkp.w(c8m.d(2131891709), 0);
            return true;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            m8173N0();
            ((BaseProfilePage) this).y.finish();
            return true;
        }
        if (itemId == 2131361879) {
            m8179W0((byte) 9);
            return true;
        }
        if (itemId == 2131361861) {
            if (m8123I0()) {
                pkp.w(((BaseProfilePage) this).y.getString(2131886678), 0);
                return true;
            }
            if (!b.c(602, ((BaseProfilePage) this).y) && !m8165B0().isMyself() && !x.a()) {
                long jUintValue = 4294967295L & m8165B0().uintValue();
                bmb.z zVar = bmb.z;
                zVar.getClass();
                if (bmb.z.z() != null) {
                    CompatBaseActivity compatBaseActivity = ((BaseProfilePage) this).y;
                    zVar.getClass();
                    bmb.z.y(compatBaseActivity, jUintValue, userInfoStructM8185g0);
                }
                m8178U0((byte) 46, ((Integer) ((BaseProfilePage) this).c.Yc().getValue()).intValue(), ((Integer) ((BaseProfilePage) this).c.Ff().getValue()).intValue());
            }
            return true;
        }
        if (itemId != 2131361867) {
            if (itemId == 2131361886) {
                m8179W0((byte) 47);
                return true;
            }
            if (itemId != 2131361884) {
                return false;
            }
            if (userInfoStructM8185g0 != null) {
                UserReportWebActivity.e1.u(((BaseProfilePage) this).y, m8165B0(), userInfoStructM8185g0.getName() == null ? "" : userInfoStructM8185g0.getName(), tvi.N(((Byte) ((BaseProfilePage) this).c.z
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

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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
        String str = userRegisterInfo.pinCode;
        zVar.getClass();
        SimplifyPwSettingActivity.z.z(flashCallVerifyComponent.f9628f, phoneWithCountry, reportType, 10, str, phoneCallLogData);
        flashCallVerifyComponent.f9628f.finish();
    }

    /* renamed from: I0 */
    public static final void m8718I0(FlashCallVerifyComponent flashCallVerifyComponent, String str, byte[] bArr, byte[] bArr2, PhoneCallLogData phoneCallLogData) {
        flashCallVerifyComponent.getClass();
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f9626c;
        long serverPhoneNum = phoneVerifyParams.getServerPhoneNum();
        Country country = phoneVerifyParams.getCountry();
        String str2 = country != null ? country.code : null;
        zVar.getClass();
        CompatBaseActivity<?> compatBaseActivity = flashCallVerifyComponent.f9628f;
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) SimplifyPwSettingActivity.class);
        intent.putExtra("extra_key_pw_setting_helper_from", 17);
        intent.putExtra("phoneNo", serverPhoneNum);
        intent.putExtra("countryCode", str2);
        intent.putExtra("pinCode", str);
        if (bArr != null) {
            intent.putExtra("tempCookie", bArr);
        }
        if (bArr2 != null) {
            intent.putExtra("salt", bArr2);
        }
        intent.putExtra("regMode", 0);
        int i = SignupPwActivity.w0;
        intent.putExtra("from_page", 3);
        intent.putExtra("extra_key_pincode_type", PinCodeType.FLASH_CALL.getValue());
        intent.putExtra("extra_key_phone_call_log", (Parcelable) phoneCallLogData);
        compatBaseActivity.startActivity(intent);
        compatBaseActivity.finish();
    }

    /* renamed from: J0 */
    public static final void m8719J0(FlashCallVerifyComponent flashCallVerifyComponent, String str, byte[] bArr, byte[] bArr2, PhoneCallLogData phoneCallLogData) {
        flashCallVerifyComponent.getClass();
        UserRegisterInfo userRegisterInfo = new UserRegisterInfo();
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f9626c;
        userRegisterInfo.phoneNo = phoneVerifyParams.getServerPhoneNum();
        userRegisterInfo.countryCode = phoneVerifyParams.getCountry().code;
        userRegisterInfo.pinCode = str;
        userRegisterInfo.tempCookie = bArr;
        userRegisterInfo.tempSalt = bArr2;
        userRegisterInfo.forceRegister = 0;
        userRegisterInfo.gender = "2";
        userRegisterInfo.company = null;
        userRegisterInfo.iconUrl = null;
        userRegisterInfo.iconUrlBig = null;
        userRegisterInfo.selfSetAvatar = false;
        userRegisterInfo.middleIconUrl = null;
        HashMap map = new HashMap();
        map.put("telphone", String.valueOf(userRegisterInfo.phoneNo));
        if (userRegisterInfo.tempSalt == null) {
            pkp.z(2131894262, 1);
            flashCallVerifyComponent.f9628f.finish();
        } else {
            flashCallVerifyComponent.f9625b.e9(new AbstractC3868z.a(map, userRegisterInfo, phoneCallLogData));
        }
    }

    @NotNull
    /* renamed from: K0 */
    public final g18 m8720K0() {
        return this.f9630h;
    }

    @NotNull
    /* renamed from: L0 */
    public final C3866x m8721L0() {
        return this.f9629g;
    }

    /* renamed from: M0 */
    public final long m8722M0() {
        return this.f9631i;
    }

    @NotNull
    /* renamed from: N0 */
    public final CompatBaseActivity<?> m8723N0() {
        return this.f9628f;
    }

    @NotNull
    /* renamed from: O0 */
    public final PhoneVerifyParams m8724O0() {
        return this.f9626c;
    }

    /* renamed from: P0 */
    public final void m8725P0() {
        this.f9628f.mf(2131893378);
        this.f9625b.e9(new AbstractC3868z.w());
    }

    @NotNull
    /* renamed from: Q0 */
    public final FragmentManager m8726Q0() {
        return this.f9627d;
    }

    @NotNull
    /* renamed from: R0 */
    public final InterfaceC3861u m8727R0() {
        return this.f9625b;
    }

    /* renamed from: S0 */
    public final void m8728S0(@NotNull sw2 sw2Var) {
        Intrinsics.checkNotNullParameter(sw2Var, "data");
        PhoneVerifyParams phoneVerifyParams = this.f9626c;
        if (phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
            sg.bigo.live.login.b.D("7", (PinCodeType) null);
        }
        enf.y().a(3, phoneVerifyParams.getOpType().toCodeVerificationSrc(), 0L);
        if (sw2Var.m20464v() == 426) {
            AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
            String strM20467y = sw2Var.m20467y();
            C3849y c3849y = new C3849y(sw2Var);
            zVar.getClass();
            AccountDeletingDialog.z.z(this.f9627d, strM20467y, "2", c3849y);
        } else if (sw2Var.m20464v() == 465) {
            LoginCommonErrorDialogKt.z(w0(), oqh.a(2131890654, new Object[0]));
        } else if (sw2Var.m20464v() == 466) {
            LoginCommonErrorDialogKt.z(w0(), oqh.a(2131890653, new Object[0]));
        } else {
            pkp.w(p6m.z(sw2Var.m20464v(), rrp.w()), 1);
        }
        if (sw2Var.m20464v() == 524) {
            m8731V0();
        }
    }

    /* renamed from: T0 */
    public final void m8729T0(int i, @Nullable String str, @NotNull String str2, @Nullable PhoneCallLogData phoneCallLogData) {
        CompatBaseActivity<?> compatBaseActivity = this.f9628f;
        Intrinsics.checkNotNullParameter(str2, "pin");
        sg.bigo.live.login.b.D("7", (PinCodeType) null);
        if (i == 25 && str != null) {
            try {
                sf3 sf3Var = new sf3();
                sf3Var.f(str);
                if (sf3Var.z()) {
                    slf slfVar = new slf();
                    slfVar.d(compatBaseActivity);
                    slfVar.c();
                    slfVar.f(sf3Var.b());
                    slfVar.e(yk3.u());
                    slfVar.i(String.valueOf(sf3Var.e()));
                    slfVar.h(sf3Var.w());
                    slfVar.g(new C3848x());
                    slfVar.z().show(compatBaseActivity);
                } else {
                    tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson success : " + sf3Var);
                    pkp.w(p6m.z(i, rrp.w()), 1);
                }
            } catch (Exception unused) {
                tjf.x("USER_COMPLAIN", "checkPinCodeForLogin : parseJson fail");
                pkp.w(p6m.z(i, rrp.w()), 1);
            }
        } else if (i == 426) {
            AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
            C3847w c3847w = new C3847w(str2, phoneCallLogData);
            zVar.getClass();
            AccountDeletingDialog.z.z(this.f9627d, str, "2", c3847w);
        } else if (i == 465) {
            LoginCommonErrorDialogKt.z(w0(), oqh.a(2131890654, new Object[0]));
        } else if (i == 466) {
            LoginCommonErrorDialogKt.z(w0(), oqh.a(2131890653, new Object[0]));
        } else {
            pkp.w(p6m.z(i, rrp.w()), 1);
        }
        if (i == 13 && Utils.L(rrp.w())) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", "FlashCallVerifyComponent:checkPinCodeForLogin");
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
        sg.bigo.live.login.b.G();
        if (i == 524) {
            m8731V0();
        }
    }

    /* renamed from: U0 */
    public final void m8730U0() {
        int i = PhoneCallControlUtils.f9678v;
        if (!PhoneCallControlUtils.m8801y(rrp.w(), false)) {
            enf.y().w(462);
            m8725P0();
            return;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f9628f;
        if (compatBaseActivity.ef()) {
            C3866x.z zVar = C3866x.f9690b;
            PhoneVerifyParams phoneVerifyParams = this.f9626c;
            String phoneWithCountry = phoneVerifyParams.getPhoneWithCountry();
            zVar.getClass();
            long jM8821z = C3866x.z.m8821z(phoneWithCountry);
            InterfaceC3861u interfaceC3861u = this.f9625b;
            if (1 > jM8821z || jM8821z >= 60) {
                this.f9631i = System.currentTimeMillis();
                compatBaseActivity.mf(2131893378);
                interfaceC3861u.e9(new AbstractC3868z.x(this.f9631i));
                return;
            }
            this.f9629g.m8818f();
            hrp.u("FlashCallVerifyComponent", "startFlashCall in InValidTime saveFlashCallPrefix:" + InterfaceC3861u.z.m8795z());
            String strM8795z = InterfaceC3861u.z.m8795z();
            if (strM8795z == null || strM8795z.length() <= 0 || InterfaceC3861u.z.m8794y() <= 0) {
                return;
            }
            interfaceC3861u.e9(new AbstractC3868z.v(C3866x.z.m8821z(phoneVerifyParams.getPhoneWithCountry())));
        }
    }

    /* renamed from: V0 */
    public final void m8731V0() {
        C3866x c3866x = this.f9629g;
        c3866x.w();
        c3866x.m8815c();
        c3866x.m8816d();
    }

    protected final void onCreate() {
        super.onCreate();
        InterfaceC3861u interfaceC3861u = this.f9625b;
        interfaceC3861u.mo8774wh().w(this, new Function1<Unit, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                FlashCallVerifyComponent.m8715F0(FlashCallVerifyComponent.this);
            }
        });
        interfaceC3861u.mo8762n0().w(this, new Function1<Unit, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                FlashCallVerifyComponent.this.m8721L0().m8818f();
                FlashCallVerifyComponent.this.m8723N0().S0();
                pkp.w(oqh.a(2131892661, new Object[0]), 0);
            }
        });
        interfaceC3861u.mo8753R().w(this, new C38403());
        interfaceC3861u.mo8754T5().w(this, new Function1<bxl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.4
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((bxl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull bxl bxlVar) {
                Intrinsics.checkNotNullParameter(bxlVar, "it");
                if (ijq.x()) {
                    FlashCallVerifyComponent.m8718I0(FlashCallVerifyComponent.this, bxlVar.m15764x(), bxlVar.m15765y(), bxlVar.m15763w(), bxlVar.m15766z());
                } else {
                    FlashCallVerifyComponent.m8719J0(FlashCallVerifyComponent.this, bxlVar.m15764x(), bxlVar.m15765y(), bxlVar.m15763w(), bxlVar.m15766z());
                }
            }
        });
        interfaceC3861u.mo8756bb().w(this, new Function1<axl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.5
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((axl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull axl axlVar) {
                Intrinsics.checkNotNullParameter(axlVar, "it");
                if (axlVar.m15572z() == 409) {
                    return;
                }
                if (axlVar.m15572z() == 420) {
                    pkp.w(p6m.z(axlVar.m15572z(), rrp.w()), 1);
                } else if (axlVar.m15572z() == 521) {
                    FlashCallVerifyComponent.this.m8723N0().Ui(0, p6m.z(axlVar.m15572z(), rrp.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                } else {
                    pkp.w(p6m.z(axlVar.m15572z(), rrp.w()), 1);
                }
                if (axlVar.m15572z() == 524) {
                    FlashCallVerifyComponent.this.m8731V0();
                }
            }
        });
        interfaceC3861u.mo8769sc().w(y0(), new Function1<fxl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((fxl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull fxl fxlVar) {
                Intrinsics.checkNotNullParameter(fxlVar, "it");
                FlashCallVerifyComponent.m8717H0(FlashCallVerifyComponent.this, fxlVar.m16712y(), fxlVar.m16713z());
            }
        });
        interfaceC3861u.mo8758j7().w(y0(), new Function1<exl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.7
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((exl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull exl exlVar) {
                Intrinsics.checkNotNullParameter(exlVar, "it");
                sg.bigo.live.login.b.D("7", (PinCodeType) null);
                if (exlVar.m16459y() == 524) {
                    pkp.w(p6m.z(exlVar.m16459y(), rrp.w()), 1);
                    CompatBaseActivity<?> compatBaseActivityM8723N0 = FlashCallVerifyComponent.this.m8723N0();
                    int i = PinCodeVerifyActivityV2.Q0;
                    compatBaseActivityM8723N0.finish();
                    sg.bigo.live.login.b.K();
                } else if (exlVar.m16459y() == 420) {
                    SignupPwActivity.sj(FlashCallVerifyComponent.this.m8723N0());
                } else if (exlVar.m16459y() == 531) {
                    try {
                        sf3 sf3Var = new sf3();
                        String strM16460z = exlVar.m16460z();
                        if (strM16460z == null) {
                            strM16460z = "";
                        }
                        sf3Var.f(strM16460z);
                        if (sf3Var.v() != null) {
                            h0.i0(sf3Var, FlashCallVerifyComponent.this.m8723N0());
                        } else {
                            pkp.w(p6m.z(exlVar.m16459y(), FlashCallVerifyComponent.this.m8723N0()), 1);
                        }
                    } catch (Exception unused) {
                        hrp.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                        pkp.w(p6m.z(exlVar.m16459y(), FlashCallVerifyComponent.this.m8723N0()), 1);
                    }
                } else if (exlVar.m16459y() == 465) {
                    LoginCommonErrorDialogKt.z(FlashCallVerifyComponent.this.w0(), oqh.a(2131890654, new Object[0]));
                } else if (exlVar.m16459y() == 466) {
                    LoginCommonErrorDialogKt.z(FlashCallVerifyComponent.this.w0(), oqh.a(2131890653, new Object[0]));
                } else {
                    pkp.w(p6m.z(exlVar.m16459y(), FlashCallVerifyComponent.this.m8723N0()), 1);
                }
                FlashCallVerifyComponent.this.m8731V0();
                if (exlVar.m16459y() == 13 && Utils.L(rrp.w())) {
                    Bundle bundle = new Bundle();
                    bundle.putString("EXTRA", "PinCodeVerifyActivityV2:registerPhoneAndLoginWithPinCode");
                    sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
                }
            }
        });
        interfaceC3861u.mo8750Bj().w(y0(), new Function1<uw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.8

            /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$8$z */
            public static final class z implements wf3.a {

                /* renamed from: y */
                final /* synthetic */ uw2 f9635y;

                /* renamed from: z */
                final /* synthetic */ FlashCallVerifyComponent f9636z;

                z(FlashCallVerifyComponent flashCallVerifyComponent, uw2 uw2Var) {
                    this.f9636z = flashCallVerifyComponent;
                    this.f9635y = uw2Var;
                }

                public final void onCompleted() {
                }

                public final void onError(@NotNull Throwable th) {
                    Intrinsics.checkNotNullParameter(th, "e");
                    uw2 uw2Var = this.f9635y;
                    this.f9636z.m8729T0(uw2Var.m20970v(), uw2Var.m20973y(), uw2Var.m20971w(), uw2Var.m20974z());
                }

                public final void onSubscribe(@NotNull yio yioVar) {
                    Intrinsics.checkNotNullParameter(yioVar, "d");
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((uw2) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull uw2 uw2Var) {
                Intrinsics.checkNotNullParameter(uw2Var, "it");
                int i = AccountSwitcher.w;
                AccountSwitcher.c(uw2Var.m20970v(), -2, FlashCallVerifyComponent.this.m8723N0(), uw2Var.m20972x()).f(new z(FlashCallVerifyComponent.this, uw2Var));
            }
        });
        interfaceC3861u.mo8757j4().w(y0(), new Function1<Unit, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.9
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                FlashCallVerifyComponent.this.m8723N0().S0();
                PhoneVerifyChannelChooseActivity.z zVar = PhoneVerifyChannelChooseActivity.l0;
                CompatBaseActivity<?> compatBaseActivityM8723N0 = FlashCallVerifyComponent.this.m8723N0();
                PhoneVerifyParams phoneVerifyParamsM8724O0 = FlashCallVerifyComponent.this.m8724O0();
                StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.FLASHCALL;
                zVar.getClass();
                PhoneVerifyChannelChooseActivity.z.z(compatBaseActivityM8723N0, phoneVerifyParamsM8724O0, statValuePhonePageSource);
            }
        });
        interfaceC3861u.mo8772vd().w(y0(), new Function1<b39, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.10
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b39) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull b39 b39Var) {
                Intrinsics.checkNotNullParameter(b39Var, "it");
                FlashCallVerifyComponent.this.m8723N0().S0();
                FlashCallVerifyComponent.this.m8723N0().Ui(0, p6m.z(b39Var.m15582y(), FlashCallVerifyComponent.this.m8723N0()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                if (b39Var.m15583z()) {
                    FlashCallVerifyComponent.this.m8723N0().finish();
                }
            }
        });
        interfaceC3861u.mo8768s9().w(y0(), new Function1<tw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.11

            /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$11$z */
            public /* synthetic */ class z {

                /* renamed from: z */
                public static final /* synthetic */ int[] f9632z;

                static {
                    int[] iArr = new int[LoginOperationType.values().length];
                    try {
                        iArr[LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[LoginOperationType.OPERATION_FORGET_PW.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f9632z = iArr;
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((tw2) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull tw2 tw2Var) {
                Intrinsics.checkNotNullParameter(tw2Var, "it");
                if (FlashCallVerifyComponent.this.m8724O0().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE && FlashCallVerifyComponent.this.m8724O0().getOpType() != LoginOperationType.OPERATION_FORGET_PW) {
                    hrp.x("FlashCallVerifyComponent", "doCheckPinCodeAndSetPwd error unknown OpType:" + FlashCallVerifyComponent.this.m8724O0().getOpType());
                    FlashCallVerifyComponent.this.m8723N0().finish();
                    return;
                }
                sg.bigo.live.login.b.E("7", (PinCodeType) null);
                int i = z.f9632z[FlashCallVerifyComponent.this.m8724O0().getOpType().ordinal()];
                int i2 = i != 1 ? i != 2 ? 1 : 14 : 7;
                SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
                CompatBaseActivity<?> compatBaseActivityM8723N0 = FlashCallVerifyComponent.this.m8723N0();
                String phoneWithCountry = FlashCallVerifyComponent.this.m8724O0().getPhoneWithCountry();
                byte reportType = FlashCallVerifyComponent.this.m8724O0().getReportType();
                String strM20732y = tw2Var.m20732y();
                PhoneCallLogData phoneCallLogDataM20733z = tw2Var.m20733z();
                zVar.getClass();
                SimplifyPwSettingActivity.z.z(compatBaseActivityM8723N0, phoneWithCountry, reportType, i2, strM20732y, phoneCallLogDataM20733z);
                FlashCallVerifyComponent.this.m8723N0().finish();
            }
        });
        interfaceC3861u.mo8752La().w(y0(), new Function1<sw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.12

            /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$12$z */
            public static final class z implements wf3.a {

                /* renamed from: y */
                final /* synthetic */ sw2 f9633y;

                /* renamed from: z */
                final /* synthetic */ FlashCallVerifyComponent f9634z;

                z(FlashCallVerifyComponent flashCallVerifyComponent, sw2 sw2Var) {
                    this.f9634z = flashCallVerifyComponent;
                    this.f9633y = sw2Var;
                }

                public final void onCompleted() {
                }

                public final void onError(@NotNull Throwable th) {
                    Intrinsics.checkNotNullParameter(th, "e");
                    tjf.x("FlashCallVerifyComponent", "checkPinCode onOpFailed onError");
                    this.f9634z.m8728S0(this.f9633y);
                }

                public final void onSubscribe(@NotNull yio yioVar) {
                    Intrinsics.checkNotNullParameter(yioVar, "d");
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((sw2) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull sw2 sw2Var) {
                Intrinsics.checkNotNullParameter(sw2Var, "it");
                int i = AccountSwitcher.w;
                AccountSwitcher.c(sw2Var.m20464v(), -2, FlashCallVerifyComponent.this.m8723N0(), sw2Var.m20466x()).f(new z(FlashCallVerifyComponent.this, sw2Var));
            }
        });
    }
}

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

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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
            phoneCallLogData = (PhoneCallLogData) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$2;
            str = (String) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$1;
            flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$checkPinCodeForLogin$1.L$0;
            kotlin.u.y(obj);
        }
        long serverPhoneNum = flashCallVerifyViewModelImpl.f9658y.getServerPhoneNum();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        s23.w(serverPhoneNum, bytes, s2, PinCodeType.FLASH_CALL.getValue(), phoneCallLogData != null ? phoneCallLogData.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData != null ? (int) phoneCallLogData.getDuration() : 0, true, new C3854a(flashCallVerifyViewModelImpl, str, phoneCallLogData));
        return Unit.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: jk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8747jk(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
        FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1;
        short s3;
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
        PhoneCallLogData phoneCallLogData2;
        String str2 = str;
        if (continuationImpl instanceof FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) {
            flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 = (FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) continuationImpl;
            int i = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label;
            if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
                flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
            } else {
                flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1 = new FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1(this, continuationImpl);
            }
        }
        Object obj = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label;
        if (i2 == 0) {
            kotlin.u.y(obj);
            hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd pin:" + str2);
            x.z zVar = m.x.common.utils.network.x.z;
            flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$0 = this;
            flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$1 = str2;
            flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$2 = phoneCallLogData;
            s3 = s2;
            flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.S$0 = s3;
            flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.label = 1;
            zVar.getClass();
            if (x.z.y(flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            flashCallVerifyViewModelImpl = this;
            phoneCallLogData2 = phoneCallLogData;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            short s4 = flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.S$0;
            phoneCallLogData2 = (PhoneCallLogData) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$2;
            String str3 = (String) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$1;
            flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.L$0;
            kotlin.u.y(obj);
            s3 = s4;
            str2 = str3;
        }
        byte bZ = i9k.z(flashCallVerifyViewModelImpl.f9658y.getReportType());
        boolean z = bZ == 3;
        long serverPhoneNum = flashCallVerifyViewModelImpl.f9658y.getServerPhoneNum();
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        short s5 = s3;
        s23.v(serverPhoneNum, bytes, bZ, s5, PinCodeType.FLASH_CALL.getValue(), phoneCallLogData2 != null ? phoneCallLogData2.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData2 != null ? (int) phoneCallLogData2.getDuration() : 0, true, z, new C3856c(flashCallVerifyViewModelImpl, str2, phoneCallLogData2, s5));
        return Unit.z;
    }

    @Nullable
    /* renamed from: tk */
    public static PhoneCallLogData m8748tk(long j, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "callPhone");
        for (PhoneCallLogData phoneCallLogData : CollectionsKt.u0(PhoneCallControlUtils.m8799w(j), new C3859f())) {
            if (phoneCallLogData.getNumber().length() > 1 && StringsKt.e0(phoneCallLogData.getNumber(), "+", false)) {
                String strSubstring = phoneCallLogData.getNumber().substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                if (StringsKt.o(strSubstring, str, false)) {
                    String strSubstring2 = phoneCallLogData.getNumber().substring(1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    phoneCallLogData.setNumber(strSubstring2);
                    hrp.u("FlashCallVerifyViewModelImpl", "getInComingCallLogByTime match: " + phoneCallLogData);
                    enf enfVarY = enf.y();
                    enfVarY.o("call_log_number", phoneCallLogData.getNumber());
                    enfVarY.w(451);
                    return phoneCallLogData;
                }
            }
            if (StringsKt.o(phoneCallLogData.getNumber(), str, false)) {
                hrp.u("FlashCallVerifyViewModelImpl", "getInComingCallLogByTime match: " + phoneCallLogData);
                enf enfVarY2 = enf.y();
                enfVarY2.o("call_log_number", phoneCallLogData.getNumber());
                enfVarY2.w(451);
                return phoneCallLogData;
            }
        }
        enf enfVarY3 = enf.y();
        enfVarY3.o("call_log_number", (String) null);
        enfVarY3.w(451);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: zk */
    public final void m8749zk(long j, String str) {
        hrp.u("FlashCallVerifyViewModelImpl", "handleListenCallState flashcallPrefix:" + str + ", deniedPhonePermissions:" + PhoneCallControlUtils.m8800x());
        JobSupport jobSupport = this.f9651k;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        this.f9651k = kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$handleListenCallState$1(str, j, this, null), 3);
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: Bj */
    public final sg.bigo.arch.mvvm.w mo8750Bj() {
        return this.f9648h;
    }

    /* renamed from: Bk */
    public final void m8751Bk(int i) {
        this.f9653m = i;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: La */
    public final sg.bigo.arch.mvvm.w mo8752La() {
        return this.f9650j;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: R */
    public final sg.bigo.arch.mvvm.w mo8753R() {
        return this.f9655v;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: T5 */
    public final sg.bigo.arch.mvvm.w mo8754T5() {
        return this.f9644c;
    }

    /* renamed from: Xj */
    public final void m8755Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        boolean z = lhVar instanceof AbstractC3868z.x;
        byte reportType = 3;
        PhoneVerifyParams phoneVerifyParams = this.f9658y;
        if (z) {
            this.f9652l = ((AbstractC3868z.x) lhVar).m8829y();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = C3852y.f9659z[phoneVerifyParams.getOpType().ordinal()];
                if (i != 1 && i != 2) {
                    reportType = (i == 3 || i == 4) ? (byte) 2 : i != 5 ? (byte) 0 : (byte) 1;
                }
                if (phoneVerifyParams.getReportType() != -1) {
                    reportType = phoneVerifyParams.getReportType();
                }
                byte b = reportType;
                hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber LbsLet.getPinCode");
                ktd.v(b, PinCodeType.FLASH_CALL.getValue(), phoneVerifyParams.getServerPhoneNum(), new C3858e(this, jCurrentTimeMillis), false, false);
                return;
            } catch (YYServiceUnboundException unused) {
                return;
            }
        }
        if (lhVar instanceof AbstractC3868z.a) {
            AbstractC3868z.a aVar = (AbstractC3868z.a) lhVar;
            UserRegisterInfo userRegisterInfoM8822w = aVar.m8822w();
            HashMap<String, String> mapM8823x = aVar.m8823x();
            PhoneCallLogData phoneCallLogDataM8824y = aVar.m8824y();
            hrp.u("FlashCallVerifyViewModelImpl", "performRegWithPinReq");
            long j = userRegisterInfoM8822w.phoneNo;
            String str = userRegisterInfoM8822w.pinCode;
            Intrinsics.checkNotNullExpressionValue(str, "pinCode");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            s23.e(j, bytes, userRegisterInfoM8822w.forceRegister == 1, mapM8823x, userRegisterInfoM8822w.inviteCode, PinCodeType.FLASH_CALL.getValue(), phoneCallLogDataM8824y != null ? phoneCallLogDataM8824y.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogDataM8824y != null ? (int) phoneCallLogDataM8824y.getDuration() : 0, new C3860g(userRegisterInfoM8822w, this, phoneCallLogDataM8824y));
            return;
        }
        if (lhVar instanceof AbstractC3868z.u) {
            kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$onAction$1(this, lhVar, null), 3);
            return;
        }
        if (lhVar instanceof AbstractC3868z.z) {
            hrp.u("FlashCallVerifyViewModelImpl", "onAction: CheckCallLog");
            PhoneCallControlUtils.C3862z c3862z = new PhoneCallControlUtils.C3862z(false, "", -1);
            String strM8795z = InterfaceC3861u.z.m8795z();
            kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$onAction$2(this, c3862z, m8748tk(((AbstractC3868z.z) lhVar).m8834y(), strM8795z != null ? strM8795z : ""), lhVar, null), 3);
            return;
        }
        if (lhVar instanceof AbstractC3868z.b) {
            JobSupport jobSupport = this.f9651k;
            if (jobSupport != null) {
                jobSupport.a((CancellationException) null);
            }
            InterfaceC3861u.z.m8793x("");
            InterfaceC3861u.z.m8792w(0L);
            return;
        }
        if (!(lhVar instanceof AbstractC3868z.v)) {
            if (lhVar instanceof AbstractC3868z.w) {
                emit(this.f9654u, Unit.z);
                return;
            } else {
                if (lhVar instanceof AbstractC3868z.y) {
                    kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$onAction$3(this, lhVar, null), 3);
                    return;
                }
                return;
            }
        }
        AbstractC3868z.v vVar = (AbstractC3868z.v) lhVar;
        hrp.u("FlashCallVerifyViewModelImpl", "onAction: ListenFlashCall validTime:" + vVar.m8828y());
        if (vVar.m8828y() > 1) {
            m8749zk(InterfaceC3861u.z.m8794y(), InterfaceC3861u.z.m8795z());
        } else {
            e9(new AbstractC3868z.z(InterfaceC3861u.z.m8794y(), false));
        }
        enf enfVarY = enf.y();
        enfVarY.o("is_listen", String.valueOf(vVar.m8828y() > 1));
        enfVarY.o("flashcall_prefix", String.valueOf(InterfaceC3861u.z.m8794y()));
        enfVarY.o("mobile_num", String.valueOf(phoneVerifyParams.getServerPhoneNum()));
        enfVarY.w(448);
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: bb */
    public final sg.bigo.arch.mvvm.w mo8756bb() {
        return this.f9645d;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: j4 */
    public final sg.bigo.arch.mvvm.w mo8757j4() {
        return this.f9654u;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: j7 */
    public final sg.bigo.arch.mvvm.w mo8758j7() {
        return this.f9647g;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /* renamed from: kk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m8759kk(@NotNull String str, @Nullable PhoneCallLogData phoneCallLogData, @NotNull ContinuationImpl continuationImpl) {
        FlashCallVerifyViewModelImpl$doRegCheckPinCode$1 flashCallVerifyViewModelImpl$doRegCheckPinCode$1;
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl;
        String str2;
        PhoneCallLogData phoneCallLogData2;
        if (continuationImpl instanceof FlashCallVerifyViewModelImpl$doRegCheckPinCode$1) {
            flashCallVerifyViewModelImpl$doRegCheckPinCode$1 = (FlashCallVerifyViewModelImpl$doRegCheckPinCode$1) continuationImpl;
            int i = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label;
            if ((i & ViewTypeContract.ITEM_VIEW_TYPE_FOOTER) != 0) {
                flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label = i - ViewTypeContract.ITEM_VIEW_TYPE_FOOTER;
            } else {
                flashCallVerifyViewModelImpl$doRegCheckPinCode$1 = new FlashCallVerifyViewModelImpl$doRegCheckPinCode$1(this, continuationImpl);
            }
        }
        Object obj = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label;
        if (i2 == 0) {
            kotlin.u.y(obj);
            hrp.u("FlashCallVerifyViewModelImpl", "doRegCheckPinCode pinCodeStr:" + str);
            x.z zVar = m.x.common.utils.network.x.z;
            flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$0 = this;
            flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$1 = str;
            flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$2 = phoneCallLogData;
            flashCallVerifyViewModelImpl$doRegCheckPinCode$1.label = 1;
            zVar.getClass();
            if (x.z.y(flashCallVerifyViewModelImpl$doRegCheckPinCode$1) == coroutineSingletons) {
                return coroutineSingletons;
            }
            flashCallVerifyViewModelImpl = this;
            str2 = str;
            phoneCallLogData2 = phoneCallLogData;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            phoneCallLogData2 = (PhoneCallLogData) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$2;
            String str3 = (String) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$1;
            flashCallVerifyViewModelImpl = (FlashCallVerifyViewModelImpl) flashCallVerifyViewModelImpl$doRegCheckPinCode$1.L$0;
            kotlin.u.y(obj);
            str2 = str3;
        }
        try {
            PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f9658y;
            ktd.y(MakeCommonException.ERROR_CODE_OTHER, phoneVerifyParams.getServerPhoneNum(), 0, phoneVerifyParams.getReportType() == -1 ? (byte) 1 : phoneVerifyParams.getReportType(), PinCodeType.FLASH_CALL.getValue(), str2, phoneCallLogData2 != null ? phoneCallLogData2.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData2 != null ? (int) phoneCallLogData2.getDuration() : 0, new C3857d(flashCallVerifyViewModelImpl, str2, phoneCallLogData2));
        } catch (YYServiceUnboundException unused) {
        }
        return Unit.z;
    }

    @NotNull
    /* renamed from: lk */
    public final sg.bigo.arch.mvvm.w<sw2> m8760lk() {
        return this.f9650j;
    }

    @NotNull
    /* renamed from: mk */
    public final sg.bigo.arch.mvvm.w<tw2> m8761mk() {
        return this.f9649i;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: n0 */
    public final sg.bigo.arch.mvvm.w mo8762n0() {
        return this.f9656w;
    }

    @NotNull
    /* renamed from: nk */
    public final sg.bigo.arch.mvvm.w<uw2> m8763nk() {
        return this.f9648h;
    }

    @NotNull
    /* renamed from: ok */
    public final sg.bigo.arch.mvvm.w<Unit> m8764ok() {
        return this.f9657x;
    }

    public final void onCleared() {
        super.onCleared();
        JobSupport jobSupport = this.f9651k;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
    }

    /* renamed from: pk */
    public final long m8765pk() {
        return this.f9652l;
    }

    @NotNull
    /* renamed from: qk */
    public final sg.bigo.arch.mvvm.w<s29> m8766qk() {
        return this.f9655v;
    }

    @NotNull
    /* renamed from: rk */
    public final sg.bigo.arch.mvvm.w<Unit> m8767rk() {
        return this.f9656w;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: s9 */
    public final sg.bigo.arch.mvvm.w mo8768s9() {
        return this.f9649i;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: sc */
    public final sg.bigo.arch.mvvm.w mo8769sc() {
        return this.f9646f;
    }

    /* renamed from: sk */
    public final int m8770sk() {
        return this.f9653m;
    }

    @NotNull
    /* renamed from: uk */
    public final sg.bigo.arch.mvvm.w<axl> m8771uk() {
        return this.f9645d;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: vd */
    public final sg.bigo.arch.mvvm.w mo8772vd() {
        return this.f9643b;
    }

    @NotNull
    /* renamed from: vk */
    public final sg.bigo.arch.mvvm.w<bxl> m8773vk() {
        return this.f9644c;
    }

    @Override // sg.bigo.flashcall.InterfaceC3861u
    /* renamed from: wh */
    public final sg.bigo.arch.mvvm.w mo8774wh() {
        return this.f9657x;
    }

    @NotNull
    /* renamed from: wk */
    public final sg.bigo.arch.mvvm.w<exl> m8775wk() {
        return this.f9647g;
    }

    @NotNull
    /* renamed from: xk */
    public final sg.bigo.arch.mvvm.w<fxl> m8776xk() {
        return this.f9646f;
    }

    @NotNull
    /* renamed from: yk */
    public final PhoneVerifyParams m8777yk() {
        return this.f9658y;
    }
}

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
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f14342x;
                uplinkSmsSendDialog.getContext();
                if (boh.z()) {
                    enf.y().w(487);
                    FragmentActivity activity = uplinkSmsSendDialog.getActivity();
                    if (activity == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(activity);
                    if (uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo14822dj() == 0 || uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo14814Bh().length() == 0) {
                        uplinkSmsSendDialog.dismissAllowingStateLoss();
                        return;
                    }
                    UplinkSmsVerifyDialog.C5361z c5361z = UplinkSmsVerifyDialog.Companion;
                    UplinkSmsVerifyData uplinkSmsVerifyData = new UplinkSmsVerifyData(uplinkSmsSendDialog.getParams(), uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo14822dj(), uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo14814Bh());
                    c5361z.getClass();
                    UplinkSmsVerifyDialog.C5361z.m14770z(activity, uplinkSmsVerifyData);
                    uplinkSmsSendDialog.dismissAllowingStateLoss();
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n231#2,17:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$x */
    public static final class ViewOnClickListenerC5349x implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f14345x;

        /* renamed from: y */
        final /* synthetic */ long f14346y;

        /* renamed from: z */
        final /* synthetic */ View f14347z;

        public ViewOnClickListenerC5349x(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f14347z = view;
            this.f14346y = j;
            this.f14345x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f14347z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f14346y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f14345x;
                uplinkSmsSendDialog.getContext();
                if (boh.z() && !uplinkSmsSendDialog.checkIsLoadingAndToast()) {
                    if (!(uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED)) {
                        enf.y().w(485);
                    } else if (uplinkSmsSendDialog.getParams().isInOtherPage()) {
                        enf.y().w(497);
                    } else {
                        enf.y().w(490);
                    }
                    uplinkSmsSendDialog.getUplinkSmsSendViewModel().e9(new AbstractC5376y.z(!uplinkSmsSendDialog.getParams().isInOtherPage()));
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n228#2,2:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$y */
    public static final class ViewOnClickListenerC5350y implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f14348x;

        /* renamed from: y */
        final /* synthetic */ long f14349y;

        /* renamed from: z */
        final /* synthetic */ View f14350z;

        public ViewOnClickListenerC5350y(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f14350z = view;
            this.f14349y = j;
            this.f14348x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f14350z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f14349y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                this.f14348x.dismissAllowingStateLoss();
            }
        }
    }

    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$z */
    public static final class C5351z {
        public C5351z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        /* renamed from: z */
        public static void m14764z(@NotNull Activity activity, @NotNull UplinkSmsSendParams uplinkSmsSendParams) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(uplinkSmsSendParams, "data");
            hrp.u(UplinkSmsSendDialog.TAG, "show");
            UplinkSmsSendDialog uplinkSmsSendDialog = new UplinkSmsSendDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("params_data", uplinkSmsSendParams);
            uplinkSmsSendDialog.setArguments(bundle);
            uplinkSmsSendDialog.show(activity instanceof CompatBaseActivity ? (CompatBaseActivity) activity : null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean checkIsLoadingAndToast() {
        boolean z = getBinding().f19203x.z() || getBinding().f19204y.z();
        if (z) {
            pkp.w(oqh.a(2131886971, new Object[0]), 0);
        }
        return z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getPinFailed525Handle(r8q r8qVar) {
        CompatBaseActivity activity = getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
        if (compatBaseActivity == null) {
            return;
        }
        dismissAllowingStateLoss();
        pkp.w(p6m.z(r8qVar.m19993z(), getContext()), 0);
        if (!r8qVar.m19992y()) {
            compatBaseActivity.setResult(-1);
            compatBaseActivity.finish();
            return;
        }
        PhoneVerifyChannelChooseActivity.z zVar = PhoneVerifyChannelChooseActivity.l0;
        PhoneVerifyParams phoneVerifyParams = getParams().getPhoneVerifyParams();
        StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.UPLINK;
        zVar.getClass();
        PhoneVerifyChannelChooseActivity.z.z(compatBaseActivity, phoneVerifyParams, statValuePhonePageSource);
    }

    private final void initVM() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            dismissAllowingStateLoss();
        } else {
            UplinkSmsSendParams params = getParams();
            Intrinsics.checkNotNullParameter(activity, "viewModelStoreOwner");
            Intrinsics.checkNotNullParameter(params, "params");
            C5373v c5373vZ = new q(activity, new C5374w()).z(C5373v.class);
            C5373v c5373v = c5373vZ;
            c5373v.getClass();
            Intrinsics.checkNotNullParameter(params, "<set-?>");
            c5373v.f14387y = params;
            setUplinkSmsSendViewModel(c5373vZ);
            setUplinkSmsConfigManagerViewModel((x8q) sg.bigo.arch.mvvm.u.x(activity, x8q.class, (q.y) null));
        }
        getUplinkSmsSendViewModel().mo14824y5().w(this, new Function1<Boolean, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsSendDialog.initVM.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.z;
            }

            public final void invoke(boolean z) {
                if (z) {
                    UplinkSmsSendDialog.this.getBinding().f19203x.y();
                } else {
                    UplinkSmsSendDialog.this.getBinding().f19204y.y();
                }
            }
        });
        getUplinkSmsSendViewModel().mo14823n0().w(this, new C53442());
        getUplinkSmsSendViewModel().mo14817R().w(this, new Function1<r8q, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsSendDialog.initVM.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((r8q) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull final r8q r8qVar) {
                Intrinsics.checkNotNullParameter(r8qVar, "it");
                CompatBaseActivity activity2 = UplinkSmsSendDialog.this.getActivity();
                CompatBaseActivity compatBaseActivity = activity2 instanceof CompatBaseActivity ? activity2 : null;
                if (compatBaseActivity == null) {
                    return;
                }
                enf enfVarY = enf.y();
                enfVarY.o("fail_reason", String.valueOf(r8qVar.m19993z()));
                enfVarY.w(507);
                if (r8qVar.m19992y()) {
                    UplinkSmsSendDialog.this.getBinding().f19203x.x();
                } else {
                    UplinkSmsSendDialog.this.getBinding().f19204y.x();
                }
                int iM19993z = r8qVar.m19993z();
                if (iM19993z == 409) {
                    compatBaseActivity.Qi(0, 2131893114, (MaterialDialog.a) null);
                    return;
                }
                if (iM19993z == 522) {
                    String strA = oqh.a(2131891370, new Object[]{UplinkSmsSendDialog.this.getParams().getPhoneWithCountry()});
                    Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                    pkp.w(strA, 1);
                } else if (iM19993z != 525) {
                    String strZ = p6m.z(r8qVar.m19993z(), compatBaseActivity);
                    Intrinsics.checkNotNullExpressionValue(strZ, "error2String(...)");
                    compatBaseActivity.Ui(0, strZ, (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                } else {
                    PinCodeType pinCodeType = PinCodeType.UPLINK_SMS;
                    PhoneVerifyParams phoneVerifyParams = UplinkSmsSendDialog.this.getParams().getPhoneVerifyParams();
                    final UplinkSmsSendDialog uplinkSmsSendDialog = UplinkSmsSendDialog.this;
                    LoginHelperKt.a(new Function0<Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsSendDialog.initVM.3.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        public /* bridge */ /* synthetic */ Object invoke() {
                            m24755invoke();
                            return Unit.z;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m24755invoke() {
                            uplinkSmsSendDialog.getPinFailed525Handle(r8qVar);
                        }
                    }, compatBaseActivity, phoneVerifyParams, pinCodeType);
                }
            }
        });
    }

    private final void initView() {
        kod binding = getBinding();
        if (getUplinkSmsConfigManagerViewModel().Wj()) {
            getUplinkSmsConfigManagerViewModel().Xj();
            TextView textView = binding.f19199f;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTryOtherMethod");
            textView.setVisibility(8);
        } else {
            TextView textView2 = binding.f19199f;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvTryOtherMethod");
            textView2.setVisibility(0);
        }
        CommonLoadingViewV4 commonLoadingViewV4 = binding.f19204y;
        Intrinsics.checkNotNullExpressionValue(commonLoadingViewV4, "btnOther");
        commonLoadingViewV4.setVisibility(getParams().isInOtherPage() ? 8 : 0);
        ImageView imageView = binding.f19201v;
        Intrinsics.checkNotNullExpressionValue(imageView, "ivClose");
        imageView.setOnClickListener(new ViewOnClickListenerC5350y(imageView, 1200L, this));
        CommonLoadingViewV4 commonLoadingViewV42 = binding.f19203x;
        Intrinsics.checkNotNullExpressionValue(commonLoadingViewV42, "btnSend");
        commonLoadingViewV42.setOnClickListener(new ViewOnClickListenerC5349x(commonLoadingViewV42, 1200L, this));
        ConstraintLayout constraintLayout = binding.f19202w;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "btnSent");
        constraintLayout.setOnClickListener(new ViewOnClickListenerC5348w(constraintLayout, 1200L, this));
        CommonLoadingViewV4 commonLoadingViewV43 = binding.f19204y;
        Intrinsics.checkNotNullExpressionValue(commonLoadingViewV43, "btnOther");
        commonLoadingViewV43.setOnClickListener(new ViewOnClickListenerC5347v(commonLoadingViewV43, 1200L, this));
        TextView textView3 = binding.f19199f;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvTryOtherMethod");
        textView3.setOnClickListener(new ViewOnClickListenerC5346u(textView3, 1200L, this));
        switchState$default(this, null, 1, null);
    }

    private final void initWindow() {
        int i = Build.VERSION.SDK_INT;
        View decorView = ((LiveBaseDialog) this).mWindow.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        ((LiveBaseDialog) this).mWindow.addFlags(ViewTypeContract.ITEM_VIEW_TYPE_FOOTER);
        ((LiveBaseDialog) this).mWindow.setStatusBarColor(0);
        ((LiveBaseDialog) this).mWindow.setNavigationBarColor(oqh.z(2131101555));
        if (i >= 29) {
            ((LiveBaseDialog) this).mWindow.setNavigationBarContrastEnforced(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendSms(q8q q8qVar) {
        try {
            Uri uri = Uri.parse("smsto:" + q8qVar.m19693y());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            hrp.u(TAG, "sendSms " + q8qVar.m19693y() + ", body: " + q8qVar.m19692x());
            Intent intent = new Intent("android.intent.action.SENDTO", uri);
            intent.putExtra("sms_body", String.valueOf(q8qVar.m19692x()));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
            this.isOnceGotoSms = true;
        } catch (Throwable th) {
            hrp.x(TAG, "send sms:" + q8qVar.m19693y() + ", body: " + q8qVar.m19692x() + "," + th);
            this.isOnceGotoSms = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchState(UplinkSmsSendDialogState uplinkSmsSendDialogState) {
        getParams().setUplinkState(uplinkSmsSendDialogState);
        UplinkSmsSendDialogState uplinkState = getParams().getUplinkState();
        if (uplinkState instanceof UplinkSmsSendDialogState.SEND) {
            CommonLoadingViewV4 commonLoadingViewV4 = getBinding().f19203x;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV4, "btnSend");
            commonLoadingViewV4.setVisibility(0);
            getBinding().f19203x.setMainText(oqh.a(2131894197, new Object[0]));
            ConstraintLayout constraintLayout = getBinding().f19202w;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "btnSent");
            constraintLayout.setVisibility(8);
            CommonLoadingViewV4 commonLoadingViewV42 = getBinding().f19204y;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV42, "btnOther");
            commonLoadingViewV42.setVisibility(0);
            TextView textView = getBinding().f19198d;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            textView.setVisibility(8);
            getBinding().f19197c.setText(oqh.a(2131894195, new Object[0]));
            TextView textView2 = getBinding().f19196b;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvHint");
            textView2.setVisibility(0);
        } else if (uplinkState instanceof UplinkSmsSendDialogState.SENT) {
            CommonLoadingViewV4 commonLoadingViewV43 = getBinding().f19203x;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV43, "btnSend");
            commonLoadingViewV43.setVisibility(8);
            ConstraintLayout constraintLayout2 = getBinding().f19202w;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "btnSent");
            constraintLayout2.setVisibility(0);
            CommonLoadingViewV4 commonLoadingViewV44 = getBinding().f19204y;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV44, "btnOther");
            commonLoadingViewV44.setVisibility(0);
            TextView textView3 = getBinding().f19198d;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvTitle");
            textView3.setVisibility(8);
            getBinding().f19197c.setText(oqh.a(2131894195, new Object[0]));
            TextView textView4 = getBinding().f19196b;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvHint");
            textView4.setVisibility(0);
        } else if (uplinkState instanceof UplinkSmsSendDialogState.FAILED) {
            CommonLoadingViewV4 commonLoadingViewV45 = getBinding().f19203x;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV45, "btnSend");
            commonLoadingViewV45.setVisibility(0);
            getBinding().f19203x.setMainText(oqh.a(2131894199, new Object[0]));
            ConstraintLayout constraintLayout3 = getBinding().f19202w;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "btnSent");
            constraintLayout3.setVisibility(8);
            CommonLoadingViewV4 commonLoadingViewV46 = getBinding().f19204y;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV46, "btnOther");
            commonLoadingViewV46.setVisibility(!getParams().isInOtherPage() ? 0 : 8);
            TextView textView5 = getBinding().f19198d;
            Intrinsics.checkNotNullExpressionValue(textView5, "tvTitle");
            textView5.setVisibility(8);
            UplinkSmsSendDialogState.FAILED uplinkState2 = getParams().getUplinkState();
            UplinkSmsSendDialogState.FAILED failed = uplinkState2 instanceof UplinkSmsSendDialogState.FAILED ? uplinkState2 : null;
            int code = failed != null ? failed.getCode() : 500;
            if (code != 500) {
                getBinding().f19197c.setText(p6m.z(code, getContext()));
            } else {
                getBinding().f19197c.setText(oqh.a(2131894207, new Object[0]));
            }
            TextView textView6 = getBinding().f19196b;
            Intrinsics.checkNotNullExpressionValue(textView6, "tvHint");
            textView6.setVisibility(8);
        }
        getBinding().f19200u.invalidate();
    }

    static /* synthetic */ void switchState$default(UplinkSmsSendDialog uplinkSmsSendDialog, UplinkSmsSendDialogState uplinkSmsSendDialogState, int i, Object obj) {
        if ((i & 1) != 0) {
            uplinkSmsSendDialogState = uplinkSmsSendDialog.getParams().getUplinkState();
        }
        uplinkSmsSendDialog.switchState(uplinkSmsSendDialogState);
    }

    @NotNull
    protected bgr binding() {
        kod kodVarInflate = kod.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(kodVarInflate, "inflate(...)");
        ConstraintLayout constraintLayout = kodVarInflate.f19200u;
        g96 g96Var = new g96();
        g96Var.d(zl5.x(20));
        g96Var.f(oqh.z(2131101579));
        constraintLayout.setBackground(g96Var.w());
        g96 g96Var2 = new g96();
        float f = 22;
        g96Var2.d(zl5.x(f));
        g96Var2.f(oqh.z(2131099884));
        g96Var2.b(oqh.z(2131099888));
        kodVarInflate.f19203x.setBackground(g96Var2.w());
        g96 g96Var3 = new g96();
        g96Var3.d(zl5.x(f));
        g96Var3.f(oqh.z(2131099884));
        g96Var3.b(oqh.z(2131099888));
        kodVarInflate.f19202w.setBackground(g96Var3.w());
        g96 g96Var4 = new g96();
        g96Var4.d(zl5.x(f));
        g96Var4.h(zl5.x(1), oqh.z(2131100510));
        g96Var4.c(oqh.z(2131100514));
        kodVarInflate.f19204y.setBackground(g96Var4.w());
        setBinding(kodVarInflate);
        return getBinding();
    }

    @NotNull
    public final kod getBinding() {
        kod kodVar = this.binding;
        if (kodVar != null) {
            return kodVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public boolean getCanceledOnTouchOutside() {
        return false;
    }

    public int getDialogHeight() {
        return -2;
    }

    public int getDialogWidth() {
        int i = DisplayUtilsKt.y;
        return c8m.u().widthPixels - zl5.x(64);
    }

    protected float getDimAnount() {
        return 0.3f;
    }

    public int getGravity() {
        return 17;
    }

    public int getLayoutID() {
        return 1845755905;
    }

    @NotNull
    public final UplinkSmsSendParams getParams() {
        UplinkSmsSendParams uplinkSmsSendParams = this.params;
        if (uplinkSmsSendParams != null) {
            return uplinkSmsSendParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @NotNull
    public final x8q getUplinkSmsConfigManagerViewModel() {
        x8q x8qVar = this.uplinkSmsConfigManagerViewModel;
        if (x8qVar != null) {
            return x8qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uplinkSmsConfigManagerViewModel");
        return null;
    }

    @NotNull
    public final z8q getUplinkSmsSendViewModel() {
        z8q z8qVar = this.uplinkSmsSendViewModel;
        if (z8qVar != null) {
            return z8qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uplinkSmsSendViewModel");
        return null;
    }

    public final boolean isOnceGotoSms() {
        return this.isOnceGotoSms;
    }

    public void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
            return;
        }
        Bundle arguments = getArguments();
        UplinkSmsSendParams uplinkSmsSendParams = arguments != null ? (UplinkSmsSendParams) arguments.getParcelable("params_data") : null;
        hrp.u(TAG, "onCreate geteData: data:" + uplinkSmsSendParams);
        if (uplinkSmsSendParams == null) {
            dismiss();
        } else {
            setParams(uplinkSmsSendParams);
        }
    }

    public void onDestroy() {
        hrp.u(TAG, "onDestroy");
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    @SuppressLint({"SetTextI18n"})
    protected void onDialogCreated(@Nullable Bundle bundle) {
        hrp.u(TAG, "onDialogCreated " + bundle);
        new LoginStateObserver(this, this);
        initWindow();
        initVM();
        initView();
        if (getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
            return;
        }
        enf enfVarY = enf.y();
        enfVarY.o("code_verification_src", String.valueOf(getParams().getOpType().toCodeVerificationSrc()));
        enfVarY.w(484);
    }

    public void onLoginStateChanged(int i) {
        dismissAllowingStateLoss();
    }

    public void onResume() {
        super.onResume();
        if (this.isOnceGotoSms) {
            this.isOnceGotoSms = false;
            enf.y().w(512);
        }
    }

    public final void setBinding(@NotNull kod kodVar) {
        Intrinsics.checkNotNullParameter(kodVar, "<set-?>");
        this.binding = kodVar;
    }

    public final void setOnceGotoSms(boolean z) {
        this.isOnceGotoSms = z;
    }

    public final void setParams(@NotNull UplinkSmsSendParams uplinkSmsSendParams) {
        Intrinsics.checkNotNullParameter(uplinkSmsSendParams, "<set-?>");
        this.params = uplinkSmsSendParams;
    }

    public final void setUplinkSmsConfigManagerViewModel(@NotNull x8q x8qVar) {
        Intrinsics.checkNotNullParameter(x8qVar, "<set-?>");
        this.uplinkSmsConfigManagerViewModel = x8qVar;
    }

    public final void setUplinkSmsSendViewModel(@NotNull z8q z8qVar) {
        Intrinsics.checkNotNullParameter(z8qVar, "<set-?>");
        this.uplinkSmsSendViewModel = z8qVar;
    }

    public void show(@Nullable CompatBaseActivity<?> compatBaseActivity) {
        hrp.u(TAG, "show");
        super.show(compatBaseActivity);
    }

    @NotNull
    protected String tag() {
        return TAG;
    }
}

~~~

## sg/bigo/uplinksms/UplinkSmsVerifyDialog.java

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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
                        SimplifyPwSettingActivity.z.v(SimplifyPwSettingActivity.l0, activity2, UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry(), PinCodeType.PIN_CODE.getValue());
                    }
                    sg.bigo.core.eventbus.z.y().w((Bundle) null, "bind_phone_success");
                    return;
                }
                if (i2 == 4) {
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    UplinkSmsVerifyDialog.this.doLoginForward();
                    sg.bigo.live.login.b.J(false);
                    sg.bigo.live.login.b.E("2", (PinCodeType) null);
                    sg.bigo.live.login.b.H();
                    return;
                }
                sg.bigo.live.login.b.J(false);
                sg.bigo.live.login.b.E("10", (PinCodeType) null);
                if (UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE) {
                    sg.bigo.live.login.b.H();
                    return;
                }
                SimplifyPwSettingActivity.z zVar2 = SimplifyPwSettingActivity.l0;
                String phoneWithCountry2 = UplinkSmsVerifyDialog.this.getParams().getSendParams().getPhoneWithCountry();
                byte businessType2 = UplinkSmsVerifyDialog.this.getParams().getSendParams().getBusinessType();
                String strValueOf2 = String.valueOf(UplinkSmsVerifyDialog.this.getParams().getInBoundCode());
                int value2 = PinCodeType.UPLINK_SMS.getValue();
                zVar2.getClass();
                SimplifyPwSettingActivity.z.w(activity2, phoneWithCountry2, businessType2, 7, strValueOf2, value2, (PhoneCallLogData) null, (byte[]) null);
                UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
            }
        });
        getUplinkSmsVerifyViewModel().mo14786m9().w(this, new Function1<o8q, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.2

            /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$initVM$2$z */
            public static final class z implements AccountDeletingDialog.y {

                /* renamed from: z */
                final /* synthetic */ UplinkSmsVerifyDialog f14352z;

                z(UplinkSmsVerifyDialog uplinkSmsVerifyDialog) {
                    this.f14352z = uplinkSmsVerifyDialog;
                }

                /* renamed from: z */
                public final void m14768z() {
                    this.f14352z.getUplinkSmsVerifyViewModel().e9(new AbstractC5376y.w((short) 64));
                }
            }

            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((o8q) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull o8q o8qVar) {
                FragmentManager supportFragmentManager;
                Intrinsics.checkNotNullParameter(o8qVar, "it");
                hrp.u(UplinkSmsVerifyDialog.TAG, ": checkPinFailed code:" + o8qVar.m19004z() + " ");
                UplinkSmsVerifyDialog.this.setLastCheckPinFailedCode(o8qVar.m19004z());
                if (o8qVar.m19004z() == 521 || o8qVar.m19004z() == 524 || o8qVar.m19004z() == 2 || o8qVar.m19004z() == 5 || o8qVar.m19004z() == 13 || o8qVar.m19004z() == 11) {
                    return;
                }
                UplinkSmsVerifyDialog.this.reportCheckFailed(o8qVar.m19004z(), o8qVar.m19002x());
                int iM19004z = o8qVar.m19004z();
                if (iM19004z == 409) {
                    String strA = oqh.a(2131893114, new Object[0]);
                    CompatBaseActivity activity2 = UplinkSmsVerifyDialog.this.getActivity();
                    CompatBaseActivity compatBaseActivity = activity2 instanceof CompatBaseActivity ? activity2 : null;
                    if (compatBaseActivity != null) {
                        compatBaseActivity.Ui(0, strA, (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                    }
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    return;
                }
                if (iM19004z == 426) {
                    FragmentActivity activity3 = UplinkSmsVerifyDialog.this.getActivity();
                    if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                        return;
                    }
                    UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
                    AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
                    String strM19003y = o8qVar.m19003y();
                    z zVar2 = new z(uplinkSmsVerifyDialog);
                    zVar.getClass();
                    AccountDeletingDialog.z.z(supportFragmentManager, strM19003y, "1", zVar2);
                    return;
                }
                if (iM19004z == 465) {
                    LoginCommonErrorDialogKt.z(UplinkSmsVerifyDialog.this.getActivity(), c8m.d(2131890654));
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    return;
                }
                if (iM19004z == 466) {
                    LoginCommonErrorDialogKt.z(UplinkSmsVerifyDialog.this.getActivity(), c8m.d(2131890653));
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    return;
                }
                FragmentActivity activity4 = UplinkSmsVerifyDialog.this.getActivity();
                if (activity4 != null) {
                    UplinkSmsVerifyDialog uplinkSmsVerifyDialog2 = UplinkSmsVerifyDialog.this;
                    UplinkSmsSendParams uplinkSmsSendParamsCopy$default = UplinkSmsSendParams.copy$default(uplinkSmsVerifyDialog2.getParams().getSendParams(), (UplinkSmsSendDialogSource) null, (UplinkSmsSendDialogState) null, (PhoneVerifyParams) null, 7, (Object) null);
                    uplinkSmsSendParamsCopy$default.setUplinkState(new UplinkSmsSendDialogState.FAILED(o8qVar.m19004z()));
                    UplinkSmsSendDialog.Companion.getClass();
                    UplinkSmsSendDialog.C5351z.m14764z(activity4, uplinkSmsSendParamsCopy$default);
                    uplinkSmsVerifyDialog2.dismissAllowingStateLoss();
                }
            }
        });
        getUplinkSmsVerifyViewModel().mo14787x1().w(this, new Function1<String, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.3
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull String str) {
                Intrinsics.checkNotNullParameter(str, "it");
                CompatBaseActivity activity2 = UplinkSmsVerifyDialog.this.getActivity();
                CompatBaseActivity compatBaseActivity = activity2 instanceof CompatBaseActivity ? activity2 : null;
                if (compatBaseActivity != null) {
                    compatBaseActivity.Ui(0, str, (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                }
            }
        });
        getUplinkSmsVerifyViewModel().mo14785k9().w(this, new Function1<gxl, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.4
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((gxl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull gxl gxlVar) {
                Intrinsics.checkNotNullParameter(gxlVar, "it");
                UplinkSmsVerifyDialog.this.regetCookieFailed(gxlVar);
            }
        });
        getUplinkSmsVerifyViewModel().mo14778dc().w(this, new Function1<lw3, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.5
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((lw3) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull lw3 lw3Var) {
                Intrinsics.checkNotNullParameter(lw3Var, "data");
                if (!lw3Var.m18475z()) {
                    FragmentActivity activity2 = UplinkSmsVerifyDialog.this.getActivity();
                    if (activity2 != null) {
                        UplinkSmsSendParams uplinkSmsSendParamsCopy$default = UplinkSmsSendParams.copy$default(UplinkSmsVerifyDialog.this.getParams().getSendParams(), (UplinkSmsSendDialogSource) null, (UplinkSmsSendDialogState) null, (PhoneVerifyParams) null, 7, (Object) null);
                        uplinkSmsSendParamsCopy$default.setUplinkState(new UplinkSmsSendDialogState.FAILED(0, 1, (DefaultConstructorMarker) null));
                        UplinkSmsSendDialog.Companion.getClass();
                        UplinkSmsSendDialog.C5351z.m14764z(activity2, uplinkSmsSendParamsCopy$default);
                    }
                    UplinkSmsVerifyDialog.reportCheckFailed$default(UplinkSmsVerifyDialog.this, 0, lw3Var.m18474y(), 1, null);
                }
                UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
            }
        });
        getUplinkSmsVerifyViewModel().mo14773Fd().w(this, new Function1<Integer, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.z;
            }

            public final void invoke(int i) {
                UplinkSmsVerifyDialog.this.getBinding().f19714w.setText(oqh.a(2131894211, new Object[]{Integer.valueOf(i)}));
            }
        });
    }

    private final void initView() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), 1845559296);
        Intrinsics.checkNotNull(animationLoadAnimation, "null cannot be cast to non-null type android.view.animation.RotateAnimation");
        getBinding().f19715x.startAnimation((RotateAnimation) animationLoadAnimation);
    }

    private final void initWindow() {
        int i = Build.VERSION.SDK_INT;
        View decorView = ((LiveBaseDialog) this).mWindow.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        ((LiveBaseDialog) this).mWindow.addFlags(ViewTypeContract.ITEM_VIEW_TYPE_FOOTER);
        ((LiveBaseDialog) this).mWindow.setStatusBarColor(0);
        ((LiveBaseDialog) this).mWindow.setNavigationBarColor(oqh.z(2131101555));
        if (i >= 29) {
            ((LiveBaseDialog) this).mWindow.setNavigationBarContrastEnforced(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onOpFailed$lambda$6(UplinkSmsVerifyDialog uplinkSmsVerifyDialog, MaterialDialog materialDialog, DialogAction dialogAction) {
        Intrinsics.checkNotNullParameter(uplinkSmsVerifyDialog, "this$0");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogAction, "which");
        sg.bigo.live.login.b.N(enf.y().x(), uplinkSmsVerifyDialog.getActivity());
        FragmentActivity activity = uplinkSmsVerifyDialog.getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void regetCookieFailed(final gxl gxlVar) {
        sg.bigo.live.login.b.D("10", (PinCodeType) null);
        CompatBaseActivity activity = getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
        if (compatBaseActivity == null || compatBaseActivity.isFinishing()) {
            return;
        }
        int i = AccountSwitcher.w;
        wf3 wf3VarC = AccountSwitcher.c(gxlVar.m17035z(), -2, compatBaseActivity, gxlVar.m17034y());
        b9q b9qVar = new b9q();
        final Function1<Throwable, Unit> function1 = new Function1<Throwable, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.regetCookieFailed.2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return Unit.z;
            }

            public final void invoke(Throwable th) {
                hrp.u(UplinkSmsVerifyDialog.TAG, "regetCookie onOpFailed onError");
                UplinkSmsVerifyDialog.this.onOpFailed(gxlVar.m17035z());
            }
        };
        wf3VarC.e(b9qVar, new jh() { // from class: video.like.c9q
            public final void call(Object obj) {
                UplinkSmsVerifyDialog.regetCookieFailed$lambda$5(function1, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void regetCookieFailed$lambda$5(Function1 function1, Object obj) {
        Intrinsics.checkNotNullParameter(function1, "$tmp0");
        function1.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reportCheckFailed(int i, long j) {
        if (getParams().getSendParams().isInOtherPage()) {
            enf enfVarY = enf.y();
            enfVarY.o("fail_reason", String.valueOf(i));
            enfVarY.o("sms_check_time", String.valueOf(System.currentTimeMillis() - j));
            enfVarY.w(496);
        } else {
            enf enfVarY2 = enf.y();
            enfVarY2.o("fail_reason", String.valueOf(i));
            enfVarY2.o("sms_check_time", String.valueOf(System.currentTimeMillis() - j));
            enfVarY2.w(489);
        }
        sg.bigo.live.login.b.D("10", (PinCodeType) null);
    }

    static /* synthetic */ void reportCheckFailed$default(UplinkSmsVerifyDialog uplinkSmsVerifyDialog, int i, long j, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = uplinkSmsVerifyDialog.lastCheckPinFailedCode;
        }
        uplinkSmsVerifyDialog.reportCheckFailed(i, j);
    }

    @NotNull
    protected bgr binding() {
        lod lodVarInflate = lod.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(lodVarInflate, "inflate(...)");
        ConstraintLayout constraintLayout = lodVarInflate.f19716y;
        g96 g96Var = new g96();
        g96Var.d(zl5.x(12));
        g96Var.f(oqh.z(2131099890));
        constraintLayout.setBackground(g96Var.w());
        setBinding(lodVarInflate);
        return getBinding();
    }

    @NotNull
    public final lod getBinding() {
        lod lodVar = this.binding;
        if (lodVar != null) {
            return lodVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public boolean getCanceledOnTouchOutside() {
        return false;
    }

    public int getDialogHeight() {
        return -2;
    }

    public int getDialogWidth() {
        int i = DisplayUtilsKt.y;
        return c8m.u().widthPixels - zl5.x(TECameraResult.Info.TET_CAMERA_SUPPORT_HDR);
    }

    protected float getDimAnount() {
        return 0.0f;
    }

    public int getGravity() {
        return 17;
    }

    public final int getLastCheckPinFailedCode() {
        return this.lastCheckPinFailedCode;
    }

    public int getLayoutID() {
        return 1845755906;
    }

    @NotNull
    public final UplinkSmsVerifyData getParams() {
        UplinkSmsVerifyData uplinkSmsVerifyData = this.params;
        if (uplinkSmsVerifyData != null) {
            return uplinkSmsVerifyData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @NotNull
    public final d9q getUplinkSmsVerifyViewModel() {
        d9q d9qVar = this.uplinkSmsVerifyViewModel;
        if (d9qVar != null) {
            return d9qVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("uplinkSmsVerifyViewModel");
        return null;
    }

    protected boolean onBackPress() {
        getUplinkSmsVerifyViewModel().e9(new AbstractC5376y.y());
        return super.onBackPress();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super/*androidx.fragment.app.DialogFragment*/.onCreate(bundle);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    public void onDestroy() {
        super/*androidx.fragment.app.Fragment*/.onDestroy();
    }

    @SuppressLint({"SetTextI18n"})
    protected void onDialogCreated(@Nullable Bundle bundle) throws Resources.NotFoundException {
        initWindow();
        hrp.u(TAG, "onDialogCreated " + bundle);
        Bundle arguments = getArguments();
        UplinkSmsVerifyData uplinkSmsVerifyData = arguments != null ? (UplinkSmsVerifyData) arguments.getParcelable("params_data") : null;
        boolean z = uplinkSmsVerifyData == null;
        if (z) {
            dismiss();
            return;
        }
        if (!z) {
            Intrinsics.checkNotNull(uplinkSmsVerifyData);
            setParams(uplinkSmsVerifyData);
        }
        initVM();
        initView();
        getUplinkSmsVerifyViewModel().e9(new AbstractC5376y.x());
    }

    public final void onOpFailed(int i) {
        getContext();
        vl0.y(3);
        try {
            dhb dhbVarG = vbs.G();
            if (dhbVarG != null) {
                dhbVarG.fh("");
            }
        } catch (YYServiceUnboundException | RemoteException unused) {
        }
        s23.a();
        CompatBaseActivity activity = getActivity();
        CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
        if (compatBaseActivity == null || compatBaseActivity.isFinishing()) {
            return;
        }
        compatBaseActivity.S0();
        compatBaseActivity.Qi(0, 2131892169, new MaterialDialog.a() { // from class: video.like.a9q
            /* renamed from: x */
            public final void m15435x(MaterialDialog materialDialog, DialogAction dialogAction) {
                UplinkSmsVerifyDialog.onOpFailed$lambda$6(this.f14730z, materialDialog, dialogAction);
            }
        });
        if (i == 13 && Utils.L(getContext())) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", "PinCodeVerifyActivity:loginWithPinCode");
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
    }

    public final void setBinding(@NotNull lod lodVar) {
        Intrinsics.checkNotNullParameter(lodVar, "<set-?>");
        this.binding = lodVar;
    }

    public final void setLastCheckPinFailedCode(int i) {
        this.lastCheckPinFailedCode = i;
    }

    public final void setParams(@NotNull UplinkSmsVerifyData uplinkSmsVerifyData) {
        Intrinsics.checkNotNullParameter(uplinkSmsVerifyData, "<set-?>");
        this.params = uplinkSmsVerifyData;
    }

    public final void setUplinkSmsVerifyViewModel(@NotNull d9q d9qVar) {
        Intrinsics.checkNotNullParameter(d9qVar, "<set-?>");
        this.uplinkSmsVerifyViewModel = d9qVar;
    }

    public void show(@Nullable CompatBaseActivity<?> compatBaseActivity) {
        super.show(compatBaseActivity);
    }

    @NotNull
    protected String tag() {
        return TAG;
    }
}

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

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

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
