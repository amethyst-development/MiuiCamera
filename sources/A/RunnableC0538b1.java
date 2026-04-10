package A;

import android.view.Surface;
import com.android.camera.Camera;
import com.android.camera.ui.C1576g;
import java.util.concurrent.atomic.AtomicBoolean;
import w7.C3593b;

/* JADX INFO: renamed from: A.b1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0538b1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f259a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ RunnableC0538b1(Camera camera, int i10) {
        this.f259a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.b;
        switch (this.f259a) {
            case 0:
                camera.Vj(camera.f12120p1);
                break;
            case 1:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.getClass();
                N9.f fVarC = N9.f.c();
                Surface surface = camera.f11983g0.getHolder().getSurface();
                fVarC.getClass();
                N9.f.h(surface);
                break;
            case 2:
                AtomicBoolean atomicBoolean2 = Camera.f12073b2;
                camera.getClass();
                com.android.camera.data.data.o.t0(false);
                com.android.camera.data.data.o.u0(false);
                N3.d.n(camera, 101);
                break;
            default:
                AtomicBoolean atomicBoolean3 = Camera.f12073b2;
                C1576g c1576g = camera.f11982f0;
                if (c1576g != null && c1576g.isAttachedToWindow() && c1576g.getHolder().getSurface().isValid()) {
                    boolean z4 = C3593b.f29847h;
                    C3593b.C0436b.f29857a.e.getClass();
                    camera.f11982f0.setDesiredHdrHeadroom(8.0f);
                    break;
                }
                break;
        }
    }
}
