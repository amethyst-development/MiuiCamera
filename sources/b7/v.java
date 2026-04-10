package b7;

/* JADX INFO: loaded from: classes2.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f11450a;

    static {
        f11450a = System.getProperty("org.graalvm.nativeimage.imagecode") != null;
    }

    public static boolean a(Class<?> cls) {
        if (f11450a && "runtime".equals(System.getProperty("org.graalvm.nativeimage.imagecode"))) {
            return (cls.getDeclaredFields().length == 0 || i.x(cls)) && cls.getDeclaredMethods().length == 0 && cls.getDeclaredConstructors().length == 0;
        }
        return false;
    }
}
