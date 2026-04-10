package Hg;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes6.dex */
@InterfaceC1448e(c = "kotlinx.coroutines.flow.FlowKt__ChannelsKt", f = "Channels.kt", l = {32, 33}, m = "emitAllImpl$FlowKt__ChannelsKt")
public final class h<T> extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public InterfaceC0883f f3583a;
    public Gg.x b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Gg.j f3584c;
    public boolean d;
    public /* synthetic */ Object e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public int f3585f;

    public h() {
        throw null;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.e = obj;
        this.f3585f |= Integer.MIN_VALUE;
        return Ch.j.c(null, null, false, this);
    }
}
