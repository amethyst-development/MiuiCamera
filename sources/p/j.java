package p;

import java.util.List;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class j extends AbstractC3128f<z.d> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final z.d f27356i;

    public j(List<C3731a<z.d>> list) {
        super(list);
        this.f27356i = new z.d();
    }

    /* JADX DEBUG: Multi-variable search result rejected for r0v0, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r1v0, resolved type: T */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // p.AbstractC3123a
    public final Object g(C3731a c3731a, float f10) {
        T t10;
        T t11 = c3731a.b;
        if (t11 == 0 || (t10 = c3731a.f30539c) == 0) {
            throw new IllegalStateException("Missing values for keyframe.");
        }
        z.d dVar = (z.d) t11;
        z.d dVar2 = (z.d) t10;
        z.c<A> cVar = this.e;
        if (cVar != 0) {
            c3731a.f30540f.getClass();
            e();
            z.d dVar3 = (z.d) cVar.b(dVar, dVar2);
            if (dVar3 != null) {
                return dVar3;
            }
        }
        float fD = y.f.d(dVar.f30551a, dVar2.f30551a, f10);
        float fD2 = y.f.d(dVar.b, dVar2.b, f10);
        z.d dVar4 = this.f27356i;
        dVar4.f30551a = fD;
        dVar4.b = fD2;
        return dVar4;
    }
}
