package h9;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import org.apache.xmlbeans.impl.common.NameUtil;

/* JADX INFO: renamed from: h9.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class ThreadFactoryC2695d implements ThreadFactory {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f22390a;
    public final AtomicInteger b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f22391c;

    /* JADX INFO: renamed from: h9.d$a */
    public class a extends Thread {
        public a(Runnable runnable, String str) {
            super(runnable, str);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public final void run() {
            setPriority(ThreadFactoryC2695d.this.f22390a);
            super.run();
        }
    }

    public ThreadFactoryC2695d(String str, int i10) {
        this.f22391c = str;
        this.f22390a = i10;
    }

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return new a(runnable, "AIVS-" + this.f22391c + NameUtil.HYPHEN + this.b.getAndIncrement());
    }
}
