package W6;

import J6.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f9813a;

    public h(double d) {
        this.f9813a = d;
    }

    @Override // W6.r
    public final boolean C() {
        double d = this.f9813a;
        return d >= -2.147483648E9d && d <= 2.147483647E9d;
    }

    @Override // W6.r
    public final boolean D() {
        double d = this.f9813a;
        return d >= -9.223372036854776E18d && d <= 9.223372036854776E18d;
    }

    @Override // W6.r
    public final int E() {
        return (int) this.f9813a;
    }

    @Override // W6.r
    public final boolean F() {
        double d = this.f9813a;
        return Double.isNaN(d) || Double.isInfinite(d);
    }

    @Override // W6.r
    public final long G() {
        return (long) this.f9813a;
    }

    @Override // W6.b, z6.InterfaceC3759t
    public final AbstractC3748i.b c() {
        return AbstractC3748i.b.e;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_NUMBER_FLOAT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof h)) {
            return Double.compare(this.f9813a, ((h) obj).f9813a) == 0;
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.u(this.f9813a);
    }

    public final int hashCode() {
        long jDoubleToLongBits = Double.doubleToLongBits(this.f9813a);
        return ((int) jDoubleToLongBits) ^ ((int) (jDoubleToLongBits >> 32));
    }

    @Override // J6.l
    public final String l() {
        String str = C6.h.f1687a;
        return Double.toString(this.f9813a);
    }

    @Override // J6.l
    public final BigInteger m() {
        return BigDecimal.valueOf(this.f9813a).toBigInteger();
    }

    @Override // J6.l
    public final BigDecimal o() {
        return BigDecimal.valueOf(this.f9813a);
    }

    @Override // J6.l
    public final double q() {
        return this.f9813a;
    }

    @Override // J6.l
    public final Number z() {
        return Double.valueOf(this.f9813a);
    }
}
