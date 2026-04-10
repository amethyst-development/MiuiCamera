package X6;

import A.P;
import J6.A;
import J6.B;
import J6.C;
import J6.n;
import J6.x;
import R6.AbstractC1040b;
import Y6.u;
import java.io.IOException;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.IdentityHashMap;
import y6.AbstractC3670K;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j extends C implements Serializable {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public transient AbstractMap f10068m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public transient ArrayList<AbstractC3670K<?>> f10069n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public transient AbstractC3745f f10070o;

    public static final class a extends j {
    }

    public static IOException H(AbstractC3745f abstractC3745f, Exception exc) {
        if (exc instanceof IOException) {
            return (IOException) exc;
        }
        String strI = b7.i.i(exc);
        if (strI == null) {
            strI = "[no message for " + exc.getClass().getName() + "]";
        }
        return new J6.k(abstractC3745f, strI, exc);
    }

    @Override // J6.C
    public final Object C(Class cls) {
        if (cls == null) {
            return null;
        }
        A a10 = this.f3931a;
        a10.h();
        return b7.i.h(cls, a10.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
    }

    @Override // J6.C
    public final boolean D(Object obj) throws J6.k {
        if (obj == null) {
            return true;
        }
        try {
            return obj.equals(null);
        } catch (Exception e) {
            String name = obj.getClass().getName();
            String name2 = e.getClass().getName();
            String strI = b7.i.i(e);
            StringBuilder sbG = P.g("Problem determining whether filter of type '", name, "' should filter out `null` values: (", name2, ") ");
            sbG.append(strI);
            String string = sbG.toString();
            Class<?> cls = obj.getClass();
            AbstractC3745f abstractC3745f = this.f10070o;
            this.e().k(cls);
            P6.b bVar = new P6.b(abstractC3745f, string);
            bVar.initCause(e);
            throw bVar;
        }
    }

    @Override // J6.C
    public final J6.n<Object> G(AbstractC1040b abstractC1040b, Object obj) throws J6.k {
        J6.n<Object> nVar;
        if (obj instanceof J6.n) {
            nVar = (J6.n) obj;
        } else {
            if (!(obj instanceof Class)) {
                abstractC1040b.f();
                i("AnnotationIntrospector returned serializer definition of type " + obj.getClass().getName() + "; expected type JsonSerializer or Class<JsonSerializer> instead");
                throw null;
            }
            Class cls = (Class) obj;
            if (cls == n.a.class || b7.i.t(cls)) {
                return null;
            }
            if (!J6.n.class.isAssignableFrom(cls)) {
                abstractC1040b.f();
                i("AnnotationIntrospector returned Class " + cls.getName() + "; expected Class<JsonSerializer>");
                throw null;
            }
            A a10 = this.f3931a;
            a10.h();
            nVar = (J6.n) b7.i.h(cls, a10.k(J6.p.CAN_OVERRIDE_ACCESS_MODIFIERS));
        }
        if (nVar instanceof n) {
            ((n) nVar).b(this);
        }
        return nVar;
    }

    public final void I(AbstractC3745f abstractC3745f, Object obj) throws IOException {
        this.f10070o = abstractC3745f;
        if (obj == null) {
            try {
                this.f3933f.f(null, abstractC3745f, this);
                return;
            } catch (Exception e) {
                throw H(abstractC3745f, e);
            }
        }
        Class<?> cls = obj.getClass();
        J6.n nVarV = v(cls);
        A a10 = this.f3931a;
        a10.getClass();
        if (!a10.r(B.WRAP_ROOT_VALUE)) {
            try {
                nVarV.f(obj, abstractC3745f, this);
                return;
            } catch (Exception e2) {
                throw H(abstractC3745f, e2);
            }
        }
        x xVarA = a10.f4794f.a(cls, a10);
        try {
            abstractC3745f.L();
            A a11 = this.f3931a;
            C6.j jVar = xVarA.f4042c;
            if (jVar == null) {
                String str = xVarA.f4041a;
                jVar = a11 == null ? new C6.j(str) : new C6.j(str);
                xVarA.f4042c = jVar;
            }
            abstractC3745f.s(jVar);
            nVarV.f(obj, abstractC3745f, this);
            abstractC3745f.q();
        } catch (Exception e4) {
            throw H(abstractC3745f, e4);
        }
    }

    @Override // J6.C
    public final u s(Object obj, AbstractC3670K<?> abstractC3670K) {
        AbstractC3670K<?> abstractC3670KF;
        AbstractMap abstractMap = this.f10068m;
        if (abstractMap == null) {
            this.f10068m = this.f3931a.r(B.USE_EQUALITY_FOR_OBJECT_ID) ? new HashMap() : new IdentityHashMap();
        } else {
            u uVar = (u) abstractMap.get(obj);
            if (uVar != null) {
                return uVar;
            }
        }
        ArrayList<AbstractC3670K<?>> arrayList = this.f10069n;
        if (arrayList == null) {
            this.f10069n = new ArrayList<>(8);
        } else {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                abstractC3670KF = this.f10069n.get(i10);
                if (abstractC3670KF.a(abstractC3670K)) {
                    break;
                }
            }
        }
        abstractC3670KF = null;
        if (abstractC3670KF == null) {
            abstractC3670KF = abstractC3670K.f();
            this.f10069n.add(abstractC3670KF);
        }
        u uVar2 = new u(abstractC3670KF);
        this.f10068m.put(obj, uVar2);
        return uVar2;
    }
}
