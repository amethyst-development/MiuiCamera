package Xb;

import android.os.Handler;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class k implements Executor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10126a;
    public final /* synthetic */ Handler b;

    public /* synthetic */ k(int i10, Handler handler) {
        this.f10126a = i10;
        this.b = handler;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.f10126a) {
            case 0:
                this.b.post(runnable);
                break;
            default:
                this.b.post(runnable);
                break;
        }
    }
}
