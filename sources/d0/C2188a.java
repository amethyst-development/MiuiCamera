package d0;

import A.P;
import androidx.annotation.NonNull;
import com.android.camera.data.data.t;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: d0.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2188a extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    public C2188a(j jVar) {
        super(jVar);
        this.mItems = new ArrayList();
        List<com.android.camera.data.data.d> list = this.mItems;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "15000";
        int i10 = O9.c.ic_config_duration_15s;
        dVar.f12793c = new int[]{i10, i10}[0];
        dVar.f12794f = new int[]{i10, i10}[1];
        dVar.f12799k = O9.f.pref_camera_hdr_entry_off;
        list.add(dVar);
    }

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(t tVar) {
        int i10 = tVar.f12821a;
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "15000";
        int i11 = O9.c.ic_config_duration_15s;
        dVar.f12793c = new int[]{i11, i11}[0];
        dVar.f12794f = new int[]{i11, i11}[1];
        int i12 = O9.f.pref_camera_hdr_entry_off;
        dVar.f12799k = i12;
        com.android.camera.data.data.d dVarB = P.b(arrayList, dVar);
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "30000";
        int i13 = O9.c.ic_config_duration_30s;
        dVarB.f12793c = new int[]{i13, i13}[0];
        dVarB.f12794f = new int[]{i13, i13}[1];
        dVarB.f12799k = i12;
        com.android.camera.data.data.d dVarB2 = P.b(arrayList, dVarB);
        dVarB2.d = -1;
        dVarB2.e = -1;
        dVarB2.f12797i = -1;
        dVarB2.f12798j = -1;
        dVarB2.f12814z = 0;
        dVarB2.f12804p = "60000";
        int i14 = O9.c.ic_config_duration_60s;
        dVarB2.f12793c = new int[]{i14, i14}[0];
        dVarB2.f12794f = new int[]{i14, i14}[1];
        dVarB2.f12799k = i12;
        com.android.camera.data.data.d dVarB3 = P.b(arrayList, dVarB2);
        dVarB3.d = -1;
        dVarB3.e = -1;
        dVarB3.f12797i = -1;
        dVarB3.f12798j = -1;
        dVarB3.f12814z = 0;
        dVarB3.f12804p = "90000";
        int i15 = O9.c.ic_config_duration_90s;
        dVarB3.f12793c = new int[]{i15, i15}[0];
        dVarB3.f12794f = new int[]{i15, i15}[1];
        dVarB3.f12799k = i12;
        arrayList.add(dVarB3);
        this.mItems = arrayList;
    }

    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return isEmpty() ? "15000" : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return i10 == 190 ? "60000" : "15000";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_live_duration_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_mi_live_duration";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveDuration";
    }

    @Override // com.android.camera.data.data.c
    public final int getValueSelectedShadowDrawable(int i10) {
        String componentValue = getComponentValue(i10);
        if ("15000".equals(componentValue)) {
            return O9.c.ic_config_duration_15s_shadow;
        }
        if ("30000".equals(componentValue)) {
            return O9.c.ic_config_duration_30s_shadow;
        }
        if ("60000".equals(componentValue)) {
            return O9.c.ic_config_duration_60s_shadow;
        }
        if ("90000".equals(componentValue)) {
            return O9.c.ic_config_duration_90s_shadow;
        }
        return -1;
    }
}
