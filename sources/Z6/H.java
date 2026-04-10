package Z6;

import J6.AbstractC0891a;
import J6.InterfaceC0893c;
import java.util.Collection;
import java.util.Objects;
import y6.InterfaceC3687k;

/* JADX INFO: loaded from: classes2.dex */
public abstract class H<T extends Collection<?>> extends Q<T> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Boolean f10435c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public H(Class<?> cls) {
        super(cls, 0);
        this.f10435c = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x001a  */
    @Override // X6.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        J6.n<Object> nVarG;
        Object objD;
        if (interfaceC0893c != null) {
            AbstractC0891a abstractC0891aD = c6.f3931a.d();
            R6.j jVarA = interfaceC0893c.a();
            nVarG = (jVarA == null || (objD = abstractC0891aD.d(jVarA)) == null) ? null : c6.G(jVarA, objD);
        }
        InterfaceC3687k.d dVarK = Q.k(c6, interfaceC0893c, this.f10442a);
        Boolean boolB = dVarK != null ? dVarK.b(InterfaceC3687k.a.f30271c) : null;
        J6.n<Object> nVarJ = Q.j(c6, interfaceC0893c, nVarG);
        if (nVarJ == null) {
            nVarJ = c6.q(String.class, interfaceC0893c);
        }
        return b7.i.v(nVarJ) ? Objects.equals(boolB, this.f10435c) ? this : o(interfaceC0893c, boolB) : new C1139j(c6.e().k(String.class), true, null, nVarJ);
    }

    @Override // J6.n
    public final boolean d(J6.C c6, Object obj) {
        return ((Collection) obj).isEmpty();
    }

    public abstract J6.n<?> o(InterfaceC0893c interfaceC0893c, Boolean bool);

    public H(H<?> h10, Boolean bool) {
        super(h10);
        this.f10435c = bool;
    }
}
