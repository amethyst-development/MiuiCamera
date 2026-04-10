package b0;

import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class X extends com.android.camera.data.data.c {
    @Override // com.android.camera.data.data.c
    public final String getComponentValue(int i10) {
        return getKey(i10).endsWith("unsupported") ? "off" : super.getComponentValue(i10);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    public final String getDefaultValue(int i10) {
        return "off";
    }

    @Override // com.android.camera.data.data.c
    public final int getDisplayTitleString() {
        return 0;
    }

    @Override // com.android.camera.data.data.c
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(A.W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getKey(int i10) {
        return i10 == 227 ? "pref_camera_security_line" : "pref_camera_security_line_unsupported";
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentConfigSecurity";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSwitchOn(int i10) {
        return "on".equals(getComponentValue(i10));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final void setComponentValue(int i10, String str) {
        if (getKey(i10).endsWith("unsupported")) {
            return;
        }
        super.setComponentValue(i10, str);
    }

    @Override // com.android.camera.data.data.c
    public final void toSwitch(int i10, boolean z4) {
        setComponentValue(i10, z4 ? "on" : "off");
    }
}
