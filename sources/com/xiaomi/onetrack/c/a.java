package com.xiaomi.onetrack.c;

import android.os.Handler;
import android.os.HandlerThread;
import android.util.Log;

/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f20035a = "BroadcastExecutor";
    private static String b = "onetrack_broadcast";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static Handler f20036c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void a() {
        if (f20036c == null) {
            synchronized (a.class) {
                try {
                    if (f20036c == null) {
                        Log.d(f20035a, "initIfNeeded : " + Thread.currentThread().getId());
                        HandlerThread handlerThread = new HandlerThread(b);
                        handlerThread.start();
                        f20036c = new Handler(handlerThread.getLooper());
                    }
                } finally {
                }
            }
        }
    }

    public static void a(Runnable runnable) {
        Log.d(f20035a, "BroadcastExecutor : " + Thread.currentThread().getId());
        a();
        f20036c.post(runnable);
    }
}
