package M6;

import A.N2;
import A.P;
import A.W;
import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import J6.k;
import J6.w;
import N6.C0963c;
import N6.D;
import N6.E;
import N6.g;
import N6.z;
import O6.A;
import O6.B;
import R6.C1042d;
import b7.C;
import b7.EnumC1355a;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Set;
import y6.AbstractC3670K;
import y6.AbstractC3672M;
import y6.InterfaceC3664E;
import y6.InterfaceC3673N;
import y6.InterfaceC3687k;
import y6.InterfaceC3692p;
import z6.AbstractC3742c;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends B<Object> implements i, s {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final J6.x f5122y = new J6.x("#temporary-name", null);
    public final J6.i d;
    public final InterfaceC3687k.c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final x f5123f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J6.j<Object> f5124g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J6.j<Object> f5125h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public N6.v f5126i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f5127j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f5128k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final C0963c f5129l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final E[] f5130m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public t f5131n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final Set<String> f5132o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Set<String> f5133p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f5134q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final boolean f5135r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final HashMap f5136s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public transient HashMap<a7.b, J6.j<Object>> f5137t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public D f5138u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public N6.g f5139w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final N6.s f5140x;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public d(e eVar, R6.q qVar, C0963c c0963c, HashMap map, HashSet hashSet, boolean z4, HashSet hashSet2, boolean z7) {
        super(qVar.f3941a);
        this.d = qVar.f3941a;
        x xVar = eVar.f5146i;
        this.f5123f = xVar;
        E[] eArr = null;
        this.f5124g = null;
        this.f5125h = null;
        this.f5126i = null;
        this.f5129l = c0963c;
        this.f5136s = map;
        this.f5132o = hashSet;
        this.f5134q = z4;
        this.f5133p = hashSet2;
        this.f5131n = eVar.f5148k;
        ArrayList arrayList = eVar.e;
        if (arrayList != null && !arrayList.isEmpty()) {
            eArr = (E[]) arrayList.toArray(new E[arrayList.size()]);
        }
        this.f5130m = eArr;
        N6.s sVar = eVar.f5147j;
        this.f5140x = sVar;
        this.f5127j = this.f5138u != null || xVar.k() || xVar.g() || !xVar.j();
        this.e = qVar.e().b;
        this.f5135r = z7;
        this.f5128k = !this.f5127j && eArr == null && !z7 && sVar == null;
    }

    public static void I0(J6.g gVar, Exception exc, Object obj, String str) throws IOException {
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        b7.i.C(cause);
        boolean z4 = gVar == null || gVar.K(J6.h.WRAP_EXCEPTIONS);
        if (cause instanceof IOException) {
            if (!z4 || !(cause instanceof AbstractC3742c)) {
                throw ((IOException) cause);
            }
        } else if (!z4) {
            b7.i.E(cause);
        }
        int i10 = J6.k.d;
        throw J6.k.i(cause, new k.a(obj, str));
    }

    public static J6.j n0(J6.g gVar, J6.i iVar, R6.o oVar) throws J6.k {
        InterfaceC0893c.a aVar = new InterfaceC0893c.a(f5122y, iVar, null, oVar, J6.w.f4034i);
        U6.e eVarE = (U6.e) iVar.d;
        if (eVarE == null) {
            J6.f fVar = gVar.f3950c;
            fVar.getClass();
            R6.q qVarJ = fVar.j(iVar.f3983a);
            AbstractC0891a abstractC0891aD = fVar.d();
            C1042d c1042d = qVarJ.e;
            U6.g gVarZ = abstractC0891aD.Z(iVar, fVar, c1042d);
            if (gVarZ == null) {
                fVar.b.getClass();
                eVarE = null;
            } else {
                eVarE = gVarZ.e(fVar, iVar, fVar.d.e(fVar, c1042d));
            }
        }
        J6.j<?> jVar = (J6.j) iVar.f3984c;
        J6.j<?> jVarO = jVar == null ? gVar.o(iVar, aVar) : gVar.z(jVar, aVar, iVar);
        return eVarE != null ? new N6.B(eVarE.f(aVar), jVarO) : jVarO;
    }

    public static void p0(C0963c c0963c, u[] uVarArr, u uVar, u uVar2) {
        int length = c0963c.e.length;
        for (int i10 = 1; i10 < length; i10 += 2) {
            Object[] objArr = c0963c.e;
            if (objArr[i10] == uVar) {
                objArr[i10] = uVar2;
                c0963c.f5626f[c0963c.b(uVar)] = uVar2;
                if (uVarArr != null) {
                    int length2 = uVarArr.length;
                    for (int i11 = 0; i11 < length2; i11++) {
                        if (uVarArr[i11] == uVar) {
                            uVarArr[i11] = uVar2;
                            return;
                        }
                    }
                    return;
                }
                return;
            }
        }
        throw new NoSuchElementException(W.h(new StringBuilder("No entry '"), uVar.f5171c.f4041a, "' found, can't replace"));
    }

    public final void A0(J6.g gVar, Object obj, C c6) throws IOException {
        c6.q();
        C.a aVarC0 = c6.c0(c6.b);
        while (aVarC0.Y() != EnumC3751l.END_OBJECT) {
            String strD = aVarC0.d();
            aVarC0.Y();
            B0(gVar, obj, strD, aVarC0);
        }
    }

    public final void B0(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
        if (this.f5134q) {
            abstractC3748i.c0();
            return;
        }
        if (b7.n.b(str, this.f5132o, this.f5133p)) {
            y0(gVar, obj, str, abstractC3748i);
        }
        if (obj == null) {
            obj = this.d.f3983a;
        }
        gVar.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((m) aVar.f4176a).getClass();
        }
        if (!gVar.K(J6.h.FAIL_ON_UNKNOWN_PROPERTIES)) {
            abstractC3748i.c0();
            return;
        }
        Collection<Object> collectionX0 = x0();
        int i10 = P6.h.f7576g;
        String strH = N2.h("Unrecognized field \"", str, "\" (class ", (obj instanceof Class ? obj : obj.getClass()).getName(), "), not marked as ignorable");
        AbstractC3748i abstractC3748i2 = gVar.f3951f;
        P6.h hVar = new P6.h(abstractC3748i2, strH, abstractC3748i2.l(), collectionX0);
        hVar.e(obj, str);
        throw hVar;
    }

    public final void C0(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
        if (b7.n.b(str, this.f5132o, this.f5133p)) {
            y0(gVar, obj, str, abstractC3748i);
            return;
        }
        t tVar = this.f5131n;
        if (tVar == null) {
            B0(gVar, obj, str, abstractC3748i);
            return;
        }
        try {
            tVar.c(gVar, obj, str, abstractC3748i);
        } catch (Exception e) {
            I0(gVar, e, obj, str);
            throw null;
        }
    }

    public final void D0(J6.g gVar, Object obj) throws IOException {
        E[] eArr = this.f5130m;
        if (eArr.length <= 0) {
            return;
        }
        gVar.p(eArr[0].e);
        throw null;
    }

    public d E0(C0963c c0963c) {
        throw new UnsupportedOperationException("Class " + getClass().getName() + " does not override `withBeanProperties()`, needs to");
    }

    public abstract d F0(Set<String> set, Set<String> set2);

    public abstract d G0();

    public abstract d H0(N6.s sVar);

    public final void J0(Exception exc, J6.g gVar) throws IOException {
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        b7.i.C(cause);
        if (cause instanceof IOException) {
            throw ((IOException) cause);
        }
        if (gVar == null) {
            throw new IllegalArgumentException(cause.getMessage(), cause);
        }
        if (!gVar.K(J6.h.WRAP_EXCEPTIONS)) {
            b7.i.E(cause);
        }
        gVar.w(this.d.f3983a, cause);
        throw null;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        N6.s sVar;
        R6.B bY;
        J6.i iVar;
        u uVar;
        AbstractC3670K abstractC3670KF;
        N6.v vVar;
        AbstractC0891a abstractC0891aD = gVar.f3950c.d();
        R6.j jVarA = interfaceC0893c != null && abstractC0891aD != null ? interfaceC0893c.a() : null;
        J6.i iVar2 = this.d;
        C0963c c0963c = this.f5129l;
        N6.s sVar2 = this.f5140x;
        if (jVarA == null || (bY = abstractC0891aD.y(jVarA)) == null) {
            sVar = sVar2;
        } else {
            R6.B bZ = abstractC0891aD.z(jVarA, bY);
            Class<? extends AbstractC3670K<?>> cls = bZ.b;
            InterfaceC3673N interfaceC3673NG = gVar.g(bZ);
            if (cls == AbstractC3672M.class) {
                J6.x xVar = bZ.f8167a;
                String str = xVar.f4041a;
                u uVarF = c0963c == null ? null : c0963c.f(str);
                if (uVarF == null && (vVar = this.f5126i) != null) {
                    uVarF = vVar.c(str);
                }
                if (uVarF == null) {
                    gVar.i("Invalid Object Id definition for " + b7.i.z(iVar2.f3983a) + ": cannot find property with name " + b7.i.c(xVar.f4041a));
                    throw null;
                }
                abstractC3670KF = new N6.w(bZ.d);
                iVar = uVarF.d;
                uVar = uVarF;
            } else {
                J6.i iVarK = gVar.k(cls);
                gVar.e().getClass();
                iVar = a7.o.m(iVarK, AbstractC3670K.class)[0];
                uVar = null;
                abstractC3670KF = gVar.f(bZ);
            }
            sVar = new N6.s(iVar, bZ.f8167a, abstractC3670KF, gVar.t(iVar), uVar, interfaceC3673NG);
        }
        d dVarH0 = (sVar == null || sVar == sVar2) ? this : H0(sVar);
        if (jVarA != null) {
            J6.f fVar = gVar.f3950c;
            InterfaceC3692p.a aVarH = abstractC0891aD.H(fVar, jVarA);
            if (aVarH.b && !this.f5134q) {
                dVarH0 = dVarH0.G0();
            }
            Set<String> setEmptySet = aVarH.d ? Collections.emptySet() : aVarH.f30288a;
            boolean zIsEmpty = setEmptySet.isEmpty();
            Set<String> set = dVarH0.f5132o;
            if (zIsEmpty) {
                setEmptySet = set;
            } else if (set != null && !set.isEmpty()) {
                HashSet hashSet = new HashSet(set);
                hashSet.addAll(setEmptySet);
                setEmptySet = hashSet;
            }
            Set<String> set2 = abstractC0891aD.K(fVar, jVarA).f30297a;
            Set<String> set3 = dVarH0.f5133p;
            if (set3 != null) {
                if (set2 == null) {
                    set2 = set3;
                } else {
                    HashSet hashSet2 = new HashSet();
                    for (String str2 : set2) {
                        if (set3.contains(str2)) {
                            hashSet2.add(str2);
                        }
                    }
                    set2 = hashSet2;
                }
            }
            if (setEmptySet != set || set2 != set3) {
                dVarH0 = dVarH0.F0(setEmptySet, set2);
            }
        }
        InterfaceC3687k.d dVarF0 = B.f0(gVar, interfaceC0893c, iVar2.f3983a);
        if (dVarF0 != null) {
            InterfaceC3687k.c cVar = InterfaceC3687k.c.f30274a;
            InterfaceC3687k.c cVar2 = dVarF0.b;
            cVar = cVar2 != cVar ? cVar2 : null;
            Boolean boolB = dVarF0.b(InterfaceC3687k.a.b);
            if (boolB != null) {
                boolean zBooleanValue = boolB.booleanValue();
                C0963c c0963c2 = c0963c.f5624a == zBooleanValue ? c0963c : new C0963c(c0963c, zBooleanValue);
                if (c0963c2 != c0963c) {
                    dVarH0 = dVarH0.E0(c0963c2);
                }
            }
        }
        if (cVar == null) {
            cVar = this.e;
        }
        return cVar == InterfaceC3687k.c.d ? dVarH0.q0() : dVarH0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:72:0x016a, code lost:
    
        if (r14 != false) goto L84;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0150 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:83:0x019a  */
    @Override // M6.s
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(J6.g gVar) throws J6.k {
        u[] uVarArrC;
        boolean z4;
        Iterator<u> it;
        x xVar;
        b7.t tVarA0;
        r rVarF;
        J6.j<Object> jVarP;
        Class<?> cls;
        Class<?> clsP;
        J6.j<Object> jVarP2;
        J6.j<Object> jVarP3;
        J6.j<Object> jVarR;
        Object objI;
        x xVar2 = this.f5123f;
        if (xVar2.g()) {
            uVarArrC = xVar2.C(gVar.f3950c);
            Set<String> set = this.f5133p;
            Set<String> set2 = this.f5132o;
            if (set2 != null || set != null) {
                int length = uVarArrC.length;
                for (int i10 = 0; i10 < length; i10++) {
                    if (b7.n.b(uVarArrC[i10].f5171c.f4041a, set2, set)) {
                        uVarArrC[i10].w();
                    }
                }
            }
        } else {
            uVarArrC = null;
        }
        C0963c c0963c = this.f5129l;
        for (u uVar : c0963c) {
            if (!uVar.r()) {
                AbstractC0891a abstractC0891aD = gVar.f3950c.d();
                if (abstractC0891aD == null || (objI = abstractC0891aD.i(uVar.a())) == null) {
                    jVarR = null;
                } else {
                    uVar.a();
                    b7.k kVarC = gVar.c(objI);
                    gVar.e();
                    J6.i inputType = kVarC.getInputType();
                    jVarR = new A<>(kVarC, inputType, gVar.r(inputType));
                }
                if (jVarR == null) {
                    jVarR = gVar.r(uVar.d);
                }
                p0(c0963c, uVarArrC, uVar, uVar.C(jVarR));
            }
        }
        Iterator<u> it2 = c0963c.iterator();
        g.a aVar = null;
        D d = null;
        while (true) {
            boolean zHasNext = it2.hasNext();
            J6.i iVar = this.d;
            if (!zHasNext) {
                x xVar3 = xVar2;
                t tVar = this.f5131n;
                if (tVar != null && tVar.d == null) {
                    this.f5131n = tVar.e(gVar.o(tVar.f5165c, tVar.f5164a));
                }
                if (xVar3.k()) {
                    J6.f fVar = gVar.f3950c;
                    J6.i iVarB = xVar3.B();
                    if (iVarB == null) {
                        gVar.i(N2.h("Invalid delegate-creator definition for ", b7.i.r(iVar), ": value instantiator (", b7.i.f(xVar3), ") returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'"));
                        throw null;
                    }
                    this.f5124g = n0(gVar, iVarB, xVar3.A());
                }
                if (xVar3.i()) {
                    J6.f fVar2 = gVar.f3950c;
                    J6.i iVarY = xVar3.y();
                    if (iVarY == null) {
                        gVar.i(N2.h("Invalid delegate-creator definition for ", b7.i.r(iVar), ": value instantiator (", b7.i.f(xVar3), ") returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'"));
                        throw null;
                    }
                    this.f5125h = n0(gVar, iVarY, xVar3.x());
                }
                if (uVarArrC != null) {
                    int length2 = uVarArrC.length;
                    u[] uVarArr = new u[length2];
                    for (int i11 = 0; i11 < length2; i11++) {
                        u uVarC = uVarArrC[i11];
                        if (!uVarC.r() && !uVarC.v()) {
                            uVarC = uVarC.C(gVar.o(uVarC.d, uVarC));
                        }
                        uVarArr[i11] = uVarC;
                    }
                    this.f5126i = new N6.v(gVar, this.f5123f, uVarArr, c0963c.f5624a, true);
                }
                if (aVar != null) {
                    ArrayList arrayList = aVar.b;
                    int size = arrayList.size();
                    g.b[] bVarArr = new g.b[size];
                    for (int i12 = 0; i12 < size; i12++) {
                        g.b bVar = (g.b) arrayList.get(i12);
                        u uVarF = c0963c.f(bVar.f5647c);
                        if (uVarF != null) {
                            bVar.d = uVarF;
                        }
                        bVarArr[i12] = bVar;
                    }
                    this.f5139w = new N6.g(aVar.f5644a, bVarArr, aVar.f5645c);
                    z4 = true;
                    this.f5127j = true;
                } else {
                    z4 = true;
                }
                this.f5138u = d;
                if (d != null) {
                    this.f5127j = z4;
                }
                this.f5128k = (!this.f5128k || this.f5127j) ? false : z4;
                return;
            }
            u next = it2.next();
            u uVarC2 = next.C(gVar.y(next.p(), next, next.d));
            String strN = uVarC2.n();
            if (strN == null) {
                xVar = xVar2;
                it = it2;
            } else {
                u uVarH = uVarC2.p().h(strN);
                J6.i iVar2 = uVarC2.d;
                if (uVarH == null) {
                    gVar.i("Cannot handle managed/back reference " + b7.i.c(strN) + ": no back reference property found from type " + b7.i.r(iVar2));
                    throw null;
                }
                boolean zY = iVar2.y();
                J6.i iVar3 = uVarH.d;
                it = it2;
                xVar = xVar2;
                if (!iVar3.f3983a.isAssignableFrom(iVar.f3983a)) {
                    String strC = b7.i.c(strN);
                    String strR = b7.i.r(iVar3);
                    String name = iVar.f3983a.getName();
                    StringBuilder sbG = P.g("Cannot handle managed/back reference ", strC, ": back reference type (", strR, ") not compatible with managed type (");
                    sbG.append(name);
                    sbG.append(")");
                    gVar.i(sbG.toString());
                    throw null;
                }
                uVarC2 = new N6.m(uVarC2, strN, uVarH, zY);
            }
            if (!(uVarC2 instanceof N6.m)) {
                R6.B bO = uVarC2.o();
                J6.j<Object> jVarP4 = uVarC2.p();
                N6.s sVarK = jVarP4 == null ? null : jVarP4.k();
                if (bO != null || sVarK != null) {
                    uVarC2 = new N6.t(uVarC2, bO);
                }
            }
            R6.j jVarA = uVarC2.a();
            J6.f fVar3 = gVar.f3950c;
            if (jVarA == null || (tVarA0 = fVar3.d().a0(jVarA)) == null) {
                tVarA0 = null;
            } else if (uVarC2 instanceof k) {
                gVar.i("Cannot define Creator property \"" + uVarC2.f5171c.f4041a + "\" as `@JsonUnwrapped`: combination not yet supported");
                throw null;
            }
            if (tVarA0 == null || (jVarP3 = (jVarP2 = uVarC2.p()).p(tVarA0)) == jVarP2 || jVarP3 == null) {
                J6.w metadata = uVarC2.getMetadata();
                w.a aVar2 = metadata.e;
                if (aVar2 != null) {
                    J6.j<?> jVarP5 = uVarC2.p();
                    Boolean boolO = jVarP5.o(fVar3);
                    boolean z7 = aVar2.b;
                    if (boolO != null) {
                        if (!boolO.booleanValue()) {
                            if (!z7) {
                                gVar.v(jVarP5);
                            }
                        }
                        boolean zK = fVar3.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS);
                        R6.j jVar = aVar2.f4040a;
                        jVar.g(zK);
                        if (!(uVarC2 instanceof N6.A)) {
                            uVarC2 = new N6.n(uVarC2, jVar);
                        }
                        rVarF = B.F(gVar, uVarC2, metadata.f4038f, uVarC2.p());
                        if (rVarF != null) {
                            uVarC2 = uVarC2.B(rVarF);
                        }
                    }
                    jVarP = uVarC2.p();
                    if ((jVarP instanceof d) || ((d) jVarP).f5123f.j() || (clsP = b7.i.p((cls = uVarC2.d.f3983a))) == null || clsP != iVar.f3983a) {
                        if (uVarC2 != next) {
                            p0(c0963c, uVarArrC, next, uVarC2);
                        }
                        if (!uVarC2.s()) {
                            U6.e eVarQ = uVarC2.q();
                            if (eVarQ.j() == InterfaceC3664E.a.d) {
                                if (aVar == null) {
                                    aVar = new g.a(iVar);
                                }
                                ArrayList arrayList2 = aVar.b;
                                Integer numValueOf = Integer.valueOf(arrayList2.size());
                                arrayList2.add(new g.b(uVarC2, eVarQ));
                                aVar.a(uVarC2.f5171c.f4041a, numValueOf);
                                aVar.a(eVarQ.h(), numValueOf);
                                c0963c.i(uVarC2);
                            }
                        }
                    } else {
                        Constructor<?>[] constructors = cls.getConstructors();
                        int length3 = constructors.length;
                        int i13 = 0;
                        while (i13 < length3) {
                            Constructor<?> constructor = constructors[i13];
                            Constructor<?>[] constructorArr = constructors;
                            if (constructor.getParameterCount() == 1 && clsP.equals(constructor.getParameterTypes()[0])) {
                                fVar3.getClass();
                                if (fVar3.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                                    b7.i.e(constructor, fVar3.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                                }
                                uVarC2 = new N6.j(uVarC2, constructor);
                                if (uVarC2 != next) {
                                }
                                if (!uVarC2.s()) {
                                }
                            }
                            i13++;
                            constructors = constructorArr;
                        }
                        if (uVarC2 != next) {
                        }
                        if (!uVarC2.s()) {
                        }
                    }
                } else {
                    rVarF = B.F(gVar, uVarC2, metadata.f4038f, uVarC2.p());
                    if (rVarF != null) {
                    }
                    jVarP = uVarC2.p();
                    if (jVarP instanceof d) {
                        if (uVarC2 != next) {
                        }
                        if (!uVarC2.s()) {
                        }
                    }
                }
            } else {
                u uVarC3 = uVarC2.C(jVarP3);
                if (d == null) {
                    d = new D();
                }
                d.f5617a.add(uVarC3);
                c0963c.i(uVarC3);
            }
            it2 = it;
            xVar2 = xVar;
        }
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        Object objY;
        N6.s sVar = this.f5140x;
        if (sVar != null) {
            if (abstractC3748i.a() && (objY = abstractC3748i.y()) != null) {
                return o0(abstractC3748i, gVar, eVar.d(abstractC3748i, gVar), objY);
            }
            EnumC3751l enumC3751lE = abstractC3748i.e();
            if (enumC3751lE != null) {
                if (enumC3751lE.f30636h) {
                    return u0(abstractC3748i, gVar);
                }
                if (enumC3751lE == EnumC3751l.START_OBJECT) {
                    enumC3751lE = abstractC3748i.Y();
                }
                if (enumC3751lE == EnumC3751l.FIELD_NAME) {
                    sVar.f5665c.getClass();
                }
            }
        }
        return eVar.d(abstractC3748i, gVar);
    }

    @Override // O6.B
    public final x g0() {
        return this.f5123f;
    }

    @Override // J6.j
    public final u h(String str) {
        HashMap map = this.f5136s;
        if (map == null) {
            return null;
        }
        return (u) map.get(str);
    }

    @Override // O6.B
    public final J6.i h0() {
        return this.d;
    }

    @Override // J6.j
    public final EnumC1355a i() {
        return EnumC1355a.f11423c;
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        try {
            return this.f5123f.v(gVar);
        } catch (IOException e) {
            b7.i.B(gVar, e);
            throw null;
        }
    }

    @Override // J6.j
    public final N6.s k() {
        return this.f5140x;
    }

    @Override // O6.B, J6.j
    public final Class<?> l() {
        return this.d.f3983a;
    }

    public final J6.j<Object> l0() {
        J6.j<Object> jVar = this.f5124g;
        return jVar == null ? this.f5125h : jVar;
    }

    @Override // J6.j
    public final boolean m() {
        return true;
    }

    public abstract Object m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException;

    @Override // J6.j
    public final a7.f n() {
        return a7.f.d;
    }

    @Override // J6.j
    public Boolean o(J6.f fVar) {
        return Boolean.TRUE;
    }

    public final Object o0(AbstractC3748i abstractC3748i, J6.g gVar, Object obj, Object obj2) throws IOException {
        N6.s sVar = this.f5140x;
        J6.j<Object> jVar = sVar.e;
        if (jVar.l() != obj2.getClass()) {
            C cJ = gVar.j(abstractC3748i);
            if (obj2 instanceof String) {
                cJ.O((String) obj2);
            } else if (obj2 instanceof Long) {
                cJ.V((Long) obj2, EnumC3751l.VALUE_NUMBER_INT);
            } else if (obj2 instanceof Integer) {
                cJ.V((Integer) obj2, EnumC3751l.VALUE_NUMBER_INT);
            } else {
                cJ.C(obj2);
            }
            C.a aVarC0 = cJ.c0(cJ.b);
            aVarC0.Y();
            obj2 = jVar.e(aVarC0, gVar);
        }
        gVar.s(obj2, sVar.f5665c, sVar.d).b(obj);
        u uVar = sVar.f5666f;
        return uVar != null ? uVar.y(obj, obj2) : obj;
    }

    @Override // J6.j
    public abstract J6.j<Object> p(b7.t tVar);

    public abstract d q0();

    public final Object r0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        J6.j<Object> jVarL0 = l0();
        x xVar = this.f5123f;
        if (jVarL0 == null || xVar.c()) {
            return xVar.o(gVar, abstractC3748i.e() == EnumC3751l.VALUE_TRUE);
        }
        Object objW = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
        if (this.f5130m != null) {
            D0(gVar, objW);
        }
        return objW;
    }

    public final Object s0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        AbstractC3748i.b bVarV = abstractC3748i.v();
        AbstractC3748i.b bVar = AbstractC3748i.b.e;
        E[] eArr = this.f5130m;
        x xVar = this.f5123f;
        if (bVarV == bVar || bVarV == AbstractC3748i.b.d) {
            J6.j<Object> jVarL0 = l0();
            if (jVarL0 == null || xVar.d()) {
                return xVar.p(gVar, abstractC3748i.q());
            }
            Object objW = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
            if (eArr != null) {
                D0(gVar, objW);
            }
            return objW;
        }
        if (bVarV != AbstractC3748i.b.f30614f) {
            gVar.x(this.d.f3983a, xVar, "no suitable creator method found to deserialize from Number value (%s)", abstractC3748i.w());
            throw null;
        }
        J6.j<Object> jVarL02 = l0();
        if (jVarL02 == null || xVar.a()) {
            return xVar.m(gVar, abstractC3748i.p());
        }
        Object objW2 = xVar.w(gVar, jVarL02.e(abstractC3748i, gVar));
        if (eArr != null) {
            D0(gVar, objW2);
        }
        return objW2;
    }

    public final Object t0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (this.f5140x != null) {
            return u0(abstractC3748i, gVar);
        }
        J6.j<Object> jVarL0 = l0();
        AbstractC3748i.b bVarV = abstractC3748i.v();
        AbstractC3748i.b bVar = AbstractC3748i.b.f30612a;
        x xVar = this.f5123f;
        E[] eArr = this.f5130m;
        if (bVarV == bVar) {
            if (jVarL0 == null || xVar.e()) {
                return xVar.q(gVar, abstractC3748i.t());
            }
            Object objW = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
            if (eArr != null) {
                D0(gVar, objW);
            }
            return objW;
        }
        if (bVarV == AbstractC3748i.b.b) {
            if (jVarL0 == null || xVar.e()) {
                return xVar.r(gVar, abstractC3748i.u());
            }
            Object objW2 = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
            if (eArr != null) {
                D0(gVar, objW2);
            }
            return objW2;
        }
        if (bVarV != AbstractC3748i.b.f30613c) {
            gVar.x(this.d.f3983a, xVar, "no suitable creator method found to deserialize from Number value (%s)", abstractC3748i.w());
            throw null;
        }
        if (jVarL0 == null || xVar.b()) {
            return xVar.n(gVar, abstractC3748i.g());
        }
        Object objW3 = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
        if (eArr != null) {
            D0(gVar, objW3);
        }
        return objW3;
    }

    public final Object u0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        N6.s sVar = this.f5140x;
        Object objE = sVar.e.e(abstractC3748i, gVar);
        z zVarS = gVar.s(objE, sVar.f5665c, sVar.d);
        Object objC = zVarS.d.c(zVarS.b);
        zVarS.f5683a = objC;
        if (objC != null) {
            return objC;
        }
        throw new v(abstractC3748i, "Could not resolve Object Id [" + objE + "] (for " + this.d + ").", abstractC3748i.l(), zVarS);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        boolean z4;
        J6.j<Object> jVarL0 = l0();
        x xVar = this.f5123f;
        if (jVarL0 != null) {
            Object objW = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
            if (this.f5130m != null) {
                D0(gVar, objW);
            }
            return objW;
        }
        if (this.f5126i != null) {
            return m0(abstractC3748i, gVar);
        }
        Class<?> cls = this.d.f3983a;
        Annotation[] annotationArr = b7.i.f11433a;
        if (Modifier.isStatic(cls.getModifiers())) {
            z4 = false;
        } else {
            if ((b7.i.w(cls) ? null : cls.getEnclosingClass()) != null) {
                z4 = true;
            }
        }
        if (z4) {
            gVar.x(cls, null, "non-static inner classes like this can only by instantiated using default, no-argument constructor", new Object[0]);
            throw null;
        }
        if (b7.v.a(cls)) {
            gVar.x(cls, null, "cannot deserialize from Object value (no delegate- or property-based Creator): this appears to be a native image, in which case you may need to configure reflection for the class that is to be deserialized", new Object[0]);
            throw null;
        }
        gVar.x(cls, xVar, "cannot deserialize from Object value (no delegate- or property-based Creator)", new Object[0]);
        throw null;
    }

    public final Object w0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (this.f5140x != null) {
            return u0(abstractC3748i, gVar);
        }
        J6.j<Object> jVarL0 = l0();
        if (jVarL0 != null) {
            x xVar = this.f5123f;
            if (!xVar.h()) {
                Object objW = xVar.w(gVar, jVarL0.e(abstractC3748i, gVar));
                if (this.f5130m != null) {
                    D0(gVar, objW);
                }
                return objW;
            }
        }
        return E(abstractC3748i, gVar);
    }

    public final Collection<Object> x0() {
        ArrayList arrayList = new ArrayList();
        Iterator<u> it = this.f5129l.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().f5171c.f4041a);
        }
        return arrayList;
    }

    public final void y0(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
        if (!gVar.K(J6.h.FAIL_ON_IGNORED_PROPERTIES)) {
            abstractC3748i.c0();
            return;
        }
        Collection<Object> collectionX0 = x0();
        int i10 = P6.a.f7574g;
        P6.a aVar = new P6.a(abstractC3748i, N2.h("Ignored field \"", str, "\" (class ", (obj instanceof Class ? (Class) obj : obj.getClass()).getName(), ") encountered; mapper configured not to allow this"), abstractC3748i.l(), collectionX0);
        aVar.e(obj, str);
        throw aVar;
    }

    public final Object z0(AbstractC3748i abstractC3748i, J6.g gVar, Object obj, C c6) throws IOException {
        J6.j<Object> jVarT;
        synchronized (this) {
            HashMap<a7.b, J6.j<Object>> map = this.f5137t;
            jVarT = map == null ? null : map.get(new a7.b(obj.getClass()));
        }
        if (jVarT == null && (jVarT = gVar.t(gVar.k(obj.getClass()))) != null) {
            synchronized (this) {
                try {
                    if (this.f5137t == null) {
                        this.f5137t = new HashMap<>();
                    }
                    this.f5137t.put(new a7.b(obj.getClass()), jVarT);
                } finally {
                }
            }
        }
        if (jVarT == null) {
            if (c6 != null) {
                A0(gVar, obj, c6);
            }
            return abstractC3748i != null ? f(abstractC3748i, gVar, obj) : obj;
        }
        if (c6 != null) {
            c6.q();
            C.a aVarC0 = c6.c0(c6.b);
            aVarC0.Y();
            obj = jVarT.f(aVarC0, gVar, obj);
        }
        return abstractC3748i != null ? jVarT.f(abstractC3748i, gVar, obj) : obj;
    }

    public d(d dVar) {
        this(dVar, dVar.f5134q);
    }

    public d(d dVar, boolean z4) {
        super(dVar.d);
        this.d = dVar.d;
        this.f5123f = dVar.f5123f;
        this.f5124g = dVar.f5124g;
        this.f5125h = dVar.f5125h;
        this.f5126i = dVar.f5126i;
        this.f5129l = dVar.f5129l;
        this.f5136s = dVar.f5136s;
        this.f5132o = dVar.f5132o;
        this.f5134q = z4;
        this.f5133p = dVar.f5133p;
        this.f5131n = dVar.f5131n;
        this.f5130m = dVar.f5130m;
        this.f5140x = dVar.f5140x;
        this.f5127j = dVar.f5127j;
        this.f5138u = dVar.f5138u;
        this.f5135r = dVar.f5135r;
        this.e = dVar.e;
        this.f5128k = dVar.f5128k;
    }

    public d(d dVar, b7.t tVar) {
        J6.x xVar;
        J6.j<Object> jVarP;
        J6.x xVar2;
        J6.j<Object> jVarP2;
        super(dVar.d);
        this.d = dVar.d;
        this.f5123f = dVar.f5123f;
        this.f5124g = dVar.f5124g;
        this.f5125h = dVar.f5125h;
        this.f5126i = dVar.f5126i;
        this.f5136s = dVar.f5136s;
        this.f5132o = dVar.f5132o;
        this.f5134q = true;
        this.f5133p = dVar.f5133p;
        this.f5131n = dVar.f5131n;
        this.f5130m = dVar.f5130m;
        this.f5140x = dVar.f5140x;
        this.f5127j = dVar.f5127j;
        D d = dVar.f5138u;
        String str = null;
        if (d != null) {
            ArrayList<u> arrayList = d.f5617a;
            ArrayList arrayList2 = new ArrayList(arrayList.size());
            for (u uVarA : arrayList) {
                String strA = tVar.a(uVarA.f5171c.f4041a);
                J6.x xVar3 = uVarA.f5171c;
                if (xVar3 != null) {
                    strA = strA == null ? "" : strA;
                    xVar2 = strA.equals(xVar3.f4041a) ? xVar3 : new J6.x(strA, xVar3.b);
                } else {
                    xVar2 = new J6.x(strA, null);
                }
                uVarA = xVar2 != xVar3 ? uVarA.A(xVar2) : uVarA;
                J6.j<Object> jVarP3 = uVarA.p();
                if (jVarP3 != null && (jVarP2 = jVarP3.p(tVar)) != jVarP3) {
                    uVarA = uVarA.C(jVarP2);
                }
                arrayList2.add(uVarA);
            }
            d = new D(arrayList2);
        }
        C0963c c0963c = dVar.f5129l;
        c0963c.getClass();
        if (tVar != b7.t.f11448a) {
            u[] uVarArr = c0963c.f5626f;
            int length = uVarArr.length;
            ArrayList arrayList3 = new ArrayList(length);
            int i10 = 0;
            while (i10 < length) {
                u uVarA2 = uVarArr[i10];
                if (uVarA2 == null) {
                    arrayList3.add(uVarA2);
                } else {
                    J6.x xVar4 = uVarA2.f5171c;
                    String strA2 = tVar.a(xVar4.f4041a);
                    if (xVar4 != null) {
                        strA2 = strA2 == null ? "" : strA2;
                        xVar = strA2.equals(xVar4.f4041a) ? xVar4 : new J6.x(strA2, xVar4.b);
                    } else {
                        xVar = new J6.x(strA2, str);
                    }
                    uVarA2 = xVar != xVar4 ? uVarA2.A(xVar) : uVarA2;
                    J6.j<Object> jVarP4 = uVarA2.p();
                    if (jVarP4 != null && (jVarP = jVarP4.p(tVar)) != jVarP4) {
                        uVarA2 = uVarA2.C(jVarP);
                    }
                    arrayList3.add(uVarA2);
                }
                i10++;
                str = null;
            }
            c0963c = new C0963c(c0963c.f5624a, arrayList3, c0963c.f5627g, c0963c.f5629i);
        }
        this.f5129l = c0963c;
        this.f5138u = d;
        this.f5135r = dVar.f5135r;
        this.e = dVar.e;
        this.f5128k = false;
    }

    public d(d dVar, N6.s sVar) {
        super(dVar.d);
        this.d = dVar.d;
        this.f5123f = dVar.f5123f;
        this.f5124g = dVar.f5124g;
        this.f5125h = dVar.f5125h;
        this.f5126i = dVar.f5126i;
        this.f5136s = dVar.f5136s;
        this.f5132o = dVar.f5132o;
        this.f5134q = dVar.f5134q;
        this.f5133p = dVar.f5133p;
        this.f5131n = dVar.f5131n;
        this.f5130m = dVar.f5130m;
        this.f5127j = dVar.f5127j;
        this.f5138u = dVar.f5138u;
        this.f5135r = dVar.f5135r;
        this.e = dVar.e;
        this.f5140x = sVar;
        this.f5129l = dVar.f5129l.j(new N6.u(sVar, J6.w.f4033h));
        this.f5128k = false;
    }

    public d(d dVar, Set<String> set, Set<String> set2) {
        super(dVar.d);
        this.d = dVar.d;
        this.f5123f = dVar.f5123f;
        this.f5124g = dVar.f5124g;
        this.f5125h = dVar.f5125h;
        this.f5126i = dVar.f5126i;
        this.f5136s = dVar.f5136s;
        this.f5132o = set;
        this.f5134q = dVar.f5134q;
        this.f5133p = set2;
        this.f5131n = dVar.f5131n;
        this.f5130m = dVar.f5130m;
        this.f5127j = dVar.f5127j;
        this.f5138u = dVar.f5138u;
        this.f5135r = dVar.f5135r;
        this.e = dVar.e;
        this.f5128k = dVar.f5128k;
        this.f5140x = dVar.f5140x;
        C0963c c0963c = dVar.f5129l;
        c0963c.getClass();
        if ((set != null && !set.isEmpty()) || set2 != null) {
            u[] uVarArr = c0963c.f5626f;
            ArrayList arrayList = new ArrayList(uVarArr.length);
            for (u uVar : uVarArr) {
                if (uVar != null && !b7.n.b(uVar.f5171c.f4041a, set, set2)) {
                    arrayList.add(uVar);
                }
            }
            c0963c = new C0963c(c0963c.f5624a, arrayList, c0963c.f5627g, c0963c.f5629i);
        }
        this.f5129l = c0963c;
    }

    public d(d dVar, C0963c c0963c) {
        super(dVar.d);
        this.d = dVar.d;
        this.f5123f = dVar.f5123f;
        this.f5124g = dVar.f5124g;
        this.f5125h = dVar.f5125h;
        this.f5126i = dVar.f5126i;
        this.f5129l = c0963c;
        this.f5136s = dVar.f5136s;
        this.f5132o = dVar.f5132o;
        this.f5134q = dVar.f5134q;
        this.f5133p = dVar.f5133p;
        this.f5131n = dVar.f5131n;
        this.f5130m = dVar.f5130m;
        this.f5140x = dVar.f5140x;
        this.f5127j = dVar.f5127j;
        this.f5138u = dVar.f5138u;
        this.f5135r = dVar.f5135r;
        this.e = dVar.e;
        this.f5128k = dVar.f5128k;
    }
}
