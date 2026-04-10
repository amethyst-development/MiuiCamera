package N6;

import b7.InterfaceC1356b;
import java.io.IOException;
import java.lang.reflect.Method;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class o extends M6.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final R6.k f5657m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient Method f5658n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5659o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public o(R6.s sVar, J6.i iVar, U6.e eVar, InterfaceC1356b interfaceC1356b, R6.k kVar) {
        super(sVar, iVar, eVar, interfaceC1356b);
        this.f5657m = kVar;
        this.f5658n = kVar.d;
        this.f5659o = q.a(this.f5173g);
    }

    @Override // M6.u
    public final M6.u A(J6.x xVar) {
        return new o(this, xVar);
    }

    @Override // M6.u
    public final M6.u B(M6.r rVar) {
        return new o(this, this.e, rVar);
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
        return new o(this, jVar, rVar);
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return this.f5657m;
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object objG;
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        M6.r rVar = this.f5173g;
        boolean z4 = this.f5659o;
        if (!zP) {
            J6.j<Object> jVar = this.e;
            U6.e eVar = this.f5172f;
            if (eVar == null) {
                Object objE = jVar.e(abstractC3748i, gVar);
                if (objE != null) {
                    objG = objE;
                } else if (z4) {
                    return;
                } else {
                    objG = rVar.d(gVar);
                }
            } else {
                objG = jVar.g(abstractC3748i, gVar, eVar);
            }
        } else if (z4) {
            return;
        } else {
            objG = rVar.d(gVar);
        }
        try {
            this.f5658n.invoke(obj, objG);
        } catch (Exception e) {
            d(abstractC3748i, e, objG);
            throw null;
        }
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object objG;
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        M6.r rVar = this.f5173g;
        boolean z4 = this.f5659o;
        if (!zP) {
            J6.j<Object> jVar = this.e;
            U6.e eVar = this.f5172f;
            if (eVar == null) {
                Object objE = jVar.e(abstractC3748i, gVar);
                if (objE != null) {
                    objG = objE;
                } else {
                    if (z4) {
                        return obj;
                    }
                    objG = rVar.d(gVar);
                }
            } else {
                objG = jVar.g(abstractC3748i, gVar, eVar);
            }
        } else {
            if (z4) {
                return obj;
            }
            objG = rVar.d(gVar);
        }
        try {
            Object objInvoke = this.f5658n.invoke(obj, objG);
            return objInvoke == null ? obj : objInvoke;
        } catch (Exception e) {
            this.d(abstractC3748i, e, objG);
            throw null;
        }
    }

    @Override // M6.u
    public final void j(J6.f fVar) {
        this.f5657m.g(fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    @Override // M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        try {
            this.f5658n.invoke(obj, obj2);
        } catch (Exception e) {
            d(null, e, obj2);
            throw null;
        }
    }

    @Override // M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        try {
            Object objInvoke = this.f5658n.invoke(obj, obj2);
            return objInvoke == null ? obj : objInvoke;
        } catch (Exception e) {
            this.d(null, e, obj2);
            throw null;
        }
    }

    public o(o oVar, J6.j<?> jVar, M6.r rVar) {
        super(oVar, jVar, rVar);
        this.f5657m = oVar.f5657m;
        this.f5658n = oVar.f5658n;
        this.f5659o = q.a(rVar);
    }

    public o(o oVar, J6.x xVar) {
        super(oVar, xVar);
        this.f5657m = oVar.f5657m;
        this.f5658n = oVar.f5658n;
        this.f5659o = oVar.f5659o;
    }
}
