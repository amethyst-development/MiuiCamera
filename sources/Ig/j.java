package Ig;

import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class j implements InterfaceC1191h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ InterfaceC1191h f3772a;
    public final Throwable b;

    public j(InterfaceC1191h interfaceC1191h, Throwable th2) {
        this.f3772a = interfaceC1191h;
        this.b = th2;
    }

    @Override // af.InterfaceC1191h
    public final <R> R fold(R r10, lf.p<? super R, ? super InterfaceC1191h.a, ? extends R> pVar) {
        return (R) this.f3772a.fold(r10, pVar);
    }

    @Override // af.InterfaceC1191h
    public final <E extends InterfaceC1191h.a> E get(InterfaceC1191h.b<E> bVar) {
        return (E) this.f3772a.get(bVar);
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h minusKey(InterfaceC1191h.b<?> bVar) {
        return this.f3772a.minusKey(bVar);
    }

    @Override // af.InterfaceC1191h
    public final InterfaceC1191h plus(InterfaceC1191h interfaceC1191h) {
        return this.f3772a.plus(interfaceC1191h);
    }
}
