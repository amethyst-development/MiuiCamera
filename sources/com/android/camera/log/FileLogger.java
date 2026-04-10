package com.android.camera.log;

import Sc.h;
import Th.a;
import Ti.b;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import ce.m;
import com.android.camera.log.FileLogger;
import com.google.android.exoplayer2.drm.f;
import com.xiaomi.continuity.channel.e;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import miuix.util.Log$Facade;
import r3.RejectedExecutionHandlerC3220e;
import r3.ThreadFactoryC3219d;

/* JADX INFO: loaded from: classes2.dex */
public class FileLogger {
    private static final String BASE_FORMAT_TAG;
    private static final String TAG = "FileLogger";
    private static final ExecutorService mExecutor;
    private static Log$Facade mLogger;
    private static final ThreadFactory sThreadFactory;

    static {
        ThreadFactoryC3219d threadFactoryC3219d = new ThreadFactoryC3219d();
        sThreadFactory = threadFactoryC3219d;
        mExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.SECONDS, new LinkedBlockingQueue(), threadFactoryC3219d, new RejectedExecutionHandlerC3220e());
        BASE_FORMAT_TAG = "[" + Process.myPid() + "-";
    }

    private FileLogger() {
    }

    private static String getFinalMsg(String str, Throwable th2) {
        return (!TextUtils.isEmpty(str) || th2 == null) ? str : th2.getMessage();
    }

    public static void init(Context context) {
        if (b.f8725a == null) {
            synchronized (b.class) {
                try {
                    if (b.f8725a == null) {
                        b.f8725a = new b(context);
                    }
                } finally {
                }
            }
        }
        mLogger = b.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    private static boolean isIllegal(String str) {
        return mLogger == null || TextUtils.isEmpty(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$c$2(String str, int i10, String str2) {
        mLogger.a(a.f8715a, wrapTag(str, i10), str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$d$5(String str, int i10, String str2) {
        mLogger.a(a.b, wrapTag(str, i10), str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$d$6(String str, int i10, String str2, Throwable th2) {
        mLogger.a(a.b, wrapTag(str, i10), str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$e$12(String str, int i10, String str2) {
        mLogger.a(a.d, wrapTag(str, i10), str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$e$13(String str, int i10, String str2, Throwable th2) {
        mLogger.a(a.d, wrapTag(str, i10), str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$i$7(String str, int i10, String str2) {
        mLogger.a(a.b, wrapTag(str, i10), str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$i$8(String str, int i10, String str2, Throwable th2) {
        mLogger.a(a.b, wrapTag(str, i10), str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Thread lambda$static$0(Runnable runnable) {
        Thread thread = new Thread(runnable, "file-logger");
        thread.setPriority(1);
        return thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$static$1(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        Log.w(TAG, "rejectedExecution " + runnable, new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$v$3(String str, int i10, String str2) {
        mLogger.a(a.b, wrapTag(str, i10), str2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$v$4(String str, int i10, String str2, Throwable th2) {
        mLogger.a(a.b, wrapTag(str, i10), str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$w$10(String str, int i10, String str2, Throwable th2) {
        mLogger.a(a.f8716c, wrapTag(str, i10), str2, th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$w$11(String str, int i10, Throwable th2) {
        mLogger.a(a.f8716c, wrapTag(str, i10), "", th2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void lambda$w$9(String str, int i10, String str2) {
        mLogger.a(a.f8716c, wrapTag(str, i10), str2, null);
    }

    public static void log(int i10, String str, String str2) {
        if (isIllegal(str2)) {
        }
        switch (i10) {
            case 2:
                v(str, str2);
                break;
            case 3:
                d(str, str2);
                break;
            case 4:
                i(str, str2);
                break;
            case 5:
                w(str, str2);
                break;
            case 6:
            case 7:
                e(str, str2);
                break;
            default:
                i(str, str2);
                break;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void v(final String str, final String str2) {
        if (isIllegal(str2)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.c
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$v$3(str, iMyTid, str2);
            }
        });
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void w(final String str, final String str2) {
        if (isIllegal(str2)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.a
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$w$9(str, iMyTid, str2);
            }
        });
    }

    private static String wrapTag(String str, int i10) {
        return BASE_FORMAT_TAG + i10 + "] - " + str;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void c(String str, String str2) {
        if (isIllegal(str2)) {
            return;
        }
        mExecutor.execute(new e(str, Process.myTid(), str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void d(String str, String str2) {
        if (isIllegal(str2)) {
            return;
        }
        mExecutor.execute(new com.google.android.exoplayer2.util.a(str, Process.myTid(), 2, str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void e(String str, String str2) {
        if (isIllegal(str2)) {
            return;
        }
        mExecutor.execute(new m(str, Process.myTid(), 1, str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void i(String str, String str2) {
        if (isIllegal(str2)) {
            return;
        }
        mExecutor.execute(new h(str, Process.myTid(), 2, str2));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    private static boolean isIllegal(Throwable th2) {
        return mLogger == null || th2 == null;
    }

    private static boolean isIllegal(String str, Throwable th2) {
        return mLogger == null || (TextUtils.isEmpty(str) && th2 == null);
    }

    public static void v(final String str, final String str2, final Throwable th2) {
        if (isIllegal(str2)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.i
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$v$4(str, iMyTid, str2, th2);
            }
        });
    }

    public static void w(String str, String str2, Object... objArr) {
        w(str, String.format(str2, objArr));
    }

    public static void d(String str, String str2, Object... objArr) {
        d(str, String.format(str2, objArr));
    }

    public static void e(String str, String str2, Object... objArr) {
        e(str, String.format(str2, objArr));
    }

    public static void i(final String str, String str2, final Throwable th2) {
        if (isIllegal(str2, th2)) {
            return;
        }
        final String finalMsg = getFinalMsg(str2, th2);
        if (TextUtils.isEmpty(finalMsg)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.b
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$i$8(str, iMyTid, finalMsg, th2);
            }
        });
    }

    public static void w(final String str, String str2, final Throwable th2) {
        if (isIllegal(str2, th2)) {
            return;
        }
        final String finalMsg = getFinalMsg(str2, th2);
        if (TextUtils.isEmpty(finalMsg)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.h
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$w$10(str, iMyTid, finalMsg, th2);
            }
        });
    }

    public static void d(final String str, String str2, final Throwable th2) {
        if (isIllegal(str2, th2)) {
            return;
        }
        final String finalMsg = getFinalMsg(str2, th2);
        if (TextUtils.isEmpty(finalMsg)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.g
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$d$6(str, iMyTid, finalMsg, th2);
            }
        });
    }

    public static void e(final String str, String str2, final Throwable th2) {
        if (isIllegal(str2, th2)) {
            return;
        }
        final String finalMsg = getFinalMsg(str2, th2);
        if (TextUtils.isEmpty(finalMsg)) {
            return;
        }
        final int iMyTid = Process.myTid();
        mExecutor.execute(new Runnable() { // from class: r3.f
            @Override // java.lang.Runnable
            public final void run() {
                FileLogger.lambda$e$13(str, iMyTid, finalMsg, th2);
            }
        });
    }

    public static void w(String str, Throwable th2) {
        if (isIllegal(th2)) {
            return;
        }
        mExecutor.execute(new f(str, Process.myTid(), th2));
    }
}
