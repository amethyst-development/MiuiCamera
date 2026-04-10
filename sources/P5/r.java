package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class r implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7526a;
    public final /* synthetic */ G b;

    public /* synthetic */ r(G g2, int i10) {
        this.f7526a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7526a) {
            case 0:
                g2.getClass();
                K.I(abstractC0984a.B(), g2.f6521a);
                break;
            case 1:
                g2.getClass();
                K.g(abstractC0984a.B(), g2.f6521a.f6708m0, abstractC0984a.p());
                break;
            case 2:
                g2.getClass();
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21459z2.b())) {
                    MiCameraCompat.instance().applyASDEnable(builderB, h10.f6730q2);
                }
                break;
            case 3:
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && C0998h.M1(c0996gP2)) {
                    byte b = h11.f6671e0;
                    Log.v("CaptureRequestBuilder", "applyTargetExposureMode(): " + ((int) b));
                    MiCameraCompat.instance().applyTargetExposureMode(builderB2, b);
                }
                break;
            default:
                g2.getClass();
                K.C(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
        }
    }
}
