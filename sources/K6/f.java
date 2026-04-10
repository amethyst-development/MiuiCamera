package K6;

import J6.n;
import b7.k;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.METHOD, ElementType.FIELD, ElementType.TYPE, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface f {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    @Deprecated
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f4253a;
        public static final /* synthetic */ a[] b;

        /* JADX INFO: Fake field, exist only in values array */
        a EF0;

        static {
            a aVar = new a("ALWAYS", 0);
            a aVar2 = new a("NON_NULL", 1);
            a aVar3 = new a("NON_DEFAULT", 2);
            a aVar4 = new a("NON_EMPTY", 3);
            a aVar5 = new a("DEFAULT_INCLUSION", 4);
            f4253a = aVar5;
            b = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) b.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4254a;
        public static final b b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final b f4255c;
        public static final /* synthetic */ b[] d;

        static {
            b bVar = new b("DYNAMIC", 0);
            f4254a = bVar;
            b bVar2 = new b("STATIC", 1);
            b = bVar2;
            b bVar3 = new b("DEFAULT_TYPING", 2);
            f4255c = bVar3;
            d = new b[]{bVar, bVar2, bVar3};
        }

        public b() {
            throw null;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) d.clone();
        }
    }

    Class<?> as() default Void.class;

    Class<?> contentAs() default Void.class;

    Class<? extends k> contentConverter() default k.a.class;

    Class<? extends n> contentUsing() default n.a.class;

    Class<? extends k> converter() default k.a.class;

    @Deprecated
    a include() default a.f4253a;

    Class<?> keyAs() default Void.class;

    Class<? extends n> keyUsing() default n.a.class;

    Class<? extends n> nullsUsing() default n.a.class;

    b typing() default b.f4255c;

    Class<? extends n> using() default n.a.class;
}
