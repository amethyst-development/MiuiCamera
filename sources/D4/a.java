package D4;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1839a;
    public final Long b;

    public a(String str, Long l8) {
        this.f1839a = str;
        this.b = l8;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return kotlin.jvm.internal.l.a(this.f1839a, aVar.f1839a) && kotlin.jvm.internal.l.a(this.b, aVar.b);
    }

    public final int hashCode() {
        String str = this.f1839a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l8 = this.b;
        return iHashCode + (l8 != null ? l8.hashCode() : 0);
    }

    public final String toString() {
        return "KeyCameraPerformanceCovBean(featureName=" + this.f1839a + ", costTime=" + this.b + ")";
    }
}
