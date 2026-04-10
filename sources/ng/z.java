package ng;

import fg.AbstractC2610g;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends Lambda implements InterfaceC2906a<qg.j<? extends AbstractC2610g<?>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f26900a;
    public final /* synthetic */ Vf.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pg.n f26901c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(w wVar, Vf.m mVar, pg.n nVar) {
        super(0);
        this.f26900a = wVar;
        this.b = mVar;
        this.f26901c = nVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final qg.j<? extends AbstractC2610g<?>> invoke() {
        w wVar = this.f26900a;
        return wVar.f26893a.f26872a.f26854a.d(new y(wVar, this.b, this.f26901c));
    }
}
