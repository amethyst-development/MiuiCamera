package rg;

/* JADX INFO: renamed from: rg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3254a extends r {
    public final J b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J f28001c;

    public C3254a(J delegate, J abbreviation) {
        kotlin.jvm.internal.l.f(delegate, "delegate");
        kotlin.jvm.internal.l.f(abbreviation, "abbreviation");
        this.b = delegate;
        this.f28001c = abbreviation;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return new C3254a(this.b.J0(newAttributes), this.f28001c);
    }

    @Override // rg.r
    public final J M0() {
        return this.b;
    }

    @Override // rg.r
    public final r O0(J j10) {
        return new C3254a(j10, this.f28001c);
    }

    /* JADX DEBUG: Method merged with bridge method: H0(Z)Lrg/q0; */
    /* JADX DEBUG: Method merged with bridge method: K0(Z)Lrg/J; */
    @Override // rg.J
    /* JADX INFO: renamed from: P0, reason: merged with bridge method [inline-methods] */
    public final C3254a H0(boolean z4) {
        return new C3254a(this.b.H0(z4), this.f28001c.H0(z4));
    }

    /* JADX DEBUG: Method merged with bridge method: F0(Lsg/g;)Lrg/C; */
    /* JADX DEBUG: Method merged with bridge method: I0(Lsg/g;)Lrg/q0; */
    /* JADX DEBUG: Method merged with bridge method: N0(Lsg/g;)Lrg/J; */
    @Override // rg.r
    /* JADX INFO: renamed from: Q0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final C3254a F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C3254a((J) kotlinTypeRefiner.c(this.b), (J) kotlinTypeRefiner.c(this.f28001c));
    }
}
