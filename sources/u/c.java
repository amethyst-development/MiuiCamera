package u;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import androidx.annotation.FloatRange;
import androidx.annotation.Nullable;
import androidx.collection.LongSparseArray;
import com.google.android.material.color.utilities.Contrast;
import java.util.ArrayList;
import java.util.List;
import m.C2931c;
import m.C2932d;
import m.C2938j;
import m.p;
import p.AbstractC3123a;
import p.o;
import r.C3203e;
import s.C3285b;
import y.C3648c;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    @Nullable
    public Boolean f28613A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    @Nullable
    public Boolean f28614B;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    @Nullable
    public AbstractC3123a<Float, Float> f28615v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final ArrayList f28616w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final RectF f28617x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final RectF f28618y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final Paint f28619z;

    public c(C2938j c2938j, e eVar, List<e> list, C2932d c2932d) {
        int i10;
        b bVar;
        b cVar;
        super(c2938j, eVar);
        this.f28616w = new ArrayList();
        this.f28617x = new RectF();
        this.f28618y = new RectF();
        this.f28619z = new Paint();
        C3285b c3285b = eVar.f28639s;
        if (c3285b != null) {
            AbstractC3123a<Float, Float> abstractC3123aA = c3285b.a();
            this.f28615v = abstractC3123aA;
            b(abstractC3123aA);
            this.f28615v.a(this);
        } else {
            this.f28615v = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(c2932d.f23911i.size());
        int size = list.size() - 1;
        b bVar2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            e eVar2 = list.get(size);
            int iOrdinal = eVar2.e.ordinal();
            if (iOrdinal == 0) {
                cVar = new c(c2938j, eVar2, (List) c2932d.f23907c.get(eVar2.f28627g), c2932d);
            } else if (iOrdinal == 1) {
                cVar = new h(c2938j, eVar2);
            } else if (iOrdinal == 2) {
                cVar = new d(c2938j, eVar2);
            } else if (iOrdinal == 3) {
                cVar = new f(c2938j, eVar2);
            } else if (iOrdinal == 4) {
                cVar = new g(c2938j, eVar2);
            } else if (iOrdinal != 5) {
                C3648c.b("Unknown layer type " + eVar2.e);
                cVar = null;
            } else {
                cVar = new i(c2938j, eVar2);
            }
            if (cVar != null) {
                longSparseArray.put(cVar.f28605n.d, cVar);
                if (bVar2 != null) {
                    bVar2.f28607p = cVar;
                    bVar2 = null;
                } else {
                    this.f28616w.add(0, cVar);
                    int iOrdinal2 = eVar2.f28641u.ordinal();
                    if (iOrdinal2 == 1 || iOrdinal2 == 2) {
                        bVar2 = cVar;
                    }
                }
            }
            size--;
        }
        for (i10 = 0; i10 < longSparseArray.size(); i10++) {
            b bVar3 = (b) longSparseArray.get(longSparseArray.keyAt(i10));
            if (bVar3 != null && (bVar = (b) longSparseArray.get(bVar3.f28605n.f28626f)) != null) {
                bVar3.f28608q = bVar;
            }
        }
    }

    @Override // u.b, o.InterfaceC3068d
    public final void a(RectF rectF, Matrix matrix, boolean z4) {
        super.a(rectF, matrix, z4);
        ArrayList arrayList = this.f28616w;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            RectF rectF2 = this.f28617x;
            rectF2.set(0.0f, 0.0f, 0.0f, 0.0f);
            ((b) arrayList.get(size)).a(rectF2, this.f28603l, true);
            rectF.union(rectF2);
        }
    }

    @Override // u.b, r.InterfaceC3204f
    public final <T> void g(T t10, @Nullable z.c<T> cVar) {
        super.g(t10, cVar);
        if (t10 == p.f23984w) {
            if (cVar == null) {
                this.f28615v = null;
                return;
            }
            o oVar = new o(null, cVar);
            this.f28615v = oVar;
            b(oVar);
        }
    }

    @Override // u.b
    public final void j(Canvas canvas, Matrix matrix, int i10) {
        RectF rectF = this.f28618y;
        e eVar = this.f28605n;
        rectF.set(0.0f, 0.0f, eVar.f28635o, eVar.f28636p);
        matrix.mapRect(rectF);
        boolean z4 = this.f28604m.f23940q;
        ArrayList arrayList = this.f28616w;
        boolean z7 = z4 && arrayList.size() > 1 && i10 != 255;
        if (z7) {
            Paint paint = this.f28619z;
            paint.setAlpha(i10);
            y.g.e(canvas, paint, rectF);
        } else {
            canvas.save();
        }
        if (z7) {
            i10 = 255;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (!rectF.isEmpty() ? canvas.clipRect(rectF) : true) {
                ((b) arrayList.get(size)).c(canvas, matrix, i10);
            }
        }
        canvas.restore();
        C2931c.a();
    }

    @Override // u.b
    public final void n(C3203e c3203e, int i10, ArrayList arrayList, C3203e c3203e2) {
        int i11 = 0;
        while (true) {
            ArrayList arrayList2 = this.f28616w;
            if (i11 >= arrayList2.size()) {
                return;
            }
            ((b) arrayList2.get(i11)).f(c3203e, i10, arrayList, c3203e2);
            i11++;
        }
    }

    @Override // u.b
    public final void o(@FloatRange(from = 0.0d, to = Contrast.RATIO_MIN) float f10) {
        super.o(f10);
        AbstractC3123a<Float, Float> abstractC3123a = this.f28615v;
        e eVar = this.f28605n;
        if (abstractC3123a != null) {
            C2932d c2932d = this.f28604m.b;
            f10 = ((abstractC3123a.f().floatValue() * eVar.b.f23915m) - eVar.b.f23913k) / ((c2932d.f23914l - c2932d.f23913k) + 0.01f);
        }
        float f11 = eVar.f28633m;
        if (f11 != 0.0f) {
            f10 /= f11;
        }
        if (this.f28615v == null) {
            C2932d c2932d2 = eVar.b;
            f10 -= eVar.f28634n / (c2932d2.f23914l - c2932d2.f23913k);
        }
        ArrayList arrayList = this.f28616w;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            ((b) arrayList.get(size)).o(f10);
        }
    }

    public final boolean p() {
        if (this.f28614B == null) {
            ArrayList arrayList = this.f28616w;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                b bVar = (b) arrayList.get(size);
                if (bVar instanceof g) {
                    if (bVar.k()) {
                        this.f28614B = Boolean.TRUE;
                        return true;
                    }
                } else if ((bVar instanceof c) && ((c) bVar).p()) {
                    this.f28614B = Boolean.TRUE;
                    return true;
                }
            }
            this.f28614B = Boolean.FALSE;
        }
        return this.f28614B.booleanValue();
    }
}
