package J6;

import A.N;
import b7.EnumC1355a;
import java.io.IOException;
import z6.AbstractC3748i;

/* JADX INFO: loaded from: classes2.dex */
public abstract class j<T> implements M6.r {

    public static abstract class a extends j<Object> {
    }

    @Override // M6.r
    public Object b(g gVar) throws k {
        return d(gVar);
    }

    @Override // M6.r
    public T d(g gVar) throws k {
        return null;
    }

    public abstract T e(AbstractC3748i abstractC3748i, g gVar) throws IOException;

    public T f(AbstractC3748i abstractC3748i, g gVar, T t10) throws IOException {
        gVar.v(this);
        return e(abstractC3748i, gVar);
    }

    public Object g(AbstractC3748i abstractC3748i, g gVar, U6.e eVar) throws IOException {
        return eVar.b(abstractC3748i, gVar);
    }

    public M6.u h(String str) {
        StringBuilder sbI = N.i("Cannot handle managed/back reference '", str, "': type: value deserializer of type ");
        sbI.append(getClass().getName());
        sbI.append(" does not support them");
        throw new IllegalArgumentException(sbI.toString());
    }

    public EnumC1355a i() {
        return EnumC1355a.f11423c;
    }

    public Object j(g gVar) throws k {
        return d(gVar);
    }

    public N6.s k() {
        return null;
    }

    public Class<?> l() {
        return null;
    }

    public boolean m() {
        return this instanceof M6.a;
    }

    public a7.f n() {
        return null;
    }

    public Boolean o(f fVar) {
        return null;
    }

    public j<T> p(b7.t tVar) {
        return this;
    }
}
