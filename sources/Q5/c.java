package Q5;

import android.hardware.camera2.CaptureRequest;
import com.android.camera2.compat.MiCameraCompat;

/* JADX INFO: loaded from: classes2.dex */
public final class c extends d {
    @Override // Q5.a
    public final void x(CaptureRequest.Builder builder, int i10) {
        MiCameraCompat.instance().applySwMfnrEnable(builder, this.f8000B.f6992g.f7024k);
        MiCameraCompat.instance().applyMfnrEnable(builder, false);
    }
}
