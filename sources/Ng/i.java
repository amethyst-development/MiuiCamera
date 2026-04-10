package Ng;

import Bg.l;
import Eg.InterfaceC0839i;
import Jg.C0894a;
import Jg.u;
import Ng.d;
import We.s;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import lf.q;

/* JADX INFO: loaded from: classes6.dex */
public class i {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "head$volatile");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f5883c = AtomicLongFieldUpdater.newUpdater(i.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(i.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(i.class, "enqIdx$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f5884f = AtomicIntegerFieldUpdater.newUpdater(i.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f f5885a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    /* JADX WARN: Type inference failed for: r7v3, types: [Ng.f] */
    public i(int i10) {
        if (i10 < 0 || i10 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        k kVar = new k(0L, null, 2);
        this.head$volatile = kVar;
        this.tail$volatile = kVar;
        this._availablePermits$volatile = 1 - i10;
        this.f5885a = new q() { // from class: Ng.f
            @Override // lf.q
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                this.f5880a.e();
                return s.f9920a;
            }
        };
    }

    public final void d(d.a aVar) {
        Object objA;
        g gVar;
        long j10;
        while (true) {
            int andDecrement = f5884f.getAndDecrement(this);
            if (andDecrement <= 1) {
                f fVar = this.f5885a;
                if (andDecrement > 0) {
                    aVar.h(s.f9920a, fVar);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                k kVar = (k) atomicReferenceFieldUpdater.get(this);
                long andIncrement = e.getAndIncrement(this);
                g gVar2 = g.f5881a;
                long j11 = andIncrement / ((long) j.f5888f);
                while (true) {
                    objA = C0894a.a(kVar, j11, gVar2);
                    if (!l.p(objA)) {
                        u uVarO = l.o(objA);
                        while (true) {
                            u uVar = (u) atomicReferenceFieldUpdater.get(this);
                            gVar = gVar2;
                            j10 = j11;
                            if (uVar.f4123c >= uVarO.f4123c) {
                                break;
                            }
                            if (!uVarO.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, uVarO)) {
                                if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                    if (uVarO.f()) {
                                        uVarO.e();
                                    }
                                    gVar2 = gVar;
                                    j11 = j10;
                                }
                            }
                            if (uVar.f()) {
                                uVar.e();
                            }
                        }
                    } else {
                        break;
                    }
                    gVar2 = gVar;
                    j11 = j10;
                }
                k kVar2 = (k) l.o(objA);
                int i10 = (int) (andIncrement % ((long) j.f5888f));
                AtomicReferenceArray atomicReferenceArray = kVar2.e;
                while (!atomicReferenceArray.compareAndSet(i10, null, aVar)) {
                    if (atomicReferenceArray.get(i10) != null) {
                        Ja.a aVar2 = j.b;
                        Ja.a aVar3 = j.f5887c;
                        while (!atomicReferenceArray.compareAndSet(i10, aVar2, aVar3)) {
                            if (atomicReferenceArray.get(i10) != aVar2) {
                                break;
                            }
                        }
                        aVar.h(s.f9920a, fVar);
                        return;
                    }
                }
                aVar.b(kVar2, i10);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        boolean zC;
        int i10;
        Object objA;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f5884f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            zC = true;
            if (andIncrement >= 1) {
                do {
                    i10 = atomicIntegerFieldUpdater.get(this);
                    if (i10 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i10, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            k kVar = (k) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f5883c.getAndIncrement(this);
            long j10 = andIncrement2 / ((long) j.f5888f);
            h hVar = h.f5882a;
            while (true) {
                objA = C0894a.a(kVar, j10, hVar);
                if (!l.p(objA)) {
                    u uVarO = l.o(objA);
                    while (true) {
                        u uVar = (u) atomicReferenceFieldUpdater.get(this);
                        if (uVar.f4123c >= uVarO.f4123c) {
                            break;
                        }
                        if (!uVarO.j()) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, uVarO)) {
                            if (atomicReferenceFieldUpdater.get(this) != uVar) {
                                if (uVarO.f()) {
                                    uVarO.e();
                                }
                            }
                        }
                        if (uVar.f()) {
                            uVar.e();
                        }
                    }
                } else {
                    break;
                }
            }
            k kVar2 = (k) l.o(objA);
            kVar2.b();
            boolean z4 = false;
            if (kVar2.f4123c > j10) {
                zC = false;
            } else {
                int i11 = (int) (andIncrement2 % ((long) j.f5888f));
                Ja.a aVar = j.b;
                AtomicReferenceArray atomicReferenceArray = kVar2.e;
                Object andSet = atomicReferenceArray.getAndSet(i11, aVar);
                if (andSet == null) {
                    int i12 = j.f5886a;
                    int i13 = 0;
                    while (true) {
                        if (i13 >= i12) {
                            Ja.a aVar2 = j.b;
                            Ja.a aVar3 = j.d;
                            while (true) {
                                if (atomicReferenceArray.compareAndSet(i11, aVar2, aVar3)) {
                                    z4 = true;
                                    break;
                                } else if (atomicReferenceArray.get(i11) != aVar2) {
                                    break;
                                }
                            }
                            zC = true ^ z4;
                        } else if (atomicReferenceArray.get(i11) == j.f5887c) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                } else if (andSet != j.e) {
                    if (andSet instanceof InterfaceC0839i) {
                        InterfaceC0839i interfaceC0839i = (InterfaceC0839i) andSet;
                        Ja.a aVarR = interfaceC0839i.r(s.f9920a, this.f5885a);
                        if (aVarR != null) {
                            interfaceC0839i.o(aVarR);
                        }
                    } else {
                        if (!(andSet instanceof Mg.b)) {
                            throw new IllegalStateException(("unexpected: " + andSet).toString());
                        }
                        zC = ((Mg.b) andSet).c(this, s.f9920a);
                    }
                }
            }
        } while (!zC);
    }
}
