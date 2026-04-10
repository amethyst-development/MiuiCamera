package ef;

import java.lang.reflect.Method;
import kotlin.jvm.internal.l;

/* JADX INFO: renamed from: ef.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes6.dex */
public class C2270a {

    /* JADX INFO: renamed from: ef.a$a, reason: collision with other inner class name */
    public static final class C0296a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final Method f21687a;

        static {
            Method method;
            Method[] methods = Throwable.class.getMethods();
            l.c(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    break;
                }
                Method method2 = methods[i10];
                if (l.a(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    l.e(parameterTypes, "getParameterTypes(...)");
                    if (l.a(parameterTypes.length == 1 ? parameterTypes[0] : null, Throwable.class)) {
                        method = method2;
                        break;
                    }
                }
                i10++;
            }
            f21687a = method;
            int length2 = methods.length;
            for (int i11 = 0; i11 < length2 && !l.a(methods[i11].getName(), "getSuppressed"); i11++) {
            }
        }
    }

    public void a(Throwable cause, Throwable exception) {
        l.f(cause, "cause");
        l.f(exception, "exception");
        Method method = C0296a.f21687a;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }
}
