package z6;

import A.Q;
import java.io.Closeable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: z6.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3748i implements Closeable {
    public static final I6.i<EnumC3755p> b = I6.i.a(EnumC3755p.values());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f30593a = C3743d.f30569j;

    /* JADX INFO: renamed from: z6.i$a */
    public enum a {
        AUTO_CLOSE_SOURCE(true),
        ALLOW_COMMENTS(false),
        ALLOW_YAML_COMMENTS(false),
        ALLOW_UNQUOTED_FIELD_NAMES(false),
        ALLOW_SINGLE_QUOTES(false),
        ALLOW_UNQUOTED_CONTROL_CHARS(false),
        ALLOW_BACKSLASH_ESCAPING_ANY_CHARACTER(false),
        ALLOW_NUMERIC_LEADING_ZEROS(false),
        ALLOW_LEADING_PLUS_SIGN_FOR_NUMBERS(false),
        ALLOW_LEADING_DECIMAL_POINT_FOR_NUMBERS(false),
        ALLOW_TRAILING_DECIMAL_POINT_FOR_NUMBERS(false),
        ALLOW_NON_NUMERIC_NUMBERS(false),
        ALLOW_MISSING_VALUES(false),
        ALLOW_TRAILING_COMMA(false),
        STRICT_DUPLICATE_DETECTION(false),
        IGNORE_UNDEFINED(false),
        INCLUDE_SOURCE_IN_LOCATION(true),
        USE_FAST_DOUBLE_PARSER(false);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f30611a;
        public final int b = 1 << ordinal();

        a(boolean z4) {
            this.f30611a = z4;
        }

        public final boolean a(int i10) {
            return (this.b & i10) != 0;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: z6.i$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f30612a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f30613c;
        public static final b d;
        public static final b e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final b f30614f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ b[] f30615g;

        static {
            b bVar = new b("INT", 0);
            f30612a = bVar;
            b bVar2 = new b("LONG", 1);
            b = bVar2;
            b bVar3 = new b("BIG_INTEGER", 2);
            f30613c = bVar3;
            b bVar4 = new b("FLOAT", 3);
            d = bVar4;
            b bVar5 = new b("DOUBLE", 4);
            e = bVar5;
            b bVar6 = new b("BIG_DECIMAL", 5);
            f30614f = bVar6;
            f30615g = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f30615g.clone();
        }
    }

    public I6.i<EnumC3755p> A() {
        return b;
    }

    public short B() throws IOException {
        int iT = t();
        if (iT >= -32768 && iT <= 32767) {
            return (short) iT;
        }
        String strE = Q.e("Numeric value (", C(), ") out of range of Java short");
        EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
        throw new B6.a(this, strE);
    }

    public abstract String C() throws IOException;

    public abstract char[] D() throws IOException;

    public abstract int E() throws IOException;

    public abstract int F() throws IOException;

    public abstract C3746g G();

    public Object H() throws IOException {
        return null;
    }

    public int I() throws IOException {
        return J();
    }

    public int J() throws IOException {
        return 0;
    }

    public long K() throws IOException {
        return L();
    }

    public long L() throws IOException {
        return 0L;
    }

    public String M() throws IOException {
        return N();
    }

    public abstract String N() throws IOException;

    public abstract boolean O();

    public abstract boolean P(EnumC3751l enumC3751l);

    public abstract boolean Q();

    public final boolean R(EnumC3756q enumC3756q) {
        return enumC3756q.f30642c.a(this.f30593a);
    }

    public boolean S() {
        return e() == EnumC3751l.VALUE_NUMBER_INT;
    }

    public boolean T() {
        return e() == EnumC3751l.START_ARRAY;
    }

    public boolean U() {
        return e() == EnumC3751l.START_OBJECT;
    }

    public boolean V() throws IOException {
        return false;
    }

    public String W() throws IOException {
        if (Y() == EnumC3751l.FIELD_NAME) {
            return m();
        }
        return null;
    }

    public String X() throws IOException {
        if (Y() == EnumC3751l.VALUE_STRING) {
            return C();
        }
        return null;
    }

    public abstract EnumC3751l Y() throws IOException;

    public int Z(C3740a c3740a, b7.h hVar) throws IOException {
        throw new UnsupportedOperationException("Operation not supported by parser of type ".concat(getClass().getName()));
    }

    public boolean a() {
        return false;
    }

    public boolean a0() {
        return false;
    }

    public boolean b() {
        return false;
    }

    public void b0(Object obj) {
        AbstractC3750k abstractC3750kZ = z();
        if (abstractC3750kZ != null) {
            abstractC3750kZ.g(obj);
        }
    }

    public abstract void c();

    public abstract AbstractC3748i c0() throws IOException;

    public String d() throws IOException {
        return m();
    }

    public EnumC3751l e() {
        return n();
    }

    public int f() {
        return o();
    }

    public abstract BigInteger g() throws IOException;

    public abstract byte[] h(C3740a c3740a) throws IOException;

    public boolean i() throws IOException {
        EnumC3751l enumC3751lE = e();
        if (enumC3751lE == EnumC3751l.VALUE_TRUE) {
            return true;
        }
        if (enumC3751lE == EnumC3751l.VALUE_FALSE) {
            return false;
        }
        throw new C3747h(this, "Current token (" + enumC3751lE + ") not of boolean type");
    }

    public byte j() throws IOException {
        int iT = t();
        if (iT >= -128 && iT <= 255) {
            return (byte) iT;
        }
        String strE = Q.e("Numeric value (", C(), ") out of range of Java byte");
        EnumC3751l enumC3751l = EnumC3751l.NOT_AVAILABLE;
        throw new B6.a(this, strE);
    }

    public abstract AbstractC3752m k();

    public abstract C3746g l();

    public abstract String m() throws IOException;

    public abstract EnumC3751l n();

    @Deprecated
    public abstract int o();

    public abstract BigDecimal p() throws IOException;

    public abstract double q() throws IOException;

    public Object r() throws IOException {
        return null;
    }

    public abstract float s() throws IOException;

    public abstract int t() throws IOException;

    public abstract long u() throws IOException;

    public abstract b v() throws IOException;

    public abstract Number w() throws IOException;

    public Number x() throws IOException {
        return w();
    }

    public Object y() throws IOException {
        return null;
    }

    public abstract AbstractC3750k z();
}
