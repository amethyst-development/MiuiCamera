package E3;

import com.android.camera.module.J;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public final class l<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2136a;
    public final WeakReference<T> b;

    public l(int i10, J j10) {
        this.b = new WeakReference<>(j10);
        this.f2136a = i10;
    }

    @Override // E3.i
    public final int a() {
        return this.f2136a;
    }

    @Override // E3.i
    public final boolean b() {
        return this.b.get() != null;
    }

    @Override // E3.i
    public final T get() {
        return this.b.get();
    }
}
