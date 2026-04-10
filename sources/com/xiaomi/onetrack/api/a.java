package com.xiaomi.onetrack.api;

import A.Q;
import android.content.Context;
import android.content.Intent;
import android.os.Process;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f19720a = "action";
    private static final String b = "AppActiveBroadcastManager";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile a f19721c = null;
    private static final String d = "content://com.miui.analytics.OneTrackProvider/traceId";
    private static final String e = "traceId";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19722f = "pkg";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f19723g = "sign";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f19724j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f19725k = "package";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final String f19726l = "installer";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final String f19727m = "userId";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final String f19728n = "miuiActiveId";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19729o = "miuiActiveTime";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19730p = "activeTime";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19731q = "queryTime";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final Set<String> f19732r = new HashSet(Arrays.asList("com.xiaomi.xmsf", "com.xiaomi.market", "com.miui.packageinstaller"));

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Context f19733h = com.xiaomi.onetrack.f.a.a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final Context f19734i = com.xiaomi.onetrack.f.a.b();

    private a() {
        f19724j = com.xiaomi.onetrack.f.a.e();
    }

    public static void b() {
        if (f19721c == null) {
            synchronized (a.class) {
                try {
                    if (f19721c == null) {
                        f19721c = new a();
                    }
                } finally {
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean f() {
        try {
            int i10 = com.xiaomi.onetrack.f.a.b().getPackageManager().getPackageInfo(bd.f19873a, 0).versionCode;
            if (i10 >= 2023010300) {
                return true;
            }
            com.xiaomi.onetrack.util.r.a(b, "not support getTraceId versionCode: " + i10);
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(b, "isSupportEmptyEvent error:" + th2.getMessage());
        }
        return false;
    }

    public boolean c() {
        return f19732r.contains(com.xiaomi.onetrack.f.a.b().getPackageName());
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static a a() {
        if (f19721c == null) {
            b();
        }
        return f19721c;
    }

    public String a(Intent intent) {
        String str;
        String str2 = "";
        FutureTask futureTask = new FutureTask(new b(this, intent));
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.xiaomi.onetrack.util.j.a(futureTask);
        try {
            str = (String) futureTask.get(5L, TimeUnit.SECONDS);
        } catch (Exception e2) {
            e = e2;
        }
        try {
            if (com.xiaomi.onetrack.util.r.f20519a) {
                com.xiaomi.onetrack.util.r.a(b, "packageName:" + f19724j + " _start ------getTraceId:" + str + "  _tid:" + Process.myTid());
            }
        } catch (Exception e4) {
            e = e4;
            str2 = str;
            Q.h(e, new StringBuilder("getTraceId error: "), b);
            str = str2;
        }
        com.xiaomi.onetrack.util.r.a(b, "packageName:" + f19724j + " _end ------getTraceId:" + str + "  _tid:" + Process.myTid() + " diffTime:" + (System.currentTimeMillis() - jCurrentTimeMillis));
        return str;
    }
}
