package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import m.C2938j;
import n.C2991a;
import p.AbstractC3123a;
import p.C3124b;

/* JADX INFO: loaded from: classes.dex */
public final class q extends AbstractC3065a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final u.b f27042o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final String f27043p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f27044q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final C3124b f27045r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    @Nullable
    public p.o f27046s;

    /* JADX WARN: Illegal instructions before constructor call */
    public q(C2938j c2938j, u.b bVar, t.q qVar) {
        int iOrdinal = qVar.f28431g.ordinal();
        Paint.Cap cap = iOrdinal != 0 ? iOrdinal != 1 ? Paint.Cap.SQUARE : Paint.Cap.ROUND : Paint.Cap.BUTT;
        int iOrdinal2 = qVar.f28432h.ordinal();
        super(c2938j, bVar, cap, iOrdinal2 != 0 ? iOrdinal2 != 1 ? iOrdinal2 != 2 ? null : Paint.Join.BEVEL : Paint.Join.ROUND : Paint.Join.MITER, qVar.f28433i, qVar.e, qVar.f28430f, qVar.f28429c, qVar.b);
        this.f27042o = bVar;
        this.f27043p = qVar.f28428a;
        this.f27044q = qVar.f28434j;
        AbstractC3123a<Integer, Integer> abstractC3123aA = qVar.d.a();
        this.f27045r = (C3124b) abstractC3123aA;
        abstractC3123aA.a(this);
        bVar.b(abstractC3123aA);
    }

    @Override // o.AbstractC3065a, o.InterfaceC3068d
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.f27044q) {
            return;
        }
        C3124b c3124b = this.f27045r;
        int iK = c3124b.k(c3124b.b(), c3124b.d());
        C2991a c2991a = this.f26959i;
        c2991a.setColor(iK);
        p.o oVar = this.f27046s;
        if (oVar != null) {
            c2991a.setColorFilter((ColorFilter) oVar.f());
        }
        super.c(canvas, matrix, i10);
    }

    @Override // o.AbstractC3065a, r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        super.g(t10, cVar);
        PointF pointF = m.p.f23965a;
        C3124b c3124b = this.f27045r;
        if (t10 == 2) {
            c3124b.j(cVar);
            return;
        }
        if (t10 == m.p.f23986y) {
            if (cVar == null) {
                this.f27046s = null;
                return;
            }
            p.o oVar = new p.o(null, cVar);
            this.f27046s = oVar;
            oVar.a(this);
            this.f27042o.b(c3124b);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.f27043p;
    }
}
