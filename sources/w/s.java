package w;

import android.graphics.Color;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.ArrayList;
import m.C2932d;
import s.C3284a;
import s.C3285b;
import s.C3287d;
import t.InterfaceC3359b;
import t.g;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import u.e;
import x.AbstractC3610b;
import x.C3611c;
import y.C3648c;
import z.C3731a;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC3610b.a f29810a = AbstractC3610b.a.a("nm", "ind", "refId", "ty", "parent", "sw", "sh", "sc", "ks", TtmlNode.TAG_TT, "masksProperties", "shapes", "t", "ef", "sr", "st", "w", "h", IjkMediaPlayer.OnNativeInvokeListener.ARG_IP, "op", "tm", "cl", "hd");
    public static final AbstractC3610b.a b = AbstractC3610b.a.a("d", "a");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AbstractC3610b.a f29811c = AbstractC3610b.a.a("nm");

    /* JADX DEBUG: Failed to insert an additional move for type inference into block B:211:0x02c6 */
    /* JADX DEBUG: Multi-variable search result rejected for r11v16, resolved type: s.g */
    /* JADX DEBUG: Multi-variable search result rejected for r11v17, resolved type: s.g */
    /* JADX DEBUG: Multi-variable search result rejected for r11v6, resolved type: s.g */
    /* JADX DEBUG: Multi-variable search result rejected for r11v8, resolved type: s.g */
    /* JADX DEBUG: Multi-variable search result rejected for r15v28, resolved type: s.d */
    /* JADX DEBUG: Multi-variable search result rejected for r15v5, resolved type: s.d */
    /* JADX DEBUG: Multi-variable search result rejected for r15v6, resolved type: s.d */
    /* JADX DEBUG: Multi-variable search result rejected for r15v7, resolved type: s.d */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0210  */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static u.e a(C3611c c3611c, C2932d c2932d) throws IOException {
        long j10;
        String strT;
        g.a aVar;
        long j11;
        int i10 = 3;
        int i11 = 2;
        e.b bVar = e.b.f28645a;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        c3611c.b();
        char c6 = Ascii.MIN;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(0.0f);
        String strI = "UNSET";
        long jH = 0;
        boolean z4 = false;
        int iC = 0;
        int iC2 = 0;
        int color = 0;
        int iC3 = 0;
        int iC4 = 0;
        boolean zF = false;
        e.b bVar2 = bVar;
        float fG = 1.0f;
        float fG2 = 0.0f;
        float fG3 = 0.0f;
        float fG4 = 0.0f;
        long jH2 = -1;
        e.a aVar2 = null;
        String strI2 = null;
        s.k kVarA = null;
        s.i iVar = null;
        s.j jVar = null;
        C3285b c3285bB = null;
        String strI3 = null;
        while (c3611c.e()) {
            switch (c3611c.l(f29810a)) {
                case 0:
                    strI = c3611c.i();
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 1:
                    jH = c3611c.h();
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 2:
                    strI2 = c3611c.i();
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 3:
                    j10 = jH;
                    int iH = c3611c.h();
                    aVar2 = iH < 6 ? e.a.values()[iH] : e.a.f28644c;
                    jH = j10;
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 4:
                    jH2 = c3611c.h();
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 5:
                    iC = (int) (y.g.c() * c3611c.h());
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 6:
                    iC2 = (int) (y.g.c() * c3611c.h());
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 7:
                    color = Color.parseColor(c3611c.i());
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 8:
                    kVarA = C3571c.a(c3611c, c2932d);
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 9:
                    j10 = jH;
                    bVar2 = e.b.values()[c3611c.h()];
                    c2932d.f23916n++;
                    jH = j10;
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 10:
                    j10 = jH;
                    g.a aVar3 = null;
                    c3611c.a();
                    while (c3611c.e()) {
                        c3611c.b();
                        g.a aVar4 = aVar3;
                        g.a aVar5 = aVar4;
                        C3287d c3287dC = aVar5;
                        boolean zF2 = false;
                        s.g gVar = aVar5;
                        while (c3611c.e()) {
                            strT = c3611c.t();
                            strT.getClass();
                            switch (strT) {
                                case "o":
                                    c3287dC = C3572d.c(c3611c, c2932d);
                                    break;
                                case "pt":
                                    gVar = new s.g(r.a(c3611c, c2932d, y.g.c(), C3567B.f29785a));
                                    break;
                                case "inv":
                                    zF2 = c3611c.f();
                                    break;
                                case "mode":
                                    String strI4 = c3611c.i();
                                    strI4.getClass();
                                    aVar = g.a.f28401a;
                                    switch (strI4) {
                                        case "a":
                                            break;
                                        case "i":
                                            c2932d.a("Animation contains intersect masks. They are not supported but will be treated like add masks.");
                                            aVar = g.a.f28402c;
                                            break;
                                        case "n":
                                            aVar = g.a.d;
                                            break;
                                        case "s":
                                            aVar = g.a.b;
                                            break;
                                        default:
                                            C3648c.b("Unknown mask mode " + strT + ". Defaulting to Add.");
                                            break;
                                    }
                                    aVar4 = aVar;
                                    break;
                                default:
                                    c3611c.n();
                                    break;
                            }
                            gVar = gVar;
                            c3287dC = c3287dC;
                        }
                        c3611c.d();
                        arrayList.add(new t.g(aVar4, gVar, c3287dC, zF2));
                        aVar3 = null;
                    }
                    c2932d.f23916n += arrayList.size();
                    c3611c.c();
                    jH = j10;
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 11:
                    j10 = jH;
                    c3611c.a();
                    while (c3611c.e()) {
                        InterfaceC3359b interfaceC3359bA = C3575g.a(c3611c, c2932d);
                        if (interfaceC3359bA != null) {
                            arrayList2.add(interfaceC3359bA);
                        }
                    }
                    c3611c.c();
                    jH = j10;
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 12:
                    long j12 = jH;
                    c3611c.b();
                    while (c3611c.e()) {
                        int iL = c3611c.l(b);
                        if (iL == 0) {
                            iVar = new s.i(r.a(c3611c, c2932d, 1.0f, C3576h.f29797a));
                            c6 = 0;
                        } else if (iL != 1) {
                            c3611c.m();
                            c3611c.n();
                        } else {
                            c3611c.a();
                            if (c3611c.e()) {
                                AbstractC3610b.a aVar6 = C3570b.f29792a;
                                c3611c.b();
                                s.j jVar2 = null;
                                while (c3611c.e()) {
                                    if (c3611c.l(C3570b.f29792a) != 0) {
                                        c3611c.m();
                                        c3611c.n();
                                    } else {
                                        c3611c.b();
                                        C3284a c3284aA = null;
                                        C3285b c3285bB2 = null;
                                        C3284a c3284aA2 = null;
                                        C3285b c3285bB3 = null;
                                        while (c3611c.e()) {
                                            int iL2 = c3611c.l(C3570b.b);
                                            if (iL2 == 0) {
                                                c3284aA = C3572d.a(c3611c, c2932d);
                                            } else if (iL2 == 1) {
                                                c3284aA2 = C3572d.a(c3611c, c2932d);
                                            } else if (iL2 == i11) {
                                                c3285bB3 = C3572d.b(c3611c, c2932d, true);
                                            } else if (iL2 != i10) {
                                                c3611c.m();
                                                c3611c.n();
                                            } else {
                                                c3285bB2 = C3572d.b(c3611c, c2932d, true);
                                            }
                                        }
                                        c3611c.d();
                                        jVar2 = new s.j(c3284aA, c3284aA2, c3285bB3, c3285bB2);
                                    }
                                }
                                c3611c.d();
                                if (jVar2 == null) {
                                    jVar2 = new s.j(null, null, null, null);
                                }
                                jVar = jVar2;
                            }
                            while (c3611c.e()) {
                                c3611c.n();
                            }
                            c3611c.c();
                            c6 = Ascii.MIN;
                        }
                    }
                    c3611c.d();
                    c6 = c6;
                    jH = j12;
                    z4 = false;
                    break;
                case 13:
                    j10 = jH;
                    c3611c.a();
                    ArrayList arrayList3 = new ArrayList();
                    while (c3611c.e()) {
                        c3611c.b();
                        while (c3611c.e()) {
                            if (c3611c.l(f29811c) != 0) {
                                c3611c.m();
                                c3611c.n();
                            } else {
                                arrayList3.add(c3611c.i());
                            }
                        }
                        c3611c.d();
                    }
                    c3611c.c();
                    c2932d.a("Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: " + arrayList3);
                    jH = j10;
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
                case 14:
                    j11 = jH;
                    fG = (float) c3611c.g();
                    jH = j11;
                    break;
                case 15:
                    j11 = jH;
                    fG3 = (float) c3611c.g();
                    jH = j11;
                    break;
                case 16:
                    j11 = jH;
                    iC3 = (int) (y.g.c() * c3611c.h());
                    jH = j11;
                    break;
                case 17:
                    j11 = jH;
                    iC4 = (int) (y.g.c() * c3611c.h());
                    jH = j11;
                    break;
                case 18:
                    j11 = jH;
                    fG2 = (float) c3611c.g();
                    jH = j11;
                    break;
                case 19:
                    j11 = jH;
                    fG4 = (float) c3611c.g();
                    jH = j11;
                    break;
                case 20:
                    c3285bB = C3572d.b(c3611c, c2932d, z4);
                    break;
                case 21:
                    strI3 = c3611c.i();
                    break;
                case 22:
                    zF = c3611c.f();
                    break;
                default:
                    c3611c.m();
                    c3611c.n();
                    j10 = jH;
                    jH = j10;
                    z4 = false;
                    i10 = 3;
                    i11 = 2;
                    c6 = Ascii.MIN;
                    break;
            }
        }
        long j13 = jH;
        c3611c.d();
        float f10 = fG2 / fG;
        float f11 = fG4 / fG;
        ArrayList arrayList4 = new ArrayList();
        if (f10 > 0.0f) {
            arrayList4.add(new C3731a(c2932d, fValueOf2, fValueOf2, null, 0.0f, Float.valueOf(f10)));
        }
        if (f11 <= 0.0f) {
            f11 = c2932d.f23914l;
        }
        arrayList4.add(new C3731a(c2932d, fValueOf, fValueOf, null, f10, Float.valueOf(f11)));
        arrayList4.add(new C3731a(c2932d, fValueOf2, fValueOf2, null, f11, Float.valueOf(Float.MAX_VALUE)));
        if (strI.endsWith(".ai") || "ai".equals(strI3)) {
            c2932d.a("Convert your Illustrator layers to shape layers.");
        }
        return new u.e(arrayList2, c2932d, strI, j13, aVar2, jH2, strI2, arrayList, kVarA, iC, iC2, color, fG, fG3, iC3, iC4, iVar, jVar, arrayList4, bVar2, c3285bB, zF);
    }
}
