package qe;

import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes6.dex */
public final class c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f27724c = TimeUnit.MILLISECONDS.toNanos(100);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    public final HashMap f27725a;

    @NonNull
    public final HashMap b;

    public c() {
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        this.f27725a = map;
        this.b = map2;
    }

    public final void a(@NonNull String str) {
        AtomicInteger atomicInteger;
        Thread thread;
        synchronized (this.f27725a) {
            atomicInteger = (AtomicInteger) this.f27725a.get(str);
        }
        if (atomicInteger == null || atomicInteger.decrementAndGet() != 0) {
            return;
        }
        synchronized (this.b) {
            try {
                thread = (Thread) this.b.get(str);
                if (thread != null) {
                    this.b.remove(str);
                }
            } finally {
            }
        }
        if (thread != null) {
            atomicInteger.toString();
            LockSupport.unpark(thread);
        }
        synchronized (this.f27725a) {
            this.f27725a.remove(str);
        }
    }

    public final void b(@NonNull String str) {
        AtomicInteger atomicInteger;
        synchronized (this.f27725a) {
            atomicInteger = (AtomicInteger) this.f27725a.get(str);
        }
        if (atomicInteger == null) {
            atomicInteger = new AtomicInteger(0);
            synchronized (this.f27725a) {
                this.f27725a.put(str, atomicInteger);
            }
        }
        atomicInteger.incrementAndGet();
    }
}
