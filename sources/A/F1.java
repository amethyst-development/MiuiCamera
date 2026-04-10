package A;

import V3.InterfaceC1064d;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.ui.suspendshutter.V9SuspendShutterButton;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class F1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f30a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ F1(Camera camera, int i10) {
        this.f30a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.b;
        switch (this.f30a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                N3.d.n(camera, 101);
                break;
            default:
                AtomicBoolean atomicBoolean2 = Camera.f12073b2;
                ViewStub viewStub = (ViewStub) camera.findViewById(R.id.smart_ctrl_stub);
                if (viewStub != null) {
                    FrameLayout frameLayout = (FrameLayout) viewStub.inflate();
                    camera.f12109d1 = (V9SuspendShutterButton) frameLayout.findViewById(R.id.v9_smart_shutter_button);
                    camera.f12110e1 = (ProgressBar) frameLayout.findViewById(R.id.v9_post_processing);
                } else {
                    camera.f12109d1 = (V9SuspendShutterButton) camera.findViewById(R.id.v9_smart_shutter_button);
                    camera.f12110e1 = (ProgressBar) camera.findViewById(R.id.v9_post_processing);
                }
                if (camera.f12109d1 != null) {
                    InterfaceC1064d.impl().ifPresent(new Q0(camera, com.android.camera.data.data.o.i0(camera.Zh()) && !camera.f12006t0, 0));
                    V3.O0.impl().ifPresent(new S0(camera, 0));
                    V3.D0.impl().ifPresent(new T0(camera, 0));
                    if (!camera.f12006t0) {
                        camera.f12109d1.setEnableControls(true);
                    }
                }
                break;
        }
    }
}
