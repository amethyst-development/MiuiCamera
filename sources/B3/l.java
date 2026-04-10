package B3;

import B3.i;
import android.hardware.camera2.CaptureResult;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public abstract class l<T, M extends i> extends j<M> {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public c<T> f1072g;

    @Override // B3.j
    public final void q() {
        this.f1072g = m(t());
    }

    @Override // B3.j
    public final void s() {
    }

    @NonNull
    public abstract CaptureResult.Key<T> t();

    @Nullable
    public final T u(T t10) {
        T t11 = this.f1072g.f1065a;
        return t11 != null ? t11 : t10;
    }
}
