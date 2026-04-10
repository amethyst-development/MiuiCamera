package b0;

import androidx.annotation.NonNull;
import com.android.camera.fragment.top.FragmentTopAlert;
import com.android.camera.jacoco.JacocoForceIgnore;
import defpackage.C0491;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1300h extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        ArrayList arrayList = new ArrayList();
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e1()) {
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.d = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "female";
            int i10 = O9.c.ic_new_config_beauty_mode_civi_fresh;
            dVar.f12793c = i10;
            dVar.e = i10;
            dVar.f12794f = i10;
            dVar.f12795g = O9.c.ic_new_config_beauty_mode_civi_fresh_top_mm;
            dVar.f12799k = O9.f.beauty_mo_ma_mm;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.d = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = "male";
            int i11 = O9.c.ic_new_config_beauty_mode_civi_film;
            dVarB.f12793c = i11;
            dVarB.e = i11;
            dVarB.f12794f = i11;
            dVarB.f12795g = O9.c.ic_new_config_beauty_mode_civi_film_top_mm;
            dVarB.f12799k = O9.f.beauty_mo_fe_mm;
            arrayList.add(dVarB);
        } else {
            com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
            dVar2.f12793c = -1;
            dVar2.d = -1;
            dVar2.e = -1;
            dVar2.f12794f = -1;
            dVar2.f12797i = -1;
            dVar2.f12798j = -1;
            dVar2.f12814z = 0;
            dVar2.f12804p = "female";
            dVar2.f12799k = O9.f.beauty_mo_ma;
            com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVar2);
            dVarB2.f12793c = -1;
            dVarB2.d = -1;
            dVarB2.e = -1;
            dVarB2.f12794f = -1;
            dVarB2.f12797i = -1;
            dVarB2.f12798j = -1;
            dVarB2.f12799k = -1;
            dVarB2.f12814z = 0;
            dVarB2.f12804p = "male";
            dVarB2.f12799k = !c3593b.O() ? O9.f.beauty_mo_fe : O9.f.beauty_mo_pr_cv;
            arrayList.add(dVarB2);
        }
        this.mItems = Collections.unmodifiableList(arrayList);
    }

    public final String g(int i10) {
        String str = null;
        if (isEmpty()) {
            return null;
        }
        String componentValue = getComponentValue(i10);
        if (this.mItems.size() <= 1) {
            return componentValue;
        }
        int i11 = 0;
        while (i11 < this.mItems.size()) {
            String str2 = this.mItems.get(i11).f12804p;
            int i12 = i11 + 1;
            int i13 = i11 == this.mItems.size() - 1 ? 0 : i12;
            if (str2.equals(componentValue)) {
                str = this.mItems.get(i13).f12804p;
            }
            i11 = i12;
        }
        return str;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        boolean z4 = C3593b.f29847h;
        C3593b c3593b = C3593b.C0436b.f29857a;
        if (c3593b.e.X5() == 2) {
            return "female";
        }
        C0491 c0491 = c3593b.e;
        return (c0491.X5() == 3 || c0491.X5() == 4 || c3593b.O()) ? "male" : "female";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.beauty_mode_display_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_beauty_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigBeautyMode";
    }

    public final com.android.camera.data.data.d h() {
        String componentValue = getComponentValue(FragmentTopAlert.FRAGMENT_INFO);
        for (com.android.camera.data.data.d dVar : this.mItems) {
            if (componentValue.equals(dVar.f12804p)) {
                return dVar;
            }
        }
        return null;
    }

    @JacocoForceIgnore
    public final void i(String str) {
        if (isEmpty()) {
            return;
        }
        T9.a aVar = this.mParentDataItem;
        aVar.f();
        aVar.q("pref_camera_beauty_mode_key", str);
        aVar.b();
    }
}
