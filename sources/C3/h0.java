package C3;

import A.C0644w3;
import P5.C0996g;
import V3.e1;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;

/* JADX INFO: loaded from: classes2.dex */
public final class h0 extends B3.l<Boolean, BaseModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public long f1493i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1494j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public volatile boolean f1495k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0996g f1496l;

    @Override // B3.d
    public final void a() {
        this.f1067a.checkSatFallback(u(Boolean.FALSE).booleanValue(), this.f1492h, this.f1493i);
    }

    @Override // B3.d
    @JacocoForceIgnore
    public final void b() {
        if (this.f1495k) {
            this.f1495k = false;
            e1.impl().ifPresent(new A.A(19));
        }
    }

    @Override // B3.d
    public final boolean c() {
        return !this.f1067a.mInStartingFocusRecording;
    }

    @Override // B3.d
    public final int d() {
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "SATFallbackDetected";
    }

    @Override // B3.d
    public final boolean g() {
        this.f1496l = this.b;
        return this.f1067a.shouldCheckSatFallbackState();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.d
    public final void j(CaptureResult captureResult) {
        this.f1492h = captureResult.getSequenceId();
        this.f1493i = captureResult.getFrameNumber();
        BaseModule baseModule = this.f1067a;
        if (baseModule.getModuleIndex() != 162) {
            this.f1494j = -1;
            return;
        }
        int iD = P5.L.d(captureResult);
        if (this.f1494j != iD) {
            boolean z4 = false;
            Log.d("SATFallbackDetected", C0644w3.i("newMasterCameraId: ", iD), new Object[0]);
            this.f1494j = iD;
            boolean zD0 = com.android.camera.data.data.j.d0(162, this.f1496l);
            if (zD0 && iD != 2) {
                z4 = true;
            }
            baseModule.setNormalHDRTargetState(!z4);
            this.f1495k = zD0;
        }
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Boolean> t() {
        return d6.I.f20710E0.a();
    }
}
