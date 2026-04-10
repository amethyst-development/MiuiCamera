package Y6;

import J6.B;
import J6.C;
import J6.InterfaceC0893c;
import Z6.AbstractC1131b;
import Z6.Q;
import java.io.IOException;
import java.util.List;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class f extends AbstractC1131b<List<?>> {
    @Override // J6.n
    public final boolean d(C c6, Object obj) {
        return ((List) obj).isEmpty();
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        List<?> list = (List) obj;
        if (list.size() == 1) {
            Boolean bool = this.f10447f;
            if (bool == null) {
                if (!c6.f3931a.r(B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                q(list, abstractC3745f, c6);
                return;
            }
        }
        abstractC3745f.K(list);
        q(list, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return new f(this, this.d, hVar, this.f10449h, this.f10447f);
    }

    /* JADX DEBUG: Return type fixed from 'Z6.b' to match base method */
    @Override // Z6.AbstractC1131b
    public final AbstractC1131b<List<?>> r(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n nVar, Boolean bool) {
        return new f(this, interfaceC0893c, hVar, nVar, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: q(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1131b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(List<?> list, AbstractC3745f abstractC3745f, C c6) throws IOException {
        U6.h hVar = this.f10448g;
        int i10 = 0;
        J6.n<Object> nVar = this.f10449h;
        if (nVar != null) {
            int size = list.size();
            if (size == 0) {
                return;
            }
            while (i10 < size) {
                Object obj = list.get(i10);
                if (obj == null) {
                    try {
                        c6.o(abstractC3745f);
                    } catch (Exception e) {
                        Q.m(c6, e, list, i10);
                        throw null;
                    }
                } else if (hVar == null) {
                    nVar.f(obj, abstractC3745f, c6);
                } else {
                    nVar.g(obj, abstractC3745f, c6, hVar);
                }
                i10++;
            }
            return;
        }
        InterfaceC0893c interfaceC0893c = this.d;
        J6.i iVar = this.f10446c;
        if (hVar != null) {
            int size2 = list.size();
            if (size2 == 0) {
                return;
            }
            try {
                l lVar = this.f10450i;
                while (i10 < size2) {
                    Object obj2 = list.get(i10);
                    if (obj2 == null) {
                        c6.o(abstractC3745f);
                    } else {
                        Class<?> cls = obj2.getClass();
                        J6.n<Object> nVarC = lVar.c(cls);
                        if (nVarC == null) {
                            if (iVar.s()) {
                                nVarC = p(lVar, c6.n(iVar, cls), c6);
                            } else {
                                nVarC = c6.q(cls, interfaceC0893c);
                                l lVarB = lVar.b(cls, nVarC);
                                if (lVar != lVarB) {
                                    this.f10450i = lVarB;
                                }
                            }
                            lVar = this.f10450i;
                        }
                        nVarC.g(obj2, abstractC3745f, c6, hVar);
                    }
                    i10++;
                }
                return;
            } catch (Exception e2) {
                Q.m(c6, e2, list, i10);
                throw null;
            }
        }
        int size3 = list.size();
        if (size3 == 0) {
            return;
        }
        try {
            l lVar2 = this.f10450i;
            while (i10 < size3) {
                Object obj3 = list.get(i10);
                if (obj3 == null) {
                    c6.o(abstractC3745f);
                } else {
                    Class<?> cls2 = obj3.getClass();
                    J6.n<Object> nVarC2 = lVar2.c(cls2);
                    if (nVarC2 == null) {
                        if (iVar.s()) {
                            nVarC2 = p(lVar2, c6.n(iVar, cls2), c6);
                        } else {
                            nVarC2 = c6.q(cls2, interfaceC0893c);
                            l lVarB2 = lVar2.b(cls2, nVarC2);
                            if (lVar2 != lVarB2) {
                                this.f10450i = lVarB2;
                            }
                        }
                        lVar2 = this.f10450i;
                    }
                    nVarC2.f(obj3, abstractC3745f, c6);
                }
                i10++;
            }
        } catch (Exception e4) {
            Q.m(c6, e4, list, i10);
            throw null;
        }
    }
}
