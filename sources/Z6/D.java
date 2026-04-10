package Z6;

import J6.InterfaceC0893c;
import Y6.l;
import java.io.IOException;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class D extends AbstractC1130a<Object[]> {
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.i f10424f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final U6.h f10425g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.n<Object> f10426h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Y6.l f10427i;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public D(J6.i iVar, boolean z4, U6.h hVar, J6.n<Object> nVar) {
        super(Object[].class);
        this.f10424f = iVar;
        this.e = z4;
        this.f10425g = hVar;
        this.f10427i = l.b.f10276a;
        this.f10426h = nVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0025  */
    @Override // Z6.AbstractC1130a, X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<Object> nVarG;
        J6.i iVar;
        Object objD;
        U6.h hVar = this.f10425g;
        U6.h hVarA = hVar != null ? hVar.a(interfaceC0893c) : hVar;
        if (interfaceC0893c != null) {
            R6.j jVarA = interfaceC0893c.a();
            nVarG = (jVarA == null || (objD = c6.f3931a.d().d(jVarA)) == null) ? null : c6.G(jVarA, objD);
        }
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, this.f10442a);
        Boolean boolB = dVarK != null ? dVarK.b(InterfaceC3687k.a.f30271c) : null;
        J6.n<Object> nVar = this.f10426h;
        if (nVarG == null) {
            nVarG = nVar;
        }
        J6.n<Object> nVarJ = Q.j(c6, interfaceC0893c, nVarG);
        J6.n<Object> nVarP = (nVarJ != null || (iVar = this.f10424f) == null || !this.e || iVar.A()) ? nVarJ : c6.p(iVar, interfaceC0893c);
        return (this.f10445c == interfaceC0893c && nVarP == nVar && hVar == hVarA && Objects.equals(this.d, boolB)) ? this : new D(this, interfaceC0893c, hVarA, nVarP, boolB);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        return ((Object[]) obj).length == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r0 == java.lang.Boolean.TRUE) goto L10;
     */
    @Override // J6.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Object[] objArr = (Object[]) obj;
        if (objArr.length == 1) {
            Boolean bool = this.d;
            if (bool == null) {
                if (!c6.f3931a.r(J6.B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED)) {
                }
                r(objArr, abstractC3745f, c6);
                return;
            }
        }
        abstractC3745f.K(objArr);
        r(objArr, abstractC3745f, c6);
        abstractC3745f.p();
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return new D(this.f10424f, this.e, hVar, this.f10426h);
    }

    @Override // Z6.AbstractC1130a
    public final J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool) {
        return new D(this, interfaceC0893c, this.f10425g, this.f10426h, bool);
    }

    /* JADX DEBUG: Method merged with bridge method: r(Ljava/lang/Object;Lz6/f;LJ6/C;)V */
    @Override // Z6.AbstractC1130a
    /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
    public final void r(Object[] objArr, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Object obj;
        Object obj2;
        Y6.l lVarB;
        J6.i iVar = this.f10424f;
        int length = objArr.length;
        if (length == 0) {
            return;
        }
        J6.n<Object> nVar = this.f10426h;
        U6.h hVar = this.f10425g;
        int i10 = 0;
        if (nVar != null) {
            int length2 = objArr.length;
            Object obj3 = null;
            while (i10 < length2) {
                try {
                    obj3 = objArr[i10];
                    if (obj3 == null) {
                        c6.o(abstractC3745f);
                    } else if (hVar == null) {
                        nVar.f(obj3, abstractC3745f, c6);
                    } else {
                        nVar.g(obj3, abstractC3745f, c6, hVar);
                    }
                    i10++;
                } catch (Exception e) {
                    Q.m(c6, e, obj3, i10);
                    throw null;
                }
            }
            return;
        }
        InterfaceC0893c interfaceC0893c = this.f10445c;
        if (hVar != null) {
            int length3 = objArr.length;
            try {
                Y6.l lVar = this.f10427i;
                obj2 = null;
                while (i10 < length3) {
                    try {
                        obj2 = objArr[i10];
                        if (obj2 == null) {
                            c6.o(abstractC3745f);
                        } else {
                            Class<?> cls = obj2.getClass();
                            J6.n<Object> nVarC = lVar.c(cls);
                            if (nVarC == null && lVar != (lVarB = lVar.b(cls, (nVarC = c6.q(cls, interfaceC0893c))))) {
                                this.f10427i = lVarB;
                            }
                            nVarC.g(obj2, abstractC3745f, c6, hVar);
                        }
                        i10++;
                    } catch (Exception e2) {
                        e = e2;
                        Q.m(c6, e, obj2, i10);
                        throw null;
                    }
                }
            } catch (Exception e4) {
                e = e4;
                obj2 = null;
            }
        } else {
            try {
                Y6.l lVar2 = this.f10427i;
                obj = null;
                while (i10 < length) {
                    try {
                        obj = objArr[i10];
                        if (obj == null) {
                            c6.o(abstractC3745f);
                        } else {
                            Class<?> cls2 = obj.getClass();
                            J6.n<Object> nVarC2 = lVar2.c(cls2);
                            if (nVarC2 == null) {
                                if (iVar.s()) {
                                    l.d dVarA = lVar2.a(c6.n(iVar, cls2), c6, interfaceC0893c);
                                    Y6.l lVar3 = dVarA.b;
                                    if (lVar2 != lVar3) {
                                        this.f10427i = lVar3;
                                    }
                                    nVarC2 = dVarA.f10278a;
                                } else {
                                    nVarC2 = c6.q(cls2, interfaceC0893c);
                                    Y6.l lVarB2 = lVar2.b(cls2, nVarC2);
                                    if (lVar2 != lVarB2) {
                                        this.f10427i = lVarB2;
                                    }
                                }
                            }
                            nVarC2.f(obj, abstractC3745f, c6);
                        }
                        i10++;
                    } catch (Exception e7) {
                        e = e7;
                        Q.m(c6, e, obj, i10);
                        throw null;
                    }
                }
            } catch (Exception e10) {
                e = e10;
                obj = null;
            }
        }
    }

    public D(D d, InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, Boolean bool) {
        super(d, interfaceC0893c, bool);
        this.f10424f = d.f10424f;
        this.f10425g = hVar;
        this.e = d.e;
        this.f10427i = l.b.f10276a;
        this.f10426h = nVar;
    }
}
