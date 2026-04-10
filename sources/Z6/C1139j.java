package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.Collection;
import java.util.Iterator;
import z6.AbstractC3745f;

/* JADX INFO: renamed from: Z6.j, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1139j extends AbstractC1131b<Collection<?>> {
    public C1139j(J6.i iVar, boolean z4, U6.h hVar, J6.n<Object> nVar) {
        super((Class<?>) Collection.class, iVar, z4, hVar, nVar);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        return ((Collection) obj).isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Collection<?> collection = (Collection) obj;
        if (collection.size() == 1) {
            Boolean bool = this.f10447f;
            if (bool == null) {
                if (!c6.f3931a.r(J6.B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                q(collection, abstractC3745f, c6);
                return;
            }
        }
        abstractC3745f.K(collection);
        q(collection, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return new C1139j(this, this.d, hVar, this.f10449h, this.f10447f);
    }

    /* JADX DEBUG: Return type fixed from 'Z6.b' to match base method */
    @Override // Z6.AbstractC1131b
    public final AbstractC1131b<Collection<?>> r(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n nVar, Boolean bool) {
        return new C1139j(this, interfaceC0893c, hVar, nVar, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: q(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1131b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(Collection<?> collection, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        J6.i iVar = this.f10446c;
        abstractC3745f.j(collection);
        U6.h hVar = this.f10448g;
        int i10 = 0;
        J6.n<Object> nVar = this.f10449h;
        if (nVar != null) {
            Iterator<?> it = collection.iterator();
            if (it.hasNext()) {
                do {
                    Object next = it.next();
                    if (next == null) {
                        try {
                            c6.o(abstractC3745f);
                        } catch (Exception e) {
                            Q.m(c6, e, collection, i10);
                            throw null;
                        }
                    } else if (hVar == null) {
                        nVar.f(next, abstractC3745f, c6);
                    } else {
                        nVar.g(next, abstractC3745f, c6, hVar);
                    }
                    i10++;
                } while (it.hasNext());
                return;
            }
            return;
        }
        Iterator<?> it2 = collection.iterator();
        if (it2.hasNext()) {
            Y6.l lVar = this.f10450i;
            do {
                try {
                    Object next2 = it2.next();
                    if (next2 == null) {
                        c6.o(abstractC3745f);
                    } else {
                        Class<?> cls = next2.getClass();
                        J6.n<Object> nVarC = lVar.c(cls);
                        if (nVarC == null) {
                            if (iVar.s()) {
                                nVarC = p(lVar, c6.n(iVar, cls), c6);
                            } else {
                                nVarC = c6.q(cls, this.d);
                                Y6.l lVarB = lVar.b(cls, nVarC);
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
                    i10++;
                } catch (Exception e2) {
                    Q.m(c6, e2, collection, i10);
                    throw null;
                }
            } while (it2.hasNext());
        }
    }
}
