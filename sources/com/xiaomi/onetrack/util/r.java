package com.xiaomi.onetrack.util;

import A.C0594m2;
import A.N2;
import android.text.TextUtils;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f20519a = false;
    public static boolean b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f20520c = false;
    private static final int d = 3000;
    private static final String e = "OneTrack-Api-";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final int f20521f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int f20522g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int f20523h = 2;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int f20524i = 3;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int f20525j = 4;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static boolean f20526k = false;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static boolean f20527l = false;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static boolean f20528m = false;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static boolean f20529n = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        try {
            String strE = com.xiaomi.onetrack.f.a.e();
            String strA = ad.a("debug.onetrack.log");
            boolean z4 = false;
            f20527l = (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA)) ? false : true;
            String strA2 = ad.a("debug.onetrack.upload");
            b = (TextUtils.isEmpty(strA2) || TextUtils.isEmpty(strE) || !TextUtils.equals(strE, strA2)) ? false : true;
            String strA3 = ad.a("debug.onetrack.test");
            if (!TextUtils.isEmpty(strA3) && !TextUtils.isEmpty(strE) && TextUtils.equals(strE, strA3)) {
                z4 = true;
            }
            f20529n = z4;
            b();
            c();
        } catch (Exception e2) {
            C0594m2.m(e2, new StringBuilder("LogUtil static initializer: "), "OneTrackSdk");
        }
        Log.d("OneTrackSdk", "log on: " + f20527l + ", quick upload on: " + b);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void b(String str, String str2) {
        if (f20519a) {
            a(a(str), str2, 0);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void c(String str, String str2) {
        if (f20519a) {
            a(a(str), str2, 1);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(String str, String str2) {
        if (f20519a) {
            a(a(str), str2, 2);
        }
    }

    public static void b(String str, String str2, Throwable th2) {
        if (f20519a) {
            Log.e(a(str), str2, th2);
        }
    }

    public static void c(String str, String str2, Throwable th2) {
        if (f20519a) {
            Log.w(a(str), str2, th2);
        }
    }

    public static void d(String str, String str2, Throwable th2) {
        if (f20519a) {
            Log.i(a(str), str2, th2);
        }
    }

    private static void b() {
        f20519a = f20526k || f20527l;
        Log.d("OneTrackSdk", "updateDebugSwitch sEnable: " + f20519a + " sDebugMode：" + f20526k + " sDebugProperty：" + f20527l);
    }

    private static void c() {
        f20520c = f20528m || f20529n;
        Log.d("OneTrackSdk", "updateTestSwitch sTestEnable: " + f20520c + " sTestMode：" + f20528m + " sTestProperty：" + f20529n);
    }

    public static void b(boolean z4) {
        f20528m = z4;
        c();
    }

    public static void a(String str, String str2) {
        if (f20519a) {
            a(a(str), str2, 3);
        }
    }

    public static void a(String str, String str2, Throwable th2) {
        if (f20519a) {
            Log.d(a(str), str2, th2);
        }
    }

    private static void a(String str, String str2, int i10) {
        if (str2 == null) {
            return;
        }
        int i11 = 0;
        while (i11 <= str2.length() / 3000) {
            int i12 = i11 * 3000;
            i11++;
            int iMin = Math.min(str2.length(), i11 * 3000);
            if (i12 < iMin) {
                String strSubstring = str2.substring(i12, iMin);
                if (i10 == 0) {
                    Log.e(str, strSubstring);
                } else if (i10 == 1) {
                    Log.w(str, strSubstring);
                } else if (i10 == 2) {
                    Log.i(str, strSubstring);
                } else if (i10 == 3) {
                    Log.d(str, strSubstring);
                } else if (i10 == 4) {
                    Log.v(str, strSubstring);
                }
            }
        }
    }

    public static String a(String str) {
        return N2.g(e, str);
    }

    public static void a(boolean z4) {
        f20526k = z4;
        b();
    }
}
