package W6;

import J6.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f9814a;

    public i(float f10) {
        this.f9814a = f10;
    }

    @Override // W6.r
    public final boolean C() {
        float f10 = this.f9814a;
        return f10 >= -2.14748365E9f && f10 <= 2.14748365E9f;
    }

    @Override // W6.r
    public final boolean D() {
        float f10 = this.f9814a;
        return f10 >= -9.223372E18f && f10 <= 9.223372E18f;
    }

    @Override // W6.r
    public final int E() {
        return (int) this.f9814a;
    }

    @Override // W6.r
    public final boolean F() {
        float f10 = this.f9814a;
        return Float.isNaN(f10) || Float.isInfinite(f10);
    }

    @Override // W6.r
    public final long G() {
        return (long) this.f9814a;
    }

    @Override // W6.b, z6.InterfaceC3759t
    public final AbstractC3748i.b c() {
        return AbstractC3748i.b.d;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_NUMBER_FLOAT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof i)) {
            return Float.compare(this.f9814a, ((i) obj).f9814a) == 0;
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.v(this.f9814a);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.f9814a);
    }

    @Override // J6.l
    public final String l() {
        String str = C6.h.f1687a;
        return Float.toString(this.f9814a);
    }

    @Override // J6.l
    public final BigInteger m() {
        return o().toBigInteger();
    }

    @Override // J6.l
    public final BigDecimal o() {
        return BigDecimal.valueOf(this.f9814a);
    }

    @Override // J6.l
    public final double q() {
        return this.f9814a;
    }

    @Override // J6.l
    public final Number z() {
        return Float.valueOf(this.f9814a);
    }
}
