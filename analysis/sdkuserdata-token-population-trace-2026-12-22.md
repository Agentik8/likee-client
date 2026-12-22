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
\n~~~\n\n## Smali writes to SDKUserData.token\n\n### smali_classes3/video/like/jm0.smali\n~~~smali\n\n    goto :goto_1\n\n    :cond_1\n    :goto_0\n    const/4 v0, 0x1\n\n    :goto_1\n    if-eqz v0, :cond_2\n\n    iget-object p0, p0, Lvideo/like/jm0;->y:Lvideo/like/hbs;\n\n    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iget-object v2, p1, Lvideo/like/c3j;->v:[B\n\n    iput-object v2, v1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    invoke-virtual {p0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object p0\n\n    invoke-virtual {p0}, Lcom/yy/sdk/config/SDKUserData;->save()V\n\n    :cond_2\n    if-eqz p2, :cond_4\n\n    if-eqz v0, :cond_3\n\n    :try_start_0\n    invoke-interface {p2}, Lvideo/like/o7b;->w()V\n\n    goto :goto_2\n\n    :cond_3\n\n~~~\n\n### smali_classes3/video/like/hbs.smali\n~~~smali\n\n    throw v1\n\n    :cond_4\n    new-instance v1, Ljava/lang/IllegalArgumentException;\n\n    const-string v2, "value length should be even."\n\n    invoke-direct {v1, v2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V\n\n    throw v1\n.end method\n\n.method public final Cf()[B\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;\n\n    iget-object v0, v0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-object v0\n.end method\n\n.method public final D()I\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/hbs;->y:Lcom/yy/sdk/config/SDKUserData;\n\n    iget v1, v0, Lcom/yy/sdk/config/SDKUserData;->uid:I\n\n    iget v0, v0, Lcom/yy/sdk/config/SDKUserData;->visitorUid:I\n\n    if-eqz v1, :cond_0\n\n    return v1\n\n    :cond_0\n\n~~~\n\n### smali_classes3/video/like/pl3.smali\n~~~smali\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-byte p1, v0, Lcom/yy/sdk/config/SDKUserData;->status:B\n\n    return-void\n.end method\n\n.method public final D([B)V\n    .locals 1\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v0\n\n    iput-object p1, v0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method public final E([B)V\n    .locals 2\n\n    iget-object v0, p0, Lvideo/like/pl3;->z:Lvideo/like/hbs;\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->X()Lcom/yy/sdk/config/SDKUserData;\n\n    move-result-object v1\n\n    iput-object p1, v1, Lcom/yy/sdk/config/SDKUserData;->visitorCookie:[B\n\n    invoke-virtual {v0}, Lvideo/like/hbs;->Z1()Z\n\n    move-result v0\n\n~~~\n\n### smali_classes3/com/yy/sdk/config/SDKUserData.smali\n~~~smali\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->appId:I\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iget-object v0, p1, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iget-boolean v0, p1, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iput-boolean v0, p0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iget-object p1, p1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    iput-object p1, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method private generateCookieSaveData()[B\n    .locals 5\n    .annotation build Landroidx/annotation/Nullable;\n    .end annotation\n\n    const/4 v0, 0x0\n\n    :try_start_0\n    new-instance v1, Ljava/io/ByteArrayOutputStream;\n\n    const/16 v2, 0xf0\n\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iget v0, p1, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iget-object v0, p1, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iget-boolean v0, p1, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iput-boolean v0, p0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iget-object p1, p1, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    iput-object p1, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    return-void\n.end method\n\n.method private generateCookieSaveData()[B\n    .locals 5\n    .annotation build Landroidx/annotation/Nullable;\n    .end annotation\n\n    const/4 v0, 0x0\n\n    :try_start_0\n    new-instance v1, Ljava/io/ByteArrayOutputStream;\n\n    const/16 v2, 0xf0\n\n    invoke-direct {v1, v2}, Ljava/io/ByteArrayOutputStream;-><init>(I)V\n\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientTS:I\n\n    const-wide/16 v3, 0x0\n\n    iput-wide v3, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    iput v1, p0, Lcom/yy/sdk/config/SDKUserData;->appId:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput v0, p0, Lcom/yy/sdk/config/SDKUserData;->shortId:I\n\n    iput-object v2, p0, Lcom/yy/sdk/config/SDKUserData;->extInfo:Ljava/lang/String;\n\n    iput-boolean v0, p0, Lcom/yy/sdk/config/SDKUserData;->mIsPending:Z\n\n    iput-object v2, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    const-string v0, "yyuser.dat"\n\n    invoke-direct {p0, v0}, Lcom/yy/sdk/config/SDKUserData;->checkDeleteFile(Ljava/lang/String;)V\n\n    const-string v0, "yyuser.dup.dat"\n\n    invoke-direct {p0, v0}, Lcom/yy/sdk/config/SDKUserData;->checkDeleteFile(Ljava/lang/String;)V\n\n    const-string v0, "yyuser_v3.dat"\n\n    invoke-direct {p0, v0}, Lcom/yy/sdk/config/SDKUserData;->checkDeleteFile(Ljava/lang/String;)V\n\n    invoke-static {}, Lvideo/like/t7n;->z()V\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    monitor-exit p0\n\n    const-string v0, ""\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->name:Ljava/lang/String;\n\n    const/4 v0, 0x0\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->cookie:[B\n\n    iput p1, p0, Lcom/yy/sdk/config/SDKUserData;->loginTS:I\n\n    iput p1, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientTS:I\n\n    const-wide/16 v1, 0x0\n\n    iput-wide v1, p0, Lcom/yy/sdk/config/SDKUserData;->loginClientElapsedMillies:J\n\n    iput p1, p0, Lcom/yy/sdk/config/SDKUserData;->clientIp:I\n\n    iput-object v0, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    invoke-virtual {p0}, Lcom/yy/sdk/config/SDKUserData;->save()V\n    :try_end_1\n    .catchall {:try_start_1 .. :try_end_1} :catchall_0\n\n    monitor-exit p0\n\n    return-void\n\n    :goto_1\n    :try_start_2\n    monitor-exit p0\n    :try_end_2\n    .catchall {:try_start_2 .. :try_end_2} :catchall_0\n\n    throw p1\n.end method\n\n\n    move-object v1, v2\n\n    goto :goto_1\n\n    :cond_1\n    array-length v1, v1\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v1\n\n    :goto_1\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    const-string v1, ", token="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n    iget-object v1, p0, Lcom/yy/sdk/config/SDKUserData;->token:[B\n\n    if-nez v1, :cond_2\n\n    goto :goto_2\n\n    :cond_2\n    array-length v1, v1\n\n    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;\n\n    move-result-object v2\n\n    :goto_2\n    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;\n\n    const-string v1, ", loginTS="\n\n    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;\n\n~~~\n\n## Summary\n\nJava source files exported: 1\n