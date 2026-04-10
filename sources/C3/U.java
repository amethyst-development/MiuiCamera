package C3;

import P5.AbstractC0984a;
import V3.e1;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.Camera2Module;
import w7.C3593b;

/* JADX INFO: loaded from: classes2.dex */
public final class U extends B3.j<Camera2Module> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1403g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1404h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1405i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1406j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f1407k = false;

    @Override // B3.d
    public final void a() {
        boolean z4 = this.f1403g == 1;
        this.f1404h = z4;
        if (z4) {
            AbstractC0984a abstractC0984aR = ((Camera2Module) this.f1067a).getCameraManager().r();
            int i10 = ((Camera2Module) this.f1067a).getCameraManager().N().f6521a.f6684h0;
            if (1 == i10 || 2 == i10) {
                this.f1404h = false;
                return;
            }
            if (3 == i10) {
                int i11 = this.f1406j;
                if ((abstractC0984aR == null || !abstractC0984aR.V(i10, Integer.valueOf(this.f1405i))) && i11 != 3) {
                    return;
                }
                this.f1404h = false;
            }
        }
    }

    @Override // B3.d
    public final void b() {
        if (o()) {
            Log.d("MotionCaptureASD", "MotionCaptureShow: " + this.f1404h, new Object[0]);
            this.f1407k = this.f1404h;
            ((b0.L) Z.a.a().v(b0.L.class)).f11217a = this.f1404h;
            e1.impl().ifPresent(new A.E(15));
        }
    }

    @Override // B3.d
    public final boolean c() {
        return ((b0.L) Z.a.a().v(b0.L.class)).isSupportMode(((Camera2Module) this.f1067a).getModuleIndex());
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "MotionCaptureASD";
    }

    @Override // B3.d
    public final boolean g() {
        boolean z4 = C3593b.f29847h;
        return C3593b.C0436b.f29857a.e.W0() == 3;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1407k != this.f1404h;
    }

    @Override // B3.j
    public final void q() {
        n(CaptureResult.CONTROL_AE_STATE);
        n(CaptureResult.FLASH_STATE);
        n(d6.I.f20731L1.a());
    }

    @Override // B3.j
    public final void s() {
        this.f1405i = ((Integer) r(0, 0)).intValue();
        this.f1406j = ((Integer) r(1, 0)).intValue();
        this.f1403g = ((Integer) r(2, 0)).intValue();
    }
}
