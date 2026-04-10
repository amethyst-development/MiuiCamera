package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class A implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6502a;
    public final /* synthetic */ G b;

    public /* synthetic */ A(G g2, int i10) {
        this.f6502a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        byte[] bArr;
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f6502a) {
            case 0:
                C0996g c0996gP = abstractC0984a.p();
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21412p4.b()) && (bArr = h10.f6576F3) != null) {
                    MiCameraCompat.instance().applyMiSmartScene(builderB, bArr);
                }
                break;
            case 1:
                g2.getClass();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null) {
                    MiCameraCompat.instance().applyCustomQualityEnable(builderB2, h11.f6743t0);
                    break;
                }
                break;
            case 2:
                g2.getClass();
                K.k0(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                g2.getClass();
                C0996g c0996gP2 = abstractC0984a.p();
                CaptureRequest.Builder builderB3 = abstractC0984a.B();
                H h12 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr3 = K.f6799a;
                if (builderB3 != null && c0996gP2 != null && c0996gP2.B0(d6.s.f21228F1.b())) {
                    boolean z4 = h12.f6695j1;
                    Log.d("CaptureRequestBuilder", A.O.b("applyAiMoonEffectEnable:", z4), new Object[0]);
                    MiCameraCompat.instance().applyAiMoonEffectEnable(builderB3, z4);
                }
                break;
        }
    }
}
