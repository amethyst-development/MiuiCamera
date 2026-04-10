package o;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.List;
import m.C2931c;
import m.C2938j;
import n.C2991a;
import p.AbstractC3123a;
import p.C3125c;
import p.C3127e;
import r.C3203e;
import s.C3285b;
import s.C3287d;
import t.r;

/* JADX INFO: renamed from: o.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3065a implements AbstractC3123a.InterfaceC0375a, j, InterfaceC3068d {
    public final C2938j e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final u.b f26956f;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f26958h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final C2991a f26959i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final C3125c f26960j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final C3127e f26961k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final ArrayList f26962l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    public final C3125c f26963m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    public p.o f26964n;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final PathMeasure f26954a = new PathMeasure();
    public final Path b = new Path();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Path f26955c = new Path();
    public final RectF d = new RectF();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final ArrayList f26957g = new ArrayList();

    /* JADX INFO: renamed from: o.a$a, reason: collision with other inner class name */
    public static final class C0367a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final ArrayList f26965a = new ArrayList();

        @Nullable
        public final r b;

        public C0367a(r rVar) {
            this.b = rVar;
        }
    }

    public AbstractC3065a(C2938j c2938j, u.b bVar, Paint.Cap cap, Paint.Join join, float f10, C3287d c3287d, C3285b c3285b, ArrayList arrayList, C3285b c3285b2) {
        C2991a c2991a = new C2991a(1);
        this.f26959i = c2991a;
        this.e = c2938j;
        this.f26956f = bVar;
        c2991a.setStyle(Paint.Style.STROKE);
        c2991a.setStrokeCap(cap);
        c2991a.setStrokeJoin(join);
        c2991a.setStrokeMiter(f10);
        this.f26961k = (C3127e) c3287d.a();
        this.f26960j = (C3125c) c3285b.a();
        if (c3285b2 == null) {
            this.f26963m = null;
        } else {
            this.f26963m = (C3125c) c3285b2.a();
        }
        this.f26962l = new ArrayList(arrayList.size());
        this.f26958h = new float[arrayList.size()];
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            this.f26962l.add(((C3285b) arrayList.get(i10)).a());
        }
        bVar.b(this.f26961k);
        bVar.b(this.f26960j);
        for (int i11 = 0; i11 < this.f26962l.size(); i11++) {
            bVar.b((AbstractC3123a) this.f26962l.get(i11));
        }
        C3125c c3125c = this.f26963m;
        if (c3125c != null) {
            bVar.b(c3125c);
        }
        this.f26961k.a(this);
        this.f26960j.a(this);
        for (int i12 = 0; i12 < arrayList.size(); i12++) {
            ((AbstractC3123a) this.f26962l.get(i12)).a(this);
        }
        C3125c c3125c2 = this.f26963m;
        if (c3125c2 != null) {
            c3125c2.a(this);
        }
    }

    @Override // o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        Path path = this.b;
        path.reset();
        int i10 = 0;
        while (true) {
            ArrayList arrayList = this.f26957g;
            if (i10 >= arrayList.size()) {
                RectF rectF2 = this.d;
                path.computeBounds(rectF2, false);
                float fK = this.f26960j.k() / 2.0f;
                rectF2.set(rectF2.left - fK, rectF2.top - fK, rectF2.right + fK, rectF2.bottom + fK);
                rectF.set(rectF2);
                rectF.set(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f);
                C2931c.a();
                return;
            }
            C0367a c0367a = (C0367a) arrayList.get(i10);
            for (int i11 = 0; i11 < c0367a.f26965a.size(); i11++) {
                path.addPath(((l) c0367a.f26965a.get(i11)).getPath(), matrix);
            }
            i10++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x01a8  */
    @Override // o.InterfaceC3068d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(Canvas canvas, Matrix matrix, int i10) {
        float[] fArr;
        AbstractC3065a abstractC3065a = this;
        int i11 = 1;
        float[] fArr2 = y.g.d;
        boolean z4 = false;
        fArr2[0] = 0.0f;
        fArr2[1] = 0.0f;
        fArr2[2] = 37394.73f;
        fArr2[3] = 39575.234f;
        matrix.mapPoints(fArr2);
        if (fArr2[0] == fArr2[2] || fArr2[1] == fArr2[3]) {
            C2931c.a();
            return;
        }
        C3127e c3127e = abstractC3065a.f26961k;
        float fK = (i10 / 255.0f) * c3127e.k(c3127e.b(), c3127e.d());
        float f10 = 100.0f;
        PointF pointF = y.f.f30219a;
        int iMax = Math.max(0, Math.min(255, (int) ((fK / 100.0f) * 255.0f)));
        C2991a c2991a = abstractC3065a.f26959i;
        c2991a.setAlpha(iMax);
        c2991a.setStrokeWidth(y.g.d(matrix) * abstractC3065a.f26960j.k());
        if (c2991a.getStrokeWidth() <= 0.0f) {
            C2931c.a();
            return;
        }
        ArrayList arrayList = abstractC3065a.f26962l;
        if (arrayList.isEmpty()) {
            C2931c.a();
        } else {
            float fD = y.g.d(matrix);
            int i12 = 0;
            while (true) {
                int size = arrayList.size();
                fArr = abstractC3065a.f26958h;
                if (i12 >= size) {
                    break;
                }
                float fFloatValue = ((Float) ((AbstractC3123a) arrayList.get(i12)).f()).floatValue();
                fArr[i12] = fFloatValue;
                if (i12 % 2 == 0) {
                    if (fFloatValue < 1.0f) {
                        fArr[i12] = 1.0f;
                    }
                } else if (fFloatValue < 0.1f) {
                    fArr[i12] = 0.1f;
                }
                fArr[i12] = fArr[i12] * fD;
                i12++;
            }
            C3125c c3125c = abstractC3065a.f26963m;
            c2991a.setPathEffect(new DashPathEffect(fArr, c3125c == null ? 0.0f : c3125c.f().floatValue() * fD));
            C2931c.a();
        }
        p.o oVar = abstractC3065a.f26964n;
        if (oVar != null) {
            c2991a.setColorFilter((ColorFilter) oVar.f());
        }
        int i13 = 0;
        while (true) {
            ArrayList arrayList2 = abstractC3065a.f26957g;
            if (i13 >= arrayList2.size()) {
                C2931c.a();
                return;
            }
            C0367a c0367a = (C0367a) arrayList2.get(i13);
            r rVar = c0367a.b;
            Path path = abstractC3065a.b;
            ArrayList arrayList3 = c0367a.f26965a;
            if (rVar != null) {
                path.reset();
                for (int size2 = arrayList3.size() - i11; size2 >= 0; size2--) {
                    path.addPath(((l) arrayList3.get(size2)).getPath(), matrix);
                }
                PathMeasure pathMeasure = abstractC3065a.f26954a;
                pathMeasure.setPath(path, z4);
                float length = pathMeasure.getLength();
                while (pathMeasure.nextContour()) {
                    length += pathMeasure.getLength();
                }
                r rVar2 = c0367a.b;
                float fFloatValue2 = (rVar2.f27049f.f().floatValue() * length) / 360.0f;
                float fFloatValue3 = ((rVar2.d.f().floatValue() * length) / f10) + fFloatValue2;
                float fFloatValue4 = ((rVar2.e.f().floatValue() * length) / f10) + fFloatValue2;
                int size3 = arrayList3.size() - i11;
                float f11 = 0.0f;
                while (size3 >= 0) {
                    Path path2 = abstractC3065a.f26955c;
                    path2.set(((l) arrayList3.get(size3)).getPath());
                    path2.transform(matrix);
                    pathMeasure.setPath(path2, z4);
                    float length2 = pathMeasure.getLength();
                    if (fFloatValue4 > length) {
                        float f12 = fFloatValue4 - length;
                        if (f12 >= f11 + length2 || f11 >= f12) {
                            float f13 = f11 + length2;
                            if (f13 >= fFloatValue3 && f11 <= fFloatValue4) {
                                if (f13 > fFloatValue4 || fFloatValue3 >= f11) {
                                    y.g.a(path2, fFloatValue3 < f11 ? 0.0f : (fFloatValue3 - f11) / length2, fFloatValue4 > f13 ? 1.0f : (fFloatValue4 - f11) / length2, 0.0f);
                                    canvas.drawPath(path2, c2991a);
                                } else {
                                    canvas.drawPath(path2, c2991a);
                                }
                            }
                        } else {
                            y.g.a(path2, fFloatValue3 > length ? (fFloatValue3 - length) / length2 : 0.0f, Math.min(f12 / length2, 1.0f), 0.0f);
                            canvas.drawPath(path2, c2991a);
                        }
                    }
                    f11 += length2;
                    size3--;
                    abstractC3065a = this;
                    z4 = false;
                }
                C2931c.a();
            } else {
                path.reset();
                for (int size4 = arrayList3.size() - 1; size4 >= 0; size4--) {
                    path.addPath(((l) arrayList3.get(size4)).getPath(), matrix);
                }
                C2931c.a();
                canvas.drawPath(path, c2991a);
                C2931c.a();
            }
            i13++;
            i11 = 1;
            z4 = false;
            f10 = 100.0f;
            abstractC3065a = this;
        }
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.e.invalidateSelf();
    }

    /* JADX DEBUG: Move duplicate insns, count: 1 to block B:14:0x002d */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    @Override // o.InterfaceC3066b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
        r.a aVar;
        ArrayList arrayList;
        ArrayList arrayList2 = (ArrayList) list;
        int size = arrayList2.size() - 1;
        C0367a c0367a = null;
        r rVar = null;
        while (true) {
            aVar = r.a.b;
            if (size < 0) {
                break;
            }
            InterfaceC3066b interfaceC3066b = (InterfaceC3066b) arrayList2.get(size);
            if (interfaceC3066b instanceof r) {
                r rVar2 = (r) interfaceC3066b;
                if (rVar2.f27048c == aVar) {
                    rVar = rVar2;
                }
            }
            size--;
        }
        if (rVar != null) {
            rVar.b(this);
        }
        int size2 = list2.size();
        while (true) {
            size2--;
            arrayList = this.f26957g;
            if (size2 < 0) {
                break;
            }
            InterfaceC3066b interfaceC3066b2 = list2.get(size2);
            if (interfaceC3066b2 instanceof r) {
                r rVar3 = (r) interfaceC3066b2;
                if (rVar3.f27048c == aVar) {
                    if (c0367a != null) {
                        arrayList.add(c0367a);
                    }
                    C0367a c0367a2 = new C0367a(rVar3);
                    rVar3.b(this);
                    c0367a = c0367a2;
                } else if (interfaceC3066b2 instanceof l) {
                    if (c0367a == null) {
                        c0367a = new C0367a(rVar);
                    }
                    c0367a.f26965a.add((l) interfaceC3066b2);
                }
            }
        }
        if (c0367a != null) {
            arrayList.add(c0367a);
        }
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        y.f.e(c3203e, i10, arrayList, c3203e2, this);
    }

    @Override // r.InterfaceC3204f
    @CallSuper
    public <T> void g(T t10, @Nullable z.c<T> cVar) {
        PointF pointF = m.p.f23965a;
        if (t10 == 4) {
            this.f26961k.j(cVar);
            return;
        }
        if (t10 == m.p.f23972k) {
            this.f26960j.j(cVar);
            return;
        }
        if (t10 == m.p.f23986y) {
            if (cVar == null) {
                this.f26964n = null;
                return;
            }
            p.o oVar = new p.o(null, cVar);
            this.f26964n = oVar;
            oVar.a(this);
            this.f26956f.b(this.f26964n);
        }
    }
}
