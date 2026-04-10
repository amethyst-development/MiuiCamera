package A;

import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class S0 implements Consumer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f148a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ S0(Camera camera, int i10) {
        this.f148a = i10;
        this.b = camera;
    }

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        Camera camera = this.b;
        switch (this.f148a) {
            case 0:
                ((V3.O0) obj).Y(camera.f12109d1);
                break;
            default:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Fragment fragmentFindFragmentByTag = camera.getSupportFragmentManager().findFragmentByTag((String) obj);
                if (fragmentFindFragmentByTag != null && DialogFragment.class.isAssignableFrom(fragmentFindFragmentByTag.getClass())) {
                    ((DialogFragment) fragmentFindFragmentByTag).dismissAllowingStateLoss();
                    break;
                }
                break;
        }
    }
}
