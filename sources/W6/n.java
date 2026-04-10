package W6;

import J6.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9828a;

    public n(long j10) {
        this.f9828a = j10;
    }

    @Override // W6.r
    public final boolean C() {
        long j10 = this.f9828a;
        return j10 >= -2147483648L && j10 <= 2147483647L;
    }

    @Override // W6.r
    public final boolean D() {
        return true;
    }

    @Override // W6.r
    public final int E() {
        return (int) this.f9828a;
    }

    @Override // W6.r
    public final long G() {
        return this.f9828a;
    }

    @Override // W6.b, z6.InterfaceC3759t
    public final AbstractC3748i.b c() {
        return AbstractC3748i.b.b;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_NUMBER_INT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof n) && ((n) obj).f9828a == this.f9828a;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.x(this.f9828a);
    }

    public final int hashCode() {
        long j10 = this.f9828a;
        return ((int) j10) ^ ((int) (j10 >> 32));
    }

    @Override // J6.l
    public final String l() {
        String str = C6.h.f1687a;
        long j10 = this.f9828a;
        if (j10 > 2147483647L || j10 < -2147483648L) {
            return Long.toString(j10);
        }
        int i10 = (int) j10;
        String[] strArr = C6.h.d;
        if (i10 < strArr.length) {
            if (i10 >= 0) {
                return strArr[i10];
            }
            int i11 = (-i10) - 1;
            String[] strArr2 = C6.h.e;
            if (i11 < strArr2.length) {
                return strArr2[i11];
            }
        }
        return Integer.toString(i10);
    }

    @Override // J6.l
    public final BigInteger m() {
        return BigInteger.valueOf(this.f9828a);
    }

    @Override // J6.l
    public final BigDecimal o() {
        return BigDecimal.valueOf(this.f9828a);
    }

    @Override // J6.l
    public final double q() {
        return this.f9828a;
    }

    @Override // J6.l
    public final Number z() {
        return Long.valueOf(this.f9828a);
    }
}
