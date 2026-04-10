package J6;

import A.N;
import A.N2;
import A.P;
import A.Q;
import L6.i;
import b7.C;
import b7.C1358d;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.text.DateFormat;
import java.text.ParseException;
import java.util.Date;
import y6.AbstractC3670K;
import y6.InterfaceC3673N;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class g extends d implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M6.n f3949a;
    public final M6.f b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final f f3950c;
    public final int d;
    public final I6.i<EnumC3755p> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final transient AbstractC3748i f3951f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public transient C1358d f3952g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient b7.w f3953h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient DateFormat f3954i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient i.a f3955j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public K.a f3956k;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public g(M6.f fVar) {
        if (fVar == null) {
            throw new NullPointerException("Cannot pass null DeserializerFactory");
        }
        this.b = fVar;
        this.f3949a = new M6.n();
        this.d = 0;
        this.e = null;
        this.f3950c = null;
        this.f3955j = null;
    }

    public static P6.f Y(AbstractC3748i abstractC3748i, EnumC3751l enumC3751l, String str) {
        return new P6.f((Closeable) abstractC3748i, d.a("Unexpected token (" + abstractC3748i.e() + "), expected " + enumC3751l, str));
    }

    public final void A(i iVar, AbstractC3748i abstractC3748i) throws IOException {
        B(iVar, abstractC3748i.e(), abstractC3748i, null, new Object[0]);
        throw null;
    }

    public final void B(i iVar, EnumC3751l enumC3751l, AbstractC3748i abstractC3748i, String str, Object... objArr) throws IOException {
        String str2;
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
            iVar.getClass();
        }
        if (str == null) {
            String strR = b7.i.r(iVar);
            if (enumC3751l == null) {
                str = N2.g("Unexpected end-of-input when trying read value of type ", strR);
            } else {
                switch (enumC3751l.ordinal()) {
                    case 1:
                    case 2:
                    case 5:
                        str2 = "Object value";
                        break;
                    case 3:
                    case 4:
                        str2 = "Array value";
                        break;
                    case 6:
                        str2 = "Embedded Object";
                        break;
                    case 7:
                        str2 = "String value";
                        break;
                    case 8:
                        str2 = "Integer value";
                        break;
                    case 9:
                        str2 = "Floating-point value";
                        break;
                    case 10:
                    case 11:
                        str2 = "Boolean value";
                        break;
                    case 12:
                        str2 = "Null value";
                        break;
                    default:
                        str2 = "[Unavailable value]";
                        break;
                }
                StringBuilder sbG = P.g("Cannot deserialize value of type ", strR, " from ", str2, " (token `JsonToken.");
                sbG.append(enumC3751l);
                sbG.append("`)");
                str = sbG.toString();
            }
        }
        if (enumC3751l != null && enumC3751l.f30636h) {
            abstractC3748i.C();
        }
        throw new P6.f(this.f3951f, str);
    }

    public final void C(Class cls, AbstractC3748i abstractC3748i) throws IOException {
        B(k(cls), abstractC3748i.e(), abstractC3748i, null, new Object[0]);
        throw null;
    }

    public final void D(i iVar, String str, String str2) throws IOException {
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        if (K(h.FAIL_ON_INVALID_SUBTYPE)) {
            throw J(iVar, str, str2);
        }
    }

    public final void E(Class cls, String str, String str2, Object... objArr) throws IOException {
        if (objArr.length > 0) {
            str2 = String.format(str2, objArr);
        }
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        StringBuilder sbG = P.g("Cannot deserialize Map key of type ", b7.i.z(cls), " from String ", d.b(str), ": ");
        sbG.append(str2);
        throw new P6.c(this.f3951f, sbG.toString(), str);
    }

    public final void F(Class cls, Number number, String str, Object... objArr) throws IOException {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        StringBuilder sbG = P.g("Cannot deserialize value of type ", b7.i.z(cls), " from number ", String.valueOf(number), ": ");
        sbG.append(str);
        throw new P6.c(this.f3951f, sbG.toString(), number);
    }

    public final void G(Class cls, String str, String str2, Object... objArr) throws IOException {
        if (objArr.length > 0) {
            str2 = String.format(str2, objArr);
        }
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        throw X(cls, str, str2);
    }

    public final boolean H(int i10) {
        return (this.d & i10) != 0;
    }

    public final P6.i I(Class cls, Throwable th2) {
        String strI;
        if (th2 == null) {
            strI = "N/A";
        } else {
            strI = b7.i.i(th2);
            if (strI == null) {
                strI = b7.i.z(th2.getClass());
            }
        }
        String strG = N.g("Cannot construct instance of ", b7.i.z(cls), ", problem: ", strI);
        k(cls);
        return new P6.i(this.f3951f, strG, th2);
    }

    public final P6.e J(i iVar, String str, String str2) {
        return new P6.e(this.f3951f, d.a(N.g("Could not resolve type id '", str, "' as a subtype of ", b7.i.r(iVar)), str2));
    }

    public final boolean K(h hVar) {
        return (this.d & hVar.b) != 0;
    }

    public final boolean L(EnumC3755p enumC3755p) {
        I6.i<EnumC3755p> iVar = this.e;
        iVar.getClass();
        return (iVar.f3714a & enumC3755p.a()) != 0;
    }

    public abstract o M(Object obj) throws k;

    public final b7.w N() {
        b7.w wVar = this.f3953h;
        if (wVar == null) {
            return new b7.w();
        }
        this.f3953h = null;
        return wVar;
    }

    public final Date O(String str) throws IllegalArgumentException {
        try {
            DateFormat dateFormat = this.f3954i;
            if (dateFormat == null) {
                dateFormat = (DateFormat) this.f3950c.b.e.clone();
                this.f3954i = dateFormat;
            }
            return dateFormat.parse(str);
        } catch (ParseException e) {
            throw new IllegalArgumentException(N.g("Failed to parse Date value '", str, "': ", b7.i.i(e)));
        }
    }

    public final Object P(Class cls, AbstractC3748i abstractC3748i) throws IOException {
        i iVarK = e().k(cls);
        j<Object> jVarT = t(iVarK);
        if (jVarT != null) {
            return jVarT.e(abstractC3748i, this);
        }
        i("Could not find JsonDeserializer for type " + b7.i.r(iVarK));
        throw null;
    }

    public final void Q(R6.q qVar, R6.s sVar, String str, Object... objArr) throws k {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        Annotation[] annotationArr = b7.i.f11433a;
        StringBuilder sbG = P.g("Invalid definition for property ", b7.i.c(sVar.getName()), " (of type ", b7.i.z(qVar.f3941a.f3983a), "): ");
        sbG.append(str);
        throw new P6.b(this.f3951f, sbG.toString());
    }

    public final void R(AbstractC0892b abstractC0892b, String str, Object... objArr) throws k {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        throw new P6.b(this.f3951f, N.g("Invalid type definition for type ", b7.i.z(abstractC0892b.f3941a.f3983a), ": ", str));
    }

    public final void S(InterfaceC0893c interfaceC0893c, String str, Object... objArr) throws k {
        R6.j jVarA;
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        if (interfaceC0893c != null) {
            interfaceC0893c.getType();
        }
        P6.f fVar = new P6.f(this.f3951f, str);
        if (interfaceC0893c == null || (jVarA = interfaceC0893c.a()) == null) {
            throw fVar;
        }
        fVar.e(jVarA.h(), interfaceC0893c.getName());
        throw fVar;
    }

    public final void T(j jVar, String str, Object... objArr) throws k {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        jVar.l();
        throw new P6.f((Closeable) this.f3951f, str);
    }

    public final void U(j<?> jVar, EnumC3751l enumC3751l, String str, Object... objArr) throws k {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        jVar.l();
        throw Y(this.f3951f, enumC3751l, str);
    }

    public final void V(EnumC3751l enumC3751l, String str, Object... objArr) throws k {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        AbstractC3748i abstractC3748i = this.f3951f;
        throw new P6.f(abstractC3748i, d.a("Unexpected token (" + abstractC3748i.e() + "), expected " + enumC3751l, str));
    }

    public final void W(b7.w wVar) {
        b7.w wVar2 = this.f3953h;
        if (wVar2 != null) {
            Object[] objArr = wVar.d;
            int length = objArr == null ? 0 : objArr.length;
            Object[] objArr2 = wVar2.d;
            if (length < (objArr2 != null ? objArr2.length : 0)) {
                return;
            }
        }
        this.f3953h = wVar;
    }

    public final P6.c X(Class cls, String str, String str2) {
        StringBuilder sbG = P.g("Cannot deserialize value of type ", b7.i.z(cls), " from String ", d.b(str), ": ");
        sbG.append(str2);
        return new P6.c(this.f3951f, sbG.toString(), str);
    }

    @Override // J6.d
    public final L6.n d() {
        return this.f3950c;
    }

    @Override // J6.d
    public final a7.o e() {
        return this.f3950c.b.f4760a;
    }

    @Override // J6.d
    public final Object i(String str) throws k {
        throw new P6.b(this.f3951f, str);
    }

    public final b7.C j(AbstractC3748i abstractC3748i) {
        b7.C c6 = new b7.C();
        c6.f11404n = false;
        c6.b = abstractC3748i.k();
        c6.f11395c = abstractC3748i.z();
        c6.d = b7.C.f11394p;
        c6.f11405o = new F6.f(0, null, null);
        C.b bVar = new C.b();
        c6.f11400j = bVar;
        c6.f11399i = bVar;
        c6.f11401k = 0;
        c6.e = abstractC3748i.b();
        boolean zA = abstractC3748i.a();
        c6.f11396f = zA;
        c6.f11397g = c6.e || zA;
        c6.f11398h = K(h.USE_BIG_DECIMAL_FOR_FLOATS);
        return c6;
    }

    public final i k(Class<?> cls) {
        if (cls == null) {
            return null;
        }
        return this.f3950c.c(cls);
    }

    public abstract j l(Object obj) throws k;

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0031, code lost:
    
        if (r6.r(J6.h.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT) != false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        if (r6.r(J6.h.ACCEPT_FLOAT_AS_INT) != false) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0081, code lost:
    
        if (r7 == a7.f.f10725m) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:?, code lost:
    
        return r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final L6.b m(a7.f fVar, Class<?> cls, L6.d dVar) {
        boolean z4;
        f fVar2 = this.f3950c;
        L6.c cVar = fVar2.f3947m;
        cVar.getClass();
        L6.b bVar = cVar.b.f4797a[dVar.ordinal()];
        if (bVar != null) {
            return bVar;
        }
        int iOrdinal = dVar.ordinal();
        L6.b bVar2 = L6.b.f4765c;
        L6.b bVar3 = L6.b.b;
        L6.b bVar4 = L6.b.f4764a;
        a7.f fVar3 = a7.f.f10718f;
        if (iOrdinal == 2) {
            if (fVar != a7.f.f10721i || !fVar2.r(h.FAIL_ON_NUMBERS_FOR_ENUMS)) {
                a7.f fVar4 = a7.f.f10719g;
                if (fVar != fVar4) {
                }
                if (z4) {
                }
                if (dVar != L6.d.f4769f) {
                }
            }
            return bVar4;
        }
        if (iOrdinal != 3) {
            if (iOrdinal == 7) {
            }
            a7.f fVar42 = a7.f.f10719g;
            z4 = fVar != fVar42 || fVar == fVar3 || fVar == a7.f.f10720h || fVar == a7.f.f10724l;
            if (z4 || fVar2.k(p.ALLOW_COERCION_OF_SCALARS) || (fVar == fVar42 && dVar == L6.d.f4767a)) {
                if (dVar != L6.d.f4769f) {
                    return cVar.f4766a;
                }
                if (!z4 && !fVar2.r(h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
                }
                return bVar2;
            }
            return bVar4;
        }
        if (fVar == fVar3) {
        }
        a7.f fVar422 = a7.f.f10719g;
        if (fVar != fVar422) {
        }
        if (z4) {
        }
        if (dVar != L6.d.f4769f) {
        }
    }

    public final L6.b n(a7.f fVar, Class cls) {
        L6.b bVar = L6.b.f4764a;
        f fVar2 = this.f3950c;
        L6.c cVar = fVar2.f3947m;
        cVar.getClass();
        L6.p pVar = cVar.b;
        pVar.getClass();
        L6.b bVar2 = pVar.f4797a[9];
        if (Boolean.FALSE.equals(null)) {
            return bVar;
        }
        if (bVar2 == null) {
            boolean z4 = fVar == a7.f.f10719g || fVar == a7.f.f10718f || fVar == a7.f.f10720h || fVar == a7.f.f10724l;
            bVar2 = L6.b.f4765c;
            if (!z4 && !fVar2.r(h.ACCEPT_EMPTY_STRING_AS_NULL_OBJECT)) {
                return bVar;
            }
        }
        return bVar2;
    }

    public final j<Object> o(i iVar, InterfaceC0893c interfaceC0893c) throws k {
        return z(this.f3949a.f(this, this.b, iVar), interfaceC0893c, iVar);
    }

    public final Object p(Object obj) throws k {
        Annotation[] annotationArr = b7.i.f11433a;
        h(obj == null ? null : obj.getClass(), String.format("No 'injectableValues' configured, cannot inject value with id [%s]", obj));
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r1v3, resolved type: J6.o */
    /* JADX WARN: Multi-variable type inference failed */
    public final o q(i iVar, InterfaceC0893c interfaceC0893c) throws k {
        try {
            M6.n nVar = this.f3949a;
            M6.f fVar = this.b;
            nVar.getClass();
            o oVarE = M6.n.e(this, fVar, iVar);
            return oVarE instanceof M6.j ? ((M6.j) oVarE).a() : oVarE;
        } catch (IllegalArgumentException e) {
            this.i(b7.i.i(e));
            throw null;
        }
    }

    public final j<Object> r(i iVar) throws k {
        return this.f3949a.f(this, this.b, iVar);
    }

    public abstract N6.z s(Object obj, AbstractC3670K<?> abstractC3670K, InterfaceC3673N interfaceC3673N);

    public final j<Object> t(i iVar) throws k {
        M6.n nVar = this.f3949a;
        M6.f fVar = this.b;
        j<?> jVarZ = z(nVar.f(this, fVar, iVar), null, iVar);
        U6.e eVarM = fVar.m(this.f3950c, iVar);
        return eVarM != null ? new N6.B(eVarM.f(null), jVarZ) : jVarZ;
    }

    public final C1358d u() {
        if (this.f3952g == null) {
            C1358d c1358d = new C1358d();
            c1358d.f11426a = null;
            c1358d.b = null;
            c1358d.f11427c = null;
            c1358d.d = null;
            c1358d.e = null;
            c1358d.f11428f = null;
            c1358d.f11429g = null;
            this.f3952g = c1358d;
        }
        return this.f3952g;
    }

    public final void v(j<?> jVar) throws k {
        if (this.f3950c.k(p.IGNORE_MERGE_FOR_UNMERGEABLE)) {
            return;
        }
        throw new P6.b(this.f3951f, Q.e("Invalid configuration: values of type ", b7.i.r(k(jVar.l())), " cannot be merged"));
    }

    public final void w(Class cls, Throwable th2) throws IOException {
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        b7.i.D(th2);
        if (!K(h.WRAP_EXCEPTIONS)) {
            b7.i.E(th2);
        }
        throw I(cls, th2);
    }

    public final Object x(Class cls, M6.x xVar, String str, Object... objArr) throws IOException {
        if (objArr.length > 0) {
            str = String.format(str, objArr);
        }
        this.f3950c.getClass();
        for (K.a aVar = null; aVar != null; aVar = (K.a) aVar.b) {
            ((M6.m) aVar.f4176a).getClass();
        }
        if (xVar == null) {
            h(cls, N.g("Cannot construct instance of ", b7.i.z(cls), ": ", str));
            throw null;
        }
        if (xVar.l()) {
            throw new P6.f((Closeable) this.f3951f, N.g("Cannot construct instance of ", b7.i.z(cls), " (although at least one Creator exists): ", str));
        }
        h(cls, N.g("Cannot construct instance of ", b7.i.z(cls), " (no Creators, like default constructor, exist): ", str));
        throw null;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: J6.j<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public final j<?> y(j<?> jVar, InterfaceC0893c interfaceC0893c, i iVar) throws k {
        boolean z4 = jVar instanceof M6.i;
        j<?> jVar2 = jVar;
        if (z4) {
            this.f3956k = new K.a(iVar, this.f3956k);
            try {
                j<?> jVarA = ((M6.i) jVar).a(this, interfaceC0893c);
            } finally {
                this.f3956k = (K.a) this.f3956k.b;
            }
        }
        return jVar2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: J6.j<?> */
    /* JADX WARN: Multi-variable type inference failed */
    public final j<?> z(j<?> jVar, InterfaceC0893c interfaceC0893c, i iVar) throws k {
        boolean z4 = jVar instanceof M6.i;
        j<?> jVar2 = jVar;
        if (z4) {
            this.f3956k = new K.a(iVar, this.f3956k);
            try {
                j<?> jVarA = ((M6.i) jVar).a(this, interfaceC0893c);
            } finally {
                this.f3956k = (K.a) this.f3956k.b;
            }
        }
        return jVar2;
    }

    public g(g gVar, M6.f fVar) {
        this.f3949a = gVar.f3949a;
        this.b = fVar;
        this.f3950c = gVar.f3950c;
        this.d = gVar.d;
        this.e = gVar.e;
        this.f3951f = gVar.f3951f;
        this.f3955j = gVar.f3955j;
    }

    public g(g gVar, f fVar, AbstractC3748i abstractC3748i) {
        this.f3949a = gVar.f3949a;
        this.b = gVar.b;
        this.e = abstractC3748i == null ? null : abstractC3748i.A();
        this.f3950c = fVar;
        this.d = fVar.f3948n;
        this.f3951f = abstractC3748i;
        this.f3955j = fVar.e;
    }

    public g(g gVar, f fVar) {
        this.f3949a = gVar.f3949a;
        this.b = gVar.b;
        this.e = null;
        this.f3950c = fVar;
        this.d = fVar.f3948n;
        this.f3951f = null;
        this.f3955j = null;
    }
}
