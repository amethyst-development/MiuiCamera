package J6;

import A.N2;
import java.io.IOException;
import z6.AbstractC3745f;

/* JADX INFO: loaded from: classes2.dex */
public abstract class n<T> {

    public static abstract class a extends n<Object> {
    }

    public Class<T> c() {
        return null;
    }

    public boolean d(C c6, T t10) {
        return false;
    }

    public boolean e() {
        return this instanceof Y6.t;
    }

    public abstract void f(T t10, AbstractC3745f abstractC3745f, C c6) throws IOException;

    /* JADX DEBUG: Multi-variable search result rejected for r5v0, resolved type: J6.C */
    /* JADX WARN: Multi-variable type inference failed */
    public void g(T t10, AbstractC3745f abstractC3745f, C c6, U6.h hVar) throws IOException {
        Class clsC = c();
        if (clsC == null) {
            clsC = t10.getClass();
        }
        c6.h(clsC, N2.h("Type id handling not implemented for type ", clsC.getName(), " (by serializer of type ", getClass().getName(), ")"));
        throw null;
    }

    public n<T> h(b7.t tVar) {
        return this;
    }

    public boolean i() {
        return false;
    }
}
