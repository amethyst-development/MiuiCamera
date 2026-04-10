package f0;

import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: f0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2301c extends com.android.camera.data.data.c {
    public C2301c(s0 s0Var) {
        super(s0Var);
        this.mItems = new ArrayList();
        List<com.android.camera.data.data.d> list = this.mItems;
        com.android.camera.data.data.d dVar = new com.android.camera.data.data.d();
        dVar.f12793c = -1;
        dVar.d = -1;
        dVar.e = -1;
        dVar.f12794f = -1;
        dVar.f12797i = -1;
        dVar.f12798j = -1;
        dVar.f12799k = -1;
        dVar.f12814z = 0;
        dVar.f12804p = "normal";
        int i10 = O9.c.ic_config_rec_type_normal;
        dVar.f12793c = i10;
        dVar.f12794f = i10;
        dVar.f12799k = O9.f.pref_camera_rec_type_normal;
        list.add(dVar);
        List<com.android.camera.data.data.d> list2 = this.mItems;
        com.android.camera.data.data.d dVar2 = new com.android.camera.data.data.d();
        dVar2.f12793c = -1;
        dVar2.d = -1;
        dVar2.e = -1;
        dVar2.f12794f = -1;
        dVar2.f12797i = -1;
        dVar2.f12798j = -1;
        dVar2.f12799k = -1;
        dVar2.f12814z = 0;
        dVar2.f12804p = "audio zoom";
        int i11 = O9.c.ic_config_rec_type_audio_zoom;
        dVar2.f12793c = i11;
        dVar2.f12794f = i11;
        dVar2.f12799k = O9.f.pref_camera_rec_type_audio_zoom;
        list2.add(dVar2);
        List<com.android.camera.data.data.d> list3 = this.mItems;
        com.android.camera.data.data.d dVar3 = new com.android.camera.data.data.d();
        dVar3.f12793c = -1;
        dVar3.d = -1;
        dVar3.e = -1;
        dVar3.f12794f = -1;
        dVar3.f12797i = -1;
        dVar3.f12798j = -1;
        dVar3.f12799k = -1;
        dVar3.f12814z = 0;
        dVar3.f12804p = "3d record";
        int i12 = O9.c.ic_config_rec_type_3d_record;
        dVar3.f12793c = i12;
        dVar3.f12794f = i12;
        dVar3.f12799k = O9.f.pref_camera_rec_type_3d_record;
        list3.add(dVar3);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "normal";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_ai_audio;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_ai_audio";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAiAudio";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isEmpty() {
        return this.mItems == null || this.mItems.isEmpty();
    }
}
