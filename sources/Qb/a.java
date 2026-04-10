package Qb;

import A.S;
import K2.j;

/* JADX INFO: loaded from: classes4.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f8041a;
    public final long b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f8042c;
    public final boolean d;

    public a(boolean z4, long j10, long j11, boolean z7) {
        this.f8041a = z4;
        this.b = j10;
        this.f8042c = j11;
        this.d = z7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f8041a == aVar.f8041a && this.b == aVar.b && this.f8042c == aVar.f8042c && this.d == aVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + j.d(j.d(Boolean.hashCode(this.f8041a) * 31, 31, this.b), 31, this.f8042c);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("KeyLocationBean(success=");
        sb2.append(this.f8041a);
        sb2.append(", startTime=");
        sb2.append(this.b);
        sb2.append(", costTime=");
        sb2.append(this.f8042c);
        sb2.append(", hitCache=");
        return S.j(sb2, this.d, ")");
    }
}
