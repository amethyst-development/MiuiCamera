package w;

import android.graphics.PointF;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import m.C2932d;
import s.C3285b;
import s.C3287d;
import x.AbstractC3610b;
import x.C3611c;
import z.C3731a;

/* JADX INFO: renamed from: w.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3571c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29793a = AbstractC3610b.a.a("a", TtmlNode.TAG_P, "s", "rz", "r", "o", "so", "eo", "sk", com.xiaomi.onetrack.h.d.a.f20300i);
    public static final AbstractC3610b.a b = AbstractC3610b.a.a("k");

    /* JADX DEBUG: Multi-variable search result rejected for r0v16, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v25, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v34, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v43, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v51, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r0v7, resolved type: T */
    /* JADX DEBUG: Multi-variable search result rejected for r10v0, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r10v1, resolved type: java.lang.Object[] */
    /* JADX DEBUG: Multi-variable search result rejected for r10v2, resolved type: java.lang.Object[] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0197  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s.k a(C3611c c3611c, C2932d c2932d) throws IOException {
        s.f fVar;
        C3285b c3285b;
        C3285b c3285b2;
        C3285b c3285b3;
        List list;
        C3285b c3285b4;
        boolean z4 = false;
        Object[] objArr = c3611c.j() == AbstractC3610b.EnumC0443b.f29977c;
        if (objArr != false) {
            c3611c.b();
        }
        C3285b c3285b5 = null;
        C3285b c3285bB = null;
        h2.i iVarA = null;
        s.l lVarB = null;
        s.f fVar2 = null;
        C3285b c3285bB2 = null;
        C3287d c3287dC = null;
        C3285b c3285bB3 = null;
        C3285b c3285bB4 = null;
        while (c3611c.e()) {
            switch (c3611c.l(f29793a)) {
                case 0:
                    c3285b3 = c3285bB;
                    c3611c.b();
                    while (c3611c.e()) {
                        if (c3611c.l(b) != 0) {
                            c3611c.m();
                            c3611c.n();
                        } else {
                            iVarA = C3569a.a(c3611c, c2932d);
                        }
                    }
                    c3611c.d();
                    c3285bB = c3285b3;
                    z4 = false;
                    break;
                case 1:
                    lVarB = C3569a.b(c3611c, c2932d);
                    z4 = false;
                    break;
                case 2:
                    c3285b3 = c3285bB;
                    fVar2 = new s.f(r.a(c3611c, c2932d, 1.0f, C3566A.f29784a));
                    c3285bB = c3285b3;
                    z4 = false;
                    break;
                case 3:
                    c2932d.a("Lottie doesn't support 3D layers.");
                    C3285b c3285bB5 = C3572d.b(c3611c, c2932d, z4);
                    list = (List) c3285bB5.b;
                    if (list.isEmpty()) {
                        c3285b4 = c3285bB5;
                        c3285b3 = c3285bB;
                        if (((C3731a) list.get(z4 ? 1 : 0)).b == 0) {
                            list.set(0, new C3731a(c2932d, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c2932d.f23914l)));
                        }
                    } else {
                        c3285b4 = c3285bB5;
                        c3285b3 = c3285bB;
                        list.add(new C3731a(c2932d, Float.valueOf(0.0f), Float.valueOf(0.0f), null, 0.0f, Float.valueOf(c2932d.f23914l)));
                    }
                    c3285b5 = c3285b4;
                    c3285bB = c3285b3;
                    z4 = false;
                    break;
                case 4:
                    C3285b c3285bB52 = C3572d.b(c3611c, c2932d, z4);
                    list = (List) c3285bB52.b;
                    if (list.isEmpty()) {
                    }
                    c3285b5 = c3285b4;
                    c3285bB = c3285b3;
                    z4 = false;
                    break;
                case 5:
                    c3287dC = C3572d.c(c3611c, c2932d);
                    break;
                case 6:
                    c3285bB3 = C3572d.b(c3611c, c2932d, z4);
                    break;
                case 7:
                    c3285bB4 = C3572d.b(c3611c, c2932d, z4);
                    break;
                case 8:
                    c3285bB2 = C3572d.b(c3611c, c2932d, z4);
                    break;
                case 9:
                    c3285bB = C3572d.b(c3611c, c2932d, z4);
                    break;
                default:
                    c3611c.m();
                    c3611c.n();
                    break;
            }
        }
        C3285b c3285b6 = c3285bB;
        if (objArr != false) {
            c3611c.d();
        }
        h2.i iVar = (iVarA == null || (iVarA.isStatic() && ((PointF) ((C3731a) ((ArrayList) iVarA.f22313a).get(0)).b).equals(0.0f, 0.0f))) ? null : iVarA;
        s.l lVar = (lVarB == null || (!(lVarB instanceof s.h) && lVarB.isStatic() && ((PointF) ((C3731a) lVarB.b().get(0)).b).equals(0.0f, 0.0f))) ? null : lVarB;
        if (c3285b5 == null || (c3285b5.isStatic() && ((Float) ((C3731a) ((List) c3285b5.b).get(0)).b).floatValue() == 0.0f)) {
            c3285b5 = null;
        }
        if (fVar2 == null) {
            fVar = null;
        } else {
            if (fVar2.isStatic()) {
                z.d dVar = (z.d) ((C3731a) ((List) fVar2.b).get(0)).b;
                if (dVar.f30551a != 1.0f || dVar.b != 1.0f) {
                }
            }
            fVar = fVar2;
        }
        if (c3285bB2 == null || (c3285bB2.isStatic() && ((Float) ((C3731a) ((List) c3285bB2.b).get(0)).b).floatValue() == 0.0f)) {
            c3285b = c3285b6;
            c3285b2 = null;
        } else {
            c3285b2 = c3285bB2;
            c3285b = c3285b6;
        }
        return new s.k(iVar, lVar, fVar, c3285b5, c3287dC, c3285bB3, c3285bB4, c3285b2, (c3285b == null || (c3285b.isStatic() && ((Float) ((C3731a) ((List) c3285b.b).get(0)).b).floatValue() == 0.0f)) ? null : c3285b);
    }
}
