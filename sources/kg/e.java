package kg;

import Bf.InterfaceC0749b;
import Bf.InterfaceC0758k;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes6.dex */
public final class e extends Wg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList<InterfaceC0758k> f23363a;
    public final /* synthetic */ f b;

    public e(ArrayList<InterfaceC0758k> arrayList, f fVar) {
        this.f23363a = arrayList;
        this.b = fVar;
    }

    @Override // Wg.b
    public final void h(InterfaceC0749b fakeOverride) {
        kotlin.jvm.internal.l.f(fakeOverride, "fakeOverride");
        dg.m.r(fakeOverride, null);
        this.f23363a.add(fakeOverride);
    }

    @Override // Wg.b
    public final void j(InterfaceC0749b interfaceC0749b, InterfaceC0749b fromCurrent) {
        kotlin.jvm.internal.l.f(fromCurrent, "fromCurrent");
        throw new IllegalStateException(("Conflict in scope of " + this.b.b + ": " + interfaceC0749b + " vs " + fromCurrent).toString());
    }
}
