package A;

import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera.module.BaseModule;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;

/* JADX INFO: renamed from: A.l1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0588l1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f333a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ RunnableC0588l1(Camera camera, int i10) {
        this.f333a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f333a) {
            case 0:
                Camera camera = this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                if (camera.Si().f18266i instanceof BaseModule) {
                    ((BaseModule) camera.Si().f18266i).openForShotWithWinFocus();
                }
                break;
            default:
                Camera camera2 = this.b;
                boolean z4 = camera2.f12123s1;
                String str = camera2.f12097W0;
                if (z4) {
                    try {
                        camera2.unregisterReceiver(camera2.f12102Y1);
                    } catch (IllegalArgumentException e) {
                        Log.e(str, "unregister mReceiver: " + e.getMessage(), new Object[0]);
                    }
                    camera2.f12123s1 = false;
                }
                try {
                    camera2.unregisterReceiver(camera2.f12104Z1);
                } catch (Exception e2) {
                    Log.e(str, e2.getMessage(), new Object[0]);
                }
                F2.d(false);
                boolean z7 = C3593b.f29847h;
                C3593b.C0436b.f29857a.A0();
                break;
        }
    }
}
