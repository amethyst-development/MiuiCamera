package Q5;

import A.O;
import P5.Z;
import P5.a1;
import Q5.a;
import android.hardware.camera2.CaptureRequest;
import android.media.ImageReader;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import d6.K;
import d6.s;

/* JADX INFO: loaded from: classes2.dex */
public final class k extends d {
    @Override // Q5.d, Q5.a
    public final a.d E() {
        a.d dVarJ = J();
        if (this.f7450m) {
            Z z4 = this.b;
            ImageReader imageReader = z4.f6868D.f6527f;
            String str = this.f7441a;
            Log.d(str, "add preview callback " + z4.f6873H, new Object[0]);
            if ((z4.f6873H & 16) != 0 && imageReader != null) {
                Log.d(str, "add preview target", new Object[0]);
                dVarJ.f8012a.add(imageReader.getSurface());
            }
        }
        return dVarJ;
    }

    @Override // Q5.d, Q5.a
    public final void H(a.c cVar) {
        super.H(cVar);
        Log.d(this.f7441a, "enable ZSL for pureview algo ", new Object[0]);
        K.b(cVar.f8010a, CaptureRequest.CONTROL_ENABLE_ZSL, Boolean.TRUE, false);
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        int i11 = this.b.f6871F.f6521a.Y2;
        if (2 == i11) {
            K.e(builder, s.f21376j2, -1L);
        }
        StringBuilder sb2 = new StringBuilder("applyPureViewParameter mSequenceNum:");
        a1 a1Var = this.f8000B;
        Log.d(this.f7441a, O.c(sb2, a1Var.f6992g.f7018c, i11, " capture type:"), new Object[0]);
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyPureViewEnabled(builder, true);
        MiCameraCompat.instance().applySwMfnrEnable(builder, false);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applySuperResolution(builder, false);
        K.d(builder, s.f21417q3, Integer.valueOf(i11));
    }
}
