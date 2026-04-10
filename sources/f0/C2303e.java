package f0;

import androidx.annotation.NonNull;
import f0.w0;
import java.util.List;

/* JADX INFO: renamed from: f0.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2303e extends com.android.camera.data.data.c implements w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f21826a;

    /* JADX DEBUG: Method arguments types fixed to match base method, original types: [java.lang.Object] */
    @Override // com.android.camera.data.data.p
    public final void c(w0.a aVar) {
        this.f21826a = aVar.b;
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return com.android.camera.data.data.c.VALUE_OFF;
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return null;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_camera_ai_enhanced_video";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningAiEnhancedVideo";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        if (this.f21826a == 0 && i10 == 162 && Z.a.f().O()) {
            return com.android.camera.data.data.c.VALUE_ON.equals(getComponentValue(i10));
        }
        return false;
    }
}
