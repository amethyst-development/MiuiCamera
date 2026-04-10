package Y6;

import J6.AbstractC0891a;
import J6.C;
import J6.InterfaceC0893c;
import Y6.l;
import Z6.Q;
import b7.C1358d;
import b7.C1360f;
import java.io.IOException;
import java.util.Map;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class i extends X6.h<Map.Entry<?, ?>> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0893c f10264c;
    public final boolean d;
    public final J6.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.i f10265f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J6.n<Object> f10266g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final J6.n<Object> f10267h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final U6.h f10268i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public l f10269j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final Object f10270k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f10271l;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public i(J6.i iVar, J6.i iVar2, J6.i iVar3, boolean z4, U6.h hVar, InterfaceC0893c interfaceC0893c) {
        super(iVar);
        this.e = iVar2;
        this.f10265f = iVar3;
        this.d = z4;
        this.f10268i = hVar;
        this.f10264c = interfaceC0893c;
        this.f10269j = l.b.f10276a;
        this.f10270k = null;
        this.f10271l = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<Object> nVarG;
        J6.n<?> nVarG2;
        boolean zD;
        boolean z4;
        Object obj;
        InterfaceC3694r.b bVarB;
        AbstractC0891a abstractC0891aD = c6.f3931a.d();
        Object objB = null;
        R6.j jVarA = interfaceC0893c == null ? null : interfaceC0893c.a();
        if (jVarA == null || abstractC0891aD == null) {
            nVarG = null;
            nVarG2 = null;
        } else {
            Object objS = abstractC0891aD.s(jVarA);
            nVarG2 = objS != null ? c6.G(jVarA, objS) : null;
            Object objD = abstractC0891aD.d(jVarA);
            nVarG = objD != null ? c6.G(jVarA, objD) : null;
        }
        if (nVarG == null) {
            nVarG = this.f10267h;
        }
        J6.n<Object> nVarJ = Q.j(c6, interfaceC0893c, nVarG);
        J6.i iVar = this.f10265f;
        if (nVarJ == null && this.d && !iVar.A()) {
            nVarJ = c6.p(iVar, interfaceC0893c);
        }
        J6.n<Object> nVar = nVarJ;
        if (nVarG2 == null) {
            nVarG2 = this.f10266g;
        }
        J6.n<?> nVarR = nVarG2 == null ? c6.r(this.e, interfaceC0893c) : c6.B(nVarG2, interfaceC0893c);
        if (interfaceC0893c == null || (bVarB = interfaceC0893c.b(c6.f3931a, null)) == null) {
            objB = this.f10270k;
            zD = this.f10271l;
            z4 = zD;
            obj = objB;
        } else {
            InterfaceC3694r.a aVar = InterfaceC3694r.a.f30293g;
            InterfaceC3694r.a aVar2 = bVarB.b;
            if (aVar2 != aVar) {
                int iOrdinal = aVar2.ordinal();
                if (iOrdinal != 1) {
                    InterfaceC3694r.a aVar3 = InterfaceC3694r.a.d;
                    if (iOrdinal != 2) {
                        if (iOrdinal == 3) {
                            z4 = true;
                            obj = aVar3;
                        } else if (iOrdinal == 4) {
                            objB = C1360f.b(iVar);
                            if (objB != null && objB.getClass().isArray()) {
                                objB = C1358d.a(objB);
                            }
                        } else if (iOrdinal != 5) {
                            zD = false;
                        } else {
                            objB = c6.C(bVarB.d);
                            if (objB != null) {
                                zD = c6.D(objB);
                            }
                        }
                    } else if (iVar.c()) {
                        objB = aVar3;
                    }
                    obj = objB;
                    z4 = true;
                } else {
                    obj = objB;
                    z4 = true;
                }
            }
            z4 = zD;
            obj = objB;
        }
        return new i(this, nVarR, nVar, obj, z4);
    }

    @Override // J6.n
    public final boolean d(C c6, Object obj) {
        Object value = ((Map.Entry) obj).getValue();
        if (value == null) {
            return this.f10271l;
        }
        Object obj2 = this.f10270k;
        if (obj2 != null) {
            J6.n<Object> nVar = this.f10267h;
            if (nVar == null) {
                Class<?> cls = value.getClass();
                J6.n<Object> nVarC = this.f10269j.c(cls);
                if (nVarC == null) {
                    try {
                        l lVar = this.f10269j;
                        lVar.getClass();
                        J6.n<Object> nVarQ = c6.q(cls, this.f10264c);
                        l lVarB = lVar.b(cls, nVarQ);
                        if (lVar != lVarB) {
                            this.f10269j = lVarB;
                        }
                        nVar = nVarQ;
                    } catch (J6.k unused) {
                    }
                } else {
                    nVar = nVarC;
                }
            }
            return obj2 == InterfaceC3694r.a.d ? nVar.d(c6, value) : obj2.equals(value);
        }
        return false;
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, C c6) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) obj;
        abstractC3745f.M(entry);
        p(entry, abstractC3745f, c6);
        abstractC3745f.q();
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        Map.Entry<?, ?> entry = (Map.Entry) obj;
        abstractC3745f.j(entry);
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(entry, EnumC3751l.START_OBJECT));
        p(entry, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }

    @Override // X6.h
    public final X6.h<?> o(U6.h hVar) {
        return new i(this, this.f10266g, this.f10267h, this.f10270k, this.f10271l);
    }

    public final void p(Map.Entry<?, ?> entry, AbstractC3745f abstractC3745f, C c6) throws IOException {
        J6.n<Object> nVar;
        Object key = entry.getKey();
        J6.n nVar2 = key == null ? c6.f3934g : this.f10266g;
        Object value = entry.getValue();
        if (value != null) {
            nVar = this.f10267h;
            if (nVar == null) {
                Class<?> cls = value.getClass();
                J6.n<Object> nVarC = this.f10269j.c(cls);
                if (nVarC == null) {
                    J6.i iVar = this.f10265f;
                    boolean zS = iVar.s();
                    InterfaceC0893c interfaceC0893c = this.f10264c;
                    if (zS) {
                        l lVar = this.f10269j;
                        l.d dVarA = lVar.a(c6.n(iVar, cls), c6, interfaceC0893c);
                        l lVar2 = dVarA.b;
                        if (lVar != lVar2) {
                            this.f10269j = lVar2;
                        }
                        nVar = dVarA.f10278a;
                    } else {
                        l lVar3 = this.f10269j;
                        lVar3.getClass();
                        J6.n<Object> nVarQ = c6.q(cls, interfaceC0893c);
                        l lVarB = lVar3.b(cls, nVarQ);
                        if (lVar3 != lVarB) {
                            this.f10269j = lVarB;
                        }
                        nVar = nVarQ;
                    }
                } else {
                    nVar = nVarC;
                }
            }
            Object obj = this.f10270k;
            if (obj != null && ((obj == InterfaceC3694r.a.d && nVar.d(c6, value)) || obj.equals(value))) {
                return;
            }
        } else if (this.f10271l) {
            return;
        } else {
            nVar = c6.f3933f;
        }
        nVar2.f(key, abstractC3745f, c6);
        U6.h hVar = this.f10268i;
        try {
            if (hVar == null) {
                nVar.f(value, abstractC3745f, c6);
            } else {
                nVar.g(value, abstractC3745f, c6, hVar);
            }
        } catch (Exception e) {
            Q.n(c6, e, entry, "" + key);
            throw null;
        }
    }

    public i(i iVar, J6.n nVar, J6.n nVar2, Object obj, boolean z4) {
        super(Map.class, 0);
        iVar.getClass();
        this.e = iVar.e;
        this.f10265f = iVar.f10265f;
        this.d = iVar.d;
        this.f10268i = iVar.f10268i;
        this.f10266g = nVar;
        this.f10267h = nVar2;
        this.f10269j = l.b.f10276a;
        this.f10264c = iVar.f10264c;
        this.f10270k = obj;
        this.f10271l = z4;
    }
}
