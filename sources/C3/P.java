package C3;

import P5.C0996g;
import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class P extends B3.l<Integer, Camera2Module> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public C0996g f1386h;

    @Override // B3.d
    public final void a() {
        boolean z4 = u(0).intValue() == 1;
        if (C0998h.b1(this.f1386h)) {
            if (z4 && com.android.camera.data.data.v.f0()) {
                z4 = false;
            }
            if (z4 && com.android.camera.data.data.j.L()) {
                z4 = false;
            }
        }
        if (z4 != ((Camera2Module) this.f1067a).getNightManager().f29081m) {
            Log.d("LLS", A.O.b("is lls needed = ", z4), new Object[0]);
            ((Camera2Module) this.f1067a).getNightManager().f29081m = z4;
            P5.H h10 = ((Camera2Module) this.f1067a).getCameraManager().N().f6521a;
            if (h10.f6596L0 != z4) {
                h10.f6596L0 = z4;
            }
        }
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
    }

    @Override // B3.d
    public final boolean c() {
        return ((Camera2Module) this.f1067a).getCameraManager().D() != 3;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "LLS";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g = this.b;
        this.f1386h = c0996g;
        if (c0996g != null && c0996g.B0(d6.I.f20739O0.b())) {
            boolean z4 = C3593b.f29847h;
            if (C3593b.C0436b.f29857a.e.B6()) {
                return true;
            }
        }
        return false;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20739O0.a();
    }
}
