package f0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: f0.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2309k extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return TtmlNode.TAG_HEAD;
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
        dVar.f12804p = TtmlNode.TAG_HEAD;
        int i10 = O9.c.ic_master_head_cv;
        dVar.f12793c = i10;
        dVar.e = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.beauty_body_head;
        com.android.camera.data.data.d dVarB = A.P.b(arrayList, dVar);
        dVarB.f12793c = -1;
        dVarB.d = -1;
        dVarB.e = -1;
        dVarB.f12794f = -1;
        dVarB.f12797i = -1;
        dVarB.f12798j = -1;
        dVarB.f12799k = -1;
        dVarB.f12814z = 0;
        dVarB.f12804p = TtmlNode.TAG_BODY;
        int i11 = O9.c.ic_master_body_cv;
        dVarB.f12793c = i11;
        dVarB.e = i11;
        dVarB.f12794f = i11;
        dVarB.f12799k = O9.f.beauty_body_whole;
        arrayList.add(dVarB);
        return Collections.unmodifiableList(arrayList);
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_mimoji_mode_value_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAvatar";
    }
}
