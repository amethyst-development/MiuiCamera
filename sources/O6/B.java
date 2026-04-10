package O6;

import A.N2;
import A.Q;
import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import b7.EnumC1355a;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.io.IOException;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import java.util.Map;
import y6.EnumC3669J;
import y6.InterfaceC3687k;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3755p;
import z6.EnumC3756q;

/* JADX INFO: loaded from: classes2.dex */
public abstract class B<T> extends J6.j<T> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f6033c = J6.h.USE_BIG_INTEGER_FOR_INTS.b | J6.h.USE_LONG_FOR_INTS.b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f6034a;
    public final J6.i b;

    static {
        int i10 = J6.h.UNWRAP_SINGLE_VALUE_ARRAYS.b;
        int i11 = J6.h.ACCEPT_EMPTY_ARRAY_AS_NULL_OBJECT.b;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public B(Class<?> cls) {
        this.f6034a = cls;
        this.b = null;
    }

    public static Number A(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return gVar.K(J6.h.USE_BIG_INTEGER_FOR_INTS) ? abstractC3748i.g() : gVar.K(J6.h.USE_LONG_FOR_INTS) ? Long.valueOf(abstractC3748i.u()) : abstractC3748i.w();
    }

    public static M6.r F(J6.g gVar, InterfaceC0893c interfaceC0893c, EnumC3669J enumC3669J, J6.j jVar) throws J6.k {
        if (enumC3669J == EnumC3669J.b) {
            if (interfaceC0893c == null) {
                return new N6.r(null, gVar.k(jVar == null ? Object.class : jVar.l()));
            }
            return new N6.r(interfaceC0893c.getFullName(), interfaceC0893c.getType());
        }
        if (enumC3669J != EnumC3669J.f30255c) {
            if (enumC3669J == EnumC3669J.f30254a) {
                return N6.q.b;
            }
            return null;
        }
        if (jVar == null) {
            return null;
        }
        if (jVar instanceof M6.d) {
            M6.d dVar = (M6.d) jVar;
            if (!dVar.f5123f.j()) {
                gVar.i(String.format("Cannot create empty instance of %s, no default Creator", interfaceC0893c == null ? dVar.d : interfaceC0893c.getType()));
                throw null;
            }
        }
        EnumC1355a enumC1355aI = jVar.i();
        EnumC1355a enumC1355a = EnumC1355a.f11422a;
        N6.q qVar = N6.q.f5661c;
        if (enumC1355aI == enumC1355a) {
            return qVar;
        }
        if (enumC1355aI != EnumC1355a.b) {
            return new N6.p(jVar);
        }
        Object objJ = jVar.j(gVar);
        return objJ == null ? qVar : new N6.q(objJ);
    }

    public static final boolean G(String str) {
        int length = str.length();
        for (int i10 = 0; i10 < length; i10++) {
            if (str.charAt(i10) > ' ') {
                return false;
            }
        }
        return true;
    }

    public static boolean H(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 'f') {
            return "false".equals(str);
        }
        if (cCharAt == 'F') {
            return "FALSE".equals(str) || "False".equals(str);
        }
        return false;
    }

    public static boolean I(String str) {
        return "-Infinity".equals(str) || "-INF".equals(str);
    }

    public static boolean J(String str) {
        return "Infinity".equals(str) || "INF".equals(str);
    }

    public static boolean K(String str) {
        char cCharAt = str.charAt(0);
        if (cCharAt == 't') {
            return com.xiaomi.onetrack.util.a.f20365i.equals(str);
        }
        if (cCharAt == 'T') {
            return "TRUE".equals(str) || "True".equals(str);
        }
        return false;
    }

    public static int R(J6.g gVar, String str) throws IOException {
        try {
            if (str.length() <= 9) {
                return C6.g.f(str);
            }
            long jH = C6.g.h(str);
            if (!(jH < -2147483648L || jH > 2147483647L)) {
                return (int) jH;
            }
            gVar.G(Integer.TYPE, str, "Overflow: numeric value (%s) out of range of int (%d -%d)", str, Integer.MIN_VALUE, Integer.MAX_VALUE);
            throw null;
        } catch (IllegalArgumentException unused) {
            gVar.G(Integer.TYPE, str, "not a valid `int` value", new Object[0]);
            throw null;
        }
    }

    public static M6.r c0(J6.g gVar, InterfaceC0893c interfaceC0893c, J6.j jVar) throws J6.k {
        EnumC3669J enumC3669J;
        if (interfaceC0893c != null) {
            enumC3669J = interfaceC0893c.getMetadata().f4039g;
        } else {
            gVar.f3950c.f4795g.getClass();
            enumC3669J = EnumC3669J.d;
        }
        if (enumC3669J == EnumC3669J.f30254a) {
            return N6.q.b;
        }
        if (enumC3669J != EnumC3669J.b) {
            M6.r rVarF = F(gVar, interfaceC0893c, enumC3669J, jVar);
            return rVarF != null ? rVarF : jVar;
        }
        if (interfaceC0893c != null) {
            return new N6.r(interfaceC0893c.getFullName(), interfaceC0893c.getType().k());
        }
        J6.i iVarK = gVar.k(jVar.l());
        if (iVarK.y()) {
            iVarK = iVarK.k();
        }
        return new N6.r(null, iVarK);
    }

    public static J6.j d0(J6.g gVar, InterfaceC0893c interfaceC0893c, J6.j jVar) throws J6.k {
        R6.j jVarA;
        Object objH;
        AbstractC0891a abstractC0891aD = gVar.f3950c.d();
        if (abstractC0891aD == null || interfaceC0893c == null || (jVarA = interfaceC0893c.a()) == null || (objH = abstractC0891aD.h(jVarA)) == null) {
            return jVar;
        }
        interfaceC0893c.a();
        b7.k kVarC = gVar.c(objH);
        gVar.e();
        J6.i inputType = kVarC.getInputType();
        if (jVar == null) {
            jVar = gVar.o(inputType, interfaceC0893c);
        }
        return new A(kVarC, inputType, jVar);
    }

    public static Boolean e0(J6.g gVar, InterfaceC0893c interfaceC0893c, Class cls, InterfaceC3687k.a aVar) {
        InterfaceC3687k.d dVarF0 = f0(gVar, interfaceC0893c, cls);
        if (dVarF0 != null) {
            return dVarF0.b(aVar);
        }
        return null;
    }

    public static InterfaceC3687k.d f0(J6.g gVar, InterfaceC0893c interfaceC0893c, Class cls) {
        return interfaceC0893c != null ? interfaceC0893c.c(gVar.f3950c, cls) : gVar.f3950c.f(cls);
    }

    public static Double r(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (I(str)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (J(str)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && "NaN".equals(str)) {
            return Double.valueOf(Double.NaN);
        }
        return null;
    }

    public static Float s(String str) {
        if (str.isEmpty()) {
            return null;
        }
        char cCharAt = str.charAt(0);
        if (cCharAt == '-') {
            if (I(str)) {
                return Float.valueOf(Float.NEGATIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'I') {
            if (J(str)) {
                return Float.valueOf(Float.POSITIVE_INFINITY);
            }
            return null;
        }
        if (cCharAt == 'N' && "NaN".equals(str)) {
            return Float.valueOf(Float.NaN);
        }
        return null;
    }

    public final String B() {
        String strM;
        J6.i iVarH0 = h0();
        boolean z4 = true;
        if (iVarH0 == null || iVarH0.f3983a.isPrimitive()) {
            Class<?> clsL = l();
            if (!clsL.isArray() && !Collection.class.isAssignableFrom(clsL) && !Map.class.isAssignableFrom(clsL)) {
                z4 = false;
            }
            strM = b7.i.m(clsL);
        } else {
            if (!iVarH0.y() && !iVarH0.c()) {
                z4 = false;
            }
            strM = b7.i.r(iVarH0);
        }
        return z4 ? N2.g("element of ", strM) : androidx.concurrent.futures.a.g(strM, " value");
    }

    public T C(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        L6.b bVarM = gVar.m(n(), l(), L6.d.e);
        boolean zK = gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zK || bVarM != L6.b.f4764a) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            EnumC3751l enumC3751l = EnumC3751l.END_ARRAY;
            if (enumC3751lY == enumC3751l) {
                int iOrdinal = bVarM.ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    return d(gVar);
                }
                if (iOrdinal == 3) {
                    return (T) j(gVar);
                }
            } else if (zK) {
                if (abstractC3748i.P(EnumC3751l.START_ARRAY)) {
                    k0(abstractC3748i, gVar);
                    throw null;
                }
                T tE = e(abstractC3748i, gVar);
                if (abstractC3748i.Y() == enumC3751l) {
                    return tE;
                }
                j0(gVar);
                throw null;
            }
        }
        gVar.B(i0(gVar), EnumC3751l.START_ARRAY, abstractC3748i, null, new Object[0]);
        throw null;
    }

    public final Object D(J6.g gVar, L6.b bVar) throws IOException {
        int iOrdinal = bVar.ordinal();
        if (iOrdinal == 0) {
            q(gVar, bVar, "", "empty String (\"\")");
            return null;
        }
        if (iOrdinal != 3) {
            return null;
        }
        return j(gVar);
    }

    public final T E(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        M6.x xVarG0 = g0();
        Class<?> clsL = l();
        String strM = abstractC3748i.M();
        if (xVarG0 != null && xVarG0.h()) {
            return (T) xVarG0.t(gVar, strM);
        }
        if (strM.isEmpty()) {
            return (T) D(gVar, gVar.m(n(), clsL, L6.d.f4769f));
        }
        if (G(strM)) {
            return (T) D(gVar, gVar.n(n(), clsL));
        }
        if (xVarG0 != null) {
            strM = strM.trim();
            boolean zE = xVarG0.e();
            a7.f fVar = a7.f.f10718f;
            L6.b bVar = L6.b.b;
            L6.d dVar = L6.d.d;
            if (zE && gVar.m(fVar, Integer.class, dVar) == bVar) {
                return (T) xVarG0.q(gVar, R(gVar, strM));
            }
            if (xVarG0.f() && gVar.m(fVar, Long.class, dVar) == bVar) {
                try {
                    return (T) xVarG0.r(gVar, C6.g.h(strM));
                } catch (IllegalArgumentException unused) {
                    gVar.G(Long.TYPE, strM, "not a valid `long` value", new Object[0]);
                    throw null;
                }
            }
            if (xVarG0.c() && gVar.m(a7.f.f10720h, Boolean.class, dVar) == bVar) {
                String strTrim = strM.trim();
                if (com.xiaomi.onetrack.util.a.f20365i.equals(strTrim)) {
                    return (T) xVarG0.o(gVar, true);
                }
                if ("false".equals(strTrim)) {
                    return (T) xVarG0.o(gVar, false);
                }
            }
        }
        AbstractC3748i abstractC3748i2 = gVar.f3951f;
        gVar.x(clsL, xVarG0, "no String-argument constructor/factory method to deserialize from String value ('%s')", strM);
        throw null;
    }

    public final Boolean L(AbstractC3748i abstractC3748i, J6.g gVar, Class<?> cls) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(cls, abstractC3748i);
            throw null;
        }
        if (iF == 3) {
            return (Boolean) C(abstractC3748i, gVar);
        }
        if (iF != 6) {
            if (iF == 7) {
                return z(abstractC3748i, gVar, cls);
            }
            switch (iF) {
                case 9:
                    return Boolean.TRUE;
                case 10:
                    return Boolean.FALSE;
                case 11:
                    return null;
                default:
                    gVar.C(cls, abstractC3748i);
                    throw null;
            }
        }
        String strC = abstractC3748i.C();
        L6.b bVarV = v(gVar, strC, a7.f.f10720h, cls);
        if (bVarV == L6.b.f4765c) {
            return null;
        }
        if (bVarV == L6.b.d) {
            return Boolean.FALSE;
        }
        String strTrim = strC.trim();
        int length = strTrim.length();
        if (length == 4) {
            if (K(strTrim)) {
                return Boolean.TRUE;
            }
        } else if (length == 5 && H(strTrim)) {
            return Boolean.FALSE;
        }
        if (x(gVar, strTrim)) {
            return null;
        }
        gVar.G(cls, strTrim, "only \"true\" or \"false\" recognized", new Object[0]);
        throw null;
    }

    public final boolean M(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Boolean.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 6) {
                String strC = abstractC3748i.C();
                a7.f fVar = a7.f.f10720h;
                Class cls = Boolean.TYPE;
                L6.b bVarV = v(gVar, strC, fVar, cls);
                if (bVarV == L6.b.f4765c) {
                    a0(gVar);
                    return false;
                }
                if (bVarV == L6.b.d) {
                    return false;
                }
                String strTrim = strC.trim();
                int length = strTrim.length();
                if (length == 4) {
                    if (K(strTrim)) {
                        return true;
                    }
                } else if (length == 5 && H(strTrim)) {
                    return false;
                }
                if ("null".equals(strTrim)) {
                    b0(gVar, strTrim);
                    return false;
                }
                gVar.G(cls, strTrim, "only \"true\"/\"True\"/\"TRUE\" or \"false\"/\"False\"/\"FALSE\" recognized", new Object[0]);
                throw null;
            }
            if (iF == 7) {
                return Boolean.TRUE.equals(z(abstractC3748i, gVar, Boolean.TYPE));
            }
            switch (iF) {
                case 9:
                    return true;
                case 11:
                    a0(gVar);
                case 10:
                    return false;
            }
        } else if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            boolean zM = M(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return zM;
        }
        gVar.C(Boolean.TYPE, abstractC3748i);
        throw null;
    }

    public final byte N(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Class<?> cls = this.f6034a;
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Byte.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                a0(gVar);
                return (byte) 0;
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                L6.b bVarV = v(gVar, strC, a7.f.f10718f, Byte.TYPE);
                if (bVarV == bVar2) {
                    a0(gVar);
                    return (byte) 0;
                }
                if (bVarV == bVar) {
                    return (byte) 0;
                }
                String strTrim = strC.trim();
                if ("null".equals(strTrim)) {
                    b0(gVar, strTrim);
                    return (byte) 0;
                }
                try {
                    int iF2 = C6.g.f(strTrim);
                    if (iF2 >= -128 && iF2 <= 255) {
                        return (byte) iF2;
                    }
                    gVar.G(cls, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                    throw null;
                } catch (IllegalArgumentException unused) {
                    gVar.G(cls, strTrim, "not a valid `byte` value", new Object[0]);
                    throw null;
                }
            }
            if (iF == 7) {
                return abstractC3748i.j();
            }
            if (iF == 8) {
                L6.b bVarT = t(abstractC3748i, gVar, Byte.TYPE);
                if (bVarT == bVar2 || bVarT == bVar) {
                    return (byte) 0;
                }
                return abstractC3748i.j();
            }
        } else if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            byte bN = N(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return bN;
        }
        gVar.A(gVar.k(Byte.TYPE), abstractC3748i);
        throw null;
    }

    public Date O(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        Class<?> cls = this.f6034a;
        if (iF == 1) {
            gVar.C(cls, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                return (Date) d(gVar);
            }
            if (iF != 6) {
                if (iF != 7) {
                    gVar.C(cls, abstractC3748i);
                    throw null;
                }
                try {
                    return new Date(abstractC3748i.u());
                } catch (B6.b unused) {
                    gVar.F(cls, abstractC3748i.w(), "not a valid 64-bit `long` for creating `java.util.Date`", new Object[0]);
                    throw null;
                }
            }
            String strTrim = abstractC3748i.C().trim();
            try {
                if (strTrim.isEmpty()) {
                    if (u(gVar, strTrim).ordinal() != 3) {
                        return null;
                    }
                    return new Date(0L);
                }
                if ("null".equals(strTrim)) {
                    return null;
                }
                return gVar.O(strTrim);
            } catch (IllegalArgumentException e) {
                gVar.G(cls, strTrim, "not a valid representation (error: %s)", b7.i.i(e));
                throw null;
            }
        }
        L6.b bVarM = gVar.m(n(), l(), L6.d.e);
        boolean zK = gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS);
        if (zK || bVarM != L6.b.f4764a) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            if (enumC3751lY == EnumC3751l.END_ARRAY) {
                int iOrdinal = bVarM.ordinal();
                if (iOrdinal == 1 || iOrdinal == 2) {
                    return (Date) d(gVar);
                }
                if (iOrdinal == 3) {
                    return (Date) j(gVar);
                }
            } else if (zK) {
                if (enumC3751lY == EnumC3751l.START_ARRAY) {
                    k0(abstractC3748i, gVar);
                    throw null;
                }
                Date dateO = O(abstractC3748i, gVar);
                Z(abstractC3748i, gVar);
                return dateO;
            }
        }
        gVar.B(gVar.k(cls), EnumC3751l.START_ARRAY, abstractC3748i, null, new Object[0]);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001d, code lost:
    
        if (r0 == 8) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final double P(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Double.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                a0(gVar);
                return 0.0d;
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF != 6) {
                if (iF == 7) {
                    L6.b bVarW = w(abstractC3748i, gVar, Double.TYPE);
                    if (bVarW == bVar2 || bVarW == bVar) {
                        return 0.0d;
                    }
                }
                return abstractC3748i.q();
            }
            String strC = abstractC3748i.C();
            Double dR = r(strC);
            if (dR != null) {
                return dR.doubleValue();
            }
            L6.b bVarV = v(gVar, strC, a7.f.f10718f, Double.TYPE);
            if (bVarV == bVar2) {
                a0(gVar);
                return 0.0d;
            }
            if (bVarV == bVar) {
                return 0.0d;
            }
            String strTrim = strC.trim();
            if ("null".equals(strTrim)) {
                b0(gVar, strTrim);
                return 0.0d;
            }
            try {
                return C6.g.d(strTrim, abstractC3748i.R(EnumC3756q.USE_FAST_DOUBLE_PARSER));
            } catch (IllegalArgumentException unused) {
                gVar.G(Double.TYPE, strTrim, "not a valid `double` value (as String to convert)", new Object[0]);
                throw null;
            }
        }
        if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            double dP = P(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return dP;
        }
        gVar.C(Double.TYPE, abstractC3748i);
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x001c, code lost:
    
        if (r0 == 8) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final float Q(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Float.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                a0(gVar);
                return 0.0f;
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF != 6) {
                if (iF == 7) {
                    L6.b bVarW = w(abstractC3748i, gVar, Float.TYPE);
                    if (bVarW == bVar2 || bVarW == bVar) {
                        return 0.0f;
                    }
                }
                return abstractC3748i.s();
            }
            String strC = abstractC3748i.C();
            Float fS = s(strC);
            if (fS != null) {
                return fS.floatValue();
            }
            L6.b bVarV = v(gVar, strC, a7.f.f10718f, Float.TYPE);
            if (bVarV == bVar2) {
                a0(gVar);
                return 0.0f;
            }
            if (bVarV == bVar) {
                return 0.0f;
            }
            String strTrim = strC.trim();
            if ("null".equals(strTrim)) {
                b0(gVar, strTrim);
                return 0.0f;
            }
            try {
                return C6.g.e(strTrim, abstractC3748i.R(EnumC3756q.USE_FAST_DOUBLE_PARSER));
            } catch (IllegalArgumentException unused) {
                gVar.G(Float.TYPE, strTrim, "not a valid `float` value", new Object[0]);
                throw null;
            }
        }
        if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            float fQ = Q(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return fQ;
        }
        gVar.C(Float.TYPE, abstractC3748i);
        throw null;
    }

    public final int S(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Integer.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                a0(gVar);
                return 0;
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                L6.b bVarV = v(gVar, strC, a7.f.f10718f, Integer.TYPE);
                if (bVarV == bVar2) {
                    a0(gVar);
                    return 0;
                }
                if (bVarV == bVar) {
                    return 0;
                }
                String strTrim = strC.trim();
                if (!"null".equals(strTrim)) {
                    return R(gVar, strTrim);
                }
                b0(gVar, strTrim);
                return 0;
            }
            if (iF == 7) {
                return abstractC3748i.t();
            }
            if (iF == 8) {
                L6.b bVarT = t(abstractC3748i, gVar, Integer.TYPE);
                if (bVarT == bVar2 || bVarT == bVar) {
                    return 0;
                }
                return abstractC3748i.I();
            }
        } else if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            int iS = S(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return iS;
        }
        gVar.C(Integer.TYPE, abstractC3748i);
        throw null;
    }

    public final Integer T(AbstractC3748i abstractC3748i, J6.g gVar, Class<?> cls) throws IOException {
        int iF = abstractC3748i.f();
        boolean z4 = true;
        if (iF == 1) {
            gVar.C(cls, abstractC3748i);
            throw null;
        }
        if (iF == 3) {
            return (Integer) C(abstractC3748i, gVar);
        }
        if (iF == 11) {
            return (Integer) d(gVar);
        }
        L6.b bVar = L6.b.d;
        L6.b bVar2 = L6.b.f4765c;
        if (iF != 6) {
            if (iF == 7) {
                return Integer.valueOf(abstractC3748i.t());
            }
            if (iF == 8) {
                L6.b bVarT = t(abstractC3748i, gVar, cls);
                return bVarT == bVar2 ? (Integer) d(gVar) : bVarT == bVar ? (Integer) j(gVar) : Integer.valueOf(abstractC3748i.I());
            }
            gVar.A(i0(gVar), abstractC3748i);
            throw null;
        }
        String strC = abstractC3748i.C();
        L6.b bVarU = u(gVar, strC);
        if (bVarU == bVar2) {
            return (Integer) d(gVar);
        }
        if (bVarU == bVar) {
            return (Integer) j(gVar);
        }
        String strTrim = strC.trim();
        if (x(gVar, strTrim)) {
            return (Integer) d(gVar);
        }
        try {
            if (strTrim.length() <= 9) {
                return Integer.valueOf(C6.g.f(strTrim));
            }
            long jH = C6.g.h(strTrim);
            if (jH >= -2147483648L && jH <= 2147483647L) {
                z4 = false;
            }
            if (!z4) {
                return Integer.valueOf((int) jH);
            }
            gVar.G(Integer.class, strTrim, "Overflow: numeric value (%s) out of range of `java.lang.Integer` (%d -%d)", strTrim, Integer.MIN_VALUE, Integer.MAX_VALUE);
            throw null;
        } catch (IllegalArgumentException unused) {
            gVar.G(Integer.class, strTrim, "not a valid `java.lang.Integer` value", new Object[0]);
            throw null;
        }
    }

    public final Long U(AbstractC3748i abstractC3748i, J6.g gVar, Class<?> cls) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(cls, abstractC3748i);
            throw null;
        }
        if (iF == 3) {
            return (Long) C(abstractC3748i, gVar);
        }
        if (iF == 11) {
            return (Long) d(gVar);
        }
        L6.b bVar = L6.b.d;
        L6.b bVar2 = L6.b.f4765c;
        if (iF != 6) {
            if (iF == 7) {
                return Long.valueOf(abstractC3748i.u());
            }
            if (iF == 8) {
                L6.b bVarT = t(abstractC3748i, gVar, cls);
                return bVarT == bVar2 ? (Long) d(gVar) : bVarT == bVar ? (Long) j(gVar) : Long.valueOf(abstractC3748i.K());
            }
            gVar.A(i0(gVar), abstractC3748i);
            throw null;
        }
        String strC = abstractC3748i.C();
        L6.b bVarU = u(gVar, strC);
        if (bVarU == bVar2) {
            return (Long) d(gVar);
        }
        if (bVarU == bVar) {
            return (Long) j(gVar);
        }
        String strTrim = strC.trim();
        if (x(gVar, strTrim)) {
            return (Long) d(gVar);
        }
        try {
            return Long.valueOf(C6.g.h(strTrim));
        } catch (IllegalArgumentException unused) {
            gVar.G(Long.class, strTrim, "not a valid `java.lang.Long` value", new Object[0]);
            throw null;
        }
    }

    public final long V(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Long.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                a0(gVar);
                return 0L;
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                L6.b bVarV = v(gVar, strC, a7.f.f10718f, Long.TYPE);
                if (bVarV == bVar2) {
                    a0(gVar);
                    return 0L;
                }
                if (bVarV == bVar) {
                    return 0L;
                }
                String strTrim = strC.trim();
                if ("null".equals(strTrim)) {
                    b0(gVar, strTrim);
                    return 0L;
                }
                try {
                    return C6.g.h(strTrim);
                } catch (IllegalArgumentException unused) {
                    gVar.G(Long.TYPE, strTrim, "not a valid `long` value", new Object[0]);
                    throw null;
                }
            }
            if (iF == 7) {
                return abstractC3748i.u();
            }
            if (iF == 8) {
                L6.b bVarT = t(abstractC3748i, gVar, Long.TYPE);
                if (bVarT == bVar2 || bVarT == bVar) {
                    return 0L;
                }
                return abstractC3748i.K();
            }
        } else if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            long jV = V(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return jV;
        }
        gVar.C(Long.TYPE, abstractC3748i);
        throw null;
    }

    public final short W(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(Short.TYPE, abstractC3748i);
            throw null;
        }
        if (iF != 3) {
            if (iF == 11) {
                a0(gVar);
                return (short) 0;
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                a7.f fVar = a7.f.f10718f;
                Class cls = Short.TYPE;
                L6.b bVarV = v(gVar, strC, fVar, cls);
                if (bVarV == bVar2) {
                    a0(gVar);
                    return (short) 0;
                }
                if (bVarV == bVar) {
                    return (short) 0;
                }
                String strTrim = strC.trim();
                if ("null".equals(strTrim)) {
                    b0(gVar, strTrim);
                    return (short) 0;
                }
                try {
                    int iF2 = C6.g.f(strTrim);
                    if (iF2 >= -32768 && iF2 <= 32767) {
                        return (short) iF2;
                    }
                    gVar.G(cls, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                    throw null;
                } catch (IllegalArgumentException unused) {
                    gVar.G(Short.TYPE, strTrim, "not a valid `short` value", new Object[0]);
                    throw null;
                }
            }
            if (iF == 7) {
                return abstractC3748i.B();
            }
            if (iF == 8) {
                L6.b bVarT = t(abstractC3748i, gVar, Short.TYPE);
                if (bVarT == bVar2 || bVarT == bVar) {
                    return (short) 0;
                }
                return abstractC3748i.B();
            }
        } else if (gVar.K(J6.h.UNWRAP_SINGLE_VALUE_ARRAYS)) {
            if (abstractC3748i.Y() == EnumC3751l.START_ARRAY) {
                k0(abstractC3748i, gVar);
                throw null;
            }
            short sW = W(abstractC3748i, gVar);
            Z(abstractC3748i, gVar);
            return sW;
        }
        gVar.A(gVar.k(Short.TYPE), abstractC3748i);
        throw null;
    }

    public final String X(AbstractC3748i abstractC3748i, J6.g gVar, M6.r rVar) throws IOException {
        String strM;
        L6.b bVarY = L6.b.b;
        int iF = abstractC3748i.f();
        if (iF == 1) {
            gVar.C(this.f6034a, abstractC3748i);
            throw null;
        }
        if (iF == 12) {
            Object objR = abstractC3748i.r();
            if (objR instanceof byte[]) {
                return gVar.f3950c.b.f4763g.e((byte[]) objR);
            }
            if (objR == null) {
                return null;
            }
            return objR.toString();
        }
        switch (iF) {
            case 6:
                return abstractC3748i.C();
            case 7:
                bVarY = y(abstractC3748i, gVar, this.f6034a, abstractC3748i.w(), L6.d.f4767a);
                break;
            case 8:
                bVarY = y(abstractC3748i, gVar, this.f6034a, abstractC3748i.w(), L6.d.b);
                break;
            case 9:
            case 10:
                bVarY = y(abstractC3748i, gVar, this.f6034a, Boolean.valueOf(abstractC3748i.i()), L6.d.f4768c);
                break;
        }
        if (bVarY == L6.b.f4765c) {
            return (String) rVar.d(gVar);
        }
        if (bVarY == L6.b.d) {
            return "";
        }
        if (abstractC3748i.e().f30636h && (strM = abstractC3748i.M()) != null) {
            return strM;
        }
        gVar.A(i0(gVar), abstractC3748i);
        throw null;
    }

    public final void Y(J6.g gVar, boolean z4, Enum<?> r52, String str) throws J6.k {
        gVar.T(this, "Cannot coerce %s to Null value as %s (%s `%s.%s` to allow)", str, B(), z4 ? "enable" : "disable", r52.getDeclaringClass().getSimpleName(), r52.name());
        throw null;
    }

    public final void Z(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        if (abstractC3748i.Y() == EnumC3751l.END_ARRAY) {
            return;
        }
        j0(gVar);
        throw null;
    }

    public final void a0(J6.g gVar) throws J6.k {
        if (gVar.K(J6.h.FAIL_ON_NULL_FOR_PRIMITIVES)) {
            gVar.T(this, "Cannot coerce `null` to %s (disable `DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES` to allow)", B());
            throw null;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void b0(J6.g gVar, String str) throws J6.k {
        boolean z4;
        Enum<?> r02;
        J6.p pVar = J6.p.ALLOW_COERCION_OF_SCALARS;
        if (gVar.f3950c.k(pVar)) {
            J6.h hVar = J6.h.FAIL_ON_NULL_FOR_PRIMITIVES;
            if (!gVar.K(hVar)) {
                return;
            }
            z4 = false;
            r02 = hVar;
        } else {
            z4 = true;
            r02 = pVar;
        }
        Y(gVar, z4, r02, str.isEmpty() ? "empty String (\"\")" : Q.e("String \"", str, "\""));
        throw null;
    }

    @Override // J6.j
    public Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        return eVar.b(abstractC3748i, gVar);
    }

    public M6.x g0() {
        return null;
    }

    public J6.i h0() {
        return this.b;
    }

    public final J6.i i0(J6.g gVar) {
        J6.i iVar = this.b;
        return iVar != null ? iVar : gVar.k(this.f6034a);
    }

    public final void j0(J6.g gVar) throws IOException {
        gVar.U(this, EnumC3751l.END_ARRAY, "Attempted to unwrap '%s' value from an array (with `DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS`) but it contains more than one value", l().getName());
        throw null;
    }

    public final void k0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        gVar.B(i0(gVar), abstractC3748i.e(), abstractC3748i, "Cannot deserialize instance of " + b7.i.z(this.f6034a) + " out of " + EnumC3751l.START_ARRAY + " token: nested Arrays not allowed with DeserializationFeature.UNWRAP_SINGLE_VALUE_ARRAYS", new Object[0]);
        throw null;
    }

    @Override // J6.j
    public Class<?> l() {
        return this.f6034a;
    }

    public final void q(J6.g gVar, L6.b bVar, Serializable serializable, String str) throws IOException {
        if (bVar != L6.b.f4764a) {
            return;
        }
        Object[] objArr = {str, B()};
        gVar.getClass();
        throw new P6.c(gVar.f3951f, String.format("Cannot coerce %s to %s (but could if coercion was enabled using `CoercionConfig`)", objArr), serializable);
    }

    public final L6.b t(AbstractC3748i abstractC3748i, J6.g gVar, Class<?> cls) throws IOException {
        L6.b bVarM = gVar.m(a7.f.f10718f, cls, L6.d.b);
        if (bVarM == L6.b.f4764a) {
            q(gVar, bVarM, abstractC3748i.w(), "Floating-point value (" + abstractC3748i.C() + ")");
        }
        return bVarM;
    }

    public final L6.b u(J6.g gVar, String str) throws IOException {
        return v(gVar, str, n(), l());
    }

    public final L6.b v(J6.g gVar, String str, a7.f fVar, Class<?> cls) throws IOException {
        if (str.isEmpty()) {
            L6.b bVarM = gVar.m(fVar, cls, L6.d.f4769f);
            q(gVar, bVarM, str, "empty String (\"\")");
            return bVarM;
        }
        boolean zG = G(str);
        L6.b bVar = L6.b.f4764a;
        if (zG) {
            L6.b bVarN = gVar.n(fVar, cls);
            q(gVar, bVarN, str, "blank String (all whitespace)");
            return bVarN;
        }
        if (gVar.L(EnumC3755p.UNTYPED_SCALARS)) {
            return L6.b.b;
        }
        L6.b bVarM2 = gVar.m(fVar, cls, L6.d.d);
        if (bVarM2 != bVar) {
            return bVarM2;
        }
        gVar.T(this, "Cannot coerce String value (\"%s\") to %s (but might if coercion using `CoercionConfig` was enabled)", str, B());
        throw null;
    }

    public final L6.b w(AbstractC3748i abstractC3748i, J6.g gVar, Class<?> cls) throws IOException {
        L6.b bVarM = gVar.m(a7.f.f10719g, cls, L6.d.f4767a);
        if (bVarM == L6.b.f4764a) {
            q(gVar, bVarM, abstractC3748i.w(), "Integer value (" + abstractC3748i.C() + ")");
        }
        return bVarM;
    }

    public final boolean x(J6.g gVar, String str) throws J6.k {
        if (!"null".equals(str)) {
            return false;
        }
        J6.p pVar = J6.p.ALLOW_COERCION_OF_SCALARS;
        if (gVar.f3950c.k(pVar)) {
            return true;
        }
        Y(gVar, true, pVar, "String \"null\"");
        throw null;
    }

    public final L6.b y(AbstractC3748i abstractC3748i, J6.g gVar, Class cls, Serializable serializable, L6.d dVar) throws IOException {
        L6.b bVarM = gVar.m(a7.f.f10722j, cls, dVar);
        if (bVarM == L6.b.f4764a) {
            q(gVar, bVarM, serializable, dVar.name() + " value (" + abstractC3748i.C() + ")");
        }
        return bVarM;
    }

    public final Boolean z(AbstractC3748i abstractC3748i, J6.g gVar, Class<?> cls) throws IOException {
        L6.b bVarM = gVar.m(a7.f.f10720h, cls, L6.d.f4767a);
        int iOrdinal = bVarM.ordinal();
        if (iOrdinal == 0) {
            q(gVar, bVarM, abstractC3748i.w(), "Integer value (" + abstractC3748i.C() + ")");
            return Boolean.FALSE;
        }
        if (iOrdinal == 2) {
            return null;
        }
        if (iOrdinal == 3) {
            return Boolean.FALSE;
        }
        if (abstractC3748i.v() == AbstractC3748i.b.f30612a) {
            return Boolean.valueOf(abstractC3748i.t() != 0);
        }
        return Boolean.valueOf(!SessionDescription.SUPPORTED_SDP_VERSION.equals(abstractC3748i.C()));
    }

    public B(J6.i iVar) {
        this.f6034a = iVar == null ? Object.class : iVar.f3983a;
        this.b = iVar;
    }

    public B(B<?> b) {
        this.f6034a = b.f6034a;
        this.b = b.b;
    }
}
