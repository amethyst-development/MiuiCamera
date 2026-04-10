package N6;

import A.N;
import M6.u;
import java.io.IOException;
import java.lang.reflect.Constructor;
import z6.AbstractC3748i;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class j extends u.a {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final transient Constructor<?> f5651n;

    public j(M6.u uVar, Constructor<?> constructor) {
        super(uVar);
        this.f5651n = constructor;
    }

    @Override // M6.u.a
    public final M6.u D(M6.u uVar) {
        return uVar == this.f5178m ? this : new j(uVar, this.f5651n);
    }

    @Override // M6.u
    public final void g(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        Object objG;
        Constructor<?> constructor = this.f5651n;
        EnumC3751l enumC3751lE = abstractC3748i.e();
        EnumC3751l enumC3751l = EnumC3751l.VALUE_NULL;
        J6.j<Object> jVar = this.e;
        if (enumC3751lE == enumC3751l) {
            objG = jVar.d(gVar);
        } else {
            U6.e eVar = this.f5172f;
            if (eVar != null) {
                objG = jVar.g(abstractC3748i, gVar, eVar);
            } else {
                try {
                    Object objNewInstance = constructor.newInstance(obj);
                    jVar.f(abstractC3748i, gVar, objNewInstance);
                    objG = objNewInstance;
                } catch (Exception e) {
                    String strG = N.g("Failed to instantiate class ", constructor.getDeclaringClass().getName(), ", problem: ", e.getMessage());
                    Throwable thQ = b7.i.q(e);
                    b7.i.E(thQ);
                    b7.i.C(thQ);
                    throw new IllegalArgumentException(strG, thQ);
                }
            }
        }
        x(obj, objG);
    }

    @Override // M6.u
    public final Object h(AbstractC3748i abstractC3748i, J6.g gVar, Object obj) throws IOException {
        return this.f5178m.y(obj, f(abstractC3748i, gVar));
    }
}
