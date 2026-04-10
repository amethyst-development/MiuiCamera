package J9;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes4.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.cloudwatermark.WatermarkRepository", f = "WatermarkRepository.kt", l = {87}, m = "getNetworkTimeSafe")
public final class j extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public /* synthetic */ Object f4053a;
    public final /* synthetic */ n b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f4054c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, AbstractC1446c abstractC1446c) {
        super(abstractC1446c);
        this.b = nVar;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f4053a = obj;
        this.f4054c |= Integer.MIN_VALUE;
        Object obj2 = n.f4063c;
        return this.b.b(null, this);
    }
}
