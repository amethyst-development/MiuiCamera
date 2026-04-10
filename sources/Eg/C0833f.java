package Eg;

import Eg.p0;
import af.C1192i;
import af.InterfaceC1188e;
import af.InterfaceC1189f;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: Eg.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0833f {
    public static final C0840i0 a(Executor executor) {
        boolean z4 = executor instanceof W;
        return new C0840i0(executor);
    }

    public static C0 b(F f10, InterfaceC1189f interfaceC1189f, lf.p pVar, int i10) {
        InterfaceC1191h interfaceC1191h = interfaceC1189f;
        if ((i10 & 1) != 0) {
            interfaceC1191h = C1192i.f10857a;
        }
        H h10 = H.f2429a;
        InterfaceC1191h interfaceC1191hB = A.b(f10, interfaceC1191h);
        H h11 = H.f2429a;
        C0 c02 = new C0(interfaceC1191hB, true);
        c02.j0(h10, c02, pVar);
        return c02;
    }

    public static final Object c(InterfaceC1191h interfaceC1191h, lf.p pVar) throws Throwable {
        AbstractC0830d0 abstractC0830d0A;
        InterfaceC1191h interfaceC1191hA;
        Thread threadCurrentThread = Thread.currentThread();
        InterfaceC1189f.a aVar = InterfaceC1189f.a.f10856a;
        InterfaceC1189f interfaceC1189f = (InterfaceC1189f) interfaceC1191h.get(aVar);
        C1192i c1192i = C1192i.f10857a;
        if (interfaceC1189f == null) {
            abstractC0830d0A = G0.a();
            interfaceC1191hA = A.a(c1192i, interfaceC1191h.plus(abstractC0830d0A), true);
            Lg.c cVar = X.f2441a;
            if (interfaceC1191hA != cVar && interfaceC1191hA.get(aVar) == null) {
                interfaceC1191hA = interfaceC1191hA.plus(cVar);
            }
        } else {
            if (interfaceC1189f instanceof AbstractC0830d0) {
            }
            abstractC0830d0A = G0.f2428a.get();
            interfaceC1191hA = A.a(c1192i, interfaceC1191h, true);
            Lg.c cVar2 = X.f2441a;
            if (interfaceC1191hA != cVar2 && interfaceC1191hA.get(aVar) == null) {
                interfaceC1191hA = interfaceC1191hA.plus(cVar2);
            }
        }
        C0829d c0829d = new C0829d(interfaceC1191hA, threadCurrentThread, abstractC0830d0A);
        c0829d.j0(H.f2429a, c0829d, pVar);
        AbstractC0830d0 abstractC0830d0 = c0829d.e;
        if (abstractC0830d0 != null) {
            int i10 = AbstractC0830d0.d;
            abstractC0830d0.n(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jO = abstractC0830d0 != null ? abstractC0830d0.o() : Long.MAX_VALUE;
                if (c0829d.v()) {
                    if (abstractC0830d0 != null) {
                        int i11 = AbstractC0830d0.d;
                        abstractC0830d0.k(false);
                    }
                    Object objB = v0.b(u0.f2481a.get(c0829d));
                    C0856u c0856u = objB instanceof C0856u ? (C0856u) objB : null;
                    if (c0856u == null) {
                        return objB;
                    }
                    throw c0856u.f2480a;
                }
                LockSupport.parkNanos(c0829d, jO);
            } catch (Throwable th2) {
                if (abstractC0830d0 != null) {
                    int i12 = AbstractC0830d0.d;
                    abstractC0830d0.k(false);
                }
                throw th2;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0829d.D(interruptedException);
        throw interruptedException;
    }

    public static final Object e(lf.p pVar, InterfaceC1191h interfaceC1191h, InterfaceC1188e interfaceC1188e) {
        Object objB;
        InterfaceC1191h context = interfaceC1188e.getContext();
        InterfaceC1191h interfaceC1191hPlus = !((Boolean) interfaceC1191h.fold(Boolean.FALSE, new C0859x())).booleanValue() ? context.plus(interfaceC1191h) : A.a(context, interfaceC1191h, false);
        p0 p0Var = (p0) interfaceC1191hPlus.get(p0.a.f2475a);
        if (p0Var != null && !p0Var.isActive()) {
            throw p0Var.t();
        }
        if (interfaceC1191hPlus == context) {
            Jg.t tVar = new Jg.t(interfaceC1188e, interfaceC1191hPlus);
            objB = Ag.a.y(tVar, tVar, pVar);
        } else {
            InterfaceC1189f.a aVar = InterfaceC1189f.a.f10856a;
            if (kotlin.jvm.internal.l.a(interfaceC1191hPlus.get(aVar), context.get(aVar))) {
                K0 k02 = new K0(interfaceC1188e, interfaceC1191hPlus);
                InterfaceC1191h interfaceC1191h2 = k02.f2443c;
                Object objC = Jg.A.c(interfaceC1191h2, null);
                try {
                    objB = Ag.a.y(k02, k02, pVar);
                } finally {
                    Jg.A.a(interfaceC1191h2, objC);
                }
            } else {
                T t10 = new T(interfaceC1188e, interfaceC1191hPlus);
                try {
                    Jg.g.a(Ae.b.m(Ae.b.i(t10, t10, pVar)), We.s.f9920a);
                    while (true) {
                        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = T.e;
                        int i10 = atomicIntegerFieldUpdater.get(t10);
                        if (i10 != 0) {
                            if (i10 != 2) {
                                throw new IllegalStateException("Already suspended");
                            }
                            objB = v0.b(u0.f2481a.get(t10));
                            if (objB instanceof C0856u) {
                                throw ((C0856u) objB).f2480a;
                            }
                        } else if (atomicIntegerFieldUpdater.compareAndSet(t10, 0, 1)) {
                            objB = EnumC1371a.f11494a;
                            break;
                        }
                    }
                } catch (Throwable th2) {
                    t10.resumeWith(We.l.a(th2));
                    throw th2;
                }
            }
        }
        EnumC1371a enumC1371a = EnumC1371a.f11494a;
        return objB;
    }
}
