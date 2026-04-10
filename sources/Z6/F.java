package Z6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import K6.f;
import Y6.l;
import b7.C1358d;
import b7.C1360f;
import b7.t;
import java.io.IOException;
import java.lang.reflect.Modifier;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class F<T> extends Q<T> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.i f10428c;
    public final InterfaceC0893c d;
    public final U6.h e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.n<Object> f10429f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b7.t f10430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public transient Y6.l f10431h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final Object f10432i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f10433j;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public F(a7.j jVar, U6.h hVar, J6.n nVar) {
        super(jVar);
        this.f10428c = jVar.f10732j;
        this.d = null;
        this.e = hVar;
        this.f10429f = nVar;
        this.f10430g = null;
        this.f10432i = null;
        this.f10433j = false;
        this.f10431h = l.b.f10276a;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dc  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<?> nVarG;
        InterfaceC3694r.b bVarB;
        boolean zK;
        Object objD;
        U6.h hVar = this.e;
        U6.h hVarA = hVar != null ? hVar.a(interfaceC0893c) : hVar;
        Object objB = null;
        if (interfaceC0893c != null) {
            R6.j jVarA = interfaceC0893c.a();
            nVarG = (jVarA == null || (objD = c6.f3931a.d().d(jVarA)) == null) ? null : c6.G(jVarA, objD);
        }
        boolean zD = false;
        J6.n<?> nVar = this.f10429f;
        J6.i iVar = this.f10428c;
        if (nVarG == null) {
            if (nVar != null) {
                nVarG = c6.A(nVar, interfaceC0893c);
            } else if (!iVar.A()) {
                if (Modifier.isFinal(iVar.f3983a.getModifiers()) || iVar.e) {
                    zK = true;
                    if (!zK) {
                    }
                } else {
                    AbstractC0891a abstractC0891aD = c6.f3931a.d();
                    if (abstractC0891aD != null && interfaceC0893c != null && interfaceC0893c.a() != null) {
                        f.b bVarU = abstractC0891aD.U(interfaceC0893c.a());
                        if (bVarU != f.b.b) {
                            if (bVarU == f.b.f4254a) {
                                zK = false;
                            }
                            nVarG = !zK ? c6.t(iVar, interfaceC0893c) : nVar;
                        }
                        zK = true;
                        if (!zK) {
                        }
                    }
                    zK = c6.f3931a.k(J6.p.USE_STATIC_TYPING);
                    if (!zK) {
                    }
                }
            }
        }
        F<T> fT = (this.d == interfaceC0893c && hVar == hVarA && nVar == nVarG) ? this : t(interfaceC0893c, hVarA, nVarG, this.f10430g);
        if (interfaceC0893c == null || (bVarB = interfaceC0893c.b(c6.f3931a, this.f10442a)) == null) {
            return fT;
        }
        InterfaceC3694r.a aVar = InterfaceC3694r.a.f30293g;
        InterfaceC3694r.a aVar2 = bVarB.b;
        if (aVar2 == aVar) {
            return fT;
        }
        int iOrdinal = aVar2.ordinal();
        if (iOrdinal != 1) {
            InterfaceC3694r.a aVar3 = InterfaceC3694r.a.d;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    objB = aVar3;
                } else if (iOrdinal == 4) {
                    objB = C1360f.b(iVar);
                    if (objB != null && objB.getClass().isArray()) {
                        objB = C1358d.a(objB);
                    }
                } else if (iOrdinal == 5) {
                    objB = c6.C(bVarB.d);
                    if (objB != null) {
                        zD = c6.D(objB);
                    }
                }
                zD = true;
            } else {
                if (iVar.c()) {
                }
                zD = true;
            }
        } else {
            zD = true;
        }
        return (this.f10432i == objB && this.f10433j == zD) ? fT : fT.s(objB, zD);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, T t10) {
        if (!r(t10)) {
            return true;
        }
        Object objP = p(t10);
        if (objP == null) {
            return this.f10433j;
        }
        Object obj = this.f10432i;
        if (obj == null) {
            return false;
        }
        J6.n<Object> nVarO = this.f10429f;
        if (nVarO == null) {
            try {
                nVarO = o(c6, objP.getClass());
            } catch (J6.k e) {
                throw new J6.z(e);
            }
        }
        return obj == InterfaceC3694r.a.d ? nVarO.d(c6, objP) : obj.equals(objP);
    }

    @Override // J6.n
    public final boolean e() {
        return this.f10430g != null;
    }

    @Override // J6.n
    public final void f(T t10, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        Object objQ = q(t10);
        if (objQ == null) {
            if (this.f10430g == null) {
                c6.o(abstractC3745f);
                return;
            }
            return;
        }
        J6.n<Object> nVarO = this.f10429f;
        if (nVarO == null) {
            nVarO = o(c6, objQ.getClass());
        }
        U6.h hVar = this.e;
        if (hVar != null) {
            nVarO.g(objQ, abstractC3745f, c6, hVar);
        } else {
            nVarO.f(objQ, abstractC3745f, c6);
        }
    }

    @Override // J6.n
    public final void g(T t10, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        Object objQ = q(t10);
        if (objQ == null) {
            if (this.f10430g == null) {
                c6.o(abstractC3745f);
            }
        } else {
            J6.n<Object> nVarO = this.f10429f;
            if (nVarO == null) {
                nVarO = o(c6, objQ.getClass());
            }
            nVarO.g(objQ, abstractC3745f, c6, hVar);
        }
    }

    @Override // J6.n
    public final J6.n<T> h(b7.t tVar) {
        J6.n<?> nVarH;
        J6.n<?> nVar = this.f10429f;
        if (nVar != null) {
            nVarH = nVar.h(tVar);
            if (nVarH == nVar) {
                return this;
            }
        } else {
            nVarH = nVar;
        }
        b7.t tVar2 = this.f10430g;
        if (tVar2 != null) {
            t.b bVar = b7.t.f11448a;
            tVar = new t.a(tVar, tVar2);
        }
        return (nVar == nVarH && tVar2 == tVar) ? this : t(this.d, this.e, nVarH, tVar);
    }

    public final J6.n<Object> o(J6.C c6, Class<?> cls) throws J6.k {
        J6.n<Object> nVarC = this.f10431h.c(cls);
        if (nVarC != null) {
            return nVarC;
        }
        J6.i iVar = this.f10428c;
        boolean zS = iVar.s();
        InterfaceC0893c interfaceC0893c = this.d;
        J6.n<Object> nVarT = zS ? c6.t(c6.n(iVar, cls), interfaceC0893c) : c6.u(cls, interfaceC0893c);
        b7.t tVar = this.f10430g;
        if (tVar != null) {
            nVarT = nVarT.h(tVar);
        }
        J6.n<Object> nVar = nVarT;
        this.f10431h = this.f10431h.b(cls, nVar);
        return nVar;
    }

    public abstract Object p(T t10);

    public abstract Object q(T t10);

    public abstract boolean r(T t10);

    public abstract F<T> s(Object obj, boolean z4);

    public abstract F<T> t(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, b7.t tVar);

    public F(F<?> f10, InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, b7.t tVar, Object obj, boolean z4) {
        super(f10);
        this.f10428c = f10.f10428c;
        this.f10431h = l.b.f10276a;
        this.d = interfaceC0893c;
        this.e = hVar;
        this.f10429f = nVar;
        this.f10430g = tVar;
        this.f10432i = obj;
        this.f10433j = z4;
    }
}
