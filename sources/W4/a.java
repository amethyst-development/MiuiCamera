package W4;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f9797a;
    public final int b;

    public a(long j10, int i10) {
        this.f9797a = j10;
        this.b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f9797a == aVar.f9797a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Long.hashCode(this.f9797a) * 31);
    }

    public final String toString() {
        return "MManualTrackBean(captureStartTime=" + this.f9797a + ", moduleIndex=" + this.b + ")";
    }
}
