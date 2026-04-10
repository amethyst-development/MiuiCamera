package Gg;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;
import lf.InterfaceC2906a;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.channels.ProduceKt", f = "Produce.kt", l = {302}, m = "awaitClose")
public final class r extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public v f3195a;
    public InterfaceC2906a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f3196c;
    public int d;

    public r() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f3196c = obj;
        this.d |= Integer.MIN_VALUE;
        return t.a(null, null, this);
    }
}
