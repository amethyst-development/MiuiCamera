package A;

import V3.InterfaceC1108z0;
import androidx.exifinterface.media.ExifInterface;
import ba.AbstractC1364a;
import com.android.camera.Camera;
import com.android.camera.features.mode.street.StreetModule;
import com.android.camera.fragment.softlight.FragmentColorTemp;
import com.google.android.exoplayer2.metadata.icy.IcyHeaders;
import com.google.android.exoplayer2.source.rtsp.SessionDescription;
import com.xiaomi.camera.mode.doc.ui.fragments.FragmentIDCard;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: renamed from: A.e2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0554e2 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f290a;
    public final /* synthetic */ int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f291c;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public /* synthetic */ C0554e2(int i10, String str) {
        this.f290a = 3;
        this.b = i10;
        this.f291c = str;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        switch (this.f290a) {
            case 0:
                Camera camera = (Camera) this.f291c;
                int i10 = this.b;
                com.android.camera.module.J j10 = (com.android.camera.module.J) obj;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                if (i10 == 1) {
                    N9.f.i(6, 0, 0, Integer.valueOf(Z.a.f().z()), Integer.valueOf(j10.getOperatingMode()));
                    ba.d dVarFb = camera.Fb();
                    synchronized (dVarFb) {
                        AbstractC1364a abstractC1364a = (AbstractC1364a) dVarFb.f11470a.get(ya.g.class);
                        if (abstractC1364a != null) {
                            if (!abstractC1364a.c()) {
                                abstractC1364a = null;
                            }
                            if (abstractC1364a != null) {
                                abstractC1364a.g();
                            }
                        }
                        break;
                    }
                }
                if (j10.getModuleIndex() == 225) {
                    ((StreetModule) j10).recordFirstFrameActualMillis();
                    return;
                }
                return;
            case 1:
                V3.c1 c1Var = (V3.c1) obj;
                String componentValue = ((b0.K) this.f291c).getComponentValue(this.b);
                c1Var.alertTopBarOperationTip("handle_camera_function", 0, SessionDescription.SUPPORTED_SDP_VERSION.equals(componentValue) ? O9.f.camera_handle_meter_frameaverage_tips : IcyHeaders.REQUEST_HEADER_ENABLE_METADATA_VALUE.equals(componentValue) ? O9.f.camera_handle_meter_centerweighted_tips : ExifInterface.GPS_MEASUREMENT_2D.equals(componentValue) ? O9.f.camera_handle_meter_spotmetering_tips : -1);
                return;
            case 2:
                ((InterfaceC1108z0) obj).ub(this.b, ((FragmentIDCard) this.f291c).getString(Sa.h.pref_document_mode));
                return;
            case 3:
                ((V3.B) obj).B1(this.b, (String) this.f291c);
                return;
            default:
                ((X3.f) obj).tf(((FragmentColorTemp) this.f291c).getString(this.b));
                return;
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public /* synthetic */ C0554e2(Object obj, int i10, int i11) {
        this.f290a = i11;
        this.f291c = obj;
        this.b = i10;
    }
}
