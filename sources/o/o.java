package o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import m.C2938j;
import p.AbstractC3123a;
import p.C3125c;
import r.C3203e;

/* JADX INFO: loaded from: classes.dex */
public final class o implements InterfaceC3068d, l, i, AbstractC3123a.InterfaceC0375a, j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f27032a = new Matrix();
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2938j f27033c;
    public final u.b d;
    public final String e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f27034f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C3125c f27035g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C3125c f27036h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final p.n f27037i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public C3067c f27038j;

    public o(C2938j c2938j, u.b bVar, t.l lVar) {
        this.f27033c = c2938j;
        this.d = bVar;
        this.e = lVar.f28417a;
        this.f27034f = lVar.e;
        AbstractC3123a<Float, Float> abstractC3123aA = lVar.b.a();
        this.f27035g = (C3125c) abstractC3123aA;
        bVar.b(abstractC3123aA);
        abstractC3123aA.a(this);
        AbstractC3123a<Float, Float> abstractC3123aA2 = lVar.f28418c.a();
        this.f27036h = (C3125c) abstractC3123aA2;
        bVar.b(abstractC3123aA2);
        abstractC3123aA2.a(this);
        s.k kVar = lVar.d;
        kVar.getClass();
        p.n nVar = new p.n(kVar);
        this.f27037i = nVar;
        nVar.a(bVar);
        nVar.b(this);
    }

    @Override // o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        this.f27038j.a(rectF, matrix, z4);
    }

    @Override // o.i
    public final void b(ListIterator<InterfaceC3066b> listIterator) {
        if (this.f27038j != null) {
            return;
        }
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        ArrayList arrayList = new ArrayList();
        while (listIterator.hasPrevious()) {
            arrayList.add(listIterator.previous());
            listIterator.remove();
        }
        Collections.reverse(arrayList);
        this.f27038j = new C3067c(this.f27033c, this.d, "Repeater", this.f27034f, arrayList, null);
    }

    @Override // o.InterfaceC3068d
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        float fFloatValue = this.f27035g.f().floatValue();
        float fFloatValue2 = this.f27036h.f().floatValue();
        p.n nVar = this.f27037i;
        float fFloatValue3 = nVar.f27371m.f().floatValue() / 100.0f;
        float fFloatValue4 = nVar.f27372n.f().floatValue() / 100.0f;
        for (int i11 = ((int) fFloatValue) - 1; i11 >= 0; i11--) {
            Matrix matrix2 = this.f27032a;
            matrix2.set(matrix);
            float f10 = i11;
            matrix2.preConcat(nVar.f(f10 + fFloatValue2));
            this.f27038j.c(canvas, matrix2, (int) (y.f.d(fFloatValue3, fFloatValue4, f10 / fFloatValue) * i10));
        }
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f27033c.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        this.f27038j.e(list, list2);
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        y.f.e(c3203e, i10, arrayList, c3203e2, this);
    }

    @Override // r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        if (this.f27037i.c(t10, cVar)) {
            return;
        }
        if (t10 == m.p.f23974m) {
            this.f27035g.j(cVar);
        } else if (t10 == m.p.f23975n) {
            this.f27036h.j(cVar);
        }
    }

    @Override // o.InterfaceC3066b
    public final String getName() {
        return this.e;
    }

    @Override // o.l
    public final Path getPath() {
        Path path = this.f27038j.getPath();
        Path path2 = this.b;
        path2.reset();
        float fFloatValue = this.f27035g.f().floatValue();
        float fFloatValue2 = this.f27036h.f().floatValue();
        for (int i10 = ((int) fFloatValue) - 1; i10 >= 0; i10--) {
            Matrix matrix = this.f27032a;
            matrix.set(this.f27037i.f(i10 + fFloatValue2));
            path2.addPath(path, matrix);
        }
        return path2;
    }
}
