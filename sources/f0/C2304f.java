package f0;

import P5.C0998h;
import androidx.annotation.NonNull;
import f0.w0;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: f0.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2304f extends com.android.camera.data.data.c implements w0 {
    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        w0.a aVar2 = aVar;
        if (Z.a.f().K() && C0998h.r1(aVar2.f12822c)) {
            int i10 = aVar2.f12821a;
            setComponentValue(i10, super.getComponentValue(i10));
        }
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "pref_ambient_lighting_none";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return Collections.emptyList();
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_ambient_lighting_type";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAmbientLighting";
    }
}
