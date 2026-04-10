package b0;

import A.N2;
import P5.C0996g;
import P5.C0998h;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.camera.basic.Global;
import com.xiaomi.onetrack.util.ab;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends com.android.camera.data.data.c implements com.android.camera.data.data.k, com.android.camera.data.data.q {
    @NonNull
    public static String h(@NonNull String str) {
        return androidx.concurrent.futures.a.g(Global.getApplication().getString(O9.f.config_name_quality) + ab.b, !str.equals("5") ? !str.equals("6") ? "" : Global.getContext().getString(O9.f.pref_video_quality_sub_1080p_new) : Global.getContext().getString(O9.f.pref_video_quality_sub_720p_new));
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        C0996g c0996g = tVar2.f12822c;
        ArrayList arrayList = new ArrayList();
        if (isSupportMode(i10)) {
            boolean zContains = C0998h.d0(c0996g).contains("1920x1080:120");
            boolean z4 = C3593b.f29847h;
            C3593b c3593b = C3593b.C0436b.f29857a;
            if ((c3593b.e.u0() != 120 || i11 != 0) && (c3593b.e.T() != 120 || i11 != 1)) {
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.f12793c = -1;
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12794f = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = "5";
                c4.j jVar = c4.i.f11670a;
                dVar.f12793c = jVar.N("5");
                dVar.f12794f = jVar.N("5");
                dVar.f12795g = jVar.N("5");
                dVar.f12802n = Global.getContext().getString(O9.f.pref_video_quality_sub_720p_new);
                dVar.f12810v = h("5");
                arrayList.add(dVar);
                if (zContains) {
                    com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
                    dVar2.f12793c = -1;
                    dVar2.d = -1;
                    dVar2.e = -1;
                    dVar2.f12794f = -1;
                    dVar2.f12797i = -1;
                    dVar2.f12798j = -1;
                    dVar2.f12799k = -1;
                    dVar2.f12814z = 0;
                    dVar2.f12804p = "6";
                    dVar2.f12793c = jVar.N("6");
                    dVar2.f12794f = jVar.N("6");
                    dVar2.f12795g = jVar.N("6");
                    dVar2.f12802n = Global.getContext().getString(O9.f.pref_video_quality_sub_1080p_new);
                    dVar2.f12810v = h("6");
                    arrayList.add(dVar2);
                }
            } else if (zContains) {
                com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
                dVar3.f12793c = -1;
                dVar3.d = -1;
                dVar3.e = -1;
                dVar3.f12794f = -1;
                dVar3.f12797i = -1;
                dVar3.f12798j = -1;
                dVar3.f12799k = -1;
                dVar3.f12814z = 0;
                dVar3.f12804p = "5";
                c4.j jVar2 = c4.i.f11670a;
                dVar3.f12793c = jVar2.N("5");
                dVar3.f12794f = jVar2.N("5");
                dVar3.f12795g = jVar2.N("5");
                dVar3.f12802n = Global.getContext().getString(O9.f.pref_video_quality_sub_720p_new);
                dVar3.f12810v = h("5");
                com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar3);
                dVarB.f12793c = -1;
                dVarB.d = -1;
                dVarB.e = -1;
                dVarB.f12794f = -1;
                dVarB.f12797i = -1;
                dVarB.f12798j = -1;
                dVarB.f12799k = -1;
                dVarB.f12814z = 0;
                dVarB.f12804p = "6";
                dVarB.f12793c = jVar2.N("6");
                dVarB.f12794f = jVar2.N("6");
                dVarB.f12795g = jVar2.N("6");
                dVarB.f12802n = Global.getContext().getString(O9.f.pref_video_quality_sub_1080p_new);
                dVarB.f12810v = h("6");
                arrayList.add(dVarB);
            } else {
                com.android.camera.data.data.d dVar4 = new com.android.camera.data.data.d();
                dVar4.f12793c = -1;
                dVar4.d = -1;
                dVar4.e = -1;
                dVar4.f12794f = -1;
                dVar4.f12797i = -1;
                dVar4.f12798j = -1;
                dVar4.f12799k = -1;
                dVar4.f12814z = 0;
                dVar4.f12804p = "5";
                c4.j jVar3 = c4.i.f11670a;
                dVar4.f12793c = jVar3.N("5");
                dVar4.f12794f = jVar3.N("5");
                dVar4.f12795g = jVar3.N("5");
                dVar4.f12802n = Global.getContext().getString(O9.f.pref_video_quality_sub_720p_new);
                dVar4.f12810v = h("5");
                arrayList.add(dVar4);
                if (c3593b.e.u0() == 120) {
                    setComponentValue(i10, "5");
                }
            }
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        if (isContain(str, this.mItems, true)) {
            return true;
        }
        Log.d(this.TAG, N2.g("checkValueValid: invalid value: ", str), new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean disableUpdate() {
        return this.mItems == null || this.mItems.size() == 1;
    }

    public final String g(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() < 2) {
            return componentValue;
        }
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str2 = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() + (-1) ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = this.mItems.get(i13).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getComponentValue(int i10) {
        String strL = this.mParentDataItem.l("pref_video_new_slow_motion_key", "5");
        if (strL == null || strL.equals("5") || checkValueValid(i10, strL)) {
            return strL;
        }
        Log.e(this.TAG, A.Q.e("Items do not have this ", strL, ",so return defaultValue = 5"), new Object[0]);
        return "5";
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return "5";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_video_quality_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_video_new_slow_motion_key";
    }

    @Override // com.android.camera.data.data.q
    public final int getSize() {
        if (this.mItems == null) {
            return 0;
        }
        return this.mItems.size();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigSlowMotionQuality";
    }

    public final boolean i(int i10, int i11) {
        if (F3.f.T().O(i11) == null) {
            return false;
        }
        String componentValue = getComponentValue(i10);
        for (int i12 = 0; i12 < this.mItems.size(); i12++) {
            if (this.mItems.get(i12).f12804p.equals(componentValue)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isShowText() {
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        return i10 == 172;
    }
}
