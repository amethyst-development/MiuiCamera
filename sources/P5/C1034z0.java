package P5;

import P5.AbstractC0984a;
import android.media.Image;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: P5.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1034z0 extends AbstractC1001i0<byte[]> {
    @Override // P5.AbstractC1001i0
    public final String f() {
        return "MiCamera2ShotPreview";
    }

    @Override // P5.AbstractC1001i0
    @JacocoForceIgnore
    public final void j(Image image, int i10) {
    }

    @Override // P5.AbstractC1001i0
    public final void k() {
    }

    @Override // P5.AbstractC1001i0
    public final void m() {
        AbstractC0984a.i iVar = this.f7444g;
        if (iVar != null) {
            iVar.onCaptureShutter(new W0(true, false, false, false, null));
        } else {
            Log.w(this.f7441a, "startSessionCapture: null picture callback", new Object[0]);
        }
        this.b.z2(this, true);
    }
}
