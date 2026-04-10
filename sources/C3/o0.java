package C3;

import P5.C0996g;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.module.Camera2Module;

/* JADX INFO: loaded from: classes2.dex */
public final class o0 extends B3.l<Integer, Camera2Module> {
    @Override // B3.d
    public final void a() {
        Integer numU = u(0);
        if (numU != null && numU.intValue() == 1 && ((Camera2Module) this.f1067a).getCameraManager().j0()) {
            ((Camera2Module) this.f1067a).onSprdNotifyNextCaptureReady();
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
        return 0;
    }

    @Override // B3.d
    @NonNull
    public final String f() {
        return "SprdCamFeatureSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g = this.b;
        return (c0996g == null || c0996g.X() == 0) ? false : true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20775a0.a();
    }
}
