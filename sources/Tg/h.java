package Tg;

import Rg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class h implements Pg.a<Integer> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f8691a = new h();
    public static final v b = new v("kotlin.Int", c.C0095c.f8282a);

    @Override // Pg.a
    public final Object deserialize(Sg.b bVar) {
        return Integer.valueOf(bVar.e());
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return b;
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, Object obj) {
        cVar.f(((Number) obj).intValue());
    }
}
