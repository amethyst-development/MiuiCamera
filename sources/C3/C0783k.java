package C3;

import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.AmbilightModule;
import w7.C3594c;

/* JADX INFO: renamed from: C3.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0783k extends B3.l<Long, AmbilightModule> {
    @Override // B3.d
    public final void a() {
        if (u(0L).longValue() != 0) {
            ((AmbilightModule) this.f1067a).setExposureTime(u(0L).longValue() * 1000);
        }
    }

    @Override // B3.d
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return ((AmbilightModule) this.f1067a).getSceneMode() == 4;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "AmbilightAeExposure";
    }

    @Override // B3.d
    public final boolean g() {
        return C0998h.s1(this.b) && C3594c.f29863i;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Long> t() {
        return d6.I.f20830p1.a();
    }
}
