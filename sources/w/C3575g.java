package w;

import A.C0644w3;
import android.graphics.Path;
import androidx.annotation.Nullable;
import java.io.IOException;
import java.util.ArrayList;
import m.C2932d;
import s.C3284a;
import s.C3285b;
import s.C3286c;
import s.C3287d;
import s.C3288e;
import t.C3358a;
import t.InterfaceC3359b;
import t.h;
import t.q;
import t.r;
import x.AbstractC3610b;
import x.C3611c;
import y.C3648c;

/* JADX INFO: renamed from: w.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3575g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29796a = AbstractC3610b.a.a("ty", "d");

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x06b4 A[LOOP:1: B:390:0x06ae->B:392:0x06b4, LOOP_END] */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static InterfaceC3359b a(C3611c c3611c, C2932d c2932d) throws IOException {
        String strI;
        t.f fVar;
        t.f fVar2;
        InterfaceC3359b oVar;
        int i10;
        C3285b c3285bB;
        r.a aVar;
        String strI2 = null;
        InterfaceC3359b c3358a = null;
        String strI3 = null;
        String strI4 = null;
        boolean zF = false;
        int iH = 0;
        boolean zF2 = false;
        c3611c.b();
        int iH2 = 2;
        while (true) {
            if (!c3611c.e()) {
                strI = null;
                break;
            }
            int iL = c3611c.l(f29796a);
            if (iL == 0) {
                strI = c3611c.i();
                break;
            }
            if (iL != 1) {
                c3611c.m();
                c3611c.n();
            } else {
                iH2 = c3611c.h();
            }
        }
        if (strI == null) {
            return null;
        }
        fVar = t.f.b;
        fVar2 = t.f.f28397a;
        switch (strI) {
            case "el":
                AbstractC3610b.a aVar2 = C3573e.f29794a;
                boolean z4 = iH2 == 3;
                String strI5 = null;
                s.l lVarB = null;
                C3288e c3288eD = null;
                boolean zF3 = false;
                while (c3611c.e()) {
                    int iL2 = c3611c.l(C3573e.f29794a);
                    if (iL2 == 0) {
                        strI5 = c3611c.i();
                    } else if (iL2 == 1) {
                        lVarB = C3569a.b(c3611c, c2932d);
                    } else if (iL2 == 2) {
                        c3288eD = C3572d.d(c3611c, c2932d);
                    } else if (iL2 == 3) {
                        zF3 = c3611c.f();
                    } else if (iL2 != 4) {
                        c3611c.m();
                        c3611c.n();
                    } else {
                        z4 = c3611c.h() == 3;
                    }
                }
                c3358a = new C3358a(strI5, lVarB, c3288eD, z4, zF3);
                while (c3611c.e()) {
                    c3611c.n();
                }
                c3611c.d();
                return c3358a;
            case "fl":
                AbstractC3610b.a aVar3 = C3568C.f29786a;
                String strI6 = null;
                C3284a c3284aA = null;
                C3287d c3287dC = null;
                boolean zF4 = false;
                boolean zF5 = false;
                int iH3 = 1;
                while (c3611c.e()) {
                    int iL3 = c3611c.l(C3568C.f29786a);
                    if (iL3 == 0) {
                        strI6 = c3611c.i();
                    } else if (iL3 == 1) {
                        c3284aA = C3572d.a(c3611c, c2932d);
                    } else if (iL3 == 2) {
                        c3287dC = C3572d.c(c3611c, c2932d);
                    } else if (iL3 == 3) {
                        zF4 = c3611c.f();
                    } else if (iL3 == 4) {
                        iH3 = c3611c.h();
                    } else if (iL3 != 5) {
                        c3611c.m();
                        c3611c.n();
                    } else {
                        zF5 = c3611c.f();
                    }
                }
                c3358a = new t.n(strI6, zF4, iH3 == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD, c3284aA, c3287dC, zF5);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "gf":
                AbstractC3610b.a aVar4 = m.f29802a;
                Path.FillType fillType = Path.FillType.WINDING;
                String strI7 = null;
                t.f fVar3 = null;
                C3286c c3286c = null;
                C3287d c3287dC2 = null;
                C3288e c3288eD2 = null;
                C3288e c3288eD3 = null;
                boolean zF6 = false;
                while (c3611c.e()) {
                    switch (c3611c.l(m.f29802a)) {
                        case 0:
                            strI7 = c3611c.i();
                            break;
                        case 1:
                            c3611c.b();
                            int iH4 = -1;
                            while (c3611c.e()) {
                                int iL4 = c3611c.l(m.b);
                                if (iL4 == 0) {
                                    iH4 = c3611c.h();
                                } else if (iL4 != 1) {
                                    c3611c.m();
                                    c3611c.n();
                                } else {
                                    l lVar = new l();
                                    lVar.f29801a = iH4;
                                    c3286c = new C3286c(r.a(c3611c, c2932d, 1.0f, lVar));
                                }
                            }
                            c3611c.d();
                            break;
                        case 2:
                            c3287dC2 = C3572d.c(c3611c, c2932d);
                            break;
                        case 3:
                            fVar3 = c3611c.h() != 1 ? fVar : fVar2;
                            break;
                        case 4:
                            c3288eD2 = C3572d.d(c3611c, c2932d);
                            break;
                        case 5:
                            c3288eD3 = C3572d.d(c3611c, c2932d);
                            break;
                        case 6:
                            fillType = c3611c.h() == 1 ? Path.FillType.WINDING : Path.FillType.EVEN_ODD;
                            break;
                        case 7:
                            zF6 = c3611c.f();
                            break;
                        default:
                            c3611c.m();
                            c3611c.n();
                            break;
                    }
                }
                c3358a = new t.d(strI7, fVar3, fillType, c3286c, c3287dC2, c3288eD2, c3288eD3, zF6);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "gr":
                AbstractC3610b.a aVar5 = D.f29787a;
                ArrayList arrayList = new ArrayList();
                while (c3611c.e()) {
                    int iL5 = c3611c.l(D.f29787a);
                    if (iL5 == 0) {
                        strI2 = c3611c.i();
                    } else if (iL5 == 1) {
                        zF = c3611c.f();
                    } else if (iL5 != 2) {
                        c3611c.n();
                    } else {
                        c3611c.a();
                        while (c3611c.e()) {
                            InterfaceC3359b interfaceC3359bA = a(c3611c, c2932d);
                            if (interfaceC3359bA != null) {
                                arrayList.add(interfaceC3359bA);
                            }
                        }
                        c3611c.c();
                    }
                }
                oVar = new t.o(strI2, arrayList, zF);
                c3358a = oVar;
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "gs":
                AbstractC3610b.a aVar6 = n.f29803a;
                ArrayList arrayList2 = new ArrayList();
                String strI8 = null;
                t.f fVar4 = null;
                C3286c c3286c2 = null;
                C3287d c3287dC3 = null;
                C3288e c3288eD4 = null;
                C3288e c3288eD5 = null;
                C3285b c3285bB2 = null;
                q.a aVar7 = null;
                q.b bVar = null;
                C3285b c3285b = null;
                boolean zF7 = false;
                float fG = 0.0f;
                while (c3611c.e()) {
                    switch (c3611c.l(n.f29803a)) {
                        case 0:
                            strI8 = c3611c.i();
                            break;
                        case 1:
                            c3611c.b();
                            int iH5 = -1;
                            while (c3611c.e()) {
                                int iL6 = c3611c.l(n.b);
                                if (iL6 == 0) {
                                    iH5 = c3611c.h();
                                } else if (iL6 != 1) {
                                    c3611c.m();
                                    c3611c.n();
                                } else {
                                    l lVar2 = new l();
                                    lVar2.f29801a = iH5;
                                    c3286c2 = new C3286c(r.a(c3611c, c2932d, 1.0f, lVar2));
                                }
                            }
                            c3611c.d();
                            break;
                        case 2:
                            c3287dC3 = C3572d.c(c3611c, c2932d);
                            break;
                        case 3:
                            fVar4 = c3611c.h() != 1 ? fVar : fVar2;
                            break;
                        case 4:
                            c3288eD4 = C3572d.d(c3611c, c2932d);
                            break;
                        case 5:
                            c3288eD5 = C3572d.d(c3611c, c2932d);
                            break;
                        case 6:
                            c3285bB2 = C3572d.b(c3611c, c2932d, true);
                            break;
                        case 7:
                            aVar7 = q.a.values()[c3611c.h() - 1];
                            break;
                        case 8:
                            bVar = q.b.values()[c3611c.h() - 1];
                            break;
                        case 9:
                            fG = (float) c3611c.g();
                            break;
                        case 10:
                            zF7 = c3611c.f();
                            break;
                        case 11:
                            c3611c.a();
                            while (c3611c.e()) {
                                c3611c.b();
                                String strI9 = null;
                                C3285b c3285bB3 = null;
                                while (c3611c.e()) {
                                    int iL7 = c3611c.l(n.f29804c);
                                    if (iL7 == 0) {
                                        strI9 = c3611c.i();
                                    } else if (iL7 != 1) {
                                        c3611c.m();
                                        c3611c.n();
                                    } else {
                                        c3285bB3 = C3572d.b(c3611c, c2932d, true);
                                    }
                                }
                                c3611c.d();
                                if (strI9.equals("o")) {
                                    c3285b = c3285bB3;
                                } else if (strI9.equals("d") || strI9.equals("g")) {
                                    c2932d.getClass();
                                    arrayList2.add(c3285bB3);
                                }
                            }
                            c3611c.c();
                            if (arrayList2.size() == 1) {
                                arrayList2.add(arrayList2.get(0));
                            }
                            break;
                        default:
                            c3611c.m();
                            c3611c.n();
                            break;
                    }
                }
                c3358a = new t.e(strI8, fVar4, c3286c2, c3287dC3, c3288eD4, c3288eD5, c3285bB2, aVar7, bVar, fG, arrayList2, c3285b, zF7);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "mm":
                AbstractC3610b.a aVar8 = u.f29814a;
                h.a aVar9 = null;
                while (c3611c.e()) {
                    int iL8 = c3611c.l(u.f29814a);
                    if (iL8 == 0) {
                        strI4 = c3611c.i();
                    } else if (iL8 == 1) {
                        int iH6 = c3611c.h();
                        h.a aVar10 = h.a.f28404a;
                        if (iH6 != 1) {
                            if (iH6 == 2) {
                                aVar9 = h.a.b;
                            } else if (iH6 == 3) {
                                aVar9 = h.a.f28405c;
                            } else if (iH6 == 4) {
                                aVar9 = h.a.d;
                            } else if (iH6 == 5) {
                                aVar9 = h.a.e;
                            }
                        }
                        aVar9 = aVar10;
                    } else if (iL8 != 2) {
                        c3611c.m();
                        c3611c.n();
                    } else {
                        zF2 = c3611c.f();
                    }
                }
                t.h hVar = new t.h(strI4, aVar9, zF2);
                c2932d.a("Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove().");
                c3358a = hVar;
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "rc":
                AbstractC3610b.a aVar11 = y.f29818a;
                String strI10 = null;
                s.l lVarB2 = null;
                C3288e c3288eD6 = null;
                C3285b c3285bB4 = null;
                boolean zF8 = false;
                while (c3611c.e()) {
                    int iL9 = c3611c.l(y.f29818a);
                    if (iL9 == 0) {
                        strI10 = c3611c.i();
                    } else if (iL9 == 1) {
                        lVarB2 = C3569a.b(c3611c, c2932d);
                    } else if (iL9 == 2) {
                        c3288eD6 = C3572d.d(c3611c, c2932d);
                    } else if (iL9 == 3) {
                        c3285bB4 = C3572d.b(c3611c, c2932d, true);
                    } else if (iL9 != 4) {
                        c3611c.n();
                    } else {
                        zF8 = c3611c.f();
                    }
                }
                c3358a = new t.k(strI10, lVarB2, c3288eD6, c3285bB4, zF8);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "rp":
                AbstractC3610b.a aVar12 = z.f29819a;
                String strI11 = null;
                C3285b c3285bB5 = null;
                C3285b c3285bB6 = null;
                s.k kVarA = null;
                boolean zF9 = false;
                while (c3611c.e()) {
                    int iL10 = c3611c.l(z.f29819a);
                    if (iL10 == 0) {
                        strI11 = c3611c.i();
                    } else if (iL10 == 1) {
                        c3285bB5 = C3572d.b(c3611c, c2932d, false);
                    } else if (iL10 == 2) {
                        c3285bB6 = C3572d.b(c3611c, c2932d, false);
                    } else if (iL10 == 3) {
                        kVarA = C3571c.a(c3611c, c2932d);
                    } else if (iL10 != 4) {
                        c3611c.n();
                    } else {
                        zF9 = c3611c.f();
                    }
                }
                c3358a = new t.l(strI11, c3285bB5, c3285bB6, kVarA, zF9);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "sh":
                AbstractC3610b.a aVar13 = E.f29788a;
                s.g gVar = null;
                boolean zF10 = false;
                while (c3611c.e()) {
                    int iL11 = c3611c.l(E.f29788a);
                    if (iL11 == 0) {
                        strI3 = c3611c.i();
                    } else if (iL11 == 1) {
                        iH = c3611c.h();
                    } else if (iL11 == 2) {
                        gVar = new s.g(r.a(c3611c, c2932d, y.g.c(), C3567B.f29785a));
                    } else if (iL11 != 3) {
                        c3611c.n();
                    } else {
                        zF10 = c3611c.f();
                    }
                }
                oVar = new t.p(strI3, iH, gVar, zF10);
                c3358a = oVar;
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "sr":
                AbstractC3610b.a aVar14 = x.f29817a;
                String strI12 = null;
                C3285b c3285bB7 = null;
                s.l lVarB3 = null;
                C3285b c3285bB8 = null;
                C3285b c3285bB9 = null;
                C3285b c3285bB10 = null;
                C3285b c3285bB11 = null;
                C3285b c3285bB12 = null;
                int i11 = 0;
                boolean zF11 = false;
                while (c3611c.e()) {
                    switch (c3611c.l(x.f29817a)) {
                        case 0:
                            strI12 = c3611c.i();
                            break;
                        case 1:
                            int iH7 = c3611c.h();
                            int[] iArrB = t.i.b(2);
                            int length = iArrB.length;
                            int i12 = 0;
                            while (true) {
                                if (i12 >= length) {
                                    i11 = 0;
                                } else {
                                    int i13 = iArrB[i12];
                                    if (i13 == 1) {
                                        i10 = 1;
                                    } else {
                                        if (i13 != 2) {
                                            throw null;
                                        }
                                        i10 = 2;
                                    }
                                    if (i10 == iH7) {
                                        i11 = i13;
                                    } else {
                                        i12++;
                                    }
                                }
                                break;
                            }
                            break;
                        case 2:
                            c3285bB7 = C3572d.b(c3611c, c2932d, false);
                            break;
                        case 3:
                            lVarB3 = C3569a.b(c3611c, c2932d);
                            break;
                        case 4:
                            c3285bB8 = C3572d.b(c3611c, c2932d, false);
                            break;
                        case 5:
                            c3285bB10 = C3572d.b(c3611c, c2932d, true);
                            break;
                        case 6:
                            c3285bB12 = C3572d.b(c3611c, c2932d, false);
                            break;
                        case 7:
                            c3285bB9 = C3572d.b(c3611c, c2932d, true);
                            break;
                        case 8:
                            c3285bB11 = C3572d.b(c3611c, c2932d, false);
                            break;
                        case 9:
                            zF11 = c3611c.f();
                            break;
                        default:
                            c3611c.m();
                            c3611c.n();
                            break;
                    }
                }
                c3358a = new t.j(strI12, i11, c3285bB7, lVarB3, c3285bB8, c3285bB9, c3285bB10, c3285bB11, c3285bB12, zF11);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "st":
                AbstractC3610b.a aVar15 = F.f29789a;
                ArrayList arrayList3 = new ArrayList();
                String strI13 = null;
                C3285b c3285b2 = null;
                C3284a c3284aA2 = null;
                C3287d c3287dC4 = null;
                C3285b c3285bB13 = null;
                q.a aVar16 = null;
                q.b bVar2 = null;
                boolean zF12 = false;
                float fG2 = 0.0f;
                while (c3611c.e()) {
                    switch (c3611c.l(F.f29789a)) {
                        case 0:
                            strI13 = c3611c.i();
                            break;
                        case 1:
                            c3284aA2 = C3572d.a(c3611c, c2932d);
                            break;
                        case 2:
                            c3285bB13 = C3572d.b(c3611c, c2932d, true);
                            break;
                        case 3:
                            c3287dC4 = C3572d.c(c3611c, c2932d);
                            break;
                        case 4:
                            aVar16 = q.a.values()[c3611c.h() - 1];
                            break;
                        case 5:
                            bVar2 = q.b.values()[c3611c.h() - 1];
                            break;
                        case 6:
                            fG2 = (float) c3611c.g();
                            break;
                        case 7:
                            zF12 = c3611c.f();
                            break;
                        case 8:
                            c3611c.a();
                            while (c3611c.e()) {
                                c3611c.b();
                                String strI14 = null;
                                c3285bB = null;
                                while (c3611c.e()) {
                                    int iL12 = c3611c.l(F.b);
                                    if (iL12 == 0) {
                                        strI14 = c3611c.i();
                                    } else if (iL12 != 1) {
                                        c3611c.m();
                                        c3611c.n();
                                    } else {
                                        c3285bB = C3572d.b(c3611c, c2932d, true);
                                    }
                                }
                                c3611c.d();
                                strI14.getClass();
                                switch (strI14) {
                                    case "d":
                                    case "g":
                                        c2932d.getClass();
                                        arrayList3.add(c3285bB);
                                        break;
                                    case "o":
                                        c3285b2 = c3285bB;
                                        break;
                                }
                            }
                            c3611c.c();
                            if (arrayList3.size() == 1) {
                                arrayList3.add(arrayList3.get(0));
                            }
                            break;
                        default:
                            c3611c.n();
                            break;
                    }
                }
                c3358a = new t.q(strI13, c3285b2, arrayList3, c3284aA2, c3287dC4, c3285bB13, aVar16, bVar2, fG2, zF12);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "tm":
                AbstractC3610b.a aVar17 = G.f29790a;
                String strI15 = null;
                r.a aVar18 = null;
                C3285b c3285bB14 = null;
                C3285b c3285bB15 = null;
                C3285b c3285bB16 = null;
                boolean zF13 = false;
                while (c3611c.e()) {
                    int iL13 = c3611c.l(G.f29790a);
                    if (iL13 == 0) {
                        c3285bB14 = C3572d.b(c3611c, c2932d, false);
                    } else if (iL13 == 1) {
                        c3285bB15 = C3572d.b(c3611c, c2932d, false);
                    } else if (iL13 == 2) {
                        c3285bB16 = C3572d.b(c3611c, c2932d, false);
                    } else if (iL13 == 3) {
                        strI15 = c3611c.i();
                    } else if (iL13 == 4) {
                        int iH8 = c3611c.h();
                        if (iH8 == 1) {
                            aVar = r.a.f28439a;
                        } else {
                            if (iH8 != 2) {
                                throw new IllegalArgumentException(C0644w3.i("Unknown trim path type ", iH8));
                            }
                            aVar = r.a.b;
                        }
                        aVar18 = aVar;
                    } else if (iL13 != 5) {
                        c3611c.n();
                    } else {
                        zF13 = c3611c.f();
                    }
                }
                c3358a = new t.r(strI15, aVar18, c3285bB14, c3285bB15, c3285bB16, zF13);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            case "tr":
                c3358a = C3571c.a(c3611c, c2932d);
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
            default:
                C3648c.b("Unknown shape type ".concat(strI));
                while (c3611c.e()) {
                }
                c3611c.d();
                return c3358a;
        }
    }
}
