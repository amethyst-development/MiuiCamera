package com.xiaomi.onetrack.a.a;

import android.os.Handler;
import android.os.HandlerThread;
import com.xiaomi.onetrack.util.r;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f19702a = "AdMonitorDbExecutor";
    private static String b = "onetrack_ad_monitor_db";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f19703c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void a() {
        if (f19703c == null) {
            synchronized (a.class) {
                try {
                    if (f19703c == null) {
                        HandlerThread handlerThread = new HandlerThread(b);
                        handlerThread.start();
                        f19703c = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        a();
        f19703c.post(runnable);
    }

    public static void a(Runnable runnable, long j10) {
        try {
            a();
            f19703c.postDelayed(runnable, j10);
        } catch (Throwable th2) {
            r.b(f19702a, th2.getMessage());
        }
    }
}
