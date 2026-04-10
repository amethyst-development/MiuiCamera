package ng;

import fg.AbstractC2610g;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: ng.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3041B extends Lambda implements InterfaceC2906a<qg.j<? extends AbstractC2610g<?>>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f26813a;
    public final /* synthetic */ Vf.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pg.n f26814c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3041B(w wVar, Vf.m mVar, pg.n nVar) {
        super(0);
        this.f26813a = wVar;
        this.b = mVar;
        this.f26814c = nVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final qg.j<? extends AbstractC2610g<?>> invoke() {
        w wVar = this.f26813a;
        return wVar.f26893a.f26872a.f26854a.d(new C3040A(wVar, this.b, this.f26814c));
    }
}
