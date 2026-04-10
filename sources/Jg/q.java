package Jg;

import Eg.C0843k;
import Eg.I0;
import Eg.L;
import Eg.O;
import Eg.Z;
import af.InterfaceC1191h;

/* JADX INFO: loaded from: classes6.dex */
public final class q extends Eg.C implements O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ O f4120a;
    public final Eg.C b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f4121c;

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: Eg.C */
    /* JADX WARN: Multi-variable type inference failed */
    public q(Eg.C c6, String str) {
        O o10 = c6 instanceof O ? (O) c6 : null;
        this.f4120a = o10 == null ? L.f2435a : o10;
        this.b = c6;
        this.f4121c = str;
    }

    @Override // Eg.C
    public final void dispatch(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        this.b.dispatch(interfaceC1191h, runnable);
    }

    @Override // Eg.C
    public final void dispatchYield(InterfaceC1191h interfaceC1191h, Runnable runnable) {
        this.b.dispatchYield(interfaceC1191h, runnable);
    }

    @Override // Eg.O
    public final void h(long j10, C0843k c0843k) {
        this.f4120a.h(j10, c0843k);
    }

    @Override // Eg.C
    public final boolean isDispatchNeeded(InterfaceC1191h interfaceC1191h) {
        return this.b.isDispatchNeeded(interfaceC1191h);
    }

    @Override // Eg.O
    public final Z j(long j10, I0 i02, InterfaceC1191h interfaceC1191h) {
        return this.f4120a.j(j10, i02, interfaceC1191h);
    }

    @Override // Eg.C
    public final String toString() {
        return this.f4121c;
    }
}
