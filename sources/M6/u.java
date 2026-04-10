package M6;

import A.N2;
import A.O;
import A.W;
import R6.B;
import b7.F;
import b7.InterfaceC1356b;
import java.io.IOException;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class u extends R6.v {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final N6.h f5170l = new N6.h();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J6.x f5171c;
    public final J6.i d;
    public final J6.j<Object> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final U6.e f5172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final r f5173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public String f5174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public B f5175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public F f5176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5177k;

    public static abstract class a extends u {

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public final u f5178m;

        public a(u uVar) {
            super(uVar);
            this.f5178m = uVar;
        }

        @Override // M6.u
        public final u A(J6.x xVar) {
            u uVar = this.f5178m;
            u uVarA = uVar.A(xVar);
            return uVarA == uVar ? this : D(uVarA);
        }

        @Override // M6.u
        public final u B(r rVar) {
            u uVar = this.f5178m;
            u uVarB = uVar.B(rVar);
            return uVarB == uVar ? this : D(uVarB);
        }

        @Override // M6.u
        public final u C(J6.j<?> jVar) {
            u uVar = this.f5178m;
            u uVarC = uVar.C(jVar);
            return uVarC == uVar ? this : D(uVarC);
        }

        public abstract u D(u uVar);

        @Override // J6.InterfaceC0893c
        public final R6.j a() {
            return this.f5178m.a();
        }

        @Override // M6.u
        public final void e(int i10) {
            this.f5178m.e(i10);
        }

        @Override // M6.u
        public void j(J6.f fVar) {
            this.f5178m.j(fVar);
        }

        @Override // M6.u
        public final int k() {
            return this.f5178m.k();
        }

        @Override // M6.u
        public final Class<?> l() {
            return this.f5178m.l();
        }

        @Override // M6.u
        public final Object m() {
            return this.f5178m.m();
        }

        @Override // M6.u
        public final String n() {
            return this.f5178m.n();
        }

        @Override // M6.u
        public final B o() {
            return this.f5178m.o();
        }

        @Override // M6.u
        public final J6.j<Object> p() {
            return this.f5178m.p();
        }

        @Override // M6.u
        public final U6.e q() {
            return this.f5178m.q();
        }

        @Override // M6.u
        public final boolean r() {
            return this.f5178m.r();
        }

        @Override // M6.u
        public final boolean s() {
            return this.f5178m.s();
        }

        @Override // M6.u
        public final boolean t() {
            return this.f5178m.t();
        }

        @Override // M6.u
        public final boolean v() {
            return this.f5178m.v();
        }

        @Override // M6.u
        public void x(Object obj, Object obj2) throws IOException {
            this.f5178m.x(obj, obj2);
        }

        @Override // M6.u
        public Object y(Object obj, Object obj2) throws IOException {
            return this.f5178m.y(obj, obj2);
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public u(R6.s sVar, J6.i iVar, U6.e eVar, InterfaceC1356b interfaceC1356b) {
        this(sVar.getFullName(), iVar, sVar.t(), eVar, interfaceC1356b, sVar.getMetadata());
    }

    public abstract u A(J6.x xVar);

    public abstract u B(r rVar);

    public abstract u C(J6.j<?> jVar);

    public final void d(AbstractC3748i abstractC3748i, Exception exc, Object obj) throws IOException {
        if (!(exc instanceof IllegalArgumentException)) {
            b7.i.D(exc);
            b7.i.E(exc);
            Throwable thQ = b7.i.q(exc);
            throw new J6.k(abstractC3748i, b7.i.i(thQ), thQ);
        }
        String strF = b7.i.f(obj);
        StringBuilder sb2 = new StringBuilder("Problem deserializing property '");
        sb2.append(this.f5171c.f4041a);
        sb2.append("' (expected type: ");
        sb2.append(this.d);
        sb2.append("; actual type: ");
        sb2.append(strF);
        sb2.append(")");
        String strI = b7.i.i(exc);
        if (strI != null) {
            sb2.append(", problem: ");
            sb2.append(strI);
        } else {
            sb2.append(" (no error message provided)");
        }
        throw new J6.k(abstractC3748i, sb2.toString(), exc);
    }

    public void e(int i10) {
        if (this.f5177k == -1) {
            this.f5177k = i10;
            return;
        }
        StringBuilder sb2 = new StringBuilder("Property '");
        sb2.append(this.f5171c.f4041a);
        sb2.append("' already had index (");
        throw new IllegalStateException(O.c(sb2, this.f5177k, i10, "), trying to assign "));
    }

    public final Object f(AbstractC3748i abstractC3748i, J6.g gVar) throws IOException {
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        r rVar = this.f5173g;
        if (zP) {
            return rVar.d(gVar);
        }
        J6.j<Object> jVar = this.e;
        U6.e eVar = this.f5172f;
        if (eVar != null) {
            return jVar.g(abstractC3748i, gVar, eVar);
        }
        Object objE = jVar.e(abstractC3748i, gVar);
        return objE == null ? rVar.d(gVar) : objE;
    }

    public abstract void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException;

    @Override // J6.InterfaceC0893c
    public final J6.x getFullName() {
        return this.f5171c;
    }

    @Override // b7.u
    public final String getName() {
        return this.f5171c.f4041a;
    }

    @Override // J6.InterfaceC0893c
    public final J6.i getType() {
        return this.d;
    }

    public abstract Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException;

    public final Object i(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        boolean zP = abstractC3748i.P(EnumC3751l.VALUE_NULL);
        r rVar = this.f5173g;
        if (zP) {
            return N6.q.a(rVar) ? obj : rVar.d(gVar);
        }
        if (this.f5172f != null) {
            return gVar.o(gVar.e().k(obj.getClass()), this).f(abstractC3748i, gVar, obj);
        }
        Object objF = this.e.f(abstractC3748i, gVar, obj);
        return objF == null ? N6.q.a(rVar) ? obj : rVar.d(gVar) : objF;
    }

    public void j(J6.f fVar) {
    }

    public int k() {
        throw new IllegalStateException(N2.h("Internal error: no creator index for property '", this.f5171c.f4041a, "' (of type ", getClass().getName(), ")"));
    }

    public Class<?> l() {
        return a().h();
    }

    public Object m() {
        return null;
    }

    public String n() {
        return this.f5174h;
    }

    public B o() {
        return this.f5175i;
    }

    public J6.j<Object> p() {
        N6.h hVar = f5170l;
        J6.j<Object> jVar = this.e;
        if (jVar == hVar) {
            return null;
        }
        return jVar;
    }

    public U6.e q() {
        return this.f5172f;
    }

    public boolean r() {
        J6.j<Object> jVar = this.e;
        return (jVar == null || jVar == f5170l) ? false : true;
    }

    public boolean s() {
        return this.f5172f != null;
    }

    public boolean t() {
        return this.f5176j != null;
    }

    public String toString() {
        return W.h(new StringBuilder("[property '"), this.f5171c.f4041a, "']");
    }

    public boolean u() {
        return false;
    }

    public boolean v() {
        return false;
    }

    public void w() {
    }

    public abstract void x(Object obj, Object obj2) throws IOException;

    public abstract Object y(Object obj, Object obj2) throws IOException;

    public final void z(Class<?>[] clsArr) {
        if (clsArr == null) {
            this.f5176j = null;
            return;
        }
        F bVar = F.f11421a;
        int length = clsArr.length;
        if (length != 0) {
            if (length != 1) {
                bVar = new F.a();
            } else {
                Class<?> cls = clsArr[0];
                bVar = new F.b();
            }
        }
        this.f5176j = bVar;
    }

    public u(J6.x xVar, J6.i iVar, J6.x xVar2, U6.e eVar, InterfaceC1356b interfaceC1356b, J6.w wVar) {
        String strA;
        super(wVar);
        this.f5177k = -1;
        if (xVar == null) {
            this.f5171c = J6.x.e;
        } else {
            String str = xVar.f4041a;
            if (!str.isEmpty() && (strA = I6.g.b.a(str)) != str) {
                xVar = new J6.x(strA, xVar.b);
            }
            this.f5171c = xVar;
        }
        this.d = iVar;
        this.f5176j = null;
        this.f5172f = eVar != null ? eVar.f(this) : eVar;
        N6.h hVar = f5170l;
        this.e = hVar;
        this.f5173g = hVar;
    }

    public u(J6.x xVar, J6.i iVar, J6.w wVar, J6.j<Object> jVar) {
        String strA;
        super(wVar);
        this.f5177k = -1;
        if (xVar == null) {
            this.f5171c = J6.x.e;
        } else {
            String str = xVar.f4041a;
            if (!str.isEmpty() && (strA = I6.g.b.a(str)) != str) {
                xVar = new J6.x(strA, xVar.b);
            }
            this.f5171c = xVar;
        }
        this.d = iVar;
        this.f5176j = null;
        this.f5172f = null;
        this.e = jVar;
        this.f5173g = jVar;
    }

    public u(u uVar) {
        super(uVar);
        this.f5177k = -1;
        this.f5171c = uVar.f5171c;
        this.d = uVar.d;
        this.e = uVar.e;
        this.f5172f = uVar.f5172f;
        this.f5174h = uVar.f5174h;
        this.f5177k = uVar.f5177k;
        this.f5176j = uVar.f5176j;
        this.f5173g = uVar.f5173g;
    }

    public u(u uVar, J6.j<?> jVar, r rVar) {
        super(uVar);
        this.f5177k = -1;
        this.f5171c = uVar.f5171c;
        this.d = uVar.d;
        this.f5172f = uVar.f5172f;
        this.f5174h = uVar.f5174h;
        this.f5177k = uVar.f5177k;
        N6.h hVar = f5170l;
        if (jVar == null) {
            this.e = hVar;
        } else {
            this.e = jVar;
        }
        this.f5176j = uVar.f5176j;
        this.f5173g = rVar == hVar ? this.e : rVar;
    }

    public u(u uVar, J6.x xVar) {
        super(uVar);
        this.f5177k = -1;
        this.f5171c = xVar;
        this.d = uVar.d;
        this.e = uVar.e;
        this.f5172f = uVar.f5172f;
        this.f5174h = uVar.f5174h;
        this.f5177k = uVar.f5177k;
        this.f5176j = uVar.f5176j;
        this.f5173g = uVar.f5173g;
    }
}
