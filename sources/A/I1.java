package A;

import com.android.camera.Camera;
import com.android.camera.log.LogU;
import java.util.concurrent.atomic.AtomicBoolean;
import n9.C3012E;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f50a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ I1(Camera camera, int i10) {
        this.f50a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.b;
        switch (this.f50a) {
            case 0:
                LogU.i(camera.f12097W0, "onClick PermissionNotAskDialog cancel");
                camera.finish();
                break;
            default:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                C3012E.f26691a.r();
                camera.f12015y0.post(new R0(camera, 1));
                break;
        }
    }
}
