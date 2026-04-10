package fg;

import rg.AbstractC3250C;

/* JADX INFO: renamed from: fg.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public abstract class AbstractC2610g<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final T f22162a;

    public AbstractC2610g(T t10) {
        this.f22162a = t10;
    }

    public abstract AbstractC3250C a(Bf.B b);

    public T b() {
        return this.f22162a;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            T tB = b();
            AbstractC2610g abstractC2610g = obj instanceof AbstractC2610g ? (AbstractC2610g) obj : null;
            if (!kotlin.jvm.internal.l.a(tB, abstractC2610g != null ? abstractC2610g.b() : null)) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        T tB = b();
        if (tB != null) {
            return tB.hashCode();
        }
        return 0;
    }

    public String toString() {
        return String.valueOf(b());
    }
}
