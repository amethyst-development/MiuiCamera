package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1010n implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7481a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1010n(G g2, int i10) {
        this.f7481a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7481a) {
            case 0:
                K.z0(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 1:
                g2.getClass();
                K.e0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 2:
                g2.getClass();
                K.Q(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                g2.getClass();
                K.D(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                g2.getClass();
                C0996g c0996gP = abstractC0984a.p();
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21330a3.b())) {
                    MiCameraCompat.instance().applyForceDisableLLS(builderB, h10.f6600M0 ? 1 : 0);
                }
                break;
        }
    }
}
