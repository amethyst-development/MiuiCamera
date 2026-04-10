package R6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import java.io.Serializable;
import java.util.List;
import y6.InterfaceC3687k;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
public abstract class v implements InterfaceC0893c, Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.w f8254a;
    public transient List<J6.x> b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public v(J6.w wVar) {
        this.f8254a = wVar == null ? J6.w.f4035j : wVar;
    }

    @Override // J6.InterfaceC0893c
    public final InterfaceC3694r.b b(L6.n<?> nVar, Class<?> cls) {
        AbstractC0891a abstractC0891aD = nVar.d();
        j jVarA = a();
        if (jVarA == null) {
            L6.o oVar = (L6.o) nVar;
            return oVar.f4795g.b.b(oVar.e(cls).f4771a);
        }
        L6.o oVar2 = (L6.o) nVar;
        oVar2.e(jVarA.e()).getClass();
        InterfaceC3694r.b bVarB = oVar2.f4795g.b.b(oVar2.e(cls).f4771a);
        return abstractC0891aD == null ? bVarB : bVarB.b(abstractC0891aD.J(jVarA));
    }

    @Override // J6.InterfaceC0893c
    public final InterfaceC3687k.d c(L6.n<?> nVar, Class<?> cls) {
        j jVarA;
        InterfaceC3687k.d dVarF = nVar.f(cls);
        AbstractC0891a abstractC0891aD = nVar.d();
        InterfaceC3687k.d dVarN = (abstractC0891aD == null || (jVarA = a()) == null) ? null : abstractC0891aD.n(jVarA);
        return dVarF == null ? dVarN == null ? InterfaceC0893c.f3942I : dVarN : dVarN == null ? dVarF : dVarF.e(dVarN);
    }

    @Override // J6.InterfaceC0893c
    public J6.w getMetadata() {
        return this.f8254a;
    }

    public v(v vVar) {
        this.f8254a = vVar.f8254a;
    }
}
