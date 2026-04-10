package b0;

import A.C0535a3;
import P5.C0996g;
import P5.C0998h;
import android.text.TextUtils;
import android.util.Range;
import androidx.annotation.StringRes;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.Log;
import com.android.camera.log.LogUtil;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.basic.Global;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends com.android.camera.data.data.c implements com.android.camera.data.data.r<int[], int[]>, com.android.camera.data.data.k {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final Object[][] f11167k = {new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_auto_abbr), SessionDescription.SUPPORTED_SDP_VERSION}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_8000), "125000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_6400), "156250"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_5000), "200000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_4000), "250000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_3200), "312500"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_2500), "400000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_2000), "500000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_1600), "625000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_1250), "800000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_1000), "1000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_800), "1250000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_640), "1562500"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_500), "2000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_400), "2500000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_320), "3125000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_250), "4000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_200), "5000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_160), "6250000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_125), "8000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_100), "10000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_80), "12500000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_60), "16670000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_50), "20000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_40), "25000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_30), "33300000"}};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final Object[][] f11168l = {new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_25), "40000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_20), "50000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_15), "66700000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_13), "76900000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_10), "100000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_8), "125000000"}};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final Object[][] f11169m = {new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_6), "166700000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_5), "200000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_4), "250000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_0_3), "300000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_0_4), "400000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_0_5), "500000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_0_6), "600000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_0_8), "800000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_1s), "1000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_1_3), "1300000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_1_6), "1600000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_2s), "2000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_2_5), "2500000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_3_2), "3200000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_4s), "4000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_5s), "5000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_6s), "6000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_8s), "8000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_10s), "10000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_13s), "13000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_15s), "15000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_20s), "20000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_25s), "25000000000"}, new Object[]{Integer.valueOf(O9.f.pref_camera_exposuretime_entry_30s), "30000000000"}};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11170a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f11171c;
    public C0996g d;
    public boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f11172f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int[] f11173g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11176j;

    public static com.android.camera.data.data.d[] g(Object[][] objArr) {
        com.android.camera.data.data.d[] dVarArr = new com.android.camera.data.data.d[objArr.length];
        for (int i10 = 0; i10 < objArr.length; i10++) {
            Object[] objArr2 = objArr[i10];
            String str = (String) objArr2[1];
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12799k = -1;
            dVar.f12814z = 0;
            dVar.f12804p = str;
            dVar.f12799k = ((Integer) objArr2[0]).intValue();
            dVarArr[i10] = dVar;
        }
        return dVarArr;
    }

    public static boolean l(int[] iArr) {
        return (iArr == null || iArr.length <= 1 || iArr[0] == 0 || iArr[1] == 0) ? false : true;
    }

    public static boolean n(int i10) {
        boolean zG = ((V) Z.a.a().v(V.class)).g(i10);
        boolean z4 = !zG;
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h) {
            return (zG || d02.i()) ? false : true;
        }
        return z4;
    }

    @Override // com.android.camera.data.data.r
    public final boolean a() {
        return this.e;
    }

    @Override // com.android.camera.data.data.r
    public final String b(int i10) {
        if (this.e) {
            return h(this.f11173g, this.f11172f);
        }
        int valueDisplayString = getValueDisplayString(i10);
        if (valueDisplayString >= 0) {
            return Global.getContext().getString(valueDisplayString);
        }
        long j10 = Long.parseLong(getComponentValue(i10));
        return h(C0535a3.l(j10), j10);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    @Override // com.android.camera.data.data.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.d[] dVarArrK;
        D0 d02;
        com.android.camera.data.data.t tVar2 = tVar;
        this.d = tVar2.f12822c;
        if (isSupportMode(tVar2.f12821a)) {
            this.f11171c = !n(tVar2.f12821a);
            int i10 = tVar2.f12821a;
            C0996g c0996g = tVar2.f12822c;
            ArrayList arrayList = new ArrayList();
            if (i10 == 167 || i10 == 180 || i10 == 164 || i10 == 169) {
                Range<Long> rangeR = C0998h.r(c0996g);
                if (i10 == 164) {
                    dVarArrK = k(i10);
                    d02 = (D0) Z.a.a().v(D0.class);
                    if (d02.l() || !d02.k()) {
                        arrayList.add(dVarArrK[0]);
                    }
                    if (rangeR != null) {
                        boolean z4 = C3593b.f29847h;
                        Range<Long> rangeJ = C3593b.C0436b.f29857a.j(i10);
                        long jMax = Math.max(((Long) rangeR.getLower()).longValue(), ((Long) rangeJ.getLower()).longValue());
                        long jMin = Math.min(((Long) rangeR.getUpper()).longValue(), ((Long) rangeJ.getUpper()).longValue());
                        for (int i11 = 1; i11 < dVarArrK.length; i11++) {
                            com.android.camera.data.data.d dVar = dVarArrK[i11];
                            long j10 = Long.parseLong(dVar.f12804p);
                            if (jMax <= j10 && j10 <= jMin) {
                                arrayList.add(dVar);
                            }
                        }
                    }
                } else {
                    if (i10 == 169) {
                        dVarArrK = i();
                    } else if (i10 != 180) {
                        dVarArrK = j();
                    }
                    d02 = (D0) Z.a.a().v(D0.class);
                    if (d02.l()) {
                        arrayList.add(dVarArrK[0]);
                        if (rangeR != null) {
                        }
                    }
                }
            }
            this.mItems = arrayList;
        } else {
            this.f11171c = true;
            this.mItems = Collections.unmodifiableList(Collections.emptyList());
        }
        int i12 = tVar2.f12821a;
        if (com.android.camera.data.data.r.d(i12)) {
            o(i12, getComponentValue(i12));
        } else {
            this.e = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0034  */
    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean checkValueValid(int i10, String str) {
        com.android.camera.data.data.d[] dVarArrK;
        C0996g c0996gP;
        Range<Long> rangeR;
        if (!TextUtils.isEmpty(str)) {
            if (i10 == 164) {
                dVarArrK = k(i10);
                c0996gP = this.d;
                if (c0996gP == null) {
                    c0996gP = F3.f.T().P();
                }
                rangeR = C0998h.r(c0996gP);
                if (rangeR != null) {
                    boolean z4 = C3593b.f29847h;
                    Range<Long> rangeJ = C3593b.C0436b.f29857a.j(i10);
                    long jMax = Math.max(((Long) rangeR.getLower()).longValue(), ((Long) rangeJ.getLower()).longValue());
                    long jMin = Math.min(((Long) rangeR.getUpper()).longValue(), ((Long) rangeJ.getUpper()).longValue());
                    for (com.android.camera.data.data.d dVar : dVarArrK) {
                        long j10 = Long.parseLong(dVar.f12804p);
                        if (jMax <= j10 && j10 <= jMin && dVar.f12804p.equals(str)) {
                            return true;
                        }
                    }
                }
            } else {
                if (i10 == 169) {
                    dVarArrK = i();
                } else if (i10 != 180) {
                    dVarArrK = j();
                }
                c0996gP = this.d;
                if (c0996gP == null) {
                }
                rangeR = C0998h.r(c0996gP);
                if (rangeR != null) {
                }
            }
        }
        Log.d(this.TAG, "checkValueValid: invalid value!", new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.f11171c;
    }

    @Override // com.android.camera.data.data.r
    public final String e(int i10) {
        if (this.mItems == null || this.mItems.size() < 2 || this.f11172f < Float.parseFloat(this.mItems.get(1).f12804p) || this.f11172f > Float.parseFloat(this.mItems.get(this.mItems.size() - 1).f12804p)) {
            return getDefaultValue(this.mCurrentMode);
        }
        for (int i11 = 0; i11 < this.mItems.size() - 1; i11++) {
            if (this.f11172f > Float.parseFloat(this.mItems.get(i11).f12804p)) {
                int i12 = i11 + 1;
                if (this.f11172f <= Float.parseFloat(this.mItems.get(i12).f12804p)) {
                    float f10 = (this.f11172f - Float.parseFloat(this.mItems.get(i11).f12804p)) / (Float.parseFloat(this.mItems.get(i12).f12804p) - Float.parseFloat(this.mItems.get(i11).f12804p));
                    if (i11 == 0 || f10 >= 0.5f) {
                        return this.mItems.get(i12).f12804p;
                    }
                    if (f10 < 0.5f) {
                        return this.mItems.get(i11).f12804p;
                    }
                } else {
                    continue;
                }
            }
        }
        return getDefaultValue(this.mCurrentMode);
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return this.f11171c ? getDefaultValue(i10) : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_et_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        D0 d02 = (D0) Z.a.a().v(D0.class);
        return (d02.l() && d02.k()) ? "33300000" : SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @StringRes
    @JacocoForceIgnore
    public final int getDefaultValueDisplayString(int i10) {
        D0 d02 = (D0) Z.a.a().v(D0.class);
        return (d02.l() && d02.k()) ? O9.f.pref_camera_exposuretime_entry_30 : O9.f.pref_camera_exposuretime_entry_auto_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_manual_exposure_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        D0 d02 = (D0) Z.a.a().v(D0.class);
        return i10 != 164 ? i10 != 169 ? i10 != 180 ? (d02.f11192h && d02.k()) ? "pref_qc_camera_exposuretime_key_shutter_priority" : "pref_qc_camera_exposuretime_key" : (d02.f11192h && d02.k()) ? "pref_qc_camera_pro_video_exposuretime_key_shutter_priority" : "pref_qc_camera_pro_video_exposuretime_key" : "pref_qc_camera_fastmotion_pro_exposuretime_key" : (d02.f11192h && d02.k()) ? "pref_qc_camera_cinemaster_pro_shutter_priority_exposuretime_key" : "pref_qc_camera_cinemaster_pro_exposuretime_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyET";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getValueDisplayString(int i10) {
        return getValueDisplayString(i10, getComponentValue(i10));
    }

    public final String h(int[] iArr, long j10) {
        if (this.mItems == null || this.mItems.size() < 3) {
            Log.d(this.TAG, "mItems is null  " + this.mItems, new Object[0]);
        } else {
            if (j10 > Long.parseLong(this.mItems.get(this.mItems.size() - 1).f12804p)) {
                return Global.getContext().getString(this.mItems.get(this.mItems.size() - 1).f12799k);
            }
            if (j10 < Long.parseLong(this.mItems.get(1).f12804p)) {
                return Global.getContext().getString(this.mItems.get(1).f12799k);
            }
        }
        if (!l(iArr)) {
            int[] iArrL = C0535a3.l(j10);
            return iArrL[0] + "/" + iArrL[1];
        }
        if (j10 >= 1000000000) {
            return A.M.e(j10 / 1000000000, "", new StringBuilder());
        }
        if (j10 <= 0) {
            return "1/2000";
        }
        return "1/" + (1000000000 / j10);
    }

    @JacocoIgnore(ignore = false, key = "isSupportFastMotionMode", type = 0)
    public final com.android.camera.data.data.d[] i() {
        boolean zC0 = com.android.camera.data.data.h.C0() | com.android.camera.data.data.h.f1(169);
        if (this.f11176j != null && this.b == zC0) {
            Log.d(this.TAG, "mFastmotionFullItems has exist", new Object[0]);
            return this.f11176j;
        }
        this.b = zC0;
        ArrayList arrayList = new ArrayList(Arrays.asList(g(f11167k)));
        if (!zC0) {
            arrayList.addAll(Arrays.asList(g(f11168l)));
            C3593b.C0436b.f29857a.e.getClass();
        }
        com.android.camera.data.data.d[] dVarArr = (com.android.camera.data.data.d[]) arrayList.toArray(new com.android.camera.data.data.d[0]);
        this.f11176j = dVarArr;
        return dVarArr;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180;
    }

    public final com.android.camera.data.data.d[] j() {
        A0 a02;
        if (this.f11174h != null) {
            Log.d(this.TAG, "mFullItems has exist", new Object[0]);
            return this.f11174h;
        }
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.E1() || c3593b.e.E6()) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
            dVar.f12799k = O9.f.pref_camera_exposuretime_entry_auto_abbr;
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = "125000";
            dVar2.f12799k = O9.f.pref_camera_exposuretime_entry_8000;
            com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
            dVar3.f12793c = -1;
            dVar3.d = -1;
            dVar3.e = -1;
            dVar3.f12794f = -1;
            dVar3.f12797i = -1;
            dVar3.f12798j = -1;
            dVar3.f12814z = 0;
            dVar3.f12804p = "156250";
            dVar3.f12799k = O9.f.pref_camera_exposuretime_entry_6400;
            com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
            dVar4.f12793c = -1;
            dVar4.d = -1;
            dVar4.e = -1;
            dVar4.f12794f = -1;
            dVar4.f12797i = -1;
            dVar4.f12798j = -1;
            dVar4.f12814z = 0;
            dVar4.f12804p = "200000";
            dVar4.f12799k = O9.f.pref_camera_exposuretime_entry_5000;
            com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
            dVar5.f12793c = -1;
            dVar5.d = -1;
            dVar5.e = -1;
            dVar5.f12794f = -1;
            dVar5.f12797i = -1;
            dVar5.f12798j = -1;
            dVar5.f12814z = 0;
            dVar5.f12804p = "250000";
            dVar5.f12799k = O9.f.pref_camera_exposuretime_entry_4000;
            com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
            dVar6.f12793c = -1;
            dVar6.d = -1;
            dVar6.e = -1;
            dVar6.f12794f = -1;
            dVar6.f12797i = -1;
            dVar6.f12798j = -1;
            dVar6.f12814z = 0;
            dVar6.f12804p = "312500";
            dVar6.f12799k = O9.f.pref_camera_exposuretime_entry_3200;
            com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
            dVar7.f12793c = -1;
            dVar7.d = -1;
            dVar7.e = -1;
            dVar7.f12794f = -1;
            dVar7.f12797i = -1;
            dVar7.f12798j = -1;
            dVar7.f12814z = 0;
            dVar7.f12804p = "400000";
            dVar7.f12799k = O9.f.pref_camera_exposuretime_entry_2500;
            com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
            dVar8.f12793c = -1;
            dVar8.d = -1;
            dVar8.e = -1;
            dVar8.f12794f = -1;
            dVar8.f12797i = -1;
            dVar8.f12798j = -1;
            dVar8.f12814z = 0;
            dVar8.f12804p = "500000";
            dVar8.f12799k = O9.f.pref_camera_exposuretime_entry_2000;
            com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
            dVar9.f12793c = -1;
            dVar9.d = -1;
            dVar9.e = -1;
            dVar9.f12794f = -1;
            dVar9.f12797i = -1;
            dVar9.f12798j = -1;
            dVar9.f12814z = 0;
            dVar9.f12804p = "625000";
            dVar9.f12799k = O9.f.pref_camera_exposuretime_entry_1600;
            com.android.camera.data.data.d dVar10 = new com.android.camera.data.data.d();
            dVar10.f12793c = -1;
            dVar10.d = -1;
            dVar10.e = -1;
            dVar10.f12794f = -1;
            dVar10.f12797i = -1;
            dVar10.f12798j = -1;
            dVar10.f12814z = 0;
            dVar10.f12804p = "800000";
            dVar10.f12799k = O9.f.pref_camera_exposuretime_entry_1250;
            com.android.camera.data.data.d dVar11 = new com.android.camera.data.data.d();
            dVar11.f12793c = -1;
            dVar11.d = -1;
            dVar11.e = -1;
            dVar11.f12794f = -1;
            dVar11.f12797i = -1;
            dVar11.f12798j = -1;
            dVar11.f12814z = 0;
            dVar11.f12804p = "1000000";
            dVar11.f12799k = O9.f.pref_camera_exposuretime_entry_1000;
            com.android.camera.data.data.d dVar12 = new com.android.camera.data.data.d();
            dVar12.f12793c = -1;
            dVar12.d = -1;
            dVar12.e = -1;
            dVar12.f12794f = -1;
            dVar12.f12797i = -1;
            dVar12.f12798j = -1;
            dVar12.f12814z = 0;
            dVar12.f12804p = "1250000";
            dVar12.f12799k = O9.f.pref_camera_exposuretime_entry_800;
            com.android.camera.data.data.d dVar13 = new com.android.camera.data.data.d();
            dVar13.f12793c = -1;
            dVar13.d = -1;
            dVar13.e = -1;
            dVar13.f12794f = -1;
            dVar13.f12797i = -1;
            dVar13.f12798j = -1;
            dVar13.f12814z = 0;
            dVar13.f12804p = "1562500";
            dVar13.f12799k = O9.f.pref_camera_exposuretime_entry_640;
            com.android.camera.data.data.d dVar14 = new com.android.camera.data.data.d();
            dVar14.f12793c = -1;
            dVar14.d = -1;
            dVar14.e = -1;
            dVar14.f12794f = -1;
            dVar14.f12797i = -1;
            dVar14.f12798j = -1;
            dVar14.f12814z = 0;
            dVar14.f12804p = "2000000";
            dVar14.f12799k = O9.f.pref_camera_exposuretime_entry_500;
            com.android.camera.data.data.d dVar15 = new com.android.camera.data.data.d();
            dVar15.f12793c = -1;
            dVar15.d = -1;
            dVar15.e = -1;
            dVar15.f12794f = -1;
            dVar15.f12797i = -1;
            dVar15.f12798j = -1;
            dVar15.f12814z = 0;
            dVar15.f12804p = "2500000";
            dVar15.f12799k = O9.f.pref_camera_exposuretime_entry_400;
            com.android.camera.data.data.d dVar16 = new com.android.camera.data.data.d();
            dVar16.f12793c = -1;
            dVar16.d = -1;
            dVar16.e = -1;
            dVar16.f12794f = -1;
            dVar16.f12797i = -1;
            dVar16.f12798j = -1;
            dVar16.f12814z = 0;
            dVar16.f12804p = "3125000";
            dVar16.f12799k = O9.f.pref_camera_exposuretime_entry_320;
            com.android.camera.data.data.d dVar17 = new com.android.camera.data.data.d();
            dVar17.f12793c = -1;
            dVar17.d = -1;
            dVar17.e = -1;
            dVar17.f12794f = -1;
            dVar17.f12797i = -1;
            dVar17.f12798j = -1;
            dVar17.f12814z = 0;
            dVar17.f12804p = "4000000";
            dVar17.f12799k = O9.f.pref_camera_exposuretime_entry_250;
            com.android.camera.data.data.d dVar18 = new com.android.camera.data.data.d();
            dVar18.f12793c = -1;
            dVar18.d = -1;
            dVar18.e = -1;
            dVar18.f12794f = -1;
            dVar18.f12797i = -1;
            dVar18.f12798j = -1;
            dVar18.f12814z = 0;
            dVar18.f12804p = "5000000";
            dVar18.f12799k = O9.f.pref_camera_exposuretime_entry_200;
            com.android.camera.data.data.d dVar19 = new com.android.camera.data.data.d();
            dVar19.f12793c = -1;
            dVar19.d = -1;
            dVar19.e = -1;
            dVar19.f12794f = -1;
            dVar19.f12797i = -1;
            dVar19.f12798j = -1;
            dVar19.f12814z = 0;
            dVar19.f12804p = "6250000";
            dVar19.f12799k = O9.f.pref_camera_exposuretime_entry_160;
            com.android.camera.data.data.d dVar20 = new com.android.camera.data.data.d();
            dVar20.f12793c = -1;
            dVar20.d = -1;
            dVar20.e = -1;
            dVar20.f12794f = -1;
            dVar20.f12797i = -1;
            dVar20.f12798j = -1;
            dVar20.f12814z = 0;
            dVar20.f12804p = "8000000";
            dVar20.f12799k = O9.f.pref_camera_exposuretime_entry_125;
            com.android.camera.data.data.d dVar21 = new com.android.camera.data.data.d();
            dVar21.f12793c = -1;
            dVar21.d = -1;
            dVar21.e = -1;
            dVar21.f12794f = -1;
            dVar21.f12797i = -1;
            dVar21.f12798j = -1;
            dVar21.f12814z = 0;
            dVar21.f12804p = "10000000";
            dVar21.f12799k = O9.f.pref_camera_exposuretime_entry_100;
            com.android.camera.data.data.d dVar22 = new com.android.camera.data.data.d();
            dVar22.f12793c = -1;
            dVar22.d = -1;
            dVar22.e = -1;
            dVar22.f12794f = -1;
            dVar22.f12797i = -1;
            dVar22.f12798j = -1;
            dVar22.f12814z = 0;
            dVar22.f12804p = "12500000";
            dVar22.f12799k = O9.f.pref_camera_exposuretime_entry_80;
            com.android.camera.data.data.d dVar23 = new com.android.camera.data.data.d();
            dVar23.f12793c = -1;
            dVar23.d = -1;
            dVar23.e = -1;
            dVar23.f12794f = -1;
            dVar23.f12797i = -1;
            dVar23.f12798j = -1;
            dVar23.f12814z = 0;
            dVar23.f12804p = "16670000";
            dVar23.f12799k = O9.f.pref_camera_exposuretime_entry_60;
            com.android.camera.data.data.d dVar24 = new com.android.camera.data.data.d();
            dVar24.f12793c = -1;
            dVar24.d = -1;
            dVar24.e = -1;
            dVar24.f12794f = -1;
            dVar24.f12797i = -1;
            dVar24.f12798j = -1;
            dVar24.f12814z = 0;
            dVar24.f12804p = "20000000";
            dVar24.f12799k = O9.f.pref_camera_exposuretime_entry_50;
            com.android.camera.data.data.d dVar25 = new com.android.camera.data.data.d();
            dVar25.f12793c = -1;
            dVar25.d = -1;
            dVar25.e = -1;
            dVar25.f12794f = -1;
            dVar25.f12797i = -1;
            dVar25.f12798j = -1;
            dVar25.f12814z = 0;
            dVar25.f12804p = "25000000";
            dVar25.f12799k = O9.f.pref_camera_exposuretime_entry_40;
            com.android.camera.data.data.d dVar26 = new com.android.camera.data.data.d();
            dVar26.f12793c = -1;
            dVar26.d = -1;
            dVar26.e = -1;
            dVar26.f12794f = -1;
            dVar26.f12797i = -1;
            dVar26.f12798j = -1;
            dVar26.f12814z = 0;
            dVar26.f12804p = "33300000";
            dVar26.f12799k = O9.f.pref_camera_exposuretime_entry_30;
            com.android.camera.data.data.d dVar27 = new com.android.camera.data.data.d();
            dVar27.f12793c = -1;
            dVar27.d = -1;
            dVar27.e = -1;
            dVar27.f12794f = -1;
            dVar27.f12797i = -1;
            dVar27.f12798j = -1;
            dVar27.f12814z = 0;
            dVar27.f12804p = "40000000";
            dVar27.f12799k = O9.f.pref_camera_exposuretime_entry_25;
            com.android.camera.data.data.d dVar28 = new com.android.camera.data.data.d();
            dVar28.f12793c = -1;
            dVar28.d = -1;
            dVar28.e = -1;
            dVar28.f12794f = -1;
            dVar28.f12797i = -1;
            dVar28.f12798j = -1;
            dVar28.f12814z = 0;
            dVar28.f12804p = "50000000";
            dVar28.f12799k = O9.f.pref_camera_exposuretime_entry_20;
            com.android.camera.data.data.d dVar29 = new com.android.camera.data.data.d();
            dVar29.f12793c = -1;
            dVar29.d = -1;
            dVar29.e = -1;
            dVar29.f12794f = -1;
            dVar29.f12797i = -1;
            dVar29.f12798j = -1;
            dVar29.f12814z = 0;
            dVar29.f12804p = "66700000";
            dVar29.f12799k = O9.f.pref_camera_exposuretime_entry_15;
            com.android.camera.data.data.d dVar30 = new com.android.camera.data.data.d();
            dVar30.f12793c = -1;
            dVar30.d = -1;
            dVar30.e = -1;
            dVar30.f12794f = -1;
            dVar30.f12797i = -1;
            dVar30.f12798j = -1;
            dVar30.f12814z = 0;
            dVar30.f12804p = "76900000";
            dVar30.f12799k = O9.f.pref_camera_exposuretime_entry_13;
            com.android.camera.data.data.d dVar31 = new com.android.camera.data.data.d();
            dVar31.f12793c = -1;
            dVar31.d = -1;
            dVar31.e = -1;
            dVar31.f12794f = -1;
            dVar31.f12797i = -1;
            dVar31.f12798j = -1;
            dVar31.f12814z = 0;
            dVar31.f12804p = "100000000";
            dVar31.f12799k = O9.f.pref_camera_exposuretime_entry_10;
            com.android.camera.data.data.d dVar32 = new com.android.camera.data.data.d();
            dVar32.f12793c = -1;
            dVar32.d = -1;
            dVar32.e = -1;
            dVar32.f12794f = -1;
            dVar32.f12797i = -1;
            dVar32.f12798j = -1;
            dVar32.f12814z = 0;
            dVar32.f12804p = "125000000";
            dVar32.f12799k = O9.f.pref_camera_exposuretime_entry_8;
            com.android.camera.data.data.d dVar33 = new com.android.camera.data.data.d();
            dVar33.f12793c = -1;
            dVar33.d = -1;
            dVar33.e = -1;
            dVar33.f12794f = -1;
            dVar33.f12797i = -1;
            dVar33.f12798j = -1;
            dVar33.f12814z = 0;
            dVar33.f12804p = "166700000";
            dVar33.f12799k = O9.f.pref_camera_exposuretime_entry_6;
            com.android.camera.data.data.d dVar34 = new com.android.camera.data.data.d();
            dVar34.f12793c = -1;
            dVar34.d = -1;
            dVar34.e = -1;
            dVar34.f12794f = -1;
            dVar34.f12797i = -1;
            dVar34.f12798j = -1;
            dVar34.f12814z = 0;
            dVar34.f12804p = "200000000";
            dVar34.f12799k = O9.f.pref_camera_exposuretime_entry_5;
            com.android.camera.data.data.d dVar35 = new com.android.camera.data.data.d();
            dVar35.f12793c = -1;
            dVar35.d = -1;
            dVar35.e = -1;
            dVar35.f12794f = -1;
            dVar35.f12797i = -1;
            dVar35.f12798j = -1;
            dVar35.f12814z = 0;
            dVar35.f12804p = "250000000";
            dVar35.f12799k = O9.f.pref_camera_exposuretime_entry_4;
            com.android.camera.data.data.d dVar36 = new com.android.camera.data.data.d();
            dVar36.f12793c = -1;
            dVar36.d = -1;
            dVar36.e = -1;
            dVar36.f12794f = -1;
            dVar36.f12797i = -1;
            dVar36.f12798j = -1;
            dVar36.f12814z = 0;
            dVar36.f12804p = "300000000";
            dVar36.f12799k = O9.f.pref_camera_exposuretime_entry_0_3;
            com.android.camera.data.data.d dVar37 = new com.android.camera.data.data.d();
            dVar37.f12793c = -1;
            dVar37.d = -1;
            dVar37.e = -1;
            dVar37.f12794f = -1;
            dVar37.f12797i = -1;
            dVar37.f12798j = -1;
            dVar37.f12814z = 0;
            dVar37.f12804p = "400000000";
            dVar37.f12799k = O9.f.pref_camera_exposuretime_entry_0_4;
            com.android.camera.data.data.d dVar38 = new com.android.camera.data.data.d();
            dVar38.f12793c = -1;
            dVar38.d = -1;
            dVar38.e = -1;
            dVar38.f12794f = -1;
            dVar38.f12797i = -1;
            dVar38.f12798j = -1;
            dVar38.f12814z = 0;
            dVar38.f12804p = "500000000";
            dVar38.f12799k = O9.f.pref_camera_exposuretime_entry_0_5;
            com.android.camera.data.data.d dVar39 = new com.android.camera.data.data.d();
            dVar39.f12793c = -1;
            dVar39.d = -1;
            dVar39.e = -1;
            dVar39.f12794f = -1;
            dVar39.f12797i = -1;
            dVar39.f12798j = -1;
            dVar39.f12814z = 0;
            dVar39.f12804p = "600000000";
            dVar39.f12799k = O9.f.pref_camera_exposuretime_entry_0_6;
            com.android.camera.data.data.d dVar40 = new com.android.camera.data.data.d();
            dVar40.f12793c = -1;
            dVar40.d = -1;
            dVar40.e = -1;
            dVar40.f12794f = -1;
            dVar40.f12797i = -1;
            dVar40.f12798j = -1;
            dVar40.f12814z = 0;
            dVar40.f12804p = "800000000";
            dVar40.f12799k = O9.f.pref_camera_exposuretime_entry_0_8;
            com.android.camera.data.data.d dVar41 = new com.android.camera.data.data.d();
            dVar41.f12793c = -1;
            dVar41.d = -1;
            dVar41.e = -1;
            dVar41.f12794f = -1;
            dVar41.f12797i = -1;
            dVar41.f12798j = -1;
            dVar41.f12814z = 0;
            dVar41.f12804p = "1000000000";
            dVar41.f12799k = O9.f.pref_camera_exposuretime_entry_1s;
            com.android.camera.data.data.d dVar42 = new com.android.camera.data.data.d();
            dVar42.f12793c = -1;
            dVar42.d = -1;
            dVar42.e = -1;
            dVar42.f12794f = -1;
            dVar42.f12797i = -1;
            dVar42.f12798j = -1;
            dVar42.f12814z = 0;
            dVar42.f12804p = "1300000000";
            dVar42.f12799k = O9.f.pref_camera_exposuretime_entry_1_3;
            com.android.camera.data.data.d dVar43 = new com.android.camera.data.data.d();
            dVar43.f12793c = -1;
            dVar43.d = -1;
            dVar43.e = -1;
            dVar43.f12794f = -1;
            dVar43.f12797i = -1;
            dVar43.f12798j = -1;
            dVar43.f12814z = 0;
            dVar43.f12804p = "1600000000";
            dVar43.f12799k = O9.f.pref_camera_exposuretime_entry_1_6;
            com.android.camera.data.data.d dVar44 = new com.android.camera.data.data.d();
            dVar44.f12793c = -1;
            dVar44.d = -1;
            dVar44.e = -1;
            dVar44.f12794f = -1;
            dVar44.f12797i = -1;
            dVar44.f12798j = -1;
            dVar44.f12814z = 0;
            dVar44.f12804p = "2000000000";
            dVar44.f12799k = O9.f.pref_camera_exposuretime_entry_2s;
            com.android.camera.data.data.d dVar45 = new com.android.camera.data.data.d();
            dVar45.f12793c = -1;
            dVar45.d = -1;
            dVar45.e = -1;
            dVar45.f12794f = -1;
            dVar45.f12797i = -1;
            dVar45.f12798j = -1;
            dVar45.f12814z = 0;
            dVar45.f12804p = "2500000000";
            dVar45.f12799k = O9.f.pref_camera_exposuretime_entry_2_5;
            com.android.camera.data.data.d dVar46 = new com.android.camera.data.data.d();
            dVar46.f12793c = -1;
            dVar46.d = -1;
            dVar46.e = -1;
            dVar46.f12794f = -1;
            dVar46.f12797i = -1;
            dVar46.f12798j = -1;
            dVar46.f12814z = 0;
            dVar46.f12804p = "3200000000";
            dVar46.f12799k = O9.f.pref_camera_exposuretime_entry_3_2;
            com.android.camera.data.data.d dVar47 = new com.android.camera.data.data.d();
            dVar47.f12793c = -1;
            dVar47.d = -1;
            dVar47.e = -1;
            dVar47.f12794f = -1;
            dVar47.f12797i = -1;
            dVar47.f12798j = -1;
            dVar47.f12814z = 0;
            dVar47.f12804p = "4000000000";
            dVar47.f12799k = O9.f.pref_camera_exposuretime_entry_4s;
            com.android.camera.data.data.d dVar48 = new com.android.camera.data.data.d();
            dVar48.f12793c = -1;
            dVar48.d = -1;
            dVar48.e = -1;
            dVar48.f12794f = -1;
            dVar48.f12797i = -1;
            dVar48.f12798j = -1;
            dVar48.f12814z = 0;
            dVar48.f12804p = "5000000000";
            dVar48.f12799k = O9.f.pref_camera_exposuretime_entry_5s;
            com.android.camera.data.data.d dVar49 = new com.android.camera.data.data.d();
            dVar49.f12793c = -1;
            dVar49.d = -1;
            dVar49.e = -1;
            dVar49.f12794f = -1;
            dVar49.f12797i = -1;
            dVar49.f12798j = -1;
            dVar49.f12814z = 0;
            dVar49.f12804p = "6000000000";
            dVar49.f12799k = O9.f.pref_camera_exposuretime_entry_6s;
            com.android.camera.data.data.d dVar50 = new com.android.camera.data.data.d();
            dVar50.f12793c = -1;
            dVar50.d = -1;
            dVar50.e = -1;
            dVar50.f12794f = -1;
            dVar50.f12797i = -1;
            dVar50.f12798j = -1;
            dVar50.f12814z = 0;
            dVar50.f12804p = "8000000000";
            dVar50.f12799k = O9.f.pref_camera_exposuretime_entry_8s;
            com.android.camera.data.data.d dVar51 = new com.android.camera.data.data.d();
            dVar51.f12793c = -1;
            dVar51.d = -1;
            dVar51.e = -1;
            dVar51.f12794f = -1;
            dVar51.f12797i = -1;
            dVar51.f12798j = -1;
            dVar51.f12814z = 0;
            dVar51.f12804p = "10000000000";
            dVar51.f12799k = O9.f.pref_camera_exposuretime_entry_10s;
            com.android.camera.data.data.d dVar52 = new com.android.camera.data.data.d();
            dVar52.f12793c = -1;
            dVar52.d = -1;
            dVar52.e = -1;
            dVar52.f12794f = -1;
            dVar52.f12797i = -1;
            dVar52.f12798j = -1;
            dVar52.f12814z = 0;
            dVar52.f12804p = "13000000000";
            dVar52.f12799k = O9.f.pref_camera_exposuretime_entry_13s;
            com.android.camera.data.data.d dVar53 = new com.android.camera.data.data.d();
            dVar53.f12793c = -1;
            dVar53.d = -1;
            dVar53.e = -1;
            dVar53.f12794f = -1;
            dVar53.f12797i = -1;
            dVar53.f12798j = -1;
            dVar53.f12814z = 0;
            dVar53.f12804p = "15000000000";
            dVar53.f12799k = O9.f.pref_camera_exposuretime_entry_15s;
            com.android.camera.data.data.d dVar54 = new com.android.camera.data.data.d();
            dVar54.f12793c = -1;
            dVar54.d = -1;
            dVar54.e = -1;
            dVar54.f12794f = -1;
            dVar54.f12797i = -1;
            dVar54.f12798j = -1;
            dVar54.f12814z = 0;
            dVar54.f12804p = "20000000000";
            dVar54.f12799k = O9.f.pref_camera_exposuretime_entry_20s;
            com.android.camera.data.data.d dVar55 = new com.android.camera.data.data.d();
            dVar55.f12793c = -1;
            dVar55.d = -1;
            dVar55.e = -1;
            dVar55.f12794f = -1;
            dVar55.f12797i = -1;
            dVar55.f12798j = -1;
            dVar55.f12814z = 0;
            dVar55.f12804p = "25000000000";
            dVar55.f12799k = O9.f.pref_camera_exposuretime_entry_25s;
            com.android.camera.data.data.d dVar56 = new com.android.camera.data.data.d();
            dVar56.f12793c = -1;
            dVar56.d = -1;
            dVar56.e = -1;
            dVar56.f12794f = -1;
            dVar56.f12797i = -1;
            dVar56.f12798j = -1;
            dVar56.f12814z = 0;
            dVar56.f12804p = "30000000000";
            dVar56.f12799k = O9.f.pref_camera_exposuretime_entry_30s;
            com.android.camera.data.data.d[] dVarArr = {dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, dVar20, dVar21, dVar22, dVar23, dVar24, dVar25, dVar26, dVar27, dVar28, dVar29, dVar30, dVar31, dVar32, dVar33, dVar34, dVar35, dVar36, dVar37, dVar38, dVar39, dVar40, dVar41, dVar42, dVar43, dVar44, dVar45, dVar46, dVar47, dVar48, dVar49, dVar50, dVar51, dVar52, dVar53, dVar54, dVar55, dVar56};
            a02 = this;
            a02.f11174h = dVarArr;
        } else {
            com.android.camera.data.data.d dVar57 = new com.android.camera.data.data.d();
            dVar57.f12793c = -1;
            dVar57.d = -1;
            dVar57.e = -1;
            dVar57.f12794f = -1;
            dVar57.f12797i = -1;
            dVar57.f12798j = -1;
            dVar57.f12814z = 0;
            dVar57.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
            dVar57.f12799k = O9.f.pref_camera_exposuretime_entry_auto_abbr;
            com.android.camera.data.data.d dVar58 = new com.android.camera.data.data.d();
            dVar58.f12793c = -1;
            dVar58.d = -1;
            dVar58.e = -1;
            dVar58.f12794f = -1;
            dVar58.f12797i = -1;
            dVar58.f12798j = -1;
            dVar58.f12814z = 0;
            dVar58.f12804p = "1000000";
            dVar58.f12799k = O9.f.pref_camera_exposuretime_entry_1000;
            com.android.camera.data.data.d dVar59 = new com.android.camera.data.data.d();
            dVar59.f12793c = -1;
            dVar59.d = -1;
            dVar59.e = -1;
            dVar59.f12794f = -1;
            dVar59.f12797i = -1;
            dVar59.f12798j = -1;
            dVar59.f12814z = 0;
            dVar59.f12804p = "2000000";
            dVar59.f12799k = O9.f.pref_camera_exposuretime_entry_500;
            com.android.camera.data.data.d dVar60 = new com.android.camera.data.data.d();
            dVar60.f12793c = -1;
            dVar60.d = -1;
            dVar60.e = -1;
            dVar60.f12794f = -1;
            dVar60.f12797i = -1;
            dVar60.f12798j = -1;
            dVar60.f12814z = 0;
            dVar60.f12804p = "4000000";
            dVar60.f12799k = O9.f.pref_camera_exposuretime_entry_250;
            com.android.camera.data.data.d dVar61 = new com.android.camera.data.data.d();
            dVar61.f12793c = -1;
            dVar61.d = -1;
            dVar61.e = -1;
            dVar61.f12794f = -1;
            dVar61.f12797i = -1;
            dVar61.f12798j = -1;
            dVar61.f12814z = 0;
            dVar61.f12804p = "8000000";
            dVar61.f12799k = O9.f.pref_camera_exposuretime_entry_125;
            com.android.camera.data.data.d dVar62 = new com.android.camera.data.data.d();
            dVar62.f12793c = -1;
            dVar62.d = -1;
            dVar62.e = -1;
            dVar62.f12794f = -1;
            dVar62.f12797i = -1;
            dVar62.f12798j = -1;
            dVar62.f12814z = 0;
            dVar62.f12804p = "16667000";
            dVar62.f12799k = O9.f.pref_camera_exposuretime_entry_60;
            com.android.camera.data.data.d dVar63 = new com.android.camera.data.data.d();
            dVar63.f12793c = -1;
            dVar63.d = -1;
            dVar63.e = -1;
            dVar63.f12794f = -1;
            dVar63.f12797i = -1;
            dVar63.f12798j = -1;
            dVar63.f12814z = 0;
            dVar63.f12804p = "33333000";
            dVar63.f12799k = O9.f.pref_camera_exposuretime_entry_30;
            com.android.camera.data.data.d dVar64 = new com.android.camera.data.data.d();
            dVar64.f12793c = -1;
            dVar64.d = -1;
            dVar64.e = -1;
            dVar64.f12794f = -1;
            dVar64.f12797i = -1;
            dVar64.f12798j = -1;
            dVar64.f12814z = 0;
            dVar64.f12804p = "66667000";
            dVar64.f12799k = O9.f.pref_camera_exposuretime_entry_15;
            com.android.camera.data.data.d dVar65 = new com.android.camera.data.data.d();
            dVar65.f12793c = -1;
            dVar65.d = -1;
            dVar65.e = -1;
            dVar65.f12794f = -1;
            dVar65.f12797i = -1;
            dVar65.f12798j = -1;
            dVar65.f12814z = 0;
            dVar65.f12804p = "125000000";
            dVar65.f12799k = O9.f.pref_camera_exposuretime_entry_8;
            com.android.camera.data.data.d dVar66 = new com.android.camera.data.data.d();
            dVar66.f12793c = -1;
            dVar66.d = -1;
            dVar66.e = -1;
            dVar66.f12794f = -1;
            dVar66.f12797i = -1;
            dVar66.f12798j = -1;
            dVar66.f12814z = 0;
            dVar66.f12804p = "250000000";
            dVar66.f12799k = O9.f.pref_camera_exposuretime_entry_4;
            com.android.camera.data.data.d dVar67 = new com.android.camera.data.data.d();
            dVar67.f12793c = -1;
            dVar67.d = -1;
            dVar67.e = -1;
            dVar67.f12794f = -1;
            dVar67.f12797i = -1;
            dVar67.f12798j = -1;
            dVar67.f12814z = 0;
            dVar67.f12804p = "500000000";
            dVar67.f12799k = O9.f.pref_camera_exposuretime_entry_1_2;
            com.android.camera.data.data.d dVar68 = new com.android.camera.data.data.d();
            dVar68.f12793c = -1;
            dVar68.d = -1;
            dVar68.e = -1;
            dVar68.f12794f = -1;
            dVar68.f12797i = -1;
            dVar68.f12798j = -1;
            dVar68.f12814z = 0;
            dVar68.f12804p = "1000000000";
            dVar68.f12799k = O9.f.pref_camera_exposuretime_entry_1s;
            com.android.camera.data.data.d dVar69 = new com.android.camera.data.data.d();
            dVar69.f12793c = -1;
            dVar69.d = -1;
            dVar69.e = -1;
            dVar69.f12794f = -1;
            dVar69.f12797i = -1;
            dVar69.f12798j = -1;
            dVar69.f12814z = 0;
            dVar69.f12804p = "2000000000";
            dVar69.f12799k = O9.f.pref_camera_exposuretime_entry_2s;
            com.android.camera.data.data.d dVar70 = new com.android.camera.data.data.d();
            dVar70.f12793c = -1;
            dVar70.d = -1;
            dVar70.e = -1;
            dVar70.f12794f = -1;
            dVar70.f12797i = -1;
            dVar70.f12798j = -1;
            dVar70.f12814z = 0;
            dVar70.f12804p = "4000000000";
            dVar70.f12799k = O9.f.pref_camera_exposuretime_entry_4s;
            com.android.camera.data.data.d dVar71 = new com.android.camera.data.data.d();
            dVar71.f12793c = -1;
            dVar71.d = -1;
            dVar71.e = -1;
            dVar71.f12794f = -1;
            dVar71.f12797i = -1;
            dVar71.f12798j = -1;
            dVar71.f12814z = 0;
            dVar71.f12804p = "8000000000";
            dVar71.f12799k = O9.f.pref_camera_exposuretime_entry_8s;
            com.android.camera.data.data.d dVar72 = new com.android.camera.data.data.d();
            dVar72.f12793c = -1;
            dVar72.d = -1;
            dVar72.e = -1;
            dVar72.f12794f = -1;
            dVar72.f12797i = -1;
            dVar72.f12798j = -1;
            dVar72.f12814z = 0;
            dVar72.f12804p = "16000000000";
            dVar72.f12799k = O9.f.pref_camera_exposuretime_entry_16s;
            com.android.camera.data.data.d dVar73 = new com.android.camera.data.data.d();
            dVar73.f12793c = -1;
            dVar73.d = -1;
            dVar73.e = -1;
            dVar73.f12794f = -1;
            dVar73.f12797i = -1;
            dVar73.f12798j = -1;
            dVar73.f12814z = 0;
            dVar73.f12804p = "32000000000";
            dVar73.f12799k = O9.f.pref_camera_exposuretime_entry_32s;
            com.android.camera.data.data.d[] dVarArr2 = {dVar57, dVar58, dVar59, dVar60, dVar61, dVar62, dVar63, dVar64, dVar65, dVar66, dVar67, dVar68, dVar69, dVar70, dVar71, dVar72, dVar73};
            a02 = this;
            a02.f11174h = dVarArr2;
        }
        return a02.f11174h;
    }

    @JacocoIgnore(ignore = false, key = "supportProVideo", type = 0)
    public final com.android.camera.data.data.d[] k(int i10) {
        boolean zC0 = com.android.camera.data.data.h.C0() | com.android.camera.data.data.h.f1(i10);
        if (this.f11175i != null && this.f11170a == zC0) {
            Log.d(this.TAG, "mVideoFullItems has exist", new Object[0]);
            return this.f11175i;
        }
        this.f11170a = zC0;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        dVar.f12799k = O9.f.pref_camera_exposuretime_entry_auto_abbr;
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = "125000";
        dVar2.f12799k = O9.f.pref_camera_exposuretime_entry_8000;
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.f12793c = -1;
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12799k = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = "156250";
        dVar3.f12799k = O9.f.pref_camera_exposuretime_entry_6400;
        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
        dVar4.f12793c = -1;
        dVar4.d = -1;
        dVar4.e = -1;
        dVar4.f12794f = -1;
        dVar4.f12797i = -1;
        dVar4.f12798j = -1;
        dVar4.f12799k = -1;
        dVar4.f12814z = 0;
        dVar4.f12804p = "200000";
        dVar4.f12799k = O9.f.pref_camera_exposuretime_entry_5000;
        com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
        dVar5.f12793c = -1;
        dVar5.d = -1;
        dVar5.e = -1;
        dVar5.f12794f = -1;
        dVar5.f12797i = -1;
        dVar5.f12798j = -1;
        dVar5.f12799k = -1;
        dVar5.f12814z = 0;
        dVar5.f12804p = "250000";
        dVar5.f12799k = O9.f.pref_camera_exposuretime_entry_4000;
        com.android.camera.data.data.d dVar6 = new com.android.camera.data.data.d();
        dVar6.f12793c = -1;
        dVar6.d = -1;
        dVar6.e = -1;
        dVar6.f12794f = -1;
        dVar6.f12797i = -1;
        dVar6.f12798j = -1;
        dVar6.f12799k = -1;
        dVar6.f12814z = 0;
        dVar6.f12804p = "312500";
        dVar6.f12799k = O9.f.pref_camera_exposuretime_entry_3200;
        com.android.camera.data.data.d dVar7 = new com.android.camera.data.data.d();
        dVar7.f12793c = -1;
        dVar7.d = -1;
        dVar7.e = -1;
        dVar7.f12794f = -1;
        dVar7.f12797i = -1;
        dVar7.f12798j = -1;
        dVar7.f12799k = -1;
        dVar7.f12814z = 0;
        dVar7.f12804p = "400000";
        dVar7.f12799k = O9.f.pref_camera_exposuretime_entry_2500;
        com.android.camera.data.data.d dVar8 = new com.android.camera.data.data.d();
        dVar8.f12793c = -1;
        dVar8.d = -1;
        dVar8.e = -1;
        dVar8.f12794f = -1;
        dVar8.f12797i = -1;
        dVar8.f12798j = -1;
        dVar8.f12799k = -1;
        dVar8.f12814z = 0;
        dVar8.f12804p = "500000";
        dVar8.f12799k = O9.f.pref_camera_exposuretime_entry_2000;
        com.android.camera.data.data.d dVar9 = new com.android.camera.data.data.d();
        dVar9.f12793c = -1;
        dVar9.d = -1;
        dVar9.e = -1;
        dVar9.f12794f = -1;
        dVar9.f12797i = -1;
        dVar9.f12798j = -1;
        dVar9.f12799k = -1;
        dVar9.f12814z = 0;
        dVar9.f12804p = "625000";
        dVar9.f12799k = O9.f.pref_camera_exposuretime_entry_1600;
        com.android.camera.data.data.d dVar10 = new com.android.camera.data.data.d();
        dVar10.f12793c = -1;
        dVar10.d = -1;
        dVar10.e = -1;
        dVar10.f12794f = -1;
        dVar10.f12797i = -1;
        dVar10.f12798j = -1;
        dVar10.f12799k = -1;
        dVar10.f12814z = 0;
        dVar10.f12804p = "800000";
        dVar10.f12799k = O9.f.pref_camera_exposuretime_entry_1250;
        com.android.camera.data.data.d dVar11 = new com.android.camera.data.data.d();
        dVar11.f12793c = -1;
        dVar11.d = -1;
        dVar11.e = -1;
        dVar11.f12794f = -1;
        dVar11.f12797i = -1;
        dVar11.f12798j = -1;
        dVar11.f12799k = -1;
        dVar11.f12814z = 0;
        dVar11.f12804p = "1000000";
        dVar11.f12799k = O9.f.pref_camera_exposuretime_entry_1000;
        com.android.camera.data.data.d dVar12 = new com.android.camera.data.data.d();
        dVar12.f12793c = -1;
        dVar12.d = -1;
        dVar12.e = -1;
        dVar12.f12794f = -1;
        dVar12.f12797i = -1;
        dVar12.f12798j = -1;
        dVar12.f12799k = -1;
        dVar12.f12814z = 0;
        dVar12.f12804p = "1250000";
        dVar12.f12799k = O9.f.pref_camera_exposuretime_entry_800;
        com.android.camera.data.data.d dVar13 = new com.android.camera.data.data.d();
        dVar13.f12793c = -1;
        dVar13.d = -1;
        dVar13.e = -1;
        dVar13.f12794f = -1;
        dVar13.f12797i = -1;
        dVar13.f12798j = -1;
        dVar13.f12799k = -1;
        dVar13.f12814z = 0;
        dVar13.f12804p = "1562500";
        dVar13.f12799k = O9.f.pref_camera_exposuretime_entry_640;
        com.android.camera.data.data.d dVar14 = new com.android.camera.data.data.d();
        dVar14.f12793c = -1;
        dVar14.d = -1;
        dVar14.e = -1;
        dVar14.f12794f = -1;
        dVar14.f12797i = -1;
        dVar14.f12798j = -1;
        dVar14.f12799k = -1;
        dVar14.f12814z = 0;
        dVar14.f12804p = "2000000";
        dVar14.f12799k = O9.f.pref_camera_exposuretime_entry_500;
        com.android.camera.data.data.d dVar15 = new com.android.camera.data.data.d();
        dVar15.f12793c = -1;
        dVar15.d = -1;
        dVar15.e = -1;
        dVar15.f12794f = -1;
        dVar15.f12797i = -1;
        dVar15.f12798j = -1;
        dVar15.f12799k = -1;
        dVar15.f12814z = 0;
        dVar15.f12804p = "2500000";
        dVar15.f12799k = O9.f.pref_camera_exposuretime_entry_400;
        com.android.camera.data.data.d dVar16 = new com.android.camera.data.data.d();
        dVar16.f12793c = -1;
        dVar16.d = -1;
        dVar16.e = -1;
        dVar16.f12794f = -1;
        dVar16.f12797i = -1;
        dVar16.f12798j = -1;
        dVar16.f12799k = -1;
        dVar16.f12814z = 0;
        dVar16.f12804p = "3125000";
        dVar16.f12799k = O9.f.pref_camera_exposuretime_entry_320;
        com.android.camera.data.data.d dVar17 = new com.android.camera.data.data.d();
        dVar17.f12793c = -1;
        dVar17.d = -1;
        dVar17.e = -1;
        dVar17.f12794f = -1;
        dVar17.f12797i = -1;
        dVar17.f12798j = -1;
        dVar17.f12799k = -1;
        dVar17.f12814z = 0;
        dVar17.f12804p = "4000000";
        dVar17.f12799k = O9.f.pref_camera_exposuretime_entry_250;
        com.android.camera.data.data.d dVar18 = new com.android.camera.data.data.d();
        dVar18.f12793c = -1;
        dVar18.d = -1;
        dVar18.e = -1;
        dVar18.f12794f = -1;
        dVar18.f12797i = -1;
        dVar18.f12798j = -1;
        dVar18.f12799k = -1;
        dVar18.f12814z = 0;
        dVar18.f12804p = "5000000";
        dVar18.f12799k = O9.f.pref_camera_exposuretime_entry_200;
        com.android.camera.data.data.d dVar19 = new com.android.camera.data.data.d();
        dVar19.f12793c = -1;
        dVar19.d = -1;
        dVar19.e = -1;
        dVar19.f12794f = -1;
        dVar19.f12797i = -1;
        dVar19.f12798j = -1;
        dVar19.f12799k = -1;
        dVar19.f12814z = 0;
        dVar19.f12804p = "6250000";
        dVar19.f12799k = O9.f.pref_camera_exposuretime_entry_160;
        com.android.camera.data.data.d dVar20 = new com.android.camera.data.data.d();
        dVar20.f12793c = -1;
        dVar20.d = -1;
        dVar20.e = -1;
        dVar20.f12794f = -1;
        dVar20.f12797i = -1;
        dVar20.f12798j = -1;
        dVar20.f12799k = -1;
        dVar20.f12814z = 0;
        dVar20.f12804p = "8000000";
        dVar20.f12799k = O9.f.pref_camera_exposuretime_entry_125;
        com.android.camera.data.data.d dVar21 = new com.android.camera.data.data.d();
        dVar21.f12793c = -1;
        dVar21.d = -1;
        dVar21.e = -1;
        dVar21.f12794f = -1;
        dVar21.f12797i = -1;
        dVar21.f12798j = -1;
        dVar21.f12799k = -1;
        dVar21.f12814z = 0;
        dVar21.f12804p = "10000000";
        dVar21.f12799k = O9.f.pref_camera_exposuretime_entry_100;
        com.android.camera.data.data.d dVar22 = new com.android.camera.data.data.d();
        dVar22.f12793c = -1;
        dVar22.d = -1;
        dVar22.e = -1;
        dVar22.f12794f = -1;
        dVar22.f12797i = -1;
        dVar22.f12798j = -1;
        dVar22.f12799k = -1;
        dVar22.f12814z = 0;
        dVar22.f12804p = "12500000";
        dVar22.f12799k = O9.f.pref_camera_exposuretime_entry_80;
        com.android.camera.data.data.d dVar23 = new com.android.camera.data.data.d();
        dVar23.f12793c = -1;
        dVar23.d = -1;
        dVar23.e = -1;
        dVar23.f12794f = -1;
        dVar23.f12797i = -1;
        dVar23.f12798j = -1;
        dVar23.f12799k = -1;
        dVar23.f12814z = 0;
        dVar23.f12804p = "16670000";
        dVar23.f12799k = O9.f.pref_camera_exposuretime_entry_60;
        com.android.camera.data.data.d dVar24 = new com.android.camera.data.data.d();
        dVar24.f12793c = -1;
        dVar24.d = -1;
        dVar24.e = -1;
        dVar24.f12794f = -1;
        dVar24.f12797i = -1;
        dVar24.f12798j = -1;
        dVar24.f12799k = -1;
        dVar24.f12814z = 0;
        dVar24.f12804p = "20000000";
        dVar24.f12799k = O9.f.pref_camera_exposuretime_entry_50;
        com.android.camera.data.data.d dVar25 = new com.android.camera.data.data.d();
        dVar25.f12793c = -1;
        dVar25.d = -1;
        dVar25.e = -1;
        dVar25.f12794f = -1;
        dVar25.f12797i = -1;
        dVar25.f12798j = -1;
        dVar25.f12799k = -1;
        dVar25.f12814z = 0;
        dVar25.f12804p = "25000000";
        dVar25.f12799k = O9.f.pref_camera_exposuretime_entry_40;
        com.android.camera.data.data.d dVar26 = new com.android.camera.data.data.d();
        dVar26.f12793c = -1;
        dVar26.d = -1;
        dVar26.e = -1;
        dVar26.f12794f = -1;
        dVar26.f12797i = -1;
        dVar26.f12798j = -1;
        dVar26.f12799k = -1;
        dVar26.f12814z = 0;
        dVar26.f12804p = "33300000";
        dVar26.f12799k = O9.f.pref_camera_exposuretime_entry_30;
        ArrayList arrayList = new ArrayList(Arrays.asList(dVar, dVar2, dVar3, dVar4, dVar5, dVar6, dVar7, dVar8, dVar9, dVar10, dVar11, dVar12, dVar13, dVar14, dVar15, dVar16, dVar17, dVar18, dVar19, dVar20, dVar21, dVar22, dVar23, dVar24, dVar25, dVar26));
        if (!zC0) {
            com.android.camera.data.data.d dVar27 = new com.android.camera.data.data.d();
            dVar27.f12793c = -1;
            dVar27.d = -1;
            dVar27.e = -1;
            dVar27.f12794f = -1;
            dVar27.f12797i = -1;
            dVar27.f12798j = -1;
            dVar27.f12799k = -1;
            dVar27.f12814z = 0;
            dVar27.f12804p = "40000000";
            dVar27.f12799k = O9.f.pref_camera_exposuretime_entry_25;
            com.android.camera.data.data.d dVar28 = new com.android.camera.data.data.d();
            dVar28.f12793c = -1;
            dVar28.d = -1;
            dVar28.e = -1;
            dVar28.f12794f = -1;
            dVar28.f12797i = -1;
            dVar28.f12798j = -1;
            dVar28.f12799k = -1;
            dVar28.f12814z = 0;
            dVar28.f12804p = "50000000";
            dVar28.f12799k = O9.f.pref_camera_exposuretime_entry_20;
            com.android.camera.data.data.d dVar29 = new com.android.camera.data.data.d();
            dVar29.f12793c = -1;
            dVar29.d = -1;
            dVar29.e = -1;
            dVar29.f12794f = -1;
            dVar29.f12797i = -1;
            dVar29.f12798j = -1;
            dVar29.f12799k = -1;
            dVar29.f12814z = 0;
            dVar29.f12804p = "66700000";
            dVar29.f12799k = O9.f.pref_camera_exposuretime_entry_15;
            com.android.camera.data.data.d dVar30 = new com.android.camera.data.data.d();
            dVar30.f12793c = -1;
            dVar30.d = -1;
            dVar30.e = -1;
            dVar30.f12794f = -1;
            dVar30.f12797i = -1;
            dVar30.f12798j = -1;
            dVar30.f12799k = -1;
            dVar30.f12814z = 0;
            dVar30.f12804p = "76900000";
            dVar30.f12799k = O9.f.pref_camera_exposuretime_entry_13;
            com.android.camera.data.data.d dVar31 = new com.android.camera.data.data.d();
            dVar31.f12793c = -1;
            dVar31.d = -1;
            dVar31.e = -1;
            dVar31.f12794f = -1;
            dVar31.f12797i = -1;
            dVar31.f12798j = -1;
            dVar31.f12799k = -1;
            dVar31.f12814z = 0;
            dVar31.f12804p = "100000000";
            dVar31.f12799k = O9.f.pref_camera_exposuretime_entry_10;
            com.android.camera.data.data.d dVar32 = new com.android.camera.data.data.d();
            dVar32.f12793c = -1;
            dVar32.d = -1;
            dVar32.e = -1;
            dVar32.f12794f = -1;
            dVar32.f12797i = -1;
            dVar32.f12798j = -1;
            dVar32.f12799k = -1;
            dVar32.f12814z = 0;
            dVar32.f12804p = "125000000";
            dVar32.f12799k = O9.f.pref_camera_exposuretime_entry_8;
            arrayList.addAll(Arrays.asList(dVar27, dVar28, dVar29, dVar30, dVar31, dVar32));
        }
        com.android.camera.data.data.d[] dVarArr = (com.android.camera.data.data.d[]) arrayList.toArray(new com.android.camera.data.data.d[arrayList.size()]);
        this.f11175i = dVarArr;
        return dVarArr;
    }

    public final boolean m(int i10) {
        return i10 == 167 && Long.parseLong(getComponentValue(i10)) >= 400000000;
    }

    public final void o(int i10, String str) {
        this.e = SessionDescription.SUPPORTED_SDP_VERSION.equals(str);
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.f11192h) {
            this.e = (this.e && d02.j()) || d02.i();
        }
    }

    public final void p() {
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = SessionDescription.SUPPORTED_SDP_VERSION;
        dVar.f12799k = O9.f.pref_camera_exposuretime_entry_auto_abbr;
        D0 d02 = (D0) Z.a.a().v(D0.class);
        if (d02.l() && d02.k() && SessionDescription.SUPPORTED_SDP_VERSION.equals(this.mItems.get(0).f12804p)) {
            this.mItems.remove(0);
        } else {
            if (SessionDescription.SUPPORTED_SDP_VERSION.equals(this.mItems.get(0).f12804p)) {
                return;
            }
            this.mItems.add(0, dVar);
        }
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        if (((D0) Z.a.a().v(D0.class)).l()) {
            p();
            T9.a aVar = this.mParentDataItem;
            aVar.f();
            if (i10 == 164) {
                aVar.q("pref_qc_camera_cinemaster_pro_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
                aVar.q("pref_qc_camera_cinemaster_pro_shutter_priority_exposuretime_key", "33300000");
                aVar.b();
            } else if (i10 == 169) {
                aVar.q("pref_qc_camera_fastmotion_pro_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
                aVar.b();
            } else if (i10 != 180) {
                aVar.q("pref_qc_camera_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
                aVar.q("pref_qc_camera_exposuretime_key_shutter_priority", "33300000");
                aVar.b();
            } else {
                aVar.q("pref_qc_camera_pro_video_exposuretime_key", SessionDescription.SUPPORTED_SDP_VERSION);
                aVar.q("pref_qc_camera_pro_video_exposuretime_key_shutter_priority", "33300000");
                aVar.b();
            }
        } else {
            super.reset(i10);
        }
        o(i10, getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, getDefaultValue(i10));
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0016  */
    @Override // com.android.camera.data.data.c
    @StringRes
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int getValueDisplayString(int i10, String str) {
        com.android.camera.data.data.d[] dVarArrK;
        if (i10 == 164) {
            dVarArrK = k(i10);
        } else if (i10 == 169) {
            dVarArrK = i();
        } else if (i10 != 180) {
            dVarArrK = j();
        }
        for (com.android.camera.data.data.d dVar : dVarArrK) {
            if (dVar.f12804p.equals(str)) {
                return dVar.f12799k;
            }
        }
        Locale locale = Locale.ENGLISH;
        Integer numValueOf = Integer.valueOf(i10);
        String key = getKey(i10);
        boolean z4 = C3593b.f29847h;
        String str2 = String.format(locale, "mode %1$d, invalid value %2$s for %3$s, supportNewManualParameter= %4$s, items = %5$s", numValueOf, str, key, Boolean.valueOf(C3593b.C0436b.f29857a.e.E6()), Arrays.toString(dVarArrK));
        Log.e(this.TAG, str2, new Object[0]);
        if (LogUtil.isDebugOsBuild()) {
            throw new IllegalArgumentException(str2);
        }
        return -1;
    }
}
