package b0;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/* JADX INFO: renamed from: b0.p0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1317p0 extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.android.camera.data.data.d[] f11308a;

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getContentDescriptionString() {
        return O9.f.tv_picturestyle_custom_color_temperature;
    }

    @Override // com.android.camera.data.data.c
    public final String getDefaultValue(int i10) {
        return SessionDescription.SUPPORTED_SDP_VERSION;
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        return O9.f.tv_picturestyle_custom_color_temperature;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        if (this.mItems == null) {
            com.android.camera.data.data.d[] dVarArr = this.f11308a;
            if (dVarArr == null) {
                dVarArr = (com.android.camera.data.data.d[]) ((List) IntStream.range(-50, 51).mapToObj(new C1315o0(0)).collect(Collectors.toList())).toArray(new com.android.camera.data.data.d[101]);
                this.f11308a = dVarArr;
            }
            this.mItems = Arrays.asList(dVarArr);
        }
        return this.mItems;
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return "pref_qc_camera_style_color_temp_key";
    }

    @Override // com.android.camera.data.data.c
    public final String getRangeUpperInView() {
        return "100";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentManuallyColorSubTemperature";
    }
}
