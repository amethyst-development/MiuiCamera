package sg;

import Xe.w;
import java.util.List;
import rg.J;
import rg.Y;
import rg.a0;
import rg.f0;
import rg.q0;
import sg.j;
import sg.j.b;
import tg.C3393i;
import ug.EnumC3427b;
import ug.InterfaceC3428c;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends J implements InterfaceC3428c {
    public final EnumC3427b b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final j f28360c;
    public final q0 d;
    public final Y e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f28361f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f28362g;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public i(EnumC3427b enumC3427b, j jVar, q0 q0Var, Y y10, boolean z4, int i10) {
        if ((i10 & 8) != 0) {
            Y.b.getClass();
            y10 = Y.f27991c;
        }
        this(enumC3427b, jVar, q0Var, y10, (i10 & 16) != 0 ? false : z4, false);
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
        return this.f28360c;
    }

    @Override // rg.AbstractC3250C
    public final boolean E0() {
        return this.f28361f;
    }

    @Override // rg.J, rg.q0
    public final q0 H0(boolean z4) {
        return new i(this.b, this.f28360c, this.d, this.e, z4, 32);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: K0 */
    public final J H0(boolean z4) {
        return new i(this.b, this.f28360c, this.d, this.e, z4, 32);
    }

    @Override // rg.J
    /* JADX INFO: renamed from: L0 */
    public final J J0(Y newAttributes) {
        kotlin.jvm.internal.l.f(newAttributes, "newAttributes");
        return new i(this.b, this.f28360c, this.d, newAttributes, this.f28361f, this.f28362g);
    }

    /* JADX DEBUG: Method merged with bridge method: F0(Lsg/g;)Lrg/C; */
    /* JADX DEBUG: Method merged with bridge method: I0(Lsg/g;)Lrg/q0; */
    @Override // rg.q0
    /* JADX INFO: renamed from: M0, reason: merged with bridge method [inline-methods] */
    public final i F0(g kotlinTypeRefiner) {
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        j jVar = this.f28360c;
        jVar.getClass();
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        f0 f0VarC = jVar.f28363a.c(kotlinTypeRefiner);
        j.b bVar = jVar.b != null ? jVar.new b(kotlinTypeRefiner) : null;
        j jVar2 = jVar.f28364c;
        if (jVar2 == null) {
            jVar2 = jVar;
        }
        j jVar3 = new j(f0VarC, bVar, jVar2, jVar.d);
        q0 q0Var = this.d;
        return new i(this.b, jVar3, q0Var != null ? kotlinTypeRefiner.c(q0Var).G0() : null, this.e, this.f28361f, 32);
    }

    @Override // rg.AbstractC3250C
    public final kg.i l() {
        return C3393i.b(1, new String[0], true);
    }

    public i(EnumC3427b captureStatus, j constructor, q0 q0Var, Y attributes, boolean z4, boolean z7) {
        kotlin.jvm.internal.l.f(captureStatus, "captureStatus");
        kotlin.jvm.internal.l.f(constructor, "constructor");
        kotlin.jvm.internal.l.f(attributes, "attributes");
        this.b = captureStatus;
        this.f28360c = constructor;
        this.d = q0Var;
        this.e = attributes;
        this.f28361f = z4;
        this.f28362g = z7;
    }
}
