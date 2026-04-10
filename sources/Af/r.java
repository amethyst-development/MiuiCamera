package Af;

import Bf.InterfaceC0752e;
import Bf.InterfaceC0758k;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class r extends Lambda implements InterfaceC2906a<InterfaceC0752e> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Of.e f962a;
    public final /* synthetic */ InterfaceC0752e b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(Of.e eVar, InterfaceC0752e interfaceC0752e) {
        super(0);
        this.f962a = eVar;
        this.b = interfaceC0752e;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    /* JADX WARN: Type inference failed for: r4v1, types: [We.f, java.lang.Object] */
    @Override // lf.InterfaceC2906a
    public final InterfaceC0752e invoke() {
        Of.e eVar = this.f962a;
        Nf.g gVar = eVar.f6291j;
        Nf.c cVar = gVar.f5867a;
        Nf.g gVar2 = new Nf.g(new Nf.c(cVar.f5840a, cVar.b, cVar.f5841c, cVar.d, cVar.e, cVar.f5842f, cVar.f5844h, cVar.f5845i, cVar.f5846j, cVar.f5847k, cVar.f5848l, cVar.f5849m, cVar.f5850n, cVar.f5851o, cVar.f5852p, cVar.f5853q, cVar.f5854r, cVar.f5855s, cVar.f5856t, cVar.f5857u, cVar.f5858v, cVar.f5859w), gVar.b, gVar.f5868c);
        InterfaceC0758k containingDeclaration = eVar.d();
        kotlin.jvm.internal.l.e(containingDeclaration, "containingDeclaration");
        return new Of.e(gVar2, containingDeclaration, eVar.f6289h, this.b);
    }
}
