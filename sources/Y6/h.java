package Y6;

import J6.C;
import J6.InterfaceC0893c;
import Z6.AbstractC1131b;
import java.io.IOException;
import java.util.Iterator;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class h extends AbstractC1131b<Iterator<?>> {
    @Override // J6.n
    public final boolean d(C c6, Object obj) {
        return !((Iterator) obj).hasNext();
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        Iterator<?> it = (Iterator) obj;
        abstractC3745f.J(it);
        q(it, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return new h(this, this.d, hVar, this.f10449h, this.f10447f);
    }

    /* JADX DEBUG: Return type fixed from 'Z6.b' to match base method */
    @Override // Z6.AbstractC1131b
    public final AbstractC1131b<Iterator<?>> r(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n nVar, Boolean bool) {
        return new h(this, interfaceC0893c, hVar, nVar, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: q(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1131b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(Iterator<?> it, AbstractC3745f abstractC3745f, C c6) throws IOException {
        if (it.hasNext()) {
            U6.h hVar = this.f10448g;
            J6.n<Object> nVar = this.f10449h;
            if (nVar != null) {
                do {
                    Object next = it.next();
                    if (next == null) {
                        c6.o(abstractC3745f);
                    } else if (hVar == null) {
                        nVar.f(next, abstractC3745f, c6);
                    } else {
                        nVar.g(next, abstractC3745f, c6, hVar);
                    }
                } while (it.hasNext());
                return;
            }
            l lVar = this.f10450i;
            do {
                Object next2 = it.next();
                if (next2 == null) {
                    c6.o(abstractC3745f);
                } else {
                    Class<?> cls = next2.getClass();
                    J6.n<Object> nVarC = lVar.c(cls);
                    if (nVarC == null) {
                        J6.i iVar = this.f10446c;
                        if (iVar.s()) {
                            nVarC = p(lVar, c6.n(iVar, cls), c6);
                        } else {
                            nVarC = c6.q(cls, this.d);
                            l lVarB = lVar.b(cls, nVarC);
                            if (lVar != lVarB) {
                                this.f10450i = lVarB;
                            }
                        }
                        lVar = this.f10450i;
                    }
                    if (hVar == null) {
                        nVarC.f(next2, abstractC3745f, c6);
                    } else {
                        nVarC.g(next2, abstractC3745f, c6, hVar);
                    }
                }
            } while (it.hasNext());
        }
    }
}
