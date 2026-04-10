package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: renamed from: P5.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1029x implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7563a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1029x(G g2, int i10) {
        this.f7563a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i10;
        G g2 = this.b;
        int i11 = this.f7563a;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        g2.getClass();
        switch (i11) {
            case 0:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null) {
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.f4() && c0996gP != null && c0996gP.B0(d6.s.f21261M2.b())) {
                        boolean z7 = h10.f6584H2;
                        Log.d("CaptureRequestBuilder", A.O.b("applyPresentationDisplay: ", z7), new Object[0]);
                        MiCameraCompat.instance().applyPresentationDisplay(builderB, z7);
                        break;
                    }
                }
                break;
            case 1:
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP2 != null && c0996gP2.B0(d6.s.f21273P.b()) && (i10 = h11.f6629T1) != -1) {
                    MiCameraCompat.instance().applyCinematicFlareId(builderB2, i10);
                }
                break;
            case 2:
                K.M0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                K.f0(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 4:
                CaptureRequest.Builder builderB3 = abstractC0984a.B();
                C0996g c0996gP3 = abstractC0984a.p();
                H h12 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr3 = K.f6799a;
                if (builderB3 != null && h12 != null && c0996gP3 != null && c0996gP3.B0(d6.s.x2.b())) {
                    MiCameraCompat.instance().applyThermalLevel(builderB3, h12.f6715n2);
                    break;
                }
                break;
            default:
                K.N0(abstractC0984a.B(), g2.f6521a);
                break;
        }
    }
}
