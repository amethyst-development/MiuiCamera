package b0;

import A.C0644w3;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import w7.C3593b;

/* JADX INFO: renamed from: b0.e0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1295e0 extends com.android.camera.data.data.c implements com.android.camera.data.data.k {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(com.android.camera.data.data.t tVar) {
        com.android.camera.data.data.t tVar2 = tVar;
        int i10 = tVar2.f12821a;
        int i11 = tVar2.b;
        ArrayList arrayList = new ArrayList();
        if (i11 == 0) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.F4()) {
                if (i10 == 166 || i10 == 171 || i10 == 172) {
                    this.mItems = Collections.unmodifiableList(Collections.emptyList());
                    return;
                }
                com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
                dVar.d = -1;
                dVar.e = -1;
                dVar.f12797i = -1;
                dVar.f12798j = -1;
                dVar.f12799k = -1;
                dVar.f12814z = 0;
                dVar.f12804p = com.android.camera.data.data.c.VALUE_OFF;
                int i12 = O9.c.icon_config_ultra_wide_off;
                dVar.f12793c = i12;
                dVar.f12794f = i12;
                com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
                dVarB.d = -1;
                dVarB.e = -1;
                dVarB.f12797i = -1;
                dVarB.f12798j = -1;
                dVarB.f12799k = -1;
                dVarB.f12814z = 0;
                dVarB.f12804p = com.android.camera.data.data.c.VALUE_ON;
                int i13 = O9.c.icon_config_ultra_wide_on;
                dVarB.f12793c = i13;
                dVarB.f12794f = i13;
                arrayList.add(dVarB);
                this.mItems = Collections.unmodifiableList(arrayList);
                return;
            }
        }
        this.mItems = Collections.unmodifiableList(Collections.emptyList());
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        if (i10 != 160) {
            return (i10 == 169 || i10 == 162) ? "pref_ultra_wide_status162" : i10 != 163 ? C0644w3.i("pref_ultra_wide_status", i10) : "pref_ultra_wide_status163";
        }
        throw new RuntimeException("unspecified ultra wide");
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigUltraWide";
    }
}
