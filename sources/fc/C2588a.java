package fc;

import java.util.NoSuchElementException;

/* JADX INFO: renamed from: fc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2588a<T> {
    public static final C2588a<?> b = new C2588a<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f22146a;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public C2588a() {
        this.f22146a = null;
    }

    public static <T> C2588a<T> c(T t10) {
        return t10 == null ? (C2588a<T>) b : new C2588a<>(t10);
    }

    public final T a() {
        T t10 = this.f22146a;
        if (t10 != null) {
            return t10;
        }
        throw new NoSuchElementException("No value present");
    }

    public final boolean b() {
        return this.f22146a != null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2588a)) {
            return false;
        }
        Object obj2 = ((C2588a) obj).f22146a;
        T t10 = this.f22146a;
        if (t10 != obj2) {
            return t10 != null && t10.equals(obj2);
        }
        return true;
    }

    public final int hashCode() {
        T t10 = this.f22146a;
        if (t10 == null) {
            return 0;
        }
        return t10.hashCode();
    }

    public final String toString() {
        T t10 = this.f22146a;
        return t10 != null ? String.format("Optional[%s]", t10) : "Optional.empty";
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public C2588a(T t10) {
        t10.getClass();
        this.f22146a = t10;
    }
}
