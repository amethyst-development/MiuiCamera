package a7;

import A.N;
import A.N2;
import A.Q;
import a7.n;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.EnumMap;
import java.util.EnumSet;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.xmlbeans.XmlErrorCodes;

/* JADX INFO: loaded from: classes2.dex */
public final class o implements Serializable {
    public static final J6.i[] d = new J6.i[0];
    public static final o e = new o();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final n f10750f = n.f10740g;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Class<?> f10751g = String.class;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Class<?> f10752h = Object.class;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Class<?> f10753i = Comparable.class;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final Class<?> f10754j = Enum.class;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Class<?> f10755k = J6.l.class;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Class<?> f10756l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Class<?> f10757m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final Class<?> f10758n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final l f10759o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final l f10760p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final l f10761q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final l f10762r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final l f10763s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final l f10764t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final l f10765u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final l f10766w;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b7.p<Object, J6.i> f10767a;
    public final p[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final q f10768c;

    static {
        Class<?> cls = Boolean.TYPE;
        f10756l = cls;
        Class<?> cls2 = Integer.TYPE;
        f10757m = cls2;
        Class<?> cls3 = Long.TYPE;
        f10758n = cls3;
        f10759o = new l(cls);
        f10760p = new l(cls2);
        f10761q = new l(cls3);
        f10762r = new l(String.class);
        f10763s = new l(Object.class);
        f10764t = new l(Comparable.class);
        f10765u = new l(Enum.class);
        f10766w = new l(J6.l.class);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o() {
        this.f10767a = new b7.o(16, 200);
        this.f10768c = new q(this);
        this.b = null;
    }

    public static l b(Class cls) {
        if (cls.isPrimitive()) {
            if (cls == f10756l) {
                return f10759o;
            }
            if (cls == f10757m) {
                return f10760p;
            }
            if (cls == f10758n) {
                return f10761q;
            }
            return null;
        }
        if (cls == f10751g) {
            return f10762r;
        }
        if (cls == f10752h) {
            return f10763s;
        }
        if (cls == f10755k) {
            return f10766w;
        }
        return null;
    }

    public static boolean f(J6.i iVar, J6.i iVar2) {
        if (iVar2 instanceof i) {
            ((i) iVar2).f10730k = iVar;
            return true;
        }
        if (iVar.f3983a != iVar2.f3983a) {
            return false;
        }
        List<J6.i> listE = iVar.j().e();
        List<J6.i> listE2 = iVar2.j().e();
        int size = listE.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!f(listE.get(i10), listE2.get(i10))) {
                return false;
            }
        }
        return true;
    }

    public static J6.i h(J6.i iVar, Class cls) {
        Class<?> cls2 = iVar.f3983a;
        if (cls2 == cls) {
            return iVar;
        }
        J6.i iVarI = iVar.i(cls);
        if (iVarI != null) {
            return iVarI;
        }
        if (cls.isAssignableFrom(cls2)) {
            throw new IllegalArgumentException(String.format("Internal error: class %s not included as super-type for %s", cls.getName(), iVar));
        }
        throw new IllegalArgumentException(String.format("Class %s not a super-type of %s", cls.getName(), iVar));
    }

    public static J6.i[] m(J6.i iVar, Class cls) {
        J6.i iVarI = iVar.i(cls);
        return iVarI == null ? d : iVarI.j().b;
    }

    @Deprecated
    public static void n(Class cls) {
        n nVar = f10750f;
        if (!nVar.f() || b(cls) == null) {
            new l(cls, nVar, null, null);
        }
    }

    public static l o() {
        e.getClass();
        return f10763s;
    }

    public final J6.i a(Type type, J6.i iVar) {
        p[] pVarArr = this.b;
        if (pVarArr == null) {
            return iVar;
        }
        iVar.j();
        for (p pVar : pVarArr) {
            iVar = pVar.a(iVar);
        }
        return iVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.i c(c cVar, Type type, n nVar) {
        J6.i iVarC;
        J6.i iVar;
        Type[] bounds;
        J6.i iVar2;
        n nVarC;
        if (type instanceof Class) {
            iVarC = d(cVar, (Class) type, f10750f);
        } else {
            if (type instanceof ParameterizedType) {
                ParameterizedType parameterizedType = (ParameterizedType) type;
                Class<?> cls = (Class) parameterizedType.getRawType();
                if (cls == f10754j) {
                    iVarC = f10765u;
                } else if (cls == f10753i) {
                    iVarC = f10764t;
                } else {
                    Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                    int length = actualTypeArguments == null ? 0 : actualTypeArguments.length;
                    if (length == 0) {
                        nVarC = f10750f;
                    } else {
                        J6.i[] iVarArr = new J6.i[length];
                        for (int i10 = 0; i10 < length; i10++) {
                            iVarArr[i10] = c(cVar, actualTypeArguments[i10], nVar);
                        }
                        nVarC = n.c(cls, iVarArr);
                    }
                    iVarC = d(cVar, cls, nVarC);
                }
            } else {
                if (type instanceof J6.i) {
                    return (J6.i) type;
                }
                if (type instanceof GenericArrayType) {
                    J6.i iVarC2 = c(cVar, ((GenericArrayType) type).getGenericComponentType(), nVar);
                    int i11 = C1165a.f10708l;
                    iVarC = new C1165a(iVarC2, nVar, Array.newInstance(iVarC2.f3983a, 0), null, null, false);
                } else if (type instanceof TypeVariable) {
                    TypeVariable typeVariable = (TypeVariable) type;
                    String name = typeVariable.getName();
                    if (nVar == null) {
                        throw new IllegalArgumentException(Q.e("Null `bindings` passed (type variable \"", name, "\")"));
                    }
                    String[] strArr = nVar.f10741a;
                    int length2 = strArr.length;
                    int i12 = 0;
                    while (true) {
                        if (i12 >= length2) {
                            iVar = null;
                            break;
                        }
                        if (name.equals(strArr[i12])) {
                            iVar = nVar.b[i12];
                            if ((iVar instanceof k) && (iVar2 = ((k) iVar).f10734j) != null) {
                                iVar = iVar2;
                            }
                        } else {
                            i12++;
                        }
                    }
                    if (iVar != null) {
                        iVarC = iVar;
                    } else {
                        String[] strArr2 = nVar.f10742c;
                        if (strArr2 != null) {
                            int length3 = strArr2.length;
                            do {
                                length3--;
                                if (length3 < 0) {
                                    String[] strArr3 = nVar.f10742c;
                                    int length4 = strArr3 != null ? 0 : strArr3.length;
                                    String[] strArr4 = length4 != 0 ? new String[1] : (String[]) Arrays.copyOf(strArr3, 1 + length4);
                                    strArr4[length4] = name;
                                    n nVar2 = new n(nVar.f10741a, nVar.b, strArr4);
                                    synchronized (typeVariable) {
                                        bounds = typeVariable.getBounds();
                                    }
                                    iVarC = c(cVar, bounds[0], nVar2);
                                }
                            } while (!name.equals(strArr2[length3]));
                            iVarC = f10763s;
                        } else {
                            String[] strArr32 = nVar.f10742c;
                            if (strArr32 != null) {
                            }
                            if (length4 != 0) {
                            }
                            strArr4[length4] = name;
                            n nVar22 = new n(nVar.f10741a, nVar.b, strArr4);
                            synchronized (typeVariable) {
                            }
                        }
                    }
                } else {
                    if (!(type instanceof WildcardType)) {
                        StringBuilder sb2 = new StringBuilder("Unrecognized Type: ");
                        sb2.append(type == null ? "[null]" : type.toString());
                        throw new IllegalArgumentException(sb2.toString());
                    }
                    iVarC = c(cVar, ((WildcardType) type).getUpperBounds()[0], nVar);
                }
            }
        }
        return a(type, iVarC);
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x01f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.i d(c cVar, Class<?> cls, n nVar) {
        c cVar2;
        c cVar3;
        J6.i[] iVarArrE;
        J6.i iVar;
        Class<?> cls2;
        J6.i iVar2;
        Object obj;
        c cVar4;
        J6.i[] iVarArr;
        J6.i eVar;
        J6.i[] iVarArr2;
        int i10;
        J6.i jVar;
        J6.i iVar3;
        J6.i iVar4;
        J6.i iVar5;
        l lVarB = b(cls);
        if (lVarB != null) {
            return lVarB;
        }
        Object aVar = (nVar == null || nVar.f()) ? cls : new n.a(cls, nVar.b, nVar.d);
        b7.p<Object, J6.i> pVar = this.f10767a;
        J6.i iVarE = pVar.get(aVar);
        if (iVarE != null) {
            return iVarE;
        }
        if (cVar == null) {
            cVar3 = new c(null, cls);
        } else {
            if (cVar.b != cls) {
                c cVar5 = cVar.f10713a;
                while (true) {
                    if (cVar5 == null) {
                        cVar2 = null;
                        break;
                    }
                    if (cVar5.b == cls) {
                        cVar2 = cVar5;
                        break;
                    }
                    cVar5 = cVar5.f10713a;
                }
            } else {
                cVar2 = cVar;
            }
            if (cVar2 != null) {
                k kVar = new k(cls, f10750f, null, null, 0, null, null, false);
                if (cVar2.f10714c == null) {
                    cVar2.f10714c = new ArrayList<>();
                }
                cVar2.f10714c.add(kVar);
                return kVar;
            }
            cVar3 = new c(cVar, cls);
        }
        if (cls.isArray()) {
            J6.i iVarC = c(cVar3, cls.getComponentType(), nVar);
            int i11 = C1165a.f10708l;
            eVar = new C1165a(iVarC, nVar, Array.newInstance(iVarC.f3983a, 0), null, null, false);
            obj = aVar;
            cVar4 = cVar3;
        } else {
            if (cls.isInterface()) {
                iVarArrE = e(cVar3, cls, nVar);
                iVar = null;
            } else {
                Annotation[] annotationArr = b7.i.f11433a;
                Type genericSuperclass = cls.getGenericSuperclass();
                J6.i iVarC2 = genericSuperclass == null ? null : c(cVar3, genericSuperclass, nVar);
                iVarArrE = e(cVar3, cls, nVar);
                iVar = iVarC2;
            }
            l lVar = f10762r;
            if (cls == Properties.class) {
                cls2 = Properties.class;
                iVar2 = iVar;
                obj = aVar;
                cVar4 = cVar3;
                iVarE = new h(cls, nVar, iVar, iVarArrE, lVar, lVar, null, null, false);
                iVarArr = iVarArrE;
            } else {
                cls2 = Properties.class;
                iVar2 = iVar;
                obj = aVar;
                cVar4 = cVar3;
                iVarArr = iVarArrE;
                if (iVar2 != null) {
                    iVarE = iVar2.E(cls, nVar, iVar2, iVarArr);
                }
            }
            if (iVarE == null) {
                n nVar2 = nVar == null ? f10750f : nVar;
                J6.i iVar6 = f10763s;
                if (cls == Map.class) {
                    if (cls == cls2) {
                        iVar4 = lVar;
                        iVar5 = iVar4;
                        i10 = 0;
                    } else {
                        List<J6.i> listE = nVar2.e();
                        int size = listE.size();
                        if (size == 0) {
                            i10 = 0;
                            iVar4 = iVar6;
                            iVar5 = iVar4;
                        } else {
                            if (size != 2) {
                                throw new IllegalArgumentException(String.format("Strange Map type %s with %d type parameter%s (%s), can not resolve", b7.i.z(cls), Integer.valueOf(size), size == 1 ? "" : "s", nVar2));
                            }
                            i10 = 0;
                            iVar4 = listE.get(0);
                            iVar5 = listE.get(1);
                        }
                    }
                    iVarArr2 = iVarArr;
                    jVar = new h(cls, nVar2, iVar2, iVarArr, iVar4, iVar5, null, null, false);
                } else {
                    iVarArr2 = iVarArr;
                    i10 = 0;
                    if (cls == Collection.class) {
                        List<J6.i> listE2 = nVar2.e();
                        if (!listE2.isEmpty()) {
                            if (listE2.size() != 1) {
                                throw new IllegalArgumentException(N2.f(cls, new StringBuilder("Strange Collection type "), ": cannot determine type parameters"));
                            }
                            iVar6 = listE2.get(0);
                        }
                        eVar = new e(cls, nVar2, iVar2, iVarArr2, iVar6, null, null, false);
                    } else if (cls == AtomicReference.class) {
                        List<J6.i> listE3 = nVar2.e();
                        if (!listE3.isEmpty()) {
                            if (listE3.size() != 1) {
                                throw new IllegalArgumentException(N2.f(cls, new StringBuilder("Strange Reference type "), ": cannot determine type parameters"));
                            }
                            iVar6 = listE3.get(0);
                        }
                        jVar = new j(cls, nVar2, iVar2, iVarArr2, iVar6, null, null, null, false);
                    } else {
                        eVar = null;
                    }
                    if (eVar == null) {
                        J6.i[] iVarArr3 = iVarArr2;
                        int length = iVarArr3.length;
                        int i12 = i10;
                        while (true) {
                            if (i12 >= length) {
                                iVar3 = null;
                                break;
                            }
                            J6.i iVarE2 = iVarArr3[i12].E(cls, nVar, iVar2, iVarArr3);
                            if (iVarE2 != null) {
                                iVar3 = iVarE2;
                                break;
                            }
                            i12++;
                        }
                        eVar = iVar3 == null ? new l(cls, nVar, iVar2, iVarArr3) : iVar3;
                    }
                }
                eVar = jVar;
                if (eVar == null) {
                }
            } else {
                eVar = iVarE;
            }
        }
        ArrayList<k> arrayList = cVar4.f10714c;
        if (arrayList != null) {
            for (k kVar2 : arrayList) {
                if (kVar2.f10734j != null) {
                    throw new IllegalStateException("Trying to re-set self reference; old value = " + kVar2.f10734j + ", new = " + eVar);
                }
                kVar2.f10734j = eVar;
            }
        }
        if (!eVar.t()) {
            pVar.a(obj, eVar);
        }
        return eVar;
    }

    public final J6.i[] e(c cVar, Class<?> cls, n nVar) {
        Annotation[] annotationArr = b7.i.f11433a;
        Type[] genericInterfaces = cls.getGenericInterfaces();
        if (genericInterfaces == null || genericInterfaces.length == 0) {
            return d;
        }
        int length = genericInterfaces.length;
        J6.i[] iVarArr = new J6.i[length];
        for (int i10 = 0; i10 < length; i10++) {
            iVarArr[i10] = c(cVar, genericInterfaces[i10], nVar);
        }
        return iVarArr;
    }

    public final e g(J6.i iVar, Class cls) {
        n nVar;
        String[] strArr = n.e;
        TypeVariable[] typeParameters = cls.getTypeParameters();
        int length = typeParameters == null ? 0 : typeParameters.length;
        if (length == 0) {
            nVar = n.f10740g;
        } else {
            if (length != 1) {
                throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 1 type parameter: class expects " + length);
            }
            nVar = new n(new String[]{typeParameters[0].getName()}, new J6.i[]{iVar}, null);
        }
        e eVar = (e) d(null, cls, nVar);
        if (nVar.f() && iVar != null) {
            J6.i iVarK = eVar.i(Collection.class).k();
            if (!iVarK.equals(iVar)) {
                throw new IllegalArgumentException(String.format("Non-generic Collection class %s did not resolve to something with element type %s but %s ", b7.i.z(cls), iVar, iVarK));
            }
        }
        return eVar;
    }

    public final h i(Class<? extends Map> cls, J6.i iVar, J6.i iVar2) {
        n nVar;
        J6.i[] iVarArr = {iVar, iVar2};
        String[] strArr = n.e;
        TypeVariable<Class<? extends Map>>[] typeParameters = cls.getTypeParameters();
        if (typeParameters == null || typeParameters.length == 0) {
            nVar = n.f10740g;
        } else {
            int length = typeParameters.length;
            String[] strArr2 = new String[length];
            for (int i10 = 0; i10 < length; i10++) {
                strArr2[i10] = typeParameters[i10].getName();
            }
            if (length != 2) {
                throw new IllegalArgumentException("Cannot create TypeBindings for class " + cls.getName() + " with 2 type parameters: class expects " + length);
            }
            nVar = new n(strArr2, iVarArr, null);
        }
        h hVar = (h) d(null, cls, nVar);
        if (nVar.f()) {
            J6.i iVarI = hVar.i(Map.class);
            J6.i iVarO = iVarI.o();
            if (!iVarO.equals(iVar)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with key type %s but %s ", b7.i.z(cls), iVar, iVarO));
            }
            J6.i iVarK = iVarI.k();
            if (!iVarK.equals(iVar2)) {
                throw new IllegalArgumentException(String.format("Non-generic Map class %s did not resolve to something with value type %s but %s ", b7.i.z(cls), iVar2, iVarK));
            }
        }
        return hVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0099 A[LOOP:0: B:45:0x0097->B:46:0x0099, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.i j(J6.i iVar, Class<?> cls, boolean z4) throws IllegalArgumentException {
        int length;
        int i10;
        J6.i iVarI;
        String str;
        J6.i iVarD;
        Class<?> cls2 = iVar.f3983a;
        if (cls2 == cls) {
            return iVar;
        }
        n nVar = f10750f;
        if (cls2 == Object.class) {
            iVarD = d(null, cls, nVar);
        } else {
            if (!cls2.isAssignableFrom(cls)) {
                throw new IllegalArgumentException(N.g("Class ", b7.i.z(cls), " not subtype of ", b7.i.r(iVar)));
            }
            if (iVar.y()) {
                if (iVar.B()) {
                    if (cls == HashMap.class || cls == LinkedHashMap.class || cls == EnumMap.class || cls == TreeMap.class) {
                        iVarD = d(null, cls, n.b(cls, iVar.o(), iVar.k()));
                    }
                } else if (iVar.w()) {
                    if (cls == ArrayList.class || cls == LinkedList.class || cls == HashSet.class || cls == TreeSet.class) {
                        iVarD = d(null, cls, n.a(iVar.k(), cls));
                    } else {
                        if (cls2 == EnumSet.class) {
                            return iVar;
                        }
                        if (iVar.j().f()) {
                            iVarD = d(null, cls, nVar);
                        } else {
                            i[] iVarArr = new i[length];
                            while (i10 < length) {
                            }
                            J6.i iVarD2 = d(null, cls, n.c(cls, iVarArr));
                            Class<?> cls3 = iVar.f3983a;
                            iVarI = iVarD2.i(cls3);
                            if (iVarI != null) {
                            }
                        }
                    }
                }
            } else if (iVar.j().f() && (length = cls.getTypeParameters().length) != 0) {
                i[] iVarArr2 = new i[length];
                for (i10 = 0; i10 < length; i10++) {
                    iVarArr2[i10] = new i(i10);
                }
                J6.i iVarD22 = d(null, cls, n.c(cls, iVarArr2));
                Class<?> cls32 = iVar.f3983a;
                iVarI = iVarD22.i(cls32);
                if (iVarI != null) {
                    throw new IllegalArgumentException(N.g("Internal error: unable to locate supertype (", cls32.getName(), ") from resolved subtype ", cls.getName()));
                }
                List<J6.i> listE = iVar.j().e();
                List<J6.i> listE2 = iVarI.j().e();
                int size = listE2.size();
                int size2 = listE.size();
                int i11 = 0;
                while (i11 < size2) {
                    J6.i iVar2 = listE.get(i11);
                    J6.i iVarO = i11 < size ? listE2.get(i11) : o();
                    if (!f(iVar2, iVarO) && !iVar2.u(Object.class) && ((i11 != 0 || !iVar.B() || !iVarO.u(Object.class)) && (!iVar2.f3983a.isInterface() || !iVar2.D(iVarO.f3983a)))) {
                        str = String.format("Type parameter #%d/%d differs; can not specialize %s with %s", Integer.valueOf(i11 + 1), Integer.valueOf(size2), iVar2.d(), iVarO.d());
                        break;
                    }
                    i11++;
                }
                str = null;
                if (str != null && !z4) {
                    throw new IllegalArgumentException("Failed to specialize base type " + iVar.d() + " as " + cls.getName() + ", problem: " + str);
                }
                J6.i[] iVarArr3 = new J6.i[length];
                for (int i12 = 0; i12 < length; i12++) {
                    J6.i iVarO2 = iVarArr2[i12].f10730k;
                    if (iVarO2 == null) {
                        iVarO2 = o();
                    }
                    iVarArr3[i12] = iVarO2;
                }
                iVarD = d(null, cls, n.c(cls, iVarArr3));
            } else {
                iVarD = d(null, cls, nVar);
            }
        }
        return iVarD.I(iVar);
    }

    public final J6.i k(Type type) {
        return c(null, type, f10750f);
    }

    public final Class<?> l(String str) throws ClassNotFoundException {
        Throwable thQ = null;
        if (str.indexOf(46) < 0) {
            Class<?> cls = XmlErrorCodes.INT.equals(str) ? Integer.TYPE : XmlErrorCodes.LONG.equals(str) ? Long.TYPE : "float".equals(str) ? Float.TYPE : XmlErrorCodes.DOUBLE.equals(str) ? Double.TYPE : "boolean".equals(str) ? Boolean.TYPE : "byte".equals(str) ? Byte.TYPE : "char".equals(str) ? Character.TYPE : "short".equals(str) ? Short.TYPE : "void".equals(str) ? Void.TYPE : null;
            if (cls != null) {
                return cls;
            }
        }
        ClassLoader contextClassLoader = Thread.currentThread().getContextClassLoader();
        if (contextClassLoader != null) {
            try {
                return Class.forName(str, true, contextClassLoader);
            } catch (Exception e2) {
                thQ = b7.i.q(e2);
            }
        }
        try {
            return Class.forName(str);
        } catch (Exception e4) {
            if (thQ == null) {
                thQ = b7.i.q(e4);
            }
            b7.i.E(thQ);
            throw new ClassNotFoundException(thQ.getMessage(), thQ);
        }
    }

    public o(b7.p pVar, q qVar, p[] pVarArr) {
        this.f10767a = pVar == null ? new b7.o(16, 200) : pVar;
        this.f10768c = this != qVar.f10769a ? new q(this) : qVar;
        this.b = pVarArr;
    }
}
