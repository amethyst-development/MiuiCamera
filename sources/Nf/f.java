package Nf;

import Bf.H;
import Hf.B;
import Nf.k;
import Of.m;
import Rf.t;
import Xe.w;
import ag.C1196c;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.l;
import lf.InterfaceC2906a;
import qg.InterfaceC3195a;
import qg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class f implements H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final g f5865a;
    public final InterfaceC3195a<C1196c, m> b;

    public static final class a extends Lambda implements InterfaceC2906a<m> {
        public final /* synthetic */ t b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(t tVar) {
            super(0);
            this.b = tVar;
        }

        /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
        @Override // lf.InterfaceC2906a
        public final m invoke() {
            return new m(f.this.f5865a, this.b);
        }
    }

    public f(c cVar) {
        this.f5865a = new g(cVar, k.a.f5873a, new We.b());
        this.b = cVar.f5840a.g();
    }

    @Override // Bf.H
    public final boolean a(C1196c fqName) {
        l.f(fqName, "fqName");
        this.f5865a.f5867a.b.getClass();
        new B(fqName);
        return false;
    }

    @Override // Bf.F
    public final List<m> b(C1196c fqName) {
        l.f(fqName, "fqName");
        return Xe.m.B(d(fqName));
    }

    @Override // Bf.H
    public final void c(C1196c fqName, ArrayList arrayList) {
        l.f(fqName, "fqName");
        Ag.a.e(arrayList, d(fqName));
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v3, resolved type: V */
    /* JADX WARN: Multi-variable type inference failed */
    public final m d(C1196c fqName) throws Throwable {
        this.f5865a.f5867a.b.getClass();
        l.f(fqName, "fqName");
        a aVar = new a(new B(fqName));
        c.b bVar = (c.b) this.b;
        bVar.getClass();
        V vInvoke = bVar.invoke(new c.e(fqName, aVar));
        if (vInvoke != 0) {
            return (m) vInvoke;
        }
        c.b.a(3);
        throw null;
    }

    @Override // Bf.F
    public final Collection g(C1196c fqName, lf.l nameFilter) {
        l.f(fqName, "fqName");
        l.f(nameFilter, "nameFilter");
        List<C1196c> listInvoke = d(fqName).f6333l.invoke();
        if (listInvoke == null) {
            listInvoke = w.f10168a;
        }
        return listInvoke;
    }

    public final String toString() {
        return "LazyJavaPackageFragmentProvider of module " + this.f5865a.f5867a.f5851o;
    }
}
