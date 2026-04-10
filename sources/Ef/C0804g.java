package Ef;

import Bf.InterfaceC0755h;
import hg.C2718b;
import java.util.Collection;
import java.util.List;
import rg.AbstractC3250C;

/* JADX INFO: renamed from: Ef.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0804g implements rg.a0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AbstractC0803f f2344a;

    public C0804g(AbstractC0803f abstractC0803f) {
        this.f2344a = abstractC0803f;
    }

    @Override // rg.a0
    public final InterfaceC0755h c() {
        return this.f2344a;
    }

    @Override // rg.a0
    public final boolean d() {
        return true;
    }

    @Override // rg.a0
    public final Collection<AbstractC3250C> g() {
        Collection<AbstractC3250C> collectionG = ((pg.p) this.f2344a).u0().D0().g();
        kotlin.jvm.internal.l.e(collectionG, "declarationDescriptor.un…pe.constructor.supertypes");
        return collectionG;
    }

    /* JADX DEBUG: Type inference failed for r0v3. Raw type applied. Possible types: java.util.List<? extends Bf.Z>, java.util.List<Bf.Z> */
    @Override // rg.a0
    public final List<Bf.Z> getParameters() {
        List list = ((pg.p) this.f2344a).f27575q;
        if (list != null) {
            return list;
        }
        kotlin.jvm.internal.l.n("typeConstructorParameters");
        throw null;
    }

    @Override // rg.a0
    public final yf.j j() {
        return C2718b.e(this.f2344a);
    }

    public final String toString() {
        return "[typealias " + this.f2344a.getName().b() + ']';
    }
}
