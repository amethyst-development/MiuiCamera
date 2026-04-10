package Ng;

import A.C0535a3;
import Eg.C0843k;
import Eg.InterfaceC0839i;
import Eg.J;
import Eg.M0;
import Jg.u;
import We.s;
import af.InterfaceC1191h;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import lf.q;

/* JADX INFO: loaded from: classes6.dex */
public final class d extends i implements Ng.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f5877g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile;

    public final class a implements InterfaceC0839i<s>, M0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C0843k<s> f5878a;

        public a(C0843k c0843k) {
            this.f5878a = c0843k;
        }

        @Override // Eg.M0
        public final void b(u<?> uVar, int i10) {
            this.f5878a.b(uVar, i10);
        }

        @Override // Eg.InterfaceC0839i
        public final boolean d(Throwable th2) {
            return this.f5878a.d(th2);
        }

        @Override // af.InterfaceC1188e
        public final InterfaceC1191h getContext() {
            return this.f5878a.e;
        }

        @Override // Eg.InterfaceC0839i
        public final void h(Object obj, q qVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f5877g;
            d dVar = d.this;
            atomicReferenceFieldUpdater.set(dVar, null);
            final c cVar = new c(0, dVar, this);
            C0843k<s> c0843k = this.f5878a;
            c0843k.A((s) obj, c0843k.f2439c, new q() { // from class: Eg.j
                @Override // lf.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    cVar.invoke((Throwable) obj2);
                    return We.s.f9920a;
                }
            });
        }

        @Override // Eg.InterfaceC0839i
        public final void o(Object obj) {
            this.f5878a.o(obj);
        }

        @Override // Eg.InterfaceC0839i
        public final Ja.a r(Object obj, q qVar) {
            final d dVar = d.this;
            q qVar2 = new q() { // from class: Ng.b
                @Override // lf.q
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d.f5877g;
                    this.getClass();
                    d dVar2 = dVar;
                    atomicReferenceFieldUpdater.set(dVar2, null);
                    dVar2.c(null);
                    return s.f9920a;
                }
            };
            Ja.a aVarD = this.f5878a.D((s) obj, qVar2);
            if (aVarD != null) {
                d.f5877g.set(dVar, null);
            }
            return aVarD;
        }

        @Override // af.InterfaceC1188e
        public final void resumeWith(Object obj) {
            this.f5878a.resumeWith(obj);
        }
    }

    public d(boolean z4) {
        super(z4 ? 1 : 0);
        this.owner$volatile = z4 ? null : e.f5879a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        r7 = 1;
     */
    @Override // Ng.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(Object obj) {
        int i10;
        char c6;
        char c10;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = i.f5884f;
            int i11 = atomicIntegerFieldUpdater.get(this);
            if (i11 > 1) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 1));
            } else {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5877g;
                if (i11 <= 0) {
                    if (obj != null) {
                        while (true) {
                            if (!isLocked()) {
                                c10 = 0;
                                break;
                            }
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != e.f5879a) {
                                c10 = obj2 == obj ? (char) 1 : (char) 2;
                            }
                        }
                        if (c10 == 1) {
                            c6 = 2;
                            break;
                        }
                        if (c10 == 2) {
                            break;
                        }
                    } else {
                        break;
                    }
                } else if (atomicIntegerFieldUpdater.compareAndSet(this, i11, i11 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    c6 = 0;
                    break;
                }
            }
        }
        if (c6 == 0) {
            return true;
        }
        if (c6 == 1) {
            return false;
        }
        if (c6 != 2) {
            throw new IllegalStateException("unexpected");
        }
        throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
    }

    @Override // Ng.a
    public final Object b(AbstractC1446c abstractC1446c) throws Throwable {
        if (a(null)) {
            return s.f9920a;
        }
        C0843k c0843kT = C0535a3.t(Ae.b.m(abstractC1446c));
        try {
            d(new a(c0843kT));
            Object objQ = c0843kT.q();
            EnumC1371a enumC1371a = EnumC1371a.f11494a;
            if (objQ != enumC1371a) {
                objQ = s.f9920a;
            }
            return objQ == enumC1371a ? objQ : s.f9920a;
        } catch (Throwable th2) {
            c0843kT.z();
            throw th2;
        }
    }

    @Override // Ng.a
    public final void c(Object obj) {
        while (isLocked()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f5877g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            Ja.a aVar = e.f5879a;
            if (obj2 != aVar) {
                if (obj2 == obj || obj == null) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, aVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj2) {
                            break;
                        }
                    }
                    e();
                    return;
                }
                throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    @Override // Ng.a
    public final boolean isLocked() {
        return Math.max(i.f5884f.get(this), 0) == 0;
    }

    public final String toString() {
        return "Mutex@" + J.c(this) + "[isLocked=" + isLocked() + ",owner=" + f5877g.get(this) + ']';
    }
}
