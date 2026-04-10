package N6;

import A.W;
import b7.InterfaceC1356b;
import java.io.IOException;
import java.lang.reflect.Method;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class A extends M6.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final R6.k f5614m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final Method f5615n;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public A(R6.s sVar, J6.i iVar, U6.e eVar, InterfaceC1356b interfaceC1356b, R6.k kVar) {
        super(sVar, iVar, eVar, interfaceC1356b);
        this.f5614m = kVar;
        this.f5615n = kVar.d;
    }

    @Override // M6.u
    public final M6.u A(J6.x xVar) {
        return new A(this, xVar);
    }

    @Override // M6.u
    public final M6.u B(M6.r rVar) {
        return new A(this, this.e, rVar);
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
        return new A(this, jVar, rVar);
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return this.f5614m;
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        if (abstractC3748i.P(EnumC3751l.VALUE_NULL)) {
            return;
        }
        U6.e eVar = this.f5172f;
        J6.x xVar = this.f5171c;
        if (eVar != null) {
            gVar.i("Problem deserializing 'setterless' property (\"" + xVar.f4041a + "\"): no way to handle typed deser with setterless yet");
            throw null;
        }
        try {
            Object objInvoke = this.f5615n.invoke(obj, null);
            if (objInvoke != null) {
                this.e.f(abstractC3748i, gVar, objInvoke);
                return;
            }
            gVar.i("Problem deserializing 'setterless' property '" + xVar.f4041a + "': get method returned null");
            throw null;
        } catch (Exception e) {
            b7.i.D(e);
            b7.i.E(e);
            Throwable thQ = b7.i.q(e);
            throw new J6.k(abstractC3748i, b7.i.i(thQ), thQ);
        }
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        g(abstractC3748i, gVar, obj);
        return obj;
    }

    @Override // M6.u
    public final void j(J6.f fVar) {
        this.f5614m.g(fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    @Override // M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        throw new UnsupportedOperationException(W.h(new StringBuilder("Should never call `set()` on setterless property ('"), this.f5171c.f4041a, "')"));
    }

    @Override // M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        x(obj, obj2);
        throw null;
    }

    public A(A a10, J6.j<?> jVar, M6.r rVar) {
        super(a10, jVar, rVar);
        this.f5614m = a10.f5614m;
        this.f5615n = a10.f5615n;
    }

    public A(A a10, J6.x xVar) {
        super(a10, xVar);
        this.f5614m = a10.f5614m;
        this.f5615n = a10.f5615n;
    }
}
