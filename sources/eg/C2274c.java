package eg;

import Bf.InterfaceC0755h;
import Bf.Z;
import Xe.w;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.f0;
import sg.j;

/* JADX INFO: renamed from: eg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2274c implements InterfaceC2273b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final f0 f21690a;
    public j b;

    public C2274c(f0 projection) {
        l.f(projection, "projection");
        this.f21690a = projection;
        projection.b();
    }

    @Override // eg.InterfaceC2273b
    public final f0 b() {
        return this.f21690a;
    }

    @Override // rg.a0
    public final /* bridge */ /* synthetic */ InterfaceC0755h c() {
        return null;
    }

    @Override // rg.a0
    public final boolean d() {
        return false;
    }

    @Override // rg.a0
    public final Collection<AbstractC3250C> g() {
        f0 f0Var = this.f21690a;
        AbstractC3250C type = f0Var.b() == 3 ? f0Var.getType() : j().o();
        l.e(type, "if (projection.projectio… builtIns.nullableAnyType");
        return Bg.l.q(type);
    }

    @Override // rg.a0
    public final List<Z> getParameters() {
        return w.f10168a;
    }

    @Override // rg.a0
    public final yf.j j() {
        yf.j jVarJ = this.f21690a.getType().D0().j();
        l.e(jVarJ, "projection.type.constructor.builtIns");
        return jVarJ;
    }

    public final String toString() {
        return "CapturedTypeConstructor(" + this.f21690a + ')';
    }
}
