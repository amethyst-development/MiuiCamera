package T8;

import J6.i;
import J6.r;
import J6.s;
import J6.t;
import L6.k;
import M6.l;
import X6.q;
import a7.o;
import a7.p;
import b7.C1358d;
import z6.C3760u;

/* JADX INFO: loaded from: classes4.dex */
public final class b extends r {
    @Override // J6.r
    public final String a() {
        return "Jdk8Module";
    }

    @Override // J6.r
    public final void b(r.a aVar) {
        p[] pVarArr;
        b7.p<Object, i> pVar;
        c cVar = new c();
        s sVar = (s) aVar;
        t tVar = sVar.f4020a;
        X6.f fVar = tVar.f4024f;
        L6.r rVar = fVar.f10047a;
        L6.r rVar2 = new L6.r((q[]) C1358d.b(cVar, rVar.f4798a), rVar.b, rVar.f4799c);
        if (fVar.f10047a != rVar2) {
            fVar = new X6.f(rVar2);
        }
        tVar.f4024f = fVar;
        a aVar2 = new a();
        t tVar2 = sVar.f4020a;
        M6.f fVar2 = tVar2.f4026h.b;
        k kVar = fVar2.b;
        M6.f fVarQ = fVar2.q(new k((M6.p[]) C1358d.b(aVar2, kVar.f4784a), kVar.b, kVar.f4785c, kVar.d, kVar.e));
        l.a aVar3 = (l.a) tVar2.f4026h;
        aVar3.getClass();
        tVar2.f4026h = new l.a(aVar3, fVarQ);
        d dVar = new d();
        t tVar3 = sVar.f4020a;
        o oVar = tVar3.b;
        p[] pVarArr2 = oVar.b;
        if (pVarArr2 == null) {
            pVarArr = new p[]{dVar};
            pVar = null;
        } else {
            pVarArr = (p[]) C1358d.b(dVar, pVarArr2);
            pVar = oVar.f10767a;
        }
        o oVar2 = new o(pVar, oVar.f10768c, pVarArr);
        tVar3.b = oVar2;
        tVar3.f4025g = tVar3.f4025g.n(oVar2);
        tVar3.d = tVar3.d.n(oVar2);
    }

    @Override // J6.r
    public final C3760u c() {
        return g.f8513a;
    }

    public final boolean equals(Object obj) {
        return this == obj;
    }

    public final int hashCode() {
        return b.class.hashCode();
    }
}
