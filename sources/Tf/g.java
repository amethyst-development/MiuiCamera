package Tf;

import Tf.h;
import Tf.r;
import ag.C1195b;
import ag.C1199f;
import fg.C2604a;
import fg.C2609f;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class g implements r.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ i f8646a;
    public final /* synthetic */ i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ h.a f8647c;
    public final /* synthetic */ C1199f d;
    public final /* synthetic */ ArrayList<Cf.c> e;

    public g(i iVar, h.a aVar, C1199f c1199f, ArrayList arrayList) {
        this.b = iVar;
        this.f8647c = aVar;
        this.d = c1199f;
        this.e = arrayList;
        this.f8646a = iVar;
    }

    @Override // Tf.r.a
    public final void a() {
        this.b.a();
        C2604a c2604a = new C2604a((Cf.c) Xe.u.j0(this.e));
        ((i) this.f8647c).b.put(this.d, c2604a);
    }

    @Override // Tf.r.a
    public final r.a b(C1195b c1195b, C1199f c1199f) {
        return this.f8646a.b(c1195b, c1199f);
    }

    @Override // Tf.r.a
    public final void c(C1199f c1199f, Object obj) {
        this.f8646a.c(c1199f, obj);
    }

    @Override // Tf.r.a
    public final void d(C1199f c1199f, C2609f c2609f) {
        this.f8646a.d(c1199f, c2609f);
    }

    @Override // Tf.r.a
    public final void e(C1199f c1199f, C1195b c1195b, C1199f c1199f2) {
        this.f8646a.e(c1199f, c1195b, c1199f2);
    }

    @Override // Tf.r.a
    public final r.b f(C1199f c1199f) {
        return this.f8646a.f(c1199f);
    }
}
