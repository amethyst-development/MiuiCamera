package P5;

import android.hardware.camera2.CaptureRequest;
import android.hardware.camera2.params.MeteringRectangle;
import com.android.camera.fragment.dual.FragmentZoomToggle;
import com.android.camera.log.Log;
import com.android.camera2.compat.MiCameraCompat;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class E implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f6517a;
    public final /* synthetic */ float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f6518c;

    public /* synthetic */ E(Object obj, float f10, int i10) {
        this.f6517a = i10;
        this.f6518c = obj;
        this.b = f10;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        float f10 = this.b;
        Object obj2 = this.f6518c;
        switch (this.f6517a) {
            case 0:
                G g2 = (G) obj2;
                g2.getClass();
                CaptureRequest.Builder builderB = ((AbstractC0984a) obj).B();
                if (builderB == null) {
                    Log.w("CameraConfigManager", "setTrackFocusZoomRatio(), request builder is null, skip", new Object[0]);
                } else {
                    H h10 = g2.f6521a;
                    if (h10.f6602M2 != f10) {
                        h10.f6602M2 = f10;
                        MeteringRectangle[] meteringRectangleArr = K.f6799a;
                        MiCameraCompat.instance().applyTrackFocusZoom(builderB, f10);
                    }
                }
                break;
            default:
                P4.c.b("click", false, ((FragmentZoomToggle) obj2).mCurrentMode, f10);
                break;
        }
    }
}
