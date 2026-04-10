package K6;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.ANNOTATION_TYPE, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface e {

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f4252a;
        public final String b;

        public a(e eVar) {
            String strBuildMethodName = eVar.buildMethodName();
            String strWithPrefix = eVar.withPrefix();
            this.f4252a = strBuildMethodName;
            this.b = strWithPrefix;
        }
    }

    String buildMethodName() default "build";

    String withPrefix() default "with";
}
