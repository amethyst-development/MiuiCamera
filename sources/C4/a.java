package C4;

import A.C0594m2;
import K2.j;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1657a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1658c;
    public final int d;
    public final boolean e;

    public a(int i10, long j10, boolean z4, int i11, boolean z7) {
        this.f1657a = i10;
        this.b = j10;
        this.f1658c = z4;
        this.d = i11;
        this.e = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f1657a == aVar.f1657a && this.b == aVar.b && this.f1658c == aVar.f1658c && this.d == aVar.d && this.e == aVar.e;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.e) + C0594m2.a(this.d, j.e(j.d(Integer.hashCode(this.f1657a) * 31, 31, this.b), 31, this.f1658c), 31);
    }

    public final String toString() {
        return "KeyAmbilightBean(sceneMode=" + this.f1657a + ", timeInMs=" + this.b + ", autoHibernation=" + this.f1658c + ", enterAutoHibernationCount=" + this.d + ", tripodAsdEnable=" + this.e + ")";
    }
}
