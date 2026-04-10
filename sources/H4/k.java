package H4;

/* JADX INFO: loaded from: classes2.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Boolean f3309a;

    public k(Boolean bool) {
        this.f3309a = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        kVar.getClass();
        return this.f3309a.equals(kVar.f3309a);
    }

    public final int hashCode() {
        return this.f3309a.hashCode() + (1287129914 * 31);
    }

    public final String toString() {
        return "WaterMarkSettingClickBean(key=pref_custom_watermark_time, newValue=" + this.f3309a + ")";
    }
}
