package com.xiaomi.idm.util;

import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
public class LogUtil {
    private static boolean sIsDebug = true;

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void d(String str, String str2, Object... objArr) {
        if (sIsDebug) {
            Log.d(str, formatString(str2, objArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void e(String str, String str2, Object... objArr) {
        Log.e(str, formatString(str2, objArr));
    }

    private static String formatString(String str, Object... objArr) {
        return objArr.length == 0 ? str : String.format(str, objArr);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void i(String str, String str2, Object... objArr) {
        Log.i(str, formatString(str2, objArr));
    }

    public static void setDebug(boolean z4) {
        sIsDebug = z4;
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void v(String str, String str2, Object... objArr) {
        if (sIsDebug) {
            Log.v(str, formatString(str2, objArr));
        }
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 1 */
    public static void w(String str, String str2, Object... objArr) {
        Log.w(str, formatString(str2, objArr));
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void e(Throwable th2, String str, String str2, Object... objArr) {
        Log.e(str, formatString(str2, objArr), th2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void i(Throwable th2, String str, String str2, Object... objArr) {
        Log.i(str, formatString(str2, objArr), th2);
    }

    /* JADX DEBUG: Don't trust debug lines info. Lines numbers was adjusted: min line is 2 */
    public static void w(Throwable th2, String str, String str2, Object... objArr) {
        Log.w(str, formatString(str2, objArr), th2);
    }

    public static void d(Throwable th2, String str, String str2, Object... objArr) {
        if (sIsDebug) {
            Log.d(str, formatString(str2, objArr), th2);
        }
    }

    public static void e(String str, String str2, Throwable th2) {
        e(th2, str, str2, new Object[0]);
    }

    public static void i(String str, String str2, Throwable th2) {
        i(th2, str, str2, new Object[0]);
    }

    public static void v(Throwable th2, String str, String str2, Object... objArr) {
        if (sIsDebug) {
            Log.v(str, formatString(str2, objArr), th2);
        }
    }

    public static void w(String str, String str2, Throwable th2) {
        w(th2, str, str2, new Object[0]);
    }

    public static void d(String str, String str2, Throwable th2) {
        if (sIsDebug) {
            d(th2, str, str2, new Object[0]);
        }
    }

    public static void v(String str, String str2, Throwable th2) {
        if (sIsDebug) {
            v(th2, str, str2, new Object[0]);
        }
    }
}
