package Ab;

import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class c implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return CameraSchedulers.lambda$static$2(runnable);
    }
}
