package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1019s implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7529a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1019s(G g2, int i10) {
        this.f7529a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7529a) {
            case 0:
                K.E0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 1:
                g2.getClass();
                K.E(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 2:
                g2.getClass();
                K.t(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                g2.getClass();
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && h10 != null) {
                    MiCameraCompat.instance().applyIsZooming(builderB, h10.f6696j2);
                    break;
                }
                break;
            case 4:
                g2.getClass();
                K.b(abstractC0984a.B(), g2.f6521a);
                break;
            default:
                g2.getClass();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && h11 != null) {
                    MiCameraCompat.instance().applyHasWindowFocus(builderB2, h11.f6701k2);
                    break;
                }
                break;
        }
    }
}
