package kotlin.jvm.internal;

/* JADX INFO: loaded from: classes6.dex */
public final class r implements InterfaceC2857e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f23420a;

    public r(Class<?> jClass, String str) {
        l.f(jClass, "jClass");
        this.f23420a = jClass;
    }

    @Override // kotlin.jvm.internal.InterfaceC2857e
    public final Class<?> e() {
        return this.f23420a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            if (l.a(this.f23420a, ((r) obj).f23420a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f23420a.hashCode();
    }

    public final String toString() {
        return this.f23420a + " (Kotlin reflection is not available)";
    }
}
