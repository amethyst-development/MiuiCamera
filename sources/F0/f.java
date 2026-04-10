package F0;

import A3.G0;
import Bg.l;
import F0.g;
import androidx.annotation.NonNull;
import androidx.view.Lifecycle;
import androidx.view.LifecycleOwner;
import com.android.camera.foregroundinfo.ForegroundInfoListener;
import com.android.camera.foregroundinfo.IForegroundInfoCamera;
import com.xiaomi.camera.rx.CameraSchedulers;
import miui.process.ForegroundInfo;

/* JADX INFO: loaded from: classes.dex */
public final class f implements IForegroundInfoCamera {
    @Override // com.android.camera.foregroundinfo.IForegroundInfoCamera
    public final void onForegroundInfoChanged(ForegroundInfo foregroundInfo) {
        if (Q1.e.c().d() && "com.miui.fliphome".equals(foregroundInfo.mForegroundPackageName)) {
            l.v(CameraSchedulers.sMainThreadScheduler, new G0(1), 500L);
        }
    }

    @Override // androidx.view.LifecycleEventObserver
    public final void onStateChanged(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        int i10 = g.a.f2533a[event.ordinal()];
        if (i10 == 1) {
            ForegroundInfoListener.u0().getClass();
            ForegroundInfoListener.f13262c.add(this);
        } else {
            if (i10 != 2) {
                return;
            }
            ForegroundInfoListener.u0().getClass();
            ForegroundInfoListener.f13262c.remove(this);
        }
    }
}
