package J6;

import java.io.Serializable;
import y6.InterfaceC3687k;
import y6.InterfaceC3694r;

/* JADX INFO: renamed from: J6.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public interface InterfaceC0893c extends b7.u {

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final InterfaceC3687k.d f3942I = new InterfaceC3687k.d();

    /* JADX INFO: renamed from: J6.c$a */
    public static class a implements InterfaceC0893c, Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final x f3943a;
        public final i b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final w f3944c;
        public final R6.j d;

        public a(x xVar, i iVar, x xVar2, R6.j jVar, w wVar) {
            this.f3943a = xVar;
            this.b = iVar;
            this.f3944c = wVar;
            this.d = jVar;
        }

        @Override // J6.InterfaceC0893c
        public final R6.j a() {
            return this.d;
        }

        @Override // J6.InterfaceC0893c
        public final InterfaceC3694r.b b(L6.n<?> nVar, Class<?> cls) {
            R6.j jVar;
            InterfaceC3694r.b bVarJ;
            L6.o oVar = (L6.o) nVar;
            oVar.e(this.b.f3983a).getClass();
            InterfaceC3694r.b bVarB = oVar.f4795g.b.b(oVar.e(cls).f4771a);
            AbstractC0891a abstractC0891aD = nVar.d();
            return (abstractC0891aD == null || (jVar = this.d) == null || (bVarJ = abstractC0891aD.J(jVar)) == null) ? bVarB : bVarB.b(bVarJ);
        }

        @Override // J6.InterfaceC0893c
        public final InterfaceC3687k.d c(L6.n<?> nVar, Class<?> cls) {
            R6.j jVar;
            InterfaceC3687k.d dVarN;
            InterfaceC3687k.d dVarF = nVar.f(cls);
            AbstractC0891a abstractC0891aD = nVar.d();
            return (abstractC0891aD == null || (jVar = this.d) == null || (dVarN = abstractC0891aD.n(jVar)) == null) ? dVarF : dVarF.e(dVarN);
        }

        @Override // J6.InterfaceC0893c
        public final x getFullName() {
            return this.f3943a;
        }

        @Override // J6.InterfaceC0893c
        public final w getMetadata() {
            return this.f3944c;
        }

        @Override // b7.u
        public final String getName() {
            return this.f3943a.f4041a;
        }

        @Override // J6.InterfaceC0893c
        public final i getType() {
            return this.b;
        }
    }

    static {
        InterfaceC3694r.b bVar = InterfaceC3694r.b.e;
    }

    R6.j a();

    InterfaceC3694r.b b(L6.n<?> nVar, Class<?> cls);

    InterfaceC3687k.d c(L6.n<?> nVar, Class<?> cls);

    x getFullName();

    w getMetadata();

    i getType();
}
