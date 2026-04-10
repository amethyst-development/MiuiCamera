package rg;

import Bf.InterfaceC0755h;
import rg.Z;
import sg.C3353a;
import ug.InterfaceC3429d;

/* JADX INFO: renamed from: rg.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3270q extends r implements InterfaceC3268o, InterfaceC3429d {
    public final J b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f28032c;

    /* JADX INFO: renamed from: rg.q$a */
    public static final class a {
        public static C3270q a(q0 type, boolean z4) {
            boolean zF;
            kotlin.jvm.internal.l.f(type, "type");
            if (type instanceof C3270q) {
                return (C3270q) type;
            }
            if (!(type.D0() instanceof sg.m) && !(type.D0().c() instanceof Bf.Z) && !(type instanceof sg.i) && !(type instanceof S)) {
                zF = false;
            } else if (type instanceof S) {
                zF = o0.f(type);
            } else {
                InterfaceC0755h interfaceC0755hC = type.D0().c();
                Ef.X x2 = interfaceC0755hC instanceof Ef.X ? (Ef.X) interfaceC0755hC : null;
                zF = (x2 == null || x2.f2322l) ? (z4 && (type.D0().c() instanceof Bf.Z)) ? o0.f(type) : !C3256c.a(C3353a.a(false, true, sg.o.f28369a, null, null, 24), Ae.b.q(type), Z.b.C0397b.f27998a) : true;
            }
            if (!zF) {
                return null;
            }
            if (type instanceof AbstractC3275w) {
                AbstractC3275w abstractC3275w = (AbstractC3275w) type;
                kotlin.jvm.internal.l.a(abstractC3275w.b.D0(), abstractC3275w.f28034c.D0());
            }
            return new C3270q(Ae.b.q(type).H0(false), z4);
        }
    }

    public C3270q(J j10, boolean z4) {
        this.b = j10;
        this.f28032c = z4;
    }

    @Override // rg.r, rg.AbstractC3250C
    public final boolean E0() {
        return false;
    }

    @Override // rg.InterfaceC3268o
    public final q0 G(AbstractC3250C replacement) {
        kotlin.jvm.internal.l.f(replacement, "replacement");
        return N.a(replacement.G0(), this.f28032c);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        return z4 ? this.b.H0(z4) : this;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return new C3270q(this.b.J0(newAttributes), this.f28032c);
    }

    @Override // rg.r
    public final J M0() {
        return this.b;
    }

    @Override // rg.r
    public final r O0(J j10) {
        return new C3270q(j10, this.f28032c);
    }

    @Override // rg.J
    public final String toString() {
        return this.b + " & Any";
    }

    @Override // rg.InterfaceC3268o
    public final boolean z0() {
        J j10 = this.b;
        return (j10.D0() instanceof sg.m) || (j10.D0().c() instanceof Bf.Z);
    }
}
