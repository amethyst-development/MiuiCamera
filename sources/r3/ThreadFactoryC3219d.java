package r3;

import com.android.camera.log.FileLogger;
import java.util.concurrent.ThreadFactory;

/* JADX INFO: renamed from: r3.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ThreadFactoryC3219d implements ThreadFactory {
    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        return FileLogger.lambda$static$0(runnable);
    }
}
