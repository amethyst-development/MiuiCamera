package Eg;

import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class L0 implements InterfaceC1191h.a, InterfaceC1191h.b<L0> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final L0 f2436a = new L0();

    @Override // af.InterfaceC1191h
    public final <R> R fold(R r10, lf.p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return pVar.mo1invoke(r10, this);
    }

    @Override // af.InterfaceC1191h
    public final <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> bVar) {
        return (E) InterfaceC1191h.a.C0167a.b(this, bVar);
    }

    @Override // af.InterfaceC1191h.a
    public final InterfaceC1191h.b<?> getKey() {
        return this;
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h minusKey(InterfaceC1191h.b<?> bVar) {
        return InterfaceC1191h.a.C0167a.c(this, bVar);
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h plus(InterfaceC1191h interfaceC1191h) {
        return InterfaceC1191h.a.C0167a.d(this, interfaceC1191h);
    }
}
