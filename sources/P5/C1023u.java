package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: renamed from: P5.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class C1023u implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f7541a;
    public final /* synthetic */ G b;

    public /* synthetic */ C1023u(G g2, int i10) {
        this.f7541a = i10;
        this.b = g2;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        G g2 = this.b;
        AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
        switch (this.f7541a) {
            case 0:
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = K.f6799a;
                if (builderB != null && C0998h.L1(c0996gP)) {
                    MiCameraCompat.instance().applyEdgeWideLDC(builderB, h10.f6558C0);
                }
                g2.b.a(d6.s.f21358g1, Byte.valueOf(g2.f6521a.f6558C0 ? (byte) 1 : (byte) 0));
                break;
            case 1:
                g2.getClass();
                K.p(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            case 2:
                g2.getClass();
                CaptureRequest.Builder builderB2 = abstractC0984a.B();
                C0996g c0996gP2 = abstractC0984a.p();
                H h11 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr2 = K.f6799a;
                if (builderB2 != null && c0996gP2 != null && c0996gP2.B0(d6.s.f21298U.b())) {
                    MiCameraCompat.instance().applyVideoBokehColorRetentionFront(builderB2, h11.f6575F2);
                }
                break;
            case 3:
                g2.getClass();
                K.l0(abstractC0984a.p(), g2.f6521a, abstractC0984a.B());
                break;
            default:
                CaptureRequest.Builder builderB3 = abstractC0984a.B();
                C0996g c0996gP3 = abstractC0984a.p();
                H h12 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr3 = K.f6799a;
                if (builderB3 != null && c0996gP3 != null && c0996gP3.B0(d6.s.f21383k3.b())) {
                    long j10 = h12.f6587I2;
                    Log.d("CaptureRequestBuilder", V1.A.c(j10, "applySunriseTimestamp: "), new Object[0]);
                    MiCameraCompat.instance().applySunriseTimestamp(builderB3, j10);
                }
                break;
        }
    }
}
