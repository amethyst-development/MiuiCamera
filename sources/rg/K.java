package rg;

import java.util.List;
import tg.C3389e;
import tg.C3394j;

/* JADX INFO: loaded from: classes6.dex */
public final class K extends J {
    public final a0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final List<f0> f27980c;
    public final boolean d;
    public final kg.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final lf.l<sg.g, J> f27981f;

    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.util.List<? extends rg.f0> */
    /* JADX DEBUG: Multi-variable search result rejected for r6v0, resolved type: lf.l<? super sg.g, ? extends rg.J> */
    /* JADX WARN: Multi-variable type inference failed */
    public K(a0 constructor, List<? extends f0> arguments, boolean z4, kg.i memberScope, lf.l<? super sg.g, ? extends J> lVar) {
        kotlin.jvm.internal.l.f(constructor, "constructor");
        kotlin.jvm.internal.l.f(arguments, "arguments");
        kotlin.jvm.internal.l.f(memberScope, "memberScope");
        this.b = constructor;
        this.f27980c = arguments;
        this.d = z4;
        this.e = memberScope;
        this.f27981f = lVar;
        if (!(memberScope instanceof C3389e) || (memberScope instanceof C3394j)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // rg.AbstractC3250C
    public final List<f0> B0() {
        return this.f27980c;
    }

    @Override // rg.AbstractC3250C
    public final Y C0() {
        Y.b.getClass();
        return Y.f27991c;
    }

    @Override // rg.AbstractC3250C
    public final a0 D0() {
        return this.b;
    }

    @Override // rg.AbstractC3250C
    public final boolean E0() {
        return this.d;
    }

    @Override // rg.AbstractC3250C
    public final AbstractC3250C F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        J jInvoke = this.f27981f.invoke(kotlinTypeRefiner);
        return jInvoke == null ? this : jInvoke;
    }

    @Override // rg.q0
    /* JADX INFO: renamed from: I0 */
    public final q0 F0(sg.g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        J jInvoke = this.f27981f.invoke(kotlinTypeRefiner);
        return jInvoke == null ? this : jInvoke;
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        if (z4 == this.d) {
            return this;
        }
        return z4 ? new H(this) : new G(this);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new L(this, newAttributes);
    }

    @Override // rg.AbstractC3250C
    public final kg.i l() {
        return this.e;
    }
}
