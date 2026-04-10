package N6;

import M6.u;
import java.io.IOException;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public final class n extends u.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final R6.j f5656n;

    public n(M6.u uVar, R6.j jVar) {
        super(uVar);
        this.f5656n = jVar;
    }

    @Override // M6.u.a
    public final M6.u D(M6.u uVar) {
        return new n(uVar, this.f5656n);
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object objK = this.f5656n.k(obj);
        M6.u uVar = this.f5178m;
        Object objF = objK == null ? uVar.f(abstractC3748i, gVar) : uVar.i(abstractC3748i, gVar, objK);
        if (objF != objK) {
            uVar.x(obj, objF);
        }
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object objK = this.f5656n.k(obj);
        M6.u uVar = this.f5178m;
        Object objF = objK == null ? uVar.f(abstractC3748i, gVar) : uVar.i(abstractC3748i, gVar, objK);
        return (objF == objK || objF == null) ? obj : uVar.y(obj, objF);
    }

    @Override // M6.u.a, M6.u
    public final void x(Object obj, Object obj2) throws IOException {
        if (obj2 != null) {
            this.f5178m.x(obj, obj2);
        }
    }

    @Override // M6.u.a, M6.u
    public final Object y(Object obj, Object obj2) throws IOException {
        return obj2 != null ? this.f5178m.y(obj, obj2) : obj;
    }
}
