package A;

import android.annotation.SuppressLint;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: A.i3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ThreadUsage"})
public final class ThreadFactoryC0575i3 implements ThreadFactory {
    public static final AtomicInteger e = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadGroup f319a;
    public final AtomicInteger b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f320c;
    public final int d;

    public ThreadFactoryC0575i3(String str, int i10) {
        SecurityManager securityManager = System.getSecurityManager();
        this.f319a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        StringBuilder sbI = N.i("CAM-", str, "-");
        sbI.append(e.getAndIncrement());
        sbI.append("-thread-");
        this.f320c = sbI.toString();
        this.d = i10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f319a, runnable, this.f320c + this.b.getAndIncrement(), 0L);
        if (thread.isDaemon()) {
            thread.setDaemon(false);
        }
        int priority = thread.getPriority();
        int i10 = this.d;
        if (priority != i10) {
            thread.setPriority(i10);
        }
        return thread;
    }
}
