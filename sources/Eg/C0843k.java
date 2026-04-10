package Eg;

import A.C0535a3;
import Eg.InterfaceC0837h;
import Eg.p0;
import Jg.C0899f;
import Xe.C1128h;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.InterfaceC1447d;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: renamed from: Eg.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C0843k<T> extends U<T> implements InterfaceC0839i<T>, InterfaceC1447d, M0 {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f2467f = AtomicIntegerFieldUpdater.newUpdater(C0843k.class, "_decisionAndIndex$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2468g = AtomicReferenceFieldUpdater.newUpdater(C0843k.class, Object.class, "_state$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2469h = AtomicReferenceFieldUpdater.newUpdater(C0843k.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final InterfaceC1188e<T> d;
    public final InterfaceC1191h e;

    public C0843k(int i10, InterfaceC1188e interfaceC1188e) {
        super(i10);
        this.d = interfaceC1188e;
        this.e = interfaceC1188e.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = C0825b.f2445a;
    }

    public static Object C(y0 y0Var, Object obj, int i10, lf.q qVar) {
        if ((obj instanceof C0856u) || !V.j(i10)) {
            return obj;
        }
        if (qVar != null || (y0Var instanceof InterfaceC0837h)) {
            return new C0855t(obj, y0Var instanceof InterfaceC0837h ? (InterfaceC0837h) y0Var : null, qVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void x(y0 y0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + y0Var + ", already has " + obj).toString());
    }

    public final <R> void A(R r10, int i10, lf.q<? super Throwable, ? super R, ? super InterfaceC1191h, We.s> qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2468g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof y0) {
                Object objC = C((y0) obj, r10, i10, qVar);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, objC)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                if (!w()) {
                    m();
                }
                n(i10);
                return;
            }
            if (obj instanceof C0847m) {
                C0847m c0847m = (C0847m) obj;
                c0847m.getClass();
                if (C0847m.f2472c.compareAndSet(c0847m, 0, 1)) {
                    if (qVar != null) {
                        k(qVar, c0847m.f2480a, r10);
                        return;
                    }
                    return;
                }
            }
            throw new IllegalStateException(("Already resumed, but proposed with update " + r10).toString());
        }
    }

    public final void B(C c6, We.s sVar) {
        InterfaceC1188e<T> interfaceC1188e = this.d;
        C0899f c0899f = interfaceC1188e instanceof C0899f ? (C0899f) interfaceC1188e : null;
        A(sVar, (c0899f != null ? c0899f.d : null) == c6 ? 4 : this.f2439c, null);
    }

    public final Ja.a D(Object obj, lf.q qVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2468g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z4 = obj2 instanceof y0;
            Ja.a aVar = C0845l.f2471a;
            if (!z4) {
                boolean z7 = obj2 instanceof C0855t;
                return null;
            }
            Object objC = C((y0) obj2, obj, this.f2439c, qVar);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, objC)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!w()) {
                m();
            }
            return aVar;
        }
    }

    @Override // Eg.U
    public final void a(CancellationException cancellationException) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2468g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof y0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj instanceof C0856u) {
                return;
            }
            if (!(obj instanceof C0855t)) {
                C0855t c0855t = new C0855t(obj, (InterfaceC0837h) null, (lf.q) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0855t)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0855t c0855t2 = (C0855t) obj;
            if (c0855t2.e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0855t c0855tA = C0855t.a(c0855t2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0855tA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            InterfaceC0837h interfaceC0837h = c0855t2.b;
            if (interfaceC0837h != null) {
                j(interfaceC0837h, cancellationException);
            }
            lf.q<Throwable, R, InterfaceC1191h, We.s> qVar = c0855t2.f2479c;
            if (qVar != 0) {
                k(qVar, cancellationException, c0855t2.f2478a);
                return;
            }
            return;
        }
    }

    @Override // Eg.M0
    public final void b(Jg.u<?> uVar, int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f2467f;
            i11 = atomicIntegerFieldUpdater.get(this);
            if ((i11 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, ((i11 >> 29) << 29) + i10));
        v(uVar);
    }

    @Override // Eg.U
    public final InterfaceC1188e<T> c() {
        return this.d;
    }

    @Override // Eg.InterfaceC0839i
    public final boolean d(Throwable th2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2468g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof y0)) {
                return false;
            }
            C0847m c0847m = new C0847m(this, th2, (obj instanceof InterfaceC0837h) || (obj instanceof Jg.u));
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0847m)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            y0 y0Var = (y0) obj;
            if (y0Var instanceof InterfaceC0837h) {
                j((InterfaceC0837h) obj, th2);
            } else if (y0Var instanceof Jg.u) {
                l((Jg.u) obj, th2);
            }
            if (!w()) {
                m();
            }
            n(this.f2439c);
            return true;
        }
    }

    @Override // Eg.U
    public final Throwable e(Object obj) {
        Throwable thE = super.e(obj);
        if (thE != null) {
            return thE;
        }
        return null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // Eg.U
    public final <T> T f(Object obj) {
        return obj instanceof C0855t ? (T) ((C0855t) obj).f2478a : obj;
    }

    @Override // cf.InterfaceC1447d
    public final InterfaceC1447d getCallerFrame() {
        InterfaceC1188e<T> interfaceC1188e = this.d;
        if (interfaceC1188e instanceof InterfaceC1447d) {
            return (InterfaceC1447d) interfaceC1188e;
        }
        return null;
    }

    @Override // af.InterfaceC1188e
    public final InterfaceC1191h getContext() {
        return this.e;
    }

    @Override // Eg.InterfaceC0839i
    public final <R extends T> void h(R r10, lf.q<? super Throwable, ? super R, ? super InterfaceC1191h, We.s> qVar) {
        A(r10, this.f2439c, qVar);
    }

    @Override // Eg.U
    public final Object i() {
        return f2468g.get(this);
    }

    public final void j(InterfaceC0837h interfaceC0837h, Throwable th2) {
        try {
            interfaceC0837h.a(th2);
        } catch (Throwable th3) {
            E.a(this.e, new C0857v("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: R */
    /* JADX WARN: Multi-variable type inference failed */
    public final <R> void k(lf.q<? super Throwable, ? super R, ? super InterfaceC1191h, We.s> qVar, Throwable th2, R r10) {
        InterfaceC1191h interfaceC1191h = this.e;
        try {
            qVar.invoke(th2, r10, interfaceC1191h);
        } catch (Throwable th3) {
            E.a(interfaceC1191h, new C0857v("Exception in resume onCancellation handler for " + this, th3));
        }
    }

    public final void l(Jg.u<?> uVar, Throwable th2) {
        InterfaceC1191h interfaceC1191h = this.e;
        int i10 = f2467f.get(this) & 536870911;
        if (i10 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            uVar.h(i10, interfaceC1191h);
        } catch (Throwable th3) {
            E.a(interfaceC1191h, new C0857v("Exception in invokeOnCancellation handler for " + this, th3));
        }
    }

    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2469h;
        Z z4 = (Z) atomicReferenceFieldUpdater.get(this);
        if (z4 == null) {
            return;
        }
        z4.dispose();
        atomicReferenceFieldUpdater.set(this, x0.f2492a);
    }

    public final void n(int i10) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i11;
        do {
            atomicIntegerFieldUpdater = f2467f;
            i11 = atomicIntegerFieldUpdater.get(this);
            int i12 = i11 >> 29;
            if (i12 != 0) {
                if (i12 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z4 = i10 == 4;
                InterfaceC1188e<T> interfaceC1188e = this.d;
                if (z4 || !(interfaceC1188e instanceof C0899f) || V.j(i10) != V.j(this.f2439c)) {
                    V.m(this, interfaceC1188e, z4);
                    return;
                }
                C0899f c0899f = (C0899f) interfaceC1188e;
                C c6 = c0899f.d;
                InterfaceC1191h context = c0899f.e.getContext();
                if (c6.isDispatchNeeded(context)) {
                    c6.dispatch(context, this);
                    return;
                }
                AbstractC0830d0 abstractC0830d0A = G0.a();
                if (abstractC0830d0A.f2452a < IjkMediaMeta.AV_CH_WIDE_RIGHT) {
                    abstractC0830d0A.n(true);
                    try {
                        V.m(this, interfaceC1188e, true);
                        do {
                        } while (abstractC0830d0A.q());
                    } finally {
                        try {
                        } finally {
                        }
                    }
                    return;
                }
                C1128h<U<?>> c1128h = abstractC0830d0A.f2453c;
                if (c1128h == null) {
                    c1128h = new C1128h<>();
                    abstractC0830d0A.f2453c = c1128h;
                }
                c1128h.addLast(this);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i11, 1073741824 + (536870911 & i11)));
    }

    @Override // Eg.InterfaceC0839i
    public final void o(Object obj) {
        n(this.f2439c);
    }

    public Throwable p(u0 u0Var) {
        return u0Var.t();
    }

    public final Object q() throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i10;
        boolean zW = w();
        do {
            atomicIntegerFieldUpdater = f2467f;
            i10 = atomicIntegerFieldUpdater.get(this);
            int i11 = i10 >> 29;
            if (i11 != 0) {
                if (i11 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zW) {
                    z();
                }
                Object obj = f2468g.get(this);
                if (obj instanceof C0856u) {
                    throw ((C0856u) obj).f2480a;
                }
                if (V.j(this.f2439c)) {
                    p0 p0Var = (p0) this.e.get(p0.a.f2475a);
                    if (p0Var != null && !p0Var.isActive()) {
                        CancellationException cancellationExceptionT = p0Var.t();
                        a(cancellationExceptionT);
                        throw cancellationExceptionT;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 536870912 + (536870911 & i10)));
        if (((Z) f2469h.get(this)) == null) {
            t();
        }
        if (zW) {
            z();
        }
        return EnumC1371a.f11494a;
    }

    @Override // Eg.InterfaceC0839i
    public final Ja.a r(Object obj, lf.q qVar) {
        return D(obj, qVar);
    }

    @Override // af.InterfaceC1188e
    public final void resumeWith(Object obj) {
        Throwable thA = We.k.a(obj);
        if (thA != null) {
            obj = new C0856u(thA, false);
        }
        A(obj, this.f2439c, null);
    }

    public final void s() {
        Z zT = t();
        if (zT == null || (f2468g.get(this) instanceof y0)) {
            return;
        }
        zT.dispose();
        f2469h.set(this, x0.f2492a);
    }

    public final Z t() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        p0 p0Var = (p0) this.e.get(p0.a.f2475a);
        if (p0Var == null) {
            return null;
        }
        Z zW = C0535a3.w(p0Var, true, new C0849n(this));
        do {
            atomicReferenceFieldUpdater = f2469h;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, zW)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return zW;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(y());
        sb2.append('(');
        sb2.append(J.i(this.d));
        sb2.append("){");
        Object obj = f2468g.get(this);
        sb2.append(obj instanceof y0 ? "Active" : obj instanceof C0847m ? "Cancelled" : "Completed");
        sb2.append("}@");
        sb2.append(J.c(this));
        return sb2.toString();
    }

    public final void u(lf.l<? super Throwable, We.s> lVar) {
        v(new InterfaceC0837h.a(lVar));
    }

    /* JADX WARN: Code restructure failed: missing block: B:63:0x00ad, code lost:
    
        x(r10, r7);
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x00b0, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void v(y0 y0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2468g;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0825b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, y0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            if ((obj instanceof InterfaceC0837h) || (obj instanceof Jg.u)) {
                break;
            }
            if (obj instanceof C0856u) {
                C0856u c0856u = (C0856u) obj;
                c0856u.getClass();
                if (!C0856u.b.compareAndSet(c0856u, 0, 1)) {
                    x(y0Var, obj);
                    throw null;
                }
                if (obj instanceof C0847m) {
                    if (!(obj instanceof C0856u)) {
                        c0856u = null;
                    }
                    Throwable th2 = c0856u != null ? c0856u.f2480a : null;
                    if (y0Var instanceof InterfaceC0837h) {
                        j((InterfaceC0837h) y0Var, th2);
                        return;
                    } else {
                        l((Jg.u) y0Var, th2);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0855t)) {
                if (y0Var instanceof Jg.u) {
                    return;
                }
                C0855t c0855t = new C0855t(obj, (InterfaceC0837h) y0Var, (lf.q) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0855t)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            C0855t c0855t2 = (C0855t) obj;
            if (c0855t2.b != null) {
                x(y0Var, obj);
                throw null;
            }
            if (y0Var instanceof Jg.u) {
                return;
            }
            InterfaceC0837h interfaceC0837h = (InterfaceC0837h) y0Var;
            Throwable th3 = c0855t2.e;
            if (th3 != null) {
                j(interfaceC0837h, th3);
                return;
            }
            C0855t c0855tA = C0855t.a(c0855t2, interfaceC0837h, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0855tA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            return;
        }
    }

    public final boolean w() {
        if (this.f2439c == 2) {
            InterfaceC1188e<T> interfaceC1188e = this.d;
            kotlin.jvm.internal.l.d(interfaceC1188e, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (C0899f.f4100h.get((C0899f) interfaceC1188e) != null) {
                return true;
            }
        }
        return false;
    }

    public String y() {
        return "CancellableContinuation";
    }

    public final void z() {
        InterfaceC1188e<T> interfaceC1188e = this.d;
        Throwable th2 = null;
        C0899f c0899f = interfaceC1188e instanceof C0899f ? (C0899f) interfaceC1188e : null;
        if (c0899f != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = C0899f.f4100h;
                Object obj = atomicReferenceFieldUpdater.get(c0899f);
                Ja.a aVar = Jg.g.b;
                if (obj == aVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0899f, aVar, this)) {
                        if (atomicReferenceFieldUpdater.get(c0899f) != aVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(c0899f, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(c0899f) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th2 = (Throwable) obj;
                }
            }
            if (th2 == null) {
                return;
            }
            m();
            d(th2);
        }
    }
}
