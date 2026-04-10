package mc;

import android.util.Log;
import java.util.IllegalFormatException;

/* JADX INFO: renamed from: mc.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2974a {
    public static void a(String str, String str2, Object... objArr) {
        d(3, str, null, str2, objArr);
    }

    public static void b(String str, Throwable th2, String str2, Object... objArr) {
        d(6, str, th2, str2, objArr);
    }

    public static void c(String str, String str2, Object... objArr) {
        d(4, str, null, str2, objArr);
    }

    public static void d(int i10, String str, Throwable th2, String str2, Object... objArr) {
        if (i10 < 4) {
            return;
        }
        if (str == null) {
            str = "";
        }
        if (str2 == null) {
            str2 = "";
        } else if (objArr.length != 0) {
            try {
                str2 = String.format(str2, objArr);
            } catch (IllegalFormatException unused) {
            }
        }
        if (i10 == 2) {
            if (th2 == null) {
                Log.v(str, str2);
                return;
            } else {
                Log.v(str, str2, th2);
                return;
            }
        }
        if (i10 == 3) {
            if (th2 == null) {
                Log.d(str, str2);
                return;
            } else {
                Log.d(str, str2, th2);
                return;
            }
        }
        if (i10 == 4) {
            if (th2 == null) {
                Log.i(str, str2);
                return;
            } else {
                Log.i(str, str2, th2);
                return;
            }
        }
        if (i10 == 5) {
            if (th2 == null) {
                Log.w(str, str2);
                return;
            } else {
                Log.w(str, str2, th2);
                return;
            }
        }
        if (i10 != 6) {
            return;
        }
        if (th2 == null) {
            Log.e(str, str2);
        } else {
            Log.e(str, str2, th2);
        }
    }
}
