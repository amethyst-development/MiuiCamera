package d6;

import androidx.annotation.NonNull;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Supplier;

/* JADX INFO: loaded from: classes2.dex */
public final class J<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference<T> f20869a = new AtomicReference<>();
    public final Supplier<T> b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Supplier<String> f20870c;

    public J(Supplier<T> supplier, Supplier<String> supplier2) {
        this.b = supplier;
        this.f20870c = supplier2;
    }

    public final T a() {
        AtomicReference<T> atomicReference = this.f20869a;
        T t10 = (T) atomicReference.get();
        if (t10 != null) {
            return t10;
        }
        T t11 = this.b.get();
        while (!atomicReference.compareAndSet(null, t11)) {
            if (atomicReference.get() != null) {
                return (T) atomicReference.get();
            }
        }
        return t11;
    }

    public final String b() {
        return this.f20870c.get();
    }

    @NonNull
    public final String toString() {
        return b();
    }
}
