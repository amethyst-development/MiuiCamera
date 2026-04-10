package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1021t implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7539a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1021t(G g2, int i10) {
        this.f7539a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7539a) {
            case 0:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && h10 != null && h10.f6705l2 != null) {
                    MiCameraCompat.instance().applyOnTripodModeStatus(builderB, h10.f6705l2);
                    break;
                }
                break;
            case 1:
                g2.getClass();
                K.i0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 2:
                g2.getClass();
                K.e(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                g2.getClass();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null) {
                    boolean z4 = h11.f6731q3;
                    Log.v("CaptureRequestBuilder", "applyIsZoomSpeedDown(): " + z4);
                    MiCameraCompat.instance().applyIsZoomSpeedDown(builderB2, z4);
                    break;
                }
                break;
            default:
                g2.getClass();
                if (C0998h.w1(abstractC0984a.p())) {
                    K.w(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                }
                break;
        }
    }
}
