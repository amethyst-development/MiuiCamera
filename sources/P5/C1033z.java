package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1033z implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7573a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1033z(G g2, int i10) {
        this.f7573a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        int i10 = this.f7573a;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        g2.getClass();
        switch (i10) {
            case 0:
                K.k(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 1:
                K.o(abstractC0984a.B(), g2.f6521a);
                break;
            case 2:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && C0998h.v1(c0996gP)) {
                    MiCameraCompat.instance().applyHDRCheckerEnable(builderB, h10.f6608O0);
                    break;
                }
                break;
            case 3:
                K.H0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 4:
                C0996g c0996gP2 = abstractC0984a.p();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP2 != null && c0996gP2.B0(d6.s.f21247J1.b())) {
                    boolean z4 = h11.f6700k1;
                    Log.d("CaptureRequestBuilder", A.O.b("applySuperMoonEnable:", z4), new Object[0]);
                    MiCameraCompat.instance().applySuperMoonEnable(builderB2, z4);
                }
                break;
            default:
                K.B(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
        }
    }
}
