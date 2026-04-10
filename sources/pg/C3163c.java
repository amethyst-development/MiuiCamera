package pg;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0752e;
import Bf.InterfaceC0757j;
import Bf.InterfaceC0758k;
import Bf.InterfaceC0767u;
import Bf.U;
import Ef.AbstractC0820x;
import Ef.C0809l;
import ag.C1199f;
import bg.InterfaceC1391p;

/* JADX INFO: renamed from: pg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3163c extends C0809l implements InterfaceC3162b {

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public final Vf.c f27488d0;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public final Xf.c f27489e0;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public final Xf.g f27490f0;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public final Xf.h f27491g0;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public final Tf.m f27492h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3163c(InterfaceC0752e containingDeclaration, InterfaceC0757j interfaceC0757j, Cf.h annotations, boolean z4, InterfaceC0749b.a kind, Vf.c proto, Xf.c nameResolver, Xf.g typeTable, Xf.h versionRequirementTable, Tf.m mVar, U u10) {
        super(containingDeclaration, interfaceC0757j, annotations, z4, kind, u10 == null ? U.f1202v : u10);
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(versionRequirementTable, "versionRequirementTable");
        this.f27488d0 = proto;
        this.f27489e0 = nameResolver;
        this.f27490f0 = typeTable;
        this.f27491g0 = versionRequirementTable;
        this.f27492h0 = mVar;
    }

    @Override // Ef.C0809l, Ef.AbstractC0820x
    public final /* bridge */ /* synthetic */ AbstractC0820x C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, U u10, Cf.h hVar, C1199f c1199f) {
        return P0(interfaceC0758k, interfaceC0767u, aVar, hVar, u10);
    }

    @Override // pg.k
    public final InterfaceC1391p F() {
        return this.f27488d0;
    }

    @Override // Ef.C0809l
    /* JADX INFO: renamed from: L0 */
    public final /* bridge */ /* synthetic */ C0809l C0(InterfaceC0749b.a aVar, InterfaceC0758k interfaceC0758k, InterfaceC0767u interfaceC0767u, U u10, Cf.h hVar, C1199f c1199f) {
        return P0(interfaceC0758k, interfaceC0767u, aVar, hVar, u10);
    }

    public final C3163c P0(InterfaceC0758k newOwner, InterfaceC0767u interfaceC0767u, InterfaceC0749b.a kind, Cf.h annotations, U u10) {
        kotlin.jvm.internal.l.f(newOwner, "newOwner");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        C3163c c3163c = new C3163c((InterfaceC0752e) newOwner, (InterfaceC0757j) interfaceC0767u, annotations, this.f2355c0, kind, this.f27488d0, this.f27489e0, this.f27490f0, this.f27491g0, this.f27492h0, u10);
        c3163c.f2399x = this.f2399x;
        return c3163c;
    }

    @Override // pg.k
    public final Xf.c X() {
        return this.f27489e0;
    }

    @Override // pg.k
    public final j Y() {
        return this.f27492h0;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0772z
    public final boolean isExternal() {
        return false;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final boolean isInline() {
        return false;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final boolean isSuspend() {
        return false;
    }

    @Override // Ef.AbstractC0820x, Bf.InterfaceC0767u
    public final boolean s() {
        return false;
    }

    @Override // pg.k
    public final Xf.g v() {
        return this.f27490f0;
    }
}
