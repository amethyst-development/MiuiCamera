package v7;

import A3.H2;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import androidx.annotation.NonNull;
import java.lang.Thread;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f29136a = new Handler(Looper.getMainLooper());
    public static final HashMap b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final ConcurrentHashMap f29137c = new ConcurrentHashMap();
    public static final int d = Runtime.getRuntime().availableProcessors();
    public static g e;

    public static final class a extends LinkedBlockingQueue<Runnable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public volatile d f29138a;
        public final int b = 0;

        public a(int i10) {
        }

        /* JADX DEBUG: Method merged with bridge method: offer(Ljava/lang/Object;)Z */
        @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final boolean offer(@NonNull Runnable runnable) {
            if (this.b > size() || this.f29138a == null || this.f29138a.getPoolSize() >= this.f29138a.getMaximumPoolSize()) {
                return super.offer(runnable);
            }
            return false;
        }
    }

    public static abstract class b<T> extends c<T> {
        @Override // v7.h.c
        public void b(Throwable th2) {
            Log.e("ThreadUtils", "onFail: ", th2);
        }
    }

    public static abstract class c<T> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f29139a = new AtomicInteger(0);
        public volatile Thread b;

        public class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Object f29140a;

            public a(Object obj) {
                this.f29140a = obj;
            }

            /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: v7.h$c */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                c cVar = c.this;
                cVar.c(this.f29140a);
                h.f29137c.remove(cVar);
            }
        }

        public class b implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Throwable f29141a;

            public b(Throwable th2) {
                this.f29141a = th2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                Throwable th2 = this.f29141a;
                c cVar = c.this;
                cVar.b(th2);
                h.f29137c.remove(cVar);
            }
        }

        public abstract Boolean a() throws Throwable;

        public abstract void b(Throwable th2);

        public abstract void c(T t10);

        @Override // java.lang.Runnable
        public final void run() {
            if (this.f29139a.compareAndSet(0, 1)) {
                this.b = Thread.currentThread();
                try {
                    Boolean boolA = a();
                    if (this.f29139a.compareAndSet(1, 3)) {
                        if (h.e == null) {
                            h.e = new g();
                        }
                        g gVar = h.e;
                        a aVar = new a(boolA);
                        gVar.getClass();
                        h.b(aVar);
                    }
                } catch (InterruptedException unused) {
                    this.f29139a.compareAndSet(4, 5);
                } catch (Throwable th2) {
                    if (this.f29139a.compareAndSet(1, 2)) {
                        if (h.e == null) {
                            h.e = new g();
                        }
                        g gVar2 = h.e;
                        b bVar = new b(th2);
                        gVar2.getClass();
                        h.b(bVar);
                    }
                }
            }
        }
    }

    public static final class d extends ThreadPoolExecutor {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final AtomicInteger f29142a;
        public final a b;

        public d(int i10, int i11, long j10, TimeUnit timeUnit, a aVar, e eVar) {
            super(i10, i11, j10, timeUnit, aVar, eVar);
            this.f29142a = new AtomicInteger();
            aVar.f29138a = this;
            this.b = aVar;
        }

        public static d a() {
            int i10 = h.d;
            return new d(i10 + 1, (i10 * 2) + 1, 30L, TimeUnit.SECONDS, new a(0), new e("cpu"));
        }

        @Override // java.util.concurrent.ThreadPoolExecutor
        public final void afterExecute(Runnable runnable, Throwable th2) {
            this.f29142a.decrementAndGet();
            super.afterExecute(runnable, th2);
        }

        @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
        public final void execute(@NonNull Runnable runnable) {
            if (isShutdown()) {
                return;
            }
            AtomicInteger atomicInteger = this.f29142a;
            atomicInteger.incrementAndGet();
            try {
                super.execute(runnable);
            } catch (RejectedExecutionException unused) {
                Log.e("ThreadUtils", "This will not happen!");
                this.b.offer(runnable);
            } catch (Throwable unused2) {
                atomicInteger.decrementAndGet();
            }
        }
    }

    public static final class e extends AtomicLong implements ThreadFactory {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final AtomicInteger f29143c = new AtomicInteger(1);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f29144a;
        public final int b;

        public class a extends Thread {
            @Override // java.lang.Thread, java.lang.Runnable
            public final void run() {
                try {
                    super.run();
                } catch (Throwable th2) {
                    Log.e("ThreadUtils", "Request threw uncaught throwable", th2);
                }
            }
        }

        public class b implements Thread.UncaughtExceptionHandler {
            @Override // java.lang.Thread.UncaughtExceptionHandler
            public final void uncaughtException(Thread thread, Throwable th2) {
                System.out.println(th2);
            }
        }

        public e(String str) {
            StringBuilder sbI = H2.i(str, "-pool-");
            sbI.append(f29143c.getAndIncrement());
            sbI.append("-thread-");
            this.f29144a = sbI.toString();
            this.b = 5;
        }

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(@NonNull Runnable runnable) {
            a aVar = new a(runnable, this.f29144a + getAndIncrement());
            aVar.setDaemon(false);
            aVar.setUncaughtExceptionHandler(new b());
            aVar.setPriority(this.b);
            return aVar;
        }
    }

    static {
        new Timer();
    }

    public static void a(b bVar) {
        Executor executorA;
        HashMap map = b;
        synchronized (map) {
            try {
                Map map2 = (Map) map.get(-8);
                if (map2 == null) {
                    ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
                    executorA = d.a();
                    concurrentHashMap.put(5, executorA);
                    map.put(-8, concurrentHashMap);
                } else {
                    executorA = (ExecutorService) map2.get(5);
                    if (executorA == null) {
                        executorA = d.a();
                        map2.put(5, executorA);
                    }
                }
            } finally {
            }
        }
        ConcurrentHashMap concurrentHashMap2 = f29137c;
        synchronized (concurrentHashMap2) {
            try {
                if (concurrentHashMap2.get(bVar) != null) {
                    Log.e("ThreadUtils", "Task can only be executed once.");
                } else {
                    concurrentHashMap2.put(bVar, executorA);
                    executorA.execute(bVar);
                }
            } finally {
            }
        }
    }

    public static void b(Runnable runnable) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            runnable.run();
        } else {
            f29136a.post(runnable);
        }
    }
}
