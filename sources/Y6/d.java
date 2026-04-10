package Y6;

import J6.C;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class d extends X6.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final X6.c f10260s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final Class<?>[] f10261t;

    public d(X6.c cVar, Class<?>[] clsArr) {
        super(cVar);
        this.f10260s = cVar;
        this.f10261t = clsArr;
    }

    @Override // X6.c
    public final void f(J6.n<Object> nVar) {
        this.f10260s.f(nVar);
    }

    @Override // X6.c
    public final void g(J6.n<Object> nVar) {
        this.f10260s.g(nVar);
    }

    @Override // X6.c
    public final X6.c i(b7.t tVar) {
        return new d(this.f10260s.i(tVar), this.f10261t);
    }

    @Override // X6.c
    public final void j(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        c6.getClass();
        this.f10260s.j(obj, abstractC3745f, c6);
    }

    @Override // X6.c
    public final void k(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        c6.getClass();
        this.f10260s.k(obj, abstractC3745f, c6);
    }
}
