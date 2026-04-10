package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1014p implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7492a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1014p(G g2, int i10) {
        this.f7492a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7492a) {
            case 0:
                g2.getClass();
                K.V(abstractC0984a.B(), g2.f6521a);
                break;
            case 1:
                if (C0998h.B2(abstractC0984a.p())) {
                    C0996g c0996gP = abstractC0984a.p();
                    CaptureRequest.Builder builderB = abstractC0984a.B();
                    H h10 = g2.f6521a;
                    MeteringRectangle[] meteringRectangleArr = K.f6799a;
                    if (builderB != null && h10 != null && c0996gP != null && c0996gP.B0(d6.s.f21225E3.b())) {
                        boolean z4 = h10.f6678f3;
                        Log.d("CaptureRequestBuilder", A.O.b("applyFakeSatEnable: ", z4), new Object[0]);
                        MiCameraCompat.instance().applyFakeSatEnable(builderB, z4 ? 1 : 0);
                        break;
                    }
                }
                break;
            case 2:
                K.O0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                g2.getClass();
                K.h(abstractC0984a.B(), g2.f6521a.f6694j0);
                K.c(abstractC0984a.B(), g2.f6521a);
                K.b(abstractC0984a.B(), g2.f6521a);
                break;
            default:
                g2.getClass();
                K.T(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
        }
    }
}
