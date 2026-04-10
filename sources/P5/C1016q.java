package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.q, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1016q implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7494a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1016q(G g2, int i10) {
        this.f7494a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        int i10 = this.f7494a;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        g2.getClass();
        switch (i10) {
            case 0:
                K.i(abstractC0984a.B(), 1, g2.f6521a);
                break;
            case 1:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21293T.b())) {
                    MiCameraCompat.instance().applyVideoBokehColorRetentionBack(builderB, h10.f6580G2);
                }
                break;
            case 2:
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP2 != null && c0996gP2.B0(d6.s.m4.b())) {
                    MiCameraCompat.instance().applyLongExposureMode(builderB2, h11.f6750u3);
                }
                break;
            case 3:
                CaptureRequest.Builder builderB3 = abstractC0984a.B();
                C0996g c0996gP3 = abstractC0984a.p();
                H h12 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr3 = K.f6799a;
                if (builderB3 != null && c0996gP3 != null && c0996gP3.B0(d6.s.f21389l4.b())) {
                    MiCameraCompat.instance().applyLongExposureType(builderB3, h12.f6745t3);
                }
                break;
            default:
                K.X(abstractC0984a.B(), g2.f6521a);
                break;
        }
    }
}
