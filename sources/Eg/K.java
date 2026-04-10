package Eg;

import Eg.AbstractC0832e0;
import af.InterfaceC1191h;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes6.dex */
public final class K extends AbstractC0832e0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K f2433h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final long f2434i;

    static {
        Long l8;
        K k10 = new K();
        f2433h = k10;
        k10.n(false);
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        try {
            l8 = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l8 = 1000L;
        }
        f2434i = timeUnit.toNanos(l8.longValue());
    }

    public final synchronized void E() {
        int i10 = debugStatus;
        if (i10 == 2 || i10 == 3) {
            debugStatus = 3;
            AbstractC0832e0.e.set(this, null);
            AbstractC0832e0.f2455f.set(this, null);
            notifyAll();
        }
    }

    @Override // Eg.AbstractC0832e0, Eg.O
    public final Z j(long j10, I0 i02, InterfaceC1191h interfaceC1191h) {
        long j11 = j10 > 0 ? j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10 : 0L;
        if (j11 >= 4611686018427387903L) {
            return x0.f2492a;
        }
        long jNanoTime = System.nanoTime();
        AbstractC0832e0.b bVar = new AbstractC0832e0.b(j11 + jNanoTime, i02);
        D(jNanoTime, bVar);
        return bVar;
    }

    @Override // Eg.AbstractC0834f0
    public final Thread r() {
        Thread thread = _thread;
        if (thread == null) {
            synchronized (this) {
                thread = _thread;
                if (thread == null) {
                    thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                    _thread = thread;
                    thread.setContextClassLoader(f2433h.getClass().getClassLoader());
                    thread.setDaemon(true);
                    thread.start();
                }
            }
        }
        return thread;
    }

    /* JADX DEBUG: Another duplicated slice has different insns count: {[SPUT, INVOKE, INVOKE]}, finally: {[SPUT, INVOKE, INVOKE, INVOKE, IF] complete} */
    @Override // java.lang.Runnable
    public final void run() {
        boolean zC;
        G0.f2428a.set(this);
        try {
            synchronized (this) {
                int i10 = debugStatus;
                if (i10 == 2 || i10 == 3) {
                    if (zC) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j10 = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long jO = o();
                    if (jO == Long.MAX_VALUE) {
                        long jNanoTime = System.nanoTime();
                        if (j10 == Long.MAX_VALUE) {
                            j10 = f2434i + jNanoTime;
                        }
                        long j11 = j10 - jNanoTime;
                        if (j11 <= 0) {
                            _thread = null;
                            E();
                            if (C()) {
                                return;
                            }
                            r();
                            return;
                        }
                        if (jO > j11) {
                            jO = j11;
                        }
                    } else {
                        j10 = Long.MAX_VALUE;
                    }
                    if (jO > 0) {
                        int i11 = debugStatus;
                        if (i11 == 2 || i11 == 3) {
                            _thread = null;
                            E();
                            if (C()) {
                                return;
                            }
                            r();
                            return;
                        }
                        LockSupport.parkNanos(this, jO);
                    }
                }
            }
        } finally {
            _thread = null;
            E();
            if (!C()) {
                r();
            }
        }
    }

    @Override // Eg.AbstractC0834f0
    public final void s(long j10, AbstractC0832e0.c cVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // Eg.AbstractC0832e0, Eg.AbstractC0830d0
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // Eg.C
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // Eg.AbstractC0832e0
    public final void x(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.x(runnable);
    }
}
