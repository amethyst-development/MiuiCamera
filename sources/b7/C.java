package b7;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.TreeMap;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.AbstractC3750k;
import z6.AbstractC3752m;
import z6.C3740a;
import z6.C3746g;
import z6.C3747h;
import z6.EnumC3751l;
import z6.EnumC3755p;
import z6.EnumC3756q;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
public final class C extends AbstractC3745f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f11394p;
    public AbstractC3752m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public AbstractC3750k f11395c;
    public int d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f11396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f11397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f11398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public b f11399i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public b f11400j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f11401k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public Object f11402l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public Object f11403m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f11404n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public F6.f f11405o;

    public static final class a extends A6.c {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final AbstractC3752m f11406m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public final boolean f11407n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public final boolean f11408o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public b f11409p;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public D f11411r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        public boolean f11412s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        public transient I6.c f11413t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public C3746g f11414u = null;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public int f11410q = -1;

        public a(b bVar, AbstractC3752m abstractC3752m, boolean z4, boolean z7, AbstractC3750k abstractC3750k) {
            this.f11409p = bVar;
            this.f11406m = abstractC3752m;
            this.f11411r = abstractC3750k == null ? new D() : new D(abstractC3750k);
            this.f11407n = z4;
            this.f11408o = z7;
        }

        @Override // z6.AbstractC3748i
        public final I6.i<EnumC3755p> A() {
            return AbstractC3748i.b;
        }

        @Override // z6.AbstractC3748i
        public final String C() {
            EnumC3751l enumC3751l = this.f892c;
            if (enumC3751l == EnumC3751l.VALUE_STRING || enumC3751l == EnumC3751l.FIELD_NAME) {
                Object objR0 = r0();
                if (objR0 instanceof String) {
                    return (String) objR0;
                }
                Annotation[] annotationArr = i.f11433a;
                if (objR0 == null) {
                    return null;
                }
                return objR0.toString();
            }
            if (enumC3751l == null) {
                return null;
            }
            int iOrdinal = enumC3751l.ordinal();
            if (iOrdinal != 8 && iOrdinal != 9) {
                return this.f892c.f30632a;
            }
            Object objR02 = r0();
            Annotation[] annotationArr2 = i.f11433a;
            if (objR02 == null) {
                return null;
            }
            return objR02.toString();
        }

        @Override // z6.AbstractC3748i
        public final char[] D() {
            String strC = C();
            if (strC == null) {
                return null;
            }
            return strC.toCharArray();
        }

        @Override // z6.AbstractC3748i
        public final int E() {
            String strC = C();
            if (strC == null) {
                return 0;
            }
            return strC.length();
        }

        @Override // z6.AbstractC3748i
        public final int F() {
            return 0;
        }

        @Override // z6.AbstractC3748i
        public final Object H() {
            b bVar = this.f11409p;
            int i10 = this.f11410q;
            TreeMap<Integer, Object> treeMap = bVar.d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(i10 + i10));
        }

        @Override // z6.AbstractC3748i
        public final boolean O() {
            return false;
        }

        @Override // z6.AbstractC3748i
        public final boolean V() {
            if (this.f892c != EnumC3751l.VALUE_NUMBER_FLOAT) {
                return false;
            }
            Object objR0 = r0();
            if (objR0 instanceof Double) {
                Double d = (Double) objR0;
                return d.isNaN() || d.isInfinite();
            }
            if (!(objR0 instanceof Float)) {
                return false;
            }
            Float f10 = (Float) objR0;
            return f10.isNaN() || f10.isInfinite();
        }

        @Override // z6.AbstractC3748i
        public final String W() throws IOException {
            b bVar;
            if (this.f11412s || (bVar = this.f11409p) == null) {
                return null;
            }
            int i10 = this.f11410q + 1;
            if (i10 < 16) {
                EnumC3751l enumC3751lD = bVar.d(i10);
                EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
                if (enumC3751lD == enumC3751l) {
                    this.f11410q = i10;
                    this.f892c = enumC3751l;
                    String str = this.f11409p.f11416c[i10];
                    String string = str instanceof String ? str : str.toString();
                    this.f11411r.e = string;
                    return string;
                }
            }
            if (Y() == EnumC3751l.FIELD_NAME) {
                return d();
            }
            return null;
        }

        @Override // z6.AbstractC3748i
        public final EnumC3751l Y() throws IOException {
            b bVar;
            if (this.f11412s || (bVar = this.f11409p) == null) {
                return null;
            }
            int i10 = this.f11410q + 1;
            this.f11410q = i10;
            if (i10 >= 16) {
                this.f11410q = 0;
                b bVar2 = bVar.f11415a;
                this.f11409p = bVar2;
                if (bVar2 == null) {
                    return null;
                }
            }
            EnumC3751l enumC3751lD = this.f11409p.d(this.f11410q);
            this.f892c = enumC3751lD;
            if (enumC3751lD == EnumC3751l.FIELD_NAME) {
                Object objR0 = r0();
                this.f11411r.e = objR0 instanceof String ? (String) objR0 : objR0.toString();
            } else if (enumC3751lD == EnumC3751l.START_OBJECT) {
                D d = this.f11411r;
                d.b++;
                this.f11411r = new D(d, 2);
            } else if (enumC3751lD == EnumC3751l.START_ARRAY) {
                D d10 = this.f11411r;
                d10.b++;
                this.f11411r = new D(d10, 1);
            } else if (enumC3751lD == EnumC3751l.END_OBJECT || enumC3751lD == EnumC3751l.END_ARRAY) {
                D d11 = this.f11411r;
                AbstractC3750k abstractC3750k = d11.f11417c;
                this.f11411r = abstractC3750k instanceof D ? (D) abstractC3750k : abstractC3750k == null ? new D() : new D(abstractC3750k, d11.d);
            } else {
                this.f11411r.b++;
            }
            return this.f892c;
        }

        @Override // z6.AbstractC3748i
        public final int Z(C3740a c3740a, h hVar) throws IOException {
            byte[] bArrH = h(c3740a);
            if (bArrH == null) {
                return 0;
            }
            hVar.write(bArrH, 0, bArrH.length);
            return bArrH.length;
        }

        @Override // z6.AbstractC3748i
        public final boolean a() {
            return this.f11408o;
        }

        @Override // z6.AbstractC3748i
        public final boolean b() {
            return this.f11407n;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (this.f11412s) {
                return;
            }
            this.f11412s = true;
        }

        @Override // z6.AbstractC3748i
        public final String d() {
            EnumC3751l enumC3751l = this.f892c;
            return (enumC3751l == EnumC3751l.START_OBJECT || enumC3751l == EnumC3751l.START_ARRAY) ? this.f11411r.f11417c.a() : this.f11411r.e;
        }

        @Override // A6.c
        public final void e0() {
            I6.p.c();
            throw null;
        }

        @Override // z6.AbstractC3748i
        public final BigInteger g() throws IOException {
            Number numberW = w();
            return numberW instanceof BigInteger ? (BigInteger) numberW : v() == AbstractC3748i.b.f30614f ? ((BigDecimal) numberW).toBigInteger() : BigInteger.valueOf(numberW.longValue());
        }

        @Override // z6.AbstractC3748i
        public final byte[] h(C3740a c3740a) throws IOException {
            if (this.f892c == EnumC3751l.VALUE_EMBEDDED_OBJECT) {
                Object objR0 = r0();
                if (objR0 instanceof byte[]) {
                    return (byte[]) objR0;
                }
            }
            if (this.f892c != EnumC3751l.VALUE_STRING) {
                throw new C3747h(this, "Current token (" + this.f892c + ") not VALUE_STRING (or VALUE_EMBEDDED_OBJECT with byte[]), cannot access as binary");
            }
            String strC = C();
            if (strC == null) {
                return null;
            }
            I6.c cVar = this.f11413t;
            if (cVar == null) {
                cVar = new I6.c(100);
                this.f11413t = cVar;
            } else {
                cVar.e();
            }
            try {
                c3740a.b(strC, cVar);
                return cVar.f();
            } catch (IllegalArgumentException e) {
                h0(e.getMessage());
                throw null;
            }
        }

        @Override // z6.AbstractC3748i
        public final AbstractC3752m k() {
            return this.f11406m;
        }

        @Override // z6.AbstractC3748i
        public final C3746g l() {
            C3746g c3746g = this.f11414u;
            return c3746g == null ? C3746g.f30589g : c3746g;
        }

        @Override // z6.AbstractC3748i
        public final BigDecimal p() throws IOException {
            Number numberW = w();
            if (numberW instanceof BigDecimal) {
                return (BigDecimal) numberW;
            }
            int iOrdinal = v().ordinal();
            return (iOrdinal == 0 || iOrdinal == 1) ? BigDecimal.valueOf(numberW.longValue()) : iOrdinal != 2 ? BigDecimal.valueOf(numberW.doubleValue()) : new BigDecimal((BigInteger) numberW);
        }

        @Override // z6.AbstractC3748i
        public final double q() throws IOException {
            return w().doubleValue();
        }

        @Override // z6.AbstractC3748i
        public final Object r() {
            if (this.f892c == EnumC3751l.VALUE_EMBEDDED_OBJECT) {
                return r0();
            }
            return null;
        }

        public final Object r0() {
            b bVar = this.f11409p;
            return bVar.f11416c[this.f11410q];
        }

        @Override // z6.AbstractC3748i
        public final float s() throws IOException {
            return w().floatValue();
        }

        @Override // z6.AbstractC3748i
        public final int t() throws IOException {
            Number numberW = this.f892c == EnumC3751l.VALUE_NUMBER_INT ? (Number) r0() : w();
            if ((numberW instanceof Integer) || (numberW instanceof Short) || (numberW instanceof Byte)) {
                return numberW.intValue();
            }
            if (numberW instanceof Long) {
                long jLongValue = numberW.longValue();
                int i10 = (int) jLongValue;
                if (i10 == jLongValue) {
                    return i10;
                }
                o0();
                throw null;
            }
            if (numberW instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) numberW;
                if (A6.c.e.compareTo(bigInteger) > 0 || A6.c.f885f.compareTo(bigInteger) < 0) {
                    o0();
                    throw null;
                }
            } else {
                if ((numberW instanceof Double) || (numberW instanceof Float)) {
                    double dDoubleValue = numberW.doubleValue();
                    if (dDoubleValue >= -2.147483648E9d && dDoubleValue <= 2.147483647E9d) {
                        return (int) dDoubleValue;
                    }
                    o0();
                    throw null;
                }
                if (!(numberW instanceof BigDecimal)) {
                    I6.p.c();
                    throw null;
                }
                BigDecimal bigDecimal = (BigDecimal) numberW;
                if (A6.c.f890k.compareTo(bigDecimal) > 0 || A6.c.f891l.compareTo(bigDecimal) < 0) {
                    o0();
                    throw null;
                }
            }
            return numberW.intValue();
        }

        @Override // z6.AbstractC3748i
        public final long u() throws IOException {
            Number numberW = this.f892c == EnumC3751l.VALUE_NUMBER_INT ? (Number) r0() : w();
            if ((numberW instanceof Long) || (numberW instanceof Integer) || (numberW instanceof Short) || (numberW instanceof Byte)) {
                return numberW.longValue();
            }
            if (numberW instanceof BigInteger) {
                BigInteger bigInteger = (BigInteger) numberW;
                if (A6.c.f886g.compareTo(bigInteger) > 0 || A6.c.f887h.compareTo(bigInteger) < 0) {
                    p0();
                    throw null;
                }
            } else {
                if ((numberW instanceof Double) || (numberW instanceof Float)) {
                    double dDoubleValue = numberW.doubleValue();
                    if (dDoubleValue >= -9.223372036854776E18d && dDoubleValue <= 9.223372036854776E18d) {
                        return (long) dDoubleValue;
                    }
                    p0();
                    throw null;
                }
                if (!(numberW instanceof BigDecimal)) {
                    I6.p.c();
                    throw null;
                }
                BigDecimal bigDecimal = (BigDecimal) numberW;
                if (A6.c.f888i.compareTo(bigDecimal) > 0 || A6.c.f889j.compareTo(bigDecimal) < 0) {
                    p0();
                    throw null;
                }
            }
            return numberW.longValue();
        }

        @Override // z6.AbstractC3748i
        public final AbstractC3748i.b v() throws IOException {
            Number numberW = w();
            boolean z4 = numberW instanceof Integer;
            AbstractC3748i.b bVar = AbstractC3748i.b.f30612a;
            if (z4) {
                return bVar;
            }
            if (numberW instanceof Long) {
                return AbstractC3748i.b.b;
            }
            if (numberW instanceof Double) {
                return AbstractC3748i.b.e;
            }
            if (numberW instanceof BigDecimal) {
                return AbstractC3748i.b.f30614f;
            }
            if (numberW instanceof BigInteger) {
                return AbstractC3748i.b.f30613c;
            }
            if (numberW instanceof Float) {
                return AbstractC3748i.b.d;
            }
            if (numberW instanceof Short) {
                return bVar;
            }
            return null;
        }

        @Override // z6.AbstractC3748i
        public final Number w() throws IOException {
            EnumC3751l enumC3751l = this.f892c;
            if (enumC3751l == null || !enumC3751l.f30635g) {
                throw new C3747h(this, "Current token (" + this.f892c + ") not numeric, cannot use numeric value accessors");
            }
            Object objR0 = r0();
            if (objR0 instanceof Number) {
                return (Number) objR0;
            }
            if (objR0 instanceof String) {
                String str = (String) objR0;
                return str.indexOf(46) >= 0 ? Double.valueOf(C6.g.d(str, R(EnumC3756q.USE_FAST_DOUBLE_PARSER))) : Long.valueOf(C6.g.h(str));
            }
            if (objR0 == null) {
                return null;
            }
            throw new IllegalStateException("Internal error: entry should be a Number, but is of type ".concat(objR0.getClass().getName()));
        }

        @Override // z6.AbstractC3748i
        public final Object y() {
            return this.f11409p.c(this.f11410q);
        }

        @Override // z6.AbstractC3748i
        public final AbstractC3750k z() {
            return this.f11411r;
        }
    }

    public static final class b {
        public static final EnumC3751l[] e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f11415a;
        public long b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object[] f11416c = new Object[16];
        public TreeMap<Integer, Object> d;

        static {
            EnumC3751l[] enumC3751lArr = new EnumC3751l[16];
            e = enumC3751lArr;
            EnumC3751l[] enumC3751lArrValues = EnumC3751l.values();
            System.arraycopy(enumC3751lArrValues, 1, enumC3751lArr, 1, Math.min(15, enumC3751lArrValues.length - 1));
        }

        public final b a(int i10, EnumC3751l enumC3751l) {
            if (i10 >= 16) {
                b bVar = new b();
                this.f11415a = bVar;
                bVar.b = ((long) enumC3751l.ordinal()) | bVar.b;
                return this.f11415a;
            }
            long jOrdinal = enumC3751l.ordinal();
            if (i10 > 0) {
                jOrdinal <<= i10 << 2;
            }
            this.b |= jOrdinal;
            return null;
        }

        public final void b(int i10, Object obj, Object obj2) {
            if (this.d == null) {
                this.d = new TreeMap<>();
            }
            if (obj != null) {
                this.d.put(Integer.valueOf(i10 + i10 + 1), obj);
            }
            if (obj2 != null) {
                this.d.put(Integer.valueOf(i10 + i10), obj2);
            }
        }

        public final Object c(int i10) {
            TreeMap<Integer, Object> treeMap = this.d;
            if (treeMap == null) {
                return null;
            }
            return treeMap.get(Integer.valueOf(i10 + i10 + 1));
        }

        public final EnumC3751l d(int i10) {
            long j10 = this.b;
            if (i10 > 0) {
                j10 >>= i10 << 2;
            }
            return e[((int) j10) & 15];
        }
    }

    static {
        int i10 = 0;
        for (AbstractC3745f.a aVar : AbstractC3745f.a.values()) {
            if (aVar.f30588a) {
                i10 |= aVar.b;
            }
        }
        f11394p = i10;
    }

    @Override // z6.AbstractC3745f
    public final void A(BigInteger bigInteger) throws IOException {
        if (bigInteger == null) {
            t();
        } else {
            V(bigInteger, EnumC3751l.VALUE_NUMBER_INT);
        }
    }

    @Override // z6.AbstractC3745f
    public final void B(short s9) throws IOException {
        V(Short.valueOf(s9), EnumC3751l.VALUE_NUMBER_INT);
    }

    @Override // z6.AbstractC3745f
    public final void C(Object obj) throws IOException {
        if (obj == null) {
            t();
            return;
        }
        if (obj.getClass() == byte[].class || (obj instanceof y)) {
            V(obj, EnumC3751l.VALUE_EMBEDDED_OBJECT);
            return;
        }
        AbstractC3752m abstractC3752m = this.b;
        if (abstractC3752m == null) {
            V(obj, EnumC3751l.VALUE_EMBEDDED_OBJECT);
        } else {
            abstractC3752m.a(this, obj);
        }
    }

    @Override // z6.AbstractC3745f
    public final void D(Object obj) {
        this.f11403m = obj;
        this.f11404n = true;
    }

    @Override // z6.AbstractC3745f
    public final void E(String str) throws IOException {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // z6.AbstractC3745f
    public final void F(InterfaceC3754o interfaceC3754o) throws IOException {
        throw new UnsupportedOperationException("Called operation not supported for TokenBuffer");
    }

    @Override // z6.AbstractC3745f
    public final void G(String str) throws IOException {
        EnumC3751l enumC3751l = EnumC3751l.VALUE_EMBEDDED_OBJECT;
        y yVar = new y();
        yVar.f11457a = str;
        V(yVar, enumC3751l);
    }

    @Override // z6.AbstractC3745f
    public final void I() throws IOException {
        this.f11405o.l();
        U(EnumC3751l.START_ARRAY);
        F6.f fVar = this.f11405o;
        F6.f fVar2 = fVar.e;
        if (fVar2 == null) {
            F6.b bVar = fVar.d;
            fVar2 = new F6.f(1, fVar, bVar != null ? bVar.a() : null);
            fVar.e = fVar2;
        } else {
            fVar2.f30617a = 1;
            fVar2.b = -1;
            fVar2.f2779f = null;
            fVar2.f2781h = false;
            fVar2.f2780g = null;
            F6.b bVar2 = fVar2.d;
            if (bVar2 != null) {
                bVar2.b = null;
                bVar2.f2762c = null;
                bVar2.d = null;
            }
        }
        this.f11405o = fVar2;
    }

    @Override // z6.AbstractC3745f
    public final void J(Object obj) throws IOException {
        this.f11405o.l();
        U(EnumC3751l.START_ARRAY);
        this.f11405o = this.f11405o.i(obj);
    }

    @Override // z6.AbstractC3745f
    public final void K(Object obj) throws IOException {
        this.f11405o.l();
        U(EnumC3751l.START_ARRAY);
        this.f11405o = this.f11405o.i(obj);
    }

    @Override // z6.AbstractC3745f
    public final void L() throws IOException {
        this.f11405o.l();
        U(EnumC3751l.START_OBJECT);
        F6.f fVar = this.f11405o;
        F6.f fVar2 = fVar.e;
        if (fVar2 == null) {
            F6.b bVar = fVar.d;
            fVar2 = new F6.f(2, fVar, bVar != null ? bVar.a() : null);
            fVar.e = fVar2;
        } else {
            fVar2.f30617a = 2;
            fVar2.b = -1;
            fVar2.f2779f = null;
            fVar2.f2781h = false;
            fVar2.f2780g = null;
            F6.b bVar2 = fVar2.d;
            if (bVar2 != null) {
                bVar2.b = null;
                bVar2.f2762c = null;
                bVar2.d = null;
            }
        }
        this.f11405o = fVar2;
    }

    @Override // z6.AbstractC3745f
    public final void M(Object obj) throws IOException {
        this.f11405o.l();
        U(EnumC3751l.START_OBJECT);
        this.f11405o = this.f11405o.j(obj);
    }

    @Override // z6.AbstractC3745f
    public final void N(Object obj) throws IOException {
        this.f11405o.l();
        U(EnumC3751l.START_OBJECT);
        this.f11405o = this.f11405o.j(obj);
    }

    @Override // z6.AbstractC3745f
    public final void O(String str) throws IOException {
        if (str == null) {
            t();
        } else {
            V(str, EnumC3751l.VALUE_STRING);
        }
    }

    @Override // z6.AbstractC3745f
    public final void P(InterfaceC3754o interfaceC3754o) throws IOException {
        if (interfaceC3754o == null) {
            t();
        } else {
            V(interfaceC3754o, EnumC3751l.VALUE_STRING);
        }
    }

    @Override // z6.AbstractC3745f
    public final void Q(char[] cArr, int i10, int i11) throws IOException {
        O(new String(cArr, i10, i11));
    }

    @Override // z6.AbstractC3745f
    public final void R(Object obj) {
        this.f11402l = obj;
        this.f11404n = true;
    }

    public final void S(Object obj) {
        b bVar = null;
        if (this.f11404n) {
            b bVar2 = this.f11400j;
            int i10 = this.f11401k;
            EnumC3751l enumC3751l = EnumC3751l.FIELD_NAME;
            Object obj2 = this.f11403m;
            Object obj3 = this.f11402l;
            if (i10 < 16) {
                bVar2.f11416c[i10] = obj;
                long jOrdinal = enumC3751l.ordinal();
                if (i10 > 0) {
                    jOrdinal <<= i10 << 2;
                }
                bVar2.b = jOrdinal | bVar2.b;
                bVar2.b(i10, obj2, obj3);
            } else {
                bVar2.getClass();
                b bVar3 = new b();
                bVar2.f11415a = bVar3;
                bVar3.f11416c[0] = obj;
                bVar3.b = ((long) enumC3751l.ordinal()) | bVar3.b;
                bVar3.b(0, obj2, obj3);
                bVar = bVar2.f11415a;
            }
        } else {
            b bVar4 = this.f11400j;
            int i11 = this.f11401k;
            EnumC3751l enumC3751l2 = EnumC3751l.FIELD_NAME;
            if (i11 < 16) {
                bVar4.f11416c[i11] = obj;
                long jOrdinal2 = enumC3751l2.ordinal();
                if (i11 > 0) {
                    jOrdinal2 <<= i11 << 2;
                }
                bVar4.b |= jOrdinal2;
            } else {
                bVar4.getClass();
                b bVar5 = new b();
                bVar4.f11415a = bVar5;
                bVar5.f11416c[0] = obj;
                bVar5.b = ((long) enumC3751l2.ordinal()) | bVar5.b;
                bVar = bVar4.f11415a;
            }
        }
        if (bVar == null) {
            this.f11401k++;
        } else {
            this.f11400j = bVar;
            this.f11401k = 1;
        }
    }

    public final void T(StringBuilder sb2) {
        Object objC = this.f11400j.c(this.f11401k - 1);
        if (objC != null) {
            sb2.append("[objectId=");
            sb2.append(String.valueOf(objC));
            sb2.append(']');
        }
        b bVar = this.f11400j;
        int i10 = this.f11401k - 1;
        TreeMap<Integer, Object> treeMap = bVar.d;
        Object obj = treeMap == null ? null : treeMap.get(Integer.valueOf(i10 + i10));
        if (obj != null) {
            sb2.append("[typeId=");
            sb2.append(String.valueOf(obj));
            sb2.append(']');
        }
    }

    public final void U(EnumC3751l enumC3751l) {
        b bVarA;
        if (this.f11404n) {
            b bVar = this.f11400j;
            int i10 = this.f11401k;
            Object obj = this.f11403m;
            Object obj2 = this.f11402l;
            bVar.getClass();
            if (i10 < 16) {
                long jOrdinal = enumC3751l.ordinal();
                if (i10 > 0) {
                    jOrdinal <<= i10 << 2;
                }
                bVar.b = jOrdinal | bVar.b;
                bVar.b(i10, obj, obj2);
                bVarA = null;
            } else {
                b bVar2 = new b();
                bVar.f11415a = bVar2;
                bVar2.b = ((long) enumC3751l.ordinal()) | bVar2.b;
                bVar2.b(0, obj, obj2);
                bVarA = bVar.f11415a;
            }
        } else {
            bVarA = this.f11400j.a(this.f11401k, enumC3751l);
        }
        if (bVarA == null) {
            this.f11401k++;
        } else {
            this.f11400j = bVarA;
            this.f11401k = 1;
        }
    }

    public final void V(Object obj, EnumC3751l enumC3751l) {
        this.f11405o.l();
        b bVar = null;
        if (this.f11404n) {
            b bVar2 = this.f11400j;
            int i10 = this.f11401k;
            Object obj2 = this.f11403m;
            Object obj3 = this.f11402l;
            if (i10 < 16) {
                bVar2.f11416c[i10] = obj;
                long jOrdinal = enumC3751l.ordinal();
                if (i10 > 0) {
                    jOrdinal <<= i10 << 2;
                }
                bVar2.b = jOrdinal | bVar2.b;
                bVar2.b(i10, obj2, obj3);
            } else {
                bVar2.getClass();
                b bVar3 = new b();
                bVar2.f11415a = bVar3;
                bVar3.f11416c[0] = obj;
                bVar3.b = ((long) enumC3751l.ordinal()) | bVar3.b;
                bVar3.b(0, obj2, obj3);
                bVar = bVar2.f11415a;
            }
        } else {
            b bVar4 = this.f11400j;
            int i11 = this.f11401k;
            if (i11 < 16) {
                bVar4.f11416c[i11] = obj;
                long jOrdinal2 = enumC3751l.ordinal();
                if (i11 > 0) {
                    jOrdinal2 <<= i11 << 2;
                }
                bVar4.b = jOrdinal2 | bVar4.b;
            } else {
                bVar4.getClass();
                b bVar5 = new b();
                bVar4.f11415a = bVar5;
                bVar5.f11416c[0] = obj;
                bVar5.b = ((long) enumC3751l.ordinal()) | bVar5.b;
                bVar = bVar4.f11415a;
            }
        }
        if (bVar == null) {
            this.f11401k++;
        } else {
            this.f11400j = bVar;
            this.f11401k = 1;
        }
    }

    public final void W(EnumC3751l enumC3751l) {
        b bVarA;
        this.f11405o.l();
        if (this.f11404n) {
            b bVar = this.f11400j;
            int i10 = this.f11401k;
            Object obj = this.f11403m;
            Object obj2 = this.f11402l;
            bVar.getClass();
            if (i10 < 16) {
                long jOrdinal = enumC3751l.ordinal();
                if (i10 > 0) {
                    jOrdinal <<= i10 << 2;
                }
                bVar.b = jOrdinal | bVar.b;
                bVar.b(i10, obj, obj2);
                bVarA = null;
            } else {
                b bVar2 = new b();
                bVar.f11415a = bVar2;
                bVar2.b = ((long) enumC3751l.ordinal()) | bVar2.b;
                bVar2.b(0, obj, obj2);
                bVarA = bVar.f11415a;
            }
        } else {
            bVarA = this.f11400j.a(this.f11401k, enumC3751l);
        }
        if (bVarA == null) {
            this.f11401k++;
        } else {
            this.f11400j = bVarA;
            this.f11401k = 1;
        }
    }

    public final void X(AbstractC3748i abstractC3748i) throws IOException {
        Object objH = abstractC3748i.H();
        this.f11402l = objH;
        if (objH != null) {
            this.f11404n = true;
        }
        Object objY = abstractC3748i.y();
        this.f11403m = objY;
        if (objY != null) {
            this.f11404n = true;
        }
    }

    public final void Y(AbstractC3748i abstractC3748i) throws IOException {
        int i10 = 1;
        while (true) {
            EnumC3751l enumC3751lY = abstractC3748i.Y();
            if (enumC3751lY == null) {
                return;
            }
            int iOrdinal = enumC3751lY.ordinal();
            if (iOrdinal == 1) {
                if (this.f11397g) {
                    X(abstractC3748i);
                }
                L();
            } else if (iOrdinal == 2) {
                q();
                i10--;
                if (i10 == 0) {
                    return;
                }
            } else if (iOrdinal == 3) {
                if (this.f11397g) {
                    X(abstractC3748i);
                }
                I();
            } else if (iOrdinal == 4) {
                p();
                i10--;
                if (i10 == 0) {
                    return;
                }
            } else if (iOrdinal != 5) {
                Z(abstractC3748i, enumC3751lY);
            } else {
                if (this.f11397g) {
                    X(abstractC3748i);
                }
                r(abstractC3748i.d());
            }
            i10++;
        }
    }

    public final void Z(AbstractC3748i abstractC3748i, EnumC3751l enumC3751l) throws IOException {
        if (this.f11397g) {
            X(abstractC3748i);
        }
        switch (enumC3751l.ordinal()) {
            case 6:
                C(abstractC3748i.r());
                return;
            case 7:
                if (abstractC3748i.O()) {
                    Q(abstractC3748i.D(), abstractC3748i.F(), abstractC3748i.E());
                    return;
                } else {
                    O(abstractC3748i.C());
                    return;
                }
            case 8:
                int iOrdinal = abstractC3748i.v().ordinal();
                if (iOrdinal == 0) {
                    w(abstractC3748i.t());
                    return;
                } else if (iOrdinal != 2) {
                    x(abstractC3748i.u());
                    return;
                } else {
                    A(abstractC3748i.g());
                    return;
                }
            case 9:
                if (this.f11398h) {
                    z(abstractC3748i.p());
                    return;
                } else {
                    V(abstractC3748i.x(), EnumC3751l.VALUE_NUMBER_FLOAT);
                    return;
                }
            case 10:
                n(true);
                return;
            case 11:
                n(false);
                return;
            case 12:
                t();
                return;
            default:
                throw new RuntimeException("Internal error: unexpected token: " + enumC3751l);
        }
    }

    public final void a0(C c6) throws IOException {
        if (!this.e) {
            this.e = c6.e;
        }
        if (!this.f11396f) {
            this.f11396f = c6.f11396f;
        }
        this.f11397g = this.e || this.f11396f;
        a aVarC0 = c6.c0(c6.b);
        while (aVarC0.Y() != null) {
            d0(aVarC0);
        }
    }

    public final a b0(AbstractC3748i abstractC3748i) {
        a aVar = new a(this.f11399i, abstractC3748i.k(), this.e, this.f11396f, this.f11395c);
        aVar.f11414u = abstractC3748i.G();
        return aVar;
    }

    @Override // z6.AbstractC3745f
    public final boolean c() {
        return this.f11396f;
    }

    public final a c0(AbstractC3752m abstractC3752m) {
        return new a(this.f11399i, abstractC3752m, this.e, this.f11396f, this.f11395c);
    }

    @Override // z6.AbstractC3745f, java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
    }

    @Override // z6.AbstractC3745f
    public final boolean d() {
        return this.e;
    }

    public final void d0(AbstractC3748i abstractC3748i) throws IOException {
        EnumC3751l enumC3751lE = abstractC3748i.e();
        if (enumC3751lE == EnumC3751l.FIELD_NAME) {
            if (this.f11397g) {
                X(abstractC3748i);
            }
            r(abstractC3748i.d());
            enumC3751lE = abstractC3748i.Y();
        } else if (enumC3751lE == null) {
            throw new IllegalStateException("No token available from argument `JsonParser`");
        }
        int iOrdinal = enumC3751lE.ordinal();
        if (iOrdinal == 1) {
            if (this.f11397g) {
                X(abstractC3748i);
            }
            L();
            Y(abstractC3748i);
            return;
        }
        if (iOrdinal == 2) {
            q();
            return;
        }
        if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                Z(abstractC3748i, enumC3751lE);
                return;
            } else {
                p();
                return;
            }
        }
        if (this.f11397g) {
            X(abstractC3748i);
        }
        I();
        Y(abstractC3748i);
    }

    @Override // z6.AbstractC3745f
    public final AbstractC3745f e(AbstractC3745f.a aVar) {
        this.d = (~aVar.b) & this.d;
        return this;
    }

    @Override // z6.AbstractC3745f
    public final int f() {
        return this.d;
    }

    @Override // z6.AbstractC3745f, java.io.Flushable
    public final void flush() throws IOException {
    }

    @Override // z6.AbstractC3745f
    public final F6.f g() {
        return this.f11405o;
    }

    @Override // z6.AbstractC3745f
    public final boolean h(AbstractC3745f.a aVar) {
        return (this.d & aVar.b) != 0;
    }

    @Override // z6.AbstractC3745f
    public final void i(int i10, int i11) {
        this.d = (i10 & i11) | (this.d & (~i11));
    }

    @Override // z6.AbstractC3745f
    @Deprecated
    public final AbstractC3745f k(int i10) {
        this.d = i10;
        return this;
    }

    @Override // z6.AbstractC3745f
    public final int l(C3740a c3740a, g gVar, int i10) {
        throw new UnsupportedOperationException();
    }

    @Override // z6.AbstractC3745f
    public final void m(C3740a c3740a, byte[] bArr, int i10, int i11) throws IOException {
        byte[] bArr2 = new byte[i11];
        System.arraycopy(bArr, i10, bArr2, 0, i11);
        C(bArr2);
    }

    @Override // z6.AbstractC3745f
    public final void n(boolean z4) throws IOException {
        W(z4 ? EnumC3751l.VALUE_TRUE : EnumC3751l.VALUE_FALSE);
    }

    @Override // z6.AbstractC3745f
    public final void o(Object obj) throws IOException {
        V(obj, EnumC3751l.VALUE_EMBEDDED_OBJECT);
    }

    @Override // z6.AbstractC3745f
    public final void p() throws IOException {
        b bVarA = this.f11400j.a(this.f11401k, EnumC3751l.END_ARRAY);
        if (bVarA == null) {
            this.f11401k++;
        } else {
            this.f11400j = bVarA;
            this.f11401k = 1;
        }
        F6.f fVar = this.f11405o.f2778c;
        if (fVar != null) {
            this.f11405o = fVar;
        }
    }

    @Override // z6.AbstractC3745f
    public final void q() throws IOException {
        b bVarA = this.f11400j.a(this.f11401k, EnumC3751l.END_OBJECT);
        if (bVarA == null) {
            this.f11401k++;
        } else {
            this.f11400j = bVarA;
            this.f11401k = 1;
        }
        F6.f fVar = this.f11405o.f2778c;
        if (fVar != null) {
            this.f11405o = fVar;
        }
    }

    @Override // z6.AbstractC3745f
    public final void r(String str) throws IOException {
        this.f11405o.k(str);
        S(str);
    }

    @Override // z6.AbstractC3745f
    public final void s(InterfaceC3754o interfaceC3754o) throws IOException {
        this.f11405o.k(interfaceC3754o.getValue());
        S(interfaceC3754o);
    }

    @Override // z6.AbstractC3745f
    public final void t() throws IOException {
        W(EnumC3751l.VALUE_NULL);
    }

    public final String toString() {
        StringBuilder sbG = androidx.constraintlayout.core.a.g("[TokenBuffer: ");
        a aVarC0 = c0(this.b);
        int i10 = 0;
        boolean z4 = this.e || this.f11396f;
        while (true) {
            try {
                EnumC3751l enumC3751lY = aVarC0.Y();
                if (enumC3751lY == null) {
                    break;
                }
                if (z4) {
                    T(sbG);
                }
                if (i10 < 100) {
                    if (i10 > 0) {
                        sbG.append(", ");
                    }
                    sbG.append(enumC3751lY.toString());
                    if (enumC3751lY == EnumC3751l.FIELD_NAME) {
                        sbG.append('(');
                        sbG.append(aVarC0.d());
                        sbG.append(')');
                    }
                }
                i10++;
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
        if (i10 >= 100) {
            sbG.append(" ... (truncated ");
            sbG.append(i10 - 100);
            sbG.append(" entries)");
        }
        sbG.append(']');
        return sbG.toString();
    }

    @Override // z6.AbstractC3745f
    public final void u(double d) throws IOException {
        V(Double.valueOf(d), EnumC3751l.VALUE_NUMBER_FLOAT);
    }

    @Override // z6.AbstractC3745f
    public final void v(float f10) throws IOException {
        V(Float.valueOf(f10), EnumC3751l.VALUE_NUMBER_FLOAT);
    }

    @Override // z6.AbstractC3745f
    public final void w(int i10) throws IOException {
        V(Integer.valueOf(i10), EnumC3751l.VALUE_NUMBER_INT);
    }

    @Override // z6.AbstractC3745f
    public final void x(long j10) throws IOException {
        V(Long.valueOf(j10), EnumC3751l.VALUE_NUMBER_INT);
    }

    @Override // z6.AbstractC3745f
    public final void y(String str) throws IOException {
        V(str, EnumC3751l.VALUE_NUMBER_FLOAT);
    }

    @Override // z6.AbstractC3745f
    public final void z(BigDecimal bigDecimal) throws IOException {
        if (bigDecimal == null) {
            t();
        } else {
            V(bigDecimal, EnumC3751l.VALUE_NUMBER_FLOAT);
        }
    }
}
