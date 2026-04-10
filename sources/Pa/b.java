package Pa;

import cf.AbstractC1446c;
import cf.InterfaceC1448e;

/* JADX INFO: loaded from: classes5.dex */
@InterfaceC1448e(c = "com.xiaomi.camera.location.MiGeocoder", f = "MiGeocoder.kt", l = {48}, m = "getFromLocation")
public final class b extends AbstractC1446c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public d f7923a;
    public String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public /* synthetic */ Object f7924c;
    public final /* synthetic */ c d;
    public int e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(c cVar, AbstractC1446c abstractC1446c) {
        super(abstractC1446c);
        this.d = cVar;
    }

    @Override // cf.AbstractC1444a
    public final Object invokeSuspend(Object obj) {
        this.f7924c = obj;
        this.e |= Integer.MIN_VALUE;
        return c.a(this.d, 0.0d, 0.0d, this);
    }
}
