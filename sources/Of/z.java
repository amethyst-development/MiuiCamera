package Of;

import Bf.InterfaceC0759l;
import Ef.AbstractC0800c;
import Eg.V;
import Kf.EnumC0902c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import rg.AbstractC3250C;
import rg.C3251D;
import rg.n0;
import rg.o0;

/* JADX INFO: loaded from: classes6.dex */
public final class z extends AbstractC0800c {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Nf.g f6382k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Rf.x f6383l;

    /* JADX WARN: Illegal instructions before constructor call */
    public z(Nf.g gVar, Rf.x javaTypeParameter, int i10, InterfaceC0759l interfaceC0759l) {
        kotlin.jvm.internal.l.f(javaTypeParameter, "javaTypeParameter");
        Nf.c cVar = gVar.f5867a;
        super(cVar.f5840a, interfaceC0759l, new Nf.e(gVar, javaTypeParameter, false), javaTypeParameter.getName(), 1, false, i10, cVar.f5849m);
        this.f6382k = gVar;
        this.f6383l = javaTypeParameter;
    }

    @Override // Ef.AbstractC0808k
    public final List<AbstractC3250C> B0(List<? extends AbstractC3250C> list) {
        Nf.g gVar = this.f6382k;
        Sf.s sVar = gVar.f5867a.f5854r;
        sVar.getClass();
        List<? extends AbstractC3250C> list2 = list;
        ArrayList arrayList = new ArrayList(Xe.m.y(list2, 10));
        for (AbstractC3250C abstractC3250CB : list2) {
            Sf.r predicate = Sf.r.f8472a;
            kotlin.jvm.internal.l.f(abstractC3250CB, "<this>");
            kotlin.jvm.internal.l.f(predicate, "predicate");
            if (!o0.d(abstractC3250CB, predicate, null) && (abstractC3250CB = sVar.b(new Sf.u(this, false, gVar, EnumC0902c.TYPE_PARAMETER_BOUNDS, false), abstractC3250CB, Xe.w.f10168a, null, false)) == null) {
                abstractC3250CB = abstractC3250CB;
            }
            arrayList.add(abstractC3250CB);
        }
        return arrayList;
    }

    @Override // Ef.AbstractC0808k
    public final void C0(AbstractC3250C type) {
        kotlin.jvm.internal.l.f(type, "type");
    }

    @Override // Ef.AbstractC0808k
    public final List<AbstractC3250C> D0() {
        Collection<Rf.j> upperBounds = this.f6383l.getUpperBounds();
        boolean zIsEmpty = upperBounds.isEmpty();
        Nf.g gVar = this.f6382k;
        if (zIsEmpty) {
            return Bg.l.q(C3251D.c(gVar.f5867a.f5851o.d.e(), gVar.f5867a.f5851o.d.o()));
        }
        Collection<Rf.j> collection = upperBounds;
        ArrayList arrayList = new ArrayList(Xe.m.y(collection, 10));
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(gVar.e.d((Rf.j) it.next(), V.o(n0.b, false, false, this, 3)));
        }
        return arrayList;
    }
}
