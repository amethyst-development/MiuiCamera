package Jg;

import A.N;
import Eg.C0843k;
import Eg.I0;
import Eg.L;
import Eg.O;
import Eg.Z;
import af.C1192i;
import af.InterfaceC1191h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public final class h extends Eg.C implements O {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f4104g = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers$volatile");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O f4105a;
    public final Eg.C b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4106c;
    public final String d;
    public final m<Runnable> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Object f4107f;
    private volatile /* synthetic */ int runningWorkers$volatile;

    public final class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Runnable f4108a;

        public a(Runnable runnable) {
            this.f4108a = runnable;
        }

        @Override // java.lang.Runnable
        public final void run() {
            int i10 = 0;
            while (true) {
                try {
                    this.f4108a.run();
                } catch (Throwable th2) {
                    Eg.E.a(C1192i.f10857a, th2);
                }
                h hVar = h.this;
                Runnable runnableK = hVar.k();
                if (runnableK == null) {
                    return;
                }
                this.f4108a = runnableK;
                i10++;
                if (i10 >= 16 && hVar.b.isDispatchNeeded(hVar)) {
                    hVar.b.dispatch(hVar, this);
                    return;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Eg.C */
    /* JADX WARN: Multi-variable type inference failed */
    public h(Eg.C c6, int i10, String str) {
        O o10 = c6 instanceof O ? (O) c6 : null;
        this.f4105a = o10 == null ? L.f2435a : o10;
        this.b = c6;
        this.f4106c = i10;
        this.d = str;
        this.e = new m<>();
        this.f4107f = new Object();
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        Runnable runnableK;
        this.e.a(runnable);
        if (f4104g.get(this) >= this.f4106c || !n() || (runnableK = k()) == null) {
            return;
        }
        this.b.dispatch(this, new a(runnableK));
    }

    @Override // Eg.C
    public final void dispatchYield(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        Runnable runnableK;
        this.e.a(runnable);
        if (f4104g.get(this) >= this.f4106c || !n() || (runnableK = k()) == null) {
            return;
        }
        this.b.dispatchYield(this, new a(runnableK));
    }

    @Override // Eg.O
    public final void h(long j10, C0843k c0843k) {
        this.f4105a.h(j10, c0843k);
    }

    @Override // Eg.O
    public final Z j(long j10, I0 i02, InterfaceC1191h interfaceC1191h) {
        return this.f4105a.j(j10, i02, interfaceC1191h);
    }

    public final Runnable k() {
        while (true) {
            Runnable runnableD = this.e.d();
            if (runnableD != null) {
                return runnableD;
            }
            synchronized (this.f4107f) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4104g;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.e.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    @Override // Eg.C
    public final Eg.C limitedParallelism(int i10, String str) {
        i.d(i10);
        return i10 >= this.f4106c ? str != null ? new q(this, str) : this : super.limitedParallelism(i10, str);
    }

    public final boolean n() {
        synchronized (this.f4107f) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f4104g;
            if (atomicIntegerFieldUpdater.get(this) >= this.f4106c) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // Eg.C
    public final String toString() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.b);
        sb2.append(".limitedParallelism(");
        return N.h(sb2, this.f4106c, ')');
    }
}
