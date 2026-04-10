package Eg;

import Eg.p0;
import af.InterfaceC1191h;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Eg.i0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0840i0 extends AbstractC0838h0 implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Executor f2464a;

    public C0840i0(Executor executor) {
        this.f2464a = executor;
        if (executor instanceof ScheduledThreadPoolExecutor) {
            ((ScheduledThreadPoolExecutor) executor).setRemoveOnCancelPolicy(true);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.f2464a;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        try {
            this.f2464a.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            p0 p0Var = (p0) interfaceC1191h.get(p0.a.f2475a);
            if (p0Var != null) {
                p0Var.a(cancellationException);
            }
            Lg.c cVar = X.f2441a;
            Lg.b.f5006a.dispatch(interfaceC1191h, runnable);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C0840i0) && ((C0840i0) obj).f2464a == this.f2464a;
    }

    @Override // Eg.O
    public final void h(long j10, C0843k c0843k) {
        Executor executor = this.f2464a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(new B0(0, this, c0843k), j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                p0 p0Var = (p0) c0843k.e.get(p0.a.f2475a);
                if (p0Var != null) {
                    p0Var.a(cancellationException);
                }
            }
        }
        if (scheduledFutureSchedule != null) {
            c0843k.v(new C0835g(scheduledFutureSchedule));
        } else {
            K.f2433h.h(j10, c0843k);
        }
    }

    public final int hashCode() {
        return System.identityHashCode(this.f2464a);
    }

    @Override // Eg.O
    public final Z j(long j10, I0 i02, InterfaceC1191h interfaceC1191h) {
        Executor executor = this.f2464a;
        ScheduledFuture<?> scheduledFutureSchedule = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFutureSchedule = scheduledExecutorService.schedule(i02, j10, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                p0 p0Var = (p0) interfaceC1191h.get(p0.a.f2475a);
                if (p0Var != null) {
                    p0Var.a(cancellationException);
                }
            }
        }
        return scheduledFutureSchedule != null ? new Y(scheduledFutureSchedule) : K.f2433h.j(j10, i02, interfaceC1191h);
    }

    @Override // Eg.C
    public final String toString() {
        return this.f2464a.toString();
    }
}
