package b7;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public final class z implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public transient o<a7.b, J6.x> f11458a;

    public final J6.x a(Class cls, L6.o oVar) {
        a7.b bVar = new a7.b(cls);
        o<a7.b, J6.x> oVar2 = this.f11458a;
        J6.x xVar = oVar2.f11446a.get(bVar);
        if (xVar != null) {
            return xVar;
        }
        J6.x xVarP = oVar.d().P(oVar.j(cls).e);
        if (xVarP == null || !xVarP.c()) {
            xVarP = J6.x.a(cls.getSimpleName());
        }
        oVar2.f11446a.g(bVar, xVarP, false);
        return xVarP;
    }
}
