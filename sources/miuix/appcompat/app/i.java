package miuix.appcompat.app;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import androidx.arch.core.executor.DefaultTaskExecutor;

/* JADX INFO: loaded from: classes6.dex */
public final class i extends DefaultTaskExecutor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    public volatile Handler f24692a;
    public final Object b = new Object();

    @Override // androidx.arch.core.executor.DefaultTaskExecutor, androidx.arch.core.executor.TaskExecutor
    public final boolean isMainThread() {
        return true;
    }

    @Override // androidx.arch.core.executor.DefaultTaskExecutor, androidx.arch.core.executor.TaskExecutor
    public final void postToMainThread(Runnable runnable) {
        if (this.f24692a == null) {
            synchronized (this.b) {
                try {
                    if (this.f24692a == null) {
                        this.f24692a = Handler.createAsync(Looper.myLooper());
                    }
                } finally {
                }
            }
        }
        this.f24692a.post(runnable);
    }
}
