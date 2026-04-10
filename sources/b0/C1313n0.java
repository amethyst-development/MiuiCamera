package b0;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.List;

/* JADX INFO: renamed from: b0.n0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1313n0 extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getContentDescriptionString() {
        return O9.f.tv_picturestyle_custom_color;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.tv_picturestyle_custom_color;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_qc_camera_style_color_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getRangeUpperInView() {
        return "100";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyColor";
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void resetComponentValue(int i10) {
        super.resetComponentValue(i10);
        setComponentValue(i10, SessionDescription.SUPPORTED_SDP_VERSION);
    }
}
