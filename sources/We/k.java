package We;

import java.io.Serializable;

/* JADX INFO: loaded from: classes6.dex */
public final class k<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Serializable f9911a;

    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f9912a;

        public a(Throwable exception) {
            kotlin.jvm.internal.l.f(exception, "exception");
            this.f9912a = exception;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (kotlin.jvm.internal.l.a(this.f9912a, ((a) obj).f9912a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f9912a.hashCode();
        }

        public final String toString() {
            return "Failure(" + this.f9912a + ')';
        }
    }

    public static final Throwable a(Object obj) {
        if (obj instanceof a) {
            return ((a) obj).f9912a;
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof k) {
            return this.f9911a.equals(((k) obj).f9911a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f9911a.hashCode();
    }

    public final String toString() {
        Serializable serializable = this.f9911a;
        if (serializable instanceof a) {
            return ((a) serializable).toString();
        }
        return "Success(" + serializable + ')';
    }
}
