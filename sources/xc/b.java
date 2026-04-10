package xc;

import java.util.ArrayList;
import lf.l;
import zc.C3778g;

/* JADX INFO: loaded from: classes4.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3778g f30048a;

    public final void a(ArrayList<Ac.a> arrayList, l<? super Ac.a, Boolean> predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        if (this.f30048a != null) {
            c().g(arrayList, predicate);
        }
    }

    public final void b(ArrayList<Ac.a> arrayList, l<? super Ac.a, Boolean> predicate) {
        kotlin.jvm.internal.l.f(predicate, "predicate");
        if (this.f30048a != null) {
            c().h(arrayList, predicate);
        }
    }

    public final C3778g c() {
        C3778g c3778g = this.f30048a;
        if (c3778g != null) {
            return c3778g;
        }
        kotlin.jvm.internal.l.n("wmLayout");
        throw null;
    }
}
