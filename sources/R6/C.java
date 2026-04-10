package R6;

import A.N2;
import J6.AbstractC0891a;
import R6.D;
import R6.H;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import y6.InterfaceC3678b;
import y6.InterfaceC3684h;
import y6.w;

/* JADX INFO: loaded from: classes2.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final L6.n<?> f8169a;
    public final w b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f8170c;
    public final J6.i d;
    public final C1042d e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final H<?> f8171f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0891a f8172g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f8173h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f8174i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public LinkedHashMap<String, D> f8175j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public LinkedList<D> f8176k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public HashMap f8177l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public LinkedList<j> f8178m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public LinkedList<j> f8179n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public LinkedList<k> f8180o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public LinkedList<j> f8181p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public LinkedList<j> f8182q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public LinkedList<j> f8183r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public HashSet<String> f8184s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public LinkedHashMap<Object, j> f8185t;

    public C(L6.n nVar, boolean z4, J6.i iVar, C1042d c1042d, w wVar) {
        this.f8169a = nVar;
        this.f8170c = z4;
        this.d = iVar;
        this.e = c1042d;
        nVar.getClass();
        if (nVar.k(J6.p.USE_ANNOTATIONS)) {
            this.f8173h = true;
            this.f8172g = nVar.d();
        } else {
            this.f8173h = false;
            this.f8172g = A.f8165a;
        }
        this.f8171f = nVar.g(iVar.f3983a, c1042d);
        this.b = wVar;
        nVar.k(J6.p.USE_STD_BEAN_NAMING);
    }

    public static boolean f(D d, LinkedList linkedList) {
        if (linkedList != null) {
            String str = d.f8188f.f4041a;
            int size = linkedList.size();
            for (int i10 = 0; i10 < size; i10++) {
                if (((D) linkedList.get(i10)).f8188f.f4041a.equals(str)) {
                    linkedList.set(i10, d);
                    return true;
                }
            }
        }
        return false;
    }

    public final void a(LinkedHashMap linkedHashMap, n nVar) {
        D dE;
        InterfaceC3684h.a aVarE;
        AbstractC0891a abstractC0891a = this.f8172g;
        String strO = abstractC0891a.o(nVar);
        if (strO == null) {
            strO = "";
        }
        J6.x xVarU = abstractC0891a.u(nVar);
        boolean z4 = (xVarU == null || xVarU.d()) ? false : true;
        if (!z4) {
            if (strO.isEmpty() || (aVarE = abstractC0891a.e(this.f8169a, nVar.f8236c)) == null || aVarE == InterfaceC3684h.a.d) {
                return;
            } else {
                xVarU = J6.x.a(strO);
            }
        }
        String strB = b(strO);
        if (z4 && strB.isEmpty()) {
            String str = xVarU.f4041a;
            dE = (D) linkedHashMap.get(str);
            if (dE == null) {
                dE = new D(this.f8169a, this.f8172g, this.f8170c, xVarU, xVarU);
                linkedHashMap.put(str, dE);
            }
        } else {
            dE = e(linkedHashMap, strB);
        }
        D d = dE;
        d.f8190h = new D.e<>(nVar, d.f8190h, xVarU, z4, true, false);
        this.f8176k.add(d);
    }

    public final String b(String str) {
        J6.x xVar;
        HashMap map = this.f8177l;
        return (map == null || (xVar = (J6.x) map.get(J6.x.b(str, null))) == null) ? str : xVar.f4041a;
    }

    public final void c(String str) {
        if (this.f8170c || str == null) {
            return;
        }
        if (this.f8184s == null) {
            this.f8184s = new HashSet<>();
        }
        this.f8184s.add(str);
    }

    public final void d(InterfaceC3678b.a aVar, j jVar) {
        if (aVar == null) {
            return;
        }
        if (this.f8185t == null) {
            this.f8185t = new LinkedHashMap<>();
        }
        LinkedHashMap<Object, j> linkedHashMap = this.f8185t;
        Object obj = aVar.f30265a;
        j jVarPut = linkedHashMap.put(obj, jVar);
        if (jVarPut == null || jVarPut.getClass() != jVar.getClass()) {
            return;
        }
        throw new IllegalArgumentException("Duplicate injectable value with id '" + obj + "' (of type " + obj.getClass().getName() + ")");
    }

    public final D e(LinkedHashMap linkedHashMap, String str) {
        D d = (D) linkedHashMap.get(str);
        if (d != null) {
            return d;
        }
        J6.x xVarA = J6.x.a(str);
        D d10 = new D(this.f8169a, this.f8172g, this.f8170c, xVarA, xVarA);
        linkedHashMap.put(str, d10);
        return d10;
    }

    /* JADX WARN: Removed duplicated region for block: B:178:0x0334  */
    /* JADX WARN: Removed duplicated region for block: B:437:0x077f  */
    /* JADX WARN: Removed duplicated region for block: B:473:0x0816  */
    /* JADX WARN: Removed duplicated region for block: B:493:0x086a  */
    /* JADX WARN: Removed duplicated region for block: B:512:0x08a5  */
    /* JADX WARN: Removed duplicated region for block: B:538:0x091a  */
    /* JADX WARN: Removed duplicated region for block: B:539:0x0921  */
    /* JADX WARN: Removed duplicated region for block: B:543:0x0933  */
    /* JADX WARN: Removed duplicated region for block: B:554:0x0954  */
    /* JADX WARN: Removed duplicated region for block: B:556:0x095a  */
    /* JADX WARN: Removed duplicated region for block: B:557:0x0960  */
    /* JADX WARN: Removed duplicated region for block: B:561:0x0975 A[LOOP:20: B:559:0x096f->B:561:0x0975, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:564:0x098b  */
    /* JADX WARN: Removed duplicated region for block: B:578:0x09c6  */
    /* JADX WARN: Removed duplicated region for block: B:594:0x0a20  */
    /* JADX WARN: Removed duplicated region for block: B:599:0x0a44  */
    /* JADX WARN: Removed duplicated region for block: B:603:0x0a50  */
    /* JADX WARN: Removed duplicated region for block: B:782:0x0943 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void g() {
        LinkedList<D> linkedList;
        H<?> h10;
        w wVar;
        AbstractC0891a abstractC0891a;
        J6.y yVar;
        boolean zK;
        Iterator<D> it;
        boolean z4;
        String[] strArrS;
        Collection<D> collectionValues;
        J6.x xVarD0;
        String strC;
        HashSet<String> hashSet;
        D.e<n> eVar;
        D.e<k> eVar2;
        D.e<C1046h> eVar3;
        D.e<k> eVar4;
        w.a aVarC;
        D.e<k> eVar5;
        D.e<C1046h> eVar6;
        D.e<n> eVar7;
        D.e<k> eVar8;
        boolean z7;
        String strO;
        J6.x xVar;
        boolean z10;
        boolean z11;
        boolean zA;
        String strO2;
        J6.x xVar2;
        boolean z12;
        boolean zA2;
        J6.x xVarB;
        boolean z13;
        boolean z14;
        boolean z15;
        LinkedHashMap<String, D> linkedHashMap = new LinkedHashMap<>();
        boolean z16 = this.f8170c;
        L6.n<?> nVar = this.f8169a;
        boolean z17 = (z16 || nVar.k(J6.p.ALLOW_FINAL_FIELDS_AS_MUTATORS)) ? false : true;
        boolean zK2 = nVar.k(J6.p.PROPAGATE_TRANSIENT_MARKER);
        C1042d c1042d = this.e;
        Iterator it2 = c1042d.i().iterator();
        while (true) {
            boolean zHasNext = it2.hasNext();
            linkedList = null;
            h10 = this.f8171f;
            wVar = this.b;
            abstractC0891a = this.f8172g;
            if (!zHasNext) {
                break;
            }
            C1046h c1046h = (C1046h) it2.next();
            Boolean bool = Boolean.TRUE;
            if (bool.equals(abstractC0891a.h0(nVar, c1046h))) {
                if (this.f8182q == null) {
                    this.f8182q = new LinkedList<>();
                }
                this.f8182q.add(c1046h);
            }
            if (bool.equals(abstractC0891a.i0(c1046h))) {
                if (this.f8183r == null) {
                    this.f8183r = new LinkedList<>();
                }
                this.f8183r.add(c1046h);
            } else {
                boolean zEquals = bool.equals(abstractC0891a.e0(c1046h));
                boolean zEquals2 = bool.equals(abstractC0891a.g0(c1046h));
                if (zEquals || zEquals2) {
                    if (zEquals) {
                        if (this.f8179n == null) {
                            this.f8179n = new LinkedList<>();
                        }
                        this.f8179n.add(c1046h);
                    }
                    if (zEquals2) {
                        if (this.f8181p == null) {
                            this.f8181p = new LinkedList<>();
                        }
                        this.f8181p.add(c1046h);
                    }
                } else {
                    String strO3 = abstractC0891a.o(c1046h);
                    if (strO3 == null) {
                        strO3 = c1046h.f8228c.getName();
                    }
                    wVar.getClass();
                    if (strO3 != null) {
                        J6.x xVarB2 = J6.x.b(strO3, null);
                        J6.x xVarO = abstractC0891a.O(nVar, c1046h, xVarB2);
                        if (xVarO != null && !xVarO.equals(xVarB2)) {
                            if (this.f8177l == null) {
                                this.f8177l = new HashMap();
                            }
                            this.f8177l.put(xVarO, xVarB2);
                        }
                        J6.x xVarV = z16 ? abstractC0891a.v(c1046h) : abstractC0891a.u(c1046h);
                        boolean z18 = xVarV != null;
                        if (z18 && xVarV.d()) {
                            xVarB = J6.x.b(strO3, null);
                            z13 = false;
                        } else {
                            xVarB = xVarV;
                            z13 = z18;
                        }
                        boolean zA3 = xVarB != null;
                        if (!zA3) {
                            H.a aVar = (H.a) h10;
                            aVar.getClass();
                            zA3 = aVar.e.a(c1046h.f8228c);
                        }
                        boolean zL0 = abstractC0891a.l0(c1046h);
                        if (!Modifier.isTransient(c1046h.f8228c.getModifiers()) || z18) {
                            z14 = zA3;
                            z15 = zL0;
                        } else if (zK2) {
                            z14 = false;
                            z15 = true;
                        } else {
                            z15 = zL0;
                            z14 = false;
                        }
                        if (!z17 || xVarB != null || z15 || !Modifier.isFinal(c1046h.f8228c.getModifiers())) {
                            D dE = e(linkedHashMap, strO3);
                            dE.f8189g = new D.e<>(c1046h, dE.f8189g, xVarB, z13, z14, z15);
                        }
                    }
                }
            }
        }
        for (k kVar : c1042d.h()) {
            int parameterCount = kVar.d.getParameterCount();
            Method method = kVar.d;
            if (parameterCount == 0) {
                Class<?> returnType = method.getReturnType();
                if (returnType != Void.TYPE && (returnType != Void.class || nVar.k(J6.p.ALLOW_VOID_VALUED_PROPERTIES))) {
                    Boolean bool2 = Boolean.TRUE;
                    if (bool2.equals(abstractC0891a.e0(kVar))) {
                        if (this.f8178m == null) {
                            this.f8178m = new LinkedList<>();
                        }
                        this.f8178m.add(kVar);
                    } else if (bool2.equals(abstractC0891a.h0(nVar, kVar))) {
                        if (this.f8182q == null) {
                            this.f8182q = new LinkedList<>();
                        }
                        this.f8182q.add(kVar);
                    } else if (bool2.equals(abstractC0891a.i0(kVar))) {
                        if (this.f8183r == null) {
                            this.f8183r = new LinkedList<>();
                        }
                        this.f8183r.add(kVar);
                    } else {
                        J6.x xVarV2 = abstractC0891a.v(kVar);
                        boolean z19 = xVarV2 != null;
                        if (z19) {
                            strO = abstractC0891a.o(kVar);
                            if (strO == null && (strO = wVar.c(kVar, method.getName())) == null) {
                                strO = wVar.a(kVar, method.getName());
                            }
                            if (strO == null) {
                                strO = method.getName();
                            }
                            if (xVarV2.d()) {
                                xVarV2 = J6.x.b(strO, null);
                                z19 = false;
                            }
                            xVar = xVarV2;
                            z10 = z19;
                            z11 = true;
                        } else {
                            strO = abstractC0891a.o(kVar);
                            if (strO == null) {
                                strO = wVar.c(kVar, method.getName());
                            }
                            if (strO == null) {
                                strO = wVar.a(kVar, method.getName());
                                if (strO != null) {
                                    H.a aVar2 = (H.a) h10;
                                    aVar2.getClass();
                                    zA = aVar2.b.a(method);
                                }
                            } else {
                                H.a aVar3 = (H.a) h10;
                                aVar3.getClass();
                                zA = aVar3.f8207a.a(method);
                            }
                            xVar = xVarV2;
                            z10 = z19;
                            z11 = zA;
                        }
                        String strB = b(strO);
                        boolean zL02 = abstractC0891a.l0(kVar);
                        D dE2 = e(linkedHashMap, strB);
                        dE2.f8191i = new D.e<>(kVar, dE2.f8191i, xVar, z10, z11, zL02);
                    }
                }
            } else if (parameterCount == 1) {
                J6.x xVarU = abstractC0891a.u(kVar);
                boolean z20 = xVarU != null;
                if (z20) {
                    strO2 = abstractC0891a.o(kVar);
                    if (strO2 == null) {
                        strO2 = wVar.b(method.getName());
                    }
                    if (strO2 == null) {
                        strO2 = method.getName();
                    }
                    if (xVarU.d()) {
                        xVarU = J6.x.b(strO2, null);
                        z20 = false;
                    }
                    xVar2 = xVarU;
                    z12 = z20;
                    zA2 = true;
                } else {
                    strO2 = abstractC0891a.o(kVar);
                    if (strO2 == null) {
                        strO2 = wVar.b(method.getName());
                    }
                    if (strO2 != null) {
                        H.a aVar4 = (H.a) h10;
                        aVar4.getClass();
                        xVar2 = xVarU;
                        z12 = z20;
                        zA2 = aVar4.f8208c.a(method);
                    }
                }
                String strB2 = b(strO2);
                boolean zL03 = abstractC0891a.l0(kVar);
                D dE3 = e(linkedHashMap, strB2);
                dE3.f8192j = new D.e<>(kVar, dE3.f8192j, xVar2, z12, zA2, zL03);
            } else if (parameterCount == 2 && Boolean.TRUE.equals(abstractC0891a.g0(kVar))) {
                if (this.f8180o == null) {
                    this.f8180o = new LinkedList<>();
                }
                this.f8180o.add(kVar);
            }
        }
        Boolean boolValueOf = c1042d.f8221n;
        if (boolValueOf == null) {
            Annotation[] annotationArr = b7.i.f11433a;
            Class<?> cls = c1042d.b;
            if (Modifier.isStatic(cls.getModifiers())) {
                z7 = false;
                boolValueOf = Boolean.valueOf(z7);
                c1042d.f8221n = boolValueOf;
            } else {
                if ((b7.i.w(cls) ? null : cls.getEnclosingClass()) != null) {
                    z7 = true;
                }
                boolValueOf = Boolean.valueOf(z7);
                c1042d.f8221n = boolValueOf;
            }
        }
        if (!boolValueOf.booleanValue() && this.f8173h) {
            for (C1044f c1044f : c1042d.g().b) {
                if (this.f8176k == null) {
                    this.f8176k = new LinkedList<>();
                }
                int parameterCount2 = c1044f.d.getParameterCount();
                for (int i10 = 0; i10 < parameterCount2; i10++) {
                    a(linkedHashMap, c1044f.r(i10));
                }
            }
            for (k kVar2 : c1042d.g().f8223c) {
                if (this.f8176k == null) {
                    this.f8176k = new LinkedList<>();
                }
                int parameterCount3 = kVar2.d.getParameterCount();
                for (int i11 = 0; i11 < parameterCount3; i11++) {
                    a(linkedHashMap, kVar2.r(i11));
                }
            }
        }
        Iterator<D> it3 = linkedHashMap.values().iterator();
        while (it3.hasNext()) {
            D next = it3.next();
            if (!D.F(next.f8189g) && !D.F(next.f8191i) && !D.F(next.f8192j) && !D.F(next.f8190h)) {
                it3.remove();
            } else if (D.E(next.f8189g) || D.E(next.f8191i) || D.E(next.f8192j) || D.E(next.f8190h)) {
                if (!D.D(next.f8189g) && !D.D(next.f8191i) && !D.D(next.f8192j)) {
                    for (D.e eVar9 = next.f8190h; eVar9 != null; eVar9 = eVar9.b) {
                        if (eVar9.f8201f || eVar9.f8200c == null || !eVar9.d) {
                        }
                    }
                    it3.remove();
                    c(next.getName());
                }
                D.e<C1046h> eVarD = next.f8189g;
                if (eVarD != null) {
                    eVarD = eVarD.d();
                }
                next.f8189g = eVarD;
                D.e<k> eVarD2 = next.f8191i;
                if (eVarD2 != null) {
                    eVarD2 = eVarD2.d();
                }
                next.f8191i = eVarD2;
                D.e<k> eVarD3 = next.f8192j;
                if (eVarD3 != null) {
                    eVarD3 = eVarD3.d();
                }
                next.f8192j = eVarD3;
                D.e<n> eVarD4 = next.f8190h;
                if (eVarD4 != null) {
                    eVarD4 = eVarD4.d();
                }
                next.f8190h = eVarD4;
                if (!next.e()) {
                    c(next.getName());
                }
            }
        }
        boolean zK3 = nVar.k(J6.p.INFER_PROPERTY_MUTATORS);
        for (D d : linkedHashMap.values()) {
            C c6 = z16 ? null : this;
            w.a aVar5 = w.a.f30298a;
            boolean z21 = d.b;
            AbstractC0891a abstractC0891a2 = d.d;
            if (abstractC0891a2 == null || (!z21 ? ((eVar = d.f8190h) == null || (aVarC = abstractC0891a2.C(eVar.f8199a)) == null || aVarC == aVar5) && (((eVar2 = d.f8192j) == null || (aVarC = abstractC0891a2.C(eVar2.f8199a)) == null || aVarC == aVar5) && (((eVar3 = d.f8189g) == null || (aVarC = abstractC0891a2.C(eVar3.f8199a)) == null || aVarC == aVar5) && ((eVar4 = d.f8191i) == null || (aVarC = abstractC0891a2.C(eVar4.f8199a)) == null || aVarC == aVar5))) : ((eVar5 = d.f8191i) == null || (aVarC = abstractC0891a2.C(eVar5.f8199a)) == null || aVarC == aVar5) && (((eVar6 = d.f8189g) == null || (aVarC = abstractC0891a2.C(eVar6.f8199a)) == null || aVarC == aVar5) && (((eVar7 = d.f8190h) == null || (aVarC = abstractC0891a2.C(eVar7.f8199a)) == null || aVarC == aVar5) && ((eVar8 = d.f8192j) == null || (aVarC = abstractC0891a2.C(eVar8.f8199a)) == null || aVarC == aVar5))))) {
                aVarC = null;
            }
            if (aVarC != null) {
                aVar5 = aVarC;
            }
            int iOrdinal = aVar5.ordinal();
            if (iOrdinal == 1) {
                if (c6 != null) {
                    c6.c(d.getName());
                    Set setI = D.I(d.f8190h, D.I(d.f8192j, D.I(d.f8191i, D.I(d.f8189g, null))));
                    if (setI == null) {
                        setI = Collections.emptySet();
                    }
                    Iterator it4 = setI.iterator();
                    while (it4.hasNext()) {
                        c6.c(((J6.x) it4.next()).f4041a);
                    }
                }
                d.f8192j = null;
                d.f8190h = null;
                if (!z21) {
                    d.f8189g = null;
                }
            } else if (iOrdinal == 2) {
                d.f8191i = null;
                if (z21) {
                    d.f8189g = null;
                }
            } else if (iOrdinal != 3) {
                D.e<k> eVarF = d.f8191i;
                if (eVarF != null) {
                    eVarF = eVarF.f();
                }
                d.f8191i = eVarF;
                D.e<n> eVarF2 = d.f8190h;
                if (eVarF2 != null) {
                    eVarF2 = eVarF2.f();
                }
                d.f8190h = eVarF2;
                if (!zK3 || d.f8191i == null) {
                    D.e<C1046h> eVarF3 = d.f8189g;
                    if (eVarF3 != null) {
                        eVarF3 = eVarF3.f();
                    }
                    d.f8189g = eVarF3;
                    D.e<k> eVarF4 = d.f8192j;
                    if (eVarF4 != null) {
                        eVarF4 = eVarF4.f();
                    }
                    d.f8192j = eVarF4;
                }
            }
        }
        Iterator<Map.Entry<String, D>> it5 = linkedHashMap.entrySet().iterator();
        LinkedList<D> linkedList2 = null;
        while (it5.hasNext()) {
            D value = it5.next().getValue();
            Set setI2 = D.I(value.f8190h, D.I(value.f8192j, D.I(value.f8191i, D.I(value.f8189g, null))));
            if (setI2 == null) {
                setI2 = Collections.emptySet();
            }
            if (!setI2.isEmpty()) {
                it5.remove();
                if (linkedList2 == null) {
                    linkedList2 = new LinkedList();
                }
                if (setI2.size() == 1) {
                    linkedList2.add(new D(value, (J6.x) setI2.iterator().next()));
                } else {
                    HashMap map = new HashMap();
                    value.H(setI2, map, value.f8189g);
                    value.H(setI2, map, value.f8191i);
                    value.H(setI2, map, value.f8192j);
                    value.H(setI2, map, value.f8190h);
                    linkedList2.addAll(map.values());
                }
            }
        }
        if (linkedList2 != null) {
            for (D d10 : linkedList2) {
                String name = d10.getName();
                D d11 = linkedHashMap.get(name);
                if (d11 == null) {
                    linkedHashMap.put(name, d10);
                } else {
                    d11.N(d10);
                }
                if (f(d10, this.f8176k) && (hashSet = this.f8184s) != null) {
                    hashSet.remove(name);
                }
            }
        }
        for (C1046h c1046h2 : c1042d.i()) {
            d(abstractC0891a.p(c1046h2), c1046h2);
        }
        for (k kVar3 : c1042d.h()) {
            if (kVar3.d.getParameterCount() == 1) {
                d(abstractC0891a.p(kVar3), kVar3);
            }
        }
        for (D d12 : linkedHashMap.values()) {
            if (z16) {
                D.e<k> eVar10 = d12.f8191i;
                if (eVar10 != null) {
                    d12.f8191i = D.G(d12.f8191i, D.L(0, eVar10, d12.f8189g, d12.f8190h, d12.f8192j));
                } else {
                    D.e<C1046h> eVar11 = d12.f8189g;
                    if (eVar11 != null) {
                        d12.f8189g = D.G(d12.f8189g, D.L(0, eVar11, d12.f8190h, d12.f8192j));
                    }
                }
            } else {
                D.e<n> eVar12 = d12.f8190h;
                if (eVar12 != null) {
                    d12.f8190h = D.G(d12.f8190h, D.L(0, eVar12, d12.f8192j, d12.f8189g, d12.f8191i));
                } else {
                    D.e<k> eVar13 = d12.f8192j;
                    if (eVar13 != null) {
                        d12.f8192j = D.G(d12.f8192j, D.L(0, eVar13, d12.f8189g, d12.f8191i));
                    } else {
                        D.e<C1046h> eVar14 = d12.f8189g;
                        if (eVar14 != null) {
                            d12.f8189g = D.G(d12.f8189g, D.L(0, eVar14, d12.f8191i));
                        }
                    }
                }
            }
        }
        Object objW = abstractC0891a.w(c1042d);
        if (objW != null) {
            if (objW instanceof J6.y) {
                yVar = (J6.y) objW;
            } else {
                if (!(objW instanceof Class)) {
                    throw new IllegalStateException("AnnotationIntrospector returned PropertyNamingStrategy definition of type " + objW.getClass().getName() + "; expected type PropertyNamingStrategy or Class<PropertyNamingStrategy> instead");
                }
                Class cls2 = (Class) objW;
                if (cls2 != J6.y.class) {
                    if (!J6.y.class.isAssignableFrom(cls2)) {
                        throw new IllegalStateException(N2.f(cls2, new StringBuilder("AnnotationIntrospector returned Class "), "; expected Class<PropertyNamingStrategy>"));
                    }
                    nVar.h();
                    yVar = (J6.y) b7.i.h(cls2, nVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
                }
            }
            if (yVar != null) {
                D[] dArr = (D[]) linkedHashMap.values().toArray(new D[linkedHashMap.size()]);
                linkedHashMap.clear();
                for (D d13 : dArr) {
                    J6.x xVar3 = d13.e;
                    if (!d13.z() || nVar.k(J6.p.ALLOW_EXPLICIT_PROPERTY_RENAMING)) {
                        if (z16) {
                            if (d13.f8191i != null) {
                                d13.p();
                                strC = yVar.c(xVar3.f4041a);
                            } else if (d13.v()) {
                                d13.o();
                                strC = yVar.b(xVar3.f4041a);
                            } else {
                                strC = null;
                            }
                        } else if (d13.x()) {
                            D.e<k> eVar15 = d13.f8192j;
                            if (eVar15 != null) {
                            }
                            strC = yVar.d(xVar3.f4041a);
                        } else if (d13.u()) {
                            d13.m();
                            strC = yVar.a(xVar3.f4041a);
                        } else if (d13.v()) {
                            D.e<C1046h> eVar16 = d13.f8189g;
                            if (eVar16 != null) {
                            }
                            strC = yVar.b(xVar3.f4041a);
                        } else {
                            D.e<k> eVar17 = d13.f8191i;
                            if (eVar17 != null) {
                                if (eVar17 != null) {
                                }
                                strC = yVar.c(xVar3.f4041a);
                            }
                        }
                    }
                    if (strC == null || xVar3.f4041a.equals(strC)) {
                        strC = xVar3.f4041a;
                    } else {
                        J6.x xVar4 = d13.e;
                        xVar4.getClass();
                        J6.x xVar5 = strC.equals(xVar4.f4041a) ? xVar4 : new J6.x(strC, xVar4.b);
                        if (xVar5 != xVar4) {
                            d13 = new D(d13, xVar5);
                        }
                    }
                    D d14 = linkedHashMap.get(strC);
                    if (d14 == null) {
                        linkedHashMap.put(strC, d13);
                    } else {
                        d14.N(d13);
                    }
                    f(d13, this.f8176k);
                }
            }
            for (D d15 : linkedHashMap.values()) {
                D.e<C1046h> eVarB = d15.f8189g;
                if (eVarB != null) {
                    eVarB = eVarB.b();
                }
                d15.f8189g = eVarB;
                D.e<k> eVarB2 = d15.f8191i;
                if (eVarB2 != null) {
                    eVarB2 = eVarB2.b();
                }
                d15.f8191i = eVarB2;
                D.e<k> eVarB3 = d15.f8192j;
                if (eVarB3 != null) {
                    eVarB3 = eVarB3.b();
                }
                d15.f8192j = eVarB3;
                D.e<n> eVarB4 = d15.f8190h;
                if (eVarB4 != null) {
                    eVarB4 = eVarB4.b();
                }
                d15.f8190h = eVarB4;
            }
            if (nVar.k(J6.p.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
                Iterator<Map.Entry<String, D>> it6 = linkedHashMap.entrySet().iterator();
                while (it6.hasNext()) {
                    D value2 = it6.next().getValue();
                    j jVarP = value2.P();
                    if (jVarP != null && (xVarD0 = abstractC0891a.d0(jVarP)) != null && xVarD0.c() && !xVarD0.equals(value2.e)) {
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                        }
                        linkedList.add(new D(value2, xVarD0));
                        it6.remove();
                    }
                }
                if (linkedList != null) {
                    for (D d16 : linkedList) {
                        String name2 = d16.getName();
                        D d17 = linkedHashMap.get(name2);
                        if (d17 == null) {
                            linkedHashMap.put(name2, d16);
                        } else {
                            d17.N(d16);
                        }
                    }
                }
            }
            Boolean boolT = abstractC0891a.T(c1042d);
            zK = boolT != null ? nVar.k(J6.p.SORT_PROPERTIES_ALPHABETICALLY) : boolT.booleanValue();
            it = linkedHashMap.values().iterator();
            while (true) {
                if (!it.hasNext()) {
                    if (it.next().getMetadata().f4037c != null) {
                        z4 = true;
                        break;
                    }
                } else {
                    z4 = false;
                    break;
                }
            }
            strArrS = abstractC0891a.S(c1042d);
            if (!zK || z4 || this.f8176k != null || strArrS != null) {
                int size = linkedHashMap.size();
                Map<? extends Object, ? extends Object> treeMap = !zK ? new TreeMap<>() : new LinkedHashMap<>(size + size);
                for (D d18 : linkedHashMap.values()) {
                    treeMap.put(d18.getName(), d18);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(size + size);
                if (strArrS != null) {
                    for (String name3 : strArrS) {
                        D d19 = (D) treeMap.remove(name3);
                        if (d19 == null) {
                            Iterator<D> it7 = linkedHashMap.values().iterator();
                            while (true) {
                                if (!it7.hasNext()) {
                                    break;
                                }
                                D next2 = it7.next();
                                if (name3.equals(next2.f8188f.f4041a)) {
                                    name3 = next2.getName();
                                    d19 = next2;
                                    break;
                                }
                            }
                        }
                        if (d19 != null) {
                            linkedHashMap2.put(name3, d19);
                        }
                    }
                }
                if (z4) {
                    TreeMap treeMap2 = new TreeMap();
                    Iterator<Map.Entry<? extends Object, ? extends Object>> it8 = treeMap.entrySet().iterator();
                    while (it8.hasNext()) {
                        D d20 = (D) it8.next().getValue();
                        Integer num = d20.getMetadata().f4037c;
                        if (num != null) {
                            treeMap2.put(num, d20);
                            it8.remove();
                        }
                    }
                    for (D d21 : treeMap2.values()) {
                        linkedHashMap2.put(d21.getName(), d21);
                    }
                }
                if (this.f8176k != null && (!zK || nVar.k(J6.p.SORT_CREATOR_PROPERTIES_FIRST))) {
                    if (zK) {
                        collectionValues = this.f8176k;
                    } else {
                        TreeMap treeMap3 = new TreeMap();
                        for (D d22 : this.f8176k) {
                            treeMap3.put(d22.getName(), d22);
                        }
                        collectionValues = treeMap3.values();
                    }
                    for (D d23 : collectionValues) {
                        String name4 = d23.getName();
                        if (treeMap.containsKey(name4)) {
                            linkedHashMap2.put(name4, d23);
                        }
                    }
                }
                linkedHashMap2.putAll(treeMap);
                linkedHashMap.clear();
                linkedHashMap.putAll(linkedHashMap2);
            }
            this.f8175j = linkedHashMap;
            this.f8174i = true;
        }
        nVar.b.getClass();
        yVar = null;
        if (yVar != null) {
        }
        while (r1.hasNext()) {
        }
        if (nVar.k(J6.p.USE_WRAPPER_NAME_AS_PROPERTY_NAME)) {
        }
        Boolean boolT2 = abstractC0891a.T(c1042d);
        if (boolT2 != null) {
        }
        it = linkedHashMap.values().iterator();
        while (true) {
            if (!it.hasNext()) {
            }
        }
        strArrS = abstractC0891a.S(c1042d);
        if (!zK) {
            int size2 = linkedHashMap.size();
            if (!zK) {
            }
            while (r7.hasNext()) {
            }
            LinkedHashMap linkedHashMap22 = new LinkedHashMap(size2 + size2);
            if (strArrS != null) {
            }
            if (z4) {
            }
            if (this.f8176k != null) {
                if (zK) {
                }
                while (r1.hasNext()) {
                }
            }
            linkedHashMap22.putAll(treeMap);
            linkedHashMap.clear();
            linkedHashMap.putAll(linkedHashMap22);
        }
        this.f8175j = linkedHashMap;
        this.f8174i = true;
    }

    public final void h(String str, Object... objArr) {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new IllegalArgumentException("Problem with definition of " + this.e + ": " + str);
    }
}
