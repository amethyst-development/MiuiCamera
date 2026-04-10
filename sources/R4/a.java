package R4;

import A.C0542c0;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8163a;

    public a(int i10) {
        this.f8163a = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f8163a == ((a) obj).f8163a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f8163a);
    }

    public final String toString() {
        return C0542c0.k(new StringBuilder("MCinemasterBeanForStopRec(monNum="), ")", this.f8163a);
    }
}
