package rg;

import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public abstract class r extends J {
    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return M0().B0();
    }

    @Override // rg.AbstractC3250C
    public Y C0() {
        return M0().C0();
    }

    @Override // rg.AbstractC3250C
    public final a0 D0() {
        return M0().D0();
    }

    @Override // rg.AbstractC3250C
    public boolean E0() {
        return M0().E0();
    }

    public abstract J M0();

    /* JADX DEBUG: Method merged with bridge method: F0(Lsg/g;)Lrg/C; */
    /* JADX DEBUG: Method merged with bridge method: I0(Lsg/g;)Lrg/q0; */
    @Override // rg.q0
    /* JADX INFO: renamed from: N0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public J I0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return O0((J) kotlinTypeRefiner.c(M0()));
    }

    public abstract r O0(J j10);

    @Override // rg.AbstractC3250C
    public final kg.i l() {
        return M0().l();
    }
}
