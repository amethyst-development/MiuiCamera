package Ea;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f2218a;
    public float b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2219c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || b.class != obj.getClass()) {
            return false;
        }
        b bVar = (b) obj;
        return Float.compare(bVar.f2218a, this.f2218a) == 0 && Float.compare(bVar.b, this.b) == 0 && this.f2219c == bVar.f2219c;
    }

    public final int hashCode() {
        float f10 = this.f2218a;
        int iFloatToIntBits = (f10 != 0.0f ? Float.floatToIntBits(f10) : 0) * 31;
        float f11 = this.b;
        int iFloatToIntBits2 = f11 != 0.0f ? Float.floatToIntBits(f11) : 0;
        long j10 = this.f2219c;
        return (((iFloatToIntBits + iFloatToIntBits2) * 31) + ((int) (j10 ^ (j10 >>> 32)))) * 31;
    }
}
