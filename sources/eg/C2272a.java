package eg;

import Xe.w;
import java.util.List;
import kg.i;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.J;
import rg.Y;
import rg.a0;
import rg.f0;
import rg.q0;
import sg.g;
import tg.C3393i;
import ug.InterfaceC3428c;

/* JADX INFO: renamed from: eg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2272a extends J implements InterfaceC3428c {
    public final f0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC2273b f21689c;
    public final boolean d;
    public final Y e;

    public C2272a(f0 typeProjection, InterfaceC2273b constructor, boolean z4, Y attributes) {
        l.f(typeProjection, "typeProjection");
        l.f(constructor, "constructor");
        l.f(attributes, "attributes");
        this.b = typeProjection;
        this.f21689c = constructor;
        this.d = z4;
        this.e = attributes;
    }

    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return w.f10168a;
    }

    @Override // rg.AbstractC3250C
    public final Y C0() {
        return this.e;
    }

    @Override // rg.AbstractC3250C
    public final a0 D0() {
        return this.f21689c;
    }

    @Override // rg.AbstractC3250C
    public final boolean E0() {
        return this.d;
    }

    @Override // rg.AbstractC3250C
    public final AbstractC3250C F0(g kotlinTypeRefiner) {
        l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C2272a(this.b.c(kotlinTypeRefiner), this.f21689c, this.d, this.e);
    }

    @Override // rg.J, rg.q0
    public final q0 H0(boolean z4) {
        if (z4 == this.d) {
            return this;
        }
        return new C2272a(this.b, this.f21689c, z4, this.e);
    }

    @Override // rg.q0
    /* JADX INFO: renamed from: I0 */
    public final q0 F0(g kotlinTypeRefiner) {
        l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        return new C2272a(this.b.c(kotlinTypeRefiner), this.f21689c, this.d, this.e);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        if (z4 == this.d) {
            return this;
        }
        return new C2272a(this.b, this.f21689c, z4, this.e);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        l.f(newAttributes, "newAttributes");
        return new C2272a(this.b, this.f21689c, this.d, newAttributes);
    }

    @Override // rg.AbstractC3250C
    public final i l() {
        return C3393i.b(1, new String[0], true);
    }

    @Override // rg.J
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Captured(");
        sb2.append(this.b);
        sb2.append(')');
        sb2.append(this.d ? "?" : "");
        return sb2.toString();
    }
}
