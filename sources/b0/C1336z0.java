package b0;

import A.C0542c0;
import A.N2;
import android.text.TextUtils;
import android.util.Range;
import androidx.annotation.NonNull;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;
import w7.C3593b;

/* JADX INFO: renamed from: b0.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1336z0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f11329a;
    public c b;

    /* JADX INFO: renamed from: b0.z0$a */
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11330a;
        public int b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11331c;
        public Range<Float> d;

        @NonNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("LenInfo{LensTag = ");
            sb2.append(this.f11330a);
            sb2.append(", LensCameraId = ");
            sb2.append(this.f11331c);
            sb2.append(", LensZoomRange = ");
            sb2.append(this.d);
            sb2.append(", DisplayName = ");
            return C0542c0.k(sb2, "}", this.b);
        }
    }

    /* JADX INFO: renamed from: b0.z0$b */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f11332a;
        public float b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f11333c;
    }

    /* JADX INFO: renamed from: b0.z0$c */
    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public LinkedHashMap f11334a;

        public final HashMap<String, a> a() {
            LinkedHashMap linkedHashMap = this.f11334a;
            return linkedHashMap == null ? new HashMap<>() : linkedHashMap;
        }
    }

    public static void h(LinkedHashMap linkedHashMap, boolean z4, boolean z7) {
        boolean z10 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.R6()) {
            c3593b.G1();
        }
        if (c3593b.e.F4()) {
            a aVar = new a();
            aVar.f11330a = "ultra";
            aVar.b = O9.f.pref_camera_zoom_mode_entry_ultra_abbr;
            aVar.f11331c = F3.f.T().A();
            linkedHashMap.put("ultra", aVar);
        }
        a aVar2 = new a();
        aVar2.f11330a = "wide";
        aVar2.b = O9.f.pref_camera_zoom_mode_entry_wide_abbr;
        aVar2.f11331c = F3.f.T().x();
        linkedHashMap.put("wide", aVar2);
        if (c3593b.a1() && F3.f.T().j() >= 0) {
            a aVar3 = new a();
            aVar3.f11330a = "tele";
            aVar3.b = O9.f.pref_camera_zoom_mode_entry_tele_abbr;
            aVar3.f11331c = F3.f.T().j();
            linkedHashMap.put("tele", aVar3);
        }
        c3593b.U0();
    }

    public static final float i(float[] fArr, float f10, boolean z4) {
        if (fArr == null) {
            return -1.0f;
        }
        int length = fArr.length - 1;
        float f11 = fArr[length];
        if (!z4) {
            if (f10 > f11) {
                float f12 = 0.8f * f10;
                if (f12 > f11) {
                    return -1.0f;
                }
                if (f12 < f11) {
                    return f11;
                }
            }
            while (length > 0) {
                if (f10 >= fArr[length]) {
                    break;
                }
                length--;
            }
            length = -1;
        } else {
            if (f10 >= f11) {
                return -1.0f;
            }
            length = 0;
            while (length < fArr.length) {
                if (f10 <= fArr[length]) {
                    break;
                }
                length++;
            }
            length = -1;
        }
        if (length == -1) {
            return -1.0f;
        }
        int length2 = fArr.length - 1;
        if (!z4) {
            length2 = length > 0 ? length - 1 : 0;
        } else if (length < length2) {
            length2 = length + 1;
        }
        return fArr[length2];
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static c j(int i10) {
        c cVar = new c();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        boolean zN4 = c3593b.e.N4();
        c3593b.V0();
        if (i10 == 164) {
            List<Float> listC = Wb.g.c();
            if (!com.android.camera.data.data.j.z(i10) || listC.size() <= 1) {
                h(linkedHashMap, true, zN4);
            } else {
                if (listC.contains(Float.valueOf(Wb.g.f())) && c3593b.e.F4()) {
                    a aVar = new a();
                    aVar.f11330a = "ultra";
                    aVar.b = O9.f.pref_camera_zoom_mode_entry_ultra_abbr;
                    aVar.f11331c = F3.f.T().A();
                    linkedHashMap.put("ultra", aVar);
                }
                a aVar2 = new a();
                aVar2.f11330a = "wide";
                aVar2.b = O9.f.pref_camera_zoom_mode_entry_wide_abbr;
                aVar2.f11331c = F3.f.T().x();
                linkedHashMap.put("wide", aVar2);
                if (listC.contains(Float.valueOf(Wb.g.d())) && F3.f.T().j() >= 0 && zN4) {
                    a aVar3 = new a();
                    aVar3.f11330a = "tele";
                    aVar3.b = O9.f.pref_camera_zoom_mode_entry_tele_abbr;
                    aVar3.f11331c = F3.f.T().j();
                    linkedHashMap.put("tele", aVar3);
                }
                if (listC.contains(Float.valueOf(Wb.g.e()))) {
                    c3593b.U0();
                }
            }
        } else if (i10 == 175) {
            a aVar4 = new a();
            aVar4.f11330a = "wide";
            aVar4.b = O9.f.pref_camera_zoom_mode_entry_wide_abbr;
            aVar4.f11331c = F3.f.T().x();
            linkedHashMap.put("wide", aVar4);
            c3593b.U0();
        } else if (i10 != 180) {
            h(linkedHashMap, false, zN4);
        }
        cVar.f11334a = linkedHashMap;
        return cVar;
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        this.f11329a = tVar2.b;
        int i10 = tVar2.f12821a;
        this.mCurrentMode = i10;
        if (i10 != 164 && i10 != 175 && i10 != 180 && i10 != 166 && i10 != 167) {
            this.b = null;
            return;
        }
        Log.d(this.TAG, "reInit(): mCameraId = " + this.f11329a + " mCurrentMode = " + this.mCurrentMode, new Object[0]);
        c cVarJ = j(this.mCurrentMode);
        this.b = cVarJ;
        HashMap<String, a> mapA = cVarJ.a();
        n(mapA);
        Iterator<a> it = mapA.values().iterator();
        while (it.hasNext()) {
            it.next().d = null;
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        c cVarJ = j(i10);
        if (this.b == null || i10 != this.mCurrentMode) {
            this.b = cVarJ;
            n(cVarJ.a());
            Log.d(this.TAG, "getCurrentModeItems(): mModeLensInfoItem is null or mode changed.", new Object[0]);
        } else {
            HashMap<String, a> mapA = cVarJ.a();
            HashMap<String, a> mapA2 = this.b.a();
            if (mapA2.isEmpty() || mapA.size() != mapA2.size()) {
                this.b = cVarJ;
                n(mapA);
                Log.d(this.TAG, "getCurrentModeItems(): items length changed.", new Object[0]);
            }
        }
        Iterator<com.android.camera.data.data.d> it = this.mItems.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(str, it.next().f12804p)) {
                return true;
            }
        }
        Log.d(this.TAG, N2.g("checkValueValid: invalid value: ", str), new Object[0]);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x025a A[PHI: r10
      0x025a: PHI (r10v4 b0.z0$b) = (r10v3 b0.z0$b), (r10v3 b0.z0$b), (r10v6 b0.z0$b), (r10v7 b0.z0$b) binds: [B:112:0x023f, B:120:0x0260, B:122:0x0267, B:116:0x0256] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:85:0x017c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final b g(float[] fArr, int i10, String str, float f10) {
        int i11;
        b bVar;
        int i12;
        float fI;
        i11 = 0;
        bVar = new b();
        str.getClass();
        switch (str) {
            case "DEFAULT":
                bVar.b = 1.0f;
                bVar.f11332a = "wide";
                break;
            case "ULTRA_TELE":
                if (this.f11329a != 0 || !F3.f.T().f2680a.G()) {
                    i11 = 1;
                    break;
                } else {
                    bVar.f11332a = "Standalone";
                    c cVar = this.b;
                    Objects.requireNonNull(cVar);
                    a aVar = cVar.a().get("Standalone");
                    if (aVar != null) {
                        bVar.b = ((Float) aVar.d.getLower()).floatValue();
                        break;
                    }
                }
                break;
            case "ULTRA_WIDE":
                if (this.f11329a == 0 && F3.f.T().f2680a.K()) {
                    bVar.f11332a = "ultra";
                    c cVar2 = this.b;
                    Objects.requireNonNull(cVar2);
                    a aVar2 = cVar2.a().get("ultra");
                    if (aVar2 != null) {
                        bVar.b = ((Float) aVar2.d.getLower()).floatValue();
                        break;
                    }
                }
                break;
            case "UP":
                float fI2 = i(fArr, f10, true);
                if (fI2 <= 0.0f) {
                    fI2 = 1.2f * f10;
                }
                bVar.b = fI2;
                o(bVar, fI2);
                break;
            case "MAX":
                bVar = k();
                break;
            case "MIN":
                bVar = l();
                break;
            case "DOWN":
                float fI3 = i(fArr, f10, false);
                if (fI3 <= 0.0f) {
                    fI3 = f10 * 0.8f;
                }
                bVar.b = fI3;
                o(bVar, fI3);
                break;
            case "MAIN":
                bVar.f11332a = "wide";
                c cVar3 = this.b;
                Objects.requireNonNull(cVar3);
                a aVar3 = cVar3.a().get("wide");
                Objects.requireNonNull(aVar3);
                bVar.b = ((Float) aVar3.d.getLower()).floatValue();
                break;
            case "TELE":
                if (this.f11329a == 0) {
                    if (F3.f.T().f2680a.y()) {
                        bVar.f11332a = "tele";
                        c cVar4 = this.b;
                        Objects.requireNonNull(cVar4);
                        a aVar4 = cVar4.a().get("tele");
                        if (aVar4 != null) {
                            bVar.b = ((Float) aVar4.d.getLower()).floatValue();
                            break;
                        }
                    } else if (F3.f.T().f2680a.G()) {
                        bVar.f11332a = "Standalone";
                        c cVar5 = this.b;
                        Objects.requireNonNull(cVar5);
                        a aVar5 = cVar5.a().get("Standalone");
                        if (aVar5 != null) {
                            bVar.b = ((Float) aVar5.d.getLower()).floatValue();
                            break;
                        }
                    }
                }
                break;
            default:
                if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_ADD)) {
                    String[] strArrSplit = str.split("_");
                    fI = f10 + (strArrSplit.length == 2 ? Float.parseFloat(strArrSplit[1]) : 5.0f);
                } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_SUB)) {
                    String[] strArrSplit2 = str.split("_");
                    float f11 = f10 - (strArrSplit2.length == 2 ? Float.parseFloat(strArrSplit2[1]) : 5.0f);
                    if (f11 <= 0.0f) {
                        fI = i(fArr, f10, false);
                        if (fI <= 0.0f) {
                            fI = f10 * 0.8f;
                        }
                    } else {
                        fI = f11;
                    }
                } else {
                    if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_MULTIPLY)) {
                        String[] strArrSplit3 = str.split("_");
                        fI = f10 * (strArrSplit3.length == 2 ? Float.parseFloat(strArrSplit3[1]) : 3.0f);
                    } else if (str.startsWith(com.android.camera.data.data.c.VALUE_SELECT_DIVIDE)) {
                        String[] strArrSplit4 = str.split("_");
                        fI = f10 / (strArrSplit4.length == 2 ? Float.parseFloat(strArrSplit4[1]) : 3.0f);
                    } else {
                        fI = Float.parseFloat(str);
                    }
                }
                float f12 = Float.parseFloat(formatFloatToString(fI));
                bVar.b = f12;
                o(bVar, f12);
                break;
        }
        if (i11 != 1) {
            b bVarK = k();
            b bVarL = l();
            float f13 = bVar.b;
            if (f13 > bVarK.b) {
                bVar = bVarK;
                i12 = !str.equals(com.android.camera.data.data.c.VALUE_SELECT_MAX) ? 2 : i11;
            } else if (f13 < bVarL.b) {
                bVar = bVarL;
                if (!str.equals(com.android.camera.data.data.c.VALUE_SELECT_MIN)) {
                    i12 = 3;
                }
            }
        }
        bVar.b = Float.parseFloat(formatFloatToString(bVar.b));
        bVar.f11333c = i12;
        return bVar;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentNextValue(int i10, boolean z4) {
        String componentValue = getComponentValue(i10);
        List<com.android.camera.data.data.d> list = this.mItems;
        for (int i11 = 0; i11 < list.size(); i11++) {
            String str = list.get(i11).f12804p;
            int iClamp = MathUtils.clamp(z4 ? i11 + 1 : i11 - 1, 0, list.size() - 1);
            if (str.equals(componentValue)) {
                return list.get(iClamp).f12804p;
            }
        }
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_lens_title;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "wide";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_zoom_mode_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 166 ? i10 != 175 ? i10 != 180 ? "pref_camera_manually_lens" : "pref_camera_pro_video_lens" : "pref_camera_pixel_lens" : "pref_camera_zoom_mode_key" : "pref_camera_cinemaster_lens";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyDualLens";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isEmpty() {
        c cVar = this.b;
        if (cVar == null) {
            return true;
        }
        cVar.a();
        return false;
    }

    public final b k() {
        Range<Float> range;
        b bVar = new b();
        c cVar = this.b;
        if (cVar != null) {
            HashMap<String, a> mapA = cVar.a();
            float f10 = 0.0f;
            for (String str : mapA.keySet()) {
                a aVar = mapA.get(str);
                if (aVar != null && (range = aVar.d) != null) {
                    float fFloatValue = ((Float) range.getUpper()).floatValue();
                    if (fFloatValue > f10) {
                        bVar.f11332a = str;
                        bVar.b = fFloatValue;
                        f10 = fFloatValue;
                    }
                }
            }
        }
        return bVar;
    }

    public final b l() {
        Range<Float> range;
        b bVar = new b();
        c cVar = this.b;
        if (cVar != null) {
            HashMap<String, a> mapA = cVar.a();
            float f10 = Float.MAX_VALUE;
            for (String str : mapA.keySet()) {
                a aVar = mapA.get(str);
                if (aVar != null && (range = aVar.d) != null) {
                    float fFloatValue = ((Float) range.getLower()).floatValue();
                    if (fFloatValue < f10) {
                        bVar.f11332a = str;
                        bVar.b = fFloatValue;
                        f10 = fFloatValue;
                    }
                }
            }
        }
        return bVar;
    }

    public final String m(String str) {
        int i10;
        List<com.android.camera.data.data.d> list = this.mItems;
        if (list == null || TextUtils.isEmpty(str)) {
            i10 = -1;
        } else {
            i10 = 0;
            while (i10 < list.size()) {
                if (TextUtils.equals(list.get(i10).f12804p, str)) {
                    break;
                }
                i10++;
            }
            i10 = -1;
        }
        List<com.android.camera.data.data.d> list2 = this.mItems;
        if (list2 == null) {
            return "wide";
        }
        return list2.get(i10 != list2.size() + (-1) ? i10 + 1 : 0).f12804p;
    }

    public final void n(HashMap<String, a> map) {
        this.mItems = (List) new ArrayList(map.values()).stream().map(new L0.J(this, 1)).collect(Collectors.toList());
    }

    public final void o(b bVar, float f10) {
        c cVar = this.b;
        a aVar = null;
        if (cVar != null) {
            for (a aVar2 : cVar.a().values()) {
                Range<Float> range = aVar2.d;
                if (range != null && range.contains(Float.valueOf(f10)) && (aVar == null || ((Float) range.getUpper()).floatValue() > ((Float) aVar.d.getUpper()).floatValue())) {
                    aVar = aVar2;
                }
            }
        }
        if (aVar != null) {
            bVar.f11332a = aVar.f11330a;
        }
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.setComponentValue(i10, "wide");
    }
}
