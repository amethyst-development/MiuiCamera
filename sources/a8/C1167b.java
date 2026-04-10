package a8;

import android.os.Process;
import androidx.annotation.RestrictTo;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: a8.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY})
public final class C1167b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadPoolExecutor f10772a;

    /* JADX INFO: renamed from: a8.b$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final ThreadFactoryC0163a f10773a = new ThreadFactoryC0163a();

        /* JADX INFO: renamed from: a8.b$a$a, reason: collision with other inner class name */
        public static final class ThreadFactoryC0163a implements ThreadFactory {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final AtomicInteger f10774a = new AtomicInteger();

            /* JADX INFO: renamed from: a8.b$a$a$a, reason: collision with other inner class name */
            public static final class C0164a extends Thread {
                @Override // java.lang.Thread, java.lang.Runnable
                public final void run() {
                    Process.setThreadPriority(9);
                    super.run();
                }
            }

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return new C0164a(runnable, "dynamic-string-" + this.f10774a.getAndIncrement());
            }
        }
    }

    static {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 4, 30000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), a.f10773a);
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        f10772a = threadPoolExecutor;
    }
}
