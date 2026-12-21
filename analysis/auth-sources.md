# Likee authentication source extraction

Classes matched: 81

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl$checkPinCodeForLogin$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.gn4;

@gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {606}, m = "checkPinCodeForLogin")
@Metadata
/* loaded from: /tmp/dex1/classes28.dex */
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
        return this.this$0.m15614ik(null, (short) 0, null, this);
    }
}

~~~

## sg/bigo/maillogin/bind/AbstractC12524z.java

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
/* loaded from: /tmp/dex1/classes13.dex */
public abstract class AbstractC12524z extends lh {

    /* renamed from: sg.bigo.maillogin.bind.z$y */
    public static final class y extends AbstractC12524z {

        /* renamed from: y */
        @NotNull
        private final String f35903y;

        /* renamed from: z */
        @NotNull
        private final EmailBusinessType f35904z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull EmailBusinessType emailBusinessType, @NotNull String str) {
            super("getMailPinCode", null);
            Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
            Intrinsics.checkNotNullParameter(str, "email");
            this.f35904z = emailBusinessType;
            this.f35903y = str;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof y)) {
                return false;
            }
            y yVar = (y) obj;
            return this.f35904z == yVar.f35904z && Intrinsics.areEqual(this.f35903y, yVar.f35903y);
        }

        public final int hashCode() {
            return (this.f35904z.hashCode() * 31) + this.f35903y.hashCode();
        }

        @NotNull
        public final String toString() {
            return "GetPinCodeAction(businessType=" + this.f35904z + ", email=" + this.f35903y + ")";
        }

        @NotNull
        /* renamed from: x */
        public final String m36736x() {
            return this.f35903y;
        }

        @NotNull
        /* renamed from: y */
        public final EmailBusinessType m36737y() {
            return this.f35904z;
        }
    }

    /* renamed from: sg.bigo.maillogin.bind.z$z */
    public static final class z extends AbstractC12524z {

        /* renamed from: v */
        @Nullable
        private final String f35905v;

        /* renamed from: w */
        @Nullable
        private final String f35906w;

        /* renamed from: x */
        @NotNull
        private final String f35907x;

        /* renamed from: y */
        @NotNull
        private final String f35908y;

        /* renamed from: z */
        @NotNull
        private final EmailBusinessType f35909z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull EmailBusinessType emailBusinessType, @NotNull String str, @NotNull String str2, @Nullable String str3, @Nullable String str4) {
            super("bind", null);
            Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
            Intrinsics.checkNotNullParameter(str, "email");
            Intrinsics.checkNotNullParameter(str2, "pinCode");
            this.f35909z = emailBusinessType;
            this.f35908y = str;
            this.f35907x = str2;
            this.f35906w = str3;
            this.f35905v = str4;
        }

        public final boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof z)) {
                return false;
            }
            z zVar = (z) obj;
            return this.f35909z == zVar.f35909z && Intrinsics.areEqual(this.f35908y, zVar.f35908y) && Intrinsics.areEqual(this.f35907x, zVar.f35907x) && Intrinsics.areEqual(this.f35906w, zVar.f35906w) && Intrinsics.areEqual(this.f35905v, zVar.f35905v);
        }

        public final int hashCode() {
            int iHashCode = ((((this.f35909z.hashCode() * 31) + this.f35908y.hashCode()) * 31) + this.f35907x.hashCode()) * 31;
            String str = this.f35906w;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f35905v;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public final String toString() {
            return "BindAction(businessType=" + this.f35909z + ", email=" + this.f35908y + ", pinCode=" + this.f35907x + ", prevEmail=" + this.f35906w + ", pinCodeCookie=" + this.f35905v + ")";
        }

        @Nullable
        /* renamed from: u */
        public final String m36738u() {
            return this.f35906w;
        }

        @Nullable
        /* renamed from: v */
        public final String m36739v() {
            return this.f35905v;
        }

        @NotNull
        /* renamed from: w */
        public final String m36740w() {
            return this.f35907x;
        }

        @NotNull
        /* renamed from: x */
        public final String m36741x() {
            return this.f35908y;
        }

        @NotNull
        /* renamed from: y */
        public final EmailBusinessType m36742y() {
            return this.f35909z;
        }
    }

    public AbstractC12524z(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("/mailBind/" + str);
    }
}

~~~

## sg/bigo/maillogin/bind/C12517a.java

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
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12517a implements dqa {

    /* renamed from: x */
    final /* synthetic */ String f35888x;

    /* renamed from: y */
    final /* synthetic */ EmailBusinessType f35889y;

    /* renamed from: z */
    final /* synthetic */ C12520v f35890z;

    C12517a(C12520v c12520v, EmailBusinessType emailBusinessType, String str) {
        this.f35890z = c12520v;
        this.f35889y = emailBusinessType;
        this.f35888x = str;
    }

    /* renamed from: T0 */
    public final void m36725T0(int i) {
        this.f35890z.m36734ck().b(new v5m(this.f35889y, false, i, this.f35888x, null, 16, null));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: d3 */
    public final void m36726d3(int i, @Nullable HashMap map) {
        this.f35890z.m36734ck().b(new v5m(this.f35889y, true, i, this.f35888x, null, 16, null));
    }
}

~~~

## sg/bigo/maillogin/bind/C12519u.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie

~~~java
package sg.bigo.maillogin.bind;

import android.os.IBinder;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EmailBusinessType;
import video.like.o7b;
import video.like.v5m;

/* renamed from: sg.bigo.maillogin.bind.u */
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12519u implements o7b {

    /* renamed from: w */
    final /* synthetic */ String f35893w;

    /* renamed from: x */
    final /* synthetic */ String f35894x;

    /* renamed from: y */
    final /* synthetic */ EmailBusinessType f35895y;

    /* renamed from: z */
    final /* synthetic */ C12520v f35896z;

    C12519u(C12520v c12520v, EmailBusinessType emailBusinessType, String str, String str2) {
        this.f35896z = c12520v;
        this.f35895y = emailBusinessType;
        this.f35894x = str;
        this.f35893w = str2;
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    public final void onOpFailed(int i) {
        this.f35896z.m36733bk().b(new v5m(this.f35895y, false, i, this.f35894x, this.f35893w));
    }

    /* renamed from: w */
    public final void m36729w() {
        this.f35896z.m36733bk().b(new v5m(this.f35895y, true, 0, this.f35894x, this.f35893w));
    }
}

~~~

## sg/bigo/maillogin/bind/C12520v.java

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
import sg.bigo.maillogin.bind.AbstractC12524z;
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
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12520v extends ki3<Object> {

    /* renamed from: v */
    @NotNull
    public static final z f35897v = new z(null);

    /* renamed from: y */
    @NotNull
    private final EmptyList f35900y = EmptyList.INSTANCE;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<v5m> f35899x = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<v5m> f35898w = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: sg.bigo.maillogin.bind.v$z */
    public static final class z {
        public z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: ak */
    public static final void m36730ak(C12520v c12520v, EmailBusinessType emailBusinessType, String str) {
        Object obj;
        c12520v.getClass();
        try {
            Result.z zVar = Result.Companion;
            ktd.x(str, emailBusinessType.getValue(), new C12517a(c12520v, emailBusinessType, str));
            obj = Result.constructor-impl(Unit.z);
        } catch (Throwable th) {
            Result.z zVar2 = Result.Companion;
            obj = Result.constructor-impl(kotlin.u.z(th));
        }
        if (Result.exceptionOrNull-impl(obj) != null) {
            c12520v.f35899x.b(new v5m(emailBusinessType, false, 13, str, null, 16, null));
        }
    }

    /* renamed from: Xj */
    public final void m36731Xj(@NotNull lh lhVar) {
        Object obj;
        Intrinsics.checkNotNullParameter(lhVar, "action");
        super.Xj(lhVar);
        if (lhVar instanceof AbstractC12524z.y) {
            AbstractC12524z.y yVar = (AbstractC12524z.y) lhVar;
            bmk.z(yVar.m36736x(), new C12518b(this, yVar));
            return;
        }
        if (lhVar instanceof AbstractC12524z.z) {
            AbstractC12524z.z zVar = (AbstractC12524z.z) lhVar;
            EmailBusinessType emailBusinessTypeM36742y = zVar.m36742y();
            String strM36741x = zVar.m36741x();
            String strM36740w = zVar.m36740w();
            String strM36738u = zVar.m36738u();
            String strM36739v = zVar.m36739v();
            try {
                Result.z zVar2 = Result.Companion;
                byte value = emailBusinessTypeM36742y.getValue();
                C12519u c12519u = new C12519u(this, emailBusinessTypeM36742y, strM36741x, strM36740w);
                mba mbaVarA = vbs.A();
                boolean z2 = false;
                if (mbaVarA == null) {
                    kvd.Q(9, c12519u, false);
                } else {
                    try {
                        mbaVarA.cd(strM36741x, strM36740w, strM36738u, strM36739v, value, new z8m(c12519u));
                        z2 = true;
                    } catch (RemoteException unused) {
                        kvd.Q(9, c12519u, false);
                    }
                }
                obj = Result.constructor-impl(Boolean.valueOf(z2));
            } catch (Throwable th) {
                Result.z zVar3 = Result.Companion;
                obj = Result.constructor-impl(kotlin.u.z(th));
            }
            if (Result.exceptionOrNull-impl(obj) != null) {
                this.f35898w.b(new v5m(emailBusinessTypeM36742y, false, 13, strM36741x, strM36740w));
            }
        }
    }

    @NotNull
    /* renamed from: Zj */
    protected final List<yh> m36732Zj() {
        return this.f35900y;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<v5m> m36733bk() {
        return this.f35898w;
    }

    @NotNull
    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w<v5m> m36734ck() {
        return this.f35899x;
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
import com.p007o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.p012ss.android.ttvecamera.TECameraResult;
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
import sg.bigo.live.pref.C10764z;
import sg.bigo.live.setting.SimplifyPwSettingActivity;
import sg.bigo.maillogin.bind.AbstractC12524z;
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
/* loaded from: /tmp/dex1/classes13.dex */
public final class MailBindActivity extends BaseLoginActivity implements View.OnClickListener, View.OnTouchListener {

    /* renamed from: s0 */
    public static final /* synthetic */ int f35873s0 = 0;

    /* renamed from: g0 */
    private ixf f35874g0;

    /* renamed from: j0 */
    private EMailBindEntrance f35877j0;

    /* renamed from: k0 */
    private int f35878k0;

    /* renamed from: m0 */
    private Runnable f35880m0;

    /* renamed from: n0 */
    @Nullable
    private InputMethodManager f35881n0;

    /* renamed from: p0 */
    private C12520v f35883p0;

    /* renamed from: h0 */
    @Nullable
    private String f35875h0 = "";

    /* renamed from: i0 */
    @Nullable
    private String f35876i0 = "";

    /* renamed from: l0 */
    @Nullable
    private String f35879l0 = "";

    /* renamed from: o0 */
    @NotNull
    private final LinkedHashMap f35882o0 = new LinkedHashMap();

    /* renamed from: q0 */
    @NotNull
    private final C12514x f35884q0 = new C12514x();

    /* renamed from: r0 */
    @NotNull
    private final Runnable f35885r0 = new Runnable() { // from class: video.like.kvf
        @Override // java.lang.Runnable
        public final void run() {
            MailBindActivity.m36713pj(this.f47898z);
        }
    };

    /* renamed from: sg.bigo.maillogin.bind.MailBindActivity$x */
    public static final class C12514x implements h9k.y {
        C12514x() {
        }

        /* JADX WARN: Type inference failed for: r1v0, types: [android.app.Activity, android.content.Context, sg.bigo.maillogin.bind.MailBindActivity] */
        public final void onFinish() {
            ?? r1 = MailBindActivity.this;
            String string = r1.getString(2131894264);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            r1.m36707Aj(string);
            ixf ixfVar = ((MailBindActivity) r1).f35874g0;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            sg.bigo.live.login.b.L(ixfVar.f45935w, (Activity) r1);
        }

        /* JADX WARN: Type inference failed for: r2v0, types: [android.content.Context, sg.bigo.maillogin.bind.MailBindActivity] */
        public final void onRemainTime(int i) {
            ?? r2 = MailBindActivity.this;
            ixf ixfVar = ((MailBindActivity) r2).f35874g0;
            ixf ixfVar2 = null;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            ixfVar.f45935w.setEnabled(false);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String string = r2.getString(2131891371);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            ixf ixfVar3 = ((MailBindActivity) r2).f35874g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar3 = null;
            }
            ixfVar3.f45935w.setText(str);
            ixf ixfVar4 = ((MailBindActivity) r2).f35874g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar4;
            }
            ixfVar2.f45935w.setTextSize(2, 12.0f);
        }
    }

    /* renamed from: sg.bigo.maillogin.bind.MailBindActivity$y */
    public /* synthetic */ class C12515y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f35887z;

        static {
            int[] iArr = new int[EMailBindEntrance.values().length];
            try {
                iArr[EMailBindEntrance.BIND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f35887z = iArr;
        }
    }

    /* renamed from: sg.bigo.maillogin.bind.MailBindActivity$z */
    public static final class C12516z {
        public C12516z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C12516z(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Aj */
    public final void m36707Aj(String str) {
        ixf ixfVar = this.f35874g0;
        ixf ixfVar2 = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f45935w.setEnabled(true);
        ixf ixfVar3 = this.f35874g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        ixfVar3.f45935w.setText(str);
        ixf ixfVar4 = this.f35874g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar2 = ixfVar4;
        }
        ixfVar2.f45935w.setTextSize(2, 15.0f);
    }

    /* renamed from: Bj */
    private final void m36708Bj(boolean z) {
        ixf ixfVar = this.f35874g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f45930g.setVisibility(z ? 0 : 8);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Cj */
    private final void m36709Cj(boolean z) {
        h9k h9kVar;
        String string = getString(2131890662);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        m36707Aj(string);
        String str = this.f35879l0;
        if (str == null || (h9kVar = (h9k) this.f35882o0.get(str)) == null) {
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
    public static void m36710mj(MailBindActivity mailBindActivity, v5m v5mVar) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        Intrinsics.checkNotNullParameter(v5mVar, "it");
        String strM52182x = v5mVar.m52182x();
        mailBindActivity.S0();
        ixf ixfVar = null;
        if (v5mVar.m52180v()) {
            o6k.m(TECameraResult.Info.TET_CAMERA_START_PREVIEW_DONE, mailBindActivity.f35878k0);
            ixf ixfVar2 = mailBindActivity.f35874g0;
            if (ixfVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar2;
            }
            ixfVar.f45927c.setText("");
            qdp.v(mailBindActivity.f35885r0, 200L);
            pkp.w(mailBindActivity.getResources().getString(2131891370, strM52182x), 1);
            return;
        }
        int iM52183y = v5mVar.m52183y();
        if (iM52183y == 409) {
            mailBindActivity.Qi(0, 2131892527, (MaterialDialog.a) null);
            mailBindActivity.m36709Cj(true);
        } else if (iM52183y != 522) {
            String strZ = p6m.z(v5mVar.m52183y(), mailBindActivity);
            Intrinsics.checkNotNullExpressionValue(strZ, "error2String(...)");
            mailBindActivity.Ui(0, strZ, (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            if (v5mVar.m52183y() == 422) {
                mailBindActivity.m36708Bj(true);
            }
            mailBindActivity.m36709Cj(true);
        } else {
            String string = mailBindActivity.getString(2131891370, strM52182x);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pkp.w(string, 1);
        }
        o6k.o(mailBindActivity.f35878k0, v5mVar.m52183y());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: nj */
    public static void m36711nj(MailBindActivity mailBindActivity, v5m v5mVar) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        Intrinsics.checkNotNullParameter(v5mVar, "it");
        mailBindActivity.S0();
        int iA = 0;
        if (!v5mVar.m52180v()) {
            int iM52183y = v5mVar.m52183y();
            if (iM52183y != 409) {
                String strZ = p6m.z(iM52183y, mailBindActivity);
                Intrinsics.checkNotNullExpressionValue(strZ, "error2String(...)");
                pkp.w(strZ, 0);
            }
            if (iM52183y == 409) {
                mailBindActivity.Qi(0, 2131892527, (MaterialDialog.a) null);
            } else if (iM52183y == 524) {
                mailBindActivity.m36709Cj(false);
            }
            o6k.n(mailBindActivity.f35878k0, iM52183y);
            return;
        }
        o6k.m(TECameraResult.Info.TET_CAMERA_HDR_PROFILES, mailBindActivity.f35878k0);
        try {
            Result.z zVar = Result.Companion;
            Result.constructor-impl(Boolean.valueOf(yk3.K(v5mVar.m52182x())));
        } catch (Throwable th) {
            Result.z zVar2 = Result.Companion;
            Result.constructor-impl(kotlin.u.z(th));
        }
        mailBindActivity.m36709Cj(false);
        C12520v.f35897v.getClass();
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
        }
        d6n.x(gn0.w(), iA, new C12521w());
        mailBindActivity.finish();
        sg.bigo.core.eventbus.z.y().w((Bundle) null, "bind_email_success");
        if (df.x()) {
            return;
        }
        SimplifyPwSettingActivity.z.x(SimplifyPwSettingActivity.l0, mailBindActivity, 13, v5mVar.m52182x(), v5mVar.m52184z(), v5mVar.m52181w());
    }

    /* renamed from: oj */
    public static void m36712oj(MailBindActivity mailBindActivity) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        ixf ixfVar = mailBindActivity.f35874g0;
        ixf ixfVar2 = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        EditText editText = ixfVar.f45926b;
        ixf ixfVar3 = mailBindActivity.f35874g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        editText.setSelection(ixfVar3.f45926b.getText().length());
        ixf ixfVar4 = mailBindActivity.f35874g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar2 = ixfVar4;
        }
        ixfVar2.f45926b.requestFocus();
        InputMethodManager inputMethodManager = mailBindActivity.f35881n0;
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(1, 0);
        }
    }

    /* renamed from: pj */
    public static void m36713pj(MailBindActivity mailBindActivity) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        if (mailBindActivity.m1()) {
            return;
        }
        ixf ixfVar = mailBindActivity.f35874g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f45927c.requestFocus();
        InputMethodManager inputMethodManager = mailBindActivity.f35881n0;
        if (inputMethodManager != null) {
            inputMethodManager.toggleSoftInput(1, 0);
        }
    }

    /* renamed from: qj */
    public static void m36714qj(MailBindActivity mailBindActivity, boolean z) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        ixf ixfVar = null;
        if (!z) {
            ixf ixfVar2 = mailBindActivity.f35874g0;
            if (ixfVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar2;
            }
            ixfVar.f45929f.setVisibility(8);
            return;
        }
        ixf ixfVar3 = mailBindActivity.f35874g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        Editable text = ixfVar3.f45927c.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        if (StringsKt.u0(text).length() > 0) {
            ixf ixfVar4 = mailBindActivity.f35874g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar4;
            }
            ixfVar.f45929f.setVisibility(0);
            return;
        }
        ixf ixfVar5 = mailBindActivity.f35874g0;
        if (ixfVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar = ixfVar5;
        }
        ixfVar.f45929f.setVisibility(8);
    }

    /* renamed from: rj */
    public static void m36715rj(MailBindActivity mailBindActivity, View view) {
        Intrinsics.checkNotNullParameter(mailBindActivity, "this$0");
        if (mailBindActivity.m36723zj()) {
            mailBindActivity.Oi(0, 2131887371, 2131893504, 2131893237, new lvf(mailBindActivity));
            return;
        }
        mailBindActivity.hideKeyboard(view);
        mailBindActivity.finish();
        sg.bigo.live.login.b.K();
    }

    /* renamed from: vj */
    public static final void m36719vj(MailBindActivity mailBindActivity) throws NumberFormatException {
        mailBindActivity.m36709Cj(false);
        ixf ixfVar = mailBindActivity.f35874g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        ixfVar.f45927c.setEnabled(true);
        mailBindActivity.m36721xj(false);
    }

    /* renamed from: wj */
    private final void m36720wj() throws NumberFormatException {
        int i;
        if (m36722yj()) {
            ixf ixfVar = this.f35874g0;
            Enum r1 = null;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            String string = ixfVar.f45927c.getText().toString();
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
                ixf ixfVar2 = this.f35874g0;
                if (ixfVar2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    ixfVar2 = null;
                }
                Editable text = ixfVar2.f45926b.getText();
                Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                String string3 = StringsKt.u0(text).toString();
                ixf ixfVar3 = this.f35874g0;
                if (ixfVar3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    ixfVar3 = null;
                }
                Editable text2 = ixfVar3.f45927c.getText();
                Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
                String string4 = StringsKt.u0(text2).toString();
                mf(2131890618);
                xmn xmnVar = this.f35883p0;
                if (xmnVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                    xmnVar = null;
                }
                Enum r3 = this.f35877j0;
                if (r3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                } else {
                    r1 = r3;
                }
                xmnVar.e9(new AbstractC12524z.z(C12515y.f35887z[r1.ordinal()] == 1 ? EmailBusinessType.TYPE_BIND_MAIL : EmailBusinessType.TYPE_REBIND_MAIL, string3, string4, this.f35875h0, this.f35876i0));
                o6k.m(131, this.f35878k0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: xj */
    public final void m36721xj(boolean z) throws NumberFormatException {
        ixf ixfVar = this.f35874g0;
        ixf ixfVar2 = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        if (StringsKt.u0(ixfVar.f45927c.getText().toString()).toString().length() != 6) {
            ixf ixfVar3 = this.f35874g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar3;
            }
            ixfVar2.f45936x.setEnabled(false);
            return;
        }
        ixf ixfVar4 = this.f35874g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar4 = null;
        }
        if (ixfVar4.f45926b.getText().toString().length() <= 0) {
            ixf ixfVar5 = this.f35874g0;
            if (ixfVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar5;
            }
            ixfVar2.f45936x.setEnabled(false);
            return;
        }
        ixf ixfVar6 = this.f35874g0;
        if (ixfVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
        } else {
            ixfVar2 = ixfVar6;
        }
        ixfVar2.f45936x.setEnabled(true);
        if (z) {
            m36708Bj(false);
            m36720wj();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: yj */
    private final boolean m36722yj() {
        ixf ixfVar = this.f35874g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        Editable text = ixfVar.f45926b.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        String string = StringsKt.u0(text).toString();
        if (TextUtils.isEmpty(string)) {
            pkp.w(c8m.d(2131887367), 0);
            return false;
        }
        Pattern patternCompile = Pattern.compile("^[\\w-.]+@([\\w-]+\\.)+[\\w-]{2,4}$");
        Intrinsics.checkNotNullExpressionValue(patternCompile, "compile(...)");
        if (!patternCompile.matcher(string).find()) {
            m36708Bj(true);
            Ui(2131888363, getString(2131887368, string), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            return false;
        }
        this.f35879l0 = string;
        EMailBindEntrance eMailBindEntrance = this.f35877j0;
        if (eMailBindEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailBindEntrance = null;
        }
        if (eMailBindEntrance == EMailBindEntrance.REBIND) {
            try {
                Result.z zVar = Result.Companion;
                String strA = yk3.a();
                if (!TextUtils.isEmpty(this.f35879l0) && StringsKt.E(this.f35879l0, strA, false)) {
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
    private final boolean m36723zj() {
        ixf ixfVar = this.f35874g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        return !Intrinsics.areEqual(ixfVar.f45935w.getText().toString(), getString(2131890662));
    }

    /* renamed from: mi */
    protected final boolean m36724mi() {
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
            ixf ixfVar2 = this.f35874g0;
            if (ixfVar2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar2;
            }
            ixfVar.f45926b.setText("");
            return;
        }
        if (id == 1996554261) {
            ixf ixfVar3 = this.f35874g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar3;
            }
            ixfVar.f45927c.setText("");
            return;
        }
        if (id != 1996554245) {
            if (id == 1996554241) {
                o6k.m(TECameraResult.Info.TET_CAMERA_SUPPORT_HDR, this.f35878k0);
                m36708Bj(false);
                m36720wj();
                return;
            }
            return;
        }
        o6k.m(TECameraResult.Info.TET_CAMERA_STARTING_PREVIEW, this.f35878k0);
        m36708Bj(false);
        if (m36722yj()) {
            ixf ixfVar4 = this.f35874g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar4 = null;
            }
            Editable text = ixfVar4.f45926b.getText();
            Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
            String string = StringsKt.u0(text).toString();
            LinkedHashMap linkedHashMap = this.f35882o0;
            Object h9kVar = linkedHashMap.get(string);
            if (h9kVar == null) {
                h9kVar = new h9k(string);
                linkedHashMap.put(string, h9kVar);
            }
            h9k h9kVar2 = (h9k) h9kVar;
            h9kVar2.d(this.f35884q0);
            if (h9kVar2.e(PinCodeType.UNKNOWN)) {
                return;
            }
            mf(2131890583);
            xmn xmnVar = this.f35883p0;
            if (xmnVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewModel");
                xmnVar = null;
            }
            Enum r4 = this.f35877j0;
            if (r4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                r4 = null;
            }
            EmailBusinessType emailBusinessType = C12515y.f35887z[r4.ordinal()] == 1 ? EmailBusinessType.TYPE_BIND_MAIL : EmailBusinessType.TYPE_REBIND_MAIL;
            ixf ixfVar5 = this.f35874g0;
            if (ixfVar5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar = ixfVar5;
            }
            Editable text2 = ixfVar.f45926b.getText();
            Intrinsics.checkNotNullExpressionValue(text2, "getText(...)");
            xmnVar.e9(new AbstractC12524z.y(emailBusinessType, StringsKt.u0(text2).toString()));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    protected final void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        C12520v c12520v = null;
        this.f35883p0 = r.y(this, (q.y) null).z(C12520v.class);
        Intent intent = getIntent();
        EMailBindEntrance eMailBindEntrance = EMailBindEntrance.BIND;
        int intExtra = intent.getIntExtra("entrance", eMailBindEntrance.getEntrance());
        this.f35878k0 = getIntent().getIntExtra(ChatHistoryFragment.SOURCE_FROM, 0);
        this.f35875h0 = getIntent().getStringExtra("mail");
        this.f35876i0 = getIntent().getStringExtra("pincode_cookie");
        EMailBindEntrance.Companion.getClass();
        EMailBindEntrance eMailBindEntrance2 = (EMailBindEntrance) EMailBindEntrance.access$getValueMap$cp().get(Integer.valueOf(intExtra));
        if (eMailBindEntrance2 == null) {
            eMailBindEntrance2 = EMailBindEntrance.UNKNOWN;
        }
        this.f35877j0 = eMailBindEntrance2;
        ixf ixfVarInflate = ixf.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(ixfVarInflate, "inflate(...)");
        this.f35874g0 = ixfVarInflate;
        if (ixfVarInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVarInflate = null;
        }
        setContentView(ixfVarInflate.m43790w());
        ixf ixfVar = this.f35874g0;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        Hi(ixfVar.f45931h);
        Object systemService = getSystemService("input_method");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        this.f35881n0 = (InputMethodManager) systemService;
        ixf ixfVar2 = this.f35874g0;
        if (ixfVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar2 = null;
        }
        ixfVar2.f45931h.setNavigationOnClickListener(new View.OnClickListener() { // from class: video.like.mvf
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MailBindActivity.m36715rj(this.f49722z, view);
            }
        });
        this.f35880m0 = new Runnable() { // from class: video.like.qvf
            @Override // java.lang.Runnable
            public final void run() {
                MailBindActivity.m36712oj(this.f53715z);
            }
        };
        ixf ixfVar3 = this.f35874g0;
        if (ixfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar3 = null;
        }
        EditText editText = ixfVar3.f45926b;
        Runnable runnable = this.f35880m0;
        if (runnable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
            runnable = null;
        }
        editText.postDelayed(runnable, 200L);
        final ixf ixfVar4 = this.f35874g0;
        if (ixfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar4 = null;
        }
        ixfVar4.f45932i.setEditTextFocused(new Function0<Boolean>() { // from class: sg.bigo.maillogin.bind.MailBindActivity$initEtEmail$2$1
            {
                super(0);
            }

            @NotNull
            /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
            public final Boolean m59820invoke() {
                return Boolean.valueOf(ixfVar4.f45926b.isFocused());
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
                Editable text = ixfVar4.f45926b.getText();
                if (text == null || (string = text.toString()) == null) {
                    string = "";
                }
                int iJ = StringsKt.J(string, "@", 0, false, 6);
                if (iJ == -1) {
                    ixfVar4.f45926b.append(str);
                    Selection.setSelection(ixfVar4.f45926b.getText(), string.length());
                    return;
                }
                ixfVar4.f45926b.setText(((Object) string.subSequence(0, iJ)) + str);
                Selection.setSelection(ixfVar4.f45926b.getText(), iJ);
            }
        });
        EmailSuffixView emailSuffixView = ixfVar4.f45932i;
        emailSuffixView.getRecyclerView().setAdapter(yVar);
        Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
        emailSuffixView.v(this, this, false);
        ixfVar4.f45926b.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.rvf
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                int i = MailBindActivity.f35873s0;
                ixf ixfVar5 = ixfVar4;
                Intrinsics.checkNotNullParameter(ixfVar5, "$this_apply");
                if (z) {
                    Editable text = ixfVar5.f45926b.getText();
                    Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                    int length = StringsKt.u0(text).length();
                    ImageView imageView = ixfVar5.f45928d;
                    if (length > 0) {
                        imageView.setVisibility(0);
                    } else {
                        imageView.setVisibility(8);
                    }
                } else {
                    ixfVar5.f45928d.setVisibility(8);
                }
                ixfVar5.f45932i.u(z);
            }
        });
        EMailBindEntrance eMailBindEntrance3 = this.f35877j0;
        if (eMailBindEntrance3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailBindEntrance3 = null;
        }
        if (eMailBindEntrance3 == eMailBindEntrance) {
            String strMo47440v = C10764z.m29933x().f29905g.mo47440v();
            if (!TextUtils.isEmpty(strMo47440v)) {
                ixf ixfVar5 = this.f35874g0;
                if (ixfVar5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                    ixfVar5 = null;
                }
                ixfVar5.f45926b.setText(strMo47440v);
            }
        }
        ixf ixfVar6 = this.f35874g0;
        if (ixfVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar6 = null;
        }
        ixfVar6.f45937y.setOnTouchListener(this);
        ixf ixfVar7 = this.f35874g0;
        if (ixfVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar7 = null;
        }
        ixfVar7.f45926b.addTextChangedListener(new C12523y(this));
        ixf ixfVar8 = this.f35874g0;
        if (ixfVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar8 = null;
        }
        ixfVar8.f45928d.setOnClickListener(this);
        ixf ixfVar9 = this.f35874g0;
        if (ixfVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar9 = null;
        }
        ixfVar9.f45927c.addTextChangedListener(new C12522x(this));
        ixf ixfVar10 = this.f35874g0;
        if (ixfVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar10 = null;
        }
        ixfVar10.f45929f.setOnClickListener(this);
        ixf ixfVar11 = this.f35874g0;
        if (ixfVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar11 = null;
        }
        ixfVar11.f45934v.setOnClickListener(this);
        ixf ixfVar12 = this.f35874g0;
        if (ixfVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar12 = null;
        }
        SmsVerifyButton smsVerifyButton = ixfVar12.f45935w;
        ixf ixfVar13 = this.f35874g0;
        if (ixfVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar13 = null;
        }
        smsVerifyButton.setPView(ixfVar13.f45934v);
        ixf ixfVar14 = this.f35874g0;
        if (ixfVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar14 = null;
        }
        ixfVar14.f45936x.setOnClickListener(this);
        ixf ixfVar15 = this.f35874g0;
        if (ixfVar15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar15 = null;
        }
        ixfVar15.f45930g.setVisibility(8);
        ixf ixfVar16 = this.f35874g0;
        if (ixfVar16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar16 = null;
        }
        ixfVar16.f45927c.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: video.like.nvf
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                MailBindActivity.m36714qj(this.f50643z, z);
            }
        });
        C12520v c12520v2 = this.f35883p0;
        if (c12520v2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
            c12520v2 = null;
        }
        c12520v2.m36734ck().v(this, new g1i() { // from class: video.like.ovf
            public final void onChanged(Object obj) {
                MailBindActivity.m36710mj(this.f51548z, (v5m) obj);
            }
        });
        C12520v c12520v3 = this.f35883p0;
        if (c12520v3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        } else {
            c12520v = c12520v3;
        }
        c12520v.m36733bk().v(this, new g1i() { // from class: video.like.pvf
            public final void onChanged(Object obj) {
                MailBindActivity.m36711nj(this.f52723z, (v5m) obj);
            }
        });
        o6k.m(TECameraResult.Info.TET_DUAL_CAMERA_SWITCH_DONE, this.f35878k0);
    }

    protected final void onDestroy() {
        super.onDestroy();
        ixf ixfVar = this.f35874g0;
        Runnable runnable = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        g3d keyboardSizeWatcher = ixfVar.f45932i.getKeyboardSizeWatcher();
        if (keyboardSizeWatcher != null) {
            keyboardSizeWatcher.a();
        }
        LinkedHashMap linkedHashMap = this.f35882o0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            ((h9k) entry.getValue()).d((h9k.y) null);
            ((h9k) entry.getValue()).w();
        }
        linkedHashMap.clear();
        ixf ixfVar2 = this.f35874g0;
        if (ixfVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar2 = null;
        }
        EditText editText = ixfVar2.f45926b;
        Runnable runnable2 = this.f35880m0;
        if (runnable2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRunnable");
        } else {
            runnable = runnable2;
        }
        editText.removeCallbacks(runnable);
        qdp.x(this.f35885r0);
    }

    public final boolean onKeyDown(int i, @Nullable KeyEvent keyEvent) {
        if (i == 4) {
            sg.bigo.live.login.b.K();
            if (m36723zj()) {
                Oi(0, 2131887371, 2131893504, 2131893237, new lvf(this));
                return true;
            }
        }
        return super/*com.yy.iheima.CompatBaseActivity*/.onKeyDown(i, keyEvent);
    }

    protected final void onResume() {
        super/*com.yy.iheima.CompatBaseActivity*/.onResume();
        ixf ixfVar = this.f35874g0;
        EMailBindEntrance eMailBindEntrance = null;
        if (ixfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            ixfVar = null;
        }
        Toolbar toolbar = ixfVar.f45931h;
        EMailBindEntrance eMailBindEntrance2 = this.f35877j0;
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
            ixf ixfVar = this.f35874g0;
            ixf ixfVar2 = null;
            if (ixfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar = null;
            }
            ixfVar.f45937y.setFocusable(true);
            ixf ixfVar3 = this.f35874g0;
            if (ixfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
                ixfVar3 = null;
            }
            ixfVar3.f45937y.setFocusableInTouchMode(true);
            ixf ixfVar4 = this.f35874g0;
            if (ixfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("viewBinding");
            } else {
                ixfVar2 = ixfVar4;
            }
            ixfVar2.f45937y.requestFocus();
            hideKeyboard(getCurrentFocus());
        }
        return false;
    }
}

~~~

## sg/bigo/maillogin/pwdLogin/AbstractC12553w.java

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
/* loaded from: /tmp/dex1/classes13.dex */
public abstract class AbstractC12553w extends lh {

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$a */
    public static final class a extends AbstractC12553w {

        /* renamed from: z */
        @NotNull
        private final r29 f35951z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull r29 r29Var) {
            super("GoToForgetPasswordPage/" + r29Var.m49215y(), null);
            Intrinsics.checkNotNullParameter(r29Var, "params");
            this.f35951z = r29Var;
        }

        @NotNull
        /* renamed from: y */
        public final r29 m36807y() {
            return this.f35951z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$b */
    public static final class b extends AbstractC12553w {

        /* renamed from: z */
        @NotNull
        private final i0k f35952z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull i0k i0kVar) {
            super("TryPasswordLogin", null);
            Intrinsics.checkNotNullParameter(i0kVar, "params");
            this.f35952z = i0kVar;
        }

        @NotNull
        /* renamed from: y */
        public final i0k m36808y() {
            return this.f35952z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$u */
    public static final class u extends AbstractC12553w {

        /* renamed from: z */
        @NotNull
        private final r29 f35953z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull r29 r29Var) {
            super("GetPinCodeAndGotoVerifyPage/" + r29Var.m49215y(), null);
            Intrinsics.checkNotNullParameter(r29Var, "params");
            this.f35953z = r29Var;
        }

        @NotNull
        /* renamed from: y */
        public final r29 m36809y() {
            return this.f35953z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$v */
    public static final class v extends AbstractC12553w {
        public v() {
            super("TryExitPasswordLoginPage", null);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$w */
    public static final class w extends AbstractC12553w {
        public w() {
            super("TryExitForgetPasswordPage", null);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$x */
    public static final class x extends AbstractC12553w {

        /* renamed from: z */
        @NotNull
        private final r29 f35954z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(@NotNull r29 r29Var) {
            super("GotoVerifyPage/" + r29Var.m49215y(), null);
            Intrinsics.checkNotNullParameter(r29Var, "params");
            this.f35954z = r29Var;
        }

        @NotNull
        /* renamed from: y */
        public final r29 m36810y() {
            return this.f35954z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$y */
    public static final class y extends AbstractC12553w {

        /* renamed from: z */
        @NotNull
        private final u29 f35955z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull u29 u29Var) {
            super("ForgetPasswordPageSendPincode", null);
            Intrinsics.checkNotNullParameter(u29Var, "params");
            this.f35955z = u29Var;
        }

        @NotNull
        /* renamed from: y */
        public final u29 m36811y() {
            return this.f35955z;
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.w$z */
    public static final class z extends AbstractC12553w {

        /* renamed from: z */
        @NotNull
        private final t6m f35956z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull t6m t6mVar) {
            super("ForgetPasswordPageResetPassWord", null);
            Intrinsics.checkNotNullParameter(t6mVar, "params");
            this.f35956z = t6mVar;
        }

        @NotNull
        /* renamed from: y */
        public final t6m m36812y() {
            return this.f35956z;
        }
    }

    public AbstractC12553w(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("MailPasswordLoginActions/" + str);
    }
}

~~~

## sg/bigo/maillogin/pwdLogin/C12551u.java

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
import sg.bigo.maillogin.pwdLogin.AbstractC12553w;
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
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12551u extends ki3<j0k> implements j0k, rd8 {

    /* renamed from: b */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f35939b;

    /* renamed from: c */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r29> f35940c;

    /* renamed from: d */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r29> f35941d;

    /* renamed from: f */
    @NotNull
    private final sg.bigo.arch.mvvm.w<d9n> f35942f;

    /* renamed from: g */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f35943g;

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<h0k> f35944u;

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Boolean> f35945v;

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r29> f35946w;

    /* renamed from: x */
    @NotNull
    private final List<yh> f35947x;

    /* renamed from: y */
    private final /* synthetic */ rd8 f35948y;

    /* renamed from: sg.bigo.maillogin.pwdLogin.u$y */
    public static final class y implements dqa {

        /* renamed from: y */
        final /* synthetic */ r29 f35949y;

        y(r29 r29Var) {
            this.f35949y = r29Var;
        }

        /* renamed from: T0 */
        public final void m36803T0(int i) {
            C12551u c12551u = C12551u.this;
            c12551u.m36794hk().b(new d9n(false, null, 2, null));
            if (i == 522) {
                C12551u.m36780ak(c12551u, this.f35949y);
            } else {
                c12551u.m36795ik().b(Integer.valueOf(i));
            }
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* renamed from: d3 */
        public final void m36804d3(int i, @Nullable HashMap map) {
            C12551u c12551u = C12551u.this;
            c12551u.m36794hk().b(new d9n(false, null, 2, null));
            C12551u.m36780ak(c12551u, this.f35949y);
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

    public C12551u(@NotNull rd8 rd8Var) {
        Intrinsics.checkNotNullParameter(rd8Var, "forgetPasswordViewModel");
        this.f35948y = rd8Var;
        this.f35947x = CollectionsKt.S(rd8Var);
        this.f35946w = new sg.bigo.arch.mvvm.w<>();
        this.f35945v = new sg.bigo.arch.mvvm.w<>();
        this.f35944u = new sg.bigo.arch.mvvm.w<>();
        this.f35939b = new sg.bigo.arch.mvvm.w<>();
        this.f35940c = new sg.bigo.arch.mvvm.w<>();
        this.f35941d = new sg.bigo.arch.mvvm.w<>();
        this.f35942f = new sg.bigo.arch.mvvm.w<>();
        this.f35943g = new sg.bigo.arch.mvvm.w<>();
    }

    /* renamed from: ak */
    public static final void m36780ak(C12551u c12551u, r29 r29Var) {
        c12551u.f35941d.b(r29Var);
    }

    @Override // video.like.j0k
    /* renamed from: K6 */
    public final sg.bigo.arch.mvvm.w mo36781K6() {
        return this.f35939b;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: Rc */
    public final PublishData<Boolean> mo36782Rc() {
        return this.f35948y.mo36782Rc();
    }

    @Override // video.like.j0k
    /* renamed from: Sc */
    public final sg.bigo.arch.mvvm.w mo36783Sc() {
        return this.f35942f;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: Vg */
    public final PublishData<t19> mo36784Vg() {
        return this.f35948y.mo36784Vg();
    }

    /* renamed from: Xj */
    public final void m36785Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        try {
            if (lhVar instanceof AbstractC12553w.a) {
                r29 r29Var = new r29(((AbstractC12553w.a) lhVar).m36807y().m49216z(), 1, false, 4, null);
                String strM49216z = r29Var.m49216z();
                C12549a c12549a = new C12549a(this, r29Var);
                hra hraVarY = vbs.Y();
                if (hraVarY == null) {
                    kvd.z(c12549a, 9, strM49216z, 100);
                } else {
                    try {
                        hraVarY.od(strM49216z, 100, new hw2(c12549a));
                    } catch (RemoteException unused) {
                        kvd.z(c12549a, 9, strM49216z, 100);
                    }
                }
            } else {
                if (lhVar instanceof AbstractC12553w.b) {
                    i0k i0kVarM36808y = ((AbstractC12553w.b) lhVar).m36808y();
                    s23.b(i0kVarM36808y.m43072z(), LoginLbsAuthType.PASSWD.intValue(), i0kVarM36808y.m43070x(), i0kVarM36808y.m43071y(), "", new C12550b(i0kVarM36808y, this));
                    return;
                }
                if (lhVar instanceof AbstractC12553w.v) {
                    this.f35945v.b(Boolean.TRUE);
                    return;
                }
                if (!(lhVar instanceof AbstractC12553w.u)) {
                    if (lhVar instanceof AbstractC12553w.x) {
                        m36792fk(((AbstractC12553w.x) lhVar).m36810y());
                        return;
                    } else {
                        super.Xj(lhVar);
                        return;
                    }
                }
                r29 r29Var2 = new r29(((AbstractC12553w.u) lhVar).m36809y().m49216z(), 0, false, 4, null);
                String strM49216z2 = r29Var2.m49216z();
                C12549a c12549a2 = new C12549a(this, r29Var2);
                hra hraVarY2 = vbs.Y();
                if (hraVarY2 == null) {
                    kvd.z(c12549a2, 9, strM49216z2, 100);
                } else {
                    try {
                        hraVarY2.od(strM49216z2, 100, new hw2(c12549a2));
                    } catch (RemoteException unused2) {
                        kvd.z(c12549a2, 9, strM49216z2, 100);
                    }
                }
            }
        } catch (YYServiceUnboundException unused3) {
        }
    }

    @NotNull
    /* renamed from: Zj */
    protected final List<yh> m36786Zj() {
        return this.f35947x;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<Integer> m36787bk() {
        return this.f35939b;
    }

    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w m36788ck() {
        return this.f35945v;
    }

    /* renamed from: dk */
    public final sg.bigo.arch.mvvm.w m36789dk() {
        return this.f35946w;
    }

    /* renamed from: e9 */
    public final void m36790e9(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        super/*video.like.xmn*/.e9(lhVar);
    }

    @NotNull
    /* renamed from: ek */
    public final sg.bigo.arch.mvvm.w<r29> m36791ek() {
        return this.f35946w;
    }

    /* renamed from: fk */
    public final void m36792fk(@NotNull r29 r29Var) {
        Intrinsics.checkNotNullParameter(r29Var, "params");
        d9n d9nVar = new d9n(true, 2131890675);
        sg.bigo.arch.mvvm.w<d9n> wVar = this.f35942f;
        wVar.b(d9nVar);
        try {
            ktd.x(r29Var.m49216z(), (!r29Var.m49214x() ? EmailBusinessType.TYPE_REGISTER : EmailBusinessType.TYPE_LOGIN).getValue(), new y(r29Var));
        } catch (YYServiceUnboundException unused) {
            wVar.b(new d9n(false, null, 2, null));
        }
    }

    @NotNull
    /* renamed from: gk */
    public final sg.bigo.arch.mvvm.w<h0k> m36793gk() {
        return this.f35944u;
    }

    @NotNull
    /* renamed from: hk */
    public final sg.bigo.arch.mvvm.w<d9n> m36794hk() {
        return this.f35942f;
    }

    @NotNull
    /* renamed from: ik */
    public final sg.bigo.arch.mvvm.w<Integer> m36795ik() {
        return this.f35943g;
    }

    @NotNull
    /* renamed from: jk */
    public final sg.bigo.arch.mvvm.w<r29> m36796jk() {
        return this.f35940c;
    }

    @Override // video.like.j0k
    /* renamed from: kj */
    public final sg.bigo.arch.mvvm.w mo36797kj() {
        return this.f35944u;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: wa */
    public final PublishData<iwf> mo36798wa() {
        return this.f35948y.mo36798wa();
    }

    @Override // video.like.j0k
    /* renamed from: x1 */
    public final sg.bigo.arch.mvvm.w mo36799x1() {
        return this.f35943g;
    }

    @Override // video.like.rd8
    @NotNull
    /* renamed from: xe */
    public final PublishData<Integer> mo36800xe() {
        return this.f35948y.mo36800xe();
    }

    @Override // video.like.j0k
    /* renamed from: xj */
    public final sg.bigo.arch.mvvm.w mo36801xj() {
        return this.f35941d;
    }

    @Override // video.like.j0k
    /* renamed from: z2 */
    public final sg.bigo.arch.mvvm.w mo36802z2() {
        return this.f35940c;
    }
}

~~~

## sg/bigo/maillogin/pwdLogin/C12556z.java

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
import sg.bigo.maillogin.pwdLogin.AbstractC12553w;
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
/* loaded from: /tmp/dex1/classes13.dex */
final class C12556z extends xmn<rd8> implements rd8 {

    /* renamed from: y */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Boolean> f35965y = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<d9n> f35964x = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<t19> f35963w = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<iwf> f35962v = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f35961u = new sg.bigo.arch.mvvm.w<>();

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
    public final PublishData mo36782Rc() {
        return this.f35965y;
    }

    @Override // video.like.rd8
    /* renamed from: Vg */
    public final PublishData mo36784Vg() {
        return this.f35963w;
    }

    /* renamed from: Xj */
    public final void m36818Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        if (lhVar instanceof AbstractC12553w.w) {
            this.f35965y.b(Boolean.TRUE);
            return;
        }
        try {
            if (lhVar instanceof AbstractC12553w.y) {
                u29 u29VarM36811y = ((AbstractC12553w.y) lhVar).m36811y();
                ktd.x(u29VarM36811y.m51365z(), EmailBusinessType.TYPE_FORGET_PASSWORD.getValue(), new C12554x(u29VarM36811y, this));
            } else {
                if (!(lhVar instanceof AbstractC12553w.z)) {
                    return;
                }
                t6m t6mVarM36812y = ((AbstractC12553w.z) lhVar).m36812y();
                enf enfVarY = enf.y();
                enfVarY.o("auto_fill_from", "3");
                enfVarY.w(338);
                this.f35964x.b(new d9n(true, 2131890675));
                s23.b(t6mVarM36812y.m50870z(), LoginLbsAuthType.PINCODE_RESET.intValue(), t6mVarM36812y.m50868x(), t6mVarM36812y.m50869y(), t6mVarM36812y.m50867w(), new C12555y(t6mVarM36812y, this));
            }
        } catch (YYServiceUnboundException unused) {
        }
    }

    @NotNull
    /* renamed from: Zj */
    public final sg.bigo.arch.mvvm.w<Integer> m36819Zj() {
        return this.f35961u;
    }

    @NotNull
    /* renamed from: ak */
    public final sg.bigo.arch.mvvm.w<d9n> m36820ak() {
        return this.f35964x;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<t19> m36821bk() {
        return this.f35963w;
    }

    @NotNull
    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w<iwf> m36822ck() {
        return this.f35962v;
    }

    @Override // video.like.rd8
    /* renamed from: wa */
    public final PublishData mo36798wa() {
        return this.f35962v;
    }

    @Override // video.like.rd8
    /* renamed from: xe */
    public final PublishData mo36800xe() {
        return this.f35961u;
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
import sg.bigo.maillogin.pwdLogin.AbstractC12553w;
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
/* loaded from: /tmp/dex1/classes13.dex */
public final class MailForgetPasswordFragment extends CompatBaseFragment<oj1> implements h9k.y {

    @NotNull
    public static final C12535z Companion = new C12535z(null);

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
    public static final class C12525a implements a92 {

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f35910z;

        C12525a(CompatBaseActivity<?> compatBaseActivity) {
            this.f35910z = compatBaseActivity;
        }

        @Override // video.like.a92
        /* renamed from: z */
        public final void mo15602z() {
            this.f35910z.finish();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$b */
    public static final class C12526b implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ iwf f35911y;

        C12526b(iwf iwfVar) {
            this.f35911y = iwfVar;
        }

        /* renamed from: z */
        public final void m36753z() {
            j0k j0kVar = MailForgetPasswordFragment.this.viewModel;
            if (j0kVar != null) {
                iwf iwfVar = this.f35911y;
                j0kVar.e9(new AbstractC12553w.z(new t6m(iwfVar.m43783y(), iwfVar.m43777a(), iwfVar.m43779u(), (short) (iwfVar.m43781w() | 64))));
            }
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$u */
    public static final class C12530u extends n5i {

        /* renamed from: w */
        final /* synthetic */ MailForgetPasswordFragment f35913w;

        /* renamed from: x */
        final /* synthetic */ lxf f35914x;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C12530u(lxf lxfVar, MailForgetPasswordFragment mailForgetPasswordFragment) {
            super(1000L);
            this.f35914x = lxfVar;
            this.f35913w = mailForgetPasswordFragment;
        }

        /* renamed from: z */
        public final void m36754z(@Nullable View view) {
            lxf lxfVar = this.f35914x;
            CharSequence text = lxfVar.f48907y.getText();
            MailForgetPasswordFragment mailForgetPasswordFragment = this.f35913w;
            if (Intrinsics.areEqual(text, mailForgetPasswordFragment.getString(2131890662))) {
                EditText editText = lxfVar.f48903u;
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
                j0kVar.e9(new AbstractC12553w.y(new u29(str)));
            }
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$v */
    public static final class C12531v implements TextWatcher {
        C12531v() {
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
    public static final class C12532w implements TextWatcher {
        C12532w() {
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
    public static final class C12533x implements wf3.a {

        /* renamed from: x */
        final /* synthetic */ iwf f35917x;

        /* renamed from: y */
        final /* synthetic */ MailForgetPasswordFragment f35918y;

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f35919z;

        C12533x(CompatBaseActivity<?> compatBaseActivity, MailForgetPasswordFragment mailForgetPasswordFragment, iwf iwfVar) {
            this.f35919z = compatBaseActivity;
            this.f35918y = mailForgetPasswordFragment;
            this.f35917x = iwfVar;
        }

        public final void onCompleted() {
            this.f35919z.S0();
        }

        public final void onError(@NotNull Throwable th) {
            Intrinsics.checkNotNullParameter(th, "e");
            this.f35918y.onOpFailed(this.f35917x);
        }

        public final void onSubscribe(@NotNull yio yioVar) {
            Intrinsics.checkNotNullParameter(yioVar, "d");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$y */
    public static final class C12534y implements o7b {
        C12534y() {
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
        public final void m36755w() {
            MailForgetPasswordFragment mailForgetPasswordFragment = MailForgetPasswordFragment.this;
            CompatBaseActivity activity = mailForgetPasswordFragment.getActivity();
            if (activity != null) {
                activity.S0();
            }
            mailForgetPasswordFragment.doLoginForward();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment$z */
    public static final class C12535z {
        public C12535z(DefaultConstructorMarker defaultConstructorMarker) {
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
        int selectionEnd = (lxfVar2 == null || (editText3 = lxfVar2.f48904v) == null) ? -1 : editText3.getSelectionEnd();
        if (this.pwdShowed) {
            lxf lxfVar3 = this.binding;
            if (lxfVar3 != null && (imageView2 = lxfVar3.f48900c) != null) {
                imageView2.setImageResource(2131236514);
            }
            lxf lxfVar4 = this.binding;
            editText = lxfVar4 != null ? lxfVar4.f48904v : null;
            if (editText != null) {
                editText.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
            }
        } else {
            lxf lxfVar5 = this.binding;
            if (lxfVar5 != null && (imageView = lxfVar5.f48900c) != null) {
                imageView.setImageResource(2131236513);
            }
            lxf lxfVar6 = this.binding;
            editText = lxfVar6 != null ? lxfVar6.f48904v : null;
            if (editText != null) {
                editText.setTransformationMethod(PasswordTransformationMethod.getInstance());
            }
        }
        if (selectionEnd <= 0 || (lxfVar = this.binding) == null || (editText2 = lxfVar.f48904v) == null) {
            return;
        }
        editText2.setSelection(selectionEnd);
    }

    private final void checkFinish() {
        SmsVerifyButton smsVerifyButton;
        ensureHideKeyboard();
        enf.y().w(34);
        lxf lxfVar = this.binding;
        if (Intrinsics.areEqual((lxfVar == null || (smsVerifyButton = lxfVar.f48907y) == null) ? null : smsVerifyButton.getText(), getString(2131890662))) {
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
                public final void m53347x(MaterialDialog materialDialog, DialogAction dialogAction) {
                    MailForgetPasswordFragment.checkFinish$lambda$13(this.f59828z, materialDialog, dialogAction);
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
            CharSequence text = lxfVar.f48904v.getText();
            CharSequence charSequence = "";
            if (text == null) {
                text = "";
            } else {
                Intrinsics.checkNotNull(text);
            }
            CharSequence text2 = lxfVar.f48903u.getText();
            if (text2 != null) {
                Intrinsics.checkNotNull(text2);
                charSequence = text2;
            }
            lxfVar.f48901d.setEnabled(text.length() >= 6 && charSequence.length() == 6);
        }
    }

    private final void checkVideoCommunityEntrance(int i) {
        d6n.x(rrp.w(), i, new C12534y());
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
            PublishData<Boolean> publishDataMo36782Rc = j0kVar.mo36782Rc();
            bxd viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            publishDataMo36782Rc.v(viewLifecycleOwner, new g1i() { // from class: video.like.svf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$8(this.f55771z, ((Boolean) obj).booleanValue());
                }
            });
            PublishData<t19> publishDataMo36784Vg = j0kVar.mo36784Vg();
            bxd viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            publishDataMo36784Vg.v(viewLifecycleOwner2, new g1i() { // from class: video.like.tvf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$9(this.f56854z, (t19) obj);
                }
            });
            PublishData<iwf> publishDataMo36798wa = j0kVar.mo36798wa();
            bxd viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            publishDataMo36798wa.v(viewLifecycleOwner3, new g1i() { // from class: video.like.uvf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$10(this.f57781z, (iwf) obj);
                }
            });
            PublishData<Integer> publishDataMo36800xe = j0kVar.mo36800xe();
            bxd viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            publishDataMo36800xe.v(viewLifecycleOwner4, new g1i() { // from class: video.like.vvf
                public final void onChanged(Object obj) {
                    MailForgetPasswordFragment.initObserve$lambda$12$lambda$11(this.f58958z, ((Integer) obj).intValue());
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
        AccountSwitcher.c(iwfVar.m43778b(), 100, activity, iwfVar.m43780v()).f(new C12533x(activity, mailForgetPasswordFragment, iwfVar));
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
        if (t19Var.m50752y() == 522) {
            pkp.w(c8m.e(2131891370, new Object[]{t19Var.m50753z()}), 1);
        } else {
            mailForgetPasswordFragment.showToast(p6m.z(t19Var.m50752y(), mailForgetPasswordFragment.getActivity()), 1);
            mailForgetPasswordFragment.resetCountDown();
        }
    }

    private final void initView() {
        h9k h9kVar;
        final lxf lxfVar = this.binding;
        if (lxfVar != null) {
            TextView textView = lxfVar.f48902f;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            omr.x(textView);
            lxfVar.f48899b.setOnClickListener(new View.OnClickListener() { // from class: video.like.xvf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$2(this.f60915z, view);
                }
            });
            lxfVar.f48900c.setOnClickListener(new View.OnClickListener() { // from class: video.like.yvf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$3(this.f61910z, view);
                }
            });
            View.OnFocusChangeListener onFocusChangeListener = new View.OnFocusChangeListener() { // from class: video.like.zvf
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$4(lxfVar, view, z);
                }
            };
            EditText editText = lxfVar.f48903u;
            editText.setOnFocusChangeListener(onFocusChangeListener);
            editText.addTextChangedListener(new C12532w());
            View.OnFocusChangeListener onFocusChangeListener2 = new View.OnFocusChangeListener() { // from class: video.like.awf
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view, boolean z) {
                    MailForgetPasswordFragment.initView$lambda$7$lambda$5(lxfVar, view, z);
                }
            };
            EditText editText2 = lxfVar.f48904v;
            editText2.setOnFocusChangeListener(onFocusChangeListener2);
            editText2.addTextChangedListener(new C12531v());
            lxfVar.f48907y.setOnClickListener(new C12530u(lxfVar, this));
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
            lxfVar.f48901d.setOnClickListener(new View.OnClickListener() { // from class: video.like.bwf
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
            j0kVar.e9(new AbstractC12553w.w());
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
            lxfVar.f48905w.setBackgroundResource(2131101404);
        } else {
            lxfVar.f48905w.setBackgroundResource(2131100564);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$5(lxf lxfVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(lxfVar, "$this_apply");
        if (z) {
            lxfVar.f48906x.setBackgroundResource(2131101404);
        } else {
            lxfVar.f48906x.setBackgroundResource(2131100564);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$7$lambda$6(lxf lxfVar, MailForgetPasswordFragment mailForgetPasswordFragment, View view) {
        Intrinsics.checkNotNullParameter(lxfVar, "$this_apply");
        Intrinsics.checkNotNullParameter(mailForgetPasswordFragment, "this$0");
        enf.y().w(337);
        CharSequence text = lxfVar.f48903u.getText();
        if (text == null) {
            text = "";
        }
        CharSequence text2 = lxfVar.f48904v.getText();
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
            j0kVar.e9(new AbstractC12553w.z(new t6m(str, string, strY, (short) 0)));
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
        SmsVerifyButton smsVerifyButton = lxfVar != null ? lxfVar.f48907y : null;
        if (smsVerifyButton != null) {
            smsVerifyButton.setEnabled(true);
        }
        lxf lxfVar2 = this.binding;
        SmsVerifyButton smsVerifyButton2 = lxfVar2 != null ? lxfVar2.f48907y : null;
        if (smsVerifyButton2 != null) {
            smsVerifyButton2.setText(getString(2131894264));
        }
        FragmentActivity activity = getActivity();
        lxf lxfVar3 = this.binding;
        sg.bigo.live.login.b.L(lxfVar3 != null ? lxfVar3.f48901d : null, activity);
    }

    public void onCreate(@Nullable Bundle bundle) {
        C12551u c12551u;
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        String str = null;
        if (activity != null) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            c12551u = (C12551u) r.y(activity, new C12552v()).z(C12551u.class);
        } else {
            c12551u = null;
        }
        this.viewModel = c12551u;
        Bundle arguments = getArguments();
        String string = arguments != null ? arguments.getString("extra_email_address") : null;
        if (string == null) {
            string = "";
        }
        this.emailAddress = string;
        if (string.length() == 0) {
            j0k j0kVar = this.viewModel;
            if (j0kVar != null) {
                j0kVar.e9(new AbstractC12553w.w());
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
            return lxfVar.m45813w();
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
        j0kVar.e9(new AbstractC12553w.w());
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
        tjf.x(TAG, "login with pin code failed " + iwfVar.m43778b());
        int iM43778b = iwfVar.m43778b();
        str = "";
        if (iM43778b == 25) {
            try {
                sf3 sf3Var = new sf3();
                String strM43784z = iwfVar.m43784z();
                if (strM43784z != null) {
                    str = strM43784z;
                }
                sf3Var.m50262f(str);
                if (sf3Var.m50264v() != null) {
                    h0.i0(sf3Var, activity);
                } else if (sf3Var.m50268z()) {
                    slf slfVar = new slf();
                    slfVar.m50372d(activity);
                    slfVar.m50371c();
                    slfVar.m50374f(sf3Var.m50258b());
                    slfVar.m50373e(yk3.u());
                    slfVar.m50377i(String.valueOf(sf3Var.m50261e()));
                    slfVar.m50376h(sf3Var.m50265w());
                    slfVar.m50375g(new C12525a(activity));
                    slfVar.m50383z().show(activity);
                } else {
                    hrp.x("USER_COMPLAIN", "doLogin :parseJson success : " + sf3Var);
                    showToast(p6m.z(iwfVar.m43778b(), activity), 1);
                }
            } catch (Exception unused) {
                tjf.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                showToast(p6m.z(iwfVar.m43778b(), activity), 1);
            }
        } else if (iM43778b == 401) {
            showToast(2131892119, 0);
        } else if (iM43778b == 421) {
            NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
            String strM43784z2 = iwfVar.m43784z();
            Map<String, String> mapM43782x = iwfVar.m43782x();
            zVar.getClass();
            NonormalDeviceVerifyChannelActivity.z.z(activity, strM43784z2, mapM43782x);
        } else if (iM43778b == 426) {
            AccountDeletingDialog.z zVar2 = AccountDeletingDialog.Companion;
            FragmentManager supportFragmentManager = activity.getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            String strM43784z3 = iwfVar.m43784z();
            str = strM43784z3 != null ? strM43784z3 : "";
            C12526b c12526b = new C12526b(iwfVar);
            zVar2.getClass();
            AccountDeletingDialog.z.z(supportFragmentManager, str, "2", c12526b);
        } else if (iM43778b == 463) {
            CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(activity, (CharSequence) null, iwfVar.m43784z(), (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.m51697c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailForgetPasswordFragment.onOpFailed.3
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
                    m59821invoke();
                    return Unit.z;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m59821invoke() {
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
        } else if (iM43778b == 465) {
            LoginCommonErrorDialogKt.z(activity, c8m.d(2131890654));
        } else if (iM43778b != 466) {
            showToast(p6m.z(iwfVar.m43778b(), activity), 1);
        } else {
            LoginCommonErrorDialogKt.z(activity, c8m.d(2131890653));
        }
        if (iwfVar.m43778b() == 13 && Utils.L(activity)) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", "loginWithPinCodeAndResetPasswd");
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
        sg.bigo.live.login.b.A(iwfVar.m43778b(), "3");
    }

    public void onRemainTime(int i) {
        lxf lxfVar = this.binding;
        SmsVerifyButton smsVerifyButton = lxfVar != null ? lxfVar.f48907y : null;
        if (smsVerifyButton != null) {
            smsVerifyButton.setEnabled(false);
        }
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String string = getString(2131891371);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        lxf lxfVar2 = this.binding;
        SmsVerifyButton smsVerifyButton2 = lxfVar2 != null ? lxfVar2.f48907y : null;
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
import com.p007o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.p012ss.android.ttvecamera.TECameraResult;
import com.p012ss.android.ttvecamera.TECameraSettings;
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
import sg.bigo.live.pref.C10764z;
import sg.bigo.live.setting.account.AccountDeletingDialog;
import sg.bigo.live.setting.multiaccount.AccountSwitcher;
import sg.bigo.live.util._ConstraintLayout;
import sg.bigo.maillogin.pwdLogin.AbstractC12553w;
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
/* loaded from: /tmp/dex1/classes13.dex */
public final class MailPasswordLoginFragment extends CompatBaseFragment<oj1> {

    @NotNull
    public static final C12548z Companion = new C12548z(null);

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
    public static final class C12537a implements a92 {

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f35922z;

        C12537a(CompatBaseActivity<?> compatBaseActivity) {
            this.f35922z = compatBaseActivity;
        }

        @Override // video.like.a92
        /* renamed from: z */
        public final void mo15602z() {
            this.f35922z.finish();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$b */
    public static final class C12538b implements LoginByPwdOverRiskLimitDialog.z {

        /* renamed from: y */
        final /* synthetic */ LoginByPwdOverRiskLimitDialog f35923y;

        C12538b(LoginByPwdOverRiskLimitDialog loginByPwdOverRiskLimitDialog) {
            this.f35923y = loginByPwdOverRiskLimitDialog;
        }

        /* renamed from: z */
        public final void m36771z() {
            MailPasswordLoginFragment.this.goToForgetPwdClick();
            this.f35923y.dismissAllowingStateLoss();
            enf.y().w(TECameraSettings.FPS_480);
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$c */
    public static final class C12539c implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ h0k f35925y;

        C12539c(h0k h0kVar) {
            this.f35925y = h0kVar;
        }

        /* renamed from: z */
        public final void m36772z() {
            j0k j0kVar;
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            String str = mailPasswordLoginFragment.emailAddress;
            if (str == null || (j0kVar = mailPasswordLoginFragment.viewModel) == null) {
                return;
            }
            h0k h0kVar = this.f35925y;
            j0kVar.e9(new AbstractC12553w.b(new i0k(str, h0kVar.m42464v(), (short) (h0kVar.m42466x() | 64))));
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$u */
    public static final class C12543u extends n5i {
        C12543u() {
            super(1000L);
        }

        /* renamed from: z */
        public final void m36773z(@Nullable View view) {
            j0k j0kVar;
            Editable text;
            enf.y().w(376);
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            mxf mxfVar = mailPasswordLoginFragment.binding;
            String strValueOf = String.valueOf((mxfVar == null || (text = mxfVar.f49761u.getText()) == null) ? null : StringsKt.u0(text));
            if (mailPasswordLoginFragment.checkMailBeforeNextStop(strValueOf) && (j0kVar = mailPasswordLoginFragment.viewModel) != null) {
                j0kVar.e9(new AbstractC12553w.u(new r29(strValueOf, 0, false, 6, null)));
            }
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$v */
    public static final class C12544v implements TextWatcher {
        C12544v() {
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
    public static final class C12545w implements wf3.a {

        /* renamed from: x */
        final /* synthetic */ h0k f35929x;

        /* renamed from: y */
        final /* synthetic */ MailPasswordLoginFragment f35930y;

        /* renamed from: z */
        final /* synthetic */ CompatBaseActivity<?> f35931z;

        C12545w(CompatBaseActivity<?> compatBaseActivity, MailPasswordLoginFragment mailPasswordLoginFragment, h0k h0kVar) {
            this.f35931z = compatBaseActivity;
            this.f35930y = mailPasswordLoginFragment;
            this.f35929x = h0kVar;
        }

        public final void onCompleted() {
            this.f35931z.S0();
        }

        public final void onError(@NotNull Throwable th) {
            Intrinsics.checkNotNullParameter(th, "e");
            this.f35930y.onOpFailed(this.f35929x);
        }

        public final void onSubscribe(@NotNull yio yioVar) {
            Intrinsics.checkNotNullParameter(yioVar, "d");
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$x */
    public static final class C12546x implements TextWatcher {

        /* renamed from: y */
        final /* synthetic */ mxf f35932y;

        C12546x(mxf mxfVar) {
            this.f35932y = mxfVar;
        }

        @Override // android.text.TextWatcher
        public final void afterTextChanged(@Nullable Editable editable) {
            String string;
            if (editable == null || (string = editable.toString()) == null) {
                string = "";
            }
            MailPasswordLoginFragment mailPasswordLoginFragment = MailPasswordLoginFragment.this;
            if (mailPasswordLoginFragment.isAdded()) {
                this.f35932y.f49756c.setVisibility(string.length() == 0 ? 4 : 0);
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
    public static final class C12547y implements o7b {
        C12547y() {
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        public final void onOpFailed(int i) {
            MailPasswordLoginFragment.this.doLoginForward();
        }

        /* renamed from: w */
        public final void m36774w() {
            MailPasswordLoginFragment.this.doLoginForward();
        }
    }

    /* renamed from: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment$z */
    public static final class C12548z {
        public C12548z(DefaultConstructorMarker defaultConstructorMarker) {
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
        d6n.x(getContext(), i, new C12547y());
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
            Object text = mxfVar.f49761u.getText();
            CharSequence charSequence = "";
            if (text == null) {
                text = "";
            } else {
                Intrinsics.checkNotNull(text);
            }
            CharSequence text2 = mxfVar.f49755b.getText();
            if (text2 != null) {
                Intrinsics.checkNotNull(text2);
                charSequence = text2;
            }
            mxfVar.f49765y.setEnabled(StringsKt.u0(text.toString()).toString().length() > 0 && StringsKt.u0(charSequence.toString()).toString().length() >= 6);
        }
    }

    private final void fillMailAddress() {
        String str = this.emailAddress;
        if (str == null) {
            str = "";
        }
        final mxf mxfVar = this.binding;
        if (mxfVar != null) {
            EditText editText = mxfVar.f49761u;
            editText.setText(str);
            mxfVar.f49756c.setVisibility(str.length() == 0 ? 4 : 0);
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
        Editable text = mxfVar.f49761u.getText();
        if (text == null || text.length() <= 0) {
            mxfVar.f49761u.requestFocus();
        } else {
            mxfVar.f49755b.requestFocus();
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
        String strValueOf = String.valueOf((mxfVar == null || (text = mxfVar.f49761u.getText()) == null) ? null : StringsKt.u0(text));
        if (checkMailBeforeNextStop(strValueOf)) {
            C10764z.m29933x().f29905g.m50401a(strValueOf);
            j0k j0kVar = this.viewModel;
            if (j0kVar != null) {
                j0kVar.e9(new AbstractC12553w.a(new r29(strValueOf, 0, false, 6, null)));
            }
        }
    }

    private final void goToVerifyPage(r29 r29Var) {
        Intent intent = new Intent((Context) getActivity(), (Class<?>) MailPinCodeVerifyActivity.class);
        intent.putExtra("entrance", (r29Var.m49214x() ? EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE : EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE).getEntrance());
        intent.putExtra("mail", r29Var.m49216z());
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
                public final Boolean m59822invoke() {
                    return Boolean.valueOf(mxfVar.f49761u.isFocused());
                }
            };
            EmailSuffixView emailSuffixView = mxfVar.f49760h;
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
                    Editable text = mxfVar.f49761u.getText();
                    if (text == null || (string = text.toString()) == null) {
                        string = "";
                    }
                    int iJ = StringsKt.J(string, "@", 0, false, 6);
                    if (iJ == -1) {
                        mxfVar.f49761u.append(str);
                        Selection.setSelection(mxfVar.f49761u.getText(), string.length());
                        return;
                    }
                    mxfVar.f49761u.setText(((Object) string.subSequence(0, iJ)) + str);
                    Selection.setSelection(mxfVar.f49761u.getText(), iJ);
                }
            });
            emailSuffixView.getRecyclerView().setAdapter(yVar);
            Intrinsics.checkNotNullExpressionValue(emailSuffixView, "viewEmailSuffix");
            emailSuffixView.v(getContext(), getActivity(), false);
            C12546x c12546x = new C12546x(mxfVar);
            EditText editText = mxfVar.f49761u;
            editText.addTextChangedListener(c12546x);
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
        mxfVar.f49760h.u(z);
        View view2 = mxfVar.f49763w;
        if (z) {
            view2.setBackgroundResource(2131101404);
        } else {
            view2.setBackgroundResource(2131100564);
        }
    }

    private final void initObserve() {
        j0k j0kVar = this.viewModel;
        if (j0kVar != null) {
            sg.bigo.arch.mvvm.w wVarMo36797kj = j0kVar.mo36797kj();
            bxd viewLifecycleOwner = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            wVarMo36797kj.v(viewLifecycleOwner, new g1i() { // from class: video.like.twf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$9(this.f56873z, (h0k) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo36781K6 = j0kVar.mo36781K6();
            bxd viewLifecycleOwner2 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            wVarMo36781K6.v(viewLifecycleOwner2, new g1i() { // from class: video.like.uwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$10(this.f57822z, ((Integer) obj).intValue());
                }
            });
            sg.bigo.arch.mvvm.w wVarMo36802z2 = j0kVar.mo36802z2();
            bxd viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            wVarMo36802z2.v(viewLifecycleOwner3, new g1i() { // from class: video.like.vwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$11(this.f58981z, (r29) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo36801xj = j0kVar.mo36801xj();
            bxd viewLifecycleOwner4 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
            wVarMo36801xj.v(viewLifecycleOwner4, new g1i() { // from class: video.like.wwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$12(this.f59875z, (r29) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo36783Sc = j0kVar.mo36783Sc();
            bxd viewLifecycleOwner5 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
            wVarMo36783Sc.v(viewLifecycleOwner5, new g1i() { // from class: video.like.xwf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$13(this.f60961z, (d9n) obj);
                }
            });
            sg.bigo.arch.mvvm.w wVarMo36799x1 = j0kVar.mo36799x1();
            bxd viewLifecycleOwner6 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner6, "getViewLifecycleOwner(...)");
            wVarMo36799x1.v(viewLifecycleOwner6, new g1i() { // from class: video.like.ywf
                public final void onChanged(Object obj) {
                    MailPasswordLoginFragment.initObserve$lambda$15$lambda$14(this.f61950z, ((Integer) obj).intValue());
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
        if (!d9nVar.m39869z() || d9nVar.m39868y() == null) {
            CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
            if (activity != null) {
                activity.S0();
                return;
            }
            return;
        }
        CompatBaseActivity activity2 = mailPasswordLoginFragment.getActivity();
        if (activity2 != null) {
            activity2.mf(d9nVar.m39868y().intValue());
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
        AccountSwitcher.c(h0kVar.m42463u(), 100, activity, h0kVar.m42465w()).f(new C12545w(activity, mailPasswordLoginFragment, h0kVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$2(mxf mxfVar, View view) {
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        mxfVar.f49761u.setText("");
        mxfVar.f49761u.requestFocus();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void initView$lambda$8$lambda$3(mxf mxfVar, View view, boolean z) {
        Intrinsics.checkNotNullParameter(mxfVar, "$this_apply");
        if (z) {
            mxfVar.f49762v.setBackgroundResource(2131101404);
        } else {
            mxfVar.f49762v.setBackgroundResource(2131100564);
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
        String strValueOf = String.valueOf((mxfVar2 == null || (text = mxfVar2.f49761u.getText()) == null) ? null : StringsKt.u0(text));
        mxf mxfVar3 = mailPasswordLoginFragment.binding;
        if (!TextUtils.isEmpty(mxfVar3 != null ? mxfVar3.f49755b.getText() : null) && mailPasswordLoginFragment.isEmailValid()) {
            mailPasswordLoginFragment.emailAddress = strValueOf;
            C10764z.m29933x().f29905g.m50401a(mailPasswordLoginFragment.emailAddress);
            C10764z.m29933x().f30100v.m50401a(mailPasswordLoginFragment.countryCode);
            CompatBaseActivity activity = mailPasswordLoginFragment.getActivity();
            if (activity != null) {
                activity.mf(2131890675);
            }
            Object text2 = mxfVar.f49755b.getText();
            if (text2 == null) {
                text2 = "";
            }
            String str = mailPasswordLoginFragment.emailAddress;
            if (str == null || (j0kVar = mailPasswordLoginFragment.viewModel) == null) {
                return;
            }
            String strY = Utils.Y(text2.toString());
            Intrinsics.checkNotNullExpressionValue(strY, "md5(...)");
            j0kVar.e9(new AbstractC12553w.b(new i0k(str, strY, (short) 0)));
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
            j0kVar.e9(new AbstractC12553w.v());
        }
    }

    private final boolean isEmailValid() {
        EditText editText;
        Editable text;
        mxf mxfVar = this.binding;
        String strValueOf = String.valueOf((mxfVar == null || (editText = mxfVar.f49761u) == null || (text = editText.getText()) == null) ? null : StringsKt.u0(text));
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
        String strM42468z = h0kVar.m42468z();
        if (supportFragmentManager == null || strM42468z == null) {
            return;
        }
        AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
        C12539c c12539c = new C12539c(h0kVar);
        zVar.getClass();
        AccountDeletingDialog.z.z(supportFragmentManager, strM42468z, "1", c12539c);
    }

    private final void showIncorrectPasswordAlert() {
        CompatBaseActivity activity = getActivity();
        if (activity != null) {
            activity.fg(2131892920, c8m.d(2131892919), 2131893235, 2131893062, new MaterialDialog.a() { // from class: video.like.lwf
                /* renamed from: x */
                public final void m45796x(MaterialDialog materialDialog, DialogAction dialogAction) {
                    MailPasswordLoginFragment.showIncorrectPasswordAlert$lambda$24(this.f48883z, materialDialog, dialogAction);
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
            if (mxfVar != null && (textView = mxfVar.f49758f) != null) {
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
            yVar.a(c8m.e(2131887365, new Object[]{r29Var.m49216z()}));
            yVar.H(2131892268);
            yVar.A(2131892443);
            yVar.v(false);
            yVar.z(false);
            yVar.D(new MaterialDialog.a() { // from class: video.like.swf
                /* renamed from: x */
                public final void m50647x(MaterialDialog materialDialog, DialogAction dialogAction) {
                    MailPasswordLoginFragment.showUnregisterDialog$lambda$28$lambda$27(this.f55791z, r29Var, materialDialog, dialogAction);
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
                j0kVar.e9(new AbstractC12553w.x(r29Var));
            }
        }
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void initView() {
        final mxf mxfVar = this.binding;
        if (mxfVar != null) {
            TextView textView = mxfVar.f49759g;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            omr.x(textView);
            initEtEMail();
            mxfVar.f49756c.setOnClickListener(new View.OnClickListener() { // from class: video.like.zwf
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
            EditText editText = mxfVar.f49755b;
            editText.setOnFocusChangeListener(onFocusChangeListener);
            editText.addTextChangedListener(new C12544v());
            enf.y().w(373);
            mxfVar.f49765y.setOnClickListener(new View.OnClickListener() { // from class: video.like.nwf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$5(this.f50669z, mxfVar, view);
                }
            });
            mxfVar.f49758f.setOnClickListener(new View.OnClickListener() { // from class: video.like.owf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$6(this.f51582z, view);
                }
            });
            mxfVar.f49757d.setOnClickListener(new View.OnClickListener() { // from class: video.like.pwf
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    MailPasswordLoginFragment.initView$lambda$8$lambda$7(this.f52738z, view);
                }
            });
            mxfVar.f49764x.setOnClickListener(new C12543u());
        }
    }

    public void onCreate(@Nullable Bundle bundle) {
        C12551u c12551u;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            this.emailAddress = arguments.getString("extra_email_address");
            this.countryCode = arguments.getString("extra_country_code");
        }
        FragmentActivity activity = getActivity();
        if (activity != null) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            c12551u = (C12551u) r.y(activity, new C12552v()).z(C12551u.class);
        } else {
            c12551u = null;
        }
        this.viewModel = c12551u;
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        this.binding = mxf.inflate(layoutInflater, viewGroup, false);
        initView();
        initObserve();
        mxf mxfVar = this.binding;
        if (mxfVar != null) {
            return mxfVar.m46438w();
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
        if (mxfVar == null || (emailSuffixView = mxfVar.f49760h) == null || (keyboardSizeWatcher = emailSuffixView.getKeyboardSizeWatcher()) == null) {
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
        RelativeLayout relativeLayoutM46438w;
        Intrinsics.checkNotNullParameter(h0kVar, "params");
        CompatBaseActivity activity = getActivity();
        if (activity == null || activity.m1()) {
            return;
        }
        CompatBaseActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
        CompatBaseActivity compatBaseActivity = activity2;
        sg.bigo.live.login.b.A(h0kVar.m42463u(), "1");
        compatBaseActivity.S0();
        if (h0kVar.m42463u() == 33) {
            compatBaseActivity.Ui(0, p6m.z(h0kVar.m42463u(), compatBaseActivity), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
        } else if (h0kVar.m42463u() == 23 || h0kVar.m42463u() == 401) {
            Map<Object, Object> mapM42467y = h0kVar.m42467y();
            if (!TypeIntrinsics.isMutableMap(mapM42467y)) {
                mapM42467y = null;
            }
            if (mapM42467y != null && (str = (String) mapM42467y.get("pwd_ck_limit")) != null) {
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
        } else if (h0kVar.m42463u() == 25) {
            try {
                String strM42468z = h0kVar.m42468z();
                if (strM42468z != null && strM42468z.length() != 0) {
                    String strM42468z2 = h0kVar.m42468z();
                    sf3 sf3Var = new sf3();
                    sf3Var.m50262f(strM42468z2);
                    hrp.x("USER_COMPLAIN", "MOBILE_SDK_VERSION_CODE : 4631");
                    if (sf3Var.m50264v() != null) {
                        h0.i0(sf3Var, compatBaseActivity);
                    } else if (sf3Var.m50268z()) {
                        slf slfVar = new slf();
                        slfVar.m50372d(compatBaseActivity);
                        slfVar.m50371c();
                        slfVar.m50374f(sf3Var.m50258b());
                        slfVar.m50373e(yk3.u());
                        slfVar.m50377i(String.valueOf(sf3Var.m50261e()));
                        slfVar.m50376h(sf3Var.m50265w());
                        slfVar.m50375g(new C12537a(compatBaseActivity));
                        slfVar.m50383z().show(compatBaseActivity);
                    } else {
                        tjf.x("USER_COMPLAIN", "parseJson success : " + sf3Var);
                        if (!TextUtils.isEmpty(sf3Var.m50263u())) {
                            strM42468z2 = sf3Var.m50263u();
                        }
                        hrp.x("USER_COMPLAIN", "no complain :desc == empty -> " + TextUtils.isEmpty(strM42468z2));
                        compatBaseActivity.dj(0, strM42468z2, (s73) null, (DialogInterface.OnDismissListener) null);
                    }
                }
                compatBaseActivity.dj(0, c8m.d(2131891716), (s73) null, (DialogInterface.OnDismissListener) null);
                return;
            } catch (Exception unused) {
                tjf.x("USER_COMPLAIN", "no complain :parse fail");
                compatBaseActivity.dj(0, c8m.d(2131891716), (s73) null, (DialogInterface.OnDismissListener) null);
            }
        } else if (h0kVar.m42463u() == 426) {
            showAccountDeletingDialog(h0kVar);
        } else if (h0kVar.m42463u() == 454) {
            LoginByPwdOverRiskLimitDialog loginByPwdOverRiskLimitDialog = new LoginByPwdOverRiskLimitDialog();
            loginByPwdOverRiskLimitDialog.setCallBack(new C12538b(loginByPwdOverRiskLimitDialog));
            mxf mxfVar = this.binding;
            Context context = (mxfVar == null || (relativeLayoutM46438w = mxfVar.m46438w()) == null) ? null : relativeLayoutM46438w.getContext();
            intOrNull = context instanceof CompatBaseActivity ? (CompatBaseActivity) context : null;
            if (intOrNull != null) {
                loginByPwdOverRiskLimitDialog.show(intOrNull);
            }
            enf.y().w(479);
        } else if (h0kVar.m42463u() == 421) {
            NonormalDeviceVerifyChannelActivity.z zVar = NonormalDeviceVerifyChannelActivity.l0;
            String strM42468z3 = h0kVar.m42468z();
            CompatBaseActivity compatBaseActivityM42467y = h0kVar.m42467y();
            intOrNull = TypeIntrinsics.isMutableMap(compatBaseActivityM42467y) ? compatBaseActivityM42467y : null;
            zVar.getClass();
            NonormalDeviceVerifyChannelActivity.z.z(compatBaseActivity, strM42468z3, intOrNull);
        } else if (h0kVar.m42463u() == 463) {
            CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(compatBaseActivity, (CharSequence) null, h0kVar.m42468z(), (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.m51697c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.pwdLogin.MailPasswordLoginFragment.onOpFailed.3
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
                    m59823invoke();
                    return Unit.z;
                }

                /* renamed from: invoke, reason: collision with other method in class */
                public final void m59823invoke() {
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
        } else if (h0kVar.m42463u() == 465) {
            LoginCommonErrorDialogKt.z(compatBaseActivity, c8m.d(2131890654));
        } else if (h0kVar.m42463u() == 466) {
            LoginCommonErrorDialogKt.z(compatBaseActivity, c8m.d(2131890653));
        } else {
            compatBaseActivity.Ui(0, p6m.z(h0kVar.m42463u(), compatBaseActivity), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
        }
        if (h0kVar.m42463u() == 13 && Utils.L(compatBaseActivity)) {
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

## sg/bigo/maillogin/verifycode/C12566u.java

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
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12566u extends n5i {

    /* renamed from: x */
    final /* synthetic */ MailPinCodeVerifyActivity f35996x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C12566u(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        super(1000L);
        this.f35996x = mailPinCodeVerifyActivity;
    }

    /* renamed from: z */
    public final void m36866z(@Nullable View view) {
        MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f35996x;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f35975h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(370);
        MailPinCodeVerifyActivity.m36860zj(mailPinCodeVerifyActivity);
    }
}

~~~

## sg/bigo/maillogin/verifycode/C12567v.java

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
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12567v extends n5i {

    /* renamed from: x */
    final /* synthetic */ MailPinCodeVerifyActivity f35997x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    C12567v(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        super(1000L);
        this.f35997x = mailPinCodeVerifyActivity;
    }

    /* renamed from: z */
    public final void m36867z(@Nullable View view) {
        MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
        MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f35997x;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f35975h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(387);
        if (mailPinCodeVerifyActivity.f35988u0 == null) {
            mailPinCodeVerifyActivity.f35988u0 = new MailLoginVerifyHintHalfDialog();
        }
        MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog2 = mailPinCodeVerifyActivity.f35988u0;
        if (mailLoginVerifyHintHalfDialog2 == null || mailLoginVerifyHintHalfDialog2.isAdded() || (mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f35988u0) == null) {
            return;
        }
        mailLoginVerifyHintHalfDialog.show(mailPinCodeVerifyActivity.getSupportFragmentManager(), "MailPinCodeVerifyActivity");
    }
}

~~~

## sg/bigo/maillogin/verifycode/C12568w.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.maillogin.verifycode;

import android.text.Editable;
import android.text.TextWatcher;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* renamed from: sg.bigo.maillogin.verifycode.w */
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12568w implements TextWatcher {

    /* renamed from: z */
    final /* synthetic */ MailPinCodeVerifyActivity f35998z;

    C12568w(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        this.f35998z = mailPinCodeVerifyActivity;
    }

    @Override // android.text.TextWatcher
    public final void afterTextChanged(@NotNull Editable editable) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(editable, "s");
        int length = editable.length();
        MailPinCodeVerifyActivity mailPinCodeVerifyActivity = this.f35998z;
        if (length == 6) {
            mailPinCodeVerifyActivity.m36845Kj();
        }
        mailPinCodeVerifyActivity.f35986s0 = true;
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

## sg/bigo/maillogin/verifycode/C12569x.java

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
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12569x implements dqa {

    /* renamed from: z */
    final /* synthetic */ MailPinCodeVerifyActivity f35999z;

    C12569x(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        this.f35999z = mailPinCodeVerifyActivity;
    }

    /* renamed from: T0 */
    public final void m36868T0(int i) {
        CompatBaseActivity compatBaseActivity = this.f35999z;
        compatBaseActivity.S0();
        if (i == 522) {
            pkp.w(compatBaseActivity.getString(2131891370, ((MailPinCodeVerifyActivity) compatBaseActivity).f35979l0), 1);
        } else {
            compatBaseActivity.Ui(0, p6m.z(i, compatBaseActivity), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            MailPinCodeVerifyActivity.m36843Ij(compatBaseActivity);
        }
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: d3 */
    public final void m36869d3(int i, @Nullable HashMap map) {
        CompatBaseActivity compatBaseActivity = this.f35999z;
        compatBaseActivity.S0();
        pkp.w(compatBaseActivity.getString(2131891370, ((MailPinCodeVerifyActivity) compatBaseActivity).f35979l0), 1);
    }
}

~~~

## sg/bigo/maillogin/verifycode/C12571z.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY

~~~java
package sg.bigo.maillogin.verifycode;

import android.os.IBinder;
import android.os.RemoteException;
import org.jetbrains.annotations.Nullable;
import sg.bigo.likee.login.EMailVerifyCodeEntrance;
import video.like.o7b;

/* renamed from: sg.bigo.maillogin.verifycode.z */
/* loaded from: /tmp/dex1/classes13.dex */
public final class C12571z implements o7b {

    /* renamed from: z */
    final /* synthetic */ MailLoginHelper f36005z;

    C12571z(MailLoginHelper mailLoginHelper) {
        this.f36005z = mailLoginHelper;
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    public final void onOpFailed(int i) throws RemoteException {
        MailLoginHelper mailLoginHelper = this.f36005z;
        if (mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
            MailLoginHelper.m36827y(mailLoginHelper);
        }
    }

    /* renamed from: w */
    public final void m36870w() throws RemoteException {
        MailLoginHelper mailLoginHelper = this.f36005z;
        if (mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE || mailLoginHelper.f35968z.mo36865k() == EMailVerifyCodeEntrance.OPERATION_LOGIN_PIN_CODE) {
            MailLoginHelper.m36827y(mailLoginHelper);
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
import sg.bigo.live.pref.C10764z;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class MailLoginHelper {

    /* renamed from: y */
    @NotNull
    private final CompatBaseActivity<?> f35967y;

    /* renamed from: z */
    @NotNull
    private final vca f35968z;

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$w */
    public static final class C12557w implements zua {

        /* renamed from: y */
        final /* synthetic */ short f35969y;

        C12557w(short s2) {
            this.f35969y = s2;
        }

        /* renamed from: Wc */
        public final void m36831Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) {
            MailLoginHelper mailLoginHelper = MailLoginHelper.this;
            if (mailLoginHelper.f35967y.m1()) {
                return;
            }
            int i2 = AccountSwitcher.w;
            AccountSwitcher.c(i, 100, mailLoginHelper.f35967y, z).f(new C12570y(MailLoginHelper.this, i, str, this.f35969y, map));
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
        public final void m36832f4(@Nullable Map<Object, Object> map) {
            MailLoginHelper mailLoginHelper = MailLoginHelper.this;
            if (mailLoginHelper.f35967y.m1()) {
                return;
            }
            mailLoginHelper.f35967y.S0();
            long jCurrentTimeMillis = (System.currentTimeMillis() - mailLoginHelper.f35968z.mo36862H0()) / 1000;
            enf enfVarY = enf.y();
            EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = mailLoginHelper.f35968z.mo36865k();
            Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
            int i = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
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
            mailLoginHelper.f35967y.setResult(-1);
            sg.bigo.sdk.blivestat.u.H().a0(mailLoginHelper.f35967y.getApplicationContext(), "email");
            try {
                yk3.A();
                yk3.K(mailLoginHelper.f35968z.mo36861G0());
                C10764z.m29933x().f29892f.m50401a(mailLoginHelper.f35968z.mo36861G0());
            } catch (YYServiceUnboundException unused) {
            }
            sg.bigo.sdk.blivestat.u.H().a0(mailLoginHelper.f35967y, "email");
            MailLoginHelper.m36828z(mailLoginHelper);
            b.I(100, false);
            b.B("2");
            CompatBaseActivity unused2 = mailLoginHelper.f35967y;
            hnf.y(11);
            b.H();
        }

        /* renamed from: z4 */
        public final void m36833z4() {
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$x */
    public static final class C12558x implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ short f35971y;

        C12558x(short s2) {
            this.f35971y = s2;
        }

        /* renamed from: z */
        public final void m36834z() {
            MailLoginHelper.this.m36823b((short) (this.f35971y | 64));
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$y */
    public static final class C12559y implements a92 {
        C12559y() {
        }

        @Override // video.like.a92
        /* renamed from: z */
        public final void mo15602z() {
            MailLoginHelper.this.f35967y.finish();
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailLoginHelper$z */
    public static final class C12560z {
        public C12560z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C12560z(null);
    }

    public MailLoginHelper(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f35968z = vcaVar;
        this.f35967y = vcaVar.getActivity();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public final void m36823b(short s2) {
        vca vcaVar = this.f35968z;
        if (TextUtils.isEmpty(vcaVar.mo36864J0()) || TextUtils.isEmpty(vcaVar.mo36861G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f35967y;
        compatBaseActivity.mf(2131893378);
        try {
            s23.c(vcaVar.mo36861G0(), LoginLbsAuthType.PIN_CODE.intValue(), vcaVar.mo36864J0(), s2, new C12557w(s2));
        } catch (YYServiceUnboundException unused) {
            if (compatBaseActivity.m1()) {
                return;
            }
            compatBaseActivity.S0();
        }
    }

    /* renamed from: y */
    public static final void m36827y(MailLoginHelper mailLoginHelper) {
        new LoginForwardInterseptor(100, 2, false, mailLoginHelper.f35967y, (String) null).execute();
    }

    /* renamed from: z */
    public static final void m36828z(MailLoginHelper mailLoginHelper) {
        int iA;
        mailLoginHelper.getClass();
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
            iA = 0;
        }
        d6n.x(mailLoginHelper.f35967y.getApplicationContext(), iA, new C12571z(mailLoginHelper));
    }

    /* renamed from: a */
    public final void m36829a() {
        m36823b((short) 0);
    }

    /* renamed from: u */
    public final void m36830u(int i, @Nullable String str, short s2, @Nullable Map<Object, Object> map) {
        String str2 = str;
        b.A(i, "2");
        CompatBaseActivity<?> compatBaseActivity = this.f35967y;
        compatBaseActivity.S0();
        if (i == 25) {
            try {
                sf3 sf3Var = new sf3();
                if (str2 == null) {
                    str2 = "";
                }
                sf3Var.m50262f(str2);
                if (sf3Var.m50264v() != null) {
                    h0.i0(sf3Var, compatBaseActivity);
                } else if (sf3Var.m50268z()) {
                    slf slfVar = new slf();
                    slfVar.m50372d(compatBaseActivity);
                    slfVar.m50371c();
                    slfVar.m50374f(sf3Var.m50258b());
                    slfVar.m50373e(yk3.u());
                    slfVar.m50377i(String.valueOf(sf3Var.m50261e()));
                    slfVar.m50376h(sf3Var.m50265w());
                    slfVar.m50375g(new C12559y());
                    slfVar.m50383z().show(compatBaseActivity);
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
                CommonDialog commonDialogY = sg.bigo.uicomponent.dialog.z.y(this.f35967y, (CharSequence) null, str, (View) null, (_ConstraintLayout) null, CollectionsKt.S(new Pair(ButtonType.MATERIAL_STRONG_RED, c8m.d(2131892349))), (cg5) null, ui9.m51697c(new Function1<dzd, Unit>() { // from class: sg.bigo.maillogin.verifycode.MailLoginHelper$onOpFailed$3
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
                        m59824invoke();
                        return Unit.z;
                    }

                    /* renamed from: invoke, reason: collision with other method in class */
                    public final void m59824invoke() {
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
            C12558x c12558x = new C12558x(s2);
            zVar2.getClass();
            AccountDeletingDialog.z.z(supportFragmentManager2, str2, "2", c12558x);
        }
        if (i == 13 && Utils.L(compatBaseActivity)) {
            Bundle bundle = new Bundle();
            bundle.putString("EXTRA", "LoginHelper:usePinForLogin");
            sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
        }
        b.G();
        if (i == 524) {
            this.f35968z.mo36863I0();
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
import com.p007o.zzz.imchat.chathistory.ChatHistoryFragment;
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
/* loaded from: /tmp/dex1/classes13.dex */
public final class MailPinCodeVerifyActivity extends BaseLoginActivity implements View.OnClickListener {

    /* renamed from: g0 */
    private kxf f35974g0;

    /* renamed from: h0 */
    private EMailVerifyCodeEntrance f35975h0;

    /* renamed from: i0 */
    @Nullable
    private h9k f35976i0;

    /* renamed from: j0 */
    private long f35977j0;

    /* renamed from: k0 */
    private int f35978k0;

    /* renamed from: l0 */
    @Nullable
    private String f35979l0;

    /* renamed from: m0 */
    @Nullable
    private String f35980m0;

    /* renamed from: n0 */
    @Nullable
    private vmf f35981n0;

    /* renamed from: o0 */
    @Nullable
    private wcp f35982o0;

    /* renamed from: p0 */
    @Nullable
    private nxl f35983p0;

    /* renamed from: q0 */
    @Nullable
    private s4q f35984q0;

    /* renamed from: r0 */
    @Nullable
    private MailLoginHelper f35985r0;

    /* renamed from: s0 */
    private boolean f35986s0;

    /* renamed from: t0 */
    private boolean f35987t0;

    /* renamed from: u0 */
    @Nullable
    private MailLoginVerifyHintHalfDialog f35988u0;

    /* renamed from: v0 */
    private boolean f35989v0;

    /* renamed from: w0 */
    @NotNull
    private CountDownTimer f35990w0 = new CountDownTimerC12561v();

    /* renamed from: x0 */
    @NotNull
    private final h9k.y f35991x0 = new C12563x();

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$v */
    public static final class CountDownTimerC12561v extends CountDownTimer {
        CountDownTimerC12561v() {
            super(120000L, 1000L);
        }

        @Override // android.os.CountDownTimer
        public final void onFinish() {
            MailLoginVerifyHintHalfDialog mailLoginVerifyHintHalfDialog;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
            MailPinCodeVerifyActivity mailPinCodeVerifyActivity = MailPinCodeVerifyActivity.this;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f35975h0;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance3 = null;
            if (eMailVerifyCodeEntrance2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                eMailVerifyCodeEntrance2 = null;
            }
            if (eMailVerifyCodeEntrance != eMailVerifyCodeEntrance2) {
                EMailVerifyCodeEntrance eMailVerifyCodeEntrance4 = EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE;
                EMailVerifyCodeEntrance eMailVerifyCodeEntrance5 = mailPinCodeVerifyActivity.f35975h0;
                if (eMailVerifyCodeEntrance5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                } else {
                    eMailVerifyCodeEntrance3 = eMailVerifyCodeEntrance5;
                }
                if (eMailVerifyCodeEntrance4 != eMailVerifyCodeEntrance3) {
                    return;
                }
            }
            if (mailPinCodeVerifyActivity.f35989v0) {
                return;
            }
            if (mailPinCodeVerifyActivity.f35988u0 == null || !((mailLoginVerifyHintHalfDialog = mailPinCodeVerifyActivity.f35988u0) == null || mailLoginVerifyHintHalfDialog.isVisible())) {
                wcp wcpVar = mailPinCodeVerifyActivity.f35982o0;
                if (wcpVar != null) {
                    wcpVar.m53024c();
                }
                mailPinCodeVerifyActivity.f35989v0 = true;
            }
        }

        @Override // android.os.CountDownTimer
        public final void onTick(long j) {
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$w */
    public static final class C12562w implements vca {
        C12562w() {
        }

        @Override // video.like.vca
        @Nullable
        /* renamed from: G0 */
        public final String mo36861G0() {
            return MailPinCodeVerifyActivity.this.f35979l0;
        }

        @Override // video.like.vca
        /* renamed from: H0 */
        public final long mo36862H0() {
            return MailPinCodeVerifyActivity.this.f35977j0;
        }

        @Override // video.like.vca
        /* renamed from: I0 */
        public final void mo36863I0() {
            MailPinCodeVerifyActivity.m36843Ij(MailPinCodeVerifyActivity.this);
        }

        @Override // video.like.vca
        @Nullable
        /* renamed from: J0 */
        public final String mo36864J0() {
            return MailPinCodeVerifyActivity.m36858xj(MailPinCodeVerifyActivity.this);
        }

        @Override // video.like.vca
        @NotNull
        public final CompatBaseActivity<?> getActivity() {
            return MailPinCodeVerifyActivity.this;
        }

        @Override // video.like.vca
        @Nullable
        public final String getCountryCode() {
            return MailPinCodeVerifyActivity.this.f35980m0;
        }

        @Override // video.like.vca
        @NotNull
        /* renamed from: k */
        public final EMailVerifyCodeEntrance mo36865k() {
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = MailPinCodeVerifyActivity.this.f35975h0;
            if (eMailVerifyCodeEntrance != null) {
                return eMailVerifyCodeEntrance;
            }
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            return null;
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$x */
    public static final class C12563x implements h9k.y {
        C12563x() {
        }

        public final void onFinish() {
            MailPinCodeVerifyActivity.this.m36846Lj();
        }

        public final void onRemainTime(int i) {
            MailPinCodeVerifyActivity.m36842Hj(MailPinCodeVerifyActivity.this, i);
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$y */
    public /* synthetic */ class C12564y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f35995z;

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
            f35995z = iArr;
        }
    }

    /* renamed from: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$z */
    public static final class C12565z {
        public C12565z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C12565z(null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Hj */
    public static final void m36842Hj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, long j) {
        kxf kxfVar = mailPinCodeVerifyActivity.f35974g0;
        kxf kxfVar2 = null;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        if (kxfVar.f47939b.getVisibility() == 0) {
            kxf kxfVar3 = mailPinCodeVerifyActivity.f35974g0;
            if (kxfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar3 = null;
            }
            kxfVar3.f47939b.setEnabled(false);
            kxf kxfVar4 = mailPinCodeVerifyActivity.f35974g0;
            if (kxfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                kxfVar2 = kxfVar4;
            }
            kxfVar2.f47939b.setText(mailPinCodeVerifyActivity.getString(2131891371, String.valueOf(j)));
        }
    }

    /* renamed from: Ij */
    public static final void m36843Ij(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        h9k h9kVar = mailPinCodeVerifyActivity.f35976i0;
        if (h9kVar != null) {
            h9kVar.w();
        }
        h9k h9kVar2 = mailPinCodeVerifyActivity.f35976i0;
        if (h9kVar2 != null) {
            h9kVar2.c(PinCodeType.UNKNOWN);
        }
        mailPinCodeVerifyActivity.m36846Lj();
    }

    /* renamed from: Jj */
    private final void m36844Jj() {
        wcp wcpVar = this.f35982o0;
        if (wcpVar != null) {
            Intrinsics.checkNotNull(wcpVar);
            if (!wcpVar.m53029y()) {
                wcp wcpVar2 = this.f35982o0;
                if (wcpVar2 != null) {
                    wcpVar2.m53028x();
                    return;
                }
                return;
            }
        }
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f35975h0;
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
            public final void m42402x(MaterialDialog materialDialog, DialogAction dialogAction) {
                MailPinCodeVerifyActivity.m36852rj(this.f43892z, materialDialog, dialogAction);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Kj */
    public final void m36845Kj() throws NumberFormatException {
        Enum r0 = this.f35975h0;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            r0 = null;
        }
        switch (C12564y.f35995z[r0.ordinal()]) {
            case 1:
                nxl nxlVar = this.f35983p0;
                if (nxlVar != null) {
                    nxlVar.m47007d();
                    break;
                }
                break;
            case 2:
            case 3:
                MailLoginHelper mailLoginHelper = this.f35985r0;
                if (mailLoginHelper != null) {
                    mailLoginHelper.m36829a();
                    break;
                }
                break;
            case 4:
            case 5:
            case 6:
            case 7:
                s4q s4qVar = this.f35984q0;
                if (s4qVar != null) {
                    EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f35975h0;
                    if (eMailVerifyCodeEntrance == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                        eMailVerifyCodeEntrance = null;
                    }
                    s4qVar.m50136x(eMailVerifyCodeEntrance);
                    break;
                }
                break;
        }
        int i = this.f35978k0;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f35975h0;
        if (eMailVerifyCodeEntrance2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance2 = null;
        }
        boolean z = this.f35987t0;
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
    public final void m36846Lj() {
        kxf kxfVar = this.f35974g0;
        kxf kxfVar2 = null;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        if (kxfVar.f47939b.getVisibility() == 0) {
            kxf kxfVar3 = this.f35974g0;
            if (kxfVar3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar3 = null;
            }
            kxfVar3.f47939b.setEnabled(true);
            kxf kxfVar4 = this.f35974g0;
            if (kxfVar4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                kxfVar2 = kxfVar4;
            }
            kxfVar2.f47939b.setText(2131894264);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: mj */
    public static boolean m36847mj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i, KeyEvent keyEvent) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
        Intrinsics.checkNotNullParameter(keyEvent, "event");
        if (66 != i || keyEvent.getAction() != 0) {
            return false;
        }
        mailPinCodeVerifyActivity.getClass();
        if (editText.getText().length() == 6) {
            mailPinCodeVerifyActivity.m36845Kj();
        } else {
            pkp.w(mailPinCodeVerifyActivity.getString(2131891374), 0);
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: nj */
    public static boolean m36848nj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, EditText editText, int i) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        Intrinsics.checkNotNullParameter(editText, "$pinCodeEt");
        if (i != 6) {
            return false;
        }
        mailPinCodeVerifyActivity.getClass();
        if (editText.getText().length() == 6) {
            mailPinCodeVerifyActivity.m36845Kj();
        } else {
            pkp.w(mailPinCodeVerifyActivity.getString(2131891374), 0);
        }
        return true;
    }

    /* renamed from: oj */
    public static void m36849oj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        wcp wcpVar = mailPinCodeVerifyActivity.f35982o0;
        if (wcpVar != null) {
            wcpVar.m53024c();
        }
    }

    /* renamed from: pj */
    public static void m36850pj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        mailPinCodeVerifyActivity.m36844Jj();
    }

    /* renamed from: qj */
    public static void m36851qj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        mailPinCodeVerifyActivity.m36844Jj();
    }

    /* renamed from: rj */
    public static void m36852rj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity, MaterialDialog materialDialog, DialogAction dialogAction) {
        Intrinsics.checkNotNullParameter(mailPinCodeVerifyActivity, "this$0");
        Intrinsics.checkNotNullParameter(materialDialog, "dialog");
        Intrinsics.checkNotNullParameter(dialogAction, "which");
        if (dialogAction != DialogAction.NEGATIVE) {
            mailPinCodeVerifyActivity.fi();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = mailPinCodeVerifyActivity.f35975h0;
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
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = mailPinCodeVerifyActivity.f35975h0;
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
    public static final String m36858xj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        kxf kxfVar = mailPinCodeVerifyActivity.f35974g0;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        Object text = kxfVar.f47947y.getText();
        if (text == null) {
            text = "";
        }
        return text.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zj */
    public static final void m36860zj(MailPinCodeVerifyActivity mailPinCodeVerifyActivity) {
        byte value;
        if (TextUtils.isEmpty(mailPinCodeVerifyActivity.f35979l0)) {
            String string = mailPinCodeVerifyActivity.getString(2131887368, mailPinCodeVerifyActivity.f35979l0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            pkp.w(string, 1);
            return;
        }
        h9k h9kVar = mailPinCodeVerifyActivity.f35976i0;
        if (h9kVar == null) {
            return;
        }
        if (h9kVar.e(PinCodeType.UNKNOWN)) {
            pkp.w(mailPinCodeVerifyActivity.getString(2131887373, mailPinCodeVerifyActivity.f35979l0), 1);
            return;
        }
        Enum r0 = mailPinCodeVerifyActivity.f35975h0;
        if (r0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            r0 = null;
        }
        switch (C12564y.f35995z[r0.ordinal()]) {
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
            ktd.x(mailPinCodeVerifyActivity.f35979l0, value, new C12569x(mailPinCodeVerifyActivity));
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
        vmf vmfVar = this.f35981n0;
        if (vmfVar != null) {
            kxf kxfVar = this.f35974g0;
            if (kxfVar == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar = null;
            }
            View view = kxfVar.f47942f;
            Intrinsics.checkNotNullExpressionValue(view, "vNewUiCodeTouchHotArea");
            vmfVar.b(view, motionEvent, currentFocus);
        }
        return zDispatchTouchEvent;
    }

    public final void finish() {
        wcp wcpVar = this.f35982o0;
        if (wcpVar != null) {
            wcpVar.m53027w();
        }
        super/*com.yy.iheima.CompatBaseActivity*/.finish();
    }

    public final void onActivityResult(int i, int i2, @Nullable Intent intent) {
        super/*com.yy.iheima.CompatBaseActivity*/.onActivityResult(i, i2, intent);
        wcp wcpVar = this.f35982o0;
        if (wcpVar != null) {
            wcpVar.m53025u(i, i2, intent);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(@Nullable View view) {
        if (view != null && view.getId() == 1996554259) {
            if (qkn.x()) {
                qkn.a(this, new DialogInterface.OnClickListener() { // from class: video.like.dxf
                    @Override // android.content.DialogInterface.OnClickListener
                    public final void onClick(DialogInterface dialogInterface, int i) {
                        MailPinCodeVerifyActivity.m36851qj(this.f40254z);
                    }
                });
            } else {
                m36844Jj();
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
        this.f35974g0 = kxfVarInflate;
        if (kxfVarInflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVarInflate = null;
        }
        setContentView(kxfVarInflate.m45168w());
        if (getIntent() != null) {
            this.f35978k0 = getIntent().getIntExtra(ChatHistoryFragment.SOURCE_FROM, 0);
            Intent intent = getIntent();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.UNKNOWN;
            int intExtra = intent.getIntExtra("entrance", eMailVerifyCodeEntrance.getEntrance());
            EMailVerifyCodeEntrance.Companion.getClass();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = (EMailVerifyCodeEntrance) EMailVerifyCodeEntrance.access$getValueMap$cp().get(Integer.valueOf(intExtra));
            if (eMailVerifyCodeEntrance2 != null) {
                eMailVerifyCodeEntrance = eMailVerifyCodeEntrance2;
            }
            this.f35975h0 = eMailVerifyCodeEntrance;
            this.f35979l0 = getIntent().getStringExtra("mail");
            this.f35980m0 = getIntent().getStringExtra("country_code");
            this.f35977j0 = System.currentTimeMillis();
            SystemClock.elapsedRealtime();
            if (TextUtils.isEmpty(this.f35979l0)) {
                finish();
            }
        }
        kxf kxfVar = this.f35974g0;
        if (kxfVar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar = null;
        }
        kxfVar.f47943u.setText(c8m.d(2131887389));
        kxf kxfVar2 = this.f35974g0;
        if (kxfVar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar2 = null;
        }
        TextView textView = kxfVar2.f47943u;
        Intrinsics.checkNotNullExpressionValue(textView, "tvNewUiPinCodeSmsSentHint");
        omr.z(textView);
        kxf kxfVar3 = this.f35974g0;
        if (kxfVar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar3 = null;
        }
        kxfVar3.f47943u.setTextSize(24.0f);
        kxf kxfVar4 = this.f35974g0;
        if (kxfVar4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar4 = null;
        }
        kxfVar4.f47943u.setLineSpacing(0.0f, 1.05f);
        kxf kxfVar5 = this.f35974g0;
        if (kxfVar5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar5 = null;
        }
        kxfVar5.f47940c.setText(c8m.e(2131887388, new Object[]{this.f35979l0}));
        kxf kxfVar6 = this.f35974g0;
        if (kxfVar6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar6 = null;
        }
        kxfVar6.f47940c.setLineSpacing(0.0f, 1.2f);
        kxf kxfVar7 = this.f35974g0;
        if (kxfVar7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar7 = null;
        }
        kxfVar7.f47940c.setVisibility(0);
        kxf kxfVar8 = this.f35974g0;
        if (kxfVar8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar8 = null;
        }
        kxfVar8.f47944v.setOnClickListener(new C12567v(this));
        kxf kxfVar9 = this.f35974g0;
        if (kxfVar9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar9 = null;
        }
        kxfVar9.f47947y.setOnPasteCallback(new Function0<Unit>() { // from class: sg.bigo.maillogin.verifycode.MailPinCodeVerifyActivity$initViews$2
            {
                super(0);
            }

            public /* bridge */ /* synthetic */ Object invoke() {
                m59825invoke();
                return Unit.z;
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m59825invoke() {
                this.this$0.f35987t0 = true;
            }
        });
        kxf kxfVar10 = this.f35974g0;
        if (kxfVar10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar10 = null;
        }
        kxfVar10.f47946x.setOnClickListener(this);
        kxf kxfVar11 = this.f35974g0;
        if (kxfVar11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar11 = null;
        }
        kxfVar11.f47939b.setOnClickListener(new C12566u(this));
        kxf kxfVar12 = this.f35974g0;
        if (kxfVar12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar12 = null;
        }
        final AppCompatEditText appCompatEditText = kxfVar12.f47947y;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText, "etNewUiPinCode");
        appCompatEditText.setOnClickListener(this);
        appCompatEditText.addTextChangedListener(new C12568w(this));
        InputFilter[] filters = appCompatEditText.getFilters();
        InputFilter[] inputFilterArr = new InputFilter[filters.length + 1];
        System.arraycopy(filters, 0, inputFilterArr, 0, filters.length);
        inputFilterArr[filters.length] = new InputFilter.LengthFilter(6);
        appCompatEditText.setFilters(inputFilterArr);
        appCompatEditText.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: video.like.bxf
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView2, int i, KeyEvent keyEvent) {
                return MailPinCodeVerifyActivity.m36848nj(this.f38280z, appCompatEditText, i);
            }
        });
        appCompatEditText.setOnKeyListener(new View.OnKeyListener() { // from class: video.like.cxf
            @Override // android.view.View.OnKeyListener
            public final boolean onKey(View view, int i, KeyEvent keyEvent) {
                return MailPinCodeVerifyActivity.m36847mj(this.f39212z, appCompatEditText, i, keyEvent);
            }
        });
        Window window = getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        kxf kxfVar13 = this.f35974g0;
        if (kxfVar13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar13 = null;
        }
        AppCompatEditText appCompatEditText2 = kxfVar13.f47947y;
        Intrinsics.checkNotNullExpressionValue(appCompatEditText2, "etNewUiPinCode");
        this.f35981n0 = new vmf(this, window, appCompatEditText2);
        kxf kxfVar14 = this.f35974g0;
        if (kxfVar14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            kxfVar14 = null;
        }
        ThirdLoginViewContainer thirdLoginViewContainer = kxfVar14.f47945w;
        Intrinsics.checkNotNullExpressionValue(thirdLoginViewContainer, "rlLoginThirdParty");
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance3 = this.f35975h0;
        if (eMailVerifyCodeEntrance3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance3 = null;
        }
        this.f35982o0 = new wcp(this, thirdLoginViewContainer, eMailVerifyCodeEntrance3);
        C12562w c12562w = new C12562w();
        this.f35983p0 = new nxl(c12562w);
        this.f35984q0 = new s4q(c12562w);
        this.f35985r0 = new MailLoginHelper(c12562w);
        vmf vmfVar = this.f35981n0;
        if (vmfVar != null) {
            vmfVar.w();
        }
        vmf vmfVar2 = this.f35981n0;
        if (vmfVar2 != null) {
            vmfVar2.u();
        }
        wcp wcpVar = this.f35982o0;
        if (wcpVar != null) {
            wcpVar.m53026v(bundle);
        }
        h9k h9kVar2 = new h9k(this.f35979l0);
        this.f35976i0 = h9kVar2;
        h9kVar2.d(this.f35991x0);
        if (bundle == null) {
            z = false;
        } else {
            z = bundle.getBoolean("key_state_third_login_dialog_show", false);
            if (z) {
                qdp.v(new Runnable() { // from class: video.like.exf
                    @Override // java.lang.Runnable
                    public final void run() {
                        MailPinCodeVerifyActivity.m36849oj(this.f41633z);
                    }
                }, 200L);
            }
            int i = bundle.getInt("key_state_op_type");
            EMailVerifyCodeEntrance.Companion.getClass();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance4 = (EMailVerifyCodeEntrance) EMailVerifyCodeEntrance.access$getValueMap$cp().get(Integer.valueOf(i));
            if (eMailVerifyCodeEntrance4 == null) {
                eMailVerifyCodeEntrance4 = EMailVerifyCodeEntrance.UNKNOWN;
            }
            this.f35975h0 = eMailVerifyCodeEntrance4;
            kxf kxfVar15 = this.f35974g0;
            if (kxfVar15 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                kxfVar15 = null;
            }
            if (kxfVar15.f47939b.isEnabled()) {
                kxf kxfVar16 = this.f35974g0;
                if (kxfVar16 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    kxfVar16 = null;
                }
                kxfVar16.f47939b.setText(2131894264);
            }
        }
        if (!z && (h9kVar = this.f35976i0) != null) {
            h9kVar.e(PinCodeType.UNKNOWN);
            pkp.w(getString(2131891370, this.f35979l0), 1);
        }
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance5 = this.f35975h0;
        if (eMailVerifyCodeEntrance5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance5 = null;
        }
        enf enfVarY = enf.y();
        enfVarY.o("verify_page_source", eMailVerifyCodeEntrance5 != null ? Integer.valueOf(eMailVerifyCodeEntrance5.getEntrance()).toString() : null);
        Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
        enfVarY.w(368);
        this.f35990w0.start();
    }

    protected final void onDestroy() {
        super.onDestroy();
        wcp wcpVar = this.f35982o0;
        if (wcpVar != null) {
            wcpVar.m53022a();
        }
        vmf vmfVar = this.f35981n0;
        if (vmfVar != null) {
            vmfVar.x();
        }
        h9k h9kVar = this.f35976i0;
        if (h9kVar != null) {
            h9kVar.d((h9k.y) null);
        }
        h9k h9kVar2 = this.f35976i0;
        if (h9kVar2 != null) {
            h9kVar2.w();
        }
        this.f35990w0.cancel();
        if (this.f35986s0) {
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f35975h0;
            if (eMailVerifyCodeEntrance == null) {
                Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
                eMailVerifyCodeEntrance = null;
            }
            enf enfVarY = enf.y();
            enfVarY.o("verify_page_source", eMailVerifyCodeEntrance != null ? Integer.valueOf(eMailVerifyCodeEntrance.getEntrance()).toString() : null);
            Intrinsics.checkNotNullExpressionValue(enfVarY, "setParam(...)");
            enfVarY.o("code_fillin_type", this.f35987t0 ? "2" : "1");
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
                    MailPinCodeVerifyActivity.m36850pj(this.f42674z);
                }
            });
            return false;
        }
        m36844Jj();
        return false;
    }

    protected final void onPause() {
        super/*com.yy.iheima.CompatBaseActivity*/.onPause();
        vmf vmfVar = this.f35981n0;
        if (vmfVar != null) {
            vmfVar.a(false);
        }
    }

    protected final void onResume() {
        super/*com.yy.iheima.CompatBaseActivity*/.onResume();
        vmf vmfVar = this.f35981n0;
        if (vmfVar != null) {
            vmfVar.v();
        }
    }

    protected final void onSaveInstanceState(@NotNull Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "outState");
        super/*androidx.activity.ComponentActivity*/.onSaveInstanceState(bundle);
        wcp wcpVar = this.f35982o0;
        if (wcpVar != null) {
            wcpVar.m53023b(bundle);
        }
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = this.f35975h0;
        if (eMailVerifyCodeEntrance == null) {
            Intrinsics.throwUninitializedPropertyAccessException("eEntrance");
            eMailVerifyCodeEntrance = null;
        }
        bundle.putInt("key_state_op_type", eMailVerifyCodeEntrance.getEntrance());
    }
}

~~~

## p023s/p024b/p025p/page/UserProfilePage.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

~~~java
package p023s.p024b.p025p.page;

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
import p023s.p024b.p025p.background.ProfileBgUpdateViewModel;
import p023s.p024b.p025p.page.UserProfilePage;
import p023s.p024b.p025p.visitlimit.VisitProfileLimitDialogKt;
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
import sg.bigo.live.pref.C10764z;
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

/* loaded from: /tmp/dex1/classes30.dex */
public abstract class UserProfilePage extends BaseProfilePage implements vnn.y, y.z, g10.x, n4b {

    /* renamed from: A */
    private Runnable f16518A;

    /* renamed from: B */
    private boolean f16519B;

    /* renamed from: C */
    private HashMap f16520C;

    /* renamed from: d */
    @Nullable
    protected BaseProfilePageView f16521d;

    /* renamed from: f */
    UserInfoDataModel f16522f;

    /* renamed from: g */
    private p f16523g;

    /* renamed from: h */
    private int f16524h = -1;

    /* renamed from: i */
    private boolean f16525i = false;

    /* renamed from: j */
    protected oeb f16526j;

    /* renamed from: k */
    protected ProfileBgUpdateViewModel f16527k;

    /* renamed from: l */
    private KKUserInfo f16528l;

    /* renamed from: m */
    private awk f16529m;

    /* renamed from: n */
    protected ProfileGuideManagerProxy f16530n;

    /* renamed from: o */
    protected Runnable f16531o;

    /* renamed from: p */
    private ISubscribeResult f16532p;

    /* renamed from: q */
    private Runnable f16533q;

    /* renamed from: r */
    private UserInfoDataModel.v f16534r;

    /* renamed from: s */
    private final AtomicBoolean f16535s;

    /* renamed from: t */
    private ProfileShareBean f16536t;

    /* renamed from: s.b.p.page.UserProfilePage$v */
    final class C5883v implements g1i<dzk> {
        C5883v() {
        }

        public final void onChanged(Object obj) {
            UserProfilePage.this.f16521d.mo14927w((dzk) obj);
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$w */
    final class C5884w implements g1i<Integer> {
        C5884w() {
        }

        public final void onChanged(Object obj) {
            UserProfilePage.this.f16521d.m14894l0(((Integer) obj).intValue());
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$x */
    final class C5885x extends UserInfoDataModel.v {
        C5885x() {
        }

        /* renamed from: f */
        public final void m15074f(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestSuccess(847389);
            if (userProfilePage.c()) {
                return;
            }
            if (bArr.length <= 0) {
                userProfilePage.m15009V0(-1, "relation");
                return;
            }
            Bundle bundle = new Bundle();
            bundle.putByte("key_relationship_old", ((Byte) ((BaseProfilePage) userProfilePage).c.za().getValue()).byteValue());
            bundle.putByte("key_relationship_new", bArr[0]);
            z.y().w(bundle, "action_relationship_changed");
            byte b = bArr[0];
            byte b2 = bArr2[0];
            byte b3 = bArr3[0];
            userProfilePage.m15009V0(b, "relation");
            ((BaseProfilePage) userProfilePage).c.e9(new z.i(b));
            UserInfoStruct userInfoStructM15054g0 = userProfilePage.m15054g0();
            if (userInfoStructM15054g0 != null) {
                userProfilePage.f16521d.m14875c(userInfoStructM15054g0);
            }
            userProfilePage.f16521d.m14863N();
            userProfilePage.f16521d.m14898n0(b, Byte.valueOf(b2), Byte.valueOf(b3));
        }

        /* renamed from: g */
        public final void m15075g(int i) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestFail(518685, i);
            if (userProfilePage.c()) {
                return;
            }
            CompatBaseActivity unused = ((BaseProfilePage) userProfilePage).y;
            n();
            userProfilePage.m15009V0(1, "live_status");
            userProfilePage.f16535s.set(false);
        }

        /* renamed from: k */
        public final void m15076k() {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestFail(1802525, -1);
            if (userProfilePage.c()) {
                return;
            }
            userProfilePage.m15009V0(0, "rank_show");
            CompatBaseActivity unused = ((BaseProfilePage) userProfilePage).y;
            n();
        }

        /* renamed from: l */
        public final void m15077l(h6j h6jVar) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestSuccess(1802525);
            if (userProfilePage.c()) {
                return;
            }
            int i = (h6jVar == null || h6jVar.g <= 0) ? 0 : 1;
            if (i != 0) {
                userProfilePage.f16521d.m14888i0(h6jVar);
            }
            userProfilePage.m15009V0(i, "rank_show");
        }

        /* renamed from: m */
        public final void m15078m() {
            UserProfilePage.this.m15003Q0();
        }

        /* renamed from: v */
        public final void m15079v(HashMap<Integer, UserInfoStruct> map) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestSuccess(518685);
            if (userProfilePage.c()) {
                return;
            }
            UserInfoStruct userInfoStruct = new UserInfoStruct();
            int i = 1;
            userInfoStruct.copyValue(map.get(Integer.valueOf(userProfilePage.m15034B0().uintValue())), true);
            UserInfoStruct userInfoStructM15054g0 = userProfilePage.m15054g0();
            if (userInfoStructM15054g0 != null && !userInfoStructM15054g0.isMicStatusSame(userInfoStruct)) {
                userInfoStruct.micOwnerUid = userInfoStructM15054g0.micOwnerUid;
                userInfoStruct.micRoomId = userInfoStructM15054g0.micRoomId;
            }
            if (userInfoStruct.relation == -1) {
                userInfoStruct.relation = ((Byte) ((BaseProfilePage) userProfilePage).c.za().getValue()).byteValue();
            }
            userProfilePage.mo15064q0(userInfoStruct);
            if (!userProfilePage.m15036G0()) {
                userProfilePage.o(userInfoStruct);
            }
            UserInfoStruct userInfoStructM15054g02 = userProfilePage.m15054g0();
            if (userProfilePage.m15034B0() != null && !userProfilePage.m15034B0().isMyself() && userInfoStructM15054g02 != null) {
                Bundle bundle = new Bundle();
                bundle.putInt("key_live_uid", userProfilePage.m15034B0().uintValue());
                sg.bigo.core.eventbus.z.y().w(bundle, "action_update_user_live_info");
            }
            if (!userProfilePage.m15034B0().isMyself() && !x.a() && userInfoStruct.roomId > 0) {
                i = 2;
            }
            if (userProfilePage.m15034B0().isMyself()) {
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
            userProfilePage.m15009V0(i, "live_status");
            if (!userProfilePage.m15034B0().isMyself()) {
                bor.v(Uid.from(userProfilePage.m15034B0().uintValue()).longValue());
            }
            ((BaseProfilePage) userProfilePage).c.e9(new z.p());
            userProfilePage.f16535s.set(false);
        }

        /* renamed from: x */
        public final void m15080x(KKUserInfo kKUserInfo) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            if (userProfilePage.c()) {
                return;
            }
            khq.w().j(userProfilePage.m15034B0(), kKUserInfo);
            if (userProfilePage.m14988F0() || userProfilePage.m14995K0()) {
                userProfilePage.f16521d.m14892k0(0);
            } else {
                userProfilePage.f16521d.m14892k0(kKUserInfo.getUserAllLikeCount());
            }
            if (userProfilePage.m14992I0() || userProfilePage.m14988F0() || userProfilePage.m14995K0()) {
                userProfilePage.m15017a1();
                return;
            }
            userProfilePage.f16528l = kKUserInfo;
            C10764z.m29909A().f41202o1.m44344a(kKUserInfo.getMomentNum());
            userProfilePage.f16524h = -1;
            ((BaseProfilePage) userProfilePage).c.e9(new z.l(new h9n(userProfilePage.f16524h, kKUserInfo.getVideosNum(), kKUserInfo.getLikesNum(), kKUserInfo.getTopicsNum(), kKUserInfo.getSuperFollowVideosNum(), kKUserInfo.getFavoritesVideoAndMusicNum(), kKUserInfo.getUserFansGroupCount(), kKUserInfo.getRepostPostNum())));
        }

        /* renamed from: y */
        public final void m15081y(int i) {
            UserProfilePage userProfilePage = UserProfilePage.this;
            userProfilePage.b().reportRequestFail(847389, i);
            if (userProfilePage.c()) {
                return;
            }
            userProfilePage.m15009V0(-1, "relation");
            CompatBaseActivity unused = ((BaseProfilePage) userProfilePage).y;
            n();
        }

        /* renamed from: z */
        public final void m15082z() {
            UserProfilePage userProfilePage = UserProfilePage.this;
            UserInfoStruct userInfoStructM15054g0 = userProfilePage.m15054g0();
            if (userInfoStructM15054g0 != null) {
                bz7.x(userInfoStructM15054g0.getName(), ((BaseProfilePage) userProfilePage).y, 2, Uid.from(userInfoStructM15054g0.uid), 0, 0L);
            }
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$y */
    final class RunnableC5886y implements Runnable {
        RunnableC5886y() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            UserProfilePage.this.mo15071x0();
        }
    }

    /* renamed from: s.b.p.page.UserProfilePage$z */
    final class RunnableC5887z implements Runnable {
        RunnableC5887z() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            PartialBanLet.f29221z.m29630w(new liq(), new WeakReference(((BaseProfilePage) UserProfilePage.this).y));
        }
    }

    public UserProfilePage() {
        awk awkVar = new awk();
        this.f16529m = awkVar;
        this.f16530n = new ProfileGuideManagerProxy(awkVar, this);
        this.f16531o = new RunnableC5886y();
        this.f16532p = new ISubscribeResult() { // from class: s.b.p.page.UserProfilePage.2
            public void subscribeSuccess() {
                hrp.u("UserProfilePage", "subscribeSuccess");
                UserProfilePage.this.f16525i = true;
            }
        };
        this.f16533q = null;
        this.f16534r = new C5885x();
        this.f16535s = new AtomicBoolean(false);
        this.f16518A = new RunnableC5887z();
        this.f16519B = false;
        this.f16520C = new HashMap();
    }

    @Nullable
    /* renamed from: C0 */
    private qiq m14984C0() {
        C5909v c5909vM14887i;
        BaseProfilePageView baseProfilePageView = this.f16521d;
        if (baseProfilePageView == null || (c5909vM14887i = baseProfilePageView.m14887i()) == null) {
            return null;
        }
        for (int i = 0; i < c5909vM14887i.m15130n(); i++) {
            ProfileVideosTabFragment profileVideosTabFragmentS = c5909vM14887i.S(i);
            if (profileVideosTabFragmentS instanceof ProfileVideosTabFragment) {
                return profileVideosTabFragmentS.getMPagerAdapter();
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: F0 */
    public boolean m14988F0() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        return userInfoStructM15054g0 != null && userInfoStructM15054g0.isAccountDeleted();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: I0 */
    public boolean m14992I0() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        return (m15034B0().isMyself() || userInfoStructM15054g0 == null || !userInfoStructM15054g0.isBlocked()) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: K0 */
    public boolean m14995K0() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        return userInfoStructM15054g0 != null && userInfoStructM15054g0.isVisitProfileLimit();
    }

    /* renamed from: P0 */
    private void m15001P0() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        UserStructLocalInfo userStructLocalInfoC = khq.w().c(m15034B0().uintValue());
        UserInfoStruct userInfoStruct = userStructLocalInfoC != null ? userStructLocalInfoC.mUserInfo : null;
        if (userInfoStruct != null && userInfoStructM15054g0 != null && !userInfoStructM15054g0.isMicStatusSame(userInfoStruct)) {
            userInfoStruct.micOwnerUid = userInfoStructM15054g0.micOwnerUid;
            userInfoStruct.micRoomId = userInfoStructM15054g0.micRoomId;
        }
        byte bF = l68.d().f(m15034B0().uintValue());
        ((BaseProfilePage) this).c.e9(new z.i(bF));
        if (userInfoStruct != null) {
            userInfoStruct.relation = bF;
        }
        if (userInfoStruct != null) {
            mo15064q0(userInfoStruct);
        }
        KKUserInfo kKUserInfoV = khq.w().v(m15034B0());
        if (kKUserInfoV != null) {
            if (!m14992I0() && !m14988F0() && !m14995K0()) {
                ((BaseProfilePage) this).c.e9(new z.l(new h9n(this.f16524h, kKUserInfoV.getVideosNum(), kKUserInfoV.getLikesNum(), kKUserInfoV.getTopicsNum(), kKUserInfoV.getSuperFollowVideosNum(), kKUserInfoV.getFavoritesVideoAndMusicNum(), kKUserInfoV.getUserFansGroupCount(), kKUserInfoV.getRepostPostNum())));
            }
            if (!m14988F0() && !m14995K0()) {
                this.f16521d.m14892k0(kKUserInfoV.getUserAllLikeCount());
            }
            this.f16528l = kKUserInfoV;
        }
        SuperFollowCache.y.getClass();
        this.f16521d.m14898n0(bF, null, Byte.valueOf(SuperFollowCache.z.z().y(m15034B0())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public void m15003Q0() {
        b().reportRequestStart(847389);
        UserInfoDataModel userInfoDataModel = this.f16522f;
        if (userInfoDataModel != null) {
            userInfoDataModel.t9(new int[]{m15034B0().uintValue()});
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: V0 */
    public synchronized void m15009V0(int i, String str) {
        try {
            if (!this.f16519B && !TextUtils.isEmpty(str)) {
                if (this.f16520C.get(str) == null) {
                    this.f16520C.put(str, String.valueOf(i));
                }
                UserInfoStruct userInfoStructM15054g0 = m15054g0();
                if (this.f16520C.containsKey("rank_show") && this.f16520C.containsKey("live_status") && this.f16520C.containsKey("relation")) {
                    wvk.z.getClass();
                    wvk wvkVarZ = wvk.z.z(7);
                    wvkVarZ.z(true, ((BaseProfilePage) this).y, this);
                    wvkVarZ.with("bigo_id", userInfoStructM15054g0 != null ? Utils.l0(userInfoStructM15054g0.id) : 0).with("profile_uid", m15034B0().stringValue()).with("rank_show", this.f16520C.get("rank_show")).with("live_status", this.f16520C.get("live_status")).with("relation", this.f16520C.get("relation")).with("refer_moment_source", ((BaseProfilePage) this).c.Yc().getValue()).with("refer_moment_tab", ((BaseProfilePage) this).c.Ff().getValue()).with("page_source", ((BaseProfilePage) this).c.P0().getValue());
                    wvk wvkVarZ2 = wvk.z.z(m15034B0().isMyself() ? 58 : 59);
                    wvkVarZ2.z(true, ((BaseProfilePage) this).y, this);
                    wvkVarZ2.with("bigo_id", userInfoStructM15054g0 != null ? Utils.l0(userInfoStructM15054g0.id) : 0).with("profile_uid", m15034B0().stringValue()).with("rank_show", this.f16520C.get("rank_show")).with("live_status", this.f16520C.get("live_status")).with("relation", this.f16520C.get("relation")).with("refer_moment_source", ((BaseProfilePage) this).c.Yc().getValue()).with("refer_moment_tab", ((BaseProfilePage) this).c.Ff().getValue()).with("page_source", ((BaseProfilePage) this).c.P0().getValue());
                    if (!m15034B0().isMyself()) {
                        wvkVarZ2.with("visible_tab", this.f16521d.m14855G());
                    }
                    if (m15034B0().isMyself()) {
                        int iM14872Y = this.f16521d.m14872Y();
                        if (iM14872Y == 1) {
                            wvkVarZ2.with("pat_status", 1);
                            wvkVarZ2.with("visitor_status", 0);
                        } else if (iM14872Y != 2) {
                            wvkVarZ2.with("pat_status", 0);
                            wvkVarZ2.with("visitor_status", 0);
                        } else {
                            wvkVarZ2.with("pat_status", 0);
                            wvkVarZ2.with("visitor_status", 1);
                        }
                    }
                    if (userInfoStructM15054g0 != null) {
                        wvkVarZ2.with("profie_completeness", Integer.valueOf(sg.bigo.live.setting.profilesettings.z.v(userInfoStructM15054g0)));
                        if (m15034B0().isMyself()) {
                            wvkVarZ.with("profie_completeness", Integer.valueOf(sg.bigo.live.setting.profilesettings.z.v(userInfoStructM15054g0)));
                        }
                        wvkVarZ.with("profile_uid_private_status", Integer.valueOf(m15054g0().isPrivateAccount ? 1 : 0));
                    }
                    wvkVarZ.report();
                    wvkVarZ2.report();
                    if (!a()) {
                        this.f16520C.clear();
                        this.f16519B = true;
                    }
                }
            }
        } finally {
        }
    }

    /* renamed from: X0 */
    private void m15012X0() {
        VisitProfileLimitDialogKt.m15195z(((BaseProfilePage) this).y, new C5893f(this));
    }

    /* renamed from: Y0 */
    private void m15014Y0() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        if (x.c() || !m15034B0().isMyself() || userInfoStructM15054g0 == null || userInfoStructM15054g0.profileBgId == 0) {
            return;
        }
        this.f16530n.m14936c(userInfoStructM15054g0.profileBgId, userInfoStructM15054g0.profileBgExpireTime * 1000);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public void m15017a1() {
        this.f16524h = -1;
        ((BaseProfilePage) this).c.e9(new z.l(new h9n(-1, 0, 0, 0, 0, 0, 0, 0)));
        if (m14988F0() || m14995K0()) {
            this.f16521d.m14892k0(0);
        }
        ((BaseProfilePage) this).c.e9(new z.t());
    }

    /* renamed from: p */
    public static void m15026p(UserProfilePage userProfilePage) {
        ProfileGuideManagerProxy profileGuideManagerProxy = userProfilePage.f16530n;
        profileGuideManagerProxy.m14942x(true);
        if (!x.c() && userProfilePage.m15034B0().isMyself()) {
            profileGuideManagerProxy.m14937d();
        }
        userProfilePage.m15014Y0();
        final awk awkVar = userProfilePage.f16529m;
        awkVar.getClass();
        qdp.w(new Runnable() { // from class: video.like.zvk
            @Override // java.lang.Runnable
            public final void run() {
                awk.m38168y(awkVar);
            }
        });
    }

    /* renamed from: w0 */
    private void m15032w0() {
        if (!a() || m15034B0() == null || m15034B0().longValue() == x.z().longValue()) {
            return;
        }
        m15049Z0(x.z());
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0030  */
    /* renamed from: A0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final p m15033A0() {
        String str;
        String str2;
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        if (this.f16523g != null) {
            str = "";
        } else if (userInfoStructM15054g0 == null) {
            str2 = "https://static-web.likeevideo.com/as/likee-static/61062/default_logo.webp";
            String str3 = str2;
            this.f16523g = new p(this, ((BaseProfilePage) this).y, 4, m15034B0(), str3);
            str = str3;
        } else {
            if (!TextUtils.isEmpty(userInfoStructM15054g0.middleHeadUrl)) {
                str2 = userInfoStructM15054g0.middleHeadUrl;
            } else if (!TextUtils.isEmpty(userInfoStructM15054g0.bigHeadUrl)) {
                str2 = userInfoStructM15054g0.bigHeadUrl;
            } else if (!TextUtils.isEmpty(userInfoStructM15054g0.headUrl)) {
                str2 = userInfoStructM15054g0.headUrl;
            }
            String str32 = str2;
            this.f16523g = new p(this, ((BaseProfilePage) this).y, 4, m15034B0(), str32);
            str = str32;
        }
        if (userInfoStructM15054g0 != null) {
            if (this.f16536t == null) {
                ProfileShareBean profileShareBean = new ProfileShareBean(str, userInfoStructM15054g0.getName(), m15034B0().uintValue(), userInfoStructM15054g0.getDisplayId(), deq.w(userInfoStructM15054g0.getUserAuthType()), (List) null);
                this.f16536t = profileShareBean;
                this.f16523g.J(profileShareBean);
            } else {
                if (!TextUtils.isEmpty(userInfoStructM15054g0.middleHeadUrl)) {
                    ((BaseShareBean) this.f16536t).ownerAvatar = userInfoStructM15054g0.middleHeadUrl;
                } else if (!TextUtils.isEmpty(userInfoStructM15054g0.bigHeadUrl)) {
                    ((BaseShareBean) this.f16536t).ownerAvatar = userInfoStructM15054g0.bigHeadUrl;
                } else if (!TextUtils.isEmpty(userInfoStructM15054g0.headUrl)) {
                    ((BaseShareBean) this.f16536t).ownerAvatar = userInfoStructM15054g0.headUrl;
                }
                ((BaseShareBean) this.f16536t).ownerName = userInfoStructM15054g0.getName();
                ProfileShareBean profileShareBean2 = this.f16536t;
                ((BaseShareBean) profileShareBean2).ownedUid = userInfoStructM15054g0.uid;
                profileShareBean2.likeId = userInfoStructM15054g0.getDisplayId();
                this.f16536t.pgc = deq.w(userInfoStructM15054g0.getUserAuthType());
            }
            if (u7e.y(this.f16536t.urls)) {
                final ProfileShareBean profileShareBean3 = this.f16536t;
                final qiq qiqVarM14984C0 = m14984C0();
                AppExecutors.g().a(TaskType.IO, new Runnable() { // from class: video.like.kiq
                    @Override // java.lang.Runnable
                    public final void run() {
                        j puller;
                        qiq qiqVar = qiqVarM14984C0;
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
            this.f16523g.N(userInfoStructM15054g0.getName() != null ? userInfoStructM15054g0.getName() : "");
            this.f16523g.G(a20.x(userInfoStructM15054g0));
            this.f16523g.H(tvi.N(((Byte) ((BaseProfilePage) this).c.za().getValue()).byteValue()));
        }
        return this.f16523g;
    }

    /* renamed from: B0 */
    protected final Uid m15034B0() {
        ozk ozkVar = ((BaseProfilePage) this).c;
        return ozkVar != null ? (Uid) ozkVar.getUid().getValue() : Uid.invalidUid();
    }

    /* renamed from: D0 */
    protected void mo14917D0() {
        CompatBaseActivity compatBaseActivity = ((BaseProfilePage) this).y;
        oeb oebVarZ = oeb.z.z(compatBaseActivity, m15034B0());
        this.f16526j = oebVarZ;
        oebVarZ.e9(new miq.z());
        this.f16526j.Pa().observe(compatBaseActivity, new C5884w());
        this.f16521d.m14861L();
        this.f16527k.m14111dk().observe(compatBaseActivity, new C5883v());
    }

    /* renamed from: E0 */
    protected void mo15035E0() {
        UserInfoDataModel userInfoDataModel = this.f16522f;
        if (userInfoDataModel != null) {
            userInfoDataModel.u9(this.f16534r);
        }
        m15032w0();
        this.f16521d.mo14862M();
    }

    /* renamed from: G0 */
    public final boolean m15036G0() {
        return m15037H0() || this.f16529m.m38171b();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /* renamed from: H0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean m15037H0() {
        boolean guideState;
        if (!BaseProfilePage.j(((BaseProfilePage) this).y) && !((BaseProfilePage) this).w.Wj()) {
            qiq qiqVarM14984C0 = m14984C0();
            if (qiqVarM14984C0 == null || qiqVarM14984C0.n() <= 0) {
                guideState = false;
                if (guideState) {
                    return false;
                }
            } else {
                UserPostVideosListFragment userPostVideosListFragmentS = qiqVarM14984C0.S(0);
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
    public final boolean m15038J0() {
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
    public final boolean m15039K2(boolean z) {
        if (!pgm.z && z) {
            return false;
        }
        if (pgm.z && !z) {
            return false;
        }
        m15042N0();
        ((BaseProfilePage) this).y.finish();
        return true;
    }

    /* renamed from: L0 */
    protected final void m15040L0() {
        m15070w();
        m15001P0();
        this.f16521d.m14866R();
        b().reportRequestStart(1802525);
        UserInfoDataModel userInfoDataModel = this.f16522f;
        if (userInfoDataModel != null) {
            userInfoDataModel.r9(m15034B0());
        }
        m15058i0(-1);
        m15003Q0();
    }

    /* renamed from: M0 */
    public final void m15041M0() {
        this.f16521d.m14870W();
    }

    /* renamed from: N0 */
    public final void m15042N0() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar == null || (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) == null) {
            return;
        }
        pkk.y(bigoVideoDetail.post_id, bigoVideoDetail.post_uid.longValue(), true);
    }

    /* renamed from: O0 */
    protected final void m15043O0() {
        CompatBaseFragment compatBaseFragment = a() ? ((BaseProfilePage) this).x : ((BaseProfilePage) this).y;
        if (ProfileConfigHelperKt.u()) {
            this.f16521d = new LiveProfilePageView(compatBaseFragment, a(), this, this, ((BaseProfilePage) this).y, this.f16530n, mo14925z0(), ((BaseProfilePage) this).c, ((BaseProfilePage) this).w, this.f16527k);
        } else {
            this.f16521d = new StandardProfilePageView(compatBaseFragment, a(), this, this, ((BaseProfilePage) this).y, this.f16530n, mo14925z0(), ((BaseProfilePage) this).c, ((BaseProfilePage) this).w, this.f16527k);
        }
        this.f16521d.mo14928x();
    }

    /* renamed from: R0 */
    public final void m15044R0() {
        m15032w0();
        ((BaseProfilePage) this).c.e9(new z.u());
    }

    /* renamed from: S0 */
    public final void m15045S0() {
        ((BaseProfilePage) this).c.e9(new z.p());
    }

    /* renamed from: T0 */
    public final void m15046T0(byte b) {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        wvk.z.getClass();
        wvk wvkVarZ = wvk.z.z(b);
        wvkVarZ.z(vvk.x(b), ((BaseProfilePage) this).y, this);
        wvkVarZ.with("bigo_id", Integer.valueOf(userInfoStructM15054g0 != null ? userInfoStructM15054g0.id : 0)).with("profile_uid", Integer.valueOf(m15034B0().uintValue())).with("rank_show", 0).with("follow_uid", 0).with("create_time", Long.valueOf(System.currentTimeMillis() / 1000)).with("useflutter", 0).with("is_following_flutter", 0).with("top_cnt", 0).with("special_friend_setting_status", 0).with("post_id", 0).with("user_click", 0).report();
    }

    /* renamed from: U0 */
    public final void m15047U0(byte b, int i, int i2) {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        wvk.z.getClass();
        wvk wvkVarZ = wvk.z.z(b);
        wvkVarZ.z(vvk.x(b), ((BaseProfilePage) this).y, this);
        wvkVarZ.with("bigo_id", Integer.valueOf(userInfoStructM15054g0 != null ? userInfoStructM15054g0.id : 0)).with("profile_uid", Integer.valueOf(m15034B0().uintValue())).with("rank_show", 0).with("follow_uid", 0).with("create_time", Long.valueOf(System.currentTimeMillis() / 1000)).with("useflutter", 0).with("is_following_flutter", 0).with("top_cnt", 0).with("special_friend_setting_status", 0).with("post_id", 0).with("user_click", 0);
        if (i != -1) {
            wvkVarZ.with("refer_moment_source", Integer.valueOf(i));
        }
        if (i2 != -1) {
            wvkVarZ.with("refer_moment_tab", Integer.valueOf(i2));
        }
        wvkVarZ.report();
    }

    /* renamed from: W0 */
    public final void m15048W0(byte b) {
        UserInfoStruct userInfoStructM15054g0;
        int i;
        if (m14988F0()) {
            pkp.w(oqh.a(2131886378, new Object[0]), 0);
            return;
        }
        if (m14988F0()) {
            pkp.w(oqh.a(2131891709, new Object[0]), 0);
            return;
        }
        m15046T0(b);
        m15033A0();
        this.f16523g.T(m15034B0());
        this.f16523g.getClass();
        this.f16523g.X();
        UserInfoStruct userInfoStructM15054g02 = m15054g0();
        if (m15034B0().isMyself() || ((userInfoStructM15054g02 == null || !userInfoStructM15054g02.isLessThan13User || (i = userInfoStructM15054g02.relation) == 0 || i == 1) && ((userInfoStructM15054g0 = m15054g0()) == null || !userInfoStructM15054g0.isPrivateAccount))) {
            this.f16523g.R(true);
        } else {
            this.f16523g.R(false);
        }
    }

    /* renamed from: Z0 */
    protected final void m15049Z0(@Nullable Uid uid) {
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
    public final String m15050d() {
        return ((BaseProfilePage) this).c.d().getValue() != null ? (String) ((BaseProfilePage) this).c.d().getValue() : "";
    }

    public final void dispatchTouchEvent(MotionEvent motionEvent) {
        this.f16521d.m14881f(motionEvent);
    }

    @NotNull
    /* renamed from: e */
    public final String m15051e() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        return (userInfoStructM15054g0 == null || userInfoStructM15054g0.roomId <= 0) ? "" : String.valueOf(t9b.c().getSessionId());
    }

    @NotNull
    /* renamed from: f */
    public final String m15052f() {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        if (userInfoStructM15054g0 == null) {
            return "";
        }
        long j = userInfoStructM15054g0.roomId;
        return j > 0 ? String.valueOf(j) : "";
    }

    @NotNull
    /* renamed from: g */
    public final String m15053g() {
        BaseProfilePageView baseProfilePageView = this.f16521d;
        return baseProfilePageView != null ? baseProfilePageView.m14895m() : "";
    }

    @Nullable
    /* renamed from: g0 */
    public final UserInfoStruct m15054g0() {
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar != null) {
            return (UserInfoStruct) ozkVar.g0().getValue();
        }
        return null;
    }

    @NotNull
    /* renamed from: h */
    public final String m15055h() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        return (ozkVar == null || (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) == null) ? "" : String.valueOf(bigoVideoDetail.post_id);
    }

    /* renamed from: h0 */
    public final void m15056h0() {
        cxk cxkVar = new cxk(((BaseProfilePage) this).y);
        cxkVar.w(m15054g0(), m15034B0().uintValue());
        cxkVar.u(139, ((BaseProfilePage) this).y, this);
    }

    @NotNull
    /* renamed from: i */
    public final String m15057i() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        return (ozkVar == null || (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) == null) ? "" : String.valueOf((int) bigoVideoDetail.fromList);
    }

    /* renamed from: i0 */
    public final void m15058i0(int i) {
        if (this.f16522f == null || !m15034B0().isValid()) {
            return;
        }
        this.f16524h = i;
        this.f16522f.p9(m15034B0().uintValue());
    }

    /* renamed from: j0 */
    public final void m15059j0(int i) {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        wvk.z.getClass();
        wvk wvkVarZ = wvk.z.z(81);
        wvkVarZ.z(vvk.x(81), ((BaseProfilePage) this).y, this);
        wvkVarZ.with("bigo_id", Integer.valueOf(userInfoStructM15054g0 != null ? userInfoStructM15054g0.id : 0)).with("profile_uid", Integer.valueOf(m15034B0().uintValue())).with("rank_show", 0).with("follow_uid", 0).with("create_time", Long.valueOf(System.currentTimeMillis() / 1000)).with("useflutter", 0).with("is_following_flutter", 0).with("top_cnt", Integer.valueOf(i)).with("special_friend_setting_status", 0).with("post_id", 0).with("user_click", 0).report();
    }

    /* renamed from: k */
    public void mo14920k(@org.jetbrains.annotations.Nullable CompatBaseActivity<?> compatBaseActivity, @org.jetbrains.annotations.Nullable CompatBaseFragment<?> compatBaseFragment, @org.jetbrains.annotations.Nullable Bundle bundle) {
        super.k(compatBaseActivity, compatBaseFragment, bundle);
        wbb wbbVarY = d4c.y();
        if (wbbVarY != null && (compatBaseActivity instanceof UserProfileActivity)) {
            wbbVarY.e(this.f16532p);
        }
        this.f16527k = r.y(v(), (q.y) null).z(ProfileBgUpdateViewModel.class);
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
    public final void m15060k0() {
        this.f16521d.m14868T();
    }

    /* renamed from: l */
    public final void m15061l() {
        UserInfoDataModel userInfoDataModel = this.f16522f;
        if (userInfoDataModel != null) {
            userInfoDataModel.v9(this.f16534r);
        }
        sg.bigo.core.eventbus.z.y().u(this);
        m15046T0((byte) 20);
        bmb.z.getClass();
        if (bmb.z.z() != null) {
            bmb.z.z().h().y(((BaseProfilePage) this).y);
        }
        g10.n((byte) 5).s(this);
        C5911x c5911x = C5911x.f16609z;
        C5911x.m15137g(((BaseProfilePage) this).y);
        Runnable runnable = this.f16533q;
        if (runnable != null) {
            qdp.x(runnable);
        }
        wbb wbbVarY = d4c.y();
        if (wbbVarY != null) {
            wbbVarY.b(this.f16532p);
        }
        this.f16521d.mo14869V();
    }

    /* renamed from: m */
    public final void m15062m() {
        BigoVideoDetail bigoVideoDetail;
        ozk ozkVar = ((BaseProfilePage) this).c;
        if (ozkVar != null && (bigoVideoDetail = (BigoVideoDetail) ozkVar.N2().getValue()) != null) {
            pkk.y(bigoVideoDetail.post_id, bigoVideoDetail.post_uid.longValue(), false);
        }
        qdp.x(this.f16518A);
    }

    /* renamed from: n */
    public final void m15063n() {
        HashMap map;
        boolean zA = a();
        ProfileGuideManagerProxy profileGuideManagerProxy = this.f16530n;
        if (zA && m15034B0() != null && m15034B0().isMyself() && yk3.q()) {
            profileGuideManagerProxy.m14935b(((BaseProfilePage) this).y);
        }
        if (a() && m15034B0() != null && m15034B0().isMyself() && LinkAccountDialogHelper.y(LinkAccountDialogHelper.EntranceType.ONE_KEY_IN_ME_PAGE)) {
            profileGuideManagerProxy.m14934a(((BaseProfilePage) this).y);
        }
        this.f16521d.mo14871X();
        if (!a()) {
            bkr.w().j("p02");
        }
        l6k.k();
        if (!m15034B0().isMyself() && RateGPConditionUtils.l()) {
            RateGPConditionUtils.C(2);
            RateGPConditionUtils.D(1);
            if (!m15036G0()) {
                Rate5StarDialogUiManagerKt.z(((BaseProfilePage) this).y);
            }
        }
        if (m15034B0().isMyself() && RateGPConditionUtils.m()) {
            RateGPConditionUtils.C(3);
            RateGPConditionUtils.D(1);
            if (!m15036G0()) {
                Rate5StarDialogUiManagerKt.z(((BaseProfilePage) this).y);
            }
        }
        if (m15034B0().isMyself() && a() && (map = this.f16520C) != null && map.containsKey("rank_show") && map.containsKey("live_status") && map.containsKey("relation")) {
            m15009V0(0, "rank_show");
        }
        if (this.f16525i) {
            this.f16525i = false;
            hrp.u("UserProfilePage", "reloadDataWhenResume");
            m15003Q0();
            ((BaseProfilePage) this).c.e9(new z.o());
        }
        qdp.v(new Runnable() { // from class: video.like.jiq
            @Override // java.lang.Runnable
            public final void run() {
                UserProfilePage.m15026p(this.f46631z);
            }
        }, 500L);
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        int i3 = i2 & 15;
        int i4 = i2 & 240;
        if (i != 1) {
            m15033A0();
            this.f16523g.B(i, i2, intent);
            return;
        }
        if (i4 == 16) {
            this.f16521d.m14885h(m15034B0());
        }
        if (i3 == 1) {
            m15070w();
            return;
        }
        if (i3 == 4 || i3 == 3) {
            if (i3 == 4) {
                m15070w();
            }
            if (c() || ((BaseProfilePage) this).y == null) {
                return;
            }
            Runnable runnable = this.f16518A;
            qdp.x(runnable);
            qdp.w(runnable);
        }
    }

    public final void onBackPressed() {
        m15042N0();
    }

    public void onBusEvent(String str, @Nullable Bundle bundle) {
        ArrayList parcelableArrayList;
        ArrayList parcelableArrayList2;
        if (TextUtils.equals(str, "video.like.action.NOTIFY_ADD_FOLLOW") || TextUtils.equals(str, "video.like.action.NOTIFY_ADD_FOLLOW_REQUESTED")) {
            if (bundle == null) {
                return;
            }
            ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("video.like.action.NOTIFY_ADD_FOLLOW_UIDS");
            this.f16521d.m14867S(integerArrayList);
            if (integerArrayList == null || !integerArrayList.contains(Integer.valueOf(m15034B0().uintValue()))) {
                return;
            }
            m15003Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_DELETE_FOLLOW")) {
            if (bundle == null) {
                return;
            }
            ArrayList<Integer> integerArrayList2 = bundle.getIntegerArrayList("video.like.action.NOTIFY_DELETE_FOLLOW_UIDS");
            this.f16521d.m14867S(integerArrayList2);
            if (integerArrayList2 == null || !integerArrayList2.contains(Integer.valueOf(m15034B0().uintValue()))) {
                return;
            }
            m15003Q0();
            return;
        }
        if ("video.like.action.NOTIFY_KANKAN_VIDEO_DELETED".equals(str) || "video.like.action.NOTIFY_KANKAN_VIDEO_PUBLISH".equals(str) || "video.like.action.NOTIFY_KANKAN_ATLAS_PUBLISH".equals(str) || "video.like.action.NOTIFY_KANKAN_VIDEO_LIKE_CHANGED".equals(str) || "video.like.action.NOTIFY_FAVORITES_VIDEO_CHANGE".equals(str) || "local_collect_music".equals(str) || ".action.NOTIFY_FANS_GROUP_CHANGE".equals(str) || ".action.NOTIFY_RECOMMEND_TO_FRIEND_ACTION".equals(str)) {
            m15058i0(-1);
            return;
        }
        if (".action.NOTIFY_FAVORITES_STICKER_CHANGE".equals(str)) {
            this.f16524h = 7;
            KKUserInfo kKUserInfo = this.f16528l;
            if (kKUserInfo != null) {
                ((BaseProfilePage) this).c.e9(new z.l(new h9n(7, kKUserInfo.getVideosNum(), this.f16528l.getLikesNum(), this.f16528l.getTopicsNum(), this.f16528l.getSuperFollowVideosNum(), this.f16528l.getFavoritesVideoAndMusicNum(), this.f16528l.getUserFansGroupCount(), this.f16528l.getRepostPostNum())));
                return;
            }
            return;
        }
        if (".action.NOTIFY_USER_FAVORITE_COLLECTION_CHANGE".equals(str) || "topic_follow_changed".equals(str) || ".action.NOTIFY_FAVORITES_POI_CHANGE".equals(str)) {
            this.f16524h = 7;
            m15058i0(7);
            return;
        }
        if ("action_profile_live_status_changed".equals(str)) {
            if (bundle == null) {
                return;
            }
            int i = bundle.getInt("key_live_uid");
            if (m15034B0() == null || i == 0 || m15034B0().uintValue() == i) {
                UserInfoStruct userInfoStructM15054g0 = m15054g0();
                if (bundle.getBoolean("key_user_live_status", false)) {
                    if (m15034B0() != null && userInfoStructM15054g0 != null && !userInfoStructM15054g0.isLiving) {
                        Intrinsics.checkNotNullParameter(userInfoStructM15054g0, "<this>");
                        if (userInfoStructM15054g0.isOnMic()) {
                            Bundle bundle2 = new Bundle();
                            bundle2.putInt("key_live_uid", m15034B0().uintValue());
                            sg.bigo.core.eventbus.z.y().w(bundle2, "action_update_user_live_info");
                            return;
                        }
                    }
                    if (userInfoStructM15054g0 == null || userInfoStructM15054g0.roomId != 0) {
                        return;
                    }
                    m15070w();
                    return;
                }
                if (m15034B0() == null || userInfoStructM15054g0 == null) {
                    return;
                }
                if (userInfoStructM15054g0.roomId <= 0) {
                    Intrinsics.checkNotNullParameter(userInfoStructM15054g0, "<this>");
                    if (!userInfoStructM15054g0.isOnMic()) {
                        return;
                    }
                }
                userInfoStructM15054g0.roomId = 0L;
                userInfoStructM15054g0.micOwnerUid = 0L;
                userInfoStructM15054g0.micRoomId = 0L;
                Bundle bundle3 = new Bundle();
                bundle3.putInt("key_live_uid", m15034B0().uintValue());
                sg.bigo.core.eventbus.z.y().w(bundle3, "action_update_user_live_info");
                return;
            }
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_ADD_STAR_FRIEND")) {
            if (bundle == null || (parcelableArrayList2 = bundle.getParcelableArrayList("video.like.action.NOTIFY_ADD_STAR_FRIEND_UIDS")) == null || !parcelableArrayList2.contains(m15034B0())) {
                return;
            }
            m15003Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_DELETE_STAR_FRIEND")) {
            if (bundle == null || (parcelableArrayList = bundle.getParcelableArrayList("video.like.action.NOTIFY_DELETE_STAR_FRIEND_UIDS")) == null || !parcelableArrayList.contains(m15034B0())) {
                return;
            }
            m15003Q0();
            return;
        }
        if (TextUtils.equals(str, "notify_visitor_count_changed")) {
            if (bundle != null) {
                bundle.getLong("key_total_visit_count");
                this.f16521d.m14857I(bundle.getLong("key_new_visit_count"), bundle.getLong("key_new_pat_count"));
                return;
            }
            return;
        }
        if (TextUtils.equals(str, "local_event_change_show_on_profile") || TextUtils.equals(str, "local_event_bind_third_account_success") || TextUtils.equals(str, "local_event_unbind_third_account")) {
            Runnable runnable = new Runnable() { // from class: s.b.p.page.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f16545z.m15040L0();
                }
            };
            this.f16533q = runnable;
            qdp.v(runnable, 3000L);
            return;
        }
        if (TextUtils.equals(str, "video.like.action.SYNC_USER_INFO")) {
            m15070w();
            this.f16521d.m14883g();
            m15003Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_UPDATE_RELATION_FOR_BECOME_FRIEND")) {
            if (bundle == null) {
                return;
            }
            ArrayList<Integer> integerArrayList3 = bundle.getIntegerArrayList("video.like.action.NOTIFY_UPDATE_RELATION_FOR_BECOME_FRIEND");
            this.f16521d.m14867S(integerArrayList3);
            if (integerArrayList3 == null || !integerArrayList3.contains(Integer.valueOf(m15034B0().uintValue()))) {
                return;
            }
            m15003Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_SUBSCRIBE_SUPERFOLLOW")) {
            m15003Q0();
            return;
        }
        if (TextUtils.equals(str, "video.like.action.NOTIFY_MY_USER_INFO")) {
            if (bundle == null) {
                return;
            }
            mo15064q0((UserInfoStruct) bundle.getParcelable("key_refresh_my_user_info"));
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
                this.f16526j.e9(new miq.x(bundle.getInt("key_like_visibility", 0)));
                return;
            }
        }
        if (bundle == null) {
            return;
        }
        int i2 = bundle.getInt("key_local_event_user_profile_change_dressup", -1);
        if (i2 == 0 || i2 == 1) {
            if (a() || m15034B0().isMyself()) {
                m15001P0();
                return;
            }
            return;
        }
        if (i2 != 2) {
            return;
        }
        long j = bundle.getLong("key_local_event_user_profile_change_uid");
        if (m15034B0().longValue() == j || (a() && j == x.w())) {
            m15001P0();
        }
    }

    public final void onLoadError(Throwable th) {
    }

    public final void onLoadFinish(List<AlbumBean> list) {
        if (u7e.y(list)) {
            return;
        }
        C10764z.m29909A().f41211p1.m46272a(list.get(0).getModified());
        new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public final void onUserLeaveHint() {
        if (m15034B0().isMyself()) {
            VideoWalkerStat.getInstance().onEvent("p_profile#ex");
        }
    }

    /* renamed from: q0 */
    protected void mo15064q0(@NonNull UserInfoStruct userInfoStruct) {
        if (!a() && userInfoStruct.isVisitProfileLimit()) {
            m15012X0();
        }
        ((BaseProfilePage) this).c.e9(new z.r(userInfoStruct));
        this.f16521d.m14877d(userInfoStruct);
        this.f16521d.m14882f0(userInfoStruct);
        if (m14992I0() || m14988F0() || m14995K0()) {
            m15017a1();
        }
        this.f16521d.mo14926U(userInfoStruct);
        this.f16521d.m14875c(userInfoStruct);
        m15014Y0();
        if (!x.c() && m15034B0().isMyself() && hgq.x()) {
            this.f16527k.m14110ck();
        }
        if (m14988F0() || m14995K0()) {
            this.f16521d.m14884g0(MakeCommonException.ERROR_CODE_OTHER);
            this.f16521d.m14886h0(MakeCommonException.ERROR_CODE_OTHER);
        }
    }

    /* renamed from: r0 */
    public final String m15065r0() {
        return vvj.y(m15034B0());
    }

    @org.jetbrains.annotations.Nullable
    /* renamed from: s0 */
    public final o51 m15066s0() {
        return o51.y();
    }

    /* renamed from: t0 */
    public final boolean m15067t0(MenuItem menuItem) {
        UserInfoStruct userInfoStructM15054g0 = m15054g0();
        if (userInfoStructM15054g0 != null && userInfoStructM15054g0.isAccountDeleted() && menuItem.getItemId() != 16908332) {
            pkp.w(c8m.d(2131886378), 0);
            return true;
        }
        if (userInfoStructM15054g0 != null && userInfoStructM15054g0.isVisitProfileLimit() && menuItem.getItemId() != 16908332) {
            pkp.w(c8m.d(2131891709), 0);
            return true;
        }
        int itemId = menuItem.getItemId();
        if (itemId == 16908332) {
            m15042N0();
            ((BaseProfilePage) this).y.finish();
            return true;
        }
        if (itemId == 2131361879) {
            m15048W0((byte) 9);
            return true;
        }
        if (itemId == 2131361861) {
            if (m14992I0()) {
                pkp.w(((BaseProfilePage) this).y.getString(2131886678), 0);
                return true;
            }
            if (!b.c(602, ((BaseProfilePage) this).y) && !m15034B0().isMyself() && !x.a()) {
                long jUintValue = 4294967295L & m15034B0().uintValue();
                bmb.z zVar = bmb.z;
                zVar.getClass();
                if (bmb.z.z() != null) {
                    CompatBaseActivity compatBaseActivity = ((BaseProfilePage) this).y;
                    zVar.getClass();
                    bmb.z.y(compatBaseActivity, jUintValue, userInfoStructM15054g0);
                }
                m15047U0((byte) 46, ((Integer) ((BaseProfilePage) this).c.Yc().getValue()).intValue(), ((Integer) ((BaseProfilePage) this).c.Ff().getValue()).intValue());
            }
            return true;
        }
        if (itemId != 2131361867) {
            if (itemId == 2131361886) {
                m15048W0((byte) 47);
                return true;
            }
            if (itemId != 2131361884) {
                return false;
            }
            if (userInfoStructM15054g0 != null) {
                UserReportWebActivity.e1.u(((BaseProfilePage) this).y, m15034B0(), userInfoStructM15054g0.getName() == null ? "" : userInfoStructM15054g0.getName(), tvi.N(((Byte) ((BaseProfilePage) this).c.za().getValue()).byteValue()), 3);
            }
            return true;
        }
        if (m14992I0()) {
            pkp.w(((BaseProfilePage) this).y.getString(2131886676), 0);
            return true;
        }
        int i = gn0.u;
        if (!sph.a()) {
            pkp.z(2131891180, 1);
        } else {
            if (((Byte) ((BaseProfilePage) this).c.za().getValue()).byteValue() == 4) {
                return true;
            }
            m15047U0((byte) 45, ((Integer) ((BaseProfilePage) this).c.Yc().getValue()).intValue(), ((Integer) ((BaseProfilePage) this).c.Ff().getValue()).intValue());
            UserInfoDataModel userInfoDataModel = this.f16522f;
            if (userInfoDataModel != null) {
                userInfoDataModel.k9((byte) 13, m15034B0().uintValue(), ((BaseProfilePage) this).y, (String) ((BaseProfilePage) this).c.d().getValue());
                pkk.w(((BaseProfilePage) this).c.x3(), m15034B0().longValue());
            }
        }
        return true;
    }

    /* renamed from: u0 */
    public final boolean m15068u0(Menu menu) {
        ((BaseProfilePage) this).y.getMenuInflater().inflate(2131623951, menu);
        final MenuItem menuItemFindItem = menu.findItem(2131361861);
        if (menuItemFindItem.getActionView() != null) {
            menuItemFindItem.getActionView().setOnClickListener(new View.OnClickListener() { // from class: video.like.eiq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((BaseProfilePage) this.f40780z).y.onOptionsItemSelected(menuItemFindItem);
                }
            });
        }
        final MenuItem menuItemFindItem2 = menu.findItem(2131361879);
        if (menuItemFindItem2.getActionView() != null) {
            menuItemFindItem2.getActionView().setOnClickListener(new View.OnClickListener() { // from class: video.like.fiq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((BaseProfilePage) this.f42237z).y.onOptionsItemSelected(menuItemFindItem2);
                }
            });
        }
        final MenuItem menuItemFindItem3 = menu.findItem(2131361867);
        if (menuItemFindItem3.getActionView() != null) {
            menuItemFindItem3.getActionView().setOnClickListener(new View.OnClickListener() { // from class: video.like.giq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((BaseProfilePage) this.f43397z).y.onOptionsItemSelected(menuItemFindItem3);
                }
            });
        }
        final MenuItem menuItemFindItem4 = menu.findItem(2131361886);
        if (menuItemFindItem4.getActionView() != null) {
            menuItemFindItem4.getActionView().setOnClickListener(new View.OnClickListener() { // from class: video.like.hiq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((BaseProfilePage) this.f44535z).y.onOptionsItemSelected(menuItemFindItem4);
                }
            });
        }
        final MenuItem menuItemFindItem5 = menu.findItem(2131361884);
        if (menuItemFindItem5.getActionView() != null) {
            menuItemFindItem5.getActionView().setOnClickListener(new View.OnClickListener() { // from class: video.like.iiq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ((BaseProfilePage) this.f45500z).y.onOptionsItemSelected(menuItemFindItem5);
                }
            });
        }
        this.f16521d.m14901p0(menu);
        this.f16521d.m14863N();
        this.f16521d.m14890j0();
        return true;
    }

    /* renamed from: v0 */
    final boolean m15069v0() {
        return m15038J0() && !m15037H0();
    }

    /* renamed from: w */
    public final void m15070w() {
        if (a()) {
            m15049Z0(x.z());
        }
        if (this.f16535s.compareAndSet(false, true)) {
            sg.bigo.likee.moment.utils.x.x(((BaseProfilePage) this).y.getLifecycle(), new Function0() { // from class: s.b.p.page.e
                public final Object invoke() {
                    UserProfilePage userProfilePage = this.f16546z;
                    userProfilePage.b().reportRequestStart(518685);
                    UserInfoDataModel userInfoDataModel = userProfilePage.f16522f;
                    if (userInfoDataModel != null) {
                        userInfoDataModel.s9(userProfilePage.m15034B0().uintValue(), userProfilePage.a());
                    }
                    return Unit.z;
                }
            });
        }
    }

    /* renamed from: x0 */
    protected void mo15071x0() {
        if (c() || m15034B0().isMyself()) {
            return;
        }
        m15034B0().uintValue();
        this.f16521d.m14865P();
    }

    @NotNull
    /* renamed from: y0 */
    public final int m15072y0() {
        if (((BaseProfilePage) this).c.P0().getValue() != null) {
            return ((Integer) ((BaseProfilePage) this).c.P0().getValue()).intValue();
        }
        return 0;
    }

    /* renamed from: z */
    public final void m15073z() {
        if (m15034B0().isMyself()) {
            VideoWalkerStat.getInstance().onEvent("p_profile#fi");
        } else {
            RateGPConditionUtils.A();
            C5911x c5911x = C5911x.f16609z;
            C5911x.m15135e();
        }
        VideoWalkerStat.xlogInfo("user profile will finish");
    }

    /* renamed from: z0 */
    abstract Bundle mo14925z0();
}

~~~

## sg/bigo/flashcall/AbstractC6161z.java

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
/* loaded from: /tmp/dex1/classes28.dex */
public abstract class AbstractC6161z extends lh {

    /* renamed from: sg.bigo.flashcall.z$a */
    public static final class a extends AbstractC6161z {

        /* renamed from: x */
        @Nullable
        private final PhoneCallLogData f17108x;

        /* renamed from: y */
        @NotNull
        private final UserRegisterInfo f17109y;

        /* renamed from: z */
        @NotNull
        private final HashMap<String, String> f17110z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull HashMap<String, String> map, @NotNull UserRegisterInfo userRegisterInfo, @Nullable PhoneCallLogData phoneCallLogData) {
            super("RegWithPin", null);
            Intrinsics.checkNotNullParameter(map, "infos");
            Intrinsics.checkNotNullParameter(userRegisterInfo, "registerInfo");
            this.f17110z = map;
            this.f17109y = userRegisterInfo;
            this.f17108x = phoneCallLogData;
        }

        @NotNull
        /* renamed from: w */
        public final UserRegisterInfo m15690w() {
            return this.f17109y;
        }

        @NotNull
        /* renamed from: x */
        public final HashMap<String, String> m15691x() {
            return this.f17110z;
        }

        @Nullable
        /* renamed from: y */
        public final PhoneCallLogData m15692y() {
            return this.f17108x;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$b */
    public static final class b extends AbstractC6161z {
        public b() {
            super("TimeOut", null);
        }
    }

    /* renamed from: sg.bigo.flashcall.z$u */
    public static final class u extends AbstractC6161z {

        /* renamed from: x */
        @Nullable
        private final PhoneCallLogData f17111x;

        /* renamed from: y */
        private final short f17112y;

        /* renamed from: z */
        @NotNull
        private final String f17113z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(@NotNull String str, short s2, @Nullable PhoneCallLogData phoneCallLogData) {
            super("LoginWithPinCode", null);
            Intrinsics.checkNotNullParameter(str, "pin");
            this.f17113z = str;
            this.f17112y = s2;
            this.f17111x = phoneCallLogData;
        }

        @NotNull
        /* renamed from: w */
        public final String m15693w() {
            return this.f17113z;
        }

        /* renamed from: x */
        public final short m15694x() {
            return this.f17112y;
        }

        @Nullable
        /* renamed from: y */
        public final PhoneCallLogData m15695y() {
            return this.f17111x;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$v */
    public static final class v extends AbstractC6161z {

        /* renamed from: z */
        private final long f17114z;

        public v(long j) {
            super("ListenFlashCall", null);
            this.f17114z = j;
        }

        /* renamed from: y */
        public final long m15696y() {
            return this.f17114z;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$w */
    public static final class w extends AbstractC6161z {
        public w() {
            super("GoToPhoneChannelPage", null);
        }
    }

    /* renamed from: sg.bigo.flashcall.z$x */
    public static final class x extends AbstractC6161z {

        /* renamed from: z */
        private final long f17115z;

        public x(long j) {
            super("GetFlashCallNumber", null);
            this.f17115z = j;
        }

        /* renamed from: y */
        public final long m15697y() {
            return this.f17115z;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$y */
    public static final class y extends AbstractC6161z {

        /* renamed from: x */
        @Nullable
        private final PhoneCallLogData f17116x;

        /* renamed from: y */
        private final short f17117y;

        /* renamed from: z */
        @NotNull
        private final String f17118z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public y(@NotNull String str, short s2, @Nullable PhoneCallLogData phoneCallLogData) {
            super("CheckPinCodeAndSetPwd", null);
            Intrinsics.checkNotNullParameter(str, "pin");
            this.f17118z = str;
            this.f17117y = s2;
            this.f17116x = phoneCallLogData;
        }

        @NotNull
        /* renamed from: w */
        public final String m15698w() {
            return this.f17118z;
        }

        /* renamed from: x */
        public final short m15699x() {
            return this.f17117y;
        }

        @Nullable
        /* renamed from: y */
        public final PhoneCallLogData m15700y() {
            return this.f17116x;
        }
    }

    /* renamed from: sg.bigo.flashcall.z$z */
    public static final class z extends AbstractC6161z {

        /* renamed from: y */
        private final boolean f17119y;

        /* renamed from: z */
        private final long f17120z;

        public z(long j, boolean z) {
            super("CheckCallLog", null);
            this.f17120z = j;
            this.f17119y = z;
        }

        /* renamed from: x */
        public final boolean m15701x() {
            return this.f17119y;
        }

        /* renamed from: y */
        public final long m15702y() {
            return this.f17120z;
        }
    }

    public AbstractC6161z(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("FlashCallVerifyAction/" + str);
    }
}

~~~

## sg/bigo/flashcall/C6147a.java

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
import sg.bigo.live.pref.C10764z;
import video.like.enf;
import video.like.hrp;
import video.like.rrp;
import video.like.uw2;
import video.like.yk3;
import video.like.zua;

/* renamed from: sg.bigo.flashcall.a */
/* loaded from: /tmp/dex1/classes28.dex */
public final class C6147a implements zua {

    /* renamed from: x */
    final /* synthetic */ PhoneCallLogData f17073x;

    /* renamed from: y */
    final /* synthetic */ String f17074y;

    /* renamed from: z */
    final /* synthetic */ FlashCallVerifyViewModelImpl f17075z;

    C6147a(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, String str, PhoneCallLogData phoneCallLogData) {
        this.f17075z = flashCallVerifyViewModelImpl;
        this.f17074y = str;
        this.f17073x = phoneCallLogData;
    }

    /* renamed from: Wc */
    public final void m15646Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17075z;
        hrp.x("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin fail, error=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m15645yk().getOpType());
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15631nk(), new uw2(i, str, z, this.f17074y, this.f17073x));
        enf enfVarY = enf.y();
        enfVarY.o("flashcall_fail", String.valueOf(i));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
        enfVarY.w(441);
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m15647f4(@Nullable Map<Object, Object> map) throws RemoteException {
        int iA;
        long jCurrentTimeMillis = System.currentTimeMillis();
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17075z;
        enf.y().a(2, flashCallVerifyViewModelImpl.m15645yk().getOpType().toCodeVerificationSrc(), (jCurrentTimeMillis - flashCallVerifyViewModelImpl.m15633pk()) / 1000);
        enf enfVarY = enf.y();
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
        enfVarY.w(440);
        try {
            iA = yk3.A();
            try {
                yk3.P(flashCallVerifyViewModelImpl.m15645yk().getServerPhoneNum());
                C10764z.m29933x().f29840b.m50401a(flashCallVerifyViewModelImpl.m15645yk().getPhoneWithCountry());
            } catch (YYServiceUnboundException unused) {
            }
        } catch (YYServiceUnboundException unused2) {
            iA = 0;
        }
        hrp.u("FlashCallVerifyViewModelImpl", "checkPinCodeForLogin onOpSuccess, cur uid:" + iA);
        sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
        FlashCallVerifyViewModelImpl.m15606ak(flashCallVerifyViewModelImpl);
        sg.bigo.live.login.b.J(false);
        sg.bigo.live.login.b.E("7", (PinCodeType) null);
    }

    /* renamed from: z4 */
    public final void m15648z4() throws RemoteException {
    }
}

~~~

## sg/bigo/flashcall/C6149c.java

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
/* loaded from: /tmp/dex1/classes28.dex */
public final class C6149c implements zua {

    /* renamed from: w */
    final /* synthetic */ short f17077w;

    /* renamed from: x */
    final /* synthetic */ PhoneCallLogData f17078x;

    /* renamed from: y */
    final /* synthetic */ String f17079y;

    /* renamed from: z */
    final /* synthetic */ FlashCallVerifyViewModelImpl f17080z;

    C6149c(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, String str, PhoneCallLogData phoneCallLogData, short s2) {
        this.f17080z = flashCallVerifyViewModelImpl;
        this.f17079y = str;
        this.f17078x = phoneCallLogData;
        this.f17077w = s2;
    }

    /* renamed from: Wc */
    public final void m15650Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17080z;
        hrp.x("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd fail, reason=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m15645yk() + ".opType");
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15628lk(), new sw2(i, str, z, this.f17079y, this.f17078x, this.f17077w));
        enf enfVarY = enf.y();
        enfVarY.o("flashcall_fail", String.valueOf(i));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
        enfVarY.w(441);
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m15651f4(@Nullable Map<Object, Object> map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17080z;
        hrp.u("FlashCallVerifyViewModelImpl", "doCheckPinCodeAndSetPwd onOpSuccess");
        sg.bigo.live.login.b.J(false);
        try {
            rrp.w();
            flashCallVerifyViewModelImpl.m15645yk().getServerPhoneNum();
            yk3.M();
            yk3.P(flashCallVerifyViewModelImpl.m15645yk().getServerPhoneNum());
        } catch (YYServiceUnboundException unused) {
        }
        enf.y().a(2, flashCallVerifyViewModelImpl.m15645yk().getOpType().toCodeVerificationSrc(), (System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()) / 1000);
        enf enfVarY = enf.y();
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - flashCallVerifyViewModelImpl.m15633pk()));
        enfVarY.w(440);
        FlashCallVerifyViewModelImpl.m15606ak(flashCallVerifyViewModelImpl);
        sg.bigo.sdk.blivestat.u.H().a0(rrp.w(), "phone");
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15629mk(), new tw2(this.f17079y, this.f17078x));
    }

    /* renamed from: z4 */
    public final void m15652z4() throws RemoteException {
    }
}

~~~

## sg/bigo/flashcall/C6151e.java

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
import sg.bigo.flashcall.AbstractC6161z;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import video.like.enf;
import video.like.hrp;
import video.like.nma;
import video.like.s29;

/* renamed from: sg.bigo.flashcall.e */
/* loaded from: /tmp/dex1/classes28.dex */
public final class C6151e implements nma {

    /* renamed from: y */
    final /* synthetic */ long f17084y;

    /* renamed from: z */
    final /* synthetic */ FlashCallVerifyViewModelImpl f17085z;

    C6151e(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, long j) {
        this.f17085z = flashCallVerifyViewModelImpl;
        this.f17084y = j;
    }

    /* renamed from: Ug */
    public final void m15655Ug(int i, int i2) throws RemoteException {
        hrp.x("FlashCallVerifyViewModelImpl", "getFlashCallNumber onOpFailed " + i);
        sg.bigo.live.login.b.D("7", (PinCodeType) null);
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17085z;
        flashCallVerifyViewModelImpl.m15619Bk(flashCallVerifyViewModelImpl.m15638sk() + 1);
        enf enfVarY = enf.y();
        enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m15604Ak()));
        enfVarY.o("flashcall_fail", String.valueOf(i));
        enfVarY.o("required_pincode_type", String.valueOf(i2));
        enfVarY.o("get_pin_count", String.valueOf(flashCallVerifyViewModelImpl.m15638sk()));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - this.f17084y));
        enfVarY.w(460);
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15634qk(), new s29(i, i2));
        if (i == 2 || i == 11 || i == 13) {
            FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, "6");
            return;
        }
        if (i != 422) {
            FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, MakeCommonException.ERROR_CODE_OTHER);
            return;
        }
        enf enfVarY2 = enf.y();
        flashCallVerifyViewModelImpl.m15645yk().getPurePhone();
        Country country = flashCallVerifyViewModelImpl.m15645yk().getCountry();
        String str = country != null ? country.prefix : null;
        if (str == null) {
            str = "";
        }
        enfVarY2.d(str);
        FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, "4");
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m15656c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) throws RemoteException {
        hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber success, SMS template:" + str + ", c_code:" + i + " flashcallPrefix:" + str3 + " requiredPincodeType:" + i2);
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17085z;
        if (flashCallVerifyViewModelImpl.m15645yk().isSignUp()) {
            FlashCallVerifyViewModelImpl.m15613hk(flashCallVerifyViewModelImpl, "1");
        }
        long j3 = this.f17084y;
        if (str3 != null && str3.length() != 0) {
            FlashCallVerifyViewModelImpl.m15612gk(flashCallVerifyViewModelImpl, j3);
            flashCallVerifyViewModelImpl.m15617zk(j3, str3);
            flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15635rk(), Unit.z);
            return;
        }
        hrp.x("FlashCallVerifyViewModelImpl", "get pin code success, but flashcallPrefix is null:" + str3);
        flashCallVerifyViewModelImpl.m15619Bk(flashCallVerifyViewModelImpl.m15638sk() + 1);
        enf enfVarY = enf.y();
        enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m15604Ak()));
        enfVarY.o("flashcall_fail", MakeCommonException.ERROR_CODE_OTHER);
        enfVarY.o("get_pin_count", String.valueOf(flashCallVerifyViewModelImpl.m15638sk()));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - j3));
        enfVarY.w(460);
        flashCallVerifyViewModelImpl.e9(new AbstractC6161z.w());
    }
}

~~~

## sg/bigo/flashcall/C6153g.java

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
/* loaded from: /tmp/dex1/classes28.dex */
public final class C6153g implements zua {

    /* renamed from: x */
    final /* synthetic */ PhoneCallLogData f17086x;

    /* renamed from: y */
    final /* synthetic */ FlashCallVerifyViewModelImpl f17087y;

    /* renamed from: z */
    final /* synthetic */ UserRegisterInfo f17088z;

    C6153g(UserRegisterInfo userRegisterInfo, FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, PhoneCallLogData phoneCallLogData) {
        this.f17088z = userRegisterInfo;
        this.f17087y = flashCallVerifyViewModelImpl;
        this.f17086x = phoneCallLogData;
    }

    /* renamed from: Wc */
    public final void m15657Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17087y;
        hrp.x("FlashCallVerifyViewModelImpl", "performRegWithPinReq fail, reason=" + i + ",data=" + str + ",params.opType=" + flashCallVerifyViewModelImpl.m15645yk().getOpType());
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15643wk(), new exl(i, str2));
        sg.bigo.live.login.b.G();
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m15658f4(@Nullable Map<Object, Object> map) throws RemoteException {
        UserRegisterInfo userRegisterInfo = this.f17088z;
        hrp.u("FlashCallVerifyViewModelImpl", "performRegWithPinReq onOpSuccess");
        try {
            yk3.G(userRegisterInfo, (String) null);
        } catch (YYServiceUnboundException unused) {
        }
        sg.bigo.live.login.b.J(true);
        FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl = this.f17087y;
        flashCallVerifyViewModelImpl.emit(flashCallVerifyViewModelImpl.m15644xk(), new fxl(userRegisterInfo, this.f17086x));
        enf enfVarY = enf.y();
        enfVarY.o("phone_register_from", "2");
        enfVarY.w(129);
        sg.bigo.live.login.b.E("7", (PinCodeType) null);
        w82.y().getClass();
        w82.b("phone");
        Bundle bundle = new Bundle();
        bundle.putString("isNewUser", "1");
        bundle.putString("loginType", "255");
        AppEventsLogger.C0556z c0556z = AppEventsLogger.f1421y;
        Context contextW = rrp.w();
        c0556z.getClass();
        AppEventsLogger.C0556z.m1367y(contextW).m1365y(bundle, "AdEvent_Login");
        rrp.w();
        hnf.y(12);
    }

    /* renamed from: z4 */
    public final void m15659z4() throws RemoteException {
    }
}

~~~

## sg/bigo/flashcall/C6158w.java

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
import sg.bigo.live.pref.C10764z;
import video.like.hrp;
import video.like.xc3;
import video.like.zja;

/* renamed from: sg.bigo.flashcall.w */
/* loaded from: /tmp/dex1/classes28.dex */
public final class C6158w implements zja {

    /* renamed from: sg.bigo.flashcall.w$y */
    public /* synthetic */ class y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f17102z;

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
            f17102z = iArr;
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
    private static boolean m15679w(LoginOperationType loginOperationType) {
        int i = y.f17102z[loginOperationType.ordinal()];
        if (i != 1 && i != 2 && i != 3 && i != 4 && i != 5) {
            int i2 = xc3.z;
            return false;
        }
        hrp.u("FlashCallVerifyImpl", "isChannelSupport: opType:" + loginOperationType + " false");
        return true;
    }

    /* renamed from: x */
    public void m15680x(@NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull PhoneVerifyParams phoneVerifyParams, boolean z2) {
        Intrinsics.checkNotNullParameter(compatBaseActivity, "context");
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        hrp.u("FlashCallVerifyImpl", "startFlashCallVerify");
        FlashCallVerifyActivity.f17023r0.getClass();
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) FlashCallVerifyActivity.class);
        intent.putExtra("extra_param", (Parcelable) phoneVerifyParams);
        intent.putExtra("extra_force_request_permission", z2);
        compatBaseActivity.startActivity(intent);
    }

    /* renamed from: y */
    public boolean m15681y(@NotNull Activity activity, @NotNull LoginOperationType loginOperationType) {
        Intrinsics.checkNotNullParameter(activity, "act");
        Intrinsics.checkNotNullParameter(loginOperationType, "opType");
        m.x.common.utils.network.x.z.getClass();
        hrp.u("FlashCallVerifyImpl", "canShowFlashCallChannel hasSIMCard: " + x.z.w() + ", isAirModeOn:" + x.z.v(activity) + ",flashCallPermissionReqTime:" + C10764z.m29933x().f29725R5.m44346v() + ", DeniedPhonePermissions size:" + PhoneCallControlUtils.m15668x().size() + ", todayFlashCallFailedTime isToday:" + Utils.P(C10764z.m29933x().f29737S5.m46274v()) + ",todayFlashCallFailedCount:" + C10764z.m29933x().f29749T5.m44346v() + ",");
        if (m15679w(loginOperationType)) {
            return false;
        }
        boolean zW = x.z.w();
        int i = ABSettingsConsumer.n4;
        return ABSettingsDelegate.INSTANCE.isSupportFlashCallVerify() && zW && !x.z.v(activity);
    }

    /* renamed from: z */
    public boolean m15682z(@NotNull Activity activity, @NotNull LoginOperationType loginOperationType) {
        Intrinsics.checkNotNullParameter(activity, "act");
        Intrinsics.checkNotNullParameter(loginOperationType, "opType");
        m.x.common.utils.network.x.z.getClass();
        hrp.u("FlashCallVerifyImpl", "canUseFlashCall hasSIMCard: " + x.z.w() + ", isAirModeOn:" + x.z.v(activity) + ",flashCallPermissionReqTime:" + C10764z.m29933x().f29725R5.m44346v() + ", DeniedPhonePermissions size:" + PhoneCallControlUtils.m15668x().size() + ", todayFlashCallFailedTime isToday:" + Utils.P(C10764z.m29933x().f29737S5.m46274v()) + ",todayFlashCallFailedCount:" + C10764z.m29933x().f29749T5.m44346v() + ",");
        if (m15679w(loginOperationType)) {
            return false;
        }
        boolean zW = x.z.w();
        int i = ABSettingsConsumer.n4;
        if (!ABSettingsDelegate.INSTANCE.isSupportFlashCallVerify() || !zW || x.z.v(activity)) {
            return false;
        }
        if (Utils.P(C10764z.m29933x().f29737S5.m46274v())) {
            int iM44346v = C10764z.m29933x().f29749T5.m44346v();
            FlashCallVerifyComponent.f17036j.getClass();
            if (iM44346v >= ((Number) FlashCallVerifyComponent.f17037k.getValue()).intValue()) {
                return false;
            }
        }
        if (PhoneCallControlUtils.m15668x().size() != 0) {
            return C10764z.m29933x().f29725R5.m44346v() < 2 && (C10764z.m29933x().f29725R5.m44346v() <= 0 || PhoneCallControlUtils.m15670z(activity));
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
import sg.bigo.flashcall.AbstractC6161z;
import sg.bigo.flashcall.C6159x;
import sg.bigo.flashcall.FlashCallVerifyComponent;
import sg.bigo.flashcall.InterfaceC6154u;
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
/* loaded from: /tmp/dex1/classes28.dex */
public final class FlashCallVerifyComponent extends ViewComponent {

    /* renamed from: j */
    @NotNull
    public static final C6143z f17036j = new C6143z(null);

    /* renamed from: k */
    @NotNull
    private static final kqd<Integer> f17037k = kotlin.x.y(new Function0<Integer>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent$Companion$oneDayFlashCallFailedMaxCount$2
        @NotNull
        /* renamed from: invoke, reason: merged with bridge method [inline-methods] */
        public final Integer m57032invoke() {
            return Integer.valueOf(CloudSettingsDelegate.INSTANCE.flashCallOneDayFailMaxCount());
        }
    });

    /* renamed from: b */
    @NotNull
    private final InterfaceC6154u f17038b;

    /* renamed from: c */
    @NotNull
    private final PhoneVerifyParams f17039c;

    /* renamed from: d */
    @NotNull
    private final FragmentManager f17040d;

    /* renamed from: f */
    @NotNull
    private final CompatBaseActivity<?> f17041f;

    /* renamed from: g */
    @NotNull
    private final C6159x f17042g;

    /* renamed from: h */
    @NotNull
    private final g18 f17043h;

    /* renamed from: i */
    private long f17044i;

    @Metadata
    @SourceDebugExtension({"SMAP\nFlashCallVerifyComponent.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FlashCallVerifyComponent.kt\nsg/bigo/flashcall/FlashCallVerifyComponent$onCreate$3\n+ 2 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,529:1\n262#2,2:530\n262#2,2:532\n262#2,2:534\n*S KotlinDebug\n*F\n+ 1 FlashCallVerifyComponent.kt\nsg/bigo/flashcall/FlashCallVerifyComponent$onCreate$3\n*L\n110#1:530,2\n112#1:532,2\n123#1:534,2\n*E\n"})
    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$3 */
    static final class C61333 extends Lambda implements Function1<s29, Unit> {
        C61333() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(s29 s29Var, FlashCallVerifyComponent flashCallVerifyComponent, DialogInterface dialogInterface) {
            Intrinsics.checkNotNullParameter(s29Var, "$data");
            Intrinsics.checkNotNullParameter(flashCallVerifyComponent, "this$0");
            if (s29Var.m50064z() == 453) {
                flashCallVerifyComponent.m15595R0().e9(new AbstractC6161z.w());
                TextView textView = flashCallVerifyComponent.m15588K0().f42809u;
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
            FlashCallVerifyComponent.this.m15591N0().S0();
            VerifyOverTimesDialog.z zVar = VerifyOverTimesDialog.Companion;
            int iM50064z = s29Var.m50064z();
            PinCodeType pinCodeType = PinCodeType.FLASH_CALL;
            zVar.getClass();
            if (VerifyOverTimesDialog.z.z(iM50064z, pinCodeType)) {
                FragmentManager fragmentManagerM15594Q0 = FlashCallVerifyComponent.this.m15594Q0();
                int codeVerificationSrc = FlashCallVerifyComponent.this.m15592O0().getOpType().toCodeVerificationSrc();
                int iM50064z2 = s29Var.m50064z();
                final FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
                VerifyOverTimesDialog.z.y(fragmentManagerM15594Q0, codeVerificationSrc, iM50064z2, new Function0<Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.3.1
                    {
                        super(0);
                    }

                    public /* bridge */ /* synthetic */ Object invoke() {
                        m57033invoke();
                        return Unit.z;
                    }

                    /* renamed from: invoke, reason: collision with other method in class */
                    public final void m57033invoke() {
                        PhoneVerifyChannelChooseActivity.z zVar2 = PhoneVerifyChannelChooseActivity.l0;
                        CompatBaseActivity compatBaseActivityW0 = flashCallVerifyComponent.w0();
                        Intrinsics.checkNotNull(compatBaseActivityW0, "null cannot be cast to non-null type com.yy.iheima.CompatBaseActivity<*>");
                        PhoneVerifyParams phoneVerifyParamsM15592O0 = flashCallVerifyComponent.m15592O0();
                        StatValuePhonePageSource.z zVar3 = StatValuePhonePageSource.Companion;
                        PinCodeType pinCodeType2 = PinCodeType.FLASH_CALL;
                        zVar3.getClass();
                        StatValuePhonePageSource statValuePhonePageSourceZ = StatValuePhonePageSource.z.z(pinCodeType2);
                        zVar2.getClass();
                        PhoneVerifyChannelChooseActivity.z.z(compatBaseActivityW0, phoneVerifyParamsM15592O0, statValuePhonePageSourceZ);
                    }
                });
                TextView textView = FlashCallVerifyComponent.this.m15588K0().f42809u;
                Intrinsics.checkNotNullExpressionValue(textView, "tvTryOtherMethod");
                textView.setVisibility(0);
                return;
            }
            if (s29Var.m50064z() == 525 && s29Var.m50063y() == PinCodeType.PIN_CODE.getValue()) {
                TextView textView2 = FlashCallVerifyComponent.this.m15588K0().f42809u;
                Intrinsics.checkNotNullExpressionValue(textView2, "tvTryOtherMethod");
                textView2.setVisibility(0);
                FlashCallVerifyComponent.this.m15591N0().S0();
                LoginHelperKt.a((Function0) null, FlashCallVerifyComponent.this.m15591N0(), FlashCallVerifyComponent.this.m15592O0(), pinCodeType);
                return;
            }
            if (s29Var.m50064z() != 522) {
                CompatBaseActivity<?> compatBaseActivityM15591N0 = FlashCallVerifyComponent.this.m15591N0();
                String strZ = p6m.z(s29Var.m50064z(), rrp.w());
                final FlashCallVerifyComponent flashCallVerifyComponent2 = FlashCallVerifyComponent.this;
                compatBaseActivityM15591N0.Ui(0, strZ, (MaterialDialog.a) null, new DialogInterface.OnDismissListener() { // from class: sg.bigo.flashcall.y
                    @Override // android.content.DialogInterface.OnDismissListener
                    public final void onDismiss(DialogInterface dialogInterface) {
                        FlashCallVerifyComponent.C61333.invoke$lambda$0(s29Var, flashCallVerifyComponent2, dialogInterface);
                    }
                });
                FlashCallVerifyComponent.this.m15599V0();
            }
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$w */
    public static final class C6140w implements AccountDeletingDialog.y {

        /* renamed from: x */
        final /* synthetic */ PhoneCallLogData f17050x;

        /* renamed from: y */
        final /* synthetic */ String f17051y;

        C6140w(String str, PhoneCallLogData phoneCallLogData) {
            this.f17051y = str;
            this.f17050x = phoneCallLogData;
        }

        /* renamed from: z */
        public final void m15601z() {
            FlashCallVerifyComponent.this.m15595R0().e9(new AbstractC6161z.u(this.f17051y, (short) 64, this.f17050x));
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$x */
    public static final class C6141x implements a92 {
        C6141x() {
        }

        @Override // video.like.a92
        /* renamed from: z */
        public final void mo15602z() {
            FlashCallVerifyComponent.this.m15591N0().finish();
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$y */
    public static final class C6142y implements AccountDeletingDialog.y {

        /* renamed from: y */
        final /* synthetic */ sw2 f17054y;

        C6142y(sw2 sw2Var) {
            this.f17054y = sw2Var;
        }

        /* renamed from: z */
        public final void m15603z() {
            FlashCallVerifyComponent flashCallVerifyComponent = FlashCallVerifyComponent.this;
            if (flashCallVerifyComponent.m15592O0().getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || flashCallVerifyComponent.m15592O0().getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
                InterfaceC6154u interfaceC6154uM15595R0 = flashCallVerifyComponent.m15595R0();
                sw2 sw2Var = this.f17054y;
                interfaceC6154uM15595R0.e9(new AbstractC6161z.y(sw2Var.m50640w(), (short) 64, sw2Var.m50643z()));
            }
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$z */
    public static final class C6143z {
        public C6143z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashCallVerifyComponent(@NotNull bxd bxdVar, @NotNull InterfaceC6154u interfaceC6154u, @NotNull PhoneVerifyParams phoneVerifyParams, @NotNull FragmentManager fragmentManager, @NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull C6159x c6159x, @NotNull g18 g18Var) {
        super(bxdVar);
        Intrinsics.checkNotNullParameter(bxdVar, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interfaceC6154u, "viewModel");
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        Intrinsics.checkNotNullParameter(fragmentManager, "supportFragmentManager");
        Intrinsics.checkNotNullParameter(compatBaseActivity, "flashCallActivity");
        Intrinsics.checkNotNullParameter(c6159x, "countDownTimer");
        Intrinsics.checkNotNullParameter(g18Var, "binding");
        this.f17038b = interfaceC6154u;
        this.f17039c = phoneVerifyParams;
        this.f17040d = fragmentManager;
        this.f17041f = compatBaseActivity;
        this.f17042g = c6159x;
        this.f17043h = g18Var;
    }

    /* renamed from: F0 */
    public static final void m15583F0(FlashCallVerifyComponent flashCallVerifyComponent) {
        new LoginForwardInterseptor(0, 2, false, flashCallVerifyComponent.f17041f, (String) null).execute();
    }

    /* renamed from: H0 */
    public static final void m15585H0(FlashCallVerifyComponent flashCallVerifyComponent, UserRegisterInfo userRegisterInfo, PhoneCallLogData phoneCallLogData) {
        flashCallVerifyComponent.getClass();
        rrp.w();
        vl0.y(4);
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f17039c;
        String phoneWithCountry = phoneVerifyParams.getPhoneWithCountry();
        byte reportType = phoneVerifyParams.getReportType();
        String str = userRegisterInfo.pinCode;
        zVar.getClass();
        SimplifyPwSettingActivity.z.z(flashCallVerifyComponent.f17041f, phoneWithCountry, reportType, 10, str, phoneCallLogData);
        flashCallVerifyComponent.f17041f.finish();
    }

    /* renamed from: I0 */
    public static final void m15586I0(FlashCallVerifyComponent flashCallVerifyComponent, String str, byte[] bArr, byte[] bArr2, PhoneCallLogData phoneCallLogData) {
        flashCallVerifyComponent.getClass();
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f17039c;
        long serverPhoneNum = phoneVerifyParams.getServerPhoneNum();
        Country country = phoneVerifyParams.getCountry();
        String str2 = country != null ? country.code : null;
        zVar.getClass();
        CompatBaseActivity<?> compatBaseActivity = flashCallVerifyComponent.f17041f;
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
    public static final void m15587J0(FlashCallVerifyComponent flashCallVerifyComponent, String str, byte[] bArr, byte[] bArr2, PhoneCallLogData phoneCallLogData) {
        flashCallVerifyComponent.getClass();
        UserRegisterInfo userRegisterInfo = new UserRegisterInfo();
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyComponent.f17039c;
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
            flashCallVerifyComponent.f17041f.finish();
        } else {
            flashCallVerifyComponent.f17038b.e9(new AbstractC6161z.a(map, userRegisterInfo, phoneCallLogData));
        }
    }

    @NotNull
    /* renamed from: K0 */
    public final g18 m15588K0() {
        return this.f17043h;
    }

    @NotNull
    /* renamed from: L0 */
    public final C6159x m15589L0() {
        return this.f17042g;
    }

    /* renamed from: M0 */
    public final long m15590M0() {
        return this.f17044i;
    }

    @NotNull
    /* renamed from: N0 */
    public final CompatBaseActivity<?> m15591N0() {
        return this.f17041f;
    }

    @NotNull
    /* renamed from: O0 */
    public final PhoneVerifyParams m15592O0() {
        return this.f17039c;
    }

    /* renamed from: P0 */
    public final void m15593P0() {
        this.f17041f.mf(2131893378);
        this.f17038b.e9(new AbstractC6161z.w());
    }

    @NotNull
    /* renamed from: Q0 */
    public final FragmentManager m15594Q0() {
        return this.f17040d;
    }

    @NotNull
    /* renamed from: R0 */
    public final InterfaceC6154u m15595R0() {
        return this.f17038b;
    }

    /* renamed from: S0 */
    public final void m15596S0(@NotNull sw2 sw2Var) {
        Intrinsics.checkNotNullParameter(sw2Var, "data");
        PhoneVerifyParams phoneVerifyParams = this.f17039c;
        if (phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE || phoneVerifyParams.getOpType() == LoginOperationType.OPERATION_FORGET_PW) {
            sg.bigo.live.login.b.D("7", (PinCodeType) null);
        }
        enf.y().a(3, phoneVerifyParams.getOpType().toCodeVerificationSrc(), 0L);
        if (sw2Var.m50639v() == 426) {
            AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
            String strM50642y = sw2Var.m50642y();
            C6142y c6142y = new C6142y(sw2Var);
            zVar.getClass();
            AccountDeletingDialog.z.z(this.f17040d, strM50642y, "2", c6142y);
        } else if (sw2Var.m50639v() == 465) {
            LoginCommonErrorDialogKt.z(w0(), oqh.a(2131890654, new Object[0]));
        } else if (sw2Var.m50639v() == 466) {
            LoginCommonErrorDialogKt.z(w0(), oqh.a(2131890653, new Object[0]));
        } else {
            pkp.w(p6m.z(sw2Var.m50639v(), rrp.w()), 1);
        }
        if (sw2Var.m50639v() == 524) {
            m15599V0();
        }
    }

    /* renamed from: T0 */
    public final void m15597T0(int i, @Nullable String str, @NotNull String str2, @Nullable PhoneCallLogData phoneCallLogData) {
        Context context = this.f17041f;
        Intrinsics.checkNotNullParameter(str2, "pin");
        sg.bigo.live.login.b.D("7", (PinCodeType) null);
        if (i == 25 && str != null) {
            try {
                sf3 sf3Var = new sf3();
                sf3Var.m50262f(str);
                if (sf3Var.m50268z()) {
                    slf slfVar = new slf();
                    slfVar.m50372d(context);
                    slfVar.m50371c();
                    slfVar.m50374f(sf3Var.m50258b());
                    slfVar.m50373e(yk3.u());
                    slfVar.m50377i(String.valueOf(sf3Var.m50261e()));
                    slfVar.m50376h(sf3Var.m50265w());
                    slfVar.m50375g(new C6141x());
                    slfVar.m50383z().show(context);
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
            C6140w c6140w = new C6140w(str2, phoneCallLogData);
            zVar.getClass();
            AccountDeletingDialog.z.z(this.f17040d, str, "2", c6140w);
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
            m15599V0();
        }
    }

    /* renamed from: U0 */
    public final void m15598U0() {
        int i = PhoneCallControlUtils.f17091v;
        if (!PhoneCallControlUtils.m15669y(rrp.w(), false)) {
            enf.y().w(462);
            m15593P0();
            return;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f17041f;
        if (compatBaseActivity.ef()) {
            C6159x.z zVar = C6159x.f17103b;
            PhoneVerifyParams phoneVerifyParams = this.f17039c;
            String phoneWithCountry = phoneVerifyParams.getPhoneWithCountry();
            zVar.getClass();
            long jM15689z = C6159x.z.m15689z(phoneWithCountry);
            InterfaceC6154u interfaceC6154u = this.f17038b;
            if (1 > jM15689z || jM15689z >= 60) {
                this.f17044i = System.currentTimeMillis();
                compatBaseActivity.mf(2131893378);
                interfaceC6154u.e9(new AbstractC6161z.x(this.f17044i));
                return;
            }
            this.f17042g.m15686f();
            hrp.u("FlashCallVerifyComponent", "startFlashCall in InValidTime saveFlashCallPrefix:" + InterfaceC6154u.z.m15663z());
            String strM15663z = InterfaceC6154u.z.m15663z();
            if (strM15663z == null || strM15663z.length() <= 0 || InterfaceC6154u.z.m15662y() <= 0) {
                return;
            }
            interfaceC6154u.e9(new AbstractC6161z.v(C6159x.z.m15689z(phoneVerifyParams.getPhoneWithCountry())));
        }
    }

    /* renamed from: V0 */
    public final void m15599V0() {
        C6159x c6159x = this.f17042g;
        c6159x.w();
        c6159x.m15683c();
        c6159x.m15684d();
    }

    protected final void onCreate() {
        super.onCreate();
        InterfaceC6154u interfaceC6154u = this.f17038b;
        interfaceC6154u.mo15642wh().w(this, new Function1<Unit, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                FlashCallVerifyComponent.m15583F0(FlashCallVerifyComponent.this);
            }
        });
        interfaceC6154u.mo15630n0().w(this, new Function1<Unit, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.2
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                FlashCallVerifyComponent.this.m15589L0().m15686f();
                FlashCallVerifyComponent.this.m15591N0().S0();
                pkp.w(oqh.a(2131892661, new Object[0]), 0);
            }
        });
        interfaceC6154u.mo15621R().w(this, new C61333());
        interfaceC6154u.mo15622T5().w(this, new Function1<bxl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.4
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
                    FlashCallVerifyComponent.m15586I0(FlashCallVerifyComponent.this, bxlVar.m38983x(), bxlVar.m38984y(), bxlVar.m38982w(), bxlVar.m38985z());
                } else {
                    FlashCallVerifyComponent.m15587J0(FlashCallVerifyComponent.this, bxlVar.m38983x(), bxlVar.m38984y(), bxlVar.m38982w(), bxlVar.m38985z());
                }
            }
        });
        interfaceC6154u.mo15624bb().w(this, new Function1<axl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.5
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((axl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull axl axlVar) {
                Intrinsics.checkNotNullParameter(axlVar, "it");
                if (axlVar.m38203z() == 409) {
                    return;
                }
                if (axlVar.m38203z() == 420) {
                    pkp.w(p6m.z(axlVar.m38203z(), rrp.w()), 1);
                } else if (axlVar.m38203z() == 521) {
                    FlashCallVerifyComponent.this.m15591N0().Ui(0, p6m.z(axlVar.m38203z(), rrp.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                } else {
                    pkp.w(p6m.z(axlVar.m38203z(), rrp.w()), 1);
                }
                if (axlVar.m38203z() == 524) {
                    FlashCallVerifyComponent.this.m15599V0();
                }
            }
        });
        interfaceC6154u.mo15637sc().w(y0(), new Function1<fxl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((fxl) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull fxl fxlVar) {
                Intrinsics.checkNotNullParameter(fxlVar, "it");
                FlashCallVerifyComponent.m15585H0(FlashCallVerifyComponent.this, fxlVar.m41491y(), fxlVar.m41492z());
            }
        });
        interfaceC6154u.mo15626j7().w(y0(), new Function1<exl, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.7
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
                if (exlVar.m40865y() == 524) {
                    pkp.w(p6m.z(exlVar.m40865y(), rrp.w()), 1);
                    CompatBaseActivity<?> compatBaseActivityM15591N0 = FlashCallVerifyComponent.this.m15591N0();
                    int i = PinCodeVerifyActivityV2.Q0;
                    compatBaseActivityM15591N0.finish();
                    sg.bigo.live.login.b.K();
                } else if (exlVar.m40865y() == 420) {
                    SignupPwActivity.sj(FlashCallVerifyComponent.this.m15591N0());
                } else if (exlVar.m40865y() == 531) {
                    try {
                        sf3 sf3Var = new sf3();
                        String strM40866z = exlVar.m40866z();
                        if (strM40866z == null) {
                            strM40866z = "";
                        }
                        sf3Var.m50262f(strM40866z);
                        if (sf3Var.m50264v() != null) {
                            h0.i0(sf3Var, FlashCallVerifyComponent.this.m15591N0());
                        } else {
                            pkp.w(p6m.z(exlVar.m40865y(), FlashCallVerifyComponent.this.m15591N0()), 1);
                        }
                    } catch (Exception unused) {
                        hrp.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                        pkp.w(p6m.z(exlVar.m40865y(), FlashCallVerifyComponent.this.m15591N0()), 1);
                    }
                } else if (exlVar.m40865y() == 465) {
                    LoginCommonErrorDialogKt.z(FlashCallVerifyComponent.this.w0(), oqh.a(2131890654, new Object[0]));
                } else if (exlVar.m40865y() == 466) {
                    LoginCommonErrorDialogKt.z(FlashCallVerifyComponent.this.w0(), oqh.a(2131890653, new Object[0]));
                } else {
                    pkp.w(p6m.z(exlVar.m40865y(), FlashCallVerifyComponent.this.m15591N0()), 1);
                }
                FlashCallVerifyComponent.this.m15599V0();
                if (exlVar.m40865y() == 13 && Utils.L(rrp.w())) {
                    Bundle bundle = new Bundle();
                    bundle.putString("EXTRA", "PinCodeVerifyActivityV2:registerPhoneAndLoginWithPinCode");
                    sg.bigo.core.eventbus.z.y().w(bundle, "video.like.action.REPORT_NETWORK_STATISTIC");
                }
            }
        });
        interfaceC6154u.mo15618Bj().w(y0(), new Function1<uw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.8

            /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$8$z */
            public static final class z implements wf3.a {

                /* renamed from: y */
                final /* synthetic */ uw2 f17048y;

                /* renamed from: z */
                final /* synthetic */ FlashCallVerifyComponent f17049z;

                z(FlashCallVerifyComponent flashCallVerifyComponent, uw2 uw2Var) {
                    this.f17049z = flashCallVerifyComponent;
                    this.f17048y = uw2Var;
                }

                public final void onCompleted() {
                }

                public final void onError(@NotNull Throwable th) {
                    Intrinsics.checkNotNullParameter(th, "e");
                    uw2 uw2Var = this.f17048y;
                    this.f17049z.m15597T0(uw2Var.m51897v(), uw2Var.m51900y(), uw2Var.m51898w(), uw2Var.m51901z());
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
                AccountSwitcher.c(uw2Var.m51897v(), -2, FlashCallVerifyComponent.this.m15591N0(), uw2Var.m51899x()).f(new z(FlashCallVerifyComponent.this, uw2Var));
            }
        });
        interfaceC6154u.mo15625j4().w(y0(), new Function1<Unit, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.9
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Unit) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull Unit unit) {
                Intrinsics.checkNotNullParameter(unit, "it");
                FlashCallVerifyComponent.this.m15591N0().S0();
                PhoneVerifyChannelChooseActivity.z zVar = PhoneVerifyChannelChooseActivity.l0;
                CompatBaseActivity<?> compatBaseActivityM15591N0 = FlashCallVerifyComponent.this.m15591N0();
                PhoneVerifyParams phoneVerifyParamsM15592O0 = FlashCallVerifyComponent.this.m15592O0();
                StatValuePhonePageSource statValuePhonePageSource = StatValuePhonePageSource.FLASHCALL;
                zVar.getClass();
                PhoneVerifyChannelChooseActivity.z.z(compatBaseActivityM15591N0, phoneVerifyParamsM15592O0, statValuePhonePageSource);
            }
        });
        interfaceC6154u.mo15640vd().w(y0(), new Function1<b39, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.10
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((b39) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull b39 b39Var) {
                Intrinsics.checkNotNullParameter(b39Var, "it");
                FlashCallVerifyComponent.this.m15591N0().S0();
                FlashCallVerifyComponent.this.m15591N0().Ui(0, p6m.z(b39Var.m38357y(), FlashCallVerifyComponent.this.m15591N0()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                if (b39Var.m38358z()) {
                    FlashCallVerifyComponent.this.m15591N0().finish();
                }
            }
        });
        interfaceC6154u.mo15636s9().w(y0(), new Function1<tw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.11

            /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$11$z */
            public /* synthetic */ class z {

                /* renamed from: z */
                public static final /* synthetic */ int[] f17045z;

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
                    f17045z = iArr;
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
                if (FlashCallVerifyComponent.this.m15592O0().getOpType() != LoginOperationType.OPERATION_VERIFY_LOGIN_PIN_CODE && FlashCallVerifyComponent.this.m15592O0().getOpType() != LoginOperationType.OPERATION_FORGET_PW) {
                    hrp.x("FlashCallVerifyComponent", "doCheckPinCodeAndSetPwd error unknown OpType:" + FlashCallVerifyComponent.this.m15592O0().getOpType());
                    FlashCallVerifyComponent.this.m15591N0().finish();
                    return;
                }
                sg.bigo.live.login.b.E("7", (PinCodeType) null);
                int i = z.f17045z[FlashCallVerifyComponent.this.m15592O0().getOpType().ordinal()];
                int i2 = i != 1 ? i != 2 ? 1 : 14 : 7;
                SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
                CompatBaseActivity<?> compatBaseActivityM15591N0 = FlashCallVerifyComponent.this.m15591N0();
                String phoneWithCountry = FlashCallVerifyComponent.this.m15592O0().getPhoneWithCountry();
                byte reportType = FlashCallVerifyComponent.this.m15592O0().getReportType();
                String strM51285y = tw2Var.m51285y();
                PhoneCallLogData phoneCallLogDataM51286z = tw2Var.m51286z();
                zVar.getClass();
                SimplifyPwSettingActivity.z.z(compatBaseActivityM15591N0, phoneWithCountry, reportType, i2, strM51285y, phoneCallLogDataM51286z);
                FlashCallVerifyComponent.this.m15591N0().finish();
            }
        });
        interfaceC6154u.mo15620La().w(y0(), new Function1<sw2, Unit>() { // from class: sg.bigo.flashcall.FlashCallVerifyComponent.onCreate.12

            /* renamed from: sg.bigo.flashcall.FlashCallVerifyComponent$onCreate$12$z */
            public static final class z implements wf3.a {

                /* renamed from: y */
                final /* synthetic */ sw2 f17046y;

                /* renamed from: z */
                final /* synthetic */ FlashCallVerifyComponent f17047z;

                z(FlashCallVerifyComponent flashCallVerifyComponent, sw2 sw2Var) {
                    this.f17047z = flashCallVerifyComponent;
                    this.f17046y = sw2Var;
                }

                public final void onCompleted() {
                }

                public final void onError(@NotNull Throwable th) {
                    Intrinsics.checkNotNullParameter(th, "e");
                    tjf.x("FlashCallVerifyComponent", "checkPinCode onOpFailed onError");
                    this.f17047z.m15596S0(this.f17046y);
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
                AccountSwitcher.c(sw2Var.m50639v(), -2, FlashCallVerifyComponent.this.m15591N0(), sw2Var.m50641x()).f(new z(FlashCallVerifyComponent.this, sw2Var));
            }
        });
    }
}

~~~

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doCheckPinCodeAndSetPwd$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.gn4;

@gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {671}, m = "doCheckPinCodeAndSetPwd")
@Metadata
/* loaded from: /tmp/dex1/classes28.dex */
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
        return this.this$0.m15615jk(null, (short) 0, null, this);
    }
}

~~~

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl$doRegCheckPinCode$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.flashcall;

import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import video.like.gn4;

@gn4(c = "sg.bigo.flashcall.FlashCallVerifyViewModelImpl", f = "FlashCallVerifyViewModel.kt", l = {475}, m = "doRegCheckPinCode")
@Metadata
/* loaded from: /tmp/dex1/classes28.dex */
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
        return this.this$0.m15627kk(null, null, this);
    }
}

~~~

## sg/bigo/flashcall/FlashCallVerifyViewModelImpl.java

Matched patterns: (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

~~~java
package sg.bigo.flashcall;

import android.content.Context;
import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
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
import sg.bigo.flashcall.AbstractC6161z;
import sg.bigo.flashcall.InterfaceC6154u;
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
/* loaded from: /tmp/dex1/classes28.dex */
final class FlashCallVerifyViewModelImpl extends xmn<InterfaceC6154u> implements InterfaceC6154u {

    /* renamed from: b */
    @NotNull
    private final sg.bigo.arch.mvvm.w<b39> f17056b;

    /* renamed from: c */
    @NotNull
    private final sg.bigo.arch.mvvm.w<bxl> f17057c;

    /* renamed from: d */
    @NotNull
    private final sg.bigo.arch.mvvm.w<axl> f17058d;

    /* renamed from: f */
    @NotNull
    private final sg.bigo.arch.mvvm.w<fxl> f17059f;

    /* renamed from: g */
    @NotNull
    private final sg.bigo.arch.mvvm.w<exl> f17060g;

    /* renamed from: h */
    @NotNull
    private final sg.bigo.arch.mvvm.w<uw2> f17061h;

    /* renamed from: i */
    @NotNull
    private final sg.bigo.arch.mvvm.w<tw2> f17062i;

    /* renamed from: j */
    @NotNull
    private final sg.bigo.arch.mvvm.w<sw2> f17063j;

    /* renamed from: k */
    @Nullable
    private h0 f17064k;

    /* renamed from: l */
    private long f17065l;

    /* renamed from: m */
    private int f17066m;

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Unit> f17067u;

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<s29> f17068v;

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Unit> f17069w;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Unit> f17070x;

    /* renamed from: y */
    @NotNull
    private final PhoneVerifyParams f17071y;

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyViewModelImpl$y */
    public /* synthetic */ class C6145y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f17072z;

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
            f17072z = iArr;
        }
    }

    /* renamed from: sg.bigo.flashcall.FlashCallVerifyViewModelImpl$z */
    public static final class C6146z {
        public C6146z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C6146z(null);
    }

    public FlashCallVerifyViewModelImpl(@NotNull PhoneVerifyParams phoneVerifyParams) {
        Intrinsics.checkNotNullParameter(phoneVerifyParams, "params");
        this.f17071y = phoneVerifyParams;
        this.f17070x = new sg.bigo.arch.mvvm.w<>();
        this.f17069w = new sg.bigo.arch.mvvm.w<>();
        this.f17068v = new sg.bigo.arch.mvvm.w<>();
        this.f17067u = new sg.bigo.arch.mvvm.w<>();
        this.f17056b = new sg.bigo.arch.mvvm.w<>();
        this.f17057c = new sg.bigo.arch.mvvm.w<>();
        this.f17058d = new sg.bigo.arch.mvvm.w<>();
        this.f17059f = new sg.bigo.arch.mvvm.w<>();
        this.f17060g = new sg.bigo.arch.mvvm.w<>();
        this.f17061h = new sg.bigo.arch.mvvm.w<>();
        this.f17062i = new sg.bigo.arch.mvvm.w<>();
        this.f17063j = new sg.bigo.arch.mvvm.w<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Ak */
    public final boolean m15604Ak() {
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
        PhoneVerifyParams phoneVerifyParams = this.f17071y;
        return StringsKt.o(strU, phoneVerifyParams.getPurePhone(), false) || StringsKt.o(phoneVerifyParams.getPurePhone(), strU, false) || StringsKt.o(strU2, phoneVerifyParams.getPurePhone(), false) || StringsKt.o(phoneVerifyParams.getPurePhone(), strU2, false) || StringsKt.o(str, phoneVerifyParams.getPurePhone(), false) || StringsKt.o(phoneVerifyParams.getPurePhone(), str, false);
    }

    /* renamed from: ak */
    public static final void m15606ak(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl) {
        int iA;
        hrp.u("FlashCallVerifyViewModelImpl", "checkVideoCommunityEntrance");
        try {
            iA = yk3.A();
        } catch (YYServiceUnboundException unused) {
            iA = 0;
        }
        d6n.x(rrp.w(), iA, new C6148b(flashCallVerifyViewModelImpl));
    }

    /* renamed from: dk */
    public static final Object m15609dk(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, PhoneCallControlUtils.C6155z c6155z, PhoneCallLogData phoneCallLogData, boolean z, SuspendLambda suspendLambda) {
        String number;
        String number2;
        flashCallVerifyViewModelImpl.getClass();
        enf enfVarY = enf.y();
        enfVarY.o("is_time_out", String.valueOf(z));
        enfVarY.o("is_end_call", String.valueOf(c6155z.m15672x()));
        enfVarY.o("flashcall_prefix", InterfaceC6154u.z.m15663z());
        String strM15673y = "";
        if (phoneCallLogData == null || (number = phoneCallLogData.getNumber()) == null) {
            number = "";
        }
        enfVarY.o("call_log_number", number);
        PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f17071y;
        enfVarY.o("mobile_num", String.valueOf(phoneVerifyParams.getServerPhoneNum()));
        enfVarY.o("code_verification_src", String.valueOf(phoneVerifyParams.getOpType().toCodeVerificationSrc()));
        enfVarY.w(447);
        hrp.u("FlashCallVerifyViewModelImpl", "handleGotCalledNextStep endCallData:" + c6155z + ", callLog:" + phoneCallLogData);
        if (c6155z.m15672x() || phoneCallLogData != null) {
            InterfaceC6154u.z.m15661x("");
            InterfaceC6154u.z.m15660w(0L);
            if (c6155z.m15672x()) {
                strM15673y = c6155z.m15673y();
            } else if (phoneCallLogData != null && (number2 = phoneCallLogData.getNumber()) != null) {
                strM15673y = number2;
            }
            int i = C6145y.f17072z[phoneVerifyParams.getOpType().ordinal()];
            if (i != 2) {
                if (i == 3) {
                    Object objM15614ik = flashCallVerifyViewModelImpl.m15614ik(strM15673y, (short) 0, phoneCallLogData, suspendLambda);
                    return objM15614ik == CoroutineSingletons.COROUTINE_SUSPENDED ? objM15614ik : Unit.z;
                }
                if (i != 4) {
                    if (i == 5) {
                        Object objM15627kk = flashCallVerifyViewModelImpl.m15627kk(strM15673y, phoneCallLogData, suspendLambda);
                        return objM15627kk == CoroutineSingletons.COROUTINE_SUSPENDED ? objM15627kk : Unit.z;
                    }
                    hrp.x("FlashCallVerifyViewModelImpl", "endCallAction unknown opType:" + phoneVerifyParams.getOpType());
                }
            }
            Object objM15615jk = flashCallVerifyViewModelImpl.m15615jk(strM15673y, (short) 0, phoneCallLogData, suspendLambda);
            return objM15615jk == CoroutineSingletons.COROUTINE_SUSPENDED ? objM15615jk : Unit.z;
        }
        hrp.x("FlashCallVerifyViewModelImpl", "endCallAction error isEndCall:" + c6155z.m15672x() + " callLog:" + phoneCallLogData);
        enf enfVarY2 = enf.y();
        enfVarY2.o("is_end_call", String.valueOf(c6155z.m15672x() ? 1 : 0));
        enfVarY2.w(445);
        return Unit.z;
    }

    /* renamed from: gk */
    public static final void m15612gk(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, long j) {
        flashCallVerifyViewModelImpl.getClass();
        enf enfVarY = enf.y();
        enfVarY.o("is_sim_number_equal_call", String.valueOf(flashCallVerifyViewModelImpl.m15604Ak()));
        enfVarY.o("duration", String.valueOf(System.currentTimeMillis() - j));
        PhoneStateReceiver.C6156z c6156z = PhoneStateReceiver.f17099y;
        Context contextW = rrp.w();
        c6156z.getClass();
        Integer numM15676z = PhoneStateReceiver.C6156z.m15676z(contextW);
        enfVarY.o("call_state", numM15676z != null ? numM15676z.toString() : null);
        enfVarY.w(449);
    }

    /* renamed from: hk */
    public static final void m15613hk(FlashCallVerifyViewModelImpl flashCallVerifyViewModelImpl, String str) {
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
    public final Object m15614ik(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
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
        long serverPhoneNum = flashCallVerifyViewModelImpl.f17071y.getServerPhoneNum();
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        s23.w(serverPhoneNum, bytes, s2, PinCodeType.FLASH_CALL.getValue(), phoneCallLogData != null ? phoneCallLogData.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData != null ? (int) phoneCallLogData.getDuration() : 0, true, new C6147a(flashCallVerifyViewModelImpl, str, phoneCallLogData));
        return Unit.z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: jk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15615jk(String str, short s2, PhoneCallLogData phoneCallLogData, ContinuationImpl continuationImpl) {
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
        byte bZ = i9k.z(flashCallVerifyViewModelImpl.f17071y.getReportType());
        boolean z = bZ == 3;
        long serverPhoneNum = flashCallVerifyViewModelImpl.f17071y.getServerPhoneNum();
        byte[] bytes = str2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        short s5 = s3;
        s23.v(serverPhoneNum, bytes, bZ, s5, PinCodeType.FLASH_CALL.getValue(), phoneCallLogData2 != null ? phoneCallLogData2.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData2 != null ? (int) phoneCallLogData2.getDuration() : 0, true, z, new C6149c(flashCallVerifyViewModelImpl, str2, phoneCallLogData2, s5));
        return Unit.z;
    }

    @Nullable
    /* renamed from: tk */
    public static PhoneCallLogData m15616tk(long j, @NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "callPhone");
        for (PhoneCallLogData phoneCallLogData : CollectionsKt.u0(PhoneCallControlUtils.m15667w(j), new C6152f())) {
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
    public final void m15617zk(long j, String str) {
        hrp.u("FlashCallVerifyViewModelImpl", "handleListenCallState flashcallPrefix:" + str + ", deniedPhonePermissions:" + PhoneCallControlUtils.m15668x());
        JobSupport jobSupport = this.f17064k;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        this.f17064k = kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$handleListenCallState$1(str, j, this, null), 3);
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: Bj */
    public final sg.bigo.arch.mvvm.w mo15618Bj() {
        return this.f17061h;
    }

    /* renamed from: Bk */
    public final void m15619Bk(int i) {
        this.f17066m = i;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: La */
    public final sg.bigo.arch.mvvm.w mo15620La() {
        return this.f17063j;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: R */
    public final sg.bigo.arch.mvvm.w mo15621R() {
        return this.f17068v;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: T5 */
    public final sg.bigo.arch.mvvm.w mo15622T5() {
        return this.f17057c;
    }

    /* renamed from: Xj */
    public final void m15623Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        boolean z = lhVar instanceof AbstractC6161z.x;
        byte reportType = 3;
        PhoneVerifyParams phoneVerifyParams = this.f17071y;
        if (z) {
            this.f17065l = ((AbstractC6161z.x) lhVar).m15697y();
            try {
                long jCurrentTimeMillis = System.currentTimeMillis();
                int i = C6145y.f17072z[phoneVerifyParams.getOpType().ordinal()];
                if (i != 1 && i != 2) {
                    reportType = (i == 3 || i == 4) ? (byte) 2 : i != 5 ? (byte) 0 : (byte) 1;
                }
                if (phoneVerifyParams.getReportType() != -1) {
                    reportType = phoneVerifyParams.getReportType();
                }
                byte b = reportType;
                hrp.u("FlashCallVerifyViewModelImpl", "getFlashCallNumber LbsLet.getPinCode");
                ktd.v(b, PinCodeType.FLASH_CALL.getValue(), phoneVerifyParams.getServerPhoneNum(), new C6151e(this, jCurrentTimeMillis), false, false);
                return;
            } catch (YYServiceUnboundException unused) {
                return;
            }
        }
        if (lhVar instanceof AbstractC6161z.a) {
            AbstractC6161z.a aVar = (AbstractC6161z.a) lhVar;
            UserRegisterInfo userRegisterInfoM15690w = aVar.m15690w();
            HashMap<String, String> mapM15691x = aVar.m15691x();
            PhoneCallLogData phoneCallLogDataM15692y = aVar.m15692y();
            hrp.u("FlashCallVerifyViewModelImpl", "performRegWithPinReq");
            long j = userRegisterInfoM15690w.phoneNo;
            String str = userRegisterInfoM15690w.pinCode;
            Intrinsics.checkNotNullExpressionValue(str, "pinCode");
            byte[] bytes = str.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            s23.e(j, bytes, userRegisterInfoM15690w.forceRegister == 1, mapM15691x, userRegisterInfoM15690w.inviteCode, PinCodeType.FLASH_CALL.getValue(), phoneCallLogDataM15692y != null ? phoneCallLogDataM15692y.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogDataM15692y != null ? (int) phoneCallLogDataM15692y.getDuration() : 0, new C6153g(userRegisterInfoM15690w, this, phoneCallLogDataM15692y));
            return;
        }
        if (lhVar instanceof AbstractC6161z.u) {
            kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$onAction$1(this, lhVar, null), 3);
            return;
        }
        if (lhVar instanceof AbstractC6161z.z) {
            hrp.u("FlashCallVerifyViewModelImpl", "onAction: CheckCallLog");
            PhoneCallControlUtils.C6155z c6155z = new PhoneCallControlUtils.C6155z(false, "", -1);
            String strM15663z = InterfaceC6154u.z.m15663z();
            kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$onAction$2(this, c6155z, m15616tk(((AbstractC6161z.z) lhVar).m15702y(), strM15663z != null ? strM15663z : ""), lhVar, null), 3);
            return;
        }
        if (lhVar instanceof AbstractC6161z.b) {
            JobSupport jobSupport = this.f17064k;
            if (jobSupport != null) {
                jobSupport.a((CancellationException) null);
            }
            InterfaceC6154u.z.m15661x("");
            InterfaceC6154u.z.m15660w(0L);
            return;
        }
        if (!(lhVar instanceof AbstractC6161z.v)) {
            if (lhVar instanceof AbstractC6161z.w) {
                emit(this.f17067u, Unit.z);
                return;
            } else {
                if (lhVar instanceof AbstractC6161z.y) {
                    kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new FlashCallVerifyViewModelImpl$onAction$3(this, lhVar, null), 3);
                    return;
                }
                return;
            }
        }
        AbstractC6161z.v vVar = (AbstractC6161z.v) lhVar;
        hrp.u("FlashCallVerifyViewModelImpl", "onAction: ListenFlashCall validTime:" + vVar.m15696y());
        if (vVar.m15696y() > 1) {
            m15617zk(InterfaceC6154u.z.m15662y(), InterfaceC6154u.z.m15663z());
        } else {
            e9(new AbstractC6161z.z(InterfaceC6154u.z.m15662y(), false));
        }
        enf enfVarY = enf.y();
        enfVarY.o("is_listen", String.valueOf(vVar.m15696y() > 1));
        enfVarY.o("flashcall_prefix", String.valueOf(InterfaceC6154u.z.m15662y()));
        enfVarY.o("mobile_num", String.valueOf(phoneVerifyParams.getServerPhoneNum()));
        enfVarY.w(448);
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: bb */
    public final sg.bigo.arch.mvvm.w mo15624bb() {
        return this.f17058d;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: j4 */
    public final sg.bigo.arch.mvvm.w mo15625j4() {
        return this.f17067u;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: j7 */
    public final sg.bigo.arch.mvvm.w mo15626j7() {
        return this.f17060g;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    @Nullable
    /* renamed from: kk */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m15627kk(@NotNull String str, @Nullable PhoneCallLogData phoneCallLogData, @NotNull ContinuationImpl continuationImpl) {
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
            PhoneVerifyParams phoneVerifyParams = flashCallVerifyViewModelImpl.f17071y;
            ktd.y(MakeCommonException.ERROR_CODE_OTHER, phoneVerifyParams.getServerPhoneNum(), 0, phoneVerifyParams.getReportType() == -1 ? (byte) 1 : phoneVerifyParams.getReportType(), PinCodeType.FLASH_CALL.getValue(), str2, phoneCallLogData2 != null ? phoneCallLogData2.getCallLogType() : PhoneCallLogData.CallLogType.UNKNOWN.getValue(), phoneCallLogData2 != null ? (int) phoneCallLogData2.getDuration() : 0, new C6150d(flashCallVerifyViewModelImpl, str2, phoneCallLogData2));
        } catch (YYServiceUnboundException unused) {
        }
        return Unit.z;
    }

    @NotNull
    /* renamed from: lk */
    public final sg.bigo.arch.mvvm.w<sw2> m15628lk() {
        return this.f17063j;
    }

    @NotNull
    /* renamed from: mk */
    public final sg.bigo.arch.mvvm.w<tw2> m15629mk() {
        return this.f17062i;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: n0 */
    public final sg.bigo.arch.mvvm.w mo15630n0() {
        return this.f17069w;
    }

    @NotNull
    /* renamed from: nk */
    public final sg.bigo.arch.mvvm.w<uw2> m15631nk() {
        return this.f17061h;
    }

    @NotNull
    /* renamed from: ok */
    public final sg.bigo.arch.mvvm.w<Unit> m15632ok() {
        return this.f17070x;
    }

    public final void onCleared() {
        super.onCleared();
        JobSupport jobSupport = this.f17064k;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
    }

    /* renamed from: pk */
    public final long m15633pk() {
        return this.f17065l;
    }

    @NotNull
    /* renamed from: qk */
    public final sg.bigo.arch.mvvm.w<s29> m15634qk() {
        return this.f17068v;
    }

    @NotNull
    /* renamed from: rk */
    public final sg.bigo.arch.mvvm.w<Unit> m15635rk() {
        return this.f17069w;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: s9 */
    public final sg.bigo.arch.mvvm.w mo15636s9() {
        return this.f17062i;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: sc */
    public final sg.bigo.arch.mvvm.w mo15637sc() {
        return this.f17059f;
    }

    /* renamed from: sk */
    public final int m15638sk() {
        return this.f17066m;
    }

    @NotNull
    /* renamed from: uk */
    public final sg.bigo.arch.mvvm.w<axl> m15639uk() {
        return this.f17058d;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: vd */
    public final sg.bigo.arch.mvvm.w mo15640vd() {
        return this.f17056b;
    }

    @NotNull
    /* renamed from: vk */
    public final sg.bigo.arch.mvvm.w<bxl> m15641vk() {
        return this.f17057c;
    }

    @Override // sg.bigo.flashcall.InterfaceC6154u
    /* renamed from: wh */
    public final sg.bigo.arch.mvvm.w mo15642wh() {
        return this.f17070x;
    }

    @NotNull
    /* renamed from: wk */
    public final sg.bigo.arch.mvvm.w<exl> m15643wk() {
        return this.f17060g;
    }

    @NotNull
    /* renamed from: xk */
    public final sg.bigo.arch.mvvm.w<fxl> m15644xk() {
        return this.f17059f;
    }

    @NotNull
    /* renamed from: yk */
    public final PhoneVerifyParams m15645yk() {
        return this.f17071y;
    }
}

~~~

## sg/bigo/live/model/component/gift/GiftSendManager$showTipsToBindPhone$1.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.live.model.component.gift;

import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.login.FillPhoneNumberActivityV3;
import com.yy.iheima.outlets.PinCodeType;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
import sg.bigo.live.model.live.basedlg.LiveRoomBaseCenterAlertDialog;
import video.like.ew3;
import video.like.gn4;
import video.like.noa;
import video.like.oye;
import video.like.pkp;
import video.like.t9b;

@gn4(c = "sg.bigo.live.model.component.gift.GiftSendManager$showTipsToBindPhone$1", f = "GiftSendManager.kt", l = {}, m = "invokeSuspend")
@Metadata
/* loaded from: /tmp/dex2/classes5.dex */
final class GiftSendManager$showTipsToBindPhone$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ GiftSendManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    GiftSendManager$showTipsToBindPhone$1(GiftSendManager giftSendManager, Continuation<? super GiftSendManager$showTipsToBindPhone$1> continuation) {
        super(2, continuation);
        this.this$0 = giftSendManager;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new GiftSendManager$showTipsToBindPhone$1(this.this$0, continuation);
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
        oye oyeVar = new oye();
        oyeVar.m47651v(2131890056);
        oyeVar.m47648c(2131890058);
        final GiftSendManager giftSendManager = this.this$0;
        oyeVar.m47647b(new Function1<LiveRoomBaseCenterAlertDialog, Unit>() { // from class: sg.bigo.live.model.component.gift.GiftSendManager$showTipsToBindPhone$1.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                invoke((LiveRoomBaseCenterAlertDialog) obj2);
                return Unit.z;
            }

            public final void invoke(@NotNull LiveRoomBaseCenterAlertDialog liveRoomBaseCenterAlertDialog) {
                Intrinsics.checkNotNullParameter(liveRoomBaseCenterAlertDialog, "it");
                C7223d.f20929z.getClass();
                LikeBaseReporter likeBaseReporter = LikeBaseReporter.getInstance(3, C7223d.class);
                Intrinsics.checkNotNullExpressionValue(likeBaseReporter, "getInstance(...)");
                C7223d.m20446z((C7223d) likeBaseReporter).report();
                if (t9b.c().isMyRoom()) {
                    pkp.z(2131890260, 0);
                    return;
                }
                FillPhoneNumberActivityV3.z zVar = FillPhoneNumberActivityV3.q0;
                CompatBaseActivity<?> compatBaseActivityM46867z = noa.m46867z(giftSendManager.f20733c);
                zVar.getClass();
                Intrinsics.checkNotNullParameter(compatBaseActivityM46867z, "context");
                Intrinsics.checkNotNullParameter(compatBaseActivityM46867z, "context");
                FillPhoneNumberActivityV3.z.y(compatBaseActivityM46867z, 4, 0, true, (PinCodeType) null);
            }
        });
        oyeVar.m47655z().show(noa.m46867z(this.this$0.f20733c));
        C7223d.f20929z.getClass();
        LikeBaseReporter likeBaseReporter = LikeBaseReporter.getInstance(2, C7223d.class);
        Intrinsics.checkNotNullExpressionValue(likeBaseReporter, "getInstance(...)");
        C7223d.m20446z((C7223d) likeBaseReporter).report();
        return Unit.z;
    }
}

~~~

## sg/bigo/live/model/live/end/LiveEndViewFragment.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.live.model.live.end;

import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.facebook.drawee.view.bigo.BigoImageView;
import com.opensource.svgaplayer.SVGAImageView;
import com.p012ss.android.ugc.aweme.utils.FileMetaInfoQueryManager;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.CompatBaseFragment;
import com.yy.iheima.image.avatar.AvatarData;
import com.yy.iheima.image.avatar.YYAvatar;
import com.yy.iheima.login.PinCodeVerifyActivity;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.crashreporter.w;
import sg.bigo.kt.common.DisplayUtilsKt;
import sg.bigo.live.aidl.RoomStruct;
import sg.bigo.live.explore.live.MonitorPressedLinearLayout;
import sg.bigo.live.image.YYNormalImageView;
import sg.bigo.live.list.widgets.LiveLabelTypeExtKt;
import sg.bigo.live.model.component.card.C7075u;
import sg.bigo.live.model.live.LiveVideoAudienceActivity;
import sg.bigo.live.model.live.LiveVideoViewerActivity;
import sg.bigo.live.model.live.end.C8598a;
import sg.bigo.live.model.live.end.C8621v;
import sg.bigo.live.model.live.end.LiveEndComponent;
import sg.bigo.live.model.live.end.LiveEndViewFragment;
import sg.bigo.live.setting.profilesettings.ProfileEditLocationViewComponent;
import sg.bigo.live.svga.SVGAUtilsKt;
import sg.bigo.live.widget.LikeAutoResizeTextView;
import video.like.a3e;
import video.like.ahe;
import video.like.ama;
import video.like.bhe;
import video.like.c8m;
import video.like.f45;
import video.like.fva;
import video.like.fz3;
import video.like.iur;
import video.like.l2q;
import video.like.m28;
import video.like.mgn;
import video.like.oj1;
import video.like.omr;
import video.like.ovh;
import video.like.p5e;
import video.like.qdp;
import video.like.rge;
import video.like.st1;
import video.like.t9b;
import video.like.tcf;
import video.like.ut1;
import video.like.uye;
import video.like.v6d;
import video.like.vbs;
import video.like.wge;
import video.like.y0d;
import video.like.yb1;
import video.like.z02;
import video.like.zl5;

@Metadata
@SourceDebugExtension({"SMAP\nLiveEndViewFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 LiveEndViewFragment.kt\nsg/bigo/live/model/live/end/LiveEndViewFragment\n+ 2 DisplayUtils.kt\nsg/bigo/kt/common/DisplayUtilsKt\n*L\n1#1,604:1\n117#2:605\n117#2:606\n58#2:607\n58#2:608\n58#2:609\n58#2:610\n58#2:611\n58#2:612\n*S KotlinDebug\n*F\n+ 1 LiveEndViewFragment.kt\nsg/bigo/live/model/live/end/LiveEndViewFragment\n*L\n119#1:605\n120#1:606\n125#1:607\n178#1:608\n179#1:609\n180#1:610\n181#1:611\n461#1:612\n*E\n"})
/* loaded from: /tmp/dex2/classes5.dex */
public final class LiveEndViewFragment extends CompatBaseFragment<oj1> {

    @NotNull
    public static final String ARGS_AUTH_TYPE = "args_auth_type";

    @NotNull
    public static final String ARGS_COVER_URL = "args_cover_url";

    @NotNull
    public static final String ARGS_ENTRANCE = "args_entrance";

    @NotNull
    public static final String ARGS_ERROR_TIP = "args_error_tip";

    @NotNull
    public static final String ARGS_HEAD_URL = "args_head_url";

    @NotNull
    public static final String ARGS_NAME = "args_name";

    @NotNull
    public static final String ARGS_OWNER_ID = "args_owner_id";

    @NotNull
    public static final String ARGS_REL = "args_rel";

    @NotNull
    public static final String ARGS_ROOM_ID = "args_room_id";

    @NotNull
    public static final String ARGS_SWITCH_ENTER = "args_switch_enter";

    @NotNull
    public static final C8588z Companion = new C8588z(null);

    @NotNull
    public static final String KEY_NAME = "NAME";

    @NotNull
    public static final String LIST_TYPE = "list_type";

    @Nullable
    private v6d binding;
    private boolean isSmallScreen;
    private boolean needPushShow;
    private boolean setup;

    @NotNull
    private final Runnable showHalfScreenLiveTask;

    @NotNull
    private AtomicBoolean reported = new AtomicBoolean();

    @NotNull
    private AtomicBoolean checked = new AtomicBoolean();
    private int scale = ((Integer) mgn.z("v_app_status", "key_live_push_end_scale_type", 0, 0)).intValue();

    @NotNull
    private AtomicBoolean fetched = new AtomicBoolean(false);

    @NotNull
    private AtomicBoolean end = new AtomicBoolean(false);

    @NotNull
    private final bhe manager = new bhe();

    @NotNull
    private final iur.InterfaceC13531z mOnEventBusListener = new iur.InterfaceC13531z() { // from class: video.like.vge
        @Override // video.like.iur.InterfaceC13531z
        /* renamed from: z */
        public final void mo43733z() {
            LiveEndViewFragment.mOnEventBusListener$lambda$2(this.f58433z);
        }
    };
    private int countDown = (((int) ((Long) mgn.z("v_app_status", "key_live_push_end_time", 3000L, 1)).longValue()) / 1000) + 1;

    @NotNull
    private final Runnable updateTask = new a3e(this, 1);
    private byte relation = -1;

    /* renamed from: sg.bigo.live.model.live.end.LiveEndViewFragment$z */
    public static final class C8588z {
        public C8588z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public LiveEndViewFragment() {
        final int i = 0;
        this.showHalfScreenLiveTask = new Runnable() { // from class: video.like.uge
            @Override // java.lang.Runnable
            public final void run() {
                switch (i) {
                    case 0:
                        LiveEndViewFragment.showHalfScreenLiveTask$lambda$1((LiveEndViewFragment) this);
                        break;
                    default:
                        w.z((fz3.z) this);
                        break;
                }
            }
        };
    }

    private final boolean checkNextRoom(FragmentActivity fragmentActivity) {
        int i = this.needPushShow ? 2 : 1;
        if (fragmentActivity instanceof LiveVideoViewerActivity) {
            if (t9b.c().isValid() && this.fetched.compareAndSet(false, true)) {
                qdp.y(this.showHalfScreenLiveTask);
                i = 1;
            } else if (((LiveVideoViewerActivity) fragmentActivity).f23791u0.m55349e()) {
                onPullSucceed$bigovlog_gpUserRelease();
            } else {
                bhe bheVar = this.manager;
                AppCompatActivity appCompatActivity = (AppCompatActivity) fragmentActivity;
                Bundle arguments = getArguments();
                bheVar.m38657c(appCompatActivity, arguments != null ? arguments.getInt(LIST_TYPE, 1626363845) : 1626363845);
                this.manager.m38659v(appCompatActivity);
            }
            if (this.reported.compareAndSet(false, true)) {
                C8621v.f24546z.getClass();
                C8621v c8621vM24223z = C8621v.z.m24223z(1);
                if (getEntrance() == 88) {
                    c8621vM24223z.with("recommend_source", Integer.valueOf(uye.m52040c()));
                }
                if (getEntrance() == 91) {
                    C8598a.f24516z.getClass();
                    C8598a.z.m24185y(c8621vM24223z, null);
                }
                if (getEntrance() == 82 || getEntrance() == 81 || getEntrance() == 80) {
                    c8621vM24223z.with("moment_source", Integer.valueOf(tcf.k));
                    c8621vM24223z.with("moment_page_tab", Integer.valueOf(tcf.l));
                }
                c8621vM24223z.m24222z(getEntrance(), tcf.w);
                fva.z(i, c8621vM24223z.with("refer", Integer.valueOf(getEntrance())).with("switch_enter", Integer.valueOf(getSwitchEnter())), "type");
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void clickAvatarOrNicknameToProfile() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            y0d.d0(arguments.getInt(ARGS_OWNER_ID), getContext(), 14);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getEntrance() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt(ARGS_ENTRANCE);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getSwitchEnter() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt(ARGS_SWITCH_ENTER);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void gotoNextRoom(int i) {
        LiveEndComponent liveEndComponent;
        if (checkHostValid$bigovlog_gpUserRelease() && this.end.compareAndSet(false, true)) {
            qdp.x(this.updateTask);
            C8598a.f24516z.getClass();
            C8598a c8598aM24186z = C8598a.z.m24186z(i);
            c8598aM24186z.m24184z(getEntrance(), tcf.w);
            c8598aM24186z.with("refer", Integer.valueOf(getEntrance())).with("switch_enter", Integer.valueOf(getSwitchEnter())).with("type", 2);
            ama component = getComponent();
            if (component != null && (liveEndComponent = (LiveEndComponent) component.z(LiveEndComponent.class)) != null) {
                liveEndComponent.m24075E9();
                LiveEndComponent.m24058A9(liveEndComponent, 0L, 3);
            }
            if (getEntrance() == 91) {
                C8598a.z.m24185y(c8598aM24186z, Long.valueOf(t9b.c().roomId()));
            }
            if (getEntrance() == 88) {
                c8598aM24186z.with("recommend_source", Integer.valueOf(uye.m52040c()));
            }
            if (getEntrance() == 82 || getEntrance() == 81 || getEntrance() == 80) {
                c8598aM24186z.with("moment_source", Integer.valueOf(tcf.k));
                c8598aM24186z.with("moment_page_tab", Integer.valueOf(tcf.l));
            }
            c8598aM24186z.with("liveroom_id", Long.valueOf(t9b.c().roomId())).with("up_uid", Integer.valueOf(t9b.c().ownerUid())).report();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void mOnEventBusListener$lambda$2(LiveEndViewFragment liveEndViewFragment) {
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        if (liveEndViewFragment.context() instanceof LiveVideoAudienceActivity) {
            LiveVideoAudienceActivity liveVideoAudienceActivityContext = liveEndViewFragment.context();
            Intrinsics.checkNotNull(liveVideoAudienceActivityContext, "null cannot be cast to non-null type sg.bigo.live.model.live.LiveVideoAudienceActivity");
            liveVideoAudienceActivityContext.mo22988Sj(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void refreshOwnerProfile$lambda$9(LiveEndViewFragment liveEndViewFragment) {
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        if (liveEndViewFragment.setup && liveEndViewFragment.getLifecycle().y().isAtLeast(Lifecycle.State.CREATED)) {
            liveEndViewFragment.setupOwnerProfile();
            liveEndViewFragment.setupBackground();
        }
    }

    private final void setUpSmallScreenMode() {
        v6d v6dVar = this.binding;
        if (v6dVar != null) {
            ViewGroup.LayoutParams layoutParams = v6dVar.f.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = zl5.x(44);
            ViewGroup.LayoutParams layoutParams2 = v6dVar.b.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            float f = 8;
            ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = zl5.x(f);
            ViewGroup.LayoutParams layoutParams3 = v6dVar.u.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams3).topMargin = zl5.x(f);
            ViewGroup.LayoutParams layoutParams4 = v6dVar.w.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams4, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams4).topMargin = zl5.x(f);
        }
    }

    private final void setupBackground() {
        v6d v6dVar = this.binding;
        if (v6dVar != null) {
            Bundle arguments = getArguments();
            String string = arguments != null ? arguments.getString(ARGS_COVER_URL) : null;
            BigoImageView bigoImageView = v6dVar.x;
            if (bigoImageView == null) {
                return;
            }
            Intrinsics.checkNotNull(bigoImageView);
            if (TextUtils.isEmpty(string)) {
                bigoImageView.setActualImageResource(2131231683);
            } else {
                ut1.m51856y(bigoImageView, string, 2131231683);
            }
            bigoImageView.setColorFilter(Color.parseColor("#4D4D4D"), PorterDuff.Mode.MULTIPLY);
            SVGAImageView sVGAImageView = v6dVar.l;
            Intrinsics.checkNotNullExpressionValue(sVGAImageView, "svgaArrowUpLiveEndBasic");
            SVGAUtilsKt.z(sVGAImageView, "svga/live_end_arrow_pulse.svga");
            sVGAImageView.setOnClickListener(new rge(this, 0));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupBackground$lambda$14$lambda$13(LiveEndViewFragment liveEndViewFragment, View view) {
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        ama component = liveEndViewFragment.getComponent();
        LiveEndComponent liveEndComponent = component != null ? (LiveEndComponent) component.z(LiveEndComponent.class) : null;
        if (liveEndComponent != null) {
            liveEndComponent.m24081L9();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void setupCommonView() {
        int entrance;
        Object[] objArr = 0;
        this.setup = true;
        this.manager.m38656b(new wge(this));
        setupOwnerProfile();
        setupBackground();
        v6d v6dVar = this.binding;
        if (v6dVar != null) {
            final Object[] objArr2 = objArr == true ? 1 : 0;
            v6dVar.v.setOnClickListener(new View.OnClickListener() { // from class: video.like.tge
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProfileEditLocationViewComponent profileEditLocationViewComponent = this;
                    switch (objArr2) {
                        case 0:
                            LiveEndViewFragment.setupCommonView$lambda$5$lambda$4((LiveEndViewFragment) profileEditLocationViewComponent, view);
                            break;
                        case 1:
                            PinCodeVerifyActivity.z zVar = PinCodeVerifyActivity.y0;
                            PinCodeVerifyActivity pinCodeVerifyActivity = (PinCodeVerifyActivity) profileEditLocationViewComponent;
                            Intrinsics.checkNotNullParameter(pinCodeVerifyActivity, "this$0");
                            pinCodeVerifyActivity.getClass();
                            pinCodeVerifyActivity.Oi(0, 2131894477, 2131893504, 2131893237, new jhh(pinCodeVerifyActivity, 3));
                            break;
                        default:
                            ProfileEditLocationViewComponent.M0(profileEditLocationViewComponent);
                            break;
                    }
                }
            });
            FragmentActivity activity = getActivity();
            if (activity == null) {
                return;
            }
            Intrinsics.checkNotNull(activity);
            this.needPushShow = ((Boolean) mgn.z("v_app_status", "key_live_push_end_switch", Boolean.FALSE, 4)).booleanValue() && ((entrance = getEntrance()) == 46 || entrance == 9 || entrance == 5) && getSwitchEnter() == 0;
            if (activity.getLifecycle().y().isAtLeast(Lifecycle.State.RESUMED) && p5e.w() && this.checked.compareAndSet(false, true) && checkNextRoom(activity)) {
                return;
            }
            int i = DisplayUtilsKt.y;
            int iG = c8m.u().heightPixels;
            if (ovh.x(activity)) {
                ViewGroup.LayoutParams layoutParams = v6dVar.k.getLayoutParams();
                Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = zl5.g(activity.getWindow());
                iG -= zl5.g(activity.getWindow());
            }
            if (this.needPushShow) {
                boolean z = iG - (yb1.z() ? yb1.y() : 0) < zl5.x((float) 550);
                this.isSmallScreen = z;
                if (z) {
                    setUpSmallScreenMode();
                }
                LikeAutoResizeTextView likeAutoResizeTextView = v6dVar.f;
                Intrinsics.checkNotNullExpressionValue(likeAutoResizeTextView, "liveEndTitle");
                omr.x(likeAutoResizeTextView);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setupCommonView$lambda$5$lambda$4(LiveEndViewFragment liveEndViewFragment, View view) {
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        if (liveEndViewFragment.context() instanceof LiveVideoAudienceActivity) {
            LiveVideoAudienceActivity liveVideoAudienceActivityContext = liveEndViewFragment.context();
            Intrinsics.checkNotNull(liveVideoAudienceActivityContext, "null cannot be cast to non-null type sg.bigo.live.model.live.LiveVideoAudienceActivity");
            liveVideoAudienceActivityContext.m23088Fm();
        }
    }

    private final void setupOwnerProfile() {
        v6d v6dVar = this.binding;
        if (v6dVar != null) {
            Bundle arguments = getArguments();
            if (Intrinsics.areEqual(arguments != null ? arguments.get("ARGS_ERROR_TIP") : null, "OWNER_STREAM_BANNED")) {
                v6dVar.b.setVisibility(8);
                v6dVar.m.setVisibility(0);
                return;
            }
            TextView textView = v6dVar.q;
            Intrinsics.checkNotNullExpressionValue(textView, "tvLiveVideoOwnerName");
            Bundle arguments2 = getArguments();
            textView.setText(arguments2 != null ? arguments2.getString(ARGS_NAME) : null);
            f45.m40982z(textView, 600L, new Function1<View, Unit>() { // from class: sg.bigo.live.model.live.end.LiveEndViewFragment$setupOwnerProfile$1$1
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return Unit.z;
                }

                public final void invoke(@NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.clickAvatarOrNicknameToProfile();
                }
            });
            l2q.y(textView, 1);
            YYAvatar yYAvatar = v6dVar.y;
            Intrinsics.checkNotNullExpressionValue(yYAvatar, "avatarLiveVideoOwner");
            f45.m40982z(yYAvatar, 600L, new Function1<View, Unit>() { // from class: sg.bigo.live.model.live.end.LiveEndViewFragment$setupOwnerProfile$1$2
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return Unit.z;
                }

                public final void invoke(@NotNull View view) {
                    Intrinsics.checkNotNullParameter(view, "it");
                    this.this$0.clickAvatarOrNicknameToProfile();
                }
            });
            Bundle arguments3 = getArguments();
            String string = arguments3 != null ? arguments3.getString(ARGS_HEAD_URL) : null;
            Bundle arguments4 = getArguments();
            yYAvatar.setAvatar(new AvatarData(string, arguments4 != null ? arguments4.getString(ARGS_AUTH_TYPE) : null));
            updateRelationView$bigovlog_gpUserRelease$default(this, -2, false, 2, null);
            f45.m40982z(v6dVar.j, 600L, new Function1<View, Unit>() { // from class: sg.bigo.live.model.live.end.LiveEndViewFragment$setupOwnerProfile$1$3
                {
                    super(1);
                }

                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((View) obj);
                    return Unit.z;
                }

                public final void invoke(@NotNull View view) {
                    int i;
                    Intrinsics.checkNotNullParameter(view, "<anonymous parameter 0>");
                    Bundle arguments5 = this.this$0.getArguments();
                    if (arguments5 == null || (i = arguments5.getInt(LiveEndViewFragment.ARGS_OWNER_ID)) == 0) {
                        return;
                    }
                    C8621v.f24546z.getClass();
                    C8621v c8621vM24223z = C8621v.z.m24223z(3);
                    if (this.this$0.getEntrance() == 88) {
                        c8621vM24223z.with("recommend_source", Integer.valueOf(uye.m52040c()));
                    }
                    if (this.this$0.getEntrance() == 91) {
                        C8598a.z zVar = C8598a.f24516z;
                        Bundle arguments6 = this.this$0.getArguments();
                        Long lValueOf = arguments6 != null ? Long.valueOf(arguments6.getLong(LiveEndViewFragment.ARGS_ROOM_ID)) : null;
                        zVar.getClass();
                        C8598a.z.m24185y(c8621vM24223z, lValueOf);
                    }
                    if (this.this$0.getEntrance() == 82 || this.this$0.getEntrance() == 81 || this.this$0.getEntrance() == 80) {
                        c8621vM24223z.with("moment_source", Integer.valueOf(tcf.k));
                        c8621vM24223z.with("moment_page_tab", Integer.valueOf(tcf.l));
                    }
                    c8621vM24223z.m24222z(this.this$0.getEntrance(), tcf.w);
                    c8621vM24223z.with("switch_enter", Integer.valueOf(this.this$0.getSwitchEnter())).with("refer", Integer.valueOf(this.this$0.getEntrance())).report();
                    this.this$0.manager.m38661x(i, this.this$0.getContext());
                }
            });
            f45.m40982z(v6dVar.o, 600L, new LiveEndViewFragment$setupOwnerProfile$1$4(this));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showBiuOpDialog(z02 z02Var) {
        z02Var.dismiss();
        Bundle arguments = getArguments();
        Object obj = arguments != null ? arguments.get(ARGS_NAME) : null;
        Bundle arguments2 = getArguments();
        Object obj2 = arguments2 != null ? arguments2.get(ARGS_HEAD_URL) : null;
        if ((obj instanceof String) && (obj2 instanceof String)) {
            z02Var.c((String) obj, new AvatarData((String) obj2));
        }
        z02Var.show();
    }

    private final void showHalfScreenLive() {
        LiveEndComponent liveEndComponent;
        v6d v6dVar = this.binding;
        ConstraintLayout constraintLayout = v6dVar != null ? v6dVar.c : null;
        if (constraintLayout != null) {
            constraintLayout.setVisibility(8);
        }
        LiveVideoViewerActivity activity = getActivity();
        if (!(activity instanceof LiveVideoViewerActivity) || (liveEndComponent = (LiveEndComponent) activity.getComponent().z(LiveEndComponent.class)) == null) {
            return;
        }
        LiveEndComponent.LiveEndFragmentState liveEndFragmentStateM24072B9 = liveEndComponent.m24072B9();
        LiveEndComponent.LiveEndFragmentState liveEndFragmentState = LiveEndComponent.LiveEndFragmentState.START;
        if (liveEndFragmentStateM24072B9 != liveEndFragmentState) {
            liveEndComponent.m24084Q9(liveEndFragmentState);
        }
        liveEndComponent.m24092w9(getEntrance(), getSwitchEnter());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showHalfScreenLiveTask$lambda$1(LiveEndViewFragment liveEndViewFragment) {
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        liveEndViewFragment.showHalfScreenLive();
    }

    private final String showRelation(int i) {
        return i != -2 ? i != 0 ? i != 1 ? "Not following" : "Friends" : "Following" : "Unknown";
    }

    private final void updateCountDown() {
        qdp.x(this.updateTask);
        if (checkHostValid$bigovlog_gpUserRelease()) {
            this.countDown--;
            v6d v6dVar = this.binding;
            TextView textView = v6dVar != null ? v6dVar.w : null;
            if (textView != null) {
                textView.setText(c8m.d(2131890287) + "(" + this.countDown + "s)");
            }
            if (this.countDown <= 0) {
                gotoNextRoom(12);
            } else if (this.end.compareAndSet(false, false)) {
                qdp.v(this.updateTask, 1000L);
            }
        }
    }

    private final void updateFreezeStatus() {
        RoomStruct roomStructM55354l;
        v6d v6dVar = this.binding;
        LinearLayout linearLayout = v6dVar != null ? v6dVar.i : null;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        LiveVideoViewerActivity activity = getActivity();
        if (activity instanceof LiveVideoViewerActivity) {
            LiveVideoViewerActivity liveVideoViewerActivity = activity;
            if (liveVideoViewerActivity.m1() || (roomStructM55354l = liveVideoViewerActivity.f23791u0.m55354l()) == null) {
                return;
            }
            v6d v6dVar2 = this.binding;
            if (v6dVar2 != null) {
                LiveLabelTypeExtKt.b(roomStructM55354l.getCachedLabelType(), v6dVar2.g);
                LiveLabelTypeExtKt.y();
                v6dVar2.p.setText(roomStructM55354l.getLiveInfoTextNoEmoji());
                YYNormalImageView yYNormalImageView = v6dVar2.h;
                yYNormalImageView.f(2131820560);
                yYNormalImageView.setVisibility(0);
                v6dVar2.n.setText(String.valueOf(roomStructM55354l.userCount));
                String str = roomStructM55354l.coverBigUrl;
                int iX = zl5.x(this.isSmallScreen ? FileMetaInfoQueryManager.MetaRotate.DEGREE_180 : 250);
                int i = this.scale == 0 ? iX : (iX * 3) / 4;
                ConstraintLayout constraintLayout = v6dVar2.u;
                constraintLayout.getLayoutParams().height = iX;
                constraintLayout.getLayoutParams().width = i;
                f45.m40982z(constraintLayout, 600L, new Function1<View, Unit>() { // from class: sg.bigo.live.model.live.end.LiveEndViewFragment$updateFreezeStatus$1$1
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((View) obj);
                        return Unit.z;
                    }

                    public final void invoke(@NotNull View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        this.this$0.gotoNextRoom(11);
                    }
                });
                v6dVar2.d.setImageUrl(st1.y(i, str));
                Function1<View, Unit> function1 = new Function1<View, Unit>() { // from class: sg.bigo.live.model.live.end.LiveEndViewFragment$updateFreezeStatus$1$2
                    {
                        super(1);
                    }

                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        invoke((View) obj);
                        return Unit.z;
                    }

                    public final void invoke(@NotNull View view) {
                        Intrinsics.checkNotNullParameter(view, "it");
                        this.this$0.gotoNextRoom(11);
                    }
                };
                TextView textView = v6dVar2.w;
                f45.m40982z(textView, 600L, function1);
                Intrinsics.checkNotNullExpressionValue(textView, "btnGoNow");
                C7075u.m19804z(textView);
                v6dVar2.c.setVisibility(0);
            }
            updateCountDown();
            C8598a.f24516z.getClass();
            C8598a c8598aM24186z = C8598a.z.m24186z(10);
            if (getEntrance() == 88) {
                c8598aM24186z.with("recommend_source", Integer.valueOf(uye.m52040c()));
            }
            if (getEntrance() == 91) {
                C8598a.z.m24185y(c8598aM24186z, Long.valueOf(roomStructM55354l.roomId));
            }
            if (getEntrance() == 82 || getEntrance() == 81 || getEntrance() == 80) {
                c8598aM24186z.with("moment_source", Integer.valueOf(tcf.k));
                c8598aM24186z.with("moment_page_tab", Integer.valueOf(tcf.l));
            }
            c8598aM24186z.m24184z(getEntrance(), tcf.w);
            fva.z(roomStructM55354l.ownerUid, c8598aM24186z.with("type", 2).with("refer", Integer.valueOf(getEntrance())).with("switch_enter", Integer.valueOf(getSwitchEnter())).with("liveroom_id", Long.valueOf(roomStructM55354l.roomId)), "up_uid");
        }
    }

    public static /* synthetic */ void updateRelationView$bigovlog_gpUserRelease$default(LiveEndViewFragment liveEndViewFragment, int i, boolean z, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            z = false;
        }
        liveEndViewFragment.updateRelationView$bigovlog_gpUserRelease(i, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateRelationView$lambda$12(LiveEndViewFragment liveEndViewFragment, int i, boolean z) {
        Bundle arguments;
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        liveEndViewFragment.relation = (byte) i;
        Bundle arguments2 = liveEndViewFragment.getArguments();
        if (!(arguments2 != null ? Intrinsics.areEqual(arguments2.get(ARGS_REL), Integer.valueOf(i)) : false) && (arguments = liveEndViewFragment.getArguments()) != null) {
            arguments.putInt(ARGS_REL, i);
        }
        v6d v6dVar = liveEndViewFragment.binding;
        if (v6dVar != null) {
            MonitorPressedLinearLayout monitorPressedLinearLayout = v6dVar.j;
            TextView textView = v6dVar.o;
            if (i == -2) {
                monitorPressedLinearLayout.setVisibility(4);
                textView.setVisibility(4);
                Bundle arguments3 = liveEndViewFragment.getArguments();
                Integer numValueOf = arguments3 != null ? Integer.valueOf(arguments3.getInt(ARGS_OWNER_ID)) : null;
                if (numValueOf != null) {
                    liveEndViewFragment.manager.m38655a(numValueOf.intValue());
                    return;
                }
                return;
            }
            if (i == 4) {
                monitorPressedLinearLayout.setVisibility(4);
                textView.setVisibility(0);
                textView.setText(c8m.d(2131887740));
                return;
            }
            if (i == 0 || i == 1) {
                monitorPressedLinearLayout.setVisibility(4);
                textView.setVisibility(0);
                textView.setText(c8m.d(i == 0 ? 2131887764 : 2131892695));
                return;
            }
            if (z) {
                C8621v.f24546z.getClass();
                C8621v c8621vM24223z = C8621v.z.m24223z(2);
                if (liveEndViewFragment.getEntrance() == 88) {
                    c8621vM24223z.with("recommend_source", Integer.valueOf(uye.m52040c()));
                }
                if (liveEndViewFragment.getEntrance() == 91) {
                    C8598a.z zVar = C8598a.f24516z;
                    Bundle arguments4 = liveEndViewFragment.getArguments();
                    Long lValueOf = arguments4 != null ? Long.valueOf(arguments4.getLong(ARGS_ROOM_ID)) : null;
                    zVar.getClass();
                    C8598a.z.m24185y(c8621vM24223z, lValueOf);
                }
                if (liveEndViewFragment.getEntrance() == 82 || liveEndViewFragment.getEntrance() == 81 || liveEndViewFragment.getEntrance() == 80) {
                    c8621vM24223z.with("moment_source", Integer.valueOf(tcf.k));
                    c8621vM24223z.with("moment_page_tab", Integer.valueOf(tcf.l));
                }
                c8621vM24223z.m24222z(liveEndViewFragment.getEntrance(), tcf.w);
                fva.z(liveEndViewFragment.getEntrance(), c8621vM24223z.with("switch_enter", Integer.valueOf(liveEndViewFragment.getSwitchEnter())), "refer");
            }
            monitorPressedLinearLayout.setVisibility(0);
            textView.setVisibility(4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void updateTask$lambda$3(LiveEndViewFragment liveEndViewFragment) {
        Intrinsics.checkNotNullParameter(liveEndViewFragment, "this$0");
        liveEndViewFragment.updateCountDown();
    }

    public final boolean checkHostValid$bigovlog_gpUserRelease() {
        if (getHost() == null) {
            return false;
        }
        CompatBaseActivity activity = getActivity();
        return (activity instanceof CompatBaseActivity) && !activity.m1();
    }

    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        ahe.m37936v().m43732z(this.mOnEventBusListener);
    }

    @Nullable
    public View onCreateView(@NotNull LayoutInflater layoutInflater, @Nullable ViewGroup viewGroup, @Nullable Bundle bundle) {
        Intrinsics.checkNotNullParameter(layoutInflater, "inflater");
        View viewInflate = layoutInflater.inflate(2131559525, viewGroup, false);
        View viewFindViewById = viewInflate.findViewById(2131362662);
        if (viewFindViewById != null) {
            this.binding = v6d.w(viewFindViewById);
        }
        return viewInflate;
    }

    public void onDestroy() {
        super.onDestroy();
        this.manager.m38658u();
        qdp.x(this.updateTask);
        qdp.x(this.showHalfScreenLiveTask);
        ahe.m37936v().m43731w(this.mOnEventBusListener);
    }

    public final void onPullSucceed$bigovlog_gpUserRelease() {
        LiveVideoViewerActivity activity = getActivity();
        if ((activity instanceof LiveVideoViewerActivity) && this.fetched.compareAndSet(false, true)) {
            if (!this.needPushShow) {
                qdp.y(this.showHalfScreenLiveTask);
                return;
            }
            LiveEndComponent liveEndComponent = (LiveEndComponent) activity.getComponent().z(LiveEndComponent.class);
            if (liveEndComponent != null) {
                liveEndComponent.m24084Q9(LiveEndComponent.LiveEndFragmentState.FREEZE);
            }
            updateFreezeStatus();
        }
    }

    public void onResume() {
        super.onResume();
        FragmentActivity activity = getActivity();
        if (activity != null && this.setup && vbs.W() && p5e.w() && this.checked.compareAndSet(false, true)) {
            checkNextRoom(activity);
        }
    }

    protected void onYYCreate() {
        super.onYYCreate();
        setupCommonView();
    }

    public final void refreshOwnerProfile(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable String str4) {
        Bundle arguments = getArguments();
        if (arguments == null) {
            return;
        }
        arguments.putString(ARGS_HEAD_URL, str);
        arguments.putString(ARGS_COVER_URL, str2);
        arguments.putString(ARGS_NAME, str3);
        arguments.putString(ARGS_AUTH_TYPE, str4);
        qdp.w(new m28(this, 2));
    }

    public final void updateRelationView$bigovlog_gpUserRelease(final int i, final boolean z) {
        qdp.w(new Runnable() { // from class: video.like.sge
            @Override // java.lang.Runnable
            public final void run() {
                LiveEndViewFragment.updateRelationView$lambda$12(this.f55313z, i, z);
            }
        });
    }
}

~~~

## sg/bigo/live/model/live/list/Live1v1MatchPuller.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package sg.bigo.live.model.live.list;

import android.util.Log;
import com.p012ss.android.ugc.tools.mob.perform.Performance;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.protocol.videocommunity.LiveRoomRecomInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.collections.EmptyList;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.h0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;
import sg.bigo.live.aidl.RoomStruct;
import sg.bigo.live.aidl.UserInfoStruct;
import sg.bigo.live.community.mediashare.liveoneone.Live1v1MatchVM;
import sg.bigo.live.community.mediashare.liveoneone.data.Live1v1MatchListRoomItem;
import sg.bigo.live.model.live.list.Live1v1MatchPuller;
import sg.bigo.live.model.live.multichat.multichatdialog.owner.Sex;
import sg.bigo.live.model.live.ownergrade.AbstractC9645x;
import sg.bigo.live.uid.Uid;
import sg.bigo.live.user.follow.widget.ExceptionHandlerExKt;
import video.like.ddg;
import video.like.dsm;
import video.like.ejk;
import video.like.eua;
import video.like.fkq;
import video.like.gbj;
import video.like.gn0;
import video.like.h83;
import video.like.j5f;
import video.like.jem;
import video.like.l9e;
import video.like.qdp;
import video.like.rxg;
import video.like.sph;
import video.like.tjf;
import video.like.x5b;
import video.like.zj9;

@SourceDebugExtension({"SMAP\nLive1v1MatchPuller.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Live1v1MatchPuller.kt\nsg/bigo/live/model/live/list/Live1v1MatchPuller\n+ 2 StringExt.kt\nsg/bigo/live/util/StringExtKt\n+ 3 CollectionsExtension.kt\nsg/bigo/live/util/CollectionsExtensionKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,285:1\n25#2,4:286\n16#3,5:290\n1549#4:295\n1620#4,3:296\n*S KotlinDebug\n*F\n+ 1 Live1v1MatchPuller.kt\nsg/bigo/live/model/live/list/Live1v1MatchPuller\n*L\n91#1:286,4\n113#1:290,5\n122#1:295\n122#1:296,3\n*E\n"})
/* loaded from: /tmp/dex2/classes5.dex */
public final class Live1v1MatchPuller extends BaseRoomPuller<Live1v1MatchListRoomItem> implements eua {

    /* renamed from: k */
    @NotNull
    public static final C9048z f25383k = new C9048z(null);

    /* renamed from: d */
    private final int f25384d;

    /* renamed from: e */
    private boolean f25385e;

    /* renamed from: f */
    @NotNull
    private final AtomicInteger f25386f;

    /* renamed from: g */
    @NotNull
    private final HashSet<Long> f25387g;

    /* renamed from: h */
    @NotNull
    private final ArrayList<Live1v1MatchListRoomItem> f25388h;

    /* renamed from: i */
    @NotNull
    private final HashSet<x5b> f25389i;

    /* renamed from: j */
    @Nullable
    private h0 f25390j;

    /* renamed from: sg.bigo.live.model.live.list.Live1v1MatchPuller$z */
    public static final class C9048z {
        public C9048z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public Live1v1MatchPuller() {
        f25383k.getClass();
        this.f25384d = 1124409815;
        this.f25386f = new AtomicInteger(0);
        this.f25387g = new HashSet<>();
        this.f25388h = new ArrayList<>();
        this.f25389i = new HashSet<>();
    }

    /* renamed from: C */
    public static void m25241C(Live1v1MatchPuller live1v1MatchPuller, boolean z, List list, boolean z2) {
        Intrinsics.checkNotNullParameter(live1v1MatchPuller, "this$0");
        Iterator<x5b> it = live1v1MatchPuller.f25389i.iterator();
        while (it.hasNext()) {
            it.next().onPullSuccess(z, list, z2);
        }
    }

    /* renamed from: D */
    public static void m25242D(int i, Live1v1MatchPuller live1v1MatchPuller, boolean z) {
        Intrinsics.checkNotNullParameter(live1v1MatchPuller, "this$0");
        Iterator<x5b> it = live1v1MatchPuller.f25389i.iterator();
        while (it.hasNext()) {
            it.next().onPullFail(i, z);
        }
    }

    /* renamed from: E */
    public static final void m25243E(int i, Live1v1MatchPuller live1v1MatchPuller, boolean z) {
        h83.x(i, "onGetLiveListFailed error:", "Live1v1MatchPuller");
        live1v1MatchPuller.m25232n(i, null, z);
        live1v1MatchPuller.f25385e = false;
        qdp.w(new l9e(i, live1v1MatchPuller, z));
    }

    /* renamed from: F */
    public static final void m25244F(final Live1v1MatchPuller live1v1MatchPuller, final boolean z, gbj gbjVar) {
        Sex sexM49952v;
        int iA;
        Integer intOrNull;
        Integer intOrNull2;
        Object objFromJson;
        CharSequence charSequence;
        CharSequence charSequence2;
        Long lS0;
        ArrayList<LiveRoomRecomInfo> arrayListA = gbjVar.a();
        arrayListA.size();
        ArrayList arrayListA2 = gbjVar.a();
        final boolean z2 = arrayListA2 != null && (arrayListA2.isEmpty() ^ true);
        live1v1MatchPuller.getClass();
        if (arrayListA.isEmpty()) {
            live1v1MatchPuller.m25232n(0, null, z);
            if (z) {
                live1v1MatchPuller.f25388h.clear();
            }
            final EmptyList emptyList = EmptyList.INSTANCE;
            live1v1MatchPuller.f25385e = false;
            qdp.w(new Runnable() { // from class: video.like.m9e
                /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
                @Override // java.lang.Runnable
                public final void run() {
                    Live1v1MatchPuller.m25241C(this.f49120z, z, emptyList, z2);
                }
            });
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.l(arrayListA, 10));
        for (LiveRoomRecomInfo liveRoomRecomInfo : arrayListA) {
            Live1v1MatchListRoomItem.Companion.getClass();
            Intrinsics.checkNotNullParameter(liveRoomRecomInfo, "roomInfo");
            Live1v1MatchListRoomItem live1v1MatchListRoomItem = new Live1v1MatchListRoomItem(0L, (String) null, (String) null, (String) null, (Sex) null, 0, (String) null, (String) null, (String) null, (j5f) null, 0, false, (AbstractC9645x.z) null, 8191, (DefaultConstructorMarker) null);
            ArrayList arrayList2 = arrayList;
            ((RoomStruct) live1v1MatchListRoomItem).roomId = liveRoomRecomInfo.getRoomId();
            ((RoomStruct) live1v1MatchListRoomItem).owner64Uid = liveRoomRecomInfo.getUid();
            Uid.y yVar = Uid.Companion;
            long uid = liveRoomRecomInfo.getUid();
            yVar.getClass();
            ((RoomStruct) live1v1MatchListRoomItem).ownerUid = Uid.y.y(uid).uintValue();
            ((RoomStruct) live1v1MatchListRoomItem).roomType = liveRoomRecomInfo.getRoomType();
            String str = (String) liveRoomRecomInfo.getOthers().get("live_uid");
            live1v1MatchListRoomItem.setRecomUid((str == null || (lS0 = StringsKt.s0(str)) == null) ? 0L : lS0.longValue());
            String nickName = liveRoomRecomInfo.getNickName();
            if (nickName == null) {
                nickName = "";
            }
            live1v1MatchListRoomItem.setNickName(nickName);
            String avatarUrl = liveRoomRecomInfo.getAvatarUrl();
            if (avatarUrl == null) {
                avatarUrl = "";
            }
            live1v1MatchListRoomItem.setAvatarUrl(avatarUrl);
            String str2 = (String) liveRoomRecomInfo.getOthers().get("photoframe");
            if (str2 == null) {
                str2 = "";
            }
            live1v1MatchListRoomItem.setAvatarFrameJsonStr(str2);
            Intrinsics.checkNotNullParameter(liveRoomRecomInfo, "<this>");
            String str3 = (String) liveRoomRecomInfo.getOthers().get("gender");
            if (str3 == null || (sexM49952v = rxg.m49952v(str3)) == null) {
                sexM49952v = Sex.Unknown;
            }
            live1v1MatchListRoomItem.setSex(sexM49952v);
            try {
                charSequence = (CharSequence) liveRoomRecomInfo.getOthers().get("interest_year");
            } catch (Exception e) {
                tjf.x("Live1v1MatchListRoomItem", "error:  " + e.getStackTrace());
            }
            if (charSequence == null || charSequence.length() <= 0) {
                CharSequence charSequence3 = (CharSequence) liveRoomRecomInfo.getOthers().get("interest_age");
                if ((charSequence3 == null || charSequence3.length() <= 0) && ((charSequence2 = (CharSequence) liveRoomRecomInfo.getOthers().get("birthday")) == null || charSequence2.length() <= 0)) {
                    iA = 0;
                } else {
                    String str4 = (String) liveRoomRecomInfo.getOthers().get("interest_age");
                    int i = str4 != null ? Integer.parseInt(str4) : 0;
                    String str5 = (String) liveRoomRecomInfo.getOthers().get("birthday");
                    if (str5 == null) {
                        str5 = "";
                    }
                    iA = fkq.a(i, str5);
                }
            } else {
                String str6 = (String) liveRoomRecomInfo.getOthers().get("interest_year");
                if (str6 == null) {
                    str6 = "";
                }
                iA = UserInfoStruct.birthYearToAge(Integer.parseInt(str6));
            }
            live1v1MatchListRoomItem.setAge(iA);
            String str7 = (String) liveRoomRecomInfo.getOthers().get("location");
            if (str7 != null && str7.length() > 0) {
                try {
                    live1v1MatchListRoomItem.setCity(new JSONObject(str7).optString("city"));
                } catch (Exception e2) {
                    String str8 = "error:  " + e2.getStackTrace();
                    Intrinsics.checkParameterIsNotNull("Live1v1MatchListRoomItem", "$this$loge");
                    Log.e(str8, "Live1v1MatchListRoomItem");
                }
            }
            String str9 = (String) liveRoomRecomInfo.getOthers().get("st");
            if (str9 == null) {
                str9 = "";
            }
            live1v1MatchListRoomItem.setBio(str9);
            String str10 = (String) liveRoomRecomInfo.getOthers().get("family");
            live1v1MatchListRoomItem.setFamilyInfoStr(str10 != null ? str10 : "");
            String str11 = (String) liveRoomRecomInfo.getOthers().get("svip_info");
            if (str11 != null && str11.length() > 0) {
                try {
                    objFromJson = zj9.z().fromJson(str11, (Class<Object>) j5f.class);
                } catch (Throwable th) {
                    ExceptionHandlerExKt.y().invoke(th);
                    objFromJson = null;
                }
                live1v1MatchListRoomItem.setSvipInfo((j5f) objFromJson);
            }
            String str12 = (String) liveRoomRecomInfo.getOthers().get("glory_level");
            live1v1MatchListRoomItem.setWealthLevel((str12 == null || (intOrNull2 = StringsKt.toIntOrNull(str12)) == null) ? 0 : intOrNull2.intValue());
            String str13 = (String) liveRoomRecomInfo.getOthers().get("is_glory_vip");
            live1v1MatchListRoomItem.setWealthLevelGloryVip(((str13 == null || (intOrNull = StringsKt.toIntOrNull(str13)) == null) ? 0 : intOrNull.intValue()) == 1);
            String str14 = (String) liveRoomRecomInfo.getOthers().get("anchor_level");
            if (str14 != null && str14.length() > 0) {
                try {
                    JSONObject jSONObject = new JSONObject(str14);
                    live1v1MatchListRoomItem.setOwnerGradeInfo(new AbstractC9645x.z(liveRoomRecomInfo.getUid(), jSONObject.optInt("lvl"), jSONObject.optInt(Performance.TOOL_PERFORMANCE_STATUS) == 1, 0));
                } catch (Exception e3) {
                    String str15 = "error:  " + e3.getStackTrace();
                    Intrinsics.checkParameterIsNotNull("Live1v1MatchListRoomItem", "$this$loge");
                    Log.e(str15, "Live1v1MatchListRoomItem");
                }
            }
            String str16 = (String) liveRoomRecomInfo.getOthers().get("dispatchId");
            if (str16 != null) {
                ((RoomStruct) live1v1MatchListRoomItem).dispachedId = str16;
            }
            UserInfoStruct userInfoStruct = new UserInfoStruct();
            userInfoStruct.roomId = liveRoomRecomInfo.getRoomId();
            Uid.y yVar2 = Uid.Companion;
            long uid2 = liveRoomRecomInfo.getUid();
            yVar2.getClass();
            userInfoStruct.uid = Uid.y.y(uid2).uintValue();
            userInfoStruct.uid64 = liveRoomRecomInfo.getUid();
            ((RoomStruct) live1v1MatchListRoomItem).userStruct = userInfoStruct;
            arrayList2.add(live1v1MatchListRoomItem);
            arrayList = arrayList2;
        }
        final ArrayList arrayList3 = arrayList;
        live1v1MatchPuller.m25247I(arrayList3, z);
        live1v1MatchPuller.f25385e = false;
        qdp.w(new Runnable() { // from class: video.like.m9e
            /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
            @Override // java.lang.Runnable
            public final void run() {
                Live1v1MatchPuller.m25241C(this.f49120z, z, arrayList3, z2);
            }
        });
        if (arrayListA.isEmpty()) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it = arrayListA.iterator();
        while (it.hasNext()) {
            LiveRoomRecomInfo liveRoomRecomInfo2 = (LiveRoomRecomInfo) it.next();
            if (liveRoomRecomInfo2 != null) {
                arrayList4.add(Long.valueOf(liveRoomRecomInfo2.getRoomId()));
            }
        }
        if (arrayList4.size() > 0) {
            ddg.a().e(arrayList4);
        }
    }

    /* renamed from: G */
    public final void m25245G(@Nullable Live1v1MatchVM.y yVar) {
        if (yVar != null) {
            this.f25389i.add(yVar);
        }
    }

    /* renamed from: H */
    public final boolean m25246H(boolean z, @Nullable ejk ejkVar, int i, int i2) {
        if (this.f25385e) {
            return false;
        }
        this.f25385e = true;
        int i3 = gn0.u;
        if (!sph.a()) {
            m25232n(2, null, z);
            this.f25385e = false;
            qdp.w(new l9e(2, this, z));
            return true;
        }
        try {
            JobSupport jobSupport = this.f25390j;
            if (jobSupport != null) {
                jobSupport.a((CancellationException) null);
            }
            this.f25390j = kotlinx.coroutines.a.x(dsm.y(), (CoroutineContext) null, (CoroutineStart) null, new Live1v1MatchPuller$doPull$2(z, i, this, null), 3);
        } catch (YYServiceUnboundException unused) {
            m25232n(9, null, z);
            this.f25385e = false;
            qdp.w(new l9e(9, this, z));
        }
        return false;
    }

    /* renamed from: I */
    public final synchronized void m25247I(@Nullable ArrayList arrayList, boolean z) {
        if (z) {
            try {
                this.f25388h.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
        this.f25388h.addAll(arrayList);
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            arrayList2.add((Live1v1MatchListRoomItem) arrayList.get(i));
        }
        m25232n(0, arrayList2, z);
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    /* renamed from: c */
    public final void mo25221c() {
        super.mo25221c();
        this.f25389i.clear();
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    /* renamed from: e */
    public final boolean mo25223e(boolean z) {
        return m25246H(z, null, 1, 0);
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    @NotNull
    /* renamed from: g */
    public final ArrayList mo25225g() {
        return this.f25388h;
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    /* renamed from: h */
    public final int mo25226h() {
        return this.f25384d;
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    @NotNull
    /* renamed from: j */
    public final String mo25228j() {
        return "Live1v1MatchPuller";
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    /* renamed from: k */
    public final boolean mo25229k() {
        return this.f25388h.isEmpty();
    }

    @Override // sg.bigo.live.model.live.list.BaseRoomPuller
    /* renamed from: s */
    public final void mo25237s() {
        super.mo25237s();
        this.f25388h.clear();
        this.f25387g.clear();
        jem.m44154y();
    }

    @Override // video.like.eua
    /* renamed from: w */
    public final boolean mo25248w(long j) {
        return false;
    }

    @Override // video.like.eua
    /* renamed from: x */
    public final int mo25249x() {
        this.f25386f.incrementAndGet();
        return tjf.z("TAG", "");
    }

    /* renamed from: y */
    public final boolean m25250y() {
        return m25246H(this.f25388h.isEmpty(), null, 2, 0);
    }

    @Override // video.like.eua
    /* renamed from: z */
    public final int mo25251z() {
        this.f25386f.decrementAndGet();
        return tjf.z("TAG", "");
    }
}

~~~

## sg/bigo/uplinksms/AbstractC12617y.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package sg.bigo.uplinksms;

import kotlin.jvm.internal.DefaultConstructorMarker;
import video.like.lh;

/* renamed from: sg.bigo.uplinksms.y */
/* loaded from: /tmp/dex1/classes19.dex */
public abstract class AbstractC12617y extends lh {

    /* renamed from: sg.bigo.uplinksms.y$w */
    public static final class w extends AbstractC12617y {

        /* renamed from: z */
        private final short f36112z;

        public w() {
            this((short) 0, 1, null);
        }

        public w(short s2) {
            super("VerifyUplinkSmsPinCode", null);
            this.f36112z = s2;
        }

        public /* synthetic */ w(short s2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? (short) 0 : s2);
        }

        /* renamed from: y */
        public final short m36980y() {
            return this.f36112z;
        }
    }

    /* renamed from: sg.bigo.uplinksms.y$x */
    public static final class x extends AbstractC12617y {
        public x() {
            super("StartVerifyCountDown", null);
        }
    }

    /* renamed from: sg.bigo.uplinksms.y$y */
    public static final class y extends AbstractC12617y {
        public y() {
            super("OnBackPress", null);
        }
    }

    /* renamed from: sg.bigo.uplinksms.y$z */
    public static final class z extends AbstractC12617y {

        /* renamed from: z */
        private final boolean f36113z;

        public z(boolean z) {
            super("GetUplinkSmsPinCode", null);
            this.f36113z = z;
        }

        /* renamed from: y */
        public final boolean m36981y() {
            return this.f36113z;
        }
    }

    public AbstractC12617y(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("UplinkSmsSendAction/" + str);
    }
}

~~~

## sg/bigo/uplinksms/C12605a.java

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
/* loaded from: /tmp/dex1/classes19.dex */
public final class C12605a implements nma {

    /* renamed from: y */
    final /* synthetic */ boolean f36089y;

    /* renamed from: z */
    final /* synthetic */ C12614v f36090z;

    C12605a(C12614v c12614v, boolean z) {
        this.f36090z = c12614v;
        this.f36089y = z;
    }

    /* renamed from: Ug */
    public final void m36942Ug(int i, int i2) {
        hrp.x("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
        C12614v c12614v = this.f36090z;
        c12614v.emit(c12614v.m36972ak(), new r8q(this.f36089y, i, i2));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m36943c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
        hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i + ", requiredPincodeType:" + i2);
        boolean z = this.f36089y;
        C12614v c12614v = this.f36090z;
        if (j2 == 0 || str4 == null || str4.length() == 0) {
            c12614v.emit(c12614v.m36972ak(), new r8q(z, 500, i2));
            return;
        }
        rrp.w();
        m.C(c12614v.m36974ck().getCountry(), c12614v.m36974ck().getPhoneVerifyParams().getPurePhone());
        c12614v.mo36968Eg(j2);
        c12614v.mo36969M1(str4);
        c12614v.emit(c12614v.m36973bk(), new q8q(z, str4, j2));
    }
}

~~~

## sg/bigo/uplinksms/C12606b.java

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
/* loaded from: /tmp/dex1/classes19.dex */
public final class C12606b implements nma {

    /* renamed from: y */
    final /* synthetic */ boolean f36091y;

    /* renamed from: z */
    final /* synthetic */ C12614v f36092z;

    C12606b(C12614v c12614v, boolean z) {
        this.f36092z = c12614v;
        this.f36091y = z;
    }

    /* renamed from: Ug */
    public final void m36944Ug(int i, int i2) {
        hrp.x("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeFailed, onOpFailed " + i + ", requiredPincodeType：" + i2);
        C12614v c12614v = this.f36092z;
        c12614v.emit(c12614v.m36972ak(), new r8q(this.f36091y, i, i2));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m36945c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) {
        hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode onGetPinCodeSucceed, SMS template:" + str + ", c_code:" + i);
        boolean z = this.f36091y;
        C12614v c12614v = this.f36092z;
        if (j2 == 0 || str4 == null || str4.length() == 0) {
            c12614v.emit(c12614v.m36972ak(), new r8q(z, 500, i2));
            return;
        }
        rrp.w();
        m.C(c12614v.m36974ck().getCountry(), c12614v.m36974ck().getPhoneVerifyParams().getPurePhone());
        c12614v.mo36968Eg(j2);
        c12614v.mo36969M1(str4);
        c12614v.emit(c12614v.m36973bk(), new q8q(z, str4, j2));
    }
}

~~~

## sg/bigo/uplinksms/C12611g.java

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
/* loaded from: /tmp/dex1/classes19.dex */
public final class C12611g implements zua {

    /* renamed from: y */
    final /* synthetic */ long f36098y;

    /* renamed from: z */
    final /* synthetic */ UplinkSmsVerifyViewModelImpl f36099z;

    C12611g(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, long j) {
        this.f36099z = uplinkSmsVerifyViewModelImpl;
        this.f36098y = j;
    }

    /* renamed from: Wc */
    public final void m36958Wc(int i, boolean z, @Nullable String str, @Nullable String str2, @Nullable Map map) throws RemoteException {
        UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f36099z;
        hrp.x("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode fail, reason=" + i + ",data=" + str + ",mOpType=" + uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getPhoneVerifyParams().getOpType());
        uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m36929bk(), new o8q(i, str, this.f36098y));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: f4 */
    public final void m36959f4(@Nullable Map<Object, Object> map) throws RemoteException {
        UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.f36099z;
        hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode onOpSuccess");
        try {
            yk3.P(uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getServerPhoneNum());
        } catch (YYServiceUnboundException unused) {
        }
        uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m36930ck(), new p8q(this.f36098y));
        uplinkSmsVerifyViewModelImpl.m36932dk().m36946c();
    }

    /* renamed from: z4 */
    public final void m36960z4() throws RemoteException {
    }
}

~~~

## sg/bigo/uplinksms/C12613u.java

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
/* loaded from: /tmp/dex1/classes19.dex */
public final class C12613u implements nma {

    /* renamed from: y */
    final /* synthetic */ boolean f36102y;

    /* renamed from: z */
    final /* synthetic */ C12614v f36103z;

    C12613u(C12614v c12614v, boolean z) {
        this.f36103z = c12614v;
        this.f36102y = z;
    }

    /* renamed from: Ug */
    public final void m36964Ug(int i, int i2) throws RemoteException {
        hrp.x("UplinkSmsSendViewModelImpl", "bindGetPin onOpFailed " + i + ", requiredPincodeType：" + i2);
        C12614v c12614v = this.f36103z;
        c12614v.emit(c12614v.m36972ak(), new r8q(this.f36102y, i, i2));
    }

    @Nullable
    public final IBinder asBinder() {
        return null;
    }

    /* renamed from: c2 */
    public final void m36965c2(@Nullable String str, int i, long j, @Nullable String str2, @Nullable String str3, int i2, long j2, @Nullable String str4, @Nullable Map<Object, Object> map) throws RemoteException {
        C12614v c12614v = this.f36103z;
        hrp.u("UplinkSmsSendViewModelImpl", "bindGetPin onOpSuccess, SMS template:" + str + ", businessType=" + ((int) c12614v.m36974ck().getBusinessType()));
        boolean z = this.f36102y;
        if (j2 == 0 || str4 == null || str4.length() == 0) {
            c12614v.emit(c12614v.m36972ak(), new r8q(z, 500, i2));
            return;
        }
        rrp.w();
        m.C(hx3.x(rrp.w(), c12614v.m36974ck().getCountryCode()), c12614v.m36974ck().getPhoneVerifyParams().getPurePhone());
        c12614v.mo36968Eg(j2);
        c12614v.mo36969M1(str4);
        c12614v.emit(c12614v.m36973bk(), new q8q(z, str4, j2));
    }
}

~~~

## sg/bigo/uplinksms/C12614v.java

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
import sg.bigo.uplinksms.AbstractC12617y;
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
/* loaded from: /tmp/dex1/classes19.dex */
final class C12614v extends xmn<z8q> implements z8q {

    /* renamed from: b */
    private long f36104b;

    /* renamed from: y */
    public UplinkSmsSendParams f36110y;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<String> f36109x = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Boolean> f36108w = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<q8q> f36107v = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<r8q> f36106u = new sg.bigo.arch.mvvm.w<>();

    /* renamed from: c */
    @NotNull
    private String f36105c = "";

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
    public final String mo36967Bh() {
        return this.f36105c;
    }

    @Override // video.like.z8q
    /* renamed from: Eg */
    public final void mo36968Eg(long j) {
        this.f36104b = j;
    }

    @Override // video.like.z8q
    /* renamed from: M1 */
    public final void mo36969M1(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.f36105c = str;
    }

    @Override // video.like.z8q
    /* renamed from: R */
    public final sg.bigo.arch.mvvm.w mo36970R() {
        return this.f36106u;
    }

    /* renamed from: Xj */
    public final void m36971Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        if (lhVar instanceof AbstractC12617y.z) {
            boolean zM36981y = ((AbstractC12617y.z) lhVar).m36981y();
            byte businessType = m36974ck().getBusinessType();
            sg.bigo.arch.mvvm.w<Boolean> wVar = this.f36108w;
            try {
                if (businessType == 6 || businessType == 5) {
                    emit(wVar, Boolean.valueOf(zM36981y));
                    zm0.m(m36974ck().getServerPhoneNum(), m36974ck().getBusinessType(), false, PinCodeType.UPLINK_SMS.getValue(), new C12613u(this, zM36981y));
                } else {
                    sg.bigo.arch.mvvm.w<String> wVar2 = this.f36109x;
                    if (businessType == 8) {
                        if (!sph.z(c8m.d(2131891168))) {
                            return;
                        }
                        if (TextUtils.isEmpty(m36974ck().getPhoneWithCountry())) {
                            String strA = oqh.a(2131888628, new Object[0]);
                            Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                            wVar2.b(strA);
                        } else {
                            hrp.u("UplinkSmsSendViewModelImpl", "getSecurityVerifyPin: " + zM36981y);
                            boolean zN = sg.bigo.live.login.b.n(gn0.w());
                            emit(wVar, Boolean.valueOf(zM36981y));
                            ktd.u(m36974ck().getPhoneVerifyParams().getSecurityUid(), m36974ck().getBusinessType(), false, zN, PinCodeType.UPLINK_SMS.getValue(), new C12605a(this, zM36981y));
                        }
                    } else {
                        if (!sph.z(c8m.d(2131891168))) {
                            return;
                        }
                        if (TextUtils.isEmpty(m36974ck().getPhoneWithCountry())) {
                            String strA2 = oqh.a(2131888628, new Object[0]);
                            Intrinsics.checkNotNullExpressionValue(strA2, "getString(...)");
                            wVar2.b(strA2);
                        } else {
                            hrp.u("UplinkSmsSendViewModelImpl", "getUplinkSmsPinCode: " + zM36981y);
                            boolean zN2 = sg.bigo.live.login.b.n(gn0.w());
                            emit(wVar, Boolean.valueOf(zM36981y));
                            ktd.v(m36974ck().getBusinessType(), PinCodeType.UPLINK_SMS.getValue(), m36974ck().getServerPhoneNum(), new C12606b(this, zM36981y), false, zN2);
                        }
                    }
                }
            } catch (YYServiceUnboundException unused) {
            }
        }
    }

    @NotNull
    /* renamed from: ak */
    public final sg.bigo.arch.mvvm.w<r8q> m36972ak() {
        return this.f36106u;
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<q8q> m36973bk() {
        return this.f36107v;
    }

    @NotNull
    /* renamed from: ck */
    public final UplinkSmsSendParams m36974ck() {
        UplinkSmsSendParams uplinkSmsSendParams = this.f36110y;
        if (uplinkSmsSendParams != null) {
            return uplinkSmsSendParams;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @Override // video.like.z8q
    /* renamed from: dj */
    public final long mo36975dj() {
        return this.f36104b;
    }

    @Override // video.like.z8q
    /* renamed from: n0 */
    public final sg.bigo.arch.mvvm.w mo36976n0() {
        return this.f36107v;
    }

    @Override // video.like.z8q
    /* renamed from: y5 */
    public final sg.bigo.arch.mvvm.w mo36977y5() {
        return this.f36108w;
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
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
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
import sg.bigo.uplinksms.AbstractC12617y;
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
/* loaded from: /tmp/dex1/classes19.dex */
public final class UplinkSmsSendDialog extends LiveBaseDialog implements LoginStateObserver.z {

    @NotNull
    public static final C12592z Companion = new C12592z(null);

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
    static final class C125852 extends Lambda implements Function1<q8q, Unit> {
        C125852() {
            super(1);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invoke$lambda$0(UplinkSmsSendDialog uplinkSmsSendDialog) {
            Intrinsics.checkNotNullParameter(uplinkSmsSendDialog, "this$0");
            uplinkSmsSendDialog.getBinding().f47680x.x();
            uplinkSmsSendDialog.switchState(new UplinkSmsSendDialogState.SENT());
        }

        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            invoke((q8q) obj);
            return Unit.z;
        }

        public final void invoke(@NotNull q8q q8qVar) {
            Intrinsics.checkNotNullParameter(q8qVar, "it");
            enf enfVarY = enf.y();
            enfVarY.o("sms_id", q8qVar.m48678y());
            enfVarY.w(506);
            if (q8qVar.m48679z()) {
                UplinkSmsSendDialog.this.sendSms(q8qVar);
                ConstraintLayout constraintLayout = UplinkSmsSendDialog.this.getBinding().f47679w;
                final UplinkSmsSendDialog uplinkSmsSendDialog = UplinkSmsSendDialog.this;
                constraintLayout.postDelayed(new Runnable() { // from class: sg.bigo.uplinksms.x
                    @Override // java.lang.Runnable
                    public final void run() {
                        UplinkSmsSendDialog.C125852.invoke$lambda$0(uplinkSmsSendDialog);
                    }
                }, 1000L);
                return;
            }
            UplinkSmsSendDialog.this.getBinding().f47681y.x();
            if (!UplinkSmsSendDialog.this.getParams().isInOtherPage()) {
                CompatBaseActivity activity = UplinkSmsSendDialog.this.getActivity();
                CompatBaseActivity compatBaseActivity = activity instanceof CompatBaseActivity ? activity : null;
                if (compatBaseActivity != null) {
                    UplinkSmsSendDialog uplinkSmsSendDialog2 = UplinkSmsSendDialog.this;
                    UplinkSmsByOtherActivity.C12583z c12583z = UplinkSmsByOtherActivity.f36053j0;
                    UplinkSmsVerifyData uplinkSmsVerifyData = new UplinkSmsVerifyData(uplinkSmsSendDialog2.getParams(), uplinkSmsSendDialog2.getUplinkSmsSendViewModel().mo36975dj(), uplinkSmsSendDialog2.getUplinkSmsSendViewModel().mo36967Bh());
                    c12583z.getClass();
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
    public static final class ViewOnClickListenerC12587u implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f36059x;

        /* renamed from: y */
        final /* synthetic */ long f36060y;

        /* renamed from: z */
        final /* synthetic */ View f36061z;

        public ViewOnClickListenerC12587u(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f36061z = view;
            this.f36060y = j;
            this.f36059x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f36061z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f36060y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                PhoneVerifyChannelChooseActivity.z zVar = PhoneVerifyChannelChooseActivity.l0;
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f36059x;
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
    public static final class ViewOnClickListenerC12588v implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f36062x;

        /* renamed from: y */
        final /* synthetic */ long f36063y;

        /* renamed from: z */
        final /* synthetic */ View f36064z;

        public ViewOnClickListenerC12588v(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f36064z = view;
            this.f36063y = j;
            this.f36062x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f36064z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f36063y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f36062x;
                uplinkSmsSendDialog.getContext();
                if (boh.z() && !uplinkSmsSendDialog.checkIsLoadingAndToast()) {
                    if (uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED) {
                        enf.y().w(510);
                    } else {
                        enf.y().w(486);
                    }
                    uplinkSmsSendDialog.getUplinkSmsSendViewModel().e9(new AbstractC12617y.z(false));
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n249#2,12:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$w */
    public static final class ViewOnClickListenerC12589w implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f36065x;

        /* renamed from: y */
        final /* synthetic */ long f36066y;

        /* renamed from: z */
        final /* synthetic */ View f36067z;

        public ViewOnClickListenerC12589w(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f36067z = view;
            this.f36066y = j;
            this.f36065x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f36067z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f36066y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f36065x;
                uplinkSmsSendDialog.getContext();
                if (boh.z()) {
                    enf.y().w(487);
                    FragmentActivity activity = uplinkSmsSendDialog.getActivity();
                    if (activity == null) {
                        return;
                    }
                    Intrinsics.checkNotNull(activity);
                    if (uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo36975dj() == 0 || uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo36967Bh().length() == 0) {
                        uplinkSmsSendDialog.dismissAllowingStateLoss();
                        return;
                    }
                    UplinkSmsVerifyDialog.C12602z c12602z = UplinkSmsVerifyDialog.Companion;
                    UplinkSmsVerifyData uplinkSmsVerifyData = new UplinkSmsVerifyData(uplinkSmsSendDialog.getParams(), uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo36975dj(), uplinkSmsSendDialog.getUplinkSmsSendViewModel().mo36967Bh());
                    c12602z.getClass();
                    UplinkSmsVerifyDialog.C12602z.m36923z(activity, uplinkSmsVerifyData);
                    uplinkSmsSendDialog.dismissAllowingStateLoss();
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n231#2,17:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$x */
    public static final class ViewOnClickListenerC12590x implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f36068x;

        /* renamed from: y */
        final /* synthetic */ long f36069y;

        /* renamed from: z */
        final /* synthetic */ View f36070z;

        public ViewOnClickListenerC12590x(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f36070z = view;
            this.f36069y = j;
            this.f36068x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f36070z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f36069y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                UplinkSmsSendDialog uplinkSmsSendDialog = this.f36068x;
                uplinkSmsSendDialog.getContext();
                if (boh.z() && !uplinkSmsSendDialog.checkIsLoadingAndToast()) {
                    if (!(uplinkSmsSendDialog.getParams().getUplinkState() instanceof UplinkSmsSendDialogState.FAILED)) {
                        enf.y().w(485);
                    } else if (uplinkSmsSendDialog.getParams().isInOtherPage()) {
                        enf.y().w(497);
                    } else {
                        enf.y().w(490);
                    }
                    uplinkSmsSendDialog.getUplinkSmsSendViewModel().e9(new AbstractC12617y.z(!uplinkSmsSendDialog.getParams().isInOtherPage()));
                }
            }
        }
    }

    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\nsg/bigo/live/model/component/ViewExtKt$throttleClickListener$1\n+ 2 UplinkSmsSendDialog.kt\nsg/bigo/uplinksms/UplinkSmsSendDialog\n*L\n1#1,250:1\n228#2,2:251\n*E\n"})
    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$y */
    public static final class ViewOnClickListenerC12591y implements View.OnClickListener {

        /* renamed from: x */
        final /* synthetic */ UplinkSmsSendDialog f36071x;

        /* renamed from: y */
        final /* synthetic */ long f36072y;

        /* renamed from: z */
        final /* synthetic */ View f36073z;

        public ViewOnClickListenerC12591y(View view, long j, UplinkSmsSendDialog uplinkSmsSendDialog) {
            this.f36073z = view;
            this.f36072y = j;
            this.f36071x = uplinkSmsSendDialog;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            View view2 = this.f36073z;
            Object tag = view2.getTag(2131365750);
            Long l = tag instanceof Long ? (Long) tag : null;
            long jLongValue = l != null ? l.longValue() : 0L;
            long jUptimeMillis = SystemClock.uptimeMillis();
            if (jUptimeMillis - jLongValue > this.f36072y) {
                view2.setTag(2131365750, Long.valueOf(jUptimeMillis));
                Intrinsics.checkNotNull(view);
                this.f36071x.dismissAllowingStateLoss();
            }
        }
    }

    /* renamed from: sg.bigo.uplinksms.UplinkSmsSendDialog$z */
    public static final class C12592z {
        public C12592z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        /* renamed from: z */
        public static void m36917z(@NotNull Activity activity, @NotNull UplinkSmsSendParams uplinkSmsSendParams) {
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
        boolean z = getBinding().f47680x.z() || getBinding().f47681y.z();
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
        pkp.w(p6m.z(r8qVar.m49293z(), getContext()), 0);
        if (!r8qVar.m49292y()) {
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
            C12614v c12614vZ = new q(activity, new C12615w()).z(C12614v.class);
            C12614v c12614v = c12614vZ;
            c12614v.getClass();
            Intrinsics.checkNotNullParameter(params, "<set-?>");
            c12614v.f36110y = params;
            setUplinkSmsSendViewModel(c12614vZ);
            setUplinkSmsConfigManagerViewModel((x8q) sg.bigo.arch.mvvm.u.x(activity, x8q.class, (q.y) null));
        }
        getUplinkSmsSendViewModel().mo36977y5().w(this, new Function1<Boolean, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsSendDialog.initVM.1
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Boolean) obj).booleanValue());
                return Unit.z;
            }

            public final void invoke(boolean z) {
                if (z) {
                    UplinkSmsSendDialog.this.getBinding().f47680x.y();
                } else {
                    UplinkSmsSendDialog.this.getBinding().f47681y.y();
                }
            }
        });
        getUplinkSmsSendViewModel().mo36976n0().w(this, new C125852());
        getUplinkSmsSendViewModel().mo36970R().w(this, new Function1<r8q, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsSendDialog.initVM.3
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
                enfVarY.o("fail_reason", String.valueOf(r8qVar.m49293z()));
                enfVarY.w(507);
                if (r8qVar.m49292y()) {
                    UplinkSmsSendDialog.this.getBinding().f47680x.x();
                } else {
                    UplinkSmsSendDialog.this.getBinding().f47681y.x();
                }
                int iM49293z = r8qVar.m49293z();
                if (iM49293z == 409) {
                    compatBaseActivity.Qi(0, 2131893114, (MaterialDialog.a) null);
                    return;
                }
                if (iM49293z == 522) {
                    String strA = oqh.a(2131891370, new Object[]{UplinkSmsSendDialog.this.getParams().getPhoneWithCountry()});
                    Intrinsics.checkNotNullExpressionValue(strA, "getString(...)");
                    pkp.w(strA, 1);
                } else if (iM49293z != 525) {
                    String strZ = p6m.z(r8qVar.m49293z(), compatBaseActivity);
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
                            m59831invoke();
                            return Unit.z;
                        }

                        /* renamed from: invoke, reason: collision with other method in class */
                        public final void m59831invoke() {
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
            TextView textView = binding.f47676f;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTryOtherMethod");
            textView.setVisibility(8);
        } else {
            TextView textView2 = binding.f47676f;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvTryOtherMethod");
            textView2.setVisibility(0);
        }
        CommonLoadingViewV4 commonLoadingViewV4 = binding.f47681y;
        Intrinsics.checkNotNullExpressionValue(commonLoadingViewV4, "btnOther");
        commonLoadingViewV4.setVisibility(getParams().isInOtherPage() ? 8 : 0);
        ImageView imageView = binding.f47678v;
        Intrinsics.checkNotNullExpressionValue(imageView, "ivClose");
        imageView.setOnClickListener(new ViewOnClickListenerC12591y(imageView, 1200L, this));
        CommonLoadingViewV4 commonLoadingViewV42 = binding.f47680x;
        Intrinsics.checkNotNullExpressionValue(commonLoadingViewV42, "btnSend");
        commonLoadingViewV42.setOnClickListener(new ViewOnClickListenerC12590x(commonLoadingViewV42, 1200L, this));
        ConstraintLayout constraintLayout = binding.f47679w;
        Intrinsics.checkNotNullExpressionValue(constraintLayout, "btnSent");
        constraintLayout.setOnClickListener(new ViewOnClickListenerC12589w(constraintLayout, 1200L, this));
        CommonLoadingViewV4 commonLoadingViewV43 = binding.f47681y;
        Intrinsics.checkNotNullExpressionValue(commonLoadingViewV43, "btnOther");
        commonLoadingViewV43.setOnClickListener(new ViewOnClickListenerC12588v(commonLoadingViewV43, 1200L, this));
        TextView textView3 = binding.f47676f;
        Intrinsics.checkNotNullExpressionValue(textView3, "tvTryOtherMethod");
        textView3.setOnClickListener(new ViewOnClickListenerC12587u(textView3, 1200L, this));
        switchState$default(this, null, 1, null);
    }

    private final void initWindow() {
        int i = Build.VERSION.SDK_INT;
        View decorView = this.mWindow.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        this.mWindow.addFlags(ViewTypeContract.ITEM_VIEW_TYPE_FOOTER);
        this.mWindow.setStatusBarColor(0);
        this.mWindow.setNavigationBarColor(oqh.z(2131101555));
        if (i >= 29) {
            this.mWindow.setNavigationBarContrastEnforced(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void sendSms(q8q q8qVar) {
        try {
            Uri uri = Uri.parse("smsto:" + q8qVar.m48678y());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            hrp.u(TAG, "sendSms " + q8qVar.m48678y() + ", body: " + q8qVar.m48677x());
            Intent intent = new Intent("android.intent.action.SENDTO", uri);
            intent.putExtra("sms_body", String.valueOf(q8qVar.m48677x()));
            FragmentActivity activity = getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
            this.isOnceGotoSms = true;
        } catch (Throwable th) {
            hrp.x(TAG, "send sms:" + q8qVar.m48678y() + ", body: " + q8qVar.m48677x() + "," + th);
            this.isOnceGotoSms = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void switchState(UplinkSmsSendDialogState uplinkSmsSendDialogState) {
        getParams().setUplinkState(uplinkSmsSendDialogState);
        UplinkSmsSendDialogState uplinkState = getParams().getUplinkState();
        if (uplinkState instanceof UplinkSmsSendDialogState.SEND) {
            CommonLoadingViewV4 commonLoadingViewV4 = getBinding().f47680x;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV4, "btnSend");
            commonLoadingViewV4.setVisibility(0);
            getBinding().f47680x.setMainText(oqh.a(2131894197, new Object[0]));
            ConstraintLayout constraintLayout = getBinding().f47679w;
            Intrinsics.checkNotNullExpressionValue(constraintLayout, "btnSent");
            constraintLayout.setVisibility(8);
            CommonLoadingViewV4 commonLoadingViewV42 = getBinding().f47681y;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV42, "btnOther");
            commonLoadingViewV42.setVisibility(0);
            TextView textView = getBinding().f47675d;
            Intrinsics.checkNotNullExpressionValue(textView, "tvTitle");
            textView.setVisibility(8);
            getBinding().f47674c.setText(oqh.a(2131894195, new Object[0]));
            TextView textView2 = getBinding().f47673b;
            Intrinsics.checkNotNullExpressionValue(textView2, "tvHint");
            textView2.setVisibility(0);
        } else if (uplinkState instanceof UplinkSmsSendDialogState.SENT) {
            CommonLoadingViewV4 commonLoadingViewV43 = getBinding().f47680x;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV43, "btnSend");
            commonLoadingViewV43.setVisibility(8);
            ConstraintLayout constraintLayout2 = getBinding().f47679w;
            Intrinsics.checkNotNullExpressionValue(constraintLayout2, "btnSent");
            constraintLayout2.setVisibility(0);
            CommonLoadingViewV4 commonLoadingViewV44 = getBinding().f47681y;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV44, "btnOther");
            commonLoadingViewV44.setVisibility(0);
            TextView textView3 = getBinding().f47675d;
            Intrinsics.checkNotNullExpressionValue(textView3, "tvTitle");
            textView3.setVisibility(8);
            getBinding().f47674c.setText(oqh.a(2131894195, new Object[0]));
            TextView textView4 = getBinding().f47673b;
            Intrinsics.checkNotNullExpressionValue(textView4, "tvHint");
            textView4.setVisibility(0);
        } else if (uplinkState instanceof UplinkSmsSendDialogState.FAILED) {
            CommonLoadingViewV4 commonLoadingViewV45 = getBinding().f47680x;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV45, "btnSend");
            commonLoadingViewV45.setVisibility(0);
            getBinding().f47680x.setMainText(oqh.a(2131894199, new Object[0]));
            ConstraintLayout constraintLayout3 = getBinding().f47679w;
            Intrinsics.checkNotNullExpressionValue(constraintLayout3, "btnSent");
            constraintLayout3.setVisibility(8);
            CommonLoadingViewV4 commonLoadingViewV46 = getBinding().f47681y;
            Intrinsics.checkNotNullExpressionValue(commonLoadingViewV46, "btnOther");
            commonLoadingViewV46.setVisibility(!getParams().isInOtherPage() ? 0 : 8);
            TextView textView5 = getBinding().f47675d;
            Intrinsics.checkNotNullExpressionValue(textView5, "tvTitle");
            textView5.setVisibility(8);
            UplinkSmsSendDialogState.FAILED uplinkState2 = getParams().getUplinkState();
            UplinkSmsSendDialogState.FAILED failed = uplinkState2 instanceof UplinkSmsSendDialogState.FAILED ? uplinkState2 : null;
            int code = failed != null ? failed.getCode() : 500;
            if (code != 500) {
                getBinding().f47674c.setText(p6m.z(code, getContext()));
            } else {
                getBinding().f47674c.setText(oqh.a(2131894207, new Object[0]));
            }
            TextView textView6 = getBinding().f47673b;
            Intrinsics.checkNotNullExpressionValue(textView6, "tvHint");
            textView6.setVisibility(8);
        }
        getBinding().f47677u.invalidate();
    }

    static /* synthetic */ void switchState$default(UplinkSmsSendDialog uplinkSmsSendDialog, UplinkSmsSendDialogState uplinkSmsSendDialogState, int i, Object obj) {
        if ((i & 1) != 0) {
            uplinkSmsSendDialogState = uplinkSmsSendDialog.getParams().getUplinkState();
        }
        uplinkSmsSendDialog.switchState(uplinkSmsSendDialogState);
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    @NotNull
    protected bgr binding() {
        kod kodVarInflate = kod.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(kodVarInflate, "inflate(...)");
        ConstraintLayout constraintLayout = kodVarInflate.f47677u;
        g96 g96Var = new g96();
        g96Var.d(zl5.x(20));
        g96Var.f(oqh.z(2131101579));
        constraintLayout.setBackground(g96Var.w());
        g96 g96Var2 = new g96();
        float f = 22;
        g96Var2.d(zl5.x(f));
        g96Var2.f(oqh.z(2131099884));
        g96Var2.b(oqh.z(2131099888));
        kodVarInflate.f47680x.setBackground(g96Var2.w());
        g96 g96Var3 = new g96();
        g96Var3.d(zl5.x(f));
        g96Var3.f(oqh.z(2131099884));
        g96Var3.b(oqh.z(2131099888));
        kodVarInflate.f47679w.setBackground(g96Var3.w());
        g96 g96Var4 = new g96();
        g96Var4.d(zl5.x(f));
        g96Var4.h(zl5.x(1), oqh.z(2131100510));
        g96Var4.c(oqh.z(2131100514));
        kodVarInflate.f47681y.setBackground(g96Var4.w());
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public boolean getCanceledOnTouchOutside() {
        return false;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public int getDialogHeight() {
        return -2;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public int getDialogWidth() {
        int i = DisplayUtilsKt.y;
        return c8m.u().widthPixels - zl5.x(64);
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    protected float getDimAnount() {
        return 0.3f;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public int getGravity() {
        return 17;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public void onResume() {
        super.onResume();
        if (this.isOnceGotoSms) {
            this.isOnceGotoSms = false;
            enf.y().w(UserVerificationMethods.USER_VERIFY_NONE);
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public void show(@Nullable CompatBaseActivity<?> compatBaseActivity) {
        hrp.u(TAG, "show");
        super.show(compatBaseActivity);
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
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
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.p012ss.android.ttvecamera.TECameraResult;
import com.p012ss.android.ugc.tools.view.widget.adapter.ViewTypeContract;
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
import sg.bigo.uplinksms.AbstractC12617y;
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
/* loaded from: /tmp/dex1/classes19.dex */
public final class UplinkSmsVerifyDialog extends LiveBaseDialog {

    @NotNull
    public static final C12602z Companion = new C12602z(null);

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
    public static final class C12601y implements o7b {
        C12601y() {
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
        public final void m36922w() throws RemoteException {
            UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
            if (uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.OPERATION_LOGIN_PIN_CODE || uplinkSmsVerifyDialog.getParams().getSendParams().getOpType() == LoginOperationType.SECURITY_VERIFY_BY_CODE) {
                uplinkSmsVerifyDialog.doLoginForward();
            }
        }
    }

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$z */
    public static final class C12602z {
        public C12602z(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @NotNull
        /* renamed from: z */
        public static void m36923z(@NotNull Activity activity, @NotNull UplinkSmsVerifyData uplinkSmsVerifyData) {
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
        d6n.x(getContext(), iA, new C12601y());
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
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImplZ = new q(this, new C12608d()).z(UplinkSmsVerifyViewModelImpl.class);
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = uplinkSmsVerifyViewModelImplZ;
            uplinkSmsVerifyViewModelImpl.getClass();
            Intrinsics.checkNotNullParameter(params, "<set-?>");
            uplinkSmsVerifyViewModelImpl.f36086y = params;
            setUplinkSmsVerifyViewModel(uplinkSmsVerifyViewModelImplZ);
        } else {
            FragmentActivity activity = getActivity();
            if (activity == null) {
                dismissAllowingStateLoss();
            } else {
                UplinkSmsVerifyData params2 = getParams();
                Intrinsics.checkNotNullParameter(activity, "viewModelStoreOwner");
                Intrinsics.checkNotNullParameter(params2, "params");
                UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImplZ2 = new q(activity, new C12608d()).z(UplinkSmsVerifyViewModelImpl.class);
                UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl2 = uplinkSmsVerifyViewModelImplZ2;
                uplinkSmsVerifyViewModelImpl2.getClass();
                Intrinsics.checkNotNullParameter(params2, "<set-?>");
                uplinkSmsVerifyViewModelImpl2.f36086y = params2;
                setUplinkSmsVerifyViewModel(uplinkSmsVerifyViewModelImplZ2);
            }
        }
        getUplinkSmsVerifyViewModel().mo36927Pi().w(this, new Function1<p8q, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.1

            /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$initVM$1$z */
            public /* synthetic */ class z {

                /* renamed from: z */
                public static final /* synthetic */ int[] f36074z;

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
                    f36074z = iArr;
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
                    enfVarY.o("sms_check_time", String.valueOf(System.currentTimeMillis() - p8qVar.m47928z()));
                    enfVarY.w(495);
                } else {
                    enf enfVarY2 = enf.y();
                    enfVarY2.o("sms_check_time", String.valueOf(System.currentTimeMillis() - p8qVar.m47928z()));
                    enfVarY2.w(488);
                }
                int i2 = z.f36074z[UplinkSmsVerifyDialog.this.getParams().getSendParams().getOpType().ordinal()];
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
        getUplinkSmsVerifyViewModel().mo36939m9().w(this, new Function1<o8q, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.2

            /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyDialog$initVM$2$z */
            public static final class z implements AccountDeletingDialog.y {

                /* renamed from: z */
                final /* synthetic */ UplinkSmsVerifyDialog f36075z;

                z(UplinkSmsVerifyDialog uplinkSmsVerifyDialog) {
                    this.f36075z = uplinkSmsVerifyDialog;
                }

                /* renamed from: z */
                public final void m36921z() {
                    this.f36075z.getUplinkSmsVerifyViewModel().e9(new AbstractC12617y.w((short) 64));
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
                hrp.u(UplinkSmsVerifyDialog.TAG, ": checkPinFailed code:" + o8qVar.m47187z() + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR);
                UplinkSmsVerifyDialog.this.setLastCheckPinFailedCode(o8qVar.m47187z());
                if (o8qVar.m47187z() == 521 || o8qVar.m47187z() == 524 || o8qVar.m47187z() == 2 || o8qVar.m47187z() == 5 || o8qVar.m47187z() == 13 || o8qVar.m47187z() == 11) {
                    return;
                }
                UplinkSmsVerifyDialog.this.reportCheckFailed(o8qVar.m47187z(), o8qVar.m47185x());
                int iM47187z = o8qVar.m47187z();
                if (iM47187z == 409) {
                    String strA = oqh.a(2131893114, new Object[0]);
                    CompatBaseActivity activity2 = UplinkSmsVerifyDialog.this.getActivity();
                    CompatBaseActivity compatBaseActivity = activity2 instanceof CompatBaseActivity ? activity2 : null;
                    if (compatBaseActivity != null) {
                        compatBaseActivity.Ui(0, strA, (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                    }
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    return;
                }
                if (iM47187z == 426) {
                    FragmentActivity activity3 = UplinkSmsVerifyDialog.this.getActivity();
                    if (activity3 == null || (supportFragmentManager = activity3.getSupportFragmentManager()) == null) {
                        return;
                    }
                    UplinkSmsVerifyDialog uplinkSmsVerifyDialog = UplinkSmsVerifyDialog.this;
                    AccountDeletingDialog.z zVar = AccountDeletingDialog.Companion;
                    String strM47186y = o8qVar.m47186y();
                    z zVar2 = new z(uplinkSmsVerifyDialog);
                    zVar.getClass();
                    AccountDeletingDialog.z.z(supportFragmentManager, strM47186y, "1", zVar2);
                    return;
                }
                if (iM47187z == 465) {
                    LoginCommonErrorDialogKt.z(UplinkSmsVerifyDialog.this.getActivity(), c8m.d(2131890654));
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    return;
                }
                if (iM47187z == 466) {
                    LoginCommonErrorDialogKt.z(UplinkSmsVerifyDialog.this.getActivity(), c8m.d(2131890653));
                    UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
                    return;
                }
                FragmentActivity activity4 = UplinkSmsVerifyDialog.this.getActivity();
                if (activity4 != null) {
                    UplinkSmsVerifyDialog uplinkSmsVerifyDialog2 = UplinkSmsVerifyDialog.this;
                    UplinkSmsSendParams uplinkSmsSendParamsCopy$default = UplinkSmsSendParams.copy$default(uplinkSmsVerifyDialog2.getParams().getSendParams(), (UplinkSmsSendDialogSource) null, (UplinkSmsSendDialogState) null, (PhoneVerifyParams) null, 7, (Object) null);
                    uplinkSmsSendParamsCopy$default.setUplinkState(new UplinkSmsSendDialogState.FAILED(o8qVar.m47187z()));
                    UplinkSmsSendDialog.Companion.getClass();
                    UplinkSmsSendDialog.C12592z.m36917z(activity4, uplinkSmsSendParamsCopy$default);
                    uplinkSmsVerifyDialog2.dismissAllowingStateLoss();
                }
            }
        });
        getUplinkSmsVerifyViewModel().mo36940x1().w(this, new Function1<String, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.3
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
        getUplinkSmsVerifyViewModel().mo36938k9().w(this, new Function1<gxl, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.4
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
        getUplinkSmsVerifyViewModel().mo36931dc().w(this, new Function1<lw3, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.5
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((lw3) obj);
                return Unit.z;
            }

            public final void invoke(@NotNull lw3 lw3Var) {
                Intrinsics.checkNotNullParameter(lw3Var, "data");
                if (!lw3Var.m45793z()) {
                    FragmentActivity activity2 = UplinkSmsVerifyDialog.this.getActivity();
                    if (activity2 != null) {
                        UplinkSmsSendParams uplinkSmsSendParamsCopy$default = UplinkSmsSendParams.copy$default(UplinkSmsVerifyDialog.this.getParams().getSendParams(), (UplinkSmsSendDialogSource) null, (UplinkSmsSendDialogState) null, (PhoneVerifyParams) null, 7, (Object) null);
                        uplinkSmsSendParamsCopy$default.setUplinkState(new UplinkSmsSendDialogState.FAILED(0, 1, (DefaultConstructorMarker) null));
                        UplinkSmsSendDialog.Companion.getClass();
                        UplinkSmsSendDialog.C12592z.m36917z(activity2, uplinkSmsSendParamsCopy$default);
                    }
                    UplinkSmsVerifyDialog.reportCheckFailed$default(UplinkSmsVerifyDialog.this, 0, lw3Var.m45792y(), 1, null);
                }
                UplinkSmsVerifyDialog.this.dismissAllowingStateLoss();
            }
        });
        getUplinkSmsVerifyViewModel().mo36926Fd().w(this, new Function1<Integer, Unit>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyDialog.initVM.6
            {
                super(1);
            }

            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke(((Number) obj).intValue());
                return Unit.z;
            }

            public final void invoke(int i) {
                UplinkSmsVerifyDialog.this.getBinding().f48660w.setText(oqh.a(2131894211, new Object[]{Integer.valueOf(i)}));
            }
        });
    }

    private final void initView() throws Resources.NotFoundException {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), 1845559296);
        Intrinsics.checkNotNull(animationLoadAnimation, "null cannot be cast to non-null type android.view.animation.RotateAnimation");
        getBinding().f48661x.startAnimation((RotateAnimation) animationLoadAnimation);
    }

    private final void initWindow() {
        int i = Build.VERSION.SDK_INT;
        View decorView = this.mWindow.getDecorView();
        Intrinsics.checkNotNullExpressionValue(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        this.mWindow.addFlags(ViewTypeContract.ITEM_VIEW_TYPE_FOOTER);
        this.mWindow.setStatusBarColor(0);
        this.mWindow.setNavigationBarColor(oqh.z(2131101555));
        if (i >= 29) {
            this.mWindow.setNavigationBarContrastEnforced(false);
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
        wf3 wf3VarC = AccountSwitcher.c(gxlVar.m42404z(), -2, compatBaseActivity, gxlVar.m42403y());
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
                UplinkSmsVerifyDialog.this.onOpFailed(gxlVar.m42404z());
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    @NotNull
    protected bgr binding() {
        lod lodVarInflate = lod.inflate(LayoutInflater.from(getContext()));
        Intrinsics.checkNotNullExpressionValue(lodVarInflate, "inflate(...)");
        ConstraintLayout constraintLayout = lodVarInflate.f48662y;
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public boolean getCanceledOnTouchOutside() {
        return false;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public int getDialogHeight() {
        return -2;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public int getDialogWidth() {
        int i = DisplayUtilsKt.y;
        return c8m.u().widthPixels - zl5.x(TECameraResult.Info.TET_CAMERA_SUPPORT_HDR);
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    protected float getDimAnount() {
        return 0.0f;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public int getGravity() {
        return 17;
    }

    public final int getLastCheckPinFailedCode() {
        return this.lastCheckPinFailedCode;
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    protected boolean onBackPress() {
        getUplinkSmsVerifyViewModel().e9(new AbstractC12617y.y());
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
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
        getUplinkSmsVerifyViewModel().e9(new AbstractC12617y.x());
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
            public final void m37791x(MaterialDialog materialDialog, DialogAction dialogAction) {
                UplinkSmsVerifyDialog.onOpFailed$lambda$6(this.f36639z, materialDialog, dialogAction);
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

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
    public void show(@Nullable CompatBaseActivity<?> compatBaseActivity) {
        super.show(compatBaseActivity);
    }

    @Override // sg.bigo.live.model.live.basedlg.LiveBaseDialog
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
/* loaded from: /tmp/dex1/classes19.dex */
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
        byte reportType = this.this$0.m36935gk().getSendParams().getPhoneVerifyParams().getReportType();
        if (reportType == 5 || reportType == 6) {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = this.this$0;
            hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinAndBindPhone param:" + uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundPhone());
            try {
                zm0.n(uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getServerPhoneNum(), (int) uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundCode(), uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getPhoneVerifyParams().getReportType(), new C12609e(uplinkSmsVerifyViewModelImpl, System.currentTimeMillis()));
            } catch (YYServiceUnboundException e) {
                hrp.w("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone error", e);
            }
        } else if (reportType == 8) {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl2 = this.this$0;
            uplinkSmsVerifyViewModelImpl2.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            int securityUid = uplinkSmsVerifyViewModelImpl2.m36935gk().getSendParams().getPhoneVerifyParams().getSecurityUid();
            byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl2.m36935gk().getInBoundCode()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            s23.u(securityUid, bytes, PinCodeType.UPLINK_SMS.getValue(), new C12610f(uplinkSmsVerifyViewModelImpl2, jCurrentTimeMillis));
        } else {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl3 = this.this$0;
            short s2 = this.$extraFlag;
            hrp.u("UplinkSmsVerifyViewModelImpl", "handleVerifyPincode param:" + uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams() + ", inBoundCode:" + uplinkSmsVerifyViewModelImpl3.m36935gk().getInBoundCode() + ", inBoundPhone:" + uplinkSmsVerifyViewModelImpl3.m36935gk().getInBoundPhone());
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            boolean z = uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
            long serverPhoneNum = uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams().getServerPhoneNum();
            byte[] bytes2 = String.valueOf(uplinkSmsVerifyViewModelImpl3.m36935gk().getInBoundCode()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            s23.v(serverPhoneNum, bytes2, uplinkSmsVerifyViewModelImpl3.m36935gk().getSendParams().getPhoneVerifyParams().getReportType(), s2, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C12611g(uplinkSmsVerifyViewModelImpl3, jCurrentTimeMillis2));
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
import sg.bigo.uplinksms.AbstractC12617y;
import sg.bigo.uplinksms.C12607c;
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

/* loaded from: /tmp/dex1/classes19.dex */
final class UplinkSmsVerifyViewModelImpl extends xmn<d9q> implements d9q {

    /* renamed from: b */
    @NotNull
    private final sg.bigo.arch.mvvm.w<lw3> f36077b;

    /* renamed from: c */
    @NotNull
    private final sg.bigo.arch.mvvm.w<Integer> f36078c;

    /* renamed from: d */
    @NotNull
    private final kqd f36079d;

    /* renamed from: f */
    @Nullable
    private h0 f36080f;

    /* renamed from: g */
    @NotNull
    private final C12603y f36081g;

    /* renamed from: u */
    @NotNull
    private final sg.bigo.arch.mvvm.w<gxl> f36082u;

    /* renamed from: v */
    @NotNull
    private final sg.bigo.arch.mvvm.w<o8q> f36083v;

    /* renamed from: w */
    @NotNull
    private final sg.bigo.arch.mvvm.w<p8q> f36084w;

    /* renamed from: x */
    @NotNull
    private final sg.bigo.arch.mvvm.w<String> f36085x;

    /* renamed from: y */
    public UplinkSmsVerifyData f36086y;

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$y */
    public static final class C12603y implements C12607c.y {

        /* renamed from: z */
        private long f36088z = System.currentTimeMillis();

        C12603y() {
        }

        @Override // sg.bigo.uplinksms.C12607c.y
        public final void onFinish(boolean z) {
            hrp.u("UplinkSmsVerifyViewModelImpl", "sendTimerListener onFinish finishByUser:" + z);
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = UplinkSmsVerifyViewModelImpl.this;
            uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m36933ek(), new lw3(z, this.f36088z));
            uplinkSmsVerifyViewModelImpl.m36932dk().w();
            if (z) {
                uplinkSmsVerifyViewModelImpl.m36937ik();
            }
        }

        @Override // sg.bigo.uplinksms.C12607c.y
        public final void onRemainTime(int i) {
            UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl = UplinkSmsVerifyViewModelImpl.this;
            uplinkSmsVerifyViewModelImpl.emit(uplinkSmsVerifyViewModelImpl.m36934fk(), Integer.valueOf(i));
            if ((i + 1) % 5 == 0) {
                uplinkSmsVerifyViewModelImpl.e9(new AbstractC12617y.w((short) 0, 1, null));
            }
        }

        @Override // sg.bigo.uplinksms.C12607c.y
        public final void onStart() {
            this.f36088z = System.currentTimeMillis();
        }

        /* renamed from: z */
        public final long m36941z() {
            return this.f36088z;
        }
    }

    /* renamed from: sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$z */
    public static final class C12604z {
        public C12604z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C12604z(null);
    }

    public UplinkSmsVerifyViewModelImpl() {
        new sg.bigo.arch.mvvm.w();
        this.f36085x = new sg.bigo.arch.mvvm.w<>();
        this.f36084w = new sg.bigo.arch.mvvm.w<>();
        this.f36083v = new sg.bigo.arch.mvvm.w<>();
        this.f36082u = new sg.bigo.arch.mvvm.w<>();
        this.f36077b = new sg.bigo.arch.mvvm.w<>();
        this.f36078c = new sg.bigo.arch.mvvm.w<>();
        this.f36079d = kotlin.x.y(new Function0<C12607c>() { // from class: sg.bigo.uplinksms.UplinkSmsVerifyViewModelImpl$countDownTimer$2
            {
                super(0);
            }

            @NotNull
            public final C12607c invoke() {
                return new C12607c(this.this$0.m36935gk().getSendParams().getPhoneWithCountry());
            }
        });
        this.f36081g = new C12603y();
    }

    /* renamed from: ak */
    public static final void m36925ak(UplinkSmsVerifyViewModelImpl uplinkSmsVerifyViewModelImpl, long j) {
        uplinkSmsVerifyViewModelImpl.getClass();
        hrp.u("UplinkSmsVerifyViewModelImpl", "LoginBySmsActivity.rebindPhone");
        try {
            boolean z = uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getPhoneVerifyParams().getReportType() == 3;
            long serverPhoneNum = uplinkSmsVerifyViewModelImpl.m36935gk().getSendParams().getServerPhoneNum();
            byte[] bytes = String.valueOf(uplinkSmsVerifyViewModelImpl.m36935gk().getInBoundCode()).getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            s23.v(serverPhoneNum, bytes, (byte) 5, (short) 0, PinCodeType.UPLINK_SMS.getValue(), (byte) 0, 0, false, z, new C12612h(uplinkSmsVerifyViewModelImpl, j));
        } catch (YYServiceUnboundException e) {
            hrp.w("UplinkSmsVerifyViewModelImpl", "regetCookie error", e);
        }
    }

    @Override // video.like.d9q
    /* renamed from: Fd */
    public final sg.bigo.arch.mvvm.w mo36926Fd() {
        return this.f36078c;
    }

    @Override // video.like.d9q
    /* renamed from: Pi */
    public final sg.bigo.arch.mvvm.w mo36927Pi() {
        return this.f36084w;
    }

    /* renamed from: Xj */
    public final void m36928Xj(@NotNull lh lhVar) {
        Intrinsics.checkNotNullParameter(lhVar, "action");
        if (!(lhVar instanceof AbstractC12617y.w)) {
            if (lhVar instanceof AbstractC12617y.x) {
                m36932dk().m36947d(this.f36081g);
                m36932dk().m36948e();
                return;
            } else {
                if (lhVar instanceof AbstractC12617y.y) {
                    m36932dk().w();
                    m36937ik();
                    return;
                }
                return;
            }
        }
        short sM36980y = ((AbstractC12617y.w) lhVar).m36980y();
        hrp.u("UplinkSmsVerifyViewModelImpl", "checkPinCode opType:" + m36935gk().getSendParams().getPhoneVerifyParams().getOpType() + ", businessType:" + ((int) m36935gk().getSendParams().getPhoneVerifyParams().getReportType()));
        JobSupport jobSupport = this.f36080f;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        this.f36080f = kotlinx.coroutines.a.x(getViewModelScope(), (CoroutineContext) null, (CoroutineStart) null, new UplinkSmsVerifyViewModelImpl$checkPinCode$1(this, sM36980y, null), 3);
    }

    @NotNull
    /* renamed from: bk */
    public final sg.bigo.arch.mvvm.w<o8q> m36929bk() {
        return this.f36083v;
    }

    @NotNull
    /* renamed from: ck */
    public final sg.bigo.arch.mvvm.w<p8q> m36930ck() {
        return this.f36084w;
    }

    @Override // video.like.d9q
    /* renamed from: dc */
    public final sg.bigo.arch.mvvm.w mo36931dc() {
        return this.f36077b;
    }

    @NotNull
    /* renamed from: dk */
    public final C12607c m36932dk() {
        return (C12607c) this.f36079d.getValue();
    }

    @NotNull
    /* renamed from: ek */
    public final sg.bigo.arch.mvvm.w<lw3> m36933ek() {
        return this.f36077b;
    }

    @NotNull
    /* renamed from: fk */
    public final sg.bigo.arch.mvvm.w<Integer> m36934fk() {
        return this.f36078c;
    }

    @NotNull
    /* renamed from: gk */
    public final UplinkSmsVerifyData m36935gk() {
        UplinkSmsVerifyData uplinkSmsVerifyData = this.f36086y;
        if (uplinkSmsVerifyData != null) {
            return uplinkSmsVerifyData;
        }
        Intrinsics.throwUninitializedPropertyAccessException("params");
        return null;
    }

    @NotNull
    /* renamed from: hk */
    public final sg.bigo.arch.mvvm.w<gxl> m36936hk() {
        return this.f36082u;
    }

    /* renamed from: ik */
    public final void m36937ik() {
        boolean zIsInOtherPage = m36935gk().getSendParams().isInOtherPage();
        C12603y c12603y = this.f36081g;
        if (zIsInOtherPage) {
            enf enfVarY = enf.y();
            enfVarY.o("sms_check_time", String.valueOf(System.currentTimeMillis() - c12603y.m36941z()));
            enfVarY.w(513);
        } else {
            enf enfVarY2 = enf.y();
            enfVarY2.o("sms_check_time", String.valueOf(System.currentTimeMillis() - c12603y.m36941z()));
            enfVarY2.w(511);
        }
    }

    @Override // video.like.d9q
    /* renamed from: k9 */
    public final sg.bigo.arch.mvvm.w mo36938k9() {
        return this.f36082u;
    }

    @Override // video.like.d9q
    /* renamed from: m9 */
    public final sg.bigo.arch.mvvm.w mo36939m9() {
        return this.f36083v;
    }

    @Override // video.like.d9q
    /* renamed from: x1 */
    public final sg.bigo.arch.mvvm.w mo36940x1() {
        return this.f36085x;
    }
}

~~~

## video/like/axl.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex1/classes28.dex */
public final class axl {

    /* renamed from: z */
    private final int f37235z;

    public axl(int i) {
        this.f37235z = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof axl) && this.f37235z == ((axl) obj).f37235z;
    }

    public final int hashCode() {
        return this.f37235z;
    }

    @NotNull
    public final String toString() {
        return "RegCheckPinCodeFailedData(reason=" + this.f37235z + ")";
    }

    /* renamed from: z */
    public final int m38203z() {
        return this.f37235z;
    }
}

~~~

## video/like/b39.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex1/classes28.dex */
public final class b39 {

    /* renamed from: y */
    private final boolean f37417y;

    /* renamed from: z */
    private final int f37418z;

    public b39(int i, boolean z) {
        this.f37418z = i;
        this.f37417y = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b39)) {
            return false;
        }
        b39 b39Var = (b39) obj;
        return this.f37418z == b39Var.f37418z && this.f37417y == b39Var.f37417y;
    }

    public final int hashCode() {
        return (this.f37418z * 31) + (this.f37417y ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        return "GetSmsPinCodeFailedData(reason=" + this.f37418z + ", finishWhenFailed=" + this.f37417y + ")";
    }

    /* renamed from: y */
    public final int m38357y() {
        return this.f37418z;
    }

    /* renamed from: z */
    public final boolean m38358z() {
        return this.f37417y;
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

/* loaded from: /tmp/dex1/classes28.dex */
public final class bxl {

    /* renamed from: w */
    @Nullable
    private final PhoneCallLogData f38293w;

    /* renamed from: x */
    @Nullable
    private final byte[] f38294x;

    /* renamed from: y */
    @Nullable
    private final byte[] f38295y;

    /* renamed from: z */
    @NotNull
    private final String f38296z;

    public bxl(@NotNull String str, @Nullable byte[] bArr, @Nullable byte[] bArr2, @Nullable PhoneCallLogData phoneCallLogData) {
        Intrinsics.checkNotNullParameter(str, "pinCodeStr");
        this.f38296z = str;
        this.f38295y = bArr;
        this.f38294x = bArr2;
        this.f38293w = phoneCallLogData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bxl)) {
            return false;
        }
        bxl bxlVar = (bxl) obj;
        return Intrinsics.areEqual(this.f38296z, bxlVar.f38296z) && Intrinsics.areEqual(this.f38295y, bxlVar.f38295y) && Intrinsics.areEqual(this.f38294x, bxlVar.f38294x) && Intrinsics.areEqual(this.f38293w, bxlVar.f38293w);
    }

    public final int hashCode() {
        int iHashCode = this.f38296z.hashCode() * 31;
        byte[] bArr = this.f38295y;
        int iHashCode2 = (iHashCode + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.f38294x;
        int iHashCode3 = (iHashCode2 + (bArr2 == null ? 0 : Arrays.hashCode(bArr2))) * 31;
        PhoneCallLogData phoneCallLogData = this.f38293w;
        return iHashCode3 + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "RegCheckPinCodeSucceedData(pinCodeStr=" + this.f38296z + ", cookie=" + Arrays.toString(this.f38295y) + ", salt=" + Arrays.toString(this.f38294x) + ", callLog=" + this.f38293w + ")";
    }

    @Nullable
    /* renamed from: w */
    public final byte[] m38982w() {
        return this.f38294x;
    }

    @NotNull
    /* renamed from: x */
    public final String m38983x() {
        return this.f38296z;
    }

    @Nullable
    /* renamed from: y */
    public final byte[] m38984y() {
        return this.f38295y;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m38985z() {
        return this.f38293w;
    }
}

~~~

## video/like/chi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class chi implements k5b {

    /* renamed from: f */
    @NotNull
    public static final C12917z f38832f = new C12917z(null);

    /* renamed from: g */
    private static int f38833g = 1058068;

    /* renamed from: c */
    private int f38835c;

    /* renamed from: u */
    private byte f38837u;

    /* renamed from: v */
    private byte f38838v;

    /* renamed from: w */
    private byte f38839w;

    /* renamed from: y */
    private int f38841y;

    /* renamed from: z */
    @Nullable
    private String f38842z = "";

    /* renamed from: x */
    @Nullable
    private String f38840x = "";

    /* renamed from: b */
    @NotNull
    private t13 f38834b = new t13();

    /* renamed from: d */
    @NotNull
    private bd0 f38836d = new bd0();

    /* renamed from: video.like.chi$z */
    public static final class C12917z {
        public C12917z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m39322a(byte b) {
        this.f38839w = b;
    }

    /* renamed from: b */
    public final void m39323b(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f38834b = t13Var;
    }

    /* renamed from: c */
    public final void m39324c(int i) {
        this.f38835c = i;
    }

    /* renamed from: d */
    public final void m39325d(@Nullable String str) {
        this.f38842z = str;
    }

    /* renamed from: e */
    public final void m39326e(byte b) {
        this.f38837u = b;
    }

    /* renamed from: f */
    public final void m39327f(byte b) {
        this.f38838v = b;
    }

    /* renamed from: g */
    public final void m39328g(@Nullable String str) {
        this.f38840x = str;
    }

    /* renamed from: h */
    public final void m39329h(int i) {
        this.f38841y = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        h1l.b(this.f38842z, byteBuffer);
        byteBuffer.putInt(this.f38841y);
        h1l.b(this.f38840x, byteBuffer);
        byteBuffer.put(this.f38839w);
        byteBuffer.put(this.f38838v);
        byteBuffer.put(this.f38837u);
        this.f38834b.marshall(byteBuffer);
        byteBuffer.putInt(this.f38835c);
        this.f38836d.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f38841y;
    }

    public final void setSeq(int i) {
        this.f38841y = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f38842z) + 4 + h1l.z(this.f38840x) + 3;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f38834b;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4 + IProtocolCompat32.z.z(this.f38836d, true);
    }

    @NotNull
    public final String toString() {
        String str = this.f38842z;
        int i = this.f38841y;
        String str2 = this.f38840x;
        byte b = this.f38839w;
        byte b2 = this.f38838v;
        byte b3 = this.f38837u;
        return " PCS_64CheckEmailPinCodeReq{email=" + str + ",seqId=" + i + ",pinCode=" + str2 + ",businesstype=" + ((int) b) + ",needSalt=" + ((int) b2) + ",linkedStep=" + ((int) b3) + ",clientInfo=" + this.f38834b + ",clientVersionCode=" + this.f38835c + ",antibanClient=" + this.f38836d + "}";
    }

    /* renamed from: u */
    public final void m39330u(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f38836d = bd0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f38842z = b1l.z(byteBuffer);
            this.f38841y = byteBuffer.getInt();
            this.f38840x = b1l.z(byteBuffer);
            this.f38839w = byteBuffer.get();
            this.f38838v = byteBuffer.get();
            this.f38837u = byteBuffer.get();
            this.f38834b.unmarshall(byteBuffer);
            this.f38835c = byteBuffer.getInt();
            this.f38836d.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f38833g;
    }
}

~~~

## video/like/dhi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class dhi implements k5b {

    /* renamed from: u */
    private static int f39724u;

    /* renamed from: w */
    @Nullable
    private byte[] f39726w;

    /* renamed from: y */
    private int f39728y;

    /* renamed from: z */
    private int f39729z;

    /* renamed from: x */
    @Nullable
    private String f39727x = "";

    /* renamed from: v */
    @NotNull
    private id0 f39725v = new id0();

    /* renamed from: video.like.dhi$z */
    public static final class C13023z {
        public C13023z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13023z(null);
        f39724u = 1058324;
    }

    /* renamed from: a */
    public final int m39996a() {
        return this.f39729z;
    }

    @Nullable
    /* renamed from: b */
    public final byte[] m39997b() {
        return this.f39726w;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f39729z);
        byteBuffer.putInt(this.f39728y);
        h1l.b(this.f39727x, byteBuffer);
        h1l.c(this.f39726w, byteBuffer);
        this.f39725v.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f39728y;
    }

    public final void setSeq(int i) {
        this.f39728y = i;
    }

    public final int size() {
        int iZ = 8 + h1l.z(this.f39727x) + h1l.w(this.f39726w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        id0 id0Var = this.f39725v;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(id0Var, true);
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckEmailPinCodeRes{resCode=" + this.f39729z + ",seqId=" + this.f39728y + ",pincodeCookie=" + this.f39727x + ",salt=" + this.f39726w + ",antibanServer=" + this.f39725v;
    }

    @Nullable
    /* renamed from: u */
    public final String m39998u() {
        return this.f39727x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39729z = byteBuffer.getInt();
            this.f39728y = byteBuffer.getInt();
            this.f39727x = b1l.z(byteBuffer);
            this.f39726w = h1l.k(byteBuffer);
            this.f39725v.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f39724u;
    }

    @NotNull
    /* renamed from: x */
    public final id0 m39999x() {
        return this.f39725v;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class dtd extends xtd {

    /* renamed from: f */
    @Nullable
    private final fda f40114f;

    /* renamed from: g */
    @Nullable
    private final String f40115g;

    /* renamed from: h */
    private final byte f40116h;

    /* renamed from: video.like.dtd$y */
    public static final class C13054y extends t4m<lhi> {
        C13054y() {
        }

        public void onResponse(@Nullable lhi lhiVar) {
            dtd dtdVar = dtd.this;
            int i = kh1.d;
            dtdVar.c(lhiVar);
            dtd.this.m40186g(lhiVar);
        }

        public void onTimeout() {
            dtd dtdVar = dtd.this;
            int i = kh1.d;
            dtdVar.b((byte) 1, true);
        }
    }

    /* renamed from: video.like.dtd$z */
    public static final class C13055z {
        public C13055z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13055z(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dtd(@NotNull String str, @NotNull Context context, @NotNull ira iraVar, @Nullable fda fdaVar, @Nullable String str2, byte b) {
        super(str, context, iraVar);
        Intrinsics.checkNotNullParameter(str, "sessionKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iraVar, "lbsManager");
        this.f40114f = fdaVar;
        this.f40115g = str2;
        this.f40116h = b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m40186g(lhi lhiVar) {
        if (lhiVar != null) {
            if (lhiVar.m45462x() == 200) {
                m40187h(0);
            } else {
                tjf.x("LbsGetMailPinCode", "LbsGetPinCode failed, resCode:" + lhiVar.m45462x());
                m40187h(lhiVar.m45462x());
            }
        }
        if (lhiVar == null) {
            m40188d();
        }
    }

    /* renamed from: h */
    private final void m40187h(int i) {
        fda fdaVar = this.f40114f;
        if (fdaVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("result_code", i);
            fdaVar.onResult(bundle);
        }
    }

    /* renamed from: d */
    public final void m40188d() {
        tjf.x("LbsGetMailPinCode", "LbsGetPinCode.onAllFailed");
        m40187h(13);
    }

    /* renamed from: e */
    public final void m40189e() {
    }

    @NotNull
    /* renamed from: u */
    public final k5b m40190u() {
        return new lhi();
    }

    @NotNull
    /* renamed from: w */
    public final k5b m40191w() {
        khi khiVar = new khi();
        khiVar.m44852d(Utils.k(gn0.w()));
        khiVar.m44851c(this.f40115g);
        khiVar.m44854u(this.f40116h);
        khiVar.m44849a(ysd.m54592y(false));
        khiVar.m44850b(fvj.a());
        khiVar.m44853e(((kh1) this).y.g());
        return khiVar;
    }

    /* renamed from: x */
    public final boolean m40192x(@Nullable Object obj) {
        return obj instanceof dtd;
    }

    /* renamed from: y */
    public final boolean m40193y(@Nullable k5b k5bVar) {
        if (!(k5bVar instanceof lhi)) {
            return false;
        }
        m40186g((lhi) k5bVar);
        return true;
    }

    /* renamed from: z */
    public final int m40194z() {
        k5b k5bVarM40191w = m40191w();
        q8n q8nVarK = q8n.k();
        khi.f47475b.getClass();
        khi khiVar = (khi) k5bVarM40191w;
        q8nVarK.R(khi.f47476c, khiVar.size(), ((kh1) this).w, true);
        ((kh1) this).y.x(k5bVarM40191w, new C13054y());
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
import com.p007o.zzz.imchat.chathistory.ChatHistoryFragment;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /tmp/dex1/classes13.dex */
public final class dwf implements awa {
    /* renamed from: w */
    public void m40268w(@NotNull Context context, @NotNull axf axfVar) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(axfVar, "params");
        von.y().getClass();
        g2c g2cVarZ = von.z("/mailLogin/mailLoginWithPwd");
        g2cVarZ.a("extra_email_address", axfVar.y());
        g2cVarZ.a("extra_country_code", axfVar.z());
        g2cVarZ.c(context);
    }

    /* renamed from: x */
    public void m40269x(@NotNull Context context, @NotNull wx1 wx1Var) {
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
    public void m40270y(@NotNull Context context, @NotNull pvq pvqVar) {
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
    public void m40271z(@NotNull Context context, @NotNull pvq pvqVar, int i) {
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

## video/like/e3e.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import android.view.View;
import android.widget.EditText;
import com.yy.iheima.login.PinCodeVerifyActivityV2;
import kotlin.jvm.internal.Intrinsics;
import sg.bigo.live.community.mediashare.topic.unitetopic.UniteTopicHeaderViewComp;
import sg.bigo.live.model.live.p035pk.line.views.LineVSBoard;

/* loaded from: /tmp/dex2/classes5.dex */
public final /* synthetic */ class e3e implements Runnable {

    /* renamed from: x */
    public final /* synthetic */ Object f40392x;

    /* renamed from: y */
    public final /* synthetic */ Object f40393y;

    /* renamed from: z */
    public final /* synthetic */ int f40394z;

    public /* synthetic */ e3e(int i, View view, Object obj) {
        this.f40394z = i;
        this.f40393y = obj;
        this.f40392x = view;
    }

    public /* synthetic */ e3e(UniteTopicHeaderViewComp uniteTopicHeaderViewComp, byte[] bArr) {
        this.f40394z = 2;
        this.f40392x = uniteTopicHeaderViewComp;
        this.f40393y = bArr;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b;
        Object obj = this.f40393y;
        Object obj2 = this.f40392x;
        switch (this.f40394z) {
            case 0:
                byte[] bArr = (byte[]) obj;
                Intrinsics.checkNotNullParameter(bArr, "$relations");
                LineVSBoard lineVSBoard = (LineVSBoard) obj2;
                Intrinsics.checkNotNullParameter(lineVSBoard, "this$0");
                if (bArr.length != 0 && (b = bArr[0]) != 0 && b != 1) {
                    lineVSBoard.setFollowViewVisible(true);
                    break;
                } else {
                    lineVSBoard.setFollowViewVisible(false);
                    break;
                }
            case 1:
                int i = PinCodeVerifyActivityV2.Q0;
                PinCodeVerifyActivityV2 pinCodeVerifyActivityV2 = (PinCodeVerifyActivityV2) obj;
                pinCodeVerifyActivityV2.getWindow().getDecorView().post(new gq0(1, pinCodeVerifyActivityV2, (EditText) obj2));
                break;
            default:
                UniteTopicHeaderViewComp uniteTopicHeaderViewComp = (UniteTopicHeaderViewComp) obj2;
                Intrinsics.checkNotNullParameter(uniteTopicHeaderViewComp, "this$0");
                byte[] bArr2 = (byte[]) obj;
                uniteTopicHeaderViewComp.M0().x.v(bArr2 != null ? Byte.valueOf(bArr2[0]) : null);
                break;
        }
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class ekm implements jkm {

    /* renamed from: z */
    private ikm f40862z;

    /* renamed from: video.like.ekm$y */
    final class C13122y implements whr<View> {

        /* renamed from: z */
        private HashSet<String> f40863z;

        /* renamed from: z */
        public final HashSet<String> m40644z() {
            HashSet<String> hashSet = this.f40863z;
            if (hashSet != null) {
                return hashSet;
            }
            HashSet<String> hashSet2 = new HashSet<>();
            this.f40863z = hashSet2;
            return hashSet2;
        }
    }

    /* renamed from: video.like.ekm$z */
    final class C13123z implements uzb {

        /* renamed from: z */
        private HashSet<String> f40864z;

        public final Object create(String str) {
            return null;
        }

        /* renamed from: z */
        public final HashSet<String> m40645z() {
            HashSet<String> hashSet = this.f40864z;
            if (hashSet != null) {
                return hashSet;
            }
            HashSet<String> hashSet2 = new HashSet<>();
            this.f40864z = hashSet2;
            return hashSet2;
        }
    }

    public ekm() {
        ikm ikmVar = new ikm();
        this.f40862z = ikmVar;
        ikmVar.z(MailPasswordLoginActivity.class, "/maillogin/mailloginwithpwd");
        ikmVar.z(MailBindActivity.class, "/maillogin/mailbind");
        ikmVar.z(MailPinCodeVerifyActivity.class, "/maillogin/verifycode");
        ikmVar.w(new C13123z());
        ikmVar.v(new C13122y());
    }

    /* renamed from: z */
    public ikm m40643z() {
        return this.f40862z;
    }
}

~~~

## video/like/ghi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class ghi implements k5b {

    /* renamed from: m */
    @NotNull
    public static final C13309z f43355m = new C13309z(null);

    /* renamed from: n */
    private static int f43356n = 1060884;

    /* renamed from: c */
    private int f43358c;

    /* renamed from: d */
    private int f43359d;

    /* renamed from: f */
    private int f43360f;

    /* renamed from: g */
    private short f43361g;

    /* renamed from: i */
    private byte f43363i;

    /* renamed from: x */
    private int f43370x;

    /* renamed from: z */
    private int f43372z;

    /* renamed from: y */
    @Nullable
    private String f43371y = "";

    /* renamed from: w */
    @NotNull
    private byte[] f43369w = new byte[0];

    /* renamed from: v */
    @Nullable
    private String f43368v = "";

    /* renamed from: u */
    @Nullable
    private String f43367u = "";

    /* renamed from: b */
    @Nullable
    private String f43357b = "";

    /* renamed from: h */
    @Nullable
    private String f43362h = "";

    /* renamed from: j */
    @NotNull
    private t13 f43364j = new t13();

    /* renamed from: k */
    @NotNull
    private bd0 f43365k = new bd0();

    /* renamed from: l */
    @NotNull
    private oe7 f43366l = new oe7();

    /* renamed from: video.like.ghi$z */
    public static final class C13309z {
        public C13309z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m42019a(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f43365k = bd0Var;
    }

    /* renamed from: b */
    public final void m42020b(int i) {
        this.f43370x = i;
    }

    /* renamed from: c */
    public final void m42021c(@Nullable String str) {
        this.f43362h = str;
    }

    /* renamed from: d */
    public final void m42022d(short s2) {
        this.f43361g = s2;
    }

    /* renamed from: e */
    public final void m42023e(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f43364j = t13Var;
    }

    /* renamed from: f */
    public final void m42024f(int i) {
        this.f43358c = i;
    }

    /* renamed from: g */
    public final void m42025g(@Nullable String str) {
        this.f43357b = str;
    }

    /* renamed from: h */
    public final void m42026h(@Nullable String str) {
        this.f43371y = str;
    }

    /* renamed from: i */
    public final void m42027i(@Nullable String str) {
        this.f43368v = str;
    }

    /* renamed from: j */
    public final void m42028j(@NotNull oe7 oe7Var) {
        Intrinsics.checkNotNullParameter(oe7Var, "<set-?>");
        this.f43366l = oe7Var;
    }

    /* renamed from: k */
    public final void m42029k(byte b) {
        this.f43363i = b;
    }

    /* renamed from: l */
    public final void m42030l(@Nullable String str) {
        this.f43367u = str;
    }

    /* renamed from: m */
    public final void m42031m(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f43369w = bArr;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f43372z);
        h1l.b(this.f43371y, byteBuffer);
        byteBuffer.putInt(this.f43370x);
        h1l.c(this.f43369w, byteBuffer);
        h1l.b(this.f43368v, byteBuffer);
        h1l.b(this.f43367u, byteBuffer);
        h1l.b(this.f43357b, byteBuffer);
        byteBuffer.putInt(this.f43358c);
        byteBuffer.putInt(this.f43359d);
        byteBuffer.putInt(this.f43360f);
        byteBuffer.putShort(this.f43361g);
        h1l.b(this.f43362h, byteBuffer);
        byteBuffer.put(this.f43363i);
        this.f43364j.marshall(byteBuffer);
        this.f43365k.marshall(byteBuffer);
        this.f43366l.marshall(byteBuffer);
        return byteBuffer;
    }

    /* renamed from: n */
    public final void m42032n(int i) {
        this.f43359d = i;
    }

    /* renamed from: o */
    public final void m42033o(int i) {
        this.f43372z = i;
    }

    /* renamed from: p */
    public final void m42034p(int i) {
        this.f43360f = i;
    }

    public final int seq() {
        return this.f43372z;
    }

    public final void setSeq(int i) {
        this.f43372z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f43371y) + 8 + h1l.w(this.f43369w) + h1l.z(this.f43368v) + h1l.z(this.f43367u) + h1l.z(this.f43357b) + 14 + h1l.z(this.f43362h) + 1;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f43364j;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + IProtocolCompat32.z.z(this.f43365k, true) + IProtocolCompat32.z.z(this.f43366l, true);
    }

    @NotNull
    public final String toString() {
        int i = this.f43372z;
        String str = this.f43371y;
        int i2 = this.f43370x;
        byte[] bArr = this.f43369w;
        String str2 = this.f43368v;
        String str3 = this.f43367u;
        String str4 = this.f43357b;
        int i3 = this.f43358c;
        int i4 = this.f43359d;
        int i5 = this.f43360f;
        short s2 = this.f43361g;
        String str5 = this.f43362h;
        byte b = this.f43363i;
        return " PCS_64EmailLoginReq{seqId=" + i + ",email=" + str + ",authtype=" + i2 + ",salt=" + bArr + ",encryptedPasswd=" + str2 + ",pinCode=" + str3 + ",devName=" + str4 + ",clientVersionCode=" + i3 + ",sdkVersion=" + i4 + ",userFlag=" + i5 + ",auxFlag=" + ((int) s2) + ",auxData=" + str5 + ",linkedStep=" + ((int) b) + ",clientInfo=" + this.f43364j + ",antibanClient=" + this.f43365k + ",extraClientInfo=" + this.f43366l + "}";
    }

    /* renamed from: u */
    public final short m42035u() {
        return this.f43361g;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f43372z = byteBuffer.getInt();
            this.f43371y = b1l.z(byteBuffer);
            this.f43370x = byteBuffer.getInt();
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f43369w = bArrK;
            this.f43368v = b1l.z(byteBuffer);
            this.f43367u = b1l.z(byteBuffer);
            this.f43357b = b1l.z(byteBuffer);
            this.f43358c = byteBuffer.getInt();
            this.f43359d = byteBuffer.getInt();
            this.f43360f = byteBuffer.getInt();
            this.f43361g = byteBuffer.getShort();
            this.f43362h = b1l.z(byteBuffer);
            this.f43363i = byteBuffer.get();
            this.f43364j.unmarshall(byteBuffer);
            this.f43365k.unmarshall(byteBuffer);
            this.f43366l.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f43356n;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class h0k {

    /* renamed from: a */
    @Nullable
    private final Map<Object, Object> f43960a;

    /* renamed from: u */
    @Nullable
    private final String f43961u;

    /* renamed from: v */
    @NotNull
    private final String f43962v;

    /* renamed from: w */
    private final short f43963w;

    /* renamed from: x */
    @NotNull
    private final String f43964x;

    /* renamed from: y */
    private final int f43965y;

    /* renamed from: z */
    private final boolean f43966z;

    public h0k(boolean z, int i, @NotNull String str, short s2, @NotNull String str2, @Nullable String str3, @Nullable Map<Object, Object> map) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        Intrinsics.checkNotNullParameter(str2, "passwordMd5");
        this.f43966z = z;
        this.f43965y = i;
        this.f43964x = str;
        this.f43963w = s2;
        this.f43962v = str2;
        this.f43961u = str3;
        this.f43960a = map;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0k)) {
            return false;
        }
        h0k h0kVar = (h0k) obj;
        return this.f43966z == h0kVar.f43966z && this.f43965y == h0kVar.f43965y && Intrinsics.areEqual(this.f43964x, h0kVar.f43964x) && this.f43963w == h0kVar.f43963w && Intrinsics.areEqual(this.f43962v, h0kVar.f43962v) && Intrinsics.areEqual(this.f43961u, h0kVar.f43961u) && Intrinsics.areEqual(this.f43960a, h0kVar.f43960a);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.f43966z ? 1231 : 1237) * 31) + this.f43965y) * 31) + this.f43964x.hashCode()) * 31) + this.f43963w) * 31) + this.f43962v.hashCode()) * 31;
        String str = this.f43961u;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Map<Object, Object> map = this.f43960a;
        return iHashCode2 + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "PasswordLoginFailedParams(lbsSuccess=" + this.f43966z + ", reason=" + this.f43965y + ", emailAddress=" + this.f43964x + ", extraFlag=" + ((int) this.f43963w) + ", passwordMd5=" + this.f43962v + ", data=" + this.f43961u + ", extInfosMap=" + this.f43960a + ")";
    }

    /* renamed from: u */
    public final int m42463u() {
        return this.f43965y;
    }

    @NotNull
    /* renamed from: v */
    public final String m42464v() {
        return this.f43962v;
    }

    /* renamed from: w */
    public final boolean m42465w() {
        return this.f43966z;
    }

    /* renamed from: x */
    public final short m42466x() {
        return this.f43963w;
    }

    @Nullable
    /* renamed from: y */
    public final Map<Object, Object> m42467y() {
        return this.f43960a;
    }

    @Nullable
    /* renamed from: z */
    public final String m42468z() {
        return this.f43961u;
    }
}

~~~

## video/like/hhi.java

Matched patterns: (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex1/classes13.dex */
public final class hhi implements k5b {

    /* renamed from: p */
    private static int f44497p;

    /* renamed from: b */
    @Nullable
    private byte[] f44498b;

    /* renamed from: c */
    private int f44499c;

    /* renamed from: d */
    private int f44500d;

    /* renamed from: f */
    private int f44501f;

    /* renamed from: g */
    private short f44502g;

    /* renamed from: i */
    private byte f44504i;

    /* renamed from: j */
    private byte f44505j;

    /* renamed from: v */
    private int f44512v;

    /* renamed from: w */
    @Nullable
    private byte[] f44513w;

    /* renamed from: x */
    private long f44514x;

    /* renamed from: y */
    private int f44515y;

    /* renamed from: z */
    private int f44516z;

    /* renamed from: u */
    @Nullable
    private String f44511u = "";

    /* renamed from: h */
    @Nullable
    private String f44503h = "";

    /* renamed from: k */
    @Nullable
    private String f44506k = "";

    /* renamed from: l */
    @NotNull
    private ArrayList f44507l = new ArrayList();

    /* renamed from: m */
    @NotNull
    private ArrayList f44508m = new ArrayList();

    /* renamed from: n */
    @NotNull
    private id0 f44509n = new id0();

    /* renamed from: o */
    @NotNull
    private LinkedHashMap f44510o = new LinkedHashMap();

    /* renamed from: video.like.hhi$z */
    public static final class C13403z {
        public C13403z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13403z(null);
        f44497p = 1061140;
    }

    @Nullable
    /* renamed from: a */
    public final String m42772a() {
        return this.f44503h;
    }

    /* renamed from: b */
    public final short m42773b() {
        return this.f44502g;
    }

    /* renamed from: c */
    public final int m42774c() {
        return this.f44500d;
    }

    @Nullable
    /* renamed from: d */
    public final byte[] m42775d() {
        return this.f44513w;
    }

    @Nullable
    /* renamed from: e */
    public final String m42776e() {
        return this.f44511u;
    }

    @NotNull
    /* renamed from: f */
    public final LinkedHashMap m42777f() {
        return this.f44510o;
    }

    @NotNull
    /* renamed from: g */
    public final ArrayList m42778g() {
        return this.f44507l;
    }

    /* renamed from: h */
    public final int m42779h() {
        return this.f44516z;
    }

    @Nullable
    /* renamed from: i */
    public final byte[] m42780i() {
        return this.f44498b;
    }

    /* renamed from: j */
    public final int m42781j() {
        return this.f44512v;
    }

    /* renamed from: k */
    public final byte m42782k() {
        return this.f44504i;
    }

    /* renamed from: l */
    public final int m42783l() {
        return this.f44499c;
    }

    @NotNull
    /* renamed from: m */
    public final ArrayList m42784m() {
        return this.f44508m;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f44516z);
        byteBuffer.putInt(this.f44515y);
        byteBuffer.putLong(this.f44514x);
        h1l.c(this.f44513w, byteBuffer);
        byteBuffer.putInt(this.f44512v);
        h1l.b(this.f44511u, byteBuffer);
        h1l.c(this.f44498b, byteBuffer);
        byteBuffer.putInt(this.f44499c);
        byteBuffer.putInt(this.f44500d);
        byteBuffer.putInt(this.f44501f);
        byteBuffer.putShort(this.f44502g);
        h1l.b(this.f44503h, byteBuffer);
        byteBuffer.put(this.f44504i);
        byteBuffer.put(this.f44505j);
        h1l.b(this.f44506k, byteBuffer);
        h1l.u(byteBuffer, this.f44507l, mb2.class);
        h1l.u(byteBuffer, this.f44508m, mb2.class);
        this.f44509n.marshall(byteBuffer);
        h1l.a(byteBuffer, this.f44510o, String.class);
        return byteBuffer;
    }

    /* renamed from: n */
    public final long m42785n() {
        return this.f44514x;
    }

    @Nullable
    /* renamed from: o */
    public final String m42786o() {
        return this.f44506k;
    }

    public final int seq() {
        return this.f44515y;
    }

    public final void setSeq(int i) {
        this.f44515y = i;
    }

    public final int size() {
        int iW = h1l.w(this.f44513w) + 20 + h1l.z(this.f44511u) + h1l.w(this.f44498b) + 14 + h1l.z(this.f44503h) + 2 + h1l.z(this.f44506k) + h1l.y(this.f44507l) + h1l.y(this.f44508m);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        id0 id0Var = this.f44509n;
        zVar.getClass();
        return iW + IProtocolCompat32.z.z(id0Var, true) + h1l.x(this.f44510o);
    }

    @NotNull
    public final String toString() {
        int i = this.f44516z;
        int i2 = this.f44515y;
        long j = this.f44514x;
        byte[] bArr = this.f44513w;
        int i3 = this.f44512v;
        String str = this.f44511u;
        byte[] bArr2 = this.f44498b;
        int i4 = this.f44499c;
        int i5 = this.f44500d;
        int i6 = this.f44501f;
        short s2 = this.f44502g;
        String str2 = this.f44503h;
        byte b = this.f44504i;
        byte b2 = this.f44505j;
        return " PCS_64EmailLoginRes{resCode=" + i + ",seqId=" + i2 + ",uid=" + j + ",cookie=" + bArr + ",shortId=" + i3 + ",extInfo=" + str + ",serviceToken=" + bArr2 + ",timestamp=" + i4 + ",clientIp=" + i5 + ",appId=" + i6 + ",auxFlag=" + ((int) s2) + ",auxData=" + str2 + ",status=" + ((int) b) + ",threshold=" + ((int) b2) + ",userId=" + this.f44506k + ",linkds=" + this.f44507l + ",udpLinkds=" + this.f44508m + ",antibanServer=" + this.f44509n + ",extInfos=" + this.f44510o + "}";
    }

    /* renamed from: u */
    public final int m42787u() {
        return this.f44501f;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f44516z = byteBuffer.getInt();
            this.f44515y = byteBuffer.getInt();
            this.f44514x = byteBuffer.getLong();
            this.f44513w = h1l.k(byteBuffer);
            this.f44512v = byteBuffer.getInt();
            this.f44511u = b1l.z(byteBuffer);
            this.f44498b = h1l.k(byteBuffer);
            this.f44499c = byteBuffer.getInt();
            this.f44500d = byteBuffer.getInt();
            this.f44501f = byteBuffer.getInt();
            this.f44502g = byteBuffer.getShort();
            this.f44503h = b1l.z(byteBuffer);
            this.f44504i = byteBuffer.get();
            this.f44505j = byteBuffer.get();
            this.f44506k = b1l.z(byteBuffer);
            h1l.h(byteBuffer, this.f44507l, mb2.class);
            h1l.h(byteBuffer, this.f44508m, mb2.class);
            this.f44509n.unmarshall(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                h1l.i(byteBuffer, this.f44510o, String.class, String.class);
            }
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f44497p;
    }

    @NotNull
    /* renamed from: x */
    public final id0 m42788x() {
        return this.f44509n;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class i0k {

    /* renamed from: x */
    private final short f44921x;

    /* renamed from: y */
    @NotNull
    private final String f44922y;

    /* renamed from: z */
    @NotNull
    private final String f44923z;

    public i0k(@NotNull String str, @NotNull String str2, short s2) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        Intrinsics.checkNotNullParameter(str2, "password");
        this.f44923z = str;
        this.f44922y = str2;
        this.f44921x = s2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i0k)) {
            return false;
        }
        i0k i0kVar = (i0k) obj;
        return Intrinsics.areEqual(this.f44923z, i0kVar.f44923z) && Intrinsics.areEqual(this.f44922y, i0kVar.f44922y) && this.f44921x == i0kVar.f44921x;
    }

    public final int hashCode() {
        return (((this.f44923z.hashCode() * 31) + this.f44922y.hashCode()) * 31) + this.f44921x;
    }

    @NotNull
    public final String toString() {
        return "PasswordLoginParams(emailAddress=" + this.f44923z + ", password=" + this.f44922y + ", extraFlag=" + ((int) this.f44921x) + ")";
    }

    @NotNull
    /* renamed from: x */
    public final String m43070x() {
        return this.f44922y;
    }

    /* renamed from: y */
    public final short m43071y() {
        return this.f44921x;
    }

    @NotNull
    /* renamed from: z */
    public final String m43072z() {
        return this.f44923z;
    }
}

~~~

## video/like/ihi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class ihi implements k5b {

    /* renamed from: h */
    @NotNull
    public static final C13500z f45431h = new C13500z(null);

    /* renamed from: i */
    private static int f45432i = 1059092;

    /* renamed from: b */
    private byte f45433b;

    /* renamed from: f */
    private int f45436f;

    /* renamed from: z */
    private int f45443z;

    /* renamed from: y */
    @Nullable
    private String f45442y = "";

    /* renamed from: x */
    @Nullable
    private String f45441x = "";

    /* renamed from: w */
    @Nullable
    private String f45440w = "";

    /* renamed from: v */
    @Nullable
    private String f45439v = "";

    /* renamed from: u */
    @NotNull
    private byte[] f45438u = new byte[0];

    /* renamed from: c */
    @NotNull
    private t13 f45434c = new t13();

    /* renamed from: d */
    @NotNull
    private oe7 f45435d = new oe7();

    /* renamed from: g */
    @NotNull
    private bd0 f45437g = new bd0();

    /* renamed from: video.like.ihi$z */
    public static final class C13500z {
        public C13500z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m43413a(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f45434c = t13Var;
    }

    /* renamed from: b */
    public final void m43414b(int i) {
        this.f45436f = i;
    }

    /* renamed from: c */
    public final void m43415c(@Nullable String str) {
        this.f45441x = str;
    }

    /* renamed from: d */
    public final void m43416d(@Nullable String str) {
        this.f45442y = str;
    }

    /* renamed from: e */
    public final void m43417e(@NotNull oe7 oe7Var) {
        Intrinsics.checkNotNullParameter(oe7Var, "<set-?>");
        this.f45435d = oe7Var;
    }

    /* renamed from: f */
    public final void m43418f(byte b) {
        this.f45433b = b;
    }

    /* renamed from: g */
    public final void m43419g(@Nullable String str) {
        this.f45440w = str;
    }

    /* renamed from: h */
    public final void m43420h(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f45438u = bArr;
    }

    /* renamed from: i */
    public final void m43421i(int i) {
        this.f45443z = i;
    }

    /* renamed from: j */
    public final void m43422j(@Nullable String str) {
        this.f45439v = str;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f45443z);
        h1l.b(this.f45442y, byteBuffer);
        h1l.b(this.f45441x, byteBuffer);
        h1l.b(this.f45440w, byteBuffer);
        h1l.b(this.f45439v, byteBuffer);
        h1l.c(this.f45438u, byteBuffer);
        byteBuffer.put(this.f45433b);
        this.f45434c.marshall(byteBuffer);
        this.f45435d.marshall(byteBuffer);
        byteBuffer.putInt(this.f45436f);
        this.f45437g.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f45443z;
    }

    public final void setSeq(int i) {
        this.f45443z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f45442y) + 4 + h1l.z(this.f45441x) + h1l.z(this.f45440w) + h1l.z(this.f45439v) + h1l.w(this.f45438u) + 1;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f45434c;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + IProtocolCompat32.z.z(this.f45435d, true) + 4 + IProtocolCompat32.z.z(this.f45437g, true);
    }

    @NotNull
    public final String toString() {
        int i = this.f45443z;
        String str = this.f45442y;
        String str2 = this.f45441x;
        String str3 = this.f45440w;
        String str4 = this.f45439v;
        byte[] bArr = this.f45438u;
        byte b = this.f45433b;
        return " PCS_64EmailRegisterReq{seqId=" + i + ",email=" + str + ",devName=" + str2 + ",pincodeCookie=" + str3 + ",userPasswd=" + str4 + ",salt=" + bArr + ",linkedStep=" + ((int) b) + ",clientInfo=" + this.f45434c + ",extraClientInfo=" + this.f45435d + ",clientVersionCode=" + this.f45436f + ",antibanClient=" + this.f45437g + "}";
    }

    /* renamed from: u */
    public final void m43423u(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f45437g = bd0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f45443z = byteBuffer.getInt();
            this.f45442y = b1l.z(byteBuffer);
            this.f45441x = b1l.z(byteBuffer);
            this.f45440w = b1l.z(byteBuffer);
            this.f45439v = b1l.z(byteBuffer);
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f45438u = bArrK;
            this.f45433b = byteBuffer.get();
            this.f45434c.unmarshall(byteBuffer);
            this.f45435d.unmarshall(byteBuffer);
            this.f45436f = byteBuffer.getInt();
            this.f45437g.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f45432i;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class iwf {

    /* renamed from: a */
    @NotNull
    private final String f45908a;

    /* renamed from: b */
    @Nullable
    private final Map<String, String> f45909b;

    /* renamed from: u */
    private final short f45910u;

    /* renamed from: v */
    @NotNull
    private final String f45911v;

    /* renamed from: w */
    @NotNull
    private final String f45912w;

    /* renamed from: x */
    @Nullable
    private final String f45913x;

    /* renamed from: y */
    private final int f45914y;

    /* renamed from: z */
    private final boolean f45915z;

    public iwf(boolean z, int i, @Nullable String str, @NotNull String str2, @NotNull String str3, short s2, @NotNull String str4, @Nullable Map<String, String> map) {
        Intrinsics.checkNotNullParameter(str2, "emailAddress");
        Intrinsics.checkNotNullParameter(str3, "pinCode");
        Intrinsics.checkNotNullParameter(str4, "newPassword");
        this.f45915z = z;
        this.f45914y = i;
        this.f45913x = str;
        this.f45912w = str2;
        this.f45911v = str3;
        this.f45910u = s2;
        this.f45908a = str4;
        this.f45909b = map;
    }

    @NotNull
    /* renamed from: a */
    public final String m43777a() {
        return this.f45911v;
    }

    /* renamed from: b */
    public final int m43778b() {
        return this.f45914y;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof iwf)) {
            return false;
        }
        iwf iwfVar = (iwf) obj;
        return this.f45915z == iwfVar.f45915z && this.f45914y == iwfVar.f45914y && Intrinsics.areEqual(this.f45913x, iwfVar.f45913x) && Intrinsics.areEqual(this.f45912w, iwfVar.f45912w) && Intrinsics.areEqual(this.f45911v, iwfVar.f45911v) && this.f45910u == iwfVar.f45910u && Intrinsics.areEqual(this.f45908a, iwfVar.f45908a) && Intrinsics.areEqual(this.f45909b, iwfVar.f45909b);
    }

    public final int hashCode() {
        int i = (((this.f45915z ? 1231 : 1237) * 31) + this.f45914y) * 31;
        String str = this.f45913x;
        int iHashCode = (((((((((i + (str == null ? 0 : str.hashCode())) * 31) + this.f45912w.hashCode()) * 31) + this.f45911v.hashCode()) * 31) + this.f45910u) * 31) + this.f45908a.hashCode()) * 31;
        Map<String, String> map = this.f45909b;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "MailLoginWithPasswordFailedParams(lbsSuccess=" + this.f45915z + ", reason=" + this.f45914y + ", data=" + this.f45913x + ", emailAddress=" + this.f45912w + ", pinCode=" + this.f45911v + ", extraFlag=" + ((int) this.f45910u) + ", newPassword=" + this.f45908a + ", extInfosMap=" + this.f45909b + ")";
    }

    @NotNull
    /* renamed from: u */
    public final String m43779u() {
        return this.f45908a;
    }

    /* renamed from: v */
    public final boolean m43780v() {
        return this.f45915z;
    }

    /* renamed from: w */
    public final short m43781w() {
        return this.f45910u;
    }

    @Nullable
    /* renamed from: x */
    public final Map<String, String> m43782x() {
        return this.f45909b;
    }

    @NotNull
    /* renamed from: y */
    public final String m43783y() {
        return this.f45912w;
    }

    @Nullable
    /* renamed from: z */
    public final String m43784z() {
        return this.f45913x;
    }
}

~~~

## video/like/jhi.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class jhi implements k5b {

    /* renamed from: j */
    private static int f46562j;

    /* renamed from: b */
    private int f46563b;

    /* renamed from: c */
    private int f46564c;

    /* renamed from: d */
    private int f46565d;

    /* renamed from: f */
    @NotNull
    private ArrayList f46566f = new ArrayList();

    /* renamed from: g */
    @NotNull
    private ArrayList f46567g = new ArrayList();

    /* renamed from: h */
    @NotNull
    private id0 f46568h = new id0();

    /* renamed from: i */
    @Nullable
    private String f46569i = "";

    /* renamed from: u */
    @Nullable
    private byte[] f46570u;

    /* renamed from: v */
    private int f46571v;

    /* renamed from: w */
    @Nullable
    private byte[] f46572w;

    /* renamed from: x */
    private long f46573x;

    /* renamed from: y */
    private int f46574y;

    /* renamed from: z */
    private int f46575z;

    /* renamed from: video.like.jhi$z */
    public static final class C13600z {
        public C13600z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13600z(null);
        f46562j = 1059348;
    }

    /* renamed from: a */
    public final int m44247a() {
        return this.f46564c;
    }

    @Nullable
    /* renamed from: b */
    public final byte[] m44248b() {
        return this.f46572w;
    }

    @Nullable
    /* renamed from: c */
    public final String m44249c() {
        return this.f46569i;
    }

    @NotNull
    /* renamed from: d */
    public final ArrayList m44250d() {
        return this.f46566f;
    }

    /* renamed from: e */
    public final int m44251e() {
        return this.f46575z;
    }

    @Nullable
    /* renamed from: f */
    public final byte[] m44252f() {
        return this.f46570u;
    }

    /* renamed from: g */
    public final int m44253g() {
        return this.f46571v;
    }

    /* renamed from: h */
    public final int m44254h() {
        return this.f46563b;
    }

    @NotNull
    /* renamed from: i */
    public final ArrayList m44255i() {
        return this.f46567g;
    }

    /* renamed from: j */
    public final long m44256j() {
        return this.f46573x;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f46575z);
        byteBuffer.putInt(this.f46574y);
        byteBuffer.putLong(this.f46573x);
        h1l.c(this.f46572w, byteBuffer);
        byteBuffer.putInt(this.f46571v);
        h1l.c(this.f46570u, byteBuffer);
        byteBuffer.putInt(this.f46563b);
        byteBuffer.putInt(this.f46564c);
        byteBuffer.putInt(this.f46565d);
        h1l.u(byteBuffer, this.f46566f, mb2.class);
        h1l.u(byteBuffer, this.f46567g, mb2.class);
        this.f46568h.marshall(byteBuffer);
        h1l.b(this.f46569i, byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f46574y;
    }

    public final void setSeq(int i) {
        this.f46574y = i;
    }

    public final int size() {
        int iW = h1l.w(this.f46572w) + 20 + h1l.w(this.f46570u) + 12 + h1l.y(this.f46566f) + h1l.y(this.f46567g);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        id0 id0Var = this.f46568h;
        zVar.getClass();
        return iW + IProtocolCompat32.z.z(id0Var, true) + h1l.z(this.f46569i);
    }

    @NotNull
    public final String toString() {
        return " PCS_64EmailRegisterRes{resCode=" + this.f46575z + ",seqId=" + this.f46574y + ",uid=" + this.f46573x + ",cookie=" + this.f46572w + ",shortId=" + this.f46571v + ",serviceToken=" + this.f46570u + ",timestamp=" + this.f46563b + ",clientIp=" + this.f46564c + ",appId=" + this.f46565d + ",linkds=" + this.f46566f + ",udpLinkds=" + this.f46567g + ",antibanServer=" + this.f46568h + ",extInfo=" + this.f46569i + "}";
    }

    /* renamed from: u */
    public final int m44257u() {
        return this.f46565d;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f46575z = byteBuffer.getInt();
            this.f46574y = byteBuffer.getInt();
            this.f46573x = byteBuffer.getLong();
            this.f46572w = h1l.k(byteBuffer);
            this.f46571v = byteBuffer.getInt();
            this.f46570u = h1l.k(byteBuffer);
            this.f46563b = byteBuffer.getInt();
            this.f46564c = byteBuffer.getInt();
            this.f46565d = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f46566f, mb2.class);
            h1l.h(byteBuffer, this.f46567g, mb2.class);
            this.f46568h.unmarshall(byteBuffer);
            if (byteBuffer.hasRemaining()) {
                this.f46569i = b1l.z(byteBuffer);
            }
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f46562j;
    }

    @NotNull
    /* renamed from: x */
    public final id0 m44258x() {
        return this.f46568h;
    }
}

~~~

## video/like/k3m.java

Matched patterns: (?i)EMailVerifyCodeEntrance|EmailBusinessType|LbsCheckMailPinCode|pincode_cookie, (?i)OPERATION_VERIFY_(LOGIN|SIGN_UP)_PIN_CODE|OPERATION_VERIFY_PIN_CODE_ONLY, (?i)getMailPinCode|LbsCheckMailPinCode|interestBirthYear|OPERATION_VERIFY_PIN_CODE_ONLY|enum EmailBusinessType

~~~java
package video.like;

import sg.bigo.likee.login.EMailVerifyCodeEntrance;

/* loaded from: /tmp/dex1/classes13.dex */
public final /* synthetic */ class k3m {

    /* renamed from: z */
    public static final /* synthetic */ int[] f47167z;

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
        f47167z = iArr;
    }
}

~~~

## video/like/khi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class khi implements k5b {

    /* renamed from: b */
    @NotNull
    public static final C13697z f47475b = new C13697z(null);

    /* renamed from: c */
    private static int f47476c = 1057044;

    /* renamed from: u */
    private int f47477u;

    /* renamed from: x */
    private byte f47480x;

    /* renamed from: y */
    private int f47481y;

    /* renamed from: z */
    @Nullable
    private String f47482z = "";

    /* renamed from: w */
    @Nullable
    private String f47479w = "";

    /* renamed from: v */
    @NotNull
    private t13 f47478v = new t13();

    /* renamed from: video.like.khi$z */
    public static final class C13697z {
        public C13697z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m44849a(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f47478v = t13Var;
    }

    /* renamed from: b */
    public final void m44850b(int i) {
        this.f47477u = i;
    }

    /* renamed from: c */
    public final void m44851c(@Nullable String str) {
        this.f47482z = str;
    }

    /* renamed from: d */
    public final void m44852d(@Nullable String str) {
        this.f47479w = str;
    }

    /* renamed from: e */
    public final void m44853e(int i) {
        this.f47481y = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        h1l.b(this.f47482z, byteBuffer);
        byteBuffer.putInt(this.f47481y);
        byteBuffer.put(this.f47480x);
        h1l.b(this.f47479w, byteBuffer);
        this.f47478v.marshall(byteBuffer);
        byteBuffer.putInt(this.f47477u);
        return byteBuffer;
    }

    public final int seq() {
        return this.f47481y;
    }

    public final void setSeq(int i) {
        this.f47481y = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f47482z) + 5 + h1l.z(this.f47479w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f47478v;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        String str = this.f47482z;
        int i = this.f47481y;
        byte b = this.f47480x;
        return " PCS_64GetEmailPinCodeReq{email=" + str + ",seqId=" + i + ",businesstype=" + ((int) b) + ",lang=" + this.f47479w + ",clientInfo=" + this.f47478v + ",clientVersionCode=" + this.f47477u + "}";
    }

    /* renamed from: u */
    public final void m44854u(byte b) {
        this.f47480x = b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f47482z = b1l.z(byteBuffer);
            this.f47481y = byteBuffer.getInt();
            this.f47480x = byteBuffer.get();
            this.f47479w = b1l.z(byteBuffer);
            this.f47478v.unmarshall(byteBuffer);
            this.f47477u = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f47476c;
    }
}

~~~

## video/like/lhi.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail, (?i)class\\s+ktd\\b|class\\s+bmk\\b|interface\\s+mba\\b|PCS_64(GetEmailPinCode|CheckEmailPinCode|EmailLogin|EmailRegister)|interestBirthYear

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex1/classes13.dex */
public final class lhi implements k5b {

    /* renamed from: x */
    private static int f48412x;

    /* renamed from: y */
    private int f48413y;

    /* renamed from: z */
    private int f48414z;

    /* renamed from: video.like.lhi$z */
    public static final class C13779z {
        public C13779z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13779z(null);
        f48412x = 1057300;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f48414z);
        byteBuffer.putInt(this.f48413y);
        return byteBuffer;
    }

    public final int seq() {
        return this.f48413y;
    }

    public final void setSeq(int i) {
        this.f48413y = i;
    }

    public final int size() {
        return 8;
    }

    @NotNull
    public final String toString() {
        return " PCS_64GetEmailPinCodeRes{resCode=" + this.f48414z + ",seqId=" + this.f48413y + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f48414z = byteBuffer.getInt();
            this.f48413y = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f48412x;
    }

    /* renamed from: x */
    public final int m45462x() {
        return this.f48414z;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class nxl {

    /* renamed from: a */
    @NotNull
    private final UserRegisterInfo f50697a;

    /* renamed from: u */
    @NotNull
    private final CompatBaseActivity<?> f50698u;

    /* renamed from: v */
    private final long f50699v;

    /* renamed from: w */
    private long f50700w;

    /* renamed from: x */
    private int f50701x;

    /* renamed from: y */
    @Nullable
    private String f50702y;

    /* renamed from: z */
    @NotNull
    private final vca f50703z;

    /* renamed from: video.like.nxl$y */
    public static final class C13961y implements lea {

        /* renamed from: y */
        final /* synthetic */ int f50704y;

        C13961y(int i) {
            this.f50704y = i;
        }

        /* renamed from: Ff */
        public final void m47008Ff(final int i, @Nullable String str, @Nullable byte[] bArr) {
            final nxl nxlVar = nxl.this;
            if (nxlVar.f50698u.m1()) {
                return;
            }
            final int i2 = this.f50704y;
            qdp.w(new Runnable() { // from class: video.like.qxl
                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    nxl nxlVar2 = nxlVar;
                    Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                    if (nxlVar2.f50698u.m1()) {
                        return;
                    }
                    enf enfVarY = enf.y();
                    EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = nxlVar2.f50703z.mo36865k();
                    Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
                    int i4 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
                    if (i4 != 1) {
                        i3 = 2;
                        if (i4 != 2 && i4 != 3) {
                            i3 = (i4 == 4 || i4 == 5) ? 3 : 0;
                        }
                    } else {
                        i3 = 1;
                    }
                    enfVarY.a(3, i3, 0L);
                    nxlVar2.f50698u.S0();
                    int i5 = i;
                    if (i5 == 409) {
                        return;
                    }
                    if (i5 == 420) {
                        pkp.w(p6m.z(i5, gn0.w()), 1);
                    } else {
                        qkn.z();
                        if (qkn.v()) {
                            qkn.u(nxlVar2.f50698u, true);
                        } else if (i5 == 521) {
                            nxlVar2.f50698u.Ui(0, p6m.z(i5, gn0.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                        } else {
                            pkp.w(p6m.z(i5, gn0.w()), 1);
                        }
                    }
                    if (i5 == 524) {
                        nxlVar2.f50703z.mo36863I0();
                    }
                    if (i5 == 521) {
                        nxlVar2.f50702y = nxlVar2.f50703z.mo36861G0();
                        nxlVar2.f50701x = i2;
                        nxlVar2.f50700w = System.currentTimeMillis();
                    }
                }
            });
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* renamed from: bb */
        public final void m47009bb(int i, @Nullable final String str, @Nullable final byte[] bArr) {
            final nxl nxlVar = nxl.this;
            if (nxlVar.f50698u.m1()) {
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
                    long jCurrentTimeMillis = (System.currentTimeMillis() - nxlVar2.f50703z.mo36862H0()) / 1000;
                    enf enfVarY = enf.y();
                    EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = nxlVar2.f50703z.mo36865k();
                    Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
                    int i2 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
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
                        nxl.m47001v(nxlVar2, nxlVar2.f50703z.mo36861G0(), nxlVar2.f50703z.mo36864J0(), str2, new byte[0], bArr2);
                    } else {
                        nxlVar2.f50698u.S0();
                        nxl.m47002w(nxlVar2, str2, new byte[0], bArr2);
                    }
                }
            });
        }
    }

    /* renamed from: video.like.nxl$z */
    public static final class C13962z {
        public C13962z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13962z(null);
    }

    public nxl(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f50703z = vcaVar;
        this.f50702y = "";
        this.f50699v = TimeUnit.SECONDS.toMillis(15L);
        this.f50698u = vcaVar.getActivity();
        this.f50697a = new UserRegisterInfo();
    }

    /* renamed from: v */
    public static final void m47001v(nxl nxlVar, String str, String str2, String str3, byte[] bArr, byte[] bArr2) {
        UserRegisterInfo userRegisterInfo = nxlVar.f50697a;
        userRegisterInfo.email = str;
        vca vcaVar = nxlVar.f50703z;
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
            CompatBaseActivity<?> compatBaseActivity = nxlVar.f50698u;
            compatBaseActivity.S0();
            compatBaseActivity.finish();
            return;
        }
        enf enfVarY = enf.y();
        enfVarY.o("send_loginlbs_src", "10");
        enfVarY.w(224);
        s23.d(vcaVar.mo36861G0(), str3, "", bArr2, new pxl(nxlVar));
    }

    /* renamed from: w */
    public static final void m47002w(nxl nxlVar, String str, byte[] bArr, byte[] bArr2) {
        nxlVar.getClass();
        CompatBaseActivity<?> compatBaseActivity = nxlVar.f50698u;
        Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) SignupPwActivity.class);
        vca vcaVar = nxlVar.f50703z;
        intent.putExtra("email", vcaVar.mo36861G0());
        intent.putExtra("pinCode", vcaVar.mo36864J0());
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
        String strMo36861G0 = vcaVar.mo36861G0();
        String countryCode = vcaVar.getCountryCode();
        String strMo36864J0 = vcaVar.mo36864J0();
        zVar.getClass();
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intent intent2 = new Intent((Context) compatBaseActivity, (Class<?>) SimplifyPwSettingActivity.class);
        intent2.putExtra("extra_key_pw_setting_helper_from", 17);
        intent2.putExtra("email", strMo36861G0);
        intent2.putExtra("pinCode", strMo36864J0);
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
    public final void m47006c() {
        vl0.y(4);
        CompatBaseActivity<?> compatBaseActivity = this.f50698u;
        compatBaseActivity.S0();
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        UserRegisterInfo userRegisterInfo = this.f50697a;
        SimplifyPwSettingActivity.z.x(zVar, this.f50698u, 11, userRegisterInfo.email, EmailBusinessType.TYPE_REGISTER, userRegisterInfo.pinCode);
        compatBaseActivity.finish();
    }

    /* renamed from: d */
    public final void m47007d() throws NumberFormatException {
        int i;
        vca vcaVar = this.f50703z;
        if (TextUtils.isEmpty(vcaVar.mo36864J0()) || TextUtils.isEmpty(vcaVar.mo36861G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        try {
            String strMo36864J0 = vcaVar.mo36864J0();
            Intrinsics.checkNotNull(strMo36864J0);
            i = Integer.parseInt(strMo36864J0);
        } catch (Exception unused) {
            i = 0;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f50698u;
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
        if (i == this.f50701x && Intrinsics.areEqual(vcaVar.mo36861G0(), this.f50702y) && System.currentTimeMillis() - this.f50700w <= this.f50699v) {
            compatBaseActivity.Ui(0, p6m.z(521, gn0.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            return;
        }
        if (ijq.x()) {
            compatBaseActivity.mf(2131893378);
        } else {
            compatBaseActivity.mf(2131892279);
        }
        try {
            ktd.z(vcaVar.mo36861G0(), vcaVar.mo36864J0(), EmailBusinessType.TYPE_REGISTER.getValue(), new C13961y(i));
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class pxl implements zua {

    /* renamed from: z */
    final /* synthetic */ nxl f52764z;

    pxl(nxl nxlVar) {
        this.f52764z = nxlVar;
    }

    /* renamed from: Wc */
    public final void m48469Wc(final int i, boolean z, @Nullable String str, @Nullable final String str2, @Nullable Map map) {
        hrp.x("RegisterHelper", "registerWithPinCode onOpFailed error:" + i + ", data:" + str);
        final nxl nxlVar = this.f52764z;
        qdp.w(new Runnable() { // from class: video.like.oxl
            @Override // java.lang.Runnable
            public final void run() {
                nxl nxlVar2 = nxlVar;
                Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                int i2 = i;
                b.C(i2);
                nxlVar2.f50698u.S0();
                if (i2 == 420) {
                    SignupPwActivity.sj(nxlVar2.f50698u);
                } else if (i2 == 524) {
                    pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                    CompatBaseActivity compatBaseActivity = nxlVar2.f50698u;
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
                        sf3Var.m50262f(str3);
                        if (sf3Var.m50264v() != null) {
                            h0.i0(sf3Var, nxlVar2.f50698u);
                        } else {
                            pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                        }
                    } catch (Exception unused) {
                        hrp.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                        pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                    }
                } else if (i2 == 465) {
                    LoginCommonErrorDialogKt.z(nxlVar2.f50698u, c8m.d(2131890654));
                } else if (i2 != 466) {
                    pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                } else {
                    LoginCommonErrorDialogKt.z(nxlVar2.f50698u, c8m.d(2131890653));
                }
                nxlVar2.f50703z.mo36863I0();
                if (i2 == 13 && Utils.L(nxlVar2.f50698u)) {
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
    public final void m48470f4(@Nullable Map<Object, Object> map) {
        hrp.u("RegisterHelper", "registerWithPinCode onOpSuccess");
        nxl nxlVar = this.f52764z;
        if (nxlVar.f50698u.m1()) {
            return;
        }
        try {
            yk3.G(nxlVar.f50697a, (String) null);
        } catch (YYServiceUnboundException unused) {
        }
        b.I(100, true);
        nxlVar.m47006c();
        enf.y().w(364);
        b.M();
        w82.y().getClass();
        w82.b("email");
        CompatBaseActivity compatBaseActivity = nxlVar.f50698u;
        Intrinsics.checkNotNullParameter(compatBaseActivity, "context");
        Bundle bundle = new Bundle();
        bundle.putString("isNewUser", "1");
        bundle.putString("loginType", "100");
        AppEventsLogger.f1421y.getClass();
        AppEventsLogger.C0556z.m1367y(compatBaseActivity).m1365y(bundle, "AdEvent_Login");
        CompatBaseActivity unused2 = nxlVar.f50698u;
        hnf.y(11);
    }

    /* renamed from: z4 */
    public final void m48471z4() {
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

/* loaded from: /tmp/dex1/classes19.dex */
public final class q8q {

    /* renamed from: x */
    private final long f53086x;

    /* renamed from: y */
    @Nullable
    private final String f53087y;

    /* renamed from: z */
    private final boolean f53088z;

    public q8q(boolean z, @Nullable String str, long j) {
        this.f53088z = z;
        this.f53087y = str;
        this.f53086x = j;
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
        return this.f53088z == q8qVar.f53088z && Intrinsics.areEqual(this.f53087y, q8qVar.f53087y) && this.f53086x == q8qVar.f53086x;
    }

    public final int hashCode() {
        int i = (this.f53088z ? 1231 : 1237) * 31;
        String str = this.f53087y;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.f53086x;
        return ((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)));
    }

    @NotNull
    public final String toString() {
        return "UplinkPinCodeData(localVerify=" + this.f53088z + ", uplinkPhoneNum=" + this.f53087y + ", uplinkPinCode=" + this.f53086x + ")";
    }

    /* renamed from: x */
    public final long m48677x() {
        return this.f53086x;
    }

    @Nullable
    /* renamed from: y */
    public final String m48678y() {
        return this.f53087y;
    }

    /* renamed from: z */
    public final boolean m48679z() {
        return this.f53088z;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class qhi implements k5b {

    /* renamed from: h */
    @NotNull
    public static final C14206z f53276h = new C14206z(null);

    /* renamed from: i */
    private static int f53277i = 1062932;

    /* renamed from: d */
    private int f53280d;

    /* renamed from: g */
    private int f53282g;

    /* renamed from: w */
    private int f53285w;

    /* renamed from: x */
    private int f53286x;

    /* renamed from: z */
    private int f53288z;

    /* renamed from: y */
    @Nullable
    private String f53287y = "";

    /* renamed from: v */
    @Nullable
    private String f53284v = "";

    /* renamed from: u */
    @NotNull
    private byte[] f53283u = new byte[0];

    /* renamed from: b */
    @Nullable
    private String f53278b = "";

    /* renamed from: c */
    @Nullable
    private String f53279c = "";

    /* renamed from: f */
    @NotNull
    private t13 f53281f = new t13();

    /* renamed from: video.like.qhi$z */
    public static final class C14206z {
        public C14206z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m48774a(int i) {
        this.f53286x = i;
    }

    /* renamed from: b */
    public final void m48775b(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f53281f = t13Var;
    }

    /* renamed from: c */
    public final void m48776c(int i) {
        this.f53282g = i;
    }

    /* renamed from: d */
    public final void m48777d(@Nullable String str) {
        this.f53279c = str;
    }

    /* renamed from: e */
    public final void m48778e(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f53283u = bArr;
    }

    /* renamed from: f */
    public final void m48779f(@Nullable String str) {
        this.f53278b = str;
    }

    /* renamed from: g */
    public final void m48780g(@Nullable String str) {
        this.f53284v = str;
    }

    /* renamed from: h */
    public final void m48781h(int i) {
        this.f53288z = i;
    }

    /* renamed from: i */
    public final void m48782i(int i) {
        this.f53285w = i;
    }

    /* renamed from: j */
    public final void m48783j(int i) {
        this.f53280d = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f53288z);
        h1l.b(this.f53287y, byteBuffer);
        byteBuffer.putInt(this.f53286x);
        byteBuffer.putInt(this.f53285w);
        h1l.b(this.f53284v, byteBuffer);
        h1l.c(this.f53283u, byteBuffer);
        h1l.b(this.f53278b, byteBuffer);
        h1l.b(this.f53279c, byteBuffer);
        byteBuffer.putInt(this.f53280d);
        this.f53281f.marshall(byteBuffer);
        byteBuffer.putInt(this.f53282g);
        return byteBuffer;
    }

    public final int seq() {
        return this.f53288z;
    }

    public final void setSeq(int i) {
        this.f53288z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f53287y) + 12 + h1l.z(this.f53284v) + h1l.w(this.f53283u) + h1l.z(this.f53278b) + h1l.z(this.f53279c) + 4;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f53281f;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64UpdatePasswdReq{seqId=" + this.f53288z + ",account=" + this.f53287y + ",accountType=" + this.f53286x + ",type=" + this.f53285w + ",pinCode=" + this.f53284v + ",newSalt=" + this.f53283u + ",oldEncryptedPasswd=" + this.f53278b + ",newEncryptedPasswd=" + this.f53279c + ",updateScene=" + this.f53280d + ",clientInfo=" + this.f53281f + ",clientVersionCode=" + this.f53282g + "}";
    }

    /* renamed from: u */
    public final void m48784u(@Nullable String str) {
        this.f53287y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f53288z = byteBuffer.getInt();
            this.f53287y = b1l.z(byteBuffer);
            this.f53286x = byteBuffer.getInt();
            this.f53285w = byteBuffer.getInt();
            this.f53284v = b1l.z(byteBuffer);
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f53283u = bArrK;
            this.f53278b = b1l.z(byteBuffer);
            this.f53279c = b1l.z(byteBuffer);
            this.f53280d = byteBuffer.getInt();
            this.f53281f.unmarshall(byteBuffer);
            this.f53282g = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f53277i;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class r29 {

    /* renamed from: x */
    private final boolean f53895x;

    /* renamed from: y */
    private final int f53896y;

    /* renamed from: z */
    @NotNull
    private final String f53897z;

    public r29(@NotNull String str, int i, boolean z) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.f53897z = str;
        this.f53896y = i;
        this.f53895x = z;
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
        return Intrinsics.areEqual(this.f53897z, r29Var.f53897z) && this.f53896y == r29Var.f53896y && this.f53895x == r29Var.f53895x;
    }

    public final int hashCode() {
        return (((this.f53897z.hashCode() * 31) + this.f53896y) * 31) + (this.f53895x ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        return "GetPinCodeAndGoNextParams(emailAddress=" + this.f53897z + ", source=" + this.f53896y + ", isRegistered=" + this.f53895x + ")";
    }

    /* renamed from: x */
    public final boolean m49214x() {
        return this.f53895x;
    }

    /* renamed from: y */
    public final int m49215y() {
        return this.f53896y;
    }

    @NotNull
    /* renamed from: z */
    public final String m49216z() {
        return this.f53897z;
    }
}

~~~

## video/like/r8q.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex1/classes19.dex */
public final class r8q {

    /* renamed from: x */
    private final int f54050x;

    /* renamed from: y */
    private final int f54051y;

    /* renamed from: z */
    private final boolean f54052z;

    public r8q(boolean z, int i, int i2) {
        this.f54052z = z;
        this.f54051y = i;
        this.f54050x = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r8q)) {
            return false;
        }
        r8q r8qVar = (r8q) obj;
        return this.f54052z == r8qVar.f54052z && this.f54051y == r8qVar.f54051y && this.f54050x == r8qVar.f54050x;
    }

    public final int hashCode() {
        return ((((this.f54052z ? 1231 : 1237) * 31) + this.f54051y) * 31) + this.f54050x;
    }

    @NotNull
    public final String toString() {
        return "UplinkPinCodeFailedData(localVerify=" + this.f54052z + ", code=" + this.f54051y + ", requiredPincodeType=" + this.f54050x + ")";
    }

    /* renamed from: y */
    public final boolean m49292y() {
        return this.f54052z;
    }

    /* renamed from: z */
    public final int m49293z() {
        return this.f54051y;
    }
}

~~~

## video/like/s29.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* loaded from: /tmp/dex1/classes28.dex */
public final class s29 {

    /* renamed from: y */
    private final int f55006y;

    /* renamed from: z */
    private final int f55007z;

    public s29(int i, int i2) {
        this.f55007z = i;
        this.f55006y = i2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s29)) {
            return false;
        }
        s29 s29Var = (s29) obj;
        return this.f55007z == s29Var.f55007z && this.f55006y == s29Var.f55006y;
    }

    public final int hashCode() {
        return (this.f55007z * 31) + this.f55006y;
    }

    @NotNull
    public final String toString() {
        return "GetPinCodeFailedData(reason=" + this.f55007z + ", requiredPincodeType=" + this.f55006y + ")";
    }

    /* renamed from: y */
    public final int m50063y() {
        return this.f55006y;
    }

    /* renamed from: z */
    public final int m50064z() {
        return this.f55007z;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class s4q {

    /* renamed from: y */
    @NotNull
    private final CompatBaseActivity<?> f55069y;

    /* renamed from: z */
    @NotNull
    private final vca f55070z;

    /* renamed from: video.like.s4q$x */
    public static final class C14382x implements lea {

        /* renamed from: y */
        final /* synthetic */ EMailVerifyCodeEntrance f55071y;

        C14382x(EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
            this.f55071y = eMailVerifyCodeEntrance;
        }

        /* renamed from: Ff */
        public final void m50137Ff(int i, @Nullable String str, @Nullable byte[] bArr) {
            int i2;
            s4q s4qVar = s4q.this;
            s4qVar.f55069y.S0();
            enf enfVarY = enf.y();
            EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = s4qVar.f55070z.mo36865k();
            Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
            int i3 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
            if (i3 != 1) {
                i2 = 2;
                if (i3 != 2 && i3 != 3) {
                    i2 = (i3 == 4 || i3 == 5) ? 3 : 0;
                }
            } else {
                i2 = 1;
            }
            enfVarY.a(3, i2, 0L);
            pkp.w(p6m.z(i, s4qVar.f55069y), 1);
            if (i == 524) {
                s4qVar.f55070z.mo36863I0();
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
        public final void m50138bb(int i, @Nullable String str, @Nullable byte[] bArr) {
            int i2;
            s4q s4qVar = s4q.this;
            s4qVar.f55069y.S0();
            long jCurrentTimeMillis = (System.currentTimeMillis() - s4qVar.f55070z.mo36862H0()) / 1000;
            enf enfVarY = enf.y();
            EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = s4qVar.f55070z.mo36865k();
            Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
            int i3 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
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
                yk3.K(s4qVar.f55070z.mo36861G0());
            } catch (YYServiceUnboundException unused) {
            }
            Intent intent = new Intent();
            intent.putExtra("pincode_cookie", str);
            intent.putExtra("mail", s4qVar.f55070z.mo36861G0());
            s4qVar.f55069y.setResult(-1, intent);
            s4qVar.f55069y.finish();
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_SET_PASSWORD;
            EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f55071y;
            if (eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD) {
                SimplifyPwSettingActivity.z.x(SimplifyPwSettingActivity.l0, s4qVar.f55069y, eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_PIN_CODE_RESET_PASSWORD ? 16 : 1, s4qVar.f55070z.mo36861G0(), EmailBusinessType.TYPE_UPDATE_PASSWORD, s4qVar.f55070z.mo36864J0());
            }
            u.H().a0(s4qVar.f55069y.getApplicationContext(), "email");
        }
    }

    /* renamed from: video.like.s4q$y */
    public /* synthetic */ class C14383y {

        /* renamed from: z */
        public static final /* synthetic */ int[] f55073z;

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
            f55073z = iArr;
        }
    }

    /* renamed from: video.like.s4q$z */
    public static final class C14384z {
        public C14384z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C14384z(null);
    }

    public s4q(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f55070z = vcaVar;
        this.f55069y = vcaVar.getActivity();
    }

    /* renamed from: x */
    public final void m50136x(@NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
        Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
        vca vcaVar = this.f55070z;
        if (TextUtils.isEmpty(vcaVar.mo36864J0()) || TextUtils.isEmpty(vcaVar.mo36861G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f55069y;
        compatBaseActivity.mf(2131893378);
        int i = C14383y.f55073z[eMailVerifyCodeEntrance.ordinal()];
        byte value = i != 1 ? i != 2 ? (i == 3 || i == 4) ? EmailBusinessType.TYPE_UPDATE_PASSWORD.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue() : EmailBusinessType.TYPE_REBIND_MAIL.getValue() : EmailBusinessType.TYPE_VERIFY_MAIL.getValue();
        try {
            ktd.z(vcaVar.mo36861G0(), vcaVar.mo36864J0(), value, new C14382x(eMailVerifyCodeEntrance));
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

/* loaded from: /tmp/dex1/classes28.dex */
public final class sw2 {

    /* renamed from: u */
    private final short f55780u;

    /* renamed from: v */
    @Nullable
    private final PhoneCallLogData f55781v;

    /* renamed from: w */
    @NotNull
    private final String f55782w;

    /* renamed from: x */
    private final boolean f55783x;

    /* renamed from: y */
    @Nullable
    private final String f55784y;

    /* renamed from: z */
    private final int f55785z;

    public sw2(int i, @Nullable String str, boolean z, @NotNull String str2, @Nullable PhoneCallLogData phoneCallLogData, short s2) {
        Intrinsics.checkNotNullParameter(str2, "pin");
        this.f55785z = i;
        this.f55784y = str;
        this.f55783x = z;
        this.f55782w = str2;
        this.f55781v = phoneCallLogData;
        this.f55780u = s2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sw2)) {
            return false;
        }
        sw2 sw2Var = (sw2) obj;
        return this.f55785z == sw2Var.f55785z && Intrinsics.areEqual(this.f55784y, sw2Var.f55784y) && this.f55783x == sw2Var.f55783x && Intrinsics.areEqual(this.f55782w, sw2Var.f55782w) && Intrinsics.areEqual(this.f55781v, sw2Var.f55781v) && this.f55780u == sw2Var.f55780u;
    }

    public final int hashCode() {
        int i = this.f55785z * 31;
        String str = this.f55784y;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.f55783x ? 1231 : 1237)) * 31) + this.f55782w.hashCode()) * 31;
        PhoneCallLogData phoneCallLogData = this.f55781v;
        return ((iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0)) * 31) + this.f55780u;
    }

    @NotNull
    public final String toString() {
        return "CheckPinCodeAndSetPwdFailedData(reason=" + this.f55785z + ", data=" + this.f55784y + ", lbsSuccess=" + this.f55783x + ", pin=" + this.f55782w + ", callLog=" + this.f55781v + ", extraFlag=" + ((int) this.f55780u) + ")";
    }

    /* renamed from: v */
    public final int m50639v() {
        return this.f55785z;
    }

    @NotNull
    /* renamed from: w */
    public final String m50640w() {
        return this.f55782w;
    }

    /* renamed from: x */
    public final boolean m50641x() {
        return this.f55783x;
    }

    @Nullable
    /* renamed from: y */
    public final String m50642y() {
        return this.f55784y;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m50643z() {
        return this.f55781v;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class t19 {

    /* renamed from: y */
    private final int f55892y;

    /* renamed from: z */
    @NotNull
    private final String f55893z;

    public t19(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.f55893z = str;
        this.f55892y = i;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t19)) {
            return false;
        }
        t19 t19Var = (t19) obj;
        return Intrinsics.areEqual(this.f55893z, t19Var.f55893z) && this.f55892y == t19Var.f55892y;
    }

    public final int hashCode() {
        return (this.f55893z.hashCode() * 31) + this.f55892y;
    }

    @NotNull
    public final String toString() {
        return "GetMailPinCodeFailedParams(emailAddress=" + this.f55893z + ", reason=" + this.f55892y + ")";
    }

    /* renamed from: y */
    public final int m50752y() {
        return this.f55892y;
    }

    @NotNull
    /* renamed from: z */
    public final String m50753z() {
        return this.f55893z;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class t6m {

    /* renamed from: w */
    private final short f56135w;

    /* renamed from: x */
    @NotNull
    private final String f56136x;

    /* renamed from: y */
    @NotNull
    private final String f56137y;

    /* renamed from: z */
    @NotNull
    private final String f56138z;

    public t6m(@NotNull String str, @NotNull String str2, @NotNull String str3, short s2) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        Intrinsics.checkNotNullParameter(str2, "pinCode");
        Intrinsics.checkNotNullParameter(str3, "newPassword");
        this.f56138z = str;
        this.f56137y = str2;
        this.f56136x = str3;
        this.f56135w = s2;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t6m)) {
            return false;
        }
        t6m t6mVar = (t6m) obj;
        return Intrinsics.areEqual(this.f56138z, t6mVar.f56138z) && Intrinsics.areEqual(this.f56137y, t6mVar.f56137y) && Intrinsics.areEqual(this.f56136x, t6mVar.f56136x) && this.f56135w == t6mVar.f56135w;
    }

    public final int hashCode() {
        return (((((this.f56138z.hashCode() * 31) + this.f56137y.hashCode()) * 31) + this.f56136x.hashCode()) * 31) + this.f56135w;
    }

    @NotNull
    public final String toString() {
        return "ResetPasswordParams(emailAddress=" + this.f56138z + ", pinCode=" + this.f56137y + ", newPassword=" + this.f56136x + ", extraFlag=" + ((int) this.f56135w) + ")";
    }

    @NotNull
    /* renamed from: w */
    public final String m50867w() {
        return this.f56137y;
    }

    @NotNull
    /* renamed from: x */
    public final String m50868x() {
        return this.f56136x;
    }

    /* renamed from: y */
    public final short m50869y() {
        return this.f56135w;
    }

    @NotNull
    /* renamed from: z */
    public final String m50870z() {
        return this.f56138z;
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

/* loaded from: /tmp/dex1/classes28.dex */
public final class tw2 {

    /* renamed from: y */
    @Nullable
    private final PhoneCallLogData f56860y;

    /* renamed from: z */
    @NotNull
    private final String f56861z;

    public tw2(@NotNull String str, @Nullable PhoneCallLogData phoneCallLogData) {
        Intrinsics.checkNotNullParameter(str, "pin");
        this.f56861z = str;
        this.f56860y = phoneCallLogData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tw2)) {
            return false;
        }
        tw2 tw2Var = (tw2) obj;
        return Intrinsics.areEqual(this.f56861z, tw2Var.f56861z) && Intrinsics.areEqual(this.f56860y, tw2Var.f56860y);
    }

    public final int hashCode() {
        int iHashCode = this.f56861z.hashCode() * 31;
        PhoneCallLogData phoneCallLogData = this.f56860y;
        return iHashCode + (phoneCallLogData == null ? 0 : phoneCallLogData.hashCode());
    }

    @NotNull
    public final String toString() {
        return "CheckPinCodeAndSetPwdSuccessData(pin=" + this.f56861z + ", callLog=" + this.f56860y + ")";
    }

    @NotNull
    /* renamed from: y */
    public final String m51285y() {
        return this.f56861z;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m51286z() {
        return this.f56860y;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class u29 {

    /* renamed from: z */
    @NotNull
    private final String f57010z;

    public u29(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "emailAddress");
        this.f57010z = str;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof u29) && Intrinsics.areEqual(this.f57010z, ((u29) obj).f57010z);
    }

    public final int hashCode() {
        return this.f57010z.hashCode();
    }

    @NotNull
    public final String toString() {
        return "GetPincodeParams(emailAddress=" + this.f57010z + ")";
    }

    @NotNull
    /* renamed from: z */
    public final String m51365z() {
        return this.f57010z;
    }
}

~~~

## video/like/u5d.java

Matched patterns: (?i)register.*email|email.*register|birth.?year|interestBirthYear|date.?of.?birth

~~~java
package video.like;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* loaded from: /tmp/dex2/classes5.dex */
public final class u5d extends fnk {

    /* renamed from: A */
    @NotNull
    private final mnk f57070A;

    /* renamed from: A0 */
    @NotNull
    private jnk f57071A0;

    /* renamed from: B */
    @NotNull
    private final enk f57072B;

    /* renamed from: B0 */
    @NotNull
    private jnk f57073B0;

    /* renamed from: C */
    @NotNull
    private final enk f57074C;

    /* renamed from: C0 */
    @NotNull
    private enk f57075C0;

    /* renamed from: D */
    @NotNull
    private final mnk f57076D;

    /* renamed from: D0 */
    @NotNull
    private enk f57077D0;

    /* renamed from: E */
    @NotNull
    private final jnk f57078E;

    /* renamed from: E0 */
    @NotNull
    private enk f57079E0;

    /* renamed from: F */
    @NotNull
    private final snk f57080F;

    /* renamed from: F0 */
    @NotNull
    private jnk f57081F0;

    /* renamed from: G */
    @NotNull
    private final enk f57082G;

    /* renamed from: G0 */
    @NotNull
    private snk f57083G0;

    /* renamed from: H */
    @NotNull
    private final mnk f57084H;

    /* renamed from: H0 */
    @NotNull
    private snk f57085H0;

    /* renamed from: I */
    @NotNull
    private final mnk f57086I;

    /* renamed from: I0 */
    @NotNull
    private jnk f57087I0;

    /* renamed from: J */
    @NotNull
    private final snk f57088J;

    /* renamed from: J0 */
    @NotNull
    private mnk f57089J0;

    /* renamed from: K */
    @NotNull
    private final snk f57090K;

    /* renamed from: K0 */
    @NotNull
    private final enk f57091K0;

    /* renamed from: L */
    @NotNull
    private final snk f57092L;

    /* renamed from: L0 */
    @NotNull
    private final enk f57093L0;

    /* renamed from: M */
    @NotNull
    private final snk f57094M;

    /* renamed from: M0 */
    @NotNull
    private jnk f57095M0;

    /* renamed from: N */
    @NotNull
    private final snk f57096N;

    /* renamed from: N0 */
    @NotNull
    private jnk f57097N0;

    /* renamed from: O */
    @NotNull
    private final jnk f57098O;

    /* renamed from: O0 */
    @NotNull
    private mnk f57099O0;

    /* renamed from: P */
    @NotNull
    private final snk f57100P;

    /* renamed from: P0 */
    @NotNull
    private enk f57101P0;

    /* renamed from: Q */
    @NotNull
    private final jnk f57102Q;

    /* renamed from: Q0 */
    @NotNull
    private jnk f57103Q0;

    /* renamed from: R */
    @NotNull
    private final enk f57104R;

    /* renamed from: R0 */
    @NotNull
    private jnk f57105R0;

    /* renamed from: S */
    @NotNull
    private final mnk f57106S;

    /* renamed from: S0 */
    @NotNull
    private snk f57107S0;

    /* renamed from: T */
    @NotNull
    private final enk f57108T;

    /* renamed from: U */
    @NotNull
    private final jnk f57109U;

    /* renamed from: V */
    @NotNull
    private jnk f57110V;

    /* renamed from: W */
    @NotNull
    private jnk f57111W;

    /* renamed from: X */
    @NotNull
    private jnk f57112X;

    /* renamed from: Y */
    @NotNull
    private jnk f57113Y;

    /* renamed from: Z */
    @NotNull
    private jnk f57114Z;

    /* renamed from: a */
    @NotNull
    private enk f57115a;

    /* renamed from: a0 */
    @NotNull
    private final jnk f57116a0;

    /* renamed from: b */
    @NotNull
    private enk f57117b;

    /* renamed from: b0 */
    @NotNull
    private mnk f57118b0;

    /* renamed from: c */
    @NotNull
    private snk f57119c;

    /* renamed from: c0 */
    @NotNull
    private final jnk f57120c0;

    /* renamed from: d */
    @NotNull
    private enk f57121d;

    /* renamed from: d0 */
    @NotNull
    private final enk f57122d0;

    /* renamed from: e */
    @NotNull
    private snk f57123e;

    /* renamed from: e0 */
    @NotNull
    private final snk f57124e0;

    /* renamed from: f */
    @NotNull
    private enk f57125f;

    /* renamed from: f0 */
    @NotNull
    private final snk f57126f0;

    /* renamed from: g */
    @NotNull
    private enk f57127g;

    /* renamed from: g0 */
    @NotNull
    private final enk f57128g0;

    /* renamed from: h */
    @NotNull
    private jnk f57129h;

    /* renamed from: h0 */
    @NotNull
    private final snk f57130h0;

    /* renamed from: i */
    @NotNull
    private enk f57131i;

    /* renamed from: i0 */
    @NotNull
    private enk f57132i0;

    /* renamed from: j */
    @NotNull
    private enk f57133j;

    /* renamed from: j0 */
    @NotNull
    private enk f57134j0;

    /* renamed from: k */
    @NotNull
    private final snk f57135k;

    /* renamed from: k0 */
    @NotNull
    private enk f57136k0;

    /* renamed from: l */
    @NotNull
    private enk f57137l;

    /* renamed from: l0 */
    @NotNull
    private snk f57138l0;

    /* renamed from: m */
    @NotNull
    private final mnk f57139m;

    /* renamed from: m0 */
    @NotNull
    private enk f57140m0;

    /* renamed from: n */
    @NotNull
    private final jnk f57141n;

    /* renamed from: n0 */
    @NotNull
    private snk f57142n0;

    /* renamed from: o */
    @NotNull
    private mnk f57143o;

    /* renamed from: o0 */
    @NotNull
    private final jnk f57144o0;

    /* renamed from: p */
    @NotNull
    private snk f57145p;

    /* renamed from: p0 */
    @NotNull
    private final snk f57146p0;

    /* renamed from: q */
    @NotNull
    private snk f57147q;

    /* renamed from: q0 */
    @NotNull
    private final snk f57148q0;

    /* renamed from: r */
    @NotNull
    private enk f57149r;

    /* renamed from: r0 */
    @NotNull
    private final enk f57150r0;

    /* renamed from: s */
    @NotNull
    private mnk f57151s;

    /* renamed from: s0 */
    @NotNull
    private final enk f57152s0;

    /* renamed from: t */
    @NotNull
    private final snk f57153t;

    /* renamed from: t0 */
    @NotNull
    private final jnk f57154t0;

    /* renamed from: u */
    @NotNull
    private enk f57155u;

    /* renamed from: u0 */
    @NotNull
    private final mnk f57156u0;

    /* renamed from: v */
    @NotNull
    private enk f57157v;

    /* renamed from: v0 */
    @NotNull
    private enk f57158v0;

    /* renamed from: w */
    @NotNull
    private enk f57159w;

    /* renamed from: w0 */
    @NotNull
    private enk f57160w0;

    /* renamed from: x0 */
    @NotNull
    private enk f57161x0;

    /* renamed from: y0 */
    @NotNull
    private enk f57162y0;

    /* renamed from: z0 */
    @NotNull
    private enk f57163z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5d(@NotNull n3b n3bVar) {
        super(n3bVar, "launch_pref");
        Intrinsics.checkNotNullParameter(n3bVar, "env");
        this.f57159w = new enk(this, "crash_sdk_firebase_crashlytics_enabled", false);
        this.f57157v = new enk(this, "crash_sdk_report_enabled", true);
        this.f57155u = new enk(this, "apm_method_trace_enable", false);
        this.f57115a = new enk(this, "apm_memory_info_enable", false);
        this.f57117b = new enk(this, "apm_fps_config", false);
        this.f57119c = new snk(this, "apm_storage_usage_config", "");
        this.f57121d = new enk(this, "apm_dump_memory_enable", false);
        this.f57123e = new snk(this, "apm_crash_plugin_config", "");
        this.f57125f = new enk(this, "key_boot_ui_block_config", false);
        this.f57127g = new enk(this, "apm_system_exit_info_switch", true);
        this.f57129h = new jnk(this, "key_anr_report_opt_config", 0);
        this.f57131i = new enk(this, "key_anr_dump_trace_enabled", false);
        this.f57133j = new enk(this, "has_native_splash_info", false);
        this.f57135k = new snk(this, "key_language_setting", "");
        this.f57137l = new enk(this, "key_server_is_cn", false);
        this.f57139m = new mnk(this, "key_anti_net_block_dialog_show_time", 0L);
        this.f57141n = new jnk(this, "launch_pre_async_inflate", -1);
        this.f57143o = new mnk(this, "inviter_token", 0L);
        this.f57145p = new snk(this, "current_tabs_configure", "");
        this.f57147q = new snk(this, "current_tabs_configure_v2", "");
        this.f57149r = new enk(this, "is_first_enter_media_share_found", true);
        this.f57151s = new mnk(this, " enter_foreground_count_in_install_life", 0L);
        this.f57153t = new snk(this, "device_chosen_age_range", null);
        this.f57070A = new mnk(this, "chosen_age_range_upload_uid", 0L);
        this.f57072B = new enk(this, "last_age_range_upload_fail", false);
        this.f57074C = new enk(this, "choose_age_range_skip", false);
        new snk(this, "last_user_location", null);
        new enk(this, "user_location_has_changed", false);
        this.f57076D = new mnk(this, "chosen_age_range_ts", 0L);
        this.f57078E = new jnk(this, "chosen_age_dialog_show_times", 1);
        new snk(this, "chosen_interest_ids", null);
        new enk(this, "choose_interest_page_can_show", true);
        new mnk(this, "chosen_interest_upload_uid", 0L);
        new mnk(this, "chosen_interest_upload_ts", 0L);
        this.f57080F = new snk(this, "chosen_interest_ids_v2", null);
        this.f57082G = new enk(this, "choose_interest_page_can_show_v2", true);
        this.f57084H = new mnk(this, "chosen_interest_upload_uid_v2", 0L);
        this.f57086I = new mnk(this, "chosen_interest_upload_t_v2", 0L);
        this.f57088J = new snk(this, "chosen_interest_gender", "");
        this.f57090K = new snk(this, "chosen_interest_last_gender", "");
        this.f57092L = new snk(this, "chosen_interest_age", "");
        this.f57094M = new snk(this, "chosen_interest_birth_year", "");
        this.f57096N = new snk(this, "chosen_interest_age_section", "");
        this.f57098O = new jnk(this, "chosen_interest_age_section_avg", 0);
        this.f57100P = new snk(this, "chosen_interest_last_age", "");
        this.f57102Q = new jnk(this, "chose_portrait_country", -1);
        new snk(this, "chose_video_language", "");
        this.f57104R = new enk(this, "is_new_user_from_395", false);
        this.f57106S = new mnk(this, "user_model_report_ts", 0L);
        this.f57108T = new enk(this, "booted_with_task", false);
        this.f57109U = new jnk(this, "booted_by_tasks", 0);
        this.f57110V = new jnk(this, "fetch_image_protocol_type_sp", 0);
        this.f57111W = new jnk(this, "stat_v2_config", 1);
        this.f57112X = new jnk(this, "im_sdk_encrypt", 0);
        this.f57113Y = new jnk(this, "domain_control_config", 0);
        this.f57114Z = new jnk(this, "start_app_times", 0);
        this.f57116a0 = new jnk(this, "hook_mount_binder", -1);
        this.f57118b0 = new mnk(this, "vv_flow_cache_valid_dur", 0L);
        this.f57120c0 = new jnk(this, "hook_pm_cache_switch", -1);
        this.f57122d0 = new enk(this, "install_refer_info_has_read", false);
        this.f57124e0 = new snk(this, "mediaSoureGp", "");
        this.f57126f0 = new snk(this, "campaginIdGp", "");
        this.f57128g0 = new enk(this, "google_s2s_deeplink_read", false);
        new jnk(this, "webview_pre_load_type", -1);
        this.f57130h0 = new snk(this, "nimbus_setting_global", "");
        this.f57132i0 = new enk(this, "stat_app_time_report_switch", false);
        this.f57134j0 = new enk(this, "key_stat_v2_overwall_backup_ip_switch", false);
        this.f57136k0 = new enk(this, "key_stat_bigo_http_switch", false);
        this.f57138l0 = new snk(this, "key_stat_sample_config", "");
        this.f57140m0 = new enk(this, "key_network_client_info_switch", false);
        this.f57142n0 = new snk(this, "key_network_client_info_event_id_white_list", "[]");
        this.f57144o0 = new jnk(this, "key_last_update_installed_app", 0);
        this.f57146p0 = new snk(this, "key_installed_app_list", "");
        this.f57148q0 = new snk(this, "key_installed_app_list_result", "");
        this.f57150r0 = new enk(this, "key_show_loading_page_in_splash", true);
        this.f57152s0 = new enk(this, "key_has_migrate_big_cache", false);
        this.f57154t0 = new jnk(this, "key_video_language_guide_show_repeated", 0);
        this.f57156u0 = new mnk(this, "key_video_language_guide_show_times", 0L);
        this.f57158v0 = new enk(this, "key_linkd_https_v2_protocol_switch", false);
        this.f57160w0 = new enk(this, "key_xiaomi_dark_mode_blocklist", false);
        this.f57161x0 = new enk(this, "key_xiaomi_dark_mode_whitelist", false);
        this.f57162y0 = new enk(this, "key_vivo_dark_mode_blocklist", false);
        this.f57163z0 = new enk(this, "key_vivo_dark_mode_whitelist", false);
        this.f57071A0 = new jnk(this, "is_foldable_device", -1);
        new jnk(this, "current_switch_popular_type_new_user_group1", -1);
        new jnk(this, "current_switch_popular_type_new_user_group2", -1);
        this.f57073B0 = new jnk(this, "wv_crash_protect", 3);
        this.f57075C0 = new enk(this, "startup_wv_crash_protect", true);
        this.f57077D0 = new enk(this, "wv_crash_package_null_protect", true);
        this.f57079E0 = new enk(this, "moloco_crash_package_null_protect", true);
        this.f57081F0 = new jnk(this, "okhttp_thread_executor_opt", 0);
        this.f57083G0 = new snk(this, "rs_rp", "");
        this.f57085H0 = new snk(this, "input_anr_restrain_config", "");
        this.f57087I0 = new jnk(this, "eo_sdk_init_count", 0);
        this.f57089J0 = new mnk(this, "record_page_open_ts", 0L);
        this.f57091K0 = new enk(this, "key_last_update_installed_app_from_check_list", false);
        this.f57093L0 = new enk(this, "key_last_report_installed_app_from_check_list", false);
        this.f57095M0 = new jnk(this, "activitythread_msg_hook", 0);
        this.f57097N0 = new jnk(this, "catch_activity_stop_exception", 0);
        this.f57099O0 = new mnk(this, "frc_version", -2L);
        this.f57101P0 = new enk(this, "has_fix_sp_split", false);
        this.f57103Q0 = new jnk(this, "s_crc", "stuck_opt_media_player_load", 0);
        this.f57105R0 = new jnk(this, "setting_quality_stat_sample_rate", 0);
        this.f57107S0 = new snk(this, "stat_detail_suc_rate_stat", "{}");
    }

    @NotNull
    /* renamed from: A */
    public final snk m51406A() {
        return this.f57090K;
    }

    @NotNull
    /* renamed from: A0 */
    public final snk m51407A0() {
        return this.f57138l0;
    }

    @NotNull
    /* renamed from: B */
    public final mnk m51408B() {
        return this.f57086I;
    }

    @NotNull
    /* renamed from: B0 */
    public final snk m51409B0() {
        return this.f57107S0;
    }

    @NotNull
    /* renamed from: C */
    public final mnk m51410C() {
        return this.f57084H;
    }

    @NotNull
    /* renamed from: C0 */
    public final jnk m51411C0() {
        return this.f57111W;
    }

    @NotNull
    /* renamed from: D */
    public final enk m51412D() {
        return this.f57159w;
    }

    @NotNull
    /* renamed from: D0 */
    public final enk m51413D0() {
        return this.f57134j0;
    }

    @NotNull
    /* renamed from: E */
    public final enk m51414E() {
        return this.f57157v;
    }

    @NotNull
    /* renamed from: E0 */
    public final snk m51415E0() {
        return this.f57119c;
    }

    @NotNull
    /* renamed from: F */
    public final snk m51416F() {
        return this.f57145p;
    }

    @NotNull
    /* renamed from: F0 */
    public final jnk m51417F0() {
        return this.f57103Q0;
    }

    @NotNull
    /* renamed from: G */
    public final snk m51418G() {
        return this.f57147q;
    }

    @NotNull
    /* renamed from: G0 */
    public final mnk m51419G0() {
        return this.f57106S;
    }

    @NotNull
    /* renamed from: H */
    public final snk m51420H() {
        return this.f57153t;
    }

    @NotNull
    /* renamed from: H0 */
    public final mnk m51421H0() {
        return this.f57118b0;
    }

    @NotNull
    /* renamed from: I */
    public final jnk m51422I() {
        return this.f57113Y;
    }

    @NotNull
    /* renamed from: I0 */
    public final jnk m51423I0() {
        return this.f57154t0;
    }

    @NotNull
    /* renamed from: J */
    public final enk m51424J() {
        return this.f57117b;
    }

    @NotNull
    /* renamed from: J0 */
    public final jnk m51425J0() {
        return this.f57073B0;
    }

    @NotNull
    /* renamed from: K */
    public final enk m51426K() {
        return this.f57121d;
    }

    @NotNull
    /* renamed from: K0 */
    public final enk m51427K0() {
        return this.f57077D0;
    }

    @NotNull
    /* renamed from: L */
    public final enk m51428L() {
        return this.f57115a;
    }

    @NotNull
    /* renamed from: L0 */
    public final enk m51429L0() {
        return this.f57149r;
    }

    @NotNull
    /* renamed from: M */
    public final enk m51430M() {
        return this.f57155u;
    }

    @NotNull
    /* renamed from: M0 */
    public final jnk m51431M0() {
        return this.f57071A0;
    }

    @NotNull
    /* renamed from: N */
    public final mnk m51432N() {
        return this.f57151s;
    }

    @NotNull
    /* renamed from: N0 */
    public final enk m51433N0() {
        return this.f57104R;
    }

    @NotNull
    /* renamed from: O */
    public final jnk m51434O() {
        return this.f57087I0;
    }

    @NotNull
    /* renamed from: O0 */
    public final enk m51435O0() {
        return this.f57162y0;
    }

    @NotNull
    /* renamed from: P */
    public final jnk m51436P() {
        return this.f57110V;
    }

    @NotNull
    /* renamed from: P0 */
    public final enk m51437P0() {
        return this.f57163z0;
    }

    @NotNull
    /* renamed from: Q */
    public final mnk m51438Q() {
        return this.f57099O0;
    }

    @NotNull
    /* renamed from: Q0 */
    public final enk m51439Q0() {
        return this.f57160w0;
    }

    @NotNull
    /* renamed from: R */
    public final enk m51440R() {
        return this.f57128g0;
    }

    @NotNull
    /* renamed from: R0 */
    public final enk m51441R0() {
        return this.f57161x0;
    }

    @NotNull
    /* renamed from: S */
    public final enk m51442S() {
        return this.f57101P0;
    }

    @NotNull
    /* renamed from: T */
    public final enk m51443T() {
        return this.f57152s0;
    }

    @NotNull
    /* renamed from: U */
    public final enk m51444U() {
        return this.f57133j;
    }

    @NotNull
    /* renamed from: V */
    public final jnk m51445V() {
        return this.f57116a0;
    }

    @NotNull
    /* renamed from: W */
    public final jnk m51446W() {
        return this.f57120c0;
    }

    @NotNull
    /* renamed from: X */
    public final jnk m51447X() {
        return this.f57112X;
    }

    @NotNull
    /* renamed from: Y */
    public final snk m51448Y() {
        return this.f57085H0;
    }

    @NotNull
    /* renamed from: Z */
    public final enk m51449Z() {
        return this.f57122d0;
    }

    @NotNull
    /* renamed from: a */
    public final snk m51450a() {
        return this.f57123e;
    }

    @NotNull
    /* renamed from: a0 */
    public final snk m51451a0() {
        return this.f57146p0;
    }

    @NotNull
    /* renamed from: b */
    public final enk m51452b() {
        return this.f57127g;
    }

    @NotNull
    /* renamed from: b0 */
    public final snk m51453b0() {
        return this.f57148q0;
    }

    @NotNull
    /* renamed from: c */
    public final enk m51454c() {
        return this.f57125f;
    }

    @NotNull
    /* renamed from: c0 */
    public final mnk m51455c0() {
        return this.f57143o;
    }

    @NotNull
    /* renamed from: d */
    public final jnk m51456d() {
        return this.f57109U;
    }

    @NotNull
    /* renamed from: d0 */
    public final snk m51457d0() {
        return this.f57083G0;
    }

    @NotNull
    /* renamed from: e */
    public final enk m51458e() {
        return this.f57108T;
    }

    @NotNull
    /* renamed from: e0 */
    public final snk m51459e0() {
        return this.f57135k;
    }

    @NotNull
    /* renamed from: f */
    public final snk m51460f() {
        return this.f57126f0;
    }

    @NotNull
    /* renamed from: f0 */
    public final enk m51461f0() {
        return this.f57072B;
    }

    @NotNull
    /* renamed from: g */
    public final jnk m51462g() {
        return this.f57097N0;
    }

    @NotNull
    /* renamed from: g0 */
    public final enk m51463g0() {
        return this.f57093L0;
    }

    @NotNull
    /* renamed from: h */
    public final jnk m51464h() {
        return this.f57078E;
    }

    @NotNull
    /* renamed from: h0 */
    public final enk m51465h0() {
        return this.f57091K0;
    }

    @NotNull
    /* renamed from: i */
    public final enk m51466i() {
        return this.f57074C;
    }

    @NotNull
    /* renamed from: i0 */
    public final jnk m51467i0() {
        return this.f57144o0;
    }

    @NotNull
    /* renamed from: j */
    public final enk m51468j() {
        return this.f57082G;
    }

    @NotNull
    /* renamed from: j0 */
    public final mnk m51469j0() {
        return this.f57156u0;
    }

    @NotNull
    /* renamed from: k */
    public final jnk m51470k() {
        return this.f57102Q;
    }

    @NotNull
    /* renamed from: k0 */
    public final jnk m51471k0() {
        return this.f57141n;
    }

    @NotNull
    /* renamed from: l */
    public final mnk m51472l() {
        return this.f57076D;
    }

    @NotNull
    /* renamed from: l0 */
    public final enk m51473l0() {
        return this.f57158v0;
    }

    @NotNull
    /* renamed from: m */
    public final mnk m51474m() {
        return this.f57070A;
    }

    @NotNull
    /* renamed from: m0 */
    public final snk m51475m0() {
        return this.f57124e0;
    }

    @NotNull
    /* renamed from: n */
    public final snk m51476n() {
        return this.f57092L;
    }

    @NotNull
    /* renamed from: n0 */
    public final enk m51477n0() {
        return this.f57079E0;
    }

    @NotNull
    /* renamed from: o */
    public final snk m51478o() {
        return this.f57096N;
    }

    @NotNull
    /* renamed from: o0 */
    public final snk m51479o0() {
        return this.f57142n0;
    }

    @NotNull
    /* renamed from: p */
    public final jnk m51480p() {
        return this.f57098O;
    }

    @NotNull
    /* renamed from: p0 */
    public final enk m51481p0() {
        return this.f57140m0;
    }

    @NotNull
    /* renamed from: q */
    public final snk m51482q() {
        return this.f57094M;
    }

    @NotNull
    /* renamed from: q0 */
    public final snk m51483q0() {
        return this.f57130h0;
    }

    @NotNull
    /* renamed from: r */
    public final snk m51484r() {
        return this.f57088J;
    }

    @NotNull
    /* renamed from: r0 */
    public final jnk m51485r0() {
        return this.f57081F0;
    }

    @NotNull
    /* renamed from: s */
    public final snk m51486s() {
        return this.f57080F;
    }

    @NotNull
    /* renamed from: s0 */
    public final mnk m51487s0() {
        return this.f57089J0;
    }

    @NotNull
    /* renamed from: t */
    public final snk m51488t() {
        return this.f57100P;
    }

    @NotNull
    /* renamed from: t0 */
    public final enk m51489t0() {
        return this.f57137l;
    }

    @NotNull
    /* renamed from: u */
    public final mnk m51490u() {
        return this.f57139m;
    }

    @NotNull
    /* renamed from: u0 */
    public final jnk m51491u0() {
        return this.f57105R0;
    }

    @NotNull
    /* renamed from: v */
    public final jnk m51492v() {
        return this.f57129h;
    }

    @NotNull
    /* renamed from: v0 */
    public final enk m51493v0() {
        return this.f57150r0;
    }

    @NotNull
    /* renamed from: w */
    public final enk m51494w() {
        return this.f57131i;
    }

    @NotNull
    /* renamed from: w0 */
    public final jnk m51495w0() {
        return this.f57114Z;
    }

    @NotNull
    /* renamed from: x */
    public final jnk m51496x() {
        return this.f57095M0;
    }

    @NotNull
    /* renamed from: x0 */
    public final enk m51497x0() {
        return this.f57075C0;
    }

    @NotNull
    /* renamed from: y0 */
    public final enk m51498y0() {
        return this.f57132i0;
    }

    @NotNull
    /* renamed from: z0 */
    public final enk m51499z0() {
        return this.f57136k0;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class usd extends xtd {

    /* renamed from: f */
    @Nullable
    private final fda f57706f;

    /* renamed from: g */
    @Nullable
    private final String f57707g;

    /* renamed from: h */
    @Nullable
    private final String f57708h;

    /* renamed from: i */
    private final byte f57709i;

    /* renamed from: j */
    private final byte f57710j;

    /* renamed from: k */
    @Nullable
    private String f57711k;

    /* renamed from: video.like.usd$y */
    public static final class C14593y extends t4m<dhi> {
        C14593y() {
        }

        public void onResponse(@Nullable dhi dhiVar) {
            usd usdVar = usd.this;
            int i = kh1.d;
            usdVar.c(dhiVar);
            usd.this.m51833g(dhiVar);
        }

        public void onTimeout() {
            usd usdVar = usd.this;
            int i = kh1.d;
            usdVar.b((byte) 1, true);
        }
    }

    /* renamed from: video.like.usd$z */
    public static final class C14594z {
        public C14594z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C14594z(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public usd(@NotNull String str, @NotNull Context context, @NotNull ira iraVar, @Nullable fda fdaVar, @Nullable String str2, @Nullable String str3, byte b, byte b2) {
        super(str, context, iraVar);
        Intrinsics.checkNotNullParameter(str, "sessionKey");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(iraVar, "lbsManager");
        this.f57706f = fdaVar;
        this.f57707g = str2;
        this.f57708h = str3;
        this.f57709i = b;
        this.f57710j = b2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: g */
    public final void m51833g(dhi dhiVar) {
        if (dhiVar != null) {
            int iM39996a = dhiVar.m39996a();
            fda fdaVar = this.f57706f;
            if (iM39996a == 200) {
                id0 id0VarM39999x = dhiVar.m39999x();
                ira iraVar = ((kh1) this).y;
                if (id0VarM39999x != null) {
                    iraVar.saveDefaultLbsAddress(id0VarM39999x.b(), id0VarM39999x.a());
                    iraVar.saveBackupLbsAddress(id0VarM39999x.u(), id0VarM39999x.x());
                }
                int iO = iraVar.a0() ? iraVar.O() : 0;
                if (id0VarM39999x != null) {
                    ((kh1) this).y.saveHardCodeProxyFromLbs(this.f57711k, id0VarM39999x.d(), id0VarM39999x.c(), id0VarM39999x.e(), id0VarM39999x.f(), iO);
                }
                String strM39998u = dhiVar.m39998u();
                byte[] bArrM39997b = dhiVar.m39997b();
                if (fdaVar != null) {
                    Bundle bundle = new Bundle();
                    bundle.putInt("result_code", 0);
                    bundle.putString("pincode_cookie", strM39998u);
                    bundle.putByteArray("salt", bArrM39997b);
                    fdaVar.onResult(bundle);
                }
            } else {
                tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode failed, resCode:" + dhiVar.m39996a());
                int iM39996a2 = dhiVar.m39996a();
                String strM39998u2 = dhiVar.m39998u();
                byte[] bArrM39997b2 = dhiVar.m39997b();
                if (fdaVar != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putInt("result_code", iM39996a2);
                    bundle2.putString("pincode_cookie", strM39998u2);
                    bundle2.putByteArray("salt", bArrM39997b2);
                    fdaVar.onResult(bundle2);
                }
            }
        }
        if (dhiVar == null) {
            m51834d();
        }
    }

    /* renamed from: d */
    public final void m51834d() {
        tjf.x("LbsCheckMailPinCode", "LbsCheckPinCode.onAllFailed");
        fda fdaVar = this.f57706f;
        if (fdaVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("result_code", 13);
            bundle.putString("pincode_cookie", null);
            bundle.putByteArray("salt", null);
            fdaVar.onResult(bundle);
        }
    }

    /* renamed from: e */
    public final void m51835e() {
    }

    @NotNull
    /* renamed from: u */
    public final k5b m51836u() {
        return new dhi();
    }

    @NotNull
    /* renamed from: w */
    public final k5b m51837w() {
        Context context = ((kh1) this).z;
        this.f57711k = mnq.a(mnq.i(context), mnq.g(context), context);
        chi chiVar = new chi();
        chiVar.m39325d(this.f57707g);
        chiVar.m39328g(this.f57708h);
        chiVar.m39322a(this.f57709i);
        chiVar.m39327f(this.f57710j);
        ira iraVar = ((kh1) this).y;
        chiVar.m39326e(iraVar.t());
        chiVar.m39323b(ysd.m54592y(false));
        chiVar.m39324c(fvj.a());
        Intrinsics.checkNotNullExpressionValue(iraVar, "mLbsManager");
        chiVar.m39330u(ysd.m54593z(iraVar));
        chiVar.m39329h(iraVar.g());
        return chiVar;
    }

    /* renamed from: x */
    public final boolean m51838x(@Nullable Object obj) {
        return obj instanceof usd;
    }

    /* renamed from: y */
    public final boolean m51839y(@Nullable k5b k5bVar) {
        if (!(k5bVar instanceof dhi)) {
            return false;
        }
        m51833g((dhi) k5bVar);
        return true;
    }

    /* renamed from: z */
    public final int m51840z() {
        k5b k5bVarM51837w = m51837w();
        q8n q8nVarK = q8n.k();
        chi.f38832f.getClass();
        chi chiVar = (chi) k5bVarM51837w;
        q8nVarK.R(chi.f38833g, chiVar.size(), ((kh1) this).w, true);
        ((kh1) this).y.x(k5bVarM51837w, new C14593y());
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

/* loaded from: /tmp/dex1/classes28.dex */
public final class uw2 {

    /* renamed from: v */
    @Nullable
    private final PhoneCallLogData f57792v;

    /* renamed from: w */
    @NotNull
    private final String f57793w;

    /* renamed from: x */
    private final boolean f57794x;

    /* renamed from: y */
    @Nullable
    private final String f57795y;

    /* renamed from: z */
    private final int f57796z;

    public uw2(int i, @Nullable String str, boolean z, @NotNull String str2, @Nullable PhoneCallLogData phoneCallLogData) {
        Intrinsics.checkNotNullParameter(str2, "pin");
        this.f57796z = i;
        this.f57795y = str;
        this.f57794x = z;
        this.f57793w = str2;
        this.f57792v = phoneCallLogData;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof uw2)) {
            return false;
        }
        uw2 uw2Var = (uw2) obj;
        return this.f57796z == uw2Var.f57796z && Intrinsics.areEqual(this.f57795y, uw2Var.f57795y) && this.f57794x == uw2Var.f57794x && Intrinsics.areEqual(this.f57793w, uw2Var.f57793w) && Intrinsics.areEqual(this.f57792v, uw2Var.f57792v);
    }

    public final int hashCode() {
        int i = this.f57796z * 31;
        String str = this.f57795y;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.f57794x ? 1231 : 1237)) * 31) + this.f57793w.hashCode()) * 31;
        PhoneCallLogData phoneCallLogData = this.f57792v;
        return iHashCode + (phoneCallLogData != null ? phoneCallLogData.hashCode() : 0);
    }

    @NotNull
    public final String toString() {
        return "CheckPinCodeForLoginFailedData(reason=" + this.f57796z + ", data=" + this.f57795y + ", lbsSuccess=" + this.f57794x + ", pin=" + this.f57793w + ", callLog=" + this.f57792v + ")";
    }

    /* renamed from: v */
    public final int m51897v() {
        return this.f57796z;
    }

    @NotNull
    /* renamed from: w */
    public final String m51898w() {
        return this.f57793w;
    }

    /* renamed from: x */
    public final boolean m51899x() {
        return this.f57794x;
    }

    @Nullable
    /* renamed from: y */
    public final String m51900y() {
        return this.f57795y;
    }

    @Nullable
    /* renamed from: z */
    public final PhoneCallLogData m51901z() {
        return this.f57792v;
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

/* loaded from: /tmp/dex1/classes13.dex */
public final class v5m {

    /* renamed from: v */
    @NotNull
    private final String f58094v;

    /* renamed from: w */
    @NotNull
    private final String f58095w;

    /* renamed from: x */
    private final int f58096x;

    /* renamed from: y */
    private final boolean f58097y;

    /* renamed from: z */
    @NotNull
    private final EmailBusinessType f58098z;

    public v5m(@NotNull EmailBusinessType emailBusinessType, boolean z, int i, @NotNull String str, @NotNull String str2) {
        Intrinsics.checkNotNullParameter(emailBusinessType, "businessType");
        Intrinsics.checkNotNullParameter(str, "email");
        Intrinsics.checkNotNullParameter(str2, "pinCode");
        this.f58098z = emailBusinessType;
        this.f58097y = z;
        this.f58096x = i;
        this.f58095w = str;
        this.f58094v = str2;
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
        return this.f58098z == v5mVar.f58098z && this.f58097y == v5mVar.f58097y && this.f58096x == v5mVar.f58096x && Intrinsics.areEqual(this.f58095w, v5mVar.f58095w) && Intrinsics.areEqual(this.f58094v, v5mVar.f58094v);
    }

    public final int hashCode() {
        return (((((((this.f58098z.hashCode() * 31) + (this.f58097y ? 1231 : 1237)) * 31) + this.f58096x) * 31) + this.f58095w.hashCode()) * 31) + this.f58094v.hashCode();
    }

    @NotNull
    public final String toString() {
        return "RequestResult(businessType=" + this.f58098z + ", result=" + this.f58097y + ", code=" + this.f58096x + ", email=" + this.f58095w + ", pinCode=" + this.f58094v + ")";
    }

    /* renamed from: v */
    public final boolean m52180v() {
        return this.f58097y;
    }

    @NotNull
    /* renamed from: w */
    public final String m52181w() {
        return this.f58094v;
    }

    @NotNull
    /* renamed from: x */
    public final String m52182x() {
        return this.f58095w;
    }

    /* renamed from: y */
    public final int m52183y() {
        return this.f58096x;
    }

    @NotNull
    /* renamed from: z */
    public final EmailBusinessType m52184z() {
        return this.f58098z;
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

/* loaded from: /tmp/dex1/classes13.dex */
public interface vca {
    @Nullable
    /* renamed from: G0 */
    String mo36861G0();

    /* renamed from: H0 */
    long mo36862H0();

    /* renamed from: I0 */
    void mo36863I0();

    @Nullable
    /* renamed from: J0 */
    String mo36864J0();

    @NotNull
    CompatBaseActivity<?> getActivity();

    @Nullable
    String getCountryCode();

    @NotNull
    /* renamed from: k */
    EMailVerifyCodeEntrance mo36865k();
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
import sg.bigo.live.model.live.prepare.LivePrepareFragment;

/* loaded from: /tmp/dex1/classes13.dex */
public final class wcp {

    /* renamed from: v */
    @Nullable
    private ycp f59379v;

    /* renamed from: w */
    @Nullable
    private jmf f59380w;

    /* renamed from: x */
    @NotNull
    private final EMailVerifyCodeEntrance f59381x;

    /* renamed from: y */
    @NotNull
    private final ThirdLoginViewContainer f59382y;

    /* renamed from: z */
    @NotNull
    private final CompatBaseActivity<?> f59383z;

    public wcp(@NotNull CompatBaseActivity<?> compatBaseActivity, @NotNull ThirdLoginViewContainer thirdLoginViewContainer, @NotNull EMailVerifyCodeEntrance eMailVerifyCodeEntrance) {
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intrinsics.checkNotNullParameter(thirdLoginViewContainer, "thirdLoginViewContainer");
        Intrinsics.checkNotNullParameter(eMailVerifyCodeEntrance, "eEntrance");
        this.f59383z = compatBaseActivity;
        this.f59382y = thirdLoginViewContainer;
        this.f59381x = eMailVerifyCodeEntrance;
    }

    /* renamed from: z */
    public static void m53021z(wcp wcpVar, ycp ycpVar, omf omfVar) {
        Intrinsics.checkNotNullParameter(wcpVar, "this$0");
        Intrinsics.checkNotNullParameter(ycpVar, "$it");
        if (omfVar.y == -2) {
            wcpVar.f59383z.finish();
            LoginActivity loginActivityNj = LoginActivity.nj();
            if (loginActivityNj != null) {
                loginActivityNj.finish();
            }
            b.q(901, wcpVar.f59383z, -2);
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
    public final void m53022a() {
        ycp ycpVar;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
        if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f59379v) != null) {
            ycpVar.b();
        }
    }

    /* renamed from: b */
    public final void m53023b(@NotNull Bundle bundle) {
        ycp ycpVar;
        Intrinsics.checkNotNullParameter(bundle, "outState");
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
        if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f59379v) != null) {
            bundle.putInt(LivePrepareFragment.SAVE_KEY_AUTH_TYPE, ycpVar.y());
        }
        jmf jmfVar = this.f59380w;
        if (jmfVar == null || !jmfVar.isShowing()) {
            return;
        }
        bundle.putBoolean("key_state_third_login_dialog_show", true);
    }

    /* renamed from: c */
    public final void m53024c() {
        CompatBaseActivity<?> compatBaseActivity = this.f59383z;
        if (compatBaseActivity.m1()) {
            return;
        }
        if (this.f59380w == null) {
            if (this.f59379v == null) {
                this.f59379v = new ycp(compatBaseActivity, new vcp(), 100);
            }
            this.f59380w = new jmf(compatBaseActivity, this.f59379v);
        }
        ycp ycpVar = this.f59379v;
        if (ycpVar != null) {
            ycpVar.f("3");
        }
        jmf jmfVar = this.f59380w;
        if (jmfVar == null || jmfVar.isShowing()) {
            return;
        }
        jmfVar.show();
        enf.y().w(58);
    }

    /* renamed from: u */
    public final void m53025u(int i, int i2, @Nullable Intent intent) {
        ycp ycpVar;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
        if ((eMailVerifyCodeEntrance2 == eMailVerifyCodeEntrance || eMailVerifyCodeEntrance2 == EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) && (ycpVar = this.f59379v) != null) {
            ycpVar.a(i, i2, intent);
        }
    }

    /* renamed from: v */
    public final void m53026v(@Nullable Bundle bundle) {
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance = EMailVerifyCodeEntrance.OPERATION_VERIFY_LOGIN_PIN_CODE;
        ThirdLoginViewContainer thirdLoginViewContainer = this.f59382y;
        EMailVerifyCodeEntrance eMailVerifyCodeEntrance2 = this.f59381x;
        if (eMailVerifyCodeEntrance2 != eMailVerifyCodeEntrance && eMailVerifyCodeEntrance2 != EMailVerifyCodeEntrance.OPERATION_VERIFY_SIGN_UP_PIN_CODE) {
            thirdLoginViewContainer.setVisibility(8);
            return;
        }
        ycp ycpVar = this.f59379v;
        CompatBaseActivity<?> compatBaseActivity = this.f59383z;
        if (ycpVar == null) {
            this.f59379v = new ycp(compatBaseActivity, new vcp(), 100);
        }
        ycp ycpVar2 = this.f59379v;
        Intrinsics.checkNotNull(ycpVar2);
        ycpVar2.f("2");
        if (bundle != null) {
            int i = bundle.getInt(LivePrepareFragment.SAVE_KEY_AUTH_TYPE);
            ycp ycpVar3 = this.f59379v;
            if (ycpVar3 != null) {
                ycpVar3.d(i);
            }
        }
        final ycp ycpVar4 = this.f59379v;
        if (ycpVar4 != null) {
            thirdLoginViewContainer.i(ThirdLoginViewContainer.p, ycpVar4.w(), false);
            thirdLoginViewContainer.setEntryHandler(new ThirdLoginViewContainer.z() { // from class: video.like.ucp
                /* renamed from: y */
                public final void m51621y(omf omfVar) {
                    wcp.m53021z(this.f57354z, ycpVar4, omfVar);
                }
            });
        }
        thirdLoginViewContainer.setLineAndArrowParams(compatBaseActivity.getResources().getColor(2131099834), 2131237141);
    }

    /* renamed from: w */
    public final void m53027w() {
        jmf jmfVar = this.f59380w;
        if (jmfVar == null || !jmfVar.isShowing()) {
            return;
        }
        jmfVar.dismiss();
    }

    /* renamed from: x */
    public final void m53028x() {
        if (this.f59383z.m1()) {
            return;
        }
        jmf jmfVar = this.f59380w;
        if (jmfVar != null && jmfVar.isShowing()) {
            jmfVar.dismiss();
        }
        ycp ycpVar = this.f59379v;
        if (ycpVar != null) {
            ycpVar.f("2");
        }
    }

    /* renamed from: y */
    public final boolean m53029y() {
        jmf jmfVar = this.f59380w;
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

## video/like/z2e.java

Matched patterns: (?i)emailAddress|email.?pin|pinCode|checkMailPin|sendMailPin|verifyMail

~~~java
package video.like;

import com.yy.iheima.login.PinCodeVerifyActivity;
import sg.bigo.live.model.component.luckybox.uistate.dlg.LuckyBoxEditDialog;
import sg.bigo.live.model.live.p035pk.line.views.LineVSBoard;

/* loaded from: /tmp/dex2/classes5.dex */
public final /* synthetic */ class z2e implements Runnable {

    /* renamed from: y */
    public final /* synthetic */ Object f62062y;

    /* renamed from: z */
    public final /* synthetic */ int f62063z;

    public /* synthetic */ z2e(Object obj, int i) {
        this.f62063z = i;
        this.f62062y = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f62063z) {
            case 0:
                LineVSBoard.m27708V0((LineVSBoard) this.f62062y);
                break;
            case 1:
                ((LuckyBoxEditDialog) this.f62062y).lambda$onDialogCreated$6();
                break;
            case 2:
                PinCodeVerifyActivity.nj((PinCodeVerifyActivity) this.f62062y);
                break;
            default:
                ((hll) this.f62062y).m42854m(true);
                break;
        }
    }
}

~~~

## DIRECT TRACE: video/like/chi.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class chi implements k5b {

    /* renamed from: f */
    @NotNull
    public static final C12917z f38832f = new C12917z(null);

    /* renamed from: g */
    private static int f38833g = 1058068;

    /* renamed from: c */
    private int f38835c;

    /* renamed from: u */
    private byte f38837u;

    /* renamed from: v */
    private byte f38838v;

    /* renamed from: w */
    private byte f38839w;

    /* renamed from: y */
    private int f38841y;

    /* renamed from: z */
    @Nullable
    private String f38842z = "";

    /* renamed from: x */
    @Nullable
    private String f38840x = "";

    /* renamed from: b */
    @NotNull
    private t13 f38834b = new t13();

    /* renamed from: d */
    @NotNull
    private bd0 f38836d = new bd0();

    /* renamed from: video.like.chi$z */
    public static final class C12917z {
        public C12917z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m39322a(byte b) {
        this.f38839w = b;
    }

    /* renamed from: b */
    public final void m39323b(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f38834b = t13Var;
    }

    /* renamed from: c */
    public final void m39324c(int i) {
        this.f38835c = i;
    }

    /* renamed from: d */
    public final void m39325d(@Nullable String str) {
        this.f38842z = str;
    }

    /* renamed from: e */
    public final void m39326e(byte b) {
        this.f38837u = b;
    }

    /* renamed from: f */
    public final void m39327f(byte b) {
        this.f38838v = b;
    }

    /* renamed from: g */
    public final void m39328g(@Nullable String str) {
        this.f38840x = str;
    }

    /* renamed from: h */
    public final void m39329h(int i) {
        this.f38841y = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        h1l.b(this.f38842z, byteBuffer);
        byteBuffer.putInt(this.f38841y);
        h1l.b(this.f38840x, byteBuffer);
        byteBuffer.put(this.f38839w);
        byteBuffer.put(this.f38838v);
        byteBuffer.put(this.f38837u);
        this.f38834b.marshall(byteBuffer);
        byteBuffer.putInt(this.f38835c);
        this.f38836d.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f38841y;
    }

    public final void setSeq(int i) {
        this.f38841y = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f38842z) + 4 + h1l.z(this.f38840x) + 3;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f38834b;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4 + IProtocolCompat32.z.z(this.f38836d, true);
    }

    @NotNull
    public final String toString() {
        String str = this.f38842z;
        int i = this.f38841y;
        String str2 = this.f38840x;
        byte b = this.f38839w;
        byte b2 = this.f38838v;
        byte b3 = this.f38837u;
        return " PCS_64CheckEmailPinCodeReq{email=" + str + ",seqId=" + i + ",pinCode=" + str2 + ",businesstype=" + ((int) b) + ",needSalt=" + ((int) b2) + ",linkedStep=" + ((int) b3) + ",clientInfo=" + this.f38834b + ",clientVersionCode=" + this.f38835c + ",antibanClient=" + this.f38836d + "}";
    }

    /* renamed from: u */
    public final void m39330u(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f38836d = bd0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f38842z = b1l.z(byteBuffer);
            this.f38841y = byteBuffer.getInt();
            this.f38840x = b1l.z(byteBuffer);
            this.f38839w = byteBuffer.get();
            this.f38838v = byteBuffer.get();
            this.f38837u = byteBuffer.get();
            this.f38834b.unmarshall(byteBuffer);
            this.f38835c = byteBuffer.getInt();
            this.f38836d.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f38833g;
    }
}

~~~

## DIRECT TRACE: video/like/dhi.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class dhi implements k5b {

    /* renamed from: u */
    private static int f39724u;

    /* renamed from: w */
    @Nullable
    private byte[] f39726w;

    /* renamed from: y */
    private int f39728y;

    /* renamed from: z */
    private int f39729z;

    /* renamed from: x */
    @Nullable
    private String f39727x = "";

    /* renamed from: v */
    @NotNull
    private id0 f39725v = new id0();

    /* renamed from: video.like.dhi$z */
    public static final class C13023z {
        public C13023z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13023z(null);
        f39724u = 1058324;
    }

    /* renamed from: a */
    public final int m39996a() {
        return this.f39729z;
    }

    @Nullable
    /* renamed from: b */
    public final byte[] m39997b() {
        return this.f39726w;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f39729z);
        byteBuffer.putInt(this.f39728y);
        h1l.b(this.f39727x, byteBuffer);
        h1l.c(this.f39726w, byteBuffer);
        this.f39725v.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f39728y;
    }

    public final void setSeq(int i) {
        this.f39728y = i;
    }

    public final int size() {
        int iZ = 8 + h1l.z(this.f39727x) + h1l.w(this.f39726w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        id0 id0Var = this.f39725v;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(id0Var, true);
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckEmailPinCodeRes{resCode=" + this.f39729z + ",seqId=" + this.f39728y + ",pincodeCookie=" + this.f39727x + ",salt=" + this.f39726w + ",antibanServer=" + this.f39725v;
    }

    @Nullable
    /* renamed from: u */
    public final String m39998u() {
        return this.f39727x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39729z = byteBuffer.getInt();
            this.f39728y = byteBuffer.getInt();
            this.f39727x = b1l.z(byteBuffer);
            this.f39726w = h1l.k(byteBuffer);
            this.f39725v.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f39724u;
    }

    @NotNull
    /* renamed from: x */
    public final id0 m39999x() {
        return this.f39725v;
    }
}

~~~

## DIRECT TRACE: video/like/ghi.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class ghi implements k5b {

    /* renamed from: m */
    @NotNull
    public static final C13309z f43355m = new C13309z(null);

    /* renamed from: n */
    private static int f43356n = 1060884;

    /* renamed from: c */
    private int f43358c;

    /* renamed from: d */
    private int f43359d;

    /* renamed from: f */
    private int f43360f;

    /* renamed from: g */
    private short f43361g;

    /* renamed from: i */
    private byte f43363i;

    /* renamed from: x */
    private int f43370x;

    /* renamed from: z */
    private int f43372z;

    /* renamed from: y */
    @Nullable
    private String f43371y = "";

    /* renamed from: w */
    @NotNull
    private byte[] f43369w = new byte[0];

    /* renamed from: v */
    @Nullable
    private String f43368v = "";

    /* renamed from: u */
    @Nullable
    private String f43367u = "";

    /* renamed from: b */
    @Nullable
    private String f43357b = "";

    /* renamed from: h */
    @Nullable
    private String f43362h = "";

    /* renamed from: j */
    @NotNull
    private t13 f43364j = new t13();

    /* renamed from: k */
    @NotNull
    private bd0 f43365k = new bd0();

    /* renamed from: l */
    @NotNull
    private oe7 f43366l = new oe7();

    /* renamed from: video.like.ghi$z */
    public static final class C13309z {
        public C13309z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m42019a(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f43365k = bd0Var;
    }

    /* renamed from: b */
    public final void m42020b(int i) {
        this.f43370x = i;
    }

    /* renamed from: c */
    public final void m42021c(@Nullable String str) {
        this.f43362h = str;
    }

    /* renamed from: d */
    public final void m42022d(short s2) {
        this.f43361g = s2;
    }

    /* renamed from: e */
    public final void m42023e(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f43364j = t13Var;
    }

    /* renamed from: f */
    public final void m42024f(int i) {
        this.f43358c = i;
    }

    /* renamed from: g */
    public final void m42025g(@Nullable String str) {
        this.f43357b = str;
    }

    /* renamed from: h */
    public final void m42026h(@Nullable String str) {
        this.f43371y = str;
    }

    /* renamed from: i */
    public final void m42027i(@Nullable String str) {
        this.f43368v = str;
    }

    /* renamed from: j */
    public final void m42028j(@NotNull oe7 oe7Var) {
        Intrinsics.checkNotNullParameter(oe7Var, "<set-?>");
        this.f43366l = oe7Var;
    }

    /* renamed from: k */
    public final void m42029k(byte b) {
        this.f43363i = b;
    }

    /* renamed from: l */
    public final void m42030l(@Nullable String str) {
        this.f43367u = str;
    }

    /* renamed from: m */
    public final void m42031m(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f43369w = bArr;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f43372z);
        h1l.b(this.f43371y, byteBuffer);
        byteBuffer.putInt(this.f43370x);
        h1l.c(this.f43369w, byteBuffer);
        h1l.b(this.f43368v, byteBuffer);
        h1l.b(this.f43367u, byteBuffer);
        h1l.b(this.f43357b, byteBuffer);
        byteBuffer.putInt(this.f43358c);
        byteBuffer.putInt(this.f43359d);
        byteBuffer.putInt(this.f43360f);
        byteBuffer.putShort(this.f43361g);
        h1l.b(this.f43362h, byteBuffer);
        byteBuffer.put(this.f43363i);
        this.f43364j.marshall(byteBuffer);
        this.f43365k.marshall(byteBuffer);
        this.f43366l.marshall(byteBuffer);
        return byteBuffer;
    }

    /* renamed from: n */
    public final void m42032n(int i) {
        this.f43359d = i;
    }

    /* renamed from: o */
    public final void m42033o(int i) {
        this.f43372z = i;
    }

    /* renamed from: p */
    public final void m42034p(int i) {
        this.f43360f = i;
    }

    public final int seq() {
        return this.f43372z;
    }

    public final void setSeq(int i) {
        this.f43372z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f43371y) + 8 + h1l.w(this.f43369w) + h1l.z(this.f43368v) + h1l.z(this.f43367u) + h1l.z(this.f43357b) + 14 + h1l.z(this.f43362h) + 1;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f43364j;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + IProtocolCompat32.z.z(this.f43365k, true) + IProtocolCompat32.z.z(this.f43366l, true);
    }

    @NotNull
    public final String toString() {
        int i = this.f43372z;
        String str = this.f43371y;
        int i2 = this.f43370x;
        byte[] bArr = this.f43369w;
        String str2 = this.f43368v;
        String str3 = this.f43367u;
        String str4 = this.f43357b;
        int i3 = this.f43358c;
        int i4 = this.f43359d;
        int i5 = this.f43360f;
        short s2 = this.f43361g;
        String str5 = this.f43362h;
        byte b = this.f43363i;
        return " PCS_64EmailLoginReq{seqId=" + i + ",email=" + str + ",authtype=" + i2 + ",salt=" + bArr + ",encryptedPasswd=" + str2 + ",pinCode=" + str3 + ",devName=" + str4 + ",clientVersionCode=" + i3 + ",sdkVersion=" + i4 + ",userFlag=" + i5 + ",auxFlag=" + ((int) s2) + ",auxData=" + str5 + ",linkedStep=" + ((int) b) + ",clientInfo=" + this.f43364j + ",antibanClient=" + this.f43365k + ",extraClientInfo=" + this.f43366l + "}";
    }

    /* renamed from: u */
    public final short m42035u() {
        return this.f43361g;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f43372z = byteBuffer.getInt();
            this.f43371y = b1l.z(byteBuffer);
            this.f43370x = byteBuffer.getInt();
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f43369w = bArrK;
            this.f43368v = b1l.z(byteBuffer);
            this.f43367u = b1l.z(byteBuffer);
            this.f43357b = b1l.z(byteBuffer);
            this.f43358c = byteBuffer.getInt();
            this.f43359d = byteBuffer.getInt();
            this.f43360f = byteBuffer.getInt();
            this.f43361g = byteBuffer.getShort();
            this.f43362h = b1l.z(byteBuffer);
            this.f43363i = byteBuffer.get();
            this.f43364j.unmarshall(byteBuffer);
            this.f43365k.unmarshall(byteBuffer);
            this.f43366l.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f43356n;
    }
}

~~~

## DIRECT TRACE: video/like/ihi.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class ihi implements k5b {

    /* renamed from: h */
    @NotNull
    public static final C13500z f45431h = new C13500z(null);

    /* renamed from: i */
    private static int f45432i = 1059092;

    /* renamed from: b */
    private byte f45433b;

    /* renamed from: f */
    private int f45436f;

    /* renamed from: z */
    private int f45443z;

    /* renamed from: y */
    @Nullable
    private String f45442y = "";

    /* renamed from: x */
    @Nullable
    private String f45441x = "";

    /* renamed from: w */
    @Nullable
    private String f45440w = "";

    /* renamed from: v */
    @Nullable
    private String f45439v = "";

    /* renamed from: u */
    @NotNull
    private byte[] f45438u = new byte[0];

    /* renamed from: c */
    @NotNull
    private t13 f45434c = new t13();

    /* renamed from: d */
    @NotNull
    private oe7 f45435d = new oe7();

    /* renamed from: g */
    @NotNull
    private bd0 f45437g = new bd0();

    /* renamed from: video.like.ihi$z */
    public static final class C13500z {
        public C13500z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m43413a(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f45434c = t13Var;
    }

    /* renamed from: b */
    public final void m43414b(int i) {
        this.f45436f = i;
    }

    /* renamed from: c */
    public final void m43415c(@Nullable String str) {
        this.f45441x = str;
    }

    /* renamed from: d */
    public final void m43416d(@Nullable String str) {
        this.f45442y = str;
    }

    /* renamed from: e */
    public final void m43417e(@NotNull oe7 oe7Var) {
        Intrinsics.checkNotNullParameter(oe7Var, "<set-?>");
        this.f45435d = oe7Var;
    }

    /* renamed from: f */
    public final void m43418f(byte b) {
        this.f45433b = b;
    }

    /* renamed from: g */
    public final void m43419g(@Nullable String str) {
        this.f45440w = str;
    }

    /* renamed from: h */
    public final void m43420h(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<set-?>");
        this.f45438u = bArr;
    }

    /* renamed from: i */
    public final void m43421i(int i) {
        this.f45443z = i;
    }

    /* renamed from: j */
    public final void m43422j(@Nullable String str) {
        this.f45439v = str;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f45443z);
        h1l.b(this.f45442y, byteBuffer);
        h1l.b(this.f45441x, byteBuffer);
        h1l.b(this.f45440w, byteBuffer);
        h1l.b(this.f45439v, byteBuffer);
        h1l.c(this.f45438u, byteBuffer);
        byteBuffer.put(this.f45433b);
        this.f45434c.marshall(byteBuffer);
        this.f45435d.marshall(byteBuffer);
        byteBuffer.putInt(this.f45436f);
        this.f45437g.marshall(byteBuffer);
        return byteBuffer;
    }

    public final int seq() {
        return this.f45443z;
    }

    public final void setSeq(int i) {
        this.f45443z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f45442y) + 4 + h1l.z(this.f45441x) + h1l.z(this.f45440w) + h1l.z(this.f45439v) + h1l.w(this.f45438u) + 1;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f45434c;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + IProtocolCompat32.z.z(this.f45435d, true) + 4 + IProtocolCompat32.z.z(this.f45437g, true);
    }

    @NotNull
    public final String toString() {
        int i = this.f45443z;
        String str = this.f45442y;
        String str2 = this.f45441x;
        String str3 = this.f45440w;
        String str4 = this.f45439v;
        byte[] bArr = this.f45438u;
        byte b = this.f45433b;
        return " PCS_64EmailRegisterReq{seqId=" + i + ",email=" + str + ",devName=" + str2 + ",pincodeCookie=" + str3 + ",userPasswd=" + str4 + ",salt=" + bArr + ",linkedStep=" + ((int) b) + ",clientInfo=" + this.f45434c + ",extraClientInfo=" + this.f45435d + ",clientVersionCode=" + this.f45436f + ",antibanClient=" + this.f45437g + "}";
    }

    /* renamed from: u */
    public final void m43423u(@NotNull bd0 bd0Var) {
        Intrinsics.checkNotNullParameter(bd0Var, "<set-?>");
        this.f45437g = bd0Var;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f45443z = byteBuffer.getInt();
            this.f45442y = b1l.z(byteBuffer);
            this.f45441x = b1l.z(byteBuffer);
            this.f45440w = b1l.z(byteBuffer);
            this.f45439v = b1l.z(byteBuffer);
            byte[] bArrK = h1l.k(byteBuffer);
            Intrinsics.checkNotNullExpressionValue(bArrK, "unMarshallByteArray(...)");
            this.f45438u = bArrK;
            this.f45433b = byteBuffer.get();
            this.f45434c.unmarshall(byteBuffer);
            this.f45435d.unmarshall(byteBuffer);
            this.f45436f = byteBuffer.getInt();
            this.f45437g.unmarshall(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f45432i;
    }
}

~~~

## DIRECT TRACE: video/like/khi.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class khi implements k5b {

    /* renamed from: b */
    @NotNull
    public static final C13697z f47475b = new C13697z(null);

    /* renamed from: c */
    private static int f47476c = 1057044;

    /* renamed from: u */
    private int f47477u;

    /* renamed from: x */
    private byte f47480x;

    /* renamed from: y */
    private int f47481y;

    /* renamed from: z */
    @Nullable
    private String f47482z = "";

    /* renamed from: w */
    @Nullable
    private String f47479w = "";

    /* renamed from: v */
    @NotNull
    private t13 f47478v = new t13();

    /* renamed from: video.like.khi$z */
    public static final class C13697z {
        public C13697z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: a */
    public final void m44849a(@NotNull t13 t13Var) {
        Intrinsics.checkNotNullParameter(t13Var, "<set-?>");
        this.f47478v = t13Var;
    }

    /* renamed from: b */
    public final void m44850b(int i) {
        this.f47477u = i;
    }

    /* renamed from: c */
    public final void m44851c(@Nullable String str) {
        this.f47482z = str;
    }

    /* renamed from: d */
    public final void m44852d(@Nullable String str) {
        this.f47479w = str;
    }

    /* renamed from: e */
    public final void m44853e(int i) {
        this.f47481y = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        h1l.b(this.f47482z, byteBuffer);
        byteBuffer.putInt(this.f47481y);
        byteBuffer.put(this.f47480x);
        h1l.b(this.f47479w, byteBuffer);
        this.f47478v.marshall(byteBuffer);
        byteBuffer.putInt(this.f47477u);
        return byteBuffer;
    }

    public final int seq() {
        return this.f47481y;
    }

    public final void setSeq(int i) {
        this.f47481y = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f47482z) + 5 + h1l.z(this.f47479w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f47478v;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        String str = this.f47482z;
        int i = this.f47481y;
        byte b = this.f47480x;
        return " PCS_64GetEmailPinCodeReq{email=" + str + ",seqId=" + i + ",businesstype=" + ((int) b) + ",lang=" + this.f47479w + ",clientInfo=" + this.f47478v + ",clientVersionCode=" + this.f47477u + "}";
    }

    /* renamed from: u */
    public final void m44854u(byte b) {
        this.f47480x = b;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f47482z = b1l.z(byteBuffer);
            this.f47481y = byteBuffer.getInt();
            this.f47480x = byteBuffer.get();
            this.f47479w = b1l.z(byteBuffer);
            this.f47478v.unmarshall(byteBuffer);
            this.f47477u = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f47476c;
    }
}

~~~

## DIRECT TRACE: video/like/lhi.java

~~~java
package video.like;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex1/classes13.dex */
public final class lhi implements k5b {

    /* renamed from: x */
    private static int f48412x;

    /* renamed from: y */
    private int f48413y;

    /* renamed from: z */
    private int f48414z;

    /* renamed from: video.like.lhi$z */
    public static final class C13779z {
        public C13779z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13779z(null);
        f48412x = 1057300;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f48414z);
        byteBuffer.putInt(this.f48413y);
        return byteBuffer;
    }

    public final int seq() {
        return this.f48413y;
    }

    public final void setSeq(int i) {
        this.f48413y = i;
    }

    public final int size() {
        return 8;
    }

    @NotNull
    public final String toString() {
        return " PCS_64GetEmailPinCodeRes{resCode=" + this.f48414z + ",seqId=" + this.f48413y + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f48414z = byteBuffer.getInt();
            this.f48413y = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f48412x;
    }

    /* renamed from: x */
    public final int m45462x() {
        return this.f48414z;
    }
}

~~~

## DIRECT TRACE: video/like/nxl.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class nxl {

    /* renamed from: a */
    @NotNull
    private final UserRegisterInfo f50697a;

    /* renamed from: u */
    @NotNull
    private final CompatBaseActivity<?> f50698u;

    /* renamed from: v */
    private final long f50699v;

    /* renamed from: w */
    private long f50700w;

    /* renamed from: x */
    private int f50701x;

    /* renamed from: y */
    @Nullable
    private String f50702y;

    /* renamed from: z */
    @NotNull
    private final vca f50703z;

    /* renamed from: video.like.nxl$y */
    public static final class C13961y implements lea {

        /* renamed from: y */
        final /* synthetic */ int f50704y;

        C13961y(int i) {
            this.f50704y = i;
        }

        /* renamed from: Ff */
        public final void m47008Ff(final int i, @Nullable String str, @Nullable byte[] bArr) {
            final nxl nxlVar = nxl.this;
            if (nxlVar.f50698u.m1()) {
                return;
            }
            final int i2 = this.f50704y;
            qdp.w(new Runnable() { // from class: video.like.qxl
                @Override // java.lang.Runnable
                public final void run() {
                    int i3;
                    nxl nxlVar2 = nxlVar;
                    Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                    if (nxlVar2.f50698u.m1()) {
                        return;
                    }
                    enf enfVarY = enf.y();
                    EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = nxlVar2.f50703z.mo36865k();
                    Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
                    int i4 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
                    if (i4 != 1) {
                        i3 = 2;
                        if (i4 != 2 && i4 != 3) {
                            i3 = (i4 == 4 || i4 == 5) ? 3 : 0;
                        }
                    } else {
                        i3 = 1;
                    }
                    enfVarY.a(3, i3, 0L);
                    nxlVar2.f50698u.S0();
                    int i5 = i;
                    if (i5 == 409) {
                        return;
                    }
                    if (i5 == 420) {
                        pkp.w(p6m.z(i5, gn0.w()), 1);
                    } else {
                        qkn.z();
                        if (qkn.v()) {
                            qkn.u(nxlVar2.f50698u, true);
                        } else if (i5 == 521) {
                            nxlVar2.f50698u.Ui(0, p6m.z(i5, gn0.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
                        } else {
                            pkp.w(p6m.z(i5, gn0.w()), 1);
                        }
                    }
                    if (i5 == 524) {
                        nxlVar2.f50703z.mo36863I0();
                    }
                    if (i5 == 521) {
                        nxlVar2.f50702y = nxlVar2.f50703z.mo36861G0();
                        nxlVar2.f50701x = i2;
                        nxlVar2.f50700w = System.currentTimeMillis();
                    }
                }
            });
        }

        @Nullable
        public final IBinder asBinder() {
            return null;
        }

        /* renamed from: bb */
        public final void m47009bb(int i, @Nullable final String str, @Nullable final byte[] bArr) {
            final nxl nxlVar = nxl.this;
            if (nxlVar.f50698u.m1()) {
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
                    long jCurrentTimeMillis = (System.currentTimeMillis() - nxlVar2.f50703z.mo36862H0()) / 1000;
                    enf enfVarY = enf.y();
                    EMailVerifyCodeEntrance eMailVerifyCodeEntranceMo36865k = nxlVar2.f50703z.mo36865k();
                    Intrinsics.checkNotNullParameter(eMailVerifyCodeEntranceMo36865k, "entrance");
                    int i2 = k3m.f47167z[eMailVerifyCodeEntranceMo36865k.ordinal()];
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
                        nxl.m47001v(nxlVar2, nxlVar2.f50703z.mo36861G0(), nxlVar2.f50703z.mo36864J0(), str2, new byte[0], bArr2);
                    } else {
                        nxlVar2.f50698u.S0();
                        nxl.m47002w(nxlVar2, str2, new byte[0], bArr2);
                    }
                }
            });
        }
    }

    /* renamed from: video.like.nxl$z */
    public static final class C13962z {
        public C13962z(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    static {
        new C13962z(null);
    }

    public nxl(@NotNull vca vcaVar) {
        Intrinsics.checkNotNullParameter(vcaVar, "iBaseView");
        this.f50703z = vcaVar;
        this.f50702y = "";
        this.f50699v = TimeUnit.SECONDS.toMillis(15L);
        this.f50698u = vcaVar.getActivity();
        this.f50697a = new UserRegisterInfo();
    }

    /* renamed from: v */
    public static final void m47001v(nxl nxlVar, String str, String str2, String str3, byte[] bArr, byte[] bArr2) {
        UserRegisterInfo userRegisterInfo = nxlVar.f50697a;
        userRegisterInfo.email = str;
        vca vcaVar = nxlVar.f50703z;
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
            CompatBaseActivity<?> compatBaseActivity = nxlVar.f50698u;
            compatBaseActivity.S0();
            compatBaseActivity.finish();
            return;
        }
        enf enfVarY = enf.y();
        enfVarY.o("send_loginlbs_src", "10");
        enfVarY.w(224);
        s23.d(vcaVar.mo36861G0(), str3, "", bArr2, new pxl(nxlVar));
    }

    /* renamed from: w */
    public static final void m47002w(nxl nxlVar, String str, byte[] bArr, byte[] bArr2) {
        nxlVar.getClass();
        CompatBaseActivity<?> compatBaseActivity = nxlVar.f50698u;
        Intent intent = new Intent((Context) compatBaseActivity, (Class<?>) SignupPwActivity.class);
        vca vcaVar = nxlVar.f50703z;
        intent.putExtra("email", vcaVar.mo36861G0());
        intent.putExtra("pinCode", vcaVar.mo36864J0());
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
        String strMo36861G0 = vcaVar.mo36861G0();
        String countryCode = vcaVar.getCountryCode();
        String strMo36864J0 = vcaVar.mo36864J0();
        zVar.getClass();
        Intrinsics.checkNotNullParameter(compatBaseActivity, "activity");
        Intent intent2 = new Intent((Context) compatBaseActivity, (Class<?>) SimplifyPwSettingActivity.class);
        intent2.putExtra("extra_key_pw_setting_helper_from", 17);
        intent2.putExtra("email", strMo36861G0);
        intent2.putExtra("pinCode", strMo36864J0);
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
    public final void m47006c() {
        vl0.y(4);
        CompatBaseActivity<?> compatBaseActivity = this.f50698u;
        compatBaseActivity.S0();
        SimplifyPwSettingActivity.z zVar = SimplifyPwSettingActivity.l0;
        UserRegisterInfo userRegisterInfo = this.f50697a;
        SimplifyPwSettingActivity.z.x(zVar, this.f50698u, 11, userRegisterInfo.email, EmailBusinessType.TYPE_REGISTER, userRegisterInfo.pinCode);
        compatBaseActivity.finish();
    }

    /* renamed from: d */
    public final void m47007d() throws NumberFormatException {
        int i;
        vca vcaVar = this.f50703z;
        if (TextUtils.isEmpty(vcaVar.mo36864J0()) || TextUtils.isEmpty(vcaVar.mo36861G0())) {
            pkp.z(2131891373, 1);
            return;
        }
        try {
            String strMo36864J0 = vcaVar.mo36864J0();
            Intrinsics.checkNotNull(strMo36864J0);
            i = Integer.parseInt(strMo36864J0);
        } catch (Exception unused) {
            i = 0;
        }
        CompatBaseActivity<?> compatBaseActivity = this.f50698u;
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
        if (i == this.f50701x && Intrinsics.areEqual(vcaVar.mo36861G0(), this.f50702y) && System.currentTimeMillis() - this.f50700w <= this.f50699v) {
            compatBaseActivity.Ui(0, p6m.z(521, gn0.w()), (MaterialDialog.a) null, (DialogInterface.OnDismissListener) null);
            return;
        }
        if (ijq.x()) {
            compatBaseActivity.mf(2131893378);
        } else {
            compatBaseActivity.mf(2131892279);
        }
        try {
            ktd.z(vcaVar.mo36861G0(), vcaVar.mo36864J0(), EmailBusinessType.TYPE_REGISTER.getValue(), new C13961y(i));
        } catch (YYServiceUnboundException unused2) {
            compatBaseActivity.S0();
        }
    }
}

~~~

## DIRECT TRACE: video/like/pxl.java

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

/* loaded from: /tmp/dex1/classes13.dex */
public final class pxl implements zua {

    /* renamed from: z */
    final /* synthetic */ nxl f52764z;

    pxl(nxl nxlVar) {
        this.f52764z = nxlVar;
    }

    /* renamed from: Wc */
    public final void m48469Wc(final int i, boolean z, @Nullable String str, @Nullable final String str2, @Nullable Map map) {
        hrp.x("RegisterHelper", "registerWithPinCode onOpFailed error:" + i + ", data:" + str);
        final nxl nxlVar = this.f52764z;
        qdp.w(new Runnable() { // from class: video.like.oxl
            @Override // java.lang.Runnable
            public final void run() {
                nxl nxlVar2 = nxlVar;
                Intrinsics.checkNotNullParameter(nxlVar2, "this$0");
                int i2 = i;
                b.C(i2);
                nxlVar2.f50698u.S0();
                if (i2 == 420) {
                    SignupPwActivity.sj(nxlVar2.f50698u);
                } else if (i2 == 524) {
                    pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                    CompatBaseActivity compatBaseActivity = nxlVar2.f50698u;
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
                        sf3Var.m50262f(str3);
                        if (sf3Var.m50264v() != null) {
                            h0.i0(sf3Var, nxlVar2.f50698u);
                        } else {
                            pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                        }
                    } catch (Exception unused) {
                        hrp.x("USER_COMPLAIN", "doLogin:no complain :parse fail");
                        pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                    }
                } else if (i2 == 465) {
                    LoginCommonErrorDialogKt.z(nxlVar2.f50698u, c8m.d(2131890654));
                } else if (i2 != 466) {
                    pkp.w(p6m.z(i2, nxlVar2.f50698u), 1);
                } else {
                    LoginCommonErrorDialogKt.z(nxlVar2.f50698u, c8m.d(2131890653));
                }
                nxlVar2.f50703z.mo36863I0();
                if (i2 == 13 && Utils.L(nxlVar2.f50698u)) {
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
    public final void m48470f4(@Nullable Map<Object, Object> map) {
        hrp.u("RegisterHelper", "registerWithPinCode onOpSuccess");
        nxl nxlVar = this.f52764z;
        if (nxlVar.f50698u.m1()) {
            return;
        }
        try {
            yk3.G(nxlVar.f50697a, (String) null);
        } catch (YYServiceUnboundException unused) {
        }
        b.I(100, true);
        nxlVar.m47006c();
        enf.y().w(364);
        b.M();
        w82.y().getClass();
        w82.b("email");
        CompatBaseActivity compatBaseActivity = nxlVar.f50698u;
        Intrinsics.checkNotNullParameter(compatBaseActivity, "context");
        Bundle bundle = new Bundle();
        bundle.putString("isNewUser", "1");
        bundle.putString("loginType", "100");
        AppEventsLogger.f1421y.getClass();
        AppEventsLogger.C0556z.m1367y(compatBaseActivity).m1365y(bundle, "AdEvent_Login");
        CompatBaseActivity unused2 = nxlVar.f50698u;
        hnf.y(11);
    }

    /* renamed from: z4 */
    public final void m48471z4() {
    }
}

~~~
