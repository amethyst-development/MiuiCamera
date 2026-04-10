package pg;

import Bf.C0765s;
import Bf.InterfaceC0749b;
import Ef.AbstractC0820x;
import java.util.ArrayList;

/* JADX INFO: renamed from: pg.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3165e extends Wg.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ArrayList f27531a;

    public C3165e(ArrayList arrayList) {
        this.f27531a = arrayList;
    }

    @Override // Wg.b
    public final void h(InterfaceC0749b fakeOverride) {
        kotlin.jvm.internal.l.f(fakeOverride, "fakeOverride");
        dg.m.r(fakeOverride, null);
        this.f27531a.add(fakeOverride);
    }

    @Override // Wg.b
    public final void j(InterfaceC0749b interfaceC0749b, InterfaceC0749b fromCurrent) {
        kotlin.jvm.internal.l.f(fromCurrent, "fromCurrent");
        if (fromCurrent instanceof AbstractC0820x) {
            ((AbstractC0820x) fromCurrent).H0(C0765s.f1241a, interfaceC0749b);
        }
    }
}
