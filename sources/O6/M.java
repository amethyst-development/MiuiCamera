package O6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class M extends B<Object> implements M6.s, M6.i {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object[] f6062k = new Object[0];
    public J6.j<Object> d;
    public J6.j<Object> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public J6.j<Object> f6063f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J6.j<Object> f6064g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.i f6065h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final J6.i f6066i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f6067j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public M(J6.i iVar, J6.i iVar2) {
        super((Class<?>) Object.class);
        this.f6065h = iVar;
        this.f6066i = iVar2;
        this.f6067j = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001f  */
    @Override // M6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        boolean z4;
        if (interfaceC0893c == null) {
            Boolean bool = Boolean.FALSE;
            HashMap map = gVar.f3950c.f4795g.f4772a;
            if (map != null) {
            }
            z4 = bool.equals(null);
        }
        return (this.f6063f == null && this.f6064g == null && this.d == null && this.e == null) ? z4 ? new N(true) : N.f6068f : z4 != this.f6067j ? new M(this, z4) : this;
    }

    @Override // M6.s
    public final void c(J6.g gVar) throws J6.k {
        J6.i iVarK = gVar.k(Object.class);
        J6.i iVarK2 = gVar.k(String.class);
        a7.o oVarE = gVar.e();
        J6.i iVar = this.f6065h;
        if (iVar == null) {
            J6.j<Object> jVarR = gVar.r(oVarE.g(iVarK, List.class));
            if (b7.i.v(jVarR)) {
                jVarR = null;
            }
            this.e = jVarR;
        } else {
            this.e = gVar.r(iVar);
        }
        J6.i iVar2 = this.f6066i;
        if (iVar2 == null) {
            J6.j<Object> jVarR2 = gVar.r(oVarE.i(Map.class, iVarK2, iVarK));
            if (b7.i.v(jVarR2)) {
                jVarR2 = null;
            }
            this.d = jVarR2;
        } else {
            this.d = gVar.r(iVar2);
        }
        J6.j<Object> jVarR3 = gVar.r(iVarK2);
        if (b7.i.v(jVarR3)) {
            jVarR3 = null;
        }
        this.f6063f = jVarR3;
        J6.j<Object> jVarR4 = gVar.r(oVarE.k(Number.class));
        if (b7.i.v(jVarR4)) {
            jVarR4 = null;
        }
        this.f6064g = jVarR4;
        a7.l lVarO = a7.o.o();
        this.d = gVar.z(this.d, null, lVarO);
        this.e = gVar.z(this.e, null, lVarO);
        this.f6063f = gVar.z(this.f6063f, null, lVarO);
        this.f6064g = gVar.z(this.f6064g, null, lVarO);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        switch (abstractC3748i.f()) {
            case 1:
            case 2:
            case 5:
                J6.j<Object> jVar = this.d;
                return jVar != null ? jVar.e(abstractC3748i, gVar) : o0(abstractC3748i, gVar);
            case 3:
                if (gVar.K(J6.h.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    return n0(abstractC3748i, gVar);
                }
                J6.j<Object> jVar2 = this.e;
                return jVar2 != null ? jVar2.e(abstractC3748i, gVar) : m0(abstractC3748i, gVar);
            case 4:
            default:
                gVar.C(Object.class, abstractC3748i);
                throw null;
            case 6:
                J6.j<Object> jVar3 = this.f6063f;
                return jVar3 != null ? jVar3.e(abstractC3748i, gVar) : abstractC3748i.C();
            case 7:
                J6.j<Object> jVar4 = this.f6064g;
                return jVar4 != null ? jVar4.e(abstractC3748i, gVar) : gVar.H(B.f6033c) ? B.A(abstractC3748i, gVar) : abstractC3748i.w();
            case 8:
                J6.j<Object> jVar5 = this.f6064g;
                return jVar5 != null ? jVar5.e(abstractC3748i, gVar) : gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC3748i.p() : abstractC3748i.w();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return abstractC3748i.r();
        }
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        if (this.f6067j) {
            return e(abstractC3748i, gVar);
        }
        switch (abstractC3748i.f()) {
            case 1:
            case 2:
            case 5:
                J6.j<Object> jVar = this.d;
                if (jVar == null) {
                    if (obj instanceof Map) {
                        Map map = (Map) obj;
                        EnumC3751l enumC3751lE = abstractC3748i.e();
                        if (enumC3751lE == EnumC3751l.START_OBJECT) {
                            enumC3751lE = abstractC3748i.Y();
                        }
                        if (enumC3751lE != EnumC3751l.END_OBJECT) {
                            String strD = abstractC3748i.d();
                            do {
                                abstractC3748i.Y();
                                Object obj2 = map.get(strD);
                                Object objF = obj2 != null ? f(abstractC3748i, gVar, obj2) : e(abstractC3748i, gVar);
                                if (objF != obj2) {
                                    map.put(strD, objF);
                                }
                                strD = abstractC3748i.W();
                            } while (strD != null);
                        }
                    }
                }
                break;
            case 3:
                J6.j<Object> jVar2 = this.e;
                if (jVar2 == null) {
                    if (obj instanceof Collection) {
                        Collection collection = (Collection) obj;
                        while (abstractC3748i.Y() != EnumC3751l.END_ARRAY) {
                            collection.add(e(abstractC3748i, gVar));
                        }
                    } else if (!gVar.K(J6.h.USE_JAVA_ARRAY_FOR_JSON_ARRAY)) {
                    }
                }
                break;
            case 6:
                J6.j<Object> jVar3 = this.f6063f;
                if (jVar3 == null) {
                }
                break;
            case 7:
                J6.j<Object> jVar4 = this.f6064g;
                if (jVar4 == null) {
                    if (!gVar.H(B.f6033c)) {
                    }
                }
                break;
            case 8:
                J6.j<Object> jVar5 = this.f6064g;
                if (jVar5 == null) {
                    if (!gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS)) {
                    }
                }
                break;
        }
        return e(abstractC3748i, gVar);
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF != 1 && iF != 3) {
            switch (iF) {
                case 5:
                    break;
                case 6:
                    J6.j<Object> jVar = this.f6063f;
                    return jVar != null ? jVar.e(abstractC3748i, gVar) : abstractC3748i.C();
                case 7:
                    J6.j<Object> jVar2 = this.f6064g;
                    return jVar2 != null ? jVar2.e(abstractC3748i, gVar) : gVar.H(B.f6033c) ? B.A(abstractC3748i, gVar) : abstractC3748i.w();
                case 8:
                    J6.j<Object> jVar3 = this.f6064g;
                    return jVar3 != null ? jVar3.e(abstractC3748i, gVar) : gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC3748i.p() : abstractC3748i.w();
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                case 12:
                    return abstractC3748i.r();
                default:
                    gVar.C(Object.class, abstractC3748i);
                    throw null;
            }
        }
        return eVar.b(abstractC3748i, gVar);
    }

    public final void l0(AbstractC3748i abstractC3748i, J6.g gVar, LinkedHashMap linkedHashMap, String str, Object obj, Object obj2, String str2) throws IOException {
        boolean zL = gVar.L(EnumC3755p.DUPLICATE_PROPERTIES);
        if (zL) {
            if (obj instanceof List) {
                ((List) obj).add(obj2);
                linkedHashMap.put(str, obj);
            } else {
                ArrayList arrayList = new ArrayList();
                arrayList.add(obj);
                arrayList.add(obj2);
                linkedHashMap.put(str, arrayList);
            }
        }
        while (str2 != null) {
            abstractC3748i.Y();
            Object objE = e(abstractC3748i, gVar);
            Object objPut = linkedHashMap.put(str2, objE);
            if (objPut != null && zL) {
                if (objPut instanceof List) {
                    ((List) objPut).add(objE);
                    linkedHashMap.put(str, objPut);
                } else {
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(objPut);
                    arrayList2.add(objE);
                    linkedHashMap.put(str, arrayList2);
                }
            }
            str2 = abstractC3748i.W();
        }
    }

    @Override // J6.j
    public final boolean m() {
        return true;
    }

    public final ArrayList m0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int i10;
        EnumC3751l enumC3751lY = abstractC3748i.Y();
        EnumC3751l enumC3751l = EnumC3751l.END_ARRAY;
        int i11 = 2;
        if (enumC3751lY == enumC3751l) {
            return new ArrayList(2);
        }
        Object objE = e(abstractC3748i, gVar);
        if (abstractC3748i.Y() == enumC3751l) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(objE);
            return arrayList;
        }
        Object objE2 = e(abstractC3748i, gVar);
        if (abstractC3748i.Y() == enumC3751l) {
            ArrayList arrayList2 = new ArrayList(2);
            arrayList2.add(objE);
            arrayList2.add(objE2);
            return arrayList2;
        }
        b7.w wVarN = gVar.N();
        Object[] objArrE = wVarN.e();
        objArrE[0] = objE;
        objArrE[1] = objE2;
        int i12 = 2;
        while (true) {
            Object objE3 = e(abstractC3748i, gVar);
            i11++;
            if (i12 >= objArrE.length) {
                objArrE = wVarN.c(objArrE);
                i12 = 0;
            }
            i10 = i12 + 1;
            objArrE[i12] = objE3;
            if (abstractC3748i.Y() == EnumC3751l.END_ARRAY) {
                break;
            }
            i12 = i10;
        }
        ArrayList arrayList3 = new ArrayList(i11);
        for (K.a aVar = wVarN.f11451a; aVar != null; aVar = (K.a) aVar.b) {
            for (Object obj : (Object[]) aVar.f4176a) {
                arrayList3.add(obj);
            }
        }
        for (int i13 = 0; i13 < i10; i13++) {
            arrayList3.add(objArrE[i13]);
        }
        wVarN.b();
        gVar.W(wVarN);
        return arrayList3;
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.e;
    }

    public final Object[] n0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (abstractC3748i.Y() == EnumC3751l.END_ARRAY) {
            return f6062k;
        }
        b7.w wVarN = gVar.N();
        Object[] objArrE = wVarN.e();
        int i10 = 0;
        while (true) {
            Object objE = e(abstractC3748i, gVar);
            if (i10 >= objArrE.length) {
                objArrE = wVarN.c(objArrE);
                i10 = 0;
            }
            int i11 = i10 + 1;
            objArrE[i10] = objE;
            if (abstractC3748i.Y() == EnumC3751l.END_ARRAY) {
                int i12 = wVarN.f11452c + i11;
                Object[] objArr = new Object[i12];
                wVarN.a(objArr, objArrE, i12, i11);
                wVarN.b();
                gVar.W(wVarN);
                return objArr;
            }
            i10 = i11;
        }
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final LinkedHashMap o0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        String str;
        String strD;
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.START_OBJECT) {
            strD = abstractC3748i.W();
        } else {
            if (enumC3751lE != EnumC3751l.FIELD_NAME) {
                if (enumC3751lE != EnumC3751l.END_OBJECT) {
                    gVar.C(this.f6034a, abstractC3748i);
                    throw null;
                }
                str = null;
                if (str != null) {
                    return new LinkedHashMap(2);
                }
                abstractC3748i.Y();
                Object objE = e(abstractC3748i, gVar);
                String strW = abstractC3748i.W();
                if (strW == null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(2);
                    linkedHashMap.put(str, objE);
                    return linkedHashMap;
                }
                abstractC3748i.Y();
                Object objE2 = e(abstractC3748i, gVar);
                String strW2 = abstractC3748i.W();
                if (strW2 == null) {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(4);
                    linkedHashMap2.put(str, objE);
                    if (linkedHashMap2.put(strW, objE2) != null) {
                        l0(abstractC3748i, gVar, linkedHashMap2, str, objE, objE2, strW2);
                    }
                    return linkedHashMap2;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put(str, objE);
                if (linkedHashMap3.put(strW, objE2) != null) {
                    l0(abstractC3748i, gVar, linkedHashMap3, str, objE, objE2, strW2);
                    return linkedHashMap3;
                }
                String strW3 = strW2;
                do {
                    abstractC3748i.Y();
                    Object objE3 = e(abstractC3748i, gVar);
                    Object objPut = linkedHashMap3.put(strW3, objE3);
                    if (objPut != null) {
                        l0(abstractC3748i, gVar, linkedHashMap3, strW3, objPut, objE3, abstractC3748i.W());
                        return linkedHashMap3;
                    }
                    strW3 = abstractC3748i.W();
                } while (strW3 != null);
                return linkedHashMap3;
            }
            strD = abstractC3748i.d();
        }
        str = strD;
        if (str != null) {
        }
    }

    public M(M m4, boolean z4) {
        super((Class<?>) Object.class);
        this.d = m4.d;
        this.e = m4.e;
        this.f6063f = m4.f6063f;
        this.f6064g = m4.f6064g;
        this.f6065h = m4.f6065h;
        this.f6066i = m4.f6066i;
        this.f6067j = z4;
    }
}
