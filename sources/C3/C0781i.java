package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.Camera2Module;
import w7.C3594c;

/* JADX INFO: renamed from: C3.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0781i extends B3.l<int[], Camera2Module> {
    @Override // B3.d
    public final void a() {
        int[] iArrU = u(null);
        boolean z4 = false;
        if (iArrU != null && iArrU[0] == 1) {
            z4 = true;
        }
        P5.H h10 = ((Camera2Module) this.f1067a).getCameraManager().N().f6521a;
        if (z4 != h10.e2) {
            h10.e2 = z4;
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return ((Camera2Module) this.f1067a).isIsAiShutterOn();
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "AiShutterExistMotion";
    }

    @Override // B3.d
    public final boolean g() {
        return C3594c.f29863i;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<int[]> t() {
        return d6.I.f20768Y.a();
    }
}
