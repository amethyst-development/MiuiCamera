package O6;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class N extends B<Object> {
    public static final Object[] e = new Object[0];

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final N f6068f = new N(false);
    public final boolean d;

    public N(boolean z4) {
        super((Class<?>) Object.class);
        this.d = z4;
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objM0;
        switch (abstractC3748i.f()) {
            case 1:
                return m0(abstractC3748i, gVar, new a(null, gVar.L(EnumC3755p.DUPLICATE_PROPERTIES)));
            case 2:
                return new LinkedHashMap(2);
            case 3:
                return m0(abstractC3748i, gVar, new a(null));
            case 4:
            default:
                gVar.A(i0(gVar), abstractC3748i);
                throw null;
            case 5:
                a aVar = new a(null, gVar.L(EnumC3755p.DUPLICATE_PROPERTIES));
                String strD = abstractC3748i.d();
                while (strD != null) {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == null) {
                        enumC3751lY = EnumC3751l.NOT_AVAILABLE;
                    }
                    int i10 = enumC3751lY.d;
                    if (i10 == 1) {
                        objM0 = m0(abstractC3748i, gVar, new a(aVar, aVar.f6070c));
                    } else {
                        if (i10 == 2) {
                            LinkedHashMap linkedHashMap = aVar.e;
                            return linkedHashMap == null ? new LinkedHashMap(2) : linkedHashMap;
                        }
                        objM0 = i10 != 3 ? l0(abstractC3748i, gVar, i10) : m0(abstractC3748i, gVar, new a(aVar));
                    }
                    if (aVar.f6070c) {
                        aVar.a(objM0, strD);
                    } else {
                        if (aVar.e == null) {
                            aVar.e = new LinkedHashMap();
                        }
                        aVar.e.put(strD, objM0);
                    }
                    strD = abstractC3748i.W();
                }
                LinkedHashMap linkedHashMap2 = aVar.e;
                return linkedHashMap2 == null ? new LinkedHashMap(2) : linkedHashMap2;
            case 6:
                return abstractC3748i.C();
            case 7:
                return gVar.H(B.f6033c) ? B.A(abstractC3748i, gVar) : abstractC3748i.w();
            case 8:
                return gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC3748i.p() : abstractC3748i.w();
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
        if (this.d) {
            return e(abstractC3748i, gVar);
        }
        int iF = abstractC3748i.f();
        if (iF != 1) {
            if (iF != 2) {
                if (iF == 3) {
                    if (abstractC3748i.Y() == EnumC3751l.END_ARRAY) {
                        return obj;
                    }
                    if (obj instanceof Collection) {
                        Collection collection = (Collection) obj;
                        do {
                            collection.add(e(abstractC3748i, gVar));
                        } while (abstractC3748i.Y() != EnumC3751l.END_ARRAY);
                    }
                    return e(abstractC3748i, gVar);
                }
                if (iF != 4) {
                    if (iF == 5) {
                    }
                    return e(abstractC3748i, gVar);
                }
            }
            return obj;
        }
        if (abstractC3748i.Y() == EnumC3751l.END_OBJECT) {
            return obj;
        }
        if (obj instanceof Map) {
            Map map = (Map) obj;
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
            return obj;
        }
        return e(abstractC3748i, gVar);
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        int iF = abstractC3748i.f();
        return (iF == 1 || iF == 3 || iF == 5) ? eVar.b(abstractC3748i, gVar) : l0(abstractC3748i, gVar, abstractC3748i.f());
    }

    public final Object l0(AbstractC3748i abstractC3748i, J6.g gVar, int i10) throws IOException {
        switch (i10) {
            case 6:
                return abstractC3748i.C();
            case 7:
                return gVar.K(J6.h.USE_BIG_INTEGER_FOR_INTS) ? abstractC3748i.g() : abstractC3748i.w();
            case 8:
                return gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC3748i.p() : abstractC3748i.w();
            case 9:
                return Boolean.TRUE;
            case 10:
                return Boolean.FALSE;
            case 11:
                return null;
            case 12:
                return abstractC3748i.r();
            default:
                gVar.A(i0(gVar), abstractC3748i);
                throw null;
        }
    }

    public final Object m0(AbstractC3748i abstractC3748i, J6.g gVar, a aVar) throws IOException {
        a aVar2;
        Object objC;
        Object objC2;
        boolean zH = gVar.H(B.f6033c);
        boolean zK = gVar.K(J6.h.USE_JAVA_ARRAY_FOR_JSON_ARRAY);
        a aVar3 = aVar;
        while (true) {
            if (aVar3.b) {
                String strW = abstractC3748i.W();
                while (strW != null) {
                    EnumC3751l enumC3751lY = abstractC3748i.Y();
                    if (enumC3751lY == null) {
                        enumC3751lY = EnumC3751l.NOT_AVAILABLE;
                    }
                    int i10 = enumC3751lY.d;
                    if (i10 == 1) {
                        aVar3.d = strW;
                        aVar3 = new a(aVar3, aVar3.f6070c);
                    } else if (i10 != 3) {
                        switch (i10) {
                            case 6:
                                objC = abstractC3748i.C();
                                break;
                            case 7:
                                objC = !zH ? abstractC3748i.w() : B.A(abstractC3748i, gVar);
                                break;
                            case 8:
                                objC = !gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC3748i.w() : abstractC3748i.p();
                                break;
                            case 9:
                                objC = Boolean.TRUE;
                                break;
                            case 10:
                                objC = Boolean.FALSE;
                                break;
                            case 11:
                                objC = null;
                                break;
                            case 12:
                                objC = abstractC3748i.r();
                                break;
                            default:
                                gVar.A(i0(gVar), abstractC3748i);
                                throw null;
                        }
                        if (aVar3.f6070c) {
                            aVar3.a(objC, strW);
                        } else {
                            if (aVar3.e == null) {
                                aVar3.e = new LinkedHashMap();
                            }
                            aVar3.e.put(strW, objC);
                        }
                    } else {
                        aVar3.d = strW;
                        aVar2 = new a(aVar3);
                        aVar3 = aVar2;
                    }
                    strW = abstractC3748i.W();
                }
                if (aVar3 == aVar) {
                    LinkedHashMap linkedHashMap = aVar3.e;
                    return linkedHashMap == null ? new LinkedHashMap(2) : linkedHashMap;
                }
                LinkedHashMap linkedHashMap2 = aVar3.e;
                if (linkedHashMap2 == null) {
                    linkedHashMap2 = new LinkedHashMap();
                } else {
                    aVar3.e = null;
                }
                aVar3 = aVar3.f6069a;
                if (aVar3.b) {
                    aVar3.c(linkedHashMap2);
                } else {
                    aVar3.b(linkedHashMap2);
                }
            } else {
                while (true) {
                    EnumC3751l enumC3751lY2 = abstractC3748i.Y();
                    if (enumC3751lY2 == null) {
                        enumC3751lY2 = EnumC3751l.NOT_AVAILABLE;
                    }
                    switch (enumC3751lY2.d) {
                        case 1:
                            aVar2 = new a(aVar3, aVar3.f6070c);
                            break;
                        case 2:
                        case 5:
                        default:
                            gVar.A(i0(gVar), abstractC3748i);
                            throw null;
                        case 3:
                            aVar2 = new a(aVar3);
                            break;
                        case 4:
                            Object array = e;
                            if (aVar3 == aVar) {
                                ArrayList arrayList = aVar3.f6071f;
                                return arrayList == null ? zK ? array : new ArrayList(2) : zK ? arrayList.toArray((Object[]) array) : arrayList;
                            }
                            ArrayList arrayList2 = aVar3.f6071f;
                            if (arrayList2 != null) {
                                array = zK ? arrayList2.toArray((Object[]) array) : arrayList2;
                                aVar3.f6071f = null;
                            } else if (!zK) {
                                array = new ArrayList(2);
                            }
                            aVar3 = aVar3.f6069a;
                            if (!aVar3.b) {
                                aVar3.b(array);
                            } else {
                                aVar3.c(array);
                            }
                            break;
                        case 6:
                            objC2 = abstractC3748i.C();
                            aVar3.b(objC2);
                            break;
                        case 7:
                            objC2 = zH ? B.A(abstractC3748i, gVar) : abstractC3748i.w();
                            aVar3.b(objC2);
                            break;
                        case 8:
                            objC2 = gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) ? abstractC3748i.p() : abstractC3748i.w();
                            aVar3.b(objC2);
                            break;
                        case 9:
                            objC2 = Boolean.TRUE;
                            aVar3.b(objC2);
                            break;
                        case 10:
                            objC2 = Boolean.FALSE;
                            aVar3.b(objC2);
                            break;
                        case 11:
                            objC2 = null;
                            aVar3.b(objC2);
                            break;
                        case 12:
                            objC2 = abstractC3748i.r();
                            aVar3.b(objC2);
                            break;
                    }
                }
                aVar3 = aVar2;
            }
        }
    }

    @Override // J6.j
    public final a7.f n() {
        return a7.f.e;
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        if (this.d) {
            return Boolean.FALSE;
        }
        return null;
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f6069a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f6070c;
        public String d;
        public LinkedHashMap e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public ArrayList f6071f;

        /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
        public a(a aVar) {
            this.f6069a = aVar;
            this.b = false;
            this.f6070c = false;
        }

        public final void a(Object obj, String str) {
            LinkedHashMap linkedHashMap = this.e;
            if (linkedHashMap == null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                this.e = linkedHashMap2;
                linkedHashMap2.put(str, obj);
                return;
            }
            Object objPut = linkedHashMap.put(str, obj);
            if (objPut != null) {
                if (objPut instanceof List) {
                    ((List) objPut).add(obj);
                    this.e.put(str, objPut);
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(objPut);
                    arrayList.add(obj);
                    this.e.put(str, arrayList);
                }
            }
        }

        public final void b(Object obj) {
            if (this.f6071f == null) {
                this.f6071f = new ArrayList();
            }
            this.f6071f.add(obj);
        }

        public final void c(Object obj) {
            String str = this.d;
            Objects.requireNonNull(str);
            this.d = null;
            if (this.f6070c) {
                a(obj, str);
                return;
            }
            if (this.e == null) {
                this.e = new LinkedHashMap();
            }
            this.e.put(str, obj);
        }

        public a(a aVar, boolean z4) {
            this.f6069a = aVar;
            this.b = true;
            this.f6070c = z4;
        }
    }
}
