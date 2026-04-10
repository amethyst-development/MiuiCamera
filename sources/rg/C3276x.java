package rg;

import A3.s2;
import cg.C1456d;

/* JADX INFO: renamed from: rg.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3276x extends AbstractC3275w implements InterfaceC3268o {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3276x(J lowerBound, J upperBound) {
        super(lowerBound, upperBound);
        kotlin.jvm.internal.l.f(lowerBound, "lowerBound");
        kotlin.jvm.internal.l.f(upperBound, "upperBound");
    }

    @Override // rg.InterfaceC3268o
    public final q0 G(AbstractC3250C replacement) {
        q0 q0VarC;
        kotlin.jvm.internal.l.f(replacement, "replacement");
        q0 q0VarG0 = replacement.G0();
        if (q0VarG0 instanceof AbstractC3275w) {
            q0VarC = q0VarG0;
        } else {
            if (!(q0VarG0 instanceof J)) {
                throw new We.h();
            }
            J j10 = (J) q0VarG0;
            q0VarC = C3251D.c(j10, j10.H0(true));
        }
        return E2.x.k(q0VarC, q0VarG0);
    }

    @Override // rg.q0
    public final q0 H0(boolean z4) {
        return C3251D.c(this.b.H0(z4), this.f28034c.H0(z4));
    }

    @Override // rg.q0
    public final q0 J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return C3251D.c(this.b.J0(newAttributes), this.f28034c.J0(newAttributes));
    }

    @Override // rg.AbstractC3275w
    public final J K0() {
        return this.b;
    }

    @Override // rg.AbstractC3275w
    public final String L0(C1456d c1456d, C1456d c1456d2) {
        boolean zN = c1456d2.d.n();
        J j10 = this.f28034c;
        J j11 = this.b;
        if (!zN) {
            return c1456d.F(c1456d.Y(j11), c1456d.Y(j10), s2.i(this));
        }
        return "(" + c1456d.Y(j11) + ".." + c1456d.Y(j10) + ')';
    }

    /* JADX DEBUG: Method merged with bridge method: F0(Lsg/g;)Lrg/C; */
    /* JADX DEBUG: Method merged with bridge method: I0(Lsg/g;)Lrg/q0; */
    @Override // rg.q0
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public final AbstractC3275w F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C3276x((J) kotlinTypeRefiner.c(this.b), (J) kotlinTypeRefiner.c(this.f28034c));
    }

    @Override // rg.AbstractC3275w
    public final String toString() {
        return "(" + this.b + ".." + this.f28034c + ')';
    }

    @Override // rg.InterfaceC3268o
    public final boolean z0() {
        J j10 = this.b;
        return (j10.D0().c() instanceof Bf.Z) && kotlin.jvm.internal.l.a(j10.D0(), this.f28034c.D0());
    }
}
