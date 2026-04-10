package f0;

import P5.C0996g;
import P5.C0998h;
import android.util.Size;
import b0.C1288b;
import com.android.camera.log.Log;
import f0.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import w9.C3596a;

/* JADX INFO: loaded from: classes.dex */
public final class b0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C3596a f21786a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        this.f21786a = aVar.f12822c.o();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Size g(String sizeRatioStr, float f10, boolean z4) {
        int i10;
        kotlin.jvm.internal.l.f(sizeRatioStr, "sizeRatioStr");
        if (this.f21786a == null) {
            return null;
        }
        switch (sizeRatioStr.hashCode()) {
            case 50858:
                if (sizeRatioStr.equals("1x1")) {
                    i10 = 3;
                } else if (Arrays.asList(Arrays.copyOf(C1288b.f11254a, 17)).contains(sizeRatioStr)) {
                    i10 = 2;
                } else {
                    i10 = 0;
                }
                break;
            case 52781:
                if (sizeRatioStr.equals("3x2")) {
                    i10 = 4;
                    break;
                }
                break;
            case 53743:
                if (sizeRatioStr.equals("4x3")) {
                }
                break;
            case 1515430:
                if (sizeRatioStr.equals("16x9")) {
                    i10 = 1;
                    break;
                }
                break;
        }
        if (z4) {
            f10 = o(f10);
        }
        C3596a c3596a = this.f21786a;
        kotlin.jvm.internal.l.c(c3596a);
        int size = c3596a.f29875h.size();
        for (int i11 = 0; i11 < size; i11++) {
            C3596a c3596a2 = this.f21786a;
            kotlin.jvm.internal.l.c(c3596a2);
            w9.b bVar = c3596a2.f29875h.get(i11);
            if (f10 >= bVar.f29886a && f10 <= bVar.b) {
                return (Size) bVar.f29892j.get(Integer.valueOf(i10));
            }
        }
        C3596a c3596a3 = this.f21786a;
        kotlin.jvm.internal.l.c(c3596a3);
        return (Size) c3596a3.f29875h.get(0).f29892j.get(0);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return null;
    }

    public final int[] h() {
        C3596a c3596a = this.f21786a;
        if (c3596a == null) {
            return new int[0];
        }
        kotlin.jvm.internal.l.c(c3596a);
        int[] iArr = new int[c3596a.f29873f];
        C3596a c3596a2 = this.f21786a;
        kotlin.jvm.internal.l.c(c3596a2);
        int size = c3596a2.f29875h.size();
        for (int i10 = 0; i10 < size; i10++) {
            C3596a c3596a3 = this.f21786a;
            kotlin.jvm.internal.l.c(c3596a3);
            iArr[i10] = (int) c3596a3.f29875h.get(i10).f29887c;
        }
        return iArr;
    }

    public final float[] i() {
        float[] fArr = new float[l()];
        if (this.f21786a == null) {
            return fArr;
        }
        int iL = l();
        for (int i10 = 0; i10 < iL; i10++) {
            C3596a c3596a = this.f21786a;
            kotlin.jvm.internal.l.c(c3596a);
            fArr[i10] = c3596a.f29875h.get(i10).b;
        }
        return fArr;
    }

    public final float[] j() {
        float[] fArr = new float[l()];
        if (this.f21786a == null) {
            return fArr;
        }
        int iL = l();
        for (int i10 = 0; i10 < iL; i10++) {
            C3596a c3596a = this.f21786a;
            kotlin.jvm.internal.l.c(c3596a);
            fArr[i10] = c3596a.f29875h.get(i10).f29886a;
        }
        return fArr;
    }

    public final ArrayList<Integer> k() {
        C3596a c3596a = this.f21786a;
        if (c3596a == null) {
            return null;
        }
        kotlin.jvm.internal.l.c(c3596a);
        return c3596a.f29875h.get(0).f29888f;
    }

    public final int l() {
        C3596a c3596a = this.f21786a;
        if (c3596a == null) {
            return 0;
        }
        kotlin.jvm.internal.l.c(c3596a);
        return c3596a.f29873f;
    }

    public final float[] m(boolean z4) {
        float[] fArrJ;
        HashMap map = (HashMap) (z4 ? P5.O.f6819n : P5.O.f6821p).d();
        C0996g c0996gO = F3.f.T().O(F3.f.T().A());
        if (!C0998h.w1(c0996gO) && map.isEmpty()) {
            return new float[0];
        }
        if (C0998h.w1(c0996gO)) {
            fArrJ = j();
            String str = this.TAG;
            String string = Arrays.toString(fArrJ);
            kotlin.jvm.internal.l.e(string, "toString(...)");
            Log.d(str, "getPortraitMultiZoomValues result: ".concat(string), new Object[0]);
            if (fArrJ.length > 0 && fArrJ.length < 2) {
                fArrJ = new float[]{j()[0], i()[0]};
            }
        } else {
            int size = map.size();
            float[] fArr = new float[size];
            Iterator it = map.keySet().iterator();
            for (int i10 = 0; i10 < size; i10++) {
                fArr[i10] = ((Number) it.next()).floatValue();
            }
            fArrJ = fArr;
        }
        Arrays.sort(fArrJ);
        return fArrJ;
    }

    public final ArrayList<Float> n() {
        ArrayList<Float> arrayList = new ArrayList<>();
        if (this.f21786a == null) {
            return arrayList;
        }
        int[] iArr = new int[l()];
        int iL = l();
        for (int i10 = 0; i10 < iL; i10++) {
            C3596a c3596a = this.f21786a;
            kotlin.jvm.internal.l.c(c3596a);
            iArr[i10] = c3596a.f29875h.get(i10).e;
        }
        float[] fArrJ = j();
        int i11 = iArr[0];
        ArrayList arrayList2 = new ArrayList();
        int iL2 = l();
        for (int i12 = 0; i12 < iL2; i12++) {
            int i13 = iArr[i12];
            if (i13 != i11 && i11 != 0 && i13 != 0) {
                arrayList2.add(Integer.valueOf(i12));
            }
            i11 = iArr[i12];
        }
        Iterator it = arrayList2.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.l.e(next, "next(...)");
            arrayList.add(Float.valueOf(fArrJ[((Number) next).intValue()]));
        }
        return arrayList;
    }

    public final float o(float f10) {
        C3596a c3596a = this.f21786a;
        if (c3596a == null) {
            return f10;
        }
        kotlin.jvm.internal.l.c(c3596a);
        Iterator<w9.b> it = c3596a.f29875h.iterator();
        kotlin.jvm.internal.l.e(it, "iterator(...)");
        float f11 = -1.0f;
        float f12 = 0.0f;
        while (it.hasNext()) {
            w9.b next = it.next();
            float fAbs = (float) Math.abs(f10 - next.f29886a);
            if (fAbs < f11 || f11 < 0.0f) {
                f12 = next.f29886a;
                f11 = fAbs;
            }
        }
        return f12;
    }

    public final float p(float f10, boolean z4) {
        float f11 = 1.0f;
        float f12 = -1.0f;
        for (float f13 : m(z4)) {
            float fAbs = (float) Math.abs(f10 - f13);
            if (fAbs < f12 || f12 < 0.0f) {
                f11 = f13;
                f12 = fAbs;
            }
        }
        return f11;
    }

    public final boolean q() {
        C3596a c3596a = this.f21786a;
        if (c3596a == null || c3596a.f29875h.isEmpty()) {
            return false;
        }
        ArrayList<Integer> arrayListK = k();
        kotlin.jvm.internal.l.c(arrayListK);
        return arrayListK.contains(Integer.valueOf(Integer.parseInt("1000")));
    }
}
