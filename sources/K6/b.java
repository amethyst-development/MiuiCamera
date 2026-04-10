package K6;

import X6.r;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import y6.InterfaceC3694r;

/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface b {

    public @interface a {
        InterfaceC3694r.a include() default InterfaceC3694r.a.b;

        String propName() default "";

        String propNamespace() default "";

        boolean required() default false;

        String value();
    }

    /* JADX INFO: renamed from: K6.b$b, reason: collision with other inner class name */
    public @interface InterfaceC0064b {
        InterfaceC3694r.a include() default InterfaceC3694r.a.b;

        String name() default "";

        String namespace() default "";

        boolean required() default false;

        Class<?> type() default Object.class;

        Class<? extends r> value();
    }

    a[] attrs() default {};

    boolean prepend() default false;

    InterfaceC0064b[] props() default {};
}
