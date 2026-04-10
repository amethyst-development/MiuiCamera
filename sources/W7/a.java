package W7;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class a implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicInteger f9844a = new AtomicInteger();

    /* JADX INFO: renamed from: W7.a$a, reason: collision with other inner class name */
    public static final class C0127a extends Thread {
        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(10);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable r10) {
        l.f(r10, "r");
        return new C0127a(r10, "cloud-config-" + this.f9844a.getAndIncrement());
    }
}
