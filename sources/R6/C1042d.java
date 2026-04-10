package R6;

import A.N2;
import J6.AbstractC0891a;
import R6.F;
import R6.i;
import R6.l;
import R6.t;
import b7.InterfaceC1356b;
import b7.i;
import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: R6.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1042d extends AbstractC1040b implements F {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final a f8210o = new a(null, Collections.emptyList(), Collections.emptyList());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.i f8211a;
    public final Class<?> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final a7.n f8212c;
    public final List<J6.i> d;
    public final AbstractC0891a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final a7.o f8213f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final t.a f8214g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Class<?> f8215h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f8216i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final InterfaceC1356b f8217j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public a f8218k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public m f8219l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public List<C1046h> f8220m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public transient Boolean f8221n;

    /* JADX INFO: renamed from: R6.d$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final C1044f f8222a;
        public final List<C1044f> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final List<k> f8223c;

        public a(C1044f c1044f, List<C1044f> list, List<k> list2) {
            this.f8222a = c1044f;
            this.b = list;
            this.f8223c = list2;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C1042d(J6.i iVar, Class<?> cls, List<J6.i> list, Class<?> cls2, InterfaceC1356b interfaceC1356b, a7.n nVar, AbstractC0891a abstractC0891a, t.a aVar, a7.o oVar, boolean z4) {
        this.f8211a = iVar;
        this.b = cls;
        this.d = list;
        this.f8215h = cls2;
        this.f8217j = interfaceC1356b;
        this.f8212c = nVar;
        this.e = abstractC0891a;
        this.f8214g = aVar;
        this.f8213f = oVar;
        this.f8216i = z4;
    }

    @Override // R6.F
    public final J6.i a(Type type) {
        return this.f8213f.c(null, type, this.f8212c);
    }

    @Override // R6.AbstractC1040b
    public final <A extends Annotation> A c(Class<A> cls) {
        return (A) this.f8217j.get(cls);
    }

    @Override // R6.AbstractC1040b
    public final String d() {
        return this.b.getName();
    }

    @Override // R6.AbstractC1040b
    public final Class<?> e() {
        return this.b;
    }

    @Override // R6.AbstractC1040b
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return b7.i.s(C1042d.class, obj) && ((C1042d) obj).b == this.b;
    }

    @Override // R6.AbstractC1040b
    public final J6.i f() {
        return this.f8211a;
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x021e A[PHI: r1 r2 r3 r8
      0x021e: PHI (r1v25 J6.i) = (r1v3 J6.i), (r1v3 J6.i), (r1v11 J6.i) binds: [B:125:0x021c, B:131:0x0233, B:251:0x021e] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r2v15 int) = (r2v2 int), (r2v2 int), (r2v8 int) binds: [B:125:0x021c, B:131:0x0233, B:251:0x021e] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r3v27 java.util.ArrayList) = (r3v2 java.util.ArrayList), (r3v2 java.util.ArrayList), (r3v8 java.util.ArrayList) binds: [B:125:0x021c, B:131:0x0233, B:251:0x021e] A[DONT_GENERATE, DONT_INLINE]
      0x021e: PHI (r8v16 java.lang.Class<?>) = (r8v1 java.lang.Class<?>), (r8v1 java.lang.Class<?>), (r8v5 java.lang.Class<?>) binds: [B:125:0x021c, B:131:0x0233, B:251:0x021e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0329  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final a g() {
        i.a aVar;
        ArrayList arrayList;
        int i10;
        List listEmptyList;
        ArrayList arrayList2;
        C1042d c1042d;
        List listEmptyList2;
        J6.i iVar;
        int i11;
        ArrayList arrayList3;
        Class<?> cls;
        a7.n nVar;
        F aVar2;
        Method method;
        TypeVariable<Method> typeVariable;
        i.a aVar3;
        int i12;
        a aVar4 = this.f8218k;
        if (aVar4 == null) {
            J6.i iVar2 = this.f8211a;
            if (iVar2 == null) {
                aVar4 = f8210o;
                c1042d = this;
            } else {
                Class<?> cls2 = this.f8215h;
                C1045g c1045g = new C1045g(this.e, this, (cls2 != null) | this.f8216i);
                boolean z4 = iVar2.z();
                Class<?> cls3 = iVar2.f3983a;
                if (z4) {
                    aVar = null;
                    arrayList = null;
                } else {
                    aVar = null;
                    arrayList = null;
                    for (i.a aVar5 : b7.i.o(cls3)) {
                        if (!aVar5.f11435a.isSynthetic()) {
                            int parameterCount = aVar5.d;
                            if (parameterCount < 0) {
                                parameterCount = aVar5.f11435a.getParameterCount();
                                aVar5.d = parameterCount;
                            }
                            if (parameterCount == 0) {
                                aVar = aVar5;
                            } else {
                                if (arrayList == null) {
                                    arrayList = new ArrayList();
                                }
                                arrayList.add(aVar5);
                            }
                        }
                    }
                }
                C1042d c1042d2 = c1045g.d;
                if (arrayList == null) {
                    listEmptyList = Collections.emptyList();
                    if (aVar != null) {
                        i10 = 0;
                    }
                    arrayList2 = null;
                    for (Method method2 : b7.i.n(cls3)) {
                        if (Modifier.isStatic(method2.getModifiers()) && !method2.isSynthetic()) {
                            if (arrayList2 == null) {
                                arrayList2 = new ArrayList();
                            }
                            arrayList2.add(method2);
                        }
                    }
                    if (arrayList2 != null) {
                        listEmptyList2 = Collections.emptyList();
                        c1042d = this;
                    } else {
                        int size = arrayList2.size();
                        ArrayList arrayList4 = new ArrayList(size);
                        for (int i13 = 0; i13 < size; i13++) {
                            arrayList4.add(null);
                        }
                        if (cls2 != null) {
                            y[] yVarArr = null;
                            for (Method method3 : cls2.getDeclaredMethods()) {
                                if (Modifier.isStatic(method3.getModifiers()) && !method3.isSynthetic()) {
                                    if (yVarArr == null) {
                                        yVarArr = new y[size];
                                        for (int i14 = 0; i14 < size; i14++) {
                                            yVarArr[i14] = new y((Method) arrayList2.get(i14));
                                        }
                                    }
                                    y yVar = new y(method3);
                                    int i15 = 0;
                                    while (true) {
                                        if (i15 >= size) {
                                            break;
                                        }
                                        if (yVar.equals(yVarArr[i15])) {
                                            arrayList4.set(i15, c1045g.g((Method) arrayList2.get(i15), c1042d2, method3));
                                            break;
                                        }
                                        i15++;
                                    }
                                }
                            }
                        }
                        int i16 = 0;
                        while (i16 < size) {
                            if (((k) arrayList4.get(i16)) == null) {
                                Method method4 = (Method) arrayList2.get(i16);
                                TypeVariable<Method>[] typeParameters = method4.getTypeParameters();
                                if (typeParameters.length == 0 || iVar2.j().f()) {
                                    iVar = iVar2;
                                    i11 = size;
                                    arrayList3 = arrayList2;
                                } else {
                                    Type genericReturnType = method4.getGenericReturnType();
                                    if (genericReturnType instanceof ParameterizedType) {
                                        ParameterizedType parameterizedType = (ParameterizedType) genericReturnType;
                                        if (cls3.equals(parameterizedType.getRawType())) {
                                            Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                                            ArrayList arrayList5 = new ArrayList(typeParameters.length);
                                            ArrayList arrayList6 = new ArrayList(typeParameters.length);
                                            int i17 = 0;
                                            while (true) {
                                                if (i17 < actualTypeArguments.length) {
                                                    TypeVariable<?> typeVariableB = z.b(actualTypeArguments[i17]);
                                                    if (typeVariableB != null) {
                                                        String name = typeVariableB.getName();
                                                        if (name == null) {
                                                            break;
                                                        }
                                                        i11 = size;
                                                        J6.i iVarD = iVar2.j().d(i17);
                                                        if (iVarD == null) {
                                                            iVar = iVar2;
                                                            break;
                                                        }
                                                        iVar = iVar2;
                                                        int length = typeParameters.length;
                                                        arrayList3 = arrayList2;
                                                        int i18 = 0;
                                                        while (true) {
                                                            if (i18 >= length) {
                                                                typeVariable = null;
                                                                break;
                                                            }
                                                            typeVariable = typeParameters[i18];
                                                            int i19 = length;
                                                            if (name.equals(typeVariable.getName())) {
                                                                break;
                                                            }
                                                            i18++;
                                                            length = i19;
                                                        }
                                                        if (typeVariable == null) {
                                                            break;
                                                        }
                                                        Type[] bounds = typeVariable.getBounds();
                                                        int length2 = bounds.length;
                                                        cls = cls3;
                                                        int i20 = 0;
                                                        while (true) {
                                                            if (i20 >= length2) {
                                                                int iIndexOf = arrayList5.indexOf(name);
                                                                if (iIndexOf != -1) {
                                                                    J6.i iVar3 = (J6.i) arrayList6.get(iIndexOf);
                                                                    if (!iVarD.equals(iVar3)) {
                                                                        boolean zC = iVar3.C(iVarD.f3983a);
                                                                        boolean zC2 = iVarD.C(iVar3.f3983a);
                                                                        if (!zC && !zC2) {
                                                                            break;
                                                                        }
                                                                        if ((zC ^ zC2) && zC2) {
                                                                            arrayList6.set(iIndexOf, iVarD);
                                                                        }
                                                                    } else {
                                                                        continue;
                                                                    }
                                                                } else {
                                                                    arrayList5.add(name);
                                                                    arrayList6.add(iVarD);
                                                                }
                                                            } else {
                                                                int i21 = length2;
                                                                if (!z.c(c1042d2, iVarD, bounds[i20])) {
                                                                    break;
                                                                }
                                                                i20++;
                                                                length2 = i21;
                                                            }
                                                        }
                                                    } else {
                                                        iVar = iVar2;
                                                        i11 = size;
                                                        arrayList3 = arrayList2;
                                                        cls = cls3;
                                                    }
                                                    i17++;
                                                    size = i11;
                                                    iVar2 = iVar;
                                                    arrayList2 = arrayList3;
                                                    cls3 = cls;
                                                } else {
                                                    iVar = iVar2;
                                                    i11 = size;
                                                    arrayList3 = arrayList2;
                                                    cls = cls3;
                                                    if (arrayList5.isEmpty()) {
                                                        break;
                                                    }
                                                    nVar = (arrayList5.isEmpty() || arrayList6.isEmpty()) ? a7.n.f10740g : new a7.n((String[]) arrayList5.toArray(a7.n.e), (J6.i[]) arrayList6.toArray(a7.n.f10739f), null);
                                                }
                                            }
                                            nVar = null;
                                            if (nVar != null) {
                                                method = null;
                                                aVar2 = c1042d2;
                                            } else {
                                                aVar2 = new F.a(this.f8213f, nVar);
                                                method = null;
                                            }
                                            arrayList4.set(i16, c1045g.g(method4, aVar2, method));
                                        }
                                    } else {
                                        iVar = iVar2;
                                        i11 = size;
                                        arrayList3 = arrayList2;
                                    }
                                }
                                cls = cls3;
                                nVar = null;
                                if (nVar != null) {
                                }
                                arrayList4.set(i16, c1045g.g(method4, aVar2, method));
                            } else {
                                iVar = iVar2;
                                i11 = size;
                                arrayList3 = arrayList2;
                                cls = cls3;
                            }
                            i16++;
                            size = i11;
                            iVar2 = iVar;
                            arrayList2 = arrayList3;
                            cls3 = cls;
                        }
                        c1042d = this;
                        listEmptyList2 = arrayList4;
                    }
                    if (c1045g.e) {
                        C1044f c1044f = c1045g.f8227f;
                        AbstractC0891a abstractC0891a = c1045g.f8253a;
                        if (c1044f != null && abstractC0891a.l0(c1044f)) {
                            c1045g.f8227f = null;
                        }
                        int size2 = listEmptyList.size();
                        while (true) {
                            size2--;
                            if (size2 < 0) {
                                break;
                            }
                            if (abstractC0891a.l0((j) listEmptyList.get(size2))) {
                                listEmptyList.remove(size2);
                            }
                        }
                        int size3 = listEmptyList2.size();
                        while (true) {
                            size3--;
                            if (size3 < 0) {
                                break;
                            }
                            if (abstractC0891a.l0((j) listEmptyList2.get(size3))) {
                                listEmptyList2.remove(size3);
                            }
                        }
                    }
                    aVar4 = new a(c1045g.f8227f, listEmptyList, listEmptyList2);
                } else {
                    int size4 = arrayList.size();
                    ArrayList arrayList7 = new ArrayList(size4);
                    for (int i22 = 0; i22 < size4; i22++) {
                        arrayList7.add(null);
                    }
                    i10 = size4;
                    listEmptyList = arrayList7;
                }
                G1.l[] lVarArr = u.b;
                if (cls2 != null) {
                    i.a[] aVarArrO = b7.i.o(cls2);
                    int length3 = aVarArrO.length;
                    y[] yVarArr2 = null;
                    int i23 = 0;
                    while (i23 < length3) {
                        i.a aVar6 = aVarArrO[i23];
                        int parameterCount2 = aVar6.d;
                        i.a[] aVarArr = aVarArrO;
                        Constructor<?> constructor = aVar6.f11435a;
                        if (parameterCount2 < 0) {
                            parameterCount2 = constructor.getParameterCount();
                            aVar6.d = parameterCount2;
                        }
                        if (parameterCount2 != 0) {
                            if (arrayList != null) {
                                if (yVarArr2 == null) {
                                    y[] yVarArr3 = new y[i10];
                                    aVar3 = aVar;
                                    int i24 = 0;
                                    while (true) {
                                        i12 = length3;
                                        if (i24 >= i10) {
                                            break;
                                        }
                                        yVarArr3[i24] = new y(((i.a) arrayList.get(i24)).f11435a);
                                        i24++;
                                        length3 = i12;
                                    }
                                    yVarArr2 = yVarArr3;
                                } else {
                                    aVar3 = aVar;
                                    i12 = length3;
                                }
                                y yVar2 = new y(constructor);
                                int i25 = 0;
                                while (true) {
                                    if (i25 >= i10) {
                                        break;
                                    }
                                    if (yVar2.equals(yVarArr2[i25])) {
                                        listEmptyList.set(i25, c1045g.h((i.a) arrayList.get(i25), aVar6));
                                        break;
                                    }
                                    i25++;
                                }
                            }
                            aVar = aVar3;
                            i23++;
                            aVarArrO = aVarArr;
                            length3 = i12;
                        } else if (aVar != null) {
                            c1045g.f8227f = new C1044f(c1042d2, aVar.f11435a, c1045g.e(aVar, aVar6), lVarArr);
                            i12 = length3;
                            aVar = null;
                            i23++;
                            aVarArrO = aVarArr;
                            length3 = i12;
                        }
                        aVar3 = aVar;
                        i12 = length3;
                        aVar = aVar3;
                        i23++;
                        aVarArrO = aVarArr;
                        length3 = i12;
                    }
                }
                if (aVar != null) {
                    c1045g.f8227f = new C1044f(c1042d2, aVar.f11435a, c1045g.e(aVar, null), lVarArr);
                }
                for (int i26 = 0; i26 < i10; i26++) {
                    if (((C1044f) listEmptyList.get(i26)) == null) {
                        listEmptyList.set(i26, c1045g.h((i.a) arrayList.get(i26), null));
                    }
                }
                arrayList2 = null;
                while (i < r2) {
                }
                if (arrayList2 != null) {
                }
                if (c1045g.e) {
                }
                aVar4 = new a(c1045g.f8227f, listEmptyList, listEmptyList2);
            }
            c1042d.f8218k = aVar4;
        }
        return aVar4;
    }

    public final m h() {
        t.a aVar;
        Class<?> clsA;
        m mVar = this.f8219l;
        if (mVar == null) {
            J6.i iVar = this.f8211a;
            if (iVar == null) {
                mVar = new m();
            } else {
                l lVar = new l(this.e, this.f8214g, this.f8216i);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                Class<?> cls = this.f8215h;
                Class<?> cls2 = iVar.f3983a;
                lVar.e(this, cls2, linkedHashMap, cls);
                Iterator<J6.i> it = this.d.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    aVar = lVar.d;
                    Class<?> clsA2 = null;
                    if (!zHasNext) {
                        break;
                    }
                    J6.i next = it.next();
                    if (aVar != null) {
                        clsA2 = aVar.a(next.f3983a);
                    }
                    lVar.e(new F.a(this.f8213f, next.j()), next.f3983a, linkedHashMap, clsA2);
                }
                if (aVar != null && (clsA = aVar.a(Object.class)) != null) {
                    lVar.f(this, cls2, linkedHashMap, clsA);
                    if (lVar.f8253a != null && !linkedHashMap.isEmpty()) {
                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                            y yVar = (y) entry.getKey();
                            if ("hashCode".equals(yVar.f8261a) && yVar.b.length == 0) {
                                try {
                                    Method declaredMethod = Object.class.getDeclaredMethod(yVar.f8261a, null);
                                    if (declaredMethod != null) {
                                        l.a aVar2 = (l.a) entry.getValue();
                                        aVar2.f8234c = lVar.c(aVar2.f8234c, declaredMethod.getDeclaredAnnotations());
                                        aVar2.b = declaredMethod;
                                    }
                                } catch (Exception unused) {
                                }
                            }
                        }
                    }
                }
                if (linkedHashMap.isEmpty()) {
                    mVar = new m();
                } else {
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(linkedHashMap.size());
                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                        l.a aVar3 = (l.a) entry2.getValue();
                        Method method = aVar3.b;
                        k kVar = method == null ? null : new k(aVar3.f8233a, method, aVar3.f8234c.b(), null);
                        if (kVar != null) {
                            linkedHashMap2.put(entry2.getKey(), kVar);
                        }
                    }
                    m mVar2 = new m();
                    mVar2.f8235a = linkedHashMap2;
                    mVar = mVar2;
                }
            }
            this.f8219l = mVar;
        }
        return mVar;
    }

    @Override // R6.AbstractC1040b
    public final int hashCode() {
        return this.b.getName().hashCode();
    }

    public final List i() {
        Map mapE;
        List<C1046h> listEmptyList = this.f8220m;
        if (listEmptyList == null) {
            J6.i iVar = this.f8211a;
            if (iVar == null || (mapE = new i(this.e, this.f8213f, this.f8214g, this.f8216i).e(this, iVar)) == null) {
                listEmptyList = Collections.emptyList();
            } else {
                ArrayList arrayList = new ArrayList(mapE.size());
                for (i.a aVar : mapE.values()) {
                    arrayList.add(new C1046h(aVar.f8230a, aVar.b, aVar.f8231c.b()));
                }
                listEmptyList = arrayList;
            }
            this.f8220m = listEmptyList;
        }
        return listEmptyList;
    }

    @Override // R6.AbstractC1040b
    public final String toString() {
        return N2.f(this.b, new StringBuilder("[AnnotedClass "), "]");
    }

    public C1042d(Class<?> cls) {
        this.f8211a = null;
        this.b = cls;
        this.d = Collections.emptyList();
        this.f8215h = null;
        this.f8217j = p.f8238a;
        this.f8212c = a7.n.f10740g;
        this.e = null;
        this.f8214g = null;
        this.f8213f = null;
        this.f8216i = false;
    }
}
