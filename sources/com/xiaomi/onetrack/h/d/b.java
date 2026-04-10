package com.xiaomi.onetrack.h.d;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20315a = "OTMonitorExecutor";
    private static String b = "ot_monitor_executor";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f20316c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void a() {
        if (f20316c == null) {
            synchronized (b.class) {
                try {
                    if (f20316c == null) {
                        HandlerThread handlerThread = new HandlerThread(b);
                        handlerThread.start();
                        f20316c = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        try {
            a();
            f20316c.post(runnable);
        } catch (Exception e) {
            Log.e(f20315a, "execute failed,", e);
        }
    }

    public static void a(String str, String str2, String str3, String str4, int i10) {
        if (com.xiaomi.onetrack.h.a.a.a().a(str, str2)) {
            a(new c(str, str3, str4, i10, str2));
        }
    }
}
