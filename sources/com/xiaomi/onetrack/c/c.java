package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20059a = "DbExecutor";
    private static String b = "onetrack_db";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f20060c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static void a() {
        if (f20060c == null) {
            synchronized (c.class) {
                try {
                    if (f20060c == null) {
                        HandlerThread handlerThread = new HandlerThread(b);
                        handlerThread.start();
                        f20060c = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        try {
            a();
            f20060c.post(runnable);
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(f20059a, th2.getMessage());
        }
    }

    public static void a(Runnable runnable, long j10) {
        try {
            a();
            f20060c.postDelayed(runnable, j10);
        } catch (Throwable th2) {
            com.xiaomi.onetrack.util.r.b(f20059a, th2.getMessage());
        }
    }
}
