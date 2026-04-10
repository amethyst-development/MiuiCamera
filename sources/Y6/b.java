package Y6;

import J6.B;
import J6.C;
import Z6.AbstractC1133d;
import Z6.Q;
import java.io.IOException;
import java.util.Set;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class b extends AbstractC1133d {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final AbstractC1133d f10258l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(b bVar, Set set, Set set2) {
        super(bVar, (Set<String>) set, (Set<String>) set2);
        this.f10258l = bVar;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        if (c6.f3931a.r(B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED) && this.d.length == 1) {
            z(obj, abstractC3745f, c6);
            return;
        }
        abstractC3745f.J(obj);
        z(obj, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // Z6.AbstractC1133d, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        if (this.f10456i != null) {
            o(obj, abstractC3745f, c6, hVar);
            return;
        }
        H6.c cVarQ = q(hVar, obj, EnumC3751l.START_ARRAY);
        hVar.e(abstractC3745f, cVarQ);
        abstractC3745f.j(obj);
        z(obj, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarQ);
    }

    @Override // J6.n
    public final J6.n<Object> h(b7.t tVar) {
        return this.f10258l.h(tVar);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d r() {
        return this;
    }

    public final String toString() {
        return "BeanAsArraySerializer for ".concat(this.f10442a.getName());
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d v(Set set, Set set2) {
        return new b(this, set, set2);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d w(Object obj) {
        return new b(this, this.f10456i, obj);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d x(j jVar) {
        return this.f10258l.x(jVar);
    }

    @Override // Z6.AbstractC1133d
    public final AbstractC1133d y(X6.c[] cVarArr, X6.c[] cVarArr2) {
        return this;
    }

    public final void z(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        if (this.e != null) {
            c6.getClass();
        }
        X6.c[] cVarArr = this.d;
        int i10 = 0;
        try {
            int length = cVarArr.length;
            while (i10 < length) {
                X6.c cVar = cVarArr[i10];
                if (cVar == null) {
                    abstractC3745f.t();
                } else {
                    cVar.j(obj, abstractC3745f, c6);
                }
                i10++;
            }
        } catch (Exception e) {
            Q.n(c6, e, obj, cVarArr[i10].f10048c.f1691a);
            throw null;
        } catch (StackOverflowError e2) {
            J6.k kVar = new J6.k(abstractC3745f, "Infinite recursion (StackOverflowError)", e2);
            kVar.e(obj, cVarArr[i10].f10048c.f1691a);
            throw kVar;
        }
    }

    public b(b bVar, j jVar, Object obj) {
        super(bVar, jVar, obj);
        this.f10258l = bVar;
    }

    public b(X6.d dVar) {
        super(dVar, (j) null, dVar.f10454g);
        this.f10258l = dVar;
    }
}
