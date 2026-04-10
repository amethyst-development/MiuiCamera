package f0;

import android.text.TextUtils;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import java.util.List;

/* JADX INFO: renamed from: f0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2314p extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean checkValueValid(int i10, String str) {
        if (!TextUtils.isEmpty(str)) {
            return true;
        }
        Log.d(this.TAG, "checkValueValid: invalid value!", new Object[0]);
        return false;
    }

    @Override // com.android.camera.data.data.c
    public final int getContentDescriptionString() {
        return O9.f.pref_camera_fastmotion_speed;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return "1.0:3.0";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return O9.f.pref_camera_fastmotion_speed;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_cinematic_dolly_zoom_range";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentRunningCinematicDollyZoomRange";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, "1.0:3.0");
    }
}
