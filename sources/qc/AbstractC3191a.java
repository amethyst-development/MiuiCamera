package qc;

import android.util.Log;

/* JADX INFO: renamed from: qc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractC3191a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Class f27720a;

    static {
        Class<?> cls;
        try {
            cls = Class.forName("android.os.SystemProperties");
        } catch (ClassNotFoundException unused) {
            Log.e("SystemProperties", "'android.os.SystemProperties' not found");
            cls = null;
        }
        f27720a = cls;
    }

    public static String a(String str, String str2) {
        try {
            Class cls = f27720a;
            if (cls != null) {
                return (String) cls.getMethod("get", String.class, String.class).invoke(null, str, str2);
            }
            return null;
        } catch (Exception e) {
            Log.e("SystemProperties", "Exception while getting system property: ", e);
            return str2;
        }
    }
}
