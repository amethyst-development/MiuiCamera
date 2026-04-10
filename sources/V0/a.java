package V0;

import A.B2;
import A.C0644w3;
import H.m;
import V1.A;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.android.camera.effect.renders.C1472a;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import f6.C2338c;
import s0.C3294f;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public a(h hVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0368  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x036e  */
    @JacocoIgnore(ignore = false, key = "supportAIWatermark", type = 0)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(e eVar, boolean z4) {
        Rect rect;
        float[] fArr;
        int i10;
        int i11;
        int iMax;
        int i12;
        int i13;
        int i14;
        char c6;
        int i15;
        Rect rectI;
        LogK.i("AiWaterMarkProcessor", "apply effect For AIWatermark start");
        f fVar = eVar.b;
        m mVar = z4 ? fVar.f8897o : fVar.f8896n;
        if (mVar == null) {
            LogK.w("AiWaterMarkProcessor", "watermark item is null");
            return;
        }
        int width = eVar.f8877g.getWidth();
        int height = eVar.f8877g.getHeight();
        boolean z7 = C3294f.z();
        f fVar2 = eVar.b;
        if (z7) {
            Rect rectRemove = mVar.f3236o.remove(Long.valueOf(fVar2.f8886a));
            if (rectRemove == null) {
                rectRemove = mVar.f3232k;
            }
            Log.d("AiWaterMarkProcessor", B2.f(rectRemove, "applyAIWatermark -> "), new Object[0]);
            rect = new Rect(rectRemove);
        } else {
            rect = eVar.f8884n;
        }
        int i16 = mVar.b;
        boolean z10 = i16 == 11 || i16 == 12;
        int[] iArrB = D5.f.b(fVar2.f8886a, mVar);
        if (iArrB[0] == iArrB[2] || iArrB[1] == iArrB[3]) {
            LogK.w("AiWaterMarkProcessor", "bitmap size is error");
            return;
        }
        float[] fArrD = D5.f.d(width, height, rect);
        Bitmap bitmap = mVar.f3234m;
        try {
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            int i17 = eVar.f8880j;
            if (z10) {
                float fMin = Math.min(fArrD[0], fArrD[1]);
                fArr = fArrD;
                int iCeil = (int) Math.ceil((iArrB[2] - iArrB[0]) * fArr[1]);
                int[] iArr = {(int) Math.ceil(iArrB[1] * fArrD[0]), (int) Math.ceil(((rect.right - rect.left) - iArrB[2]) * fArr[1]), (int) Math.ceil((iArrB[3] - iArrB[1]) * fMin), iCeil};
                iArr[0] = (iArr[0] / 2) * 2;
                iArr[1] = (iArr[1] / 2) * 2;
                iArr[2] = (iArr[2] / 4) * 4;
                iArr[3] = (iCeil / 4) * 4;
                rectI = Ec.a.i(iArr);
                i15 = 0;
                i10 = i17;
            } else {
                fArr = fArrD;
                Rect rect2 = new Rect(rect);
                if (C3294f.z()) {
                    int[] iArr2 = (int[]) iArrB.clone();
                    if (i17 == 0) {
                        int i18 = rect.bottom - rect.top;
                        iArrB[0] = i18 - iArr2[3];
                        iArrB[1] = iArr2[0];
                        iArrB[2] = i18 - iArr2[1];
                        iArrB[3] = iArr2[2];
                        int i19 = rect2.right;
                        rect2.right = rect2.bottom;
                        rect2.bottom = i19;
                        int i20 = rect2.left;
                        rect2.left = rect2.top;
                        rect2.top = i20;
                    } else if (i17 == 180) {
                        iArrB[0] = iArr2[1];
                        int i21 = rect.right - rect.left;
                        iArrB[1] = i21 - iArr2[2];
                        iArrB[2] = iArr2[3];
                        iArrB[3] = i21 - iArr2[0];
                        int i22 = rect2.right;
                        rect2.right = rect2.bottom;
                        rect2.bottom = i22;
                        int i23 = rect2.left;
                        rect2.left = rect2.top;
                        rect2.top = i23;
                    } else if (i17 == 270) {
                        int i24 = rect.right - rect.left;
                        iArrB[0] = i24 - iArr2[2];
                        int i25 = rect.bottom - rect.top;
                        iArrB[1] = i25 - iArr2[3];
                        iArrB[2] = i24 - iArr2[0];
                        iArrB[3] = i25 - iArr2[1];
                    }
                }
                boolean z11 = fVar2.f8899q;
                boolean z12 = C3294f.z();
                int[] iArr3 = new int[4];
                float fMin2 = Math.min(fArr[0], fArr[1]);
                int i26 = ((i17 == 90 || i17 == 270) && z11 && !z12) ? 180 : 0;
                Log.d("WaterMarkUtil", C0644w3.i("distance = ", i26), new Object[0]);
                if (i26 != 180) {
                    iArr3[0] = (int) Math.ceil(iArrB[1] * fArr[0]);
                    i10 = i17;
                    iArr3[1] = (int) Math.ceil(((rect2.right - rect2.left) - iArrB[2]) * fArr[1]);
                    iArr3[2] = (int) Math.ceil((iArrB[3] - iArrB[1]) * fMin2);
                    iArr3[3] = (int) Math.ceil((iArrB[2] - iArrB[0]) * fMin2);
                } else {
                    i10 = i17;
                    iArr3[0] = (int) Math.ceil(((rect2.bottom - rect2.top) - iArrB[3]) * fArr[0]);
                    iArr3[1] = (int) Math.ceil(iArrB[0] * fArr[1]);
                    iArr3[2] = (int) Math.ceil((iArrB[3] - iArrB[1]) * fMin2);
                    iArr3[3] = (int) Math.ceil((iArrB[2] - iArrB[0]) * fMin2);
                }
                Log.d("WaterMarkUtil", A.g(new StringBuilder("getAIWatermarkRange before watermarkRange = "), iArr3), new Object[0]);
                if (fArr[0] - fArr[1] > 0.02f) {
                    iArr3[0] = iArr3[0] - ((int) (((Math.max(height, width) - (rect2.height() * fArr[1])) / 2.0f) * ((((iArrB[1] + iArrB[3]) / 2) - ((rect2.top + rect2.bottom) / 2)) / (rect2.height() / 2))));
                }
                float fAbs = Math.abs((Math.max(width2, height2) / Math.min(width2, height2)) - (Math.max(iArr3[2], iArr3[3]) / Math.min(iArr3[2], iArr3[3])));
                if (fAbs > 0.2f) {
                    LogK.i("WaterMarkUtil", "[AIWatermark] bitmap and range are not match gap is " + fAbs);
                    if (i10 == 90 || i10 == 270) {
                        i11 = 0;
                        iArr3[2] = (int) Math.ceil(Math.min(fArr[0], fArr[1]) * height2);
                        iArr3[3] = (int) Math.ceil(Math.min(fArr[0], fArr[1]) * width2);
                        iArr3[i11] = Math.max(iArr3[i11], i11);
                        iMax = Math.max(iArr3[1], i11);
                        iArr3[1] = iMax;
                        i12 = iArr3[i11];
                        i13 = iArr3[2];
                        if (i12 + i13 > width) {
                            iArr3[i11] = width - i13;
                        }
                        i14 = iArr3[3];
                        if (iMax + i14 > height) {
                            c6 = 1;
                            iArr3[1] = height - i14;
                        } else {
                            c6 = 1;
                        }
                        iArr3[i11] = (iArr3[i11] / 2) * 2;
                        iArr3[c6] = (iArr3[c6] / 2) * 2;
                        iArr3[2] = (i13 / 4) * 4;
                        iArr3[3] = (i14 / 4) * 4;
                        i15 = 0;
                        Log.d("WaterMarkUtil", A.g(new StringBuilder("getAIWatermarkRange after watermarkRange = "), iArr3), new Object[0]);
                        rectI = Ec.a.i(iArr3);
                    } else {
                        iArr3[2] = (int) Math.ceil(Math.min(fArr[0], fArr[1]) * width2);
                        iArr3[3] = (int) Math.ceil(Math.min(fArr[0], fArr[1]) * height2);
                        i11 = 0;
                        iArr3[i11] = Math.max(iArr3[i11], i11);
                        iMax = Math.max(iArr3[1], i11);
                        iArr3[1] = iMax;
                        i12 = iArr3[i11];
                        i13 = iArr3[2];
                        if (i12 + i13 > width) {
                        }
                        i14 = iArr3[3];
                        if (iMax + i14 > height) {
                        }
                        iArr3[i11] = (iArr3[i11] / 2) * 2;
                        iArr3[c6] = (iArr3[c6] / 2) * 2;
                        iArr3[2] = (i13 / 4) * 4;
                        iArr3[3] = (i14 / 4) * 4;
                        i15 = 0;
                        Log.d("WaterMarkUtil", A.g(new StringBuilder("getAIWatermarkRange after watermarkRange = "), iArr3), new Object[0]);
                        rectI = Ec.a.i(iArr3);
                    }
                } else {
                    i11 = 0;
                    iArr3[i11] = Math.max(iArr3[i11], i11);
                    iMax = Math.max(iArr3[1], i11);
                    iArr3[1] = iMax;
                    i12 = iArr3[i11];
                    i13 = iArr3[2];
                    if (i12 + i13 > width) {
                    }
                    i14 = iArr3[3];
                    if (iMax + i14 > height) {
                    }
                    iArr3[i11] = (iArr3[i11] / 2) * 2;
                    iArr3[c6] = (iArr3[c6] / 2) * 2;
                    iArr3[2] = (i13 / 4) * 4;
                    iArr3[3] = (i14 / 4) * 4;
                    i15 = 0;
                    Log.d("WaterMarkUtil", A.g(new StringBuilder("getAIWatermarkRange after watermarkRange = "), iArr3), new Object[0]);
                    rectI = Ec.a.i(iArr3);
                }
            }
            C1472a c1472a = new C1472a(width, height, i10);
            c1472a.f12979h = i15;
            c1472a.f12980i = i15;
            if (i10 == 90 || i10 == 270) {
                c1472a.f12979h = ((int) Math.ceil(bitmap.getWidth() * fArr[1])) & (-2);
                c1472a.f12980i = ((int) Math.ceil(bitmap.getHeight() * fArr[0])) & (-2);
            } else {
                c1472a.f12979h = ((int) Math.ceil(bitmap.getWidth() * fArr[i15])) & (-2);
                c1472a.f12980i = ((int) Math.ceil(bitmap.getHeight() * fArr[1])) & (-2);
            }
            C2338c c2338c = new C2338c(bitmap);
            c1472a.f12978g = c2338c;
            c2338c.f22035h = false;
            rectI.centerX();
            rectI.centerY();
            g.c(eVar, c1472a, rectI);
            c1472a.e();
        } catch (Exception unused) {
            Log.e("AiWaterMarkProcessor", "bitmap is null", new Object[0]);
        }
    }
}
