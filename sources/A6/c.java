package A6;

import A.B2;
import A.C0594m2;
import A.N2;
import A.Q;
import C6.d;
import C6.g;
import K2.j;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3748i;
import z6.C3746g;
import z6.C3747h;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class c extends AbstractC3748i {
    public static final byte[] d = new byte[0];
    public static final BigInteger e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigInteger f885f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final BigInteger f886g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final BigInteger f887h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final BigDecimal f888i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final BigDecimal f889j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final BigDecimal f890k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final BigDecimal f891l;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public EnumC3751l f892c;

    static {
        BigInteger bigIntegerValueOf = BigInteger.valueOf(-2147483648L);
        e = bigIntegerValueOf;
        BigInteger bigIntegerValueOf2 = BigInteger.valueOf(2147483647L);
        f885f = bigIntegerValueOf2;
        BigInteger bigIntegerValueOf3 = BigInteger.valueOf(Long.MIN_VALUE);
        f886g = bigIntegerValueOf3;
        BigInteger bigIntegerValueOf4 = BigInteger.valueOf(Long.MAX_VALUE);
        f887h = bigIntegerValueOf4;
        f888i = new BigDecimal(bigIntegerValueOf3);
        f889j = new BigDecimal(bigIntegerValueOf4);
        f890k = new BigDecimal(bigIntegerValueOf);
        f891l = new BigDecimal(bigIntegerValueOf2);
    }

    public c(int i10) {
        this.f30593a = i10;
    }

    public static final String d0(int i10) {
        char c6 = (char) i10;
        if (Character.isISOControl(c6)) {
            return j.g(i10, "(CTRL-CHAR, code ", ")");
        }
        if (i10 > 255) {
            StringBuilder sb2 = new StringBuilder("'");
            sb2.append(c6);
            sb2.append("' (code ");
            sb2.append(i10);
            sb2.append(" / 0x");
            return C0594m2.h(sb2, ")", i10);
        }
        return "'" + c6 + "' (code " + i10 + ")";
    }

    public static String f0(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[Integer with %d digits]", Integer.valueOf(length));
    }

    public static String g0(String str) {
        int length = str.length();
        if (length < 1000) {
            return str;
        }
        if (str.startsWith("-")) {
            length--;
        }
        return String.format("[number with %d characters]", Integer.valueOf(length));
    }

    @Override // z6.AbstractC3748i
    public C3746g G() {
        return l();
    }

    @Override // z6.AbstractC3748i
    public int I() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        return (enumC3751l == EnumC3751l.VALUE_NUMBER_INT || enumC3751l == EnumC3751l.VALUE_NUMBER_FLOAT) ? t() : J();
    }

    @Override // z6.AbstractC3748i
    public int J() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.VALUE_NUMBER_INT || enumC3751l == EnumC3751l.VALUE_NUMBER_FLOAT) {
            return t();
        }
        if (enumC3751l != null) {
            int i10 = enumC3751l.d;
            if (i10 == 6) {
                String strC = C();
                if ("null".equals(strC)) {
                    return 0;
                }
                return g.a(strC);
            }
            if (i10 == 9) {
                return 1;
            }
            if (i10 == 12) {
                Object objR = r();
                if (objR instanceof Number) {
                    return ((Number) objR).intValue();
                }
            }
        }
        return 0;
    }

    @Override // z6.AbstractC3748i
    public final long K() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        return (enumC3751l == EnumC3751l.VALUE_NUMBER_INT || enumC3751l == EnumC3751l.VALUE_NUMBER_FLOAT) ? u() : L();
    }

    @Override // z6.AbstractC3748i
    public final long L() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.VALUE_NUMBER_INT || enumC3751l == EnumC3751l.VALUE_NUMBER_FLOAT) {
            return u();
        }
        if (enumC3751l != null) {
            int i10 = enumC3751l.d;
            if (i10 == 6) {
                String strC = C();
                if ("null".equals(strC)) {
                    return 0L;
                }
                return g.b(strC);
            }
            if (i10 == 9) {
                return 1L;
            }
            if (i10 == 12) {
                Object objR = r();
                if (objR instanceof Number) {
                    return ((Number) objR).longValue();
                }
            }
        }
        return 0L;
    }

    @Override // z6.AbstractC3748i
    public String M() throws IOException {
        return N();
    }

    @Override // z6.AbstractC3748i
    public String N() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.VALUE_STRING) {
            return C();
        }
        if (enumC3751l == EnumC3751l.FIELD_NAME) {
            return m();
        }
        if (enumC3751l == null || enumC3751l == EnumC3751l.VALUE_NULL || !enumC3751l.f30636h) {
            return null;
        }
        return C();
    }

    @Override // z6.AbstractC3748i
    public final boolean P(EnumC3751l enumC3751l) {
        return this.f892c == enumC3751l;
    }

    @Override // z6.AbstractC3748i
    public final boolean Q() {
        EnumC3751l enumC3751l = this.f892c;
        return enumC3751l != null && enumC3751l.d == 5;
    }

    @Override // z6.AbstractC3748i
    public final boolean S() {
        return this.f892c == EnumC3751l.VALUE_NUMBER_INT;
    }

    @Override // z6.AbstractC3748i
    public final boolean T() {
        return this.f892c == EnumC3751l.START_ARRAY;
    }

    @Override // z6.AbstractC3748i
    public final boolean U() {
        return this.f892c == EnumC3751l.START_OBJECT;
    }

    @Override // z6.AbstractC3748i
    public final void c() {
        if (this.f892c != null) {
            this.f892c = null;
        }
    }

    @Override // z6.AbstractC3748i
    public AbstractC3748i c0() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l != EnumC3751l.START_OBJECT && enumC3751l != EnumC3751l.START_ARRAY) {
            return this;
        }
        int i10 = 1;
        while (true) {
            EnumC3751l enumC3751lY = Y();
            if (enumC3751lY == null) {
                e0();
                return this;
            }
            if (enumC3751lY.e) {
                i10++;
            } else if (enumC3751lY.f30634f) {
                i10--;
                if (i10 == 0) {
                    return this;
                }
            } else if (enumC3751lY == EnumC3751l.NOT_AVAILABLE) {
                throw new C3747h(this, Q.e("Not enough content available for `skipChildren()`: non-blocking parser? (", getClass().getName(), ")"));
            }
        }
    }

    @Override // z6.AbstractC3748i
    public final EnumC3751l e() {
        return this.f892c;
    }

    public abstract void e0() throws C3747h;

    @Override // z6.AbstractC3748i
    public final int f() {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == null) {
            return 0;
        }
        return enumC3751l.d;
    }

    public final void h0(String str) throws C3747h {
        throw new C3747h(this, str);
    }

    public final void i0() throws C3747h {
        j0(" in " + this.f892c);
        throw null;
    }

    public final void j0(String str) throws C3747h {
        throw new d(this, N2.g("Unexpected end-of-input", str));
    }

    public final void k0(EnumC3751l enumC3751l) throws C3747h {
        j0(enumC3751l != EnumC3751l.VALUE_STRING ? (enumC3751l == EnumC3751l.VALUE_NUMBER_INT || enumC3751l == EnumC3751l.VALUE_NUMBER_FLOAT) ? " in a Number value" : " in a value" : " in a String value");
        throw null;
    }

    public final void l0(int i10, String str) throws C3747h {
        if (i10 < 0) {
            i0();
            throw null;
        }
        String strE = Q.e("Unexpected character (", d0(i10), ")");
        if (str != null) {
            strE = B2.g(strE, ": ", str);
        }
        h0(strE);
        throw null;
    }

    @Override // z6.AbstractC3748i
    public String m() {
        return d();
    }

    public final void m0(int i10, String str) throws C3747h {
        h0(Q.e("Unexpected character (", d0(i10), ") in numeric value") + ": " + str);
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final EnumC3751l n() {
        return this.f892c;
    }

    public final void n0(int i10) throws C3747h {
        h0("Illegal character (" + d0((char) i10) + "): only regular white space (\\r, \\n, \\t) is allowed between tokens");
        throw null;
    }

    @Override // z6.AbstractC3748i
    @Deprecated
    public final int o() {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == null) {
            return 0;
        }
        return enumC3751l.d;
    }

    public final void o0() throws IOException {
        throw new B6.a(this, String.format("Numeric value (%s) out of range of int (%d - %s)", f0(C()), Integer.MIN_VALUE, Integer.MAX_VALUE));
    }

    public final void p0() throws IOException {
        q0(C());
        throw null;
    }

    public final void q0(String str) throws IOException {
        throw new B6.a(this, String.format("Numeric value (%s) out of range of long (%d - %s)", f0(str), Long.MIN_VALUE, Long.MAX_VALUE));
    }
}
