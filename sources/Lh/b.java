package Lh;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f5044a;
    public static final Method b;

    static {
        try {
            f5044a = Class.forName("android.os.SystemProperties");
        } catch (Exception unused) {
            f5044a = null;
        }
        Class cls = f5044a;
        if (cls != null) {
            try {
                Method method = cls.getMethod("get", String.class, String.class);
                b = method;
                method.setAccessible(true);
            } catch (Exception unused2) {
            }
            try {
                f5044a.getMethod("getInt", String.class, Integer.TYPE).setAccessible(true);
            } catch (Exception unused3) {
            }
        }
    }
}
