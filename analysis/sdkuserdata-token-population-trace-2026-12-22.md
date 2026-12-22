# SDKUserData token population and persistence trace\n\nReference APK: Likee 5.52.1, SHA-256 verified.\n\nExports SDKUserData itself plus every source class that references SDKUserData and writes a token field, along with related login/session persistence classes.\n\n## com/yy/sdk/config/SDKUserData.java\n~~~java\npackage com.yy.sdk.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.keva.KevaImpl;
import com.ss.android.ttve.common.TEDefine;
import com.ss.android.ugc.tools.mob.perform.Performance;
import com.yysdk.mobile.vpsdk.utils.RunUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Map;
import m.x.common.utils.Utils;
import org.json.JSONObject;
import sg.bigo.framework.service.tmpuploadfile.manage.x;
import sg.bigo.framework.service.uploadfile.manage.x;
import sg.bigo.mmkv.wrapper.SingleMMKVSharedPreferences;
import sg.bigo.sdk.exchangekey.SignUtil;
import video.like.at4;
import video.like.c4o;
import video.like.enf;
import video.like.gn0;
import video.like.hrp;
import video.like.j0b;
import video.like.rim;
import video.like.t7n;
import video.like.u7e;
import video.like.w82;
import video.like.yco;

/* loaded from: classes3.dex */
public class SDKUserData implements Serializable {
    private static final String FILE_NAME = "yyuser.dat";
    private static final String FILE_NAME_DUP = "yyuser.dup.dat";
    private static final String FILE_NAME_LAST = "yyuser_last.dat";
    private static final String FILE_NAME_V3 = "yyuser_v3.dat";
    private static final transient String TAG = "SDKUserData";
    public static volatile SDKUserData sInstance = null;
    private static final long serialVersionUID = 1000;

    @Deprecated
    public String appIdStr;

    @Deprecated
    public String appSecret;

    @Deprecated
    public String broadcastAction;
    public int clientIp;
    public byte[] cookie;

    @Deprecated
    public int[] encryptedPasswordMd5;
    public String extInfo;
    private transient Long firstInstallTime;

    @Deprecated
    public boolean isFirstActivated;

    @Deprecated
    public boolean keepBackground;
    public long loginClientElapsedMillies;
    public int loginClientTS;

    @Deprecated
    public String loginIMSI;
    public int loginTS;
    private transient Context mContext;
    public boolean mIsPending;
    private transient boolean mIsServiceProcess;
    public String name;
    public int shortId;
    public byte[] token;
    public int uid;
    public byte[] visitorCookie;
    public int visitorUid;
    public byte status = -1;
    public int appId = -1;
    public transient boolean isVisitorServiceValid = true;

    final class y implements Runnable {
        final /* synthetic */ byte[] y;
        final /* synthetic */ byte[][] z;

        y(byte[][] bArr, byte[] bArr2) {
            this.z = bArr;
            this.y = bArr2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.z[0] = SignUtil.decrypt(this.y, new byte[0]);
        }
    }

    final class z implements Runnable {
        final /* synthetic */ byte[] y;
        final /* synthetic */ byte[][] z;

        z(byte[][] bArr, byte[] bArr2) {
            this.z = bArr;
            this.y = bArr2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.z[0] = SignUtil.decrypt(this.y, new byte[0]);
        }
    }

    private SDKUserData(Context context, boolean z2) {
        this.mIsServiceProcess = z2;
        this.mContext = context;
        load();
    }

    private void checkDeleteFile(String str) {
        if (this.mIsServiceProcess) {
            this.mContext.deleteFile(str);
            return;
        }
        hrp.z("yysdk-svc", "not ui process or service process, not deleting file " + str);
    }

    private static boolean checkSendWithoutWifi(Context context) {
        try {
            SharedPreferences y2 = SingleMMKVSharedPreferences.w.y("v_app_status");
            long j = y2.getLong("sdkuserdata_error_send_time", 0L);
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - j <= 21600000) {
                return false;
            }
            SharedPreferences.Editor edit = y2.edit();
            edit.putLong("sdkuserdata_error_send_time", currentTimeMillis);
            edit.apply();
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private void copy(SDKUserData sDKUserData) {
        StringBuilder sb = new StringBuilder("SDKUserData.copy:");
        byte[] bArr = sDKUserData.cookie;
        sb.append(bArr == null ? TEDefine.FACE_BEAUTY_NULL : Integer.valueOf(bArr.length));
        hrp.u("yysdk-cookie", sb.toString());
        this.uid = sDKUserData.uid;
        this.visitorUid = sDKUserData.visitorUid;
        this.name = sDKUserData.name;
        this.status = sDKUserData.status;
        this.cookie = sDKUserData.cookie;
        this.visitorCookie = sDKUserData.visitorCookie;
        this.loginTS = sDKUserData.loginTS;
        this.loginClientTS = sDKUserData.loginClientTS;
        this.loginClientElapsedMillies = sDKUserData.loginClientElapsedMillies;
        this.appId = sDKUserData.appId;
        this.clientIp = sDKUserData.clientIp;
        this.shortId = sDKUserData.shortId;
        this.extInfo = sDKUserData.extInfo;
        this.mIsPending = sDKUserData.mIsPending;
        this.token = sDKUserData.token;
    }

    @Nullable
    private byte[] generateCookieSaveData() {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(240);
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    byte[] bArr = this.cookie;
                    if (bArr != null) {
                        objectOutputStream.write(bArr.length);
                        objectOutputStream.write(this.cookie);
                    }
                    objectOutputStream.flush();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    j0b.z(objectOutputStream);
                    return byteArray;
                } catch (IOException e) {
                    e = e;
                    hrp.w("yysdk-cookie", "generate cookie save data", e);
                    j0b.z(objectOutputStream);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                j0b.z(null);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            objectOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            j0b.z(null);
            throw th;
        }
    }

    private static long getAppFirstInstallTime(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime;
        } catch (Exception e) {
            hrp.w("yysdk-svc", "getAppFirstInstallTime failed", e);
            return 0L;
        }
    }

    public static SDKUserData getInstance(Context context, boolean z2) {
        if (sInstance == null) {
            synchronized (SDKUserData.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SDKUserData(context.getApplicationContext(), z2);
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public static boolean isCookieFileExist(@NonNull Context context) {
        File file = new File(context.getFilesDir(), FILE_NAME_LAST);
        return file.exists() && file.isFile();
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x02ad, code lost:
    
        if (r2 != null) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01ef, code lost:
    
        if (r4 != false) goto L119;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01f1, code lost:
    
        if (r3 == false) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01f4, code lost:
    
        video.like.hrp.x("yysdk-svc", "SdkUserData: no data file exists");
     */
    /* JADX WARN: Removed duplicated region for block: B:113:0x010a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x02b5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x02a3 A[Catch: all -> 0x01e6, TryCatch #6 {all -> 0x01e6, blocks: (B:69:0x01d5, B:27:0x0245, B:30:0x025d, B:33:0x02a7, B:51:0x02a3, B:52:0x0259), top: B:68:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0259 A[Catch: all -> 0x01e6, TryCatch #6 {all -> 0x01e6, blocks: (B:69:0x01d5, B:27:0x0245, B:30:0x025d, B:33:0x02a7, B:51:0x02a3, B:52:0x0259), top: B:68:0x01d5 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0169 A[Catch: all -> 0x004e, Exception -> 0x010e, TRY_ENTER, TryCatch #0 {Exception -> 0x010e, blocks: (B:114:0x010a, B:61:0x0169, B:64:0x01c7, B:67:0x01cb, B:76:0x01f4, B:79:0x01fc, B:80:0x016c, B:82:0x0182, B:84:0x0188, B:86:0x018b, B:88:0x0193, B:91:0x0197, B:92:0x01a2, B:95:0x01bb, B:57:0x0113), top: B:113:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01c7 A[Catch: all -> 0x004e, Exception -> 0x010e, TryCatch #0 {Exception -> 0x010e, blocks: (B:114:0x010a, B:61:0x0169, B:64:0x01c7, B:67:0x01cb, B:76:0x01f4, B:79:0x01fc, B:80:0x016c, B:82:0x0182, B:84:0x0188, B:86:0x018b, B:88:0x0193, B:91:0x0197, B:92:0x01a2, B:95:0x01bb, B:57:0x0113), top: B:113:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0182 A[Catch: all -> 0x004e, Exception -> 0x010e, TryCatch #0 {Exception -> 0x010e, blocks: (B:114:0x010a, B:61:0x0169, B:64:0x01c7, B:67:0x01cb, B:76:0x01f4, B:79:0x01fc, B:80:0x016c, B:82:0x0182, B:84:0x0188, B:86:0x018b, B:88:0x0193, B:91:0x0197, B:92:0x01a2, B:95:0x01bb, B:57:0x0113), top: B:113:0x010a }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private synchronized void load() {
        ObjectInputStream objectInputStream;
        int i;
        byte[] bArr;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        String string;
        byte[] G;
        byte[] d0;
        hrp.u("yysdk-cookie", "SDKUserData.load");
        byte[] bArr2 = null;
        bArr2 = null;
        ObjectInputStream objectInputStream2 = null;
        int i3 = 0;
        try {
            try {
                byte[] d02 = Utils.d0(new File(this.mContext.getFilesDir(), FILE_NAME_V3), this.mIsServiceProcess);
                i = 2;
                if (d02 != null) {
                    i2 = 3;
                    try {
                        byte[][] bArr3 = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 1, 1);
                        RunUtil.safelyRun(new y(bArr3, d02));
                        bArr = bArr3[0];
                        if (bArr != null) {
                            try {
                                if (bArr.length != 0) {
                                    z2 = false;
                                }
                            } catch (Exception e) {
                                e = e;
                                objectInputStream = null;
                                bArr2 = bArr;
                                i3 = 3;
                                StringBuilder sb = new StringBuilder("SdkUserData load failed step: ");
                                sb.append(i3);
                                sb.append(", decryptedData is ");
                                sb.append(bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                                sb.append(", firstInstallTime: ");
                                sb.append(this.firstInstallTime);
                                hrp.w("yysdk-svc", sb.toString(), e);
                                checkDeleteFile(FILE_NAME);
                                checkDeleteFile(FILE_NAME_DUP);
                                checkDeleteFile(FILE_NAME_V3);
                                t7n.z();
                                HashMap hashMap = new HashMap();
                                hashMap.put("ver", String.valueOf(i3));
                                hashMap.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                                hashMap.put("data", bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                                sendErrorStat(hashMap);
                            }
                        }
                        checkDeleteFile(FILE_NAME_V3);
                        StringBuilder sb2 = new StringBuilder("v3 decrypt failed, raw is ");
                        sb2.append(Utils.z(d02));
                        sb2.append(", null decrypt? ");
                        sb2.append(bArr == null);
                        hrp.x("yysdk-svc", sb2.toString());
                        z2 = true;
                    } catch (Exception e2) {
                        e = e2;
                        objectInputStream = null;
                    }
                } else {
                    bArr = null;
                    z2 = false;
                    i2 = 0;
                }
            } catch (Throwable th) {
                th = th;
                if (objectInputStream2 != null) {
                }
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            objectInputStream = null;
        }
        if (bArr != null) {
            try {
                if (bArr.length == 0) {
                }
                i = i2;
                z3 = false;
            } catch (Exception e4) {
                e = e4;
                objectInputStream = null;
                i3 = i2;
                bArr2 = bArr;
                StringBuilder sb3 = new StringBuilder("SdkUserData load failed step: ");
                sb3.append(i3);
                sb3.append(", decryptedData is ");
                sb3.append(bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                sb3.append(", firstInstallTime: ");
                sb3.append(this.firstInstallTime);
                hrp.w("yysdk-svc", sb3.toString(), e);
                checkDeleteFile(FILE_NAME);
                checkDeleteFile(FILE_NAME_DUP);
                checkDeleteFile(FILE_NAME_V3);
                t7n.z();
                HashMap hashMap2 = new HashMap();
                hashMap2.put("ver", String.valueOf(i3));
                hashMap2.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                hashMap2.put("data", bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                sendErrorStat(hashMap2);
            }
            if (bArr != null) {
                try {
                    if (bArr.length == 0) {
                    }
                    z4 = false;
                    if (bArr != null || bArr.length == 0) {
                        string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
                        if (!TextUtils.isEmpty(string) && (G = Utils.G(string)) != null && G.length > 0) {
                            bArr = SignUtil.decrypt(G, new byte[0]);
                            if (bArr != null && bArr.length != 0) {
                                hrp.x("yysdk-svc", "use pref bakdata");
                                sendUserDataFileError();
                            }
                            t7n.z();
                            StringBuilder sb4 = new StringBuilder("pref bakdata decrypt failed, raw is ");
                            sb4.append(Utils.z(G));
                            sb4.append(", null decrypt? ");
                            sb4.append(bArr == null);
                            hrp.x("yysdk-svc", sb4.toString());
                        }
                    }
                } catch (Exception e5) {
                    e = e5;
                    objectInputStream = null;
                    i3 = i;
                    bArr2 = bArr;
                    StringBuilder sb32 = new StringBuilder("SdkUserData load failed step: ");
                    sb32.append(i3);
                    sb32.append(", decryptedData is ");
                    sb32.append(bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                    sb32.append(", firstInstallTime: ");
                    sb32.append(this.firstInstallTime);
                    hrp.w("yysdk-svc", sb32.toString(), e);
                    checkDeleteFile(FILE_NAME);
                    checkDeleteFile(FILE_NAME_DUP);
                    checkDeleteFile(FILE_NAME_V3);
                    t7n.z();
                    HashMap hashMap22 = new HashMap();
                    hashMap22.put("ver", String.valueOf(i3));
                    hashMap22.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                    hashMap22.put("data", bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                    sendErrorStat(hashMap22);
                }
                if (bArr != null && bArr.length != 0) {
                    objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
                    try {
                        try {
                            copy((SDKUserData) objectInputStream.readObject());
                        } catch (Exception e6) {
                            e = e6;
                            i3 = i;
                            bArr2 = bArr;
                            StringBuilder sb322 = new StringBuilder("SdkUserData load failed step: ");
                            sb322.append(i3);
                            sb322.append(", decryptedData is ");
                            sb322.append(bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                            sb322.append(", firstInstallTime: ");
                            sb322.append(this.firstInstallTime);
                            hrp.w("yysdk-svc", sb322.toString(), e);
                            checkDeleteFile(FILE_NAME);
                            checkDeleteFile(FILE_NAME_DUP);
                            checkDeleteFile(FILE_NAME_V3);
                            t7n.z();
                            HashMap hashMap222 = new HashMap();
                            hashMap222.put("ver", String.valueOf(i3));
                            hashMap222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                            hashMap222.put("data", bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                            sendErrorStat(hashMap222);
                        }
                        try {
                            objectInputStream.close();
                        } catch (IOException unused) {
                        }
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                        objectInputStream2 = objectInputStream;
                        if (objectInputStream2 != null) {
                            try {
                                objectInputStream2.close();
                            } catch (IOException unused2) {
                            }
                        }
                        throw th;
                    }
                }
                hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
                HashMap hashMap3 = new HashMap();
                hashMap3.put("ver", String.valueOf(i));
                hashMap3.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                sendErrorStat(hashMap3);
            }
            d0 = Utils.d0(new File(this.mContext.getFilesDir(), FILE_NAME), this.mIsServiceProcess);
            if (d0 != null) {
                try {
                    bArr = rim.z(this.mContext, d0);
                } catch (Exception e7) {
                    e = e7;
                    objectInputStream = null;
                    bArr2 = bArr;
                    i3 = 1;
                    StringBuilder sb3222 = new StringBuilder("SdkUserData load failed step: ");
                    sb3222.append(i3);
                    sb3222.append(", decryptedData is ");
                    sb3222.append(bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                    sb3222.append(", firstInstallTime: ");
                    sb3222.append(this.firstInstallTime);
                    hrp.w("yysdk-svc", sb3222.toString(), e);
                    checkDeleteFile(FILE_NAME);
                    checkDeleteFile(FILE_NAME_DUP);
                    checkDeleteFile(FILE_NAME_V3);
                    t7n.z();
                    HashMap hashMap2222 = new HashMap();
                    hashMap2222.put("ver", String.valueOf(i3));
                    hashMap2222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                    hashMap2222.put("data", bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                    sendErrorStat(hashMap2222);
                }
                if (bArr != null && bArr.length != 0) {
                    z4 = false;
                    i = 1;
                    if (bArr != null) {
                    }
                    string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
                    if (!TextUtils.isEmpty(string)) {
                        bArr = SignUtil.decrypt(G, new byte[0]);
                        if (bArr != null) {
                            hrp.x("yysdk-svc", "use pref bakdata");
                            sendUserDataFileError();
                        }
                        t7n.z();
                        StringBuilder sb42 = new StringBuilder("pref bakdata decrypt failed, raw is ");
                        sb42.append(Utils.z(G));
                        sb42.append(", null decrypt? ");
                        sb42.append(bArr == null);
                        hrp.x("yysdk-svc", sb42.toString());
                    }
                    if (bArr != null) {
                        objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr));
                        copy((SDKUserData) objectInputStream.readObject());
                        objectInputStream.close();
                        return;
                    }
                    hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
                    HashMap hashMap32 = new HashMap();
                    hashMap32.put("ver", String.valueOf(i));
                    hashMap32.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                    sendErrorStat(hashMap32);
                }
                checkDeleteFile(FILE_NAME);
                StringBuilder sb5 = new StringBuilder("old file decrypt failed, raw is ");
                sb5.append(Utils.z(d0));
                sb5.append(", null decrypt? ");
                sb5.append(bArr == null);
                hrp.x("yysdk-svc", sb5.toString());
                z4 = true;
                i = 1;
                if (bArr != null) {
                }
                string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
                if (!TextUtils.isEmpty(string)) {
                }
                if (bArr != null) {
                }
                hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
                HashMap hashMap322 = new HashMap();
                hashMap322.put("ver", String.valueOf(i));
                hashMap322.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                sendErrorStat(hashMap322);
            }
            z4 = false;
            if (bArr != null) {
            }
            string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
            if (!TextUtils.isEmpty(string)) {
            }
            if (bArr != null) {
            }
            hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
            HashMap hashMap3222 = new HashMap();
            hashMap3222.put("ver", String.valueOf(i));
            hashMap3222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
            sendErrorStat(hashMap3222);
        }
        byte[] d03 = Utils.d0(new File(this.mContext.getFilesDir(), FILE_NAME_DUP), this.mIsServiceProcess);
        if (this.firstInstallTime == null) {
            this.firstInstallTime = Long.valueOf(getAppFirstInstallTime(this.mContext));
        }
        if (d03 != null) {
            try {
                bArr = SignUtil.decrypt(d03, longToBytes(this.firstInstallTime.longValue()));
                if (bArr != null) {
                    if (bArr.length == 0) {
                    }
                    z3 = false;
                    if (bArr != null) {
                    }
                    d0 = Utils.d0(new File(this.mContext.getFilesDir(), FILE_NAME), this.mIsServiceProcess);
                    if (d0 != null) {
                    }
                    z4 = false;
                    if (bArr != null) {
                    }
                    string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
                    if (!TextUtils.isEmpty(string)) {
                    }
                    if (bArr != null) {
                    }
                    hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
                    HashMap hashMap32222 = new HashMap();
                    hashMap32222.put("ver", String.valueOf(i));
                    hashMap32222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                    sendErrorStat(hashMap32222);
                }
                checkDeleteFile(FILE_NAME_DUP);
                StringBuilder sb6 = new StringBuilder("dup decrypt failed, raw is ");
                sb6.append(Utils.z(d03));
                sb6.append(", fistTime is ");
                sb6.append(this.firstInstallTime);
                sb6.append(", null decrypt? ");
                sb6.append(bArr == null);
                hrp.x("yysdk-svc", sb6.toString());
                z3 = true;
                if (bArr != null) {
                }
                d0 = Utils.d0(new File(this.mContext.getFilesDir(), FILE_NAME), this.mIsServiceProcess);
                if (d0 != null) {
                }
                z4 = false;
                if (bArr != null) {
                }
                string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
                if (!TextUtils.isEmpty(string)) {
                }
                if (bArr != null) {
                }
                hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
                HashMap hashMap322222 = new HashMap();
                hashMap322222.put("ver", String.valueOf(i));
                hashMap322222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                sendErrorStat(hashMap322222);
            } catch (Exception e8) {
                e = e8;
                objectInputStream = null;
                bArr2 = bArr;
                i3 = 2;
                StringBuilder sb32222 = new StringBuilder("SdkUserData load failed step: ");
                sb32222.append(i3);
                sb32222.append(", decryptedData is ");
                sb32222.append(bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                sb32222.append(", firstInstallTime: ");
                sb32222.append(this.firstInstallTime);
                hrp.w("yysdk-svc", sb32222.toString(), e);
                checkDeleteFile(FILE_NAME);
                checkDeleteFile(FILE_NAME_DUP);
                checkDeleteFile(FILE_NAME_V3);
                t7n.z();
                HashMap hashMap22222 = new HashMap();
                hashMap22222.put("ver", String.valueOf(i3));
                hashMap22222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
                hashMap22222.put("data", bArr2 != null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(bArr2));
                sendErrorStat(hashMap22222);
            }
        }
        i = i2;
        z3 = false;
        if (bArr != null) {
        }
        d0 = Utils.d0(new File(this.mContext.getFilesDir(), FILE_NAME), this.mIsServiceProcess);
        if (d0 != null) {
        }
        z4 = false;
        if (bArr != null) {
        }
        string = SingleMMKVSharedPreferences.w.y("service_pref_data").getString("bak_sdk_user_data", "");
        if (!TextUtils.isEmpty(string)) {
        }
        if (bArr != null) {
        }
        hrp.x("yysdk-svc", "sdkuserdata file not exist or decrypt failed, v3: " + z2 + ", dup: " + z3 + ", old: " + z4 + ", ver is " + i);
        HashMap hashMap3222222 = new HashMap();
        hashMap3222222.put("ver", String.valueOf(i));
        hashMap3222222.put("firstInstallTime", String.valueOf(this.firstInstallTime));
        sendErrorStat(hashMap3222222);
    }

    private byte[] longToBytes(long j) {
        ByteBuffer allocate = ByteBuffer.allocate(8);
        allocate.putLong(j);
        return allocate.array();
    }

    @Nullable
    @WorkerThread
    public static byte[] readLastCookie(@NonNull Context context, boolean z2) {
        return readLastCookie(context, z2, new File(context.getFilesDir(), FILE_NAME_LAST));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @WorkerThread
    public static byte[] readLastCookie(@NonNull Context context, boolean z2, @NonNull File file) {
        ObjectInputStream objectInputStream;
        hrp.u("yysdk-cookie", "readLastCookie");
        Closeable closeable = null;
        if (!file.exists() || !file.isFile()) {
            hrp.x("yysdk-cookie", "readLastCookie failed: cookie file is not exist");
            return null;
        }
        byte[] d0 = Utils.d0(file, z2);
        if (d0 == null) {
            hrp.x("yysdk-cookie", "readLastCookie failed: read encryptedData failed");
            return null;
        }
        byte[][] bArr = (byte[][]) Array.newInstance((Class<?>) Byte.TYPE, 1, 1);
        RunUtil.safelyRun(new z(bArr, d0));
        try {
            try {
                objectInputStream = new ObjectInputStream(new ByteArrayInputStream(bArr[0]));
                try {
                    int read = objectInputStream.read();
                    if (read <= 0) {
                        hrp.x("yysdk-cookie", "readLastCookie failed: decrypt failed");
                        j0b.z(objectInputStream);
                        return null;
                    }
                    byte[] bArr2 = new byte[read];
                    int read2 = objectInputStream.read(bArr2);
                    if (read2 == read) {
                        j0b.z(objectInputStream);
                        return bArr2;
                    }
                    hrp.x("yysdk-cookie", "readLastCookie failed: readlength = " + read2);
                    j0b.z(objectInputStream);
                    return null;
                } catch (IOException e) {
                    e = e;
                    hrp.w("yysdk-cookie", "read cookie failed", e);
                    j0b.z(objectInputStream);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable = bArr;
                j0b.z(closeable);
                throw th;
            }
        } catch (IOException e2) {
            e = e2;
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            j0b.z(closeable);
            throw th;
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException, ClassNotFoundException {
        objectInputStream.defaultReadObject();
    }

    public static void removeReloginFile(Context context) {
        enf.y().w(20002);
        File file = new File(context.getFilesDir(), FILE_NAME_LAST);
        if (file.exists()) {
            file.delete();
            hrp.u("yysdk-cookie", "removeReloginFile");
        }
    }

    private void saveCookieForNextLogin() {
        if (!this.mIsServiceProcess) {
            hrp.x("yysdk-cookie", "saveCookieForNextLogin Failed");
            sg.bigo.live.pref.z.x().j1.a(false);
            return;
        }
        hrp.u("yysdk-cookie", "saveCookieForNextLogin start");
        byte[] generateCookieSaveData = generateCookieSaveData();
        if (generateCookieSaveData == null) {
            hrp.x("yysdk-cookie", "save cookie failed: empty cookie");
            sg.bigo.live.pref.z.x().j1.a(false);
            return;
        }
        try {
            byte[] encrypt = SignUtil.encrypt(generateCookieSaveData, new byte[0]);
            if (encrypt != null && encrypt.length > 0) {
                Utils.m0(new File(this.mContext.getFilesDir(), FILE_NAME_LAST), encrypt);
                return;
            }
            hrp.x("yysdk-cookie", "save cookie failed: encryptedData failed");
            sg.bigo.live.pref.z.x().j1.a(false);
        } catch (Exception e) {
            hrp.w("yysdk-cookie", "save cookie failed", e);
        }
    }

    private void sendErrorStat(Map<String, String> map) {
        if (!this.mIsServiceProcess) {
            hrp.z("yysdk-svc", "not ui process or service process, not sending error stat");
            return;
        }
        c4o.y("050101009", map);
        Context w = gn0.w();
        if (!Utils.A().equals(",w") && !checkSendWithoutWifi(w)) {
            hrp.x(TAG, "watch dog triggered but not uploading anything because of time gap");
            return;
        }
        int v = sg.bigo.live.pref.z.x().Q7.v();
        at4.y(v, "The upload file config is  ", TAG);
        if (v != 1) {
            new x.v(9).v();
        } else {
            new x.y(9).k();
        }
    }

    private void sendUserDataFileError() {
        if (!this.mIsServiceProcess) {
            hrp.u("yysdk-cookie", "SDKUserData.sendUserDataFileError not service process return");
            return;
        }
        try {
            HashMap hashMap = new HashMap(4);
            hashMap.put("action", "3");
            JSONObject jSONObject = new JSONObject();
            File filesDir = gn0.w().getFilesDir();
            File[] listFiles = filesDir.listFiles();
            if (u7e.w(listFiles)) {
                jSONObject.put(Performance.TOOL_PERFORMANCE_COUNT, 0).put("yyuser_v3", false);
            } else {
                jSONObject.put(Performance.TOOL_PERFORMANCE_COUNT, listFiles.length).put("yyuser_v3", new File(filesDir, FILE_NAME_V3).exists());
            }
            hashMap.put(KevaImpl.PrivateConstants.FILES_DIR_NAME, jSONObject.toString());
            byte[] d0 = Utils.d0(new File(filesDir, FILE_NAME_V3), this.mIsServiceProcess);
            byte[] decrypt = d0 != null ? SignUtil.decrypt(d0, new byte[0]) : null;
            String str = TEDefine.FACE_BEAUTY_NULL;
            hashMap.put("origin_v3_data", d0 == null ? TEDefine.FACE_BEAUTY_NULL : Utils.z(d0));
            if (decrypt != null) {
                str = Utils.z(decrypt);
            }
            hashMap.put("decrypt_v3_data", str);
            hashMap.put("internal_total_size", String.valueOf(yco.w()));
            hashMap.put("internal_available_size", String.valueOf(yco.x()));
            hashMap.put("external_total_size", String.valueOf(yco.y()));
            hashMap.put("external_available_size", String.valueOf(yco.z()));
            hashMap.put("log_uid", String.valueOf(sg.bigo.live.storage.x.x() & 4294967295L));
            w82.y().getClass();
            w82.v("0501074", hashMap);
            int v = sg.bigo.live.pref.z.x().Q7.v();
            hrp.u(TAG, "The upload file config is  " + v);
            if (v != 1) {
                new x.v(9).v();
            } else {
                new x.y(9).k();
            }
        } catch (Exception unused) {
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
    }

    public synchronized void clear() {
        hrp.u("yysdk-cookie", "SDKUserData.clear");
        if (!this.mIsServiceProcess) {
            hrp.u("yysdk-cookie", "SDKUserData.clear not service process return");
            return;
        }
        this.uid = 0;
        this.name = "";
        this.status = (byte) -1;
        this.cookie = null;
        this.loginTS = 0;
        this.loginClientTS = 0;
        this.loginClientElapsedMillies = 0L;
        this.appId = -1;
        this.clientIp = 0;
        this.shortId = 0;
        this.extInfo = null;
        this.mIsPending = false;
        this.token = null;
        checkDeleteFile(FILE_NAME);
        checkDeleteFile(FILE_NAME_DUP);
        checkDeleteFile(FILE_NAME_V3);
        t7n.z();
    }

    public synchronized void clearForLogout() {
        clearForLogout(false);
    }

    public synchronized void clearForLogout(boolean z2) {
        hrp.u("yysdk-cookie", "SDKUserData.clearForLogout");
        if (!this.mIsServiceProcess) {
            hrp.u("yysdk-cookie", "SDKUserData.clearForLogout not service process return");
            return;
        }
        if (z2) {
            removeReloginFile(this.mContext);
        } else {
            saveCookieForNextLogin();
        }
        this.uid = 0;
        this.name = "";
        this.cookie = null;
        this.loginTS = 0;
        this.loginClientTS = 0;
        this.loginClientElapsedMillies = 0L;
        this.clientIp = 0;
        this.token = null;
        save();
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public synchronized void save() {
        Throwable th;
        ObjectOutputStream objectOutputStream;
        Exception e;
        String str;
        String str2;
        if (!this.mIsServiceProcess) {
            hrp.u("yysdk-cookie", "SDKUserData.save not service process return");
            return;
        }
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
                try {
                    objectOutputStream.writeObject(this);
                    objectOutputStream.flush();
                    byte[] encrypt = SignUtil.encrypt(byteArrayOutputStream.toByteArray(), new byte[0]);
                    if (encrypt == null || encrypt.length <= 0) {
                        hrp.x("yysdk-svc", "SdkUserData encrypt failed");
                    } else {
                        SingleMMKVSharedPreferences.w.y("service_pref_data").edit().putString("bak_sdk_user_data", Utils.z(encrypt)).apply();
                        Utils.m0(new File(this.mContext.getFilesDir(), FILE_NAME_V3), encrypt);
                        checkDeleteFile(FILE_NAME_DUP);
                        checkDeleteFile(FILE_NAME);
                        hrp.x("yysdk-svc", "SdkUserData save success");
                    }
                } catch (Exception e2) {
                    e = e2;
                    hrp.w("yysdk-svc", "SdkUserData save failed", e);
                    if (objectOutputStream != null) {
                        try {
                            objectOutputStream.close();
                        } catch (IOException e3) {
                            e = e3;
                            str = "yysdk-svc";
                            str2 = "close SdkUserData output stream failed";
                            hrp.e(str, str2, e);
                        }
                    }
                }
                try {
                    objectOutputStream.close();
                } catch (IOException e4) {
                    e = e4;
                    str = "yysdk-svc";
                    str2 = "close SdkUserData output stream failed";
                    hrp.e(str, str2, e);
                }
            } catch (Throwable th2) {
                th = th2;
                if (0 != 0) {
                    try {
                        objectOutputStream2.close();
                    } catch (IOException e5) {
                        hrp.e("yysdk-svc", "close SdkUserData output stream failed", e5);
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            objectOutputStream = null;
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            if (0 != 0) {
            }
            throw th;
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SDKUserData uid=");
        sb.append(this.uid);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", status=");
        sb.append((int) this.status);
        sb.append(", cookie=");
        byte[] bArr = this.cookie;
        Object obj = TEDefine.FACE_BEAUTY_NULL;
        sb.append(bArr == null ? TEDefine.FACE_BEAUTY_NULL : Integer.valueOf(bArr.length));
        sb.append(", visitorCookie=");
        byte[] bArr2 = this.visitorCookie;
        sb.append(bArr2 == null ? TEDefine.FACE_BEAUTY_NULL : Integer.valueOf(bArr2.length));
        sb.append(", token=");
        byte[] bArr3 = this.token;
        if (bArr3 != null) {
            obj = Integer.valueOf(bArr3.length);
        }
        sb.append(obj);
        sb.append(", loginTS=");
        sb.append(this.loginTS);
        sb.append(", loginClientTS=");
        sb.append(this.loginClientTS);
        sb.append(", loginElapsedMillies=");
        sb.append(this.loginClientElapsedMillies);
        sb.append(", appId=");
        sb.append(this.appId);
        sb.append(", clientIp=");
        sb.append(this.clientIp);
        sb.append(", shortId=");
        sb.append(this.shortId);
        sb.append(", extInfo=");
        sb.append(this.extInfo);
        sb.append(", mIsPending=");
        sb.append(this.mIsPending);
        return sb.toString();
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
\n~~~\n\n## Smali writes to SDKUserData.token\n\n### smali_classes3/video/like/jm0.smali\n~~~smali\n\n    goto :goto_1\n\n    :cond_1\n    :goto_0\n    const/4 v0, 0x1\n\n    :goto_1\n    if-eqz v0, :cond_2\n\n    iget-object p0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iget-object v2, p1, Lvideo/like/c3j;->v:[B\n\n    iput-object v2, v1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object p0\n\n    invoke-virtual {p0}, Lcom/yy/sdk/config/SDKUserData;->save()V\n\n    :cond_2\n    if-eqz p2, :cond_4\n\n    if-eqz v0, :cond_3\n\n    :try_start_0\n    invoke-interface {p2}, Lvideo/like/o7b;->w()V\n\n    goto :goto_2\n\n    :cond_3\n\n~~~\n\n### smali_classes3/video/like/pl3.smali\n~~~smali\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-byte p1, v0, Lcom/yy/sdk/config/SDKUserData;->status:B\n\n    return-void\n.end method\n\n.method public final D([B)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method public final E([B)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iput-object p1, v1, Lcom/yy/sdk/config/SDKUserData;->visitorCookie:[B\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v0\n\n~~~\n\n### smali_classes3/video/like/hbs.smali\n~~~smali\n\n    throw v1\n\n    :cond_4\n    new-instance v1, Ljava/lang/IllegalArgumentException;\n\n    const-string v2, "value length should be even."\n\n    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V\n\n    throw v1\n.end method\n\n.method public final Cf()[B\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;\n\n    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-object v0\n.end method\n\n.method public final D()I\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;\n\n    iget v1, v0, Lcom/yy/sdk/config/SDKUserData;->uid:I\n\n    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorUid:I\n\n    if-eqz v1, :cond_0\n\n    return v1\n\n    :cond_0\n\n~~~\n\n### smali_classes3/com/yy/sdk/config/SDKUserData.smali\n~~~smali\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->appId:I\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iget-object v0, p1, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iget-boolean v0, p1, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iput-boolean v0, p0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iget-object p1, p1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    iput-object p1, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method private generateCookieSaveData()[B\n    .locals 5\n    .annotation build Landroidx/annotation/Nullable;\n    .end annotation\n\n    const/4 v0, 0x0\n\n    :try_start_0\n    new-instance v1, Ljava/io/ByteArrayOutputStream;\n\n    const/16 v2, 0xf0\n\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iget-object v0, p1, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iget-boolean v0, p1, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iput-boolean v0, p0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iget-object p1, p1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    iput-object p1, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method private generateCookieSaveData()[B\n    .locals 5\n    .annotation build Landroidx/annotation/Nullable;\n    .end annotation\n\n    const/4 v0, 0x0\n\n    :try_start_0\n    new-instance v1, Ljava/io/ByteArrayOutputStream;\n\n    const/16 v2, 0xf0\n\n    invoke-direct {v1, v2}, Ljava/io/ByteArrayOutputStream;-><init>(I)V\n\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientTS:I\n\n    const-wide/16 v3, 0x0\n\n    iput-wide v3, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    iput v1, p0, Lcom/yy/sdk/config/SDKUserData;->appId:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iput-object v2, p0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iput-boolean v0, p0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iput-object v2, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    const-string v0, "yyuser.dat"\n\n    invoke-direct {p0, v0}, Lcom/yy/sdk/config/SDKUserData;->checkDeleteFile(Ljava/lang/String;)V\n\n    const-string v0, "yyuser.dup.dat"\n\n    invoke-direct {p0, v0}, Lcom/yy/sdk/config/SDKUserData;->checkDeleteFile(Ljava/lang/String;)V\n\n    const-string v0, "yyuser_v3.dat"\n\n    invoke-direct {p0, v0}, Lcom/yy/sdk/config/SDKUserData;->checkDeleteFile(Ljava/lang/String;)V\n\n    invoke-static {}, Lvideo/like/t7n;->z()V\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    monitor-exit p0\n\n    const-string v0, ""\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->name:Ljava/lang/String;\n\n    const/4 v0, 0x0\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->cookie:[B\n\n    iput p1, p0, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    iput p1, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientTS:I\n\n    const-wide/16 v1, 0x0\n\n    iput-wide v1, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    iput p1, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    invoke-virtual {p0}, Lcom/yy/sdk/config/SDKUserData;->save()V\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    monitor-exit p0\n\n    return-void\n\n    :goto_1\n    :try_start_2\n    monitor-exit p0\n    :try_end_2\n    .catchall {:try_start_2 .. :try_end_2} :catchall_0\n\n    throw p1\n.end method\n\n\n    move-object v1, v2\n\n    goto :goto_1\n\n    :cond_1\n    array-length v1, v1\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    :goto_1\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    const-string v1, ", token="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-object v1, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    if-nez v1, :cond_2\n\n    goto :goto_2\n\n    :cond_2\n    array-length v1, v1\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    :goto_2\n    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    const-string v1, ", loginTS="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n~~~\n\n## Summary\n\nJava source files exported: 3\n