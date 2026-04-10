package sg;

import rg.J;
import rg.Z;
import rg.m0;

/* JADX INFO: renamed from: sg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3355c extends Z.b.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC3354b f28355a;
    public final /* synthetic */ m0 b;

    public C3355c(InterfaceC3354b interfaceC3354b, m0 m0Var) {
        this.f28355a = interfaceC3354b;
        this.b = m0Var;
    }

    @Override // rg.Z.b
    public final ug.h a(Z state, ug.g type) {
        kotlin.jvm.internal.l.f(state, "state");
        kotlin.jvm.internal.l.f(type, "type");
        InterfaceC3354b interfaceC3354b = this.f28355a;
        J jH = interfaceC3354b.h(this.b.h(1, interfaceC3354b.p(type)));
        kotlin.jvm.internal.l.c(jH);
        return jH;
    }
}
