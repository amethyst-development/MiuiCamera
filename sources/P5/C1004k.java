package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1004k implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7460a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1004k(G g2, int i10) {
        this.f7460a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7460a) {
            case 0:
                g2.getClass();
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null) {
                    boolean z4 = h10.f6726p3;
                    Log.v("CaptureRequestBuilder", "applyIsZoomSpeedUp(): " + z4);
                    MiCameraCompat.instance().applyIsZoomSpeedUp(builderB, z4);
                    break;
                }
                break;
            case 1:
                g2.getClass();
                C0996g c0996gP = abstractC0984a.p();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP != null && c0996gP.B0(d6.s.f21460z3.b())) {
                    MiCameraCompat.instance().applyFacePoseEnable(builderB2, h11.f6710m2);
                }
                break;
            case 2:
                CaptureRequest.Builder builderB3 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h12 = g2.f6521a;
                if (builderB3 != null) {
                    K.A0(c0996gP2, h12, builderB3);
                } else {
                    MeteringRectangle[] meteringRectangleArr3 = K.f6799a;
                }
                break;
            case 3:
                K.r(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 4:
                g2.getClass();
                K.o0(abstractC0984a.B(), g2.f6521a);
                break;
            default:
                C0996g c0996gP3 = abstractC0984a.p();
                CaptureRequest.Builder builderB4 = abstractC0984a.B();
                H h13 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr4 = K.f6799a;
                if (builderB4 != null && h13 != null && C0998h.J2(c0996gP3)) {
                    MiCameraCompat.instance().applySdsrMode(builderB4, h13.f6644X1);
                    break;
                }
                break;
        }
    }
}
