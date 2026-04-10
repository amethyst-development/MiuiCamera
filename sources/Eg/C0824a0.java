package Eg;

/* JADX INFO: renamed from: Eg.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0824a0 implements InterfaceC0837h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z f2444a;

    public C0824a0(Z z4) {
        this.f2444a = z4;
    }

    @Override // Eg.InterfaceC0837h
    public final void a(Throwable th2) {
        this.f2444a.dispose();
    }

    public final String toString() {
        return "DisposeOnCancel[" + this.f2444a + ']';
    }
}
