package Xe;

/* JADX INFO: loaded from: classes6.dex */
public final class z<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f10171a;
    public final T b;

    public z(int i10, T t10) {
        this.f10171a = i10;
        this.b = t10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return this.f10171a == zVar.f10171a && kotlin.jvm.internal.l.a(this.b, zVar.b);
    }

    public final int hashCode() {
        int iHashCode = Integer.hashCode(this.f10171a) * 31;
        T t10 = this.b;
        return iHashCode + (t10 == null ? 0 : t10.hashCode());
    }

    public final String toString() {
        return "IndexedValue(index=" + this.f10171a + ", value=" + this.b + ')';
    }
}
