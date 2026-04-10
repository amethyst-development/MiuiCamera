package pg;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.T;
import Bf.U;
import Ef.AbstractC0820x;
import Ef.S;
import ag.C1199f;
import bg.InterfaceC1391p;

/* JADX INFO: loaded from: classes6.dex */
public final class o extends S implements InterfaceC3162b {

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Vf.h f27561c0;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Xf.c f27562d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Xf.g f27563e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Xf.h f27564f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Tf.m f27565g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(InterfaceC0758k containingDeclaration, T t10, Cf.h annotations, C1199f c1199f, InterfaceC0749b.a kind, Vf.h proto, Xf.c nameResolver, Xf.g typeTable, Xf.h versionRequirementTable, Tf.m mVar, U u10) {
        super(containingDeclaration, t10, annotations, c1199f, kind, u10 == null ? U.f1202v : u10);
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(versionRequirementTable, "versionRequirementTable");
        this.f27561c0 = proto;
        this.f27562d0 = nameResolver;
        this.f27563e0 = typeTable;
        this.f27564f0 = versionRequirementTable;
        this.f27565g0 = mVar;
    }

    @Override // Ef.S, Ef.AbstractC0820x
    public final AbstractC0820x C0(InterfaceC0749b.a kind, InterfaceC0758k newOwner, InterfaceC0767u interfaceC0767u, U u10, Cf.h annotations, C1199f c1199f) {
        C1199f c1199f2;
        kotlin.jvm.internal.l.f(newOwner, "newOwner");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        T t10 = (T) interfaceC0767u;
        if (c1199f == null) {
            C1199f name = getName();
            kotlin.jvm.internal.l.e(name, "name");
            c1199f2 = name;
        } else {
            c1199f2 = c1199f;
        }
        o oVar = new o(newOwner, t10, annotations, c1199f2, kind, this.f27561c0, this.f27562d0, this.f27563e0, this.f27564f0, this.f27565g0, u10);
        oVar.f2399x = this.f2399x;
        return oVar;
    }

    @Override // pg.k
    public final InterfaceC1391p F() {
        return this.f27561c0;
    }

    @Override // pg.k
    public final Xf.c X() {
        return this.f27562d0;
    }

    @Override // pg.k
    public final j Y() {
        return this.f27565g0;
    }

    @Override // pg.k
    public final Xf.g v() {
        return this.f27563e0;
    }
}
