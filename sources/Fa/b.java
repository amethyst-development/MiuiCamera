package Fa;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ArrayList f2835a;
    public ArrayList b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Paint f2836c;
    public float d;
    public Ea.a e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Ea.a f2837f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public a f2838g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Context f2839h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public double f2840i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f2841j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public RectF f2842k;

    public final void a(Canvas canvas) {
        int i10;
        int i11;
        int i12;
        b bVar;
        ArrayList arrayList;
        b bVar2 = this;
        ArrayList arrayList2 = bVar2.b;
        if (arrayList2 == null || arrayList2.size() < 1 || arrayList2.isEmpty()) {
            return;
        }
        int i13 = 0;
        while (i13 < arrayList2.size()) {
            Ea.a aVar = (Ea.a) arrayList2.get(i13);
            Paint paint = bVar2.f2836c;
            Ea.a aVar2 = bVar2.e;
            float f10 = aVar2.f2216a;
            float f11 = aVar.f2216a;
            if (f10 == f11 && aVar2.b == aVar.b) {
                arrayList = arrayList2;
                i10 = i13;
                bVar = bVar2;
            } else {
                double d = f10;
                double d10 = aVar2.b;
                double d11 = aVar2.f2217c;
                double d12 = f11;
                double d13 = aVar.b;
                i10 = i13;
                double d14 = aVar.f2217c;
                ArrayList arrayList3 = arrayList2;
                double dHypot = Math.hypot(d - d12, d10 - d13);
                if (paint.getStrokeWidth() < 6.0f) {
                    i12 = (int) (dHypot / 2.0d);
                    i11 = 1;
                } else {
                    i11 = 1;
                    i12 = (int) (dHypot / (paint.getStrokeWidth() > 60.0f ? 4.0d : 3.0d));
                }
                int i14 = i12 + i11;
                double d15 = i14;
                double d16 = (d12 - d) / d15;
                double d17 = (d13 - d10) / d15;
                double d18 = (d14 - d11) / d15;
                int i15 = 0;
                while (i15 < i14) {
                    RectF rectF = this.f2842k;
                    double d19 = d11 / 2.0d;
                    rectF.set((float) (d - d19), (float) (d10 - d19), (float) (d + d19), (float) (d10 + d19));
                    canvas.drawOval(rectF, paint);
                    d += d16;
                    d10 += d17;
                    d11 += d18;
                    i15++;
                    i14 = i14;
                    arrayList3 = arrayList3;
                }
                bVar = this;
                arrayList = arrayList3;
                aVar = aVar;
            }
            bVar.e = aVar;
            bVar2 = bVar;
            i13 = i10 + 1;
            arrayList2 = arrayList;
        }
        arrayList2.clear();
    }
}
