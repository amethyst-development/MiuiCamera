package O6;

import A3.C0671c2;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.HashSet;
import z6.AbstractC3748i;
import z6.EnumC3751l;
import z6.EnumC3756q;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashSet<String> f6129a = new HashSet<>();

    @K6.a
    public static class a extends E<BigDecimal> {
        public static final a d = new a(BigDecimal.class);

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF != 6) {
                if (iF == 7) {
                    L6.b bVarW = w(abstractC3748i, gVar, cls);
                    if (bVarW == bVar2) {
                        return null;
                    }
                    if (bVarW == bVar) {
                        return BigDecimal.ZERO;
                    }
                } else if (iF != 8) {
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
                return abstractC3748i.p();
            }
            String strC = abstractC3748i.C();
            L6.b bVarU = u(gVar, strC);
            if (bVarU == bVar2) {
                return null;
            }
            if (bVarU == bVar) {
                return BigDecimal.ZERO;
            }
            String strTrim = strC.trim();
            if ("null".equals(strTrim)) {
                return null;
            }
            try {
                String str = C6.g.f1686a;
                return C0671c2.u(strTrim);
            } catch (IllegalArgumentException unused) {
                gVar.G(cls, strTrim, "not a valid representation", new Object[0]);
                throw null;
            }
        }

        @Override // J6.j
        public final Object j(J6.g gVar) {
            return BigDecimal.ZERO;
        }

        @Override // O6.E, J6.j
        public final a7.f n() {
            return a7.f.f10719g;
        }
    }

    @K6.a
    public static class b extends E<BigInteger> {
        public static final b d = new b(BigInteger.class);

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            if (abstractC3748i.S()) {
                return abstractC3748i.g();
            }
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                L6.b bVarU = u(gVar, strC);
                if (bVarU != bVar2) {
                    if (bVarU == bVar) {
                        return BigInteger.ZERO;
                    }
                    String strTrim = strC.trim();
                    if (!"null".equals(strTrim)) {
                        try {
                            return C6.g.c(strTrim);
                        } catch (IllegalArgumentException unused) {
                            gVar.G(cls, strTrim, "not a valid representation", new Object[0]);
                            throw null;
                        }
                    }
                }
            } else {
                if (iF != 8) {
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
                L6.b bVarT = t(abstractC3748i, gVar, cls);
                if (bVarT != bVar2) {
                    return bVarT == bVar ? BigInteger.ZERO : abstractC3748i.p().toBigInteger();
                }
            }
            return null;
        }

        @Override // J6.j
        public final Object j(J6.g gVar) {
            return BigInteger.ZERO;
        }

        @Override // O6.E, J6.j
        public final a7.f n() {
            return a7.f.f10718f;
        }
    }

    @K6.a
    public static final class c extends k<Boolean> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final c f6130h = new c(Boolean.TYPE, Boolean.FALSE);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final c f6131i = new c(Boolean.class, null);

        public c(Class<Boolean> cls, Boolean bool) {
            super(cls, a7.f.f10720h, bool, Boolean.FALSE);
        }

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            EnumC3751l enumC3751lE = abstractC3748i.e();
            return enumC3751lE == EnumC3751l.VALUE_TRUE ? Boolean.TRUE : enumC3751lE == EnumC3751l.VALUE_FALSE ? Boolean.FALSE : this.f6145g ? Boolean.valueOf(M(abstractC3748i, gVar)) : L(abstractC3748i, gVar, this.f6034a);
        }

        @Override // O6.E, O6.B, J6.j
        public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
            EnumC3751l enumC3751lE = abstractC3748i.e();
            return enumC3751lE == EnumC3751l.VALUE_TRUE ? Boolean.TRUE : enumC3751lE == EnumC3751l.VALUE_FALSE ? Boolean.FALSE : this.f6145g ? Boolean.valueOf(M(abstractC3748i, gVar)) : L(abstractC3748i, gVar, this.f6034a);
        }
    }

    @K6.a
    public static class d extends k<Byte> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final d f6132h = new d(Byte.TYPE, (byte) 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final d f6133i = new d(Byte.class, null);

        public d(Class<Byte> cls, Byte b) {
            super(cls, a7.f.f10718f, b, (byte) 0);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            Byte b;
            if (abstractC3748i.S()) {
                return Byte.valueOf(abstractC3748i.j());
            }
            if (this.f6145g) {
                return Byte.valueOf(N(abstractC3748i, gVar));
            }
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF == 11) {
                return d(gVar);
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            T t10 = this.f6144f;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                L6.b bVarU = u(gVar, strC);
                if (bVarU == bVar2) {
                    return d(gVar);
                }
                if (bVarU != bVar) {
                    String strTrim = strC.trim();
                    if (x(gVar, strTrim)) {
                        return d(gVar);
                    }
                    try {
                        int iF2 = C6.g.f(strTrim);
                        if (iF2 >= -128 && iF2 <= 255) {
                            return Byte.valueOf((byte) iF2);
                        }
                        gVar.G(cls, strTrim, "overflow, value cannot be represented as 8-bit value", new Object[0]);
                        throw null;
                    } catch (IllegalArgumentException unused) {
                        gVar.G(cls, strTrim, "not a valid Byte value", new Object[0]);
                        throw null;
                    }
                }
                b = (Byte) t10;
            } else {
                if (iF == 7) {
                    return Byte.valueOf(abstractC3748i.j());
                }
                if (iF != 8) {
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
                L6.b bVarT = t(abstractC3748i, gVar, cls);
                if (bVarT == bVar2) {
                    return d(gVar);
                }
                if (bVarT != bVar) {
                    return Byte.valueOf(abstractC3748i.j());
                }
                b = (Byte) t10;
            }
            return b;
        }
    }

    @K6.a
    public static class e extends k<Character> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final e f6134h = new e(Character.TYPE, 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final e f6135i = new e(Character.class, null);

        public e(Class<Character> cls, Character ch) {
            super(cls, a7.f.f10718f, ch, (char) 0);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v1, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF == 11) {
                if (this.f6145g) {
                    a0(gVar);
                }
                return d(gVar);
            }
            T t10 = this.f6144f;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                if (strC.length() == 1) {
                    return Character.valueOf(strC.charAt(0));
                }
                L6.b bVarU = u(gVar, strC);
                if (bVarU == L6.b.f4765c) {
                    return d(gVar);
                }
                if (bVarU == L6.b.d) {
                    return (Character) t10;
                }
                String strTrim = strC.trim();
                if (x(gVar, strTrim)) {
                    return d(gVar);
                }
                gVar.G(cls, strTrim, "Expected either Integer value code or 1-character String", new Object[0]);
                throw null;
            }
            if (iF != 7) {
                gVar.A(i0(gVar), abstractC3748i);
                throw null;
            }
            L6.b bVarM = gVar.m(this.d, cls, L6.d.f4767a);
            int iOrdinal = bVarM.ordinal();
            if (iOrdinal == 0) {
                q(gVar, bVarM, abstractC3748i.w(), "Integer value (" + abstractC3748i.C() + ")");
            } else if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return (Character) t10;
                }
                int iT = abstractC3748i.t();
                if (iT >= 0 && iT <= 65535) {
                    return Character.valueOf((char) iT);
                }
                gVar.F(cls, Integer.valueOf(iT), "value outside valid Character range (0x0000 - 0xFFFF)", new Object[0]);
                throw null;
            }
            return d(gVar);
        }
    }

    @K6.a
    public static class f extends k<Double> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final f f6136h = new f(Double.TYPE, Double.valueOf(0.0d));

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final f f6137i = new f(Double.class, null);

        public f(Class<Double> cls, Double d) {
            super(cls, a7.f.f10719g, d, Double.valueOf(0.0d));
        }

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return abstractC3748i.P(EnumC3751l.VALUE_NUMBER_FLOAT) ? Double.valueOf(abstractC3748i.q()) : this.f6145g ? Double.valueOf(P(abstractC3748i, gVar)) : l0(abstractC3748i, gVar);
        }

        @Override // O6.E, O6.B, J6.j
        public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
            return abstractC3748i.P(EnumC3751l.VALUE_NUMBER_FLOAT) ? Double.valueOf(abstractC3748i.q()) : this.f6145g ? Double.valueOf(P(abstractC3748i, gVar)) : l0(abstractC3748i, gVar);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        public final Double l0(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF == 11) {
                return d(gVar);
            }
            T t10 = this.f6144f;
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            if (iF != 6) {
                if (iF == 7) {
                    L6.b bVarW = w(abstractC3748i, gVar, cls);
                    if (bVarW == bVar2) {
                        return d(gVar);
                    }
                    if (bVarW == bVar) {
                        return (Double) t10;
                    }
                } else if (iF != 8) {
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
                return Double.valueOf(abstractC3748i.q());
            }
            String strC = abstractC3748i.C();
            Double dR = B.r(strC);
            if (dR != null) {
                return dR;
            }
            L6.b bVarU = u(gVar, strC);
            if (bVarU == bVar2) {
                return d(gVar);
            }
            if (bVarU == bVar) {
                return (Double) t10;
            }
            String strTrim = strC.trim();
            if (x(gVar, strTrim)) {
                return d(gVar);
            }
            try {
                return Double.valueOf(C6.g.d(strTrim, abstractC3748i.R(EnumC3756q.USE_FAST_DOUBLE_PARSER)));
            } catch (IllegalArgumentException unused) {
                gVar.G(cls, strTrim, "not a valid `Double` value", new Object[0]);
                throw null;
            }
        }
    }

    @K6.a
    public static class g extends k<Float> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final g f6138h = new g(Float.TYPE, Float.valueOf(0.0f));

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final g f6139i = new g(Float.class, null);

        public g(Class<Float> cls, Float f10) {
            super(cls, a7.f.f10719g, f10, Float.valueOf(0.0f));
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            Float f10;
            if (abstractC3748i.P(EnumC3751l.VALUE_NUMBER_FLOAT)) {
                return Float.valueOf(abstractC3748i.s());
            }
            if (this.f6145g) {
                return Float.valueOf(Q(abstractC3748i, gVar));
            }
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF == 11) {
                return d(gVar);
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            T t10 = this.f6144f;
            if (iF != 6) {
                if (iF == 7) {
                    L6.b bVarW = w(abstractC3748i, gVar, cls);
                    if (bVarW == bVar2) {
                        return d(gVar);
                    }
                    if (bVarW == bVar) {
                        f10 = (Float) t10;
                    }
                } else if (iF != 8) {
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
                return Float.valueOf(abstractC3748i.s());
            }
            String strC = abstractC3748i.C();
            Float fS = B.s(strC);
            if (fS != null) {
                return fS;
            }
            L6.b bVarU = u(gVar, strC);
            if (bVarU == bVar2) {
                return d(gVar);
            }
            if (bVarU != bVar) {
                String strTrim = strC.trim();
                if (x(gVar, strTrim)) {
                    return d(gVar);
                }
                try {
                    return Float.valueOf(C6.g.e(strTrim, abstractC3748i.R(EnumC3756q.USE_FAST_DOUBLE_PARSER)));
                } catch (IllegalArgumentException unused) {
                    gVar.G(cls, strTrim, "not a valid `Float` value", new Object[0]);
                    throw null;
                }
            }
            f10 = (Float) t10;
            return f10;
        }
    }

    @K6.a
    public static final class h extends k<Integer> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final h f6140h = new h(Integer.TYPE, 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final h f6141i = new h(Integer.class, null);

        public h(Class<Integer> cls, Integer num) {
            super(cls, a7.f.f10718f, num, 0);
        }

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return abstractC3748i.S() ? Integer.valueOf(abstractC3748i.t()) : this.f6145g ? Integer.valueOf(S(abstractC3748i, gVar)) : T(abstractC3748i, gVar, Integer.class);
        }

        @Override // O6.E, O6.B, J6.j
        public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
            return abstractC3748i.S() ? Integer.valueOf(abstractC3748i.t()) : this.f6145g ? Integer.valueOf(S(abstractC3748i, gVar)) : T(abstractC3748i, gVar, Integer.class);
        }

        @Override // J6.j
        public final boolean m() {
            return true;
        }
    }

    @K6.a
    public static final class i extends k<Long> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final i f6142h = new i(Long.TYPE, 0L);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final i f6143i = new i(Long.class, null);

        public i(Class<Long> cls, Long l8) {
            super(cls, a7.f.f10718f, l8, 0L);
        }

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return abstractC3748i.S() ? Long.valueOf(abstractC3748i.u()) : this.f6145g ? Long.valueOf(V(abstractC3748i, gVar)) : U(abstractC3748i, gVar, Long.class);
        }

        @Override // J6.j
        public final boolean m() {
            return true;
        }
    }

    @K6.a
    public static class j extends E<Object> {
        public static final j d = new j(Number.class);

        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            int i10;
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF != 6) {
                if (iF == 7) {
                    return gVar.H(B.f6033c) ? B.A(abstractC3748i, gVar) : abstractC3748i.w();
                }
                if (iF == 8) {
                    return (!gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS) || abstractC3748i.V()) ? abstractC3748i.w() : abstractC3748i.p();
                }
                gVar.A(i0(gVar), abstractC3748i);
                throw null;
            }
            String strC = abstractC3748i.C();
            L6.b bVarU = u(gVar, strC);
            if (bVarU == L6.b.f4765c || bVarU == L6.b.d) {
                return null;
            }
            String strTrim = strC.trim();
            if ("null".equals(strTrim)) {
                return null;
            }
            if (B.J(strTrim)) {
                return Double.valueOf(Double.POSITIVE_INFINITY);
            }
            if (B.I(strTrim)) {
                return Double.valueOf(Double.NEGATIVE_INFINITY);
            }
            if ("NaN".equals(strTrim)) {
                return Double.valueOf(Double.NaN);
            }
            try {
                int length = strTrim.length();
                if (length > 0) {
                    char cCharAt = strTrim.charAt(0);
                    if (cCharAt != '-' && cCharAt != '+') {
                        i10 = 0;
                    } else if (length != 1) {
                        i10 = 1;
                    }
                    while (i10 < length) {
                        char cCharAt2 = strTrim.charAt(i10);
                        if (cCharAt2 <= '9' && cCharAt2 >= '0') {
                            i10++;
                        }
                    }
                    if (gVar.K(J6.h.USE_BIG_INTEGER_FOR_INTS)) {
                        return C6.g.c(strTrim);
                    }
                    long jH = C6.g.h(strTrim);
                    return (gVar.K(J6.h.USE_LONG_FOR_INTS) || jH > 2147483647L || jH < -2147483648L) ? Long.valueOf(jH) : Integer.valueOf((int) jH);
                }
                if (!gVar.K(J6.h.USE_BIG_DECIMAL_FOR_FLOATS)) {
                    return Double.valueOf(C6.g.d(strTrim, abstractC3748i.R(EnumC3756q.USE_FAST_DOUBLE_PARSER)));
                }
                String str = C6.g.f1686a;
                return C0671c2.u(strTrim);
            } catch (IllegalArgumentException unused) {
                gVar.G(cls, strTrim, "not a valid number", new Object[0]);
                throw null;
            }
        }

        @Override // O6.E, O6.B, J6.j
        public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
            int iF = abstractC3748i.f();
            return (iF == 6 || iF == 7 || iF == 8) ? e(abstractC3748i, gVar) : eVar.e(abstractC3748i, gVar);
        }

        @Override // O6.E, J6.j
        public final a7.f n() {
            return a7.f.f10718f;
        }
    }

    public static abstract class k<T> extends E<T> {
        public final a7.f d;
        public final T e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final T f6144f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final boolean f6145g;

        public k(Class<T> cls, a7.f fVar, T t10, T t11) {
            super(cls);
            this.d = fVar;
            this.e = t10;
            this.f6144f = t11;
            this.f6145g = cls.isPrimitive();
        }

        @Override // J6.j, M6.r
        public final T d(J6.g gVar) throws J6.k {
            if (!this.f6145g || !gVar.K(J6.h.FAIL_ON_NULL_FOR_PRIMITIVES)) {
                return this.e;
            }
            gVar.T(this, "Cannot map `null` into type %s (set DeserializationConfig.DeserializationFeature.FAIL_ON_NULL_FOR_PRIMITIVES to 'false' to allow)", b7.i.f(this.f6034a));
            throw null;
        }

        @Override // J6.j
        public final Object j(J6.g gVar) throws J6.k {
            return this.f6144f;
        }

        @Override // O6.E, J6.j
        public final a7.f n() {
            return this.d;
        }
    }

    @K6.a
    public static class l extends k<Short> {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final l f6146h = new l(Short.TYPE, 0);

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final l f6147i = new l(Short.class, null);

        public l(Class<Short> cls, Short sh2) {
            super(cls, a7.f.f10718f, sh2, (short) 0);
        }

        /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: T */
        /* JADX WARN: Multi-variable type inference failed */
        @Override // J6.j
        public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            Short sh2;
            if (abstractC3748i.S()) {
                return Short.valueOf(abstractC3748i.B());
            }
            if (this.f6145g) {
                return Short.valueOf(W(abstractC3748i, gVar));
            }
            int iF = abstractC3748i.f();
            Class<?> cls = this.f6034a;
            if (iF == 1) {
                gVar.C(cls, abstractC3748i);
                throw null;
            }
            if (iF == 3) {
                return C(abstractC3748i, gVar);
            }
            if (iF == 11) {
                return d(gVar);
            }
            L6.b bVar = L6.b.d;
            L6.b bVar2 = L6.b.f4765c;
            T t10 = this.f6144f;
            if (iF == 6) {
                String strC = abstractC3748i.C();
                L6.b bVarU = u(gVar, strC);
                if (bVarU == bVar2) {
                    return d(gVar);
                }
                if (bVarU != bVar) {
                    String strTrim = strC.trim();
                    if (x(gVar, strTrim)) {
                        return d(gVar);
                    }
                    try {
                        int iF2 = C6.g.f(strTrim);
                        if (iF2 >= -32768 && iF2 <= 32767) {
                            return Short.valueOf((short) iF2);
                        }
                        gVar.G(cls, strTrim, "overflow, value cannot be represented as 16-bit value", new Object[0]);
                        throw null;
                    } catch (IllegalArgumentException unused) {
                        gVar.G(cls, strTrim, "not a valid Short value", new Object[0]);
                        throw null;
                    }
                }
                sh2 = (Short) t10;
            } else {
                if (iF == 7) {
                    return Short.valueOf(abstractC3748i.B());
                }
                if (iF != 8) {
                    gVar.A(i0(gVar), abstractC3748i);
                    throw null;
                }
                L6.b bVarT = t(abstractC3748i, gVar, cls);
                if (bVarT == bVar2) {
                    return d(gVar);
                }
                if (bVarT != bVar) {
                    return Short.valueOf(abstractC3748i.B());
                }
                sh2 = (Short) t10;
            }
            return sh2;
        }
    }

    static {
        Class[] clsArr = {Boolean.class, Byte.class, Short.class, Character.class, Integer.class, Long.class, Float.class, Double.class, Number.class, BigDecimal.class, BigInteger.class};
        for (int i10 = 0; i10 < 11; i10++) {
            f6129a.add(clsArr[i10].getName());
        }
    }
}
