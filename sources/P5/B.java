package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class B implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6503a;
    public final /* synthetic */ G b;

    public /* synthetic */ B(G g2, int i10) {
        this.f6503a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f6503a) {
            case 0:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null) {
                    MiCameraCompat.instance().applyStreetShoot(builderB, h10.f6568E0);
                    break;
                }
                break;
            case 1:
                g2.getClass();
                C0996g c0996gP = abstractC0984a.p();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP != null && c0996gP.B0(d6.s.f21233G1.b())) {
                    MiCameraCompat.instance().applyAiAIIEPreviewEnable(builderB2, h11.l1);
                }
                break;
            case 2:
                g2.getClass();
                K.c0(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                K.G0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                g2.b.a(d6.s.f21363h1, Byte.valueOf(g2.f6521a.f6553B0 ? (byte) 1 : (byte) 0));
                break;
        }
    }
}
