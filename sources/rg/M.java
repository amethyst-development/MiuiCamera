package rg;

/* JADX INFO: loaded from: classes6.dex */
public final class M extends r implements p0 {
    public final J b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC3250C f27983c;

    public M(J delegate, AbstractC3250C enhancement) {
        kotlin.jvm.internal.l.f(delegate, "delegate");
        kotlin.jvm.internal.l.f(enhancement, "enhancement");
        this.b = delegate;
        this.f27983c = enhancement;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        q0 q0VarW = E2.x.w(this.b.H0(z4), this.f27983c.G0().H0(z4));
        kotlin.jvm.internal.l.d(q0VarW, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (J) q0VarW;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        q0 q0VarW = E2.x.w(this.b.J0(newAttributes), this.f27983c);
        kotlin.jvm.internal.l.d(q0VarW, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
        return (J) q0VarW;
    }

    @Override // rg.r
    public final J M0() {
        return this.b;
    }

    @Override // rg.r
    public final r O0(J j10) {
        return new M(j10, this.f27983c);
    }

    /* JADX DEBUG: Method merged with bridge method: F0(Lsg/g;)Lrg/C; */
    /* JADX DEBUG: Method merged with bridge method: I0(Lsg/g;)Lrg/q0; */
    /* JADX DEBUG: Method merged with bridge method: N0(Lsg/g;)Lrg/J; */
    @Override // rg.r
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final M F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new M((J) kotlinTypeRefiner.c(this.b), kotlinTypeRefiner.c(this.f27983c));
    }

    @Override // rg.p0
    public final q0 getOrigin() {
        return this.b;
    }

    @Override // rg.p0
    public final AbstractC3250C k0() {
        return this.f27983c;
    }

    @Override // rg.J
    public final String toString() {
        return "[@EnhancedForWarnings(" + this.f27983c + ")] " + this.b;
    }
}
