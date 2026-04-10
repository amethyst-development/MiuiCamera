package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import m.C2931c;
import m.C2938j;
import n.C2991a;
import p.AbstractC3123a;
import p.C3124b;
import p.C3127e;
import r.C3203e;
import s.C3284a;
import s.C3287d;

/* JADX INFO: renamed from: o.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3070f implements InterfaceC3068d, AbstractC3123a.InterfaceC0375a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f26979a;
    public final C2991a b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u.b f26980c;
    public final String d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final ArrayList f26981f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3124b f26982g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3127e f26983h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    public p.o f26984i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C2938j f26985j;

    public C3070f(C2938j c2938j, u.b bVar, t.n nVar) {
        C3287d c3287d;
        Path path = new Path();
        this.f26979a = path;
        this.b = new C2991a(1);
        this.f26981f = new ArrayList();
        this.f26980c = bVar;
        this.d = nVar.f28422c;
        this.e = nVar.f28423f;
        this.f26985j = c2938j;
        C3284a c3284a = nVar.d;
        if (c3284a == null || (c3287d = nVar.e) == null) {
            this.f26982g = null;
            this.f26983h = null;
            return;
        }
        path.setFillType(nVar.b);
        AbstractC3123a<Integer, Integer> abstractC3123aA = c3284a.a();
        this.f26982g = (C3124b) abstractC3123aA;
        abstractC3123aA.a(this);
        bVar.b(abstractC3123aA);
        AbstractC3123a<Integer, Integer> abstractC3123aA2 = c3287d.a();
        this.f26983h = (C3127e) abstractC3123aA2;
        abstractC3123aA2.a(this);
        bVar.b(abstractC3123aA2);
    }

    @Override // o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Path path = this.f26979a;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f26981f;
            if (i10 >= arrayList.size()) {
                path.computeBounds(rectF, false);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                return;
            } else {
                path.addPath(((l) arrayList.get(i10)).getPath(), matrix);
                i10++;
            }
        }
    }

    @Override // o.InterfaceC3068d
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        if (this.e) {
            return;
        }
        C3124b c3124b = this.f26982g;
        int iK = c3124b.k(c3124b.b(), c3124b.d());
        C2991a c2991a = this.b;
        c2991a.setColor(iK);
        PointF pointF = y.f.f30219a;
        int i11 = 0;
        c2991a.setAlpha(Math.max(0, Math.min(255, (int) ((((i10 / 255.0f) * this.f26983h.f().intValue()) / 100.0f) * 255.0f))));
        p.o oVar = this.f26984i;
        if (oVar != null) {
            c2991a.setColorFilter((ColorFilter) oVar.f());
        }
        Path path = this.f26979a;
        path.reset();
        while (true) {
            ArrayList arrayList = this.f26981f;
            if (i11 >= arrayList.size()) {
                canvas.drawPath(path, c2991a);
                C2931c.a();
                return;
            } else {
                path.addPath(((l) arrayList.get(i11)).getPath(), matrix);
                i11++;
            }
        }
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f26985j.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        for (int i10 = 0; i10 < list2.size(); i10++) {
            InterfaceC3066b interfaceC3066b = list2.get(i10);
            if (interfaceC3066b instanceof l) {
                this.f26981f.add((l) interfaceC3066b);
            }
        }
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        y.f.e(c3203e, i10, arrayList, c3203e2, this);
    }

    @Override // r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        PointF pointF = m.p.f23965a;
        if (t10 == 1) {
            this.f26982g.j(cVar);
            return;
        }
        if (t10 == 4) {
            this.f26983h.j(cVar);
            return;
        }
        if (t10 == m.p.f23986y) {
            if (cVar == null) {
                this.f26984i = null;
                return;
            }
            p.o oVar = new p.o(null, cVar);
            this.f26984i = oVar;
            oVar.a(this);
            this.f26980c.b(this.f26984i);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.d;
    }
}
