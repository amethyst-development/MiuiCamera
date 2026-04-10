package rg;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r0 extends AbstractC3250C {
    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return H0().B0();
    }

    @Override // rg.AbstractC3250C
    public final Y C0() {
        return H0().C0();
    }

    @Override // rg.AbstractC3250C
    public final a0 D0() {
        return H0().D0();
    }

    @Override // rg.AbstractC3250C
    public final boolean E0() {
        return H0().E0();
    }

    @Override // rg.AbstractC3250C
    public final q0 G0() {
        AbstractC3250C abstractC3250CH0 = H0();
        while (abstractC3250CH0 instanceof r0) {
            abstractC3250CH0 = ((r0) abstractC3250CH0).H0();
        }
        kotlin.jvm.internal.l.d(abstractC3250CH0, "null cannot be cast to non-null type org.jetbrains.kotlin.types.UnwrappedType");
        return (q0) abstractC3250CH0;
    }

    public abstract AbstractC3250C H0();

    public boolean I0() {
        return true;
    }

    @Override // rg.AbstractC3250C
    public final kg.i l() {
        return H0().l();
    }

    public final String toString() {
        return I0() ? H0().toString() : "<Not computed yet>";
    }
}
