package We;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public final class o<A, B, C> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final A f9917a;
    public final B b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C f9918c;

    public o(A a10, B b, C c6) {
        this.f9917a = a10;
        this.b = b;
        this.f9918c = c6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        return kotlin.jvm.internal.l.a(this.f9917a, oVar.f9917a) && kotlin.jvm.internal.l.a(this.b, oVar.b) && kotlin.jvm.internal.l.a(this.f9918c, oVar.f9918c);
    }

    public final int hashCode() {
        A a10 = this.f9917a;
        int iHashCode = (a10 == null ? 0 : a10.hashCode()) * 31;
        B b = this.b;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c6 = this.f9918c;
        return iHashCode2 + (c6 != null ? c6.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f9917a + ", " + this.b + ", " + this.f9918c + ')';
    }
}
