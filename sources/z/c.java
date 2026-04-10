package z;

import android.graphics.PorterDuffColorFilter;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;

/* JADX INFO: loaded from: classes.dex */
public class c<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final b<T> f30550a;

    @Nullable
    public final PorterDuffColorFilter b;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public c() {
        this.f30550a = new b<>();
        this.b = null;
    }

    @Nullable
    public T a(b<T> bVar) {
        return (T) this.b;
    }

    /* JADX DEBUG: Multi-variable search result rejected for r2v0, resolved type: java.lang.Object */
    /* JADX DEBUG: Multi-variable search result rejected for r3v0, resolved type: java.lang.Object */
    /* JADX WARN: Multi-variable type inference failed */
    @Nullable
    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public final Object b(Object obj, Object obj2) {
        b<T> bVar = this.f30550a;
        bVar.f30549a = obj;
        bVar.b = obj2;
        return a(bVar);
    }

    public c(@Nullable PorterDuffColorFilter porterDuffColorFilter) {
        this.f30550a = new b<>();
        this.b = porterDuffColorFilter;
    }
}
