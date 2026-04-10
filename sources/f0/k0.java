package f0;

import A3.H2;
import P5.C0998h;
import android.util.Pair;
import android.util.SparseArray;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import f0.w0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import s0.C3290b;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
@JacocoIgnore(ignore = false, key = "isSupportedSwitchZoomButton", type = 0)
public final class k0 extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21891a;
    public int[] b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f21892c;
    public float[] d;
    public final float[] e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public boolean f21893f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f21894g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final SparseArray<List<com.android.camera.data.data.d>> f21895h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final SparseArray<int[]> f21896i;

    public k0(s0 s0Var) {
        super(s0Var);
        this.e = new float[8];
        this.f21894g = new CopyOnWriteArrayList();
        this.f21895h = new SparseArray<>();
        this.f21896i = new SparseArray<>();
    }

    public static float i(int i10) {
        return Math.round(C0998h.o(F3.f.T().O(i10)));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX DEBUG: Multi-variable search result rejected for r5v9, resolved type: boolean */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        int i10;
        int i11;
        SparseArray<List<com.android.camera.data.data.d>> sparseArray;
        int i12;
        int i13 = 1;
        w0.a aVar2 = aVar;
        int i14 = aVar2.f12821a;
        this.mCurrentMode = i14;
        this.f21891a = aVar2.b;
        this.mCapabilities = aVar2.f12822c;
        this.f21892c = null;
        this.d = null;
        if (isSupportMode(i14) && this.f21891a == 0) {
            SparseArray<List<com.android.camera.data.data.d>> sparseArray2 = this.f21895h;
            int i15 = 0;
            if (sparseArray2.get(this.mCurrentMode) != null) {
                o(this.mCurrentMode);
                Log.d(this.TAG, "current mode items has been initialized!", new Object[0]);
                return;
            }
            int iX = F3.f.T().x();
            if (iX < 0) {
                this.f21893f = true;
                Log.w(this.TAG, "wide camera is lost", new Object[0]);
                return;
            }
            float[] fArr = this.e;
            fArr[2] = 1.0f;
            fArr[3] = i(iX);
            int iA = F3.f.T().A();
            if (iA < 0) {
                Log.d(this.TAG, "ultraWide camera not support", new Object[0]);
            } else if (Wb.c.b().contains(21) || Wb.c.a().contains(Integer.valueOf(iA))) {
                this.f21893f = true;
                Log.w(this.TAG, "ultraWide camera is lost", new Object[0]);
                return;
            } else {
                fArr[0] = Wb.g.f9889a;
                fArr[1] = i(iA);
            }
            int iJ = F3.f.T().j();
            if (iJ < 0) {
                Log.d(this.TAG, "tele camera not support", new Object[0]);
            } else if (Wb.c.b().contains(20) || Wb.c.a().contains(Integer.valueOf(iJ))) {
                this.f21893f = true;
                Log.w(this.TAG, "tele camera is lost", new Object[0]);
                return;
            } else {
                fArr[4] = Wb.g.d();
                fArr[5] = i(iJ);
            }
            int iS = F3.f.T().s();
            if (iS < 0) {
                Log.d(this.TAG, "ultra tele camera not support", new Object[0]);
            } else if (Wb.c.b().contains(23) || Wb.c.a().contains(Integer.valueOf(iS))) {
                this.f21893f = true;
                Log.w(this.TAG, "ultra tele camera is lost", new Object[0]);
                return;
            } else {
                fArr[6] = Wb.g.e();
                fArr[7] = i(iS);
            }
            o(this.mCurrentMode);
            boolean z4 = C3593b.f29847h;
            SparseArray sparseArray3 = (SparseArray) ((HashMap) C3593b.C0436b.f29857a.e.b1()).get(Integer.valueOf(this.mCurrentMode));
            if (sparseArray3 != null) {
                int iKeyAt = sparseArray3.keyAt(sparseArray3.size() - 1);
                this.b = new int[iKeyAt + 1];
                for (int i16 = 0; i16 <= iKeyAt; i16++) {
                    this.b[i16] = -1;
                }
                CopyOnWriteArrayList copyOnWriteArrayList = this.f21894g;
                copyOnWriteArrayList.clear();
                int i17 = 0;
                while (i17 < sparseArray3.size()) {
                    String[] strArr = (String[]) sparseArray3.valueAt(i17);
                    int length = strArr.length;
                    int i18 = i15;
                    while (i18 < length) {
                        String str = strArr[i18];
                        if (!str.contains("mm")) {
                            i10 = i18;
                            i11 = length;
                            sparseArray = sparseArray2;
                            int iKeyAt2 = sparseArray3.keyAt(i17);
                            float f10 = Float.parseFloat(str);
                            int length2 = fArr.length - 2;
                            while (true) {
                                if (length2 < 0) {
                                    break;
                                }
                                float f11 = fArr[length2];
                                if (f11 > 0.1f && f10 >= f11) {
                                    g(length2 / 2, iKeyAt2, f10, Math.round((f10 / f11) * fArr[length2 + 1]), false);
                                    break;
                                }
                                length2 -= 2;
                            }
                        } else {
                            int iKeyAt3 = sparseArray3.keyAt(i17);
                            String[] strArrSplit = str.split("-");
                            if (strArrSplit.length > i13) {
                                str = strArrSplit[strArrSplit.length - i13];
                                i12 = i13;
                            } else {
                                i12 = 0;
                            }
                            float f12 = Integer.parseInt(str.replace("mm", ""));
                            int length3 = fArr.length - 2;
                            while (true) {
                                if (length3 < 0) {
                                    i10 = i18;
                                    i11 = length;
                                    sparseArray = sparseArray2;
                                    break;
                                }
                                float f13 = fArr[length3 + 1];
                                if (f13 <= 0.1f || f12 < f13) {
                                    length3 -= 2;
                                    i18 = i18;
                                    f12 = f12;
                                    sparseArray2 = sparseArray2;
                                    length = length;
                                } else {
                                    sparseArray = sparseArray2;
                                    float fZ = Ag.a.z((float) (Math.round(((double) ((f12 / f13) * fArr[length3])) * 10.0d) / 10.0d));
                                    if (com.android.camera.data.data.h.Q0(this.mCurrentMode) && !C0998h.z1()) {
                                        fZ = Math.round(((b0) Z.a.i().v(b0.class)).o(fZ) * 10.0f) / 10.0f;
                                    }
                                    if (i12 != 0) {
                                        fZ = Ag.a.z(Float.parseFloat(strArrSplit[0]));
                                    }
                                    i10 = i18;
                                    i11 = length;
                                    g(length3 / 2, iKeyAt3, fZ, f12, i12);
                                }
                            }
                        }
                        i18 = i10 + 1;
                        i13 = 1;
                        sparseArray2 = sparseArray;
                        length = i11;
                    }
                    i17 += i13;
                    i15 = 0;
                }
                sparseArray2.put(this.mCurrentMode, new ArrayList(copyOnWriteArrayList));
                this.f21896i.put(this.mCurrentMode, Arrays.stream(this.b).toArray());
            }
        }
    }

    public final void g(int i10, int i11, float f10, float f11, boolean z4) {
        float fRound;
        CopyOnWriteArrayList copyOnWriteArrayList = this.f21894g;
        if (i10 == 2 || i10 == 3) {
            if (z4) {
                fRound = f11;
            } else {
                float[] fArr = this.d;
                if (fArr != null && this.f21892c.length == fArr.length) {
                    fRound = 0.1f;
                    int i12 = 0;
                    while (true) {
                        float[] fArr2 = this.f21892c;
                        if (i12 >= fArr2.length) {
                            break;
                        }
                        if (Float.compare(fArr2[i12], f10) == 0) {
                            float f12 = this.d[i12];
                            float[] fArr3 = this.e;
                            fRound = Math.round((f12 / fArr3[i10]) * fArr3[i10 + 1]);
                        }
                        i12++;
                    }
                } else {
                    fRound = 0.1f;
                }
                if (fRound <= 0.1f) {
                    fRound = f11 + (Math.round((f11 % 5.0f) + 2.0f) / 5);
                }
            }
            String strValueOf = String.valueOf(f10);
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = strValueOf;
            dVar.f12793c = i11;
            dVar.e = i10;
            dVar.f12794f = (int) f11;
            dVar.f12799k = (int) fRound;
            copyOnWriteArrayList.add(dVar);
        } else {
            String strValueOf2 = String.valueOf(f10);
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.d = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = strValueOf2;
            dVar2.f12793c = i11;
            dVar2.e = i10;
            int i13 = (int) f11;
            dVar2.f12794f = i13;
            dVar2.f12799k = i13;
            copyOnWriteArrayList.add(dVar2);
        }
        int[] iArr = this.b;
        if (iArr[i11] == -1) {
            iArr[i11] = copyOnWriteArrayList.size() - 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0190 A[PHI: r12
      0x0190: PHI (r12v13 java.lang.String) = (r12v12 java.lang.String), (r12v12 java.lang.String), (r12v15 java.lang.String), (r12v16 java.lang.String) binds: [B:85:0x0176, B:109:0x0190, B:95:0x019e, B:89:0x018c] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Pair<Integer, String> getComponentValueJudgeSelect(int i10, String str) {
        float f10;
        float f11;
        String defaultValue;
        int i11;
        int i12 = 3;
        float[] fArr = this.f21892c;
        if (fArr == null || fArr.length == 1) {
            return new Pair<>(1, str);
        }
        f10 = fArr[fArr.length - 1];
        f11 = fArr[0];
        str.getClass();
        switch (str) {
            case "DEFAULT":
                defaultValue = getDefaultValue(i10);
                i11 = 0;
                break;
            case "ULTRA_TELE":
            case "ULTRA_WIDE":
            case "MAIN":
            case "TELE":
                defaultValue = null;
                i11 = 1;
                break;
            case "UP":
                String componentValue = getComponentValue(i10);
                float fI = q0.i(this.f21892c, Float.parseFloat(componentValue), true);
                if (fI <= 0.0f) {
                    fI = Float.parseFloat(componentValue) * 1.2f;
                }
                defaultValue = formatFloatToString(fI);
                i11 = 0;
                break;
            case "MAX":
                defaultValue = String.valueOf(f10);
                i11 = 0;
                break;
            case "MIN":
                defaultValue = String.valueOf(f11);
                i11 = 0;
                break;
            case "DOWN":
                String componentValue2 = getComponentValue(i10);
                float fI2 = q0.i(this.f21892c, Float.parseFloat(componentValue2), false);
                if (fI2 <= 0.0f) {
                    fI2 = Float.parseFloat(componentValue2) * 0.8f;
                }
                defaultValue = formatFloatToString(fI2);
                i11 = 0;
                break;
            default:
                if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_ADD)) {
                    String[] strArrSplit = str.split("_");
                    defaultValue = formatFloatToString(Float.parseFloat(strArrSplit.length == 2 ? strArrSplit[1] : "5f") + Float.parseFloat(getComponentValue(i10)));
                } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_SUB)) {
                    String[] strArrSplit2 = str.split("_");
                    defaultValue = formatFloatToString(Float.parseFloat(getComponentValue(i10)) - Float.parseFloat(strArrSplit2.length == 2 ? strArrSplit2[1] : "5f"));
                } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_MULTIPLY)) {
                    String[] strArrSplit3 = str.split("_");
                    defaultValue = formatFloatToString(Float.parseFloat(strArrSplit3.length == 2 ? strArrSplit3[1] : "3f") * Float.parseFloat(getComponentValue(i10)));
                } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_DIVIDE)) {
                    String[] strArrSplit4 = str.split("_");
                    defaultValue = formatFloatToString(Float.parseFloat(getComponentValue(i10)) / Float.parseFloat(strArrSplit4.length == 2 ? strArrSplit4[1] : "3f"));
                } else {
                    defaultValue = str;
                }
                i11 = 0;
                break;
        }
        if (i11 != 1) {
            float fFloatValue = Float.valueOf(defaultValue).floatValue();
            if (fFloatValue > f10) {
                defaultValue = String.valueOf(f10);
                i12 = !str.equals(com.android.camera.data.data.c.VALUE_SELECT_MAX) ? 2 : i11;
            } else if (fFloatValue < f11) {
                defaultValue = String.valueOf(f11);
                if (str.equals(com.android.camera.data.data.c.VALUE_SELECT_MIN)) {
                }
            } else {
                for (float f12 : this.f21892c) {
                    if (Float.compare(f12, fFloatValue) != 0) {
                    }
                }
                i12 = 1;
            }
        }
        return new Pair<>(Integer.valueOf(i12), defaultValue);
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        String strValueOf;
        if (!(this.f21891a == 0) || i10 != 163) {
            return "1.0";
        }
        if (com.android.camera.data.data.h.A0(i10)) {
            return Float.toString(((Float) Wb.g.f9890c.getLower()).floatValue());
        }
        String strValueOf2 = String.valueOf(1.0f);
        String strK = com.android.camera.data.data.o.k();
        if (strK.equals("")) {
            int iRound = Math.round(Ag.a.z(C0998h.o(F3.f.T().O(F3.f.T().x()))));
            if (iRound == 0) {
                iRound = Integer.parseInt("23");
            }
            Z.a.f().q("pref_camera_main_back_default_focal", String.valueOf(iRound));
            strK = String.valueOf(iRound);
        }
        if (!isEmpty()) {
            strValueOf = String.valueOf(k(strK));
        } else {
            if (strK.equals("23")) {
                return strValueOf2;
            }
            strValueOf = String.valueOf(Ag.a.z((float) (Math.round(((double) (Float.parseFloat(strK) / Float.parseFloat("23"))) * 10.0d) / 10.0d)));
        }
        return strValueOf;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        SparseArray<List<com.android.camera.data.data.d>> sparseArray = this.f21895h;
        if (sparseArray.get(this.mCurrentMode) == null) {
            Log.e(this.TAG, "getItems(): List is empty!", new Object[0]);
        }
        return sparseArray.get(this.mCurrentMode) == null ? Collections.emptyList() : sparseArray.get(this.mCurrentMode);
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_zoom_focal_retain_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSwitchZoom";
    }

    public final String h(float f10) {
        if (getItems().isEmpty()) {
            return null;
        }
        for (com.android.camera.data.data.d dVar : getItems()) {
            if (Float.compare(f10, Float.parseFloat(dVar.f12804p)) == 0) {
                return String.valueOf(dVar.f12799k);
            }
        }
        Log.w(this.TAG, A.S.e(f10, "not found target focal by ratio = "), new Object[0]);
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isEmpty() {
        if (this.f21895h.get(this.mCurrentMode) != null && this.f21891a == 0) {
            return false;
        }
        Log.e(this.TAG, "List is empty!", new Object[0]);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000a  */
    @Override // com.android.camera.data.data.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean isSupportMode(int i10) {
        boolean z4;
        if (i10 != 163) {
            if (i10 == 171) {
                z4 = C0998h.A1(this.mCapabilities) || com.android.camera.data.data.h.Q0(i10);
                if (C3290b.Z()) {
                    z4 = false;
                }
            }
        } else if (!com.android.camera.data.data.j.X() && !com.android.camera.data.data.h.o0()) {
            z4 = true;
        }
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.d1(i10) && z4 && !this.f21893f;
    }

    public final int j(float f10, int i10, boolean z4) {
        int[] iArr = this.f21896i.get(this.mCurrentMode);
        if (iArr != null && iArr.length != 0) {
            ArrayList arrayList = new ArrayList(getItems());
            if (arrayList.isEmpty()) {
                return -1;
            }
            int i11 = -1;
            for (int length = iArr.length - 1; length >= 0; length--) {
                int i12 = iArr[length];
                if (i12 != -1) {
                    if (i12 < arrayList.size() && i12 > -1 && f10 >= Float.parseFloat(((com.android.camera.data.data.d) arrayList.get(i12)).f12804p)) {
                        if (i11 == -1 && f10 >= Float.parseFloat(((com.android.camera.data.data.d) H2.f(1, arrayList)).f12804p)) {
                            return -1;
                        }
                        if (i11 != -1 && iArr[i11] - 1 < arrayList.size()) {
                            int i13 = iArr[i11];
                            if (i13 - 1 > -1 && f10 >= Float.parseFloat(((com.android.camera.data.data.d) arrayList.get(i13 - 1)).f12804p)) {
                                return -1;
                            }
                        }
                        return z4 ? (i10 - length) - 1 : length;
                    }
                    i11 = length;
                }
            }
        }
        return -1;
    }

    public final float k(String str) {
        if (str == null || str.isEmpty()) {
            return 1.0f;
        }
        float f10 = Float.parseFloat(str);
        if (getItems().isEmpty()) {
            return 1.0f;
        }
        for (com.android.camera.data.data.d dVar : getItems()) {
            if (Float.compare(f10, dVar.f12794f) == 0) {
                return Float.parseFloat(dVar.f12804p);
            }
        }
        Log.w(this.TAG, A.S.e(f10, "not found target ratio by focal = "), new Object[0]);
        return 1.0f;
    }

    public final ArrayList l() {
        ArrayList arrayList = new ArrayList();
        if (!isEmpty()) {
            Iterator<com.android.camera.data.data.d> it = getItems().iterator();
            while (it.hasNext()) {
                if (1 == it.next().e) {
                    arrayList.add(Float.valueOf(r1.f12799k));
                }
            }
        }
        return arrayList;
    }

    public final boolean m(int i10) {
        int[] iArr = this.f21896i.get(this.mCurrentMode);
        return (iArr == null || i10 >= iArr.length || iArr[i10] == -1) ? false : true;
    }

    public final boolean n(int i10) {
        boolean z4 = (i10 != 163 || com.android.camera.data.data.j.X() || com.android.camera.data.data.h.o0()) ? false : true;
        boolean z7 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.d1(i10) && z4 && !this.f21893f;
    }

    public final void o(int i10) {
        float[] fArrK = com.android.camera.data.data.v.k();
        this.f21892c = fArrK;
        if (fArrK == null || fArrK.length == 0) {
            this.f21892c = com.android.camera.data.data.h.P(i10, false);
        } else {
            this.d = ((e0) Z.a.i().v(e0.class)).f21829f;
        }
        String str = this.TAG;
        StringBuilder sb2 = new StringBuilder(" displayZooms = ");
        sb2.append(Arrays.toString(this.f21892c));
        sb2.append(", actualZooms = ");
        Log.d(str, A.O.d(sb2, this.d), new Object[0]);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void reset(int i10) {
        super.setComponentValue(i10, getDefaultValue(i10));
    }
}
