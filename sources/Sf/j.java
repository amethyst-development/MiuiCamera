package Sf;

import rg.AbstractC3250C;
import rg.AbstractC3275w;
import rg.C3251D;
import rg.InterfaceC3268o;
import rg.J;
import rg.Y;
import rg.o0;
import rg.q0;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends rg.r implements InterfaceC3268o {
    public final J b;

    public j(J delegate) {
        kotlin.jvm.internal.l.f(delegate, "delegate");
        this.b = delegate;
    }

    @Override // rg.r, rg.AbstractC3250C
    public final boolean E0() {
        return false;
    }

    @Override // rg.InterfaceC3268o
    public final q0 G(AbstractC3250C replacement) {
        kotlin.jvm.internal.l.f(replacement, "replacement");
        q0 q0VarG0 = replacement.G0();
        if (!o0.g(q0VarG0) && !o0.f(q0VarG0)) {
            return q0VarG0;
        }
        if (q0VarG0 instanceof J) {
            J j10 = (J) q0VarG0;
            J jH0 = j10.H0(false);
            return !o0.g(j10) ? jH0 : new j(jH0);
        }
        if (!(q0VarG0 instanceof AbstractC3275w)) {
            throw new IllegalStateException(("Incorrect type: " + q0VarG0).toString());
        }
        AbstractC3275w abstractC3275w = (AbstractC3275w) q0VarG0;
        J j11 = abstractC3275w.b;
        J jH02 = j11.H0(false);
        if (o0.g(j11)) {
            jH02 = new j(jH02);
        }
        J j12 = abstractC3275w.f28034c;
        J jH03 = j12.H0(false);
        if (o0.g(j12)) {
            jH03 = new j(jH03);
        }
        return E2.x.w(C3251D.c(jH02, jH03), E2.x.h(q0VarG0));
    }

    @Override // rg.J, rg.q0
    public final q0 J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return new j(this.b.J0(newAttributes));
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        return z4 ? this.b.H0(true) : this;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return new j(this.b.J0(newAttributes));
    }

    @Override // rg.r
    public final J M0() {
        return this.b;
    }

    @Override // rg.r
    public final rg.r O0(J j10) {
        return new j(j10);
    }

    @Override // rg.InterfaceC3268o
    public final boolean z0() {
        return true;
    }
}
