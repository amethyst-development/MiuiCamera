package rg;

import cg.C1456d;
import cg.C1461i;

/* JADX INFO: renamed from: rg.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3277y extends AbstractC3275w implements p0 {
    public final AbstractC3275w d;
    public final AbstractC3250C e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3277y(AbstractC3275w origin, AbstractC3250C enhancement) {
        super(origin.b, origin.f28034c);
        kotlin.jvm.internal.l.f(origin, "origin");
        kotlin.jvm.internal.l.f(enhancement, "enhancement");
        this.d = origin;
        this.e = enhancement;
    }

    @Override // rg.AbstractC3250C
    public final AbstractC3250C F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C3277y((AbstractC3275w) kotlinTypeRefiner.c(this.d), kotlinTypeRefiner.c(this.e));
    }

    @Override // rg.q0
    public final q0 H0(boolean z4) {
        return E2.x.w(this.d.H0(z4), this.e.G0().H0(z4));
    }

    @Override // rg.q0
    /* JADX INFO: renamed from: I0 */
    public final q0 F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C3277y((AbstractC3275w) kotlinTypeRefiner.c(this.d), kotlinTypeRefiner.c(this.e));
    }

    @Override // rg.q0
    public final q0 J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return E2.x.w(this.d.J0(newAttributes), this.e);
    }

    @Override // rg.AbstractC3275w
    public final J K0() {
        return this.d.K0();
    }

    @Override // rg.AbstractC3275w
    public final String L0(C1456d c1456d, C1456d c1456d2) {
        C1461i c1461i = c1456d2.d;
        c1461i.getClass();
        return ((Boolean) c1461i.f11909m.getValue(c1461i, C1461i.f11878W[11])).booleanValue() ? c1456d.Y(this.e) : this.d.L0(c1456d, c1456d2);
    }

    @Override // rg.p0
    public final q0 getOrigin() {
        return this.d;
    }

    @Override // rg.p0
    public final AbstractC3250C k0() {
        return this.e;
    }

    @Override // rg.AbstractC3275w
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.e + ")] " + this.d;
    }
}
