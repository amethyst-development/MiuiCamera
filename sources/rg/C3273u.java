package rg;

import A3.s2;
import cg.C1456d;

/* JADX INFO: renamed from: rg.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3273u extends AbstractC3275w {
    public final Y d;

    /* JADX WARN: Illegal instructions before constructor call */
    public C3273u(yf.j jVar, Y attributes) {
        kotlin.jvm.internal.l.f(attributes, "attributes");
        J jN = jVar.n();
        J jO = jVar.o();
        kotlin.jvm.internal.l.e(jO, "builtIns.nullableAnyType");
        super(jN, jO);
        this.d = attributes;
    }

    @Override // rg.AbstractC3275w, rg.AbstractC3250C
    public final Y C0() {
        return this.d;
    }

    @Override // rg.AbstractC3275w, rg.AbstractC3250C
    public final boolean E0() {
        return false;
    }

    @Override // rg.AbstractC3250C
    /* JADX INFO: renamed from: F0 */
    public final AbstractC3250C I0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // rg.q0
    public final q0 H0(boolean z4) {
        return this;
    }

    @Override // rg.q0
    public final q0 I0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this;
    }

    @Override // rg.q0
    public final q0 J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return new C3273u(s2.i(this.f28034c), newAttributes);
    }

    @Override // rg.AbstractC3275w
    public final J K0() {
        return this.f28034c;
    }

    @Override // rg.AbstractC3275w
    public final String L0(C1456d c1456d, C1456d c1456d2) {
        return "dynamic";
    }
}
