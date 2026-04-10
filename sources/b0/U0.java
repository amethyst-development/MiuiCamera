package b0;

import A.C0542c0;
import A3.H2;
import androidx.core.math.MathUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;
import com.google.android.exoplayer2.PlaybackException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import miuix.animation.internal.AnimTask;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class U0 extends com.android.camera.data.data.c implements com.android.camera.data.data.r<Integer, Integer>, com.android.camera.data.data.k {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f11229c;
    public static final int d;
    public static final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f11230f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final List<Integer> f11231g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int[] f11232h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final HashMap<Integer, Integer> f11233i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f11234a;
    public int b;

    static {
        boolean z4 = C3593b.f29847h;
        int iS0 = C3593b.C0436b.f29857a.e.s0();
        f11229c = iS0;
        int i10 = iS0 == 200 ? LongExposureModule.NEXT_UPDATE_DELAY : iS0;
        d = i10;
        int i11 = AnimTask.MAX_MAIN_THREAD_TASK_SIZE / iS0;
        e = i11;
        int i12 = (2000 / i10) + i11 + 1;
        f11230f = i12;
        f11232h = new int[i12];
        f11233i = new HashMap<>();
        Integer[] numArr = {2000, 2800, Integer.valueOf(AnimTask.MAX_MAIN_THREAD_TASK_SIZE), 5600, 6500, 8000};
        for (int i13 = 0; i13 < f11230f; i13++) {
            int i14 = e;
            if (i13 < i14) {
                f11232h[i13] = (f11229c * i13) + 2000;
            } else {
                f11232h[i13] = C0542c0.e(i13, i14, d, PlaybackException.ERROR_CODE_DRM_UNSPECIFIED);
            }
            List listAsList = Arrays.asList(numArr);
            int[] iArr = f11232h;
            if (listAsList.contains(Integer.valueOf(iArr[i13]))) {
                f11233i.put(Integer.valueOf(i13), Integer.valueOf(iArr[i13]));
            }
        }
        f11231g = (List) Arrays.stream(f11232h).boxed().collect(Collectors.toList());
    }

    public static final boolean i(String str) {
        return Integer.valueOf(str).intValue() >= 2000;
    }

    @Override // com.android.camera.data.data.r
    public final boolean a() {
        return this.f11234a;
    }

    @Override // com.android.camera.data.data.r
    public final String b(int i10) {
        return h() + "K";
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        int i10 = tVar.f12821a;
        this.mCurrentMode = i10;
        this.mIsDisplayStringFromResourceId = false;
        if (com.android.camera.data.data.r.d(i10)) {
            k(i10, getComponentValue(i10));
        } else {
            this.f11234a = false;
        }
        if (!isSupportMode(i10)) {
            this.mItems = Collections.unmodifiableList(Collections.emptyList());
            return;
        }
        ArrayList arrayList = new ArrayList();
        String strValueOf = String.valueOf(1);
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = strValueOf;
        dVar.f12793c = O9.c.ic_manu_auto_normal_cv;
        dVar.e = O9.c.ic_manu_auto_normal_shadow_cv;
        dVar.f12801m = O9.f.pref_video_focusmode_entryvalue_auto;
        arrayList.add(dVar);
        String strValueOf2 = String.valueOf(2);
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.d = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = strValueOf2;
        dVar2.f12793c = O9.c.ic_white_balance_incandescent_normal_cv;
        dVar2.e = O9.c.ic_white_balance_incandescent_normal_shadow_cv;
        dVar2.f12801m = O9.f.pref_camera_whitebalance_entry_incandescent;
        arrayList.add(dVar2);
        String strValueOf3 = String.valueOf(5);
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.d = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12799k = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = strValueOf3;
        dVar3.f12793c = O9.c.ic_white_balance_sunlight_normal_cv;
        dVar3.e = O9.c.ic_white_balance_sunlight_normal_shadow_cv;
        dVar3.f12801m = O9.f.pref_camera_whitebalance_entry_daylight;
        arrayList.add(dVar3);
        String strValueOf4 = String.valueOf(3);
        com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
        dVar4.d = -1;
        dVar4.f12794f = -1;
        dVar4.f12797i = -1;
        dVar4.f12798j = -1;
        dVar4.f12799k = -1;
        dVar4.f12814z = 0;
        dVar4.f12804p = strValueOf4;
        dVar4.f12793c = O9.c.ic_white_balance_fluorescent_normal_cv;
        dVar4.e = O9.c.ic_white_balance_fluorescent_normal_shadow_cv;
        dVar4.f12801m = O9.f.pref_camera_whitebalance_entry_fluorescent;
        arrayList.add(dVar4);
        String strValueOf5 = String.valueOf(6);
        com.android.camera.data.data.d dVar5 = new com.android.camera.data.data.d();
        dVar5.d = -1;
        dVar5.f12794f = -1;
        dVar5.f12797i = -1;
        dVar5.f12798j = -1;
        dVar5.f12799k = -1;
        dVar5.f12814z = 0;
        dVar5.f12804p = strValueOf5;
        dVar5.f12793c = O9.c.ic_white_balance_cloudy_normal_cv;
        dVar5.e = O9.c.ic_white_balance_cloudy_normal_shadow_cv;
        dVar5.f12801m = O9.f.pref_camera_whitebalance_entry_cloudy;
        arrayList.add(dVar5);
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        return true;
    }

    @Override // com.android.camera.data.data.r
    public final String e(int i10) {
        List<Integer> list = f11231g;
        if (list == null || list.size() == 0 || this.b < list.get(1).intValue() || this.b > ((Integer) H2.g(1, list)).intValue()) {
            return String.valueOf(1);
        }
        for (int i11 = 0; i11 < list.size() - 1; i11++) {
            if (this.b > list.get(i11).intValue()) {
                int i12 = i11 + 1;
                if (this.b <= list.get(i12).intValue()) {
                    float fIntValue = (this.b - list.get(i11).intValue()) / (list.get(i12).intValue() - list.get(i11).intValue());
                    if (i11 == 0 || fIntValue >= 0.5f) {
                        return String.valueOf(list.get(i12));
                    }
                    if (fIntValue < 0.5f) {
                        return String.valueOf(list.get(i11));
                    }
                } else {
                    continue;
                }
            }
        }
        return String.valueOf(1);
    }

    public final int g(int i10) {
        return Integer.valueOf(getComponentValue(i10)).intValue();
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentNextValue(int i10, boolean z4) {
        if (isEmpty()) {
            return null;
        }
        boolean zEquals = getComponentValue(i10).equals(String.valueOf(1));
        int i11 = 0;
        List<Integer> list = f11231g;
        if (zEquals) {
            return z4 ? String.valueOf(list.get(0)) : String.valueOf(1);
        }
        int iG = g(i10);
        String strValueOf = String.valueOf(1);
        while (true) {
            if (i11 >= list.size()) {
                i11 = -1;
                break;
            }
            if (list.get(i11).intValue() == iG) {
                break;
            }
            i11++;
        }
        int iClamp = MathUtils.clamp(z4 ? i11 + 1 : i11 - 1, -1, list.size() - 1);
        return iClamp == -1 ? strValueOf : String.valueOf(list.get(iClamp));
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.parameter_wb_title;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return String.valueOf(1);
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_whitebalance_title_abbr;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 != 164 ? i10 != 169 ? i10 != 180 ? "pref_camera_whitebalance_key_new" : "pref_camera_video_whitebalance_key_new" : "pref_camera_fastmotion_pro_whitebalance_key_new" : "pref_camera_cinemaster_pro_whitebalance_key_new";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyWB";
    }

    @Override // com.android.camera.data.data.c
    public final String getValueDisplayStringNotFromResource(int i10, String str) {
        if (str.equals(String.valueOf(1))) {
            return Integer.valueOf(this.b) + "K";
        }
        if (!i(str)) {
            return null;
        }
        return g(i10) + "K";
    }

    @Override // com.android.camera.data.data.c
    public final int getValueSelectedDrawable(int i10) {
        String componentValue = getComponentValue(i10);
        if (i(componentValue)) {
            return O9.c.ic_white_balance_manual;
        }
        int i11 = Ch.j.i(-1, componentValue);
        if (i11 == 1) {
            return O9.c.ic_manua_auto;
        }
        if (i11 == 2) {
            return O9.c.ic_white_balance_incandescent_cv;
        }
        if (i11 == 3) {
            return O9.c.ic_white_balance_fluorescent_cv;
        }
        if (i11 == 5) {
            return O9.c.ic_white_balance_sunlight_cv;
        }
        if (i11 != 6) {
            return -1;
        }
        return O9.c.ic_white_balance_cloudy_cv;
    }

    @Override // com.android.camera.data.data.c
    public final int getValueSelectedShadowDrawable(int i10) {
        String componentValue = getComponentValue(i10);
        if (i(componentValue)) {
            return O9.c.ic_white_balance_manual_shadow;
        }
        int i11 = Ch.j.i(-1, componentValue);
        if (i11 == 1) {
            return O9.c.ic_manua_auto_shadow;
        }
        if (i11 == 2) {
            return O9.c.ic_white_balance_incandescent_shadow_cv;
        }
        if (i11 == 3) {
            return O9.c.ic_white_balance_fluorescent_shadow_cv;
        }
        if (i11 == 5) {
            return O9.c.ic_white_balance_sunlight_shadow_cv;
        }
        if (i11 != 6) {
            return -1;
        }
        return O9.c.ic_white_balance_cloudy_shadow_cv;
    }

    public final int h() {
        return this.f11234a ? this.b : g(this.mCurrentMode);
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 164 || i10 == 167 || i10 == 169 || i10 == 180;
    }

    public final void j(int i10, int i11) {
        setComponentValue(i10, String.valueOf(i11));
    }

    public final void k(int i10, String str) {
        this.f11234a = String.valueOf(1).equals(str);
    }

    @Override // com.android.camera.data.data.c
    public final void reset(int i10) {
        super.reset(i10);
        k(i10, getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        setComponentValue(i10, String.valueOf(1));
    }
}
