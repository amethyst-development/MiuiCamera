package tb;

import A.N2;
import Wb.f;
import android.os.Build;
import android.util.Log;

/* JADX INFO: renamed from: tb.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes4.dex */
public final class C3377a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final boolean f28533a;

    static {
        String str = Build.TYPE;
        boolean z4 = true;
        if (!str.equals("eng") && !str.equals("userdebug") && f.e("ro.debuggable", 0) != 1) {
            z4 = false;
        }
        f28533a = z4;
    }

    public static String a(String str) {
        return N2.g("CAM_RCS_", str);
    }

    public static void b(String str, String str2) {
        Log.println(6, str, str2);
    }

    public static void c(String str, String str2, Exception exc) {
        e(6, str, str2, exc);
    }

    public static String d(Object obj) {
        if (obj == null) {
            return null;
        }
        String string = obj.toString();
        return f28533a ? string : "********************************".substring(0, Math.min(string.length(), 32));
    }

    public static void e(int i10, String str, String str2, Exception exc) {
        Log.println(i10, str, str2 + '\n' + Log.getStackTraceString(exc));
    }
}
