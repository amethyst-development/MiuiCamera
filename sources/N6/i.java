package N6;

import R6.C1046h;
import b7.InterfaceC1356b;
import java.io.IOException;
import java.lang.reflect.Field;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class i extends M6.u {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C1046h f5648m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient Field f5649n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f5650o;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(R6.s sVar, J6.i iVar, U6.e eVar, InterfaceC1356b interfaceC1356b, C1046h c1046h) {
        super(sVar, iVar, eVar, interfaceC1356b);
        this.f5648m = c1046h;
        this.f5649n = c1046h.f8228c;
        this.f5650o = q.a(this.f5173g);
    }

    @Override // M6.u
    public final M6.u A(J6.x xVar) {
        return new i(this, xVar);
    }

    @Override // M6.u
    public final M6.u B(M6.r rVar) {
        return new i(this, this.e, rVar);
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
        return new i(this, jVar, rVar);
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return this.f5648m;
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object objG;
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        M6.r rVar = this.f5173g;
        boolean z4 = this.f5650o;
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
            this.f5649n.set(obj, objG);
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
        boolean z4 = this.f5650o;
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
            this.f5649n.set(obj, objG);
            return obj;
        } catch (Exception e) {
            d(abstractC3748i, e, objG);
            throw null;
        }
    }

    @Override // M6.u
    public final void j(J6.f fVar) {
        b7.i.e(this.f5649n, fVar.k(J6.p.OVERRIDE_PUBLIC_ACCESS_MODIFIERS));
    }

    @Override // M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        try {
            this.f5649n.set(obj, obj2);
        } catch (Exception e) {
            d(null, e, obj2);
            throw null;
        }
    }

    @Override // M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        try {
            this.f5649n.set(obj, obj2);
            return obj;
        } catch (Exception e) {
            d(null, e, obj2);
            throw null;
        }
    }

    public i(i iVar, J6.j<?> jVar, M6.r rVar) {
        super(iVar, jVar, rVar);
        this.f5648m = iVar.f5648m;
        this.f5649n = iVar.f5649n;
        this.f5650o = q.a(rVar);
    }

    public i(i iVar, J6.x xVar) {
        super(iVar, xVar);
        this.f5648m = iVar.f5648m;
        this.f5649n = iVar.f5649n;
        this.f5650o = iVar.f5650o;
    }
}
