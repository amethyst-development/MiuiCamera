package wg;

import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: wg.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public final class C3604a<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f29943a;
    public final T b;

    public C3604a(T t10, T t11) {
        this.f29943a = t10;
        this.b = t11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3604a)) {
            return false;
        }
        C3604a c3604a = (C3604a) obj;
        return l.a(this.f29943a, c3604a.f29943a) && l.a(this.b, c3604a.b);
    }

    public final int hashCode() {
        T t10 = this.f29943a;
        int iHashCode = (t10 == null ? 0 : t10.hashCode()) * 31;
        T t11 = this.b;
        return iHashCode + (t11 != null ? t11.hashCode() : 0);
    }

    public final String toString() {
        return "ApproximationBounds(lower=" + this.f29943a + ", upper=" + this.b + ')';
    }
}
