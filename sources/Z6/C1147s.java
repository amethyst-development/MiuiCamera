package Z6;

import J6.InterfaceC0893c;
import Y6.l;
import java.io.IOException;
import java.lang.reflect.Modifier;
import y6.InterfaceC3664E;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1147s extends Q<Object> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final R6.j f10465c;
    public final U6.h d;
    public final J6.n<Object> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final InterfaceC0893c f10466f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final J6.i f10467g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f10468h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public transient Y6.l f10469i;

    /* JADX INFO: renamed from: Z6.s$a */
    public static class a extends U6.h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final U6.h f10470a;
        public final Object b;

        public a(U6.h hVar, Object obj) {
            this.f10470a = hVar;
            this.b = obj;
        }

        @Override // U6.h
        public final U6.h a(InterfaceC0893c interfaceC0893c) {
            throw new UnsupportedOperationException();
        }

        @Override // U6.h
        public final String b() {
            return this.f10470a.b();
        }

        @Override // U6.h
        public final InterfaceC3664E.a c() {
            return this.f10470a.c();
        }

        @Override // U6.h
        public final H6.c e(AbstractC3745f abstractC3745f, H6.c cVar) throws IOException {
            cVar.f3313a = this.b;
            return this.f10470a.e(abstractC3745f, cVar);
        }

        @Override // U6.h
        public final H6.c f(AbstractC3745f abstractC3745f, H6.c cVar) throws IOException {
            return this.f10470a.f(abstractC3745f, cVar);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    /* JADX WARN: Illegal instructions before constructor call */
    public C1147s(C1147s c1147s, InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, boolean z4) {
        Class cls = c1147s.f10442a;
        super(cls == null ? Object.class : cls);
        this.f10465c = c1147s.f10465c;
        this.f10467g = c1147s.f10467g;
        this.d = hVar;
        this.e = nVar;
        this.f10466f = interfaceC0893c;
        this.f10468h = z4;
        this.f10469i = l.b.f10276a;
    }

    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        U6.h hVarA = this.d;
        if (hVarA != null) {
            hVarA = hVarA.a(interfaceC0893c);
        }
        boolean z4 = this.f10468h;
        J6.n<?> nVar = this.e;
        if (nVar != null) {
            return p(interfaceC0893c, hVarA, c6.A(nVar, interfaceC0893c), z4);
        }
        boolean zK = c6.f3931a.k(J6.p.USE_STATIC_TYPING);
        J6.i iVar = this.f10467g;
        if (!zK && !Modifier.isFinal(iVar.f3983a.getModifiers())) {
            return interfaceC0893c != this.f10466f ? p(interfaceC0893c, hVarA, nVar, z4) : this;
        }
        J6.n<Object> nVarT = c6.t(iVar, interfaceC0893c);
        Class<?> cls = iVar.f3983a;
        boolean zV = false;
        if (!cls.isPrimitive() ? cls == String.class || cls == Integer.class || cls == Boolean.class || cls == Double.class : cls == Integer.TYPE || cls == Boolean.TYPE || cls == Double.TYPE) {
            zV = b7.i.v(nVarT);
        }
        return p(interfaceC0893c, hVarA, nVarT, zV);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        Object objK = this.f10465c.k(obj);
        if (objK == null) {
            return true;
        }
        J6.n<Object> nVarO = this.e;
        if (nVarO == null) {
            try {
                nVarO = o(c6, objK.getClass());
            } catch (J6.k e) {
                throw new J6.z(e);
            }
        }
        return nVarO.d(c6, objK);
    }

    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        R6.j jVar = this.f10465c;
        try {
            Object objK = jVar.k(obj);
            if (objK == null) {
                c6.o(abstractC3745f);
                return;
            }
            J6.n<Object> nVarO = this.e;
            if (nVarO == null) {
                nVarO = o(c6, objK.getClass());
            }
            U6.h hVar = this.d;
            if (hVar != null) {
                nVarO.g(objK, abstractC3745f, c6, hVar);
            } else {
                nVarO.f(objK, abstractC3745f, c6);
            }
        } catch (Exception e) {
            Q.n(c6, e, obj, jVar.d() + "()");
            throw null;
        }
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        R6.j jVar = this.f10465c;
        try {
            Object objK = jVar.k(obj);
            if (objK == null) {
                c6.o(abstractC3745f);
                return;
            }
            J6.n<Object> nVarO = this.e;
            if (nVarO == null) {
                nVarO = o(c6, objK.getClass());
            } else if (this.f10468h) {
                H6.c cVarE = hVar.e(abstractC3745f, hVar.d(obj, EnumC3751l.VALUE_STRING));
                nVarO.f(objK, abstractC3745f, c6);
                hVar.f(abstractC3745f, cVarE);
                return;
            }
            nVarO.g(objK, abstractC3745f, c6, new a(hVar, obj));
        } catch (Exception e) {
            Q.n(c6, e, obj, jVar.d() + "()");
            throw null;
        }
    }

    public final J6.n<Object> o(J6.C c6, Class<?> cls) throws J6.k {
        J6.n<Object> nVarC = this.f10469i.c(cls);
        if (nVarC != null) {
            return nVarC;
        }
        J6.i iVar = this.f10467g;
        boolean zS = iVar.s();
        InterfaceC0893c interfaceC0893c = this.f10466f;
        if (!zS) {
            J6.n<Object> nVarU = c6.u(cls, interfaceC0893c);
            this.f10469i = this.f10469i.b(cls, nVarU);
            return nVarU;
        }
        J6.i iVarN = c6.n(iVar, cls);
        J6.n<Object> nVarT = c6.t(iVarN, interfaceC0893c);
        Y6.l lVar = this.f10469i;
        lVar.getClass();
        this.f10469i = lVar.b(iVarN.f3983a, nVarT);
        return nVarT;
    }

    public final C1147s p(InterfaceC0893c interfaceC0893c, U6.h hVar, J6.n<?> nVar, boolean z4) {
        return (this.f10466f == interfaceC0893c && this.d == hVar && this.e == nVar && z4 == this.f10468h) ? this : new C1147s(this, interfaceC0893c, hVar, nVar, z4);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("(@JsonValue serializer for method ");
        R6.j jVar = this.f10465c;
        sb2.append(jVar.h());
        sb2.append("#");
        sb2.append(jVar.d());
        sb2.append(")");
        return sb2.toString();
    }

    public C1147s(R6.j jVar, U6.h hVar, J6.n<?> nVar) {
        super(jVar.f());
        this.f10465c = jVar;
        this.f10467g = jVar.f();
        this.d = hVar;
        this.e = nVar;
        this.f10466f = null;
        this.f10468h = true;
        this.f10469i = l.b.f10276a;
    }
}
