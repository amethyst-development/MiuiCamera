package e0;

import A.W;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import java.util.List;
import w7.C3593b;

/* JADX INFO: loaded from: classes.dex */
public final class i extends com.android.camera.data.data.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f21549a;

    public final boolean g() {
        return this.f21549a && this.mParentDataItem.g("pref_camera_track_eye_preferred_key", true);
    }

    @Override // com.android.camera.data.data.c
    @NonNull
    @JacocoForceIgnore
    public final String getDefaultValue(int i10) {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getDefaultValue() not supported"));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final int getDisplayTitleString() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getDisplayTitleString() not supported"));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final List<com.android.camera.data.data.d> getItems() {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getItems() not supported"));
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final String getKey(int i10) {
        throw new UnsupportedOperationException(W.h(new StringBuilder(), this.TAG, "#getKey() not supported"));
    }

    @Override // com.android.camera.data.data.c
    public final String getTag() {
        return "ComponentGlobalTrackEye";
    }

    @Override // com.android.camera.data.data.c
    public final boolean isSupportMode(int i10) {
        if (i10 == 163) {
            return true;
        }
        if (i10 != 167) {
            return i10 == 171;
        }
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.M0();
    }

    @Override // com.android.camera.data.data.c
    @JacocoForceIgnore
    public final boolean isSwitchOn(int i10) {
        return g();
    }
}
