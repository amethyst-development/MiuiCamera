package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;

/* JADX INFO: loaded from: classes2.dex */
public final class J extends B3.l<Float, BaseModule> {
    @Override // B3.d
    public final void a() {
        Float fU = u(null);
        if (fU != null) {
            this.f1067a.setFocusDistance(fU);
        }
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "FocusDistance";
    }

    @Override // B3.d
    public final boolean g() {
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Float> t() {
        return CaptureResult.LENS_FOCUS_DISTANCE;
    }
}
