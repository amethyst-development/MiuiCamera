package C3;

import P5.C0998h;
import P5.C1014p;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.BaseModule;

/* JADX INFO: loaded from: classes2.dex */
public final class O extends B3.l<Integer, BaseModule> {
    @Override // B3.d
    public final void a() {
        if (o()) {
            P5.G gN = this.f1067a.getCameraManager().N();
            gN.f6521a.f6678f3 = u(0).intValue() == 1;
            gN.c().ifPresent(new C1014p(gN, 1));
            this.f1067a.updatePreferenceInWorkThread(new int[0]);
        }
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
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "InSensorZoomASD";
    }

    @Override // B3.d
    public final boolean g() {
        return C0998h.B2(this.b) || C0998h.E1(this.b);
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20706D0.a();
    }
}
