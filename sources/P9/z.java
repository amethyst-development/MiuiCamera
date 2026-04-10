package P9;

import com.android.camera.log.LogK;
import com.xiaomi.engine.TaskSession;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public final class z implements TaskSession.FrameCallback {
    @Override // com.xiaomi.engine.TaskSession.FrameCallback
    public final void onFrameProcessed(int i10, String str, Object obj) {
        Locale locale = Locale.ENGLISH;
        LogK.i("SingleCameraProcessor", "onFrameProcessed: [" + i10 + "]:{" + str + "}");
    }
}
