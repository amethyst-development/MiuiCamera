package Eg;

import bf.EnumC1371a;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.DelayKt", f = "Delay.kt", l = {160}, m = "awaitCancellation")
public final class P extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f2438a;
    public int b;

    public P() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f2438a = obj;
        this.b |= Integer.MIN_VALUE;
        Q.a(this);
        return EnumC1371a.f11494a;
    }
}
