package A6;

import A.B2;
import A.C0594m2;
import A3.C0671c2;
import C6.g;
import F6.d;
import I6.i;
import I6.n;
import I6.p;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Arrays;
import org.apache.xmlbeans.impl.schema.SoapEncSchemaTypeSystem;
import z6.AbstractC3748i;
import z6.AbstractC3750k;
import z6.C3740a;
import z6.C3746g;
import z6.C3747h;
import z6.C3749j;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b extends c {

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final i<EnumC3755p> f857l0 = AbstractC3748i.b;

    /* JADX INFO: renamed from: V, reason: collision with root package name */
    public final n f858V;

    /* JADX INFO: renamed from: W, reason: collision with root package name */
    public char[] f859W;

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public boolean f860Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public I6.c f861Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public byte[] f862a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public int f863b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public int f864c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public long f865d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public float f866e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public double f867f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public BigInteger f868g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public BigDecimal f869h0;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public String f870i0;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public boolean f871j0;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public int f872k0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C6.c f873m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f874n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f875o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f876p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f877q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public int f878r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public int f879s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public long f880t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f881u;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public int f882w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public d f883x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public EnumC3751l f884y;

    public b(C6.c cVar, int i10) {
        super(i10);
        this.f878r = 1;
        this.f881u = 1;
        this.f863b0 = 0;
        this.f873m = cVar;
        this.f858V = new n(cVar.e);
        this.f883x = new d(null, AbstractC3748i.a.STRICT_DUPLICATE_DETECTION.a(i10) ? new F6.b(this) : null, 0, 1, 0);
    }

    public static int[] H0(int i10, int[] iArr) {
        return iArr == null ? new int[i10] : Arrays.copyOf(iArr, iArr.length + i10);
    }

    public static IllegalArgumentException I0(C3740a c3740a, int i10, int i11, String str) throws IllegalArgumentException {
        String strH;
        if (i10 <= 32) {
            strH = String.format("Illegal white space character (code 0x%s) as character #%d of 4-char base64 unit: can only used between units", Integer.toHexString(i10), Integer.valueOf(i11 + 1));
        } else if (i10 == c3740a.e) {
            strH = "Unexpected padding character ('" + c3740a.e + "') as character #" + (i11 + 1) + " of 4-char base64 unit: padding only legal as 3rd or 4th character";
        } else if (!Character.isDefined(i10) || Character.isISOControl(i10)) {
            strH = C0594m2.h(new StringBuilder("Illegal character (code 0x"), ") in base64 content", i10);
        } else {
            strH = "Illegal character '" + ((char) i10) + "' (code 0x" + Integer.toHexString(i10) + ") in base64 content";
        }
        if (str != null) {
            strH = B2.g(strH, ": ", str);
        }
        return new IllegalArgumentException(strH);
    }

    public final int A0() throws IOException {
        if (this.f874n) {
            h0("Internal error: _parseNumericValue called when parser instance closed");
            throw null;
        }
        if (this.f892c != EnumC3751l.VALUE_NUMBER_INT || this.f872k0 > 9) {
            B0(1);
            if ((this.f863b0 & 1) == 0) {
                G0();
            }
            return this.f864c0;
        }
        int iF = this.f858V.f(this.f871j0);
        this.f864c0 = iF;
        this.f863b0 = 1;
        return iF;
    }

    public final void B0(int i10) throws IOException {
        long jI;
        long jI2;
        char[] cArr;
        if (this.f874n) {
            h0("Internal error: _parseNumericValue called when parser instance closed");
            throw null;
        }
        EnumC3751l enumC3751l = this.f892c;
        EnumC3751l enumC3751l2 = EnumC3751l.VALUE_NUMBER_INT;
        n nVar = this.f858V;
        if (enumC3751l != enumC3751l2) {
            if (enumC3751l != EnumC3751l.VALUE_NUMBER_FLOAT) {
                throw new C3747h(this, "Current token (" + enumC3751l + ") not numeric, can not use numeric value accessors");
            }
            try {
                if (i10 == 16) {
                    this.f869h0 = null;
                    this.f870i0 = nVar.g();
                    this.f863b0 = 16;
                } else if (i10 == 32) {
                    this.f866e0 = g.e(nVar.g(), AbstractC3748i.a.USE_FAST_DOUBLE_PARSER.a(this.f30593a));
                    this.f863b0 = 32;
                } else {
                    this.f867f0 = g.d(nVar.g(), AbstractC3748i.a.USE_FAST_DOUBLE_PARSER.a(this.f30593a));
                    this.f863b0 = 8;
                }
                return;
            } catch (NumberFormatException e) {
                C3747h c3747h = new C3747h("Malformed numeric value (" + c.g0(nVar.g()) + ")", l(), e);
                c3747h.b = this;
                throw c3747h;
            }
        }
        int i11 = this.f872k0;
        if (i11 <= 9) {
            this.f864c0 = nVar.f(this.f871j0);
            this.f863b0 = 1;
            return;
        }
        int i12 = 0;
        if (i11 <= 18) {
            boolean z4 = this.f871j0;
            int i13 = nVar.f3720c;
            if (i13 < 0 || (cArr = nVar.b) == null) {
                if (z4) {
                    jI2 = g.i(nVar.f3723h, 1, nVar.f3724i - 1);
                    jI = -jI2;
                } else {
                    jI = g.i(nVar.f3723h, 0, nVar.f3724i);
                }
            } else if (z4) {
                jI2 = g.i(cArr, i13 + 1, nVar.d - 1);
                jI = -jI2;
            } else {
                jI = g.i(cArr, i13, nVar.d);
            }
            if (i11 == 10) {
                if (this.f871j0) {
                    if (jI >= -2147483648L) {
                        this.f864c0 = (int) jI;
                        this.f863b0 = 1;
                        return;
                    }
                } else if (jI <= 2147483647L) {
                    this.f864c0 = (int) jI;
                    this.f863b0 = 1;
                    return;
                }
            }
            this.f865d0 = jI;
            this.f863b0 = 2;
            return;
        }
        String strG = nVar.g();
        try {
            int i14 = this.f872k0;
            char[] cArrL = nVar.l();
            int i15 = nVar.f3720c;
            if (i15 < 0) {
                i15 = 0;
            }
            boolean z7 = this.f871j0;
            if (z7) {
                i15++;
            }
            String str = z7 ? g.f1686a : g.b;
            int length = str.length();
            if (i14 >= length) {
                if (i14 <= length) {
                    while (true) {
                        if (i12 >= length) {
                            break;
                        }
                        int iCharAt = cArrL[i15 + i12] - str.charAt(i12);
                        if (iCharAt == 0) {
                            i12++;
                        } else if (iCharAt < 0) {
                        }
                    }
                }
                if (i10 != 1 && i10 != 2) {
                    if (i10 != 8 && i10 != 32) {
                        this.f868g0 = null;
                        this.f870i0 = strG;
                        this.f863b0 = 4;
                        return;
                    }
                    this.f867f0 = g.d(strG, AbstractC3748i.a.USE_FAST_DOUBLE_PARSER.a(this.f30593a));
                    this.f863b0 = 8;
                    return;
                }
                if (i10 == 1) {
                    throw new B6.a(this, String.format("Numeric value (%s) out of range of int (%d - %s)", c.f0(strG), Integer.MIN_VALUE, Integer.MAX_VALUE));
                }
                q0(strG);
                throw null;
            }
            this.f865d0 = Long.parseLong(strG);
            this.f863b0 = 2;
        } catch (NumberFormatException e2) {
            C3747h c3747h2 = new C3747h("Malformed numeric value (" + c.g0(strG) + ")", l(), e2);
            c3747h2.b = this;
            throw c3747h2;
        }
    }

    public abstract void C0() throws IOException;

    public final void D0(char c6, int i10) throws C3747h {
        d dVar = this.f883x;
        h0(String.format("Unexpected close marker '%s': expected '%c' (for %s starting at %s)", Character.valueOf((char) i10), Character.valueOf(c6), dVar.h(), new C3746g(s0(), -1L, -1L, dVar.f2773h, dVar.f2774i)));
        throw null;
    }

    public final void E0(int i10, String str) throws C3747h {
        if (!AbstractC3748i.a.ALLOW_UNQUOTED_CONTROL_CHARS.a(this.f30593a) || i10 > 32) {
            h0("Illegal unquoted character (" + c.d0((char) i10) + "): has to be escaped using backslash to be included in " + str);
            throw null;
        }
    }

    public final String F0() throws IOException {
        return AbstractC3748i.a.ALLOW_NON_NUMERIC_NUMBERS.a(this.f30593a) ? "(JSON String, Number (or 'NaN'/'INF'/'+INF'), Array, Object or token 'null', 'true' or 'false')" : "(JSON String, Number, Array, Object or token 'null', 'true' or 'false')";
    }

    public final void G0() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 2) != 0) {
            long j10 = this.f865d0;
            int i11 = (int) j10;
            if (i11 != j10) {
                throw new B6.a(this, String.format("Numeric value (%s) out of range of int (%d - %s)", c.f0(C()), Integer.MIN_VALUE, Integer.MAX_VALUE));
            }
            this.f864c0 = i11;
        } else if ((i10 & 4) != 0) {
            BigInteger bigIntegerX0 = x0();
            if (c.e.compareTo(bigIntegerX0) > 0 || c.f885f.compareTo(bigIntegerX0) < 0) {
                o0();
                throw null;
            }
            this.f864c0 = bigIntegerX0.intValue();
        } else if ((i10 & 8) != 0) {
            double d = this.f867f0;
            if (d < -2.147483648E9d || d > 2.147483647E9d) {
                o0();
                throw null;
            }
            this.f864c0 = (int) d;
        } else {
            if ((i10 & 16) == 0) {
                p.c();
                throw null;
            }
            BigDecimal bigDecimalW0 = w0();
            if (c.f890k.compareTo(bigDecimalW0) > 0 || c.f891l.compareTo(bigDecimalW0) < 0) {
                o0();
                throw null;
            }
            this.f864c0 = bigDecimalW0.intValue();
        }
        this.f863b0 |= 1;
    }

    public final EnumC3751l J0(String str, double d) {
        n nVar = this.f858V;
        nVar.b = null;
        nVar.f3720c = -1;
        nVar.d = 0;
        nVar.f3725j = str;
        nVar.f3726k = null;
        if (nVar.f3721f) {
            nVar.d();
        }
        nVar.f3724i = 0;
        this.f867f0 = d;
        this.f863b0 = 8;
        return EnumC3751l.VALUE_NUMBER_FLOAT;
    }

    public final EnumC3751l K0(int i10, boolean z4) {
        this.f871j0 = z4;
        this.f872k0 = i10;
        this.f863b0 = 0;
        return EnumC3751l.VALUE_NUMBER_INT;
    }

    @Override // z6.AbstractC3748i
    public final boolean O() {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.VALUE_STRING) {
            return true;
        }
        if (enumC3751l == EnumC3751l.FIELD_NAME) {
            return this.f860Y;
        }
        return false;
    }

    @Override // z6.AbstractC3748i
    public final boolean V() {
        if (this.f892c != EnumC3751l.VALUE_NUMBER_FLOAT || (this.f863b0 & 8) == 0) {
            return false;
        }
        double d = this.f867f0;
        return Double.isNaN(d) || Double.isInfinite(d);
    }

    @Override // z6.AbstractC3748i
    public final void b0(Object obj) {
        this.f883x.f2772g = obj;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f874n) {
            return;
        }
        this.f875o = Math.max(this.f875o, this.f876p);
        this.f874n = true;
        try {
            r0();
        } finally {
            C0();
        }
    }

    @Override // A6.c
    public final void e0() throws C3747h {
        if (this.f883x.f()) {
            return;
        }
        String str = this.f883x.d() ? SoapEncSchemaTypeSystem.SOAP_ARRAY : "Object";
        d dVar = this.f883x;
        C6.b bVarS0 = s0();
        dVar.getClass();
        j0(": expected close marker for " + str + " (start marker at " + new C3746g(bVarS0, -1L, -1L, dVar.f2773h, dVar.f2774i) + ")");
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final BigInteger g() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 4) == 0) {
            if (i10 == 0) {
                B0(4);
            }
            int i11 = this.f863b0;
            if ((i11 & 4) == 0) {
                if ((i11 & 16) != 0) {
                    this.f868g0 = w0().toBigInteger();
                } else if ((i11 & 2) != 0) {
                    this.f868g0 = BigInteger.valueOf(this.f865d0);
                } else if ((i11 & 1) != 0) {
                    this.f868g0 = BigInteger.valueOf(this.f864c0);
                } else {
                    if ((i11 & 8) == 0) {
                        p.c();
                        throw null;
                    }
                    this.f868g0 = BigDecimal.valueOf(this.f867f0).toBigInteger();
                }
                this.f863b0 |= 4;
            }
        }
        return x0();
    }

    @Override // A6.c, z6.AbstractC3748i
    public final String m() throws IOException {
        d dVar;
        EnumC3751l enumC3751l = this.f892c;
        return ((enumC3751l == EnumC3751l.START_OBJECT || enumC3751l == EnumC3751l.START_ARRAY) && (dVar = this.f883x.f2770c) != null) ? dVar.f2771f : this.f883x.f2771f;
    }

    @Override // z6.AbstractC3748i
    public final BigDecimal p() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 16) == 0) {
            if (i10 == 0) {
                B0(16);
            }
            int i11 = this.f863b0;
            if ((i11 & 16) == 0) {
                if ((i11 & 8) != 0) {
                    String strC = C();
                    String str = g.f1686a;
                    this.f869h0 = C0671c2.u(strC);
                } else if ((i11 & 4) != 0) {
                    this.f869h0 = new BigDecimal(x0());
                } else if ((i11 & 2) != 0) {
                    this.f869h0 = BigDecimal.valueOf(this.f865d0);
                } else {
                    if ((i11 & 1) == 0) {
                        p.c();
                        throw null;
                    }
                    this.f869h0 = BigDecimal.valueOf(this.f864c0);
                }
                this.f863b0 |= 16;
            }
        }
        return w0();
    }

    @Override // z6.AbstractC3748i
    public final double q() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 8) == 0) {
            if (i10 == 0) {
                B0(8);
            }
            int i11 = this.f863b0;
            if ((i11 & 8) == 0) {
                if ((i11 & 16) != 0) {
                    this.f867f0 = w0().doubleValue();
                } else if ((i11 & 4) != 0) {
                    this.f867f0 = x0().doubleValue();
                } else if ((i11 & 2) != 0) {
                    this.f867f0 = this.f865d0;
                } else if ((i11 & 1) != 0) {
                    this.f867f0 = this.f864c0;
                } else {
                    if ((i11 & 32) == 0) {
                        p.c();
                        throw null;
                    }
                    this.f867f0 = this.f866e0;
                }
                this.f863b0 |= 8;
            }
        }
        return this.f867f0;
    }

    public abstract void r0() throws IOException;

    @Override // z6.AbstractC3748i
    public final float s() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 32) == 0) {
            if (i10 == 0) {
                B0(32);
            }
            int i11 = this.f863b0;
            if ((i11 & 32) == 0) {
                if ((i11 & 16) != 0) {
                    this.f866e0 = w0().floatValue();
                } else if ((i11 & 4) != 0) {
                    this.f866e0 = x0().floatValue();
                } else if ((i11 & 2) != 0) {
                    this.f866e0 = this.f865d0;
                } else if ((i11 & 1) != 0) {
                    this.f866e0 = this.f864c0;
                } else {
                    if ((i11 & 8) == 0) {
                        p.c();
                        throw null;
                    }
                    this.f866e0 = (float) this.f867f0;
                }
                this.f863b0 |= 32;
            }
        }
        return this.f866e0;
    }

    public final C6.b s0() {
        return AbstractC3748i.a.INCLUDE_SOURCE_IN_LOCATION.a(this.f30593a) ? this.f873m.f1676a : C6.b.f1674c;
    }

    @Override // z6.AbstractC3748i
    public final int t() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 1) == 0) {
            if (i10 == 0) {
                return A0();
            }
            if ((i10 & 1) == 0) {
                G0();
            }
        }
        return this.f864c0;
    }

    public final int t0(C3740a c3740a, char c6, int i10) throws IOException {
        if (c6 != '\\') {
            throw I0(c3740a, c6, i10, null);
        }
        char cV0 = v0();
        if (cV0 <= ' ' && i10 == 0) {
            return -1;
        }
        int iC = c3740a.c(cV0);
        if (iC >= 0 || (iC == -2 && i10 >= 2)) {
            return iC;
        }
        throw I0(c3740a, cV0, i10, null);
    }

    @Override // z6.AbstractC3748i
    public final long u() throws IOException {
        int i10 = this.f863b0;
        if ((i10 & 2) == 0) {
            if (i10 == 0) {
                B0(2);
            }
            int i11 = this.f863b0;
            if ((i11 & 2) == 0) {
                if ((i11 & 1) != 0) {
                    this.f865d0 = this.f864c0;
                } else if ((i11 & 4) != 0) {
                    BigInteger bigIntegerX0 = x0();
                    if (c.f886g.compareTo(bigIntegerX0) > 0 || c.f887h.compareTo(bigIntegerX0) < 0) {
                        p0();
                        throw null;
                    }
                    this.f865d0 = bigIntegerX0.longValue();
                } else if ((i11 & 8) != 0) {
                    double d = this.f867f0;
                    if (d < -9.223372036854776E18d || d > 9.223372036854776E18d) {
                        p0();
                        throw null;
                    }
                    this.f865d0 = (long) d;
                } else {
                    if ((i11 & 16) == 0) {
                        p.c();
                        throw null;
                    }
                    BigDecimal bigDecimalW0 = w0();
                    if (c.f888i.compareTo(bigDecimalW0) > 0 || c.f889j.compareTo(bigDecimalW0) < 0) {
                        p0();
                        throw null;
                    }
                    this.f865d0 = bigDecimalW0.longValue();
                }
                this.f863b0 |= 2;
            }
        }
        return this.f865d0;
    }

    public final int u0(C3740a c3740a, int i10, int i11) throws IOException {
        if (i10 != 92) {
            throw I0(c3740a, i10, i11, null);
        }
        char cV0 = v0();
        if (cV0 <= ' ' && i11 == 0) {
            return -1;
        }
        int iD = c3740a.d(cV0);
        if (iD >= 0 || iD == -2) {
            return iD;
        }
        throw I0(c3740a, cV0, i11, null);
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3748i.b v() throws IOException {
        if (this.f863b0 == 0) {
            B0(0);
        }
        if (this.f892c == EnumC3751l.VALUE_NUMBER_INT) {
            int i10 = this.f863b0;
            return (i10 & 1) != 0 ? AbstractC3748i.b.f30612a : (i10 & 2) != 0 ? AbstractC3748i.b.b : AbstractC3748i.b.f30613c;
        }
        int i11 = this.f863b0;
        return (i11 & 16) != 0 ? AbstractC3748i.b.f30614f : (i11 & 32) != 0 ? AbstractC3748i.b.d : AbstractC3748i.b.e;
    }

    public abstract char v0() throws IOException;

    @Override // z6.AbstractC3748i
    public final Number w() throws IOException {
        if (this.f863b0 == 0) {
            B0(0);
        }
        if (this.f892c == EnumC3751l.VALUE_NUMBER_INT) {
            int i10 = this.f863b0;
            if ((i10 & 1) != 0) {
                return Integer.valueOf(this.f864c0);
            }
            if ((i10 & 2) != 0) {
                return Long.valueOf(this.f865d0);
            }
            if ((i10 & 4) != 0) {
                return x0();
            }
            p.c();
            throw null;
        }
        int i11 = this.f863b0;
        if ((i11 & 16) != 0) {
            return w0();
        }
        if ((i11 & 32) != 0) {
            return Float.valueOf(this.f866e0);
        }
        if ((i11 & 8) != 0) {
            return Double.valueOf(this.f867f0);
        }
        p.c();
        throw null;
    }

    public final BigDecimal w0() {
        BigDecimal bigDecimal = this.f869h0;
        if (bigDecimal != null) {
            return bigDecimal;
        }
        String str = this.f870i0;
        if (str == null) {
            throw new IllegalStateException("cannot get BigDecimal from current parser state");
        }
        String str2 = g.f1686a;
        BigDecimal bigDecimalU = C0671c2.u(str);
        this.f869h0 = bigDecimalU;
        this.f870i0 = null;
        return bigDecimalU;
    }

    @Override // z6.AbstractC3748i
    public final Number x() throws IOException {
        if (this.f892c == EnumC3751l.VALUE_NUMBER_INT) {
            if (this.f863b0 == 0) {
                B0(0);
            }
            int i10 = this.f863b0;
            if ((i10 & 1) != 0) {
                return Integer.valueOf(this.f864c0);
            }
            if ((i10 & 2) != 0) {
                return Long.valueOf(this.f865d0);
            }
            if ((i10 & 4) != 0) {
                return x0();
            }
            p.c();
            throw null;
        }
        if (this.f863b0 == 0) {
            B0(16);
        }
        int i11 = this.f863b0;
        if ((i11 & 16) != 0) {
            return w0();
        }
        if ((i11 & 32) != 0) {
            return Float.valueOf(this.f866e0);
        }
        if ((i11 & 8) != 0) {
            return Double.valueOf(this.f867f0);
        }
        p.c();
        throw null;
    }

    public final BigInteger x0() {
        BigInteger bigInteger = this.f868g0;
        if (bigInteger != null) {
            return bigInteger;
        }
        String str = this.f870i0;
        if (str == null) {
            throw new IllegalStateException("cannot get BigInteger from current parser state");
        }
        BigInteger bigIntegerC = g.c(str);
        this.f868g0 = bigIntegerC;
        this.f870i0 = null;
        return bigIntegerC;
    }

    public final I6.c y0() {
        I6.c cVar = this.f861Z;
        if (cVar == null) {
            this.f861Z = new I6.c();
        } else {
            cVar.e();
        }
        return this.f861Z;
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3750k z() {
        return this.f883x;
    }

    public final void z0(char c6) throws C3749j {
        if (AbstractC3748i.a.ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER.a(this.f30593a)) {
            return;
        }
        if (c6 == '\'' && AbstractC3748i.a.ALLOW_SINGLE_QUOTES.a(this.f30593a)) {
            return;
        }
        h0("Unrecognized character escape " + c.d0(c6));
        throw null;
    }
}
