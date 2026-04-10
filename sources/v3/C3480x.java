package v3;

import P5.AbstractC0984a;
import com.android.camera.module.Camera2Module;
import com.android.camera.module.J;
import com.xiaomi.camera.rx.CameraSchedulers;
import dc.RunnableC2236a;
import java.lang.ref.WeakReference;

/* JADX INFO: renamed from: v3.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C3480x implements AbstractC0984a.k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final WeakReference<J> f29083a;

    public C3480x(Camera2Module camera2Module) {
        this.f29083a = new WeakReference<>(camera2Module);
    }

    @Override // P5.AbstractC0984a.k
    public final void a() {
        J j10 = this.f29083a.get();
        if (j10 == null) {
            return;
        }
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new RunnableC2236a(j10, 9));
    }

    @Override // P5.AbstractC0984a.k
    public final void b() {
        J j10 = this.f29083a.get();
        if (j10 == null || j10.getModuleState().isPaused()) {
            return;
        }
        Bg.l.u(CameraSchedulers.sMainThreadScheduler, new com.google.android.material.search.k(j10, 19));
    }
}
