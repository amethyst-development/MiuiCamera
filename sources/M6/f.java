package M6;

import A.N;
import A.Q;
import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import M6.t;
import N6.A;
import N6.E;
import R6.B;
import R6.C;
import R6.C1042d;
import R6.C1046h;
import b7.C1359e;
import b7.InterfaceC1356b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y6.AbstractC3670K;
import y6.AbstractC3672M;
import y6.InterfaceC3673N;
import y6.InterfaceC3692p;
import y6.InterfaceC3695s;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends b {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<?>[] f5151c = {Throwable.class};
    public static final f d = new f(new L6.k(null, null, null, null, null));

    public static void t(R6.q qVar, e eVar) throws J6.k {
        Map mapEmptyMap;
        C c6 = qVar.b;
        if (c6 != null) {
            if (!c6.f8174i) {
                c6.g();
            }
            mapEmptyMap = c6.f8185t;
        } else {
            mapEmptyMap = Collections.emptyMap();
        }
        if (mapEmptyMap != null) {
            for (Map.Entry entry : mapEmptyMap.entrySet()) {
                R6.j jVar = (R6.j) entry.getValue();
                J6.x xVarA = J6.x.a(jVar.d());
                J6.i iVarF = jVar.f();
                InterfaceC1356b interfaceC1356b = qVar.e.f8217j;
                Object key = entry.getKey();
                if (eVar.e == null) {
                    eVar.e = new ArrayList();
                }
                J6.f fVar = eVar.f5141a;
                fVar.getClass();
                if (fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                    try {
                        jVar.g(fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
                    } catch (IllegalArgumentException e) {
                        eVar.c(e);
                        throw null;
                    }
                }
                eVar.e.add(new E(xVarA, iVarF, jVar, key));
            }
        }
    }

    public static void u(J6.g gVar, R6.q qVar, e eVar) throws J6.k {
        AbstractC3670K abstractC3670KF;
        u uVar;
        J6.i iVar;
        B b = qVar.f8248i;
        if (b == null) {
            return;
        }
        InterfaceC3673N interfaceC3673NG = gVar.g(b);
        Class<? extends AbstractC3670K<?>> cls = b.b;
        if (cls == AbstractC3672M.class) {
            LinkedHashMap linkedHashMap = eVar.d;
            J6.x xVar = b.f8167a;
            u uVar2 = (u) linkedHashMap.get(xVar.f4041a);
            if (uVar2 == null) {
                throw new IllegalArgumentException(N.g("Invalid Object Id definition for ", b7.i.r(qVar.f3941a), ": cannot find property with name ", b7.i.c(xVar.f4041a)));
            }
            N6.w wVar = new N6.w(b.d);
            iVar = uVar2.d;
            abstractC3670KF = wVar;
            uVar = uVar2;
        } else {
            J6.i iVarK = gVar.k(cls);
            gVar.e().getClass();
            J6.i iVar2 = a7.o.m(iVarK, AbstractC3670K.class)[0];
            abstractC3670KF = gVar.f(b);
            uVar = null;
            iVar = iVar2;
        }
        eVar.f5147j = new N6.s(iVar, b.f8167a, abstractC3670KF, gVar.t(iVar), uVar, interfaceC3673NG);
    }

    @Override // M6.b
    public final f q(L6.k kVar) {
        if (this.b == kVar) {
            return this;
        }
        b7.i.F(this, f.class, "withConfig");
        return new f(kVar);
    }

    public final void r(J6.g gVar, R6.q qVar, e eVar) throws J6.k {
        ArrayList<R6.s> arrayList = null;
        HashSet hashSet = null;
        for (R6.s sVar : qVar.c()) {
            AbstractC0891a.C0054a c0054aJ = sVar.j();
            if (c0054aJ != null) {
                if (c0054aJ.f3938a == AbstractC0891a.C0054a.EnumC0055a.b) {
                    String str = c0054aJ.b;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        hashSet = new HashSet();
                        hashSet.add(str);
                    } else if (!hashSet.add(str)) {
                        throw new IllegalArgumentException("Multiple back-reference properties with name " + b7.i.y(str));
                    }
                    arrayList.add(sVar);
                } else {
                    continue;
                }
            }
        }
        if (arrayList != null) {
            for (R6.s sVar2 : arrayList) {
                AbstractC0891a.C0054a c0054aJ2 = sVar2.j();
                String str2 = c0054aJ2 == null ? null : c0054aJ2.b;
                u uVarV = v(gVar, qVar, sVar2, sVar2.q());
                if (eVar.f5143f == null) {
                    eVar.f5143f = new HashMap<>(4);
                }
                J6.f fVar = eVar.f5141a;
                fVar.getClass();
                if (fVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS)) {
                    try {
                        uVarV.j(fVar);
                    } catch (IllegalArgumentException e) {
                        eVar.c(e);
                        throw null;
                    }
                }
                eVar.f5143f.put(str2, uVarV);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0294  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0415  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0428  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0144  */
    /* JADX WARN: Type inference failed for: r21v2, types: [J6.o] */
    /* JADX WARN: Type inference failed for: r32v0, types: [M6.b, M6.f] */
    /* JADX WARN: Type inference failed for: r33v0, types: [J6.g] */
    /* JADX WARN: Type inference failed for: r35v0, types: [M6.e] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(J6.g gVar, R6.q qVar, e eVar) throws J6.k {
        Set<String> setEmptySet;
        Set<String> set;
        R6.j jVar;
        u[] uVarArr;
        int i10;
        u uVarW;
        u[] uVarArr2;
        k kVar;
        Set<String> set2;
        Iterator<R6.s> it;
        Set<String> set3;
        Boolean boolO0;
        boolean zBooleanValue;
        t bVar;
        J6.i iVarO;
        J6.i iVarK;
        InterfaceC0893c.a aVar;
        Object objC;
        R6.k first;
        R6.j first2;
        J6.i iVar = qVar.f3941a;
        u[] uVarArrC = !iVar.v() ? eVar.f5146i.C(gVar.f3950c) : null;
        boolean z4 = uVarArrC != null;
        J6.f fVar = gVar.f3950c;
        Class<?> cls = iVar.f3983a;
        C1042d c1042d = qVar.e;
        InterfaceC3692p.a aVarM = fVar.m(cls, c1042d);
        if (aVarM != null) {
            eVar.f5149l = aVarM.b;
            setEmptySet = aVarM.d ? Collections.emptySet() : aVarM.f30288a;
            Iterator<String> it2 = setEmptySet.iterator();
            while (it2.hasNext()) {
                eVar.d(it2.next());
            }
        } else {
            setEmptySet = Collections.emptySet();
        }
        J6.f fVar2 = gVar.f3950c;
        AbstractC0891a abstractC0891aD = fVar2.d();
        InterfaceC3695s.a aVarK = abstractC0891aD == null ? null : abstractC0891aD.K(fVar2, c1042d);
        if (aVarK != null) {
            set = aVarK.f30297a;
            if (set != null) {
                for (String str : set) {
                    if (eVar.f5145h == null) {
                        eVar.f5145h = new HashSet<>();
                    }
                    eVar.f5145h.add(str);
                }
            }
        } else {
            set = null;
        }
        C c6 = qVar.b;
        if (c6 == null) {
            jVar = null;
        } else {
            if (!c6.f8174i) {
                c6.g();
            }
            LinkedList<R6.k> linkedList = c6.f8180o;
            if (linkedList == null) {
                first = null;
            } else {
                if (linkedList.size() > 1) {
                    c6.h("Multiple 'any-setter' methods defined (%s vs %s)", c6.f8180o.get(0), c6.f8180o.get(1));
                    throw null;
                }
                first = c6.f8180o.getFirst();
            }
            if (first != null) {
                Class<?> clsU = first.u(0);
                jVar = first;
                if (clsU != String.class) {
                    jVar = first;
                    if (clsU != Object.class) {
                        throw new IllegalArgumentException(N.g("Invalid 'any-setter' annotation on method '", first.d.getName(), "()': first argument not of type String or Object, but ", clsU.getName()));
                    }
                }
            } else {
                if (!c6.f8174i) {
                    c6.g();
                }
                LinkedList<R6.j> linkedList2 = c6.f8181p;
                if (linkedList2 == null) {
                    first2 = null;
                } else {
                    if (linkedList2.size() > 1) {
                        c6.h("Multiple 'any-setter' fields defined (%s vs %s)", c6.f8181p.get(0), c6.f8181p.get(1));
                        throw null;
                    }
                    first2 = c6.f8181p.getFirst();
                }
                if (first2 != null) {
                    Class<?> clsE = first2.e();
                    jVar = first2;
                    if (!Map.class.isAssignableFrom(clsE)) {
                        jVar = first2;
                        if (!J6.l.class.isAssignableFrom(clsE)) {
                            throw new IllegalArgumentException(Q.e("Invalid 'any-setter' annotation on field '", first2.d(), "': type is not instance of `java.util.Map` or `JsonNode`"));
                        }
                    }
                }
            }
        }
        if (jVar != null) {
            boolean z7 = jVar instanceof C1046h;
            if (jVar instanceof R6.k) {
                R6.k kVar2 = (R6.k) jVar;
                iVarO = kVar2.t(0);
                J6.i iVarP = p(gVar, jVar, kVar2.t(1));
                aVar = new InterfaceC0893c.a(J6.x.a(((R6.k) jVar).d.getName()), iVarP, null, jVar, J6.w.f4034i);
                iVarK = iVarP;
            } else {
                if (!z7) {
                    gVar.i("Unrecognized mutator type for any-setter: " + b7.i.z(jVar.getClass()));
                    throw null;
                }
                J6.i iVarF = ((C1046h) jVar).f();
                if (iVarF.B()) {
                    J6.i iVarP2 = p(gVar, jVar, iVarF);
                    iVarO = iVarP2.o();
                    iVarK = iVarP2.k();
                    aVar = new InterfaceC0893c.a(J6.x.a(((C1046h) jVar).f8228c.getName()), iVarP2, null, jVar, J6.w.f4034i);
                } else {
                    uVarArr = uVarArrC;
                    if (!iVarF.u(J6.l.class) && !iVarF.u(W6.s.class)) {
                        gVar.i("Unsupported type for any-setter: " + b7.i.r(iVarF) + " -- only support `Map`s, `JsonNode` and `ObjectNode` ");
                        throw null;
                    }
                    J6.i iVarP3 = p(gVar, jVar, iVarF);
                    J6.i iVarK2 = gVar.k(J6.l.class);
                    C1046h c1046h = (C1046h) jVar;
                    bVar = new t.b(new InterfaceC0893c.a(J6.x.a(c1046h.f8228c.getName()), iVarP3, null, jVar, J6.w.f4034i), c1046h, iVarK2, gVar.t(iVarK2), fVar2.f3946l);
                    if (eVar.f5148k == null) {
                        throw new IllegalStateException("_anySetter already set to non-null");
                    }
                    eVar.f5148k = bVar;
                }
            }
            InterfaceC0893c.a aVar2 = aVar;
            Object objL = b.l(gVar, jVar);
            uVarArr = uVarArrC;
            if (objL == null) {
                objL = (J6.o) iVarO.f3984c;
            }
            Object objA = objL;
            if (objA == null) {
                objA = gVar.q(iVarO, aVar2);
            } else if (objA instanceof j) {
                objA = ((j) objA).a();
            }
            ?? r21 = objA;
            AbstractC0891a abstractC0891aD2 = fVar2.d();
            J6.j<?> jVarL = (abstractC0891aD2 == null || (objC = abstractC0891aD2.c(jVar)) == null) ? null : gVar.l(objC);
            if (jVarL == null) {
                jVarL = (J6.j) iVarK.f3984c;
            }
            if (jVarL != null) {
                jVarL = gVar.y(jVarL, aVar2, iVarK);
            }
            J6.j<?> jVar2 = jVarL;
            U6.e eVar2 = (U6.e) iVarK.d;
            if (z7) {
                Class<?> clsE2 = jVar.e();
                if (clsE2 == Map.class) {
                    clsE2 = LinkedHashMap.class;
                }
                bVar = new t.c(aVar2, jVar, iVarK, r21, jVar2, eVar2, N6.k.a(clsE2));
            } else {
                bVar = new t.d(aVar2, jVar, iVarK, r21, jVar2, eVar2);
            }
            if (eVar.f5148k == null) {
            }
        } else {
            uVarArr = uVarArrC;
            Set setEmptySet2 = c6 == null ? null : c6.f8184s;
            if (setEmptySet2 == null) {
                setEmptySet2 = Collections.emptySet();
            }
            if (setEmptySet2 != null) {
                Iterator it3 = setEmptySet2.iterator();
                while (it3.hasNext()) {
                    eVar.d((String) it3.next());
                }
            }
        }
        boolean z10 = fVar2.k(J6.p.USE_GETTERS_AS_SETTERS) && fVar2.k(J6.p.AUTO_DETECT_GETTERS);
        List<R6.s> listC = qVar.c();
        ArrayList<R6.s> arrayList = new ArrayList(Math.max(4, listC.size()));
        HashMap map = new HashMap();
        Iterator<R6.s> it4 = listC.iterator();
        while (it4.hasNext()) {
            R6.s next = it4.next();
            String name = next.getName();
            if (!b7.n.b(name, setEmptySet, set)) {
                if (next.u()) {
                    set2 = setEmptySet;
                } else {
                    set2 = setEmptySet;
                    Class<?> clsR = next.r();
                    if (clsR != null) {
                        Boolean bool = (Boolean) map.get(clsR);
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                            it = it4;
                            set3 = set;
                        } else {
                            if (clsR == String.class || clsR.isPrimitive()) {
                                it = it4;
                                set3 = set;
                                boolO0 = Boolean.FALSE;
                            } else {
                                fVar2.e(clsR).getClass();
                                it = it4;
                                set3 = set;
                                boolO0 = fVar2.d().o0(fVar2.j(clsR).e);
                                if (boolO0 == null) {
                                    boolO0 = Boolean.FALSE;
                                }
                            }
                            map.put(clsR, boolO0);
                            zBooleanValue = boolO0.booleanValue();
                        }
                        if (zBooleanValue) {
                            eVar.d(name);
                        }
                        setEmptySet = set2;
                        it4 = it;
                        set = set3;
                    }
                    arrayList.add(next);
                    setEmptySet = set2;
                    it4 = it;
                    set = set3;
                }
                it = it4;
                set3 = set;
                arrayList.add(next);
                setEmptySet = set2;
                it4 = it;
                set = set3;
            }
        }
        L6.k kVar3 = this.b;
        if (kVar3.c()) {
            C1359e c1359eA = kVar3.a();
            while (c1359eA.hasNext()) {
                ((g) c1359eA.next()).getClass();
            }
        }
        for (R6.s sVar : arrayList) {
            if (sVar.x()) {
                i10 = 0;
                uVarW = v(gVar, qVar, sVar, sVar.s().t(0));
            } else {
                i10 = 0;
                if (sVar.v()) {
                    uVarW = v(gVar, qVar, sVar, sVar.o().f());
                } else {
                    R6.k kVarP = sVar.p();
                    if (kVarP == null) {
                        uVarW = null;
                    } else if (z10) {
                        Class<?> returnType = kVarP.d.getReturnType();
                        if (Collection.class.isAssignableFrom(returnType) || Map.class.isAssignableFrom(returnType)) {
                            if (!b7.n.b(sVar.getName(), eVar.f5144g, eVar.f5145h)) {
                                uVarW = w(gVar, qVar, sVar);
                            }
                        } else if (!sVar.u() && sVar.getMetadata().e != null) {
                            uVarW = w(gVar, qVar, sVar);
                        }
                    }
                }
            }
            if (z4 && sVar.u()) {
                String name2 = sVar.getName();
                uVarArr2 = uVarArr;
                int length = uVarArr2.length;
                int i11 = i10;
                while (true) {
                    if (i11 >= length) {
                        kVar = null;
                        break;
                    }
                    u uVar = uVarArr2[i11];
                    if (name2.equals(uVar.f5171c.f4041a) && (uVar instanceof k)) {
                        kVar = (k) uVar;
                        break;
                    }
                    i11++;
                }
                if (kVar == null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (u uVar2 : uVarArr2) {
                        arrayList2.add(uVar2.f5171c.f4041a);
                    }
                    gVar.Q(qVar, sVar, "Could not find creator property with name %s (known Creator properties: %s)", b7.i.y(name2), arrayList2);
                    throw null;
                }
                if (uVarW != null) {
                    kVar.f5156o = uVarW;
                }
                Class<?>[] clsArrK = sVar.k();
                if (clsArrK == null) {
                    clsArrK = qVar.d();
                }
                kVar.z(clsArrK);
                eVar.e(kVar);
            } else {
                uVarArr2 = uVarArr;
                if (uVarW != null) {
                    Class<?>[] clsArrK2 = sVar.k();
                    if (clsArrK2 == null) {
                        clsArrK2 = qVar.d();
                    }
                    uVarW.z(clsArrK2);
                    eVar.e(uVarW);
                }
            }
            uVarArr = uVarArr2;
        }
    }

    public final u v(J6.g gVar, R6.q qVar, R6.s sVar, J6.i iVar) throws J6.k {
        R6.j jVarS = sVar.s();
        if (jVarS == null) {
            jVarS = sVar.o();
        }
        if (jVarS == null) {
            gVar.Q(qVar, sVar, "No non-constructor mutator available", new Object[0]);
            throw null;
        }
        J6.i iVarP = p(gVar, jVarS, iVar);
        U6.e eVar = (U6.e) iVarP.d;
        boolean z4 = jVarS instanceof R6.k;
        C1042d c1042d = qVar.e;
        u oVar = z4 ? new N6.o(sVar, iVarP, eVar, c1042d.f8217j, (R6.k) jVarS) : new N6.i(sVar, iVarP, eVar, c1042d.f8217j, (C1046h) jVarS);
        J6.j<?> jVarK = b.k(gVar, jVarS);
        if (jVarK == null) {
            jVarK = (J6.j) iVarP.f3984c;
        }
        if (jVarK != null) {
            oVar = oVar.C(gVar.y(jVarK, oVar, iVarP));
        }
        AbstractC0891a.C0054a c0054aJ = sVar.j();
        if (c0054aJ != null) {
            if (c0054aJ.f3938a == AbstractC0891a.C0054a.EnumC0055a.f3939a) {
                oVar.f5174h = c0054aJ.b;
            }
        }
        B bI = sVar.i();
        if (bI != null) {
            oVar.f5175i = bI;
        }
        return oVar;
    }

    public final A w(J6.g gVar, R6.q qVar, R6.s sVar) throws J6.k {
        R6.k kVarP = sVar.p();
        J6.i iVarP = p(gVar, kVarP, kVarP.f());
        u a10 = new A(sVar, iVarP, (U6.e) iVarP.d, qVar.e.f8217j, kVarP);
        J6.j<?> jVarK = b.k(gVar, kVarP);
        if (jVarK == null) {
            jVarK = (J6.j) iVarP.f3984c;
        }
        if (jVarK != null) {
            a10 = a10.C(gVar.y(jVarK, a10, iVarP));
        }
        return (A) a10;
    }
}
