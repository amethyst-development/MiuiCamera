package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1031y implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7565a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1031y(G g2, int i10) {
        this.f7565a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7565a) {
            case 0:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB == null || c0996gP == null) {
                    Log.d("CaptureRequestBuilder", " applyFaceAEStrategyFlag something is null", new Object[0]);
                } else if (C0998h.O1(c0996gP)) {
                    Log.d("CaptureRequestBuilder", "applyFaceAEStrategyFlag: " + h10.f6687h3, new Object[0]);
                    MiCameraCompat.instance().applyFaceAEStrategyFlag(builderB, h10.f6687h3);
                }
                break;
            case 1:
                K.F0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 2:
                g2.getClass();
                K.j(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                K.n(abstractC0984a.B(), g2.f6521a);
                break;
            case 4:
                g2.getClass();
                K.q(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP2 != null && c0996gP2.B0(d6.s.f21400n4.b())) {
                    MiCameraCompat.instance().applyRotationMatrix(builderB2, h11.f6754v3);
                }
                break;
        }
    }
}
