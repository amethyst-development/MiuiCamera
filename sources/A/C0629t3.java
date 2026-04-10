package A;

import androidx.annotation.MainThread;
import com.android.camera.jacoco.JacocoIgnore;
import com.android.camera.log.DumpTrace;
import com.android.camera.log.Log;

/* JADX INFO: renamed from: A.t3, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0629t3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f405a;
    public volatile int b;

    /* JADX INFO: renamed from: A.t3$a */
    public interface a {
        void a(int i10);

        void b(int i10);
    }

    public final boolean a() {
        return this.b == 1;
    }

    @JacocoIgnore(ignore = false, key = "isSupportSuperResolution", type = 0)
    public final boolean b() {
        return this.b == 2;
    }

    public final boolean c() {
        return this.b == 0 || this.b == 2;
    }

    @MainThread
    public final synchronized void d() {
        Log.d("MutexModeManager", "resetMutexMode, caller: " + DumpTrace.getCallers(3), new Object[0]);
        f(this.b, 0);
    }

    @MainThread
    public final synchronized void e(int i10) {
        Log.d("MutexModeManager", "setMutexMode " + i10 + ", caller: " + DumpTrace.getCallers(3), new Object[0]);
        f(this.b, i10);
    }

    public final synchronized void f(int i10, int i11) {
        Log.d("MutexModeManager", "switchMutexMode from " + i10 + " to " + i11, new Object[0]);
        if (i10 != i11) {
            if (i10 != 0 && this.f405a != null) {
                this.b = 0;
                this.f405a.b(i10);
            }
            if (i11 != 0 && this.f405a != null && this.b != i11) {
                this.b = i11;
                this.f405a.a(i11);
            }
        }
    }
}
