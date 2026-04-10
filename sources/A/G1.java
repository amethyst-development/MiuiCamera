package A;

import P5.C0998h;
import a6.C1164c;
import com.android.camera.ActivityBase;
import com.android.camera.Camera;
import com.android.camera.log.Log;
import i6.C2760a;
import j6.C2797b;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class G1 implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40a;
    public final /* synthetic */ Camera b;

    public /* synthetic */ G1(Camera camera, int i10) {
        this.f40a = i10;
        this.b = camera;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean zBooleanValue;
        Camera camera = this.b;
        switch (this.f40a) {
            case 0:
                camera.finish();
                break;
            default:
                AtomicBoolean atomicBoolean = Camera.f12073b2;
                boolean zM = Ti.b.m(camera, camera.getPackageName());
                ActivityBase.c cVar = camera.f12015y0;
                if (!zM) {
                    boolean z4 = C1164c.f10706a;
                    if (!Ra.a.c(C0998h.t(F3.f.T().P()).floatValue() < 3.001f ? "/mnt/vendor/persist/camera/" : "/data/vendor/camera/", "Test.txt", "test".getBytes(StandardCharsets.UTF_8))) {
                        Log.e("MIVILutSaver", "Failed to write test data to persist dir", new Object[0]);
                        cVar.sendEmptyMessage(13);
                    }
                }
                if (!C2797b.f22979W) {
                    try {
                        zBooleanValue = ((Boolean) Class.forName("com.miui.cameraopt.CameraOptManager", false, C2760a.class.getClassLoader()).getDeclaredMethod("yqLgqUqPBVGfYvYhJ", null).invoke(null, null)).booleanValue();
                    } catch (Exception unused) {
                        android.util.Log.v("StUiFDJtRutfXZbX", "CAMERA_OPT_CLASSNAME do not support.");
                        zBooleanValue = true;
                    }
                    if (!zBooleanValue) {
                        cVar.sendEmptyMessage(11);
                    }
                }
                break;
        }
    }
}
