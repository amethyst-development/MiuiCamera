package Lg;

import Eg.AbstractC0838h0;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public class f extends AbstractC0838h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f5008a;

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        a.c(this.f5008a, runnable, false, 6);
    }

    @Override // Eg.C
    public final void dispatchYield(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        a.c(this.f5008a, runnable, true, 2);
    }
}
