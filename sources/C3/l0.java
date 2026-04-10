package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.video.SlowMotionModule;

/* JADX INFO: loaded from: classes2.dex */
public final class l0 extends B3.l<Long, SlowMotionModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Long f1527h;

    @Override // B3.d
    public final void a() {
        this.f1527h = u(null);
    }

    @Override // B3.d
    public final void b() {
        ((SlowMotionModule) this.f1067a).consumeMotionResult(this.f1527h);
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
        return "SlowMotionDetectionASD";
    }

    @Override // B3.d
    public final boolean g() {
        return ((b0.Y) Z.a.a().v(b0.Y.class)).k();
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Long> t() {
        return d6.I.f20737N1.a();
    }
}
