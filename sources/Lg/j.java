package Lg;

import Eg.C;
import Jg.q;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final j f5014a = new j();

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        c.b.f5008a.b(runnable, true, false);
    }

    @Override // Eg.C
    public final void dispatchYield(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        c.b.f5008a.b(runnable, true, true);
    }

    @Override // Eg.C
    public final C limitedParallelism(int i10, String str) {
        Jg.i.d(i10);
        return i10 >= i.d ? str != null ? new q(this, str) : this : super.limitedParallelism(i10, str);
    }

    @Override // Eg.C
    public final String toString() {
        return "Dispatchers.IO";
    }
}
