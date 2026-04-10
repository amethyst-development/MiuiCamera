package Eg;

/* JADX INFO: renamed from: Eg.c0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C0828c0 implements InterfaceC0846l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2451a;

    public C0828c0(boolean z4) {
        this.f2451a = z4;
    }

    @Override // Eg.InterfaceC0846l0
    public final w0 getList() {
        return null;
    }

    @Override // Eg.InterfaceC0846l0
    public final boolean isActive() {
        return this.f2451a;
    }

    public final String toString() {
        return androidx.appcompat.widget.a.h(new StringBuilder("Empty{"), this.f2451a ? "Active" : "New", '}');
    }
}
