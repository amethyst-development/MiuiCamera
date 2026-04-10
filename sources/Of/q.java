package Of;

import fg.AbstractC2610g;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import qg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends Lambda implements InterfaceC2906a<qg.j<? extends AbstractC2610g<?>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o f6370a;
    public final /* synthetic */ Rf.n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Mf.g f6371c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(o oVar, Rf.n nVar, Mf.g gVar) {
        super(0);
        this.f6370a = oVar;
        this.b = nVar;
        this.f6371c = gVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final qg.j<? extends AbstractC2610g<?>> invoke() {
        o oVar = this.f6370a;
        qg.c cVar = oVar.b.f5867a.f5840a;
        p pVar = new p(oVar, this.b, this.f6371c);
        cVar.getClass();
        return new c.f(cVar, pVar);
    }
}
