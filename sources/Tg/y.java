package Tg;

import Rg.c;

/* JADX INFO: loaded from: classes6.dex */
public final class y implements Pg.a<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final y f8714a = new y();
    public static final v b = new v("kotlin.String", c.e.f8284a);

    @Override // Pg.a
    public final Object deserialize(Sg.b bVar) {
        return bVar.d();
    }

    @Override // Pg.a
    public final Rg.d getDescriptor() {
        return b;
    }

    @Override // Pg.a
    public final void serialize(Sg.c cVar, Object obj) {
        String value = (String) obj;
        kotlin.jvm.internal.l.f(value, "value");
        cVar.i(value);
    }
}
