package rg;

import java.util.List;

/* JADX INFO: renamed from: rg.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3257d extends J {
    public final boolean b;

    public AbstractC3257d(boolean z4) {
        kotlin.jvm.internal.l.f(null, "originalTypeVariable");
        this.b = z4;
        throw null;
    }

    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return Xe.w.f10168a;
    }

    @Override // rg.AbstractC3250C
    public final Y C0() {
        Y.b.getClass();
        return Y.f27991c;
    }

    @Override // rg.AbstractC3250C
    public final boolean E0() {
        return this.b;
    }

    @Override // rg.AbstractC3250C
    public final AbstractC3250C F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // rg.q0
    public final q0 I0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // rg.J, rg.q0
    public final q0 J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return this;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        return z4 == this.b ? this : M0(z4);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return this;
    }

    public abstract S M0(boolean z4);

    @Override // rg.AbstractC3250C
    public kg.i l() {
        return null;
    }
}
