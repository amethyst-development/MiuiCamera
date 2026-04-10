package ng;

import bg.AbstractC1383h;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
public final class v extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f26891a;
    public final /* synthetic */ AbstractC1383h.c b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ EnumC3052c f26892c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(w wVar, AbstractC1383h.c cVar, EnumC3052c enumC3052c) {
        super(0);
        this.f26891a = wVar;
        this.b = cVar;
        this.f26892c = enumC3052c;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends Cf.c> invoke() {
        w wVar = this.f26891a;
        AbstractC3044E abstractC3044EA = wVar.a(wVar.f26893a.f26873c);
        List<? extends Cf.c> listS0 = abstractC3044EA != null ? Xe.u.s0(wVar.f26893a.f26872a.e.f(abstractC3044EA, this.b, this.f26892c)) : null;
        return listS0 == null ? Xe.w.f10168a : listS0;
    }
}
