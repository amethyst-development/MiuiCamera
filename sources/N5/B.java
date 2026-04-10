package N5;

import A3.s2;
import P5.C0996g;
import P5.C0998h;
import android.util.Range;
import com.android.camera.log.Log;
import com.android.camera.module.J;
import com.android.camera.module.SuperMoonModule;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class B extends M5.g {
    @Override // M5.g, a4.c
    public final void M() {
        WeakReference<J> weakReference = this.b;
        if (weakReference.get().getCameraManager().i0()) {
            weakReference.get().getUserEventMgr().updatePreferenceInWorkThread(79);
        }
    }

    @Override // M5.g
    public final Range<Float> T4() {
        C0996g capabilities = this.b.get().getCameraManager().getCapabilities();
        int i10 = this.f5106c;
        return new Range<>(Float.valueOf(com.android.camera.data.data.h.z(i10)), Float.valueOf(Math.min(com.android.camera.data.data.h.y(i10), C0998h.x(capabilities))));
    }

    @Override // M5.g, a4.c, L5.a
    public final void X(int i10) {
        Log.d("SuperMoonZoomManager", "onZoomingActionEnd(): ".concat(s2.u(i10)), new Object[0]);
    }

    @Override // M5.g, a4.c, L5.a
    public final boolean c0(float f10, int i10) {
        SuperMoonModule superMoonModule = (SuperMoonModule) this.b.get();
        if (superMoonModule.getZoomMapController() != null) {
            superMoonModule.getZoomMapController().e(f10);
        }
        return super.c0(f10, i10);
    }
}
