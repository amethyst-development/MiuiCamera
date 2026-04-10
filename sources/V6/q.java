package V6;

import J6.InterfaceC0893c;
import O6.u;
import java.io.IOException;
import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.concurrent.ConcurrentHashMap;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q extends U6.e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U6.f f8995a;
    public final J6.i b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0893c f8996c;
    public final J6.i d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f8997f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ConcurrentHashMap f8998g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J6.j<Object> f8999h;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public q(J6.i iVar, U6.f fVar, String str, boolean z4, J6.i iVar2) {
        this.b = iVar;
        this.f8995a = fVar;
        Annotation[] annotationArr = b7.i.f11433a;
        this.e = str == null ? "" : str;
        this.f8997f = z4;
        this.f8998g = new ConcurrentHashMap(16, 0.75f, 2);
        this.d = iVar2;
        this.f8996c = null;
    }

    @Override // U6.e
    public final Class<?> g() {
        Annotation[] annotationArr = b7.i.f11433a;
        J6.i iVar = this.d;
        if (iVar == null) {
            return null;
        }
        return iVar.f3983a;
    }

    @Override // U6.e
    public final String h() {
        return this.e;
    }

    @Override // U6.e
    public final U6.f i() {
        return this.f8995a;
    }

    @Override // U6.e
    public final boolean k() {
        return this.d != null;
    }

    public final Object l(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        return n(gVar, obj instanceof String ? (String) obj : String.valueOf(obj)).e(abstractC3748i, gVar);
    }

    public final J6.j<Object> m(J6.g gVar) throws IOException {
        J6.j<Object> jVar;
        J6.i iVar = this.d;
        if (iVar == null) {
            if (gVar.K(J6.h.FAIL_ON_INVALID_SUBTYPE)) {
                return null;
            }
            return u.d;
        }
        if (b7.i.t(iVar.f3983a)) {
            return u.d;
        }
        synchronized (this.d) {
            try {
                if (this.f8999h == null) {
                    this.f8999h = gVar.o(this.d, this.f8996c);
                }
                jVar = this.f8999h;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return jVar;
    }

    public final J6.j<Object> n(J6.g gVar, String str) throws IOException {
        J6.j<Object> jVarO;
        ConcurrentHashMap concurrentHashMap = this.f8998g;
        J6.j<Object> jVar = (J6.j) concurrentHashMap.get(str);
        if (jVar == null) {
            U6.f fVar = this.f8995a;
            J6.i iVarD = fVar.d(gVar, str);
            InterfaceC0893c interfaceC0893c = this.f8996c;
            J6.i iVar = this.b;
            if (iVarD == null) {
                jVarO = m(gVar);
                if (jVarO == null) {
                    String strB = fVar.b();
                    String strConcat = strB == null ? "type ids are not statically known" : "known type ids = ".concat(strB);
                    if (interfaceC0893c != null) {
                        strConcat = strConcat + " (for POJO property '" + interfaceC0893c.getName() + "')";
                    }
                    gVar.D(iVar, str, strConcat);
                    return u.d;
                }
            } else {
                if (iVar != null && iVar.getClass() == iVarD.getClass() && !iVarD.s()) {
                    try {
                        Class<?> cls = iVarD.f3983a;
                        gVar.getClass();
                        iVarD = iVar.u(cls) ? iVar : gVar.f3950c.b.f4760a.j(iVar, cls, false);
                    } catch (IllegalArgumentException e) {
                        throw gVar.J(iVar, str, e.getMessage());
                    }
                }
                jVarO = gVar.o(iVarD, interfaceC0893c);
            }
            jVar = jVarO;
            concurrentHashMap.put(str, jVar);
        }
        return jVar;
    }

    public final String toString() {
        return "[" + getClass().getName() + "; base-type:" + this.b + "; id-resolver: " + this.f8995a + ']';
    }

    public q(q qVar, InterfaceC0893c interfaceC0893c) {
        this.b = qVar.b;
        this.f8995a = qVar.f8995a;
        this.e = qVar.e;
        this.f8997f = qVar.f8997f;
        this.f8998g = qVar.f8998g;
        this.d = qVar.d;
        this.f8999h = qVar.f8999h;
        this.f8996c = interfaceC0893c;
    }
}
