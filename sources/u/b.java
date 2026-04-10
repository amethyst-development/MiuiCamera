package u;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import androidx.annotation.CallSuper;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import m.C2931c;
import m.C2938j;
import m.t;
import n.C2991a;
import o.InterfaceC3066b;
import o.InterfaceC3068d;
import p.AbstractC3123a;
import p.C3125c;
import p.n;
import r.C3203e;
import r.InterfaceC3204f;
import s.k;
import t.g;
import u.e;
import y.C3650e;

/* JADX INFO: loaded from: classes.dex */
public abstract class b implements InterfaceC3068d, AbstractC3123a.InterfaceC0375a, InterfaceC3204f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f28595a = new Path();
    public final Matrix b = new Matrix();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C2991a f28596c = new C2991a(1);
    public final C2991a d;
    public final C2991a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final C2991a f28597f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final C2991a f28598g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final RectF f28599h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final RectF f28600i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final RectF f28601j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final RectF f28602k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final Matrix f28603l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final C2938j f28604m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final e f28605n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    public final Zc.f f28606o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    public b f28607p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    public b f28608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public List<b> f28609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final ArrayList f28610s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final n f28611t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f28612u;

    public b(C2938j c2938j, e eVar) {
        PorterDuff.Mode mode = PorterDuff.Mode.DST_IN;
        this.d = new C2991a(mode);
        PorterDuff.Mode mode2 = PorterDuff.Mode.DST_OUT;
        this.e = new C2991a(mode2);
        C2991a c2991a = new C2991a(1);
        this.f28597f = c2991a;
        PorterDuff.Mode mode3 = PorterDuff.Mode.CLEAR;
        C2991a c2991a2 = new C2991a();
        c2991a2.setXfermode(new PorterDuffXfermode(mode3));
        this.f28598g = c2991a2;
        this.f28599h = new RectF();
        this.f28600i = new RectF();
        this.f28601j = new RectF();
        this.f28602k = new RectF();
        this.f28603l = new Matrix();
        this.f28610s = new ArrayList();
        this.f28612u = true;
        this.f28604m = c2938j;
        this.f28605n = eVar;
        eVar.f28625c.concat("#draw");
        if (eVar.f28641u == e.b.b) {
            c2991a.setXfermode(new PorterDuffXfermode(mode2));
        } else {
            c2991a.setXfermode(new PorterDuffXfermode(mode));
        }
        k kVar = eVar.f28629i;
        kVar.getClass();
        n nVar = new n(kVar);
        this.f28611t = nVar;
        nVar.b(this);
        List<t.g> list = eVar.f28628h;
        if (list != null && !list.isEmpty()) {
            Zc.f fVar = new Zc.f(list);
            this.f28606o = fVar;
            Iterator it = ((ArrayList) fVar.f10563a).iterator();
            while (it.hasNext()) {
                ((AbstractC3123a) it.next()).a(this);
            }
            for (AbstractC3123a<?, ?> abstractC3123a : (ArrayList) this.f28606o.b) {
                b(abstractC3123a);
                abstractC3123a.a(this);
            }
        }
        e eVar2 = this.f28605n;
        if (eVar2.f28640t.isEmpty()) {
            if (true != this.f28612u) {
                this.f28612u = true;
                this.f28604m.invalidateSelf();
                return;
            }
            return;
        }
        C3125c c3125c = new C3125c(eVar2.f28640t);
        c3125c.b = true;
        c3125c.a(new C3401a(this, c3125c));
        boolean z4 = c3125c.f().floatValue() == 1.0f;
        if (z4 != this.f28612u) {
            this.f28612u = z4;
            this.f28604m.invalidateSelf();
        }
        b(c3125c);
    }

    @Override // o.InterfaceC3068d
    @CallSuper
    public void a(RectF rectF, Matrix matrix, boolean z4) {
        this.f28599h.set(0.0f, 0.0f, 0.0f, 0.0f);
        h();
        Matrix matrix2 = this.f28603l;
        matrix2.set(matrix);
        if (z4) {
            List<b> list = this.f28609r;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(this.f28609r.get(size).f28611t.e());
                }
            } else {
                b bVar = this.f28608q;
                if (bVar != null) {
                    matrix2.preConcat(bVar.f28611t.e());
                }
            }
        }
        matrix2.preConcat(this.f28611t.e());
    }

    public final void b(@Nullable AbstractC3123a<?, ?> abstractC3123a) {
        if (abstractC3123a == null) {
            return;
        }
        this.f28610s.add(abstractC3123a);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010f  */
    @Override // o.InterfaceC3068d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(Canvas canvas, Matrix matrix, int i10) {
        float f10;
        int i11;
        int i12;
        char c6;
        int i13;
        int i14 = 1;
        if (this.f28612u) {
            e eVar = this.f28605n;
            if (!eVar.f28642v) {
                h();
                Matrix matrix2 = this.b;
                matrix2.reset();
                matrix2.set(matrix);
                for (int size = this.f28609r.size() - 1; size >= 0; size--) {
                    matrix2.preConcat(this.f28609r.get(size).f28611t.e());
                }
                C2931c.a();
                n nVar = this.f28611t;
                int iIntValue = (int) ((((i10 / 255.0f) * (nVar.f27368j == null ? 100 : r7.f().intValue())) / 100.0f) * 255.0f);
                if (!(this.f28607p != null) && !k()) {
                    matrix2.preConcat(nVar.e());
                    j(canvas, matrix2, iIntValue);
                    C2931c.a();
                    C2931c.a();
                    l();
                    return;
                }
                RectF rectF = this.f28599h;
                a(rectF, matrix2, false);
                if (this.f28607p != null) {
                    if (eVar.f28641u != e.b.b) {
                        RectF rectF2 = this.f28601j;
                        rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
                        this.f28607p.a(rectF2, matrix, true);
                        if (!rectF.intersect(rectF2)) {
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                }
                matrix2.preConcat(nVar.e());
                RectF rectF3 = this.f28600i;
                rectF3.set(0.0f, 0.0f, 0.0f, 0.0f);
                boolean zK = k();
                Path path = this.f28595a;
                Zc.f fVar = this.f28606o;
                int i15 = 3;
                int i16 = 2;
                if (zK) {
                    int size2 = ((List) fVar.f10564c).size();
                    int i17 = 0;
                    while (true) {
                        if (i17 < size2) {
                            t.g gVar = (t.g) ((List) fVar.f10564c).get(i17);
                            path.set((Path) ((AbstractC3123a) ((ArrayList) fVar.f10563a).get(i17)).f());
                            path.transform(matrix2);
                            int iOrdinal = gVar.f28399a.ordinal();
                            if (iOrdinal == 0) {
                                if (gVar.d) {
                                    break;
                                }
                                RectF rectF4 = this.f28602k;
                                path.computeBounds(rectF4, false);
                                if (i17 != 0) {
                                    rectF3.set(rectF4);
                                } else {
                                    rectF3.set(Math.min(rectF3.left, rectF4.left), Math.min(rectF3.top, rectF4.top), Math.max(rectF3.right, rectF4.right), Math.max(rectF3.bottom, rectF4.bottom));
                                    i14 = 1;
                                }
                                i17 += i14;
                                i15 = 3;
                                i16 = 2;
                            } else {
                                if (iOrdinal == i14) {
                                    break;
                                }
                                if (iOrdinal != i16) {
                                    if (iOrdinal == i15) {
                                        break;
                                    }
                                    RectF rectF42 = this.f28602k;
                                    path.computeBounds(rectF42, false);
                                    if (i17 != 0) {
                                    }
                                    i17 += i14;
                                    i15 = 3;
                                    i16 = 2;
                                }
                            }
                        } else if (!rectF.intersect(rectF3)) {
                            f10 = 0.0f;
                            rectF.set(0.0f, 0.0f, 0.0f, 0.0f);
                        }
                    }
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                }
                if (!rectF.intersect(f10, f10, canvas.getWidth(), canvas.getHeight())) {
                    rectF.set(f10, f10, f10, f10);
                }
                C2931c.a();
                if (!rectF.isEmpty()) {
                    C2991a c2991a = this.f28596c;
                    c2991a.setAlpha(255);
                    PathMeasure pathMeasure = y.g.f30220a;
                    canvas.saveLayer(rectF, c2991a);
                    C2931c.a();
                    C2931c.a();
                    i(canvas);
                    j(canvas, matrix2, iIntValue);
                    C2931c.a();
                    if (k()) {
                        C2991a c2991a2 = this.d;
                        canvas.saveLayer(rectF, c2991a2);
                        C2931c.a();
                        C2931c.a();
                        int i18 = 0;
                        while (i18 < ((List) fVar.f10564c).size()) {
                            List list = (List) fVar.f10564c;
                            t.g gVar2 = (t.g) list.get(i18);
                            ArrayList arrayList = (ArrayList) fVar.f10563a;
                            AbstractC3123a abstractC3123a = (AbstractC3123a) arrayList.get(i18);
                            AbstractC3123a abstractC3123a2 = (AbstractC3123a) ((ArrayList) fVar.b).get(i18);
                            Zc.f fVar2 = fVar;
                            int iOrdinal2 = gVar2.f28399a.ordinal();
                            C2991a c2991a3 = this.e;
                            boolean z4 = gVar2.d;
                            if (iOrdinal2 != 0) {
                                i12 = iIntValue;
                                if (iOrdinal2 != 1) {
                                    if (iOrdinal2 != 2) {
                                        if (iOrdinal2 == 3 && !arrayList.isEmpty()) {
                                            int i19 = 0;
                                            while (true) {
                                                if (i19 >= list.size()) {
                                                    c2991a.setAlpha(255);
                                                    canvas.drawRect(rectF, c2991a);
                                                    break;
                                                } else if (((t.g) list.get(i19)).f28399a != g.a.d) {
                                                    break;
                                                } else {
                                                    i19++;
                                                }
                                            }
                                        }
                                    } else if (z4) {
                                        canvas.saveLayer(rectF, c2991a2);
                                        C2931c.a();
                                        canvas.drawRect(rectF, c2991a);
                                        c2991a3.setAlpha((int) (((Integer) abstractC3123a2.f()).intValue() * 2.55f));
                                        path.set((Path) abstractC3123a.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, c2991a3);
                                        canvas.restore();
                                    } else {
                                        canvas.saveLayer(rectF, c2991a2);
                                        C2931c.a();
                                        path.set((Path) abstractC3123a.f());
                                        path.transform(matrix2);
                                        c2991a.setAlpha((int) (((Integer) abstractC3123a2.f()).intValue() * 2.55f));
                                        canvas.drawPath(path, c2991a);
                                        canvas.restore();
                                    }
                                    i13 = 1;
                                    c6 = 255;
                                    i18 += i13;
                                    fVar = fVar2;
                                    iIntValue = i12;
                                } else {
                                    if (i18 == 0) {
                                        c2991a.setColor(ViewCompat.MEASURED_STATE_MASK);
                                        c6 = 255;
                                        c2991a.setAlpha(255);
                                        canvas.drawRect(rectF, c2991a);
                                    } else {
                                        c6 = 255;
                                    }
                                    if (z4) {
                                        canvas.saveLayer(rectF, c2991a3);
                                        C2931c.a();
                                        canvas.drawRect(rectF, c2991a);
                                        c2991a3.setAlpha((int) (((Integer) abstractC3123a2.f()).intValue() * 2.55f));
                                        path.set((Path) abstractC3123a.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, c2991a3);
                                        canvas.restore();
                                    } else {
                                        path.set((Path) abstractC3123a.f());
                                        path.transform(matrix2);
                                        canvas.drawPath(path, c2991a3);
                                    }
                                }
                            } else {
                                i12 = iIntValue;
                                c6 = 255;
                                if (z4) {
                                    canvas.saveLayer(rectF, c2991a);
                                    C2931c.a();
                                    canvas.drawRect(rectF, c2991a);
                                    path.set((Path) abstractC3123a.f());
                                    path.transform(matrix2);
                                    c2991a.setAlpha((int) (((Integer) abstractC3123a2.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, c2991a3);
                                    canvas.restore();
                                } else {
                                    path.set((Path) abstractC3123a.f());
                                    path.transform(matrix2);
                                    c2991a.setAlpha((int) (((Integer) abstractC3123a2.f()).intValue() * 2.55f));
                                    canvas.drawPath(path, c2991a);
                                }
                            }
                            i13 = 1;
                            i18 += i13;
                            fVar = fVar2;
                            iIntValue = i12;
                        }
                        i11 = iIntValue;
                        canvas.restore();
                        C2931c.a();
                    } else {
                        i11 = iIntValue;
                    }
                    if (this.f28607p != null) {
                        canvas.saveLayer(rectF, this.f28597f);
                        C2931c.a();
                        C2931c.a();
                        i(canvas);
                        this.f28607p.c(canvas, matrix, i11);
                        canvas.restore();
                        C2931c.a();
                        C2931c.a();
                    }
                    canvas.restore();
                    C2931c.a();
                }
                C2931c.a();
                l();
                return;
            }
        }
        C2931c.a();
    }

    @Override // p.AbstractC3123a.InterfaceC0375a
    public final void d() {
        this.f28604m.invalidateSelf();
    }

    @Override // o.InterfaceC3066b
    public final void e(List<InterfaceC3066b> list, List<InterfaceC3066b> list2) {
    }

    @Override // r.InterfaceC3204f
    public final void f(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        e eVar = this.f28605n;
        if (c3203e.c(i10, eVar.f28625c)) {
            String str = eVar.f28625c;
            if (!"__container".equals(str)) {
                c3203e2.getClass();
                C3203e c3203e3 = new C3203e(c3203e2);
                c3203e3.f27791a.add(str);
                if (c3203e.a(i10, str)) {
                    C3203e c3203e4 = new C3203e(c3203e3);
                    c3203e4.b = this;
                    arrayList.add(c3203e4);
                }
                c3203e2 = c3203e3;
            }
            if (c3203e.d(i10, str)) {
                n(c3203e, c3203e.b(i10, str) + i10, arrayList, c3203e2);
            }
        }
    }

    @Override // r.InterfaceC3204f
    @CallSuper
    public <T> void g(T t10, @Nullable z.c<T> cVar) {
        this.f28611t.c(t10, cVar);
    }

    public final void h() {
        if (this.f28609r != null) {
            return;
        }
        if (this.f28608q == null) {
            this.f28609r = Collections.emptyList();
            return;
        }
        this.f28609r = new ArrayList();
        for (b bVar = this.f28608q; bVar != null; bVar = bVar.f28608q) {
            this.f28609r.add(bVar);
        }
    }

    public final void i(Canvas canvas) {
        RectF rectF = this.f28599h;
        canvas.drawRect(rectF.left - 1.0f, rectF.top - 1.0f, rectF.right + 1.0f, rectF.bottom + 1.0f, this.f28598g);
        C2931c.a();
    }

    public abstract void j(Canvas canvas, Matrix matrix, int i10);

    public final boolean k() {
        Zc.f fVar = this.f28606o;
        return (fVar == null || ((ArrayList) fVar.f10563a).isEmpty()) ? false : true;
    }

    public final void l() {
        t tVar = this.f28604m.b.f23906a;
        String str = this.f28605n.f28625c;
        if (tVar.f23993a) {
            HashMap map = tVar.f23994c;
            C3650e c3650e = (C3650e) map.get(str);
            if (c3650e == null) {
                c3650e = new C3650e();
                map.put(str, c3650e);
            }
            int i10 = c3650e.f30218a + 1;
            c3650e.f30218a = i10;
            if (i10 == Integer.MAX_VALUE) {
                c3650e.f30218a = i10 / 2;
            }
            if (str.equals("__container")) {
                Iterator<E> it = tVar.b.iterator();
                while (it.hasNext()) {
                    ((t.a) it.next()).a();
                }
            }
        }
    }

    public final void m(AbstractC3123a<?, ?> abstractC3123a) {
        this.f28610s.remove(abstractC3123a);
    }

    public void n(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
    }

    public void o(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        n nVar = this.f28611t;
        AbstractC3123a<Integer, Integer> abstractC3123a = nVar.f27368j;
        if (abstractC3123a != null) {
            abstractC3123a.i(f10);
        }
        AbstractC3123a<?, Float> abstractC3123a2 = nVar.f27371m;
        if (abstractC3123a2 != null) {
            abstractC3123a2.i(f10);
        }
        AbstractC3123a<?, Float> abstractC3123a3 = nVar.f27372n;
        if (abstractC3123a3 != null) {
            abstractC3123a3.i(f10);
        }
        AbstractC3123a<PointF, PointF> abstractC3123a4 = nVar.f27364f;
        if (abstractC3123a4 != null) {
            abstractC3123a4.i(f10);
        }
        AbstractC3123a<?, PointF> abstractC3123a5 = nVar.f27365g;
        if (abstractC3123a5 != null) {
            abstractC3123a5.i(f10);
        }
        AbstractC3123a<z.d, z.d> abstractC3123a6 = nVar.f27366h;
        if (abstractC3123a6 != null) {
            abstractC3123a6.i(f10);
        }
        AbstractC3123a<Float, Float> abstractC3123a7 = nVar.f27367i;
        if (abstractC3123a7 != null) {
            abstractC3123a7.i(f10);
        }
        C3125c c3125c = nVar.f27369k;
        if (c3125c != null) {
            c3125c.i(f10);
        }
        C3125c c3125c2 = nVar.f27370l;
        if (c3125c2 != null) {
            c3125c2.i(f10);
        }
        Zc.f fVar = this.f28606o;
        int i10 = 0;
        if (fVar != null) {
            int i11 = 0;
            while (true) {
                ArrayList arrayList = (ArrayList) fVar.f10563a;
                if (i11 >= arrayList.size()) {
                    break;
                }
                ((AbstractC3123a) arrayList.get(i11)).i(f10);
                i11++;
            }
        }
        float f11 = this.f28605n.f28633m;
        if (f11 != 0.0f) {
            f10 /= f11;
        }
        b bVar = this.f28607p;
        if (bVar != null) {
            bVar.o(bVar.f28605n.f28633m * f10);
        }
        while (true) {
            ArrayList arrayList2 = this.f28610s;
            if (i10 >= arrayList2.size()) {
                return;
            }
            ((AbstractC3123a) arrayList2.get(i10)).i(f10);
            i10++;
        }
    }
}
