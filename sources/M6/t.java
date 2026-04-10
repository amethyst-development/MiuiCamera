package M6;

import A.N;
import A.N2;
import J6.InterfaceC0893c;
import M6.x;
import N6.z;
import R6.C1046h;
import java.io.Closeable;
import java.io.IOException;
import java.io.Serializable;
import java.util.Map;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class t implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC0893c.a f5164a;
    public final R6.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.i f5165c;
    public final J6.j<Object> d;
    public final U6.e e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final J6.o f5166f;

    public static class a extends z.a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final t f5167c;
        public final Object d;
        public final String e;

        public a(t tVar, v vVar, Class<?> cls, Object obj, String str) {
            super(vVar, cls);
            this.f5167c = tVar;
            this.d = obj;
            this.e = str;
        }

        @Override // N6.z.a
        public final void a(Object obj, Object obj2) throws IOException {
            if (obj.equals(this.f5685a.e.b.f30257c)) {
                this.f5167c.d(this.d, this.e, obj2);
            } else {
                throw new IllegalArgumentException("Trying to resolve a forward reference with id [" + obj.toString() + "] that wasn't previously registered.");
            }
        }
    }

    public static class b extends t {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final W6.l f5168g;

        public b(InterfaceC0893c.a aVar, C1046h c1046h, J6.i iVar, J6.j jVar, W6.l lVar) {
            super(aVar, c1046h, iVar, null, jVar, null);
            this.f5168g = lVar;
        }

        @Override // M6.t
        public final void a(Object obj, Object obj2, Object obj3) throws Exception {
            f(obj, (String) obj2, (J6.l) obj3);
        }

        @Override // M6.t
        public final Object b(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
            return this.d.e(abstractC3748i, gVar);
        }

        @Override // M6.t
        public final void c(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
            f(obj, str, (J6.l) this.d.e(abstractC3748i, gVar));
        }

        @Override // M6.t
        public final t e(J6.j<Object> jVar) {
            return this;
        }

        public final void f(Object obj, String str, J6.l lVar) throws IOException {
            W6.s sVar;
            C1046h c1046h = (C1046h) this.b;
            Object objK = c1046h.k(obj);
            if (objK == null) {
                W6.l lVar2 = this.f5168g;
                lVar2.getClass();
                sVar = new W6.s(lVar2);
                c1046h.o(obj, sVar);
            } else {
                if (!(objK instanceof W6.s)) {
                    throw new J6.k(null, N.g("Value \"any-setter\" '", this.f5164a.f3943a.f4041a, "' not `ObjectNode` but ", b7.i.z(objK.getClass())));
                }
                sVar = (W6.s) objK;
            }
            sVar.I(str, lVar);
        }
    }

    public static class c extends t {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final x.a f5169g;

        public c(InterfaceC0893c.a aVar, R6.j jVar, J6.i iVar, J6.o oVar, J6.j jVar2, U6.e eVar, x.a aVar2) {
            super(aVar, jVar, iVar, oVar, jVar2, eVar);
            this.f5169g = aVar2;
        }

        @Override // M6.t
        public final void a(Object obj, Object obj2, Object obj3) throws Exception {
            C1046h c1046h = (C1046h) this.b;
            Map map = (Map) c1046h.k(obj);
            if (map == null) {
                x.a aVar = this.f5169g;
                if (aVar == null) {
                    throw new J6.k(null, N2.h("Cannot create an instance of ", b7.i.z(this.f5165c.f3983a), " for use as \"any-setter\" '", this.f5164a.f3943a.f4041a, "'"));
                }
                map = (Map) aVar.v(null);
                c1046h.o(obj, map);
            }
            map.put(obj2, obj3);
        }

        @Override // M6.t
        public final t e(J6.j<Object> jVar) {
            return new c(this.f5164a, this.b, this.f5165c, this.f5166f, jVar, this.e, this.f5169g);
        }
    }

    public static class d extends t {
        @Override // M6.t
        public final void a(Object obj, Object obj2, Object obj3) throws Exception {
            ((R6.k) this.b).d.invoke(obj, obj2, obj3);
        }

        @Override // M6.t
        public final t e(J6.j<Object> jVar) {
            return new d(this.f5164a, this.b, this.f5165c, this.f5166f, jVar, this.e);
        }
    }

    public t(InterfaceC0893c.a aVar, R6.j jVar, J6.i iVar, J6.o oVar, J6.j jVar2, U6.e eVar) {
        this.f5164a = aVar;
        this.b = jVar;
        this.f5165c = iVar;
        this.d = jVar2;
        this.e = eVar;
        this.f5166f = oVar;
        boolean z4 = jVar instanceof C1046h;
    }

    public abstract void a(Object obj, Object obj2, Object obj3) throws Exception;

    public Object b(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        J6.j<Object> jVar = this.d;
        if (zP) {
            return jVar.d(gVar);
        }
        U6.e eVar = this.e;
        return eVar != null ? jVar.g(abstractC3748i, gVar, eVar) : jVar.e(abstractC3748i, gVar);
    }

    public void c(J6.g gVar, Object obj, String str, AbstractC3748i abstractC3748i) throws IOException {
        try {
            J6.o oVar = this.f5166f;
            d(obj, oVar == null ? str : oVar.a(gVar, str), b(abstractC3748i, gVar));
        } catch (v e) {
            if (this.d.k() == null) {
                throw new J6.k(abstractC3748i, "Unresolved forward reference but no identity info.", e);
            }
            e.e.a(new a(this, e, this.f5165c.f3983a, obj, str));
        }
    }

    public final void d(Object obj, Object obj2, Object obj3) throws IOException {
        try {
            a(obj, obj2, obj3);
        } catch (IOException e) {
            throw e;
        } catch (Exception e2) {
            if (!(e2 instanceof IllegalArgumentException)) {
                b7.i.D(e2);
                b7.i.E(e2);
                Throwable thQ = b7.i.q(e2);
                throw new J6.k((Closeable) null, b7.i.i(thQ), thQ);
            }
            String strF = b7.i.f(obj3);
            StringBuilder sb2 = new StringBuilder("Problem deserializing \"any-property\" '");
            sb2.append(obj2);
            sb2.append("' of class " + b7.i.z(this.b.h()) + " (expected type: ");
            sb2.append(this.f5165c);
            sb2.append("; actual type: ");
            sb2.append(strF);
            sb2.append(")");
            String strI = b7.i.i(e2);
            if (strI != null) {
                sb2.append(", problem: ");
                sb2.append(strI);
            } else {
                sb2.append(" (no error message provided)");
            }
            throw new J6.k((Closeable) null, sb2.toString(), e2);
        }
    }

    public abstract t e(J6.j<Object> jVar);

    public final String toString() {
        return "[any property on class " + b7.i.z(this.b.h()) + "]";
    }
}
