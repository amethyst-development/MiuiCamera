package A;

import androidx.view.Observer;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.R;
import com.android.camera.log.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class L implements Observer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f93a;
    public final /* synthetic */ ActivityBase b;

    public /* synthetic */ L(ActivityBase activityBase, int i10) {
        this.f93a = i10;
        this.b = activityBase;
    }

    @Override // androidx.view.Observer
    public final void onChanged(Object obj) {
        switch (this.f93a) {
            case 0:
                ActivityBase activityBase = this.b;
                int i10 = ActivityBase.f11951V0;
                activityBase.getClass();
                if (!((Boolean) obj).booleanValue() && !activityBase.f11991m) {
                    Log.w("ActivityBase", "Internal storage is running out of space", new Object[0]);
                    b4.c(activityBase, R.string.gne, false);
                    break;
                }
                break;
            default:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                Camera camera = (Camera) this.b;
                camera.getClass();
                camera.Kj(((Integer) obj).intValue(), true);
                break;
        }
    }
}
