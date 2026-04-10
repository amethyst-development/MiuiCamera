package N5;

import A.S;
import android.graphics.Rect;
import com.android.camera.log.Log;
import com.android.camera.module.AmbilightModule;

/* JADX INFO: renamed from: N5.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C0953b extends M5.g {
    @Override // M5.g, L5.a
    public final void v2() {
        float fB = B(this.f5111j);
        AmbilightModule ambilightModule = (AmbilightModule) this.b.get();
        Log.d("AmbilightZoomManager", S.e(fB, "applyZoomRatio(): apply zoom ratio to device = "), new Object[0]);
        ambilightModule.getCameraManager().N().e0(fB);
        float f10 = 1.0f / fB;
        ambilightModule.setZoom(f10);
        if (f10 != 1.0f) {
            ambilightModule.updateTransform(0.5f, 0.5f, f10, 0.0f, 0.0f);
        }
        ambilightModule.setCropRegion(Ch.j.g(new Rect(0, 0, ambilightModule.getAmbilightWidth(), ambilightModule.getAmbilightHeight()), fB));
    }
}
