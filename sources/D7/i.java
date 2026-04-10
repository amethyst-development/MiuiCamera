package D7;

import java.io.Serializable;
import kotlin.jvm.internal.l;

/* JADX INFO: loaded from: classes4.dex */
public final class i<T> implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f1905a;

    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Throwable f1906a;

        public a(Throwable th2) {
            this.f1906a = th2;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof a) {
                if (l.a(this.f1906a, ((a) obj).f1906a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Throwable th2 = this.f1906a;
            if (th2 != null) {
                return th2.hashCode();
            }
            return 0;
        }

        public final String toString() {
            return "Failure(" + this.f1906a + ')';
        }
    }

    public i(Object obj) {
        this.f1905a = obj;
    }

    public final boolean a() {
        return !(this.f1905a instanceof a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof i) && l.a(this.f1905a, ((i) obj).f1905a);
    }

    public final int hashCode() {
        Object obj = this.f1905a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "Result(value=" + this.f1905a + ')';
    }
}
