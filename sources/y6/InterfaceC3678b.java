package y6;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: y6.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3678b {

    /* JADX INFO: renamed from: y6.b$a */
    public static class a implements Serializable {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30264c = new a(null, null);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Object f30265a;
        public final Boolean b;

        public a(Object obj, Boolean bool) {
            this.f30265a = obj;
            this.b = bool;
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj != null && obj.getClass() == a.class) {
                a aVar = (a) obj;
                Boolean bool = this.b;
                Boolean bool2 = aVar.b;
                if (bool == null ? bool2 == null : bool.equals(bool2)) {
                    Object obj2 = aVar.f30265a;
                    Object obj3 = this.f30265a;
                    return obj3 == null ? obj2 == null : obj3.equals(obj2);
                }
            }
            return false;
        }

        public final int hashCode() {
            Object obj = this.f30265a;
            int iHashCode = obj != null ? 1 + obj.hashCode() : 1;
            Boolean bool = this.b;
            return bool != null ? iHashCode + bool.hashCode() : iHashCode;
        }

        public final String toString() {
            return String.format("JacksonInject.Value(id=%s,useInput=%s)", this.f30265a, this.b);
        }
    }

    EnumC3674O useInput() default EnumC3674O.b;

    String value() default "";
}
