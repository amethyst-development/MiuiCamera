package Z6;

import java.io.IOException;
import z6.AbstractC3745f;
import z6.EnumC3751l;

/* JADX INFO: loaded from: classes2.dex */
public abstract class W extends Q<Object> {
    @Override // J6.n
    public boolean d(J6.C c6, Object obj) {
        return o(obj).isEmpty();
    }

    @Override // J6.n
    public void f(Object obj, AbstractC3745f abstractC3745f, J6.C c6) throws IOException {
        abstractC3745f.O(o(obj));
    }

    @Override // J6.n
    public final void g(Object obj, AbstractC3745f abstractC3745f, J6.C c6, U6.h hVar) throws IOException {
        H6.c cVarE = hVar.e(abstractC3745f, hVar.d(obj, EnumC3751l.VALUE_STRING));
        f(obj, abstractC3745f, c6);
        hVar.f(abstractC3745f, cVarE);
    }

    public abstract String o(Object obj);
}
