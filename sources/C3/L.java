package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.Camera2Module;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class L extends B3.l<Boolean, Camera2Module> {
    @Override // B3.d
    public final void a() {
        ((Camera2Module) this.f1067a).setHHTDisabled(u(Boolean.FALSE).booleanValue());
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
        return "HHTDisable";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.j6();
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Boolean> t() {
        return d6.I.f20713F.a();
    }
}
