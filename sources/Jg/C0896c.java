package Jg;

import af.InterfaceC1191h;

/* JADX INFO: renamed from: Jg.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0896c implements Eg.F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final InterfaceC1191h f4097a;

    public C0896c(InterfaceC1191h interfaceC1191h) {
        this.f4097a = interfaceC1191h;
    }

    @Override // Eg.F
    public final InterfaceC1191h getCoroutineContext() {
        return this.f4097a;
    }

    public final String toString() {
        return "CoroutineScope(coroutineContext=" + this.f4097a + ')';
    }
}
