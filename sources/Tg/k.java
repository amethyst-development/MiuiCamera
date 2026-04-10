package Tg;

import Rg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class k implements Pg.a<Long> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final k f8693a = new k();
    public static final v b = new v("kotlin.Long", c.d.f8283a);

    @Override // Pg.a
    public final Object deserialize(Sg.b bVar) {
        return Long.valueOf(bVar.b());
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return b;
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, Object obj) {
        cVar.l(((Number) obj).longValue());
    }
}
