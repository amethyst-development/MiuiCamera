package y6;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: y6.B, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3661B {

    /* JADX INFO: renamed from: y6.B$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30246c;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final EnumC3669J f30247a;
        public final EnumC3669J b;

        static {
            EnumC3669J enumC3669J = EnumC3669J.d;
            f30246c = new a(enumC3669J, enumC3669J);
        }

        public a(EnumC3669J enumC3669J, EnumC3669J enumC3669J2) {
            this.f30247a = enumC3669J;
            this.b = enumC3669J2;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != a.class) {
                return false;
            }
            a aVar = (a) obj;
            return aVar.f30247a == this.f30247a && aVar.b == this.b;
        }

        public final int hashCode() {
            return this.f30247a.ordinal() + (this.b.ordinal() << 2);
        }

        public final String toString() {
            return "JsonSetter.Value(valueNulls=" + this.f30247a + ",contentNulls=" + this.b + ")";
        }
    }

    EnumC3669J contentNulls() default EnumC3669J.d;

    EnumC3669J nulls() default EnumC3669J.d;

    String value() default "";
}
