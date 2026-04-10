package Y6;

import J6.C;
import J6.InterfaceC0893c;
import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public final class p extends J6.n<Object> implements X6.i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U6.h f10285a;
    public final J6.n<Object> b;

    public p(U6.h hVar, J6.n<?> nVar) {
        this.f10285a = hVar;
        this.b = nVar;
    }

    @Override // X6.i
    public final J6.n<?> a(C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<?> nVar = this.b;
        J6.n<?> nVarB = nVar instanceof X6.i ? c6.B(nVar, interfaceC0893c) : nVar;
        return nVarB == nVar ? this : new p(this.f10285a, nVarB);
    }

    @Override // J6.n
    public final Class<Object> c() {
        return Object.class;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        this.b.g(obj, abstractC3745f, c6, this.f10285a);
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        this.b.g(obj, abstractC3745f, c6, hVar);
    }
}
