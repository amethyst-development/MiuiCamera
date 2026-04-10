package O6;

import J6.InterfaceC0893c;
import b7.EnumC1355a;
import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class y<T> extends B<T> implements M6.i {
    public final a7.j d;
    public final M6.x e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U6.e f6157f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J6.j<Object> f6158g;

    public y(a7.j jVar, M6.x xVar, U6.e eVar, J6.j jVar2) {
        super(jVar);
        this.e = xVar;
        this.d = jVar;
        this.f6158g = jVar2;
        this.f6157f = eVar;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        a7.j jVar = this.d;
        J6.j<?> jVar2 = this.f6158g;
        J6.j<?> jVarO = jVar2 == null ? gVar.o(jVar.a(), interfaceC0893c) : gVar.z(jVar2, interfaceC0893c, jVar.a());
        U6.e eVar = this.f6157f;
        U6.e eVarF = eVar != null ? eVar.f(interfaceC0893c) : eVar;
        return (jVarO == jVar2 && eVarF == eVar) ? this : o0(eVarF, jVarO);
    }

    @Override // J6.j, M6.r
    public abstract T d(J6.g gVar) throws J6.k;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: O6.y<T> */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // J6.j
    public final T e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        M6.x xVar = this.e;
        if (xVar != null) {
            return (T) f(abstractC3748i, gVar, xVar.v(gVar));
        }
        J6.j<Object> jVar = this.f6158g;
        U6.e eVar = this.f6157f;
        return (T) m0(eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar));
    }

    @Override // J6.j
    public final T f(AbstractC3748i abstractC3748i, J6.g gVar, T t10) throws IOException {
        Object objE;
        J6.f fVar = gVar.f3950c;
        J6.j<Object> jVar = this.f6158g;
        boolean zEquals = jVar.o(fVar).equals(Boolean.FALSE);
        U6.e eVar = this.f6157f;
        if (zEquals || eVar != null) {
            objE = eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar);
        } else {
            Object objL0 = l0(t10);
            if (objL0 == null) {
                return m0(eVar == null ? jVar.e(abstractC3748i, gVar) : jVar.g(abstractC3748i, gVar, eVar));
            }
            objE = jVar.f(abstractC3748i, gVar, objL0);
        }
        return n0(t10, objE);
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        if (abstractC3748i.P(EnumC3751l.VALUE_NULL)) {
            return d(gVar);
        }
        U6.e eVar2 = this.f6157f;
        return eVar2 == null ? e(abstractC3748i, gVar) : m0(eVar2.b(abstractC3748i, gVar));
    }

    @Override // O6.B
    public final M6.x g0() {
        return this.e;
    }

    @Override // O6.B
    public final J6.i h0() {
        return this.d;
    }

    @Override // J6.j
    public final EnumC1355a i() {
        return EnumC1355a.f11423c;
    }

    @Override // J6.j
    public Object j(J6.g gVar) throws J6.k {
        return d(gVar);
    }

    public abstract Object l0(T t10);

    public abstract T m0(Object obj);

    @Override // J6.j
    public final a7.f n() {
        J6.j<Object> jVar = this.f6158g;
        if (jVar != null) {
            return jVar.n();
        }
        return null;
    }

    public abstract T n0(T t10, Object obj);

    @Override // J6.j
    public Boolean o(J6.f fVar) {
        J6.j<Object> jVar = this.f6158g;
        if (jVar == null) {
            return null;
        }
        return jVar.o(fVar);
    }

    public abstract y<T> o0(U6.e eVar, J6.j<?> jVar);
}
