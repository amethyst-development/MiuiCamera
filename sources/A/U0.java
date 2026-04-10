package A;

import com.android.camera.Camera;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class U0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f170a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ U0(Camera camera, int i10) {
        this.f170a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f170a) {
            case 0:
                this.b.l1 = null;
                break;
            default:
                Camera camera = this.b;
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.Si().f18266i.getUserEventMgr().onPreviewLayoutChanged(com.android.camera.data.data.v.h(), 1);
                break;
        }
    }
}
