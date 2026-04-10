package Q5;

import P5.G0;
import P5.H;
import P5.K;
import P5.Z;
import P5.a1;
import Q5.a;
import Xb.E;
import android.hardware.camera2.CaptureRequest;
import android.view.Surface;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import com.xiaomi.camera.imagecodec.ImagePool;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class f extends d {

    public class a extends a.b {
        @Override // Q5.a.b
        public final void a() {
            ImagePool.getInstance().trimPoolBuffer();
            ImagePool.getHalPoolInstance().trimPoolBuffer();
        }
    }

    @Override // Q5.d, Q5.a
    public final boolean A() {
        Log.i(this.f7441a, "doAnchorFrame: false", new Object[0]);
        return false;
    }

    @Override // Q5.d, Q5.a
    public final a.b D() {
        return new a();
    }

    @Override // Q5.d, Q5.a
    public final a.d E() {
        a.d dVar = new a.d();
        ArrayList arrayList = new ArrayList();
        dVar.f8012a = arrayList;
        Z z4 = this.b;
        Surface surface = z4.f6868D.f6535n;
        if (surface != null) {
            arrayList.add(surface);
        }
        G0 g02 = z4.f6868D;
        Surface surfaceN = g02.n(32);
        if (surfaceN == null) {
            throw new RuntimeException("main raw surface is null");
        }
        String str = this.f7441a;
        Log.i(str, "add surface main raw " + surfaceN + " size: " + E.d(surfaceN), new Object[0]);
        arrayList.add(surfaceN);
        Surface surfaceN2 = g02.n(33);
        if (surfaceN2 == null) {
            throw new RuntimeException("sub raw surface is null");
        }
        Log.i(str, "add surface sub raw " + surfaceN2 + " size: " + E.d(surfaceN2), new Object[0]);
        arrayList.add(surfaceN2);
        return dVar;
    }

    @Override // Q5.d, Q5.a
    public final void H(a.c cVar) {
        H h10 = this.b.f6871F.f6521a;
        this.f7486u = h10.f6688i;
        K.i(cVar.f8010a, 3, h10);
    }

    @Override // Q5.d, Q5.a
    public final void I() {
        super.I();
        Z z4 = this.b;
        this.f8001C = z4.e2(z4.f6871F.f6521a.c());
        this.f8002D = z4.f2(z4.f6871F.f6521a.c());
    }

    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        CaptureRequest.Key key = CaptureRequest.CONTROL_AE_EXPOSURE_COMPENSATION;
        a1 a1Var = this.f8000B;
        d6.K.b(builder, key, Integer.valueOf(a1Var.f6992g.f7004K.b[i10]), false);
        MiCameraCompat.instance().applyMultiFrameIndex(builder, i10 + 1);
        MiCameraCompat.instance().applyMultiFrameCount(builder, a1Var.f6992g.f7018c);
        MiCameraCompat.instance().applyMultiFrameInputNum(builder, a1Var.f6992g.d);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
        MiCameraCompat.instance().applyHDR(builder, false);
        MiCameraCompat.instance().applySuperResolution(builder, false);
        K.x0(this.b.f6870E, builder, true);
    }
}
