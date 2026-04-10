package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.ThermalDetector;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;

/* JADX INFO: renamed from: C3.w, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0794w extends B3.l<Integer, BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final ThermalDetector f1609h;

    public C0794w(ThermalDetector thermalDetector) {
        this.f1609h = thermalDetector;
    }

    @Override // B3.d
    public final void a() {
        ThermalDetector thermalDetector;
        Integer numU = u(0);
        int iIntValue = numU.intValue();
        if (Kb.a.d < iIntValue) {
            if (!Kb.a.b) {
                Kb.a.f4362c = iIntValue;
                Kb.a.b = true;
            }
            Kb.a.d = iIntValue;
        }
        if (!o() || (thermalDetector = this.f1609h) == null) {
            return;
        }
        thermalDetector.f12733a = numU.intValue();
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return true;
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "CameraThermalResult";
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
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20763W0.a();
    }
}
