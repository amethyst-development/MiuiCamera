package Eg;

import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class J0 extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f2432a = 0;

    static {
        new J0();
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        if (((N0) interfaceC1191h.get(N0.f2437a)) == null) {
            throw new UnsupportedOperationException("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // Eg.C
    public final boolean isDispatchNeeded(InterfaceC1191h interfaceC1191h) {
        return false;
    }

    @Override // Eg.C
    public final C limitedParallelism(int i10, String str) {
        throw new UnsupportedOperationException("limitedParallelism is not supported for Dispatchers.Unconfined");
    }

    @Override // Eg.C
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
