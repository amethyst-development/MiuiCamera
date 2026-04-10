package D4;

import A.C0542c0;
import A.C0594m2;

/* JADX INFO: loaded from: classes2.dex */
public final class n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1865a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f1866c;
    public final int d;
    public final int e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f1867f;

    public n(int i10, long j10, int i11, int i12, int i13, int i14) {
        this.f1865a = i10;
        this.b = i11;
        this.f1866c = j10;
        this.d = i12;
        this.e = i13;
        this.f1867f = i14;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f1865a == nVar.f1865a && this.b == nVar.b && this.f1866c == nVar.f1866c && this.d == nVar.d && this.e == nVar.e && this.f1867f == nVar.f1867f;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1867f) + C0594m2.a(this.e, C0594m2.a(this.d, K2.j.d(C0594m2.a(this.b, Integer.hashCode(this.f1865a) * 31, 31), 31, this.f1866c), 31), 31);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SwitchModePerformanceCovBean(fromMode=");
        sb2.append(this.f1865a);
        sb2.append(", toMode=");
        sb2.append(this.b);
        sb2.append(", duration=");
        sb2.append(this.f1866c);
        sb2.append(", dropFrameCount=");
        sb2.append(this.d);
        sb2.append(", crashCount=");
        sb2.append(this.e);
        sb2.append(", lastBogusCamera=");
        return C0542c0.k(sb2, ")", this.f1867f);
    }
}
