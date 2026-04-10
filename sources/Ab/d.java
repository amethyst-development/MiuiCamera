package Ab;

import com.xiaomi.camera.rx.CameraSchedulers;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class d implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return CameraSchedulers.lambda$static$3(runnable);
    }
}
