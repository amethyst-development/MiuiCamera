package d0;

import A.P;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class h extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "false";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.pref_watermark_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null || this.mItems.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = "false";
            int i10 = O9.f.pref_n_s_o_m;
            dVar.f12799k = i10;
            dVar.f12801m = i10;
            dVar.f12805q = true;
            com.android.camera.data.data.d dVarB = P.b(arrayList, dVar);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = com.xiaomi.onetrack.util.a.f20365i;
            int i11 = O9.f.pref_n_s_o_l;
            dVarB.f12799k = i11;
            dVarB.f12801m = i11;
            dVarB.f12805q = true;
            arrayList.add(dVarB);
            this.mItems = Collections.unmodifiableList(arrayList);
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_watermark_switch_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentLiveWatermark";
    }
}
