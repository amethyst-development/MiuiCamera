package com.xiaomi.onetrack.f;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import com.xiaomi.onetrack.util.k;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Context f20175a = null;
    private static Context b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f20176c = 0;
    private static String d = null;
    private static String e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static long f20177f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static volatile boolean f20178g = false;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a(Context context) {
        if (f20178g) {
            return;
        }
        synchronized (a.class) {
            try {
                if (f20178g) {
                    return;
                }
                f20175a = context;
                try {
                    PackageInfo packageInfo = context.getPackageManager().getPackageInfo(f20175a.getPackageName(), 0);
                    f20176c = packageInfo.versionCode;
                    d = packageInfo.versionName;
                    f20177f = packageInfo.lastUpdateTime;
                    e = f20175a.getPackageName();
                } catch (PackageManager.NameNotFoundException e2) {
                    e2.printStackTrace();
                }
                f20178g = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static boolean b(Context context, String str) {
        PackageInfo packageInfoA = a(context, str, 0);
        return (packageInfoA == null || packageInfoA.applicationInfo == null) ? false : true;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static String c(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        try {
            return packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException e2) {
            e2.printStackTrace();
            return "";
        }
    }

    public static int d() {
        return f20176c;
    }

    public static String e() {
        return e;
    }

    public static long f() {
        return f20177f;
    }

    public static Context b() {
        return f20175a;
    }

    public static String c() {
        return d;
    }

    public static boolean a(ApplicationInfo applicationInfo) {
        return (applicationInfo.flags & 1) != 0;
    }

    public static boolean a(Context context, String str) {
        try {
            return a(a(context, str, 0).applicationInfo);
        } catch (Exception unused) {
            return false;
        }
    }

    public static PackageInfo a(Context context, String str, int i10) {
        try {
            return context.getPackageManager().getPackageInfo(str, i10);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static Context a() {
        if (k.d(f20175a)) {
            Context context = b;
            if (context != null) {
                return context;
            }
            synchronized (a.class) {
                try {
                    if (b == null) {
                        b = k.a(f20175a);
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return b;
        }
        return f20175a;
    }
}
