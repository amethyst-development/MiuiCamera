package w;

import java.io.IOException;
import java.util.ArrayList;
import m.C2932d;
import p.C3129g;
import s.C3285b;
import x.AbstractC3610b;
import x.C3611c;
import z.C3731a;

/* JADX INFO: renamed from: w.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3569a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29791a = AbstractC3610b.a.a("k", "x", "y");

    public static h2.i a(C3611c c3611c, C2932d c2932d) throws IOException {
        ArrayList arrayList = new ArrayList();
        if (c3611c.j() == AbstractC3610b.EnumC0443b.f29976a) {
            c3611c.a();
            while (c3611c.e()) {
                arrayList.add(new C3129g(c2932d, q.a(c3611c, c2932d, y.g.c(), v.f29815a, c3611c.j() == AbstractC3610b.EnumC0443b.f29977c)));
            }
            c3611c.c();
            r.b(arrayList);
        } else {
            arrayList.add(new C3731a(p.b(c3611c, y.g.c())));
        }
        h2.i iVar = new h2.i();
        iVar.f22313a = arrayList;
        return iVar;
    }

    public static s.l b(C3611c c3611c, C2932d c2932d) throws IOException {
        c3611c.b();
        h2.i iVarA = null;
        C3285b c3285bB = null;
        boolean z4 = false;
        C3285b c3285bB2 = null;
        while (c3611c.j() != AbstractC3610b.EnumC0443b.d) {
            int iL = c3611c.l(f29791a);
            if (iL != 0) {
                AbstractC3610b.EnumC0443b enumC0443b = AbstractC3610b.EnumC0443b.f29978f;
                if (iL != 1) {
                    if (iL != 2) {
                        c3611c.m();
                        c3611c.n();
                    } else if (c3611c.j() == enumC0443b) {
                        c3611c.n();
                        z4 = true;
                    } else {
                        c3285bB = C3572d.b(c3611c, c2932d, true);
                    }
                } else if (c3611c.j() == enumC0443b) {
                    c3611c.n();
                    z4 = true;
                } else {
                    c3285bB2 = C3572d.b(c3611c, c2932d, true);
                }
            } else {
                iVarA = a(c3611c, c2932d);
            }
        }
        c3611c.d();
        if (z4) {
            c2932d.a("Lottie doesn't support expressions.");
        }
        return iVarA != null ? iVarA : new s.h(c3285bB2, c3285bB);
    }
}
