package Hg;

import af.InterfaceC1188e;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class x<T> implements z<T>, InterfaceC0882e, Ig.k<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f3620a;

    public x(w wVar) {
        this.f3620a = wVar;
    }

    @Override // Ig.k
    public final InterfaceC0882e<T> a(InterfaceC1191h interfaceC1191h, int i10, Gg.a aVar) {
        return B.b(this, interfaceC1191h, i10, aVar);
    }

    @Override // Hg.InterfaceC0882e
    public final Object collect(InterfaceC0883f<? super T> interfaceC0883f, InterfaceC1188e<?> interfaceC1188e) {
        return this.f3620a.collect(interfaceC0883f, interfaceC1188e);
    }

    @Override // Hg.z
    public final T getValue() {
        return this.f3620a.getValue();
    }
}
