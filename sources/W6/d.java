package W6;

import J6.C;
import java.io.IOException;
import java.util.Arrays;
import z6.AbstractC3745f;
import z6.C3740a;
import z6.C3741b;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends w {
    public static final d b = new d(new byte[0]);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final byte[] f9806a;

    public d(byte[] bArr) {
        this.f9806a = bArr;
    }

    @Override // z6.InterfaceC3759t
    public final EnumC3751l d() {
        return EnumC3751l.VALUE_EMBEDDED_OBJECT;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj != null && (obj instanceof d)) {
            return Arrays.equals(((d) obj).f9806a, this.f9806a);
        }
        return false;
    }

    @Override // W6.b, J6.m
    public final void f(AbstractC3745f abstractC3745f, C c6) throws IOException {
        C3740a c3740a = c6.f3931a.b.f4763g;
        byte[] bArr = this.f9806a;
        abstractC3745f.m(c3740a, bArr, 0, bArr.length);
    }

    public final int hashCode() {
        byte[] bArr = this.f9806a;
        if (bArr == null) {
            return -1;
        }
        return bArr.length;
    }

    @Override // J6.l
    public final String l() {
        return C3741b.f30567a.e(this.f9806a);
    }

    @Override // J6.l
    public final byte[] n() {
        return this.f9806a;
    }

    @Override // J6.l
    public final m u() {
        return m.b;
    }
}
