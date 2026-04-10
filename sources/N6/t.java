package N6;

import N6.z;
import java.io.IOException;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class t extends M6.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final M6.u f5667m;

    public static final class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t f5668c;
        public final Object d;

        public a(t tVar, M6.v vVar, Class<?> cls, Object obj) {
            super(vVar, cls);
            this.f5668c = tVar;
            this.d = obj;
        }

        @Override // N6.z.a
        public final void a(Object obj, Object obj2) throws IOException {
            if (obj.equals(this.f5685a.e.b.f30257c)) {
                this.f5668c.x(this.d, obj2);
                return;
            }
            throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj + "] that wasn't previously seen as unresolved.");
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public t(M6.u uVar, R6.B b) {
        super(uVar);
        this.f5667m = uVar;
        this.f5175i = b;
    }

    @Override // M6.u
    public final M6.u A(J6.x xVar) {
        return new t(this, xVar);
    }

    @Override // M6.u
    public final M6.u B(M6.r rVar) {
        return new t(this, this.e, rVar);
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
        return new t(this, jVar, rVar);
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return this.f5667m.a();
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        h(abstractC3748i, gVar, obj);
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        try {
            return this.f5667m.y(obj, f(abstractC3748i, gVar));
        } catch (M6.v e) {
            if (this.f5175i == null && this.e.k() == null) {
                throw new J6.k(abstractC3748i, "Unresolved forward reference but no identity info", e);
            }
            e.e.a(new a(this, e, this.d.f3983a, obj));
            return null;
        }
    }

    @Override // M6.u
    public final void j(J6.f fVar) {
        M6.u uVar = this.f5667m;
        if (uVar != null) {
            uVar.j(fVar);
        }
    }

    @Override // M6.u
    public final int k() {
        return this.f5667m.k();
    }

    @Override // M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        this.f5667m.x(obj, obj2);
    }

    @Override // M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        return this.f5667m.y(obj, obj2);
    }

    public t(t tVar, J6.j<?> jVar, M6.r rVar) {
        super(tVar, jVar, rVar);
        this.f5667m = tVar.f5667m;
        this.f5175i = tVar.f5175i;
    }

    public t(t tVar, J6.x xVar) {
        super(tVar, xVar);
        this.f5667m = tVar.f5667m;
        this.f5175i = tVar.f5175i;
    }
}
