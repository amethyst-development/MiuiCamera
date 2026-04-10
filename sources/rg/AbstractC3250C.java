package rg;

import java.util.List;

/* JADX INFO: renamed from: rg.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3250C implements Cf.a, ug.g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f27973a;

    public abstract List<f0> B0();

    public abstract Y C0();

    public abstract a0 D0();

    public abstract boolean E0();

    public abstract AbstractC3250C F0(sg.g gVar);

    public abstract q0 G0();

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AbstractC3250C)) {
            return false;
        }
        AbstractC3250C abstractC3250C = (AbstractC3250C) obj;
        if (E0() == abstractC3250C.E0()) {
            if (P9.B.o(sg.o.f28369a, G0(), abstractC3250C.G0())) {
                return true;
            }
        }
        return false;
    }

    @Override // Cf.a
    public final Cf.h getAnnotations() {
        return C3265l.a(C0());
    }

    public final int hashCode() {
        int iHashCode;
        int i10 = this.f27973a;
        if (i10 != 0) {
            return i10;
        }
        if (Eg.J.f(this)) {
            iHashCode = super.hashCode();
        } else {
            iHashCode = (E0() ? 1 : 0) + ((B0().hashCode() + (D0().hashCode() * 31)) * 31);
        }
        this.f27973a = iHashCode;
        return iHashCode;
    }

    public abstract kg.i l();
}
