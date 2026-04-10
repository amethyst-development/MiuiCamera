package Hg;

import Eg.E0;
import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {212}, m = "invokeSafely$FlowKt__EmittersKt")
public final class i<T> extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Throwable f3586a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f3587c;

    public i() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f3587c |= Integer.MIN_VALUE;
        return E0.b(null, null, null, this);
    }
}
