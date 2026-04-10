package w;

import android.graphics.Color;
import android.graphics.PointF;
import java.io.IOException;
import java.util.ArrayList;
import t.C3360c;
import x.AbstractC3610b;

/* JADX INFO: loaded from: classes.dex */
public final class l implements H<C3360c> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f29801a;

    /* JADX DEBUG: Return type fixed from 'java.lang.Object' to match base method */
    @Override // w.H
    public final C3360c a(AbstractC3610b abstractC3610b, float f10) throws IOException {
        int i10;
        double d;
        ArrayList arrayList = new ArrayList();
        boolean z4 = abstractC3610b.j() == AbstractC3610b.EnumC0443b.f29976a;
        if (z4) {
            abstractC3610b.a();
        }
        while (abstractC3610b.e()) {
            arrayList.add(Float.valueOf((float) abstractC3610b.g()));
        }
        if (z4) {
            abstractC3610b.c();
        }
        if (this.f29801a == -1) {
            this.f29801a = arrayList.size() / 4;
        }
        int i11 = this.f29801a;
        float[] fArr = new float[i11];
        int[] iArr = new int[i11];
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            i10 = this.f29801a * 4;
            if (i12 >= i10) {
                break;
            }
            int i15 = i12 / 4;
            double dFloatValue = ((Float) arrayList.get(i12)).floatValue();
            int i16 = i12 % 4;
            if (i16 == 0) {
                fArr[i15] = (float) dFloatValue;
            } else if (i16 == 1) {
                i13 = (int) (dFloatValue * 255.0d);
            } else if (i16 == 2) {
                i14 = (int) (dFloatValue * 255.0d);
            } else if (i16 == 3) {
                iArr[i15] = Color.argb(255, i13, i14, (int) (dFloatValue * 255.0d));
            }
            i12++;
        }
        C3360c c3360c = new C3360c(fArr, iArr);
        if (arrayList.size() > i10) {
            int size = (arrayList.size() - i10) / 2;
            double[] dArr = new double[size];
            double[] dArr2 = new double[size];
            int i17 = 0;
            while (i10 < arrayList.size()) {
                if (i10 % 2 == 0) {
                    dArr[i17] = ((Float) arrayList.get(i10)).floatValue();
                } else {
                    dArr2[i17] = ((Float) arrayList.get(i10)).floatValue();
                    i17++;
                }
                i10++;
            }
            int i18 = 0;
            while (true) {
                int[] iArr2 = c3360c.b;
                if (i18 >= iArr2.length) {
                    break;
                }
                int i19 = iArr2[i18];
                double d10 = c3360c.f28381a[i18];
                int i20 = 1;
                while (true) {
                    if (i20 >= size) {
                        d = dArr2[size - 1] * 255.0d;
                        break;
                    }
                    int i21 = i20 - 1;
                    double d11 = dArr[i21];
                    double d12 = dArr[i20];
                    if (d12 >= d10) {
                        double d13 = dArr2[i21];
                        double d14 = dArr2[i20];
                        PointF pointF = y.f.f30219a;
                        d = (((d14 - d13) * ((d10 - d11) / (d12 - d11))) + d13) * 255.0d;
                        break;
                    }
                    i20++;
                }
                iArr2[i18] = Color.argb((int) d, Color.red(i19), Color.green(i19), Color.blue(i19));
                i18++;
            }
        }
        return c3360c;
    }
}
