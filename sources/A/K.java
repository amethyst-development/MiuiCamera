package A;

import P5.AbstractC0984a;
import P5.C0996g;
import P5.C1010n;
import S3.g;
import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.ActivityBase;
import com.android.camera.log.Log;
import com.android.camera.module.VideoModule;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;
import s3.C3308d;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f87a;
    public final /* synthetic */ boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f88c;

    public /* synthetic */ K(Object obj, boolean z4, int i10) {
        this.f87a = i10;
        this.f88c = obj;
        this.b = z4;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        boolean z4 = this.b;
        Object obj2 = this.f88c;
        switch (this.f87a) {
            case 0:
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                int i10 = ActivityBase.f11951V0;
                if (((ActivityBase) obj2).Zh() != 208) {
                    j10.getUserEventMgr().enableCameraControls(z4);
                }
                g.a.f8386a.d(V3.Z0.class).ifPresent(new C0620s(z4, 0));
                break;
            case 1:
                AbstractC0984a abstractC0984a = (AbstractC0984a) obj;
                P5.G g2 = (P5.G) obj2;
                g2.f6521a.f6570E2 = true ^ z4;
                CaptureRequest.Builder builderB = abstractC0984a.B();
                C0996g c0996gP = abstractC0984a.p();
                P5.H h10 = g2.f6521a;
                MeteringRectangle[] meteringRectangleArr = P5.K.f6799a;
                if (builderB != null && c0996gP != null && c0996gP.B0(d6.s.f21272O3.b())) {
                    MiCameraCompat.instance().applyTeleFallbackDisable(builderB, h10.f6570E2);
                }
                break;
            case 2:
                ((VideoModule) obj2).lambda$recheckAiAudioConfig$70(z4, (V3.B) obj);
                break;
            default:
                P5.G g10 = ((C3308d) obj2).f28170I;
                g10.getClass();
                Log.v("CameraConfigManager", "setHistogramStatsEnabled: " + z4);
                g10.f6521a.f6762x1 = z4;
                g10.c().ifPresent(new C1010n(g10, 1));
                break;
        }
    }
}
