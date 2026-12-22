# Email OTP RPC transport trace

## ktd.x(
Matches: 4

### sg/bigo/maillogin/verifycode/MailPinCodeVerifyActivity.java lines 584-623
~~~java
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
~~~

### sg/bigo/maillogin/bind/C12520v.java lines 44-83
~~~java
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
~~~

### sg/bigo/maillogin/pwdLogin/C12551u.java lines 252-291
~~~java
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
~~~

### sg/bigo/maillogin/pwdLogin/C12556z.java lines 67-106
~~~java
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

~~~

## ktd.z(
Matches: 2

### video/like/nxl.java lines 293-310
~~~java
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

### video/like/s4q.java lines 155-172
~~~java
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

## s23.c(
Matches: 1

### sg/bigo/maillogin/verifycode/MailLoginHelper.java lines 184-223
~~~java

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
~~~

## s23.d(
Matches: 1

### video/like/nxl.java lines 203-242
~~~java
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
~~~

## PCS_64GetEmailPinCodeReq
Matches: 1

### video/like/khi.java lines 96-134
~~~java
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

## PCS_64CheckEmailPinCodeReq
Matches: 1

### video/like/chi.java lines 127-166
~~~java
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
~~~

## PCS_64EmailRegisterReq
Matches: 1

### video/like/ihi.java lines 152-191
~~~java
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
~~~

## PCS_64EmailLoginReq
Matches: 1

### video/like/ghi.java lines 210-249
~~~java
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
~~~

## YYServiceUnboundException
Matches: 654

### video/like/ehe.java lines 1-35
~~~java
package video.like;

import android.content.Context;
import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.view.View;
import com.yy.iheima.outlets.YYServiceUnboundException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.kt.common.DisplayUtilsKt;
import sg.bigo.live.download.y;
import sg.bigo.live.image.webp.WebpImageView;
import sg.bigo.live.image.webp.u;
import sg.bigo.live.image.webp.x;
import sg.bigo.live.imchat.videomanager.z;
import sg.bigo.live.model.live.LiveCameraOwnerActivity;
import sg.bigo.live.model.live.LiveVideoViewerActivity;
import sg.bigo.live.model.live.floatwindow.LiveFloatWindowService;
import sg.bigo.live.model.live.forevergame.protol.RoomInfoData;
import sg.bigo.live.model.live.list.C9076p;
import sg.bigo.live.model.live.prepare.LivePrepareFragment;
import sg.bigo.live.model.live.theme.ThemeLiveVideoViewerActivity;
import sg.bigo.live.model.live.utils.LiveAudienceEnterRoomUtils;
import sg.bigo.live.produce.publish.i0;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.room.stat.c;
import sg.bigo.live.uid.Uid;
import video.like.jhe;
import video.like.khe;

~~~

### video/like/ehe.java lines 186-225
~~~java
            bundle.putString("mic_name", strM44239x);
            String strM44241z = c13596x.m44241z();
            if (strM44241z == null) {
                strM44241z = "";
            }
            bundle.putString("mic_avatar", strM44241z);
            try {
                String strI = yk3.i();
                if (strI != null) {
                    Intrinsics.checkNotNull(strI);
                    str = strI;
                }
            } catch (YYServiceUnboundException unused) {
            }
            bundle.putString(RoomInfoData.KEY_AVATAR, str);
        }
        jhe.C13594v c13594v = this.f40752w;
        if (c13594v != null) {
            bundle.putBoolean("extra_lock_room", true);
            bundle.putInt("secret_type", c13594v.m44232y());
            bundle.putLong("secret_info", c13594v.m44233z());
        }
        jhe.C13597y c13597y = this.f40750u;
        if (c13597y != null) {
            bundle.putInt("key_live_open_gift_panel", c13597y.m44244z());
            bundle.putInt("key_live_open_gift_source", c13597y.m44243y());
            bundle.putLong("key_live_open_gift_panel_target_room", c13597y.m44242x());
        }
        String str2 = this.f40746a;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                bundle.putString(LivePrepareFragment.SAVE_KEY_TOPIC, str2);
            }
        }
        jhe.C13598z c13598z = this.f40751v;
        if (c13598z != null) {
            bundle.putString("live_orderid", c13598z.m44246z());
~~~

### video/like/ehe.java lines 363-402
~~~java
                            tdmVar.W(mheVar.m46096w());
                            tdmVar.R(0);
                            tdmVar.d0(yk3.A());
                            tdmVar.O(false);
                            tdmVar.V(false);
                            tdmVar.f0(true);
                            tdmVar.X(false);
                            tdmVar.S(false);
                            tdmVar.c0("");
                            tdmVar.g0(uye.f57892d, lhe.m45460y(mheVar.m46098y(), bundleM40597y), uye.m52053u(uye.f57892d, bundleM40597y));
                            uye.m52058z(mheVar.m46097x());
                            t9b.w().S(tdmVar);
                        } catch (YYServiceUnboundException unused) {
                        }
                    }
                    if (mheVar.m46098y() != 0) {
                        c.t().S(mheVar.m46098y());
                    }
                    try {
                        Context contextM46099z = mheVar.m46099z();
                        Intent intent = new Intent(mheVar.m46099z(), (Class<?>) ThemeLiveVideoViewerActivity.class);
                        Bundle bundle = this.f40749d;
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundleM40597y.putAll(bundle);
                        bundleM40597y.putInt("extra_live_video_owner_info", mheVar.m46096w());
                        bundleM40597y.putLong("extra_live_video_id", mheVar.m46097x());
                        bundleM40597y.putInt("entrance", mheVar.m46098y());
                        intent.putExtras(bundleM40597y);
                        intent.setFlags(603979776);
                        contextM46099z.startActivity(intent);
                        tjf.x("LiveEnterBuilder", "createViewerActivity() -> ThemeLiveVideoViewerActivity success");
                        i = 0;
                    } catch (Exception e) {
                        eva.z(e, "createViewerActivity() -> ThemeLiveVideoViewerActivity e: ", "LiveEnterBuilder");
                        i = 2;
                        bde.m38524k().m38536J(true);
                        qdp.v(new dhe(), 800L);
                        iM40596x = i;
~~~

### video/like/jgh.java lines 3-42
~~~java
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.p007o.zzz.imchat.chat.quickemoji.QuickEmojiReplyHelperKt;
import com.p007o.zzz.imchat.chat.viewholder.clickaction.ClickUtilsExtKt;
import com.p007o.zzz.imchat.data.PayloadInfo;
import com.p007o.zzz.imchat.recall.C3327y;
import com.p007o.zzz.imchat.utils.C3332x;
import com.p012ss.android.ttvecamera.TECameraResult;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import m.x.compat.tasks.TaskTypeCompat;
import org.json.JSONObject;
import p017j$.util.Objects;
import sg.bigo.core.apicache.GsonHelper;
import sg.bigo.core.eventbus.y;
import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
import sg.bigo.live.community.mediashare.customemoji.CustomEmojiUtil;
import sg.bigo.live.config.CloudSettingsDelegate;
import sg.bigo.live.imchat.datatypes.BGAtlasShareMessage;
import sg.bigo.live.imchat.datatypes.BGIncomeNotifyMessage;
import sg.bigo.live.imchat.datatypes.BGNoticeMessage;
import sg.bigo.live.imchat.datatypes.BGQuickEmojiReplyMessage;
import sg.bigo.live.imchat.datatypes.BGScamNoticeMessage;
import sg.bigo.live.imchat.datatypes.BGTopicShareMessage;
import sg.bigo.live.imchat.datatypes.BGVideoShareMessage;
import sg.bigo.live.model.component.luckybox.dialog.LuckyBoxAnimDialog;
import sg.bigo.live.pref.C10764z;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.storage.x;
import sg.bigo.sdk.exchangekey.SignUtil;
import sg.bigo.sdk.groupchat.datatype.GroupMember;
~~~

### video/like/jgh.java lines 562-601
~~~java
                    arrayList.clear();
                    arrayList.addAll(linkedHashSet);
                    arrayList.toString();
                    int[] iArr = new int[arrayList.size()];
                    Iterator it = arrayList.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        iArr[i5] = ((Integer) it.next()).intValue();
                        i5++;
                    }
                    try {
                        v7l.m52232a(iArr, new pgh(jghVar));
                    } catch (YYServiceUnboundException unused4) {
                    }
                }
                up2 up2Var = ((z) gt2Var).u;
                if (z && !TextUtils.equals(up2Var.p(), "1") && !TextUtils.equals(up2Var.p(), "1")) {
                    long j = ((z) gt2Var).z;
                    up2Var.getClass();
                    pu1.R(j, "extra_data9", "1");
                }
                if (!z && !gt2Var.m() && !gt2Var.m()) {
                    long j2 = ((z) gt2Var).z;
                    up2Var.getClass();
                    pu1.R(j2, "extra_data0", "1");
                }
                if (z2) {
                    long j3 = ((z) gt2Var).z;
                    up2Var.getClass();
                    i = 1;
                    pu1.R(j3, "extra_data11", String.valueOf(1));
                } else {
                    i = 1;
                }
                if (z3) {
                    long j4 = ((z) gt2Var).z;
                    up2Var.getClass();
                    pu1.R(j4, "extra_data12", String.valueOf(i));
                }
                if (zVar != null) {
~~~

### video/like/jgh.java lines 663-702
~~~java
        return f46510e;
    }

    /* renamed from: a */
    public final String m44196a() {
        return new String(SignUtil.getSecPass());
    }

    /* renamed from: b */
    public final sg.bigo.sdk.message.service.z m44197b() {
        try {
            return vbs.g0();
        } catch (YYServiceUnboundException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public final pm4 m44198h() {
        return this.f46512a;
    }

    /* renamed from: i */
    public final qlg m44199i() {
        return this.f46517v;
    }

    /* renamed from: j */
    public final ze9 m44200j() {
        return this.f46519x;
    }

    /* renamed from: k */
    public final rna m44201k() {
        return this.f46518w;
    }

    /* renamed from: m */
    public final vr2 m44202m() {
        return this.f46520y;
~~~

### video/like/h89.java lines 1-31
~~~java
package video.like;

import android.text.TextUtils;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.model.component.gift.GiftSendParams;
import sg.bigo.live.model.component.gift.GiftSource;
import sg.bigo.live.model.component.gift.bean.GiftTab;
import sg.bigo.live.model.component.gift.bean.VGiftInfoBean;
import sg.bigo.live.model.live.mystical.MysticalManager;
import sg.bigo.live.model.utils.GiftUtils;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.room.SessionState;
import video.like.qur;

@SourceDebugExtension({"SMAP\nGiftSendUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftSendUtils.kt\nsg/bigo/live/model/component/gift/GiftSendUtils\n+ 2 ObjectExtension.kt\nsg/bigo/live/util/ObjectExtensionKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n62#2,5:209\n1#3:214\n*S KotlinDebug\n*F\n+ 1 GiftSendUtils.kt\nsg/bigo/live/model/component/gift/GiftSendUtils\n*L\n100#1:209,5\n*E\n"})
/* loaded from: /tmp/dex2/classes5.dex */
public final class h89 {
    @Nullable
    /* renamed from: x */
    public static LinkedHashMap m42625x(@Nullable String str, int i, int i2, @NotNull GiftSource giftSource, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable GiftSendParams giftSendParams) throws JSONException {
        VGiftInfoBean gift;
        Integer giftParentTabId;
~~~

### video/like/h89.java lines 42-81
~~~java
            linkedHashMap.put("fansgrouprole", String.valueOf(i));
            String strU = ceq.u(yk3.l());
            Intrinsics.checkNotNullExpressionValue(strU, "userAuthDataToJson(...)");
            linkedHashMap.put("PGC", strU);
            qur.C14246z c14246z = qur.f53688e;
            linkedHashMap.put("wealth_level", String.valueOf(c14246z.m49083z().m49069a()));
            linkedHashMap.put("wealth_vip", c14246z.m49083z().m49070b() ? "1" : MakeCommonException.ERROR_CODE_OTHER);
            String strY = e71.y();
            if (!TextUtils.isEmpty(strY)) {
                Intrinsics.checkNotNull(strY);
                linkedHashMap.put("photoframe", strY);
            }
        } catch (YYServiceUnboundException unused) {
        }
        try {
            m42627z(i2, linkedHashMap);
        } catch (Exception unused2) {
        }
        if (str2 != null && !StringsKt.L(str2) && ((str3 != null && !StringsKt.L(str3)) || (str4 != null && !StringsKt.L(str4)))) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("live_id", Utils.j0(t9b.c().getSessionId()));
                jSONObject.put("room_id", Utils.j0(t9b.c().roomId()));
                if (str3 == null) {
                    str3 = MakeCommonException.ERROR_CODE_OTHER;
                }
                jSONObject.put("order_id", str3);
                jSONObject.put("dispatch_id", str2);
                if (str4 == null) {
                    str4 = MakeCommonException.ERROR_CODE_OTHER;
                }
                jSONObject.put("live_orderid", str4);
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put("boost_info", string);
            } catch (Exception unused3) {
            }
        }
        String strI0 = Utils.i0(t9b.c().ownerUid());
        Intrinsics.checkNotNullExpressionValue(strI0, "toUnsignedString(...)");
~~~

### video/like/e4l.java lines 1-32
~~~java
package video.like;

import androidx.annotation.NonNull;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import material.core.DialogAction;
import material.core.MaterialDialog;
import sg.bigo.live.bigostat.info.stat.u;
import sg.bigo.live.manager.video.x;

/* loaded from: /tmp/dex2/classes5.dex */
public final class e4l {

    /* renamed from: video.like.e4l$z */
    final class C13089z implements MaterialDialog.a {

        /* renamed from: w */
        final /* synthetic */ o7b f40425w;

        /* renamed from: x */
        final /* synthetic */ long[] f40426x;

        /* renamed from: y */
        final /* synthetic */ long f40427y;

        /* renamed from: z */
        final /* synthetic */ boolean f40428z;

        C13089z(boolean z, CompatBaseActivity compatBaseActivity, long j, long[] jArr, o7b o7bVar) {
            this.f40428z = z;
            this.f40427y = j;
            this.f40426x = jArr;
~~~

### video/like/e4l.java lines 34-51
~~~java
        }

        /* renamed from: x */
        public final void m40429x(@NonNull MaterialDialog materialDialog, @NonNull DialogAction dialogAction) {
            if (dialogAction == DialogAction.POSITIVE) {
                u.w().d(yek.y(this.f40428z), 7);
                if (!sph.a()) {
                    pkp.z(2131892121, 0);
                    return;
                }
                try {
                    x.r0(this.f40427y, this.f40426x, new f4l(this.f40425w));
                } catch (YYServiceUnboundException unused) {
                }
            }
        }
    }
}
~~~

### video/like/fe4.java lines 1-32
~~~java
package video.like;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.Locale;
import sg.bigo.live.produce.record.cutme.model.CutMeFetchErrorType;
import sg.bigo.live.produce.record.cutme.model.CutMeFetchException;

/* loaded from: /tmp/dex1/classes34.dex */
public final class fe4 {

    /* renamed from: z */
    @NonNull
    private Context f42101z;

    public fe4(@NonNull Context context) {
        context.getClass();
        this.f42101z = context;
    }

    /* renamed from: x */
    public static void m41143x(fe4 fe4Var, ArrayList arrayList, ArrayList arrayList2, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(sp7.m50420z(fe4Var.f42101z), new ee4(fe4Var, arrayList, arrayList2, sioVar));
        } catch (YYServiceUnboundException e) {
~~~

### video/like/fe4.java lines 20-59
~~~java
        this.f42101z = context;
    }

    /* renamed from: x */
    public static void m41143x(fe4 fe4Var, ArrayList arrayList, ArrayList arrayList2, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(sp7.m50420z(fe4Var.f42101z), new ee4(fe4Var, arrayList, arrayList2, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }

    /* renamed from: y */
    public static void m41144y(fe4 fe4Var, int i, int i2, byte b, ArrayList arrayList, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            bpi bpiVarN = up7.N(fe4Var.f42101z, i, i2, 20, b);
            hrp.u("CutMeRemoteSource", String.format(Locale.getDefault(), "FetchList, req: %s", bpiVarN));
            s1l.v().y(bpiVarN, new ce4(fe4Var, arrayList, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }

    /* renamed from: z */
    public static void m41145z(fe4 fe4Var, int i, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        hrp.z("CutMeRemoteSource", "Fetch Group Name, group id = " + i);
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
~~~

### video/like/fe4.java lines 36-67
~~~java

    /* renamed from: y */
    public static void m41144y(fe4 fe4Var, int i, int i2, byte b, ArrayList arrayList, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            bpi bpiVarN = up7.N(fe4Var.f42101z, i, i2, 20, b);
            hrp.u("CutMeRemoteSource", String.format(Locale.getDefault(), "FetchList, req: %s", bpiVarN));
            s1l.v().y(bpiVarN, new ce4(fe4Var, arrayList, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }

    /* renamed from: z */
    public static void m41145z(fe4 fe4Var, int i, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        hrp.z("CutMeRemoteSource", "Fetch Group Name, group id = " + i);
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(up7.N(fe4Var.f42101z, i, 0, 0, (byte) 0), new de4(fe4Var, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }
}
~~~

### video/like/fe4.java lines 51-67
~~~java
    }

    /* renamed from: z */
    public static void m41145z(fe4 fe4Var, int i, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        hrp.z("CutMeRemoteSource", "Fetch Group Name, group id = " + i);
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(up7.N(fe4Var.f42101z, i, 0, 0, (byte) 0), new de4(fe4Var, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }
}
~~~

### video/like/qjb.java lines 3-42
~~~java
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.o.zzz.dynamicmodule.im.TimelineParams;
import com.p007o.zzz.imchat.chat.view.TempChatHistoryActivity;
import com.p007o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.p007o.zzz.imchat.groupchat.GroupTimelineActivity;
import com.yy.iheima.deeplink.DeepLinkItem;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.startup.MainActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import sg.bigo.live.baggage.BaggageActivity;
import sg.bigo.live.home.tab.EMainTab;
import sg.bigo.live.share.InviteFriendsActivity;
import sg.bigo.live.storage.x;
import video.like.amb;
import video.like.bmb;

/* loaded from: /tmp/dex1/classes29.dex */
public final class qjb extends bp4 {

    /* renamed from: z */
    private ArrayList f53394z;

    /* renamed from: y */
    private static DeepLinkItem f53393y = new C14222z("likevideo://invitefriends[/]?(\\?.*)?");

    /* renamed from: x */
    private static DeepLinkItem f53392x = new C14221y("likevideo://sendtofriends[/]?(\\?.*)?");

    /* renamed from: w */
    private static DeepLinkItem f53391w = new C14220x("likevideo://createfansgroup[/]?(\\?.*)?");

    /* renamed from: v */
    private static DeepLinkItem f53390v = new C14219w("likevideo://chathistory[/]?(\\?.*)?");
~~~

### video/like/qjb.java lines 201-240
~~~java
                }
                if (ae3.y(j)) {
                    return;
                }
                if (lnq.w(b)) {
                    TimelineParams timelineParamsBackToLast = new TimelineParams().chatId(j).backToLast(z);
                    GroupTimelineActivity.f9590W0.getClass();
                    GroupTimelineActivity.C3018z.m8790z(activity, timelineParamsBackToLast);
                } else {
                    int i = (int) j;
                    try {
                        zm0.w(new int[]{i}, fkq.g(), new rjb(this, activity, str, i, z));
                    } catch (YYServiceUnboundException unused) {
                    }
                }
            } catch (NumberFormatException unused2) {
                MainActivity.Ej(activity, wwo.v(), (Intent) null);
            }
        }
    }

    /* renamed from: video.like.qjb$w */
    final class C14219w extends DeepLinkItem {
        /* renamed from: x */
        public final boolean m48853x(String str) {
            return true;
        }

        /* renamed from: z */
        public final void m48854z(Activity activity, String str, Intent intent) {
            if (x.a()) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_deeplink_url", str);
                intent2.putExtra("key_home_ring_source", 2);
                intent2.putExtra("key_home_ring_type", 1);
                intent2.putExtra("key_home_ring_tab_index", 0);
                MainActivity.Ej(activity, EMainTab.RING.getTabName(), intent2);
                return;
            }
            int i = "1".equals(Uri.parse(str).getQueryParameter("inside")) ? 3 : 2;
~~~

### video/like/j7f.java lines 1-31
~~~java
package video.like;

import androidx.annotation.Nullable;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import sg.bigo.live.model.live.p035pk.VSHelper;
import sg.bigo.live.model.live.p035pk.line.views.C9880u;
import sg.bigo.live.pref.C10764z;

/* loaded from: /tmp/dex2/classes5.dex */
public final class j7f {

    /* renamed from: z */
    public static final ArrayList<String> f46271z;

    /* renamed from: video.like.j7f$z */
    final class C13566z extends z5m<roj> {
        final /* synthetic */ z5m val$callback;

        C13566z(z5m z5mVar) {
            this.val$callback = z5mVar;
        }

        public void onUIFail(Throwable th, int i) {
            z5m z5mVar = this.val$callback;
            if (z5mVar != null) {
                z5mVar.onUIFail(th, i);
            }
        }
~~~

### video/like/j7f.java lines 43-82
~~~java
        f46271z = arrayList;
        arrayList.add("nick_name");
        arrayList.add("data1");
        arrayList.add("country");
    }

    /* renamed from: y */
    public static void m44036y(@Nullable C9880u c9880u) {
        int iSelfUid = t9b.c().selfUid();
        if (iSelfUid == 0) {
            try {
                iSelfUid = yk3.A();
            } catch (YYServiceUnboundException unused) {
            }
        }
        int i = iSelfUid;
        VSHelper.f27067d.getClass();
        VSHelper vSHelperM27280z = VSHelper.C9679z.m27280z();
        int i2 = t9b.v().u().mPkUid;
        k7f k7fVar = new k7f(c9880u);
        vSHelperM27280z.getClass();
        Intrinsics.checkNotNullParameter(k7fVar, "callback");
        VSHelper.m27260o(i, i2, 0, 5, null, k7fVar);
    }

    /* renamed from: z */
    public static void m44037z(int i, boolean z, @Nullable z5m<roj> z5mVar) {
        int iSelfUid = t9b.c().selfUid();
        if (iSelfUid == 0) {
            try {
                iSelfUid = yk3.A();
            } catch (YYServiceUnboundException unused) {
            }
        }
        int i2 = iSelfUid;
        int i3 = i == 4 ? 300 : 0;
        if (i == 2) {
            int iM44346v = C10764z.m29909A().f41043W0.m44346v();
            i3 = iM44346v > 0 ? iM44346v : 300;
        }
~~~

### video/like/j7f.java lines 62-94
~~~java
        k7f k7fVar = new k7f(c9880u);
        vSHelperM27280z.getClass();
        Intrinsics.checkNotNullParameter(k7fVar, "callback");
        VSHelper.m27260o(i, i2, 0, 5, null, k7fVar);
    }

    /* renamed from: z */
    public static void m44037z(int i, boolean z, @Nullable z5m<roj> z5mVar) {
        int iSelfUid = t9b.c().selfUid();
        if (iSelfUid == 0) {
            try {
                iSelfUid = yk3.A();
            } catch (YYServiceUnboundException unused) {
            }
        }
        int i2 = iSelfUid;
        int i3 = i == 4 ? 300 : 0;
        if (i == 2) {
            int iM44346v = C10764z.m29909A().f41043W0.m44346v();
            i3 = iM44346v > 0 ? iM44346v : 300;
        }
        HashMap map = new HashMap();
        if (i == 2 && z) {
            map.put("friend_auto_invite", "1");
        }
        VSHelper.f27067d.getClass();
        VSHelper vSHelperM27280z = VSHelper.C9679z.m27280z();
        int i4 = t9b.v().u().mPkUid;
        C13566z c13566z = new C13566z(z5mVar);
        vSHelperM27280z.getClass();
        VSHelper.m27260o(i2, i4, i3, 1, map, c13566z);
    }
}
~~~

### video/like/xch.java lines 1-33
~~~java
package video.like;

import android.os.RemoteException;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.module.videocommunity.data.SMusicDetailInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import sg.bigo.live.manager.video.x;
import sg.bigo.live.produce.record.music.musiclist.MusicSearchFragment;
import video.like.ul2;

/* loaded from: /tmp/dex2/classes16.dex */
public final class xch extends z implements ul2.y {

    /* renamed from: u */
    private gi8 f60325u;

    /* renamed from: w */
    private MusicSearchFragment f60327w;

    /* renamed from: x */
    private ul2 f60328x;

    /* renamed from: z */
    public ObservableBoolean f60330z = new ObservableBoolean(false);

    /* renamed from: y */
    public ObservableBoolean f60329y = new ObservableBoolean(false);

    /* renamed from: v */
~~~

### video/like/xch.java lines 114-134
~~~java
        }
        if (this.f60322c || z) {
            return;
        }
        this.f60322c = true;
        j5mVar.f46214x++;
        if (j5mVar.f46213w == 0) {
            j5mVar.f46215y = 0;
            j5mVar.f46207c = null;
        }
        try {
            x.M(str, j5mVar.f46215y, j5mVar.f46216z, false, new wch(this, str, j5mVar));
        } catch (YYServiceUnboundException | RemoteException unused) {
        }
    }

    public final void onRefresh() {
        this.f60328x.hide();
        this.f60325u.v.w();
    }
}
~~~

### video/like/p68.java lines 1-32
~~~java
package video.like;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import sg.bigo.live.aidl.UserInfoStruct;
import sg.bigo.live.imchat.FollowChatEntryInfo;
import video.like.n68;

/* loaded from: /tmp/dex1/classes29.dex */
final class p68 implements ema {

    /* renamed from: x */
    final /* synthetic */ n68 f51856x;

    /* renamed from: y */
    final /* synthetic */ dqa f51857y;

    /* renamed from: z */
    final /* synthetic */ int f51858z;

    p68(n68 n68Var, int i, dqa dqaVar) {
        this.f51856x = n68Var;
        this.f51858z = i;
        this.f51857y = dqaVar;
    }

    /* renamed from: B7 */
    public final void m47863B7(int i, int i2) throws RemoteException {
        dqa dqaVar = this.f51857y;
        if (dqaVar != null) {
~~~

### video/like/p68.java lines 26-65
~~~java
        this.f51857y = dqaVar;
    }

    /* renamed from: B7 */
    public final void m47863B7(int i, int i2) throws RemoteException {
        dqa dqaVar = this.f51857y;
        if (dqaVar != null) {
            dqaVar.T0(1);
        }
    }

    /* renamed from: Lf */
    public final void m47864Lf(ArrayList arrayList, int[] iArr, long j, int i, int i2) throws RemoteException, YYServiceUnboundException {
        synchronized (this.f51856x.f50015u) {
            try {
                this.f51856x.f50015u.clear();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = 4294967295L & ((UserInfoStruct) arrayList.get(i3)).uid;
                    FollowChatEntryInfo followChatEntryInfo = new FollowChatEntryInfo();
                    followChatEntryInfo.mType = iArr[i3];
                    followChatEntryInfo.mTime = j;
                    followChatEntryInfo.mChatId = j2;
                    gn0.w().getString(2131892728);
                    if ("1".equals(((UserInfoStruct) arrayList.get(i3)).gender)) {
                        gn0.w().getString(2131892725);
                    }
                    followChatEntryInfo.mContent = gn0.w().getString(2131892660);
                    int i4 = followChatEntryInfo.mType;
                    if (i4 == 1) {
                        if (!this.f51856x.f50011b.contains(Long.valueOf(j2)) && !this.f51856x.f50010a.contains(Long.valueOf(j2))) {
                            this.f51856x.f50011b.add(Long.valueOf(j2));
                            this.f51856x.f50015u.add(followChatEntryInfo);
                        }
                    } else if (i4 == 0 && !this.f51856x.f50011b.contains(Long.valueOf(j2)) && !this.f51856x.f50010a.contains(Long.valueOf(j2))) {
                        this.f51856x.f50010a.add(Long.valueOf(j2));
                        this.f51856x.f50015u.add(followChatEntryInfo);
                    }
                }
            } finally {
            }
~~~

### video/like/c3k.java lines 1-33
~~~java
package video.like;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.protocol.videocommunity.RecContext;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import m.x.common.utils.Utils;
import sg.bigo.live.config.BeanIdentity;
import sg.bigo.live.manager.payment.VirtualMoney;
import video.like.pua;

/* loaded from: /tmp/dex2/classes5.dex */
public final class c3k {

    /* renamed from: z */
    private static final HashMap<String, Integer> f38385z = new HashMap<>();

    /* renamed from: y */
    @Nullable
    public static np1 f38384y = null;

    /* renamed from: x */
    @Nullable
    public static tvl f38383x = null;

    /* renamed from: video.like.c3k$w */
    static /* synthetic */ class C12885w {

        /* renamed from: z */
~~~

### video/like/c3k.java lines 80-119
~~~java
        C12888z() {
        }

        public void onResponse(auj aujVar) {
        }

        public void onTimeout() {
        }
    }

    @Nullable
    /* renamed from: a */
    public static VirtualMoney m39045a() throws YYServiceUnboundException {
        p2b p2bVarP = vbs.P();
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static VirtualMoney m39046b() {
        p2b p2bVarP;
        try {
            p2bVarP = vbs.P();
        } catch (YYServiceUnboundException unused) {
            p2bVarP = null;
        }
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused2) {
            return null;
~~~

### video/like/c3k.java lines 98-137
~~~java
            return p2bVarP.dd();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static VirtualMoney m39046b() {
        p2b p2bVarP;
        try {
            p2bVarP = vbs.P();
        } catch (YYServiceUnboundException unused) {
            p2bVarP = null;
        }
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused2) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m39047c(lma lmaVar) throws YYServiceUnboundException {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                return;
            }
            p2bVarP.F2(new y19(lmaVar));
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: d */
    public static void m39048d(int i, y5m<k6j> y5mVar) {
        l6j l6jVar = new l6j();
~~~

### video/like/c3k.java lines 112-151
~~~java
        }
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused2) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m39047c(lma lmaVar) throws YYServiceUnboundException {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                return;
            }
            p2bVarP.F2(new y19(lmaVar));
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: d */
    public static void m39048d(int i, y5m<k6j> y5mVar) {
        l6j l6jVar = new l6j();
        l6jVar.z = 48;
        l6jVar.x = i;
        s1l.v().y(l6jVar, new C12887y(y5mVar));
    }

    /* renamed from: e */
    public static boolean m39049e() {
        tvl tvlVar = f38383x;
        return tvlVar != null && tvlVar.z();
    }

    /* renamed from: f */
    private static int m39050f(int i, String str, long j, boolean z) throws YYServiceUnboundException {
        long beanAmount;
~~~

### video/like/c3k.java lines 119-158
~~~java
            return null;
        }
    }

    /* renamed from: c */
    public static void m39047c(lma lmaVar) throws YYServiceUnboundException {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                return;
            }
            p2bVarP.F2(new y19(lmaVar));
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: d */
    public static void m39048d(int i, y5m<k6j> y5mVar) {
        l6j l6jVar = new l6j();
        l6jVar.z = 48;
        l6jVar.x = i;
        s1l.v().y(l6jVar, new C12887y(y5mVar));
    }

    /* renamed from: e */
    public static boolean m39049e() {
        tvl tvlVar = f38383x;
        return tvlVar != null && tvlVar.z();
    }

    /* renamed from: f */
    private static int m39050f(int i, String str, long j, boolean z) throws YYServiceUnboundException {
        long beanAmount;
        if (f38385z.get(str) == null) {
            return 4;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VirtualMoney virtualMoneyM39045a = m39045a();
        if (virtualMoneyM39045a == null || jCurrentTimeMillis - virtualMoneyM39045a.getDiamondAmountTime() >= r0.intValue() * 1000) {
            return 3;
~~~

### video/like/c3k.java lines 138-177
~~~java
        l6jVar.z = 48;
        l6jVar.x = i;
        s1l.v().y(l6jVar, new C12887y(y5mVar));
    }

    /* renamed from: e */
    public static boolean m39049e() {
        tvl tvlVar = f38383x;
        return tvlVar != null && tvlVar.z();
    }

    /* renamed from: f */
    private static int m39050f(int i, String str, long j, boolean z) throws YYServiceUnboundException {
        long beanAmount;
        if (f38385z.get(str) == null) {
            return 4;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VirtualMoney virtualMoneyM39045a = m39045a();
        if (virtualMoneyM39045a == null || jCurrentTimeMillis - virtualMoneyM39045a.getDiamondAmountTime() >= r0.intValue() * 1000) {
            return 3;
        }
        if (i == 16) {
            return cw3.y(virtualMoneyM39045a, j, i);
        }
        if (i == 2) {
            if (z) {
                return cw3.y(virtualMoneyM39045a, j, i);
            }
            beanAmount = virtualMoneyM39045a.getDiamondAmount();
            long beanAmount2 = virtualMoneyM39045a.getBeanAmount();
            if (beanAmount < j && f38384y != null && TextUtils.equals(str, "send_gift")) {
                int i2 = C12885w.f38386z[f38384y.y(beanAmount2).ordinal()];
                if (i2 == 1) {
                    return ((long) Math.floor(((double) beanAmount2) * f38384y.z())) + beanAmount >= j ? 7 : 8;
                }
                if (i2 == 2) {
                    if (beanAmount2 >= ((long) Math.ceil(j * f38384y.x()))) {
                        return f38384y.w() ? 5 : 6;
                    }
~~~

### video/like/c3k.java lines 204-243
~~~java
        return Boolean.TRUE;
    }

    /* renamed from: h */
    public static void m39052h(dqa dqaVar) {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                dqaVar.T0(12);
            } else {
                p2bVarP.b9(new C12886x(dqaVar));
            }
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: i */
    public static void m39053i(String str) {
        try {
            ztj ztjVar = new ztj();
            ztjVar.z = 48;
            ztjVar.x = yk3.A();
            ztjVar.b = Utils.l(gn0.w());
            ztjVar.u = str;
            ztjVar.v = fvj.a();
            s1l.v().y(ztjVar, new C12888z());
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m39054u(int i, long j) throws YYServiceUnboundException {
        long j2;
        if (j > 0 && f38385z.get("send_gift") != null) {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
~~~

### video/like/c3k.java lines 218-257
~~~java
    }

    /* renamed from: i */
    public static void m39053i(String str) {
        try {
            ztj ztjVar = new ztj();
            ztjVar.z = 48;
            ztjVar.x = yk3.A();
            ztjVar.b = Utils.l(gn0.w());
            ztjVar.u = str;
            ztjVar.v = fvj.a();
            s1l.v().y(ztjVar, new C12888z());
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m39054u(int i, long j) throws YYServiceUnboundException {
        long j2;
        if (j > 0 && f38385z.get("send_gift") != null) {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
                m39047c(null);
                return new Pair(-1L, -1L);
            }
            long diamondAmount = virtualMoneyM39045a.getDiamondAmount() / j;
            long beanAmount = virtualMoneyM39045a.getBeanAmount();
            if (i == 1) {
                j2 = beanAmount / j;
            } else if (f38384y != null && TextUtils.equals("send_gift", "send_gift") && f38384y.y(beanAmount) == BeanIdentity.SMALL_RICH && f38384y.w()) {
                long jCeil = (long) Math.ceil(j * f38384y.x());
                if (jCeil > 0) {
                    j2 = beanAmount / jCeil;
                }
            } else {
                j2 = 0;
~~~

### video/like/c3k.java lines 227-266
~~~java
            ztjVar.u = str;
            ztjVar.v = fvj.a();
            s1l.v().y(ztjVar, new C12888z());
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m39054u(int i, long j) throws YYServiceUnboundException {
        long j2;
        if (j > 0 && f38385z.get("send_gift") != null) {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
                m39047c(null);
                return new Pair(-1L, -1L);
            }
            long diamondAmount = virtualMoneyM39045a.getDiamondAmount() / j;
            long beanAmount = virtualMoneyM39045a.getBeanAmount();
            if (i == 1) {
                j2 = beanAmount / j;
            } else if (f38384y != null && TextUtils.equals("send_gift", "send_gift") && f38384y.y(beanAmount) == BeanIdentity.SMALL_RICH && f38384y.w()) {
                long jCeil = (long) Math.ceil(j * f38384y.x());
                if (jCeil > 0) {
                    j2 = beanAmount / jCeil;
                }
            } else {
                j2 = 0;
            }
            if (diamondAmount <= 0 || i == 1) {
                diamondAmount = 0;
            }
            return new Pair(Long.valueOf(diamondAmount), Long.valueOf(j2 > 0 ? j2 : 0L));
        }
        return new Pair(-1L, -1L);
    }

~~~

### video/like/c3k.java lines 301-340
~~~java
            return false;
        }
        try {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
                m39047c(null);
                return false;
            }
            if (f38384y != null) {
                return virtualMoneyM39045a.getBeanAmount() >= ((long) Math.ceil(((double) j) * f38384y.x()));
            }
            return false;
        } catch (YYServiceUnboundException unused) {
            return false;
        }
    }

    /* renamed from: z */
    public static boolean m39059z(long j, int i, String str, pua.z zVar, boolean z, boolean z2) {
        int i2 = z2 ? -7 : 1;
        try {
            if (m39051g(str).booleanValue()) {
                zVar.me(i2);
                return true;
            }
            if (z) {
                zVar.me(-4);
                return true;
            }
            int iM39050f = m39050f(i, str, j, z2);
            if (iM39050f != 1) {
                if (iM39050f == 2) {
                    zVar.me(-1);
                    return true;
                }
                switch (iM39050f) {
                    case -10:
                    case -9:
                    case -8:
                    case -7:
~~~

### video/like/icp.java lines 1-35
~~~java
package video.like;

import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.facebook.internal.CallbackManagerImpl;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import sg.bigo.core.base.IBaseDialog;
import sg.bigo.live.accountAuth.VKIDAuth;
import sg.bigo.live.accountAuth.i;
import sg.bigo.live.accountAuth.v;
import sg.bigo.live.model.live.prepare.LivePrepareFragment;
import sg.bigo.live.protocol.share.Result;
import sg.bigo.live.setting.BigoLiveAccountActivity;

/* loaded from: /tmp/dex2/classes5.dex */
public final class icp implements e1b {

    /* renamed from: b */
    private VKIDAuth f45281b;

    /* renamed from: c */
    private CompatBaseActivity f45282c;

    /* renamed from: u */
    private i f45283u;

    /* renamed from: v */
    private CallbackManagerImpl f45284v;

    /* renamed from: w */
    private final LivePrepareFragment f45285w;

~~~

### video/like/icp.java lines 84-123
~~~java

    public icp(LivePrepareFragment livePrepareFragment) {
        this.f45285w = livePrepareFragment;
        if (livePrepareFragment.getActivity() instanceof CompatBaseActivity) {
            this.f45282c = livePrepareFragment.getActivity();
        }
    }

    /* renamed from: b */
    public static void m43328b(LivePrepareFragment.C10008s c10008s) {
        try {
            y9e.m54283z(new lcp(c10008s));
        } catch (YYServiceUnboundException unused) {
            tjf.x("ThirdAccountBindManager", "check3rdPartyBinding onGetFailed");
        }
    }

    /* renamed from: e */
    private void m43329e() {
        if (this.f45284v == null || this.f45283u == null) {
            this.f45284v = new CallbackManagerImpl();
            this.f45283u = new i(this.f45282c, false, true, new C13483z());
        }
    }

    /* renamed from: z */
    public static void m43333z(icp icpVar, int i, boolean z, int i2) {
        icpVar.getClass();
        if (2 == i && !z) {
            Intent intent = new Intent();
            CompatBaseActivity compatBaseActivity = icpVar.f45282c;
            intent.setClass(compatBaseActivity, BigoLiveAccountActivity.class);
            compatBaseActivity.startActivityForResult(intent, 3);
            return;
        }
        if (i2 == 2131364122) {
            icpVar.m43329e();
            icpVar.f45283u.k(icpVar.f45284v, icpVar.f45285w);
            InterfaceC13480w interfaceC13480w = icpVar.f45287y;
            if (interfaceC13480w != null) {
~~~

## IProtocolCompat32
Matches: 37

### video/like/xoi.java lines 53-84
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f60720f;
    }

    public final void setSeq(int i) {
        this.f60720f = i;
    }

    public final int size() {
        return super/*sg.bigo.live.protocol.IProtocolCompat32*/.size() + C() + 16 + h1l.z(this.f60723i) + h1l.z(this.f60724j) + 4 + h1l.z(this.f60726l);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.f60718c = D(byteBuffer);
            this.f60719d = byteBuffer.getInt();
            this.f60720f = byteBuffer.getInt();
            this.f60721g = byteBuffer.getInt();
            this.f60722h = byteBuffer.getInt();
            this.f60723i = b1l.z(byteBuffer);
            this.f60724j = b1l.z(byteBuffer);
            this.f60725k = byteBuffer.getInt();
            this.f60726l = b1l.z(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }
}
~~~

### video/like/ehi.java lines 1-36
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
public final class ehi implements k5b {

    /* renamed from: v */
    private int f40758v;

    /* renamed from: x */
    private int f40760x;

    /* renamed from: z */
    private int f40762z;

    /* renamed from: u */
    @NotNull
    public static final C13117z f40757u = new C13117z(null);

    /* renamed from: b */
    private static int f40756b = 1061908;

    /* renamed from: y */
    @Nullable
    private String f40761y = "";

    /* renamed from: w */
    @NotNull
~~~

### video/like/ehi.java lines 75-114
~~~java
    }

    public final int seq() {
        return this.f40762z;
    }

    public final void setSeq(int i) {
        this.f40762z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
~~~

### video/like/ehi.java lines 78-117
~~~java
        return this.f40762z;
    }

    public final void setSeq(int i) {
        this.f40762z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/khi.java lines 1-36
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
~~~

### video/like/khi.java lines 85-124
~~~java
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
~~~

### video/like/khi.java lines 88-127
~~~java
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
~~~

### video/like/dhi.java lines 1-36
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
~~~

### video/like/dhi.java lines 67-106
~~~java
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
~~~

### video/like/dhi.java lines 70-109
~~~java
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

~~~

### video/like/ghi.java lines 1-36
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

~~~

### video/like/ghi.java lines 189-228
~~~java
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
~~~

### video/like/ghi.java lines 192-231
~~~java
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
~~~

### video/like/ihi.java lines 1-36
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
~~~

### video/like/ihi.java lines 137-176
~~~java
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
~~~

### video/like/ihi.java lines 140-179
~~~java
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
~~~

### video/like/hhi.java lines 1-38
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

~~~

### video/like/hhi.java lines 203-242
~~~java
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
~~~

### video/like/hhi.java lines 206-245
~~~java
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
~~~

### video/like/w1j.java lines 1-38
~~~java
package video.like;

import com.appsflyer.internal.t;
import com.yy.sdk.protocol.videocommunity.RecContext;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex2/classes5.dex */
public final class w1j implements k5b {

    /* renamed from: b */
    private static int f59138b;

    /* renamed from: w */
    private int f59141w;

    /* renamed from: x */
    private int f59142x;

    /* renamed from: y */
    private long f59143y;

    /* renamed from: z */
    private int f59144z;

    /* renamed from: v */
    @NotNull
    private RecContext f59140v = new RecContext();

    /* renamed from: u */
    @NotNull
    private LinkedHashMap f59139u = new LinkedHashMap();
~~~

### video/like/w1j.java lines 57-96
~~~java
    /* renamed from: b */
    public final void m52869b(int i) {
        this.f59142x = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f59144z);
        byteBuffer.putLong(this.f59143y);
        byteBuffer.putInt(this.f59142x);
        byteBuffer.putInt(this.f59141w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        IProtocolCompat32.z.w(byteBuffer, recContext, true);
        h1l.a(byteBuffer, this.f59139u, String.class);
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
~~~

### video/like/w1j.java lines 60-99
~~~java
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f59144z);
        byteBuffer.putLong(this.f59143y);
        byteBuffer.putInt(this.f59142x);
        byteBuffer.putInt(this.f59141w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        IProtocolCompat32.z.w(byteBuffer, recContext, true);
        h1l.a(byteBuffer, this.f59139u, String.class);
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
~~~

### video/like/w1j.java lines 74-113
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
        StringBuilder sbY = t.y(i, j, " PCS_GetRecomShareReq{seqId=", ",owner=");
        b9g.z(i2, i3, ",shareType=", ",operation=", sbY);
        sbY.append(",recContext=");
        sbY.append(recContext);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m52870u(long j) {
        this.f59143y = j;
    }
~~~

### video/like/w1j.java lines 77-116
~~~java
    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
        StringBuilder sbY = t.y(i, j, " PCS_GetRecomShareReq{seqId=", ",owner=");
        b9g.z(i2, i3, ",shareType=", ",operation=", sbY);
        sbY.append(",recContext=");
        sbY.append(recContext);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m52870u(long j) {
        this.f59143y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
~~~

### video/like/chi.java lines 1-36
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

~~~

### video/like/chi.java lines 113-152
~~~java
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
~~~

### video/like/chi.java lines 116-155
~~~java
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
~~~

### video/like/jhi.java lines 1-37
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
~~~

### video/like/jhi.java lines 147-186
~~~java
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
~~~

### video/like/jhi.java lines 150-189
~~~java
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
~~~

### video/like/mhi.java lines 1-36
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
public final class mhi implements k5b {

    /* renamed from: v */
    private byte f49305v;

    /* renamed from: w */
    private int f49306w;

    /* renamed from: z */
    private int f49309z;

    /* renamed from: u */
    @NotNull
    public static final C13865z f49304u = new C13865z(null);

    /* renamed from: b */
    private static int f49303b = 260628;

    /* renamed from: y */
    @NotNull
    private t13 f49308y = new t13();

    /* renamed from: x */
    @Nullable
~~~

### video/like/mhi.java lines 74-113
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f49309z;
    }

    public final void setSeq(int i) {
        this.f49309z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f49308y;
        zVar.getClass();
        return 4 + IProtocolCompat32.z.z(t13Var, true) + h1l.z(this.f49307x) + 5;
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSalt{seqId=" + this.f49309z + ",clientInfo=" + this.f49308y + ",account=" + this.f49307x + ",type=" + this.f49306w + ",gen=" + ((int) this.f49305v) + "}";
    }

    /* renamed from: u */
    public final void m46105u(@Nullable String str) {
        this.f49307x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f49309z = byteBuffer.getInt();
            this.f49308y.unmarshall(byteBuffer);
            this.f49307x = b1l.z(byteBuffer);
            this.f49306w = byteBuffer.getInt();
            this.f49305v = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
~~~

### video/like/mhi.java lines 77-116
~~~java
    public final int seq() {
        return this.f49309z;
    }

    public final void setSeq(int i) {
        this.f49309z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f49308y;
        zVar.getClass();
        return 4 + IProtocolCompat32.z.z(t13Var, true) + h1l.z(this.f49307x) + 5;
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSalt{seqId=" + this.f49309z + ",clientInfo=" + this.f49308y + ",account=" + this.f49307x + ",type=" + this.f49306w + ",gen=" + ((int) this.f49305v) + "}";
    }

    /* renamed from: u */
    public final void m46105u(@Nullable String str) {
        this.f49307x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f49309z = byteBuffer.getInt();
            this.f49308y.unmarshall(byteBuffer);
            this.f49307x = b1l.z(byteBuffer);
            this.f49306w = byteBuffer.getInt();
            this.f49305v = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/qhi.java lines 1-36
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

~~~

### video/like/qhi.java lines 134-173
~~~java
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
~~~

## getEmailPinCode
Matches: 0

## sendRequest
Matches: 0

## sendPacket
Matches: 0

## bindService
Matches: 56

### video/like/bub.java lines 84-123
~~~java
                if (aubVar == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("callbacks");
                    throw null;
                }
                application.registerActivityLifecycleCallbacks(aubVar);
                Intent intent2 = f38207b;
                if (intent2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("intent");
                    throw null;
                }
                ytb ytbVar = f38209u;
                if (ytbVar != null) {
                    contextM38650w.bindService(intent2, ytbVar, 1);
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("serviceConnection");
                    throw null;
                }
            }
        }
    }

    /* renamed from: x */
    public static final void m38894x(bub bubVar, Context context, ArrayList arrayList, boolean z) throws JSONException {
        bubVar.getClass();
        if (arrayList.isEmpty()) {
            return;
        }
        HashMap map = new HashMap();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                String string = new JSONObject(str).getString("productId");
                Intrinsics.checkNotNullExpressionValue(string, "sku");
                Intrinsics.checkNotNullExpressionValue(str, "purchase");
                map.put(string, str);
                arrayList2.add(string);
            } catch (JSONException e) {
                Log.e(f38213y, "Error parsing in-app purchase data.", e);
~~~

### video/like/m1u.java lines 124-163
~~~java
                return;
            } else {
                l8uVar.m45360w("Waiting to bind to the service.", new Object[0]);
                arrayList.add(u8uVar);
                return;
            }
        }
        l8uVar.m45360w("Initiate binding to the service.", new Object[0]);
        arrayList.add(u8uVar);
        j1u j1uVar = new j1u(m1uVar);
        m1uVar.f48989f = j1uVar;
        m1uVar.f48984a = true;
        if (m1uVar.f48996z.bindService(m1uVar.f48985b, j1uVar, 1)) {
            return;
        }
        l8uVar.m45360w("Failed to bind to the service.", new Object[0]);
        m1uVar.f48984a = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((u8u) it.next()).m51551y(new zzag());
        }
        arrayList.clear();
    }

    /* renamed from: k */
    static /* bridge */ /* synthetic */ void m45849k(m1u m1uVar) throws RemoteException {
        m1uVar.f48995y.m45360w("linkToDeath", new Object[0]);
        try {
            m1uVar.f48990g.asBinder().linkToDeath(m1uVar.f48987d, 0);
        } catch (RemoteException e) {
            m1uVar.f48995y.m45361x(e, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: l */
    static /* bridge */ /* synthetic */ void m45850l(m1u m1uVar) {
        m1uVar.f48995y.m45360w("unlinkToDeath", new Object[0]);
        m1uVar.f48990g.asBinder().unlinkToDeath(m1uVar.f48987d, 0);
    }

~~~

### video/like/s9u.java lines 14-37
~~~java
    /* renamed from: x */
    public final void mo5766x() {
        synchronized (this.f55167y.f48991u) {
            try {
                if (this.f55167y.f48988e.get() > 0 && this.f55167y.f48988e.decrementAndGet() > 0) {
                    this.f55167y.f48995y.m45360w("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                m1u m1uVar = this.f55167y;
                if (m1uVar.f48990g != null) {
                    m1uVar.f48995y.m45360w("Unbind from service.", new Object[0]);
                    m1u m1uVar2 = this.f55167y;
                    m1uVar2.f48996z.unbindService(m1uVar2.f48989f);
                    this.f55167y.f48984a = false;
                    this.f55167y.f48990g = null;
                    this.f55167y.f48989f = null;
                }
                this.f55167y.m45851p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
~~~

### video/like/y7u.java lines 14-37
~~~java
    /* renamed from: z */
    public final void mo5731z() {
        synchronized (this.f61226y.f50985u) {
            try {
                if (this.f61226y.f50982e.get() > 0 && this.f61226y.f50982e.decrementAndGet() > 0) {
                    this.f61226y.f50989y.m41013w("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                o9u o9uVar = this.f61226y;
                if (o9uVar.f50984g != null) {
                    o9uVar.f50989y.m41013w("Unbind from service.", new Object[0]);
                    o9u o9uVar2 = this.f61226y;
                    o9uVar2.f50990z.unbindService(o9uVar2.f50983f);
                    this.f61226y.f50978a = false;
                    this.f61226y.f50984g = null;
                    this.f61226y.f50983f = null;
                }
                this.f61226y.m47223p();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
~~~

### video/like/o9u.java lines 124-163
~~~java
                return;
            } else {
                f5uVar.m41013w("Waiting to bind to the service.", new Object[0]);
                arrayList.add(m5uVar);
                return;
            }
        }
        f5uVar.m41013w("Initiate binding to the service.", new Object[0]);
        arrayList.add(m5uVar);
        a9u a9uVar = new a9u(o9uVar);
        o9uVar.f50983f = a9uVar;
        o9uVar.f50978a = true;
        if (o9uVar.f50990z.bindService(o9uVar.f50979b, a9uVar, 1)) {
            return;
        }
        f5uVar.m41013w("Failed to bind to the service.", new Object[0]);
        o9uVar.f50978a = false;
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((m5u) it.next()).m45916x(new zzy());
        }
        arrayList.clear();
    }

    /* renamed from: k */
    static /* bridge */ /* synthetic */ void m47221k(o9u o9uVar) throws RemoteException {
        o9uVar.f50989y.m41013w("linkToDeath", new Object[0]);
        try {
            o9uVar.f50984g.asBinder().linkToDeath(o9uVar.f50981d, 0);
        } catch (RemoteException e) {
            o9uVar.f50989y.m41014x(e, "linkToDeath failed", new Object[0]);
        }
    }

    /* renamed from: l */
    static /* bridge */ /* synthetic */ void m47222l(o9u o9uVar) {
        o9uVar.f50989y.m41013w("unlinkToDeath", new Object[0]);
        o9uVar.f50984g.asBinder().unlinkToDeath(o9uVar.f50981d, 0);
    }

~~~

### com/facebook/internal/AbstractServiceConnectionC0758t0.java lines 122-161
~~~java
            boolean z2 = false;
            if (this.f2166w) {
                return false;
            }
            C0756s0 c0756s0 = C0756s0.f2153z;
            if (C0756s0.m2207k(this.f2162d) == -1) {
                return false;
            }
            Intent intentM2198b = C0756s0.m2198b(this.f2169z);
            if (intentM2198b != null) {
                z2 = true;
                this.f2166w = true;
                this.f2169z.bindService(intentM2198b, this, 1);
            }
            return z2;
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(@NotNull ComponentName componentName, @NotNull IBinder iBinder) throws RemoteException, NumberFormatException {
        Intrinsics.checkNotNullParameter(componentName, "name");
        Intrinsics.checkNotNullParameter(iBinder, "service");
        this.f2165v = new Messenger(iBinder);
        Bundle bundle = new Bundle();
        bundle.putString("com.facebook.platform.extra.APPLICATION_ID", this.f2161c);
        String str = this.f2163f;
        if (str != null) {
            bundle.putString("com.facebook.platform.extra.NONCE", str);
        }
        mo2233a(bundle);
        Message messageObtain = Message.obtain((Handler) null, this.f2164u);
        messageObtain.arg1 = this.f2162d;
        messageObtain.setData(bundle);
        messageObtain.replyTo = new Messenger(this.f2168y);
        try {
            Messenger messenger = this.f2165v;
            if (messenger == null) {
                return;
            }
            messenger.send(messageObtain);
~~~

### com/facebook/internal/AbstractServiceConnectionC0758t0.java lines 160-199
~~~java
            }
            messenger.send(messageObtain);
        } catch (RemoteException unused) {
            m2232w(null);
        }
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(@NotNull ComponentName componentName) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(componentName, "name");
        this.f2165v = null;
        try {
            this.f2169z.unbindService(this);
        } catch (IllegalArgumentException unused) {
        }
        m2232w(null);
    }

    /* renamed from: u */
    protected final void m2236u(@NotNull Message message) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.what == this.f2160b) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                m2232w(null);
            } else {
                m2232w(data);
            }
            try {
                this.f2169z.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* renamed from: v */
    public final void m2237v() {
        this.f2166w = false;
    }
}
~~~

### com/facebook/internal/AbstractServiceConnectionC0758t0.java lines 177-199
~~~java

    /* renamed from: u */
    protected final void m2236u(@NotNull Message message) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(message, "message");
        if (message.what == this.f2160b) {
            Bundle data = message.getData();
            if (data.getString("com.facebook.platform.status.ERROR_TYPE") != null) {
                m2232w(null);
            } else {
                m2232w(data);
            }
            try {
                this.f2169z.unbindService(this);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* renamed from: v */
    public final void m2237v() {
        this.f2166w = false;
    }
}
~~~

### com/facebook/internal/C0767y.java lines 209-248
~~~java
                } else {
                    c0767y = new C0767y();
                    c0767y.f2189z = (String) C0712b1.m1993C(objM1993C, methodM2033r, new Object[0]);
                    Boolean bool = (Boolean) C0712b1.m1993C(objM1993C, methodM2033r2, new Object[0]);
                    c0767y.f2185v = bool == null ? false : bool.booleanValue();
                }
            }
            if (c0767y == null) {
                if (m2268y(context)) {
                    x xVar = new x();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    if (context.bindService(intent, xVar, 1)) {
                        try {
                            try {
                                y yVar = new y(xVar.m2265w());
                                C0767y c0767y2 = new C0767y();
                                c0767y2.f2189z = yVar.m2267z();
                                c0767y2.f2185v = yVar.m2266y();
                                context.unbindService(xVar);
                                c0767y = c0767y2;
                            } catch (Exception unused2) {
                                C0712b1 c0712b12 = C0712b1.f1964z;
                                bh7 bh7Var2 = bh7.f37847z;
                                context.unbindService(xVar);
                            }
                            if (c0767y == null) {
                            }
                        } catch (Throwable th) {
                            context.unbindService(xVar);
                            throw th;
                        }
                    }
                } else {
                    c0767y = null;
                    if (c0767y == null) {
                        c0767y = new C0767y();
                    }
                }
            }
~~~

### com/facebook/internal/C0767y.java lines 216-255
~~~java
            if (c0767y == null) {
                if (m2268y(context)) {
                    x xVar = new x();
                    Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                    intent.setPackage("com.google.android.gms");
                    if (context.bindService(intent, xVar, 1)) {
                        try {
                            try {
                                y yVar = new y(xVar.m2265w());
                                C0767y c0767y2 = new C0767y();
                                c0767y2.f2189z = yVar.m2267z();
                                c0767y2.f2185v = yVar.m2266y();
                                context.unbindService(xVar);
                                c0767y = c0767y2;
                            } catch (Exception unused2) {
                                C0712b1 c0712b12 = C0712b1.f1964z;
                                bh7 bh7Var2 = bh7.f37847z;
                                context.unbindService(xVar);
                            }
                            if (c0767y == null) {
                            }
                        } catch (Throwable th) {
                            context.unbindService(xVar);
                            throw th;
                        }
                    }
                } else {
                    c0767y = null;
                    if (c0767y == null) {
                        c0767y = new C0767y();
                    }
                }
            }
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    cursor = context;
                    if (cursor != null) {
                        cursor.close();
~~~

### com/facebook/internal/C0767y.java lines 221-260
~~~java
                    if (context.bindService(intent, xVar, 1)) {
                        try {
                            try {
                                y yVar = new y(xVar.m2265w());
                                C0767y c0767y2 = new C0767y();
                                c0767y2.f2189z = yVar.m2267z();
                                c0767y2.f2185v = yVar.m2266y();
                                context.unbindService(xVar);
                                c0767y = c0767y2;
                            } catch (Exception unused2) {
                                C0712b1 c0712b12 = C0712b1.f1964z;
                                bh7 bh7Var2 = bh7.f37847z;
                                context.unbindService(xVar);
                            }
                            if (c0767y == null) {
                            }
                        } catch (Throwable th) {
                            context.unbindService(xVar);
                            throw th;
                        }
                    }
                } else {
                    c0767y = null;
                    if (c0767y == null) {
                        c0767y = new C0767y();
                    }
                }
            }
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    cursor = context;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Exception e) {
                e = e;
~~~

### com/facebook/internal/C0767y.java lines 226-265
~~~java
                                c0767y2.f2189z = yVar.m2267z();
                                c0767y2.f2185v = yVar.m2266y();
                                context.unbindService(xVar);
                                c0767y = c0767y2;
                            } catch (Exception unused2) {
                                C0712b1 c0712b12 = C0712b1.f1964z;
                                bh7 bh7Var2 = bh7.f37847z;
                                context.unbindService(xVar);
                            }
                            if (c0767y == null) {
                            }
                        } catch (Throwable th) {
                            context.unbindService(xVar);
                            throw th;
                        }
                    }
                } else {
                    c0767y = null;
                    if (c0767y == null) {
                        c0767y = new C0767y();
                    }
                }
            }
            try {
                try {
                } catch (Throwable th2) {
                    th = th2;
                    cursor = context;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            } catch (Exception e) {
                e = e;
                cursorQuery = null;
            } catch (Throwable th3) {
                th = th3;
                if (cursor != null) {
                }
~~~

### com/facebook/appevents/ondeviceprocessing/RemoteServiceWrapper.java lines 140-179
~~~java
            return null;
        }
        try {
            ServiceResult serviceResult2 = ServiceResult.SERVICE_NOT_AVAILABLE;
            int i = ii0.f45455z;
            Context contextM38650w = bh7.m38650w();
            Intent intentM1499z = m1499z(contextM38650w);
            if (intentM1499z == null) {
                return serviceResult2;
            }
            ServiceConnectionC0598z serviceConnectionC0598z = new ServiceConnectionC0598z();
            try {
                if (!contextM38650w.bindService(intentM1499z, serviceConnectionC0598z, 1)) {
                    return ServiceResult.SERVICE_ERROR;
                }
                try {
                    IBinder iBinderM1500w = serviceConnectionC0598z.m1500w();
                    if (iBinderM1500w != null) {
                        n6b n6bVarM46665z = n6b.AbstractBinderC13925z.m46665z(iBinderM1500w);
                        Bundle bundleM38306z = b0m.m38306z(eventType, str, list);
                        if (bundleM38306z != null) {
                            n6bVarM46665z.mo46664P9(bundleM38306z);
                            C0712b1 c0712b1 = C0712b1.f1964z;
                            Intrinsics.stringPlus("Successfully sent events to the remote service: ", bundleM38306z);
                        }
                        serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                    }
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    C0712b1 c0712b12 = C0712b1.f1964z;
                    return serviceResult2;
                } catch (RemoteException unused) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b13 = C0712b1.f1964z;
                    bh7 bh7Var = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                } catch (InterruptedException unused2) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b14 = C0712b1.f1964z;
                    bh7 bh7Var2 = bh7.f37847z;
~~~

### com/facebook/appevents/ondeviceprocessing/RemoteServiceWrapper.java lines 155-194
~~~java
                try {
                    IBinder iBinderM1500w = serviceConnectionC0598z.m1500w();
                    if (iBinderM1500w != null) {
                        n6b n6bVarM46665z = n6b.AbstractBinderC13925z.m46665z(iBinderM1500w);
                        Bundle bundleM38306z = b0m.m38306z(eventType, str, list);
                        if (bundleM38306z != null) {
                            n6bVarM46665z.mo46664P9(bundleM38306z);
                            C0712b1 c0712b1 = C0712b1.f1964z;
                            Intrinsics.stringPlus("Successfully sent events to the remote service: ", bundleM38306z);
                        }
                        serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                    }
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    C0712b1 c0712b12 = C0712b1.f1964z;
                    return serviceResult2;
                } catch (RemoteException unused) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b13 = C0712b1.f1964z;
                    bh7 bh7Var = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                } catch (InterruptedException unused2) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b14 = C0712b1.f1964z;
                    bh7 bh7Var2 = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                }
            } catch (Throwable th) {
                contextM38650w.unbindService(serviceConnectionC0598z);
                C0712b1 c0712b15 = C0712b1.f1964z;
                bh7 bh7Var3 = bh7.f37847z;
                throw th;
            }
        } catch (Throwable th2) {
            x04.m53490y(this, th2);
            return null;
        }
    }

~~~

### com/facebook/appevents/ondeviceprocessing/RemoteServiceWrapper.java lines 162-201
~~~java
                            C0712b1 c0712b1 = C0712b1.f1964z;
                            Intrinsics.stringPlus("Successfully sent events to the remote service: ", bundleM38306z);
                        }
                        serviceResult2 = ServiceResult.OPERATION_SUCCESS;
                    }
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    C0712b1 c0712b12 = C0712b1.f1964z;
                    return serviceResult2;
                } catch (RemoteException unused) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b13 = C0712b1.f1964z;
                    bh7 bh7Var = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                } catch (InterruptedException unused2) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b14 = C0712b1.f1964z;
                    bh7 bh7Var2 = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                }
            } catch (Throwable th) {
                contextM38650w.unbindService(serviceConnectionC0598z);
                C0712b1 c0712b15 = C0712b1.f1964z;
                bh7 bh7Var3 = bh7.f37847z;
                throw th;
            }
        } catch (Throwable th2) {
            x04.m53490y(this, th2);
            return null;
        }
    }

    @NotNull
    /* renamed from: x */
    public static final void m1497x(@NotNull String str, @NotNull List list) {
        if (x04.m53489x(RemoteServiceWrapper.class)) {
            return;
        }
        try {
~~~

### com/facebook/appevents/ondeviceprocessing/RemoteServiceWrapper.java lines 168-207
~~~java
                    C0712b1 c0712b12 = C0712b1.f1964z;
                    return serviceResult2;
                } catch (RemoteException unused) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b13 = C0712b1.f1964z;
                    bh7 bh7Var = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                } catch (InterruptedException unused2) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b14 = C0712b1.f1964z;
                    bh7 bh7Var2 = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                }
            } catch (Throwable th) {
                contextM38650w.unbindService(serviceConnectionC0598z);
                C0712b1 c0712b15 = C0712b1.f1964z;
                bh7 bh7Var3 = bh7.f37847z;
                throw th;
            }
        } catch (Throwable th2) {
            x04.m53490y(this, th2);
            return null;
        }
    }

    @NotNull
    /* renamed from: x */
    public static final void m1497x(@NotNull String str, @NotNull List list) {
        if (x04.m53489x(RemoteServiceWrapper.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(str, "applicationId");
            Intrinsics.checkNotNullParameter(list, "appEvents");
            f1528z.m1496w(EventType.CUSTOM_APP_EVENTS, str, list);
        } catch (Throwable th) {
            x04.m53490y(RemoteServiceWrapper.class, th);
        }
~~~

### com/facebook/appevents/ondeviceprocessing/RemoteServiceWrapper.java lines 172-211
~~~java
                    C0712b1 c0712b13 = C0712b1.f1964z;
                    bh7 bh7Var = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                } catch (InterruptedException unused2) {
                    serviceResult = ServiceResult.SERVICE_ERROR;
                    C0712b1 c0712b14 = C0712b1.f1964z;
                    bh7 bh7Var2 = bh7.f37847z;
                    contextM38650w.unbindService(serviceConnectionC0598z);
                    return serviceResult;
                }
            } catch (Throwable th) {
                contextM38650w.unbindService(serviceConnectionC0598z);
                C0712b1 c0712b15 = C0712b1.f1964z;
                bh7 bh7Var3 = bh7.f37847z;
                throw th;
            }
        } catch (Throwable th2) {
            x04.m53490y(this, th2);
            return null;
        }
    }

    @NotNull
    /* renamed from: x */
    public static final void m1497x(@NotNull String str, @NotNull List list) {
        if (x04.m53489x(RemoteServiceWrapper.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(str, "applicationId");
            Intrinsics.checkNotNullParameter(list, "appEvents");
            f1528z.m1496w(EventType.CUSTOM_APP_EVENTS, str, list);
        } catch (Throwable th) {
            x04.m53490y(RemoteServiceWrapper.class, th);
        }
    }

    /* renamed from: y */
    public static final boolean m1498y() {
~~~

### com/google/android/gms/auth/zzl.java lines 269-308
~~~java
        if (tokenData != null) {
            return tokenData;
        }
        zzn(context, "getTokenWithDetails", bundle.getString("Error"), (Intent) bundle.getParcelable("userRecoveryIntent"), (PendingIntent) bundle.getParcelable("userRecoveryPendingIntent"));
        throw new GoogleAuthException("Invalid state. Shouldn't happen");
    }

    private static Object zzh(Context context, ComponentName componentName, zzk zzkVar, long j, @Nullable Executor executor) throws IOException, GoogleAuthException {
        BlockingServiceConnection blockingServiceConnection = new BlockingServiceConnection();
        GmsClientSupervisor gmsClientSupervisor = GmsClientSupervisor.getInstance(context);
        try {
            try {
                if (!gmsClientSupervisor.bindService(componentName, blockingServiceConnection, "GoogleAuthUtil", null)) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    return zzkVar.zza(blockingServiceConnection.getService());
                } catch (RemoteException | InterruptedException | TimeoutException e) {
                    throw new IOException("Error on service connection.", e);
                }
            } finally {
                gmsClientSupervisor.unbindService(componentName, blockingServiceConnection, "GoogleAuthUtil");
            }
        } catch (SecurityException e2) {
            new StringBuilder("SecurityException while bind to auth service: ").append(e2.getMessage());
            throw new IOException("SecurityException while binding to Auth service.", e2);
        }
    }

    private static Object zzi(Task task, String str) throws IOException, ApiException {
        try {
            return Tasks.await(task);
        } catch (InterruptedException e) {
            String strY = lag.y("Interrupted while waiting for the task of ", str, " to finish.");
            zzd.m4493w(strY, new Object[0]);
            throw new IOException(strY, e);
        } catch (CancellationException e2) {
            String strY2 = lag.y("Canceled while waiting for the task of ", str, " to finish.");
            zzd.m4493w(strY2, new Object[0]);
            throw new IOException(strY2, e2);
~~~

### com/google/android/gms/auth/zzl.java lines 278-317
~~~java
        GmsClientSupervisor gmsClientSupervisor = GmsClientSupervisor.getInstance(context);
        try {
            try {
                if (!gmsClientSupervisor.bindService(componentName, blockingServiceConnection, "GoogleAuthUtil", null)) {
                    throw new IOException("Could not bind to service.");
                }
                try {
                    return zzkVar.zza(blockingServiceConnection.getService());
                } catch (RemoteException | InterruptedException | TimeoutException e) {
                    throw new IOException("Error on service connection.", e);
                }
            } finally {
                gmsClientSupervisor.unbindService(componentName, blockingServiceConnection, "GoogleAuthUtil");
            }
        } catch (SecurityException e2) {
            new StringBuilder("SecurityException while bind to auth service: ").append(e2.getMessage());
            throw new IOException("SecurityException while binding to Auth service.", e2);
        }
    }

    private static Object zzi(Task task, String str) throws IOException, ApiException {
        try {
            return Tasks.await(task);
        } catch (InterruptedException e) {
            String strY = lag.y("Interrupted while waiting for the task of ", str, " to finish.");
            zzd.m4493w(strY, new Object[0]);
            throw new IOException(strY, e);
        } catch (CancellationException e2) {
            String strY2 = lag.y("Canceled while waiting for the task of ", str, " to finish.");
            zzd.m4493w(strY2, new Object[0]);
            throw new IOException(strY2, e2);
        } catch (ExecutionException e3) {
            Throwable cause = e3.getCause();
            if (cause instanceof ApiException) {
                throw ((ApiException) cause);
            }
            String strY3 = lag.y("Unable to get a result for ", str, " due to ExecutionException.");
            zzd.m4493w(strY3, new Object[0]);
            throw new IOException(strY3, e3);
        }
~~~

### com/google/android/gms/cloudmessaging/zzm.java lines 117-156
~~~java
        if (i2 == 0) {
            throw new IllegalStateException();
        }
        if (i2 != 1 && i2 != 2) {
            if (i2 != 3) {
                return;
            }
            this.zza = 4;
            return;
        }
        Log.isLoggable("MessengerIpcClient", 2);
        this.zza = 4;
        ConnectionTracker.getInstance().unbindService(this.zzf.zzb, this);
        zzq zzqVar = new zzq(i, str, th);
        Iterator<zzp<?>> it = this.zzd.iterator();
        while (it.hasNext()) {
            it.next().zzc(zzqVar);
        }
        this.zzd.clear();
        for (int i3 = 0; i3 < this.zze.size(); i3++) {
            this.zze.valueAt(i3).zzc(zzqVar);
        }
        this.zze.clear();
    }

    final void zzc() {
        this.zzf.zzc.execute(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzh
            @Override // java.lang.Runnable
            public final void run() {
                final zzp<?> zzpVarPoll;
                final zzm zzmVar = this.zza;
                while (true) {
                    synchronized (zzmVar) {
                        try {
                            if (zzmVar.zza != 2) {
                                return;
                            }
                            if (zzmVar.zzd.isEmpty()) {
                                zzmVar.zzf();
                                return;
~~~

### com/google/android/gms/cloudmessaging/zzm.java lines 202-241
~~~java
        zzp<?> zzpVar = this.zze.get(i);
        if (zzpVar != null) {
            this.zze.remove(i);
            zzpVar.zzc(new zzq(3, "Timed out waiting for response", null));
            zzf();
        }
    }

    final synchronized void zzf() {
        if (this.zza == 2 && this.zzd.isEmpty() && this.zze.size() == 0) {
            Log.isLoggable("MessengerIpcClient", 2);
            this.zza = 3;
            ConnectionTracker.getInstance().unbindService(this.zzf.zzb, this);
        }
    }

    final synchronized boolean zzg(zzp<?> zzpVar) {
        int i = this.zza;
        if (i != 0) {
            if (i == 1) {
                this.zzd.add(zzpVar);
                return true;
            }
            if (i != 2) {
                return false;
            }
            this.zzd.add(zzpVar);
            zzc();
            return true;
        }
        this.zzd.add(zzpVar);
        Preconditions.checkState(this.zza == 0);
        Log.isLoggable("MessengerIpcClient", 2);
        this.zza = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (ConnectionTracker.getInstance().bindService(this.zzf.zzb, intent, this, 1)) {
                this.zzf.zzc.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzi
                    @Override // java.lang.Runnable
~~~

### com/google/android/gms/cloudmessaging/zzm.java lines 227-254
~~~java
            }
            this.zzd.add(zzpVar);
            zzc();
            return true;
        }
        this.zzd.add(zzpVar);
        Preconditions.checkState(this.zza == 0);
        Log.isLoggable("MessengerIpcClient", 2);
        this.zza = 1;
        Intent intent = new Intent("com.google.android.c2dm.intent.REGISTER");
        intent.setPackage("com.google.android.gms");
        try {
            if (ConnectionTracker.getInstance().bindService(this.zzf.zzb, intent, this, 1)) {
                this.zzf.zzc.schedule(new Runnable() { // from class: com.google.android.gms.cloudmessaging.zzi
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.zza.zzd();
                    }
                }, 30L, TimeUnit.SECONDS);
            } else {
                zza(0, "Unable to bind to service");
            }
        } catch (SecurityException e) {
            zzb(0, "Unable to bind to service", e);
        }
        return true;
    }
}
~~~

### com/google/android/gms/measurement/internal/zzgo.java lines 67-82
~~~java
                                bundleZza2.putLong("click_timestamp", j2);
                                if (j == zzgmVar.zza.zzn().zzd.zza()) {
                                }
                                if (zzgmVar.zza.zzac()) {
                                }
                            }
                        }
                    }
                }
            }
        }
        if (serviceConnection != null) {
            ConnectionTracker.getInstance().unbindService(zzgmVar.zza.zza(), serviceConnection);
        }
    }
}
~~~

### com/google/android/gms/measurement/internal/zzlm.java lines 83-122
~~~java
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.internal.IMeasurementService");
                    zzfmVar = iInterfaceQueryLocalInterface instanceof zzfk ? (zzfk) iInterfaceQueryLocalInterface : new zzfm(iBinder);
                    this.zza.zzj().zzp().zza("Bound to IMeasurementService interface");
                } else {
                    this.zza.zzj().zzg().zza("Got binder with a wrong descriptor", interfaceDescriptor);
                }
            } catch (RemoteException unused) {
                this.zza.zzj().zzg().zza("Service connect failed to get IMeasurementService");
            }
            if (zzfmVar == null) {
                this.zzb = false;
                try {
                    ConnectionTracker.getInstance().unbindService(this.zza.zza(), this.zza.zza);
                } catch (IllegalArgumentException unused2) {
                }
            } else {
                this.zza.zzl().zzb(new zzll(this, zzfmVar));
            }
        }
    }

    @Override // android.content.ServiceConnection
    @MainThread
    public final void onServiceDisconnected(ComponentName componentName) throws IllegalStateException {
        Preconditions.checkMainThread("MeasurementServiceConnection.onServiceDisconnected");
        this.zza.zzj().zzc().zza("Service disconnected");
        this.zza.zzl().zzb(new zzlo(this, componentName));
    }

    @WorkerThread
    public final void zza() {
        this.zza.zzt();
        Context contextZza = this.zza.zza();
        synchronized (this) {
            try {
                if (this.zzb) {
                    this.zza.zzj().zzp().zza("Connection attempt already in progress");
                    return;
                }
                if (this.zzc != null && (this.zzc.isConnecting() || this.zzc.isConnected())) {
~~~

### com/google/android/gms/measurement/internal/zzlm.java lines 138-164
~~~java
    public final void zza(Intent intent) {
        this.zza.zzt();
        Context contextZza = this.zza.zza();
        ConnectionTracker connectionTracker = ConnectionTracker.getInstance();
        synchronized (this) {
            try {
                if (this.zzb) {
                    this.zza.zzj().zzp().zza("Connection attempt already in progress");
                    return;
                }
                this.zza.zzj().zzp().zza("Using local app measurement service");
                this.zzb = true;
                connectionTracker.bindService(contextZza, intent, this.zza.zza, 129);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @WorkerThread
    public final void zzb() {
        if (this.zzc != null && (this.zzc.isConnected() || this.zzc.isConnecting())) {
            this.zzc.disconnect();
        }
        this.zzc = null;
    }
}
~~~

### com/google/android/gms/measurement/internal/zzkp.java lines 414-453
~~~java
        }
        Intent intent = new Intent("com.google.android.gms.measurement.START");
        intent.setComponent(new ComponentName(zza(), "com.google.android.gms.measurement.AppMeasurementService"));
        this.zza.zza(intent);
    }

    @WorkerThread
    public final void zzae() {
        zzt();
        zzu();
        this.zza.zzb();
        try {
            ConnectionTracker.getInstance().unbindService(zza(), this.zza);
        } catch (IllegalArgumentException | IllegalStateException unused) {
        }
        this.zzb = null;
    }

    @WorkerThread
    protected final void zzaf() {
        zzt();
        zzu();
        zzo zzoVarZzb = zzb(false);
        zzh().zzaa();
        zza(new zzkv(this, zzoVarZzb));
    }

    @WorkerThread
    protected final void zzag() {
        zzt();
        zzu();
        zza(new zzld(this, zzb(true)));
    }

    @WorkerThread
    public final boolean zzah() {
        zzt();
        zzu();
        return this.zzb != null;
    }
~~~

### com/google/android/gms/measurement/internal/zzmp.java lines 3159-3198
~~~java
                                if (packageManager == null) {
                                    zzgmVar.zza.zzj().zzw().zza("Failed to obtain Package Manager to verify binding conditions for Install Referrer");
                                } else {
                                    List<ResolveInfo> listQueryIntentServices = packageManager.queryIntentServices(intent, 0);
                                    if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
                                        zzgmVar.zza.zzj().zzn().zza("Play Service for fetching Install Referrer is unavailable on device");
                                    } else {
                                        ServiceInfo serviceInfo = listQueryIntentServices.get(0).serviceInfo;
                                        if (serviceInfo != null) {
                                            String str5 = serviceInfo.packageName;
                                            if (serviceInfo.name != null && "com.android.vending".equals(str5) && zzgmVar.zza()) {
                                                try {
                                                    zzgmVar.zza.zzj().zzp().zza("Install Referrer Service is", ConnectionTracker.getInstance().bindService(zzgmVar.zza.zza(), new Intent(intent), zzglVar, 1) ? "available" : "not available");
                                                } catch (RuntimeException e2) {
                                                    zzgmVar.zza.zzj().zzg().zza("Exception occurred while binding to Install Referrer Service", e2.getMessage());
                                                }
                                            } else {
                                                zzgmVar.zza.zzj().zzu().zza("Play Store version 8.3.73 or higher required for Install Referrer");
                                            }
                                        }
                                    }
                                }
                            } else {
                                zzgmVar.zza.zzj().zzn().zza("Install Referrer Reporter is not available");
                            }
                        }
                        zzl().zzt();
                        zzs();
                        Bundle bundle2 = new Bundle();
                        bundle2.putLong("_c", 1L);
                        bundle2.putLong("_r", 1L);
                        bundle2.putLong("_uwa", 0L);
                        bundle2.putLong("_pfo", 0L);
                        String str6 = str2;
                        bundle2.putLong(str6, 0L);
                        String str7 = str;
                        bundle2.putLong(str7, 0L);
                        bundle2.putLong("_et", 1L);
                        if (zzoVar.zzo) {
                            bundle2.putLong("_dac", 1L);
~~~

### com/google/android/gms/internal/play_grouping/zzo.java lines 96-135
~~~java
                return;
            } else {
                zzoVar.zzc.zzb("Waiting to bind to the service.", new Object[0]);
                zzoVar.zze.add(zzeVar);
                return;
            }
        }
        zzoVar.zzc.zzb("Initiate binding to the service.", new Object[0]);
        zzoVar.zze.add(zzeVar);
        zzn zznVar = new zzn(zzoVar, null);
        zzoVar.zzm = zznVar;
        zzoVar.zzh = true;
        if (zzoVar.zzb.bindService(zzoVar.zzi, zznVar, 1)) {
            return;
        }
        zzoVar.zzc.zzb("Failed to bind to the service.", new Object[0]);
        zzoVar.zzh = false;
        Iterator it = zzoVar.zze.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zzc(new zzp());
        }
        zzoVar.zze.clear();
    }

    static /* bridge */ /* synthetic */ void zzq(zzo zzoVar) throws RemoteException {
        zzoVar.zzc.zzb("linkToDeath", new Object[0]);
        try {
            zzoVar.zzn.asBinder().linkToDeath(zzoVar.zzk, 0);
        } catch (RemoteException e) {
            zzoVar.zzc.zza(e, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void zzr(zzo zzoVar) {
        zzoVar.zzc.zzb("unlinkToDeath", new Object[0]);
        zzoVar.zzn.asBinder().unlinkToDeath(zzoVar.zzk, 0);
    }

    private final RemoteException zzv() {
        return new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died."));
~~~

### com/google/android/gms/internal/play_grouping/zzi.java lines 11-34
~~~java
    @Override // com.google.android.gms.internal.play_grouping.zze
    public final void zza() {
        synchronized (this.zza.zzg) {
            try {
                if (this.zza.zzl.get() > 0 && this.zza.zzl.decrementAndGet() > 0) {
                    this.zza.zzc.zzb("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                zzo zzoVar = this.zza;
                if (zzoVar.zzn != null) {
                    zzoVar.zzc.zzb("Unbind from service.", new Object[0]);
                    zzo zzoVar2 = this.zza;
                    zzoVar2.zzb.unbindService(zzoVar2.zzm);
                    this.zza.zzh = false;
                    this.zza.zzn = null;
                    this.zza.zzm = null;
                }
                this.zza.zzw();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
~~~

### com/google/android/gms/internal/playcore_age_signals/zzo.java lines 106-145
~~~java
                zzoVar.zzc.zzc("Waiting to bind to the service.", new Object[0]);
                zzoVar.zze.add(zzeVar);
                return;
            }
        }
        zzd zzdVar = zzoVar.zzc;
        zzdVar.zzc("Initiate binding to the service.", new Object[0]);
        List list = zzoVar.zze;
        list.add(zzeVar);
        zzm zzmVar = new zzm(zzoVar, null);
        zzoVar.zzm = zzmVar;
        zzoVar.zzh = true;
        if (zzoVar.zzb.bindService(zzoVar.zzi, zzmVar, 1)) {
            return;
        }
        zzdVar.zzc("Failed to bind to the service.", new Object[0]);
        zzoVar.zzh = false;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((zze) it.next()).zza(new zzp());
        }
        list.clear();
    }

    static /* bridge */ /* synthetic */ void zzr(zzo zzoVar) throws RemoteException {
        zzoVar.zzc.zzc("linkToDeath", new Object[0]);
        try {
            zzoVar.zzn.asBinder().linkToDeath(zzoVar.zzk, 0);
        } catch (RemoteException e) {
            zzoVar.zzc.zzb(e, "linkToDeath failed", new Object[0]);
        }
    }

    static /* bridge */ /* synthetic */ void zzs(zzo zzoVar) {
        zzoVar.zzc.zzc("unlinkToDeath", new Object[0]);
        zzoVar.zzn.asBinder().unlinkToDeath(zzoVar.zzk, 0);
    }

    private final RemoteException zzv() {
        return new RemoteException(String.valueOf(this.zzd).concat(" : Binder has died."));
~~~

### com/google/android/gms/internal/playcore_age_signals/zzi.java lines 13-36
~~~java

    @Override // com.google.android.gms.internal.playcore_age_signals.zze
    public final void zzb() {
        zzo zzoVar = this.zza;
        synchronized (zzoVar.zzg) {
            try {
                if (zzoVar.zzl.get() > 0 && zzoVar.zzl.decrementAndGet() > 0) {
                    zzoVar.zzc.zzc("Leaving the connection open for other ongoing calls.", new Object[0]);
                    return;
                }
                if (zzoVar.zzn != null) {
                    zzoVar.zzc.zzc("Unbind from service.", new Object[0]);
                    zzoVar.zzb.unbindService(zzoVar.zzm);
                    zzoVar.zzh = false;
                    zzoVar.zzn = null;
                    zzoVar.zzm = null;
                }
                zzoVar.zzw();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
~~~

### com/google/android/gms/common/stats/ConnectionTracker.java lines 41-80
~~~java
                    }
                } finally {
                }
            }
        }
        ConnectionTracker connectionTracker = zzc;
        Preconditions.checkNotNull(connectionTracker);
        return connectionTracker;
    }

    private static void zzb(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
        } catch (IllegalArgumentException | IllegalStateException | NoSuchElementException unused) {
        }
    }

    private final boolean zzc(Context context, String str, Intent intent, ServiceConnection serviceConnection, int i, boolean z, Executor executor) {
        ComponentName component = intent.getComponent();
        if (component != null) {
            String packageName = component.getPackageName();
            "com.google.android.gms".equals(packageName);
            try {
                if ((Wrappers.packageManager(context).getApplicationInfo(packageName, 0).flags & 2097152) != 0) {
                    return false;
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        if (!zzd(serviceConnection)) {
            return zze(context, intent, serviceConnection, i, executor);
        }
        ServiceConnection serviceConnection2 = (ServiceConnection) this.zza.putIfAbsent(serviceConnection, serviceConnection);
        if (serviceConnection2 != null && serviceConnection != serviceConnection2) {
            String.format("Duplicate binding with the same ServiceConnection: %s, %s, %s.", serviceConnection, str, intent.getAction());
        }
        try {
            boolean zZze = zze(context, intent, serviceConnection, i, executor);
            if (zZze) {
                return zZze;
~~~

### com/google/android/gms/common/stats/ConnectionTracker.java lines 84-123
~~~java
            this.zza.remove(serviceConnection, serviceConnection);
        }
    }

    private static boolean zzd(ServiceConnection serviceConnection) {
        return !(serviceConnection instanceof zzt);
    }

    private static final boolean zze(Context context, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!PlatformVersion.isAtLeastQ() || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public boolean bindService(@NonNull Context context, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i) {
        return zzc(context, context.getClass().getName(), intent, serviceConnection, i, true, null);
    }

    @KeepForSdk
    public void unbindService(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        if (!zzd(serviceConnection) || !this.zza.containsKey(serviceConnection)) {
            zzb(context, serviceConnection);
            return;
        }
        try {
            zzb(context, (ServiceConnection) this.zza.get(serviceConnection));
        } finally {
            this.zza.remove(serviceConnection);
        }
    }

    @KeepForSdk
    public void unbindServiceSafe(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        try {
            unbindService(context, serviceConnection);
        } catch (IllegalArgumentException unused) {
        }
~~~

### com/google/android/gms/common/stats/ConnectionTracker.java lines 89-128
~~~java
        return !(serviceConnection instanceof zzt);
    }

    private static final boolean zze(Context context, Intent intent, ServiceConnection serviceConnection, int i, Executor executor) {
        if (executor == null) {
            executor = null;
        }
        return (!PlatformVersion.isAtLeastQ() || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public boolean bindService(@NonNull Context context, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i) {
        return zzc(context, context.getClass().getName(), intent, serviceConnection, i, true, null);
    }

    @KeepForSdk
    public void unbindService(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        if (!zzd(serviceConnection) || !this.zza.containsKey(serviceConnection)) {
            zzb(context, serviceConnection);
            return;
        }
        try {
            zzb(context, (ServiceConnection) this.zza.get(serviceConnection));
        } finally {
            this.zza.remove(serviceConnection);
        }
    }

    @KeepForSdk
    public void unbindServiceSafe(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        try {
            unbindService(context, serviceConnection);
        } catch (IllegalArgumentException unused) {
        }
    }

    @ResultIgnorabilityUnspecified
    public final boolean zza(@NonNull Context context, @NonNull String str, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i, Executor executor) {
        return zzc(context, str, intent, serviceConnection, 4225, true, executor);
~~~

### com/google/android/gms/common/stats/ConnectionTracker.java lines 94-130
~~~java
            executor = null;
        }
        return (!PlatformVersion.isAtLeastQ() || executor == null) ? context.bindService(intent, serviceConnection, i) : context.bindService(intent, i, executor, serviceConnection);
    }

    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public boolean bindService(@NonNull Context context, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i) {
        return zzc(context, context.getClass().getName(), intent, serviceConnection, i, true, null);
    }

    @KeepForSdk
    public void unbindService(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        if (!zzd(serviceConnection) || !this.zza.containsKey(serviceConnection)) {
            zzb(context, serviceConnection);
            return;
        }
        try {
            zzb(context, (ServiceConnection) this.zza.get(serviceConnection));
        } finally {
            this.zza.remove(serviceConnection);
        }
    }

    @KeepForSdk
    public void unbindServiceSafe(@NonNull Context context, @NonNull ServiceConnection serviceConnection) {
        try {
            unbindService(context, serviceConnection);
        } catch (IllegalArgumentException unused) {
        }
    }

    @ResultIgnorabilityUnspecified
    public final boolean zza(@NonNull Context context, @NonNull String str, @NonNull Intent intent, @NonNull ServiceConnection serviceConnection, int i, Executor executor) {
        return zzc(context, str, intent, serviceConnection, 4225, true, executor);
    }
}
~~~

## YYService
Matches: 660

### video/like/ehe.java lines 1-35
~~~java
package video.like;

import android.content.Context;
import android.content.Intent;
import android.opengl.GLSurfaceView;
import android.os.Bundle;
import android.view.View;
import com.yy.iheima.outlets.YYServiceUnboundException;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.kt.common.DisplayUtilsKt;
import sg.bigo.live.download.y;
import sg.bigo.live.image.webp.WebpImageView;
import sg.bigo.live.image.webp.u;
import sg.bigo.live.image.webp.x;
import sg.bigo.live.imchat.videomanager.z;
import sg.bigo.live.model.live.LiveCameraOwnerActivity;
import sg.bigo.live.model.live.LiveVideoViewerActivity;
import sg.bigo.live.model.live.floatwindow.LiveFloatWindowService;
import sg.bigo.live.model.live.forevergame.protol.RoomInfoData;
import sg.bigo.live.model.live.list.C9076p;
import sg.bigo.live.model.live.prepare.LivePrepareFragment;
import sg.bigo.live.model.live.theme.ThemeLiveVideoViewerActivity;
import sg.bigo.live.model.live.utils.LiveAudienceEnterRoomUtils;
import sg.bigo.live.produce.publish.i0;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.room.stat.c;
import sg.bigo.live.uid.Uid;
import video.like.jhe;
import video.like.khe;

~~~

### video/like/ehe.java lines 186-225
~~~java
            bundle.putString("mic_name", strM44239x);
            String strM44241z = c13596x.m44241z();
            if (strM44241z == null) {
                strM44241z = "";
            }
            bundle.putString("mic_avatar", strM44241z);
            try {
                String strI = yk3.i();
                if (strI != null) {
                    Intrinsics.checkNotNull(strI);
                    str = strI;
                }
            } catch (YYServiceUnboundException unused) {
            }
            bundle.putString(RoomInfoData.KEY_AVATAR, str);
        }
        jhe.C13594v c13594v = this.f40752w;
        if (c13594v != null) {
            bundle.putBoolean("extra_lock_room", true);
            bundle.putInt("secret_type", c13594v.m44232y());
            bundle.putLong("secret_info", c13594v.m44233z());
        }
        jhe.C13597y c13597y = this.f40750u;
        if (c13597y != null) {
            bundle.putInt("key_live_open_gift_panel", c13597y.m44244z());
            bundle.putInt("key_live_open_gift_source", c13597y.m44243y());
            bundle.putLong("key_live_open_gift_panel_target_room", c13597y.m44242x());
        }
        String str2 = this.f40746a;
        if (str2 != null) {
            if (str2.length() <= 0) {
                str2 = null;
            }
            if (str2 != null) {
                bundle.putString(LivePrepareFragment.SAVE_KEY_TOPIC, str2);
            }
        }
        jhe.C13598z c13598z = this.f40751v;
        if (c13598z != null) {
            bundle.putString("live_orderid", c13598z.m44246z());
~~~

### video/like/ehe.java lines 363-402
~~~java
                            tdmVar.W(mheVar.m46096w());
                            tdmVar.R(0);
                            tdmVar.d0(yk3.A());
                            tdmVar.O(false);
                            tdmVar.V(false);
                            tdmVar.f0(true);
                            tdmVar.X(false);
                            tdmVar.S(false);
                            tdmVar.c0("");
                            tdmVar.g0(uye.f57892d, lhe.m45460y(mheVar.m46098y(), bundleM40597y), uye.m52053u(uye.f57892d, bundleM40597y));
                            uye.m52058z(mheVar.m46097x());
                            t9b.w().S(tdmVar);
                        } catch (YYServiceUnboundException unused) {
                        }
                    }
                    if (mheVar.m46098y() != 0) {
                        c.t().S(mheVar.m46098y());
                    }
                    try {
                        Context contextM46099z = mheVar.m46099z();
                        Intent intent = new Intent(mheVar.m46099z(), (Class<?>) ThemeLiveVideoViewerActivity.class);
                        Bundle bundle = this.f40749d;
                        if (bundle == null) {
                            bundle = new Bundle();
                        }
                        bundleM40597y.putAll(bundle);
                        bundleM40597y.putInt("extra_live_video_owner_info", mheVar.m46096w());
                        bundleM40597y.putLong("extra_live_video_id", mheVar.m46097x());
                        bundleM40597y.putInt("entrance", mheVar.m46098y());
                        intent.putExtras(bundleM40597y);
                        intent.setFlags(603979776);
                        contextM46099z.startActivity(intent);
                        tjf.x("LiveEnterBuilder", "createViewerActivity() -> ThemeLiveVideoViewerActivity success");
                        i = 0;
                    } catch (Exception e) {
                        eva.z(e, "createViewerActivity() -> ThemeLiveVideoViewerActivity e: ", "LiveEnterBuilder");
                        i = 2;
                        bde.m38524k().m38536J(true);
                        qdp.v(new dhe(), 800L);
                        iM40596x = i;
~~~

### video/like/jgh.java lines 3-42
~~~java
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.p007o.zzz.imchat.chat.quickemoji.QuickEmojiReplyHelperKt;
import com.p007o.zzz.imchat.chat.viewholder.clickaction.ClickUtilsExtKt;
import com.p007o.zzz.imchat.data.PayloadInfo;
import com.p007o.zzz.imchat.recall.C3327y;
import com.p007o.zzz.imchat.utils.C3332x;
import com.p012ss.android.ttvecamera.TECameraResult;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import m.x.compat.tasks.TaskTypeCompat;
import org.json.JSONObject;
import p017j$.util.Objects;
import sg.bigo.core.apicache.GsonHelper;
import sg.bigo.core.eventbus.y;
import sg.bigo.live.bigostat.info.shortvideo.LikeBaseReporter;
import sg.bigo.live.community.mediashare.customemoji.CustomEmojiUtil;
import sg.bigo.live.config.CloudSettingsDelegate;
import sg.bigo.live.imchat.datatypes.BGAtlasShareMessage;
import sg.bigo.live.imchat.datatypes.BGIncomeNotifyMessage;
import sg.bigo.live.imchat.datatypes.BGNoticeMessage;
import sg.bigo.live.imchat.datatypes.BGQuickEmojiReplyMessage;
import sg.bigo.live.imchat.datatypes.BGScamNoticeMessage;
import sg.bigo.live.imchat.datatypes.BGTopicShareMessage;
import sg.bigo.live.imchat.datatypes.BGVideoShareMessage;
import sg.bigo.live.model.component.luckybox.dialog.LuckyBoxAnimDialog;
import sg.bigo.live.pref.C10764z;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.storage.x;
import sg.bigo.sdk.exchangekey.SignUtil;
import sg.bigo.sdk.groupchat.datatype.GroupMember;
~~~

### video/like/jgh.java lines 562-601
~~~java
                    arrayList.clear();
                    arrayList.addAll(linkedHashSet);
                    arrayList.toString();
                    int[] iArr = new int[arrayList.size()];
                    Iterator it = arrayList.iterator();
                    int i5 = 0;
                    while (it.hasNext()) {
                        iArr[i5] = ((Integer) it.next()).intValue();
                        i5++;
                    }
                    try {
                        v7l.m52232a(iArr, new pgh(jghVar));
                    } catch (YYServiceUnboundException unused4) {
                    }
                }
                up2 up2Var = ((z) gt2Var).u;
                if (z && !TextUtils.equals(up2Var.p(), "1") && !TextUtils.equals(up2Var.p(), "1")) {
                    long j = ((z) gt2Var).z;
                    up2Var.getClass();
                    pu1.R(j, "extra_data9", "1");
                }
                if (!z && !gt2Var.m() && !gt2Var.m()) {
                    long j2 = ((z) gt2Var).z;
                    up2Var.getClass();
                    pu1.R(j2, "extra_data0", "1");
                }
                if (z2) {
                    long j3 = ((z) gt2Var).z;
                    up2Var.getClass();
                    i = 1;
                    pu1.R(j3, "extra_data11", String.valueOf(1));
                } else {
                    i = 1;
                }
                if (z3) {
                    long j4 = ((z) gt2Var).z;
                    up2Var.getClass();
                    pu1.R(j4, "extra_data12", String.valueOf(i));
                }
                if (zVar != null) {
~~~

### video/like/jgh.java lines 663-702
~~~java
        return f46510e;
    }

    /* renamed from: a */
    public final String m44196a() {
        return new String(SignUtil.getSecPass());
    }

    /* renamed from: b */
    public final sg.bigo.sdk.message.service.z m44197b() {
        try {
            return vbs.g0();
        } catch (YYServiceUnboundException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public final pm4 m44198h() {
        return this.f46512a;
    }

    /* renamed from: i */
    public final qlg m44199i() {
        return this.f46517v;
    }

    /* renamed from: j */
    public final ze9 m44200j() {
        return this.f46519x;
    }

    /* renamed from: k */
    public final rna m44201k() {
        return this.f46518w;
    }

    /* renamed from: m */
    public final vr2 m44202m() {
        return this.f46520y;
~~~

### video/like/h89.java lines 1-31
~~~java
package video.like;

import android.text.TextUtils;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import m.x.common.utils.Utils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.live.model.component.gift.GiftSendParams;
import sg.bigo.live.model.component.gift.GiftSource;
import sg.bigo.live.model.component.gift.bean.GiftTab;
import sg.bigo.live.model.component.gift.bean.VGiftInfoBean;
import sg.bigo.live.model.live.mystical.MysticalManager;
import sg.bigo.live.model.utils.GiftUtils;
import sg.bigo.live.produce.record.cutme.clip.MakeCommonException;
import sg.bigo.live.room.SessionState;
import video.like.qur;

@SourceDebugExtension({"SMAP\nGiftSendUtils.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GiftSendUtils.kt\nsg/bigo/live/model/component/gift/GiftSendUtils\n+ 2 ObjectExtension.kt\nsg/bigo/live/util/ObjectExtensionKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,208:1\n62#2,5:209\n1#3:214\n*S KotlinDebug\n*F\n+ 1 GiftSendUtils.kt\nsg/bigo/live/model/component/gift/GiftSendUtils\n*L\n100#1:209,5\n*E\n"})
/* loaded from: /tmp/dex2/classes5.dex */
public final class h89 {
    @Nullable
    /* renamed from: x */
    public static LinkedHashMap m42625x(@Nullable String str, int i, int i2, @NotNull GiftSource giftSource, @Nullable String str2, @Nullable String str3, @Nullable String str4, @Nullable String str5, @Nullable GiftSendParams giftSendParams) throws JSONException {
        VGiftInfoBean gift;
        Integer giftParentTabId;
~~~

### video/like/h89.java lines 42-81
~~~java
            linkedHashMap.put("fansgrouprole", String.valueOf(i));
            String strU = ceq.u(yk3.l());
            Intrinsics.checkNotNullExpressionValue(strU, "userAuthDataToJson(...)");
            linkedHashMap.put("PGC", strU);
            qur.C14246z c14246z = qur.f53688e;
            linkedHashMap.put("wealth_level", String.valueOf(c14246z.m49083z().m49069a()));
            linkedHashMap.put("wealth_vip", c14246z.m49083z().m49070b() ? "1" : MakeCommonException.ERROR_CODE_OTHER);
            String strY = e71.y();
            if (!TextUtils.isEmpty(strY)) {
                Intrinsics.checkNotNull(strY);
                linkedHashMap.put("photoframe", strY);
            }
        } catch (YYServiceUnboundException unused) {
        }
        try {
            m42627z(i2, linkedHashMap);
        } catch (Exception unused2) {
        }
        if (str2 != null && !StringsKt.L(str2) && ((str3 != null && !StringsKt.L(str3)) || (str4 != null && !StringsKt.L(str4)))) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("live_id", Utils.j0(t9b.c().getSessionId()));
                jSONObject.put("room_id", Utils.j0(t9b.c().roomId()));
                if (str3 == null) {
                    str3 = MakeCommonException.ERROR_CODE_OTHER;
                }
                jSONObject.put("order_id", str3);
                jSONObject.put("dispatch_id", str2);
                if (str4 == null) {
                    str4 = MakeCommonException.ERROR_CODE_OTHER;
                }
                jSONObject.put("live_orderid", str4);
                String string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                linkedHashMap.put("boost_info", string);
            } catch (Exception unused3) {
            }
        }
        String strI0 = Utils.i0(t9b.c().ownerUid());
        Intrinsics.checkNotNullExpressionValue(strI0, "toUnsignedString(...)");
~~~

### video/like/e4l.java lines 1-32
~~~java
package video.like;

import androidx.annotation.NonNull;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import material.core.DialogAction;
import material.core.MaterialDialog;
import sg.bigo.live.bigostat.info.stat.u;
import sg.bigo.live.manager.video.x;

/* loaded from: /tmp/dex2/classes5.dex */
public final class e4l {

    /* renamed from: video.like.e4l$z */
    final class C13089z implements MaterialDialog.a {

        /* renamed from: w */
        final /* synthetic */ o7b f40425w;

        /* renamed from: x */
        final /* synthetic */ long[] f40426x;

        /* renamed from: y */
        final /* synthetic */ long f40427y;

        /* renamed from: z */
        final /* synthetic */ boolean f40428z;

        C13089z(boolean z, CompatBaseActivity compatBaseActivity, long j, long[] jArr, o7b o7bVar) {
            this.f40428z = z;
            this.f40427y = j;
            this.f40426x = jArr;
~~~

### video/like/e4l.java lines 34-51
~~~java
        }

        /* renamed from: x */
        public final void m40429x(@NonNull MaterialDialog materialDialog, @NonNull DialogAction dialogAction) {
            if (dialogAction == DialogAction.POSITIVE) {
                u.w().d(yek.y(this.f40428z), 7);
                if (!sph.a()) {
                    pkp.z(2131892121, 0);
                    return;
                }
                try {
                    x.r0(this.f40427y, this.f40426x, new f4l(this.f40425w));
                } catch (YYServiceUnboundException unused) {
                }
            }
        }
    }
}
~~~

### video/like/fe4.java lines 1-32
~~~java
package video.like;

import android.content.Context;
import androidx.annotation.NonNull;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.Locale;
import sg.bigo.live.produce.record.cutme.model.CutMeFetchErrorType;
import sg.bigo.live.produce.record.cutme.model.CutMeFetchException;

/* loaded from: /tmp/dex1/classes34.dex */
public final class fe4 {

    /* renamed from: z */
    @NonNull
    private Context f42101z;

    public fe4(@NonNull Context context) {
        context.getClass();
        this.f42101z = context;
    }

    /* renamed from: x */
    public static void m41143x(fe4 fe4Var, ArrayList arrayList, ArrayList arrayList2, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(sp7.m50420z(fe4Var.f42101z), new ee4(fe4Var, arrayList, arrayList2, sioVar));
        } catch (YYServiceUnboundException e) {
~~~

### video/like/fe4.java lines 20-59
~~~java
        this.f42101z = context;
    }

    /* renamed from: x */
    public static void m41143x(fe4 fe4Var, ArrayList arrayList, ArrayList arrayList2, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(sp7.m50420z(fe4Var.f42101z), new ee4(fe4Var, arrayList, arrayList2, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }

    /* renamed from: y */
    public static void m41144y(fe4 fe4Var, int i, int i2, byte b, ArrayList arrayList, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            bpi bpiVarN = up7.N(fe4Var.f42101z, i, i2, 20, b);
            hrp.u("CutMeRemoteSource", String.format(Locale.getDefault(), "FetchList, req: %s", bpiVarN));
            s1l.v().y(bpiVarN, new ce4(fe4Var, arrayList, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }

    /* renamed from: z */
    public static void m41145z(fe4 fe4Var, int i, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        hrp.z("CutMeRemoteSource", "Fetch Group Name, group id = " + i);
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
~~~

### video/like/fe4.java lines 36-67
~~~java

    /* renamed from: y */
    public static void m41144y(fe4 fe4Var, int i, int i2, byte b, ArrayList arrayList, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            bpi bpiVarN = up7.N(fe4Var.f42101z, i, i2, 20, b);
            hrp.u("CutMeRemoteSource", String.format(Locale.getDefault(), "FetchList, req: %s", bpiVarN));
            s1l.v().y(bpiVarN, new ce4(fe4Var, arrayList, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }

    /* renamed from: z */
    public static void m41145z(fe4 fe4Var, int i, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        hrp.z("CutMeRemoteSource", "Fetch Group Name, group id = " + i);
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(up7.N(fe4Var.f42101z, i, 0, 0, (byte) 0), new de4(fe4Var, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }
}
~~~

### video/like/fe4.java lines 51-67
~~~java
    }

    /* renamed from: z */
    public static void m41145z(fe4 fe4Var, int i, sio sioVar) {
        fe4Var.getClass();
        gh6.j(!qdp.z());
        hrp.z("CutMeRemoteSource", "Fetch Group Name, group id = " + i);
        if (!sph.a()) {
            throw new CutMeFetchException(CutMeFetchErrorType.NO_NETWORK);
        }
        try {
            s1l.v().y(up7.N(fe4Var.f42101z, i, 0, 0, (byte) 0), new de4(fe4Var, sioVar));
        } catch (YYServiceUnboundException e) {
            throw new CutMeFetchException(CutMeFetchErrorType.YY_SERVICE_ERROR, e);
        }
    }
}
~~~

### video/like/qjb.java lines 3-42
~~~java
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.o.zzz.dynamicmodule.im.TimelineParams;
import com.p007o.zzz.imchat.chat.view.TempChatHistoryActivity;
import com.p007o.zzz.imchat.chathistory.ChatHistoryFragment;
import com.p007o.zzz.imchat.groupchat.GroupTimelineActivity;
import com.yy.iheima.deeplink.DeepLinkItem;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.iheima.startup.MainActivity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import sg.bigo.live.baggage.BaggageActivity;
import sg.bigo.live.home.tab.EMainTab;
import sg.bigo.live.share.InviteFriendsActivity;
import sg.bigo.live.storage.x;
import video.like.amb;
import video.like.bmb;

/* loaded from: /tmp/dex1/classes29.dex */
public final class qjb extends bp4 {

    /* renamed from: z */
    private ArrayList f53394z;

    /* renamed from: y */
    private static DeepLinkItem f53393y = new C14222z("likevideo://invitefriends[/]?(\\?.*)?");

    /* renamed from: x */
    private static DeepLinkItem f53392x = new C14221y("likevideo://sendtofriends[/]?(\\?.*)?");

    /* renamed from: w */
    private static DeepLinkItem f53391w = new C14220x("likevideo://createfansgroup[/]?(\\?.*)?");

    /* renamed from: v */
    private static DeepLinkItem f53390v = new C14219w("likevideo://chathistory[/]?(\\?.*)?");
~~~

### video/like/qjb.java lines 201-240
~~~java
                }
                if (ae3.y(j)) {
                    return;
                }
                if (lnq.w(b)) {
                    TimelineParams timelineParamsBackToLast = new TimelineParams().chatId(j).backToLast(z);
                    GroupTimelineActivity.f9590W0.getClass();
                    GroupTimelineActivity.C3018z.m8790z(activity, timelineParamsBackToLast);
                } else {
                    int i = (int) j;
                    try {
                        zm0.w(new int[]{i}, fkq.g(), new rjb(this, activity, str, i, z));
                    } catch (YYServiceUnboundException unused) {
                    }
                }
            } catch (NumberFormatException unused2) {
                MainActivity.Ej(activity, wwo.v(), (Intent) null);
            }
        }
    }

    /* renamed from: video.like.qjb$w */
    final class C14219w extends DeepLinkItem {
        /* renamed from: x */
        public final boolean m48853x(String str) {
            return true;
        }

        /* renamed from: z */
        public final void m48854z(Activity activity, String str, Intent intent) {
            if (x.a()) {
                Intent intent2 = new Intent();
                intent2.putExtra("key_deeplink_url", str);
                intent2.putExtra("key_home_ring_source", 2);
                intent2.putExtra("key_home_ring_type", 1);
                intent2.putExtra("key_home_ring_tab_index", 0);
                MainActivity.Ej(activity, EMainTab.RING.getTabName(), intent2);
                return;
            }
            int i = "1".equals(Uri.parse(str).getQueryParameter("inside")) ? 3 : 2;
~~~

### video/like/j7f.java lines 1-31
~~~java
package video.like;

import androidx.annotation.Nullable;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import sg.bigo.live.model.live.p035pk.VSHelper;
import sg.bigo.live.model.live.p035pk.line.views.C9880u;
import sg.bigo.live.pref.C10764z;

/* loaded from: /tmp/dex2/classes5.dex */
public final class j7f {

    /* renamed from: z */
    public static final ArrayList<String> f46271z;

    /* renamed from: video.like.j7f$z */
    final class C13566z extends z5m<roj> {
        final /* synthetic */ z5m val$callback;

        C13566z(z5m z5mVar) {
            this.val$callback = z5mVar;
        }

        public void onUIFail(Throwable th, int i) {
            z5m z5mVar = this.val$callback;
            if (z5mVar != null) {
                z5mVar.onUIFail(th, i);
            }
        }
~~~

### video/like/j7f.java lines 43-82
~~~java
        f46271z = arrayList;
        arrayList.add("nick_name");
        arrayList.add("data1");
        arrayList.add("country");
    }

    /* renamed from: y */
    public static void m44036y(@Nullable C9880u c9880u) {
        int iSelfUid = t9b.c().selfUid();
        if (iSelfUid == 0) {
            try {
                iSelfUid = yk3.A();
            } catch (YYServiceUnboundException unused) {
            }
        }
        int i = iSelfUid;
        VSHelper.f27067d.getClass();
        VSHelper vSHelperM27280z = VSHelper.C9679z.m27280z();
        int i2 = t9b.v().u().mPkUid;
        k7f k7fVar = new k7f(c9880u);
        vSHelperM27280z.getClass();
        Intrinsics.checkNotNullParameter(k7fVar, "callback");
        VSHelper.m27260o(i, i2, 0, 5, null, k7fVar);
    }

    /* renamed from: z */
    public static void m44037z(int i, boolean z, @Nullable z5m<roj> z5mVar) {
        int iSelfUid = t9b.c().selfUid();
        if (iSelfUid == 0) {
            try {
                iSelfUid = yk3.A();
            } catch (YYServiceUnboundException unused) {
            }
        }
        int i2 = iSelfUid;
        int i3 = i == 4 ? 300 : 0;
        if (i == 2) {
            int iM44346v = C10764z.m29909A().f41043W0.m44346v();
            i3 = iM44346v > 0 ? iM44346v : 300;
        }
~~~

### video/like/j7f.java lines 62-94
~~~java
        k7f k7fVar = new k7f(c9880u);
        vSHelperM27280z.getClass();
        Intrinsics.checkNotNullParameter(k7fVar, "callback");
        VSHelper.m27260o(i, i2, 0, 5, null, k7fVar);
    }

    /* renamed from: z */
    public static void m44037z(int i, boolean z, @Nullable z5m<roj> z5mVar) {
        int iSelfUid = t9b.c().selfUid();
        if (iSelfUid == 0) {
            try {
                iSelfUid = yk3.A();
            } catch (YYServiceUnboundException unused) {
            }
        }
        int i2 = iSelfUid;
        int i3 = i == 4 ? 300 : 0;
        if (i == 2) {
            int iM44346v = C10764z.m29909A().f41043W0.m44346v();
            i3 = iM44346v > 0 ? iM44346v : 300;
        }
        HashMap map = new HashMap();
        if (i == 2 && z) {
            map.put("friend_auto_invite", "1");
        }
        VSHelper.f27067d.getClass();
        VSHelper vSHelperM27280z = VSHelper.C9679z.m27280z();
        int i4 = t9b.v().u().mPkUid;
        C13566z c13566z = new C13566z(z5mVar);
        vSHelperM27280z.getClass();
        VSHelper.m27260o(i2, i4, i3, 1, map, c13566z);
    }
}
~~~

### video/like/xch.java lines 1-33
~~~java
package video.like;

import android.os.RemoteException;
import androidx.databinding.ObservableBoolean;
import androidx.databinding.z;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.module.videocommunity.data.SMusicDetailInfo;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import sg.bigo.live.manager.video.x;
import sg.bigo.live.produce.record.music.musiclist.MusicSearchFragment;
import video.like.ul2;

/* loaded from: /tmp/dex2/classes16.dex */
public final class xch extends z implements ul2.y {

    /* renamed from: u */
    private gi8 f60325u;

    /* renamed from: w */
    private MusicSearchFragment f60327w;

    /* renamed from: x */
    private ul2 f60328x;

    /* renamed from: z */
    public ObservableBoolean f60330z = new ObservableBoolean(false);

    /* renamed from: y */
    public ObservableBoolean f60329y = new ObservableBoolean(false);

    /* renamed from: v */
~~~

### video/like/xch.java lines 114-134
~~~java
        }
        if (this.f60322c || z) {
            return;
        }
        this.f60322c = true;
        j5mVar.f46214x++;
        if (j5mVar.f46213w == 0) {
            j5mVar.f46215y = 0;
            j5mVar.f46207c = null;
        }
        try {
            x.M(str, j5mVar.f46215y, j5mVar.f46216z, false, new wch(this, str, j5mVar));
        } catch (YYServiceUnboundException | RemoteException unused) {
        }
    }

    public final void onRefresh() {
        this.f60328x.hide();
        this.f60325u.v.w();
    }
}
~~~

### video/like/p68.java lines 1-32
~~~java
package video.like;

import android.os.IBinder;
import android.os.RemoteException;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import sg.bigo.live.aidl.UserInfoStruct;
import sg.bigo.live.imchat.FollowChatEntryInfo;
import video.like.n68;

/* loaded from: /tmp/dex1/classes29.dex */
final class p68 implements ema {

    /* renamed from: x */
    final /* synthetic */ n68 f51856x;

    /* renamed from: y */
    final /* synthetic */ dqa f51857y;

    /* renamed from: z */
    final /* synthetic */ int f51858z;

    p68(n68 n68Var, int i, dqa dqaVar) {
        this.f51856x = n68Var;
        this.f51858z = i;
        this.f51857y = dqaVar;
    }

    /* renamed from: B7 */
    public final void m47863B7(int i, int i2) throws RemoteException {
        dqa dqaVar = this.f51857y;
        if (dqaVar != null) {
~~~

### video/like/p68.java lines 26-65
~~~java
        this.f51857y = dqaVar;
    }

    /* renamed from: B7 */
    public final void m47863B7(int i, int i2) throws RemoteException {
        dqa dqaVar = this.f51857y;
        if (dqaVar != null) {
            dqaVar.T0(1);
        }
    }

    /* renamed from: Lf */
    public final void m47864Lf(ArrayList arrayList, int[] iArr, long j, int i, int i2) throws RemoteException, YYServiceUnboundException {
        synchronized (this.f51856x.f50015u) {
            try {
                this.f51856x.f50015u.clear();
                for (int i3 = 0; i3 < arrayList.size(); i3++) {
                    long j2 = 4294967295L & ((UserInfoStruct) arrayList.get(i3)).uid;
                    FollowChatEntryInfo followChatEntryInfo = new FollowChatEntryInfo();
                    followChatEntryInfo.mType = iArr[i3];
                    followChatEntryInfo.mTime = j;
                    followChatEntryInfo.mChatId = j2;
                    gn0.w().getString(2131892728);
                    if ("1".equals(((UserInfoStruct) arrayList.get(i3)).gender)) {
                        gn0.w().getString(2131892725);
                    }
                    followChatEntryInfo.mContent = gn0.w().getString(2131892660);
                    int i4 = followChatEntryInfo.mType;
                    if (i4 == 1) {
                        if (!this.f51856x.f50011b.contains(Long.valueOf(j2)) && !this.f51856x.f50010a.contains(Long.valueOf(j2))) {
                            this.f51856x.f50011b.add(Long.valueOf(j2));
                            this.f51856x.f50015u.add(followChatEntryInfo);
                        }
                    } else if (i4 == 0 && !this.f51856x.f50011b.contains(Long.valueOf(j2)) && !this.f51856x.f50010a.contains(Long.valueOf(j2))) {
                        this.f51856x.f50010a.add(Long.valueOf(j2));
                        this.f51856x.f50015u.add(followChatEntryInfo);
                    }
                }
            } finally {
            }
~~~

### video/like/c3k.java lines 1-33
~~~java
package video.like;

import android.os.RemoteException;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.yy.iheima.outlets.YYServiceUnboundException;
import com.yy.sdk.protocol.videocommunity.RecContext;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.Pair;
import m.x.common.utils.Utils;
import sg.bigo.live.config.BeanIdentity;
import sg.bigo.live.manager.payment.VirtualMoney;
import video.like.pua;

/* loaded from: /tmp/dex2/classes5.dex */
public final class c3k {

    /* renamed from: z */
    private static final HashMap<String, Integer> f38385z = new HashMap<>();

    /* renamed from: y */
    @Nullable
    public static np1 f38384y = null;

    /* renamed from: x */
    @Nullable
    public static tvl f38383x = null;

    /* renamed from: video.like.c3k$w */
    static /* synthetic */ class C12885w {

        /* renamed from: z */
~~~

### video/like/c3k.java lines 80-119
~~~java
        C12888z() {
        }

        public void onResponse(auj aujVar) {
        }

        public void onTimeout() {
        }
    }

    @Nullable
    /* renamed from: a */
    public static VirtualMoney m39045a() throws YYServiceUnboundException {
        p2b p2bVarP = vbs.P();
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static VirtualMoney m39046b() {
        p2b p2bVarP;
        try {
            p2bVarP = vbs.P();
        } catch (YYServiceUnboundException unused) {
            p2bVarP = null;
        }
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused2) {
            return null;
~~~

### video/like/c3k.java lines 98-137
~~~java
            return p2bVarP.dd();
        } catch (RemoteException unused) {
            return null;
        }
    }

    @Nullable
    /* renamed from: b */
    public static VirtualMoney m39046b() {
        p2b p2bVarP;
        try {
            p2bVarP = vbs.P();
        } catch (YYServiceUnboundException unused) {
            p2bVarP = null;
        }
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused2) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m39047c(lma lmaVar) throws YYServiceUnboundException {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                return;
            }
            p2bVarP.F2(new y19(lmaVar));
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: d */
    public static void m39048d(int i, y5m<k6j> y5mVar) {
        l6j l6jVar = new l6j();
~~~

### video/like/c3k.java lines 112-151
~~~java
        }
        if (p2bVarP == null) {
            return null;
        }
        try {
            return p2bVarP.dd();
        } catch (RemoteException unused2) {
            return null;
        }
    }

    /* renamed from: c */
    public static void m39047c(lma lmaVar) throws YYServiceUnboundException {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                return;
            }
            p2bVarP.F2(new y19(lmaVar));
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: d */
    public static void m39048d(int i, y5m<k6j> y5mVar) {
        l6j l6jVar = new l6j();
        l6jVar.z = 48;
        l6jVar.x = i;
        s1l.v().y(l6jVar, new C12887y(y5mVar));
    }

    /* renamed from: e */
    public static boolean m39049e() {
        tvl tvlVar = f38383x;
        return tvlVar != null && tvlVar.z();
    }

    /* renamed from: f */
    private static int m39050f(int i, String str, long j, boolean z) throws YYServiceUnboundException {
        long beanAmount;
~~~

### video/like/c3k.java lines 119-158
~~~java
            return null;
        }
    }

    /* renamed from: c */
    public static void m39047c(lma lmaVar) throws YYServiceUnboundException {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                return;
            }
            p2bVarP.F2(new y19(lmaVar));
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: d */
    public static void m39048d(int i, y5m<k6j> y5mVar) {
        l6j l6jVar = new l6j();
        l6jVar.z = 48;
        l6jVar.x = i;
        s1l.v().y(l6jVar, new C12887y(y5mVar));
    }

    /* renamed from: e */
    public static boolean m39049e() {
        tvl tvlVar = f38383x;
        return tvlVar != null && tvlVar.z();
    }

    /* renamed from: f */
    private static int m39050f(int i, String str, long j, boolean z) throws YYServiceUnboundException {
        long beanAmount;
        if (f38385z.get(str) == null) {
            return 4;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VirtualMoney virtualMoneyM39045a = m39045a();
        if (virtualMoneyM39045a == null || jCurrentTimeMillis - virtualMoneyM39045a.getDiamondAmountTime() >= r0.intValue() * 1000) {
            return 3;
~~~

### video/like/c3k.java lines 138-177
~~~java
        l6jVar.z = 48;
        l6jVar.x = i;
        s1l.v().y(l6jVar, new C12887y(y5mVar));
    }

    /* renamed from: e */
    public static boolean m39049e() {
        tvl tvlVar = f38383x;
        return tvlVar != null && tvlVar.z();
    }

    /* renamed from: f */
    private static int m39050f(int i, String str, long j, boolean z) throws YYServiceUnboundException {
        long beanAmount;
        if (f38385z.get(str) == null) {
            return 4;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        VirtualMoney virtualMoneyM39045a = m39045a();
        if (virtualMoneyM39045a == null || jCurrentTimeMillis - virtualMoneyM39045a.getDiamondAmountTime() >= r0.intValue() * 1000) {
            return 3;
        }
        if (i == 16) {
            return cw3.y(virtualMoneyM39045a, j, i);
        }
        if (i == 2) {
            if (z) {
                return cw3.y(virtualMoneyM39045a, j, i);
            }
            beanAmount = virtualMoneyM39045a.getDiamondAmount();
            long beanAmount2 = virtualMoneyM39045a.getBeanAmount();
            if (beanAmount < j && f38384y != null && TextUtils.equals(str, "send_gift")) {
                int i2 = C12885w.f38386z[f38384y.y(beanAmount2).ordinal()];
                if (i2 == 1) {
                    return ((long) Math.floor(((double) beanAmount2) * f38384y.z())) + beanAmount >= j ? 7 : 8;
                }
                if (i2 == 2) {
                    if (beanAmount2 >= ((long) Math.ceil(j * f38384y.x()))) {
                        return f38384y.w() ? 5 : 6;
                    }
~~~

### video/like/c3k.java lines 204-243
~~~java
        return Boolean.TRUE;
    }

    /* renamed from: h */
    public static void m39052h(dqa dqaVar) {
        try {
            p2b p2bVarP = vbs.P();
            if (p2bVarP == null) {
                dqaVar.T0(12);
            } else {
                p2bVarP.b9(new C12886x(dqaVar));
            }
        } catch (RemoteException | YYServiceUnboundException unused) {
        }
    }

    /* renamed from: i */
    public static void m39053i(String str) {
        try {
            ztj ztjVar = new ztj();
            ztjVar.z = 48;
            ztjVar.x = yk3.A();
            ztjVar.b = Utils.l(gn0.w());
            ztjVar.u = str;
            ztjVar.v = fvj.a();
            s1l.v().y(ztjVar, new C12888z());
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m39054u(int i, long j) throws YYServiceUnboundException {
        long j2;
        if (j > 0 && f38385z.get("send_gift") != null) {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
~~~

### video/like/c3k.java lines 218-257
~~~java
    }

    /* renamed from: i */
    public static void m39053i(String str) {
        try {
            ztj ztjVar = new ztj();
            ztjVar.z = 48;
            ztjVar.x = yk3.A();
            ztjVar.b = Utils.l(gn0.w());
            ztjVar.u = str;
            ztjVar.v = fvj.a();
            s1l.v().y(ztjVar, new C12888z());
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m39054u(int i, long j) throws YYServiceUnboundException {
        long j2;
        if (j > 0 && f38385z.get("send_gift") != null) {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
                m39047c(null);
                return new Pair(-1L, -1L);
            }
            long diamondAmount = virtualMoneyM39045a.getDiamondAmount() / j;
            long beanAmount = virtualMoneyM39045a.getBeanAmount();
            if (i == 1) {
                j2 = beanAmount / j;
            } else if (f38384y != null && TextUtils.equals("send_gift", "send_gift") && f38384y.y(beanAmount) == BeanIdentity.SMALL_RICH && f38384y.w()) {
                long jCeil = (long) Math.ceil(j * f38384y.x());
                if (jCeil > 0) {
                    j2 = beanAmount / jCeil;
                }
            } else {
                j2 = 0;
~~~

### video/like/c3k.java lines 227-266
~~~java
            ztjVar.u = str;
            ztjVar.v = fvj.a();
            s1l.v().y(ztjVar, new C12888z());
        } catch (YYServiceUnboundException unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* renamed from: u */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair m39054u(int i, long j) throws YYServiceUnboundException {
        long j2;
        if (j > 0 && f38385z.get("send_gift") != null) {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
                m39047c(null);
                return new Pair(-1L, -1L);
            }
            long diamondAmount = virtualMoneyM39045a.getDiamondAmount() / j;
            long beanAmount = virtualMoneyM39045a.getBeanAmount();
            if (i == 1) {
                j2 = beanAmount / j;
            } else if (f38384y != null && TextUtils.equals("send_gift", "send_gift") && f38384y.y(beanAmount) == BeanIdentity.SMALL_RICH && f38384y.w()) {
                long jCeil = (long) Math.ceil(j * f38384y.x());
                if (jCeil > 0) {
                    j2 = beanAmount / jCeil;
                }
            } else {
                j2 = 0;
            }
            if (diamondAmount <= 0 || i == 1) {
                diamondAmount = 0;
            }
            return new Pair(Long.valueOf(diamondAmount), Long.valueOf(j2 > 0 ? j2 : 0L));
        }
        return new Pair(-1L, -1L);
    }

~~~

### video/like/c3k.java lines 301-340
~~~java
            return false;
        }
        try {
            VirtualMoney virtualMoneyM39045a = m39045a();
            if (virtualMoneyM39045a == null) {
                m39047c(null);
                return false;
            }
            if (f38384y != null) {
                return virtualMoneyM39045a.getBeanAmount() >= ((long) Math.ceil(((double) j) * f38384y.x()));
            }
            return false;
        } catch (YYServiceUnboundException unused) {
            return false;
        }
    }

    /* renamed from: z */
    public static boolean m39059z(long j, int i, String str, pua.z zVar, boolean z, boolean z2) {
        int i2 = z2 ? -7 : 1;
        try {
            if (m39051g(str).booleanValue()) {
                zVar.me(i2);
                return true;
            }
            if (z) {
                zVar.me(-4);
                return true;
            }
            int iM39050f = m39050f(i, str, j, z2);
            if (iM39050f != 1) {
                if (iM39050f == 2) {
                    zVar.me(-1);
                    return true;
                }
                switch (iM39050f) {
                    case -10:
                    case -9:
                    case -8:
                    case -7:
~~~

### video/like/icp.java lines 1-35
~~~java
package video.like;

import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.Nullable;
import com.facebook.internal.CallbackManagerImpl;
import com.yy.iheima.CompatBaseActivity;
import com.yy.iheima.outlets.YYServiceUnboundException;
import java.util.ArrayList;
import sg.bigo.core.base.IBaseDialog;
import sg.bigo.live.accountAuth.VKIDAuth;
import sg.bigo.live.accountAuth.i;
import sg.bigo.live.accountAuth.v;
import sg.bigo.live.model.live.prepare.LivePrepareFragment;
import sg.bigo.live.protocol.share.Result;
import sg.bigo.live.setting.BigoLiveAccountActivity;

/* loaded from: /tmp/dex2/classes5.dex */
public final class icp implements e1b {

    /* renamed from: b */
    private VKIDAuth f45281b;

    /* renamed from: c */
    private CompatBaseActivity f45282c;

    /* renamed from: u */
    private i f45283u;

    /* renamed from: v */
    private CallbackManagerImpl f45284v;

    /* renamed from: w */
    private final LivePrepareFragment f45285w;

~~~

### video/like/icp.java lines 84-123
~~~java

    public icp(LivePrepareFragment livePrepareFragment) {
        this.f45285w = livePrepareFragment;
        if (livePrepareFragment.getActivity() instanceof CompatBaseActivity) {
            this.f45282c = livePrepareFragment.getActivity();
        }
    }

    /* renamed from: b */
    public static void m43328b(LivePrepareFragment.C10008s c10008s) {
        try {
            y9e.m54283z(new lcp(c10008s));
        } catch (YYServiceUnboundException unused) {
            tjf.x("ThirdAccountBindManager", "check3rdPartyBinding onGetFailed");
        }
    }

    /* renamed from: e */
    private void m43329e() {
        if (this.f45284v == null || this.f45283u == null) {
            this.f45284v = new CallbackManagerImpl();
            this.f45283u = new i(this.f45282c, false, true, new C13483z());
        }
    }

    /* renamed from: z */
    public static void m43333z(icp icpVar, int i, boolean z, int i2) {
        icpVar.getClass();
        if (2 == i && !z) {
            Intent intent = new Intent();
            CompatBaseActivity compatBaseActivity = icpVar.f45282c;
            intent.setClass(compatBaseActivity, BigoLiveAccountActivity.class);
            compatBaseActivity.startActivityForResult(intent, 3);
            return;
        }
        if (i2 == 2131364122) {
            icpVar.m43329e();
            icpVar.f45283u.k(icpVar.f45284v, icpVar.f45285w);
            InterfaceC13480w interfaceC13480w = icpVar.f45287y;
            if (interfaceC13480w != null) {
~~~

## ProtocolCompat
Matches: 37

### video/like/xoi.java lines 53-84
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f60720f;
    }

    public final void setSeq(int i) {
        this.f60720f = i;
    }

    public final int size() {
        return super/*sg.bigo.live.protocol.IProtocolCompat32*/.size() + C() + 16 + h1l.z(this.f60723i) + h1l.z(this.f60724j) + 4 + h1l.z(this.f60726l);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.f60718c = D(byteBuffer);
            this.f60719d = byteBuffer.getInt();
            this.f60720f = byteBuffer.getInt();
            this.f60721g = byteBuffer.getInt();
            this.f60722h = byteBuffer.getInt();
            this.f60723i = b1l.z(byteBuffer);
            this.f60724j = b1l.z(byteBuffer);
            this.f60725k = byteBuffer.getInt();
            this.f60726l = b1l.z(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }
}
~~~

### video/like/ehi.java lines 1-36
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
public final class ehi implements k5b {

    /* renamed from: v */
    private int f40758v;

    /* renamed from: x */
    private int f40760x;

    /* renamed from: z */
    private int f40762z;

    /* renamed from: u */
    @NotNull
    public static final C13117z f40757u = new C13117z(null);

    /* renamed from: b */
    private static int f40756b = 1061908;

    /* renamed from: y */
    @Nullable
    private String f40761y = "";

    /* renamed from: w */
    @NotNull
~~~

### video/like/ehi.java lines 75-114
~~~java
    }

    public final int seq() {
        return this.f40762z;
    }

    public final void setSeq(int i) {
        this.f40762z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
~~~

### video/like/ehi.java lines 78-117
~~~java
        return this.f40762z;
    }

    public final void setSeq(int i) {
        this.f40762z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/khi.java lines 1-36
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
~~~

### video/like/khi.java lines 85-124
~~~java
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
~~~

### video/like/khi.java lines 88-127
~~~java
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
~~~

### video/like/dhi.java lines 1-36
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
~~~

### video/like/dhi.java lines 67-106
~~~java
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
~~~

### video/like/dhi.java lines 70-109
~~~java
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

~~~

### video/like/ghi.java lines 1-36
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

~~~

### video/like/ghi.java lines 189-228
~~~java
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
~~~

### video/like/ghi.java lines 192-231
~~~java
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
~~~

### video/like/ihi.java lines 1-36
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
~~~

### video/like/ihi.java lines 137-176
~~~java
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
~~~

### video/like/ihi.java lines 140-179
~~~java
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
~~~

### video/like/hhi.java lines 1-38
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

~~~

### video/like/hhi.java lines 203-242
~~~java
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
~~~

### video/like/hhi.java lines 206-245
~~~java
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
~~~

### video/like/w1j.java lines 1-38
~~~java
package video.like;

import com.appsflyer.internal.t;
import com.yy.sdk.protocol.videocommunity.RecContext;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex2/classes5.dex */
public final class w1j implements k5b {

    /* renamed from: b */
    private static int f59138b;

    /* renamed from: w */
    private int f59141w;

    /* renamed from: x */
    private int f59142x;

    /* renamed from: y */
    private long f59143y;

    /* renamed from: z */
    private int f59144z;

    /* renamed from: v */
    @NotNull
    private RecContext f59140v = new RecContext();

    /* renamed from: u */
    @NotNull
    private LinkedHashMap f59139u = new LinkedHashMap();
~~~

### video/like/w1j.java lines 57-96
~~~java
    /* renamed from: b */
    public final void m52869b(int i) {
        this.f59142x = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f59144z);
        byteBuffer.putLong(this.f59143y);
        byteBuffer.putInt(this.f59142x);
        byteBuffer.putInt(this.f59141w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        IProtocolCompat32.z.w(byteBuffer, recContext, true);
        h1l.a(byteBuffer, this.f59139u, String.class);
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
~~~

### video/like/w1j.java lines 60-99
~~~java
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f59144z);
        byteBuffer.putLong(this.f59143y);
        byteBuffer.putInt(this.f59142x);
        byteBuffer.putInt(this.f59141w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        IProtocolCompat32.z.w(byteBuffer, recContext, true);
        h1l.a(byteBuffer, this.f59139u, String.class);
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
~~~

### video/like/w1j.java lines 74-113
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
        StringBuilder sbY = t.y(i, j, " PCS_GetRecomShareReq{seqId=", ",owner=");
        b9g.z(i2, i3, ",shareType=", ",operation=", sbY);
        sbY.append(",recContext=");
        sbY.append(recContext);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m52870u(long j) {
        this.f59143y = j;
    }
~~~

### video/like/w1j.java lines 77-116
~~~java
    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
        StringBuilder sbY = t.y(i, j, " PCS_GetRecomShareReq{seqId=", ",owner=");
        b9g.z(i2, i3, ",shareType=", ",operation=", sbY);
        sbY.append(",recContext=");
        sbY.append(recContext);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m52870u(long j) {
        this.f59143y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
~~~

### video/like/chi.java lines 1-36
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

~~~

### video/like/chi.java lines 113-152
~~~java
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
~~~

### video/like/chi.java lines 116-155
~~~java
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
~~~

### video/like/jhi.java lines 1-37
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
~~~

### video/like/jhi.java lines 147-186
~~~java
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
~~~

### video/like/jhi.java lines 150-189
~~~java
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
~~~

### video/like/mhi.java lines 1-36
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
public final class mhi implements k5b {

    /* renamed from: v */
    private byte f49305v;

    /* renamed from: w */
    private int f49306w;

    /* renamed from: z */
    private int f49309z;

    /* renamed from: u */
    @NotNull
    public static final C13865z f49304u = new C13865z(null);

    /* renamed from: b */
    private static int f49303b = 260628;

    /* renamed from: y */
    @NotNull
    private t13 f49308y = new t13();

    /* renamed from: x */
    @Nullable
~~~

### video/like/mhi.java lines 74-113
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f49309z;
    }

    public final void setSeq(int i) {
        this.f49309z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f49308y;
        zVar.getClass();
        return 4 + IProtocolCompat32.z.z(t13Var, true) + h1l.z(this.f49307x) + 5;
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSalt{seqId=" + this.f49309z + ",clientInfo=" + this.f49308y + ",account=" + this.f49307x + ",type=" + this.f49306w + ",gen=" + ((int) this.f49305v) + "}";
    }

    /* renamed from: u */
    public final void m46105u(@Nullable String str) {
        this.f49307x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f49309z = byteBuffer.getInt();
            this.f49308y.unmarshall(byteBuffer);
            this.f49307x = b1l.z(byteBuffer);
            this.f49306w = byteBuffer.getInt();
            this.f49305v = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
~~~

### video/like/mhi.java lines 77-116
~~~java
    public final int seq() {
        return this.f49309z;
    }

    public final void setSeq(int i) {
        this.f49309z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f49308y;
        zVar.getClass();
        return 4 + IProtocolCompat32.z.z(t13Var, true) + h1l.z(this.f49307x) + 5;
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSalt{seqId=" + this.f49309z + ",clientInfo=" + this.f49308y + ",account=" + this.f49307x + ",type=" + this.f49306w + ",gen=" + ((int) this.f49305v) + "}";
    }

    /* renamed from: u */
    public final void m46105u(@Nullable String str) {
        this.f49307x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f49309z = byteBuffer.getInt();
            this.f49308y.unmarshall(byteBuffer);
            this.f49307x = b1l.z(byteBuffer);
            this.f49306w = byteBuffer.getInt();
            this.f49305v = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/qhi.java lines 1-36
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

~~~

### video/like/qhi.java lines 134-173
~~~java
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
~~~

## IProtocol
Matches: 37

### video/like/xoi.java lines 53-84
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f60720f;
    }

    public final void setSeq(int i) {
        this.f60720f = i;
    }

    public final int size() {
        return super/*sg.bigo.live.protocol.IProtocolCompat32*/.size() + C() + 16 + h1l.z(this.f60723i) + h1l.z(this.f60724j) + 4 + h1l.z(this.f60726l);
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.f60718c = D(byteBuffer);
            this.f60719d = byteBuffer.getInt();
            this.f60720f = byteBuffer.getInt();
            this.f60721g = byteBuffer.getInt();
            this.f60722h = byteBuffer.getInt();
            this.f60723i = b1l.z(byteBuffer);
            this.f60724j = b1l.z(byteBuffer);
            this.f60725k = byteBuffer.getInt();
            this.f60726l = b1l.z(byteBuffer);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }
}
~~~

### video/like/ehi.java lines 1-36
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
public final class ehi implements k5b {

    /* renamed from: v */
    private int f40758v;

    /* renamed from: x */
    private int f40760x;

    /* renamed from: z */
    private int f40762z;

    /* renamed from: u */
    @NotNull
    public static final C13117z f40757u = new C13117z(null);

    /* renamed from: b */
    private static int f40756b = 1061908;

    /* renamed from: y */
    @Nullable
    private String f40761y = "";

    /* renamed from: w */
    @NotNull
~~~

### video/like/ehi.java lines 75-114
~~~java
    }

    public final int seq() {
        return this.f40762z;
    }

    public final void setSeq(int i) {
        this.f40762z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
~~~

### video/like/ehi.java lines 78-117
~~~java
        return this.f40762z;
    }

    public final void setSeq(int i) {
        this.f40762z = i;
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/khi.java lines 1-36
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
~~~

### video/like/khi.java lines 85-124
~~~java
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
~~~

### video/like/khi.java lines 88-127
~~~java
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
~~~

### video/like/dhi.java lines 1-36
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
~~~

### video/like/dhi.java lines 67-106
~~~java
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
~~~

### video/like/dhi.java lines 70-109
~~~java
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

~~~

### video/like/ghi.java lines 1-36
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

~~~

### video/like/ghi.java lines 189-228
~~~java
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
~~~

### video/like/ghi.java lines 192-231
~~~java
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
~~~

### video/like/ihi.java lines 1-36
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
~~~

### video/like/ihi.java lines 137-176
~~~java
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
~~~

### video/like/ihi.java lines 140-179
~~~java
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
~~~

### video/like/hhi.java lines 1-38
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

~~~

### video/like/hhi.java lines 203-242
~~~java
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
~~~

### video/like/hhi.java lines 206-245
~~~java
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
~~~

### video/like/w1j.java lines 1-38
~~~java
package video.like;

import com.appsflyer.internal.t;
import com.yy.sdk.protocol.videocommunity.RecContext;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sg.bigo.live.protocol.IProtocolCompat32;
import sg.bigo.svcapi.proto.InvalidProtocolData;

/* loaded from: /tmp/dex2/classes5.dex */
public final class w1j implements k5b {

    /* renamed from: b */
    private static int f59138b;

    /* renamed from: w */
    private int f59141w;

    /* renamed from: x */
    private int f59142x;

    /* renamed from: y */
    private long f59143y;

    /* renamed from: z */
    private int f59144z;

    /* renamed from: v */
    @NotNull
    private RecContext f59140v = new RecContext();

    /* renamed from: u */
    @NotNull
    private LinkedHashMap f59139u = new LinkedHashMap();
~~~

### video/like/w1j.java lines 57-96
~~~java
    /* renamed from: b */
    public final void m52869b(int i) {
        this.f59142x = i;
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f59144z);
        byteBuffer.putLong(this.f59143y);
        byteBuffer.putInt(this.f59142x);
        byteBuffer.putInt(this.f59141w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        IProtocolCompat32.z.w(byteBuffer, recContext, true);
        h1l.a(byteBuffer, this.f59139u, String.class);
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
~~~

### video/like/w1j.java lines 60-99
~~~java
    }

    @NotNull
    public final ByteBuffer marshall(@NotNull ByteBuffer byteBuffer) {
        Intrinsics.checkNotNullParameter(byteBuffer, "out");
        byteBuffer.putInt(this.f59144z);
        byteBuffer.putLong(this.f59143y);
        byteBuffer.putInt(this.f59142x);
        byteBuffer.putInt(this.f59141w);
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        IProtocolCompat32.z.w(byteBuffer, recContext, true);
        h1l.a(byteBuffer, this.f59139u, String.class);
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
~~~

### video/like/w1j.java lines 74-113
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
        StringBuilder sbY = t.y(i, j, " PCS_GetRecomShareReq{seqId=", ",owner=");
        b9g.z(i2, i3, ",shareType=", ",operation=", sbY);
        sbY.append(",recContext=");
        sbY.append(recContext);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m52870u(long j) {
        this.f59143y = j;
    }
~~~

### video/like/w1j.java lines 77-116
~~~java
    public final int seq() {
        return this.f59144z;
    }

    public final void setSeq(int i) {
        this.f59144z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        RecContext recContext = this.f59140v;
        zVar.getClass();
        return h1l.x(this.f59139u) + IProtocolCompat32.z.z(recContext, true) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f59144z;
        long j = this.f59143y;
        int i2 = this.f59142x;
        int i3 = this.f59141w;
        RecContext recContext = this.f59140v;
        LinkedHashMap linkedHashMap = this.f59139u;
        StringBuilder sbY = t.y(i, j, " PCS_GetRecomShareReq{seqId=", ",owner=");
        b9g.z(i2, i3, ",shareType=", ",operation=", sbY);
        sbY.append(",recContext=");
        sbY.append(recContext);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m52870u(long j) {
        this.f59143y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
~~~

### video/like/chi.java lines 1-36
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

~~~

### video/like/chi.java lines 113-152
~~~java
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
~~~

### video/like/chi.java lines 116-155
~~~java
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
~~~

### video/like/jhi.java lines 1-37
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
~~~

### video/like/jhi.java lines 147-186
~~~java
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
~~~

### video/like/jhi.java lines 150-189
~~~java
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
~~~

### video/like/mhi.java lines 1-36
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
public final class mhi implements k5b {

    /* renamed from: v */
    private byte f49305v;

    /* renamed from: w */
    private int f49306w;

    /* renamed from: z */
    private int f49309z;

    /* renamed from: u */
    @NotNull
    public static final C13865z f49304u = new C13865z(null);

    /* renamed from: b */
    private static int f49303b = 260628;

    /* renamed from: y */
    @NotNull
    private t13 f49308y = new t13();

    /* renamed from: x */
    @Nullable
~~~

### video/like/mhi.java lines 74-113
~~~java
        return byteBuffer;
    }

    public final int seq() {
        return this.f49309z;
    }

    public final void setSeq(int i) {
        this.f49309z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f49308y;
        zVar.getClass();
        return 4 + IProtocolCompat32.z.z(t13Var, true) + h1l.z(this.f49307x) + 5;
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSalt{seqId=" + this.f49309z + ",clientInfo=" + this.f49308y + ",account=" + this.f49307x + ",type=" + this.f49306w + ",gen=" + ((int) this.f49305v) + "}";
    }

    /* renamed from: u */
    public final void m46105u(@Nullable String str) {
        this.f49307x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f49309z = byteBuffer.getInt();
            this.f49308y.unmarshall(byteBuffer);
            this.f49307x = b1l.z(byteBuffer);
            this.f49306w = byteBuffer.getInt();
            this.f49305v = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
~~~

### video/like/mhi.java lines 77-116
~~~java
    public final int seq() {
        return this.f49309z;
    }

    public final void setSeq(int i) {
        this.f49309z = i;
    }

    public final int size() {
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f49308y;
        zVar.getClass();
        return 4 + IProtocolCompat32.z.z(t13Var, true) + h1l.z(this.f49307x) + 5;
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSalt{seqId=" + this.f49309z + ",clientInfo=" + this.f49308y + ",account=" + this.f49307x + ",type=" + this.f49306w + ",gen=" + ((int) this.f49305v) + "}";
    }

    /* renamed from: u */
    public final void m46105u(@Nullable String str) {
        this.f49307x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f49309z = byteBuffer.getInt();
            this.f49308y.unmarshall(byteBuffer);
            this.f49307x = b1l.z(byteBuffer);
            this.f49306w = byteBuffer.getInt();
            this.f49305v = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/qhi.java lines 1-36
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

~~~

### video/like/qhi.java lines 134-173
~~~java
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
~~~

## connectService
Matches: 1

### com/google/android/gms/common/api/GoogleApi.java lines 212-251
~~~java
        }
        builder.zab(account);
        Api.ApiOptions apiOptions3 = this.zae;
        Set<Scope> setEmptySet = (!(apiOptions3 instanceof Api.ApiOptions.HasGoogleSignInAccountOptions) || (googleSignInAccount = ((Api.ApiOptions.HasGoogleSignInAccountOptions) apiOptions3).getGoogleSignInAccount()) == null) ? Collections.emptySet() : googleSignInAccount.getRequestedScopes();
        builder.zaa(setEmptySet);
        builder.zac(this.zab.getClass().getName());
        builder.setRealClientPackageName(this.zab.getPackageName());
        return builder;
    }

    @NonNull
    @KeepForSdk
    protected Task<Boolean> disconnectService() {
        return this.zaa.zan(this);
    }

    @NonNull
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doBestEffortWrite(@NonNull T t) {
        zad(2, t);
        return t;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
    public <TResult, A extends Api.AnyClient> Task<TResult> doBestEffortWrite(@NonNull TaskApiCall<A, TResult> taskApiCall) {
        return zae(2, taskApiCall);
    }

    @NonNull
    @KeepForSdk
    public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T doRead(@NonNull T t) {
        zad(0, t);
        return t;
    }

    @NonNull
    @ResultIgnorabilityUnspecified
    @KeepForSdk
~~~

## sendMessage
Matches: 153

### video/like/yhq.java lines 612-651
~~~java
    }

    /* renamed from: e */
    public final void m54401e(int i) {
        h83.x(i, "makeToastForInviteFailed:", "UserMicView");
        if (i == 35) {
            pye.m48496z(gn0.v(), ComponentBusEvent.EVENT_LIVE_PERMISSION_INVITE_TOAST, new HashMap());
        }
    }

    /* renamed from: f */
    public final void m54402f(Message message) {
        this.f61504i.sendMessage(message);
    }

    /* renamed from: g */
    public final void m54403g() {
        if (this.f61508m.get() == null || this.f61502g == null) {
            return;
        }
        if (!uog.f()) {
            this.f61502g.w.setVisibility(0);
        }
        if (m54381C()) {
            this.f61502g.y.setVisibility(0);
        } else {
            this.f61502g.y.setVisibility(8);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) throws NumberFormatException {
        zhd zhdVar;
        int i = message.what;
        WeakReference<kya> weakReference = this.f61508m;
        switch (i) {
            case 1:
                ((hpg) this).v = 1;
                break;
            case 2:
~~~

### video/like/yq9.java lines 80-119
~~~java
        /* renamed from: y */
        public final cm5 mo12973y(Runnable runnable, long j, TimeUnit timeUnit) {
            if (timeUnit == null) {
                throw new NullPointerException("unit == null");
            }
            if (this.f61767y) {
                return EmptyDisposable.INSTANCE;
            }
            Handler handler = this.f61768z;
            RunnableC14956y runnableC14956y = new RunnableC14956y(handler, runnable);
            Message messageObtain = Message.obtain(handler, runnableC14956y);
            messageObtain.obj = this;
            this.f61768z.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.f61767y) {
                return runnableC14956y;
            }
            this.f61768z.removeCallbacks(runnableC14956y);
            return EmptyDisposable.INSTANCE;
        }
    }

    yq9(Handler handler) {
        this.f61763y = handler;
    }

    @Override // video.like.krm
    /* renamed from: w */
    public final cm5 mo12970w(Runnable runnable, long j, TimeUnit timeUnit) {
        if (runnable == null) {
            throw new NullPointerException("run == null");
        }
        if (timeUnit == null) {
            throw new NullPointerException("unit == null");
        }
        Handler handler = this.f61763y;
        RunnableC14956y runnableC14956y = new RunnableC14956y(handler, runnable);
        handler.postDelayed(runnableC14956y, timeUnit.toMillis(j));
        return runnableC14956y;
    }

~~~

### video/like/vap.java lines 319-358
~~~java
        if (gv6Var != null) {
            Intrinsics.checkNotNull(gv6Var);
            gv6Var.m42346v();
            this.f58291y = null;
        }
    }

    /* renamed from: i */
    private static void m52322i(Handler handler, Message message) {
        if (message == null || handler == null) {
            return;
        }
        handler.sendMessage(message);
    }

    /* renamed from: u */
    public static final void m52323u(vap vapVar, C14649y c14649y) {
        jkf jkfVar = jkf.f46658z;
        jkf.m44297z("VideoEncoderCore", "handleStartRecording " + c14649y);
        EGLContext eGLContextM52342y = c14649y.m52342y();
        int iM52341x = c14649y.m52341x();
        int iM52338u = c14649y.m52338u();
        int iM52339v = c14649y.m52339v();
        int iM52343z = c14649y.m52343z();
        int iM52340w = c14649y.m52340w();
        try {
            MediaFormat mediaFormatCreateVideoFormat = MediaFormat.createVideoFormat("video/avc", iM52338u, iM52339v);
            Intrinsics.checkNotNullExpressionValue(mediaFormatCreateVideoFormat, "createVideoFormat(...)");
            mediaFormatCreateVideoFormat.setInteger("color-format", 2130708361);
            mediaFormatCreateVideoFormat.setInteger("bitrate", iM52343z);
            mediaFormatCreateVideoFormat.setInteger("frame-rate", iM52340w);
            mediaFormatCreateVideoFormat.setInteger("i-frame-interval", 1);
            hz6 hz6Var = new hz6(mediaFormatCreateVideoFormat, "video/avc");
            vapVar.f58288v = hz6Var;
            if (vapVar.f58280g != null) {
                Intrinsics.checkNotNull(hz6Var);
                hz6Var.m43061v(vapVar.f58280g);
            }
            if (vapVar.f58281h != null) {
                hz6 hz6Var2 = vapVar.f58288v;
~~~

### video/like/vap.java lines 467-506
~~~java

    /* renamed from: l */
    public final void m52334l(int i) {
        Message messageObtainMessage;
        HandlerC14648x handlerC14648x;
        synchronized (this.f58276b) {
            if (this.f58277c) {
                Unit unit = Unit.z;
                HandlerC14648x handlerC14648x2 = this.f58287u;
                if (handlerC14648x2 == null || (messageObtainMessage = handlerC14648x2.obtainMessage(3, i, 0, null)) == null || (handlerC14648x = this.f58287u) == null) {
                    return;
                }
                handlerC14648x.sendMessage(messageObtainMessage);
            }
        }
    }

    /* renamed from: m */
    public final void m52335m(@Nullable C14649y c14649y) {
        jkf jkfVar = jkf.f46658z;
        jkf.m44297z("VideoEncoderCore", "Encoder: startRecording()");
        synchronized (this.f58276b) {
            if (this.f58278d) {
                jkf.m44292u("VideoEncoderCore", "Encoder thread already running");
                return;
            }
            this.f58278d = true;
            this.f58282i = false;
            new Thread(this, "TextureMovieMICEncoder").start();
            while (!this.f58277c) {
                try {
                    this.f58276b.wait();
                } catch (InterruptedException unused) {
                }
            }
            Unit unit = Unit.z;
            HandlerC14648x handlerC14648x = this.f58287u;
            if (handlerC14648x != null) {
                HandlerC14648x handlerC14648x2 = this.f58287u;
                m52322i(handlerC14648x, handlerC14648x2 != null ? handlerC14648x2.obtainMessage(0, c14649y) : null);
~~~

### video/like/xtn.java lines 111-150
~~~java
            boolean z = Looper.myLooper() == Looper.getMainLooper();
            RunnableC14881y runnableC14881y = new RunnableC14881y(this.f60877y, runnable, z);
            if (z) {
                runnableC14881y.run();
                return runnableC14881y;
            }
            Message messageObtain = Message.obtain(this.f60877y, runnableC14881y);
            messageObtain.obj = this;
            if (this.f60876x) {
                Intrinsics.checkExpressionValueIsNotNull(messageObtain, "message");
                messageObtain.setAsynchronous(true);
            }
            this.f60877y.sendMessageDelayed(messageObtain, timeUnit.toMillis(j));
            if (!this.f60878z) {
                return runnableC14881y;
            }
            this.f60877y.removeCallbacks(runnableC14881y);
            EmptyDisposable emptyDisposable2 = EmptyDisposable.INSTANCE;
            Intrinsics.checkExpressionValueIsNotNull(emptyDisposable2, "Disposables.disposed()");
            return emptyDisposable2;
        }
    }

    public xtn(@NotNull Handler handler, boolean z) {
        Intrinsics.checkParameterIsNotNull(handler, "handler");
        this.f60871y = handler;
        this.f60870x = z;
    }

    @Override // video.like.krm
    @NotNull
    /* renamed from: w */
    public final cm5 mo12970w(@NotNull Runnable runnable, long j, @NotNull TimeUnit timeUnit) {
        Intrinsics.checkParameterIsNotNull(runnable, "rawRunnable");
        Intrinsics.checkParameterIsNotNull(timeUnit, "unit");
        c0i.m39014x(runnable, "run is null");
        Intrinsics.checkExpressionValueIsNotNull(runnable, "RxJavaPlugins.onSchedule(rawRunnable)");
        int i = ytn.f61862y;
        boolean z = Looper.myLooper() == Looper.getMainLooper();
        Handler handler = this.f60871y;
~~~

### video/like/p49.java lines 122-161
~~~java

        @Override // video.like.ryo
        /* renamed from: v */
        public final void mo47793v() {
            this.f51789b = null;
        }

        @Override // video.like.ryo
        /* renamed from: x */
        public final void mo47794x(@NonNull Object obj) {
            this.f51789b = (Bitmap) obj;
            Handler handler = this.f51792w;
            handler.sendMessageAtTime(handler.obtainMessage(1, this), this.f51790u);
        }
    }

    p49(ComponentCallbacks2C0099z componentCallbacks2C0099z, h49 h49Var, int i, int i2, lvp<Bitmap> lvpVar, Bitmap bitmap) {
        n02 n02VarM390w = componentCallbacks2C0099z.m390w();
        ComponentCallbacks2C0094u componentCallbacks2C0094uM379g = ComponentCallbacks2C0099z.m379g(componentCallbacks2C0099z.m388u());
        C0095v<Bitmap> c0095vM364N = ComponentCallbacks2C0099z.m379g(componentCallbacks2C0099z.m388u()).m359u().mo351z(((l5m) ((l5m) new l5m().m347v(jk5.f46645z).m333L()).m329H()).m325D(i, i2));
        this.f51785x = new ArrayList();
        this.f51784w = componentCallbacks2C0094uM379g;
        Handler handler = new Handler(Looper.getMainLooper(), new C14076x());
        this.f51783v = n02VarM390w;
        this.f51786y = handler;
        this.f51772b = c0095vM364N;
        this.f51787z = h49Var;
        m47783f(lvpVar, bitmap);
    }

    /* renamed from: d */
    private void m47778d() {
        if (!this.f51782u || this.f51771a) {
            return;
        }
        C14078z c14078z = this.f51778h;
        if (c14078z != null) {
            this.f51778h = null;
            m47782e(c14078z);
            return;
~~~

### video/like/C12844bi.java lines 320-359
~~~java

    /* renamed from: v0 */
    public final List<SenseArMaterialWrapper> m38684v0() {
        return ((ji1) this).u;
    }

    /* renamed from: w0 */
    public final void m38685w0(@NonNull String str, @NonNull String str2, boolean z2) {
        Handler handler = this.f37870G;
        if (handler == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(3, z2 ? 1 : 0, 0, str));
        if (z2) {
            return;
        }
        int i = gn0.u;
        if (sph.a()) {
            m38682n0(gn0.w().getString(2131886693, str2));
        } else {
            m38682n0(gn0.w().getString(2131891113));
        }
    }

    /* renamed from: x0 */
    public final void m38686x0(@NonNull String str, byte b) {
        Handler handler = this.f37870G;
        if (handler == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f37867D > 30) {
            handler.sendMessage(handler.obtainMessage(2, b, 0, str));
            this.f37867D = jCurrentTimeMillis;
        }
    }

    /* renamed from: y0 */
    public final void m38687y0(@Nullable String str) {
        Handler handler;
~~~

### video/like/C12844bi.java lines 340-374
~~~java
            m38682n0(gn0.w().getString(2131891113));
        }
    }

    /* renamed from: x0 */
    public final void m38686x0(@NonNull String str, byte b) {
        Handler handler = this.f37870G;
        if (handler == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f37867D > 30) {
            handler.sendMessage(handler.obtainMessage(2, b, 0, str));
            this.f37867D = jCurrentTimeMillis;
        }
    }

    /* renamed from: y0 */
    public final void m38687y0(@Nullable String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.f37870G) == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(1, str));
    }

    /* renamed from: z0 */
    public final void m38688z0(LiveActiveStickerDialog liveActiveStickerDialog) {
        this.f37871s = liveActiveStickerDialog;
        if (cx2.z(((ji1) this).u)) {
            return;
        }
        notifyDataSetChanged();
    }
}
~~~

### video/like/C12844bi.java lines 351-374
~~~java
        if (jCurrentTimeMillis - this.f37867D > 30) {
            handler.sendMessage(handler.obtainMessage(2, b, 0, str));
            this.f37867D = jCurrentTimeMillis;
        }
    }

    /* renamed from: y0 */
    public final void m38687y0(@Nullable String str) {
        Handler handler;
        if (TextUtils.isEmpty(str) || (handler = this.f37870G) == null) {
            return;
        }
        handler.sendMessage(handler.obtainMessage(1, str));
    }

    /* renamed from: z0 */
    public final void m38688z0(LiveActiveStickerDialog liveActiveStickerDialog) {
        this.f37871s = liveActiveStickerDialog;
        if (cx2.z(((ji1) this).u)) {
            return;
        }
        notifyDataSetChanged();
    }
}
~~~

### video/like/i9g.java lines 205-244
~~~java
                return true;
            } catch (ExoPlaybackException e) {
                i9gVar.m3403C0(e);
                return true;
            }
        }

        @Override // com.google.android.exoplayer2.mediacodec.InterfaceC1053f.x
        /* renamed from: z */
        public final void mo3476z(long j) {
            if (xmq.f60677z < 30) {
                Handler handler = this.f45218z;
                handler.sendMessageAtFrontOfQueue(Message.obtain(handler, 0, (int) (j >> 32), (int) j));
                return;
            }
            i9g i9gVar = i9g.this;
            if (this != i9gVar.f45215o1) {
                return;
            }
            if (j == Long.MAX_VALUE) {
                i9g.m43289J0(i9gVar);
                return;
            }
            try {
                i9gVar.m43299S0(j);
            } catch (ExoPlaybackException e) {
                i9gVar.m3403C0(e);
            }
        }
    }

    /* renamed from: video.like.i9g$y */
    protected static final class C13474y {

        /* renamed from: x */
        public final int f45219x;

        /* renamed from: y */
        public final int f45220y;

~~~

### video/like/eto.java lines 31-70
~~~java
            this();
        }

        /* renamed from: x */
        public final void m40786x(Message message) {
            this.f41531z = message;
        }

        /* renamed from: y */
        public final boolean m40787y(Handler handler) {
            Message message = this.f41531z;
            message.getClass();
            boolean zSendMessageAtFrontOfQueue = handler.sendMessageAtFrontOfQueue(message);
            this.f41531z = null;
            eto.m40784e(this);
            return zSendMessageAtFrontOfQueue;
        }

        @Override // video.like.cr9.InterfaceC12946z
        /* renamed from: z */
        public final void mo39506z() {
            Message message = this.f41531z;
            message.getClass();
            message.sendToTarget();
            this.f41531z = null;
            eto.m40784e(this);
        }
    }

    public eto(Handler handler) {
        this.f41530z = handler;
    }

    /* renamed from: e */
    static void m40784e(C13143z c13143z) {
        ArrayList arrayList = f41529y;
        synchronized (arrayList) {
            if (arrayList.size() < 50) {
                arrayList.add(c13143z);
            }
~~~

### video/like/rk8.java lines 61-98
~~~java
        this.f54431z = new HandlerC14313y(interfaceC12955z, this, Looper.getMainLooper());
    }

    /* renamed from: w */
    public final void m49608w(int i) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        long j = jUptimeMillis - this.f54430y;
        HandlerC14313y handlerC14313y = this.f54431z;
        if (j > 100) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = i;
            handlerC14313y.sendMessageDelayed(messageObtain, 0L);
        } else {
            handlerC14313y.removeMessages(100);
            int i2 = this.f54429x;
            if (i > i2) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 100;
                messageObtain2.arg1 = (i2 + i) / 2;
                handlerC14313y.sendMessageDelayed(messageObtain2, 0L);
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 100;
                messageObtain3.arg1 = i;
                handlerC14313y.sendMessageDelayed(messageObtain3, 16L);
            }
        }
        this.f54430y = jUptimeMillis;
        this.f54429x = i;
    }

    /* renamed from: x */
    public final void m49609x() {
        HandlerC14313y handlerC14313y = this.f54431z;
        handlerC14313y.removeMessages(100);
        handlerC14313y.m39567z();
    }
}
~~~

### video/like/rk8.java lines 69-98
~~~java
        if (j > 100) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100;
            messageObtain.arg1 = i;
            handlerC14313y.sendMessageDelayed(messageObtain, 0L);
        } else {
            handlerC14313y.removeMessages(100);
            int i2 = this.f54429x;
            if (i > i2) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 100;
                messageObtain2.arg1 = (i2 + i) / 2;
                handlerC14313y.sendMessageDelayed(messageObtain2, 0L);
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 100;
                messageObtain3.arg1 = i;
                handlerC14313y.sendMessageDelayed(messageObtain3, 16L);
            }
        }
        this.f54430y = jUptimeMillis;
        this.f54429x = i;
    }

    /* renamed from: x */
    public final void m49609x() {
        HandlerC14313y handlerC14313y = this.f54431z;
        handlerC14313y.removeMessages(100);
        handlerC14313y.m39567z();
    }
}
~~~

### video/like/rk8.java lines 73-98
~~~java
            handlerC14313y.sendMessageDelayed(messageObtain, 0L);
        } else {
            handlerC14313y.removeMessages(100);
            int i2 = this.f54429x;
            if (i > i2) {
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 100;
                messageObtain2.arg1 = (i2 + i) / 2;
                handlerC14313y.sendMessageDelayed(messageObtain2, 0L);
                Message messageObtain3 = Message.obtain();
                messageObtain3.what = 100;
                messageObtain3.arg1 = i;
                handlerC14313y.sendMessageDelayed(messageObtain3, 16L);
            }
        }
        this.f54430y = jUptimeMillis;
        this.f54429x = i;
    }

    /* renamed from: x */
    public final void m49609x() {
        HandlerC14313y handlerC14313y = this.f54431z;
        handlerC14313y.removeMessages(100);
        handlerC14313y.m39567z();
    }
}
~~~

### video/like/wne.java lines 309-348
~~~java

    /* renamed from: h */
    public final void m53232h(View.OnClickListener onClickListener) {
        this.f59684h = onClickListener;
    }

    /* renamed from: i */
    public final void m53233i() {
        Handler handler = this.f59685i;
        handler.removeMessages(1);
        int iV = this.f59679b.v();
        if (iV > 0) {
            handler.sendMessageDelayed(handler.obtainMessage(1), iV);
        }
        View view = this.f59689x;
        view.addOnAttachStateChangeListener(this);
        view.getViewTreeObserver().addOnPreDrawListener(this);
        odp.w(new RunnableC14776y());
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (!this.f59682f) {
            return true;
        }
        int visibility = this.f59689x.getVisibility();
        if (this.f59679b.k() && this.f59683g == 0 && visibility != 0) {
            m53229e();
        }
        this.f59683g = visibility;
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        View view2 = this.f59689x;
~~~

### video/like/ks6.java lines 97-136
~~~java
        if (strArr.length == 0) {
            return;
        }
        RenderManager renderManager = this.f47796z;
        Intrinsics.checkNotNull(renderManager);
        renderManager.removeComposerNodes(strArr);
    }

    /* renamed from: e */
    public final void m45038e(@Nullable String str) {
        RenderManager renderManager = this.f47796z;
        Intrinsics.checkNotNull(renderManager);
        renderManager.sendMessage(41, 41L, 1L, str);
    }

    /* renamed from: f */
    public final void m45039f() {
        RenderManager renderManager = this.f47796z;
        Intrinsics.checkNotNull(renderManager);
        renderManager.set3Buffer(false);
    }

    /* renamed from: g */
    public final void m45040g(boolean z) {
        RenderManager renderManager = this.f47796z;
        if (renderManager == null) {
            return;
        }
        Intrinsics.checkNotNull(renderManager);
        renderManager.setCameraPostion(z);
    }

    /* renamed from: h */
    public final void m45041h(@NotNull String[] strArr, @NotNull String[] strArr2) {
        Intrinsics.checkNotNullParameter(strArr, "nodes");
        Intrinsics.checkNotNullParameter(strArr2, "tags");
        RenderManager renderManager = this.f47796z;
        Intrinsics.checkNotNull(renderManager);
        renderManager.setComposerNodesWithTags(strArr, strArr2);
    }
~~~

### video/like/qh6.java lines 88-127
~~~java
    }

    public final void onPlayerStateChanged(boolean z, int i) {
        ph6 ph6Var = this.f53260z;
        if (i == 2) {
            ph6Var.getClass();
            ph6.m48048f(ph6Var);
            return;
        }
        if (i == 3) {
            if (!ph6Var.f52241i) {
                ph6Var.f52241i = true;
                ph6Var.f52238f.sendMessage(ph6Var.f52238f.obtainMessage(2));
            }
            if (z) {
                ph6.m48048f(ph6Var);
                return;
            } else {
                ph6.m48048f(ph6Var);
                return;
            }
        }
        if (i != 4) {
            return;
        }
        ph6Var.getClass();
        if (ph6Var.f52235b == 4) {
            ph6Var.f52235b = 6;
            ph6.InterfaceC14107w interfaceC14107wM48071q = ph6Var.m48071q();
            if (interfaceC14107wM48071q != null) {
                interfaceC14107wM48071q.onComplete();
            }
        }
        ph6.m48048f(ph6Var);
    }

    public final /* synthetic */ void onRenderedFirstFrame() {
    }

    public final /* synthetic */ void onRepeatModeChanged(int i) {
~~~

### video/like/qh6.java lines 134-156
~~~java
    }

    public final /* synthetic */ void onSurfaceSizeChanged(int i, int i2) {
    }

    public final /* synthetic */ void onVolumeChanged(float f) {
    }

    /* renamed from: q */
    public final void m48766q(@NotNull ExoPlaybackException exoPlaybackException) {
        Intrinsics.checkNotNullParameter(exoPlaybackException, "error");
        ph6 ph6Var = this.f53260z;
        ph6Var.f52238f.sendMessage(ph6Var.f52238f.obtainMessage(8, "errorCode: " + exoPlaybackException.getErrorCodeName() + ", msg: " + exoPlaybackException.getMessage() + "}"));
    }

    /* renamed from: r */
    public final /* synthetic */ void m48767r(Metadata metadata) {
    }

    /* renamed from: t */
    public final /* synthetic */ void m48768t(qek.z zVar) {
    }
}
~~~

### video/like/ph6.java lines 117-156
~~~java
    private final class C14108x extends BroadcastReceiver {
        public C14108x() {
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(@NotNull Context context, @NotNull Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            String action = intent.getAction();
            if (action != null && action.hashCode() == -1676458352 && action.equals("android.intent.action.HEADSET_PLUG")) {
                int intExtra = intent.getIntExtra("state", 0);
                ph6 ph6Var = ph6.this;
                ph6Var.f52238f.sendMessage(ph6Var.f52238f.obtainMessage(7, intExtra, 0));
            }
        }
    }

    /* renamed from: video.like.ph6$y */
    public static final class C14109y {
        public C14109y(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* renamed from: video.like.ph6$z */
    public static final class HandlerC14110z extends Handler {
        HandlerC14110z(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public final void handleMessage(@NotNull Message message) {
            Intrinsics.checkNotNullParameter(message, LikeErrorReporter.MSG);
            int i = message.what;
            ph6 ph6Var = ph6.this;
            switch (i) {
                case 0:
                    Object obj = message.obj;
                    if (obj instanceof C14106v) {
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.volcengine.effectone.music.player.EOMusicManager.PlayBody");
                        C14106v c14106v = (C14106v) obj;
~~~

### video/like/ph6.java lines 541-580
~~~java
            Intrinsics.throwUninitializedPropertyAccessException("mAudioManager");
            audioManager = null;
        }
        audioManager.abandonAudioFocus(ph6Var);
        ph6Var.f52243v.quit();
        ph6Var.f52242u = null;
    }

    /* renamed from: A */
    public final void m48064A(@NotNull ITagMusicInfo iTagMusicInfo, boolean z) {
        Intrinsics.checkNotNullParameter(iTagMusicInfo, Performance.TOOL_PERFORMANCE_RESOURCE_TYPE_MUSIC);
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(0, new C14106v(iTagMusicInfo, z)));
    }

    /* renamed from: C */
    public final void m48065C() {
        this.f52238f.sendEmptyMessage(6);
    }

    /* renamed from: D */
    public final void m48066D(int i) {
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(5, i, i));
    }

    /* renamed from: E */
    public final void m48067E(@Nullable InterfaceC14107w interfaceC14107w) {
        this.f52242u = interfaceC14107w;
    }

    /* renamed from: F */
    public final void m48068F(@Nullable nek nekVar) {
        Handler handler = this.f52238f;
        handler.sendMessageAtFrontOfQueue(handler.obtainMessage(11, nekVar));
    }

    /* renamed from: G */
    public final void m48069G() {
        this.f52238f.sendEmptyMessage(12);
~~~

### video/like/ph6.java lines 552-591
~~~java
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(0, new C14106v(iTagMusicInfo, z)));
    }

    /* renamed from: C */
    public final void m48065C() {
        this.f52238f.sendEmptyMessage(6);
    }

    /* renamed from: D */
    public final void m48066D(int i) {
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(5, i, i));
    }

    /* renamed from: E */
    public final void m48067E(@Nullable InterfaceC14107w interfaceC14107w) {
        this.f52242u = interfaceC14107w;
    }

    /* renamed from: F */
    public final void m48068F(@Nullable nek nekVar) {
        Handler handler = this.f52238f;
        handler.sendMessageAtFrontOfQueue(handler.obtainMessage(11, nekVar));
    }

    /* renamed from: G */
    public final void m48069G() {
        this.f52238f.sendEmptyMessage(12);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }

    /* renamed from: p */
    public final void m48070p() {
        this.f52238f.sendEmptyMessage(4);
    }

~~~

### video/like/ph6.java lines 563-602
~~~java
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(5, i, i));
    }

    /* renamed from: E */
    public final void m48067E(@Nullable InterfaceC14107w interfaceC14107w) {
        this.f52242u = interfaceC14107w;
    }

    /* renamed from: F */
    public final void m48068F(@Nullable nek nekVar) {
        Handler handler = this.f52238f;
        handler.sendMessageAtFrontOfQueue(handler.obtainMessage(11, nekVar));
    }

    /* renamed from: G */
    public final void m48069G() {
        this.f52238f.sendEmptyMessage(12);
    }

    @Override // android.media.AudioManager.OnAudioFocusChangeListener
    public final void onAudioFocusChange(int i) {
    }

    /* renamed from: p */
    public final void m48070p() {
        this.f52238f.sendEmptyMessage(4);
    }

    @Nullable
    /* renamed from: q */
    public final InterfaceC14107w m48071q() {
        return this.f52242u;
    }

    /* renamed from: r */
    public final void m48072r() {
        this.f52238f.sendEmptyMessage(3);
    }

~~~

### video/like/ph6.java lines 597-619
~~~java

    /* renamed from: r */
    public final void m48072r() {
        this.f52238f.sendEmptyMessage(3);
    }

    /* renamed from: s */
    public final void m48073s() {
        ITagMusicInfo iTagMusicInfo = this.f52236c;
        if (iTagMusicInfo != null) {
            Handler handler = this.f52238f;
            Intrinsics.checkNotNull(iTagMusicInfo);
            handler.sendMessage(handler.obtainMessage(0, new C14106v(iTagMusicInfo, true)));
        }
    }

    /* renamed from: t */
    public final void m48074t(@NotNull ITagMusicInfo iTagMusicInfo) {
        Intrinsics.checkNotNullParameter(iTagMusicInfo, Performance.TOOL_PERFORMANCE_RESOURCE_TYPE_MUSIC);
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(0, new C14106v(iTagMusicInfo, true)));
    }
}
~~~

### video/like/ph6.java lines 605-619
~~~java
        ITagMusicInfo iTagMusicInfo = this.f52236c;
        if (iTagMusicInfo != null) {
            Handler handler = this.f52238f;
            Intrinsics.checkNotNull(iTagMusicInfo);
            handler.sendMessage(handler.obtainMessage(0, new C14106v(iTagMusicInfo, true)));
        }
    }

    /* renamed from: t */
    public final void m48074t(@NotNull ITagMusicInfo iTagMusicInfo) {
        Intrinsics.checkNotNullParameter(iTagMusicInfo, Performance.TOOL_PERFORMANCE_RESOURCE_TYPE_MUSIC);
        Handler handler = this.f52238f;
        handler.sendMessage(handler.obtainMessage(0, new C14106v(iTagMusicInfo, true)));
    }
}
~~~

### com/google/android/exoplayer2/drm/DefaultDrmSession.java lines 200-239
~~~java
            if (i > DefaultDrmSession.this.f2980d.mo4257z(3)) {
                return false;
            }
            long jMo4256y = DefaultDrmSession.this.f2980d.mo4256y(new InterfaceC1235v.z(new tdf(c0981w.f3006z, mediaDrmCallbackException.dataSpec, mediaDrmCallbackException.uriAfterRedirects, mediaDrmCallbackException.responseHeaders, SystemClock.elapsedRealtime(), SystemClock.elapsedRealtime() - c0981w.f3004x, mediaDrmCallbackException.bytesLoaded), new eag(3), mediaDrmCallbackException.getCause() instanceof IOException ? (IOException) mediaDrmCallbackException.getCause() : new UnexpectedDrmSessionException(mediaDrmCallbackException.getCause()), c0981w.f3002v));
            if (jMo4256y == -9223372036854775807L) {
                return false;
            }
            synchronized (this) {
                try {
                    if (this.f3008z) {
                        return false;
                    }
                    sendMessageDelayed(Message.obtain(message), jMo4256y);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            MediaDrmCallbackException mediaDrmCallbackExceptionM3090x;
            C0981w c0981w = (C0981w) message.obj;
            try {
                int i = message.what;
                if (i == 0) {
                    mediaDrmCallbackExceptionM3090x = ((C1003j) DefaultDrmSession.this.f2982f).m3090x((InterfaceC1000g.v) c0981w.f3003w);
                } else {
                    if (i != 1) {
                        throw new RuntimeException();
                    }
                    DefaultDrmSession defaultDrmSession = DefaultDrmSession.this;
                    mediaDrmCallbackExceptionM3090x = ((C1003j) defaultDrmSession.f2982f).m3091z(defaultDrmSession.f2983g, (InterfaceC1000g.y) c0981w.f3003w);
                }
            } catch (MediaDrmCallbackException e) {
                boolean zM3023z = m3023z(message, e);
                mediaDrmCallbackExceptionM3090x = e;
                if (zM3023z) {
~~~

### com/google/android/gms/common/internal/zze.java lines 36-50
~~~java
        }
        this.zza.zzl(0, null, this.zzb);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName) {
        synchronized (this.zza.zzq) {
            this.zza.zzr = null;
        }
        BaseGmsClient baseGmsClient = this.zza;
        int i = this.zzb;
        Handler handler = baseGmsClient.zzb;
        handler.sendMessage(handler.obtainMessage(6, i, 1));
    }
}
~~~

### com/google/android/gms/common/internal/zzp.java lines 88-127
~~~java

    public final void zze(String str, @Nullable Executor executor) {
        this.zzc = 3;
        StrictMode.VmPolicy vmPolicy = StrictMode.getVmPolicy();
        if (PlatformVersion.isAtLeastS()) {
            StrictMode.setVmPolicy(new StrictMode.VmPolicy.Builder(vmPolicy).permitUnsafeIntentLaunch().build());
        }
        try {
            zzs zzsVar = this.zza;
            boolean zZza = zzsVar.zzf.zza(zzsVar.zzc, str, this.zzf.zzb(zzsVar.zzc), this, 4225, executor);
            this.zzd = zZza;
            if (zZza) {
                this.zza.zzd.sendMessageDelayed(this.zza.zzd.obtainMessage(1, this.zzf), this.zza.zzh);
            } else {
                this.zzc = 2;
                try {
                    zzs zzsVar2 = this.zza;
                    zzsVar2.zzf.unbindService(zzsVar2.zzc, this);
                } catch (IllegalArgumentException unused) {
                }
            }
            StrictMode.setVmPolicy(vmPolicy);
        } catch (Throwable th) {
            StrictMode.setVmPolicy(vmPolicy);
            throw th;
        }
    }

    public final void zzf(ServiceConnection serviceConnection, String str) {
        this.zzb.remove(serviceConnection);
    }

    public final void zzg(String str) {
        this.zza.zzd.removeMessages(1, this.zzf);
        zzs zzsVar = this.zza;
        zzsVar.zzf.unbindService(zzsVar.zzc, this);
        this.zzd = false;
        this.zzc = 2;
    }

~~~

### com/google/android/gms/common/internal/BaseGmsClient.java lines 246-285
~~~java
        int i2;
        int i3;
        synchronized (baseGmsClient.zzp) {
            i2 = baseGmsClient.zzv;
        }
        if (i2 == 3) {
            baseGmsClient.zzC = true;
            i3 = 5;
        } else {
            i3 = 4;
        }
        Handler handler = baseGmsClient.zzb;
        handler.sendMessage(handler.obtainMessage(i3, baseGmsClient.zzd.get(), 16));
    }

    static /* bridge */ /* synthetic */ boolean zzn(BaseGmsClient baseGmsClient, int i, int i2, IInterface iInterface) {
        synchronized (baseGmsClient.zzp) {
            try {
                if (baseGmsClient.zzv != i) {
                    return false;
                }
                baseGmsClient.zzp(i2, iInterface);
                return true;
            } finally {
            }
        }
    }

    static /* bridge */ /* synthetic */ boolean zzo(BaseGmsClient baseGmsClient) throws ClassNotFoundException {
        if (baseGmsClient.zzC || TextUtils.isEmpty(baseGmsClient.getServiceDescriptor()) || TextUtils.isEmpty(baseGmsClient.getLocalStartServiceAction())) {
            return false;
        }
        try {
            Class.forName(baseGmsClient.getServiceDescriptor());
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

~~~

### com/google/android/gms/common/internal/BaseGmsClient.java lines 716-755
~~~java
        this.zzj = System.currentTimeMillis();
    }

    @KeepForSdk
    @CallSuper
    protected void onConnectionSuspended(int i) {
        this.zzf = i;
        this.zzg = System.currentTimeMillis();
    }

    @KeepForSdk
    protected void onPostInitHandler(int i, @Nullable IBinder iBinder, @Nullable Bundle bundle, int i2) {
        this.zzb.sendMessage(this.zzb.obtainMessage(1, i2, -1, new zzf(this, i, iBinder, bundle)));
    }

    @KeepForSdk
    public void onUserSignOut(@NonNull SignOutCallbacks signOutCallbacks) {
        signOutCallbacks.onSignOutComplete();
    }

    @KeepForSdk
    public boolean providesSignIn() {
        return false;
    }

    @KeepForSdk
    public boolean requiresAccount() {
        return false;
    }

    @KeepForSdk
    public boolean requiresGooglePlayServices() {
        return true;
    }

    @KeepForSdk
    public boolean requiresSignIn() {
        return false;
    }

~~~

### com/google/android/gms/common/internal/BaseGmsClient.java lines 751-788
~~~java
    @KeepForSdk
    public boolean requiresSignIn() {
        return false;
    }

    @KeepForSdk
    public void setAttributionTag(@NonNull String str) {
        this.zzA = str;
    }

    @KeepForSdk
    public void triggerConnectionSuspended(int i) {
        this.zzb.sendMessage(this.zzb.obtainMessage(6, this.zzd.get(), i));
    }

    @KeepForSdk
    @VisibleForTesting
    protected void triggerNotAvailable(@NonNull ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i, @Nullable PendingIntent pendingIntent) {
        Preconditions.checkNotNull(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.zzc = connectionProgressReportCallbacks;
        this.zzb.sendMessage(this.zzb.obtainMessage(3, this.zzd.get(), i, pendingIntent));
    }

    @KeepForSdk
    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    protected final String zze() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    protected final void zzl(int i, @Nullable Bundle bundle, int i2) {
        this.zzb.sendMessage(this.zzb.obtainMessage(7, i2, -1, new zzg(this, i, null)));
    }
}
~~~

### com/google/android/gms/common/internal/BaseGmsClient.java lines 759-788
~~~java
    }

    @KeepForSdk
    public void triggerConnectionSuspended(int i) {
        this.zzb.sendMessage(this.zzb.obtainMessage(6, this.zzd.get(), i));
    }

    @KeepForSdk
    @VisibleForTesting
    protected void triggerNotAvailable(@NonNull ConnectionProgressReportCallbacks connectionProgressReportCallbacks, int i, @Nullable PendingIntent pendingIntent) {
        Preconditions.checkNotNull(connectionProgressReportCallbacks, "Connection progress callbacks cannot be null.");
        this.zzc = connectionProgressReportCallbacks;
        this.zzb.sendMessage(this.zzb.obtainMessage(3, this.zzd.get(), i, pendingIntent));
    }

    @KeepForSdk
    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    protected final String zze() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    protected final void zzl(int i, @Nullable Bundle bundle, int i2) {
        this.zzb.sendMessage(this.zzb.obtainMessage(7, i2, -1, new zzg(this, i, null)));
    }
}
~~~

### com/google/android/gms/common/internal/BaseGmsClient.java lines 774-788
~~~java
    @KeepForSdk
    public boolean usesClientTelemetry() {
        return false;
    }

    @NonNull
    protected final String zze() {
        String str = this.zzz;
        return str == null ? this.zzl.getClass().getName() : str;
    }

    protected final void zzl(int i, @Nullable Bundle bundle, int i2) {
        this.zzb.sendMessage(this.zzb.obtainMessage(7, i2, -1, new zzg(this, i, null)));
    }
}
~~~

### com/google/android/gms/common/internal/zak.java lines 142-181
~~~java
            try {
                if (this.zac.contains(connectionCallbacks)) {
                    String.valueOf(connectionCallbacks);
                } else {
                    this.zac.add(connectionCallbacks);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (this.zab.isConnected()) {
            Handler handler = this.zah;
            handler.sendMessage(handler.obtainMessage(1, connectionCallbacks));
        }
    }

    public final void zag(GoogleApiClient.OnConnectionFailedListener onConnectionFailedListener) {
        Preconditions.checkNotNull(onConnectionFailedListener);
        synchronized (this.zai) {
            try {
                if (this.zad.contains(onConnectionFailedListener)) {
                    String.valueOf(onConnectionFailedListener);
                } else {
                    this.zad.add(onConnectionFailedListener);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void zah(GoogleApiClient.ConnectionCallbacks connectionCallbacks) {
        Preconditions.checkNotNull(connectionCallbacks);
        synchronized (this.zai) {
            try {
                if (!this.zac.remove(connectionCallbacks)) {
                    String.valueOf(connectionCallbacks);
                } else if (this.zag) {
                    this.zaa.add(connectionCallbacks);
                }
~~~

### com/google/android/gms/common/internal/zzs.java lines 38-77
~~~java
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzb) {
            try {
                zzp zzpVar = (zzp) this.zzb.get(zzoVar);
                if (zzpVar == null) {
                    throw new IllegalStateException("Nonexistent connection status for service config: " + zzoVar.toString());
                }
                if (!zzpVar.zzh(serviceConnection)) {
                    throw new IllegalStateException("Trying to unbind a GmsServiceConnection  that was not bound before.  config=" + zzoVar.toString());
                }
                zzpVar.zzf(serviceConnection, str);
                if (zzpVar.zzi()) {
                    this.zzd.sendMessageDelayed(this.zzd.obtainMessage(0, zzoVar), this.zzg);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.gms.common.internal.GmsClientSupervisor
    protected final boolean zzc(zzo zzoVar, ServiceConnection serviceConnection, String str, @Nullable Executor executor) {
        boolean zZzj;
        Preconditions.checkNotNull(serviceConnection, "ServiceConnection must not be null");
        synchronized (this.zzb) {
            try {
                zzp zzpVar = (zzp) this.zzb.get(zzoVar);
                if (executor == null) {
                    executor = this.zzi;
                }
                if (zzpVar == null) {
                    zzpVar = new zzp(this, zzoVar);
                    zzpVar.zzd(serviceConnection, serviceConnection, str);
                    zzpVar.zze(str, executor);
                    this.zzb.put(zzoVar, zzpVar);
                } else {
                    this.zzd.removeMessages(0, zzoVar);
                    if (zzpVar.zzh(serviceConnection)) {
                        throw new IllegalStateException("Trying to bind a GmsServiceConnection that was already connected before.  config=" + zzoVar.toString());
                    }
~~~

### com/google/android/gms/common/api/internal/zabq.java lines 166-205
~~~java
        zaG();
        zaJ();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @WorkerThread
    public final void zaI(int i) {
        zan();
        this.zaj = true;
        this.zae.zae(i, this.zac.getLastDisconnectMessage());
        ApiKey apiKey = this.zad;
        GoogleApiManager googleApiManager = this.zaa;
        googleApiManager.zar.sendMessageDelayed(Message.obtain(googleApiManager.zar, 9, apiKey), 5000L);
        ApiKey apiKey2 = this.zad;
        GoogleApiManager googleApiManager2 = this.zaa;
        googleApiManager2.zar.sendMessageDelayed(Message.obtain(googleApiManager2.zar, 11, apiKey2), 120000L);
        this.zaa.zak.zac();
        Iterator it = this.zag.values().iterator();
        while (it.hasNext()) {
            ((zaci) it.next()).zac.run();
        }
    }

    private final void zaJ() {
        this.zaa.zar.removeMessages(12, this.zad);
        ApiKey apiKey = this.zad;
        GoogleApiManager googleApiManager = this.zaa;
        googleApiManager.zar.sendMessageDelayed(googleApiManager.zar.obtainMessage(12, apiKey), this.zaa.zae);
    }

    @WorkerThread
    private final void zaK(zai zaiVar) {
        zaiVar.zag(this.zae, zaA());
        try {
            zaiVar.zaf(this);
        } catch (DeadObjectException unused) {
            onConnectionSuspended(1);
            this.zac.disconnect("DeadObjectException thrown while running ApiCallRunner.");
        }
    }
~~~

## requestId
Matches: 22

### video/like/C12844bi.java lines 223-262
~~~java
            } catch (IllegalStateException unused) {
            }
        }
        int iBulkInsert = 0;
        if (list != null && list.size() > 0 && contextW != null) {
            ContentValues[] contentValuesArr = new ContentValues[list.size()];
            int i = 0;
            for (SenseArMaterialWrapper senseArMaterialWrapper3 : list) {
                ContentValues contentValues = new ContentValues(19);
                if (senseArMaterialWrapper3 != null && (senseMeMaterial = senseArMaterialWrapper3.material) != null) {
                    contentValues.put("sensear_id", senseMeMaterial.id);
                    contentValues.put("sensear_material_file_id", senseArMaterialWrapper3.material.materialFileId);
                    contentValues.put("sensear_request_id", senseArMaterialWrapper3.material.requestId);
                    contentValues.put("sensear_type", Integer.valueOf(senseArMaterialWrapper3.material.type));
                    SenseMeMaterial senseMeMaterial2 = senseArMaterialWrapper3.material;
                    StringBuilder sb = new StringBuilder();
                    int[] iArr = senseMeMaterial2.triggerActionIds;
                    if (iArr != null && iArr.length > 0) {
                        int i2 = 0;
                        for (int i3 : iArr) {
                            sb.append(i3);
                            i2++;
                            if (i2 != iArr.length) {
                                sb.append(";");
                            }
                        }
                    }
                    contentValues.put("sensear_triggeraction_ids", sb.toString());
                    contentValues.put("sensear_thumbnail", senseArMaterialWrapper3.material.thumbnail);
                    contentValues.put("sensear_materials", senseArMaterialWrapper3.material.materials);
                    contentValues.put("sensear_name", senseArMaterialWrapper3.material.name);
                    contentValues.put("sensear_new", Integer.valueOf(((ki1) senseArMaterialWrapper3).isNew ? 1 : 2));
                    contentValues.put("sensear_description", senseArMaterialWrapper3.description);
                    contentValues.put("sensear_sortindex", Integer.valueOf(((ki1) senseArMaterialWrapper3).sortIndex));
                    contentValues.put("sensear_version", Integer.valueOf(((ki1) senseArMaterialWrapper3).version));
                    contentValues.put("sensear_m_id", Integer.valueOf(((ki1) senseArMaterialWrapper3).id));
                    contentValues.put("sensear_shrinkratio", Byte.valueOf(senseArMaterialWrapper3.shrinkRadio));
                    contentValues.put("sensear_need_face", Integer.valueOf(senseArMaterialWrapper3.isNeedFace() ? 1 : 2));
                    contentValues.put("sensear_api_level", Integer.valueOf(senseArMaterialWrapper3.apiLevel));
                    contentValues.put("sensear_face_detect_point_model", Integer.valueOf(senseArMaterialWrapper3.faceDetectionConfig.getFaceDetectionPointModel()));
~~~

### video/like/o00.java lines 12-27
~~~java
    public final void onRequestCancellation(@Nullable String str) {
        hrp.u("AlbumInputManager", "handlePreLoadFirstPic cancel");
    }

    @Override // video.like.ck1, video.like.d5m
    public final void onRequestFailure(@Nullable ImageRequest imageRequest, @Nullable String str, @Nullable Throwable th, boolean z) {
        hrp.x("AlbumInputManager", "handlePreLoadFirstPic failed e:" + th);
    }

    @Override // video.like.ck1, video.like.d5m
    public final void onRequestSuccess(@NotNull ImageRequest imageRequest, @NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(imageRequest, LoginFragment.EXTRA_REQUEST);
        Intrinsics.checkNotNullParameter(str, "requestId");
        hrp.u("AlbumInputManager", "handlePreLoadFirstPic success");
    }
}
~~~

### com/google/android/gms/internal/location/zzbe.java lines 40-79
~~~java
    private final int zzg;

    @SafeParcelable.Field(defaultValue = MakeCommonException.ERROR_CODE_OTHER, getter = "getNotificationResponsiveness", m4483id = 8)
    private final int zzh;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLoiteringDelay", m4483id = 9)
    private final int zzi;

    @SafeParcelable.Constructor
    public zzbe(@SafeParcelable.Param(m4484id = 1) String str, @SafeParcelable.Param(m4484id = 7) int i, @SafeParcelable.Param(m4484id = 3) short s2, @SafeParcelable.Param(m4484id = 4) double d, @SafeParcelable.Param(m4484id = 5) double d2, @SafeParcelable.Param(m4484id = 6) float f, @SafeParcelable.Param(m4484id = 2) long j, @SafeParcelable.Param(m4484id = 8) int i2, @SafeParcelable.Param(m4484id = 9) int i3) {
        if (str == null || str.length() > 100) {
            String strValueOf = String.valueOf(str);
            throw new IllegalArgumentException(strValueOf.length() != 0 ? "requestId is null or too long: ".concat(strValueOf) : new String("requestId is null or too long: "));
        }
        if (f <= 0.0f) {
            StringBuilder sb = new StringBuilder(31);
            sb.append("invalid radius: ");
            sb.append(f);
            throw new IllegalArgumentException(sb.toString());
        }
        if (d > 90.0d || d < -90.0d) {
            StringBuilder sb2 = new StringBuilder(42);
            sb2.append("invalid latitude: ");
            sb2.append(d);
            throw new IllegalArgumentException(sb2.toString());
        }
        if (d2 > 180.0d || d2 < -180.0d) {
            StringBuilder sb3 = new StringBuilder(43);
            sb3.append("invalid longitude: ");
            sb3.append(d2);
            throw new IllegalArgumentException(sb3.toString());
        }
        int i4 = i & 7;
        if (i4 == 0) {
            StringBuilder sb4 = new StringBuilder(46);
            sb4.append("No supported transition specified: ");
            sb4.append(i);
            throw new IllegalArgumentException(sb4.toString());
        }
        this.zzc = s2;
~~~

### com/google/android/gms/auth/api/signin/GoogleSignInOptions.java lines 166-205
~~~java
        }

        @NonNull
        public GoogleSignInOptions build() {
            if (this.zaa.contains(GoogleSignInOptions.zae)) {
                Set set = this.zaa;
                Scope scope = GoogleSignInOptions.zad;
                if (set.contains(scope)) {
                    this.zaa.remove(scope);
                }
            }
            if (this.zad && (this.zaf == null || !this.zaa.isEmpty())) {
                requestId();
            }
            return new GoogleSignInOptions(new ArrayList(this.zaa), this.zaf, this.zad, this.zab, this.zac, this.zae, this.zag, this.zah, this.zai);
        }

        @NonNull
        public Builder requestEmail() {
            this.zaa.add(GoogleSignInOptions.zab);
            return this;
        }

        @NonNull
        public Builder requestId() {
            this.zaa.add(GoogleSignInOptions.zac);
            return this;
        }

        @NonNull
        public Builder requestIdToken(@NonNull String str) {
            this.zad = true;
            zaa(str);
            this.zae = str;
            return this;
        }

        @NonNull
        public Builder requestProfile() {
            this.zaa.add(GoogleSignInOptions.zaa);
~~~

### com/google/android/gms/auth/api/signin/GoogleSignInOptions.java lines 178-217
~~~java
                requestId();
            }
            return new GoogleSignInOptions(new ArrayList(this.zaa), this.zaf, this.zad, this.zab, this.zac, this.zae, this.zag, this.zah, this.zai);
        }

        @NonNull
        public Builder requestEmail() {
            this.zaa.add(GoogleSignInOptions.zab);
            return this;
        }

        @NonNull
        public Builder requestId() {
            this.zaa.add(GoogleSignInOptions.zac);
            return this;
        }

        @NonNull
        public Builder requestIdToken(@NonNull String str) {
            this.zad = true;
            zaa(str);
            this.zae = str;
            return this;
        }

        @NonNull
        public Builder requestProfile() {
            this.zaa.add(GoogleSignInOptions.zaa);
            return this;
        }

        @NonNull
        public Builder requestScopes(@NonNull Scope scope, @NonNull Scope... scopeArr) {
            this.zaa.add(scope);
            this.zaa.addAll(Arrays.asList(scopeArr));
            return this;
        }

        @NonNull
        public Builder requestServerAuthCode(@NonNull String str) {
~~~

### com/google/android/gms/auth/api/signin/GoogleSignInOptions.java lines 184-223
~~~java
        public Builder requestEmail() {
            this.zaa.add(GoogleSignInOptions.zab);
            return this;
        }

        @NonNull
        public Builder requestId() {
            this.zaa.add(GoogleSignInOptions.zac);
            return this;
        }

        @NonNull
        public Builder requestIdToken(@NonNull String str) {
            this.zad = true;
            zaa(str);
            this.zae = str;
            return this;
        }

        @NonNull
        public Builder requestProfile() {
            this.zaa.add(GoogleSignInOptions.zaa);
            return this;
        }

        @NonNull
        public Builder requestScopes(@NonNull Scope scope, @NonNull Scope... scopeArr) {
            this.zaa.add(scope);
            this.zaa.addAll(Arrays.asList(scopeArr));
            return this;
        }

        @NonNull
        public Builder requestServerAuthCode(@NonNull String str) {
            requestServerAuthCode(str, false);
            return this;
        }

        @NonNull
        public Builder requestServerAuthCode(@NonNull String str, boolean z) {
~~~

### com/google/android/gms/auth/api/signin/GoogleSignInOptions.java lines 244-283
~~~java
        @KeepForSdk
        public Builder setLogSessionId(@NonNull String str) {
            this.zai = str;
            return this;
        }
    }

    static {
        Scope scope = new Scope("http://127.0.0.1/source_code=@CawcaFr/");
        zad = scope;
        zae = new Scope("http://127.0.0.1/source_code=@CawcaFr/");
        Builder builder = new Builder();
        builder.requestId();
        builder.requestProfile();
        DEFAULT_SIGN_IN = builder.build();
        Builder builder2 = new Builder();
        builder2.requestScopes(scope, new Scope[0]);
        DEFAULT_GAMES_SIGN_IN = builder2.build();
        CREATOR = new zae();
        zag = new zac();
    }

    @SafeParcelable.Constructor
    GoogleSignInOptions(@SafeParcelable.Param(m4484id = 1) int i, @SafeParcelable.Param(m4484id = 2) ArrayList arrayList, @Nullable @SafeParcelable.Param(m4484id = 3) Account account, @SafeParcelable.Param(m4484id = 4) boolean z, @SafeParcelable.Param(m4484id = 5) boolean z2, @SafeParcelable.Param(m4484id = 6) boolean z3, @Nullable @SafeParcelable.Param(m4484id = 7) String str, @Nullable @SafeParcelable.Param(m4484id = 8) String str2, @SafeParcelable.Param(m4484id = 9) ArrayList arrayList2, @Nullable @SafeParcelable.Param(m4484id = 10) String str3) {
        this(i, arrayList, account, z, z2, z3, str, str2, zam(arrayList2), str3);
    }

    private GoogleSignInOptions(int i, ArrayList arrayList, @Nullable Account account, boolean z, boolean z2, boolean z3, @Nullable String str, @Nullable String str2, Map map, @Nullable String str3) {
        this.zaf = i;
        this.zah = arrayList;
        this.zai = account;
        this.zaj = z;
        this.zak = z2;
        this.zal = z3;
        this.zam = str;
        this.zan = str2;
        this.zao = new ArrayList(map.values());
        this.zaq = map;
        this.zap = str3;
    }
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushImage$2.java lines 11-50
~~~java
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.video.venus.C12631z;
import video.like.ew3;
import video.like.gn4;

@gn4(c = "sg.bigo.video.handle.impl.VLogCaptionImpl$pushImage$2", f = "VLogCaptionImpl.kt", l = {}, m = "invokeSuspend")
@Metadata
/* loaded from: /tmp/dex1/classes27.dex */
final class VLogCaptionImpl$pushImage$2 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ VenusEffectService.Image[] $images;
    final /* synthetic */ int $requestId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VLogCaptionImpl$pushImage$2(int i, VenusEffectService.Image[] imageArr, Continuation<? super VLogCaptionImpl$pushImage$2> continuation) {
        super(2, continuation);
        this.$requestId = i;
        this.$images = imageArr;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VLogCaptionImpl$pushImage$2(this.$requestId, this.$images, continuation);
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
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushImage$2.java lines 17-56
~~~java

@gn4(c = "sg.bigo.video.handle.impl.VLogCaptionImpl$pushImage$2", f = "VLogCaptionImpl.kt", l = {}, m = "invokeSuspend")
@Metadata
/* loaded from: /tmp/dex1/classes27.dex */
final class VLogCaptionImpl$pushImage$2 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ VenusEffectService.Image[] $images;
    final /* synthetic */ int $requestId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VLogCaptionImpl$pushImage$2(int i, VenusEffectService.Image[] imageArr, Continuation<? super VLogCaptionImpl$pushImage$2> continuation) {
        super(2, continuation);
        this.$requestId = i;
        this.$images = imageArr;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VLogCaptionImpl$pushImage$2(this.$requestId, this.$images, continuation);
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
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
        int i = this.$requestId;
        VenusEffectService.Image[] imageArr = this.$images;
        c12631z.getClass();
        Intrinsics.checkNotNullParameter(imageArr, "images");
        VenusEffectService.getInstance().pushImages(i, imageArr);
        return Unit.z;
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushImage$2.java lines 23-58
~~~java
    final /* synthetic */ int $requestId;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VLogCaptionImpl$pushImage$2(int i, VenusEffectService.Image[] imageArr, Continuation<? super VLogCaptionImpl$pushImage$2> continuation) {
        super(2, continuation);
        this.$requestId = i;
        this.$images = imageArr;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VLogCaptionImpl$pushImage$2(this.$requestId, this.$images, continuation);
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
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
        int i = this.$requestId;
        VenusEffectService.Image[] imageArr = this.$images;
        c12631z.getClass();
        Intrinsics.checkNotNullParameter(imageArr, "images");
        VenusEffectService.getInstance().pushImages(i, imageArr);
        return Unit.z;
    }
}
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushImage$2.java lines 39-58
~~~java
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
        int i = this.$requestId;
        VenusEffectService.Image[] imageArr = this.$images;
        c12631z.getClass();
        Intrinsics.checkNotNullParameter(imageArr, "images");
        VenusEffectService.getInstance().pushImages(i, imageArr);
        return Unit.z;
    }
}
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushResponse$2.java lines 12-51
~~~java
import kotlin.u;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import sg.bigo.video.venus.C12631z;
import video.like.ew3;
import video.like.gn4;

@gn4(c = "sg.bigo.video.handle.impl.VLogCaptionImpl$pushResponse$2", f = "VLogCaptionImpl.kt", l = {}, m = "invokeSuspend")
@Metadata
/* loaded from: /tmp/dex1/classes27.dex */
final class VLogCaptionImpl$pushResponse$2 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $jsonData;
    final /* synthetic */ int $requestId;
    final /* synthetic */ VenusEffectStatic.REQUEST_TYPE $requestType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VLogCaptionImpl$pushResponse$2(VenusEffectStatic.REQUEST_TYPE request_type, int i, String str, Continuation<? super VLogCaptionImpl$pushResponse$2> continuation) {
        super(2, continuation);
        this.$requestType = request_type;
        this.$requestId = i;
        this.$jsonData = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VLogCaptionImpl$pushResponse$2(this.$requestType, this.$requestId, this.$jsonData, continuation);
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
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushResponse$2.java lines 20-59
~~~java
@Metadata
/* loaded from: /tmp/dex1/classes27.dex */
final class VLogCaptionImpl$pushResponse$2 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $jsonData;
    final /* synthetic */ int $requestId;
    final /* synthetic */ VenusEffectStatic.REQUEST_TYPE $requestType;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VLogCaptionImpl$pushResponse$2(VenusEffectStatic.REQUEST_TYPE request_type, int i, String str, Continuation<? super VLogCaptionImpl$pushResponse$2> continuation) {
        super(2, continuation);
        this.$requestType = request_type;
        this.$requestId = i;
        this.$jsonData = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VLogCaptionImpl$pushResponse$2(this.$requestType, this.$requestId, this.$jsonData, continuation);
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
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
        VenusEffectStatic.REQUEST_TYPE request_type = this.$requestType;
        int i = this.$requestId;
        String str = this.$jsonData;
        c12631z.getClass();
        Intrinsics.checkNotNullParameter(request_type, "requestType");
        Intrinsics.checkNotNullParameter(str, "jsonData");
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushResponse$2.java lines 26-63
~~~java
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    VLogCaptionImpl$pushResponse$2(VenusEffectStatic.REQUEST_TYPE request_type, int i, String str, Continuation<? super VLogCaptionImpl$pushResponse$2> continuation) {
        super(2, continuation);
        this.$requestType = request_type;
        this.$requestId = i;
        this.$jsonData = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new VLogCaptionImpl$pushResponse$2(this.$requestType, this.$requestId, this.$jsonData, continuation);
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
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
        VenusEffectStatic.REQUEST_TYPE request_type = this.$requestType;
        int i = this.$requestId;
        String str = this.$jsonData;
        c12631z.getClass();
        Intrinsics.checkNotNullParameter(request_type, "requestType");
        Intrinsics.checkNotNullParameter(str, "jsonData");
        VenusEffectService.getInstance().pushResponse(request_type, i, str);
        return Unit.z;
    }
}
~~~

### sg/bigo/video/handle/impl/VLogCaptionImpl$pushResponse$2.java lines 43-63
~~~java
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        u.y(obj);
        C12631z c12631z = C12631z.f36149y;
        VenusEffectStatic.REQUEST_TYPE request_type = this.$requestType;
        int i = this.$requestId;
        String str = this.$jsonData;
        c12631z.getClass();
        Intrinsics.checkNotNullParameter(request_type, "requestType");
        Intrinsics.checkNotNullParameter(str, "jsonData");
        VenusEffectService.getInstance().pushResponse(request_type, i, str);
        return Unit.z;
    }
}
~~~

### sg/bigo/like/produce/caption/preview/input/CaptionInputViewModel$callback$1$1.java lines 20-59
~~~java
import video.like.ew3;
import video.like.gn4;
import video.like.jrq;
import video.like.qdp;
import video.like.t02;
import video.like.x67;

@gn4(c = "sg.bigo.like.produce.caption.preview.input.CaptionInputViewModel$callback$1$1", f = "CaptionInputViewModel.kt", l = {TECameraResult.Info.TET_DUAL_CAMERA_SWITCH_DONE, TECameraResult.Info.TET_CAMERA_STARTING_PREVIEW, 129}, m = "invokeSuspend")
@Metadata
/* loaded from: /tmp/dex1/classes27.dex */
final class CaptionInputViewModel$callback$1$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $jsonExtra;
    final /* synthetic */ int $requestId;
    final /* synthetic */ VenusEffectStatic.REQUEST_TYPE $requestType;
    Object L$0;
    int label;
    final /* synthetic */ CaptionInputViewModel this$0;

    /* renamed from: sg.bigo.like.produce.caption.preview.input.CaptionInputViewModel$callback$1$1$z */
    public /* synthetic */ class C6546z {

        /* renamed from: z */
        public static final /* synthetic */ int[] f18343z;

        static {
            int[] iArr = new int[VenusEffectStatic.REQUEST_TYPE.values().length];
            try {
                iArr[VenusEffectStatic.REQUEST_TYPE.EMOJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VenusEffectStatic.REQUEST_TYPE.REFRESH_FRAME.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f18343z = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CaptionInputViewModel$callback$1$1(VenusEffectStatic.REQUEST_TYPE request_type, String str, CaptionInputViewModel captionInputViewModel, int i, Continuation<? super CaptionInputViewModel$callback$1$1> continuation) {
~~~

### sg/bigo/like/produce/caption/preview/input/CaptionInputViewModel$callback$1$1.java lines 52-91
~~~java
            } catch (NoSuchFieldError unused2) {
            }
            f18343z = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CaptionInputViewModel$callback$1$1(VenusEffectStatic.REQUEST_TYPE request_type, String str, CaptionInputViewModel captionInputViewModel, int i, Continuation<? super CaptionInputViewModel$callback$1$1> continuation) {
        super(2, continuation);
        this.$requestType = request_type;
        this.$jsonExtra = str;
        this.this$0 = captionInputViewModel;
        this.$requestId = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(CaptionInputViewModel captionInputViewModel) {
        captionInputViewModel.f18333d.setValue(new x67((Object) null));
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CaptionInputViewModel$callback$1$1(this.$requestType, this.$jsonExtra, this.this$0, this.$requestId, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fc A[RETURN] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws JSONException {
        JSONObject jSONObject;
        jrq jrqVarM17578Wj;
        VenusEffectStatic.REQUEST_TYPE request_type;
        int i;
~~~

### sg/bigo/like/produce/caption/preview/input/CaptionInputViewModel$callback$1$1.java lines 62-101
~~~java
        this.$jsonExtra = str;
        this.this$0 = captionInputViewModel;
        this.$requestId = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(CaptionInputViewModel captionInputViewModel) {
        captionInputViewModel.f18333d.setValue(new x67((Object) null));
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new CaptionInputViewModel$callback$1$1(this.$requestType, this.$jsonExtra, this.this$0, this.$requestId, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00fc A[RETURN] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) throws JSONException {
        JSONObject jSONObject;
        jrq jrqVarM17578Wj;
        VenusEffectStatic.REQUEST_TYPE request_type;
        int i;
        String string;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = this.label;
        try {
            if (i2 == 0) {
                kotlin.u.y(obj);
                VenusEffectStatic.REQUEST_TYPE request_type2 = this.$requestType;
                int i3 = request_type2 == null ? -1 : C6546z.f18343z[request_type2.ordinal()];
                if (i3 == 1) {
                    JSONObject jSONObject2 = new JSONObject(this.$jsonExtra);
~~~

### sg/bigo/like/produce/caption/preview/input/CaptionInputViewModel$callback$1$1.java lines 116-155
~~~java
                            jSONArray2.put(i6);
                            VenusEffectService.Image image = imageArr[i5];
                            image.handleId = i6;
                            image.format = 1;
                            image.width = bitmapM40621z.getWidth();
                            image.height = bitmapM40621z.getHeight();
                            image.buffer = t02.u(bitmapM40621z);
                        }
                    }
                    jSONObject2.remove("emoji");
                    jSONObject2.put("emoji", jSONArray2);
                    jrq jrqVarM17578Wj2 = CaptionInputViewModel.m17578Wj(this.this$0);
                    int i7 = this.$requestId;
                    this.L$0 = jSONObject2;
                    this.label = 1;
                    if (jrqVarM17578Wj2.mo37012U(i7, imageArr, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    jSONObject = jSONObject2;
                    jrqVarM17578Wj = CaptionInputViewModel.m17578Wj(this.this$0);
                    request_type = this.$requestType;
                    Intrinsics.checkNotNullExpressionValue(request_type, "$requestType");
                    i = this.$requestId;
                    string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.L$0 = null;
                    this.label = 2;
                    if (jrqVarM17578Wj.mo37016d(request_type, i, string, this) == coroutineSingletons) {
                    }
                } else {
                    if (i3 != 2) {
                        return Unit.z;
                    }
                    jrq jrqVarM17578Wj3 = CaptionInputViewModel.m17578Wj(this.this$0);
                    this.label = 3;
                    if (jrqVarM17578Wj3.mo37020g(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    final CaptionInputViewModel captionInputViewModel = this.this$0;
                    qdp.w(new Runnable() { // from class: sg.bigo.like.produce.caption.preview.input.v
~~~

### sg/bigo/like/produce/caption/preview/input/CaptionInputViewModel$callback$1$1.java lines 126-165
~~~java
                    jSONObject2.put("emoji", jSONArray2);
                    jrq jrqVarM17578Wj2 = CaptionInputViewModel.m17578Wj(this.this$0);
                    int i7 = this.$requestId;
                    this.L$0 = jSONObject2;
                    this.label = 1;
                    if (jrqVarM17578Wj2.mo37012U(i7, imageArr, this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    jSONObject = jSONObject2;
                    jrqVarM17578Wj = CaptionInputViewModel.m17578Wj(this.this$0);
                    request_type = this.$requestType;
                    Intrinsics.checkNotNullExpressionValue(request_type, "$requestType");
                    i = this.$requestId;
                    string = jSONObject.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    this.L$0 = null;
                    this.label = 2;
                    if (jrqVarM17578Wj.mo37016d(request_type, i, string, this) == coroutineSingletons) {
                    }
                } else {
                    if (i3 != 2) {
                        return Unit.z;
                    }
                    jrq jrqVarM17578Wj3 = CaptionInputViewModel.m17578Wj(this.this$0);
                    this.label = 3;
                    if (jrqVarM17578Wj3.mo37020g(this) == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    final CaptionInputViewModel captionInputViewModel = this.this$0;
                    qdp.w(new Runnable() { // from class: sg.bigo.like.produce.caption.preview.input.v
                        @Override // java.lang.Runnable
                        public final void run() {
                            CaptionInputViewModel$callback$1$1.invokeSuspend$lambda$1(captionInputViewModel);
                        }
                    });
                }
            } else if (i2 == 1) {
                jSONObject = (JSONObject) this.L$0;
                kotlin.u.y(obj);
                jrqVarM17578Wj = CaptionInputViewModel.m17578Wj(this.this$0);
~~~

### sg/bigo/like/produce/caption/preview/input/CaptionInputViewModel$callback$1$1.java lines 156-195
~~~java
                        @Override // java.lang.Runnable
                        public final void run() {
                            CaptionInputViewModel$callback$1$1.invokeSuspend$lambda$1(captionInputViewModel);
                        }
                    });
                }
            } else if (i2 == 1) {
                jSONObject = (JSONObject) this.L$0;
                kotlin.u.y(obj);
                jrqVarM17578Wj = CaptionInputViewModel.m17578Wj(this.this$0);
                request_type = this.$requestType;
                Intrinsics.checkNotNullExpressionValue(request_type, "$requestType");
                i = this.$requestId;
                string = jSONObject.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                this.L$0 = null;
                this.label = 2;
                if (jrqVarM17578Wj.mo37016d(request_type, i, string, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else if (i2 == 2) {
                kotlin.u.y(obj);
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.u.y(obj);
                final CaptionInputViewModel captionInputViewModel2 = this.this$0;
                qdp.w(new Runnable() { // from class: sg.bigo.like.produce.caption.preview.input.v
                    @Override // java.lang.Runnable
                    public final void run() {
                        CaptionInputViewModel$callback$1$1.invokeSuspend$lambda$1(captionInputViewModel2);
                    }
                });
            }
        } catch (Exception unused) {
        }
        return Unit.z;
    }
}
~~~

### sg/bigo/live/produce/record/viewmodel/AbstractC12139m.java lines 113-152
~~~java
        @Nullable
        private final String f34786x;

        /* renamed from: y */
        private final int f34787y;

        /* renamed from: z */
        @NotNull
        private final VenusEffectStatic.REQUEST_TYPE f34788z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(@NotNull VenusEffectStatic.REQUEST_TYPE request_type, int i, int i2, @Nullable String str) {
            super("RequestEvent (requestType=" + request_type + ", requestId=" + i + ", timeout=" + i2 + ", jsonExtra=" + str + ")", null);
            Intrinsics.checkNotNullParameter(request_type, "requestType");
            this.f34788z = request_type;
            this.f34787y = i;
            this.f34786x = str;
        }

        @NotNull
        /* renamed from: w */
        public final VenusEffectStatic.REQUEST_TYPE m35409w() {
            return this.f34788z;
        }

        /* renamed from: x */
        public final int m35410x() {
            return this.f34787y;
        }

        @Nullable
        /* renamed from: y */
        public final String m35411y() {
            return this.f34786x;
        }
    }

    public AbstractC12139m(String str, DefaultConstructorMarker defaultConstructorMarker) {
        super("VenusInteractionAction/" + str);
    }
~~~

## serviceId
Matches: 11

### video/like/C14268r4.java lines 7-46
~~~java
/* renamed from: video.like.r4 */
/* loaded from: /tmp/dex2/classes5.dex */
public final class C14268r4 {

    /* renamed from: y */
    private final boolean f53950y;

    /* renamed from: z */
    @NotNull
    private final String f53951z;

    public C14268r4(@NotNull String str, boolean z) {
        Intrinsics.checkNotNullParameter(str, "serviceId");
        this.f53951z = str;
        this.f53950y = z;
    }

    public final boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C14268r4)) {
            return false;
        }
        C14268r4 c14268r4 = (C14268r4) obj;
        return Intrinsics.areEqual(this.f53951z, c14268r4.f53951z) && this.f53950y == c14268r4.f53950y;
    }

    public final int hashCode() {
        return (this.f53951z.hashCode() * 31) + (this.f53950y ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        return "APConnectedBean(serviceId=" + this.f53951z + ", isConnected=" + this.f53950y + ")";
    }

    /* renamed from: y */
    public final boolean m49254y() {
        return this.f53950y;
~~~

### video/like/C14268r4.java lines 29-54
~~~java
            return false;
        }
        C14268r4 c14268r4 = (C14268r4) obj;
        return Intrinsics.areEqual(this.f53951z, c14268r4.f53951z) && this.f53950y == c14268r4.f53950y;
    }

    public final int hashCode() {
        return (this.f53951z.hashCode() * 31) + (this.f53950y ? 1231 : 1237);
    }

    @NotNull
    public final String toString() {
        return "APConnectedBean(serviceId=" + this.f53951z + ", isConnected=" + this.f53950y + ")";
    }

    /* renamed from: y */
    public final boolean m49254y() {
        return this.f53950y;
    }

    @NotNull
    /* renamed from: z */
    public final String m49255z() {
        return this.f53951z;
    }
}
~~~

### com/google/android/gms/auth/api/identity/SaveAccountLinkingTokenRequest.java lines 50-89
~~~java
    public static final class Builder {
        private PendingIntent zba;
        private String zbb;
        private String zbc;
        private List zbd = new ArrayList();
        private String zbe;
        private int zbf;

        @NonNull
        public SaveAccountLinkingTokenRequest build() {
            Preconditions.checkArgument(this.zba != null, "Consent PendingIntent cannot be null");
            Preconditions.checkArgument(SaveAccountLinkingTokenRequest.TOKEN_TYPE_AUTH_CODE.equals(this.zbb), "Invalid tokenType");
            Preconditions.checkArgument(!TextUtils.isEmpty(this.zbc), "serviceId cannot be null or empty");
            Preconditions.checkArgument(this.zbd != null, "scopes cannot be null");
            return new SaveAccountLinkingTokenRequest(this.zba, this.zbb, this.zbc, this.zbd, this.zbe, this.zbf);
        }

        @NonNull
        public Builder setConsentPendingIntent(@NonNull PendingIntent pendingIntent) {
            this.zba = pendingIntent;
            return this;
        }

        @NonNull
        public Builder setScopes(@NonNull List<String> list) {
            this.zbd = list;
            return this;
        }

        @NonNull
        public Builder setServiceId(@NonNull String str) {
            this.zbc = str;
            return this;
        }

        @NonNull
        public Builder setTokenType(@NonNull String str) {
            this.zbb = str;
            return this;
        }
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceConnection.java lines 262-296
~~~java
        if (!this.f25942u.isConnected()) {
            return false;
        }
        MediaControllerCompat mediaControllerCompat = this.f25945x;
        if (mediaControllerCompat != null && (transportControls = mediaControllerCompat.getTransportControls()) != null) {
            transportControls.sendCustomAction(str, bundle);
        }
        return true;
    }

    /* renamed from: l */
    public final void m25950l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "serviceId");
        this.f25939a = str;
        if (this.f25940b) {
            hrp.u("AudioPlaybackServiceConnection", " mediaBrowser is isConnecting ");
            return;
        }
        this.f25940b = true;
        JobSupport jobSupport = this.f25941c;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        try {
            if (!this.f25942u.isConnected()) {
                this.f25942u.connect();
            } else {
                hrp.x("AudioPlaybackServiceConnection", " mediaBrowser is connected ");
                this.f25940b = false;
            }
        } catch (Throwable th) {
            ExceptionHandlerExKt.y().invoke(th);
        }
    }
}
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1.java lines 18-57
~~~java
import video.like.ew3;
import video.like.gfh;
import video.like.gn4;
import video.like.hrp;
import video.like.tjf;

@gn4(c = "sg.bigo.live.model.live.media.AudioPlaybackServiceHelper$requestStart$1", f = "AudioPlaybackServiceHelper.kt", l = {VEEffect.InterfaceDef.cancelPreloadNodes, 141}, m = "invokeSuspend")
@Metadata
@SourceDebugExtension({"SMAP\nAudioPlaybackServiceHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AudioPlaybackServiceHelper.kt\nsg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n*L\n1#1,135:1\n120#2,10:136\n*S KotlinDebug\n*F\n+ 1 AudioPlaybackServiceHelper.kt\nsg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1\n*L\n62#1:136,10\n*E\n"})
/* loaded from: /tmp/dex2/classes5.dex */
final class AudioPlaybackServiceHelper$requestStart$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $serviceId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AudioPlaybackServiceHelper$requestStart$1(Context context, String str, Continuation<? super AudioPlaybackServiceHelper$requestStart$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$serviceId = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPlaybackServiceHelper$requestStart$1(this.$context, this.$serviceId, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:17:0x0054, B:20:0x005c, B:23:0x0063, B:25:0x0078, B:31:0x0083, B:35:0x00bd, B:30:0x0080, B:33:0x0094, B:34:0x009e), top: B:42:0x0054, inners: #0 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1.java lines 28-67
~~~java
final class AudioPlaybackServiceHelper$requestStart$1 extends SuspendLambda implements Function2<ew3, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    final /* synthetic */ String $serviceId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AudioPlaybackServiceHelper$requestStart$1(Context context, String str, Continuation<? super AudioPlaybackServiceHelper$requestStart$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$serviceId = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPlaybackServiceHelper$requestStart$1(this.$context, this.$serviceId, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:17:0x0054, B:20:0x005c, B:23:0x0063, B:25:0x0078, B:31:0x0083, B:35:0x00bd, B:30:0x0080, B:33:0x0094, B:34:0x009e), top: B:42:0x0054, inners: #0 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Context context;
        gfh gfhVar;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            u.y(obj);
            this.label = 1;
            if (n.y(300L, this) == coroutineSingletons) {
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1.java lines 33-72
~~~java
    Object L$2;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AudioPlaybackServiceHelper$requestStart$1(Context context, String str, Continuation<? super AudioPlaybackServiceHelper$requestStart$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$serviceId = str;
    }

    @NotNull
    public final Continuation<Unit> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AudioPlaybackServiceHelper$requestStart$1(this.$context, this.$serviceId, continuation);
    }

    @Nullable
    public final Object invoke(@NotNull ew3 ew3Var, @Nullable Continuation<? super Unit> continuation) {
        return create(ew3Var, continuation).invokeSuspend(Unit.z);
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x009e A[Catch: all -> 0x007c, TryCatch #1 {all -> 0x007c, blocks: (B:17:0x0054, B:20:0x005c, B:23:0x0063, B:25:0x0078, B:31:0x0083, B:35:0x00bd, B:30:0x0080, B:33:0x0094, B:34:0x009e), top: B:42:0x0054, inners: #0 }] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(@NotNull Object obj) {
        Context context;
        gfh gfhVar;
        String str;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            u.y(obj);
            this.label = 1;
            if (n.y(300L, this) == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1.java lines 81-120
~~~java
                        hrp.u("AudioPlaybackServiceHelper", "requestStart ignored inside lock: running=" + AudioPlaybackServiceHelper.f25955x + ", starting=" + AudioPlaybackServiceHelper.f25954w);
                    } else {
                        try {
                            AudioPlaybackServiceHelper.f25954w = true;
                            Intent intent = new Intent(context, (Class<?>) AudioPlaybackService.class);
                            intent.putExtra("key_service_id", str);
                            if (Build.VERSION.SDK_INT >= 26) {
                                context.startForegroundService(intent);
                            } else {
                                context.startService(intent);
                            }
                            AudioPlaybackServiceConnection.f25936d.m25951z().m25950l(str);
                            hrp.u("AudioPlaybackServiceHelper", "Service start intent sent. serviceId: ".concat(str));
                        } catch (Exception e) {
                            tjf.w("AudioPlaybackServiceHelper", "Start service failed", e);
                            AudioPlaybackServiceHelper.f25954w = false;
                        }
                    }
                    Unit unit = Unit.z;
                    gfhVar.v((Object) null);
                    return Unit.z;
                } catch (Throwable th) {
                    gfhVar.v((Object) null);
                    throw th;
                }
            }
            u.y(obj);
        }
        gfh gfhVar2 = AudioPlaybackServiceHelper.f25956y;
        context = this.$context;
        String str2 = this.$serviceId;
        this.L$0 = gfhVar2;
        this.L$1 = context;
        this.L$2 = str2;
        this.label = 2;
        if (gfhVar2.w((Object) null, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        gfhVar = gfhVar2;
        str = str2;
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper$requestStart$1.java lines 99-128
~~~java
                    Unit unit = Unit.z;
                    gfhVar.v((Object) null);
                    return Unit.z;
                } catch (Throwable th) {
                    gfhVar.v((Object) null);
                    throw th;
                }
            }
            u.y(obj);
        }
        gfh gfhVar2 = AudioPlaybackServiceHelper.f25956y;
        context = this.$context;
        String str2 = this.$serviceId;
        this.L$0 = gfhVar2;
        this.L$1 = context;
        this.L$2 = str2;
        this.label = 2;
        if (gfhVar2.w((Object) null, this) == coroutineSingletons) {
            return coroutineSingletons;
        }
        gfhVar = gfhVar2;
        str = str2;
        if (AudioPlaybackServiceHelper.f25955x) {
            hrp.u("AudioPlaybackServiceHelper", "requestStart ignored inside lock: running=" + AudioPlaybackServiceHelper.f25955x + ", starting=" + AudioPlaybackServiceHelper.f25954w);
        }
        Unit unit2 = Unit.z;
        gfhVar.v((Object) null);
        return Unit.z;
    }
}
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper.java lines 61-81
~~~java
    public static void m25952a() {
        hrp.u("AudioPlaybackServiceHelper", "requestStop");
        JobSupport jobSupport = f25957z;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        f25957z = a.x(dsm.x(), (CoroutineContext) null, (CoroutineStart) null, new AudioPlaybackServiceHelper$requestStop$1(null), 3);
    }

    /* renamed from: u */
    public static void m25953u(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "serviceId");
        q9q.z(new StringBuilder("requestStart ， serviceId ："), str, "AudioPlaybackServiceHelper");
        JobSupport jobSupport = f25957z;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        f25957z = a.x(dsm.x(), (CoroutineContext) null, (CoroutineStart) null, new AudioPlaybackServiceHelper$requestStart$1(context, str, null), 3);
    }
}
~~~

### sg/bigo/live/model/live/media/AudioPlaybackServiceHelper.java lines 62-81
~~~java
        hrp.u("AudioPlaybackServiceHelper", "requestStop");
        JobSupport jobSupport = f25957z;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        f25957z = a.x(dsm.x(), (CoroutineContext) null, (CoroutineStart) null, new AudioPlaybackServiceHelper$requestStop$1(null), 3);
    }

    /* renamed from: u */
    public static void m25953u(@NotNull Context context, @NotNull String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(str, "serviceId");
        q9q.z(new StringBuilder("requestStart ， serviceId ："), str, "AudioPlaybackServiceHelper");
        JobSupport jobSupport = f25957z;
        if (jobSupport != null) {
            jobSupport.a((CancellationException) null);
        }
        f25957z = a.x(dsm.x(), (CoroutineContext) null, (CoroutineStart) null, new AudioPlaybackServiceHelper$requestStart$1(context, str, null), 3);
    }
}
~~~

## PCS_64
Matches: 12

### video/like/fhi.java lines 76-115
~~~java
    }

    public final void setSeq(int i) {
        this.f42201y = i;
    }

    public final int size() {
        return h1l.z(this.f42200x) + 14;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredRes{resCode=" + this.f42202z + ",seqId=" + this.f42201y + ",account=" + this.f42200x + ",accountType=" + this.f42199w + ",registerFlag=" + ((int) this.f42198v) + ",setpasswordFlag=" + ((int) this.f42197u) + "}";
    }

    /* renamed from: u */
    public final int m41210u() {
        return this.f42199w;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f42202z = byteBuffer.getInt();
            this.f42201y = byteBuffer.getInt();
            this.f42200x = b1l.z(byteBuffer);
            this.f42199w = byteBuffer.getInt();
            this.f42198v = byteBuffer.get();
            this.f42197u = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f42196b;
    }

    @Nullable
~~~

### video/like/rhi.java lines 53-89
~~~java
    }

    public final void setSeq(int i) {
        this.f54286y = i;
    }

    public final int size() {
        return h1l.z(this.f54285x) + 12;
    }

    @NotNull
    public final String toString() {
        return " PCS_64UpdatePasswdRes{resCode=" + this.f54287z + ",seqId=" + this.f54286y + ",account=" + this.f54285x + ",accountType=" + this.f54284w + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f54287z = byteBuffer.getInt();
            this.f54286y = byteBuffer.getInt();
            this.f54285x = b1l.z(byteBuffer);
            this.f54284w = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f54283v;
    }

    /* renamed from: x */
    public final int m49498x() {
        return this.f54287z;
    }
}
~~~

### video/like/ehi.java lines 83-120
~~~java
    }

    public final int size() {
        int iZ = h1l.z(this.f40761y) + 8;
        IProtocolCompat32.z zVar = IProtocolCompat32.u;
        t13 t13Var = this.f40759w;
        zVar.getClass();
        return iZ + IProtocolCompat32.z.z(t13Var, true) + 4;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredReq{seqId=" + this.f40762z + ",account=" + this.f40761y + ",accountType=" + this.f40760x + ",clientInfo=" + this.f40759w + ",clientVersionCode=" + this.f40758v + "}";
    }

    /* renamed from: u */
    public final void m40614u(@Nullable String str) {
        this.f40761y = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40762z = byteBuffer.getInt();
            this.f40761y = b1l.z(byteBuffer);
            this.f40760x = byteBuffer.getInt();
            this.f40759w.unmarshall(byteBuffer);
            this.f40758v = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f40756b;
    }
}
~~~

### video/like/khi.java lines 96-134
~~~java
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

### video/like/dhi.java lines 75-114
~~~java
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
~~~

### video/like/ghi.java lines 210-249
~~~java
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
~~~

### video/like/ihi.java lines 152-191
~~~java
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
~~~

### video/like/hhi.java lines 225-264
~~~java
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
~~~

### video/like/lhi.java lines 43-77
~~~java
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

### video/like/chi.java lines 127-166
~~~java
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
~~~

### video/like/jhi.java lines 155-194
~~~java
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
~~~

### video/like/qhi.java lines 142-181
~~~java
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
~~~

## LBS_
Matches: 0

## PCS_
Matches: 358

### video/like/dpi.java lines 56-92
~~~java
        return this.f39955z;
    }

    public final void setSeq(int i) {
        this.f39955z = i;
    }

    public final int size() {
        return h1l.z(this.f39947c) + 24 + h1l.z(this.f39948d) + h1l.x(this.f39949f);
    }

    public final String toString() {
        return "PCS_FetchCutMeRecentsReq{seqId=" + this.f39955z + ", opType=" + ((int) this.f39954y) + ", lastSortScore=" + this.f39953x + ", fetchNum=" + this.f39952w + ", platform=" + ((int) this.f39951v) + ", clientVersion=" + this.f39950u + ", apiLevel=" + this.f39946b + ", countryCode='" + this.f39947c + "', langCode='" + this.f39948d + "', reserve=" + this.f39949f + '}';
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.f39955z = byteBuffer.getInt();
            this.f39954y = byteBuffer.getShort();
            this.f39953x = byteBuffer.getInt();
            this.f39952w = byteBuffer.getInt();
            this.f39951v = byteBuffer.getShort();
            this.f39950u = byteBuffer.getInt();
            this.f39946b = byteBuffer.getInt();
            this.f39947c = b1l.z(byteBuffer);
            this.f39948d = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f39949f, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 1920541;
    }
}
~~~

### video/like/dbj.java lines 155-194
~~~java
        int i2 = this.f39596y;
        byte b = this.f39595x;
        byte b2 = this.f39594w;
        byte b3 = this.f39593v;
        byte b4 = this.f39592u;
        byte b5 = this.f39585b;
        String str = this.f39586c;
        String str2 = this.f39587d;
        String str3 = this.f39588f;
        String str4 = this.f39589g;
        String str5 = this.f39590h;
        LinkedHashMap linkedHashMap = this.f39591i;
        StringBuilder sbM53283y = wq4.m53283y("PCS_LiveGuideConfRes: seqId=", i, ", resCode=", i2, ", canPrizeInterval=");
        jo4.y(b, b2, ", guideTime=", ", guideNolive=", sbM53283y);
        jo4.y(b3, b4, ", guideStayTime=", ", showInterval=", sbM53283y);
        ar4.m38060y(b5, ", topUrl=", str, ", upperLeftUrl=", sbM53283y);
        dm0.y(sbM53283y, str2, ", bottomRightUrl=", str3, ", text=");
        dm0.y(sbM53283y, str4, ", color=", str5, ", others=");
        sbM53283y.append(linkedHashMap);
        return sbM53283y.toString();
    }

    /* renamed from: u */
    public final byte m39898u() {
        return this.f39595x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39597z = byteBuffer.getInt();
            this.f39596y = byteBuffer.getInt();
            this.f39595x = byteBuffer.get();
            this.f39594w = byteBuffer.get();
            this.f39593v = byteBuffer.get();
            this.f39592u = byteBuffer.get();
            this.f39585b = byteBuffer.get();
            this.f39586c = b1l.z(byteBuffer);
            this.f39587d = b1l.z(byteBuffer);
~~~

### video/like/zli.java lines 48-83
~~~java
    public final void setSeq(int i) {
        this.f62508z = i;
    }

    public final int size() {
        return i1l.z(String.class, this.f62506x) + 12;
    }

    @NotNull
    public final String toString() {
        int i = this.f62508z;
        long j = this.f62507y;
        return qz.z(t.y(i, j, " PCS_CheckUseEmojiReq{seqId=", ",uid="), ",others=", this.f62506x, "}");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f62508z = byteBuffer.getInt();
            this.f62507y = byteBuffer.getLong();
            h1l.i(byteBuffer, this.f62506x, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 453615;
    }

    /* renamed from: x */
    public final void m55077x(long j) {
        this.f62507y = j;
    }
}
~~~

### video/like/v6j.java lines 63-102
~~~java
    }

    public final int size() {
        return h1l.x(this.f58145v) + this.f58147x.size() + 12;
    }

    @NotNull
    public final String toString() {
        int i = this.f58149z;
        int i2 = this.f58148y;
        int i3 = this.f58146w;
        LinkedHashMap linkedHashMap = this.f58145v;
        StringBuilder sbM53283y = wq4.m53283y(" PCS_GetUsingLivePropsRes{seqId=", i, ",resCode=", i2, ",props=");
        sbM53283y.append(this.f58147x);
        sbM53283y.append(",timestamp=");
        sbM53283y.append(i3);
        sbM53283y.append(",others=");
        return ppi.z(sbM53283y, linkedHashMap, "}");
    }

    /* renamed from: u */
    public final int m52217u() {
        return this.f58148y;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f58149z = byteBuffer.getInt();
            this.f58148y = byteBuffer.getInt();
            this.f58147x.unmarshall(byteBuffer);
            this.f58146w = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f58145v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/epi.java lines 37-68
~~~java
        return this.f41433z;
    }

    public final void setSeq(int i) {
        this.f41433z = i;
    }

    public final int size() {
        return h1l.y(this.f41430w) + 12 + h1l.x(this.f41429v);
    }

    public final String toString() {
        return "PCS_FetchCutMeRecentsRes{seqId=" + this.f41433z + ", resCode=" + this.f41432y + ", totalNum=" + this.f41431x + ", items=" + this.f41430w + ", reserve=" + this.f41429v + '}';
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.f41433z = byteBuffer.getInt();
            this.f41432y = byteBuffer.getInt();
            this.f41431x = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f41430w, tp7.class);
            h1l.i(byteBuffer, this.f41429v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 1920797;
    }
}
~~~

### video/like/r7j.java lines 56-95
~~~java
    }

    public final void setSeq(int i) {
        this.f54037z = i;
    }

    public final int size() {
        return 8 + h1l.x(this.f54035x) + h1l.x(this.f54034w);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetVideoStatusRes{seqId=" + this.f54037z + ",resCode=" + this.f54036y + ",status=" + this.f54035x + ",extraInfos=" + this.f54034w + "}";
    }

    /* renamed from: u */
    public final int m49285u() {
        return this.f54036y;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f54037z = byteBuffer.getInt();
            this.f54036y = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f54035x, Long.class, Integer.class);
            if (byteBuffer.hasRemaining()) {
                h1l.i(byteBuffer, this.f54034w, Long.class, e2r.class);
            }
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18913053;
    }

    @NotNull
~~~

### video/like/voj.java lines 36-67
~~~java
        return this.f58695z;
    }

    public final void setSeq(int i) {
        this.f58695z = i;
    }

    public final int size() {
        return h1l.z(this.f58693x) + 12 + h1l.z(this.f58692w) + h1l.x(this.f58691v);
    }

    public final String toString() {
        return "PCS_UpdatePostCoverTextReq{seqId=" + this.f58695z + ", postId=" + this.f58694y + ", country='" + this.f58693x + "', coverTitle='" + this.f58692w + "', extraInfo=" + this.f58691v + '}';
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(ByteBuffer byteBuffer) throws InvalidProtocolData {
        try {
            this.f58695z = byteBuffer.getInt();
            this.f58694y = byteBuffer.getLong();
            this.f58693x = b1l.z(byteBuffer);
            this.f58692w = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f58691v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 1885213;
    }
}
~~~

### video/like/e2j.java lines 60-99
~~~java
    }

    public final int size() {
        return h1l.x(this.f40366w) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f40369z;
        long j = this.f40368y;
        long j2 = this.f40367x;
        LinkedHashMap linkedHashMap = this.f40366w;
        StringBuilder sbY = t.y(i, j, " PCS_GetRoomInfoDataReq{seqId=", ",ownerUid=");
        br4.m38858v(j2, ",roomUid=", ",others=", sbY);
        return ppi.z(sbY, linkedHashMap, "}");
    }

    /* renamed from: u */
    public final void m40402u(long j) {
        this.f40368y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40369z = byteBuffer.getInt();
            this.f40368y = byteBuffer.getLong();
            this.f40367x = byteBuffer.getLong();
            h1l.i(byteBuffer, this.f40366w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 443631;
    }

    @NotNull
~~~

### video/like/u3j.java lines 73-112
~~~java
        this.f57039z = i;
    }

    public final int size() {
        return 13 + h1l.y(this.f57035v) + h1l.x(this.f57034u);
    }

    @NotNull
    public final String toString() {
        int i = this.f57039z;
        int i2 = this.f57038y;
        byte b = this.f57037x;
        return " PCS_GetSuperLikePreRankRes{seqId=" + i + ",resCode=" + i2 + ",showEntry=" + ((int) b) + ",totalStar=" + this.f57036w + ",userInfos=" + this.f57035v + ",reserve=" + this.f57034u + "}";
    }

    /* renamed from: u */
    public final byte m51384u() {
        return this.f57037x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f57039z = byteBuffer.getInt();
            this.f57038y = byteBuffer.getInt();
            this.f57037x = byteBuffer.get();
            this.f57036w = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f57035v, by0.class);
            h1l.i(byteBuffer, this.f57034u, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18895645;
    }

    /* renamed from: x */
~~~

### video/like/ihj.java lines 61-100
~~~java
    public final void setSeq(int i) {
        this.f45447z = i;
    }

    public final int size() {
        return h1l.x(this.f45444w) + h1l.z(this.f45445x) + h1l.z(this.f45446y) + 4;
    }

    @NotNull
    public final String toString() {
        int i = this.f45447z;
        String str = this.f45446y;
        return sii.z(cua.m39558w(i, "PCS_QueryCouponReq(seqId=", ", country=", str, ", lang="), this.f45445x, ", others=", this.f45444w, ")");
    }

    /* renamed from: u */
    public final void m43425u(@Nullable String str) {
        this.f45445x = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f45447z = byteBuffer.getInt();
            this.f45446y = b1l.z(byteBuffer);
            this.f45445x = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f45444w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 392943;
    }

    /* renamed from: x */
    public final void m43426x(@Nullable String str) {
        this.f45446y = str;
~~~

### video/like/t3j.java lines 65-104
~~~java
    }

    public final void setSeq(int i) {
        this.f56000z = i;
    }

    public final int size() {
        return 16 + h1l.z(this.f55997w) + h1l.x(this.f55996v);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSuperLikePreRankReq{seqId=" + this.f56000z + ",peerUid=" + this.f55999y + ",fetchCount=" + this.f55998x + ",country=" + this.f55997w + ",reserve=" + this.f55996v + "}";
    }

    /* renamed from: u */
    public final void m50771u(int i) {
        this.f55998x = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f56000z = byteBuffer.getInt();
            this.f55999y = byteBuffer.getLong();
            this.f55998x = byteBuffer.getInt();
            this.f55997w = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f55996v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18895389;
    }

    /* renamed from: x */
    public final void m50772x(@Nullable String str) {
~~~

### video/like/e4j.java lines 66-105
~~~java

    public final int size() {
        return h1l.x(this.f40420v) + h1l.z(this.f40421w) + 12;
    }

    @NotNull
    public final String toString() {
        int i = this.f40424z;
        int i2 = this.f40423y;
        int i3 = this.f40422x;
        String str = this.f40421w;
        LinkedHashMap linkedHashMap = this.f40420v;
        StringBuilder sbM53283y = wq4.m53283y(" PCS_GetSvipStateRes{seqId=", i, ",resCode=", i2, ",svipState=");
        ar4.m38060y(i3, ",svipUrl=", str, ",others=", sbM53283y);
        return ppi.z(sbM53283y, linkedHashMap, "}");
    }

    /* renamed from: u */
    public final int m40427u() {
        return this.f40422x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40424z = byteBuffer.getInt();
            this.f40423y = byteBuffer.getInt();
            this.f40422x = byteBuffer.getInt();
            this.f40421w = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f40420v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 412911;
    }

~~~

### video/like/asi.java lines 43-82
~~~java
    }

    public final void setSeq(int i) {
        this.f37072z = i;
    }

    public final int size() {
        return 12;
    }

    @NotNull
    public final String toString() {
        return " PCS_GenzFriendCountRes{seqId=" + this.f37072z + ",res=" + this.f37071y + ",count=" + this.f37070x + "}";
    }

    /* renamed from: u */
    public final int m38090u() {
        return this.f37071y;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f37072z = byteBuffer.getInt();
            this.f37071y = byteBuffer.getInt();
            this.f37070x = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18907933;
    }

    /* renamed from: x */
    public final int m38091x() {
        return this.f37070x;
    }
~~~

### video/like/t5j.java lines 59-98
~~~java

    public final int size() {
        return h1l.x(this.f56101v) + h1l.x(this.f56102w) + 16;
    }

    @NotNull
    public final String toString() {
        int i = this.f56105z;
        int i2 = this.f56104y;
        long j = this.f56103x;
        LinkedHashMap linkedHashMap = this.f56102w;
        LinkedHashMap linkedHashMap2 = this.f56101v;
        StringBuilder sbM53283y = wq4.m53283y(" PCS_GetUserInFamilyRes{seqId=", i, ",resCode=", i2, ",roomId=");
        sbM53283y.append(j);
        sbM53283y.append(",uidsInFamily=");
        sbM53283y.append(linkedHashMap);
        return qz.z(sbM53283y, ",others=", linkedHashMap2, "}");
    }

    @NotNull
    /* renamed from: u */
    public final LinkedHashMap m50846u() {
        return this.f56102w;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f56105z = byteBuffer.getInt();
            this.f56104y = byteBuffer.getInt();
            this.f56103x = byteBuffer.getLong();
            h1l.i(byteBuffer, this.f56102w, Long.class, Byte.class);
            h1l.i(byteBuffer, this.f56101v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/cwi.java lines 41-76
~~~java
    }

    public final void setSeq(int i) {
        this.f39187z = i;
    }

    public final int size() {
        return 4 + h1l.y(this.f39186y);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetFriendsAuthStatusReq{seqId=" + this.f39187z + ",appName=" + this.f39186y + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39187z = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f39186y, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18915357;
    }

    /* renamed from: x */
    public final void m39605x(@NotNull ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.f39186y = arrayList;
    }
}
~~~

### video/like/zoj.java lines 89-128
~~~java
        return h1l.x(this.f62646b) + h1l.z(this.f62647u) + h1l.z(this.f62648v) + h1l.z(this.f62649w) + h1l.z(this.f62650x) + 12;
    }

    @NotNull
    public final String toString() {
        int i = this.f62652z;
        long j = this.f62651y;
        String str = this.f62650x;
        String str2 = this.f62649w;
        String str3 = this.f62648v;
        String str4 = this.f62647u;
        LinkedHashMap linkedHashMap = this.f62646b;
        StringBuilder sbY = t.y(i, j, " PCS_UpateRoomLivingReq{seqId=", ",owner=");
        dm0.y(sbY, ",roomName=", str, ",desc=", str2);
        dm0.y(sbY, ",roomIcon=", str3, ",liveLabel=", str4);
        return qz.z(sbY, ",others=", linkedHashMap, "}");
    }

    /* renamed from: u */
    public final void m55116u(@Nullable String str) {
        this.f62647u = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f62652z = byteBuffer.getInt();
            this.f62651y = byteBuffer.getLong();
            this.f62650x = b1l.z(byteBuffer);
            this.f62649w = b1l.z(byteBuffer);
            this.f62648v = b1l.z(byteBuffer);
            this.f62647u = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f62646b, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
~~~

### video/like/zmj.java lines 51-90
~~~java
    }

    public final void setSeq(int i) {
        this.f62606z = i;
    }

    public final int size() {
        return 8 + h1l.z(this.f62604x) + h1l.x(this.f62603w);
    }

    @NotNull
    public final String toString() {
        return " PCS_SuperFollowByDiamondRes{seqId=" + this.f62606z + ",resCode=" + this.f62605y + ",subscriptionId=" + this.f62604x + ",otherValues=" + this.f62603w + "}";
    }

    @Nullable
    /* renamed from: u */
    public final String m55092u() {
        return this.f62604x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f62606z = byteBuffer.getInt();
            this.f62605y = byteBuffer.getInt();
            this.f62604x = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f62603w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18928925;
    }

    /* renamed from: x */
    public final int m55093x() {
~~~

### video/like/fhi.java lines 76-115
~~~java
    }

    public final void setSeq(int i) {
        this.f42201y = i;
    }

    public final int size() {
        return h1l.z(this.f42200x) + 14;
    }

    @NotNull
    public final String toString() {
        return " PCS_64CheckIfRegisteredRes{resCode=" + this.f42202z + ",seqId=" + this.f42201y + ",account=" + this.f42200x + ",accountType=" + this.f42199w + ",registerFlag=" + ((int) this.f42198v) + ",setpasswordFlag=" + ((int) this.f42197u) + "}";
    }

    /* renamed from: u */
    public final int m41210u() {
        return this.f42199w;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f42202z = byteBuffer.getInt();
            this.f42201y = byteBuffer.getInt();
            this.f42200x = b1l.z(byteBuffer);
            this.f42199w = byteBuffer.getInt();
            this.f42198v = byteBuffer.get();
            this.f42197u = byteBuffer.get();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f42196b;
    }

    @Nullable
~~~

### video/like/dwi.java lines 45-84
~~~java
    }

    public final void setSeq(int i) {
        this.f40214z = i;
    }

    public final int size() {
        return 8 + h1l.x(this.f40212x);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetFriendsAuthStatusRes{seqId=" + this.f40214z + ",rescode=" + this.f40213y + ",status=" + this.f40212x + "}";
    }

    @NotNull
    /* renamed from: u */
    public final LinkedHashMap m40281u() {
        return this.f40212x;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f40214z = byteBuffer.getInt();
            this.f40213y = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f40212x, String.class, Integer.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18915613;
    }

    /* renamed from: x */
    public final int m40282x() {
        return this.f40213y;
~~~

### video/like/kii.java lines 94-133
~~~java
    }

    public final void setSeq(int i) {
        this.f47530z = i;
    }

    public final int size() {
        return 8 + h1l.z(this.f47528x) + h1l.z(this.f47527w) + 4 + h1l.z(this.f47525u) + 4 + h1l.x(this.f47524c);
    }

    @NotNull
    public final String toString() {
        return " PCS_AddStarReq{seqId=" + this.f47530z + ",scene=" + this.f47529y + ",clientIp=" + this.f47528x + ",deviceId=" + this.f47527w + ",osType=" + this.f47526v + ",securityPacket=" + this.f47525u + ",clientVersion=" + this.f47523b + ",otherValues=" + this.f47524c + "}";
    }

    /* renamed from: u */
    public final void m44887u(int i) {
        this.f47523b = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f47530z = byteBuffer.getInt();
            this.f47529y = byteBuffer.getInt();
            this.f47528x = b1l.z(byteBuffer);
            this.f47527w = b1l.z(byteBuffer);
            this.f47526v = byteBuffer.getInt();
            this.f47525u = b1l.z(byteBuffer);
            this.f47523b = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f47524c, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18894365;
    }
~~~

### video/like/q7j.java lines 41-76
~~~java
    }

    public final void setSeq(int i) {
        this.f53068z = i;
    }

    public final int size() {
        return 4 + h1l.y(this.f53067y);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetVideoStatusReq{seqId=" + this.f53068z + ",postIds=" + this.f53067y + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f53068z = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f53067y, Long.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18912797;
    }

    /* renamed from: x */
    public final void m48675x(@NotNull ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.f53067y = arrayList;
    }
}
~~~

### video/like/z4j.java lines 67-106
~~~java

    public final int size() {
        return h1l.x(this.f62108v) + h1l.y(this.f62109w) + 12;
    }

    @NotNull
    public final String toString() {
        int i = this.f62112z;
        int i2 = this.f62111y;
        int i3 = this.f62110x;
        ArrayList arrayList = this.f62109w;
        LinkedHashMap linkedHashMap = this.f62108v;
        StringBuilder sbM53283y = wq4.m53283y(" PCS_GetTopMicCPInfoRes{seqId=", i, ",resCode=", i2, ",time=");
        sbM53283y.append(i3);
        sbM53283y.append(",top2MicCP=");
        sbM53283y.append(arrayList);
        sbM53283y.append(",others=");
        return ppi.z(sbM53283y, linkedHashMap, "}");
    }

    /* renamed from: u */
    public final long m54826u() {
        Long lS0;
        String str = (String) this.f62108v.get("time_us");
        return (str == null || (lS0 = StringsKt.s0(str)) == null) ? this.f62110x : lS0.longValue();
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f62112z = byteBuffer.getInt();
            this.f62111y = byteBuffer.getInt();
            this.f62110x = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f62109w, nnp.class);
            h1l.i(byteBuffer, this.f62108v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }
~~~

### video/like/d5j.java lines 56-95
~~~java
    }

    public final void setSeq(int i) {
        this.f39383y = i;
    }

    public final int size() {
        return 8 + h1l.x(this.f39382x) + h1l.x(this.f39381w);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetUnreadNotificationByTypeRes{resCode=" + this.f39384z + ",seqId=" + this.f39383y + ",unreadCount=" + this.f39382x + ",type2ExtraInfo=" + this.f39381w + "}";
    }

    @NotNull
    /* renamed from: u */
    public final LinkedHashMap m39772u() {
        return this.f39381w;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39384z = byteBuffer.getInt();
            this.f39383y = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f39382x, Integer.class, Integer.class);
            h1l.i(byteBuffer, this.f39381w, Integer.class, by0.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18880029;
    }

    /* renamed from: x */
    public final int m39773x() {
~~~

### video/like/hyi.java lines 45-84
~~~java
    }

    public final void setSeq(int i) {
        this.f44894z = i;
    }

    public final int size() {
        return 8 + h1l.y(this.f44892x);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetImGifBlacklistRes{seqId=" + this.f44894z + ",rescode=" + this.f44893y + ",ids=" + this.f44892x + "}";
    }

    /* renamed from: u */
    public final int m43054u() {
        return this.f44893y;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f44894z = byteBuffer.getInt();
            this.f44893y = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f44892x, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18927901;
    }

    @NotNull
    /* renamed from: x */
    public final ArrayList m43055x() {
        return this.f44892x;
~~~

### video/like/yri.java lines 39-73
~~~java
    }

    public final void setSeq(int i) {
        this.f61803z = i;
    }

    public final int size() {
        return 8;
    }

    @NotNull
    public final String toString() {
        return " PCS_GenzBlackListRes{seqId=" + this.f61803z + ",rescode=" + this.f61802y + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f61803z = byteBuffer.getInt();
            this.f61802y = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18901789;
    }

    /* renamed from: x */
    public final int m54563x() {
        return this.f61802y;
    }
}
~~~

### video/like/cxi.java lines 49-88
~~~java
    }

    public final void setSeq(int i) {
        this.f39218z = i;
    }

    public final int size() {
        return 20 + h1l.x(this.f39215w);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetGroupInvitedUrlReq{seqId=" + this.f39218z + ",inviteUid=" + this.f39217y + ",groupId=" + this.f39216x + ",reserve=" + this.f39215w + "}";
    }

    /* renamed from: u */
    public final void m39641u(long j) {
        this.f39217y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39218z = byteBuffer.getInt();
            this.f39217y = byteBuffer.getLong();
            this.f39216x = byteBuffer.getLong();
            h1l.i(byteBuffer, this.f39215w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18933021;
    }

    /* renamed from: x */
    public final void m39642x(long j) {
        this.f39216x = j;
~~~

### video/like/qwi.java lines 67-106
~~~java
    }

    public final void setSeq(int i) {
        this.f53733z = i;
    }

    public final int size() {
        return 12 + h1l.z(this.f53730w) + h1l.x(this.f53729v);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetGenzRecomFriendListReq{seqId=" + this.f53733z + ",platform=" + this.f53732y + ",clientVersion=" + this.f53731x + ",deviceid=" + this.f53730w + ",reserve=" + this.f53729v + "}";
    }

    /* renamed from: u */
    public final void m49101u(@Nullable String str) {
        this.f53730w = str;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f53733z = byteBuffer.getInt();
            this.f53732y = byteBuffer.getInt();
            this.f53731x = byteBuffer.getInt();
            this.f53730w = b1l.z(byteBuffer);
            h1l.i(byteBuffer, this.f53729v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18908189;
    }

    /* renamed from: x */
    public final void m49102x(int i) {
~~~

### video/like/rhi.java lines 53-89
~~~java
    }

    public final void setSeq(int i) {
        this.f54286y = i;
    }

    public final int size() {
        return h1l.z(this.f54285x) + 12;
    }

    @NotNull
    public final String toString() {
        return " PCS_64UpdatePasswdRes{resCode=" + this.f54287z + ",seqId=" + this.f54286y + ",account=" + this.f54285x + ",accountType=" + this.f54284w + "}";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f54287z = byteBuffer.getInt();
            this.f54286y = byteBuffer.getInt();
            this.f54285x = b1l.z(byteBuffer);
            this.f54284w = byteBuffer.getInt();
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return f54283v;
    }

    /* renamed from: x */
    public final int m49498x() {
        return this.f54287z;
    }
}
~~~

### video/like/cyi.java lines 69-108
~~~java
    }

    public final void setSeq(int i) {
        this.f39246z = i;
    }

    public final int size() {
        return 12 + h1l.z(this.f39243w) + h1l.z(this.f39242v) + 4 + h1l.x(this.f39240b);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetIMEmojiConfigReq{seqId=" + this.f39246z + ",deviceType=" + this.f39245y + ",version=" + this.f39244x + ",langCode=" + this.f39243w + ",limitLastId=" + this.f39242v + ",limitCount=" + this.f39241u + ",others=" + this.f39240b + "}";
    }

    /* renamed from: u */
    public final void m39648u(int i) {
        this.f39241u = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f39246z = byteBuffer.getInt();
            this.f39245y = byteBuffer.getInt();
            this.f39244x = byteBuffer.getInt();
            this.f39243w = b1l.z(byteBuffer);
            this.f39242v = b1l.z(byteBuffer);
            this.f39241u = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f39240b, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 469231;
    }

~~~

### video/like/wui.java lines 51-90
~~~java
        this.f59814z = i;
    }

    public final int size() {
        return h1l.x(this.f59812x) + h1l.y(this.f59813y) + 4;
    }

    @NotNull
    public final String toString() {
        int i = this.f59814z;
        ArrayList arrayList = this.f59813y;
        LinkedHashMap linkedHashMap = this.f59812x;
        StringBuilder sb = new StringBuilder(" PCS_GetFamilyRegionReq{seqId=");
        sb.append(i);
        sb.append(",uids=");
        sb.append(arrayList);
        sb.append(",others=");
        return ppi.z(sb, linkedHashMap, "}");
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f59814z = byteBuffer.getInt();
            h1l.h(byteBuffer, this.f59813y, Long.class);
            h1l.i(byteBuffer, this.f59812x, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 441583;
    }

    @NotNull
    /* renamed from: x */
    public final List<Long> m53322x() {
        return this.f59813y;
~~~

### video/like/onj.java lines 41-76
~~~java
    }

    public final void setSeq(int i) {
        this.f51321z = i;
    }

    public final int size() {
        return h1l.x(this.f51320y) + 4;
    }

    @NotNull
    public final String toString() {
        return "PCS_TranslateWithMultiModelsRes(seqId=" + this.f51321z + ", model2Text=" + this.f51320y + ")";
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f51321z = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f51320y, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18839581;
    }

    @NotNull
    /* renamed from: x */
    public final LinkedHashMap m47431x() {
        return this.f51320y;
    }
}
~~~

### video/like/y4j.java lines 66-105
~~~java

    public final int size() {
        return h1l.x(this.f61135v) + h1l.y(this.f61136w) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f61139z;
        long j = this.f61138y;
        long j2 = this.f61137x;
        ArrayList arrayList = this.f61136w;
        LinkedHashMap linkedHashMap = this.f61135v;
        StringBuilder sbY = t.y(i, j, " PCS_GetTopMicCPInfoReq{seqId=", ",owner=");
        br4.m38858v(j2, ",roomId=", ",micUsers=", sbY);
        sbY.append(arrayList);
        sbY.append(",others=");
        sbY.append(linkedHashMap);
        sbY.append("}");
        return sbY.toString();
    }

    /* renamed from: u */
    public final void m54227u(long j) {
        this.f61138y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f61139z = byteBuffer.getInt();
            this.f61138y = byteBuffer.getLong();
            this.f61137x = byteBuffer.getLong();
            h1l.h(byteBuffer, this.f61136w, Long.class);
            h1l.i(byteBuffer, this.f61135v, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

~~~

### video/like/eyi.java lines 50-89
~~~java
    }

    public final void setSeq(int i) {
        this.f41658z = i;
    }

    public final int size() {
        return 8 + this.f41656x.size() + h1l.x(this.f41655w);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetImEmojiConfigByIdRes{seqId=" + this.f41658z + ",rescode=" + this.f41657y + ",emojiItem=" + this.f41656x + ",others=" + this.f41655w + "}";
    }

    /* renamed from: u */
    public final int m40877u() {
        return this.f41657y;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f41658z = byteBuffer.getInt();
            this.f41657y = byteBuffer.getInt();
            this.f41656x.unmarshall(byteBuffer);
            h1l.i(byteBuffer, this.f41655w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 471023;
    }

    @NotNull
    /* renamed from: x */
    public final enb m40878x() {
~~~

### video/like/glj.java lines 54-93
~~~java
    }

    public final int size() {
        return h1l.x(this.f43510w) + 20;
    }

    @NotNull
    public final String toString() {
        int i = this.f43513z;
        long j = this.f43512y;
        long j2 = this.f43511x;
        LinkedHashMap linkedHashMap = this.f43510w;
        StringBuilder sbY = t.y(i, j, " PCS_SetFamilyCheckInReq{seqId=", ",uid=");
        br4.m38858v(j2, ",roomId=", ",others=", sbY);
        return ppi.z(sbY, linkedHashMap, "}");
    }

    /* renamed from: u */
    public final void m42095u(long j) {
        this.f43512y = j;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f43513z = byteBuffer.getInt();
            this.f43512y = byteBuffer.getLong();
            this.f43511x = byteBuffer.getLong();
            h1l.i(byteBuffer, this.f43510w, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 433391;
    }

    /* renamed from: x */
~~~

### video/like/x3j.java lines 70-109
~~~java
    }

    public final void setSeq(int i) {
        this.f60095z = i;
    }

    public final int size() {
        return 20 + h1l.x(this.f60091v) + h1l.x(this.f60090u);
    }

    @NotNull
    public final String toString() {
        return " PCS_GetSuperfollowListReq{seqId=" + this.f60095z + ",peerUid=" + this.f60094y + ",option=" + this.f60093x + ",fetchNum=" + this.f60092w + ",reflection=" + this.f60091v + ",reserve=" + this.f60090u + "}";
    }

    /* renamed from: u */
    public final void m53536u(int i) {
        this.f60093x = i;
    }

    /* JADX INFO: Thrown type has an unknown type hierarchy: sg.bigo.svcapi.proto.InvalidProtocolData */
    public final void unmarshall(@NotNull ByteBuffer byteBuffer) throws InvalidProtocolData {
        Intrinsics.checkNotNullParameter(byteBuffer, "inByteBuffer");
        try {
            this.f60095z = byteBuffer.getInt();
            this.f60094y = byteBuffer.getLong();
            this.f60093x = byteBuffer.getInt();
            this.f60092w = byteBuffer.getInt();
            h1l.i(byteBuffer, this.f60091v, String.class, String.class);
            h1l.i(byteBuffer, this.f60090u, String.class, String.class);
        } catch (BufferUnderflowException e) {
            throw new InvalidProtocolData(e);
        }
    }

    public final int uri() {
        return 18921757;
    }

    /* renamed from: x */
~~~

## RpcClient
Matches: 0

## RpcRequest
Matches: 0

## vbs.A()
Matches: 2

### video/like/bpk.java lines 397-436
~~~java
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        HashMap map = new HashMap(2);
        if (z) {
            map.put("set_new_cover", "1");
        }
        map.put("user_cover", string);
        try {
            hrp.u("PrepareCoverManager", "updateCoverUrl user_cover: " + string);
            C12855y c12855y = new C12855y(interfaceC12852v, str, str2, str3);
            mba mbaVarA = vbs.A();
            if (mbaVarA == null) {
                c12855y.onOpFailed(9);
            } else {
                mbaVarA.V6(0, map, new t7b(c12855y));
            }
        } catch (YYServiceUnboundException | RemoteException unused2) {
        }
    }

    /* renamed from: i */
    public final void m38814i(String str, InterfaceC12852v interfaceC12852v) {
        byte[] bArrT;
        qcp.z("uploadCoverPhoto path:", str, "PrepareCoverManager");
        try {
            bArrT = yk3.t();
        } catch (YYServiceUnboundException unused) {
            bArrT = null;
        }
        if (bArrT == null) {
            return;
        }
        File file = new File(str);
        y yVarY = y.y();
        C12856z c12856z = new C12856z(interfaceC12852v, str);
        yVarY.getClass();
        y.z(file, 20, c12856z);
    }
~~~

### sg/bigo/maillogin/bind/C12520v.java lines 76-115
~~~java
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
~~~

## vbs.A(
Matches: 2

### video/like/bpk.java lines 397-436
~~~java
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        HashMap map = new HashMap(2);
        if (z) {
            map.put("set_new_cover", "1");
        }
        map.put("user_cover", string);
        try {
            hrp.u("PrepareCoverManager", "updateCoverUrl user_cover: " + string);
            C12855y c12855y = new C12855y(interfaceC12852v, str, str2, str3);
            mba mbaVarA = vbs.A();
            if (mbaVarA == null) {
                c12855y.onOpFailed(9);
            } else {
                mbaVarA.V6(0, map, new t7b(c12855y));
            }
        } catch (YYServiceUnboundException | RemoteException unused2) {
        }
    }

    /* renamed from: i */
    public final void m38814i(String str, InterfaceC12852v interfaceC12852v) {
        byte[] bArrT;
        qcp.z("uploadCoverPhoto path:", str, "PrepareCoverManager");
        try {
            bArrT = yk3.t();
        } catch (YYServiceUnboundException unused) {
            bArrT = null;
        }
        if (bArrT == null) {
            return;
        }
        File file = new File(str);
        y yVarY = y.y();
        C12856z c12856z = new C12856z(interfaceC12852v, str);
        yVarY.getClass();
        y.z(file, 20, c12856z);
    }
~~~

### sg/bigo/maillogin/bind/C12520v.java lines 76-115
~~~java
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
~~~

## mbaVarA.cd(
Matches: 1

### sg/bigo/maillogin/bind/C12520v.java lines 82-121
~~~java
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
~~~

## LoginLbsAuthType
Matches: 6

### sg/bigo/maillogin/verifycode/MailLoginHelper.java lines 1-39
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
~~~

### sg/bigo/maillogin/verifycode/MailLoginHelper.java lines 184-223
~~~java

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
~~~

### sg/bigo/maillogin/pwdLogin/C12551u.java lines 1-33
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
~~~

### sg/bigo/maillogin/pwdLogin/C12551u.java lines 177-216
~~~java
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
~~~

### sg/bigo/maillogin/pwdLogin/C12556z.java lines 1-31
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
~~~

### sg/bigo/maillogin/pwdLogin/C12556z.java lines 77-116
~~~java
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
~~~

## getSecPass()
Matches: 1

### video/like/jgh.java lines 656-695
~~~java
        }
        hrp.u("imsdk-message", "MyMessageManager, allUnreadWithType type=" + i + " count=" + iC + ", use time=" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
        return iC;
    }

    /* renamed from: l */
    public static jgh m44195l() {
        return f46510e;
    }

    /* renamed from: a */
    public final String m44196a() {
        return new String(SignUtil.getSecPass());
    }

    /* renamed from: b */
    public final sg.bigo.sdk.message.service.z m44197b() {
        try {
            return vbs.g0();
        } catch (YYServiceUnboundException unused) {
            return null;
        }
    }

    /* renamed from: h */
    public final pm4 m44198h() {
        return this.f46512a;
    }

    /* renamed from: i */
    public final qlg m44199i() {
        return this.f46517v;
    }

    /* renamed from: j */
    public final ze9 m44200j() {
        return this.f46519x;
    }

    /* renamed from: k */
~~~

## getClientInfo
Matches: 0

## antibanClient
Matches: 3

### video/like/ghi.java lines 210-249
~~~java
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
~~~

### video/like/ihi.java lines 152-191
~~~java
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
~~~

### video/like/chi.java lines 127-166
~~~java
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
~~~

## extraClientInfo
Matches: 2

### video/like/ghi.java lines 210-249
~~~java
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
~~~

### video/like/ihi.java lines 152-191
~~~java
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
~~~
