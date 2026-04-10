package y6;

import java.io.Serializable;

/* JADX INFO: renamed from: y6.K, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
public abstract class AbstractC3670K<T> implements Serializable {

    /* JADX INFO: renamed from: y6.K$a */
    public static final class a implements Serializable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Class<?> f30256a;
        public final Class<?> b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Object f30257c;
        public final int d;

        public a(Class<?> cls, Class<?> cls2, Object obj) {
            if (obj == null) {
                throw new IllegalArgumentException("Can not construct IdKey for null key");
            }
            this.f30256a = cls;
            this.b = cls2;
            this.f30257c = obj;
            int iHashCode = cls.getName().hashCode() + obj.hashCode();
            this.d = cls2 != null ? iHashCode ^ cls2.getName().hashCode() : iHashCode;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f30257c.equals(this.f30257c) && aVar.f30256a == this.f30256a && aVar.b == this.b;
        }

        public final int hashCode() {
            return this.d;
        }

        public final String toString() {
            Class<?> cls = this.f30256a;
            String name = cls == null ? "NONE" : cls.getName();
            Class<?> cls2 = this.b;
            return String.format("[ObjectId: key=%s, type=%s, scope=%s]", this.f30257c, name, cls2 != null ? cls2.getName() : "NONE");
        }
    }

    public abstract boolean a(AbstractC3670K<?> abstractC3670K);

    public abstract AbstractC3670K<T> b(Class<?> cls);

    public abstract T c(Object obj);

    public abstract Class<?> d();

    public abstract a e(Object obj);

    public abstract AbstractC3670K f();
}
