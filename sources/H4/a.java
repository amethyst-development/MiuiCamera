package H4;

/* JADX INFO: loaded from: classes2.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f3301a;
    public final int b;

    public a(boolean z4, int i10) {
        this.f3301a = z4;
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
        return this.f3301a == aVar.f3301a && this.b == aVar.b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.b) + (Boolean.hashCode(this.f3301a) * 31);
    }

    public final String toString() {
        return "AiAudioNewClickTrackBean(isOpen=" + this.f3301a + ", mode=" + this.b + ")";
    }
}
