package R6;

import R6.t;
import R6.w;
import a7.C1165a;
import b7.InterfaceC1356b;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public final class r extends t implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final q f8249a = q.g(a7.l.P(String.class), null, new C1042d(String.class));
    public static final q b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final q f8250c;
    public static final q d;
    public static final q e;

    static {
        Class cls = Boolean.TYPE;
        b = q.g(a7.l.P(cls), null, new C1042d(cls));
        Class cls2 = Integer.TYPE;
        f8250c = q.g(a7.l.P(cls2), null, new C1042d(cls2));
        Class cls3 = Long.TYPE;
        d = q.g(a7.l.P(cls3), null, new C1042d(cls3));
        e = q.g(a7.l.P(Object.class), null, new C1042d(Object.class));
    }

    public static q a(L6.o oVar, J6.i iVar) {
        if (!iVar.y() || (iVar instanceof C1165a)) {
            return null;
        }
        Class<?> cls = iVar.f3983a;
        if (!b7.i.u(cls)) {
            return null;
        }
        if (Collection.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls)) {
            return q.g(iVar, oVar, c(oVar, iVar, oVar));
        }
        return null;
    }

    public static q b(L6.n nVar, J6.i iVar) {
        Class<?> cls = iVar.f3983a;
        boolean zIsPrimitive = cls.isPrimitive();
        q qVar = b;
        q qVar2 = d;
        q qVar3 = f8250c;
        if (zIsPrimitive) {
            if (cls == Integer.TYPE) {
                return qVar3;
            }
            if (cls == Long.TYPE) {
                return qVar2;
            }
            if (cls == Boolean.TYPE) {
                return qVar;
            }
            return null;
        }
        if (!b7.i.u(cls)) {
            if (J6.l.class.isAssignableFrom(cls)) {
                return q.g(iVar, nVar, new C1042d(cls));
            }
            return null;
        }
        if (cls == Object.class) {
            return e;
        }
        if (cls == String.class) {
            return f8249a;
        }
        if (cls == Integer.class) {
            return qVar3;
        }
        if (cls == Long.class) {
            return qVar2;
        }
        if (cls == Boolean.class) {
            return qVar;
        }
        return null;
    }

    public static C1042d c(L6.n nVar, J6.i iVar, t.a aVar) {
        iVar.getClass();
        boolean z4 = iVar instanceof C1165a;
        Class<?> cls = iVar.f3983a;
        if (z4 && (nVar == null || ((L6.o) nVar).f4793c.a(cls) == null)) {
            return new C1042d(cls);
        }
        C1043e c1043e = new C1043e((L6.n<?>) nVar, iVar, aVar);
        ArrayList arrayList = new ArrayList(8);
        if (!iVar.u(Object.class)) {
            if (cls.isInterface()) {
                C1043e.d(iVar, arrayList, false);
            } else {
                C1043e.e(iVar, arrayList, false);
            }
        }
        InterfaceC1356b interfaceC1356bF = c1043e.f(arrayList);
        a7.o oVar = nVar.b.f4760a;
        return new C1042d(iVar, c1043e.d, arrayList, c1043e.e, interfaceC1356bF, c1043e.f8225c, c1043e.f8224a, aVar, oVar, c1043e.f8226f);
    }

    public static C d(L6.o oVar, J6.i iVar, L6.o oVar2, boolean z4) {
        w wVar;
        C1042d c1042dC = c(oVar, iVar, oVar2);
        boolean zX = b7.i.x(iVar.f3983a);
        L6.a aVar = oVar.b;
        if (zX) {
            w.a aVar2 = aVar.d;
            wVar = new w.b(oVar, c1042dC);
        } else {
            w.a aVar3 = aVar.d;
            wVar = new w(oVar, "set");
        }
        return new C(oVar, z4, iVar, c1042dC, wVar);
    }
}
