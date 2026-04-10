package Z6;

import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public final class E<T> extends Q<T> {
    @Override // J6.n
    public final void f(T t10, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.G(t10.toString());
    }

    @Override // J6.n
    public final void g(T t10, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(t10, EnumC3751l.VALUE_EMBEDDED_OBJECT));
        f(t10, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }
}
