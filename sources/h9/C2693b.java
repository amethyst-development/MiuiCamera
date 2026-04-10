package h9;

import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import k9.C2841a;

/* JADX INFO: renamed from: h9.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C2693b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f22387a;
    public static final ScheduledThreadPoolExecutor b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ThreadPoolExecutor f22388c;
    public static int d;
    public static boolean e;

    static {
        Runtime.getRuntime().availableProcessors();
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(128);
        d = Integer.MAX_VALUE;
        e = false;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(16, 32, 10L, timeUnit, linkedBlockingQueue, new ThreadFactoryC2695d("GlobalThread-core", 5));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f22387a = threadPoolExecutor;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(2, new ThreadFactoryC2695d("GlobalThread-delay", 5));
        b = scheduledThreadPoolExecutor;
        scheduledThreadPoolExecutor.setKeepAliveTime(10L, timeUnit);
        scheduledThreadPoolExecutor.allowCoreThreadTimeOut(true);
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(1, 1, 10L, timeUnit, new LinkedBlockingQueue(128), new ThreadFactoryC2695d("GlobalThread-log_upload", 1), new ThreadPoolExecutor.DiscardOldestPolicy());
        threadPoolExecutor2.allowCoreThreadTimeOut(true);
        f22388c = threadPoolExecutor2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static ScheduledFuture a(Runnable runnable, long j10) {
        String str;
        boolean z4 = e;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = b;
        if (z4) {
            if (scheduledThreadPoolExecutor.getQueue().size() <= 128) {
                C2841a.d("GlobalThread", "queue full .error");
                throw new RejectedExecutionException("GlobalThread,queue overflow .error");
            }
            if (runnable != null) {
                return scheduledThreadPoolExecutor.schedule(runnable, j10, TimeUnit.MILLISECONDS);
            }
            str = "runnable null .error";
        } else if (d >= 21) {
            scheduledThreadPoolExecutor.setRemoveOnCancelPolicy(true);
            e = true;
            if (scheduledThreadPoolExecutor.getQueue().size() <= 128) {
            }
        } else {
            str = "non-supported android api:" + d;
        }
        C2841a.d("GlobalThread", str);
        return null;
    }
}
