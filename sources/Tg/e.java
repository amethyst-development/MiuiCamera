package Tg;

import Rg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class e implements Pg.a<Double> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final e f8688a = new e();
    public static final v b = new v("kotlin.Double", c.b.f8281a);

    @Override // Pg.a
    public final Object deserialize(Sg.b bVar) {
        return Double.valueOf(bVar.c());
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return b;
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, Object obj) {
        cVar.j(((Number) obj).doubleValue());
    }
}
