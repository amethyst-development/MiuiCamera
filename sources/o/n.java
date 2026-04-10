package o;

import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import m.C2938j;
import p.AbstractC3123a;
import p.C3125c;
import r.C3203e;
import t.r;

/* JADX INFO: loaded from: classes.dex */
public final class n implements AbstractC3123a.InterfaceC0375a, j, l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f27026c;
    public final boolean d;
    public final C2938j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final AbstractC3123a<?, PointF> f27027f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p.i f27028g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3125c f27029h;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f27031j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f27025a = new Path();
    public final RectF b = new RectF();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final h2.i f27030i = new h2.i();

    public n(C2938j c2938j, u.b bVar, t.k kVar) {
        this.f27026c = kVar.f28415a;
        this.d = kVar.e;
        this.e = c2938j;
        AbstractC3123a<PointF, PointF> abstractC3123aA = kVar.b.a();
        this.f27027f = abstractC3123aA;
        AbstractC3123a<?, ?> abstractC3123aA2 = kVar.f28416c.a();
        this.f27028g = (p.i) abstractC3123aA2;
        AbstractC3123a<?, ?> abstractC3123aA3 = kVar.d.a();
        this.f27029h = (C3125c) abstractC3123aA3;
        bVar.b(abstractC3123aA);
        bVar.b(abstractC3123aA2);
        bVar.b(abstractC3123aA3);
        abstractC3123aA.a(this);
        abstractC3123aA2.a(this);
        abstractC3123aA3.a(this);
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f27031j = false;
        this.e.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        int i10 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i10 >= arrayList.size()) {
                return;
            }
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList.get(i10);
            if (interfaceC3066b instanceof r) {
                r rVar = (r) interfaceC3066b;
                if (rVar.f27048c == r.a.f28439a) {
                    ((ArrayList) this.f27030i.f22313a).add(rVar);
                    rVar.b(this);
                }
            }
            i10++;
        }
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        y.f.e(c3203e, i10, arrayList, c3203e2, this);
    }

    @Override // r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        if (t10 == m.p.d) {
            this.f27028g.j(cVar);
        } else if (t10 == m.p.f23967f) {
            this.f27027f.j(cVar);
        } else if (t10 == m.p.e) {
            this.f27029h.j(cVar);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.f27026c;
    }

    @Override // o.l
    public final Path getPath() {
        boolean z4 = this.f27031j;
        Path path = this.f27025a;
        if (z4) {
            return path;
        }
        path.reset();
        if (this.d) {
            this.f27031j = true;
            return path;
        }
        PointF pointFF = this.f27028g.f();
        float f10 = pointFF.x / 2.0f;
        float f11 = pointFF.y / 2.0f;
        C3125c c3125c = this.f27029h;
        float fK = c3125c == null ? 0.0f : c3125c.k();
        float fMin = Math.min(f10, f11);
        if (fK > fMin) {
            fK = fMin;
        }
        PointF pointFF2 = this.f27027f.f();
        path.moveTo(pointFF2.x + f10, (pointFF2.y - f11) + fK);
        path.lineTo(pointFF2.x + f10, (pointFF2.y + f11) - fK);
        RectF rectF = this.b;
        if (fK > 0.0f) {
            float f12 = pointFF2.x + f10;
            float f13 = fK * 2.0f;
            float f14 = pointFF2.y + f11;
            rectF.set(f12 - f13, f14 - f13, f12, f14);
            path.arcTo(rectF, 0.0f, 90.0f, false);
        }
        path.lineTo((pointFF2.x - f10) + fK, pointFF2.y + f11);
        if (fK > 0.0f) {
            float f15 = pointFF2.x - f10;
            float f16 = pointFF2.y + f11;
            float f17 = fK * 2.0f;
            rectF.set(f15, f16 - f17, f17 + f15, f16);
            path.arcTo(rectF, 90.0f, 90.0f, false);
        }
        path.lineTo(pointFF2.x - f10, (pointFF2.y - f11) + fK);
        if (fK > 0.0f) {
            float f18 = pointFF2.x - f10;
            float f19 = pointFF2.y - f11;
            float f20 = fK * 2.0f;
            rectF.set(f18, f19, f18 + f20, f20 + f19);
            path.arcTo(rectF, 180.0f, 90.0f, false);
        }
        path.lineTo((pointFF2.x + f10) - fK, pointFF2.y - f11);
        if (fK > 0.0f) {
            float f21 = pointFF2.x + f10;
            float f22 = fK * 2.0f;
            float f23 = pointFF2.y - f11;
            rectF.set(f21 - f22, f23, f21, f22 + f23);
            path.arcTo(rectF, 270.0f, 90.0f, false);
        }
        path.close();
        this.f27030i.c(path);
        this.f27031j = true;
        return path;
    }
}
