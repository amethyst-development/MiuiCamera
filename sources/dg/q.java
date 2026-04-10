package dg;

import Bf.InterfaceC0749b;

/* JADX INFO: loaded from: classes6.dex */
public final class q implements lf.l<InterfaceC0749b, We.s> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Wg.b f21539a;
    public final /* synthetic */ InterfaceC0749b b;

    public q(Wg.b bVar, InterfaceC0749b interfaceC0749b) {
        this.f21539a = bVar;
        this.b = interfaceC0749b;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.l
    public final We.s invoke(InterfaceC0749b interfaceC0749b) {
        InterfaceC0749b second = interfaceC0749b;
        Wg.b bVar = this.f21539a;
        InterfaceC0749b interfaceC0749b2 = this.b;
        kotlin.jvm.internal.l.f(second, "second");
        bVar.j(interfaceC0749b2, second);
        return We.s.f9920a;
    }
}
