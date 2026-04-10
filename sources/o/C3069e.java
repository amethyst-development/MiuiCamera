package o;

import android.graphics.Path;
import android.graphics.PointF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import m.C2938j;
import p.AbstractC3123a;
import r.C3203e;
import t.C3358a;
import t.r;

/* JADX INFO: renamed from: o.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3069e implements l, AbstractC3123a.InterfaceC0375a, j {
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2938j f26975c;
    public final p.i d;
    public final AbstractC3123a<?, PointF> e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C3358a f26976f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f26978h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f26974a = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final h2.i f26977g = new h2.i();

    public C3069e(C2938j c2938j, u.b bVar, C3358a c3358a) {
        this.b = c3358a.f28379a;
        this.f26975c = c2938j;
        AbstractC3123a<?, ?> abstractC3123aA = c3358a.f28380c.a();
        this.d = (p.i) abstractC3123aA;
        AbstractC3123a<PointF, PointF> abstractC3123aA2 = c3358a.b.a();
        this.e = abstractC3123aA2;
        this.f26976f = c3358a;
        bVar.b(abstractC3123aA);
        bVar.b(abstractC3123aA2);
        abstractC3123aA.a(this);
        abstractC3123aA2.a(this);
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f26978h = false;
        this.f26975c.invalidateSelf();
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
                    ((ArrayList) this.f26977g.f22313a).add(rVar);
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
        if (t10 == m.p.f23966c) {
            this.d.j(cVar);
        } else if (t10 == m.p.f23967f) {
            this.e.j(cVar);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.b;
    }

    @Override // o.l
    public final Path getPath() {
        boolean z4 = this.f26978h;
        Path path = this.f26974a;
        if (z4) {
            return path;
        }
        path.reset();
        C3358a c3358a = this.f26976f;
        if (c3358a.e) {
            this.f26978h = true;
            return path;
        }
        PointF pointFF = this.d.f();
        float f10 = pointFF.x / 2.0f;
        float f11 = pointFF.y / 2.0f;
        float f12 = f10 * 0.55228f;
        float f13 = f11 * 0.55228f;
        path.reset();
        if (c3358a.d) {
            float f14 = -f11;
            path.moveTo(0.0f, f14);
            float f15 = 0.0f - f12;
            float f16 = -f10;
            float f17 = 0.0f - f13;
            path.cubicTo(f15, f14, f16, f17, f16, 0.0f);
            float f18 = f13 + 0.0f;
            path.cubicTo(f16, f18, f15, f11, 0.0f, f11);
            float f19 = f12 + 0.0f;
            path.cubicTo(f19, f11, f10, f18, f10, 0.0f);
            path.cubicTo(f10, f17, f19, f14, 0.0f, f14);
        } else {
            float f20 = -f11;
            path.moveTo(0.0f, f20);
            float f21 = f12 + 0.0f;
            float f22 = 0.0f - f13;
            path.cubicTo(f21, f20, f10, f22, f10, 0.0f);
            float f23 = f13 + 0.0f;
            path.cubicTo(f10, f23, f21, f11, 0.0f, f11);
            float f24 = 0.0f - f12;
            float f25 = -f10;
            path.cubicTo(f24, f11, f25, f23, f25, 0.0f);
            path.cubicTo(f25, f22, f24, f20, 0.0f, f20);
        }
        PointF pointFF2 = this.e.f();
        path.offset(pointFF2.x, pointFF2.y);
        path.close();
        this.f26977g.c(path);
        this.f26978h = true;
        return path;
    }
}
