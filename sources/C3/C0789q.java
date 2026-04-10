package C3;

import P5.C0998h;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import com.android.camera.module.LongExposureModule;

/* JADX INFO: renamed from: C3.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0789q extends B3.l<Byte, BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1555h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1556i;

    @Override // B3.d
    public final void a() {
        this.f1555h = u((byte) 0).byteValue();
        if (o()) {
            this.f1556i = this.f1555h;
            Log.d("BokehFallbackDetectedSimpleASD", "detect BokehFallBack is " + this.f1555h, new Object[0]);
            Z.a.i().f21955v = this.f1555h;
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
        return "BokehFallbackDetectedSimpleASD";
    }

    @Override // B3.d
    public final boolean g() {
        return C0998h.r3(this.b);
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.j
    public final boolean o() {
        return this.f1555h != this.f1556i;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Byte> t() {
        return d6.I.f20714F0.a();
    }
}
