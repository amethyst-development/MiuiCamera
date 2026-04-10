package A;

import android.view.Surface;
import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: A.v1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0637v1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f412a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ RunnableC0637v1(Camera camera, int i10) {
        this.f412a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.b;
        switch (this.f412a) {
            case 0:
                camera.Vj(camera.f12120p1);
                break;
            default:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                N9.f fVarC = N9.f.c();
                Surface surface = camera.f11982f0.getHolder().getSurface();
                fVarC.getClass();
                N9.f.h(surface);
                break;
        }
    }
}
