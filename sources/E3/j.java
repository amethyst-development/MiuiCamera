package E3;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes2.dex */
public final class j<T> implements i<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Bitmap f2135a;

    public j(Bitmap bitmap) {
        this.f2135a = bitmap;
    }

    @Override // E3.i
    public final int a() {
        return 224;
    }

    @Override // E3.i
    public final boolean b() {
        return this.f2135a != null;
    }

    @Override // E3.i
    public final T get() {
        return (T) this.f2135a;
    }
}
