package Y6;

import J6.C;
import b7.t;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public class s extends X6.c {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final b7.t f10287s;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public s(s sVar, t.a aVar, C6.j jVar) {
        super(sVar, jVar);
        this.f10287s = aVar;
    }

    @Override // X6.c
    public final J6.n<Object> d(l lVar, Class<?> cls, C c6) throws J6.k {
        J6.i iVar = this.f10050g;
        J6.n<Object> nVarW = iVar != null ? c6.w(c6.n(iVar, cls), this) : c6.y(cls, this);
        boolean zE = nVarW.e();
        b7.t aVar = this.f10287s;
        if (zE && (nVarW instanceof t)) {
            t.b bVar = b7.t.f11448a;
            aVar = new t.a(aVar, ((t) nVarW).f10288l);
        }
        J6.n<Object> nVarH = nVarW.h(aVar);
        this.f10057n = this.f10057n.b(cls, nVarH);
        return nVarH;
    }

    @Override // X6.c
    public final void g(J6.n<Object> nVar) {
        if (nVar != null) {
            boolean zE = nVar.e();
            b7.t aVar = this.f10287s;
            if (zE && (nVar instanceof t)) {
                t.b bVar = b7.t.f11448a;
                aVar = new t.a(aVar, ((t) nVar).f10288l);
            }
            nVar = nVar.h(aVar);
        }
        super.g(nVar);
    }

    @Override // X6.c
    public final X6.c i(b7.t tVar) {
        return new s(this, new t.a(tVar, this.f10287s), new C6.j(tVar.a(this.f10048c.f1691a)));
    }

    @Override // X6.c
    public void k(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        Object objH = h(obj);
        if (objH == null) {
            return;
        }
        J6.n<Object> nVarD = this.f10054k;
        if (nVarD == null) {
            Class<?> cls = objH.getClass();
            l lVar = this.f10057n;
            J6.n<Object> nVarC = lVar.c(cls);
            nVarD = nVarC == null ? d(lVar, cls, c6) : nVarC;
        }
        Object obj2 = this.f10059p;
        if (obj2 != null) {
            if (InterfaceC3694r.a.d == obj2) {
                if (nVarD.d(c6, objH)) {
                    return;
                }
            } else if (obj2.equals(objH)) {
                return;
            }
        }
        if (objH == obj && e(abstractC3745f, c6, nVarD)) {
            return;
        }
        if (!nVarD.e()) {
            abstractC3745f.s(this.f10048c);
        }
        U6.h hVar = this.f10056m;
        if (hVar == null) {
            nVarD.f(objH, abstractC3745f, c6);
        } else {
            nVarD.g(objH, abstractC3745f, c6, hVar);
        }
    }

    public s(X6.c cVar, b7.t tVar) {
        super(cVar, cVar.f10048c);
        this.f10287s = tVar;
    }
}
