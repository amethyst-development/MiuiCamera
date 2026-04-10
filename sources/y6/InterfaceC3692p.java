package y6;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: y6.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3692p {

    /* JADX INFO: renamed from: y6.p$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f30287f = new a(Collections.emptySet(), false, false, false, true);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f30288a;
        public final boolean b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f30289c;
        public final boolean d;
        public final boolean e;

        public a(Set<String> set, boolean z4, boolean z7, boolean z10, boolean z11) {
            if (set == null) {
                this.f30288a = Collections.emptySet();
            } else {
                this.f30288a = set;
            }
            this.b = z4;
            this.f30289c = z7;
            this.d = z10;
            this.e = z11;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (obj.getClass() == a.class) {
                a aVar = (a) obj;
                if (this.b == aVar.b && this.e == aVar.e && this.f30289c == aVar.f30289c && this.d == aVar.d && this.f30288a.equals(aVar.f30288a)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            return this.f30288a.size() + (this.b ? 1 : -3) + (this.f30289c ? 3 : -7) + (this.d ? 7 : -11) + (this.e ? 11 : -13);
        }

        public final String toString() {
            return String.format("JsonIgnoreProperties.Value(ignored=%s,ignoreUnknown=%s,allowGetters=%s,allowSetters=%s,merge=%s)", this.f30288a, Boolean.valueOf(this.b), Boolean.valueOf(this.f30289c), Boolean.valueOf(this.d), Boolean.valueOf(this.e));
        }
    }

    boolean allowGetters() default false;

    boolean allowSetters() default false;

    boolean ignoreUnknown() default false;

    String[] value() default {};
}
