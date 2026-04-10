package rg;

import A3.H2;

/* JADX INFO: renamed from: rg.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3272t extends i0 {
    public static final /* synthetic */ int d = 0;
    public final i0 b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i0 f28033c;

    public C3272t(i0 i0Var, i0 i0Var2) {
        this.b = i0Var;
        this.f28033c = i0Var2;
    }

    @Override // rg.i0
    public final boolean a() {
        return this.b.a() || this.f28033c.a();
    }

    @Override // rg.i0
    public final boolean b() {
        return this.b.b() || this.f28033c.b();
    }

    @Override // rg.i0
    public final Cf.h c(Cf.h annotations) {
        kotlin.jvm.internal.l.f(annotations, "annotations");
        return this.f28033c.c(this.b.c(annotations));
    }

    @Override // rg.i0
    public final f0 d(AbstractC3250C abstractC3250C) {
        f0 f0VarD = this.b.d(abstractC3250C);
        return f0VarD == null ? this.f28033c.d(abstractC3250C) : f0VarD;
    }

    @Override // rg.i0
    public final AbstractC3250C f(int i10, AbstractC3250C topLevelType) {
        kotlin.jvm.internal.l.f(topLevelType, "topLevelType");
        H2.j(i10, "position");
        return this.f28033c.f(i10, this.b.f(i10, topLevelType));
    }
}
