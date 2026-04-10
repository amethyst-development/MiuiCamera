package y6;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Set;

/* JADX INFO: renamed from: y6.s, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.METHOD, ElementType.CONSTRUCTOR, ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3695s {

    /* JADX INFO: renamed from: y6.s$a */
    public static class a implements Serializable {
        public static final a b = new a(null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Set<String> f30297a;

        public a(Set<String> set) {
            this.f30297a = set;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            if (obj.getClass() == a.class) {
                Set<String> set = this.f30297a;
                Set<String> set2 = ((a) obj).f30297a;
                if (set == null ? set2 == null : set.equals(set2)) {
                    return true;
                }
            }
            return false;
        }

        public final int hashCode() {
            Set<String> set = this.f30297a;
            if (set == null) {
                return 0;
            }
            return set.size();
        }

        public final String toString() {
            return String.format("JsonIncludeProperties.Value(included=%s)", this.f30297a);
        }
    }

    String[] value() default {};
}
