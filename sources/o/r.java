package o;

import java.util.ArrayList;
import java.util.List;
import p.AbstractC3123a;
import p.C3125c;
import t.r;

/* JADX INFO: loaded from: classes.dex */
public final class r implements InterfaceC3066b, AbstractC3123a.InterfaceC0375a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f27047a;
    public final ArrayList b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final r.a f27048c;
    public final C3125c d;
    public final C3125c e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3125c f27049f;

    public r(u.b bVar, t.r rVar) {
        rVar.getClass();
        this.f27047a = rVar.e;
        this.f27048c = rVar.f28437a;
        AbstractC3123a<Float, Float> abstractC3123aA = rVar.b.a();
        this.d = (C3125c) abstractC3123aA;
        AbstractC3123a<Float, Float> abstractC3123aA2 = rVar.f28438c.a();
        this.e = (C3125c) abstractC3123aA2;
        AbstractC3123a<Float, Float> abstractC3123aA3 = rVar.d.a();
        this.f27049f = (C3125c) abstractC3123aA3;
        bVar.b(abstractC3123aA);
        bVar.b(abstractC3123aA2);
        bVar.b(abstractC3123aA3);
        abstractC3123aA.a(this);
        abstractC3123aA2.a(this);
        abstractC3123aA3.a(this);
    }

    public final void b(AbstractC3123a.InterfaceC0375a interfaceC0375a) {
        this.b.add(interfaceC0375a);
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.b;
            if (i10 >= arrayList.size()) {
                return;
            }
            ((AbstractC3123a.InterfaceC0375a) arrayList.get(i10)).d();
            i10++;
        }
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
    }
}
