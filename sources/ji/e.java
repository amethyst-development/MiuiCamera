package ji;

import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes6.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f23105a;
    public static final Method b;

    static {
        try {
            f23105a = Class.forName("android.os.SystemProperties");
        } catch (Exception unused) {
            f23105a = null;
        }
        Class cls = f23105a;
        if (cls != null) {
            try {
                Method method = cls.getMethod("get", String.class, String.class);
                b = method;
                method.setAccessible(true);
            } catch (Exception unused2) {
            }
            try {
                f23105a.getMethod("getInt", String.class, Integer.TYPE).setAccessible(true);
            } catch (Exception unused3) {
            }
        }
    }
}
