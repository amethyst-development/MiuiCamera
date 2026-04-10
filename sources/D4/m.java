package D4;

import A.C0542c0;
import A.C0594m2;

/* JADX INFO: loaded from: classes2.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1862a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1863c;
    public final long d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1864f;

    public m(int i10, long j10, int i11, int i12, int i13, int i14) {
        this.f1862a = i10;
        this.b = i11;
        this.f1863c = i12;
        this.d = j10;
        this.e = i13;
        this.f1864f = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f1862a == mVar.f1862a && this.b == mVar.b && this.f1863c == mVar.f1863c && this.d == mVar.d && this.e == mVar.e && this.f1864f == mVar.f1864f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1864f) + C0594m2.a(this.e, K2.j.d(C0594m2.a(this.f1863c, C0594m2.a(this.b, Integer.hashCode(this.f1862a) * 31, 31), 31), 31, this.d), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SwitchCameraPerformanceCovBean(fromCameraId=");
        sb2.append(this.f1862a);
        sb2.append(", toCameraId=");
        sb2.append(this.b);
        sb2.append(", mode=");
        sb2.append(this.f1863c);
        sb2.append(", duration=");
        sb2.append(this.d);
        sb2.append(", dropFrameCount=");
        sb2.append(this.e);
        sb2.append(", crashCount=");
        return C0542c0.k(sb2, ")", this.f1864f);
    }
}
