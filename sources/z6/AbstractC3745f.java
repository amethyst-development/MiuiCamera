package z6;

import java.io.Closeable;
import java.io.Flushable;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* JADX INFO: renamed from: z6.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3745f implements Closeable, Flushable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC3753n f30577a;

    /* JADX INFO: renamed from: z6.f$a */
    public enum a {
        AUTO_CLOSE_TARGET(true),
        AUTO_CLOSE_JSON_CONTENT(true),
        FLUSH_PASSED_TO_STREAM(true),
        QUOTE_FIELD_NAMES(true),
        QUOTE_NON_NUMERIC_NUMBERS(true),
        ESCAPE_NON_ASCII(false),
        WRITE_NUMBERS_AS_STRINGS(false),
        WRITE_BIGDECIMAL_AS_PLAIN(false),
        STRICT_DUPLICATE_DETECTION(false),
        /* JADX INFO: Fake field, exist only in values array */
        IGNORE_UNKNOWN(false),
        USE_FAST_DOUBLE_WRITER(false),
        WRITE_HEX_UPPER_CASE(true);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f30588a;
        public final int b = 1 << ordinal();

        a(boolean z4) {
            this.f30588a = z4;
        }

        public final boolean a(int i10) {
            return (this.b & i10) != 0;
        }
    }

    static {
        I6.i.a(EnumC3757r.values());
        int i10 = EnumC3757r.CAN_WRITE_FORMATTED_NUMBERS.f30644a;
        int i11 = EnumC3757r.CAN_WRITE_BINARY_NATIVELY.f30644a;
    }

    public static void b(int i10, int i11) {
        if (i11 > i10) {
            throw new IllegalArgumentException(String.format("invalid argument(s) (offset=%d, length=%d) for input array of %d element", 0, Integer.valueOf(i11), Integer.valueOf(i10)));
        }
    }

    public abstract void A(BigInteger bigInteger) throws IOException;

    public void B(short s9) throws IOException {
        w(s9);
    }

    public abstract void C(Object obj) throws IOException;

    public void D(Object obj) throws IOException {
        throw new C3744e("No native support for writing Object Ids", this);
    }

    public abstract void E(String str) throws IOException;

    public void F(InterfaceC3754o interfaceC3754o) throws IOException {
        E(((C6.j) interfaceC3754o).f1691a);
    }

    public abstract void G(String str) throws IOException;

    public void H(InterfaceC3754o interfaceC3754o) throws IOException {
        G(interfaceC3754o.getValue());
    }

    public abstract void I() throws IOException;

    public void J(Object obj) throws IOException {
        I();
        j(obj);
    }

    public void K(Object obj) throws IOException {
        I();
        j(obj);
    }

    public abstract void L() throws IOException;

    public void M(Object obj) throws IOException {
        L();
        j(obj);
    }

    public void N(Object obj) throws IOException {
        M(obj);
    }

    public abstract void O(String str) throws IOException;

    public abstract void P(InterfaceC3754o interfaceC3754o) throws IOException;

    public abstract void Q(char[] cArr, int i10, int i11) throws IOException;

    public void R(Object obj) throws IOException {
        throw new C3744e("No native support for writing Type Ids", this);
    }

    public final void a(String str) throws C3744e {
        throw new C3744e(str, this);
    }

    public boolean c() {
        return false;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public abstract void close() throws IOException;

    public boolean d() {
        return false;
    }

    public abstract AbstractC3745f e(a aVar);

    public abstract int f();

    public abstract void flush() throws IOException;

    public abstract F6.f g();

    public abstract boolean h(a aVar);

    public void i(int i10, int i11) {
        k((i10 & i11) | (f() & (~i11)));
    }

    public void j(Object obj) {
        F6.f fVarG = g();
        if (fVarG != null) {
            fVarG.f2780g = obj;
        }
    }

    @Deprecated
    public abstract AbstractC3745f k(int i10);

    public abstract int l(C3740a c3740a, b7.g gVar, int i10) throws IOException;

    public abstract void m(C3740a c3740a, byte[] bArr, int i10, int i11) throws IOException;

    public abstract void n(boolean z4) throws IOException;

    public void o(Object obj) throws IOException {
        if (obj == null) {
            t();
        } else {
            if (!(obj instanceof byte[])) {
                throw new C3744e("No native support for writing embedded objects of type ".concat(obj.getClass().getName()), this);
            }
            byte[] bArr = (byte[]) obj;
            m(C3741b.f30567a, bArr, 0, bArr.length);
        }
    }

    public abstract void p() throws IOException;

    public abstract void q() throws IOException;

    public abstract void r(String str) throws IOException;

    public abstract void s(InterfaceC3754o interfaceC3754o) throws IOException;

    public abstract void t() throws IOException;

    public abstract void u(double d) throws IOException;

    public abstract void v(float f10) throws IOException;

    public abstract void w(int i10) throws IOException;

    public abstract void x(long j10) throws IOException;

    public abstract void y(String str) throws IOException;

    public abstract void z(BigDecimal bigDecimal) throws IOException;
}
