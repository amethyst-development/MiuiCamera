package C3;

import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.android.camera.module.SuperMoonModule;

/* JADX INFO: renamed from: C3.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0779g extends B3.l<Integer, SuperMoonModule> {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1475h;

    @Override // B3.d
    public final void a() {
        int iIntValue = u(0).intValue();
        if (this.f1475h != iIntValue) {
            Log.d("AiMoon", A.O.c(new StringBuilder("consumeAiSceneResult mCurrentAiScene:"), this.f1475h, iIntValue, " newResult:"), new Object[0]);
            this.f1475h = iIntValue;
            P5.G gN = ((SuperMoonModule) this.f1067a).getCameraManager().N();
            boolean z4 = this.f1475h == 35;
            P5.H h10 = gN.f6521a;
            if (h10.f6695j1 != z4) {
                h10.f6695j1 = z4;
                gN.c().ifPresent(new P5.A(gN, 3));
            }
            ((SuperMoonModule) this.f1067a).setCurrentAiScene(this.f1475h);
            ((SuperMoonModule) this.f1067a).resumePreviewInWorkThread();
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
        return 30;
    }

    @Override // B3.d
    @NonNull
    @JacocoForceIgnore
    public final String f() {
        return "AiMoon";
    }

    @Override // B3.d
    public final boolean g() {
        return true;
    }

    @Override // B3.d
    public final boolean h() {
        return false;
    }

    @Override // B3.l
    @NonNull
    public final CaptureResult.Key<Integer> t() {
        return d6.I.f20741P.a();
    }
}
