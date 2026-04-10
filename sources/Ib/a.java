package Ib;

import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public abstract class a implements f<d> {
    @Override // Ib.f
    public final void b(Object obj, g params) {
        l.f(params, "params");
        d(params);
    }

    @Override // Ib.f
    public final Class<d> c() {
        return d.class;
    }

    public abstract void d(g gVar);
}
