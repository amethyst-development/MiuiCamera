package N6;

import java.io.IOException;
import java.io.Serializable;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends J6.j<Object> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U6.e f5616a;
    public final J6.j<Object> b;

    public B(U6.e eVar, J6.j<?> jVar) {
        this.f5616a = eVar;
        this.b = jVar;
    }

    @Override // J6.j, M6.r
    public final Object d(J6.g gVar) throws J6.k {
        return this.b.d(gVar);
    }

    @Override // J6.j
    public final Object e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        return this.b.g(abstractC3748i, gVar, this.f5616a);
    }

    @Override // J6.j
    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        return this.b.f(abstractC3748i, gVar, obj);
    }

    @Override // J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        throw new IllegalStateException("Type-wrapped deserializer's deserializeWithType should never get called");
    }

    @Override // J6.j
    public final Object j(J6.g gVar) throws J6.k {
        return this.b.j(gVar);
    }

    @Override // J6.j
    public final Class<?> l() {
        return this.b.l();
    }

    @Override // J6.j
    public final a7.f n() {
        return this.b.n();
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return this.b.o(fVar);
    }
}
