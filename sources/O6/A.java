package O6;

import J6.InterfaceC0893c;
import java.io.IOException;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class A<T> extends B<T> implements M6.i, M6.s {
    public final b7.k<Object, T> d;
    public final J6.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.j<Object> f6032f;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A(N6.l lVar) {
        super((Class<?>) Object.class);
        this.d = lVar;
        this.e = null;
        this.f6032f = null;
    }

    @Override // M6.i
    public final J6.j<?> a(J6.g gVar, InterfaceC0893c interfaceC0893c) throws J6.k {
        b7.k<Object, T> kVar = this.d;
        J6.j<?> jVar = this.f6032f;
        if (jVar == null) {
            gVar.e();
            J6.i inputType = kVar.getInputType();
            J6.j<Object> jVarO = gVar.o(inputType, interfaceC0893c);
            b7.i.F(this, A.class, "withDelegate");
            return new A(kVar, inputType, jVarO);
        }
        J6.i iVar = this.e;
        J6.j<?> jVarZ = gVar.z(jVar, interfaceC0893c, iVar);
        if (jVarZ == jVar) {
            return this;
        }
        b7.i.F(this, A.class, "withDelegate");
        return new A(kVar, iVar, jVarZ);
    }

    @Override // M6.s
    public final void c(J6.g gVar) throws J6.k {
        Object obj = this.f6032f;
        if (obj == null || !(obj instanceof M6.s)) {
            return;
        }
        ((M6.s) obj).c(gVar);
    }

    @Override // J6.j
    public final T e(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        Object objE = this.f6032f.e(abstractC3748i, gVar);
        if (objE == null) {
            return null;
        }
        return this.d.convert(objE);
    }

    @Override // J6.j
    public final T f(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        J6.i iVar = this.e;
        if (iVar.f3983a.isAssignableFrom(obj.getClass())) {
            return (T) this.f6032f.f(abstractC3748i, gVar, obj);
        }
        throw new UnsupportedOperationException(String.format("Cannot update object of type %s (using deserializer for type %s)".concat(obj.getClass().getName()), iVar));
    }

    @Override // O6.B, J6.j
    public final Object g(AbstractC3748i abstractC3748i, J6.g gVar, U6.e eVar) throws IOException {
        Object objE = this.f6032f.e(abstractC3748i, gVar);
        if (objE == null) {
            return null;
        }
        return this.d.convert(objE);
    }

    @Override // O6.B, J6.j
    public final Class<?> l() {
        return this.f6032f.l();
    }

    @Override // J6.j
    public final a7.f n() {
        return this.f6032f.n();
    }

    @Override // J6.j
    public final Boolean o(J6.f fVar) {
        return this.f6032f.o(fVar);
    }

    public A(b7.k<Object, T> kVar, J6.i iVar, J6.j<?> jVar) {
        super(iVar);
        this.d = kVar;
        this.e = iVar;
        this.f6032f = jVar;
    }
}
