package ng;

import Bf.InterfaceC0754g;
import ag.C1196c;
import ag.C1199f;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import og.C3112a;
import og.c;
import qg.c;

/* JADX INFO: renamed from: ng.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC3051b implements Bf.H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final qg.c f26840a;
    public final Gf.e b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Ef.I f26841c;
    public l d;
    public final qg.h<C1196c, Bf.E> e;

    public AbstractC3051b(qg.c cVar, Gf.e eVar, Ef.I i10) {
        this.f26840a = cVar;
        this.b = eVar;
        this.f26841c = i10;
        this.e = cVar.b(new C3050a(this));
    }

    @Override // Bf.H
    public final boolean a(C1196c fqName) throws IOException {
        InputStream inputStreamA;
        InterfaceC0754g interfaceC0754gA;
        kotlin.jvm.internal.l.f(fqName, "fqName");
        qg.h<C1196c, Bf.E> hVar = this.e;
        Object obj = ((c.j) hVar).b.get(fqName);
        if (obj == null || obj == c.l.b) {
            Af.v vVar = (Af.v) this;
            Gf.e eVar = vVar.b;
            if (fqName.h(yf.m.f30449j)) {
                C3112a.f27259m.getClass();
                String strA = C3112a.a(fqName);
                eVar.b.getClass();
                inputStreamA = og.d.a(strA);
            } else {
                inputStreamA = null;
            }
            interfaceC0754gA = inputStreamA != null ? c.a.a(fqName, vVar.f26840a, vVar.f26841c, inputStreamA) : null;
        } else {
            interfaceC0754gA = (Bf.E) hVar.invoke(fqName);
        }
        return interfaceC0754gA == null;
    }

    @Override // Bf.F
    public final List<Bf.E> b(C1196c fqName) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        return Xe.m.B(this.e.invoke(fqName));
    }

    @Override // Bf.H
    public final void c(C1196c fqName, ArrayList arrayList) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        Ag.a.e(arrayList, this.e.invoke(fqName));
    }

    @Override // Bf.F
    public final Collection<C1196c> g(C1196c fqName, lf.l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(fqName, "fqName");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        return Xe.y.f10170a;
    }
}
