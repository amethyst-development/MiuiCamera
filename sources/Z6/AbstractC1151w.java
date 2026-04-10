package Z6;

import J6.InterfaceC0893c;
import Z6.C1150v;
import java.math.BigDecimal;
import y6.InterfaceC3687k;

/* JADX INFO: renamed from: Z6.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1151w<T> extends P<T> implements X6.i {
    @Override // X6.i
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        Class<T> cls = this.f10442a;
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, cls);
        if (dVarK == null || dVarK.b.ordinal() != 8) {
            return this;
        }
        if (cls != BigDecimal.class) {
            return V.f10443c;
        }
        C1150v c1150v = C1150v.f10487c;
        return C1150v.a.f10488c;
    }
}
