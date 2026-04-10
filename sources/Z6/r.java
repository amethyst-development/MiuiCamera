package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.Iterator;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class r extends AbstractC1131b<Iterable<?>> {
    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        return !((Iterable) obj).iterator().hasNext();
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x0010  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0014  */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Iterable<?> iterable = (Iterable) obj;
        Boolean bool = this.f10447f;
        if (bool == null) {
            if (!c6.f3931a.r(J6.B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                if (bool == Boolean.TRUE) {
                    if (iterable != null) {
                        Iterator<?> it = iterable.iterator();
                        if (it.hasNext()) {
                            it.next();
                            if (!it.hasNext()) {
                                q(iterable, abstractC3745f, c6);
                                return;
                            }
                        }
                    }
                }
            }
        }
        abstractC3745f.J(iterable);
        q(iterable, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return new r(this, this.d, hVar, this.f10449h, this.f10447f);
    }

    /* JADX DEBUG: Return type fixed from 'Z6.b' to match base method */
    @Override // Z6.AbstractC1131b
    public final AbstractC1131b<Iterable<?>> r(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n nVar, Boolean bool) {
        return new r(this, interfaceC0893c, hVar, nVar, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: q(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1131b
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void q(Iterable<?> iterable, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        J6.n<Object> nVar;
        Iterator<?> it = iterable.iterator();
        if (it.hasNext()) {
            Class<?> cls = null;
            J6.n<Object> nVarY = null;
            do {
                Object next = it.next();
                if (next == null) {
                    c6.o(abstractC3745f);
                } else {
                    J6.n<Object> nVar2 = this.f10449h;
                    if (nVar2 == null) {
                        Class<?> cls2 = next.getClass();
                        if (cls2 != cls) {
                            nVarY = c6.y(cls2, this.d);
                            cls = cls2;
                        }
                        nVar = nVarY;
                    } else {
                        nVar = nVarY;
                        nVarY = nVar2;
                    }
                    U6.h hVar = this.f10448g;
                    if (hVar == null) {
                        nVarY.f(next, abstractC3745f, c6);
                    } else {
                        nVarY.g(next, abstractC3745f, c6, hVar);
                    }
                    nVarY = nVar;
                }
            } while (it.hasNext());
        }
    }
}
