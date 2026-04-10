package Eg;

import Xe.C1128h;
import af.InterfaceC1191h;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Eg.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC0832e0 extends AbstractC0834f0 implements O {
    public static final /* synthetic */ AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(AbstractC0832e0.class, Object.class, "_queue$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2455f = AtomicReferenceFieldUpdater.newUpdater(AbstractC0832e0.class, Object.class, "_delayed$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2456g = AtomicIntegerFieldUpdater.newUpdater(AbstractC0832e0.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile = 0;
    private volatile /* synthetic */ Object _queue$volatile;

    /* JADX INFO: renamed from: Eg.e0$a */
    public final class a extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final C0843k f2457c;

        public a(long j10, C0843k c0843k) {
            super(j10);
            this.f2457c = c0843k;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2457c.B(AbstractC0832e0.this, We.s.f9920a);
        }

        @Override // Eg.AbstractC0832e0.c
        public final String toString() {
            return super.toString() + this.f2457c;
        }
    }

    /* JADX INFO: renamed from: Eg.e0$b */
    public static final class b extends c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final I0 f2458c;

        public b(long j10, I0 i02) {
            super(j10);
            this.f2458c = i02;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f2458c.run();
        }

        @Override // Eg.AbstractC0832e0.c
        public final String toString() {
            return super.toString() + this.f2458c;
        }
    }

    /* JADX INFO: renamed from: Eg.e0$c */
    public static abstract class c implements Runnable, Comparable<c>, Z, Jg.E {
        private volatile Object _heap;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public long f2459a;
        public int b = -1;

        public c(long j10) {
            this.f2459a = j10;
        }

        @Override // Jg.E
        public final void b(d dVar) {
            if (this._heap == C0836g0.f2462a) {
                throw new IllegalArgumentException("Failed requirement.");
            }
            this._heap = dVar;
        }

        public final int c(long j10, d dVar, AbstractC0832e0 abstractC0832e0) {
            synchronized (this) {
                if (this._heap == C0836g0.f2462a) {
                    return 2;
                }
                synchronized (dVar) {
                    try {
                        Object[] objArr = dVar.f4092a;
                        c cVar = (c) (objArr != null ? objArr[0] : null);
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = AbstractC0832e0.e;
                        abstractC0832e0.getClass();
                        if (AbstractC0832e0.f2456g.get(abstractC0832e0) != 0) {
                            return 1;
                        }
                        if (cVar == null) {
                            dVar.f2460c = j10;
                        } else {
                            long j11 = cVar.f2459a;
                            if (j11 - j10 < 0) {
                                j10 = j11;
                            }
                            if (j10 - dVar.f2460c > 0) {
                                dVar.f2460c = j10;
                            }
                        }
                        long j12 = this.f2459a;
                        long j13 = dVar.f2460c;
                        if (j12 - j13 < 0) {
                            this.f2459a = j13;
                        }
                        dVar.a(this);
                        return 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            }
        }

        /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            long j10 = this.f2459a - cVar.f2459a;
            if (j10 > 0) {
                return 1;
            }
            return j10 < 0 ? -1 : 0;
        }

        @Override // Eg.Z
        public final void dispose() {
            synchronized (this) {
                try {
                    Object obj = this._heap;
                    Ja.a aVar = C0836g0.f2462a;
                    if (obj == aVar) {
                        return;
                    }
                    d dVar = obj instanceof d ? (d) obj : null;
                    if (dVar != null) {
                        synchronized (dVar) {
                            Object obj2 = this._heap;
                            if ((obj2 instanceof Jg.D ? (Jg.D) obj2 : null) != null) {
                                dVar.b(this.b);
                            }
                        }
                    }
                    this._heap = aVar;
                    We.s sVar = We.s.f9920a;
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }

        @Override // Jg.E
        public final void setIndex(int i10) {
            this.b = i10;
        }

        public String toString() {
            return "Delayed[nanos=" + this.f2459a + ']';
        }
    }

    /* JADX INFO: renamed from: Eg.e0$d */
    public static final class d extends Jg.D<c> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public long f2460c;
    }

    public final boolean B(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f2456g.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                        break;
                    }
                }
                return true;
            }
            if (!(obj instanceof Jg.n)) {
                if (obj == C0836g0.b) {
                    return false;
                }
                Jg.n nVar = new Jg.n(8, true);
                nVar.a((Runnable) obj);
                nVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return true;
            }
            Jg.n nVar2 = (Jg.n) obj;
            int iA = nVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                Jg.n nVarC = nVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean C() {
        C1128h<U<?>> c1128h = this.f2453c;
        if (!(c1128h != null ? c1128h.isEmpty() : true)) {
            return false;
        }
        d dVar = (d) f2455f.get(this);
        if (dVar != null && Jg.D.b.get(dVar) != 0) {
            return false;
        }
        Object obj = e.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof Jg.n) {
            long j10 = Jg.n.f4114f.get((Jg.n) obj);
            if (((int) (1073741823 & j10)) == ((int) ((j10 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == C0836g0.b) {
            return true;
        }
        return false;
    }

    public final void D(long j10, c cVar) {
        int iC;
        Thread threadR;
        boolean z4 = f2456g.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2455f;
        if (z4) {
            iC = 1;
        } else {
            d dVar = (d) atomicReferenceFieldUpdater.get(this);
            if (dVar == null) {
                d dVar2 = new d();
                dVar2.f2460c = j10;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, dVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                kotlin.jvm.internal.l.c(obj);
                dVar = (d) obj;
            }
            iC = cVar.c(j10, dVar, this);
        }
        if (iC != 0) {
            if (iC == 1) {
                s(j10, cVar);
                return;
            } else {
                if (iC != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        d dVar3 = (d) atomicReferenceFieldUpdater.get(this);
        if (dVar3 != null) {
            synchronized (dVar3) {
                Jg.E[] eArr = dVar3.f4092a;
                e = eArr != null ? eArr[0] : null;
            }
            e = (c) e;
        }
        if (e != cVar || Thread.currentThread() == (threadR = r())) {
            return;
        }
        LockSupport.unpark(threadR);
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        x(runnable);
    }

    @Override // Eg.O
    public final void h(long j10, C0843k c0843k) {
        long j11 = j10 > 0 ? j10 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j10 : 0L;
        if (j11 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            a aVar = new a(j11 + jNanoTime, c0843k);
            D(jNanoTime, aVar);
            c0843k.v(new C0824a0(aVar));
        }
    }

    public Z j(long j10, I0 i02, InterfaceC1191h interfaceC1191h) {
        return L.f2435a.j(j10, i02, interfaceC1191h);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        r7 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    @Override // Eg.AbstractC0830d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long o() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Ja.a aVar;
        Runnable runnable;
        d dVar;
        Object obj;
        if (q()) {
            return 0L;
        }
        z();
        loop0: while (true) {
            atomicReferenceFieldUpdater = e;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            aVar = C0836g0.b;
            if (obj2 == null) {
                break;
            }
            if (!(obj2 instanceof Jg.n)) {
                if (obj2 != aVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, null)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    runnable = (Runnable) obj2;
                    break loop0;
                }
                break;
            }
            Jg.n nVar = (Jg.n) obj2;
            Object objD = nVar.d();
            if (objD != Jg.n.f4115g) {
                runnable = (Runnable) objD;
                break;
            }
            Jg.n nVarC = nVar.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, nVarC) && atomicReferenceFieldUpdater.get(this) == obj2) {
            }
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        C1128h<U<?>> c1128h = this.f2453c;
        if (((c1128h == null || c1128h.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj3 = atomicReferenceFieldUpdater.get(this);
        if (obj3 == null) {
            dVar = (d) f2455f.get(this);
            if (dVar != null) {
                synchronized (dVar) {
                    Object[] objArr = dVar.f4092a;
                    obj = objArr != null ? objArr[0] : null;
                }
                c cVar = (c) obj;
                if (cVar != null) {
                    long jNanoTime = cVar.f2459a - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj3 instanceof Jg.n) {
            long j10 = Jg.n.f4114f.get((Jg.n) obj3);
            if (((int) (1073741823 & j10)) != ((int) ((j10 & 1152921503533105152L) >> 30))) {
                return 0L;
            }
            dVar = (d) f2455f.get(this);
            if (dVar != null) {
            }
        } else if (obj3 != aVar) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }

    @Override // Eg.AbstractC0830d0
    public void shutdown() {
        c cVarB;
        G0.f2428a.set(null);
        f2456g.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            Object obj = atomicReferenceFieldUpdater.get(this);
            Ja.a aVar = C0836g0.b;
            if (obj != null) {
                if (!(obj instanceof Jg.n)) {
                    if (obj != aVar) {
                        Jg.n nVar = new Jg.n(8, true);
                        nVar.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, nVar)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((Jg.n) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, aVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (o() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            d dVar = (d) f2455f.get(this);
            if (dVar == null) {
                return;
            }
            synchronized (dVar) {
                cVarB = Jg.D.b.get(dVar) > 0 ? dVar.b(0) : null;
            }
            c cVar = cVarB;
            if (cVar == null) {
                return;
            } else {
                s(jNanoTime, cVar);
            }
        }
    }

    public void x(Runnable runnable) {
        z();
        if (!B(runnable)) {
            K.f2433h.x(runnable);
            return;
        }
        Thread threadR = r();
        if (Thread.currentThread() != threadR) {
            LockSupport.unpark(threadR);
        }
    }

    public final void z() {
        c cVarB;
        d dVar = (d) f2455f.get(this);
        if (dVar == null || Jg.D.b.get(dVar) == 0) {
            return;
        }
        long jNanoTime = System.nanoTime();
        do {
            synchronized (dVar) {
                try {
                    Object[] objArr = dVar.f4092a;
                    Object obj = objArr != null ? objArr[0] : null;
                    if (obj != null) {
                        c cVar = (c) obj;
                        cVarB = ((jNanoTime - cVar.f2459a) > 0L ? 1 : ((jNanoTime - cVar.f2459a) == 0L ? 0 : -1)) >= 0 ? B(cVar) : false ? dVar.b(0) : null;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        } while (cVarB != null);
    }
}
