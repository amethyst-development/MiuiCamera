package X6;

import A.N;
import J6.B;
import J6.C;
import J6.w;
import J6.x;
import R6.C1046h;
import R6.s;
import Y6.l;
import Z6.AbstractC1133d;
import b7.InterfaceC1356b;
import b7.t;
import java.io.IOException;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.HashMap;
import y6.InterfaceC3694r;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
@K6.a
public class c extends m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C6.j f10048c;
    public final x d;
    public final J6.i e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.i f10049f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J6.i f10050g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final R6.j f10051h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final transient Method f10052i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final transient Field f10053j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public J6.n<Object> f10054k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public J6.n<Object> f10055l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public U6.h f10056m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public transient Y6.l f10057n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final boolean f10058o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Object f10059p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final Class<?>[] f10060q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final transient HashMap<Object, Object> f10061r;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c(s sVar, R6.j jVar, InterfaceC1356b interfaceC1356b, J6.i iVar, J6.n<?> nVar, U6.h hVar, J6.i iVar2, boolean z4, Object obj, Class<?>[] clsArr) {
        super(sVar.getMetadata());
        this.f10051h = jVar;
        this.f10048c = new C6.j(sVar.getName());
        this.d = sVar.t();
        this.e = iVar;
        this.f10054k = nVar;
        this.f10057n = nVar == null ? l.b.f10276a : null;
        this.f10056m = hVar;
        this.f10049f = iVar2;
        if (jVar instanceof C1046h) {
            this.f10052i = null;
            this.f10053j = ((C1046h) jVar).f8228c;
        } else if (jVar instanceof R6.k) {
            this.f10052i = ((R6.k) jVar).d;
            this.f10053j = null;
        } else {
            this.f10052i = null;
            this.f10053j = null;
        }
        this.f10058o = z4;
        this.f10059p = obj;
        this.f10055l = null;
        this.f10060q = clsArr;
    }

    @Override // J6.InterfaceC0893c
    public final R6.j a() {
        return this.f10051h;
    }

    public J6.n<Object> d(Y6.l lVar, Class<?> cls, C c6) throws J6.k {
        l.d dVar;
        J6.i iVar = this.f10050g;
        if (iVar != null) {
            J6.i iVarN = c6.n(iVar, cls);
            lVar.getClass();
            J6.n<Object> nVarT = c6.t(iVarN, this);
            dVar = new l.d(nVarT, lVar.b(iVarN.f3983a, nVarT));
        } else {
            lVar.getClass();
            J6.n<Object> nVarU = c6.u(cls, this);
            dVar = new l.d(nVarU, lVar.b(cls, nVarU));
        }
        Y6.l lVar2 = dVar.b;
        if (lVar != lVar2) {
            this.f10057n = lVar2;
        }
        return dVar.f10278a;
    }

    public final boolean e(AbstractC3745f abstractC3745f, C c6, J6.n nVar) throws IOException {
        if (nVar.i()) {
            return false;
        }
        if (c6.f3931a.r(B.FAIL_ON_SELF_REFERENCES)) {
            if (!(nVar instanceof AbstractC1133d)) {
                return false;
            }
            c6.i("Direct self-reference leading to cycle");
            throw null;
        }
        if (!c6.f3931a.r(B.WRITE_SELF_REFERENCES_AS_NULL)) {
            return false;
        }
        if (this.f10055l == null) {
            return true;
        }
        if (!abstractC3745f.g().d()) {
            abstractC3745f.s(this.f10048c);
        }
        this.f10055l.f(null, abstractC3745f, c6);
        return true;
    }

    public void f(J6.n<Object> nVar) {
        J6.n<Object> nVar2 = this.f10055l;
        if (nVar2 != null && nVar2 != nVar) {
            throw new IllegalStateException(N.g("Cannot override _nullSerializer: had a ", b7.i.f(this.f10055l), ", trying to set to ", b7.i.f(nVar)));
        }
        this.f10055l = nVar;
    }

    public void g(J6.n<Object> nVar) {
        J6.n<Object> nVar2 = this.f10054k;
        if (nVar2 != null && nVar2 != nVar) {
            throw new IllegalStateException(N.g("Cannot override _serializer: had a ", b7.i.f(this.f10054k), ", trying to set to ", b7.i.f(nVar)));
        }
        this.f10054k = nVar;
    }

    @Override // J6.InterfaceC0893c
    public final x getFullName() {
        return new x(this.f10048c.f1691a, null);
    }

    @Override // b7.u
    public final String getName() {
        return this.f10048c.f1691a;
    }

    @Override // J6.InterfaceC0893c
    public final J6.i getType() {
        return this.e;
    }

    public final Object h(Object obj) throws Exception {
        Method method = this.f10052i;
        return method == null ? this.f10053j.get(obj) : method.invoke(obj, null);
    }

    public c i(t tVar) {
        C6.j jVar = this.f10048c;
        String strA = tVar.a(jVar.f1691a);
        return strA.equals(jVar.f1691a) ? this : new c(this, x.a(strA));
    }

    public void j(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        Method method = this.f10052i;
        Object objInvoke = method == null ? this.f10053j.get(obj) : method.invoke(obj, null);
        if (objInvoke == null) {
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
            Class<?> cls = objInvoke.getClass();
            Y6.l lVar = this.f10057n;
            J6.n<Object> nVarC = lVar.c(cls);
            nVarD = nVarC == null ? d(lVar, cls, c6) : nVarC;
        }
        Object obj2 = this.f10059p;
        if (obj2 != null) {
            if (InterfaceC3694r.a.d == obj2) {
                if (nVarD.d(c6, objInvoke)) {
                    l(abstractC3745f, c6);
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                l(abstractC3745f, c6);
                return;
            }
        }
        if (objInvoke == obj && e(abstractC3745f, c6, nVarD)) {
            return;
        }
        U6.h hVar = this.f10056m;
        if (hVar == null) {
            nVarD.f(objInvoke, abstractC3745f, c6);
        } else {
            nVarD.g(objInvoke, abstractC3745f, c6, hVar);
        }
    }

    public void k(Object obj, AbstractC3745f abstractC3745f, C c6) throws Exception {
        Method method = this.f10052i;
        Object objInvoke = method == null ? this.f10053j.get(obj) : method.invoke(obj, null);
        C6.j jVar = this.f10048c;
        Object obj2 = this.f10059p;
        if (objInvoke == null) {
            if ((obj2 == null || !c6.D(obj2)) && this.f10055l != null) {
                abstractC3745f.s(jVar);
                this.f10055l.f(null, abstractC3745f, c6);
                return;
            }
            return;
        }
        J6.n<Object> nVarD = this.f10054k;
        if (nVarD == null) {
            Class<?> cls = objInvoke.getClass();
            Y6.l lVar = this.f10057n;
            J6.n<Object> nVarC = lVar.c(cls);
            nVarD = nVarC == null ? d(lVar, cls, c6) : nVarC;
        }
        if (obj2 != null) {
            if (InterfaceC3694r.a.d == obj2) {
                if (nVarD.d(c6, objInvoke)) {
                    return;
                }
            } else if (obj2.equals(objInvoke)) {
                return;
            }
        }
        if (objInvoke == obj && e(abstractC3745f, c6, nVarD)) {
            return;
        }
        abstractC3745f.s(jVar);
        U6.h hVar = this.f10056m;
        if (hVar == null) {
            nVarD.f(objInvoke, abstractC3745f, c6);
        } else {
            nVarD.g(objInvoke, abstractC3745f, c6, hVar);
        }
    }

    public final void l(AbstractC3745f abstractC3745f, C c6) throws Exception {
        J6.n<Object> nVar = this.f10055l;
        if (nVar != null) {
            nVar.f(null, abstractC3745f, c6);
        } else {
            abstractC3745f.t();
        }
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder(40);
        sb2.append("property '");
        sb2.append(this.f10048c.f1691a);
        sb2.append("' (");
        Method method = this.f10052i;
        if (method != null) {
            sb2.append("via method ");
            sb2.append(method.getDeclaringClass().getName());
            sb2.append("#");
            sb2.append(method.getName());
        } else {
            Field field = this.f10053j;
            if (field != null) {
                sb2.append("field \"");
                sb2.append(field.getDeclaringClass().getName());
                sb2.append("#");
                sb2.append(field.getName());
            } else {
                sb2.append("virtual");
            }
        }
        J6.n<Object> nVar = this.f10054k;
        if (nVar == null) {
            sb2.append(", no static serializer");
        } else {
            sb2.append(", static serializer of type ".concat(nVar.getClass().getName()));
        }
        sb2.append(')');
        return sb2.toString();
    }

    public c(c cVar, C6.j jVar) {
        super(cVar);
        this.f10048c = jVar;
        this.d = cVar.d;
        this.f10051h = cVar.f10051h;
        this.e = cVar.e;
        this.f10052i = cVar.f10052i;
        this.f10053j = cVar.f10053j;
        this.f10054k = cVar.f10054k;
        this.f10055l = cVar.f10055l;
        if (cVar.f10061r != null) {
            this.f10061r = new HashMap<>(cVar.f10061r);
        }
        this.f10049f = cVar.f10049f;
        this.f10057n = cVar.f10057n;
        this.f10058o = cVar.f10058o;
        this.f10059p = cVar.f10059p;
        this.f10060q = cVar.f10060q;
        this.f10056m = cVar.f10056m;
        this.f10050g = cVar.f10050g;
    }

    public c(c cVar, x xVar) {
        super(cVar);
        this.f10048c = new C6.j(xVar.f4041a);
        this.d = cVar.d;
        this.e = cVar.e;
        this.f10051h = cVar.f10051h;
        this.f10052i = cVar.f10052i;
        this.f10053j = cVar.f10053j;
        this.f10054k = cVar.f10054k;
        this.f10055l = cVar.f10055l;
        if (cVar.f10061r != null) {
            this.f10061r = new HashMap<>(cVar.f10061r);
        }
        this.f10049f = cVar.f10049f;
        this.f10057n = cVar.f10057n;
        this.f10058o = cVar.f10058o;
        this.f10059p = cVar.f10059p;
        this.f10060q = cVar.f10060q;
        this.f10056m = cVar.f10056m;
        this.f10050g = cVar.f10050g;
    }

    public c() {
        super(w.f4035j);
        this.f10051h = null;
        this.f10048c = null;
        this.d = null;
        this.f10060q = null;
        this.e = null;
        this.f10054k = null;
        this.f10057n = null;
        this.f10056m = null;
        this.f10049f = null;
        this.f10052i = null;
        this.f10053j = null;
        this.f10058o = false;
        this.f10059p = null;
        this.f10055l = null;
    }

    public c(c cVar) {
        this(cVar, cVar.f10048c);
    }
}
