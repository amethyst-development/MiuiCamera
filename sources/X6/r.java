package X6;

import J6.C;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class r extends c {
    @Override // X6.c
    public final void j(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        Object objM = m(c6);
        if (objM == null) {
            J6.n<Object> nVar = this.f10055l;
            if (nVar != null) {
                nVar.f(null, abstractC3745f, c6);
                return;
            } else {
                abstractC3745f.t();
                return;
            }
        }
        J6.n<Object> nVarD = this.f10054k;
        if (nVarD == null) {
            Class<?> cls = objM.getClass();
            Y6.l lVar = this.f10057n;
            J6.n<Object> nVarC = lVar.c(cls);
            nVarD = nVarC == null ? d(lVar, cls, c6) : nVarC;
        }
        Object obj2 = this.f10059p;
        if (obj2 != null) {
            if (InterfaceC3694r.a.d == obj2) {
                if (nVarD.d(c6, objM)) {
                    l(abstractC3745f, c6);
                    return;
                }
            } else if (obj2.equals(objM)) {
                l(abstractC3745f, c6);
                return;
            }
        }
        if (objM == obj && e(abstractC3745f, c6, nVarD)) {
            return;
        }
        U6.h hVar = this.f10056m;
        if (hVar == null) {
            nVarD.f(objM, abstractC3745f, c6);
        } else {
            nVarD.g(objM, abstractC3745f, c6, hVar);
        }
    }

    @Override // X6.c
    public final void k(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        Object objM = m(c6);
        C6.j jVar = this.f10048c;
        if (objM == null) {
            if (this.f10055l != null) {
                abstractC3745f.s(jVar);
                this.f10055l.f(null, abstractC3745f, c6);
                return;
            }
            return;
        }
        J6.n<Object> nVarD = this.f10054k;
        if (nVarD == null) {
            Class<?> cls = objM.getClass();
            Y6.l lVar = this.f10057n;
            J6.n<Object> nVarC = lVar.c(cls);
            nVarD = nVarC == null ? d(lVar, cls, c6) : nVarC;
        }
        Object obj2 = this.f10059p;
        if (obj2 != null) {
            if (InterfaceC3694r.a.d == obj2) {
                if (nVarD.d(c6, objM)) {
                    return;
                }
            } else if (obj2.equals(objM)) {
                return;
            }
        }
        if (objM == obj && e(abstractC3745f, c6, nVarD)) {
            return;
        }
        abstractC3745f.s(jVar);
        U6.h hVar = this.f10056m;
        if (hVar == null) {
            nVarD.f(objM, abstractC3745f, c6);
        } else {
            nVarD.g(objM, abstractC3745f, c6, hVar);
        }
    }

    public abstract Object m(C c6) throws Exception;

    public abstract r n();
}
