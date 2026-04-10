package ze;

import Ae.a;
import P9.B;
import We.h;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.l;
import ve.C3508a;
import ve.d;
import ve.f;
import ve.i;
import ve.j;
import ve.p;
import ye.EnumC3723a;

/* JADX INFO: renamed from: ze.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3786a extends C3508a {

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final int f30779u = Color.parseColor("#33000000");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final float f30780m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final f f30781n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final i f30782o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final i f30783p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final i f30784q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C3508a f30785r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final d f30786s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final boolean f30787t;

    public C3786a(float f10, p pVar, p pVar2, p pVar3, p pVar4, Drawable drawable, Drawable drawable2, EnumC3723a enumC3723a, boolean z4) {
        f fVar;
        C3508a c3508a;
        super(0);
        this.f30780m = f10;
        boolean z7 = enumC3723a == EnumC3723a.f30415c;
        this.f30787t = z7;
        if (pVar == null || drawable2 == null) {
            fVar = null;
        } else {
            fVar = new f(0, "");
            String str = pVar.f29427a;
            double d = Ae.b.c(str) ? 387.20000000000005d : Ae.b.d(str) ? 488.40000000000003d : 148.72d;
            double d10 = enumC3723a == EnumC3723a.b ? 0.85d : 1.0d;
            double d11 = f10;
            fVar.o(C3508a.l(new d(drawable2), B.l(d * d10 * d11), B.l(d10 * 35.2d * d11), 16, 0, 0, 24));
            if (!Ae.b.c(str) && !Ae.b.d(str)) {
                Paint paint = pVar.b;
                fVar.o(new i(" ", paint));
                fVar.o(C3508a.l(new j(str, paint), 0, 0, 16, 0, 0, 27));
            }
        }
        this.f30781n = fVar;
        i iVar = (z7 || pVar2 == null) ? null : new i(pVar2.f29427a, pVar2.b);
        this.f30782o = iVar;
        this.f30783p = ((z7 || pVar4 != null) && pVar3 != null) ? new i(pVar3.f29427a, pVar3.b) : null;
        this.f30784q = (z7 || pVar4 == null) ? (z7 || pVar3 == null) ? null : new i(pVar3.f29427a, pVar3.b) : new i(pVar4.f29427a, pVar4.b);
        if (z7 || iVar == null || drawable == null) {
            c3508a = null;
        } else {
            c3508a = new C3508a(0);
            int iE = f30779u;
            if (!z4) {
                if (z4) {
                    throw new h();
                }
                int i10 = Ae.a.f918a;
                iE = a.C0002a.e(iE);
            }
            c3508a.m(iE);
        }
        this.f30785r = c3508a;
        this.f30786s = (z7 || drawable == null) ? null : new d(drawable);
    }

    public static void o(Pe.a aVar, C3508a c3508a) {
        if (c3508a == null) {
            return;
        }
        int iSave = ((Canvas) aVar.f7934a).save();
        aVar.l(c3508a.e, c3508a.f29378f);
        aVar.b(c3508a.f29379g, c3508a.f29380h);
        c3508a.b(aVar, "");
        c3508a.a(aVar, "");
        aVar.j(iSave);
    }

    @Override // ve.C3508a
    public final void a(Pe.a aVar, String requestLayerGroup) {
        l.f(requestLayerGroup, "requestLayerGroup");
        if (h(requestLayerGroup)) {
            o(aVar, this.f30781n);
            o(aVar, this.f30782o);
            o(aVar, this.f30783p);
            o(aVar, this.f30784q);
            o(aVar, this.f30785r);
            o(aVar, this.f30786s);
        }
    }

    @Override // ve.C3508a
    public final void g(int i10, int i11) {
        int iHeight;
        i iVar = this.f30784q;
        i iVar2 = this.f30783p;
        boolean z4 = iVar2 == null && iVar == null;
        f fVar = this.f30781n;
        if (fVar != null) {
            fVar.i(i10, i11);
        }
        i iVar3 = this.f30782o;
        if (iVar3 != null) {
            iVar3.i(i10, i11);
        }
        if (iVar2 != null) {
            iVar2.i(i10, i11);
        }
        if (iVar != null) {
            iVar.i(i10, i11);
        }
        if ((iVar2 == null || (iHeight = iVar2.f29380h) == 0) && (iVar == null || (iHeight = iVar.f29380h) == 0)) {
            if (iVar2 != null && iVar2.f29380h == 0) {
                Rect rect = new Rect();
                iVar2.f29409n.getTextBounds("ISWN", 0, 4, rect);
                iHeight = rect.height();
            } else if (iVar == null || iVar.f29380h != 0) {
                iHeight = 0;
            } else {
                Rect rect2 = new Rect();
                iVar.f29409n.getTextBounds("ISWN", 0, 4, rect2);
                iHeight = rect2.height();
            }
        }
        int i12 = fVar != null ? fVar.f29380h : 0;
        float f10 = this.f30780m;
        int i13 = i12 + iHeight + ((int) (17 * f10));
        boolean z7 = this.f30787t;
        if (fVar != null) {
            fVar.e = z7 ? (i10 - fVar.f29379g) / 2 : (int) (50 * f10);
            fVar.f29378f = z4 ? (i11 - fVar.f29380h) / 2 : (i11 - i13) / 2;
        }
        float f11 = 22 * f10;
        int i14 = (iVar3 != null ? iVar3.f29380h : 0) + (iVar != null ? iVar.f29380h : 0) + ((int) f11);
        if (iVar3 != null) {
            iVar3.e = (int) ((i10 - (50 * f10)) - iVar3.f29379g);
            iVar3.f29378f = iVar == null ? (i11 - iVar3.f29380h) / 2 : (i11 - i14) / 2;
        }
        if (iVar2 != null) {
            iVar2.e = z7 ? (i10 - iVar2.f29379g) / 2 : fVar != null ? fVar.e : 0;
            iVar2.f29378f = (i11 - ((i11 - i13) / 2)) - iVar2.f29380h;
        }
        if (iVar != null) {
            iVar.e = iVar3 != null ? iVar3.e : 0;
            iVar.f29378f = (i11 - ((i11 - i14) / 2)) - iVar.f29380h;
        }
        C3508a c3508a = this.f30785r;
        if (c3508a != null) {
            c3508a.f29379g = (int) Math.max(2 * f10, 1.0f);
            c3508a.e = (int) ((iVar3 != null ? iVar3.e : 0) - f11);
            int i15 = (int) ((z4 ? 44 : 52) * f10);
            c3508a.f29378f = i15;
            c3508a.f29380h = (i11 - i15) - i15;
        }
        d dVar = this.f30786s;
        if (dVar != null) {
            int iM = z4 ? B.m(58 * f10) : B.m(64 * f10);
            dVar.f29379g = iM;
            dVar.f29380h = iM;
            dVar.e = ((c3508a != null ? c3508a.e : 0) - B.m(f11)) - dVar.f29379g;
            dVar.f29378f = z4 ? androidx.appcompat.widget.a.b(i11, dVar.f29380h, 2, 1) : (i11 - dVar.f29380h) / 2;
        }
        if (fVar != null) {
            fVar.g(i10, i11);
        }
    }
}
