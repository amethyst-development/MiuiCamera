package H4;

/* JADX INFO: loaded from: classes2.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3307a;
    public final int b;

    public h(boolean z4, int i10) {
        this.f3307a = z4;
        this.b = i10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f3307a == hVar.f3307a && this.b == hVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f3307a) * 31);
    }

    public final String toString() {
        return "ShortcutClickBean(useFrontCamera=" + this.f3307a + ", moduleIndex=" + this.b + ")";
    }
}
