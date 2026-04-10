package W6;

import J6.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class g extends r {
    public static final g b = new g(BigDecimal.ZERO);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigDecimal f9810c = BigDecimal.valueOf(-2147483648L);
    public static final BigDecimal d = BigDecimal.valueOf(2147483647L);
    public static final BigDecimal e = BigDecimal.valueOf(Long.MIN_VALUE);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final BigDecimal f9811f = BigDecimal.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigDecimal f9812a;

    public g(BigDecimal bigDecimal) {
        this.f9812a = bigDecimal;
    }

    @Override // W6.r
    public final boolean C() {
        BigDecimal bigDecimal = f9810c;
        BigDecimal bigDecimal2 = this.f9812a;
        return bigDecimal2.compareTo(bigDecimal) >= 0 && bigDecimal2.compareTo(d) <= 0;
    }

    @Override // W6.r
    public final boolean D() {
        BigDecimal bigDecimal = e;
        BigDecimal bigDecimal2 = this.f9812a;
        return bigDecimal2.compareTo(bigDecimal) >= 0 && bigDecimal2.compareTo(f9811f) <= 0;
    }

    @Override // W6.r
    public final int E() {
        return this.f9812a.intValue();
    }

    @Override // W6.r
    public final long G() {
        return this.f9812a.longValue();
    }

    @Override // W6.b, z6.InterfaceC3759t
    public final AbstractC3748i.b c() {
        return AbstractC3748i.b.f30614f;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_NUMBER_FLOAT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof g) && ((g) obj).f9812a.compareTo(this.f9812a) == 0;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.z(this.f9812a);
    }

    public final int hashCode() {
        return Double.valueOf(this.f9812a.doubleValue()).hashCode();
    }

    @Override // J6.l
    public final String l() {
        return this.f9812a.toString();
    }

    @Override // J6.l
    public final BigInteger m() {
        return this.f9812a.toBigInteger();
    }

    @Override // J6.l
    public final BigDecimal o() {
        return this.f9812a;
    }

    @Override // J6.l
    public final double q() {
        return this.f9812a.doubleValue();
    }

    @Override // J6.l
    public final Number z() {
        return this.f9812a;
    }
}
