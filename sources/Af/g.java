package Af;

import Bf.A;
import Bf.B;
import Bf.EnumC0753f;
import Bf.InterfaceC0758k;
import Ef.C0811n;
import Ef.I;
import Xe.y;
import ag.C1199f;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import lf.InterfaceC2906a;
import rg.C3253F;

/* JADX INFO: loaded from: classes6.dex */
public final class g extends Lambda implements InterfaceC2906a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f942a;
    public final /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f943c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ g(int i10, Object obj, Object obj2) {
        super(0);
        this.f942a = i10;
        this.b = obj;
        this.f943c = obj2;
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // lf.InterfaceC2906a
    public final Object invoke() {
        switch (this.f942a) {
            case 0:
                f fVar = (f) this.b;
                lf.l<B, InterfaceC0758k> lVar = fVar.b;
                I i10 = fVar.f940a;
                InterfaceC0758k interfaceC0758kInvoke = lVar.invoke(i10);
                C1199f c1199f = f.f938g;
                A a10 = A.d;
                EnumC0753f enumC0753f = EnumC0753f.b;
                List listQ = Bg.l.q(i10.d.e());
                qg.c cVar = (qg.c) this.f943c;
                C0811n c0811n = new C0811n(interfaceC0758kInvoke, c1199f, a10, enumC0753f, listQ, cVar);
                c0811n.C0(new a(cVar, c0811n), y.f10170a, null);
                return c0811n;
            default:
                return ((sg.g) this.b).c((ug.g) ((C3253F) this.f943c).f27979c.invoke());
        }
    }
}
