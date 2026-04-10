package aj;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: aj.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
public final class ThreadFactoryC1206a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f10922a = new AtomicInteger(1);
    public final String b;

    public ThreadFactoryC1206a(String str) {
        this.b = str;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Thread thread = new Thread(runnable, String.format(this.b, Integer.valueOf(this.f10922a.getAndIncrement())));
        thread.setDaemon(true);
        return thread;
    }
}
