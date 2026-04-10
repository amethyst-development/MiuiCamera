package D4;

import A.C0594m2;

/* JADX INFO: loaded from: classes2.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1858a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1859c;

    public j(long j10, int i10, int i11) {
        this.f1858a = j10;
        this.b = i10;
        this.f1859c = i11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f1858a == jVar.f1858a && this.b == jVar.b && this.f1859c == jVar.f1859c;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1859c) + C0594m2.a(this.b, Long.hashCode(this.f1858a) * 31, 31);
    }

    public final String toString() {
        return "StopCameraPerformanceBean(duration=" + this.f1858a + ", dropFrameCount=" + this.b + ", crashCount=" + this.f1859c + ")";
    }
}
