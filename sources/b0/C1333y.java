package b0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: b0.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1333y extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "raw";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        ArrayList arrayList = new ArrayList();
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "raw";
        dVar.f12799k = O9.f.document_origin;
        dVar.f12801m = O9.f.accessibility_document_origin_button;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = "bin";
        dVarB.f12799k = O9.f.document_blackwhite;
        dVarB.f12801m = O9.f.accessibility_document_blackwhite_button;
        com.android.camera.data.data.d dVarB2 = A.P.b(arrayList, dVarB);
        dVarB2.f12793c = -1;
        dVarB2.d = -1;
        dVarB2.e = -1;
        dVarB2.f12794f = -1;
        dVarB2.f12797i = -1;
        dVarB2.f12798j = -1;
        dVarB2.f12799k = -1;
        dVarB2.f12814z = 0;
        dVarB2.f12804p = "color";
        dVarB2.f12799k = O9.f.document_strengthen;
        dVarB2.f12801m = O9.f.accessibility_document_strengthen_button;
        arrayList.add(dVarB2);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_document_mode_value_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigDocument";
    }
}
