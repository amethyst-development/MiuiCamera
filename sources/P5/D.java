package P5;

import A.C0644w3;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class D implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6515a;
    public final /* synthetic */ G b;

    public /* synthetic */ D(G g2, int i10) {
        this.f6515a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f6515a) {
            case 0:
                g2.getClass();
                K.I0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 1:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null) {
                    int i10 = h10.f6595K2;
                    Log.d("CaptureRequestBuilder", C0644w3.i("applyExtendSceneMode: ", i10), new Object[0]);
                    d6.K.b(builderB, CaptureRequest.CONTROL_EXTENDED_SCENE_MODE, Integer.valueOf(i10), false);
                    break;
                }
                break;
            case 2:
                g2.getClass();
                K.N(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                g2.getClass();
                K.l(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
        }
    }
}
