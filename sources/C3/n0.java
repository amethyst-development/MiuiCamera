package C3;

import P5.C0996g;
import android.hardware.camera2.CameraCharacteristics;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.Camera2Module;
import d6.C2215h;
import w7.C3594c;

/* JADX INFO: loaded from: classes2.dex */
public final class n0 extends B3.l<Integer, Camera2Module> {
    @Override // B3.d
    public final void a() {
        ((Camera2Module) this.f1067a).setSpecShotMode(u(null));
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        C0996g c0996g;
        if (!((Camera2Module) this.f1067a).getCameraManager().N().f6521a.f6620R0 || (c0996g = this.b) == null) {
            return false;
        }
        if (c0996g.f7212V == null) {
            d6.J<CameraCharacteristics.Key<Boolean>> j10 = C2215h.f20952P0;
            if (c0996g.B0(j10.b())) {
                Boolean bool = (Boolean) d6.K.g(c0996g.d, j10, d6.K.f20871a);
                c0996g.f7212V = Boolean.valueOf(bool != null && bool.booleanValue());
            } else {
                c0996g.f7212V = Boolean.FALSE;
            }
        }
        return c0996g.f7212V.booleanValue();
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "SpecShotMode";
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
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20854w.a();
    }
}
