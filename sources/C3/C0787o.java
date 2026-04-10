package C3;

import A.T0;
import V3.c1;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.module.LongExposureModule;
import com.android.camera.module.VideoModule;
import j6.C2797b;
import w7.C3593b;

/* JADX INFO: renamed from: C3.o, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0787o extends B3.l<Integer, VideoModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f1550h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f1551i = false;

    @Override // B3.d
    public final void a() {
        boolean z4 = u(0).intValue() == 1;
        if (this.f1551i && z4) {
            this.f1550h = true;
        } else if (o() && z4) {
            this.f1551i = true;
            this.f1550h = true;
        }
    }

    @Override // B3.d
    public final void b() {
        if (this.f1550h && this.f1551i) {
            c1.impl().ifPresent(new T0(this, 2));
        }
    }

    @Override // B3.d
    public final boolean c() {
        if (!((VideoModule) this.f1067a).getRecordingFlag()) {
            this.f1551i = true;
        }
        return ((VideoModule) this.f1067a).isRecording();
    }

    @Override // B3.d
    public final int d() {
        return LongExposureModule.NEXT_UPDATE_DELAY;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "LowBattery";
    }

    @Override // B3.d
    public final boolean g() {
        if (((VideoModule) this.f1067a).getModuleIndex() == 180 || ((VideoModule) this.f1067a).getModuleIndex() == 162 || ((VideoModule) this.f1067a).getModuleIndex() == 164) {
            boolean z4 = C3593b.f29847h;
            C3593b.C0436b.f29857a.getClass();
            if (C2797b.f23001q) {
                return true;
            }
        }
        return false;
    }

    @Override // B3.d
    public final boolean h() {
        return true;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20779b1.a();
    }
}
