package W6;

import java.io.IOException;
import java.math.BigDecimal;
import java.math.BigInteger;
import z6.AbstractC3742c;
import z6.AbstractC3748i;
import z6.AbstractC3750k;
import z6.AbstractC3752m;
import z6.C3740a;
import z6.C3746g;
import z6.C3747h;
import z6.EnumC3751l;
import z6.EnumC3755p;

/* JADX INFO: loaded from: classes2.dex */
public final class v extends A6.c {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public J6.t f9841m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public p f9842n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f9843o;

    @Override // z6.AbstractC3748i
    public final I6.i<EnumC3755p> A() {
        return AbstractC3748i.b;
    }

    @Override // z6.AbstractC3748i
    public final String C() {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == null) {
            return null;
        }
        switch (enumC3751l.ordinal()) {
            case 5:
                return this.f9842n.d;
            case 6:
                J6.l lVarR0 = r0();
                if (lVarR0 != null && lVarR0.u() == m.b) {
                    return lVarR0.l();
                }
                break;
            case 7:
                return r0().B();
            case 8:
            case 9:
                return String.valueOf(r0().z());
        }
        return this.f892c.f30632a;
    }

    @Override // z6.AbstractC3748i
    public final char[] D() throws IOException {
        return C().toCharArray();
    }

    @Override // z6.AbstractC3748i
    public final int E() throws IOException {
        return C().length();
    }

    @Override // z6.AbstractC3748i
    public final int F() throws IOException {
        return 0;
    }

    @Override // A6.c, z6.AbstractC3748i
    public final C3746g G() {
        return C3746g.f30589g;
    }

    @Override // z6.AbstractC3748i
    public final boolean O() {
        return false;
    }

    @Override // z6.AbstractC3748i
    public final boolean V() {
        if (this.f9843o) {
            return false;
        }
        J6.l lVarR0 = r0();
        if (lVarR0 instanceof r) {
            return ((r) lVarR0).F();
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0028  */
    @Override // z6.AbstractC3748i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final EnumC3751l Y() throws IOException {
        EnumC3751l enumC3751lJ = this.f9842n.j();
        this.f892c = enumC3751lJ;
        if (enumC3751lJ == null) {
            this.f9843o = true;
            return null;
        }
        int iOrdinal = enumC3751lJ.ordinal();
        if (iOrdinal == 1) {
            this.f9842n = this.f9842n.l();
        } else if (iOrdinal == 2) {
            this.f9842n = this.f9842n.f9830c;
        } else if (iOrdinal == 3) {
            this.f9842n = this.f9842n.k();
        } else if (iOrdinal == 4) {
        }
        return this.f892c;
    }

    @Override // z6.AbstractC3748i
    public final int Z(C3740a c3740a, b7.h hVar) throws IOException {
        byte[] bArrH = h(c3740a);
        if (bArrH == null) {
            return 0;
        }
        hVar.write(bArrH, 0, bArrH.length);
        return bArrH.length;
    }

    @Override // A6.c, z6.AbstractC3748i
    public final AbstractC3748i c0() throws IOException {
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.START_OBJECT) {
            this.f9842n = this.f9842n.f9830c;
            this.f892c = EnumC3751l.END_OBJECT;
        } else if (enumC3751l == EnumC3751l.START_ARRAY) {
            this.f9842n = this.f9842n.f9830c;
            this.f892c = EnumC3751l.END_ARRAY;
        }
        return this;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        if (this.f9843o) {
            return;
        }
        this.f9843o = true;
        this.f9842n = null;
        this.f892c = null;
    }

    @Override // A6.c
    public final void e0() {
        I6.p.c();
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final BigInteger g() throws IOException {
        return s0().m();
    }

    @Override // z6.AbstractC3748i
    public final byte[] h(C3740a c3740a) throws IOException {
        J6.l lVarR0 = r0();
        if (lVarR0 != null) {
            return lVarR0 instanceof u ? ((u) lVarR0).C(c3740a) : lVarR0.n();
        }
        return null;
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3752m k() {
        return this.f9841m;
    }

    @Override // z6.AbstractC3748i
    public final C3746g l() {
        return C3746g.f30589g;
    }

    @Override // A6.c, z6.AbstractC3748i
    public final String m() {
        p pVar = this.f9842n;
        EnumC3751l enumC3751l = this.f892c;
        if (enumC3751l == EnumC3751l.START_OBJECT || enumC3751l == EnumC3751l.START_ARRAY) {
            pVar = pVar.f9830c;
        }
        if (pVar == null) {
            return null;
        }
        return pVar.d;
    }

    @Override // z6.AbstractC3748i
    public final BigDecimal p() throws IOException {
        return s0().o();
    }

    @Override // z6.AbstractC3748i
    public final double q() throws IOException {
        return s0().q();
    }

    @Override // z6.AbstractC3748i
    public final Object r() {
        J6.l lVarR0;
        if (this.f9843o || (lVarR0 = r0()) == null) {
            return null;
        }
        if (lVarR0.u() == m.f9825h) {
            return ((t) lVarR0).f9839a;
        }
        if (lVarR0.u() == m.b) {
            return ((d) lVarR0).f9806a;
        }
        return null;
    }

    public final J6.l r0() {
        p pVar;
        if (this.f9843o || (pVar = this.f9842n) == null) {
            return null;
        }
        return pVar.i();
    }

    @Override // z6.AbstractC3748i
    public final float s() throws IOException {
        return (float) s0().q();
    }

    public final J6.l s0() throws AbstractC3742c {
        J6.l lVarR0 = r0();
        if (lVarR0 != null && lVarR0.x()) {
            return lVarR0;
        }
        throw new C3747h(this, "Current token (" + (lVarR0 == null ? null : lVarR0.d()) + ") not numeric, cannot use numeric value accessors");
    }

    @Override // z6.AbstractC3748i
    public final int t() throws IOException {
        r rVar = (r) s0();
        if (rVar.C()) {
            return rVar.E();
        }
        o0();
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final long u() throws IOException {
        r rVar = (r) s0();
        if (rVar.D()) {
            return rVar.G();
        }
        p0();
        throw null;
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3748i.b v() throws IOException {
        return s0().c();
    }

    @Override // z6.AbstractC3748i
    public final Number w() throws IOException {
        return s0().z();
    }

    @Override // z6.AbstractC3748i
    public final AbstractC3750k z() {
        return this.f9842n;
    }
}
