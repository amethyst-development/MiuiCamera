package com.xiaomi.onetrack.util;

import android.annotation.TargetApi;
import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface;
import com.market.sdk.utils.Constants$Properties;
import com.xiaomi.onetrack.OneTrack;
import com.xiaomi.onetrack.api.am;
import java.lang.reflect.Method;
import java.util.Locale;
import java.util.TimeZone;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes6.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f20530a = 33;
    public static final int b = 29;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f20531c = 25;
    public static final int d = 24;
    public static final int e = 23;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f20532f = 22;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f20533g = 21;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f20534h = 19;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f20535i = 17;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f20536j = 28;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f20537k = 2;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f20538l = 4;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f20539m = "OsUtil";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static Class f20540n = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static Method f20541o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static Boolean f20542p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f20543q = "";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static Method f20544r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static boolean f20545s = false;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static String f20546t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static boolean f20547u = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static int f20548v = 0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static boolean f20549w = false;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f20550x;

    static {
        try {
            f20544r = Class.forName("android.os.SystemProperties").getMethod("get", String.class);
        } catch (Throwable th2) {
            r.b(f20539m, "sGetProp init failed ex: " + th2.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        if (f20549w) {
            return;
        }
        f20549w = true;
        try {
            f20540n = Class.forName("miui.os.Build");
        } catch (Throwable th2) {
            r.b(f20539m, "sMiuiBuild init failed ex: " + th2.getMessage());
        }
        try {
            Method declaredMethod = Class.forName("android.provider.MiuiSettings$Secure").getDeclaredMethod("isUserExperienceProgramEnable", ContentResolver.class);
            f20541o = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (Throwable th3) {
            r.b(f20539m, "sMiuiUEPMethod init failed ex: " + th3.getMessage());
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b() {
        Boolean bool = f20542p;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (TextUtils.isEmpty(c(Constants$Properties.RO_MIUI_UI_VERSION_CODE))) {
            f20542p = Boolean.FALSE;
        } else {
            f20542p = Boolean.TRUE;
        }
        return f20542p.booleanValue();
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static String c(String str) {
        try {
            Method method = f20544r;
            if (method != null) {
                return String.valueOf(method.invoke(null, str));
            }
        } catch (Throwable th2) {
            r.b(f20539m, "getProp failed ex: " + th2.getMessage());
        }
        return null;
    }

    public static String d() {
        if (!TextUtils.isEmpty(f20550x)) {
            return f20550x;
        }
        Class cls = f20540n;
        if (cls == null) {
            return "";
        }
        try {
            if (((Boolean) cls.getField("IS_ALPHA_BUILD").get(null)).booleanValue()) {
                f20550x = ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
                return ExifInterface.GPS_MEASUREMENT_IN_PROGRESS;
            }
            String str = Build.VERSION.INCREMENTAL;
            boolean zContains = str.contains(".DEV");
            boolean zContains2 = str.contains(".BETA");
            boolean zBooleanValue = ((Boolean) f20540n.getField("IS_DEVELOPMENT_VERSION").get(null)).booleanValue();
            if (((Boolean) f20540n.getField("IS_STABLE_VERSION").get(null)).booleanValue()) {
                f20550x = ExifInterface.LATITUDE_SOUTH;
                return ExifInterface.LATITUDE_SOUTH;
            }
            if (zBooleanValue && zContains2) {
                f20550x = am.f19820a;
                return am.f19820a;
            }
            if (zBooleanValue && zContains) {
                f20550x = "X";
                return "X";
            }
            if (!zBooleanValue) {
                return "";
            }
            f20550x = "D";
            return "D";
        } catch (Exception e2) {
            Log.e(r.a(f20539m), "getRomBuildCode failed: " + e2.getMessage());
            return "";
        }
    }

    public static String e() {
        return Build.VERSION.INCREMENTAL;
    }

    public static String f() {
        return ad.a("ro.mi.os.version.incremental", "");
    }

    public static String g() {
        return Build.VERSION.RELEASE;
    }

    public static int h() {
        Integer num;
        Throwable th2;
        try {
            Method declaredMethod = Class.forName("android.os.UserHandle").getDeclaredMethod("getUserId", Integer.TYPE);
            declaredMethod.setAccessible(true);
            int iMyUid = Process.myUid();
            num = (Integer) declaredMethod.invoke(null, Integer.valueOf(iMyUid));
            try {
                r.a(f20539m, String.format("getUserId, uid:%d, userId:%d", Integer.valueOf(iMyUid), num));
            } catch (Throwable th3) {
                th2 = th3;
                Log.e(r.a(f20539m), "getUserId exception: " + th2.getMessage());
            }
        } catch (Throwable th4) {
            num = null;
            th2 = th4;
        }
        if (num == null) {
            num = 0;
        }
        return num.intValue();
    }

    @TargetApi(17)
    public static boolean i() {
        try {
            if (OneTrack.getForceDeviceProvisioned()) {
                r.c(f20539m, "force setting device provisioned, don't read the system real attribute value");
                return true;
            }
            boolean z4 = Settings.Global.getInt(com.xiaomi.onetrack.f.a.b().getContentResolver(), "device_provisioned", 0) != 0;
            if (!z4) {
                r.c(f20539m, "Provisioned: " + z4);
            }
            return z4;
        } catch (Throwable th2) {
            r.b(f20539m, "isDeviceProvisioned exception：" + th2.getMessage());
            return true;
        }
    }

    public static boolean j() {
        Class cls = f20540n;
        if (cls != null) {
            try {
                return ((Boolean) cls.getField("IS_INTERNATIONAL_BUILD").get(null)).booleanValue();
            } catch (Throwable unused) {
            }
        }
        if (TextUtils.isEmpty(o())) {
            return false;
        }
        return !TextUtils.equals("CN", r0.toUpperCase());
    }

    public static boolean k() {
        if (b() && !f20547u) {
            return j();
        }
        String strO = f20546t;
        if (TextUtils.isEmpty(strO)) {
            strO = o();
        }
        return (TextUtils.isEmpty(strO) || TextUtils.equals(strO, "CN")) ? false : true;
    }

    public static String l() {
        String strO = ((!b() || f20547u) && !TextUtils.isEmpty(f20546t)) ? f20546t : o();
        return ab.b(strO) ? strO.toUpperCase() : strO;
    }

    public static String m() {
        String strO = o();
        return ab.b(strO) ? strO.toUpperCase() : strO;
    }

    public static String n() {
        String strL = l();
        if (ab.b(strL)) {
            if ("IN".equalsIgnoreCase(strL)) {
                return "in";
            }
            if (a.f20370n.contains(strL.toUpperCase())) {
                return "eu";
            }
            r.a(f20539m, "current region：" + strL + "，no match ,select default sg");
        }
        return "sg";
    }

    private static String o() {
        try {
            String strA = ad.a("ro.miui.region", "");
            if (TextUtils.isEmpty(strA)) {
                strA = ad.a("ro.product.locale.region", "");
            }
            if (TextUtils.isEmpty(strA)) {
                Object objInvoke = Class.forName("android.os.LocaleList").getMethod("getDefault", null).invoke(null, null);
                Object objInvoke2 = objInvoke.getClass().getMethod("size", null).invoke(objInvoke, null);
                if ((objInvoke2 instanceof Integer) && ((Integer) objInvoke2).intValue() > 0) {
                    Object objInvoke3 = objInvoke.getClass().getMethod("get", Integer.TYPE).invoke(objInvoke, 0);
                    Object objInvoke4 = objInvoke3.getClass().getMethod("getCountry", null).invoke(objInvoke3, null);
                    if (objInvoke4 instanceof String) {
                        strA = (String) objInvoke4;
                    }
                }
            }
            if (TextUtils.isEmpty(strA)) {
                strA = Locale.getDefault().getCountry();
            }
            if (!TextUtils.isEmpty(strA)) {
                return strA.trim();
            }
        } catch (Throwable th2) {
            r.b(f20539m, "getRegion Exception: " + th2.getMessage());
        }
        return "";
    }

    public static String c() {
        return a(TimeZone.getDefault().getOffset(System.currentTimeMillis()));
    }

    public static boolean b(String str) {
        if (!ab.b(str)) {
            str = l();
        }
        return a.f20371o.contains(str.toUpperCase());
    }

    public static String a(int i10) {
        char c6;
        try {
            int i11 = i10 / 60000;
            if (i11 < 0) {
                i11 = -i11;
                c6 = NameUtil.HYPHEN;
            } else {
                c6 = '+';
            }
            StringBuilder sb2 = new StringBuilder(9);
            sb2.append("GMT");
            sb2.append(c6);
            a(sb2, i11 / 60);
            sb2.append(NameUtil.COLON);
            a(sb2, i11 % 60);
            return sb2.toString();
        } catch (Exception unused) {
            return "";
        }
    }

    private static void a(StringBuilder sb2, int i10) {
        String string = Integer.toString(i10);
        for (int i11 = 0; i11 < 2 - string.length(); i11++) {
            sb2.append('0');
        }
        sb2.append(string);
    }

    public static boolean a(Context context) {
        if (f20541o == null) {
            try {
                if (b()) {
                    int i10 = Settings.Secure.getInt(context.getContentResolver(), "upload_log_pref", -1);
                    r.a(f20539m, "isUserExperiencePlanEnabled upload_log_value: " + i10);
                    if (i10 != 1 && i10 == 0) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th2) {
                r.a(f20539m, "Settings failed: " + th2.toString());
            }
        }
        try {
            return ((Boolean) f20541o.invoke(null, context.getContentResolver())).booleanValue();
        } catch (Throwable th3) {
            Log.d(f20539m, "isUserExperiencePlanEnabled failed: " + th3.getMessage());
            return true;
        }
    }

    public static boolean a(String str) {
        if (!OneTrack.isDisable() && !OneTrack.isUseSystemNetTrafficOnly()) {
            if (!i()) {
                r.c(str, "should not access network or location, not provisioned");
                return true;
            }
            if (com.xiaomi.onetrack.c.j.b()) {
                return false;
            }
            r.c(str, "should not access network or location, cta");
            return true;
        }
        r.c(str, "should not access network or location, cta");
        return true;
    }

    public static void a(boolean z4, String str, OneTrack.Mode mode) {
        int i10;
        if (mode == OneTrack.Mode.APP) {
            i10 = 3;
        } else if (mode == OneTrack.Mode.PLUGIN) {
            i10 = 2;
        } else {
            i10 = mode == OneTrack.Mode.SDK ? 1 : 0;
        }
        if (f20548v <= i10) {
            f20545s = z4;
            f20546t = str;
            f20548v = i10;
        }
    }

    public static void a(boolean z4) {
        f20547u = z4;
    }
}
