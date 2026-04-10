package ng;

import fg.AbstractC2610g;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: ng.A, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3040A extends Lambda implements InterfaceC2906a<AbstractC2610g<?>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f26811a;
    public final /* synthetic */ Vf.m b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ pg.n f26812c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3040A(w wVar, Vf.m mVar, pg.n nVar) {
        super(0);
        this.f26811a = wVar;
        this.b = mVar;
        this.f26812c = nVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final AbstractC2610g<?> invoke() {
        w wVar = this.f26811a;
        AbstractC3044E abstractC3044EA = wVar.a(wVar.f26893a.f26873c);
        kotlin.jvm.internal.l.c(abstractC3044EA);
        InterfaceC3053d<Cf.c, AbstractC2610g<?>> interfaceC3053d = wVar.f26893a.f26872a.e;
        AbstractC3250C returnType = this.f26812c.getReturnType();
        kotlin.jvm.internal.l.e(returnType, "property.returnType");
        return interfaceC3053d.c(abstractC3044EA, this.b, returnType);
    }
}
