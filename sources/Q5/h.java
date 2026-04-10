package Q5;

import P5.a1;
import Q5.a;
import android.hardware.camera2.CaptureRequest;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.android.camera2.compat.MiCameraCompatBaseImpl;
import d6.K;

/* JADX INFO: loaded from: classes2.dex */
public final class h extends d {
    @Override // Q5.d, Q5.a
    public final void H(a.c cVar) {
        super.H(cVar);
        Log.d(this.f7441a, "enable ZSL for algo " + this.f8008J, new Object[0]);
        K.b(cVar.f8010a, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        Log.i(this.f7441a, "HHT algo in applyAlgoParameter", new Object[0]);
        MiCameraCompatBaseImpl miCameraCompatBaseImplInstance = MiCameraCompat.instance();
        a1 a1Var = this.f8000B;
        miCameraCompatBaseImplInstance.applySwMfnrEnable(builder, a1Var.f6992g.f7024k);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyHHT(builder, true);
    }
}
