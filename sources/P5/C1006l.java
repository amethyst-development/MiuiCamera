package P5;

import A.C0644w3;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import defpackage.EnumC0466;
import java.util.function.Consumer;
import w7.C3593b;

/* JADX INFO: renamed from: P5.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1006l implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7470a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1006l(G g2, int i10) {
        this.f7470a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7470a) {
            case 0:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null) {
                    byte b = h10.f6736r3;
                    Log.d("CaptureRequestBuilder", C0644w3.i(" applyCarPanningCaptureAlgoEnable  = ", b), new Object[0]);
                    d6.K.d(builderB, d6.s.f21384k4, Byte.valueOf(b));
                    break;
                }
                break;
            case 1:
                Log.d("CameraConfigManager", "isMotionDetectionEnable  changed: " + g2.f6521a.f6652Z2, new Object[0]);
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 == null || c0996gP == null || h11 == null) {
                    Log.d("CaptureRequestBuilder", " applyMotionDetectionEnable something is null", new Object[0]);
                } else if (c0996gP.B0(d6.s.f21432t3.b())) {
                    boolean z4 = C3593b.f29847h;
                    if (C3593b.C0436b.f29857a.e.u0() == EnumC0466.f30813g.f30815a) {
                        Log.d("CaptureRequestBuilder", "applyMotionDetectionEnable   enable: " + h11.f6652Z2, new Object[0]);
                        MiCameraCompat.instance().applyMotionDetectionEnable(builderB2, h11.f6652Z2);
                    }
                }
                break;
            case 2:
                K.d(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 3:
                K.L(abstractC0984a.B(), g2.f6521a);
                break;
            case 4:
                g2.getClass();
                K.y0(1, abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                CaptureRequest.Builder builderB3 = abstractC0984a.B();
                H h12 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr3 = K.f6799a;
                if (builderB3 != null) {
                    d6.K.b(builderB3, CaptureRequest.JPEG_GPS_LOCATION, h12.f6653a, false);
                    break;
                }
                break;
        }
    }
}
