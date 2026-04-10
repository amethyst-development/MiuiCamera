package H3;

import android.annotation.SuppressLint;
import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b<P, T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final P f3289a;
    public b<P, T> b;

    public b(P p10) {
        this.f3289a = p10;
    }

    public abstract boolean a();

    @SuppressLint({"ClassSimpleName"})
    public final T b() {
        if (a()) {
            return c();
        }
        b<P, T> bVar = this.b;
        if (bVar != null) {
            return bVar.b();
        }
        Log.d(getClass().getSimpleName(), "no next handler, end chain", new Object[0]);
        return null;
    }

    public abstract T c();
}
