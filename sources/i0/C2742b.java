package i0;

import Xe.m;
import Xe.w;
import e0.C2250a;
import e0.f;
import e0.h;
import e0.j;
import e0.p;
import e0.q;
import java.util.List;
import kotlin.jvm.internal.l;
import za.C3767a;

/* JADX INFO: renamed from: i0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2742b extends Wg.b {
    @Override // Wg.b
    public final List k(Object obj) {
        return w.f10168a;
    }

    @Override // Wg.b
    public final Object l(Class tClass, Object obj) {
        Object jVar;
        q dataItem = (q) obj;
        l.f(dataItem, "dataItem");
        l.f(tClass, "tClass");
        if (tClass.equals(p.class)) {
            jVar = new p(dataItem);
        } else if (tClass.equals(e0.b.class)) {
            jVar = new e0.b(dataItem);
        } else if (tClass.equals(h.class)) {
            jVar = new h(dataItem);
        } else if (tClass.equals(e0.c.class)) {
            jVar = new e0.c(dataItem);
        } else if (tClass.equals(e0.d.class)) {
            jVar = new e0.d(dataItem);
        } else if (tClass.equals(C2250a.class)) {
            jVar = new C2250a(dataItem);
        } else if (tClass.equals(e0.e.class)) {
            jVar = new e0.e(dataItem);
        } else if (tClass.equals(f.class)) {
            f fVar = new f(dataItem);
            fVar.f21547c = false;
            jVar = fVar;
        } else {
            jVar = tClass.equals(j.class) ? new j(dataItem) : tClass.equals(C3767a.class) ? new C3767a(dataItem) : null;
        }
        return tClass.cast(jVar);
    }

    @Override // Wg.b
    public final List x(Integer num) {
        return m.A(p.class, e0.b.class, h.class, e0.c.class, e0.d.class, e0.e.class, f.class, j.class, C2250a.class, C3767a.class);
    }
}
