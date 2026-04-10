package A6;

import F6.f;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import z6.AbstractC3745f;
import z6.AbstractC3752m;
import z6.C3741b;
import z6.InterfaceC3754o;

/* JADX INFO: loaded from: classes2.dex */
public abstract class a extends AbstractC3745f {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f855f = (AbstractC3745f.a.WRITE_NUMBERS_AS_STRINGS.b | AbstractC3745f.a.ESCAPE_NON_ASCII.b) | AbstractC3745f.a.STRICT_DUPLICATE_DETECTION.b;
    public AbstractC3752m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f856c;
    public boolean d;
    public f e;

    @Override // z6.AbstractC3745f
    public final void C(Object obj) throws IOException {
        if (obj == null) {
            t();
            return;
        }
        AbstractC3752m abstractC3752m = this.b;
        if (abstractC3752m != null) {
            abstractC3752m.a(this, obj);
            return;
        }
        if (obj instanceof String) {
            O((String) obj);
            return;
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            if (number instanceof Integer) {
                w(number.intValue());
                return;
            }
            if (number instanceof Long) {
                x(number.longValue());
                return;
            }
            if (number instanceof Double) {
                u(number.doubleValue());
                return;
            }
            if (number instanceof Float) {
                v(number.floatValue());
                return;
            }
            if (number instanceof Short) {
                B(number.shortValue());
                return;
            }
            if (number instanceof Byte) {
                B(number.byteValue());
                return;
            }
            if (number instanceof BigInteger) {
                A((BigInteger) number);
                return;
            }
            if (number instanceof BigDecimal) {
                z((BigDecimal) number);
                return;
            } else if (number instanceof AtomicInteger) {
                w(((AtomicInteger) number).get());
                return;
            } else if (number instanceof AtomicLong) {
                x(((AtomicLong) number).get());
                return;
            }
        } else if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            m(C3741b.f30567a, bArr, 0, bArr.length);
            return;
        } else if (obj instanceof Boolean) {
            n(((Boolean) obj).booleanValue());
            return;
        } else if (obj instanceof AtomicBoolean) {
            n(((AtomicBoolean) obj).get());
            return;
        }
        throw new IllegalStateException("No ObjectCodec defined for the generator, can only serialize simple wrapper types (type passed " + obj.getClass().getName() + ")");
    }

    @Override // z6.AbstractC3745f
    public final void G(String str) throws IOException {
        U("write raw value");
        E(str);
    }

    @Override // z6.AbstractC3745f
    public final void H(InterfaceC3754o interfaceC3754o) throws IOException {
        U("write raw value");
        F(interfaceC3754o);
    }

    public final String S(BigDecimal bigDecimal) throws IOException {
        if (!AbstractC3745f.a.WRITE_BIGDECIMAL_AS_PLAIN.a(this.f856c)) {
            return bigDecimal.toString();
        }
        int iScale = bigDecimal.scale();
        if (iScale >= -9999 && iScale <= 9999) {
            return bigDecimal.toPlainString();
        }
        a(String.format("Attempt to write plain `java.math.BigDecimal` (see JsonGenerator.Feature.WRITE_BIGDECIMAL_AS_PLAIN) with illegal scale (%d): needs to be between [-%d, %d]", Integer.valueOf(iScale), 9999, 9999));
        throw null;
    }

    public abstract void T(int i10, int i11);

    public abstract void U(String str) throws IOException;

    @Override // z6.AbstractC3745f
    public final int f() {
        return this.f856c;
    }

    @Override // z6.AbstractC3745f
    public final f g() {
        return this.e;
    }

    @Override // z6.AbstractC3745f
    public final boolean h(AbstractC3745f.a aVar) {
        return (this.f856c & aVar.b) != 0;
    }

    @Override // z6.AbstractC3745f
    public final void i(int i10, int i11) {
        int i12 = this.f856c;
        int i13 = (i10 & i11) | ((~i11) & i12);
        int i14 = i12 ^ i13;
        if (i14 != 0) {
            this.f856c = i13;
            T(i13, i14);
        }
    }

    @Override // z6.AbstractC3745f
    public final void j(Object obj) {
        f fVar = this.e;
        if (fVar != null) {
            fVar.f2780g = obj;
        }
    }

    @Override // z6.AbstractC3745f
    @Deprecated
    public final AbstractC3745f k(int i10) {
        int i11 = this.f856c ^ i10;
        this.f856c = i10;
        if (i11 != 0) {
            T(i10, i11);
        }
        return this;
    }
}
