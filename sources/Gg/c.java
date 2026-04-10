package Gg;

import A.C0535a3;
import A.C0644w3;
import A.M2;
import Eg.C0843k;
import Eg.InterfaceC0839i;
import Eg.M0;
import Gg.l;
import Jg.AbstractC0895b;
import Jg.C0894a;
import af.InterfaceC1188e;
import bf.EnumC1371a;
import cf.AbstractC1446c;
import com.google.common.primitives.Longs;
import com.hannto.avocado.lib.RequestListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.internal.H;
import miuix.smartaction.SmartAction;

/* JADX INFO: loaded from: classes6.dex */
public class c<E> implements h<E> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3160c = AtomicLongFieldUpdater.newUpdater(c.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater d = AtomicLongFieldUpdater.newUpdater(c.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(c.class, "bufferEnd$volatile");

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f3161f = AtomicLongFieldUpdater.newUpdater(c.class, "completedExpandBuffersAndPauseFlag$volatile");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3162g = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "sendSegment$volatile");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3163h = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "receiveSegment$volatile");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3164i = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "bufferEndSegment$volatile");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3165j = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_closeCause$volatile");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f3166k = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3167a;
    public final lf.l<E, We.s> b;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public final class a implements j<E>, M0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f3168a = g.f3183p;
        public C0843k<? super Boolean> b;

        /* JADX DEBUG: Incorrect args count in method signature: ()V */
        public a() {
        }

        @Override // Gg.j
        public final Object a(AbstractC1446c abstractC1446c) throws Throwable {
            m<E> mVar;
            Boolean bool;
            m<E> mVar2;
            Object obj = this.f3168a;
            boolean z4 = true;
            if (obj == g.f3183p || obj == g.f3179l) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = c.f3163h;
                c<E> cVar = c.this;
                m<E> mVar3 = (m) atomicReferenceFieldUpdater.get(cVar);
                while (true) {
                    cVar.getClass();
                    if (cVar.u(c.f3160c.get(cVar), true)) {
                        this.f3168a = g.f3179l;
                        Throwable thM = cVar.m();
                        if (thM != null) {
                            int i10 = Jg.v.f4124a;
                            throw thM;
                        }
                        z4 = false;
                    } else {
                        long andIncrement = c.d.getAndIncrement(cVar);
                        long j10 = g.b;
                        long j11 = andIncrement / j10;
                        int i11 = (int) (andIncrement % j10);
                        if (mVar3.f4123c != j11) {
                            m<E> mVarL = cVar.l(j11, mVar3);
                            if (mVarL == null) {
                                continue;
                            } else {
                                mVar = mVarL;
                            }
                        } else {
                            mVar = mVar3;
                        }
                        Object objE = cVar.E(mVar, i11, andIncrement, null);
                        Ja.a aVar = g.f3180m;
                        if (objE == aVar) {
                            throw new IllegalStateException("unreachable");
                        }
                        Ja.a aVar2 = g.f3182o;
                        if (objE == aVar2) {
                            if (andIncrement < cVar.r()) {
                                mVar.b();
                            }
                            mVar3 = mVar;
                        } else {
                            if (objE == g.f3181n) {
                                c<E> cVar2 = c.this;
                                C0843k<? super Boolean> c0843kT = C0535a3.t(Ae.b.m(abstractC1446c));
                                try {
                                    this.b = c0843kT;
                                    m<E> mVar4 = mVar;
                                    Object objE2 = cVar2.E(mVar, i11, andIncrement, this);
                                    if (objE2 == aVar) {
                                        b(mVar4, i11);
                                    } else {
                                        Gg.b bVar = null;
                                        lf.l<E, We.s> lVar = cVar2.b;
                                        if (objE2 == aVar2) {
                                            if (andIncrement < cVar2.r()) {
                                                mVar4.b();
                                            }
                                            m<E> mVar5 = (m) c.f3163h.get(cVar2);
                                            while (true) {
                                                if (cVar2.u(c.f3160c.get(cVar2), true)) {
                                                    C0843k<? super Boolean> c0843k = this.b;
                                                    kotlin.jvm.internal.l.c(c0843k);
                                                    this.b = null;
                                                    this.f3168a = g.f3179l;
                                                    Throwable thM2 = cVar.m();
                                                    if (thM2 == null) {
                                                        c0843k.resumeWith(Boolean.FALSE);
                                                    } else {
                                                        c0843k.resumeWith(We.l.a(thM2));
                                                    }
                                                } else {
                                                    long andIncrement2 = c.d.getAndIncrement(cVar2);
                                                    long j12 = g.b;
                                                    long j13 = andIncrement2 / j12;
                                                    int i12 = (int) (andIncrement2 % j12);
                                                    if (mVar5.f4123c != j13) {
                                                        m<E> mVarL2 = cVar2.l(j13, mVar5);
                                                        if (mVarL2 != null) {
                                                            mVar2 = mVarL2;
                                                        }
                                                    } else {
                                                        mVar2 = mVar5;
                                                    }
                                                    Object objE3 = cVar2.E(mVar2, i12, andIncrement2, this);
                                                    if (objE3 == g.f3180m) {
                                                        b(mVar2, i12);
                                                        break;
                                                    }
                                                    if (objE3 == g.f3182o) {
                                                        if (andIncrement2 < cVar2.r()) {
                                                            mVar2.b();
                                                        }
                                                        mVar5 = mVar2;
                                                    } else {
                                                        if (objE3 == g.f3181n) {
                                                            throw new IllegalStateException("unexpected");
                                                        }
                                                        mVar2.b();
                                                        this.f3168a = objE3;
                                                        this.b = null;
                                                        bool = Boolean.TRUE;
                                                        if (lVar != null) {
                                                            bVar = new Gg.b(lVar, objE3);
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            mVar4.b();
                                            this.f3168a = objE2;
                                            this.b = null;
                                            bool = Boolean.TRUE;
                                            if (lVar != null) {
                                                bVar = new Gg.b(lVar, objE2);
                                            }
                                        }
                                        c0843kT.h(bool, bVar);
                                    }
                                    Object objQ = c0843kT.q();
                                    EnumC1371a enumC1371a = EnumC1371a.f11494a;
                                    return objQ;
                                } catch (Throwable th2) {
                                    c0843kT.z();
                                    throw th2;
                                }
                            }
                            mVar.b();
                            this.f3168a = objE;
                        }
                    }
                }
            }
            return Boolean.valueOf(z4);
        }

        @Override // Eg.M0
        public final void b(Jg.u<?> uVar, int i10) {
            C0843k<? super Boolean> c0843k = this.b;
            if (c0843k != null) {
                c0843k.b(uVar, i10);
            }
        }

        @Override // Gg.j
        public final E next() throws Throwable {
            E e = (E) this.f3168a;
            Ja.a aVar = g.f3183p;
            if (e == aVar) {
                throw new IllegalStateException("`hasNext()` has not been invoked");
            }
            this.f3168a = aVar;
            if (e != g.f3179l) {
                return e;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater = c.f3160c;
            Throwable thO = c.this.o();
            int i10 = Jg.v.f4124a;
            throw thO;
        }
    }

    public static final class b implements M0 {
        @Override // Eg.M0
        public final void b(Jg.u<?> uVar, int i10) {
            throw null;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r8v0, resolved type: lf.l<? super E, We.s> */
    /* JADX WARN: Multi-variable type inference failed */
    public c(int i10, lf.l<? super E, We.s> lVar) {
        this.f3167a = i10;
        this.b = lVar;
        if (i10 < 0) {
            throw new IllegalArgumentException(K2.j.g(i10, "Invalid channel capacity: ", ", should be >=0").toString());
        }
        m<Object> mVar = g.f3171a;
        this.bufferEnd$volatile = i10 != 0 ? i10 != Integer.MAX_VALUE ? i10 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = e.get(this);
        m<Object> mVar2 = new m<>(0L, null, this, 3);
        this.sendSegment$volatile = mVar2;
        this.receiveSegment$volatile = mVar2;
        if (w()) {
            mVar2 = g.f3171a;
            kotlin.jvm.internal.l.d(mVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment$volatile = mVar2;
        this._closeCause$volatile = g.f3186s;
    }

    public static final m b(c cVar, long j10, m mVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        long j12;
        cVar.getClass();
        m<Object> mVar2 = g.f3171a;
        f fVar = f.f3170a;
        loop0: while (true) {
            objA = C0894a.a(mVar, j10, fVar);
            if (!Bg.l.p(objA)) {
                Jg.u uVarO = Bg.l.o(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3162g;
                    Jg.u uVar = (Jg.u) atomicReferenceFieldUpdater.get(cVar);
                    if (uVar.f4123c >= uVarO.f4123c) {
                        break loop0;
                    }
                    if (!uVarO.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(cVar, uVar, uVarO)) {
                        if (atomicReferenceFieldUpdater.get(cVar) != uVar) {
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
        boolean zP = Bg.l.p(objA);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
        if (zP) {
            cVar.n();
            if (mVar.f4123c * ((long) g.b) >= atomicLongFieldUpdater2.get(cVar)) {
                return null;
            }
            mVar.b();
            return null;
        }
        m mVar3 = (m) Bg.l.o(objA);
        long j13 = mVar3.f4123c;
        if (j13 <= j10) {
            return mVar3;
        }
        long j14 = ((long) g.b) * j13;
        do {
            atomicLongFieldUpdater = f3160c;
            j11 = atomicLongFieldUpdater.get(cVar);
            j12 = 1152921504606846975L & j11;
            if (j12 >= j14) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(cVar, j11, j12 + (((long) ((int) (j11 >> 60))) << 60)));
        if (j13 * ((long) g.b) >= atomicLongFieldUpdater2.get(cVar)) {
            return null;
        }
        mVar3.b();
        return null;
    }

    public static final void c(c cVar, Object obj, C0843k c0843k) {
        lf.l<E, We.s> lVar = cVar.b;
        if (lVar != null) {
            Ag.d.d(lVar, obj, c0843k.e);
        }
        c0843k.resumeWith(We.l.a(cVar.p()));
    }

    public static final int d(c cVar, m mVar, int i10, Object obj, long j10, Object obj2, boolean z4) {
        cVar.getClass();
        mVar.n(i10, obj);
        if (z4) {
            return cVar.F(mVar, i10, obj, j10, obj2, z4);
        }
        Object objL = mVar.l(i10);
        if (objL == null) {
            if (cVar.e(j10)) {
                if (mVar.k(i10, null, g.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (mVar.k(i10, null, obj2)) {
                    return 2;
                }
            }
        } else if (objL instanceof M0) {
            mVar.n(i10, null);
            if (cVar.C(objL, obj)) {
                mVar.o(i10, g.f3176i);
                return 0;
            }
            Ja.a aVar = g.f3178k;
            if (mVar.f3191f.getAndSet((i10 * 2) + 1, aVar) != aVar) {
                mVar.m(i10, true);
            }
            return 5;
        }
        return cVar.F(mVar, i10, obj, j10, obj2, z4);
    }

    public static void t(c cVar) {
        cVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3161f;
        if ((atomicLongFieldUpdater.addAndGet(cVar, 1L) & Longs.MAX_POWER_OF_TWO) != 0) {
            while ((atomicLongFieldUpdater.get(cVar) & Longs.MAX_POWER_OF_TWO) != 0) {
            }
        }
    }

    public final Object A(InterfaceC1188e interfaceC1188e, Object obj) throws Throwable {
        J6.z zVarF;
        C0843k c0843k = new C0843k(1, Ae.b.m(interfaceC1188e));
        c0843k.s();
        lf.l<E, We.s> lVar = this.b;
        if (lVar == null || (zVarF = Ag.d.f(lVar, obj, null)) == null) {
            c0843k.resumeWith(We.l.a(p()));
        } else {
            M2.c(zVarF, p());
            c0843k.resumeWith(We.l.a(zVarF));
        }
        Object objQ = c0843k.q();
        return objQ == EnumC1371a.f11494a ? objQ : We.s.f9920a;
    }

    public final void B(M0 m02, boolean z4) {
        if (m02 instanceof b) {
            ((b) m02).getClass();
            throw null;
        }
        if (m02 instanceof InterfaceC0839i) {
            ((InterfaceC1188e) m02).resumeWith(We.l.a(z4 ? o() : p()));
            return;
        }
        if (m02 instanceof w) {
            ((w) m02).getClass();
            m();
            throw null;
        }
        if (!(m02 instanceof a)) {
            if (m02 instanceof Mg.b) {
                ((Mg.b) m02).c(this, g.f3179l);
                return;
            } else {
                throw new IllegalStateException(("Unexpected waiter: " + m02).toString());
            }
        }
        a aVar = (a) m02;
        C0843k<? super Boolean> c0843k = aVar.b;
        kotlin.jvm.internal.l.c(c0843k);
        aVar.b = null;
        aVar.f3168a = g.f3179l;
        Throwable thM = c.this.m();
        if (thM == null) {
            c0843k.resumeWith(Boolean.FALSE);
        } else {
            c0843k.resumeWith(We.l.a(thM));
        }
    }

    public final boolean C(Object obj, E e2) {
        if (obj instanceof Mg.b) {
            return ((Mg.b) obj).c(this, e2);
        }
        boolean z4 = obj instanceof w;
        lf.l<E, We.s> lVar = this.b;
        if (z4) {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveCatching<E of kotlinx.coroutines.channels.BufferedChannel>");
            ((w) obj).getClass();
            g.a(null, new l(e2), lVar != null ? new e(3, this, c.class, "onCancellationChannelResultImplDoNotCall", "onCancellationChannelResultImplDoNotCall-5_sEAP8(Ljava/lang/Throwable;Ljava/lang/Object;Lkotlin/coroutines/CoroutineContext;)V", 0) : null);
            throw null;
        }
        if (!(obj instanceof a)) {
            if (obj instanceof InterfaceC0839i) {
                kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
                return g.a((InterfaceC0839i) obj, e2, lVar != null ? new d(this) : null);
            }
            throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C0843k<? super Boolean> c0843k = aVar.b;
        kotlin.jvm.internal.l.c(c0843k);
        aVar.b = null;
        aVar.f3168a = e2;
        Boolean bool = Boolean.TRUE;
        lf.l<E, We.s> lVar2 = c.this.b;
        return g.a(c0843k, bool, lVar2 != null ? new Gg.b(lVar2, e2) : null);
    }

    public final boolean D(Object obj, m<E> mVar, int i10) {
        Mg.d dVar;
        if (obj instanceof InterfaceC0839i) {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return g.a((InterfaceC0839i) obj, We.s.f9920a, null);
        }
        if (!(obj instanceof Mg.b)) {
            if (obj instanceof b) {
                ((b) obj).getClass();
                g.a(null, Boolean.TRUE, null);
                throw null;
            }
            throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.selects.SelectImplementation<*>");
        We.s sVar = We.s.f9920a;
        int iD = ((Mg.a) obj).d(this);
        if (iD == 0) {
            dVar = Mg.d.f5575a;
        } else if (iD == 1) {
            dVar = Mg.d.b;
        } else if (iD == 2) {
            dVar = Mg.d.f5576c;
        } else {
            if (iD != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + iD).toString());
            }
            dVar = Mg.d.d;
        }
        if (dVar == Mg.d.b) {
            mVar.n(i10, null);
        }
        return dVar == Mg.d.f5575a;
    }

    public final Object E(m<E> mVar, int i10, long j10, Object obj) {
        Object objL = mVar.l(i10);
        AtomicReferenceArray atomicReferenceArray = mVar.f3191f;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3160c;
        if (objL == null) {
            if (j10 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return g.f3181n;
                }
                if (mVar.k(i10, objL, obj)) {
                    i();
                    return g.f3180m;
                }
            }
        } else if (objL == g.d && mVar.k(i10, objL, g.f3176i)) {
            i();
            Object obj2 = atomicReferenceArray.get(i10 * 2);
            mVar.n(i10, null);
            return obj2;
        }
        while (true) {
            Object objL2 = mVar.l(i10);
            if (objL2 == null || objL2 == g.e) {
                if (j10 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (mVar.k(i10, objL2, g.f3175h)) {
                        i();
                        return g.f3182o;
                    }
                } else {
                    if (obj == null) {
                        return g.f3181n;
                    }
                    if (mVar.k(i10, objL2, obj)) {
                        i();
                        return g.f3180m;
                    }
                }
            } else {
                if (objL2 != g.d) {
                    Ja.a aVar = g.f3177j;
                    if (objL2 != aVar && objL2 != g.f3175h) {
                        if (objL2 == g.f3179l) {
                            i();
                            return g.f3182o;
                        }
                        if (objL2 != g.f3174g && mVar.k(i10, objL2, g.f3173f)) {
                            boolean z4 = objL2 instanceof z;
                            if (z4) {
                                objL2 = ((z) objL2).f3198a;
                            }
                            if (D(objL2, mVar, i10)) {
                                mVar.o(i10, g.f3176i);
                                i();
                                Object obj3 = atomicReferenceArray.get(i10 * 2);
                                mVar.n(i10, null);
                                return obj3;
                            }
                            mVar.o(i10, aVar);
                            mVar.i();
                            if (z4) {
                                i();
                            }
                            return g.f3182o;
                        }
                    }
                    return g.f3182o;
                }
                if (mVar.k(i10, objL2, g.f3176i)) {
                    i();
                    Object obj4 = atomicReferenceArray.get(i10 * 2);
                    mVar.n(i10, null);
                    return obj4;
                }
            }
        }
    }

    public final int F(m<E> mVar, int i10, E e2, long j10, Object obj, boolean z4) {
        while (true) {
            Object objL = mVar.l(i10);
            if (objL == null) {
                if (!e(j10) || z4) {
                    if (z4) {
                        if (mVar.k(i10, null, g.f3177j)) {
                            mVar.i();
                            return 4;
                        }
                    } else {
                        if (obj == null) {
                            return 3;
                        }
                        if (mVar.k(i10, null, obj)) {
                            return 2;
                        }
                    }
                } else if (mVar.k(i10, null, g.d)) {
                    return 1;
                }
            } else {
                if (objL != g.e) {
                    Ja.a aVar = g.f3178k;
                    if (objL == aVar) {
                        mVar.n(i10, null);
                        return 5;
                    }
                    if (objL == g.f3175h) {
                        mVar.n(i10, null);
                        return 5;
                    }
                    if (objL == g.f3179l) {
                        mVar.n(i10, null);
                        n();
                        return 4;
                    }
                    mVar.n(i10, null);
                    if (objL instanceof z) {
                        objL = ((z) objL).f3198a;
                    }
                    if (C(objL, e2)) {
                        mVar.o(i10, g.f3176i);
                        return 0;
                    }
                    if (mVar.f3191f.getAndSet((i10 * 2) + 1, aVar) == aVar) {
                        return 5;
                    }
                    mVar.m(i10, true);
                    return 5;
                }
                if (mVar.k(i10, objL, g.d)) {
                    return 1;
                }
            }
        }
    }

    public final void G(long j10) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        long j12;
        if (w()) {
            return;
        }
        do {
            atomicLongFieldUpdater = e;
        } while (atomicLongFieldUpdater.get(this) <= j10);
        int i10 = g.f3172c;
        int i11 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3161f;
            if (i11 >= i10) {
                do {
                    j11 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j11, Longs.MAX_POWER_OF_TWO + (j11 & 4611686018427387903L)));
                while (true) {
                    long j13 = atomicLongFieldUpdater.get(this);
                    long j14 = atomicLongFieldUpdater2.get(this);
                    long j15 = j14 & 4611686018427387903L;
                    boolean z4 = (j14 & Longs.MAX_POWER_OF_TWO) != 0;
                    if (j13 == j15 && j13 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z4) {
                        atomicLongFieldUpdater2.compareAndSet(this, j14, j15 + Longs.MAX_POWER_OF_TWO);
                    }
                }
                do {
                    j12 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j12, j12 & 4611686018427387903L));
                return;
            }
            long j16 = atomicLongFieldUpdater.get(this);
            if (j16 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j16 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i11++;
            }
        }
    }

    @Override // Gg.x
    public final void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        f(cancellationException, true);
    }

    public final boolean e(long j10) {
        return j10 < e.get(this) || j10 < d.get(this) + ((long) this.f3167a);
    }

    public final boolean f(Throwable th2, boolean z4) {
        boolean z7;
        long j10;
        long j11;
        long j12;
        Object obj;
        long j13;
        long j14;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3160c;
        if (z4) {
            do {
                j14 = atomicLongFieldUpdater.get(this);
                if (((int) (j14 >> 60)) != 0) {
                    break;
                }
                m<Object> mVar = g.f3171a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j14, (((long) 1) << 60) + (j14 & 1152921504606846975L)));
        }
        Ja.a aVar = g.f3186s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3165j;
            if (atomicReferenceFieldUpdater.compareAndSet(this, aVar, th2)) {
                z7 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != aVar) {
                z7 = false;
                break;
            }
        }
        if (z4) {
            do {
                j13 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j13, (((long) 3) << 60) + (j13 & 1152921504606846975L)));
        } else {
            do {
                j10 = atomicLongFieldUpdater.get(this);
                int i10 = (int) (j10 >> 60);
                if (i10 == 0) {
                    j11 = j10 & 1152921504606846975L;
                    j12 = 2;
                } else {
                    if (i10 != 1) {
                        break;
                    }
                    j11 = j10 & 1152921504606846975L;
                    j12 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j10, (j12 << 60) + j11));
        }
        n();
        if (z7) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3166k;
                obj = atomicReferenceFieldUpdater2.get(this);
                Ja.a aVar2 = obj == null ? g.f3184q : g.f3185r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj, aVar2)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                H.d(1, obj);
                ((lf.l) obj).invoke(m());
            }
        }
        return z7;
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x008f, code lost:
    
        r1 = (Gg.m) ((Jg.AbstractC0895b) Jg.AbstractC0895b.b.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m<E> g(long j10) {
        Object objN;
        long j11;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f3164i.get(this);
        m mVar = (m) f3162g.get(this);
        if (mVar.f4123c > ((m) obj).f4123c) {
            obj = mVar;
        }
        m mVar2 = (m) f3163h.get(this);
        if (mVar2.f4123c > ((m) obj).f4123c) {
            obj = mVar2;
        }
        AbstractC0895b abstractC0895b = (AbstractC0895b) obj;
        loop0: while (true) {
            abstractC0895b.getClass();
            Object obj2 = AbstractC0895b.f4096a.get(abstractC0895b);
            Ja.a aVar = C0894a.f4095a;
            objN = null;
            if (obj2 == aVar) {
                break;
            }
            AbstractC0895b abstractC0895b2 = (AbstractC0895b) obj2;
            if (abstractC0895b2 == null) {
                do {
                    atomicReferenceFieldUpdater = AbstractC0895b.f4096a;
                    if (atomicReferenceFieldUpdater.compareAndSet(abstractC0895b, null, aVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(abstractC0895b) == null);
            } else {
                abstractC0895b = abstractC0895b2;
            }
        }
        m<E> mVar3 = (m) abstractC0895b;
        if (v()) {
            m<E> mVar4 = mVar3;
            loop2: do {
                int i10 = g.b - 1;
                while (true) {
                    if (-1 >= i10) {
                        break;
                    }
                    j11 = (mVar4.f4123c * ((long) g.b)) + ((long) i10);
                    if (j11 < d.get(this)) {
                        break loop2;
                    }
                    while (true) {
                        Object objL = mVar4.l(i10);
                        if (objL != null && objL != g.e) {
                            if (objL == g.d) {
                                break loop2;
                            }
                        } else {
                            if (mVar4.k(i10, objL, g.f3179l)) {
                                mVar4.i();
                                break;
                            }
                        }
                    }
                    i10--;
                }
            } while (mVar4 != null);
            j11 = -1;
            if (j11 != -1) {
                h(j11);
            }
        }
        loop5: for (m<E> mVar5 = mVar3; mVar5 != null; mVar5 = (m) ((AbstractC0895b) AbstractC0895b.b.get(mVar5))) {
            for (int i11 = g.b - 1; -1 < i11; i11--) {
                if ((mVar5.f4123c * ((long) g.b)) + ((long) i11) < j10) {
                    break loop5;
                }
                while (true) {
                    Object objL2 = mVar5.l(i11);
                    if (objL2 != null && objL2 != g.e) {
                        if (!(objL2 instanceof z)) {
                            if (!(objL2 instanceof M0)) {
                                break;
                            }
                            if (mVar5.k(i11, objL2, g.f3179l)) {
                                objN = Ti.b.n(objN, objL2);
                                mVar5.m(i11, true);
                                break;
                            }
                        } else {
                            if (mVar5.k(i11, objL2, g.f3179l)) {
                                objN = Ti.b.n(objN, ((z) objL2).f3198a);
                                mVar5.m(i11, true);
                                break;
                            }
                        }
                    } else {
                        if (mVar5.k(i11, objL2, g.f3179l)) {
                            mVar5.i();
                            break;
                        }
                    }
                }
            }
        }
        if (objN != null) {
            if (objN instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objN;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    B((M0) arrayList.get(size), true);
                }
            } else {
                B((M0) objN, true);
            }
        }
        return mVar3;
    }

    public final void h(long j10) {
        J6.z zVarF;
        m<E> mVar = (m) f3163h.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = d;
            long j11 = atomicLongFieldUpdater.get(this);
            if (j10 < Math.max(((long) this.f3167a) + j11, e.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j11, j11 + 1)) {
                long j12 = g.b;
                long j13 = j11 / j12;
                int i10 = (int) (j11 % j12);
                if (mVar.f4123c != j13) {
                    m<E> mVarL = l(j13, mVar);
                    if (mVarL == null) {
                        continue;
                    } else {
                        mVar = mVarL;
                    }
                }
                Object objE = E(mVar, i10, j11, null);
                if (objE != g.f3182o) {
                    mVar.b();
                    lf.l<E, We.s> lVar = this.b;
                    if (lVar != null && (zVarF = Ag.d.f(lVar, objE, null)) != null) {
                        throw zVarF;
                    }
                } else if (j11 < r()) {
                    mVar.b();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x0195, code lost:
    
        t(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0198, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void i() {
        Object objA;
        if (w()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3164i;
        m<E> mVar = (m) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = e.getAndIncrement(this);
            long j10 = andIncrement / ((long) g.b);
            if (r() <= andIncrement) {
                if (mVar.f4123c < j10 && mVar.c() != 0) {
                    y(j10, mVar);
                }
                t(this);
                return;
            }
            if (mVar.f4123c != j10) {
                f fVar = f.f3170a;
                while (true) {
                    objA = C0894a.a(mVar, j10, fVar);
                    if (!Bg.l.p(objA)) {
                        Jg.u uVarO = Bg.l.o(objA);
                        while (true) {
                            Jg.u uVar = (Jg.u) atomicReferenceFieldUpdater.get(this);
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
                m<E> mVar2 = null;
                if (Bg.l.p(objA)) {
                    n();
                    y(j10, mVar);
                    t(this);
                } else {
                    m<E> mVar3 = (m) Bg.l.o(objA);
                    long j11 = mVar3.f4123c;
                    if (j11 > j10) {
                        long j12 = j11 * ((long) g.b);
                        if (e.compareAndSet(this, andIncrement + 1, j12)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f3161f;
                            if ((atomicLongFieldUpdater.addAndGet(this, j12 - andIncrement) & Longs.MAX_POWER_OF_TWO) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & Longs.MAX_POWER_OF_TWO) != 0) {
                                }
                            }
                        } else {
                            t(this);
                        }
                    } else {
                        mVar2 = mVar3;
                    }
                }
                if (mVar2 == null) {
                    continue;
                } else {
                    mVar = mVar2;
                }
            }
            int i10 = (int) (andIncrement % ((long) g.b));
            Object objL = mVar.l(i10);
            boolean z4 = objL instanceof M0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
            if (!z4 || andIncrement < atomicLongFieldUpdater2.get(this) || !mVar.k(i10, objL, g.f3174g)) {
                while (true) {
                    Object objL2 = mVar.l(i10);
                    if (!(objL2 instanceof M0)) {
                        if (objL2 != g.f3177j) {
                            if (objL2 != null) {
                                if (objL2 == g.d || objL2 == g.f3175h || objL2 == g.f3176i || objL2 == g.f3178k || objL2 == g.f3179l) {
                                    break loop0;
                                }
                                if (objL2 != g.f3173f) {
                                    throw new IllegalStateException(("Unexpected cell state: " + objL2).toString());
                                }
                            } else if (mVar.k(i10, objL2, g.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (mVar.k(i10, objL2, new z((M0) objL2))) {
                            break loop0;
                        }
                    } else if (mVar.k(i10, objL2, g.f3174g)) {
                        if (D(objL2, mVar, i10)) {
                            mVar.o(i10, g.d);
                            break;
                        } else {
                            mVar.o(i10, g.f3177j);
                            mVar.i();
                        }
                    }
                }
            } else if (D(objL, mVar, i10)) {
                mVar.o(i10, g.d);
                break;
            } else {
                mVar.o(i10, g.f3177j);
                mVar.i();
                t(this);
            }
        }
    }

    @Override // Gg.x
    public final j<E> iterator() {
        return new a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:?, code lost:
    
        return We.s.f9920a;
     */
    @Override // Gg.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object j(E e2) {
        m mVar;
        m mVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f3160c;
        boolean z4 = u(atomicLongFieldUpdater.get(this), false) ? false : !e(r0 & 1152921504606846975L);
        l.b bVar = l.b;
        if (!z4) {
            RequestListener requestListener = g.f3177j;
            m mVar3 = (m) f3162g.get(this);
            while (true) {
                long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
                long j10 = andIncrement & 1152921504606846975L;
                boolean zU = u(andIncrement, false);
                int i10 = g.b;
                long j11 = i10;
                long j12 = j10 / j11;
                int i11 = (int) (j10 % j11);
                if (mVar3.f4123c != j12) {
                    m mVarB = b(this, j12, mVar3);
                    if (mVarB != null) {
                        mVar = mVarB;
                    } else if (zU) {
                        return new l.a(p());
                    }
                } else {
                    mVar = mVar3;
                }
                m mVar4 = mVar;
                int iD = d(this, mVar, i11, e2, j10, requestListener, zU);
                if (iD == 0) {
                    mVar4.b();
                    break;
                }
                if (iD == 1) {
                    break;
                }
                if (iD == 2) {
                    if (zU) {
                        mVar4.i();
                        return new l.a(p());
                    }
                    M0 m02 = requestListener instanceof M0 ? (M0) requestListener : null;
                    if (m02 != null) {
                        mVar2 = mVar4;
                        m02.b(mVar2, i11 + i10);
                    } else {
                        mVar2 = mVar4;
                    }
                    mVar2.i();
                    return bVar;
                }
                if (iD == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iD == 4) {
                    if (j10 < d.get(this)) {
                        mVar4.b();
                    }
                    return new l.a(p());
                }
                if (iD == 5) {
                    mVar4.b();
                }
                mVar3 = mVar4;
            }
        } else {
            return bVar;
        }
    }

    @Override // Gg.x
    public final Object k() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        long j10 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f3160c;
        long j11 = atomicLongFieldUpdater2.get(this);
        if (u(j11, true)) {
            return new l.a(m());
        }
        long j12 = j11 & 1152921504606846975L;
        Object obj = l.b;
        if (j10 >= j12) {
            return obj;
        }
        RequestListener requestListener = g.f3178k;
        m<E> mVar = (m) f3163h.get(this);
        while (!u(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j13 = g.b;
            long j14 = andIncrement / j13;
            int i10 = (int) (andIncrement % j13);
            if (mVar.f4123c != j14) {
                m<E> mVarL = l(j14, mVar);
                if (mVarL == null) {
                    continue;
                } else {
                    mVar = mVarL;
                }
            }
            Object objE = E(mVar, i10, andIncrement, requestListener);
            if (objE == g.f3180m) {
                M0 m02 = requestListener instanceof M0 ? (M0) requestListener : null;
                if (m02 != null) {
                    m02.b(mVar, i10);
                }
                G(andIncrement);
                mVar.i();
            } else if (objE == g.f3182o) {
                if (andIncrement < r()) {
                    mVar.b();
                }
            } else {
                if (objE == g.f3181n) {
                    throw new IllegalStateException("unexpected");
                }
                mVar.b();
                obj = objE;
            }
            return obj;
        }
        return new l.a(m());
    }

    public final m<E> l(long j10, m<E> mVar) {
        Object objA;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j11;
        m<Object> mVar2 = g.f3171a;
        f fVar = f.f3170a;
        loop0: while (true) {
            objA = C0894a.a(mVar, j10, fVar);
            if (!Bg.l.p(objA)) {
                Jg.u uVarO = Bg.l.o(objA);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3163h;
                    Jg.u uVar = (Jg.u) atomicReferenceFieldUpdater.get(this);
                    if (uVar.f4123c >= uVarO.f4123c) {
                        break loop0;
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
        if (Bg.l.p(objA)) {
            n();
            if (mVar.f4123c * ((long) g.b) >= r()) {
                return null;
            }
            mVar.b();
            return null;
        }
        m<E> mVar3 = (m) Bg.l.o(objA);
        boolean zW = w();
        long j12 = mVar3.f4123c;
        if (!zW && j10 <= e.get(this) / ((long) g.b)) {
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f3164i;
                Jg.u uVar2 = (Jg.u) atomicReferenceFieldUpdater2.get(this);
                if (uVar2.f4123c >= j12 || !mVar3.j()) {
                    break;
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, uVar2, mVar3)) {
                    if (atomicReferenceFieldUpdater2.get(this) != uVar2) {
                        if (mVar3.f()) {
                            mVar3.e();
                        }
                    }
                }
                if (uVar2.f()) {
                    uVar2.e();
                }
            }
        }
        if (j12 <= j10) {
            return mVar3;
        }
        long j13 = ((long) g.b) * j12;
        do {
            atomicLongFieldUpdater = d;
            j11 = atomicLongFieldUpdater.get(this);
            if (j11 >= j13) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j11, j13));
        if (j12 * ((long) g.b) >= r()) {
            return null;
        }
        mVar3.b();
        return null;
    }

    public final Throwable m() {
        return (Throwable) f3165j.get(this);
    }

    @Override // Gg.y
    public final boolean n() {
        return u(f3160c.get(this), false);
    }

    public final Throwable o() {
        Throwable thM = m();
        return thM == null ? new o("Channel was closed") : thM;
    }

    public final Throwable p() {
        Throwable thM = m();
        return thM == null ? new p("Channel was closed") : thM;
    }

    @Override // Gg.y
    public final void q(s sVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = f3166k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, sVar)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            Ja.a aVar = g.f3184q;
            if (obj != aVar) {
                if (obj == g.f3185r) {
                    throw new IllegalStateException("Another handler was already registered and successfully invoked");
                }
                throw new IllegalStateException(("Another handler is already registered: " + obj).toString());
            }
            Ja.a aVar2 = g.f3185r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, aVar, aVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != aVar) {
                    break;
                }
            }
            sVar.invoke(m());
            return;
        }
    }

    public final long r() {
        return f3160c.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:114:0x01c6, code lost:
    
        return We.s.f9920a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00e6, code lost:
    
        r5 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00e8, code lost:
    
        c(r25, r27, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00eb, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00ee, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ef, code lost:
    
        r1 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0136, code lost:
    
        if (r22 >= r5.get(r25)) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0138, code lost:
    
        r20.b();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x013b, code lost:
    
        r1 = r26;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r1v10, types: [Eg.k] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v9 */
    @Override // Gg.y
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object s(InterfaceC1188e interfaceC1188e, Object obj) throws Throwable {
        m mVar;
        ?? r12;
        int iD;
        C0843k c0843k;
        We.s sVar;
        Object objQ;
        EnumC1371a enumC1371a;
        C0843k c0843k2;
        m mVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3162g;
        m mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3160c;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j10 = andIncrement & 1152921504606846975L;
            boolean zU = u(andIncrement, false);
            int i10 = g.b;
            long j11 = i10;
            long j12 = j10 / j11;
            int i11 = (int) (j10 % j11);
            if (mVar3.f4123c != j12) {
                m mVarB = b(this, j12, mVar3);
                if (mVarB != null) {
                    mVar = mVarB;
                } else if (zU) {
                    Object objA = A(interfaceC1188e, obj);
                    if (objA == EnumC1371a.f11494a) {
                        return objA;
                    }
                }
            } else {
                mVar = mVar3;
            }
            m mVar4 = mVar;
            int iD2 = d(this, mVar, i11, obj, j10, null, zU);
            if (iD2 == 0) {
                mVar4.b();
                break;
            }
            if (iD2 == 1) {
                break;
            }
            if (iD2 != 2) {
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
                if (iD2 == 3) {
                    C0843k c0843kT = C0535a3.t(Ae.b.m(interfaceC1188e));
                    try {
                        iD = d(this, mVar4, i11, obj, j10, c0843kT, false);
                        try {
                        } catch (Throwable th2) {
                            th = th2;
                            r12 = iD;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        r12 = c0843kT;
                    }
                    if (iD == 0) {
                        c0843k = c0843kT;
                        mVar4.b();
                        sVar = We.s.f9920a;
                    } else if (iD != 1) {
                        if (iD != 2) {
                            if (iD != 4) {
                                if (iD != 5) {
                                    throw new IllegalStateException("unexpected");
                                }
                                mVar4.b();
                                m mVar5 = (m) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                    long j13 = andIncrement2 & 1152921504606846975L;
                                    boolean zU2 = u(andIncrement2, false);
                                    int i12 = g.b;
                                    long j14 = i12;
                                    long j15 = j13 / j14;
                                    int i13 = (int) (j13 % j14);
                                    if (mVar5.f4123c != j15) {
                                        try {
                                            m mVarB2 = b(this, j15, mVar5);
                                            if (mVarB2 != null) {
                                                c0843k2 = c0843kT;
                                                mVar2 = mVarB2;
                                            } else if (zU2) {
                                                break;
                                            }
                                        } catch (Throwable th4) {
                                            th = th4;
                                            C0843k c0843k3 = c0843kT;
                                        }
                                    } else {
                                        c0843k2 = c0843kT;
                                        mVar2 = mVar5;
                                    }
                                    c0843kT = c0843k2;
                                    m mVar6 = mVar2;
                                    int iD3 = d(this, mVar2, i13, obj, j13, c0843kT, zU2);
                                    if (iD3 == 0) {
                                        c0843k = c0843kT;
                                        mVar6.b();
                                        sVar = We.s.f9920a;
                                        break;
                                    }
                                    if (iD3 == 1) {
                                        c0843k = c0843kT;
                                        sVar = We.s.f9920a;
                                        break;
                                    }
                                    if (iD3 == 2) {
                                        c0843k = c0843kT;
                                        if (zU2) {
                                            mVar6.i();
                                        } else {
                                            c0843k.b(mVar6, i13 + i12);
                                        }
                                    } else {
                                        if (iD3 == 3) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        if (iD3 == 4) {
                                            break;
                                        }
                                        if (iD3 == 5) {
                                            mVar6.b();
                                        }
                                        mVar5 = mVar6;
                                    }
                                }
                                r12.z();
                                throw th;
                            }
                            c0843k = c0843kT;
                            if (j10 < atomicLongFieldUpdater2.get(this)) {
                                mVar4.b();
                            }
                            c(this, obj, c0843k);
                        } else {
                            c0843k = c0843kT;
                            c0843k.b(mVar4, i11 + i10);
                        }
                        objQ = c0843k.q();
                        enumC1371a = EnumC1371a.f11494a;
                        if (objQ != enumC1371a) {
                            objQ = We.s.f9920a;
                        }
                        if (objQ == enumC1371a) {
                            return objQ;
                        }
                    } else {
                        c0843k = c0843kT;
                        sVar = We.s.f9920a;
                    }
                    c0843k.resumeWith(sVar);
                    objQ = c0843k.q();
                    enumC1371a = EnumC1371a.f11494a;
                    if (objQ != enumC1371a) {
                    }
                    if (objQ == enumC1371a) {
                    }
                } else if (iD2 != 4) {
                    if (iD2 == 5) {
                        mVar4.b();
                    }
                    mVar3 = mVar4;
                } else {
                    if (j10 < atomicLongFieldUpdater2.get(this)) {
                        mVar4.b();
                    }
                    Object objA2 = A(interfaceC1188e, obj);
                    if (objA2 == EnumC1371a.f11494a) {
                        return objA2;
                    }
                }
            } else if (zU) {
                mVar4.i();
                Object objA3 = A(interfaceC1188e, obj);
                if (objA3 == EnumC1371a.f11494a) {
                    return objA3;
                }
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v3, resolved type: S */
    /* JADX DEBUG: Multi-variable search result rejected for r2v8, resolved type: Gg.m[] */
    /* JADX DEBUG: Multi-variable search result rejected for r3v1, resolved type: java.util.ArrayList */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x01b8, code lost:
    
        r3 = (Gg.m) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x01bf, code lost:
    
        if (r3 != null) goto L93;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String toString() {
        String string;
        StringBuilder sb2 = new StringBuilder();
        int i10 = (int) (f3160c.get(this) >> 60);
        if (i10 == 2) {
            sb2.append("closed,");
        } else if (i10 == 3) {
            sb2.append("cancelled,");
        }
        sb2.append("capacity=" + this.f3167a + ',');
        sb2.append("data=[");
        int i11 = 0;
        List listA = Xe.m.A(f3163h.get(this), f3162g.get(this), f3164i.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listA) {
            if (((m) obj) != g.f3171a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j10 = ((m) next).f4123c;
            do {
                Object next2 = it.next();
                long j11 = ((m) next2).f4123c;
                if (j10 > j11) {
                    next = next2;
                    j10 = j11;
                }
            } while (it.hasNext());
        }
        m mVar = (m) next;
        long j12 = d.get(this);
        long jR = r();
        loop2: while (true) {
            int i12 = g.b;
            int i13 = i11;
            while (true) {
                if (i13 >= i12) {
                    break;
                }
                long j13 = (mVar.f4123c * ((long) g.b)) + ((long) i13);
                if (j13 >= jR && j13 >= j12) {
                    break loop2;
                }
                Object objL = mVar.l(i13);
                Object obj2 = mVar.f3191f.get(i13 * 2);
                if (objL instanceof InterfaceC0839i) {
                    string = (j13 >= j12 || j13 < jR) ? (j13 >= jR || j13 < j12) ? "cont" : "send" : "receive";
                } else if (objL instanceof Mg.b) {
                    string = (j13 >= j12 || j13 < jR) ? (j13 >= jR || j13 < j12) ? SmartAction.Feature.SELECT : "onSend" : "onReceive";
                } else if (objL instanceof w) {
                    string = "receiveCatching";
                } else if (objL instanceof b) {
                    string = "sendBroadcast";
                } else if (objL instanceof z) {
                    string = "EB(" + objL + ')';
                } else if (kotlin.jvm.internal.l.a(objL, g.f3173f) || kotlin.jvm.internal.l.a(objL, g.f3174g)) {
                    string = "resuming_sender";
                } else if (objL == null || objL.equals(g.e) || objL.equals(g.f3176i) || objL.equals(g.f3175h) || objL.equals(g.f3178k) || objL.equals(g.f3177j) || objL.equals(g.f3179l)) {
                    i13++;
                } else {
                    string = objL.toString();
                }
                if (obj2 != null) {
                    sb2.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb2.append(string + ',');
                }
                i13++;
            }
            i11 = 0;
        }
        if (Cg.q.p0(sb2) == ',') {
            kotlin.jvm.internal.l.e(sb2.deleteCharAt(sb2.length() - 1), "deleteCharAt(...)");
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:58:0x00c6, code lost:
    
        r0 = (Gg.m) ((Jg.AbstractC0895b) Jg.AbstractC0895b.b.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean u(long j10, boolean z4) {
        int i10 = (int) (j10 >> 60);
        if (i10 == 0 || i10 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = d;
        if (i10 == 2) {
            g(j10 & 1152921504606846975L);
            if (z4) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3163h;
                    m<E> mVarL = (m) atomicReferenceFieldUpdater.get(this);
                    long j11 = atomicLongFieldUpdater.get(this);
                    if (r() <= j11) {
                        break;
                    }
                    long j12 = g.b;
                    long j13 = j11 / j12;
                    if (mVarL.f4123c != j13 && (mVarL = l(j13, mVarL)) == null) {
                        if (((m) atomicReferenceFieldUpdater.get(this)).f4123c < j13) {
                            break;
                        }
                    } else {
                        mVarL.b();
                        int i11 = (int) (j11 % j12);
                        while (true) {
                            Object objL = mVarL.l(i11);
                            if (objL == null || objL == g.e) {
                                if (mVarL.k(i11, objL, g.f3175h)) {
                                    i();
                                    break;
                                }
                            } else {
                                if (objL == g.d) {
                                    return false;
                                }
                                if (objL != g.f3177j && objL != g.f3179l && objL != g.f3176i && objL != g.f3175h) {
                                    if (objL == g.f3174g) {
                                        return false;
                                    }
                                    if (objL != g.f3173f && j11 == atomicLongFieldUpdater.get(this)) {
                                        return false;
                                    }
                                }
                            }
                        }
                        d.compareAndSet(this, j11, j11 + 1);
                    }
                }
            }
        } else {
            if (i10 != 3) {
                throw new IllegalStateException(C0644w3.i("unexpected close status: ", i10).toString());
            }
            m<E> mVarG = g(j10 & 1152921504606846975L);
            J6.z zVarF = null;
            Object objN = null;
            loop0: do {
                int i12 = g.b - 1;
                while (true) {
                    if (-1 >= i12) {
                        break;
                    }
                    long j14 = (mVarG.f4123c * ((long) g.b)) + ((long) i12);
                    while (true) {
                        Object objL2 = mVarG.l(i12);
                        if (objL2 == g.f3176i) {
                            break loop0;
                        }
                        Ja.a aVar = g.d;
                        AtomicReferenceArray atomicReferenceArray = mVarG.f3191f;
                        lf.l<E, We.s> lVar = this.b;
                        if (objL2 == aVar) {
                            if (j14 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (mVarG.k(i12, objL2, g.f3179l)) {
                                if (lVar != null) {
                                    zVarF = Ag.d.f(lVar, atomicReferenceArray.get(i12 * 2), zVarF);
                                }
                                mVarG.n(i12, null);
                                mVarG.i();
                            }
                        } else if (objL2 == g.e || objL2 == null) {
                            if (mVarG.k(i12, objL2, g.f3179l)) {
                                mVarG.i();
                                break;
                            }
                        } else if (!(objL2 instanceof M0) && !(objL2 instanceof z)) {
                            Ja.a aVar2 = g.f3174g;
                            if (objL2 == aVar2 || objL2 == g.f3173f) {
                                break loop0;
                            }
                            if (objL2 != aVar2) {
                                break;
                            }
                        } else {
                            if (j14 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            M0 m02 = objL2 instanceof z ? ((z) objL2).f3198a : (M0) objL2;
                            if (mVarG.k(i12, objL2, g.f3179l)) {
                                if (lVar != null) {
                                    zVarF = Ag.d.f(lVar, atomicReferenceArray.get(i12 * 2), zVarF);
                                }
                                objN = Ti.b.n(objN, m02);
                                mVarG.n(i12, null);
                                mVarG.i();
                            }
                        }
                    }
                    i12--;
                }
            } while (mVarG != null);
            if (objN != null) {
                if (objN instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objN;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        B((M0) arrayList.get(size), false);
                    }
                } else {
                    B((M0) objN, false);
                }
            }
            if (zVarF != null) {
                throw zVarF;
            }
        }
        return true;
    }

    public boolean v() {
        return false;
    }

    public final boolean w() {
        long j10 = e.get(this);
        return j10 == 0 || j10 == Long.MAX_VALUE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [Eg.k] */
    /* JADX WARN: Type inference failed for: r15v6 */
    @Override // Gg.x
    public final Object x(InterfaceC1188e<? super E> interfaceC1188e) throws Throwable {
        m<E> mVar;
        ?? r15;
        Object objE;
        C0843k c0843k;
        m<E> mVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3163h;
        m<E> mVar3 = (m) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f3160c;
            if (u(atomicLongFieldUpdater.get(this), true)) {
                Throwable thO = o();
                int i10 = Jg.v.f4124a;
                throw thO;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = d;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j10 = g.b;
            long j11 = andIncrement / j10;
            int i11 = (int) (andIncrement % j10);
            if (mVar3.f4123c != j11) {
                m<E> mVarL = l(j11, mVar3);
                if (mVarL == null) {
                    continue;
                } else {
                    mVar = mVarL;
                }
            } else {
                mVar = mVar3;
            }
            Object objE2 = E(mVar, i11, andIncrement, null);
            Ja.a aVar = g.f3180m;
            if (objE2 == aVar) {
                throw new IllegalStateException("unexpected");
            }
            Ja.a aVar2 = g.f3182o;
            if (objE2 != aVar2) {
                if (objE2 != g.f3181n) {
                    mVar.b();
                    return objE2;
                }
                C0843k c0843kT = C0535a3.t(Ae.b.m(interfaceC1188e));
                try {
                    objE = E(mVar, i11, andIncrement, c0843kT);
                } catch (Throwable th2) {
                    th = th2;
                    r15 = c0843kT;
                }
                try {
                    if (objE == aVar) {
                        c0843k = c0843kT;
                        c0843k.b(mVar, i11);
                    } else {
                        c0843k = c0843kT;
                        d dVar = null;
                        lf.l<E, We.s> lVar = this.b;
                        if (objE == aVar2) {
                            if (andIncrement < r()) {
                                mVar.b();
                            }
                            m<E> mVar4 = (m) atomicReferenceFieldUpdater.get(this);
                            while (true) {
                                if (u(atomicLongFieldUpdater.get(this), true)) {
                                    c0843k.resumeWith(We.l.a(o()));
                                    break;
                                }
                                long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                long j12 = g.b;
                                long j13 = andIncrement2 / j12;
                                int i12 = (int) (andIncrement2 % j12);
                                if (mVar4.f4123c != j13) {
                                    m<E> mVarL2 = l(j13, mVar4);
                                    if (mVarL2 != null) {
                                        mVar2 = mVarL2;
                                    }
                                } else {
                                    mVar2 = mVar4;
                                }
                                lf.l<E, We.s> lVar2 = lVar;
                                objE = E(mVar2, i12, andIncrement2, c0843k);
                                if (objE == g.f3180m) {
                                    c0843k.b(mVar2, i12);
                                    break;
                                }
                                if (objE == g.f3182o) {
                                    if (andIncrement2 < r()) {
                                        mVar2.b();
                                    }
                                    mVar4 = mVar2;
                                    lVar = lVar2;
                                } else {
                                    if (objE == g.f3181n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    mVar2.b();
                                    if (lVar2 != null) {
                                        dVar = new d(this);
                                    }
                                }
                            }
                        } else {
                            mVar.b();
                            if (lVar != null) {
                                dVar = new d(this);
                            }
                        }
                        c0843k.h(objE, dVar);
                    }
                    Object objQ = c0843k.q();
                    EnumC1371a enumC1371a = EnumC1371a.f11494a;
                    return objQ;
                } catch (Throwable th3) {
                    th = th3;
                    r15 = aVar;
                    r15.z();
                    throw th;
                }
            }
            if (andIncrement < r()) {
                mVar.b();
            }
            mVar3 = mVar;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: S */
    /* JADX DEBUG: Multi-variable search result rejected for r5v4, resolved type: S */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0011, code lost:
    
        continue;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(long j10, m<E> mVar) {
        m<E> mVar2;
        m<E> mVar3;
        while (mVar.f4123c < j10 && (mVar3 = (m) mVar.c()) != null) {
            mVar = mVar3;
        }
        while (true) {
            if (!mVar.d() || (mVar2 = (m) mVar.c()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f3164i;
                    Jg.u uVar = (Jg.u) atomicReferenceFieldUpdater.get(this);
                    if (uVar.f4123c >= mVar.f4123c) {
                        return;
                    }
                    if (!mVar.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, uVar, mVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != uVar) {
                            if (mVar.f()) {
                                mVar.e();
                            }
                        }
                    }
                    if (uVar.f()) {
                        uVar.e();
                        return;
                    }
                    return;
                }
            }
            mVar = mVar2;
        }
    }

    @Override // Gg.y
    public final boolean z(Throwable th2) {
        return f(th2, false);
    }
}
