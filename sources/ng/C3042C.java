package ng;

import bg.AbstractC1383h;
import fg.AbstractC2610g;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;

/* JADX INFO: renamed from: ng.C, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3042C extends Lambda implements InterfaceC2906a<List<? extends Cf.c>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f26815a;
    public final /* synthetic */ AbstractC3044E b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AbstractC1383h.c f26816c;
    public final /* synthetic */ EnumC3052c d;
    public final /* synthetic */ int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Vf.t f26817f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3042C(w wVar, AbstractC3044E abstractC3044E, AbstractC1383h.c cVar, EnumC3052c enumC3052c, int i10, Vf.t tVar) {
        super(0);
        this.f26815a = wVar;
        this.b = abstractC3044E;
        this.f26816c = cVar;
        this.d = enumC3052c;
        this.e = i10;
        this.f26817f = tVar;
    }

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // lf.InterfaceC2906a
    public final List<? extends Cf.c> invoke() {
        InterfaceC3053d<Cf.c, AbstractC2610g<?>> interfaceC3053d = this.f26815a.f26893a.f26872a.e;
        EnumC3052c enumC3052c = this.d;
        return Xe.u.s0(interfaceC3053d.g(this.b, this.f26816c, enumC3052c, this.e, this.f26817f));
    }
}
