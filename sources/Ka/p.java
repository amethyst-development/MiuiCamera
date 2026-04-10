package Ka;

import android.os.Handler;
import android.os.HandlerThread;
import com.android.camera.log.Log;
import w7.C3593b;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f4308a;
    public final /* synthetic */ r b;

    /* JADX DEBUG: Incorrect args count in method signature: ()V */
    public p(r rVar, boolean z4) {
        this.b = rVar;
        this.f4308a = z4;
    }

    @Override // java.lang.Runnable
    public final void run() {
        r rVar = this.b;
        if (rVar.f4317a.get() == null || rVar.f4317a.get().getCameraManager() == null || rVar.f4317a.get().getCameraManager().r() == null) {
            return;
        }
        if (!this.f4308a) {
            rVar.f4317a.get().getCameraManager().r().j1();
            return;
        }
        boolean z4 = C3593b.f29847h;
        C3593b.C0436b.f29857a.getClass();
        if (C3593b.x0()) {
            Log.d("LiveShotManager", "init2_5ImageReader E", new Object[0]);
            if (rVar.f4312B == null) {
                HandlerThread handlerThread = new HandlerThread("liveshot_2_5");
                rVar.f4312B = handlerThread;
                handlerThread.start();
                rVar.f4313C = new Handler(rVar.f4312B.getLooper());
                rVar.f4315E = new q(rVar);
                Log.d("LiveShotManager", "init2_5ImageReader X", new Object[0]);
            }
        }
        rVar.f4317a.get().getCameraManager().r().a1(rVar.f4323j, rVar.f4315E, rVar.f4313C);
    }
}
