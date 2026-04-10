package N6;

import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class u extends M6.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final s f5669m;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u(s sVar, J6.w wVar) {
        super(sVar.b, sVar.f5664a, wVar, sVar.e);
        this.f5669m = sVar;
    }

    @Override // M6.u
    public final M6.u A(J6.x xVar) {
        return new u(this, xVar);
    }

    @Override // M6.u
    public final M6.u B(M6.r rVar) {
        return new u(this, this.e, rVar);
    }

    @Override // M6.u
    public final M6.u C(J6.j<?> jVar) {
        J6.j<?> jVar2 = this.e;
        if (jVar2 == jVar) {
            return this;
        }
        M6.r rVar = this.f5173g;
        if (jVar2 == rVar) {
            rVar = jVar;
        }
        return new u(this, jVar, rVar);
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return null;
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        h(abstractC3748i, gVar, obj);
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        if (abstractC3748i.P(EnumC3751l.VALUE_NULL)) {
            return null;
        }
        Object objE = this.e.e(abstractC3748i, gVar);
        s sVar = this.f5669m;
        gVar.s(objE, sVar.f5665c, sVar.d).b(obj);
        M6.u uVar = sVar.f5666f;
        return uVar != null ? uVar.y(obj, objE) : obj;
    }

    @Override // M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        y(obj, obj2);
    }

    @Override // M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        M6.u uVar = this.f5669m.f5666f;
        if (uVar != null) {
            return uVar.y(obj, obj2);
        }
        throw new UnsupportedOperationException("Should not call set() on ObjectIdProperty that has no SettableBeanProperty");
    }

    public u(u uVar, J6.j<?> jVar, M6.r rVar) {
        super(uVar, jVar, rVar);
        this.f5669m = uVar.f5669m;
    }

    public u(u uVar, J6.x xVar) {
        super(uVar, xVar);
        this.f5669m = uVar.f5669m;
    }
}
