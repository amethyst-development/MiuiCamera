package R2;

/* JADX INFO: loaded from: classes2.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8147a;
    public final long b;

    public e(int i10, long j10) {
        this.f8147a = i10;
        this.b = j10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f8147a == eVar.f8147a && this.b == eVar.b;
    }

    public final int hashCode() {
        return Long.hashCode(this.b) + (Integer.hashCode(this.f8147a) * 31);
    }

    public final String toString() {
        return "RetryConfig(maxRetries=" + this.f8147a + ", delay=" + this.b + ")";
    }
}
