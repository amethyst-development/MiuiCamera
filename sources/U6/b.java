package U6;

import A.W;
import A.X;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public final class b implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class<?> f8774a;
    public final int b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f8775c;

    public b() {
        throw null;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public b(Class<?> cls, String str) {
        this.f8774a = cls;
        this.b = cls.getName().hashCode() + (str == null ? 0 : str.hashCode());
        this.f8775c = (str == null || str.isEmpty()) ? null : str;
    }

    public final boolean a() {
        return this.f8775c != null;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != b.class) {
            return false;
        }
        b bVar = (b) obj;
        return this.f8774a == bVar.f8774a && Objects.equals(this.f8775c, bVar.f8775c);
    }

    public final int hashCode() {
        return this.b;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("[NamedType, class ");
        X.m(this.f8774a, sb2, ", name: ");
        return W.h(sb2, this.f8775c == null ? "null" : W.h(new StringBuilder("'"), this.f8775c, "'"), "]");
    }
}
