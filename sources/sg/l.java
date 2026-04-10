package sg;

import rg.AbstractC3250C;
import rg.C3260g;
import sg.e;
import sg.g;

/* JADX INFO: loaded from: classes6.dex */
public final class l implements k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g.a f28368c;
    public final e d;
    public final dg.m e;

    public l(g.a kotlinTypeRefiner) {
        e.a kotlinTypePreparator = e.a.f28357a;
        kotlin.jvm.internal.l.f(kotlinTypeRefiner, "kotlinTypeRefiner");
        kotlin.jvm.internal.l.f(kotlinTypePreparator, "kotlinTypePreparator");
        this.f28368c = kotlinTypeRefiner;
        this.d = kotlinTypePreparator;
        this.e = new dg.m(dg.m.f21532f, kotlinTypeRefiner, kotlinTypePreparator);
    }

    @Override // sg.k
    public final dg.m a() {
        return this.e;
    }

    @Override // sg.k
    public final g b() {
        return this.f28368c;
    }

    public final boolean c(AbstractC3250C a10, AbstractC3250C b) {
        kotlin.jvm.internal.l.f(a10, "a");
        kotlin.jvm.internal.l.f(b, "b");
        return C3260g.e(C3353a.a(false, false, null, this.d, this.f28368c, 6), a10.G0(), b.G0());
    }

    public final boolean d(AbstractC3250C subtype, AbstractC3250C supertype) {
        kotlin.jvm.internal.l.f(subtype, "subtype");
        kotlin.jvm.internal.l.f(supertype, "supertype");
        return C3260g.i(C3260g.f28011a, C3353a.a(true, false, null, this.d, this.f28368c, 6), subtype.G0(), supertype.G0());
    }
}
