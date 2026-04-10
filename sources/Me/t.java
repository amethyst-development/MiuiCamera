package Me;

import android.graphics.Rect;
import androidx.annotation.WorkerThread;

/* JADX INFO: loaded from: classes6.dex */
public abstract class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public boolean f5555a;
    public boolean b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Be.k f5556c;

    public abstract De.d a();

    @WorkerThread
    public void b(Be.k kVar) {
        this.f5556c = kVar;
        this.b = true;
    }

    @WorkerThread
    public void c(A5.a aVar) {
    }

    @WorkerThread
    public void d() {
        this.b = false;
    }

    @WorkerThread
    public int e(Be.l lVar) {
        return 0;
    }

    @WorkerThread
    public void f(Be.l lVar, float[] fArr, int i10, Rect rect) {
    }
}
