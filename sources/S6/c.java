package S6;

import A.N;
import b7.i;
import b7.v;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    public static final c d;
    public static final RuntimeException e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Method f8398a;
    public final Method b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Method f8399c;

    static {
        c cVar = null;
        try {
            e = null;
            cVar = new c();
        } catch (RuntimeException e2) {
            e = e2;
        }
        d = cVar;
        e = e;
    }

    public c() throws RuntimeException {
        try {
            this.f8398a = Class.class.getMethod("getRecordComponents", null);
            Class<?> cls = Class.forName("java.lang.reflect.RecordComponent");
            this.b = cls.getMethod("getName", null);
            this.f8399c = cls.getMethod("getType", null);
        } catch (Exception e2) {
            throw new RuntimeException(N.g("Failed to access Methods needed to support `java.lang.Record`: (", e2.getClass().getName(), ") ", e2.getMessage()), e2);
        }
    }

    public final Object[] a(Class<?> cls) throws IllegalArgumentException {
        boolean zEquals;
        try {
            return (Object[]) this.f8398a.invoke(cls, null);
        } catch (Exception e2) {
            e = e2;
            if (v.f11450a && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"))) {
                if (e instanceof InvocationTargetException) {
                    e = e.getCause();
                }
                zEquals = e.getClass().getName().equals("com.oracle.svm.core.jdk.UnsupportedFeatureError");
            } else {
                zEquals = false;
            }
            if (zEquals) {
                return null;
            }
            throw new IllegalArgumentException("Failed to access RecordComponents of type " + i.z(cls));
        }
    }
}
