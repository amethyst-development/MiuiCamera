package Gg;

/* JADX INFO: loaded from: classes6.dex */
public final class l<T> {
    public static final b b = new b();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f3189a;

    public static final class a extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f3190a;

        public a(Throwable th2) {
            this.f3190a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (kotlin.jvm.internal.l.a(this.f3190a, ((a) obj).f3190a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Throwable th2 = this.f3190a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        @Override // Gg.l.b
        public final String toString() {
            return "Closed(" + this.f3190a + ')';
        }
    }

    public static class b {
        public String toString() {
            return "Failed";
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return kotlin.jvm.internal.l.a(this.f3189a, ((l) obj).f3189a);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.f3189a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.f3189a;
        if (obj instanceof a) {
            return ((a) obj).toString();
        }
        return "Value(" + obj + ')';
    }
}
