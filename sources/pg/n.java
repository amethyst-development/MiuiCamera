package pg;

import Bf.A;
import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import Bf.M;
import Bf.U;
import Ef.N;
import ag.C1199f;
import bg.InterfaceC1391p;

/* JADX INFO: loaded from: classes6.dex */
public final class n extends N implements InterfaceC3162b {

    /* JADX INFO: renamed from: Y, reason: collision with root package name */
    public final Vf.m f27556Y;

    /* JADX INFO: renamed from: Z, reason: collision with root package name */
    public final Xf.c f27557Z;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public final Xf.g f27558a0;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public final Xf.h f27559b0;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public final Tf.m f27560c0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(InterfaceC0758k containingDeclaration, M m4, Cf.h annotations, A modality, Bf.r visibility, boolean z4, C1199f name, InterfaceC0749b.a kind, boolean z7, boolean z10, boolean z11, boolean z12, boolean z13, Vf.m proto, Xf.c nameResolver, Xf.g typeTable, Xf.h versionRequirementTable, Tf.m mVar) {
        super(containingDeclaration, m4, annotations, modality, visibility, z4, name, kind, U.f1202v, z7, z10, z13, z11, z12);
        kotlin.jvm.internal.l.f(containingDeclaration, "containingDeclaration");
        kotlin.jvm.internal.l.f(annotations, "annotations");
        kotlin.jvm.internal.l.f(modality, "modality");
        kotlin.jvm.internal.l.f(visibility, "visibility");
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(proto, "proto");
        kotlin.jvm.internal.l.f(nameResolver, "nameResolver");
        kotlin.jvm.internal.l.f(typeTable, "typeTable");
        kotlin.jvm.internal.l.f(versionRequirementTable, "versionRequirementTable");
        this.f27556Y = proto;
        this.f27557Z = nameResolver;
        this.f27558a0 = typeTable;
        this.f27559b0 = versionRequirementTable;
        this.f27560c0 = mVar;
    }

    @Override // Ef.N
    public final N E0(InterfaceC0758k newOwner, A newModality, Bf.r newVisibility, M m4, InterfaceC0749b.a kind, C1199f newName) {
        kotlin.jvm.internal.l.f(newOwner, "newOwner");
        kotlin.jvm.internal.l.f(newModality, "newModality");
        kotlin.jvm.internal.l.f(newVisibility, "newVisibility");
        kotlin.jvm.internal.l.f(kind, "kind");
        kotlin.jvm.internal.l.f(newName, "newName");
        return new n(newOwner, m4, getAnnotations(), newModality, newVisibility, this.f2337f, newName, kind, this.f2289n, this.f2290o, isExternal(), this.f2293r, this.f2291p, this.f27556Y, this.f27557Z, this.f27558a0, this.f27559b0, this.f27560c0);
    }

    @Override // pg.k
    public final InterfaceC1391p F() {
        return this.f27556Y;
    }

    @Override // pg.k
    public final Xf.c X() {
        return this.f27557Z;
    }

    @Override // pg.k
    public final j Y() {
        return this.f27560c0;
    }

    @Override // Ef.N, Bf.InterfaceC0772z
    public final boolean isExternal() {
        return Xf.b.f10177D.c(this.f27556Y.d).booleanValue();
    }

    @Override // pg.k
    public final Xf.g v() {
        return this.f27558a0;
    }
}
