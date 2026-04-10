package A;

import com.android.camera.Camera;
import com.android.camera.log.Log;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: A.o1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class RunnableC0603o1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f357a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ RunnableC0603o1(Camera camera, int i10) {
        this.f357a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Camera camera = this.b;
        switch (this.f357a) {
            case 0:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                camera.Dj();
                break;
            default:
                String str = camera.f12097W0;
                Log.v(str, "[WTP]initShortcut: E");
                M3.a(camera.getApplicationContext());
                P9.c.b().getClass();
                System.currentTimeMillis();
                Log.v(str, "[WTP]initShortcut: X");
                break;
        }
    }
}
