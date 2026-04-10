package We;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public final class j<A, B> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f9910a;
    public final B b;

    public j(A a10, B b) {
        this.f9910a = a10;
        this.b = b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return kotlin.jvm.internal.l.a(this.f9910a, jVar.f9910a) && kotlin.jvm.internal.l.a(this.b, jVar.b);
    }

    public final int hashCode() {
        A a10 = this.f9910a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b = this.b;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f9910a + ", " + this.b + ')';
    }
}
