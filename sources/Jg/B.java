package Jg;

import Eg.F0;
import af.C1192i;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class B<T> implements F0<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f4089a;
    public final ThreadLocal<T> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f4090c;

    public B(Integer num, ThreadLocal threadLocal) {
        this.f4089a = num;
        this.b = threadLocal;
        this.f4090c = new C(threadLocal);
    }

    @Override // af.InterfaceC1191h
    public final <R> R fold(R r10, lf.p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return pVar.mo1invoke(r10, this);
    }

    @Override // af.InterfaceC1191h
    public final <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> bVar) {
        if (this.f4090c.equals(bVar)) {
            return this;
        }
        return null;
    }

    @Override // af.InterfaceC1191h.a
    public final InterfaceC1191h.b<?> getKey() {
        return this.f4090c;
    }

    @Override // Eg.F0
    public final void i(Object obj) {
        this.b.set(obj);
    }

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    @Override // Eg.F0
    public final T m(InterfaceC1191h interfaceC1191h) {
        ThreadLocal<T> threadLocal = this.b;
        T t10 = threadLocal.get();
        threadLocal.set((T) this.f4089a);
        return t10;
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h minusKey(InterfaceC1191h.b<?> bVar) {
        return this.f4090c.equals(bVar) ? C1192i.f10857a : this;
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h plus(InterfaceC1191h interfaceC1191h) {
        return InterfaceC1191h.a.C0167a.d(this, interfaceC1191h);
    }

    public final String toString() {
        return "ThreadLocal(value=" + this.f4089a + ", threadLocal = " + this.b + ')';
    }
}
