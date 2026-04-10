package A;

import A3.C0742y;
import S3.g;
import com.android.camera.Camera;
import com.android.camera.features.mode.capture.CaptureModule;
import com.android.camera.log.Log;
import com.android.camera.module.VideoModule;
import f0.C2288A;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class I0 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f49a;

    /* JADX DEBUG: Marked for inline */
    /* JADX DEBUG: Method not inlined, still used in: [A3.Q0.f0(int):boolean, com.android.camera.Camera.n():void, com.android.camera.features.mode.capture.CaptureModule.setFrameAvailable(boolean):void, com.android.camera.module.VideoModule.onNewUriArrived(android.net.Uri, boolean, java.lang.String, boolean):void] */
    public /* synthetic */ I0(int i10) {
        this.f49a = i10;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f49a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                V3.n1.impl().ifPresent(new B(1));
                break;
            case 1:
                V3.e1.impl().ifPresent(new C0617r1(14));
                break;
            case 2:
                g.a.f8386a.d(Yc.a.class).ifPresent(new C0742y(19));
                break;
            case 3:
                CaptureModule.lambda$setFrameAvailable$2();
                break;
            case 4:
                VideoModule.lambda$onNewUriArrived$51();
                break;
            case 5:
                Log.d("CustomShutterAdapter", "showDeleteDialog onClick negative", new Object[0]);
                break;
            default:
                V3.c1.impl().ifPresent(new C2288A(6));
                break;
        }
    }
}
