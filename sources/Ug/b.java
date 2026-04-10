package Ug;

import Vg.g;
import Vg.o;
import Vg.p;
import Vg.r;
import Vg.s;
import Vg.u;
import Xe.C1128h;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    public static final a d = new a(new d(), Wg.c.f9934a);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final d f8817a;
    public final Wg.a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final g f8818c = new g();

    public static final class a extends b {
    }

    public b(d dVar, Wg.a aVar) {
        this.f8817a = dVar;
        this.b = aVar;
    }

    public final Object a(Pg.a deserializer, String source) {
        l.f(deserializer, "deserializer");
        l.f(this, "json");
        l.f(source, "source");
        r rVar = !this.f8817a.f8830o ? new r(source) : new s(source);
        Object objF = new p(this, u.f9452c, rVar, deserializer.getDescriptor()).f(deserializer);
        if (rVar.e() == 10) {
            return objF;
        }
        r.m(rVar, "Expected EOF after parsing, but had " + rVar.e.charAt(rVar.f9449a - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final String b(Pg.a serializer, Object obj) {
        char[] cArr;
        l.f(serializer, "serializer");
        o oVar = new o();
        Vg.b bVar = Vg.b.f9427c;
        synchronized (bVar) {
            C1128h<char[]> c1128h = bVar.f9428a;
            cArr = null;
            char[] cArrRemoveLast = c1128h.isEmpty() ? null : c1128h.removeLast();
            if (cArrRemoveLast != null) {
                bVar.b -= cArrRemoveLast.length;
                cArr = cArrRemoveLast;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        oVar.f9439a = cArr;
        try {
            Ag.c.n(this, oVar, serializer, obj);
            return oVar.toString();
        } finally {
            oVar.b();
        }
    }
}
