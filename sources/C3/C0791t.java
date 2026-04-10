package C3;

import A.F2;
import android.hardware.camera2.CaptureResult;
import android.hardware.display.DisplayManager;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import w7.C3593b;

/* JADX INFO: renamed from: C3.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0791t extends B3.l<Integer, BaseModule> {
    @Override // B3.d
    public final void a() {
        Integer numU;
        if (!o() || (numU = u(0)) == null) {
            return;
        }
        F2 f22 = F2.a.f36a;
        boolean z4 = numU.intValue() == 1;
        if (f22.f31a != 1) {
            return;
        }
        f22.f35h = z4;
        boolean zC = f22.c();
        DisplayManager displayManager = f22.e;
        try {
            if (zC) {
                Log.d("CameraBrightness", "updateBrightnessInAutoMode(0.5)", new Object[0]);
                f22.f34g = 0.5f;
                displayManager.setTemporaryAutoBrightnessAdjustment(0.5f);
            } else {
                if (!z4 || f22.f34g != 0.5f) {
                    Log.d("CameraBrightness", "updateBrightnessInAutoMode do nothing because ,mNeedCameraFrameReady is " + f22.d + ",mUseDefaultValue is " + f22.b + ",mPaused is " + f22.f32c + ",mScreenAutoBrightnessRatio is " + f22.f34g + ",mForceClose is " + f22.f35h, new Object[0]);
                    return;
                }
                Log.d("CameraBrightness", "updateBrightnessInAutoMode(0)", new Object[0]);
                f22.f34g = 0.0f;
                displayManager.setTemporaryAutoBrightnessAdjustment(0.0f);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return F2.a.f36a.f31a == 1;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "CameraBrightResultSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.a();
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20757U0.a();
    }
}
