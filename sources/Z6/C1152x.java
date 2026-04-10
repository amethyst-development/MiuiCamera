package Z6;

import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@K6.a
public final class C1152x extends AbstractC1151w<Object> {
    @Override // J6.n
    public final void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.u(((Double) obj).doubleValue());
    }

    @Override // Z6.P, J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        Double d = (Double) obj;
        double dDoubleValue = d.doubleValue();
        String str = C6.h.f1687a;
        if (!Double.isNaN(dDoubleValue) && !Double.isInfinite(dDoubleValue)) {
            abstractC3745f.u(d.doubleValue());
            return;
        }
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(obj, EnumC3751l.VALUE_NUMBER_FLOAT));
        abstractC3745f.u(d.doubleValue());
        hVar.f(abstractC3745f, cVarE);
    }
}
