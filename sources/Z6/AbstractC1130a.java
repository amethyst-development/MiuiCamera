package Z6;

import J6.InterfaceC0893c;
import java.io.IOException;
import java.util.Objects;
import y6.InterfaceC3687k;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: renamed from: Z6.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC1130a<T> extends X6.h<T> implements X6.i {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final InterfaceC0893c f10445c;
    public final Boolean d;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public AbstractC1130a(Class<T> cls) {
        super(cls);
        this.f10445c = null;
        this.d = null;
    }

    public J6.n<?> a(J6.C c6, InterfaceC0893c interfaceC0893c) throws J6.k {
        InterfaceC3687k.d dVarK;
        if (interfaceC0893c == null || (dVarK = Q.k(c6, interfaceC0893c, this.f10442a)) == null) {
            return this;
        }
        Boolean boolB = dVarK.b(InterfaceC3687k.a.f30271c);
        return !Objects.equals(boolB, this.d) ? q(interfaceC0893c, boolB) : this;
    }

    @Override // J6.n
    public final void g(T t10, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(t10, EnumC3751l.START_ARRAY));
        abstractC3745f.j(t10);
        r(t10, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }

    public final boolean p(J6.C c6) {
        Boolean bool = this.d;
        if (bool != null) {
            return bool.booleanValue();
        }
        return c6.f3931a.r(J6.B.WRITE_SINGLE_ELEM_ARRAYS_UNWRAPPED);
    }

    public abstract J6.n<?> q(InterfaceC0893c interfaceC0893c, Boolean bool);

    public abstract void r(T t10, AbstractC3745f abstractC3745f, J6.C c6) throws IOException;

    public AbstractC1130a(AbstractC1130a<?> abstractC1130a, InterfaceC0893c interfaceC0893c, Boolean bool) {
        super(abstractC1130a.f10442a, 0);
        this.f10445c = interfaceC0893c;
        this.d = bool;
    }
}
