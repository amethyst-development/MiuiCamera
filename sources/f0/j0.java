package f0;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21890a;

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_ON;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            ArrayList arrayList = new ArrayList();
            com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
            dVar.f12793c = -1;
            dVar.d = -1;
            dVar.e = -1;
            dVar.f12794f = -1;
            dVar.f12797i = -1;
            dVar.f12798j = -1;
            dVar.f12814z = 0;
            dVar.f12804p = com.android.camera.data.data.c.VALUE_ON;
            int i10 = O9.f.module_name_super_moon;
            dVar.f12799k = i10;
            com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
            dVarB.f12793c = -1;
            dVarB.d = -1;
            dVarB.e = -1;
            dVarB.f12794f = -1;
            dVarB.f12797i = -1;
            dVarB.f12798j = -1;
            dVarB.f12814z = 0;
            dVarB.f12804p = com.android.camera.data.data.c.VALUE_OFF;
            dVarB.f12799k = i10;
            arrayList.add(dVarB);
            this.mItems = Collections.unmodifiableList(arrayList);
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_super_moon_mode_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningSuperMoon";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(160));
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        setComponentValue(160, z4 ? com.android.camera.data.data.c.VALUE_ON : com.android.camera.data.data.c.VALUE_OFF);
    }
}
