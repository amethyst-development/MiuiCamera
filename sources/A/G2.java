package A;

import com.android.camera.log.Log;
import com.android.camera.log.LogK;
import java.lang.ref.WeakReference;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class G2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<com.android.camera.module.K> f41a;

    public G2(com.android.camera.module.K k10) {
        this.f41a = new WeakReference<>(k10);
    }

    public final void a(int i10, int i11) {
        Locale locale = Locale.ENGLISH;
        LogK.e("CameraDeviceCallbackImpl", "onCameraAbnormal: cameraId=" + i10 + " error=" + i11);
        com.android.camera.module.K k10 = this.f41a.get();
        if (k10 == null) {
            Log.d("CameraDeviceCallbackImpl", "mActivity has been collected.", new Object[0]);
            return;
        }
        com.android.camera.module.J jX0 = k10.x0();
        if (jX0 != null) {
            jX0.onCameraAbnormal(i10, i11);
        }
    }
}
