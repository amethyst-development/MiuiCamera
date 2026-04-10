package S2;

import android.os.Process;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: loaded from: classes2.dex */
public final class c implements ThreadFactory {
    public final AtomicInteger b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8382c = "request-thread-pool";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8381a = 10;

    public class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            Process.setThreadPriority(c.this.f8381a);
            super.run();
        }
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, this.f8382c + NameUtil.HYPHEN + this.b.getAndIncrement());
    }
}
