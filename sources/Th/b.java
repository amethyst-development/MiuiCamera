package Th;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f8717a;
    public static final Method b;

    static {
        try {
            f8717a = Class.forName("android.os.SystemProperties");
        } catch (Exception unused) {
            f8717a = null;
        }
        Class cls = f8717a;
        if (cls != null) {
            try {
                cls.getMethod("get", String.class, String.class).setAccessible(true);
            } catch (Exception unused2) {
            }
            try {
                Method method = f8717a.getMethod("getInt", String.class, Integer.TYPE);
                b = method;
                method.setAccessible(true);
            } catch (Exception unused3) {
            }
        }
    }
}
