package eg;

import A3.H2;
import Bf.InterfaceC0755h;
import Bf.Z;
import Cf.h;
import kotlin.jvm.internal.l;
import rg.AbstractC3250C;
import rg.f0;
import rg.i0;

/* JADX INFO: renamed from: eg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C2276e extends i0 {
    public final i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ boolean f21692c;

    public C2276e(i0 i0Var, boolean z4) {
        this.f21692c = z4;
        this.b = i0Var;
    }

    @Override // rg.i0
    public final boolean a() {
        return this.b.a();
    }

    @Override // rg.i0
    public final boolean b() {
        return this.f21692c;
    }

    @Override // rg.i0
    public final h c(h annotations) {
        l.f(annotations, "annotations");
        return this.b.c(annotations);
    }

    @Override // rg.i0
    public final f0 d(AbstractC3250C abstractC3250C) {
        f0 f0VarD = this.b.d(abstractC3250C);
        if (f0VarD == null) {
            return null;
        }
        InterfaceC0755h interfaceC0755hC = abstractC3250C.D0().c();
        return C2275d.a(f0VarD, interfaceC0755hC instanceof Z ? (Z) interfaceC0755hC : null);
    }

    @Override // rg.i0
    public final boolean e() {
        return this.b.e();
    }

    @Override // rg.i0
    public final AbstractC3250C f(int i10, AbstractC3250C topLevelType) {
        l.f(topLevelType, "topLevelType");
        H2.j(i10, "position");
        return this.b.f(i10, topLevelType);
    }
}
