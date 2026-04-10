package O6;

import A3.H2;
import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import N6.x;
import N6.z;
import b7.n;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import y6.InterfaceC3692p;
import y6.InterfaceC3695s;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class s extends AbstractC0978i<Map<Object, Object>> implements M6.i, M6.s {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.o f6111h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f6112i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final J6.j<Object> f6113j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final U6.e f6114k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final M6.x f6115l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J6.j<Object> f6116m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public N6.v f6117n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f6118o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public Set<String> f6119p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public Set<String> f6120q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public n.a f6121r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f6122s;

    public static class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final b f6123c;
        public final LinkedHashMap d;
        public final Object e;

        public a(b bVar, M6.v vVar, Class<?> cls, Object obj) {
            super(vVar, cls);
            this.d = new LinkedHashMap();
            this.f6123c = bVar;
            this.e = obj;
        }

        @Override // N6.z.a
        public final void a(Object obj, Object obj2) throws IOException {
            b bVar = this.f6123c;
            Iterator it = bVar.f6125c.iterator();
            Map<Object, Object> map = bVar.b;
            while (it.hasNext()) {
                a aVar = (a) it.next();
                boolean zEquals = obj.equals(aVar.f5685a.e.b.f30257c);
                LinkedHashMap linkedHashMap = aVar.d;
                if (zEquals) {
                    it.remove();
                    map.put(aVar.e, obj2);
                    map.putAll(linkedHashMap);
                    return;
                }
                map = linkedHashMap;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f6124a;
        public final Map<Object, Object> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final ArrayList f6125c = new ArrayList();

        public b(Class<?> cls, Map<Object, Object> map) {
            this.f6124a = cls;
            this.b = map;
        }

        public final void a(Object obj, Object obj2) {
            ArrayList arrayList = this.f6125c;
            if (arrayList.isEmpty()) {
                this.b.put(obj, obj2);
            } else {
                ((a) H2.f(1, arrayList)).d.put(obj, obj2);
            }
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(a7.h hVar, M6.x xVar, J6.o oVar, J6.j jVar, U6.e eVar) {
        super(hVar, (M6.r) null, (Boolean) null);
        this.f6111h = oVar;
        this.f6113j = jVar;
        this.f6114k = eVar;
        this.f6115l = xVar;
        this.f6118o = xVar.j();
        this.f6116m = null;
        this.f6117n = null;
        this.f6112i = n0(hVar, oVar);
        this.f6121r = null;
        this.f6122s = hVar.f10728k.u(Object.class);
    }

    public static boolean n0(J6.i iVar, J6.o oVar) {
        J6.i iVarO;
        if (oVar == null || (iVarO = iVar.o()) == null) {
            return true;
        }
        Class<?> cls = iVarO.f3983a;
        return (cls == String.class || cls == Object.class) && b7.i.v(oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c6 A[PHI: r3
      0x00c6: PHI (r3v3 java.util.Set<java.lang.String>) = 
      (r3v2 java.util.Set<java.lang.String>)
      (r3v2 java.util.Set<java.lang.String>)
      (r3v2 java.util.Set<java.lang.String>)
      (r3v5 java.util.Set<java.lang.String>)
      (r3v5 java.util.Set<java.lang.String>)
     binds: [B:24:0x004d, B:25:0x004f, B:27:0x0055, B:44:0x0096, B:46:0x009a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [J6.o] */
    /* JADX WARN: Type inference failed for: r5v2 */
    @Override // M6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        ?? r52;
        J6.o oVarA;
        Set<String> hashSet;
        Set<String> set;
        AbstractC0891a abstractC0891aD;
        Set<String> set2;
        Set set3;
        R6.j jVarA;
        Set<String> set4;
        J6.i iVar = this.d;
        Object obj = this.f6111h;
        if (obj == null) {
            oVarA = gVar.q(iVar.o(), interfaceC0893c);
        } else {
            if (!(obj instanceof M6.j)) {
                r52 = obj;
                J6.j<?> jVar = this.f6113j;
                J6.j<?> jVarD0 = interfaceC0893c == null ? B.d0(gVar, interfaceC0893c, jVar) : jVar;
                J6.i iVarK = iVar.k();
                J6.j<?> jVarO = jVarD0 != null ? gVar.o(iVarK, interfaceC0893c) : gVar.z(jVarD0, interfaceC0893c, iVarK);
                U6.e eVar = this.f6114k;
                U6.e eVarF = eVar == null ? eVar.f(interfaceC0893c) : eVar;
                hashSet = this.f6119p;
                set = this.f6120q;
                abstractC0891aD = gVar.f3950c.d();
                if (abstractC0891aD != null || interfaceC0893c == null || (jVarA = interfaceC0893c.a()) == null) {
                    set2 = hashSet;
                    set3 = set;
                } else {
                    J6.f fVar = gVar.f3950c;
                    InterfaceC3692p.a aVarH = abstractC0891aD.H(fVar, jVarA);
                    if (aVarH != null) {
                        Set<String> setEmptySet = aVarH.d ? Collections.emptySet() : aVarH.f30288a;
                        if (!setEmptySet.isEmpty()) {
                            hashSet = hashSet == null ? new HashSet<>() : new HashSet(hashSet);
                            Iterator<String> it = setEmptySet.iterator();
                            while (it.hasNext()) {
                                hashSet.add(it.next());
                            }
                        }
                    }
                    InterfaceC3695s.a aVarK = abstractC0891aD.K(fVar, jVarA);
                    if (aVarK != null && (set4 = aVarK.f30297a) != null) {
                        HashSet hashSet2 = new HashSet();
                        if (set == null) {
                            hashSet2 = new HashSet(set4);
                        } else {
                            for (String str : set4) {
                                if (set.contains(str)) {
                                    hashSet2.add(str);
                                }
                            }
                        }
                        set3 = hashSet2;
                        set2 = hashSet;
                    }
                }
                M6.r rVarC0 = B.c0(gVar, interfaceC0893c, jVarO);
                return (obj != r52 && jVar == jVarO && eVar == eVarF && this.e == rVarC0 && this.f6119p == set2 && this.f6120q == set3) ? this : new s(this, r52, jVarO, eVarF, rVarC0, set2, set3);
            }
            oVarA = ((M6.j) obj).a();
        }
        r52 = oVarA;
        J6.j<?> jVar2 = this.f6113j;
        if (interfaceC0893c == null) {
        }
        J6.i iVarK2 = iVar.k();
        J6.j<?> jVarO2 = jVarD0 != null ? gVar.o(iVarK2, interfaceC0893c) : gVar.z(jVarD0, interfaceC0893c, iVarK2);
        U6.e eVar2 = this.f6114k;
        if (eVar2 == null) {
        }
        hashSet = this.f6119p;
        set = this.f6120q;
        abstractC0891aD = gVar.f3950c.d();
        if (abstractC0891aD != null) {
            set2 = hashSet;
            set3 = set;
        }
        M6.r rVarC02 = B.c0(gVar, interfaceC0893c, jVarO2);
        if (obj != r52) {
        }
    }

    @Override // M6.s
    public final void c(J6.g gVar) throws J6.k {
        M6.x xVar = this.f6115l;
        boolean zK = xVar.k();
        J6.i iVar = this.d;
        if (zK) {
            J6.f fVar = gVar.f3950c;
            J6.i iVarB = xVar.B();
            if (iVarB == null) {
                gVar.i(String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingDelegate()', but null for 'getDelegateType()'", iVar, xVar.getClass().getName()));
                throw null;
            }
            this.f6116m = gVar.o(iVarB, null);
        } else if (xVar.i()) {
            J6.f fVar2 = gVar.f3950c;
            J6.i iVarY = xVar.y();
            if (iVarY == null) {
                gVar.i(String.format("Invalid delegate-creator definition for %s: value instantiator (%s) returned true for 'canCreateUsingArrayDelegate()', but null for 'getArrayDelegateType()'", iVar, xVar.getClass().getName()));
                throw null;
            }
            this.f6116m = gVar.o(iVarY, null);
        }
        if (xVar.g()) {
            this.f6117n = N6.v.b(gVar, xVar, xVar.C(gVar.f3950c), gVar.f3950c.k(J6.p.ACCEPT_CASE_INSENSITIVE_PROPERTIES));
        }
        this.f6112i = n0(iVar, this.f6111h);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String strD;
        Object obj;
        U6.e eVar;
        String str;
        b bVar;
        Object objE;
        Object objE2;
        N6.v vVar = this.f6117n;
        Object obj2 = null;
        U6.e eVar2 = this.f6114k;
        J6.j<Object> jVar = this.f6113j;
        M6.r rVar = this.e;
        boolean z4 = this.f6082f;
        J6.i iVar = this.d;
        if (vVar != null) {
            N6.y yVarD = vVar.d(abstractC3748i, gVar, null);
            String strW = abstractC3748i.U() ? abstractC3748i.W() : abstractC3748i.P(EnumC3751l.FIELD_NAME) ? abstractC3748i.d() : null;
            while (strW != null) {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                n.a aVar = this.f6121r;
                if (aVar == null || !aVar.a(strW)) {
                    M6.u uVarC = vVar.c(strW);
                    if (uVarC == null) {
                        Object objA = this.f6111h.a(gVar, strW);
                        try {
                            if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                                objE2 = eVar2 == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar2);
                            } else if (!z4) {
                                objE2 = rVar.d(gVar);
                            }
                            yVarD.f5681h = new x.b(yVarD.f5681h, objE2, objA);
                        } catch (Exception e) {
                            AbstractC0978i.m0(gVar, e, iVar.f3983a, strW);
                            throw null;
                        }
                    } else if (yVarD.b(uVarC, uVarC.f(abstractC3748i, gVar))) {
                        abstractC3748i.Y();
                        try {
                            Map map = (Map) vVar.a(gVar, yVarD);
                            o0(abstractC3748i, gVar, map);
                            return map;
                        } catch (Exception e2) {
                            AbstractC0978i.m0(gVar, e2, iVar.f3983a, strW);
                            throw null;
                        }
                    }
                } else {
                    abstractC3748i.c0();
                }
                strW = abstractC3748i.W();
            }
            try {
                return (Map) vVar.a(gVar, yVarD);
            } catch (Exception e4) {
                AbstractC0978i.m0(gVar, e4, iVar.f3983a, strW);
                throw null;
            }
        }
        J6.j<Object> jVar2 = this.f6116m;
        M6.x xVar = this.f6115l;
        if (jVar2 != null) {
            return (Map) xVar.w(gVar, jVar2.e(abstractC3748i, gVar));
        }
        if (!this.f6118o) {
            gVar.x(iVar.f3983a, xVar, "no default constructor found", new Object[0]);
            throw null;
        }
        int iF = abstractC3748i.f();
        if (iF != 1 && iF != 2) {
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF != 5) {
                if (iF == 6) {
                    return E(abstractC3748i, gVar);
                }
                gVar.A(i0(gVar), abstractC3748i);
                throw null;
            }
        }
        Map map2 = (Map) xVar.v(gVar);
        if (this.f6112i) {
            boolean z7 = jVar.k() != null;
            b bVar2 = z7 ? new b(iVar.k().f3983a, map2) : null;
            if (abstractC3748i.U()) {
                strD = abstractC3748i.W();
            } else {
                EnumC3751l enumC3751lE = abstractC3748i.e();
                if (enumC3751lE != EnumC3751l.END_OBJECT) {
                    EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
                    if (enumC3751lE != enumC3751l) {
                        gVar.U(this, enumC3751l, null, new Object[0]);
                        throw null;
                    }
                    strD = abstractC3748i.d();
                }
            }
            String strW2 = strD;
            while (strW2 != null) {
                EnumC3751l enumC3751lY2 = abstractC3748i.Y();
                n.a aVar2 = this.f6121r;
                if (aVar2 == null || !aVar2.a(strW2)) {
                    try {
                        try {
                            if (enumC3751lY2 != EnumC3751l.VALUE_NULL) {
                                objE = eVar2 == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar2);
                            } else if (!z4) {
                                objE = rVar.d(gVar);
                            }
                        } catch (Exception e7) {
                            e = e7;
                            str = strW2;
                        }
                    } catch (M6.v e10) {
                        e = e10;
                        obj = obj2;
                        eVar = eVar2;
                        str = strW2;
                        bVar = bVar2;
                    }
                    if (z7) {
                        bVar2.a(strW2, objE);
                    } else {
                        try {
                            Object objPut = map2.put(strW2, objE);
                            if (objPut != null) {
                                str = strW2;
                                eVar = eVar2;
                                bVar = bVar2;
                                try {
                                    p0(gVar, map2, strW2, objPut, objE);
                                } catch (M6.v e11) {
                                    e = e11;
                                    obj = null;
                                    q0(gVar, bVar, str, e);
                                } catch (Exception e12) {
                                    e = e12;
                                    AbstractC0978i.m0(gVar, e, map2, str);
                                    throw null;
                                }
                            }
                            obj = null;
                        } catch (M6.v e13) {
                            e = e13;
                            str = strW2;
                            eVar = eVar2;
                            bVar = bVar2;
                        }
                        strW2 = abstractC3748i.W();
                        obj2 = obj;
                        bVar2 = bVar;
                        eVar2 = eVar;
                    }
                    eVar = eVar2;
                    bVar = bVar2;
                    obj = null;
                    strW2 = abstractC3748i.W();
                    obj2 = obj;
                    bVar2 = bVar;
                    eVar2 = eVar;
                } else {
                    abstractC3748i.c0();
                }
                obj = obj2;
                eVar = eVar2;
                bVar = bVar2;
                strW2 = abstractC3748i.W();
                obj2 = obj;
                bVar2 = bVar;
                eVar2 = eVar;
            }
        } else {
            o0(abstractC3748i, gVar, map2);
        }
        return map2;
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        String strD;
        Object objE;
        String strD2;
        Object objE2;
        Map map = (Map) obj;
        abstractC3748i.b0(map);
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE != EnumC3751l.START_OBJECT && enumC3751lE != EnumC3751l.FIELD_NAME) {
            gVar.C(this.d.f3983a, abstractC3748i);
            throw null;
        }
        boolean z4 = this.f6112i;
        U6.e eVar = this.f6114k;
        J6.j<?> jVar = this.f6113j;
        M6.r rVar = this.e;
        boolean z7 = this.f6082f;
        if (z4) {
            if (abstractC3748i.U()) {
                strD2 = abstractC3748i.W();
            } else {
                EnumC3751l enumC3751lE2 = abstractC3748i.e();
                if (enumC3751lE2 != EnumC3751l.END_OBJECT) {
                    EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
                    if (enumC3751lE2 != enumC3751l) {
                        gVar.U(this, enumC3751l, null, new Object[0]);
                        throw null;
                    }
                    strD2 = abstractC3748i.d();
                }
            }
            while (strD2 != null) {
                EnumC3751l enumC3751lY = abstractC3748i.Y();
                n.a aVar = this.f6121r;
                if (aVar == null || !aVar.a(strD2)) {
                    try {
                        if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                            Object obj2 = map.get(strD2);
                            if (obj2 == null) {
                                objE2 = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                            } else if (eVar == null) {
                                objE2 = jVar.f(abstractC3748i, gVar, obj2);
                            } else {
                                jVar.getClass();
                                gVar.v(jVar);
                                objE2 = jVar.g(abstractC3748i, gVar, eVar);
                            }
                            if (objE2 != obj2) {
                                map.put(strD2, objE2);
                            }
                        } else if (!z7) {
                            map.put(strD2, rVar.d(gVar));
                        }
                    } catch (Exception e) {
                        AbstractC0978i.m0(gVar, e, map, strD2);
                        throw null;
                    }
                } else {
                    abstractC3748i.c0();
                }
                strD2 = abstractC3748i.W();
            }
        } else {
            if (abstractC3748i.U()) {
                strD = abstractC3748i.W();
            } else {
                EnumC3751l enumC3751lE3 = abstractC3748i.e();
                if (enumC3751lE3 != EnumC3751l.END_OBJECT) {
                    EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
                    if (enumC3751lE3 != enumC3751l2) {
                        gVar.U(this, enumC3751l2, null, new Object[0]);
                        throw null;
                    }
                    strD = abstractC3748i.d();
                }
            }
            while (strD != null) {
                Object objA = this.f6111h.a(gVar, strD);
                EnumC3751l enumC3751lY2 = abstractC3748i.Y();
                n.a aVar2 = this.f6121r;
                if (aVar2 == null || !aVar2.a(strD)) {
                    try {
                        if (enumC3751lY2 != EnumC3751l.VALUE_NULL) {
                            Object obj3 = map.get(objA);
                            if (obj3 == null) {
                                objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                            } else if (eVar == null) {
                                objE = jVar.f(abstractC3748i, gVar, obj3);
                            } else {
                                jVar.getClass();
                                gVar.v(jVar);
                                objE = jVar.g(abstractC3748i, gVar, eVar);
                            }
                            if (objE != obj3) {
                                map.put(objA, objE);
                            }
                        } else if (!z7) {
                            map.put(objA, rVar.d(gVar));
                        }
                    } catch (Exception e2) {
                        AbstractC0978i.m0(gVar, e2, map, strD);
                        throw null;
                    }
                } else {
                    abstractC3748i.c0();
                }
                strD = abstractC3748i.W();
            }
        }
        return map;
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.d(abstractC3748i, gVar);
    }

    @Override // O6.B
    public final M6.x g0() {
        return this.f6115l;
    }

    @Override // O6.AbstractC0978i, O6.B
    public final J6.i h0() {
        return this.d;
    }

    @Override // O6.AbstractC0978i
    public final J6.j<Object> l0() {
        return this.f6113j;
    }

    @Override // J6.j
    public final boolean m() {
        return this.f6113j == null && this.f6111h == null && this.f6114k == null && this.f6119p == null && this.f6120q == null;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.f10717c;
    }

    public final void o0(AbstractC3748i abstractC3748i, J6.g gVar, Map map) throws IOException {
        String strD;
        Object objE;
        J6.j<Object> jVar = this.f6113j;
        boolean z4 = jVar.k() != null;
        b bVar = z4 ? new b(this.d.k().f3983a, map) : null;
        if (abstractC3748i.U()) {
            strD = abstractC3748i.W();
        } else {
            EnumC3751l enumC3751lE = abstractC3748i.e();
            EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
            if (enumC3751lE != enumC3751l) {
                if (enumC3751lE == EnumC3751l.END_OBJECT) {
                    return;
                }
                gVar.U(this, enumC3751l, null, new Object[0]);
                throw null;
            }
            strD = abstractC3748i.d();
        }
        while (strD != null) {
            Object objA = this.f6111h.a(gVar, strD);
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            n.a aVar = this.f6121r;
            if (aVar == null || !aVar.a(strD)) {
                try {
                    if (enumC3751lY != EnumC3751l.VALUE_NULL) {
                        U6.e eVar = this.f6114k;
                        objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
                    } else if (!this.f6082f) {
                        objE = this.e.d(gVar);
                    }
                    Object obj = objE;
                    if (z4) {
                        bVar.a(objA, obj);
                    } else {
                        Object objPut = map.put(objA, obj);
                        if (objPut != null) {
                            p0(gVar, map, objA, objPut, obj);
                        }
                    }
                } catch (M6.v e) {
                    q0(gVar, bVar, objA, e);
                } catch (Exception e2) {
                    AbstractC0978i.m0(gVar, e2, map, strD);
                    throw null;
                }
            } else {
                abstractC3748i.c0();
            }
            strD = abstractC3748i.W();
        }
    }

    public final void p0(J6.g gVar, Map<Object, Object> map, Object obj, Object obj2, Object obj3) {
        if (this.f6122s && gVar.L(EnumC3755p.DUPLICATE_PROPERTIES)) {
            if (obj2 instanceof List) {
                ((List) obj2).add(obj3);
                map.put(obj, obj2);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj2);
                arrayList.add(obj3);
                map.put(obj, arrayList);
            }
        }
    }

    public final void q0(J6.g gVar, b bVar, Object obj, M6.v vVar) throws J6.k {
        if (bVar != null) {
            a aVar = new a(bVar, vVar, bVar.f6124a, obj);
            bVar.f6125c.add(aVar);
            vVar.e.a(aVar);
        } else {
            gVar.T(this, "Unresolved forward reference but no identity info: " + vVar, new Object[0]);
            throw null;
        }
    }

    public s(s sVar, J6.o oVar, J6.j<Object> jVar, U6.e eVar, M6.r rVar, Set<String> set, Set<String> set2) {
        super(sVar, rVar, sVar.f6083g);
        this.f6111h = oVar;
        this.f6113j = jVar;
        this.f6114k = eVar;
        this.f6115l = sVar.f6115l;
        this.f6117n = sVar.f6117n;
        this.f6116m = sVar.f6116m;
        this.f6118o = sVar.f6118o;
        this.f6119p = set;
        this.f6120q = set2;
        this.f6121r = b7.n.a(set, set2);
        this.f6112i = n0(this.d, oVar);
        this.f6122s = sVar.f6122s;
    }
}
