package hb;

import A.S;
import K2.j;

/* JADX INFO: renamed from: hb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes3.dex */
public final class C2697a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f22394a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f22395c;
    public final long d;
    public final boolean e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final long f22396f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f22397g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f22398h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final boolean f22399i;

    public C2697a(long j10, long j11, long j12, long j13, boolean z4, long j14, boolean z7, long j15, boolean z10) {
        this.f22394a = j10;
        this.b = j11;
        this.f22395c = j12;
        this.d = j13;
        this.e = z4;
        this.f22396f = j14;
        this.f22397g = z7;
        this.f22398h = j15;
        this.f22399i = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2697a)) {
            return false;
        }
        C2697a c2697a = (C2697a) obj;
        return this.f22394a == c2697a.f22394a && this.b == c2697a.b && this.f22395c == c2697a.f22395c && this.d == c2697a.d && this.e == c2697a.e && this.f22396f == c2697a.f22396f && this.f22397g == c2697a.f22397g && this.f22398h == c2697a.f22398h && this.f22399i == c2697a.f22399i;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f22399i) + j.d(j.e(j.d(j.e(j.d(j.d(j.d(Long.hashCode(this.f22394a) * 31, 31, this.b), 31, this.f22395c), 31, this.d), 31, this.e), 31, this.f22396f), 31, this.f22397g), 31, this.f22398h);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CameraMemoryInfo(totalMemory=");
        sb2.append(this.f22394a);
        sb2.append(", freeMemory=");
        sb2.append(this.b);
        sb2.append(", usedMemory=");
        sb2.append(this.f22395c);
        sb2.append(", availableMemory=");
        sb2.append(this.d);
        sb2.append(", isJavaLowMemory=");
        sb2.append(this.e);
        sb2.append(", nativeUsedMemory=");
        sb2.append(this.f22396f);
        sb2.append(", isNativeLeak=");
        sb2.append(this.f22397g);
        sb2.append(", systemAvailableMemory=");
        sb2.append(this.f22398h);
        sb2.append(", isSystemLowMemory=");
        return S.j(sb2, this.f22399i, ")");
    }
}
