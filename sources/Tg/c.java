package Tg;

import Rg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class c implements Pg.a<Boolean> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final c f8687a = new c();
    public static final v b = new v("kotlin.Boolean", c.a.f8280a);

    @Override // Pg.a
    public final Object deserialize(Sg.b bVar) {
        return Boolean.valueOf(bVar.g());
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return b;
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, Object obj) {
        cVar.c(((Boolean) obj).booleanValue());
    }
}
