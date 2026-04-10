package C3;

import P5.C0996g;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;

/* JADX INFO: loaded from: classes2.dex */
public final class X extends B3.l<Float, BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public float f1415h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public float f1416i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1417j;

    @Override // B3.d
    public final void a() {
        this.f1415h = u(Float.valueOf(0.0f)).floatValue();
        if (o()) {
            this.f1416i = this.f1415h;
            Log.d("NightFallbackDetectedSimpleASD", "detect NightFallBackLux " + this.f1415h + ", mThreshold:" + this.f1417j, new Object[0]);
            if (this.f1415h > this.f1417j) {
                Z.a.i().f21956w = true;
            } else {
                Z.a.i().f21956w = false;
            }
        }
    }

    @Override // B3.d
    @JacocoForceIgnore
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
        return "NightFallbackDetectedSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        C0996g c0996g = this.b;
        if (!(c0996g != null && (c0996g.S() & 15) == 1)) {
            return false;
        }
        C0996g c0996g2 = this.b;
        this.f1417j = c0996g2 != null ? c0996g2.S() >> 4 : 0;
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1416i != this.f1415h;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Float> t() {
        return d6.I.L.a();
    }
}
