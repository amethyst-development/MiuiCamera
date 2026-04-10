package R6;

import A.N2;
import J6.AbstractC0891a;
import J6.j;
import J6.n;
import J6.o;
import K6.b;
import K6.e;
import K6.f;
import R6.H;
import b7.C1354A;
import b7.k;
import b7.t;
import java.io.Closeable;
import java.lang.annotation.Annotation;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import y6.AbstractC3671L;
import y6.EnumC3669J;
import y6.InterfaceC3660A;
import y6.InterfaceC3661B;
import y6.InterfaceC3662C;
import y6.InterfaceC3663D;
import y6.InterfaceC3664E;
import y6.InterfaceC3665F;
import y6.InterfaceC3666G;
import y6.InterfaceC3667H;
import y6.InterfaceC3668I;
import y6.InterfaceC3677a;
import y6.InterfaceC3678b;
import y6.InterfaceC3679c;
import y6.InterfaceC3680d;
import y6.InterfaceC3681e;
import y6.InterfaceC3682f;
import y6.InterfaceC3683g;
import y6.InterfaceC3684h;
import y6.InterfaceC3685i;
import y6.InterfaceC3686j;
import y6.InterfaceC3687k;
import y6.InterfaceC3688l;
import y6.InterfaceC3689m;
import y6.InterfaceC3690n;
import y6.InterfaceC3691o;
import y6.InterfaceC3692p;
import y6.InterfaceC3693q;
import y6.InterfaceC3694r;
import y6.InterfaceC3695s;
import y6.InterfaceC3696t;
import y6.InterfaceC3697u;
import y6.w;

/* JADX INFO: loaded from: classes2.dex */
public final class x extends AbstractC0891a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Class<? extends Annotation>[] f8258c = {K6.f.class, InterfaceC3668I.class, InterfaceC3687k.class, InterfaceC3664E.class, y6.z.class, InterfaceC3666G.class, InterfaceC3683g.class, InterfaceC3697u.class};
    public static final Class<? extends Annotation>[] d = {K6.c.class, InterfaceC3668I.class, InterfaceC3687k.class, InterfaceC3664E.class, InterfaceC3666G.class, InterfaceC3683g.class, InterfaceC3697u.class, y6.v.class};
    public static final Q6.c e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final transient b7.o<Class<?>, Boolean> f8259a = new b7.o<>(48, 48);
    public final boolean b = true;

    static {
        Q6.c cVar;
        try {
            cVar = Q6.c.f8020a;
        } catch (Throwable unused) {
            cVar = null;
        }
        e = cVar;
    }

    public static Class t0(Class cls) {
        if (cls == null || b7.i.t(cls)) {
            return null;
        }
        return cls;
    }

    public static J6.k u0(IllegalArgumentException illegalArgumentException, String str) {
        return new J6.k((Closeable) null, str, illegalArgumentException);
    }

    public static U6.g v0(L6.n nVar, AbstractC1040b abstractC1040b, J6.i iVar) {
        U6.g oVar;
        InterfaceC3664E interfaceC3664E = (InterfaceC3664E) abstractC1040b.c(InterfaceC3664E.class);
        K6.h hVar = (K6.h) abstractC1040b.c(K6.h.class);
        U6.f fVar = null;
        if (hVar != null) {
            if (interfaceC3664E == null) {
                return null;
            }
            Class<? extends U6.g<?>> clsValue = hVar.value();
            nVar.h();
            oVar = (U6.g) b7.i.h(clsValue, nVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
        } else {
            if (interfaceC3664E == null) {
                return null;
            }
            InterfaceC3664E.b bVarUse = interfaceC3664E.use();
            InterfaceC3664E.b bVar = InterfaceC3664E.b.NONE;
            if (bVarUse == bVar) {
                V6.o oVar2 = new V6.o();
                oVar2.f8991a = bVar;
                oVar2.f8993f = null;
                oVar2.f8992c = null;
                return oVar2;
            }
            oVar = new V6.o();
        }
        K6.g gVar = (K6.g) abstractC1040b.c(K6.g.class);
        if (gVar != null) {
            Class<? extends U6.f> clsValue2 = gVar.value();
            nVar.h();
            fVar = (U6.f) b7.i.h(clsValue2, nVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        V6.o oVarC = oVar.c(interfaceC3664E.use(), fVar);
        InterfaceC3664E.a aVarInclude = interfaceC3664E.include();
        if (aVarInclude == InterfaceC3664E.a.d && (abstractC1040b instanceof C1042d)) {
            aVarInclude = InterfaceC3664E.a.f30248a;
        }
        if (aVarInclude == null) {
            throw new IllegalArgumentException("includeAs cannot be null");
        }
        oVarC.b = aVarInclude;
        String strProperty = interfaceC3664E.property();
        if (strProperty == null || strProperty.isEmpty()) {
            strProperty = oVarC.f8991a.f30253a;
        }
        oVarC.f8992c = strProperty;
        Class<?> clsDefaultImpl = interfaceC3664E.defaultImpl();
        if (clsDefaultImpl != InterfaceC3664E.c.class && !clsDefaultImpl.isAnnotation()) {
            oVarC.e = clsDefaultImpl;
        }
        oVarC.d = interfaceC3664E.visible();
        return oVarC;
    }

    public static boolean w0(J6.i iVar, Class cls) {
        return iVar.f3983a.isPrimitive() ? iVar.u(b7.i.A(cls)) : cls.isPrimitive() && cls == b7.i.A(iVar.f3983a);
    }

    public static boolean x0(Class cls, Class cls2) {
        return cls.isPrimitive() ? cls == b7.i.A(cls2) : cls2.isPrimitive() && cls2 == b7.i.A(cls);
    }

    @Override // J6.AbstractC0891a
    public final Class<?> A(C1042d c1042d) {
        K6.c cVar = (K6.c) c1042d.f8217j.get(K6.c.class);
        if (cVar == null) {
            return null;
        }
        return t0(cVar.builder());
    }

    @Override // J6.AbstractC0891a
    public final e.a B(C1042d c1042d) {
        K6.e eVar = (K6.e) c1042d.f8217j.get(K6.e.class);
        if (eVar == null) {
            return null;
        }
        return new e.a(eVar);
    }

    @Override // J6.AbstractC0891a
    public final w.a C(AbstractC1040b abstractC1040b) {
        y6.w wVar = (y6.w) abstractC1040b.c(y6.w.class);
        if (wVar != null) {
            return wVar.access();
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final List D(j jVar) {
        InterfaceC3679c interfaceC3679c = (InterfaceC3679c) jVar.c(InterfaceC3679c.class);
        if (interfaceC3679c == null) {
            return null;
        }
        String[] strArrValue = interfaceC3679c.value();
        int length = strArrValue.length;
        if (length == 0) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(length);
        for (String str : strArrValue) {
            arrayList.add(J6.x.a(str));
        }
        return arrayList;
    }

    @Override // J6.AbstractC0891a
    public final U6.g<?> E(L6.n<?> nVar, j jVar, J6.i iVar) {
        if (iVar.k() != null) {
            return v0(nVar, jVar, iVar);
        }
        throw new IllegalArgumentException("Must call method with a container or reference type (got " + iVar + ")");
    }

    @Override // J6.AbstractC0891a
    public final String F(j jVar) {
        y6.w wVar = (y6.w) jVar.c(y6.w.class);
        if (wVar == null) {
            return null;
        }
        String strDefaultValue = wVar.defaultValue();
        if (strDefaultValue.isEmpty()) {
            return null;
        }
        return strDefaultValue;
    }

    @Override // J6.AbstractC0891a
    public final String G(j jVar) {
        y6.x xVar = (y6.x) jVar.c(y6.x.class);
        if (xVar == null) {
            return null;
        }
        return xVar.value();
    }

    @Override // J6.AbstractC0891a
    public final InterfaceC3692p.a H(L6.n<?> nVar, AbstractC1040b abstractC1040b) {
        Set setEmptySet;
        InterfaceC3692p interfaceC3692p = (InterfaceC3692p) abstractC1040b.c(InterfaceC3692p.class);
        if (interfaceC3692p == null) {
            return InterfaceC3692p.a.f30287f;
        }
        InterfaceC3692p.a aVar = InterfaceC3692p.a.f30287f;
        String[] strArrValue = interfaceC3692p.value();
        if (strArrValue == null || strArrValue.length == 0) {
            setEmptySet = Collections.emptySet();
        } else {
            HashSet hashSet = new HashSet(strArrValue.length);
            for (String str : strArrValue) {
                hashSet.add(str);
            }
            setEmptySet = hashSet;
        }
        boolean zIgnoreUnknown = interfaceC3692p.ignoreUnknown();
        boolean zAllowGetters = interfaceC3692p.allowGetters();
        boolean zAllowSetters = interfaceC3692p.allowSetters();
        InterfaceC3692p.a aVar2 = InterfaceC3692p.a.f30287f;
        return (zIgnoreUnknown == aVar2.b && zAllowGetters == aVar2.f30289c && zAllowSetters == aVar2.d && !aVar2.e && (setEmptySet == null || setEmptySet.size() == 0)) ? aVar2 : new InterfaceC3692p.a(setEmptySet, zIgnoreUnknown, zAllowGetters, zAllowSetters, false);
    }

    @Override // J6.AbstractC0891a
    @Deprecated
    public final InterfaceC3692p.a I(AbstractC1040b abstractC1040b) {
        return H(null, abstractC1040b);
    }

    @Override // J6.AbstractC0891a
    public final InterfaceC3694r.b J(AbstractC1040b abstractC1040b) {
        InterfaceC3694r.b bVar;
        K6.f fVar;
        InterfaceC3694r interfaceC3694r = (InterfaceC3694r) abstractC1040b.c(InterfaceC3694r.class);
        InterfaceC3694r.a aVar = InterfaceC3694r.a.f30293g;
        if (interfaceC3694r == null) {
            bVar = InterfaceC3694r.b.e;
        } else {
            InterfaceC3694r.b bVar2 = InterfaceC3694r.b.e;
            InterfaceC3694r.a aVarValue = interfaceC3694r.value();
            InterfaceC3694r.a aVarContent = interfaceC3694r.content();
            if (aVarValue == aVar && aVarContent == aVar) {
                bVar = bVar2;
            } else {
                Class<?> clsValueFilter = interfaceC3694r.valueFilter();
                if (clsValueFilter == Void.class) {
                    clsValueFilter = null;
                }
                Class<?> clsContentFilter = interfaceC3694r.contentFilter();
                bVar = new InterfaceC3694r.b(aVarValue, aVarContent, clsValueFilter, clsContentFilter != Void.class ? clsContentFilter : null);
            }
        }
        if (bVar.f30295a != aVar || (fVar = (K6.f) abstractC1040b.c(K6.f.class)) == null) {
            return bVar;
        }
        int iOrdinal = fVar.include().ordinal();
        return iOrdinal != 0 ? iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 3 ? bVar : bVar.c(InterfaceC3694r.a.d) : bVar.c(InterfaceC3694r.a.e) : bVar.c(InterfaceC3694r.a.b) : bVar.c(InterfaceC3694r.a.f30290a);
    }

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:17:0x002f */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.Set] */
    /* JADX WARN: Type inference failed for: r5v4, types: [java.util.HashSet] */
    @Override // J6.AbstractC0891a
    public final InterfaceC3695s.a K(L6.n<?> nVar, AbstractC1040b abstractC1040b) {
        ?? EmptySet;
        InterfaceC3695s interfaceC3695s = (InterfaceC3695s) abstractC1040b.c(InterfaceC3695s.class);
        if (interfaceC3695s == null) {
            return InterfaceC3695s.a.b;
        }
        String[] strArrValue = interfaceC3695s.value();
        if (strArrValue == null || strArrValue.length == 0) {
            EmptySet = Collections.emptySet();
        } else {
            EmptySet = new HashSet(strArrValue.length);
            for (String str : strArrValue) {
                EmptySet.add(str);
            }
        }
        return new InterfaceC3695s.a(EmptySet);
    }

    @Override // J6.AbstractC0891a
    public final Integer L(j jVar) {
        int iIndex;
        y6.w wVar = (y6.w) jVar.c(y6.w.class);
        if (wVar == null || (iIndex = wVar.index()) == -1) {
            return null;
        }
        return Integer.valueOf(iIndex);
    }

    @Override // J6.AbstractC0891a
    public final U6.g<?> M(L6.n<?> nVar, j jVar, J6.i iVar) {
        if (iVar.y() || iVar.c()) {
            return null;
        }
        return v0(nVar, jVar, iVar);
    }

    @Override // J6.AbstractC0891a
    public final AbstractC0891a.C0054a N(j jVar) {
        InterfaceC3697u interfaceC3697u = (InterfaceC3697u) jVar.c(InterfaceC3697u.class);
        if (interfaceC3697u != null) {
            return new AbstractC0891a.C0054a(AbstractC0891a.C0054a.EnumC0055a.f3939a, interfaceC3697u.value());
        }
        InterfaceC3683g interfaceC3683g = (InterfaceC3683g) jVar.c(InterfaceC3683g.class);
        if (interfaceC3683g == null) {
            return null;
        }
        return new AbstractC0891a.C0054a(AbstractC0891a.C0054a.EnumC0055a.b, interfaceC3683g.value());
    }

    @Override // J6.AbstractC0891a
    public final J6.x O(L6.n<?> nVar, C1046h c1046h, J6.x xVar) {
        return null;
    }

    @Override // J6.AbstractC0891a
    public final J6.x P(C1042d c1042d) {
        InterfaceC3660A interfaceC3660A = (InterfaceC3660A) c1042d.f8217j.get(InterfaceC3660A.class);
        if (interfaceC3660A == null) {
            return null;
        }
        String strNamespace = interfaceC3660A.namespace();
        return J6.x.b(interfaceC3660A.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
    }

    @Override // J6.AbstractC0891a
    public final Object Q(j jVar) {
        Class clsT0;
        K6.f fVar = (K6.f) jVar.c(K6.f.class);
        if (fVar == null || (clsT0 = t0(fVar.contentConverter())) == null || clsT0 == k.a.class) {
            return null;
        }
        return clsT0;
    }

    @Override // J6.AbstractC0891a
    public final Object R(AbstractC1040b abstractC1040b) {
        Class clsT0;
        K6.f fVar = (K6.f) abstractC1040b.c(K6.f.class);
        if (fVar == null || (clsT0 = t0(fVar.converter())) == null || clsT0 == k.a.class) {
            return null;
        }
        return clsT0;
    }

    @Override // J6.AbstractC0891a
    public final String[] S(C1042d c1042d) {
        y6.y yVar = (y6.y) c1042d.f8217j.get(y6.y.class);
        if (yVar == null) {
            return null;
        }
        return yVar.value();
    }

    @Override // J6.AbstractC0891a
    public final Boolean T(AbstractC1040b abstractC1040b) {
        y6.y yVar = (y6.y) abstractC1040b.c(y6.y.class);
        if (yVar == null || !yVar.alphabetic()) {
            return null;
        }
        return Boolean.TRUE;
    }

    @Override // J6.AbstractC0891a
    public final f.b U(AbstractC1040b abstractC1040b) {
        K6.f fVar = (K6.f) abstractC1040b.c(K6.f.class);
        if (fVar == null) {
            return null;
        }
        return fVar.typing();
    }

    @Override // J6.AbstractC0891a
    public final Object V(AbstractC1040b abstractC1040b) {
        Class<? extends J6.n> clsUsing;
        K6.f fVar = (K6.f) abstractC1040b.c(K6.f.class);
        if (fVar != null && (clsUsing = fVar.using()) != n.a.class) {
            return clsUsing;
        }
        y6.z zVar = (y6.z) abstractC1040b.c(y6.z.class);
        if (zVar == null || !zVar.value()) {
            return null;
        }
        return new Z6.E(abstractC1040b.e(), 0);
    }

    @Override // J6.AbstractC0891a
    public final InterfaceC3661B.a W(j jVar) {
        InterfaceC3661B interfaceC3661B = (InterfaceC3661B) jVar.c(InterfaceC3661B.class);
        InterfaceC3661B.a aVar = InterfaceC3661B.a.f30246c;
        if (interfaceC3661B == null) {
            return aVar;
        }
        EnumC3669J enumC3669JNulls = interfaceC3661B.nulls();
        EnumC3669J enumC3669JContentNulls = interfaceC3661B.contentNulls();
        EnumC3669J enumC3669J = EnumC3669J.d;
        if (enumC3669JNulls == null) {
            enumC3669JNulls = enumC3669J;
        }
        if (enumC3669JContentNulls == null) {
            enumC3669JContentNulls = enumC3669J;
        }
        return (enumC3669JNulls == enumC3669J && enumC3669JContentNulls == enumC3669J) ? aVar : new InterfaceC3661B.a(enumC3669JNulls, enumC3669JContentNulls);
    }

    @Override // J6.AbstractC0891a
    public final List<U6.b> X(AbstractC1040b abstractC1040b) {
        InterfaceC3662C interfaceC3662C = (InterfaceC3662C) abstractC1040b.c(InterfaceC3662C.class);
        if (interfaceC3662C == null) {
            return null;
        }
        InterfaceC3662C.a[] aVarArrValue = interfaceC3662C.value();
        if (!interfaceC3662C.failOnRepeatedNames()) {
            ArrayList arrayList = new ArrayList(aVarArrValue.length);
            for (InterfaceC3662C.a aVar : aVarArrValue) {
                arrayList.add(new U6.b(aVar.value(), aVar.name()));
                for (String str : aVar.names()) {
                    arrayList.add(new U6.b(aVar.value(), str));
                }
            }
            return arrayList;
        }
        String strD = abstractC1040b.d();
        ArrayList arrayList2 = new ArrayList(aVarArrValue.length);
        HashSet hashSet = new HashSet();
        for (InterfaceC3662C.a aVar2 : aVarArrValue) {
            String strName = aVar2.name();
            if (!strName.isEmpty() && hashSet.contains(strName)) {
                throw new IllegalArgumentException(N2.h("Annotated type [", strD, "] got repeated subtype name [", strName, "]"));
            }
            hashSet.add(strName);
            arrayList2.add(new U6.b(aVar2.value(), strName));
            for (String str2 : aVar2.names()) {
                if (!str2.isEmpty() && hashSet.contains(str2)) {
                    throw new IllegalArgumentException(N2.h("Annotated type [", strD, "] got repeated subtype name [", str2, "]"));
                }
                hashSet.add(str2);
                arrayList2.add(new U6.b(aVar2.value(), str2));
            }
        }
        return arrayList2;
    }

    @Override // J6.AbstractC0891a
    public final String Y(C1042d c1042d) {
        InterfaceC3665F interfaceC3665F = (InterfaceC3665F) c1042d.f8217j.get(InterfaceC3665F.class);
        if (interfaceC3665F == null) {
            return null;
        }
        return interfaceC3665F.value();
    }

    @Override // J6.AbstractC0891a
    public final U6.g Z(J6.i iVar, L6.n nVar, C1042d c1042d) {
        return v0(nVar, c1042d, iVar);
    }

    @Override // J6.AbstractC0891a
    public final void a(L6.n nVar, C1042d c1042d, ArrayList arrayList) {
        InterfaceC3694r.a aVar;
        Class<?> cls;
        K6.b bVar = (K6.b) c1042d.f8217j.get(K6.b.class);
        if (bVar == null) {
            return;
        }
        boolean zPrepend = bVar.prepend();
        b.a[] aVarArrAttrs = bVar.attrs();
        int length = aVarArrAttrs.length;
        J6.i iVarC = null;
        int i10 = 0;
        while (true) {
            aVar = InterfaceC3694r.a.f30293g;
            cls = c1042d.b;
            if (i10 >= length) {
                break;
            }
            if (iVarC == null) {
                iVarC = nVar.c(Object.class);
            }
            b.a aVar2 = aVarArrAttrs[i10];
            J6.w wVar = aVar2.required() ? J6.w.f4033h : J6.w.f4034i;
            String strValue = aVar2.value();
            String strPropName = aVar2.propName();
            String strPropNamespace = aVar2.propNamespace();
            J6.x xVarA = strPropName.isEmpty() ? J6.x.d : (strPropNamespace == null || strPropNamespace.isEmpty()) ? J6.x.a(strPropName) : J6.x.b(strPropName, strPropNamespace);
            if (!xVarA.c()) {
                xVarA = J6.x.a(strValue);
            }
            J6.x xVar = xVarA;
            G g2 = new G(c1042d, cls, strValue, iVarC);
            InterfaceC3694r.a aVarInclude = aVar2.include();
            int i11 = C1354A.f11380g;
            Y6.a aVar3 = new Y6.a(strValue, new C1354A(nVar.d(), g2, xVar, wVar, (aVarInclude == null || aVarInclude == aVar) ? s.f8251a : InterfaceC3694r.b.a(aVarInclude, null)), c1042d.f8217j, iVarC);
            if (zPrepend) {
                arrayList.add(i10, aVar3);
            } else {
                arrayList.add(aVar3);
            }
            i10++;
        }
        b.InterfaceC0064b[] interfaceC0064bArrProps = bVar.props();
        if (interfaceC0064bArrProps.length > 0) {
            b.InterfaceC0064b interfaceC0064b = interfaceC0064bArrProps[0];
            J6.w wVar2 = interfaceC0064b.required() ? J6.w.f4033h : J6.w.f4034i;
            String strName = interfaceC0064b.name();
            String strNamespace = interfaceC0064b.namespace();
            J6.x xVarA2 = strName.isEmpty() ? J6.x.d : (strNamespace == null || strNamespace.isEmpty()) ? J6.x.a(strName) : J6.x.b(strName, strNamespace);
            G g10 = new G(c1042d, cls, xVarA2.f4041a, nVar.c(interfaceC0064b.type()));
            InterfaceC3694r.a aVarInclude2 = interfaceC0064b.include();
            int i12 = C1354A.f11380g;
            new C1354A(nVar.d(), g10, xVarA2, wVar2, (aVarInclude2 == null || aVarInclude2 == aVar) ? s.f8251a : InterfaceC3694r.b.a(aVarInclude2, null));
            Class<? extends X6.r> clsValue = interfaceC0064b.value();
            nVar.h();
            ((X6.r) b7.i.h(clsValue, nVar.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS))).n();
            throw null;
        }
    }

    @Override // J6.AbstractC0891a
    public final b7.t a0(j jVar) {
        InterfaceC3666G interfaceC3666G = (InterfaceC3666G) jVar.c(InterfaceC3666G.class);
        if (interfaceC3666G == null || !interfaceC3666G.enabled()) {
            return null;
        }
        String strPrefix = interfaceC3666G.prefix();
        String strSuffix = interfaceC3666G.suffix();
        t.b bVar = b7.t.f11448a;
        boolean z4 = false;
        boolean z7 = (strPrefix == null || strPrefix.isEmpty()) ? false : true;
        if (strSuffix != null && !strSuffix.isEmpty()) {
            z4 = true;
        }
        return z7 ? z4 ? new b7.q(strPrefix, strSuffix) : new b7.r(strPrefix) : z4 ? new b7.s(strSuffix) : b7.t.f11448a;
    }

    @Override // J6.AbstractC0891a
    public final H<?> b(C1042d c1042d, H<?> h10) {
        InterfaceC3682f interfaceC3682f = (InterfaceC3682f) c1042d.f8217j.get(InterfaceC3682f.class);
        if (interfaceC3682f == null) {
            return h10;
        }
        H.a aVar = (H.a) h10;
        aVar.getClass();
        InterfaceC3682f.a aVar2 = interfaceC3682f.getterVisibility();
        InterfaceC3682f.a aVar3 = InterfaceC3682f.a.d;
        InterfaceC3682f.a aVar4 = aVar.f8207a;
        InterfaceC3682f.a aVar5 = aVar2 == aVar3 ? aVar4 : aVar2;
        InterfaceC3682f.a aVarIsGetterVisibility = interfaceC3682f.isGetterVisibility();
        InterfaceC3682f.a aVar6 = aVar.b;
        InterfaceC3682f.a aVar7 = aVarIsGetterVisibility == aVar3 ? aVar6 : aVarIsGetterVisibility;
        InterfaceC3682f.a aVar8 = interfaceC3682f.setterVisibility();
        InterfaceC3682f.a aVar9 = aVar.f8208c;
        if (aVar8 == aVar3) {
            aVar8 = aVar9;
        }
        InterfaceC3682f.a aVarCreatorVisibility = interfaceC3682f.creatorVisibility();
        InterfaceC3682f.a aVar10 = aVar.d;
        if (aVarCreatorVisibility == aVar3) {
            aVarCreatorVisibility = aVar10;
        }
        InterfaceC3682f.a aVarFieldVisibility = interfaceC3682f.fieldVisibility();
        InterfaceC3682f.a aVar11 = aVar.e;
        if (aVarFieldVisibility == aVar3) {
            aVarFieldVisibility = aVar11;
        }
        return (aVar5 == aVar4 && aVar7 == aVar6 && aVar8 == aVar9 && aVarCreatorVisibility == aVar10 && aVarFieldVisibility == aVar11) ? aVar : new H.a(aVar5, aVar7, aVar8, aVarCreatorVisibility, aVarFieldVisibility);
    }

    @Override // J6.AbstractC0891a
    public final Object b0(C1042d c1042d) {
        K6.i iVar = (K6.i) c1042d.f8217j.get(K6.i.class);
        if (iVar == null) {
            return null;
        }
        return iVar.value();
    }

    @Override // J6.AbstractC0891a
    public final Object c(AbstractC1040b abstractC1040b) {
        Class<? extends J6.j> clsContentUsing;
        K6.c cVar = (K6.c) abstractC1040b.c(K6.c.class);
        if (cVar == null || (clsContentUsing = cVar.contentUsing()) == j.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // J6.AbstractC0891a
    public final Class<?>[] c0(AbstractC1040b abstractC1040b) {
        InterfaceC3668I interfaceC3668I = (InterfaceC3668I) abstractC1040b.c(InterfaceC3668I.class);
        if (interfaceC3668I == null) {
            return null;
        }
        return interfaceC3668I.value();
    }

    @Override // J6.AbstractC0891a
    public final Object d(AbstractC1040b abstractC1040b) {
        Class<? extends J6.n> clsContentUsing;
        K6.f fVar = (K6.f) abstractC1040b.c(K6.f.class);
        if (fVar == null || (clsContentUsing = fVar.contentUsing()) == n.a.class) {
            return null;
        }
        return clsContentUsing;
    }

    @Override // J6.AbstractC0891a
    public final InterfaceC3684h.a e(L6.n<?> nVar, AbstractC1040b abstractC1040b) {
        Q6.c cVar;
        Boolean boolC;
        InterfaceC3684h interfaceC3684h = (InterfaceC3684h) abstractC1040b.c(InterfaceC3684h.class);
        if (interfaceC3684h != null) {
            return interfaceC3684h.mode();
        }
        if (this.b && nVar.k(J6.p.INFER_CREATOR_FROM_CONSTRUCTOR_PROPERTIES) && (abstractC1040b instanceof C1044f) && (cVar = e) != null && (boolC = cVar.c(abstractC1040b)) != null && boolC.booleanValue()) {
            return InterfaceC3684h.a.f30269c;
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final Boolean e0(j jVar) {
        InterfaceC3680d interfaceC3680d = (InterfaceC3680d) jVar.c(InterfaceC3680d.class);
        if (interfaceC3680d == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC3680d.enabled());
    }

    @Override // J6.AbstractC0891a
    @Deprecated
    public final InterfaceC3684h.a f(AbstractC1040b abstractC1040b) {
        InterfaceC3684h interfaceC3684h = (InterfaceC3684h) abstractC1040b.c(InterfaceC3684h.class);
        if (interfaceC3684h == null) {
            return null;
        }
        return interfaceC3684h.mode();
    }

    @Override // J6.AbstractC0891a
    @Deprecated
    public final boolean f0(k kVar) {
        return kVar.l(InterfaceC3680d.class);
    }

    @Override // J6.AbstractC0891a
    public final Enum<?> g(Class<Enum<?>> cls) {
        Annotation[] annotationArr = b7.i.f11433a;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && field.getAnnotation(InterfaceC3685i.class) != null) {
                String name = field.getName();
                for (Enum<?> r72 : cls.getEnumConstants()) {
                    if (name.equals(r72.name())) {
                        return r72;
                    }
                }
            }
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final Boolean g0(j jVar) {
        InterfaceC3681e interfaceC3681e = (InterfaceC3681e) jVar.c(InterfaceC3681e.class);
        if (interfaceC3681e == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC3681e.enabled());
    }

    @Override // J6.AbstractC0891a
    public final Object h(j jVar) {
        Class clsT0;
        K6.c cVar = (K6.c) jVar.c(K6.c.class);
        if (cVar == null || (clsT0 = t0(cVar.contentConverter())) == null || clsT0 == k.a.class) {
            return null;
        }
        return clsT0;
    }

    @Override // J6.AbstractC0891a
    public final Boolean h0(L6.n nVar, j jVar) {
        InterfaceC3696t interfaceC3696t = (InterfaceC3696t) jVar.c(InterfaceC3696t.class);
        if (interfaceC3696t == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC3696t.value());
    }

    @Override // J6.AbstractC0891a
    public final Object i(AbstractC1040b abstractC1040b) {
        Class clsT0;
        K6.c cVar = (K6.c) abstractC1040b.c(K6.c.class);
        if (cVar == null || (clsT0 = t0(cVar.converter())) == null || clsT0 == k.a.class) {
            return null;
        }
        return clsT0;
    }

    @Override // J6.AbstractC0891a
    public final Boolean i0(j jVar) {
        InterfaceC3667H interfaceC3667H = (InterfaceC3667H) jVar.c(InterfaceC3667H.class);
        if (interfaceC3667H == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC3667H.value());
    }

    @Override // J6.AbstractC0891a
    public final Object j(AbstractC1040b abstractC1040b) {
        Class<? extends J6.j> clsUsing;
        K6.c cVar = (K6.c) abstractC1040b.c(K6.c.class);
        if (cVar == null || (clsUsing = cVar.using()) == j.a.class) {
            return null;
        }
        return clsUsing;
    }

    @Override // J6.AbstractC0891a
    @Deprecated
    public final boolean j0(k kVar) {
        InterfaceC3667H interfaceC3667H = (InterfaceC3667H) kVar.c(InterfaceC3667H.class);
        return interfaceC3667H != null && interfaceC3667H.value();
    }

    @Override // J6.AbstractC0891a
    public final void k(Class<?> cls, Enum<?>[] enumArr, String[][] strArr) {
        InterfaceC3679c interfaceC3679c;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (interfaceC3679c = (InterfaceC3679c) field.getAnnotation(InterfaceC3679c.class)) != null) {
                String[] strArrValue = interfaceC3679c.value();
                if (strArrValue.length != 0) {
                    String name = field.getName();
                    int length = enumArr.length;
                    for (int i10 = 0; i10 < length; i10++) {
                        if (name.equals(enumArr[i10].name())) {
                            strArr[i10] = strArrValue;
                        }
                    }
                }
            }
        }
    }

    @Override // J6.AbstractC0891a
    @Deprecated
    public final boolean k0(AbstractC1040b abstractC1040b) {
        Q6.c cVar;
        Boolean boolC;
        InterfaceC3684h interfaceC3684h = (InterfaceC3684h) abstractC1040b.c(InterfaceC3684h.class);
        if (interfaceC3684h != null) {
            return interfaceC3684h.mode() != InterfaceC3684h.a.d;
        }
        if (!this.b || !(abstractC1040b instanceof C1044f) || (cVar = e) == null || (boolC = cVar.c(abstractC1040b)) == null) {
            return false;
        }
        return boolC.booleanValue();
    }

    @Override // J6.AbstractC0891a
    public final String[] l(Class<?> cls, Enum<?>[] enumArr, String[] strArr) {
        y6.w wVar;
        HashMap map = null;
        for (Field field : cls.getDeclaredFields()) {
            if (field.isEnumConstant() && (wVar = (y6.w) field.getAnnotation(y6.w.class)) != null) {
                String strValue = wVar.value();
                if (!strValue.isEmpty()) {
                    if (map == null) {
                        map = new HashMap();
                    }
                    map.put(field.getName(), strValue);
                }
            }
        }
        if (map != null) {
            int length = enumArr.length;
            for (int i10 = 0; i10 < length; i10++) {
                String str = (String) map.get(enumArr[i10].name());
                if (str != null) {
                    strArr[i10] = str;
                }
            }
        }
        return strArr;
    }

    @Override // J6.AbstractC0891a
    public final boolean l0(j jVar) {
        Boolean boolB;
        InterfaceC3691o interfaceC3691o = (InterfaceC3691o) jVar.c(InterfaceC3691o.class);
        if (interfaceC3691o != null) {
            return interfaceC3691o.value();
        }
        Q6.c cVar = e;
        if (cVar == null || (boolB = cVar.b(jVar)) == null) {
            return false;
        }
        return boolB.booleanValue();
    }

    @Override // J6.AbstractC0891a
    public final Object m(AbstractC1040b abstractC1040b) {
        InterfaceC3686j interfaceC3686j = (InterfaceC3686j) abstractC1040b.c(InterfaceC3686j.class);
        if (interfaceC3686j == null) {
            return null;
        }
        String strValue = interfaceC3686j.value();
        if (strValue.isEmpty()) {
            return null;
        }
        return strValue;
    }

    @Override // J6.AbstractC0891a
    public final Boolean m0(j jVar) {
        y6.w wVar = (y6.w) jVar.c(y6.w.class);
        if (wVar != null) {
            return Boolean.valueOf(wVar.required());
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final InterfaceC3687k.d n(AbstractC1040b abstractC1040b) {
        InterfaceC3687k interfaceC3687k = (InterfaceC3687k) abstractC1040b.c(InterfaceC3687k.class);
        if (interfaceC3687k == null) {
            return null;
        }
        String strPattern = interfaceC3687k.pattern();
        InterfaceC3687k.c cVarShape = interfaceC3687k.shape();
        String strLocale = interfaceC3687k.locale();
        String strTimezone = interfaceC3687k.timezone();
        InterfaceC3687k.a[] aVarArrWith = interfaceC3687k.with();
        InterfaceC3687k.a[] aVarArrWithout = interfaceC3687k.without();
        int iOrdinal = 0;
        for (InterfaceC3687k.a aVar : aVarArrWith) {
            iOrdinal |= 1 << aVar.ordinal();
        }
        int iOrdinal2 = 0;
        for (InterfaceC3687k.a aVar2 : aVarArrWithout) {
            iOrdinal2 |= 1 << aVar2.ordinal();
        }
        return new InterfaceC3687k.d(strPattern, cVarShape, strLocale, strTimezone, new InterfaceC3687k.b(iOrdinal, iOrdinal2), interfaceC3687k.lenient().a());
    }

    @Override // J6.AbstractC0891a
    public final boolean n0(Annotation annotation) {
        Class<? extends Annotation> clsAnnotationType = annotation.annotationType();
        b7.o<Class<?>, Boolean> oVar = this.f8259a;
        Boolean boolValueOf = oVar.f11446a.get(clsAnnotationType);
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(clsAnnotationType.getAnnotation(InterfaceC3677a.class) != null);
            oVar.f11446a.g(clsAnnotationType, boolValueOf, true);
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0016  */
    @Override // J6.AbstractC0891a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String o(j jVar) {
        J6.x xVarA;
        Q6.c cVar;
        if (jVar instanceof n) {
            n nVar = (n) jVar;
            if (nVar.f8236c == null || (cVar = e) == null || (xVarA = cVar.a(nVar)) == null) {
                xVarA = null;
            }
        }
        if (xVarA == null) {
            return null;
        }
        return xVarA.f4041a;
    }

    @Override // J6.AbstractC0891a
    public final Boolean o0(C1042d c1042d) {
        InterfaceC3693q interfaceC3693q = (InterfaceC3693q) c1042d.f8217j.get(InterfaceC3693q.class);
        if (interfaceC3693q == null) {
            return null;
        }
        return Boolean.valueOf(interfaceC3693q.value());
    }

    @Override // J6.AbstractC0891a
    public final InterfaceC3678b.a p(j jVar) {
        String name;
        InterfaceC3678b interfaceC3678b = (InterfaceC3678b) jVar.c(InterfaceC3678b.class);
        if (interfaceC3678b == null) {
            return null;
        }
        String strValue = interfaceC3678b.value();
        Boolean boolA = interfaceC3678b.useInput().a();
        String str = "".equals(strValue) ? null : strValue;
        InterfaceC3678b.a aVar = (str == null && boolA == null) ? InterfaceC3678b.a.f30264c : new InterfaceC3678b.a(str, boolA);
        Object obj = aVar.f30265a;
        if (obj != null) {
            return aVar;
        }
        if (jVar instanceof k) {
            k kVar = (k) jVar;
            name = kVar.d.getParameterCount() == 0 ? jVar.e().getName() : kVar.u(0).getName();
        } else {
            name = jVar.e().getName();
        }
        return name.equals(obj) ? aVar : new InterfaceC3678b.a(name, aVar.b);
    }

    @Override // J6.AbstractC0891a
    public final Boolean p0(j jVar) {
        return Boolean.valueOf(jVar.l(InterfaceC3663D.class));
    }

    @Override // J6.AbstractC0891a
    @Deprecated
    public final Object q(j jVar) {
        InterfaceC3678b.a aVarP = p(jVar);
        if (aVarP == null) {
            return null;
        }
        return aVarP.f30265a;
    }

    @Override // J6.AbstractC0891a
    public final J6.i q0(L6.n<?> nVar, AbstractC1040b abstractC1040b, J6.i iVar) throws J6.k {
        a7.o oVar = nVar.b.f4760a;
        K6.c cVar = (K6.c) abstractC1040b.c(K6.c.class);
        Class<?> clsT0 = cVar == null ? null : t0(cVar.as());
        if (clsT0 != null && !iVar.u(clsT0) && !w0(iVar, clsT0)) {
            try {
                iVar = oVar.j(iVar, clsT0, false);
            } catch (IllegalArgumentException e2) {
                throw u0(e2, String.format("Failed to narrow type %s with annotation (value %s), from '%s': %s", iVar, clsT0.getName(), abstractC1040b.d(), e2.getMessage()));
            }
        }
        if (iVar.B()) {
            J6.i iVarO = iVar.o();
            Class<?> clsT02 = cVar == null ? null : t0(cVar.keyAs());
            if (clsT02 != null && !w0(iVarO, clsT02)) {
                try {
                    iVar = ((a7.g) iVar).R(oVar.j(iVarO, clsT02, false));
                } catch (IllegalArgumentException e4) {
                    throw u0(e4, String.format("Failed to narrow key type of %s with concrete-type annotation (value %s), from '%s': %s", iVar, clsT02.getName(), abstractC1040b.d(), e4.getMessage()));
                }
            }
        }
        J6.i iVarK = iVar.k();
        if (iVarK == null) {
            return iVar;
        }
        Class<?> clsT03 = cVar != null ? t0(cVar.contentAs()) : null;
        if (clsT03 == null || w0(iVarK, clsT03)) {
            return iVar;
        }
        try {
            return iVar.F(oVar.j(iVarK, clsT03, false));
        } catch (IllegalArgumentException e7) {
            throw u0(e7, String.format("Failed to narrow value type of %s with concrete-type annotation (value %s), from '%s': %s", iVar, clsT03.getName(), abstractC1040b.d(), e7.getMessage()));
        }
    }

    @Override // J6.AbstractC0891a
    public final Object r(AbstractC1040b abstractC1040b) {
        Class<? extends J6.o> clsKeyUsing;
        K6.c cVar = (K6.c) abstractC1040b.c(K6.c.class);
        if (cVar == null || (clsKeyUsing = cVar.keyUsing()) == o.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // J6.AbstractC0891a
    public final J6.i r0(L6.n<?> nVar, AbstractC1040b abstractC1040b, J6.i iVar) throws J6.k {
        J6.i iVarR;
        J6.i iVarR2;
        a7.o oVar = nVar.b.f4760a;
        K6.f fVar = (K6.f) abstractC1040b.c(K6.f.class);
        Class<?> clsT0 = fVar == null ? null : t0(fVar.as());
        if (clsT0 != null) {
            if (iVar.u(clsT0)) {
                iVar = iVar.R();
            } else {
                Class<?> cls = iVar.f3983a;
                try {
                    if (clsT0.isAssignableFrom(cls)) {
                        oVar.getClass();
                        iVar = a7.o.h(iVar, clsT0);
                    } else if (cls.isAssignableFrom(clsT0)) {
                        iVar = oVar.j(iVar, clsT0, false);
                    } else {
                        if (!x0(cls, clsT0)) {
                            throw new J6.k(null, String.format("Cannot refine serialization type %s into %s; types not related", iVar, clsT0.getName()));
                        }
                        iVar = iVar.R();
                    }
                } catch (IllegalArgumentException e2) {
                    throw u0(e2, String.format("Failed to widen type %s with annotation (value %s), from '%s': %s", iVar, clsT0.getName(), abstractC1040b.d(), e2.getMessage()));
                }
            }
        }
        if (iVar.B()) {
            J6.i iVarO = iVar.o();
            Class<?> clsT02 = fVar == null ? null : t0(fVar.keyAs());
            if (clsT02 != null) {
                if (iVarO.u(clsT02)) {
                    iVarR2 = iVarO.R();
                } else {
                    Class<?> cls2 = iVarO.f3983a;
                    try {
                        if (clsT02.isAssignableFrom(cls2)) {
                            oVar.getClass();
                            iVarR2 = a7.o.h(iVarO, clsT02);
                        } else if (cls2.isAssignableFrom(clsT02)) {
                            iVarR2 = oVar.j(iVarO, clsT02, false);
                        } else {
                            if (!x0(cls2, clsT02)) {
                                throw new J6.k(null, String.format("Cannot refine serialization key type %s into %s; types not related", iVarO, clsT02.getName()));
                            }
                            iVarR2 = iVarO.R();
                        }
                    } catch (IllegalArgumentException e4) {
                        throw u0(e4, String.format("Failed to widen key type of %s with concrete-type annotation (value %s), from '%s': %s", iVar, clsT02.getName(), abstractC1040b.d(), e4.getMessage()));
                    }
                }
                iVar = ((a7.g) iVar).R(iVarR2);
            }
        }
        J6.i iVarK = iVar.k();
        if (iVarK == null) {
            return iVar;
        }
        Class<?> clsT03 = fVar == null ? null : t0(fVar.contentAs());
        if (clsT03 == null) {
            return iVar;
        }
        if (iVarK.u(clsT03)) {
            iVarR = iVarK.R();
        } else {
            Class<?> cls3 = iVarK.f3983a;
            try {
                if (clsT03.isAssignableFrom(cls3)) {
                    oVar.getClass();
                    iVarR = a7.o.h(iVarK, clsT03);
                } else if (cls3.isAssignableFrom(clsT03)) {
                    iVarR = oVar.j(iVarK, clsT03, false);
                } else {
                    if (!x0(cls3, clsT03)) {
                        throw new J6.k(null, String.format("Cannot refine serialization content type %s into %s; types not related", iVarK, clsT03.getName()));
                    }
                    iVarR = iVarK.R();
                }
            } catch (IllegalArgumentException e7) {
                throw u0(e7, String.format("Internal error: failed to refine value type of %s with concrete-type annotation (value %s), from '%s': %s", iVar, clsT03.getName(), abstractC1040b.d(), e7.getMessage()));
            }
        }
        return iVar.F(iVarR);
    }

    @Override // J6.AbstractC0891a
    public final Object s(AbstractC1040b abstractC1040b) {
        Class<? extends J6.n> clsKeyUsing;
        K6.f fVar = (K6.f) abstractC1040b.c(K6.f.class);
        if (fVar == null || (clsKeyUsing = fVar.keyUsing()) == n.a.class) {
            return null;
        }
        return clsKeyUsing;
    }

    @Override // J6.AbstractC0891a
    public final k s0(L6.n<?> nVar, k kVar, k kVar2) {
        Class<?> clsU = kVar.u(0);
        Class<?> clsU2 = kVar2.u(0);
        if (clsU.isPrimitive()) {
            if (clsU2.isPrimitive()) {
                return null;
            }
            return kVar;
        }
        if (clsU2.isPrimitive()) {
            return kVar2;
        }
        if (clsU == String.class) {
            if (clsU2 != String.class) {
                return kVar;
            }
        } else if (clsU2 == String.class) {
            return kVar2;
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final Boolean t(j jVar) {
        y6.v vVar = (y6.v) jVar.c(y6.v.class);
        if (vVar == null) {
            return null;
        }
        return vVar.value().a();
    }

    @Override // J6.AbstractC0891a
    public final J6.x u(j jVar) {
        boolean z4;
        InterfaceC3661B interfaceC3661B = (InterfaceC3661B) jVar.c(InterfaceC3661B.class);
        if (interfaceC3661B != null) {
            String strValue = interfaceC3661B.value();
            if (!strValue.isEmpty()) {
                return J6.x.a(strValue);
            }
            z4 = true;
        } else {
            z4 = false;
        }
        y6.w wVar = (y6.w) jVar.c(y6.w.class);
        if (wVar != null) {
            String strNamespace = wVar.namespace();
            return J6.x.b(wVar.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z4 || jVar.m(d)) {
            return J6.x.d;
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final J6.x v(j jVar) {
        boolean z4;
        InterfaceC3688l interfaceC3688l = (InterfaceC3688l) jVar.c(InterfaceC3688l.class);
        if (interfaceC3688l != null) {
            String strValue = interfaceC3688l.value();
            if (!strValue.isEmpty()) {
                return J6.x.a(strValue);
            }
            z4 = true;
        } else {
            z4 = false;
        }
        y6.w wVar = (y6.w) jVar.c(y6.w.class);
        if (wVar != null) {
            String strNamespace = wVar.namespace();
            return J6.x.b(wVar.value(), (strNamespace == null || !strNamespace.isEmpty()) ? strNamespace : null);
        }
        if (z4 || jVar.m(f8258c)) {
            return J6.x.d;
        }
        return null;
    }

    @Override // J6.AbstractC0891a
    public final Object w(C1042d c1042d) {
        K6.d dVar = (K6.d) c1042d.f8217j.get(K6.d.class);
        if (dVar == null) {
            return null;
        }
        return dVar.value();
    }

    @Override // J6.AbstractC0891a
    public final Object x(j jVar) {
        Class<? extends J6.n> clsNullsUsing;
        K6.f fVar = (K6.f) jVar.c(K6.f.class);
        if (fVar == null || (clsNullsUsing = fVar.nullsUsing()) == n.a.class) {
            return null;
        }
        return clsNullsUsing;
    }

    @Override // J6.AbstractC0891a
    public final B y(AbstractC1040b abstractC1040b) {
        InterfaceC3689m interfaceC3689m = (InterfaceC3689m) abstractC1040b.c(InterfaceC3689m.class);
        if (interfaceC3689m == null || interfaceC3689m.generator() == AbstractC3671L.class) {
            return null;
        }
        return new B(J6.x.a(interfaceC3689m.property()), interfaceC3689m.scope(), interfaceC3689m.generator(), false, interfaceC3689m.resolver());
    }

    @Override // J6.AbstractC0891a
    public final B z(AbstractC1040b abstractC1040b, B b) {
        InterfaceC3690n interfaceC3690n = (InterfaceC3690n) abstractC1040b.c(InterfaceC3690n.class);
        if (interfaceC3690n == null) {
            return b;
        }
        if (b == null) {
            b = B.f8166f;
        }
        boolean zAlwaysAsId = interfaceC3690n.alwaysAsId();
        if (b.e == zAlwaysAsId) {
            return b;
        }
        return new B(b.f8167a, b.d, b.b, zAlwaysAsId, b.f8168c);
    }
}
