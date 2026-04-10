package Eg;

import A.C0535a3;
import A.M2;
import Eg.p0;
import af.InterfaceC1188e;
import af.InterfaceC1191h;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes6.dex */
public class u0 implements p0, z0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f2481a = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(u0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public static final class a<T> extends C0843k<T> {

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final r f2482i;

        public a(InterfaceC1188e interfaceC1188e, r rVar) {
            super(1, interfaceC1188e);
            this.f2482i = rVar;
        }

        @Override // Eg.C0843k
        public final Throwable p(u0 u0Var) {
            Throwable thB;
            r rVar = this.f2482i;
            rVar.getClass();
            Object obj = u0.f2481a.get(rVar);
            return (!(obj instanceof c) || (thB = ((c) obj).b()) == null) ? obj instanceof C0856u ? ((C0856u) obj).f2480a : u0Var.t() : thB;
        }

        @Override // Eg.C0843k
        public final String y() {
            return "AwaitContinuation";
        }
    }

    public static final class b extends t0 {
        public final u0 e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final c f2483f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final C0852p f2484g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f2485h;

        public b(u0 u0Var, c cVar, C0852p c0852p, Object obj) {
            this.e = u0Var;
            this.f2483f = cVar;
            this.f2484g = c0852p;
            this.f2485h = obj;
        }

        @Override // Eg.t0
        public final boolean h() {
            return false;
        }

        @Override // Eg.t0
        public final void i(Throwable th2) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u0.f2481a;
            u0 u0Var = this.e;
            u0Var.getClass();
            C0852p c0852p = this.f2484g;
            C0852p c0852pX = u0.X(c0852p);
            c cVar = this.f2483f;
            Object obj = this.f2485h;
            if (c0852pX == null || !u0Var.g0(cVar, c0852pX, obj)) {
                cVar.f2487a.b(new Jg.j(2), 2);
                C0852p c0852pX2 = u0.X(c0852p);
                if (c0852pX2 == null || !u0Var.g0(cVar, c0852pX2, obj)) {
                    u0Var.B(u0Var.K(cVar, obj));
                }
            }
        }
    }

    public static final class c implements InterfaceC0846l0 {
        public static final /* synthetic */ AtomicIntegerFieldUpdater b = AtomicIntegerFieldUpdater.newUpdater(c.class, "_isCompleting$volatile");

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ AtomicReferenceFieldUpdater f2486c = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_rootCause$volatile");
        public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(c.class, Object.class, "_exceptionsHolder$volatile");
        private volatile /* synthetic */ Object _exceptionsHolder$volatile;
        private volatile /* synthetic */ int _isCompleting$volatile = 0;
        private volatile /* synthetic */ Object _rootCause$volatile;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final w0 f2487a;

        public c(w0 w0Var, Throwable th2) {
            this.f2487a = w0Var;
            this._rootCause$volatile = th2;
        }

        public final void a(Throwable th2) {
            Throwable thB = b();
            if (thB == null) {
                f2486c.set(this, th2);
                return;
            }
            if (th2 == thB) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th2);
                return;
            }
            if (!(obj instanceof Throwable)) {
                if (obj instanceof ArrayList) {
                    ((ArrayList) obj).add(th2);
                    return;
                } else {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
            }
            if (th2 == obj) {
                return;
            }
            ArrayList arrayList = new ArrayList(4);
            arrayList.add(obj);
            arrayList.add(th2);
            atomicReferenceFieldUpdater.set(this, arrayList);
        }

        public final Throwable b() {
            return (Throwable) f2486c.get(this);
        }

        public final boolean c() {
            return b() != null;
        }

        public final ArrayList d(Throwable th2) {
            ArrayList arrayList;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                arrayList = new ArrayList(4);
            } else if (obj instanceof Throwable) {
                ArrayList arrayList2 = new ArrayList(4);
                arrayList2.add(obj);
                arrayList = arrayList2;
            } else {
                if (!(obj instanceof ArrayList)) {
                    throw new IllegalStateException(("State is " + obj).toString());
                }
                arrayList = (ArrayList) obj;
            }
            Throwable thB = b();
            if (thB != null) {
                arrayList.add(0, thB);
            }
            if (th2 != null && !th2.equals(thB)) {
                arrayList.add(th2);
            }
            atomicReferenceFieldUpdater.set(this, v0.e);
            return arrayList;
        }

        @Override // Eg.InterfaceC0846l0
        public final w0 getList() {
            return this.f2487a;
        }

        @Override // Eg.InterfaceC0846l0
        public final boolean isActive() {
            return b() == null;
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Finishing[cancelling=");
            sb2.append(c());
            sb2.append(", completing=");
            sb2.append(b.get(this) != 0);
            sb2.append(", rootCause=");
            sb2.append(b());
            sb2.append(", exceptions=");
            sb2.append(d.get(this));
            sb2.append(", list=");
            sb2.append(this.f2487a);
            sb2.append(']');
            return sb2.toString();
        }
    }

    public u0(boolean z4) {
        this._state$volatile = z4 ? v0.f2491g : v0.f2490f;
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:7:0x0014 */
    public static C0852p X(Jg.l lVar) {
        while (lVar.f()) {
            Jg.l lVarC = lVar.c();
            if (lVarC == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Jg.l.b;
                Object obj = atomicReferenceFieldUpdater.get(lVar);
                while (true) {
                    lVar = (Jg.l) obj;
                    if (!lVar.f()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(lVar);
                }
            } else {
                lVar = lVarC;
            }
        }
        while (true) {
            lVar = lVar.e();
            if (!lVar.f()) {
                if (lVar instanceof C0852p) {
                    return (C0852p) lVar;
                }
                if (lVar instanceof w0) {
                    return null;
                }
            }
        }
    }

    public static String e0(Object obj) {
        if (!(obj instanceof c)) {
            return obj instanceof InterfaceC0846l0 ? ((InterfaceC0846l0) obj).isActive() ? "Active" : "New" : obj instanceof C0856u ? "Cancelled" : "Completed";
        }
        c cVar = (c) obj;
        return cVar.c() ? "Cancelling" : c.b.get(cVar) != 0 ? "Completing" : "Active";
    }

    @Override // Eg.p0
    public final InterfaceC0851o A(u0 u0Var) {
        C0852p c0852p = new C0852p(u0Var);
        c0852p.d = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2481a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0828c0) {
                C0828c0 c0828c0 = (C0828c0) obj;
                if (c0828c0.f2451a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0852p)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                b0(c0828c0);
            } else {
                boolean z4 = obj instanceof InterfaceC0846l0;
                x0 x0Var = x0.f2492a;
                if (!z4) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    C0856u c0856u = obj2 instanceof C0856u ? (C0856u) obj2 : null;
                    c0852p.i(c0856u != null ? c0856u.f2480a : null);
                    return x0Var;
                }
                w0 list = ((InterfaceC0846l0) obj).getList();
                if (list == null) {
                    kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    c0((t0) obj);
                } else if (!list.b(c0852p, 7)) {
                    boolean zB = list.b(c0852p, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof c) {
                        thB = ((c) obj3).b();
                    } else {
                        C0856u c0856u2 = obj3 instanceof C0856u ? (C0856u) obj3 : null;
                        if (c0856u2 != null) {
                            thB = c0856u2.f2480a;
                        }
                    }
                    c0852p.i(thB);
                    if (zB) {
                        break loop0;
                    }
                    return x0Var;
                }
            }
        }
        return c0852p;
    }

    public void B(Object obj) {
    }

    public void C(Object obj) {
        B(obj);
    }

    public final boolean D(Object obj) {
        Ja.a aVar;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object objF0 = v0.f2488a;
        if (N()) {
            do {
                Object obj2 = f2481a.get(this);
                if (obj2 instanceof InterfaceC0846l0) {
                    if (obj2 instanceof c) {
                        c cVar = (c) obj2;
                        cVar.getClass();
                        if (c.b.get(cVar) != 0) {
                        }
                    }
                    objF0 = f0(obj2, new C0856u(J(obj), false));
                }
                objF0 = v0.f2488a;
                break;
            } while (objF0 == v0.f2489c);
            if (objF0 == v0.b) {
                return true;
            }
        }
        if (objF0 == v0.f2488a) {
            Throwable thJ = null;
            loop1: while (true) {
                Object obj3 = f2481a.get(this);
                if (!(obj3 instanceof c)) {
                    if (!(obj3 instanceof InterfaceC0846l0)) {
                        aVar = v0.d;
                        break;
                    }
                    if (thJ == null) {
                        thJ = J(obj);
                    }
                    InterfaceC0846l0 interfaceC0846l0 = (InterfaceC0846l0) obj3;
                    if (interfaceC0846l0.isActive()) {
                        w0 w0VarO = O(interfaceC0846l0);
                        if (w0VarO == null) {
                            continue;
                        } else {
                            c cVar2 = new c(w0VarO, thJ);
                            do {
                                atomicReferenceFieldUpdater = f2481a;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0846l0, cVar2)) {
                                    Y(w0VarO, thJ);
                                    aVar = v0.f2488a;
                                    break loop1;
                                }
                            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0846l0);
                        }
                    } else {
                        Object objF02 = f0(obj3, new C0856u(thJ, false));
                        if (objF02 == v0.f2488a) {
                            throw new IllegalStateException(("Cannot happen in " + obj3).toString());
                        }
                        if (objF02 != v0.f2489c) {
                            objF0 = objF02;
                            break;
                        }
                    }
                } else {
                    synchronized (obj3) {
                        try {
                            c cVar3 = (c) obj3;
                            cVar3.getClass();
                            if (c.d.get(cVar3) == v0.e) {
                                aVar = v0.d;
                            } else {
                                boolean zC = ((c) obj3).c();
                                if (obj != null || !zC) {
                                    if (thJ == null) {
                                        thJ = J(obj);
                                    }
                                    ((c) obj3).a(thJ);
                                }
                                Throwable thB = zC ? null : ((c) obj3).b();
                                if (thB != null) {
                                    Y(((c) obj3).f2487a, thB);
                                }
                                aVar = v0.f2488a;
                            }
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
            }
            objF0 = aVar;
        }
        if (objF0 != v0.f2488a && objF0 != v0.b) {
            if (objF0 == v0.d) {
                return false;
            }
            B(objF0);
        }
        return true;
    }

    public void E(CancellationException cancellationException) {
        D(cancellationException);
    }

    public final boolean F(Throwable th2) {
        if (T()) {
            return true;
        }
        boolean z4 = th2 instanceof CancellationException;
        InterfaceC0851o interfaceC0851o = (InterfaceC0851o) b.get(this);
        return (interfaceC0851o == null || interfaceC0851o == x0.f2492a) ? z4 : interfaceC0851o.a(th2) || z4;
    }

    public String G() {
        return "Job was cancelled";
    }

    public boolean H(Throwable th2) {
        if (th2 instanceof CancellationException) {
            return true;
        }
        return D(th2) && M();
    }

    public final void I(InterfaceC0846l0 interfaceC0846l0, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        InterfaceC0851o interfaceC0851o = (InterfaceC0851o) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0851o != null) {
            interfaceC0851o.dispose();
            atomicReferenceFieldUpdater.set(this, x0.f2492a);
        }
        C0857v c0857v = null;
        C0856u c0856u = obj instanceof C0856u ? (C0856u) obj : null;
        Throwable th2 = c0856u != null ? c0856u.f2480a : null;
        if (interfaceC0846l0 instanceof t0) {
            try {
                ((t0) interfaceC0846l0).i(th2);
                return;
            } catch (Throwable th3) {
                Q(new C0857v("Exception in completion handler " + interfaceC0846l0 + " for " + this, th3));
                return;
            }
        }
        w0 list = interfaceC0846l0.getList();
        if (list != null) {
            list.b(new Jg.j(1), 1);
            Object obj2 = Jg.l.f4111a.get(list);
            kotlin.jvm.internal.l.d(obj2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
            for (Jg.l lVarE = (Jg.l) obj2; !lVarE.equals(list); lVarE = lVarE.e()) {
                if (lVarE instanceof t0) {
                    try {
                        ((t0) lVarE).i(th2);
                    } catch (Throwable th4) {
                        if (c0857v != null) {
                            M2.c(c0857v, th4);
                        } else {
                            c0857v = new C0857v("Exception in completion handler " + lVarE + " for " + this, th4);
                            We.s sVar = We.s.f9920a;
                        }
                    }
                }
            }
            if (c0857v != null) {
                Q(c0857v);
            }
        }
    }

    public final Throwable J(Object obj) {
        if (obj == null ? true : obj instanceof Throwable) {
            Throwable th2 = (Throwable) obj;
            return th2 == null ? new q0(G(), null, this) : th2;
        }
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.ParentJob");
        return ((z0) obj).u();
    }

    public final Object K(c cVar, Object obj) {
        Throwable thL;
        C0856u c0856u = obj instanceof C0856u ? (C0856u) obj : null;
        Throwable th2 = c0856u != null ? c0856u.f2480a : null;
        synchronized (cVar) {
            cVar.c();
            ArrayList<Throwable> arrayListD = cVar.d(th2);
            thL = L(cVar, arrayListD);
            if (thL != null && arrayListD.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListD.size()));
                for (Throwable th3 : arrayListD) {
                    if (th3 != thL && th3 != thL && !(th3 instanceof CancellationException) && setNewSetFromMap.add(th3)) {
                        M2.c(thL, th3);
                    }
                }
            }
        }
        if (thL != null && thL != th2) {
            obj = new C0856u(thL, false);
        }
        if (thL != null && (F(thL) || P(thL))) {
            kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0856u.b.compareAndSet((C0856u) obj, 0, 1);
        }
        Z(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2481a;
        Object c0848m0 = obj instanceof InterfaceC0846l0 ? new C0848m0((InterfaceC0846l0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, cVar, c0848m0) && atomicReferenceFieldUpdater.get(this) == cVar) {
        }
        I(cVar, obj);
        return obj;
    }

    public final Throwable L(c cVar, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (cVar.c()) {
                return new q0(G(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!(((Throwable) next) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th2 = (Throwable) next;
        if (th2 != null) {
            return th2;
        }
        Throwable th3 = (Throwable) arrayList.get(0);
        if (th3 instanceof H0) {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                Throwable th4 = (Throwable) next2;
                if (th4 != th3 && (th4 instanceof H0)) {
                    obj = next2;
                    break;
                }
            }
            Throwable th5 = (Throwable) obj;
            if (th5 != null) {
                return th5;
            }
        }
        return th3;
    }

    public boolean M() {
        return true;
    }

    public boolean N() {
        return this instanceof r;
    }

    public final w0 O(InterfaceC0846l0 interfaceC0846l0) {
        w0 list = interfaceC0846l0.getList();
        if (list != null) {
            return list;
        }
        if (interfaceC0846l0 instanceof C0828c0) {
            return new w0();
        }
        if (interfaceC0846l0 instanceof t0) {
            c0((t0) interfaceC0846l0);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + interfaceC0846l0).toString());
    }

    public boolean P(Throwable th2) {
        return false;
    }

    public void Q(C0857v c0857v) {
        throw c0857v;
    }

    public final void R(p0 p0Var) {
        x0 x0Var = x0.f2492a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
        if (p0Var == null) {
            atomicReferenceFieldUpdater.set(this, x0Var);
            return;
        }
        p0Var.start();
        InterfaceC0851o interfaceC0851oA = p0Var.A(this);
        atomicReferenceFieldUpdater.set(this, interfaceC0851oA);
        if (v()) {
            interfaceC0851oA.dispose();
            atomicReferenceFieldUpdater.set(this, x0Var);
        }
    }

    public final Z S(boolean z4, t0 t0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        x0 x0Var;
        boolean z7;
        boolean zB;
        t0Var.d = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = f2481a;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z10 = obj instanceof C0828c0;
            x0Var = x0.f2492a;
            z7 = true;
            if (!z10) {
                if (!(obj instanceof InterfaceC0846l0)) {
                    z7 = false;
                    break;
                }
                InterfaceC0846l0 interfaceC0846l0 = (InterfaceC0846l0) obj;
                w0 list = interfaceC0846l0.getList();
                if (list == null) {
                    kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    c0((t0) obj);
                } else {
                    if (t0Var.h()) {
                        c cVar = interfaceC0846l0 instanceof c ? (c) interfaceC0846l0 : null;
                        Throwable thB = cVar != null ? cVar.b() : null;
                        if (thB != null) {
                            if (z4) {
                                t0Var.i(thB);
                            }
                            return x0Var;
                        }
                        zB = list.b(t0Var, 5);
                    } else {
                        zB = list.b(t0Var, 1);
                    }
                    if (zB) {
                        break;
                    }
                }
            } else {
                C0828c0 c0828c0 = (C0828c0) obj;
                if (c0828c0.f2451a) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, t0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                b0(c0828c0);
            }
        }
        if (z7) {
            return t0Var;
        }
        if (z4) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            C0856u c0856u = obj2 instanceof C0856u ? (C0856u) obj2 : null;
            t0Var.i(c0856u != null ? c0856u.f2480a : null);
        }
        return x0Var;
    }

    public boolean T() {
        return this instanceof C0829d;
    }

    public final boolean U(Object obj) {
        Object objF0;
        do {
            objF0 = f0(f2481a.get(this), obj);
            if (objF0 == v0.f2488a) {
                return false;
            }
            if (objF0 == v0.b) {
                return true;
            }
        } while (objF0 == v0.f2489c);
        B(objF0);
        return true;
    }

    public final Object V(Object obj) {
        Object objF0;
        do {
            objF0 = f0(f2481a.get(this), obj);
            if (objF0 == v0.f2488a) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0856u c0856u = obj instanceof C0856u ? (C0856u) obj : null;
                throw new IllegalStateException(str, c0856u != null ? c0856u.f2480a : null);
            }
        } while (objF0 == v0.f2489c);
        return objF0;
    }

    public String W() {
        return getClass().getSimpleName();
    }

    public final void Y(w0 w0Var, Throwable th2) {
        w0Var.b(new Jg.j(4), 4);
        Object obj = Jg.l.f4111a.get(w0Var);
        kotlin.jvm.internal.l.d(obj, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode");
        C0857v c0857v = null;
        for (Jg.l lVarE = (Jg.l) obj; !lVarE.equals(w0Var); lVarE = lVarE.e()) {
            if ((lVarE instanceof t0) && ((t0) lVarE).h()) {
                try {
                    ((t0) lVarE).i(th2);
                } catch (Throwable th3) {
                    if (c0857v != null) {
                        M2.c(c0857v, th3);
                    } else {
                        c0857v = new C0857v("Exception in completion handler " + lVarE + " for " + this, th3);
                        We.s sVar = We.s.f9920a;
                    }
                }
            }
        }
        if (c0857v != null) {
            Q(c0857v);
        }
        F(th2);
    }

    public void Z(Object obj) {
    }

    @Override // Eg.p0
    public void a(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new q0(G(), null, this);
        }
        E(cancellationException);
    }

    public void a0() {
    }

    public Object b() throws Throwable {
        Object obj = f2481a.get(this);
        if (obj instanceof InterfaceC0846l0) {
            throw new IllegalStateException("This job has not completed yet");
        }
        if (obj instanceof C0856u) {
            throw ((C0856u) obj).f2480a;
        }
        return v0.b(obj);
    }

    public final void b0(C0828c0 c0828c0) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w0 w0Var = new w0();
        Object c0844k0 = w0Var;
        if (!c0828c0.f2451a) {
            c0844k0 = new C0844k0(w0Var);
        }
        do {
            atomicReferenceFieldUpdater = f2481a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, c0828c0, c0844k0)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == c0828c0);
    }

    @Override // Eg.p0
    public final Z c(boolean z4, boolean z7, s0 s0Var) {
        return S(z7, z4 ? new C0850n0(s0Var) : new o0(s0Var));
    }

    public final void c0(t0 t0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        w0 w0Var = new w0();
        t0Var.getClass();
        Jg.l.b.set(w0Var, t0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = Jg.l.f4111a;
        atomicReferenceFieldUpdater2.set(w0Var, t0Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(t0Var) == t0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(t0Var, t0Var, w0Var)) {
                    if (atomicReferenceFieldUpdater2.get(t0Var) != t0Var) {
                        break;
                    }
                }
                w0Var.d(t0Var);
                break loop0;
            }
            break;
        }
        Jg.l lVarE = t0Var.e();
        do {
            atomicReferenceFieldUpdater = f2481a;
            if (atomicReferenceFieldUpdater.compareAndSet(this, t0Var, lVarE)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == t0Var);
    }

    public final int d0(Object obj) {
        boolean z4 = obj instanceof C0828c0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f2481a;
        if (z4) {
            if (((C0828c0) obj).f2451a) {
                return 0;
            }
            C0828c0 c0828c0 = v0.f2491g;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0828c0)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            return 1;
        }
        if (!(obj instanceof C0844k0)) {
            return 0;
        }
        w0 w0Var = ((C0844k0) obj).f2470a;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, w0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        return 1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r7v0, resolved type: Eg.u0 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T, java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    public final Object f0(Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof InterfaceC0846l0)) {
            return v0.f2488a;
        }
        if (((obj instanceof C0828c0) || (obj instanceof t0)) && !(obj instanceof C0852p) && !(obj2 instanceof C0856u)) {
            InterfaceC0846l0 interfaceC0846l0 = (InterfaceC0846l0) obj;
            Object c0848m0 = obj2 instanceof InterfaceC0846l0 ? new C0848m0((InterfaceC0846l0) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f2481a;
                if (atomicReferenceFieldUpdater.compareAndSet(this, interfaceC0846l0, c0848m0)) {
                    Z(obj2);
                    I(interfaceC0846l0, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == interfaceC0846l0);
            return v0.f2489c;
        }
        InterfaceC0846l0 interfaceC0846l02 = (InterfaceC0846l0) obj;
        w0 w0VarO = O(interfaceC0846l02);
        if (w0VarO == null) {
            return v0.f2489c;
        }
        c cVar = interfaceC0846l02 instanceof c ? (c) interfaceC0846l02 : null;
        if (cVar == null) {
            cVar = new c(w0VarO, null);
        }
        kotlin.jvm.internal.C c6 = new kotlin.jvm.internal.C();
        synchronized (cVar) {
            try {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = c.b;
                if (atomicIntegerFieldUpdater.get(cVar) != 0) {
                    return v0.f2488a;
                }
                atomicIntegerFieldUpdater.set(cVar, 1);
                if (cVar != interfaceC0846l02) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f2481a;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, interfaceC0846l02, cVar)) {
                        if (atomicReferenceFieldUpdater2.get(this) != interfaceC0846l02) {
                            return v0.f2489c;
                        }
                    }
                }
                boolean zC = cVar.c();
                C0856u c0856u = obj2 instanceof C0856u ? (C0856u) obj2 : null;
                if (c0856u != null) {
                    cVar.a(c0856u.f2480a);
                }
                ?? B10 = zC ? 0 : cVar.b();
                c6.f23410a = B10;
                We.s sVar = We.s.f9920a;
                if (B10 != 0) {
                    Y(w0VarO, B10);
                }
                C0852p c0852pX = X(w0VarO);
                if (c0852pX != null && g0(cVar, c0852pX, obj2)) {
                    return v0.b;
                }
                w0VarO.b(new Jg.j(2), 2);
                C0852p c0852pX2 = X(w0VarO);
                return (c0852pX2 == null || !g0(cVar, c0852pX2, obj2)) ? K(cVar, obj2) : v0.b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // af.InterfaceC1191h
    public final <R> R fold(R r10, lf.p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return pVar.mo1invoke(r10, this);
    }

    public boolean g(Object obj) {
        return U(obj);
    }

    public final boolean g0(c cVar, C0852p c0852p, Object obj) {
        while (C0535a3.w(c0852p.e, false, new b(this, cVar, c0852p, obj)) == x0.f2492a) {
            c0852p = X(c0852p);
            if (c0852p == null) {
                return false;
            }
        }
        return true;
    }

    @Override // af.InterfaceC1191h
    public final <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> bVar) {
        return (E) InterfaceC1191h.a.C0167a.b(this, bVar);
    }

    @Override // af.InterfaceC1191h.a
    public final InterfaceC1191h.b<?> getKey() {
        return p0.a.f2475a;
    }

    @Override // Eg.p0
    public boolean isActive() {
        Object obj = f2481a.get(this);
        return (obj instanceof InterfaceC0846l0) && ((InterfaceC0846l0) obj).isActive();
    }

    @Override // Eg.p0
    public final boolean isCancelled() {
        Object obj = f2481a.get(this);
        return (obj instanceof C0856u) || ((obj instanceof c) && ((c) obj).c());
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h minusKey(InterfaceC1191h.b<?> bVar) {
        return InterfaceC1191h.a.C0167a.c(this, bVar);
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h plus(InterfaceC1191h interfaceC1191h) {
        return InterfaceC1191h.a.C0167a.d(this, interfaceC1191h);
    }

    @Override // Eg.p0
    public final boolean start() {
        int iD0;
        do {
            iD0 = d0(f2481a.get(this));
            if (iD0 == 0) {
                return false;
            }
        } while (iD0 != 1);
        return true;
    }

    @Override // Eg.p0
    public final CancellationException t() {
        CancellationException cancellationException;
        Object obj = f2481a.get(this);
        if (!(obj instanceof c)) {
            if (obj instanceof InterfaceC0846l0) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(obj instanceof C0856u)) {
                return new q0(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th2 = ((C0856u) obj).f2480a;
            cancellationException = th2 instanceof CancellationException ? (CancellationException) th2 : null;
            return cancellationException == null ? new q0(G(), th2, this) : cancellationException;
        }
        Throwable thB = ((c) obj).b();
        if (thB == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = G();
        }
        return new q0(strConcat, thB, this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(W() + '{' + e0(f2481a.get(this)) + '}');
        sb2.append('@');
        sb2.append(J.c(this));
        return sb2.toString();
    }

    @Override // Eg.z0
    public final CancellationException u() {
        Throwable thB;
        Object obj = f2481a.get(this);
        if (obj instanceof c) {
            thB = ((c) obj).b();
        } else if (obj instanceof C0856u) {
            thB = ((C0856u) obj).f2480a;
        } else {
            if (obj instanceof InterfaceC0846l0) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + obj).toString());
            }
            thB = null;
        }
        CancellationException cancellationException = thB instanceof CancellationException ? (CancellationException) thB : null;
        return cancellationException == null ? new q0("Parent job is ".concat(e0(obj)), thB, this) : cancellationException;
    }

    @Override // Eg.p0
    public final boolean v() {
        return !(f2481a.get(this) instanceof InterfaceC0846l0);
    }

    @Override // Eg.p0
    public final Z y(lf.l<? super Throwable, We.s> lVar) {
        return S(true, new o0(lVar));
    }
}
