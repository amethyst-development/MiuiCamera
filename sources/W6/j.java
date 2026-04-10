package W6;

import J6.C;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3745f;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends r {
    public static final j[] b = new j[12];

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9815a;

    static {
        for (int i10 = 0; i10 < 12; i10++) {
            b[i10] = new j(i10 - 1);
        }
    }

    public j(int i10) {
        this.f9815a = i10;
    }

    @Override // W6.r
    public final boolean C() {
        return true;
    }

    @Override // W6.r
    public final boolean D() {
        return true;
    }

    @Override // W6.r
    public final int E() {
        return this.f9815a;
    }

    @Override // W6.r
    public final long G() {
        return this.f9815a;
    }

    @Override // W6.b, z6.InterfaceC3759t
    public final AbstractC3748i.b c() {
        return AbstractC3748i.b.f30612a;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_NUMBER_INT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        return obj != null && (obj instanceof j) && ((j) obj).f9815a == this.f9815a;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        abstractC3745f.w(this.f9815a);
    }

    public final int hashCode() {
        return this.f9815a;
    }

    @Override // J6.l
    public final String l() {
        String[] strArr = C6.h.d;
        int length = strArr.length;
        int i10 = this.f9815a;
        if (i10 < length) {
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
        return BigInteger.valueOf(this.f9815a);
    }

    @Override // J6.l
    public final BigDecimal o() {
        return BigDecimal.valueOf(this.f9815a);
    }

    @Override // J6.l
    public final double q() {
        return this.f9815a;
    }

    @Override // J6.l
    public final Number z() {
        return Integer.valueOf(this.f9815a);
    }
}
