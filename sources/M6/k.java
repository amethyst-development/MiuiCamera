package M6;

import b7.InterfaceC1356b;
import java.io.IOException;
import y6.InterfaceC3678b;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final R6.n f5154m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final InterfaceC3678b.a f5155n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public u f5156o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f5157p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f5158q;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public k(J6.x xVar, J6.i iVar, J6.x xVar2, U6.e eVar, InterfaceC1356b interfaceC1356b, R6.n nVar, int i10, InterfaceC3678b.a aVar, J6.w wVar) {
        super(xVar, iVar, xVar2, eVar, interfaceC1356b, wVar);
        this.f5154m = nVar;
        this.f5157p = i10;
        this.f5155n = aVar;
        this.f5156o = null;
    }

    @Override // M6.u
    public final u A(J6.x xVar) {
        return new k(this, xVar);
    }

    @Override // M6.u
    public final u B(r rVar) {
        return new k(this, this.e, rVar);
    }

    @Override // M6.u
    public final u C(J6.j<?> jVar) {
        J6.j<?> jVar2 = this.e;
        if (jVar2 == jVar) {
            return this;
        }
        r rVar = this.f5173g;
        if (jVar2 == rVar) {
            rVar = jVar;
        }
        return new k(this, jVar, rVar);
    }

    public final void D() throws IOException {
        if (this.f5156o != null) {
            return;
        }
        throw new P6.b(null, "No fallback setter/field defined for creator property " + b7.i.y(this.f5171c.f4041a));
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return this.f5154m;
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        D();
        this.f5156o.x(obj, f(abstractC3748i, gVar));
    }

    @Override // R6.v, J6.InterfaceC0893c
    public final J6.w getMetadata() {
        u uVar = this.f5156o;
        J6.w wVar = this.f8254a;
        return uVar != null ? wVar.b(uVar.getMetadata().e) : wVar;
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        D();
        return this.f5156o.y(obj, f(abstractC3748i, gVar));
    }

    @Override // M6.u
    public final void j(J6.f fVar) {
        u uVar = this.f5156o;
        if (uVar != null) {
            uVar.j(fVar);
        }
    }

    @Override // M6.u
    public final int k() {
        return this.f5157p;
    }

    @Override // M6.u
    public final Object m() {
        InterfaceC3678b.a aVar = this.f5155n;
        if (aVar == null) {
            return null;
        }
        return aVar.f30265a;
    }

    @Override // M6.u
    public final String toString() {
        return "[creator property, name " + b7.i.y(this.f5171c.f4041a) + "; inject id '" + m() + "']";
    }

    @Override // M6.u
    public final boolean u() {
        return this.f5158q;
    }

    @Override // M6.u
    public final boolean v() {
        InterfaceC3678b.a aVar = this.f5155n;
        if (aVar != null) {
            Boolean bool = aVar.b;
            if (!(bool == null ? true : bool.booleanValue())) {
                return true;
            }
        }
        return false;
    }

    @Override // M6.u
    public final void w() {
        this.f5158q = true;
    }

    @Override // M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        D();
        this.f5156o.x(obj, obj2);
    }

    @Override // M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        D();
        return this.f5156o.y(obj, obj2);
    }

    public k(k kVar, J6.x xVar) {
        super(kVar, xVar);
        this.f5154m = kVar.f5154m;
        this.f5155n = kVar.f5155n;
        this.f5156o = kVar.f5156o;
        this.f5157p = kVar.f5157p;
        this.f5158q = kVar.f5158q;
    }

    public k(k kVar, J6.j<?> jVar, r rVar) {
        super(kVar, jVar, rVar);
        this.f5154m = kVar.f5154m;
        this.f5155n = kVar.f5155n;
        this.f5156o = kVar.f5156o;
        this.f5157p = kVar.f5157p;
        this.f5158q = kVar.f5158q;
    }
}
