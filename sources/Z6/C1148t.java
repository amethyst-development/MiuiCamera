package Z6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import Y6.l;
import b7.C1358d;
import b7.C1360f;
import b7.n;
import java.io.IOException;
import java.lang.reflect.Modifier;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.SortedMap;
import java.util.TreeMap;
import y6.InterfaceC3687k;
import y6.InterfaceC3692p;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1148t extends X6.h<Map<?, ?>> implements X6.i {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final a7.l f10471r = a7.o.o();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final InterfaceC3694r.a f10472s = InterfaceC3694r.a.d;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0893c f10473c;
    public final boolean d;
    public final J6.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.i f10474f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J6.n<Object> f10475g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.n<Object> f10476h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U6.h f10477i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Y6.l f10478j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Set<String> f10479k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Set<String> f10480l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Object f10481m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Object f10482n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f10483o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n.a f10484p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f10485q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1148t(C1148t c1148t, InterfaceC0893c interfaceC0893c, J6.n<?> nVar, J6.n<?> nVar2, Set<String> set, Set<String> set2) {
        super(Map.class, 0);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f10479k = set;
        this.f10480l = set2;
        this.e = c1148t.e;
        this.f10474f = c1148t.f10474f;
        this.d = c1148t.d;
        this.f10477i = c1148t.f10477i;
        this.f10475g = nVar;
        this.f10476h = nVar2;
        this.f10478j = l.b.f10276a;
        this.f10473c = interfaceC0893c;
        this.f10481m = c1148t.f10481m;
        this.f10485q = c1148t.f10485q;
        this.f10482n = c1148t.f10482n;
        this.f10483o = c1148t.f10483o;
        this.f10484p = b7.n.a(set, set2);
    }

    public static C1148t q(Set<String> set, Set<String> set2, J6.i iVar, boolean z4, U6.h hVar, J6.n<Object> nVar, J6.n<Object> nVar2, Object obj) {
        J6.i iVarO;
        J6.i iVar2;
        boolean z7;
        if (iVar == null) {
            iVar2 = f10471r;
            iVarO = iVar2;
        } else {
            J6.i iVarO2 = iVar.o();
            iVarO = iVar.u(Properties.class) ? a7.o.o() : iVar.k();
            iVar2 = iVarO2;
        }
        if (z4) {
            z7 = iVarO.f3983a == Object.class ? false : z4;
        } else {
            z7 = iVarO != null && Modifier.isFinal(iVarO.f3983a.getModifiers());
        }
        C1148t c1148t = new C1148t(set, set2, iVar2, iVarO, z7, hVar, nVar, nVar2);
        if (obj == null) {
            return c1148t;
        }
        b7.i.F(c1148t, C1148t.class, "withFilterId");
        return new C1148t(c1148t, obj, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0151  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<?> nVarG;
        J6.n<Object> nVarG2;
        J6.n<Object> nVarJ;
        J6.i iVar;
        boolean z4;
        Set<String> set;
        Set<String> set2;
        boolean zBooleanValue;
        InterfaceC3687k.d dVarK;
        boolean z7;
        C1148t c1148t;
        InterfaceC3694r.b bVarB;
        boolean zD;
        Object objB;
        Object objM;
        Boolean boolB;
        AbstractC0891a abstractC0891aD = c6.f3931a.d();
        R6.j jVarA = interfaceC0893c == null ? null : interfaceC0893c.a();
        if (jVarA != null && abstractC0891aD != null) {
            Object objS = abstractC0891aD.s(jVarA);
            nVarG = objS != null ? c6.G(jVarA, objS) : null;
            Object objD = abstractC0891aD.d(jVarA);
            nVarG2 = objD != null ? c6.G(jVarA, objD) : null;
            if (nVarG2 == null) {
                nVarG2 = this.f10476h;
            }
            nVarJ = Q.j(c6, interfaceC0893c, nVarG2);
            iVar = this.f10474f;
            if (nVarJ == null && this.d && !iVar.A()) {
                nVarJ = c6.p(iVar, interfaceC0893c);
            }
            J6.n<Object> nVar = nVarJ;
            if (nVarG == null) {
                nVarG = this.f10475g;
            }
            J6.n<?> nVarR = nVarG != null ? c6.r(this.e, interfaceC0893c) : c6.B(nVarG, interfaceC0893c);
            z4 = jVarA == null && abstractC0891aD != null;
            J6.A a10 = c6.f3931a;
            Set<String> hashSet = this.f10479k;
            Set<String> hashSet2 = this.f10480l;
            if (z4) {
                set = hashSet;
                set2 = hashSet2;
                zBooleanValue = false;
            } else {
                InterfaceC3692p.a aVarH = abstractC0891aD.H(a10, jVarA);
                Set<String> setEmptySet = aVarH.f30289c ? Collections.emptySet() : aVarH.f30288a;
                if (setEmptySet != null && !setEmptySet.isEmpty()) {
                    hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                    Iterator<String> it = setEmptySet.iterator();
                    while (it.hasNext()) {
                        hashSet.add(it.next());
                    }
                }
                Set<String> set3 = abstractC0891aD.K(a10, jVarA).f30297a;
                if (set3 != null) {
                    hashSet2 = hashSet2 == null ? new HashSet<>() : new HashSet(hashSet2);
                    Iterator<String> it2 = set3.iterator();
                    while (it2.hasNext()) {
                        hashSet2.add(it2.next());
                    }
                }
                zBooleanValue = Boolean.TRUE.equals(abstractC0891aD.T(jVarA));
                set = hashSet;
                set2 = hashSet2;
            }
            dVarK = Q.k(c6, interfaceC0893c, Map.class);
            if (dVarK != null && (boolB = dVarK.b(InterfaceC3687k.a.d)) != null) {
                zBooleanValue = boolB.booleanValue();
            }
            z7 = zBooleanValue;
            b7.i.F(this, C1148t.class, "withResolved");
            c1148t = new C1148t(this, interfaceC0893c, nVarR, nVar, set, set2);
            if (z7 != c1148t.f10485q) {
                c1148t = new C1148t(c1148t, this.f10481m, z7);
            }
            if (jVarA != null && (objM = abstractC0891aD.m(jVarA)) != null && c1148t.f10481m != objM) {
                b7.i.F(c1148t, C1148t.class, "withFilterId");
                c1148t = new C1148t(c1148t, objM, c1148t.f10485q);
            }
            bVarB = interfaceC0893c == null ? interfaceC0893c.b(a10, Map.class) : a10.f4795g.b.b(a10.e(Map.class).f4771a);
            if (bVarB != null) {
                return c1148t;
            }
            InterfaceC3694r.a aVar = InterfaceC3694r.a.f30293g;
            InterfaceC3694r.a aVar2 = bVarB.b;
            if (aVar2 == aVar) {
                return c1148t;
            }
            int iOrdinal = aVar2.ordinal();
            if (iOrdinal != 1) {
                InterfaceC3694r.a aVar3 = f10472s;
                if (iOrdinal == 2) {
                    objB = iVar.c() ? aVar3 : null;
                } else if (iOrdinal == 3) {
                    zD = true;
                    objB = aVar3;
                } else if (iOrdinal == 4) {
                    objB = C1360f.b(iVar);
                    if (objB != null && objB.getClass().isArray()) {
                        objB = C1358d.a(objB);
                    }
                } else if (iOrdinal != 5) {
                    objB = null;
                    zD = false;
                } else {
                    objB = c6.C(bVarB.d);
                    if (objB != null) {
                        zD = c6.D(objB);
                    }
                }
                zD = true;
            } else {
                zD = true;
                objB = null;
            }
            return c1148t.t(objB, zD);
        }
        nVarG = null;
        if (nVarG2 == null) {
        }
        nVarJ = Q.j(c6, interfaceC0893c, nVarG2);
        iVar = this.f10474f;
        if (nVarJ == null) {
            nVarJ = c6.p(iVar, interfaceC0893c);
        }
        J6.n<Object> nVar2 = nVarJ;
        if (nVarG == null) {
        }
        J6.n<?> nVarR2 = nVarG != null ? c6.r(this.e, interfaceC0893c) : c6.B(nVarG, interfaceC0893c);
        if (jVarA == null) {
        }
        J6.A a102 = c6.f3931a;
        Set<String> hashSet3 = this.f10479k;
        Set<String> hashSet22 = this.f10480l;
        if (z4) {
        }
        dVarK = Q.k(c6, interfaceC0893c, Map.class);
        if (dVarK != null) {
            zBooleanValue = boolB.booleanValue();
        }
        z7 = zBooleanValue;
        b7.i.F(this, C1148t.class, "withResolved");
        c1148t = new C1148t(this, interfaceC0893c, nVarR2, nVar2, set, set2);
        if (z7 != c1148t.f10485q) {
        }
        if (jVarA != null) {
            b7.i.F(c1148t, C1148t.class, "withFilterId");
            c1148t = new C1148t(c1148t, objM, c1148t.f10485q);
        }
        if (interfaceC0893c == null) {
        }
        if (bVarB != null) {
        }
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        Map map = (Map) obj;
        if (map.isEmpty()) {
            return true;
        }
        boolean z4 = this.f10483o;
        Object obj2 = this.f10482n;
        if (obj2 != null || z4) {
            boolean z7 = f10472s == obj2;
            J6.n<Object> nVar = this.f10476h;
            if (nVar != null) {
                for (Object obj3 : map.values()) {
                    if (obj3 == null) {
                        if (z4) {
                        }
                    } else if (z7) {
                        if (!nVar.d(c6, obj3)) {
                        }
                    } else if (obj2 == null || !obj2.equals(map)) {
                    }
                }
                return true;
            }
            for (Object obj4 : map.values()) {
                if (obj4 != null) {
                    try {
                        J6.n<Object> nVarP = p(c6, obj4);
                        if (z7) {
                            if (!nVarP.d(c6, obj4)) {
                            }
                        } else if (obj2 == null || !obj2.equals(map)) {
                        }
                    } catch (J6.e unused) {
                    }
                } else if (z4) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Map<?, ?> map = (Map) obj;
        abstractC3745f.M(map);
        s(map, abstractC3745f, c6);
        abstractC3745f.q();
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        Map<?, ?> map = (Map) obj;
        abstractC3745f.j(map);
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(map, EnumC3751l.START_OBJECT));
        s(map, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }

    @Override // X6.h
    public final X6.h o(U6.h hVar) {
        if (this.f10477i == hVar) {
            return this;
        }
        b7.i.F(this, C1148t.class, "_withValueTypeSerializer");
        return new C1148t(this, hVar, this.f10482n, this.f10483o);
    }

    public final J6.n<Object> p(J6.C c6, Object obj) throws J6.k {
        Class<?> cls = obj.getClass();
        J6.n<Object> nVarC = this.f10478j.c(cls);
        if (nVarC != null) {
            return nVarC;
        }
        J6.i iVar = this.f10474f;
        boolean zS = iVar.s();
        InterfaceC0893c interfaceC0893c = this.f10473c;
        if (zS) {
            Y6.l lVar = this.f10478j;
            l.d dVarA = lVar.a(c6.n(iVar, cls), c6, interfaceC0893c);
            Y6.l lVar2 = dVarA.b;
            if (lVar != lVar2) {
                this.f10478j = lVar2;
            }
            return dVarA.f10278a;
        }
        Y6.l lVar3 = this.f10478j;
        lVar3.getClass();
        J6.n<Object> nVarQ = c6.q(cls, interfaceC0893c);
        Y6.l lVarB = lVar3.b(cls, nVarQ);
        if (lVar3 != lVarB) {
            this.f10478j = lVarB;
        }
        return nVarQ;
    }

    public final void r(Map<?, ?> map, AbstractC3745f abstractC3745f, J6.C c6, Object obj) throws IOException {
        J6.n nVar;
        J6.n<Object> nVarP;
        boolean z4 = f10472s == obj;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            Object key = entry.getKey();
            if (key == null) {
                nVar = c6.f3934g;
            } else {
                n.a aVar = this.f10484p;
                if (aVar == null || !aVar.a(key)) {
                    nVar = this.f10475g;
                }
            }
            Object value = entry.getValue();
            if (value != null) {
                nVarP = this.f10476h;
                if (nVarP == null) {
                    nVarP = p(c6, value);
                }
                if (z4) {
                    if (nVarP.d(c6, value)) {
                        continue;
                    } else {
                        nVar.f(key, abstractC3745f, c6);
                        nVarP.g(value, abstractC3745f, c6, this.f10477i);
                    }
                } else if (obj == null || !obj.equals(value)) {
                    nVar.f(key, abstractC3745f, c6);
                    nVarP.g(value, abstractC3745f, c6, this.f10477i);
                }
            } else if (this.f10483o) {
                continue;
            } else {
                nVarP = c6.f3933f;
                nVar.f(key, abstractC3745f, c6);
                try {
                    nVarP.g(value, abstractC3745f, c6, this.f10477i);
                } catch (Exception e) {
                    Q.n(c6, e, map, String.valueOf(key));
                    throw null;
                }
            }
        }
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:187:0x0092 */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:147:0x019e A[EXC_TOP_SPLITTER, PHI: r15
      0x019e: PHI (r15v1 J6.n<java.lang.Object>) = 
      (r15v0 J6.n<java.lang.Object>)
      (r15v3 J6.n<java.lang.Object>)
      (r15v3 J6.n<java.lang.Object>)
      (r15v3 J6.n<java.lang.Object>)
     binds: [B:119:0x0181, B:125:0x0192, B:127:0x0195, B:129:0x019b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /* JADX WARN: Type inference failed for: r17v0, types: [Z6.Q, Z6.t] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object, java.util.Map] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.TreeMap] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void s(Map<?, ?> map, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        ?? treeMap;
        ?? r12;
        J6.n<Object> nVar;
        J6.n<Object> nVarP;
        Object key;
        Map<?, ?> map2 = map;
        if (map.isEmpty()) {
            return;
        }
        J6.n<Object> nVar2 = this.f10476h;
        boolean z4 = this.f10485q;
        Object obj = this.f10482n;
        InterfaceC3694r.a aVar = f10472s;
        boolean z7 = this.f10483o;
        if (!z4) {
            r12 = map2;
            if (c6.f3931a.r(J6.B.ORDER_MAP_ENTRIES_BY_KEYS)) {
                if (map2 instanceof SortedMap) {
                    treeMap = map2;
                } else if ((map2 instanceof HashMap) && map2.containsKey(null)) {
                    treeMap = new TreeMap();
                    for (Map.Entry<?, ?> entry : map.entrySet()) {
                        Object key2 = entry.getKey();
                        if (key2 == null) {
                            Object value = entry.getValue();
                            Y6.c cVar = c6.f3934g;
                            if (value == null) {
                                if (z7) {
                                }
                                try {
                                    cVar.f(null, abstractC3745f, c6);
                                    throw null;
                                } catch (Exception e) {
                                    Q.n(c6, e, value, "");
                                    throw null;
                                }
                            }
                            J6.n<Object> nVarP2 = nVar2 == null ? p(c6, value) : nVar2;
                            if (obj == aVar) {
                                if (nVarP2.d(c6, value)) {
                                }
                                cVar.f(null, abstractC3745f, c6);
                                throw null;
                            }
                            if (obj != null && obj.equals(value)) {
                            }
                            cVar.f(null, abstractC3745f, c6);
                            throw null;
                        }
                        treeMap.put(key2, entry.getValue());
                    }
                } else {
                    treeMap = new TreeMap(map2);
                }
                r12 = treeMap;
            }
        }
        Object obj2 = this.f10481m;
        if (obj2 != null) {
            l(c6, obj2);
            throw null;
        }
        J6.n<Object> nVar3 = this.f10475g;
        n.a aVar2 = this.f10484p;
        U6.h hVar = this.f10477i;
        if (obj != null || z7) {
            if (hVar != null) {
                r(r12, abstractC3745f, c6, obj);
                return;
            }
            boolean z10 = aVar == obj;
            for (Map.Entry entry2 : r12.entrySet()) {
                Object key3 = entry2.getKey();
                if (key3 == null) {
                    nVar = c6.f3934g;
                } else if (aVar2 == null || !aVar2.a(key3)) {
                    nVar = nVar3;
                }
                Object value2 = entry2.getValue();
                if (value2 != null) {
                    nVarP = nVar2 == null ? p(c6, value2) : nVar2;
                    if (z10) {
                        if (nVarP.d(c6, value2)) {
                            continue;
                        } else {
                            nVar.f(key3, abstractC3745f, c6);
                            nVarP.f(value2, abstractC3745f, c6);
                        }
                    } else if (obj == null || !obj.equals(value2)) {
                    }
                } else if (z7) {
                    continue;
                } else {
                    nVarP = c6.f3933f;
                    try {
                        nVar.f(key3, abstractC3745f, c6);
                        nVarP.f(value2, abstractC3745f, c6);
                    } catch (Exception e2) {
                        Q.n(c6, e2, r12, String.valueOf(key3));
                        throw null;
                    }
                }
            }
            return;
        }
        if (nVar2 != null) {
            for (Map.Entry entry3 : r12.entrySet()) {
                Object key4 = entry3.getKey();
                if (aVar2 == null || !aVar2.a(key4)) {
                    if (key4 == null) {
                        c6.f3934g.f(null, abstractC3745f, c6);
                        throw null;
                    }
                    nVar3.f(key4, abstractC3745f, c6);
                    Object value3 = entry3.getValue();
                    if (value3 == null) {
                        c6.o(abstractC3745f);
                    } else if (hVar == null) {
                        try {
                            nVar2.f(value3, abstractC3745f, c6);
                        } catch (Exception e4) {
                            Q.n(c6, e4, r12, String.valueOf(key4));
                            throw null;
                        }
                    } else {
                        nVar2.g(value3, abstractC3745f, c6, hVar);
                    }
                }
            }
            return;
        }
        if (hVar != null) {
            r(r12, abstractC3745f, c6, null);
            return;
        }
        try {
            key = null;
            for (Map.Entry entry4 : r12.entrySet()) {
                try {
                    Object value4 = entry4.getValue();
                    key = entry4.getKey();
                    if (key == null) {
                        c6.f3934g.f(null, abstractC3745f, c6);
                        throw null;
                    }
                    if (aVar2 == null || !aVar2.a(key)) {
                        nVar3.f(key, abstractC3745f, c6);
                        if (value4 == null) {
                            c6.o(abstractC3745f);
                        } else {
                            (nVar2 == null ? p(c6, value4) : nVar2).f(value4, abstractC3745f, c6);
                        }
                    }
                } catch (Exception e7) {
                    e = e7;
                    Q.n(c6, e, r12, String.valueOf(key));
                    throw null;
                }
            }
        } catch (Exception e10) {
            e = e10;
            key = null;
        }
    }

    public final C1148t t(Object obj, boolean z4) {
        if (obj == this.f10482n && z4 == this.f10483o) {
            return this;
        }
        b7.i.F(this, C1148t.class, "withContentInclusion");
        return new C1148t(this, this.f10477i, obj, z4);
    }

    public C1148t(C1148t c1148t, U6.h hVar, Object obj, boolean z4) {
        super(Map.class, 0);
        this.f10479k = c1148t.f10479k;
        this.f10480l = c1148t.f10480l;
        this.e = c1148t.e;
        this.f10474f = c1148t.f10474f;
        this.d = c1148t.d;
        this.f10477i = hVar;
        this.f10475g = c1148t.f10475g;
        this.f10476h = c1148t.f10476h;
        this.f10478j = c1148t.f10478j;
        this.f10473c = c1148t.f10473c;
        this.f10481m = c1148t.f10481m;
        this.f10485q = c1148t.f10485q;
        this.f10482n = obj;
        this.f10483o = z4;
        this.f10484p = c1148t.f10484p;
    }

    public C1148t(C1148t c1148t, Object obj, boolean z4) {
        super(Map.class, 0);
        this.f10479k = c1148t.f10479k;
        this.f10480l = c1148t.f10480l;
        this.e = c1148t.e;
        this.f10474f = c1148t.f10474f;
        this.d = c1148t.d;
        this.f10477i = c1148t.f10477i;
        this.f10475g = c1148t.f10475g;
        this.f10476h = c1148t.f10476h;
        this.f10478j = l.b.f10276a;
        this.f10473c = c1148t.f10473c;
        this.f10481m = obj;
        this.f10485q = z4;
        this.f10482n = c1148t.f10482n;
        this.f10483o = c1148t.f10483o;
        this.f10484p = c1148t.f10484p;
    }

    public C1148t(Set<String> set, Set<String> set2, J6.i iVar, J6.i iVar2, boolean z4, U6.h hVar, J6.n<?> nVar, J6.n<?> nVar2) {
        super(Map.class, 0);
        set = (set == null || set.isEmpty()) ? null : set;
        this.f10479k = set;
        this.f10480l = set2;
        this.e = iVar;
        this.f10474f = iVar2;
        this.d = z4;
        this.f10477i = hVar;
        this.f10475g = nVar;
        this.f10476h = nVar2;
        this.f10478j = l.b.f10276a;
        this.f10473c = null;
        this.f10481m = null;
        this.f10485q = false;
        this.f10482n = null;
        this.f10483o = false;
        this.f10484p = b7.n.a(set, set2);
    }
}
