package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1008m implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7472a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1008m(G g2, int i10) {
        this.f7472a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7472a) {
            case 0:
                g2.getClass();
                K.Q0(abstractC0984a.B(), g2.f6521a);
                break;
            case 1:
                g2.getClass();
                K.U(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 2:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21424s.b())) {
                    MiCameraCompat.instance().applyHDRMode(builderB, h10.x2);
                    break;
                }
                break;
            case 3:
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP2 != null && c0996gP2.B0(d6.s.f21424s.b())) {
                    MiCameraCompat.instance().applyHDRMode(builderB2, h11.x2);
                    break;
                }
                break;
            case 4:
                K.C0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                g2.getClass();
                K.J(abstractC0984a.B(), g2.f6521a);
                break;
        }
    }
}
