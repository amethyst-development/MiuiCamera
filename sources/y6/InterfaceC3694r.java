package y6;

import java.io.Serializable;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: y6.r, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3694r {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: y6.r$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30290a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30291c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final a f30292f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final a f30293g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final /* synthetic */ a[] f30294h;

        static {
            a aVar = new a("ALWAYS", 0);
            f30290a = aVar;
            a aVar2 = new a("NON_NULL", 1);
            b = aVar2;
            a aVar3 = new a("NON_ABSENT", 2);
            f30291c = aVar3;
            a aVar4 = new a("NON_EMPTY", 3);
            d = aVar4;
            a aVar5 = new a("NON_DEFAULT", 4);
            e = aVar5;
            a aVar6 = new a("CUSTOM", 5);
            f30292f = aVar6;
            a aVar7 = new a("USE_DEFAULTS", 6);
            f30293g = aVar7;
            f30294h = new a[]{aVar, aVar2, aVar3, aVar4, aVar5, aVar6, aVar7};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f30294h.clone();
        }
    }

    /* JADX INFO: renamed from: y6.r$b */
    public static class b implements Serializable {
        public static final b e;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final a f30295a;
        public final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Class<?> f30296c;
        public final Class<?> d;

        static {
            a aVar = a.f30293g;
            e = new b(aVar, aVar, null, null);
        }

        public b(a aVar, a aVar2, Class<?> cls, Class<?> cls2) {
            a aVar3 = a.f30293g;
            this.f30295a = aVar == null ? aVar3 : aVar;
            this.b = aVar2 == null ? aVar3 : aVar2;
            this.f30296c = cls == Void.class ? null : cls;
            this.d = cls2 == Void.class ? null : cls2;
        }

        public static b a(a aVar, a aVar2) {
            a aVar3 = a.f30293g;
            return ((aVar == aVar3 || aVar == null) && (aVar2 == aVar3 || aVar2 == null)) ? e : new b(aVar, aVar2, null, null);
        }

        public final b b(b bVar) {
            if (bVar == null || bVar == e) {
                return this;
            }
            a aVar = a.f30293g;
            a aVar2 = bVar.f30295a;
            a aVar3 = this.f30295a;
            boolean z4 = (aVar2 == aVar3 || aVar2 == aVar) ? false : true;
            a aVar4 = bVar.b;
            a aVar5 = this.b;
            boolean z7 = (aVar4 == aVar5 || aVar4 == aVar) ? false : true;
            Class<?> cls = bVar.f30296c;
            Class<?> cls2 = bVar.d;
            Class<?> cls3 = this.f30296c;
            return z4 ? z7 ? new b(aVar2, aVar4, cls, cls2) : new b(aVar2, aVar5, cls, cls2) : z7 ? new b(aVar3, aVar4, cls, cls2) : (cls == cls3 && cls2 == cls3) ? false : true ? new b(aVar3, aVar5, cls, cls2) : this;
        }

        public final b c(a aVar) {
            return aVar == this.f30295a ? this : new b(aVar, this.b, this.f30296c, this.d);
        }

        public final boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (obj == null || obj.getClass() != b.class) {
                return false;
            }
            b bVar = (b) obj;
            return bVar.f30295a == this.f30295a && bVar.b == this.b && bVar.f30296c == this.f30296c && bVar.d == this.d;
        }

        public final int hashCode() {
            return this.b.hashCode() + (this.f30295a.hashCode() << 2);
        }

        public final String toString() {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("JsonInclude.Value(value=");
            sb2.append(this.f30295a);
            sb2.append(",content=");
            sb2.append(this.b);
            Class<?> cls = this.f30296c;
            if (cls != null) {
                sb2.append(",valueFilter=");
                sb2.append(cls.getName());
                sb2.append(".class");
            }
            Class<?> cls2 = this.d;
            if (cls2 != null) {
                sb2.append(",contentFilter=");
                sb2.append(cls2.getName());
                sb2.append(".class");
            }
            sb2.append(')');
            return sb2.toString();
        }
    }

    a content() default a.f30290a;

    Class<?> contentFilter() default Void.class;

    a value() default a.f30290a;

    Class<?> valueFilter() default Void.class;
}
