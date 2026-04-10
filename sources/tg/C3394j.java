package tg;

import Bf.InterfaceC0755h;
import Bf.InterfaceC0758k;
import ag.C1199f;
import java.util.Collection;
import java.util.Set;
import lf.l;

/* JADX INFO: renamed from: tg.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3394j extends C3389e {
    @Override // tg.C3389e, kg.i
    public final Set<C1199f> a() {
        throw new IllegalStateException();
    }

    @Override // tg.C3389e, kg.i
    public final /* bridge */ /* synthetic */ Collection b(C1199f c1199f, Jf.b bVar) {
        b(c1199f, bVar);
        throw null;
    }

    @Override // tg.C3389e, kg.i
    public final Set<C1199f> c() {
        throw new IllegalStateException();
    }

    @Override // tg.C3389e, kg.l
    public final Collection<InterfaceC0758k> d(kg.d kindFilter, l<? super C1199f, Boolean> nameFilter) {
        kotlin.jvm.internal.l.f(kindFilter, "kindFilter");
        kotlin.jvm.internal.l.f(nameFilter, "nameFilter");
        throw new IllegalStateException(this.b);
    }

    @Override // tg.C3389e, kg.l
    public final InterfaceC0755h e(C1199f name, Jf.b location) {
        kotlin.jvm.internal.l.f(name, "name");
        kotlin.jvm.internal.l.f(location, "location");
        throw new IllegalStateException(this.b + ", required name: " + name);
    }

    @Override // tg.C3389e, kg.i
    public final Set<C1199f> f() {
        throw new IllegalStateException();
    }

    @Override // tg.C3389e, kg.i
    public final /* bridge */ /* synthetic */ Collection g(C1199f c1199f, Jf.b bVar) {
        g(c1199f, bVar);
        throw null;
    }

    @Override // tg.C3389e
    /* JADX INFO: renamed from: h */
    public final Set g(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        throw new IllegalStateException(this.b + ", required name: " + name);
    }

    @Override // tg.C3389e
    /* JADX INFO: renamed from: i */
    public final Set b(C1199f name, Jf.b bVar) {
        kotlin.jvm.internal.l.f(name, "name");
        throw new IllegalStateException(this.b + ", required name: " + name);
    }

    @Override // tg.C3389e
    public final String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("ThrowingScope{"), this.b, '}');
    }
}
