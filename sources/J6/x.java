package J6;

import java.io.Serializable;
import java.lang.annotation.Annotation;

/* JADX INFO: loaded from: classes2.dex */
public final class x implements Serializable {
    public static final x d = new x("", null);
    public static final x e = new x(new String(""), null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4041a;
    public final String b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C6.j f4042c;

    public x(String str, String str2) {
        Annotation[] annotationArr = b7.i.f11433a;
        this.f4041a = str == null ? "" : str;
        this.b = str2;
    }

    public static x a(String str) {
        return (str == null || str.isEmpty()) ? d : new x(I6.g.b.a(str), null);
    }

    public static x b(String str, String str2) {
        if (str == null) {
            str = "";
        }
        return (str2 == null && str.isEmpty()) ? d : new x(I6.g.b.a(str), str2);
    }

    public final boolean c() {
        return !this.f4041a.isEmpty();
    }

    public final boolean d() {
        return this.b == null && this.f4041a.isEmpty();
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null || obj.getClass() != x.class) {
            return false;
        }
        x xVar = (x) obj;
        String str = xVar.f4041a;
        String str2 = this.f4041a;
        if (str2 == null) {
            if (str != null) {
                return false;
            }
        } else if (!str2.equals(str)) {
            return false;
        }
        String str3 = xVar.b;
        String str4 = this.b;
        return str4 == null ? str3 == null : str4.equals(str3);
    }

    public final int hashCode() {
        String str = this.f4041a;
        String str2 = this.b;
        return str2 == null ? str.hashCode() : str2.hashCode() ^ str.hashCode();
    }

    public final String toString() {
        String str = this.f4041a;
        String str2 = this.b;
        if (str2 == null) {
            return str;
        }
        return "{" + str2 + "}" + str;
    }
}
