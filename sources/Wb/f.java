package Wb;

import com.android.camera.log.Log;

/* JADX INFO: loaded from: classes5.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class<?> f9888a;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException unused) {
            Log.e("SystemProperties", "'android.os.SystemProperties' not found", new Object[0]);
            cls = null;
        }
        f9888a = cls;
    }

    public static String a(String str) {
        try {
            Class<?> cls = f9888a;
            if (cls != null) {
                return (String) cls.getMethod("get", String.class).invoke(null, str);
            }
            return null;
        } catch (Exception e) {
            Log.e("SystemProperties", "Exception while getting system property: ", e);
            return null;
        }
    }

    public static String b(String str, String str2) {
        try {
            Class<?> cls = f9888a;
            if (cls != null) {
                return (String) cls.getMethod("get", String.class, String.class).invoke(null, str, str2);
            }
            return null;
        } catch (Exception e) {
            Log.e("SystemProperties", "Exception while getting system property: ", e);
            return str2;
        }
    }

    public static boolean c(String str, boolean z4) {
        try {
            Class<?> cls = f9888a;
            return cls != null ? ((Boolean) cls.getMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, str, Boolean.valueOf(z4))).booleanValue() : z4;
        } catch (Exception e) {
            Log.e("SystemProperties", "Exception while getting system property: ", e);
            return z4;
        }
    }

    public static float d(String str, float f10) {
        return Float.valueOf(b(str, String.valueOf(f10))).floatValue();
    }

    public static int e(String str, int i10) {
        try {
            Class<?> cls = f9888a;
            return cls != null ? ((Integer) cls.getMethod("getInt", String.class, Integer.TYPE).invoke(null, str, Integer.valueOf(i10))).intValue() : i10;
        } catch (Exception e) {
            Log.e("SystemProperties", "Exception while getting system property: ", e);
            return i10;
        }
    }

    public static long f(String str, long j10) {
        try {
            return ((Long) f9888a.getMethod("getLong", String.class, Long.TYPE).invoke(null, str, Long.valueOf(j10))).longValue();
        } catch (Exception e) {
            Log.e("SystemProperties", "Exception while getting system property: ", e);
            return j10;
        }
    }
}
