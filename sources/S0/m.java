package S0;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes.dex */
@InterfaceC1448e(c = "com.android.camera.effect.filtercloud.FilterConfigManager", f = "FilterConfigManager.kt", l = {63, 64}, m = "initFilterList")
public final class m extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f8358a;
    public /* synthetic */ Object b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f8359c;

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.b = obj;
        this.f8359c |= Integer.MIN_VALUE;
        We.n nVar = r.f8364a;
        return r.a(false, this);
    }
}
