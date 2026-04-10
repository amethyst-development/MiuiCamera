package b0;

/* JADX INFO: loaded from: classes.dex */
public final class V0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final W0 f11239a;
    public final int b;

    public V0(W0 dataItemConfig, int i10) {
        kotlin.jvm.internal.l.f(dataItemConfig, "dataItemConfig");
        this.f11239a = dataItemConfig;
        this.b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof V0)) {
            return false;
        }
        V0 v02 = (V0) obj;
        return kotlin.jvm.internal.l.a(this.f11239a, v02.f11239a) && this.b == v02.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (this.f11239a.hashCode() * 31);
    }

    public final String toString() {
        return "ConfigConstructorData(dataItemConfig=" + this.f11239a + ", cameraId=" + this.b + ")";
    }
}
