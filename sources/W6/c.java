package W6;

import J6.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends r {
    public static final BigInteger b = BigInteger.valueOf(-2147483648L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final BigInteger f9804c = BigInteger.valueOf(2147483647L);
    public static final BigInteger d = BigInteger.valueOf(Long.MIN_VALUE);
    public static final BigInteger e = BigInteger.valueOf(Long.MAX_VALUE);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final BigInteger f9805a;

    public c(BigInteger bigInteger) {
        this.f9805a = bigInteger;
    }

    @Override // W6.r
    public final boolean C() {
        BigInteger bigInteger = b;
        BigInteger bigInteger2 = this.f9805a;
        return bigInteger2.compareTo(bigInteger) >= 0 && bigInteger2.compareTo(f9804c) <= 0;
    }

    @Override // W6.r
    public final boolean D() {
        BigInteger bigInteger = d;
        BigInteger bigInteger2 = this.f9805a;
        return bigInteger2.compareTo(bigInteger) >= 0 && bigInteger2.compareTo(e) <= 0;
    }

    @Override // W6.r
    public final int E() {
        return this.f9805a.intValue();
    }

    @Override // W6.r
    public final long G() {
        return this.f9805a.longValue();
    }

    @Override // W6.b, z6.InterfaceC3759t
    public final AbstractC3748i.b c() {
        return AbstractC3748i.b.f30613c;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_NUMBER_INT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof c)) {
            return ((c) obj).f9805a.equals(this.f9805a);
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.A(this.f9805a);
    }

    public final int hashCode() {
        return this.f9805a.hashCode();
    }

    @Override // J6.l
    public final String l() {
        return this.f9805a.toString();
    }

    @Override // J6.l
    public final BigInteger m() {
        return this.f9805a;
    }

    @Override // J6.l
    public final BigDecimal o() {
        return new BigDecimal(this.f9805a);
    }

    @Override // J6.l
    public final double q() {
        return this.f9805a.doubleValue();
    }

    @Override // J6.l
    public final Number z() {
        return this.f9805a;
    }
}
