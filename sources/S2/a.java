package S2;

import android.util.Log;
import io.reactivex.Scheduler;
import io.reactivex.annotations.NonNull;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.schedulers.ScheduledRunnable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PriorityBlockingQueue<RunnableC0096a> f8372a = new PriorityBlockingQueue<>();
    public final AtomicInteger b = new AtomicInteger();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f8373c;
    public final ThreadPoolExecutor d;

    /* JADX INFO: renamed from: S2.a$a, reason: collision with other inner class name */
    public static final class RunnableC0096a implements Runnable, Comparable<RunnableC0096a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Runnable f8374a;
        public final int b;

        public RunnableC0096a(Runnable runnable, int i10) {
            this.f8374a = runnable;
            this.b = i10;
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(RunnableC0096a runnableC0096a) {
            return runnableC0096a.b - this.b;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f8374a.run();
        }
    }

    public final class b extends Scheduler {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f8375a;

        /* JADX INFO: renamed from: S2.a$b$a, reason: collision with other inner class name */
        public class RunnableC0097a implements Runnable {
            public RunnableC0097a() {
            }

            @Override // java.lang.Runnable
            public final void run() {
                while (true) {
                    try {
                        RunnableC0096a runnableC0096aTake = a.this.f8372a.take();
                        Log.d("PriorityScheduler_", "queue take to run" + runnableC0096aTake.b);
                        runnableC0096aTake.run();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        return;
                    }
                }
            }
        }

        public b(int i10) {
            this.f8375a = i10;
        }

        @Override // io.reactivex.Scheduler
        public final Scheduler.Worker createWorker() {
            synchronized (a.this.b) {
                try {
                    int i10 = a.this.b.get();
                    a aVar = a.this;
                    if (i10 < aVar.f8373c) {
                        aVar.b.incrementAndGet();
                        a.this.d.submit(new RunnableC0097a());
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            return new c(a.this.f8372a, this.f8375a);
        }
    }

    public static final class c extends Scheduler.Worker {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final CompositeDisposable f8377a = new CompositeDisposable();
        public final PriorityBlockingQueue<RunnableC0096a> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f8378c;

        /* JADX INFO: renamed from: S2.a$c$a, reason: collision with other inner class name */
        public class FutureC0098a implements Future<Object> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public final /* synthetic */ RunnableC0096a f8379a;

            /* JADX DEBUG: Incorrect args count in method signature: ()V */
            public FutureC0098a(RunnableC0096a runnableC0096a) {
                this.f8379a = runnableC0096a;
            }

            @Override // java.util.concurrent.Future
            public final boolean cancel(boolean z4) {
                StringBuilder sb2 = new StringBuilder("queue remove ");
                RunnableC0096a runnableC0096a = this.f8379a;
                sb2.append(runnableC0096a);
                Log.d("PriorityScheduler_", sb2.toString());
                return c.this.b.remove(runnableC0096a);
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
            @Override // java.util.concurrent.Future
            public final Object get() throws ExecutionException, InterruptedException {
                return null;
            }

            @Override // java.util.concurrent.Future
            public final boolean isCancelled() {
                return false;
            }

            @Override // java.util.concurrent.Future
            public final boolean isDone() {
                return false;
            }

            /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
            @Override // java.util.concurrent.Future
            public final Object get(long j10, @NonNull TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
                return null;
            }
        }

        public c(PriorityBlockingQueue priorityBlockingQueue, int i10) {
            this.b = priorityBlockingQueue;
            this.f8378c = i10;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.f8377a.dispose();
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            return this.f8377a.isDisposed();
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(Runnable runnable) {
            return schedule(runnable, 0L, TimeUnit.MILLISECONDS);
        }

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
        @Override // io.reactivex.Scheduler.Worker
        public final Disposable schedule(@NonNull Runnable runnable, long j10, @NonNull TimeUnit timeUnit) {
            int i10 = this.f8378c;
            RunnableC0096a runnableC0096a = new RunnableC0096a(runnable, i10);
            CompositeDisposable compositeDisposable = this.f8377a;
            ScheduledRunnable scheduledRunnable = new ScheduledRunnable(runnableC0096a, compositeDisposable);
            scheduledRunnable.setFuture(new FutureC0098a(runnableC0096a));
            compositeDisposable.add(scheduledRunnable);
            this.b.offer(runnableC0096a, j10, timeUnit);
            Log.d("PriorityScheduler_", "queue offer " + runnableC0096a + " with priority " + i10);
            return scheduledRunnable;
        }
    }

    public a(int i10, ThreadPoolExecutor threadPoolExecutor) {
        this.d = threadPoolExecutor;
        this.f8373c = i10;
    }
}
