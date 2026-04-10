package Y6;

import J6.x;
import y6.AbstractC3670K;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final J6.i f10272a;
    public final C6.j b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AbstractC3670K<?> f10273c;
    public final J6.n<Object> d;
    public final boolean e;

    public j(J6.i iVar, C6.j jVar, AbstractC3670K abstractC3670K, J6.n nVar, boolean z4) {
        this.f10272a = iVar;
        this.b = jVar;
        this.f10273c = abstractC3670K;
        this.d = nVar;
        this.e = z4;
    }

    public static j a(J6.i iVar, x xVar, AbstractC3670K<?> abstractC3670K, boolean z4) {
        String str = xVar == null ? null : xVar.f4041a;
        return new j(iVar, str != null ? new C6.j(str) : null, abstractC3670K, null, z4);
    }
}
