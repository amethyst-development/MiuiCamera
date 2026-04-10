package Ib;

import java.util.LinkedHashMap;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final LinkedHashMap f3745a = new LinkedHashMap();

    static {
        new LinkedHashMap();
    }

    public static void a(g gVar, b bVar) {
        f fVar;
        if (bVar == null) {
            return;
        }
        for (c cVar = bVar.f3740a; cVar != null; cVar = (c) cVar.f3741a) {
            f fVar2 = (f) cVar.b;
            Class clsC = fVar2 != null ? fVar2.c() : null;
            if (l.a(clsC, d.class)) {
                f fVar3 = (f) cVar.b;
                fVar = fVar3 != null ? fVar3 : null;
                if (fVar != null) {
                    fVar.b(new d(), gVar);
                }
            } else {
                Object obj = gVar.b.get(clsC);
                if (obj != null && l.a(clsC, obj.getClass())) {
                    f fVar4 = (f) cVar.b;
                    fVar = fVar4 != null ? fVar4 : null;
                    if (fVar != null) {
                        fVar.b(obj, gVar);
                    }
                }
            }
        }
    }
}
