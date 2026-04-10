package i0;

import Xe.m;
import d0.C2188a;
import d0.C2189b;
import d0.C2190c;
import d0.f;
import d0.g;
import d0.h;
import d0.j;
import java.util.List;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: i0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2743c extends Wg.b {
    @Override // Wg.b
    public final List k(Object obj) {
        j jVar = (j) obj;
        g gVar = new g(jVar);
        gVar.f20603a = "5";
        C2189b c2189b = new C2189b(jVar);
        c2189b.b = true;
        return m.A(gVar, c2189b, new d0.d(jVar), new d0.e(jVar), new f(jVar), new C2188a(jVar), new C2190c(), new h(jVar));
    }

    @Override // Wg.b
    public final Object l(Class tClass, Object obj) {
        j dataItem = (j) obj;
        l.f(dataItem, "dataItem");
        l.f(tClass, "tClass");
        return tClass.cast(tClass.equals(s4.e.class) ? new s4.e() : null);
    }
}
