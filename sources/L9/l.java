package L9;

import L9.i;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements i.b<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f4842a;

    public l(g gVar) {
        this.f4842a = gVar;
    }

    @Override // L9.i.b
    public final void a(Serializable serializable) {
        i.f4836c.getAndAdd(((Long) serializable).longValue());
        this.f4842a.a(Integer.valueOf(i.f4835a.decrementAndGet()));
    }
}
