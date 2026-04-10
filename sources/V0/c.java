package V0;

import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static h b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f8871a = new Object();

    @JacocoForceIgnore
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f8872a = new c();
    }

    public final h a() {
        h hVar;
        synchronized (this.f8871a) {
            try {
                if (b == null) {
                    Log.d("SnapRenderManager", "init snapshotRender", new Object[0]);
                    h hVar2 = new h();
                    Log.d("YuvProcessor", "YuvProcessor created " + hVar2, new Object[0]);
                    b = hVar2;
                }
                hVar = b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return hVar;
    }
}
