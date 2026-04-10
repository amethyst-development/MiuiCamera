package Z6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import J6.k;
import L6.i;
import java.io.IOException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;
import y6.InterfaceC3687k;
import z6.AbstractC3742c;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Q<T> extends J6.n<T> implements Serializable {
    public static final Object b = new Object();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<T> f10442a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public Q(Class<T> cls) {
        this.f10442a = cls;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: J6.C */
    /* JADX WARN: Multi-variable type inference failed */
    public static J6.n j(J6.C c6, InterfaceC0893c interfaceC0893c, J6.n nVar) throws J6.k {
        Object obj;
        J6.n j10;
        R6.j jVarA;
        Object objQ;
        J6.n nVarA;
        Object obj2 = b;
        i.a aVar = c6.d;
        HashMap map = aVar.b;
        if (map == null || (obj = map.get(obj2)) == null) {
            obj = aVar.f4776a.get(obj2);
        } else if (obj == i.a.d) {
            obj = null;
        }
        Map identityHashMap = (Map) obj;
        if (identityHashMap == null) {
            identityHashMap = new IdentityHashMap();
            i.a aVar2 = c6.d;
            i.a aVar3 = i.a.f4775c;
            Map<?, ?> map2 = aVar2.f4776a;
            HashMap map3 = aVar2.b;
            if (map3 == null) {
                HashMap map4 = new HashMap();
                map4.put(obj2, identityHashMap);
                aVar2 = new i.a(map4, map2);
            } else {
                map3.put(obj2, identityHashMap);
            }
            c6.d = aVar2;
        } else if (identityHashMap.get(interfaceC0893c) != null) {
            return nVar;
        }
        identityHashMap.put(interfaceC0893c, Boolean.TRUE);
        try {
            AbstractC0891a abstractC0891aD = c6.f3931a.d();
            if (!((abstractC0891aD == null || interfaceC0893c == null) ? false : true) || (jVarA = interfaceC0893c.a()) == null || (objQ = abstractC0891aD.Q(jVarA)) == null) {
                j10 = nVar;
            } else {
                interfaceC0893c.a();
                b7.k kVarC = c6.c(objQ);
                c6.e();
                J6.i outputType = kVarC.getOutputType();
                if (nVar != null || outputType.A()) {
                    nVarA = nVar;
                } else {
                    nVarA = c6.f3935h.a(outputType);
                    if (nVarA == null && (nVarA = c6.f3932c.a(outputType)) == null && (nVarA = c6.j(outputType)) == null) {
                        nVarA = c6.z(outputType.f3983a);
                    }
                }
                j10 = new J(kVarC, outputType, nVarA);
            }
            return j10 != null ? c6.B(j10, interfaceC0893c) : nVar;
        } finally {
            identityHashMap.remove(interfaceC0893c);
        }
    }

    public static InterfaceC3687k.d k(J6.C c6, InterfaceC0893c interfaceC0893c, Class cls) {
        return interfaceC0893c != null ? interfaceC0893c.c(c6.f3931a, cls) : c6.f3931a.f(cls);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(J6.C c6, Exception exc, Object obj, int i10) throws IOException {
        boolean z4;
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        b7.i.C(cause);
        if (c6 != null) {
            z4 = c6.f3931a.r(J6.B.WRAP_EXCEPTIONS);
        }
        if (cause instanceof IOException) {
            if (!z4 || !(cause instanceof AbstractC3742c)) {
                throw ((IOException) cause);
            }
        } else if (!z4) {
            b7.i.E(cause);
        }
        throw J6.k.h(i10, obj, cause);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void n(J6.C c6, Exception exc, Object obj, String str) throws IOException {
        boolean z4;
        Throwable cause = exc;
        while ((cause instanceof InvocationTargetException) && cause.getCause() != null) {
            cause = cause.getCause();
        }
        b7.i.C(cause);
        if (c6 != null) {
            z4 = c6.f3931a.r(J6.B.WRAP_EXCEPTIONS);
        }
        if (cause instanceof IOException) {
            if (!z4 || !(cause instanceof AbstractC3742c)) {
                throw ((IOException) cause);
            }
        } else if (!z4) {
            b7.i.E(cause);
        }
        int i10 = J6.k.d;
        throw J6.k.i(cause, new k.a(obj, str));
    }

    @Override // J6.n
    public final Class<T> c() {
        return this.f10442a;
    }

    public final X6.l l(J6.C c6, Object obj) throws J6.k {
        c6.f3931a.getClass();
        c6.h(this.f10442a, "Cannot resolve PropertyFilter with id '" + obj + "'; no FilterProvider configured");
        throw null;
    }

    public Q(J6.i iVar) {
        this.f10442a = (Class<T>) iVar.f3983a;
    }

    public Q(Class cls, int i10) {
        this.f10442a = cls;
    }

    public Q(Q<?> q10) {
        this.f10442a = (Class<T>) q10.f10442a;
    }
}
