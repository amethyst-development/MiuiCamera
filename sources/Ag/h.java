package Ag;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final a f989a = new a();

    public static class a {
        public final String toString() {
            return "NULL_VALUE";
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f990a;

        public b(Throwable th2) {
            this.f990a = th2;
        }

        public final String toString() {
            return this.f990a.toString();
        }
    }

    public static void a(Object obj) throws Throwable {
        if (obj instanceof b) {
            throw ((b) obj).f990a;
        }
    }
}
