package f0;

import P5.C0996g;
import P5.C0998h;
import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import androidx.collection.SimpleArrayMap;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import w7.C3593b;
import y7.C3698a;

/* JADX INFO: loaded from: classes.dex */
public final class P extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final SparseArray<C3698a> f21771a;
    public final SimpleArrayMap<Float, Float> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public SparseArray<Float> f21772c;
    public boolean d;

    public P(s0 s0Var) {
        super(s0Var);
        this.f21771a = new SparseArray<>();
        this.b = new SimpleArrayMap<>();
        new HashMap();
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        float[] fArrP;
        int[] iArrF;
        com.android.camera.data.data.t tVar2 = tVar;
        SparseArray<Float> sparseArray = this.f21772c;
        if (sparseArray == null || sparseArray.size() == 0) {
            int i10 = tVar2.b;
            SparseArray<Float> sparseArray2 = new SparseArray<>();
            ArrayList arrayList = new ArrayList();
            if (i10 == 0) {
                boolean z4 = C3593b.f29847h;
                C3593b c3593b = C3593b.C0436b.f29857a;
                if (c3593b.e.F4()) {
                    arrayList.add(Integer.valueOf(F3.f.T().A()));
                }
                arrayList.add(Integer.valueOf(F3.f.T().x()));
                if (c3593b.a1() && F3.f.T().j() >= 0) {
                    arrayList.add(Integer.valueOf(F3.f.T().j()));
                }
                c3593b.U0();
            } else {
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.I();
            }
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                float fO = C0998h.o(F3.f.T().O(((Integer) arrayList.get(i11)).intValue()));
                if (fO == 0.0f) {
                    Log.d("ComponentRunningFocal", "initEquivalentFocalLength: get equivalentFocalLength is null", new Object[0]);
                } else {
                    sparseArray2.append(((Integer) arrayList.get(i11)).intValue(), Float.valueOf(fO));
                }
            }
            Log.d("ComponentRunningFocal", "initEquivalentFocalLength: mEquivalentFocalLengthValues=" + sparseArray2, new Object[0]);
            this.f21772c = sparseArray2;
            for (int i12 = 0; i12 < sparseArray2.size(); i12++) {
                int iKeyAt = sparseArray2.keyAt(i12);
                C0996g c0996gO = F3.f.T().O(iKeyAt);
                Float fValueAt = sparseArray2.valueAt(i12);
                fValueAt.getClass();
                float fZ = c0996gO == null ? 0.0f : c0996gO.z(0.0f);
                if (fZ == 0.0f && iKeyAt == F3.f.T().A()) {
                    fZ = Wb.g.f9889a;
                }
                if (fZ == 0.0f && iKeyAt == F3.f.T().x()) {
                    fZ = 1.0f;
                }
                this.b.put(fValueAt, Float.valueOf(fZ));
            }
        }
        this.d = false;
        if (tVar2.f12821a == 171) {
            this.d = tVar2.f12822c.p0();
        }
        SparseArray<C3698a> sparseArray3 = this.f21771a;
        sparseArray3.clear();
        int i13 = tVar2.f12821a;
        if (com.android.camera.module.L.m(i13)) {
            boolean z10 = C3593b.f29847h;
            C3593b.C0436b.f29857a.b();
            return;
        }
        if (i13 != 171 || this.d) {
            return;
        }
        b0 b0Var = (b0) Z.a.i().v(b0.class);
        if (b0Var.f21786a != null) {
            fArrP = b0Var.j();
            iArrF = b0Var.h();
        } else {
            fArrP = null;
            iArrF = null;
        }
        if (fArrP == null || fArrP.length == 0 || iArrF == null || iArrF.length == 0) {
            fArrP = com.android.camera.data.data.h.P(i13, false);
            boolean z11 = C3593b.f29847h;
            iArrF = C3593b.C0436b.f29857a.f(Z.a.f().K());
        }
        if (fArrP.length != iArrF.length) {
            Log.e("ComponentRunningFocal", "getZoomRatioSparseArray: invalid data! zoomArray = " + Arrays.toString(fArrP) + ", focalLengthArray = " + Arrays.toString(iArrF), new Object[0]);
        }
        int iMin = Math.min(fArrP.length, iArrF.length);
        for (int i14 = 0; i14 < iMin; i14++) {
            float f10 = fArrP[i14];
            int i15 = iArrF[i14];
            sparseArray3.put(i15, new C3698a(f10));
            Log.d("ComponentRunningFocal", "getZoomRatioSparseArray focalLength = " + i15 + " zoomRatio = " + f10, new Object[0]);
        }
    }

    public final float g(float f10) {
        SimpleArrayMap<Float, Float> simpleArrayMap;
        float fFloatValue;
        float fFloatValue2;
        int i10 = 0;
        while (true) {
            simpleArrayMap = this.b;
            if (i10 >= simpleArrayMap.size()) {
                fFloatValue = 0.0f;
                fFloatValue2 = 0.0f;
                break;
            }
            if (i10 == simpleArrayMap.size() - 1 || (f10 >= simpleArrayMap.valueAt(i10).floatValue() && f10 < simpleArrayMap.valueAt(i10 + 1).floatValue())) {
                break;
            }
            i10++;
        }
        fFloatValue = simpleArrayMap.valueAt(i10).floatValue();
        fFloatValue2 = simpleArrayMap.keyAt(i10).floatValue();
        if (fFloatValue != 0.0f) {
            return (f10 / fFloatValue) * fFloatValue2;
        }
        return 0.0f;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.accessibility_focal;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return Collections.emptyList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningFocal";
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00d5 A[PHI: r2
      0x00d5: PHI (r2v6 int) = (r2v1 int), (r2v3 int), (r2v4 int), (r2v8 int) binds: [B:85:0x0104, B:75:0x00ee, B:74:0x00e8, B:64:0x00d2] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, String> h(int i10, String str, float f10) {
        int i11;
        int i12;
        SparseArray<C3698a> sparseArray;
        float fKeyAt;
        int iKeyAt;
        int iKeyAt2;
        boolean z4;
        i11 = 3;
        i12 = -1;
        boolean z7 = (com.android.camera.module.L.m(i10) && C0998h.K2()) ? false : true;
        sparseArray = this.f21771a;
        if (sparseArray.size() > 0) {
            for (int i13 = 0; i13 < sparseArray.size(); i13++) {
                C3698a c3698aValueAt = sparseArray.valueAt(i13);
                if (f10 == (z7 ? c3698aValueAt.f30299a : c3698aValueAt.b)) {
                    fKeyAt = sparseArray.keyAt(i13);
                    break;
                }
            }
            fKeyAt = 0.0f;
        } else {
            fKeyAt = 0.0f;
        }
        iKeyAt = sparseArray.keyAt(0);
        iKeyAt2 = sparseArray.keyAt(sparseArray.size() - 1);
        str.getClass();
        switch (str) {
            case "UP":
                if (fKeyAt != 0.0f) {
                    if (fKeyAt == iKeyAt2) {
                        i11 = 2;
                        i12 = iKeyAt2;
                    } else {
                        i12 = i((int) fKeyAt, true);
                        i11 = 0;
                    }
                    break;
                } else {
                    break;
                }
                break;
            case "MAX":
                i11 = 0;
                i12 = iKeyAt2;
                break;
            case "MIN":
                i12 = iKeyAt;
                i11 = 0;
                break;
            case "DOWN":
                if (fKeyAt != 0.0f) {
                    if (fKeyAt == iKeyAt) {
                        i12 = iKeyAt;
                    } else {
                        i12 = i((int) fKeyAt, false);
                        i11 = 0;
                    }
                    break;
                } else {
                    break;
                }
                break;
            default:
                if (!str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_ADD) && !str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_SUB) && !str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_MULTIPLY) && !str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_DIVIDE)) {
                    int iIntValue = Integer.valueOf(str).intValue();
                    if (sparseArray.size() > 0) {
                        for (int i14 = 0; i14 < sparseArray.size(); i14++) {
                            int iKeyAt3 = sparseArray.keyAt(i14);
                            if (iIntValue == iKeyAt3) {
                                i12 = iKeyAt3;
                                z4 = true;
                                if (z4) {
                                    i11 = 0;
                                }
                            }
                        }
                        z4 = false;
                        if (z4) {
                        }
                    } else {
                        z4 = false;
                        if (z4) {
                        }
                    }
                    break;
                }
                i11 = 1;
                break;
        }
        return new Pair<>(1, "");
    }

    public final int i(int i10, boolean z4) {
        SparseArray<C3698a> sparseArray;
        int i11 = 0;
        while (true) {
            sparseArray = this.f21771a;
            if (i11 >= sparseArray.size()) {
                i11 = -1;
                break;
            }
            if (sparseArray.keyAt(i11) == i10) {
                break;
            }
            i11++;
        }
        if (i11 < 0) {
            return -1;
        }
        int size = sparseArray.size() - 1;
        if (!z4) {
            size = i11 > 0 ? i11 - 1 : 0;
        } else if (i11 < size) {
            size = i11 + 1;
        }
        return sparseArray.keyAt(size);
    }
}
