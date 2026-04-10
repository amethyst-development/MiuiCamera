package Fc;

import Fc.m;
import com.android.camera.jacoco.JacocoForceIgnore;
import com.android.camera.log.Log;
import com.xiaomi.recordmediaprocess.MediaEffectCamera;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes6.dex */
public final class j extends MediaEffectCamera {
    public boolean b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2855a = "MediaEffectCameraSingleton@" + hashCode();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final AtomicInteger f2856c = new AtomicInteger(0);

    @JacocoForceIgnore
    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final j f2857a = new j();
    }

    public final synchronized void a(int i10, int i11, int i12, int i13, m.a aVar) {
        Log.d(this.f2855a, "ConstructMediaEffectCamera isConstructed: " + this.b, new Object[0]);
        if (!this.b) {
            this.b = true;
            ConstructMediaEffectCamera(i10, i11, i12, i13, aVar);
        }
    }

    public final synchronized void b() {
        Log.d(this.f2855a, "DestructMediaEffectCamera isConstructed: " + this.b, new Object[0]);
        if (this.b) {
            this.b = false;
            DestructMediaEffectCamera();
        }
    }

    public final synchronized void c() {
        int iDecrementAndGet = this.f2856c.decrementAndGet();
        Log.d(this.f2855a, "release heldLibObj: " + iDecrementAndGet, new Object[0]);
        if (iDecrementAndGet <= 0) {
            b();
        }
    }
}
