package q7;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes3.dex */
public final class i implements ThreadFactory {
    public static final AtomicInteger e = new AtomicInteger(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ThreadGroup f27640a;
    public final AtomicInteger b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27641c;
    public final int d;

    public i() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f27640a = securityManager != null ? securityManager.getThreadGroup() : Thread.currentThread().getThreadGroup();
        this.f27641c = "Po" + e.getAndIncrement() + "-ServiceProxy-";
        this.d = 5;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f27640a, runnable, this.f27641c + this.b.getAndIncrement(), 0L);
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
