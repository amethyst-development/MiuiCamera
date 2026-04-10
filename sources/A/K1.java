package A;

import com.android.camera.Camera;
import com.android.camera.log.Log;
import com.android.camera2.compat.theme.custom.mm.manually.BaseWorkspaceFragment;
import io.reactivex.functions.Consumer;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class K1 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f90a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ K1(Camera camera, int i10) {
        this.f90a = i10;
        this.b = camera;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws Exception {
        Camera camera = this.b;
        switch (this.f90a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                Log.e(camera.f12097W0, X.j((Throwable) obj, new StringBuilder("requestDismissKeyguard: ")), new Object[0]);
                break;
            default:
                BaseWorkspaceFragment.lambda$dismissLockScreen$16(camera, (Boolean) obj);
                break;
        }
    }
}
