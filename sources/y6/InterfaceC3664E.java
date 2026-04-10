package y6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: renamed from: y6.E, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE, ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface InterfaceC3664E {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* JADX INFO: renamed from: y6.E$a */
    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final a f30248a;
        public static final a b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final a f30249c;
        public static final a d;
        public static final a e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final /* synthetic */ a[] f30250f;

        static {
            a aVar = new a("PROPERTY", 0);
            f30248a = aVar;
            a aVar2 = new a("WRAPPER_OBJECT", 1);
            b = aVar2;
            a aVar3 = new a("WRAPPER_ARRAY", 2);
            f30249c = aVar3;
            a aVar4 = new a("EXTERNAL_PROPERTY", 3);
            d = aVar4;
            a aVar5 = new a("EXISTING_PROPERTY", 4);
            e = aVar5;
            f30250f = new a[]{aVar, aVar2, aVar3, aVar4, aVar5};
        }

        public a() {
            throw null;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) f30250f.clone();
        }
    }

    /* JADX INFO: renamed from: y6.E$b */
    public enum b {
        NONE(null),
        CLASS("@class"),
        MINIMAL_CLASS("@c"),
        /* JADX INFO: Fake field, exist only in values array */
        NAME("@type"),
        DEDUCTION(null),
        /* JADX INFO: Fake field, exist only in values array */
        CUSTOM(null);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f30253a;

        b(String str) {
            this.f30253a = str;
        }
    }

    /* JADX INFO: renamed from: y6.E$c */
    @Deprecated
    public static abstract class c {
    }

    Class<?> defaultImpl() default InterfaceC3664E.class;

    a include() default a.f30248a;

    String property() default "";

    b use();

    boolean visible() default false;
}
