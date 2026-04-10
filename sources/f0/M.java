package f0;

import A.C0644w3;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class M extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @NonNull
    public String getDefaultValue(int i10) {
        return "100";
    }

    @Override // com.android.camera.data.data.c
    public int getDisplayTitleString() {
        return O9.f.pref_camera_coloreffect_title;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        return C0644w3.i("pref_camera_shader_coloreffect_degree_key_", i10);
    }

    @Override // com.android.camera.data.data.c
    public String getTag() {
        return "ComponentRunningFilterDegree";
    }
}
