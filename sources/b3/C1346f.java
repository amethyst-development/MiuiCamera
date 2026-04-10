package b3;

import A.C0542c0;

/* JADX INFO: renamed from: b3.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public final class C1346f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f11349a;
    public final int b;

    public C1346f(int i10, int i11) {
        this.f11349a = i10;
        this.b = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1346f)) {
            return false;
        }
        C1346f c1346f = (C1346f) obj;
        return this.f11349a == c1346f.f11349a && this.b == c1346f.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Integer.hashCode(this.f11349a) * 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Range(start=");
        sb2.append(this.f11349a);
        sb2.append(", end=");
        return C0542c0.k(sb2, ")", this.b);
    }
}
