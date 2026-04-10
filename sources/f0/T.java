package f0;

import A.C0644w3;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.ArrayList;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public class T extends com.android.camera.data.data.c {
    public int g() {
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.Y();
        return O9.f.macro_mode;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public List<com.android.camera.data.data.d> getItems() {
        return new ArrayList();
    }

    @Override // com.android.camera.data.data.c
    public String getKey(int i10) {
        if (i10 != 169) {
            return C0644w3.i("pref_camera_macro_scene_mode_key_", i10);
        }
        StringBuilder sb2 = new StringBuilder("pref_camera_macro_scene_mode_key_");
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.h1();
        sb2.append(i10);
        return sb2.toString();
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningMacroMode";
    }

    public final void h(int i10) {
        setComponentValue(i10, com.android.camera.data.data.c.VALUE_OFF);
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
    }
}
