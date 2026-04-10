package com.xiaomi.onetrack.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import android.provider.Settings;
import android.text.TextUtils;
import com.xiaomi.onetrack.api.al;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceUtil {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final int f20339a = 15;
    static final int b = 6;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f20340c = "DeviceUtil";
    private static final String d = "MI_BOX";
    private static final String e = "MI_TVBOX";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f20341f = "MI_PROJECTOR";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f20342g = "MI_TV";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final String f20343h = "MI_PAD";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f20344i = "MI_WIFI_SPEAKER";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final String f20345j = "MI_PHONE";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f20346k = "OTHER";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f20347l = "";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int f20348m = 15;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Method f20349n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static String f20350o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f20351p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static volatile boolean f20352q = false;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final String f20353r = "0000000000000000";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f20354s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static Boolean f20355t;

    public static class a {
        private a() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static String b() {
            try {
                Class<?> cls = Class.forName("mitv.common.ConfigurationManager");
                int i10 = Integer.parseInt(String.valueOf(cls.getMethod("getProductCategory", null).invoke(cls.getMethod("getInstance", null).invoke(cls, null), null)));
                Class<?> cls2 = Class.forName("mitv.tv.TvContext");
                return i10 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MITV"))) ? DeviceUtil.f20342g : i10 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MIBOX"))) ? DeviceUtil.d : i10 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MITVBOX"))) ? DeviceUtil.e : i10 == Integer.parseInt(String.valueOf(a(cls2, "PRODUCT_CATEGORY_MIPROJECTOR"))) ? DeviceUtil.f20341f : "";
            } catch (Throwable th2) {
                r.c(DeviceUtil.f20340c, "getMiTvProductCategory exception: " + th2.getMessage());
                return "";
            }
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        private static <T> T a(Class<?> cls, String str) {
            try {
                Field declaredField = cls.getDeclaredField(str);
                declaredField.setAccessible(true);
                return (T) declaredField.get(null);
            } catch (Throwable th2) {
                r.c(DeviceUtil.f20340c, "getStaticVariableValue exception: " + th2.getMessage());
                return null;
            }
        }
    }

    static {
        try {
            f20349n = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
        } catch (Throwable th2) {
            r.b(f20340c, "sGetProp init failed ex: " + th2.getMessage());
        }
        f20355t = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String a(Context context) {
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String b(Context context) {
        if (!TextUtils.isEmpty(f20350o)) {
            return f20350o;
        }
        if (GAIDClient.b(context)) {
            return "";
        }
        String strA = GAIDClient.a(context);
        if (TextUtils.isEmpty(strA)) {
            return "";
        }
        f20350o = strA;
        return strA;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static List<String> c(Context context) {
        return null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String d(Context context) {
        return "";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String e(Context context) {
        return com.xiaomi.onetrack.util.oaid.a.a().a(context);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean f() {
        return com.xiaomi.onetrack.util.oaid.a.a().c();
    }

    public static boolean g() {
        if (f20355t == null) {
            String strB = b();
            if (ab.b(strB)) {
                String upperCase = strB.toUpperCase();
                if (upperCase.contains("MITV") || upperCase.contains("MIBOX") || upperCase.contains("PROJECTOR")) {
                    Boolean bool = Boolean.TRUE;
                    f20355t = bool;
                    return bool.booleanValue();
                }
            }
            f20355t = Boolean.FALSE;
        }
        return f20355t.booleanValue();
    }

    public static String h() {
        if (!TextUtils.isEmpty(f20354s)) {
            return f20354s;
        }
        String strB = a.b();
        f20354s = strB;
        if (!TextUtils.isEmpty(strB)) {
            return f20354s;
        }
        if (i()) {
            f20354s = f20343h;
            return f20343h;
        }
        if (j()) {
            f20354s = f20344i;
            return f20344i;
        }
        if (s.b()) {
            f20354s = f20345j;
            return f20345j;
        }
        f20354s = f20346k;
        return f20346k;
    }

    private static boolean i() {
        try {
            return ((Boolean) Class.forName("miui.os.Build").getField("IS_TABLET").get(null)).booleanValue();
        } catch (Throwable th2) {
            r.c(f20340c, "get IS_TABLET from miui.os.Build exception: " + th2.getMessage());
            try {
                return l.a("is_pad", false);
            } catch (Throwable th3) {
                r.c(f20340c, "get is_pad from FeatureParser exception: " + th3.getMessage());
                return false;
            }
        }
    }

    private static boolean j() {
        String strA = ad.a("ro.product.brand");
        return !TextUtils.isEmpty(strA) && strA.contains("XiaoAiTongXue");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void a() {
        f20350o = null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String c() {
        return a("ro.product.marketname");
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String d() {
        return Build.MANUFACTURER;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void e() {
        com.xiaomi.onetrack.util.oaid.a.a().b();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static String f(Context context) {
        try {
            if (ab.b(f20351p)) {
                return f20351p;
            }
            String string = Settings.System.getString(context.getContentResolver(), al.f19765D);
            if (!ab.b(string) || f20353r.equals(string)) {
                return "";
            }
            f20351p = string;
            return string;
        } catch (Throwable th2) {
            r.b(f20340c, "getandroid d throwable:" + th2.getMessage());
            return "";
        }
    }

    private static String a(String str) {
        try {
            Method method = f20349n;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Throwable th2) {
            r.a(f20340c, "getProp failed ex: " + th2.getMessage());
        }
        return null;
    }

    public static String b() {
        return Build.MODEL;
    }

    public static class GAIDClient {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final String f20356a = "GAIDClient";

        public static final class AdvertisingConnection implements ServiceConnection {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private static final int f20357a = 30000;
            private boolean b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private IBinder f20358c;

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            private AdvertisingConnection() {
                this.b = false;
            }

            public IBinder a() throws InterruptedException {
                IBinder iBinder = this.f20358c;
                if (iBinder != null) {
                    return iBinder;
                }
                if (iBinder == null && !this.b) {
                    synchronized (this) {
                        try {
                            wait(30000L);
                            if (this.f20358c == null) {
                                throw new InterruptedException("Not connect or connect timeout to google play service");
                            }
                        } finally {
                        }
                    }
                }
                return this.f20358c;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                synchronized (this) {
                    this.f20358c = iBinder;
                    notifyAll();
                }
            }

            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                this.b = true;
                this.f20358c = null;
            }
        }

        private GAIDClient() {
        }

        public static String a(Context context) {
            if (!c(context)) {
                r.a(f20356a, "Google play service is not available");
                return "";
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                if (context.bindService(intent, advertisingConnection, 1)) {
                    return new a(advertisingConnection.a()).a();
                }
            } finally {
                try {
                } finally {
                }
            }
            return "";
        }

        public static boolean b(Context context) {
            if (!c(context)) {
                r.a(f20356a, "Google play service is not available");
                return false;
            }
            AdvertisingConnection advertisingConnection = new AdvertisingConnection();
            try {
                Intent intent = new Intent("com.google.android.gms.ads.identifier.service.START");
                intent.setPackage("com.google.android.gms");
                if (context.bindService(intent, advertisingConnection, 1)) {
                    return new a(advertisingConnection.a()).a(true);
                }
            } finally {
                try {
                } finally {
                }
            }
            return false;
        }

        private static boolean c(Context context) {
            try {
                context.getPackageManager().getPackageInfo("com.android.vending", 16384);
                return true;
            } catch (PackageManager.NameNotFoundException unused) {
                return false;
            }
        }

        public static final class a implements IInterface {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private IBinder f20359a;

            public a(IBinder iBinder) {
                this.f20359a = iBinder;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            public String a() throws RemoteException {
                if (this.f20359a == null) {
                    return "";
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    this.f20359a.transact(1, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readString();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f20359a;
            }

            public boolean a(boolean z4) throws RemoteException {
                if (this.f20359a == null) {
                    return false;
                }
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("com.google.android.gms.ads.identifier.internal.IAdvertisingIdService");
                    parcelObtain.writeInt(z4 ? 1 : 0);
                    this.f20359a.transact(2, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                    return parcelObtain2.readInt() != 0;
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }
    }
}
